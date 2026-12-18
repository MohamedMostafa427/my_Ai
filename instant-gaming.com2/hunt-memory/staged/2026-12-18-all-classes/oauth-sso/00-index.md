# oauth-sso hunter — index (2026-12-18)

Desk-only staging. No traffic sent. Operator fires every request. Controlled accounts only (A / B=ladnnin read-only
never-fire / D=gamer-26e8c53 / throwaway gamer-d0524d0). Scores = impact × exploitability × evidence (0-10).

## Fire order (surviving leads)

| # | ID | Lead | Gate | Score | File |
|---|----|------|------|-------|------|
| 1 | OAUT-01 | `redirect_to` open-redirect → post-login `sso_token`/session leak on `/user/connect/discord` (rung 1 = logged out) | rung1 unauth; full chain = operator + 1 controlled Discord | 7.5 | OAUT-01.md |
| 2 | OAUT-03 | news SSO consume with a VALID `sso_token` — T4 bearer-vs-bound ATO + replay/TTL/post-auth redirect | operator captures 1 live A `sso_token` | 8.0 | OAUT-03.md |
| 3 | OAUT-04 | mint lane M1: 2FA-response `sso_token` leak at `registerFromGoogle/Facebook` → 2FA bypass | operator real IG-aud token + 2FA-ON controlled acct + Burp | 7.0 | OAUT-04.md |
| 4 | OAUT-05 | Discord account-link CSRF (missing `state`) → attacker Discord bound to victim → login-as-victim | operator + 2 Discord accts + victim-browser (controlled D) | 6.0 | OAUT-05.md |
| 5 | OAUT-02 | `guild_id` param injection into the server-built Discord authorize URL (`context=discord_bot_guild`) | authed (D first; not B) — read-only 302 observation | 5.5 | OAUT-02.md |
| 6 | OAUT-06 | Twitch implicit-flow callback `/tools/twitch_oauth_callback.php` — reflection / open-redirect / XSS; chains to T-0017 | rung1 unauth; full flow = controlled Twitch acct | 4.0 | OAUT-06.md |

Suggested parallel fire now (no extra setup): OAUT-01 rung1 (logged out), OAUT-06 rung1 (logged out), OAUT-02 rung1 (D).
Operator-setup-gated (queue): OAUT-03 (1 A token), OAUT-04 (real social token + 2FA acct), OAUT-05 (2 Discord accts), OAUT-01 rung2+ (1 Discord acct).

## Killed / not-staged (with reason)

| Hypothesis | Kill reason |
|---|---|
| www `/en/?redirect=` + `redirect_url/return/returnUrl/url/next/continue/redirectTo` + `b:base64` open-redirect | REFUTED notes.md:401 (all param names, incl. YouTube-allowlist recheck, not processed / stripped) |
| `/en/create-an-account/?redirect=` open-redirect | REFUTED notes.md:401 (stripped to `/en/?showLoginBox=true`) |
| auth-host `redirect=`/`redirectTo=` (plain + b:base64 + userinfo/suffix/protorel/backslash) | REFUTED notes.md:322-325 (f07-parity: off-origin coerced to bare auth origin) |
| news consume `redirect=` with **invalid** token (unauth half) | REFUTED notes.md:314 (ignored pre-valid-token) — valid-token half kept as OAUT-03 |
| OLD `redirect=` param on `/user/connect/discord` | REFUTED sibling runsheet-discord-surface-2026-08-02.md:313-325 (Discord redirect_uri hardcoded; IG host-allowlisted) — the **renamed** `redirect_to` is OAUT-01, different variable + server-side refactor |
| `handleSuccessfullLogin` client sink (`window.location=url` + sso_token, no host check) | REFUTED notes.md:334 on www (`after_signup_url` only ever receives a server-sanitized value) — relevant only as the OAUT-01 chain target |
| Forged Google ID tokens (alg:none / self-signed RS256 / HS256-keyed) at the mint | REFUTED (M4/M5) memory/sso-mint-lane-status.md — no positive control; do not re-fire forged tokens |
| FB garbage token / `confirm_email` without step 1 | REFUTED/state-bound (sso-mint-lane) — needs a real FB step-1 (folds into OAUT-04 family) |
| `/discord/bot/guilds/{guild_id}/` DELETE/BOLA | out of oauth-sso class (access-control, destructive) + sibling-characterized — not this hunter |
| CSRF on `/en/discord/me` (usid omission) | REFUTED (csrf_error; usid enforced) 00-DEADGROUND.md §B / sibling |
| JWT forging on api./clutch/mobile | fingerprint known-exhausted; no first-party JWT is exposed to a client we hold (api. auth independent of www cookie; clutch /v1 invite-gated; mobile = thin WebView, no bearer) — no JWT artifact to tamper |
| SAML | class not present — no SAML surface anywhere on the estate |
| WebAuthn rp.id=apex (T-0017) / passkey enroll w/o step-up (f40) | KNOWN Low, chain-blocked (no `*.instant-gaming.com` JS primitive); re-opens only if OAUT-06 yields www-origin XSS |
| auth `/en/sign-in/discord/?redirect=` | REFUTED notes.md:323 (coerced to bare auth origin) |

## Notes for the validator
- Every open-redirect oracle = the **302 `Location` response header read in DevTools Network on a fresh connection**; `fetch(..., {redirect:'manual'})` returns an opaque response in JS, so the Location is read from the Network log, not from the JS return value.
- OAUT-03 T4 is the one with a true cross-identity ATO oracle; cap at ONE redacted identity read.
- Nothing here sets severity or says "confirmed" — discovery only.
