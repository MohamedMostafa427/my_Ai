# A4 — Dormant verb/endpoint census of the ARCHIVE JS corpus (2026-12-14)

RECON-ONLY desk pass. Zero requests to any IG/vendor host. Operated on on-disk 12-12
archive copies (`recon/deep-recon-2026-12-12/round2/archive-js/`). No re-pull needed
(corpus complete on disk). Independently re-derives the 12-12 round-2 dormant claim
("21 dormant verbs") and treats it as possibly incomplete.

## Corpus scanned
- 77 `.js` files, 68 unique content hashes. 66 beautified cleanly via js-beautify,
  1 raw-fallback (2024 igv2 contest stub, 7660 B), 1 skipped for verb-scan
  (`servers-flutter/main.dart.js`, 8.7 MB Dart — scanned for URLs/secrets only).
- Families: min-ig-igv1-js (2018-2022, 31), min-ig-js (2015-2018, 22),
  min-ig-igv2-absent (9), news-nuxt-builds entries (12), servers-flutter (2).
- `min-odd/` and `tk-debug/` carry SELECTION metadata only — every capture was a
  Wayback placeholder (3I42H3S6) or NO-200 (see source FAILURES.tsv): nothing to scan.

## Method
- 8 verb-extraction patterns (object-key `process:`/`action:`/`action2:`, `.x=`
  assignment, bare/ternary `process =`, `?x=`/`&x=` querystring, hidden-input
  name/value, `.x===` compare) + `case` literal + `action_*` sub-action safety nets.
- Known universe diffed against = prior-verbs.txt (111 all-time) UNION current live
  www verbs (87, from 12-12 `analysis/www/verbs.tsv`).
- Live-reference check = precise quoted-literal grep in 12-12 `live/www/js/` (45 bundles).

## Result — dormant inventory (JS corpus)
- 64 distinct verbs extracted (459 hits). 22 are DORMANT (absent from current live www),
  after dropping 6 vendor/CSS false-positives.
  - **17 net-new** (absent from BOTH prior-verbs-111 and live-87); all `live_referenced=no`.
  - **5 known-but-dormant** (in prior-verbs-111, dropped from live): verify_youtube_partner,
    verify_twitch_partner (SSRF-shape, action2 under process=contact), close, contact, update_did.
  - 6 excluded: addObject/updateObject/partialUpdateObject (Algolia vendor internals,
    already in prior-verbs via sibling wordlist); add-friend/friend-added/wishlist-added
    (CSS-class ternary artifacts — real verbs add_friend/removeFromWishlist captured alongside).
- **Verdict vs 12-12 round-2 claim: CONFIRMED COMPLETE.** The 17 net-new JS dispatch verbs
  exactly match the round-2 verbs-dormant.tsv JS set. Round-2's "20 dispatch values net-new"
  = these 17 + 3 census-URL `action2` values (newsletter_unsubscribe,
  weekly_promotions_unsubscribe, abandoned_cart_unsubscribe) that live in the URL/CDX census,
  NOT in the JS corpus (outside A4 scope). No additional JS dispatch verb was found despite
  exhaustive re-extraction.

## Endpoints / sinks / secrets
- 161 distinct URL/path literals. All IG-app paths resolve to known static theme assets,
  i18n route slugs, or vendor API paths (Algolia `/1/indexes/.../keys` `/facets/`, Twitch
  `/follows/channels/`). `consent-api.staging.instant-gaming.com` is already a known subdomain.
  No net-new IG endpoint beyond the 12-12 census `endpoints-archive-netnew.tsv` (which already
  holds the JS-derived dormant routes: /tools/twitter_oauth_callback.php, /user/me achievements,
  giveaway routes, reviews_ajax fragment, buypack/offer_to/promocode/live_partners params).
- Client-exec sinks: 1753 hits — jquery-append(678)/jquery-html(452)/location-assign(426)/
  innerHTML(133) are library/DOM-build volume; exec-grade = Function((51, one-per-bundle jQuery
  template compiler), eval(6, payment-bundle legacy `win.JSON?parse:eval("("+r+")")` JSON fallback),
  new Function(1), insertAdjacentHTML(4, payment vendor), v-html(2, igv2 landing_pages Vue
  `v-html="message"`). All present identically in live bundles — library-level, not dormant-specific.
- servers-flutter secrets CONFIRMED PRESENT (field-name/pattern existence only, no bytes derived):
  core-config.json `chatwootSecretKey` (1), main.dart.js 1 RSA PRIVATE KEY block (FastSpring SBL),
  1 AIza Google web key, chatwootSecretKey/sblPrivateKey field refs. Already filed:
  `findings/flutter-vendor-secrets-2026-12-13/`. Report-only, vendor-owned (xRealm/PocketHost),
  never to be used. Raw copies still hold unredacted bytes (flagged for operator, not modified).

## Files (all under this dir)
- `extract/verbs-dormant-2026-12-14.tsv`   — final classified dormant inventory (28 rows)
- `extract/verbs-distinct-2026-12-14.tsv`  — 64 distinct verbs w/ keys/patterns/evidence
- `extract/verbs-raw-2026-12-14.tsv`       — 459 raw verb hits (file:line:pattern:snippet)
- `extract/subactions-raw.tsv`             — 14 `action_*` giveaway credit payloads
- `extract/case-literals-raw.tsv`          — 108 switch-case literals (all generic/library)
- `extract/endpoints-raw.tsv`              — 161 URL/path literals
- `extract/sinks-raw.tsv`                  — 1753 client-exec sink hits
- `extract/secrets-raw.tsv`                — secret-shaped literal hits (redacted)
- `extract/{known-prior-verbs,known-www-live-verbs,known-union,netnew-vs-known,dormant-vs-live}.txt`
- `beautified/` — 66 beautified unique bundles
- `extract/beautify-manifest.tsv`, `extract/js-hashes.tsv`
