# Deep-recon 2026-12-12 — desk + passive-archive BASELINE

Generated 2026-12-12 16:07 UTC. **Zero HTTP requests were sent to any target host** in this step: inputs are the prior on-disk corpora/notes plus third-party archive APIs only (web.archive.org CDX via direct queries, gau, waybackurls; urlscan.io search API). All downloaded/archived content was treated as untrusted data and parsed with `python3 -I` from a separate script directory (`~/.claude/jobs/39130622/tmp/deep-recon/`). Nothing here is a finding — it is the "already known" set that the live JS-collection pass diffs against.

## Files

| File | Format | Rows | What |
|---|---|---|---|
| `baseline/prior-js.tsv` | corpus, path, filename, logical_name, bytes, sha256 | 72 | every prior JS file: com2-giveaway-2026-12-12 (1), com2-js-2026-12-10/news (10), com2-js-2026-12-10/www (11), sib-corpus-2026-08-03/news (16), sib-corpus-2026-08-03/other (3), sib-corpus-2026-08-03/www (31) |
| `baseline/prior-verbs.txt` | verb<TAB>sources | 111 | `process=` verbs. 79 come from the spec sources (JS 65, notes/README 63); the other 32 only from the sibling inventories (`inv:` = live-captured process-verbs.tsv, `inv-mixed:` = observed list that mixes process/action/action2 names — lower confidence) |
| `baseline/prior-action2.txt` | action2<TAB>sources | 15 | `action2=` sub-actions (kept apart from verbs) |
| `baseline/prior-endpoints.txt` | endpoint<TAB>source | 1898 | jsluice `urls` over the prior JS (local paths only) + route templates from active-recon-2026-12-10 `interesting-templated.txt` |
| `baseline/raw/jsluice-prior.jsonl` | jsluice JSON + `_corpus`/`_file` | 340 | raw jsluice records |
| `baseline/prior-hosts.txt` | host<TAB>sources | 115 | estate hostnames (instant-gaming.com / igstaff.com / ig.team / gaming-cdn.com / fb-analytics.com) from prior JS, notes, endpoints, all-urls.txt, subs/all-names.txt. Contains a few **probe sentinels written in notes** (e.g. `zz…nonexistent` labels) — names, not live hosts |
| `baseline/www-bundle-candidates.txt` | name<TAB>evidence | 40 | www section-bundle names evidenced on disk (see B) |
| `baseline/www-bundle-candidates.detail.tsv` | per-name counts | 40 | refs, files, archive/artifact/notes split, langs seen, corpus bytes |
| `baseline/www-bundle-candidates.excluded.txt` | token<TAB>reason | 17 | rejected tokens (main bundle, probe suffixes, sentinels, traversal) |
| `baseline/other-js-candidates.txt` | url<TAB>tag:source | 326 | non-/min/ in-scope JS (see C) |
| `baseline/news-chunks-prior.txt` | chunk<TAB>sources | 1522 | news (Nuxt) `/_nuxt/*.js` chunk names known before this pass (see E) |
| `passive/archive/archive-urls-merged.txt` | url | 107625 | every in-estate URL from this run's archive pulls (normalised https://host/path?query) |
| `passive/archive/net-new-urls.txt` | url | 105541 | merged minus active-recon-2026-12-10 `all-urls.txt` |
| `passive/archive/net-new-hosts.txt` | host<TAB>count<TAB>where | 0 | hosts in the archive data not in prior-hosts / prior all-urls |
| `passive/archive/net-new-routes.tsv` | template, net_new_urls, sibling_archive, example, archived_status | 7040 | net-new route templates (numbers/ids/hashes/lang/slugs normalised; catalogue children collapsed to `{var}`) |
| `passive/archive/net-new-routes-interesting.tsv` | score + the above | 384 | keyword-ranked subset (auth/api/admin/partner/payment/giveaway/export/download/token/debug/upload…); static assets excluded; archived-404-only demoted |
| `passive/archive/net-new-routes-top60.tsv` | same | 46 | host-diverse top slice (stock-product hosts capped at 3) returned to the orchestrator |
| `passive/archive/net-new-js-urls.txt` | url<TAB>sources | 23752 | net-new JS URLs (23503 are /min/ `?v=` variants = B, 0 are /_nuxt/ = E; the rest were folded into C) |
| `passive/archive/sources-status.tsv` | source, status, urls_loaded | 63 | per-source outcome (incl. failures) |
| `passive/archive/raw/` | raw tool/API output | — | gau, waybackurls, urlscan JSON, CDX prefix pulls (`cdx-*.txt`), per-host pulls (`cdx-hosts/`), status/mimetype pulls (`cdx-status/`), `.status` = HTTP code from the archive API, `fetch.log` |

