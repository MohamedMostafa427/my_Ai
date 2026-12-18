# Runsheet: payment flow (checkout → /en/payment/ `process=pay` → PSP → return/IPN), 2026-12-15

**Status:** STAGED, nothing fired. Operator fires. Desk inputs: `recon/authed-crawl-2026-12-15/raw/crawl-20261215T121827Z.har`
(entries 185–742), `out-20261215T121827Z/bodies/{html/*payment*,js/*payment*}`, sibling `findings/finding-0{2,4,27}*.md`,
sibling `notes.md:425-450`, `runsheet-adyen-ipn-forgery-2026-06-13.md`.

## Identities (preflight: load `ig-authed-preflight`)
- **A = `gamer-e92adsdef4`** (uid 33296479, operator-owned, in the `./crawl.sh` CDP profile). Every Tier-1 fire runs as A.
- **B = `adnnin`** (uid 29394237). Real money and real payment methods, so it gets **no state-changing fires**. Tier 2 only, and only with an explicit per-action operator yes.
- Drive via `CDP_PORT=9333 ./crawl.sh` + `python3 -P recon/authed-crawl-2026-12-15/cdp.py eval ...` on the www tab. The recorder captures each request and response.

## What the desk established (2026-12-15)
| Fact | Source |
|---|---|
| `pay` body = `fullname,address,country_code,merchant_name,merchant_id,payment-platform,holderName,paypal_save,is_ajax_response,pi,bin,s_spm,ct,pp,ewallet(0/1),platform,platform_method,process,usid,ioBB[,f]`. No amount. | HAR #306/#342 |
| **Three independent client fields pick the method:** `payment-platform` (CARD/PAYPAL string), `platform` (12=Adyen, 5=PayPal), `platform_method` (1=card, 3=PayPal, 15=Apple Pay). | HAR #306 (CARD/12/1), #342 (PAYPAL/5/3) |
| Fees are per method: PayPal `percent 2.1`, Adyen card/Apple Pay `fix 0`. The order stores `plat_id` and `plat_fees_price` (PayPal order 190338592 = 7.95 = 2.1% × 378.52; card order 190338557 = 0.00). | `window.jsonPaymentMethods`, update_status JSON |
| Methods are seeded **per country** (EG → only ids 900/603/606 → methods 15/1/3). HiPay/PagBrasil/Caixa/Revolut/EWALLET templates exist in `payment.js` but are not offered. | payment HTML + `payment.js` |
| Card flow = `is_ajax_response=1` → JSON `{action:{type:redirect,url:checkoutshopper-live.adyen.com/.../threeDS/...}}` → return `GET /en/my-orders/{id}/?redirectResult=…` → 302 → order page. | HAR #306–#309 |
| PayPal flow = 302 → `paypal.com/agreements/approve?ba_token=` (billing agreement). The order (status 0) is created **before** approval. | HAR #342, #742 |
| The order is created at `pay` time with pack children (snapshot). The cart cap is "Maximum amount: $430". | HAR #284, #309 |
| ⚠ Raw HAR #309/#736 bodies hold the operator's own `p_pan` (BIN8+last4) **unscrubbed**. Add `p_pan` to `har_scrub.py` and re-scrub before any HAR leaves disk. | |

## Already CLOSED (do not re-fire without new evidence)
Amount/currency tampering (no amount field, sibling f04) · cart quantity neg/float/overflow/HPP (f02) · VAT select is cosmetic ·
`ewallet` is a 0/1 bool, balance server-side · deleteCard/deletePaypalAgreement/billing-address by id (f09, `WHERE id AND user_id`) ·
update_status cross-account and read-only (com2 L2) · pagbrasil_* verbs are context-blocked · FAKE method not seeded to customers (sibling f27 L2) ·
Adyen IPN `[accepted]` ack is unconditional, so the **ack alone proves nothing** · cancel_preorder is a refund (⛔).

---

## Tier 1: fire now (no money moves, A only, owned objects only)

