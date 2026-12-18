# AUTH-CRAWL — Interactive Browser Crawl & Surface-Harvest (logged-out + authenticated, click-safely, miss-nothing)

`methodology/AUTH-CRAWL.md` · **interactive-browser Fingerprint spine** · operator-authored companion to [RECON.md](RECON.md) (2026-12-08). Not a HackTricks card — the per-topic recon/browser **cards** and the `web2-recon`/`graphql`/`postmessage`/`subdomain` skills are its deep references.

> The browser-driven half of `Orient → Fingerprint`, in **both** auth states. RECON.md (P1–P9) maps the estate from the outside with CLI/archive tooling; this pipeline drives a **real browser** — first **logged-out** (A0), then **logged-in with controlled accounts, once per role** (A1+) — **clicking through the whole UI** to force every route, chunk and request to surface, and harvesting **every** route, request, bundle, source map, API schema, file, client-side-exec sink and client-state primitive — then **reconciling** what it found against recon and against the app's own declared surface, so a gap is *visible* instead of silent. It **inventories** the surface; it does **not exercise** it. The clicks reveal surface; they never change server state. Escalation and any state-changing action stay in the Loop's `STAGE → [operator fires]` path, never here.

---

## 0 · What this is (and where it sits)

RECON.md's P7 harvests URLs/JS from **archives and a non-interactive CLI crawl** (gau/katana) — it cannot click, cannot render, drops login pages (`httpx -fpt`), and never logs in. Two whole surfaces are dark to it: (1) the **click-only / JS-rendered** surface even when logged-out (routes with no `href`, buttons that `fetch`, lazy chunks), and (2) **everything behind the login**, per role. This file is the interactive browser pass that covers both.

- **Input:** the live in-scope host inventory from RECON P4 (`unique-hosts.txt`, `subs_all.txt`), the scope (`scope.md`), and (for A1+) **controlled credentials per role** — self-provisioned via `tools/mailtm.py` ([CONTROLLED-IDENTITY.md](CONTROLLED-IDENTITY.md)); operator-supplied only for SSO / pre-existing accounts.
- **Driver:** the **browser-operator** sub-agent on a real Chrome session (`../architecture/browser.md`), network capture on. The **browser walk + Chrome's network log are the source of truth**; CLI helpers only parse/reconcile what the walk already captured (the one optional active crawler, katana, is an operator-fired, rate-1 backstop — §A4).
- **Output:** a reconciled **surface inventory** (routes · endpoints+params · response-security-headers · bundles+chunks · source maps · client-side-exec sinks · API schemas · WS/SSE channels · files · client-state), tagged per auth state, + the **per-role access map** seed (`COVERAGE-MODEL.md §1c`), handed to METHODOLOGY → TRIGGERS → PLAYBOOK for hypotheses and the 8-gate.
- **Relationship to the Loop:** this is `FINGERPRINT` run in a browser. It produces **observables and leads, never findings** (`SYSTEM-PROMPT §1 rule 6`). A request shape the crawl records (e.g. `DELETE /api/v2/orgs/{id}`) is a lead to *stage* later — the crawl never fires it.

```
scope.md + RECON unique-hosts.txt (+ controlled creds per role for A1+)
  └─A0─ UNAUTHENTICATED (logged-out) browser crawl — public surface + the negative-control baseline → routes-loggedout.txt
  └─A1─ establish sessions (login-with-browser, one per role)                     → sessions[], access-map seed
  └─A2─ INTERACTIVE UI walk — click through every view/state, SAFELY (§A2 rules)  → routes-<role>.txt
  └─A3─ passive request capture from Chrome's HAR (endpoints + params + resp headers)→ endpoints.tsv params.txt resp-headers.tsv
  └─A4─ client-code harvest (entry bundle + all declared lazy chunks + source maps)→ js-endpoints.txt flags.txt secrets.txt(report-only)
  └─A4b─ client-side-exec surface (postMessage · workers · DOM sinks · inline JS)  → client-sinks.txt
  └─A5─ API surface (GraphQL ops/introspection · OpenAPI/Swagger · WS/SSE/gRPC)   → schemas/ api-ops.txt
  └─A6─ files & assets (config/env.js · service-worker · .well-known · export/upload shapes) → files.txt
  └─A7─ client-state & storage (cookies · localStorage · IndexedDB · IDs · flags) → state.json ids.txt(one-each)
  └─A8─ cross-subdomain + cross-scope reconciliation (app/api/admin/account/…)    → per-host coverage, gap list
  └─A9─ brand-estate tie-in (RECON P1 TLD/ccTLD sweep — crawl only after owned+in-scope)
            → COMPLETENESS GATE (normalized, per-namespace) → hand inventory to METHODOLOGY.md / TRIGGERS.md + the per-role map to COVERAGE-MODEL.md
```

A0 runs first (no creds needed) and is also the logged-out column of the access map; A1–A9 then repeat the same harvest under each role. The CLI counterpart to A0 is RECON P7 (archive + katana) — run both and union; the browser catches what the CLI can't.

---

## 1 · The crawl Floor (read before you open the browser)

