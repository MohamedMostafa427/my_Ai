# Browser auth-crawl: interactive surface harvest (logged-out + per role)

## When to use
- After CLI recon (live-host inventory exists), before hypothesizing on any app with a JS-rendered UI or a login: the browser FINGERPRINT (A0 logged-out, A1–A9 per role, completeness gate, handoff).
- CLI/archive crawling (`04`) can't click, render or log in (`httpx -fpt login` even drops login pages), so two surfaces stay dark: (1) the **click-only / JS-rendered** surface, even logged-out (routes with no `href`, buttons that `fetch`, lazy chunks); (2) **everything behind login, per role**. Run both, union.
- Browser = what exists only in a real DOM/JS runtime or behind login: DOM-XSS, postMessage, CSP behaviour, clickjacking, SW registration, WASM/DOM pivots, SPA mining (routes, lazy modules, WS events, GraphQL/gRPC paths, flags), authed flows (settings, cart/checkout, support, admin), visual proof. Pure request/response work (access control, server-side injection, header attacks) is staged later as in-page `fetch` or curl (faster, cleaner evidence).
- Re-run per role, after a bundle/route change (`08` §5/§7), and on every newly confirmed in-scope host.
- It **inventories, never exercises**: clicks reveal surface, never change server state. Output = leads, never findings; a recorded request shape (e.g. `DELETE /api/v2/orgs/{id}`) is staged later, never fired here.
- Driver: browser-operator on real Chrome, direct (`auth_crawl(session, scope)`), capture on. **The walk plus its capture is the source of truth**; CLI helpers only parse it.

Tags: **[active]** = traffic to TARGET (browser steps, CLI fetches: operator-launched, in-scope, ≤1 req/s); **[passive]** = offline parsing/reconciliation.

## 0 · Prereqs [setup, no target traffic]
- **Inputs:** `scope.md` + `execution/profiles/live.json`; `live-hosts.txt` (all live URLs) + `unique-hosts.txt` (body-hash-deduped) from `03` §1; `subs_all.txt` (`02`); `inscope_urls.txt` (`04` §8); `in_scope_patterns.txt` = one ERE per **bare host** (e.g. `(^|\.)example\.com$`) with OOS hosts excluded (else `| grep -vEf oos_patterns.txt`).
- **Roles** (`roles.txt`: `role,label,address`; **no passwords in files**: they stay in `MAILTM_STORE`, engagement-local, git-ignored): ≥1 controlled account per role tier + **two same-role accounts (A/B)** for cross-tenant/IDOR work, self-provisioned via `~/bb-system/tools/mailtm.py new --label A-attacker`/`B-victim` (`methodology/CONTROLLED-IDENTITY.md`; verify/reset/OTP links from your own inbox). Operator creds only for SSO/pre-existing accounts; never a real user's address.
- Run skill `bb-authed-preflight` before A1 (scope, identity, capture, session binding, dead ground).
- Capture = Chrome's network log → HAR with content in `evidence/`, recording before the first navigate (Floor §1.7: no intercepting proxy).
- `auth-headers.txt` = `Header: value` lines (`Cookie: …`/`Authorization: Bearer …`) for **CLI helpers only** (curl `-H @file`, katana `-H file`), in-scope hosts only, redacted in evidence. IP/device-bound session → no CLI replay; fetch in-page from its browser.
- Tools: `jq`, `jsluice` (Go only, no PyPI package), `sourcemapper`, `xnLinkFinder`, optional `katana` (installs: Cut list).
```bash
mkdir -p schemas srcmaps responses rendered js; export LC_ALL=C   # one collation for sort + comm
N=~/bb-system/tools/normalize.py   # stdin: ONE JSON {method,url} per call → {method,host,route_template}; ids→{id}/{uuid}/{hex}/{token}/{email}
toh(){ sed -E 's|^[A-Za-z]+://||; s|[/?#].*||; s|:[0-9]+$||' | tr 'A-Z' 'a-z' | sort -u; }   # URL|host → bare host
inscope_u(){ awk -F/ 'NR==FNR{p[++n]=$0;next}{h=tolower($3);sub(/:[0-9]+$/,"",h);for(i=1;i<=n;i++)if(h~p[i]){print;next}}' in_scope_patterns.txt -; }   # keep URLs on in-scope hosts
```

