# MANIFEST — active-recon-2026-12-10 (instant-gaming.com2)

**Pass type:** active recon, DEPTH-phase. **Floor posture:** 5 passive/local streams ran in a
background workflow with ZERO target traffic (third-party aggregators + local-file static analysis);
the single live liveness/fingerprint pass was operator-fired by the orchestrator — one read-only GET
per host, ~0.7 s apart, generic UA, raw → `live/`. No scanners/fuzzers/crawlers aimed at the target.
Scope `live.json confirmed:true`.

**Streams:** `subs` (passive subdomain enum, 5 roots) · `archive` (wayback/gau/urlscan) ·
`js-mine` (21 on-disk bundles) · `apk-shop` + `apk-news` (jadx static analysis — first time run here).
Note: `archive`+`js-mine` returned StructuredOutput *stubs* but persisted full real output to disk
(§9.1 saved the pass) — read the on-disk files, not the stub returns.

---

## 1 · Net-new HOSTS — live-probed (the headline result)

| Host | DNS | Live | Posture | Verdict / lead |
|---|---|---|---|---|
| **auth.instant-gaming.com** | A 104.18.4/5.124 (CF) | 302→/en/ | app host | **Prod SSO/auth service, live.** Net-new live-confirm. App host-builder `getAuthDomain()`. OIDC: see `/.well-known/openid-configuration` (archive). **LEAD.** |
| **auth.staging.instant-gaming.com** | via `*.staging` wildcard | **401 Basic `realm="IG ACP"`** + `ig_pid` | staging, gated | **Distinct staging origin** behind the SAME IG-ACP Basic gate as igstaff. Trusted origin in the mobile WebView allowlist (→ IGABridge). **LEAD (gate-bypass → bridge).** |
| **staging.instant-gaming.com** | A (explicit) | **401 Basic IG-ACP** + `ig_pid` | staging, gated | Staging app estate, distinct origin, gated. **Net-new.** |
| **staging-news.instant-gaming.com** | A (explicit) | **401 Basic IG-ACP** + `ig_pid` | staging, gated | Staging news, distinct origin, gated. **Net-new.** |
| **search.instant-gaming.com** | A (explicit) | 404 `{"message":"not found"}` JSON | live JSON API | **Net-new JSON API backend** (search engine proxy?). Root 404s JSON; routes unknown (no fuzzing). **LEAD.** |
| **clutch.instant-gaming.com** | A (explicit) | 404 `{"error":{"code":"not_found",...,"request_id":...}}` | live JSON API | Live JSON API (sibling noted `/api/health`). Re-verified. **LEAD (known-path, low-vol).** |
| **ads.instant-gaming.com** | A (explicit) | 403 Forbidden + `ig_pid` | gated | Gated (Apache 403 + CF). Low. |
| **cftest.staging.igstaff.com** | A (CF) | **200 `ok`** | ungated health | *.staging.igstaff host NOT behind the 401 gate (returns `ok`). Health probe. Low, but note ungated. |
| **metabase.igstaff.com** | A (CF) | 400 "No required SSL certificate was sent" (nginx) | **mTLS client-cert gate** | Net-new gate type (mutual-TLS). Not reachable without client cert. |
| wildcard baseline `zzznonexist-rand42.staging.*` | wildcard | 404 `Not Found` (9 B) | CF catch-all | Control: proves the 401 staging hosts above are **real distinct origins**, not the wildcard. |

**Resolvable but NON-serving (no external surface):** `fps.instant-gaming.com` (526 bad origin TLS) ·
`ig-httpd.ig.ig-prod.instant-gaming.com` (523 origin unreachable — a leaked INTERNAL infra name only) ·
`node.ig.team` (523) · `node.igstaff.com`/`node-staging.igstaff.com` (IPv6-only + timeout) ·
`gitlab-registry.ig.team` (193.19.211.29, firewalled — like gitlab.ig.team) ·
`staging.fb-analytics.com` (200 empty, tracking-pixel twin) · `email.instant-gaming.com` (302→www).

