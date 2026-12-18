# Clutch — binary-derived routes, UNAUTH reachability probe → RESULTS (2026-12-15)

Fired via built-in browser pane, same-origin `fetch` from `https://clutch.instant-gaming.com/invite`,
`credentials:'omit'`, paced ≥2.5 s, no 429/CF block on any request (every response carried
`x-railway-request-id` + `x-hikari-trace: cdg1.e9jw` → origin reached, not CF-edge). Runsheet:
`execution/runsheet-clutch-binroutes-unauth-2026-12-15.md`. Throwaway installation_id for the config
read = `2cfcf1cd-f1ff-489a-a8df-7b7d7434c466` (minted client-side, not a real device).

## WHY THIS PASS: the round-9c close-out ("sole remaining lane = authed, needs invite code") assumed
EVERY binary-mapped `/v1/*` route is authed. These exact route names were never fired live. This pass
tests that assumption. **Verdict: assumption PARTIALLY OVERTURNED — 4 routes are UNAUTH-reachable — but
every unauth route is nil-impact or a write-sink with no reachable readable sink. NO confirmed finding.**

## Batch R (8 GET probes)
| Route (GET) | Status | Disposition |
|---|---|---|
| /v1/client/config | 422 validation_failed | **UNAUTH** — validates params not auth; needs `app_version`+`installation_id`(UUID). Escalated → A. |
| /v1/licensing/catalog | 404 not_found | No GET route (route-miss). Possibly POST/authed; not pursued. |
| /v1/licensing/certificate | 405 Allow:POST | Route exists, POST-only. Binary: `i.authorized("POST",…{installation_id})` → **AUTHED**. Skip (needs acct). |
| /v1/licensing/me | 401 missing_token | **AUTHED** baseline (expected). |
| /v1/games/resolve | 404 game_not_found | Handler ran (distinct from route-miss). Binary: real call is `POST {names:[]}`. Escalated → B. |
| /v1/cloud/account | 401 missing_token | **AUTHED** baseline (expected). |
| /v1/telemetry/events | 405 Allow:POST | Route exists, POST-only. Binary call has **no token** → unauth sink. Escalated → C. |
| /v1/diagnostics/crashes | 405 Allow:POST | Route exists, POST-only. Binary call has **no token** → unauth sink. Escalated → D. |

## Escalation (creds-free, benign)
**A. `GET /v1/client/config?app_version=1.1.1&installation_id=<uuid>&platform=windows&arch=x64&channel=stable` → 200 UNAUTH.**
Body (665 B): `config_revision:0`; `config{}` = operational tuning only (refresh/poll/flush intervals,
`diagnostics.crash_upload_enabled`, `diagnostics.max_reports_per_day:20`, `games.*_cache_hours`,
`telemetry.max_batch_size:50`, `updates.check_interval_minutes:360`, `library.featured_games:[11198,115,
126459,242408,125174,1905,114795,121,1020,7360,294041,131800]`); `flags{clip_sharing:on, cloud_storage:on}`;
`refresh_after_seconds:3600`. **NO internal hostnames, NO secrets/keys, NO non-public flags.** featured_games
= public store ids; the two flags are advertised product features. ⇒ unauth but **NIL IMPACT** (public
operational config). Not a finding.

**B. `POST /v1/games/resolve {names:["portal"]}` → 200 UNAUTH.** Public IGDB mirror record (Portal, igdb
id 71: cover/banner/artwork URLs on images.igdb.com, genres, platforms, devs/publishers, rating, igdb_url).
Only public IGDB fields; no draft/internal/pricing/entitlement over-disclosure. Same public games DB already
refuted for injection (`search`/`/api/games/search`). `names[]` is a fresh batch-resolver param but the
backing store is the public IGDB mirror ⇒ **NIL IMPACT**. (Residual, low-EV: a fresh injection oracle on
`names[]` — not pursued without new evidence; games family thoroughly refuted as parameterized/tokenized.)

**C. `POST /v1/telemetry/events {}` → 422 UNAUTH.** Schema leaked: `{app_version:semver≤32, batch_id:UUID,
events:1–100 items, installation_id:UUID}`. **Unauth write sink** (binary call carries no token). `events[]`
is the content sink. Schema mapped; STOPPED (writing real events = state change into their analytics;
stored-injection would need a READABLE internal sink, none reachable → unprovable from here + operator-gated).

**D. `POST /v1/diagnostics/crashes {}` → 422 UNAUTH.** Schema leaked: `{app_version:semver, installation_id:
UUID, reports:1–10 items}`. **Unauth crash-report ingestion sink** (no token). `reports[]` is free-form crash
content = the classic stored-injection-into-internal-crash-triage candidate (Sentry-style). **Best residual
of this pass** — BUT same wall: needs a readable internal sink (a crash-triage dashboard) to confirm, which
is unreachable; firing a crafted report = writing attacker content into IG internal tooling = state change +
benign-marker-only + operator approval, AND blind (no readable confirmation ⇒ not demonstrable under the
safe-harbour no-exfil rule). Schema mapped; STOPPED.

## NET
- **Close-out "all authed" assumption OVERTURNED:** `/v1/client/config`, `/v1/games/resolve`,
  `/v1/telemetry/events`, `/v1/diagnostics/crashes` are all UNAUTH-reachable (the close-out assumed authed).
- **But NO confirmed finding:** config + resolve = public nil-impact; telemetry + crashes = unauth write
  sinks whose only escalation (stored-injection via `events[]` / `reports[]`) is blocked on an unreachable
  readable sink and is operator-gated + blind.
- **Confirmed authed (401/authorized):** `/v1/licensing/{me,certificate}`, `/v1/cloud/account`.
- **Route-miss:** `GET /v1/licensing/catalog`.
- Floor kept throughout: creds-free, no brute-force, no injection payloads, empty-body schema probes only,
  no state change, throwaway device id, ≥2.5 s pacing, origin-clean (no CF evasion).
