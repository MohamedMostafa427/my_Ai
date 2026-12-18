# OAUT-04 — mint lane M1: 2FA-response `sso_token` leak at `registerFromGoogle|registerFromFacebook` → 2FA bypass / ATO

- **Class:** oauth-to-account-takeover / 2fa-bypass (card P4.3 token leak; mint lane memory)
- **Surface:** `POST https://auth.instant-gaming.com/<lang>/register/` (and www twin) with `process=registerFromGoogle|registerFromFacebook` + `access_token`
- **Evidence pointer:**
  - `memory/sso-mint-lane-status.md` — 26 forged/garbage tokens REFUTED (M4/M5), but **M1 still open**: "no branch checks `usid` before the token check" and the 2FA gate is client-side. Decompiled app `c/q.java` extracts `sso_token` unconditionally from the mint response.
  - `notes.md:303-306` (M1/M2/M3/M6 staged); `~/Targets/instant-gaming.com/runsheet-sso-mint-forged-token-2026-12-12.md` §NEXT.
  - Consume sink for a leaked token = OAUT-03.

## Identity / precondition
- **Operator-gated:** Chrome routed so the operator can capture a **real IG-audience Google/Facebook `access_token`** from IG's own web sign-in (no forging — forging is refuted). Two controlled social identities: one linked to **A** (no 2FA) and one linked to a 2FA-ON controlled account. ≤10 requests within the ~1 h token TTL. Never craft `X-IG-NONCE` (bot-detection verdict — evasion, out of scope).

## Hypothesis
The mint response returns an `sso_token` that the app extracts unconditionally. If, when the account has 2FA enabled, the server **still returns the `sso_token` in the response body** alongside a `redirect:"two-factor auth"` signal (the gate being enforced only client-side), then a raw client ignores the gate and redeems the `sso_token` directly (via OAUT-03's consume) → **2FA bypass / ATO** with only a valid social access_token.

## Exact single variable
The linked account's 2FA state (off vs on) — observe whether the mint response body carries `sso_token` in the 2FA-ON case.

## Baseline + request
```js
// BASELINE — mint with a real IG-aud Google token on the NON-2FA account A (operator pastes {{A_GOOGLE_AT}}).
// Capture the FULL response body (DevTools) — note presence/absence of sso_token + redirect field.
fetch("https://auth.instant-gaming.com/en/register/", {
  method:'POST', credentials:'include',
  headers:{'Content-Type':'application/x-www-form-urlencoded'},
  body: new URLSearchParams({process:'registerFromGoogle', action:'register',
    access_token:'{{A_GOOGLE_AT}}', usid:'{{AUTH_USID}}'}).toString()
}).then(r=>r.text()).then(t=>console.log('OAUT-04 baseline', t));
```
```js
// M1 — same mint with the 2FA-ON controlled account's real token {{TFA_GOOGLE_AT}}. Single variable = 2FA state.
fetch("https://auth.instant-gaming.com/en/register/", {
  method:'POST', credentials:'include',
  headers:{'Content-Type':'application/x-www-form-urlencoded'},
  body: new URLSearchParams({process:'registerFromGoogle', action:'register',
    access_token:'{{TFA_GOOGLE_AT}}', usid:'{{AUTH_USID}}'}).toString()
}).then(r=>r.text()).then(t=>console.log('OAUT-04 M1', t));
```

## Oracle
- **Susceptible:** the 2FA-ON mint response body contains a non-empty `sso_token` while also signalling the 2FA step (`redirect:"two-factor auth"` or equivalent) — i.e. the token is handed out *before* the second factor is satisfied. Redeeming that token at OAUT-03's consume then yields a logged-in session for the 2FA account = bypass.
- **Not vulnerable:** the 2FA-ON response withholds `sso_token` until the TOTP is verified (empty/absent token), or returns only a challenge handle.

## Escalation ladder
1. **Baseline** (non-2FA) — confirm the mint returns an `sso_token` and learn the response shape.
2. **M1** — 2FA-ON account mint; oracle = `sso_token` present pre-TOTP. Stop-if absent (→ REFUTED, server withholds).
3. **Chain** — redeem the leaked token via OAUT-03 (clean jar) → identity-crossover shows the 2FA account logged in without TOTP. One identity read, redact, stop. Ceiling = pre-auth 2FA-bypass ATO.
- Also fire **M9a** (login-CSRF on mint — no `usid` check before token check) as a one-request side probe: drop `usid`, observe the mint still proceeds.

## Why this is NOT dead ground
- Only **forged/garbage** tokens were fired (M4/M5 REFUTED) — the positive control (a *real* IG-aud token) was never available, so M1/M2/M3/M6 were never actually tested (`sso-mint-lane-status.md`). This re-fire supplies the named new evidence: a real captured access_token + a 2FA-ON controlled account.

## Score: 7.0  (impact H — 2FA bypass / ATO · exploitability L-M — needs operator real-token capture + 2FA-ON account + Burp · evidence M — source-proven in decompiled app, server behavior unobserved)
