# ACCE-03 — update_profile_settings dispatched on /en/user/<handle>: cross-account privacy-flag WRITE (BFLA/BOLA)

**Class:** access-control — cross-account WRITE via profile-controller verb dispatch. IDOR-shaped (write to another user's object resolved from the URL) → tag **HOLD-ASK-OPERATOR**.
**Status:** STAGED (desk, = existing CG-02). Operator fires. **Blocked by a precondition** (see below) — carry as a lead, not fireable until resolved.
**Score:** 4/10 (impact M × exploitability L[precondition] × evidence M).

## Surface + evidence pointer
- Endpoint: `POST https://www.instant-gaming.com/en/user/{VICTIM_HANDLE}` form `process=update_profile_settings&setting=hide_reviews&value=<0|1>&usid=<ig-usid>`.
- JS sink (dispatch target = the profile URL, NOT /en/settings/): `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-user_profile.js:138-143`
  `$.ajax({url: window.location.href, method:'POST', data:{process:"update_profile_settings", setting:$this.attr('name'), value:$this.is(':checked')?0:1 ...}})`. No `user_id` in the body → the write target is whatever profile the URL path resolves.
- The same controller resolves a profile user from the path for getUserGames / getFriends / toggle_feedback_ban, so writing to `$profileUser` instead of `$sessionUser` is a plausible slip.
- Full stage with restore steps: `hunt-memory/staged/2026-12-17-census-gap/CG-02-update-profile-settings-path-user.md`.

## Why this is NOT dead ground
- The `update_profile_settings` key-allowlist mass-assign arm is REFUTED (notes.md:154, journal) but every one of those fires hit the SESSION user's OWN page. **The path-user target resolution (`/en/user/<victim>`) was never probed** in com2 or the sibling (sibling ledger H3 staged-unfired). Distinct variable, distinct code path (profile controller vs /en/settings/). Floor rule 6 satisfied.

## Identity / precondition — THE BLOCKER
- Hypothesis needs: attacker = any logged-in acct (A/D), victim = a DIFFERENT controlled, NON-B, **loadable** profile.
- **Blocker (new evidence, authed-gap-hunt 2026-12-17):** "A + D profiles 404 even logged in (private/renamed)." A write POST to a path whose controller 404s cannot land. B's profile loads but **B is never a fire target** (and writing to B's settings is forbidden). So there is currently NO viable victim profile.
- **Precondition to resolve before firing:** obtain the CURRENT loadable public-profile URL for a controlled non-B account (handles may be stale/renamed; or profiles may be privacy-hidden). Open by hand in the account's own Chrome profile (CF challenge solved by human) to confirm it renders, THEN this lead is fireable per the CG-02 ladder.

## Hypothesis
`update_profile_settings` arriving at `/en/user/<victim>` writes the setting for the PATH user → any logged-in user flips another user's privacy flags (forced exposure of hidden reviews/wishlist).

## Single variable
The path handle (attacker's own profile → victim's profile). Body bytes identical.

## Baseline + Confirm + ladder
Use the fully-staged CG-02 runsheet (`hunt-memory/staged/2026-12-17-census-gap/CG-02-*.md`), shared `igPost` helper in `.../00-run-order.md`. Summary:
- Baseline: attacker fires `update_profile_settings hide_reviews value=1` on ATTACKER's OWN profile path (no-op, captures success shape).
- Confirm (single variable = path): attacker fires the same body on the VICTIM's profile path.
- Oracle: VICTIM's `hide_reviews` flips (authoritative read-back on victim's `/en/settings/` SSR, NOT the success flag) while attacker's stays unchanged → cross-account write. True negative: attacker's own flag flips / neither changes / success:false (session-scoped, like change_rname notes.md:155).
- Ladder R2: one more key (`hide_wishlist`) to show the pattern covers a second field. No other keys, no other victims. Full restore at the end.

## On-block
- Likely control: handler uses the session user (as change_rname does) → clean refutation.
- If the verb isn't dispatched for non-owners (HTML/different error): one variant — same body to the victim URL with trailing-slash toggled to match the baseline URL form; else log `blocked-by-control` (owner-gated route).

## Floor
operator_fires:true. HOLD-ASK-OPERATOR (cross-account write, IDOR-class — operator dropped pure IDOR 2026-12-10). Controlled accounts only; victim must be operator-owned and non-B. Reversible writes only (privacy toggles), full restore. No delete. Never set severity/confirmed.
