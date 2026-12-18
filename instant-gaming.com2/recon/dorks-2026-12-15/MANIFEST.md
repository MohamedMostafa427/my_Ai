# dorks-2026-12-15 — passive search-engine / API-catalog / paste pass (WSTG-INFO-01 gap)

Mode: passive only. 36 queries (34 WebSearch + 4 third-party WebFetch: apify, apis.guru, postman search, any.run). No IG-owned host (instant-gaming.com / igstaff.com / ig.team / gaming-cdn.com / fb-analytics.com) was requested; IG-host results were recorded from the snippet only.
Raw: `results.json` (query → URLs + snippets + net-new).

## Caveat on the engine
The WebSearch backend **ignores site:/ext:/intitle:/inurl:/OR operators**, so the dork families ran as keyword searches. Negatives here are WEAK: "this backend surfaced nothing", not "nothing is indexed in Google/Bing". The proper fix is for the operator to run the same dorks by hand in Google/Bing; that stays passive.
**Two families were declined by the search tool and were NOT run:** `ext:env|log|sql|bak|conf|yml` (Q03) and `inurl:backoffice|admin|phpinfo|debug|obsidian|ufo` (Q07). These are open gaps for a manual run.

## Net-new vs known (Wayback 971k, CT, GitHub code x2, 113 subdomains)
1. **`ig.team:7000`**: an ANY.RUN public sandbox task (2023-04-01) submitted `https://ig.team:7000`. This is a historical non-443 service on the ig.team apex (notes.md has 443 conn-refused). ig.team is on the scope.md hold list, so it needs scope confirmation and should not be touched.
2. Affiliate-network footprint: a Cuelinks campaign ("paused by the advertiser", media = text link + banner), a shopper.com listing, and Awin merchant profiles 131686 and 124146 (owner not confirmed from the snippet). These are SaaS hints only.
3. Nexus Mods partner integration (per-game purchase insert + release banners), from a news.instant-gaming.com article snippet. This is a likely consumer of the partner/banner tooling behind `/docs/banners`.
None of these is a new testable in-scope asset on IG hosts.

## /docs/api, /docs/guidelines, /docs/banners
Not indexed in this backend. The only `/docs/` page surfaced is `/{en,es}/docs/bugbounty/` ("Public APIs" in scope, no endpoints listed). There is no third-party mirror or quote of the partner-API docs.

## Clean negatives (per family; weak because the engine ignores operators)
- document ext (pdf/xls/doc): only HTML returned
- intitle:"index of": none
- swagger/openapi/api-docs/graphql on any IG apex: none (only an unofficial Apify scraper spec)
- "api key"/"partner api"/"affiliate api": no IG docs or keys
- igstaff.com / ig.team / gaming-cdn.com apex dorks: zero on-domain hits
- Postman: no public collection/workspace for instant-gaming or igstaff; `X-IG-NONCE` / `X-IG-Download-Token` appear nowhere (only Instagram's X-IG-*). postman.com/search is JS-only, so that check is inconclusive.
- SwaggerHub / RapidAPI / APIs.guru (providers.json, authoritative): none
- pastebin / gist / jsfiddle / codepen: none for IG paths, igstaff, partners-files
- `com.instant-gaming.*` bucket names: no public mention
- Leaks: none found

## Side observation
Indexed IG product/UGC pages (`?igr=tests` product pages, `/en/?igr=...`) carry other researchers' XSS strings (`javascript:prompt(1)`). These are stored as text, which fits the "XSS defended" memory. This is not a lead.