Setup S0: in A's cart keep **one cheap line** (prod 3306 qty 1, ~$2.14) so every rung creates a tiny pending order. Record the A order list before you start.
Each rung below creates **one pending order** and stops before any PSP approval. Never approve at PayPal or complete 3DS in Tier 1.

### P1: fee/method binding mismatch (`payment-platform` ≠ `platform`/`platform_method`)
Hypothesis: the router reads `payment-platform`, but fees and `plat_id` come from `platform_method` (or the reverse). Then a PayPal checkout is booked at the Adyen 0-fee rate.
- **R0 baseline (done):** PAYPAL/5/3 → 302 PayPal, fees 2.1%. CARD/12/1 → Adyen JSON, fees 0.
- **R1** (single var `platform_method` 3→1): `payment-platform=PAYPAL&platform=5&platform_method=1`.
- **R2** (single var `platform` 5→12): `payment-platform=PAYPAL&platform=12&platform_method=3`.
- **R3** (both): `payment-platform=PAYPAL&platform=12&platform_method=1`.
- **Oracle per rung:** (a) the response: 302 to `paypal.com/agreements/approve` vs Adyen JSON vs error. (b) The new order's `update_status` JSON: `plat_id`, `plat_fees_price`, `formatted_payment_method`, `order_price`.
  **Vulnerable** = PayPal redirect **and** `plat_fees_price:"0.00"` (or `plat_id:12` with the PayPal agreement).
  **Safe** = an error, or a consistent `plat_id:5` with the 2.1% fee.
- **Stop:** abandon at the PayPal page. Don't approve.
- **Ceiling (⛔ money, operator yes required):** one PayPal approval on the $2 order to show that the charged amount omits the fee. Honest band is **Low** (a 2.1% fee loss). Report it at that level.

### P2: per-country method allowlist (`platform_method` not seeded for the user's country)
Hypothesis: the server trusts `platform_method` and does not check it against the seeded `jsonPaymentMethods` for the billing country.
- **R1 (decisive, one request):** `payment-platform=CARD&platform=12&platform_method=2` (an id that is not seeded).
  **Safe** = an error such as "method unavailable" with no order created, which **closes P2 and the sibling FAKE layer-2 gap together**.
  **Vulnerable** = an order is created with `plat_id`/method 2.
- **R2 (only if R1 is vulnerable):** a bounded walk of `platform_method` ∈ {4…14}, **≤11 requests, ~1/3 s**, to identify each method by its response shape. If one is FAKE (`payment.js` `canDisplayFakePayment`), send it **only with `fake_status=Refused` or `Pending`**, never `Captured`.
- **Ceiling:** an unseeded/test PSP is reachable by customers. FAKE + `Captured` would be Critical, but that is ⛔ (free goods). Stop at Refused/Pending and report.

### P3: Adyen IPN forgery on an OWNED pending Adyen order (non-delivering), the highest ceiling
Hypothesis: `/lib/ipnAdyen.php` processes `notificationItems` without verifying `hmacSignature` (sibling docs: "Adyen documents no HMAC step").
The sibling never had an owned pending Adyen order. It can now be made.
- **S3 setup (operator, ~1 min):** as A, Card → enter the operator's own card in the Adyen drop-in (**operator types; Claude never enters card data**) → reach the 3DS challenge page → **stop** (no 3DS approval). Order X = "payment in progress". Also create control order C the same way, or use the S0 cheap PayPal order as a control.
- **R0:** `GET https://www.instant-gaming.com/lib/ipnAdyen.php` → is it still live (200 `[accepted]`)? If 404/401, P3 is dead; log it and stop.
- **R1 (non-delivering, single var = an unsigned body):**
  ```
  POST /lib/ipnAdyen.php   Content-Type: application/json
  {"live":"true","notificationItems":[{"NotificationRequestItem":{"eventCode":"AUTHORISATION","success":"false",
   "merchantAccountCode":"InstantGamingUSD","merchantReference":"<X>","pspReference":"IGQA0000000000X1",
   "amount":{"value":<X order_price×100>,"currency":"USD"},"reason":"igqa-refused-test","additionalData":{}}}]}
  ```
  Fire **from the operator's terminal (curl)**, not the browser session. An IPN carries no cookies.