**NODATA (apex answers NOERROR/NODATA for ANY label → NOT proof of a live host):** 01net, s1/s2/s3,
track, ufo, local, n2, n3, server, `bastien-26032024`, `divi-25032024`, `divi-network-tmp`, etcwmg,
emailing, dmarc. (The dated `bastien-`/`divi-` dev-deploy names are intriguing but currently dead.)

**NXDOMAIN / decommissioned (change-watch for revival):** most `*.ig.team` infra
(metabase*/airflow*/rancher*/prometheus*/n8n/prod/staging/node-staging) and most `*.igstaff.com`
internal hosts (admin, battleroyal, m, staart, whw, ww45, int, n8n, mlflow, airflow). `rancher2`/
`metabase.ig.team` still gone (confirmed again).

## 2 · Net-new ENDPOINTS / VERBS (local mine — all LEADS, operator-fires)

- **`POST https://www.instant-gaming.com/api/download-tokens`** (shop APK) — REST, NOT the `?process=`
  dispatcher. Mints a 32-hex token from an **attacker-controlled JSON `{"url":...}`** + `PHPSESSID`,
  replayed as `X-IG-Download-Token` on the file GET. Client only checks host==www. **SSRF / download-
  forgery / cross-user-download candidate.** `evidence`: `apk-shop/decompiled/c_w_downloadTokenHttp.java`,
  `c_s_downloadService.java`. **TOP app-logic lead.**
- **`?process=downloadPartnerInvoice&paymentId=<id>&v=<ts>`** (partnership.js) — partner invoice export
  by `paymentId`. **`?process=downloadGeneratedClicksFiltered&timeParam=<v>`** — affiliate click-report
  export. Both GET exports → disclosure/BOLA-flavoured (framing: data export, not classic IDOR).
- **`/{lang}/sign-in/apple/`** (Apple Sign-In callback, `code`+`usid`), **`/{lang}/getDataLayer`** (GET,
  sends `document.referrer`), **`/{lang}/user/feedback`** (report/user_report/delete_*_admin POSTs).
- **news:** `/.well-known/openid-configuration` + `nodeinfo` + `/_nuxt/builds/meta/instant-gaming.json`
  (archive) — OIDC discovery + Nuxt build-meta. News auth flow bounces via
  `auth.instant-gaming.com/authentication/login?redirectTo=b:<base64(href)>`.
- **search.instant-gaming.com** + **clutch.instant-gaming.com** = live JSON APIs (routes unmapped).

## 3 · MOBILE surface (net-new — first binary analysis of this engagement)

Both apps = **WebView wrappers** (shop→www, news→news/auth/auth.staging). targetSdk 36, no NSC, no TLS
pinning, cleartext disabled. Shop v10.0.33; News v1.1.4.
- **`WebViewActivity`** (exported, **no permission**, both apps) — loads intent-supplied `url` into the
  authenticated WebView, gated by a **dual-parser host allowlist** (`android.net.Uri` vs `java.net.URI`
  `getHost()` must agree == allowed host). Allowlist-extension helpers are **dead code**. Residual:
  external app forces the logged-in WebView to any allowed-host URL → chains with web open-redirect/
  XSS/GET-CSRF. **Parser-differential bypass → arbitrary-origin load + bridge.** → **arsenal T-0012.**
  `evidence`: `apk-shop/decompiled/WebViewActivity.java`, `a_o_urlValidator.java`.
- **`IGABridge`** JS bridge (added to EVERY in-WebView page, origin-gated to allowed hosts) —
  dataTypes: `USER_DATA(user_id,usid,lang)`, **`TWO_FA_ACTIVATION`**, `LOGIN_GOOGLE(redirect_url)`,
  `LOGIN_FACEBOOK(redirect_url)`, `NATIVE_SHARE`, `CONSENT`, `ASK_REVIEW`; native→page
  `validateUAGToken(<google|fb token>)`. **Leaks `usid` (CSRF nonce) + drives native login/2FA to any
  page the WebView trusts** → chains with the filed XSS f13100531 or a trusted-origin bypass.
  `evidence`: `apk-shop/decompiled/JSBridge.java`.
