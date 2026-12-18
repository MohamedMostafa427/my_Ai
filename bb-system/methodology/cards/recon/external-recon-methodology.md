# External Recon Methodology

`generic-methodologies-and-resources/external-recon-methodology/README.md` · **recon** · [raw HackTricks page](../../../knowledge/raw/generic-methodologies-and-resources/external-recon-methodology/README.md)

> End-to-end external attack-surface mapping: company acquisitions -> ASNs/IP ranges -> domains -> subdomains -> IPs -> web servers -> cloud assets -> emails -> credential/secret leaks, each pivot looped recursively as new seeds appear.

## Fire when you see (fingerprints)
- Scope is "everything the company owns" and you must enumerate what that actually is
- Starting a brand-new target and need to build the full asset inventory before hunting
- Need to expand scope: find acquisitions, sibling orgs, forgotten domains, and legacy/takeover-able infrastructure
- Need CloudFlare-origin bypass candidates via historical IPs
- Need to correlate seemingly unrelated hosts to the same org (favicon, trackers, TLS org, DMARC, copyright string)


## Detection
- 1. Acquisitions: find companies owned by the main company (Crunchbase 'acquisitions', Wikipedia, SEC/EDGAR, investor relations, Companies House, OpenCorporates, GLEIF LEI) -> yields in-scope companies
- 2. ASNs: find each company's ASN -> IP ranges, via bgp.he.net / ipinfo.io / regional RIRs (AFRINIC/ARIN/APNIC/LACNIC/RIPE), amass intel, BBOT auto-ASN summary, ASNLookup
- 3. Vuln-scan in-scope hosts (Nessus/OpenVAS/Nuclei) + port scan (Shodan/Censys/ZoomEye) if allowed; brutespray default creds
- 4. Domains: find main domains per company then expand via Reverse DNS, Reverse Whois loop, Trackers, Favicon hash, Copyright string, CRT time correlation, Certificate Transparency, DMARC, Passive DNS, Shodan org/ssl filters
- 5. Subdomains: DNS records + zone transfer, OSINT passive sources, DNS brute-force, second-round permutation brute-force, VHost discovery, CORS brute-force, bucket brute-force, CT-log monitoring
- 6. IPs: recollect all IPs from ranges + DNS; find historical IPs (SecurityTrails) for CloudFlare bypass; port-scan non-CDN IPs
- 7. Web servers: httprobe/fprobe/httpx to find live web, then screenshot everything (EyeWitness/Aquatone/gowitness) and triage with eyeballer
- 8. Public cloud assets: keyword list + bucket wordlists -> permutations -> cloud_enum/S3Scanner/cloudlist
- 9. Emails: theHarvester/hunter.io/snov.io/minelead; 10. Credential leaks: leak-lookup/dehashed; 11. Secret leaks: GitHub (Leakos+gitleaks, dorks), pastes (Pastos), Google dorks (Gorks)
- 12. Public code vuln analysis (Snyk, code-review tools); loop every pivot on each newly discovered domain/org identifier


## Exploitation
- Acquisition discovery -> feed sibling companies back into ASN/whois pivots
- amass intel -org tesla ; amass intel -asn 8911,50313,394161 ; amass intel -d tesla.com -whois
- BBOT subdomain-enum auto-aggregates ASNs: bbot -t tesla.com -f subdomain-enum
- Reverse whois loop: pivot on org name/email/phone/address to find more registries (ip.thc.org, viewdns, reversewhois.io, whoxy, DomLink)
- Tracker correlation: same Google Analytics/Adsense ID across sites = same team (Udon, BuiltWith, Publicwww, SpyOnWeb, StackScan)
- Favicon hash pivot: MMH3 over base64-encoded favicon bytes -> Shodan http.favicon.hash / FOFA icon_hash; treat as indicator not proof, validate with title/body-hash/TLS SANs/ports; probe manifest/apple-touch-icon/browserconfig.xml beyond /favicon.ico
- TLS pivot: read org name from main site cert then shodan ssl:"Tesla Motors" / sslsearch; shodan org:"Tesla, Inc."
- CRT time correlation: certbot cron renews all certs together -> timestamp/CT-log-position correlation reveals related domains (crt.sh, certspotter, censys, chaos)
- DMARC pivot: dmarc.live / dmarc-subdomains find domains sharing DMARC record; copyright/uniq-string: shodan http.html:"Copyright string"
- Subdomain OSINT at scale via crt.sh, rapiddns, anubisdb, gau --subs, SubDomainizer/subscraper JS scraping, chaos (free BB subdomains)
- DNS brute-force with resolvers + permutation second round (dnsgen/goaltdns/gotator/altdns/dmut/alterx, smart: regulator/subzuf)
- VHost brute-force on an IP hosting multiple sites -> reach internal/hidden endpoints; CORS brute-force via Origin header reflection to discover subdomains
- Historical-IP -> CloudFlare origin bypass; subdomain/domain takeover on dangling records; passive takeover of reassigned cloud IPs (authorized scope only)
- Secret leaks: Leakos downloads all org+dev public repos and runs gitleaks; also runs gitleaks over provided web URLs; Pastos searches 80+ paste sites; Gorks runs Google-hacking-DB dorks


