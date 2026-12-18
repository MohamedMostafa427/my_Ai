# Hosts, ports & fingerprinting: live probe · ports/services · scan engines · tech/CDN/WAF · origin IP · vhosts · visual triage · ranking

## When to use
New resolved set → live inventory, router observables, edge vs origin (§6), host ranking. In: wildcard-stripped `resolved.txt` (`02`) + clipped owned IPs (`01`); out: ranked, fingerprinted inventory + port map, all **leads**. **[passive]** = no target packets · **[active]** = target touched. Pin one UA: `UA='User-Agent: bugbounty-<handle>'`, sent as `-H "$UA"` (httpx/nuclei rotate UAs otherwise). Serverless/PaaS names: `02` §9.

## 0 · Pre-flight: clip to scope, strip CDN [passive]
- **Scope is law.** Clip every IP/CIDR list before any scanner sees it; confirm each host **and** its resolved IP are in scope (CDN/cloud/shared-hosting IPs are often not client-owned). Never scan a whole ASN (it can hold unauthorized IPs).
- **SAN, CNAME and PTR names are leads to re-scope, never probe targets.** Grep them to in-scope roots, then send them to `02`.
```bash
asnmap -d example.com -silent | mapcidr -aggregate -silent -o agg.txt  # or -org/-a/-i; bgp.he.net manual
test -s in_scope_cidrs.txt && mapcidr -cl agg.txt -fi out_of_scope_cidrs.txt -silent | mapcidr -mi in_scope_cidrs.txt -silent -o in-scope-hosts.txt  # deny, then allow (01 §4)
mapcidr -cl in-scope-hosts.txt -count -silent  # size before committing
mapcidr -cl in-scope-hosts.txt -skip-base -skip-broadcast -si -silent -o scan-hosts.txt  # expand, drop .0/.255, shuffle
dnsx -l resolved.txt -a -resp-only -rl 150 -silent | sort -u | mapcidr -fi out_of_scope_cidrs.txt -silent > ips.txt
cdncheck -up  # stale ranges mis-tag
cat ips.txt scan-hosts.txt | sort -u | cdncheck -e -silent -o clean-ips.txt  # drop CDN/WAF/cloud → full-range scan list
cat ips.txt | cdncheck -resp -cdn -cloud -waf -nc -jsonl -o cdn-tags.jsonl
grep -vxFf <(cdncheck -i ips.txt -cdn -waf -silent) ips.txt > clean-ips.txt  # variant: drop only CDN/WAF IPs, keep cloud origins
```
- cdncheck: `-j/-jsonl` (no `-json`); without `-e` it prints only **matched** IPs (`-fcdn/-fwaf` output drops bare origins too); `-resp` adds `[class] [provider]`: never feed it to a scanner. akamai is **WAF** class. IP-range match only: no tag ≠ bare origin; a CDN tag means httpx JARM/favicon/hash describe the **edge**.
- asnmap key, `-v6 -json -o asn.json`: `01` §3 (`-c` = CSV). mapcidr `-f4`/`-f6` **keep only** that family; `-sbh N` slices into N-host chunks.

## 1 · Live-host probing [active]
**httprobe** gate: `cat resolved.txt | httprobe -prefer-https -c 50 -t 3000 -p http:8080 -p https:8443 | anew live-urls.txt`; `-c` (default 20) is its only cap; `-t` is **ms** (`-t 3` ≈ all false negatives).
**httpx** (ProjectDiscovery v1.12.0; a Python `httpx` can shadow it: `httpx -version`) is the authoritative pass; never `-tls-probe`/`-csp-probe` (they hit SAN/CSP hosts, often out of scope).
```bash
httpx -l resolved.txt -sc -title -cl -ct -location -server -method -websocket -ip -cname -asn -cdn -td -favicon -jarm -hash sha256 -rt -lc -wc -tls-grab -probe -pa -fhr -maxr 10 -deny out_of_scope_cidrs.txt -H "$UA" -t 50 -rl 150 -timeout 10 -retries 2 -j -o httpx.jsonl -srd responses/ -silent
jq -r 'select(.url) | .url' httpx.jsonl | sort -u > live-hosts.txt  # URL list for the next tools
```
- `-pa` probes every A/AAAA record (origins behind round-robin); `-ports` adds alt ports (§3 list); both multiply requests: keep `-rl` low.
- `-fhr` = same-host redirects (`-fr` also off-host: scope risk; no `-frhr`); chains: `-include-chain` (JSON), `-store-chain` (`-sr`). Scope guards `-deny`/`-allow` (IP/CIDR), `-e cdn` (older `-ec`), `-e private-ips`. `-fd` near-dupes, `-fpt login,captcha,parked`, `-mfc`/`-ffc` favicon hash; custom fingerprints `-cff <file>` or `webanalyze -apps`.
- JSON keys drift (v1.12.0: `hash.body_sha256`, `jarm_hash` (older `jarm`), `favicon`, `tls.subject_an`, `cdn_name`, `tech[]` = `Name:version`); `-lof` lists `-eof` names, not JSON keys: read one line first.
- Modes: fingerprint · **spec** `-path swagger-paths.txt` (`04` §6) · **evidence** `-irr -sr -ss`, shortlist only · screenshots (expensive): narrowed pass, `-ss -system-chrome -rl 50 -t 40 -j` (`-esb`: no image bytes in JSON; no `-jsonl` flag).

