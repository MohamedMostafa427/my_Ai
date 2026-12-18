# Burp-ready card — [M2] Google id_token aud-confusion + [M3] Facebook app-token confusion

**Target:** instant-gaming.com (news Android app SSO mint, versionName 1.1.4, OkHttp 4.12.0)
**Sink:** `POST https://auth.instant-gaming.com/{lang}/register/` (the social-login mint)
**Attack class:** OAuth token/audience confusion (canon: Argo CD CVE-2023-22482) → session as a victim without that victim's social provider ever issuing a token *to IG*.
**Date staged:** 2026-12-10  ·  **Disposition: `unreached-unverified`** (the decisive fact — does the server pin `aud` / verify FB `app_id`? — is a SERVER fact unobservable from the APK; resolved only by the operator firing and an independent oracle observing a session as controlled B).
**Companion:** reuses the mint skeleton from `execution/card-M0-M1-2fa-body-leak-2026-12-10.md`. Adjacent rungs cross-reference `execution/runsheet-news-sso-2026-12-10.md`.
**Provenance:** workflow `wf_5f1915f5-920` (8 agents, 0 errors; 3 derivations → 3 adversarial verifiers → 1 completeness critic). `source_accuracy`: refuted=false (every client-side premise source-confirmed). `oracle_fp`: refuted=**card_first_cut** (5 defects, all folded below). `floor_impact`: refuted=false (floor PASS, 6 calibration fixes folded). Every defect the verifiers raised is folded into the sections below.

> **STATIC / STAGING ONLY. Operator fires. Claude does not fire at the target.** This card prepares exact request bytes and a sound oracle. The IdP steps (Google/Facebook) use the operator's OWN accounts and OWN second client/app — identity provisioning on the operator side, never a target request and never a third party.

---

## §0 · Prerequisites — satisfy ALL before firing (hard blockers marked ⛔)

| # | Prerequisite | Why (source) |
|---|---|---|
| ⛔ P1 | **Both social identities pre-LINKED to the target IG uids via the app's own legitimate link flow** — B's Google *and* B's Facebook linked to IG uid **33257714**; A's Google *and* A's Facebook linked to IG uid **33257291** — BEFORE firing. | The mint writes `ok:true`+`user_id` **only** when the social identity already maps to an existing IG account (q.java:130-133). An **unlinked** identity returns `success`+`need_email` (q.java:127-128) = the create/complete-registration path, NOT a session as B → the ATO is unobservable (mis-scored as refute, or as a fresh-account "success"). Linking is setup, not the test. |
| ⛔ P2 | **A rig-integrity GREEN POSITIVE on the same app-less harness must exist before any NEGATIVE can be scored a refute.** The only app-less green positive is **rung-1 A-self when it SUCCEEDS**. If rung-1 fails and no genuine app-issued correct-`aud`/correct-app baseline is in hand, the disposition is **`blocked-by-harness` / inconclusive — NEVER `refuted`**. | Every false-refute confound (multipart framing, valid `{lang}`, `usid` acceptance, CF/`PHPSESSID` IP-binding) is disproven only by a known-good success (card-M0-M1 §0 prereq 3). A cheaper green positive than a system-CA capture: Frida-hook `getGoogleIdToken()` (WebViewActivity.java:273) to grab a genuine `aud==…af3vk70…` token. |
| ⛔ P3 | **The rung-1 / rig-gate account (A) must have NO 2FA on the social path.** | If A is 2FA-enrolled on social, the mint returns `redirect:"two-factor auth"` (q.java:82) instead of `ok:true`, destroying the only app-less positive. M0 deliberately used A (no 2FA) for this. Pre-record each controlled account's social-path 2FA state. |
| ⛔ P4 | **Single egress IP for all three requests of one attempt** — the logged-out GET that seeds the anon `PHPSESSID`, the `/register/` POST, and the consume GET must leave from ONE recorded IP. | `PHPSESSID` is Cloudflare-client-IP-bound and self-revokes off-IP (card-M0-M1 §0.5). Split egress → CF 401 regardless of `aud`/`app_id` → the negative is a CF artifact, not an audience decision. Seed the anon session on the **news** host (`a.g.b` reads `base_url_website`). |
| ⛔ P5 (M3 only) | **B added as Tester/Admin on the operator's second FB app (`EVIL_FB_APP`, Dev mode), `email` scope granted, AND B's Facebook email == the email IG keyed B's social link on.** | Facebook issues per-app **App-Scoped IDs** → B-under-`EVIL_FB_APP` ≠ B-under-IG's app `252070411609330`. The only cross-app-stable resolver is the **email**. Without a matching, email-scoped token, the wrong-app token cannot resolve to B even with no `app_id` check, and M3's decisive ATO path is untestable. The app does request `email` scope (WebViewActivity.java:326), so IG can receive it. |
| ‼️ P6 | **Do NOT assume `usid` == the `PHPSESSID` value. READ the real `usid` the logged-out page serves and submit THAT.** See §2.1 — this corrects the M0 card. | `usid` = `d0.l()` = stored `crsTokenKey` (q.java:155-157, d0.java:82-84). In the login flow the live writer is the **web-page-supplied** `usid` (`JSBridge.processUserData`: `map.get("usid")` → `d0.o()`, JSBridge.java:150,156 / d0.java:94-101); the `PHPSESSID`→`crsTokenKey` sync (`d0.e` via `d0.t`, d0.java:43-50) has **no locatable login-flow caller**. The sibling runsheet reads `usid` from `<meta name="ig-usid">` (runsheet:48). Sending `usid=PHPSESSID` is a guess that risks a false-negative. |
| P7 | **Fresh ANONYMOUS cookie jar per fire + pre-consume anon probe + token-stripped negative control.** M2/M3 do NOT need M1's full app-data wipe (they fire app-less). | Because M2/M3 read raw JSON directly in Burp, the client-side `confirmationTextKey`/`z11` branch logic (q.java:78-80) that forced M1's wipe is irrelevant. Required instead: seed a fresh anon `PHPSESSID` per attempt; before consuming, confirm the mint jar reads anon/not-B at `/api/init`; fire the consume with a stripped/garbage token to prove the session came from the token, not from `a.g.e` Set-Cookie mirroring (a/g.java:40-50). |
| P8 | **Proxy DROP rule for `bam.nr-data.net` + `nr-data.net` BEFORE any token-bearing fire (M2 *and* M3).** | B's social token and the minted `sso_token` are credentials; a proof request that egresses a credential to New Relic voids the finding under the floor's evidence-integrity gate (runsheet:37). |
| P9 | **Pre-record the identity-oracle canaries** — A's, B's and anon `/api/init` `profile_url`/`avatar_url` slug, a nickname canary set on B, and B's email — because `/api/init` does NOT echo the numeric uid. | The identity decision is made post-consume on the slug/canary/email, not on a uid; the uid `33257714` appears only in the MINT response on the `ok:true` branch (runsheet:36, q.java:132). |
| P10 | **Supply a valid stored locale in the mint URL (use `/en/`); never let `{lang}` be empty.** | Mint URL = `host_service_auth_api` + `d0.j()`(`ig_location`) + `/register/` with **no fallback** (q.java:151-152). Unset `ig_location` → literal `https://auth.instant-gaming.com/null/register/` → 404 that looks like a refute. (The `"en"` fallback at WebViewActivity.java:1047 is CONSUME-only.) |

