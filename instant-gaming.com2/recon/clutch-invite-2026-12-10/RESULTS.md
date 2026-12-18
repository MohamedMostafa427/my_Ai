# Results — clutch /invite unauthenticated hunt (2026-12-10, FIRED)

Operator: "fire and dont stop i give u all the permision" → operator-fires gate lifted; Floor kept
(no brute-force, no PII, no DoS, no state-change, benign impossible codes, stop-at-proof).
~50 manual low-volume requests (curl, Chrome-UA, no cookies, ~1.2–1.5s spaced). Raw: `fire1/`..`fire6/`.

## Verdict: unauthenticated surface is HARDENED — NO reportable finding
Every reachable-without-a-valid-code lane is **refuted** or **Informational/unreached**. The new JVM/Railway
clutch rebuild carries IG's estate-wide mature posture (parameterized queries, server-side gates, allowlisted
params, clean typed validation, uniform error envelope, no stack traces, no CORS, tight CSP).

| Lane | Verdict | Evidence |
|---|---|---|
| **SQLi on `code`** (`valid` boolean sink, T-0004) | **REFUTED** — `IGQZ9'` / `' OR '1'='1` / `' OR '1'='2` all byte-identical `200 {valid:false}`; unbalanced quote no-break; `code` as number/array → clean `400 invalid_json` (no stack trace); `OR 1=1-- -` CF-WAF-blocked at edge. Parameterized/typed JVM/JDBC lookup. | fire1 b1–b4, fire2 c0–c5 |
| **Download gate bypass** (T-0011) | **REFUTED** — invalid code → `403 invitation_invalid`; gate enforced server-side, no blind URL mint. | fire1 b5 |
| **Malformed-body stack-trace disclosure** | **REFUTED** — non-string `code` → clean `400 invalid_json`, uniform envelope, no JVM/SQL leak. | fire2 c2,c3 |
| **check/download twin asymmetry** (T-0010) | **REFUTED** — both enforce validity (200 valid:false vs 403 invalid) for the same invalid code. | fire1 b0,b5 |
| **Method tamper** (codes-in-URL) | **REFUTED** — `GET /v1/invitations/check?code=` → `405 method_not_allowed` (POST-only). | fire3 mt_get_check |
| **`/v1/*` route grammar** | **NOT-LOCATED (unauth)** — `/v1/accounts/{register,login,me,signup,create}`, `/v1/auth/register`, `/v1/invitations/{claim,accept,redeem}`, `/v1/sharing`, `/v1/game_database`, `/latest.yml` → uniform `not_found` 404. | fire3 |
| **`GET /v1/updates/check`** (net-new LIVE) | **INFO only** — `?version=<semver>&platform=windows[&channel=stable\|beta\|dev]` → `200 {update_available:false, current_version_status:ok}`; NO url/version/infra; platform allowlist = `windows` (others 422); unknown channel → `404 unknown_channel`; version semver-validated. No injection. | fire3 upd_check, fire4, fire5 |
| **Enumeration / entropy** | **UNREACHED** — server discloses no format/length rule (90-char / UUID / 8-char / grouped / unicode all → `200 valid:false`); no `RateLimit-*` headers; no throttle at ~50 req manual vol. Keyspace uncomputable w/o a valid code; **will not brute-force** (Floor). | fire6 f0–f5 |
| **CORS / cache** | **NEGATIVE** — no ACAO (credentials:omit anyway); `no-store`, `cf-cache DYNAMIC`. | all .hdr |
| **Over-fetch** | `/check` returns extra `reason` field (`"invalid"`); client discards. Valid-state over-fetch (bound email/inviter/expiry) **UNREACHED** (needs valid code). | all /check bodies |

## Response-shape reference (for the next session)
- `POST /v1/invitations/check {"code"}` → `200 {"valid":bool,"reason":"invalid"|?,"email_bound":bool}` (invalid/missing/null → valid:false; non-string → `400 invalid_json`).
- `POST /v1/invitations/download {"code"}` → invalid → `403 {"error":{"code":"invitation_invalid"}}`; valid → (unseen, needs code) presumably `{"url"}`.
- `GET /v1/updates/check?version=&platform=windows&channel=` → `200 {channel,update_available,mandatory,current_version_status,checked_at}`.
- Fingerprint: JVM/HikariCP, Railway cdg1, CF-fronted, CF-WAF blocks SQL-keyword payloads (`OR 1=1`,`-- `).

## BLOCKED — needs operator input to go further (the remaining high-value lanes)
All gated on a **valid invitation code** (not held; Floor forbids guessing/borrowing a real user's):
1. **Valid-state `/check` over-fetch** — does a valid/bound code leak the bound email / inviter / expiry on the wire?
2. **`/download` installer-URL disclosure** — valid code → `{url}`; is it a signed/bucket/internal URL (infra leak) or a plain public CDN link (intended)?
3. **Email-binding bypass → invite hijack** (T-0010/M-0007) — needs TWO operator-owned codes self-bound to mailbox B + the register route.
4. **Jackson mass-assignment at register** — needs the `/v1/accounts/*` register route (not located unauth) + a valid code.

→ Operator options: supply a valid Clutch beta code (or self-mint two bound to our mail.tm mailboxes if the operator has a beta account that issues invites), OR point to a **public** Clutch installer so `/v1/accounts/*` can be mapped by static reverse (Floor-safe — public asset).
