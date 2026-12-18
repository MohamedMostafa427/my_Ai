# Other sources — Date 2026-12-15

## Postman public API Network
- https://www.postman.com/search?q=instant-gaming : page is JS-rendered, WebFetch saw no DOM; internal API /_api/ws/proxy?q= -> HTTP 404 (needs POST).
- WebSearch cross-check: no IG workspace/collection/environment indexed anywhere.
- VERDICT: no public IG Postman asset found. (Partial coverage — JS-rendered UI not scrapeable via WebFetch.)

## SwaggerHub / APIs.guru / Redocly / Stoplight
- No IG/gaming-cdn/igstaff OpenAPI spec. Only third-party: apify.com "Instant Gaming Scraper" OpenAPI (unofficial, not an IG asset).

## Paste / leak indexes
- psbdmp.ws -> DNS does not resolve (ENOTFOUND) from this host; could not query.
- Pastebin/psbdmp via WebSearch -> no IG hits.
- Intelligence X public: not reachable without query UI; not covered.

## grep.app (code search) -> HTTP 429 on every attempt (both HTML and /api/search). NOT COVERED.
## publicwww.com -> Cloudflare browser-check, no results loaded. NOT COVERED.
## web.archive.org CDX -> WebFetch blocked ("unable to fetch from web.archive.org"). NOT COVERED.
## sourcegraph.com -> covered via .api/search/stream (see 01-sourcegraph.md).

## Ghostery whotracksme profile (instant-gaming.com)
- Observed third-party trackers: Algolia, Facebook, Google, Cloudflare, PayPal, Trustpilot. (Vendor footprint, not IG-owned assets; no net-new testable host.)
