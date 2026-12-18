# OAUT-06 — Twitch implicit-flow callback `/tools/twitch_oauth_callback.php`: token-in-fragment handling (reflection / open-redirect / XSS)

- **Class:** oauth-to-account-takeover (implicit flow, `response_type=token`) / open-redirect / reflected-XSS
- **Surface:** `GET https://www.instant-gaming.com/tools/twitch_oauth_callback.php` (Twitch OAuth `redirect_uri`; implicit flow → access_token in URL fragment)
- **Evidence pointer:**
  - `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-user_profile.js:185-196` — `login_with_twitch`: `response_type:'token'`, `client_id:'4gqjaizyhlijnkr34dfefm8dvko02f'`, `redirect_uri: <proto>//<host>/tools/twitch_oauth_callback.php`, scope `user:edit:follows user:read:follows user:read:subscriptions`.
  - `ig-igv2-js-en-userFriends.js:242-247` — same flow on the friends page.
  - Loaded via `$.oauthpopup` (popup window reads the fragment and calls `check_twitch_achievement`).

## Identity / precondition
- Logged-out reachable for the page itself (it is a static `.php` callback). Full flow (real Twitch token) = operator + a controlled Twitch account. The page-characterization rung needs no Twitch token.

## Hypothesis
`/tools/twitch_oauth_callback.php` has never been characterized (not in any recon artifact on disk). As an implicit-flow callback it receives a Twitch `access_token` in the URL fragment. Two things worth one request each: (a) does the page reflect any query/fragment value into its HTML (reflected XSS, which would run on the www origin and could read same-origin state / chain to T-0017 passkey or to the Wizaly sink)? (b) does it contain a client-side redirect (`location.href = ...`) off a param, i.e. an open redirect that could forward the Twitch token to an attacker? The Twitch token itself is low value (follow/subscription scopes on the user's own Twitch), so the real prize is only an XSS/redirect primitive on the www origin.

## Exact single variable
A reflected marker in a query param (and in the fragment) on the callback URL.

## Baseline + requests
```js
// CHARACTERIZE — fetch the raw page body; look for how it parses location.hash / query and whether it echoes input.
fetch("https://www.instant-gaming.com/tools/twitch_oauth_callback.php", {credentials:'include'})
  .then(r=>r.text()).then(t=>console.log('OAUT-06 body', t.slice(0,4000)));
```
```js
// CONFIRM A — reflected marker in a query param (benign DOM marker, never alert/confirm/prompt)
fetch("https://www.instant-gaming.com/tools/twitch_oauth_callback.php?x=IGQA_MARKER_7f3",
  {credentials:'include'}).then(r=>r.text())
  .then(t=>console.log('OAUT-06 reflect', t.includes('IGQA_MARKER_7f3') ? 'REFLECTED' : 'not reflected'));
```
```
# CONFIRM B (operator, browser nav — fragment is not sent to the server, must be observed client-side):
#   open  https://www.instant-gaming.com/tools/twitch_oauth_callback.php#access_token=IGQA_MARKER&state=IGQA_MARKER
#   watch the DOM/console: does the page write the fragment into innerHTML / a redirect / window.opener.postMessage
#   to a non-www target? Record the sink.
```

## Oracle
- **XSS (susceptible):** the marker from a query/fragment value is written into an HTML/script sink and a benign DOM marker (`window.__igqa=1` / `console.log`) executes on `www.instant-gaming.com`. **Not vulnerable:** marker entity-encoded or not written to any sink.
- **Open redirect (susceptible):** a param value drives `location.href`/`location.replace`/`window.open` to an attacker origin (off-www). 
- **Token forwarding (susceptible):** the page sends the Twitch token via `postMessage`/redirect to a target other than the www opener.

## Escalation ladder
1. **Characterize + Confirm A** (logged out) — body + query reflection. Stop-if no reflection and the page is a thin fragment-only consumer → go to rung 2.
2. **Confirm B** (operator browser) — fragment sink behavior. Oracle = DOM marker executes OR off-www redirect/postMessage. Stop at the marker.
3. **Chain (only if www-origin XSS lands):** this is a JS-execution primitive on `*.instant-gaming.com` → it unblocks the **T-0017** passkey-ATO chain (rung 3, currently BLOCKED for lack of any subdomain/www JS primitive — see `T-0017` Live results 2026-12-13). Note and hand off; do not weaponize beyond the marker.

## Why this is NOT dead ground
- `/tools/twitch_oauth_callback.php` appears in **no** recon/evidence artifact — never fetched, never characterized. The www reflected/DOM XSS refutations (00-DEADGROUND.md §C) covered `/en/search/`, 404/homepage, settings fields — not this `/tools/` callback page.
- If an XSS lands, it is the missing delivery primitive for the otherwise-blocked T-0017 passkey ATO — raising a Low finding to a chain.

## Score: 4.0  (impact L-M alone — Twitch token is self-scoped; M+ only if it yields www-origin XSS feeding T-0017 · exploitability M · evidence L — uncharacterized page, hypothesis from flow shape)