**Dedup** to one host per body-hash cluster (or by `jarm_hash`/`favicon`):
```bash
jq -r 'select(.hash.body_sha256) | [.hash.body_sha256, .url] | @tsv' httpx.jsonl | sort | awk '!seen[$1]++' | cut -f2 > unique-hosts.txt
```
**IP → hostname (hakip2host)**: PTR + TLS SAN/CN from IP:443 (`[DNS-PTR]`/`[SSL-SAN]`/`[SSL-CN]` prefixes); only throttle `-t` (default 32) → `-t 5`, chunked; command: `02` §6.
**Fallback** (PD binaries SIGSEGV on macOS arm64: test `httpx -version`), <100 hosts, serial ≈1–2 req/s: dig loop `09` §5; curl loop web2-recon "Toolchain fallback", fixing its `%{header_server}` to `%header{server}` (curl ≥ 7.84). `anew` modes: `08` §1.

## 2 · CDN / WAF detection
- [passive] cdncheck (§0), httpx `cdn_name`; a non-CDN IP in a mostly-CDN estate = origin-exposure lead.
- [active, one host per run] `wafw00f https://example.com` (may send attack-looking probes; unverified) · `nuclei -u https://example.com -t http/technologies/waf-detect.yaml $EX -rl 10` (v10: no `waf/` dir; `dns/dns-waf-detect.yaml` = resolver-side). `naabu -exclude-cdn` limits CDN IPs to 80/443.
- [passive] Headers: `Server:` (cloudflare, AkamaiGHost, envoy, openresty), `Via:` (varnish, cloudfront), `X-Cache`, `cf-ray`, `x-amz-cf-id` (CloudFront), `X-Varnish`; LB cookies `AWSALB` (AWS ALB), `BIGipServer*` (F5) = several backends. `Server: nginx` + ASP.NET cookie = reverse proxy before another origin app: note for smuggling/cache work.
- [passive] `cf-cache-status: HIT`, `X-Cache: HIT`, `Age:` > 0 = edge cache: timing, errors, backend headers there describe the edge (maybe stale); read the origin on MISS/BYPASS/DYNAMIC.
- [active, 2 GETs] WAF probe: `curl -s -o waf.body -w '%{http_code} %{size_download}\n' -H "$UA" https://HOST/`, then `?wafprobe=%3Cscript%3Exnlmarker%3C%2Fscript%3E`: block/403/challenge on the second only = WAF in path (hash it). Inert marker, never `alert()`; a block that sticks to you → stop.
- [active, 5 HEADs at 1/s] LB drift: headers in <5/5 replies (Server, ETag, backend ids, cookie names) → desync, cache-key, uneven-patch leads.
```bash
for i in 1 2 3 4 5; do curl -sI -H "$UA" https://HOST/ | tee -a lb-raw.txt | tr -d '\r' | grep -viE '^(date|age|expires|cf-ray|x-request-id|x-amz-cf-id|content-length):' | sed -E 's/^(set-cookie: [^=]+)=.*/\1=<v>/I'; sleep 1; done | sort | uniq -c | awk '$1<5'
```

## 3 · Ports, services & safe vuln scripts [active, CDN-stripped, open set only]
Order: resolve → `cdncheck -e` → fast sweep → deep pass on open host:port only, over every resolved in-scope host (not only HTTP-live); one exclude list through every tool (naabu `-ef`/`-eh`, rustscan `-x`, masscan/nmap `--excludefile`).

**Zero-packet baseline first [passive]** (Shodan InternetDB, keyless, free):
```bash
naabu -l clean-ips.txt -passive -silent -j -o naabu-passive.json
cat ips.txt | nrich --output json - > nrich.json  # ports+CVEs+hostnames+tags per IP
```
**naabu** is the hub: `-s c` (connect, default) runs unprivileged, `-s s` (SYN) needs root/CAP_NET_RAW; `-nmap-cli` (replaces deprecated `-nmap`) appends host:port itself (no `-iL`); 2.6.1 has **no** `-oA`, `-mrt`, `-shard/-seed`: use `-j -o` + `timeout`.
```bash
naabu -l clean-ips.txt -top-ports 1000 -rate 1000 -c 50 -retries 3 -timeout 1000ms -warm-up-time 2 -exclude-cdn -display-cdn -sD -verify -ef out_of_scope_cidrs.txt -silent -j -o naabu-top.jsonl -nmap-cli 'nmap -sV -sC -Pn -n --open --reason -T3 --max-rate 400 --host-timeout 30m -oA nmap-sv'
timeout 60m naabu -l clean-ips.txt -p - -s s -rate 800 -c 50 -retries 2 -timeout 1200ms -exclude-cdn -ef out_of_scope_cidrs.txt -verify -silent -j -o naabu-full.jsonl
jq -r '"\(.ip):\(.port)"' naabu-*.jsonl | sort -u > naabu-open.txt  # host:port list for nuclei/httpx
```
- `-verify` kills false positives; `-rate` is **global** pps (per host ≈ rate ÷ hosts): cut it hard for few hosts.
- Alt ports: `-p 80,443,2083,3000,4000,5000,6379,7001,8000,8080,8180,8443,8500,8888,9000,9090,9200,10000` (admin/actuator/Elasticsearch/Redis; 2083 cPanel, 7001 WebLogic/T3, 8180 2nd Tomcat, 8500 ColdFusion, 10000 Webmin). Non-web ports → httpx: `grep -vE ':(80|443)$' naabu-open.txt | httpx -silent -rl 50 -fc 400,503,204,405` (unanchored `':80|:443'` drops :8080/:8000 too).

