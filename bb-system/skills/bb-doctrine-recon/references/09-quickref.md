# 09 · Recon command quick-reference

## When to use
- P1→P9 command sheet: pick a rung, fit it to scope; the operator fires it. Detail: P1 `01`, P2–P3 `02`, P4–P6 `03`, P7 `04`, P8 `05`, P9 `06`, auth-crawl `07`, change-watch `08`. Never paste the master chain as one blind command.

Tags: `[passive]` = third-party indexes, resolvers, local files · `[active]` = touches target hosts, NS or ports · `[active vs provider]` = probes a cloud provider for target-named resources. `TARGET`/`HOST` = in-scope host typed by hand; `target.com`, `example.com`, `203.0.113.0/24`, `AS64496` = examples.

## 0 · Setup [no target traffic]
```bash
go install github.com/projectdiscovery/pdtm/cmd/pdtm@latest && pdtm -ia   # subfinder dnsx httpx naabu katana nuclei tlsx asnmap mapcidr cdncheck uncover notify interactsh-client…
for t in anew httprobe waybackurls unfurl qsreplace gf assetfinder; do go install github.com/tomnomnom/$t@latest; done
go install github.com/hakluke/hakrawler@latest; go install github.com/hakluke/hakip2host@latest   # one module per go install
go install github.com/lc/gau/v2/cmd/gau@latest; go install github.com/d3mondev/puredns/v2@latest   # puredns needs massdns
go install github.com/trufflesecurity/trufflehog/v3@latest
for p in dnsgen arjun dirsearch cloud-enum; do pipx install $p; done; cargo install x8
sudo apt install wfuzz   # or pipx install wfuzz (verify: old builds break on new Python → latest release); docker run -v $(pwd)/wordlist:/wordlist/ -it ghcr.io/xmendez/wfuzz wfuzz
git clone https://github.com/m4ll0k/SecretFinder ~/tools/SecretFinder && pip install -r ~/tools/SecretFinder/requirements.txt   # venv
mkdir -p ~/.config/subfinder   # provider-config.yaml: virustotal/securitytrails/censys/shodan/github/chaos…
export PDCP_API_KEY=... SHODAN_API_KEY=... GITHUB_TOKEN=...   # chaos (fallback CHAOS_KEY) + asnmap read PDCP_API_KEY
nuclei -ut   # weekly, then redo tok_verify below
which -a httpx subfinder dnsx nuclei katana waybackurls gau dalfox ffuf anew gf interactsh-client   # Python httpx can shadow PD's: use ~/go/bin/httpx
wget -qO resolvers.txt https://raw.githubusercontent.com/trickest/resolvers/main/resolvers.txt   # refresh per big run; never a SecLists DNS list
printf '1.1.1.1\n8.8.8.8\n9.9.9.9\n8.26.56.26\n' > trusted.txt
git clone --depth 1 https://github.com/danielmiessler/SecLists /opt/SecLists   # + assetnote: https://wordlists.assetnote.io
# per pass
T=target.com; B=${T%%.*}; TARGET_RE=${T//./[.]}; SL=/opt/SecLists; W=$SL/Discovery/DNS; WC=$SL/Discovery/Web-Content; ID='bugbounty-<handle>'; UA="User-Agent: $ID"
inscope(){ grep -iE "^https?://([a-z0-9-]+[.])*${TARGET_RE}(:[0-9]+)?(/|\$)"; }   # wildcard scope; listed hosts → allowlist grep
touch in_scope_cidrs.txt out_of_scope_cidrs.txt   # IP/CIDR only (a hostname aborts mapcidr); hosts/wildcards → in_scope.txt
grep -rlE '^flow:|@Host:|^\s+- "https?://[^{]' ~/nuclei-templates/http/exposures/tokens > tok_verify.txt   # templates that send a found key to its provider
EX='-etags dos,intrusive,fuzz,fuzzing,bruteforce,default-login,creds-stuffing -et tok_verify.txt'   # EVERY nuclei run (06 §8)
OOB="-iserver https://oob.YOURVPS.tld -itoken $ISH_TOKEN"   # own interactsh, else -ni; double quotes ('$X' sends the literal)
```
- **Wordlists:** DNS `$W/subdomains-top1million-{20000,110000}.txt`, `dns-Jhaddix.txt`, assetnote `best-dns-wordlist.txt` (also vhosts) · content assetnote `httparchive_directories_1m`, `$WC/{raft-{large,medium}-directories,directory-list-2.3-medium,common}.txt`, backups `raft-large-files.txt` + `-e .bak,.old,.zip,.tar.gz,.sql,.config,.swp,.json` · API/params `swagger-paths.txt` (web2-recon), `$WC/swagger.txt`, `$WC/api/api-endpoints.txt`, assetnote `data/automated/` + `parameters_top_1m`, kiterunner `routes-large.kite`/`apiroutes-*`, `burp-parameter-names.txt`, arjun `db/{small,medium,large}.txt`.
- Size lists to the target (tiers, DoS risk: `05` §2). Keys identify you: never echo them in lookups.

