# 01 · Scope intake, org / ASN / IP-space & brand-estate recon

Tags: **[passive]** = desk/offline work, third-party data (registries, CT, scan DBs, APIs), single resolver lookups; no packet to target-owned infra. **[active]** = packets to target hosts/NS/IPs (TLS grab, AXFR, `+trace`, HTTP), or bulk resolver sweeps whose volume lands on target NS (e.g. PTR sweep of an owned netblock).

## When to use
- Engagement start, or scope reads "everything the company owns": map the owned estate (legal org(s), ASNs, CIDRs, apex + sibling domains, cert pivots) before subdomain work.
- New estate evidence: an acquisition, a sibling TLD in JS, a new cert Subject-O, a registrant email.
- Feeds `02` (apexes) and `03` (clipped owned IPs). Prereqs (pdtm, resolvers, keys incl. `PDCP_API_KEY`): `02` §0, `09` §0.

## 0 · Scope intake [passive]
1. Read the program page + engagement `scope.md`/`live.json`: in-scope assets, wildcards, CIDRs, **out-of-scope list** (common trap), safe harbor, accepted impact types, holds/DO-NOT-TEST (engagement-memory rule: SKILL.md Recon Doctrine).
2. Write `in_scope.txt` (apexes/wildcards), `in_scope_cidrs.txt`, `out_of_scope.txt` (names), `out_of_scope_cidrs.txt` (IPs/CIDRs only; mapcidr aborts on a hostname), `out_of_scope_vulns.txt` (excluded classes, e.g. self-XSS, clickjacking, missing headers/best practice, DoS, library CVE without a working exploit, unproven scanner output: leads only in those classes: logged, not staged). Scope is locked at launch: nothing harvested (SAN, CNAME, PTR, reverse-WHOIS hit, JS reference) widens it; those are leads for a scope question to the program, never probe targets.
3. HackerOne programs: pull the structured scope.
```bash
curl -s https://hackerone.com/graphql -H "Content-Type: application/json" -d '{"query":"query { team(handle: \"PROGRAM_HANDLE\") { name url policy_scopes(archived: false) { edges { node { asset_type asset_identifier eligible_for_bounty instruction } } } } }"}' | jq '.data.team.policy_scopes.edges[].node'
```
4. Scale + budget (per-size tactics: osint-methodology §10.1; hours: §7.6): seed ≈30 min, expansion 1-2 / 2-4 / 4-8 h (small/medium/large); conglomerate → brands/subsidiaries first (**scope pruning matters most**). Abort after seed if scope is wrong (e.g. subsidiary of an unrelated corp), after expansion if no public webapps/services, anytime on detection signs (Floor).

## 1 · Seed identity: WHOIS, RDAP, DNS records
**WHOIS [passive]**
```bash
whois -H example.com
whois -h whois.radb.net -- '-i origin AS13335' | grep -Eo 'route6?:[[:space:]]*[0-9a-f:.]+/[0-9]+' | awk '{print $2}' | sort -u
whois -h whois.cymru.com ' -v 8.8.8.8'
whois -h whois.arin.net 'n 8.8.8.0'
```
- `-H` hides legal boilerplate. Cymru needs the leading space; single-query mode has `-v` only (no `-f`). ARIN `'n <net>'`/`'a <addr>'` → OrgId + NetRange + CIDR; the RIR OrgId is a strong org pivot (→ `asnmap -org`/`amass intel -org`).
- Registrant is usually GDPR-redacted (non-EU often not). Pivot on org name, NS, ASN route objects, registrar (account pivot), created/expiry dates (bulk same-day registrations suggest one owner); web fallback, status flags, abuse contact: probes-and-wordlists §16.21.

**RDAP (structured WHOIS, for redacted/unparseable port-43 text) [passive]**
```bash
curl -s 'https://rdap.org/domain/example.com' | jq '{ldhName,status,entities:[.entities[]?|{roles,vcard:.vcardArray}],nameservers:[.nameservers[]?.ldhName]}'
curl -s 'https://rdap.org/ip/8.8.8.8' | jq '{handle,startAddress,endAddress,name,type,cidr0_cidrs}'
curl -s 'https://rdap.org/autnum/13335' | jq '{handle,name,status,entities:[.entities[]?.handle]}'
```
- `autnum` takes the **bare** ASN (no `AS`). For precision use the RIR base + `ip/`·`autnum/`·`entity/`: `rdap.arin.net/registry/`, `rdap.db.ripe.net/`, `rdap.apnic.net/`, `rdap.lacnic.net/rdap/`, `rdap.afrinic.net/rdap/`. `entities[].roles` + `vcardArray` carry the org pivot.

