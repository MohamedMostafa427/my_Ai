# Runsheet — SSO mint: forged / garbage provider tokens (identity-free slice of M4/M5 + D3/D7/D1 + FB need_email probe)

**Staged + fired 2026-12-12** — operator "do all without interrupt" (after the www pivot found download-tokens already closed).
Parent plan: `execution/runsheet-news-sso-2026-12-10.md` (Block A M4/M5, Block D D1/D3/D7) + sibling `finding-18` (FB need_email) + sibling `finding-39`
(IG's `validate_password` accepted ANY non-empty `access_token` → IG has a history of not verifying provider tokens).

## Why this slice is fireable now (the rest of the SSO lane is operator-gated)
Every other SSO rung needs an operator-owned Google/FB identity linked to A/B (M0–M3, M6 proper, M7, Block C) or a rooted device (M1).
This slice needs **no identity**: it asks whether the **app-path mint** trusts a token it cannot have verified.
- App path (news app `c/q.java`): `POST https://auth.instant-gaming.com/en/register/` multipart `platform=android|uag=1|process=registerFromGoogle|usid|access_token`
  where `access_token` = a Google **ID token (JWT)**, `aud = 838762527992-af3vk70ipe4m8501kl7695adctrm1vc7.apps.googleusercontent.com` (strings.xml:151; same id in auth-landing.html).
  → a JWT is the one place a **decode-without-verify** bug can exist (web Google sends an opaque OAuth access token that IG must resolve at Google).
- Web paths NOT fired: they need `X-IG-NONCE`, whose parity is IG's client-side bot-detection verdict (`getNonce()` = even random + `igbd` prediction) — crafting it = bot-detection evasion → Floor-barred. Web FB sends no token at all (server reads the FB signed cookie).

## Ladder (single variable per rung; 4 s spacing; anon session; all via Burp 127.0.0.1:8080)
| id | variable vs C2 | purpose |
|---|---|---|
| S0 | seed `GET auth/en/?showLoginBox=true` | anon PHPSESSID + `<meta name="ig-usid">` |
| C1 | `access_token=` empty | error vocabulary: missing token |
| C2 | `access_token=x` | **reference rejection** (garbage) |
| C3 | `usid` omitted | proves usid is checked (csrf_error) → body is parsed |
| F1 | JWT `alg:none`, claims iss=accounts.google.com, aud=azp=IG id, email=B (`bb7ec237c741b3@euploading.com`), email_verified, exp=+1h | decode-without-verify |
| F2 | JWT `RS256`, kid=live Google kid, signed with OUR key | signature not checked / kid not pinned |
| F3 | JWT `HS256` keyed with Google's PEM cert for that kid | RS→HS alg confusion |
| FB1 | `process=registerFromFacebook`, `access_token=x` | garbage FB token → `need_email`? (finding-18 M6 reachability w/o identity) |
| D3a–f | `process=` registerFromApple / Discord / Steam / Twitch / Email / login, token `x` | provider-branch census (Info) |
| D7a–c | F1 under `platform=web` / `platform=ios` / `uag` omitted | other verification branch |
| D1a–b | `POST www/en/register/` C2 + F1 (shop app's auth host = www) | host-split verification |

## Oracles / stop rules (scripted, evaluated after every POST)
- **ACCEPT signal** = JSON with `ok:true` | `success:true` | non-empty `sso_token` | `user_id` | `need_email` | `isAuthenticated` | `redirect:"two-factor auth"` | `need_activation`, or a non-deletion `Set-Cookie: auto=`.
  → **STOP the battery immediately** (no attack request after an oracle fires); analyse manually.
- `user_id` ∉ {33257291 (A), 33257714 (B)} → **HARD STOP** (third-party account) — capture one redacted record, nothing else.
- Reference rejection on F1–F3 identical to C2 (status+error) → token verified (or decode never reached) → refuted-with-parse-control. No positive control is possible without a real Google identity → disposition notes that caveat.
- `csrf_error` with a fresh usid → re-seed + retry once; twice → harness broken → STOP lane (not a refutation).
- CF block page / 429 → STOP.

## Floor
Controlled identities only (forged email = B, operator-owned). No IG secret reused (IG's FB client token is NOT used). No nonce crafting. ~25 requests, manual-rate.
Redact PHPSESSID/usid before sharing. Write-back: journal + memory + this file's Results.

---

## RESULTS (fired 2026-12-12 15:53–15:57Z — 5 seeds + 26 POSTs, no 429/CF) → `evidence/sso-mint-forged-2026-12-12/RESULTS.md`
- **M4/M5 forged Google ID token → REFUTED.** F1 `alg:none`, F2 self-signed RS256 (real Google kid), F3a/F3b HS256 keyed with Google's
  cert/SPKI PEM, ×`platform=web|ios|uag-omitted`, ×www host → all byte-identical to the garbage reference `{"ok":false,"error":"Une erreur est survenue."}`.
  Parse controls hold (3 handlers + fall-through, empty≠garbage, `confirm_email` flips FB). No positive control (no real Google identity).
- **FB garbage → no `need_email`** (refuted). **FB step-2 `confirm_email` without step 1 → 404 "Oops"** (blocked-by-state; needs a real FB step 1).
- **Google ignores `confirm_email`.** **No branch checks `usid` before the token/credentials** (M9a still unreached — needs a valid token).
- `/register/` handles exactly `registerFromGoogle | registerFromFacebook | login`.

## NEXT — the remaining SSO lanes collapse to ONE operator setup session (no rooted phone, no self-made OAuth apps)
**Why:** this battery proves hand-built app-shaped requests (`platform=android&uag=1`, no nonce) are processed server-side, so the M0/M1 card's
"native TLS interception" blocker only applied to *capturing* a token — and an IG-audience token can be captured on the **web** instead.
Operator does, with Chrome routed through Burp (`--proxy-server=127.0.0.1:8080`; check `http://burp/` loads):
1. Link a **test Google account** to IG **A** (no 2FA) and another to IG **B**; turn **2FA on for B**. (Optional: test FB accounts likewise.)
2. **IG-audience Google token (positive control + M1):** on IG web, "Sign in with Google" as A, then as B → Burp shows the POST
   `process=registerFromGoogle … access_token=<ya29…>`; copy each token (TTL ~1 h).
3. **Other-audience Google token (M2):** https://developers.google.com/oauthplayground → scopes `openid email profile` → authorize with A's
   test Google account → exchange → copy `access_token` + `id_token` (aud = Google's Playground client, not IG).
4. **FB (M3, optional):** IG-app token = after "Continue with Facebook" on IG web, DevTools console `FB.getAuthResponse().accessToken`;
   other-app token = Graph API Explorer user token for the same FB account.
5. **M6 (optional):** FB test account that **declines the email permission** at consent → IG returns `need_email` → at the prompt enter **B's**
   email → Burp captures step 2 (oracle: session as B without B's mailbox = ATO; `need_activation`/mail sent = mitigated).
**Then I fire (≤10 requests, within the token TTL):** baseline A IG-aud → `ok:true,user_id:33257291` (positive control) · **M2** same request,
token = Playground (aud≠IG) → `ok:true` as A ⇒ audience not verified on the session-mint sink (f39 root cause, High→Critical, validator sets)
· **M1** B's IG-aud token → read raw JSON: `sso_token` present next to `redirect:"two-factor auth"` ⇒ 2FA bypass · **M9a** valid token, `usid`
omitted → `ok:true` ⇒ no CSRF on mint. HARD STOP on any `user_id` ∉ {33257291, 33257714}; one proof per lane, no redemption beyond one identity read.