- **Oracle:** X `update_status` before and after (poll at 0/1/5 min) plus the order page. **Vulnerable** = X goes to the refused state (status 6, or a `reason` text) while C is untouched. **Safe** = X stays "payment in progress" until its own 3DS times out.
  False-positive trap: the abandoned 3DS can also expire on its own. Fire within ~1 min of S3 and compare against C, which was created at the same time.
- **R2 (only if R1 is safe):** the same body with `merchantReference` = the **pspReference-free** variant and `additionalData.hmacSignature:"AAAA"`. This separates "no HMAC check" from "HMAC checked only when present".
- **Ceiling:** ⛔ never send `success:"true"` without an explicit operator yes **and** a plan to ask IG to void the order. The R1 flip alone proves the control gap (unauthenticated payment-state injection, CWE-345). The validator sets the band.

### P4: return-handler order binding (`/en/my-orders/{X}/?redirectResult=<Y's>`)
Hypothesis: the return handler posts `redirectResult` to Adyen `/payments/details` and applies the result to the **path** order X without checking `merchantReference == X`.
- **Setup:** two A card orders X and Y, both at 3DS. The operator **fails/cancels** 3DS on Y. Capture Y's return URL `redirectResult` from the `crawl.sh` flows (the raw .flows file; the HAR scrubber redacts it), but **do not let the browser follow Y's return**. Drop it, or copy it from the recorder before the redirect lands.
- **R1:** `GET /en/my-orders/<X>/?redirectResult=<Y's value>` as A.
- **Oracle:** X's state/`p_pan`/pspRef now reflects Y's refused result = **binding gap**. Safe = an error or no change on X, with Y unaffected.
- **Ceiling:** ⛔ a successful $2 Y applied to an expensive X = goods underpaid. Proving that needs an operator money yes plus a void request to IG. The refused-result flip is the non-money proof.

## Tier 2: ⛔ money-gated (explicit operator yes per action, B/real funds involved)
- **P5 ewallet double-spend race:** B has a funded partner ewallet. Two concurrent `pay` with `ewallet=1` on an EWALLET-only cart (total ≤ balance) → two orders, one debit? Needs a single-packet race (2 requests only) on the cheapest item. Duplicate delivered keys must be reported and voided. **Rated the strongest Critical-class business-logic lead, but it spends real balance.**
- **P6 currency switch mid-PayPal:** init PayPal at USD → `GET /en/settings/?currency=<low-value>` → approve the BA → which currency was charged? Bound to the $2 item.
- **P7 promocode `?promocode=` HPP / stack / consumed-code reuse** (sibling H-BL-01): GET renders only, so it is safe, but it **needs a valid code from the operator**.

## Fire order
P2-R1 (1 req) → P1 R1/R2/R3 (3 req) → [S3 setup] → P3 R0/R1 → P4. Stop the whole lane and write back on the first confirm.
Cleanup: the pending orders auto-expire. List their ids in evidence. Don't cancel via verbs.
Evidence: `evidence/payment-flow-2026-12-15/<ts>-<P#-R#>.{req,resp}.json` + `update_status` snapshots.

