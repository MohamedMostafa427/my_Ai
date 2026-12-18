# Runsheet — Order-bound IDOR/BOLA cluster (www) — ⛔ HALTED 2026-12-10

> ⛔ HALTED by operator ("ignore all the idor in this app") — IDOR/BOLA class dropped this engagement. T2 refuted; T3/T1 not completed. Do NOT execute this runsheet without new direction. See notes.md + journal for the halt record and the preserved saveBillingAddress shape-correction.

## (original staged plan below — retained for reference only)

Lane chosen by operator (2026-12-10): provision ONE minimal order on controlled **A** to unlock the order-scoped verb `update_status`. While doing so, also test the two leads that (per live bundle shapes) do NOT need the purchase.

## Floor (this runsheet)
- Controlled accounts ONLY: **A** (uid 33257291) owns the victim object; **B** (uid 33257714) is the attacker. Never a real user's object.
- Operator fires every request, through Burp (proxy ON for ALL authed traffic — no blind traffic).
- ONE legitimate purchase, operator's OWN payment method — not payment abuse. Buy the cheapest key; DO NOT reveal/redeem it (not needed; the order object exists on purchase; revealing voids refund).
- Prove each authz break with the MINIMAL, reversible, non-money-moving change. `deleteBillingAddress` cross-user and any refund/fulfillment/money-moving status transition are **DESTRUCTIVE — do not fire**.
- STOP on first third-party PII: capture ONE redacted record, then stop. No enumeration / cursor-walking / id-guessing against strangers. We prove the pattern on A's own captured id.
- Discovery ≠ validation: on CONFIRM, an independent validator replays the PoC and observes the oracle (8-gate); severity set by SEVERITY-RUBRIC reach→band, not by the finder.

## Exact request shapes (extracted from recon/js-2026-12-10/ bundles — RE-CONFIRM live)
All POST; `usid` = the FIRING session's own `ig-usid` (meta[name=ig-usid]) — B uses B's usid, targeting A's object id. The IDOR is object-id-based, not CSRF.

1. **update_status** — `ig-igv2-js-en-payment.js`
   `POST {window.historyListingUrl}{orderId}/`  body: `process=update_status&current_statuses=String(orderStatus)&usid=...`
   (order-status poll/read; orderId lives in the PATH)
2. **fetchMoreSales** — `ig-igv2-js-en-partnership.js`
   `POST <partnership page URL>`  body: `process=fetchMoreSales&lastOrderId=Math.min(...mainOrderIds)&usid=...` → `{lastSales:[...]}`
3. **selectBillingAddress** — `ig-igv2-js-en-account.js`
   `POST {window.accountHref}`  body: `process=selectBillingAddress&address_id=<addressObject.id>&usid=...`
4. **saveBillingAddress** — same file
   `POST {window.accountHref}`  body: `process=saveBillingAddress&current_address=<OBJECT {id?,billing_name,billing_country,...}>&usid=...`
   (OBJECT shape — NOT the flat fullname/address/country_code the 2026-12-09 pass sent and mislabeled "needs checkout")
5. **deleteBillingAddress** — same file — `address_id` — ⚠ DESTRUCTIVE, REFERENCE ONLY.

## Operator setup (physical, Burp up)
0. Burp intercepting www.instant-gaming.com. Confirm no blind traffic.
1. Log in **A** (proxied). Clear new-device/Steam-Guard gate via A's OWN mail.tm inbox (`tools/mailtm.py`) → `/en/verify-device/<uid>-<hex>/`.
2. In the A console, read + record: `window.historyListingUrl`, `window.accountHref`, the partnership page URL, and A's `ig-usid`.
3. Log in **B** in a separate proxied context; record B's `ig-usid`, `window.historyListingUrl`, `window.accountHref`.

## T3 — Billing-address BOLA  (NO purchase needed — do FIRST, cheapest)
- Setup: from A's account billing UI, add an address (correct `current_address` object shape) → capture **A's address_id** + the object schema. Baseline guard: confirm B cannot see A's address in B's own account.
- Rung 0 (read oracle): from **B**, `selectBillingAddress&address_id=<A's id>` (+B usid). Oracle: success + A's address PII surfaced to B (in the response or B's subsequent account render) = **BOLA read of PII**.
- Rung 1 (write, reversible ONLY): from B, `saveBillingAddress&current_address={id:<A's id>, ...one changed field...}` → reload A → changed? Then RESTORE immediately. Skip if not cleanly reversible.
- ⚠ Address = PII → one redacted proof, stop. Never fire `deleteBillingAddress` cross-user.

## T2 — fetchMoreSales affiliate-sales enumeration  (NO purchase needed)
- A/B are auto-affiliates with ZERO sales → any non-empty `lastSales` for them = sales they don't own = leak.
- Fire: from **B**, `fetchMoreSales&lastOrderId=<high real cursor, e.g. A's new orderId or a known-large id>&usid`. Oracle: `data.lastSales` non-empty → BOLA read of other affiliates' sales (buyer PII + amounts + order ids).
- ⚠ First real third-party sale → ONE redacted capture, STOP. No cursor-walking.

## T1 — update_status order IDOR  (NEEDS the purchase — the top prize; M-0002 action-subpath)
- Purchase: cheapest key on **A**, own payment, DON'T redeem. Capture checkout → A's **orderId** + confirm `historyListingUrl`.
- Baseline A: from A, fire `update_status` on A's own orderId → capture the RESPONSE fields (what data `update_status` returns = what B would leak).
- M-0002 false-positive guard: from **B**, GET A's order via the normal order-history/detail view → expect not-owned (403 / redirect / empty). This is what makes an action 200 a real break.
- Rung 0 (read oracle): from **B**, `POST {historyListingUrl}{A-orderId}/ process=update_status&current_statuses=0&usid=<B>`. Oracle: 200 + A's order status/data returned to B = **cross-user order read (BOLA)**.
- Rung 1 (write oracle, non-destructive ONLY): from B, same with a DIFFERENT `current_statuses` → reload A → status changed? Only if the transition is cosmetic/reversible. If it could move money / trigger fulfillment / refund → DO NOT fire; stop at read.
- Oracle table: foreign-id → {200+A's data = vuln read ; 403/404/own-only = scoped}. Victim(A) reflects B's write = vuln write.

## Evidence / write-back
- Persist baseline + each modified req/resp raw + HAR + before/after screenshots to `evidence/order-idor-2026-12-10/`, with timestamps.
- On CONFIRM: independent validator (clean context) replays + observes oracle → 8-gate → severity (reach-based). Report at demonstrated ceiling.
- Disposition → `hunt-memory/journal.jsonl` + `notes.md`; if the action-subpath mechanic lands, append to arsenal **M-0002** `## Live results`.
