# ACCE-01 — downloadPartnerInvoice: non-partner reads a partner-only financial document (BFLA)

**Class:** access-control — **BFLA** (function/role-level), NOT pure IDOR. Fireable NOW with controlled A+B.
**Status:** STAGED (desk). Operator fires. Hunter sent nothing.
**Score:** 7/10 (impact H × exploitability H × evidence M).

## Surface + evidence pointer
- Endpoint: `GET https://www.instant-gaming.com/en/partnership/?process=downloadPartnerInvoice&paymentId=<ID>&v=<ts>` (GET, no `usid`).
- JS sink: `recon/changewatch-2026-12-16/live/ig-igv2-js-en-partnership-3516b901.js:22`
  `downloadInvoiceUrl(paymentId,paymentFile){return window.location.origin+window.location.pathname+'?process=downloadPartnerInvoice&paymentId='+paymentId+'&v='+new Date().getTime();}`
  bound `:href` over `v-for` partnerPayments. The URL is built client-side; no server token rides it.
- B owns `paymentId=32900` (`is_paid:true`, `user_id:29394237`): `recon/authed-crawl-2026-12-15/out-20261215T144634Z-b/bodies/html/www.instant-gaming.com_en_partnership_.e8e6de0a7ed5.html:4967` (`window.partnerPayments=[{"id":32900,"user_id":29394237,...}]`).
- Corroborating (UNVERIFIED) live 200: `recon/authed-crawl-2026-12-15/out-20261215T142630Z/requests.tsv:97`
  `GET 200 .../en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v=1797346153256` — surrounding beacons in the SAME capture (L90/L100-103) carry `uid=33296479` = account **A** (non-partner, whose own partnership page is the empty enrollment view). The 32900 URL could only have come from B's page replayed into A's session, and it returned 200. Body not captured → strong lead, not proof.

## Identity / precondition
- Attacker = **A** (`gamer-e92adsdef4`, uid 33296479) — NON-partner (`window.isPartner=false`, `partner.status:"INACTIVE"` on A's own partnership page, `out-20261215T142630Z/.../partnership_.5a7a2e377046.html:4596`).
- Victim document = **B's own** invoice 32900 (operator-owned). **Zero third-party PII** at the confirm rung.
- No new funds, no PayPal, no money movement — this is a READ of a document B already holds.

## Why this is NOT dead ground
- Dead-ground §B labels downloadPartnerInvoice "UNREACHED (HOLD-ASK-OPERATOR, IDOR), needs 2nd funded partner." That conflates the IDOR (cross-partner paymentId) escalation with the **function-level** question. The www-authz desk pass concluded "role-gate-not-IDOR, analyze false-positive" — a DESK inference that DIRECTLY CONFLICTS with the L97 live 200 from A's session. **This conflict has never been resolved by firing.** Rung 1 (A reads B's OWN 32900) needs no 2nd partner and tests a DIFFERENT, unfired question: is the verb gated on partner-role at all?
- Distinct from refuted `switchPartner&userId` BOLA (different verb/key, no context switch needed) and from refuted my-orders/CSRF leads.

## Hypothesis
`downloadPartnerInvoice` streams the invoice PDF keyed only on `paymentId`, with no check that the caller is (a) a partner [function gate] or (b) the owner of that payment [object gate]. A non-partner A downloading B's partner invoice proves the function gate is absent.

## Single variable
Requesting identity: **B (owner) → A (non-partner)**. `paymentId=32900` held constant.

## Baseline (owner) — run in B's logged-in tab
```js
fetch("https://www.instant-gaming.com/en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v="+Date.now(),{credentials:'include'})
  .then(r=>r.status+" ct="+r.headers.get('content-type')+" len="+r.headers.get('content-length'))
  .then(console.log)
```
Expected: `200 ct=application/pdf len=<non-trivial>` = B's real invoice. Establishes owner baseline.

## Confirm (single variable: identity B→A) — run in A's logged-in tab
```js
fetch("https://www.instant-gaming.com/en/partnership/?process=downloadPartnerInvoice&paymentId=32900&v="+Date.now(),{credentials:'include'})
  .then(r=>r.status+" ct="+r.headers.get('content-type')+" len="+r.headers.get('content-length'))
  .then(console.log)
```

### Oracle (per VALIDATORS / web-api-pentesting BFLA)
- **Signal = real:** A (non-partner) gets `200` + `content-type: application/pdf` with length matching the baseline → function-level authz missing (a non-partner downloaded a partner-only financial document). Diff vs A-reads-own baseline (A has NO invoices, so the owner-baseline is B's). Mandatory logged-out negative control below.
- **True negative:** `403` / `302 → enrollment` / `200 text/html` enrollment page / `404` → role or object check present. Log refuted, go to On-block.

## Escalation ladder (operator fires in order; stop at first oracle fire or first failure)
| rung | request (in-page fetch, credentials:'include') | oracle | stop condition |
|---|---|---|---|
| R0 negative control | logged-out incognito: same GET 32900, no session | MUST be denied (302/403) | if 200 PDF logged-out → even worse (unauth), record and stop |
| R1 confirm | A fires 32900 (above) | A gets 200 + application/pdf = BFLA | fires → this IS the controlled-account finding; stop for severity, R2 only to remove doubt |
| R2 role-purity | **D** (`gamer-26e8c53`, fresh throwaway, never a partner) fires 32900 | same 200 + PDF | removes any "A had lingering partner context" doubt; stop |
| R3 cross-partner (**HOLD-ASK-OPERATOR — IDOR**) | B fires ONE adjacent id `32901` (not in B's partnerPayments) | 200 + application/pdf for a non-owned id = cross-partner financial-PII read | **HARD FLOOR:** fire exactly ONE foreign id; on first foreign 200 capture only status/ct/len (header-only, redacted), STOP. No second id, no sweep. This rung is pure IDOR → do NOT fire without explicit operator approval. |

## On-block (next single-variable experiment)
- If R1 blocks (403/redirect): role gate fires but object check may still be absent → R3 (as B, foreign id) tests object-level directly. One variant.
- If R3 blocks but R1 passed: object check present, role check absent → still a BFLA finding at the R1 ceiling. Try ONE `paymentId` format variant (`032900` zero-pad / string) only if type-confusion is plausible; else log refuted.
- Dispatch variant (card bypass): `process=DownloadPartnerInvoice` casing — one variant, only if the plain verb 404s.

## Floor
operator_fires:true. Controlled accounts A/B/D only. GET, no state change, no money movement. R1/R2 read B's OWN document (operator-owned) — zero third-party PII. R3 is one-shot header-only and HOLD-ASK-OPERATOR. Never set severity/confirmed — validator decides.
