# ACCE-02 — switchPartner: does the server validate userId against the switchablePartners allowlist? (partner-tenancy BOLA/BFLA)

**Class:** access-control — partner-tenancy context switch. BOLA (userId object ref) → tag **HOLD-ASK-OPERATOR** (IDOR-shaped) AND needs operator OK to fire as B.
**Status:** STAGED (desk). Operator fires. Hunter sent nothing.
**Score:** 5/10 (impact H × exploitability M × evidence M; oracle has an ambiguity, noted).

## Surface + evidence pointer
- NET-NEW evidence: `recon/changewatch-2026-12-16/live/ig-igv2-js-en-partnership-3516b901.js:19`
  `partner-app` data: `switchablePartners:window.switchablePartners, ... selectedPartnerUserId:this.$root.partner.user_id`
  watch: `selectedPartnerUserId:function(newValue,oldValue){ ... $.ajax({url:window.location.href,type:'POST',data:{process:'switchPartner',userId:newValue,usid:this.getUsid()}}).done((data)=>{if(data.success){window.location.reload();}})}`
- So IG supports **multi-partner management**: a login holds a `switchablePartners` list and can POST `switchPartner&userId=<other partner uid>` to switch its dashboard context. The security question: does the backend verify `userId ∈ switchablePartners` for the caller?

## Identity / precondition
- Attacker/actor = **B** (`ladnnin`, uid 29394237) — a REAL ACTIVE partner (the only partner session we hold). **Firing as B needs explicit operator OK** (B is normally never a fire target; here B's own session is the actor and switchPartner changes B's own view). GET→no; this is a POST that reloads B into another context.
- Confirm rung uses `userId=33296479` (**A**, operator-owned non-partner) so the acceptance test touches NO third-party data.

## Why this is NOT dead ground
- notes.md:138 refuted switchPartner as "standalone A→B id swap: context unchanged, verb session-derived." That test fired as **A, a NON-partner** — for a non-partner the verb is a guaranteed no-op, so "context unchanged" proves nothing about allowlist enforcement for a real partner. **The real-partner code path (B with a populated switchablePartners) was never exercised.** Different rejection reason → genuinely net-new (floor rule 6 satisfied: named new evidence = the `switchablePartners` allowlist + the as-partner path).

## Hypothesis
The backend trusts the client `userId` and switches context to any partner id without checking `userId ∈ switchablePartners` for the caller → a partner can pivot into another partner's full dashboard (sales, payouts, payee PII) = cross-tenant BOLA.

## Single variable
`userId` in the switchPartner POST (B's own user_id → a userId B does not manage).

## Baseline (owner-legit) — B's partnership tab, DevTools console
```js
// Baseline: switch to B's OWN user_id (always valid) — captures success shape
fetch(location.href,{method:'POST',credentials:'include',
  headers:{'Content-Type':'application/x-www-form-urlencoded; charset=UTF-8','X-Requested-With':'XMLHttpRequest'},
  body:new URLSearchParams({process:'switchPartner',userId:'29394237',usid:document.querySelector('meta[name=ig-usid]').content})
}).then(r=>r.text()).then(t=>console.log('[SP-BASE]',t.slice(0,500)))
```
Expected: `{"success":...}` shape for a self-switch (likely success:true no-op or a benign "same partner" response). Records the response grammar.

## Confirm (single variable: userId → A, a non-owned non-partner) — B's tab
```js
fetch(location.href,{method:'POST',credentials:'include',
  headers:{'Content-Type':'application/x-www-form-urlencoded; charset=UTF-8','X-Requested-With':'XMLHttpRequest'},
  body:new URLSearchParams({process:'switchPartner',userId:'33296479',usid:document.querySelector('meta[name=ig-usid]').content})
}).then(r=>r.text()).then(t=>console.log('[SP-R1]',t.slice(0,500)))
```
**Do NOT reload** on a success — read the JSON only. If it returns `success:true`, confirm context change by re-reading `window.partner.user_id` after a manual reload (operator decision) — but a `success:true` for a userId not in `switchablePartners` is itself the acceptance signal.

### Oracle (per VALIDATORS BOLA / mass-assignment realize)
- **Signal = real:** `success:true` for `userId=33296479` (A, not in B's switchablePartners) AND a subsequent page state showing `partner.user_id` changed to the requested id → server honored an unauthorized context switch = BOLA. (A has no partner record, so acceptance likely surfaces as success:true + empty/foreign context rather than B's own.)
- **Ambiguity to resolve:** if the server returns `success:true` but context stays B's own (session-derived, userId ignored) = the notes.md:138 behavior = TRUE NEGATIVE. The discriminator is the post-switch `partner.user_id`, not the success flag alone.
- **True negative:** `success:false` / error / userId ignored. Allowlist enforced. Log refuted.

## Escalation ladder (operator fires in order)
| rung | request | oracle | stop condition |
|---|---|---|---|
| R0 | logged-out: the confirm POST with no session | denied | if accepted → record, stop |
| R1 confirm | B → userId=33296479 (A, controlled) | success:true + context→33296479 | fires → acceptance proven on controlled id; stop for the mechanism proof |
| R2 (**HOLD-ASK-OPERATOR — needs a 2nd operator-controlled partner**) | B → userId=<2nd controlled partner> | B's dashboard now renders the 2nd partner's sales/payout | one record, redact, stop. Do NOT target a REAL foreign partner (third-party PII) — provision a 2nd controlled partner or ask operator |

## On-block (next single-variable experiment)
- If R1 returns success:false: try the switch wrapped as the Vue flow expects (ensure `partner.status==ACTIVE` context) — one variant. If still rejected, allowlist enforced → refuted.
- If userId is silently ignored (context stays B): confirms session-derived handling (matches notes.md:138) → refuted, log that the as-partner path ALSO enforces.

## Floor
operator_fires:true + **explicit operator OK to fire as B**. Controlled userId (A) at confirm — zero third-party data. R2 (real cross-partner) is HOLD-ASK-OPERATOR and requires a 2nd OPERATOR-CONTROLLED partner, never a real one. No money movement (switchPartner is a view switch; do not chain into transfer_money/partnerPayment — money lane PARKED). Never set severity/confirmed.
