# CG-03: login second factor accepts an empty/array/omitted `tfa_code` (f43 root cause applied to login)

**Status:** STAGED (desk). Operator fires and **types every secret** (D's password, TOTP codes). Claude never holds them.
**Endpoints:**
- Login step 2: `POST https://www.instant-gaming.com/en/` form `email, password, tfa_code, process=login, recaptcha_token (server-issued at step 1), usid`, header `X-IG-NONCE: <getNonce()>`.
- Secondary arm: `POST <window.accountHref> (/en/settings/)` form `process=confirm_disable_tfa_code, tfa_code, usid`, after `validate_password` returned `action:'disable'`.

**Evidence (desk):**
- 2FA form shape: `recon/authed-crawl-2026-12-15/out-20261215T121827Z/bodies/html/www.instant-gaming.com_en_.6a6b582d0cf1.html` L10079-10153. `form.ig-2fa-form` → action `/en/`, fields `tfa_code` (type=number), hidden `email`, `password`, `process=login`; `data-need-usid`.
- Client flow: `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en.js` L7569-7640 `loginSubmit('2fa')`. Serialises the 2FA form, sends `X-IG-NONCE`. On `redirect:'two-factor auth'` it copies email+password into the 2FA form and plants the server-returned `recaptcha_token` (L7625-7631). Success = no `error` and no `two-factor auth` redirect → `handleSuccessfullLogin`. `displayTwoFactorField()`/`setLoginFieldsRequiredProperty()` at L8036-8045.
- Disable arm: `ig-igv2-js-en-account.js` L2898-2982 (`validate_password` → `action:'disable'` → `confirm_disable_tfa_code{tfa_code,usid}`; `rate_limited` handling present).
- Root-cause precedent: sibling f43 (`validate_password` accepted an omitted `password`; remediated 2026-09-06 per sibling notes L3778-3781).
- Dead ground (does not cover this state): sibling cold pair on `confirm_disable_tfa_code` with 2FA **OFF** failed closed (sibling notes L3782-3786: "Definitive test = 2FA-ON + pending-disable state = operator-gated"). com2 notes.md L108: "not tested (needs 2FA enabled first)". No controlled account has ever been in the 2FA-ON login state with tfa_code variants.

**Hypothesis:** the login handler gates the TOTP check on the *presence/type* of `tfa_code` (e.g. `if (!empty($_POST['tfa_code'])) verify(...)` with a fall-through, or a loose/array comparison). A password-only attacker could then finish login on a 2FA-protected account without the second factor.
**Attacker capability:** the victim's email + password (credential-stuffing/phishing precondition), not the TOTP.
**Single variable per rung:** the form of `tfa_code` only (wrong-value control / empty / array / omitted). Email, password, recaptcha_token, usid and nonce come from the same legit step 1.
**Ceiling if true (hypothesis):** 2FA bypass at login, i.e. full account takeover on 2FA accounts given a password. Secondary arm: 2FA removal without a code in an authenticated session. The validator sets bands.

## Floor
- Victim = **D only** (throwaway, operator-owned). 4 step-2 fires + 2 disable-arm fires max. **No brute force, no code enumeration.** The control code is one fixed wrong value.
- `validate_password` / `confirm_*_tfa_code` family rate budget is about 10/h (sibling f43 POC §0.5). Space fires ≥ 60 s apart. If any response carries `rate_limited`, STOP and wait out the window.
- Restore = 2FA OFF on D at the end (state at STEP 0).

## Setup (operator)
1. D's Chrome profile → `/en/settings/` → record `window.isTwoFactorAuthActive` (expect `false`). Strict-value check: `console.log(window.isTwoFactorAuthActive === true)`. Never grep the status text (sibling trap).
2. Enable TOTP on D through the normal UI (password → scan QR into the operator's authenticator → confirm with a valid code). Re-check `window.isTwoFactorAuthActive === true` after reload. Screenshot.
3. **Positive baseline (legit login, recorded):** log D out. Log in via the UI with email+password (solve reCAPTCHA) → the 2FA form appears → enter the valid TOTP → logged in. HAR-capture both XHRs: the step-1 response with `redirect:'two-factor auth'` + `recaptcha_token`, and the step-2 success shape. Then log D out again.

## Per-rung procedure (repeat for each rung, fresh step 1 each time)
a. Logged-out D window → `/en/?showLoginBox=true` → type email+password → Log in (human solves reCAPTCHA) → the 2FA form appears. **Do NOT submit it.**
b. In the console, fire the step-2 request with exactly one `tfa_code` variation:
```js
async function cg03(tag, mutate) {
  const f = document.querySelector('form.ig-2fa-form');
  const p = new URLSearchParams(new FormData(f));          // email, password, process=login, recaptcha_token, tfa_code(as typed: empty)
  p.set('usid', document.querySelector('meta[name=ig-usid]').content);
  mutate(p);
  const nonce = await getNonce();                           // same helper the page uses
  const r = await fetch(f.action, { method:'POST', credentials:'include',
    headers:{'Content-Type':'application/x-www-form-urlencoded; charset=UTF-8','X-Requested-With':'XMLHttpRequest','X-IG-NONCE':String(nonce)}, body:p });
  const t = await r.text();
  console.log(`[${tag}] ${new Date().toISOString()} status=${r.status} len=${t.length}`);
  console.log(t.replace(/"usid":"[^"]+"/,'"usid":"<redacted>"').slice(0,3000));
}
```
(Never print `p`: it holds the password.)
c. After each rung: reload `/en/settings/`. Logged in or redirected to the login box? Record. If logged in, go to Oracle.

## Ladder
| rung | single variation (`mutate`) | expected if safe | oracle (vulnerable) |
|---|---|---|---|
| C0 control | `p => p.set('tfa_code','000000')` | `error` "Invalid confirmation code" | (control only, proves step 2 is live and the code is checked) |
| R1 empty | `p => p.set('tfa_code','')` | same error as C0, or the 2FA prompt again | no `error`, no `two-factor auth` redirect, session logged in as D |
| R2 array | `p => { p.delete('tfa_code'); p.append('tfa_code[]',''); }` | error / 500 | as R1 |
| R3 omitted | `p => p.delete('tfa_code')` | `redirect:'two-factor auth'` again (same as step 1) | as R1 |

- **Oracle (any of R1-R3):** response matches the positive baseline's step-2 success shape AND a reload of `/en/settings/` is logged in as `gamer-26e8c53` AND `window.isTwoFactorAuthActive === true` (2FA still on, so it was bypassed, not disabled).
- **Stop if:** any rung's oracle fires → stop the login ladder (don't run the remaining variants), go to Secondary arm/Restore. Any `rate_limited` or lockout → stop.
- A 500 on R2 is NOT a bypass. Record it as error-handling evidence only.

## Secondary arm: confirm_disable_tfa_code in the pending-disable state (2 fires)
Precondition: D logged in legitimately (valid TOTP), 2FA ON.
1. D → `/en/settings/` → 2FA section → "disable" → type D's password → `validate_password` returns `action:'disable'` (UI shows the code field). HAR it.
2. Console on the same page (single variable = tfa_code presence):
```js
await igPost(window.accountHref || location.pathname, { process: 'confirm_disable_tfa_code', tfa_code: '000000' }, 'CG03-D-c0');   // control
await igPost(window.accountHref || location.pathname, { process: 'confirm_disable_tfa_code' }, 'CG03-D-r1-omitted');               // omitted
```
(`igPost` from 00-run-order.md.)
- **Oracle:** r1 `success:true` while c0 is `success:false`, AND after reload `window.isTwoFactorAuthActive === false`.
- If r1 succeeded, 2FA is already off, so the restore is done.

## Restore
- If 2FA is still ON: D → `/en/settings/` → disable 2FA via the UI with password + valid TOTP. Reload. `window.isTwoFactorAuthActive === false`. Screenshot.
- Remove D's entry from the operator's authenticator app afterwards.

## On block (next single-variable experiment)
- **Likely control:** the server keeps a pending-2FA session state from step 1 and requires a valid code for any step-2 completion, independent of parameter shape.
- **Next experiment (one):** `recaptcha_token` reuse. Fire C0 twice with the SAME step-1 `recaptcha_token` (no new step 1). If the second is accepted as a real code check (not a captcha error), the server-issued token is replayable. That is a rate-limit-weakening note (sibling NEXT-QUEUE P2), NOT a bypass, and must not be extended into guessing.

## Evidence to save
`evidence/census-gap-<date>/CG-03/`: HARs (positive baseline, each rung, disable arm), console logs, settings screenshots with `isTwoFactorAuthActive` at STEP 0 / after enable / after each rung / after restore. Redact the password, email, TOTP seed/QR, cookies and usid.

## Unfired preconditions
- An attacker-side reproduction (different browser/IP, password only) is only meaningful after a bypass is observed. Not staged.
