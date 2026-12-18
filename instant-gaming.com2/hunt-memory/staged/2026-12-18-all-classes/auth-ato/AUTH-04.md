# AUTH-04 — Set first password on an SSO-only account without re-auth / step-up (T-0014 password variant)

**Class:** account-takeover (T-0014 add-login). **Status:** STAGED (desk). Operator fires; the password set on A is reversible.

## Surface + evidence
- **A = `gamer-e92adsdef4` (uid 33296479) is a Google-SSO customer** (`00-SURFACE.md` L10) — a passwordless account, exactly T-0014's precondition.
- `changepass` requires `oldpassword` on a password account (DEADGROUND §E "password change | REFUTED | requires current password"; sibling §1.6 fields `oldpassword,password,password2`). An SSO-only account **has no old password**, so either (a) a route sets the first credential without an old-password/step-up check (= T-0014), or (b) SSO accounts cannot set a password at all.
- `dissociateUserFromAccount` is noted to **"set a password"** when unlinking a social account (journal line 70 not_fired #8) — a candidate first-credential sink reachable from a session.
- Arsenal T-0014 (`~/.claude/arsenal/techniques/T-0014-...md`): re-auth enforced per-route by habit (change-email/change-password) but not on the passwordless-onboarding route; its Live-results row is the **passkey** variant f40 (session+usid → `passkey_register_options/verify` accepted a passkey with no pw/step-up, that key logged in from a clean jar). AUTH-04 is the **password** sibling of that same gap.

## Identity / precondition
- Actor/victim = **A** (owned, Google-SSO, no password). Attacker-model capability = an A-scoped session (models a short-lived session hijack; IG exposes no page-readable bearer, so the realistic source is a stolen cookie — the same precondition that made f40 Low/Med).

## Hypothesis
A security-sensitive first-credential mutation on the passwordless account A is accepted on the session cookie alone (no `oldpassword`, no step-up), letting a session-holder set attacker-chosen credentials → durable, offline-usable ATO that outlives the hijacked session.

## Single variable
On SSO-only A, send `process=changepass` with `oldpassword` **omitted** (hand-deleted at the wire — `$.param` never drops a key) + a new password. Baseline = the same verb on a password account requires `oldpassword` (refuted). The one change = the account is passwordless and the old-password field is absent.

## Baseline (desk, already harvested — read first)
Grep the harvested authed account bundle for a dedicated set-password / add-login verb before firing:
`recon/js-2026-12-10/www/ig-igv2-js-en-account.js` (and the 109KB account bundle) for `setPassword|addLogin|create_password|define_password|changepass|dissociate`. The verb map in sibling §1.8 lists no `setPassword` → changepass + dissociate are the candidate sinks.

## Modified request (in-page fetch, A's session)
```js
// A = Google-SSO (no password). Paste in A's authed console.
(async () => {
  const usid = document.querySelector('meta[name=ig-usid]').content;
  const b = new URLSearchParams();
  b.set('process','changepass');
  b.set('password','AuthSetProbe#2026');       // attacker-chosen new pw
  b.set('password2','AuthSetProbe#2026');
  // oldpassword DELIBERATELY OMITTED (no old pw exists on an SSO-only acct)
  b.set('usid', usid);
  const r = await fetch('/en/my-account/', {method:'POST', credentials:'include',
    headers:{'Content-Type':'application/x-www-form-urlencoded; charset=UTF-8','X-Requested-With':'XMLHttpRequest'}, b});
  console.log('status', r.status, (await r.text()).slice(0,800));
})();
```
(Rung-2 alt sink: `process=dissociateUserFromAccount` to probe the "unlink sets a password" path — single fire, read response.)

## Oracle (`methodology/VALIDATORS.md`, account-takeover)
- **Vulnerable:** response `success:true` (password set) AND, in a **clean browser**, `POST /en/ process=login email=<A> password=AuthSetProbe#2026` authenticates as A (uid 33296479) — a first credential set from a session with no step-up. Negative control: same request with no session → denied.
- **Not vulnerable:** handler demands `oldpassword` / step-up / returns `success:false` → refuted (re-auth enforced on the onboarding route too).
- **False-positive trap (T-0014):** a `success` that silently ignored the field on a password-having account — A is genuinely passwordless, so a set-and-login proves it.

## Escalation ladder (A only)
| rung | request | oracle | stop_if |
|---|---|---|---|
| R1 | `changepass` sans `oldpassword` (above) | `success:true` | `success:false`/step-up → try R2 |
| R2 | `dissociateUserFromAccount` first-credential path | password set / credential returned | inert → refuted |
| R3 | clean-browser `process=login` with the set password | authenticates as A | rejected → refuted |
Stop at R3 (one login proof). Then revert: operator removes/resets the probe password on A.

## Honest ceiling
Session → **permanent** attacker-usable credential on a passwordless account (survives the hijacked session's expiry). Precondition = a session (same as f40). Severity set by validator; the passkey sibling f40 landed Low/Med because the precondition is session compromise — expect the same band unless a page-readable bearer surfaces.

## Why NOT dead ground
DEADGROUND records `changepass` refuted **on password accounts** (needs oldpassword) and the f40 passkey variant as known. The **password-set path on a passwordless SSO account** has never been probed on com2 — it is the one T-0014 arm (set-first-credential without step-up) left untested, and A being Google-SSO-only is the exact precondition.

## On block
- **Likely control:** SSO accounts cannot set a password via `changepass` (no such UI path server-side), or the route demands a reset-token/step-up.
- **Next single experiment:** run the emailed-reset flow on A (SSO-only) — if `newpassword` sets a password on an account that never had one, that is the same primitive via the reset channel.

## Floor
A only (operator-owned); reversible — operator resets/removes the probe password after R3; no other account touched; no login into any real user.
