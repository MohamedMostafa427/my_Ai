# RECON — Quick Reference (phase one-shots)

`methodology/RECON-QUICKREF.md` · **recon spine companion** · the §14 master chain of [RECON.md](RECON.md), split per phase (2026-12-08)

> One runnable block per phase — no flag glossaries. Full tool docs, every flag, per-phase Floor caveats, dork catalogs and dedup live in **[RECON.md](RECON.md)**. This is a **reference skeleton**: the operator fires each rung under scope, behind the proxy; every `-rl`/`-rate`/`-c` is a politeness cap, never a flood; keep `in_scope.txt`/`out_of_scope.txt` current and CDN-strip (P5) before any scan.

**Artifact flow:** seeds → P1 `asns/cidrs/roots` → P2 `subs_passive` → P3 `subs_all` → P4 `resolved`/`httpx.jsonl`/`unique-hosts` → P5 `open-ports` → P6 search/tech/shots → P7 `urls`/`js`/`{xss,ssrf,…}-candidates` → P8 `dirs`/`params` → P9 `secrets`/`nuclei`/monitor → [METHODOLOGY.md](METHODOLOGY.md) + [TRIGGERS.md](TRIGGERS.md).

```bash
T=target.com
```
---

## P1 · Organization, ASN / IP-space, certificate & WHOIS footprint
From seed domain(s) / org name, discover the full owned estate: legal org identity, ASNs, CIDR/IP ranges, apex/sibling domains, and certificate-transparency pivots.
```bash
# P1 estate → CIDRs (scope-clipped)
asnmap -d "$T" -silent | anew asns.txt; asnmap -d "$T" -silent | mapcidr -silent | mapcidr -mi in_scope.txt -fi out_of_scope.txt -silent | anew cidrs.txt
curl -s "https://crt.sh/?q=%25.$T&output=json" | jq -r '.[].name_value' | sed 's/^\*\.//' | anew roots.txt
# P1 TLD/ccTLD brand sweep → resolve → ownership-gate passively before scope (owned ≠ in-scope). B = BRAND label (T must be the apex brand.tld; for a sub.brand.tld host set B by hand, not ${T%%.*}).
B=${T%%.*}; curl -s https://data.iana.org/TLD/tlds-alpha-by-domain.txt | grep -v '^#' | tr 'A-Z' 'a-z' | sed "s/^/$B./" | dnsx -a -nc -silent -rl 150 | anew tld_live.txt
```

