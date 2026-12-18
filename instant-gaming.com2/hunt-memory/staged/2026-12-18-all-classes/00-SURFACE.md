# 00-SURFACE — consolidated reachable-surface inventory (instant-gaming.com2)

> Orient-scout desk ledger, 2026-12-18. **No traffic was sent building this** — pure read of on-disk
> artifacts. Shared by all 12 per-class hunters so none re-reads the corpus. Rows are leads/surfaces,
> not findings. `file:path` = primary evidence pointer (relative to engagement root unless absolute).

## Identities (scope.md 2026-12-15 — use these, SKILL.md lists retired ones)
| label | handle / profile | uid | Chrome profile | role |
|---|---|---|---|---|
| A | `/en/user/gamer-e92adsdef4` | 33296479 | `.crawl-chrome-profile` | Google-SSO cust; owns orders 190338557/592 |
| B | `/en/user/ladnnin` (nick `admin`) | 29394237 | `-b` | operator's REAL funded partner — crawl OK, NEVER a fire target |
| D | `/en/user/gamer-26e8c53` | 33301295 | `.crawl-chrome-profile-c` | fresh throwaway (mail.tm) |
| throwaway | `gamer-d0524d0` | — | built-in pane | zero-state throwaway |
| legacy | `gamer-10288f3` | 33257291 | — | password lost, reset pending — unusable |

## Stack fingerprint (fingerprint.md — re-verify live before relying)
nginx seen only on clutch/api; **www origin = Apache directly behind Cloudflare** (AS13335 fronts every apex).
PHP 8.5.7 / **Symfony** (igstaff, api); **Vue** (www, compiled), **Nuxt** (news, separate bundle+session).
Cookies: `PHPSESSID` (CF-client-IP-bound, ~2-3 min), `auto` remember-me (single-use rotating, theft-detect),
CSRF `ig-usid` (www) / `ssid` (news). TOTP + WebAuthn/passkey (rp.id=apex, T-0017 Low). Discord OAuth.
Vendors: New Relic appID 6048502, Rollbar, GTM, Wizaly (tk.), Mailgun (email.n.). Invoices = **TCPDF** (order 8.92.1,
partner 6.11.x → presigned S3 `com.instant-gaming.partners-files` eu-central-1). Tenancy: customer(www)/partner-affiliate/staff(igstaff+ig.team, IG-ACP 401).

---

## 1. www.instant-gaming.com — PHP/Symfony verb dispatcher (PRIMARY SURFACE)
Single entry per resource: form-encoded `POST .../ process=<verb>` (+ `usid` CSRF). Exact-match dispatch.
**153-verb universe:** `hunt-memory/staged/2026-12-17-verb-universe/universe.tsv`. **24 verbs observed live in authed HARs:** `recon/www-authz-2026-12-16/INVENTORY.md`.

