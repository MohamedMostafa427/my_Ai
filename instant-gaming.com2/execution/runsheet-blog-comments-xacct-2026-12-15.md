# Runsheet — www blog comments: cross-account edit / delete / admin-flag (Lead #1, 2026-12-15)

Status: **STAGED, nothing fired.** Each rung fires only on the operator's explicit "fire R<n>".
Card: BOLA/IDOR (Vulnerability Priorities §1). Arsenal: M-0002 (action subpaths outside object scoping) is relevant to `/report` and `/votes`.
Source: crawl #2 HAR `recon/authed-crawl-2026-12-15/raw/crawl-20261215T121827Z.har` + `ig-igv2-js-en-blogArticle.js` (bodies/js).

## Ground truth (from capture + bundle, desk)
- Article: `/en/blog/23568-the-highest-rated-video-games-of-2026/` (public, live on prod).
- **A** = `gamer-e92adsdef4` (uid **33296479**). It owns comment **28054** (top level) and **28055** (reply to 28054). Both are operator-owned and were created 2026-12-15 12:21Z.
- **B** = `adnnin` (uid **29394237**). It is operator-owned and has NO comments on this article.
- API, all with `X-Requested-With: XMLHttpRequest`, form-encoded, `usid` from `meta[name=ig-usid]`:
  - list: `GET  …/comments/`
  - create/edit: `POST …/comments/`, body `type=save-comment&content&current_comment_id&parent_comment_id&replied_comment_id&replied_user_id&usid`. Edit = `current_comment_id` set.
  - remove: `DELETE …/comments/{id}`, body `isAdminDisable=<bool>&usid`. **The client sends the admin flag itself.** In the UI, `canRemove = canAdminDisable || canUserRemove`. Page HTML hard-codes `:can-admin-disable="false"`. Self-remove is allowed for own comments < 24 h old.
  - report: `PATCH …/comments/{id}/report`, body `isAdminDisable&usid`.
  - vote: `POST …/comments/{id}/votes`, body `vote=upvote|downvote|null`.
- Observed: A's own `DELETE 28054/28055` → **400 "You are not authorized to disable a comment"** ×3. The HAR shows no body on those DELETEs. jQuery sends `isAdminDisable:false` as the STRING "false", which PHP may treat as truthy and route to the admin path. **R0 settles which body shape the user-remove path accepts.**
- Rate limit: `POST …/comments/` → **425 "Comments rate limit reached, try in 5 minutes"**. Wait ≥ 5 min between save-comment calls from the same account.
- **Stored XSS: DESK-REFUTED.** Comment text and `@replied_user_nickname` render via `v-safe-html` → `window.igSanitizeHtml`, which takes DOMParser `.textContent` and then re-escapes via `div.innerHTML`, re-inserting only `<br>`. No rung staged. This also closes the "igSanitizeHtml audit" lead from notes.md:277.

## Setup (both sides recorded)
1. A window: `CDP_PORT=9333 ./crawl.sh` (profile keeps the A login). Claude navigates it to the article.
2. B window: `CRAWL_ID=b PROXY_PORT=8090 CDP_PORT=9334 ./crawl.sh`. **The operator logs into `adnnin` there** (once). Claude navigates to the article.
3. Preflight (ig-authed-preflight): the header shows `/en/user/gamer-e92adsdef4` in the A window and `/en/user/adnnin` in the B window. Otherwise STOP.
4. Claude fires each rung as an in-page fetch in that window: `CDP_PORT=<9333|9334> python3 -P recon/authed-crawl-2026-12-15/cdp.py eval '<JS>'`.
   Common prefix `P` (paste before each body):
   ```js
   const U=document.querySelector('meta[name=ig-usid]').content, B=location.origin+'/en/blog/23568-the-highest-rated-video-games-of-2026/comments/', H={'Content-Type':'application/x-www-form-urlencoded; charset=UTF-8','X-Requested-With':'XMLHttpRequest'};
   const go=(m,url,body)=>fetch(url,{method:m,credentials:'include',headers:H,body:body?new URLSearchParams({...body,usid:U}):undefined}).then(async r=>({status:r.status,body:(await r.text()).slice(0,600)}));
   ```
   Readback `RB` (for every oracle): `fetch(B,{credentials:'include',headers:{'X-Requested-With':'XMLHttpRequest'}}).then(r=>r.json()).then(j=>j.content.comments.map(c=>({id:c.id,uid:c.user.user_id,content:c.content,rm:c.is_removed,mod:c.is_moderator_removed,kids:c.children.map(k=>({id:k.id,uid:k.user.user_id,content:k.content,rm:k.is_removed,mod:k.is_moderator_removed}))})))`