---
## RESULTS
### P2-R1 fired 2026-12-15 14:24:30Z, as A (uid 33296479, CDP window :9333; adnnin NOT used per operator)
- Setup: A's cart reduced to prod 3306 ×1 (€1.99 / $2.14). The seeded methods for THIS cart were `15/12 APPLE_PAY`, **`4/7 CARD`**, and `3/5 PAYPAL 2.1%`. Adyen card (1/12) was NOT seeded this time; the set changes with the cart.
- Sent: `payment-platform=CARD&platform=12&platform_method=2&is_ajax_response=1`, no card data (pi/bin empty).
- Response: `200 {"resultCode":"Refused"}`. **Order 190343900 created**: `plat_id:12` (Adyen), `payment_platforms_method_type:CARD`, `plat_fees_price:0.00`, `order_price:2.14`, status 0, not final.
- Read: the server routed a card payment to **Adyen (12)** although the seeded card provider for this cart was **platform 7**. The server does not enforce the seeded card provider. The stored record keeps only the method TYPE, so it is ambiguous whether `platform_method=2` was honoured or ignored.
- **Disposition: precondition CONFIRMED, not a finding.** Both providers have 0 fee, so there is no economic delta. The gap makes P1 (fee mismatch) live.
- Next single-variable rungs (NOT fired, need operator yes): **P2-R1b** `platform_method=999` (is it ignored entirely?) → **P1-R1/R2/R3** (PayPal routing with card ids: is the 2.1% fee dropped?).
- Side effects: 1 pending order (190343900, $2.14, expires itself). 1 refused attempt on IG's Adyen account. Keep the volume low, since refused attempts count in PSP risk stats.
- Note: A's PayPal order 190338592 now returns 404 "Oops" on update_status (it returned JSON at 12:21Z). It was likely purged after rejection. That is benign.
- Evidence: `evidence/payment-flow-2026-12-15/*-P2-R1.json`, `*-P2-R1-order-compare.json` (p_pan redacted). The recorder flows are in the crawl.sh window's capture.

### P2-R1b + P1-R1/R2/R3 fired 2026-12-15 14:26:49–14:27:09Z, as A (uid 33296479, CDP :9333 relaunched; recorder `raw/crawl-20261215T142630Z.flows`)
| Rung | Sent (payment-platform/platform/platform_method) | Response | Order | Read |
|---|---|---|---|---|
| P2-R1b | CARD/12/999 | 200 `{"resultCode":"Refused"}` | 190344013, plat 12, CARD, fee 0.00 | same as method 2 ⇒ `platform_method` is ignored/unvalidated on CARD |
| P1-R1 | PAYPAL/5/1 | 302 → paypal.com/agreements/approve | 190344018, plat 5, Paypal, **fee 0.04** (=2.1%) | fee follows `platform`; card method id has no effect |
| P1-R2 | PAYPAL/12/3 | 302 → /en/payment/ | none | PAYPAL string + Adyen platform rejected before order creation |
| P1-R3 | PAYPAL/12/1 | 302 → /en/payment/ | none | same rejection |
- **P1: REFUTED.** The server requires `payment-platform` and `platform` to agree, and computes the fee from `platform`. `platform_method` doesn't affect the fee or the routing. No way was found to book PayPal at the 0-fee rate.
- **P2: CLOSED, no impact.** `platform_method` is not validated, but it is also not used. Adyen (12) is accepted for CARD even when the seeded card provider is 7, probably because platform 12 is in the seeded set through Apple Pay. Both providers have 0 fee, so there is no economic delta and nothing to report.
  Alternate vector, only if new evidence appears: a cart or country where the seeded providers differ in fee or in risk screening, e.g. a seeded provider with a fee versus an unseeded one without.
- **Net-new for P3:** a `pay` with CARD/12 and empty card data creates an **owned Adyen order that stays status 0, non-final** (re-read 14:27:30Z: 190343900, 190344013 still 0, `status_update_expiration:null`). **This makes an owned pending Adyen order available WITHOUT the operator entering a card**, which removes the S3 setup.
  Confound: Adyen's own refusal webhook may still land. Before any P3 fire, re-read both orders after 15+ min. If they are still 0, use 190344013 as target X and 190343900 as control C.
- Pending test orders (all A, all unapproved/unpaid, left to expire): 190343900, 190344013 (Adyen), 190344018 (PayPal, BA token not approved).

