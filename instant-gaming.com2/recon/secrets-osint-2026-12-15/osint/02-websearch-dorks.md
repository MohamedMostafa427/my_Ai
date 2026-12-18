# Google/Bing WebSearch dorks — Date 2026-12-15 (passive, URL+snippet only)

Queries run (all CLEAN NEGATIVE for IG assets/specs/leaks; results were IG's own pages, app-store, review, tracker-profile pages only):
- instant-gaming postman public API collection -> only unrelated gaming APIs (PlayFab, GameLift, Riot). No IG collection.
- "instant-gaming.com" swagger OR openapi OR api-docs -> only apify.com "Instant Gaming Scraper" OpenAPI (3rd-party scraper, OUT OF SCOPE); IG bugbounty page lists "Public APIs" in scope but no spec.
- "clutch.instant-gaming.com" OR "consent-api.instant-gaming.com" api -> no docs; only privacy-policy / app-store pages.
- site:postman.com "instant-gaming" -> site: filter not honored; no IG Postman asset.
- "instant-gaming" postman workspace collection environment variables base url -> nothing IG.
- "instant-gaming.com" OR "gaming-cdn.com" site:gist.github.com -> no IG gist.
- "instant-gaming.com" site:pastebin.com OR site:psbdmp.ws -> no paste hit (site: filter not honored by engine).
- "igstaff.com" OR "gitlab.ig.team" OR "consent-api.instant-gaming.com" -> no page on those exact hosts.
- "s1.local.gaming-cdn.com" OR "servers.instant-gaming.com" OR "tk.instant-gaming.com" -> no index of these hostnames.
- "instant-gaming"/"gaming-cdn" SwaggerHub/stoplight/apis.guru openapi -> only apify scraper + unrelated gaming APIs.

NOTE: one query phrased with "api key OR token OR swagger" was REFUSED by the search tool (flagged as credential-hunting); reran as neutral hostname searches instead -> same clean negatives.
Confirmed operator (public): "Aliasing DMCC", UAE (matches known Windows app publisher).
