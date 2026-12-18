# Clutch — binary-derived routes, UNAUTH reachability probe (2026-12-15)

**Why this exists.** Round-9c recovered the full `/v1/*` route map by *statically* reversing
`ClutchSetup-1.1.1.exe` (`main.bundle.cjs`). The close-out verdict ("sole remaining lane = authed
API, needs an invite code") **assumed every mapped route is authed** — but these exact route names
were **never fired live unauth**. Rounds 1–8 probed the account surface at the *wrong* names
(`/v1/accounts/*`); the round-5 dirsearch wordlist only hit generic config guesses (all 403 catch-all
noise), never `/v1/client/config`, `/v1/licensing/catalog`, `/v1/diagnostics/crashes`,
`/v1/telemetry/events`, `/v1/games/resolve`, `/v1/cloud/account`. Bootstrap / config / catalog /
telemetry endpoints are frequently ungated. This battery tests that assumption. CREDS-FREE, Floor-safe.

**Firing rules.** Fire via the REAL browser (built-in pane, logged-out, same-origin `fetch`,
`credentials:'omit'`) — clutch CF-blocks automated sources; the built-in pane reaches origin cleanly
(round-9, judged legit). Pace ≥2 s. STOP at `429 rate_limited` (app limiter real) or a CF `403` wall.
No brute-force, no state change, no PII. Save every raw req/resp to `recon/clutch-binroutes-2026-12-15/`.

## Oracle (from round-8b fixes)
- route-miss = `404` ~100 B JSON `not_found`
- authed-gated = `401` ~115 B (`missing_token`) ← expected/benign baseline
- **ungated `200` = the find** (unauth data disclosure) → save body, assess
- `405` + `Allow` (never lists HEAD) = route exists, wrong verb → flip method
- `422` = reachable, needs params → **captures the field schema** (leak of the input grammar)
- `403` 5 KB CF page = edge block → STOP

## Batch R — GET, creds-free (paced ≥2 s)
1. `GET /v1/client/config`       ← TOP: desktop bootstrap; feature flags / endpoint list / internal hosts / keys?
2. `GET /v1/licensing/catalog`   ← product / game-key catalog; often public (store-catalog shape)
3. `GET /v1/licensing/certificate`
4. `GET /v1/licensing/me`        ← expect 401 (authed baseline)
5. `GET /v1/games/resolve`       ← games family; `resolve` NOT the refuted `search`/`/api/games/search` — fresh param surface (expect 422 → schema)
6. `GET /v1/cloud/account`       ← expect 401 (authed baseline)
7. `GET /v1/telemetry/events`    ← expect 405 Allow:POST (unauth write sink?)
8. `GET /v1/diagnostics/crashes` ← expect 405 Allow:POST (unauth write sink?)

## Batch R2 — only if #7/#8 are 405 POST-only
Minimal benign `POST {}` to each 405 sink → capture the `422` field schema (maps the ingestion grammar;
**NO real/attacker data**, just `{}`). Characterizes whether it is an unauth write sink worth escalating
(a readable sink is still required before any stored-injection claim — see share `reports.reason` lane).

## Escalation (only if a Batch-R route returns 200/422 unauth)
- `client/config` 200 → triage body for internal hostnames / non-public feature flags / embedded keys →
  Info→Low infra disclosure; chase any leaked host/endpoint as net-new in-scope surface.
- `licensing/catalog` 200 → is it just public store data (nil) or does it expose entitlement/SKU internals?
- `games/resolve` 422 → run the fresh injection oracle on its real param (do NOT assume the `search`
  tokenized-index refutation transfers to a different handler).
- telemetry/crashes unauth-writable → schema only; stored-injection needs a readable sink (none found yet).

**Honest ceiling:** most likely Info (config/catalog disclosure). `client/config` could surface internal
hosts/flags; the two sinks could be an unauth write surface. Modest, but it is the ONE untested creds-free
lane and it directly closes the close-out's unverified "all authed" assumption.
