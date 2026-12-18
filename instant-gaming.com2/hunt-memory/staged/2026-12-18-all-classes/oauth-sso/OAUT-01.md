# OAUT-01 — `redirect_to` open-redirect → post-login token/session leak on `/user/connect/discord`

- **Class:** open-redirect → oauth-to-account-takeover (card: `open-redirect.md` P5.1, `oauth-to-account-takeover.md` P4.3)
- **Surface:** `GET https://www.instant-gaming.com/user/connect/discord?context=register&guest=1&redirect_to=<URL>` (Discord "Sign in"/login flow) — same route also used with `context=register&redirect_to=<window.discordRedirect>` (account page) and `context=discord_bot&redirect_to=...` (bot connect).
- **Evidence pointer:**
  - `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en.js:7506` — `window.location='/user/connect/discord?context=register&guest=1&redirect_to='+encodeURIComponent($(this).data('redirect'))`
  - `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-account.js:3083-3084` — `loginWithDiscord(){ window.location='/user/connect/discord?flash=0&fresh=1&context=register&redirect_to='+window.discordRedirect }`
  - `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en.js:7341-7347` — `handleSuccessfullLogin`: a login response's `sso_token` is appended to the post-login landing URL (`url.searchParams.set('sso_token', response.sso_token); window.location=url`) — i.e. a token rides the post-auth redirect.
  - `recon/deep-recon-2026-12-12/analysis/RESULT-round1.json:1385-1388` — scout gap: param renamed `redirect=`→`redirect_to=`, authorize-URL building moved server-side, server-side validation never observed.

## Identity / precondition
- Rung 1 (first hop + error-callback): **logged out**, no Discord account needed. Pure GET observing the 302 `Location`.
- Rung 2+ (full chain): operator + a **controlled Discord account** (A's or a throwaway) to complete the real Discord OAuth once. Controlled accounts only.

## Hypothesis
The sibling refuted the **old** `redirect=` param on this route (hardcoded Discord `redirect_uri`; IG-side `redirect=b:<b64>` host-allowlisted — `~/Targets/instant-gaming.com/runsheet-discord-surface-2026-08-02.md:313-325`). The param was then **renamed to `redirect_to`** and the Discord authorize URL is now built server-side. Renamed params are a classic allowlist-regression point: the host allowlist that covered `redirect=` may not cover `redirect_to`. If `redirect_to` is honored off-host at the **post-callback landing** (the hop that runs *after* the browser is already an authenticated IG session), the authenticated user lands on an attacker host — and per `handleSuccessfullLogin`, a login flow appends `sso_token` to that landing URL, so the attacker host receives a valid `sso_token` in the URL/Referer → consume at news (OAUT-03) → ATO.

## Exact single variable
`redirect_to` value: in-site baseline → attacker-controlled off-host origin (one variant per rung).

## Baseline (operator pastes in Chrome console on www, reads Location in Network panel)
```js
// BASELINE — in-site redirect_to; expect first hop 302 to discord.com, redirect_to stashed for post-callback
fetch("https://www.instant-gaming.com/user/connect/discord?context=register&guest=1&redirect_to="
  + encodeURIComponent("https://www.instant-gaming.com/en/"),
  {credentials:'include', redirect:'manual'})
  .then(r=>console.log('OAUT-01 baseline type', r.type, 'status', r.status));
// Oracle = the 302 Location header (read in DevTools Network). Record: does it go to discord.com, and does the
// Discord authorize URL carry redirect_to inside redirect_uri= or state=?
```

## Modified / confirm (single variable = redirect_to)
```js
// CONFIRM A — off-host on the ERROR-callback path (Discord sends ?error=access_denied on deny; many apps still
// honor redirect_to on the error branch WITHOUT a valid code → logged-out-testable open redirect)
fetch("https://www.instant-gaming.com/user/connect/discord?context=register&guest=1&error=access_denied&redirect_to="
  + encodeURIComponent("https://attacker.example/UNIQ01"),
  {credentials:'include', redirect:'manual'})
  .then(r=>console.log('OAUT-01 confirmA type', r.type, 'status', r.status));
```
```js
// CONFIRM B — scheme-relative + userinfo + backslash variants (one at a time), same route
["//attacker.example/UNIQ01",
 "https://www.instant-gaming.com@attacker.example/UNIQ01",
 "https://www.instant-gaming.com\\@attacker.example/UNIQ01",
 "https://www.instant-gaming.com.attacker.example/UNIQ01"].forEach((v,i)=>
 fetch("https://www.instant-gaming.com/user/connect/discord?context=register&guest=1&error=access_denied&redirect_to="
   + encodeURIComponent(v), {credentials:'include', redirect:'manual'})
   .then(r=>console.log('OAUT-01 confirmB'+i, r.type, r.status)));
```

## Oracle (per `methodology/VALIDATORS.md` open-redirect)
- **Rung 1 oracle:** the 302 `Location` response header (DevTools Network, fresh connection) carries the attacker-controlled **external** origin (`attacker.example`), instead of being stripped/coerced to a bare `instant-gaming.com` origin. A stripped/coerced value = REFUTED on that variant.
- Also record whether `redirect_to` is reflected into the Discord authorize URL's `redirect_uri=` (→ Discord-side code delivery) or only into `state=`.

## Escalation ladder
- **Rung 1 (logged out):** fire CONFIRM A/B. Oracle: off-host `Location`. Stop-if every variant coerced/stripped (→ REFUTED, record which rejection: strip vs coerce vs 400).
- **Rung 2 (operator + controlled Discord):** complete the *real* Discord OAuth once with `redirect_to=https://attacker.example/UNIQ01`. Oracle: the authenticated post-callback 302 lands on `attacker.example`, AND inspect the landing URL/Referer for an `sso_token` or any IG session material. Stop-if landing is coerced to IG origin.
- **Rung 3 (chain, only if Rung 2 leaks an sso_token):** feed the leaked `sso_token` to OAUT-03 (news consume) in a clean jar; identity oracle shows the victim's account → pre-auth token-theft ATO. Stop at ONE identity-crossover read, redact, log out.

## Why this is NOT dead ground
- Refuted lanes were `/en/?redirect=`, `/en/create-an-account/?redirect=`, auth-host `redirect=/redirectTo=`, news consume `redirect=` — all with the param names `redirect/redirect_url/return/returnUrl/url/next/continue/redirectTo/b:base64` (notes.md:401, 322, 314, 328-335). **None** was `redirect_to` (snake_case) on `/user/connect/discord`.
- notes.md:401 (operator, verbatim): "the login-POST-flow `redirect=` and SSO/OAuth callback remain the only unexercised redirect contexts — operator-gated, authed." This lead IS that unexercised context.
- The old `redirect=` refutation (sibling) tested a *different variable name* and predates the server-side-URL-building refactor flagged in RESULT-round1.json:1385. New evidence = the param rename + server-side build.
- `handleSuccessfullLogin` token-append sink is confirmed intact with no host check (notes.md:334); the only reason it was refuted on www is that `after_signup_url` there receives a server-sanitized value — the Discord `redirect_to` post-callback hop is a *different* feed into the same sink pattern and was never tested.

## Score: 7.5  (impact H — token-leak ATO ceiling · exploitability M — needs one Discord OAuth completion · evidence H — JS + scout gap + operator note all point here)
