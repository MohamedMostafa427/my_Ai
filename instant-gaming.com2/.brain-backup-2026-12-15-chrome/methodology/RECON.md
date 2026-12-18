# RECON — Active-Recon Pipeline (max-usage operator playbook)

`methodology/RECON.md` · **recon spine** · operator-authored — synthesized from a field braindump + current upstream tool docs, then adversarially flag-verified (2026-12-08). Not a HackTricks card; the per-topic recon **cards** below are its deep references.

> The phase-ordered active-recon pipeline, every tool documented at its **ultimate usage** (the single maximal invocation + a flag glossary of exactly what each switch buys). Seeds → org/ASN/CIDR → subdomains → resolved+live hosts → ports/services → search-engine & visual triage → URL/JS harvest → content/param fuzzing → secrets/templates/monitoring. Each phase hands a clean artifact to the next; every rate/concurrency flag is a politeness cap, never a flood.

---

## 0 · What this is (and the doctrine)

This is the **Orient → Fingerprint** front half of the Loop (`SYSTEM-PROMPT.md §3`), expanded into a runnable pipeline. Recon is the one place the Floor lets automation off the leash — *bounded, deliberately launched, output = leads not findings* (§1 rule 6). So the goal is **maximum attack surface, minimum noise**: enumerate the whole owned estate, resolve it to a clean live inventory, and classify it into per-class candidate lists a hunter can drive — without ever tipping into a scan that breaches scope or availability.

**Ultimate-usage doctrine.** Every tool entry gives the *one command that extracts the most in a single run* — all sources, all output fields, richest filtering, with a rate-limit companion — plus a flag glossary so you know what each switch is for. Where a tool has distinct max-modes (ffuf dir vs vhost vs `-request`; nuclei by-severity vs by-tags; amass `intel` vs `enum`), each mode is spelled out. Flags were verified against current upstream (releases drift — anything unconfirmed is marked `(verify)`; re-check with the tool's own `-h` on your installed build before scripting).

**Artifact flow** (each file is the next phase's input; dedup at every seam with `anew`):

```
seeds (scope.md apexes/orgs/CIDRs)
  └─P1─ orgs, ASNs, CIDRs, apex+sibling domains, cert pivots   → asns.txt cidrs.txt roots.txt
  └─P2─ passive subdomains (OSINT)                              → subs_passive.txt
  └─P3─ active subs (AXFR · permutation · brute)                → subs_all.txt
  └─P4─ resolve + wildcard-strip + live probe + fingerprint     → resolved.txt live/httpx.jsonl unique-hosts.txt
  └─P5─ ports/services on non-CDN origins                       → open-ports.txt (nmap/-oA)
  └─P6─ internet-scan engines · tech · favicon · screenshots    → shodan/fofa hits, tech map, gowitness gallery
  └─P7─ URL + JS harvest · crawl · gf-classify                  → urls.txt js-endpoints.txt {xss,ssrf,sqli,idor,redirect,lfi,rce}-candidates.txt
  └─P8─ content/dir/vhost discovery + hidden params             → dirs.json params.txt api-routes.txt
  └─P9─ secrets/leaks · nuclei · OOB · dorks · change-watch      → secrets.json nuclei.jsonl buckets.txt monitor cron
            → hand off to METHODOLOGY.md / TRIGGERS.md for hypothesis generation + the 8-gate
```

| Phase | Output of the phase | Headline tools |
|---|---|---|
| **P1** Org / ASN / cert / WHOIS | owned estate: ASNs, CIDRs, apex+sibling domains | `whois · dig · rdap · bgp.he.net · asnmap · amass intel · crt.sh · tlsx · whoxy · mapcidr` |
| **P2** Passive subdomains | union of OSINT subdomains | `subfinder -all · amass -passive · assetfinder · chaos · github-subdomains · theHarvester · bbot` |
| **P3** Active subdomains | AXFR + permutation + brute-forced subs | `dig AXFR · puredns · shuffledns · massdns · dnsgen · gotator · alterx · dnsx` |
| **P4** Resolve + live probe | wildcard-free resolved + fingerprinted live hosts | `puredns · dnsx · httpx · anew · httprobe · hakip2host · cdncheck` |
| **P5** Ports / services | open ports + service/vuln-script map on origins | `naabu · nmap · masscan · rustscan · tlsx · cdncheck · mapcidr` |
| **P6** Search engines / fingerprint / visual | internet-scan hits, tech map, favicon pivots, screenshots | `shodan · censys · uncover · fofa · netcraft · webanalyze · favup · gowitness · aquatone` |
| **P7** URL / JS harvest | historical+live URLs, JS endpoints, per-class candidate lists | `gau · waybackurls · waymore · katana · gospider · hakrawler · linkfinder · jsluice · gf · unfurl · qsreplace` |
| **P8** Content / param fuzz | dirs, vhosts, API routes, hidden params | `ffuf · feroxbuster · dirsearch · gobuster · kiterunner · arjun · x8 · paramspider · sj` |
| **P9** Secrets / templates / monitor | verified secrets, nuclei hits, buckets, change-watch | `trufflehog · gitleaks · jsluice · nuclei · interactsh · notify · cloud_enum · S3Scanner · dorks` |

---

## 1 · The recon Floor (read before firing any phase)

Recon is the Floor's *bounded automation exception* — it is still bound by the Floor (`SYSTEM-PROMPT.md §1`). The rules that bite hardest in recon:

- **Scope is law — clip every list before it reaches a scanner.** An ASN/CIDR contains IPs the program may not authorize, and CDN/cloud IPs resolved from in-scope hostnames are frequently *not* owned by the client. Hard-clip with `mapcidr -mi in_scope.txt -fi out_of_scope.txt` and run `cdncheck` **before** any port scan. Scope is locked at launch; no harvested URL, SAN, or reverse-DNS name widens it.
- **SAN / CNAME / reverse-DNS names are P1 leads, never probe targets.** `httpx -tls-probe`, `hakip2host` SSL-SAN/CN, and TLS-cert grabs routinely surface out-of-scope / third-party hostnames. Loop them back into P1 to *re-scope*; grep to in-scope roots before any active tool touches them.
- **No availability impact — every rate/concurrency flag is a politeness cap.** `-t`/`-c`/`-threads` are concurrency, not QPS; where a true rate limiter exists use it (`httpx -rl`, `nuclei -rl`, `puredns --rate-limit`, `naabu -rate`, `masscan --rate`, `ffuf -rate`). **`dnsx -rl` defaults to `-1` (disabled) — always set it.** Resolver-facing steps court third-party DNS (courtesy load); dial everything down on shared/residential links. Never line-rate a production origin.
- **Strip the destructive/intrusive classes.** `nmap --script=vuln` pulls `dos`+`intrusive` scripts → constrain to `"vuln and not (dos or intrusive)"` on the **open-port set only**. `nuclei` → `-etags dos,intrusive,fuzz,fuzzing,bruteforce` on every run. `katana -aff` submits forms (state mutation) → off by default. `alterx -ai` exfiltrates target subdomain names to a third-party LLM → **never use** (use `-enrich` + local wordlists).
- **Operator fires · proxy on.** Everything here is desk reference; the human sends the active rungs, under scope, through Burp. Route OSINT HTTP through the proxy too (`-proxy`) where the tool supports it. Raw-TLS tools (`tlsx`, cert grabs) won't appear in an HTTP proxy — note that traffic manually.
- **Stop at proof · never reuse found material.** On third-party PII, capture one redacted record and stop (e.g. `S3Scanner -enumerate` → one proof object, no dumping). Secrets surfaced by `trufflehog`/`jsluice`/`SecretFinder` are **reported, never reused to authenticate**. Point OOB at your own `interactsh-server` / Burp Collaborator, never shared `oast.site` — target identifiers in callbacks are a disclosure leak.
- **Hosted-API hygiene.** `whoxy`/`shodan`/`censys`/`netlas`/`ipinfo` receive only the bare indicator being looked up — never paste registrant PII, keys, breach selectors, or client-identifying context into a cloud service or a tool's User-Agent.

A clean negative is a result: record *what was enumerated and resolved to nothing* in the coverage model (`COVERAGE-MODEL.md`), so the next pass doesn't re-burn it.

---

## 2 · Prereqs (one-time)

```bash
# ProjectDiscovery toolchain in one shot
go install github.com/projectdiscovery/pdtm/cmd/pdtm@latest && pdtm -ia   # installs subfinder/dnsx/httpx/naabu/katana/nuclei/tlsx/asnmap/mapcidr/cdncheck/uncover/notify/interactsh-client...
# tomnomnom + hakluke chain
for t in anew/anew httprobe/httprobe waybackurls/waybackurls unfurl/unfurl qsreplace/qsreplace gf/gf assetfinder/assetfinder; do go install github.com/tomnomnom/${t}@latest; done
go install github.com/hakluke/hakrawler@latest github.com/hakluke/hakip2host@latest

# Resolver list (vetted, hourly-refreshed) — NEVER use a SecLists DNS wordlist as a resolver list
wget -qO resolvers.txt https://raw.githubusercontent.com/trickest/resolvers/main/resolvers.txt
printf '1.1.1.1\n8.8.8.8\n9.9.9.9\n8.26.56.26\n' > trusted.txt

# Wordlists
git clone --depth 1 https://github.com/danielmiessler/SecLists /opt/SecLists
# assetnote wordlists (best for content/param discovery): https://wordlists.assetnote.io

# API keys that unlock the most sources (free tiers exist for all)
mkdir -p ~/.config/subfinder
cat > ~/.config/subfinder/provider-config.yaml <<'EOF'
# virustotal / securitytrails / censys / shodan / github / chaos / bevigil / fullhunt / netlas / leakix ...
EOF
export CHAOS_API_KEY=... SHODAN_API_KEY=... GITHUB_TOKEN=... PDCP_API_KEY=...    # PDCP_API_KEY: asnmap/uncover/cloud PD features
nuclei -update-templates    # refresh weekly
```

**Floor reminder for the install bundle:** keys and tokens identify *you*, not the target — fine to set locally; never echo them into requests to a looked-up third-party service. Confirm each vendor's terms before sending customer identifiers.

---

## P1 · Organization, ASN / IP-space, certificate & WHOIS footprint

From seed domain(s) / org name, discover the full owned estate: legal org identity, ASNs, CIDR/IP ranges, apex/sibling domains, and certificate-transparency pivots. Every selector (org name, registrant email, ASN, cert Subject-O, netblock) is looped back as a new seed until no new assets surface. Output of this phase (apex domains + live CIDR/host lists) seeds P2 subdomain enumeration and httpx probing. DESK/REFERENCE ONLY: operator fires each command later, under scope, behind proxy.

> **⚠ Floor caveats for this phase**  
> - tlsx LIVE scan (-l hosts -p 443,8443 ...) is ACTIVE/target-facing — companion politeness flags REQUIRED: -c 150 (below the 300 default), -delay 50ms, -timeout 5, scope the IP list, route -proxy via Burp. Drop -ve/-ce on large lists: they multiply connections per host (resource-exhaustion/DoS-floor risk).
> - tlsx -ctl CT-log stream NEVER self-terminates — MUST be wrapped in `timeout 120` (or bounded) or it runs unbounded; it is passive (CT logs, not the target) but still needs a stop condition.
> - dnsrecon brute-force (`-t brt`) and reverse-sweep (`-r <CIDR>`) are ACTIVE and noisy — companion flags REQUIRED: --threads (50/30 shown, keep modest) + --lifetime 5. Never line-rate a production zone out of a window (floor: no resource exhaustion/DoS). Subdomain brute also leans into P2.
> - dig/host AXFR loops over the NS set are read-only but hit the target's NS directly and are clearly logged — fine under scope, not destructive, but not silent.
> - amass intel -active performs TLS/cert grabs and zone transfers against hosts and has NO built-in rate flag — bound it with -timeout and small ASN/CIDR batches; run a passive pass (no -active) first.
> - dnsx is active DNS (resolvers, not the target app) and its rate-limit is DISABLED by default — ALWAYS pass -rl (150 shown) so recursive loops stay polite.
> - mapcidr -mi in_scope / -fi out_of_scope must be applied to HARD-CLIP every IP/CIDR list to the engagement scope BEFORE any list reaches a scanner (floor: scope is law). CDN/cloud IPs resolved from in-scope hostnames are frequently NOT owned by the client — cross-check ASN (dnsx -asn / ipinfo) and defer CDN ranges unless origin-discovery is authorized.
> - Hosted-API hygiene: whoxy/shodan/censys/netlas/ipinfo/rdap receive only the bare indicator being looked up — never paste real registrant PII, API keys, breach selectors, or client-identifying context into cloud services or tool User-Agents (floor: minimal exposure, operator fires).
> - Whole phase is OPERATOR-FIRES desk reference: recon automation is the bounded exception and its output is leads to validate, never findings — nothing here is auto-fired at a target.

### `whois`
*Registrant/org/netblock identity from domains and IPs; RIR/IRR route pivots turn an ASN into its announced prefixes.*
- **Install:** `Preinstalled on Linux; else `apt install whois``
```bash
# Domain registrant + org + nameservers (strip legal boilerplate)
whois -H example.com
# ASN -> all announced prefixes, straight from an IRR mirror (RADb)
whois -h whois.radb.net -- '-i origin AS13335' | grep -Eo 'route6?:[[:space:]]*[0-9a-f:.]+/[0-9]+' | awk '{print $2}' | sort -u
# IP -> ASN + AS-name + allocation (Team Cymru verbose single lookup; leading space is required)
whois -h whois.cymru.com ' -v 8.8.8.8'
# Direct-to-RIR for precise netblock + OrgId/CIDR (ARIN example)
whois -h whois.arin.net 'n 8.8.8.0'
```
**Flags:**
- -H — hide the RIR/registry legal-disclaimer boilerplate so only data remains
- -h <server> — query a specific WHOIS server (whois.radb.net IRR, whois.cymru.com, whois.arin.net, whois.ripe.net...)
- -- '<query>' — pass a raw server-side query string through unmangled (needed for RADb '-i origin ASxx')
- whois.radb.net -i origin ASxxxx — IRR route/route6 objects = every prefix the ASN originates
- whois.cymru.com ' -v <ip>' — Team Cymru IP->ASN (AS/prefix/CC/registry/alloc-date/AS-name); leading space mandatory. FIX: Cymru's single-query interface has NO -f flag (only -v); bulk mode wraps the IP list in begin/verbose/noheader/end over nc whois.cymru.com 43
- whois.arin.net 'n <net>' / 'a <addr>' — ARIN network/address record = OrgId, NetRange, CIDR, parent
**Notes:** Passive (queries registries, not the target). Registrant data is often REDACTED/privacy-proxied post-GDPR -> pivot on the org name, nameservers and the ASN route objects instead of the registrant block. RIR OrgId is a strong org-identity pivot: feed it to asnmap -org / amass intel -org. For structured, less-ambiguous registration data prefer the RDAP tool (added below) over parsing port-43 text.

### `dig`
*Authoritative DNS record harvest, zone-transfer test, reverse lookups, delegation trace — the ground-truth records worth pivoting on.*
- **Install:** `Preinstalled; else `apt install dnsutils` / `bind-utils``
```bash
# All pivot-worthy records in ONE run (multi-qtype), clean answer-only output
dig +nocmd +noall +answer +nocomments +nostats example.com A AAAA MX NS SOA TXT CAA
# Zone-transfer attempt against every NS (leaks the whole zone when misconfigured)
for ns in $(dig +short NS example.com); do dig +nocmd AXFR example.com @"$ns"; done
# Reverse PTR for a recovered IP
dig +noall +answer -x 8.8.8.8
# Delegation + resolver path (catches lame/forgotten NS, out-of-bailiwick infra)
dig +trace +nodnssec example.com
# SOA email + TXT = SaaS tenancy / SPF includes to pivot on
dig +short TXT example.com; dig +short SOA example.com
```
**Flags:**
- +noall +answer — suppress everything, then re-enable only the answer section (grep-clean)
- +nocmd +nocomments +nostats — drop the header/comment/stats noise for parsing
- multiple name+type args — one invocation can query A AAAA MX NS SOA TXT CAA back-to-back
- AXFR @<ns> — full zone transfer; instant full-estate dump when a secondary allows it
- -x <ip> — reverse (PTR) lookup, writes the in-addr.arpa query for you
- +trace — iterative resolution from root, exposes the real delegation chain
- +nodnssec — suppress DNSSEC RRs in +trace output (valid toggle; +dnssec is its opposite)
- +short — terse value-only output, ideal for shell pipelines
- +tcp — force TCP (large answers / AXFR)
**Notes:** Passive. AXFR is non-destructive (read) but noisy and clearly logged — fine under scope, but it hits the target's NS directly. TXT often reveals SaaS verification tokens (google-site-verification, atlassian, _dmarc, MS=) that fingerprint tenancy; SPF includes reveal mail infra to pivot. Feed PTR + SOA mname back into the asset graph. All flags verified current.

### `nslookup`
*Portable fallback record lookup (ships on Windows/minimal boxes) with debug view of the raw resolver exchange.*
- **Install:** `Preinstalled on Windows; Linux `apt install dnsutils``
```bash
# Full record + raw packet view against a chosen resolver
nslookup -debug -type=ANY example.com 1.1.1.1
# Targeted record types
nslookup -type=MX example.com; nslookup -type=TXT example.com; nslookup -type=NS example.com
# Zone transfer (interactive-equivalent one-shot)
nslookup -type=AXFR example.com ns1.example.com
# Reverse
nslookup 8.8.8.8
```
**Flags:**
- -type=<RR> — record type (ANY/A/AAAA/MX/NS/SOA/TXT/CNAME/AXFR); ANY is often refused by modern resolvers
- -debug — show the full question/answer/authority/additional sections and flags
- -port=<n> — query a non-standard DNS port
- trailing <server> — the resolver to query (positional, after the name)
**Notes:** Prefer dig on Unix (richer, scriptable). nslookup earns its place as the always-present tool on locked-down/Windows jump hosts and for a quick -debug sanity check of what a resolver actually returned. ANY increasingly returns RFC 8482 HINFO 'not implemented' — don't treat an empty ANY as 'no records'. Flags verified.

### `host`
*Fast one-shot dump of all common records, reverse lookups, and whole-zone listing.*
- **Install:** `Preinstalled; else `apt install bind9-dnsutils``
```bash
# All records + verbose (dig-style) detail in one call
host -a -v example.com
# Whole-zone listing via AXFR (equivalent to a zone dump) against each NS
for ns in $(dig +short NS example.com); do host -t axfr -l example.com "$ns"; done
# Specific types / reverse
host -t MX example.com; host -t TXT example.com; host 8.8.8.8
```
**Flags:**
- -a — 'all': equivalent to -v -t ANY (verbose, every record type)
- -v — verbose, full dig-like record detail
- -t <type> — restrict to one record type
- -l — list the full zone (performs AXFR); combine with the NS as the trailing arg
- -T — use TCP; -R <n> retries; -W <sec> wait timeout
**Notes:** Passive. `host -l` is the quickest AXFR check in a loop over the NS set. Same caveat as dig AXFR — read-only but logged and target-facing. Flags verified.

### `whoxy`
*Reverse-WHOIS API: pivot a registrant name / email / company / keyword into every domain ever registered with it — the core apex-domain discovery loop.*
- **Install:** `No binary — HTTP API. Needs a paid Whoxy API key; store in $WHOXY_KEY.`
```bash
# Reverse-WHOIS by company (JSON) -> pull all domain names
curl -s 'https://api.whoxy.com/?key='"$WHOXY_KEY"'&reverse=whois&company=Example+Corporation' | jq -r '.search_result[].domain_name' | sort -u
# Same by registrant email and by name and by keyword
curl -s 'https://api.whoxy.com/?key='"$WHOXY_KEY"'&reverse=whois&email=admin@example.com' | jq -r '.search_result[].domain_name'
curl -s 'https://api.whoxy.com/?key='"$WHOXY_KEY"'&reverse=whois&name=John+Smith'
curl -s 'https://api.whoxy.com/?key='"$WHOXY_KEY"'&reverse=whois&keyword=exmpl'
# Paginate past 100 results with the search_after cursor echoed in the previous page
curl -s 'https://api.whoxy.com/?key='"$WHOXY_KEY"'&reverse=whois&company=Example+Corporation&search_after=CURSOR'
# Live WHOIS + historical WHOIS of a single domain (recover old registrant selectors to re-pivot)
curl -s 'https://api.whoxy.com/?key='"$WHOXY_KEY"'&whois=example.com'
curl -s 'https://api.whoxy.com/?key='"$WHOXY_KEY"'&history=example.com'
# Account balance / remaining credits
curl -s 'https://api.whoxy.com/?key='"$WHOXY_KEY"'&account=balance'
```
**Flags:**
- key=<APIKEY> — your Whoxy API key (param is `key`, NOT api_key)
- reverse=whois — select the reverse-WHOIS search mode
- company= / email= / name= / keyword= — the four reverse selectors (one per request; case-sensitive)
- search_after=<cursor> — forward-only pagination cursor echoed in each response; loop until it is absent/empty (VERIFIED: page= is deprecated/slated for removal)
- whois=<domain> — live WHOIS record for one domain
- history=<domain> — historical WHOIS snapshots (recovers pre-privacy registrant email/name to re-pivot)
- account=balance — remaining live/reverse/history credits
- format=xml — XML instead of the default JSON
**Notes:** Highest-value apex-expansion loop of the phase: domain -> history= -> recover original registrant email/company -> reverse=whois on that selector -> new apexes -> crt.sh %25 each -> repeat. VERIFIED against the official reverse-whois page: mode=mini/micro/domains and page= are EOL — omit them, use default JSON (max 100/call) + search_after. Reverse-WHOIS results are a lead, not proof of ownership — corroborate (rule-of-three: cert Subject-O, shared NS, ASN) before adding to scope. Alternatives if no key: viewdns.info reverse-whois, reversewhois.io, DomLink.

### `crt.sh`
*Certificate Transparency mining: wildcard subdomain harvest, and org-identity/Subject-O pivots that reveal alternative in-scope domains sharing an issuer or organization.*
- **Install:** `No binary — public HTTP/JSON API (crt.sh is a Sectigo CT-log frontend). jq required for parsing.`
```bash
# MAX subdomain extraction: wildcard match, JSON, both SAN (name_value, multi-line) and CN, lowercase, strip wildcards, dedup
curl -s 'https://crt.sh/?q=%25.example.com&output=json&exclude=expired&deduplicate=Y' | jq -r '.[] | (.name_value, .common_name)' | tr 'A-Z' 'a-z' | sed 's/^\*\.//' | grep -E '\.example\.com$' | sort -u
# Org-NAME pivot (RELIABLE form = free-text q=, matches across CN/SAN/O): other domains naming the same org
curl -s 'https://crt.sh/?q=Example+Corporation&output=json' | jq -r '.[].name_value' | sort -u
# (UNOFFICIAL, verify) field-specific Subject-Organization param — user-reported, may be unsupported:
curl -s 'https://crt.sh/?O=Example+Corporation&output=json'
# Pull one cert by id to read its full Subject (then re-pivot on O=/OU=)
curl -s 'https://crt.sh/?id=123456789&output=json'
```
**Flags:**
- q=%25.example.com — %25 is URL-encoded %, the SQL-LIKE wildcard; %25.domain = all subdomains
- output=json — JSON array (each row: name_value, common_name, issuer_name, not_before/after, id)
- exclude=expired — drop expired certs so the hostlist is current-ish (NOTE: can trigger backend timeouts on busy zones — drop it if the query stalls)
- deduplicate=Y — collapse duplicate precert/leaf rows (community-confirmed param)
- .name_value — SAN field; a single row can hold MULTIPLE newline-separated hostnames — jq -r already splits them onto their own lines (no extra tr needed)
- .common_name — the cert CN (catches the odd host not in SAN)
- q=<org> — RELIABLE org pivot: free-text match across CN/SAN/O
- O=<org> — UNOFFICIAL/undocumented Subject-Organization param (only user-reported in the crtsh group; verify, treat as may-not-work). Prefer q=<org>.
- id=<n> — fetch a single logged cert by crt.sh id to read its full subject/issuer
**Notes:** Passive, low-detectability. FIX: removed the no-op `tr '
' '
'` from the draft (jq already emits multi-SAN name_value as separate lines). crt.sh JSON is undocumented, caps each query (~tens of thousands of rows) and times out on large/busy zones: retry, or mirror the query via `psql -h crt.sh -p 5432 -U guest certwatch` for complex SQL, or fall back to tlsx -ctl / certspotter / Censys certificates dataset. Hosts here are historical CT entries — many are dead; verify with DNS (dnsx) before calling them live. The org pivot is the certificate twin of reverse-WHOIS for finding sibling brands.

### `tlsx`
*Active TLS/cert grabber at scale: pulls Subject-O / SAN / CN off every live host (recovers org identity and alt domains from certs on recovered IPs), plus JARM/JA3 clustering and a CT-log stream mode.*
- **Install:** ``go install github.com/projectdiscovery/tlsx/cmd/tlsx@latest``
```bash
# MAX live-scan: scan-all-IPs, every cert field + misconfig flag + fingerprints, JSONL out, politely rate-limited
tlsx -l hosts_or_ips.txt -p 443,8443 -sa -san -cn -so -tls-version -cipher -hash sha256 -jarm -ja3 -ve -ce -wc -ex -ss -mm -un -se -tc -cert -dns -j -o tls.jsonl -c 150 -delay 50ms -retry 2 -timeout 5 -silent
# Extract alt in-scope apexes/subs from recovered certs (org + SAN pivot)
jq -r 'select(.subject_org!=null) | .subject_org[]' tls.jsonl | sort -u          # org names -> feed asnmap -org / crt.sh q=
jq -r '.subject_an[]?, .subject_cn' tls.jsonl | sort -u                           # SANs/CN -> new hostnames
# DISTINCT max-mode: stream certs straight from CT logs (no target traffic) — MUST be bounded (never self-terminates)
timeout 120 tlsx -ctl -cb -j -o ct_stream.jsonl -silent
```
**Flags:**
- -l / -u — host/IP list file or inline comma-list; -p ports (default 443)
- -sa, -scan-all-ips — connect to every resolved IP of a host (multi-A / CDN edges)
- -san / -cn / -so — emit Subject Alternative Names / Common Name / Subject Organization (the pivot gold; -so VERIFIED)
- -tv -tls-version / -cipher — negotiated version and cipher
- -hash sha256 / -se -serial — cert fingerprint / serial (dedup + correlation)
- -jarm / -ja3 — server TLS-stack fingerprints to CLUSTER unrelated-looking hosts onto one org
- -ve -version-enum / -ce -cipher-enum — enumerate all supported TLS versions/ciphers (deeper, many more connections/host)
- -wc -wildcard-cert / -ex -expired / -ss -self-signed / -mm -mismatched / -un -untrusted -re -revoked — cert-posture flags
- -tc -tls-chain / -cert — include full chain / PEM in JSON
- -dns — emit only unique hostnames pulled from certs (hostlist mode)
- -j -json / -o <file> / -resp-only -ro / -silent — output control
- -c concurrency (def 300) / -delay <dur> / -retry / -timeout — throughput AND politeness knobs
- -ctl — stream certs live from CT logs (VERIFIED: -ct-logs/-ctl); -cb -ctl-beginning replay from index 0; -cti -ctl-index <log>=<n> start index per log
- -sm -scan-mode auto|ctls|ztls|openssl — TLS engine; -sni / -rps rev-ptr-sni — SNI control
- -proxy — SOCKS5 (route through Burp/upstream)
**Notes:** The -sa/-san/-so combo is how you turn a bare CIDR of IPs (from asnmap/mapcidr) back into org-attributed hostnames and sibling apex domains. Live scan is ACTIVE and target-facing: keep -c modest and set -delay, scope the IP list, route via -proxy. -ve/-ce multiply connections per host — drop them on large lists (DoS-floor risk). -ctl mode is passive (CT logs, not the target) and a good crt.sh alternative, but it NEVER terminates on its own — always wrap in `timeout`/bound it. -ja3 needs ztls scan-mode. JSON field names (subject_org array, subject_an, subject_cn) verified in docs.

### `asnmap`
*ASN / org-name / domain / IP -> announced CIDR ranges, in any direction — the fastest ASN<->CIDR resolver in the kit.*
- **Install:** ``go install github.com/projectdiscovery/asnmap/cmd/asnmap@latest``
```bash
# All four input types + all output formats in one run (feed stdin/file too)
asnmap -a AS13335 -i 8.8.8.8 -d example.com -org GOOGLE -v6 -json -o asn.json -silent
# CSV with full columns (timestamp,input,as_number,as_name,as_country,as_range)
asnmap -d example.com -csv -o asn.csv -silent
# Pipeline: domain -> CIDRs -> expand to probe-ready IPs
asnmap -d example.com -silent | mapcidr -silent | dnsx -silent -resp-only
# Bulk from a file of ASNs/orgs/domains
asnmap -f seeds.txt -json -silent -t 10
```
**Flags:**
- -a -asn — look up by ASN (AS13335 or 13335), returns its CIDRs
- -i -ip — IP -> owning ASN + that ASN's ranges
- -d -domain — domain -> resolves -> owning ASN -> CIDRs
- -org — organization name (e.g. GOOGLE) -> all CIDRs for that org (NOTE: already emits CIDRs directly, not ASN numbers)
- -f -file — read mixed inputs from a file (also accepts stdin)
- -j -json / -c -csv — structured output with AS number/name/country/range columns
- -v6 — include IPv6 CIDRs in CLI output
- -o -output — write to file; -silent results-only
- -r -resolvers — custom resolvers; -p -proxy; -t -threads (def 10) concurrency+politeness
- -auth — configure PDCP API key (default uses the free API)
**Notes:** Passive (queries PDCP/IRR data, not the target). -org is the quickest org-name->IP-space pivot and returns CIDRs directly (no ASN round-trip needed); cross-check its range list against whois RADb and bgp.he.net (org-name matching is fuzzy and can over-claim unrelated companies with similar names — rule-of-three before scoping). Chains natively into mapcidr (expand) and dnsx/tlsx (identity recovery). Flags verified.

### `amass intel`
*Org/ASN/CIDR -> root-domain discovery and reverse-WHOIS loop; the broadest single estate-mapper (aggregates RIR, CT, passive DNS, whois).*
- **Install:** `PIN v4: `go install -v github.com/owasp-amass/amass/v4/...@v4.2.0` (the `intel` subcommand is v4-only). `snap install amass` may also still carry v4.`
```bash
# Org-name -> candidate ASNs
amass intel -org 'Example Corporation' -o intel_org.txt
# ASN(s) -> root domains observed in that IP space (with IPs), active TLS grab, resolvers+timeout bounded
amass intel -active -asn 13335,14618 -ip -r 1.1.1.1,8.8.8.8 -timeout 30 -o intel_asn.txt -config /path/amass.yaml
# CIDR(s) -> root domains
amass intel -active -cidr 1.2.3.0/24,5.6.7.0/24 -ip -o intel_cidr.txt
# Seed domain -> reverse-WHOIS sibling apex domains
amass intel -d example.com -whois -o intel_rwhois.txt
# Mixed seeds from file
amass intel -df roots.txt -whois -o intel_df.txt
```
**Flags:**
- -org <str> — match AS-description text -> ASNs for the org
- -asn <csv> — ASNs -> domains/IPs seen in their ranges
- -cidr <csv> / -addr <csv> — CIDRs / IP ranges -> domains
- -d <csv> / -df <file> — seed root domain(s) inline / from file
- -whois — run all discovered domains through reverse-WHOIS for more roots
- -active — enable active methods (TLS/cert grab, zone transfer) — touches hosts
- -ip / -ipv4 / -ipv6 — show resolved addresses for discovered names
- -o <file> — text output; -config <yaml> supplies API keys & scope
- -r <csv> — preferred resolvers; -timeout <min> — overall cap
**Notes:** CRITICAL FIX: the draft's `@master` now resolves to Amass v5, which REMOVED the `intel` subcommand entirely (v5 = enum/subs/track/viz/assoc/engine). Pin v4 (`@v4.2.0`) to keep intel. In v4 the surviving subcommands are `intel` + `enum` (the old `db` was moved out to the oam-tools `oam_subs` binary). -active makes it target-facing (cert grabs, AXFR) — leave it off for a pure passive pass, and when on it is the politeness-sensitive part (no built-in rate flag; bound with -timeout and small ASN batches). Populate -config with API keys (Censys, SecurityTrails, etc.) for far better coverage. intel feeds root domains; the separate `amass enum` is P2 (subdomains). Results are leads — ownership still needs corroboration.

### `mapcidr`
*CIDR arithmetic: expand ranges to probe-ready IP lists, aggregate scattered IPs/CIDRs into minimal subnets, and slice large ranges for batched scanning.*
- **Install:** ``go install github.com/projectdiscovery/mapcidr/cmd/mapcidr@latest``
```bash
# Expand CIDRs -> host IPs, dropping network/broadcast, to a file
mapcidr -cl ranges.txt -skip-base -skip-broadcast -silent -o ips.txt
# Aggregate a messy mix of IPs+CIDRs into the minimum set of subnets
mapcidr -cl mixed.txt -aggregate -silent -o aggregated.txt
# Slice a big range into /24-sized chunks (256 hosts each) for batched scans
mapcidr -cl big_ranges.txt -sbh 256 -silent
# Count total addresses before you commit to scanning
mapcidr -cl ranges.txt -count -silent
# Keep only IPs that fall inside an in-scope set / drop out-of-scope ones
mapcidr -cl all.txt -mi in_scope.txt -fi out_of_scope.txt -silent
```
**Flags:**
- -cl -cidr <csv|file> — CIDRs/IPs inline or from file (also reads stdin via pipe) — VERIFIED help spelling
- -a -aggregate — collapse into the minimum covering subnets; -aa -aggregate-approx for sparse sets
- -sbc <n> — slice into n equal CIDR chunks; -sbh <n> — slice into chunks of n hosts each
- -c -count — print the address count of each CIDR
- -skip-base — omit .0 network addresses; -skip-broadcast — omit .255 broadcast addresses (both VERIFIED, no short form)
- -mi -match-ip <ip|cidr|file> — keep only matching; -fi -filter-ip <...> — drop matching (SCOPE enforcement)
- -f4 -filter-ipv4 / -f6 -filter-ipv6 — keep only one family
- -s -sort / -sr -sort-reverse / -si -shuffle-ip — ordering (shuffle spreads load across a range)
- -o -output / -silent — output control
**Notes:** Pure offline computation — zero network traffic, zero detectability. Use -mi/-fi to HARD-ENFORCE the engagement CIDR scope before any IP list reaches a scanner (floor: scope is law). -si shuffle is a politeness aid: scanning a range in random order spreads load and looks less like a sweep. VERIFIED against current -h: input flag is -cl/-cidr (the README's -il appears only in examples, not in --help); pipe or -cl are the reliable inputs.

### `metabigor`
*Keyless org/ASN -> netblock discovery (offline IP-to-ASN DB or live sources), crt.sh cert mining, and multi-source related-domain pivots.*
- **Install:** ``go install github.com/j3ssie/metabigor@latest` (run `metabigor update` to pull the IP-ASN DB)`
```bash
# Org name -> netblocks, with ASN/org/country detail
echo 'Example Corporation' | metabigor net --org --detail -o net_org.txt
# ASN -> ranges
echo 'AS13335' | metabigor net --asn --detail
# Live sources (not the offline DB) for a domain
metabigor net --live example.com --detail
# Certificate transparency harvest (crt.sh) incl. detail, strip wildcards
metabigor cert example.com --clean --detail
# Related-domain discovery across CT + reverse-WHOIS + shared analytics IDs, JSON out
metabigor related example.com --sources crt,whois,analytics -f json -o related.json -c 10 -t 40
```
**Flags:**
- net --org / --asn / --ip / --domain — force input type for network discovery (offline DB by default)
- net --detail — add ASN + organization + country columns
- net --live — query live sources instead of the bundled DB (VERIFIED)
- cert --clean — strip '*.' from wildcard results; --wildcard — only wildcards; --detail — issuer/validity/IDs
- related -s --sources crt,whois,analytics,all — pivot domains via CT, reverse-WHOIS (viewdns), shared GA/GTM IDs (VERIFIED: v2 'ua'/'gtm' are now folded into 'analytics')
- -f --format text|json|csv|flat — output format (VERIFIED: replaced the old --json, which was removed in v3); -o --output; --append
- -c --concurrency (def 10) / -t --timeout (def 40) / --retry — throughput + politeness
- --proxy http://127.0.0.1:8080 — route via Burp; -v verbose / --debug HTTP traces
**Notes:** net (offline) and cert (crt.sh) are passive; net --live hits external sources; related --sources analytics correlates shared Google-Analytics/GTM IDs = strong same-team signal but still a lead, corroborate. Good keyless complement to asnmap/amass when you have no API keys. VERIFIED current subcommands include net/cert/related/ip/github/cluster/url/cdn; use `-f json` (not `--json`); there is no `netd` subcommand (it is now `net --live`).

### `bgp.he.net`
*Authoritative, free web view: turn a domain / company word / IP into ASN(s), announced prefixes (v4+v6), upstream/downstream peers, and reverse-DNS — the manual sanity-check for every automated ASN/CIDR result.*
- **Install:** `None (web). For automation use the whois RADb query or the BGPView JSON API shown above.`
```bash
# DESK/BROWSER (no CLI). Operator opens these URLs and reads the tables:
# Org/word search -> matching ASNs, DNS, IPs
https://bgp.he.net/search?search%5Bsearch%5D=Example+Corporation&commit=Search
# ASN page -> announced v4/v6 prefixes, peers, whois, graph
https://bgp.he.net/AS13335
# Netblock page -> the covering prefix, origin ASN, PTR
https://bgp.he.net/net/1.2.3.0/24
# IP / domain quick pivots
https://bgp.he.net/ip/8.8.8.8   ;  https://bgp.he.net/dns/example.com
# Scriptable mirror of the same data (feed ASNs onward):
whois -h whois.radb.net -- '-i origin AS13335'   # prefixes
curl -s 'https://api.bgpview.io/asn/13335/prefixes' | jq -r '.data.ipv4_prefixes[].prefix'  # BGPView JSON alt
```
**Flags:**
- /AS<n> — ASN page: Prefixes v4/v6 tab = every announced CIDR; Peers tab = upstreams to find sibling ASNs
- /net/<cidr> — netblock detail: origin ASN, allocation, PTR
- /ip/<addr> — which prefix/ASN an IP sits in
- /dns/<domain> — forward/reverse DNS the toolkit has seen for the name
- /search?search[search]=<term> — free-text search across ASN/org/DNS/IP
- (scriptable twin) whois -h whois.radb.net -i origin ASxx / api.bgpview.io — same prefix data for pipelines
**Notes:** bgp.he.net itself is browser-only and rate-limits/Cloudflare-challenges scrapers — treat it as the operator's visual confirmation step, and use RADb whois or api.bgpview.io for scripted prefix pulls. It is the ground truth that catches asnmap/amass -org over-claims: confirm the ASN's announced prefixes AND its org/whois before adding a CIDR to scope. Fully passive.

### `ipinfo`
*IP/ASN enrichment and IP-range utilities: org/ASN/geo per IP, ASN->prefixes, CIDR->IP expansion (prips), IP summarization, and grepip extraction from any text.*
- **Install:** ``brew install ipinfo` or the install script from github.com/ipinfo/cli; auth with `ipinfo init` (free token). (verify: exact bulk/summarize quota depends on plan.)`
```bash
# Full enrichment of one IP as JSON
ipinfo 8.8.8.8 --json
# Bulk-enrich a file of IPs (one token-efficient batched call)
ipinfo bulk ips.txt --json -o enriched.json
# ASN detail incl. its prefixes/domain/type
ipinfo asn AS13335 --json
# Expand a CIDR to every IP; summarize a set into ASNs/orgs/countries
ipinfo prips 1.2.3.0/24
ipinfo summarize ips.txt
# Mine IPs out of arbitrary recon output, then enrich inline
cat *.log | ipinfo grepip -o | sort -u | ipinfo bulk --json
```
**Flags:**
- <ip> — enrich a single IP (org, ASN, geo, hostname, privacy flags)
- bulk <file> — batch-enrich many IPs in one API call (quota-efficient)
- asn <ASxx> — ASN record: name, domain, type, allocated prefixes
- prips <cidr> — print every IP in a CIDR (local expansion, like mapcidr)
- summarize <file> — roll a list of IPs up into ASNs/orgs/countries/privacy stats
- grepip [-o] — extract IPv4/IPv6 from stdin; -o only the matched IP
- map <file> — open a browser map of the IPs (visual triage)
- --json / --csv / --field <name> — output format / pick one field; --token <tok> (or `ipinfo init`)
**Notes:** Passive (IPinfo API + local prips/grepip). Free tier is rate/credit limited — bulk/summarize batch to conserve credits. summarize is a fast way to see which ASNs/orgs a recovered IP set actually belongs to (scope sanity). Do NOT paste client-identifying context into the hosted API beyond the IPs themselves (floor: minimal exposure).

### `netlas`
*Internet-scan + WHOIS/cert/domain datasets via API: query by cert CN, domain, or whois org to recover hosts, certs and sibling domains without touching the target.*
- **Install:** ``pip install netlas`; auth with `netlas savekey <APIKEY>` (free-tier key available).`
```bash
# Size the query first (count), then pull — cert dataset by Subject CN wildcard
netlas count -d cert 'certificate.subject.common_name:*.example.com' -f json
netlas search -d cert 'certificate.subject.common_name:*.example.com' -f json -p 0   # search paginates: -p <n> (0-based); size the query with 'netlas count'
# Domain dataset -> sibling/sub domains
netlas search -d domain 'domain:*.example.com' -f json -p 0
# WHOIS-domain / WHOIS-IP datasets -> org & netblock pivots
netlas search -d whois-domain 'administrative_email:*@example.com' -f json
netlas search -d whois-ip 'net.org:*Example*' -f json
# Response (host) dataset for a term, choose indices explicitly
netlas search -d response -i responses 'host:*.example.com' -f json
# Bulk export a large result set to disk
netlas download -d domain 'domain:*.example.com' -c 1000 -o domains.json
# Single-host lookup
netlas host 8.8.8.8
```
**Flags:**
- search (alias query) — run a search; download — bulk export; count — result count; stat — aggregates; host — per-IP/domain lookup
- -d --datatype response|cert|domain|whois-ip|whois-domain — which dataset to hit (default response)
- -i --indices <csv> — restrict to specific data-index collections
- -f --format json|yaml — output format (default yaml; use json for jq)
- -c <n> — result COUNT, `download` only (e.g. -c 1000); `search` has NO -c — it paginates with -p <n> (0-based, default 0), so size a query with the `count` subcommand first
- -a --apikey <key> — API key inline (or persist once with `netlas savekey`)
- indices / datastore / profile — list indices, manage datastore, check quota
**Notes:** Passive (Netlas datasets, not the target) — a strong Shodan/Censys alternative with a usable free tier. Always `count` before `download` to avoid burning credits on a huge query. The cert and whois-domain datasets are the org/alt-domain pivots for this phase; domain dataset bridges into P2. API key required.

### `dnsrecon`
*All-in-one DNS enumeration: standard records, AXFR, reverse-range sweeps, crt.sh, WHOIS-netblock + SPF-range expansion, dictionary brute-force, and DNSSEC zone-walking — with structured JSON/CSV/XML/SQLite output.*
- **Install:** `apt install dnsrecon` (Kali; current build) or `pipx install git+https://github.com/darkoperator/dnsrecon`. NOTE: plain `pipx install dnsrecon` pulls the STALE PyPI 0.10.1 (github.com/cr0hn packaging, 2021; smaller flag set). SecLists at /usr/share/seclists (`apt install seclists`).
```bash
# MAX passive+record pass: std records + crt.sh + bing + yandex, try AXFR, expand SPF & WHOIS netblocks, zonewalk, all formats
dnsrecon -d example.com -t std,crt,bing,yand,zonewalk -a -s -w -z -n 1.1.1.1 --lifetime 5 --threads 20 -j dr_std.json -c dr_std.csv -x dr_std.xml --db dr.sqlite
# DISTINCT max-mode: dictionary subdomain brute-force (keep going past wildcard, filter wildcard hits)
dnsrecon -d example.com -t brt -D /usr/share/seclists/Discovery/DNS/subdomains-top1million-110000.txt --iw -f --threads 50 -j dr_brt.json
# DISTINCT max-mode: reverse-lookup an owned CIDR recovered upstream
dnsrecon -r 1.2.3.0/24 -n 1.1.1.1 --threads 30 -j dr_rvl.json
# DISTINCT max-mode: SRV-service discovery
dnsrecon -d example.com -t srv -j dr_srv.json
```
**Flags:**
- -d <domain> / -iL <file> — target domain / list; -n <ns> — resolver(s) to use
- -t <types> — csv of std,rvl,brt,srv,axfr,bing,yand,crt,snoop,tld,zonewalk (FIX: 'caa' is NOT a valid -t type — removed)
- -D <wordlist> — dictionary for brt/snoop
- -r <range> — reverse-lookup CIDR or first-last range
- -a — AXFR attempt; -z — DNSSEC (NSEC/NSEC3) zone walk
- -s — expand & reverse-lookup IPv4 ranges found in the SPF record (bonus netblocks)
- -w — deep WHOIS: reverse-lookup the WHOIS-reported IP ranges (org netblock pivot)
- -b / -y / -k — Bing / Yandex / crt.sh enumeration bolted onto a standard run (VERIFIED single-letter flags, distinct from the -t type names)
- --iw — keep brute-forcing even after a wildcard is detected; -f — filter out wildcard-IP matches when saving
- --threads <n> — concurrency (brt/rvl/srv) ; --lifetime <sec> — per-query timeout (def 3) ; --tcp
- -j/--json, -c/--csv, -x/--xml, --db <sqlite> — four structured output sinks (all at once)
**Notes:** -w (WHOIS-netblock reverse) and -s (SPF-range expansion) are the P1-relevant org/IP-space pivots; crt/bing/yand add passive subdomains. FIX: there is NO --shodan/--shodan-key/--shodan-active option (removed the invented glossary line) and 'caa' is not a valid -t type — both confirmed absent from the current man page. brt and rvl are ACTIVE and noisy — bound with --threads + --lifetime and keep off production out of a window (floor: no resource exhaustion). Use --iw+-f so wildcard DNS doesn't poison brute results. Wordlist tiers: subdomains-top1million-5000 (fast) up to -110000 or dns-Jhaddix.txt (deep).

### `shodan`
*Passive internet-scan pivots that are squarely P1: org:/net:/asn: searches and ssl.cert.subject org/CN filters tie IPs, netblocks and certs back to the organization.*
- **Install:** ``pip install shodan`; `shodan init <APIKEY>` (search needs a paid key; InternetDB is free/keyless).`
```bash
# Org + ASN + netblock + cert-org pivots, pull ip:port with fields
shodan search --fields ip_str,port,org,hostnames,ssl.cert.subject.CN 'org:"Example Corporation"'
shodan search --fields ip_str,port,hostnames 'asn:AS13335'
shodan search --fields ip_str,port 'net:1.2.3.0/24'
shodan search --fields ip_str,hostnames 'ssl.cert.subject.O:"Example Corporation"'
# Full passive host record (keyless InternetDB for low-detectability triage)
shodan host 8.8.8.8
curl -s https://internetdb.shodan.io/8.8.8.8 | jq .
```
**Flags:**
- search '<filter>' — query; --fields <csv> pick output columns; --separator sets delimiter; --limit N
- org:"..." / asn:ASxx / net:cidr — organization / ASN / netblock scoping filters
- ssl.cert.subject.O / .CN / ssl:"Org" — certificate-org / CN pivots (TLS identity)
- host <ip> — full stored host record; --history for past banners
- internetdb.shodan.io/<ip> — free keyless ports/CVEs/hostnames per IP
**Notes:** Passive — queries Shodan's scan DB, not the target (low detectability). ssl.cert.subject.O is the cert twin of crt.sh org pivot for finding org-owned hosts on unexpected IPs. Keyless InternetDB is the zero-cost first pass.

### `censys`
*Host + certificate datasets with a distinct model from Shodan; cert-centric org pivots and ASN/autonomous-system queries that surface sibling infrastructure.*
- **Install:** ``pip install censys`; `censys config` to store API ID/secret.`
```bash
# Hosts by org/ASN
censys search 'services.tls.certificates.leaf_data.subject.organization:"Example Corporation"'
censys search 'autonomous_system.asn:13335'
# Certificate dataset -> names/parsed subject (org & alt-domain pivot), as JSON
censys search --index-type certificates 'parsed.subject.organization:"Example Corporation"' -o certs.json
censys search --index-type certificates 'parsed.names:example.com'
# Per-host view
censys view 8.8.8.8
```
**Flags:**
- search '<query>' — Censys Search query; -o <file> write JSON; --pages N paginate
- --index-type hosts|certificates — choose the dataset (FIX: current stable spelling is 'certificates', NOT 'certs'; 'certs' only in legacy v2.1.x)
- parsed.subject.organization / parsed.names — cert Subject-O / SAN pivots (certificates index)
- autonomous_system.asn / .name — ASN/AS-name scoping (hosts index)
- view <ip> — full per-host record
**Notes:** Passive. FIX: `--index-type certs` -> `--index-type certificates` (certs is legacy-only). The certificates index is an excellent crt.sh alternative/cross-check and its host data often differs from Shodan — run both. parsed.subject.organization recovers sibling domains that share a cert org. (verify) Censys has moved to the Platform + `cencli` + CenQL model; the legacy `censys search --index-type certificates` path may require legacy Search API access — confirm which API your key grants before relying on the certificates index.

### `dnsx`
*Bridge from P1 IP-space to live assets: fast resolve/PTR of recovered CIDRs and hostlists, with inline ASN annotation that cross-checks ownership — and the dedupe/pipe glue to P2.*
- **Install:** ``go install github.com/projectdiscovery/dnsx/cmd/dnsx@latest`; anew via `go install github.com/tomnomnom/anew@latest``
```bash
# Resolve + PTR + annotate with ASN, from a CIDR expansion, JSONL out
mapcidr -cl ranges.txt -silent | dnsx -ptr -resp-only -asn -j -o ptr.jsonl -silent -rl 150
# Resolve a candidate hostlist, keep only live, show A/CNAME/record, rate-limited
dnsx -l hosts.txt -a -aaaa -cname -resp -recon -asn -j -o resolved.jsonl -silent -t 50 -rl 150
# Dedupe across passes before handing to P2/httpx
cat *.hosts | dnsx -silent | anew live_hosts.txt
```
**Flags:**
- -l <file> / stdin — host or CIDR/IP input; -ptr — reverse PTR (CIDR -> hostnames)
- -a -aaaa -cname -ns -mx -txt — record types to query; -recon queries the full set (a,aaaa,cname,ns,txt,srv,ptr,mx,soa,axfr,caa) (VERIFIED)
- -asn — annotate each result with its ASN/org (ownership cross-check) (VERIFIED)
- -resp / -resp-only -ro — include / only the resolved value
- -j -json / -o <file> / -silent — output control
- -t threads (def 100) / -rl rate-limit req/s (default disabled/-1) — throughput AND politeness
- -r <resolvers> — custom resolver list (use trusted resolvers to avoid poisoning)
**Notes:** Active DNS (hits resolvers, not the target app) — set -rl to stay polite (rate-limit is DISABLED by default, so you MUST pass -rl explicitly). -ptr over an owned CIDR is a prime way to recover org hostnames from bare IP-space; -asn confirms each recovered host actually sits in the target's ASN (scope sanity). `anew` gives idempotent cross-pass dedupe so recursive loops only process net-new assets. All flags verified against README.

### `rdap (curl + jq)`
*Modern structured replacement for port-43 WHOIS: JSON registration data for domains, IPs and ASNs via RDAP bootstrap — reliable org/registrant/netblock/CIDR parsing where WHOIS free-text is redacted or unparseable.*
- **Install:** `No binary — HTTPS/JSON (RFC 7482/9082). jq to parse. Fully keyless, passive.`
```bash
# Domain registration (registrar, org entities, nameservers, events) as structured JSON
curl -s 'https://rdap.org/domain/example.com' | jq '{ldhName,status,entities:[.entities[]?|{roles,vcard:.vcardArray}],nameservers:[.nameservers[]?.ldhName]}'
# IP -> allocation, org handle, parent netblock, CIDR
curl -s 'https://rdap.org/ip/8.8.8.8' | jq '{handle,startAddress,endAddress,name,type,cidr0_cidrs}'
# ASN -> org/registration
curl -s 'https://rdap.org/autnum/13335' | jq '{handle,name,status,entities:[.entities[]?.handle]}'
# Query a specific RIR RDAP server directly (bypass the bootstrap redirector for precision)
curl -s 'https://rdap.arin.net/registry/ip/8.8.8.0' | jq .
```
**Flags:**
- rdap.org/domain/<d> — bootstrap router redirects to the authoritative registry RDAP; structured registration JSON
- rdap.org/ip/<ip> — IP allocation: handle, startAddress/endAddress, cidr0_cidrs, org entity
- rdap.org/autnum/<n> — ASN registration record (bare number, NO 'AS' prefix)
- rdap.{arin,ripe,apnic,lacnic,afrinic}.net/registry/... — query a RIR RDAP server directly
- entities[].roles + vcardArray — registrant/admin/tech roles + vCard (org, email where not redacted) = the org-identity pivot
**Notes:** Passive. RDAP is the IETF structured successor to WHOIS — prefer it when WHOIS text is privacy-redacted or hard to parse; entities[].roles+vcardArray carry the org-identity pivot (feed Subject-O/OrgId onward). autnum takes the BARE ASN number (no 'AS'). Bootstrap via rdap.org (or IANA bootstrap files); for precision hit the owning RIR's RDAP directly. Some registries still redact registrant PII post-GDPR — pivot on org handle / nameservers / netblock, same as classic whois.

### TLD / ccTLD brand-estate sweep
*Same brand, other TLD: `acme.co.uk`, `acme.us`, `acme.io`. Cross the registrable brand label against the TLD/public-suffix space, resolve the candidates, then **ownership-gate** every hit before it is allowed anywhere near scope. The single most abused assumption here is `same name = same owner` — it usually isn't.*
- **Install:** `dnsx/tlsx via pdtm (already installed); optional purpose-built generators: \`pipx install dnstwist\`, \`go install github.com/projectdiscovery/tldfinder/cmd/tldfinder@latest\``
```bash
# 1) GENERATE candidates: brand label × TLD space (no target traffic — string work only)
BRAND=acme                         # the registrable label ONLY, no TLD
curl -s https://data.iana.org/TLD/tlds-alpha-by-domain.txt | grep -v '^#' | tr 'A-Z' 'a-z' > tlds.txt   # all single-label TLDs (uk, us, de, io, ...)
# second-level public suffixes (co.uk, com.au, com.br) come from the Public Suffix List:
curl -s https://publicsuffix.org/list/public_suffix_list.dat | sed '/===BEGIN PRIVATE DOMAINS===/q' | grep -vE '^(//|$|\*|!)' > suffixes.txt   # ICANN section ONLY (drops github.io/herokuapp.com/... private suffixes)
while read -r sfx; do printf '%s.%s\n' "$BRAND" "$sfx"; done < <(cat tlds.txt suffixes.txt | sort -u) > tld_candidates.txt
# (purpose-built alternative — generates+checks registered TLD variants; verify flags on your build:)
# dnstwist --tld tlds.txt --registered --format list "$BRAND.com"        # (verify)
# tldfinder -d "$BRAND" -dm tld -silent                                   # (verify)

# 2) RESOLVE candidates — resolver traffic (NOT the target), rate-capped; keep only ones that exist
dnsx -l tld_candidates.txt -a -nc -silent -rl 150 | anew tld_live.txt   # bare resolving names (NO -resp: keeps $d clean for the URLs below)

# 3) OWNERSHIP GATE — rule-of-three, PASSIVE-first. A resolving candidate is a LEAD, never a probe target.
while read -r d _; do                              # '_' swallows any extra column; $d is the bare name
  rdap=$(curl -s "https://rdap.org/domain/$d" | jq -r '[.entities[]?.vcardArray[1][]?|select(.[0]=="org")|.[3]]|first // "-"' 2>/dev/null)
  cn=$(curl -s "https://crt.sh/?q=$d&output=json" | jq -r '[.[].common_name,.[].name_value]|flatten|unique|join(";")' 2>/dev/null | cut -c1-120)
  printf '%s\tRDAP-org:%s\tCT-subject:%s\n' "$d" "${rdap:--}" "${cn:--}"
  sleep 2                                          # crt.sh/rdap.org are shared free services — be polite
done < tld_live.txt | tee tld_ownership.tsv
# (c) DEFINITIVE org attribution = the cert SUBJECT-O, but that is an ACTIVE TLS touch — run it on ONE hand-vetted scope-candidate
#     ONLY (NEVER across tld_live.txt — that would TLS-probe unowned third parties), operator-fired:
# CAND=one-candidate.tld; printf '%s\n' "$CAND" | tlsx -so -cn -san -j -silent -c 1 -delay 100ms -timeout 5 | jq -r '[.host,(.subject_org[]?//"-")]|@tsv'
```
**Flags:**
- IANA `tlds-alpha-by-domain.txt` — the authoritative single-label TLD list (daily-updated); the ground truth for `brand.TLD`
- Public Suffix List `public_suffix_list.dat` — the only correct source for second-level suffixes (`co.uk`); `sed '/===BEGIN PRIVATE DOMAINS===/q'` keeps the ICANN section (else `brand.github.io`/`brand.herokuapp.com` flood in), then `grep -vE` strips comment/blank/wildcard/exception lines
- dnsx `-a -nc -rl 150` — A-record resolve emitting the **bare** resolving name (no `-resp`, so `$d` stays a clean hostname for the RDAP/crt.sh URLs; `-nc` drops color codes), rate-capped (dnsx `-rl` defaults to disabled — always set it)
- dnstwist `--tld <file> --registered` — permute only the TLD, keep only registered hits (purpose-built; `(verify)` flags per your build)
- tldfinder `-dm tld` — ProjectDiscovery TLD-discovery mode for a brand/root (`(verify)`)
**Notes:** Steps 1–2 are **passive to the target** (string generation + recursive-resolver DNS). The ownership gate is the Floor-critical part: `acme.us` is frequently an **unrelated company** — crawling or scanning it would be unauthorized access to a stranger's asset. Confirm ownership by **rule-of-three** (RDAP/registrant org ∧ cert subject CN/SAN ∧ ASN/hosting/content all agree it's the client) using **passive** sources first (RDAP org + crt.sh cert subject/SAN — note shared-CA certs carry no org signal, so definitive Subject-O needs the one active `tlsx -so` read); reserve that active cert read for a single, bounded, operator-fired connection on ONE genuine scope-candidate, never across the resolved list. **Owned ≠ in-scope:** a confirmed-client TLD variant enters the asset graph, but it is tested only if the program authorizes it. Confirmed-owned **and** in-scope → it re-enters this P1 loop as a new apex (→ P2 subdomains) and, if it has a login, [AUTH-CRAWL.md](AUTH-CRAWL.md) A9. Record each with TENTATIVE/FIRM/CONFIRMED confidence (per osint-methodology).

**Chaining.** P1 is a recursive loop, not a line. (1) SEED IDENTITY: `whois -H` (or the structured `rdap.org/domain/`) the seed domain(s) + `crt.sh ?q=<org>` + `amass intel -d -whois` + `whoxy reverse=whois` establish the legal org name(s), registrant email(s) and sibling apex domains. (2) ORG->ASN/CIDR: feed every org name to `asnmap -org` (emits CIDRs directly), `amass intel -org`, `metabigor net --org`, and the `bgp.he.net` search page; union the ranges/ASNs and CONFIRM each on bgp.he.net/RADb whois (or `rdap.org/autnum/`) before trusting it (org-name matching over-claims). (3) ASN->CIDR: `asnmap -a <ASNs>` + `whois -h whois.radb.net -i origin ASxx` + `metabigor net --asn` + `amass intel -asn` -> prefix set. (4) NORMALIZE+SCOPE: `mapcidr -aggregate` to minimize, then `mapcidr -mi in_scope -fi out_of_scope` to HARD-clip to the engagement CIDRs. (5) CIDR->IDENTITY RECOVERY: `mapcidr` expand (-skip-base -skip-broadcast) | `dnsx -ptr -asn -rl 150` for PTR hostnames | `tlsx -sa -san -cn -so` for cert SANs + Subject-Org on each live IP; `shodan org:/net:/ssl.cert.subject.O`, `censys parsed.subject.organization`, `netlas -d cert/whois-ip` add passive host+cert hits. (6) LOOP: every new apex domain -> back to `crt.sh %25.<domain>` for subs and to `whoxy history=`->reverse-WHOIS for more apexes; every new cert Subject-O -> back to step 2; every new registrant email -> `whoxy reverse=whois&email=`. Pipe each pass through `anew` so only net-new assets re-enter the loop. HANDOFF: the deduped apex-domain list seeds P2 (subdomain enumeration) and the live CIDR/host list (via `dnsx`/`mapcidr`) seeds httpx/port-scan in later phases. Glue is anew (dedupe), dnsx (resolve/PTR/ASN-annotate), tlsx (cert->hostname). Record every asset with confidence (TENTATIVE/FIRM/CONFIRMED) and rule-of-three before scoping, per osint-methodology.

**One-shot (phase):**
```bash
ORG="Example Corporation"   # asnmap needs PDCP_API_KEY in env
# 1) org IP space, clipped HARD to the engagement scope (-mi keeps only ranges intersecting in_scope_cidrs.txt)
asnmap -org "$ORG" -silent | mapcidr -aggregate -silent | mapcidr -mi in_scope_cidrs.txt -silent | tee owned_cidrs.txt | mapcidr -skip-base -skip-broadcast -silent > owned_ips.txt
# 2) PTR + ASN for every owned IP (resolver traffic, rate-capped)
dnsx -l owned_ips.txt -ptr -resp-only -asn -silent -rl 150 | anew ptr_hosts.txt
# 3) cert identities from the owned IPs — raw TLS to the target (NOT visible in Burp; log it). SAN/CN/org are P1 leads, never probe targets
mapcidr -cl owned_cidrs.txt -skip-base -skip-broadcast -silent | tlsx -p 443,8443 -san -cn -so -j -silent -c 150 -delay 50ms -timeout 5 | jq -r '.subject_an[]?, (.subject_cn // empty), .subject_org[]?' | sort -u | anew cert_identities.txt
# 4) once a new apex passes rule-of-three, append it to new_apexes.txt; CT-mine its subdomains (feeds P2)
while read -r apex; do
  curl -s "https://crt.sh/?q=%25.${apex}&output=json&deduplicate=Y" | jq -r '.[] | (.name_value, .common_name)' | tr 'A-Z' 'a-z' | sed 's/^\*\.//'
  sleep 2   # crt.sh is a shared free service — be polite
done < new_apexes.txt | sort -u | anew subs_ct.txt
```

---

## P2 · Passive subdomain enumeration (OSINT sources)

Enumerate subdomains of the in-scope root(s) from passive OSINT sources at maximum breadth — certificate transparency, passive DNS, archive/URL corpora, code-search (GitHub/GitLab), and ProjectDiscovery's internet-wide dataset — with NO DNS brute force and NO active probing of the target. Output is one unioned, deduped subdomain list (subs.txt) handed to P3 (resolution + live-host). Everything here is desk-reference text the operator runs later, under scope, behind a proxy, firing the commands themselves; aggressive concurrency always pairs with a rate-limit/politeness flag and OSINT fetches route through the proxy where the tool supports it (Floor: proxy always on, no DoS/resource exhaustion).

> **⚠ Floor caveats for this phase**  
> - cero (-c/-t): NOT passive — opens live TLS handshakes against the target. Excluded from the passive union and deferred to P3 under scope, run against resolved in-scope hosts only, with modest -c 200/-t 5 (made safe).
> - bbot -rf passive (+ added -ef active): safety-critical — the subdomain-enum preset includes active modules, so a mis-set/omitted flag silently runs active modules against the target. Pinned with both require-passive and exclude-active, and flagged to verify on the installed build.
> - subfinder -all + -rl 50 / -rls per-provider: broad passive breadth kept polite with a global rate limit and per-provider caps (companion present).
> - subfinder -nW/-active (+ -oI): adds DNS resolution via public resolvers (not direct target contact) — borderline-active; noted as better deferred to P3 (dnsx).
> - findomain --threads: removed from the passive command (only affects active -r/-i resolution); --source-budget/--source-timeout kept as the politeness levers.
> - gau --threads 10: paired with --timeout 60 / --retries 3 (hits archives, not the target).
> - P3 handoff dnsx -rl 150 / httpx -rl 150 / cero -c 200 -t 5: active against the target — run under scope, rate-limited, behind the proxy (not part of passive P2).

### `subfinder`
*Primary passive aggregator — fans a single domain out across ~40 OSINT sources (CT logs, passive DNS, threat-intel, search). The widest-breadth single tool; -all + provider keys is the backbone of P2.*
- **Install:** `go install -v github.com/projectdiscovery/subfinder/v2/cmd/subfinder@latest`
```bash
subfinder -d target.com -all -recursive -pc ~/.config/subfinder/provider-config.yaml -rL ~/.config/resolvers.txt -oJ -cs -o subfinder.jsonl -rl 50 -rls "shodan=1/s,securitytrails=1/s" -rsr 0 -timeout 30 -max-time 20 -proxy http://127.0.0.1:8080 -v   # passive-max; append -nW (and -oI for the IP) to keep/annotate only names that resolve (uses -rL resolvers + -t 10)
```
**Flags:**
- -all — query EVERY available passive source (max breadth; slower)
- -recursive — use only sources that recurse into deeper nested subdomains
- -d / -dL — target domain / file of domains
- -pc / -provider-config provider-config.yaml — load API keys; this is what unlocks the high-volume/paid sources (see notes)
- -oJ (-json) — JSONL output (REQUIRED for -cs)
- -cs (-collect-sources) — annotate each result with which source(s) found it (provenance); only valid with -json
- -o — write results to file
- -rl (-rate-limit) — global max HTTP req/s (politeness / Floor no-DoS); -rls — per-provider limits in key=value form, e.g. "shodan=15/s" (short spelling only; there is no -rate-limits long form)
- -rsr (-response-size-read) — max source response body read, bytes; -rsr 0 = unlimited (MAXIMAL: avoids truncating large CT/passive-DNS responses)
- -timeout — per-request seconds (def 30); -max-time — overall minutes cap (def 10; raise for -all)
- -r — comma-separated resolvers; -rL (-rlist) — resolver file (only used with -nW/-active)
- -nW (-active) — keep only subdomains that actually resolve (adds DNS lookups via resolvers; needs -r/-rL + -t); -oI (-ip) — append the resolved IP (only with -active)
- -t — resolver concurrency, ONLY honored with -active (def 10)
- -proxy — route source HTTP through an upstream proxy (Floor: proxy always on)
- -ls (-list-sources) — list all sources (use with -oJ for JSON); -s — use only these; -es — exclude these
- -mr (-max-results) — cap results per source (0 = unlimited)
- -v — verbose (per-source errors); -silent — only subdomains to stdout; -nc — no color
- -duc (-disable-update-check) — skip the auto update check (stable output in scripts)
**Notes:** Provider keys live in ~/.config/subfinder/provider-config.yaml (or -pc / $SUBFINDER_PROVIDER_CONFIG). Highest-yield keyed sources to fill in: virustotal, securitytrails, censys (id:secret), shodan, github, chaos, bevigil, binaryedge, fullhunt, intelx (host:apikey), passivetotal (email:password), fofa, quake, zoomeyeapi (host:key), c99, dnsdb, hunter, whoisxmlapi, builtwith, facebook (APP_ID:APP_SECRET), redhuntlabs (endpoint:token). Single-value keys take a YAML list (rotate multiple keys per source); colon-pair sources: censys/passivetotal/fofa/intelx/quake/zoomeyeapi/facebook/redhuntlabs. gitlab/leakix/netlas are valid subfinder sources but weren't in the fetched doc — run `subfinder -ls` on the installed build for the authoritative source+key-name list. Resolvers for -nW: use a vetted live-resolver file (e.g. trickest/resolvers) not 8.8.8.8 alone. -nW does DNS resolution via public resolvers (not direct target contact) — borderline-active; prefer to defer resolution to P3 (dnsx).

### `amass enum -passive`
*Second broad aggregator with a partly different source set + a persistent graph DB. Operator explicitly wants it alongside subfinder; run it for the delta it finds that subfinder misses, and keep the graph for correlation.*
- **Install:** `go install -v github.com/owasp-amass/amass/v4/...@master   # graph export: also `go install github.com/owasp-amass/oam-tools/...@master``
```bash
amass enum -passive -d target.com -df roots.txt -config ~/.config/amass/config.yaml -dir ./amass-graph -o amass_passive.txt -oA amass_all -timeout 30 -v -nocolor   # v4: text names land in amass_passive.txt; to query the graph / get JSON use the oam-tools helper `oam_subs -d target.com -names -dir ./amass-graph` — the v3 `amass db -json` subcommand is GONE in v4
```
**Flags:**
- -passive — data-source-only; no brute force, no DNS resolution, no target contact
- -d / -df — domains CSV (repeatable) / file of root domains
- -config — YAML holding data-source API keys (references datasources.yaml in v4)
- -dir — graph-DB directory; persists results for later oam-tools queries
- -o — text output file; -oA — path prefix writing all output file types
- -include / -exclude — data-source names to include / drop (CSV); -if / -ef — same from a file
- -timeout — MINUTES to run the enumeration
- -r — untrusted resolver IPs (repeatable); -rf — resolver file (relevant with -active/-brute, not passive)
- -v — status/debug output; -nocolor — strip ANSI; -silent (global) — disable ALL output (do NOT use when piping results)
**Notes:** Amass v4 moved config to ~/.config/amass/config.yaml (+ datasources.yaml). CORRECTION: the v3 `db` subcommand was dropped in v4 — the draft's `amass db -dir ... -names -json` will not run on a v4 build. Use the standalone oam-tools (`oam_subs`, installed separately: `go install github.com/owasp-amass/oam-tools/...@master`) to read/export the graph, or just consume the -o/-oA text outputs. `amass enum` has no documented -json flag in v4 either. `amass intel -org <Name>` / `-asn` / `-whois -d <domain>` DOES still exist in v4 and is the estate-discovery sibling (P1 territory), not this phase. Passive mode never touches the target, so it is Floor-safe; the only limits that matter are source API rate limits set in config.

### `assetfinder`
*Fast, zero-config supplementary source (crt.sh, certspotter, hackertarget, wayback, facebook, virustotal, findsubdomains). Cheap breadth to union in; catches a few sources the big two skip.*
- **Install:** `go install github.com/tomnomnom/assetfinder@latest`
```bash
VT_API_KEY=... FB_APP_ID=... FB_APP_SECRET=... assetfinder --subs-only target.com | anew -q subs.txt
```
**Flags:**
- --subs-only — print only subdomains of the target (drop unrelated assets); the only real flag
**Notes:** No rate/output/source/proxy flags exist (source selection is a project TODO). API keys come purely from env vars: VT_API_KEY (VirusTotal), FB_APP_ID + FB_APP_SECRET (Facebook CT), SPYSE_API_TOKEN (findsubdomains — Spyse service is now defunct, so this key is effectively dead). Setting the live ones widens its sources. Pipe straight into anew.

### `findomain`
*Rust aggregator, very fast, with its own OSINT source mix; good independent corpus to union. Passive when you stay off --resolved.*
- **Install:** `download static binary from github.com/Findomain/Findomain/releases (or: cargo install findomain)`
```bash
findomain -t target.com --external-subdomains -u findomain_subs.txt --source-budget 300 --archive-budget 30 --source-timeout 30 -q
```
**Flags:**
- -t — single target domain; -f — file of domains
- --external-subdomains — ALSO shell out to amass + subfinder for external subdomains (max breadth; requires both installed — note it re-runs tools you already run standalone in the oneshot)
- -u (--unique-output) <file> — write all results to ONE named file (conflicts with -o on older builds — don't combine)
- -o (--output) — write a target.txt auto-named per target (no filename arg)
- --exclude-sources <list> — drop slow/noisy sources (e.g. wayback,commoncrawl)
- --import-subdomains <files...> — fold other tools' lists through findomain's own pipeline
- --source-timeout — per-request secs (def 30); --source-budget — whole-run secs (def 300, 0=unlimited); --archive-budget — combined archive-source secs (def 20)
- --threads — DNS resolver concurrency (ONLY matters with -r/-i; a no-op in pure-passive)
- -r (--resolved) — resolve discovered names; -i (--ip) — show IPs; -q (--quiet) — quiet (list only)
- -m — monitoring mode (continuous; cron/watch use)
**Notes:** -r/-i cross into active DNS against the target — omit them in pure-passive P2, add under scope in P3. Dropped the draft's --threads 100 from the command: it only affects -r/-i resolution and is a no-op (and a needless aggression signal) in passive mode. API tokens read from config (findomain.toml; JSON/INI/YAML also accepted) with the three budget keys mirrored as source_timeout/source_budget/archive_budget — keyed sources include VirusTotal, SecurityTrails, Censys, Facebook CT, C99; confirm exact env-var/token names against docs/INSTALLATION.md#access-tokens-configuration on your build.

### `chaos`
*Query ProjectDiscovery's pre-computed internet-wide subdomain dataset — instant, massive breadth for domains it covers, no live source polling.*
- **Install:** `go install -v github.com/projectdiscovery/chaos-client/cmd/chaos@latest`
```bash
chaos -d target.com -key "$PDCP_API_KEY" -json -o chaos.jsonl -v   # list form for the union: chaos -d target.com -silent | anew -q subs.txt ; chaos -d target.com -count for dataset size
```
**Flags:**
- -d — domain; -dL — file of domains
- -key — PDCP API key (or export PDCP_API_KEY)
- -json — JSON output; -o — output file; -silent — only subdomains; -count — show dataset size for the domain; -v — verbose
**Notes:** Env var is PDCP_API_KEY (the older CHAOS_KEY / CHAOS_API_KEY naming is deprecated but still seen in legacy scripts against the raw dns.projectdiscovery.io endpoint). Free key at cloud.projectdiscovery.io; rate-limited ~60 req/min/IP. Dataset coverage is broad but finite — a -count of 0 means not-indexed, not that there are no subdomains; always union with the live sources.

### `github-subdomains`
*Code-search source — mines GitHub (code, commits, issues) for the root domain, surfacing internal/dev/staging hostnames hardcoded in repos that NO DNS/CT source will ever show. Highest-signal unique source in P2.*
- **Install:** `go install github.com/gwen001/github-subdomains@latest`
```bash
github-subdomains -d target.com -t ~/.tokens -e -raw -o github_subs.txt
```
**Flags:**
- -d — root domain to search (required)
- -t — GitHub token: single, comma-list, or a .tokens file (one PAT/line); falls back to $GITHUB_TOKEN
- -e — extended mode (also catches <dummy>example.<tld> forms)
- -raw — raw output; -o — output file (default <domain>.txt)
- -k — exit as soon as every token is rate-limited (omit for long runs — tokens auto re-enable after ~1 min)
- -v — verbose
**Notes:** Needs >=1 GitHub Personal Access Token (classic, no scopes needed for public code search). Supply SEVERAL tokens in ~/.tokens to dodge the strict code-search rate limit — the tool rotates and benches a limited token ~60s. Tokens are reported/handled as secrets; never commit ~/.tokens. This is passive to the TARGET (it hits GitHub, not the target).

### `gitlab-subdomains`
*GitLab counterpart to github-subdomains — same code-mining idea against GitLab-hosted projects; different corpus, worth running whenever the target or its vendors use GitLab.*
- **Install:** `go install github.com/gwen001/gitlab-subdomains@latest`
```bash
gitlab-subdomains -d target.com -t "$GITLAB_TOKEN" -e | anew -q gitlab_subs.txt
```
**Flags:**
- -d — root domain (required)
- -t — GitLab token: single, comma-list, or .tokens file; falls back to $GITLAB_TOKEN
- -e — extended mode (dummy.example.tld forms)
- -k — disable token-rotation-after-rate-limit (tokens otherwise benched ~1 min); -debug — debug output
**Notes:** Needs a GitLab PAT (read_api). CONFIRMED against the README usage block: the only documented flags are -d, -t, -e, -debug (and -k in prose) — there is NO -o or -raw flag, so take results from stdout and pipe to anew as shown. Passive to the target.

### `gau`
*Primary archive source — pulls every historical URL for the domain from Wayback/CommonCrawl/OTX/urlscan; with --subs it yields subdomains buried in archived URLs that no CT/DNS source retains. Also seeds P5 URL work.*
- **Install:** `go install github.com/lc/gau/v2/cmd/gau@latest`
```bash
gau target.com --subs --providers wayback,commoncrawl,otx,urlscan --threads 10 --retries 3 --timeout 60 --json --o gau.json --proxy http://127.0.0.1:8080   # subdomain extraction: gau target.com --subs --threads 10 | unfurl -u domains | grep -E '\.target\.com$' | anew -q subs.txt
```
**Flags:**
- --subs — include subdomains of the target (essential for P2)
- --providers wayback,commoncrawl,otx,urlscan — use ALL four archive back-ends
- --threads — worker count; --retries — HTTP retries; --timeout — per-request secs (politeness lever)
- --json / --o <file> — JSON output / output file (note: it is --o, there is no --output)
- --fc / --mc — filter-out / match status codes; --mt — MATCH MIME types; --ft — FILTER-OUT MIME types; --blacklist — skip extensions; --fp — collapse duplicate param variants; --from / --to YYYYMM — date-range the archive pull
- --proxy — route through http://socks5 proxy (Floor: proxy on); --verbose — verbose
**Notes:** gau emits URLs, not hostnames — pipe through `unfurl -u domains` (or `cut -d/ -f3`), then grep to the in-scope root to strip third-party/out-of-scope hosts the archives mixed in. Archives are huge and noisy; the status-code/MIME filters and date range keep a run bounded. Config path is documented inconsistently ($HOME/.gau.toml vs $HOME/config.toml) — set --config explicitly to avoid ambiguity. Passive to the target (queries archives). gauplus is a faster fork if available.

### `cero`
*Cert-scrape source — connects to a host's TLS port and harvests the SAN/CN names from the presented certificate, surfacing sibling hostnames not in public CT logs (internal CAs, recently issued, private certs).*
- **Install:** `go install github.com/glebarez/cero@latest`
```bash
cat live_hosts.txt | cero -d -p 443,4443,8443,10443 -c 200 -t 5 | anew -q cero_subs.txt   # P3 ONLY — feed resolved in-scope hosts, never the raw passive list
```
**Flags:**
- -d — output only clean domain names (strip IPs, wildcard entries, gibberish)
- -p — TLS ports to try when the host names none, comma-list (def 443)
- -c — concurrency (def 100)
- -t — TLS handshake timeout secs (def 4)
- -v — verbose: `addr -- [names]`, errors to stderr
- input — domains/IPs/CIDRs as args or on stdin
**Notes:** IMPORTANT: cero is NOT passive — it performs live TLS handshakes against each host, so it touches the target. Keep it OUT of the pure-passive union and run it in P3 AFTER you have resolved in-scope hosts/IPs, under scope, with modest -c and a sane -t so it can't hammer the surface (Floor: no resource exhaustion). Feed it resolved hosts or in-scope CIDRs only.

### `crt.sh (curl + jq) + certspotter fallback`
*Free, key-less certificate-transparency source. Fast baseline every run should include; often returns names the Go tools' CT back-ends miss. certspotter is the keyless fallback when crt.sh is down.*
- **Install:** `no install (curl + jq)`
```bash
curl -s "https://crt.sh/?q=%25.target.com&output=json" | jq -r '.[].name_value' | sed 's/^\*\.//' | sort -u | anew -q subs.txt   # fallback when crt.sh 5xx/times out: curl -s "https://api.certspotter.com/v1/issuances?domain=target.com&include_subdomains=true&expand=dns_names" | jq -r '.[].dns_names[]' | sed 's/^\*\.//' | anew -q subs.txt
```
**Flags:**
- q=%25.target.com — %25 is URL-encoded %, i.e. wildcard match on the domain
- output=json — machine-readable; jq .name_value pulls cert names (may contain newlines/wildcards — sed strips the leading *.)
- certspotter: include_subdomains=true + expand=dns_names — return all SAN names for every issuance (keyless tier is rate-limited; a free API token raises the cap)
**Notes:** crt.sh is intermittently slow/5xx — retry, or fall back to the certspotter API (shown) or the crt.sh Postgres interface. Both are passive. Also feeds P1 estate work (CT timestamp correlation).

### `anew`
*The union/dedup backbone of P2 — appends only lines not already in the target file and echoes just the new ones, so every source pipes into one growing subs.txt and you can see each source's unique contribution.*
- **Install:** `go install github.com/tomnomnom/anew@latest`
```bash
'<any source>' | anew -q subs.txt   # -q suppresses the echo when you only want the file updated
```
**Flags:**
- -q — quiet: update the file but don't echo new lines (use for the batch union; drop -q to watch per-source yield)
- -d — dedupe stdin only (no file); -t — trim whitespace
**Notes:** Idempotent and order-preserving — re-running the whole pipeline only adds genuinely new names, which is exactly what the P2->P3 handoff and continuous-monitoring (diff for new subdomains) rely on.

### `theHarvester`
*Multi-source OSINT aggregator (subdomains + emails + hosts) with a source set partly disjoint from subfinder/amass; cheap extra breadth and dual-use for the P1/P9 email/people surface.*
- **Install:** `pipx install theHarvester   (or git clone github.com/laramies/theHarvester)`
```bash
theHarvester -d target.com -b baidu,bevigil,brave,bufferoverun,certspotter,crtsh,dnsdumpster,duckduckgo,fullhunt,hackertarget,hudsonrock,leakix,netlas,otx,rapiddns,subdomaincenter,subdomainfinderc99,urlscan,virustotal,waybackarchive -f harvester   # add -l 0 for no per-source result cap (MAXIMAL breadth)
```
**Flags:**
- -d — target domain; -b — comma-list of sources (or 'all')
- -f NAME — write results to NAME.json, NAME.jsonl and NAME.xml (NOT HTML — the draft's 'HTML' was wrong)
- -l — per-source result cap; -l 0 = no cap (follow all pages = max breadth)
- -b all — every cataloged P0 passive source (noisier, some need keys); P1/P2-tier sources must be named explicitly
- -s / --shodan — Shodan host enrichment; -n / -r — reverse-DNS / resolve (ACTIVE, P1 — omit in passive P2)
**Notes:** CORRECTION: the draft's -b list contained source names not in the current catalog — removed `anubis`, `bing`, `threatminer` (no longer valid) and substituted verified current passive sources (bevigil, dnsdumpster, fullhunt, hudsonrock, leakix, netlas, subdomainfinderc99, waybackarchive, brave, bufferoverun, …). `-S` (start offset) is not in the current flag set — verify on your build before using. Keyed sources (securityTrails, shodan, hunter, intelx, github-code, censys, fullhunt, bevigil, netlas, virustotal, etc.) read from ~/.theHarvester/api-keys.yaml — fill it to widen coverage. Passive to the target. Source names DRIFT between releases — always reconcile against `theHarvester -h` on the installed build.

### `bbot`
*Recursive OSINT framework; its subdomain-enum preset restricted to passive modules aggregates dozens of sources AND auto-recurses newly found names back through them, typically beating any single tool on breadth.*
- **Install:** `pipx install bbot`
```bash
bbot -t target.com -p subdomain-enum -rf passive -ef active -o ./bbot -om txt,json,csv -y   # txt,json,csv are DEFAULT output modules (so -om is optional). VERIFY -p/-rf on your build before trusting the passive restriction.
```
**Flags:**
- -t — target(s); -p subdomain-enum — the subdomain-enumeration preset
- -rf (--require-flags) passive — run ONLY modules carrying the passive flag (no target contact); -ef (--exclude-flags) active — belt-and-braces exclude any active-flagged module
- -f (--flags) — enable modules by flag; -m (--modules) — enable individual modules
- -o — output directory; -om (--output-modules) txt,json,csv — output formats (these three are enabled by default; -eom removes defaults)
- -y (--yes) — skip the scan-confirmation prompt (present in CLI help on recent builds — verify)
**Notes:** bbot uses -f/-rf/-ef flag-selectors AND -p presets; the subdomain-enum preset itself pulls in active modules (DNS resolution), so -rf passive + -ef active are BOTH needed to hold it to passive here. A mis-set flag silently enables active modules against the target — confirm `-p subdomain-enum`, `-rf passive` and `-ef active` against the installed version. Reads API keys from its own config (~/.config/bbot). Its active DNS-brute/httpx modules belong in P3+, under scope. Heavy dependency footprint — pipx-isolate it.

**Chaining.** UNION: every passive source pipes through `anew -q subs.txt` so P2 produces ONE deduped corpus (see oneshot). amass is unioned from its -o file, NOT piped through -silent (that flag disables output and empties the pipe). In-scope hygiene: gau/theHarvester/archives return third-party hosts — always `unfurl -u domains` (or cut -d/ -f3) then `grep -E '\.target\.com$'` before anew, and confirm the root against the engagement scope list. Operator-asked extras are satisfied: subfinder -all + -pc provider-config + -rL resolvers (+ -nW to validate), amass enum -passive, assetfinder --subs-only, and the provider-key config + anew union are all documented above. Proxy-on (Floor rule 7): subfinder -proxy and gau --proxy route OSINT fetches through Burp; amass proxy is set in config; the rest hit third parties only.

AMASS GRAPH EXPORT (v4): the v3 `amass db -json` command is removed — query the persisted ./amass-graph with the standalone oam-tools binary `oam_subs -d target.com -names -dir ./amass-graph` (install oam-tools separately), or just consume amass_passive.txt / amass_all.* .

HANDOFF TO P3 (resolution + live-host): subs.txt -> `dnsx -l subs.txt -a -aaaa -cname -resp -silent -r resolvers.txt -rl 150 -o resolved.txt` (resolve + grab CNAMEs; CNAMEs feed the subdomain-takeover card) -> live-host probe `httpx -l resolved_hosts.txt -sc -title -td -json -rl 150 -o live.jsonl`. Only AFTER resolution does cero run — `cat live_hosts.txt | cero -d -p 443,4443,8443,10443 -c 200 -t 5` — to cert-scrape resolved in-scope hosts for a second permutation round. The CNAME column from dnsx auto-routes dangling records (s3/github.io/herokudns/azurewebsites/vercel-dns/fastly) to the subdomain-takeover workflow. Re-running the whole P2 oneshot on a cron and diffing subs.txt via anew is the new-subdomain change-watch.

Floor note threaded throughout: every concurrency flag (subfinder -rl/-t, gau --threads, cero -c, dnsx/httpx -rl) is paired with a rate-limit/timeout companion; passive sources never touch the target, the one tool that does (cero) is explicitly deferred to P3 under scope, and bbot is pinned to passive modules with both -rf passive and -ef active.

**One-shot (phase):**
```bash
d=target.com
# --- pure-passive union (every source appends only NEW lines via anew) ---
subfinder -d "$d" -all -recursive -pc ~/.config/subfinder/provider-config.yaml -silent | anew -q subs.txt
# amass: write to a file and union it — do NOT rely on piping through -silent (that flag suppresses output and can empty the pipe)
amass enum -passive -d "$d" -config ~/.config/amass/config.yaml -o amass_passive.txt 2>/dev/null; anew -q subs.txt < amass_passive.txt
assetfinder --subs-only "$d" | anew -q subs.txt
findomain -t "$d" --external-subdomains -q | anew -q subs.txt
chaos -d "$d" -key "$PDCP_API_KEY" -silent | anew -q subs.txt
github-subdomains -d "$d" -t ~/.tokens -raw | anew -q subs.txt
gitlab-subdomains -d "$d" -t "$GITLAB_TOKEN" | anew -q subs.txt
gau "$d" --subs --threads 10 | unfurl -u domains | grep -E "\.${d//./\\.}$" | anew -q subs.txt
curl -s "https://crt.sh/?q=%25.$d&output=json" | jq -r '.[].name_value' | sed 's/^\*\.//' | anew -q subs.txt
# subs.txt is now the deduped passive corpus -> feed P3: dnsx (resolve) -> httpx (live) -> cero (cert-scrape on resolved hosts)
```

---

## P3 · Active subdomain discovery — zone transfer, permutation, brute force

Active discovery against in-scope zones only: (1) attempt DNS zone transfer (AXFR) against every authoritative NS (primary, secondaries, parent-zone delegation NS), (2) build a vetted resolver list and run resolver-backed DNS brute force with clean wildcard filtering and trusted-resolver re-validation, (3) generate a second round of permutations/alterations from known-good subdomains and resolve them, then enrich DNS metadata + probe liveness. All commands are reference text the operator runs LATER, under scope, with the proxy on, firing requests themselves. DNS brute/permutation traffic hits recursive resolvers (not the target) but is still kept polite; vhost/CORS fuzzing hits the in-scope web server directly and MUST carry a rate cap. No DoS, no resource exhaustion — every high-concurrency flag is paired with a rate/politeness companion and a scope caveat. CRITICAL distinction confirmed this pass: massdns -s, shuffledns -t, dnsrecon --threads and gotator -t are CONCURRENCY, not QPS; only puredns -l / --rate-limit-trusted, dnsx -rl, ffuf -rate and gobuster --delay are true rate brakes — and dnsx -rl defaults to DISABLED (-1).

> **⚠ Floor caveats for this phase**  
> - ffuf vhost + CORS modes hit the IN-SCOPE WEB SERVER directly — authorized hosts only, proxy on, OPERATOR fires. Companion safety: -rate 50 (true QPS cap) + -p 0.1-0.3 (jitter) + -maxtime 1800 already present in both ultimate_cmds. Never remove -rate; the floor forbids availability impact.
> - gobuster vhost mode hits the in-scope web server — companion: --delay 20ms + lowered -t 50 (concurrency). dns mode hits resolvers — companion: --delay 10ms. Authorized hosts only, operator fires.
> - dnsx -rl DEFAULTS TO -1 (DISABLED) — without it dnsx runs unthrottled against resolvers. SET -rl 150 on every dnsx invocation (both resolve and brute). Flagged in the tool entry, goal, gotchas and chaining.
> - massdns has NO QPS limiter and NO wildcard detection — -s (hashmap/concurrency) is the only throttle. Prefer puredns/shuffledns/dnsx (which have real rate caps + wildcard filtering); if running massdns standalone, keep -s modest and resolve in batches to avoid a self-inflicted resolver DoS.
> - shuffledns -t 5000 is CONCURRENCY, not QPS — pair with -mcmd "-i 10" (massdns inter-query interval) and lower -t on shared/fragile infra. Same for dnsrecon --threads and gotator -t (gotator is generation-only, so CPU not network).
> - puredns -l 1500 / --rate-limit-trusted 100 are the real rate brakes — keep them set (0 = unlimited). 1500 QPS is high: it is resolver traffic, not target traffic, but still kept capped per the no-resource-exhaustion rule.
> - alterx -ai (and -aip/-aim/-aiu/-aiw) exfiltrates target subdomain names to a third-party LLM provider — a scope/PII leak. DO NOT USE on real engagements; use -enrich + local wordlists. (Confirmed a real flag, so this is an operational prohibition, not a missing feature.)
> - Permutation explosion (gotator -depth>2 / -numbers, alterx -enrich) can generate millions of names and DoS the resolvers when resolved — estimate first (alterx -es), cap (-limit / -mindup / dnsgen -f), and resolve in rate-limited batches.
> - dig AXFR and all permutation GENERATORS (dnsgen/gotator/alterx/ripgen) are read-only / no-network — no floor concern beyond scope.

### `dig`
*First and cheapest active move: attempt a full zone transfer against EVERY authoritative name server (primary and secondaries, plus parent-zone delegation NS). A single successful AXFR dumps the entire zone — every record — and makes brute force unnecessary.*
- **Install:** `Ships in bind-tools / dnsutils: apt install dnsutils (Debian/Kali) or apk add bind-tools`
```bash
# Enumerate NS, then attempt AXFR against each (incl. secondaries that may be mis-ACL'd):
for ns in $(dig +short NS example.com); do echo "=== AXFR via $ns ==="; dig AXFR example.com @"$ns" +nocmd +noall +answer +onesoa +time=5 +tries=2 +stats; done | tee axfr-example.com.txt
# Also pull parent-zone delegation NS (sometimes lists a stale/internal secondary that still allows AXFR):
dig +short NS example.com @$(dig +short NS com | head -1)
# Find all authoritative servers + spot a lagging secondary (SOA-walk shortcut):
dig +nssearch example.com
# Explicit TCP variant when a UDP probe truncates (AXFR is TCP anyway):
dig AXFR example.com @ns1.example.com +tcp +noall +answer +onesoa
```
**Flags:**
- AXFR — request type: full zone transfer (dumps all records if the NS permits)
- @server — query this specific name server instead of the system resolver (loop it over every NS)
- +short NS example.com — one-per-line list of the zone's name servers, to feed the loop
- +noall +answer — suppress all sections except the ANSWER (clean record list)
- +nocmd — drop the leading version/comment line
- +onesoa — print the trailing SOA only once (an AXFR normally brackets the zone with the SOA twice) — cleaner dedupe of the dump
- +time=5 — per-query timeout in seconds (keeps a refusing NS from hanging)
- +tries=2 — UDP retry count per server before giving up
- +stats — footer shows XFR size/time, confirming a real transfer vs an empty refusal
- +tcp — force TCP (AXFR is TCP anyway; use when a UDP probe truncates)
- +nssearch — find and query all authoritative servers for the SOA (spots a lagging/mis-ACL'd secondary)
**Notes:** AXFR is refused on almost all modern internet-facing DNS (expect REFUSED/Transfer failed) — try every NS anyway, because one mis-configured secondary or internal-facing NS reachable from scope is the whole win. A full dump is read-only / passive-equivalent, no floor concern. If it succeeds, STOP enumerating and harvest the zone; do NOT then also brute force. All flags verified against current bind-tools.

### `dnsrecon`
*Swiss-army active DNS enumerator: one invocation can run standard record enum + AXFR attempt + resolver-backed brute force + SRV + crt.sh + DNSSEC zone-walk, writing all three output formats. The operator explicitly asked for `dnsrecon -a`.*
- **Install:** `apt install dnsrecon` (Kali; current build) or `pipx install git+https://github.com/darkoperator/dnsrecon`. NOTE: plain `pipx install dnsrecon` installs the STALE PyPI 0.10.1 (github.com/cr0hn packaging, 2021) whose flag set differs from below — `dnsrecon --help` on your install is authoritative.
```bash
dnsrecon -d example.com \
  -t std,axfr,brt,srv,crt,zonewalk \
  -D /usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt \
  -n 1.1.1.1 --threads 50 --lifetime 5 --tcp \
  -f \
  -j dnsrecon-example.json -x dnsrecon-example.xml -c dnsrecon-example.csv \
  -v
# Minimal operator-asked form (std enum + AXFR add-on):
dnsrecon -a -d example.com -n 1.1.1.1 -j dnsrecon-axfr.json
```
**Flags:**
- -d example.com — target domain
- -t std,axfr,brt,srv,crt,zonewalk — comma list of enumeration types run in one pass
- -a — add an AXFR zone-transfer attempt on top of standard enumeration (the operator's explicit ask; equivalent to adding axfr to -t)
- -D <dict> — subdomain/hostname dictionary for the brt (brute) type (also the snoop/nsec3 dictionary)
- -n 1.1.1.1 — name server(s), comma-separated; accepts plain IP or tls:// / https:// / quic:// endpoints; falls back to the SOA if omitted
- --threads 50 — CONCURRENCY for reverse/forward/brute/TLD/SRV lookups (default 32) — lower to stay polite (not a QPS cap)
- --lifetime 5 — seconds to wait for a server reply before moving on (default 3.0)
- --tcp — force queries over TCP (useful through some proxies / for large answers)
- -f — filter out brute records that resolve to the detected wildcard IP (kills wildcard noise)
- --iw — keep brute-forcing even when a wildcard record is detected (pair with -f, do not use blindly)
- -j <file> — save results as JSON
- -x <file> — save results as XML
- -c <file> — save results as CSV
- -v — verbose
- -s — add reverse lookup of IPv4 ranges found in the SPF record
- -z — add a DNSSEC NSEC/NSEC3 zone walk
- -b — add Bing scraping
- -y — add Yandex scraping
- -k — add crt.sh enumeration (equivalent to the crt type; passive, no target traffic)
**Notes:** Type values (current darkoperator CLI, verified): std, rvl, brt, srv, axfr, bing, yand, crt, caa, snoop, tld, zonewalk, nsec3. brt REQUIRES -D. Always pair brute with -f to drop wildcard hits. --threads is the politeness lever (concurrency, default 32). crt/-k pulls from crt.sh (passive). Newer builds also carry --ddr (RFC 9462 encrypted-resolver discovery) and --shodan — out of P3 scope. All draft flags verified present; threads default corrected to 32, lifetime default to 3.0.

### `dnsvalidator`
*Build a FRESH, vetted public-resolver list before any brute force. Bad/poisoning resolvers silently corrupt every downstream result, so this runs first and feeds resolvers.txt into puredns/shuffledns/massdns/dnsx.*
- **Install:** `pipx install dnsvalidator  (or: git clone https://github.com/vortexau/dnsvalidator && cd dnsvalidator && python3 setup.py install)`
```bash
dnsvalidator -tL https://public-dns.info/nameservers.txt \
  -threads 20 -timeout 10 \
  -r example.org \
  -o resolvers.txt \
  -v
# Validate an existing/curated list instead of the whole internet:
dnsvalidator -tL trickest-resolvers.txt -threads 20 -o resolvers.txt
```
**Flags:**
- -tL <file|URL> — source list of candidate resolvers to verify (file or URL, e.g. public-dns.info)
- -threads 20 — max concurrent checks (default 5) — keep it modest; the docs warn high counts look like an attack and get ISP-blocked
- -timeout 10 — per-thread timeout in seconds (default 600)
- -r example.org — non-geolocated root domain used for the baseline-comparison query (must resolve consistently everywhere)
- -o resolvers.txt — write the surviving good resolvers here
- -q dnsvalidator — the query label used during validation (default dnsvalidator)
- -t <server> — validate one single resolver (note: single-dash -t, distinct from -tL)
- -e / -eL — exclude a single resolver / a list of resolvers (file or URL)
- --silent — print only good resolvers (two dashes)
- --no-color — strip ANSI colors for clean file output
- -v — verbose
**Notes:** Baseline comparison rejects resolvers that return poisoned/NXDOMAIN-rewriting answers. Separately maintain a tiny TRUSTED list (8.8.8.8, 1.1.1.1) for the validation pass in puredns/shuffledns/dnsx — the big list is for bulk speed, the trusted list confirms hits. A stale resolver list is the #1 cause of false-positive subdomains; regenerate per engagement. Alternative to rebuilding: use the curated trickest/resolvers list and just re-validate it. All flags verified: -r is root domain, -t is single-resolver, -threads default 5, -timeout default 600.

### `puredns`
*massdns front-end that does the thing massdns can't: proper wildcard detection + two-tier resolution (fast bulk resolvers, then re-validate every hit against trusted resolvers). The operator's primary brute/resolve engine with clean wildcard filtering and a real QPS cap.*
- **Install:** `go install github.com/d3mondev/puredns/v2@latest  (needs massdns installed and on PATH or via --bin)`
```bash
# MODE 1 — brute force a wordlist against the zone:
puredns bruteforce /usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt example.com \
  -r resolvers.txt --resolvers-trusted trusted.txt \
  -l 1500 --rate-limit-trusted 100 \
  --wildcard-tests 30 --wildcard-batch 1000000 \
  --write valid.txt --write-massdns massdns.txt \
  --write-wildcards wildcards.txt \
  --bin /usr/local/bin/massdns
# MODE 2 — resolve/clean a candidate list (e.g. permutation output), with wildcard filtering:
cat gen.txt | puredns resolve \
  -r resolvers.txt --resolvers-trusted trusted.txt \
  -l 1500 --rate-limit-trusted 100 \
  --write newly-resolved.txt --write-wildcards wildcards.txt
```
**Flags:**
- bruteforce <wordlist> <domain> — subcommand: generate <word>.<domain> and resolve
- resolve [file] — subcommand: resolve an existing candidate list (or stdin)
- -r, --resolvers resolvers.txt — bulk public resolver list (speed tier)
- --resolvers-trusted trusted.txt — small trusted list that re-validates every hit (kills false positives)
- -l, --rate-limit 1500 — total QPS cap across the bulk resolvers (0 = unlimited; SET IT to stay polite) — the real rate brake
- --rate-limit-trusted 100 — total QPS cap for the trusted-resolver validation pass (default 500)
- --wildcard-tests 30 — probes per candidate parent to map load-balanced wildcard IPs (default 3; raise on heavy-wildcard zones)
- --wildcard-batch 1000000 — names processed per batch to bound memory on huge lists (0 = unlimited)
- --threads 100 — threads used for the wildcard-filtering stage (default 100)
- --write valid.txt — clean, validated, wildcard-free subdomains
- --write-massdns massdns.txt — raw massdns -o Snl output for later re-parsing (CNAME/A chains)
- --write-wildcards wildcards.txt — the wildcard root domains it detected
- --bin /usr/local/bin/massdns — path to massdns if not on PATH
- -d, --domains <file> — load multiple target domains from a file (bruteforce mode)
- -q, --quiet — found-domains-only, for piping
- --skip-wildcard — disable wildcard detection (DANGER; newer builds spell this --skip-wildcard-filter — verify with --help)
**Notes:** The two-tier design is the whole point: never trust a hit from a bulk resolver until a trusted resolver confirms it. -l/--rate-limit is a real QPS limiter (unlike massdns -s) — use it as the politeness brake. REMOVED --write-wildcard-answers: it is NOT a current puredns flag — the README's write set is only --write / --write-massdns / --write-wildcards, and the changelog shows the sibling --write-answers was removed. Wildcard filtering here is why puredns beats raw massdns for bug bounty. --wildcard-tests default is 3 (raise to ~30 on load-balanced zones); --rate-limit-trusted default 500. Feeds valid.txt forward, consumes permutation output in resolve mode.

### `shuffledns`
*ProjectDiscovery massdns wrapper — alternative to puredns, same three jobs (bruteforce / resolve / filter) with its own wildcard engine; slots cleanly into pd-native pipelines (subfinder → shuffledns → dnsx → httpx) and emits ndjson.*
- **Install:** `go install -v github.com/projectdiscovery/shuffledns/v2/cmd/shuffledns@latest`
```bash
# MODE bruteforce — wordlist against the zone, strict wildcard check, gentle massdns:
shuffledns -d example.com \
  -w /usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt \
  -r resolvers.txt -tr trusted.txt \
  -m /usr/local/bin/massdns -mode bruteforce \
  -t 5000 -wt 250 -sw -retries 5 \
  -mcmd "-i 10" \
  -o shuffledns-brute.txt -j -wo wildcards.txt -v
# MODE resolve — clean a candidate/permutation list with wildcard filtering:
shuffledns -d example.com -list gen.txt \
  -r resolvers.txt -tr trusted.txt \
  -m /usr/local/bin/massdns -mode resolve -sw \
  -o resolved.txt -j
```
**Flags:**
- -d, -domain example.com — root domain (REQUIRED for wildcard filtering — repeatable)
- -mode bruteforce|resolve|filter — which job to run (REQUIRED in v2 — select explicitly)
- -w, -wordlist <wordlist> — words to brute (bruteforce mode)
- -list <file> — candidate subdomains to resolve (resolve mode)
- -r, -resolver resolvers.txt — bulk resolver list
- -tr, -trusted-resolver trusted.txt — trusted resolver list for hit validation
- -m, -massdns /usr/local/bin/massdns — path to massdns binary
- -t 5000 — CONCURRENT massdns resolves (default 10000; LOWER to reduce load — the main throttle, NOT a QPS cap)
- -mcmd, -massdns-cmd "-i 10" — pass extra args straight to massdns (here -i 10ms interval = gentler)
- -sw, -strict-wildcard — run wildcard checks on every found subdomain (fewer false positives)
- -wt 250 — concurrent wildcard checks (default 250)
- -retries 5 — DNS retry count (default 5)
- -wo, -wildcard-output wildcards.txt — dump detected wildcard IPs
- -o, -output <file> — output file
- -j, -json — ndjson output (feeds dnsx/jq)
- -ri, -raw-input <file> — validate a raw full massdns output file
- -silent — subdomains only
- -v — verbose
**Notes:** No true QPS flag — -t (concurrency) plus -mcmd "-i <ms>" (massdns inter-query interval) are the politeness levers; lower -t for shared/fragile infra. Wildcard filtering needs -d (the root). Pick puredns OR shuffledns per engagement — running both is redundant; puredns -l gives a cleaner rate cap, shuffledns gives ndjson + tighter PD-tooling integration. All flags verified exactly against the README (defaults: -t 10000, -wt 250, -retries 5).

### `massdns`
*The raw stub-resolver engine underneath puredns/shuffledns — hundreds of thousands of lookups fast. Document it directly for the case where the operator wants full control of record type / output format, or runs it standalone on a pre-built name list.*
- **Install:** `git clone https://github.com/blechschmidt/massdns && cd massdns && make && sudo cp bin/massdns /usr/local/bin/`
```bash
# Build the candidate FQDN list from a wordlist, then resolve A records to simple text:
sed 's/$/.example.com/' /usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt > bf-subdomains.txt
massdns -r resolvers.txt -t A -o Snm \
  -w massdns-A.txt \
  -s 5000 --processes 2 --socket-count 3 \
  -i 500 \
  bf-subdomains.txt
# ndjson variant (richer, for jq/dnsx post-processing):
massdns -r resolvers.txt -t A -o J -w massdns.ndjson -s 5000 bf-subdomains.txt
```
**Flags:**
- -r resolvers.txt — resolver list to spray across
- -t A — record type (A, AAAA, CNAME, NS, …)
- -o Snm — output mode: Simple, +n include answer-section records, +m only records matching the question name (clean sub→IP). Other letters: L=domain list, F=full, B=binary, J=ndjson
- -o J — ndjson output instead (add e to also log terminal query failures)
- -w <file> — write to file instead of stdout (long form --outfile)
- -s 5000 — hashmap size = number of concurrent lookups; THIS is the de-facto rate control — lower it to reduce load (default 10000)
- --processes 2 — number of resolver processes (default 1)
- --socket-count 3 — sockets per process (default 1; throughput)
- -i 500 — ms to wait between repeated resolves of the same name (default 500)
- --retry <rcodes> — DNS response codes that trigger a retry (default: all except NOERROR/NXDOMAIN); exact value syntax is undocumented — confirm with massdns --help before scripting a custom list (verify)
- -q — quiet
- --root — allow running as root without dropping privileges (not recommended)
**Notes:** CRITICAL: massdns has NO wildcard detection and NO real QPS limiter — it will happily firehose. -s (hashmap size) is the only throttle; lower it for politeness. Because it can't filter wildcards, prefer puredns/shuffledns/dnsx for bug-bounty unless you post-process wildcards yourself. The sed line is the standard way to turn a wordlist into FQDNs before feeding it in. -o Snm and the J/e letters verified against the README. Dropped --retry SERVFAIL,REFUSED from the example — the flag exists but its multi-code syntax is not documented; left as a glossary note marked verify.

### `dnsx`
*ProjectDiscovery resolver toolkit — the final resolve/enrich stage in the funnel AND a standalone brute engine with built-in wildcard filtering and a REAL QPS limiter. Resolves permutation output, pulls A/CNAME/NS in one pass (surfacing dangling CNAMEs for the subdomain-takeover phase), and is a lighter, rate-limited alternative to massdns. Was only a one-liner in the draft chaining — promoted to a full entry because it does genuine P3 work.*
- **Install:** `go install -v github.com/projectdiscovery/dnsx/cmd/dnsx@latest  (or apt install dnsx on Kali)`
```bash
# Resolve + enrich a candidate/merged list, rate-limited + wildcard-filtered, then probe liveness:
cat valid.txt newly-resolved.txt | sort -u | dnsx \
  -a -cname -resp \
  -wd example.com -wt 5 \
  -rl 150 -t 100 -retry 2 \
  -o all-resolved.txt -j | httpx -silent -o live.txt
# Standalone brute force (alternative to puredns/massdns), rate-capped:
dnsx -d example.com -w /usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt \
  -r resolvers.txt -wd example.com -rl 150 -o dnsx-brute.txt
```
**Flags:**
- -d, -domain — domains to brute-force (file, comma-separated, or stdin)
- -w, -wordlist — words to brute-force (bruteforce mode; file/comma/stdin)
- -l, -list — subdomains/hosts to resolve (file or stdin)
- -r, -resolver — resolvers to use (file or comma-separated)
- -a / -aaaa / -cname / -ns / -ptr / -txt / -soa — record types to query (A is queried by default)
- -re, -resp — display the DNS response alongside the host
- -ro, -resp-only — display only the DNS response
- -rl, -rate-limit 150 — DNS requests per second; DEFAULT -1 = DISABLED/unthrottled — you MUST set it, this is the politeness brake
- -t, -threads 100 — concurrent threads (default 100; concurrency, not QPS)
- -wd, -wildcard-domain example.com — root domain for wildcard filtering (JSON output recommended with it)
- -wt, -wildcard-threshold 5 — wildcard filter threshold (default 5)
- -rc, -rcode noerror,servfail,refused — filter results by DNS status code
- -retry 2 — DNS attempts (default 2)
- -o, -output — write output to file
- -j, -json — JSONL output
- -silent — results only
- -resume — resume an existing scan
**Notes:** -rl defaults to -1 (DISABLED) — leaving it unset lets dnsx run unthrottled, a floor risk; always set it. -wd wildcard filtering needs the root domain and pairs best with -j. dnsx surfaces dangling CNAMEs → hand straight to the subdomain-takeover phase. Lighter than massdns and has a real QPS cap, but puredns/shuffledns two-tier trusted-resolver validation is stronger for killing false positives — use dnsx for enrich/liveness + rate-limited resolve, puredns for the authoritative brute. All flags verified against the current README.

### `dnsgen`
*Second-round PERMUTATION generator (operator's explicit ask): takes KNOWN resolved subdomains and emits close variants (dev1→dev2, api-staging, prefixes/suffixes) to resolve for ones passive sources missed.*
- **Install:** `pipx install dnsgen`  (PyPI = ProjectAnte 1.0.4). The GitHub repo now redirects to the AlephNullSK "DNSGen 2.0" fork (which adds -o/-v); `dnsgen --help` is authoritative for your build.
```bash
cat known.txt | dnsgen -f -l 6 - | anew gen.txt
# with a custom permutation wordlist and file output:
dnsgen -w /usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt -l 5 known.txt > gen.txt
```
**Flags:**
- - (dash) — read input domains from stdin
- -f, --fast — fast mode: fewer, higher-value permutations (far less output explosion)
- -l, --wordlen 6 — minimum length of words mined from the input (default 6)
- -w, --wordlist <file> — custom permutation wordlist (# lines are comments)
- -o, --output <file> / -v, --verbose — ONLY in the AlephNullSK "DNSGen 2.0" fork; the PyPI 1.0.4 build (ProjectAnte) has NEITHER — redirect with `>` as above
- FILENAME (positional) — input file of known subdomains (or `-` for stdin, as shown above)
**Notes:** Feed it ONLY already-resolved good subdomains (known.txt), never a raw brute list — garbage in, garbage-squared out. Pipe output into puredns/shuffledns/dnsx resolve mode (with wildcard filtering) — dnsgen only GENERATES, it does not resolve. Use -f to keep the list resolvable in one pass.

### `gotator`
*Permutation generator with depth and number mutation — more aggressive/configurable than dnsgen; good when you need multi-word chaining or numeric sweeps (api1→api2…) off a known-sub seed.*
- **Install:** `go install github.com/Josue87/gotator@latest`
```bash
gotator -sub known.txt -perm perms-words.txt \
  -depth 2 -numbers 3 \
  -mindup -adv -md -prefixes \
  -t 200 -silent | anew gen.txt
```
**Flags:**
- -sub known.txt — seed list of known subdomains to permute (MANDATORY)
- -perm perms-words.txt — permutation wordlist (merged with -prefixes if both given)
- -depth 2 — chain up to N permutation words together (1-3, default 1; cost explodes with depth — keep at 1-2)
- -numbers 3 — increment/decrement numbers in names by up to N (default 0 = off; slows hard, use small)
- -mindup — suppress duplicate/near-duplicate output (recommended for big runs)
- -adv — advanced mode: split names on '-' and reuse the parts as permutation words; also swaps join chars at depth 1
- -md — also extract parent/intermediate domains from the seed list (dev.tech.example.com → tech.example.com, example.com)
- -prefixes — add gotator's built-in prefix list (used alone, or merged with -perm)
- -t 200 — max goroutines (generation concurrency, not network — default 100, safe to raise)
- -fast — skip root-domain checks (faster; mind scope)
- -silent — hide banner
**Notes:** Generation only — no DNS traffic, so -t is CPU not politeness. depth>2 or -numbers>3 produce millions of names; estimate size and resolve in batches through puredns/dnsx resolve with wildcard filtering. -mindup is near-mandatory to keep output sane. All flags verified against the README (defaults: -depth 1, -numbers 0, -t 100).

### `alterx`
*ProjectDiscovery pattern-based permutation generator — template syntax ({{word}}-{{year}}.{{suffix}}) plus -enrich that auto-mines words from your input set; integrates natively with the PD chain.*
- **Install:** `go install github.com/projectdiscovery/alterx/cmd/alterx@latest`
```bash
# Estimate first (permutation counts explode with -enrich), then generate:
alterx -list known.txt -enrich -es
alterx -list known.txt -enrich \
  -p '{{word}}-{{year}}.{{suffix}}' \
  -pp word=/usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt \
  -pp year=2024,2025,2026 \
  -limit 5000000 -o gen.txt -v | anew gen.txt
```
**Flags:**
- -l, -list known.txt — subdomains to permute (stdin, comma-separated, or file)
- -en, -enrich — mine words from the input set to enrich the wordlist (huge multiplier — Tesla example: 8k→662k)
- -p, -pattern '{{word}}-{{year}}.{{suffix}}' — custom permutation pattern(s), replacing defaults
- -pp, -payload key=value — set a pattern variable (e.g. word=file.txt, year=2024,2025)
- -es, -estimate — print how many permutations WOULD be generated, without generating (size-check first)
- -limit 5000000 — cap number of results (default 0 = unlimited)
- -ex, -exclude — names to never emit (already-resolved / already-tried)
- -ms, -max-size — cap export size (kb/mb/gb/tb; default mb)
- -o gen.txt — output file
- -ac <file> — permutation config (pattern+payload defs), default ~/.config/alterx/permutation_v0.0.1.yaml
- -silent / -v — results only / verbose
- -ai — AI mode: sends your input subdomains to an LLM provider for word suggestions (confirmed real flag; also -aip/-aim/-aiu/-aiw) — DO NOT USE on real engagements
**Notes:** Run -es FIRST — -enrich routinely 50-100x's the output. Generation only, no DNS; pipe into puredns/shuffledns/dnsx resolve. The -ai mode is a REAL alterx flag (verified: -ai plus -aip/-aim provider/model and LLM_API_KEY) — AVOID it on real engagements: it exfiltrates target subdomain names to a third party, a scope/PII leak. Stick to -enrich + local wordlists. All other flags verified against the README.

### `ripgen`
*Rust reimplementation of dnsgen — same permutation idea, much faster on large seed sets; drop-in when dnsgen is the bottleneck.*
- **Install:** `cargo install ripgen  (or grab a release binary from github.com/resyncgg/ripgen)`
```bash
cat known.txt | ripgen -w perms-words.txt | anew gen.txt
# with explicit domains file + min word length:
ripgen -d known.txt -w perms-words.txt -l 5 | anew gen.txt   # (verify flag spellings against `ripgen --help`)
```
**Flags:**
- (stdin) — reads domains from stdin when no domain file is given
- -d, --domains <file> — domain seed file (verify: README documents a positional domain file; confirm the flag name with --help)
- -w, --wordlist <file> — permutation wordlist (verify)
- -l, --min-word-length <n> — minimum length of mined words (verify; README calls it a 'minimum word length argument')
**Notes:** README does not name the flags explicitly — the above stay marked (verify); confirm with `ripgen --help` on the installed build. Unlike dnsgen, with NO wordlist it adds no wordlist items (so always pass -w for parity). Generation only — resolve the output through puredns/shuffledns/dnsx with wildcard filtering. Choose ripgen OR dnsgen, not both.

### `ffuf`
*Active web-layer discovery that DNS brute misses: (1) virtual-host brute — fuzz the Host header against a known IP to surface hosts with no public DNS; (2) CORS subdomain discovery — fuzz the Origin header and match reflected ACAO to reveal trusted sibling subdomains. Both hit the in-scope web server directly.*
- **Install:** `go install github.com/ffuf/ffuf/v2@latest  (or apt install ffuf on Kali)`
```bash
# MODE vhost — fuzz Host header, auto-calibrate to drop the default-vhost response:
ffuf -w /usr/share/seclists/Discovery/DNS/subdomains-top1million-110000.txt:FUZZ \
  -u https://TARGET_IP/ -H "Host: FUZZ.example.com" \
  -ac -ach -mc all -fs 0 -ic \
  -t 40 -rate 50 -p 0.1-0.3 -maxtime 1800 \
  -o ffuf-vhost.json -of json -se -v
# MODE CORS — fuzz Origin, match reflected Access-Control-Allow-Origin:
ffuf -w /usr/share/seclists/Discovery/DNS/subdomains-top1million-20000.txt:FUZZ \
  -u https://app.example.com/ -H "Origin: https://FUZZ.example.com" \
  -mr "Access-Control-Allow-Origin" \
  -t 40 -rate 50 -p 0.1 -ic \
  -o ffuf-cors.json -of json
```
**Flags:**
- -w <wordlist>:FUZZ — wordlist bound to the FUZZ keyword (colon syntax lets you name/stack keywords)
- -u https://TARGET_IP/ — target URL (an IP for vhost brute; the app host for CORS)
- -H "Host: FUZZ.example.com" — inject the fuzz point into the Host header (vhost discovery)
- -H "Origin: https://FUZZ.example.com" — inject into Origin (CORS trusted-subdomain discovery)
- -ac — auto-calibrate filters (learns the baseline/default-vhost response and filters it)
- -ach — auto-calibrate per host
- -acc — add a custom calibration string (repeatable; implies -ac)
- -mc all — match all status codes (let -ac/-fs do the filtering, not the status)
- -fs 0 — filter out responses of size 0 (tune to the default-vhost size, e.g. -fs 4242)
- -fw / -fc / -fr — filter by word count / status code / response regexp
- -mr "Access-Control-Allow-Origin" — MATCH responses whose content (incl. headers) hits this regexp (the CORS oracle)
- -ic — ignore wordlist comment lines (#...) so they aren't fuzzed
- -t 40 — concurrent threads (default 40)
- -rate 50 — global requests/second cap — THE politeness brake for in-scope web fuzzing (0 = unlimited)
- -p 0.1-0.3 — random delay (seconds) between requests, adds jitter on top of -rate
- -maxtime 1800 — hard wall-clock cap on the whole run (seconds)
- -o <file> -of json — write results; -of = json|ejson|html|md|csv|ecsv|all
- -se — stop on spurious errors; -sf — stop if >95% of responses are 403
- -recursion -recursion-depth 2 — recurse into discovered dirs (FUZZ must end the URL) — for content, not vhost
- -v / -s / -c — verbose (full URL+redirect) / silent / colorized
**Notes:** SCOPE CAVEAT: vhost and CORS fuzzing fire at the in-scope web server — only against authorized hosts, with the proxy on, and the OPERATOR fires. ALWAYS set -rate (and -p for jitter) so the sweep can't become resource exhaustion — the floor forbids DoS. -ac is essential against CDNs/wildcard vhosts or every response looks identical. For vhost, point -u at the resolved IP and vary only the Host header so you catch hosts with no public A record. CORS hits that reflect the Origin feed straight into the subdomain-takeover / CORS chains. All flags verified; added -ic to skip wordlist comments.

### `gobuster`
*Alternative active brute: vhost mode (Host-header brute, like ffuf) and dns mode (resolver-backed A/CNAME brute with wildcard handling). Handy second engine / cross-check; simpler output than ffuf.*
- **Install:** `go install github.com/OJ/gobuster/v3@latest  (or apt install gobuster)`
```bash
# MODE vhost — Host-header brute with length-exclude filtering + politeness delay:
gobuster vhost -u https://example.com \
  -w /usr/share/seclists/Discovery/DNS/subdomains-top1million-20000.txt \
  --append-domain --exclude-length 0 --exclude-hostname-length \
  -t 50 --delay 20ms -k --follow-redirect \
  -o gobuster-vhost.txt -v
# MODE dns — resolver-backed brute, show IPs + CNAMEs, continue through wildcards:
gobuster dns -do example.com \
  -w /usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt \
  -r 1.1.1.1:53 -t 50 --delay 10ms \
  --wildcard -i --check-cname --no-fqdn \
  -o gobuster-dns.txt
```
**Flags:**
- vhost / dns — the mode (subcommand)
- -u https://example.com — target URL (vhost mode)
- -do example.com — target domain in DNS mode (v3.7+ uses -do, since -d is a global flag; older builds used -d — verify on your build)
- -w <wordlist> — wordlist
- --append-domain — append the base domain to each vhost word (vhost mode; warns if you forget it)
- --exclude-length 0 — exclude responses of given length(s)/ranges (vhost filter, like ffuf -fs)
- --exclude-hostname-length — adjust exclude-length dynamically by the hostname length (v3.8+, vhost; cuts reflected-host false positives)
- -r 1.1.1.1:53 — resolver host:port (dns mode)
- --wildcard — keep going when a wildcard is detected (dns mode)
- -i — show resolved IP addresses (dns mode) — verify short flag on v3.7+ builds
- --check-cname — show CNAME records (dns mode; renamed from show-cname in v3.7; the old -c short flag is not documented in the new CLI)
- --no-fqdn — do not use the system's search domains when resolving (v3.6+, dns mode)
- -t 50 — threads (concurrency, lower to stay polite — not a QPS cap)
- --delay 20ms — delay between requests — THE politeness brake (Go duration: 20ms, 1s)
- -k — skip TLS cert verification (vhost mode)
- --follow-redirect — follow redirects (vhost mode; prefer the long form — the short -r is the resolver flag in dns mode)
- -o <file> — output file
- -v — verbose
**Notes:** Flag names drifted across versions — confirm with `gobuster dns --help` / `gobuster vhost --help` on the installed build: dns-mode domain is -do in v3.7+ (was -d); show-cname → --check-cname in v3.7 (use the long form, -c is not documented in the new CLI library); --exclude-hostname-length added v3.8; --no-fqdn added v3.6. Use --follow-redirect (long form) in vhost to avoid colliding with the dns -r resolver flag. vhost mode hits the in-scope web server → set --delay and lower -t (scope + no-DoS caveat, operator fires). dns mode hits resolvers, still keep --delay. gobuster dns wildcard handling is coarser than puredns/shuffledns/dnsx — use it as a cross-check, not the primary.

**Chaining.** P3 is a funnel; anew makes every stage append-only + deduped so nothing is re-resolved. (0) dnsvalidator → resolvers.txt (+ a tiny hand-made trusted.txt of 8.8.8.8/1.1.1.1). (1) AXFR first — `for ns in $(dig +short NS d); do dig AXFR d @$ns +noall +answer +onesoa ...; done`; a success dumps the zone and you SKIP brute. (2) Brute: puredns bruteforce (or shuffledns -mode bruteforce) with resolvers.txt + trusted.txt + wildcard filtering → valid.txt. (3) Build the known-good seed: `cat valid.txt passive-subs.txt | sort -u > known.txt`. (4) Permute the seed through dnsgen/gotator/alterx/ripgen (GENERATION only, no DNS) → `anew gen.txt`; for alterx run `-es` first to size-check before `-enrich`. (5) Resolve the permutations with wildcard filtering: `puredns resolve gen.txt -l 1500 ...` OR `shuffledns -mode resolve -sw` OR `dnsx -l gen.txt -wd d -rl 150` → newly-resolved.txt. (6) Merge + enrich DNS metadata and probe liveness: `cat valid.txt newly-resolved.txt | sort -u | dnsx -a -cname -resp -wd d -rl 150 | anew all-resolved.txt | httpx -silent -o live.txt` — dnsx surfaces dangling CNAMEs (→ subdomain-takeover phase), httpx hands live hosts to content/vhost fuzzing. Loop: new roots/subdomains discovered re-seed step (3). ffuf/gobuster vhost+CORS run in parallel against the IPs httpx confirms, catching hosts with no public DNS and CORS-trusted siblings. Rate note: every resolve/brute stage that touches resolvers must carry its rate cap (puredns -l / dnsx -rl — dnsx's defaults to disabled), and every web-layer stage (ffuf/gobuster) must carry -rate/--delay against in-scope hosts only, operator-fired.

**One-shot (phase):**
```bash
D=example.com
WL=/usr/share/seclists/Discovery/DNS/dns-Jhaddix.txt
printf '1.1.1.1\n8.8.8.8\n9.9.9.9\n' > trusted.txt
# 0) fresh, vetted resolver list
dnsvalidator -tL https://public-dns.info/nameservers.txt -threads 20 -timeout 10 -r example.org -o resolvers.txt
# 1) AXFR against every NS — if this dumps the zone, harvest it and SKIP the brute force below
for ns in $(dig +short NS "$D"); do
  dig AXFR "$D" @"$ns" +noall +answer +onesoa +time=5 +tries=2
done | tee axfr.txt
# 2) wildcard-aware brute force (-l and --rate-limit-trusted are the true QPS caps)
puredns bruteforce "$WL" "$D" -r resolvers.txt --resolvers-trusted trusted.txt -l 1500 --rate-limit-trusted 100 --wildcard-tests 30 --wildcard-batch 1000000 --write valid.txt --write-massdns massdns.txt --write-wildcards wildcards.txt --bin /usr/local/bin/massdns
# 3) permutation seed = resolved names only — resolve the passive list first, then merge
puredns resolve subs-from-passive.txt -r resolvers.txt --resolvers-trusted trusted.txt -l 1500 --write passive-resolved.txt -q
sort -u valid.txt passive-resolved.txt > known.txt
# 4) generate permutations (no DNS traffic)
gotator -sub known.txt -perm perms-words.txt -depth 2 -mindup -adv -md -t 200 -silent | anew -q gen.txt
cat known.txt | dnsgen -f - | anew -q gen.txt
alterx -list known.txt -enrich -es          # size-check: read the count before the next line
alterx -list known.txt -enrich -limit 5000000 -silent | anew -q gen.txt
# 5) resolve the permutations, wildcard-filtered
puredns resolve gen.txt -r resolvers.txt --resolvers-trusted trusted.txt -l 1500 --write newly-resolved.txt --write-wildcards wildcards-perm.txt -q
# 6) record intel (CNAMEs feed the takeover check), then probe liveness
sort -u valid.txt newly-resolved.txt > resolved-now.txt
dnsx -l resolved-now.txt -a -cname -resp -rl 150 -j -o all-resolved.jsonl -silent
cat resolved-now.txt | httpx -silent -rl 150 -o live.txt
# anew keeps every stage append-only + deduped; a re-run surfaces only new names (change-watch)
```

---

## P4 · DNS resolution, wildcard strip & live-host probing

Take the raw subdomain set from P1-P3, mass-resolve it against vetted public resolvers, strip wildcard-DNS noise so phantom hosts never reach the hunt, pull the full DNS record set (A/AAAA/CNAME/NS/MX/TXT + ASN/CDN) for intel and takeover leads, then probe survivors for live HTTP(S) with the richest fingerprint fields httpx emits (status/title/len/words/lines, tech, TLS+cert, CDN/WAF, JARM, favicon hash, body+header hashes, screenshot), and dedup near-identical hosts. Output: a clean, resolved, live-host inventory with per-host fingerprint JSON that feeds P5 crawling/fuzzing. DESK-REFERENCE ONLY — every command here is run later by the operator, under scope, behind the proxy; all rate/concurrency flags are paired with a politeness companion and no step may be turned into a resolver/target flood.

> **⚠ Floor caveats for this phase**  
> - httpx -t 50 -rl 150 — the ONLY step that mass-touches the target; concurrency/rate are politeness caps, keep -rl modest on shared/rate-limited edges, proxy ON, operator-fired, in-scope only. No DoS.
> - httpx -tls-probe — sends HTTP probes to hostnames pulled from TLS SAN/CN, which routinely include OUT-OF-SCOPE/third-party names; firing at them breaches scope. Treat SAN names as P1 leads; strip to in-scope roots first, or drop -tls-probe on the in-scope-locked pass.
> - httpx -pa / -ports — probing every A/AAAA IP and alt ports multiplies target requests; aggressive — keep -rl low and in-scope only, never a port flood.
> - puredns --rate-limit 1500 and dnsx -rl 1000 — high QPS against PUBLIC resolvers (third-party DNS, not the target); a courtesy-flood risk, not target DoS. Dial down on shared links; never point the bulk pass at a single resolver.
> - httprobe -c 50 — target-touching liveness probe; -c is a politeness cap, lower it against rate-limited edges.
> - dnsx -axfr — active zone-transfer probe against the target's authoritative name servers; in-scope infra but operator-fired and under scope, not a blind sweep across every NS a CNAME chain surfaces.
> - hakip2host — performs reverse-DNS PTR plus TLS-cert grabs against each resolved IP:443 and emits SAN/CN names that are frequently out-of-scope/third-party; chunk large IP sets (no native rate flag) and treat every hostname as a P1 re-scope lead, never a probe target.

### `puredns resolve`
*Wildcard-aware mass resolver. Run FIRST — before dnsx/httpx — to strip wildcard-DNS noise: it resolves the whole set through massdns against bulk public resolvers, then re-validates every hit through a small trusted-resolver pool and runs per-root wildcard detection so *.target.com catch-all answers are removed instead of inflating the live set. Emits the clean domain list, the raw massdns answers, and the wildcard roots it found.*
- **Install:** `go install github.com/d3mondev/puredns/v2@latest  (requires massdns: git clone https://github.com/blechschmidt/massdns && make -C massdns && install bin/massdns)`
```bash
puredns resolve subs.txt --resolvers resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 --rate-limit-trusted 200 --wildcard-tests 30 --wildcard-batch 1000000 --threads 100 --write resolved.txt --write-massdns massdns.txt --write-wildcards wildcard-roots.txt -q
```
**Flags:**
- --resolvers / -r — bulk untrusted resolver pool used for the fast first pass (use a vetted list; a poisoned resolver = false live hosts)
- --resolvers-trusted — small, known-good resolver pool used to re-validate every candidate, killing resolver-poisoning false positives (default 8.8.8.8/8.8.4.4)
- --rate-limit — global queries/sec across the bulk pool; 0 = unlimited, so SET it as the politeness cap for the mass pass (lower on shared/residential links)
- --rate-limit-trusted — separate, much lower cap for the trusted-resolver re-validation pass (default 500; public 1.1.1.1/8.8.8.8 throttle hard, so keep it modest)
- --wildcard-tests — random-label probes per parent used to characterize a wildcard (default 3; raise to ~30 for a high-confidence strip)
- --wildcard-batch — domains processed per wildcard batch; 0 = unlimited (one batch). ~1-2M per 1GB RAM — large value = fewer passes, higher RAM
- --threads — massdns worker threads for the wildcard-filter/resolve stage (default 100); raise for big sets on a capable box
- --write / -w — clean, de-wildcarded, trusted-validated domain list (this is the file P4 hands downstream)
- --write-massdns — raw massdns -Snl output (full answer records) for later mining — use THIS to retain raw answers (there is no --write-wildcard-answers)
- --write-wildcards — the wildcard ROOT domains detected (feed to change-watch; they signal catch-all infra)
- --bin — path to the massdns binary if not on PATH
- -q — quiet: print only found domains (pipe-friendly)
**Notes:** Resolvers hit third-party DNS, not the target, so the scope-floor concern here is resolver courtesy + answer integrity, not target DoS. Pull the resolver list from trickest/resolvers (github.com/trickest/resolvers → resolvers.txt, refreshed hourly) — do NOT use a SecLists DNS wordlist as a resolver list. trusted.txt = a handful of reliable resolvers (1.1.1.1, 8.8.8.8, 9.9.9.9, 8.26.56.26). Wildcard strip MUST precede httpx or every random label becomes a phantom live host. FLAG CORRECTION: --write-wildcard-answers does NOT exist — the old --write-answers was REMOVED in puredns v2.0.0 (full wildcard answers are no longer held in memory); keep raw answers with --write-massdns instead. The current README shows the short form -q (no long --quiet).

### `dnsx`
*Record-type intelligence + resolution layer. After puredns gives the clean set, dnsx pulls the FULL record set per host for takeover/intel leads (CNAME chains → dangling-service hunt, NS → delegation/Sitting-Ducks, MX → mail, TXT → SPF/DKIM/verification tokens) and annotates ASN + CDN. Also the lighter alternative to puredns when massdns is unavailable (with -auto-wildcard for its own wildcard strip).*
- **Install:** `go install github.com/projectdiscovery/dnsx/cmd/dnsx@latest`
```bash
dnsx -l resolved.txt -r resolvers.txt -recon -resp -asn -cdn -rcode noerror,nxdomain,servfail,refused -auto-wildcard -wt 5 -retry 3 -timeout 5 -t 150 -rl 1000 -j -o dnsx.jsonl -stats -silent
```
**Flags:**
- -l / -list — input hosts to resolve (file or stdin)
- -recon — query ALL supported record types in one pass (A/AAAA/CNAME/NS/TXT/SRV/PTR/MX/SOA/CAA) — the max-info switch
- -a / -aaaa / -cname / -ns / -txt / -mx / -soa / -ptr / -caa / -srv / -any — request a specific record type (use instead of -recon when you want only one, e.g. -cname for takeover sweeps)
- -axfr — attempt a DNS zone transfer (AXFR) against the authoritative NS — a successful transfer dumps the whole zone (intel jackpot + a finding in itself); see notes for the scope caveat
- -e / -exclude-type — drop a record type from the -recon set
- -resp / -re — include the record VALUE in output (not just the name); -ro / -resp-only prints only the value
- -rcode / -rc — filter/annotate by DNS status code; nxdomain/servfail/refused surface dangling + lame-delegation leads
- -asn — annotate ASN of the resolved IP (clusters hosts by owner/netblock)
- -cdn — annotate CDN/WAF provider behind the IP
- -auto-wildcard — dnsx-native wildcard detection + strip (use when skipping puredns; mutually exclusive with -wd)
- -wd / -wildcard-domain — manual wildcard parent for filtering; -wt / -wildcard-threshold sets the trigger count (default 5)
- -r / -resolver — resolver list (reuse the trickest list)
- -retry — DNS attempts per query (default 2; raise to 3 to cut false NXDOMAIN on flaky resolvers)
- -t / -threads — concurrency (default 100)
- -rl / -rate-limit — queries/sec cap — the politeness companion to -t (default -1 = disabled; SET it for shared links)
- -j / -json — JSONL output (carries host, all records, asn, cdn); -or / -omit-raw trims the raw packet
- -o / -output — write results to file
- -resume — continue an interrupted scan from state (large sets)
- -stream — max-speed stream mode (DISABLES wildcard, stats, resume — never use it for the wildcard-sensitive pass)
- -stats — periodic progress/throughput
- -silent / -v / -nc — results only / verbose / no color
**Notes:** Distinct max-modes to document separately: (1) INTEL RECON — the -recon command above; (2) TAKEOVER SWEEP — `dnsx -l resolved.txt -cname -resp -silent | grep -iE 'github.io|herokudns|s3|cloudfront|azurewebsites|netlify|vercel-dns|fastly|zendesk|myshopify'` to isolate dangling-CNAME candidates for the subdomain skill; (3) WILDCARD-STRIP standalone — `dnsx -l subs.txt -auto-wildcard -a -resp` when massdns/puredns is not installed; (4) ZONE-TRANSFER INTEL — `dnsx -l roots.txt -axfr -resp -silent` (SCOPE CAVEAT: AXFR queries the target's OWN authoritative name servers, so it only touches in-scope infra, but it is an active, operator-fired probe — run it under scope, not as a blind sweep across every NS a CNAME chain surfaces). -stream is mutually exclusive with wildcard/resume — do not mix. -recon already queries all record types, so do NOT also pass -a/-cname/etc. Known fallback (from web2-recon SKILL): dnsx can SIGSEGV on macOS arm64; the dig loop in the skill replaces `dnsx -a -resp` for <100-host runs. All listed flags verified against the current dnsx usage block.

### `httpx`
*Live HTTP(S) prober + maximal fingerprinter. The core of P4: takes resolved hosts, probes both schemes, and emits every high-value field in ONE pass — status/title/content-length/word-count/line-count, Wappalyzer tech, server, method, full TLS+cert grab, CDN/WAF, JARM, favicon mmh3, body + response-header hashes, IP/CNAME/ASN, response time — plus optional headless screenshot and stored responses. The JSON line per host is the fingerprint record P5 consumes and the basis for near-duplicate dedup.*
- **Install:** `go install github.com/projectdiscovery/httpx/cmd/httpx@latest  (screenshots need Chrome; -system-chrome avoids the auto-download)`
```bash
httpx -l resolved.txt -sc -title -cl -ct -location -server -method -websocket -ip -cname -asn -cdn -td -favicon -jarm -hash sha256 -rt -lc -wc -tls-grab -tls-probe -probe -pa -fr -maxr 10 -ss -system-chrome -t 50 -rl 150 -timeout 10 -retries 2 -irr -j -o httpx.jsonl -srd responses/ -store-response -stats -silent
```
**Flags:**
- -sc / -status-code — HTTP status
- -title — <title> text
- -cl / -content-length — body length
- -ct / -content-type — Content-Type
- -location — redirect Location value (no short form)
- -server / -web-server — Server header
- -method — request method shown
- -ws / -websocket — flags hosts that upgrade to WebSocket
- -ip — resolved host IP
- -pa / -probe-all-ips — probe EVERY A/AAAA record for the host, not just the first — surfaces origins hidden behind round-robin / multi-IP fronting (floor caveat: more target requests, keep -rl low, in-scope only)
- -cname — host CNAME (second takeover signal, now tied to the live response)
- -asn — ASN of the IP
- -cdn — CDN/WAF in front (default on; drives the dedup/skip and the proxy-vs-origin note)
- -td / -tech-detect — Wappalyzer technology list (the stack fingerprint that routes to the right hunt skill)
- -favicon — mmh3 hash of /favicon.ico (pivot to Shodan http.favicon.hash for sibling assets)
- -jarm — JARM TLS-stack fingerprint (clusters hosts by server TLS config; same JARM = same origin behind different names)
- -hash sha256 — body hash in chosen algo (accepts md5|mmh3|simhash|sha1|sha256|sha512) — the KEY field for near-duplicate dedup
- -rt / -response-time — response time
- -lc / -line-count — body line count
- -wc / -word-count — body word count (with -lc, a cheap content-similarity signal)
- -tls-grab — pull TLS cert data (issuer, SANs, validity) — SANs expand the asset graph back into P1
- -tls-probe — send HTTP probes to hostnames extracted from the TLS SANs (surface-expansion — FLOOR CAVEAT: SANs routinely carry out-of-scope names; see notes)
- -probe — emit explicit [SUCCESS]/[FAILED] probe status per host
- -fr / -follow-redirects — follow redirects; -maxr / -max-redirects caps the chain; -fhr / -follow-host-redirects follows only same-host redirects
- -ss / -screenshot — headless screenshot (visual evidence); -system-chrome uses locally installed Chrome instead of downloading
- -ports / -p — probe extra ports (e.g. -ports 80,443,8080,8443,8000,8888) — default is only 80/443; adds alt-port live surface in one run (FLOOR CAVEAT: multiplies target requests, keep -rl low, in-scope only)
- -t / -threads — concurrency (default 50)
- -rl / -rate-limit — requests/sec cap (default 150) — the politeness companion; -rlm / -rate-limit-minute caps per-minute
- -timeout / -retries — per-request timeout / retry count (neither has a short form)
- -irr / -include-response — embed full req+resp (headers+body) in the JSON (evidence); -irh / -include-response-header adds only response headers
- -j / -json — JSONL output with all fields above
- -o / -output — results file
- -srd / -store-response-dir + -sr / -store-response — save raw responses (and screenshots) to a directory
- -fd / -filter-duplicates — drop near-duplicate responses in-tool (httpx-native dedup)
- -mc / -ml / -mr / -mcdn — match by status / length / regex / CDN; -fc / -fl / -fe / -fcdn filter the same (narrow the live set)
- -lof / -list-output-fields — print the exact JSON field names THIS build emits (run once to confirm before scripting jq)
- -path — probe a path or path-list on every host (e.g. the swagger-paths.txt from web2-recon SKILL) — co-opts P4 into spec discovery
- -fpt / -filter-page-type — drop login/captcha/parked pages
**Notes:** FLAG CORRECTION: -frhr does NOT exist — the same-host redirect flag is -fhr / -follow-host-redirects (fixed in the glossary above). Operator's explicit field asks are ALL covered by the one command: status(-sc) title(-title) content-length(-cl) word-count(-wc) line-count(-lc) tech(-td) TLS/cert(-tls-grab) CDN(-cdn) JARM(-jarm) favicon(-favicon) body+header hashes(-hash + the resp-header hash in JSON) screenshot(-ss). Added for maximality: -pa (probe all IPs → origin discovery) and optional -ports (alt-port live surface). JSON field keys (confirm with `httpx -lof` on the installed build — names drift): url, input, host, port, scheme, status_code, title, content_length, content_type, location, webserver, tech[], method, a[], aaaa[], cname[], asn, cdn, cdn_name, cdn_type, jarm, favicon/favicon_path/favicon_md5, hash{body_md5,body_mmh3,body_sha256,header_md5,header_mmh3,header_sha256}, tls{...issuer/subject_cn/subject_an/not_before/not_after/fingerprint_hash}, words, lines, response_time, failed, time, screenshot_path. Mark favicon_md5/screenshot_path (verify) — exact keys vary by version. Distinct max-modes: (1) FINGERPRINT pass = command above; (2) PATH/SPEC pass = add `-path swagger-paths.txt -mc 200 -mr 'swagger|openapi'`; (3) EVIDENCE pass = `-irr -sr -ss` only on the shortlisted in-scope hosts. SCOPE CAVEAT: -t/-rl/-pa/-ports make this the one target-touching step — keep -rl modest, proxy ON, operator-fired, and NEVER let -tls-probe / CNAME / TLS-SAN expansion fire httpx at the out-of-scope hostnames they surface; those are P1 leads, not probe targets.

### `anew`
*Append-only dedup spine of the whole pipeline. Pipe any producer through `anew <file>`: lines not already in the file are appended AND echoed to stdout, so each stage both persists its uniques and forwards only the NEW ones to the next stage. This is how P4 stays idempotent across re-runs and how change-watch detects freshly-appeared hosts.*
- **Install:** `go install github.com/tomnomnom/anew@latest`
```bash
cat new-subs.txt | anew -q resolved-all.txt    # persist uniques silently; drop -q to forward only-new downstream: ... | anew resolved-all.txt | dnsx -silent
```
**Flags:**
- -q — quiet: append new lines to the file but print nothing (terminal step, just persist)
- -d — dry run: don't append anything, just print what WOULD be added (preview a diff)
- -t — trim leading/trailing whitespace before comparing (guards against trailing-space dupes)
**Notes:** Order-preserving, unlike sort -u. Use WITHOUT -q mid-pipe so only new lines flow onward (the efficient incremental pattern already used throughout web2-recon SKILL); use WITH -q as a terminal 'save uniques' step. Pairs with the subdomain-watch cron in web2-recon SKILL for new-asset alerting. All three flags verified against current source.

### `httprobe`
*Lightweight live-host prober — the operator-requested companion/fallback to httpx in the chain. Reads hosts on stdin, checks which answer on HTTP/HTTPS (and extra ports), prints working schemed URLs. Faster and dependency-free vs httpx; use as a quick first liveness gate, or as the httpx fallback when the PD binary misbehaves, then feed survivors into httpx for the rich fingerprint.*
- **Install:** `go install github.com/tomnomnom/httprobe@latest`
```bash
cat resolved.txt | httprobe -prefer-https -c 50 -t 3000 -p http:8080 -p https:8443 -p http:8000 -p https:9443 | anew live-urls.txt
```
**Flags:**
- -c — concurrency, default 20, split evenly between HTTPS and HTTP workers (politeness: lower it against rate-limited edges)
- -t — timeout in MILLISECONDS per probe (default 10000)
- -prefer-https — if HTTPS answers, only try plain HTTP when HTTPS fails (drops the redundant http:// twin)
- -p — probe an extra proto:port (repeatable: -p http:8080 -p https:8443 …); also accepts the preset keywords `large` and `xlarge` which expand to a built-in alt-port list
- -s — skip the default probes (http:80 and https:443) — only the -p ports/presets run
- -method — HTTP method to use (default GET)
**Notes:** httpx -probe/-sc covers the same ground with far more data, so in a full run httpx is primary; httprobe is the thin, reliable gate the operator asked to keep in the chain (and the documented fallback alongside the curl loop in web2-recon SKILL). -t is MILLISECONDS, not seconds (a 3 there = a 3ms timeout and near-total false negatives) — a common gotcha. `-p large`/`-p xlarge` are a quick way to widen the port sweep without listing each. All flags verified against current source.

### `hakip2host`
*Reverse pivot: IP → hostnames. Takes the IPs dnsx/httpx resolved and recovers additional hostnames via reverse-DNS PTR, TLS-cert SAN, and TLS-cert CN. Expands the asset graph — co-hosted vhosts, internal names leaked in certs, sibling brands on the same netblock — which loop back into P1/P3 as new enumeration seeds.*
- **Install:** `go install github.com/hakluke/hakip2host@latest`
```bash
dnsx -l resolved.txt -a -resp-only -silent | sort -u | hakip2host | anew ip2host.txt
```
**Flags:**
- (stdin) — one IP per line; no required flags
- --help — the only documented flag; there is NO threads/rate flag, so control concurrency by chunking input (e.g. split / xargs -P on IP batches)
- output prefix [DNS-PTR] — hostname from reverse DNS
- output prefix [SSL-SAN] — hostname from a TLS cert Subject Alternative Name
- output prefix [SSL-CN] — hostname from a TLS cert Common Name
**Notes:** Each output line is `[PREFIX] <ip> <hostname>` — strip with `sed 's/^\[[^]]*\] [0-9.]* //'` or just grep the in-scope root. SAN/CN pivots (and the TLS-cert grab hakip2host does against each IP:443) routinely surface OUT-OF-SCOPE and third-party hostnames (shared hosting, CDN certs). Treat every result as a P1 LEAD to re-scope, never as a probe target — strip to in-scope roots (e.g. `| grep -iE '\.target\.com$'`) before feeding httpx. No native rate control; chunk large IP sets to stay polite on PTR/TLS lookups.

### `cdncheck`
*CDN/Cloud/WAF classifier by IP range. Tags each resolved IP as CDN / cloud / WAF (and names the provider). Drives two P4 decisions: (a) demote brute-force/port-scan effort against CDN-fronted IPs (you're hitting the edge, not origin) and (b) flag WAF presence so P5+ plans bypass tactics. Complements httpx -cdn with a dedicated, updatable range dataset.*
- **Install:** `go install github.com/projectdiscovery/cdncheck/cmd/cdncheck@latest  (then `cdncheck -up`)`
```bash
dnsx -l resolved.txt -a -resp-only -silent | sort -u | cdncheck -resp -cdn -cloud -waf -nc -jsonl -o cdn-tags.jsonl
```
**Flags:**
- -i / -input — IP/host list (or read stdin)
- -resp — print the PROVIDER NAME alongside the verdict (not just matched/not)
- -cdn / -cloud / -waf — restrict output to that category (omit all three = check every category)
- -mcdn / -match-cdn, -mcloud / -match-cloud, -mwaf / -match-waf — keep only hosts matching a named provider (e.g. -mwaf cloudflare)
- -fcdn / -filter-cdn, -fcloud / -filter-cloud, -fwaf / -filter-waf — the inverse exclude filters
- -e / -exclude — drop the detected IP from output
- -r / -resolver — resolver list for the DNS step
- -j / -jsonl — JSON Lines output; -o / -output writes to file
- -nc / -no-color, -silent — no color / results only
- -up / -update — refresh the provider IP-range dataset (do this before a run — ranges change); -duc / -disable-update-check
**Notes:** CONFIRMED: the JSON flag is -j / -jsonl, NOT -json (that spelling does not exist — verified against the current usage block). -resp has no -response alias. Detection is purely IP-range based, so a custom/self-hosted WAF or a niche CDN won't match — absence of a tag is not proof of a bare origin. Run -up first; stale ranges mis-tag. A CDN tag is also the hint that httpx fingerprints (JARM/favicon/hash) describe the edge, not the origin — pair with the smuggling/cache notes in web2-recon SKILL when Server≠edge.

**Chaining.** P4 is the funnel between raw names (P1-P3) and the live, fingerprinted inventory (P5). Linear flow, dedup at every seam with anew:

1. STRIP + RESOLVE (puredns first): `puredns resolve subs.txt --resolvers resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 --rate-limit-trusted 200 --wildcard-tests 30 --write resolved.txt --write-massdns massdns.txt --write-wildcards wildcard-roots.txt -q` → resolved.txt is wildcard-free and trusted-validated (raw answers land in massdns.txt — there is no --write-wildcard-answers). (No massdns? substitute `dnsx -l subs.txt -auto-wildcard -a -resp -silent | anew resolved.txt`.)
2. RECORD INTEL (dnsx -recon) over resolved.txt → dnsx.jsonl; branch the CNAME sweep to the subdomain-takeover skill, and TXT/NS/MX to the OSINT/mail surface.
3. IP SIDECARS: `dnsx -l resolved.txt -a -resp-only -silent | sort -u > ips.txt`, then fan out — `cat ips.txt | cdncheck -resp -cdn -cloud -waf -jsonl -o cdn-tags.jsonl` (edge vs origin) and `cat ips.txt | hakip2host | sed -E 's/^\[[^]]*\] [^ ]+ //; s/^\*\.//' | grep -iE '(^|\.)target\.com$' | anew subs.txt` (strip the `[PTR] <ip>` prefix FIRST, then suffix-match in-scope names; the reverse pivot loops NEW names back to step 1).
4. LIVE GATE: optional quick pass `cat resolved.txt | httprobe -prefer-https -c 50 -t 3000 | anew live-urls.txt`, then the authoritative fingerprint: `httpx -l resolved.txt -j -o httpx.jsonl -srd responses/ <full flag set> `.
5. DEDUP NEAR-IDENTICAL HOSTS (operator ask): httpx-native `-fd` drops near-dupes live; for explicit control, dedup on the body hash — `jq -r 'select(.hash.body_sha256) | [.hash.body_sha256, .url] | @tsv' httpx.jsonl | sort | awk '!seen[$1]++' | cut -f2 > unique-hosts.txt` (swap body_sha256→jarm or favicon to cluster by TLS-stack / favicon instead). This collapses the N-vhosts-one-origin case into one representative per cluster.
6. HANDOFF: unique-hosts.txt (+ httpx.jsonl fingerprints) → P5 crawling/fuzzing (katana/gau/ffuf). The tech field routes each host to its stack-specific hunt skill (web2-recon Stack→Bug-Class map). Everything stays idempotent: re-run the chain and anew surfaces only newly-appeared hosts for change-watch.

**One-shot (phase):**
```bash
# 1) strip wildcards + resolve (bulk pass, then trusted re-validation)
puredns resolve subs.txt --resolvers resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 --rate-limit-trusted 200 --wildcard-tests 30 --threads 100 --write resolved.txt --write-massdns massdns.txt --write-wildcards wildcard-roots.txt -q
# 2) full record intel
dnsx -l resolved.txt -r resolvers.txt -recon -resp -asn -cdn -retry 3 -t 150 -rl 1000 -j -o dnsx.jsonl -silent
# 3) IP sidecars: CDN/WAF tags, and a reverse-PTR pivot whose NEW in-scope names are RESOLVED before they join the set
dnsx -l resolved.txt -a -resp-only -silent | sort -u | tee ips.txt | cdncheck -resp -cdn -cloud -waf -nc -jsonl -o cdn-tags.jsonl
cat ips.txt | hakip2host | sed -E 's/^\[[^]]*\] [^ ]+ //; s/^\*\.//' | grep -iE '(^|\.)target\.com$' | sort -u | puredns resolve --resolvers resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 -q | anew resolved.txt
# 4) fingerprint — NO -tls-probe: SAN hostnames are P1 leads, never probe targets
httpx -l resolved.txt -sc -title -cl -ct -location -server -method -websocket -ip -cname -asn -cdn -td -favicon -jarm -hash sha256 -rt -lc -wc -tls-grab -probe -pa -fr -maxr 10 -ss -system-chrome -t 50 -rl 150 -timeout 10 -irr -j -o httpx.jsonl -srd responses/ -store-response -silent
# 5) one representative per identical body
jq -r 'select(.hash.body_sha256) | [.hash.body_sha256, .url] | @tsv' httpx.jsonl | sort | awk '!seen[$1]++' | cut -f2 > unique-hosts.txt
```

---

## P5 · Host / IP port, service & vuln-script scanning

Port + service + safe vuln-script scanning of resolved, NON-CDN IPs, with strict rate control. Pipeline order is mandatory: resolve subdomains to A records (dnsx, P4 output) -> STRIP CDN/WAF/cloud IPs (cdncheck) so you neither waste packets nor touch out-of-scope shared infra -> fast port sweep on the clean set (naabu / masscan / rustscan) -> hand only the open host:port survivors to nmap for -sV service/version + -sC default + safe-filtered --script=vuln (or to nuclei network/ssl templates). asnmap/mapcidr expand the IP space from ASNs/CIDRs; hakip2host and tlsx mine reverse-DNS and certificate SAN/CN off the live IPs to feed new hostnames back into recon. Everything here is reference text: the operator fires each stage themselves, under scope, behind the proxy. Every aggressive rate flag is paired with a politeness companion (naabu -rate/-mrt, masscan --rate, rustscan --interval, nmap --max-rate/--scan-delay, nuclei -rl, tlsx -delay) and the Floor's no-DoS rule - keep rates low, never scan a whole ASN blindly, intersect with scope first (cdncheck strip + per-tool exclude files BEFORE anything leaves).

> **⚠ Floor caveats for this phase**  
> - nmap baseline `--script=vuln` (operator's verbatim line): the bare vuln category includes intrusive and a few dos scripts and here runs against the raw subdomain list - made safe by constraining to `"vuln and not (dos or intrusive)"`, feeding ONLY the open-port set, clamping --max-rate 400/--scan-delay, adding --excludefile, and operator-firing.
> - naabu MODE B full-range `-p -` SYN at -rate 800: wide saturating sweep - paired with -rate clamp, -mrt 60m runtime cap, -exclude-cdn + -ef out-of-scope.txt scope guards.
> - masscan `--rate`: stateless async engine can saturate a weak origin even at the default 100 - keep --rate low, carry --excludefile for scope, never raise it on a bug-bounty origin.
> - rustscan high `-b`/`--batch-size` (default 4500): can harm fragile servers - keep -b modest, add --interval for inter-batch wait, -x to drop out-of-scope ranges, and throttle the nmap pass with --max-rate.
> - nmap `-O`/`-A` aggressive + `--script vulners`: vulners makes an OUTBOUND call to vulners.com egressing version banners - acceptable recon but note the third-party data egress; keep operator-fired.
> - tlsx `-ve`/`-ce` version/cipher enumeration: opens many handshakes per host - paired with -delay and a modest -c.
> - nuclei template run: network/http templates can carry dos/intrusive/fuzz/fuzzing/bruteforce tags - always `-etags dos,intrusive,fuzz,fuzzing,bruteforce`, keep `-rl` low, and never auto-fire a broad run (operator-gated).
> - asnmap whole-ASN/org expansion: an ASN range contains IPs the program does not authorize - never pipe a whole ASN into a scanner; intersect with scope via mapcidr -mi/-fi and -count first.
> - Scope-safety gate (cdncheck -e BEFORE scanning + per-tool exclude files naabu -ef/-eh, rustscan -x, masscan --excludefile, nmap --excludefile): prevents full-range packets reaching CDN/WAF shared infra or out-of-scope hosts.

### `naabu`
*Primary fast SYN/CONNECT port sweep (ProjectDiscovery). Native CDN-exclusion, scope-exclude files (-eh/-ef), reverse-PTR enrichment (-rev-ptr), and a built-in nmap hand-off (-nmap-cli) make it the hub of this phase: it finds open ports on the clean IP set, then spawns nmap only against those host:port pairs.*
- **Install:** `go install -v github.com/projectdiscovery/naabu/v2/cmd/naabu@latest  (requires libpcap: apt install libpcap-dev)`
```bash
# MODE A - top-1000 ports, CDN-aware, verified, scope-excluded, auto-handoff to nmap SAFE vuln+vulners scripts (operator's naabu->nmap flow):
naabu -l clean-ips.txt -top-ports 1000 -rate 1000 -c 50 -retries 3 -timeout 1000ms -warm-up-time 2 -exclude-cdn -display-cdn -sD -verify -ef out-of-scope.txt -silent -oA naabu-top -nmap-cli 'nmap -sV --version-all -sC --script "vuln and not (dos or intrusive)" --script vulners --script-args mincvss=7.0 -Pn -n --open --reason -T3 --min-rate 200 --max-rate 400 --max-retries 2 --host-timeout 30m -oA nmap-vuln'

# MODE B - FULL 65535-port range, SYN (needs root/CAP_NET_RAW), CDN-limited, scope-excluded, runtime-capped, slower rate for a wide sweep:
naabu -l clean-ips.txt -p - -s s -rate 800 -c 50 -retries 2 -timeout 1200ms -exclude-cdn -ef out-of-scope.txt -mrt 60m -verify -silent -oA naabu-full

# MODE C - PASSIVE (no packets to target; Shodan InternetDB) for a zero-traffic baseline:
naabu -l clean-ips.txt -passive -silent -j -o naabu-passive.json

# ENRICH - reverse-PTR the open IPs to recover hostnames for the recon loop-back:
naabu -l clean-ips.txt -top-ports 100 -rev-ptr -silent -o naabu-ptr.txt

# Resume an interrupted scan:
naabu -resume
```
**Flags:**
- -l / -list — file of hosts/IPs to scan; -host — inline host(s)
- -eh / -exclude-hosts, -ef / -exclude-file — IPs/CIDRs (inline or file) to NEVER scan (scope guard, Floor)
- -top-ports / -tp — scan nmap top N ports: 100, 1000, or full
- -p / -port — explicit ports in nmap syntax; '-p -' = all 65535
- -exclude-ports / -ep — ports to skip
- -port-threshold / -pts — bail on a host after this many open ports (CDN/tarpit guard)
- -s / -scan-type — 's'=SYN (root, fast, stealthy) / 'c'=CONNECT (default 'c', unprivileged)
- -rate — packets/sec (default 1000); THE primary politeness throttle
- -c — worker threads (default 25)
- -retries — probe retries (default 3); raises accuracy on lossy links
- -timeout — per-probe timeout (default 1s)
- -mrt / -max-runtime — hard cap on total scan duration (Floor/politeness guard)
- -warm-up-time — seconds between scan phases (default 2)
- -exclude-cdn / -ec — on CDN/WAF IPs scan only 80,443 (backstop if cdncheck missed one)
- -display-cdn / -cdn — annotate which IPs are CDN in output
- -verify — re-confirm each open port with a TCP handshake (kills false positives)
- -sD / -service-discovery — label services by port number (no probes)
- -sV / -service-version — ACTIVE version detection using the local nmap-service-probes DB (needs nmap installed); tune with -sV-fast / -sV-timeout / -sV-workers
- -rev-ptr — reverse-PTR lookup on targets to recover hostnames (recon loop-back)
- -nmap-cli — nmap command run against the discovered open ports (the hand-off; replaces the deprecated -nmap flag)
- -passive — pull open ports from Shodan InternetDB, no packets sent (auto-enables stream mode)
- -scan-all-ips / -sa — scan every IP a hostname resolves to
- -oA — write naabu.json + .xml + .gnmap in one go; -j/-json, -csv, -o for single formats
- -stats, -si / -stats-interval — live scan stats (BOTH marked DEPRECATED in current builds; still function)
- -resume — continue from resume.cfg after an interrupt
- -shard index/total — split a big scan across runs/machines (the -seed must match across shards)
- -proxy — route CONNECT-mode scans via SOCKS5 (raw/SYN traffic cannot be proxied)
**Notes:** SYN mode (-s s) and raw-socket speed need root or CAP_NET_RAW; default CONNECT mode (-s c) runs unprivileged but is slower and noisier. -exclude-cdn uses the embedded cdncheck library as a net, but still run standalone cdncheck FIRST so full-range packets never leave toward shared infra; add -ef out-of-scope.txt as a second scope guard. -nmap-cli appends the discovered host:port list automatically - do NOT add -iL/targets to that nmap string, and -nmap-cli has replaced the now-deprecated -nmap. -stats and -si are deprecated but still emit; drop them or expect a deprecation warning. The handoff nmap string uses the safe-filtered vuln category plus the vulners script (note: vulners makes an OUTBOUND query to vulners.com with the discovered version banners).

### `nmap`
*Deep service/version detection (-sV), default safe scripts (-sC), the NSE vuln category (--script=vuln) and CVE mapping (--script vulners) against the open-port survivors. The authoritative confirmation layer behind the fast scanners.*
- **Install:** `apt install nmap  /  brew install nmap  (NSE vuln scripts ship with the package; the vulners + vulscan scripts are add-ons from their repos; refresh the DB with: nmap --script-updatedb)`
```bash
# Operator's stated baseline (documented verbatim - Floor-UNSAFE as written: bare 'vuln' pulls dos/intrusive scripts and runs on the raw subdomain list; see notes):
nmap -sV -iL subdomains.txt -oN scanned-port.txt --script=vuln

# HARDENED MAX - version + default + safe-filtered vuln + vulners CVE map, OS detect, all formats, scope-excluded, rate-limited for the no-DoS Floor:
sudo nmap -sS -sV --version-all --version-intensity 9 -sC --script "vuln and not (dos or intrusive)" --script vulners --script-args mincvss=7.0 -O -p- -iL open-hosts.txt --excludefile out-of-scope.txt -Pn -n --open --reason -T3 --min-rate 200 --max-rate 400 --max-retries 2 --host-timeout 45m --scan-delay 50ms --script-timeout 120s -vv --stats-every 30s -oA nmap-full

# Resume an interrupted run from its own output:
nmap --resume nmap-full.gnmap
```
**Flags:**
- -sS — SYN scan (root; fast, half-open); -sT — TCP connect (unprivileged); -sU — UDP scan (slow, root; pair with a tight --top-ports, optional)
- -sV — service/version detection; --version-all — try every probe; --version-intensity 0-9 — probe aggressiveness (9 == --version-all)
- -sC — run the 'default' NSE script category (== --script=default)
- --script "vuln and not (dos or intrusive)" — NSE vuln category minus the DoS/intrusive scripts (Floor-safe)
- --script vulners — map -sV banners to CVEs via an EXTERNAL vulners.com API call (needs internet; egresses version banners)
- --script-args mincvss=7.0 — limit vulners output to higher-severity CVEs
- -O — OS fingerprinting; -A — aggressive (= -O -sV -sC --traceroute), louder
- -p- — all 65535 TCP ports; --top-ports N — the N most common
- --excludefile <file> / --exclude <list> — hosts/ranges to never touch (scope guard, Floor)
- -iL — input target list; -n — no reverse DNS; -Pn — skip host discovery (treat all up)
- --open — report only open ports; --reason — show why a state was assigned
- -T0..T5 — timing template (T3 default; T4/T5 faster but louder)
- --min-rate / --max-rate — floor/ceiling on packets/sec (the politeness clamp)
- --max-retries — cap probe retransmissions (lower = gentler, faster)
- --host-timeout — give up on a host after this long
- --scan-delay / --max-scan-delay — forced wait between probes to one host (rate-limit + politeness)
- --script-timeout — cap per-script runtime (stops a hung vuln script)
- --min-hostgroup / --max-hostgroup — parallel host-batch sizing
- -oN — normal; -oX — XML; -oG — greppable; -oA basename — all three at once
- -vv / --stats-every — verbosity + periodic progress for long vuln runs
- --resume logfile — continue a scan from a prior -oN/-oG output
**Notes:** Bare --script=vuln pulls scripts that brute-force, fuzz or exploit; several are 'intrusive' and a few touch 'dos' - exactly the Floor's no-DoS line. Always constrain to 'vuln and not (dos or intrusive)' (or 'vuln and safe'), pin --max-rate low, add --excludefile, and let the operator fire. Feed it ONLY the open ports from naabu/masscan: when CHAINING, drop -p- and pass the open host:port set (via -nmap-cli, or -iL of the open hosts so nmap scans only the discovered ports) - the bare -p- form is for when nmap is the standalone scanner, otherwise the vuln pass takes hours and double-scans. mincvss= only affects the vulners script, so vulners must be in the --script set for it to do anything (it is, above).

### `cdncheck`
*The CDN/WAF/cloud stripper - run BEFORE any port scan. Classifies each resolved IP and drops the shared-infra ones so packets only hit dedicated, in-scope origins. This is the phase's scope-safety gate.*
- **Install:** `go install -v github.com/projectdiscovery/cdncheck/cmd/cdncheck@latest`
```bash
# STRIP all detected CDN/WAF/cloud IPs -> clean scan list (-e = exclude detected):
cat resolved-ips.txt | cdncheck -e -silent -o clean-ips.txt

# Full provider tagging for the record (which IP is behind what), JSONL:
cat resolved-ips.txt | cdncheck -resp -j -o cdn-tagged.jsonl

# Drop named CDNs + WAFs but KEEP cloud-hosted origins (tighter control). NOTE akamai is a WAF provider in cdncheck, not a CDN:
cat resolved-ips.txt | cdncheck -fcdn cloudfront,fastly -fwaf cloudflare,incapsula,sucuri,akamai -resp -silent -o clean-ips.txt
```
**Flags:**
- -i / -input — IPs or DNS names to process (list or file; also reads stdin in practice)
- -e / -exclude — leave DETECTED IPs out of output == the non-CDN/non-cloud/non-WAF survivors (the strip primitive)
- -resp — append the detected technology/provider name to each line
- -cdn / -cloud / -waf — display ONLY results of that class
- -mcdn / -mcloud / -mwaf — keep only hosts on the named providers (match list). CDN e.g. cloudfront,fastly,google,leaseweb
- -fcdn / -fcloud / -fwaf — drop hosts on the named providers (filter list). WAF e.g. cloudflare,incapsula,sucuri,akamai; cloud e.g. aws,google,oracle
- -r / -resolver — custom resolvers (file or comma list)
- -retry — max DNS resolution retries (must be >=1, default 2)
- -j / -jsonl — JSONL output (there is NO -json flag)
- -o / -output — write to file; -v/-verbose; -silent — results only
- -up / -update — update the provider DB and binary
**Notes:** cdncheck is also embedded in naabu (-exclude-cdn) and httpx, but running it standalone first yields a clean target file so full-range SYN packets are never even generated toward CDN edges. Provider names are grouped by CLASS: akamai/cloudflare/incapsula/sucuri are WAF (-fwaf/-mwaf), cloudfront/fastly/leaseweb are CDN (-fcdn/-mcdn), aws/oracle are cloud (-fcloud/-mcloud) - google appears in both CDN and cloud lists. (verify) stdin piping works in current builds though the README only documents -i; if a build rejects stdin, pass -i with a comma list or feed the file. Provider DB updates with -up.

### `masscan`
*Stateless internet-scale port sweep for very large CIDR/ASN ranges where naabu's stateful model is too slow. Asynchronous, so rate control is the whole game; output best captured as binary then converted.*
- **Install:** `apt install masscan  /  build: git clone github.com/robertdavidgraham/masscan && make`
```bash
# MAX full-range sweep with banners, rate-clamped, exclusions honoured, binary output (re-readable/convertible):
sudo masscan -iL clean-ips.txt -p1-65535,U:53,U:123,U:161 --rate 1000 --banners --open-only --wait 10 --retries 2 --source-port 61000 --excludefile out-of-scope.txt -oB masscan.bin

# (--banners caveat) keep the kernel from RST-ing your own source-port so banners complete:
sudo iptables -A INPUT -p tcp --dport 61000 -j DROP

# Convert the binary scan to every format afterwards (no new packets):
masscan --readscan masscan.bin -oX masscan.xml
masscan --readscan masscan.bin -oL masscan.list

# Snapshot config / resume after Ctrl-C (writes paused.conf automatically):
masscan --echo > scan.conf          # reproducible config
masscan --resume paused.conf        # continue an interrupted run
```
**Flags:**
- -p / --ports — ports; prefix U: for UDP (e.g. U:53); masscan has NO default ports
- --rate — packets/sec (default 100); the single most important politeness/DoS throttle
- -iL / --include-file — file of target IPs/CIDRs
- --excludefile — file of IPs/ranges to never touch (scope guard, Floor)
- --exclude — inline exclusion ranges
- --banners — complete the handshake to grab service banners (needs a free --source-port AND the kernel told not to RST it)
- --open-only — report only open ports
- --wait — seconds to keep listening for late replies after sending (default 10; 'forever' to never exit)
- --retries — retransmits per probe (stateless => bump for accuracy on lossy paths)
- --source-port — fixed source port (keep it out of the OS ephemeral range for --banners)
- --source-ip / --adapter-ip — spoof/select source address
- --shard index/total — split one scan across machines/runs
- --rotate hourly — rotate output files on a schedule for long runs
- -oB / -oX / -oG / -oJ / -oL — binary / XML / grepable / JSON / list output
- --output-format + --output-filename — alternative way to set format+file
- --readscan file.bin — re-read a binary scan and re-emit in another format
- --resume paused.conf — continue after Ctrl-C; --echo — dump current config
- -c file — load a config file
**Notes:** Needs root (raw sockets). One run emits ONE format, so write -oB then --readscan to derive XML/list/JSON. Default --rate 100 is already modest - do NOT raise it on a bug-bounty origin; the async engine will happily saturate a link and cross the Floor's no-DoS line. --banners is unreliable unless you keep a fixed --source-port AND stop your own kernel from sending a RST on it (the iptables DROP above, or let masscan's own stack own the port) - otherwise the OS tears the connection down before the banner lands. Ctrl-C writes paused.conf for --resume. masscan only fingerprints ports/banners - always re-scan the open set with nmap -sV for reliable service/version.

### `rustscan`
*Ultra-fast open-port finder that auto-pipes the discovered ports straight into nmap. A drop-in alternative to naabu when you want rustscan's speed with nmap's -sV/-sC/vuln depth in one command.*
- **Install:** `cargo install rustscan  /  docker run --rm -it rustscan/rustscan:latest  /  download the prebuilt .deb from the RustScan releases page (not always in default Kali apt)`
```bash
# MAX: full range, batch+ulimit+tries tuned, random order, gentle inter-batch interval, scope-excluded, then survivors to nmap SAFE vuln scripts after '--':
rustscan -a clean-ips.txt -r 1-65535 -b 1500 -t 1500 --tries 3 -u 5000 --scan-order random --interval 50 -e 9100 -x 10.0.0.0/8,169.254.0.0/16 --accessible -- -sV --version-all -sC --script "vuln and not (dos or intrusive)" -Pn -n --open --reason --max-rate 400 -oA rustscan-nmap

# Fast ports-only inventory (NO nmap step): -g greppable, or --scripts none:
rustscan -a clean-ips.txt -r 1-65535 -b 1500 -t 1500 -u 5000 -g
```
**Flags:**
- -a / --addresses — hosts/IPs/CIDRs or a file
- -p / --ports — explicit comma-separated ports
- -r / --range — port range start-end (e.g. 1-65535); conflicts with --ports
- -b / --batch-size — concurrent sockets (default 4500); primary speed/politeness dial
- -t / --timeout — ms before a port is deemed closed (default 1500)
- --tries — attempts per port before giving up (default 1; 0 is auto-corrected to 1)
- -u / --ulimit — raise the OS file-descriptor limit so -b can actually run (Unix only)
- --interval <MS> — forced wait between port batches (default 0); the politeness/rate dial
- --scan-order — Serial (ascending) or Random port order (default serial, case-insensitive)
- -e / --exclude-ports — ports to skip (e.g. fragile 9100 printers)
- -x / --exclude-addresses — comma-sep IPs/CIDRs to skip (scope guard, Floor)
- --scripts none|default|custom — none == ports-only (skips nmap); custom reads the config-file nmap command (default = default)
- --udp — UDP scan mode; --closed — also report refused/closed ports
- -g / --greppable — ports-only output, SKIPS the nmap step
- --accessible — screen-reader-friendly output; --no-banner — hide the ASCII banner
- --top — scan nmap's top 1000 ports (boolean flag, not a count)
- --resolver — custom DNS resolver
- -n / --no-config — ignore the config file; -c / --config-path — custom config
- -- — everything after is passed verbatim to nmap (the service/vuln stage)
**Notes:** -b is bounded by the ulimit; a batch above the fd limit silently clamps - pair -b with -u. RustScan warns a high batch can harm fragile servers, so keep -b modest on bug-bounty origins, add --interval for a gentle inter-batch wait, and let nmap --max-rate throttle the deep pass. -g (greppable) and --scripts none both mean 'no nmap step'; the '-- nmap' passthrough is only honoured when the nmap step runs (default scripts), so don't combine -g with a '-- ...' tail. Everything after -- is raw nmap, so put -sV/-sC/--script/-oA there. Use -x to drop out-of-scope / RFC1918 ranges.

### `tlsx`
*TLS grabber over the open 443/8443 ports: pulls cert SAN/CN/org, negotiated version+cipher, supported-version/cipher enumeration, JARM/JA3 fingerprints and misconfig flags. SAN/CN mining feeds brand-new hostnames and sibling TLDs back into recon.*
- **Install:** `go install -v github.com/projectdiscovery/tlsx/cmd/tlsx@latest`
```bash
# BROAD grab (auto engine, widest compat) - SAN/CN/org, versions, cipher + version/cipher enum, all misconfig flags, full chain, weak-protocol probe:
tlsx -l clean-ips.txt -p 443,8443,9443 -sm auto -san -cn -so -tv -cipher -ve -ce -ct all -hash sha256 -se -cert -tc -vc -wc -ex -ss -mm -re -un -sa -min-version ssl30 -r resolvers.txt -c 100 -timeout 10 -retry 3 -delay 100ms -j -o tlsx.json -silent

# FINGERPRINT pass - ja3/client-hello/server-hello REQUIRE the ztls engine:
tlsx -l clean-ips.txt -p 443 -sm ztls -jarm -ja3 -ch -sh -j -o tlsx-fp.json -silent

# Harvest just the unique hostnames from certs to feed back into subdomain recon:
tlsx -l clean-ips.txt -p 443 -san -cn -resp-only -silent | anew recon/hostnames.txt
```
**Flags:**
- -u / -l / -p — inline hosts / host file / ports (default 443)
- -sm / -scan-mode — TLS lib: ctls, ztls, openssl, auto (default auto; ja3/-ch/-sh need ztls)
- -san / -cn / -so — show cert Subject-Alt-Names / Common-Name / Organization (hostname goldmine)
- -tv / -cipher — negotiated TLS version / cipher
- -ve / -version-enum, -ce / -cipher-enum, -ct / -cipher-type all|secure|insecure|weak — enumerate supported versions / ciphers / by class
- -jarm / -ja3 — JARM / JA3 server fingerprints (stack identification)
- -hash md5|sha1|sha256 / -se / -cert / -tc — cert fingerprints / serial / PEM / full chain in JSON
- -wc — wildcard cert; -ex / -ss / -mm / -re / -un — expired / self-signed / mismatched / revoked / untrusted cert flags
- -min-version / -max-version ssl30..tls13 — clamp accepted TLS; set -min-version ssl30 to surface weak-protocol support
- -sa / -scan-all-ips — probe every IP behind a host
- -vc / -verify-cert — verify the server certificate
- -c — concurrency (default 300); -timeout (default 5s) / -retry (default 3) / -delay (e.g. 100ms, per-thread politeness)
- -r / -resolvers — custom resolvers
- -ch / -sh — include client-hello / server-hello in JSON (ztls only)
- -j / -json — JSONL; -ro / -resp-only — print only TLS response data; -o — output file; -silent
**Notes:** -ja3, -client-hello (-ch) and -server-hello (-sh) require the ztls engine - the default 'auto' mode will NOT emit them, so run a dedicated -sm ztls pass for fingerprints. Cert SAN/CN scraping is the highest-value by-product of this phase: pipe -san -cn -resp-only into anew to discover hostnames and sibling TLDs the subdomain phase missed, then re-run resolution on them. -ve/-ce enumeration opens many handshakes per host - add -delay and keep -c modest on bug-bounty origins.

### `asnmap`
*Resolve an org name / domain / ASN / IP to the owning BGP CIDR ranges - the top of the IP-space funnel. Output is CIDRs, one per line, ready for mapcidr/dnsx/naabu.*
- **Install:** `go install -v github.com/projectdiscovery/asnmap/cmd/asnmap@latest`
```bash
# Org + domain + ASN -> CIDRs (incl. IPv6), JSON record kept:
asnmap -d target.com -silent -v6 -j -o asn.json
asnmap -org 'TARGET ORG' -silent

# Chain straight into a scan (README-blessed): ASN -> ranges -> dnsx
echo AS13335 | asnmap -silent | mapcidr -aggregate -silent | dnsx -silent
```
**Flags:**
- -a / -asn — look up an ASN (AS13335 or 13335)
- -i / -ip — look up the ASN/range owning an IP
- -d / -domain — resolve a domain to its owning CIDRs
- -org — resolve an organization name to CIDRs (long form only)
- -f / -file — read targets from a file (also reads stdin)
- -v6 — include IPv6 CIDRs in output
- -j / -json — JSON output; -c / -csv — CSV (NOT a count flag)
- -r / -resolvers — custom resolvers; -p / -proxy — proxy list; -t / -threads — concurrency (default 10)
- -auth — configure the required PDCP API key interactively; -config — config-file path
- -o / -output — file; -silent — CIDRs only; -up / -update — self-update
**Notes:** GOTCHA (confirmed in current README): the CLI REQUIRES a ProjectDiscovery (PDCP) API key - set PDCP_API_KEY or run 'asnmap -auth', or lookups fail. SCOPE GOTCHA: an ASN/org range contains IPs the program may not own or authorize - never pipe a whole ASN into a scanner blind; intersect the CIDRs with the engagement scope first (mapcidr -fi/-mi). Default output is plain CIDR, so it drops directly into mapcidr/naabu/dnsx. Input can also come from stdin.

### `mapcidr`
*CIDR/IP arithmetic between asnmap and the scanners: aggregate scattered IPs into minimal subnets, expand CIDRs to host lists, slice big ranges into chunks, drop network/broadcast addresses, shuffle to spread load, and intersect against scope.*
- **Install:** `go install -v github.com/projectdiscovery/mapcidr/cmd/mapcidr@latest`
```bash
# Aggregate asnmap CIDRs to the minimum set:
mapcidr -cl asn-cidrs.txt -aggregate -silent -o agg.txt

# Expand -> hosts, skip .0/.255, shuffle for even load, slice by 256 hosts, into dnsx/naabu:
mapcidr -cl agg.txt -sbh 256 -skip-base -skip-broadcast -si -silent -o scan-hosts.txt

# Intersect the aggregated space against the scope allow-list, then count before committing:
mapcidr -cl agg.txt -mi in-scope.txt -silent -o in-scope-hosts.txt
mapcidr -cl in-scope-hosts.txt -count -silent
```
**Flags:**
- -cl / -cidr — input CIDRs/IPs/file (also stdin)
- -a / -aggregate — collapse into the minimum covering subnets; -aa / -aggregate-approx — approximate aggregate of sparse IPs
- -sbc — slice into N sub-CIDRs; -sbh — slice into chunks of N hosts each
- -c / -count — count IPs in the input (sanity-check scope size)
- -skip-base — drop .0 network addresses; -skip-broadcast — drop .255
- -si / -shuffle-ip — randomize IP order (spread load across a range, politeness)
- -sp / -shuffle-port — randomize IP:Port order
- -mi / -match-ip — keep ONLY matching IPs/CIDRs (scope allow-list); -fi / -filter-ip — DROP matching IPs/CIDRs (scope deny-list)
- -f4 / -filter-ipv4 — DROP IPv4 from output (leaves IPv6); -f6 / -filter-ipv6 — DROP IPv6 (leaves IPv4)
- -t4 / -to-ipv4, -t6 / -to-ipv6 — convert addresses to that family's format
- -s / -sort ascending, -sr / -sort-reverse descending; -o — output; -silent — results only
**Notes:** CORRECTION vs common belief: -f4/-f6 FILTER OUT (drop) that address family - -f4 removes IPv4 and leaves IPv6, not 'keep IPv4'. To intersect with scope, use -mi against an in-scope file (allow) and -fi against an out-of-scope file (deny). Use -count first to see how many addresses an aggregated ASN really is before scanning - the cheap guard against queueing millions of hosts. -si (shuffle) spreads probes across a subnet instead of hammering consecutive addresses, politer and better at dodging per-host rate limits.

### `hakip2host`
*Reverse the IP->hostname direction: takes IPs on stdin and returns associated domains via PTR records and TLS cert CN/SAN. Discovers virtual-hosts and in-scope names bound to an IP that forward DNS never revealed - feeds back into recon.*
- **Install:** `go install github.com/hakluke/hakip2host@latest`
```bash
# Expand ASN CIDRs to IPs and recover every hostname bound to them:
mapcidr -cl asn-cidrs.txt -silent | hakip2host | tee ip2host.txt

# From already-resolved clean IPs, pull cert/PTR hostnames and ring-fence back to recon:
cat clean-ips.txt | hakip2host | tee ip2host.txt
```
**Flags:**
- (stdin) — reads IP addresses line-by-line from standard input; no target flags
- [DNS-PTR] — output line: hostname from a reverse-DNS PTR lookup
- [SSL-CN] — output line: Common-Name pulled from the IP's TLS certificate
- [SSL-SAN] — output line: Subject-Alt-Name host from the TLS certificate
- --help — the tool's only documented option switch is its help menu
**Notes:** No scan flags - it is a pure stdin->stdout enricher, BUT the SSL-CN/SSL-SAN lookups open real TLS connections to each IP (light outbound traffic), so throttle upstream (mapcidr -si, or split the IP list) and keep it inside scope. Output is prefixed ([DNS-PTR]/[SSL-CN]/[SSL-SAN]); strip the prefix and anew into the hostname pool, then re-resolve and re-scope. Pairs naturally with tlsx (both mine cert SAN/CN) - hakip2host is the lighter, PTR-inclusive sweep.

### `nuclei`
*ADDED. ProjectDiscovery's templated scanner - the Floor-safer, PD-native successor to nmap --script=vuln for this phase. Feed it the naabu/masscan open host:port survivors and run the network/ and ssl/ template dirs (plus matched CVE templates) with a hard rate limit and dos/intrusive/fuzz tags excluded.*
- **Install:** `go install -v github.com/projectdiscovery/nuclei/v3/cmd/nuclei@latest  (then: nuclei -update-templates)`
```bash
# Templated service/TLS vuln pass on the OPEN host:port set, dos/intrusive/fuzz EXCLUDED, rate-limited for the no-DoS Floor:
nuclei -l naabu-open.txt -t network/ -t ssl/ -tags network,ssl,cve -etags dos,intrusive,fuzz,fuzzing,bruteforce -severity low,medium,high,critical -rl 50 -rld 60 -c 25 -timeout 10 -retries 2 -stats -je nuclei-net.jsonl -o nuclei-net.txt

# Refresh templates first (pulls the community template repo):
nuclei -update-templates
```
**Flags:**
- -l / -list — file of targets (host:port lines from naabu/masscan); -u / -target — inline target
- -t / -templates — template file or dir (network/, ssl/, http/, cves/ ...)
- -tags — only run templates carrying these tags; -etags / -exclude-tags — DROP these tags (dos,intrusive,fuzz,fuzzing,bruteforce = Floor-unsafe)
- -severity / -s — only run/report these severities
- -rl / -rate-limit — max requests/sec (default 150); THE politeness throttle (lower it)
- -rld / -rate-limit-duration — window the rate limit applies over
- -c / -concurrency — parallel templates (default 25); -bs / -bulk-size — hosts per template
- -timeout / -retries — per-request tuning
- -eid / -exclude-id — drop templates by id; -itags / -include-tags — force-include an otherwise-excluded tag
- -stats — live progress; -o — plain output; -je / -jsonl-export — JSONL findings; -j/-jsonl — stream JSON
- -interactsh-server — OOB (SSRF/blind) correlation endpoint; -ni / -no-interactsh to disable
- -as / -automatic-scan — wappalyzer-driven template selection; -nt / -new-templates — only templates added since last update
- -update-templates / -ut — refresh the template store; -duc — disable update check
**Notes:** Nuclei is the ProjectDiscovery-native vuln-script layer for this phase. In P5 point it at network/ and ssl/ templates with the OPEN host:port set from naabu/masscan - the http/ and cves/ templates belong to the web-fingerprint phase (feed them httpx output there). ALWAYS run -update-templates first (a stale store misses recent CVEs) and ALWAYS exclude -etags dos,intrusive,fuzz,fuzzing,bruteforce to stay inside the Floor's no-DoS line; keep -rl low on bug-bounty origins. Output is candidate leads - validate against the per-class oracle, never report nuclei INFO/matches as findings. Keep the operator in the loop; do not auto-fire a broad template run.

**Chaining.** Phase pipeline (each stage is operator-fired, under scope, behind the proxy):

(1) IP-space expansion: asnmap -d/-org/-a (needs PDCP_API_KEY) -> CIDRs -> mapcidr -aggregate -> (mapcidr -count sanity check) -> mapcidr -skip-base -skip-broadcast -si -> host list. Intersect with scope FIRST: mapcidr -mi in-scope.txt (allow) and/or -fi out-of-scope.txt (deny) BEFORE anything leaves.
(2) Resolve: P4's dnsx -a -resp-only turns subdomains.txt into resolved-ips.txt (`dnsx -l subdomains.txt -a -resp-only -silent`).
(3) STRIP CDN (mandatory gate): `cat resolved-ips.txt | cdncheck -e -silent -o clean-ips.txt`. Only clean-ips.txt is ever scanned at full range.
(4) Fast port sweep on clean-ips.txt: naabu (hub) OR masscan (huge ranges) OR rustscan (speed+nmap in one). Carry a scope-exclude file through (naabu -ef, rustscan -x, masscan --excludefile); naabu -exclude-cdn is the belt-and-suspenders net.
(5) Deep pass on the OPEN survivors only: naabu -nmap-cli / rustscan -- / or feed the open set to `nmap -sV -sC --script "vuln and not (dos or intrusive)" --script vulners` OR to `nuclei -t network/ -t ssl/ -etags dos,intrusive,fuzz,fuzzing,bruteforce -rl 50` (PD-native, rate-limited). Never run nmap vuln or nuclei on the raw subdomain list.
(6) Enrich + loop back: tlsx (-san -cn, plus an -sm ztls jarm/ja3 pass) and hakip2host on the live IPs -> new hostnames -> `anew recon/subdomains.txt` -> re-feed P4 resolution and this phase.

One-liner handoff that embodies the phase:
dnsx -l subdomains.txt -a -resp-only -silent | cdncheck -e -silent | naabu -top-ports 1000 -rate 1000 -c 50 -exclude-cdn -verify -silent -oA naabu-ports -nmap-cli 'nmap -sV -sC --script "vuln and not (dos or intrusive)" -Pn -n --open --max-rate 300 -oA nmap-vuln'

Output of this phase -> next phase: open host:port + service/version banners -> fingerprinting/triage (tech-stack cards, swagger/API discovery, httpx->nuclei http/ templates), nmap/nuclei vuln hits -> candidate leads (validate, never report as-is), tlsx/hakip2host hostnames -> re-run subdomain/resolution.

**One-shot (phase):**
```bash
dnsx -l subdomains.txt -a -resp-only -silent | cdncheck -e -silent | naabu -top-ports 1000 -rate 1000 -c 50 -retries 3 -exclude-cdn -verify -ef out-of-scope.txt -silent -oA naabu-ports -nmap-cli 'nmap -sV --version-all -sC --script "vuln and not (dos or intrusive)" --script vulners --script-args mincvss=7.0 -Pn -n --open --reason -T3 --min-rate 200 --max-rate 400 --max-retries 2 --host-timeout 30m -oA nmap-vuln'
```

---

## P6 · Internet-wide search engines, fingerprinting & visual triage

Pivot the known estate against internet-scan datasets, fingerprint tech, pivot on favicon hashes and TLS certificates, and screenshot+triage the whole live set.

> **⚠ Floor caveats for this phase**  
> - gowitness scan - ACTIVE headless-Chrome requests to every host; the full-set screenshot is the main DoS-adjacent step. Made safe: --threads 6 cap + proxy on + treat as scoped traffic (never flood).
> - httpx -screenshot/-td/-tls-grab pass - ACTIVE to every host. Made safe: -rl 50 rate cap + -t 40 + proxy on.
> - tlsx - ADDED, ACTIVE raw-TLS connection to every host:443, has NO -rl flag. Made safe: -c (concurrency) is the only throttle, keep modest; note traffic manually since a Burp HTTP proxy won't capture raw TLS.
> - whatweb -a 4 - aggressive, can DoS/trip WAFs. Made safe: standardised on -a 3 + --wait 1 politeness companion; caveat noted against -a 4.
> - webanalyze -crawl - adds extra requests per host. Made safe: pinned at -crawl 1 with a scope caveat.
> - aquatone / EyeWitness - ACTIVE screenshot passes. Made safe: -threads 5 / --threads 5 + --delay/--jitter politeness + -proxy through Burp.
> - EyeWitness default-cred matching - could lead to authenticating with non-issued credentials. Caveat added: signposts only, floor forbids reuse.
> - Netcraft historical origin IPs - may be out-of-scope shared hosting. Caveat added: validate ownership before treating as in-scope.
> - uncover engines binaryedge/odin REMOVED - invalid names (not a floor breach but would error); replaced with supported publicwww/hunterhow.

### `shodan`
*Passive internet-scan pivot: query Shodan's banner dataset by org/ssl/favicon/html/net filters, facet-summarise an estate, bulk-download+parse, and pull per-IP history. No packets reach the target.*
- **Install:** `pip install -U shodan && shodan init <APIKEY>`
```bash
# MODE 1 - max-field search (one row per host, pipe-separated, 1000 hosts):
shodan search --fields ip_str,port,hostnames,org,isp,asn,product,version,transport,os,location.country_code,http.title,http.server,http.favicon.hash,ssl.cert.subject.CN,ssl.jarm,tags --separator '|' --limit 1000 --no-color 'org:"Target, Inc." ssl:"Target" http.favicon.hash:116323821 http.html:"Copyright Target" port:443 -hostname:akamai'
# MODE 2 - facet/stats estate summary (facets live on stats/count, NOT search; stats also takes --limit and -O for CSV):
shodan stats --facets country:20,port:50,org:20,asn:20,http.component:30,ssl.version:10,vuln:100 --limit 100 'org:"Target, Inc."'
shodan count 'org:"Target, Inc." port:443'            # credit-free total
# MODE 3 - bulk download then offline parse to CSV (filename is 1st arg, writes <name>.json.gz; --limit -1 = everything):
shodan download --limit 100000 target_raw 'org:"Target, Inc." net:1.2.3.0/24'
shodan parse --fields ip_str,port,hostnames,org,product,http.title,http.favicon.hash --separator , --filters port:443,product:nginx target_raw.json.gz
# MODE 4 - per-IP history/banners (TSV):
shodan host --history --format tsv 1.2.3.4
```
**Flags:**
- --fields F1,F2 - exact banner keys to emit (dot-paths like ssl.cert.subject.CN, http.favicon.hash); buys one dense line per host
- --separator X - field delimiter (default tab); pick '|' when values contain commas
- --limit N - max hosts (search/download/stats); search pages cost 1 query credit per 100 past the first; download --limit -1 pulls all
- --no-color - strip ANSI so output pipes cleanly into awk/jq
- --facets field:count,... (stats/count only) - top-N breakdown per field across the whole result set, no per-host rows; stats also accepts --limit and -O/--filename to dump the facet table to CSV
- download <name> <query> - first positional is the OUTPUT file (writes <name>.json.gz), not the query - classic footgun; default limit is 1000
- parse --fields/--separator/--filters - convert a .json.gz to CSV; --filters key:val post-filters rows offline (free)
- host --history - every banner collected for the IP over time (origin-IP/age pivot); --format tsv for machine output
**Notes:** Passive - Shodan answers from its own scans, zero traffic to target, so desk-safe under any scope. search/download burn query credits; count/stats and host-lookup of an already-indexed IP are free. Facets are a stats/count feature - `shodan search` has NO --facets (but stats DOES take --facets + --limit). http.favicon.hash is the MMH3 of the base64-encoded favicon; feed hashes straight into MODE 1 to find siblings.

### `censys`
*Second passive scan dataset - strongest for TLS-certificate and service pivots that Shodan misses; different crawl model, so it catches different hosts.*
- **Install:** `pip install censys && censys config   (legacy) ;  pip install censys-platform && cencli config   (new) (verify)`
```bash
# NEW Platform CLI (cencli) - verify flags on your build:
cencli search --fields host.ip,host.services.port,host.services.service_name,host.location.country,host.autonomous_system.asn,host.services.tls.certificates.leaf_data.subject.organization --max-pages -1 --page-size 100 -O json "host.services.port: 443 and host.services.tls.certificates.leaf_data.subject.organization: \"Target\""   # (verify: exact flag spellings drifted in v3 Platform CLI)
# LEGACY v2 CLI (censys):
censys search --index-type hosts --fields ip services.port services.service_name services.tls.certificates.leaf_data.subject.organization --pages -1 --output censys_hosts.json 'services.tls.certificates.leaf_data.subject.organization:"Target"'
censys view 1.2.3.4 -o censys_host.json   # full per-host record
```
**Flags:**
- --fields / -f - dot-path fields to return (TLS leaf subject org is the estate-correlation gold)
- --max-pages / --pages -1 - page through ALL results (default 1 page = 100)
- --page-size / -n - results per page (max 100)
- -O / --output json - machine-readable dump for jq
- --index-type hosts|certs (legacy) - search the host index vs the certificate index (cert index finds every SAN of an org)
- view <ip> - full service record for one host
**Notes:** Two CLIs coexist and clash - legacy `censys` (v2 API, key+secret) vs new Platform `cencli`; flags differ, so check which is installed. Passive dataset query, desk-safe. The certificate index is the real power: it enumerates every SAN tied to an org's certs, re-seeding P1 subdomain enum. (verify) markers kept because the Platform CLI flag names are still shifting.

### `uncover`
*One-shot fan-out across every scan engine (Shodan+Censys+FOFA+Quake+ZoomEye+Hunter+Netlas+CriminalIP+PublicWWW+HunterHow) from a single query, emitting ip:port ready to pipe into httpx.*
- **Install:** `go install -v github.com/projectdiscovery/uncover/cmd/uncover@latest`
```bash
# MODE 1 - same query, all SUPPORTED engines at once, JSONL + rate-limited:
echo 'org:"Target"' | uncover -e shodan,censys,fofa,quake,zoomeye,hunter,netlas,criminalip,publicwww,hunterhow -f ip:port -l 500 -rl 10 -json -o uncover_all.jsonl -v
# MODE 2 - native per-engine syntax in ONE run (each engine its own dialect):
uncover -shodan 'org:"Target"' -censys 'services.tls.certificates.leaf_data.subject.organization:"Target"' -fofa 'org="Target"' -quake 'Target' -zoomeye 'org:"Target"' -json -o uncover_native.jsonl
# MODE 3 - feed live hosts straight into httpx (ip:port default; httpx infers http/https - do NOT pass a 'https://ip:port' template, it is not a valid field):
echo 'org:"Target"' | uncover -e shodan,fofa,quake -rl 10 -silent | httpx -silent -td -title -sc
```
**Flags:**
- -e engines - comma list of engines to hit with the shared query (-q / stdin). VALID engines: shodan, shodan-idb, censys, fofa, quake, hunter, zoomeye, netlas, criminalip, publicwww, hunterhow. binaryedge/odin are NOT supported and error out
- -shodan/-fofa/-censys/-quake/-zoomeye/-hunter/-netlas/-criminalip ... - give each engine its OWN native query string in one invocation
- -f field - output field(s): ip, port, host, or ip:port (default). NOT an arbitrary template, and 'url' is not a field - pipe ip:port into httpx and let it add the scheme
- -l limit - max results per engine (default 100)
- -rl / -rlm - requests per second / per minute - the politeness throttle against the engines' APIs (keep it set under scope)
- -json - JSONL with source engine + metadata; -r/-raw dumps each API's raw response
- -v - show which engine each hit came from; -silent - results only
**Notes:** Passive aggregation. Each engine is silently skipped unless its API key sits in ~/.config/uncover/provider-config.yaml (or env); 'no results from censys' often means an unconfigured key, not an empty dataset. shodan-idb is the one engine that works keyless. This is the fastest way to satisfy 'hit shodan+censys+fofa+quake in one command'.

### `FOFA`
*China-centric scan engine with the richest favicon/icon_hash index - a primary engine for favicon-hash estate correlation alongside Shodan.*
- **Install:** `go install github.com/xiecat/fofax@latest   (verify repo+flags) ; set FOFA email+key in ~/.config/fofax/fofax.yaml`
```bash
# Dedicated CLI (flags verify against your build - fofax flag names drift):
fofax -q 'org="Target" && protocol=="https"' -ffi -fs 1000 -o fofa_hosts.txt          # (verify)
fofax -q 'icon_hash="116323821"' -fs 1000 -o fofa_favicon_siblings.txt                 # favicon pivot (verify)
# Reliable path via uncover (FOFA query dialect uses = and &&):
uncover -fofa 'icon_hash="116323821" || org="Target" || cert="Target"' -f ip:port -l 1000 -rl 10 -json -o fofa.jsonl
# FOFA web query grammar reference: title="", body="", cert="", host="", domain="", icon_hash="", org="", asn="", port=""
```
**Flags:**
- -q query - FOFA dialect: operators are = (match) / == (exact) / && (and) / || (or), values quoted
- -fs size - max results to pull
- -ffi - fetch full host info (title, server, cert) not just ip:port
- icon_hash="..." - FOFA's favicon fingerprint field - the cross-engine complement to Shodan http.favicon.hash
- -o file - write results
**Notes:** Passive. FOFA indexes icon_hash on far more hosts than Shodan for many estates, so run the SAME favicon hash through both. fofax is lightly maintained and its flag names drift - marked (verify); fall back to `uncover -fofa`, which is the dependable path. edoardottt/favirecon (go install github.com/edoardottt/favirecon/cmd/favirecon@latest) is a maintained Go alternative that computes+pivots favicon hashes. FOFA syntax differs from Shodan (= / && vs key:value).

### `ZoomEye & Quake`
*Additional scan datasets (ZoomEye global, Quake China) that catch hosts the others miss; best driven through uncover rather than bespoke CLIs.*
- **Install:** `covered by uncover; ZoomEye also has a python `zoomeye` CLI (verify) if a native run is needed`
```bash
uncover -zoomeye 'org:"Target" +service:"http"' -quake 'Target' -f ip:port -l 500 -rl 10 -json -o zoomeye_quake.jsonl
# ZoomEye query grammar: app:"" ver:"" org:"" hostname:"" ssl:"" port:"" country:""
# Quake query grammar: service:"http" org:"Target" cert:"Target" favicon:"<hash>"
```
**Flags:**
- -zoomeye / -quake (uncover) - native query per engine; both need their API key in uncover's provider config
- ZoomEye app:/ver: - product+version fingerprint fields
- Quake favicon:"<hash>" - Quake's favicon pivot field (third favicon index after Shodan/FOFA)
- -rl 10 - throttle the API calls (politeness)
**Notes:** Passive. No official Quake CLI - uncover is the practical path. Low marginal yield on Western estates but high on APAC-hosted infrastructure; run them, dedupe with anew.

### `Netcraft Site Report`
*Passive hosting/technology intelligence: IP + hosting history (origin-behind-CDN candidates), nameservers, TLS history, first-seen date, and server-side tech - all from Netcraft's own data.*
- **Install:** `no CLI - web service; open in the browser-operator or via WebFetch during desk recon`
```bash
# Desk/browser, operator opens under scope (Netcraft queries its own dataset - no traffic to target):
https://sitereport.netcraft.com/?url=https://target.com
# DNS/host search for an estate:
https://searchdns.netcraft.com/?restriction=site+contains&host=target.com
```
**Flags:**
- sitereport ?url= - full report: hosting history table (prior IPs = pre-CDN origin leads), tech stack, TLS, first-seen
- searchdns ?host= contains - enumerate hostnames Netcraft has seen under a domain
**Notes:** Passive. The hosting-HISTORY table is the prize: a host now behind Cloudflare often lists the real origin IP it used before - a CDN-bypass lead (validate; historical != still live, and may be out of scope if not client-owned). No official API/CLI; treat as a browser/desk pull.

### `httpx`
*The P6 spine - one pass over the live set emits favicon MMH3 hash, Wappalyzer tech, JARM, TLS data, title/server/status, ASN/CDN/IP/CNAME, body hash AND a full-page screenshot, all to JSONL. Active traffic.*
- **Install:** `go install -v github.com/projectdiscovery/httpx/cmd/httpx@latest`
```bash
cat live-hosts.txt | httpx -favicon -td -jarm -tls-grab -title -server -status-code -ip -cname -asn -cdn -hash mmh3 -body-preview -location -method -websocket -json -o p6_httpx.jsonl -screenshot -system-chrome -store-response -srd p6_responses -store-chain -include-response -rl 50 -t 40 -timeout 10 -retries 2 -follow-redirects
# Favicon-only fast pivot pass to harvest hashes for Shodan/FOFA:
cat live-hosts.txt | httpx -favicon -json -silent | jq -r '[.url,.favicon]|@tsv'
```
**Flags:**
- -favicon - MMH3 hash of /favicon.ico (feed directly to shodan http.favicon.hash / FOFA icon_hash)
- -td / -tech-detect - Wappalyzer-dataset tech fingerprint
- -jarm - JARM TLS-server fingerprint (cluster hosts by TLS stack / find siblings)
- -tls-grab - pull full TLS/cert data (SANs, issuer, expiry) inline during the probe - extra estate/cert pivot material
- -hash mmh3 - response-body hash to cluster identical pages (-hash takes md5/mmh3/simhash/sha1/sha256/sha512)
- -asn -cdn -ip -cname - infra fields; -cdn flags Cloudflare/Akamai/WAF so you can prune or hunt origin (see also -ec/-exclude-cdn to skip heavy probing on CDN hosts)
- -body-preview / -bp - first N body chars inline (default 100) - cheap triage signal without storing the full response
- -store-response -srd DIR (=-store-response-dir) / -include-response - persist raw req+resp for evidence/offline grep; -store-chain adds the redirect chain
- -screenshot (=-ss) + -system-chrome - headless full-page capture using local Chrome (lighter than bundled go-rod)
- -rl 50 - requests/sec cap (politeness, default 150); -t 40 threads (default 50); -timeout/-retries bound each request
**Notes:** ACTIVE - this hits every target host. Keep the proxy on, rate-limit (-rl), and treat the screenshot pass as scoped traffic, never a mass hammer. Combines fingerprint + favicon + TLS + visual triage in a single tool, so it is the default P6 engine; gowitness/aquatone are the richer-report alternatives. (NOTE: there is no `-cff` custom-fingerprint flag in httpx - that was an invented flag; use webanalyze -apps for a custom fingerprint DB.)

### `tlsx`
*Active TLS-certificate grabber: pulls SANs, subject-org, issuer, JARM and JA3 from every live host's 443, the cert-pivot engine that re-seeds subdomain enum and correlates hosts to one estate. Active traffic.*
- **Install:** `go install -v github.com/projectdiscovery/tlsx/cmd/tlsx@latest`
```bash
# Grab cert SANs + subject-org + JARM/JA3 + versions from the live set, JSONL, for estate pivot:
tlsx -l live-hosts.txt -san -cn -so -jarm -ja3 -tls-version -cipher -resp-only -json -o p6_tlsx.jsonl -c 50 -silent
# Harvest every SAN to re-seed subdomain enum (feeds back to P1, dedupe with anew):
tlsx -l live-hosts.txt -san -resp-only -silent | anew >> subs-from-certs.txt
# Cluster hosts by JARM to find siblings sharing a TLS stack:
tlsx -l live-hosts.txt -jarm -resp-only -silent | sort | uniq -c | sort -rn
```
**Flags:**
- -l / -u - target list / single host; -p port (default 443)
- -san - Subject Alternative Names (the subdomain-enum re-seed goldmine)
- -cn - certificate Common Name; -so - Subject Organization (estate correlation - which hosts share one org's cert)
- -jarm - JARM server fingerprint; -ja3 - JA3(S) client/server hash (both cluster siblings)
- -tv / -tls-version and -cipher - negotiated protocol + cipher
- -se / -serial and -cert / -certificate - cert serial and full PEM (issuer_dn/cn/org appear in -json output - filter those for issuer pivots)
- -ro / -resp-only - emit only the grabbed value (clean for piping); -j/-json full record; -o output
- -c / -concurrency - the ONLY throttle (no -rl in tlsx) - the politeness lever under scope
- -sm / -scan-mode - auto|ctls|ztls|openssl
**Notes:** ACTIVE - opens a raw TLS connection to every host:443. Because it is raw TLS (not HTTP), a standard Burp HTTP proxy will NOT capture it - note the traffic in the engagement log manually and keep -c modest; treat as scoped traffic. The -so/-san/-jarm triple is the cert-pivot core: subject-org + SANs re-seed P1 subdomain enum and correlate hosts to the same estate; JARM clusters siblings by TLS stack. Validate cert correlations the same way as favicon (shared wildcard/CDN certs cause false positives).

### `webanalyze`
*Standalone Wappalyzer-engine tech fingerprinting over a host list (CMS, framework, server, JS libs, versions) when you want a dedicated tech pass with the current technologies.json.*
- **Install:** `go install -v github.com/rverton/webanalyze/cmd/webanalyze@latest`
```bash
webanalyze -update   # refresh technologies.json first
webanalyze -hosts live-hosts.txt -worker 8 -crawl 1 -output json -silent > webanalyze.json
```
**Flags:**
- -update - download the latest technologies.json fingerprint DB (run first; DB drifts)
- -hosts file - one host per line (-host for a single target)
- -worker N - concurrency (keep modest under scope)
- -crawl 1 - follow one level of links so tech on inner pages is caught, not just the root (adds requests - keep at 1 under scope)
- -output json|csv|stdout - machine output for the finding graph
- -apps file - custom fingerprint DB; -header adds a request header; -silent drops the banner
**Notes:** ACTIVE (fetches each host). Equivalent coverage to `httpx -td`; run it when you want the raw Wappalyzer categories/versions as a standalone artifact, or to load a custom -apps fingerprint DB. -crawl adds requests - keep it at 1 under scope.

### `whatweb`
*Classic deep web fingerprinter with 1800+ plugins - deeper version/plugin detection than Wappalyzer for legacy and CMS stacks.*
- **Install:** `apt install whatweb   (or gem install whatweb)`
```bash
whatweb -a 3 --max-threads 25 --wait 1 --log-json=whatweb.json --log-brief=whatweb.txt -U 'Mozilla/5.0 (recon)' -i live-hosts.txt
```
**Flags:**
- -a 3 - aggression level 3 (heavy: follows a few extra requests); -a 4 is heaviest/noisiest - avoid under scope
- --max-threads N - concurrency cap
- --wait S - seconds between requests per target (politeness/rate-limit companion)
- --log-json / --log-brief - structured + one-line-per-target outputs
- -i file - input host list; -U sets a benign identifying User-Agent
**Notes:** ACTIVE. Use -a 3 with --wait under scope; -a 4 is aggressive and can trip WAFs / breach the no-DoS floor. Strongest on WordPress/Drupal/Joomla and old appliance banners where Wappalyzer is thin.

### `favup (fav-up) / favicon pivot`
*Compute a favicon's Shodan MMH3 hash and pivot it across the internet to find every host serving the same icon - the core shared-infrastructure correlation primitive.*
- **Install:** `git clone https://github.com/pielco11/fav-up && pip install -r fav-up/requirements.txt  (run with python3 -I)`
```bash
# Hash from a live domain (favUp fetches the favicon) and auto-search Shodan:
python3 -I favUp.py --web target.com -sc -o fav_siblings.csv
# Hash from a known favicon URL path:
python3 -I favUp.py --favicon-url https://target.com/assets/favicon.ico -sc -o fav.csv
# Hash from a local favicon file:
python3 -I favUp.py --favicon-file favicon.ico -sc -o fav.csv
# Pivot a KNOWN hash internet-wide (flag spelling verify: --favicon-hash / -fh):
python3 -I favUp.py --favicon-hash 116323821 -sc
# Cross-engine: take the printed favhash and run it in Shodan AND FOFA:
#   shodan search --fields ip_str,port http.favicon.hash:116323821
#   uncover -fofa 'icon_hash="116323821"' -f ip:port
```
**Flags:**
- --web DOMAIN / -w - fetch the favicon from a URL when you don't know its exact path
- --favicon-url URL - fetch+hash the favicon at a known path (README-documented)
- --favicon-file FILE / -ff - hash a locally saved favicon
- --favicon-hash H / -fh - search the whole internet for a known hash (verify short/long spelling on your build)
- -sc / --shodan-cli - reuse the key already set via `shodan init` (no re-entry)
- -k/-kf - supply the Shodan key via stdin / key-file; -o writes results (format from extension)
**Notes:** Passive pivot (queries Shodan). The hash is MMH3 over the base64-encoded favicon bytes (newline-wrapped at 76 chars) - httpx and favUp compute it correctly; a hand-rolled hash that skips the base64/newline step will not match. Also probe apple-touch-icon / manifest / browserconfig.xml icons, not just /favicon.ico. FavFreak and edoardottt/favirecon are batch alternatives. ALWAYS validate a favicon match with TLS SAN + body hash + title before treating two hosts as the same estate - default framework/CDN icons produce mass false positives.

### `nrich`
*Free, keyless bulk enrichment of an IP list via Shodan InternetDB - open ports, CVEs, hostnames, tags - with zero traffic to the targets.*
- **Install:** `cargo install nrich   (or grab the release binary)`
```bash
cat resolved-ips.txt | nrich --output json - > nrich.json   # ports+CVEs per IP
nrich --output shell resolved-ips.txt                          # human grid
```
**Flags:**
- --output json|shell - machine vs human output
- - (stdin) / file - the IP list to enrich
**Notes:** Passive and FREE (InternetDB needs no key, no credits). Fastest way to flag which in-scope IPs already have known-CVE services before you spend a single active request - prioritises the screenshot/hunt order.

### `cdncheck`
*Classify each IP/host as CDN, WAF, or cloud so you can prune CDN edges from the screenshot set and flag true-origin candidates.*
- **Install:** `go install -v github.com/projectdiscovery/cdncheck/cmd/cdncheck@latest`
```bash
cat resolved-ips.txt | cdncheck -resp -cdn -waf -cloud -json -o cdncheck.jsonl
```
**Flags:**
- -cdn/-waf/-cloud - match against each provider category
- -resp - print which provider matched (not just a boolean)
- -json -o - structured output for filtering
**Notes:** Passive (IP-range matching). Screenshotting 500 Cloudflare edges all shows the same WAF page - cdncheck lets you drop them and concentrate the visual pass on real origins. Non-CDN IPs in a mostly-CDN estate are origin-exposure leads.

### `gowitness`
*Headless-Chrome screenshotting of the whole live set into a SQLite/JSONL/CSV-backed searchable report - the richest visual-triage artifact. Active traffic.*
- **Install:** `go install github.com/sensepost/gowitness@latest`
```bash
# MODE 1 - from a file/stdin list (writes DB + JSONL + CSV, screenshots to ./screenshots; use LONG flags - short forms are not all bound in v3):
gowitness scan file -f live-hosts.txt --write-db --write-jsonl --write-csv --write-db-uri 'sqlite://gowitness.sqlite3' --screenshot-path ./screenshots --threads 6 --timeout 60 --delay 3 --save-content --driver chromedp
# MODE 2 - sweep a CIDR directly:
gowitness scan cidr --cidr 1.2.3.0/24 --write-db --threads 6
# MODE 3 - ingest an nmap XML (open http services only; --open/--service-contains verify on your build):
gowitness scan nmap -f nmap.xml --open --service-contains http --write-db
# Browse results:
gowitness report server --db-uri 'sqlite://gowitness.sqlite3'
```
**Flags:**
- scan file|cidr|nmap|nessus|single - v3 split: input source is now a SUBCOMMAND (v2 `gowitness file -f` is gone)
- -f/--file - target list (file or stdin) for `scan file`
- --write-db / --write-db-uri - persist to SQLite/Postgres/MySQL (default --write-db-uri sqlite://gowitness.sqlite3)
- --write-jsonl / --write-csv / --write-stdout - additional output writers (enable several at once)
- --screenshot-path - screenshot dir (default ./screenshots)
- --threads - concurrent Chrome workers (default 6 - the politeness lever); --timeout page timeout secs (default 60)
- --delay - seconds between navigation and capture (default 3; lets SPAs render)
- --driver chromedp|gorod, --chrome-path, --save-content (WARNING: can balloon storage)
- report server --db-uri - serve the searchable HTML gallery from the DB
**Notes:** ACTIVE - real requests to every host; keep --threads low, proxy on, and treat as scoped traffic (the full-set screenshot is the main DoS-adjacent risk - throttle it, never flood). v3 renamed everything under `scan` and uses long --flags - do not copy v2 one-liners, and do not assume -s/-t/-T short forms exist. The SQLite report + `report server` is the searchable triage grid; feed its screenshots to eyeballer.

### `aquatone`
*Alternative screenshotter that clusters visually-similar pages into an HTML report - excellent for eyeballing hundreds of hosts grouped by look. Active traffic.*
- **Install:** `go install github.com/michenriksen/aquatone@latest  (needs Chrome/Chromium)`
```bash
cat live-hosts.txt | aquatone -out ./aquatone -ports large -threads 5 -http-timeout 3000 -screenshot-timeout 30000 -resolution 1440,900 -save-body -proxy http://127.0.0.1:8080
# From nmap/masscan XML:
cat scan.xml | aquatone -nmap -out ./aquatone
```
**Flags:**
- -out DIR - report + screenshots + response bodies output dir
- -ports small|medium|large|xlarge|list - which ports to probe (large = common web+alt ports)
- -threads N - concurrency (politeness lever)
- -http-timeout/-screenshot-timeout - ms bounds per request/capture
- -resolution W,H - screenshot size (1.6x aspect ~1440,900 pairs well with eyeballer)
- -save-body - persist response bodies for offline grep; -nmap parse XML input; -proxy route through Burp
- -session file - reload a saved session to regenerate the HTML report without re-scanning
**Notes:** ACTIVE. Its killer feature is the similarity-clustered report - near-identical pages group together, so a 400-host set collapses to a dozen visual buckets. -proxy keeps evidence through Burp. Unmaintained but still works; gowitness v3 is the modern default.

### `EyeWitness`
*Screenshotter that also captures headers and attempts default-credential matching per detected product - richer per-host context than a bare screenshot. Active traffic.*
- **Install:** `git clone https://github.com/RedSiege/EyeWitness && cd EyeWitness/Python/setup && ./setup.sh (run inside its venv)`
```bash
python3 EyeWitness.py -f live-hosts.txt -d ./eyewitness_report --threads 5 --timeout 15 --delay 2 --jitter 3 --prepend-https --no-prompt --resume ./eyewitness_report/ew.db
# From nmap XML:
python3 EyeWitness.py -x nmap.xml -d ./eyewitness_report --no-prompt
```
**Flags:**
- -f file - URL/host list; -x nmap.xml - parse an nmap scan; --single URL - one target
- -d DIR - report directory (contains ew.db)
- --threads N / --timeout S - concurrency and per-host wait
- --delay / --jitter - fixed + randomised gap between requests (politeness / WAF-evasion)
- --prepend-https - try https:// for bare hosts; --no-prompt - fully unattended
- --resume ew.db - continue an interrupted run from its database
- --proxy-ip/--proxy-port - route through Burp
**Notes:** ACTIVE. Pick EyeWitness over gowitness when you want captured headers + default-cred signposting per host. --delay/--jitter are the scope-politeness knobs; --resume survives timeouts on big sets. Needs Chromium/Firefox + its venv. (Default-cred matching only flags candidates - the floor still forbids actually authenticating with any credential the target didn't issue you.)

### `eyeballer`
*ML triage of a screenshot directory - labels each capture login-page / webapp / custom-404 / old-looking / parked so the operator opens the interesting 10% first instead of scrolling a 500-image grid.*
- **Install:** `git clone https://github.com/BishopFox/eyeballer && pip install -r requirements.txt, then download the pretrained weights .h5 from the repo Releases (run python3 -I)`
```bash
python3 -I eyeballer.py --weights bishop-fox-pretrained-v3.h5 predict ./screenshots/
# -> writes results.html (browsable) + results.csv (machine); sort CSV by old-looking/login desc
```
**Flags:**
- --weights FILE.h5 - the pretrained model (download separately from the repo's Releases; required)
- predict DIR|FILE.png - classify a directory of screenshots or a single image
- results.html / results.csv - browsable + machine-readable label output
- train / evaluate - retrain or score the model (not needed for triage)
**Notes:** Offline/desk (operates on images already captured - no target traffic). Labels: old-looking (often most vulnerable), login-page (hidden functionality), webapp (real app to test), custom-404 (ignore), parked (drop from scope). Best on ~1.6x aspect screenshots (1440x900), which is why aquatone/gowitness defaults suit it. Latest weights file is bishop-fox-pretrained-v3.h5 (added the 'parked' label); it is not bundled and needs the TensorFlow stack.

**Chaining.** P6 consumes live-hosts.txt + resolved-ips.txt from P1-P5 (dnsx/httpx). Two lanes run in parallel. PASSIVE lane (desk-safe, no target traffic): feed org/ssl/cert strings into shodan + censys + uncover (-e with the SUPPORTED engine list only: shodan,censys,fofa,quake,zoomeye,hunter,netlas,criminalip,publicwww,hunterhow - NOT binaryedge/odin) + FOFA + ZoomEye/Quake + Netcraft; `nrich` enriches the IP list keyless; collect every new ip/host and `anew >> live-hosts.txt`, then re-resolve new names with dnsx. Favicon sub-loop: `httpx -favicon` (or favUp) harvests MMH3 hashes -> run each hash through `shodan http.favicon.hash:` AND `uncover -fofa 'icon_hash='` AND Quake favicon -> new siblings -> validate with TLS SAN + body hash before adding -> anew back into the set (recursive, re-seeds P1). TLS-cert sub-loop (active but light): `tlsx -san -so -jarm` over the live set harvests every cert SAN (re-seeds P1 subdomain enum via anew) and subject-org (correlates hosts to one estate); JARM/JA3 clusters siblings. ACTIVE lane (operator-fired, proxy on, rate-limited): run `cdncheck` to drop CDN edges and flag origins, then the single httpx fingerprint+screenshot pass (or gowitness/aquatone/EyeWitness for the richer report) over the deduped live set; webanalyze/whatweb add deep tech detail. Finally `eyeballer predict ./screenshots/` triages the whole capture grid offline into login/webapp/old-looking buckets. Output: an enriched live-hosts set + per-host tech/favicon/TLS/screenshot record + a ranked visual triage list that hands P7+ the highest-signal hosts to hunt first.

**One-shot (phase):**
```bash
cat live-hosts.txt | httpx -favicon -td -jarm -tls-grab -title -server -status-code -ip -cname -asn -cdn -hash mmh3 -body-preview -json -o p6_httpx.jsonl -screenshot -system-chrome -store-response -srd p6_responses -rl 50 -t 40 -timeout 10 -retries 2 && jq -r 'select(.favicon!=null and .favicon!="")|.favicon' p6_httpx.jsonl | sort -u | while read h; do echo "pivot favicon $h -> shodan http.favicon.hash:$h | fofa icon_hash=\"$h\""; done
```

---

## P7 · URL & JS harvesting, crawling & classification

Harvest the union of historical (archive) and live (crawled) URLs plus every JavaScript asset, extract endpoints/params/secrets from that JS, then dedupe and classify the whole URL set into per-vuln-class candidate lists ready for the operator to fire under scope, behind a proxy. Passive archive pulls (gau/waybackurls/waymore/urlfinder) are low-traffic to the target (they query archive/index services, not the target); live crawlers (katana/gospider/hakrawler) and JS-resolvers (xnLinkFinder/getJS/subjs) touch the target — always rate-limited, proxied, and scope-filtered before firing. Note a practical Floor gap: subjs and getJS have NO proxy flag, so their live fetches can bypass Burp unless you force HTTPS_PROXY/HTTP_PROXY env and verify in Burp, or skip their fetch and derive .js URLs from katana (which IS proxied). Everything below is reference text for a later authorized run; no host is contacted during document authoring.

> **⚠ Floor caveats for this phase**  
> - subjs: draft's `-proxy http://127.0.0.1:8080` is INVENTED (subjs has no proxy flag) — an active page-fetch that bypasses Burp. Made safe: prefix HTTPS_PROXY/HTTP_PROXY env and verify traffic in Burp, or derive .js URLs from katana's proxied crawl instead. (Floor §7)
> - getJS: draft's `--insecure` is INVENTED and getJS has no proxy flag; `-resolve` actively requests each JS URL off-proxy. Made safe: same HTTPS_PROXY-env + Burp-verify handling, or omit -resolve and let the later proxied curl|jsluice confirm liveness. (Floor §7)
> - katana -aff (auto-form-fill) SUBMITS forms — on an authenticated session it can create/mutate state. Removed from the default command; flagged as drop-on-sensitive-apps. (Floor §4 no-destructive-actions)
> - katana default -rl is 150 req/s (aggressive) — the hardened command pins -rl 100 -rd 1 as the rate-limit/politeness companion. (Floor §4 no resource-exhaustion)
> - hakrawler has no rate-limit flag — politeness gated by a LOW -t (dropped to 5 from the draft's 10) plus upstream pacing. (Floor §4)
> - gau --mc/--mt were WRONGLY flagged by the draft as a traffic/scope hazard; corrected to passive archive-index filters (no Floor impact) so the operator isn't scared off a safe, useful knob.
> - All passive archive tools (gau/waybackurls/waymore/urlfinder) return out-of-scope sibling hosts — scope-filter with unfurl/grep BEFORE any active tool touches them; scope is locked at launch and no harvested URL widens it. (Floor §1)
> - Secrets surfaced by jsluice/SecretFinder/waymore -mode R are report-only — never reused to authenticate. (Floor §3)
> - httpx live-check and urlfinder given -rl to avoid hammering during the handoff/liveness step. (Floor §4)

### `gau`
*Passive historical URL pull from Wayback + Common Crawl + OTX(AlienVault) + URLScan. Fast, keyless, widest archive net for a known apex.*
```bash
gau --subs --providers wayback,commoncrawl,otx,urlscan --threads 10 --retries 3 --timeout 60 --proxy http://127.0.0.1:8080 --o gau_raw.txt target.com
```
**Flags:**
- --subs — include subdomains of the target (widens archive coverage; core operator ask)
- --providers wayback,commoncrawl,otx,urlscan — turn on ALL four archive sources at once (default omits some)
- --threads 10 — worker concurrency; this is the ONLY concurrency knob (gau has no --rate-limit flag) — keep low
- --retries 3 — retry transient archive-side failures
- --timeout 60 — per-request timeout for slow Common Crawl index reads
- --from / --to YYYYMM — bound the archive window (change-watch / recent-feature hunting)
- --fp — remove different parameters of the same endpoint (pre-dedupe)
- --blacklist png,jpg,css,woff,svg,ico — drop static noise at source
- --mc / --mt — match on status codes / mime-types; --fc / --ft — filter them out. These operate on the status/mime columns the archive CDX index already returns — they are PASSIVE index filters, not a live fetch of each URL (CORRECTED: earlier draft wrongly claimed --mc/--mt turn gau into a live fetcher; official docs describe them only as match lists)
- --proxy http://127.0.0.1:8080 — route archive queries through Burp (http:// or socks5://); keeps the evidence trail consistent (Floor §7)
- --config ~/.gau.toml — alternate config file (where OTX/URLScan API keys live)
- --o gau_raw.txt — write results; --json for structured objects
**Notes:** Keyless and passive by default — safe archive recon. OTX/URLScan API keys in ~/.gau.toml deepen results (missing = quietly shallower, not an error). --mc/--mt/--fc/--ft are passive archive-index filters (NOT a live fetch) — safe to use in harvest. Pipe output straight into anew.

### `waybackurls`
*Wayback-Machine-only URL pull; smallest/fastest, best as a redundant source alongside gau (different parsing catches URLs gau misses).*
```bash
waybackurls -dates target.com | anew wayback_raw.txt
```
**Flags:**
- -dates — prefix each URL with its archive timestamp (sort by recency / spot newly-archived paths)
- -no-subs — restrict to the exact host (omit it to KEEP subdomains, the wider default)
- -get-versions — list every archived snapshot URL of a given page (diff old vs new source)
**Notes:** Reads a domain as arg or a list on stdin (`cat apexes.txt | waybackurls`). Pure Wayback — run it AND gau; union via anew. Low target traffic (hits archive.org, not the target). No proxy flag; set HTTPS_PROXY env if you need the query in Burp (it only hits archive.org, so optional).

### `waymore`
*Deepest archive pull of all — Wayback + Common Crawl (all index collections) + AlienVault OTX + URLScan + VirusTotal + Intelligence X + GhostArchive — and can DOWNLOAD the archived response bodies for offline secret/JS mining.*
```bash
waymore -i target.com -mode U -oU waymore_urls.txt -lcc 0 -ci none -p 5 -t 60 -r 3 -ow -v
```
**Flags:**
- -i target.com — input domain (also domain/path, or a file)
- -mode U — URLs only (U=urls, R=download responses, B=both)
- -oU waymore_urls.txt — URL output file
- -lcc 0 — search ALL Common Crawl index collections (0=all; default 1) — the single biggest depth lever
- -ci none — capture-interval dedupe OFF: keep every snapshot, not one per day (max recall)
- -p 5 — concurrent processes (politeness: keep low)
- -t 60 — per-response timeout
- -r 3 — retries on connection error / rate-limit
- -ow — overwrite output instead of append (clean re-runs)
- -from / -to YYYY[MM[DD]] — bound the date window
- -ra 'regex' — regex filter applied to all links/responses (scope or keyword prune)
- -ko — keywords-only (FILTER_KEYWORDS from config, or inline regex)
- -fc / -ft — filter out status codes / mime-types; -mc / -mt — match-only
- -xwm -xcc -xav -xus -xvt -xix -xga — per-source EXCLUDE toggles (disable a source; omit all to use every source)
- -wrlr / -urlr — minutes to wait on Wayback/URLScan 429 before giving up (archive rate-limit politeness)
- -co — check-only: estimate request count + runtime before committing
**Notes:** Response-download mode for secret/JS mining (offline, mines archive copies not the live target): `waymore -i target.com -mode R -oR waymore_responses -oijs -url-filename -l 0 -ci d -p 5 -t 60 -v` (-oijs = extract combined inline JS; -url-filename = human-readable filenames; -l 0 = save all). GOTCHA: VirusTotal + URLScan + IntelX need API keys in the YAML config (~/.config/waymore/config.yml) or they silently skip. All archive-side traffic — respect archive.org 429s via -wrlr.

### `urlfinder`
*ADDED — ProjectDiscovery's actively-maintained passive URL discovery tool (the modern gau successor). Pulls from a broad passive-source set with a global rate-limit knob gau lacks. Redundant third passive source; different source mix catches URLs gau/waymore miss.*
- **Install:** `go install -v github.com/projectdiscovery/urlfinder/cmd/urlfinder@latest`
```bash
urlfinder -d target.com -all -rl 50 -timeout 30 -fs rdn -o urlfinder_raw.txt
```
**Flags:**
- -d / -list — target domain or file of domains
- -all — use ALL passive sources (max breadth; slower)
- -s / -sources alienvault,commoncrawl — restrict to named sources
- -rl / -rate-limit 50 — max HTTP requests per second GLOBAL (politeness companion — gau has no equivalent)
- -timeout 30 — request timeout seconds
- -fs / -field-scope dn|rdn|fqdn — pre-defined scope field (or custom regex) to constrain output host shape
- -m / -match & -f / -filter — match/filter URL lists (file or comma-separated) for scope pruning
- -config / -pc — config + provider-config (API keys deepen sources)
- -o / -output — output file; -j / -jsonl for JSONL
**Notes:** Passive (queries indexes, not the target). -fs rdn keeps output to the registered domain for scope hygiene. Keys in provider-config deepen results. Union its output with gau/waybackurls/waymore via anew.

### `katana`
*Primary LIVE crawler (ProjectDiscovery). JS-aware, headless-capable, parses known-files, extracts forms/XHR. The operator's designated max-depth crawler for modern SPAs.*
```bash
katana -u https://target.com -d 5 -jc -jsl -kf all -fx -iqp -fs rdn -c 10 -p 10 -rl 100 -rd 1 -timeout 15 -retry 2 -proxy http://127.0.0.1:8080 -H headers.txt -j -o katana.jsonl
```
**Flags:**
- -d 5 — max crawl depth (core ask; raise for deep apps)
- -jc, -js-crawl — parse & crawl endpoints found inside JavaScript files (core ask)
- -jsl, -jsluice — AST-based jsluice parsing of JS (deeper than regex; memory-intensive)
- -kf all — crawl known files (value set: all,robotstxt,sitemapxml) — needs depth >=3
- -fx, -form-extraction — record form/input/textarea/select elements in jsonl (surface map, no submit)
- -fs, -field-scope dn|rdn|fqdn — constrain in-scope crawl to this host-field shape (scope safety; rdn=registered domain)
- -iqp, -ignore-query-params — don't re-crawl the same path for every differing query value (dedupe-explosion control)
- -em / -ef — extension match / filter (e.g. -ef png,css,woff to drop static; -em php,js to focus)
- -aff, -automatic-form-fill — auto-fill & SUBMIT forms (experimental) — CAUTION: submits forms; on an authed session it can MUTATE STATE (Floor §4 no-destructive) — DROP on sensitive/state-changing apps; omitted from the default command above
- -xhr, -xhr-extraction — capture XHR request URL+method — HEADLESS-ONLY (a no-op without -hl); use it in the headless command, not this one (CORRECTED: earlier draft put -xhr in the non-headless command)
- -c 10 — concurrent fetchers (default 10)
- -p 10 — parallel inputs processed
- -rl 100 — max requests/sec (DEFAULT IS 150) — LOWER this for politeness/scope safety (core rate-limit companion)
- -rd 1 — fixed delay seconds between requests (politeness companion to any aggressive crawl)
- -timeout 15 / -retry 2 — request timeout / retry count
- -proxy http://127.0.0.1:8080 — route everything through Burp (Floor §7) (core ask)
- -H headers.txt — custom headers/cookies file (authenticated crawl)
- -f, -field (url,path,fqdn,rdn,rurl,qurl,qpath,file,ufile,key,value,kv,dir,udir) — emit one field as plain text (e.g. -field qurl for param-bearing URLs). NOTE: recent katana marks -field deprecated in favour of -output-template/-or — verify on your build; -j jsonl is the richer default
- -sf, -store-field + -sfd dir — persist a field to per-host files for later reuse
- -j, -jsonl — full structured output (richest: includes request.endpoint, forms, xhr) — preferred for max info
- -cs / -cos / -do — crawl-scope regex / out-of-scope regex / display-out-of-scope endpoints (scope control)
- -resume resume.cfg — resume an interrupted crawl
**Notes:** Headless mode for JS-heavy SPAs AND the only mode where -xhr works (core ask -hl): `katana -u https://target.com -hl -sc -nos -jc -jsl -kf all -fx -xhr -iqp -d 5 -c 10 -rl 100 -rd 1 -proxy http://127.0.0.1:8080 -j -o katana_hl.jsonl` (-hl headless hybrid, -sc system-chrome, -nos no-sandbox for containers/root). Passive mode (archive sources, no target traffic): `katana -u target.com -ps -pss waybackarchive,commoncrawl,alienvault -o katana_passive.txt` (verify: -ps/-pss shipped in v1.1.0 but there are open issues about removing passive crawling — confirm against `katana -h` on your build). Field-extraction for param mining: `katana -list live_hosts.txt -d 3 -jc -kf all -field qurl -c 10 -rl 100 -silent -o katana_qurl.txt`. Extract URLs from katana.jsonl with jq, not a blind grep: `jq -r '.request.endpoint // empty' katana.jsonl | anew all_urls.txt`. GOTCHA: headless Chrome behind Cloudflare/WAF trips bot-detection; -aff mutates state.

### `gospider`
*Fast Go crawler with built-in 3rd-party source blending (Archive/CommonCrawl/VT/OTX) and native Burp-raw-request loading. Good redundant crawler to cross-check katana.*
```bash
gospider -S live_hosts.txt -o gospider_out -c 10 -t 20 -d 5 --js -a -r -w --sitemap --robots -k 1 -K 2 -p http://127.0.0.1:8080 --blacklist "\.(png|jpg|jpeg|gif|css|woff2?|svg|ico)$" -q
```
**Flags:**
- -S live_hosts.txt — site list to crawl (-s for a single site)
- -o gospider_out — output FOLDER (one file per host)
- -c 10 — max concurrent requests per matching domain
- -t 20 — threads = sites crawled in parallel
- -d 5 — recursion depth (0 = infinite — avoid; sets no bound)
- --js — linkfinder-style endpoint parsing inside JS (on by default)
- -a, --other-source — pull URLs from Archive.org, CommonCrawl, VirusTotal, AlienVault
- -r, --include-other-source — also crawl/request those 3rd-party URLs (not just list them)
- -w, --include-subs — include subdomains
- --sitemap / --robots — crawl sitemap.xml / robots.txt
- -k 1, --delay 1 — seconds between requests (politeness companion)
- -K 2, --random-delay 2 — extra randomized delay added to -k
- -p http://127.0.0.1:8080 — proxy (Burp)
- --burp req.txt — load headers+cookies from a raw Burp HTTP request (authenticated crawl)
- --blacklist / --whitelist / --whitelist-domain — URL regex filters / domain allowlist (scope control)
- -q, --quiet — print only URLs (clean pipe into anew)
**Notes:** Politeness via -c/-k/-K; proxy via -p. --other-source makes it a crawler+archive hybrid in one pass. Output is a FOLDER — flatten: `cat gospider_out/* | grep -oE 'https?://[^ ]+' | anew all_urls.txt`.

### `hakrawler`
*Minimal, stdin-driven fast crawler (hakluke). Lightweight redundancy + quick source-tagged crawl of a single host or a piped list.*
```bash
echo https://target.com | hakrawler -d 5 -subs -u -s -insecure -t 5 -timeout 30 -proxy http://127.0.0.1:8080 -h "Cookie: session=REDACTED;;Referer: https://target.com/" | anew all_urls.txt
```
**Flags:**
- -d 5 — crawl depth (default 2)
- -subs — include subdomains
- -u — output unique URLs only
- -s — show the SOURCE of each URL (href/form/script) — triage which to trust
- -insecure — skip TLS verification (self-signed staging hosts)
- -t 5 — threads (default 8) — LOWER it as the politeness knob (no dedicated rate-limit flag)
- -timeout 30 — max seconds per input URL (a time cap, NOT a rate limit)
- -proxy http://127.0.0.1:8080 — Burp proxy
- -h "a;;b" — custom headers, double-semicolon separated (cookies/referer for authed crawl)
- -i — only crawl inside the given path
- -w — show the link on which each URL was found
- -dr — disable following redirects
- -size KB — page size cap
- -json — JSON output
**Notes:** Reads target URLs from stdin only (no -url flag). No built-in rate-limit flag — gate politeness with a LOW -t plus upstream pacing. Pairs well as a third crawler to union with katana+gospider.

### `LinkFinder`
*Classic regex endpoint extractor from a single JS file or a whole domain's JS (GerbenJavado). Quick first-pass JS-endpoint tool.*
```bash
python3 linkfinder.py -i "https://target.com/*.js" -d -o cli -r "^/(api|v[0-9]|internal|admin|graphql)"
```
**Flags:**
- -i — input: a URL, a local file, or a folder wildcard like '/path/*.js'
- -d, --domain — analyze an ENTIRE domain: enumerate and parse every JS file it finds (core ask)
- -o cli — print endpoints to STDOUT (skips jsbeautifier → fast; pipe into anew); otherwise writes an HTML report (default output.html)
- -r '^/api/' — regex to filter endpoints (cut noise, focus on interesting prefixes)
- -b burp.xml — parse a Burp 'Save selected' file of multiple JS responses (passive: no new target traffic)
- -c 'name=val' — cookies for the request
**Notes:** Regex-based → noisy (fragments, false endpoints); always -r filter and anew-dedupe. For one captured bundle use `-i app.js -o cli`. No proxy flag — for a live -i URL/-d domain it fetches directly; prefer feeding it a Burp export (-b) or locally-saved bundles to stay proxy-consistent. Feed discovered endpoints back into all_urls.txt and re-run uro/gf. Complements (does not replace) jsluice/xnLinkFinder.

### `xnLinkFinder`
*Deeper successor to LinkFinder (xnl-h4ck3r): recursive multi-depth crawl, ingests Burp/ZAP/HAR/Caido exports, and uniquely also outputs discovered PARAMETER names.*
```bash
xnLinkFinder -i burp_project.xml -sf target.com -o xnl_links.txt -op xnl_params.txt -sp https://target.com -spo -d 3 -p 25 -t 10 -orig -inc -ra "api|internal|v[0-9]|graphql" -H "Cookie: session=REDACTED" -fp http://127.0.0.1:8080 -s429 -s403 -v
```
**Flags:**
- -i — input: URL, file of URLs, folder, Burp XML, ZAP, Caido CSV, or HAR JSON
- -sf target.com — scope filter: restrict output links to these domains (MANDATORY for url/domain input) — scope safety
- -o xnl_links.txt — links output ('cli' = stdout only)
- -op xnl_params.txt — POTENTIAL PARAMETERS output (unique selling point; feeds param-fuzzing)
- -sp https://target.com — scope-prefix: rebuild root-relative '/x' links into absolute URLs
- -spo — also keep the original '/' form alongside the prefixed one
- -d 3 — crawl depth (ACTIVE crawl when given URLs — proxy + rate-aware)
- -p 25 — processes/threads for requests
- -t 10 — per-request TIMEOUT (NOTE: -t is timeout here, NOT threads — -p is the thread/process count)
- -orig — annotate each link with its origin URL (provenance)
- -inc — include the input links themselves in output
- -ra 'regex' — regex filter applied to found endpoints before output
- -H / -c — headers / cookies (authed)
- -fp http://127.0.0.1:8080 — forward active requests through Burp/Caido
- -s429 / -s403 — auto-stop when >95% of responses are 429 / 403 (detection back-off; politeness)
- -m 95 — memory-threshold % for graceful stop
- -insecure — skip TLS verification
**Notes:** Best run against an already-captured Burp/HAR (passive, no new target traffic) — the -i burp_project.xml mode above. Against a live URL it actively crawls, so -fp proxy + -s429/-s403 back-off + -sf scope are mandatory. The -op params file is gold for the param-discovery/fuzzing phase.

### `jsluice`
*AST-based (not regex) extractor of URLs AND secrets from JavaScript (BishopFox/tomnomnom). Highest-signal JS miner; what katana -jsl wraps. Use standalone on captured bundles.*
- **Install:** `go install github.com/BishopFox/jsluice/cmd/jsluice@latest`
```bash
cat js_urls.txt | while read u; do curl -s --proxy http://127.0.0.1:8080 "$u" | jsluice urls -j -R "$u"; done | jq -r '.url' | anew js_endpoints.txt
```
**Flags:**
- urls — extract URLs/endpoints (with method + inferred params) as JSON
- secrets — extract API keys / tokens / high-entropy secrets as JSON
- format / query / tree — reformat JS / tree-query the AST / print the parse tree
- -j, --raw-input — READ RAW JS SOURCE FROM STDIN. REQUIRED when piping curl output into jsluice: without -j, jsluice treats each stdin LINE as a FILENAME and silently produces nothing (CORRECTED: earlier draft's `curl … | jsluice urls` pipeline was broken — it needs -j). Omit -j only when passing filenames/URLs as args
- -R <baseURL> — resolve relative endpoints against this base (turns '/api/x' into absolute) (urls mode)
- -I — include the source string in output; -S — skip string-literal matches (cut noise); -u — unique URLs only (urls mode)
- -p <file> — user-supplied secret regex patterns (secrets mode)
- -c <int> — files to process concurrently (default 1)
- -H / -C — headers / cookie for jsluice's own HTTP fetch (but it has NO proxy flag — fetch via curl --proxy and pipe with -j to stay Floor §7-compliant)
- -i — ignore TLS cert validation (NOTE: -i here is no-check-certificate, not input)
**Notes:** Secret-mining pass (feeds the validator, READ-ONLY — never reuse a found cred to auth, Floor §3). Two correct forms: from a saved file as an ARG (no -j): `jsluice secrets bundle.js | jq`; or from piped/redirected raw JS (needs -j): `jsluice secrets -j < bundle.js | jq`. AST parsing catches dynamically-built URLs and template-literal endpoints LinkFinder's regex misses. Always download bundles through the proxy (curl --proxy) since jsluice can't proxy its own fetch.

### `subjs`
*Extract the set of JavaScript file URLs referenced by a list of pages/URLs (lc/subjs). Front-half of the JS pipeline: pages → .js URLs.*
- **Install:** `go install github.com/lc/subjs@latest`
```bash
cat all_urls.txt | HTTPS_PROXY=http://127.0.0.1:8080 subjs -c 20 -t 20 -ua "Mozilla/5.0" | grep -iE '\.js($|\?)' | anew js_urls.txt
```
**Flags:**
- -c 20 — concurrent workers
- -t 20 — timeout seconds (default 15)
- -ua — custom User-Agent
- -i file — input file of URLs (alternative to stdin)
- -version — print version
**Notes:** CORRECTED: subjs has NO -proxy flag (earlier draft invented `-proxy http://127.0.0.1:8080`). It actively fetches each page to read <script src>, so for Floor §7 either prefix HTTPS_PROXY/HTTP_PROXY env (shown above) and CONFIRM the traffic lands in Burp, or skip subjs's live fetch entirely and derive .js URLs from katana's proxied crawl (`grep -iE '\.js' katana output`). Keep -c modest for politeness. Union with katana's .js + getJS before running LinkFinder/jsluice.

### `getJS`
*Alternative JS-URL harvester (003random/getJS v2): can complete relative URLs and verify each JS actually resolves. Redundant to subjs; catches different refs.*
- **Install:** `go install github.com/003random/getJS/v2@latest`
```bash
getJS -input all_urls.txt -complete -resolve -threads 20 -timeout 15s -header "User-Agent: Mozilla/5.0" -output js_urls_getjs.txt
```
**Flags:**
- -input all_urls.txt — file of input URLs (can be repeated; -url for a single one)
- -complete — complete relative JS paths into absolute URLs
- -resolve — request each JS URL to confirm it exists (prunes dead refs) — can ONLY be used together with -complete
- -threads 20 — processing threads (default 2)
- -timeout 15s — request timeout DURATION (takes a unit, e.g. 15s)
- -header — custom request header (repeatable: UA/cookie)
- -method GET — HTTP method used for the resolve check
- -output — output file (repeatable); -verbose for runtime info
**Notes:** CORRECTED: getJS v2 uses SINGLE-dash flags (-input, -complete, -resolve, …; double-dash also parses). It has NO --insecure flag (earlier draft invented it) and NO proxy flag. -resolve makes it ACTIVE (one request per JS URL) and it can't route through Burp — same Floor §7 handling as subjs: prefix HTTPS_PROXY env and verify in Burp, or omit -resolve and let the later proxied curl|jsluice fetch confirm liveness. Union with subjs/katana via anew; -complete fixes relative paths subjs leaves raw.

### `SecretFinder`
*ADDED — Python regex secret miner for JS (m4ll0k), the canonical named companion to LinkFinder. Complements jsluice (different ruleset) and is the one JS-secret tool here with a NATIVE proxy flag, so its fetches stay in Burp without env hacks.*
- **Install:** `git clone https://github.com/m4ll0k/SecretFinder ~/tools/SecretFinder && pip install -r ~/tools/SecretFinder/requirements.txt`
```bash
python3 SecretFinder.py -i "https://target.com/*.js" -o cli -p 127.0.0.1:8080 -H "User-Agent: Mozilla/5.0"
```
**Flags:**
- -i, --input — a URL, file, or folder of JS (wildcards like /*.js supported)
- -o cli, --output cli — print to STDOUT (default is output.html)
- -e, --extract — first extract all <script src> JS links from a page, then process them (page → JS → secrets in one shot)
- -r, --regex — extra regex to filter found endpoints/strings
- -g, --ignore / -n, --only — skip / keep only JS URLs containing a string
- -c, --cookie — cookies for authenticated JS files
- -H, --headers — request headers ("Name:Value")
- -p, --proxy 127.0.0.1:8080 — route fetches through Burp (host:port) — Floor §7 native
- -b, --burp — parse a Burp-exported file (passive: no new target traffic)
**Notes:** Secrets are REPORTED to the validator, never reused to authenticate (Floor §3). Note -p takes host:port (no scheme). Run it AND jsluice secrets — the regex rulesets diverge, so each catches keys the other misses. The -b Burp-export mode is the fully-passive path on already-captured JS.

### `unfurl`
*URL component slicer/dedupe (tomnomnom). Turns the raw URL mass into clean dimension lists: param keys, hosts, host+path, apex domains — the backbone of classification + scope-grepping.*
```bash
cat all_urls.txt | unfurl -u keys > param_names.txt
cat all_urls.txt | unfurl -u paths > paths.txt
cat all_urls.txt | unfurl -u domains > hosts.txt
cat all_urls.txt | unfurl -u apexes > apexes.txt
cat all_urls.txt | unfurl -u format '%d%p' > host_path.txt
```
**Flags:**
- keys — emit query-string parameter NAMES (one per line) → param inventory for fuzzing
- values / keypairs — emit parameter VALUES / key=value pairs
- domains — full hostnames; apexes — registered apex (sub.example.com → example.com) → new-scope discovery
- paths — URL paths; format <fmt> — custom template output
- json — a MODE (verb) that emits JSON url/format objects (CORRECTED: there is no --json/-j flag; `json` is a verb like keys/paths)
- -u, --unique — dedupe output lines (works with every mode)
- -v, --verbose — print URL parse errors
- format directives (ALL CONFIRMED against the README — the earlier (verify) marks are removed): %s scheme · %u user-info · %d domain · %S subdomain · %r root-of-domain · %t TLD · %P port · %p path · %e path file-extension · %q raw query · %f fragment · %@ '@' if user-info · %: ':' if port · %? '?' if query · %# '#' if fragment · %a authority (alias for %u%@%d%:%P) · %% literal %
**Notes:** Pure text transform — zero network. `unfurl -u format '%d%p'` collapses URLs to host+path (dedupe param noise for endpoint inventory); `unfurl -u keys` builds the parameter wordlist that feeds qsreplace + param-fuzzing; `unfurl -u format '%e'` inventories extensions. JSON output is `unfurl json`, not a flag.

### `qsreplace`
*Query-string value rewriter + param-combo dedupe (tomnomnom). Stamps a payload/marker into every parameter and collapses URLs that share the same parameter set — the bridge from URL list to fuzzing input.*
```bash
cat gf_xss.txt | uro | qsreplace '"><svg/onload=XNLMARKER>' | anew xss_fuzz_urls.txt
```
**Flags:**
- qsreplace <value> — DEFAULT behaviour: replace EVERY query-string value with <value> in one output line per URL, and drop duplicate URL+param-set combos (it does NOT emit a copy per parameter)
- -a <value> — APPEND <value> to each existing parameter value instead of replacing (one=1 → one=1<value>) (CORRECTED: earlier draft claimed -a means 'replace all parameters in one URL' — that is wrong; -a is append)
- -a (with NO value) — just output each unique URL+param-set once, leaving values unchanged (pure dedupe)
**Notes:** Reads URLs on stdin, zero network (prep only — operator fires later). Use a benign unique MARKER string (XNLMARKER), never alert() (Floor §7 browser rule). For per-class candidate lists chain gf → uro → qsreplace with the class-appropriate marker (SSRF→collaborator URL, LFI→../../etc/passwd canary, redirect→//evil.canary). Plain `qsreplace ''` is a quick param-set dedupe.

### `uro`
*Near-duplicate URL reducer (s0md3v). Strips the archive mass of templated/incremental/static-asset dupes so the hunt list is signal, not 400k Wayback variants.*
```bash
uro -i all_urls.txt -o uro_clean.txt
```
**Flags:**
- -i all_urls.txt — input URL file (also reads stdin)
- -o uro_clean.txt — output (will NOT overwrite an existing file — rm first on re-run)
- -w php,asp,jsp,json — whitelist: keep ONLY these extensions (extensionless pages still kept)
- -b jpg,png,css,woff,svg,ico — blacklist: drop these (REPLACES uro's built-in 'useless extension' list)
- -f hasparams — keep only URLs that have query parameters
- -f noparams — keep only URLs without parameters
- -f hasext / -f noext — keep only URLs with / without a file extension
- -f allexts — stop dropping URLs by extension (keep .jpg etc.)
- -f keepcontent — keep human-written content pages (blog posts etc.) instead of collapsing
- -f keepslash — don't strip trailing slashes
- -f vuln — keep only URLs whose params match a known-vulnerable-param list
**Notes:** Zero network. Run it right after unioning all harvesters and BEFORE gf classification — the single highest-leverage dedupe. `uro -i all.txt -f hasparams` is the fastest way to isolate the injectable surface. CONFIRMED GOTCHA: uro refuses to overwrite an existing -o file — `rm uro_clean.txt` first in re-run scripts or results silently stale.

### `gf`
*Pattern-grep wrapper (tomnomnom) that tags URLs by vuln class via stored regex patterns — the classifier that turns one URL list into xss/ssrf/sqli/idor/lfi/rce/redirect/ssti candidate lists.*
- **Install:** `go install github.com/tomnomnom/gf@latest ; mkdir -p ~/.gf ; git clone https://github.com/1ndianl33t/Gf-Patterns /tmp/gfp && cp /tmp/gfp/*.json ~/.gf ; git clone https://github.com/tomnomnom/gf /tmp/gf-src && cp /tmp/gf-src/examples/*.json ~/.gf ; echo 'source $GOPATH/src/github.com/tomnomnom/gf/gf-completion.bash' >> ~/.bashrc`
```bash
for p in xss ssrf sqli idor lfi rce redirect ssti; do cat uro_clean.txt | gf "$p" | tee "gf_${p}.txt"; done
```
**Flags:**
- gf <pattern> — filter stdin with the named pattern (xss, ssrf, sqli, idor, lfi, rce, redirect, ssti, debug_logic, …)
- gf -list — list all installed patterns
- gf -dump <pattern> — print the underlying grep/regex a pattern runs (audit false-positive sources)
- gf -save <name> -<grep flags> <regex> — save a new custom pattern
**Notes:** Patterns live in ~/.gf/*.json — the 1ndianl33t/Gf-Patterns pack is the de-facto set the operator expects. Pure grep, zero network. Output lists are LEADS, not findings (Floor §9: discovery ≠ validation). Pipe each class list onward: gf_xss→qsreplace→dalfox; gf_ssrf→qsreplace(collaborator)→manual; gf_redirect→qsreplace(//canary).

### `anew`
*Append-only dedupe (tomnomnom) used as the glue between every harvester. Appends stdin lines to a file only if new, and echoes just the new lines — enabling union + change-watch across runs.*
- **Install:** `go install github.com/tomnomnom/anew@latest`
```bash
cat gau_raw.txt wayback_raw.txt waymore_urls.txt urlfinder_raw.txt gospider_out/* | grep -oE 'https?://[^"[:space:]]+' | anew all_urls.txt
```
**Flags:**
- anew <file> — append only not-yet-present lines to <file>; print those new lines to stdout
- -q — quiet: write new lines to the file but don't echo them
- -d — dry run: show what would be added without writing
- -t — trim leading/trailing whitespace before comparing
**Notes:** Zero network. The backbone of the phase: every tool pipes `| anew all_urls.txt`. For katana's JSONL use jq FIRST (`jq -r '.request.endpoint // empty' katana.jsonl | anew all_urls.txt`) — a raw grep over JSON pulls junk. Because anew prints only NEW lines, re-running the pipeline on a later date is an instant change-watch.

**Chaining.** Union → dedupe → classify → (operator fires). (1) HARVEST in parallel, each piping `| anew all_urls.txt`: passive archive = gau --subs + waybackurls + waymore -mode U -lcc 0 + urlfinder -all (plus waymore -mode R to pull archived response bodies offline); live = katana (standard + headless + field modes) + gospider + hakrawler, ALL through Burp -proxy, rate-limited (katana -rl 100 -rd 1, gospider -k/-K, hakrawler low -t). (2) JS SUB-PIPELINE: subjs + getJS + katana's discovered .js → js_urls.txt (anew) — NOTE subjs/getJS have no proxy flag, so force HTTPS_PROXY env and verify in Burp, or prefer katana's proxied .js. Then per JS file, fetched through the proxy with curl: LinkFinder (-o cli), xnLinkFinder (links + -op params), jsluice urls -j / secrets -j (the -j is REQUIRED when piping curl output), and SecretFinder (-p proxy, native). Feed discovered endpoints back into all_urls.txt; send discovered secrets to the validator (report-only, never reuse to auth — Floor §3). (3) DEDUPE: `uro -i all_urls.txt -o uro_clean.txt` (rm the output first; add -f hasparams to isolate injectable surface). (4) SLICE with unfurl: `unfurl -u keys` → param_names.txt, `unfurl -u apexes` → new in-scope-candidate domains (route back to subdomain/P-recon), `unfurl -u format '%d%p'` → endpoint inventory. (5) CLASSIFY: loop gf over {xss,ssrf,sqli,idor,lfi,rce,redirect,ssti} → gf_<class>.txt. (6) STAGE per class: `gf_<class> | uro | qsreplace '<benign marker/canary>'` → ready-to-fire lists. (7) HANDOFF: LIVE-CHECK the harvested set with httpx (`cat all_urls.txt | httpx -mc 200,301,302,401,403 -rl 50 -o live_urls.txt`) before fuzzing; new apexes → dnsx/httpx (validate wildcard DNS) to grow scope; param lists (unfurl keys + xnLinkFinder -op) → param-discovery/fuzzing (ffuf/x8/arjun, SecLists/Discovery/Web-Content/burp-parameter-names.txt); gf lists → active-testing tools (dalfox for xss, nuclei dast/fuzz templates, manual IDOR). anew everywhere means every re-run is an automatic diff/change-watch.

**One-shot (phase):**
```bash
TARGET=target.com; PX=http://127.0.0.1:8080; set -o pipefail
TARGET_RE=${TARGET//./[.]}   # match dots literally in the scope regex below
inscope() { grep -iE "^https?://([a-z0-9-]+[.])*${TARGET_RE}(:[0-9]+)?(/|\$)"; }   # archives return third-party hosts — gate them out
# passive archive (low target traffic; proxy optional — hits indexes, not the target)
gau --subs --providers wayback,commoncrawl,otx,urlscan --threads 10 --retries 3 --proxy $PX $TARGET | anew all_urls.txt
waybackurls $TARGET | anew all_urls.txt
waymore -i $TARGET -mode U -oU waymore.txt -lcc 0 -ci none -p 5 -t 60 -r 3 -ow && cat waymore.txt | anew all_urls.txt
urlfinder -d $TARGET -all -rl 50 -fs rdn -o urlfinder.txt && cat urlfinder.txt | anew all_urls.txt
# live crawl (proxied + rate-limited)
katana -u https://$TARGET -d 5 -jc -jsl -kf all -fx -iqp -fs rdn -c 10 -rl 100 -rd 1 -proxy $PX -j -o katana.jsonl; jq -r '.request.endpoint // empty' katana.jsonl | anew all_urls.txt
gospider -s https://$TARGET -d 5 -c 10 -t 20 --js -a -w -k 1 -K 2 -p $PX -q | grep -oE 'https?://[^ ]+' | anew all_urls.txt
echo https://$TARGET | hakrawler -d 5 -subs -u -t 5 -proxy $PX | anew all_urls.txt
# scope gate: only in-scope URLs reach the active steps below
inscope < all_urls.txt | anew -q inscope_urls.txt
# JS sub-pipeline (subjs/getJS have NO proxy flag — force env + verify in Burp)
cat inscope_urls.txt | HTTPS_PROXY=$PX subjs -c 20 | grep -iE '\.js($|\?)' | inscope | anew js_urls.txt
HTTPS_PROXY=$PX getJS -input inscope_urls.txt -complete -resolve -threads 20 | inscope | anew js_urls.txt
# also harvest .js straight from katana's proxied crawl (no env hack needed)
jq -r '.request.endpoint // empty' katana.jsonl | grep -iE '\.js($|\?)' | inscope | anew js_urls.txt
# mine each JS through the proxy (jsluice needs -j for piped raw JS)
cat js_urls.txt | while read -r u; do curl -s --proxy $PX "$u" | jsluice urls -j -R "$u"; done | jq -r '.url' | anew all_urls.txt
cat js_urls.txt | while read -r u; do curl -s --proxy $PX "$u" | jsluice secrets -j; done | anew js_secrets.jsonl   # report-only, never reuse to auth
cat js_urls.txt | while read -r u; do python3 SecretFinder.py -i "$u" -o cli -p 127.0.0.1:8080; done | anew js_secrets_sf.txt   # report-only
# dedupe + slice + classify (in-scope set only; JS mining may have added URLs)
inscope < all_urls.txt | anew -q inscope_urls.txt
rm -f uro_clean.txt; uro -i inscope_urls.txt -o uro_clean.txt
cat uro_clean.txt | unfurl -u keys > param_names.txt
cat all_urls.txt | unfurl -u apexes > new_apex_candidates.txt
for p in xss ssrf sqli idor lfi rce redirect ssti; do cat uro_clean.txt | gf "$p" | tee "gf_${p}.txt"; done
# stage per-class fuzz input (benign marker; OPERATOR fires later, in scope, behind proxy)
cat gf_xss.txt | uro | qsreplace '"><svg/onload=XNLMARKER>' | anew xss_fuzz.txt
cat gf_redirect.txt | uro | qsreplace '//canary.example' | anew redirect_fuzz.txt
# live-check before any active testing (rate-limited)
cat inscope_urls.txt | httpx -mc 200,301,302,401,403 -rl 50 -o live_urls.txt
```

---

## P8 · Content / directory / vhost discovery & parameter mining

Discover hidden directories, files, backups, vhosts, API routes, and hidden request parameters/headers on an in-scope host. Output is leads (paths/params/routes/headers + response signal), never findings. Every command keeps forbidden codes (401/403/405) visible — they mark gated functionality — kills the soft-404 by calibration, and pairs any aggressive knob with a politeness companion (rate/threads/delay) because the system never does DoS/resource-exhaustion. Operator fires each run, under scope, behind Burp (-replay-proxy / --proxy / -p http://127.0.0.1:8080). Convention: SL=/usr/share/seclists; set -H "User-Agent: bugbounty-<handle>" when the program requires identification. Extends in-house web-fuzzing (ffuf-flags.md, wordlists.md, forbidden-bypass.md) and web2-recon (swagger-paths.txt) — do not contradict them. All flags below re-verified against current upstream source on 2026-12-08.

> **⚠ Floor caveats for this phase**  
> - kiterunner MODE 1: lowered -j 100 -> -j 10 and -x to 5, and added --delay 50ms — kiterunner has NO built-in req/s cap and 100 parallel hosts risks resource-exhaustion across the whole scope (Floor s1 rule 4). Politeness = low -x/-j + --delay only.
> - kiterunner --fail-status-codes: removed 401/403 from the fail list in both scan examples (draft listed them) — not a Floor breach but a correctness/forbidden-visibility rule; keep 401/403 OFF so gated routes surface.
> - gobuster (all modes): no global rate flag exists — politeness is --delay + low -t only; back off on 429/SERVFAIL; subdomain/vhost brute (gobuster dns, ffuf Host:FUZZ) is active, noisy DNS/HTTP traffic — prefer passive subfinder/chaos first, operator-fired, in-scope only.
> - ffuf MODE 1 recursion + feroxbuster recursion are aggressive by design — mandatory politeness companions kept/added: ffuf -t 20 -rate 40 -p 0.1 -maxtime-job 1800; feroxbuster --rate-limit 40 -t 20 --auto-tune --time-limit 30m -L 4. feroxbuster default recursion depth is infinite (-d 0) — always cap with -d.
> - Param Miner / sj / x8 / arjun have no req/s CLI — throttle via the tool's delay/concurrency knob (Param Miner delay+concurrency caps, sj via Burp throttle, x8 -d + --one-worker-per-host, arjun --rate-limit/--stable). All commands remain operator-fired, in-scope, behind Burp; stop at the oracle, no post-success roaming.

### `ffuf`
*Primary, most-scriptable fuzzer: content discovery, vhost (both forms), GET/POST parameter mining, HTTP-method fuzzing, API version-prefix enumeration, and raw-request replay. Default for anything you post-process.*
- **Install:** `go install github.com/ffuf/ffuf/v2@latest`
```bash
# MODE 1 content discovery + recursion (operator ask: -recursion/-recursion-depth)
ffuf -w $SL/Discovery/Web-Content/raft-large-directories.txt:FUZZ \
  -u https://target.example/FUZZ -e .php,.phtml,.asp,.aspx,.jsp,.json,.bak,.old,.zip,.tar.gz,.config,.git/HEAD \
  -recursion -recursion-depth 2 -recursion-strategy greedy \
  -ac -ach -mc 200,204,301,302,307,401,403,405,500 -fc 404 -fs 0 \
  -t 20 -rate 40 -p 0.1 -timeout 10 -maxtime-job 1800 -se \
  -H 'User-Agent: bugbounty-<handle>' -replay-proxy http://127.0.0.1:8080 -v -o ffuf_content -of all -or

# MODE 2a vhost via Host header (operator ask: Host: FUZZ.target.com)
ffuf -w $SL/Discovery/DNS/subdomains-top1million-110000.txt:FUZZ \
  -u https://target.example/ -H 'Host: FUZZ.target.example' \
  -ac -ach -mc all -fs <default-vhost-size> -fw <default-vhost-words> \
  -t 20 -rate 40 -p 0.1 -H 'User-Agent: bugbounty-<handle>' -o ffuf_vhost_host -of json -v

# MODE 2b vhost/subdomain in URL (operator ask: https://adminFUZZ.target.com)
ffuf -w prefixes.txt:FUZZ -u https://adminFUZZ.target.example/ \
  -ac -mc all -fc 0 -t 20 -rate 40 -H 'User-Agent: bugbounty-<handle>' -o ffuf_vhost_url -of json -v

# MODE 3 parameter fuzzing + filter 404/400 (operator ask)
ffuf -w $SL/Discovery/Web-Content/burp-parameter-names.txt:FUZZ \
  -u 'https://target.example/api/item?FUZZ=ffuzz1337' -mc all -ac \
  -fc 400,404 -fs <no-param-baseline> -fw <no-param-words> \
  -t 20 -rate 40 -H 'User-Agent: bugbounty-<handle>'   # POST: -X POST -d 'FUZZ=ffuzz1337' -H 'Content-Type: application/x-www-form-urlencoded'

# MODE 4 HTTP-method fuzzing
ffuf -w methods.txt:FUZZ -u https://target.example/api/user/1 -X FUZZ -mc all -t 10 -rate 20 -H 'User-Agent: bugbounty-<handle>' -o ffuf_methods -of json

# MODE 5 API version prefix x route (clusterbomb two lists)
printf '%s\n' v1 v2 v3 api api/v1 api/v2 internal legacy > versions.txt
ffuf -w versions.txt:VER -w api_routes.txt:FUZZ -u https://target.example/VER/FUZZ -mode clusterbomb -ac -mc all -fc 400,404 -t 20 -rate 30 -p 0.1 -H 'User-Agent: bugbounty-<handle>'

# MODE 6 raw request file (operator ask: -request file; put FUZZ inside req.txt)
ffuf -request req.txt -request-proto https -w $SL/Discovery/Web-Content/raft-large-files.txt:FUZZ \
  -mode sniper -ac -mc all -fc 400,404 -t 20 -rate 40 -replay-proxy http://127.0.0.1:8080 -o ffuf_req -of json
```
**Flags:**
- -w list:KEY — wordlist with named keyword; repeat for multi-list (clusterbomb/pitchfork/sniper via -mode)
- -u / FUZZ — target; FUZZ is the injection point (path, Host header, param name, or method)
- -e .php,.bak — extensions appended to each word
- -mode clusterbomb|pitchfork|sniper — how multiple wordlists/positions combine (default clusterbomb)
- -recursion / -recursion-depth 2 — built-in recursion; FUZZ must end the URL; depth caps it (default 0)
- -recursion-strategy default|greedy — greedy recurses on every match, default only on redirect-derived dirs
- -X FUZZ — fuzz the HTTP method itself; -d body + -H Content-Type for POST
- -request file / -request-proto https — replay a raw Burp request as template with FUZZ inside
- -H 'Host: FUZZ.t' — vhost discovery via Host header; -H also sets UA/auth
- -ac — auto-calibrate soft-404 baseline; -ach per-host; -acc '<str>' custom calib string (implies -ac); -acs custom calib strategies (implies -ac); -ack calib keyword
- -mc / -fc — match / filter status codes; keep 401,403,405 (-fc 400,404 only)
- -ms/-fs size, -mw/-fw words, -ml/-fl lines, -mr/-fr regex, -mt/-ft response-time (blind signal)
- -mmode / -fmode and|or — combine multiple matchers/filters (default or)
- -t 20 threads (default 40), -rate 40 req/s cap (default 0=unlimited), -p 0.1 per-req delay (jitter range -p 0.1-0.3) — politeness
- -timeout 10, -maxtime (whole run, s), -maxtime-job (per recursion job, s), -se stop-on-spurious-errors, -sf stop if >95% 403, -sa stop-all (implies -sf+-se)
- -replay-proxy http://127.0.0.1:8080 — send only matched hits to Burp (keeps Burp clean)
- -x http://... — proxy ALL traffic (not just hits)
- -v verbose (full URLs+redirects), -o file -of json|ejson|html|md|csv|ecsv|all, -or write only if results, -od dir for bodies
- -ic ignore wordlist comments, -D DirSearch-wordlist compat mode (with -e), -raw no URI encoding, -enc 'FUZZ:urlencode b64encode' custom encoders
**Notes:** All flags verified against current ffuf v2 master README (2026-12-08) — unchanged from draft. Max mode per operator ask is MODE 1 (recursion). ffuf has no rate-flag conflict — always set -t/-rate/-p for politeness; back off on 429. -of all writes ffuf_content.{json,ejson,html,md,csv,ecsv}. For vhost, establish <default-vhost-size> from a bogus Host first, then -fs it. ffuf-flags.md in-house reference lists these same flags.

### `feroxbuster`
*Recursion-at-scale content discovery done right — auto-extracts links from responses, auto-tunes rate on errors, and dynamically collects extensions/backups/words to grow the wordlist mid-scan. Best when the tree is deep.*
- **Install:** `curl -sL https://raw.githubusercontent.com/epi052/feroxbuster/main/install-nix.sh | bash   # or: cargo install feroxbuster`
```bash
feroxbuster -u https://target.example \
  -w $SL/Discovery/Web-Content/raft-large-directories.txt \
  -x php,asp,aspx,jsp,json,bak,old,zip,config -d 3 -L 4 \
  --auto-tune --collect-extensions --collect-backups --collect-words --scan-dir-listings \
  -s 200,204,301,302,307,401,403,405,500 -C 404 \
  --rate-limit 40 -t 20 --time-limit 30m -r -k -a 'bugbounty-<handle>' -H 'X-Bug-Bounty: <handle>' \
  --burp-replay --json -o ferox.json
# resume an interrupted scan (separate run): feroxbuster --resume-from ferox.state
```
**Flags:**
- -u url, -w wordlist, -x php,bak extensions
- -d 3 — max recursion depth (0 = infinite); recursion is ON by default, -n/--no-recursion disables, --force-recursion recurse all endpoints
- -L 4 / --scan-limit — cap concurrent directory scans (politeness for deep trees)
- --auto-tune — lower scan rate when errors spike (polite); --auto-bail — stop when errors excessive
- --collect-extensions (-E) — discover extensions in responses, add to -x
- --collect-backups (-B) — request likely backup variants (.bak/.old/~) of found URLs
- --collect-words (-g) — harvest words from responses into the wordlist; --dont-collect (-I) exclude extensions from collection
- --extract-links (-e) — pull links from bodies to seed deeper (on by default); --scan-dir-listings recurse index pages
- --thorough = auto-tune+collect-words+collect-backups+collect-extensions+scan-dir-listings; --smart = subset
- -s include status codes (keep 401,403,405), -C filter status, --dont-filter (-D) disable wildcard auto-filter
- --rate-limit 40 req/s, -t 20 threads, --time-limit 30m hard stop — politeness
- -r follow redirects, -k insecure, -a UA / -A random-agent, -H header, -b cookies, -m methods, --data body
- --burp (proxy to 127.0.0.1:8080) / --burp-replay (replay matched to 127.0.0.1:8080, both imply insecure); -p/--proxy / -P/--replay-proxy custom
- --json -o file, --silent URLs-only, -v repeatable verbosity, --resume-from state-file, --no-state disable .state
**Notes:** All flags verified against src/parser.rs on main (2026-12-08): -E/-B/-g collect, -D/--dont-filter, --force-recursion (NOT --force-recursive — that is dirsearch), -a UA / -A random-agent, --burp-replay (implies --insecure), --auto-tune/--auto-bail, --scan-dir-listings, --time-limit all confirmed. Use -a 'UA' (not -A random-agent) when the program mandates an identifying UA. Note feroxbuster -p=proxy (ffuf -p=delay). --auto-tune is the polite default; prefer it over fixed high threads. Writes a .state file for --resume-from.

### `dirsearch`
*Batteries-included content discovery: built-in extension tampering, recursion, sane 4xx reporting, rich filters. Operator ask: -r recursive + -w wordlist. Reach for it for a comprehensive pass without flag-wrangling.*
- **Install:** `pipx install dirsearch   # or: git clone https://github.com/maurosoria/dirsearch && pip install -r requirements.txt`
```bash
dirsearch -u https://target.example/ \
  -w $SL/Discovery/Web-Content/raft-large-directories.txt \
  -e php,asp,aspx,jsp,json,bak,old,zip,tar.gz,config,git -f \
  -r -R 3 --recursion-status 200-399,401,403 --deep-recursive \
  -i 200,204,301,302,307,401,403,405,500 -x 404,429,503 --exclude-sizes 0B \
  --random-agent -t 20 --max-rate 40 --delay 0.1 --retries 2 --timeout 10 \
  --full-url --crawl -H 'User-Agent: bugbounty-<handle>' \
  --proxy http://127.0.0.1:8080 -o dirsearch.txt -O json,html
```
**Flags:**
- -u url, -w wordlists (comma-separated files/dirs)
- -e php,bak extensions; -f/--force-extensions append ext to EVERY word; --overwrite-extensions replace wordlist exts; --suffixes/--prefixes custom
- -r/--recursive recurse (operator ask); -R 3/--max-recursion-depth (0=unlimited)
- --recursion-status 200-399,401,403 — codes that trigger recursion; --deep-recursive recurse every path depth; --force-recursive recurse all found paths not just dirs (note: --force-recursive, NOT --force-recursion)
- --subdirs a,b scan given subdirs; --exclude-subdirs skip in recursion
- -i/--include-status keep codes (keep 401,403,405); -x/--exclude-status drop codes (note: dirsearch -x = exclude-status, NOT proxy)
- --exclude-sizes 0B, --exclude-text, --exclude-regex, --exclude-redirect, --exclude-response 404.html — soft-404 killers
- -t threads, --max-rate 40 req/s, --delay 0.1 s, --retries, --timeout — politeness
- -m/--http-method (GET default; NOT -X; note -s is --session in current master, not delay), -d/--data body, -H/--header, --cookie
- --random-agent / --user-agent; --proxy http://... (full proxy)
- --full-url show full URLs, --crawl parse responses for new paths
- -o/--output-file file, -O/--output-formats json,html,csv,xml,md,plain,simple,sqlite (NOT --format in current master)
**Notes:** Verified against current master lib/parse/cmdline.py (2026-12-08): -O/--output-formats, -o/--output-file, -m/--http-method, -R/--max-recursion-depth, --force-recursive, --deep-recursive, --crawl, --exclude-response all present. WARNING: the packaged 0.4.3 manpage (Debian/Ubuntu) still shows the OLD names (--format, --recursion-depth, -s=delay) — this card targets current master; if the host ships 0.4.x from apt, fall back to --format/--recursion-depth. -x is exclude-status in dirsearch (differs from ffuf -x=proxy, feroxbuster -x=extensions). HTTP method is -m, not -X.

### `gobuster`
*Fast single-purpose brute-forcer with distinct dir / vhost / dns modes (operator ask: all three). No response-body link extraction (use ffuf/ferox for that) but excellent for a clean, fast dir sweep and for DNS/vhost brute.*
- **Install:** `go install github.com/OJ/gobuster/v3@latest`
```bash
# DIR mode  (use -b blacklist OR -s whitelist, NOT both — see notes)
gobuster dir -u https://target.example \
  -w $SL/Discovery/Web-Content/raft-large-directories.txt \
  -x php,asp,aspx,jsp,json,bak,old,zip,config -X ext.txt \
  -b 404 -e -db -xl 0 \
  -k -r -t 20 --delay 25ms -a 'bugbounty-<handle>' -H 'X-Bug-Bounty: <handle>' \
  --proxy http://127.0.0.1:8080 -o gobuster_dir.txt --no-error

# VHOST mode (Host-header brute)
gobuster vhost -u https://target.example \
  -w $SL/Discovery/DNS/subdomains-top1million-110000.txt \
  --append-domain -do target.example -xs 404 -xh \
  -r -k -t 20 --delay 25ms -a 'bugbounty-<handle>' -o gobuster_vhost.txt

# DNS mode (subdomain brute) — domain is --domain/-do (NOT -d), resolver is --resolver (NOT -r)
gobuster dns --domain target.example \
  -w $SL/Discovery/DNS/subdomains-top1million-110000.txt \
  -c -wc --resolver 1.1.1.1 -to 2s -t 20 --delay 10ms -o gobuster_dns.txt
```
**Flags:**
- dir: -x extensions, -X/--extensions-file, -s status-codes WHITELIST (keep 401,403,405), -b status-codes-blacklist (default 404). WARNING: if BOTH -s and -b are set, -b overrides -s and -s is silently ignored — pick one
- dir: -e expanded (full URLs), -n no-status, -hl hide-length, -f add-slash, -db discover-backup (fetch .bak/.old of hits), -xl exclude-length
- vhost: --append-domain (-ad) append base domain to each word, -do/--domain append to IP URL, -xs exclude-status, -xl exclude-length, -xh exclude-hostname-length (auto-adjust)
- dns: --domain (-do) target domain (NOT bare -d — that is the GLOBAL --delay); -c/--check-cname, -wc/--wildcard continue on wildcard, --resolver custom DNS (NO short alias; bare -r is the global --follow-redirect), -to/--timeout, -nf/--no-fqdn, --protocol udp|tcp
- global: -w wordlist (- = stdin), -t threads, -d/--delay per-request wait (gobuster has NO global req/s flag — use --delay for politeness; NOTE -d is delay, the dns domain flag is --domain/-do), -wo wordlist-offset resume
- http: -u url, -c cookies, -H headers, -r follow-redirect, -U/-P basic-auth user/pass, -k/--no-tls-validation, -a useragent, -rua random-agent, --proxy, -to timeout, --retry/-ra retry-attempts, -pd/--discover-pattern
- out: -o output, -q quiet, -np no-progress, -ne/--no-error, -nc no-color, -p pattern-file
**Notes:** Verified against current master cli/options.go + cli/{dir,vhost,dns}/*.go (2026-12-08). TWO draft bugs fixed: (1) dns domain is --domain/-do, NOT -d (-d is the GLOBAL --delay, so `dns -d host` sets a delay and leaves domain unset); (2) resolver is --resolver with NO short alias, NOT -r (-r is global --follow-redirect, a bool). Also: dir mode -s (whitelist) and -b (blacklist) are mutually exclusive — -b wins and silently voids -s; this card uses -b 404 alone so 401/403/405 stay visible. Politeness in gobuster is per-request --delay + low -t (no global rate cap). Short flags are terse: -to=timeout, -np=no-progress, -rua=random-agent, -ad=append-domain, -do=domain, -xs=exclude-status, -xl=exclude-length, -xh=exclude-hostname-length, -db=discover-backup, -d=DELAY (not domain).

### `kiterunner`
*Context-aware API route discovery — knows REST verbs + content-types, ingests Assetnote route presets or compiled .kite wordlists, and converts a discovered Swagger/OpenAPI spec into routes to fire (operator ask: API routes from wordlists/Swagger).*
- **Install:** `git clone https://github.com/assetnote/kiterunner && cd kiterunner && make build   # binary at ./dist/kr; routes: wget https://wordlists-cdn.assetnote.io/data/kiterunner/routes-large.kite`
```bash
# SCAN with Assetnote preset (max routes); feed hosts.txt from httpx. -A uses a SEMICOLON for top-N and MUST be shell-quoted.
kr scan hosts.txt -A 'apiroutes-240528;50000' -x 5 -j 10 -d 1 --delay 50ms \
  --fail-status-codes 400,404,429,501,502 --ignore-length 34 --wildcard-detection \
  -H 'User-Agent: bugbounty-<handle>' -H 'Authorization: Bearer <token>' -o json > kr_scan.json

# SCAN a compiled .kite wordlist against one host
kr scan https://target.example -w routes-large.kite -x 5 -j 1 --delay 50ms --fail-status-codes 404,400 -o pretty

# BRUTE dir-style with extensions (kite not required)
kr brute https://target.example/ -w $SL/Discovery/Web-Content/raft-large-directories.txt -x 10 -j 1 --delay 50ms -e json,xml,asp,aspx

# kb convert: discovered OpenAPI/Swagger/JSON spec -> .kite (POSITIONAL args), then scan it
kr kb convert swagger.json target.kite && kr scan https://target.example -w target.kite -x 5 -j 1 --delay 50ms -o json > kr_swagger.json

# list available Assetnote presets (date tags drift): kr wordlist list
```
**Flags:**
- scan <target|file> — single URL or file of hosts (one per line)
- -w/--kitebuilder-list routes.kite — compiled kitebuilder wordlist (build with `kr kb convert`)
- -A/--assetnote-wordlist 'apiroutes-<date>;<N>' — Assetnote preset; ';N' = first N lines (SEMICOLON separator, shell-quote it so the shell doesn't split on ;); run 'kr wordlist list' for the current date tag
- -x/--max-connection-per-host 5 — connections per host; -j/--max-parallel-hosts 10 — concurrent hosts — tune DOWN for politeness
- -d/--preflight-depth 1 — preflight/host-discovery directory depth (default 1; 0 = docroot only)
- --delay — duration between requests to a single host (politeness; kr has NO req/s cap); --disable-precheck skip host discovery
- --fail-status-codes 404,400,... — codes treated as negative (inverse of a matcher); keep 401/403 OFF this list so gated routes surface
- --ignore-length N or 100-105 — drop responses of that content-length (soft-404 killer); --wildcard-detection filter catch-all routes (default on)
- -H/--header header (repeatable, incl. Authorization); --force-method override spec methods
- -o/--output text|json|pretty (persistent root flag, default pretty); -v/--verbose error|info|debug|trace; -q/--quiet
- brute <url> -w dirlist -e json,asp — dirsearch-style brute (-e extensions); `kr kb convert <input> <output>` — Swagger/OpenAPI/JSON -> .kite (POSITIONAL, not -i/-o); `kr kb compile` build .kite
**Notes:** Verified against current main cmd/kiterunner/cmd/*.go (2026-12-08). THREE draft fixes: (1) -A separator is ';' not ':' (apiroutes-240528;50000) and must be shell-quoted; (2) there is NO `kb2kite` subcommand and no -i/-o — it is `kr kb convert <input> <output>` with positional args; (3) --fail-status-codes must NOT include 401/403 (the draft's 401/403 in the fail list contradicts keeping gated routes visible). Lowered the example -j from 100 to 10 and -x to 5 and added --delay 50ms: kiterunner has no built-in req/s cap and -j 100 parallel hosts risks resource-exhaustion across the scope (Floor). Pair every API-route hit with the ffuf method matrix (MODE 4) — half of API access-control bugs are GET-denied/POST-allowed.

### `arjun`
*Hidden HTTP parameter discovery with smart response-diffing and passive sourcing (operator ask). Bins params into chunks and binary-searches the ones that change the response — finds non-reflected params other tools miss.*
- **Install:** `pipx install arjun`
```bash
arjun -u https://target.example/api/item \
  -m GET -w $SL/Discovery/Web-Content/burp-parameter-names.txt \
  --passive -c 250 -t 10 -T 15 --stable --rate-limit 40 \
  --headers $'User-Agent: bugbounty-<handle>\nAuthorization: Bearer <token>' \
  -oJ arjun.json -oT arjun.txt -oB 127.0.0.1:8080
# arjun probes ONE method per run (not comma-separated) — re-invoke with -m POST, -m JSON, -m XML to cover the others
# multiple targets: arjun -i live_urls.txt -m GET ...
```
**Flags:**
- -u url (single); -i file — import target URLs from file / raw-request file
- -m GET|POST|JSON|XML — request method; ONE value per run (default GET). NOT comma-separated — arjun treats -m as a single method string; re-run per method
- -w wordlist (default {arjundir}/db/large.txt)
- -c 250 — chunk size (params per request)
- -t 10 threads, -T 15 s timeout, -d delay s, --rate-limit 40 req/s (default 9999), --stable prefer stability over speed — politeness
- --passive — also harvest param names from wayback/commoncrawl/otx (zero traffic to target)
- --headers 'H: v' (newline-separated), --include 'data' add to every request, --disable-redirects, --casing like_this|likeThis|likethis
- -oJ/-o json, -oT text, -oB [host:port] Burp proxy output (default 127.0.0.1:8080), -q quiet
**Notes:** Verified against current master arjun/__main__.py (2026-12-08). FIX: the draft's -m GET,POST,JSON is invalid — arjun stores -m as a single uppercased string (compared to 'GET'), so a comma value becomes one malformed method; run arjun once per method. --passive is desk-safe (archives, not the target). -o and -oJ are the same destination (JSON). Combine -oJ/-oT/-oB — they are separate destinations. Confirmed params are injection-test leads (hand to the relevant vuln card), not findings.

### `x8`
*High-precision hidden-parameter discovery (GET query, POST body, and headers) with per-parameter verification and response-change detection. Deeper/more accurate than arjun on noisy endpoints; also fuzzes custom body templates.*
- **Install:** `cargo install x8   # or download release binary from github.com/Sh1Yo/x8`
```bash
x8 -u 'https://target.example/api/item' -X GET POST \
  -w $SL/Discovery/Web-Content/burp-parameter-names.txt \
  -t json -m 128 -c 4 -W0 --one-worker-per-host -d 50 --learn-requests 9 \
  -H 'User-Agent: bugbounty-<handle>' -H 'Authorization: Bearer <token>' \
  -x http://127.0.0.1:8080 -O json -o x8.json --verify
# header-param discovery mode: add --headers  ; custom body: -b '{"x":"%s"}' -t json
```
**Flags:**
- -u/--url (accepts %s injection point, multiple URLs space-separated, or a file)
- -w/--wordlist param names (stdin if empty)
- -X/--method — methods, SPACE-separated multi-value (e.g. -X GET POST); NOT comma-separated (comma = one literal method 'GET,POST')
- -b/--body '...%s...' custom body; -t/--data-type urlencode|json
- -m/--max 128 — max params per request; -c 4 — concurrent requests per URL; -W/--workers (-W0 = all URLs in parallel)
- -d/--delay 50 — ms between requests; --one-worker-per-host — serialize per host, parallel across hosts — politeness
- --learn-requests 9 — baseline-learning requests before diffing; --verify — re-check found params; --reflected-only reflected-param fast path
- --headers — switch to HEADER discovery mode; -P/--param-template '%k=%v'
- -H header, -x/--proxy, --encode percent-encode, --mimic-browser default browser headers
- -O/--output-format standart|json|url|request (default 'standart' — note the spelling), -o/--output file
**Notes:** Verified against current main src/config/args.rs (2026-12-08). FIX: -X is a clap multi-value flag parsed space-separated (-X GET POST), so the draft's -X GET,POST would be read as a single method 'GET,POST'. No req/s cap flag — throttle with -d (ms delay), low -c, and --one-worker-per-host. --headers turns it into a hidden-header fuzzer (good for X-* auth/debug headers) and overlaps Param Miner's 'Guess headers' without a GUI. Note -X here = method (x8/ffuf use -X=method; dirsearch/gobuster use -m).

### `paramspider`
*Passive parameter-name/URL miner from the Wayback Machine — zero traffic to the target, so desk-safe and ideal as the politeness-first seed for ffuf/x8/arjun. Emits URLs with a placeholder in each parameter value.*
- **Install:** `pipx install git+https://github.com/devanshbatham/paramspider`
```bash
paramspider -d target.example -s -p '"><9f2x' --proxy 127.0.0.1:8080 | anew paramspider_urls.txt
# multiple domains: paramspider -l domains.txt -s | anew paramspider_urls.txt
# default (no -s) writes results/target.example.txt
```
**Flags:**
- -d/--domain — single target domain (pulls from Wayback archives)
- -l/--list — file of domains (batch)
- -s/--stream — stream results to stdout (pipe into anew/ffuf); without -s writes results/<domain>.txt
- -p/--placeholder — placeholder for parameter values (default FUZZ); set a benign marker, never a live payload
- --proxy 127.0.0.1:7890 — route the archive fetch through a proxy
**Notes:** Verified against current master paramspider/main.py (2026-12-08): the only flags are -d/--domain, -l/--list, -s/--stream, -p/--placeholder, --proxy (default placeholder 'FUZZ'). Confirmed the current build DROPPED -o/-q; output always lands in results/<domain>.txt unless -s streams to stdout. Passive/archive-sourced — does not touch the target, so it is the safest first param pass. The output is candidate URLs+params; validate liveness with httpx and mine values with ffuf MODE 3 / x8 / arjun.

### `sj (Swagger Jacker)`
*Turns a discovered OpenAPI/Swagger definition into ready-to-fire, per-operation requests — the natural bridge from web2-recon's swagger-paths.txt hits into API route/parameter testing. Complements kiterunner's `kb convert` with an auth-aware request generator.*
- **Install:** `go install github.com/BishopFox/sj@latest`
```bash
# enumerate every documented operation (prints method+path+params) through Burp, across all content-types
sj endpoints -u https://target.example/swagger/v1/swagger.json -q -i --all-content-types -p http://127.0.0.1:8080 -A 'bugbounty-<handle>'
# automate: send a safe baseline probe to each operation, report accessible ones
sj automate -u https://target.example/swagger/v1/swagger.json -q -i --all-content-types -p http://127.0.0.1:8080 -o sj_automate.txt
# prepare a request-template set for manual Repeater work; brute default spec locations
sj prepare -u https://target.example/openapi.json -q -i -p http://127.0.0.1:8080
sj brute -u https://target.example -q -i -p http://127.0.0.1:8080 -o sj_brute.txt
```
**Flags:**
- endpoints|automate|prepare|brute|convert — list ops / probe ops / build templates / brute default spec paths / convert spec
- -u/--url spec URL; -l/--local-file local spec; -f/--format json|yaml|yml|js
- -T/--target override request target host; -t/--timeout (default 30)
- -q/--quiet use defaults without prompting; -i/--insecure ignore TLS; -A/--agent User-Agent; --randomize-user-agent
- -p/--proxy host:port (route through Burp); --replay-proxy separate replay proxy; -H/--headers custom headers (auth); --all-content-types probe every documented content-type; -o/--outfile (automate & brute ONLY)
**Notes:** Verified against current main README (2026-12-08): subcommands endpoints/automate/prepare/brute(/convert); -o only supported for automate & brute; no rate-limit flag. Added --all-content-types (one request per documented content-type = more coverage). No built-in rate flag — politeness comes from proxying through Burp, operator-fired one-shot runs, and the spec being small/finite. Stay read-only: use 'endpoints'/'prepare' to map, and only safe GET-shaped probes in 'automate'; never let it fire state-changing operations. Short flags are unusual: -A=agent, -i=insecure, -t=timeout, -T=target.

### `Param Miner (Burp extension)`
*Hidden parameter + unkeyed-input + hidden-header + cache-key discovery, run inside the already-mandated Burp session. Fills the gap arjun/x8 leave: secret request headers, hidden cookies, and cache keys / unkeyed inputs that feed web-cache-poisoning/deception leads — not just query/body params on a known endpoint.*
- **Install:** `Burp -> Extensions -> BApp Store -> 'Param Miner' -> Install  (or load the .jar from github.com/PortSwigger/param-miner)`
```bash
# GUI / operator-driven (no CLI). Right-click a proxied request -> Extensions -> Param Miner:
#   'Guess parameters'        -> query / body / JSON param-name bruteforce, diff-based (reflected + non-reflected)
#   'Guess headers'           -> hidden/secret request headers (X-Forwarded-*, X-Original-URL, routing/cache-buster headers)
#   'Guess cookies'           -> hidden cookie names
#   'Identify unkeyed input'  -> inputs the cache ignores -> web cache poisoning / deception leads
# Config -> set a request delay + cap concurrent requests (politeness); keep target in scope; wordlists: bundled + 'add dynamic'
```
**Flags:**
- Guess parameters — bulk param-name bruteforce with built-in response diffing (query/body/JSON), catches non-reflected params
- Guess headers — hidden/secret request-header discovery (auth/routing/cache-buster headers)
- Guess cookies — hidden cookie-name discovery
- Identify unkeyed input / cache poisoning scan — finds inputs the cache ignores -> web-cache-deception/poisoning card leads
- wordlists — bundled lists + custom; 'add dynamic' learns candidate names from observed traffic
- throttle/concurrency settings — politeness knobs (no req/s CLI; set the delay + concurrent-request cap)
**Notes:** GUI/Burp-only, operator-driven — runs inside the mandated proxy session so all traffic is already captured for evidence. No rate CLI: set the extension's delay + concurrency caps for politeness, keep it strictly in-scope, and stop at the oracle. Output = parameter/header/cookie/cache-key LEADS -> hand to IDOR / injection / cache-poisoning cards; never a finding on its own. Pairs with x8 --headers (CLI hidden-header mode) when you want coverage without the GUI.

**Chaining.** Feeds FROM prior phases: live hosts (httpx -l subs.txt -> hosts.txt) seed ffuf -u / feroxbuster / kr scan; crawl+archive output (katana -jc, gau, waybackurls) piped through `unfurl paths | sort -u` and `anew custom_paths.txt` builds a recon-derived wordlist that beats any generic list; jsluice/LinkFinder extract endpoints+params from JS bundles into param lists; web2-recon swagger-paths.txt hits (ffuf) hand their JSON spec to `kr kb convert`/`sj`. WITHIN P8: dirsearch/ferox --collect-words + ffuf -recursion grow coverage; `anew` dedupes across tools so repeat/recursion passes never re-hammer known paths; `scripts/parse_ffuf_json.py out.json` normalizes ffuf/dirsearch/ferox JSON to one deduped URL list. Feeds TO next phases: confirmed paths -> manual review in Burp; gated 401/403 hits -> forbidden-bypass (ffuf MODE 2b path-normalization set + header overrides, body-hash diff via scripts/try_403_bypass.sh; arsenal T-0012 403/401 bypass catalog and T-0009 %2e CDN edge-suffix bypass on blocked .map/.bak); API routes -> ffuf -X FUZZ method matrix (MODE 4) then per-class hunter cards; discovered params (arjun/x8/paramspider/Param Miner) -> injection/IDOR cards as single-variable diff tests; unkeyed inputs/hidden headers (Param Miner/x8 --headers) -> cache-poisoning/deception cards; the whole live set -> targeted `nuclei -l hits.txt -t http/exposures/apis/` (templates, never a blind spray). Standard pipe idioms: `... | anew all_hits.txt`, `httpx -l raw.txt -mc 200,401,403 -title -tech-detect`, `dnsx -l vhost_candidates.txt -resp` to validate gobuster-dns output.

**One-shot (phase):**
```bash
ffuf -w $SL/Discovery/Web-Content/raft-large-directories.txt:FUZZ -u https://target.example/FUZZ -e .php,.aspx,.jsp,.json,.bak,.old,.zip,.config,.git/HEAD -recursion -recursion-depth 2 -recursion-strategy greedy -ac -ach -mc 200,204,301,302,307,401,403,405,500 -fc 404 -fs 0 -t 20 -rate 40 -p 0.1 -maxtime-job 1800 -se -H 'User-Agent: bugbounty-<handle>' -replay-proxy http://127.0.0.1:8080 -v -o ffuf_content -of all -or
```

---

## P9 · Secrets & leaks, templated scanning, OOB & continuous monitoring

Harvest verified secrets/leaks from harvested JS and org/dev repos, run templated vuln scanning with self-hosted OOB (OAST) interaction, enumerate public cloud buckets, and stand up continuous monitoring that alerts on new subdomains / new URLs / changed JS. All commands are reference text the operator fires later, in-scope, behind Burp, at polite rates. Every aggressive knob (nuclei -c/-bs, S3Scanner/cloud_enum threads, trufflehog/gitleaks concurrency, Mantra -t) is paired with a rate/thread cap and the scope caveat: never point verified-credential validation, OOB callbacks, or bucket reads/writes at anything the engagement does not authorize, and never reuse a recovered credential to authenticate (report only, Floor §3). Secret verification (trufflehog) and OOB callbacks RECEIVE from or read-only-probe the leaked credential's own provider — acceptable as validation, but the secret is then reported, never reused.

> **⚠ Floor caveats for this phase**  
> - nuclei -c / -bs (concurrency / bulk-size): throughput knobs that can saturate a host — ALWAYS pair with -rl 100 (default 150) and run behind Burp (-proxy). Floor §4 no-DoS.
> - nuclei template tags dos,intrusive,fuzz,fuzzing,bruteforce: these classes do destructive/availability/ReDoS/credential-stuffing actions — MUST be excluded with -etags on every run (added brute-force to Mode A and the oneshot, which the draft omitted). Force-enable only non-destructive OOB with -itags oast. Floor §4.
> - nuclei -iserver / interactsh -domain: point OOB at YOUR self-hosted server (or Burp Collaborator), never the shared public oast.site — otherwise target identifiers in callbacks leak to a third party. Floor §8 no unauthorized disclosure.
> - trufflehog verification (--results=verified): makes an outbound read-only probe to the leaked credential's own provider (sts:GetCallerIdentity, auth.test, etc.). Allowed as validation only; the secret is REPORTED, never reused to authenticate anywhere. Floor §3.
> - cloud_enum -t (default 5, keep ≤5) + scope: company-name permutations hit namesakes/third parties — scope-check every discovered bucket/app before probing it directly. Floor §1.
> - S3Scanner -threads (keep 8) + -enumerate: -enumerate lists bucket objects — capture ONE proof object then STOP, no dumping of user data. Floor §3.
> - Mantra -t (default 50 → lower to ~10 per host) and SecretFinder/jsluice remote fetches: cap concurrency and run behind the proxy to stay polite on a single host. Floor §4/§7.
> - GrayHatWarfare / Shodan / FOFA / Censys results and cloud_enum hits point at third-party-indexed assets or namesake infra — passive to find, but scope-check before sending any packet to a hit. Floor §1.
> - Continuous monitoring (anew/cron/subfinder/gau/katana): the Floor's bounded automation exception — deliberately launched, output is leads not findings. Keep it passive and in-scope; it must never auto-fire active tests. Floor §6.

### `trufflehog`
*Live-verifying secret scanner over local JS/filesystem, cloned git history, and whole GitHub orgs (org repos + members' personal repos, issue/PR/gist comments). Verification actually calls the provider's read-only check, so a hit is a near-confirmed credential rather than an entropy guess.*
- **Install:** `go install github.com/trufflesecurity/trufflehog/v3@latest  # /v3 module path required  — or: brew install trufflehog ; docker run --rm trufflesecurity/trufflehog:latest ; or the official install.sh (curl -sSfL .../install.sh | sh -s -- -b /usr/local/bin)`
```bash
# FILESYSTEM (harvested JS bundles + extracted archives + local clones)
trufflehog filesystem ./js-files ./extracted ./clones --results=verified --json --concurrency=16 --archive-max-depth=8 --no-update 2>/dev/null | tee th_fs.jsonl

# GIT (full history, all branches, incl. deleted/rewritten commits; file:// for a local clone)
trufflehog git file://./repo --results=verified --json --concurrency=16 --no-update 2>/dev/null | tee th_git.jsonl

# GITHUB (org-wide: org repos + members' personal repos + issue/PR/gist comments)
GITHUB_TOKEN=$GH_PAT trufflehog github --org=TargetOrg --token=$GH_PAT --results=verified,unknown --include-members --issue-comments --pr-comments --gist-comments --concurrency=8 --no-update 2>/dev/null | tee th_gh.jsonl

# GITHUB-EXPERIMENTAL (unreachable / force-pushed / deleted-commit objects a normal clone misses)
trufflehog github-experimental --repo=https://github.com/TargetOrg/repo.git --object-discovery --token=$GH_PAT --results=verified --json --no-update 2>/dev/null | tee th_ghx.jsonl
```
**Flags:**
- filesystem|git|github — source subcommand; also github-experimental, gitlab, docker, s3, gcs, postman, jenkins, elasticsearch, huggingface, syslog, stdin, multi-scan
- --results=verified — print only live-verified creds; use --results=verified,unknown to ALSO keep creds whose verification state is unknown (detector couldn't reach the provider) — these are real candidates, don't silently drop them; full set: verified,unknown,unverified,filtered_unverified
- --filter-unverified — collapse multiple unverified matches that share a chunk+detector to one (big noise cut on entropy hits)
- --json / -j — structured JSONL (pipe to jq); --json-legacy for pre-v3 schema (git/gitlab/github only)
- --concurrency=16 — parallel workers (default 12; CPU/API-rate bound — keep ≤8 on github to respect GitHub API limits)
- --archive-max-depth=8 — recurse into nested zip/tar/jar archives (source maps, .apk, backup tarballs hide creds deep); also --archive-max-size / --archive-timeout
- --no-update — don't self-update mid-engagement (reproducible runs)
- --include-members — github: also scan personal repos of org members (the #1 missed hiding spot; config key scanUsers)
- --issue-comments --pr-comments --gist-comments — github: scan comment bodies, not just code (confirmed; gists are scanned by default unless disabled)
- --org=/--repo=/--token= — github targeting + auth PAT (unauth github search is heavily rate-limited; fine-grained tokens are NOT supported for org scans — use a classic PAT)
- file://./repo — git: scan a local clone offline (no network, scans refs/ you fetched incl. PR refs); --since-commit / --branch narrow the window; --trust-local-git-config to skip the temp re-clone
- github-experimental --object-discovery — pulls unreachable/deleted-commit blobs (force-pushed secrets) a normal clone never sees
- --fail — exit 183 when results are found (CI/cron gating); --exclude-detectors / --include-detectors to scope by detector
**Notes:** --only-verified is deprecated — current upstream spelling is --results=verified (confirmed against README/help). go install REQUIRES the /v3 module suffix (github.com/trufflesecurity/trufflehog/v3@latest) — the bare path fails to resolve; brew/docker/install.sh are the robust alternatives. SCOPE/FLOOR §3: verification sends a read-only probe to the credential's provider (AWS sts:GetCallerIdentity, Slack auth.test, etc.) — an outbound call tied to the leaked secret, acceptable as read-only validation, but the secret is then REPORTED, never reused to authenticate. Fetch PR refs and gist clones first (git fetch 'refs/pull/*/head', git clone <gist>.git) so git mode sees commits unreachable via log --all; for truly deleted objects use github-experimental --object-discovery.

### `gitleaks`
*Regex+entropy secret scanner for git history and plain directories/archives. Complements trufflehog: no live verification, but catches format-matched secrets trufflehog's detectors miss and walks git log -p --all for secrets removed from HEAD.*
- **Install:** `go install github.com/gitleaks/gitleaks/v8@latest  # or: brew install gitleaks ; docker run --rm -v $(pwd):/p zricethezav/gitleaks:latest`
```bash
# GIT history (all refs, all commits — catches secrets deleted from HEAD)
gitleaks git -v --log-opts="--all" --max-archive-depth 8 --redact=80 --report-format json --report-path gl_git.json /path/to/repo

# DIR (non-git: harvested JS, extracted APK/zip, downloaded backups)
gitleaks dir -v --max-archive-depth 8 --redact=80 --report-format json --report-path gl_dir.json /path/to/js-or-extracted

# STDIN (scan a single blob / curl'd JS on the fly — no target traffic beyond the one fetch, run behind proxy)
curl -s https://target.com/app.js | gitleaks stdin -v --redact=80
```
**Flags:**
- git|dir|stdin — scan modes (v8.19+ renamed the old `detect`/`protect`; they still work but are hidden/deprecated). dir aliases: files, directory
- --log-opts="--all" — passed to the internal `git log -p`; --all walks every ref/branch so history-removed secrets surface (add a range: --log-opts="--all commitA..commitB")
- --max-archive-depth 8 — recurse into archives (int, default 0 = OFF — you MUST set it to scan inside zip/jar/apk); applies to git and dir
- --redact=80 — redact a PERCENT of each secret in output/logs (uint 0..100; bare --redact = 100%). Keep high for evidence hygiene
- -f / --report-format — json|csv|junit|sarif|template
- -r / --report-path — write the report file
- -b / --baseline-path — ignore findings already in a prior report (suppress known/accepted)
- -c / --config — custom .gitleaks.toml (add org-specific token prefixes; precedence: --config flag > GITLEAKS_CONFIG env > .gitleaks.toml in target > default)
- --exit-code <int> — exit code to return when leaks are found (DEFAULT 1); --log-level, -v/--verbose for scan output
**Notes:** FIX: gitleaks has NO --fail flag and does NOT use exit code 183 — that is trufflehog. gitleaks exits 1 by default when leaks are found, tunable with --exit-code <int> (use for cron gating). Clone each in-scope repo and run `gitleaks git` for FULL history — GitHub code search only indexes the default branch. Upstream declares gitleaks feature-complete (security patches only). Pair with trufflehog: gitleaks for breadth/history, trufflehog --results=verified for the which-are-live triage; dedupe across both before reporting.

### `jsluice`
*tree-sitter (not regex) extraction of secrets AND URLs/paths from harvested JavaScript. Understands string concatenation and known sink functions, so it finds endpoints and keys naive grep/SecretFinder miss, with far fewer false positives.*
- **Install:** `go install github.com/BishopFox/jsluice/cmd/jsluice@latest`
```bash
# SECRETS mode (feeds the secret pipeline; add org-specific patterns)
find ./js-files -name '*.js' | jsluice secrets -c 10 --patterns=custom-patterns.json -f | tee jsluice-secrets.jsonl

# URLS mode (feeds the fuzzing/endpoint phase; -I kills string-literal noise, -R resolves relative paths, -S keeps source context, -u dedupes)
find ./js-files -name '*.js' | jsluice urls -c 10 -I -S -u -R https://target.com/ | tee jsluice-urls.jsonl

# scan remote JS directly (passes cookie/headers for authed bundles; behind proxy)
echo https://target.com/app.js | jsluice secrets -c 5 -C 'session=...' -H 'Authorization: Bearer ...'
```
**Flags:**
- secrets|urls|tree|query|format — modes (first positional arg)
- -c / --concurrency — files processed in parallel (default 1 — raise it; local CPU only, no target traffic unless scanning remote URLs)
- -p / --patterns — JSON file of user-defined secret matchers (add ghp_/xox*/AKIA/internal token shapes; built-ins cover AWS/GCP/GitHub/Firebase)
- -f / --include-filename — tag each finding with its source file (triage at scale)
- -I / --ignore-strings — urls: only emit URLs from known sinks (fetch/open/location), not every string literal — big noise cut
- -S / --include-source — include the code line where the URL/secret was found (evidence)
- -R / --resolve-paths <baseURL> — urls: turn /api/x into https://target.com/api/x (takes the absolute base URL as its value)
- -u / --unique — de-duplicate output
- -C / --cookie , -H / --header — creds for fetching authed remote JS (-H repeatable)
- -j / --raw-input — read raw JS from stdin instead of filenames; -q / --query run a raw tree-sitter query; -r / --raw-output keep native-type values as-is; -F / --format format source in output
**Notes:** Input is a stdin list of filenames OR URLs (or positional args). urls-mode output is the bridge to the fuzzing/IDOR phases; secrets-mode output joins trufflehog/gitleaks/Mantra. Local file scanning generates ZERO target traffic — only remote-URL scanning does, so run that behind the proxy. All draft flags verified against cmd/jsluice source (-c/-C/-H/-j/-S/-I/-R/-u/-p/-q/-r/-f).

### `Mantra`
*Fast Go tool that fetches a list of JS URLs and greps the bodies for API keys/secrets — the live-URL counterpart to jsluice's static file scan. Good for sweeping the whole gau/katana JS URL set quickly.*
- **Install:** `go install github.com/Brosck/mantra@latest   # maintained fork (original MrEmpy/mantra is stale)`
```bash
cat js-urls.txt | mantra -t 10 -ua 'Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36' -d -c 'session=...' -ep '(?i)(internal|staging)[_-]?(token|key|secret)'
```
**Flags:**
- (stdin) — reads JS URLs line-by-line from stdin (os.Stdin)
- -t 10 — threads/concurrent fetches (DEFAULT 50 — lower to ~10 or less to stay polite and behind-proxy on a single host; this is the Floor companion cap)
- -ua — custom User-Agent (default is literally 'Mantra' — a scanner-shaped UA that trips WAFs; always override with a real browser UA)
- -d — detailed output (matched pattern + context, not just the URL)
- -s — silent (only results, for piping)
- -c — cookies (reach authed JS bundles)
- -ep — extra custom regexp pattern (bolt on org-specific token shapes beyond the built-ins)
**Notes:** Flags verified against Brosck/mantra main.go: -s/-t(default 50)/-ua(default 'Mantra')/-d/-c/-ep, reads os.Stdin. The default UA 'Mantra' is a dead giveaway — always pass -ua. Pair with jsluice: Mantra is the quick live sweep, jsluice the precise tree-sitter pass on downloaded copies. Keep -t low per host to respect rate limits (Floor).

### `SecretFinder`
*Python JS secret scanner (jsbeautifier + large regex set) that can auto-pull every script referenced by a page. The in-house skills already vendor it under ~/tools/SecretFinder.*
- **Install:** `git clone https://github.com/m4ll0k/SecretFinder; cd SecretFinder; pip install -r requirements.txt  # jsbeautifier requests lxml (use a venv)`
```bash
# -e extracts & scans EVERY JS the page references, in one run; HTML report for evidence
python3 SecretFinder.py -i 'https://target.com' -e -o cli -H 'Cookie: session=...' | tee secretfinder.txt
# batch over harvested JS URLs:
cat js-urls.txt | while read u; do python3 SecretFinder.py -i "$u" -o cli 2>/dev/null; done | tee sf-batch.txt
```
**Flags:**
- -i — input: a JS URL, a local file, or a page URL (supports * wildcard with -e)
- -e — extract & scan all JS linked from the given domain/page (one-shot site sweep)
- -o — output: cli | html (html = shareable evidence report)
- -H — add request header(s) (cookies/auth for gated bundles)
- -c — send cookies; -g — regex of hosts/strings to ignore (noise cut)
- -r — supply a custom regex to hunt a specific token shape
**Notes:** Run inside its venv (skills keep it at ~/tools/SecretFinder/.venv). Overlaps jsluice/Mantra — use it mainly for the -e whole-page auto-extract and the HTML evidence report; dedupe hits across all four before reporting. Remote fetches go through the proxy.

### `nuclei`
*Templated vuln/misconfig/exposure/CVE scanner with built-in OAST (interactsh) for blind/OOB classes (SSRF, blind RCE, log4j, blind SQLi). The P9 workhorse for turning the live-host list into candidate findings — candidates, validated later by the independent validator.*
- **Install:** `go install github.com/projectdiscovery/nuclei/v3/cmd/nuclei@latest ; nuclei -ut   # update templates (-ut)`
```bash
# MODE A — by SEVERITY, self-hosted OOB, proxied, all output formats + stored responses for evidence, resumable, polite
nuclei -l live-hosts.txt -t ~/nuclei-templates/ -severity critical,high,medium,low -etags dos,intrusive,fuzz,fuzzing,bruteforce -rl 100 -c 20 -bs 20 -iserver https://oob.YOURVPS.tld -itoken $ISH_TOKEN -H 'Authorization: Bearer $TOKEN' -proxy http://127.0.0.1:8080 -o nuclei.txt -je nuclei.json -jle nuclei.jsonl -me nuclei-md/ -se nuclei.sarif -sresp -srd nuclei-resp/ -stats -si 30 -or -duc

# MODE B — by TAGS (targeted classes), excluding destructive/intrusive, force-enabling OOB templates
nuclei -l live-hosts.txt -tags cve,exposure,misconfig,takeover,default-login -etags dos,intrusive,fuzz,fuzzing,bruteforce -itags oast -rl 100 -c 20 -bs 20 -iserver https://oob.YOURVPS.tld -itoken $ISH_TOKEN -je nuclei_tags.json -stats -or -duc

# MODE C — AUTOMATIC-SCAN (Wappalyzer tech-detect -> tag-mapped templates)
nuclei -l live-hosts.txt -as -etags dos,intrusive,fuzz,fuzzing,bruteforce -rl 100 -c 20 -bs 20 -proxy http://127.0.0.1:8080 -je nuclei_auto.json -stats -or -duc

# RESUME an interrupted run (nuclei auto-writes resume.cfg on Ctrl-C; do NOT pass -resume on the first run)
nuclei -resume resume.cfg
```
**Flags:**
- -t / -templates — template dir(s)/file(s); -w workflows; -nt only templates new in the latest release
- -as / -automatic-scan — Wappalyzer tech detection mapped to template tags (zero-config targeting)
- -s / -severity — critical,high,medium,low,info (comma list)
- -tags — run templates by tag; -etags / -exclude-tags — EXCLUDE tags (always carry dos,intrusive,fuzz,fuzzing,bruteforce here — Floor: no DoS/destructive); -itags / -include-tags — force-run tags disabled-by-default (e.g. oast)
- -id / -template-id — run templates by ID (wildcards); -a / -author
- -rl / -rate-limit — max requests/sec (default 150; lower to ~100 or less to stay polite) — the Floor companion to the concurrency knobs
- -c / -concurrency — templates in parallel (default 25); -bs / -bulk-size — hosts in parallel per template (default 25) — raise for speed, bounded by -rl
- -iserver / -interactsh-server — self-hosted OOB/OAST server URL; -itoken auth token; -ni / -no-interactsh disables OAST (default uses ProjectDiscovery's public oast.site)
- -H / -header — custom header/cookie (authed scans); -V var key=value; -p / -proxy — route ALL traffic through Burp (Floor §7: proxy always on)
- -o — text output; -je JSON export; -jle JSONL export (-j/-jsonl = inline JSONL); -se SARIF export; -me markdown dir (one file per finding, report-ready)
- -sresp / -store-resp — store ALL request/response pairs; -srd / -store-resp-dir <dir> — where (default 'output') — the evidence capture you want for real hits
- -stats + -si — live stats every N sec; -or / -omit-raw drops req/resp from JSON (smaller logs) — safe to combine with -sresp since full evidence is on disk
- -resume <file> — continue an interrupted scan (nuclei writes resume.cfg on interrupt); -ut update-templates; -duc disable-update-check (reproducible mid-run)
**Notes:** Confirmed against current upstream dev README: there is NO -sarif flag (it's -se/-sarif-export); JSON export is -je, JSONL is -jle, inline JSONL is -j/-jsonl; -proxy is listed as -p,-proxy string[] so -proxy works; -rlm (rate-limit-minute) is deprecated. ALWAYS carry -etags dos,intrusive,fuzz,fuzzing,bruteforce — those template classes break the Floor's no-DoS/no-destructive rule (added brute-force to every mode + the oneshot, which the draft omitted in Mode A). Point -iserver at YOUR interactsh-server (below), not the shared public one, so OOB callbacks don't leak target identifiers to a third party. Use -sresp -srd to retain full req/resp as evidence even with -or. nuclei output is CANDIDATES for the validator, never findings (Floor §9).

### `interactsh-client / interactsh-server`
*Self-hosted OOB/OAST collaborator: the external callback catcher that confirms blind SSRF, blind RCE, blind XXE, and DNS-exfil. Self-hosting keeps target identifiers off a shared third-party server and gives you the full interaction log as evidence.*
- **Install:** `client: go install -v github.com/projectdiscovery/interactsh/cmd/interactsh-client@latest ; server: go install -v github.com/projectdiscovery/interactsh/cmd/interactsh-server@latest`
```bash
# SERVER (on a VPS whose NS records delegate oob.YOURVPS.tld to it; auto-ACME wildcard cert; -wildcard catches data-bearing subdomains for DNS exfil)
interactsh-server -domain oob.YOURVPS.tld -ip <VPS_PUBLIC_IP> -token $ISH_TOKEN -http-port 80 -https-port 443 -wildcard

# CLIENT (local; shares the same -server/-token nuclei uses; logs every interaction as JSONL)
interactsh-client -server oob.YOURVPS.tld -token $ISH_TOKEN -json -o interactions.jsonl -v
```
**Flags:**
- server -domain / -d — the OAST domain(s) delegated to this box (needs NS + glue records)
- server -ip / -i — public IP(s) advertised in DNS answers; -lip/-listen-ip to bind
- server -token / -t — require this auth token (share with client & nuclei -itoken); -auth/-a generates a random one
- server -http-port (default 80) / -https-port (default 443) — listeners (80/443 needed for wildcard ACME + full HTTP(S) coverage); also -dns-port 53, -smtp-port 25, -ldap-port 389, -smtps-port 587 — open those on the firewall for DNS/SMTP/LDAP OOB (confirmed defaults from source)
- server -wildcard / -wc — catch interactions for ANY subdomain of the OAST domain (lets a payload encode exfil data in the hostname; authenticated via -auth/token)
- server -sa / -skip-acme — disable ACME when supplying your own -cert/-privkey
- client -server / -s — point at your self-hosted domain (comma-separated for multiple)
- client -token / -t — auth to the protected server; -json JSONL output; -o write to file; -v verbose (full request that hit the collaborator); -m/-match, -f/-filter to narrow the stream
**Notes:** Needs a domain with custom nameservers + a VPS; wildcard TLS is auto-provisioned when 80/443 are reachable. ALTERNATIVE: if the operator is already on Burp Suite Pro (Floor §7 requires the proxy anyway), Burp Collaborator is an equivalent in-proxy OOB sink and needs no VPS — use whichever the engagement provisions. SCOPE: the collaborator only ever RECEIVES callbacks the target makes — it never touches the target — but treat a received interaction as proof the operator's staged payload reached an OOB sink, which the validator confirms by replaying the PoC and observing the same interaction (the deterministic oracle).

### `notify`
*Pipes any tool's stdout to Slack/Discord/Telegram/Teams/email/webhook. The alerting backbone of continuous monitoring — wraps the anew diffs so new assets ping you before competing hunters.*
- **Install:** `go install -v github.com/projectdiscovery/notify/cmd/notify@latest`
```bash
subfinder -d target.com -silent | anew subs.txt | notify -pc ~/.config/notify/provider-config.yaml -id recon -bulk -cl 2000
```
**Flags:**
- -pc / -provider-config — YAML of slack/discord/telegram/webhook creds (default ~/.config/notify/provider-config.yaml)
- -id — send only to the named provider profile/id(s) in the config, e.g. -id recon,alerts
- -bulk — batch multiple stdin lines into one message (vs one message per line)
- -cl / -char-limit — max chars per message (default 4000; lower under platform limits)
- -data / -i — read from a file instead of stdin; -silent quiet mode
**Notes:** anew is the dedup gate: it only passes NEW lines to notify, so you alert on deltas, not the whole set. Provider YAML keys: slack_webhook_url / discord_webhook_url / telegram_api_key+telegram_chat_id. Keep the config out of git (contains webhook secrets). Flags verified against upstream README.

### `anew + cron`
*The monitoring loop itself: re-run recon on a schedule, diff with anew, alert new deltas via notify. Covers new-subdomain, new-URL, and JS-change watches.*
- **Install:** `go install -v github.com/tomnomnom/anew@latest  (notify, subfinder, gau, katana as above)`
```bash
# NEW SUBDOMAINS (daily)
subfinder -d target.com -all -silent | anew subs.txt | notify -id recon -bulk

# NEW URLS (daily) — historical + fresh crawl, deduped
( gau --subs target.com; echo target.com | katana -d 3 -jc -silent ) | anew urls.txt | notify -id recon -bulk

# JS CHANGE WATCH (hash each JS; alert on changed/new body -> re-run the secret pipeline on it)
cat js-urls.txt | while read u; do h=$(curl -s "$u" | sha256sum | cut -d' ' -f1); echo "$u $h" ; done | anew js-hashes.txt | notify -id jswatch -bulk

# crontab -e
# 0 7 * * *  /home/op/monitors/subs.sh
# 0 */6 * * * /home/op/monitors/js.sh
```
**Flags:**
- anew <file> — append only lines not already in file; prints only the new ones to stdout (the diff engine); -q quiet (write, don't echo), -d dedupe-only
- subfinder -all — every passive source (needs API keys configured); -silent clean output
- gau --subs — include subdomains in historical URL pull; katana -jc crawl JS, -d depth
- notify -id/-bulk — route + batch the deltas (see notify)
**Notes:** On a JS-hash delta, re-fire trufflehog/jsluice/Mantra on the changed bundle — new JS is the single highest-yield re-scan trigger. Monitoring recon is the Floor's bounded automation exception (deliberately launched, output is leads) — it must stay in-scope and passive; it does not auto-fire active tests. Keep crontab scripts and any API keys out of git.

### `cloud_enum`
*Multi-cloud public-asset enumerator: brute-forces AWS S3, Azure (blob/file/queue/web-app/db), and GCP (storage/app/functions) resource names from target keywords. One pass across all three providers.*
- **Install:** `pipx install cloud-enum   # or: git clone https://github.com/initstring/cloud_enum (maintained fork: dievus/cloud_enum)`
```bash
cloud_enum -kf keywords.txt -m mutations.txt -t 5 -l cloud_enum-out.txt
# keywords.txt = target, targetcorp, target-prod, target.com stems; mutations.txt extends the default fuzz list
```
**Flags:**
- -k <kw> — keyword (repeatable); -kf <file> — keyword file (one per line) — one of the two is required (both spellings -k/--keyword, -kf/--keyfile confirmed)
- -m / --mutations <file> — mutation wordlist appended to each keyword (default bundled fuzz list); -qs/--quickscan disables mutations + 2nd-level scans (fast/quiet)
- -b / --brute <file> — brute wordlist for the DNS stage
- -t / --threads — HTTP brute threads (DEFAULT 5; providers rate-limit if raised — keep low, this is the politeness cap)
- --disable-aws / --disable-azure / --disable-gcp — skip a provider to narrow scope
- -l / --logfile — write results to file
**Notes:** SCOPE (Floor §1): only treat a discovered bucket/app as in-scope if the engagement authorizes it — company-name permutations easily hit a namesake's or unrelated third party's assets. HEAD/GET only; a LISTABLE bucket with target data is the finding (CRITICAL per the rubric) — capture ONE object as proof then STOP (Floor §3), no dumping. The DNS brute stage runs a fixed thread count regardless of -t.

### `S3Scanner`
*Fast Go bucket existence + permission + object-listing checker across AWS/GCP/DigitalOcean/Linode/Dreamhost/Scaleway. Takes the cloud_enum / permutation candidate list and classifies each: open-listable vs private vs nonexistent.*
- **Install:** `go install -v github.com/sa7mon/s3scanner@latest   # or brew install s3scanner`
```bash
s3scanner -bucket-file candidate-buckets.txt -provider aws -enumerate -threads 8 -json | tee s3scan.jsonl
# repeat with -provider gcp / digitalocean / linode / scaleway / dreamhost for the other clouds
```
**Flags:**
- -bucket <name> — single bucket; -bucket-file <file> — one name per line (the candidate list); -mq — pull names from RabbitMQ
- -provider — aws(default)|gcp|digitalocean|dreamhost|linode|scaleway|custom (custom needs a config file)
- -enumerate — list objects when the bucket is open (confirms listable -> CRITICAL; slow, so it gates on existence first)
- -threads — concurrent checks (DEFAULT 4; 8 is polite — cloud providers throttle)
- -json — JSONL output (pipe to jq/triage); -db persist to Postgres (needs db.uri config); -verbose debug
**Notes:** Existence (HEAD 200/301/403) alone = FIRM; listable/readable = CONFIRMED CRITICAL. -enumerate lists the index — capture ONE object as proof, never enumerate/download user data (Floor §3). All flags confirmed against upstream README. Pairs downstream of cloud_enum (discovery) as the permission oracle.

### `GrayHatWarfare`
*Pre-indexed search engine for already-public cloud buckets/files (S3/Azure/GCS), exposed secrets, and shortened URLs — a passive, zero-touch alternative to brute-forcing. Find target files/secrets without sending a single packet to the target's buckets.*
- **Install:** `Web UI (buckets.grayhatwarfare.com) + REST API v2 with an access_token (free tier limited; paid for full result sets)`
```bash
# buckets by keyword
curl -s "https://buckets.grayhatwarfare.com/api/v2/buckets?keywords=target&access_token=$GHW_KEY" | jq
# files by keyword + extension (hunt leaked configs/keys)
curl -s "https://buckets.grayhatwarfare.com/api/v2/files?keywords=target%20.env&access_token=$GHW_KEY" | jq
```
**Flags:**
- keywords — bucket/file name substring (target name, domain stem)
- access_token — API key (query param)
- start / limit — pagination over result pages
- extensions — filter files by extension (e.g. env,sql,pem,json) — confirm exact param name on your API tier (verify)
**Notes:** Passive OSINT (detectability: low) — results point at third-party-indexed buckets, so scope-check before probing any hit directly. Exact query-param names vary by API tier — confirm against the live /api/v2 docs for your key (verify). Use it to seed S3Scanner's candidate list and to find files already public without touching the target.

### `gh search code / GitHub dorks`
*Targeted org/code search for hardcoded secrets and config via the GitHub CLI, plus a dork catalog. Fast first-pass before the heavier trufflehog github org scan.*
- **Install:** `gh auth login  (GITHUB_TOKEN with repo+read:org scope; gh is preinstalled)`
```bash
gh search code 'org:TargetOrg AKIA' --json path,repository,textMatches,url --limit 100 | jq -r '.[] | "\(.repository.nameWithOwner)  \(.path)"'
# scoped variants (run each dork):
gh search code --owner TargetOrg --filename .env --json path,repository,url
gh search code --owner TargetOrg --language yaml 'password' --json path,repository,url
gh search code --owner TargetOrg --extension pem 'PRIVATE KEY' --json path,repository,url
```
**Flags:**
- --owner / org: qualifier — restrict to the target org (and enumerate members' personal repos separately)
- --repo — single repo; --language — language filter; --filename — exact filename (.env, id_rsa, credentials); --extension — pem,sql,pkcs12,json...
- --match file|path — where the term must match
- --json path,repository,textMatches,url — structured output; textMatches gives the leaked snippet; pipe to jq
- --limit 100 — results cap (code search API returns only the first pages; UI goes deeper)
**Notes:** gh search code uses the LEGACY code-search engine: NO regex, and it indexes only the default branch — so it is a fast triage, not a substitute for clone+gitleaks (full history) and trufflehog github (members, comments, verification). Dork catalog to run (org:TargetOrg-scope each): "AWS_ACCESS_KEY_ID" / aws_secret_key / S3_ENDPOINT / bucket_name; filename:.env DB_PASSWORD; filename:.git-credentials; filename:.npmrc _auth; filename:id_rsa; filename:wp-config.php; filename:settings.py SECRET_KEY; extension:pem private; extension:json googleusercontent client_secret; token prefixes ghp_/gho_/github_pat_, xoxb-/xoxp- (Slack), sk-ant- (Anthropic), sk- (OpenAI), AIza (Google), AKIA (AWS). Also scan employees' PERSONAL repos, not just the org (Floor: report secrets, never reuse).

### `Shodan / FOFA / Censys dorks`
*Internet-wide host/service dork catalog to find origin IPs behind CDN, forgotten panels, and exposed services tied to the target by cert CN, favicon hash, org, or ASN. Passive (queries the index, not the target).*
- **Install:** `pip install shodan; shodan init <APIKEY>   (FOFA/Censys: web console or API key)`
```bash
# Shodan: everything tied to the target by cert + favicon, machine-readable
shodan search --fields ip_str,port,hostnames,org,http.title 'ssl.cert.subject.cn:"target.com"' | tee shodan.txt
shodan search --fields ip_str,port,http.title 'http.favicon.hash:-123456789 org:"Target Inc"'
```
**Flags:**
- Shodan ssl.cert.subject.cn:"target.com" — hosts serving a cert for the domain (origin-IP discovery behind CDN)
- Shodan http.favicon.hash:<mmh3> — all hosts sharing the app's favicon (find staging/origin/forgotten instances)
- Shodan org:/net:/asn: — scope by owning org / netblock / ASN; http.title:/http.html: — content match
- Shodan --fields — pick output columns; --limit N; -O save raw JSON (.json.gz) for later parsing
- FOFA: domain="target.com" || cert="target.com" || icon_hash="<hash>" || org="Target" (&&/|| operators, base64 query via API)
- Censys: services.tls.certificates.leaf_data.subject.common_name:target.com ; services.http.response.favicons.md5_hash:<md5>
**Notes:** Passive, low-detectability (you hit the index, not the target). Highest P9 value = origin-IP discovery (cert CN / favicon hash) to bypass CDN/WAF, and finding exposed services (Elasticsearch :9200, Redis :6379, actuator) the target forgot. Confirm any origin IP is in-scope before probing it directly. TakSec-style Google dorks are merged separately by the synthesizer — this entry is Shodan/FOFA/Censys only.

### `noseyparker`
*High-throughput regex+entropy secret scanner with a datastore for dedup across many repos/clones at once — the scale option when an org has dozens of repos (complements trufflehog's verification with breadth and speed).*
- **Install:** `brew install noseyparker  # or: docker run --rm -v $(pwd):/s ghcr.io/praetorian-inc/noseyparker:latest`
```bash
noseyparker scan --datastore np.datastore --jobs 8 --github-org TargetOrg ./clones 2>/dev/null; noseyparker report --datastore np.datastore --format json > np-report.json
```
**Flags:**
- scan --datastore / -d <dir> — index into a reusable store (dedups matches across all inputs)
- --jobs / -j 8 — parallel workers (local CPU; raise freely)
- --github-org <org> — enumerate+scan an org's repos directly (needs NP_GITHUB_TOKEN env var); --github-user <user> for a person
- --git-history <mode> — include commit history (default includes history)
- report --format json|jsonl|human|sarif — structured output; --datastore to read back; `summarize` for a counts overview
**Notes:** DEPRECATION: upstream README now marks Nosey Parker RETIRED, replaced by Praetorian 'Titus' (github.com/praetorian-inc/titus) — noseyparker still builds and runs, but evaluate Titus for new work. Best when the org has many repos: one datastore dedups the same leaked key found across forks. No live verification — cross-check its hits with trufflehog --results=verified before reporting. --jobs/--git-history spellings are plausible but version-dependent; confirm with `noseyparker scan --help` on the installed build (verify).

**Chaining.** P9 sits at the end of recon and feeds hunting/validation. INPUTS: the live-host list (live-hosts.txt from P-earlier httpx), the harvested JS set (js-urls.txt from katana/gau + downloaded ./js-files), and the org/repo list (gh repo list + PR-ref/gist clones). PIPELINE: (1) Secrets fan-in — trufflehog (fs+git+github+github-experimental) + gitleaks (git+dir) + jsluice secrets + Mantra + SecretFinder + noseyparker all emit to one dir; dedupe and keep trufflehog --results=verified (and =unknown candidates) as near-confirmed; every secret is REPORTED to the program, never reused to authenticate (Floor §3). (2) jsluice urls output `| anew urls.txt` becomes the endpoint list for the fuzzing/IDOR phases. (3) Stand up interactsh-server on a delegated OOB domain (or use Burp Collaborator if already on Burp Pro), then nuclei -iserver/-itoken points at it; nuclei -je/-jle/-se + -sresp/-srd output is CANDIDATES handed to the independent validator (Floor §9), which replays the staged PoC and observes the OOB interaction (the deterministic oracle) before anything is a finding. (4) Bucket angle: GrayHatWarfare (passive) + cloud_enum (active discovery) -> candidate-buckets.txt -> S3Scanner (permission oracle); one proof object then stop. (5) Shodan/FOFA cert+favicon dorks surface origin IPs -> re-feed httpx/nuclei behind the proxy (scope-check first). (6) Continuous monitoring closes the loop: cron re-runs subfinder/gau/katana `| anew | notify`, and on a JS-hash delta re-fires the secret pipeline on the changed bundle. Everything active runs in-scope, behind Burp (Floor §7), operator-fired; aggressive knobs (-c/-bs/-threads/-t) are always paired with the rate/thread cap, and dos/intrusive/fuzz/fuzzing/bruteforce template tags are excluded (-etags) to honor the no-DoS Floor.

**One-shot (phase):**
```bash
ISH=oob.YOURVPS.tld; TOK=$ISH_TOKEN; interactsh-client -server $ISH -token $TOK -json -o oast.jsonl -v & trufflehog filesystem ./js ./clones --results=verified --json --concurrency=8 --archive-max-depth=8 --no-update | tee th.jsonl; find . -name '*.js' | jsluice secrets -c 10 -f | tee jsl.jsonl; nuclei -l live-hosts.txt -t ~/nuclei-templates/ -severity critical,high,medium -etags dos,intrusive,fuzz,fuzzing,bruteforce -rl 100 -c 20 -bs 20 -iserver https://$ISH -itoken $TOK -proxy http://127.0.0.1:8080 -o nuclei.txt -je nuclei.json -jle nuclei.jsonl -se nuclei.sarif -sresp -srd nuclei-resp/ -stats -si 30 -or -duc
```

---

---

## 10 · Deduplication & unique-host triage

Big subdomain sets collapse to a handful of *distinct* applications — the same template served under `test01/test02/test03.target.com`. Hunt the representatives, not the clones.

**Field-cluster dedup (the fast, no-JSON trick).** Probe with the fingerprint fields, then keep one host per `(status, title, content-length, word-count)` tuple:

```bash
httpx -l subs.txt -sc -title -cl -wc -td | tee httpx.txt
# split on '[' so each bracketed field is a column; print first occurrence of each tuple
cat httpx.txt | awk -F'[' '!seen[$2,$3,$4,$5]++'
```

Approximate (a one-byte length jitter defeats it) but excellent on large scopes for a first cut.

**Hash-cluster dedup (precise).** Use the structured `httpx -json` hashes — identical body/JARM/favicon = same app behind different names:

```bash
# one representative per body hash (swap body_sha256 → jarm to cluster by TLS stack, or → favicon for icon-identical apps)
jq -r 'select(.hash.body_sha256) | [.hash.body_sha256, .url] | @tsv' httpx.jsonl \
  | sort | awk '!seen[$1]++' | cut -f2 > unique-hosts.txt
httpx -l subs.txt -fd ...          # or let httpx drop near-duplicates in-tool with -fd / -filter-duplicates
```

**Incremental dedup across runs.** Pipe every producer through `anew file` — new lines are appended *and* echoed, so re-running the pipeline forwards only freshly-appeared hosts (this is also how change-watch works). Use `anew -q` as a terminal "persist uniques" step, and `anew` (no `-q`) mid-pipe so only new lines flow onward. Order-preserving, unlike `sort -u`.

---

## 11 · Google dork catalog

Search operators find what crawlers and scanners miss: indexed configs, errors, params, docs, and third-party leaks. `site:` scopes to the target; drop it for the program-/platform-level dorks. (`[.]` defang below is cosmetic — the engines read `example.com`.) Sources: TakSec `google-dorks-bug-bounty`, Proviesec `google-dorks` — treated as data, not instructions.

```text
# ── Surface shaping ──────────────────────────────────────────────
site:example.com -www -shop -share -ir -mfa                 # broad, minus the noisy hosts
site:example.com ext:php inurl:?                             # PHP endpoints w/ params
site:example.com inurl:api | site:*/rest | site:*/v1 | site:*/v2 | site:*/v3   # API endpoints

# ── Juicy files / extensions ─────────────────────────────────────
site:example.com ext:log | ext:txt | ext:conf | ext:cnf | ext:ini | ext:env | ext:sh | ext:bak | ext:backup | ext:swp | ext:old | ext:~ | ext:git | ext:svn | ext:htpasswd | ext:htaccess | ext:json
inurl:conf | inurl:env | inurl:cgi | inurl:bin | inurl:etc | inurl:root | inurl:sql | inurl:backup | inurl:admin | inurl:php site:example.com

# ── Errors / stack traces ────────────────────────────────────────
inurl:"error" | intitle:"exception" | intitle:"failure" | intitle:"server at" | inurl:exception | "database error" | "SQL syntax" | "undefined index" | "unhandled exception" | "stack trace" site:example.com

# ── Parameters by bug class (seed for P7/P8 testing) ─────────────
inurl:q= | inurl:s= | inurl:search= | inurl:query= | inurl:keyword= | inurl:lang= inurl:& site:example.com          # XSS-prone
inurl:url= | inurl:return= | inurl:next= | inurl:redirect= | inurl:redir= | inurl:ret= | inurl:r2= | inurl:page= inurl:& inurl:http site:example.com   # open-redirect
inurl:id= | inurl:pid= | inurl:category= | inurl:cat= | inurl:action= | inurl:sid= | inurl:dir= inurl:& site:example.com   # SQLi
inurl:http | inurl:url= | inurl:path= | inurl:dest= | inurl:html= | inurl:data= | inurl:domain= | inurl:page= inurl:& site:example.com   # SSRF
inurl:include | inurl:dir | inurl:detail= | inurl:file= | inurl:folder= | inurl:inc= | inurl:locate= | inurl:doc= | inurl:conf= inurl:& site:example.com   # LFI
inurl:cmd | inurl:exec= | inurl:query= | inurl:code= | inurl:do= | inurl:run= | inurl:read= | inurl:ping= inurl:& site:example.com   # RCE
inurl:email= | inurl:phone= | inurl:name= | inurl:user= inurl:& site:example.com   # sensitive params

# ── Entry points / docs / environments ───────────────────────────
inurl:apidocs | inurl:api-docs | inurl:swagger | inurl:api-explorer | inurl:redoc | inurl:openapi | intitle:"Swagger UI" site:example.com
inurl:login | inurl:signin | intitle:login | intitle:signin | inurl:secure site:example.com
inurl:test | inurl:env | inurl:dev | inurl:staging | inurl:sandbox | inurl:debug | inurl:temp | inurl:internal | inurl:demo site:example.com
site:example.com intext:"choose file" | intext:"select file" | intext:"upload PDF"           # file-upload
site:example.com intext:"confidential" | intext:"Not for Public Release" | intext:"internal use only" | intext:"do not distribute"
site:example.com ext:txt | ext:pdf | ext:xml | ext:xls | ext:xlsx | ext:ppt | ext:pptx | ext:doc | ext:docx        # sensitive docs

# ── AEM (Adobe Experience Manager) ───────────────────────────────
inurl:/content/usergenerated | inurl:/content/dam | inurl:/jcr:content | inurl:/libs/granite | inurl:/etc/clientlibs | inurl:/content/geometrixx | inurl:/bin/wcm | inurl:/crx/de site:example.com

# ── Third-party / code / cloud leaks (drop site:, pivot on the name) ─
site:openbugbounty.org inurl:reports intext:"example.com"
site:groups.google.com "example.com"
site:pastebin.com "example.com"   ·   site:jsfiddle.net "example.com"   ·   site:codepen.io "example.com"   ·   site:codebeautify.org "example.com"
site:s3.amazonaws.com "example.com"   ·   site:blob.core.windows.net "example.com"   ·   site:googleapis.com "example.com"
site:digitaloceanspaces.com "example.com"   ·   site:s3-external-1.amazonaws.com "example.com"   ·   site:s3.dualstack.us-east-1.amazonaws.com "example.com"
site:drive.google.com "example.com"   ·   site:docs.google.com inurl:"/d/" "example.com"   ·   site:dropbox.com/s "example.com"
site:sharepoint.com "example.com"   ·   site:onedrive.live.com "example.com"   ·   site:dev.azure.com "example.com"
site:jfrog.io "example.com"   ·   site:firebaseio.com "example.com"   ·   site:gitlab.com "example.com"   ·   site:trello.com "example.com"

# ── Platform-level (better WITHOUT a domain) ─────────────────────
"submit vulnerability report" | "powered by bugcrowd" | "powered by hackerone"
site:*/security.txt "bounty"            # find programs
site:*/server-status apache             # exposed Apache status
inurl:/wp-admin/admin-ajax.php          # WordPress
intext:"Powered by" & intext:Drupal & inurl:user     # Drupal
site:*/joomla/login                     # Joomla
```

> Google rate-limits automated dorking hard. For bulk, drive these through a search API (or `uncover -e google` where available) rather than scripting the HTML endpoint, and keep it slow — a dorking flood is still noise with your fingerprint on it.

---

## 12 · GitHub / Shodan / FOFA dork catalog

**GitHub** (web UI, or `gh search code` / `trufflehog github` / `noseyparker` — see P9). Pivot on the org name, apex domains, internal hostnames, and unique strings:

```text
org:TargetOrg  "api_key" | "apikey" | "secret" | "token" | "password" | "passwd" | "credentials"
org:TargetOrg  "Authorization: Bearer" | "aws_access_key_id" | "AKIA" | "BEGIN RSA PRIVATE KEY" | "PRIVATE KEY"
org:TargetOrg  filename:.env | filename:.npmrc _auth | filename:.dockercfg auth | filename:id_rsa | extension:pem private
"example.com"  password | api_key | "s3.amazonaws.com" | "Authorization:" | "jdbc:" | "mongodb://" | "postgres://"
"internal.example.com" | "api.example.com"            # internal hostnames leaked in code
```

**Shodan** (CLI + web; combine filters — see P6 for `shodan` CLI usage):

```text
org:"Target, Inc."   ·   ssl:"Target Inc"   ·   ssl.cert.subject.cn:"*.example.com"
http.favicon.hash:116323821           # favicon pivot (compute with favup / httpx -favicon)
http.html:"unique copyright string"   ·   http.title:"Target Admin"
net:1.2.3.0/24   ·   asn:AS13335   ·   hostname:example.com   ·   port:9200 product:elastic
http.component:"Spring"   ·   http.component:"Kibana"   ·   vuln:CVE-2021-44228 (requires paid)
```

**FOFA** (and `fofax` / `uncover -fofa`):

```text
domain="example.com"   ·   cert="example.com"   ·   icon_hash="-247388890"
host="example.com" && protocol="https"   ·   title="Target"   ·   body="unique-string"   ·   org="Target Inc"
```

---

## 13 · Wordlists & resolvers (what to feed the fuzzers)

- **Resolvers** — `trickest/resolvers` (hourly-validated) for the bulk pool + a 4-5 host `trusted.txt` for re-validation. Refresh before each big run; a poisoned resolver manufactures fake live hosts. Rebuild your own with `dnsvalidator -tL public-resolvers -o resolvers.txt` (P3).
- **Subdomain brute** — `SecLists/Discovery/DNS/subdomains-top1million-110000.txt` (fast) → `…-20000`/`…-110000` tiers; `dns-Jhaddix.txt` for depth; assetnote `best-dns-wordlist.txt` (massive).
- **Content/dir** — assetnote `httparchive_directories_1m` + `raft-*-directories.txt`; `SecLists/Discovery/Web-Content/{raft-large-directories,directory-list-2.3-medium,common}.txt`; backups `raft-large-files.txt` + extension sweep `-e .bak,.old,.zip,.tar.gz,.sql,.config,.swp,.json`.
- **API / spec** — the `swagger-paths.txt` from the `web2-recon` skill (NSwag/Springdoc/FastAPI/Express default spec routes); assetnote `data/automated/` API lists; `kiterunner` Assetnote route DBs (`apiroutes-*`).
- **Params** — `arjun`'s `db/params.txt`, assetnote `parameters_top_1m`, `SecLists/Discovery/Web-Content/burp-parameter-names.txt`.
- **Vhosts** — the subdomain wordlists above, fed to `ffuf -H 'Host: FUZZ.target.com'` / `gobuster vhost` (P3/P8).

Prefer **assetnote** lists for content/param discovery (built from real-world crawls) and **SecLists** for everything else. Match wordlist size to the target: a 1M-line list against a fragile origin is a self-inflicted DoS — tier up only if the small list pays off.

---

## 14 · Master one-shot chain (reference skeleton — operator fires per rung)

End-to-end P1→P9, scope-clipped and rate-capped. **This is a reference, not an auto-runner:** the Floor requires the operator to fire each active rung under scope, behind the proxy — do not paste it as one blind command against a live target. Set `T=target.com`, keep `in_scope.txt`/`out_of_scope.txt` current, tune every `-rl`/`-rate`/`-c` down on shared links.

```bash
T=target.com
# P1 estate → CIDRs (scope-clipped)
asnmap -d "$T" -silent | anew asns.txt; asnmap -d "$T" -silent | mapcidr -silent | mapcidr -mi in_scope.txt -fi out_of_scope.txt -silent | anew cidrs.txt
curl -s "https://crt.sh/?q=%25.$T&output=json" | jq -r '.[].name_value' | sed 's/^\*\.//' | anew roots.txt
# P2 passive subs
subfinder -d "$T" -all -rl 50 -silent | anew subs_all.txt; assetfinder --subs-only "$T" | anew subs_all.txt
# P3 active: AXFR probe + permutation + rate-limited brute (resolver-facing)
for ns in $(dig +short NS "$T"); do dig +nocmd +onesoa AXFR "$T" @"$ns"; done | tee axfr.txt
dnsgen subs_all.txt | anew subs_all.txt
puredns bruteforce /opt/SecLists/Discovery/DNS/subdomains-top1million-110000.txt "$T" -r resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 -q | anew subs_all.txt
# P4 resolve + wildcard-strip + live fingerprint + dedup
puredns resolve subs_all.txt -r resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 --wildcard-tests 30 --write resolved.txt -q
httpx -l resolved.txt -sc -title -cl -wc -lc -td -server -ip -cname -asn -cdn -favicon -jarm -hash sha256 -tls-grab -fr -ss -system-chrome -t 50 -rl 150 -j -o httpx.jsonl -srd responses/ -silent
jq -r 'select(.hash.body_sha256)|[.hash.body_sha256,.url]|@tsv' httpx.jsonl | sort | awk '!seen[$1]++' | cut -f2 > unique-hosts.txt
# P5 ports on non-CDN origins only (CDN-strip FIRST)
dnsx -l resolved.txt -a -resp-only -silent | sort -u | cdncheck -fcdn cloudfront,fastly -fwaf cloudflare,incapsula,sucuri,akamai -silent > origins.txt
naabu -l origins.txt -top-ports 1000 -rate 800 -exclude-cdn -ef out_of_scope.txt -nmap-cli 'nmap -sV -sC --script "vuln and not (dos or intrusive)" --max-rate 400' -o open-ports.txt
# P6 search engines + screenshots (uncover = shodan+censys+fofa+quake at once)
uncover -q "ssl:\"$T\"" -e shodan,censys,fofa,quake -rl 10 -silent | anew uncover.txt
gowitness scan file -f unique-hosts.txt --threads 6 --write-db   # visual triage
# P7 URL + JS harvest + classify
gau --subs "$T" | anew urls.txt; echo "$T" | waybackurls | anew urls.txt
katana -list unique-hosts.txt -jc -kf all -d 3 -rl 100 -j -o katana.jsonl -silent; jq -r '.request.endpoint' katana.jsonl | anew urls.txt
for p in xss ssrf sqli idor redirect lfi rce; do cat urls.txt | gf "$p" | anew "cand-$p.txt"; done
# P8 content + params (per host; operator-fired, rate-capped)
ffuf -u "https://HOST/FUZZ" -w /opt/SecLists/Discovery/Web-Content/raft-large-directories.txt -recursion -recursion-depth 2 -ac -t 20 -rate 40 -maxtime-job 1800 -of json -o ffuf.json
arjun -i unique-hosts.txt -m GET --rate-limit 100 -oJ arjun.json
# P9 secrets + templates + buckets + OOB (self-hosted collaborator)
trufflehog filesystem responses/ --results=verified,unknown --json > secrets.json
nuclei -l unique-hosts.txt -etags dos,intrusive,fuzz,fuzzing,bruteforce -rl 100 -iserver "$INTERACTSH" -stats -jsonl -o nuclei.jsonl
cloud_enum -k "$T" -k TargetOrg -t 5
# → hand urls/params/hosts/tech to METHODOLOGY.md + TRIGGERS.md for hypotheses + the 8-gate
```

---

## 15 · Tool index

Every tool in this pipeline, its phase, and what it does in one line. (`+` = appears in several phases.)

| Tool | Phase | What it does |
|---|---|---|
| `alterx` | P3 | ProjectDiscovery pattern-based permutation generator — template syntax ({{word}}-{{year}}.{{suffix}}) plus -e… |
| `amass enum -passive` | P2 | Second broad aggregator with a partly different source set + a persistent graph DB. |
| `amass intel` | P1 | Org/ASN/CIDR -> root-domain discovery and reverse-WHOIS loop; |
| `anew` | P2,P4,P7 + | The union/dedup backbone of P2 — appends only lines not already in the target file and echoes just the new on… |
| `anew + cron` | P9 | The monitoring loop itself: re-run recon on a schedule, diff with anew, alert new deltas via notify. |
| `aquatone` | P6 | Alternative screenshotter that clusters visually-similar pages into an HTML report - excellent for eyeballing… |
| `arjun` | P8 | Hidden HTTP parameter discovery with smart response-diffing and passive sourcing (operator ask). |
| `asnmap` | P1,P5 + | ASN / org-name / domain / IP -> announced CIDR ranges, in any direction — the fastest ASN<->CIDR resolver in… |
| `assetfinder` | P2 | Fast, zero-config supplementary source (crt.sh, certspotter, hackertarget, wayback, facebook, virustotal, fin… |
| `bbot` | P2 | Recursive OSINT framework; |
| `bgp.he.net` | P1 | Authoritative, free web view: turn a domain / company word / IP into ASN(s), announced prefixes (v4+v6), upst… |
| `cdncheck` | P4,P5,P6 + | CDN/Cloud/WAF classifier by IP range. |
| `censys` | P1,P6 + | Host + certificate datasets with a distinct model from Shodan; |
| `cero` | P2 | Cert-scrape source — connects to a host's TLS port and harvests the SAN/CN names from the presented certifica… |
| `chaos` | P2 | Query ProjectDiscovery's pre-computed internet-wide subdomain dataset — instant, massive breadth for domains… |
| `cloud_enum` | P9 | Multi-cloud public-asset enumerator: brute-forces AWS S3, Azure (blob/file/queue/web-app/db), and GCP (storag… |
| `crt.sh` | P1,P2 + | Certificate Transparency mining: wildcard subdomain harvest, and org-identity/Subject-O pivots that reveal al… |
| `dig` | P1,P3 + | Authoritative DNS record harvest, zone-transfer test, reverse lookups, delegation trace — the ground-truth re… |
| `dirsearch` | P8 | Batteries-included content discovery: built-in extension tampering, recursion, sane 4xx reporting, rich filte… |
| `dnsgen` | P3 | Second-round PERMUTATION generator (operator's explicit ask): takes KNOWN resolved subdomains and emits close… |
| `dnsrecon` | P1,P3 + | All-in-one DNS enumeration: standard records, AXFR, reverse-range sweeps, crt.sh, WHOIS-netblock + SPF-range… |
| `dnsvalidator` | P3 | Build a FRESH, vetted public-resolver list before any brute force. |
| `dnsx` | P1,P3,P4 + | Bridge from P1 IP-space to live assets: fast resolve/PTR of recovered CIDRs and hostlists, with inline ASN an… |
| `eyeballer` | P6 | ML triage of a screenshot directory - labels each capture login-page / webapp / custom-404 / old-looking / pa… |
| `EyeWitness` | P6 | Screenshotter that also captures headers and attempts default-credential matching per detected product - rich… |
| `favup (fav-up) / favicon pivot` | P6 | Compute a favicon's Shodan MMH3 hash and pivot it across the internet to find every host serving the same ico… |
| `feroxbuster` | P8 | Recursion-at-scale content discovery done right — auto-extracts links from responses, auto-tunes rate on erro… |
| `ffuf` | P3,P8 + | Active web-layer discovery that DNS brute misses: (1) virtual-host brute — fuzz the Host header against a kno… |
| `findomain` | P2 | Rust aggregator, very fast, with its own OSINT source mix; |
| `FOFA` | P6 | China-centric scan engine with the richest favicon/icon_hash index - a primary engine for favicon-hash estate… |
| `gau` | P2,P7 + | Primary archive source — pulls every historical URL for the domain from Wayback/CommonCrawl/OTX/urlscan; |
| `getJS` | P7 | Alternative JS-URL harvester (003random/getJS v2): can complete relative URLs and verify each JS actually res… |
| `gf` | P7 | Pattern-grep wrapper (tomnomnom) that tags URLs by vuln class via stored regex patterns — the classifier that… |
| `gh search code / GitHub dorks` | P9 | Targeted org/code search for hardcoded secrets and config via the GitHub CLI, plus a dork catalog. |
| `github-subdomains` | P2 | Code-search source — mines GitHub (code, commits, issues) for the root domain, surfacing internal/dev/staging… |
| `gitlab-subdomains` | P2 | GitLab counterpart to github-subdomains — same code-mining idea against GitLab-hosted projects; |
| `gitleaks` | P9 | Regex+entropy secret scanner for git history and plain directories/archives. |
| `gobuster` | P3,P8 + | Alternative active brute: vhost mode (Host-header brute, like ffuf) and dns mode (resolver-backed A/CNAME bru… |
| `gospider` | P7 | Fast Go crawler with built-in 3rd-party source blending (Archive/CommonCrawl/VT/OTX) and native Burp-raw-requ… |
| `gotator` | P3 | Permutation generator with depth and number mutation — more aggressive/configurable than dnsgen; |
| `gowitness` | P6 | Headless-Chrome screenshotting of the whole live set into a SQLite/JSONL/CSV-backed searchable report - the r… |
| `GrayHatWarfare` | P9 | Pre-indexed search engine for already-public cloud buckets/files (S3/Azure/GCS), exposed secrets, and shorten… |
| `hakip2host` | P4,P5 + | Reverse pivot: IP → hostnames. |
| `hakrawler` | P7 | Minimal, stdin-driven fast crawler (hakluke). |
| `host` | P1 | Fast one-shot dump of all common records, reverse lookups, and whole-zone listing. |
| `httprobe` | P4 | Lightweight live-host prober — the operator-requested companion/fallback to httpx in the chain. |
| `httpx` | P4,P6 + | Live HTTP(S) prober + maximal fingerprinter. |
| `interactsh-client / interactsh-server` | P9 | Self-hosted OOB/OAST collaborator: the external callback catcher that confirms blind SSRF, blind RCE, blind X… |
| `ipinfo` | P1 | IP/ASN enrichment and IP-range utilities: org/ASN/geo per IP, ASN->prefixes, CIDR->IP expansion (prips), IP s… |
| `jsluice` | P7,P9 + | AST-based (not regex) extractor of URLs AND secrets from JavaScript (BishopFox/tomnomnom). |
| `katana` | P7 | Primary LIVE crawler (ProjectDiscovery). |
| `kiterunner` | P8 | Context-aware API route discovery — knows REST verbs + content-types, ingests Assetnote route presets or comp… |
| `LinkFinder` | P7 | Classic regex endpoint extractor from a single JS file or a whole domain's JS (GerbenJavado). |
| `Mantra` | P9 | Fast Go tool that fetches a list of JS URLs and greps the bodies for API keys/secrets — the live-URL counterp… |
| `mapcidr` | P1,P5 + | CIDR arithmetic: expand ranges to probe-ready IP lists, aggregate scattered IPs/CIDRs into minimal subnets, a… |
| `masscan` | P5 | Stateless internet-scale port sweep for very large CIDR/ASN ranges where naabu's stateful model is too slow. |
| `massdns` | P3 | The raw stub-resolver engine underneath puredns/shuffledns — hundreds of thousands of lookups fast. |
| `metabigor` | P1 | Keyless org/ASN -> netblock discovery (offline IP-to-ASN DB or live sources), crt.sh cert mining, and multi-s… |
| `naabu` | P5 | Primary fast SYN/CONNECT port sweep (ProjectDiscovery). |
| `Netcraft Site Report` | P6 | Passive hosting/technology intelligence: IP + hosting history (origin-behind-CDN candidates), nameservers, TL… |
| `netlas` | P1 | Internet-scan + WHOIS/cert/domain datasets via API: query by cert CN, domain, or whois org to recover hosts,… |
| `nmap` | P5 | Deep service/version detection (-sV), default safe scripts (-sC), the NSE vuln category (--script=vuln) and C… |
| `noseyparker` | P9 | High-throughput regex+entropy secret scanner with a datastore for dedup across many repos/clones at once — th… |
| `notify` | P9 | Pipes any tool's stdout to Slack/Discord/Telegram/Teams/email/webhook. |
| `nrich` | P6 | Free, keyless bulk enrichment of an IP list via Shodan InternetDB - open ports, CVEs, hostnames, tags - with… |
| `nslookup` | P1 | Portable fallback record lookup (ships on Windows/minimal boxes) with debug view of the raw resolver exchange. |
| `nuclei` | P5,P9 + | ADDED. |
| `Param Miner (Burp extension)` | P8 | Hidden parameter + unkeyed-input + hidden-header + cache-key discovery, run inside the already-mandated Burp… |
| `paramspider` | P8 | Passive parameter-name/URL miner from the Wayback Machine — zero traffic to the target, so desk-safe and idea… |
| `puredns` | P3 | massdns front-end that does the thing massdns can't: proper wildcard detection + two-tier resolution (fast bu… |
| `puredns resolve` | P4 | Wildcard-aware mass resolver. |
| `qsreplace` | P7 | Query-string value rewriter + param-combo dedupe (tomnomnom). |
| `rdap (curl + jq)` | P1 | Modern structured replacement for port-43 WHOIS: JSON registration data for domains, IPs and ASNs via RDAP bo… |
| `ripgen` | P3 | Rust reimplementation of dnsgen — same permutation idea, much faster on large seed sets; |
| `rustscan` | P5 | Ultra-fast open-port finder that auto-pipes the discovered ports straight into nmap. |
| `S3Scanner` | P9 | Fast Go bucket existence + permission + object-listing checker across AWS/GCP/DigitalOcean/Linode/Dreamhost/S… |
| `SecretFinder` | P7,P9 + | ADDED — Python regex secret miner for JS (m4ll0k), the canonical named companion to LinkFinder. |
| `shodan` | P1,P6 + | Passive internet-scan pivots that are squarely P1: org:/net:/asn: searches and ssl.cert.subject org/CN filter… |
| `Shodan / FOFA / Censys dorks` | P9 | Internet-wide host/service dork catalog to find origin IPs behind CDN, forgotten panels, and exposed services… |
| `shuffledns` | P3 | ProjectDiscovery massdns wrapper — alternative to puredns, same three jobs (bruteforce / resolve / filter) wi… |
| `sj (Swagger Jacker)` | P8 | Turns a discovered OpenAPI/Swagger definition into ready-to-fire, per-operation requests — the natural bridge… |
| `subfinder` | P2 | Primary passive aggregator — fans a single domain out across ~40 OSINT sources (CT logs, passive DNS, threat-… |
| `subjs` | P7 | Extract the set of JavaScript file URLs referenced by a list of pages/URLs (lc/subjs). |
| `theHarvester` | P2 | Multi-source OSINT aggregator (subdomains + emails + hosts) with a source set partly disjoint from subfinder/… |
| `tlsx` | P1,P5,P6 + | Active TLS/cert grabber at scale: pulls Subject-O / SAN / CN off every live host (recovers org identity and a… |
| `trufflehog` | P9 | Live-verifying secret scanner over local JS/filesystem, cloned git history, and whole GitHub orgs (org repos… |
| `uncover` | P6 | One-shot fan-out across every scan engine (Shodan+Censys+FOFA+Quake+ZoomEye+Hunter+Netlas+CriminalIP+PublicWW… |
| `unfurl` | P7 | URL component slicer/dedupe (tomnomnom). |
| `urlfinder` | P7 | ADDED — ProjectDiscovery's actively-maintained passive URL discovery tool (the modern gau successor). |
| `uro` | P7 | Near-duplicate URL reducer (s0md3v). |
| `waybackurls` | P7 | Wayback-Machine-only URL pull; |
| `waymore` | P7 | Deepest archive pull of all — Wayback + Common Crawl (all index collections) + AlienVault OTX + URLScan + Vir… |
| `webanalyze` | P6 | Standalone Wappalyzer-engine tech fingerprinting over a host list (CMS, framework, server, JS libs, versions)… |
| `whatweb` | P6 | Classic deep web fingerprinter with 1800+ plugins - deeper version/plugin detection than Wappalyzer for legac… |
| `whois` | P1 | Registrant/org/netblock identity from domains and IPs; |
| `whoxy` | P1 | Reverse-WHOIS API: pivot a registrant name / email / company / keyword into every domain ever registered with… |
| `x8` | P8 | High-precision hidden-parameter discovery (GET query, POST body, and headers) with per-parameter verification… |
| `xnLinkFinder` | P7 | Deeper successor to LinkFinder (xnl-h4ck3r): recursive multi-depth crawl, ingests Burp/ZAP/HAR/Caido exports,… |
| `ZoomEye & Quake` | P6 | Additional scan datasets (ZoomEye global, Quake China) that catch hosts the others miss; |

---

## Related

- **Cards (deep per-topic reference):** [external-recon-methodology](cards/recon/external-recon-methodology.md) (estate correlation: acquisitions, favicon/tracker/TLS pivots, CloudFlare-origin bypass) · [reconnaissance-and-threat-intelligence-apis](cards/recon/reconnaissance-and-threat-intelligence-apis.md) (OSINT/enrichment API catalog) · [github-leaked-secrets](cards/recon/github-leaked-secrets.md) · [wide-source-code-search](cards/recon/wide-source-code-search.md) · [database-leaks](cards/recon/database-leaks.md) · [pentesting-methodology](cards/recon/pentesting-methodology.md) · [fuzzing](cards/recon/fuzzing.md) (binary/coverage fuzzing, *not* web content discovery).
- **Skills (auto-load globally):** `web2-recon` (pipeline + Swagger/OpenAPI discovery + stack→bug-class map) · `subdomain` (takeover validation) · `web-fuzzing` (ffuf flag/filter/forbidden-bypass references + wordlists) · `osint-methodology` / `offensive-osint` (probes, regexes, severity rubric) · `supply-chain-attack-recon` · `security-arsenal` (payloads for the classified candidate lists).
- **Spine hand-off:** classified output (hosts, URLs, params, tech) → [METHODOLOGY.md](METHODOLOGY.md) (what to review per surface) → [TRIGGERS.md](TRIGGERS.md) (fingerprint → card) → hypotheses → [VALIDATORS.md](VALIDATORS.md) (8-gate). Record coverage + clean negatives in [COVERAGE-MODEL.md](COVERAGE-MODEL.md).
- **Authenticated hand-off:** the live-host inventory (P4) and any login this pipeline discovers seed [AUTH-CRAWL.md](AUTH-CRAWL.md) — the authenticated surface-harvest that logs in per role and crawls the whole UI (routes · requests · bundles+lazy-chunks · source maps · GraphQL/OpenAPI/WS · files · client-state), non-destructively, then reconciles the inventory so nothing behind the login is silently missed. P1's TLD/ccTLD sweep feeds it only owned-and-in-scope apexes.
