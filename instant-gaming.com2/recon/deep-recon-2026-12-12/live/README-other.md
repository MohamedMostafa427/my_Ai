# Live liveness + JS harvest, NON-www hosts (2026-12-12)

Stage: deep-recon 2026-12-12 / live / other. Operator asked for a deep recon + JS collection pass ("ok lets deep recon on ig then collecting js"). Engagement `live.json confirmed:true`. This stage sent nothing to `www.instant-gaming.com`; the www stage owns that host. Nothing here is a finding. The files are raw collection plus desk deltas, and the deltas are leads only.

## Floor compliance

| item | value |
|---|---|
| proxy | every request went through Burp `127.0.0.1:8080`. `http://burp/` returned 200 before any target traffic, and the fetcher re-checks it on each run |
| method / auth | GET only. No Cookie header, no cookie jar, no auth header, fixed Firefox 128 UA, no automatic redirects (the auth redirects were followed by hand: same host, max 2) |
| pacing | one process at a time (flock), at least 2.3 s enforced in `otherfetch.py` with `time.sleep`. Smallest observed start-to-start gap was **2.42 s** |
| window (UTC) | 2026-12-12T16:33:42.540Z to 16:37:22.218Z |
| requests | **43**: news 28/160, auth 8/12, tk 2/12, igstaff.com 2/12, www.fb-analytics.com 1/12, auth.staging 1/12, metabase.igstaff.com 1/12 |
| statuses | 200 x31, 404 x5, 401 x3, 302 x2, 301 x1, 400 x1 |
| CF block / challenge / 429 | **none**. The STOP rule never fired and no `cf-mitigated` header appeared. clutch.instant-gaming.com was not contacted |
| untrusted data | bodies are saved under this dir and parsed only with `python3 -I` regex scripts from `~/.claude/jobs/39130622/tmp/deep-recon/` (`otherfetch.py`, `other_inventory.py`) |
| PII | none encountered. Session cookies the hosts set were not stored or reused, and the `.hdr` files hold their raw values, so redact them before sharing |

## Layout

- `requests-other.tsv`: `utc_ts, method, url, status, bytes, cf-ray, saved_path`, one row per request.
- `requests-other.meta.tsv`: sha256, content-type, location, last-modified, etag, server, cache, www-authenticate, x-powered-by, set-cookie names, cf-mitigated.
- `skipped-other.tsv`: fetcher-level skips (none). Candidates skipped by design are listed under step 6.
- `hosts/LIVENESS.tsv`: every host and URL touched with status, server, title and notable headers, plus the DNS-dead candidates that were not requested.
- `news/pages/en.html`, `news/_nuxt/*.js` (23), `news/INVENTORY.tsv`, `news/bfs-state.json` (BFS order and parents), `news/maps/_non200/`, `news/other/_non200/`.
- `auth/pages/*` (3 hops), `auth/js/*`, `auth/INVENTORY.tsv`, `auth/staging/_non200/`.
- `tk/tag_50326_1.js`, `tk/STATIC-CHECK.json`, `tk/INVENTORY.tsv`, `tk/_non200/`.
- `igstaff/_non200/root.html.401.body`, `igstaff/_non200/px.js.401.body`, `igstaff/metabase/_non200/`, `igstaff/INVENTORY.tsv`.
- `cdn/www.fb-analytics.com/eck/_non200/`, `cdn/INVENTORY.tsv`.
- `collected-other.json`: the 28 JS files with content (url, path, bytes, sha256, vs_prior).
- Every saved body has a sibling `.hdr` holding the full raw response headers, including the proxy CONNECT block.

## Step 1: liveness

The candidate list was **empty** (no net-new or revived hosts from passive enum), so nothing was probed for this step. Host roots touched in later steps are in `hosts/LIVENESS.tsv`.

## Step 2: news.instant-gaming.com (Nuxt)

