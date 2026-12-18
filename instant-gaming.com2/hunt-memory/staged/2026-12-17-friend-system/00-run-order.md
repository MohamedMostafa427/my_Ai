# friend-system lane: run order and shared setup (STAGED, operator fires every request)

Staged 2026-12-17/18 at the desk. Nothing here has been sent. Severity is never set here; the validator decides.

## Sources (desk evidence)
- `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-user_profile.js` L45-131 (getFriends / add_friend / confirm_friend / remove_friend)
- `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-userFriends.js` L1-64 (confirm_friend / refuse_friend with `friend=<uid>`, posted to the button `href`)
- `recon/authed-crawl-2026-12-15/out-20261215T121827Z/bodies/html/www.instant-gaming.com_en_settings_.ca25f0383ce2.html` L4779-4846: the Privacy block. Toggle names: `hide_friends`, `hide_games`, `disable_requests`, `hide_reviews`, `hide_wishlist`.
- `evidence/upload-func-capture-2026-12-16/account.js` L15: on `/en/settings/` a toggle change POSTs `process=update_profile_settings&setting=<name>&value=<checked?0:1>&usid`. So **value=1 = hide / disable** and value=0 = show / allow.
- Archived `user_profile` 2022 (`recon/deep-recon-2026-12-14/archive-js/beautified/min-ig-igv1-js__...20220322064803.js.beaut.js` L4039-4070): the older getFriends response carried `achievements_pts`, so the response schema has drifted at least once (relevant to FS-04).
- journal.jsonl L103 (2026-12-16): the friend-system handlers are **UNREACHED** (never fired). Nothing here was refuted, so there is no dead ground to re-fire.

## Excluded (dead ground, do not restage)
- getFriends nickname attribute/HTML sink: OVERSTATED (nickname is strip_tags'd server-side, f23; journal L58, notes.md L52-53).
- `update_profile_settings` mass-assign: REFUTED (strict allowlist, journal L7). It is used here only with the legit toggle names, as setup.
- CSRF on www verbs: REFUTED (usid enforced, csrf_error; authed-crawl memory).
- getUserGames / hide_games belongs to the verb-universe lane (universe.tsv L51), not this lane. It uses the same oracle pattern as FS-01; see the note in FS-01.

## Identities (scope.md, 2026-12-15)
| label | handle (profile URL) | uid | Chrome profile | role in this lane |
|---|---|---|---|---|
| A | `/en/user/gamer-e92adsdef4` | 33296479 | `.crawl-chrome-profile` | attacker / requester |
| D | `/en/user/gamer-26e8c53` | 33301295 | `.crawl-chrome-profile-c` | victim (privacy toggles flipped here) |
| B | `/en/user/ladnnin` | 29394237 | `-b` | **READ-ONLY stranger viewer only** (getFriends reads). Never add/confirm/remove from B. |
| E | (not yet an IG account) | — | — | third party, needed only for FS-03 R4 (unfired precondition) |

NOTE: `.claude/skills/ig-authed-preflight/SKILL.md` step 2 still lists the retired identities gamer-10288f3 / gamer-32b736d. Use the table above (scope.md is newer). Before each rung, check the header "My account" name against the label.

## Transport / floor
- `/en/user/*` gets a CF managed challenge under CDP automation (authed-crawl memory). The operator browses each account's **own Chrome profile by hand**, and a human solves any challenge. Never script around it.
- PHPSESSID is CF-client-IP-bound. Fire from the session's own tab with in-page `fetch(..., {credentials:'include'})`. Burp is dropped (browser-burp-routing memory). Evidence comes from the DevTools Network tab: export a HAR per rung.
- live.json defines no `required_request_header` and no `poc_limits` block. The scope.md hard limits apply: no privacy violation beyond own accounts, manual, low volume.
- Every relationship created here is between A and D only (both throwaways), and each runsheet ends with a restore.
- **Delete-like verbs** (`remove_friend`, `refuse_friend`) are used ONLY as the legitimate owner's own UI cleanup of an artifact this lane created. Cross-user removal is recorded as an unfired precondition, never staged as a fire.

## Shared console helper (paste once per tab)
```js
// IG friend-lane helper. Paste in the DevTools console of the NAMED account's tab, on the page the rung says.
async function igPost(path, fields, tag) {
  const usid = document.querySelector('meta[name=ig-usid]')?.content;
  if (!usid) throw new Error('no ig-usid meta (logged out or not an IG page)');
  const body = new URLSearchParams({ ...fields, usid });
  const r = await fetch(path, {
    method: 'POST', credentials: 'include',
    headers: { 'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8', 'X-Requested-With': 'XMLHttpRequest' },
    body
  });
  const t = await r.text();
  console.log(`[${tag}] status=${r.status} ct=${r.headers.get('content-type')} len=${t.length}`);
  console.log(t.slice(0, 4000));
  return t;
}
```
(The `X-Requested-With` header and form encoding match what jQuery `$.ajax` sends from the real UI, so the only variable is the one each rung names.)

## Recommended run order (state flows from one runsheet to the next)
| # | runsheet | starting state | leaves state |
|---|---|---|---|
| 0 | this file, STEP 0 below | unknown | initial toggles + friend lists recorded |
| 1 | FS-02 R1 (confirm with NO pending request) | A,D strangers | strangers (or friendship to restore) |
| 2 | FS-05 (add_friend vs disable_requests) | strangers, D disable_requests=1 | pending A→D (whether through the bypass or the legit fallback) |
| 3 | FS-04 R3 (pending-request leak via getFriends) | pending A→D | unchanged |
| 4 | FS-02 R2/R3 (requester self-confirm) | pending A→D | friends (via bug or legit D confirm) |
| 5 | FS-01 + FS-04 R1/R2 (privacy bypass + over-fetch) | A↔D friends | friends, D hide_friends restored |
| 6 | FS-03 (pollution / actor forgery) | A,D state as each rung states | restored |
| 7 | global restore (below) | — | initial |

### STEP 0: record the initial state (read-only)
1. D's tab → `/en/settings/` → screenshot the Privacy block. Record the initial `hide_friends`, `disable_requests` and `hide_games` (checked = 0, unchecked = 1).
2. Do the same for A.
3. D's tab → `/en/friends/` → **save the full HTML** (DevTools → Elements → copy outerHTML, or a HAR) to `evidence/friend-system-<date>/D-friends-initial.html`. This page has never been captured. It pins the real `href` and `data-friend-user-id` shape of the confirm/refuse buttons, so the baseline rungs use the exact legit shape.
4. A's tab → `/en/friends/` → save the HTML the same way.
5. B's tab → `/en/user/gamer-26e8c53` → save the SSR HTML (records what a stranger sees of D by default, including whether a friends section or `#ig-profile-friends-more` exists).

### Global restore (step 7)
- If A↔D are friends: D's tab → `/en/friends/` → the normal "remove" UI on A (own-relationship cleanup). Confirm that both `/en/friends/` pages no longer list each other.
- If a request is pending: D refuses it through the UI, or A cancels it from D's profile button.
- D and A → `/en/settings/` → set each toggle back to its STEP-0 value through the UI.
- Final read: B fetches D's profile and diffs it against the STEP-0 SSR HTML (the friends section should match the initial state).