This pass drives a real browser, inside the app, sometimes with a write-capable (even admin) session — write-capable UI one wrong click away. The Floor (`SYSTEM-PROMPT §1`) binds every step; the rules that bite hardest here:

- **Inventory, never exercise — and "a click" / "a GET" is not automatically safe.** The crawl *reveals and records* surface; it never changes server state. The danger is not only forms: a plain **GET / a link / a single click** can log you out, accept an invite, `?delete=1`, archive a record, consume quota, or send a "your export is ready" email. Every control and link is classified before it is actuated (§A2 click decision procedure). Anything that could change state — whatever its HTTP verb — is **recorded as a lead, never actuated**; staging + operator-fire is a separate step.
- **Controlled accounts only — both sides.** Log in only as accounts the engagement issued to you. Any cross-boundary observation uses two of *your* accounts (attacker tab + victim tab). Never log in as, impersonate, or crawl a real user's surface. Credentials/tokens the crawl surfaces are **reported, never reused to authenticate** anywhere.
- **The active crawler is a rate-1 backstop, not the engine.** The primary harvest is the human-speed browser walk captured in Chrome's network log. The one optional automated crawler (katana, §A4) is **operator-fired**, runs **GET-only with state-changing paths excluded**, at **`-rl 1 -c 1`** to honour the engagement floor (`COVERAGE-MODEL.md §5`, `max_rps_global=1`), pinned **in-scope only** — and even then it can trip a state-changing GET, so exclude aggressively and prefer the walk.
- **Never trigger native dialogs while Claude drives the browser.** `alert()` / `confirm()` / `prompt()` / `beforeunload` **freeze the automation channel** (`../architecture/browser.md`). Prove any client-side signal with a benign DOM marker or `console.log` + `read_console_messages` (an `alert(document.domain)` PoC is fine in the report / the operator's own screenshot). Use `javascript_tool` for **read-only** introspection (dump the router table, storage, chunk manifest, a control's handler) — never to call a state-changing app function or raise a dialog.
- **Scope is law — the app calls out; you don't follow.** An SPA fires at analytics, payment, CDN, support, feature-flag and other **third-party / out-of-scope** origins. Record *that the call happens* (it's a lead — SSRF/webhook/third-party-trust surface), but **never actively probe** an out-of-scope host, and never attach your session header to one. Scope is locked at launch; nothing the crawl discovers widens it.
- **Stop at proof · one record.** This is inventory, not harvesting. The instant real third-party PII appears in a list/table/response, capture **one** redacted record as evidence the surface exists, then **stop that branch** — no paging, no scraping, no export-all. Pagination is walked only on your own / empty / seeded data (§A2).
- **No availability impact.** One paced session per role, bounded crawl depth, human-speed navigation. No tab-storms, no dialog loops, no hammering an endpoint to enumerate.
- **Capture always on.** Every browser request is recorded in Chrome's network log and exported as HAR, so the inventory is evidence. CLI helpers that fetch carry the session and save their raw output under the pass folder.
- **Operator fires the escalation.** The crawl is operator-*launched* and bounded; the moment an observation becomes a test — replay a captured request, change a variable, cross an authz boundary — it leaves this file and enters `STAGE → [operator fires]`.

A clean negative is a result: a view/role/host crawled to an empty surface is recorded as covered in `COVERAGE-MODEL.md`, with *what was walked*, so the next pass doesn't re-burn it.

---

## 2 · Prereqs (one-time, per engagement)

```bash
# Controlled accounts: at least one per role tier the app exposes (A1+). A0 needs none (logged-out).
#   roles.txt — one line per controlled principal: role,label,address   (address = what 'mailtm.py new' printed; NO passwords in files — they stay in MAILTM_STORE)
#   e.g.  admin,A-admin,bb3f9c21ab40@LIVE-MAILTM-DOMAIN   /   member,A-member,bb7d2e5190cc@LIVE-MAILTM-DOMAIN   /   member,B-member,bb1a4f88de02@LIVE-MAILTM-DOMAIN
#   Two same-role accounts (A/B) are REQUIRED for any cross-tenant/IDOR observation later.
#   Self-provision them with tools/mailtm.py (methodology/CONTROLLED-IDENTITY.md): 'new --label A-attacker'
#   then 'new --label B-victim' mint throwaway mailboxes+creds; no human hand-feeds credentials, no real
#   user's address, and the own inbox supplies verify/reset links. Store stays engagement-local + git-ignored.

# Session: browser-operator drives Chrome (Claude in Chrome), direct — no intercepting proxy; its network log (HAR) is the capture.
mkdir -p schemas srcmaps responses                                         # output dirs the steps below write into

# Harvested-JS mining toolchain (reused from RECON P7 over the crawled set)
go install github.com/projectdiscovery/katana/cmd/katana@latest            # OPTIONAL rate-1 backstop (§A4); -H for auth
go install github.com/BishopFox/jsluice/cmd/jsluice@latest                 # Go tool (no PyPI package)
go install github.com/denandz/sourcemapper@latest                          # reconstruct source trees from .map
pipx install xnLinkFinder                                                   # endpoint extraction from JS
```

