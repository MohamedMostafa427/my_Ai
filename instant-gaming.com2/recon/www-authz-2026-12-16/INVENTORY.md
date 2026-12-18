# www authenticated API surface — mined from authed HARs (2026-12-16)

Source: `recon/authed-crawl-2026-12-15/raw/*.har` (14 HARs, accounts A/B), parsed by
`scratchpad/har_scout.py`. 83 distinct non-static www/news/search endpoints. The app is a
per-resource **`process=<verb>` dispatcher**, form-encoded, CSRF via **`usid`**.

## process= verbs observed (24)
addReaction, cartAdd, cartUpdateQuantity, change_rname, changeemail, changepass,
deleteBillingAddress, downloadPartnerInvoice, edit_user_data, login, logout, lostpassword,
newpassword, passkey_options, pay, prelogin, register, registerFromGoogle, saveBillingAddress,
selectBillingAddress, update_nickname, update_social_links, update_status, update_wishlist_display

## Net-new owner-keyed candidates (NOT in the refuted set) → staged by workflow wf_98996d28-a4a
1. `/en/settings/` selectBillingAddress + deleteBillingAddress — **address_id** (billing-address BOLA)
2. `/en/partnership/` downloadPartnerInvoice — **paymentId** (partner-invoice BOLA; may be B-gated)
3. `/en/my-orders/{id}/` update_status — path {id} + body id/orderId/order_id (**param pollution / owner confusion**)
4. `/en/redeem/` — giftcode (redemption logic)
5. `/en/docs/api/` — role-gated API docs; B is a partner (route-grammar disclosure / BAC)

## Already refuted / parked (per MEMORY.md + journal) — not restaged
my-orders basic IDOR, support IDOR, CSRF(usid), wishlist sort = REFUTED; blog-comment lead CLOSED
(incl comment-vote SQLi tests visible in HARs: `/comments/{id}%20AND%201=1/votes` etc);
money/payment lane PARKED (pay, /en/payment/ orderid+hash); switchPartner&userId BOLA = B-gated.

## HAR hygiene note
The HARs also contain prior-session probe artifacts (not app endpoints): `/themes../`,
`/%0d%0aX-Igqa-Crlf:`, `/server-status`, `/server-info`, `/icons/README` — Apache/CRLF recon, ignore.