## Method

**A1 prior-js.tsv** — sha256 over com2 `recon/js-2026-12-10/{www,news}`, sibling `recon/live-collect/corpus-2026-08-03/{www,news,other}`, com2 `recon/giveaway-christmas-2026-12-12/*.js`. logical_name: `ig-igv2-js-en-<x>.js` / `www-<x>.js` → `<x>`; `ig-igv2-js[-en].js` / `www-core.js` → `main`; `auth-core.js` → `auth:main`; news/other → filename. Several sibling www files are **0 bytes** (blog, dailyDeals, privacy, prod, userLibrary) — the name is evidenced, the content is not.

**A2 prior-verbs.txt** — JS: `process:'x'` / `"process":"x"` / `process=x` / `.process=` / `['process']=` / `append('process','x')` / hidden `<input name=process value=x>` (both orders), plus ternaries (`process:c?'a':'b'`), variable refs (`process:v` → `v='x'` assignments in the same file) and `switch(….process)` `case'x'`. Notes (com2 notes.md, com2 js-2026-12-10/README.md, sibling notes.md): strict code-shaped patterns, the explicit verb blocks/tables, and slash/brace lists in verb-context lines (a list is only accepted when one member is already a known verb; members must be snake/camel identifiers). Contextual hits were hand-reviewed; three bad citations were removed (`json_encoded` = prose "json_encode'd"; `delete`/`product` = prose / bundle names). The sibling L2777 129-verb fuzz census and wordlist guesses are **not** evidence and were not used. Sibling inventories are appended with explicit `inv:`/`inv-mixed:` labels — filter on the source column if you need spec-sources only.

**A3/A4** — jsluice was only ever given local file paths. Hosts are matched with label boundaries (so `instant-gaming.com.br` etc. are excluded).

**B www-bundle-candidates** — sources: prior corpus filenames + every `/min/ig-igv2-js-*` reference in .html/.js/.md/.txt/.har/.json(.jsonl/.tsv/.hdr) under com2/recon, com2/execution and the sibling tree, including this run's raw archive pulls. Lang segment normalised to `en`. Excluded as non-evidence: wordlists, fuzz/dirsearch reports, `.git`/worktrees, this pass's derived files, probe sentinels (`zz…`, `nonexistent`, `%`-encoded/traversal), backup/map probe suffixes (`.map/.bak/.old/.orig/.save/.swp/_`), and `main`/`core`. Evidence class per name (`.detail.tsv` column 2): `corpus-file` (a prior corpus holds the file) or `artifact` (referenced by captured html/js/har/json or by archive data); the archive/artifact/notes file split is in the same row.

- 40 names: account, blog, blogArticle, cartPage, category, contact, contest, dailyDeals, discordBot, discordConnect, faq, feedback, giftCard, giveaway, history, historyDetails, home, landing_pages, lostpassword, partnership, payment, privacy, prod, product, promo_page, recap, redeem, register, reviewPage, search, subHome, supportThread, terms, topsales, tutorials, upcoming_games, user_profile, userFriends, userLibrary, wishlist.
- Archive-only evidence (never captured by us; IA has them): contest, faq, giftCard, landing_pages, promo_page, recap, tutorials.
- Present in a prior corpus only as a 0-byte file (name evidenced, content not): blog, dailyDeals, privacy, prod, userLibrary.
- Legacy-only names seen in `ig-igv1-js-*` / `ig-js-*` families but **never** as `ig-igv2-js-*` (inference only — NOT candidates): indies, reviews, security, shop, toptrending.
- Per the com2 js-2026-12-10 README, a non-existent `/min/ig-igv2-js-<lang>-<name>.js` answers 200 with a 1-byte body, so a 200 alone never proves a name.

