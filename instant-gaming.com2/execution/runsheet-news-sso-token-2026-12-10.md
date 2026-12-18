# Runsheet — news cross-app SSO token redemption (`/en/api/authentication/login?sso_token=`)

**Staged 2026-12-10.** DESK-staged; **operator fires every request**, proxied, controlled A/B only.
**Ceiling (honest):** Critical **iff** a session-equivalent `sso_token` is replayable/bearer **and** a
redemption-side leak vector exists (open redirect / Referer / contingent XSS→bridge). Otherwise the
token-hygiene observations cap at Low/Info, and a clean sweep **closes the highest-value untested news lead**.

---

## Why this is net-new (dedup — READ FIRST)
- **finding-07 (sibling) = CLOSED "NOT VULNERABLE" 2026-06-03** — tested the **www** leak path only:
  `/en/?redirect=b:<base64>` + `/en/sign-in/discord/?redirect=` → server-side **host allowlist** coerces
  every off-origin (+5 host-confusion bypasses) to bare origin; reflection double-encoded. **Do NOT
  re-walk the www `redirect=b:<base64>` allowlist** (also refuted in com2 notes 2026-12-09 item 8).
- **What f07 PROVED and we reuse:** `sso_token` is **session-equivalent** (client sink
  `handleSuccessfullLogin(r){ url.searchParams.set('sso_token', r.sso_token); window.location=url }` —
  appends it to a navigation URL with **no client host check**). A leak of this token = **ATO**.
- **What f07 did NOT test (our surface):** the **news redemption endpoint**
  `GET news.instant-gaming.com/<lang>/api/authentication/login?sso_token=<t>` (from APK
  `jadx-full-news/.../WebViewActivity.java:1052`; token read in `c/q.java:86`) and its **post-SSO
  `redirect=<enc>`** on the auth host. Journal #21 (APK recon) flags both UNTESTED. This runsheet tests
  the **redemption side + its redirect + token hygiene**, not the closed www leak path.
- **f07 residual we inherit:** "can the server reflect a user param off-origin into the ajax-register
  `data.redirectionUrl`?" — the one untested leak branch, requires an authed round-trip. Folded in as T6.

## Token source (precondition — operator captures A's OWN token)
`sso_token` arrives in an **authenticated login response** (f07: `response.sso_token`). To obtain a fresh
A-owned token: log in as **A** on `www`/`auth.instant-gaming.com` with Burp on, and grep the login /
post-login JSON responses for `"sso_token"`. (In the app it is passed auth→news via `IGABridge`; on web it
is in the login response.) **Only ever handle A/B tokens — never a real user's.**

## Pre-fire UNAUTH recon — DONE 2026-12-10 (orchestrator, floor-safe: no session/credential, GET/OPTIONS, redirects never followed; raw → `recon/news-api-2026-12-10/sso-*.out`)
The endpoint's **unauthenticated** surface is cleared; the operator fires only the token-dependent rungs below.
- **CORS → REFUTED:** GET w/ `Origin: evil.example` → no `Access-Control-Allow-Origin`; `OPTIONS` → 404 (no CORS).
- **Pre-auth open redirect → REFUTED:** `?redirect=https://example.com/UNIQ` + garbage token → `302 Location:/` (example.com not honored). `redirect=` is ignored unless the token validates → **T5 reachable only AFTER a valid token** (T5 stays gated).
- **Method:** GET-only (`POST` → 404). **Siblings:** 18 guesses all 404 except `login`(302); `logout` 404 = branded Smarty "Oops" page, no disclosure.
- **Control baseline:** see T1 CONTROL (done). Only the **valid-A-token** rungs remain.

## Routing (cards / arsenal)
- OAuth/SSO token-redemption → `methodology/cards/vuln/oauth*`, `saml*` (token binding/replay/audience).
- Post-SSO `redirect=` → open-redirect card + token-in-URL/Referer-leak.
- Arsenal **T-0014** (add-login/SSO route skips re-auth; bearer readable) and **T-0013** (2nd-order
  session-state reuse) are adjacent — check if redemption mints a session without re-auth binding.
- Contingent amplifier: APK README — **news `IGABridge.sendMessage` has no current-origin check**; an XSS
  on news/auth/auth.staging could drive `processSentData` (store attacker `usid`/`user_id`, trigger native
  login `redirect_url`). Chain-only, not standalone.

---

## Staged tests (single-variable each; operator-fired, proxied, controlled accounts)

### T1 — Baseline redemption (does the endpoint establish a session?)
`GET https://news.instant-gaming.com/en/api/authentication/login?sso_token=<A_fresh_token>` in a **clean
A browser** (no news cookies). **Oracle:** `Set-Cookie` (news `PHPSESSID`/`ssid`) and/or 302 → logged-in
news state. Capture full req/resp + any `Location`. Establishes the live behavior + the "valid token" baseline.
**CONTROL:** same request with a garbage token → expect reject (401/empty/redirect-to-login) — proves the
endpoint actually validates, so T2–T4 outcomes are meaningful.
**[DONE 2026-12-10 — unauth: garbage/empty/no token → `302 Location:/` + fresh anon `PHPSESSID`, no `usid`/`auto`/logged-in cookie. Endpoint bounces invalid tokens home; the valid-token session-mint is the gated delta. Still need a valid A token to see the positive side.]**

