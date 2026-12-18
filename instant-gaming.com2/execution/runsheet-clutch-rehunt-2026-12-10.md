# Runsheet — clutch.instant-gaming.com REHUNT (2026-12-10, round 2)

**Created:** 2026-12-10 · **Status:** ⏳ PARTIALLY FIRED (round-3 2026-12-10, read-only discovery slice).
> **ROUND-3 UPDATE (`recon/clutch-deep-2026-12-10/RESULTS.md`, 40 read-only GETs):** Batch A (mgmt/debug) + Batch C
> (source-maps) FIRED → **all 404 / clean-negative** (no `/actuator*`, no `/v3/api-docs`, no `/swagger-ui`, no
> `/debug/pprof` | `/debug/vars`, no `/graphql`, no `.map`). ⇒ Batch A+C are DEAD; the Go-vs-JVM stack is NOT settleable
> via a public mgmt endpoint (settle it via Batch D's Content-Type-415 probe instead). `GET /v1/updates/download`=404
> (Batch B download-route dead). **NET-NEW (not in this runsheet): `sharing` = `GET /v1/shares/{token}` (+ POST .../events,
> .../reports) and `game_database` = `GET /v1/games/{id}` + `/v1/games/search?q=` — see RESULTS.md "STAGED" ladder.**
> Remaining fireable here: **Batch B1/B2** (channel-confusion, version-boundary) and **Batch D/E** (parser/verb/CT-415/
> NoSQL/time-based). Batch B3 static-feed filenames low-prob (corpus shows bespoke JSON, not electron/Squirrel).
> **ESCALATION 2026-12-11:** games-search `/v1/games/search?q=` injection **REFUTED** (tokenized index; `por%tal`/`por_tal`→0
> vs `portal%`→10; not LIKE/SQL). Sharing read+write **UNREACHED, blocked on a valid token** (no format oracle; token-first
> validation). **Batch B1 channel-confusion = BENIGN** (sibling: release table empty every channel/version — NOT a finding);
> close it. **Batch D delegated to the sibling session "Rehunt on clutch"** (deconflicted — I own shares+games-search).
> **⚠ clutch app RATE-LIMITER IS REAL** (`POST /v1/invitations/check`→`429 {code:rate_limited}` retry-after:4, app-level;
> round-1 "no throttle" = slow pacing). Two sessions share ONE origin budget → **never fire simultaneously, pace ≥2s, stop-at-throttle.**
> Sibling net-new live (Info): `/healthz`, `/readyz{database,migrations}`, `/v1/updates/releases{[]}`.
> **BATCH D COMPLETE 2026-12-11 (sibling session, paced 2.5s, zero throttle) → ALL REFUTED:** Content-Type strict (415) ·
> JSON parser strict (single-quote/unquoted/comment/trailing-comma/BOM/concat/garbage→400; dup-keys last-wins) ·
> **mass-assign DEAD** (unknown fields on /check+/download→400; decoder rejects unknowns ⇒ register overbind likely dead
> if same decoder) · NoSQL/type strict (code→400) · single-method verbs (405+allow, HEAD on GET, no CORS). **Stack LEANS GO**
> (BOM-not-skipped + strict-unknown-field + healthz/readyz + region.worker trace; 415 lone Spring tell). ⇒ invitations
> parser/verb/mass-assign/NoSQL lane CLOSED. Only **Batch E** (WAF-evasion + single-shot time-based, low-prior) + the
> token/code-gated lanes remain. **Orchestrator (this session) FIRED the net-new /v1/games/* ORDER-BY/filter/sub-resource lane → REFUTED**
> (search binds only `q`; all other params ignored incl. invalid-column dropped-not-errored; `{id}`=int-keyed public IGDB
> reader, no slug/sub-resources). ⇒ **clutch unauth no-token/no-code surface EXHAUSTED, no confirmed finding.** Residual
> gated on a share token (sharing IDOR + report-XSS) or invite code (4 invitations lanes).
**Supersedes-for-untested-ground:** `runsheet-clutch-invite-2026-12-10.md` (round 1, FIRED+REFUTED unauth surface).
**Recon basis:** workflow wf_fb7660b0-2e1 (5 streams: installer-hunt / wayback-urlscan / github-dork / framework-planner / gap-auditor). Zero target traffic.

## Why a round 2 (what round 1 left untested)
Round 1 soundly refuted inline single-quote boolean SQLi on `code` (byte-identical 55B 200s that reached the app) and the client-side download gate. But it **overstated** "surface HARDENED" in three ways, and never touched several surfaces:
1. **Comment/UNION SQL was CF-EDGE-BLOCKED, not app-refuted** (fire2 c0/c1 → 403 CF HTML, no x-hikari-trace). App behaviour on those payloads is UNOBSERVED = blocked-by-control. No single-shot time-based probe was ever fired.
2. **check/download twin-bypass is UNREACHED, not refuted** (only the invalid-code case was tested; the real twin needs a valid/bound code).
3. **Never probed:** management/debug endpoints (`/actuator/*`, `/v3/api-docs`, Go `/debug/pprof/*`), the full `/v1/updates/*` grammar, Content-Type/parser confusion, verb/OPTIONS matrix, NoSQL/operator injection, source-maps under `/pages/assets/`.

## Fingerprint corrections (write-back from this pass)
- **`x-hikari-trace` does NOT rotate per request** (round-1 FINDINGS claim was wrong). It is `<railway-region>.<4char-worker>`, STABLE per worker: `cdg1.e9jw`×73, `cdg1.8vsn`×3 (invite dir), `zrh1.3dmv` on /health+/api/health (active-recon). ⇒ multi-region (Paris cdg1 + Zurich zrh1), ≥3 workers; health routes appear region-split. It is an instance fingerprint.
- **Stack is Go-vs-JVM AMBIGUOUS — the two analysts disagree; let the probes settle it, do not assume.**
  - *JVM/Spring Boot 3.x case (framework-planner, HIGH conf JVM / MED Spring):* HikariCP default pool, Jackson SnakeCase, java.time nanosecond serialization, Spring-style auto `allow:` + static-resource caching + security-filter header set.
  - *Go case (gap-auditor):* `x-hikari-trace`=region.worker (not a JDBC pool), 9-digit nanosecond `checked_at`=`time.Now()` RFC3339Nano, `invalid_json`=encoding/json type-mismatch, `validation_failed` field→message map=go-playground/validator.
  - **Decisive settlers (Batch A):** Spring responds at `/actuator/*`|`/v3/api-docs`|`/swagger-ui`; Go responds at `/debug/pprof/`|`/debug/vars`. One batch settles it. (A form-Content-Type → 415 also leans Spring.)
  - Implication: Block-5 register over-binding must be framed per the confirmed stack (Jackson FAIL_ON_UNKNOWN_PROPERTIES=false vs Go encoding/json drops-unknowns-unless-DisallowUnknownFields).

## OSINT verdict (code-free installer-reverse is DEAD)
No public copy of the Clutch Windows installer exists in any third-party source (web/mirror/sandbox/VT/archive/urlscan/github). Closed beta, zero public footprint. gaming-cdn.com (IN SCOPE) is the probable `{url}` host. No VT/urlscan/Shodan/Censys API key in env (flag: operator supply a VT key if the installer ever surfaces → behaviour report leaks embedded URLs without downloading). archive.org was in a global outage this pass (Wayback = unreached, not clean-negative; a prior pass recorded zero snapshots). ⇒ the only code-free routes to the unmapped register grammar are `/v3/api-docs`/`/actuator/mappings` (Batch A) and source-maps (Batch C).

---
## FLOOR (every rung — unchanged from round 1 + pass-specific)
Operator fires each request · manual/low-volume/surgical, ~1.2–1.5s spaced, proxy/raw captured to `recon/clutch-rehunt-2026-12-10/` · **benign impossible-code markers only** (`INVALIDTEST01`, `BBHUNT-INVALID-0000`) — never a payload that could match/consume a REAL invitation · **stop at first throttle** ("Try again…"/429) · **never fetch a returned installer binary or an out-of-scope object-store URL** (G-Tripwire) — a `*.instant-gaming.com`/`gaming-cdn.com` URL may take ONE benign liveness GET, nothing more · **one redacted record then STOP** (esp. `/actuator/httpexchanges` → may carry other users' codes/PII) · `/actuator/heapdump` → confirm via status+headers then ABORT the body (non-DoS, no full stream) · any time-based SQL probe = single-shot, ≤3s, scalar subquery, NEVER looped/concurrent · treat a 403 CF HTML (no x-hikari-trace) as edge-blocked (reframe), never as an app response.

---
## BATCH A — stack-settler + management/debug probe (RANK 1; read-only GET; ~24 req)
*Settles Go-vs-JVM AND can directly disclose routes/config/secrets with NO invite code. Calibrate first.*
- **A0 calibrate:** `GET /zzz-nope-xyz-0000` → expect uniform 404 `{"error":{"code":"not_found"...}}` (baseline for "route exists" = any non-uniform-404 w/ request_id==x-request-id).
- **A1 Spring/springdoc (highest):** `GET /v3/api-docs` · `/v3/api-docs.yaml` · `/swagger-ui/index.html` · `/swagger-ui.html` · `/openapi.json`. *Any 200 OpenAPI/Swagger ⇒ enumerates EVERY route incl. the unlocated register surface = the code-free Block-5 unlock.*
- **A2 Spring actuator:** `GET /actuator` · `/actuator/mappings` (full route table) · `/actuator/env` · `/actuator/configprops` · `/actuator/health` · `/actuator/beans` · `/actuator/prometheus` · `/actuator/loggers` · `/actuator/threaddump` (names framework classes = definitive) · `/actuator/httpexchanges` ⚠one-record-then-stop · `/actuator/heapdump` ⚠headers-then-abort. Fallback bases only if `/actuator` 404s: `/manage/actuator` · `/management` · `/v1/actuator`.
- **A3 Go family (gap-auditor lean):** `GET /debug/pprof/` · `/debug/pprof/heap` · `/debug/pprof/goroutine?debug=1` · `/debug/vars` (expvar) · `/metrics`.
- **A4 generic health/info:** `GET /health` · `/healthz` · `/readyz` · `/livez` · `/ping` · `/info` · `/version`.
- **A5 Spring error dispatch tell:** `GET /error`.
- **A6 alt-framework (only if A2+A3 both 404):** Micronaut `GET /routes`·`/beans`·`/env`·`/info`; Quarkus `GET /q/health`·`/q/openapi`·`/q/metrics`·`/q/dev`.

## BATCH B — unauth `updates` component grammar + channel-confusion (RANK 1–2; GET; code-free; ~18 req)
*Highest-value code-free surface; already shows a PROVEN channel bug; can emit an installer URL.*
- **B1 channel A/B/C clean (single-variable, byte-comparable, fire together):**
  `GET /v1/updates/check?version=0.0.1&platform=windows&channel=stable` · `…&channel=beta` · `…&channel=dev`. Compare `channel` echo + `update_available`/`mandatory`/`current_version_status`. (Round-1: beta/dev both echoed `stable` while canary/nightly/internal→404 unknown_channel = PROVEN real, not a curl artifact.)
- **B2 version boundary:** `…version=0.0.1&channel=stable` and `…version=999.999.999&channel=stable` → does `current_version_status` leave "ok" / `mandatory` flip? (release-policy disclosure).
- **B3 download/feed routes (one per req, stop-on-hit; inspect any `url` string, DO NOT fetch):**
  `GET /v1/updates/download?version=0.0.1&platform=windows&channel=stable` · `…&channel=beta` ·
  `/v1/updates/latest.yml` · `/updates/latest.yml` · `/v1/updates/beta.yml` · `/v1/updates/dev.yml` ·
  `/v1/updates/feed` · `/v1/updates/manifest` · `/v1/updates/releases` · `/v1/updates/windows` · `/v1/updates/windows/beta` ·
  `/RELEASES` · `/v1/updates/RELEASES` · `/appcast.xml` · `/v1/download` · `/v1/releases/latest` · `/v1/apps/clutch/latest`.

## BATCH C — source-map + asset mining (RANK 3; GET; code-free register-grammar enabler; ~8 req)
- `GET /pages/assets/invite.js.map` · `/pages/assets/page.css.map` · `/pages/` (listing) ·
  `/pages/assets/app.js` · `/pages/assets/main.js` · `/pages/assets/register.js` · `/pages/assets/account.js`.
- If an edge suffix-block (CF 403) appears on `.map`: retry `%2e`-encoded (`invite.js%2emap` / `invite%2ejs.map`) per arsenal T-0009.

## BATCH D — parser / verb / injection-family matrix (RANK 3–5; benign POST/OPTIONS; ~18 req)
*Idempotent reads (`/check` does not consume a code); `/download` with an invalid code is safe. Closes round-1's one-shot gaps.*
- **D1 Content-Type confusion on `/check`** (body = equivalent invalid code): `application/x-www-form-urlencoded` (`code=INVALIDTEST01`) · `text/plain` · `multipart/form-data` (part name=code) · NO Content-Type. *415=JVM/Spring; 400/200=parse-anyway (Go-ish); form-encoded 200=param-source confusion / WAF-bypass.*
- **D2 parser-identity on `/check`:** duplicate keys `{"code":"ZZINVALID","code":"IGMAYBE"}` (Jackson last-wins ⇒ smuggling) · concatenated `{"code":"ZZINVALID"}{"code":"IGMAYBE"}` · trailing garbage `{"code":"INVALIDTEST01"} @@@@` · leading UTF-8 BOM · relaxed-JSON (trailing comma / single quotes / unquoted name). (Go-vs-Jackson settlers.)
- **D3 mass-assignment / overbind:** `/check` `{"code":"INVALIDTEST01","valid":true,"email_bound":false,"reason":"ok","email":"a@b.test","platform":"windows"}` → MUST stay `valid:false,reason:invalid` (else overbind). `/download` inject `{"code":"INVALIDTEST01","url":"https://x.test/","platform":"windows","channel":"beta"}` → does it influence the error / would-be URL?
- **D4 NoSQL/operator + type matrix on `code`:** `{"code":{"$ne":"x"}}` · `{"code":{"$gt":""}}` · `{"code":{"$regex":"^IG"}}` · `{"code":true}` · `{"code":1.5}` · `{"code":{"value":"x"}}`. Anything other than 400 invalid_json / 200 valid:false = signal (HIGH ceiling if valid:true; LOW prob given strict typed bind).
- **D5 verb/OPTIONS matrix:** `OPTIONS` + `HEAD` on `/v1/invitations/check`, `/v1/invitations/download`, `/v1/updates/check`; `PUT`/`PATCH`/`DELETE` on `/check` (read `allow:`). Divergent `allow:` set / non-405 on an unexpected verb = hidden handler.
- **D6 `/download` parser characterization:** non-string `code` (number/array/object) → shares /check's deserializer (400 invalid_json) or diverges? (separate-handler evidence for the future valid-code twin-bypass).
- **D7 CF-edge re-test:** re-send fire2's JSON-with-comment bodies with BENIGN (non-injection-looking) content so the edge forwards them → observe app behaviour (round-1 got CF 403, never the app).

## BATCH E — SQLi closure (RANK 4; NEEDS-CARE; only after A–D; ≤5 req)
*Primary value = closing the mislabeled comment/UNION/time sub-lanes HONESTLY, not expecting a hit (inline-boolean already soundly refuted).*
- **E1 WAF-evasion delivery:** ONE boolean comment payload via inline `/**/` + case/space/unicode variants to slip CF → if it reaches the app, true-vs-false app-JSON differential; if still CF 403 → log **blocked-by-control** (done).
- **E2 single-shot time-based:** ONE scalar-subquery delay (≤3s, never looped/concurrent) vs a 0s control → measurable delay = injection. Stop at first throttle. Non-DoS.

---
## BLOCKED — valid-code-gated (Block 5 lanes, carry over from round 1; UNREACHED)
Need (a) an operator-held/self-minted **valid invite code** (two, bound to our mail.tm mailboxes A/B, to avoid the single-use confound), OR (b) the register route located via Batch A/C. Then: email-binding bypass→invite-hijack (T-0010/M-0007) · register mass-assignment · valid-state `/check` over-fetch (bound email/inviter/expiry) · `/download` twin-bypass + installer-URL infra leak. **Never use a real user's bound code (consuming their slot = destructive).**

## ⇢ RECOMMENDED FIRE ORDER
A (settles stack + best code-free disclosure) → B (code-free updates/channel) → C (source-maps) → D (parser/verb) → E (needs-care closure). Stop & escalate under its own hypothesis the instant any batch lands a 200-with-data / route-table / config / url.
