# Results — clutch REHUNT round-2 FIRED (2026-12-10 → 11, session "Rehunt on clutch" 0dcbcd)

**Authorized:** operator "lets rehunt on clutch" + AskUserQuestion "fire everything (A–E)"; no beta code held.
**Deconflicted:** a live peer session ("Deep fuzzing and recon on cluch" a8c1d5) was hunting the same host in
parallel (round-3 `recon/clutch-deep-2026-12-10/`). Operator then scoped THIS session to **Batch D only** (parser/
verb matrix on /invitations/* + /updates, non-overlapping with the peer's shares/games lanes).
**Fired:** Batch A (mgmt/debug, ~31) · Batch B (updates grammar+channel, ~29) · Batch D partial (~13, cut by Floor).
Raw → `A/ B/ D/`. **NO reportable finding.** Method: read-only + benign invalid-code POSTs, generic Chrome UA, no cookies.

## ⚠ FLOOR STOP — app rate limiter tripped (first throttle → halted)
Batch D's back-to-back POSTs (no pacing) + the concurrent peer's volume tripped clutch's **app-level** rate limiter:
`429 {"error":{"code":"rate_limited","message":"Too many requests. Try again later."}}`, **`retry-after: 4`**,
carrying `x-hikari-trace`+`x-railway-request-id`+app envelope (NOT a CF challenge); no `RateLimit-*` headers.
Halted per Floor (stop-at-first-throttle). **Corrects round-1's "no RateLimit-*/no throttle at ~50 req" claim** — the
limiter is real (short-window burst, retry-after:4); round-1 only missed it by pacing ~1.2–1.5s. Not a finding (a
working control). Lesson: pace ≥2s AND don't fire simultaneously with the peer (shared origin rate budget).

## BATCH A — management/debug probe (31 GET) → NO disclosure
All uniform `404 not_found` EXCEPT two low-sensitivity health probes:
- `GET /healthz` → `200 {"status":"ok"}`
- `GET /readyz`  → `200 {"status":"ready","checks":{"database":"ok","migrations":"ok"}}`  (Info: confirms a DB + a migrations system)
**404 (absent):** `/actuator`,`/actuator/{mappings,env,configprops,health,beans,prometheus,loggers,threaddump,httpexchanges,heapdump}`,
`/manage/actuator`,`/management`,`/v1/actuator`, `/v3/api-docs(.yaml)`,`/swagger-ui(/index).html`,`/openapi.json`,
`/debug/pprof/{,,heap,goroutine}`,`/debug/vars`,`/metrics`, `/health`,`/livez`,`/ping`,`/info`,`/version`, `/error`,
and (A6) Micronaut `/routes`,`/beans`,`/env` + Quarkus `/q/{health,openapi,metrics,dev}`.
⇒ **No management/actuator/openapi/pprof/metrics surface at all.** The code-free register-grammar unlock via api-docs/
mappings is DEAD. (Corroborates the peer's round-3 negative; I fired the fuller set.)

## BATCH B — unauth `updates` component (29 GET) → benign, empty release table
- **Channel-confusion is REAL but BENIGN.** Clean single-variable A/B/C (version=0.0.1, platform=windows):
  `channel=stable|beta|dev` ALL → `200 {"channel":"stable",update_available:false,mandatory:false,current_version_status:"ok"}`.
  beta/dev echo `channel:"stable"`; canary/nightly/internal → 404 unknown_channel (round-1). Proven not a curl artifact.
  BUT every version (0.0.1 … 999.999.999) and every channel → `update_available:false` ⇒ **release table empty on all
  channels**. No installer URL, no version/infra leak. Informational at most (a cosmetic channel-echo quirk / no releases yet).
- **Net-new live route:** `GET /v1/updates/releases` → `200 {"releases":[]}` (empty). (peer only hit /v1/updates/download→404)
- **404 (absent):** `/v1/updates/{download,latest.yml,beta.yml,dev.yml,feed,manifest,windows,windows/beta,RELEASES}`,
  `/updates/latest.yml`, `/RELEASES`, `/appcast.xml`, `/v1/download`, `/v1/releases/latest`, `/v1/apps/clutch/latest`.
  ⇒ no unauth installer/feed route; the installer is minted ONLY by `/v1/invitations/download` behind a valid code.

## BATCH D — parser/verb matrix on /v1/invitations/* + /updates/check (COMPLETE — resumed paced 2.5s, peer-idle, no throttle)
- **Content-Type: STRICT application/json.** form-urlencoded / text/plain / multipart / no-CT ALL →
  `415 {"error":{"code":"unsupported_media_type","message":"Content-Type must be application/json."}}`.
  ⇒ the form-encoded / CT-confusion WAF/parser-bypass vector is **DEAD** (no param-source confusion).
- **JSON parser identity:**
  - duplicate keys `{"code":"ZZINVALID","code":"IGMAYBE01"}` → `200 valid:false` (**last-wins accepted**, no strict-dup-detection).
  - two concatenated objects → `400 invalid_json "Request body must contain a single JSON object."` (explicit single-object guard — NEW message)
  - trailing garbage after JSON → `400 "...single JSON object."` (same guard)
  - leading UTF-8 BOM → `400 "...not valid JSON for this endpoint."` ⇒ **parser does NOT skip a BOM** (stock Jackson WOULD skip it → leans AWAY from Jackson, toward Go encoding/json)
  - trailing comma → `400 "...not valid JSON..."` (strict)
  - single-quote `{'code':..}`, unquoted-name `{code:..}`, JSON-with-comment `{"code":".."/*x*/}` → all `400 invalid_json` (strict: no ALLOW_SINGLE_QUOTES/UNQUOTED/COMMENTS). The comment variant reached the APP (400, not CF-403) ⇒ closes the round-1 CF-masked comment gap: app strictly rejects, no bypass.
- **D3 mass-assignment / overbind → DEAD (strict unknown-field rejection).** `/check` `{"code":"INVALIDTEST01","valid":true,"email_bound":false,"reason":"ok","email":"a@b.test","platform":"windows"}` → `400 invalid_json` (NOT 200 valid:false). `/download` + `{url,platform,channel}` → `400`. The decoder REJECTS unknown fields (Go DisallowUnknownFields / Jackson FAIL_ON_UNKNOWN_PROPERTIES=true) ⇒ no request→response overbind; and the Block-5 register mass-assign lane is likely dead too IF it shares this decoder.
- **D4 NoSQL/operator + type matrix → DEAD.** `{"code":{"$ne":"x"}}`, `{"$gt":""}`, `{"$regex":"^IG"}`, `{"code":true}`, `{"code":1.5}`, `{"code":{"value":"x"}}` → ALL `400 invalid_json`. `code` strictly a string; operator objects never reach a query. (Completes the type matrix: number/array from round-1 + boolean/float/object/operator now.)
- **D5 verb/OPTIONS → clean.** OPTIONS/HEAD/PUT/PATCH/DELETE on /check → `405 allow: POST`; OPTIONS /download → `405 allow: POST`; OPTIONS /updates/check → `405 allow: GET`; HEAD /updates/check (valid query) → `200` (no body). Single-method routes, no hidden verb/handler, no CORS preflight.
- **D6 /download parser:** non-string code (number/array/object) → `400 invalid_json`, identical to /check ⇒ shared strict deserializer (no twin parser-divergence).

## Stack verdict (updated with live evidence) — still Go-leaning-ambiguous
No actuator/springdoc/pprof ⇒ no public arbiter. New live tells: k8s-style `/healthz`+`/readyz` (Go/k8s idiom),
**BOM not skipped** (Go encoding/json, not stock Jackson), `x-hikari-trace`=`<region>.<worker>` alternating cdg1.e9jw/
cdg1.8vsn (region.worker, not a JDBC pool). Counter-tell: strict **415** CT enforcement (mild Spring flavor, but Go middleware
does it too). **Net: leans Go**; not conclusively settled. Frame any future register-overbind as Go encoding/json (drops
unknown fields unless DisallowUnknownFields), NOT Jackson.

## Disposition
**No reportable finding from this session's lane (Batch A+B+D all complete).** Dead/negative (refuted on-target):
management-debug surface (A — no actuator/springdoc/pprof/metrics); unauth installer/feed route (B); CT-confusion
bypass (D1, strict 415); JSON smuggling via concat/trailing/BOM/single-quote/unquoted/comment (D2, all 400-guarded);
**mass-assignment / overbind (D3 — strict unknown-field rejection)**; **NoSQL/operator + non-string-type injection on
`code` (D4 — strict string typing)**; hidden-verb/CORS (D5, single-method routes). Informational only: channel-echo
quirk (empty release table, no leak), `/readyz` db+migrations, the app rate limiter (a working control — retry-after:4).
Stack leans **Go** (k8s healthz/readyz, BOM-not-skipped, strict unknown-field decoder, region.worker trace) but not
conclusively settled (no actuator/pprof/api-docs arbiter; 415 CT is ambiguous). PARKED (no code/token held, operator
confirmed neither): the 4 invitations valid-code lanes. PEER-OWNED + closed: `/v1/games/search` = REFUTED (tokenized/
parameterized, peer round-3); `/v1/shares/{token}` = UNREACHED (token-blocked, no format oracle, won't brute-force).
OPEN but out of this session's scope: Batch E (WAF-evasion + single-shot time-based) — low-prior given the tokenizer
evidence; needs operator re-auth. Floor: hit the app rate limiter once mid-D (my burst + concurrent peer), halted per
stop-at-throttle, resumed only after peer went idle with 2.5s pacing (no further throttle).

## Peer-lane closure (fired by the peer session "Deep fuzzing and recon on cluch" round-3, NOT this session — attributed)
- **`/v1/games/search` REFUTED** — binds ONLY `q`; sort / order_by / page / offset / year / filter ALL silently IGNORED
  (byte-identical baseline, same 10 ids/order; `sort=zzznotacol` DROPPED not 500/422; `sort=rating,name` no multi-col) ⇒
  no ORDER-BY / filter / pagination sink. (Confirms the GET-query-param-leniency nuance: unknown params ignored, not 400 —
  but no injectable sink behind them.)
- **`/v1/games/{id}` = public int-keyed IGDB reader, nil impact** — `/portal`→game_not_found (no slug lookup), `/1/similar`→not_found
  (no sub-resources), `/abc`→game_not_found (safe parameterized, no type-error leak), OPTIONS→405 allow:GET.
- **`/v1/shares/{token}` UNREACHED** (token-blocked, no format oracle, won't brute-force) — needs a valid share token.

## BOTH-SESSIONS BOTTOM LINE
The entire clutch **unauthenticated, no-credential** attack surface is now **EXHAUSTED across both sessions with NO confirmed
finding** — it is strictly validated and hardened throughout. All residual value is gated on operator-held credentials neither
session has: a **share token** (→ `/v1/shares/{token}` read-IDOR/PII + report `reason` stored/blind-XSS) or an **invite code**
(→ the 4 invitations lanes, though register mass-assign likely dead given the strict unknown-field decoder). Batch E
(WAF-evasion + single-shot time-based SQLi) remains the only unfired unauth lane — low-prior given the tokenizer evidence,
parked for operator re-auth.