## A0 · Logged-out crawl (public surface + negative-control baseline) [active]
No session; A2 click discipline; scope-check every host before navigating; bot challenges: Floor.
- Public views: landing, product, **pricing/plans** (plan-gating leads), docs/help, blog, status, careers, legal.
- Auth-flow entries (**walk to, never submit**): signup, login, forgot/reset, SSO/OAuth `authorize` entry (capture the `redirect_uri`/`state`/`client_id` shape → open-redirect/OAuth leads), email-verify landing, invite-accept landing.
- Public app surface: any app route that renders logged-out, public profiles/listings/share links, public API and its docs, embeddable widgets.
- Declared files: `robots.txt`, `sitemap.xml`, `/.well-known/*`, `security.txt`, `manifest.json`, read for routes and hosts.
- Pre-auth surface (public bundles, pre-auth XHR/GraphQL, signup/reset flows, DOM-XSS/postMessage/CORS) flows into A3–A7 tagged `loggedout`. Data returned with no session = **auth-gating lead**: the access map's logged-out column.

## A1 · Establish sessions: login-with-browser, one per role [active]
`login_with_browser(site, controlled_creds)` for each role in `roles.txt`:
1. `tabs_context` → fresh tab per session (never reuse a prior tab or its IDs); confirm the login host is in scope; navigate.
2. `form_input` the controlled credentials: the one deliberate submission, your own account logging in.
3. SSO / 2FA / CAPTCHA step-up → **surface it to the operator**; never defeat it.
4. Confirm the logged-in marker (`read_page`/`find`), capture the session into `auth-headers.txt`, keep capture recording.
5. Record the role's **landing surface**: default route, nav tree, which top-level sections render (first authenticated row of the access map).
- Keep each role's session addressable (hunters and validator reuse it); re-auth on expiry. A separate-origin login (A8) is its own A1.

## A2 · Interactive UI walk: click everything SAFE, breadth-first [active]
Breadth-first, so nothing whole is missed before anything is deep; click to force routes, chunks and XHRs that exist only after interaction.

**Click decision procedure** (before every click or navigation: read the label; if unclear, the handler or request it issues, via read-only `javascript_tool`/`find`):
| Class | Examples | Action |
|---|---|---|
| ✅ SAFE (reveal-only) | in-app nav/menu links, tabs, accordions, disclosure toggles, view/details/expand/show-more, breadcrumbs, read-only modals, sort/filter that only re-issues a **GET read**, pagination **on own/empty/seeded data**, opening a ⋯/gear menu (then classify each item) | click |
| ⛔ RECORD, NEVER CLICK | submit, save, create, update, edit-confirm, delete, remove, archive, pay, purchase, checkout, place-order, send, message, invite, share, transfer, deactivate, suspend, ban, rotate, revoke, publish/unpublish, approve, reject, confirm, accept, enable/disable, **export, download, generate-report**, **logout/sign-out**, unsubscribe, mark-all-read, resend-email, MFA-enroll, change-password/email; **any** handler issuing POST/PUT/PATCH/DELETE **or a state-changing GET** | capture label + request shape (handler/form) as a lead |
| ❓ AMBIGUOUS | unclear icon or label | inspect the handler/`fetch` first; anything but a safe read → record-never-click; undeterminable statically → don't click, ask the operator |
- **A GET or a link is not automatically safe.** Logout, `?delete=1`, accept-invite and token-invalidating confirm links are GETs; a click can also archive a record, burn quota or send a "your export is ready" email. A destination or query implying a state change → record it.
- **Wizards & workflows:** step only through client-side steps that persist nothing; a "Next" firing a writing or write-validating request = a lead → stop. Per core flow (signup, login, reset, checkout, invite, admin action) record [passive: capture + handlers] the ordered request shapes + server-issued values each step consumes (ids, nonces, step/CSRF tokens; tokens redacted) → `workflows.md` (business-logic/race seed).
- **Enumerate routes from the source, not the menu** (hidden, role- and flag-gated routes live in the bundle). Read-only, output via `read_console_messages`; prod globals are best-effort:
  - Next: `window.__NEXT_DATA__` (pages router only; app router streams `self.__next_f`) → `buildId` → `/_next/static/<buildId>/_buildManifest.js` lists every page. Nuxt: `window.__NUXT__`. Vue: `window.$router?.options?.routes` (only if attached).
  - Reliable, framework-agnostic: grep loaded chunks and reconstructed maps (A4) for `path:` `element:` `component:` `loadChildren` `createBrowserRouter([`; cross-check against the menu-walked set.
