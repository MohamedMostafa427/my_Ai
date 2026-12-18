# Passive subdomain enumeration — manifest (2026-12-10)

Estate roots: instant-gaming.com, igstaff.com, ig.team, fb-analytics.com, gaming-cdn.com
Mode: PASSIVE third-party sources + DNS resolution only. ZERO target HTTP/TCP traffic.

## Sources
- subfinder -silent -all (per root): subfinder-<root>.txt (+ .err)  [PRIMARY — 87 uniq]
- crt.sh wild + db-name JSON: crtsh-*.json, crtsh-dbname-*.json  (fb wild 502'd then recovered)
- certspotter JSON: certspotter-*.json
- hackertarget CSV: hackertarget-*.txt
- rapiddns HTML: rapiddns-*.html
- prior CT on disk (2026-12-09): folded in
- local APK strings on disk (mobile-2026-12-10): folded in  [sole source of auth.staging.*]
- DEAD: otx (HTTP 401 "Authentication required"); anubis/jldc.me (Cloudflare challenge page)

## Resolution
- dnsx HUNG on its bundled resolvers (0 output, killed). Fell back to `dig` (@1.1.1.1,
  cross-checked @8.8.8.8/@9.9.9.9 for all NXDOMAIN). Resolver traffic only; NOT the target.

## Counts
- all-names.txt: 89 unique in-estate FQDNs
- net-new vs known list: 64
- net-new that resolve (A/CNAME): 19
- NXDOMAIN (3-resolver confirmed): 34
- NOERROR/NODATA (no A/CNAME; many indistinguishable from nonexistent): rest

## DNS integrity notes
- `*.staging.instant-gaming.com` = WILDCARD -> 104.18.4.124/5.124 (Cloudflare). auth.staging / wildcard.staging covered by it.
- `*.staging.gaming-cdn.com` = WILDCARD -> 104.18.15.72/14.72. `*.staging.igstaff.com` = WILDCARD.
- `instant-gaming.com` apex returns NOERROR/NODATA for ANY label -> NODATA names are NOT proof of a live host.
- Other apexes (igstaff/ig.team/fb-analytics/gaming-cdn) return clean NXDOMAIN for random labels.

## Key files
all-names.txt · known-hosts.txt · net-new.txt · net-new-sources.txt · net-new-classified.tsv
resolved.txt · resolved.ndjson · nxdomain-cross-resolver.txt · noerror-no-web-records.txt
STAGED-PROBES.md · per-source-names/
