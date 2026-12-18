# Burp-ready card — M0 (mint capture) + M1 (2FA-response-body `sso_token` leak)

**Staged 2026-12-10.** DESK-STAGED — **operator fires every request**, Burp on, controlled A/B only. Nothing here was fired.
Drill-down of `execution/runsheet-news-sso-2026-12-10.md` §Block A [M0]/[M1]. Source-derived from the decompiled news app and **adversarially verified** by workflow `wf_c00b06ba-e20` (7 agents: 3 independent byte derivations → byte-accuracy / oracle-integrity / floor-impact verifiers → completeness critic). All three verifiers returned `refuted=true` **against the card's first-cut soundness, NOT the hypothesis** — the M1 mechanic is source-confirmed; this card folds in every fix they found. Disposition: **unreached-unverified** (client-side discard is code-proven; server redeemability is the operator-fired question).

> **The one-line finding:** `c/q.java d()` lifts `sso_token` out of the register/login JSON **unconditionally** (q.java:86), but the app only *uses* it on the success branch (`dVar.b`, :88); the **2FA branch** (`redirect=="two-factor auth"` → `dVar.a()`, :96) and the **need_email branch** (`dVar.c()`, :92) **discard it client-side**. The in-app 2FA gate is pure client DOM JS (`displayTwoFactorField();`). **If the server emits a non-empty, redeemable `sso_token` on the 2FA-required response, a raw attacker reads it from the HTTP JSON and redeems it — skipping the second factor.** Whether the server does is a server fact → operator-fired test.

---

## 0 · PREREQUISITES — hard blockers; nothing fires until these hold

These were missing from the first cut and are **gating** (critic). In order:

1. **Native TLS interception (HARD BLOCKER).** APK ships **no `network_security_config`** and `usesCleartextTraffic="false"` → Android 7+ does **not** trust user-added CAs, so a stock Burp/mitmproxy CA sees **neither** the mint POST nor its response. Required: install the proxy CA as a **system CA** (rooted device/emulator) **or** Frida/objection **unpin** the default `TrustManager`. OkHttp uses a no-op `CertificatePinner` (w.java), so once CA trust is solved no extra pin remains. Not debuggable in release (`setWebContentsDebuggingEnabled` gated on `FLAG_DEBUGGABLE`, WebViewActivity:358) → **no DevTools fallback**; the 2FA-branch JSON is readable **only** by intercepting the native mint **response**.
2. **Controlled social identities, linked.** Create two operator-owned Google identities (and/or two Facebook identities under app `252070411609330`); **link one to B (uid 33257714)** and **one to A (uid 33257291)**. The Google **ID token** the app sends carries `aud = google_web_client_id = 838762527992-af3vk70ipe4m8501kl7695adctrm1vc7...` (strings.xml:151) — obtained correctly-by-construction by driving the app's own Google sign-in as controlled-B (do **not** hand-mint).
3. **2FA on B, enforced on the SOCIAL path (not just password).** Enroll a second factor on B **and prove** `registerFromGoogle|registerFromFacebook` returns `redirect:"two-factor auth"` for B (sites routinely skip 2FA for SSO). Leave **A without 2FA** (so the positive control hits the success branch). Record factor type.
4. **Clean app state per run.** `confirmationTextKey` (`need_email`, q.d() `z11`) **dominates** the 2FA branch (`z10`) and lives in AES `EncryptedSharedPreferences` (`IG-PREFS-SECURE`) — not surgically clearable. The only reliable lever is a **full app-data wipe before each attempt** so `dVar.a()` is reachable (FP-9).
5. **Same egress IP (Cloudflare).** IG `PHPSESSID` is **CF client-IP-bound** and self-revokes off-IP (prior recon). The anonymous `PHPSESSID` and **every** replay of mint + consume must egress from **one recorded IP**, or CF returns 401. Record the IP at capture time.
6. **Fresh tokens per attempt.** Google ID token ~1h TTL; re-mint B's token per attempt by driving the app's Google/FB sign-in (also needed for the ≥2-fresh-mint determinism check, FP-8).

**Trigger discipline (capture):** the native `/register/` mint fires **only** on JSBridge `LOGIN_GOOGLE`/`LOGIN_FACEBOOK` (JSBridge:92/95). `TWO_FA_ACTIVATION` (:97) and Google req-code 112 route to in-page `validateUAGToken` and emit **no POST**. Tap the **social LOGIN button** on the rendered web login page — not a 2FA-linking control — or nothing is captured.