**nmap** confirms on the open set only (safe-NSE vuln pass):
```bash
cut -d: -f1 naabu-open.txt | sort -u > open-hosts.txt; P=$(cut -d: -f2 naabu-open.txt | sort -un | paste -sd,)
sudo nmap -sS -sV --version-all -sC --script "vuln and not (dos or intrusive or exploit)" --script vulners --script-args mincvss=7.0 -O -p "$P" -iL open-hosts.txt --excludefile out_of_scope_cidrs.txt -Pn -n --open --reason -T3 --min-rate 200 --max-rate 400 --max-retries 2 --host-timeout 45m --scan-delay 50ms --script-timeout 120s -oA nmap-full
nmap --resume nmap-full.gnmap
grep -oP 'Ports: \K[^\t]*' nmap-full.gnmap | sed -E 's/, ([0-9]+\/)/\n\1/g' | awk -F/ '$2=="open"{print $5" | "$7}' | sort | uniq -c | sort -rn  # [passive] service census, rare first
```
- **Safe NSE only:** `-sC` (no `default` script is intrusive/brute/exploit, per script.db) + `"vuln and not (dos or intrusive or exploit)"` (strictest `"vuln and safe"`); without `exploit` there, 11 `exploit` scripts run (nmap 7.94: `clamav-exec` unauth command exec, `supermicro-ipmi-conf` plaintext creds, `http-avaya-ipoffice-users` user dump). Never bare `--script=vuln` or the raw subdomain list.
- `vulners` (`vuln`+`safe`+`external`) runs in every `vuln and …` set, sending CPE/version banners **to vulners.com**: append `and not external` to keep them local; `mincvss` needs it loaded.
- `--min-rate/--max-rate` pace only port scan + host discovery (man nmap); `-sV`/`-O`/NSE time themselves; `--min-rate` is a floor, not a cap (drop it for few hosts). `-sU` only with tight `--top-ports`; `-A` is louder; refresh `nmap --script-updatedb`.
- [passive] `--reason` shows reply TTL (`ttl 127`; XML `reason_ttl`): ≈128 Windows (IIS/.NET lists, `05` §2), ≈64 Linux, minus hops; the edge's if CDN-fronted. A bare `awk -F/ '{print $7}'` sees only each host's first port.
- **masscan / rustscan** (huge clipped ranges only; caps §Floor; runs: Cut): masscan `--rate 100`, drop `U:161` (SNMP `public` community) unless allowed; rustscan's default `-b` 4500 can harm fragile hosts; add `exploit` to its NSE exclusion.

**nuclei**: network/ and ssl/ templates on the open set; `http/` (incl. `http/cves/`; v10 has no top-level `cves/`) takes httpx output. `-ut` first. Hits are candidates; never report INFO matches.
```bash
nuclei -l naabu-open.txt -t network/ -t ssl/ -tags network,ssl,cve $EX -s low,medium,high,critical -rl 50 -rld 60s -c 25 -timeout 10 -retries 2 -ni -je nuclei-net.jsonl -o nuclei-net.txt
```
- `-rld` = `-rl`'s window (default 1s): `-rl 50 -rld 60s` = 50/**minute**. `-bs` = hosts per template.
- `$EX` on **every** run (`06` §8): of v10.5's 2 network + 308 http `default-login` templates only 12 carry `intrusive` (`network/default-login/ftp-weak-credentials` tries passwords). Never `-esc`. OOB: `-ni` or your own `-iserver`.
- Tech detection `-t http/technologies/`, not `-it` (it force-includes the full default set). `-as` (Wappalyzer-driven) still needs `$EX`/`-rl`.

