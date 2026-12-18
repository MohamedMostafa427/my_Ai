# CG-04: `getUserGames` AJAX pager ignores the owner's `hide_games` privacy flag

**Status:** STAGED (desk). Operator fires. Never fired (privacy arm).
**Endpoint:** `POST https://www.instant-gaming.com/en/user/{VICTIM_HANDLE}` form `process=getUserGames&page=<n>&usid=<ig-usid>` → `{success, html, hasMore}`
**Evidence (desk):**
- `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-user_profile.js` L16-44. `#ig-profile-games-more` posts `getUserGames` to `window.location.pathname` with `page: page+1` (the client starts at 2, page 1 is SSR) and appends `response.html` into `#ig-profile-section-games`. Same verb in userFriends.js L82.
- Privacy toggle `hide_games` ("show my games on my public profile"): settings HTML `www.instant-gaming.com_en_settings_.ca25f0383ce2.html` L4797-4802. Checked = show = value 0, unchecked = hide = value 1.
- Never fired: memory deep-recon-js-2026-12-12 ("staged-unfired: getUserGames vs hide_games"). journal L103 logs only GG-01 (page = LIMIT/OFFSET, injection lane, a different variable). Universe.tsv L51 UNTESTED-reachable.
- Same pattern as friend-system FS-01 (getFriends vs hide_friends). Run them independently; their results do not transfer.

**Hypothesis:** the SSR profile honours `hide_games`, but the paginated verb is a separate code path keyed only on the URL profile. It returns the hidden game library to any viewer.
**Attacker capability:** any logged-in account (R1), possibly anonymous (R2), and the victim's handle.
**Single variable:** the victim's server-side `hide_games` (0 → 1). The attacker's request bytes are identical between baseline and confirm.
**Ceiling if true (hypothesis):** privacy-control bypass that discloses a hidden purchase/game library. The validator sets the band.

## Choose the victim (STEP 0, read-only)
- **Preferred victim = A** if A's public profile shows ≥ 1 game tile. In A's tab open `/en/user/gamer-e92adsdef4` and check `document.querySelectorAll('#ig-profile-section-games > *').length`. A's orders 190338557/592 may be unpaid/refused (payment lane), so A may own none.
- **Fallback victim = B (`ladnnin`)** only with explicit operator OK. B owns games. The only B action is the one reversible `hide_games` toggle via B's own settings UI and its restore. No other B state is touched. The task brief accepted this.
- Attacker/viewer = **D**.
- Do not run while friend-system FS-04 R2 is mid-flight if A is the victim (FS-04 R2 also flips A's `hide_games`).
- Record the victim's current `hide_games` from the victim's `/en/settings/` (screenshot). This is the restore value.

## Baseline (games visible), D's tab on the victim profile
1. Victim `/en/settings/`: make sure "show my games" is **checked** (hide_games=0). If it was already unchecked, note it and check it. It is restored at the end anyway.
2. D's tab → open `/en/user/<victim>` by hand. Save the SSR HTML. Note the game tiles in `#ig-profile-section-games` and whether `#ig-profile-games-more` exists.
3. Paste the helper (00-run-order.md) and fire:
```js
await igPost(location.pathname, { process: 'getUserGames', page: '1' }, 'CG04-BASE-p1');
await igPost(location.pathname, { process: 'getUserGames', page: '2' }, 'CG04-BASE-p2');
```
Expect `success:true` with game-tile HTML on at least one of them. Record which page returns tiles. If NEITHER returns tiles while the SSR shows games, STOP and log `blocked` (pager not reachable this way). There is no oracle, so do not proceed.

## Confirm (single variable: victim hide_games 0 → 1)
4. Victim tab → `/en/settings/` → **uncheck** "show my games" (UI fires `update_profile_settings hide_games value=1`). Screenshot.
5. D's tab → reload the victim profile. Save the SSR HTML. **Control:** the games section is gone/empty. If it still shows, the setting did not apply. STOP.
6. Fire the byte-identical request(s) that returned tiles at baseline:
```js
await igPost(location.pathname, { process: 'getUserGames', page: '1' }, 'CG04-R1-hidden-p1');
await igPost(location.pathname, { process: 'getUserGames', page: '2' }, 'CG04-R1-hidden-p2');
```

### Oracle
- **Vulnerable:** step 6 returns `success:true` with game tiles (same product names/ids as baseline) while the step-5 SSR hides the section.
- **Not vulnerable:** `success:false`, empty `html`, or a privacy message.
- **Stop if:** R1 fires → R2 once, then restore. Fails → restore, log `refuted`.

## Ladder
| rung | who | single change vs R1 | oracle | stop_if |
|---|---|---|---|---|
| R1 | D (logged-in stranger) | (step 6) | hidden tiles returned | fires → R2; fails → On block |
| R2 | logged-out incognito window (human solves CF) on the victim profile | same request. If there is no `ig-usid` meta logged-out, record that and stop (unauth unreachable) | hidden tiles returned anonymously | either → stop |

Read-only. One victim. No page sweeps beyond the 1-2 already used.

## On block (next single-variable experiment)
- **Likely control:** the verb checks `hide_games` (correct), or only returns data for owner/friends.
- **Next experiment (one):** the friend-viewer variant (only if A/D are already friends from the friend-system lane and A is the victim). D fires the same request while hide_games=1. This answers whether "hidden" means hidden from strangers only. Low value. Do not fuzz `page` (GG-01 belongs to the injection lane).

## Restore
- Victim tab → `/en/settings/` → set "show my games" back to the STEP-0 value. Reload and screenshot.
- D reloads the victim profile. SSR matches the STEP-0 snapshot.

## Evidence to save
`evidence/census-gap-<date>/CG-04/`: D-tab HAR (baseline, R1, R2), victim settings screenshots (STEP 0 / hidden / restored), both SSR snapshots, console output. If B is the victim, redact any B order/PII in the HTML and keep only product tile names as proof.