### T2 — Single-use? (replay the SAME token)
Immediately refire T1 with the **same** `sso_token` a 2nd (and 3rd) time. **Oracle:** 2nd use **rejected**
= single-use (good hygiene); 2nd use **accepted** = replayable. Replayable + session-equivalent raises the
severity of ANY leak vector.

### T3 — Expiry / TTL
Capture a token, wait ~2 / ~10 / ~30 min, then redeem. **Oracle:** first rejection time = TTL. A long-lived
(or non-expiring) session-equivalent token is a weak-hygiene finding on its own (Low) and a severity
multiplier for a leak.

### T4 — Bearer vs bound (the key test — redeem A's token in B's browser)
Capture **A's** fresh `sso_token`; redeem it at T1's URL in a **fresh B browser** (B's own device/session,
no A cookies). **Oracle:** if the B browser becomes **logged in as A** → the token is a **portable bearer
session-equivalent** (anyone holding it = A). If rejected/bound (IP/device/UA/nonce) → bound, lower risk.
*Floor:* A and B are both operator-owned → this is a controlled cross-account test, not a real user.

### T5 — Post-SSO `redirect=` validator (open-redirect / token-leak on the NEW endpoint)
The app loads the auth host with `?redirect=<enc>` after redemption. Test **that** redirect param (NOT the
f07-closed www `/sign-in/discord/?redirect=`). On the news redemption flow / auth post-login `redirect=`,
fire the f07 bypass set as single-variable (benign `example.com` markers, **never followed**):
`redirect=https://example.com/UNIQ`, userinfo `https://auth.instant-gaming.com@example.com/`, suffix
`https://auth.instant-gaming.com.example.com/`, protocol-relative `//example.com/`, backslash-host
`https://example.com\.auth.instant-gaming.com/`, backslash-at `https://auth.instant-gaming.com\@example.com/`,
plus `redirect=b:<base64(https://example.com/UNIQ)>` (same encoding as f07). **CONTROL:** an allowed
IG-host value to prove the endpoint reflects (live, not dead). **Oracle:** any off-origin honored in the
`Location` = open redirect on an endpoint whose URL carries `sso_token` → token-leak chain → **escalate**.
**[2026-12-10: the PRE-auth variant is REFUTED — `redirect=` is ignored when the token is invalid (bad token → `302 /`, example.com not honored). T5 runs only on a post-valid-token redemption → operator-gated.]**

### T6 — Token-in-URL / Referer leak (inherits f07's untested residual)
After a real A redemption (T1), inspect the proxy log for the redemption landing page: does it emit ANY
**off-origin** request (img/script/beacon/analytics, or a cross-host `Location`) carrying the `sso_token`
in URL or `Referer`? Also the f07 residual: force an **authed** register/login round-trip and inspect the
ajax success `data.redirectionUrl` — can a user param make the server reflect an **off-origin** value into
it (→ `sso_token` appended → leaks to attacker origin)? **Oracle:** token leaves `*.instant-gaming.com` to
any host we control/observe = leak.

---

## Escalation ladder (bounded by floor)
confirmed replayable/bearer (T2/T4) **+** a leak vector (T5/T6) → **demonstrate ATO**: capture A's token
via the proven leak, redeem it in the B browser, show B-browser-as-A on a benign read (e.g. A's account
name renders) → **STOP at that one proof** (no data pulled, no state changed). Severity set by the validator.

## Floor / integrity
- Controlled **A/B only**; `sso_token` is a **credential** → only ever A/B tokens, **never a real user's**;
  reported, not reused outside this controlled test. One proof then **STOP**.
- **Operator fires** each request; **Burp on**; benign `example.com` markers, redirects **never followed**
  (observe IG's own `Location`/reflection only — no third party contacted). No automation/fuzzing; manual,
  low-volume (~<20 reqs total). In-scope hosts only: `news.` + `auth.instant-gaming.com` (both confirmed in scope).
- Do NOT re-walk the f07-closed www `redirect=b:<base64>` allowlist. If T5 reproduces the SAME allowlist
  behavior on the news/auth redirect → clean negative, write-back, done.

## Hand back after firing
A's captured `sso_token` (redacted in any shipped evidence), the T1 baseline req/resp + `Set-Cookie`, the
T2/T3/T4 verdicts, the T5 `Location` table (off-origin vs control), and the T6 proxy-log note on whether
the token ever left origin. Disposition → `confirmed / refuted / unreached` into `notes.md` + `hunt-memory/`.