**tlsx** = raw TLS, no HTTP capture: log traffic by hand. Throttle `-c` (default 300) + `-delay` (not applied to `-jarm`); JARM/JA3 pass: `-sm ztls -jarm -ja3 -ch -sh -c 50` (`-ch`/`-sh` need ztls, `-ja3`/`-ja3s` force it; v1.4.0).
```bash
tlsx -l clean-ips.txt -p 443,8443,9443,993,995 -san -cn -so -tv -cipher -hash sha256 -se -wc -ex -ss -mm -re -un -c 100 -timeout 10 -delay 100ms -j -o tlsx.json -silent  # audit flags: Cut
tlsx -l live-hosts.txt -san -cn -resp-only -c 50 -silent | anew subs-from-certs.txt  # leads → re-scope
```
`tlsx -jarm -resp-only … | sort | uniq -c | sort -rn` clusters siblings; shared wildcard/CDN certs give false correlations. IMAPS/POP3S (`993`/`995`) certs often name the org and internal FQDNs: re-scope leads (`02`).

## 4 · Internet-wide search engines [passive]
Hosted APIs get **only the bare indicator** (no registrant PII, keys or client context). Hits are leads: scope-clip them (`mapcidr -mi`/`-fi` + ownership check) **before** any httpx.
```bash
shodan search --fields ip_str,port,hostnames,org,asn,product,version,http.title,http.server,http.favicon.hash,ssl.cert.subject.CN,ssl.jarm,tags --separator '|' --limit 1000 --no-color 'org:"ORG" port:443'
echo 'org:"ORG"' | uncover -e shodan,censys,fofa,quake,zoomeye,hunter,netlas,criminalip,publicwww,hunterhow -f ip:port -l 500 -rl 10 -json -o uncover_all.jsonl -v
```
- Shodan: `search`/`download` cost credits; `count`, `stats` (`--facets` only there), host lookups are free (`shodan host --history --format tsv <ip>` = banner history: origin/age pivot).
- uncover: keys in `~/.config/uncover/provider-config.yaml` (missing keys skipped silently); `shodan-idb` keyless; `binaryedge`/`odin` invalid; `-f` takes only `ip|port|host|ip:port` (httpx adds schemes).
- Censys: `censys view <ip>` = full record; cert-index SAN pivot: `01` §5.
- Dorks (catalog: Cut): `ssl.cert.subject.CN:"<host>" -http.title:"<t>"` (origin hunt), `-hostname:akamai` (drop CDN), `org:"ORG" 200 http.favicon.hash:<mmh3>`; FOFA `=` contains, `==` exact.

## 5 · Technology fingerprinting [active]
[passive] First, saved bodies: `grep -rhoiE '<meta[^>]+generator[^>]*>' responses/ | sort | uniq -c` (CMS + version); match the `05` §1 bogus-path body/5xx to stock 404/500 pages. Then one request: `curl -sI https://example.com | grep -iE "server|x-powered-by|x-aspnet|x-runtime|x-generator"`.
| Signal | Stack |
|---|---|
| `X-Powered-By: PHP` · `PHPSESSID` / `XSRF-TOKEN`+`*_session`, `laravel_session` | PHP / Laravel |
| `X-Powered-By: Express` · `connect.sid` / `Server: gunicorn` · `csrftoken` (Django) | Node / Python |
| `X-Powered-By: ASP.NET` · `X-AspNet-Version` · `ASP.NET_SessionId` · `Server: Kestrel` | .NET (Kestrel = Core) |
| `Server: Apache Tomcat` · `JSESSIONID` / `X-Runtime`, `/packs/` | Java / Rails |
| `X-Generator: Drupal`, `X-Drupal-Cache` / `X-Generator: WordPress`, `wp-json`, `wp-content`, `wp-settings-*` cookie | Drupal / WordPress |
| `/_next/static/`, `X-Powered-By: Next.js` / `/_nuxt/` | Next.js / Nuxt |
| `main.*.chunk.js` / hashed `/assets/` / `runtime.*+polyfills.*+main.*.js` | CRA / Vite / Angular |
| `{"errors":[{"message":` | GraphQL |

- [active, ≤5 read-only req/host] **Provoke a verbose error:** bogus extension, wrong type/array (`id=x`, `id[]=1`), oversized value, missing param, verb `FOO`, `Accept: application/xml` on JSON → stack traces leak framework/version, paths, SQL, internal hosts.
- [active, 1 req each; log raw sockets by hand] Hidden/faked `Server:` → behaviour: `printf "GET /%%%% HTTP/1.1\r\nHost: HOST\r\n$UA\r\nConnection: close\r\n\r\n" | openssl s_client -quiet -connect HOST:443 -servername HOST 2>/dev/null | head -20`, plus `HEAD / HTTP/1.0` and `GET / HTTP/3.0` via `nc -w 5 HOST 80`; compare status, error body, header order/case (Apache/nginx/IIS differ; the edge if CDN-fronted).