---

## §1 · Concrete values (source-verified)

| Item | Value | Source |
|---|---|---|
| Mint URL | `https://auth.instant-gaming.com/{lang}/register/` (use `/en/`) | q.g() q.java:151-152 + `host_service_auth_api` strings.xml:155 |
| Wire method | `POST`, body `multipart/form-data` | q.java:144 (`.e(POST, yVar)`), body = MultipartBody `okhttp3.v.FORM` q.java:111 |
| Field order | `platform, uag, process, usid, access_token` (`confirm_email` omitted on first mint) | q.java:111-120; `confirm_email` guard q.java:118 (arg3=null WVA:275/970) |
| `platform` | `android` (constant) | q.java:111 |
| `uag` | `1` (constant) | q.java:111 |
| `process` | `registerFromGoogle` \| `registerFromFacebook` (selects provider **client-side**; server routing-on-process is unverified → see M8) | q.java:111 |
| `usid` | **server-issued page value — READ it, don't assume** (see §2.1) | q.java:155-157, d0.java:82-84/94-101, JSBridge.java:150,156, runsheet:48 |
| `access_token` | the social token (Google id_token / FB user token) — the single changed variable | q.java:116; Google src WVA:273,275; FB src WVA:968,970 |
| Accept | `application/json` | q.java:144 |
| User-Agent | `Instant-Gaming-UAG-News-Android-1.1.4-API` | services/Constants.java:15 × AndroidManifest.xml:4 (versionName=1.1.4, versionCode=1206) |
| Referer | `https://auth.instant-gaming.com` (no trailing slash) | `refer_website` strings.xml:264 |
| Cookie host / anon-seed host | `https://news.instant-gaming.com/` (`a.g.b` reads `base_url_website`) | strings.xml:37; cookies `Domain=instant-gaming.com` shared across auth/news/www |
| **Google** expected/correct `aud` | `838762527992-af3vk70ipe4m8501kl7695adctrm1vc7.apps.googleusercontent.com` (`google_web_client_id`) | strings.xml:151, passed to `setServerClientId` WVA:641; token via `getGoogleIdToken()` WVA:273 |
| Google `default_web_client_id` (NOT the aud) | `838762527992-s9ulag33b2i33c1grrmu9nvmk37g33cn.apps.googleusercontent.com` | strings.xml:117 — referenced only at R.java:3508, no app `getString` |
| Google project number (shared by both client ids) | `838762527992` | strings.xml:141 — grounds M2c "same-project sibling client" |
| **Facebook** app_id (IG's registered app) | `252070411609330` | `facebook_app_id` strings.xml:127; scheme `fb252070411609330` = `fb_login_protocol_scheme` strings.xml:129 |
| Consume URL | `https://news.instant-gaming.com/{lang}/api/authentication/login?sso_token=<Uri.encode(T)>[&redirectTo=b:<base64(redirect_url)>]` | WVA:1052-1054 |
| Consume WebView wrap (app-faithful) | `https://auth.instant-gaming.com/?redirect=<Uri.encode(b:base64(consumeURL))>` | WVA:1056-1057 |
| Identity oracle | `GET https://news.instant-gaming.com/en/api/init` (anon = `user_permissions:null`+`ssid`) | runsheet:36 |
| **SECRETS — redact in anything shipped** | `facebook_client_token=e34b01d572c7bd2bd3f4db7a228172aa` (strings.xml:128); `google_api_key=AIzaSyA8PDaNR-Kn-GppijwKnATlOf2OP_lDGyw` (strings.xml:147/149) | — |

**Mint-response branch keys — parse the RAW JSON, do NOT mirror the app lens:**
- success = `ok:true` **OR** `success:true` (`z12`, q.java:81); token key `sso_token` (q.java:86).
- `user_id` is written **only** on `ok:true` (q.java:130-132) → **`ok:true`+`user_id`=`33257714` is the sole mint-side "logged-in-as-B" signal.**
- `success:true` triggers a `need_email` read (q.java:127-128) → the **create/complete-registration** lane (`dVar.c`, q.java:91-93). **Never an ATO.**
- 2FA = `redirect` == exact string `"two-factor auth"` (q.java:82) → `dVar.a()` discards the token → the **M1** lane, not an M2/M3 success.
- error = `error` key present (q.java:85,102) → `dVar.d(Error)` (q.java:106).
- JSON keys from this APK's bundled SDK: `success`=`FirebaseAnalytics.Param.SUCCESS` (FirebaseAnalytics.java:154), `error`=messaging `Constants.java:10`; `ok`/`redirect`/`sso_token`/`user_id`/`need_email` inline in q.java.

---

## §2 · The mint request skeleton (shared by M2 and M3)

Byte framing is inherited from the M0 card's OkHttp-4.12.0 analysis. Reproduced here for a self-contained Repeater paste.

```
POST /en/register/ HTTP/1.1
Host: auth.instant-gaming.com
Accept: application/json
User-Agent: Instant-Gaming-UAG-News-Android-1.1.4-API
Referer: https://auth.instant-gaming.com
Cookie: PHPSESSID=<fresh ANONYMOUS value from a logged-out GET to news host, same egress IP>
Content-Type: multipart/form-data; boundary=<UUID>
Connection: Keep-Alive
Accept-Encoding: gzip
Content-Length: <auto>

--<UUID>\r\n
Content-Disposition: form-data; name="platform"\r\n
Content-Length: 7\r\n
\r\n
android\r\n
--<UUID>\r\n
Content-Disposition: form-data; name="uag"\r\n
Content-Length: 1\r\n
\r\n
1\r\n
--<UUID>\r\n
Content-Disposition: form-data; name="process"\r\n
Content-Length: <18|20>\r\n
\r\n
registerFromGoogle | registerFromFacebook\r\n
--<UUID>\r\n
Content-Disposition: form-data; name="usid"\r\n
Content-Length: <n>\r\n
\r\n
<the server-issued usid read from the logged-out page — see §2.1>\r\n
--<UUID>\r\n
Content-Disposition: form-data; name="access_token"\r\n
Content-Length: <n>\r\n
\r\n
<the social token — THE single changed variable>\r\n
--<UUID>--\r\n
```

- **Per-part framing:** `Content-Disposition` line, then a **real per-part `Content-Length`** line (OkHttp writes it for finite-length string parts), then a blank line, then the value. **No per-part `Content-Type`** (part MediaType is null).
- **Wire Content-Type is `multipart/form-data`**, not the `application/x-www-form-urlencoded` the dev sets at q.java:144: OkHttp 4.12.0 `BridgeInterceptor` overwrites the header from the `MultipartBody`. ⚠️ **This is the one wire-level claim not re-provable from the readable bundle** (the obfuscated `BridgeInterceptor` wasn't locatable) — strong circumstantial support (the shipping app's social login works, which requires the multipart boundary in the header), but **re-verify on the first live/native capture.** The boundary value is free (the server parses by the header boundary).
- `confirm_email` is **omitted** on the first social mint (arg3=null, WVA:275/970; guard q.java:118).

### §2.1 · `usid` — READ it, don't assume (corrects the M0 card)

`usid` = `d0.l()` = stored `crsTokenKey` (q.java:155-157 `f(this.f6275b.l(),…)`, d0.java:82-84). Two writers exist:
- **Live in the login flow:** `JSBridge.processUserData` reads a **web-page-supplied** `usid` (`map.get("usid")`, JSBridge.java:150) and writes it via `d0.o()` (JSBridge.java:156, d0.java:94-101). The page hands the native app the `usid` through the JS bridge → `usid` is a **server-issued value embedded in the logged-out page** (runsheet reads it from `<meta name="ig-usid">`, runsheet:48).
- **Not demonstrably live:** `d0.e()` syncs `crsTokenKey` from the `PHPSESSID` value (`a.g.c` strip, d0.java:43-50), but its wrapper `d0.t()` has **no locatable caller in the login flow**.

**Operational rule:** fetch the logged-out page the operator seeds the anon session from, extract the `usid` it serves (meta tag / inline JS / bridge payload), and submit **that** value. Do **not** reflexively submit the `PHPSESSID`. The §7 `usid`-provenance probe settles empirically which value the server actually requires; until then, the page-served `usid` is the safe choice so a `usid`-reject is never mis-scored as `aud`/`app_id`-pinning.

---

## §3 · Wrong-token acquisition (operator-side, out-of-band — never touches the target)

### §3.1 · M2 — wrong-`aud` Google id_token
1. In the operator's **OWN** Google Cloud project (**never** IG's project `838762527992`), create an OAuth 2.0 **Web** client → `OP_CLIENT` + secret. Its id becomes the WRONG `aud`.
2. **Preferred:** Google OAuth 2.0 Playground → gear → "Use your own OAuth credentials" → paste `OP_CLIENT`+secret (add the Playground redirect URI to `OP_CLIENT`). **Or** run a standard OIDC code flow against `OP_CLIENT` with an operator redirect URI.
3. Request scopes exactly `openid email` (add `profile` only if needed) so Google returns an id_token with `sub`+`email`+`email_verified`. **Never** put IG's client_id anywhere.
4. Drive the flow signing in as **controlled B's Google account** (linked to IG uid 33257714); consent.
5. Capture the **id_token (JWT)**. Decode payload and **ASSERT BEFORE USE**: `aud == OP_CLIENT` (NOT `…af3vk70…` and NOT `…s9ulag33…`); `iss ∈ {accounts.google.com, https://accounts.google.com}`; `sub ==` B's stable Google subject; `email_verified == true`; `exp` in the future.
6. For the A-self rung repeat with **A's** Google account (uid 33257291). For FP control (d) repeat with a **third** operator Google account linked to **no** IG account.
7. For FP control (b) flip one signature byte (or re-sign with a non-Google RSA key), `iss/aud/sub/exp` intact. For FP control (c) reuse a token already past `exp`.

