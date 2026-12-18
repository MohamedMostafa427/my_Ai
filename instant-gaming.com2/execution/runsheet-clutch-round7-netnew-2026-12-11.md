# Runsheet — clutch ROUND-7 (net-new creds-free surface)

> ⛔ **SUPERSEDED 2026-12-12 by `execution/runsheet-clutch-round9-2026-12-12.md`.** Verified against on-disk evidence:
> ★ Lane A (`/api/*` twin) is **REFUTED** — the round-5 dirsearch already requested `/api/{me,v1/me,auth/signup,
> auth/providers,notifications,updates/check,shares}` → all route-miss (POST-only routes show as 405 in that scan).
> Lanes C/D/E were mostly covered already; their never-requested residue + Lane B moved to round-9 Batch 3.
> Oracle fix: route-miss = `404` **100 B JSON**, not 19 B (19 B only under `/pages/assets/`). Do not fire from this file.

**Target:** clutch.instant-gaming.com (single-host scope)
**Staged:** 2026-12-11 (~18:55 UTC), by operator directive "keep hunt until the support"
**Status:** STAGED, NOT FIRED — **blocked on Cloudflare edge** (see Blocker).
**ROUND-8 UPDATE 2026-12-12 13:25 UTC:** Lane-0 re-fired ONCE via **Burp** `127.0.0.1:8080` (Open Suite was down) →
still CF `403` (cf-ray `a68d0da38997e22c-MRS`, no Railway headers). Block has persisted **~18.5 h** AND **survived an
egress-IP change** (new IP blocked on its first benign request) ⇒ **source-keyed, NOT an expiring per-IP flag** ⇒ resume
path 1 below ("wait it out") is **INVALIDATED**. Real resume = contact IG support form for allowlisting (cite Ray IDs) or
program-sanctioned origin-direct. Detail: `recon/clutch-round8-2026-12-12/RESULTS.md`. Do NOT re-probe Lane-0 again until
the program replies or the operator's testing source materially changes for a legitimate reason.
**Proxy:** Open Suite (OWASP ZAP 2.17.1 wrapper). **Port changed** vs earlier sessions:
now `127.0.0.1:8080` (OpenSuite front; ZAP engine daemon on `:35913`, control `:41809`).
Re-confirm the live port each session (`ss -ltnp | grep OpenSuite`) — it is reassigned per relaunch.
Fire template: `curl -x http://127.0.0.1:8080 -k -sS --max-time 20 -D <f>.hdr -o <f>.body -w "HTTP %{http_code} %{size_download}B\n" <url>`

## BLOCKER (read first)
As of ~18:53 UTC 2026-12-11 the Cloudflare edge returns a hard **403 "Sorry, you have been blocked"**
(error-1020 class; `__cf_bm` set; **no `x-railway-*`/`x-hikari-trace` → origin never reached**) to the
proxied testing traffic. Rounds 1–6 (17:23–17:38 UTC same day) reached the Go origin cleanly through the
same proxy — so this is a **posture change**: CF bot-management flagged the testing source (cumulative
6-round volume + the sibling session sharing the origin budget).

