# Overnight autonomous hunt — 2026-12-16 (~03:00–04:10 UTC)

Account B (`ladnnin`, funded partner) via Chrome; in-floor, controlled-account, benign; **no tickets created, no money/payout touched, no PII dumped**.

## Bottom line
**0 confirmed new vulns.** This target is hardened and heavily pre-tested; nearly every surface probed tonight was already refuted or is server-enforced. I did **not** fabricate anything to hit a number. What I *did* produce: solid new refutations, a complete upload-surface map, and **one strong, concrete, code-evidenced business-logic lead that is blocked on a fresh account I cannot log into.**

## The one real lead worth your action
**Client-trusted social-task verification → giveaway win-chance manipulation** (Medium) + profile achievement forgery (Low).
- `followOnSocialNetwork` (giveaway.js) POSTs `process=followIg`/`followPartner` with only `{networkName, participationId, usid}` — **no proof you followed** — then opens the social link and flips `isFollowing=true` on a random 4–13s client timer. `totalScore = Σ network.points for isFollowing` **is the giveaway win chance** (discord 1000, twitter 250, instagram 250, twitch 100, youtube 100).
- The profile `*_achievement` verbs (facebook/twitter/youtube/instagram/discord, user_profile.js L277–324) are the same: click just `window.open()`s the page then POSTs the bare verb, no proof.
- **If the server grants credit on the bare verb, you can inflate your win chance in the live Steam-Machine giveaway without following anything.**
- **Why unverified:** account B is maxed — all 5 networks already `isFollowing:true`, no unfollow path. Proving the unearned→earned forgery needs a **fresh account (D, 0 follows)**; D has no stored password and signup/login has reCAPTCHA, which I cannot do. **One operator action (log me into D, or provision a fresh throwaway) unlocks a clean PoC.**

## New refutations / characterizations tonight
- **Ticket-cap bypass → REFUTED.** The "3 conversations in progress" cap is **server-enforced**: a direct `POST /en/support/` while at cap returns the at-cap page, creates no ticket, and the cap check runs before field validation. (Two probes fired, 0 tickets created.)
- **Upload surface fully mapped.** Only two authed file inputs on www: avatar (`name=avatar` → `POST /en/settings/`; **server validates + re-encodes to JPG**, strong anti-polyglot) and support attachment (`#ig-attachment`; **no client-side type filter — size only**, but gated behind the ticket cap so unreachable without creating a ticket). Reviews have no upload.
- **store.js L1 search reflection → REFUTED** (query reflects HTML-encoded, `&lt;u&gt;`).
- **CR-01 `?currency=` CRLF → REFUTED** (no header/redirect injection).
- **T-0005 Wizaly (tk.) → remediated** (patched build; `@js:` input route closed; CF WAFs it). Watch item only.
- **Partner banner loader → not an IG vuln** (static data; partner-controlled input is self-XSS on their own page).
- **news.instant-gaming.com (Nuxt)** v-html sinks (comment nickname, article/review body) are real but **input-sanitized** (nickname `strip_tags`) or **editorial CMS**; comment IDOR (delete/vote/report by `commentId`) is plausible but needs account D to post comments.

## Re-confirmed dead ground (did NOT re-fire)
partner `switchPartner`/`fetchMoreSales`/`downloadPartnerInvoice` BOLA; TCPDF invoice injection; `edit_user_data` field mass-assign/SQLi (allowlisted); `update_status` SQLi; nickname/`ea_app` social-link XSS; **T-0017 passkey origin-suffix** (already CONFIRMED×2 but **Low** — chain to ATO blocked on a missing JS primitive on any `*.instant-gaming.com` origin; re-verified `rp.id=instant-gaming.com` apex).

## The high-value path that stays blocked
The confirmed T-0017 (passkey assertions with `origin=https://news.instant-gaming.com` are accepted by the main app) becomes a **one-click passkey ATO (High/Crit)** the moment a JS-execution primitive exists on **any** `*.instant-gaming.com` origin. Tonight's news review did not find one (sinks input-sanitized/editorial); tk is patched. This remains the single biggest prize if a subdomain XSS/takeover is ever found.

## What needs you (operator-gated)
1. **Log me into / provision fresh account D** → confirm the social-follow / achievement forgery (clean unearned→earned PoC) and the news comment IDOR.
2. Everything else autonomous is exhausted without that.