---

## 1 · Concrete values (verified against source)

| Thing | Value | Source |
|---|---|---|
| Mint URL | `POST https://auth.instant-gaming.com/{lang}/register/` | q.g() = `host_service_auth_api`(strings.xml:155, trailing slash) + `d0.j()`(`ig_location`) + `/register/` |
| `{lang}` on mint | **No fallback** — raw `d0.j()`; unset → literal `/null/register/`. (The `"en"` default at WVA:1047 is **consume-only**.) Resolve live. | q.java:151-152 vs WVA:1047 |
| Consume URL | `GET https://news.instant-gaming.com/{lang}/api/authentication/login?sso_token=<Uri.encode(T)>` | WVA:1052 (`Event.LOGIN`=`"login"`) |
| Auth redirect wrapper | `GET https://auth.instant-gaming.com/?redirect=b%3A<B64>` where `B64`=base64(flag3) of the consume URL | WVA:1056-1057 |
| App UA (mint, OkHttp) | `Instant-Gaming-UAG-News-Android-1.1.4-API` | Constants.a.a() × `versionName=1.1.4` |
| Consume UA (WebView, Chromium) | **system WebView UA — CAPTURE-LIVE** (NOT the app UA) | WVA:1057 `loadUrl` |
| Google `aud` (ID token) | `838762527992-af3vk70ipe4m8501kl7695adctrm1vc7.apps.googleusercontent.com` | strings.xml:151 |
| (distinct) `default_web_client_id` | `838762527992-s9ulag33b2i33c1grrmu9nvmk37g33cn...` | strings.xml:117 |
| Facebook app | `252070411609330` (scheme `fb252070411609330`; `facebook_client_token` at :128 — **secret, redact**) | strings.xml:127-129 |
| Identity oracle | `GET https://news.instant-gaming.com/en/api/init` (anon → `user_permissions:null` + `ssid`) | prior news recon |
| `usid` | = current **PHPSESSID** value (double-submit of the session id), from `d0.l()`=`crsTokenKey` via `a.g.c()` | q.java:156,113 / a.g.c |
| base64 recipe | `"b:" + Base64(bytes, flag 3 = NO_PADDING\|NO_WRAP, STANDARD alphabet A-Za-z0-9+/)`; then `Uri.encode(allow="A-Za-z0-9-._~")` → `+`→`%2B`, `/`→`%2F`, `:`→`%3A`. Decode: strip `b:`, re-pad to %4 with `=`, std-b64, UTF-8. | WVA:1054,1056 |

---

## 2 · [M0] Capture the real mint (POSITIVE CONTROL + ground truth)

**Goal:** record the exact wire bytes and the branch JSONs. This is **capture**, not attack (rides the recon exception; still through the proxy).

**Wire request (OkHttp 4.12.0).** The dev sets `Content-Type: application/x-www-form-urlencoded` in `q.e()`, but OkHttp's `BridgeInterceptor` (p9/a.java:55-58, `.header()`=replace) **overwrites** it from the MultipartBody → the **wire Content-Type is `multipart/form-data; boundary=<UUID>`**; the urlencoded header is a **dead decoy, never sent**. Body is finite-length → `Content-Length` set, **not** chunked.

```
POST /{lang}/register/ HTTP/1.1
Host: auth.instant-gaming.com
Accept: application/json
User-Agent: Instant-Gaming-UAG-News-Android-1.1.4-API
Referer: https://auth.instant-gaming.com            ← no trailing slash (strings.xml:264)
Cookie: {news-host cookie string incl. PHPSESSID=<sid>}   ← CAPTURE-LIVE
Content-Type: multipart/form-data; boundary=<UUID>   ← CAPTURE-LIVE boundary
Content-Length: <auto>
Connection: Keep-Alive
Accept-Encoding: gzip

--<UUID>
Content-Disposition: form-data; name="platform"
Content-Length: 7

android
--<UUID>
Content-Disposition: form-data; name="uag"
Content-Length: 1

1
--<UUID>
Content-Disposition: form-data; name="process"
Content-Length: 18

registerFromGoogle
--<UUID>
Content-Disposition: form-data; name="usid"
Content-Length: <len>

<PHPSESSID value>
--<UUID>
Content-Disposition: form-data; name="access_token"
Content-Length: <len>

<Google ID token (aud=google_web_client_id) | FB token>
--<UUID>--
```

