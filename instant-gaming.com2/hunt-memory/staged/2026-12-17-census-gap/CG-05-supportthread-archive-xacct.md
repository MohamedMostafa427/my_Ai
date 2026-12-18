# CG-05: orphaned `supportThread action2=archive` closes another user's support ticket

**Status:** STAGED (desk). Operator fires. **Operator OK required**: needs one throwaway ticket from D on the bounty intake channel, and archiving cannot be undone through the UI.
**Endpoint:** `POST https://www.instant-gaming.com/en/support/<thread_id>/` (the client uses `window.location.pathname`) form `process=supportThread&action2=archive&thread_id=<id>&usid=<ig-usid>`. Unlike sendReply/rateThread there is **no `type` param**.
**Evidence (desk):**
- `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-supportThread.js` L1870-1894 `closeThread()`: body `{process:'supportThread', action2:'archive', thread_id, usid}` → `{success}` or `{error:{title,description}}`. L1664 hardcodes `isArchivingDeactivated: true`, so no UI path reaches it (orphaned handler). Siblings sendReply L1751-1755 and rateThread L1827-1831 send `type` + `thread_id`.
- Sibling `recon/srcreview-2026-09-07/priors/RULED-OUT.md` L918-924: "`archive` omits the `type` param its two siblings send ⇒ a different server lookup, so the settled `getReplies` refutation does NOT transfer ... cross-account scoping as inference, never observation ... Not revertible via the UI".
- com2 only fired `sendReply` on an own ticket (`evidence/support-attachment-2026-12-16/RESULTS.md`). getReplies/checkReply/sendReply cross-account are refuted in the sibling. That is a prior that thread lookups are owner-scoped.
- Dup-risk note for the validator: the sibling's support-ticket business-logic report (ticket 11662042, paid Low, "anything in the support-ticket-abuse class is a dup") is about unlimited comments. A cross-account close/archive is a distinct state change, but triage may class it together. Record, don't decide.

**Hypothesis:** the archive handler loads the thread by `thread_id` alone, without the owner filter the type-keyed siblings apply. Any logged-in user could then archive (close) any other user's support ticket.
**Attacker capability:** any logged-in account and a victim thread id (sequential integer, e.g. 13913309-range).
**Single variable:** `thread_id` (nonexistent control → D's thread). Actor (A), path and all other fields are fixed per rung.
**Ceiling if true (hypothesis):** cross-user integrity on support tickets (silently closing a victim's open dispute/refund ticket). The validator sets the band.

## Setup (operator)
1. Operator OK to open ONE clearly labelled test ticket from **D** via `/en/support/`. Subject/body e.g. "Security research test ticket (bug bounty), please ignore and close. No action needed." Pick the most innocuous category (not refund/order).
2. D's tab → open the new thread → record its URL `/en/support/<D_TID>/` and `thread_id` (`supportThread.thread_id` in Vue devtools, or the URL). Save the SSR HTML (status open, reply box visible).
3. A's tab → `/en/support/` (A's own support list). Header = `gamer-e92adsdef4`. Paste the helper (00-run-order.md).
- Do NOT use any ticket of B. Do NOT use any third-party ticket id. Ticket 13913309 (uid 33307873, used in the 2026-12-16 attachment test) is NOT in the A/B/D identity set. Substitute it for D's ticket only if the operator explicitly confirms it is theirs and expendable (it would avoid a new intake ticket).

## Rungs (A's tab, one request each, ≥ 30 s apart)
| rung | path | body change | purpose |
|---|---|---|---|
| C0 | `/en/support/` | `thread_id: '999999999'` | control: error shape for a thread A does not own / does not exist |
| R1 | `/en/support/` | `thread_id: '<D_TID>'` | attack via list path |
| R2 (only if R1 = C0-shaped error) | `/en/support/<D_TID>/` | `thread_id: '<D_TID>'` | attack via the victim thread path (what `closeThread()` would send) |

```js
await igPost('/en/support/', { process: 'supportThread', action2: 'archive', thread_id: '999999999' }, 'CG05-C0');
await igPost('/en/support/', { process: 'supportThread', action2: 'archive', thread_id: '<D_TID>' }, 'CG05-R1');
// only if R1 returned the same error class as C0:
await igPost('/en/support/<D_TID>/', { process: 'supportThread', action2: 'archive', thread_id: '<D_TID>' }, 'CG05-R2');
```

### Oracle
- **Vulnerable:** R1 or R2 returns `{success:true}` (C0 does not), AND D's tab reload of `/en/support/<D_TID>/` shows the thread archived/closed (status `archived` or `close`, reply box gone), confirmed in the server-rendered view, not only the response.
- **Not vulnerable:** R1/R2 return the same "does not exist for this account" error class as C0, an HTML page, or 404.
- **Stop if:** oracle fires → stop immediately (the ticket is closed, which is the proof). Otherwise run PC1.

## PC1: positive control = cleanup (D's tab, only if R1/R2 did not archive)
D on `/en/support/<D_TID>/`:
```js
await igPost(location.pathname, { process: 'supportThread', action2: 'archive', thread_id: '<D_TID>' }, 'CG05-PC1-owner');
```
- `success:true` + thread archived → the verb is LIVE and owner-scoped → **refuted with a proven-live control**. It also closes the throwaway intake ticket.
- If the owner's own call also fails → the handler is dead/deactivated server-side → log `unreached (verb disabled)`. D then closes the test ticket by the normal UI route if one exists, or leaves it with the "please ignore" text.

## On block (next single-variable experiment)
- **Likely control:** an owner filter in the thread lookup (same as getReplies).
- **Next experiment (one):** add `type=<D's thread type>` to R1 (the param the siblings send). This tells whether the type-keyed lookup path is what enforces ownership. Run it only if R1 and C0 return *different* errors (meaning the id resolved but something else refused). Otherwise stop.

## Restore
- Archiving is not UI-reversible. The only artifact is D's own throwaway ticket, which ends archived/closed either way (by the bug or by PC1). That is the intended cleanup.
- No action is ever taken on A's or B's tickets.

## Evidence to save
`evidence/census-gap-<date>/CG-05/`: A-tab HAR (C0, R1, R2), D-tab HAR (thread before/after, PC1), D thread SSR HTML before/after, timestamps. Redact cookies/usid and any ticket content beyond the test text.
