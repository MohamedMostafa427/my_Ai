# AUTH-05 — Login TOTP intra-window replay (same valid code reused in a 2nd login)

**Class:** 2fa-bypass (card P2.3 / Pattern 2 — OTP not invalidated after use). **Status:** STAGED (desk). Operator fires, types the TOTP. **Extends CG-03/AUTH-01** (different mechanism: code *replay*, not shape-omission or pre-OTP session).

## Surface + evidence
- Step-2 is `process=confirm_tfa_code {tfa_token,tfa_code,usid}` (sibling mfa-bypass runsheet §1; TOTP via Google Authenticator, PHPGangsta manager).
- Sibling mfa-bypass runsheet §5 Q6/P4: "PHPGangsta default keeps **no used-code store** (±1 window, hashEquals) → a captured login code is likely reusable for ~30-90s unless the IG wrapper tracks consumed slices." **Never fired** (operator-gated on a 2FA-on owned account).
- Rate limit is 10/hr IP-keyed (sibling §2 Pattern 1) — this probe uses exactly **2 logins**, far under it.

## Identity / precondition
- **D** with TOTP enabled (same enrolment as CG-03/AUTH-01 — run in that session). Operator types the one code twice.

## Hypothesis
The login step-2 handler does not record consumed TOTP slices, so the same valid code authenticates a second, independent login within its validity window → a captured/observed code is replayable.

## Single variable
Reuse the **identical** `tfa_code` value in a second fresh login; everything else (email, password, a fresh step-1 `recaptcha_token`/usid/nonce) is re-minted legitimately.

## Baseline + modified (operator)
```
1. Log D out. Login #1: step-1 password (solve reCAPTCHA) → step-2 with valid TOTP code C → logged in. Record C and UTC second.
2. Immediately (within ~30s), log D out. Login #2: fresh step-1 password → step-2 with the SAME code C.
```
Step-2 console helper (reuse CG-03's `cg03`-style sender; here `mutate` sets the reused code):
```js
// after step-1 of login #2, 2FA form shown, DO NOT type a new code:
p => p.set('tfa_code', 'C')   // C = the exact code accepted in login #1
```

## Oracle (`methodology/VALIDATORS.md`, 2fa-bypass)
- **Vulnerable:** login #2 accepts C (no `error`, no `two-factor auth` redirect, `/en/settings/` logged in as D) while C was already consumed by login #1 = no used-code tracking.
- **Not vulnerable:** login #2 returns "Invalid confirmation code" / re-prompts = code single-use within the window.
- Negative control = CG-03's C0 (a fixed wrong code → "Invalid confirmation code"), confirming the code check is live.

## Escalation ladder
| rung | request | oracle | stop_if |
|---|---|---|---|
| R1 | login #2 step-2 with reused C | #2 authenticates on the already-used code | rejected → refuted |
| R2 | one authed read as D to confirm session, redact, STOP | one record | — |
Low volume: exactly 2 logins. No brute, no code enumeration.

## Honest ceiling
Low-Med — a reused code authenticates a second session; requires the attacker to observe/capture one valid code in-window (phishing/MITM precondition). Validator sets the band; do not inflate to ATO.

## Why NOT dead ground
Never fired on com2 (no account was ever in a 2FA-ON login state). CG-03 tests `tfa_code` *shape* at step-2; AUTH-01 tests the *pre-OTP session*; this tests *replay of a valid code* — three distinct rejection reasons. Sibling flagged it SURVIVED/fire-today but it stayed operator-gated.

## On block
- **Likely control:** IG wrapper tracks consumed TOTP slices.
- **Next single experiment:** none — if single-use holds, close Pattern 2 permanently (log the clean negative).

## Floor
D only; 2 logins; operator types the code; restore 2FA OFF on D at end (shared with CG-03/AUTH-01); never a third-party account.