**Stack → hunt first** (priors only; sinks: web2-recon "Tech Stack Detection"): Rails/Laravel mass-assign + IDOR · Django IDOR/SSTI · Flask SSTI/SSRF · Express proto-pollution/traversal · Spring Boot `/actuator/env`/Thymeleaf SSTI · Java (`JSESSIONID`, `.do`/`.action`) deserialization: [passive] grep saved traffic/HAR for `rO0AB`/`aced0005` → `tech-java-jvm` · ASP.NET ViewState/`ReturnUrl` · Next.js Server-Action SSRF/redirect · GraphQL introspection → mutation authz/`node(id:)` IDOR · WordPress plugin SQLi/REST auth bypass.
```bash
webanalyze -update && webanalyze -hosts live-hosts.txt -worker 8 -crawl 1 -output json -silent > webanalyze.json
whatweb -a 3 --max-threads 25 --wait 1 --log-json=whatweb.json -U 'bugbounty-<handle>' -i live-hosts.txt  # never -a 4
```
whatweb is deepest on legacy CMSs/appliances; also Wappalyzer CLI, CMSmap, `0ang3el/aem-hacker`. nikto (off-pipeline): `-Tuning b` still runs plugins (`put_del_test` PUT/DELETE, `auth` guessing): only read-only `-Plugins`, `-useragent 'bugbounty-<handle>' -Pause 1 -maxtime 10m -o nikto.json`, never `-evasion` (verify flags).
- **CMS versions** (one GET each, stack matched): WP `/readme.html`, `/wp-login.php`, `/wp-content/plugins/<slug>/readme.txt` `Stable tag:` (slugs: `grep -rhoE 'wp-content/plugins/[^/"]+' responses/ | sort -u`) · Joomla `/administrator/` · Drupal `/CHANGELOG.txt` (more: Cut).
- [active, one WP host] `wpscan --url https://HOST/ -e ap,at,cb,dbe --plugins-detection passive --themes-detection passive --ua 'bugbounty-<handle>' --throttle 500 --max-scan-duration 1800 --no-update -f json -o wpscan.json` (themes otherwise go aggressive over ~33k slugs; `--api-token` sends slugs/versions for vuln data, small quota). Never bare `-e` (= `vp,vt,tt,cb,dbe,u,m`: user IDs 1–10, media IDs 1–100), `u`/`m`, `--rua`/`--stealthy` (random UA), `-P`/`-U`/`--password-attack` (tech-cms-apps' `--rua … u,m` line breaks this).
- **Edge appliances / devtools** (one GET each; default/found creds never tried; paths: Cut): Citrix, F5, Cisco ASA, Pulse/Ivanti, FortiGate, PAN, OWA, vCenter, Confluence, Jira, GitLab (`/help` version after sign-in: controlled account, only if self-registration is allowed) · Jenkins `X-Jenkins` · Argo CD `/api/version` · WebLogic `:7001/console` (`LoginForm.jsp` footer = build) · Splunk `:8000` (open UI = lead; Help › About = version; never install apps) · PRTG login-page version · osTicket `/scp/` (staff ≠ customer portal) → `tech-infra-appliances`, `enterprise-vpn-attack`, `tech-saas-devtools`.

**Favicon pivot** (fetch = active, search = passive): mmh3 of the **base64 favicon, newline-wrapped at 76 chars** (hand-rolled hashes skipping it won't match); also apple-touch-icon, manifest, `browserconfig.xml` icons. Default icons → mass false positives: validate with TLS SAN, body hash, title.
```bash
cat live-hosts.txt | httpx -favicon -rl 20 -H "$UA" -json -silent | jq -r '[.url,.favicon]|@tsv' > favicon-hashes.tsv
```
Run each hash on Shodan, FOFA, Quake (favUp, FavFreak, favirecon: Cut). **JARM** (`httpx -jarm`/`tlsx -jarm`): one JARM across names suggests one origin stack.

**Feed the router** (raw observables, not prose: SKILL.md doctrine, `methodology/TRIGGERS.md`, arsenal table). A version match alone is `unreached`; [passive] `searchsploit <product> <version>`/`-p <EDB-ID>` (path + CVEs) on local Exploit-DB = hypotheses, never fired (verify flags).

## 6 · Origin-IP discovery behind CDN/WAF
**Purpose limit:** scope-verified reachability only, if the program authorizes it (an exposed in-scope origin is itself a lead); **never route around a block or challenge placed on you** (a block means stop). Historical IPs may now be someone else's: check ownership (`whois <ip> | grep -iE 'CIDR|Org'`, `asnmap -i <ip>`) before any probe.
1. [passive] **DNS history:** pre-CDN IPs (1–5 years back): SecurityTrails `api.securitytrails.com/v1/history/<domain>/dns/a`, Validin, DNSDB, Defender TI, Netcraft, `shodan host --history`. **Resolver diff:** `for r in 1.1.1.1 8.8.8.8 9.9.9.9; do echo "$r $(dig +short @$r example.com A | sort | paste -sd,)"; done` (+ [active] one query `@<target NS>`): divergence = GeoDNS/split-horizon/stale; each distinct non-CDN IP = candidate.
2. [passive] **Certificates:** `crt.sh ?q=%.<domain>&exclude=expired` (the extra non-CDN cert), Censys cert search, `cero` (certs crawled from IPs); serial/SHA-256 pivot (crt.sh `serial_number`; httpx `.tls.serial` colon-hex, `.tls.fingerprint_hash.sha256`) → Censys `services.tls.certificates.leaf_data.serial_number:`/`…fingerprint:`, Shodan `ssl.cert.serial:` (verify fields/format): catches origin certs the edge never serves.
3. [passive] **Favicon / JARM / title** (`http.favicon.hash:`, Censys `services.http.response.favicons.hashes:`, `ssl.jarm:`, `http.title:"<exact>"`; Shodan, Netlas, SecurityTrails): non-CDN hits are candidates; an origin's JARM usually differs from the edge's.
4. [passive → active] **Auxiliary subdomains** often bypass the CDN (`mail. ftp. sftp. cpanel. whm. webmail. direct. origin. direct-connect. noproxy. dev. staging.`; a non-CDN IP there often co-hosts prod); also `httpx -pa`, MX hosts, SPF `ip4:`/`a:` targets (`01` §1; mail often shares the origin's netblock).
5. [passive] **Leakage:** 5xx bodies, `X-Cache: MISS from <host>`, `X-Backend-Server`, pass-through `Server`/`X-Powered-By`. A 502/504 = origin exists but the CDN can't reach it.
6. [active, operator-authorized, controlled account] **Server-sent traffic:** `Received:` hops in mail the app already sends you (verification, own reset; SES/SendGrid/Mailgun relays show only the ESP); a **bounce** (sends email) shows mail origin + netblock; URL fetchers (webhook, image-by-URL, link preview, import) aimed at your own interactsh/VPS log the egress IP (maybe NAT: TENTATIVE; save-time variant: arsenal M-0001).
7. [active, one request per candidate] Confirm: `curl -sk -H "Host: example.com" https://<candidate-IP>/`; SNI-routed: `curl -sk --resolve example.com:443:<IP> https://example.com/` (SNI + Host). Matching title/body hash confirms; a CDN-only IP returns a generic error/403. Bulk, clipped ≤/24: `prips CIDR | hakoriginfinder -h example.com -t 5` (`-t` unverified; `MATCH` = likely origin).

**Confidence:** DNS history alone = **TENTATIVE**; Host-header content match = **FIRM**; + cert SAN + favicon = **CONFIRMED**. Never claim an origin on < 2 signals.

## 7 · Virtual-host discovery [active, in-scope server]
Finds hosts with no public DNS: vary only `Host` against a known in-scope IP, `-ac/-ach` mandatory (wildcard/CDN vhosts look alike). Commands: `02` §5 (ffuf, per-IP loop, gobuster), `05` §4 (baseline size). Tune `-fs`/`-fw` to the default vhost (bogus Host first); `-acc` = calibration string; `-sf` stops at >95% 403s. gobuster: no global rate (≈ `-t` ÷ `--delay`; `-t 50 --delay 20ms` ≈ 2500 req/s); long `--follow-redirect` (`-r` is ambiguous: RECON.md P3 = dns resolver, P8 = global follow-redirect); `--exclude-hostname-length` needs v3.8+; without `--append-domain` (v3.2+) words go out verbatim as `Host`, so bare words hit only the default vhost (verify). Hits → §1.
- [active, one GET per IP:port] **Default vhost:** `curl -sk -m 10 -D dv.hdr -o dv.body https://<IP>/` (no SNI; also `http://`): unlike the public site (internal app, staging, admin, other tenant) = lead. Clipped non-CDN IPs only (a shared IP's default vhost is someone else's).
- No-DNS hits: `curl -sk --resolve <vhost>:443:<IP> https://<vhost>/` (SNI + Host) or a Host override (ffuf `-H`, wpscan `--vhost`); a Chrome walk (`07`) needs an operator-added hosts-file line, noted in MANIFEST, removed after.

## 8 · Visual triage [active capture → offline ML]
```bash
gowitness scan file -f live-hosts.txt --write-db --write-jsonl --write-csv --write-db-uri 'sqlite://gowitness.sqlite3' --screenshot-path ./screenshots --threads 6 --timeout 60 --delay 3 --driver chromedp
python3 -I eyeballer.py --weights bishop-fox-pretrained-v3.h5 predict ./screenshots/  # → results.html/.csv, offline
```
- gowitness v3: `scan …` subcommands, long flags only (v2 one-liners break); `--threads` is the cap (`--delay` = render wait); more: Cut.
- eyeballer: open **old-looking** (often most vulnerable), **login-page**, **webapp** first; ignore custom-404, drop parked. Drop CDN edges before capturing (each renders the same WAF page).
- aquatone, EyeWitness (default-credential **candidates**, never used): Cut.

## 9 · Host ranking & triage [passive, offline]
Score per COVERAGE-MODEL §4 (formula); hunt high scores first.
- `python3 -I ~/bb-system/tools/host_score.py host-signals.jsonl > host-scores.json` (JSON; `--selftest`; keys = formula terms + `host`, `tech[]` as bare RISKY_TECH tokens: `PHP:8.1`/`Next.js` → `php`/`nextjs`, else 0; weights in the script).
- One host = no-op. Pass depth by rank and confidence marks (one pass ≠ "clear"): `08` §8.
- Order by nrich/InternetDB CVEs and **business impact** first: money (pricing, checkout, subscriptions, wallet/payouts, data exports), user data, auth, admin (`host_score.py` has no money term: hand-boost, say why in MANIFEST). Boost: old-looking/login screenshots, non-CDN origins, alt-port admin/data services (Docker, K8s, etcd, Elastic, Redis, Mongo, Kibana, memcached, rsync; ports: Cut), internal-sounding names (`partner. vendor- portal. sso. internal- admin- staging- *-uat`), in-scope acquisitions/subsidiaries (`01` §7; older, less-hardened stacks), changed bundles.
- Group hosts by stack: `jq -r 'select(.tech)|.url as $u|.tech[]|(sub(":.*";"")|ascii_downcase)+"\t"+$u' httpx.jsonl | sort -u > tech-hosts.tsv; cut -f1 tech-hosts.tsv | uniq -c | sort -rn`.
- Five-minute kill signals: `09` gates.

## Decision gates & pitfalls
- Wildcard strip before httpx (else phantom hosts), CDN strip before port scans. `-t`/`-c`/`-threads` = concurrency; rate limiters: `httpx -rl/-rlm/-delay 200ms`, `naabu -rate`, `masscan --rate`, `nmap --max-rate` (port phase only), `nuclei -rl`, `ffuf -rate`, `dnsx -rl` (default `-1` = off: always set it).
- Flags drift (httpx keys/`-cff`, naabu output, hakip2host `-t`, gowitness v3, Censys CLIs, fofax): check `-h`.
- Version-only matches (nmap `vulners`, nuclei `http/cves/`, searchsploit) misfire both ways: distro back-ports (`Apache/2.4.41 (Ubuntu)`) make old banners false positives, hidden/faked banners false negatives. Confirm behaviour, not the banner.
- Clean negatives go to the coverage model; re-run only on new evidence (`08` §7).
- **Detection back-off.** Signals: 429/`Retry-After`/`X-RateLimit-Remaining: 0`, captcha/WAF pages, 403 drift on your IP, banner/timing shifts, names going NXDOMAIN, too-clean bait → halve concurrency, add 2–10 s jitter, switch module, pause. WAF block, IP-specific drift or target contact = **stop, ask the operator**; never rotate IP/UA/TLS (`httpx -tlsi`), solve challenges or push past blocks.

## Floor & rate caps
Active rows: operator-fired, in scope (`-deny`/`-ef`/`-exclude-cdn`), pinned UA, raw output saved. `execution/profiles/live.json` caps (`max_rps_global`, `max_global_concurrency`, `manual_low_volume`) **override** these: e.g. `max_rps_global=1` ⇒ `httpx -rl 1 -t 1`, `naabu -rate 1 -c 1`, `nuclei -rl 1 -c 1 -bs 1`, `ffuf -rate 1 -t 1`.
| Tool | Cap |
|---|---|
| httpx · httprobe | `-rl 150 -t 50` (screenshot/spec `-rl 50 -t 40`) · `-c 50` |
| naabu | `-rate 1000 -c 50` top-1000, `-rate 800` + `timeout 60m` full; per host ≈ rate ÷ hosts |
| masscan · rustscan | `--rate 100` (≤1000 on a large clipped range) · `-b 1500 --interval 50` + nmap `--max-rate 400` |
| nmap | `-T3 --max-rate 400 --scan-delay 50ms --max-retries 2 --host-timeout 30–45m --script-timeout 120s` |
| nuclei · tlsx | `-rl 50 -c 25 -ni $EX`, no broad auto-fire · `-c 50–100 -delay 100ms` |
| ffuf · gobuster vhost | `-t 20 -rate 40 -p 0.1-0.3 -maxtime 1800` · `-t 5 --delay 100ms` |
| gowitness · aquatone · EyeWitness | `--threads 6` · `-threads 5` · `--threads 5 --delay 2 --jitter 3` |
| whatweb · webanalyze · uncover · wpscan | `-a 3 --wait 1` · `-worker 8 -crawl 1` · `-rl 10` · `--throttle 500` |
| hakip2host · hakoriginfinder · wafw00f · curl/nc | `-t 5` chunked · ≤/24 per run · one host · serial |
- **Never:** NSE `dos`/`intrusive`/`brute`/`exploit`/`fuzzer`; nuclei default-login/creds-stuffing/token-spray templates; credential brute force (Brutespray, wpscan password attack, nikto auth plugins); found or default credentials; whole-ASN scans; shared OOB. PII (incl. user-dump output): one redacted record, then stop. Secrets: reported, never reused.

## Outputs to persist (`recon/<pass>-<date>/`, saved raw before reasoning)
Every `-o`/`-j`/`-je`/`-oA`/`-srd`/`--write-*` target above (`responses/`, `screenshots/`, engine and masscan downloads), plus `cdn-tags.jsonl` · `origin-candidates.md` (IP, source, confidence, ownership) · `host-{signals.jsonl,scores.json}` · eyeballer `results.csv` · `traffic-notes.md` (raw TLS/nc) · `MANIFEST.md` (runs, flags, counts, clean negatives). JSONL tool output, plain-text host/URL lists, so re-runs diff. [passive] HTML view: `xsltproc nmap-full.xml -o nmap-full.html` (verify flag).

## Sources
- RECON.md = `~/bb-system/methodology/RECON.md`: §1 Floor; P3/P8 vhost; P4 live probe; P5 ports/services; P6 engines, fingerprinting, visual triage; §12 dorks
- `~/.claude/skills/sec-88/references/web-recon-auth.md`: "Recon One-Liners", "WAF Bypass / Origin-IP Discovery", "Fingerprinting Checklist", "Big-Scope Orgs", "Shodan Dorks"
- `~/.claude/skills/web2-recon/SKILL.md`: 5-minute rule, port scanning, tech stack + bug-class map, toolchain fallback, takeover 404s
- `~/bb-system/methodology/cards/recon/{pentesting-methodology,reconnaissance-and-threat-intelligence-apis,external-recon-methodology}.md` (last: its 3bdo-fathi addendum) · `~/.claude/skills/osint-methodology/SKILL.md` §6.2, §6.4, §27 · `~/.claude/skills/bb-local-toolkit/SKILL.md` "PHASE 1: RECON", "Technology Fingerprinting" · `~/.claude/skills/offensive-osint/references/probes-and-wordlists.md` (P&W) §16.3, §16.16, §16.19
- `~/bb-system/methodology/COVERAGE-MODEL.md` §3–5 · `~/bb-system/tools/host_score.py` · `~/bb-system/methodology/TRIGGERS.md` (router only)
- BHM = `~/bb-system/skills/bb-hunt-methodology/references/` (raw: `~/bb-system/knowledge/3bdo-fathi/`): `01-bug-bounty-bootcamp.md` Parts 5, 21 · `02-owasp-wstg.md` Part 2 INFO-02/03/04/08/10, Part 3 CONF-01/05, "The Deep Infrastructure Architecture of Cloudflare" · `03-htb-web.md` Parts 3, 26, 27, 38 · `04-htb-services-apps-footprinting.md` Parts 4, 11, 25 · `08-osint-recon.md` Ch. 17, "Building an Advanced Reconnaissance & DNS Enumeration Framework"
- Checked 2026-12-15 (`-h`/man, Go source): httpx 1.12.0, naabu 2.6.1, dnsx 1.2.3, asnmap 1.2.0, cdncheck 1.3.2, mapcidr 1.1.97, tlsx 1.4.0, nuclei 3.8.0 (templates 10.5.1), nmap 7.94, masscan 1.3.2, ffuf 2.1.0-dev, wpscan 3.8.28, nc, openssl, curl.

## Cut for size — see source
Short names: see Sources.
- puredns/dnsx glossaries, wildcard strip: RECON.md P4 (see `02`).
- Per-tool flag glossaries (incl. cdncheck classes), naabu `-rev-ptr`, masscan/rustscan runs: RECON.md P4–P6 tool blocks, each tool's `-h`; `jfscan --nmap`: `09` Cut.
- Engine extras (Shodan stats/count/download/parse, censys CLI, uncover native + `-fofa`, ZoomEye/Quake, fofax, nrich, Netcraft, favUp/FavFreak/favirecon): RECON.md P6; dorks: RECON.md §12, sec-88 "Shodan Dorks"; enrichment APIs: `cards/recon/reconnaissance-and-threat-intelligence-apis.md`.
- aquatone/EyeWitness, gowitness v3 (subcommands, `report server`, `--save-content`), eyeballer setup: RECON.md P6. Detectability tiers: osint-methodology §6.2.
- Framework first probes (Laravel `/horizon` `/telescope`, WordPress user lists: one redacted record): bb-local-toolkit "Framework Quick Wins".
- Appliance paths: P&W §16.16; version files (Joomla `joomla.xml` `<version>`, Tomcat `/docs/`, ColdFusion `/CFIDE/administrator`): `tech-cms-apps`, `tech-java-jvm`, `tech-dotnet-iis`; BHM `04-htb-services-apps-footprinting.md` "HTB Labs Part 11".
- Cloudflare origin locks (Tunnel: no origin IP, log the dead end; AOP global cert/CF-range ACL prove only "via Cloudflare"), 0-RTT replay, WAF-before-cache: BHM `02-owasp-wstg.md` "The Deep Infrastructure Architecture of Cloudflare" (bypass = hunting: `waf-bypass`).
- Persona/UA/TLS/IP-rotation back-off ladder: osint-methodology §6.4. **NOT DONE — floor** (evasion).
- Port→risk table, vendor CVE notes, container/CI-CD/K8s probes, header audit: P&W §16.3–16.4, §16.16–16.19; TLS deep audit: `recon-stack.md` §28.4; CVE/EPSS/KEV ordering: osint-methodology §28.