- **Per-part `Content-Length` line is REAL** (okhttp v.java:274-276 writes it for every finite-length string part) — second line of each part, after `Content-Disposition`. There is **no** per-part `Content-Type` line (part MediaType is null). *(Byte-accuracy fix — the first cut omitted these; a live capture will show them.)*
- **Field order (exact):** `platform, uag, process, usid, access_token, confirm_email`. `confirm_email` is **omitted** on first mint; on the **need_email resubmit** (`a1(null,method,code)`, WVA:1041) `access_token` is dropped and `confirm_email` is last.
- **Positive control:** capture **A's** login (no 2FA) → expect success JSON `{"ok":true,"user_id":"33257291","sso_token":"<T>",...}` (the `dVar.b` path). This proves mint bytes + redemption machinery + oracle all work; without it a null M1 is ambiguous between "server withholds token on 2FA" and "harness never minted."
- **Capture-live checklist:** boundary; `versionName` (if ≠1.1.4); `usid`/`access_token`/`Cookie`; the success JSON (A); **B's 2FA-branch JSON**; the app-built consume URL; egress IP.

---

## 3 · Redeem mechanics (how a token → a session)

- **The consume is a WebView (Chromium) navigation** (`f12904j.loadUrl`, WVA:1057), **not** OkHttp. So it carries the **system WebView UA + a browser `Accept`** (`text/html,...`), **not** the app's OkHttp UA/`Accept: */*`. **CAPTURE-LIVE** the consume UA/Accept/Referer. *(byte-accuracy fix)*
- **Session set by:** the **news** consume endpoint (the token sink) is expected to issue the authenticated `PHPSESSID`. The `auth.instant-gaming.com/?redirect=` hop is a generic redirect gateway (same `b:`+base64 convention as the inner `redirectTo`), **not** the cookie-setter — so a single GET to the **direct** consume is expected to establish the session. The app mirrors mint Set-Cookies onto **both** auth+news hosts (`a.g.e`), hinting `Domain=.instant-gaming.com` (shared), but the real Domain is server-side.
- **MINIMAL redeem (fewest moving parts):** in the **same jar used for the mint**, `GET …/api/authentication/login?sso_token=<Uri.encode(T)>`; capture every `Set-Cookie`/`Location`; then replay the jar against the identity oracle.
- **Jar binding (critical):** the mint POST both **sends** the jar's PHPSESSID and **stores** response Set-Cookies, so the token **may be bound to the mint-time session**. **Redeem in the mint jar** — do **not** scrub it. Use a **fresh empty jar only as the binding-disambiguation VARIANT**: a fresh-jar failure is **binding evidence, never a refutation**. *(oracle-integrity fix — resolves the first cut's scrub-vs-bind contradiction.)*
- **App-faithful variant:** instead, navigate `GET https://auth.instant-gaming.com/?redirect=b%3A<B64(consumeURL)>` and follow the chain — byte-for-byte reproduces `loadUrl`. Use if the direct GET fails (isolates whether the auth hop is load-bearing).
- **Scope guard on redirects:** follow **only** `Location` hops whose host ∈ `{auth,news,www}.instant-gaming.com`; **any other host → STOP and capture** the `Location` as a candidate open-redirect (don't follow). *(floor fix — the `?redirect=` gateway may be an open redirect.)*

---

## 4 · [M1] ★ 2FA-response-body `sso_token` leak — the test

**Model = "raw attacker holding only B's social token."** Fire the mint as a standalone HTTP replay (curl/Burp) from a jar seeded with a **fresh ANONYMOUS PHPSESSID** (hit the site logged-out, same IP), `usid` = that same anonymous PHPSESSID, `Cookie` carries it, `access_token` = B's fresh app-minted token. *(FP-5 fix: an empty jar → no `usid` → breaks the double-submit; a fresh **anonymous** PHPSESSID preserves it while guaranteeing no A/B session.)*

**VULN condition** — one mint response for **B** whose JSON **simultaneously**:
1. `redirect == "two-factor auth"` (exact string) → client's `z10` → `dVar.a()`;
2. **NOT** `ok:true` **and not** the `success`+`need_email` shape (so the client demonstrably lands on the 2FA **discard** branch, not `b()`/`c()`);
3. carries a **non-empty, redeemable** token — **parse the RAW JSON for ANY token-like value**: string **or number**, under `sso_token` **or** an alternate/renamed/nested key (do **not** mirror the app's `instanceof String` lens — "app sees nothing" ≠ "no redeemable token"). *(oracle fix)*
4. **and (decisive)** that token, redeemed at the consume URL, establishes a session whose identity **== B (33257714)** with **no second factor ever submitted**.

Minimal positive JSON: `{"redirect":"two-factor auth","sso_token":"<non-empty>"}` (no `ok:true`, no `success`+`need_email`, no `error`).

**NOT-VULN** (→ `blocked-by-control` or `refuted`): (a) no redeemable token anywhere in the raw 2FA body; (b) token present but redemption returns login page / 401 / 302-back-to-2FA / "complete two-factor" / re-prompt; (c) a session materializes only after a server-validated 2FA step. Client-side discard **alone**, with the server withholding/not-honoring the token, is at most an **informational code smell**.

### Fire sequence (operator, rung by rung)
1. **Pre-consume jar probe (decisive).** Before any consume, hit the identity oracle with the **exact mint jar**. It **MUST read anonymous / not-B.** If it already reads B, the **register POST authenticated the session in place** → that's a *different* finding (attribute to the POST), not the token. *(oracle-integrity ISSUE-1 fix — catches PHP in-place session elevation that a Set-Cookie scrub can't.)*
2. **Mint** B from the anonymous-PHPSESSID jar → read the **raw response JSON**. Assert the branch: `redirect=="two-factor auth"`, no `ok:true`, no `success`+`need_email` (cross-check a parallel app run renders the 2FA field, `FlowType.TWOFA`).
3. **Negative control (single-variable).** In the **same jar**, fire the consume with the token **stripped / empty / garbage**; it must **not** yield B (or any) session. Separately: strip token but **keep** the mint's Set-Cookies — if the jar is already B without the token, the session didn't come from the token (FP-6).
4. **Redeem** the real leaked token in that jar → run the **authed oracle**.
5. **Stop on first positive** — no attack request after the oracle fires. Capture one redacted record. **HARD STOP** on any `user_id` ∉ {33257291, 33257714}.

### Authed oracle (severity-honest)
Read a **per-account datum** from `/en/api/init` (or the account page) that differs A vs B and is impossible anonymously; oracle **FIRES iff** identity **== B (33257714)**, **!= A (33257291)**, **!= anon**, no 2FA submitted anywhere, **and the session persists for a second authenticated request** (not a one-shot 302). *(FP-2/4/7.)*
**Demonstrated band is capped at "authenticated session established as B without the second factor submitted."** A PHP backend may issue a **step-up-pending** session that reads identity but blocks sensitive actions. To substantiate full ATO, add **one** bounded authenticated-only read a pending-2FA session would be denied (e.g. an account-settings read) — **no destructive/irreversible action**. *(impact-honesty fix.)*

### False-positive battery (fire-discipline)
- **FP-1** B not actually 2FA-gated on the **social** path → pre-record an interactive social login into B that halts at the in-page 2FA field and **rejects a wrong code**; assert the mint JSON literally held `redirect:"two-factor auth"`.
- **FP-3** `ok:true`/`success` actually present → it's the success path (app consumes the token itself; no discard). Require the exact 2FA-discard branch.
- **FP-5** mint carried an A-authenticated Cookie/usid → fire from the **anonymous** jar (verify via proxy log the mint carried **no authenticated session cookie** and `usid == the anonymous PHPSESSID byte-for-byte**).
- **FP-6** `a.g.e` mirrors every Set-Cookie into the jar before branching → attribute the session to the **redeem step** via the step-1 probe + step-3 negative control; if the 2FA response itself Set-Cookies a B session, that's a **separate** finding.
- **FP-8** single-use/replay/timing → redeem without a parallel app flow consuming it; require reproducibility across **≥2 fresh B mints**.
- **FP-9** stored `need_email` (`z11`) **dominates** `z10` → start from wiped app state so `z11` is false (or assert no `success`+`need_email` in the JSON).
- **CF/WAF** a 403/challenge/interstitial `200` ≠ a session (FP-7) — read a genuine per-account datum, confirm no CF challenge markers.

---

## 5 · [M1b] need_email-branch variant (lower value; FENCED)

Same discard mechanic, different branch/gate: `i()` stores `need_email` on a `success` response → `d()` `z11` true → `dVar.c()` (email-confirm dialog) **discards** the lifted `sso_token`. POSITIVE: a `{"success":...,"need_email":"<non-empty>","sso_token":"<non-empty>"}` (no `ok:true`) whose token redeems to an authenticated session with **confirm_email never submitted**. **Severity: Medium** (gate bypassed = email-confirmation/registration-completion, not a second factor).
**FENCE (floor):** account-pre-hijack escalation (binding a partial SSO registration to a pre-existing identity) **must use a SECOND operator-owned IG account/email (the A/B pair) — never a real or guessed third-party email**; `[operator fires]`; stop at one controlled proof; one redacted record + halt if any real user's data surfaces. *(floor fix.)*
**Note:** `a1(null,method,code)` (WVA:1041) is the **need_email** resubmit, **not** the 2FA resubmit — the real 2FA code is entered in the **web DOM** (`EXECUTE_2FA_UI_JS`) and submitted to the **web** login endpoint. Don't conflate the two.

---

## 6 · Oracle pre-recording (fixed canaries, before firing)
- `/en/api/init`: A's authed value, B's authed value, anon shape (FP-4/7).
- A's **success-branch** mint JSON + the real app-built consume URL (canonical template; confirms `Event.LOGIN`="login"; anchors FP-3).
- B's **2FA-halt** canary on the social path (FP-1).
- B's exact **2FA-branch JSON** (`{"redirect":"two-factor auth",...}`, no `ok:true`, no `success`+`need_email`) as the branch canary (asserts `dVar.a()` ran).

## 7 · Cheap adjacent rungs (one request-pair each)
- **usid double-submit enforcement:** mint with `usid` omitted; and `usid` ≠ Cookie-PHPSESSID → is the double-submit enforced or cosmetic (CSRF-able mint)?
- **Mint identity-binding probe:** mint `registerFromGoogle` + A's Google token while carrying **B's** session/usid (and reverse) → does the issued token follow the **social token** identity (expected) or the submitted session (account-confusion/pre-hijack on the mint itself)?
- **Facebook parity:** run the FB mint (`process=registerFromFacebook`, token for app `252070411609330`) vs Google → providers are often handled differently server-side.
- **confirm_email resubmit hardening:** one bounded wrong-code probe for lockout/rate-limit + code entropy (non-destructive).

---

## 8 · Honest severity · disposition · floor
- **If confirmed: High** — precondition-gated 2FA bypass (attacker holds a valid social token for a 2FA-linked identity) → authenticated session as that account. **Not** a clean unauthenticated Critical. **Escalates toward Critical** iff the social token is obtainable at scale / without the victim's 2FA cooperation, or the server issues a redeemable token for accounts whose social token the attacker does not already hold. **Collapses to Informational** if the 2FA body carries no redeemable token. **Validator's oracle sets the final band from demonstrated reach — never the finder.**
- **Current disposition: unreached-unverified.** Client-side discard = code-confirmed (q.java:86/92/96); server redeemability = the open question this card fires.
- **Floor:** operator fires every request; Burp on; controlled A/B only; benign; same-IP; HARD STOP on foreign `user_id`; one proof → STOP; no destructive/availability/payment action; secrets (`facebook_client_token`, tokens, PHPSESSID) redacted in anything that ships.
- **Write-back on result:** disposition + the exact observed JSON/branch + error strings → `notes.md` + `hunt-memory/journal.jsonl`; and the OAuth/session result to arsenal **T-0014** (add-login/SSO route). Record whether this is the f39 root cause on a higher-impact sink.

## 9 · Fire order
`PREREQ 0` → `M0` capture (A success + B 2FA JSON) + pre-record canaries (§6) → `M1` step 1 (jar probe) → 2 (mint) → 3 (negative controls) → 4 (redeem + oracle) → **stop on positive**. Then §7 cheap rungs, then `M1b` (fenced). Audience-confusion (runsheet M2/M3) and open-redirect (Block B) are separate lanes.