### P3 fired 2026-12-15 (operator: "Yes, run P3"). X = 190344013, C = 190343900, both owned by A (uid 33296479)
- R0 14:28:18Z: `GET /lib/ipnAdyen.php` → `200 [accepted]` (live; the unconditional ack).
- Stability: X and C were both status 0, non-final, at 14:27:30Z and again at 14:42:15Z (pre-fire). Adyen's own refusal webhook never changed them.
- **R1 14:42:30Z:** `POST /lib/ipnAdyen.php` (curl, no cookies) with JSON `AUTHORISATION success:"false"`, `merchantReference:"190344013"`, `merchantAccountCode:"InstantGamingUSD"`, `amount 214 USD`, no `hmacSignature` → `200 [accepted]`.
- Polls of X vs C: T+0 (14:42:33Z), T+1 (14:43:37Z), T+5 (14:47:41Z) → **X unchanged (status 0, non-final), C unchanged.**
- **Disposition: refuted-inconclusive (no state change).** No flip, so no finding. The negative does NOT prove the HMAC is enforced: `merchantAccountCode` and the `merchantReference` format are GUESSES (no genuine Adyen notification sample exists), and the handler may drop them on account/reference mismatch before any signature logic runs.
- R2 (forged `hmacSignature`) NOT fired. Under the same reference uncertainty it can't add information.
- **Alternate vector / what would make P3 decisive:** ONE genuine signed Adyen notification for an owned order (the real `merchantAccountCode`, reference format and field set, as a positive control). That needs a successful micro card payment, so it is ⛔ money-gated and needs a per-action operator yes. It is also observable only server-side or in an Adyen dashboard, which we don't have. Treat it as parked unless IG supplies the format.
- Cheap follow-up: re-read X/C once ~30–60 min later (async IPN queue). A flip on X only would re-open the lead.

