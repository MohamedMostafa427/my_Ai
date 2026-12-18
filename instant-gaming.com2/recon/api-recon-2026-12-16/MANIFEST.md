# MANIFEST — api-recon-2026-12-16

**Scope:** api.instant-gaming.com (+ api.staging.) — in-scope publicly-discoverable subdomain; public API.
**Method:** passive DNS/TLS + passive archive attempts + bounded logged-out pane probes (2 s spacing).
Follows the rung-1/2 pane work in `evidence/api-pane-recheck-2026-12-16/` (not re-run here).

## Collected (raw)
- `cdx-api.txt` — IA CDX response = **"Internet Archive: Temporarily Offline"** (service outage, not env block).
- `urlscan-api.json` — urlscan.io `domain:api.instant-gaming.com` → `{"results":[],"total":0}` (30-day cap).
- DNS + TLS inline (below).

## Net-new observables
1. **DNS:** `api.` and **`api.staging.instant-gaming.com` both resolve to the SAME Cloudflare edge**
   `104.18.5.124 / 104.18.4.124`. `host-api.` / `host-consent-api.` = no A record (dead; matches memory).
2. **`api.staging.` is LIVE and NOT a softer target.** `GET /api/ping` → 200 `{"success":true,"ping":"pong"}`
   (no challenge, no IG-ACP 401). Same `/api/` carve-out as prod. Error pages = same prod-mode Symfony
   "Oops!" + New Relic (31320–31328 B). **Dev-mode info disclosure REFUTED:** no `X-Debug-Token`, no
   profiler toolbar, no stack-trace/Whoops page, no `APP_ENV=dev`. `/api/_profiler` → distinct 2105 B
   prod-404 (no NREUM) ⇒ WebProfilerBundle present-but-disabled. `/api/_wdt`, `/api/doc` → normal 404.
3. **TLS:** single-SAN **Google Trust Services** cert (`CN=api.instant-gaming.com`, SAN = that host only).
   No sibling hostnames leaked. (Issuer GTS, not Cloudflare Universal.)

## Unreached (retry when source is back)
- **Archived URL history for api.** — the one route left that could reveal the real `/api/` route
  grammar. IA offline today; crt.sh → conn-fail; OTX → 403; urlscan → 0 (30-day cap). **UNREACHED, not
  refuted.** Retry IA CDX / crt.sh when they recover; consider CommonCrawl index as another alt.

## Disposition
No finding. api. + api.staging = hardened prod-mode Symfony behind CF, `/api/` carve-out, `/api/ping`
the only visible route; all guessed nouns 404. Route grammar still unrecoverable from any on-disk
artifact or reachable archive. **Lane stays PARKED**; single open retry = archives when IA/crt.sh recover.
Per /recon 5-minute rule: surface is 404/static with no params → nothing more to pull here now.