- `GET /en/` returns 301 to `/en` (Apache-style, `max-age=60`). `GET /en` returns 200 with 101,666 B, title "Video Game News, for PC and Consoles - Instant Gaming News".
- It is a Nuxt **SPA shell**: `serverRendered:false`, `prerenderedAt` 2026-12-11T17:02:01Z, `buildId 1ea74faf-5306-46a9-8f8c-99a75e70f1b4`, `buildAssetsDir /_nuxt/`, `cdnURL ""`, `apiBase "api"`. There is no `__NUXT_DATA__` payload. The importmap is `#entry -> /_nuxt/BkUBPHdH.js`. `window.appData.content` holds inline public JSON (categories and similar).
- **Full build harvested: 23 JS chunks, BFS closed** (no unfetched names; 23 of the 160-request cap used for chunks).
  - **10 same**: byte-identical to `com2-js-2026-12-10/news`, re-fetched to verify the "hashed name means same content" rule. The entry `BkUBPHdH.js` is unchanged since 2026-12-10.
  - **13 new to the corpus**: route chunks listed only in the entry's `__vite__mapDeps`: `zBo8f7oZ B0BJBb9y DKXZ0Tmo DeRZWLsq BhuynIs2 CUxUMl8_ qCiR3Eb8 BlixWHoj D0vM_ARq BHGGKQUh DV49py_o C828Nsyb Blcw7un4`. IA had already archived all 13 names, so they are new content for us but not a new build.
- `builds/latest.json` and `builds/meta/<buildId>.json` are **not referenced** by the HTML or any of the 23 chunks (app manifest off), so they were not fetched.
- The `.map` probe on the entry (`/_nuxt/BkUBPHdH.js.map`) returned **404** (6,924 B IG "Oops" page). No chunk has a `sourceMappingURL`.
- Third-party loaders (out of scope, not fetched): GTM `GTM-N3PXZLKF` via `www.googletagmanager.com/gtm.js?id=`, and the New Relic inline loader `nr-loader-rum-1.324.1` (appID 740418476, licenseKey 548e8d9732, public) whose agent chunk comes from js-agent.newrelic.com.
- Desk observables from the 13 new chunks (raw leads, not findings). The client grammar for the news comment surface is now JS-evidenced. The sibling knew this surface (`runsheet-news-rehunt-2026-06-19.md`, `runsheet-www-comment-surface-2026-08-05.md`), so do not treat it as new attack surface.
  - The URL builder in `DXb2zgSG.js` is `` `${origin}${langPrefix}/${apiBase}/${path}` ``, so calls go to `https://news.instant-gaming.com/{lang}/api/<path>`. Paths starting with `authentication` go to the auth domain instead.
  - Templates (`DeRZWLsq.js`, `zBo8f7oZ.js`, `CUxUMl8_.js`): `articles/${id}`, `articles/${id}/reactions`, `articles/${id}/comments`, `articles/${id}/comments/${cid}` (edit and `DELETE`), `articles/${id}/comments/${cid}/votes`, `articles/${id}/comments/${cid}/report`, `articles/${tag}?page=`, `categories/${slug}?page=`.
  - Components: `ArticleCommentEntity`, `ArticleCommentWriteBox`, **`ArticleCommentModerateModal`** (moderation UI in the public bundle, with the "(admin)" label, `user.is_staff`, `_NEWSARTICLE_COMMENT_DELETED_BY_MODERATOR_`), `Reactions`, `SearchPage` (uses `searchLocalStorage`), `CategoriesPage`.
  - `innerHTML` render sinks in comment and article views: `user.nickname` (comment author), the comment body (`innerHTML:h(me)`), the replied-comment preview, and `review.html_summary`. There is also a client-side auto-linker that builds `<a href="${e}" rel="noopener noreferrer" class="comment-link internal">${n(e)}</a>`. These are desk candidates for the existing comment-XSS card only (two controlled accounts, benign marker).

## Step 3: auth.instant-gaming.com