## 1 · Master chain (P1→P9, operator fires each rung)
```bash
# [passive] P1 estate → ASNs + clipped owned IPs (-fi, then -mi: two calls, 01 §4)
asnmap -d "$T" -j -silent > asn.json; jq -r .as_number asn.json | sort -u | anew asns.txt
test -s in_scope_cidrs.txt && jq -r '.as_range[]' asn.json | mapcidr -fi out_of_scope_cidrs.txt -silent | mapcidr -mi in_scope_cidrs.txt -silent | anew owned_ips.txt
curl -s "https://crt.sh/?q=%25.$T&output=json" | jq -r '.[].name_value' | sed 's/^\*\.//' | sort -u | anew subs_all.txt
# [passive] P2 passive subs
subfinder -d "$T" -all -rl 50 -silent | anew subs_all.txt; assetfinder --subs-only "$T" | anew subs_all.txt
# [active] P3 AXFR (one try per NS) + rate-limited brute (resolvers)
for ns in $(dig +short NS "$T"); do dig +nocmd +onesoa AXFR "$T" @"$ns"; done | tee axfr.txt
puredns bruteforce $W/subdomains-top1million-110000.txt "$T" -r resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 -q | anew subs_all.txt
# [active] P4 resolve + wildcard-strip → permute RESOLVED names → live fingerprint → dedup
puredns resolve subs_all.txt -r resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 --wildcard-tests 30 --write resolved.txt -q
dnsgen -f resolved.txt | anew -q gen.txt; puredns resolve gen.txt -r resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 -q | anew resolved.txt
httpx -l resolved.txt -sc -title -cl -wc -lc -td -server -ip -cname -asn -cdn -favicon -jarm -hash sha256 -tls-grab -fhr -deny out_of_scope_cidrs.txt -H "$UA" -t 50 -rl 150 -j -o httpx.jsonl -srd responses/ -silent
jq -r 'select(.url)|.url' httpx.jsonl | sort -u > live-hosts.txt
jq -r 'select(.hash.body_sha256)|[.hash.body_sha256,.url]|@tsv' httpx.jsonl | sort | awk '!seen[$1]++' | cut -f2 > unique-hosts.txt
# [active] P5 ports on clipped, CDN-stripped IPs only
dnsx -l resolved.txt -a -resp-only -rl 150 -silent | sort -u | mapcidr -fi out_of_scope_cidrs.txt -silent | cdncheck -e -silent > clean-ips.txt   # -e = non-CDN/WAF/cloud IPs (03 §0)
naabu -l clean-ips.txt -top-ports 1000 -rate 1000 -c 50 -exclude-cdn -ef out_of_scope_cidrs.txt -nmap-cli 'nmap -sV -sC --script "vuln and not (dos or intrusive or exploit)" --max-rate 400' -o open-ports.txt
# [passive] P6 scan datasets (uncover = shodan+censys+fofa+quake; hits = leads) · [active] screenshots
uncover -q "ssl:\"$T\"" -e shodan,censys,fofa,quake -rl 10 -silent | anew uncover.txt
gowitness scan file -f unique-hosts.txt --threads 6 --write-db   # visual triage
# P7 [passive] archives · [active] crawl · [passive] classify
gau --subs "$T" | anew urls.txt; echo "$T" | waybackurls | anew urls.txt
katana -list unique-hosts.txt -jc -kf all -d 3 -rl 100 -rd 1 -j -o katana.jsonl -silent; jq -r '.request.endpoint // empty' katana.jsonl | anew urls.txt
for p in xss ssrf sqli idor redirect lfi rce; do inscope < urls.txt | gf "$p" | anew -q "gf_$p.txt"; done
# [active] P8 content + params (per host; ceiling caps)
ffuf -u "https://HOST/FUZZ" -w $WC/raft-large-directories.txt -recursion -recursion-depth 2 -ac -t 20 -rate 40 -maxtime-job 1800 -of json -o ffuf.json
arjun -i unique-hosts.txt -m GET --rate-limit 40 --stable -oJ arjun.json
# P9 [passive] local secrets, verification OFF · [active] templates · [active vs provider] buckets
trufflehog filesystem responses/ --no-verification --json > secrets.json
nuclei -l unique-hosts.txt $EX -H "$UA" -rl 100 $OOB -stats -jsonl -o nuclei.jsonl
cloud_enum -k "$B" -k targetorg -t 5 -l cloud_enum-out.txt
# → raw observables to METHODOLOGY + TRIGGERS + arsenal, then the 8-gate
```

## 2 · P1 · Org / ASN / certs / WHOIS
```bash
# [passive: resolver traffic, capped] TLD/ccTLD brand sweep (B = brand label; set by hand for sub.brand.tld) → ownership gate (01 §8)
curl -s https://data.iana.org/TLD/tlds-alpha-by-domain.txt | grep -v '^#' | tr 'A-Z' 'a-z' | sed "s/^/$B./" | dnsx -a -nc -silent -rl 150 | anew tld_live.txt
# [passive] org / ASN / CIDR (org match over-claims: confirm each ASN, 01 §3)
amass intel -org 'Example Corporation' -o intel_org.txt   # v4-only subcommand
whois -h whois.radb.net -- '-i origin AS64496' | grep -Eo 'route6?:[[:space:]]*[0-9a-f:.]+/[0-9]+' | awk '{print $2}' | sort -u
for H in $(cat HOSTS.txt); do dig +short a "$H" | grep -E '^[0-9.]+$' | while read ip; do whois "$ip" | grep -E 'CIDR|Organization'; sleep 1; done; done | sort -u   # resolver + registry
# [active] PTR sweep of clipped owned IPs (hits the netblock's reverse NS)
dnsx -l owned_ips.txt -ptr -resp-only -asn -silent -rl 150 | anew ptr_hosts.txt
```

