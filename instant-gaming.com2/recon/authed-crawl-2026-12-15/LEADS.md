# Leads from authed crawl #2 (2026-12-15 12:18–12:45Z) — STAGED ONLY, nothing fired

Capture: `raw/crawl-20261215T121827Z.har` (1016 req, scrubbed) → `out-20261215T121827Z/` (619 endpoints, 9 verbs, 109 bodies).
Identity: `gamer-e92adsdef4` (renamed from `gamer-e92aef4` via change_rname during the crawl), operator-owned, logged in by the operator
in the recording window. Second operator-owned account available for cross-account checks: `adnnin` (uid 29394237, funded partner).
Operator's own actions inside the window (recorded, not Claude's): login, cartAdd/cartUpdateQuantity, pay ×2 (PayPal → orders
190338557 "payment in progress", 190338592 "payment rejected"), change_rname, blog comment POST/vote/reaction + one DELETE (400).

| # | Surface (captured) | Hypothesis | Cross-account pair | Notes |
|---|---|---|---|---|
| 1 → CLOSED: edit/remove/admin-flag/reply-target all REFUTED (A vs D gamer-26e8c53); XSS desk-refuted | `POST/GET/DELETE /en/blog/{slug}/comments/[{id}]`, `/votes`, `/reactions/` — body `type=save-comment&content&current_comment_id&parent_comment_id&replied_comment_id&replied_user_id&usid` | edit-IDOR (`current_comment_id` = other user's comment), delete-IDOR (DELETE other's id), `replied_user_id` spoof, stored XSS in `content` (benign marker), vote stacking | e92adsdef4 ↔ adnnin | NEW: www blog API ≠ the news Nuxt comments API refuted in Lane 3. Comment JSON exposes user_id/nickname/is_staff only (no PII). 425 seen on a POST = rate control |
| 2 → REFUTED 2026-12-15 (B→A 404; body order_id ignored; page 404) | `POST /en/my-orders/{orderId}/ process=update_status&current_statuses` | order-status read/write by path id | adnnin session → e92adsdef4's 190338592 | Was "object-blocked" (notes:139); real order ids now exist |
| 3 → cancel_preorder (refund, irreversible) ⛔ not fired | order page form `/en/my-orders/190338557/` fields `reason` ×3 | cancel/report another user's order by path id | same | identify the process verb from the HTML body first (desk) |
| 4 → preselectOrderId REFUTED; submit ⛔ (intake channel) | `/en/support/` form: `order_id, contact_code_used, post, attachment, contact_tag, article_id, process, type` | attach another user's order_id; attachment upload type/content checks | same | file-upload card; benign files only |
| 5 → UNREACHED (A's review 371963 gone; no new public reviews created) | product review form: `note_global, review, review_goods[], review_bads[], action2, prod_id` | review without purchase; stored XSS in review lists | — | benign marker only |
| 6 | `pay` verb full param set (`merchant_id, pi, pp, bin, platform_method, ewallet, …`) | amount/merchant/param tampering | — | ⚠ REAL MONEY — explicit operator approval per action, never auto |
| 7 → code-review: no net-new verbs; usid-CSRF + wishlist sort SQLi REFUTED | `POST /en/discord/me` → `{has_join,is_partner,user}`; new pages `/en/dashboard/`, `/en/achievements/` | desk: mine their bundles for verbs | — | bodies saved |
Skip list (state-changing GETs seen in links): `/en/settings/?delete_data`, `?export_data`, `?currency`. `/en/user/*` is CF-challenged under automation → not walked.
