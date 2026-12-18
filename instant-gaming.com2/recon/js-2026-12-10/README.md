# JS harvest — instant-gaming.com2 — 2026-12-10

Fresh JS/bundle harvest (the `com2` workspace previously persisted **no** JS — bundle
intel had been inherited from the sibling `~/Targets/instant-gaming.com/` and read live
in-browser, never saved here). Operator-approved; passive GET of the app's own static
assets; ≤1 rps, manual low-volume, generic UA. Scope `live.json confirmed:true`.

## Collected
- `www/ig-igv2-js-en.js` (364 KB) — main www Vue bundle (homepage context).
- `www/ig-igv2-js-en-home.js` (1 KB) — admin feedback handler (see leads).
- `www/ig-igv2-js-en-cartPage.js`, `www/ig-igv2-js-en-contact.js` — section bundles (unauth-reachable).
- `news/*.js` (10 Nuxt chunks, 333 KB total) — news.instant-gaming.com SSR app.
- `raw/*.html` + `*.hdr` — source pages + response headers the bundle refs came from.

## Source maps — REFUTED (re-verified live 2026-12-10)
- `www/.../*.js.map` → 404. Nuxt chunks carry **no** `sourceMappingURL`. No exposed maps.
  (Confirms the inherited "JS distinct-code surface exhausted" note, now live-verified.)

## Verbs recovered (www `process:'<verb>'`)
Homepage bundle exposes 12 of the known ~47: cartAdd, cartMoveToWishlist, cartUpdateQuantity,
passkey_{enroll_options,enroll_verify,login,options}, prelogin, registerFromFacebook,
registerFromGoogle, report, user_report. Plus `delete_feedback_admin` (admin AJAX, home.js).
→ No NEW verb vs the notes.md inventory from the unauth bundles.
→ The other ~35 verbs (edit_user_data, saveBillingAddress, update_*, confirm_tfa_code, …)
  live in AUTHED section bundles (settings/account/checkout) — not fetched here; need the
  browser AUTH-CRAWL under a logged-in session.

## NET-NEW observables (not in inherited fingerprint — worth routing)
- **`consent-api.instant-gaming.com`** — GDPR consent backend (from Nuxt).
- **`consent-api.staging.instant-gaming.com`** — STAGING host leaked in prod bundle. Lead:
  probe for debug/relaxed-auth staging surface (passive first; in-scope as public subdomain).
- **`s1.local.gaming-cdn.com`** — internal/`local`-namespaced CDN hostname leaked.
- `delete_feedback_admin` — admin feedback-delete AJAX reachable from a public bundle;
  verify server-side admin enforcement (lead, not a finding).

## UPDATE — authed section bundles harvested WITHOUT authed traffic (2026-12-10)
No proxy was running (floor rule 7 blocks blind authed traffic), so instead of a logged-in
browser crawl, the section bundles were fetched as **static unauth `/min/` files** (a curated
~28-name existence probe at 1 rps; the loader returns 200+1-byte for missing names, a clean
oracle). Real hits added to `www/`: account (109K), payment (164K), **partnership (197K)**,
wishlist, product, search, register. Source maps on these → genuine 404 (none).

### Verb inventory now 38 (was 29 in notes.md) — 9 NET-NEW, with request shapes
| verb | bundle | shape (→ lead) |
|---|---|---|
| **switchPartner** | partnership | POST `{process,userId:newValue,usid}` → **partner BOLA**: userId is the only guard; swap to another partner's id. (The notes "switchPartner&userId" lead — exact shape now captured.) |
| **partnerPayment** | partnership | POST `{process,amount,method,account}` → partner **payout**; amount+account client-set. Payment-floor: demo inconsistent state only, no irreversible harm. |
| **partner_register** | partnership | POST `{process,form,usid}` → partner enrolment (needed to reach the partner verbs on A/B). |
| **fetchMoreSales** | partnership | POST `{process,lastOrderId:Math.min(...mainOrderIds),usid}` → **order/sales enumeration by orderId** (IDOR candidate). |
| **update_status** | account | POST to `<orderListingUrl>/<orderId>/` `{process,current_statuses,usid}` → **order-status WRITE keyed by path orderId** (IDOR-write candidate). |
| **pagbrasil_oauth_token** | payment | POST `{process,usid}` → mints a PagBrasil **OAuth token**; inspect scope/leakage. |
| **pagbrasil_card_authorize** | payment | POST `{process,order_id,usid,eci,...}` → card auth bound to order_id (order_id IDOR, payment-sensitive). |
| **revolut_saved_card_state** | payment | POST `{process,order_id,usid}` → saved-card state by order_id (IDOR, payment-sensitive). |
| **update_status / update_wishlist_display** | account | variants of the notes' update_* family. |

All are **leads, not findings** — operator-fires + proxy required to confirm live. switchPartner /
partnerPayment / partner_register need partner enrolment first; payment verbs are payment-floor-bound.

## NOT yet done (remaining JS surface)
- **Live confirmation of the 9 net-new verbs** — needs proxy up + operator fire + (for partner verbs) partner enrolment on A.
- True authed browser AUTH-CRAWL (confirms no section bundle was missed by name-guessing; captures client-state/postMessage) — blocked on proxy.
- Nuxt lazy route-chunks beyond the home route (per-article / category bundles).
- Mobile app JS/API (iOS+Android in scope) — separate APK pipeline.