## 3 · P2 · Passive subdomains
```bash
# [passive] union → subs.txt, then clip (every source leaks out-of-scope names)
chaos -d "$T" -key "$PDCP_API_KEY" -silent | anew -q subs.txt   # ~60 req/min/IP; -count 0: 02 §1
curl -s "https://dns.projectdiscovery.io/dns/$T/subdomains" -H "Authorization: $PDCP_API_KEY" | jq -r '.domain as $d | .subdomains[] | .+"."+$d' | anew -q subs.txt   # {domain,subdomains[labels],count}: '.[]' = junk
amass enum -passive -d "$T" -config ~/.config/amass/config.yaml -o amass_passive.txt 2>/dev/null; anew -q subs.txt < amass_passive.txt
findomain -t "$T" --external-subdomains -q | anew -q subs.txt   # no -r/-i/--threads (active)
github-subdomains -d "$T" -t ~/.tokens -raw | anew -q subs.txt
curl -s "https://api.certspotter.com/v1/issuances?domain=$T&include_subdomains=true&expand=dns_names" | jq -r '.[].dns_names[]' | sed 's/^\*\.//' | anew -q subs.txt   # keyless CT
bbot -t "$T" -p subdomain-enum -rf passive -ef active -o ./bbot -om txt,json,csv -y   # bare -f subdomain-enum runs active modules; verify -p/-rf
grep -iE "(^|\.)${TARGET_RE}\$" subs.txt | anew -q subs_inscope.txt
```

## 4 · P3 · Active subdomains
```bash
# [setup: resolvers only] vetted resolvers
dnsvalidator -tL https://public-dns.info/nameservers.txt -threads 20 -timeout 10 -r example.org -o resolvers.txt
# [passive] permute RESOLVED names (generation only; read the -es count first; never alterx -ai: names go to an LLM)
alterx -list known.txt -enrich -es
alterx -list known.txt -enrich -limit 5000000 -silent | anew -q gen.txt
gotator -sub known.txt -perm perms-words.txt -depth 2 -mindup -adv -md -t 200 -silent | anew -q gen.txt
# [active: resolvers] wildcard-filtered resolve (-l = true QPS cap)
puredns resolve gen.txt -r resolvers.txt --resolvers-trusted trusted.txt -l 1500 --rate-limit-trusted 100 --write newly-resolved.txt -q
# [active] TLS SAN/CN scrape (resolved in-scope hosts only) · vhost brute per clipped IP
cero -d -p 443,4443,8443,10443 -c 50 -t 5 < resolved.txt | grep -iE "(^|\.)${TARGET_RE}\$" | anew -q cero_subs.txt
for ip in $(cat clean-ips.txt); do ffuf -w resolved.txt:FUZZ -u "https://$ip/" -H "Host: FUZZ" -ac -rate 20 -maxtime 600 -o "vhost-$ip.json" -of json; done
gobuster vhost -u "https://$T" -w $W/subdomains-top1million-110000.txt --append-domain -xs 404 -xh -k -t 5 --delay 100ms --follow-redirect -a "$ID" -o gobuster_vhost.txt
```
Flag traps: shuffledns `-t` (only brake) / `-j` (ndjson): `02` §3; gobuster `-r` is ambiguous: `03` §7.

## 5 · P4 · Resolve / probe / fingerprint
```bash
# [active] quick path (recon.md/web2-recon/bb-local-toolkit + caps): no wildcard strip, small scopes; columns → awk '{print $1}'
cat subs.txt | dnsx -rl 150 -silent | httpx -rl 150 -silent -status-code -title -tech-detect -H "$UA" | tee live-cols.txt
# [active] IP → hosts (PTR + TLS SAN/CN), clip, re-resolve
cat clean-ips.txt | hakip2host -t 5 | tee ip2host.txt | sed -E 's/^\[[^]]*\] [^ ]+ //; s/^\*\.//' | grep -iE "(^|\.)${TARGET_RE}\$" | sort -u | puredns resolve --resolvers resolvers.txt --resolvers-trusted trusted.txt --rate-limit 1500 -q | anew resolved.txt
# [active] fallback when dnsx/httpx segfault (serial, <~100 hosts)
while read s; do ips=$(dig +short +tries=1 +time=3 "$s" | grep -E '^[0-9.]+$' | paste -sd, -); [ -n "$ips" ] && echo "$s|$ips"; done < subs.txt
```
httpx `-random-agent` is on by default; any `User-Agent:` `-H` turns it off (v1.12 source). `-fhr` vs `-fr`, screenshots: `03` §1.

