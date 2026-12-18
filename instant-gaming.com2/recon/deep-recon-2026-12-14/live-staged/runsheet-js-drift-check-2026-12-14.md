# RUNSHEET (SKELETON) — www JS-bundle drift check (change-watch)

**Staged:** 2026-12-14 · **Fires:** operator, once Burp is up · **Status:** NOT FIRED (skeleton)
**Class:** change-watch / recon (COVERAGE-MODEL change-watch) — not an attack.
**Why this is the one live step the 2026-12-14 zero-traffic pass could not do, and why it is rank-1:**
Every desk lead produced this pass (the 9 ranked www shapes in `redrive/www/flagged.json`, the 3 news
innerHTML sinks in `redrive/other/`, the dormant-verb census in `archive-js/`) is derived from the
**12-12 `?v=9ce43c62` corpus**. If a new cachebuster shipped, those bundles must be re-mined before any
lead is fired — so this GET-only, zero-auth check is the precondition that validates (or invalidates) the
entire desk lead-set. It is also the only reliable "since-12-12" recency signal available: the archive
CDX recency slice (`from=20261212`) 504'd every attempt (see `passive/archive/MANIFEST.txt`), so the only
way to know whether the live app changed is to look.

---

## FLOOR (do not deviate)
- **GET only. No cookies. No auth.** (Zero state; pure asset re-fetch — rides the recon exception + §9.1.)
- **Generic User-Agent** (e.g. a plain desktop Chrome UA). **Never** the operator identity/email.
- **>= 2s spacing** between requests. Manual / low-volume. No scanners, no fuzzers, no parallel fan-out.
- **Via Burp** (proxy on, full req/resp to disk). This is the only reason the step waits on Burp.
- **STOP on any Cloudflare challenge** (interstitial / `cf_chl` / managed-challenge body). Do not solve it,
  do not retry, do not bot-evade. Record the challenged URL and move on. The **`/en/user/` path is known to
  challenge** — do NOT request it.
- **Never touch `clutch.instant-gaming.com`** (our egress is CF-blocked there; host-scoped + source-keyed).
- In-scope host for this runsheet = **`www.instant-gaming.com` only**. No other host.

## BASELINE (diff against these — all on disk, no re-fetch needed)
- Inventory (45 rows): `recon/deep-recon-2026-12-12/live/www/js/INVENTORY.tsv`  (cachebuster `?v=9ce43c62`)
- Byte copies (45 `.js` + `.hdr`): `recon/deep-recon-2026-12-12/live/www/js/`
- The 30 cachebusted app bundles = `/min/ig-igv2-js-en*.js?v=9ce43c62` (+ `ig-igv2-js-en.js` main).
- Prior HTML snapshots that carry the `?v=9ce43c62` `<script>` refs (to diff the ref-set + cachebuster):
  `recon/deep-recon-2026-12-12/live/www/pages/en_support.html`,
  `.../live/www/pages/en_lost-password.html`,
  `.../round2/live/www/pages/en_product_*_PREORDER.html` (+ `_GIFTCARD.html`),
  `.../round2/live/www/pages/en_blog_*.html`.
- Output dir for this run: `recon/deep-recon-2026-12-14/verify/js-drift/` (create; persist raw as you go).

---

## STEP SEQUENCE (minimal; operator fires each, >=2s apart, raw -> verify/js-drift/)

### S1 — fetch current entry + page-type HTMLs (surface the live `<script>` refs + cachebuster)
Pick one representative URL per page-type so page-specific bundles surface (home alone references only a few).
1. `GET https://www.instant-gaming.com/en/`                      -> `home.html` (+ `.hdr`)
2. `GET https://www.instant-gaming.com/en/<a product page>/`     -> `product.html`  (product/cartPage/payment refs)
3. `GET https://www.instant-gaming.com/en/support/`              -> `support.html`  (supportThread ref)
4. `GET https://www.instant-gaming.com/en/giveaway/` (or the seasonal recap page) -> `giveaway.html` (giveaway/recap refs)
5. `GET https://www.instant-gaming.com/en/lost-password/`        -> `lostpassword.html`
   - (AVOID `/en/user/*`, `/en/account*`, `/en/settings*`, checkout — challenge-prone / auth-only. Authed-only
     bundles stay deferred to the authed AUTH-CRAWL runsheet, not this unauth drift check.)
   - **STOP immediately** if any of S1 returns a Cloudflare challenge; note it, do not proceed on that URL.

