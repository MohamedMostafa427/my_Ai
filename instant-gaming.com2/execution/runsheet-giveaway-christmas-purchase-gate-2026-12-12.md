# Runsheet — /en/giveaway/christmas "confirmed purchase in last 30 days" gate bypass (2026-12-12)

Class: business-logic / client-side-only gate ([[arsenal T-0011]] free-tier/greyed-UI-but-API-200 shape).
Raw: recon/giveaway-christmas-2026-12-12/ (live1.html/.hdr = anon page, ig-igv2-js-en-giveaway.js = module).
Dupe risk: sibling-era report #11956894 (giveaway social-points w/o verification) is a DIFFERENT mechanic.

## Desk facts (observed)
- Gate is a server-rendered flag: `window.giveaway.canParticipate` (anon = true). Vue: warning `v-if="!canParticipate"`,
  button `:disabled="isParticipationSubmitting || !canParticipate"`, method `participate(){ if(!this.canParticipate) return false; ... }`.
- Entry request (only thing that matters): `POST /en/giveaway/christmas` form `process=participate&usid=<usid>`
  → `{success, participationId, giveawayType}` ; failure → `{success:false, error|message}` shown via igPopin.
- Follow-up verbs: `followIg`/`followPartner` (participationId, networkName) — points; `chooseProduct` (winner only — DO NOT fire).
- Login + register buttons are invisible reCAPTCHA → session needs OPERATOR captcha solve (never bypass/skip token).

## Precondition
Controlled acct A (uid 33257291, no purchases) logged in THIS RUN by operator (browser, captcha), Burp on.
Confirm baseline: GET page as A → `window.giveaway.canParticipate === false` and warning shown. If true → A has a qualifying
purchase / gate differs → stop, re-evaluate.

## Fire (ONE request, single variable = gate skipped client-side)
In A's tab console (same-origin, uses A's cookies, logs not alerts):
  $.ajax({url:location.origin+location.pathname,method:'POST',dataType:'JSON',
          data:{process:'participate',usid:Vue/Mixins usid -> document.querySelector('[data-need-usid]') form usid or app.getUsid()}})
   .done(d=>console.log('IGGW',JSON.stringify(d)))
## Oracle
- VULN: `success:true` + participationId, AND reload shows `isParticipating:true` for A (server persisted).
- REFUTED: `success:false` w/ purchase-required error (server enforces). Record exact error.
## Floor / stop
ONE account, ONE entry. No followIg point farming, no multi-account entries, no chooseProduct. If entered → report must ask IG
to void participationId (no real prize gain). Stop at oracle.

## FIRED 2026-12-12 13:40Z — REFUTED (see recon/giveaway-christmas-2026-12-12/RESULTS.md). Used acct B (browser was logged in as B).