- **Visit every route in every role** (and logged-out): full render, scroll/lazy-load, open each tab/accordion/modal, expand row details, step wizards per the rule above.
- **Capture every state** of a view: empty, populated, error, permission-denied, loading, page 2+. Page **only** own, seeded or empty data. Real third-party PII in a list: one record (Floor), then record the pagination *shape* as a lead.
- Output: `routes-<role>.txt`, `routes-loggedout.txt` (TSV: route · reaching role(s) · states observed); menu-walked + chunk-recovered.

## A3 · Request capture + response security metadata [passive: parses capture]
Inventory from capture (DevTools → Network → Export HAR with response content, `read_network_requests`, or the katana jsonl); no active auto-crawl, no replay or mutation here.
```bash
jq -r '.log.entries[]|[.request.method,.request.url]|@tsv' capture-ROLE.har | sort -u > captured_reqs.tsv   # katana: jq -r '[.request.method,.request.endpoint]|@tsv' katana_auth.jsonl
# → "METHOD route_template"; host-stripped: build per host + per role, union with role tags
while IFS=$'\t' read -r m u; do jq -nc --arg m "$m" --arg u "$u" '{method:$m,url:$u}' | python3 -I "$N" | jq -r '.method+" "+.route_template'; done < captured_reqs.tsv | sort -u > endpoints.tsv
grep -oE '[?&][][A-Za-z0-9_.-]+=' captured_reqs.tsv | tr -d '?&=' | sort -u > params.txt   # query names (']' first: GNU ERE has no \] escape); body names: xnLinkFinder -i capture.har -op (04 §4)
jq -r '.log.entries[].request|(.headers[]?.name|ascii_downcase|select(test("^(:|sec-)")|not)|"hdr\t"+.),(.cookies[]?.name|"cookie\t"+.)' capture-ROLE.har | sort | uniq -c | sort -n > req-names.txt   # rare first = custom headers/cookies the app reads (X-Api-Version, tenant/IP-trust)
# resp-headers.tsv: method url status req-Origin ctype CSP ACAO ACAC XFO HSTS Cache-Control Set-Cookie (value redacted, flags kept)
jq -r '.log.entries[]|(reduce .response.headers[]? as $x ({};.[$x.name|ascii_downcase]+=[$x.value])) as $h|[.request.method,.request.url,.response.status,([.request.headers[]?|select(.name|ascii_downcase=="origin").value][0]//"-"),(("content-type","content-security-policy","access-control-allow-origin","access-control-allow-credentials","x-frame-options","strict-transport-security","cache-control") as $k|$h[$k]//["-"]|join(" | ")),($h["set-cookie"]//[]|map(sub("=[^;]*";"=<r>"))|join(" | "))]|@tsv' capture-ROLE.har > resp-headers.tsv
jq -r '.log.entries[]|(.request.url|split("/")[2]) as $d|.response.headers[]?|(.name|ascii_downcase) as $n|select($n|test("^(server|via|x-[a-z0-9-]+)$"))|[$d,$n,if $n|test("token|auth|session|csrf|secret|key") then "<r>" else .value[:80] end]|@tsv' capture-ROLE.har | sort -u > resp-xheaders.tsv; cut -f1,2 resp-xheaders.tsv | uniq -c | sort -n
jq -r '.log.entries[]|select(.response.content.mimeType//""|test("json"))|(.request.url|sub("\\?.*";"")) as $u|.response.content|(if .encoding=="base64" then .text//""|@base64d else .text//"" end|fromjson?)|[paths(type|IN("object","array")|not)|map(if type=="number" then "[]" else . end)|join(".")]|unique[]|"\($u)\t\(.)"' capture-ROLE.har | sort -u > resp-keys.tsv   # keys only; paths(scalars) drops false/null
```
- Sanitized HAR exports drop `Cookie`/`Set-Cookie`/`Authorization`: read flags and cookie names from the full export; evidence keeps only the redacted TSVs.
- Tag each endpoint with triggering role(s) **and** its logged-out answer → admin-only / member-also / public; per-role status (200 vs 401/403) sharpens the access map.
- Headers = free first-order surface: CSP + report endpoints → CSP-bypass/exfil; ACAO reflecting Origin + `ACAC: true` → CORS; no XFO/`frame-ancestors` → clickjacking; Cache-Control → cache deception; Set-Cookie flags → cookie-security.
- `resp-xheaders.tsv` (Server/Via/`X-*`, token-like values `<r>`): one value per host+name = banner/config (version → CVE lead, `unreached`; meanings `03` §2, §5), many = per-request ids; backend hosts/IPs → re-scope leads, never probed.
- `resp-keys.tsv` = excessive-exposure/mass-assignment leads: grep `-iE 'admin|role|perm|tenant|token|secret|internal|balance|verified|recovery|_ip|payout|ssn'`; diff vs the rendered view (5 fields shown, 38 returned) and across roles; proof = later staged A/B single-object test.
- **Out-of-scope callouts** (analytics, payment, support, flag SaaS, CDN) → third-party-trust / SSRF-adjacent leads (`callouts_oos.txt`, A8; record only: Floor).
- Tag **auth/account-lifecycle endpoints** (login, reset, verify, email-change, MFA-enroll, OAuth authorize/callback, token-refresh): prime ATO surface (`ato`/`oauth`/`mfa-bypass`).