## 6 · P5 · Ports / services
```bash
# [passive] zero-packet baseline (Shodan InternetDB, keyless)
naabu -l clean-ips.txt -passive -silent -j -o naabu-passive.json; cat clean-ips.txt | nrich --output json - > nrich.json
# [active] alt-port web sweep (web2-recon piped httpx URLs: naabu can't parse schemes)
naabu -l clean-ips.txt -p 80,443,8080,8443,3000,4000,5000,8000,8888,9000,9090,9200,6379 -rate 500 -c 25 -exclude-cdn -ef out_of_scope_cidrs.txt -silent | tee alt-ports.txt
# [active] full range, non-CDN IPs only (sec-88 forms + caps)
timeout 60m naabu -l clean-ips.txt -p - -ep 80,443,8080,22,25 -rate 800 -c 50 -exclude-cdn -ef out_of_scope_cidrs.txt -verify -silent -o result.txt
IP=$(dig +short "$H" | grep -oE '^([0-9]{1,3}\.){3}[0-9]{1,3}$' | head -1); grep -qx "$IP" clean-ips.txt && sudo masscan -p1-65535 "$IP" --rate 100 --excludefile out_of_scope_cidrs.txt   # one in-scope host $H
# [active] raw TLS (log it); SAN/CN = leads → re-scope
tlsx -l clean-ips.txt -p 443 -san -cn -resp-only -c 50 -delay 100ms -silent | anew subs-from-certs.txt
```
NSE: add `and not external` (`vulners` sends banners to vulners.com); why `exploit` is excluded: `03` §3. masscan: root, no default ports, global `--rate` (≤1000 only on large clipped ranges); sec-88 had undefined `$strip`, `--max-rate 1000`, no CDN check.

## 7 · P6 · Search engines / fingerprint / origin
```bash
# [passive] scan datasets (bare selector)
uncover -q "$T" -e censys,fofa,shodan -rl 10 -silent | anew uncover.txt
# [active] stack / WAF / tech
curl -sI https://HOST | grep -iE 'server|x-powered-by|via|set-cookie|x-aspnet|x-runtime|x-generator'   # 1 request
wafw00f https://HOST   # one host per run; may send attack-looking probes
nuclei -l live-hosts.txt -t http/technologies/ $EX -H "$UA" -rl 50 -ni -silent   # not -it (adds the full default set)
webanalyze -hosts live-hosts.txt -worker 8 -crawl 1 -output json -silent > webanalyze.json
# [active] origin behind CDN (03 §6): scope-verified reachability only, if the program authorizes; never to route around a block on you
prips 203.0.113.0/24 | hakoriginfinder -h "$T" -t 5   # ≤/24 per run; MATCH = origin-exposure lead (-t unverified flag)
```

## 8 · P7 · URLs / JS
```bash
# [passive] deeper archives
waymore -i "$T" -mode U -oU waymore.txt -lcc 0 -ci none -p 5 -t 60 -r 3 -ow && anew all_urls.txt < waymore.txt
urlfinder -d "$T" -all -rl 50 -fs rdn -o urlfinder.txt && anew all_urls.txt < urlfinder.txt
# [active] crawl (-fs rdn follows every subdomain: -fs fqdn/-cs for non-wildcard scopes; never -aff)
katana -u "https://$T" -d 5 -jc -jsl -kf all -fx -iqp -fs rdn -c 10 -rl 100 -rd 1 -j -o katana.jsonl; jq -r '.request.endpoint // empty' katana.jsonl | anew all_urls.txt
gospider -s "https://$T" -o gospider_out -d 5 -c 10 -t 20 --js -a -w -k 1 -K 2 -u "$ID" -q | grep -oE 'https?://[^ ]+' | anew all_urls.txt   # UA random by default (-u: verify flag); Floor §1.7
echo "https://$T" | hakrawler -d 5 -subs -u -t 5 | anew all_urls.txt   # unauthenticated only
inscope < all_urls.txt | anew -q inscope_urls.txt
# [active] JS list → save each bundle once, 1 req/s (04 §3) · LinkFinder serial
cat inscope_urls.txt | subjs -c 5 | grep -iE '\.js($|\?)' | inscope | anew js_urls.txt
getJS -input inscope_urls.txt -complete -resolve -threads 5 -timeout 15s | inscope | anew js_urls.txt
mkdir -p js; while read -r u; do f="js/$(printf %s "$u" | sha256sum | cut -c1-16).js"; curl -sf "$u" -o "$f" && printf '%s\t%s\n' "$f" "$u" >> js/INDEX.tsv; sleep 1; done < js_urls.txt
python3 ~/tools/LinkFinder/linkfinder.py -i "https://$T" -d -o cli
# [passive] mine saved copies, dedupe, slice, triage
while IFS=$'\t' read -r f u; do jsluice urls -R "$u" "$f"; done < js/INDEX.tsv | jq -r '.url' | anew all_urls.txt
grep -ohE "\"/[a-zA-Z0-9_/?=&]*\"" js/*.js | sed -e 's/^"//' -e 's/"$//' | sort -u
grep -ohE '\b[a-z0-9.-]+\.(io|app|one|dev|test|cloud|ai|co)\b' js/*.js | sort -u > sibling-tld.txt   # web2-recon fetched live; then ownership + scope gate
rm -f uro_clean.txt; uro -i inscope_urls.txt -o uro_clean.txt   # uro appends to -o
cat uro_clean.txt | unfurl -u keys > param_names.txt
grep -E "[?&](id|user|file|path|url|redirect|next|src|token|key|api_key)=" uro_clean.txt | tee interesting-params.txt
grep -E "/api/|/v[0-9]/|/graphql|/rest/|/gql" uro_clean.txt | tee api-endpoints.txt
# + web2-recon: upload|file|attachment|document|image|avatar|photo|media · /admin|/internal|/debug|/test|/staging|/dev|/management|/console · /oauth|/login|/auth|/sso|/saml|/oidc|/callback|/token
cat gf_xss.txt | uro | qsreplace '"><svg/onload=XNLMARKER>' | anew xss_fuzz.txt   # benign markers; fired later
cat gf_redirect.txt | uro | qsreplace '//canary.example' | anew redirect_fuzz.txt
# [active] liveness before testing
cat uro_clean.txt | httpx -mc 200,301,302,401,403,405 -rl 50 -H "$UA" -o live_urls.txt
```

