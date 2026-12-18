# Mobile recon — Instant Gaming apps (2026-12-10, COMPLETED static analysis)

## Apps (both Android packages = genuine signed builds)
| App | Package | Backend(s) | Build |
|---|---|---|---|
| Instant Gaming (shop) | `com.instantgaming.android` | www.instant-gaming.com | v10.0.33; APK ~6.5 MB; signer `CN=Instant Gaming, O=Instant Gaming Limited, L=Mongkok, C=HK` (SHA256 AA:F0:A5:80…13:D1); git rev `5ad95b6c` |
| Instant Gaming News | `com.instantgaming.android.news` | news.instant-gaming.com + auth.instant-gaming.com | v1.1.4; APK ~12.3 MB; v2-signed; git rev `4600995d` |

Both are **thin WebView wrappers** — `WebViewActivity` loads `base_url_website` into an IGWebView; no native business logic beyond the WebView shell + Firebase/analytics/social-login SDKs.

## Artifacts on disk (this dir)
- `apks/shop.apk`, `apks/news.apk` — downloaded binaries (APKPure; integrity-verified via signer cert).
- `jadx-shop/`, `jadx-news/` — resources+manifest decode (`jadx --no-src`).
- `jadx-full-shop/`, `jadx-full-news/` — full Java decompile.
- `strings-shop.txt`, `strings-news.txt` — `strings -n8` over `classes*.dex`.
- `auth-landing.html` — auth.instant-gaming.com/en/ landing capture.
- `tools/jadx/` — jadx 1.5.7.

## Findings — all app-level candidates REFUTED at source (clean, honest)

### 1. Exported WebViewActivity intent-injection → REFUTED
`com.instantgaming.android.Activities.WebViewActivity` is `exported=true` (no permission). On a VIEW intent (`G0()`), it loads `data.toString()` **only if `o.d(host,url)` passes** (`a/o.java` shop / `a/p.java` news):
- https scheme required;
- host must `.equals(host_website)` **OR** be in `b()`'s allowlist.
- **shop:** `b()` builds `new ArrayList()` (empty) → always false → effectively **www.instant-gaming.com only**.
- **news:** `b()` allowlist = `{news.instant-gaming.com, auth.instant-gaming.com, auth.staging.instant-gaming.com}`; `c()` blocks `auth.instant-gaming.com/lost-password/` in-WebView.
- The loose `str.contains("appleid.apple.com" | "discord.com/login" | …)` OAuth checks (`f/h/j/m`) are **NOT called by the gate** — they are in the in-WebView navigation path (`shouldOverrideUrlLoading`), not the intent loader.

→ Intent can only ever load **IG-owned hosts** over https. No attacker-URL injection. **Refuted.**

### 2. IGABridge JS bridge → shop DEFENDED; news = defense-in-depth gap (chain-amplifier only)
`addJavascriptInterface(new JSBridge(...), "IGABridge")` exposes one `@JavascriptInterface` method: `sendMessage(String json)` → Gson→`JSUserData`→`processSentData` (NATIVE_SHARE / CONSENT / USER_DATA / ASK_REVIEW / LOGIN_GOOGLE|FACEBOOK / TWO_FA_ACTIVATION).
- **shop:** gated — `JSBridge.a()` runs `processSentData` only if `urlValidator.e(currentUrl)` passes (current page must be the app's own host). Attacker page cannot invoke. **Defended.**
- **news:** `sendMessage` calls `processSentData` **directly — no current-origin check**. Reachable from any of the 3 allowlisted IG origins (news / auth / auth.staging). **Not standalone-exploitable** (no attacker origin is loadable through gate #1). Becomes a **chain amplifier only if** one of those IG hosts has XSS → `sendMessage` could store an attacker `usid`/`user_id` into the app's local store, or trigger a native login with an attacker `redirect_url`. Recorded as a hardening gap + contingent chain lead.

### 3. Firebase → REFUTED (hardened)
Project `instant-gaming` (sender `838762527992`). Android API key `AIzaSyA8PDaNR-Kn-GppijwKnATlOf2OP_lDGyw` (client key).
- RTDB `instant-gaming.firebaseio.com/.json?shallow=true` → **HTTP 423 "database … has been deactivated"**.
- Storage `firebasestorage.googleapis.com/v0/b/instant-gaming.appspot.com/o` → **404**; GCS JSON API → **404** (matches known-hardened).
- API key → `identitytoolkit…/v1/projects` → **403 PERMISSION_DENIED** (key restricted).

→ No public cloud read. **Refuted-hardened.**

### 4. Secrets / pinned certs → none
No AKIA / non-Firebase AIza / stripe / github / slack / JWT / private-key in DEX strings or full sources. No `google-services.json`, no `.cer/.pem/.crt`, no `network_security_config` pinset in assets/res. (Crashlytics embeds git commit hashes only — informational.)

## NET-NEW assets surfaced (the recon payoff)
| Asset | How surfaced | State |
|---|---|---|
| **auth.instant-gaming.com** | news `host_service_auth_api` + intent allowlist | 200; serves the main store app with a forced login box (`?showLoginBox=true`); CF-fronted; `client_id` present (OAuth); NOT a separate OIDC provider (`.well-known/openid-configuration` → 404) |
| **auth.staging.instant-gaming.com** | news `p.java` intent allowlist | **401 Basic realm="IG ACP"** (CF) — net-new staging auth/admin gate |
| **staging.instant-gaming.com** | APK DEX strings | 401 Basic realm="IG ACP" (CF) |
| SSO endpoint | news `WebViewActivity` | `GET news.instant-gaming.com/<lang>/api/authentication/login?sso_token=<t>`, then loads the auth host with `?redirect=<enc>` — cross-app SSO token flow; `sso_token` + `redirect=` are an **untested** auth surface |
| `/lost-password/` carve-out | news `c()` | app refuses to render `auth.instant-gaming.com/lost-password/` in-WebView (forces external browser) — minor intel |

## Arsenal cross-ref (Basic-gate family)
`auth.staging.` / `staging.` = **IG ACP** Basic gate → fingerprint-matches **M-0005** (webhook carve-out) + **M-0006** (401/404 file-existence oracle). Both already worked on this gate family: **M-0005 kill-switched** on IG ACP (igstaff 2026-12-10; staging.i-g.com 10-16 = no carve-out); **M-0006 Info-confirmed** oracle on staging.i-g.com (10-16). `auth.staging.instant-gaming.com` itself is the only untested instance (Info ceiling at best). **Not fired** — low-yield + operator-fires.

## Disposition
Mobile lane **CLOSED for app-level findings** — apps are well-built, strict-host WebView wrappers; every candidate refuted at source. Net value = **asset discovery** (auth prod + 2 Basic-gated staging hosts + the SSO endpoint) feeding the web lane. The news IGABridge origin-gap is retained as a contingent amplifier for any future XSS on news/auth/auth.staging.