| Group / entry route | Representative verbs | Auth | Reachable by | Evidence |
|---|---|---|---|---|
| Account/settings `/en/settings/` | edit_user_data, update_profile_settings, update_nickname, update_social_links, update_communication/news/wishlist_settings, saveBillingAddress, selectBillingAddress, deleteBillingAddress, deleteCard, deletePaypalAgreement, changeemail, changepass, delete_account, update_avatar, update_did | authed | A/B/D | `recon/authed-crawl-2026-12-15/out-*/bodies/html/..._settings_*.html`; `recon/js-2026-12-10/README.md` |
| Auth/2FA | login, prelogin, logout, lostpassword, newpassword, register, registerFromGoogle, registerFromFacebook, validate_password, confirm_tfa_code, confirm_disable_tfa_code, resend_tfa_code, passkey_{options,login,enroll_options,enroll_verify,register_options,register_verify,delete}, loginAcp | mixed | all | `notes.md:85-90`; sibling `runsheet-passkey-webauthn` |
| Cart/wishlist | cartAdd, cartUpdateQuantity, cartMoveToWishlist, addToWishlist, removeFromWishlist, update_wishlist_display, verify_giftcard (`/en/redeem/`) | authed | A/B/D | `findings/www-authz-redeem-giftcode.md` |
| Orders `/en/my-orders/{id}/` | update_status (path-id + current_statuses), order_mat, cancel_preorder, get_refunds | authed owner | A (owns orders) | `recon/js-2026-12-10/README.md`; `findings/www-authz-order-updatestatus-pollution.md` |
| Partnership `/en/partnership/` | switchPartner(userId), partnerPayment, partner_register, fetchMoreSales(lastOrderId), change_rname(rname), downloadPartnerInvoice(paymentId), downloadGeneratedClicksFiltered, setTimeParamToGet{LastSales,GeneratedClicks,GeneratedVisits}Filtered, transfer_money | authed partner | B (funded partner) | `findings/www-authz-partner-invoice-bola.md`; `notes.md:130-148` |
| Profile `/en/user/{handle}` | getFriends, add_friend, confirm_friend, refuse_friend, remove_friend, getUserGames(page), toggle_feedback_ban, update_social_links | authed; subject=URL handle, actor=session | A/D (B read-only) | `hunt-memory/staged/2026-12-17-friend-system/*`; `recon/deep-recon-2026-12-12/analysis/www/beautified/...user_profile.js` |
| Social-task/giveaway | followIg, followPartner, participate, chooseProduct, verify_{youtube,twitch,fb,discord}_follow, verify_{youtube,twitch}_partner, *_achievement (discord/fb/instagram/twitter/youtube), instagram_follow, tw/twitch/tiktok_follow | authed, participation-gated | A/D | `memory/social-task-verification-lead-2026-12-16.md` |
| Payment (MONEY — operator-gated) | pay, pagbrasil_oauth_token, pagbrasil_card_authorize, revolut_saved_card_state | authed | A | `memory/payment-flow-lane-2026-12-15.md` |
| Reviews | submit_review/product-review-write, review_load_more, review_vote, delete_review_admin | purchase-gated | — | `notes.md:404-415` |
| Feedback (partner profile) | loadFeedbacks, delete_feedback_admin, toggle_feedback_ban, report, user_report | mixed | A/D | `recon/js-2026-12-10/README.md` |
| Discord | `POST /en/discord/me`→{has_join,is_partner,user}; dissociateUserFromAccount, getLinkedAccounts, discord_achievement | authed | A/D | `recon/authed-crawl-2026-12-15/LEADS.md` row7 |

**Non-verb www endpoints:** `POST /api/download-tokens` (mints X-IG-Download-Token; REFUTED SSRF); `/uag/?process=save_mobile_token` (JSON); `/en/docs/api/` (role-gated, partner B), `/en/docs/banners/` (partner), `/en/docs/bugbounty/` (public 200); `/en/blog/{slug}/comments[/{id}][/votes][/reactions]` (www blog API ≠ news); `/en/search/?q=` (server-rendered into `<title>`); state-changing GETs `/en/settings/?delete_data=1|export_data=1|currency=` (skip-list). Avatar upload (→JPG re-encode, gaming-cdn path) + support attachment upload (`/en/support/`) = the only two authed upload surfaces. Wizaly `@js:` eval sink via `?wiz_product|esv_product|utm_product=` = **FILED P1 f13100531**.

## 2. news.instant-gaming.com — Nuxt SSR + PHP backend (CSRF `ssid`)
| Route | Params/shape | Auth | Evidence |
|---|---|---|---|
| `GET /en/api/init` | bootstrap: env:prod, categories, ssid nonce, user_permissions:null | anon | `recon/news-api-2026-12-10/` |
| `GET /en/api/articles/{id}` + `/comments`(+`/votes`,`/report`) | comment CRUD | authed | `notes.md:183` |
| `GET /en/api/articles/search?query=&page=` | Algolia-style index | anon | `notes.md:200-209` |
| `GET /<lang>/api/authentication/login?sso_token=&redirect=` | cross-app SSO consume; `logout` | token | `notes.md:296,310-317` |
| category browse by `category_id` (gaps 2 & 8) | listing | anon | `recon/news-api-2026-12-10/` |
Client: `DiscordChannel` `:href` no scheme allow-list (latent, no non-staff writer). News comments edit/report/author handlers = `hunt-memory/staged/2026-12-17-news-comments/`.

## 3. search.instant-gaming.com — Typesense proxy
`GET /search/products` (collection allowlist tight: users/orders/admin→404). `filter_by`/`include_fields`→400. Evidence: `recon/deep-recon-2026-12-12/MANIFEST.md` (correction row); `reports/overnight-hunt-2026-12-16.md`.

