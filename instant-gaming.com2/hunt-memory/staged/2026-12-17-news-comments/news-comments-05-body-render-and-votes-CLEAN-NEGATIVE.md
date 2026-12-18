# news-comments-05: comment body markdown/HTML render + vote/report integrity. DESK CLEAN NEGATIVE / DROPPED, NOT STAGED

## (a) Comment body → `innerHTML` (news). Refuted at the desk
`DeRZWLsq.js` `linkify` (raw off ~46497-46900, beaut L1807-1837) runs these steps in order:
1. `<br>` → `__BR__` placeholder.
2. **Full 5-char HTML escape** `& < > " '` (`s()`).
3. `__BR__` → `<br>`, `\n` → `<br>`.
4. URL regex `/(\b(https?|ftp):\/\/[-A-Z0-9+&@#\/%?=~_|!:,.;]*[-A-Z0-9+&@#\/%=~_|])/gim` → `<a href="${escaped}">${cropUrl(escaped)}</a>`.

- No raw `<` or `"` survives step 2. The href requires the `http(s)/ftp://` scheme, so `javascript:`/`data:` are impossible. `&quot;` inside the href is an entity in an attribute value, not a breakout. `cropUrl` slices already-escaped text.
- External links open via `window.open(dataset.externalLink,'_blank','noopener,noreferrer')` after a modal. Internal links are `hostname === news|www || endsWith('.instant-gaming.com')` (exact suffix). There is no redirect gadget beyond IG's own hosts.
- The edit box binds `original-text` to `<textarea v-model>`, which is text.
- The server side does not matter for the news render (the client escapes unconditionally). The www render is `v-safe-html` → `igSanitizeHtml`, refuted (journal #67).
- Residual *not staged* (no code evidence, outward-facing): the staff ACP moderation view of the comment body (blind stored XSS to staff). The ACP is 401-gated and its render is unknown; same class as the upload lane's staff-boundary stop (memory: upload-surface-map-2026-12-16).

## (b) Votes. DROPPED (no security impact)
- `POST articles/{aid}/comments/{cid}/votes` body `{vote:'upvote'|'downvote'|null, usid}` (beaut L1702-1707). There is **no user field**; the voter is the session.
- Duplicate/race votes would only move a cosmetic counter. Votes feed nothing monetary or privileged in the code: no giveaway or points reference to comment votes was found. Racing it is a volume test and off-floor.
- Voting on one's own comment has no impact.
- www vote-param injection was already probed (`evidence/blog-comments-xacct-2026-12-15/*SQ-vote*`, `*VT-*`): verb-override → 404.

## (c) Report on own comment / plain report. DROPPED
- The client hides report on own comments (`Z = logged && !own`, beaut L1933). A server-side self-report has no security impact.
- A plain cross-user report is intended behaviour.
- The only security-relevant report variant (admin flag on the `/report` subpath) is staged as **news-comments-02**.

## (d) Article-id / comment-id binding mismatch (`articles/{X}/comments/{cid-of-Y}`)
DROPPED as standalone: it only matters if ownership is missing, and that is covered by 01. If 01 confirms, re-check whether cross-article ids also land (same rung, different path id). Do not fire it independently.
