# CG-02: `update_profile_settings` writes to the profile in the URL, not the session user

**Status:** STAGED (desk). Operator fires. The path-user variable has never been probed in com2 or the sibling.
**Endpoint:** `POST https://www.instant-gaming.com/en/user/{VICTIM_HANDLE}` form `process=update_profile_settings&setting=hide_reviews&value=<0|1>&usid=<ig-usid>`
**Evidence (desk):**
- `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-user_profile.js` L135-154: on the **profile page** the toggle posts to `window.location.href`, i.e. `/en/user/<handle>`, not `/en/settings/`. Also userFriends.js L195. `ig-igv2-js-en-account.js` L365-375 is the `/en/settings/` twin.
- So the verb is dispatched by the **user-profile controller**, which already resolves a profile user from the path (getUserGames/getFriends/toggle_feedback_ban rely on that). Using `$profileUser` instead of `$sessionUser` is a plausible slip.
- Toggle semantics: settings HTML `www.instant-gaming.com_en_settings_.ca25f0383ce2.html` L4797-4838. Checkbox **checked = show = value 0**, unchecked = hide = value 1. Names: hide_friends, hide_games, disable_requests, hide_reviews, hide_wishlist.
- Dead ground (does not cover this variable): the key-allowlist mass-assign was REFUTED (journal L7, notes.md L154), always on the session user's own page. `change_rname` + injected `user_id` was session-scoped (notes.md L155). That is a strong prior for session scoping, but a different controller/verb. Sibling `runsheet-hypothesis-ledger-2026-09-28.md` H3 is staged and unfired.

**Hypothesis:** when `update_profile_settings` arrives at `/en/user/<victim>`, the handler writes the setting for the path user. Any logged-in user could then flip another user's privacy flags.
**Attacker capability:** any logged-in account and the victim's handle.
**Single variable:** the path handle (D's own profile → A's profile). Body bytes are identical.
**Ceiling if true (hypothesis):** cross-account write to privacy preferences (forced exposure of hidden reviews/games/wishlist). The validator sets the band.
**Lane hygiene:** uses `hide_reviews` (R1) and `hide_wishlist` (R2 only). It avoids `hide_friends`/`disable_requests` (friend-system lane) and `hide_games` (CG-04, FS-04).

## STEP 0: record initial state (read-only)
1. A's tab → `/en/settings/` → screenshot the Privacy block. Record A `hide_reviews` and `hide_wishlist` (checked=0 / unchecked=1).
2. D's tab → `/en/settings/` → record D's same two flags.

## Setup (owner-legit, reversible)
3. A's tab → `/en/settings/` → **uncheck** "show my reviews" (the UI fires `hide_reviews value=1`). A is now hidden.
4. D's tab → `/en/settings/` → **uncheck** "show my reviews" as well (D `hide_reviews=1`). Both start at 1, so whichever account flips to 0 shows where the write landed.
5. Re-read both settings pages. Both are unchecked. Screenshot.

## Baseline (owner, own profile path): proves the path variant works for the legit owner
6. D's tab → open D's own profile `/en/user/gamer-26e8c53` by hand. Paste the helper. Fire:
```js
await igPost(location.pathname, { process: 'update_profile_settings', setting: 'hide_reviews', value: '1' }, 'CG02-BASE-own');
```
(value=1 = no change from the step-4 state, so this is a no-op write that captures the response shape, e.g. `{success:true}`.)

## Confirm (single variable: path = A's profile)
7. D's tab → open A's profile `/en/user/gamer-e92adsdef4` by hand (human solves any CF challenge). Fire:
```js
await igPost(location.pathname, { process: 'update_profile_settings', setting: 'hide_reviews', value: '0' }, 'CG02-R1-foreign');
```
8. Read-back (authoritative, server-rendered): A's tab → reload `/en/settings/` → is "show my reviews" now **checked** (A=0)? D's tab → reload `/en/settings/` → D's state?

### Oracle
- **Vulnerable:** A's `hide_reviews` flipped 1→0 while D's stays 1. Corroborate by loading A's public profile in D's tab and seeing the reviews section now rendered where step-3 state hid it.
- **Not vulnerable (session-scoped):** D flipped to 0 and A is unchanged. Or the response is `success:false`/error and neither changed.
- Do not trust the `success` field alone (sibling lesson #11). Only the settings read-back counts.
- **Stop if:** the oracle fires → R2 once, then restore. If it fails → restore, log `refuted`.

## Ladder
| rung | who / where | single change vs R1 | oracle | stop_if |
|---|---|---|---|---|
| R1 | D on A's profile | (above) | A's hide_reviews 1→0, D unchanged | fires → R2; fails → restore + On block |
| R2 | D on A's profile | `setting: 'hide_wishlist', value: '0'` (A pre-set to 1 like step 3) | A's hide_wishlist 1→0 | either → restore, stop |

R2 only shows the pattern covers a second privacy key (one object per sibling). No other keys, no other victims.

## On block (next single-variable experiment)
- **Likely control:** the handler uses the session user (as change_rname does). That gives a clean refutation.
- **Ambiguous case:** if R1 returns an HTML page or a different error than the baseline (verb not dispatched for non-owners), run ONE variant: D posts the same body to **A's profile URL with `?` stripped / trailing slash toggled**, matching whatever form the baseline URL used. If still not dispatched, log `blocked-by-control` (owner-gated route) and stop.

## Restore
- A's tab → `/en/settings/` → set `hide_reviews` (and `hide_wishlist` if R2 ran) back to STEP-0 values via the UI.
- D's tab → `/en/settings/` → set D's flags back to STEP-0 values.
- Re-read both settings pages, screenshot.

## Evidence to save
`evidence/census-gap-<date>/CG-02/`: D-tab HAR (baseline, R1, R2), A and D settings screenshots at STEP 0 / after setup / after R1 / after restore, A's public profile SSR before/after. Redact cookies/usid.
