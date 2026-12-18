# AUTH-01 — Credential/session issued while MFA pending (pre-OTP session + pre-OTP `auto`)

**Class:** 2fa-bypass (card P2.1/P2.2 — credential-issuance-while-pending). **Status:** STAGED (desk). Operator fires, types every secret.
**Extends CG-03, does NOT dupe it:** CG-03 submits login *step 2* with a mutated `tfa_code` and checks whether the step-2 handler lets the login through. AUTH-01 submits **no step 2 at all** — it tests whether the *step-1* (password-accepted, pre-OTP) PHPSESSID is already an authenticated session, and whether `auto` (the 1-yr remember-me) is minted at the password step rather than only after TOTP. Different rejection reason (session-state issuance vs tfa_code-shape handling).

## Surface + evidence
- Login is 2-step: `POST /en/ process=login {email,password,usid}` + `X-IG-NONCE` → step-1 response `{"redirect":"two-factor auth"}` + server-issued `recaptcha_token`; client then shows `form.ig-2fa-form` and POSTs step-2 `{...,tfa_code}`.
  - Form shape: `recon/authed-crawl-2026-12-15/out-20261215T121827Z/bodies/html/www.instant-gaming.com_en_.6a6b582d0cf1.html` L10079-10153.
  - Client flow: `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en.js` L7569-7640 (`loginSubmit('2fa')`).
- `auto` is minted "on every successful password login, 1-year Max-Age" per sibling `~/Targets/instant-gaming.com/runsheet-session-lifecycle-2026-07-28.md` §1.1 — but **whether it lands at the password step or only after the OTP step is UNKNOWN** (no controlled account was ever in a 2FA-ON login state when `auto` lifecycle was characterised; journal line 84 ARMs ran on D with 2FA OFF).
- Anon baseline oracle: `GET /en/` body carries `isAuthenticated: false`; `GET /en/my-account/` unauth → `302 /en/?showLoginBox=true` (sibling runsheet §2 p1/p7).

## Identity / precondition
- Victim/actor = **D** (`gamer-26e8c53`, uid 33301295, throwaway). Operator enables TOTP on D first (same setup as CG-03 — run AUTH-01 in the CG-03 session to share the one TOTP enrolment).
- Attacker capability modelled = the victim's **password only** (credential-stuffing precondition), never the TOTP seed.

## Hypothesis
The step-1 (`process=login`, password correct) handler mints an authenticated PHPSESSID and/or the 1-year `auto` cookie **before** the TOTP second factor is submitted, so a password-only attacker reaches authenticated-only resources (or re-materialises a session from the pre-OTP `auto` in a clean jar) without ever passing MFA.

## Single variable
Whether any authenticated resource is reachable **using only the pre-OTP session state** — i.e. nothing from step 2 is ever sent. (Baseline = the full-MFA session reaching the same resource.)

## Baseline request (legit full-MFA, recorded by operator)
Log D in normally: step-1 password → step-2 valid TOTP → `GET /en/my-account/` returns `isAuthenticated: true` + D's email. HAR both XHRs and the final authed read.

## Modified request (the probe) — paste in Chrome console after step 1, DO NOT submit the TOTP form
```js
// State: D's email+password submitted, server returned redirect:'two-factor auth',
// the ig-2fa-form is on screen and has NOT been submitted.
(async () => {
  // Rung A — is the pre-OTP PHPSESSID already an authed session?
  const r = await fetch('/en/my-account/', {credentials:'include'});
  const t = await r.text();
  console.log('[A pre-OTP /my-account]', 'status=', r.status,
    'authed?', /isAuthenticated\s*[:=]\s*true/.test(t), 'len=', t.length);
  // Rung B — was a remember-me auto cookie minted at the password step (pre-OTP)?
  //   (operator reads the step-1 response Set-Cookie in the HAR; cookie is HttpOnly so JS can't see it)
  console.log('[B] check the step-1 login XHR Set-Cookie in Network for `auto=` BEFORE any step-2 submit');
})();
```

## Oracle (per `methodology/VALIDATORS.md`, 2fa-bypass)
- **Vulnerable (A):** `GET /en/my-account/` returns `200` with `isAuthenticated: true` and D's account email **while the TOTP was never submitted**. Negative control: identical request with no session → `302 showLoginBox`.
- **Vulnerable (B):** step-1 response carries `Set-Cookie: auto=<32char>@<b64ts>; Max-Age=31536000` before any step-2 request → a 1-year remember-me credential is issued pre-MFA (confirm by replaying that `auto` alone in a clean cookie jar → `200` authed, per the jar method in journal line 84 / sibling §A.1).
- **Not vulnerable:** pre-OTP `/my-account/` → `302 showLoginBox` and no `auto` in the step-1 response (both branches shown reachable in prod — this is the test-power statement).

## Escalation ladder
| rung | request | oracle | stop_if |
|---|---|---|---|
| R1 | pre-OTP `GET /en/my-account/` (above) | 200 + `isAuthenticated:true` as D | 302 showLoginBox → go R2 |
| R2 | read step-1 `Set-Cookie` for `auto=` (HAR) | `auto=` present pre-OTP | absent → go R3 |
| R3 | clean-jar replay of the pre-OTP `auto` only (jar.py, no PHPSESSID) → `GET /en/my-account/` | 200 authed as D, `auto` rotates | `auto=deleted`/302 → refuted |
| R4 | one authed read as D (`GET /en/my-account/?export_data=1`), redact, STOP | one protected record returned | — |

Stop at R1/R2/R3 oracle; do not climb past the single authed read in R4.

## Why NOT dead ground
Journal line 84 characterised `auto` lifecycle (ARM0/1/3) only on **D with 2FA OFF** — the pre-OTP state was never reachable without TOTP on D. CG-03 (staged) tests the step-2 `tfa_code` handler, not step-1 session issuance. The 2fa-bypass card's "credential-issuance-before-MFA" (P2.2) is explicitly unfired on com2. New evidence = TOTP-on-D makes the pre-OTP state reachable for the first time.

## On block
- **Likely control:** step-1 keeps a pending-2FA session flag; `/my-account/` is gated on the post-OTP flag.
- **Next single experiment:** test the **alternate channel** — repeat the full login against `auth.instant-gaming.com` (same `process=login` verb, different vhost; sibling §1.9 shows it mints `auto` independently). If the auth-host login issues an authed session/`auto` without re-prompting TOTP that www enforces → 2FA bypass via weakest channel (card ATHN-10). One login attempt, no brute.

## Floor
D only; pre-OTP reads are GET/read-only; one protected record then stop; restore 2FA OFF on D at end (same as CG-03); no code enumeration.