- **Roles, not just one login.** The authenticated surface is role-shaped: an `admin` sees routes/endpoints/bundles a `member` never loads. Crawl **once per role tier** (A1+), with **A0 logged-out** as both a first-class public-surface crawl and the negative control. Each pass is a column in the per-role access map (`COVERAGE-MODEL.md §1c`).
- **Capture the session, don't bake in secrets.** Keep passwords out of files; `login-with-browser` performs the login interactively and hands SSO/2FA/CAPTCHA step-up to the human (`../architecture/browser.md`). Export the session cookie/Bearer into a header file (`auth-headers.txt`) **for the CLI helpers only**, attach it **only to in-scope hosts**, and redact it from any saved evidence.

---

## A0 · Unauthenticated (logged-out) browser crawl

> **⚠ Floor caveats:** no session attached · same safe-click discipline as A2 · scope-check every host before navigate · one-record on any real PII · benign markers only.

Before logging in, drive the browser with **no session** across the public surface — and keep this as the **logged-out baseline** for the access map. Walk, applying the §A2 click discipline:

- **Public views:** landing/marketing, product, **pricing/plans** (plan-gating leads), docs/help, blog, status page, careers, legal.
- **Auth-flow entry (walk to, do not submit):** `signup`/`register`, `login`, `forgot-password`/reset, SSO/OAuth `authorize` entry (capture `redirect_uri`/`state`/`client_id` shape — open-redirect/OAuth leads), email-verify landing, invite-accept landing.
- **Public app surface:** any app route that renders logged-out, public profiles/listings/share links, public API + its docs, embeddable widgets.
- **Declared files:** `robots.txt`, `sitemap.xml`, `/.well-known/*`, `security.txt`, `manifest.json` — read for routes/hosts.

A0 harvests the pre-auth attack surface (public bundles, pre-auth XHR/GraphQL, signup/reset flows, pre-auth DOM-XSS/postMessage/CORS) **and** gives the access map its logged-out column: every route/endpoint that still renders or returns data with no session is an **auth-gating lead**. Everything A0 captures flows into A3–A7 tagged `loggedout`. Union A0's URLs with RECON P7's archive/CLI harvest — each catches what the other misses.

---

## A1 · Establish sessions — login-with-browser, per role

> **⚠ Floor caveats:** controlled accounts only · hand SSO/2FA/CAPTCHA step-up to the human · never trigger a native dialog while Claude drives the browser · network capture on before the first navigate · scope-check the login host.

