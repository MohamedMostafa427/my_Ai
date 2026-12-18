# Runsheet — clutch.instant-gaming.com /invite (closed-beta invite API)

**Created:** 2026-12-10 · **Status:** ⚠️ **FIRED+REFUTED 2026-12-10** — the entire UNAUTH surface (Blocks 1–4,6) is HARDENED, NO finding (SQLi on `code` byte-identical/parameterized; re-verified from raw this session; see `recon/clutch-invite-2026-12-10/RESULTS.md`). **Do NOT re-fire Blocks 1–4/6.** Only Block 5 (register-flow) + the 4 valid-code-gated lanes remain, all **BLOCKED on a valid beta invite code** (operator must supply/self-mint one). Original staged plan preserved below for the valid-code path.
**Surface map:** `recon/clutch-invite-2026-12-10/FINDINGS.md` · **Staging workflow:** wf_926b0c61-050 (5 lanes, adversarially verified).

## Target contract (unauth; client `credentials:'omit'`, no cookies)
- `POST /v1/invitations/check` `{"code":<s>}` → `{valid:bool, email_bound:bool, …client-discarded fields}`
- `POST /v1/invitations/download` `{"code":<s>}` → `{url:<s>}`; browser then `location.assign(url)` if `^https://`
- Stack: **JVM / HikariCP (SQL DB) / Railway (cdg1) / CF**. Uniform JSON 404 = `{"error":{"code":"not_found","message":"Route not found.","request_id":…}}`.