## 9 · P8 · Content / params / fuzz
```bash
# [passive] target-vocabulary wordlists
cat urls.txt | unfurl paths | tr '/' '\n' | grep -E '^[a-zA-Z0-9_-]+$' | sort -u > custom.txt
cat js/*.js | grep -Eo '"/[a-zA-Z0-9_/.-]+"' | tr -d '"' | sort -u | anew -q custom.txt   # bootcamp jsfiles.txt = JS bodies
paramspider -d "$T" -s -p '"><9f2x' | anew paramspider_urls.txt
# [active] content: baseline first; filter on size/words, never -fc 401,403,405
ffuf -u https://TARGET/FUZZ -ac -mc all -fc 404 -w $WC/raft-medium-directories.txt -t 20 -rate 30 -H "$UA"
ffuf -u https://TARGET/api/FUZZ -w $WC/api/api-endpoints.txt -mc 200,201,301,302,403 -ac -t 20 -rate 30
feroxbuster -u https://TARGET -w $WC/raft-large-directories.txt -x php,asp,aspx,jsp,json,bak,old,zip,config -d 3 -L 4 --auto-tune -E -B -g --scan-dir-listings -s 200,204,301,302,307,401,403,405,500 -C 404 --rate-limit 40 -t 20 --time-limit 30m -r -k -a "$ID" --json -o ferox.json
kr scan https://TARGET -w routes-large.kite -x 5 -j 1 --delay 50ms --fail-status-codes 404,400 --force-method GET -o pretty   # else kr replays each route's own verb
httpx -l live-hosts.txt -path swagger-paths.txt -mc 200 -mr "swagger|openapi" -rl 50 -H "$UA" -json | tee swagger-hits.jsonl   # /swagger 404 ≠ no spec
jq '.paths | keys' swagger.json > endpoints.txt   # [passive]; .components.schemas → mass-assign fields
httpx -l live-hosts.txt -path /.git/config,/.env,/.env.local,/actuator/env -mc 200 -rl 10 -H "$UA" -j -o quickwins.jsonl   # bb-local-toolkit quick wins
# [active] params, values, headers, methods (05 §5–§10)
ffuf -u 'https://TARGET/page?FUZZ=test' -ac -w $WC/burp-parameter-names.txt -t 20 -rate 30
M="fz$(openssl rand -hex 4)"; sed "s/FUZZmarker/$M/g" payloads.txt > p.txt; ffuf -u 'https://TARGET/search?q=FUZZ' -w p.txt -mr "$M" -t 10 -rate 20
ffuf -u https://TARGET/ -H 'X-Forwarded-For: FUZZ' -w ips.txt -t 10 -rate 20
ffuf -u https://TARGET/api/users/<own-id> -X FUZZ -w <(printf 'GET\nPOST\nPUT\nPATCH\nDELETE\nTRACE') -t 5 -rate 10   # own throwaway object (bootcamp: /1)
# [active] 403/path tricks (05 §8): only vs a control applying to every client; a block keyed to you = evasion, NOT DONE
R=(-t 10 -rate 20 -mc all -ac)
for p in '%3B/FUZZ/' '..%3B/FUZZ/' '..%3B/..%3B/FUZZ/' 'FUZZ..%2f' '%2e/FUZZ/' 'FUZZ%09' '%0AFUZZ' '%0DFUZZ' '%0D%0AFUZZ' 'FUZZ%23' 'FUZZ%00' 'FUZZ%20' 'FUZZ%2520'; do ffuf -u "https://TARGET/$p" -w bbFuzzing.txt "${R[@]}"; done
ffuf -u https://TARGET/FUZZ -H "Host: 127.0.0.1" -w bbFuzzing.txt "${R[@]}"
for f in .git/config .env; do ffuf -u "https://TARGET/FUZZ/$f" -w bbFuzzing.txt "${R[@]}"; done
ffuf -u https://TARGET/FUZZ -recursion -recursion-depth 2 -e .asp,.aspx,.ashx,.jsp,.jspx,.php,.js,.json,.bak,.bkp,.conf,.txt,.py,.zip,.old -w bbFuzzing.txt "${R[@]}"
ffuf -u 'https://TARGET/bin::$INDEX_ALLOCATION/FUZZ' -e .dll,.asp,.aspx,.ashx -w bbFuzzing.txt "${R[@]}"   # IIS; single quotes keep $INDEX_ALLOCATION literal
# [active] non-web ports → content (sec-88 pipeline, 05 §12)
grep -vE ':(80|443)$' open-ports.txt | httpx -silent -mc 200,301,302,401,403,405 -rl 50 -H "$UA" -o httpx.txt
cat httpx.txt | dirsearch --stdin -e '*' -t 20 --max-rate 30 -w onelistforall.txt -i 200,301,302,401,403 -o report.txt
```
Source fixes: no ffuf `-recursive` (`-recursion-depth` 0 = unlimited); schemeless sec-88 URLs fail; bootcamp `-rate 50` > ceiling; `-mr` swaps `FUZZ`, `%u002e` unsendable, IIS `.dll`+`-e`: `05` §9, §8, Cut; `':80|:443'`: `03` §3.