**DO NOT bypass it.** UA/TLS-fingerprint spoofing, cookie replay, IP rotation = bot-detection evasion,
which is Floor-barred and on the global prohibited list — even in an authorized engagement, even if asked.
Logged as `blocked-by-control` (consistent with round-2's CF-edge SQLi block).

**Legitimate ways access resumes (operator decision):**
1. ~~**Wait out the flag.**~~ **INVALIDATED 2026-12-12** — block persisted ~18.5 h and survived an egress-IP change
   (source-keyed: client fingerprint / ASN / deliberate WAF rule). Replaced by: **contact IG via the support form**
   (only intake channel) — authorized VDP tester, cite Ray IDs `a68d0da38997e22c-MRS` + `a687c9339bd09818-MRS`, ask if
   the block is intentional, request allowlisting / a testing header. Once allowlisted: Lane 0 first, then keep rate LOW
   (≥2 s, small batches).
2. **Program-sanctioned origin-direct.** IF the program authorizes origin testing and supplies an origin
   IP + Host header (or a bypass secret), that is owner-authorized, not evasion — operator supplies it.
3. **Confirm CF edge is even in scope** — often the app origin is the target and CF is the program's own
   control; a WAF/edge block may be out-of-scope by design.

## Lane 0 — access-restored liveness probe (fire FIRST each session)
- `GET /v1/auth/providers` — KNOWN-GOOD oracle: expect `200` + `{"google":false,"discord":true,"steam":false,"passkey":true}`
  **and `x-railway-request-id` + `x-hikari-trace: cdg1.*` headers.** If instead CF 403 "blocked" → still flagged, STOP, wait.

---
## Lane A — `/api/*` parallel-namespace twin  ★ TOP PRIORITY ★
**Why:** `/api/games/search` is a CONFIRMED distinct handler from `/v1/games/search` (different shape:
`{data:[20]}` vs `{degraded,games[≤10]}`) → an `/api/` router exists beside `/v1/`. If `/api/` runs
different/weaker middleware, a twin could skip the auth/invite gate `/v1/` enforces.
**Arsenal:** M-0002 (action-subpath escapes scoping), T-0010 (validate/test twin skips ownership), M-0003 (twin skips scoping).
**Probes** (compare each to its known `/v1/` sibling disposition):
- `GET  /api/me`                      → vs `/v1/me` `401 missing_token`. Anything else (200/different) = **auth skipped on twin → FINDING**.
- `GET  /api/me/settings`             → vs `/v1/me/settings` `401`.
- `GET  /api/auth/providers`          → does the twin exist?
- `POST /api/auth/signup`  {email,password,display_name,device{app_version,arch,installation_id:UUID,name,platform}}  NO invite_code
                                       → vs `/v1` `403 invitation_required`. If ≠ 403 = **gate-skip = master-key**.
- `POST /api/auth/login`   {email,password,device{...}}      → behavior vs v1 `401 invalid_credentials`.
- `POST /api/invitations/check`    {code:"x"}                → vs v1 `200 {valid:false}`.
- `POST /api/invitations/download` {code:"x"}                → gate behavior on twin.
- `GET  /api/games/1`                → does /api expose the {id} IGDB reader too?
- `POST /api/notifications` {app_version,installation_id:UUID}→ vs v1 200.
- `GET  /api/shares/<testtoken>`     → vs v1 `share_not_found`.
- `GET  /api/updates/check?version=1.0.0&platform=windows&channel=stable`
- `GET  /api/health`  ·  `GET /api/status`  ·  `GET /api/version`  ·  `GET /api/v1/me` (double-prefix)
**Oracle:** any /api twin returning data where /v1 requires auth, OR skipping the invite gate, OR exposing a route /v1 404s.
**Escalate:** confirm auth-skip → own-vs-other read (controlled A/B) → if signup-gate-skip: mint controlled acct →
cascade to `/v1/me` + share-token mint + the 4 `/v1/invitations/*` lanes. STOP at one redacted record if any PII appears.

## Lane B — well-known / deep-link / app-link (feeds `clutch://` lane)
- `GET /.well-known/assetlinks.json`          → Android App Links: package name + auto-open https paths + deep-link verbs.
- `GET /.well-known/apple-app-site-association` and `GET /apple-app-site-association` → iOS universal-link path map.
- `GET /.well-known/`  (listing?)  ·  `GET /robots.txt`  ·  `GET /sitemap.xml`  ·  `GET /humans.txt`
**Oracle:** any disclosed package/path/deep-link verb → map, feed the deep-link RCE + /api lanes. (Disclosure lead, low standalone severity.)

## Lane C — ops/debug endpoints not yet tried (Go/Railway idioms; round-2/3 killed actuator/pprof/api-docs/graphql)
- `GET /metrics`     (Prometheus — may leak internal route names/counts)
- `GET /debug/vars`  (Go expvar — distinct from pprof; leaks memstats + os.Args cmdline)
- `GET /healthz` · `/readyz` · `/livez` · `/health` · `/status` · `/version` · `/ping`  (may leak build/commit/version)
- `GET /version.json` · `/build.json` · `/buildinfo` · `/.env` · `/config`
**Oracle:** 200 + internal data = infoleak. Prove real+reachable, show the concrete capability, STOP.

## Lane D — realtime / alt-protocol (desktop app likely uses push/WS)
WS handshake headers: `-H "Connection: Upgrade" -H "Upgrade: websocket" -H "Sec-WebSocket-Version: 13" -H "Sec-WebSocket-Key: dGhlIHNhbXBsZSBub25jZQ=="`
- `GET /v1/ws` · `/ws` · `/v1/realtime` · `/v1/stream` · `/v1/subscribe` · `/v1/notifications/stream` · `/v1/shares/{token}/ws`
- SSE: `GET /v1/events`  with `-H "Accept: text/event-stream"`
- gRPC-web: `POST /` (and `/clutch.v1.Service/Method`) with `-H "Content-Type: application/grpc-web+proto"` → look for `grpc-status` trailer.
**Oracle:** `101 Switching Protocols` / `426 Upgrade Required` / `grpc-status` / event-stream ≠ 404 = net-new protocol route →
CSWSH / origin-check / unauth-subscribe testing. (Handshake only — non-destructive; no message flooding.)

## Lane E — real alt-version (distinguish real handler from the 403/5KB catch-all)
Memory: `/v2/user/*`,`*_log` = uniform 403/≈5–6KB catch-all (NOT routes). Targeted:
- `GET /v2/me` · `/v2/games/1` · `/v2/auth/providers` · `/v0/me` · `/v1.1/me`  → a response DISTINCT from the 403/5KB body = real alt-version API.
- `GET /v1/notifications`  → GET side of the known POST route: `405`+`Allow` confirms POST-only; a GET read-route = IDOR surface.
**Oracle:** any body/size/Railway-header pattern unlike the catch-all = live route.

## Lane F — content-type / parser-diff on the /api twin  (ONLY if Lane A shows /api is softer)
v1 uses strict `encoding/json` DisallowUnknownFields. Re-send an /api twin POST with:
`Content-Type: application/x-www-form-urlencoded` · `multipart/form-data` · `application/xml` · `text/plain`
**Oracle:** /api accepting a body/field v1 rejects (esp. extra fields) = parser-diff → re-run mass-assignment (`is_admin`,`role`,`verified`,`invite_code` bypass) against the laxer twin.

---
## Floor reminders (every lane)
- Controlled accounts only (A+B both operator-owned); STOP on third-party PII after ONE redacted record; STOP the moment an oracle fires.
- No destructive actions; WS = handshake only (no flooding); no brute-force (surgical low-volume only).
- Pace ≥2 s, small batches (≤3–4/call); watch `429 rate_limited` (retry-after ~4 s); sibling session shares the origin budget — never fire simultaneously.
- Proxy always on; persist `.hdr`+`.body` per probe under `recon/clutch-auth-surface-2026-12-11/fire/round7/`.
- Write-back disposition (confirmed/refuted/unreached/blocked) to card `## Live results` + memory after firing.
