# www /en/my-orders/{id}/ update_status — owner-key / HPP confusion

**Status: DEAD GROUND — worth_firing = false.** Desk analysis 2026-12-16. Zero target traffic.

## Candidate (as framed by workflow)
`/en/my-orders/{id}/` POST `process=update_status` allegedly carries THREE order refs
(path `{id}` + body `id` / `orderId` / `order_id`) plus `current_statuses`. Hypothesis:
server authorizes on the path `{id}` but acts on an injected body order ref (HPP / owner
confusion) → A acts on / reads B's order.

## What the evidence on disk actually shows

### 1. The premise is not backed by any HAR
Real fired request (source: `recon/authed-crawl-2026-12-15/out-20261215T124340Z/params.tsv`
lines 78-82):

```
POST /en/my-orders/{id}/
  process=update_status
  current_statuses=<int: 0 | 6 | 99>      # the ORDER STATUS code, not an order ref
  usid=***                                 # per-session CSRF
```

No body `id`, `orderId`, or `order_id` is ever sent with `update_status`. The order
identity is purely the URL path. `current_statuses` is the client's last-known status
integer (used for long-poll has_update diffing), NOT an object reference.

JS confirms it (source: `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-historyDetails.js`
`checkForUpdate()`, lines 854-862):
```js
$.ajax({ url: window.location.href,            // = /en/my-orders/{id}/  (path = only order ref)
  data: { process: 'update_status',
          current_statuses: self.order.status, // status int
          usid: self.getUsid() }, type:'POST' });
```
Body `order_id` appears only on OTHER verbs on this page — `cancel_preorder` (refund →
money/destructive lane, PARKED) and `order_mat` (conversion tracking) — not on
`update_status`. The INVENTORY.md line-16 claim of "body id/orderId/order_id" for
`update_status` was an inference, not an observation.

### 2. The owner-confusion hypothesis was already FIRED and REFUTED
Source: `recon/authed-crawl-2026-12-15/LEADS.md` line 12 (lead #2), dated 2026-12-15:

> REFUTED 2026-12-15 (B→A 404; **body order_id ignored**; page 404) —
> `POST /en/my-orders/{orderId}/ process=update_status&current_statuses`,
> adnnin(B) session → e92adsdef4(A)'s order 190338592.

Two independent refutations of the exact mechanism:
- **Path ownership is enforced:** a non-owned order id in the path → 404 (not a silent
  read). So the server authorizes on the path and the path only.
- **Body order ref is ignored:** injecting a body `order_id` alongside the path had no
  effect. This is the owner-key-confusion / HPP primitive, and it did nothing.

Combined: the controller resolves the acted-on order from the route path, enforces
ownership on it, and does not consult any body order reference. That is the negative of
the candidate hypothesis.

## Net-new determination
NOT net-new. Covered by LEADS.md lead #2 (REFUTED 2026-12-15) and by MEMORY.md
("my-orders basic IDOR REFUTED"). The distinguishing factor the workflow hoped for —
"body order_id acts while path authorizes" — is the precise thing the 2026-12-15 fire
recorded as "body order_id ignored". Floor rule "refuted ground needs new evidence"
applies; no new evidence exists. Do NOT re-fire as-is.

## Owner key (for the record)
Attacker-controlled object ref = the order id. It rides in TWO places: the URL path
`/en/my-orders/{id}/` (authoritative, ownership-enforced) and, if injected, a body
`order_id` (ignored). The victim ref would be B's order id.

## usid / CSRF
`usid` is a per-session CSRF token bound to the firing account's www session. The attack
would run entirely from the attacker's own authenticated session (A reads B's data), so
the attacker supplies their OWN valid `usid` — CSRF does not block a cross-account read
here. It is the server-side path ownership check (404) that blocks it.

## Residual single-variable experiment (PARKED — do NOT fire without new evidence)
The 2026-12-15 refutation named only the body param `order_id`. It did not explicitly
name the camelCase/short aliases `id` and `orderId`. The ONLY residual is whether the
dispatcher reads a differently-named body ref. Evidence weight: near-zero — the JS never
sends any body order ref for this verb, and `order_id` (the name actually used elsewhere
on the page) was already shown ignored. Park this unless a future JS redeploy introduces
a body order ref into `checkForUpdate()`, or the dispatcher grammar changes.

If and only if such new evidence appears, the minimal ladder would be:

### baseline (A on A's own order — establishes the has_update oracle)
```
POST /en/my-orders/190338557/ HTTP/1.1
Host: www.instant-gaming.com
Content-Type: application/x-www-form-urlencoded
Cookie: {{A_COOKIE}}

process=update_status&current_statuses=99&usid={{A_USID}}
```
Oracle: 200 JSON; `data.order.order_id == 190338557` (A's order), `has_update` reflects
A's real status. Confirms the endpoint reads the path order for the firing account.

### rung 1 — alias-pollution, single variable = added body param name
Path = A's OWN order (ownership check passes, no 404); add ONE victim ref under an
un-refuted alias. One param per fire, one object (B's single order), never a sweep.
```
POST /en/my-orders/190338557/ HTTP/1.1
Host: www.instant-gaming.com
Content-Type: application/x-www-form-urlencoded
Cookie: {{A_COOKIE}}

process=update_status&current_statuses=99&id={{B_ORDER_ID}}&usid={{A_USID}}
```
(repeat once with `orderId={{B_ORDER_ID}}` as the sole changed variable; `order_id` is
already refuted — do not repeat it.)

Oracle (confirm): response `data.order` carries B's order fields (small_name /
status / product_url that differ from A's 190338557) → cross-tenant READ via alias
pollution. **Stop / floor guard:** if `data.order.order_id` stays 190338557 (or
`has_update:false`, or 404) → alias ignored, REFUTED, stop. One redacted record only —
do NOT reveal codes, do NOT hit `/reveal/`, no enumeration, no second victim order.

### rung 2 — (only if rung 1 confirms a read) scope the leak, then stop
Record ONE redacted B-order object as proof of cross-tenant read, then halt. This verb is
read-only (long-poll status), so there is no write/privileged-action rung. No money, no
`cancel_preorder`, no code reveal. Hand to the independent validator.

## Floor notes
- operator_fires:true — nothing sent from here; this file stages for the operator.
- Refuted-ground rule invoked: candidate not restaged live. Residual is parked, not armed.
- Benign/read-only only; one object; one redacted record then stop; no exfil; no money;
  no destructive action.
