# Live JS harvest — www.instant-gaming.com — 2026-12-12

Stage: deep-recon 2026-12-12 / live / www. Operator-requested deep recon + JS collection ("ok lets deep recon on ig then collecting js"); engagement `live.json confirmed:true`. **Logged-out, GET-only, single host.** Every request went through Burp (`127.0.0.1:8080`, health check `http://burp/` = 200 before any target traffic), no Cookie/auth header, no cookie jar, fixed Firefox UA, one request at a time with >=3.0 s pacing enforced inside `wwwfetch.py` (min observed gap 3.12 s). No redirects followed. Nothing here is a finding — raw collection + desk deltas (leads) only.

## Counts

| item | value |
|---|---|
| requests to www (cap 110) | **103** (200: 69 · 404: 32 · 302: 2) — all GET, all carry a cf-ray |
| window (UTC) | 2026-12-12T16:11:34.374Z → 2026-12-12T16:21:53.668Z |
| CF block / challenge / 429 | **none** (STOP rule never fired; no `cf-mitigated` header seen) |
| pages saved | 17 html (16 live + 1 on-disk copy of the giveaway page; 2 of the live ones are empty 302 bodies) |
| JS saved (with content) | **45** = 44 live + 1 on-disk copy (`ig-igv2-js-en-giveaway.js`) — see `js/INVENTORY.tsv` |
| vs baseline (`baseline/prior-js.tsv`, sha256 by logical name) | new 16 · changed 12 · same 17 |
| ABSENT bundle names (/min/ body <=1 B) | 11 (8 candidate probes + 3 page-referenced empty bundles) |
| JS 404 | 4 |
| source maps probed / kept | 28 / **0** (all 404) |

## Layout

- `pages/*.html` + `*.html.hdr` — raw bodies + full response headers (proxy CONNECT block included). `pages/pagemap.tsv` = file → URL.
- `pages/script-refs.tsv` — `page, host, url, ref_type` (script-src | inline | inline-dynamic) for every saved page, in-estate hosts only. `pages/script-refs-thirdparty.tsv` — out-of-scope third-party script refs (do NOT fetch).
- `js/*.js` + `.hdr` — JS with content. `js/_absent/*.body` — the <=1-byte /min/ answers (kept as raw evidence, not JS). `js/_non200/` — 404 bodies.
- `js/INVENTORY.tsv` — `logical_name, url, bytes, sha256, vs_prior, prior_path` (+ `saved_path, note`).
- `js/DELTA/` — desk deltas vs baseline: `delta-summary.json`, `<logical>.strings.diff.txt` (string-literal set diff for each changed file), `endpoints-jsluice.tsv`, `hosts-estate.tsv`, `gtm-observables.txt`.
- `maps/` — no map kept; `maps/_non200/` holds the 28 x 404 bodies + headers.
- `requests.tsv` — `utc_ts, method, url, status, bytes, cf-ray, saved_path` (one row per request). `requests.meta.tsv` — content-type/location/etag/cache columns.

## Pages (step 2) — all linked from `/en/`

| page | status | bytes | /min/ bundles referenced |
|---|---|---|---|
| `/en/` | 200 | 457301 | main,home |
| `/en/giveaway/christmas` | (on disk) | 318502 | main,giveaway |
| `/en/22761-buy-cronos-lazarus-pc-steam/` | 200 | 426039 | main,product |
| `/en/pc/` | 200 | 414318 | main,subHome |
| `/en/search/` | 200 | 396413 | main,search |
| `/en/bestsellers/` | 200 | 337491 | main,topsales |
| `/en/upcoming/` | 200 | 595073 | main,upcoming_games |
| `/en/daily-deals/` | 200 | 349531 | main,dailyDeals |
| `/en/blog/` | 200 | 382112 | main,blog |
| `/en/redeem/` | 200 | 317288 | main,redeem |
| `/en/partnership/` | 302 | 0 | — |
| `/en/support/` | 200 | 318747 | main,contact |
| `/en/discord/` | 200 | 313867 | main,discordConnect |
| `/en/lost-password/` | 200 | 308195 | main,lostpassword |
| `/en/create-an-account/` | 302 | 0 | — |
| `/en/latest-game-reviews/` | 200 | 550834 | main,reviewPage |
| `/en/l/thegameawards` | 200 | 454819 | main,landing_pages |

- `/en/partnership/` → 302 `/en/?showLoginBox=true&afterLogin=1&redirect=b%3A<base64(/en/partnership/)>` (the `redirect=b:` shape is already in notes). `/en/create-an-account/` → 302 `/en/?showLoginBox=true` (no standalone logged-out register page). Redirects were not followed.
- Giveaway: the only giveaway link on `/en/` is `/en/giveaway/christmas` = the page already on disk (`live1.html`, fetched 13:33:24Z) — copied, not refetched. No separate giveaway listing is linked.
- `/en/l/thegameawards` was taken as the 15th page (landing page type → `landing_pages` bundle, previously archive-only).

