# 02 · Subdomains & DNS: enumeration, resolution, wildcard strip, takeover checks

Tags: **[passive]** = third-party sources or single recursive lookups. **[active]** = packets to target NS/hosts (AXFR, TLS, Host/Origin fuzz) or bulk brute/permutation resolution (volume lands on the target's authoritative NS).

## When to use
- After `01` yields `roots.txt`: run for every in-scope apex, every new apex, and on change-watch.
- Flow: passive union → AXFR → brute → permutation → resolve + wildcard strip → record intel → liveness → dedup → takeover sweep → classify (`anew` at each seam).

## 0 · Prereqs: resolvers, keys, wordlists [setup, no target traffic]
```bash
wget -qO resolvers.txt https://raw.githubusercontent.com/trickest/resolvers/main/resolvers.txt
printf '1.1.1.1\n8.8.8.8\n9.9.9.9\n8.26.56.26\n' > trusted.txt
dnsvalidator -tL https://public-dns.info/nameservers.txt -threads 20 -timeout 10 -r example.org -o resolvers.txt -v  # or -tL trickest-resolvers.txt
export W=/usr/share/seclists/Discovery/DNS  # or /opt/SecLists/Discovery/DNS; installs (pdtm -ia, SecLists clone): 09 §0
export PDCP_API_KEY=... GITHUB_TOKEN=... GITLAB_TOKEN=... SHODAN_API_KEY=...
```
- **Resolvers**: trickest (hourly-validated) bulk pool + 4–5-host `trusted.txt` re-validating every hit; **never a SecLists DNS wordlist as resolvers**. Stale/poisoned resolvers fake live hosts (#1 false positive): refresh per engagement. dnsvalidator: `-threads` ≤ 20 (more gets ISP-blocked), `-r` = non-geolocated baseline root, `-e/-eL` exclude.
- **subfinder keys**: `~/.config/subfinder/provider-config.yaml` (`-pc`; keys in `config.yaml`, the flag config, are ignored); YAML lists rotate keys; pairs: censys `id:secret`, intelx `host:key` (top sources: RECON.md P2 `subfinder`; `-ls` authoritative). `CHAOS_KEY`/`CHAOS_API_KEY` deprecated → `PDCP_API_KEY`.
- **Wordlists** (`$W`): `subdomains-top1million-{5000 (fast),20000,110000}.txt`; `fierce-hostlist.txt` (small; first for sub-zone/NS-direct brute, §3; verify path); `dns-Jhaddix.txt` (depth); assetnote `best-dns-wordlist.txt` (massive; wordlists.assetnote.io: top-1k…10M, per-vendor); jhaddix all.txt; commonspeak2; OneListForAll. **Custom per-target**: words from the site, careers page, JS bundles, job posts (`cat urls | tr "/" "\n" | sort -u`). **Tiers**: <10k (minutes, opportunistic) · 10k–100k (default) · 100k–1M (high-value) · >1M (week-long); tier up only if the small list pays off.

## 1 · Passive enumeration (union into `subs.txt`) [passive]
```bash
subfinder -d target.com -all -pc ~/.config/subfinder/provider-config.yaml -oJ -cs -o subfinder.jsonl -rl 50 -rls "shodan=1/s,securitytrails=1/s" -timeout 30 -max-time 20 -duc -v
jq -r .host subfinder.jsonl | anew -q subs.txt
amass enum -passive -d target.com -df roots.txt -config ~/.config/amass/config.yaml -dir ./amass-graph -o amass_passive.txt -oA amass_all -timeout 30 -v -nocolor
VT_API_KEY=... FB_APP_ID=... FB_APP_SECRET=... assetfinder --subs-only target.com | anew -q subs.txt
findomain -t target.com --external-subdomains -u findomain_subs.txt --source-budget 300 --archive-budget 30 --source-timeout 30 -q
chaos -d target.com -key "$PDCP_API_KEY" -json -o chaos.jsonl -v  # union form: chaos -d target.com -silent | anew -q subs.txt
github-subdomains -d target.com -t ~/.tokens -e -raw -o github_subs.txt
gitlab-subdomains -d target.com -t "$GITLAB_TOKEN" -e | anew -q gitlab_subs.txt
gau target.com --subs --providers wayback,commoncrawl,otx,urlscan --threads 10 --retries 3 --timeout 60 --json --o gau.json
theHarvester -d target.com -b crtsh,certspotter,dnsdumpster,hackertarget,otx,rapiddns,urlscan,virustotal,waybackarchive -f harvester
bbot -t target.com -p subdomain-enum -rf passive -ef active -o ./bbot -om txt,json,csv -y
cat amass_passive.txt findomain_subs.txt github_subs.txt gitlab_subs.txt | grep -iE '(^|\.)target\.com$' | anew -q subs.txt
```
- **subfinder** v2.14: `-cs` needs `-oJ` (key `host`). **`-recursive` narrows** to recursion-capable sources: not with `-all` (own pass for deep sub-zones). No `-rsr`/`-mr` (RECON lists them). `-rls` defaults already throttle shodan/securitytrails/github/virustotal; raise `-max-time` with `-all`. `-nW`/`-oI` (+`-rL`/`-t`) resolve via public resolvers (borderline-active): defer to §6.
- **amass v4**: `-include/-exclude` pick sources; v3 `amass db` is gone: read the graph with `oam_subs -d target.com -names -dir ./amass-graph` (oam-tools). **Never pipe through `-silent`** (kills output); union from `-o`.
- **findomain**: `-u` = one file (not with `-o`); `--external-subdomains` re-runs amass + subfinder; omit `-r/-i/--threads` (active).
- **chaos**: ≈ 60 req/min/IP; `-count 0` = not indexed, not "none". Raw API returns **labels**, not FQDNs (curl + jq: `08` §2, `09` §3).
- **github-subdomains**: highest-signal unique source (hardcoded internal/dev hosts); several classic no-scope PATs in `~/.tokens`, a rate-limited one is benched ~60 s. **gitlab-subdomains**: stdout only (no `-o`/`-raw`), `read_api` PAT.
- **gau** emits URLs: `gau target.com --subs --threads 10 | unfurl -u domains | grep -E '\.target\.com$' | anew -q subs.txt` (filters `--fc/--mt/--ft/--fp/--from/--to`; set `--config`).
- **theHarvester**: `-f NAME` → json/jsonl/xml, `-l 0` = no cap, keys `~/.theHarvester/api-keys.yaml`; source names drift (check `-h`); `-n/-r` are active. **bbot**: `subdomain-enum` runs active modules unless pinned with **both** `-rf passive -ef active` (sec-88/recon card's bare `-f subdomain-enum` runs them); verify on your build.
- **CT (no key):**
```bash
curl -s "https://crt.sh/?q=%25.target.com&output=json" | jq -r '.[].name_value' | sed 's/^\*\.//' | sort -u | anew -q subs.txt
curl -s "https://api.certspotter.com/v1/issuances?domain=target.com&include_subdomains=true&expand=dns_names" | jq -r '.[].dns_names[]' | sed 's/^\*\.//' | anew -q subs.txt
censys search "names: target.com" --index-type certificates --fields names | jq -r '.[].names[]' | sort -u  # prints a JSON array; legacy CLI drifts (03 §4)
```
- crt.sh 502s at peak: **don't retry-loop**; fall back Censys → certspotter → CertStream/calidog → subfinder → OTX → ThreatMiner → URLScan → Anubis/DNSDumpster (or psql, `08` §3); one-liners: recon-stack §27.0.1.
- Also: VirusTotal, SecurityTrails, PassiveTotal, BinaryEdge (defunct), Robtex, RapidDNS, Shodan `hostname:`, FOFA/ZoomEye (CN-strong), Netlas, Recon-ng, SpiderFoot, Bing `ip:<IP>` (co-hosted vhosts), CSP-header hosts in captures; long tail: external-recon card Tools; tracker IDs: `01` §7.
- **Search-engine sweep** [passive]: `site:*.example.com -site:www.example.com`, then add `-site:<host>` per host found until nothing new. Never `-site:example.com` (`site:` spans subdomains: empty result). Pace: `06` §6.
- Confidence (`01` §10): 1 source = TENTATIVE; ≥2 sources or resolves = FIRM; serves a banner/cert on a standard port = CONFIRMED.

## 2 · Zone transfer & DNS deep [active, target NS]
```bash
for ns in $(dig +short NS example.com); do echo "=== AXFR via $ns ==="; dig AXFR example.com @"$ns" +nocmd +noall +answer +onesoa +time=5 +tries=2 +stats; done | tee axfr-example.com.txt
dig NS example.com @$(dig +short NS com | head -1) +norecurse +noall +authority  # parent delegation is a referral: +short prints nothing
dig +nssearch example.com
dnsx -l roots.txt -axfr -resp -silent -rl 10  # sub-zones: -l zones.txt
awk '$4=="A"{print $5, $1}' axfr-example.com.txt | sort -uV  # [passive] zone by IP (plain sort: .200.14 < .200.2)
```
- Try **every** NS once, incl. the parent's delegation NS (stale/internal secondaries); dig AXFR always uses TCP. `+nssearch` = each authoritative NS's SOA (lagging secondary); `+stats` = transfer size (real XFR vs empty refusal). Expect REFUSED; AXFR is read-only but noisy and logged; an open one is itself reportable.
- AXFR is per zone: also try each discovered in-scope sub-zone (own `NS`/`SOA`, e.g. `internal.` `dev.`) once per its NS: `dig AXFR internal.example.com @<ns> +nocmd +onesoa`. Internal hosts often surface only there.
- **NS software** [active: one query each; target-operated in-scope NS only, never provider NS]: `dig CH TXT version.bind @<ns> +short`, `dig +nsid CH TXT id.server @<ns>` (= nmap `dns-nsid`, run by `-sC` on open 53; UDP `sudo nmap -sU -p53 -sV --script dns-nsid -Pn -n -oA nsid <ns-ip>`). Banner = lead (`unreached`).
- dnsrecon one-pass: `-t std,axfr,brt,srv,crt,zonewalk -D <wl> -n <resolvers> --lifetime 5 --tcp -f`; `brt` needs `-D`. **Without `-n` it queries the target's SOA NS directly.**

## 3 · Brute force [active]
```bash
puredns bruteforce $W/dns-Jhaddix.txt example.com -r resolvers.txt --resolvers-trusted trusted.txt -l 1500 --rate-limit-trusted 100 --wildcard-tests 30 --wildcard-batch 1000000 --write valid.txt --write-massdns massdns.txt --write-wildcards wildcards.txt --bin /usr/local/bin/massdns
puredns bruteforce $W/dns-Jhaddix.txt -d l2-roots.txt -r resolvers.txt --resolvers-trusted trusted.txt -l 1500 --write valid-l2.txt  # multi-level: *.dev.example.com
shuffledns -d example.com -w $W/dns-Jhaddix.txt -r resolvers.txt -tr trusted.txt -m /usr/local/bin/massdns -mode bruteforce -t 5000 -wt 250 -sw -retries 5 -o valid.txt -wo wildcards.txt -v
dnsx -d example.com -w $W/dns-Jhaddix.txt -r resolvers.txt -wd example.com -rl 150 -j -o dnsx-brute.jsonl
dnsrecon -d example.com -t brt -D $W/subdomains-top1million-110000.txt -n 1.1.1.1,8.8.8.8,9.9.9.9 --iw -f --threads 50 -j dr_brt.json
```
- **puredns is primary**: two-tier (bulk → trusted re-validation), wildcard-filtered; `-l` is a true QPS cap (0 = unlimited). `--wildcard-tests` default 3 (~30 on load-balanced zones); `--wildcard-batch` ≈ 1–2M names/GB RAM. No `--write-wildcard-answers` (raw answers → `--write-massdns`); never `--skip-wildcard(-filter)`. `-d <file>` re-brutes in-scope sub-zones. Use puredns **or** shuffledns.
- **shuffledns v2** needs `-mode` + `-d`; `-t` = massdns concurrency (default 10000), its only brake (no QPS flag). `-mcmd` passes raw massdns args, but massdns `-i` is the same-name retry interval (default 500 ms): RECON's `-mcmd "-i 10"` *adds* load. `-j` = ndjson, not a plain list.
- **massdns** (raw run: RECON P3): **no wildcard detection, no QPS limiter** (`-s` = concurrency only). **dnsx `-wd`**: JSON output only, other query flags ignored. **dnsrecon `--iw`** keeps brute-forcing through a wildcard: pair with `-f`. **gobuster dns**: cross-check only (coarse wildcard handling; command: Cut list).
- **Internal sub-zone** (from AXFR or its SOA) answers only at the target's own NS, so public-resolver brute misses it [active: in-scope, target-operated NS only, never provider NS]: `dnsrecon -d dev.example.com -t brt -D $W/fierce-hostlist.txt -n <ns-ip> --threads 5 -j dr_ns.json`, or puredns with `<ns-ip>` as both resolver files + `-l 20 --rate-limit-trusted 20` (verify flags). All volume hits one server: small list.
- **dnsenum** (HTB staple, off-pipeline): `--enum` = `--threads 5 -s 15 -w` = Google scraping (`06` §6: never) + whois class-C netranges; by default it also tries AXFR and reverse-sweeps each hit's /24 (unclipped). If used: `dnsenum --noreverse --dnsserver 1.1.1.1 --threads 5 -f <wl> -o dnsenum.xml example.com` (verify flags); no QPS cap: puredns stays primary.
- **High-yield prefix sweep** (catches the 20–40% CT misses: wildcard certs, HTTP-only, fresh hosts): `prefixes.txt` = the hit-rate-ordered list (+ serial dig loop) in probes-and-wordlists §16.24, plus web2-recon Operator Notes "Subdomain wordlist priorities". Hits → ASN lookup (owned vs hosted).
```bash
puredns resolve <(awk '{print $1".example.com"}' prefixes.txt) -r resolvers.txt --resolvers-trusted trusted.txt -l 1500 -q  # or assetnote-best-dns-wordlist.txt
```

## 4 · Permutation, second round [generation offline → resolve active]
Seed only with **resolved** names: `sort -u valid.txt passive-resolved.txt > known.txt`.
```bash
cat known.txt | dnsgen -f -l 6 - | anew gen.txt
gotator -sub known.txt -perm perms-words.txt -depth 2 -numbers 3 -mindup -adv -md -prefixes -t 200 -silent | anew gen.txt
alterx -list known.txt -enrich -es
alterx -list known.txt -enrich -limit 5000000 -silent | anew gen.txt  # -p/-pp patterns ({{word}}-{{year}}): RECON.md P3
puredns resolve gen.txt -r resolvers.txt --resolvers-trusted trusted.txt -l 1500 --rate-limit-trusted 100 --write newly-resolved.txt --write-wildcards wildcards-perm.txt -q
```
- dnsgen `-f` = fast (`-o/-v` only in the AlephNullSK fork). gotator: `-depth` ≤ 2, `-mindup` near-mandatory, `-fast` skips root-domain checks (mind scope). alterx: **`-es` first** (`-enrich` = 50–100×), `-ex` excludes; `-o` **or** a pipe to `anew`, never both into one file.
- Others: ripgen (faster dnsgen, use one; `-w` or no wordlist items: RECON.md P3 `ripgen`), altdns, goaltdns, dmut, regulator, subzuf (`echo www | subzuf target.com`). New names re-seed `known.txt`.

## 5 · VHost & CORS-origin discovery [active, target web server]
```bash
ffuf -w $W/subdomains-top1million-110000.txt:FUZZ -u https://TARGET_IP/ -H "Host: FUZZ.example.com" -ac -ach -mc all -fs 0 -ic -t 20 -rate 40 -p 0.1-0.3 -maxtime 1800 -o ffuf-vhost.json -of json -se -v
for ip in $(cat in-scope-ips.txt); do ffuf -w resolved.txt:FUZZ -u https://$ip/ -H "Host: FUZZ" -ac -rate 20 -maxtime 600 -o vhost-$ip.json -of json; done
ffuf -w $W/subdomains-top1million-20000.txt:FUZZ -u https://app.example.com/ -H "Origin: https://FUZZ.example.com" -mr "Access-Control-Allow-Origin" -ignore-body -t 20 -rate 40 -p 0.1 -ic -o ffuf-cors.json -of json
gobuster vhost -u https://example.com -w $W/subdomains-top1million-20000.txt --append-domain --exclude-length 0 --exclude-hostname-length -t 5 --delay 100ms -k --follow-redirect -o gobuster-vhost.txt -v
```
- Aim `-u` at the resolved IP, vary only Host (hosts with no public DNS); the loop maps known FQDNs across scope-clipped IPs. Calibration (`-ac` behind CDN/wildcard vhosts, `-fs` = default-vhost size, `-sf`), gobuster `--follow-redirect`: `03` §7.
- Re-seed the Host list: each hit is a new suffix (`-H 'Host: FUZZ.<hit>'`, same IP, fresh bogus-Host baseline, ≤5k list, same caps; nested `dev.<hit>` is often softer); names mined from code that don't resolve publicly (§1 github/gitlab-subdomains, forge READMEs, web-server/vhost configs, sample `server_name`s) join the per-IP list; a body unlike the default vhost = hidden vhost. Hits get robots.txt + crawl (`04` §2).
- CORS: baseline one random Origin; if ACAO returns for any Origin, the `-mr` oracle is dead. `-ignore-body` skips bodies (headers still match). Hits feed §8 chains. URL-`FUZZ` DNS+HTTP brute (slower): `05` §4.

## 6 · Resolve, wildcard strip & record intel [active: bulk resolution, TLS]
```bash
puredns resolve subs.txt --resolvers resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 --rate-limit-trusted 200 --wildcard-tests 30 --wildcard-batch 1000000 --threads 100 --write resolved.txt --write-massdns massdns.txt --write-wildcards wildcard-roots.txt -q
dnsx -l subs.txt -wd example.com -rl 150 -j -o dnsx-wd.jsonl && jq -r .host dnsx-wd.jsonl | anew resolved.txt  # no massdns
dnsx -l resolved.txt -r resolvers.txt -recon -e axfr -resp -asn -cdn -rcode noerror,nxdomain,servfail,refused -retry 3 -timeout 5s -t 150 -rl 1000 -j -o dnsx.jsonl -stats -silent
cat ips.txt | hakip2host -t 5 | sed -E 's/^\[[^]]*\] [^ ]+ //; s/^\*\.//' | grep -iE '(^|\.)target\.com$' | sort -u | tee ip2host.txt | puredns resolve --resolvers resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 -q | anew resolved.txt
cero -d -p 443,4443,8443,10443 -c 50 -t 5 < resolved.txt | grep -iE '(^|\.)target\.com$' | anew -q cero_subs.txt
```
- **Wildcard gate** [passive] before §3/§4, per zone and sub-zone: `for i in 1 2 3; do dig +short "$(openssl rand -hex 6).example.com"; done`. Any answer = wildcard: log IP/CNAME in `wildcard-roots.txt` (catch-all infra → change-watch), resolve only via puredns/shuffledns/`dnsx -wd`; provider CNAME → §8.
- dnsx 1.2.3: `-recon` (= `-all`) includes **AXFR**: keep `-e axfr` (AXFR stays the §2 rung); don't add `-a` etc. No `-auto-wildcard` on this build (RECON P4's is stale): use puredns or `-wd`. `-timeout` is a duration. **Never `-stream`** (no wildcard filter). `-rcode` nxdomain/servfail/refused = dangling/lame leads. AAAA comes with `-recon`. Route CNAME → §8, NS → Sitting Ducks, MX/TXT → tenancy (`01` §1).
- hakip2host (on `03` §0's scope-clipped `ips.txt`; PTR + TLS SAN/CN, `-t` concurrency, chunk: `03` §1) and cero (live TLS SANs; `-c` concurrency; **resolved in-scope hosts only**) emit out-of-scope names: suffix-match in-scope roots, resolve, then join.

## 7 · Liveness hand-off & unique-host triage [active]
Probe + fingerprint `resolved.txt` per `03` §1 (gate, JSON pass, hash dedup → `unique-hosts.txt`). Quick column pass + field-tuple dedup (RECON §10):
```bash
httpx -l resolved.txt -sc -title -cl -wc -td -nc -rl 150 -H 'User-Agent: bugbounty-<handle>' -silent | tee httpx.txt
awk -F'[' '!seen[$2,$3,$4,$5]++' httpx.txt
```
- Field tuple (status, title, length, words) = fast first cut (1-byte jitter defeats it; keep `-nc`: ANSI codes contain `[`); precise hash/JARM/favicon clusters, `httpx -fd`: `03` §1; `anew`: `08` §1. Hunt representatives, not clones.

## 8 · Dangling DNS & subdomain-takeover checks
**Detect** on the **full** list, not just `resolved.txt` (a dangling CNAME ends NXDOMAIN/SERVFAIL; resolve steps drop it) [active: bulk lookups via recursive resolvers; dnsx `-rl`, the dig loop is sequential]:
```bash
dnsx -l subs.txt -cname -resp -silent -rl 150 | grep -iE 'github.io|gitlab.io|heroku|amazonaws|cloudfront|azure|cloudapp|trafficmanager|netlify|vercel-dns|fastly|zendesk|myshopify' | tee cname-hits.txt | awk '{print $1}' | sort -u > cname-hosts.txt  # extend from the list below
while read s; do c=$(dig +short CNAME "$s" | head -1); [ -n "$c" ] && [ -z "$(dig +short A "$c")" ] && echo "[POTENTIAL] $s -> $c (NXDOMAIN)"; done < subs.txt
```
**Fingerprint** candidates only [active: ~one GET per host, capped]:
```bash
nuclei -l cname-hosts.txt -t ~/nuclei-templates/http/takeovers/ $EX -H 'User-Agent: bugbounty-<handle>' -rl 50 -c 25 -j -o nuclei-takeover.jsonl -duc  # $EX: 06 §8
subzy run --targets cname-hosts.txt --concurrency 5 --timeout 10 --hide_fails --vuln --output subzy.json
subjack -w cname-hosts.txt -t 10 -timeout 30 -ssl -c fingerprints.json -v  # threads only, no QPS flag
curl -sk -m 10 "https://$sub" | grep -iE "there isn't a github pages|no such bucket|no such app|this uservoice|fastly error: unknown domain|do you want to register|sorry, this shop|project not found|404 not found|unclaimed"  # repeat over http://
aws s3api head-bucket --bucket "$bucket" 2>&1 | grep -iE 'NoSuchBucket|403|404'  # [passive: AWS API] 404 = name free, 403 = owned
```
- Tools: can-i-take-over-xyz (fresh fingerprint DB), subzy, subjack, dnsReaper, nuclei `-tags takeover` (more: takeover card Tools). Historical CNAMEs: SecurityTrails, PassiveTotal, DNSDB, VT, Censys, Shodan, Chaos.
- **Fingerprints** (CNAME → claimable body): GitHub Pages `github.io` "There isn't a GitHub Pages site here." · GitLab Pages `gitlab.io` "project not found" (also open the gitlab.io URL) · Heroku `herokuapp.com`/herokudns "No such app" · S3 `s3*.amazonaws.com` "NoSuchBucket" / "The specified bucket does not exist" · CloudFront "The request could not be satisfied" + `X-Cache: Error from cloudfront` · Azure `azurewebsites/cloudapp/trafficmanager/blob.core.windows.net` "404 Web Site not found" or per-product 404s · Fastly "Fastly error: unknown domain" · Vercel `cname.vercel-dns.com` `DEPLOYMENT_NOT_FOUND` · Netlify 404 · Shopify `shops.myshopify.com` "Sorry, this shop is currently unavailable." / "It looks like you may have typed…" · Zendesk "Help Center Closed" / "help center no longer exists" · UserVoice "This UserVoice subdomain is available" · WordPress "Do you want to register *.wordpress.com" · also Atlassian, GCP App Engine/Storage; long tail (Squarespace, Tumblr, Pantheon, Surge, Bitbucket, Tilda, Webflow, Ngrok, Cargo, status/help-desk SaaS…): probes-and-wordlists §16.12. Headers: `X-Served-By: cache-*` (Fastly), `X-GitHub-Request-Id`, `Server: Netlify`, a provider wildcard cert.
- **False positives**: "Page not found · GitHub Pages" (404) = repo **exists**; CloudFront "Error - 404" + `Server: CloudFront` = distribution exists. Scanners match loosely: confirm the **exact body string** over HTTP and HTTPS (errors differ). A fingerprint or error page alone is `unreached`, never confirmed. A random `poc-<rand>` label resolving via the same CNAME = wildcard (amplifier), not an explicit record. Provider domain verification (e.g. GitLab Pages TXT) = `blocked-by-control`, not a negative.
- **NS / Sitting Ducks** (lame delegation) [active: single queries to parent + delegated NS]: take the delegation from the parent (a recursive NS query returns cached/child-side data), then ask each delegated NS for an authoritative SOA; REFUSED, SERVFAIL, timeout or non-aa = lead.
```bash
zone=sub.example.com; pns=$(dig +short NS "${zone#*.}" | head -1)
dig @"${pns%.}" "$zone" NS +norecurse +noall +answer +authority
for ns in $(dig @"${pns%.}" "$zone" NS +norecurse +noall +answer +authority | awk '$4=="NS"{print $5}'); do dig @"${ns%.}" "$zone" SOA +norecurse +noall +comments +answer +authority; done
```
- Also check: dangling MX; DKIM selectors (`selector1._domainkey`) and SPF `include:` hosts; expired registrable domains still referenced in app URLs/redirects; wildcard `*.target.com` CNAMEd to a claimable provider; ALIAS/ANAME, unallocated or reassigned cloud IPs in A/AAAA; acquired brands' leftover DNS; abandoned launch hosts (`new. preview. beta. course.`).
- **Claiming is an operator decision.** Prove claimability from public signals (CNAME, NXDOMAIN target, body string, namespace free); save a pre-claim baseline (dig + body + cert). Any claim (bucket/app/repo/zone/TXT) needs **explicit program permission**; then one unique marker only (`/takeover-poc-<rand>.txt`, handle + timestamp), one random TXT for an NS claim, one `poc-<rand>` label for a wildcard. No phishing content; never touch prod A/MX. Screenshot at once (short windows); report before releasing. GitHub Pages/Netlify auto-issue TLS on claim; else show HTTP and say so.
- **Impact needs a chain** (standalone ≈ Low–Medium/Info): host in the **OAuth `redirect_uri`** allowlist → ATO · **parent-domain cookies** (`Domain=target.com`, leading dot optional per RFC 6265; HttpOnly/Secure don't stop the attach) → theft/fixation · in **CSP `script-src`** → main-app XSS · **CORS** regex with credentials → API read · **DKIM/SPF/MX** → mail spoof/intercept · same-site → SameSite-bypassing CSRF · postMessage `targetOrigin`. Source priors: OAuth/CSP/NS-zone → Critical, cookie/CORS/mail → High; the validator sets severity (`SEVERITY-RUBRIC.md`). File above Low only with a chain demonstrated on controlled accounts.
```bash
curl -Isk -m 10 https://target.com | grep -iE '^set-cookie:.*domain=\.?target\.com'  # [active] one GET
```

## 9 · Subdomain type → hunt strategy [offline classification]
| Type / prefix | Hunt |
|---|---|
| `auth login sso idp iam accounts oauth adfs id` | OIDC/SAML metadata, `redirect_uri` open redirect, OAuth misconfig |
| `api api-v2 services gateway graph` | kiterunner/spec discovery, older unprotected versions, BOLA |
| `admin internal intranet console manage dashboard` | default-cred exposure (note it, never log in), IP-trust headers (`X-Forwarded-For: 127.0.0.1`), function-level authz |
| `dev staging stg test qa uat sandbox preprod preview beta` | debug endpoints, disabled auth, verbose errors, prod data, often off-CDN |
| `upload cdn static assets media files` | CORS, path traversal, stored XSS, takeover-prone CNAMEs |
| `partner vendor customer portal employee eapps app my account` | weaker auth for "trusted" externals, public intranet apps |
| `vpn sslvpn gp citrix fortinet anyconnect` | vendor-appliance fingerprint (separate scope check) |
| `mail ftp cpanel webmail direct origin noproxy` | origin-IP discovery behind a CDN (non-CDN IP; `03` §6 purpose limit) |
| `jenkins gitlab jira confluence grafana kibana sonar nexus` | exposed tooling, anonymous access |
| CNAME/host `*.lambda-url.<r>.on.aws` `*.execute-api.<r>.amazonaws.com` `*.run.app` `*.azurewebsites.net` `*.vercel.app` `*.workers.dev`… (all: probes-and-wordlists §16.17) | serverless/PaaS: anonymous-vs-IAM invocation; `/api/*` = functions; dangling → §8 |
| `www blog news careers support` | lowest priority |

Order when the budget is short: API > admin > dev > auth > prod-app > marketing. Corporate-ASN IPs before cloud before CDN. Rank multi-origin targets with COVERAGE-MODEL §4.
[passive] Non-prod names (`dev.` `test.` `staging.` `uat.`) rank high yet are the commonest explicit exclusions: check each against `out_of_scope.txt` (`01` §0) first.

## 10 · Change-watch [passive]
- Re-run the §1 union on cron through `anew` (only new names print); new hosts re-rank up (COVERAGE-MODEL §6); alerts decide what to stage, never auto-fire. `comm -23` diff, `findomain -m`, sublert, CertStream, recipes: `08` §2–§3.

## Decision gates & pitfalls
- **Resolve + strip wildcards before probing**: never pipe raw enum output into httpx/httprobe (random labels → phantom live hosts); puredns/shuffledns first.
- A successful AXFR ends enumeration for that zone (harvest it, skip brute).
- Grep every source to the in-scope root (gau, theHarvester, archives, SAN, PTR and CNAME targets mix in third-party hosts). **Scope is law: no harvested name widens it.**
- CT names are historical. Provider CNAME targets are third-party infra: probe the *subdomain*, never the provider's other customers.
- Concurrency ≠ QPS: `massdns -s`, `shuffledns -t`, `dnsrecon --threads`, `cero -c`, `httprobe -c`, `hakip2host -t` are concurrency. Real brakes: `puredns -l`, `dnsx -rl`, `ffuf -rate`, `nuclei -rl`, `httpx -rl`, `gobuster --delay` (per thread).
- Flag drift (bbot, gobuster `-do`, ripgen, theHarvester, amass v4/v5, subfinder, dnsx): check `-h`.

## Floor & rate caps
- The operator launches every active rung (§2–§8 HTTP/AXFR/brute), bounded, **in scope only**. Output = **leads, never findings**. Saturate the surface, never the server.
- `execution/profiles/live.json` caps (`max_rps_global`, `max_global_concurrency`, `manual_low_volume`) and any program ban on brute force/automation **override** every default here; under such a ban §3–§5 bulk runs are not fired.
- Caps: `dnsx -rl 150` (default `-1` = off; 1000 only for the §6 `-recon` pass on a vetted pool) · puredns `-l 1500`, trusted 100–200 (lower on shared links; bulk pass never at one resolver) · shuffledns/massdns modest `-t`/`-s`, batched · ffuf `-t 20 -rate 40` · gobuster vhost `-t 5 --delay 100ms`, dns `-t 10 --delay 20ms` · httpx `-rl 150` · nuclei `-rl 50 -c 25 $EX` (`06` §8) · subzy `--concurrency 5` · cero `-c 50` · dnsrecon `--threads 50` (no QPS flag) · NS-direct brute (§3): `-l 20`/trusted 20, dnsrecon `--threads 5` · hakip2host `-t 5` · subfinder `-rl 50` · gau `--threads 10`.
- **`alterx -ai` (and `-aip/-aim/-aiu/-aiw`) is prohibited**: it sends target subdomains to a third-party LLM; use `-enrich` + local lists. Hosted APIs (Chaos, crt.sh, Censys, VT, GitHub) get only the bare indicator: no client context, keys or PII in queries or User-Agents.
- Permutation explosion (gotator depth > 2, `-numbers` > 3, `-enrich`) can DoS resolvers: estimate, cap (`-limit`, `-mindup`, `dnsgen -f`), resolve in rate-limited batches.
- Takeover: no claim, zone creation or TXT proof without explicit permission (can disrupt production DNS; marker rules §8); email-sending mail-chain proofs need operator authorization. Third-party PII: one redacted record, then stop.
- Tokens (`~/.tokens`, provider keys) are yours: never commit or echo them. Found secrets are reported, never used.
- Capture: raw CLI output (`-o/-j/-oA/--write-massdns`) in the pass folder; log AXFR/dig/TLS output by hand (no HTTP capture).

## Outputs to persist
`recon/<pass>-<date>/`: every `-o`/`-j`/`--write*`/`tee`/`anew` target above (raw `subs/<source>.*`, `axfr-<apex>.txt`, dated resolver lists, `gen.txt` or its size if huge), plus `takeover-candidates.tsv` (sub, CNAME, provider, body string, claimable?, chain), `ns-delegation.txt`, `subdomain-classes.tsv`, `MANIFEST.md` (sources, caps, per-stage counts, clean negatives).

## Sources
- `~/bb-system/methodology/RECON.md`: §1 Floor, §2 prereqs, P1–P4 (P4 DNS/wildcard), §10 dedup, §13 wordlists & resolvers
- `~/.claude/skills/subdomain/SKILL.md`; `~/bb-system/methodology/cards/vuln/domain-subdomain-takeover.md` (Sitting Ducks, validator, Tools)
- `~/.claude/skills/web2-recon/SKILL.md` (pipeline, monitoring, toolchain fallback, Operator Notes)
- `~/.claude/skills/offensive-osint/references/`: `recon-stack.md` §27–§27.1, §28.5; `probes-and-wordlists.md` §16.7, §16.12, §16.17, §16.24
- `~/.claude/skills/osint-methodology/SKILL.md` §2.1, §8.5, §27
- `~/bb-system/methodology/cards/recon/external-recon-methodology.md` (step 5, Tools; 3bdo-fathi additions: osint-techniques-chapter-3, building-recon-dns-enumeration-framework); `~/.claude/skills/bb-local-toolkit/SKILL.md` (Phase 1, FFUF, Subdomain Type → Hunt Strategy, Subdomain Takeover); `~/.claude/skills/sec-88/references/web-recon-auth.md` (Subdomain Enumeration, Big-Scope Orgs)
- `~/bb-system/skills/bb-hunt-methodology/references/`: `01-bug-bounty-bootcamp.md` Parts 1, 5; `03-htb-web.md` Part 3; `04-htb-services-apps-footprinting.md` Parts 4, 10, 25, Completeness-pass (Part 11); raw `~/bb-system/knowledge/3bdo-fathi/` (bootcamp 1; htb-academy 3, 4, 10, 11)
- Cross-refs: `~/bb-system/methodology/`: `COVERAGE-MODEL.md` §4–§6, `AUTH-CRAWL.md` §A9, `SEVERITY-RUBRIC.md`
- Flags verified via local `-h`: subfinder 2.14.0, dnsx 1.2.3, httpx 1.12.0, nuclei, ffuf, gau, anew, hakip2host, subzy, dig 9.18 (`CH`, `+nsid`), nmap 7.94 `dns-nsid.nse`, `openssl rand`; dig/host/nslookup man.

## Cut for size — see source
- Full httpx flag set, JSON keys, evidence mode, `-path` spec pass: RECON.md P4 `httpx` (→ `03` §1).
- Raw massdns brute (`sed` + `massdns -o Snm|J -s --processes --socket-count`, output letters), shuffledns `-mode resolve` (§4 twin), gobuster dns command + v3.7 flags, full theHarvester `-b` list: RECON.md P3 `massdns`/`shuffledns`/`gobuster`, P2 `theHarvester`.
- Flag glossaries (subfinder `-m/-f/-es/-proxy/-ei/-stats`, findomain `--import-subdomains/--exclude-sources`/findomain.toml, massdns `--retry/--root`, shuffledns `-ri`/`-mode filter`, dnsx `-or/-rtf/-trace`, dnsvalidator `-t/-q/--silent`, cdncheck filters, dnsrecon types (P1/P3 disagree) + `-z/-k/-s` + install), full subfinder key list: RECON.md P1–P4.
- Keyless CT/pDNS one-liners (calidog, OTX, ThreatMiner, URLScan, Anubis/DNSDumpster), PowerShell crt.sh/prefix wrappers: recon-stack §27.0.1, probes-and-wordlists §16.24; RapidDNS/crt.sh-HTML greps: external-recon card Payloads.
- dig/curl fallback loops (dnsx/httpx SIGSEGV) → `03` §1; cron → `08`; web2-recon "Toolchain fallback". AAAA loop, reverse-DNS sweeps (`dig -x`, `prips | zdns PTR`): recon-stack §28.5 (→ `01` §5). AXFR alternates: `host -t axfr -l`, `nslookup -type=AXFR` (RECON.md P1 `host`/`nslookup`), `dnsrecon -a` (P3 `dnsrecon`), hackertarget tool (sec-88 "Fingerprinting Checklist").
- Takeover case studies, chain walkthroughs, root causes, remediation order (create DNS last, remove first): subdomain SKILL "Disclosed Report Citations", "Chains & Compositions", "Common Root Causes"; takeover card Test Plan/Validator/Dedup/Notes.
- Origin discovery behind CDN: `03` §6; osint-methodology §27, probes-and-wordlists §16.15, sec-88 "WAF Bypass / Origin-IP Discovery". Bucket permutations: probes-and-wordlists §16.8, osint-methodology §15.
