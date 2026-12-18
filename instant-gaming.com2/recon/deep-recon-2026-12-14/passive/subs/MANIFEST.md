# TASK A1 — Subdomain + DNS change-watch delta — 2026-12-14

**Pass:** deep-recon-2026-12-14 (passive-only; Burp down; ZERO IG-host traffic).
**Resolvers:** public 1.1.1.1 / 8.8.8.8 only. **Third parties contacted:** crt.sh, certspotter, hackertarget, rapiddns, urlscan, (otx attempted). No request ever sent to any instant-gaming/igstaff/ig.team/vendor host. clutch.* never contacted.
**Baseline diffed against:** `recon/deep-recon-2026-12-12/` — all-names.txt (96) + round2/dns/* (union 113).

## Headline
- **Net-new hosts: 0** (vs baseline-96 and vs known-union-113). Today's passive merge = 93 names, all already known.
- **Dangling / sitting-duck (CNAME→NXDOMAIN or lame NS): 0** — matches baseline "0 dangling".
- **Takeover-suffix vendor fronts: 7** (unchanged set, all still CNAME→RESOLVES, none NXDOMAIN).
- **Wildcard DNS confirmed:** `*.staging.instant-gaming.com`, `*.staging.igstaff.com`, `*.staging.gaming-cdn.com` (fresh zzctl-* controls resolve). NOT on staging.ig.team / staging.fb-analytics.com.
- **Origin A-record changes: 5** — all same-vendor-class IP rotation (Google ghs / Mailgun / Wizaly); no host moved to a raw origin.
- **Verdict:** DNS/subdomain posture unchanged vs 12-12. Nothing testable net-new.

## Sources (raw in `raw/`, parsed in `per-source-names/`)
| source | names | note |
|---|---|---|
| subfinder (-all, 5 zones) | 88 | combined -dL |
| crt.sh | 36 | ig.team + gaming-cdn.com needed retry (502→200) |
| certspotter | 35 | fb-analytics.com p2 = 429 rate-limited (p1 captured) |
| hackertarget | 31 | |
| rapiddns | 28 | |
| urlscan | 5 | igstaff.com / ig.team returned 0 results (empty, not error) |
| otx/alienvault | 0 | **BLOCKED** HTTP 403 "Authentication required" (now needs API key) — not routed around |

## Artifacts
- `all-names-2026-12-14.txt` — merged deduped (93) · `name-sources.json` — provenance
- `net-new.txt` (0) · `net-new-vs-union.txt` (0)
- `resolve-names.txt` (123 = union-113 + 10 fresh wildcard controls)
- `resolved-1.1.1.1.ndjson` / `resolved-8.8.8.8.ndjson` / `resolved.ndjson` (merged, resolver-tagged) — A/AAAA/CNAME/NS/MX via dig
- `dns-classified-2026-12-14.tsv` — per-host per-resolver class + CNAME chain
- `flagged-2026-12-14.tsv` — 7 vendor-front CNAMEs (live) + 0 true-dangling
- `dns-summary-2026-12-14.json` · `origin-changes-2026-12-14.json` · `delta-result.json`
- `sources-log.tsv` · `sources-status.json`

## Method note
Task named `dnsx` for resolution; dnsx hung pathologically (>10 min, 0 output, retry-timeouts on NS/MX for the ~36 NXDOMAIN names, likely resolver-throttled) and was killed. Resolution completed with `dig` over the identical two public resolvers (A/AAAA/CNAME/NS/MX, +comments rcode capture) — same passive DNS action, the method the 12-12 baseline itself used. Not an auto-mode block; not a scope deviation.

## Still-unharvested / gaps
- otx passive_dns (403, needs key) and certspotter fb-analytics.com page 2 (429) — minor; crt.sh + subfinder already cover fb-analytics CT.
- Wildcard staging zones mean any `*.staging.{ig,igstaff,gaming-cdn}` name from CT could be a wildcard artifact, not a distinct service — cannot be disambiguated without a live HTTP probe (operator live step).
- instant-gaming.gg = OUT OF SCOPE this pass (separate ccTLD, own ownership ticket) — not resolved/touched.