- **Firebase** project `instant-gaming` (key `AIza…DGyw`, app-id `…838762527992…`, sender 838762527992):
  `instant-gaming.firebaseio.com` + `instant-gaming.appspot.com` + derived `.firebaseapp.com`/`.web.app`.
  **→ REFUTED (passive permission-check):** RTDB `/.json` = **423 "database 'instant-gaming' has been
  deactivated"**, Storage list = **404**. No data exposure. (identitytoolkit key-restriction check NOT
  fired — staged.)
- **No hardcoded app secret**: only public-by-design Firebase key + FB client token `e34b…72aa`
  (identical across both apps) + a Crashlytics source-commit hash. Zero AWS/GitHub/GitLab/Stripe/JWT/PEM.
  Zero igstaff.com/ig.team refs in the shop app.
- FileProvider (not exported) has over-broad `<external-path path="."/>` — reachable only via a leaked
  `content://` URI. `?export_data=1` = account-data JSON export (disclosure/PII angle).

## 4 · CLIENT-SIDE sinks (www/news bundles)
- **`window.igSanitizeHtml(...)`** — CUSTOM global sanitizer behind a v-html-like directive; **NOT
  DOMPurify/sanitize-html**, definition NOT in bundles. Every directive-rendered field's XSS safety
  hinges on it. **LEAD: recover + audit `igSanitizeHtml`** (XSS is otherwise server-checked here).
- News auth **open-redirect candidate**: `redirectTo=b:<base64(location.href)>` on
  `auth.instant-gaming.com/authentication/login`. (Sibling refuted the *www* login `redirect=` — this is
  the separate news/auth handler; re-test server-side validation.)
- `eval` / `document.write` / `dangerouslySetInnerHTML` = **ABSENT**. Wizaly `@js:` sink absent from
  these bundles (lives in the external tag file; = filed f13100531, do not re-investigate).

## 5 · Secrets / high-entropy sweep
NEGATIVE across www+news bundles and both APKs beyond public client tokens (GTM `GTM-N3PXZLKF`,
reCAPTCHA site key `6Lc…xt6`, Firebase client key, FB client token). Rollbar client-capture disabled.

## 6 · Arsenal routing (leads, not findings — nothing fired this pass)
- **T-0005** (Wizaly `@js:` eval XSS): `tk.instant-gaming.com → tk-instant-gaming-com.wizaly.net`
  re-confirms the Wizaly integration. Already the filed **f13100531** — do not re-file.
- **T-0012** (403/401 + request-manipulation / parser-differential): the WebView dual-parser host
  allowlist is a textbook parser-differential target; and the 401 IG-ACP staging gate invites the
  403/401-bypass catalog (volume-capped).
- M-0005/M-0006 (staff-gate carve-out / file oracle): already **refuted** on igstaff prod (prior pass).

## 7 · Refuted / dead THIS pass (do not re-walk w/o new evidence)
- Firebase RTDB + Storage public read → **423 deactivated / 404** (hardened/unused).
- Staging estate is real but **IG-ACP-gated (401 Basic)** — not open; wildcard-baseline-confirmed distinct.
- 000/523/526/timeout/firewalled hosts (§1) → no external surface.
- Archive **net-new subdomains: none** (all 11 archived in-estate hosts already in baseline).
- waybackurls returned 0 for all hosts; IA CDX went 503 mid-run → **www wayback corpus NOT retrieved**.

## 8 · STAGED PROBES (operator-fires, proxied, controlled A/B) — ranked by value
1. **`POST /api/download-tokens`** — as A send `{"url": <B's download URL>}` and `{"url": <internal host>}`;
   observe token mint (BOLA) or server fetch (SSRF). One record then stop.
2. **search.instant-gaming.com** API shape — a handful of known paths (`/health`, `/_cluster/health` if ES,
   `/1/indexes` if Algolia-proxy), low-volume, read-only. + **clutch** `/api/health`.
3. **WebViewActivity** forced-nav + **parser-differential** fuzz (device test: `userinfo@`, backslash,
   `%2f`, unicode host, trailing-dot vs the dual-parser allowlist).