## A4 · Client-code harvest: bundle, every DECLARED lazy chunk, source maps [active fetch · passive mining]
The biggest browser-crawl miss: lazy chunks loaded only on a route visited as a role.
- Enumerate the **full declared** chunk set (read-only): webpack `asset-manifest.json` or the runtime chunk map `__webpack_require__.u(id)`; Vite `manifest.json`; Next `_buildManifest.js`. Diff declared vs loaded across all role walks; pull each never-loaded chunk in the logged-in session (or curl with the session header) and mine it.
```bash
cut -f2 captured_reqs.tsv | grep -iE '\.m?js($|\?)' | sort -u > js-urls.txt   # + worker URLs (A4b) + never-loaded declared chunks
inscope_u < js-urls.txt | while read -r u; do f="js/$(printf %s "$u" | sha256sum | cut -c1-16).js"; curl -sf -H @auth-headers.txt "$u" -o "$f" && printf '%s\t%s\n' "$f" "$u" >> js/INDEX.tsv; sleep 1; done   # [active] ≤1 req/s, in-scope only
grep -ho 'sourceMappingURL=[^ "*]*' js/*.js | sort -u   # [passive] map refs → sourcemapper -url [active, 1 GET/map] → srcmaps/ (04 §5); endpoints: 04 §4 jsluice loop → js_endpoints.txt
```
- Out-of-scope JS (third-party CDN/analytics): never re-fetched with the session; mine its HAR copy if needed.
- Edge block on a raw `.map` suffix: `04` §5 (`%2e` variant, arsenal T-0009, one operator-fired rung); a block on *you* → stop.
- Mine served + reconstructed JS (`04` §4–5) for endpoints/path templates, GraphQL ops, WS URLs/events, **flag keys**, role/plan gates, tenant/account id formats, hardcoded material → `js_endpoints.txt`, `flags.txt`, `secrets.txt` (**report-only**, scanner verification off).
- **Optional breadth backstop** [active] (operator-fired, rate-1, GET-only, state paths excluded, in-scope); `auth-urls.txt` from A8, one `-cs` URL regex per in-scope apex:
```bash
katana -list auth-urls.txt -H auth-headers.txt -jc -d 3 -c 1 -p 1 -rl 1 \
  -cs '^https?://([a-z0-9-]+\.)*example\.com(:[0-9]+)?(/|$)' \
  -cos '(?i)(log-?out|log-?off|sign-?out|sign-?off|delete|remove|destroy|purge|disable|deactivate|revoke|rotate|archive|cancel|confirm|accept|approve|reject|subscribe|unsubscribe|unlink|leave|export|download|generate|invite|transfer|reset|refund|pay|checkout|order)' \
  -sr -srd responses/katana -j -o katana_auth.jsonl -silent
```
  Never `-aff`, `-tlsi`, `-ns` or crawler-side creds (`04` Floor "NOT DONE").

## A4b · Client-side execution surface: postMessage, workers, DOM sinks, inline JS [passive: static grep]
Run every `04` §7 sink grep read-only over `js/`, `srcmaps/` **and each role's rendered HTML** (`rendered/<role>/`: served HTML from the HAR export, kept per `SYSTEM-PROMPT.md` §9.1; inline `<script>` and hydration blobs live only there) → `client-sinks.txt`; mine hydration/config blobs for their data (endpoints, tokens, tenant ids, flags), not just routes.
- Worker/SharedWorker scripts are **not** lazy chunks (absent from the webpack map): fetch each recorded worker URL [active, in-scope, ≤1 req/s] and mine it (A4).
- Route: postMessage handlers → `postmessage` (origin check + sink); DOM sinks → DOM-XSS (`xss`); `fetch(` from URL data → `client-side-path-traversal`; workers → mine. Sink proofs: Floor (benign marker).