## Payloads
```
amass intel -org tesla
amass intel -asn 8911,50313,394161
amass intel -d tesla.com -whois
bbot -t tesla.com -f subdomain-enum
bbot -t tesla.com -f subdomain-enum -m naabu gowitness -n my_scan -o .
dnsrecon -r 157.240.221.35/24 -n 1.1.1.1
dnsrecon -a -d tesla.com
shodan search org:"Target" http.favicon.hash:116323821 --fields ip_str,port --separator " " | awk '{print $1":"$2}'
httpx -l targets.txt -favicon
shodan search http.html:"Copyright string"
ssl:"Tesla Motors"  (shodan filter)
org:"Tesla, Inc."  (shodan filter)
curl https://ip.thc.org/tesla.com
curl https://anubisdb.com/anubis/subdomains/tesla.com | jq -r ".[]"
curl -s "https://rapiddns.io/subdomain/tesla.com?full=1" | grep -oE "[\.a-zA-Z0-9-]+\.tesla.com" | sort -u
curl -s "https://crt.sh/?q=%25.tesla.com" | grep -oE "[\.a-zA-Z0-9-]+\.tesla.com" | sort -u
gau --subs tesla.com | cut -d "/" -f 3 | sort -u
subfinder -d tesla.com -silent
amass enum -d tesla.com | grep tesla.com
assetfinder --subs-only tesla.com
theHarvester -d tesla.com -b "anubis,baidu,bing,binaryedge,censys,certspotter,crtsh,dnsdumpster,duckduckgo,fullhunt,github-code,google,hackertarget,hunter,intelx,otx,rapiddns,securityTrails,sublist3r,threatcrowd,urlscan,virustotal,zoomeye"
sed 's/$/.domain.com/' subdomains.txt > bf-subdomains.txt ; ./massdns -r resolvers.txt -w /tmp/results.txt bf-subdomains.txt
shuffledns -d example.com -list example-subdomains.txt -r resolvers.txt
puredns bruteforce all.txt domain.com
cat subdomains.txt | dnsgen -
echo www | subzuf facebook.com
python3 main.py adobe.com adobe adobe.rules (regulator)
ffuf -u http://10.10.10.10 -H "Host: FUZZ.example.com" -w /opt/SecLists/Discovery/DNS/subdomains-top1million-20000.txt -ac
gobuster vhost -u https://mysite.com -t 50 -w subdomains.txt
ffuf -w subdomains-top1million-5000.txt -u http://10.10.10.208 -H 'Origin: http://FUZZ.crossfit.htb' -mr "Access-Control-Allow-Origin" -ignore-body
cat /tmp/domains.txt | httprobe -p http:8080 -p https:8443
curl -H "Authorization: Bearer $TOKEN" -H "X-Tenant-Id: $WORKSPACE" "https://api.stackscan.com/v1/tech-lookup/domains/lookup?domain=tesla.com"
```