> **M2 single-variable soundness (fold before interpreting any result):** a perfectly clean single-variable pair is impossible — the correct-`aud` baseline (FP-a) must come from the **app** (`getGoogleIdToken()` WVA:273, via native capture / Frida), while the wrong-`aud` token comes from the Playground, so the two can differ in `azp`/`hd`/`at_hash`/`nonce`/`iat`/`exp`, not just `aud`. **Base64url-decode BOTH tokens and assert claim-set parity except `{aud,iat,exp,jti,signature}`; explicitly diff `nonce/azp/hd/at_hash`.** If the app token carries a claim the minted token lacks, add it to the minted token (or source both from one OIDC code flow) so `aud` is the only live variable. **Record the decoded claim diff as evidence.** (The app sets no `nonce` at WVA:641, which lowers but doesn't remove this risk.)
>
> **Named load-bearing assumption (verify):** M2 rung-2 resolving to B depends on **Google using a global, non-pairwise `sub`** — the same subject returned to every client — so `OP_CLIENT`'s token carries the identical `sub` IG's own client sees for B. This is true for Google (unlike FB ASID / Apple private-relay). **Verify:** decode the `OP_CLIENT` token's `sub` and the app-issued baseline's `sub`; assert equality before trusting rung 2. If they ever differ, M2 degrades to the email-keyed path like M3.

### §3.2 · M3 — wrong-app Facebook user token
1. Operator creates a **second, operator-owned** FB app `EVIL_FB_APP` (`app_id != 252070411609330`) at developers.facebook.com; add "Facebook Login"; keep in **Development** mode. Record `app_id` + secret (`EVIL_FB_SECRET`).
2. Add **B's** operator FB account as Tester/Admin on `EVIL_FB_APP` (grants `public_profile`+`email` in Dev mode without App Review). B's IG account is already linked to B's real FB under IG's app → `process=registerFromFacebook` is a **returning-login** for B.
3. As B, drive Facebook Login against `EVIL_FB_APP`, grant `public_profile`+`email`. Simplest rig: Graph API Explorer → select `EVIL_FB_APP` → Generate Access Token → log in as B → tick `public_profile,email` → copy the user access_token. Label `TOK_EVILAUD_B_FB`.
4. (optional long-lived) `GET https://graph.facebook.com/oauth/access_token?grant_type=fb_exchange_token&client_id=EVIL_FB_APP&client_secret=EVIL_FB_SECRET&fb_exchange_token=<short>`.
5. **Out-of-band verify (IdP-side only):** `GET https://graph.facebook.com/debug_token?input_token=TOK_EVILAUD_B_FB&access_token=EVIL_FB_APP|EVIL_FB_SECRET` → assert `app_id == EVIL_FB_APP` (NOT 252070411609330), `is_valid:true`, scopes include `email`; record `user_id` = B's App-Scoped ID under `EVIL_FB_APP` (`ASID_EVIL`). Then `GET https://graph.facebook.com/me?fields=id,email&access_token=TOK_EVILAUD_B_FB` → record B's email + `ASID_EVIL`. **This is exactly what IG's server receives if it calls `/me` and skips `/debug_token`.**
6. **Correct-app baseline** `TOK_IGAUD_B_FB` (B's FB token issued to IG's app `252070411609330`) can be produced **only** through IG's registered app → capture off-wire from a real app FB login (native-TLS or a Frida hook on `LoginResult.getAccessToken().getToken()` WVA:968) — the gated step. The `EVIL_FB_APP` token (steps 1-5) needs none of that.

---

## §4 · [M2] Google id_token aud-confusion — the test

**Changed variable:** ONLY the `access_token` part value — specifically its embedded JWT `aud`. Baseline = genuine app-issued id_token (`aud=…af3vk70…`, strings.xml:151) for B. M2 = operator-minted id_token (`aud=OP_CLIENT`) for the **same** B (same `sub`/`email`, claim-parity per §3.1). Everything else byte-constant: `process=registerFromGoogle`, `platform=android`, `uag=1`, `usid=<page-served value>`, `confirm_email` omitted, headers identical.

**Oracle (express purely as raw-JSON + consumed-session; do NOT read through the app's `instanceof String` lens at q.java:86):**
- **Decisive success:** the consumed session resolves to **B's PRE-EXISTING account** (§6 identity oracle). **Mint corroboration (present only on the login branch):** raw `ok == true` (boolean) **AND** `user_id == "33257714"`.
- **VULN** ⇒ `aud` NOT pinned: a wrong-`aud` token mints a session as B.
- **Not a clean refute:** if the mint lands on a non-login branch (`success`+`need_email`, or `redirect:"two-factor auth"`) **while still carrying a redeemable token** (raw any-shape scan — string OR number OR renamed/nested key), that is **not** a refutation — STOP and route to the **M1/M1b** token-leak lane.
- **`success:true` without `ok:true` (esp. with non-empty `need_email`) = the create/complete lane → NEVER an M2 ATO** (account provisioning, not takeover).

**FP battery (each isolates one alternative explanation):**

| Ctl | Request | Expected | Isolates |
|---|---|---|---|
| (a) | Correct-`aud` baseline — **genuine app-issued** id_token for B (not hand-minted) | **MUST succeed → session as B** | Rig integrity end-to-end. A red baseline makes a wrong-`aud` negative **uninterpretable** — stop and fix the rig; never record a refute on a red baseline. ⚠️ if B is 2FA-enrolled on social this returns the 2FA branch — run the rig gate against **A (no social 2FA)** per P3, or branch "2FA response = rig OK / identity resolved". |
| (b) | Wrong-`aud` token, **tampered signature** (1 byte flipped / non-Google key), `iss/aud/sub/exp` intact | **MUST fail** | Whether the server verifies the Google signature at all. If ACCEPTED → server takes forged/unsigned JWTs = a **different, worse** finding (no sig verification — runsheet M4/M5 class), **re-root it**, do not fold into M2. |
| (c) | **Expired** wrong-`aud` token | Expected fail | Whether `exp` is enforced. If an expired wrong-`aud` token is accepted, claim validation is near-absent — honest root cause shifts broader than `aud`. |
| (d) | Wrong-`aud` token for an **unlinked** Google `sub` (third operator account, no IG link) | **NOT a session as B/A** (error or a fresh unrelated account) | Whether acceptance is **identity-bound** (maps token `sub`/`email` → existing IG account = the ATO primitive) vs minting a session for any valid token. **VOID condition:** a B/A session here voids the ATO claim. Also cross-checks sub-vs-email linking (feeds M2b). |

**Ladder:**
- **Rung 0 (rig gate):** correct-`aud` baseline FP-(a) against a **non-2FA** account → must succeed + redeem, else STOP and fix the harness.
- **Rung 1 — A-self (lowest risk, doubles as the app-less green positive):** wrong-`aud` id_token for **A's** Google account (`sub=A`, `aud=OP_CLIENT`), fired from a fresh anon jar → oracle MUST read identity **== A (33257291)**. Proves IG accepts an id_token whose `aud` != its own client_id, using only the operator's own identity. **A success here is the green positive that licenses scoring a later refute.**
- **Rung 2 — B-takeover (controlled ceiling):** wrong-`aud` id_token for **B** (`sub=B`, `aud=OP_CLIENT`), fired from a jar that has **never** authenticated as B → oracle reads **== B (33257714)**, != A, != anon, persisting a second request. Cross-account ATO on controlled accounts. **STOP on this positive — one redacted record. HARD STOP on any `user_id` ∉ {33257291, 33257714}.**

**Sub-variants:**
- **M2b — link-by-EMAIL vs link-by-SUB (operator-owned, design note):** (i) wrong-`aud`, correct `sub`, *different* email → still logs into B ⇒ **sub-keyed**; (ii) wrong-`aud`, *different* `sub`, email==B's with `email_verified=true` → logs into B ⇒ **email-keyed** (more dangerous). **FLOOR: controlled A/B emails ONLY — never a real or guessed third-party email.**
- **M2c — same-project sibling-client `aud` (ANALYSIS ONLY, NOT fireable):** `default_web_client_id …s9ulag33…` (strings.xml:117) lives in IG's own project `838762527992` (strings.xml:141); a backend that allow-lists by **project** rather than exact client_id would accept it. But minting a token with that `aud` needs an authorized origin on IG's own client, which the operator does not control. **Flag for the operator; do not fire.**

---

## §5 · [M3] Facebook app-token confusion — the test

**Changed variable:** ONLY the `access_token` — the FB **app** the token was issued to. Baseline = `TOK_IGAUD_B_FB` (issued to IG's app `252070411609330`); modified = `TOK_EVILAUD_B_FB` (issued to `EVIL_FB_APP`). `process=registerFromFacebook` identical in both; all else byte-constant.

**⚠️ ASID confound (the reason a bare reject is non-diagnostic):** Facebook issues per-app App-Scoped IDs → `ASID_EVIL != ASID_IG` for the same B. **If IG keys on the FB id, the wrong-app token will not resolve to B even with no `app_id` check** — so a reject is NOT proof of `app_id` verification. **M3 is a full ATO ONLY IFF IG resolves the social identity by the cross-app-stable EMAIL (trusting `email_verified` from a foreign app's token) AND skips `app_id` verification.** Under ASID/id-keying it degrades to reject or a new "B-prime" account = account-creation, not takeover. **Record this precondition adjacent to the impact claim; the validator's oracle sets the band from FP-(d)/(e).**

**Oracle:** MINT success = raw `ok:true` + `user_id:"33257714"` + non-empty `sso_token` (the login-into-existing branch, q.java:81/86/130-132/87-88). Redeem in the mint jar (§6) → authed-oracle shows **B's pre-existing account** (nickname canary + email + existing library), persisting a second request. Failure = `error`/no `sso_token` (rejected OR `app_id` verified — record the exact error) **OR** `success:true`+`need_email` with no `ok:true` (create/complete lane — NOT ATO). A CF 403/challenge/interstitial-200 = `blocked-by-control`, not a clean negative.

**FP battery:**

| Ctl | Request | Expected | Isolates |
|---|---|---|---|
| (a) | **Correct-app baseline** `TOK_IGAUD_B_FB` — fire FIRST | `ok:true`+`user_id:33257714`+`sso_token`; redeems to B | Rig works end-to-end AND B's FB identity legitimately resolves to B. No green baseline → a modified-null is ambiguous (verified vs broken). |
| (b) | **Malformed/expired** token (right-shaped invalid string; and a real `EVIL_FB_APP` B token after revoking it → `debug_token is_valid:false`) | non-empty error / no `sso_token` | Server actually validates the FB token server-side (calls Graph). If this reliably fails, a success on the modified is genuine wrong-APP acceptance, not blanket no-verification (that no-verify case is a worse, **separate** finding). |
| (c) | Wrong-app token for an **unlinked** operator FB identity C (no IG link) | error/"no account", OR `success`+`need_email`/new account | Identity-lookup step; also surfaces create-vs-login. A session-as-B/A here = VOID. |
| (d) | **ASID-divergence confound control** (IdP-side only): `debug_token`+`/me` cross-check that `ASID_EVIL != ASID_IG` | `ASID_EVIL != ASID_IG` | Confirms the confound is live → a plain reject is **non-diagnostic** (could be ASID mismatch, not `app_id` verification). A reject must be read jointly with (e)+`debug_token`. |
| (e) | **Email-scope split:** fire the modified `EVIL_FB_APP` token (i) WITH `email` scope and (ii) WITHOUT (`public_profile` only) | likely success in (i), reject in (ii) if email-keyed | IG's account-resolution KEY. Success only in (i) ⇒ IG resolves by cross-app-stable **email** ⇒ the ATO mechanism is `app_id`-nonverification + email-trust. Pins mechanism and severity band; explains any (c)/(d) result. |

**Ladder:** Rung 0 rig gate (FP-a) → Rung 1 A-self (`TOK_EVILAUD_A_FB` → identity == A) → Rung 2 B-takeover (`TOK_EVILAUD_B_FB` → identity == B; one authed read then STOP).

**Create-vs-login discriminator (decisive, server-observable at the mint):** `{"ok":true,"user_id":"33257714"}` (q.java:81/130-132/87-88, `dVar.b`) = logged into **existing** B = ATO; `{"success":true,"need_email":…}` with no `ok:true` (q.java:127-128 → `dVar.c`) = provisioning a **new** account = NOT takeover. **Oracle hardening:** require B's **pre-existing** account (nickname canary + email + existing order/library), NOT a blank new profile bearing the EVIL FB identity's display name.

**Do not conflate:** M8 = a Google token under `process=registerFromFacebook` (and the reverse — see §7); M7 = cross-provider email collision via a third FB identity whose email = B's. M3's single variable is strictly the FB **app** the token was issued to.

---

## §6 · Oracle mechanics (shared — redeem, attribute, read identity)

1. **Pre-consume jar probe (attribution guard):** BEFORE consuming, hit `GET https://news.instant-gaming.com/en/api/init` with the **exact mint jar** — it MUST read anon/not-B. If it already reads B, the `/register/` POST elevated the session **in place** (PHP), a DIFFERENT finding attributable to the POST, not the token (card-M0-M1 §4 step 1).
2. **Token-stripped negative control:** fire the consume with the token stripped/empty/garbage in the same jar — it must NOT yield a B session. If it does, the session came from mirrored Set-Cookies (`a.g.e` mirrors every Set-Cookie onto both news+auth hosts, a/g.java:40-50; invoked q.java:54), not the token.
3. **Redeem in the MINT jar:** `GET https://news.instant-gaming.com/en/api/authentication/login?sso_token=<Uri.encode(T)>` (WVA:1052) in the **same** jar whose anon `PHPSESSID` was the `usid` (the token may bind to the mint-time session). App-faithful form is the redirect-wrap `GET https://auth.instant-gaming.com/?redirect=b:<base64url(consumeURL)>` (WVA:1056-1057) — use it as a fallback if the direct GET behaves differently (referer/redirect handling). **Follow `Location` hops ONLY within `{auth,news,www}.instant-gaming.com`; any other host → STOP and capture as a candidate open-redirect (§7).** A fresh-empty-jar redeem is a **binding-disambiguation variant only — a fresh-jar failure is binding evidence, never a refutation.**
4. **Identity oracle:** `GET https://news.instant-gaming.com/en/api/init` in the redeemed jar. FIRES iff identity == **B (33257714)**, != A, != anon, with **no second factor and no `confirm_email` ever submitted**, AND the session persists across a second authenticated request (not a one-shot 302). Key on the pre-recorded **slug + email + nickname canary** (P9) — `/api/init` does not echo the numeric uid. A 200 behind a CF challenge/interstitial is not a session.
5. **Raw-shape token scan:** parse the mint response for ANY `sso_token`-like value (string OR number, under `sso_token` or a renamed/nested key). "App sees no token" (its `instanceof String` lens, q.java:86) != "no redeemable token". Assert the branch from the raw JSON itself (`ok`/`success` booleans, `redirect` exact string, `error` presence), not the app's callback — `z11` depends on device-persisted `confirmationTextKey` (q.java:78-80) a Burp replay doesn't share.

---

## §7 · Cheap adjacent rungs (fire alongside; several cross-link the runsheet)

- **Mass-assignment confound (fire BEFORE scoring rung 2):** inject `user_id=33257714` / `ok=true` / `success=true` into the mint **body** with a **correct-`aud` A** token. If the response honors the injected `user_id`, a later "session as B" could be the operator's own echo, not `aud`-confusion — rule this out first. (runsheet D6)
- **`usid` provenance (settles P6/§2.1):** fire the same baseline four ways — `usid`=page-served value, `usid`=`PHPSESSID` value, `usid` omitted, `usid` != Cookie `PHPSESSID` — to prove which the server requires, so a `usid`-reject is never mis-scored as `aud`/`app_id`-pinning. (runsheet M9; `usid` is web-writable JSBridge.java:156)
- **`{lang}` validity:** `/en/register/` vs `/null/register/` vs `/fr/register/` on an identical baseline (q.java:151-152 no fallback).
- **Reverse-M8:** send an opaque **Facebook** token under `process=registerFromGoogle` (runsheet M8 stages only the Google-token-under-FB-process direction) — tests whether the server routes provider-verification on `process` vs the token's own type.
- **Expired-but-CORRECT-`aud` token:** does the server enforce `exp` on a token whose `aud` IS IG's own client_id? Isolates freshness from audience. (distinct from M2 FP-c and runsheet-M4)
- **Social-2FA confirmation (runsheet D4):** fire a correct-`aud`/correct-app token for a **2FA-enrolled** controlled account and record whether the mint returns `redirect:"two-factor auth"` or silently `ok:true` — pins B's social-2FA state so the takeover rung's oracle isn't confounded.
- **Consume `redirectTo` open-redirect → token leak (reachable app-less; runsheet Block B R3):** `redirectTo` is web/attacker-controlled with **no in-app host check** (`getLoginRedirectUrl` JSBridge.java:69-72 → `f12920z` WVA:684 → `&redirectTo=b:<base64>` WVA:1053-1054). Append a crafted `redirect_url`; if the news consume endpoint 302s to it **after** consuming, that chains `sso_token` leakage to an external host. Cross-link R3/R-ESC.
- **`sso_token` single-use / cross-jar / cross-account replay (runsheet Block C C2/C4/C6):** after rung-2 lands B's `sso_token`, confirm it redeems in a **clean attacker jar** (bearer, not mint-session-bound) and is not single-use — this is what elevates "token accepted" to "portable session as B". Cross-link, don't restage.

---

## §8 · Honest severity · disposition · floor

**Disposition: `unreached-unverified`.** Every client-side premise is source-confirmed (token types, `aud`/`app_id`, request shape, pure-Burp firing). The decisive fact — does the server pin the Google `aud` to its own client_id, and does it call `/debug_token` to verify FB `app_id==252070411609330` vs trusting `/me` — is a SERVER fact, unobservable from the APK. **Nothing here is a finding until the operator fires and an independent oracle observes a session as controlled B.**

**Severity (the validator's oracle sets the band from demonstrated reach — the finder never does):**
- **Demonstrated band (on a positive):** "a token whose `aud`/`app_id` is an operator-owned client/app, carrying controlled B's identity, mints an authenticated session as B at IG" — session-as-B on controlled accounts.
- **Real-world ceiling (precondition recorded SEPARATELY from impact):** pre-auth ATO of any social-linked IG user — the attacker operates any "Sign in with Google/Facebook" property, the victim authenticates to it once (granting `email` for FB), no IG-side victim interaction. Escalates toward **Critical** only insofar as that token is obtainable without the victim knowingly linking to IG.
- **M2 clean-ATO precondition:** Google `sub` is global/cross-client-stable (§3.1) — verify before claiming.
- **M3 ATO precondition:** IG resolves by cross-app-stable **email** AND does not pin `app_id` (§5) — else account-creation/reject, not takeover.
- **2FA-gated ceiling:** if the oracle only ever observes `redirect:"two-factor auth"` (not `ok:true` + a redeemable 2FA-free session), the demonstrated ceiling is "wrong-token ACCEPTED and victim identity RESOLVED, full session gated by 2FA" — a **precondition-gated High** that needs the M1 2FA-leak to reach a full session. **Do NOT claim full ATO on a 2FA-branch response.**

**Deflation / false-refute rules (the dominant mis-score):** a `usid`-reject, a `/null/register/` 404, a CF-403/IP-binding block, or a missing social-identity link each produce a NEGATIVE that is NOT `aud`/`app_id`-pinning. **None may be recorded as `refuted` without a green rig-positive on the same harness** (rung-1 A-self success, or a captured correct baseline). Absent that → `blocked-by-harness` / inconclusive.

**Inflation / void rules:** `success:true`+`need_email` (no `ok:true`) = provisioning, never ATO. A tampered-signature ACCEPT = a different (worse) finding, re-root it. If FP-(d) (unlinked third identity) yields a session as B/A, acceptance is not identity-bound → **ATO claim VOID**.

**Floor compliance (verified PASS by the `floor_impact` lens):**
- Controlled accounts only — A (33257291), B (33257714), third operator identity C all operator-owned; wrong-`aud`/wrong-app tokens minted from the operator's OWN Google client / OWN second FB app; IG's own client_id/secret are NOT reused to authenticate (M2c correctly ruled not-fireable).
- IdP calls (Google/Facebook/`debug_token`) are operator-side identity provisioning, not target requests. Every TARGET request stays on `{auth,news,www}.instant-gaming.com` with a redirect-hop scope guard.
- **Create-path fence (every rung that can create a persistent account — FP-c/d, M2b, create-path probes):** operator-owned identities (A/B/C) ONLY, never a guessed or real third-party email/`sub`; each create-path rung leaves a persistent operator-owned account (reversible, non-destructive, not at scale). HARD STOP on any `user_id` ∉ {A,B}.
- STAGE-only, operator-fires preserved. One redacted record then stop on any positive. Secrets (`facebook_client_token`, `google_api_key`) redacted in anything shipped.

---

## §9 · Fire order (per lane; operator fires rung-by-rung)

1. **Setup:** satisfy §0 P1–P10. Read the page-served `usid`. Set the NR drop rule. Pre-record identity canaries (A/B/anon). Pre-record A/B social-2FA state.
2. **Rung 0 (rig gate):** correct-`aud`/correct-app baseline (FP-a) against **A (non-2FA)** → must `ok:true` + redeem to A. Red → STOP, fix harness (never refute on a red baseline).
3. **§7 mass-assignment confound** with a correct-`aud` A token → must NOT honor an injected `user_id`. If it does, resolve before proceeding.
4. **Rung 1 — A-self:** wrong-`aud`/wrong-app token for A → identity == A. **This success is the app-less green positive** that licenses scoring any later refute.
5. **FP battery** (b)(c)(d)[+(e) for M3] → confirm each isolates as expected; for M2 record the §3.1 claim-diff + `sub`-equality; for M3 record `debug_token`/`ASID` + the email-scope split.
6. **Rung 2 — B-takeover:** wrong-`aud`/wrong-app token for B, from a jar never authenticated as B → pre-consume probe (anon) → redeem in mint jar → identity == B, persists a second request. **STOP. One redacted record. HARD STOP on any `user_id` ∉ {33257291, 33257714}.**
7. **Write-back:** disposition (`confirmed` / `refuted` / `blocked-by-harness` / `unreached`) → `hunt-memory/` + arsenal `T-0014` (add-login/SSO) + the runsheet. Refutations and `blocked-by-harness` are first-class.