4. **IGABridge** reachability from an in-WebView page (chain with any www reflected-XSS/HTML-injection →
   read `usid`/USER_DATA, trigger TWO_FA_ACTIVATION).
5. **igstaff legacy stack** (IN SCOPE ticket 12889489, HISTORICAL in archives): confirm liveness behind
   the gate — phpBB `/forumigame/`, OGame-clone `/igame/` + `/igame/alpha/` (`fetchpass.php`, allopass
   hook), `whw/?module=`, `rg-erdr.php`, `sid=` session-in-URL; cPanel docroot `/home/igstaff/public_html/`.
6. **`igSanitizeHtml`** recovery+audit; **news `redirectTo` open-redirect** server-side validation.
7. Firebase `AIza…DGyw` identitytoolkit restriction check (account-create — careful, creates state).

## 9 · Still UNHARVESTED (next pass)
- Full **wayback www corpus** (IA outage — re-pull CDX when recovered) + CommonCrawl (was down).
- **auth.instant-gaming.com** SSO/OIDC surface (`/.well-known/openid-configuration`).
- Authed **browser AUTH-CRAWL** (needs proxy + login): the ~35 authed-only `process:` verbs + client-state.
- **search./clutch.** API route maps. **otx** passive_dns now needs an API key (dead source).

## Raw artifacts
`subs/` (all-names, net-new-classified.tsv, resolved, per-source, STAGED-PROBES.md) ·
`archive/` (all-urls 34.8k, interesting 2093, params, raw/) · `js-mine/` (hosts/endpoints/verbs/params/
secrets/sinks) · `apk-shop/` + `apk-news/` (decoded manifest, firebase-config, decompiled load-bearing
classes, hosts/endpoints/secrets) · `live/` (probe-summary.tsv + raw/*.hdr/.body per host) ·
`live/api-probe/` (search/clutch JSON-API recon).

---

## ADDENDUM 2026-12-10 — follow-up: search/clutch API recon + 2 staged runsheets

**search.instant-gaming.com** (unauth, 10 hand-picked operational paths, low-vol GET) → **uniform
`404 {"message":"not found"}` for EVERY path incl. `/`.** Locked API gateway: no routes, no engine
fingerprint (no ES `_cluster`/Algolia `/1/indexes`/Meili leak), no health/version/robots/security.txt
disclosure. Called server-side by www; **closed to unauth external probing — clean negative (mapped).**

**clutch.instant-gaming.com** → uniform `404 {"error":{"code":"not_found","message":"Route not found.",
"request_id":...}}` EXCEPT **`/status` = 200 HTML "Clutch service status"**. Net-new infra: clutch is a
**Railway-hosted microservice** (`x-railway-request-id`/`x-railway-edge: cdg1`/`x-hikari-trace`) behind CF,
components **accounts · api · game_database · sharing · updates** ("All systems operational"). Status page =
informational (no versions/hosts/secrets); security headers **solid** (HSTS, `X-Frame-Options: DENY`,
`X-Content-Type-Options`, `cache-control: no-store`). API otherwise closed. **Lead:** clutch backs some
game `updates`/`sharing`/download feature — grep APK/bundles for clutch route names (next pass). Raw:
`live/api-probe/raw/clutch.instant-gaming.com_status.{hdr,body}`.

**Staged runsheets this session (operator-fires):**
- `execution/runsheet-download-tokens-ssrf-2026-12-10.md` — `POST /api/download-tokens` SSRF (needs live A
  session + Burp Collaborator; SSRF primary, entitlement/IDOR dropped). **TOP lead.**
- `execution/runsheet-webview-parserdiff-2026-12-10.md` — exported `WebViewActivity` dual-parser
  (`android.net.Uri`==`java.net.URI`==www) host-allowlist bypass → arbitrary-origin load + IGABridge
  (`usid`/USER_DATA/TWO_FA) exposure (on-device + adb).
- `execution/runsheet-news-sso-token-2026-12-10.md` — `sso_token` cross-app flow (agent-staged).
