# A8 — COMPLETENESS CRITIC + LIVE-STEP SKELETON (2026-12-14)

Desk-only synthesis of the 6 zero-traffic streams (subs-dns-delta, archive-cdx-gapfill,
ios-whois-github, legacy-js-census, www-redrive, other-redrive) + `notes.md` + per-stream MANIFESTs.
ZERO IG-host traffic this pass. Burp down. clutch never touched.

## Verified on disk (stream integrity spot-check — streams did persist)
- `passive/subs/net-new.txt` + `net-new-vs-union.txt` = EMPTY (net-new=0 corroborated); `collect.done` present.
- `passive/archive/leads/` = 7 lead files on disk; `redrive/www/flagged.json` (11KB) + `redrive/other/sinks-SUMMARY.json` present.
- `archive-js/extract/` dormant/known-union/netnew-vs-known all present. All 6 MANIFESTs present.
- `execution/profiles/live.json` = `confirmed:true`; `scope.md` ACTIVE banner (self-corrected 2026-12-13).

## HEADLINE (honest framing)
**No net-new attack surface vs the 12-12 baseline.** A1 = 0 net-new names / 0 dangling. A2 = 0 net-new in-scope
hosts, 0 new app bundles (the ~798k "net-new URLs" is catalog/i18n/CF-noise inflation). A4 = 0 net-new vs 12-12
(independent re-derivation that CONFIRMS 12-12 round-2 completeness). A3 = iOS catalogue identifiers (binary blocked)
+ 4 out-of-scope dormant brand domains. The genuine value of the pass = (a) confirmed completeness + clean inventory,
(b) a sharpened, ranked lead-set re-derived from the 12-12 corpus, (c) this explicit live-step skeleton.
**Everything of value is operator-gated LIVE verification of the 12-12 corpus — not new ground.**

## CRITIC FLAGS (push-back / nuance the streams' own framing missed)
1. **All desk leads rest on the 12-12 `?v=9ce43c62` corpus being still-live.** The 9 www shapes, the 3 news
   sinks and the dormant-verb census are re-framings of the 12-12 bundles, not new surface. -> the JS drift
   check is the precondition that validates the whole lead-set, hence rank-1 (not routine).
2. **Archive endpoints are HISTORICAL, not live.** A2 "re-confirms" ig.team devops endpoints FROM ARCHIVE —
   but notes.md 2026-12-10: `rancher2`/`metabase.ig.team` went NXDOMAIN, `ig.team`/`gitlab.ig.team` conn-refused/
   firewalled from operator egress, AND ig.team submissions are HELD pending a program ticket. Do not read
   "archive-confirmed live-looking" as "reachable now."
3. **A2 recency slice FAILED** (`from=20261212` 504'd) -> the "since-12-12" delta is a set-diff, cannot label
   brand-new vs re-crawled. The ONLY reliable recency signal is the live drift check (reinforces #1).
4. **A6 re-opens a prior clean-negative — correctly.** The 2026-12-10 "news client-XSS = clean negative" rested
   on an INCOMPLETE 10-chunk bundle; 13 chunks (`DeRZWLsq.js`) first harvested 12-12 were never audited against
   it -> the no-CSP news comment-nickname `innerHTML` sink is a legitimately under-dispositioned lead. Elevate it.
5. **"needs-live-probe" != finding.** Every net-new item across A2/A4/A5/A6 is a hypothesis. None is confirmed.

## UNHARVESTED SURFACE MAP (area | status | how-to-reach) — see StructuredOutput for the canonical list
status = blocked-on-operator | blocked-on-tool | not-attempted | partially-done
- www JS-bundle drift (the live step) | not-attempted (by design; Burp down) | runsheet-js-drift-check-2026-12-14.md once Burp up
- Authed per-role AUTH-CRAWL + fire 9 www leads + 3 news sinks | blocked-on-operator | Chrome->Burp (FoxyProxy target-only) + login A/B; execution/runsheet-authed-pack-2026-12-13.md
- SSO mint M1/M2/M3 (2FA-body leak, OAuth audience-confusion) | blocked-on-operator | operator Google/FB test identities linked to A/B + 2FA on B
- news authed comment post (nickname/text_preview innerHTML, no CSP) | blocked-on-operator | login A, post benign marker, observe render as B
- clutch authed JVM surface | blocked-on-operator | IG reply to execution/ig-support-request-clutch-2026-12-12.md (allowlist + test invite code)
- instant-gaming.gg | blocked-on-operator | IG scope/ownership confirmation ticket
- iOS binary com.instantgaming.igapp | blocked-on-tool (ipatool absent, FairPlay) + blocked-on-operator (Apple ID + device)
- staging estate behind 401 IG-ACP (wildcard CT hostnames ambiguous) | blocked-on-operator/blocked-by-control | live HTTP probe to disambiguate + ACP creds for content
- ig.team devops estate (archive-attested) | blocked-on-operator/blocked-by-control | allowlisted-IP live probe + program ticket ID before submission
- CDX recency slice + 340 unmined www pages | partially-done/blocked-on-tool | retry IA recency later (transient 504); functional delta already done via collapsed streams
- otx/alienvault passive-DNS + whois-history (pre-GDPR email) | blocked-on-tool | identity-scrubbed OTX / whoxy / SecurityTrails API key
- main.dart.js (servers-flutter) deep verb analysis | not-attempted | desk; low value (vendor xRealm/pockethost backend out of live scope; secrets already filed)
- dormant archive verbs live-acceptance (getLinks, verify_*_follow, check_rname) | blocked-on-operator | one operator-fired live probe each (post drift-check)

See `../live-staged/runsheet-js-drift-check-2026-12-14.md` for the live step.