**DNS records (resolver lookups [passive]; `+trace` and AXFR hit target NS [active])**
```bash
for t in A AAAA MX NS SOA TXT CAA; do dig +noall +answer example.com $t; done  # dig: one type per name
dig +short A autodiscover.example.com; for s in _autodiscover._tcp _sip._tls _ldap._tcp _xmpp-server._tcp; do dig +short SRV "$s.example.com"; done
dig +noall +answer -x 8.8.8.8
dig +trace +nodnssec example.com  # [active] ends at the target NS
nslookup -debug -type=ANY example.com 1.1.1.1
```
- `ANY` is often refused (RFC 8482 HINFO): empty ≠ no records. `+tcp` for large answers; `nslookup` only on minimal/Windows hosts. AXFR over every NS: `02` §2.
- **TXT = SaaS tenancy map** (each = own surface, creds, MFA): `google-site-verification`, `MS=`/`mscid=` (M365), `atlassian-`, `slack-`, `zscaler-verification-`, `cloudflare-verify=`, `stripe-verification=` (Stripe) (rest: probes-and-wordlists §16.22). **SPF** `include:` names mail/SaaS tenants (`_spf.google.com`, `spf.protection.outlook.com`, `sendgrid.net`, `servers.mcsv.net` = Mailchimp; rest: §16.14); `ip4:` = org netblocks (`dnsrecon -s`). DMARC `rua`/`ruf` → report vendors, mailboxes.
- **SRV** sits under `_service._proto` labels (bare apex `SRV` = nothing): Exchange autodiscover, SIP, AD LDAP (internal names), XMPP hosts that HTTP-only recon misses; list form `dnsx -srv -resp -rl 10`, longer label list dnsrecon `-t srv` (`02` §2). Leads only (§0).
- **SOA**: mname/contact pivot; a `YYYYMMDDNN` serial dates the last edit; a pattern shared across zones correlates ownership. **CAA** absent = any CA may issue. **Mail**: MX `aspmx.l.google.com`/`*.googlemail.com` = Google Workspace; `autodiscover.<d>` in Microsoft ranges (`40.96.0.0/13`, `52.96.0.0/14`, `40.104.0.0/15`, `13.107.0.0/16`; full list: Microsoft O365 IP-range page) = M365 even behind Mimecast/Proofpoint MX.

## 2 · Reverse-WHOIS & historical-WHOIS loop [passive]
Highest-value apex-expansion loop: domain → `history=` → pre-privacy registrant email/company → `reverse=whois` → new apexes → CT-mine each → repeat.
```bash
W='https://api.whoxy.com/?key='"$WHOXY_KEY"
curl -s "$W&reverse=whois&company=Example+Corporation" | jq -r '.search_result[].domain_name' | sort -u  # or email= / name= / keyword=
curl -s "$W&whois=example.com"; curl -s "$W&history=example.com"; curl -s "$W&account=balance"
amass intel -d example.com -whois -o intel_rwhois.txt  # list of roots: -df roots.txt
metabigor related example.com --sources crt,whois,analytics -f json -o related.json -c 10 -t 40
```
- whoxy: param `key` (not `api_key`); one case-sensitive selector per request; ≤100 results/call; paginate `&search_after=<cursor>` until empty (`page=`, `mode=mini/micro/domains` EOL); `format=xml` optional.
- Alternatives: viewdns.info, reversewhois.io, DomLink, ip.thc.org (`curl ip.thc.org/<d>`), whoisxmlapi, domainiq, whoisfreaks; paid/historical (DomainTools API, WhoisXML, SecurityTrails, whoisology): probes-and-wordlists §16.21.
- amass `intel` is **v4 only**: `go install -v github.com/owasp-amass/amass/v4/...@v4.2.0` (`@master` = v5, no `intel`); `-config <yaml>` API keys widen coverage.
- Clean pivots: company names, the client's corporate/role addresses. A private person's name/personal mailbox lists unrelated holdings: keep only rule-of-three client-attributable hits, record nothing else (third-party PII). A hit is a **lead**: corroborate it (§10).

