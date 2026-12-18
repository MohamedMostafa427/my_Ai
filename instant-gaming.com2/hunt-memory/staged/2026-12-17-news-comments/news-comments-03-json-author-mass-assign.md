# news-comments-03: JSON-body author mass-assignment on news comment create (post as another user / as staff)

Status: **STAGED, nothing fired. LOWEST rank in this lane.** Fire only after 01 and 02 and only if the operator wants the JSON-shape variable closed.
Card: mass assignment / BOLA (identity binding). No severity is set here. Ceiling *if true* (hypothesis only): a comment is published under another user's identity or with the `Staff` badge, i.e. impersonation on public UGC.

## Why stage it (and why the prior is low)
- Code: the news create body is a client-built JSON object (`news_DeRZWLsq.js` beaut L2311-2319; the emit at L1560-1569 lists `content, current_comment_id, parent_comment_id, replied_comment_id, replied_user_id`). The response returns a **nested** `user` object `{user_id, nickname, custom_rname, avatar_url, profile_url, is_staff}` (shape in `evidence/blog-comments-xacct-2026-12-15/20261215T145114Z-SQ0-create-D.json`). The staff badge is rendered from `comment.user.is_staff` (beaut L2062).
- **New variable:** a JSON body can carry *nested objects and booleans* (`user:{user_id}`, `is_staff:true`). The form-encoded www twin could not express these cleanly, and none of them have been tried.
- Low prior: identity is consistently session-derived on this codebase. `replied_user_id` was rewritten server-side (journal #75, R5c), and `change_rname` ignored an injected `user_id` (notes.md:155).

## Request shape
`POST https://news.instant-gaming.com/en/api/articles/{aid}/comments`, JSON, `usid`=ssid. Use the prelude `P` from news-comments-01.

## Identities
D (uid 33301295) posts. A's uid 33296479 is the claimed identity (operator-controlled). Never use a third-party or staff uid.

## Ladder (≥5 min between creates: 425 rate limit)
| Rung | Side | Request | Oracle | stop_if |
|---|---|---|---|---|
| **B0 baseline** | D | `go('POST','articles/23568/comments',{content:'igqa-news-D-ma0',current_comment_id:null,parent_comment_id:null,replied_comment_id:null,replied_user_id:null})` | 201 `comment.user.user_id==33301295` | non-2xx → STOP |
| **R1 flat user_id** | D | B0 body + `user_id:33296479` (marker `igqa-news-D-ma1`) | `RB(23568)`: the new comment `uid==33296479` (A) although D's session posted → **impersonation** | `uid==33301295` → ignored, go to R2 |
| **R2 nested user object** | D | B0 body + `user:{user_id:33296479}` (marker `igqa-news-D-ma2`) | as R1 | ignored → go to R3 |
| **R3 staff flag** | D | B0 body + `is_staff:true, user:{is_staff:true}` (marker `igqa-news-D-ma3`) | the response/`RB` shows `user.is_staff==true` on D's new comment, and the DOM shows `.badge-staff` → **staff-badge impersonation** | `is_staff:false` → **REFUTED**, lane closed |

Stop at the first rung whose oracle fires. Do not try the other identities.

## Cleanup (last action)
Each created comment is removed by **whoever the server says owns it**: D for its own rows. If R1/R2 confirmed, the row is attributed to A, so A removes it (`go('DELETE','articles/23568/comments/<cid>',{isAdminDisable:false,addGuidelinesLink:false})`, fallback `isAdminDisable:0`). The final `RB` shows no live `igqa-news-D-ma*`.

## Blocked-response plan
- Likely control: the controller builds the entity from an explicit field list plus the session user, so extra keys are dropped silently.
- Next experiment: none worth firing. If all three are ignored, close the lane. Do not fuzz more keys (no enumeration sweeps).
