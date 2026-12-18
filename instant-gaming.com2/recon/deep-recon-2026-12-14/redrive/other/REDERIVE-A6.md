# A6 — Rigorous re-derivation: news / auth / tk / cdn / igstaff corpora
Desk pass, 2026-12-14. Zero target traffic. Sources = 12-12 LIVE copies
(`recon/deep-recon-2026-12-12/live/{news,auth,tk,cdn,igstaff}/`).
Raw windowed sink dumps = `sinks-*.json` in this dir (offsets are byte offsets into the 12-12 file).

## Corpus inventoried
- news `_nuxt/` = **23 Nuxt chunks, BFS-closed** (INVENTORY.tsv). 10 were in the 2026-12-10 harvest; **13 are marked `new` (first seen 12-12)** incl. the article/comment renderer **DeRZWLsq.js**.
- auth `js/ig-igv2-js-en.js` = 259KB (login/SSO core; strict string-subset of www main). vendors jquery/vue byte-identical to www. obh8 = GTM K27NW62 (Google). `ig-igv2-js-en-home.js` = 0B absent.
- tk `tag_50326_1.js` = Wizaly tag (the `@js:` eval sink).
- cdn `www.fb-analytics.com/eck/eck.min.js` = **404 absent**; igstaff root/px/metabase = **401/400 gated** → no content to re-derive (BLOCKED, record-only).

## ⚠ Headline: the 2026-12-10 "news client-XSS = CLEAN NEGATIVE" verdict was reached on an INCOMPLETE bundle
That audit stated "the 10 `_nuxt` chunks are the complete bundle … news = NO client HTML-injection sink."
The main content renderer **DeRZWLsq.js** (ArticleContent / ArticleCommentEntity / DiscordChannel) is one of the
13 chunks first harvested 2026-12-12 — it was **not in the 10-chunk set** that conclusion rested on. Re-deriving it
surfaces content `innerHTML` sinks the clean-negative did not enumerate. (The audit DID anticipate "article body = raw
HTML, role-gated" and "comments escaped" — both now confirmed — but did NOT call out the nickname sinks, the
listing-card `text_preview` sink, or the DiscordChannel `:href` scheme gap.)

## news has NO CSP (confirmed from 12-12 `pages/en.html.hdr`)
Only `x-frame-options: SAMEORIGIN` + `x-content-type-options: nosniff`. No `content-security-policy`.
⇒ ANY HTML/JS-exec sink that fires on news is unmitigated.

---
## CLIENT-EXEC / HTML-INJECTION SINK INVENTORY (news DeRZWLsq unless noted)