## Tools
- Crunchbase
- Wikipedia
- SEC/EDGAR
- Companies House
- OpenCorporates
- GLEIF LEI
- bgp.he.net
- ipinfo.io
- AFRINIC
- ARIN
- APNIC
- LACNIC
- RIPE NCC
- amass
- BBOT
- ASNLookup
- Nessus
- OpenVAS
- Nuclei
- Shodan
- Censys
- ZoomEye
- brutespray
- dnsrecon
- SecurityTrails
- massdns
- dnsx
- ip.thc.org
- viewdns.info
- reversewhois.io
- whoxy
- reversewhois.domaintools.com
- whoisxmlapi
- domainiq
- whoisfreaks
- DomLink
- Udon
- BuiltWith
- Publicwww
- SpyOnWeb
- StackScan
- favihash.py
- mmh3
- httpx
- FOFA
- Nuclei favicon rules
- crt.sh
- sslmate certspotter
- censys search
- chaos / chaos-client
- dmarc.live
- dmarc-subdomains
- dmarcian
- sslsearch
- assetfinder
- DomainTools / DNSDB
- subfinder
- findomain
- OneForAll
- Sudomy
- vita
- theHarvester
- AnubisDB
- RapidDNS
- gau
- SubDomainizer
- subscraper
- censys-subdomain-finder
- DomainTrail.py
- chaospy
- public-bugbounty-programs
- dnsvalidator
- trickest resolvers
- gobuster
- shuffledns
- puredns
- aiodnsbrute
- dnsgen
- goaltdns
- gotator
- altdns
- dmut
- alterx
- regulator
- subzuf
- Trickest workflows
- HostHunter
- ffuf
- wfuzz
- vhostbrute
- VHostScan
- hakip2host
- NetAPI
- sublert
- masscan
- httprobe
- fprobe
- EyeWitness
- HttpScreenshot
- Aquatone
- Gowitness
- webscreenshot
- eyeballer
- cloud_enum
- CloudScraper
- cloudlist
- S3Scanner
- AWSBucketDump wordlist
- hunter.io
- snov.io
- minelead.io
- leak-lookup
- dehashed
- Leakos
- gitleaks
- Pastos
- google-hacking-database
- Gorks
- Snyk
- reNgine
- Osmedeus
- reconftw
- EchoPwn
- nmap


## Notes
- Every pivot is recursive: each new domain/org-name/email/favicon/cert re-seeds acquisitions, reverse-whois, passive-DNS, and favicon matching
- Watch the CloudFlare caveat: a domain may be hosted on an IP not owned by the client -> out of scope
- Favicon/tracker matches are leads, not proof -> validate with TLS SANs, body hash, headers, ports (honeypot/shared-icon risk)
- StackScan asset pivoting (any served asset path, not just tracker IDs) is a newer estate-correlation vector relevant to this engagement's self-hosted bundle-name correlation


## Related
- generic-methodologies-and-resources/external-recon-methodology/github-leaked-secrets.md
- generic-methodologies-and-resources/external-recon-methodology/wide-source-code-search.md
- reconnaissance-and-threat-intelligence-apis.md
- pentesting-methodology.md


## Added from 3bdo-fathi archive (2026-12-15)

> Paraphrased study notes from https://3bdo-fathi.github.io (summaries of Bug Bounty Bootcamp, OWASP WSTG, HTB Academy, eCPPT and others). Leads for hypotheses, never evidence. Full source notes: skill `bb-hunt-methodology` → `references/`; mirror: `knowledge/3bdo-fathi/`.

*bug-bounty-bootcamp-part-5-web-hacking-reconnaissance*
- Before enumerating, profile the company: acquisitions/subsidiaries (in parent scope but less hardened), revenue-adjacent features (payments, subscriptions), and stack from job posts, eng blogs, GitHub.
- Pipe every enumerator through `anew` (e.g. `subfinder -d x -all -silent | anew subs.txt`) so reruns print only net-new hosts/URLs — cheap continuous-monitoring diff.
- Mine the URL corpus: `gf redirect|ssrf|xss` for candidate params and `unfurl keys | sort -u` for every param name seen; feed into targeted tests.
- Hidden-param discovery with Arjun / x8 / ParamSpider using SecLists burp-parameter-names; hidden params are frequent IDOR/SSRF/injection sources.
- JS bundle grep: api_key, apikey, authorization, s3.amazonaws.com, firebaseio.com, .internal/.corp hosts, full URL paths; run `trufflehog filesystem ./jsdump --only-verified` on downloaded JS.
- Backup/config content discovery: ffuf with extensions .bak .old .zip .sql .env; `-mc all -fc 404` plus raft-medium-directories as the baseline list.

