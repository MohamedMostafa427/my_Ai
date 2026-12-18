# auth-ato lane — 2026-12-18 (hunter:auth-ato)

Desk-staged, operator-fires. Focus: login/2FA, remember-me lifecycle, reset, change_email, session invalidation, unicode email, add-login, WebAuthn. Target is heavily hardened/tested — every lead below is **net-new and evidence-grounded** (grepped against 00-DEADGROUND.md, notes.md, journal.jsonl, and sibling `~/Targets/instant-gaming.com/runsheet-*.md`). Scores = impact × exploitability × evidence (0-10). Never "confirmed"; validator sets severity.

## Fire order
| # | id | title | precondition | score | why net-new (one line) |
|---|---|---|---|---|---|
| 1 | AUTH-02 | `auto` survives emailed password RESET (ARM2) | D + operator reset (reCAPTCHA) | 6.5 | journal L84 ARM1/ARM3 revoke (changepass/logout); the `newpassword` reset handler — a different code path — was explicitly `not_run` |
| 2 | AUTH-01 | Pre-OTP session / pre-OTP `auto` issuance | TOTP on D (CG-03 session) | 6.0 | CG-03 tests step-2 code shape; this tests whether step-1 already authenticates / mints `auto` before TOTP — never reachable until TOTP-on-D |
| 3 | AUTH-04 | Set first password on SSO-only account A without step-up (T-0014) | A session | 5.0 | changepass refuted on *password* accts; the set-first-credential path on passwordless Google-SSO A is the untested T-0014 arm (f40 = passkey sibling) |
| 4 | AUTH-03 | `auto` rotation old-value replay + client-controlled expiry (ARM4/ARM5) | D | 5.0 | both lifecycle rungs `not_run` L84; "single-use rotating + theft-detect" is an inherited claim never verified on com2 |
| 5 | AUTH-05 | Login TOTP intra-window replay | TOTP on D (CG-03 session) | 4.0 | distinct from CG-03 (replay vs shape) / AUTH-01 (pre-OTP); sibling flagged fire-today, stayed gated |
| 6 | AUTH-06 | Reset email-param pollution (2nd recipient, CVE-2023-7028) | unauth + reCAPTCHA + 3/hr IP budget | 4.0 | host-poison refuted (srv-07) is a *different* mechanism; recipient-smuggling never fired on www in either workspace |
| 7 | AUTH-07 | Unicode/best-fit email collision (identity vs delivery) | register (reCAPTCHA) + owned twin mailbox | 3.0 | email canonicalization never probed on com2; sibling BS1 staged-never-fired, prereqs now met |

**Shared setup:** AUTH-01/05 ride the CG-03 TOTP-on-D enrolment (`staged/2026-12-17-census-gap/CG-03-*.md`) — fire them in that one operator session. AUTH-02/03/06 share the ~3/hr reset IP budget — coordinate. All `auto` cookie values stay 0600, never published.

## Killed hypotheses (reason)
- **CG-03 restage (login tfa_code omission)** — already staged (`staged/2026-12-17-census-gap/CG-03`). Extended by AUTH-01/05, not duplicated.
- **change_email re-auth bypass** — REFUTED journal L79 (T1-1: step-up omission/empty/array/HPP all refuted; requires current password). DEADGROUND §E.
- **Password-change session invalidation** — REFUTED journal L84 ARM1 (`changepass` revokes `auto` server-side).
- **Logout session invalidation** — REFUTED journal L84 ARM3 (`logout` revokes `auto` server-side).
- **Reset host-header / X-Forwarded-Host poisoning** — REFUTED DEADGROUND §D srv-07 (mailer base-URL fixed); sibling pwreset-crlf-cc.
- **Reset `user_id`↔`hash` token-confusion binding** — exhausted (fingerprint "Known-exhausted"); sibling pwreset-userid-binding. Card P5 says skip.
- **Reset token Referer leak** — flow kills it: `GET /en/lost-password/<uid>-<hash>/` → `302 ?process=newpassword`, token leaves the URL before the newpassword page loads 3rd-party assets (sibling §1.7 / multirecipient §2).
- **Reset token predictability / UUIDv1** — token is 32-char mixed-case alnum + unix-ts, not a UUID; uuid-insecurities card N/A (no UUID identifiers anywhere in scope).
- **WebAuthn rp.id=apex (T-0017)** — KNOWN Low, chain-blocked; re-confirmed 2026-12-16 (journal L106). No new subdomain-JS primitive on disk → no new evidence to re-stage the chain.
- **WebAuthn related-origin widening (/.well-known/webauthn)** — fired W1 2026-12-15 → 404, no related-origins list (journal L94).
- **Passkey enroll without step-up (f40)** — KNOWN Low (arsenal T-0014 Live results; DEADGROUND §E). AUTH-04 is the password sibling, not a redo.
- **Empty-password 2FA-disable (f43/finding-18)** — REMEDIATED 2026-09-06 (CG-03 note); CG-03 secondary arm covers the com2 `confirm_disable_tfa_code` state.
- **Rate-limiter XFF/IP-keying 2FA-brute probe** — brute-adjacent (floor: no brute force); XFF client-IP trust already refuted (DEADGROUND §D srv-06); needs origin-direct firing; not an ATO oracle. Dropped.
- **Cookie crypto forgery / `__Host-` prefix overwrite / padding-oracle** — PHPSESSID is an opaque well-flagged server-side session (HttpOnly+Secure+SameSite+Partitioned, journal L8); `auto` body carries a MAC (only the ts tail is unprotected → that is AUTH-03 ARM5); no base64 role/id field to tamper; no `__Host-`/`__Secure-` prefix in use. hacking-with-cookies crypto/prefix arms N/A.
- **Login SQLi / PHP param-shape (`user[]`/`pwd[]`)** — speculative, low prior on a modern PHP/Symfony `password_verify` stack; login is reCAPTCHA+X-IG-NONCE gated and a bypass would log in as a real user (floor-risky). No supporting evidence → not staged.
- **SSO mint M1/M2/M3/M6 + news valid-token replay** — operator-gated (needs linked Google/FB test identities + valid A `sso_token`); already staged in the SSO-mint lane (`memory/sso-mint-lane-status.md`, DEADGROUND §E). Not re-staged here (out of this hunter's fireable-now set; AUTH-01's on-block rung notes the auth-host alt-channel parity test).
