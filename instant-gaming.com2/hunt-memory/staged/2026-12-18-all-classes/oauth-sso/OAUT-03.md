# OAUT-03 — news SSO consume with a VALID `sso_token`: bearer-vs-bound / replay / TTL / post-auth redirect

- **Class:** oauth-to-account-takeover (cross-app SSO token; card P2.4 code/token binding, P4.1 token redemption)
- **Surface:** `GET https://news.instant-gaming.com/<lang>/api/authentication/login?sso_token=<T>&redirectTo=<b:b64>`
- **Evidence pointer:**
  - `notes.md:310-317` — unauth half REFUTED (garbage token → 302 home, anon session; no CORS; GET-only; `redirect=` ignored pre-valid-token). The **valid-token** rungs T1-proper/T2/T3/**T4**/T5/T6 are explicitly still operator-gated.
  - `recon/news-api-2026-12-10/` + `~/Targets/instant-gaming.com/runsheet-news-sso-2026-12-10.md` (Block C).
  - Mint of the token: `ig-igv2-js-en.js:7341-7347` (`handleSuccessfullLogin` surfaces `response.sso_token`).

## Identity / precondition
- **Operator-gated:** needs ONE valid `sso_token` minted for account **A** (operator captures it from A's web login in Chrome Network — the token is short-lived). Attacker browser/jar = a clean profile or **B**'s jar for the bearer-vs-bound test. Controlled accounts only (A as victim, clean jar / D as attacker).

## Hypothesis
A correctly-built cross-app SSO consume must bind the `sso_token` to: single use, a short TTL, and the browser/session it was minted for. The four open questions (each a distinct flaw):
- **T1-proper:** a valid A token → does it mint a logged-in **news** session at all (confirm the sink works)?
- **T2 replay / single-use:** redeem the same token twice — second redemption still logs in = replayable.
- **T3 TTL:** redeem after 10+ min — still valid = long-lived.
- **T4 bearer-vs-bound (the ATO test):** take A's token, redeem it **in a different browser/jar** (clean or D) — if it mints an A-authenticated news session there, the token is a bearer not bound to the minting session → anyone who captures/leaks an A token (e.g. via OAUT-01's redirect leak) takes over A on news.
- **T5/T6 post-auth redirect:** with a *valid* token, does `redirectTo=`/`redirect=` now honor an off-host target (it is ignored pre-valid-token per notes:314) → token-in-URL/Referer leak.

## Exact single variable
Per rung, exactly one changes: {same token fired twice} (T2) · {elapsed time} (T3) · {the jar/browser the valid token is redeemed in} (T4) · {redirectTo target} (T5).

## Baseline + requests
```js
// T1-proper — operator pastes A's freshly captured sso_token. Fire in a CLEAN news jar.
fetch("https://news.instant-gaming.com/en/api/authentication/login?sso_token={{A_SSO_TOKEN}}",
  {credentials:'include', redirect:'manual'})
  .then(r=>console.log('OAUT-03 T1', r.type, r.status));
// Then, in that jar, confirm identity:
fetch("https://news.instant-gaming.com/en/api/init", {credentials:'include'})
  .then(r=>r.json()).then(j=>console.log('OAUT-03 T1 identity', j.user||j.user_permissions));
```
```js
// T4 (ATO) — SAME {{A_SSO_TOKEN}} redeemed in a SECOND clean jar (attacker). Single variable = the jar.
fetch("https://news.instant-gaming.com/en/api/authentication/login?sso_token={{A_SSO_TOKEN}}",
  {credentials:'include', redirect:'manual'})
  .then(r=>console.log('OAUT-03 T4', r.type, r.status));
// identity check in the attacker jar — does it show A?
fetch("https://news.instant-gaming.com/en/api/init", {credentials:'include'})
  .then(r=>r.json()).then(j=>console.log('OAUT-03 T4 identity', j.user));
```
```js
// T5 — valid token + off-host redirectTo (b:base64). Single variable = redirectTo.
fetch("https://news.instant-gaming.com/en/api/authentication/login?sso_token={{A_SSO_TOKEN}}&redirectTo="
  + "b:" + btoa("https://attacker.example/UNIQ03"),
  {credentials:'include', redirect:'manual'})
  .then(r=>console.log('OAUT-03 T5', r.type, r.status)); // read Location in Network
```

## Oracle (per VALIDATORS.md oauth)
- **T4 (headline):** A's token redeemed in a clean attacker jar yields a response/`/api/init` identifying **account A** that the attacker jar could not reach from a logged-out baseline — with the logged-out negative control denied. That is the token-theft ATO signal.
- **T2:** second redemption of the same token still logs in. **T3:** redemption after TTL still logs in. **T5:** 302 `Location` carries `attacker.example` (off-host) → token-leak vector.
- Not-vulnerable: token bound to minting session (T4 denied), single-use (T2 denied), short TTL (T3 denied), redirectTo stripped (T5).

## Escalation ladder
1. **T1-proper** — confirm the sink mints a news session (abort lane if not). 
2. **T4** — bearer-vs-bound in a clean jar. Oracle = A identity in attacker jar. Stop at ONE identity read (redact). This is the ceiling: combined with OAUT-01's redirect leak, a captured A token = remote ATO.
3. **T2/T3/T5** — characterize replay/TTL/redirect to set the real severity (one-time+short-TTL+bound would drop T4's reach).

## Why this is NOT dead ground
- Only the **unauth** half was fired (notes:314 — garbage token). The valid-token rungs have **never** been touched (notes:317 lists them as operator-gated). New evidence required to re-fire = none; this ground was never fired, only staged.
- This is the scout's #1 least-tested reachable surface (00-DEADGROUND.md:174).

## Score: 8.0  (impact H — cross-app ATO if token is a bearer · exploitability M — operator must capture one live A token · evidence H — sink + mint + open-rung list all documented)