| # | Sink (verbatim) | Data source | Attacker reach | Disposition |
|---|---|---|---|---|
| S1 | `innerHTML:h(me)` comment text, `me=linkify(T.value.content)` | user comment body | any user | **SAFE — decisively refuted client-side.** `linkify.a()` does `e=s(e)` FULL html-escape (`&<>"'`) BEFORE the URL regex; regex `/scheme:\/\/[-A-Z0-9+&@#\/%?=~_|!:,.;]*/gim` requires leading `scheme://` and its class excludes raw `"<>'`; `href="${e}"` interpolates the already-escaped token, text via escaper `n`. No attr breakout, no `javascript:`. |
| S2 | `innerHTML:h(T).user.nickname` (comment author) | `comment.user.nickname` | **any registered user** | **UNDER-DISPOSITIONED — TOP.** No client escape. Depends solely on server nickname sanitization, which was tested only in the **www** output context (2026-12-09: single payload `<b>x</b>`→`x`; sqli-pass: `'`→`&#039;` on www output). News output context + tag-strip-bypass variants UNTESTED. No CSP. If news API returns raw/weakly-stripped nickname → stored XSS to every reader of the article's comments. Precondition: attacker posts a comment (state-change → operator-gated). |
| S3 | `innerHTML:`+"`@`+h(T).replied_user_nickname+`: `" | `comment.replied_user_nickname` | any registered user | Same control + residual as S2. |
| S4 | `innerHTML:a(A).text_preview` (B0BJBb9y listing card; sibling `title` uses escaped `u()`) | article `text_preview` | author-role, **but** | **UNDER-DISPOSITIONED.** text_preview is innerHTML'd raw. If the article-search endpoint ever populates a card's `text_preview` with a **highlighted/reflected query snippet** (Algolia-style `_highlightResult`), a crafted `?query=` could reflect HTML into an innerHTML sink → reflected XSS. The 12-10 search pass proved no SQLi/SSTI and "query not reflected in JSON", but did NOT test HTML-context highlight reflection into this specific innerHTML card. Keep as an operator-gated reflected-XSS probe. |
| S5 | DiscordChannel `o('a',{href:r.url, target:isDiscordChannelUrl(url)?'_blank':null, rel:isDiscordChannelUrl(url)?'noopener':null})` | `content.discord_channel_url` | author-role | **UNDER-DISPOSITIONED — validator-bypass gadget.** `isDiscordChannelUrl=(e)=>e?.startsWith('https://discord.com/channels/')` gates ONLY `target`/`rel`, **not the href**. Vue does not sanitize `:href`. A `discord_channel_url` of `javascript:…` renders a clickable `<a href="javascript:…">` (click-exec), no CSP. Author-role-gated (same ceiling as article body), but the control that was obviously written to validate it is applied to the wrong attribute. |
| S6 | `innerHTML:h(i).html_content` (article body) | `content.article.html_content` | author-role (`news_admin`/`news_translations`) | Role-gated stored (known/expected). Raw admin rich-text. |
| S7 | `innerHTML:h(i).review.html_summary` (review body) | `content.article.review.html_summary` | author-role | Role-gated stored (known). |
| S8 | tk Wizaly `case"js":return eval(e.replace(...))` / `eval("__esvdln="+n.DLN)` | `?wiz_product|esv_product|utm_product=@js:` on www (unauth) | external, unauth | **FILED f13100531** — re-confirmed present/unchanged in tk tag. No re-file. |

Vue render legend: `E(x)`/`u(x)` = toDisplayString (escaped text); `{innerHTML:x}` = raw HTML; `d`/`o`/`w` = createElementVNode/openBlock.

## REDIRECT-SINK INVENTORY (auth bundle unless noted)

| # | Sink | Source | Disposition |
|---|---|---|---|
| R1 | `handleSuccessfullLogin(r){ if(window.after_signup_url){ let url=new URL(window.after_signup_url); if(r.sso_token) url.searchParams.set('sso_token',r.sso_token); window.location=url.toString(); } … }` | `window.after_signup_url` ← `showRegister(after_signup_action)` ← `$('.ig-show-loginbox').attr('href')` (server-rendered DOM) | **NO host check on after_signup_url** (f07). Not fed by any `?redirect=` client-side (0× raw param read). Residual: IF the server ever renders an off-origin `.ig-show-loginbox` href, a valid `sso_token` is appended and the browser navigates off-origin → token-in-URL/Referer leak → ATO. **OPERATOR-GATED authed residual — KEEP.** |
| R2 | `window.location='/user/connect/discord?context=register&guest=1&redirect_to='+encodeURIComponent($(this).data('redirect'))` | `data-redirect` DOM attr | Same-origin path; `redirect_to` is server-handled by `/user/connect/discord` (HWIOAuth-style connect). f07 proved the auth-host `redirect`/`redirectTo` allowlist coerces/strips off-origin. The **`/user/connect/discord` OAuth-connect `redirect_to`** specifically was not fired post-connect (authed). Low lead — KEEP. |
| R3 | `beforeClose=function(){window.location=additional_params.closeRedirection}` | `additional_params.closeRedirection` | **No caller in the bundle sets `closeRedirection`** → dead param. Record-only. |
| R4 | news `f()`: `window.location.replace(${authHost}${createAccount}?redirect=${enc(b:base64(authentication/login?redirectTo=b:base64(window.location.href)))}&external_login=1)` | `window.location.href` (current news page) | Self-referential; `redirect`/`redirectTo` server-stripped off-origin unauth (12-10 refuted, f07-consistent). **Authed consume residual OPERATOR-GATED — KEEP.** |
| R5 | news BkUBPHdH `bt(n,{acceptRelative:!0})?(window.location.href=n,!1):n` | Nuxt vue-router external-link target (route config / `navigateTo`) | Framework; not a raw attacker param. |
| R6 | share: `window.location=twitterUrl` / whatsapp | fixed `twitter.com`/`api.whatsapp.com` + `encodeURIComponent(text)` | Fixed host; safe. |
| R7 | prelogin csrf: `window.location.href=window.location.href+'?showLoginBox=true'` | self | Safe. |

