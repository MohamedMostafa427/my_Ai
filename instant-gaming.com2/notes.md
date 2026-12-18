# Notes — instant-gaming.com2

> Running scratchpad. Leads, hypotheses, dead ends (with the reason, so you don't re-walk them).

## ⚠️ PRIOR ART / DE-DUPLICATION (read before hunting)
`com2` is the new-system workspace for a target already hunted hard in the sibling
`~/Targets/instant-gaming.com/` (Jun–Dec 2026). That folder holds **19 filed submissions**,
~90 runsheets, full recon, and the hunt memory. **Before filing anything, diff against the
sibling's `submissions.txt` + `findings/` to avoid dupes** (program: one vuln per researcher).

Confirmed-LANDED / in-progress there (do not re-file as new):
- **f13100531 (P1)** — stored XSS via Wizaly `@js:` eval sink on www → authed state-change. FILED.
- **f43** — validate_password step-up bypass → attacker 2FA enrolment (chains off 13100531).
- igstaff: verbose PHP stack-trace (12889631), unauth obsidian-docs (12889773), Metabase /api carve-out (closed).
- gitlab.igstaff.com EE 18.11.x unpatched; rancher2.ig.team v2.8.5; `/en/user/<handle>` library disclosure.

Hunt mode (inherited): **DEPTH** — unauth surface is exhausted; remaining value needs authed state,
baselines, and the partner/staff boundary. Breadth-first unauth re-scanning is low-yield here.

## Leads to investigate (carry-over worth a fresh look under the new system)
- Partner tenancy `switchPartner&userId` BOLA (B-gated, only partially tested). **[2026-12-13 status: standalone BOLA REFUTED
  2026-12-10 (line ~88) and in the sibling; only the within-partner variant (downloadPartnerInvoice paymentId-swap) is left, UNREACHED:
  needs a managed-partner hierarchy + settled payout. Operator dropped the IDOR class ("ignore all the idor in this app", line ~214).]**
- Authenticated **form** surface — unmapped in the sibling (mapping session died). Net-new. **[2026-12-13 status: staged as CRAWL-A/B in
  `execution/runsheet-authed-pack-2026-12-13.md`; static baseline = 111 verbs (deep-recon-2026-12-12). Gap = the LIVE per-role crawl,
  blocked on Chrome→Burp routing + operator login.]**
- WebAuthn/passkey + TOTP step-up lifecycle (`auto` survival across pw-change/reset/logout-all).
- Customer→staff boundary beyond f34 (ACP `ff.js` directory leak).

## Hypotheses being tested
(2026-12-13) Nothing is firing. Every open lane is operator-gated: authed pack + passkey_register step-up
(`execution/runsheet-authed-pack-2026-12-13.md`, needs Chrome→Burp + login), SSO mint M1/M2/M3/M6/M9a (needs operator Google/FB test
identities), clutch (needs IG reply to `execution/ig-support-request-clutch-2026-12-12.md`), instant-gaming.gg (needs IG reply).
Ready to file: `findings/flutter-vendor-secrets-2026-12-13/submission.txt`. Older pointer: see 2026-12-09 results block.
(2026-12-14) 3rd deep-recon pass (change-watch+gapfill, zero IG traffic, Burp down) = **clean re-confirmation, 0 net-new vs 12-12**;
nothing new to fire. Don't re-run a passive/desk deep-recon w/o new evidence. See `recon/deep-recon-2026-12-14/MANIFEST.md`.

## 2026-12-14 — deep-recon change-watch + gap-fill (operator "lets deep recon") → CLEAN RE-CONFIRMATION, 0 net-new
Workflow `wf_f43ec0c3-ed5` (8 agents, all `claude-opus-4-8`, ZERO IG-host traffic — Burp down so fully passive/desk by design;
clutch untouched; one source OTX 403 skipped-not-routed-around; dnsx hung → dig fallback same resolvers). Adversarially verified
(independent `verify` agent re-derived every claim from raw bytes). Full record `recon/deep-recon-2026-12-14/MANIFEST.md` + `_journal/`.
- **A1 subs/DNS:** 0 net-new names (93 merged ⊂ known union-113), 0 dangling (7 vendor-front CNAMEs unchanged/resolve), 5 same-vendor
  origin rotations, `*.staging.{instant-gaming,igstaff,gaming-cdn}.com` wildcards re-confirmed. Posture unchanged.
- **A2 archive/CDX:** 0 net-new in-scope hosts across 971,340 archived URLs; functional delta = params on known routes
  (`offer_to`,`preselectOrderId`, order-hash) → all OVERSTATED (dropped-IDOR class / payment-floor); legacy `?action=redirect_product&prod_id=186`
  → REFUTED (numeric id = internal redirect). IA recency slice 504'd (set-diff, not true recency).
- **A3 iOS/whois/github:** iOS catalogue = exactly 2 apps (`com.instantgaming.igapp` v11.0.9 in-scope + IGNews white-label out-of-scope);
  **binary FairPlay-blocked** (needs Apple ID+device). whois-history domains out-of-scope/parked (DUPLICATE). GitHub clean negative.
- **A4 legacy-JS census:** 0 net-new — independently CONFIRMS the 12-12 dormant-verb census was complete. Flutter secrets = already-filed DUPE.
- **A5 www-redrive / A6 other-redrive:** central "missed shape" claims REFUTED/DUPLICATE — the `action2` dispatcher class + the
  10/23-chunk news gap were both already in 12-12; every ranked lead (getUserGames hide_games, supportThread markdown, toggle_feedback_ban,
  recap, obh8, discord redirect_to, news nickname-innerHTML, SSO M1/M2/M3) is a known 12-12 operator-gated DUPLICATE. getFriends attribute
  sink OVERSTATED (nickname server-tag-stripped per f23 → near-nil).
- **Coverage fact:** www+news desk-static now ≥2 independent passes (12-12+12-14) → `assessed (no-signal)`, **conditional** on `?v=9ce43c62` still live.
- **One unblocked live step:** www JS-bundle drift check → `recon/deep-recon-2026-12-14/live-staged/runsheet-js-drift-check-2026-12-14.md`
  (GET-only, diff live `?v=` vs 9ce43c62, re-fetch only drift, STOP on CF challenge, never clutch). Needs Burp up. Everything else operator-gated.

### 2026-12-14 — JS drift check FIRED (operator "go", Burp up mid-run) → **DRIFT CONFIRMED**
Result + evidence: `recon/deep-recon-2026-12-14/verify/js-drift/MANIFEST.md`.
- **The www app REDEPLOYED since 12-12: cachebuster `?v=9ce43c62` → `?v=c60f23d9`.** ⇒ the 12-12/12-14 www desk
  lead-set rests on a **STALE corpus** → **re-mine before firing** (shapes probably stable across a routine redeploy,
  but must be re-confirmed on c60f23d9). The COVERAGE-MODEL "assessed (no-signal)" mark on the www desk surface is
  now **reset** (its "conditional on 9ce43c62 live" precondition is FALSE).
- Unauth page ref-set unchanged (home/product/contact/lostpassword/main; no new/removed logical bundle logged-out).
- **Bundle CONTENTS not retrievable via curl:** all 30 direct `GET /min/ig-igv2-js-en-*.js?v=c60f23d9` → **CF MANAGED
  CHALLENGE** (403, cf-mitigated:challenge, cType managed). STOP condition — not solved/retried/evaded. Byte-level
  per-bundle drift UNRESOLVED. **Change-watch:** 12-12 curl-harvested these same bundles fine; today the direct-asset
  path is challenged ⇒ the 12-12 curl asset-harvest method no longer works unauth. Re-mine now needs a **JS browser**
  (loads page → solves managed challenge → same-origin fetch `/min/` with cf_clearance), captured via Burp — fold into
  the authed AUTH-CRAWL (Chrome→Burp, FoxyProxy target-only). **Source NOT flagged** (home/product/support/lost-pw all 200).
- **RESOLVED same session (operator "ok go"): bundles RE-HARVESTED via Claude-in-Chrome** (logged-out; browser
  solved the CF managed challenge → same-origin fetched all 30 `/min/` bundles, 0 challenged). **Verdict: ROUTINE
  REBUILD — 0 net-new verbs (58 live ⊂ 125 known), 0 net-new endpoints, sink structure unchanged** (supportThread
  igRenderMarkdown→nl2br→innerHTML w/ igSanitizeHtml in-file; main v-html via igSanitizeHtml; userFriends .html()
  server-data + nickname igSanitizeHtml'd). ⇒ **the 12-12/12-14 www desk lead-set is CONFIRMED CURRENT on c60f23d9
  — "re-mine before fire" DOWNGRADED to "confirmed-current"; `assessed(no-signal)` desk posture HOLDS.** Evidence:
  `recon/deep-recon-2026-12-14/verify/js-drift/drift-harvest-summary.json` (+ live-verbs/NETNEW/baseline diffs).

## 2026-12-09 — fresh-system authed hunt (accounts A+B, browser, DEPTH)
Controlled accts (creds in execution/.ig-accounts.json, chmod600):
- **A** bb0dffff4f896b@euploading.com  uid **33257291**  (pw known, reset)
- **B** bb7ec237c741b3@euploading.com  uid **33257714**  (pw known)
→ uids are sequential/global; cart-item ids global too (A cart item = 130409483).

**Verb-dispatcher surface (29 verbs, mined from www bundles, POST process=<verb> to /en/settings/ etc.):**
activate_newsletter · cartAdd · cartMoveToWishlist · cartUpdateQuantity · confirm_disable_tfa_code ·
confirm_tfa_code · deleteBillingAddress · deleteCard · deletePaypalAgreement · edit_user_data ·
passkey_{delete,enroll_options,enroll_verify,login,options,register_options,register_verify} · prelogin ·
registerFrom{Facebook,Google} · report · user_report · saveBillingAddress · selectBillingAddress ·
update_{communication,news,profile,wishlist}_settings · update_nickname · validate_password

**Refuted this pass (clean negatives — do not re-walk w/o new evidence):**
1. update_nickname mass-assign → resp echoes only `nickname`; priv keys ignored; Level unchanged.
2. update_communication_settings mass-assign → scoped to `settings[...]` array only.
3. cartUpdateQuantity price-manip → server clamps negative→0 (removes), caps max ("max quantity reached"); no neg/overflow total.
4. Public profile /en/user/<slug> PII leak → anon fetch exposes NO email/realname (the "Jordan" hit = country <option>).
5. edit_user_data mass-assign → empty 200 at /en/settings/, no priv reflection (consistent w/ sibling "allowlisted").
6. Email + password change → BOTH require current password (re-auth present).
7. Stored XSS in nickname → server strips HTML tags (`<b>x</b>`→`x`).
8. Open redirect via login `redirect=b:<base64url>` → external target NOT honored post-login; not processed on direct nav either.

**Blocked-by-floor / unreached:**
- Billing-address BOLA (saveBillingAddress/selectBillingAddress + global address_id): saveBillingAddress persists
  ONLY via checkout Pay submit (fields fullname/address/country_code flat → "fields empty"; needs full pay context).
  Can't create an address object w/o completing a purchase → floor blocks. Highest-value untested lead; revisit
  if a non-payment address-book UI or the real saveBillingAddress body is captured.
- Partnership/affiliate payout logic (acct menu "Partnership $0") — not yet tested.
- 2FA enable→confirm_disable_tfa_code step-up — not tested (needs 2FA enabled first).

**Minor/info observations:**
- Weak password policy: reset page enforces only **4-char** minimum (CWE-521) — Low/Info.
- Client-side bot detection: web-vitals beacon emits `webdriverDetected:true` (automation fingerprinted).

### /sqli pass (2026-12-09, browser, manual 1-rps) — clean negative
SQL-family methodology run across reachable sinks. **No SQLi found; stack is consistently parameterized + output-encoded + CF-WAF-fronted.**
- **Search `q`** (`/en/search/?q=`, server-rendered, textbook `LIKE`/FULLTEXT sink) → **REFUTED.** Decisive boolean oracle: `hogwarts`=3 rendered tiles; `hogwarts' OR '1'='1`=**0 tiles** (quote+boolean treated as a LITERAL term — no result explosion). Bare quote → 200, no error, no delta. Term IS reflected unencoded into `<title>` (reflected-HTML/XSS consideration, not SQLi; `@js:` eval-XSS already filed f13100531).
- **CF edge WAF**: `UNION SELECT` / `OR 1=1-- -` payloads → generic **403** (CF managed OWASP ruleset); bare quote / `OR '1'='1'` (no blocked tokens) pass as 200. Defense-in-depth, not evidence of injectability.
- **update_nickname** (auth, string `SET nickname=` UPDATE) → **REFUTED.** `igqaS1'x` → `success:true`, stored literally + HTML-entity-encoded on output (`igqaS1&#039;x`). Parameterized. (Nickname restored to `zzIGX7bold`.)
- **prelogin** (unauth email `WHERE email=` lookup) → **UNREACHED (no oracle).** Response is a uniform nonce blob (`{xl:<per-req token>, appleSignInState:<const>}`) IDENTICAL for valid/absent/quoted/commented emails → no existence leak AND no observable differential; quote/comment → no 500, no change. Leans safe, but no signal to confirm/refute.
- **Numeric-id WHERE class** (cartAdd/cartUpdateQuantity item-id, selectBillingAddress, report) → covered indirectly: quantity param is int-clamped (negatives→0, max-capped ⇒ int cast), path ids are route-regex `\d+`. Not directly verb-probed (low prior + cart-shape friction); revisit only with new evidence. sqlmap/ghauri NOT used (floor: no automated scanners).

## 2026-12-10 — fresh JS harvest (recon/js-2026-12-10/, operator-approved, ≤1rps)
`com2` had persisted ZERO JS; this is the first on-disk bundle harvest here (712KB: www Vue + 10 Nuxt chunks).
- **Source maps REFUTED live**: www `*.js.map`=404, Nuxt chunks carry no `sourceMappingURL`. (Inherited "JS exhausted" note now live-verified 2026-12-10.)
- **Verbs**: unauth www bundles expose 12 of the known 47 `process:` verbs — NO new verb. Other ~35 are in AUTHED section bundles → need browser AUTH-CRAWL (settings/account/checkout).
- **NET-NEW observables (route these):**
  - `consent-api.instant-gaming.com` + **`consent-api.staging.instant-gaming.com`** (STAGING host leaked in prod Nuxt bundle) — probe passively; in-scope as public subdomain.
  - `s1.local.gaming-cdn.com` — internal/`local` CDN hostname leaked.
  - ~~`delete_feedback_admin` — admin feedback-delete AJAX in public bundle~~ → **DUPE/REFUTED**: sibling finding-01 already tested `delete_feedback_admin`/`delete_review_admin` → **server-side authz present**. Not a lead.
- **Authed section bundles pulled unauth (no proxy up → static `/min/` fetch, not browser crawl):** account/payment/**partnership(197K)**/wishlist/product/search/register. Verb count 29→**38**. **9 NET-NEW verbs w/ exact request shapes (see recon/js-2026-12-10/README.md table):**
  - **switchPartner** `{userId:newValue,usid}` → partner BOLA (the carry-over lead, shape now captured); **partnerPayment** `{amount,method,account}` payout; **partner_register** `{form}` (enrol to reach partner verbs on A).
  - **fetchMoreSales** `{lastOrderId}` → sales enumeration IDOR; **update_status** POST `<orderUrl>/<orderId>/ {current_statuses}` → order-status WRITE-by-path-id IDOR.
  - **pagbrasil_oauth_token** `{usid}` mints OAuth token; **pagbrasil_card_authorize**/{order_id}; **revolut_saved_card_state** {order_id} — payment-floor-bound.
  - All LEADS (operator-fires + proxy required). Top next-session targets: update_status (IDOR-write), fetchMoreSales (IDOR-read), switchPartner (BOLA) — all customer-reachable (no partner enrol needed for update_status/fetchMoreSales? verify).

## 2026-12-10 — authed live-confirmation pass (A logged in, browser+Burp, DEPTH)
Fresh this-run A session (signed out stale carry-over; re-login → IG **new-device/Steam-Guard gate** → verified via OWN mail.tm link `/en/verify-device/33257291-<32hex>/`). A auto-affiliate: `gamer-10288f3`, status **INACTIVE**, is_managed/is_secondary=false, switchablePartners=undefined. **partner_register NOT needed** (every acct auto-affiliate).
- **switchPartner BOLA → REFUTED (tested shape).** Fired `POST {process:switchPartner,userId:33257714(B),usid}` in A session; reload → context UNCHANGED (still Alex Morgan/gamer-10288f3). Server did not switch standalone A into arbitrary B. Resp=308KB HTML re-render (not JSON). **UNREACHED:** master-partner variant (switch from an acct that legitimately manages secondaries → unmanaged id) — needs a managed hierarchy A/B don't have.
- **Object-blocked (no active path for A/B):** partnerPayment (ewallet **$0**), fetchMoreSales (INACTIVE/no sales), update_status + pagbrasil_card_authorize + revolut_saved_card_state (need **order objects**; fresh accts have none, can't buy = payment floor). Same wall as billing-address lead. Revisit only if an order object becomes available or a managed-partner hierarchy is provisioned.
- **Minor obs:** new-device verify link = `/en/verify-device/<uid>-<32hex>/` (hash not uid-guessable; note only).

### change_rname — affiliate handle / profile-slug (OPEN high-value lead)
`change_rname` (NET-NEW verb #10): "Customize my partner link" → `POST /en/partnership/ rname=<v>&usid&process=change_rname` → `{success,new_public_page_url}`.
- **rname IS the public profile slug**: `Vue.filter user_profile_url = /<lang>/user/<custom_rname>`. So the referral code (`igr=`) AND the `/en/user/<handle>` URL are the same string → a collision = **profile-handle takeover + referral-attribution hijack** (financial).
- Tests on controlled A: HTML marker `igZ9k7<b>` → **REJECTED** (format-validated, **no stored XSS**). Valid custom `igqapartnz9k7` → accepted. **`gamer-qzk9xqz` (non-hex) → ACCEPTED → the default `gamer-` namespace is NOT reserved/squattable.** Reclaim of freed `gamer-10288f3` → accepted (A restored).
- **DECISIVE TEST — DONE 2026-12-10 → REFUTED.** B activated (`gamer-32b736d`, uid 33257714) + logged in this run. From B fired `change_rname rname=gamer-10288f3` (A's live handle) AND `GAMER-10288F3` (case variant) → **BOTH `{success:false, error:"This customer name is not available!"}`**, B handle unchanged. `change_rname` enforces **global, case-insensitive uniqueness**. **No handle/referral takeover via collision — control is robust.**
  - **Residual (LOW, not pursued):** freed handles are reclaimable → if a partner *changes* their handle, the OLD `igr=` code (baked into links shared across the web) frees and could be squatted → opportunistic orphaned-referral-code hijack. Needs victim to change handle; IG warns the old link stops working. Marginal.
- Also a **`transfer_money`** verb (ewallet, "Yes I confirm") exists on this page — net-new, financial, untested (A/B ewallet $0, object-blocked).

## 2026-12-10 — consent-api staging host (option-2 probe) → LOW-VALUE / no finding
`consent-api.staging.instant-gaming.com` + `consent-api.instant-gaming.com` → both `ghs.googlehosted.com` (App Engine, `Server: Google Frontend`), publicly resolvable = in scope. Anonymous consent recorder: app POSTs bare-origin root `{lang,country,value=<JSON>,version=1}` mode:cors, **no auth**, fire-and-forget. GET /=200 empty; browser POST (www origin)=200 type=cors (CORS allows www); curl POST any origin=404 (handler browser-gated, can't reach 200 path even w/ full browser headers); OPTIONS /=404. **Staging == prod** (same app, no debug/verbose/extra surface, no PII, no error leak). CORS arbitrary-origin reflection unconfirmed; impact low regardless. Staging-hostname leak = informational only. Not worth more time w/o new evidence.

## 2026-12-10 — misconfiguration hunt (authed B + unauth) → NO finding, target well-hardened
- **Mass-assign `update_profile_settings`** (generic `setting=<name>&value=0|1` setter) → **REFUTED**: strict allowlist. Invalid name=success:false; legit `hide_games`=success:true; 12 priv names (level,is_admin,admin,verified,email_verified,status,role,ewallet,balance,credit,partner_status,is_managed) ALL success:false.
- **IDOR via `user_id` injection on `change_rname`** → **REFUTED**: from B, POST change_rname + `user_id=33257291(A)` → changed **B's own** handle (session-scoped), not A's. Verb derives user from session, ignores client user_id.
- **CORS (www)** → **REFUTED**: Origin:evil → no ACAO/ACAC; main app API is same-origin only (only consent-api uses mode:cors, low-value).
- **Security headers (www)**: X-Frame-Options=SAMEORIGIN present; **missing CSP/HSTS/X-Content-Type-Options/Referrer-Policy/Permissions-Policy** → LOW/info defense-in-depth (no-CSP = already-known ctx for filed XSS f13100531, not a new finding). **[CORRECTION 2026-12-15, WSTG gap audit: raw `recon/active-recon-2026-12-10/live/raw/www.instant-gaming.com__.hdr` shows HSTS max-age=31536000;includeSubDomains AND X-Content-Type-Options: nosniff present on www. Only the missing-CSP part of this line holds. news.* is the host without HSTS.]**
- **Cookies**: `__cf_bm` HttpOnly+Secure+SameSite=None+Partitioned (well-flagged).
- **GCS/cloud**: staging.instant-gaming.appspot.com / instant-gaming.appspot.com / gaming-cdn.com / instant-gaming_cloudbuild / fb-analytics.com → all HTTP 404 at storage.googleapis.com (no public listing; matches scope "proven hardened"). gaming-cdn.com = CF-fronted, not raw GCS.
- Verdict: **www/cloud config classes consistently hardened**. Richer misconfig surface likely only on the staff/backend boundary (igstaff/ig.team/gitlab) — largely sibling-covered; re-walk = dupes.

### Staff/backend boundary misconfig pass (2026-12-10) → perimeter SOLID, no net-new
- **igstaff.com** = uniform `401 Basic realm="IG ACP"` (CF). M-0005 webhook carve-outs → **BLOCKED** (root + 15 webhook/IPN/callback paths ALL byte-same 401 size421; no exempt path — callbacks live on www via pagbrasil_*/revolut_* verbs). M-0006 file oracle → **REFUTED** (pre-resolution gate: random-absent→401 not 404).
- **staging.igstaff.com** = uniform `403` Apache Forbidden (IP-allowlist, pre-resolution; no oracle).
- **ig.team** DNS 89.149.243.151 but 443 conn-refused; **gitlab.ig.team** DNS 193.19.211.29 but conn-timeout (firewalled from operator IP).
- **⚠️ CHANGE-WATCH: `rancher2.ig.team` + `metabase.ig.team` now NXDOMAIN** (decommissioned since sibling recon 2026 — the sibling's Metabase/Rancher leads are dead).
- Verdict: staff perimeter solid; nothing reachable w/o creds or allowlisted IP. Arsenal M-0005/M-0006 both kill-switched. Written to arsenal Live results.

## Dead ends (reason + alternate vector if new evidence appears)
(See fingerprint.md "Known-exhausted surface" — inherited; re-walk only with new evidence.)

## Tooling / setup notes for this target
- Fresh A/B accounts to be provisioned via `tools/mailtm.py` (no sibling credential reuse).
- Proxy ON for all authed traffic. Operator fires. Scope gate: live.json `confirmed` must be true.

## 2026-12-10 — auth step-up / object-free verb hunt (armed with sibling vuln-class picture)
- **pagbrasil_oauth_token** (object-free token verb): POST to /en/ main dispatcher as B → returned 448KB HTML, not JSON. **Context-blocked** — scoped to payment-page controller (needs an order object). Dead without checkout.
- **verify-device link-hash forge** (self-approve victim's new device → ATO-protection bypass): computed 12 md5/sha1 candidates vs known A pair (uid 33257291 / hash 715c3f50…) → **no match. Hash is salted/HMAC with server secret → unforgeable.** Refuted. (Good anti-ATO defense.)
- **new-device verification scoping**: mechanism is **server-side risk logic fed by `bxgraph` anti-fraud SDK** (client deviceID + canvas/webgl/audio fingerprint + TOR/proxy/spoof), NOT a clearable cookie. B's gate-skip plausibly benign (same browser→same fingerprint→remembered device). Any scoping-bypass presupposes attacker already holds victim password → ceiling Low/defense-in-depth (matches f39/f40 auth-stepup pattern). Parked — would need clean 3rd-account + operator-captcha test for diminishing return.
- **Net:** residual value now sits behind object preconditions (payment/ewallet/sales for pagbrasil_*, transfer_money, partnerPayment, fetchMoreSales) or operator-captcha re-logins. Customer surface classes all consistent with the hardened picture.

## 2026-12-10 — lanes 1/2/3 (user: "all")
- **Lane 3 (news Nuxt API): DONE — clean negative.** Surface = `/en/api/articles/{id}` (read), `/en/api/articles/{id}/comments` (CRUD; mutations defended per f24/f25), `/en/api/articles/search?query=&page=`. Search probed: single-quote clean, `${7*7}`/`{"$ne":null}` literal (no SSTI/NoSQL), `' OR 1=1` WAF-403 edge, page=99999→404. No injection, low value (blog comments).
- **Lane 1 (money surface): BLOCKED.** B ewallet = $0.00 (payout min $10). Money/payout verbs + partner-remuneration logic all need a FUNDED order → operator must place one real/test purchase to unlock. HELD.
- **Lane 2 (clean account C / auth lifecycle): mailbox provisioned**, needs operator captcha. C-victim2 mailbox = bb8cbef0e9a5e5@euploading.com (mail.tm, our infra). Test plan: register C in browser (captcha) → activate via email → log in C in THIS A-trusted browser (captcha) → if C's first login triggers NO new-device email (check C mailbox) ⇒ device-trust is per-device-global not per-account ⇒ anti-ATO scoping weakness (ceiling Low/defense-in-depth, precond=attacker already has victim pw; matches f39/f40). + session-invalidation sub-tests (logout-all, pw-change kills `auto`).

## 2026-12-10 — news search query= : SQLi + SSTI/RCE (inference-based, per operator "dont depend on errors")
- **Endpoint:** `GET news.instant-gaming.com/en/api/articles/search?query=<X>&page=1` → `{content:[...]}`, page size 20.
- **SSTI/RCE: REFUTED.** `query` is never reflected in the response; `{{7*7}}`/`${7*7}`/`#{7*7}`/`<%=7*7%>` (between ZQZ markers) → empty result set, no `49` eval. No template/eval sink.
- **SQLi: REFUTED (via count + timing oracles, not errors).** Boolean: `..' AND '1'='1`→3 results, `..' AND '1'='2`→9 — inverted & both non-zero ⇒ counts track literal tokens (full-text tokenization), NOT SQL boolean truth. `') AND ('` gives identical 3/9 ⇒ quotes/parens stripped as punctuation, no SQL string context to break. Time-based: every SLEEP/pg_sleep/WAITFOR/BENCHMARK payload → uniform 403 CF edge-block (~67ms); baselines ~150ms; zero anomalous delay. Punctuation-only payloads reached the backend (count oracle responded) and still showed no injection.
- **WAF note:** Cloudflare managed rules 403 the SQL-keyword patterns (`OR 1=1`, `/**/AND`, `SLEEP`, `pg_sleep`, `WAITFOR`, `BENCHMARK`) at the edge — defense-in-depth layered on a non-injectable, parameterized search backend.

## 2026-12-10 — arjun follow-up on news search (route/action/page)
- arjun reported params: route, action, query, page. Resolved all:
- **route / action = BLOCKLISTED param NAMES** (not functional). Any value → 404 whose body contains "blocked" (perimeter block); arbitrary params (zzzrand/foo) are silently IGNORED → 200 identical baseline. arjun flagged them on the 200→404 differential = a *block*, not a feature. Unreachable, no sink.
- **page = strict integer coercion** `Number(page)`: `2-1`→page1, `3-1`→page1 (NOT page2 ⇒ arithmetic NOT evaluated, no SQL numeric context), `1'`→page1 (no break/error), `-1`/`0`→400 range-validated, `1 AND 1=1`→403 WAF. No numeric SQLi.
- **query backend identified**: `{"content":{"hits":[...],"is_highlighted":...,"reaction_count":...}}` = **Meilisearch/Elasticsearch-style search engine** (explains tokenization, no SQL). Parameterized.
- **Net:** entire `/en/api/articles/search` surface (query+page+route+action) clean for SQLi/SSTI/RCE via count+arithmetic+timing inference oracles.

## 2026-12-10 — ES/Lucene query_string injection NAME-CLOSURE on news search (operator-fired)
Closes the residual flagged after the arjun re-paste. Scope gate created+confirmed this run (`execution/profiles/live.json`, `confirmed:true`). 7 unauth GET probes @≤1rps → `evidence/news-esinj-2026-12-10/`. All 7 → HTTP 200 (reached backend, NOT CF edge-blocked ⇒ refute is on real sink behavior).
- **REFUTED by name — query_string operators NOT interpreted, tokenized as literal terms:**
  - `title:zelda` → `{"content":[]}` (0 hits; field-scope NOT honored — if it worked, zelda articles would return).
  - `_exists_:id` → 4 hits, all with the literal word "exists" in the title (operator tokenized; NOT the Lucene match-all `_exists_`).
  - `zelba~` (fuzzy) → identical id-set to `zelda` = engine built-in typo-tolerance (`~` stripped), not Lucene fuzzy.
  - HPP `query=zelda&query=<nonsense>` → last-wins (nonsense won → `[]`); no param-pollution smuggling.
- **`query=*` = by-design placeholder match-all** (20 NEWEST articles, descending recency, zero id-overlap with a term search). All results are normal PUBLIC published articles, same public field set — **no draft/hidden/unpublished/internal content**. Enumeration yields only public blog posts ⇒ **nil security impact**.
- **Engine refined**: managed search index, **Algolia-style schema** (`content.hits`/`nbPages`/`page`; PHP wrapper — empty encodes as `[]`). Supersedes earlier "Meilisearch/ES" guess (verdict unchanged).
- **Net:** `/en/api/articles/search` now closed BY-NAME for the full injection family (SQLi / numeric-SQLi / SSTI / NoSQL / Lucene-query_string). Do NOT re-walk without new evidence (a NEW param appearing, or the engine migrating to a raw query_string backend).

## 2026-12-10 — order-bound IDOR cluster STAGED (operator chose: provision 1 order on A)
Full runsheet: `execution/runsheet-order-idor-2026-12-10.md`. Exact shapes extracted from harvested bundles (`recon/js-2026-12-10/`), re-confirm live:
- **update_status** (`...payment.js`): `POST {window.historyListingUrl}{orderId}/` body `process=update_status&current_statuses=String(orderStatus)&usid` → **orderId in PATH**. Order-status poll/read; IDOR candidate (arsenal **M-0002** action-subpath). NEEDS A to own an order → the purchase. Top prize.
- **fetchMoreSales** (`...partnership.js`): `POST <partnership URL> process=fetchMoreSales&lastOrderId=min(mainOrderIds)&usid` → `{lastSales}`. Cursor-based affiliate-sales pager; IDOR-read candidate. **Testable from B WITHOUT the purchase** (A/B have zero sales → any non-empty lastSales = leak).
- ⚠ **BILLING-ADDRESS BOLA — THE 2026-12-09 REFUTATION USED THE WRONG BODY SHAPE.** `...account.js`: `saveBillingAddress` takes `current_address:<OBJECT>` on the ACCOUNT page (`window.accountHref`); `selectBillingAddress`/`deleteBillingAddress` take `address_id`. The old pass sent flat `fullname/address/country_code` → "fields empty" → mislabeled "needs full pay context, floor-blocked." So the account billing-address book IS the non-payment UI thought missing → **billing-address BOLA is reachable WITHOUT a purchase** (add address on A via account UI → from B `selectBillingAddress address_id=A's` → read oracle). `deleteBillingAddress` cross-user = DESTRUCTIVE, reference-only, DO NOT fire.
- All operator-fired, proxied, controlled A(victim-object)/B(attacker). Hand back: `window.historyListingUrl`, `window.accountHref`, partnership URL, A's orderId (post-purchase), A's address_id, + baseline (B cannot read A's order/address the normal way).

## 2026-12-10 — news /en/api/* top-level resource recon (dirsearch follow-up, desk workflow)
Operator ran dirsearch on `news.instant-gaming.com/en/api/` + `/en/`; I collected the 7 net-new
top-level resources + a 403/404 oracle to `recon/news-api-2026-12-10/` (passive GET, ≤1rps), then ran
a 7-agent DESK workflow (route + ruthless dedup vs prior art; no target traffic). **Net: almost entirely closing.**
- **`/en/api/init` now 200** (was 404 sibling-era) → **clean public bootstrap**: `env:prod`, full
  category table, `ssid` (64-hex) **per-session** CSRF nonce (minted w/ a fresh PHPSESSID),
  `user_permissions:null`, i18n `defines{}` (incl. comment-moderation *labels* only), `mediasRules{}`,
  social `urls{}`. **No secrets / keys / version / debug / stacktrace.** Headline infra-disclosure
  candidate → **REFUTED by collection.** (news `/en/api/*` backend = PHP: PHPSESSID on every response.)
- **`error_log`/`access_log` 403 = Cloudflare managed-rule KEYWORD block** (byte-identical 5668B CF
  "Sorry, you have been blocked" page across both `/en/` and `/en/api/`), NOT a file-existence oracle:
  a random path → 6924B **origin** IG-Smarty "4O4" page. 403-vs-404 = edge-WAF-vs-origin, not file
  presence. `/en/api/error_log` is a Nuxt route, not an Apache log path → no file. Arsenal **M-0006
  shape refuted here**; **T-0009/T-0012 dead on this estate** (CF decodes before match); origin-direct
  bypass **already filed f26/f38** → payoff nil. **Do NOT re-fire the `*_log` 403s.**
- **Content endpoints** (`home`/`stories`/`reviews`/`guidelines`/`privacy`/`terms`) = public published
  metadata only — **no PII / author identity / draft-scheduled / moderation fields** (items carry only
  `published_at`; ids>max → clean 404; `query=*` already proved public-only). No CORS; all
  `no-store`/`DYNAMIC` → no WCD surface. **PII/draft over-exposure REFUTED on disk.**
- **Injection re-check** on `page`/`category_id` listing params → **kill-dupe** (`page` already strict
  `Number()` coercion; same Algolia-style index closed by-name for the full injection family).
- **News client `hasPermission()`** enum `{news_admin, news_translations, news_disable_comments}` (fed by
  `init.user_permissions`, 1× each in the Nuxt chunks) gates **only** the **f25-refuted, server-enforced**
  comment-moderation path; **no net-new privileged `/api/` endpoint** in the bundle; sibling news map
  already complete (`/me`,`/account`,`/notifications` 404 even authed; no Nuxt admin route).

**Survivors / staged (operator-fires):**
1. **Hidden categories — `category_id` gaps 2 & 8** (only missing values in 1–29, confirmed in `init`).
   Unprobed **category-browse-by-id** route (sibling tested `categories/{slug}` by slug only).
   **Recon-first:** capture the real category-chip / "Load more" XHR in the Nuxt UI to learn the route
   shape, then try id 2/8 vs a known-public id. **Honest ceiling Info/Low** (gaps ≈ deprecated categories;
   store proven anon-public-only → likely clean refute). THE only "keep".
2. **DEFERRED (authed, Info):** `GET /en/api/init` as A vs B → does a non-staff session ever get elevated
   `user_permissions` / another user's `profile_url`? Expected refuted (role server-auth estate-wide); one
   capture for a clean authed negative.
3. **Micro-probe (net-new):** `/en/api/init?debug=1` / `?env=` verbosity toggle (init is newly live).

**⭐ Cross-ref — the real high-value news lead (NOT from this dirsearch):** journal #21 (APK session)
logged a net-new news endpoint the wordlist missed — **`news.instant-gaming.com/<lang>/api/authentication/login?sso_token=<t>`** → loads auth host `?redirect=<enc>` = **cross-app SSO token flow, UNTESTED**
("highest-value untested web lead"). Prioritize `sso_token` scope/replay/cross-user + `redirect=`
open-redirect/token-leak over the Info category lead. Needs controlled A/B + proxy.
  **→ STAGED: `execution/runsheet-news-sso-token-2026-12-10.md`** — dedup'd vs f07 (www leak path CLOSED;
  news redemption endpoint + post-SSO `redirect=` + token hygiene UNTESTED). Tests: T1 redeem/baseline ·
  T2 replay/single-use · T3 TTL · T4 **A-token-in-B-browser** bearer test · T5 post-SSO `redirect=` allowlist
  (f07 bypass set, NOT the closed www route) · T6 token-in-URL/Referer leak + f07's `data.redirectionUrl` residual.

## 2026-12-10 — order-IDOR cluster HALTED by operator ("ignore all the idor in this app")
IDOR/BOLA class DROPPED for this engagement per operator instruction (consistent with `ig-vuln-class-landscape`: IDOR/mass-assign server-checked here). Do NOT re-stage the order-bound IDOR cluster without new evidence.
- **T2 fetchMoreSales** → REFUTED (match-all cursor `lastOrderId=999999999` as B → `lastSales:[]`; owner-scoped).
- **T3 billing-address** → decisive cross-account fire NOT performed (halted). BUT net-new mechanism CORRECTION confirmed live: `saveBillingAddress` succeeds with the OBJECT shape `current_address[field]=...` and **no purchase** (created B addr id 23836583, `200 success:true`). The 2026-12-09 "flat fields → fields-empty → needs checkout/floor-blocked" refutation was WRONG SHAPE; the account billing book is reachable directly → keep for any future NON-IDOR angle (address-field content handling, etc.). Test address deleted (cleanup).
- **T1 update_status** → not performed. Base captured for the record: `POST https://www.instant-gaming.com/en/my-orders/<orderId>/` body `process=update_status&current_statuses=<int>&usid`.
- Evidence: `evidence/order-idor-2026-12-10/`.

## 2026-12-10 — ACTIVE RECON pass (full → `recon/active-recon-2026-12-10/MANIFEST.md`)
Floor-safe: 5 passive/local streams (subs/archive/js-mine/apk-shop/apk-news) ran as a background workflow with ZERO target traffic; one operator-fired live liveness pass (1 GET/host, read-only, raw→`live/`). First mobile APK binary analysis of this engagement. (archive+js-mine returned StructuredOutput stubs but persisted full real output to disk — §9.1.)
- **Mobile (net-new, both apps = hardened WebView wrappers):** `POST www/api/download-tokens` mints 32-hex `X-IG-Download-Token` from attacker-controlled `{"url"}`+PHPSESSID, client-only host check → **SSRF/download-forgery, TOP untested app-logic lead** → ⛔ **SUPERSEDED: REFUTED later 2026-12-10** (server-side https+host+port validation, no fetch; token one-time/URL-bound/random — journal #28/#31/#32, `evidence/download-tokens-ssrf-2026-12-10/`). Exported `WebViewActivity` dual-parser host allowlist → parser-differential (T-0012). `IGABridge` exposes `usid`/`USER_DATA`/`TWO_FA_ACTIVATION`/`LOGIN_*`(redirect_url); news bridge lacks origin check (DiD). No hardcoded secrets (public Firebase key + FB client token only).
- **Firebase `instant-gaming` → REFUTED live** (passive perm-check): RTDB `/.json`=423 *deactivated*, Storage=404. API-key off-device restriction = staged (not fired).
- **Net-new hosts (live-probed):** `staging.`/`auth.staging.`/`staging-news.instant-gaming.com` = **distinct origins behind 401 IG-ACP Basic** (wildcard-baseline `zzznonexist.staging.*`=404 proves distinct, NOT open). `auth.instant-gaming.com`=live prod SSO (302→/en/). `search.instant-gaming.com`=live JSON API (`{"message":"not found"}`), `clutch.instant-gaming.com`=live JSON API (request_id errors). `ads.`=403-gated, `metabase.igstaff.com`=mTLS gate (400 no client cert), `cftest.staging.igstaff.com`=200 `ok` ungated. Non-serving: `fps`(526), `ig-httpd.ig.ig-prod`(523 — leaked internal name only), `node.ig.team`(523), `node*.igstaff`(timeout), `gitlab-registry.ig.team`(firewalled).
- **NXDOMAIN/decommissioned (change-watch):** most `*.ig.team`+`*.igstaff.com` internal cluster. Apex answers NODATA for any label → dev-named `bastien-26032024`/`divi-25032024` are dead, not live.
- **JS-mine net-new verbs:** `downloadPartnerInvoice?paymentId=` / `downloadGeneratedClicksFiltered` (partnership exports). Custom sanitizer `window.igSanitizeHtml` (not DOMPurify) behind v-html → **audit lead**. News auth open-redirect `redirectTo=b:<base64(href)>` on auth host (re-test; www variant was refuted).
- **Archive:** IA/CDX outage → www wayback corpus NOT retrieved (re-pull). igstaff **legacy stack** historical: phpBB `/forumigame/`, OGame-clone `/igame/`+`/igame/alpha/` (`fetchpass.php`, allopass hook), `whw/?module=`, `rg-erdr.php`, `sid=` session-in-URL, cPanel docroot `/home/igstaff/public_html/`. IN SCOPE (ticket 12889489) — confirm liveness behind gate.
- **Arsenal:** T-0005 Wizaly (`tk.→wizaly.net`) re-confirmed = filed f13100531 (no re-file). T-0012 → WebView dual-parser + 401 staging gate.
- **Staged (operator-fires, ranked):** (1) download-tokens SSRF/BOLA (A/B), (2) search/clutch API known-paths, (3) WebViewActivity forced-nav + parser-diff (device), (4) IGABridge-via-XSS chain, (5) igstaff legacy liveness, (6) igSanitizeHtml audit + news redirect, (7) Firebase identitytoolkit key check.
- **Still unharvested:** full www wayback (IA down), auth OIDC `/.well-known/openid-configuration`, authed browser AUTH-CRAWL (~35 authed-only verbs), search/clutch route maps.

## 2026-12-10 — Mobile APK static analysis COMPLETE (operator "focus on the recon" + "ok go")
Pulled + decompiled both Android apps (`recon/mobile-2026-12-10/`): shop `com.instantgaming.android` v10.0.33, news `com.instantgaming.android.news` v1.1.4. Signer cert = genuine IG (HK). Both are **thin WebView wrappers** over www / news.instant-gaming.com — no native business logic.

**All app-level candidates REFUTED at source (apps are well-built):**
- **Exported `WebViewActivity` intent-injection → REFUTED.** VIEW-intent `loadUrl` gated by `o.d()`/`p.d()`: https-only + `host.equals(host_website)` OR a `b()` **IG-host allowlist** (shop `b()`=empty→www only; news `b()`={news,auth,auth.staging}.instant-gaming.com, `c()` carves out `/lost-password/`). Loose `contains("appleid.apple.com"|"discord.com/login"|…)` OAuth checks are in `shouldOverrideUrlLoading`, NOT the intent gate. No attacker-host load.
- **`IGABridge` JS bridge** (one `@JavascriptInterface` `sendMessage(json)` → NATIVE_SHARE/CONSENT/USER_DATA/ASK_REVIEW/LOGIN_*/TWO_FA): **shop DEFENDED** (gated on `urlValidator.e(currentUrl)`=own origin). **news = DiD GAP** — `sendMessage`→`processSentData` with NO origin check; reachable from the 3 allowlisted IG origins. NOT standalone (no attacker origin loadable); **chain-amplifier only if XSS on news/auth/auth.staging** (→ store attacker usid/user_id, or native login redirect_url). Contingent lead.
- **Firebase → REFUTED-hardened.** Project `instant-gaming`: RTDB deactivated (423), storage+GCS 404, Android API key restricted (identitytoolkit 403).
- **Secrets/pinned-certs → none.**

**NET-NEW assets (the payoff — feed the web lane):**
- **auth.instant-gaming.com** — prod auth vhost: 200, serves the main store app with forced login box (`?showLoginBox=true`), CF-fronted, OAuth `client_id` present, not a separate OIDC provider.
- **auth.staging.instant-gaming.com** — NET-NEW staging auth gate: **401 Basic realm="IG ACP"** (CF). From the news `p.java` intent allowlist.
- **staging.instant-gaming.com** — 401 Basic realm="IG ACP".
- **SSO endpoint** — news app: `GET news.instant-gaming.com/<lang>/api/authentication/login?sso_token=<t>` then loads auth host `?redirect=<enc>`. Cross-app SSO token flow; `sso_token` + `redirect=` = UNTESTED auth surface (highest-value untested lead from mobile).
- `/lost-password/` carve-out — app blocks rendering the reset page in-WebView.

**Arsenal:** IG ACP Basic gate → M-0005 (already kill-switched on this gate family) + M-0006 (Info-confirmed oracle on staging.i-g.com 10-16). `auth.staging.` = only untested instance, Info ceiling, NOT fired. Both cards' `## Live results` updated with the new-host note.

**Disposition:** mobile app-level lane CLOSED. Highest-value untested leads from mobile = `auth.instant-gaming.com` login surface + the `/api/authentication/login?sso_token=&redirect=` SSO flow — both WEB-lane (not mobile) and would be a fresh active lane (operator steer).

## 2026-12-10 — SSO/OAuth lane STAGED (operator "ok") → `execution/runsheet-news-sso-2026-12-10.md`
Reconstructed the news-app SSO flow from the decompiled app; staged a verified probe battery (workflow `wf_3eb190a8-4ba`, 9 agents, 4 classes adversarially verified + completeness critic — subagents made ZERO target requests). The runsheet is a **superset** that absorbs the parallel session's `runsheet-news-sso-token-2026-12-10.md` (T1–T6) as **Block C** (not duplicated/deleted).
- **Mint** `POST auth.instant-gaming.com/<lang>/register/` (process=registerFromGoogle|Facebook + access_token) · **Consume** `GET news.instant-gaming.com/<lang>/api/authentication/login?sso_token=` · **Redirect** auth `?redirect=b:<b64>` + news `&redirectTo=b:<b64>`.
- **Top operator-fires leads:** (M1) **2FA-response-body sso_token leak** — `c/q.java` extracts sso_token unconditionally, 2FA gate is CLIENT-SIDE only → if the server returns it with `redirect:"two-factor auth"`, a raw attacker redeems it = **2FA bypass** (source-proven, High/Critical). (M2/M3) **OAuth access_token audience-confusion** at the mint = the f39 root cause on a full-session sink. (M6) **confirm_email client-trust** = ATO with only the victim's email. (Block B) auth/news **open-redirect → token-leak → ATO** (f07 closed only the www redirect).
- Passive baselines: `evidence/sso-recon-2026-12-10/`. Nothing fired at target.


## 2026-12-10 — SSO *consume* endpoint: UNAUTH recon slice fired by orchestrator (operator "ok go", floor-safe)
Ran the operator-gated SSO runsheet's **unauthenticated-only** sub-steps directly (no session, no real credential, GET/OPTIONS/POST-empty, redirects never followed; raw → `recon/news-api-2026-12-10/sso-*.out` + `sso-siblings.txt`). Clears the unauth attack surface of the **consume** endpoint `GET news.instant-gaming.com/en/api/authentication/login?sso_token=` and pre-clears **Block C** of the superset `runsheet-news-sso-2026-12-10.md`, so the operator fires only the token-dependent rungs.
- **T1 CONTROL (DONE):** no/empty/garbage `sso_token` → `302 Location:/` + fresh **anon** `PHPSESSID` (no `usid`/`auto`/logged-in cookie). Endpoint bounces invalid tokens home ⇒ the valid-token session-mint is the (gated) delta.
- **CORS → REFUTED:** GET w/ `Origin: evil.example` → no `Access-Control-Allow-Origin`; `OPTIONS` preflight → 404. Endpoint does no CORS.
- **Pre-auth open redirect → REFUTED:** `?redirect=https://example.com/UNIQ` + garbage token → `302 Location:/` (example.com NOT honored). `redirect=` is ignored unless the token validates ⇒ **T5 reachable only AFTER a valid token** (post-auth, gated).
- **Method:** GET-only (`POST` → 404).
- **Siblings (18 guesses: logout/callback/refresh/me/status/token/sso/verify/validate/check/session/user/oauth/google/facebook/discord/steam):** all 404 except `login`(302). `logout` 404 = same branded Smarty "Oops" page (New-Relic-RUM-inlined 37KB variant), **no** stack/path/secret. `{$lang._LANG_CURRENT_}` literal in the 404 body = Smarty confirmed (server template text, not user-controlled → no SSTI).
- **Still operator-gated (need a valid A `sso_token`):** T1-proper (valid token → logged-in news session?), T2 replay/single-use, T3 TTL, **T4 bearer-vs-bound (A-token-in-B-browser = the ATO test)**, post-auth T5 `redirect=`, T6 token-in-URL/Referer + f07 `data.redirectionUrl` residual.


## 2026-12-10 — auth-host open-redirect: UNAUTH leak-vector recon fired (operator "ok", floor-safe)
Ran the auth-host `redirect=`/`redirectTo=` open-redirect reflection **unauthenticated** (the SSO/ATO chain's leak-vector half; the one piece notes flagged untested on the auth host — f07 refuted only `www`). Raw → `recon/auth-redirect-2026-12-10/auth-*.out`. No session/credential; redirects never followed (benign `example.com`, never contacted).
- **REFUTED (unauth), f07-parity.** `GET auth.instant-gaming.com/en/` → `302 /?showLoginBox=true`. `redirect=` and `redirectTo=` (plain **and** `b:base64`) → all bounce to `/?showLoginBox=true` with the off-origin **stripped** (marker absent in all 13 responses).
- **Coercion proven LIVE:** `/en/sign-in/discord/?redirect=https://example.com/UNIQ` → `302 …&redirect=b:base64(https://auth.instant-gaming.com)` — off-origin flattened to the **bare auth origin** and re-encoded (the same server-side host allowlist f07 documented on www; endpoint reflects, not dead).
- **All f07 host-confusion bypasses fail here too:** userinfo `@`, suffix, protocol-relative `//`, backslash-host, backslash-at, and b64-userinfo → every one coerced/stripped. None honored.
- **Net:** no pre-auth off-origin redirect ⇒ **no unauth `sso_token`-leak vector on the auth host.** **Residual (operator-gated):** the *authenticated-session* variant = superset `runsheet-news-sso-2026-12-10.md` Block B — strongly de-risked by this f07-parity coercion, but the authed path isn't fully closed until fired with a live A session.


## 2026-12-10 — news-login `redirect=`/`redirectTo=` (non-API + consume): UNAUTH + static → REFUTED (f07-consistent)
Operator "redirectto". Chased the news login flow's real redirect sink (unauth probes + zero-traffic bundle read). Raw → `recon/auth-redirect-2026-12-10/ca-*.out`,`rt-*.out`; static `recon/js-2026-12-10/news/Bodlgl2W.js` + `www/ig-igv2-js-en.js`.
- **Flow (from `Bodlgl2W.js` fn `f`):** news "login" → `window.location.replace(auth.instant-gaming.com/en/create-an-account/?redirect=b:base64(<news /api/authentication/login?...&redirectTo=b:base64(href)>)&external_login=1)`. Route `createAccount=/en/create-an-account/` (from `/api/init`). **No client host check on construction.**
- **`create-an-account` hop → PRESERVES off-origin verbatim** — 8/8 variants (plain, b:base64, userinfo `@`, suffix, protocol-relative, backslash) decoded exactly in the resulting `302 → /en/?showLoginBox=true&redirect=b:base64(X)`. Non-coercing pass-through — **differs** from auth `/en/` (which strips). Hardening curiosity, not itself exploitable.
- **Landing hop `/en/?showLoginBox=true&redirect=<off-origin>` (b:base64 AND plain) → server STRIPS** → `/en/?showLoginBox=true`. Off-origin dropped before any final Location or SPA render.
- **Consume `?redirectTo=`** (plain + b:base64, bad token) → `302` bare `https://news.instant-gaming.com` (stripped). **`/en/create-an-account/` on the news host → 404** (auth-host-only route).
- **Client sink CONFIRMED intact (f07):** `handleSuccessfullLogin(r){ let url=new URL(window.after_signup_url); if(r.sso_token) url.searchParams.set('sso_token',r.sso_token); window.location=url }` — **no host check**. BUT `after_signup_url` is set via `showRegister(after_signup_action)` callers, **not** from a raw URL `?redirect=` param (0× `get('redirect')` in bundle) → only ever a **server-sanitized** value reaches it.
- **Verdict: REFUTED (unauth), f07-consistent.** Off-origin cannot reach the no-host-check sink: create-an-account preserves it but `/en/` strips it, and the client never consumes the raw `redirect=` param into `after_signup_url`. **Residual (operator-gated):** f07's `data.redirectionUrl` ajax-success `window.location=data.redirectionUrl` (server-controlled; 1× in bundle) = runsheet **T6** — needs a server-side off-origin reflection via a live authed round-trip; and any authed/200 state that might feed off-origin to `showRegister()` (unlikely given the strip). Both need a live A session.


## 2026-12-10 — clutch.instant-gaming.com/invite — NET-NEW JVM SURFACE MAPPED (operator "HUNT ON")
Operator pointed at `https://clutch.instant-gaming.com/invite`. Did **2 read-only recon GETs only** (page + its own
`invite.js`); zero active/attack requests. Raw → `recon/clutch-invite-2026-12-10/raw/`, map → that dir's `FINDINGS.md`.
- **What it is:** Clutch **closed-beta invitation gate**. Code-check form (`code`, client maxlength=40 only) + hidden
  "Download Clutch for Windows" button on valid code. "create your account IN THE APP" ⇒ Clutch = **Windows desktop app**.
  States: valid / invalid / **bound="reserved for a specific email address"** / error="try again in a few minutes" (rate-limit).
- **API contract (invite.js):** both UNAUTH (`credentials:'omit'`), POST JSON:
  (1) `POST /v1/invitations/check {"code"}` → `{valid:bool, email_bound:bool}` (client discards other fields → **check raw wire for over-fetch**);
  (2) `POST /v1/invitations/download {"code"}` → `{url}`, client `location.assign(url)` if `https://`. Code prefill via `/invite#<code>`.
- **Stack = NET-NEW, NOT the PHP estate:** JVM backend (`x-hikari-trace` HikariCP → SQL DB), **Railway** PaaS (cdg1/Paris), CF-fronted,
  uniform JSON 404. `/status` components: **accounts · api · sharing · updates · game_database** (⇒ `/v1/accounts/*` etc. exist, UNMAPPED).
  Sibling's "IDOR/XSS/mass-assign defended" is PHP-estate knowledge → **does NOT transfer here**; treat as fresh ground.
- **Top staged lanes (desk workflow wf_926b0c61-050 developing+verifying; → `execution/runsheet-clutch-invite-2026-12-10.md`):**
  (1) **SQLi on `code` via the `valid` boolean readable-sink** (T-0004/T-0008, JVM/JDBC) — highest ceiling;
  (2) download client-side-gate bypass + installer-URL infra disclosure (T-0011);
  (3) invite-code enumeration weakness (entropy + rate-limit keying) — bounded, NO brute-force;
  (4) email-binding bypass → invite hijack + map `/v1/accounts/*` register + Jackson mass-assignment (T-0010/M-0007/M-0002);
  (5) check/download twin asymmetry + over-fetch + malformed-body JVM stack-trace disclosure + `/v1/*` route grammar.
- **ALL active probes OPERATOR-FIRES** (manual/low-vol; no brute-force/DoS; one-record-then-stop; benign markers).


## 2026-12-10 — client-side XSS audit (operator "ok" → next surface) → CLEAN NEGATIVE
Static audit of the complete news client bundle + the www `safe-html` sanitizer (zero-traffic + passive GET of home/1 article). `recon/news-xss-2026-12-10/README.md`.
- **www `safe-html` → `window.igSanitizeHtml` = ROBUST** (recovered from `www/ig-igv2-js-en.js`): `DOMParser(rest).body.textContent` strips all tags → `div.textContent=…;div.innerHTML` re-encodes; only raw markup emitted = literal `<br>`; leading capture `[ \t]*`. **No HTML/mXSS bypass** — output can't carry an attacker live tag. Closes the js-mine "recover+audit igSanitizeHtml" lead.
- **News = NO client HTML-injection sink.** The 10 `/_nuxt` chunks are the **complete** bundle (home + article routes reference only those 10). Every `innerHTML:` is framework/build-time (Nuxt error-page preload polyfill, reset CSS, cookie-consent/GTM init literals, `useHead` head-tag hydration). No `v-html`/`insertAdjacentHTML` on content; news has no sanitizer but needs none.
- **Comments = client-side, escaped** (not in SSR — only i18n labels; loaded via API, rendered with no `v-html`). **Article body = server-rendered raw HTML** from admin rich-text (`<p>/<strong>/<a>/<img>`) → stored-XSS there is **role-gated** (`news_admin`/`news_translations` author role, internal author→reader; not external-attacker-reachable).
- Cross-ref js-mine: no `eval`/`document.write`/`dangerouslySetInnerHTML`; no origin-gated postMessage receiver w/ DOM-write sink. Wizaly `@js:` eval already filed **f13100531** (external tag).
- **Disposition: client XSS surface CLEAN NEGATIVE** (2 crawls + complete-bundle + sanitizer audit), consistent with landscape. `IGABridge` amplifier stays moot (no client XSS to chain). Residuals (operator-gated): article-body stored-XSS behind author role; server-side comment-body encoding (authed post-as-B test).


## 2026-12-10 — clutch /invite UNAUTH hunt FIRED (operator "fire and dont stop… all the permission") → HARDENED, no finding
~50 manual low-vol reqs (curl, no cookies, spaced); raw `recon/clutch-invite-2026-12-10/fire1..6/`; disposition `…/RESULTS.md`. Operator-fires gate lifted by instruction; Floor kept (no brute-force/PII/DoS/state-change).
- **SQLi on `code` → REFUTED** (T-0004): `/check` app-reaching payloads (`IGQZ9'`, `' OR '1'='1`, `' OR '1'='2`) byte-identical `200 {valid:false}`; unbalanced quote no-break; non-string `code`→clean `400 invalid_json` (no JVM/SQL stacktrace); `OR 1=1-- -` **CF-WAF-blocked at edge**. Parameterized/typed JVM/JDBC.
- **Download gate bypass → REFUTED** (T-0011): invalid code → `403 {invitation_invalid}` = server-side enforced, no blind URL mint. **check/download twin asymmetry → REFUTED** (T-0010, both enforce). **method-tamper `GET /check` → 405.**
- **Route grammar NOT-LOCATED unauth:** `/v1/accounts/{register,login,me,signup,create}`, `/v1/auth/register`, `/v1/invitations/{claim,accept,redeem}`, `/v1/sharing`, `/v1/game_database`, `/latest.yml` → uniform `not_found` 404.
- **Net-new LIVE but INFO-only:** `GET /v1/updates/check?version=<semver>&platform=windows&channel=stable|beta|dev` → `{update_available:false, current_version_status:ok}`; no url/version/infra; platform allowlist=`windows`; unknown channel→`404 unknown_channel`; version semver-validated.
- **Enumeration UNREACHED:** server discloses no code format/length rule; no `RateLimit-*` headers; no throttle at manual vol. Won't brute-force.
- **BLOCKED on a VALID invite code** (4 high-value lanes): valid-state `/check` over-fetch (bound email/inviter/expiry); `/download` installer-URL infra disclosure; email-binding-bypass→invite-hijack; Jackson mass-assign at register. Operator must supply a valid beta code / self-mintable bound codes, or a PUBLIC Clutch installer to static-reverse `/v1/accounts/*`. See memory [[clutch-rebuild-invite-surface]].

## 2026-12-15 — Payment-flow lane STAGED (`execution/runsheet-payment-flow-2026-12-15.md`, nothing fired)
- Desk from crawl #2 HAR: `pay` selects its method via 3 independent client fields (`payment-platform` / `platform` / `platform_method`). Fees are per method (PayPal 2.1%, Adyen 0) and are stored on the order (`plat_id`, `plat_fees_price`). Methods are seeded per country (EG: 1/3/15).
- Tier-1 (no money, A only): P2 method-allowlist (1 req, decisive, also settles the sibling FAKE layer-2) → P1 fee/method mismatch (3 req) → P3 unsigned Adyen IPN `success:false` on an OWNED pending Adyen order (first time an owned pending Adyen order is obtainable) → P4 redirectResult cross-order binding.
- Tier-2 ⛔ money: ewallet double-spend race (B funded), currency switch mid-PayPal, promocode HPP (needs a code).
- Hygiene: raw HAR crawl-20261215T121827Z holds the operator's own `p_pan` unscrubbed. Add it to har_scrub.py.
- 2026-12-15 14:24–14:27Z FIRED (A only): P1 fee mismatch REFUTED (fee follows `platform`; PAYPAL+platform 12 → 302 /en/payment/, no order). P2 CLOSED, no impact (`platform_method` ignored). Net-new: CARD/12 with no card data leaves owned non-final Adyen orders (190343900, 190344013), so P3 (unsigned Adyen IPN, success:false) no longer needs the operator's card. Re-read the orders after 15+ min before firing.
- 2026-12-15 14:42Z P3 FIRED: unsigned Adyen IPN success:false on owned 190344013 → 200 [accepted], NO state change through T+5 (control 190343900 unchanged). Refuted-inconclusive: merchant account and reference format are guessed. Decisive only with a genuine signed sample (money-gated). Re-read X/C once at +30–60 min.
- 2026-12-15 14:56Z P4 FIRED (HiPay, since <=$21 carts route card to HiPay): the return `/en/payment/?orderid&amount&currency&hash` is NOT authoritative. Y settled server-to-server before its blocked return; the orderid swap and the legit replay both had no effect. REFUTED. P3 still no flip at T+16. Tier-1 payment lane exhausted with no finding.
- 2026-12-15 15:24Z P6 currency-switch: ABORTED (the operator won't sign in to PayPal). Z 190346765 unpaid; A restored to USD. Order snapshots its currency at creation. Charge-time currency untested. Money lanes parked.
- 2026-12-15 15:45Z invoice chain: pay-created UNPAID orders get invoices, which unblocked 6b. Marker billing name/address printed LITERALLY on the new order's TCPDF invoice. REFUTED. PagBrasil/PIX dead (CPF gov-ID required). A restored.
- 2026-12-15 15:55Z invoice-escaping bypass (entities + full-width): REFUTED, everything printed literally (V 190348247). A restored.

## 2026-12-16 — OVERNIGHT autonomous unauth hunt (operator asleep, "find 3 vulns") → 0 new vulns; unauth surface re-confirmed HARDENED
Full report: `reports/overnight-hunt-2026-12-16.md`. 9 lanes tested fresh, all REFUTED — do NOT re-walk without new evidence:
fb-analytics.com (dormant, empty root/404 all, not referenced by IG site, /eck/ evercookie backend dead); search.instant-gaming.com
(Typesense proxy: is_draft→found:0, filter_by/include_fields→400, collection allowlist tight — users/orders/admin→404, terse errors);
www /en/search/ `q` reflected+DOM+CSTI XSS (ALL 5 contexts correctly encoded — title entity-enc, script-string JS-escaped incl.
backslash, input attr-enc, no DOM HTML sink, {{7*7}} literal); www 404/homepage/secondary-param reflection (none unsafe);
www host-header→cache-poison (XFH/XFS/X-Host/X-Original-URL not reflected, canonical server-fixed); CT (only *.instant-gaming.com
wildcard, bounded); Wizaly tag (3 eval sinks @js/dlv/$string via wiz_product = DUPE of f13100531); Algolia key (migrated to
Typesense, no client key exposed); fresh bundle `?v=3c6cf48a` redeploy = routine rebuild 0 net-new. **Conclusion: unauth exhausted/hardened;
only flutter-vendor-secrets (Low/Info) ready to file; new findings need the AUTHED surface (operator must drive SSO login).**

## 2026-12-16 — open-redirect-to-YouTube re-check (operator "i did see youtube in my chrome") → BENIGN, not a redirect
Operator saw YouTube and suspected an open redirect. Traced it: the two YouTube touchpoints on www are (1) the **footer social icon** = direct `<a href="https://www.youtube.com/@InstantGamingOfficial">` (static), (2) the **product trailer** = a lazy-loaded YouTube **embed** (iframe) with a fixed server-side catalog video id (e.g. GTA VI `EuQKq9EIjYw`). Neither is a redirect; the trailer id is IG-catalog data (not user-injectable → no embed-injection). Operator confirmed "footer/trailer". Allowlist-bypass retest (my earlier refutations used example.com — maybe youtube is allowlisted-through): www `/en/?redirect=`+7 alt param names (redirect_url/return/returnUrl/url/next/continue/redirectTo)+`b:base64` with a YouTube target → all 200, NOT processed on direct nav; auth `/en/create-an-account/?redirect=<youtube>` → STRIPPED to `/en/?showLoginBox=true`. ⇒ **open-redirect lane re-confirmed REFUTED even with a youtube (plausibly-allowlisted) target.** Don't re-chase the youtube sighting. (The login-POST-flow `redirect=` and SSO/OAuth callback remain the only unexercised redirect contexts — operator-gated, authed.)

## 2026-12-16 — methodology pivot: reviews lane (was UNREACHED) + remaining-gap map
Loaded bb-methodology + bb-hunt-methodology; mode = bug-bounty (impact-only). Mapped the review surface:
- `product-review-write` (product.js) POSTs serialized form to the product URL; review text passes client `htmlToText`
  (client-side only). `reviewPage.js` = read-only listing (`review_load_more`) + already-refuted `delete_review_admin`.
- **Rendering check (logged-out, Cyberpunk 2077 /3578, 30 review bodies): plain escaped text + `<br>` nl2br only**
  (len==textLen, no `&lt;`, no raw child tags) — the SAME robust escape+nl2br sink as the rest of the site.
  ⇒ review stored-XSS **likely REFUTED** (confirming the server side needs a PURCHASED account to post raw HTML, for a
  probable clean negative — purchase-gated, low EV). Posting a review is itself purchase/ownership-gated.
- **Honest map of genuine remaining gaps** (customer-reachable, not dead ground): (1) reviews stored-XSS — needs a purchase,
  likely negative; (2) **change_rname TOCTOU race** — uniqueness enforced sequentially (refuted) but NEVER tested under a
  concurrent race; reachable with 2 controlled accounts, no purchase; ceiling Medium/financial (handle = profile slug + igr=
  referral code → collision). Everything else = refuted/blocked/operator-gated. Target is uniformly hardened via one sanitizer
  pattern + purchase/boundary gates.

## 2026-12-16 — change_rname TOCTOU race → REFUTED (operator-fired, "use B, restore")
Tested the one untested race lead. Racer1=B `ladnnin` (Chrome) + Racer2=throwaway `gamer-d0524d0` (built-in pane), 20 concurrent
`change_rname rname=igrcq7k2px9` each, wall-clock-synced burst (40 reqs). **Only the throwaway won** (B: 0 successes, all "not
available"); oracle: B=ladnnin unchanged, throwaway=igrcq7k2px9. **Handle uniqueness enforced atomically — no TOCTOU collision.**
Extends the 2026-12-10 sequential-uniqueness refutation to the concurrent case. Clean negative; both handles restored.
Evidence: `evidence/change-rname-race-2026-12-16/RESULTS.md`. Don't re-fire without new evidence.

## 2026-12-18 — authed gap hunt (desk workflow wf_3bb88d73-261) → 8 fireable leads STAGED, nothing fired
153-verb census vs all dispositions → staged + adversarially verified under `hunt-memory/staged/2026-12-17-*/`. Fire order: CG-03 (2FA tfa_code omission at login, needs TOTP on D) → CG-01 (toggle_feedback_ban BFLA, D→A) → FS-05/FS-01+04 (friend privacy) → CG-04 (getUserGames vs hide_games, B OK). IDOR-class CG-02/CG-05 held pending operator (IDOR dropped 2026-12-10). KILLED: news-comments-01..05 (sibling dead ground), FS-03, getLinks.
- 2026-12-17T22:35Z **CG-01 toggle_feedback_ban FIRED → REFUTED**: non-staff `gamer-d0524d0` on own profile → `{"success":false,"error":"You are not authorized to perform this action."}` (server role check). 1 request, no state change. Side-obs: A and D public profiles 404 even logged in (private/renamed) → re-derive victim URLs before FS-*/CG-02/CG-04. Evidence `evidence/census-gap-2026-12-18/CG-01/`.