## A5 · API surface: GraphQL, OpenAPI/Swagger, WS/SSE/gRPC-web
- **GraphQL** [active, one read-only request]: capture every operation the UI sends (A3), then try introspection on the in-scope endpoint:
```bash
curl -s https://HOST/graphql -H @auth-headers.txt -H 'content-type: application/json' \
  --data '{"query":"query{__schema{queryType{name} mutationType{name} types{name kind fields{name}}}}"}' > schemas/graphql.json
```
  Disabled → recover ops from bundles/maps (A4) and persisted-query ids in capture (field-suggestion oracle etc.: `04` §6). Schema mutations are **leads, never fired** (`graphql` skill); a schema dump is inventory, not a data pull.
- **OpenAPI/Swagger/consoles** [active, a few GETs, ≤1 req/s; spec paths `04` §6]: spec files, Redoc/Swagger-UI, in-app API explorers → `schemas/openapi.json`; [passive] `jq -r '.paths|keys[]' schemas/openapi.json > openapi_paths.txt`. Richest declared-surface artifact.
- **No published spec** [passive, HAR only]: `mitmproxy2swagger -i capture-ROLE.har -f har -p https://HOST/api -o schemas/har-spec.yml` (verify flags) twice: run 1 lists templates as `ignore:<path>`, un-prefix the real routes, run 2 writes them; `-e`/`-hd` stay off (they copy bodies/auth into the spec). Captured surface, not the declared side of `gap_rest`; staging aid (`04` §6). mitmproxy as a proxy: NOT DONE (Floor §1.7).
- **WS/SSE/gRPC-web** [passive, from capture]: each WS/SSE URL plus the message/event/channel names subscribed and emitted (`websocket`/`postmessage`); gRPC-web `-connect`/`-web` endpoints and method names → `api-ops.txt`.

## A6 · Files & assets: config, service worker, well-knowns, export/upload shapes [active: in-scope GETs, ≤1 req/s, saved]
- **Client config/bootstrap** (`config.json`, `env.js`, `settings.js`, `/api/config`, `window.__CONFIG__`): API bases, tenant ids, flags, third-party keys (report-only), **backend hostnames** (reconcile against scope, never assume in scope).
- **Service worker** (`sw.js`): precache list = free route manifest; caching behaviour → card `abusing-service-workers`.
- **`.well-known/`**: `security.txt`, `openid-configuration`, `assetlinks.json`, `apple-app-site-association` (deep-link/mobile leads), `change-password`.
- **Manifests & export/upload**: PWA `manifest.json`, authenticated sitemaps; record the **export/report/download endpoint shape** (CSV/PDF/XLSX: prime SSRF/IDOR/injection surface) and the **upload shape** (multipart target, accepted types, pre-signed-URL flow) from JS/OpenAPI (A4/A5). Never click export; the crawl won't trigger an upload.
- **User-content URL pattern** (bucket, signed URL, path shape): one example, never enumerated; third-party PII → one record (Floor); no bucket/listing dumps.

## A7 · Client state & storage [passive: reads own browser state, no requests]
Read-only dumps via `javascript_tool`, captured with `read_console_messages`; values redacted in `state.json`:
```js
console.log(JSON.stringify({ls:{...localStorage}, ss:{...sessionStorage}}))
indexedDB.databases().then(d=>console.log(JSON.stringify(d)))   // names only
// cookies: Set-Cookie from capture + document.cookie (HttpOnly absent from JS: expected; flags come from A3)
```
- **Tokens** (JWT/opaque/session): record the **shape** (claims, alg, issuer, expiry) for `jwt`/`oauth`; the value: report-only (Floor).
- **Feature flags/gates**: client flag objects often unlock paid/admin behaviour the server may not re-check (client-side-gate leads).
- **Object/tenant/account ids** (storage, capture templates, internal-id headers): **one per shape/template** for single-object IDOR/BOLA staging. Never a list or dump.