## POSTMESSAGE / origin
**No cross-origin `window.addEventListener('message')` receiver in news OR auth.** All hits are OUTBOUND or same-origin:
- auth: YouTube iframe `contentWindow.postMessage(cmd,'*')` (pause video — target '*' but only a pause cmd to a YT iframe); `postMessageToAppHandler` → native `window.webkit.messageHandlers.IGABridge` / `window.IGABridge.sendMessage` (native app bridge; mobile-APK lane, DiD only).
- news DXb2zgSG `onmessage=` = a **BroadcastChannel** cookie-sync (`CookieStore change` + `t.postMessage({value})` → cookie decode); same-origin only, no DOM/exec sink.
- auth obh8 `addEventListener("message")` = **Google GTM/gtag** vendor code (K27NW62).
⇒ No postMessage DOM-XSS surface. CLEAN (both apps).

## SSO MINT / CONSUME shapes (auth mint, news consume)
- **Mint (auth):** `registerFromGoogle` — GIS `initTokenClient({scope:"openid profile email",ux_mode:'popup'})` → POST `{action:'register',process:'registerFromGoogle',access_token:response.access_token,did,usid}` + header `X-IG-NONCE`. `registerFromFacebook` — `FB.login` → POST `{process:'registerFromFacebook',usid}` (+`confirm_email` on need_email `prompt()`). Apple — `/sign-in/apple/` `{confirm_email}`.
- **2FA gate is CLIENT-SIDE:** every mint branch does `if('two-factor auth'===response.redirect) displayTwoFactorField()` — it does NOT call `handleSuccessfullLogin` in that branch. Whether the 2FA-gated response body already carries `sso_token` = server-side, **M1 lead, OPERATOR-GATED**.
- **OAuth audience-confusion (M2/M3):** raw Google `access_token` (not id_token) is accepted by the IG mint; if IG doesn't verify the token's aud==IG client_id, a token minted for another Google app could register/login = f39 root cause. OPERATOR-GATED.
- **Consume (news):** `GET news/{lang}/api/authentication/login?redirectTo=b:base64(href)`. Unauth refuted (bounces to bare host, strips off-origin). Authed consume + **A-token-in-B** bearer test = ATO probe, OPERATOR-GATED.
- public reCAPTCHA site key `6LcAtSoUAAAAAPGaTTvQstuQa4RwcuPVYMdNUxt6` (not a secret; note).

## TOKEN-IN-URL
Only `handleSuccessfullLogin` puts a token in a URL: `sso_token` → `after_signup_url` query param (R1). Bound to R1's host-check residual (off-origin after_signup_url ⇒ token leaks via URL+Referer). No other token-in-URL construction in either bundle (igr/utm/consent params are non-secret).

## Adversarial re-check of prior "refuted" negatives (per task)
- redirect (www/auth/news, unauth) → refutations are **decisive for the unauth path** (coercion/strip proven live 12-10). Authed-session residuals (R1 after_signup_url, R4 news consume) are explicitly "refuted unauth, authed residual gated" in notes → **kept as operator-gated, NOT re-closed.**
- SSO consume unauth → decisive (bounces invalid tokens). Valid-token/replay/A-in-B → gated, kept.
- CSPT/client-XSS "clean negative" → **NOT decisive**: it predates the DeRZWLsq chunk. Re-opened for S2/S3 (nickname) and S4 (text_preview) and S5 (discord href) as operator-gated leads; S1 (comment text) independently re-refuted and now solid.
