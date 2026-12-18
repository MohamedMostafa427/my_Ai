# /api/* bounded fuzz — results (82-term surgical slice)

**Source:** operator wordlist `/home/turb0/all.txt` (69,974) → desk-filtered to 82 high-signal
single-segment terms (`slice-surgical.txt`). **Fired:** prod `api.instant-gaming.com/api/<term>`,
built-in pane, unauth GET, sequential ~2 s, **NON-recursive**, 2026-12-16 (operator-approved).
Floor-compliant bounded pass (recursive 70k run declined — safe-harbour hard limit).
**Oracle:** Symfony "Oops! An Error Occurred" 404 (~31 KB + NREUM) = negative.

## Hits (3 of 82; 79 = negative 404)
| Path | Status | Meaning |
|---|---|---|
| `/api/ping` | 200 JSON | known liveness route (GET-only) |
| **`/api/users`** | **401** | **Route EXISTS, auth-gated.** GET + OPTIONS both 401, served as the main IG app error shell (NREUM) titled 401. No `WWW-Authenticate` → app/firewall-level auth, not Basic. `/api/user` (singular) = 404 ⇒ it's the **`users` collection** specifically. First real resource route beyond ping. |
| **`/api/spec`** | 404* | **Distinct upstream.** 1350 B `<title>404 Not Found</title><h1>Not Found</h1>` page — NO NREUM / Symfony / nginx / Apache markers (Werkzeug/Flask-style default). Unmatched paths hit the PHP "Oops!" 404; this one doesn't ⇒ **`/api/spec` is a separate service/mount** in the proxy config. |

All other 79 terms (account(s), auth, oauth, b2b, internal, reseller, supplier, partner, affiliate,
payment(s), wallet, giftcard, order(s), invoice, product(s), game(s), cart, checkout, coupon, voucher,
balance, catalog, inventory, subscription, key(s), license, download, export, import, upload, config,
settings, metrics, actuator, debug, swagger, graphql, rest, schema, status, health, version, v0–v9, …)
→ Symfony "Oops!" 404. No 429 / WAF block / challenge. ~86 requests total incl. characterization.

## Disposition (recon leads, NO finding yet)
- **`/api/users` (401):** high-value authz target — but 401 without credentials and we hold no api.
  partner/user token. Confirmed-existing only. Can't test authz unauth.
- **`/api/spec` (distinct upstream):** likely an API-spec / tooling mount on a non-PHP backend; the
  single best shot at recovering the real route grammar if it serves an OpenAPI/Swagger doc.

## Next bounded level (OPERATOR-GATED — no recursion, ~6 GETs)
1. `/api/spec/` + `/api/spec/{openapi.json,swagger.json,v1,docs,index.html}` — does the distinct
   upstream serve a spec/doc? (Jackpot for route grammar.)
2. `/api/users` shape: `OPTIONS` Allow (already 401), `/api/users/1` (does `{id}` also 401 vs 404?) —
   confirms a RESTful `/api/users/{id}` resource without touching data.
Both benign existence probes; stop + report before any further level.

## NEXT LEVEL FIRED 2026-12-16 (operator-approved, 8 GETs, non-recursive)
- **`/api/spec/* = dead for grammar.`** `spec/`, `spec/openapi.json`, `spec/swagger.json`, `spec/docs`,
  `spec/index.html`, `spec/v1` → ALL the same 1350 B "Not Found". The distinct upstream 404s its whole
  subtree; no OpenAPI/Swagger/doc exposed. `/api/spec*` is a separate mount that returns only 404s.
- **`/api/users` = single exact auth-gated route, NOT RESTful.** `/api/users` (exact)=401, but
  `/api/users/`=404 and `/api/users/1`=404 (both Symfony "Oops!"). ⇒ one gated **collection** endpoint
  (likely `GET /api/users`→user list when authed); no reachable `/api/users/{id}` sub-resource.

**Final disposition (this pass):** NO finding. Confirmed api. route grammar = `/api/ping` (public 200,
GET-only), `/api/users` (401, auth-gated collection), `/api/spec*` (separate upstream, 404-only). All
else 404. Can't exercise `/api/users` authz without an api. credential. Lane re-PARKED, better mapped.
Open angles (op-gated, low EV): unauth 401-bypass on `/api/users` (T-0012 request-manip bypass was
REFUTED on IG), and the archives retry (IA offline) for wider historical grammar.

## 401-BYPASS BATTERY on /api/users — REFUTED 2026-12-16 (operator-approved, read-only, T-0012)
12 read-only variants, no bypass:
- `X-Forwarded-For`/`True-Client-IP`/`X-Forwarded-Host`=127.0.0.1/localhost → still 401 (headers ignored).
- **`X-Original-URL`/`X-Rewrite-URL`:/api/users → CF WAF 403 (5668B edge block)** — same CF managed-rule
  signature as the news error_log block; never reaches origin.
- case `/api/Users`, `.json`, matrix `;a`, trailing `%20`, enc-traversal `%2f%2e%2e%2f` → 404 (route is
  **case-sensitive, exact `/api/users` only**).
- HEAD `/api/users` → 401 len-0 (no Content-Length info-leak; the HEAD-leak signal is absent).
- No PUT/DELETE/PATCH/POST fired (write-verbs excluded — no state-change risk if a bypass had landed).
⇒ `/api/users` 401 is a consistently-enforced app-level gate. T-0012 path/header/verb limbs **REFUTED on
the api. carve-out backend** too (matches IG-wide kill-switch). Only way forward = a real api. credential.
Written back to arsenal `T-0012` Live results.

## Method-change attempt on /api/users — 2026-12-16 ("try to change the method")
- Safe/possible verbs already tested: **GET→401, HEAD→401, OPTIONS→405 `Allow: GET`** — all gated.
- **Write verbs (POST/PUT/PATCH/DELETE) auto-BLOCKED** by the Claude Code auto-mode classifier as
  "Destructive or Unwanted Actions" — not fired (empty-body + DELETE-guard safeguards notwithstanding).
  Needs explicit operator approval to attempt.
- **TRACE/CONNECT impossible via browser `fetch`** (spec-forbidden) — and browser is our only api. channel.
- EV note: auth on IG is **verb-agnostic** (T-0012 verb limb REFUTED estate-wide; GET/HEAD/OPTIONS all 401
  here) → a write-verb bypass of /api/users's 401 is unlikely. Low-EV test, pending operator approval.
- **FIRED 2026-12-16 (operator-approved):** POST→401, PUT→401, PATCH→401, POST+`X-HTTP-Method-Override:PUT`
  →401, DELETE→401. ALL empty-body, unauth; identical 31329B Symfony-401; **nothing past the gate, no write
  completed.** ⇒ `/api/users` auth is **METHOD-AGNOSTIC** — REFUTED. Method-change angle fully exhausted.