## Script refs (step 3)

- www: 2 `/themes/igv2/js/` libs (jquery-3.6.3.min.js, vue.min.js) + main `ig-igv2-js-en.js` + 15 section bundles + the dynamic GTM loader `/obh8/?id=` (inline `j.src='/obh8/?id='+i+dl` with container id `''` on every page — the loader no longer uses `/obh8/gtm.js`).
- Off-www in-estate: **only** `https://tk.instant-gaming.com/50326/tag_50326_1.js` (Wizaly tag, all 15 content pages) — for the tk stage.
- Third-party (out of scope, listed separately): New Relic agent chunk `https://js-agent.newrelic.com/nr-rum-1.324.1.min.js` (public path; `init.proxy.assets` unset). NREUM.info appID 6048502, browser ingest key `548e8d9732` (public by design).
- **Not fetched by choice:** `/cdn-cgi/challenge-platform/scripts/jsd/main.js?ray=…` and `/cdn-cgi/scripts/5c5dd728/cloudflare-static/email-decode.min.js` — Cloudflare-injected platform scripts (not IG code; the baseline excludes `/cdn-cgi/` by design). They are recorded in `script-refs.tsv`.
- **No new estate hostnames** in any page or fresh JS vs `baseline/prior-hosts.txt` (`js/DELTA/hosts-estate.tsv`).

## JS (steps 4–5) — new / changed vs baseline

| logical | bytes | vs_prior | note |
|---|---|---|---|
| `www-api-banner-partner-loader.js` | 8648 | changed | prior 8678B -> now 8648B |
| `account` | 107641 | changed | prior 109487B -> now 107641B |
| `blogArticle` | 13552 | changed | prior 13587B -> now 13552B |
| `discordBot` | 94031 | changed | prior 94197B -> now 94031B |
| `giftCard` | 461 | new | content identical to prior category,search |
| `history` | 3612 | changed | prior 3398B -> now 3612B |
| `historyDetails` | 23543 | changed | prior 22675B -> now 23543B |
| `lostpassword` | 2060 | changed | prior 1895B -> now 2060B |
| `recap` | 16406 | new |  |
| `supportThread` | 52002 | changed | prior 12978B -> now 52002B |
| `topsales` | 1583 | changed | prior 1558B -> now 1583B |
| `upcoming_games` | 6737 | changed | prior 6605B -> now 6737B |
| `userFriends` | 11572 | new |  |
| `user_profile` | 9986 | changed | prior 9626B -> now 9986B |
| `main` | 365063 | changed | prior 364152B -> now 365063B |
| `www:/obh8/_/service_worker/66u0/sw.js` | 20897 | new |  |
| `www:/obh8/gtm.js` | 630514 | new |  |
| `www:/obh8/` | 630514 | new |  |
| `www:/themes/igv2/js/jquery-3.6.3.min.js` | 89947 | new |  |
| `www:/themes/igv2/js/jquery.easing.1.4.2.min.js` | 2301 | new |  |
| `www:/themes/igv2/js/maximize-select2-height.min.js` | 750 | new |  |
| `www:/themes/igv2/js/moment.min.js` | 58134 | new |  |
| `www:/themes/igv2/js/rollbar.js` | 7437 | new |  |
| `www:/themes/igv2/js/select2.min.js` | 73170 | new |  |
| `www:/themes/igv2/js/vue.js` | 434871 | new |  |
| `www:/themes/igv2/js/vue.min.js` | 107679 | new |  |
| `www:/themes/igv2/modules/tutorials/js/tabs.js` | 633 | new |  |
| `www:/tools/twitch-js-2.0.0.b42.js` | 106244 | new |  |

Same as baseline (sha256 match): `cartPage`, `category`, `contact`, `discordConnect`, `feedback`, `giveaway`, `home`, `partnership`, `payment`, `product`, `redeem`, `register`, `reviewPage`, `search`, `subHome`, `wishlist`, `www-marked.min.js`.

## ABSENT names (step 4) — `/min/ig-igv2-js-en-<name>.js?v=9ce43c62` answered 200 with **0 bytes**

