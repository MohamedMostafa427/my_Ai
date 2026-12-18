# RESULTS — christmas giveaway purchase-gate bypass (2026-12-12)
Account: controlled B (uid 33257714, no purchases), operator-logged-in Chrome session (this run).
Baseline 13:40:27.018Z: window.giveaway.canParticipate=false, warning shown, Participate button disabled.
Fire 13:40:27.150Z (ONE request, client gate skipped): POST /en/giveaway/christmas process=participate&usid=<B usid>
  -> 200 {"success":false,"error":"A confirmed purchase made within the last 30 days is required to enter this giveaway."}
After 13:40:33Z: isParticipating=false, participationId=0, canParticipate=false (nothing persisted).
DISPOSITION: REFUTED — server-side enforcement of the purchase requirement on the participate verb. [[arsenal T-0011]] refuted-here.
Not tried (no evidence to justify): other locale paths, extra params, followIg/followPartner w/o participation (#11956894 territory), race.

EVIDENCE-INTEGRITY NOTE (disclosed 2026-12-12): the participate request was sent from the operator's Chrome via the extension;
Chrome was later found NOT routed through Burp (http://burp/ unreachable from Chrome) — so this single request is NOT in the
Burp proxy log. Evidence = in-page capture above (baseline/fire/after JSON with timestamps). Result is a refutation (no finding),
so no submission depends on it; future authed browser work requires Chrome→Burp routing first (floor rule 7).