## 4. api.instant-gaming.com — Symfony/PHP, `/api/` CF-challenge carve-out
`/api/ping`→200 `{success,ping:pong}` (public, GET-only 405); `/api/users`→401 (auth-gated collection, needs api/partner credential — www cookie REFUTED); `/api/spec` + `/api/vendor`→1350B "Not Found" (separate non-PHP/Werkzeug upstream, 404-only). `api.staging.`=same prod edge/Symfony (not softer). Evidence: `memory/api-dotnet-surface-2026-12-16.md`; `recon/api-recon-2026-12-16/`.

## 5. auth.instant-gaming.com — prod SSO vhost
`GET /en/`→`?showLoginBox=true`; mint `POST /<lang>/register/` process=registerFromGoogle|Facebook + access_token; `redirect=`/`redirectTo=` (plain + `b:base64`) → coerced/stripped to bare origin (f07-parity). `auth.staging.`=401 IG-ACP. Evidence: `recon/auth-redirect-2026-12-10/`; `memory/sso-mint-lane-status.md`.

## 6. clutch.instant-gaming.com — JVM/HikariCP/Railway (NET-NEW stack, not PHP estate)
`/invite` (one of two text/html surfaces) + `invite.js`. Unauth JSON: `POST /v1/invitations/{check,download}` `{code}`; `GET /v1/updates/check?version&platform&channel&os_version`; `POST /v1/games/{resolve,search}`. `/status` components → `/v1/{accounts,api,sharing,updates,game_database}/*` exist but UNMAPPED (invite-gated authed /v1 matrix). Clutch Windows client downloadable unauth via `/v1/updates/*` (build ClutchSetup-1.1.1.exe, unpacked `evidence/clutch-installer-2026-12-15/`). Evidence: `memory/clutch-rebuild-invite-surface.md` (97KB).

## 7. gaming-cdn.com (in scope) — CF-fronted Apache image store
resize/`/igr/` redirect paths; SSO-avatar-import SSRF folds into SSO-mint lane. Evidence: `memory/gaming-cdn-surface.md`.

## 8. Staff / backend (IG-ACP 401 Basic, operator-IP-gated)
`igstaff.com` (+`staging.igstaff.com`, `backoffice.php`) — uniform 401; legacy historical stack (phpBB `/forumigame/`, OGame `/igame/`, `fetchpass.php`). `ig.team` apex + `gitlab.ig.team`(=gitlab.igstaff.com, GitLab EE 18.11.x) + `rancher2.ig.team`/`metabase.ig.team` = **NXDOMAIN now (decommissioned)**. Evidence: `notes.md:162-167`; sibling findings 15/16/17/31/32.

## 9. Mobile (in scope)
`com.instantgaming.android` v10.0.33 (shop) + `.news` v1.1.4 — thin WebView wrappers, genuine IG signer. `WebViewActivity` host-allowlist (REFUTED intent-inject); `IGABridge` JS bridge (news lacks origin check = DiD, XSS-chain-only); SSO `/<lang>/api/authentication/login?sso_token=`. No hardcoded secrets. Evidence: `recon/mobile-2026-12-10/`.

## 10. Vendor-operated IG-named hosts (in scope, minimal/non-destructive)
`tk.instant-gaming.com`→Wizaly (T-0005, filed f13100531); `email.n.instant-gaming.com`→Mailgun; `fb-analytics.com` (dormant); `servers.instant-gaming.com` (IG Hosting, retired — archived FastSpring/Chatwoot keys = READY-TO-FILE Low/Info). `consent-api.instant-gaming.com`(+`.staging.`)→App Engine GDPR recorder (low value). Evidence: `findings/flutter-vendor-secrets-2026-12-13/`.

## 11. Union estate
113 hosts in passive union (deep-recon-2026-12-14/16); 0 net-new since 12-12; 0 dangling/takeover. `*.staging.{instant-gaming,igstaff,gaming-cdn}.com` + `*.staging-news` + `*.int.igstaff.com` are CF/cert wildcards without usable public DNS. Current www bundle baseline: `?v=3516b901`.
