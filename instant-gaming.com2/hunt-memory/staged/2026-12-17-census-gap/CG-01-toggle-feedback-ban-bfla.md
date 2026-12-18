# CG-01: `toggle_feedback_ban` moderator verb reachable by a non-staff session (BFLA)

**Status:** REFUTED 2026-12-17T22:35Z — `{"success":false,"error":"You are not authorized to perform this action."}` from non-staff gamer-d0524d0 on own profile. Evidence: evidence/census-gap-2026-12-18/CG-01/RESULTS.md. Do not re-fire.
**Endpoint:** `POST https://www.instant-gaming.com/en/user/{VICTIM_HANDLE}` form `process=toggle_feedback_ban&usid=<ig-usid>`. There is NO target id in the body: the victim is the profile in the URL path.
**Evidence (desk):**
- `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-user_profile.js` L325-362. A `.profile-feedback-ban` button sends `{process:'toggle_feedback_ban',usid}` to `window.location.href` and reads `{success,is_banned,error}`. The confirm text reads "ban %s from posting any feedback on the site ... This action can be reverted from the BO", i.e. a moderator action shipped in the public profile bundle. Also in userFriends.js L398 and userAchievements.js (crawl 2026-12-15).
- Never fired: `recon/wstg-gap-audit-2026-12-15/AUDIT.md` CONF-05 / plan #9 (journal L91 "operator-gated"); sibling `bb-system-state-model-2026-12-03.json` SEED-5 "UNFIRED"; sibling `recon/prioritization-2026-10-16.md:76` "verb proven in JS, zero server evidence".
- Nearest dead ground: sibling f01, where `delete_feedback_admin`/`delete_review_admin` DO enforce staff authz server-side. Different verb and newer code, so that refutation does not transfer. It is a strong prior that the check exists.

**Hypothesis:** the handler resolves the victim from the path and flips the feedback-ban flag without checking that the session holds a staff role. Any logged-in user could then ban any user from posting feedback.
**Attacker capability:** any logged-in customer account and the victim's public handle.
**Single variable:** the actor's role. The request is the exact staff-UI request, sent from a non-staff session (D).
**Ceiling if true (hypothesis):** cross-user moderation action / BFLA that silences any user's feedback/reviews. A validator sets the band.

## Setup (operator OK REQUIRED: if the reverse toggle fails, A's ban may only be revertible from IG's BO)
1. Victim = **A** (`gamer-e92adsdef4`). A is not used for feedback/comment tests in other lanes. Do NOT use D (D is the blog-comment identity).
2. Attacker = **D**, in D's own Chrome profile, header account = `gamer-26e8c53`.
3. Paste the helper from `00-run-order.md` in D's tab.

## Rung 0 (read-only): does a non-staff viewer get the button?
D's tab → open `/en/user/gamer-e92adsdef4` by hand. Console:
```js
[...document.querySelectorAll('.profile-feedback-ban')].map(b => ({banned: b.dataset.banned, nick: b.dataset.nickname, html: b.outerHTML}))
```
Save the SSR HTML. Expected: `[]` (button rendered for staff only). If the button IS rendered for D, record it: that is an authz-in-template slip and strengthens rung 1.

## Rung 1 (the one state-changing fire)
D's tab, still on A's profile:
```js
await igPost(location.pathname, { process: 'toggle_feedback_ban' }, 'CG01-R1');
```
### Oracle
- **Vulnerable:** `{"success":true,"is_banned":true}`.
- **Not vulnerable:** `success:false` with an error (permission/role), an HTML page, 403/404, or `csrf_error`. Record the exact error text: it names the control for the write-up.
- **Stop if:** the oracle fires. Go straight to Restore (R2 is the restore and the persistence proof). If it fails, stop and log `refuted` with the error string.

## Rung 2 = restore + server-state proof (only if R1 fired)
Same tab, byte-identical request:
```js
await igPost(location.pathname, { process: 'toggle_feedback_ban' }, 'CG01-R2-restore');
```
Expected: `{"success":true,"is_banned":false}`. A true→false flip across two identical requests shows the server reads and writes persisted state, not an echo. This is the out-of-band corroboration (sibling RULED-OUT lesson #11: `success:true` alone is not proof).
- If R2 does NOT return `is_banned:false`: STOP. Do not retry in a loop. Record it and tell the operator: A must be unbanned via an IG support ticket (BO revert). This is the reason for the operator-OK gate.

No further rungs. One victim (A), two requests at most.

## On block (next single-variable experiment)
- **Likely control:** a server-side staff/role check in the profile controller (same as f01).
- **Next experiment (one, only if the block is ambiguous, e.g. a generic HTML re-render rather than a JSON error):** the same request at the profile URL with a trailing slash vs without (path-normalisation variant of the route the button uses). If both re-render HTML, the verb is not dispatched for customers. Log `blocked-by-control` and stop. Do not try role/param pollution (`is_admin=1` etc.): the mass-assign class is refuted (journal L7).

## Evidence to save
`evidence/census-gap-<date>/CG-01/`: D-tab HAR (R0 page load, R1, R2), the R0 console output, A's profile SSR HTML, timestamps. Redact cookies/usid.

## Unfired preconditions
- A true out-of-band check that A can no longer post feedback would need A to own a delivered product with a feedback form. A does not (orders unpaid/refused per the payment lane). The R1→R2 `is_banned` flip is the substitute proof.