## A8 · Cross-subdomain + cross-scope reconciliation [passive: offline · re-crawls are A0–A7]
Apps span `app.`, `api.`, `admin.`, `account.`, `console.`, `id.`/`auth.`, `files.`/`cdn.`, `ws.`; some share the session, some are separate-origin logins (own A1 each).
```bash
cut -f2 captured_reqs.tsv | toh > hosts_touched.txt; toh < live-hosts.txt > live_h.txt
sort -u hosts_touched.txt live_h.txt | grep -Ef in_scope_patterns.txt > auth-hosts.txt   # crawl targets (bare hosts)
inscope_u < live-hosts.txt > auth-urls.txt   # katana input (A4)
grep -vEf in_scope_patterns.txt hosts_touched.txt > callouts_oos.txt   # record only, never probe
comm -23 <(toh < unique-hosts.txt | grep -Ef in_scope_patterns.txt) hosts_touched.txt > hosts_uncrawled.txt   # GAP 1: live, never walked
comm -23 <(grep -Ef in_scope_patterns.txt subs_all.txt | toh) live_h.txt > hosts_auth_retry.txt   # GAP 2: resolves, dead to anon
```
- `live-hosts.txt`/`unique-hosts.txt` hold httpx URLs, `subs_all.txt` bare hosts: `toh` first, or every line "differs". GAP 2 compares against **all** live hosts, not the body-deduped set.
- Crawl each in-scope host through A0–A7; `admin.`/`console.` are the highest-value, most-missed.
- **GAP 2 = the auth-gated-host catch**: a host that 401s or times out anonymously looks like an internal/admin app behind login → retry liveness **under a session** [active, in-scope, ≤1 req/s].
- Follow only in-scope same-session navigation; a callout to a new host is a re-scope lead (rule-of-three ownership + scope check first), never an auto-probe.