Drive `login_with_browser(site, controlled_creds)` (`../architecture/functions.md`) for each role in `roles.txt`, a fresh tab per session (never reuse a prior session's tab/IDs):

1. `tabs_context` → fresh tab; `navigate(login_url)` (confirm in-scope first).
2. `form_input(username, password)` — controlled account only. (This is the one deliberate credential submission; it is *your* account, logging in — not a state-change on the target's data.)
3. SSO / 2FA / CAPTCHA → **surface to the operator**; do not attempt to defeat it.
4. Confirm the logged-in marker (`read_page` / `find`), capture the session into `auth-headers.txt`.
5. Record, per role, the **landing surface**: post-login default route, nav tree, which top-level sections render (the access map's first authenticated row).

Keep each role's session addressable for the whole engagement; re-auth on expiry.

---

## A2 · Interactive UI walk — click through every view/state, SAFELY

> **⚠ Floor caveats:** this is where "click everything" meets the Floor. Clicks REVEAL surface; they never CHANGE state. Classify every control before actuating it (below). One-record on real PII. Benign markers only.

Walk **breadth-first** so nothing whole is missed before anything is deep, and **click to force surface to appear** — many SPA routes/chunks/XHR exist only after a click, not in any `href`.

### The click decision procedure (applies to A0 and A1+)

Before every click or navigation, classify the control — read its label, and when unclear read its handler / the request it would issue via read-only `javascript_tool`/`find`:

- **✅ SAFE — click it (reveal-only):** in-app navigation links & menu items, tabs, accordions / disclosure toggles, "view" / "details" / "expand" / "show more", breadcrumbs, open-a-read-only-modal, sort / filter toggles that only re-issue a **read (GET) query**, pagination / next-page **on your own / empty / seeded data**, an icon/⋯/gear menu *to open it* (then classify its items individually). These change the view/DOM and may fire **read** XHR — exactly the surface you want.
- **⛔ RECORD, NEVER CLICK (state-changing / irreversible / notifying):** submit · save · create · update · edit-confirm · delete · remove · archive · pay · purchase · checkout · place-order · send · message · invite · share · transfer · deactivate · suspend · ban · rotate · revoke · publish / unpublish · approve · reject · confirm · accept · enable / disable · **export · download · generate-report** · **logout / sign-out** · unsubscribe · mark-all-read · resend-email · MFA-enroll · change-password/email — and **any** control whose handler issues a non-GET (POST/PUT/PATCH/DELETE) **or a state-changing GET**. Capture its label + request shape (read the handler/form) as a **lead**; do not actuate it. (`export`/`download`/`generate`/`share` are here because one click often enqueues a job, consumes quota, or sends a notification — record the endpoint shape, don't click.)
- **❓ AMBIGUOUS — inspect first, then decide:** unclear label/icon → read the event handler / the `fetch` it would call **before** clicking. Anything but a safe read → treat as record-never-click. If you cannot determine it statically → **do not click; surface to the operator**.
- **GET-mutation caveat:** "it's just a link / a GET" does **not** make it safe (logout, `?delete=1`, accept-invite, token-invalidating confirm links are GETs). When a link's destination or query implies a state change, record — don't click.
- **Wizards:** step only through steps that are **client-side and persist nothing**; any "Next" that fires a writing or write-validating request = a lead → stop that wizard and record the step shapes.

### What to walk

- **Enumerate routes from the source, not just the menu** — hidden / role-gated / feature-flagged routes live in the bundle, not the nav. Read the route table (read-only), with a reliable fallback since prod globals are often absent:

```bash
# Read-only route recovery (capture console with read_console_messages). Globals are BEST-EFFORT (often absent in prod):
#   Next/Nuxt (reliable):  window.__NEXT_DATA__ / window.__NUXT__   (build manifest lists every page)
#   Vue:  window.$router?.options?.routes      (only if the app attaches $router)
# RELIABLE fallback (framework-agnostic): grep the fully-loaded chunks + reconstructed source maps (A4) for route tables —
#   path:/element:/component:/loadChildren/createBrowserRouter([ ... — and cross-check against the menu-walked set.
```

- **Visit every route in every role** (and logged-out in A0). For each: let it fully render, scroll/lazy-load, open each tab/accordion/modal, expand each row's detail, and step each wizard per the rule above.
- **Capture every state of a view**, not just the happy one: empty, populated, error, permission-denied, loading, paginated page 2+ — **but** page only your own / seeded / empty data; the instant a list holds real third-party PII, stop at one redacted record and record the pagination *shape* as a lead.
- **Record, don't fire, the dangerous controls** per the procedure above.

Output: `routes-<role>.txt` (and `routes-loggedout.txt`) — every reachable route, with the role(s) that reach it and the states observed.

---

## A3 · Passive request capture — every call the app makes, + response security metadata

> **⚠ Floor caveats:** capture only; do not replay or mutate here · Chrome's HAR is the source (not an active crawler) · out-of-scope callouts are recorded as leads, never probed.

The browser walk (A0/A2) records every request in Chrome's network log. Export it as HAR (DevTools → Network → *Export HAR*, or `read_network_requests`; or the katana_auth.jsonl backstop) and build the structured inventory from it — **not** from an active auto-crawl. Normalize paths with the repo's own helper so the inventory is a route map, not a sample:

```bash
# captured_reqs.tsv = "METHOD<TAB>URL" per request, from the HAR export (one line per request)
# Canonicalize each to "METHOD route_template" (host-stripped, ids→{id}/{uuid}/{token}) via tools/normalize.py:
while read -r m u; do printf '{"method":"%s","url":"%s"}' "$m" "$u" | python3 -I tools/normalize.py | jq -r '.method+" "+.route_template'; done < captured_reqs.tsv | sort -u > endpoints.tsv
# Parameter inventory (query + body + path), names only — feeds param-based hypotheses
grep -oE '[?&][A-Za-z0-9_.\[\]-]+=' captured_reqs.tsv | tr -d '?&=' | sort -u > params.txt
# Response-security metadata per endpoint — FREE from the same HAR, pure inventory (no extra traffic):
#   status · content-type · CSP (+ report-uri/report-to) · ACAO/ACAC + the reflected Origin · X-Frame-Options/frame-ancestors
#   · HSTS · Cache-Control · Set-Cookie attributes (HttpOnly/Secure/SameSite/scope). Read them from the HAR or parse the saved responses/.
#   → resp-headers.tsv   (each row: route_template <TAB> status <TAB> ctype <TAB> csp? acao? acac? xfo? hsts? cache? cookie-flags)
```

- **Keep one real id per template** for later single-object authz tests (never a list).
- **Tag each endpoint** with the role(s) that triggered it **and** whether it also answered **logged-out** (A0) — that three-way (admin-only / member-also / public) is the access-map body, and the per-endpoint `status` (200 vs 401/403 per role) sharpens it.
- **The response-header set is first-order surface:** CSP (+ report endpoints) → CSP-bypass/exfil leads; `ACAO` reflecting `Origin` + `ACAC:true` → CORS finding; missing `X-Frame-Options`/`frame-ancestors` → clickjacking; `Cache-Control` → web-cache-deception; `Set-Cookie` flags → cookie-security. All inventoried here, free, from the HAR.
- **Flag the out-of-scope callouts** (analytics/payment/support/flags SaaS) as third-party-trust / SSRF-adjacent leads — do not touch those hosts.
- **Tag auth & account-lifecycle endpoints** (login/reset/verify/email-change/MFA-enroll/OAuth authorize+callback/token-refresh) — prime ATO surface for the `ato`/`oauth`/`mfa-bypass` skills.

---

## A4 · Client-code harvest — the bundle, every DECLARED lazy chunk, source maps

> **⚠ Floor caveats:** mine the copies the captured walk (Chrome HAR) already pulled · the one active crawler is the rate-1 operator-fired backstop below · secrets found are report-only, never reused (§1).

The biggest miss in a browser crawl is **lazy chunks**: a webpack/Vite app ships a tiny entry bundle and defers most code to per-route/per-role chunks loaded only when you navigate there as that role. Force them, then confirm against the **full declared** chunk map (not just what loaded):

```bash
# Enumerate the FULL declared chunk set (read-only) — the loaded-chunk array misses flag-gated chunks that never loaded:
#   webpack: asset-manifest.json  OR the runtime chunk-map function __webpack_require__.u(id)   ·   Vite: manifest.json
#   Diff declared-vs-loaded across all role walks; pull each NEVER-LOADED chunk in the logged-in Chrome session (or curl with the session header) and mine it too.
# Extract endpoints from every harvested .js — PER FILE so each gets its own -R base URL (RECON P7's proven jsluice idiom):
for u in $(sort -u js-urls.txt); do
  curl -s -H @auth-headers.txt "$u" | jsluice urls -j -R "$u" | jq -r '.url'
done | sort -u | anew js-endpoints.txt
# Source maps — an app shipping .map hands you its original source (endpoints, flags, comments, sometimes secrets):
sourcemapper -url "https://HOST/assets/app.ABCD1234.js.map" -output srcmaps/HOST-app   # save the output under the pass folder
#   (CDN/edge may block a raw .map suffix — a %2e-style decode-mismatch can bypass an edge suffix block; see the arsenal/TRIGGERS edge-block entry.)
```

**OPTIONAL breadth backstop (operator-fired, rate-1, GET-only, state-paths excluded, in-scope only).** The browser walk + Chrome's network log is the source; if you additionally sweep already-discovered in-scope hosts with katana, hard-constrain it — "forms OFF" (`-aff` off) does **not** cover state-changing GETs:

```bash
# auth-hosts.txt must already be the SCOPE-CLIPPED list (built in A8) and the session header attaches ONLY to in-scope hosts.
katana -list auth-hosts.txt -H auth-headers.txt -jc -d 3 -c 1 -rl 1 \
  -cs '(in-scope-host-regex)' \
  -cos '(?i)(logout|signout|delete|remove|disable|deactivate|revoke|rotate|archive|cancel|confirm|accept|approve|reject|subscribe|unsubscribe|export|download|generate|invite|transfer|reset|pay|checkout|order)' \
  -j -o katana_auth.jsonl -silent
```

- **Mine the reconstructed/served JS** for: API endpoints + path templates, GraphQL operation strings, WebSocket URLs/event names, **feature-flag keys**, role/plan gate names, tenant/account id formats, and hardcoded material (report-only). Union into `js-endpoints.txt` + `flags.txt`; secrets → `secrets.txt` (reported, never used).

---

## A4b · Client-side-exec surface — postMessage, workers, DOM sinks, inline JS

> **⚠ Floor caveats:** read-only static harvest of code already pulled · no dialogs · benign markers if you later prove a sink (that proof is a staged test, not this inventory).

Row 12 of the completeness gate (the client-side execution surface — the exact classes the user named and `../architecture/browser.md` foregrounds) needs its own harvest; it is **not** covered by A4's `.js`-endpoint mining. Over the fully-loaded chunks + reconstructed source maps **and each rendered HTML document per role**, grep read-only for:

```bash
# Over srcmaps/**, the pulled .js, AND each rendered-HTML capture (inline <script> + hydration blobs live only in the HTML):
grep -rnoE "addEventListener\(['\"]message['\"]|onmessage[[:space:]]*=|new (Shared)?Worker\(|importScripts\(" srcmaps/ *.js rendered/ 2>/dev/null | sort -u >> client-sinks.txt
grep -rnoE "innerHTML|outerHTML|insertAdjacentHTML|document\.write|eval\(|new Function\(|dangerouslySetInnerHTML|v-html|\[innerHTML\]" srcmaps/ *.js rendered/ 2>/dev/null | sort -u >> client-sinks.txt
# Inline scripts + hydration state carry endpoints/tokens/tenant-ids/flags the .js-only pipeline misses:
#   __INITIAL_STATE__ / __APOLLO_STATE__ / __NEXT_DATA__ (its data, not just routes) / window.__CONFIG__ — grep each rendered doc.
# Worker/SharedWorker scripts are NOT lazy chunks and won't appear in the webpack map — fetch each recorded worker URL (Chrome or curl) and mine it (A4).
```

- **postMessage handlers** → `postmessage` skill (origin-check + sink leads). **Workers** → pull + mine their scripts. **DOM sinks** → DOM-XSS leads (`xss` card). Feeds gate rows #5 and #12.

---

## A5 · API surface — GraphQL, OpenAPI/Swagger, WS/SSE/gRPC-web

> **⚠ Floor caveats:** introspection is a read · do not run a mutation to "test" it · schema dumps are inventory, not a data pull.

- **GraphQL.** Capture every operation the UI sends (A3). Then, **read-only**, attempt introspection on the in-scope endpoint; if enabled it hands you the full type graph — including ops the UI never calls:

```bash
curl -s https://HOST/graphql -H @auth-headers.txt -H 'content-type: application/json' \
  --data '{"query":"query{__schema{queryType{name} mutationType{name} types{name kind fields{name}}}}"}' > schemas/graphql.json
```
  Introspection disabled → recover operations from the bundle (A4) and persisted-query ids in captured traffic. Mutations in the schema are **leads**, never fired here (`graphql` skill).
- **OpenAPI / Swagger / API console.** `/swagger.json`, `/openapi.json`, `/api-docs`, `/v2/api-docs`, `/.well-known/openapi`, Redoc/Swagger-UI, in-app API explorers → `schemas/openapi.json`. The richest single declared-surface artifact when present.
- **WebSockets / SSE / gRPC-web.** From captured traffic (A3): each WS/SSE URL and the **message/event/channel names** the UI subscribes to or emits (`websocket`/`postmessage` skills). gRPC-web: the `-connect`/`-web` endpoints and method names.

---

## A6 · Files & assets — config, service worker, well-knowns, export/upload shapes

> **⚠ Floor caveats:** fetch in-scope served files from Chrome or curl and save them · one record then stop if a file leaks third-party PII · no bucket/listing dumps · record export/upload SHAPE, don't actuate (export is a don't-click control, §A2).

- **Client config / bootstrap** — `config.json`, `env.js`, `settings.js`, `/api/config`, `window.__CONFIG__`: API base URLs, tenant ids, flags, third-party keys (report-only), and **backend hostnames that expand the surface** (reconcile, don't assume in-scope).
- **Service worker** — the registered `sw.js` lists precached routes/assets (a free route manifest) and reveals caching behaviour (`abusing-service-workers` leads).
- **`.well-known/`** — `security.txt`, `openid-configuration`, `assetlinks.json`, `apple-app-site-association` (deep-link/mobile leads), `change-password`.
- **Manifests & export/upload** — PWA `manifest.json`, authenticated sitemaps; the **export/report/download** endpoint *shape* (CSV/PDF/XLSX — prime SSRF/IDOR/injection surface) and the **upload** endpoint *shape* (multipart target, accepted content-types, pre-signed-URL flow). Record the request shape from JS/OpenAPI (A4/A5) — a non-destructive crawl won't trigger an upload, and an export click is a notifying/async action (don't click).
- **Uploaded-file URLs** — the *pattern* of user-content URLs (bucket, signed-URL, path shape) — one example, never an enumeration.

---

## A7 · Client-state & storage — cookies, localStorage, IndexedDB, IDs, flags

> **⚠ Floor caveats:** read-only dumps · tokens report-only, never reused · capture ONE id per type, never enumerate.

```bash
# Read-only storage dump via javascript_tool (capture with read_console_messages):
#   console.log(JSON.stringify({ls:{...localStorage}, ss:{...sessionStorage}}))
#   cookies: read via the HAR's Set-Cookie headers + document.cookie (HttpOnly won't show in JS — expected; flags captured in A3)
#   IndexedDB: indexedDB.databases().then(d=>console.log(JSON.stringify(d)))   // names only
```

- **Tokens** (JWT/opaque/session) — record the **shape** (claims, alg, issuer, expiry) for `jwt`/`oauth`; the value is reported, never replayed to authenticate.
- **Feature flags & gates** — the client flag object often enables **paid/admin** behaviour the server may not re-check (free-tier-client-side-gate leads; see the arsenal).
- **Object / tenant / account ids** — capture **one** of each shape for single-object IDOR/BOLA staging. One. Never a dump.

---

## A8 · Cross-subdomain + cross-scope reconciliation (all the scope, all the subdomains)

> **⚠ Floor caveats:** follow in-scope same-session navigation only · a callout to a new host is a re-scope lead (rule-of-three, confirm in-scope), never an auto-probe · session header only on in-scope hosts.

The app spans hosts: `app.` navigates/`fetch`es across `api.`, `admin.`, `account.`, `console.`, `id.`/`auth.`, `files.`/`cdn.`, `ws.` — some share the session, some are separate-origin logins.

```bash
# hosts the walk actually touched (from captured reqs) ∪ recon's live set, clipped to scope → the crawl target list
cut -f2 captured_reqs.tsv | unfurl -u domains 2>/dev/null | sort -u > hosts_touched.txt
cat hosts_touched.txt unique-hosts.txt | sort -u | grep -Ef in_scope_patterns.txt > auth-hosts.txt
# GAP 1 — in-scope LIVE hosts recon found that the crawl never exercised:
comm -23 <(sort -u unique-hosts.txt) <(sort -u hosts_touched.txt) > hosts_uncrawled.txt
# GAP 2 — in-scope RESOLVING subs (subs_all.txt) dead to ANON recon (so never a live unique-host) but maybe alive under a session:
comm -23 <(grep -Ef in_scope_patterns.txt subs_all.txt | sort -u) <(sort -u unique-hosts.txt) > hosts_auth_retry.txt
```

- **Crawl each in-scope host** (A0–A7) — `admin.`/`console.` are highest-value and most-missed; a separate-origin login is its own A1.
- **GAP 2 is the auth-gated-host catch:** a host that 401s/times-out to anonymous httpx (so it's in `subs_all.txt`, never a live `unique-host`) is exactly the shape of an internal/admin app behind login — retry liveness **under a session**.
- **Resolve every gap line:** crawled, or recorded `no-auth-surface` / `out-of-scope-on-closer-read` / `requires-a-destructive-action-to-reach` (→ operator). A non-empty unresolved gap means the host is **not** "assessed." This is how "all the subdomains" becomes checkable, not assumed.

---

## A9 · Brand-estate tie-in — different TLDs (.uk, .us, …)

The "same brand on another TLD" surface is **estate discovery** — it lives in RECON **P1** (`### TLD / ccTLD brand-estate sweep`), not here. The crawl's only job is the **gate**: a TLD-variant host enters a crawl **only after** it passes P1's **rule-of-three ownership** (RDAP/registrant org ∧ cert subject/SAN ∧ ASN/content agree it's the client) **and** is confirmed **in scope**. Same name ≠ same owner — `acme.us` is frequently an unrelated company; crawling it would be unauthorized access to a stranger's app. Confirmed-owned **and** in-scope → it's just another host in A8. Owned-but-out-of-scope → estate map, not crawled. Not-owned → dropped. See [RECON.md](RECON.md) P1.

---

## Completeness gate — "detect and collect everything, don't miss anything"

A host/role is **done** only when every surface class below is collected or explicitly N/A, **and** the normalized per-namespace reconciliation shows no unresolved gap.

**Surface-class checklist (per in-scope host, per role + logged-out):**

| # | Class | Collected artifact | Miss looks like |
|---|---|---|---|
| 1 | Routes / views / states | `routes-<role>.txt`, `routes-loggedout.txt` (menu + chunk-recovered + logged-out delta) | relying on the visible menu; skipping empty/error/own-page-2 states |
| 2 | XHR / fetch / REST / RPC | `endpoints.tsv` (normalized, role-tagged) | sampling one id instead of templating; missing logged-out answers |
| 3 | Response security headers | `resp-headers.tsv` (CSP/CORS/XFO/HSTS/Cache/Set-Cookie + status) | leaving free HAR-captured response metadata uncollected |
| 4 | GraphQL ops / schema | `schemas/graphql.json` or bundle-recovered ops | UI-sent ops only; schema has uncalled mutations |
| 5 | WebSocket / SSE / gRPC-web | channel + event/method names | ignoring the realtime layer |
| 6 | JS bundles **+ all DECLARED chunks** | `js-endpoints.txt` + declared-vs-loaded chunk diff | entry bundle only; flag-gated never-loaded chunks unmined |
| 7 | Source maps | `srcmaps/` reconstructed trees | `.map` present but never pulled (edge-block not bypassed) |
| 8 | Client-side-exec sinks + inline JS | `client-sinks.txt` | postMessage/worker/DOM-sink/hydration-state surface unmapped |
| 9 | Static files / config / SW / well-knowns | `files.txt` | `config.json`/`env.js`/`sw.js` skipped |
| 10 | API docs / OpenAPI / console | `schemas/openapi.json` | spec at `/openapi.json` never fetched |
| 11 | Feature flags / plan+role gates | `flags.txt` | client-gated paid/admin behaviour unrecorded |
| 12 | Client state / storage / tokens | `state.json` | tokens/cookie-flags/IndexedDB unread |
| 13 | Object / tenant / account ids | `ids.txt` (one each) | none captured → no authz staging possible |
| 14 | Export + upload endpoint shapes | in `files.txt` / `endpoints.tsv` | output URL noted but the triggering endpoint shape dropped |

**Per-namespace reconciliation (normalized — the real "nothing silently missing" check).** Verbatim `comm` on raw lines is unsound (a route is `/users/:id` in the router, `/users/{id}` in OpenAPI, `GET /users/{id}` in capture, `https://h/users/1837?x=1` in recon — never equal). Canonicalize **all** sides through `tools/normalize.py` (`route_template`, host-stripped, ids→`{id}`) and reconcile **within** a namespace, never across:

```bash
canon_paths(){ while read -r u; do printf '{"url":"%s"}' "$u" | python3 -I tools/normalize.py | jq -r '.route_template'; done | sort -u; }
# (a) UI routes: declared (router-table + sw-precache) vs crawled
canon_paths < declared_ui_routes.txt > ui_declared.txt;  sort -u routes-*.txt | canon_paths > ui_crawled.txt
comm -23 ui_declared.txt ui_crawled.txt > gap_ui.txt
# (b) REST: declared (OpenAPI paths) vs captured (endpoints.tsv is already "METHOD route_template")
canon_paths < openapi_paths.txt > rest_declared.txt;  cut -d' ' -f2- endpoints.tsv | sort -u > rest_captured.txt
comm -23 rest_declared.txt rest_captured.txt > gap_rest.txt
# (c) GraphQL: introspection-declared ops MINUS UI-observed ops = the uncalled ops (the richest declared-but-unreached surface)
jq -r '.data.__schema.types[]?.fields[]?.name' schemas/graphql.json 2>/dev/null | sort -u > gql_declared.txt
comm -23 gql_declared.txt <(sort -u gql_observed_ops.txt) > gap_gql.txt
# (d) recon-only: unauth URLs (RECON urls.txt) with no authenticated counterpart → auth-gating or dead
comm -23 <(canon_paths < urls.txt) <(cat ui_crawled.txt rest_captured.txt | sed -E 's/^[A-Z]+ //' | sort -u) > gap_recon_only.txt
```

- **Every line in `gap_ui.txt` / `gap_rest.txt` / `gap_gql.txt` is resolved** — reached and crawled, or recorded blocked-by-control / out-of-scope / requires-a-destructive-action (→ operator). An unresolved gap means the host is **not** "assessed."
- **Confidence (`COVERAGE-MODEL.md §3`):** one crawl pass = **`scanned (low-confidence)`**; a high-value host is **`assessed`** only after ≥2 independent fresh-context passes (different roles / a re-walk after a bundle change) agree the inventory is complete and gaps are resolved. Inventory completeness is a **fact**; "looks fully crawled" is a **hypothesis** (`COVERAGE-MODEL.md §2`).
- **`log()` what was bounded** — a crawl-depth cap, a skipped wizard, a role not issued: record it, so "covered" never silently means "sampled."

---

## Handoff & write-back

- **Inventory → hypotheses:** `endpoints.tsv` + `params.txt` + `resp-headers.tsv` + `routes-*.txt` + `js-endpoints.txt` + `client-sinks.txt` + `schemas/` + `flags.txt` + `files.txt` → [METHODOLOGY.md](METHODOLOGY.md) → [TRIGGERS.md](TRIGGERS.md) (a GraphQL endpoint, a JWT shape, a reflected-Origin CORS header, a feature-flag gate, an export endpoint, a postMessage handler) → [PLAYBOOK.md](PLAYBOOK.md) Test Plans → `STAGE → [operator fires]` → the 8-gate ([VALIDATORS.md](VALIDATORS.md)).
- **Per-role access map → `COVERAGE-MODEL.md §1c`:** the `allowed | denied | not-tried` matrix (per role incl. logged-out, sharpened by per-endpoint status) is the baseline the access-control validator judges IDOR/BOLA against. Broken access control is the **#1 priority class** (`SYSTEM-PROMPT §8`).
- **Surface inventory → `COVERAGE-MODEL.md §1b`:** each host×route-template×feature carries its crawl confidence and resolved-gap state.
- **Change-watch (`COVERAGE-MODEL.md §6`):** snapshot bundle hashes + the route/endpoint list per host; a changed bundle or new route resets that surface's confidence and re-ranks it up. Operator-fires unchanged.
- **Write-back disposition:** per host/role → `crawled-complete / crawled-partial(gaps listed) / blocked-by-control / no-auth-surface` into engagement memory beside the coverage map (`FINDING-LIFECYCLE.md`).

---

## Related

- **Architecture:** [browser.md](../architecture/browser.md) (login-with-browser, the browser-operator, native-dialog/destructive-click safety) · [functions.md](../architecture/functions.md) (`login_with_browser`, `auth_crawl`) · [subagents.md](../architecture/subagents.md) (browser-operator contract) · [orchestrator.md](../architecture/orchestrator.md) (sequencing the browser FINGERPRINT, logged-out then per role).
- **Methodology spine:** [RECON.md](RECON.md) (unauth P1–P9; P1 TLD/ccTLD sweep; P7 the CLI/archive crawl this complements) · [COVERAGE-MODEL.md](COVERAGE-MODEL.md) (per-role access map, coverage confidence, change-watch) · [CONTROLLED-IDENTITY.md](CONTROLLED-IDENTITY.md) (self-provisioned A/B controlled accounts — the sessions A1 logs in as) · [METHODOLOGY.md](METHODOLOGY.md) · [TRIGGERS.md](TRIGGERS.md) · [VALIDATORS.md](VALIDATORS.md).
- **Skills (auto-load globally):** `web2-recon` (pipeline + Swagger/OpenAPI discovery) · `graphql` (introspection → operation abuse) · `postmessage` / `websocket` / `browser-extension` (client-side surfaces) · `cors` / `csp-bypass` / `clickjacking` (response-header leads) · `subdomain` (host set + takeover) · `jwt` / `oauth` / `ato` / `mfa-bypass` (token + account-lifecycle) · `sec-88` (per-feature authenticated-app abuse playbooks).
- **Cards (deep reference):** `cards/recon/pentesting-methodology.md` (re-run authenticated crawling after foothold) · `cards/vuln/abusing-service-workers.md` · `cards/vuln/client-side-path-traversal.md` · `cards/vuln/postmessage-vulnerabilities.md` · the GraphQL/IDOR/OAuth/JWT/CORS vuln cards the inventory routes to.
