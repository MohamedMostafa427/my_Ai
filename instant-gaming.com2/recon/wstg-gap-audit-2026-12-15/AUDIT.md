# WSTG gap audit: INFO-01..10 + CONF-01..11 (2026-12-15)

Desk only. **0 target requests.** Auditor: `bb-wstg-auditor` (fresh context). The orchestrator re-checked every gap against the raw files (§3).
The checklist stops at CONF-11 (there is no CONF-12/13/14 in `methodology/WSTG-CHECKLIST.md`). `hunt-memory/coverage.md` did not exist; this file stands in as the coverage matrix for these rows.

## 1. Row matrix (condensed)

Host groups: www (+auth, same build) · news · clutch · api-svc (search/consent-api/api.) · acp-gated (igstaff, staging.*, ads.) · devops (ig.team, gitlab.*, metabase) · vendor-cdn · mobile.

| WSTG | www | news | everything else |
|---|---|---|---|
| INFO-01 | partial: archive (971k URLs), GitHub and CT done; **no search-engine dorks, Postman, SwaggerHub or paste search** | partial (same) | clutch covered; mobile covered; all other groups partial (no dorks) |
| INFO-02 | covered: CF → Apache, stock 405/400/404, ServerSignature Off (`evidence/server-layer-2026-12-15/fire-4c96d8e8.json`) | partial: origin server never identified from a stock error page | covered / breadth |
| INFO-03 | partial: robots captured; **`/*/docs/{api,guidelines,banners}` never fetched**; sitemap_ig.xml never reviewed; AASA/assetlinks bodies not on disk; webauthn/change-password never checked | partial (sibling only) | clutch blocked-by-control; acp/devops N/A |
| INFO-04 | covered (sibling dirsearch + 1,048-template census + 619-endpoint authed crawl) | covered | devops partial: only port 443 tried on non-CF A records |
| INFO-05 | covered, ≥3 passes; HTML comments desk-checked in this audit (boilerplate only) | covered | covered / N/A |
| INFO-06 | covered | covered | covered / N/A |
| INFO-07 | covered (A, B, D and logged-out walks; payment runsheet) | partial: no dedicated two-role news walk (low value) | clutch blocked-by-control |
| INFO-08 | covered | covered | covered |
| INFO-09 | partial: no advisory table for TCPDF 8.92.1 / marked 15.0.12 / Vue 2.7.16 (EOL); Apache version unobtainable | partial: no Nuxt/Vue 3.5.42 advisory table | covered |
| INFO-10 | covered | covered | covered |
| CONF-01 | covered within the floor | covered | devops partial: the gitlab.igstaff.com vhost has never been probed for liveness in com2 |
| CONF-02 | covered (≥2) | partial: **`/en/api/init?debug=1` / `?env=` staged, never fired** | covered |
| CONF-03 | covered (server half); upload half N/A (it is the intake channel) | partial (low) | N/A |
| CONF-04 | partial: 6 legacy `/min/` bundle existence checks never sent | covered | acp blocked-by-control |
| CONF-05 | partial: `toggle_feedback_ban` moderator verb never fired (its main WSTG row is ATHZ-02) | covered | acp partial: verb tamper on the Basic gate never itemised |
| CONF-06 | partial: **TRACE never sent** (Allow advertises it) | covered | acp partial (same as CONF-05) |
| CONF-07 | covered (HSTS 1y + includeSubDomains, no preload); plain-HTTP redirect not captured | **news sends no HSTS** (verified); apex never captured | covered |
| CONF-08 | unattempted on www | unattempted | sibling: auth prod + auth.staging + gaming-cdn serve the same stale crossdomain.xml (Info, G12/G13) |
| CONF-09 | N/A (no host access) | N/A | N/A |
| CONF-10 | assessed, ≥2 passes, 0 dangling across 113 names | — | — |
| CONF-11 | covered (GCS ×5, Firebase, S3 partners-files anon 403) | — | — |

## 2. Ranked plan items (all need the operator to fire unless marked desk/passive)

| # | WSTG | Host | Test | Mode | Req | Oracle |
|---|---|---|---|---|---|---|
| 1 | INFO-03 | www | GET `/en/docs/api/`, `/en/docs/guidelines/`, `/en/docs/banners/` logged-out; if they redirect to login, repeat as read-only GETs in B's partner session | active | 3 (+3) | 200 doc page for a partner/affiliate API = new entry points; 404/302 = dead |
| 2 | INFO-01 | estate | Search-engine dorks (ext:/intitle:index of/inurl:swagger|docs|ufo|backoffice), Postman public network, SwaggerHub, paste sites | passive | 0 | IG-hosted doc/config or a public collection with IG endpoints; stop at existence, never use |
| 3 | CONF-02 | news | `/en/api/init?debug=1`, `?env=dev`, `?debug=true` diffed against `recon/news-api-2026-12-10/api-init.body` | active | 3 | extra keys / env≠prod = toggle; same body except the ssid nonce = refuted |
| 4 | INFO-03 | www | GET `/.well-known/{webauthn,apple-app-site-association,assetlinks.json,change-password}`, save bodies | active | 4 | AASA/assetlinks paths feed INFO-06; a webauthn origins list feeds the T-0017 hypothesis |
| 5 | CONF-06 | igstaff, staging (IG-ACP) | HEAD / OPTIONS / empty POST / arbitrary method vs the 401 baseline | active | 8 | non-401 with origin content = `<Limit>`-scoped auth. T-0012 is refuted family-wide on IG, so the prior is low |
| 6 | CONF-01 | gitlab.igstaff.com | one GET `/users/sign_in` (liveness only) | active | 1 | GitLab page = still exposed (refresh unfiled sibling bundle C); timeout = close. Do NOT re-run the CVE ladder |
| 7 | INFO-04 | ig.team, gitlab IPs | short TCP-connect admin-port list | active | ~20 | **NEEDS SCOPE CONFIRMATION**: do not fire |
| 8 | CONF-04 | www | 6 legacy `/min/` bundles, fetched same-origin in the logged-out pane | active | 6 | 200 JS = old code still served |
| 9 | CONF-05 | www | `toggle_feedback_ban` from D against controlled A only | active, authed | 2 | **Operator-gated**: the ban may only be revertible from the back office, so A could stay banned |
| 10 | INFO-03 | www | sitemap_ig.xml review (IA copy first) | passive→active | 1-3 | templates missing from `route-templates.txt` |
| 11 | CONF-06 | www | one `curl -X TRACE /en/` (no cookies) | active | 1 | 200 message/http echo = Info ceiling |
| 12 | CONF-07 | apex, www, news | apex HSTS; http:// → https redirects | active | 3 | Info; report only if chained |
| 13 | INFO-02 | news | PUT on an API path + 8.5 KB header (M1/M9 pattern) | active | 2 | stock page identifies the origin server |
| 14 | INFO-09 | www, news | advisory table for TCPDF/marked/Vue 2.7/Vue 3.5/Nuxt, excluding DoS/ReDoS | desk | 0 | reachable non-DoS advisory = new hypothesis |
| 15 | CONF-08 | www, news | `/crossdomain.xml`, `/clientaccesspolicy.xml` | active | 4 | Info only (already Info-recorded on auth/cdn) |
| 16 | INFO-01 | estate | Shodan/Censys cert+host search | passive | 0 | blocked on the Censys key format; low value |