## Floor (every rung)
Operator fires each request · manual/low-volume/surgical · **NO brute-force / keyspace enumeration / scanners / DoS** ·
benign *impossible-code* markers only (`IGQZ9…`, `BBHUNT-INVALID…`) · **stop at the first throttle** ("Try again in a few
minutes" / 429) — a throttled 5xx is NOT a SQL oracle · **one redacted record then halt** · controlled accounts only ·
never fetch a returned installer binary · never fire a payload that could match/consume a **real** invitation.

## Prior-art (cite; NOT dupes — clutch was rebuilt Go+Fastify → JVM)
- sibling **finding-05**: SQLi disproven on the OLD Go `/download/verify` **email+password** form behind a keyword-WAF → does NOT transfer to the new JVM `code` endpoint.
- sibling **finding-19**: OLD Fastify `GET /api/health` version leak → now 404 (remediated-by-rebuild).

---

## BLOCK 1 — Injection on `code` (PRIMARY) · ceiling **High** (unauth SQLi → arbitrary DB-metadata read)
*One injection point, three oracles (error / boolean / timing) → report as ONE finding at the highest rung reached.*
`/check` is an idempotent read (validating does not consume a code). Whole confirm ≤6 req; read-proof ≤3 more; then STOP.

- **B1.0 baseline** (1): `POST /v1/invitations/check` `{"code":"IGQZ9"}` → expect `200 {"valid":false}`. (Also: inspect RAW body for over-fetched fields; grep headers for `RateLimit-*` — feeds Block 3.)
- **B1.1 error/syntax oracle** (2): `{"code":"IGQZ9'"}` (odd quote → expect break: 500 / distinct error) then `{"code":"IGQZ9''"}` (even → **must heal** to `200 valid:false`). The odd-breaks/even-heals pair is the string-context oracle. **Capture exactly ONE 500 body**, redact, grep for `org.postgresql.*PSQLException` / `org.hibernate` / `java.sql.SQLException` / `HikariProxy` / Java frames = **infra-disclosure sub-finding** + names the DBMS. A lone 500 without the even-heal is inconclusive.
  - **B1.1-twin** (1): fire the SAME odd quote `{"code":"IGQZ9'"}` at `/download` and diff vs `/check` → divergent status = separately-(mis)parameterized path (T-0010). *Impossible code only — no mint/consume risk.*
- **B1.2 boolean pair** (2): `{"code":"IGQZ9' OR '1'='1"}` → **VULN = `valid:true`** (impossible code can only flip true via injected logic — not echo) vs `{"code":"IGQZ9' OR '1'='2"}` → must stay `valid:false`. Deterministic ×2. Cross-confirm with `email_bound` as a 2nd DB-produced boolean (kills coincidental-always-true FP).
  - Robustness if a trailing clause swallows OR: `{"code":"IGQZ9' OR 1=1-- -"}` vs `… AND 1=2-- -"}` (try `#` if `-- ` stripped).
- **B1.3 DBMS fingerprint** (1-2, only if B1.2 confirms): PG `{"code":"IGQZ9' OR 5::int=5-- -"}` / `… 'a'||'b'='ab"}`; MySQL `… CONCAT('a','b')='ab"}`.
- **B1.4 read-primitive PROOF on NON-PII metadata** (≤2-3): PG `{"code":"IGQZ9' OR SUBSTRING((SELECT version()),1,1)='P'-- -"}` (expect true) vs `='Z'` (expect false). Proves **arbitrary read = High** without touching any user row. **1-2 char comparisons ONLY — do NOT loop to extract whole strings (that is enumeration).** Then **STOP**.
- **B1.5 time-based = FALLBACK ONLY** (≤5, only if B1.1/B1.2 inconclusive AND engine named): `{"code":"IGQZ9' OR 1=(SELECT 1 FROM pg_sleep(3))-- -"}` vs `pg_sleep(0)`; ≤3s, scalar subquery (once, not per-row), **never looped/concurrent** (non-DoS). One metadata bit then STOP.
- **DROPPED:** real-invitation bound-email read (post-proof PII wandering); stacked-query/RCE = reference-only (improbable on managed Railway PG, needs explicit operator approval).
- **Severity:** Medium (boolean/syntax injection proven, CWE-89) → **High** (metadata read demonstrated). A bare valid/invalid flip is still Medium, not Info.

## BLOCK 2 — Download-gate bypass + installer-URL disclosure (T-0011) · ceiling **Info–Low**
*Does `/download` mint a URL without re-checking the code (client-side-only beta gate)? Is the URL a leak?*
NB non-browser client may hit CF bot-mgmt (lacks `__cf_bm`) → treat a CF JS-challenge/403 as **blocked-by-control**, not refutation.

- **B2.0** (1): `/check {"code":"bbtest-invalid-0000"}` → `valid:false` (baseline).
- **B2.1** (1): `/download {"code":"bbtest-invalid-0000"}` → **VULN = `200` carrying a `url`** (gate ignores validity). **KILL-SWITCH = 4xx / semantic reject with NO url** (`invalid_code`/`not_found`/`valid:false`) = enforced. **Disambiguate:** the generic `{"error":{"code":"not_found","message":"Route not found."…}}` = wrong path/method → re-check the request line, NOT the kill-switch.
- **B2.2** (≤2): `/download {"code":""}` and `{}` → still a url? = fully open to any caller. Stop after first mint.
- **B2.3 URL analysis** (0 req — inspect the string, NEVER fetch it): signed markers (`X-Amz-*`, `GoogleAccessId`, SAS `sig=&se=`, `?token=`), object-store host revealing bucket/account, or `/internal|/staging|/rc/` path = disclosure (Low). Plain public CDN = intended (Info). **Do NOT GET an out-of-scope object-store host** (G-Tripwire); only a `*.instant-gaming.com` host may take ONE benign liveness GET.
- **B2.4 open-redirect** (≤2, only if host steerable): does a marker in `code` reflect into the url **HOST**? mass-assign `{"code":"…","url":"https://<you-own>/","redirect":"…"}` honored? `^https://` client guard caps impact at off-site phishing (no `javascript:` pivot). Browser demo = operator's OWN browser, `console.log` marker, **never** a native dialog, host you control.

## BLOCK 3 — Rate-limit / enumeration weakness (bounded) · ceiling **Informational–Low**
*Characterize the control gap with a HANDFUL of requests. The keyspace is proven by CALCULATION, never by traffic.*

- **B3.0** (1): `/check {"code":"BBHUNT-INVALID-DO-NOT-EXIST-0001"}`, read **all** headers+status. Classify limiter: **origin app** (`x-railway-request-id`+`x-hikari-trace` on any 429) vs **CF edge** (`cf-mitigated`/`cf-ray`, challenge body, no railway/hikari). Note any `RateLimit-*`/`Retry-After`. Run from a CF-clean context.
- **B3.1** (≤3-4, only if no limit advertised): resend same code → report as **lower bound** (">=N req/window accepted"), NEVER "limit is weak". Stop at first throttle.
- **B3.2 format/entropy** (≤3): over-length `{"code":"<~90 benign chars>"}` → server length rule? (client maxlength=40 is cosmetic). Charset probe `{"code":"BBHUNT test.code/e-0001"}` (benign punctuation, **NO SQL metachars** — that's Block 1). `{}`/empty → required-field rule. Disclosed rule → keyspace `C^L` on disk. Honest: no disclosure + no valid code = entropy **UNREACHED**, not refuted.
- **B3.3 limiter-key spoof** (≤3, ONLY if B3.0 found an ORIGIN 429 at small N): resend past N with `X-Forwarded-For: 203.0.113.7` (leftmost) → `200` reset = spoofable key. Fallback `True-Client-IP` / `X-Real-IP`. TEST-NET-3 only; stop at first reset (proving it IS the finding — never scale).
- **B3.4** `/download` limiter asymmetry — coordinate with Block 2, don't double-fire.

## BLOCK 4 — `/v1/*` route-grammar map (ENABLER, Info) · M-0002/M-0006
*Hand-curated ~12 routes, `{}` body, ONE request each, stop-on-hit. NOT a wordlist/scanner. No object-id iteration.*

- **B4.0 calibrate oracle both ways:** known-good `/v1/invitations/check {}` → non-404; known-absent `/v1/zzz-nope {}` → not_found envelope.
- **B4.1 probe:** `/v1/accounts/{register,login,me,signup,create}`, `/v1/invitations/{claim,accept,redeem,register}`, `/v1/updates/{check,latest}`, `/v1/sharing`, `/v1/game_database`, `/v1/auth/register`. **EXISTS = any non-uniform-404 carrying the app JSON shape** (`request_id`==`x-request-id`); capture a 400 body (= register schema for Block 5). Record "not located", never "absent" (wrong-method hits 404 too). **Highest value: `/v1/updates/*`** (unauth update manifest may leak version + installer URL → ties to Block 2). Any 200-with-data route → one record, STOP, escalate under its own hypothesis.

## BLOCK 5 — Register-flow bugs (OPERATOR-GATED) · ceiling **Medium** (→ High if reader-honored privilege)
**Gate:** needs (a) Block 4 to locate an **unauthenticated** register route AND (b) an **operator-held email-bound code, self-bound to mailbox B** — mint **TWO fresh** codes (control + variant) to avoid the single-use confound. If the operator cannot self-bind a code → **UNREACHED-UNVERIFIED; never use a real user's bound code** (stealing their slot = destructive).

- **B5.1 email-binding bypass (T-0010):** R0 register `clutch-b@euploading.com` + B-bound code1 (control, expect success). R1 single-variable: register `clutch-a@euploading.com` + B-bound code2 → `201`==control = binding-blind. **R2 M-0007 reader check:** login / `GET /v1/accounts/me` as A → if A holds the reserved slot/session = **bypassed** (impact); if a reader re-enforces = control-gap only. One proof, stop.
- **B5.2 mass-assignment (Jackson):** baseline (legit fields) vs +`{"role":"admin","is_staff":true,"email_verified":true,"beta":true,"plan":"pro"}`. **Confirm via `GET /me` server-side** (Spring ignores unknowns silently → a clean 200 ≠ "closed"; response echo ≠ proof). Try JSON **and** query-string **and** form-encoded delivery. Isolate one field. Observe the bind, **never exercise** the privilege.
- **B5.3 second-order claim/activate (M-0007):** only if a distinct finalize route exists and B5.1 was binding-enforced.
- **B5.4 over-fetch with a VALID code:** raw `/check` response → bound email/inviter/expiry leak? One redacted record, stop.

## BLOCK 6 — Infra-misc tail (Info; one Low) · twin-H6
- **GET method-tamper** (the real Low): `GET /v1/invitations/check?code=zzzz-invalid-0000` → `200` JSON = verb confusion + codes pushed into URL logs/CDN cache. (vs 405/not_found = enforced.)
- **CORS** single header read: `Origin: https://evil.example` on `/check` → reflected `ACAO`? `credentials:'omit'` caps at **Info** regardless (browser gains nothing a server fetch lacks). Cache: passively read `cache-control`/`cf-cache-status` (recon shows no-store/DYNAMIC → expect clean).

## DROPPED (desk-refuted / not realistic)
SQLi list-value→injection (TSDB-specific, scalar Jackson field); JSON dup-key parser-differential (one JVM parser); fragment `/invite#<code>` DOM-XSS (value-sink + CSP `default-src 'none'; script-src 'self'` refute it).

---

## ⇢ FIRST BATCH — read-only, no valid code, Floor-safe (fire to confirm/refute the top leads)
~6 single-variable requests, all to `POST /v1/invitations/{check,download}`, header `Content-Type: application/json`, **no Cookie**:
1. `check {"code":"IGQZ9"}`  — baseline (valid:false shape + raw over-fetch + rate-limit headers)
2. `check {"code":"IGQZ9'"}` then `check {"code":"IGQZ9''"}`  — SQLi syntax oracle (break/heal) + capture any JVM stack trace
3. `check {"code":"IGQZ9' OR '1'='1"}` vs `check {"code":"IGQZ9' OR '1'='2"}`  — **headline boolean-SQLi confirm** (valid flips true vs false)
4. `download {"code":"IGQZ9"}`  — download-gate bypass test (does it mint a `url` for an invalid code)

Decisive: either confirms **SQLi (High)** ± **gate-bypass**, or cleanly refutes the top leads. Stop instantly on any throttle. Proxy on.