## 10 · P9 · Secrets / scanning / OOB / monitoring
```bash
# [passive] secrets in saved JS/repos: report only, never used, verification OFF
gitleaks dir -v --max-archive-depth 8 --redact=80 --report-format json --report-path gl_dir.json ./js
find ./js -name '*.js' | jsluice secrets -c 10 | anew js_secrets.jsonl   # offline, not a live curl loop
grep -rE "aws_access_key|aws_secret_key|api key|passwd|heroku|slack|firebase|swagger|secret|config|admin|.env|ssh key|.git|access key|oauth_token|smtp|GTM-" ./js/
GITHUB_TOKEN=$GH_PAT trufflehog github-experimental --repo=https://github.com/TargetOrg/repo.git --object-discovery --no-verification --json --no-update 2>/dev/null | tee th_ghx.jsonl
gh search code "api_key" --owner "$TARGET_ORG" --json path,repository 2>/dev/null | jq '.'
# [active] templated scanning (hits = candidates for the independent validator)
nuclei -l live-hosts.txt -as $EX -H "$UA" -rl 100 -c 20 -bs 20 $OOB -je nuclei_auto.json -stats -or -duc
nuclei -l live-hosts.txt -severity low,medium,high,critical $EX -H "$UA" -rl 100 $OOB -o nuclei.txt   # recon.md/web2-recon/bootcamp sweep + floor flags
nuclei -l js_urls.txt -t http/exposures/tokens/ $EX -H "$UA" -rl 10 -o js_exposures.txt   # sec-88's exposures/ path is gone in v10
cat js_urls.txt | mantra -t 10 -ua "$ID" -s   # live sweep; one fixed honest UA
# [active vs provider] buckets: existence oracle, one proof object, never write/dump
for s in dev staging test backup api data assets static cdn; do c=$(curl -s -o /dev/null -w '%{http_code}' "https://$B-$s.s3.amazonaws.com/"); case $c in 000|404) ;; *) echo "$c $B-$s";; esac; sleep 1; done
s3scanner -bucket my-bucket -provider digitalocean -threads 4 -json   # v3 (sec-88's --endpoint-url … scan --bucket = v1)
# [passive receiver] self-hosted OOB only, never shared oast.*
interactsh-server -domain oob.YOURVPS.tld -ip <VPS_PUBLIC_IP> -token $ISH_TOKEN -http-port 80 -https-port 443 -wildcard
interactsh-client -server oob.YOURVPS.tld -token $ISH_TOKEN -sf ish.session -json -o interactions.jsonl -v
cat gf_ssrf.txt | qsreplace 'http://PAYLOAD.oob.YOURVPS.tld' | httpx -silent -rl 10 -H "$UA"   # [active] only SENDS; watch the client
# [passive] monitoring (cron 0 8 * * *; 08)
subfinder -d "$T" -all -rl 50 -silent | anew subs.txt | notify -pc ~/.config/notify/provider-config.yaml -id recon -bulk -cl 2000
```

## 11 · Tool index
Tools with no command above:
- **P1** metabigor `net --org --detail`, whois/rdap/whoxy, bgp.he.net (netblocks, registrant), host/dnsrecon (records, AXFR, PTR) · **P2** gitlab-subdomains, theHarvester · **P3** ripgen, massdns (no wildcard check, no QPS cap) · **P4** httprobe (`-c` = concurrency only) · **P5** rustscan, jfscan.
- **P6** zoomeye, netcraft, favup (favicon pivot), aquatone/EyeWitness/eyeballer (screenshots), whatweb `-a 3 --wait 1` · **P7** xnLinkFinder, SecretFinder `-i URL -e -o cli` · **P8** sj (spec → requests), x8 `--verify --headers`, Param Miner · **P9** noseyparker, GitDorker, GrayHatWarfare (indexed buckets).

