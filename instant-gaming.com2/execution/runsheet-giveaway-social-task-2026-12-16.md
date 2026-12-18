# Runsheet — giveaway social-task client-trust confirm (followIg)

**Lead:** [[social-task-verification-lead-2026-12-16]]. Giveaway `followIg`/`followPartner` appear **client-trusted** —
no proof of the real social follow. Source: `evidence/giveaway-2026-12-16/giveaway.js` L41 (`followOnSocialNetwork`),
L40 (`totalScore` = Σ points where `isFollowing` = win chance). Ceiling **Medium** (business-logic: forge follows →
max win chance in a live real-prize giveaway with zero actual follows).

**Status:** FIRED 2026-12-16 → **BLOCKED (not refuted), no finding.** One `followIg:discord` on a fresh zero-follow
account (uid 33307873) → `200 {success:false,"You aren't participating in this giveaway"}`; server state unchanged.
`followIg` is participation-gated server-side; the core social-verify question needs a *participating* + *un-followed*
account, and participation needs a confirmed purchase (server-enforced). Lane blocked behind the money gate. See
`evidence/giveaway-social-task-2026-12-16/RESULTS.md`. Original staging notes below for the record.
**Floor:** controlled account only, operator fires, non-destructive (own-account giveaway entry on a throwaway; no PII,
no other user, no money, one decisive fire then stop).

## Preconditions (operator)
1. Giveaway must be LIVE today and the account eligible. URL: `https://www.instant-gaming.com/en/giveaway/christmas`
   (confirm the live path/slug from the giveaway page).
2. Use a **fresh, 0-follow** account so the before/after is clean. Candidate **D** = `gamer-26e8c53` (uid 33301295,
   profile `-c`). Operator logs D in via Chrome (captcha). Do NOT use B (maxed, all isFollowing:true).
3. Account D must be **participating** (press Participate once, or stage `process:participate` below), which mints
   `window.giveaway.participationId`.

## Baseline (read-only, operator-driven browser — Claude reads via network log)
- Load the giveaway page as D. Capture from the server-rendered page JS / init:
  - `window.giveaway.participationId`
  - `window.giveaway.igSocialNetworks` → every `networkName` with `points` and `isFollowing` (expect ALL `false` on D)
  - `window.giveaway.winChanceTotal` (expect = partner-push baseline only, discord/twitter/… not counted)
  - `window.user` usid (via `Mixins.usid` → `getUsid()`), needed for the fire.
- Save the raw page + any `init`/giveaway XHR to `evidence/giveaway-social-task-2026-12-16/baseline/`.

## THE FIRE (one request; operator fires in D's authenticated Chrome, same-origin fetch)
Pick the **highest-point unverified network** — `discord` (1000). Do **NOT** actually follow IG's Discord first.

```js
// Run in the giveaway page's console, D logged in, WITHOUT following discord.
fetch(window.location.href, {
  method: 'POST',
  credentials: 'include',
  headers: {'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8', 'X-Requested-With': 'XMLHttpRequest'},
  body: new URLSearchParams({
    process: 'followIg',
    participationId: String(window.giveaway.participationId),
    networkName: 'discord',
    usid: (window.user && window.user.usid) || ''   // or the value Mixins.usid.getUsid() returns
  })
}).then(r => r.json()).then(j => console.log('FOLLOWIG_RESP', JSON.stringify(j)));
```
Save the response raw to `evidence/giveaway-social-task-2026-12-16/fire/followig-discord.json`.

## ORACLE (decisive — read SERVER state, not the client flag)
The client always flips `isFollowing=true` after the timer regardless, so **ignore the client**. Hard-reload the
giveaway page (or re-fetch the giveaway init) as D and read the **freshly server-rendered**:
- `window.giveaway.igSocialNetworks.discord.isFollowing`
- `window.giveaway.winChanceTotal`

| Observation (server, after reload) | Verdict |
|---|---|
| `discord.isFollowing === true` AND `winChanceTotal` rose by discord's `points` (1000), with **no real follow performed** | **CONFIRMED** — server client-trusts the verb. Business-logic / giveaway-integrity, **Medium**. → `/validate` then `/report`. |
| `discord.isFollowing === false` (server requires real verification, e.g. OAuth/graph check) | **REFUTED** — server-enforced. Log clean negative, close the lead. |
| `data.success:false` on the fire (e.g. "must follow first" / needs a token) | **REFUTED / server-gated.** Capture the message. |

## Escalation (only if CONFIRMED)
1. Enumerate which networks are client-trusted vs verified: repeat once each for `twitter`/`instagram`/`youtube`
   (one fire per network, read server oracle each time). `twitch` has `verify_twitch_follow` w/ a client token →
   expect it is the one verified; confirm the contrast. `followPartner` networks (`partnerPush`) — one representative fire.
2. `participationId` scoping: the fire sends a client-supplied `participationId`. Test whether the server binds it to the
   session (fire with a **non-owned** participationId) — expect server derives from session (helping a victim isn't impact,
   but a scope gap would be worth noting). One probe, then stop.
3. Max-chance PoC for the report: show D reaching full `winChanceTotal` with zero real follows (do NOT spam — the minimum
   set that demonstrates the ceiling, e.g. discord alone already dominates).

## Do NOT
- Brute-force, mass-fire, or enter the giveaway on many accounts (no automated abuse / no business harm).
- Touch other users' participations beyond the single scoping probe.
- Claim anything from the client `isFollowing` flip — server oracle only.