### S2 — parse the live cachebuster + the `<script src=/min/...>` ref-set (desk, no traffic)
- Extract every `src="/min/ig-igv2-js-*?v=<HASH>"` and every `/themes/igv2/...`, `/obh8/...`, `/tools/...`,
  `/api/banner/partner/loader.js` ref from the S1 HTML.
- Record the live `?v=<HASH>`. **Compare to `9ce43c62`.**
  - If **unchanged (`9ce43c62`)** and the ref-set matches INVENTORY.tsv logical names -> **no app-bundle drift**;
    skip S3, jump to S4. (Assets may still micro-change without a cachebuster bump — spot-check `main` in S3.)
  - If **changed** -> the whole `/min/` set is presumed re-minified; proceed to S3 for the full set.
- Build two lists vs INVENTORY.tsv: **CHANGED** (logical name present, `?v=` differs) and **NEW** (logical
  name / path not in the 45-row inventory).

### S3 — re-fetch ONLY the changed / new bundles (never the full 45 blindly)
- For each CHANGED or NEW ref from S2, one `GET` (>=2s apart) with the **live `?v=`**, raw -> `verify/js-drift/js/`.
- Minimum spot-check even on a cachebuster-unchanged result: re-fetch `main` (`/min/ig-igv2-js-en.js?v=<live>`)
  and `supportThread` + `userFriends` + `recap` (the 12-12 new/changed, lead-bearing bundles) and hash them.
- Do **not** request the `_absent/` names (blog/contest/dailyDeals/faq/landing_pages/privacy/prod/promo_page/
  terms/tutorials/userLibrary) unless a live `<script>` ref for one appears in S1 — they 404'd on 12-12.

### S4 — diff + classify (desk)
- `sha256` each re-fetched bundle; diff vs the 12-12 byte copy in `live/www/js/` (and vs its INVENTORY sha).
- Classify each: `identical` / `changed-bytes` / `new-bundle` / `removed` (ref gone).
- For every `changed-bytes` or `new-bundle`: beautify and re-run the A5/A6 extractors
  (`redrive` verb/endpoint/sink/redirect/postMessage grammar) to catch net-new dispatch verbs, endpoints,
  or client-exec sinks the 12-12 re-derivation could not see. Re-route any net-new observable through TRIGGERS
  + the arsenal before hypothesizing.

### S5 — write-back
- Short manifest -> `verify/js-drift/MANIFEST.md` (what changed, net-new observables, what re-mining is owed).
- One line -> engagement memory (MEMORY.md / notes.md): new cachebuster value + whether the 9 www leads +
  news sinks + dormant-verb census still rest on a current corpus (if drifted, flag the leads as "re-mine before fire").
- If the corpus is unchanged: record "12-12 `?v=9ce43c62` corpus still live — desk leads current" (lets the next
  session fire the authed leads without re-mining).

## DECISION TABLE
| S2/S4 outcome | meaning | action |
|---|---|---|
| `?v=9ce43c62`, refs match, spot-check hashes equal | no drift | desk leads current; proceed to authed AUTH-CRAWL / lead-fire |
| `?v=` bumped, bundles changed-bytes | routine redeploy | re-mine changed bundles (S4) before firing their leads |
| NEW logical bundle appears | net-new surface | mine it fresh, route via TRIGGERS/arsenal, stage new hypotheses |
| ref removed / bundle 404 | feature retired | mark affected lead(s) `unreached`/dead in write-back |
| Cloudflare challenge on any GET | edge posture change | STOP that URL, record, do not evade; note for operator |

## EXPLICITLY OUT OF THIS RUNSHEET
- Authed-only bundles (account/payment/partnership/wishlist settings verbs) -> authed AUTH-CRAWL runsheet.
- news / auth / tk / cdn / igstaff hosts -> their own drift checks (this one is `www` only).
- Firing any lead -> separate operator-gated runsheets. This runsheet only answers "did the corpus move?".
