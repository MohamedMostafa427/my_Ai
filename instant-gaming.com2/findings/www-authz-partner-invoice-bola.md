# Staged lead — Partner invoice BOLA/BFLA (downloadPartnerInvoice)

- **Class:** access-control (BOLA + BFLA on a financial document)
- **Status:** STAGED — operator fires. Nothing sent by the hunter.
- **Date staged:** 2026-12-16
- **Endpoint:** `GET https://www.instant-gaming.com/en/partnership/?process=downloadPartnerInvoice&paymentId=<ID>&v=<ts>`
- **Verb dispatcher:** single entry `/en/partnership/`, `process=downloadPartnerInvoice`, GET, form-less. `v` = cache-buster (`new Date().getTime()`), authz-irrelevant.
- **Owner key:** `paymentId` — a **global, incrementing** DB id for a partner payout invoice (B owns `32900` and `32262`; the gap shows ids are shared across all partners, not per-partner). Rides in the query string. **No `usid`/CSRF token on this GET** (confirmed in JS + captured request line 97).

## Evidence on disk (real request shapes — not invented)

- JS sink: `recon/changewatch-2026-12-16/live/ig-igv2-js-en-partnership-3516b901.js` →
  `downloadInvoiceUrl(paymentId,paymentFile){return window.location.origin+window.location.pathname+'?process=downloadPartnerInvoice&paymentId='+paymentId+'&v='+new Date().getTime();}`
  Template binds `:href="downloadInvoiceUrl(payment.id, payment.file)"` over `v-for="payment in partnerPayments"`.
- B's inline data (owns the objects): `recon/authed-crawl-2026-12-15/out-20261215T144634Z-b/bodies/html/www.instant-gaming.com_en_partnership_.e8e6de0a7ed5.html` L4967:
  `window.partnerPayments = [{"id":32900,"user_id":29394237,"created_at":1795516040,"is_paid":true,"paid_at":1795518575,"cancelled_at":null,"payment_method":"paypal","amount":"300.00","currency":"USD"},{"id":32262,"user_id":29394237,...}]`
- **Corroborating live signal (unverified):** `recon/authed-crawl-2026-12-15/out-20261215T142630Z/requests.tsv` L97:
  `GET 200 .../en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v=1797346153256`
  Surrounding beacons in the SAME capture (L90, L100-103) carry `uid=33296479` / `exuid=33296479` / `customerStatus=Visitor` = **account A (non-partner)**. A's own partnership page is the enrollment view (`window.isPartner = false`, `partner.status:"INACTIVE"`, `out-20261215T142630Z/.../partnership_.5a7a2e377046.html` L4596/L4631), so `partnerPayments` is empty for A — the `32900` URL could only have come from B's page replayed into A's session, and it returned **200**. Body not captured (binary PDF), so this is a strong lead, **not** a confirmation. Re-fire with body + content-type capture.

## Net-new vs refuted set (journal + MEMORY)

DISTINCT verb/param, not covered by dead ground:
- `switchPartner&userId` BOLA — B-gated, refuted-as-unreachable: different verb (context switch), different key (`userId`), needs you to be switchable into the target. **This lead keys on `paymentId` directly — no switch needed.**
- money/payout lane PARKED (transfer_money / fetchMoreSales / remuneration) — those are **money-movement** actions needing a funded order / PayPal sign-in the operator declined. `downloadPartnerInvoice` is a **read** of an already-existing invoice document; B already holds paid invoices (`32900 is_paid:true`), so it needs no new funds and no PayPal step. Overlaps the "partnership" surface but is a different action class.
- my-orders IDOR / support IDOR / CSRF(usid) / wishlist sort — unrelated endpoints.

## Reachability / identity model

- Only **B** (`ladnnin`, uid 29394237) is a partner and owns invoices. Cross-*partner* enumeration needs a second partner we don't control → the real-foreign-doc rung (rung 3) is a one-shot, redact-and-stop.
- But the cleanest proof needs **no second partner**: have a controlled **non-partner** (A uid 33296479, or D uid 33301295) request **B's own** `paymentId=32900`. Victim object is operator-owned (B), attacker is operator-owned (A/D) → pure controlled-account BFLA/BOLA, zero third-party PII. This is exactly what L97 suggests already happened.

---

## Ladder (operator fires each rung in order; stop at the first oracle that fires or the first rung that fails)

All requests are in-page `fetch(url,{credentials:'include'})` run in the Chrome profile logged in as the named identity. Cookies ride automatically — never paste real cookies. Raw-HTTP equivalents are in the staged dir with `{{X_COOKIE}}` placeholders.

### Baseline (legitimate owner) — `baseline.http`
Identity: **B** (partner, owns 32900).
```
GET /en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v=1797400000000 HTTP/2
Host: www.instant-gaming.com
Cookie: {{B_COOKIE}}      # PHPSESSID + auto + ig-usid for B's session
Accept: application/pdf,*/*
```
fetch (run while logged in as B):
```js
fetch("https://www.instant-gaming.com/en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v="+Date.now(),{credentials:'include'}).then(r=>r.status+" "+r.headers.get('content-type')+" len="+r.headers.get('content-length'))
```
**Expected:** `200` + `content-type: application/pdf` (or octet-stream), non-trivial length = B's real invoice. Establishes the owner baseline.