## 3 · Org → ASN → CIDR [passive]
```bash
asnmap -a AS13335 -i 8.8.8.8 -d example.com -org GOOGLE -v6 -json -o asn.json -silent
asnmap -f seeds.txt -json -silent -t 10
amass intel -org 'Example Corporation' -o intel_org.txt
echo 'Example Corporation' | metabigor net --org --detail -o net_org.txt  # --asn AS / --live: RECON.md P1 metabigor
curl -s 'https://api.bgpview.io/asn/13335/prefixes' | jq -r '.data.ipv4_prefixes[].prefix'
echo -e "begin\nverbose\n8.8.8.8\n1.1.1.1\nend" | nc whois.cymru.com 43
curl -sk "https://stat.ripe.net/data/network-info/data.json?resource=8.8.8.8" | jq '.data'
ipinfo asn AS13335 --json; ipinfo bulk ips.txt --json -o enriched.json; ipinfo summarize ips.txt
```
- `asnmap -org` emits CIDRs directly; its (and `amass intel -org`'s) org-name matching is **fuzzy, over-claims** look-alike companies. Needs `PDCP_API_KEY` (`-auth`); `-t` = concurrent lookups (default 10).
- Confirm every ASN/CIDR on **bgp.he.net** (browser-only, CF-challenges scrapers: open manually; `/AS<n>` Prefixes v4/v6 + Peers tab → sibling ASNs; search/net/ip/dns URL forms: RECON.md P1 `bgp.he.net`) or RADb whois / `rdap.org/autnum/`.
- Rates: bgpview ≈1 req/min/IP (no bulk); RIPEstat ≈1 req/s; bgp.tools needs a generic UA; >50 IPs → **Cymru bulk**; IPinfo Lite 50k/month. PeeringDB is IX data, not IP→ASN.
- metabigor: `-f json` (`--json` removed); `related --sources analytics` adds shared GA/GTM IDs; `metabigor update` for the offline DB; no `netd` (use `net --live`).
- Big scope: BBOT `subdomain-enum` also summarises ASNs (passive-pinned run: `02` §1); ASNLookup also maps org→ASN.

## 4 · Normalize & hard-clip to scope [passive: offline, zero traffic]
```bash
mapcidr -cl mixed.txt -aggregate -silent -o aggregated.txt
test -s in_scope_cidrs.txt && mapcidr -cl all.txt -fi out_of_scope_cidrs.txt -silent | mapcidr -mi in_scope_cidrs.txt -silent > clipped_ips.txt
```
- Input flag `-cl` (`-il` only in README examples); stdin works. `-aa` approximates sparse sets to /24s; `-si` shuffles to spread load; `-count` prints one total; `-skip-base -skip-broadcast` drop .0/.255 on expansion, `-sbh 256` slices (forms + `-f4`/`-f6`: `03` §0).
- **Clip semantics (v1.1.97 source):** `-mi`+`-fi` in one call abort: chain two calls. `-fi` subtracts in every mode; entries must be IPs/CIDRs (a hostname aborts) and the file must exist. `-mi` expands its CIDRs into an exact-IP allowlist: output = IPs, slow on /16-scale lists, ignored with `-a/-aa/-count/-si/-s/-sr/-sbh/-sbc`, and **passes everything when its list is empty** (hence `test -s`). Clip first, aggregate after.
- CDN/cloud IPs behind in-scope names are often **not client-owned**: check with `dnsx -asn`, `ipinfo summarize`, `cdncheck` (`03` §0) or keyless `whois <ip> | grep -E 'CIDR|Organization'`; defer CDN ranges unless origin discovery is authorized.

## 5 · CIDR → identity recovery
```bash
mapcidr -cl ranges.txt -silent | dnsx -ptr -resp-only -asn -j -o ptr.jsonl -silent -rl 150  # [active] bulk PTR lands on the netblock's reverse NS
prips 203.0.113.0/22 | zdns PTR  # [active] no rate flag: prefer dnsx -rl (zdns --threads: unverified flag)
tlsx -l hosts_or_ips.txt -p 443,8443 -sa -san -cn -so -dns -j -o tls.jsonl -c 150 -delay 50ms -retry 2 -timeout 5 -silent  # [active]; jq: One-shot (§10)
dnsrecon -r 1.2.3.0/24 -n 1.1.1.1 --threads 30 --lifetime 5 -j dr_rvl.json  # [active] reverse sweep
amass intel -asn 13335,14618 -ip -r 1.1.1.1,8.8.8.8 -config amass.yaml -o intel_asn.txt  # [passive] ASN → root domains; -cidr/-addr take ranges
```
- tlsx: `-san -cn -so` turn bare IPs into org-attributed names and sibling apexes; `-sa` scans every resolved IP of a hostname. Large lists: no `-ve`/`-ce` (per-host enumeration handshakes) or `-jarm` (10 pooled handshakes/target, `-delay` ignored; tlsx warns); `-ja3`/`-ja3s` force ztls. Fields: `subject_org[]`, `subject_an[]`, `subject_cn`; with `-j`, `-dns` adds deduped `domains[]`.
- amass `-active` adds TLS grabs + AXFR [active], no rate flag: only after the passive pass (caps: Floor).
- dnsrecon [active]: add `-w` (reverse-resolves WHOIS netblocks) and `-s` (expands SPF IPv4 ranges) to the std pass (`02` §2; RECON.md P1 `dnsrecon`): org-IP pivots. `-a` = AXFR; no `caa` type, no `--shodan`; `--threads` = concurrency, not QPS. Install from apt or darkoperator git (PyPI 0.10.1 is stale).
- PTR of a third-party IP naming the client (`customer-acme.hostingprovider.net`) → adjacent infra at that provider.
- IPv6: no brute sweeps; use AAAA of known subdomains + the client's allocated prefixes. Port/banner sweeps of owned ranges (masscan): `03` §3.

**Scan-engine pivots (query their DB, not the target) [passive]**
```bash
curl -s https://internetdb.shodan.io/8.8.8.8 | jq .  # free, keyless: zero-cost first pass
censys search --index-type certificates 'parsed.subject.organization:"Example Corporation"' -o certs.json
netlas search -d whois-domain 'administrative_email:*@example.com' -f json  # or -d whois-ip 'net.org:*Example*'
```
- Shodan `org:"<Org>"`, `asn:`, `net:`, `ssl.cert.subject.O:` (`--fields` form: `03` §4). Censys: `--index-type certificates` (not `certs`); `parsed.names:<d>` = SAN pivot; legacy API may need Platform/`cencli`: verify your key. Netlas: `count` before `download`; `search` paginates with `-p` (no `-c`). Censys hosts-index org/ASN forms, netlas cert/domain datasets: RECON.md P1. Also FOFA, ZoomEye, Onyphe, Netcraft, ssl:"Org"/sslsearch; dorks: `03` §4, RECON.md §12.

## 6 · Certificate footprint (CT) [passive]
```bash
curl -s 'https://crt.sh/?q=%25.example.com&output=json&exclude=expired&deduplicate=Y' | jq -r '.[] | (.name_value, .common_name)' | tr 'A-Z' 'a-z' | sed 's/^\*\.//' | grep -E '\.example\.com$' | sort -u
curl -s 'https://crt.sh/?q=Example+Corporation&output=json' | jq -r '.[].name_value' | sort -u
metabigor cert example.com --clean --detail
```
- Free-text `q=<org>` is a reliable org pivot (`?O=` unofficial). `name_value` holds multiple SANs; `jq -r` splits them. metabigor `cert`: `--clean` strips `*.`, `--wildcard` keeps only wildcards.
- Stalls (drop `exclude=expired`), row caps, fallbacks (psql `certwatch`, certspotter, Censys, CertStream), the bounded `tlsx -ctl` firehose and "CT names are historical: resolve before calling one live": `08` §3, `02` §1.
- **CRT time correlation**: certbot crons renew all certs together, so shared issuance times or CT positions reveal related domains (crt.sh, certspotter, censys, chaos).

## 7 · Estate-correlation pivots (sibling brands, acquisitions) [passive unless noted]
- **Acquisitions / subsidiaries**: Crunchbase, Wikipedia, investor relations, Companies House, GLEIF LEI; feed each back into §2-3. Acquired/divested brands often keep stale DNS (prime takeover ground: `02` §8; claim a takeover only with program permission).
- **Corporate registries**: US-listed parent → latest 10-K **Exhibit 21** (authoritative subsidiary list): EDGAR full-text search `"Example Corporation" "Exhibit 21"` or `"List of Subsidiaries"` → EX-21 (SEC fair access: own contact in the UA, never the client's; ≤10 req/s, verify). OpenCorporates (token, verify params): entity names, jurisdictions; officer/director records = people data, never pulled. Each name → §2 `company=`, §6 `q=`, `ssl:"<name>"` → §8; in scope only if the program lists it.
```bash
curl -s "https://api.opencorporates.com/v0.4/companies/search?q=Example+Corporation&api_token=$OC_TOKEN" | jq -r '.results.companies[].company|[.name,.jurisdiction_code,.incorporation_date,.current_status]|@tsv'
```
- **Apex history** (Wayback CDX, syntax `04` §1): `curl -s 'https://web.archive.org/cdx/search/cdx?url=example.com&fl=timestamp,original,statuscode&filter=statuscode:3..&collapse=digest&limit=50'`; open the 3xx and oldest snapshots (`web.archive.org/web/<ts>/<url>`) → former names, redirect targets (an earlier TLD) → §8 gate.
- **Shared tracker IDs** (GA/GTM/AdSense) = same team: `metabigor related --sources analytics`, BuiltWith, SpyOnWeb, Publicwww, Udon, StackScan (any served asset path, not just tracker IDs).
- **Shared infra**: reverse-IP/NS (SecurityTrails; Bing `ip:<addr>`, `06` §6) lists co-hosted domains; meaningful on dedicated IPs/vanity NS, noise on CDN/shared hosting.
- **Favicon mmh3** (hashing, extra icons, `httpx -favicon` [active]: `03` §5; or favihash.py) → Shodan `http.favicon.hash:`, FOFA `icon_hash`, Censys `services.http.response.favicons.hashes:`; Shodan `http.html:"<copyright string>"` too (RECON.md §12). Single-quote every Shodan/Censys query: the shell strips bare inner `"…"` (silently different search).
- **TLS org**: main-cert Subject-O → `ssl:"<Org>"`/`org:"<Org>"`. **DMARC**: dmarc.live, dmarc-subdomains find domains sharing a DMARC record.
- **Sibling TLDs / brand domains in JS** [passive, bundles harvested in `04`]: `grep -ohE '[a-z0-9.-]+\.(io|app|one|dev|test|cloud|ai|co)\b'` (`\b` keeps `.co` out of `.com`); brand stem on any TLD: `grep -ohiE '[a-z0-9.-]*BRAND[a-z0-9-]*\.[a-z]{2,}(\.[a-z]{2})?'` (`BRAND-cdn.net`); dork `site:*example.*` (`06` §6). Gate every hit through §8.
- Favicon, tracker and JARM matches are **indicators, not proof** (shared icons, honeypots): validate with TLS SANs, body hash, headers, ports.

## 8 · TLD / ccTLD brand-estate sweep + ownership gate
Same name ≠ same owner: `acme.us` is frequently a stranger; crawling or scanning it is unauthorized access.
```bash
# 1) GENERATE [passive, string work]
BRAND=acme
curl -s https://data.iana.org/TLD/tlds-alpha-by-domain.txt | grep -v '^#' | tr 'A-Z' 'a-z' > tlds.txt
curl -s https://publicsuffix.org/list/public_suffix_list.dat | sed '/===BEGIN PRIVATE DOMAINS===/q' | grep -vE '^(//|$|\*|!)' > suffixes.txt
while read -r sfx; do printf '%s.%s\n' "$BRAND" "$sfx"; done < <(cat tlds.txt suffixes.txt | sort -u) > tld_candidates.txt  # dnstwist/tldfinder TLD modes: RECON.md P1 TLD sweep
# 2) RESOLVE [passive, resolver traffic, rate-capped]
dnsx -l tld_candidates.txt -a -nc -silent -rl 150 | anew tld_live.txt
# 3) OWNERSHIP GATE [passive first]
while read -r d _; do
  rdap=$(curl -s "https://rdap.org/domain/$d" | jq -r '[.entities[]?.vcardArray[1][]?|select(.[0]=="org")|.[3]]|first // "-"' 2>/dev/null)
  cn=$(curl -s "https://crt.sh/?q=$d&output=json" | jq -r '[.[].common_name,.[].name_value]|flatten|unique|join(";")' 2>/dev/null | cut -c1-120)
  printf '%s\tRDAP-org:%s\tCT-subject:%s\n' "$d" "${rdap:--}" "${cn:--}"
  sleep 2
done < tld_live.txt | tee tld_ownership.tsv
# 4) DEFINITIVE Subject-O [active]: ONE hand-vetted candidate only, operator-fired, never the whole list
# CAND=one-candidate.tld; printf '%s\n' "$CAND" | tlsx -so -cn -san -j -silent -c 1 -delay 100ms -timeout 5 | jq -r '[.host,(.subject_org[]?//"-")]|@tsv'
```
- PSL **ICANN section only** (the `sed` cut drops `github.io`/`herokuapp.com` private suffixes). dnsx without `-resp` keeps `$d` clean. Shared-CA certs carry no org signal.
- Outcome: **not owned** → drop. **Owned, out of scope** → estate map only, never touched. **Owned and in scope** → new apex re-enters §1, then `02` and the browser crawl (`07` A8/A9). Record TENTATIVE/FIRM/CONFIRMED.
- Look-alikes the client may hold: `BRAND-{login,secure,portal,vpn,sso,auth,account,support,mail,helpdesk}` on main TLDs; gate like any candidate.
- Third-party-held typosquats (`dnstwist`: homoglyph, typo, bit-flip, hyphenation, addition) are strangers' assets: untestable; at most an estate/phishing-risk note if the program accepts that class. Registering squats or hosting look-alikes (phishing infra) = **NOT DONE — floor**.

## 9 · Web-relevant OSINT for asset discovery [passive unless noted]
- **Code search**: GitHub/GitLab code, commits, issues leak internal/dev/staging hosts no DNS/CT source shows (tools `02` §1, `06` §1-2; dorks `org:TARGET_ORG`, `"target.com"`, `06` §7).
- **Job postings** (Lever, Greenhouse, Workable, Ashby, Wellfound, BuiltIn, careers pages: URLs in recon-techniques §42; `site:linkedin.com/jobs/ "Example Corp" ("Okta" OR "Jenkins" OR "Fortinet" OR "AWS")`: ads only, never staff profiles) and **engineering blogs**: vendors → SaaS tenants; stack (IdP/CI/VPN/cloud) → `TRIGGERS.md` rows to watch, secret patterns, wordlists; codenames → subdomain words. TENTATIVE until observed on a host.
- **Package registries** → internal hosts, org scopes: `registry.npmjs.org/-/org/<org>/package`, per-package JSON on npm/PyPI/RubyGems/crates/Packagist, NuGet, Maven, Docker Hub/Quay/GHCR (all versions: old ones keep removed data; URLs: recon-techniques §44); tarball scans `06`. A third party holding a typo of the client's package = supply-chain lead, not an asset.
- **Public SaaS**: Postman public search (`POST www.postman.com/_api/ws/proxy`; body + drift fix: saas-public-surfaces §24): request URLs on `*.example.com` = strongest ownership signal. Stack Exchange posts (hosts in `<pre><code>`; API + quota: Cut list). Dorks `site:{trello.com|notion.site|airtable.com|…} "<kw>"` (`06` §6; full platform list + URL shapes: probes-and-wordlists §16.20). Found credentials: report-only (`06` §10).
- **Community leak sweep** (PullPush keeps deleted Reddit posts): `curl -s 'https://api.pullpush.io/reddit/search/comment/?q=example.com&size=50' | jq -r '.data[].body'` (+ `/reddit/search/submission/`; verify endpoint) → in-scope hosts, stack traces, config fragments in staff help posts. Bodies + link only, never authors; secrets as above.
- **Identity fabric → hosts** (endpoints + JS tenant-ID PCREs (Google OAuth, MSAL, Okta, AWS ARN): identity-fabric §22.1-22.7): probe `auth login sso idp iam identity accounts oauth` on every apex/sibling (`02` §3). Live in-scope hosts [active]: `httpx -l live.txt -path /.well-known/openid-configuration -mc 200 -ms issuer -rl 10 -silent`; `issuer`/`authorization_endpoint` name the IdP (Auth0, OneLogin, Ping, Duo, Keycloak `/realms/`, Google: §22.4-22.5 URL table). **Entra**: `login.microsoftonline.com/<domain>/.well-known/openid-configuration` → tenant GUID in `issuer`; `getuserrealm.srf?login=x@<domain>` → Managed/Federated (+ `AuthURL` = IdP host). **Okta** `<slug>.okta.com`/`.oktapreview.com`. **ADFS** `/adfs/idpinitiatedsignon.aspx` 200 + `urn:com:microsoft:ADFS:`. **SAML metadata** (paths: probes-and-wordlists §16.6) → EntityID, SSO URL, signing cert (reuse pivot).
- Vendor-hosted tenants (Entra, Okta, Auth0, `*.sharepoint.com`) are third-party SaaS: public discovery docs only, an estate/stack note, never a target unless scope names it. **No user enumeration** without explicit authorization (GetCredentialType, Okta `/api/v1/authn`, per-email Autodiscover, OneDrive personal URLs, [active] SMTP `RCPT TO`/`VRFY` via `nc <mx> 25`/swaks, inconclusive on a catch-all MX anyway): **NOT DONE — floor**. Address format: org-published role addresses, commit emails (`06` §1), doc metadata (`06` §6); record the pattern, never names.
- **Mobile apps** (google-play-scraper; iTunes Search API) → backend hosts from APK/IPA, analyzed only at ownership score ≥70 (rubric: Cut list); CONFIRMED by signing cert or dev account. Org/brand stems also seed bucket permutations (`06` §5).

## 10 · The loop, confidence & asset discipline
Loop: seed org names, registrant emails, sibling apexes (§1-2) → ASN/CIDR, confirmed on bgp.he.net/RADb (§3) → clip (§4) → PTR/cert/scan-DB identities (§5). Each new apex → crt.sh (§6) + whoxy `history=` → reverse WHOIS; each new Subject-O → §3; each new email → `reverse=whois&email=`. Pipe every pass through `anew` so only net-new items re-enter.

- **Rule of three** before an asset joins the estate: three independent weak signals, or one strong + one weak (RDAP/registrant org ∧ cert Subject-O/SAN ∧ ASN/NS/hosting/content). Never attribute from one source.
- **Confidence**: TENTATIVE = one source/inferred; FIRM = directly observed (resolves, CT entry); CONFIRMED = independent corroborations, or serving a cert/banner; in doubt, downgrade. Certs: one crt.sh hit TENTATIVE, ≥2 logs FIRM, served on a host CONFIRMED. Mobile: name match TENTATIVE, then §9; other per-type upgrades: Cut list.
- **Asset graph**: typed keys (`domain:`, `sub:`, `ip:`, `netblock:`, `asn:`, `cert:`), all `sources[]`, per-source then aggregate confidence, `first_seen`/`last_seen`, typed edges (`RESOLVES_TO`, `OWNED_BY`, …). Dedupe by key, not value.

**One-shot (operator fires; `PDCP_API_KEY` set)**
```bash
ORG="Example Corporation"  # [passive] org ranges − OOS → in-scope allowlist (test -s: empty -mi = no clip)
test -s in_scope_cidrs.txt && asnmap -org "$ORG" -silent | mapcidr -aggregate -fi out_of_scope_cidrs.txt -silent | tee org_cidrs.txt | mapcidr -mi in_scope_cidrs.txt -skip-base -skip-broadcast -silent > owned_ips.txt
mapcidr -cl owned_ips.txt -aggregate -silent > owned_cidrs.txt
# [active] PTR + raw-TLS certs (log it); SAN/CN/org = leads only
dnsx -l owned_ips.txt -ptr -resp-only -asn -silent -rl 150 | anew ptr_hosts.txt
tlsx -l owned_ips.txt -p 443,8443 -san -cn -so -j -silent -c 150 -delay 50ms -timeout 5 | jq -r '.subject_an[]?, (.subject_cn // empty), .subject_org[]?' | sort -u | anew cert_identities.txt
while read -r apex; do  # [passive] CT-mine each rule-of-three apex
  curl -s "https://crt.sh/?q=%25.${apex}&output=json&deduplicate=Y" | jq -r '.[] | (.name_value, .common_name)' | tr 'A-Z' 'a-z' | sed 's/^\*\.//'; sleep 2
done < new_apexes.txt | sort -u | anew subs_ct.txt
```

## Decision gates & pitfalls
- **Owned ≠ in scope; same name ≠ same owner.** Only rule-of-three plus explicit scope admits a host.
- SAN, CNAME, PTR, reverse-WHOIS, favicon and JS-TLD hits are **leads to re-scope**: grep them to in-scope roots before any active tool runs.
- `_dmarc` `p=none` or a soft SPF (`~all`/`?all`) is estate posture, not a finding: most programs exclude SPF/DMARC/spoofing (policy and the validator decide, not §16.14's "MEDIUM"), and it never licenses spoofing mail to staff.
- Version drift (amass v4 pin, metabigor `-f json`, Censys `certificates`, dnsrecon from git, whoxy `search_after`): check `-h` before scripting.
- crt.sh/rdap.org are shared free services: `sleep 2`; switch to a fallback instead of retry-looping.
- Clean negatives are results: record what was enumerated and found empty.

## Floor & rate caps
- Recon is the bounded-automation exception: the **operator launches each active step deliberately**, in scope only. **Output = leads, never findings.** Saturate the surface, never the server.
- Hard-clip (`mapcidr -fi`, then `-mi`) and run `cdncheck` **before** any scanner sees an IP list.
- Caps: `dnsx -rl 150` (default `-1` = off: always set it); tlsx `-c 150 -delay 50ms -timeout 5`, no `-ve/-ce/-jarm` on big lists; dnsrecon `--threads` ≤ 50 + `--lifetime 5`; httpx `-rl` ≤ 20 (favicon/OIDC); `amass intel -active`: `-timeout`, small ASN batches, passive pass first; `tlsx -ctl` always under `timeout`. Resolver sweeps load third-party DNS: dial down on shared/residential links.
- **Detection signs** (429/`Retry-After`, captcha/WAF interstitial, banner drift): halve concurrency, pause, consult the operator. A block on your source (403 only from your IP) → stop, log, ask the program; rotating UA/TLS/IP/persona past it = **NOT DONE — floor**.
- **Hosted-API hygiene** (whoxy, shodan, censys, netlas, ipinfo, rdap, registries, PullPush): only the bare client corporate/role selector pivoted on; never third-party personal data, keys, breach selectors or client context (incl. User-Agent). Keys identify you; check vendor terms before sending customer identifiers.
- Takeover claims need program permission. Third-party SaaS tenants and look-alike domains are never targets. Estate-OSINT secrets are reported, never used.
- Raw-TLS tools (tlsx, cert grabs) leave no HTTP capture: log that traffic manually. CLI tools write raw output (`-o`/`-j`) into the pass folder.
- Third-party PII (e.g. unredacted registrant data): one redacted record, then stop.

## Outputs to persist
`recon/<pass>-<date>/`: every `-o`/`-j`/`tee`/`anew`/`>` target above, filed as `scope/{in_scope,in_scope_cidrs,out_of_scope,out_of_scope_cidrs,out_of_scope_vulns}.txt` · `whois/`, `rdap/`, `rwhois/`, `dns-records/<apex>.txt`, `ct/`, `scan-db/<engine>-<query>.json` · `txt-tenancy.tsv` · `org_cidrs.txt` (unclipped estate map) · `estate-pivots.tsv` (pivot, value, hit, confidence) · `tld_{candidates,live}.txt`, `tld_ownership.tsv` · `idp-tenants.tsv` · `mobile-apps.tsv` · `roots.txt`/`new_apexes.txt` (→ `02`) · `estate-graph.json` · `MANIFEST.md` (what ran, by whom, caps, clean negatives).

## Sources
- `~/bb-system/methodology/RECON.md`: §0 doctrine, §1 Floor, §2 prereqs, **P1** (all tool entries, TLD/ccTLD sweep, Chaining, One-shot)
- `~/.claude/skills/osint-methodology/SKILL.md`: §2-2.1, §6.4, §7 (Stages 1-2, §7.5-7.6), §8, §10.1, §11, §14.1-14.2, §29.1
- `~/.claude/skills/offensive-osint/SKILL.md` §21; `references/probes-and-wordlists.md` §16.6-16.7, §16.14, §16.20-16.22; `recon-stack.md` §28.1, §28.5; `recon-techniques.md` §42, §44; `saas-public-surfaces.md` §24-26; `identity-fabric.md` §22.1-22.7
- `~/bb-system/methodology/cards/recon/external-recon-methodology.md` (+ Tools, "Added from 3bdo-fathi archive"), `reconnaissance-and-threat-intelligence-apis.md`
- `~/bb-system/skills/bb-hunt-methodology/references/`: `01-bug-bounty-bootcamp.md` Part 1, 5; `03-htb-web.md` Part 3; `08-osint-recon.md` OSINT ch. 7, 8, 16, 18, DNS Enumeration Framework. Raw `~/bb-system/knowledge/3bdo-fathi/`: `osint-techniques/*-chapter-{7,16,18}.md`, `bug-bounty-bootcamp/*-part-5-*.md`, `htb-academy/*-part-3-*.md` (Web Archives), `standalone/building-recon-dns-enumeration-framework.md`
- `~/.claude/skills/bb-local-toolkit/SKILL.md` (CRITICAL RULES, H1 scope); `~/.claude/skills/web2-recon/SKILL.md` (30-min protocol, cross-TLD pivot); `~/.claude/skills/sec-88/references/web-recon-auth.md` (horizontal enum, Big-Scope Orgs)
- Cross-refs: `~/bb-system/methodology/AUTH-CRAWL.md` §A8-A9; `~/bb-system/methodology/COVERAGE-MODEL.md` §4, §6
- Flag semantics read from local Go module source (mapcidr v1.1.97, tlsx v1.4.0, openrdap bootstrap data): `~/go/pkg/mod/github.com/`.

## Cut for size — see source
- Extra tool flags/forms (tlsx max-data form, asnmap `-csv`, ipinfo `grepip`, netlas, dnsrecon `-c/-x/--db`, shodan, censys, `host -a`, crt.sh `?id=`): RECON.md P1 tool entries.
- Mobile ownership rubric (pkg reverse-DNS, dev email/site, brand keyword, reviews; ≥70): offensive-osint SKILL §21, osint-methodology §14.2.
- Per-type confidence upgrades (subdomain, IP, SSO tenant, repo) and asset-graph schema/edge taxonomy: osint-methodology §2.1, §8.2-8.3.
- Stack Exchange API search (`/2.3/search/advanced`, `filter=withbody`, quota, ≥2 s throttle): saas-public-surfaces §25.
- Enrichment/breach API catalog + deprecations (BinaryEdge gone, RiskIQ → Defender TI): `reconnaissance-and-threat-intelligence-apis.md`.
- M365 deep surface (Teams, SharePoint/OneDrive stems: 200 = tenant exists, not anonymous access; device code; Dynamics) + user-enum bodies: osint-methodology §11.10; identity-fabric §22.8.
- LinkedIn/email-pattern enumeration, breach × identity, breach-first priority: osint-methodology §7.5, §21-22; recon-techniques §41; `breach-and-credentials.md`.
- Email-security audit (SPF/DMARC/DKIM selectors/BIMI/MTA-STS): probes-and-wordlists §16.14.
- APK/IPA acquisition + host extraction: osint-methodology §14.3-14.8; skill `apk-redteam-pipeline`.
- Postman per-workspace walk; Slack/Discord/Telegram/self-hosted chat: saas-public-surfaces §24; recon-techniques §43.
- Package tarball secret scan, npm typosquat loop: recon-techniques §44.
- Detectability tags: osint-methodology §6.2. BGP route observation (RouteViews, RIPE RIS): recon-stack §28.5.
- Program selection (GO/NO-GO, kill signals, 5-minute rule): web2-recon "TARGET SCORING" / "THE 5-MINUTE RULE"; bb-local-toolkit "CRITICAL RULES"; bootcamp form (asset type vs competition, VDP vs paid, triage time, private invites, red flags): bb-hunt-methodology `01-bug-bounty-bootcamp.md` Part 1.
- Recon-ng v5 workspace = one deduped store per engagement (domains/hosts/netblocks; CT → resolve → shodan_hostname; `brute_hosts`/`resolve` = bounded DNS; CSV/JSON/HTML export; `contacts`/`hunter_io` unused): bb-hunt-methodology `08-osint-recon.md` Ch22; external-recon card "Added from 3bdo-fathi archive".
- In siblings: bb-local-toolkit Phase 1 / web2-recon pipelines (subs → … → JS secrets; S3 loop) → `02`-`06`, `09`; sec-88 vhost-by-IP brute, URL-corpus wordlists → `02` §5, `05` §2.
