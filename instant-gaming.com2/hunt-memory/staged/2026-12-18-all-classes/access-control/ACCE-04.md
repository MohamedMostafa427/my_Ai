# ACCE-04 — getUserGames AJAX pager ignores the owner's hide_games flag (privacy-read BOLA)

**Class:** access-control — privacy-flag bypass on a read verb (reads data the owner marked hidden). Not an id-swap; tag **HOLD-ASK-OPERATOR** only because it shares the profile-path precondition and reads another user's library.
**Status:** STAGED (desk, = existing CG-04). Operator fires. Same profile-404 precondition as ACCE-03.
**Score:** 3/10 (impact L-M × exploitability L[precondition] × evidence M).

## Surface + evidence pointer
- Endpoint: `POST https://www.instant-gaming.com/en/user/{VICTIM_HANDLE}` form `process=getUserGames&page=<n>&usid=<ig-usid>` → `{success, html, hasMore}`.
- JS sink: `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-user_profile.js:16-44` — `#ig-profile-games-more` posts getUserGames to `window.location.pathname`, appends `response.html` into the games section. SSR renders page 1; the pager fetches page ≥2.
- Privacy toggle `hide_games` ("show my games on my public profile"): `recon/.../www.instant-gaming.com_en_settings_.ca25f0383ce2.html:4797-4802` (checked=show=0, unchecked=hide=1).
- Full stage: `hunt-memory/staged/2026-12-17-census-gap/CG-04-getusergames-hide-games-bypass.md`.

## Why this is NOT dead ground
- Never fired (privacy arm): memory deep-recon-js-2026-12-12 "staged-unfired"; journal L103 logs only GG-01 (page = LIMIT/OFFSET injection, a DIFFERENT variable); universe.tsv:51 UNTESTED-reachable. The SSR honours hide_games; the question is whether the SEPARATE pager code path re-checks it. Floor rule 6 satisfied.

## Identity / precondition
- Attacker/viewer = **D** (logged-in stranger) or logged-out. Victim = a controlled account that owns ≥1 game AND whose profile loads.
- **Same blocker as ACCE-03:** A/D profiles 404 (authed-gap-hunt 2026-12-17). B owns games but is the operator's real partner → only with explicit operator OK for ONE reversible hide_games toggle (per CG-04). Resolve the loadable-victim precondition first.

## Hypothesis
The SSR profile honours `hide_games`, but `getUserGames` is a separate handler keyed only on the URL profile and returns the hidden library to any viewer.

## Single variable
The victim's server-side `hide_games` (0→1); the attacker's request bytes are identical between baseline and confirm.

## Baseline + Confirm + ladder
Per CG-04 runsheet. Baseline: viewer fires getUserGames on the victim profile while hide_games=0, record which page returns tiles. Confirm: victim sets hide_games=1 (SSR now hides the section — control check), viewer re-fires the byte-identical request.
- Oracle: confirm returns `success:true` with the same game tiles while the SSR hides them → privacy bypass. True negative: `success:false` / empty html / privacy message.
- Ladder R2: logged-out incognito (human solves CF) fires the same request — unauth privacy bypass if tiles return. Read-only, one victim, restore hide_games at the end.

## On-block
- Likely control: the verb re-checks hide_games (correct) or gates on owner/friend.
- One variant: friend-viewer (only if attacker/victim already friended) to test whether "hidden" means hidden-from-strangers-only. Low value. Do NOT fuzz `page` (injection lane GG-01).

## Floor
operator_fires:true. HOLD-ASK-OPERATOR (reads another user's data + profile-path precondition). Controlled operator-owned victim only; B only with explicit OK and redaction (keep product tile names only). Read-only, reversible toggle, full restore. Never set severity/confirmed.