### Rung 1 — minimal confirm, controlled accounts only — `confirm.http` (BFLA/BOLA, no third party)
Single variable changed vs baseline: **the requesting identity** (B → A). Same `paymentId=32900` (B's own, operator-owned).
Identity: **A** (`gamer-e92adsdef4`, uid 33296479, NON-partner).
```
GET /en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v=1797400000001 HTTP/2
Host: www.instant-gaming.com
Cookie: {{A_COOKIE}}      # A's session (non-partner)
Accept: application/pdf,*/*
```
fetch (run while logged in as A):
```js
fetch("https://www.instant-gaming.com/en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v="+Date.now(),{credentials:'include'}).then(async r=>r.status+" "+r.headers.get('content-type')+" len="+r.headers.get('content-length'))
```
**Oracle (confirm):** `200` + `content-type: application/pdf` and length matching the baseline → A (a non-partner) downloaded B's partner invoice = missing role gate AND missing object-ownership check. This is the clean controlled-account proof (victim doc is operator-owned B).
**Stop / floor guard:** the leaked doc is B's own (operator-owned) — fine to open for the diff. Do NOT proceed past this rung if it already proves the authz gap and you only need controlled-account impact. Save response headers + first bytes to `evidence/`; this IS the finding's core artifact.
**Refute:** `403` / `302 -> enrollment` / `200` text/html enrollment page / `404` → role or object check present; go to on-block.

### Rung 2 — role-gate variant with throwaway — `rung-2.http`
Only if rung 1 is ambiguous (e.g., A has some lingering partnership context). Repeat rung 1 as **D** (`gamer-26e8c53`, uid 33301295, fresh throwaway, never a partner) to remove any doubt that the requester is wholly unprivileged.
```
GET /en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v=1797400000002 HTTP/2
Host: www.instant-gaming.com
Cookie: {{D_COOKIE}}
Accept: application/pdf,*/*
```
**Oracle:** same as rung 1. **Stop:** controlled doc; stop once role gate shown absent.

### Rung 3 — cross-partner impact (one foreign doc, redact, STOP) — `rung-3.http`
Only fire if rungs 1-2 confirm the object check is absent AND the operator wants the cross-tenant severity demonstrated. Shows the real blast radius: a DIFFERENT partner's invoice.
Identity: **B** (partner). Change the single variable to an **adjacent id B does not own** — `32901` (B owns 32900; 32901 is the immediate neighbour, almost certainly another partner or non-existent). ONE id only.
```
GET /en/partnership/?process=downloadPartnerInvoice&paymentId=32901&v=1797400000003 HTTP/2
Host: www.instant-gaming.com
Cookie: {{B_COOKIE}}
Accept: application/pdf,*/*
```
**Oracle:** `200` + `application/pdf` for `32901` (an id absent from B's `partnerPayments`) → cross-partner financial-document read (foreign partner name/address/payout amount/method = PII).
**Stop / floor guard (HARD):** fire **exactly one** foreign id. On the first foreign `200`, STOP immediately. Do **not** open, parse, store, or transmit the PII beyond: HTTP status, `content-type`, `content-length`, and the fact the id is not B's. Record a single **redacted** existence proof (header-only). NO enumeration, NO sweep, NO second id. If `32901` returns `404`/`403` (gap/owned-check), do NOT walk the range — log and stop; the controlled-account proof from rung 1 already stands as the finding.

---

## On block

- **Likely control:** server-side role check (`isPartner`/`partner.status==ACTIVE`) on the dispatcher, OR per-object `payment.user_id == session.user_id`.
- **If rung 1 blocks (403/redirect):** the role gate fires but the object check may still be absent — rung 3 (as B, foreign id) tests object-level directly. One single-variable variant.
- **If rung 3 blocks (403/404) but rung 1 passed:** object check present, role check absent → still a BFLA finding at rung-1 ceiling (a non-partner reading a partner's own doc). Try one `paymentId` format variant (string / zero-pad `032900`) only if a type-confusion bypass is plausible; else log refuted.
- **Decode/dispatch variants** (card bypasses): `process=DownloadPartnerInvoice` case, trailing params — one variant each, only if the plain verb 404s.

## Severity ceiling (validator sets final)

Rung-1 ceiling: non-partner reads a partner's financial invoice (BFLA) — Medium/High. Rung-3 ceiling: cross-tenant financial-PII disclosure over a global sequential id (enumerable in principle) — High (P2), possibly higher if the id space is trivially walkable. Report at demonstrated height only; the global-sequential id is noted as enumerable but is NOT enumerated (floor).

## Floor notes

operator_fires:true — hunter staged only. Controlled accounts A/B/D only. GET, no state change, no money movement, no destructive action. One foreign object max at rung 3, header-only redacted proof, then stop. No-exfil honoured. Benign (document existence, not content harvest).
