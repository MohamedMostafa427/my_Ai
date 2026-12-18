# census-gap lane: run order, shared setup, triage of the 8 census verbs (STAGED, operator fires every request)

Staged 2026-12-18 at the desk. Nothing here has been sent. No severity is set here; the validator decides. "Ceiling" lines are hypotheses.

## Dead-ground re-verification (done before staging)
Sources checked: MEMORY.md + linked memory files, `hunt-memory/journal.jsonl`, `notes.md`, `evidence/*/RESULTS.md`, `findings/`, the sibling `~/Targets/instant-gaming.com/` notes/findings/RULED-OUT, and `hunt-memory/staged/2026-12-17-{friend-system,verb-universe}/`.

| census verb | dead-ground verdict | action |
|---|---|---|
| toggle_feedback_ban | Never fired in com2 or the sibling (AUDIT.md CONF-05 #9, sibling state-model SEED-5 "UNFIRED", sibling prioritization-2026-10-16 "zero server evidence"). The f01 refutation covers only `delete_*_admin`. | **STAGED: CG-01** |
| update_profile_settings (path-user) | The key-allowlist mass-assign test is REFUTED (journal L7, notes L154), but the server was always hit on the session user's OWN page. Target-user resolution from `/en/user/<handle>` was never probed (sibling ledger H3). Distinct variable. | **STAGED: CG-02** |
| login 2FA step (tfa_code empty/array/omitted) + confirm_disable_tfa_code pending-disable | The sibling cold pair (2FA OFF) fails closed (sibling notes 3782-3788). No account has ever been in the 2FA-ON login state with tfa_code variants. Distinct untested state. | **STAGED: CG-03** |
| getUserGames vs hide_games | Staged, never fired (deep-recon-js-2026-12-12 memory; injection-10 GG-01 is a different variable, page math). | **STAGED: CG-04** |
| supportThread action2=archive | Sibling RULED-OUT:918-924: "inference, never observation". com2 fired only sendReply. Its `getReplies` refutation does not transfer (no `type` param, so a different lookup). | **STAGED: CG-05** (dup-risk note inside) |
| order_mat | Never fired. Ceiling is an analytics flag + id-existence oracle (Low). B's 175040813 already has `is_tracked:1` (evidence/orders-update-status-2026-12-15/...order_id-B.json), so a foreign write is a no-op. | **DEFERRED below the 5-cap** (not refuted). Sketch at the bottom. |
| contact action2=verify_youtube_partner / verify_twitch_partner | Never fired. The 2022 contract (`subscribers>=20000`) suggests a YouTube Data API lookup by parsed channel id, not an arbitrary-URL fetch, so the SSRF prior is low. Rung 0's `action2=zzq_nonexistent` control may fall through to the default `contact` handler and **open a support ticket on the bounty intake**. | **DEFERRED** (not refuted). Needs a control that cannot create a ticket. Sketch at the bottom. |
| getLinks (dormant) | No privacy boundary to cross: the 2022 handler fed links that the public profile already showed to every visitor (`.ig-profile-sociallink` on the profile; sibling f11 tested them as public profile render). The settings privacy block has NO links toggle (hide_friends/hide_games/disable_requests/hide_reviews/hide_wishlist only). Success with A's links = designed-public data. | **DROPPED (desk, no boundary)** |

## Identities (scope.md 2026-12-15)
| label | handle | uid | Chrome profile | role here |
|---|---|---|---|---|
| A | `/en/user/gamer-e92adsdef4` | 33296479 | `.crawl-chrome-profile` | victim for CG-01/CG-02, attacker for CG-05 |
| D | `/en/user/gamer-26e8c53` | 33301295 | `.crawl-chrome-profile-c` | attacker for CG-01/CG-02/CG-04, victim for CG-03 (own 2FA) and CG-05 (own throwaway ticket) |
| B | `/en/user/ladnnin` | 29394237 | `-b` | CG-04 fallback victim ONLY (one benign, reversible `hide_games` toggle, with operator OK). Never anything else. |

Check the header "My account" name against the label before each rung.

## Transport / floor
- `/en/user/*` gets a CF managed challenge under CDP automation. The operator opens profile pages **by hand** in the account's own Chrome profile, and a human solves any challenge. Never script around it.
- PHPSESSID is bound to the CF client IP. Fire from the session's own tab with in-page `fetch(..., {credentials:'include'})`. Evidence = a DevTools HAR export per rung plus console output. Redact cookies, usid, and D's email/password.
- live.json has no `required_request_header` and no `poc_limits`. scope.md hard limits apply: manual, low volume, no privacy violation beyond own accounts, no data destruction.
- Every runsheet ends with a restore. CG-01 and CG-05 have states that may only be revertible by IG (BO / support), so get **explicit operator OK** first.

## Shared console helper (paste once per tab)
```js
// census-gap helper. Paste in the DevTools console of the NAMED account's tab, on the page the rung says.
async function igPost(path, fields, tag) {
  const usid = document.querySelector('meta[name=ig-usid]')?.content;
  if (!usid) throw new Error('no ig-usid meta (logged out or not an IG page)');
  const body = new URLSearchParams();
  for (const [k, v] of Object.entries(fields)) body.append(k, v);
  body.append('usid', usid);
  const r = await fetch(path, {
    method: 'POST', credentials: 'include',
    headers: { 'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8', 'X-Requested-With': 'XMLHttpRequest' },
    body
  });
  const t = await r.text();
  console.log(`[${tag}] ${new Date().toISOString()} status=${r.status} ct=${r.headers.get('content-type')} len=${t.length}`);
  console.log(t.slice(0, 4000));
  return t;
}
```
(Form encoding plus `X-Requested-With` match jQuery `$.ajax`, so the only variable is the one each rung names.)

## Recommended order (lowest blast radius first; each runsheet is independent)
1. CG-02 (read/write only on A's/D's own privacy flags, fully reversible)
2. CG-04 (one reversible privacy toggle on the victim)
3. CG-01 (BFLA; restore may need BO, so operator OK first)
4. CG-03 (D 2FA lifecycle; operator types the password/TOTP)
5. CG-05 (needs a throwaway intake ticket from D; operator OK)

Cross-lane: the friend-system lane (FS-04 R2) also flips **A's `hide_games`**. CG-02 uses `hide_reviews` and CG-04 uses the victim's `hide_games`, so do not run FS-04 R2 and CG-04 (with A as victim) in the same window.

## Deferred sketches (not staged; recorded so the next pass need not re-derive)
- **order_mat** (Low ceiling). A's tab on A's own order page `/en/my-orders/<A-order>/`: (c0) `igPost(location.pathname,{process:'order_mat',order_id:'999999999'},'OM-c0')`, then (r1) the same with `order_id:'175040813'` (B's order, already `is_tracked:1`, so no state change). B baseline: B on `/en/my-orders/175040813/` with its own id. Oracle: r1 matches B's own-order shape AND differs from c0. If all three are `success:true` there is no oracle, so stop.
- **verify_youtube_partner**. A safe rung 0 needs a control that the default `contact` path rejects without creating a ticket (e.g. the real action2 with `partner_url` omitted vs `action2=zzq_nonexistent` with ALL contact fields omitted, so the default handler hits "fields empty"). Confirm on paper that the default handler rejects an empty body before firing. OOB rung only with an operator-run VPS listener and operator OK.
