# news-comments-04: nickname / replied_user_nickname → `innerHTML` (news). DESK CLEAN NEGATIVE, NOT STAGED

Disposition: **not staged.** No concrete unsanitized input → sink path exists in code or evidence. Recorded so the next session does not re-derive it.

## Sink (real, unchanged)
`recon/deep-recon-2026-12-12/live/news/_nuxt/DeRZWLsq.js`:
- raw off 51088: `d('span',{innerHTML:h(T).user.nickname})` (comment author)
- raw off 51459: `innerHTML:'@'+h(T).replied_user_nickname+': '` (reply prefix)
- There is no client escape and news has no CSP (REDERIVE-A6 S2/S3). The reply-box placeholder uses `decodeHtml` (BhuynIs2.js: `textarea.innerHTML=x; return x.value`, RCDATA) and binds to the `placeholder` attribute. Both are safe.

## Every nickname source considered
| Input path | Evidence | Result |
|---|---|---|
| `update_nickname` (www settings `/en/settings/`, giveaway page, account `.ig-profile-edit-input` maxlength 30) | sibling `findings/finding-23-nickname-stored-xss.md`: 6 tag/malformed variants all stripped **in the save response** (i.e. at storage), `<scr<script>` → CF 403; journal #38 (`<b>`/`<i>` stripped, `"` encoded, `{7*7}` literal); notes.md:99/118 | stripped at input → **refuted** |
| Comment API `user.nickname` / `replied_user_nickname` | the server attaches them from the author's profile (the comment body carries no nickname); `replied_user_id` is server-derived from `replied_comment_id` (journal #75 R5c) | same source as above → **refuted** |
| `edit_user_data field=<col>` | `field` is client-named (account.js:136), **but** it is allowlisted (journal #88 FLD-01: unknown/backtick/array → `{success:false}`). The settings page `data-field` set is only firstname/lastname/address/city/zipcode/birthdate (`recon/authed-crawl-2026-12-15/out-20261215T152442Z-c/bodies/html/www.instant-gaming.com_en_settings_.88ce35fc6ed2.html` L6858-7114); nickname has its own verb | **no code evidence that nickname is an edit_user_data field → not staged** |
| Google SSO display name (A) | A registered via Google and got the auto handle `gamer-e92adsdef4`; `registerFromGoogle` posts only `access_token` (REDERIVE-A6 SSO shapes) | the Google name is not used as the nickname → **refuted** |
| Facebook / Apple register | `registerFromFacebook {usid}`, Apple `{confirm_email}`: no name field client-side | no input → n/a |
| Discord link / `/user/connect/discord?context=register` | no code path writes nickname; the comment `user` object has no Discord field; `discord_achievement` / `/en/discord/me` are tested/excluded (verb-universe.tsv) | no path → n/a |
| `change_rname` (custom_rname → `profile_url` href) | format-validated, `<b>` rejected (notes.md:145); the news renders it only as an `href` built server-side | **refuted** |
| Mobile app profile edit | no nickname setter in the decompiled APK corpora (repo-wide grep 2026-12-17) | n/a |

## Why strip_tags is sufficient for this sink
Both sinks are **element-content** innerHTML, and each holds a single value (no concatenation of two attacker strings). Creating an element needs `<` followed by an ASCII letter, `/`, `!` or `?`. PHP `strip_tags` removes every such sequence. A `<` followed by whitespace stays text in both. Entities (`&lt;img…&gt;`) decode to text in innerHTML and never to markup.

## Re-open condition (needs NEW evidence)
- A page or bundle showing `data-field="nickname"` (or any other non-`update_nickname` nickname writer), **or**
- a comment JSON whose `user.nickname` carries raw `<`, **or**
- a new nickname writer (Discord/registration/mobile API) surfaced in a future JS/APK diff.
In that case stage: set the nickname via that path to `igqa<i>n4</i>` → D posts one comment → oracle `document.querySelector('#comment-{{CID}} .nickname i')` is not null in A's view → escalate once to `<img src=x onerror=console.log('igqa-n4')>` (console canary, never alert) → cleanup (restore nickname `gamer-26e8c53`, delete the comment).