## 3. Orchestrator verification (raw files re-checked)

| Claim | Verdict | Evidence |
|---|---|---|
| docs/{api,guidelines,banners} never fetched | **CONFIRMED** | robots.txt:67-69; banners is only linked (`links-partnership.txt:22`); 0 `/docs/` request URLs in the 3 authed-crawl HARs; no sibling fetch |
| news api/init debug toggle never fired | **CONFIRMED** | `notes.md:253` staged; journal line 24 lists it as a survivor; no fire record |
| webauthn / change-password never checked on www | **CONFIRMED** | only auth.staging (sibling DIFF-TABLE) and clutch (CF-blocked) |
| TRACE never sent | **CONFIRMED** | no TRACE request in com2 or sibling evidence |
| news sends no HSTS | **CONFIRMED** | `recon/active-recon-2026-12-10/live/raw/news.instant-gaming.com__.hdr` has no STS header; www has it |
| CONF-08 "unattempted in either workspace" | **OVERSTATED** | the sibling fetched crossdomain.xml on auth prod/auth.staging/gaming-cdn (G12-04, G13 Info). Still unchecked on www and news |
| Correction 1: notes.md:157 wrongly says www lacks HSTS/XCTO | **CONFIRMED** | the raw www hdr has `strict-transport-security` + `x-content-type-options: nosniff` → annotated in notes.md |
| Correction 2: loader.js query string IS in the CF cache key | **CONFIRMED** | C0/C0b `?igqa=…c1` HIT age 237/239; C1 `…c2` MISS. srv-01 refutation stands (no reflection) |
| Correction 4: fingerprint.md:16 says "Apache behind nginx" | **REFUTED (mis-cited)** | line 16 is the invoice line; line 9 says nginx was never seen on www. Only the retrieval-tags line carries `nginx` (correct estate-wide: clutch/api) |

## 4. Do not re-propose (recorded refuted/exhausted)
clutch unauth surface + CF source block · source maps on all hosts · Firebase/GCS/S3 anon · takeover (0 dangling ×2) · IG-ACP M-0005 / M-0006 / T-0012 header-path-encoding limbs · www server layer 12-15 (status/info, alias, WCD, CRLF, loader reflection) · .git/.env/.htaccess, T-0009 · origin-direct (sibling f26/f38, nil) · news error_log/access_log 403 (CF keyword block) · search API hardened · www CORS · passive deep-recon re-run.

## 5. Needs scope confirmation (do not fire)
- TCP port check on 89.149.243.151 (ig.team) and 193.19.211.29 (gitlab.*): are they IG-dedicated, and does it fit "manual, low-volume"? ig.team submissions are HELD.
- Origin IP 89.149.222.204 (not in DNS) as a direct target.
- instant-gaming.gg, logic-sunrise.com: pending IG reply.

## 6. Update 2026-12-15: item 2 (INFO-01 passive) partly run
See `recon/dorks-2026-12-15/`. The negatives are weak because the search backend ignored operators and declined the ext:/inurl:admin families. The operator should run `MANUAL-DORKS.md` by hand. **Net-new: `ig.team:7000`** (historical HTTPS service from a public ANY.RUN report, 2023). It is added to §5 as needing scope confirmation, together with the ig.team port check (item 7). The /docs pages are not indexed anywhere, so item 1 still has to be fetched live.

## 7. Batch 1 fired 2026-12-15 (evidence/gap-batch1-2026-12-15/)
- Item 1 (INFO-03 docs): guidelines = public brand kit; banners = docs for the known `loader.js`; **api = role-gated beyond partner**: anonymous → 302 login (a route-specific gate, since a random /docs/ path → 404); A → Oops 404; adnnin (partner) → Oops 404. CLOSED as blocked-by-control.
- Item 3 (CONF-02 news init toggle): **REFUTED.** The only differences are the ssid nonce and the clientLastVisit timestamp.
- Item 4 (INFO-03 .well-known): webauthn 404, change-password 404; AASA (`*` + webcredentials) and assetlinks bodies saved. Nothing for T-0017.
