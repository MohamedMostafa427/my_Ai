# www billing-address BOLA (selectBillingAddress / deleteBillingAddress via address_id) — DEAD GROUND

**Class:** IDOR/BOLA (access-control) · **Host:** www.instant-gaming.com (in scope) · **Date:** 2026-12-16
**Disposition:** NOT WORTH FIRING — refuted 2026-12-15 (journal line 79 + next-pass-plan line 46). No new evidence to re-stage.

> Floor rule 6: refuted ground needs **named new evidence** before re-staging. None exists. This file is a
> desk record of the pinned request shapes + the refutation, plus `deleteBillingAddress` carried as an
> unfired destructive precondition. Do **not** fire the ladder below unless the "re-open gate" is met.

---

## Candidate

- **Endpoint:** `POST https://www.instant-gaming.com/en/settings/` (verb dispatcher; `accountHref = window.location.href` on the `/en/settings/` page).
- **Verbs / owner-key:** `process=selectBillingAddress` and `process=deleteBillingAddress`, owner-key param **`address_id`**.
- **Hypothesis:** `address_id` is a cross-user object ref → account A could select/delete account B's saved billing address by id.

### Exact request shapes (pinned from JS, not invented)
Source: `recon/authed-crawl-2026-12-15/out-20261215T121827Z/bodies/js/www.instant-gaming.com_min_ig-igv2-js-en-account.2a2594f42d66.js` lines 219 (select) and 225 (delete):

```
selectBillingAddress(addressObject){ $.ajax({url:window.accountHref,type:'POST',
  data:{process:'selectBillingAddress', address_id:addressObject.id, usid:self.getUsid()}, dataType:'JSON'}) ... }

deleteBillingAddress(addressObject){ window.igConfirmPopin.show({... onConfirm:function(){
  $.ajax({url:window.accountHref,type:'POST',
  data:{process:'deleteBillingAddress', address_id:addressObject.id, usid:self.getUsid()}, dataType:'JSON'}) ... }})
```

- `usid` = `$('meta[name=ig-usid]').attr('content')` (per-session CSRF; A's settings page meta observed `ig-usid` = 65d5f317…fae23e).
- Content-type: form-urlencoded (`$.ajax` default), `X-Requested-With: XMLHttpRequest`.
- A's own address object: `{"id":23867810,"user_id":33296479,...}` (A = gamer-e92adsdef4). B (ladnnin uid 29394237) owns ids seen in journal: 23546701 / 23868675 (10-address cap).

Raw request the operator would send (confirm rung, A session, foreign `address_id`):
```
POST /en/settings/ HTTP/2
Host: www.instant-gaming.com
Cookie: {{A_COOKIE}}
X-Requested-With: XMLHttpRequest
Content-Type: application/x-www-form-urlencoded

process=selectBillingAddress&address_id={{B_ADDRESS_ID}}&usid={{A_USID}}
```

---

## NET-NEW decision: DEAD (covered by the refuted set)

| Verb | Fired? | Result | Evidence |
|---|---|---|---|
| `selectBillingAddress` foreign `address_id` | YES (2026-12-15, acct D vs A's 23867810) | **REFUTED** — server returned `"billing address is not found"` → lookup is owner-scoped (`WHERE id=? AND user_id=<session>`) | next-pass-plan line 46; journal line 79 (T1-4) |
| `saveBillingAddress current_address[id]=<foreign>` | YES (2026-12-15) | **REFUTED** — creates a NEW D-owned address, id on input ignored, A unchanged | next-pass-plan line 46 |
| `deleteBillingAddress` foreign `address_id` | NO (plan said "never delete") | UNFIRED — but rides the **identical** `address_id` lookup through the same dispatcher already proven owner-scoped | — |

The distinguishing factor the candidate would need to be NET-NEW is "`deleteBillingAddress` resolves `address_id`
differently from `selectBillingAddress`." The JS shows both verbs pass the same `address_id:addressObject.id` to the
same `/en/settings/` dispatcher; the select probe already proved that backing lookup is owner-scoped. There is **no
evidence** the delete path resolves the id differently, so this is not net-new ground.

Also note journal line 19 (2026-12-10): the BOLA class on this feature was earlier halted by an operator instruction
("ignore all the idor in this app"); it was later re-opened and fired as T1-4 on 2026-12-15, which refuted it.

---

## Ladder (DO NOT FIRE unless the re-open gate is met)

**Re-open gate (named new evidence required):** a redeploy of `ig-igv2-js-en-account*.js` that changes the
billing-address verb wiring, OR a server response showing `deleteBillingAddress`/`selectBillingAddress` echoing a
foreign-owned address (success on a non-owned id). Verify via `ig-js-drift-check` before staging.

### Rung 1 — confirm (non-destructive, read/select) — CURRENTLY DEAD
- **Req:** `POST /en/settings/`  `process=selectBillingAddress&address_id={{B_ADDRESS_ID}}&usid={{A_USID}}` as session **A**, where `{{B_ADDRESS_ID}}` is a **controlled** B-owned address (e.g. 23868675).
- **Baseline:** same request with A's own `address_id=23867810` → `{success:true}`.
- **Oracle:** response `success:true` AND the returned `data.address` carries **B's** `billing_name`/`billing_address` (cross-user read), OR A's selected billing VAT/address flips to B's on settings readback → BOLA confirmed. `success:false` / `"billing address is not found"` → owner-scoped (the observed, refuted outcome).
- **Stop/floor guard:** one object only (B's single address). No enumeration of ids. If `success:false`, STOP — refuted, do not sweep other ids.

### Rung 2 — escalation: `deleteBillingAddress` — UNFIRED DESTRUCTIVE PRECONDITION, NOT STAGED
- deleteBillingAddress is a **delete-like, state-changing** action. Floor rule 4 bars staging delete rungs even on
  controlled data; it is recorded here as an `unfired_precondition`, not a live request.
- If and only if Rung 1 confirms cross-user resolution on a future redeploy, the delete impact would be
  demonstrated against **A's own second address** (self-owned, reversible via re-create), never against B — i.e. show
  the id-lookup accepts an id the current session does not own, using only the attacker's own objects. Even then:
  operator decision + explicit approval required; prefer proving the owner-scope break with the non-destructive
  select/save verbs alone.

---

## Why no live staging this pass
- selectBillingAddress + saveBillingAddress(id) cross-account: already fired and refuted 2026-12-15 — re-firing is
  re-testing dead ground with no new evidence (anti-pattern).
- deleteBillingAddress: destructive (floor rule 4) and backed by the same owner-scoped lookup — unfired precondition.
- Money/payment lane is PARKED (operator declined); this candidate touches no money path anyway.
