# Dig via B's authenticated www session — 2026-12-16 ("try to dig into this")

Goal: use B (`ladnnin`, controlled partner) logged into www as an observation point — find an api. token
the site holds, or watch the site call api., to get into `/api/users` + the vendor upstream.

## What was checked (read-only, B's own session)
1. **Client storage** (localStorage/sessionStorage) on homepage, /settings/, /partnership/ → only analytics
   (New Relic, Wizaly `wz*`, Algolia, uet/fb/tiktok, grecaptcha). **No JWT, no api. token, no bearer.**
2. **Live network** on /partnership/ (89 reqs) + /settings/ + /my-orders/ → **zero calls to
   `api.instant-gaming.com`.** The site never talks to the api. subdomain from a logged-in customer/affiliate.
3. **Partnership JS bundle** `min/ig-igv2-js-en-partnership.js?v=3516b901` (197 KB) → **no `/api/`, `/ajax/`,
   partner/payout/earnings/stats path strings, no api. host refs.** Partner data is server-rendered, not an XHR API.

## Net-new observables
- **www has its OWN `/api/` namespace** (distinct from the api. subdomain): `/api/banner/partner/loader.js`,
  `/api/banner/partner/style.css` (affiliate banner-widget assets). Not a data API; low value.
- B's uid `29394237`, `customerStatus=Newbuyer`, affiliate/QR partnership only — **B is an AFFILIATE, not a
  key-supplier.** The api. `/api/vendor` upstream is for SUPPLIER/B2B integrators — a different partner class
  B isn't in. That's why B's session carries no api. credential.

## Verdict
The "use the www session to reach api." dig is **exhausted and consistent with every prior angle**: api.
auth is independent of the website; B (affiliate) holds no api. token; the site doesn't bridge to api.;
partner routes aren't in client code. Combined with: unauth enum (ping+users only), 401-bypass (refuted),
www-cookie-as-credential (refuted) → **there is no unauthenticated or www-session path to api. data.**

The gate is real. api. data requires a genuine **supplier/B2B api. credential or token-mint** (B is the wrong
partner type), which this session cannot obtain. Lane parked; not a failure of coverage — a hard auth boundary.