**C other-js-candidates** — absolute estate-host `.js` URLs (incl. `\/\/`-escaped) from artifacts, notes and the raw archive pulls; relative `src/href` refs only for IG prefixes (`/themes/`, `/api/`, `/obh8/`) and only from IG-captured pages (third-party subdomain-source pages excluded). Host for relative refs is inferred: ACP-titled/igstaff/backoffice pages → `igstaff.com` (exact vhost unverified), auth.staging captures → `auth.staging.instant-gaming.com`, auth captures → `auth.`, else `www.`; ambiguous staging refs dropped. Excluded: clutch.instant-gaming.com, `/cdn-cgi/`, `/min/` (=B), news `/_nuxt/` (=E). Tags: `artifact`, `relative-ref`, `notes-only` (URL appears only in notes/probe logs — e.g. guessed tk `tag_*` variants), `archive-net-new` (only in this run's archive data and not in the prior all-urls).

- by tag: archive-net-new 229, artifact 75, relative-ref 12, notes-only 10.
- by host: rancher2.ig.team 124, www.instant-gaming.com 96, n8n.igstaff.com 33, news.instant-gaming.com 16, airflow.ig.team 12, tk.instant-gaming.com 12, igstaff.com 9, metabase.ig.team 5, metabase.igstaff.com 5, airflow.igstaff.com 4, auth.staging.instant-gaming.com 3, auth.instant-gaming.com 2, servers.instant-gaming.com 2, www.fb-analytics.com 2, s1.gaming-cdn.com 1.
- Most archive-net-new rows are stock-product static chunks on ig.team / igstaff.com (Rancher dashboard, Metabase, Airflow, n8n). ig.team hosts are NXDOMAIN per the 2026-12-10 pass, so their archived JS is reachable only via IA.

**D archive delta** — sources: `gau --subs` (240 s cap), `waybackurls` (240 s cap), urlscan search (`domain:instant-gaming.com`, size=100), and targeted IA CDX prefix queries (www `/min/`, `/themes/`, `/api/`; news `/_nuxt/`; auth host; per-host for every estate host in subs/all-names.txt; whole-domain for igstaff.com, ig.team, fb-analytics.com) — a full www CDX pull is 420 pages and was out of scope for a light delta. Merged 107625 in-estate URLs; 105541 net-new vs all-urls.txt (the 2026-12-10 pass never got the www wayback corpus because IA was down, so most of the delta is www `/min/` `?v=` variants and product pages). Net-new hosts: 0. Net-new templates 7040, keyword-interesting 384. IA canonicalises `www.` away, so the `instant-gaming.com/*` per-host query returned www URLs (truncated at the 20 000 limit). Every non-200 per-host pull got one spaced retry (most recovered: tk, servers, staging, auth.staging, n, track…); the failed whole-domain JS (mimetype) query was replaced by narrow www prefix pulls (`/obh8/`, `/search-index/`, `/tools/`); and a small statuscode/mimetype pull (`raw/cdx-status/`) for ig.team, igstaff.com, auth, consent-api and the `.well-known` crawler-probe paths feeds the `archived_status` column. Ranking demotes to score 1 (kept in the file, dropped from the top slice): archived-404-only routes, the 8-name `.well-known` crawler sweep unless IA saw a 200, and stock-product (Metabase/Rancher/Airflow/GitLab) paths other than their roots/logins — those are JS string literals the crawler resolved against an SPA that answers soft-200 index.html. Analytics beacons with >12 query keys (GA4 via `/obh8/ag/g/c`, tk pixels) collapse to `?{beacon-params}`.

Archive-only routes are **leads, not surface proofs**: many on stock products (Metabase/Airflow/Rancher) are JS string literals a crawler resolved as URLs, and `.well-known/*` hits are crawler probes; the `archived_status` column (IA CDX statuscode/mimetype for the small estates) shows what IA actually got back (`?` = no status pulled for that host).

**E news-chunks-prior** — union of prior corpus news filenames, `./X.js` imports referenced inside prior news chunks (jsluice), and every `news.instant-gaming.com/_nuxt/*.js` URL in active-recon-2026-12-10 all-urls.txt and this run's archive pulls: **1522** distinct chunk names (44 of them are in, or imported by, the prior corpora; the rest are archive-only historical builds).

## Archive source status

| source | status | URLs loaded |
|---|---|---|
| gau-subs-instant-gaming.com.txt | ok-PARTIAL (only the wayback provider returned data: commoncrawl provider connection refused, otx/urlscan providers returned 0 - see raw/gau-nowayback-verbose.err) | 1608 |
| waybackurls-instant-gaming.com.txt | PARTIAL/near-FAILED (18 urls only; full-domain IA CDX pull truncated/slow - IA 503/504s this session) | 18 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-auth-host.txt | http=200 | 750 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-domain-js.txt | http=504 FAILED | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-gaming-cdn-js.txt | http=504 FAILED | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-news-nuxt.txt | http=200 | 1685 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-www-api.txt | http=200 | 6 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-www-min.txt | http=200 | 23648 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-www-obh8.txt | http=200 | 15986 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-www-search-index.txt | http=200 | 176 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-www-themes.txt | http=200 | 6982 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-www-tools.txt | http=503 FAILED | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/dom-fb-analytics.com.txt | http=200 | 2913 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/dom-ig.team.txt | http=200 | 1062 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/dom-igstaff.com.txt | http=200 | 378 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-01net.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-ads.instant-gaming.com.txt | http=503 FAILED | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-api.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-auth.staging.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-bastien-26032024.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-consent-api.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-consent-api.staging.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-divi-25032024.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-divi-network-tmp.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-dmarc.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-email.email.instant-gaming.com.txt | http=200 | 4 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-email.instant-gaming.com.txt | http=200 | 2 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-email.n.instant-gaming.com.txt | http=200 | 12 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-email.news.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-email.test-email.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-emailing.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-etcwmg.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-fps.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-gaming-cdn.com.txt | http=200 TRUNCATED(hit CDX limit) | 20000 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-ig-httpd.ig.ig-prod.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-instant-gaming.com.txt | http=200 TRUNCATED(hit CDX limit) | 20000 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-local.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-n.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-n2.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-n3.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-o1.n3.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-o1.news.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-s1.instant-gaming.com.txt | http=200 | 2679 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-s1.local.gaming-cdn.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-s2.instant-gaming.com.txt | http=200 | 2270 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-s3.instant-gaming.com.txt | http=200 | 1933 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-search.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-server.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-servers.instant-gaming.com.txt | http=200 | 43 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-staging-news.instant-gaming.com.txt | http=200 | 1 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-staging.gaming-cdn.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-staging.instant-gaming.com.txt | http=200 | 3 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-staging.news.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-tk.instant-gaming.com.txt | http=200 | 5467 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-track.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-ufo.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-wildcard.staging.gaming-cdn.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-wildcard.staging.instant-gaming.com.txt | http=200 | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/host-www.gaming-cdn.com.txt | http=200 TRUNCATED(hit CDX limit) | 20000 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/jsonly-s1.gaming-cdn.com.txt | http=504 FAILED | 0 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/jsonly-s2.gaming-cdn.com.txt | http=200 | 3 |
| com2/recon/deep-recon-2026-12-12/passive/archive/raw/cdx-hosts/jsonly-s3.gaming-cdn.com.txt | http=504 FAILED | 0 |
| urlscan-search-domain-instant-gaming.com.json | ok total=61 results=61 | 122 |

Failures / partials to keep in mind: IA was slow and intermittently 503/504 this session (the `?filter=` JS-only CDX queries for the whole domain and gaming-cdn timed out); `waybackurls` returned only 18 URLs (its single full-domain pull truncated); gau got data from its wayback provider only (commoncrawl refused the connection, otx/urlscan providers returned nothing without keys). Re-run the failed CDX queries when IA is healthy if the JS census needs them.

## Floor: third-party PII / secret redaction

Archived URLs carry other people's data (tracking beacons, old forum session ids, newsletter links with subscriber e-mails). Every file this pass wrote — **raw archive output included** — was redacted in place before analysis: e-mail addresses → `[REDACTED-EMAIL]`; values of session/token/auth/reset/key/code/hash/uSid/sid and of tracking identifiers (cid/uid/esvuid/esvccid/_ga/gclid/msclkid/fbclid…) → `[REDACTED]` (redaction helper `redact_text()` in the script dir; the diff applies the same redaction to the prior URL list so nothing re-surfaces as "net-new"). Totals now on disk: 30 e-mail and 112218 parameter-value redactions across 11 files. No value was printed or reused; the raw files are therefore not byte-exact IA output.

## Desk leads surfaced by the archive delta (unverified — leads, not findings)

1. **`action2=newsletter_unsubscribe` with the subscriber e-mail and a 32-hex `uSid` in a GET query on the www root** — 8 IA captures (redacted record: `https://www.instant-gaming.com/?action2=newsletter_unsubscribe&email=[REDACTED-EMAIL]&uSid=[REDACTED]`). `newsletter_unsubscribe` is not in `prior-action2.txt`. PII + a per-user token in a URL that public archives captured. Captured tokens belong to third parties: never replay them. If pursued, reproduce the link shape with a controlled account only (is `uSid` a session or unsubscribe token? does it expire, or does it act on other users?). One redacted record, then stop.
2. **servers.instant-gaming.com is a Flutter web app** (`main.dart.js`, `flutter.js`, `core-config.json?cachebuster=`, `version.json`, `/create/<game|id>`, `?igr=` affiliate param) — the host was known, its JS was not; no prior corpus holds it.
3. **tk.instant-gaming.com** (vendor-operated per scope.md — archive the ticket before submitting): IA holds `/50326/_debug.js` (crawler-resolved or a real debug tag variant; the sibling probe logs tried `tag_50326_1_debug.js`) and the `/p/v.gif`, `/t/s.gif`, `/anonymize/...` beacon endpoints.
4. **ig.team stock-product roots** archived with status: `prometheus.prod.ig.team/` 403; airflow/airflow2 `/login/`, gitlab `/users/sign_in`, rancher2 `/dashboard/` and metabase `/admin` (SPA soft-200) 200; node/node-staging/staging.ig.team 302. ig.team hosts were NXDOMAIN on 2026-12-10, so these exist only in the archive.
5. **gaming-cdn.com (apex) and s2.gaming-cdn.com** answered `/.well-known/assetlinks.json` 200 application/json in 2023 (Android app-link file), and the apex has IG-app paths archived (`/affgames/`, `/axlr/`, `/<lang>/search/`, `?r_url=`) — the apex served or mirrored the storefront at some point.
6. **`/_/` language-neutral prefix on www** (`/_/giveaway/<streamer>`, `/_/<id>-<slug>/`) and odd archived paths (`/(en%7Cru)/partnership/`, `/admin`, `/administrator`) whose archived status was not pulled (the www `.well-known` status pull returned 503) — unverified; `/admin`-style paths in IA are often third-party scanner probes.

## Hand-off to the live JS-collection pass

- Diff fresh bundles against `prior-js.tsv` (sha256) and fresh `process`/`action2` values against `prior-verbs.txt` / `prior-action2.txt` — anything absent is net-new.
- Bundle names to request are in `www-bundle-candidates.txt`; archive-only and 0-byte-corpus names are the ones with no current content on disk.
- News: anything not in `news-chunks-prior.txt` is a new build/chunk.
- Operator-fires and the engagement floor apply to that pass; this baseline sent nothing to the target.
