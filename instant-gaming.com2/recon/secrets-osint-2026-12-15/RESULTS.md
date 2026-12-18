# Secrets / API-spec OSINT sweep — RESULTS (2026-12-15)

Operator "Pivot assets" → chose "Secrets / API-spec OSINT" (WSTG-INFO-01 gap: Postman/SwaggerHub/
GitHub/code-search/dorks flagged never-run on com2). PASSIVE, third-party only — no IG-owned host
contacted; found material reported, never used; secrets would be redacted first4…last4 (none found).

## VERDICT: COMPREHENSIVE CLEAN NEGATIVE
No leaked API specs, API collections, net-new internal endpoints/hostnames, or secrets for Instant
Gaming on any reachable third-party platform. Reconfirms prior "GitHub clean / Railway-breach clean"
OSINT, now extended with authenticated GitHub + browser-rendered Postman/grep.app/publicwww.

## Sources covered
| Source | By | Result |
|---|---|---|
| GitHub code search (authenticated `gh`, 19 dorks incl. IG-unique anchors) | me | CLEAN — `gh/VERDICT.md`. 0 real hits; only namesake noise (`ig.team`=Vue var, `fb-analytics.com`=scraped junk, "Aliasing DMCC"=public brand dataset). |
| Sourcegraph (global) — domains, hosts, Discord client_id 1420050089946382541, fb-analytics | subagent | CLEAN — 0 matches on IG-unique anchors; `instant-gaming.com` hits = benign brand lists (homograph/2FA/blocklist registries). `osint/01-sourcegraph.md` |
| Google/Bing dorks (swagger/openapi/api-docs/graphql, index-of, ext:env/yml, paste/bucket pivots) | subagent | CLEAN — `osint/02-websearch-dorks.md` |
| SwaggerHub / APIs.guru / Stoplight / Redocly | subagent | CLEAN — no IG spec. Only a 3rd-party **Apify "Instant Gaming Scraper" OpenAPI** (unofficial, OUT OF SCOPE). `osint/03-other-sources.md` |
| Postman public API Network (`q=instant-gaming` + `=instant-gaming.com`, JS-rendered) | me (browser) | CLEAN — 300-500+ results all tokenized namesakes (InstantDB api.instantdb.com, JENNi, x402Instant, @instantlabsinc/@instanture teams). **0 reference instant-gaming.com.** No IG workspace/collection/env. |
| grep.app (regex GitHub code search) | me (browser) | CLEAN — 62 hits, all 3rd-party refs (uBlock/Adblock4limbo blocklists, AceitaTempo affiliate-URL builder, enzomtpYT giveaway bots, lissy93/bug-bounties program list, proton-pass domain list). No IG code/secret. |
| publicwww (page-source embed search) | me (browser) | CLEAN (nil-impact) — 504 sites embed `instant-gaming.com` = expected affiliate/reference embeds, no IG secret. |

## UNTESTED (not negatives — subagent host was blocked; low-EV for secrets)
- web.archive.org CDX (WebFetch host-blocked; URL-history already covered by prior deep-recon rounds, not a secrets source)
- psbdmp.ws (DNS ENOTFOUND — service likely gone/renamed)
- Intelligence X public, SpyCloud/DeHashed (need accounts; breach creds never used per Floor regardless)
- grep.app/publicwww deep pages beyond guest limit (result class already unambiguous = 3rd-party refs)

## Net
IG's entire third-party OSINT footprint = public affiliate links, blocklist entries, a bug-bounty
program listing, and namesake noise. **No code, no specs, no collections, no secrets.** Reconfirms a
mature target with tight secret hygiene. Corroborated: Clutch Windows-app publisher "Aliasing DMCC"
(UAE) is a real registered entity (public brand dataset); Clutch Discord client_id 1420050089946382541
has zero public footprint. Lane EXHAUSTED; no finding. Floor kept throughout (nothing authenticated/used).
