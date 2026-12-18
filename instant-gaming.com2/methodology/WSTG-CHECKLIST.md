# WSTG-CHECKLIST — per-host OWASP coverage walk

> Distilled 2026-12-15 from the 3bdo-fathi OWASP WSTG series (parts 1–13, WSTG v4.2, CC BY-SA 4.0) as part of the
> hunt methodology (skill `bb-hunt-methodology`, depth in `references/02-owasp-wstg.md`). **Desk artefact:** it says
> *what to check*; the card behind each row carries the Test Plan, oracle and ladder. The Floor outranks every row.

**How it is used.**
- At ORIENT/ROUTE, agent `bb-wstg-auditor` walks this table against the host's harvested surface
  (`AUTH-CRAWL.md`) and the coverage map (`COVERAGE-MODEL.md §1b`), and returns the applicable-but-unattempted
  IDs; the orchestrator (contract role `planner`; no agent file) merges them into the test plan beside
  `FEATURE-PLAYBOOKS.md` scenarios and `TRIGGERS.md` cards.
- Record each row per host as `confirmed / refuted / unreached / blocked-by-control / n-a` with an evidence path.
  The first four are the dispositions (FINDING-LIFECYCLE §1); `n-a` is a row status (test not applicable to this
  host), not a disposition.
  A row counts as `assessed` only under the COVERAGE-MODEL §3 rule (≥2 independent passes on high-ranked surface);
  a lower-tier host's single pass is marked `breadth-pass` on the coverage map (beside the row's disposition), not
  `assessed`.
- Cite IDs as `WSTG-v42-<ID>` in findings **and in clean negatives** ("what was tried": FINDING-LIFECYCLE §2).
- `—` in the card column = no card. Topics like that have a playbook in
  `../skills/bb-hunt-methodology/references/00-playbooks.md` (routed from `TRIGGERS.md § Supplementary playbooks`).
- Typical program exclusions (missing headers, weak TLS ciphers, clickjacking with no sensitive action, self-XSS)
  are still walked for **coverage**, but are only reported when chained to real impact.


