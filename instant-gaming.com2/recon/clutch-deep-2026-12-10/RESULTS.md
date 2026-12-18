# Results — clutch DEEP recon (2026-12-10, round 3 "deep fuzzing and recon on clutch")

**Method:** zero-traffic desk fan-out (workflow wf_f3209ef9-307, 5 agents) → merged+deduped with the parallel
round-2 rehunt runsheet → **one surgical read-only GET discovery pass, 40 probes**, hand-curated (NOT a wordlist),
no cookies, generic Chrome UA, redirects NOT followed, ~1.3s spaced. Raw → `raw/`; table → `discovery-summary.tsv`.
Deduped against every prior fire (fire1–8 + active-recon). Floor: read-only recon only; all exploitation STAGED.

## HEADLINE: the prior "unauth surface HARDENED / effectively exhausted" verdict was INCOMPLETE.
Two genuinely net-new, UNAUTH, no-code-needed surfaces were found that every prior pass missed, by generalizing the
`/invite → /pages/assets/invite.js` contract-leak pattern and running a 404-vs-405-vs-422 GET existence oracle.

## NET-NEW LIVE SURFACE (unauth, confirmed this pass)

### 1. `/pages/assets/` directory listing is ENABLED (Info misconfig + completeness oracle)
`GET /pages/assets/` → `200 text/html` directory index listing exactly: **`invite.js`, `page.css`, `share.js`**.
- Bounds the entire server-rendered page namespace: ONLY two flows have web pages — invitations (`/invite`) and
  **sharing** (a share page, route TBD). No accounts/games/updates web page exists. (`GET /pages/` itself → 404.)