## P2 · Passive subdomain enumeration (OSINT sources)
Enumerate subdomains of the in-scope root(s) from passive OSINT sources at maximum breadth — certificate transparency, passive DNS, archive/URL corpora, code-search (GitHub/GitLab…
```bash
# P2 passive subs
subfinder -d "$T" -all -rl 50 -silent | anew subs_all.txt; assetfinder --subs-only "$T" | anew subs_all.txt
```

## P3 · Active subdomain discovery — zone transfer, permutation, brute force
Active discovery against in-scope zones only: (1) attempt DNS zone transfer (AXFR) against every authoritative NS (primary, secondaries, parent-zone delegation NS), (2) build a ve…
```bash
# P3 active: AXFR probe + permutation + rate-limited brute (resolver-facing)
for ns in $(dig +short NS "$T"); do dig +nocmd +onesoa AXFR "$T" @"$ns"; done | tee axfr.txt
dnsgen subs_all.txt | anew subs_all.txt
puredns bruteforce /opt/SecLists/Discovery/DNS/subdomains-top1million-110000.txt "$T" -r resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 -q | anew subs_all.txt
```

## P4 · DNS resolution, wildcard strip & live-host probing
Take the raw subdomain set from P1-P3, mass-resolve it against vetted public resolvers, strip wildcard-DNS noise so phantom hosts never reach the hunt, pull the full DNS record se…
```bash
# P4 resolve + wildcard-strip + live fingerprint + dedup
puredns resolve subs_all.txt -r resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 --wildcard-tests 30 --write resolved.txt -q
httpx -l resolved.txt -sc -title -cl -wc -lc -td -server -ip -cname -asn -cdn -favicon -jarm -hash sha256 -tls-grab -fr -ss -system-chrome -t 50 -rl 150 -j -o httpx.jsonl -srd responses/ -silent
jq -r 'select(.hash.body_sha256)|[.hash.body_sha256,.url]|@tsv' httpx.jsonl | sort | awk '!seen[$1]++' | cut -f2 > unique-hosts.txt
```

## P5 · Host / IP port, service & vuln-script scanning
Port + service + safe vuln-script scanning of resolved, NON-CDN IPs, with strict rate control.
```bash
# P5 ports on non-CDN origins only (CDN-strip FIRST)
dnsx -l resolved.txt -a -resp-only -silent | sort -u | cdncheck -fcdn cloudfront,fastly -fwaf cloudflare,incapsula,sucuri,akamai -silent > origins.txt
naabu -l origins.txt -top-ports 1000 -rate 800 -exclude-cdn -ef out_of_scope.txt -nmap-cli 'nmap -sV -sC --script "vuln and not (dos or intrusive)" --max-rate 400' -o open-ports.txt
```

## P6 · Internet-wide search engines, fingerprinting & visual triage
Pivot the known estate against internet-scan datasets, fingerprint tech, pivot on favicon hashes and TLS certificates, and screenshot+triage the whole live set.
```bash
# P6 search engines + screenshots (uncover = shodan+censys+fofa+quake at once)
uncover -q "ssl:\"$T\"" -e shodan,censys,fofa,quake -rl 10 -silent | anew uncover.txt
gowitness scan file -f unique-hosts.txt --threads 6 --write-db   # visual triage
```

## P7 · URL & JS harvesting, crawling & classification
Harvest the union of historical (archive) and live (crawled) URLs plus every JavaScript asset, extract endpoints/params/secrets from that JS, then dedupe and classify the whole UR…
```bash
# P7 URL + JS harvest + classify
gau --subs "$T" | anew urls.txt; echo "$T" | waybackurls | anew urls.txt
katana -list unique-hosts.txt -jc -kf all -d 3 -rl 100 -j -o katana.jsonl -silent; jq -r '.request.endpoint' katana.jsonl | anew urls.txt
for p in xss ssrf sqli idor redirect lfi rce; do cat urls.txt | gf "$p" | anew "cand-$p.txt"; done
```

## P8 · Content / directory / vhost discovery & parameter mining
Discover hidden directories, files, backups, vhosts, API routes, and hidden request parameters/headers on an in-scope host.
```bash
# P8 content + params (per host; operator-fired, rate-capped)
ffuf -u "https://HOST/FUZZ" -w /opt/SecLists/Discovery/Web-Content/raft-large-directories.txt -recursion -recursion-depth 2 -ac -t 20 -rate 40 -maxtime-job 1800 -of json -o ffuf.json
arjun -i unique-hosts.txt -m GET --rate-limit 100 -oJ arjun.json
```

## P9 · Secrets & leaks, templated scanning, OOB & continuous monitoring
Harvest verified secrets/leaks from harvested JS and org/dev repos, run templated vuln scanning with self-hosted OOB (OAST) interaction, enumerate public cloud buckets, and stand…
```bash
# P9 secrets + templates + buckets + OOB (self-hosted collaborator)
trufflehog filesystem responses/ --results=verified,unknown --json > secrets.json
nuclei -l unique-hosts.txt -etags dos,intrusive,fuzzing,bruteforce -rl 100 -iserver "$INTERACTSH" -stats -jsonl -o nuclei.jsonl
cloud_enum -k "$T" -k TargetOrg -t 5
# → hand urls/params/hosts/tech to METHODOLOGY.md + TRIGGERS.md for hypotheses + the 8-gate
```

---

Per-tool max usage (every flag + what it buys), per-phase Floor caveats, the `awk '!seen[$2,$3,$4,$5]++'` unique-host dedup, and the Google/GitHub/Shodan dork catalogs: **[RECON.md](RECON.md)**.

**Authenticated surface** — log in and crawl the whole UI per role (every route/request/bundle+chunk/schema/file/state, reconciled so nothing is missed), non-destructively: **[AUTH-CRAWL.md](AUTH-CRAWL.md)**.