*htb-academy-part-13-attacking-enterprise-networks*
- vhost brute with ffuf: -w namelist.txt:FUZZ -H 'Host: FUZZ.<domain>' -fs <default-page size>; add each hit to /etc/hosts before browsing it.
- Try `dig axfr <domain> @<ns>` early; zone transfers expose hidden internal hosts and odd TXT records.
- After a full-port nmap -A -oA, count service-name column of the .gnmap (awk -F/ '{print $7}' | sort | uniq -c) to surface non-standard banners quickly.

*osint-techniques-chapter-3*
- Dork exposed files off-www: site:T -site:www.T filetype:log OR filetype:env; ext:env|yml "DB_PASSWORD"; ext:sql "INSERT INTO"; inurl:wp-config.php.bak -> live 200 on in-scope host = finding
- Dork staging/subdomains: site:*.T -site:www.T -site:T and site:T inurl:staging|dev|test|beta; re-run the same dorks on Bing/Yandex/Baidu (they keep pages Google de-indexed)
- Bing ip:<addr> lists every indexed hostname on that IP -> co-hosted vhosts once an origin/shared IP is known; also site:blob.core.windows.net / site:sharepoint.com "<org>" for public shares
- Wayback CDX: curl 'http://web.archive.org/cdx/search/cdx?url=*.T/*&output=json&collapse=urlkey&fl=original,statuscode,mimetype' -> grep pdf|docx|xlsx|env|sql|bak|log|conf -> re-request live
- If an archived sensitive URL is now 404, fetch web.archive.org/web/<ts>id_/<url> for raw content; a still-valid secret in it is reportable (prove reachable, never reuse)

*osint-techniques-chapter-16*
- dig T TXT +short: verification tokens (google-site-verification, atlassian-domain-verification, docusign=, adobe-id-verification, MS=) = SaaS tenant inventory -> look for <org>.atlassian.net etc.
- SPF include:/ip4:/ip6: in TXT -> third-party senders and owned netblocks; cross-check ip4 blocks against program scope before any probing
- Watch new certs live (Certstream / CT monitors): staging hosts appear in CT the day they get a cert, typically before hardening -> probe those first

*osint-techniques-chapter-6*
- Stack fingerprint from job ads: site:linkedin.com/jobs/ "<Org>" ("Okta" OR "Jenkins" OR "Fortinet" OR "AWS") -> expected IdP/CI/VPN/cloud -> which tech triggers to hunt on in-scope hosts (lead only)

*osint-techniques-chapter-7*
- Community leak sweep: api.pullpush.io/reddit/search/comment/?q=<T domain> (also StackOverflow/Discord dev servers) -> staff help posts leaking internal hostnames, configs, stack traces

*osint-techniques-chapter-13*
- Doc-metadata harvest: dork site:T filetype:pdf|docx|xlsx (+CDX) -> download to sandbox -> exiftool -csv -r -Author -Creator -Producer -LastModifiedBy -Company -> usernames, UNC paths, software versions
- Office XML: unzip -p f.docx docProps/core.xml|app.xml and word/_rels -> lastModifiedBy, Company, template paths naming internal SharePoint/UNC hosts; FOCA/Metagoofil automate the harvest

*osint-techniques-chapter-18*
- Subsidiaries: latest 10-K Exhibit 21 on SEC EDGAR is the authoritative subsidiary list -> seed reverse-whois, ssl:"<Sub>" and CT org searches; in scope only if the program says so

*osint-techniques-chapter-22*
- Recon-ng v5 workspace (SQLite tables domains/hosts/netblocks/contacts) chains certificate_transparency -> hosts-hosts/resolve -> shodan_hostname and exports CSV/HTML: one deduped store per engagement

*building-recon-dns-enumeration-framework*
- Wildcard gate before brute/permutation: dig +short $(openssl rand -hex 6).T for 2-3 labels; if they resolve, drop names that only hit the wildcard IP/CNAME (or let puredns/shuffledns filter)
- Query CAA (allowed CAs), SRV (_autodiscover._tcp, _sip._tls, _ldap._tcp, _xmpp-server._tcp) and SOA too: SRV surfaces service hosts that HTTP-only recon misses
- Resolver diff: dig +short @1.1.1.1 / @8.8.8.8 / @9.9.9.9 T -> divergent answers = GeoDNS/split-horizon/stale records; each distinct IP is a separate origin candidate
- httpx -l subs -tech-detect -title -status-code -server -ip -cdn -follow-redirects -> split CDN-fronted vs direct-IP hosts; ffuf -mc incl. 401,403,405,500 keeps protected/verb-gated routes