- Redirect chain (all on the auth host, 2 follows): `/en/` 302 to `/?showLoginBox=true`, then 302 to `https://auth.instant-gaming.com/en/?showLoginBox=true`, which returns 200 with 198,683 B. The page is the **storefront home template** served on the auth host (title "Buy your video games cheaper for PC and consoles - Instant Gaming"). There is no standalone login page logged-out.
- Response `Link` preload names a theme path not seen before: `/themes/assets/store/store.css?v=9ce43c62` plus barlow woff2 fonts (CSS and fonts only, not fetched).
- Script refs are all **relative**, so all are hosted on auth. **No www-hosted refs.**

| file | bytes | vs_prior | note |
|---|---|---|---|
| `/themes/igv2/js/jquery-3.6.3.min.js` | 89,947 | new | byte-identical to the www-stage copy |
| `/themes/igv2/js/vue.min.js` | 107,679 | new | byte-identical to the www-stage copy |
| `/min/ig-igv2-js-en.js?v=9ce43c62` | 259,022 | **changed** | prior `auth:main` = sib `auth-core.js` 382,781 B (2026-08-03). Now a trimmed main: its string set is a **strict subset of www main** (0 auth-only strings, 485 www-only) |
| `/min/ig-igv2-js-en-home.js?v=9ce43c62` | 0 | absent | 200 with 0 B is the `/min/` absent-name answer, same shape as on www |
| `/obh8/?id=` (dynamic GTM loader, `i=''`) | 630,746 | new | GTM-K27NW62 **v101**, same container as www. Only the Google gtag runtime build differs (symbol renames, `user_data_mode`), so it is not an IG change |
| `https://tk.instant-gaming.com/50326/tag_50326_1.js` | - | - | Wizaly tag, see step 4 |

- Observable in auth/www main: `loadFbAnalytics()` calls `POST /{lang}/ {process:'prelogin', usid}` (the verb is already in `prior-verbs.txt`). If the response has `xl`, it injects `https://<current-subdomain>.fb-analytics.com/?xl=<xl>` and adds `&xd=1` when `navigator.webdriver` is set. That is a bot-fingerprint beacon on the in-scope `fb-analytics.com` family, with the subdomain mirrored from the IG host (for example `auth.` or `www.`). It was not requested: it needs a POST and a session.

## Step 4: tk.instant-gaming.com (Wizaly tag, AID 50326)

- `tag_50326_1.js` is referenced from the giveaway `live1.html`, all 15 www pages and the auth page. It was fetched once.
- Response: 200, 32,598 B, sha256 `d497af27ae0061dd06a632330ae37bbc621a9c174d3450468c1f7393a44c178e`, `server: nginx`, no CF, `Last-Modified: Wed, 19 Aug 2026 13:46:27 GMT`, `ETag "6a85b3b3-7f56"`.
- **vs 2026-08-03 corpus copy** (32,498 B, `81220187…`): **changed**. The prior copy is the pre-patch build. The prior Last-Modified was not recorded (no `.hdr` in the sibling corpus).
- vs the 2026-09-06 CDP capture (32,595 B): identical apart from the leading UTF-8 BOM (+3 B). The deployed build has not changed since 2026-08-19.
- Static T-0005 marker check (`tk/STATIC-CHECK.json`, no exploit attempted):

| marker | now | 2026-08-03 |
|---|---|---|
| literal `@js:` in config | **0** | 0 |
| literal `@dlv:` | 28 | 28 |
| evaluator | `function y(t,i)` | `function y(t)` |
| `case"js"` | `return i?"":eval(…)` (gated) | `return eval(…)` |
| initProduct `hu()` | `br(o(0),!0),lr(o(1),!0),vr(o(2),!0),pr(o(3),!0)`, **raw-store flag passed** | `br(o(0)),lr(o(1)),…`, no flag |
| stored-var serializer `wi()` | `y(n,!0)` | `y(n)` |
| residual single-arg `y(n)` (condition evaluator, values from config) | 2 | 3 |

  **Verdict (static): the patched build is still deployed.** The product-param setters store raw and never reach the eval path, so the reflected `wiz_product`/`esv_product`/`utm_product` route and the persistent `wzup`/`wzvp` route are closed. The `@js:` eval sink still exists in the code. This agrees with the T-0005 2026-12-06 live result.
