# News client-side XSS audit — 2026-12-10 (operator "ok": pick next floor-safe surface)

**Floor-safe:** zero-traffic static analysis of the complete news client bundle + passive GET of home/one article page (§9.1 asset collection). No auth, no injection fired at target.

## Scope
Client-side injection (XSS) surface of the news SPA + the www `safe-html` directive. Centered on recovering/auditing the custom `window.igSanitizeHtml` (the js-mine's #1 open XSS lead).

## Artifacts
- `home-followed.html` (news `/en`, 104KB), `article.html` (`/en/articles/23463-…`, 71KB) — SSR captures.
- `chunks-from-home.txt`, `chunks-from-stories.txt`, `chunks-article.txt` — chunk manifests (all = the SAME 10 `/_nuxt` chunks already in `recon/js-2026-12-10/news/`; **that set is the complete news client bundle** — home and article routes reference only those 10).
- `nuxt/` — empty (0 net-new chunks; article route pulled no lazy chunks beyond the 10).

## Findings — client XSS surface CLEAN (negative)
1. **www `safe-html` → `window.igSanitizeHtml` = ROBUST** (recovered from `www/ig-igv2-js-en.js`). Does `DOMParser(rest).body.textContent` (strips all tags) → `div.textContent=…; div.innerHTML` (re-encodes); only raw markup emitted is literal `<br>` separators; leading capture is `[ \t]*` (no `<`). No HTML/mXSS bypass — output cannot carry an attacker-controlled live tag. **Closes the js-mine "recover+audit igSanitizeHtml" lead.**
2. **News: NO client HTML-injection sink.** Complete 10-chunk bundle has no `v-html`/`innerHTML`/`insertAdjacentHTML` on app/attacker content. Every `innerHTML:` occurrence is framework/build-time (Nuxt error-page preload polyfill + reset CSS, cookie-consent/GTM init literals, `useHead` head-tag hydration). No sanitizer present (news has none) — but none needed, as nothing raw-renders content.
3. **Comments = client-side, escaped.** Not in SSR (article.html "comment" hits are all i18n labels); loaded via API post-load and rendered with no `v-html` → escaped. No client stored-XSS via comments.
4. **Article body = server-rendered raw HTML** from admin rich-text (`<p>/<strong>/<a>/<img>/<ul>`). Stored-XSS here is **role-gated** — requires `news_admin`/`news_translations` authoring role (init `hasPermission` enum), i.e. internal author→reader, not an external attacker.
5. Cross-ref: js-mine confirmed no `eval`/`document.write`/`dangerouslySetInnerHTML`, no origin-gated postMessage receiver with a DOM-write sink. Wizaly `@js:` eval = already filed **f13100531** (external tag, not in bundles).

## Disposition
Client-side XSS surface **CLEAN NEGATIVE** (2 independent crawls + complete-bundle confirmation + sanitizer audit), consistent with landscape ("XSS server-checked/defended on IG"). Residuals: (a) article-body stored-XSS behind the privileged author role (role-gated, internal-trust); (b) server-side comment-body survival = authed test (post as controlled B, check HTML encoding) — operator-gated. News `IGABridge` amplifier stays moot (no client XSS to chain).