## INFO — Information Gathering
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-INFO-01 | Search engine discovery & reconnaissance | Dorks (site:/ext:/intitle:"index of"), Wayback/waybackurls, Shodan/Censys, GitHub/paste leaks for the host | [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [recon/wide-source-code-search](cards/recon/wide-source-code-search.md), [recon/reconnaissance-and-threat-intelligence-apis](cards/recon/reconnaissance-and-threat-intelligence-apis.md) |
| WSTG-INFO-02 | Fingerprint web server | Server/X-Powered-By banners; malformed-request error page, header order/case; whatweb/nmap -sV | [tech/pentesting-web](cards/tech/pentesting-web.md), [tech/apache](cards/tech/apache.md), [tech/nginx](cards/tech/nginx.md), [tech/iis-internet-information-services](cards/tech/iis-internet-information-services.md) |
| WSTG-INFO-03 | Review webserver metafiles | robots.txt Disallow paths, sitemap(s), security.txt, humans.txt, generator meta, /.well-known/* (openid-configuration, assetlinks) | [tech/pentesting-web](cards/tech/pentesting-web.md) |
| WSTG-INFO-04 | Enumerate applications on webserver | Non-standard paths, all TCP ports, vhosts (crt.sh, AXFR, Host-header fuzz, default vhost) | [recon/fuzzing](cards/recon/fuzzing.md), [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tool/web-tool-wfuzz](cards/tool/web-tool-wfuzz.md) |
| WSTG-INFO-05 | Review webpage content for leakage | HTML comments, JS bundles (routes/keys/flags), reachable .map source maps | [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [vuln/sensitive-information-exfiltration](cards/vuln/sensitive-information-exfiltration.md), [tool/debugging-client-side-js](cards/tool/debugging-client-side-js.md) |
| WSTG-INFO-06 | Identify application entry points | Every param (query/body/JSON/XML/multipart), hidden fields, cookies, custom headers, 3xx/4xx/5xx shapes | [vuln/web-vulnerabilities-methodology](cards/vuln/web-vulnerabilities-methodology.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [tool/burp-suite](cards/tool/burp-suite.md) |
| WSTG-INFO-07 | Map execution paths | Spider + AJAX spider, per-role manual walks, coverage sheet (path / data-flow / race) | [recon/pentesting-methodology](cards/recon/pentesting-methodology.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md) |
| WSTG-INFO-08 | Fingerprint web application framework | X-Powered-By/X-Generator, framework cookies, /_next/ /wp-content/, default error pages, Wappalyzer/wpscan | [tech/pentesting-web](cards/tech/pentesting-web.md), [tech/wordpress](cards/tech/wordpress.md), [tech/drupal](cards/tech/drupal.md), [tech/joomla](cards/tech/joomla.md), [tech/laravel](cards/tech/laravel.md), [tech/django](cards/tech/django.md), [tech/nextjs](cards/tech/nextjs.md), [tech/spring-actuators](cards/tech/spring-actuators.md) |
| WSTG-INFO-09 | Fingerprint web application (merged into INFO-08 in v4.2) | Identify the application/product+version itself (CMS, SaaS, appliance) and map to known CVEs | tech/README.md, [tech/pentesting-web](cards/tech/pentesting-web.md) |
| WSTG-INFO-10 | Map application architecture | CDN/WAF/LB signals (cf-ray, x-amz-cf-id, Via, AWSALB, BIGipServer), wafw00f, third parties, origin-direct reachability | [tech/uncovering-cloudflare](cards/tech/uncovering-cloudflare.md), [vuln/proxy-waf-protections-bypass](cards/vuln/proxy-waf-protections-bypass.md), [tech/traefik](cards/tech/traefik.md) |

## CONF — Configuration and Deployment Management
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-CONF-01 | Network infrastructure configuration | Fingerprinted versions vs CVEs (confirm, don't trust banners); exposed infra consoles (Tomcat manager, JBoss, Jenkins, Grafana, Kibana) | [tech/tomcat](cards/tech/tomcat.md), [tech/jboss](cards/tech/jboss.md), [tech/grafana](cards/tech/grafana.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md) |
| WSTG-CONF-02 | Application platform configuration | Default/sample files (/server-status, /phpinfo.php, /examples/), debug modes (DEBUG, actuator, /_profiler) | [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tech/spring-actuators](cards/tech/spring-actuators.md), [tech/symphony](cards/tech/symphony.md), [tech/werkzeug](cards/tech/werkzeug.md), [tech/laravel](cards/tech/laravel.md) |
| WSTG-CONF-03 | File extensions handling | Non-executed extensions served as text (.inc .config .asa .bak .sql .log .java .py); upload of such extensions | [tech/pentesting-web](cards/tech/pentesting-web.md), [vuln/file-upload](cards/vuln/file-upload.md) |
| WSTG-CONF-04 | Old, backup & unreferenced files | .bak/.old/~/.swp/'Copy of', site.zip/www.tar.gz, /.git/HEAD, /.env, commented-out links | [tech/git](cards/tech/git.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [recon/fuzzing](cards/recon/fuzzing.md) |
| WSTG-CONF-05 | Infrastructure & application admin interfaces | /admin-style paths, alt admin ports, hidden admin=no toggles, JS-referenced admin routes | [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md) |
| WSTG-CONF-06 | HTTP methods | OPTIONS vs real per-verb tests; PUT write; verb-based 403 bypass incl. FOO; TRACE; X-HTTP-Method-Override/_method | [tech/put-method-webdav](cards/tech/put-method-webdav.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md) |
| WSTG-CONF-07 | HTTP Strict Transport Security | HSTS present, max-age >= 6mo, includeSubDomains, preload, HTTP->HTTPS redirect | [vuln/special-http-headers](cards/vuln/special-http-headers.md) |
| WSTG-CONF-08 | RIA cross-domain policy | crossdomain.xml / clientaccesspolicy.xml wildcard allow-access-from | [tech/pentesting-web](cards/tech/pentesting-web.md), [vuln/special-http-headers](cards/vuln/special-http-headers.md) |
| WSTG-CONF-09 | File permission | (Gray box) world-writable webroot, readable secrets, writable code by web user | — |
| WSTG-CONF-10 | Subdomain takeover | Dangling CNAME/NS/MX to unclaimed provider resources; provider error signatures | [vuln/domain-subdomain-takeover](cards/vuln/domain-subdomain-takeover.md) |
| WSTG-CONF-11 | Cloud storage | Bucket URLs in HTML/JS/API; anonymous list/read/write; "any authenticated AWS user" ACL | [vuln/file-upload](cards/vuln/file-upload.md), [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [vuln/cloud-ssrf](cards/vuln/cloud-ssrf.md) (no dedicated bucket card) |

## IDNT — Identity Management
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-IDNT-01 | Role definitions | Enumerate roles; build role x function permission matrix; try client-side role switching (cookie/field/JWT claim) | [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md) |
| WSTG-IDNT-02 | User registration process | Open vs invite, verification strength, bulk signup, email variants/confusables, role/isVerified mass assignment | [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/unicode-normalization](cards/vuln/unicode-normalization.md) |
| WSTG-IDNT-03 | Account provisioning process | Can lower roles create/approve/de-provision higher roles; replay provisioning with low-priv session | [vuln/idor](cards/vuln/idor.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md) |
| WSTG-IDNT-04 | Account enumeration & guessable accounts | Message/status/redirect/length/timing/URI(/~user) deltas on login, signup, reset, APIs | [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md), [vuln/timing-attacks](cards/vuln/timing-attacks.md), [vuln/reset-password](cards/vuln/reset-password.md) |
| WSTG-IDNT-05 | Weak or unenforced username policy | Predictable formats (jbloggs, emp IDs, first.last@) confirmed via IDNT-04 oracle | [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md) |

## ATHN — Authentication
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-ATHN-01 | Credentials over encrypted channel | Login page/form action/signup/reset over HTTPS only; creds accepted over plain HTTP | [vuln/special-http-headers](cards/vuln/special-http-headers.md) |
| WSTG-ATHN-02 | Default credentials | Product defaults for fingerprinted stack; predictable initial passwords; seeded accounts | [vuln/login-bypass](cards/vuln/login-bypass.md), [tech/tomcat](cards/tech/tomcat.md), [tech/grafana](cards/tech/grafana.md) |
| WSTG-ATHN-03 | Weak lock-out mechanism | Threshold; coverage of OTP/security answers/reset; per-IP vs per-account; unlock method; CAPTCHA enforcement | [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/captcha-bypass](cards/vuln/captcha-bypass.md) |
| WSTG-ATHN-04 | Bypassing authentication schema | Forced browsing logged-out, client auth flags flip, session prediction, login SQLi, JWT alg:none/weak secret | [vuln/login-bypass](cards/vuln/login-bypass.md), [vuln/sql-login-bypass](cards/vuln/sql-login-bypass.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md) |
| WSTG-ATHN-05 | Vulnerable remember password | Remember-me cookie decodes to creds; no expiry/rotation; survives logout/password change; flags | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/2fa-bypass](cards/vuln/2fa-bypass.md) |
| WSTG-ATHN-06 | Browser cache weaknesses | Cache-Control: no-store on authed pages; Back after logout; creds in URLs | [vuln/special-http-headers](cards/vuln/special-http-headers.md) |
| WSTG-ATHN-07 | Weak password policy | Accepts 123456/password/username; breached-password blocking (NIST 800-63B) | [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md) |
| WSTG-ATHN-08 | Weak security question answers | Low-entropy/OSINT-able answers; attempt limits on answers | [vuln/reset-password](cards/vuln/reset-password.md) |
| WSTG-ATHN-09 | Weak password change or reset | Reset token quality/expiry/single-use, Host/X-Forwarded-Host poisoning, Referer leak; change w/o current pw, CSRF, IDOR | [vuln/reset-password](cards/vuln/reset-password.md), [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/csrf-cross-site-request-forgery](cards/vuln/csrf-cross-site-request-forgery.md) |
| WSTG-ATHN-10 | Weaker authentication in alternative channel | api./m./legacy./mobile endpoints vs web: lockout, MFA, password policy parity | [vuln/2fa-bypass](cards/vuln/2fa-bypass.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md) |

## ATHZ — Authorization
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-ATHZ-01 | Directory traversal / file include | file/page/template/lang/download params + cookies; ../ encodings (%2f, %252f, ....//, %c0%af, %00); LFI/RFI | [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/client-side-path-traversal](cards/vuln/client-side-path-traversal.md) |
| WSTG-ATHZ-02 | Bypassing authorization schema | Capture as admin, replay as low-priv/no session; direct admin URLs; other-role resources; unprotected exports | [vuln/idor](cards/vuln/idor.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md) |
| WSTG-ATHZ-03 | Privilege escalation | role/groupId/tier/approved flags in requests; XFF/X-Original-URL trust; unsigned JWT role claims | [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/abusing-hop-by-hop-headers](cards/vuln/abusing-hop-by-hop-headers.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md) |
| WSTG-ATHZ-04 | Insecure direct object references | A/B swap of IDs in path/query/body/header/static paths/step-2 of flows; UUID leaks | [vuln/idor](cards/vuln/idor.md), [vuln/uuid-insecurities](cards/vuln/uuid-insecurities.md), [vuln/graphql](cards/vuln/graphql.md) |

## SESS — Session Management
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-SESS-01 | Session management schema | Decode token structure (timestamps/counters/roles), Burp Sequencer entropy, unsigned field tamper | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md) |
| WSTG-SESS-02 | Cookie attributes | Secure, HttpOnly, SameSite, Domain/Path scope, lifetime, __Host-/__Secure- prefixes | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/cookie-tossing](cards/vuln/cookie-tossing.md) |
| WSTG-SESS-03 | Session fixation | Pre-login session ID unchanged after login / privilege change | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/cookie-tossing](cards/vuln/cookie-tossing.md) |
| WSTG-SESS-04 | Exposed session variables | Token in URL/GET, Referer leakage, cacheable authed responses, sent over HTTP | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/referer-header-and-referrer-policy](cards/vuln/referer-header-and-referrer-policy.md), [vuln/cache-deception](cards/vuln/cache-deception.md) |
| WSTG-SESS-05 | Cross-site request forgery | Anti-CSRF token present/bound/validated; GET variant; SameSite coverage | [vuln/csrf-cross-site-request-forgery](cards/vuln/csrf-cross-site-request-forgery.md) |
| WSTG-SESS-06 | Logout functionality | Replay old cookie after logout; SSO single-logout | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/saml-attacks](cards/vuln/saml-attacks.md) |
| WSTG-SESS-07 | Session timeout | Idle and absolute timeouts enforced server-side | [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md) |
| WSTG-SESS-08 | Session puzzling | Session var set by recovery/registration flow accepted as auth on another page | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md) |
| WSTG-SESS-09 | Session hijacking | Exposure path + cookie replay from another client; any binding/re-auth | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md) |

## INPV — Input Validation
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-INPV-01 | Reflected XSS | Reflected params per context (tag/attr/script/URL); benign DOM marker | [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md), [vuln/pocs-and-polygloths-cheatsheet](cards/vuln/pocs-and-polygloths-cheatsheet.md) |
| WSTG-INPV-02 | Stored XSS | Every stored field incl. filenames/User-Agent, every render surface (admin, exports, email) | [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md), [vuln/xss-in-markdown](cards/vuln/xss-in-markdown.md), [vuln/svg-sanitizer-bypasses](cards/vuln/svg-sanitizer-bypasses.md) |
| WSTG-INPV-03 | HTTP verb tampering | 403->200 with HEAD/PUT/PATCH/made-up verb; filters that parse only GET/POST | [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [tech/put-method-webdav](cards/tech/put-method-webdav.md) |
| WSTG-INPV-04 | HTTP parameter pollution | Duplicate params; first/last/concat per layer; WAF vs app disagreement | [vuln/parameter-pollution](cards/vuln/parameter-pollution.md) |
| WSTG-INPV-05 | SQL injection | Quote/boolean/time/UNION/OOB probes; DB fingerprint; one proof value | [vuln/sql-injection](cards/vuln/sql-injection.md), [tool/sqlmap](cards/tool/sqlmap.md), [vuln/second-order-injection-sqlmap](cards/vuln/second-order-injection-sqlmap.md) |
| WSTG-INPV-05.1 | Oracle SQLi | Oracle-specific syntax/errors (ORA-), version functions | [vuln/oracle-injection](cards/vuln/oracle-injection.md) |
| WSTG-INPV-05.2 | MySQL SQLi | MySQL comments/functions, @@version, SLEEP | [vuln/mysql-injection](cards/vuln/mysql-injection.md) |
| WSTG-INPV-05.3 | SQL Server SQLi | MSSQL stacked queries, WAITFOR DELAY, @@version | [vuln/mssql-injection](cards/vuln/mssql-injection.md) |
| WSTG-INPV-05.4 | PostgreSQL SQLi | pg_sleep, version(), stacked queries | [vuln/postgresql-injection](cards/vuln/postgresql-injection.md) |
| WSTG-INPV-05.5 | MS Access SQLi | Access-specific syntax and error strings | [vuln/ms-access-sql-injection](cards/vuln/ms-access-sql-injection.md) |
| WSTG-INPV-05.6 | NoSQL injection | Operator injection {"$ne":null}, $regex, $where | [vuln/nosql-injection](cards/vuln/nosql-injection.md) |
| WSTG-INPV-05.7 | ORM injection | Raw fragments / filter-key injection through ORM APIs | [vuln/orm-injection](cards/vuln/orm-injection.md), [vuln/hql-jpql-injection](cards/vuln/hql-jpql-injection.md) |
| WSTG-INPV-05.8 | Client-side SQLi | Browser Web SQL / client DB fed by untrusted input | [vuln/sqlite-injection](cards/vuln/sqlite-injection.md) |
| WSTG-INPV-06 | LDAP injection | *, )(uid=*))(\|(uid=*, admin)(&)) in filters / login | [vuln/ldap-injection](cards/vuln/ldap-injection.md) |
| WSTG-INPV-07 | XML injection | Tag injection (</username><admin>true</admin>), XXE entities | [vuln/xml-injection](cards/vuln/xml-injection.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md) |
| WSTG-INPV-08 | SSI injection | <!--#exec cmd=--> / <!--#include virtual=--> in SSI-parsed output | [vuln/server-side-inclusion-edge-side-inclusion-injection](cards/vuln/server-side-inclusion-edge-side-inclusion-injection.md) |
| WSTG-INPV-09 | XPath injection | ' or '1'='1, x'] \| //user/* \| a[' | [vuln/xpath-injection](cards/vuln/xpath-injection.md) |
| WSTG-INPV-10 | IMAP/SMTP injection | CRLF into mail headers (Bcc:) / IMAP commands in webmail/contact forms | [vuln/email-injections](cards/vuln/email-injections.md), [vuln/crlf-0d-0a](cards/vuln/crlf-0d-0a.md) |
| WSTG-INPV-11 | Code injection | Input reaching eval/include; php://filter, data:, RFI, log poisoning | [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/server-side-javascript-injection](cards/vuln/server-side-javascript-injection.md), [vuln/lfi2rce-via-php-filters](cards/vuln/lfi2rce-via-php-filters.md) |
| WSTG-INPV-11.1 | Local/remote file inclusion | ?page= traversal + wrappers; allow_url_include RFI | [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/lfi2rce-via-phpinfo](cards/vuln/lfi2rce-via-phpinfo.md), [vuln/lfi2rce-via-temp-file-uploads](cards/vuln/lfi2rce-via-temp-file-uploads.md) |
| WSTG-INPV-12 | Command injection | ; \| ` $() && %0a separators; blind sleep / OAST nslookup | [vuln/command-injection](cards/vuln/command-injection.md) |
| WSTG-INPV-13 | Format string injection (and buffer overflow, legacy) | %x/%n and oversized input to native-code-backed params; crashes/leaks (no DoS volume) | [vuln/integer-overflow](cards/vuln/integer-overflow.md) (no dedicated card) |
| WSTG-INPV-14 | Incubated vulnerability | Plant marker, observe downstream consumers (admin views, jobs, PDFs, exports) | [vuln/second-order-injection-sqlmap](cards/vuln/second-order-injection-sqlmap.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md), [vuln/server-side-xss-dynamic-pdf](cards/vuln/server-side-xss-dynamic-pdf.md) |
| WSTG-INPV-15 | HTTP splitting / smuggling | CRLF in header-reflected values; CL.TE/TE.CL/H2 downgrade desync | [vuln/crlf-0d-0a](cards/vuln/crlf-0d-0a.md), [vuln/http-request-smuggling](cards/vuln/http-request-smuggling.md), [vuln/request-smuggling-in-http-2-downgrades](cards/vuln/request-smuggling-in-http-2-downgrades.md), [vuln/h2c-smuggling](cards/vuln/h2c-smuggling.md) |
| WSTG-INPV-16 | HTTP incoming requests | (Ops/gray box) requests logged and alerted; anomalous methods/headers handled | — |
| WSTG-INPV-17 | Host header injection | Host / X-Forwarded-Host reflected in links, reset emails, redirects, cache keys | [vuln/special-http-headers](cards/vuln/special-http-headers.md), [vuln/reset-password](cards/vuln/reset-password.md), [vuln/cache-poisoning-via-url-discrepancies](cards/vuln/cache-poisoning-via-url-discrepancies.md), [vuln/cache-deception](cards/vuln/cache-deception.md) |
| WSTG-INPV-18 | Server-side template injection | {{7*7}} ${7*7} <%= 7*7 %> #{7*7} -> 49 in pages, emails, PDFs | [vuln/ssti-server-side-template-injection](cards/vuln/ssti-server-side-template-injection.md), [vuln/jinja2-ssti](cards/vuln/jinja2-ssti.md), [vuln/el-expression-language](cards/vuln/el-expression-language.md) |
| WSTG-INPV-19 | Server-side request forgery | URL-fetch features: OAST first, then safe internal reachability; scheme/encoding/redirect/rebinding bypasses | [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/cloud-ssrf](cards/vuln/cloud-ssrf.md), [vuln/url-format-bypass](cards/vuln/url-format-bypass.md), [vuln/ssrf-vulnerable-platforms](cards/vuln/ssrf-vulnerable-platforms.md) |

## ERRH — Error Handling
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-ERRH-01 | Improper error handling | Provoke server + app errors (wrong type, oversize, malformed body, missing param, bad Host); leaks; fail-open | [tech/pentesting-web](cards/tech/pentesting-web.md), [vuln/sensitive-information-exfiltration](cards/vuln/sensitive-information-exfiltration.md) |
| WSTG-ERRH-02 | Stack traces | Unhandled exceptions -> traceback in body/headers/4xx-5xx pages; framework debug pages | [tech/werkzeug](cards/tech/werkzeug.md), [tech/flask](cards/tech/flask.md), [tech/django](cards/tech/django.md), [tech/laravel](cards/tech/laravel.md), [tech/spring-actuators](cards/tech/spring-actuators.md) |

## CRYP — Weak Cryptography
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-CRYP-01 | Weak transport layer security | testssl.sh/sslscan: SSLv3/TLS1.0/1.1, RC4/3DES/NULL, cert issues, Heartbleed/ROBOT; mixed content | [tech/pentesting-web](cards/tech/pentesting-web.md), [vuln/special-http-headers](cards/vuln/special-http-headers.md) |
| WSTG-CRYP-02 | Padding oracle | Client-held CBC ciphertext (cookies, ViewState, remember-me, URL params); padding-vs-data error delta; padbuster | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/exploiting-__viewstate-parameter](cards/vuln/exploiting-__viewstate-parameter.md) |
| WSTG-CRYP-03 | Sensitive information via unencrypted channels | Basic auth / login / session over HTTP; secrets in URLs, JS, localStorage | [vuln/special-http-headers](cards/vuln/special-http-headers.md), [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md) |
| WSTG-CRYP-04 | Weak encryption | MD5/SHA-1/unsalted/fast password hashes, DES/RC4, ECB, IV reuse, hard-coded keys, Math.random tokens | [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/uuid-insecurities](cards/vuln/uuid-insecurities.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md) |

## BUSL — Business Logic
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-BUSL-01 | Business logic data validation | Negative/huge/out-of-range values server-side (qty=-5, amount=-100, price=0.01) | [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/integer-overflow](cards/vuln/integer-overflow.md), [vuln/bypass-payment-process](cards/vuln/bypass-payment-process.md) |
| WSTG-BUSL-02 | Ability to forge requests | Guessable enums (type=premium), hidden flags (debug/test/preview), disabled/other-role fields | [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md) |
| WSTG-BUSL-03 | Integrity checks | Hidden/client-held price/role tamper; edits after locked state; logging of changes | [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/bypass-payment-process](cards/vuln/bypass-payment-process.md) |
| WSTG-BUSL-04 | Process timing | Timing side channels; concurrent single-use actions (coupon/gift card/withdraw) | [vuln/race-condition](cards/vuln/race-condition.md), [vuln/timing-attacks](cards/vuln/timing-attacks.md) |
| WSTG-BUSL-05 | Number of times a function can be used | One-per-user limits across sessions/accounts/concurrency | [vuln/race-condition](cards/vuln/race-condition.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md) |
| WSTG-BUSL-06 | Circumvention of work flows | Skip/repeat/reorder steps (cart->confirm without payment) | [vuln/bypass-payment-process](cards/vuln/bypass-payment-process.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md) |
| WSTG-BUSL-07 | Defenses against application misuse | Did enumeration/tampering trigger lockout/CAPTCHA/alerts during the pass | [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md) |
| WSTG-BUSL-08 | Upload of unexpected file types | Extension/case/null-byte/double-ext, Content-Type spoof, magic bytes | [vuln/file-upload](cards/vuln/file-upload.md) |
| WSTG-BUSL-09 | Upload of malicious files | Executable script (unique-string proof), SVG/HTML XSS, zip-slip, Office/SVG XXE, storage origin | [vuln/file-upload](cards/vuln/file-upload.md), [vuln/svg-sanitizer-bypasses](cards/vuln/svg-sanitizer-bypasses.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md), [vuln/imagemagick-security](cards/vuln/imagemagick-security.md) |

## CLNT — Client-side
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-CLNT-01 | DOM-based XSS | Source (location/hash/referrer/name/postMessage/storage) -> sink (innerHTML/document.write/eval) trace | [vuln/dom-xss](cards/vuln/dom-xss.md), [tool/dom-invader](cards/tool/dom-invader.md), [vuln/dom-clobbering](cards/vuln/dom-clobbering.md) |
| WSTG-CLNT-02 | JavaScript execution | Input into eval/Function/setTimeout(string)/javascript: hrefs | [vuln/dom-xss](cards/vuln/dom-xss.md), [vuln/other-js-tricks](cards/vuln/other-js-tricks.md) |
| WSTG-CLNT-03 | HTML injection | Non-script markup renders (headings, iframes, fake forms) | [vuln/content-spoofing-text-injection](cards/vuln/content-spoofing-text-injection.md), [vuln/dangling-markup-html-scriptless-injection](cards/vuln/dangling-markup-html-scriptless-injection.md) |
| WSTG-CLNT-04 | Client-side URL redirect | url/next/returnTo (incl. hash) -> external host; //, https:, @, suffix bypasses | [vuln/open-redirect](cards/vuln/open-redirect.md), [vuln/url-format-bypass](cards/vuln/url-format-bypass.md) |
| WSTG-CLNT-05 | CSS injection | Input in <style>/style=; attribute-selector exfil probe | [vuln/css-injection](cards/vuln/css-injection.md) |
| WSTG-CLNT-06 | Client-side resource manipulation | Params setting script/iframe/link/fetch URLs (?template=, ?widget=, hash) | [vuln/client-side-path-traversal](cards/vuln/client-side-path-traversal.md), [vuln/dom-xss](cards/vuln/dom-xss.md) |
| WSTG-CLNT-07 | Cross-origin resource sharing | Origin reflection + credentials, null origin, weak regex/substring checks | [vuln/cors-bypass](cards/vuln/cors-bypass.md) |
| WSTG-CLNT-08 | Cross-site flashing | Legacy SWF: FlashVars -> getURL/ExternalInterface, allowScriptAccess | — |
| WSTG-CLNT-09 | Clickjacking | Frameable sensitive page (no XFO / frame-ancestors) and a real action survives | [vuln/clickjacking](cards/vuln/clickjacking.md) |
| WSTG-CLNT-10 | WebSockets | wss vs ws, handshake Origin (CSWSH), per-message authz, message injection | [vuln/websocket-attacks](cards/vuln/websocket-attacks.md) |
| WSTG-CLNT-11 | Web messaging | message listeners without event.origin check feeding sinks; postMessage(..., '*') senders | [vuln/postmessage-vulnerabilities](cards/vuln/postmessage-vulnerabilities.md), [vuln/steal-postmessage-modifying-iframe-location](cards/vuln/steal-postmessage-modifying-iframe-location.md), [vuln/blocking-main-page-to-steal-postmessage](cards/vuln/blocking-main-page-to-steal-postmessage.md) |
| WSTG-CLNT-12 | Browser storage | Tokens/PII/secrets in localStorage/sessionStorage/IndexedDB; cleared on logout | [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/xss-information-exfiltration-payload](cards/vuln/xss-information-exfiltration-payload.md) (no dedicated card) |
| WSTG-CLNT-13 | Cross-site script inclusion | JS/JSONP with user data readable via cross-origin <script> | [vuln/xssi-cross-site-script-inclusion](cards/vuln/xssi-cross-site-script-inclusion.md) |

## APIT — API Testing
| WSTG-ID | Test name | What to check (1 line) | Card(s) |
|---|---|---|---|
| WSTG-APIT-01 | Testing GraphQL — introspection | __schema query answered in prod; GraphiQL/Playground exposed; field suggestions leak names | [vuln/graphql](cards/vuln/graphql.md) |
| WSTG-APIT-01 | Testing GraphQL — authorization | BOLA on object args (user(id:)), BFLA on admin mutations with low-priv token | [vuln/graphql](cards/vuln/graphql.md), [vuln/idor](cards/vuln/idor.md) |
| WSTG-APIT-01 | Testing GraphQL — injection | SQLi/NoSQLi in resolver args; XSS in returned fields | [vuln/graphql](cards/vuln/graphql.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/nosql-injection](cards/vuln/nosql-injection.md) |
| WSTG-APIT-01 | Testing GraphQL — DoS | Missing depth/complexity limits (small probe only) | [vuln/graphql](cards/vuln/graphql.md), [vuln/application-layer-dos](cards/vuln/application-layer-dos.md) |
| WSTG-APIT-01 | Testing GraphQL — batching | Aliases/array batching bypass per-request rate limits | [vuln/graphql](cards/vuln/graphql.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md) |
| API1:2023 (companion) | Broken object level authorization | ID swap with A/B on every API object | [vuln/idor](cards/vuln/idor.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md) |
| API2:2023 (companion) | Broken authentication | API auth flows per ATHN rows (lockout, tokens, MFA parity) | [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/login-bypass](cards/vuln/login-bypass.md) |
| API3:2023 (companion) | Broken object property level authorization | Mass assignment writes + excessive data exposure in reads | [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md) |
| API4:2023 (companion) | Unrestricted resource consumption | Unbounded page size / batch / expensive ops (small probe) | [vuln/application-layer-dos](cards/vuln/application-layer-dos.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md) |
| API5:2023 (companion) | Broken function level authorization | Admin/privileged operations callable by low role | [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md) |
| API6:2023 (companion) | Unrestricted access to sensitive business flows | Automatable abuse of purchase/referral/booking flows | [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/race-condition](cards/vuln/race-condition.md) |
| API7:2023 (companion) | Server-side request forgery | URL params in API bodies (webhooks, imports) | [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/webhook-security](cards/vuln/webhook-security.md) |
| API8:2023 (companion) | Security misconfiguration | CORS, verbose errors, missing headers, debug endpoints on API hosts | [vuln/cors-bypass](cards/vuln/cors-bypass.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tech/swagger-openapi-ui](cards/tech/swagger-openapi-ui.md) |
| API9:2023 (companion) | Improper inventory management | Old/shadow versions (/v1/, legacy, internal, mobile-only hosts) lacking current controls | [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md), [tech/swagger-openapi-ui](cards/tech/swagger-openapi-ui.md) |
| API10:2023 (companion) | Unsafe consumption of APIs | Third-party API data trusted into sinks (injection via upstream) | [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md), [vuln/second-order-injection-sqlmap](cards/vuln/second-order-injection-sqlmap.md) |