## A9 · Brand-estate gate (other TLDs) [passive]
TLD/ccTLD variants (`01` §8) enter the crawl **only after** rule-of-three ownership (`01` §10) **and** confirmed scope; same name ≠ same owner (crawling a stranger's TLD = unauthorized access). Owned + in scope → an A8 host; owned-but-OOS → estate map only; not owned → drop.

## Completeness gate
A host×role (plus logged-out) is **done** only when every class is collected or explicitly N/A **and** the normalized reconciliation leaves no unresolved gap. Class → artifact (what a miss looks like per class: Cut list):
1. Routes/views/states → `routes-*.txt`
2. XHR/fetch/REST/RPC → `endpoints.tsv` (normalized, role-tagged, logged-out answer) + `req-names.txt`, `resp-keys.tsv`, `workflows.md`
3. Response headers → `resp-headers.tsv`, `resp-xheaders.tsv`
4. GraphQL ops/schema → `schemas/graphql.json` or bundle ops
5. WS/SSE/gRPC-web → channel + event/method names
6. JS + all DECLARED chunks → `js_endpoints.txt` + declared-vs-loaded diff
7. Source maps → `srcmaps/`
8. Client-exec sinks + inline JS → `client-sinks.txt`
9. Files/config/SW/well-knowns → `files.txt`
10. API docs/OpenAPI/console → `schemas/openapi.json`
11. Flags, plan/role gates → `flags.txt`
12. Client state/storage/tokens → `state.json`
13. Object/tenant/account ids → `ids.txt`, one each
14. Export + upload shapes → `files.txt`/`endpoints.tsv`

**Per-namespace reconciliation** [passive]. Raw `comm` is unsound (`/users/:id`, `/users/{id}`, `GET /users/{id}`, `https://h/users/1837?x=1` never match); `normalize.py` keeps router params (`:id`, `{userId}`, `[slug]`) and has one placeholder per id kind, so `canon_paths` maps all to `{p}`. Compare **within** a namespace:
```bash
canon_paths(){ sed -E 's#/:[A-Za-z_][A-Za-z0-9_]*#/{p}#g; s#/\{[^}/]+\}#/{p}#g; s#/\[\[?(\.\.\.)?[^]/]+\]\]?#/{p}#g' | while read -r u; do jq -nc --arg u "$u" '{url:$u}' | python3 -I "$N" | jq -r .route_template; done | sed -E 's#\{(id|uuid|hex|token|email)\}#{p}#g' | sort -u; }
canon_paths < declared_ui_routes.txt > ui_declared.txt; cut -f1 routes-*.txt | canon_paths > ui_crawled.txt
comm -23 ui_declared.txt ui_crawled.txt > gap_ui.txt   # router table + SW precache vs walked
canon_paths < openapi_paths.txt > rest_declared.txt; cut -d' ' -f2- endpoints.tsv | canon_paths > rest_captured.txt
comm -23 rest_declared.txt rest_captured.txt > gap_rest.txt   # spec vs captured
jq -r '.data.__schema as $s|$s.types[]|select(.name==($s.queryType.name,$s.mutationType.name))|.fields[]?.name' schemas/graphql.json | sort -u > gql_declared.txt
comm -23 gql_declared.txt <(sort -u gql_observed_ops.txt) > gap_gql.txt   # declared root ops never called
comm -23 <(canon_paths < inscope_urls.txt) <(sort -u ui_crawled.txt rest_captured.txt) > gap_recon_only.txt   # unauth recon URLs with no authed counterpart
```
- `gql_observed_ops.txt` = root field names the UI's operations select (not operation names); the declared side is Query/Mutation root fields only (every field of every type = noise).
- Residual false gaps: slug segments (`/docs/intro`) and 1-digit ids (`/users/7`; normalize keeps 1-digit segments as API versions) don't template → resolve by hand.
- Every gap line (A8 hosts + namespaces) is resolved: reached, or recorded `no-auth-surface` / blocked-by-control / out-of-scope(-on-closer-read) / requires-destructive-action (→ operator). An unresolved gap = host not "assessed".
- Confidence (`08` §8): one pass = `scanned (low-confidence)`; a high-value host is `assessed` only when ≥2 independent fresh-context passes (different roles, or a re-walk after a bundle change) agree; completeness is a fact, "looks fully crawled" a hypothesis.
- Log what was bounded (depth cap, skipped wizard, role not issued) so "covered" never silently means "sampled".

## Decision gates & pitfalls
- Never trust the visible menu or a single role (A2): routes also come from bundle, maps, SW precache, OpenAPI; one role hides admin-only surface (crawl every tier plus logged-out, and diff).
- `-aff` off ≠ safe: state-changing GETs (A2) still fire → `-cos` excludes them; prefer the human-speed walk.
- `comm` needs one shape + one sort (A8 `toh`, `canon_paths`, `LC_ALL=C`); `normalize.py` (one JSON object per call, not JSONL) strips the host: reconcile per host.
- No auto-probing extensions (DotGit-style `/.git` checkers) in the crawl browser: they hit every origin walked (IdP, payment, analytics) unscoped; exposure checks = [active] CLI on in-scope hosts (`05` §2).
- Browser calls fail 2–3×, the extension stops responding, elements don't react, or a dialog fires → **stop**, report what was tried and the error, ask the operator. Don't retry blindly or wander.

## Floor & rate caps
- **Controlled accounts only, both sides** (attacker + victim tabs, both yours); never log in as, impersonate or crawl a real user. Surfaced credentials/tokens are **reported, never reused** to authenticate.
- **Never actuate state-changing, irreversible or notifying controls**, whatever the verb (GET/link included): record them as leads; a PoC that seems to need one → stop, operator. Browser auto-fill/auto-submit stay off (katana: A4).
- **Operator fires the escalation**: an observation that becomes a test (replay a captured request, change a variable, cross an authz boundary) leaves the crawl for `STAGE → [operator fires]`.
- **No native dialogs** (`alert`/`confirm`/`prompt`/`beforeunload` freeze automation): sink proofs are staged with a benign DOM marker or `console.log` + `read_console_messages`. `javascript_tool` = **read-only introspection** (router table, storage, chunk manifest, a control's handler), never a state-changing app call.
- **Bot challenges (managed challenge/CAPTCHA) & blocks**: never solve, evade or forge clearance (a real browser loading normally is fine; else hand it to the operator). A block on your source (edge/IP) = stop: switching browser, IP, UA or TLS stack (katana `-tlsi`) is evasion.
- **Scope is law**: scope-check before every navigate; out-of-scope callouts are recorded, never probed or sent the session. Nothing discovered widens scope.
- **One record**: real third-party PII → one redacted record (screenshot), stop the branch; no paging, scraping or export-all.
- **No availability impact**: one paced session per role, one tab, bounded depth, human speed, no tab storms or dialog loops. CLI fetches ≤1 req/s (`sleep 1`); katana per A4 (`-c 1 -p 1 -rl 1`). Profile caps win (`COVERAGE-MODEL.md §5`: `max_rps_global`, `max_global_concurrency`).
- **Capture always on** (Floor §1.7: Chrome direct, network-log HAR, no intercepting proxy); CLI helpers save their own raw output and send the session only to in-scope hosts; redact cookies, tokens and PII in evidence.

## Outputs to persist (`recon/<pass>-<date>/` + `evidence/`)
Every file the steps above write (`roles.txt`, `capture-<role>.har`, the `*.tsv`/`*.txt` extracts, `workflows.md`, `js/` + `INDEX.tsv`, `chunks-declared-vs-loaded.txt`, `srcmaps/`, `rendered/<role>/`, `schemas/`, katana output if fired); `secrets.txt` and `state.json` redacted, report-only · `MANIFEST.md`.
- **Handoff**: inventory → METHODOLOGY → TRIGGERS → PLAYBOOK → `STAGE → [operator fires]` → 8-gate validation. Skills: as routed above + `browser-extension` · `api-misconfig`/`business-logic`/`race-condition` · `subdomain` · `sec-88` (per-feature authed abuse); after any foothold, re-run the authenticated crawl (card `recon/pentesting-methodology`).
- **Access map** (`COVERAGE-MODEL.md §1(c)`): `allowed | denied | not-tried` per role incl. logged-out (A3 status): the IDOR/BOLA baseline.
- **Surface inventory** (`COVERAGE-MODEL.md §1(b)`): host × route-template × feature with crawl confidence and gap state.
- **Change-watch** (`08` §5/§7, `COVERAGE-MODEL.md §6`, skill `bb-js-drift-check`): snapshot `sha256sum js/*.js` + route/endpoint lists per host; a changed bundle or new route resets confidence and re-ranks the surface (operator still fires).
- **Write-back** per host/role: `crawled-complete / crawled-partial (gaps listed) / blocked-by-control / no-auth-surface` → engagement memory beside the coverage map (`FINDING-LIFECYCLE.md`). A clean negative records what was walked.

## Sources
- `~/bb-system/methodology/AUTH-CRAWL.md` (whole file) · `~/bb-system/architecture/browser.md` (whole file).
- `~/bb-system/skills/bb-browser-ops/SKILL.md` (consistency) · `~/bb-system/skills/bb-authed-preflight/SKILL.md` (procedure 4, pitfalls) · `~/bb-system/SYSTEM-PROMPT.md` §1 rule 7 (Floor §1.7), §9.1.
- `~/bb-system/methodology/RECON.md`: §1 "The recon Floor"; P4 `httpx -fpt`; P7 `katana`, `jsluice`, `xnLinkFinder`.
- `~/bb-system/methodology/COVERAGE-MODEL.md` §1(b)/(c), §3, §5, §6 · `~/bb-system/tools/normalize.py` (interface, placeholders).
- `~/bb-system/skills/bb-hunt-methodology/references/`: `01-bug-bounty-bootcamp.md` Part 21 (Headers), Part 24 (CHECKLIST 1, 6; Tools); `02-owasp-wstg.md` Part 2 (INFO-06, -07), Part 3 (Topics); `08-osint-recon.md` Ch. 20; raw posts in `~/bb-system/knowledge/3bdo-fathi/` (bootcamp parts 21, 24; owasp-wstg parts 2, 3 "Hands-on Practice"; osint-techniques ch. 20 §1, "Real-World Case Scenario").
- Checked offline 2026-12-15: `katana -h`, `jsluice -h`, `curl --help all`; every block `bash -n`, the passive ones run under GNU grep 3.11 and jq 1.7 on synthetic HAR/introspection data; `mitmproxy2swagger` not installed (flags unverified). Not in sources: the extractors/helpers, GraphQL root-field filter, Next `__next_f`/`_buildManifest.js`, extra `-cos` words.

## Cut for size — see source
- Install lines (`go install` jsluice + sourcemapper, `pipx install xnLinkFinder`; katana via pdtm, `09`) and sample `roles.txt` lines: `~/bb-system/methodology/AUTH-CRAWL.md` §2.
- Architecture links (function contracts `login_with_browser`/`auth_crawl`, browser-operator sub-agent contract, orchestrator sequencing): `~/bb-system/methodology/AUTH-CRAWL.md` "Related"; `~/bb-system/architecture/functions.md`.
- Per-class "what a miss looks like" + TRIGGERS handoff examples: `~/bb-system/methodology/AUTH-CRAWL.md` "Completeness gate" table (column "Miss looks like"), "Handoff & write-back".
- Proof-moment evidence (screenshot, `gif_creator` frames + naming, console/network reads): `~/bb-system/architecture/browser.md` "Evidence capture".