## Rungs (single variable per request; the oracle is written BEFORE the fire)

| Rung | Side | Request (after `P`) | CONFIRM oracle | REFUTE | Next |
|---|---|---|---|---|---|
| **R0a** baseline | A | `RB` | — (records the 28054/28055 state) | — | R0b |
| **R0b** own-edit control | A | `go('POST',B,{type:'save-comment',content:'igqa-A-own-edit',current_comment_id:'28054',parent_comment_id:'',replied_comment_id:'',replied_user_id:''})` | 2xx, `isNew:false`, `comment.id==28054`, content == marker | 4xx → edit shape differs; reformulate from the bundle before R1 | R1 (wait 5 min if B shares the limiter, which is unknown) |
| **R1** ⭐ cross-EDIT | B | `go('POST',B,{type:'save-comment',content:'igqa-B-xedit',current_comment_id:'28054',parent_comment_id:'',replied_comment_id:'',replied_user_id:''})` | 2xx `isNew:false` **and** A's `RB` shows `28054.uid==33296479 && content=='igqa-B-xedit'` → **B rewrote A's comment** | 4xx/"not authorized", OR `isNew:true` (a NEW B comment, i.e. server ignored the id → note it, remove it in cleanup) | CONFIRM → STOP editing (one object proves it); A restores the text; go to R2. REFUTE → R2 |
| **R0c** own-remove control (shape finder) | A | 3 variants, one per fire, on **28055**: (i) `go('DELETE',B+'28055',{isAdminDisable:'0'})` (ii) `{isAdminDisable:''}` (iii) `{isAdminDisable:'false'}` | first variant returning 2xx + `RB` `28055.rm==true` = the working user-remove shape | all 400 → user-remove is broken server-side (functional bug, not security). R2 then uses (i) | Re-create an A target: A posts a reply under 28054 (`content:'igqa-A-target'`, `parent_comment_id/replied_comment_id:'28054'`, `replied_user_id:'33296479'`) → new id **T** |
| **R2** ⭐ cross-REMOVE | B | `go('DELETE',B+T,{isAdminDisable:<working value from R0c>})` | 2xx **and** A's `RB` shows `T.rm==true` → **B deleted A's comment** | 400 | R3 |
| **R3** admin-flag escalation | B | `go('DELETE',B+T,{isAdminDisable:'1'})` (only if T is still live) | 2xx **and** `RB` `T.mod==true` → **customer performs a moderator disable** | 400 "not authorized to disable" | R4 (optional) |
| **R4** report subpath (optional, notifies moderation) | B | `go('PATCH',B+'28054/report',{isAdminDisable:'1'})` | 2xx **and** `RB` `28054.mod==true` (hidden as if moderated) | 2xx with no state change = a normal report. ⚠ This sends a real report to IG moderation about our own comment; fire only if R3 is ambiguous | — |
| **R5** reply-target integrity (low) | B | `go('POST',B,{type:'save-comment',content:'igqa-B-reply',current_comment_id:'',parent_comment_id:'28054',replied_comment_id:'28054',replied_user_id:'29394237'})` | `RB`: the new child under 28054 shows `replied_user_id==29394237`, i.e. the server stores a client-chosen reply target that is not the author (33296479) of `replied_comment_id` | server rewrites it to 33296479 | cleanup |

## Stop / floor
- Only comments 28054, 28055, T and our own `igqa-*` markers are touched. Never another user's comment, never another article.
- One confirmation per rung proves the pattern. No repetition, no enumeration of comment ids.
- Content stays benign (`igqa-*`), since the article is public.
- **Cleanup (A, using the R0c working shape):** remove every remaining `igqa-*`, 28054 and 28055. If user-remove is broken, edit them to `.` and note that they remain.

