# A3 passive pass — iOS / WHOIS-history / GitHub (2026-12-14)

Zero IG-host traffic. Third-party only: Apple iTunes/App Store, whois, viewdns.info, 1.1.1.1 resolver, GitHub.
Dedup baseline: recon/osint-estate-2026-12-14/ (brand-sweep.tsv, raw/github/*) + recon/deep-recon-2026-12-12/.

## Evidence index
### ios/
- search-us.json, search-fr.json .......... iTunes search "instant gaming" (48 results each)
- lookup-igapp.json ....................... com.instantgaming.igapp full record
- lookup-ignews.json ...................... com.instantgaming.ios.IGNews full record
- lookup-developer-us.json ................ developer id 1199040134 catalogue (= exactly 2 apps)
- lookup-android-bundle.json .............. com.instantgaming.android on iOS = resultCount 0 (no iOS build of that bundle)
- appstore-igapp.html / appstore-ignews.html  App Store HTML pages (support/privacy mining)

### whois/
- current-instant-gaming.com.txt / current-press-start.com.txt  current whois (GDPR-redacted, DBP/GoDaddy, CF bob+gail)
- viewdns-reverse-ig.html + viewdns-reverse-ig-domains.tsv  reverse-whois on registrant-name "instant gaming" (15 hdr / 14 distinct)
- viewdns-history-ig.html ................. whois-HISTORY endpoint = HTTP 404 (free tier gated) -> BLOCKED
- ownership-gate-dns.txt .................. 1.1.1.1 NS+A for the 4 net-new + 2 known anchors

### github/
- servers-ig.json, xbox-gift.json, fiable.json, presstart.json, ig-mobi.json  code search (all aggregator noise)
- nr-6048502.json, ig-apikey.json, gcdn-secret.json, fba-token.json  secret-pattern searches (all 0 hits)
- repos-instant-gaming.json ............... 30 repos, all third-party/hobbyist (no IG-owned org)
- unofficial-api-tree.txt / unofficial-api-dump.txt  diogolourencodev/instantgaming-api = public-site scraper (no net-new surface)

## Net-new vs baseline
### iOS (net-new identifiers; never cataloged before — Android-only prior)
| bundleId | name | ver | trackId | note |
|---|---|---|---|---|
| com.instantgaming.igapp | Instant Gaming | 11.0.9 | 1199040135 | IG's own; iOS binary = BLOCKED (FairPlay) |
| com.instantgaming.ios.IGNews | Instant Gaming News | 1.0.12 | 6471596011 | WHITE-LABEL on Loyal Foundry / NewsFusion (loyal.app, support@newsfusion.com) -> backend 3rd-party, out of named scope |

dev id 1199040134 "Instant Gaming Ltd"; both apps updated 2026-12-03 (same day as bulk domain renew).

### WHOIS reverse (registrant-name "instant gaming") — 4 NET-NEW domains
| domain | created | registrar | 1.1.1.1 NS / A | disposition |
|---|---|---|---|---|
| instant-gaming.mobi | 2017-12-08 | DANESCO TRADING LTD | no NS/A | dormant (not delegated) |
| instantgamingfiable.com | 2022-07-12 | Namecheap | no NS/A | dormant (in a 2023 expired-domains list -> likely lapsed) |
| presstart.co | 2011-02-13 | GoDaddy | domaincontrol.com / 3.33.130.190,15.197.148.33 | GoDaddy parked/forwarding (probable IG defensive hold) |
| xbox-gift.com | 2013-07-20 | GoDaddy | domaincontrol.com / 3.33.130.190,15.197.148.33 | GoDaddy parked/forwarding (probable IG defensive hold) |

Corroborated-known (already in brand-sweep.tsv): gaming-cdn.com, gamingcdn.com, ig.team, instant-gaming.biz/.info/.org/.uk/.us, press-start.com/.co.
All 14 share registrant-name "instant gaming" = common-ownership linkage (stronger than permutation existence).
NONE is a live active app surface. All OUT OF CURRENT SCOPE -> scope-expansion / ownership-gate leads, NOT testable.

## Blocked
- iOS binary static/dynamic analysis: ipatool absent; App Store IPA is FairPlay-encrypted (needs Apple-ID auth + physical iOS device to decrypt); floor = no untrusted IPA mirror downloads.
- viewdns whois-HISTORY (pre-GDPR registrant EMAIL): free endpoint 404 / gated; no whoxy key -> reverse-whois by EMAIL not possible (only registrant-NAME worked).

## GitHub: NOTHING (consistent with 2026-12-14 osint pass) — no IG-owned repo, no leaked secret, no net-new endpoint.