## Decision gates & pitfalls
- **Scope gate before every active rung:** clip IP lists (`mapcidr -fi`, then `-mi`; an empty `-mi` list passes all, hence `test -s`), CDN-strip before port scans. SAN/CNAME/PTR/JS/archive/scan-engine names are leads to re-scope, not targets (`01`, `03` §0).
- `asnmap -d` on a CDN-fronted apex returns the CDN's ASN/ranges (never scan them): prefer `-org` + bgp.he.net/RADb (`01` §3).
- Resolve + wildcard-strip before httpx (random labels → phantom hosts); permute resolved names only (`02` §4, §6).
- Silent failures: uro appends to `-o`; piped JS needs jsluice `-j`; katana JSON → `.request.endpoint // empty`; `anew` without `-q` forwards only new lines; naabu takes IPs/hosts, not URLs; `-sc -title` columns break list consumers; `'$TOKEN'` sends the literal.
- Missing keys make subfinder/gau/waymore/urlfinder quietly shallower (short ≠ exhausted). crt.sh 502: fall back, don't retry-loop (`02` §1).
- Takeover body strings vs false positives (web2-recon's GitHub Pages/CloudFront pairs): `02` §8.
- A version/banner/template hit is `unreached` (a lead), not a finding; never report nuclei INFO.
- **See what a tool sends before trusting its verdict** [active]: nuclei `-dreq`/`-tlog trace.log` (with `$EX`), httpx `-debug-req` (raw req/resp dirs: `04` §2, `05` Outputs, `06` §8); an unfamiliar script/module fires once at your own loopback listener first ([passive] `nc -l 127.0.0.1 8000`), never via an intercepting proxy (Floor §1.7).
- **5-minute kill signals** (recon.md, web2-recon): only 403s/static pages, no API, no interesting JS/params, 0 nuclei medium+, no forms/auth/user data → move on; log the clean negative.
- Hand-off: `/surface` (recon-ranker) ranks `recon/<target>/` + hunt memory into P1 (start here), P2, Kill List (CDN-only, third-party hosted); observables → TRIGGERS.md + arsenal first. After 30 min, default order (web2-recon): ID-bearing API routes (IDOR) → uploads (XSS/RCE) → OAuth/SSO (auth bypass) → search/filter input (SQLi/SSRF/SSTI) → admin/debug.

## Floor & rate caps
- The operator launches each `[active]` step, one rung at a time; CLI tools save their own raw output (`-o`/`tee`; log raw DNS/TLS by hand), and authenticated browser traffic goes through Chrome direct, captured from its network log (Floor §1.7, no intercepting proxy); in scope only (`scope.md`, `live.json`; owned ≠ in scope); output = leads, saved raw first.
- Profile caps (`max_rps_global`, `max_global_concurrency`, `manual_low_volume`) override every default; a program ban on automation/brute force = no bulk rungs. `-t`/`-c`/`-threads` = concurrency, not rate; `dnsx -rl` defaults to -1 (off): always set it.

| Tool | Cap |
|---|---|
| dnsx · puredns · shuffledns | `-rl 150` · `-l 1500`, trusted 100–200 · modest `-t` |
| subfinder · gau · urlfinder · uncover | `-rl 50` · `--threads 10` · `-rl 50` · `-rl 10` |
| httpx | `-rl 150 -t 50` fingerprint · `-rl 50` screenshots/spec/liveness · `-rl 10` new names, OOB, quick wins |
| naabu · masscan · nmap | top-1000 `-rate 1000 -c 50`, full `-rate 800` + `timeout 60m`, `-ef -exclude-cdn` · `--rate 100` · `--max-rate 400`, safe NSE |
| tlsx · cero · hakip2host · hakoriginfinder | `-c 50–100 -delay 100ms` · `-c 50` · `-t 5` · ≤/24 |
| katana · gospider · hakrawler · subjs/getJS · JS save | `-rl 100 -rd 1` · `-c 10 -k 1 -K 2` · `-t 5` · `-c 5`/`-threads 5` · 1 req/s |
| ffuf · feroxbuster · dirsearch | `-t 20 -rate 30 -p 0.1` (ceiling 40; one-offs `-t 10 -rate 20`; vhost loop 20) · `--rate-limit 40 -t 20` · `--max-rate 30–40` |
| gobuster · kr · arjun · x8 · Mantra | `-t 5 --delay 100ms` · `-x 5 -j ≤10 --delay 50ms` · `--rate-limit 40 --stable` · `-d 50 --one-worker-per-host` · `-t ≤10` |
| nuclei | `-rl ≤100` (50 network/tech) + `$EX` + own OOB or `-ni` |
| cloud_enum · s3scanner · webanalyze · whatweb | `-t ≤5` · `-threads ≤8` · `-worker 8 -crawl 1` · `-a 3 --wait 1` |
- **Never:** auth brute force, stuffing, spraying (Brutespray; nuclei `default-login`/`creds-stuffing`/`token-spray`; default creds unless the program permits; `seq`-sprayed IDs/OTPs); NSE `dos`/`intrusive`/`brute`/`exploit`/`fuzzer`; nuclei `-dast`/`-fuzz`/`-esc`; katana `-aff`; `alterx -ai`; whole-ASN scans; shared `oast.*`; state-changing verbs on objects you don't own.
- **No evasion:** no UA/TLS/JA3/IP/persona rotation (httpx, nuclei, gospider rotate by default: pin `-H "$UA"`/`-u`), no clearance forging or challenge solving; a real browser loading normally is fine. Blocked → stop, log, route through the program.
- Secrets: reported, never used (trufflehog `--no-verification`, `-et tok_verify.txt`); hosted APIs get the bare selector. Third-party PII: one redacted record, stop. Buckets: one proof object, never write. Takeover: detect only; claims need program permission. Email-sending steps (bounce/mail-origin) need operator authorization.

## Outputs to persist
Raw, into `recon/<pass>-<date>/`, before reasoning: every `-o`/`-j`/`--write`/`tee`/`anew` target above (JSONL tool output, plain-text lists, so re-runs diff), plus `in_scope.txt`, `*_cidrs.txt`, `responses/`, `js/` + `INDEX.tsv`, gowitness DB, `gen.txt` (or its count), `tok_verify.txt`, secrets **redacted only**, `MANIFEST.md` (what ran, who, caps, counts, clean negatives). `/surface` reads recon.md's `recon/<target>/` set: subdomains, live-hosts, urls, api-endpoints, idor/ssrf/xss-candidates, nuclei.

## Sources
- `~/bb-system/methodology/RECON-QUICKREF.md`: P1–P9 one-shots (primary).
- `~/bb-system/methodology/RECON.md`: §2 Prereqs, §13 Wordlists & resolvers, §14 Master one-shot chain, §15 Tool index, per-tool P1–P9 blocks.
- `~/.claude/commands/recon.md` (Steps 1–5, Output, What to Do Next, 5-Minute Rule); `~/.claude/commands/surface.md` (ranking, no commands).
- `~/.claude/skills/web2-recon/SKILL.md`: every H2 except Related Skills.
- `~/.claude/skills/bb-local-toolkit/SKILL.md`: Standard Recon Pipeline, Cloud Asset Enumeration, API Endpoint Discovery, HackerOne Scope Retrieval, Quick Wins Checklist.
- `~/.claude/skills/sec-88/references/web-recon-auth.md`: Recon One-Liners & Quick Wins, WAF Bypass/Origin-IP, Fingerprinting Checklist, Fuzzing Tips, Big-Scope Orgs, JS Static Analysis.
- `~/bb-system/skills/bb-doctrine-recon/references/_sources/bootcamp-ch25-fuzzing-notes.md`: Commands block.
- `~/bb-system/skills/bb-hunt-methodology/references/03-htb-web.md`: Part 14 (Proxying tools).
- `~/bb-system/methodology/cards/tool/` `web-tool-wfuzz.md` + `third-party-tools-and-resources.md`: Tools, Notes; raw `~/bb-system/knowledge/raw/pentesting-web/web-tool-wfuzz.md`: Installation.
- Phase files `01`–`08` (this folder): caps, `$EX`, corrected flags.
- Local checks 2026-12-15 (`-h`/man/Go source; versions: `03`, `04` Sources): httpx, naabu, dnsx, asnmap, mapcidr, nuclei + templates v10, nmap, masscan, ffuf, trufflehog, katana, arjun, chaos, s3scanner, uncover, tlsx, cdncheck, alterx, hakip2host; nuclei `-dreq`/`-tlog`, httpx `-debug-req`, nc `-l`; wfuzz not installed (apt 3.1.0).

## Cut for size — see source
- HackerOne GraphQL scope pull → `01` §0; bb-local-toolkit "HackerOne Scope Retrieval". Installs per category → offensive-osint `references/tooling-install.md` §46, RECON.md §2.
- Brutespray (**NOT DONE — floor**: credential brute force), `jfscan --nmap` full range (cap `-r`, unverified flag), EyeWitness, aem-hacker, CMSmap, hackertarget AXFR → sec-88 "Fingerprinting Checklist".
- `seq 1 10000 | ffuf -request …` ID spray (**NOT DONE — floor**; one controlled object proves it, `05` §9) → web2-recon "Directory Fuzzing", bb-local-toolkit "FFUF".
- `ffuf -w swagger-paths.txt -u "https://FUZZ.target.com"` (malformed: paths in the hostname), spec-path list → web2-recon "API Spec/Swagger Discovery".
- Email grep over URLs (PII: one redacted record) → sec-88 "Recon One-Liners"; `04` §8.
- `rush -j10` LinkFinder corpus, HTB lab vhost lines, bbot/whoxy notes → sec-88 "Big-Scope Orgs".
- Quick wins (subjack/subzy, redirects, CORS, GraphQL introspection, `/actuator/heapdump`, Firebase `/.json`), source-code greps → bb-local-toolkit "Quick Wins Checklist".
- Flag glossaries, per-tool install lines, ipinfo/netlas/nslookup/Quake → RECON.md §15 + per-tool blocks.
- 2018–20 tool catalog (check upkeep; tag per phase): KeyFinder/JSFinder (JS), MyFuzzingDict (web files), aiodnsbrute/Sublist3r (DNS), google_dork_list, scantron (one source IP), bbrecon (program info) → third-party-tools-and-resources card "Tools"; Burp-extension rows (Floor §1.7: no proxy), IP rotation, Hunter.io: **NOT DONE**.