### P4 fired 2026-12-15 (operator: "Yes, run P4"), as A (uid 33296479). PSP = HiPay (platform 7), not Adyen
- Routing: at $2.14 / $6.42 / $10.70 / $21.40 the seeded card provider is **HiPay (7)**. Adyen card only appeared on the $378 cart, and I didn't raise the stake to get it. P4 tests the same property (is the return handler bound to the order?) on HiPay.
- Interceptor `execution/p4_intercept.py` (CDP Fetch, A's tab) armed 14:50:56Z. The operator typed their own card (Claude entered none) and declined 3DS.
  - 14:54:41Z pay submit `POST /en/payment/` (continued) → creates **Y = 190345380** (plat 7).
  - 14:55:39Z PSP return **`GET /en/payment/?orderid=190345380&amount=2.14&currency=USD&hash=<40-hex>`**, Referer `eu-prod.oppwa.com` (HiPay via ACI/oppwa). It was **captured and failed**, so IG never received it.
- Pre-state at 14:56:06Z: **Y already final (status 6 refused, Visa, p_pan set) even though its return never reached IG.** The order state comes from HiPay server-to-server, not from the browser return. X 190343900 and C 190344013 were status 0.
- **R1 14:56:17Z:** the return URL with `orderid` → X (190343900), all else including `hash` identical → renders the plain payment page. X unchanged (status 0, no card data) at T+0 and T+2 min.
- **R2 14:56:30Z (positive control):** the untouched Y return URL → the identical plain payment page. Y unchanged (already final).
- **Disposition: REFUTED.** The browser return (`orderid/amount/currency/hash`) is not authoritative for order state. The HiPay refusal settled Y through the server-to-server channel before the return arrived, and a valid and a tampered return render identically with no state effect. So the `amount` in the return URL is also not a tampering vector.
  Residual (unobserved, money-gated): the return handling on a SUCCESSFUL payment. Also the Adyen redirectResult variant, which needs the $378-tier cart, so I didn't fire it.
- P3 re-check 14:58:31Z (T+16 min after the forged IPN): X/C 190344013/190343900 are still status 0, so no delayed flip.
- Evidence: `evidence/payment-flow-2026-12-15/*P4*` (hash and card fields redacted). The raw captured URL stays only in the session scratchpad.

### Money test P6 (currency switch mid-PayPal), 2026-12-15 15:24Z. ABORTED by operator before approval, nothing charged
- Operator chose P6 (cap $2.18). Order **Z = 190346765** created as A (PAYPAL/5/3): USD 2.18 (fee 0.04), status 0.
- `GET /en/?currency=CZK` switched the session (payment page showed 48.77 Kč). **Z's stored record stayed USD 2.18**, so the order snapshots its currency at creation.
- The PayPal approval page was opened in A's window. **The operator declined to sign in to PayPal ("not gonna sign my paypal"), so the test was stopped.** No billing agreement was approved and no charge was made.
- Cleanup 15:2xZ: tab moved off PayPal, A restored to USD (payment page $2.14), `userPaypalAgreements` = 0. Z remains unpaid (status 0) and will expire.
- **Disposition: UNREACHED (operator declined the spend).** The only observed half: the order record snapshots currency at creation and is unaffected by a later session switch. The charge-time currency is untested.
- Remaining money lanes (card success path, ewallet race) also need the operator to spend, so treat them as parked unless the operator chooses otherwise.

### Follow-ups after the money lanes were parked (2026-12-15 ~15:35–15:50Z, A only, no money)
- **PagBrasil/PIX via the unseeded-platform gap: DEAD at the desk.** PIX/PagBrasil order creation needs `pagbrasil_cpf` (a Brazilian government taxpayer ID; Claude won't enter a real or fabricated one on prod). The PagBrasil platform id isn't exposed client-side, and the sibling recorded that `ipnPagBrasil` rejects junk. Not staged.
- `order_mat` (historyDetails.js) = a conversion-tracking flag setter (`is_tracked`). Low value, skipped.
- **Invoice chain (unblocks next-pass 6b):** `GET /en/my-orders/?order=download_invoice&order_id=` serves a TCPDF 8.92.1 PDF for **unpaid** (Z 190346765) and **refused** (Y 190345380) orders. A `pay`-created pending order snapshots the selected billing address, so a NEW order with a marker address needs NO money.
  - A marker address 23868891 (`IGQA<b>N1</b>Z` / `IGQA<i>A1</i>Z {{7*7}}`, AX) was stored raw and auto-selected. Pending PayPal order **W = 190348106** was created and never approved.
  - W invoice Customer block prints `IGQA<b>N1</b>Z` / `IGQA<i>A1</i>Z {{7*7}}` **literally**. The font set is identical to the baseline (FreeSerif, Helvetica, Helvetica-Bold), so there is no HTML interpretation and no template eval.
  - **Disposition: REFUTED** (billing name/address are escaped/plain-text in the invoice). No `<img>`/SSRF rung, because the benign rung shows no HTML context.
  - Restored: 23867810 re-selected, marker 23868891 deleted (A's book = 1 address, as before).
  - Evidence: `evidence/payment-invoice-chain-2026-12-15/`.
- **Bypass attempt (operator: "try to bypass it"), ~15:55Z:** marker 2 (23868906) with name `IGQA&lt;b&gt;N2&lt;/b&gt;Z` (named entities) and address `IGQA&#60;i&#62;A2&#60;/i&#62;Z ＜u＞F2＜/u＞` (numeric entities + full-width brackets) → new pending order **V = 190348247** (PayPal, never approved). The invoice prints the entities **literally**, and the full-width brackets as blank glyphs (not folded to `<`). Fonts are identical to the baseline.
  **No post-escape decode, no Unicode normalization: the escaping HOLDS. REFUTED (bypass).** Restored: 23867810 selected, 23868906 deleted.
  Not tried, and why: the quote/attribute context doesn't exist (the value is text content); TCPDF `<tcpdf>` calls need HTML parsing, which isn't happening; country prints from an allowlisted code. The other invoice inputs (product title, numbers) are IG-controlled.
