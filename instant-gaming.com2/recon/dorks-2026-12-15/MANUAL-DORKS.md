# Manual dork set: operator runs these in Google + Bing (passive; open no IG-host result, record URL + snippet only)

The automated pass (results.json) could not close WSTG-INFO-01, for two reasons. The backend ignored `site:`/`ext:`/`inurl:`/`intitle:`/`OR`, so every query ran as a plain keyword search. And two families were declined outright. Paste hits into `manual-hits.txt` here (query → URL → snippet), then hand back for routing.

## Declined families (must run)
site:instant-gaming.com ext:env | ext:log | ext:sql | ext:bak | ext:conf | ext:yml
site:igstaff.com ext:env | ext:log | ext:sql | ext:bak | ext:conf | ext:yml
site:ig.team ext:env | ext:log | ext:sql | ext:bak | ext:conf | ext:yml
site:instant-gaming.com inurl:backoffice | inurl:admin | inurl:phpinfo | inurl:debug | inurl:obsidian | inurl:ufo
site:igstaff.com inurl:backoffice | inurl:admin | inurl:phpinfo | inurl:debug
site:gaming-cdn.com ext:env | ext:log | ext:sql | ext:bak | ext:json

## Re-run with real operators (automated run was keyword-only = weak negatives)
site:instant-gaming.com -site:www.instant-gaming.com -site:news.instant-gaming.com
site:instant-gaming.com intitle:"index of"
site:instant-gaming.com inurl:docs
site:instant-gaming.com inurl:swagger | inurl:openapi | inurl:api-docs | inurl:graphql
site:instant-gaming.com ext:pdf | ext:xls | ext:xlsx | ext:doc | ext:docx
site:igstaff.com | site:ig.team | site:gaming-cdn.com | site:fb-analytics.com

## Postman (needs a browser: the search page is JS-only)
https://www.postman.com/search?q=instant-gaming
https://www.postman.com/search?q=igstaff

Floor: never use any credential or key found. Stop at the existence proof and redact to first4…last4.
