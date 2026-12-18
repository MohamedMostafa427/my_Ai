# MANIFEST — deep recon: change-watch + gap-fill (2026-12-14)

Operator ask (chat): "lets deep recon". Workflow `wf_f43ec0c3-ed5` (8 agents, all `claude-opus-4-8`,
0 errors, ~1.48M subagent tokens, 88 min). Per-agent full returns: `_journal/<label>.json`.

## Bottom line (adversarially verified)
**ZERO net-new, security-relevant attack surface vs the 2026-12-12 baseline.** This pass is a clean,
well-evidenced **re-confirmation that 12-12 was complete** — plus a sharpened ranked lead-set re-derived
from the 12-12 corpus and several coverage gaps closed as facts. Nothing here changes the posture or
warrants a new live lane. The independent `verify` agent re-derived every collector "net-new" claim from
raw bytes and graded them CONFIRMED-negative / OVERSTATED / REFUTED / DUPLICATE-OF-PRIOR (full table
`_journal/verify.json`); only **two** near-nil residuals survived (iOS catalogue — FairPlay-blocked;
getFriends attribute sink — exploitability near-nil).

## Floor / evidence integrity
- **ZERO IG-host traffic this pass** (Burp was down → no live target traffic by design). Every fetch went
  to third parties only: CT (crt.sh/certspotter), aggregators (hackertarget/rapiddns/urlscan), public
  resolvers (1.1.1.1/8.8.8.8), Internet Archive (CDX/replay), GitHub (`gh`), Apple iTunes, viewdns/RDAP.
  Audited: `passive/subs/sources-log.tsv` + orchestrator grep — IG zones appear only as **query args** to
  third parties, never as a fetch target. **clutch never contacted.** Generic UAs; no operator PII in queries.
- Deviations (honest): `dnsx` hung pathologically → fell back to `dig` over the **same** two public resolvers
  (same passive action, the 12-12 method). OTX/alienvault now **403 auth-required** → **skipped, not routed
  around** (auto-mode-correct). crt.sh `ig.team`/`gaming-cdn.com` 502 (transient); IA `from=20261212` recency
  slice 504'd (set-diff used instead of true recency delta). None is a scope/floor breach.
- No attack payloads, no staged lead fired, no scanners against any IG host. Recon exception only.

## Layout / what ran
| Agent | Result | Raw |
|---|---|---|
| `subs-dns-delta` (A1) | **0 net-new names** (93 merged ⊂ known union-113), **0 dangling** (7 vendor-front CNAMEs unchanged, all resolve), 5 same-vendor-class origin rotations, 3 `*.staging.*` wildcards re-confirmed | `passive/subs/` (40 raw src responses) |
| `archive-cdx-gapfill` (A2) | **0 net-new in-scope hosts** across 971,340 archived URLs; honest functional delta = a few params on known routes (`offer_to`, `preselectOrderId`, order-hash) — all OVERSTATED (dropped IDOR class / payment-floor); legacy `?action=redirect_product&prod_id=186` = REFUTED (numeric id, internal redirect) | `passive/archive/` (leads/, diff/) |
| `ios-whois-github` (A3) | **iOS catalogue mapped** (dev 1199040134 → exactly 2 apps: `com.instantgaming.igapp` v11.0.9 in-scope + IGNews white-label out-of-scope) — net-new asset but **binary FairPlay-blocked**; whois-history domains out-of-scope/parked (DUPLICATE); **GitHub clean negative** (0 IG repos/secrets/endpoints) | `passive/ios-whois-github/` |
| `legacy-js-census` (A4) | **0 net-new vs 12-12** — independent re-derivation CONFIRMS the 12-12 round-2 dormant-verb census was **complete** (every dormant verb already in `verbs-dormant.tsv`); Flutter secrets DUPLICATE (already filed) | `archive-js/extract/` |
| `www-redrive` (A5) | central "two-level `process`+`action2` dispatcher = THE missed shape" claim **REFUTED** (12-12 `verbs.tsv` already carried the full `action2` class); all 9 ranked leads **DUPLICATE-OF-PRIOR** (getUserGames, supportThread, toggle_feedback_ban, recap, obh8, discord redirect_to, backoffice upload, twitch cb); getFriends attribute sink OVERSTATED | `redrive/www/flagged.json` |
| `other-redrive` (A6) | headline ("12-10 news clean-negative rested on an incomplete 10-chunk bundle") **DUPLICATE** (12-12 stated it verbatim); all SSO/redirect/CSPT/DiscordChannel/nickname-innerHTML = DUPLICATE-OF-PRIOR (nickname server-tag-stripped per f23) | `redrive/other/sinks-*.json` |
| `verify` (A7) | adversarial adjudication of all above — see `_journal/verify.json` | `verify/` |
| `critic` (A8) | completeness + unharvested map + live drift-check runsheet | `critic/MANIFEST.md`, `live-staged/` |

## Coverage facts established this pass (feed COVERAGE-MODEL)
- Subdomain/DNS posture **unchanged** vs 12-12 (0 net-new, 0 dangling) — a fresh independent pass.
- Dormant-archive-verb census **complete** (independently re-derived = 12-12 set).
- www + news **desk-static** surface now has **≥2 independent fresh-context passes** (12-12 + 12-14) in
  agreement → eligible to mark `assessed (≥2, no-signal)` — **conditional** on the 12-12 `?v=9ce43c62`
  corpus still being live (the JS drift check validates this precondition).
- iOS app catalogue enumerated (2 apps); binary analysis blocked (needs Apple ID + device).

## The one unblocked live step (Burp down this pass)
**www JS-bundle drift check** → `live-staged/runsheet-js-drift-check-2026-12-14.md`. GET-only, no cookies,
generic UA, ≥2 s spacing, via Burp, STOP on CF challenge, never `/en/user/*`, never clutch. Fetch entry +
per-page-type HTML, read live `?v=` vs `9ce43c62`, re-fetch only changed/new bundles, re-run A5/A6 extractors
on any drift. It is the **precondition** that tells us whether the entire desk lead-set rests on a current corpus.

## Ranked next (critic; most are operator-gated — see `_journal/critic.json`)
1. Burp up → fire the JS drift check (only unblocked live step; validates the lead-set).
2. Chrome→Burp (FoxyProxy target-only) + login A/B → AUTH-CRAWL + top www leads (getFriends, supportThread
   markdown, getUserGames hide_games, toggle_feedback_ban, recap).
3. News authed comment-post as A, observe render in B (no-CSP nickname innerHTML) — fold into #2.
4. Google/FB test identities → SSO mint M1/M2/M3 (highest severity ceiling; most setup).
5. Send clutch IG-support ticket · 6. Ask IG re instant-gaming.gg ownership · 7. iOS binary (low yield) ·
8. CDX recency retry + OTX/whoxy key (completeness-only).
