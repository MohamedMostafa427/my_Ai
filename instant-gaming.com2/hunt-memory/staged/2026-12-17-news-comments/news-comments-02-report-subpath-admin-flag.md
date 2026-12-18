# news-comments-02: `/report` action subpath honours a client `isAdminDisable` flag (moderator-hide by any user)

Status: **STAGED, nothing fired. OPERATOR DECISION REQUIRED**: every rung files a real report into IG comment moderation (about our own controlled-account test comment). This is why the www R4 was deliberately left unfired on 2026-12-15.
Card: BOLA / privilege (function-level authz). Arsenal: **M-0002** (an action subpath outside the parent's scoping: the parent DELETE admin-flag gate was proven solid, and the `/report` subpath was never probed with the flag).
No severity is set here. Ceiling *if true* (hypothesis only): any logged-in user can moderator-hide (`is_moderator_removed`) any other user's comment through the report endpoint, i.e. censorship/integrity on public UGC.

## Code evidence
- **The www client ships the admin flag on REPORT:** `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-blogArticle.js:313-319`
  `PATCH …/comments/${id}/report` data `{ isAdminDisable: this.canAdminDisable, usid }`. The server-side report handler is therefore written to read `isAdminDisable`, so a moderation branch exists on that route.
- The news client sends **no** flag on report (`news_DeRZWLsq.js` beaut L1980-1982, raw `…/comments/${T.value.id}/report`,{method:`PATCH`}`): body = `{usid}` only (the `send()` wrapper always adds `usid`).
- The parent family's gate was proven: www `DELETE` + `isAdminDisable=1` → `401 "You are not authorized to disable a comment"` (journal #68, R3). The **report** subpath + flag was never fired: R4 "not fired (would notify moderation)" in `execution/runsheet-blog-comments-xacct-2026-12-15.md`.
- The client shows the report action only when `logged && !own && user.feedback` (beaut L1933, `Z && re`). A cross-account report (A → D) is the normal intended action, so the only changed variable is the flag.

## Identities
A (uid 33296479) reports. D (uid 33301295) owns the target. Both are operator-controlled. B is not used.

## Setup
Reuse the news-comments-01 prelude `P` (`P0`/`go`/`RB`) and its who-check.
D posts **two** benign comments on article 23568, ≥5 min apart (425 rate limit):
`go('POST','articles/23568/comments',{content:'igqa-news-D-rpt1',current_comment_id:null,parent_comment_id:null,replied_comment_id:null,replied_user_id:null})` → **{{CID_R1}}**, then the same body with `'igqa-news-D-rpt2'` → **{{CID_R2}}**.
(Two objects mean the baseline report and the flagged report never hit the same row, so report de-duplication cannot mask the result.)
If run in the same session as news-comments-01, fire this before 01's cleanup. It does not depend on 01.

## Ladder
| Rung | Side | Request (after `P`) | Oracle | stop_if |
|---|---|---|---|---|
| **B0 baseline** (client shape) | A | `go('PATCH','articles/23568/comments/{{CID_R1}}/report')` (body = `{usid}` only, exactly the news client) | 2xx. D's `RB(23568)` shows `{{CID_R1}}` **still visible**: `rm:false, mod:false`. This records the normal report semantics | non-2xx → the report route/shape differs; STOP and re-derive |
| **R1 ⭐ flag on the action subpath** | A | `go('PATCH','articles/23568/comments/{{CID_R2}}/report',{isAdminDisable:true})`. **Only the added `isAdminDisable:true` differs (and the sibling object)** | D's `RB` shows `{{CID_R2}}.mod==true` or `rm==true` (hidden/"deleted by a moderator"), while `{{CID_R1}}` from B0 is still `mod:false` → **non-staff moderator-hide via /report** | 2xx and `{{CID_R2}}` unchanged (`mod:false`) = the flag is ignored on report → **REFUTED**. 401/403 "not authorized" = gated → **REFUTED** |
| R1b (only if R1 2xx-but-unchanged and the operator wants the www twin closed) | A | www twin: on `https://www.instant-gaming.com/en/blog/23568-…/`, form-encoded `PATCH …/comments/{{CID_R2}}/report` body `isAdminDisable=1&usid=<ig-usid>` (the exact www client shape; `1` is the PHP-truthy string, the same as the www R3 variant) | same oracle on `{{CID_R2}}` | refuted → lane closed on both hosts |

Stop as soon as R1's oracle fires (one object). Never report or flag a third-party comment.

## Cleanup (last action)
- D removes its own `{{CID_R1}}` and `{{CID_R2}}`: `go('DELETE','articles/23568/comments/<cid>',{isAdminDisable:false,addGuidelinesLink:false})` (fallback `isAdminDisable:0`). If R1 confirmed, `{{CID_R2}}` may already be moderator-removed. Record its final state; no further action.
- The operator may add a note on the support side that the `igqa-news-*` reports were security tests. Optional; the operator decides.

## Blocked-response plan
- Likely control: the report handler ignores the body flag (it only sets `is_reported`), or it shares the DELETE staff gate.
- Next single-variable experiment: R1b (the www form-encoded twin with string `1`). After that the lane is closed. **Do not** escalate into report-count abuse with more accounts: that is multi-account automated abuse and is off-floor.
