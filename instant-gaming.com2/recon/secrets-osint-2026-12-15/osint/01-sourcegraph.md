# Sourcegraph public code search (sourcegraph.com/.api/search/stream, context:global)
Date: 2026-12-15 | Passive, third-party index only

## q=instant-gaming.com
All hits are BENIGN third-party brand/blocklist references, NO IG-owned code, NO secrets:
- github.com/AChep/keyguard-app  common/.../tfa.json:8541  "domain":"instant-gaming.com"  (2FA site registry)
- github.com/chromium/chromium  spoof_checks/top_domains/domains.list:3979 + domains.skeletons:3995 (homograph spoof list: "instant-garning.corn, instant-gaming.com")
- github.com/stratumauth/app  icons.csv:337  instantgaming,https://www.instant-gaming.com (2FA icon list)
- github.com/reisxd/TizenTubeCobalt  (mirror of chromium spoof list)
- github.com/SixGenInc/Noctilucent  findfronts/frontable100k.txt:4007 (domain-fronting candidate list — brand only)
- github.com/phishdestroy/destroylist  scripts/popular_roots.txt:5912 (phishing blocklist root)
- github.com/limbopro/Adblock4limbo  Adguard/.../spa-0.js:29  CSS selector a[href^="https://www.instant-gaming.com/"][href*="?igr="] (affiliate-link adblock rule)

## q=gaming-cdn.com  (2 repos)
- github.com/RPiList/specials  dev/DDG-Brave-DisconnectMe:5376,16893  "gaming-cdn.com","www.gaming-cdn.com" (tracker/adblock disconnect list)
- github.com/ncherepashka/game-store  data/games.json:233  https://s1.gaming-cdn.com/images/products/8970/271x377/...jpg (sample product-image URL; known public CDN image host)

## q=clutch.instant-gaming.com OR igstaff.com OR gitlab.ig.team   -> matchCount:0
## q=1420050089946382541 (Clutch Discord OAuth client_id)        -> matchCount:0 (retried 45s/2m, still 0)
## q=fb-analytics.com                                            -> matchCount:0

VERDICT: No IG source code, no API specs, no secrets, no internal hostnames on Sourcegraph.
Caveat: forks + archived repos excluded by default; one backend reported transiently unavailable.