- Candidate probes: contest, faq, privacy, prod, promo_page, terms, tutorials, userLibrary.
- Page-referenced but empty: blog (`/en/blog/`), dailyDeals (`/en/daily-deals/`), landing_pages (`/en/l/thegameawards`).
- Oracle note: this run every non-content answer was **0 B** (not the 1 B described in the 2026-12-10 README), with an identical shape for unknown and page-referenced names (`max-age=300`, `last-modified`=now, no etag) vs real bundles (`etag W/"pub…;gz"`, `max-age=2592000`). So a 0-B answer cannot separate "unknown name" from "registered but empty".
- JS 404 (IG 'Oops' page, 5718 B): `/themes/igv1/js/select2.min.js`, `/themes/igv2/modules/tutorials/js/microsoft-store.js`, `/themes/igv2/modules/tutorials/js/tutorial-tabs.js`, `/affgames/igr1019268/nr-rum-1.272.0.min.js` (refutes the archived `/affgames/igr*/nr-rum-*` family: crawler mis-resolution of New Relic's relative chunk name).

## Source maps (step 6)

- Probed `path + .map` once for each new/changed file (27) + the JS-declared `//# sourceMappingURL=twitch.js.map` → `/tools/twitch.js.map` (1) = 28 → **all 404, none kept**.
- Skipped: the 17 unchanged files (prior pass proved 404) and the `/obh8/` loader path (ends in `/`; its body is byte-identical to `/obh8/gtm.js`, which was probed).
- `account`/`payment` contain `sourceMappingURL=data:application/json;base64,` only inside style-loader code that builds CSS maps at runtime — not inline JS maps. `moment.min.js` declares `moment.min.js.map` (= path+.map, 404).
- 404 shapes: app paths → IG-origin PHP 404 (6832 B, `cache-control: private`); missing static .js → 5718 B (`public, max-age=300`); `/obh8/*` → Google-branded 404 ("Error 404 (Not Found)!!1"). No CF edge suffix block (the 919-B CF "Request blocked" shape never appeared).

## Odd / notable (raw observables → leads, NOT findings)

1. **Net-new `process` verb `getUserGames`** (user_profile + userFriends): `POST <profile pathname> {process:'getUserGames', page:n+1, usid}` → `{success, html, hasMore}` appended to `#ig-profile-section-games`. Profile game-library pager — check profile-privacy enforcement with controlled A/B only.
2. **`toggle_feedback_ban` now JS-evidenced** (was only in the sibling's low-confidence `inv-mixed` list): admin-style UI in the public user_profile/userFriends bundles — `POST <profile href> {process:'toggle_feedback_ban', usid}`; strings "Ban this user" / "This action can be reverted from the BO". Verify server-side role enforcement (controlled accounts only).
3. **supportThread 13 KB → 52 KB**: new markdown editor with image upload — `POST Routing.generate('backoffice_markdown_media_upload.json')` FormData `{file, handler}`; images at `${CDN}/images/<path>` and `${CDN}/images/<dir>/generated/<size>/<file>`. On www, `Routing` (Symfony FOSJsRouting) is undefined → "Media upload is unavailable on this page." → a back-office route name ships in a customer bundle; the upload endpoint itself lives on the BO side.
4. **discordBot connect flow changed**: `${URLS.WEB}/user/connect/discord?context=discord_bot&redirect_to=${URLS.WEB}/${lang}/discord/bot/callback/&flash=0[&fresh=1]` (param renamed `redirect`→`redirect_to`); guild flow is now `context=discord_bot_guild&guild_id=%s`; the client-built `discord.com/oauth2/authorize?...permissions=311654075392...` URL and `/discord/bot/callback/guild` were removed.
5. **recap** (new 16 KB bundle, year-in-review): `window.recapConfig.{chapters,messages,monthsCount,share}`; share = `POST recapConfig.share.endpoint {usid}` (X-Requested-With) → `{success,url}` public link (with a confirm-public warning). Route not visible logged-out (`.recap-banner-top` only renders for signed-in users) → authed crawl needed.
6. **userFriends** (new 11.5 KB): friends verbs (add/confirm/refuse/remove_friend, getFriends, getUserGames, verify_twitch_follow, *_achievement, toggle_feedback_ban); refs `/tools/twitch_oauth_callback.php`, `/user/me`.
7. **GTM**: `/obh8/?id=` and `/obh8/gtm.js` serve the same first-party container **GTM-K27NW62 v101** (630 KB; `/obh8/*` is fronted by Google tag-serving infrastructure: Google-branded 404s, and `sw.js` carries Google `analytics-container-tag-serving` report-to). 13 custom-HTML tags (`__html`), 8 custom-JS vars (`__jsm`), 6 URL vars (`__u`) → DOM-sink desk review candidate. IDs: G-GQL10ZG0DF, AW-863222517, UA-32010245-2. Third-party hosts it loads: see `js/DELTA/gtm-observables.txt`. SW `/obh8/_/service_worker/66u0/sw.js` (`service-worker-allowed: ../../service_worker`).
8. **Smaller deltas**: giftCard = byte-identical to the generic 461-B search/category bundle; account dropped the Algolia Places address-autocomplete config; history/historyDetails add order status `WAITING_RESTOCK`; main + historyDetails add `totalCurrencyMinorUnitsValue`; main adds the recap banner code; `/api/banner/partner/loader.js` changed only in campaign data (`utm_campaign=20153WARHA`, banner `bp/36`).

## Not done / hand-off

- Off-www refs (tk tag) are for another stage. Third-party refs are not to be fetched.
- Authed section bundles are reachable as static /min/ files (already collected); their **routes** (recap page, BO upload) need an authed crawl (controlled accounts, Chrome→Burp routing first).
- 7 requests of the 110 cap unused.
