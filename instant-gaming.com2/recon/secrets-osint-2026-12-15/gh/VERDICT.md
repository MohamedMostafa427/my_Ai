# GitHub authenticated code-search — VERDICT 2026-12-15

Account: authenticated `gh` (scopes repo/read:org/gist/workflow). Legacy code search
(no regex, default-branch only) — triage layer per P9 §7. 19 queries, raw in `q*.json`.

## CLEAN NEGATIVE — no IG code/secret footprint on GitHub.
- Domain/host/key dorks (instant-gaming.com +api_key/+client_secret/+password, clutch.*,
  gaming-cdn.com+secret, igstaff.com, consent-api.*, s1.local.gaming-cdn.com, fb-analytics.com,
  Discord client_id 1420050089946382541, "instant-gaming" AKIA) → **0 real hits.**
- IG-UNIQUE anchors (would be undeniable IG leakage): "auth.instant-gaming.com",
  "X-IG-Download-Token", "igSanitizeHtml", "registerFromGoogle"+instant-gaming,
  "instant-gaming" firebaseio, "downloadPartnerInvoice" → **0 hits each.**
- Namesake noise only: `"ig.team"` → Vue template var `{{ ig.team }}` in aifoundry/bold/jgbrwn
  `shelley` repos; `"fb-analytics.com"` → scraped-site junk `RandomWebsites/site577a.js`;
  `"Aliasing DMCC"` → public brand dataset `*/logo-trust/domain_names.json` (merely corroborates
  the Clutch Windows-app publisher is a real registered DMCC company — benign, not a leak).

Reconfirms prior rounds' "GitHub clean negative", now closed with the AUTHENTICATED search + IG-unique
anchors (not just domain keywords). GitHub lane EXHAUSTED. Third-party sweep (Postman/SwaggerHub/
code-search/dorks/pastes) = separate subagent, running. Floor kept: nothing authenticated/used.
