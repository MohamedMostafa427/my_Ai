# Staged lead — www redeem-giftcode (logic / validity-oracle / rate-limit)

Status: STAGED (operator_fires). Nothing sent by this agent.
Staged dir: `hunt-memory/staged/2026-12-16-logic/redeem-giftcode-01/`
Class: business-logic / enumeration-oracle (NOT IDOR — no object reference; IDOR class dropped per notes.md:264)

## Endpoint (pinned from evidence, not invented)

`POST https://www.instant-gaming.com/en/redeem/`
Body (form-encoded): `giftcode=<code>&action=verify_giftcard&usid=<ig-usid>`

- Form markup: `recon/authed-crawl-2026-12-15/out-20261215T142630Z/bodies/html/www.instant-gaming.com_en_redeem_.c78def230a96.html` L4056-4084 — `<form method="POST" data-need-usid @submit.prevent="onSubmit">`, inputs `giftcode` + hidden `action=verify_giftcard`. No `action=` attribute on the form.
- Handler JS: `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-redeem.js` — `onSubmit` is only a double-submit guard (`isSubmitting`) then `event.target.submit()` = native form POST to the current URL `/en/redeem/`.
- `usid`: `data-need-usid` → site JS injects the value of `<meta name="ig-usid">` (per-session CSRF token) as a hidden field before submit.
- Prior real fire confirms the shape: `evidence/injection-2026-12-15/JS-L4/20261215T160543Z-L4-redeem2-A.json` — `POST /en/redeem/` with `giftcode`/`action=verify_giftcard`/`usid` → `200 text/html`, len 288530 (page re-render), payload "(not echoed)". That fire was an XSS-reflection test (refuted, journal #89); it did NOT capture the invalid-code message text or rate-limit headers — so the logic/oracle question is NET-NEW.

## NET-NEW vs refuted set

Distinct from every refuted item: my-orders IDOR, support IDOR, CSRF(usid), wishlist sort, blog comment, switchPartner BOLA (all REFUTED/dropped). The redeem L4 XSS reflection was refuted; the **logic/validity-oracle/rate-limit** angle on the same endpoint was never tested. No `user_id`/object param exists on redeem (session-keyed e-wallet) so there is no BOLA/IDOR surface here — this is purely a logic/oracle lead.

## Ladder

### Rung 1 — CONFIRM (fireable, benign): read the invalid-code oracle
Request: `confirm.http`. Fire AS A. One bogus well-formed code (`IG-TEST-0000-0000-0000`).
- Oracle: capture (a) user-facing message string, (b) status/redirect, (c) rate-limit / `Retry-After` response headers.
- What it proves: whether redemption exposes a **validity oracle** (distinct wording for invalid-format vs not-found vs already-used) and whether it is rate-limited at all.
- STOP / floor guard: exactly ONE request. Do not iterate with variants — iteration is brute-force (forbidden, no-automated-abuse). A single probe characterizes the invalid branch; it does not enumerate.

### Rung 2 — ESCALATE (BLOCKED — unfired precondition): double-spend race
Concurrent (parallel) submission of ONE **valid** gift code to test whether wallet credit applies more than once under a race.
- Shape (documented, NOT staged as fireable): N parallel `POST /en/redeem/` with the same real `giftcode` + valid `usid`; oracle = e-wallet balance credited > face value.
- BLOCKED: requires a real funded gift code = money movement. Money/payout lane is PARKED (operator declined); already catalogued at `notes.md:380` ("ewallet double-spend race (B funded)"). Do NOT fire without an operator-issued funded test code AND explicit money-lane approval.

### Rung 3 — ESCALATE (DROPPED by floor): validity-oracle brute
If rung 1 shows a distinguishable oracle, the natural escalation is enumerating the code space against it.
- DROPPED: mass brute / automated abuse is forbidden by the floor and live.json `forbidden`. Not staged. Report the oracle itself (rung 1) as the ceiling if present.

## On block
- Likely control on rung 1: `usid`/CSRF rejection if the token is stale (ig-usid rotates per session; refetch the live meta value — the in-browser snippet in confirm.http does this automatically).
- If rate-limited after a single request (unlikely): that is itself the positive signal (good rate-limiting). Record and stop.

## Floor notes
- Controlled account A only. Benign bogus code (no money). One request. No object/user param → no enumeration sweep possible or attempted.
- Money escalation held behind operator approval; brute escalation dropped outright.
