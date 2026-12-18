# Subdomain re-survey — orchestrator verdict (2026-12-16)
Operator "pivot to new asset" → chose "re-survey subdomains". bb-recon P4 liveness+fingerprint of 34
under-tested in-scope hosts + orchestrator follow-up on the two reachable JSON APIs.

## Result: NO NET-NEW REACHABLE ATTACK SURFACE (clean negative)
- **Dev-leftover / mystery hosts DEAD:** 01net, divi(+dated/tmp), bastien(+dated/tmp), local, server, s1-3,
  n/n2/n3, etcwmg, footest, ufo, track, test-email = **NODATA** (name-in-zone, no A/AAAA — apex wildcard
  NOERROR, not real web hosts). All 10 igstaff mystery names (m/mlflow/n8n/node/staart/whw/ww45/battleroyal/
  cc/int/airflow) = **NXDOMAIN**. **No dangling CNAME → no takeover candidate** (zero CNAMEs on any host).
- **api.instant-gaming.com = BLOCKED-BY-CONTROL (interactive CF Turnstile).** Real-browser pane shows the
  "Verify you are human" **interactive checkbox** (Ray a6af95bbbcdde21d). Completing a CAPTCHA/bot-check is
  PROHIBITED (floor + global rule) → NOT evaded, NOT clicked. api. is a dedicated API host behind an
  interactive bot-gate; no legitimate unauth access without evasion. Recorded, stopped. (Distinct from
  clutch, which passed CF *passively* — api. demands interaction.)
- **search.instant-gaming.com = ALREADY EXHAUSTED/HARDENED (do NOT re-fire).** The real route grammar is
  `GET /search/products?lang&country&q&facets&page&per_page&sort_by&name&is_draft&_nb_orders&tags`
  (+/search/companies,/tags) — Typesense proxy. The full injection/over-fetch matrix was fired 2026-12-13
  ("do-all", journal): facet/param/sort/collection allowlists, `_eval` sort blocked, `is_draft=1`→0 docs,
  `filter_by`/`include_fields`→400, users/orders/admin collections→404, per_page≤60, name/country/lang
  validated. NO FINDING, T-0008 written back blocked-by-control. Only plain `field:dir` sort passes =
  public bestseller ordering (info-only).
- **node.igstaff.com** = http 302 → :8443 origin **522 (down)**; **ads.** = origin 403; **fps.** = 526;
  **metabase.igstaff.com** = mTLS-gated (400 no client cert); **o1.n3/o1.news** = SendGrid, no web listener.
  None a distinct reachable unauth app.

## NET
The re-survey confirms the in-scope estate is comprehensively covered: no net-new reachable, unhunted,
unauth web host exists. Every under-tested name is non-resolving, bot-gated (api. Turnstile — floor stop),
origin-down, mTLS-gated, or already-exhausted (search./clutch.). The remaining engagement value is wholly
operator-gated (authed www/news deep-crawl, SSO with test Google/FB identities, clutch invite code, or a
funded purchase) — none fireable creds-free. Raw: recon/survey-2026-12-16/p4/.

## api.instant-gaming.com — host-wide Turnstile confirmed (2026-12-16 follow-up)
Operator "lets hunt on api.". Checked whether the interactive CF Turnstile is only on `/` or host-wide, and
whether any IG client uses this host (to replicate a legitimate request).
- **No IG client references api.** — www/news/mobile all use www./news./consent-api. Zero api. route grammar
  in any harvested bundle/APK; the bare "api.instant-gaming.com" strings on disk are all DNS/recon output.
- **Turnstile is HOST-WIDE.** 12 paths probed (real-browser pane, GET, Accept: application/json, paced):
  /robots.txt /.well-known/security.txt /health /healthz /status /v1 /api /graphql /openapi.json
  /swagger.json /metrics /favicon.ico — **ALL = 403 `cf-mitigated: challenge`, text/html ~5.8KB "Just a
  moment"**. No ungated path; even static files/well-knowns are challenged. Access requires a cf_clearance
  cookie minted by SOLVING the Turnstile.
- **Floor stop:** solving/clicking the Turnstile = completing bot-detection (PROHIBITED); spoofing UA/TLS/
  fingerprint = bot-evasion (Floor-barred). No legitimate client to emulate. ⇒ api. is CONCLUSIVELY
  BLOCKED-BY-CONTROL for non-evasion access. No huntable unauth surface; no finding.
- **Only legitimate unblock = OPERATOR solves the Turnstile in their own browser** (a human answering a
  presented CAPTCHA is fine), capturing the cf_clearance cookie for that session; the API routes could then
  be mapped within the ~30-min cleared window (still unauth beyond the bot-gate). Note: api. being walled
  behind a host-wide interactive bot-gate suggests an internal/partner API not intended for public unauth
  access (may be out of the spirit of "public APIs reachable without privileged access", though in scope as
  a subdomain). Worth one question to IG about its intended access.