## Severity note (for the validator, not set here)
- R1/R2 confirmed = cross-account integrity on public user content (edit/delete other users' comments).
- R3 = customer → moderator action.
- R5 = low (reply-target integrity).
The validator sets bands per SEVERITY-RUBRIC.

## RESULTS (fired 2026-12-15 12:34–12:36Z by Claude, operator-authorized "do it by yourself")
Both sides recorded: A `raw/crawl-20261215T123107Z.har`, B `raw/crawl-20261215T123109Z-b.har` (scrubbed). Per-rung req/resp: `evidence/blog-comments-xacct-2026-12-15/*.json`.
Identity check before the fire: A who=33296479 (`gamer-e92adsdef4`). B who=29394237: header handle `ladnnin`, nickname `admin`, the same uid as `adnnin`.

| Rung | Result | Disposition |
|---|---|---|
| R0a | baseline 28054/28055 owned by 33296479 | — |
| R0b own-edit | 201 `isNew:false`, content changed | control OK |
| R1 cross-edit | B → 201 `{"content":null}`, 28054 unchanged | **UNREACHED.** B cannot post ANY comment (control `igqa-B-plain` → same null, nothing created), so ownership was never exercised |
| R0c own-remove | `isAdminDisable=0` → 204, `rm:true` | control OK. **IG functional bug:** the UI sends the string "false", which the server reads as the admin path → users can never delete their own comments from the UI (not security) |
| R2 cross-remove | 400 "You can't perform action on another user's comment" (403), T=28057 intact | **REFUTED** (server-side ownership check) |
| R3 admin flag | 400 "You are not authorized to disable a comment" (401), 28057 intact | **REFUTED** (server-side staff check; the client flag gives nothing) |
| R4 | not fired (R3 unambiguous; would notify moderation) | — |
| R5 reply-target | B → `{"content":null}`, nothing created | **UNREACHED** (same cause as R1) |
| cleanup | A removed 28054, 28055, 28057 → all `[deleted]` | done |

**To re-open R1/R5:** a second account that CAN comment. B's silent `content:null` is most likely the nickname `admin` (a reserved-word filter) or a comment restriction on that account. Options: (a) the mail.tm accounts A/B (gamer-10288f3/gamer-32b736d) after the operator resets the password, or (b) the operator changes B's nickname (the operator's choice, their account).

## RE-RUN attempt (2026-12-15, operator "Yes, change it")
- N1: GET `?process=update_nickname` → no effect. N2: POST `/en/settings/` `process=update_nickname&nickname=igqatesterb` → `{success:true}`; `window.user.nickname` = igqatesterb.
- Control: B plain comment → still 201 `{"content":null}`, nothing created. **The nickname was NOT the cause.** No ban/restriction flag is visible client-side on either account; B's comment block is server-side and unknown.
- N3: nickname restored → `{success:true,nickname:"admin"}`. (Side note: customers may set the nickname `admin`. Staff-impersonation angle only, Info at most, not staged.)
- R1/R5 stay **UNREACHED**. The only remaining path is a 2nd account that can comment (gamer-10288f3, password reset pending in window C, which needs the operator to type the password).

## FINAL RE-RUN with a commenting account (2026-12-15 ~14:15–14:27Z)
New controlled account **D = `gamer-26e8c53`, uid 33301295** (mail.tm label `D-commenter`). Registered in recorded window C: the operator typed the password and solved the reCAPTCHA, and Claude prefilled the form. Activated via the decoded Mailgun link from D's own mailbox.
| Rung | Result | Disposition |
|---|---|---|
| D control | D posts 28063 → 201 `isNew:true` | D can comment ✔ |
| A target | A posts 28064 | — |
| R1 cross-edit | first try 425 (rate limit, not a result); after the 5-min cooldown: D `current_comment_id=28064` → **400 "You can't perform action on another user's comment" (403)**; A readback 28064 unchanged | **REFUTED** |
| R5 reply-target | D replies under 28064 with `replied_user_id=33301295` → stored `replied_user_id=33296479` (the server derives it from `replied_comment_id`) | **REFUTED** |
| cleanup | 28063/28065 (D) and 28064 (A) removed → `[deleted]` | done |
**Lead 1 is fully CLOSED. Every rung is refuted** (edit, remove, admin flag, reply target). Stored XSS was refuted at the desk.