- Static handler: missing asset → `404 text/plain` 19B (distinct from the app router's `404 application/json` 100B).
- Severity: **Info** (only already-public client assets exposed); value = it confirmed the full asset set + revealed share.js.

### 2. `sharing` component = public VIDEO-CLIP share — `GET /v1/shares/{token}` (the top net-new lane)
Recovered from `GET /pages/assets/share.js` (200; full contract in `raw/a_share_js.body`). The share page renders a
`<video id=player>` + an abuse-report form; `token = #share[data-token]`; API base = **`/v1/shares/{token}`**:
- **`GET /v1/shares/{token}`** — CONFIRMED real route: invalid token → `404 {"error":{"code":"share_not_found"}}`
  (resource-specific, 106B — distinct from generic route `not_found` 100B). Unauth clip reader keyed by a share token.
- **`POST /v1/shares/{token}/events`** `{type:"view"|"error", code?}` — view/error telemetry (fires at ≥3s or ≥50% watched).
- **`POST /v1/shares/{token}/reports`** `{category, reason?}` — unauth abuse report with a FREE-TEXT `reason`.
- Clutch therefore has a clip-capture/share feature (Steam/Medal-style). The clip + likely the uploader's identity sit
  behind `/v1/shares/{token}`. This is the richest net-new lane — see STAGED below. (Share PAGE route is NOT
  `/share/{tok}` or `/s/{tok}` — both generic 404; the page route is still unmapped, but the API is what matters.)

### 3. `game_database` component = public IGDB mirror — `GET /v1/games/{id}` + `GET /v1/games/search?q=`
- **`GET /v1/games/{int}`** → `200` full game metadata (IGDB schema: slug/summary/cover/artworks/screenshots/genres/
  platforms/devs/publishers/alt_names/rating/igdb_url; `images.igdb.com`). Sequential int IDs; `cache-control: public, max-age=3600`.
  Enumeration = PUBLIC game data → **nil security impact** (not a finding; noted, not a lane).
- **`GET /v1/games/search?q=`** → `200 {"degraded":true,"games":[≤10]}`. `q` requires ≥2 alphanumerics
  (`422 validation_failed {"q":"must contain at least 2 letters or digits"}` — leaks field+constraint). `q` is **NOT reflected**
  (no reflected-XSS). Persistent **`degraded:true`** across terms ⇒ primary search dependency down; serving from the local
  **SQL mirror** (HikariCP) fallback; `cache-control: no-store`. = net-new free-string injection-recon target (STAGED).

## CLEAN NEGATIVES this pass (absent / uniform 404 — write as refuted, do NOT re-walk)
- **Management/debug — NONE exposed (both stack hypotheses):** `/actuator`, `/actuator/mappings`, `/actuator/health`,
  `/v3/api-docs`, `/swagger-ui/index.html`, `/debug/pprof/`, `/debug/vars`, `/error`, `/graphql` → all uniform `not_found` 404.
  No Spring Actuator, no springdoc/Swagger/OpenAPI, no Go pprof/expvar, no GraphQL. (Good posture; the Go-vs-JVM
  ambiguity is therefore NOT settleable via a public management endpoint.)
- **Updates:** `GET /v1/updates/download?version=0.0.0&platform=windows&channel=stable` → 404. No unauth installer-URL
  route; the installer is minted only by `/v1/invitations/download` behind a valid code. (Confirms the code-free reverse is dead.)
- **Source maps:** `/pages/assets/invite.js.map`, `/pages/assets/page.css.map` → 404 (static text/plain). Arsenal **T-0009 negative here**.
- **Pages:** `/share`, `/games`, `/game`, `/s`, `/sharing` (bare) → 404; `/share/{tok}`, `/s/{tok}` → generic 404.
- **/v1 absent sub-paths:** `/v1/games` (collection root), `/v1/game_database/games`, `/v1/sharing/check`, `/v1/shares`
  (collection), `/v1/accounts/activate` → 404. (Resource noun is `games` + `shares`, keyed by id/token; no listable collections.)

## Fingerprint corrections / confirmations
- `x-hikari-trace` is STABLE per worker, NOT per-request (confirms round-2 rehunt correction): `cdg1.8vsn` on
  `/v1/games/{id}` + invite dir; `cdg1.e9jw` on `/v1/games/search` + `/v1/updates/check`. = instance fingerprint (region.worker).
- Stack still **Go-vs-JVM AMBIGUOUS** — no actuator/pprof/swagger to settle it; the uniform typed-validation envelope +
  `degraded` circuit-breaker fit either. (A Content-Type `415` probe on a POST route could still lean Spring — in Batch D, operator-fires.)

## STAGED — OPERATOR-FIRES escalation ladder (NOTHING below was fired; needs explicit go + sometimes a valid token)
1. **SHARING token lane (top, Medium+ potential):**
   - `GET /v1/shares/{token}` with a **valid** share token → what does a clip expose (video URL, uploader username/
     user_id/email, other clips)? **Needs a valid token** — share tokens are PUBLIC-by-design (operator supply one from a
     real Clutch share link, or self-mint via the desktop app). Then: token-ENTROPY/format assessment → IDOR/enumeration
     feasibility. **NO brute-force** (Floor). If a clip exposes third-party PII → one redacted record then STOP.
   - `POST /v1/shares/{token}/reports` `{category, reason:"<marker>"}` → does `reason` land unescaped in a moderation
     panel (stored XSS / injection)? STATE-CHANGING → operator-fires; use an OWN/controlled share token (filing a report
     on a real user's clip = third-party impact). 
   - `POST /v1/shares/{token}/events` `{type:"view"}` → view-count inflation (business-logic, Low). State-changing.
2. **game search injection** `GET /v1/games/search?q=<payload>` — count/boolean/quote-balance oracle (NON-keyword, to clear
   the CF edge-WAF), APICalypse quote-break (if the degraded fallback passes through to IGDB), NoSQL/operator forms.
   Read-only GETs but = injection testing ⇒ operator-fires. Ceiling uncertain; the degraded SQL fallback may be less hardened.
   (Prior news-search of this shape refuted as tokenized — but that was a different backend.)
3. **Batch D/E parser-verb-injection matrix** on the known `/check`/`/download`/`/updates/check` (round-2 runsheet) — settles
   Go-vs-JVM (Content-Type 415), closes the CF-edge-masked SQL sub-lanes honestly. Operator-fires.

## BLOCKED on a valid invite code (unchanged): the 4 invitations lanes (over-fetch, download-URL leak, email-binding bypass, register mass-assign).

## Honest disposition
No confirmed reportable finding yet. Confirmed: the unauth clutch surface is **substantially larger than the prior
"exhausted" verdict** — `/v1/games/*` (public, Info) and especially **`/v1/shares/{token}` + its event/report writes**
(net-new, Medium+ potential) are reachable with NO beta code. Severity is UNREACHED pending the operator-fires escalation
(and a valid share token for the sharing lane). Management/debug/updates/sourcemap surface = clean negative.

---

## ESCALATION FIRED 2026-12-11 (operator approved game-search + Batch D/E + sharing writes; token/code = NEITHER)
Deconflicted with the parallel sibling session "Rehunt on clutch" (it took Batch D; I own shares + games-search).
18 non-destructive probes, raw `raw/gs_*`, `raw/sh_*`.

### game-search injection (`GET /v1/games/search?q=`) → **REFUTED** (tokenized search engine, parameterized)
| q | n (games) | note |
|---|---|---|
| `portal` (baseline) | 10 | id-set [71,14546,311949,72,261713,211999,…] |
| `portal'` / `portal''` | 10 / 10 | **byte-identical to baseline** — no string-context break (odd≡even≡base) |
| `portal\` · `portal%` · `portal*` · `"portal"` · `portal')` · `portal~` | 10 each | identical id-set — trailing metachar stripped/tokenized, no break, no error |
| `por%tal` | **0** | mid-token `%` → zero. If `%` were a SQL LIKE wildcard this would match *more*, not zero ⇒ **NOT LIKE/SQL** |
| `por_tal` | **0** | mid-token `_` → zero (same LIKE-refutation) |
| `zzqxnone42xyz` (zero-control) | 0 | calibration |
Verdict: a **tokenizing search index, parameterized** — no SQLi/LIKE-injection on the reachable (primary) path. All 200,
no error envelope, `q` not reflected. **Note:** `degraded` is **transient** (true in the discovery pass, false on all 12
escalation probes) = search-backend circuit-breaker. Residual: the intermittent `degraded:true` SQL-mirror fallback is not
on-demand reachable (re-test the quote oracle only if it is ever observed; likely also parameterized). Time-based not fired
(Floor single-shot; keyword variants CF-blocked anyway; low prior given the tokenizer evidence).

### sharing (`/v1/shares/{token}`) → **UNREACHED, blocked on a valid token** (operator has none)
- **No token-format oracle:** `GET /v1/shares/{x | 16-hex | UUID | 32-char}` → **all uniform `404 share_not_found`** (no
  malformed-400 vs absent-404 differential). Token entropy/format uncharacterizable without a real token; **no brute-force** (Floor).
- **Write endpoints validate token-FIRST (safe):** `POST /v1/shares/zzinvalidtoken0000/events {"type":"view"}` and
  `/reports {"category","reason"}` → both `404 share_not_found`, **no state created** (no view logged, no report filed).
  ⇒ `reason` stored-XSS + event view-fraud both **UNREACHED** (need a valid *own* share token).

### Cross-session corroboration (sibling "Rehunt on clutch", their evidence `recon/clutch-rehunt-2026-12-10/`)
- Mgmt/debug negative CONFIRMED (they fired the FULL actuator set + `/manage`,`/management`,`/v1/actuator` + Micronaut/Quarkus → all 404).
- Net-new live (minor Info): `GET /healthz`→`{"status":"ok"}`, `GET /readyz`→`{"status":"ready","checks":{"database":"ok","migrations":"ok"}}` (k8s-style, leans Go); `GET /v1/updates/releases`→`{"releases":[]}` (empty).
- **Correction:** the round-2 "channel-confusion (beta/dev→stable)" is **BENIGN** — the release table is simply empty on every channel+version (no installer URL / pre-release leak). Not a finding.

## FINAL disposition (round 3)
No confirmed reportable finding. The clutch **unauth, no-token/no-code** surface is now thoroughly mapped and closed:
`/v1/games/*` (public IGDB data + refuted search injection), mgmt/debug/updates/sourcemaps (all absent), invitations (hardened).
The **single highest residual** is the **sharing token lane** (`GET /v1/shares/{token}` → others' clips + likely uploader PII;
`POST …/reports` `reason` → stored-XSS in a moderation panel) — **fully gated on a valid share token** (public-by-design;
operator must supply from a real Clutch share link or self-mint in the desktop app). Invitations' 4 lanes still code-gated.

---

## GAMES-DB LANE FIRED 2026-12-11 (operator "keep deep hunting"; origin free post-sibling-Batch-D) → **REFUTED**
16 probes (read-only GET +1 OPTIONS, non-keyword, ≥2.3s, stop-on-429 armed, 0 throttle). raw `raw/gs2_*,so_*,pg_*,fl_*,sub_*,id_*,opt_*`.

### `/v1/games/search` non-`q` params → **all IGNORED** (no ORDER-BY / pagination / filter sink)
Every variant returned the **byte-identical baseline** (same 10 ids, same order as `q=portal`): `sort=rating`, `order_by=rating`,
**`sort=zzznotacol`** (invalid column — *not* 500, *not* 422, just ignored ⇒ the param never reaches a query builder),
`sort=1`/`sort=2` (no ordinal ORDER BY), `sort=rating)` (no paren break), `sort=rating,name` (no multi-col concat),
`page=2`/`page=abc` (no pagination, no numeric sink), `year=2007` (no filter). ⇒ the handler **binds only `q`** (itself
tokenized/refuted) and silently drops unknown query params. **ORDER-BY / sort / filter / pagination injection REFUTED.**

### `/v1/games/{id}` reader + routing
- Int-keyed **public IGDB reader**. `/v1/games/portal` (slug) → `404 game_not_found` (no slug lookup, int-only);
  `/v1/games/abc` → `404 game_not_found` (accepts any segment, safe parameterized lookup, no type-error leak);
  `/v1/games/99999999` → `404 game_not_found`. No IDOR of value (public data, nil impact).
- `/v1/games/1/similar` → `404 not_found` (generic route-404 ⇒ **no sub-resources**). `OPTIONS /v1/games/search` → `405 allow: GET` (GET-only).

**Verdict: `game_database` = parameterized read-only public IGDB mirror, NO injectable/IDOR/security-relevant surface — CLEAN NEGATIVE.**

## ⛳ FINAL — clutch unauth no-token/no-code surface is **EXHAUSTED**
Invitations (hardened + sibling Batch-D refuted) · game_database (refuted here) · sharing (read+write blocked on a valid token) ·
updates/mgmt/debug/source-maps (absent). **No confirmed finding.** Remaining value is GATED on a resource the operator does
not have: a **share token** (→ sharing-read IDOR/PII + `reports.reason` stored-XSS) or an **invite code** (→ the 4 invitations
lanes). Low/Floor-discouraged leftovers only: Batch E single-shot time-based (needs re-auth, low prior vs the tokenizer evidence),
rate-limit-key bypass (Low, would mean deliberately tripping the throttle). Stack leans Go (sibling Batch-D fingerprints).