- `/50326/_debug.js` (archive-only) returned **404** (nginx "The page is not found", 3,464 B).

## Step 5: igstaff.com

- `GET /` returned **401** `WWW-Authenticate: Basic realm="IG ACP"` (Apache 401 body via CF, PoP CDG, sets the `ig_pid` cookie). There was no redirect to a login page and the page references no JS, so there was nothing to fetch on igstaff.com from the root. The gate is unchanged since the 2026-09-28 re-hunt.
- No prior igstaff JS copies or `ff.js` exist on disk (searched both trees).

## Step 6: off-www script hosts (7 fetched of max 10)

| url | status | result |
|---|---|---|
| `https://news.instant-gaming.com/gtm.js` | 404 | IG "Oops" 5,810 B. News loads GTM from googletagmanager.com, so the archived `/gtm.js`, `/en/articles/gtm.js` and `/de/artikel/gtm.js` are crawler mis-resolutions |
| `https://news.instant-gaming.com/assets/js/ga.js` | 404 | legacy asset gone |
| `https://tk.instant-gaming.com/50326/_debug.js` | 404 | see step 4 |
| `https://www.fb-analytics.com/eck/eck.min.js` | 404 | the archived **evercookie** deployment (`eck.min.js`, `eck_cache.php`, `eck_etag.php`) is gone |
| `https://auth.staging.instant-gaming.com/themes/igv2/js/vue.js` | 401 | IG-ACP Basic gate also covers static assets |
| `https://igstaff.com/px.js` | 401 | the gate also covers px.js (the archived pixel path) |
| `https://metabase.igstaff.com/app/dist/app-main.eacbc60610a7a5ea.js` | 400 | nginx "No required SSL certificate was sent", mTLS gate unchanged |

Skipped by design, with zero traffic:

- **DNS-dead** (resolved locally first): `s1.gaming-cdn.com` (NXDOMAIN), `servers.instant-gaming.com` (NODATA, so the Flutter `main.dart.js`/`flutter.js` lead is not reachable), `n8n.igstaff.com`, `airflow.igstaff.com`, `rancher2.ig.team`, `metabase.ig.team`, `airflow.ig.team` (NXDOMAIN).
- **Gate-uniform**: the other 8 `igstaff.com/themes/shared/*` files and auth.staging `jquery-3.6.3.min.js` / `vue.min.js`. Root, `px.js` and staging `vue.js` all returned 401, so a 401 is the only possible answer.
- **Redundant**: auth `jquery-3.6.3.min.js` / `vue.min.js` were already fetched in step 3. `www.fb-analytics.com/eck/swfobject-2.2.min.js` is a stock library belonging to the removed evercookie bundle. The `news/*nr-rum-*.min.js` family is New Relic chunk names resolved by a crawler (the agent comes from js-agent.newrelic.com; the www stage refuted the same pattern).
- `script-refs.tsv` lists **no** gaming-cdn.com or fb-analytics.com scripts. Its only off-www in-estate ref is the tk tag.

## Leads for routing (unverified; operator fires; controlled accounts only)

1. The news comment grammar is now in our corpus (reactions, votes, report, edit/DELETE, moderation modal) along with `innerHTML` sinks for nickname, body and reply preview, plus the auto-linker `href`. Route to the stored-XSS and comment IDOR cards. The sibling knew this surface, so check `runsheet-news-rehunt-2026-06-19.md` before staging.
2. `ArticleCommentModerateModal` ships in the public bundle. Check server-side role enforcement on the moderate and delete endpoints with controlled A/B accounts only.
3. The fb-analytics `?xl=` beacon (host mirrored from the IG subdomain, `xd=1` webdriver flag) is reached via `process=prelogin`. It is privacy/fingerprinting context, not a vulnerability.
4. The auth host serves the storefront template and a trimmed main bundle. `/themes/assets/store/` is a new static path, seen only in the Link header.
