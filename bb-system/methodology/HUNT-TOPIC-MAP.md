# HUNT-TOPIC-MAP — the 3bdo-fathi archive → this system

> The operator designated https://3bdo-fathi.github.io/archives/ as *our hunt methodology* (2026-12-15). Every post (162) is listed
> below with its relevance band, every topic it teaches, and where that knowledge now lives: the skill reference (`bb-hunt-methodology`
> → `references/NN-…`), the cards that received its net-new items (section `## Added from 3bdo-fathi archive (2026-12-15)`),
> and related global skills. Topics with no card are playbooks in `references/00-playbooks.md`. Generated from the distillation;
> regenerate after re-ingesting. Relevance bands `infra-internal` / `reference-only` are **never staged** unless `scope.md` explicitly
> authorises that kind of testing (see the skill's Floor-overrides table).

**Relevance bands:** `web-bb-core` · `web-bb-support` · `osint-recon` · `appsec-code-review` · `mobile` · `infra-internal` · `reference-only`.


## Bug Bounty Bootcamp (Vickie Li) — 25 parts · web-bb-core

### [Bug Bounty Bootcamp: Part 1 - Picking a Bug Bounty Program](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-1-picking-a-program.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [recon/pentesting-methodology](cards/recon/pentesting-methodology.md)
- **Skills:** `bb-methodology`, `bug-bounty`, `bugcrowd-reporting`, `scope`
- **Topics:** Key Takeaways · What is a bug bounty program / why they exist · Which asset types can you hack · Platform or self-hosted · How to read program metrics · Public vs private programs · Quick comparison of popular programs · How should a beginner pick a program · Good practice & pitfalls · Hands-on practice / FAQ / references

### [Bug Bounty Bootcamp: Part 2 - Sustaining Your Success: Reports, Relationships and Bug Slumps](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-2-writing-reports.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Skills:** `bb-doctrine-reporting`, `bugcrowd-reporting`, `chain`, `report`, `report-writing`, `triage`, `triage-validation`, `validate`
- **Topics:** Key Takeaways · What makes a report that gets triaged · 1 Descriptive title · 2 Clear summary · 3 Honest severity · 4 Explicit steps to reproduce · 5 Proof of concept · 6 Impact & attack scenario · 7 Possible mitigations · 8 Validate the report · Report template · CVSS in ten seconds · Report states · Handling conflict · Why reports get dismissed · Building relationships with security teams · Bug slumps · Good practice & pitfalls; hands-on; FAQ; references

### [Bug Bounty Bootcamp: Part 3 - How the Internet Works (for Hackers)](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-3-how-the-internet-works.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/cors-bypass](cards/vuln/cors-bypass.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/open-redirect](cards/vuln/open-redirect.md)
- **Skills:** `cors`, `jwt`, `special-http-headers`
- **Topics:** Key Takeaways · Client-server model · DNS and ports · HTTP request and response · What status codes tell a hacker · Encoding is not encryption · Sessions vs tokens · JSON Web Tokens · JWT quick-test checklist · Same-Origin Policy · Learning to program · Good practice, hands-on, FAQ, references

### [Bug Bounty Bootcamp: Part 4 - Environment Setup and Traffic Interception with Burp](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-4-environment-and-burp.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tool/burp-suite](cards/tool/burp-suite.md), [vuln/idor](cards/vuln/idor.md)
- **Skills:** `bb-browser-ops`, `idor`, `web2-recon`
- **Topics:** Key Takeaways · Which OS · Why a proxy is the heart of web hacking · Setting up Burp · Reading HTTPS · Which Burp modules · Your first bug end to end · Recon starter kit · How to take notes · Good practice, hands-on, FAQ, references (BApps

### [Bug Bounty Bootcamp: Part 5 - Web Hacking Reconnaissance](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-5-web-hacking-reconnaissance.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [recon/fuzzing](cards/recon/fuzzing.md), [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md)
- **Skills:** `bb-doctrine-recon`, `subdomain`, `web-fuzzing`, `web2-recon`
- **Topics:** Key Takeaways · What is recon / why it matters · Understanding scope and the company · Enumerating subdomains · Which hosts are alive / what they run · Discovering hidden content and parameters · Why historical URLs and JavaScript matter · Turning recon into a plan · Tools of the Trade · Command & payload cheat sheet

### [Bug Bounty Bootcamp: Part 6 - Cross-Site Scripting (XSS)](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-6-cross-site-scripting-xss.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [tool/dom-invader](cards/tool/dom-invader.md), [vuln/content-security-policy-csp-bypass](cards/vuln/content-security-policy-csp-bypass.md), [vuln/dom-xss](cards/vuln/dom-xss.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md), [vuln/xss-information-exfiltration-payload](cards/vuln/xss-information-exfiltration-payload.md)
- **Skills:** `csp-bypass`, `xss`
- **Topics:** Key Takeaways · What is XSS / why it matters · Three types · How to find XSS · Escalating impact · Bypassing filters and WAFs · Prevention · Tools of the Trade · Command & payload cheat sheet · Good practice & pitfalls; hands-on; FAQ (types; why not alert; bypass; React; prevention)

### [Bug Bounty Bootcamp: Part 7 - Open Redirects](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-7-open-redirects.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/oauth-to-account-takeover](cards/vuln/oauth-to-account-takeover.md), [vuln/open-redirect](cards/vuln/open-redirect.md), [vuln/referer-header-and-referrer-policy](cards/vuln/referer-header-and-referrer-policy.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/url-format-bypass](cards/vuln/url-format-bypass.md)
- **Skills:** `oauth`, `open-redirect`
- **Topics:** Key Takeaways · What is an open redirect · Where they come from · Finding and confirming · Why they matter (escalation) · Bypassing weak validation · Prevention · Tools of the Trade · Command & payload cheat sheet · Good practice & pitfalls; hands-on; FAQ

### [Bug Bounty Bootcamp: Part 8 - Clickjacking](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-8-clickjacking.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/clickjacking](cards/vuln/clickjacking.md), [vuln/csrf-cross-site-request-forgery](cards/vuln/csrf-cross-site-request-forgery.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md)
- **Skills:** `clickjacking`
- **Topics:** Key Takeaways · What is clickjacking · How the overlay works · Finding and proving it · Variants · Why PoCs fail · Prevention · Tools · Cheat sheet

### [Bug Bounty Bootcamp: Part 9 - Cross-Site Request Forgery (CSRF)](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-9-cross-site-request-forgery-csrf.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/csrf-cross-site-request-forgery](cards/vuln/csrf-cross-site-request-forgery.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/oauth-to-account-takeover](cards/vuln/oauth-to-account-takeover.md)
- **Skills:** `ato`, `csrf`
- **Topics:** Key Takeaways · Why cookies make CSRF possible · How to find CSRF · Building a PoC · Bypassing weak defenses · Escalating to ATO · Prevention · Tools · Cheat sheet

### [Bug Bounty Bootcamp: Part 10 - Insecure Direct Object References (IDOR)](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-10-insecure-direct-object-references-idor.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [tool/burp-suite](cards/tool/burp-suite.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/uuid-insecurities](cards/vuln/uuid-insecurities.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `idor`
- **Topics:** Key Takeaways · What is IDOR · How to find IDOR · Unpredictable IDs · Where else IDOR hides · Escalating IDOR · Prevention · Tools · Cheat sheet · Good practice & pitfalls; hands-on; FAQ

### [Bug Bounty Bootcamp: Part 11 - SQL Injection](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-11-sql-injection.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [tool/sqlmap](cards/tool/sqlmap.md), [vuln/mssql-injection](cards/vuln/mssql-injection.md), [vuln/mysql-injection](cards/vuln/mysql-injection.md), [vuln/orm-injection](cards/vuln/orm-injection.md), [vuln/postgresql-injection](cards/vuln/postgresql-injection.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/sql-login-bypass](cards/vuln/sql-login-bypass.md)
- **Skills:** `sqli`
- **Topics:** Key Takeaways · What is SQLi · Exploitation techniques · Finding and confirming · Extracting data and escalating · Bypassing filters and WAFs · Using sqlmap responsibly · Prevention · Tools · Cheat sheet · Good practice & pitfalls; hands-on; FAQ

### [Bug Bounty Bootcamp: Part 12 - Race Conditions](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-12-race-conditions.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/bypass-payment-process](cards/vuln/bypass-payment-process.md), [vuln/race-condition](cards/vuln/race-condition.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md)
- **Skills:** `business-logic`, `race-condition`
- **Topics:** Key Takeaways · What is a race condition · Race-prone endpoints · Exploiting · Confirming and measuring · Real-world impact · Prevention · Tools · Cheat sheet · Good practice & pitfalls (vary concurrency, multi-step races); hands-on; FAQ

### [Bug Bounty Bootcamp: Part 13 - Server-Side Request Forgery (SSRF)](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-13-server-side-request-forgery-ssrf.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/cloud-ssrf](cards/vuln/cloud-ssrf.md), [vuln/open-redirect](cards/vuln/open-redirect.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/url-format-bypass](cards/vuln/url-format-bypass.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `cloud-misconfig`, `open-redirect`, `ssrf`
- **Topics:** Key Takeaways · What is SSRF? · How do you find SSRF? · What do you target with SSRF? · How do you exploit blind SSRF? · How do you bypass allowlists and IP filters? · How is SSRF prevented? · Tools of the Trade · Command & Payload Cheat Sheet

### [Bug Bounty Bootcamp: Part 14 - Insecure Deserialization](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-14-insecure-deserialization.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/basic-java-deserialization-objectinputstream-readobject](cards/vuln/basic-java-deserialization-objectinputstream-readobject.md), [vuln/deserialization](cards/vuln/deserialization.md), [vuln/exploiting-__viewstate-knowing-the-secret](cards/vuln/exploiting-__viewstate-knowing-the-secret.md), [vuln/exploiting-__viewstate-parameter](cards/vuln/exploiting-__viewstate-parameter.md), [vuln/java-dns-deserialization-and-gadgetprobe](cards/vuln/java-dns-deserialization-and-gadgetprobe.md), [vuln/python-yaml-deserialization](cards/vuln/python-yaml-deserialization.md)
- **Skills:** `deserialization`, `rce`
- **Topics:** Key Takeaways · What are serialization and deserialization? · What is a gadget chain? · How do you recognize serialized data? · How do you find and exploit it? · What's the impact? · How is insecure deserialization prevented? · Tools of the Trade · Command & Payload Cheat Sheet · Good Practice / Pitfalls, Hands-On Practice, FAQ, Related (Parts 13, 15, 18)

### [Bug Bounty Bootcamp: Part 15 - XML External Entity (XXE)](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-15-xml-external-entity-xxe.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/file-upload](cards/vuln/file-upload.md), [vuln/saml-attacks](cards/vuln/saml-attacks.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `file-upload`, `saml`, `ssrf`, `xxe`
- **Topics:** Key Takeaways · What are XML entities and DTDs? · In-band vs blind (out-of-band) XXE · Where does XXE hide? · How do you find and exploit XXE? · How do you escalate XXE? · How is XXE prevented? · Tools of the Trade · Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 13, 14, 16)

### [Bug Bounty Bootcamp: Part 16 - Template Injection](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-16-template-injection.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/client-side-template-injection-csti](cards/vuln/client-side-template-injection-csti.md), [vuln/el-expression-language](cards/vuln/el-expression-language.md), [vuln/jinja2-ssti](cards/vuln/jinja2-ssti.md), [vuln/ssti-server-side-template-injection](cards/vuln/ssti-server-side-template-injection.md)
- **Skills:** `rce`, `ssti`
- **Topics:** Key Takeaways · What is SSTI, and how is it different from XSS? · How do you detect SSTI and identify the engine? · How do you escalate SSTI to RCE? · How is template injection prevented? · Tools of the Trade

### [Bug Bounty Bootcamp: Part 17 - Application Logic Errors and Broken Access Control](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-17-application-logic-errors-and-broken-access-control.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/bypass-payment-process](cards/vuln/bypass-payment-process.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/race-condition](cards/vuln/race-condition.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `api-misconfig`, `business-logic`, `idor`
- **Topics:** Key Takeaways · Why do scanners miss these bugs? · How do you map intended behavior? · What are the common logic-error techniques? · Horizontal vs vertical access control · How do you hunt broken access control? · How do you escalate impact? · How are these bugs prevented? · Tools of the Trade

### [Bug Bounty Bootcamp: Part 18 - Remote Code Execution](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-18-remote-code-execution.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/command-injection](cards/vuln/command-injection.md), [vuln/deserialization](cards/vuln/deserialization.md), [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/file-upload](cards/vuln/file-upload.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/ssti-server-side-template-injection](cards/vuln/ssti-server-side-template-injection.md)
- **Skills:** `command-injection`, `file-inclusion`, `file-upload`, `rce`
- **Topics:** Key Takeaways · What is RCE, and what are the paths to it? · How does command injection work? · How does a file upload become a web shell? · How do path traversal and LFI reach RCE? · How do you escalate and report RCE? · How is RCE prevented? · Tools of the Trade · Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 11, 14, 16, 17)

### [Bug Bounty Bootcamp: Part 19 - Same-Origin Policy Vulnerabilities](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-19-same-origin-policy-vulnerabilities.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [tool/dom-invader](cards/tool/dom-invader.md), [vuln/bypassing-sop-with-iframes-1](cards/vuln/bypassing-sop-with-iframes-1.md), [vuln/cors-bypass](cards/vuln/cors-bypass.md), [vuln/postmessage-vulnerabilities](cards/vuln/postmessage-vulnerabilities.md), [vuln/websocket-attacks](cards/vuln/websocket-attacks.md), [vuln/xssi-cross-site-script-inclusion](cards/vuln/xssi-cross-site-script-inclusion.md)
- **Skills:** `cors`, `postmessage`, `websocket`, `xssi`
- **Topics:** Key Takeaways · What is the Same-Origin Policy? · How is SOP relaxed · CORS misconfigurations (the big one) · postMessage, JSONP, document.domain, WebSockets · How do you find and prove these bugs? · How are these configured safely? · Tools of the Trade · Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 9, 18, 20)

### [Bug Bounty Bootcamp: Part 20 - Single-Sign-On Security](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-20-single-sign-on-security.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/oauth-to-account-takeover](cards/vuln/oauth-to-account-takeover.md), [vuln/open-redirect](cards/vuln/open-redirect.md), [vuln/saml-attacks](cards/vuln/saml-attacks.md), [vuln/saml-basics](cards/vuln/saml-basics.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `ato`, `auth-bypass`, `jwt`, `oauth`, `saml`
- **Topics:** Key Takeaways · How does SSO work? · OAuth 2.0 / OIDC bugs · SAML bugs · JWT bugs · How are SSO bugs prevented? · Tools of the Trade

### [Bug Bounty Bootcamp: Part 21 - Information Disclosure](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-21-information-disclosure.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [recon/fuzzing](cards/recon/fuzzing.md), [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [recon/wide-source-code-search](cards/recon/wide-source-code-search.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tech/git](cards/tech/git.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [tech/spring-actuators](cards/tech/spring-actuators.md)
- **Skills:** `info-and-document-disclosure`, `token-scan`, `web2-recon`
- **Topics:** Key Takeaways · What counts as information disclosure? · Where does information leak? · How do you find it? · How do you judge and escalate impact? · How is information disclosure prevented? · Tools of the Trade · Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 5, 20, 22)

### [Bug Bounty Bootcamp: Part 22 - Conducting Code Reviews](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-22-conducting-code-reviews.md)
- **Relevance:** `appsec-code-review` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [recon/wide-source-code-search](cards/recon/wide-source-code-search.md), [tech/git](cards/tech/git.md), [tool/code-review-tools](cards/tool/code-review-tools.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md)
- **Skills:** `bb-local-toolkit`, `security-review`
- **Topics:** Key Takeaways · Why review code at all? · How do you get the source? · The sources-to-sinks method · Grep for dangerous functions · Review auth and access control deliberately · Using SAST tools · How is a review turned into a report? · Tools of the Trade · Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 17, 21, 25)

### [Bug Bounty Bootcamp: Part 23 - Hacking Android Apps](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-23-hacking-android-apps.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [vuln/firebase-realtime-database](cards/vuln/firebase-realtime-database.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `api-misconfig`, `apk-redteam-pipeline`, `sec-88`
- **Topics:** Key Takeaways · How is an Android app structured? · How do you set up an Android lab? · Static analysis · The Manifest and exported components · Intercepting traffic and bypassing pinning · Dynamic analysis with Frida · Common Android bug classes · Tools of the Trade

### [Bug Bounty Bootcamp: Part 24 - API Hacking](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-24-api-hacking.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [tech/swagger-openapi-ui](cards/tech/swagger-openapi-ui.md), [vuln/graphql](cards/vuln/graphql.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `api-misconfig`, `graphql`, `idor`, `web-fuzzing`
- **Topics:** Key Takeaways · What is an API, and REST vs GraphQL? · How do you discover API endpoints? · API authentication · The OWASP API Top 10 · GraphQL-specific attacks · How are APIs secured? · Tools of the Trade · Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 10, 17, 23)

### [Bug Bounty Bootcamp: Part 25 - Automated Vulnerability Discovery with Fuzzers](../knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-25-automated-vulnerability-discovery-with-fuzzers.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/01-bug-bounty-bootcamp.md`
- **Cards:** [recon/fuzzing](cards/recon/fuzzing.md), [tool/burp-suite](cards/tool/burp-suite.md), [tool/web-tool-wfuzz](cards/tool/web-tool-wfuzz.md)
- **Skills:** `bb-doctrine-recon`, `web-fuzzing`


## OWASP Web Security Testing Guide — 13 parts · web-bb-core (coverage checklist)

### [OWASP WSTG: Part 1 - Introduction & Testing Methodology](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-1-introduction-and-methodology.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [recon/pentesting-methodology](cards/recon/pentesting-methodology.md), [vuln/web-vulnerabilities-methodology](cards/vuln/web-vulnerabilities-methodology.md)
- **Skills:** `bb-doctrine-reporting`, `bb-methodology`, `report-writing`
- **Topics:** Key takeaways · What WSTG is (and isn't) · Principles of testing · Testing techniques · Black/gray/white box · Passive vs active testing · Web Security Testing Framework (SDLC) · How tests are identified · The 12 categories · Practice lab · Reporting · How to use the series / tooling, books, labs / references

### [OWASP WSTG: Part 2 - Information Gathering](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-2-information-gathering.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [recon/fuzzing](cards/recon/fuzzing.md), [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [recon/wide-source-code-search](cards/recon/wide-source-code-search.md), [tech/joomla](cards/tech/joomla.md), [tech/uncovering-cloudflare](cards/tech/uncovering-cloudflare.md), [tech/wordpress](cards/tech/wordpress.md), [vuln/sensitive-information-exfiltration](cards/vuln/sensitive-information-exfiltration.md)
- **Skills:** `bb-doctrine-recon`, `info-and-document-disclosure`, `subdomain`, `web-fuzzing`, `web2-recon`
- **Topics:** Key takeaways · Information-gathering workflow · WSTG-INFO-01 Search engine discovery · WSTG-INFO-02 Fingerprint web server · WSTG-INFO-03 Webserver metafiles · WSTG-INFO-04 Enumerate applications · WSTG-INFO-05 Webpage content leakage · WSTG-INFO-06 Entry points · WSTG-INFO-07 Map execution paths · WSTG-INFO-08 Fingerprint framework (INFO-09 merged in v4.2) · WSTG-INFO-10 Map architecture · Worked example · Hands-on practice, checklist table, references, further reading

### [OWASP WSTG: Part 3 - Configuration and Deployment Management](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-3-configuration-and-deployment-management.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [recon/fuzzing](cards/recon/fuzzing.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tech/git](cards/tech/git.md), [tech/jboss](cards/tech/jboss.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [tech/put-method-webdav](cards/tech/put-method-webdav.md), [tech/spring-actuators](cards/tech/spring-actuators.md), [tech/symphony](cards/tech/symphony.md), [tech/tomcat](cards/tech/tomcat.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/cloud-ssrf](cards/vuln/cloud-ssrf.md), [vuln/domain-subdomain-takeover](cards/vuln/domain-subdomain-takeover.md), [vuln/special-http-headers](cards/vuln/special-http-headers.md)
- **Skills:** `cloud-misconfig`, `info-and-document-disclosure`, `subdomain`, `tech-java-jvm`, `web-fuzzing`
- **Topics:** Key takeaways · Where config issues live · WSTG-CONF-01 Network infrastructure config · WSTG-CONF-02 Application platform config · WSTG-CONF-03 File extension handling · WSTG-CONF-04 Old/backup/unreferenced files · WSTG-CONF-05 Admin interfaces · WSTG-CONF-06 HTTP methods · WSTG-CONF-07 HSTS · WSTG-CONF-08 RIA cross-domain policy · WSTG-CONF-09 File permissions · WSTG-CONF-10 Subdomain takeover · WSTG-CONF-11 Cloud storage · Worked example

### [OWASP WSTG: Part 4 - Identity Management](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-4-identity-management.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [tech/apache](cards/tech/apache.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md), [vuln/reset-password](cards/vuln/reset-password.md), [vuln/timing-attacks](cards/vuln/timing-attacks.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `api-misconfig`, `ato`, `idor`, `rate-limit-bypass`, `timing-attacks`
- **Topics:** Key takeaways · Identity life cycle · WSTG-IDNT-01 Role definitions · WSTG-IDNT-02 Registration process · WSTG-IDNT-03 Account provisioning · WSTG-IDNT-04 Account enumeration & guessable accounts · WSTG-IDNT-05 Weak/unenforced username policy · Worked example · Hands-on practice, checklist, references

### [OWASP WSTG: Part 5 - Authentication](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-5-authentication.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [vuln/2fa-bypass](cards/vuln/2fa-bypass.md), [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/captcha-bypass](cards/vuln/captcha-bypass.md), [vuln/csrf-cross-site-request-forgery](cards/vuln/csrf-cross-site-request-forgery.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/login-bypass](cards/vuln/login-bypass.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/reset-password](cards/vuln/reset-password.md), [vuln/special-http-headers](cards/vuln/special-http-headers.md), [vuln/sql-login-bypass](cards/vuln/sql-login-bypass.md)
- **Skills:** `ato`, `auth-bypass`, `captcha-bypass`, `jwt`, `mfa-bypass`, `rate-limit-bypass`
- **Topics:** Key takeaways · Tests at a glance · WSTG-ATHN-01 Credentials over encrypted channel · WSTG-ATHN-02 Default credentials · WSTG-ATHN-03 Weak lock-out · WSTG-ATHN-04 Bypassing authentication schema · WSTG-ATHN-05 Remember-me · WSTG-ATHN-06 Browser cache · WSTG-ATHN-07 Weak password policy · WSTG-ATHN-08 Security questions · WSTG-ATHN-09 Password change/reset · WSTG-ATHN-10 Alternative channels · Worked example · Hands-on practice, checklist, references

### [OWASP WSTG: Part 6 - Authorization](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-6-authorization.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/abusing-hop-by-hop-headers](cards/vuln/abusing-hop-by-hop-headers.md), [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/uuid-insecurities](cards/vuln/uuid-insecurities.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `api-misconfig`, `auth-bypass`, `file-inclusion`, `idor`, `jwt`
- **Topics:** Key takeaways · Two directions of broken access control · WSTG-ATHZ-01 Directory traversal / file include · WSTG-ATHZ-02 Bypassing authorization schema · WSTG-ATHZ-03 Privilege escalation · WSTG-ATHZ-04 IDOR / BOLA · Worked example · Hands-on practice, checklist, references

### [OWASP WSTG: Part 7 - Session Management](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-7-session-management.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/cookie-tossing](cards/vuln/cookie-tossing.md), [vuln/csrf-cross-site-request-forgery](cards/vuln/csrf-cross-site-request-forgery.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/referer-header-and-referrer-policy](cards/vuln/referer-header-and-referrer-policy.md), [vuln/saml-attacks](cards/vuln/saml-attacks.md), [vuln/websocket-attacks](cards/vuln/websocket-attacks.md)
- **Skills:** `ato`, `cookie-security`, `csrf`
- **Topics:** Key takeaways · Life of a session token · WSTG-SESS-01 Session management schema · WSTG-SESS-02 Cookie attributes · WSTG-SESS-03 Session fixation · WSTG-SESS-04 Exposed session variables · WSTG-SESS-05 CSRF · WSTG-SESS-06 Logout · WSTG-SESS-07 Session timeout · WSTG-SESS-08 Session puzzling · WSTG-SESS-09 Session hijacking · Worked example · Hands-on practice, checklist, references

### [OWASP WSTG: Part 8 - Input Validation](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-8-input-validation.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [tool/sqlmap](cards/tool/sqlmap.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/cloud-ssrf](cards/vuln/cloud-ssrf.md), [vuln/command-injection](cards/vuln/command-injection.md), [vuln/crlf-0d-0a](cards/vuln/crlf-0d-0a.md), [vuln/email-injections](cards/vuln/email-injections.md), [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/http-request-smuggling](cards/vuln/http-request-smuggling.md), [vuln/ldap-injection](cards/vuln/ldap-injection.md), [vuln/nosql-injection](cards/vuln/nosql-injection.md), [vuln/orm-injection](cards/vuln/orm-injection.md), [vuln/parameter-pollution](cards/vuln/parameter-pollution.md), [vuln/second-order-injection-sqlmap](cards/vuln/second-order-injection-sqlmap.md), [vuln/server-side-inclusion-edge-side-inclusion-injection](cards/vuln/server-side-inclusion-edge-side-inclusion-injection.md), [vuln/special-http-headers](cards/vuln/special-http-headers.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/ssti-server-side-template-injection](cards/vuln/ssti-server-side-template-injection.md), [vuln/xml-injection](cards/vuln/xml-injection.md), [vuln/xpath-injection](cards/vuln/xpath-injection.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `command-injection`, `crlf`, `email-injection`, `http-smuggling`, `ldap-injection`, `memory-corruption`, `nosql-injection`, `parameter-pollution`, `sqli`, `ssrf`, `ssti`, `xpath-injection`, `xss`, `xxe`
- **Topics:** Key takeaways · The one pattern · WSTG-INPV-01 Reflected XSS · WSTG-INPV-02 Stored XSS · WSTG-INPV-03 HTTP verb tampering · WSTG-INPV-04 HTTP parameter pollution · WSTG-INPV-05 SQL injection · WSTG-INPV-06 LDAP injection · WSTG-INPV-07 XML injection · WSTG-INPV-08 SSI injection · WSTG-INPV-09 XPath injection · WSTG-INPV-10 IMAP/SMTP injection · WSTG-INPV-11 Code injection incl. LFI/RFI · WSTG-INPV-12 Command injection · WSTG-INPV-13 Buffer overflow & format string · WSTG-INPV-14 Incubated (second-order) vulnerability · WSTG-INPV-15 HTTP splitting/smuggling · WSTG-INPV-16 HTTP incoming requests · WSTG-INPV-17 Host header injection · WSTG-INPV-18 SSTI · WSTG-INPV-19 SSRF · Worked example 1 · Worked example 2 · Hands-on practice, checklist, references, tooling

### [OWASP WSTG: Part 9 - Error Handling](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-9-error-handling.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tech/django](cards/tech/django.md), [tech/flask](cards/tech/flask.md), [tech/laravel](cards/tech/laravel.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [tech/spring-actuators](cards/tech/spring-actuators.md), [tech/werkzeug](cards/tech/werkzeug.md), [vuln/sensitive-information-exfiltration](cards/vuln/sensitive-information-exfiltration.md), [vuln/sql-injection](cards/vuln/sql-injection.md)
- **Skills:** `info-and-document-disclosure`, `tech-python-web`
- **Topics:** Key takeaways · How errors leak · WSTG-ERRH-01 Improper error handling · WSTG-ERRH-02 Stack traces · Worked example · Hands-on practice, checklist, references

### [OWASP WSTG: Part 10 - Weak Cryptography](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-10-weak-cryptography.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [vuln/exploiting-__viewstate-knowing-the-secret](cards/vuln/exploiting-__viewstate-knowing-the-secret.md), [vuln/exploiting-__viewstate-parameter](cards/vuln/exploiting-__viewstate-parameter.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/special-http-headers](cards/vuln/special-http-headers.md), [vuln/uuid-insecurities](cards/vuln/uuid-insecurities.md)
- **Skills:** `aspnet`, `cookie-security`, `jwt`
- **Topics:** Key takeaways · Where crypto goes wrong · WSTG-CRYP-01 Weak TLS · WSTG-CRYP-02 Padding oracle · WSTG-CRYP-03 Sensitive info over unencrypted channels · WSTG-CRYP-04 Weak encryption · Worked example · Hands-on practice (CryptoHack, badssl.com), checklist, references

### [OWASP WSTG: Part 11 - Business Logic](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-11-business-logic.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/bypass-payment-process](cards/vuln/bypass-payment-process.md), [vuln/file-upload](cards/vuln/file-upload.md), [vuln/integer-overflow](cards/vuln/integer-overflow.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/parameter-pollution](cards/vuln/parameter-pollution.md), [vuln/race-condition](cards/vuln/race-condition.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/timing-attacks](cards/vuln/timing-attacks.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `business-logic`, `file-upload`, `race-condition`
- **Topics:** Key takeaways · Business-logic mindset · WSTG-BUSL-01 Data validation · WSTG-BUSL-02 Forge requests · WSTG-BUSL-03 Integrity checks · WSTG-BUSL-04 Process timing · WSTG-BUSL-05 Function-use limits · WSTG-BUSL-06 Workflow circumvention · WSTG-BUSL-07 Defenses against misuse · WSTG-BUSL-08 Unexpected file types · WSTG-BUSL-09 Malicious files · Worked example · Hands-on practice, checklist, references

### [OWASP WSTG: Part 12 - Client-side Testing](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-12-client-side.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [tool/dom-invader](cards/tool/dom-invader.md), [vuln/clickjacking](cards/vuln/clickjacking.md), [vuln/client-side-path-traversal](cards/vuln/client-side-path-traversal.md), [vuln/content-security-policy-csp-bypass](cards/vuln/content-security-policy-csp-bypass.md), [vuln/content-spoofing-text-injection](cards/vuln/content-spoofing-text-injection.md), [vuln/cors-bypass](cards/vuln/cors-bypass.md), [vuln/css-injection](cards/vuln/css-injection.md), [vuln/dangling-markup-html-scriptless-injection](cards/vuln/dangling-markup-html-scriptless-injection.md), [vuln/dom-xss](cards/vuln/dom-xss.md), [vuln/oauth-to-account-takeover](cards/vuln/oauth-to-account-takeover.md), [vuln/open-redirect](cards/vuln/open-redirect.md), [vuln/postmessage-vulnerabilities](cards/vuln/postmessage-vulnerabilities.md), [vuln/websocket-attacks](cards/vuln/websocket-attacks.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md), [vuln/xssi-cross-site-script-inclusion](cards/vuln/xssi-cross-site-script-inclusion.md)
- **Skills:** `clickjacking`, `cors`, `csp-bypass`, `open-redirect`, `postmessage`, `websocket`, `xss`, `xssi`
- **Topics:** Key takeaways · Source to sink · WSTG-CLNT-01 DOM XSS · WSTG-CLNT-02 JavaScript execution · WSTG-CLNT-03 HTML injection · WSTG-CLNT-04 Client-side URL redirect · WSTG-CLNT-05 CSS injection · WSTG-CLNT-06 Client-side resource manipulation · WSTG-CLNT-07 CORS · WSTG-CLNT-08 Cross-site flashing · WSTG-CLNT-09 Clickjacking · WSTG-CLNT-10 WebSockets · WSTG-CLNT-11 Web messaging · WSTG-CLNT-12 Browser storage · WSTG-CLNT-13 XSSI · Worked example 1 · Worked example 2 · Hands-on practice, checklist, references

### [OWASP WSTG: Part 13 - API Testing (GraphQL)](../knowledge/3bdo-fathi/owasp-wstg/owasp-wstg-part-13-api-testing.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [tech/swagger-openapi-ui](cards/tech/swagger-openapi-ui.md), [tool/sqlmap](cards/tool/sqlmap.md), [vuln/application-layer-dos](cards/vuln/application-layer-dos.md), [vuln/graphql](cards/vuln/graphql.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `api-misconfig`, `graphql`, `idor`, `rate-limit-bypass`
- **Topics:** Key takeaways · GraphQL's extra attack surface · WSTG-APIT-01 §1 Introspection · §2 Authorization · §3 Injection · §4 DoS via queries · §5 Batching attacks · Beyond GraphQL · Worked example · Series end-to-end summary, hands-on practice, checklist, references


## HTB Academy — 41 modules · web + infra

### [HTB Labs: Part 1 - Getting Started - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-1-getting-started.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/fuzzing](cards/recon/fuzzing.md), [recon/pentesting-methodology](cards/recon/pentesting-methodology.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [vuln/file-upload](cards/vuln/file-upload.md)
- **Skills:** `file-upload`, `info-and-document-disclosure`, `tech-cms-apps`, `web-fuzzing`
- **Topics:** Module specs / key takeaways / exec summary · Getting Started (banner grab) · Service Scanning · SMB share listing · Web Enumeration · Public Exploits · Privilege Escalation · Nibbles Enumeration · Nibbles Initial Foothold · Nibbles privesc · Knowledge Check

### [HTB Labs: Part 2 - File Transfers - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-2-file-transfers.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/04-htb-services-apps-footprinting.md`

### [HTB Labs: Part 3 - Information Gathering (Web Edition) - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-3-information-gathering-web-edition.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [recon/fuzzing](cards/recon/fuzzing.md)
- **Skills:** `bb-doctrine-recon`, `osint-methodology`, `web-fuzzing`, `web2-recon`
- **Topics:** Module spec / key takeaways · Executive summary · WHOIS · Digging DNS · Subdomain brute-forcing · DNS zone transfers · Virtual hosts · Fingerprinting · Creepy crawlies · Web archives · Capstone · Defense / MITRE / detection boilerplate

### [HTB Labs: Part 4 - Footprinting - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-4-footprinting.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/04-htb-services-apps-footprinting.md`

### [HTB Labs: Part 5 - Linux Privilege Escalation - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-5-linux-privilege-escalation.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/05-internal-ad-privesc-pivoting.md`
- **Skills:** `tech-java-jvm`
- **Topics:** Linux privesc enumeration · Environment-based privesc · Permissions-based · Capabilities (getcap, cap_setuid) · Service-based · Containers · Logrotate (logrotten race exploit) · NFS export enumeration (showmount) · Kernel exploit (old Ubuntu 16.04 / 4.4.0-116) · Shared libraries · Recent 0-days · Skills assessment · Defence/MITRE

### [HTB Labs: Part 6 - Login Brute Forcing - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-6-login-brute-forcing.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [vuln/captcha-bypass](cards/vuln/captcha-bypass.md), [vuln/login-bypass](cards/vuln/login-bypass.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md)
- **Skills:** `ato`, `captcha-bypass`, `rate-limit-bypass`
- **Topics:** Key takeaways · Basic HTTP auth (http-get) · Basic auth with separate user/password lists · Login form attacks · Service authentication (SSH/FTP) · Skills assessment 1 · Skills assessment 2 · Login Forms (newer module version) · Custom wordlists · Defense / MITRE

### [HTB Labs: Part 7 - Broken Authentication - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-7-broken-authentication.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [vuln/2fa-bypass](cards/vuln/2fa-bypass.md), [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/idor](cards/vuln/idor.md), [vuln/login-bypass](cards/vuln/login-bypass.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md), [vuln/reset-password](cards/vuln/reset-password.md)
- **Skills:** `ato`, `auth-bypass`, `cookie-security`, `jwt`, `mfa-bypass`, `rate-limit-bypass`
- **Topics:** Key takeaways · Enumerating users · Password attacks · Brute-forcing password reset tokens · Brute-forcing 2FA codes · Vulnerable password reset · Authentication bypass via direct access · Authentication bypass via parameter modification · Session tokens · Skills assessment · Defense / MITRE

### [HTB Labs: Part 8 - Command Injections - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-8-command-injections.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [vuln/command-injection](cards/vuln/command-injection.md), [vuln/proxy-waf-protections-bypass](cards/vuln/proxy-waf-protections-bypass.md)
- **Skills:** `command-injection`, `rce`, `waf-bypass`
- **Topics:** Key takeaways · Detection · Injecting commands · Other injection operators · Identifying filters · Bypassing space filters · Bypassing other blacklisted characters · Bypassing blacklisted commands · Advanced command obfuscation · Skills assessment · Defense / MITRE

### [HTB Labs: Part 9 - File Inclusion - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-9-file-inclusion.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/fuzzing](cards/recon/fuzzing.md), [tech/php-tricks-esp](cards/tech/php-tricks-esp.md), [tech/php-useful-functions-disable_functions-open_basedir-bypass](cards/tech/php-useful-functions-disable_functions-open_basedir-bypass.md), [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/file-upload](cards/vuln/file-upload.md), [vuln/lfi2rce-via-php-filters](cards/vuln/lfi2rce-via-php-filters.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md)
- **Skills:** `file-inclusion`, `file-upload`, `php-disable-functions-bypass`, `rce`, `web-fuzzing`
- **Topics:** Key takeaways · Local file inclusion basics · Basic bypasses · PHP filters · PHP wrappers · Remote file inclusion · LFI and file uploads · Log poisoning · Automated scanning · File inclusion prevention · Skills assessment · Defense / MITRE

### [HTB Labs: Part 10 - Attacking Common Services - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-10-attacking-common-services.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/04-htb-services-apps-footprinting.md`
- **Cards:** [vuln/sql-injection](cards/vuln/sql-injection.md)

### [HTB Labs: Part 11 - Attacking Common Applications - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-11-attacking-common-applications.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/04-htb-services-apps-footprinting.md`
- **Cards:** [tech/wordpress](cards/tech/wordpress.md)
- **Topics:** Application discovery/triage · CMS enumeration · Attacking WordPress · Joomla · Drupal · Tomcat · Jenkins · Splunk · PRTG · osTicket · GitLab · Tomcat CGI (CVE-2019-0232) · Shellshock via /cgi-bin/*.cgi (User-Agent payload) · Thick clients · ColdFusion · IIS tilde (8.3 short name) enumeration · LDAP injection login bypass with `*` wildcard · Web mass assignment · Apps connecting to services · Other notable apps · Capstones · Defense/MITRE/CWE boilerplate (T1190, T1212, T1505.003; CWE-20/284/306)

### [HTB Labs: Part 12 - Active Directory Enumeration & Attacks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-12-active-directory-enumeration-and-attacks.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/05-internal-ad-privesc-pivoting.md`
- **Skills:** `cloud-and-ad`, `command-injection`, `file-upload`, `ntlm-info`, `redteam-mindset`, `tech-infra-appliances`
- **Topics:** External recon & enumeration principles · Initial enumeration of the domain · LLMNR/NBT-NS poisoning from Linux (Responder) + offline NetNTLMv2 cracking (hashcat 5600) · LLMNR/NBT-NS poisoning from Windows (Inveigh PowerShell) ; stop with Stop-Inveigh (Ctrl+C only stops console) · Enumerating & retrieving password policies · Password spraying · Credentialed enumeration from Linux · Credentialed enumeration from Windows · Living off the land · Kerberoasting from Linux (GetUserSPNs.py) and Windows (PowerView Get-DomainSPNTicket / Rubeus), hashcat 13100 · ACL abuse primer · ACL enumeration · ACL abuse tactics chain · DCSync · Privileged access · Bleeding-edge vulns · Miscellaneous misconfigurations · Domain trusts primer · Attacking domain trusts child->parent · Attacking domain trusts cross-forest · Additional AD auditing · Capstone 1 · Capstone 2 · Defence/detection notes

### [HTB Labs: Part 13 - Attacking Enterprise Networks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-13-attacking-enterprise-networks.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/05-internal-ad-privesc-pivoting.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tech/dotnetnuke-dnn](cards/tech/dotnetnuke-dnn.md), [tech/wordpress](cards/tech/wordpress.md), [tool/sqlmap](cards/tool/sqlmap.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/command-injection](cards/vuln/command-injection.md), [vuln/file-upload](cards/vuln/file-upload.md), [vuln/idor](cards/vuln/idor.md), [vuln/server-side-xss-dynamic-pdf](cards/vuln/server-side-xss-dynamic-pdf.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `cloud-and-ad`, `command-injection`, `file-upload`, `idor`, `redteam-mindset`, `subdomain`, `web-fuzzing`, `xss`, `xxe`
- **Topics:** Setup · External information gathering · Service enumeration · Web enumeration & exploitation (vhost-per-app) · Initial access · Post-exploitation · Internal information gathering / pivoting · NFS · Exploitation & priv-esc on Windows host · Lateral movement · Local privesc on Windows · Inveigh on compromised host to catch another user's NetNTLMv2 · AD compromise · Second internal network · Post-exploitation · Defence blueprint / MITRE

### [HTB Labs: Part 14 - Using Web Proxies - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-14-using-web-proxies.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/fuzzing](cards/recon/fuzzing.md), [tech/adobe-coldfusion](cards/tech/adobe-coldfusion.md), [tool/burp-suite](cards/tool/burp-suite.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/command-injection](cards/vuln/command-injection.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md)
- **Skills:** `command-injection`, `cookie-security`, `web-fuzzing`
- **Topics:** Intro · Intercepting web requests · Repeating requests · Encoding/decoding · Proxying tools · Burp Intruder · ZAP Fuzzer (done in Burp) · ZAP Scanner · Skills assessment · Defense / MITRE

### [HTB Labs: Part 15 - Vulnerability Assessment - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-15-vulnerability-assessment.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/pentesting-methodology](cards/recon/pentesting-methodology.md)
- **Skills:** `bb-doctrine-reporting`, `triage-validation`
- **Topics:** Key takeaways · Vulnerability Assessment (Nessus authenticated Windows scan) · OpenVAS skill assessment

### [HTB Labs: Part 16 - Shells & Payloads - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-16-shells-and-payloads.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/04-htb-services-apps-footprinting.md`
- **Cards:** [vuln/file-upload](cards/vuln/file-upload.md)

### [HTB Labs: Part 17 - SQL Injection Fundamentals - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-17-sql-injection-fundamentals.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [tool/sqlmap](cards/tool/sqlmap.md), [vuln/mysql-injection](cards/vuln/mysql-injection.md), [vuln/mysql-ssrf](cards/vuln/mysql-ssrf.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/sql-login-bypass](cards/vuln/sql-login-bypass.md)
- **Skills:** `sqli`
- **Topics:** Key takeaways · MySQL client · Intro to MySQL / SQL statements · Query results · SQL operators · Subverting query logic · Using comments · Union clause · Union injection · Database enumeration · Reading files · Writing files · Skills assessment · Defense / MITRE

### [HTB Labs: Part 18 - SQLMap Essentials - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-18-sqlmap-essentials.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [tool/sqlmap](cards/tool/sqlmap.md), [vuln/mysql-injection](cards/vuln/mysql-injection.md), [vuln/proxy-waf-protections-bypass](cards/vuln/proxy-waf-protections-bypass.md), [vuln/second-order-injection-sqlmap](cards/vuln/second-order-injection-sqlmap.md), [vuln/sql-injection](cards/vuln/sql-injection.md)
- **Skills:** `sqli`, `waf-bypass`
- **Topics:** Key takeaways · SQLi types · Running SQLMap on an HTTP request · Cookie injection · JSON body · Attack tuning · Database enumeration · Advanced enumeration · Bypassing protections · OS exploitation · Skills assessment · Defense / MITRE

### [HTB Labs: Part 19 - Password Attacks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-19-password-attacks.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/06-passwords-bof-wireless.md`
- **Cards:** [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/reset-password](cards/vuln/reset-password.md)
- **Skills:** `api-misconfig`, `cloud-and-ad`, `jwt`
- **Topics:** Module setup · Network Services · Password Mutations · Password Reuse / Default Passwords · Attacking SAM · Attacking LSASS · Attacking AD & NTDS.dit · Credential Hunting in Windows · Credential Hunting in Linux · Passwd/Shadow/Opasswd · Pass the Hash · Pass the Ticket (Windows) · Pass the Ticket (Linux) · Protected Files / Archives · Capstone & Lab Medium/Hard · Defense/MITRE

### [HTB Labs: Part 20 - Server-side Attacks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-20-server-side-attacks.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [vuln/cloud-ssrf](cards/vuln/cloud-ssrf.md), [vuln/jinja2-ssti](cards/vuln/jinja2-ssti.md), [vuln/server-side-inclusion-edge-side-inclusion-injection](cards/vuln/server-side-inclusion-edge-side-inclusion-injection.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/ssti-server-side-template-injection](cards/vuln/ssti-server-side-template-injection.md), [vuln/xslt-server-side-injection-extensible-stylesheet-language-transformations](cards/vuln/xslt-server-side-injection-extensible-stylesheet-language-transformations.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `ssi-esi-injection`, `ssrf`, `ssti`, `xml-injection`, `xxe`
- **Topics:** Key takeaways · Identifying SSRF · Exploiting SSRF · Blind SSRF · Identifying SSTI · Exploiting SSTI – Jinja2 · Exploiting SSTI – Twig · Exploiting SSI injection · Exploiting XSLT injection · Skills assessment · Defense / MITRE

### [HTB Labs: Part 21 - Windows Privilege Escalation - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-21-windows-privilege-escalation.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/05-internal-ad-privesc-pivoting.md`
- **Skills:** `command-injection`, `rce`
- **Topics:** Situational awareness · Initial enumeration · Communication with processes · SeImpersonate / SeAssignPrimaryToken (MSSQL xp_cmdshell shell -> potato) · SeDebugPrivilege (procdump LSASS -> mimikatz) · SeTakeOwnershipPrivilege (enable priv, takeown, icacls) · Windows built-in groups · UAC bypass via DLL hijack of auto-elevating binary (SystemPropertiesAdvanced / srrstr.dll, UACME) · Weak permissions · Kernel exploits · Vulnerable third-party services · Credential hunting · Further credential theft · Interacting with users · Pillaging · Misc · Capstones · MITRE T1548.002, T1543.003, T1134, T1053.005; CWE-269/428/732; Sysmon detections

### [HTB Labs: Part 22 - Pivoting, Tunneling, and Port Forwarding - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-22-pivoting-tunneling-and-port-forwarding.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/05-internal-ad-privesc-pivoting.md`
- **Topics:** Lab access conventions (ssh / xfreerdp) · Networking behind pivoting · Dynamic port forwarding with SSH + SOCKS + proxychains (counting NICs via /sys/class/net) · Remote/reverse port forwarding with SSH (pivot host IP choice, handler on 0.0.0.0) · Meterpreter tunneling · Socat redirection with reverse shell and bind shell (no SSH required) · SSH for Windows · sshuttle transparent pivoting · Web server pivoting with rpivot (Python 2.7 only; skipped) · Windows netsh portproxy forwarding · DNS tunneling with dnscat2 (+ PowerShell client) · SOCKS5 tunneling with Chisel · ICMP tunneling with ptunnel-ng (skipped; binary incompat) · Capstone · MITRE T1090.001/.002, T1572; detections (DPI for tunnels, sustained SSH/SOCKS, host firewalls)

### [HTB Labs: Part 23 - API Attacks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-23-api-attacks.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [tech/swagger-openapi-ui](cards/tech/swagger-openapi-ui.md), [vuln/cors-bypass](cards/vuln/cors-bypass.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/reset-password](cards/vuln/reset-password.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `api-misconfig`, `ato`, `idor`, `rate-limit-bypass`, `ssrf`
- **Topics:** Key takeaways · API Attacks intro · API1 Broken Object Level Authorization · API2 Broken Authentication · API3 Broken Object Property Level Authorization · API4 Unrestricted Resource Consumption · API5 Broken Function Level Authorization · API6 Unrestricted Access to Sensitive Business Flows · API7 Server Side Request Forgery · API8 Security Misconfiguration · API9 Improper Inventory Management · API10 Unsafe Consumption of APIs · Capstone

### [HTB Labs: Part 24 - Introduction to Penetration Testing - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-24-introduction-to-penetration-testing.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/pentesting-methodology](cards/recon/pentesting-methodology.md)
- **Skills:** `bb-doctrine-reporting`, `redteam-mindset`
- **Topics:** Key takeaways · Test types · Areas and domains of testing · Ethics · Cloud security testing · Physical security testing · Social engineering

### [HTB Labs: Part 25 - Network Enumeration with Nmap - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-25-network-enumeration-with-nmap.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/04-htb-services-apps-footprinting.md`
- **Topics:** Defense blueprint / MITRE (T1595.001, T1046, T1018)

### [HTB Labs: Part 26 - Attacking Web Applications with Ffuf - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-26-attacking-web-applications-with-ffuf.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [tool/web-tool-wfuzz](cards/tool/web-tool-wfuzz.md), [vuln/web-vulnerabilities-methodology](cards/vuln/web-vulnerabilities-methodology.md)
- **Skills:** `subdomain`, `web-fuzzing`, `web2-recon`
- **Topics:** Key takeaways · Directory Fuzzing · Page Fuzzing · Recursive Fuzzing · Sub-domain Fuzzing · Filtering Results (VHost fuzzing) · Parameter Fuzzing · Parameter Fuzzing · Capstone

### [HTB Labs: Part 27 - Hacking WordPress - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-27-hacking-wordpress.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/fuzzing](cards/recon/fuzzing.md), [tech/wordpress](cards/tech/wordpress.md), [vuln/file-inclusion](cards/vuln/file-inclusion.md)
- **Skills:** `file-inclusion`, `tech-cms-apps`, `web-fuzzing`
- **Topics:** Key takeaways · WordPress Structure / directory listing · User Enumeration · Login / XML-RPC · WPScan Enumeration · Exploiting a Vulnerable Plugin · Attacking WordPress Users · RCE via Theme Editor · Capstone

### [HTB Labs: Part 28 - Cross-Site Scripting (XSS) - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-28-cross-site-scripting-xss.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [vuln/content-security-policy-csp-bypass](cards/vuln/content-security-policy-csp-bypass.md), [vuln/dom-xss](cards/vuln/dom-xss.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md), [vuln/xss-information-exfiltration-payload](cards/vuln/xss-information-exfiltration-payload.md)
- **Skills:** `cookie-security`, `csp-bypass`, `xss`
- **Topics:** Key takeaways · Stored XSS (to-do app) · Reflected XSS · DOM XSS · XSS Discovery · Phishing · Session Hijacking (blind XSS) · Capstone

### [HTB Labs: Part 29 - File Upload Attacks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-29-file-upload-attacks.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [vuln/file-upload](cards/vuln/file-upload.md), [vuln/lfi2rce-via-php-filters](cards/vuln/lfi2rce-via-php-filters.md), [vuln/svg-sanitizer-bypasses](cards/vuln/svg-sanitizer-bypasses.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `file-upload`, `rce`, `xxe`
- **Topics:** Key takeaways · Absent Validation · Upload Exploitation · Client-Side Validation · Blacklist Filters · Whitelist Filters · Type Filters · Limited File Uploads · Capstone

### [HTB Labs: Part 30 - Web Attacks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-30-web-attacks.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/command-injection](cards/vuln/command-injection.md), [vuln/csrf-cross-site-request-forgery](cards/vuln/csrf-cross-site-request-forgery.md), [vuln/http-request-smuggling](cards/vuln/http-request-smuggling.md), [vuln/idor](cards/vuln/idor.md), [vuln/reset-password](cards/vuln/reset-password.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `api-misconfig`, `ato`, `command-injection`, `idor`, `xxe`
- **Topics:** Key takeaways (as stated) · HTTP Verb Tampering (auth bypass) · Bypassing Security Filters · Mass IDOR Enumeration · Bypassing Encoded References · IDOR in Insecure APIs · Chaining IDOR Vulnerabilities · Local File Disclosure (XXE) · Advanced File Disclosure · Blind Data Exfiltration · Capstone

### [HTB Labs: Part 31 - Session Security - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-31-session-security.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/csrf-cross-site-request-forgery](cards/vuln/csrf-cross-site-request-forgery.md), [vuln/hacking-with-cookies](cards/vuln/hacking-with-cookies.md), [vuln/open-redirect](cards/vuln/open-redirect.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md)
- **Skills:** `ato`, `cookie-security`, `csrf`, `open-redirect`, `xss`
- **Topics:** Key takeaways · Session identifier type · Session Fixation · Obtaining Session Identifiers without User Interaction · Cross-Site Scripting · CSRF · CSRF (POST-based) · XSS & CSRF Chaining · Exploiting Weak CSRF Tokens · Open Redirect · Capstone

### [HTB Labs: Part 32 - Cracking Passwords with Hashcat - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-32-cracking-passwords-with-hashcat.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/06-passwords-bof-wireless.md`
- **Cards:** [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/reset-password](cards/vuln/reset-password.md)
- **Skills:** `jwt`, `sqli`
- **Topics:** Hashcat overview and basic MD5 generation · Identifying hashes · Hashcat overview · Rules · Cracking common hashes · Wireless handshakes · Capstone

### [HTB Labs: Part 33 - Using the Metasploit Framework - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-33-using-the-metasploit-framework.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/04-htb-services-apps-footprinting.md`

### [HTB Labs: Part 34 - Using CrackMapExec - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-34-using-crackmapexec.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/05-internal-ad-privesc-pivoting.md`
- **Skills:** `ato`, `rate-limit-bypass`
- **Topics:** CME basics · Basic SMB recon (host name, domain, OS build, SMB signing) · NULL/anonymous sessions · ASREPRoast (ldap `--asreproast`, hashcat 18200) · GPP passwords (`-M gpp_password`) · Working with modules (`-M user-desc`, logs in ~/.nxc/logs) · MSSQL enumeration/attacks · Kerberoasting (ldap `--kerberoasting`, hashcat 13100, /etc/hosts for DC FQDN) · SMB spidering (`--spider <share> --pattern`, `-M spider_plus`, `--get-file`) · Proxychains with CME · Stealing hashes · Mapping/enumeration with SMB · LDAP & RDP enumeration · Local admin token filter · WinRM/SMB/SSH exec (`-x` cmd, `-X` PowerShell), SSH key-file auth, exfil via SMB share · Finding secrets · C2 sessions + BloodHound integration (skipped in post) · Popular modules · Vulnerability scan modules · Custom CME modules, additional functionality, CMEDB (skipped) · Kerberos auth · Capstone · Defence

### [HTB Labs: Part 35 - Stack-Based Buffer Overflows on Linux x86 - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-35-stack-based-buffer-overflows-on-linux-x86.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/06-passwords-bof-wireless.md`
- **Skills:** `memory-corruption`
- **Topics:** Intro · Take Control of EIP · Determine length for shellcode · Identification of bad characters · Generating shellcode · Capstone leave_msg

### [HTB Labs: Part 36 - Stack-Based Buffer Overflows on Windows x86 - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-36-stack-based-buffer-overflows-on-windows-x86.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/06-passwords-bof-wireless.md`
- **Skills:** `memory-corruption`
- **Topics:** Debugging Windows programs · Fuzzing parameters · Controlling EIP · Identifying bad characters · Finding a return instruction · Jumping to shellcode · Remote fuzzing · Remote exploitation · Capstone win32bof.exe

### [HTB Labs: Part 37 - Attacking Wi-Fi Protected Setup (WPS) - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-37-attacking-wifi-protected-setup-wps.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/06-passwords-bof-wireless.md`
- **Topics:** WPS reconnaissance · Online PIN brute force with reaver (PIN split design flaw · Null/empty PIN test (`-p " "`), partial-PIN completion (`-p 8487`) · Secured APs · Multiple pre-defined PINs · Vendor lookup via OUI (`grep -i "F8-CE-72" /var/lib/ieee-data/oui.txt`) · Pixie Dust (offline, weak PRNG nonces) · Push Button Configuration · Capstone

### [HTB Labs: Part 38 - Web Fuzzing - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-38-web-fuzzing.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [tool/web-tool-wfuzz](cards/tool/web-tool-wfuzz.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `subdomain`, `web-fuzzing`, `web2-recon`
- **Topics:** Key takeaways · Directory and File Fuzzing · Recursive Fuzzing · Parameter and Value Fuzzing · Virtual Host and Subdomain Fuzzing · Filtering Fuzzing Output · Validating Findings · API Fuzzing · Capstone

### [HTB Labs: Part 39 - Web Service & API Attacks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-39-web-service-and-api-attacks.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/03-htb-web.md`
- **Cards:** [tool/sqlmap](cards/tool/sqlmap.md), [vuln/command-injection](cards/vuln/command-injection.md), [vuln/dotnet-soap-wsdl-client-exploitation](cards/vuln/dotnet-soap-wsdl-client-exploitation.md), [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/file-upload](cards/vuln/file-upload.md), [vuln/regular-expression-denial-of-service-redos](cards/vuln/regular-expression-denial-of-service-redos.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md), [vuln/xxe-xee-xml-external-entity](cards/vuln/xxe-xee-xml-external-entity.md)
- **Skills:** `api-misconfig`, `command-injection`, `sqli`, `ssrf`, `xxe`
- **Topics:** Key takeaways · Web Service & API Attacks (WSDL) · SOAPAction Spoofing · Command Injection · Information Disclosure (with a twist of SQLi) · Arbitrary File Upload · Local File Inclusion · Cross-Site Scripting · Server-Side Request Forgery · Regular Expression DoS · XML External Entity Injection · Capstone

### [HTB Labs: Part 40 - Wi-Fi Penetration Testing Basics - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-40-wifi-penetration-testing-basics.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/06-passwords-bof-wireless.md`
- **Topics:** Wi-Fi interfaces · Interface modes · Aircrack-ng essentials · Connecting to Wi-Fi · Finding hidden SSIDs · Bypassing MAC filtering · Capstone

### [HTB Labs: Part 41 - Wired Equivalent Privacy (WEP) Attacks - Full Solutions](../knowledge/3bdo-fathi/htb-academy/htb-academy-part-41-wired-equivalent-privacy-wep-attacks.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/06-passwords-bof-wireless.md`
- **Topics:** WEP encryption internals · Finding IVs in Wireshark (802.11 Data -> WEP parameters) · ARP request replay attack (`aireplay-ng -3`) to generate IVs, then aircrack-ng on the capture · Fragmentation attack (`-5`) -> PRGA .xor -> packetforge-ng forged ARP -> interactive replay (`-2`) + `-3` · KoreK chopchop (`-4`) -> .xor + decrypted cap (tcpdump to read client/AP IPs) -> packetforge-ng -> replay · Additional cracking · Capstone


## eCPPT v3 — 10 parts · infra / web / client-side

### [eCPPT Deep-Dive: Part 1 - System Security & x86 Assembly Fundamentals](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-1-system-security-x86-assembly.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Topics:** CPU internals / fetch-decode-execute cycle · IA-32 register file · EFLAGS · Process virtual memory (32-bit 4 GB) · Stack anatomy · Prologue/epilogue · Calling conventions · Endianness · Debugger tooling · Attack-chain notes

### [eCPPT Deep-Dive: Part 2 - Exploit Development: Stack-Based & SEH Buffer Overflows](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-2-exploit-development-buffer-overflows.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Topics:** Stack BOF mechanics (strcpy/strcat/gets/scanf unbounded, overwrite saved EIP) · 6-step lifecycle · Step 1 network fuzzing · Step 2 offset · Step 3 verify · Step 4 bad chars · Step 5 gadget · Step 6 shellcode · SEH overflow · Mitigations/bypass table · Chain

### [eCPPT Deep-Dive: Part 3 - Network Penetration Testing: Discovery, Enumeration & Network Attacks](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-3-network-penetration-testing.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Skills:** `ntlm-info`, `tech-infra-appliances`
- **Topics:** Multi-layer host discovery · Nmap wire mechanics · Two-phase scanning methodology (fast all-port then targeted -sC -sV -O) · Deep protocol enumeration · MITM · Defence/firewall evasion · Chain links to Part 4 (AD), Part 6 (lateral), Part 8 (web ports found)

### [eCPPT Deep-Dive: Part 4 - Active Directory Pentesting: Kerberos, Domain Attacks & Persistence](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-4-active-directory-penetration-testing.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Skills:** `cloud-and-ad`, `m365-entra-attack`, `ntlm-info`
- **Topics:** AD architecture · Domain enumeration with PowerView; BloodHound/SharpHound attack-path graphs · Kerberos 5-step flow · Kerberoasting; AS-REP roasting (DONT_REQ_PREAUTH) · Credential replay · Persistence · Chain

### [eCPPT Deep-Dive: Part 5 - Windows & Linux Privilege Escalation Playbook](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-5-privilege-escalation-playbook.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Skills:** `id`
- **Topics:** Windows · Windows · Windows · Windows · Linux · Linux · Linux · Linux · Linux · Chain

### [eCPPT Deep-Dive: Part 6 - Lateral Movement, Pivoting & Network Port Forwarding](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-6-lateral-movement-and-pivoting.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Skills:** `ssrf`
- **Topics:** Dual-homed pivot concept; multi-tier topology (DMZ -> internal -> DB enclave, double pivot) · SSH forwarding trifecta · Ligolo-ng layer-3 TUN pivoting vs layer-7 SOCKS limitations · Chisel reverse SOCKS over HTTP/WebSocket · Windows lateral movement · Chain links to Parts 4, 5, 7, 2

### [eCPPT Deep-Dive: Part 7 - Command and Control (C2): Architecture, Frameworks & Infrastructure](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-7-command-and-control-c2.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Topics:** C2 taxonomy · Multi-tier redirector infrastructure (disposable edge, hidden team server on WireGuard) · Apache mod_rewrite redirector filtering (UA + URI match, else 302 to benign site) · Beacon timing and jitter · Domain fronting (SNI vs Host header split over CDN) · Framework matrix · Empire/Starkiller operations · Blue-team detection · Malleable profiles (traffic mimicry of O365/GA)

### [eCPPT Deep-Dive: Part 8 - Web Application Pentesting: OWASP WSTG & Critical Flaws](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-8-web-application-penetration-testing.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Cards:** [vuln/command-injection](cards/vuln/command-injection.md), [vuln/file-inclusion](cards/vuln/file-inclusion.md), [vuln/file-upload](cards/vuln/file-upload.md), [vuln/lfi2rce-via-php-filters](cards/vuln/lfi2rce-via-php-filters.md)
- **Topics:** OWASP WSTG v4.2 lifecycle · SQL injection · Manual MySQL/MariaDB union workflow; sqlmap automation · LFI · File upload defense/evasion matrix; exiftool polyglots · OS command injection evasion (separators, ${IFS}, quote/wildcard tricks) · Attack-chain tie-ins · References

### [eCPPT Deep-Dive: Part 9 - Client-Side Attacks: Weaponization & Phishing Delivery](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-9-client-side-attacks.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Skills:** `content-spoofing`, `dangling-markup`
- **Topics:** Inbound vs outbound vector · Pipeline · Social-engineering psychology (Cialdini) · Target OSINT · GoPhish campaign flow · Email auth records · VBA macros · HTA attacks · HTML smuggling · MOTW (Zone.Identifier=3 ADS) bypass · Chain

### [eCPPT Deep-Dive: Part 10 - PowerShell for Pentesters: Offensive Ops & AMSI Evasion](../knowledge/3bdo-fathi/ecppt-v3/ecppt-v3-part-10-powershell-for-pentesters.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Topics:** Living-off-the-land PowerShell; typed-object pipeline · Execution policy and WMI/CIM enumeration · In-memory download cradles (IEX + WebClient / Invoke-WebRequest / proxy-aware) · PowerSploit ecosystem · AMSI architecture · AMSI memory patching via VirtualProtect (x64 `B8 57 00 07 80 C3` = mov eax,0x80070057; ret) · AST obfuscation (Invoke-Obfuscation) vs Script Block Logging EID 4104 · Chain to Parts 4, 5, 7, 9


## OSINT Techniques — 24 chapters · recon

### [OSINT Techniques: Chapter 1 - Prepare Your Computer](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-1.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Skills:** `bb-browser-ops`, `offensive-osint`, `osint-methodology`
- **Topics:** Key takeaways · Architectural workflow · 1. Workstation hardware & host OS hygiene · 2. Deep browser hardening & user.js · 3. Extension architecture & anti-fingerprinting · 4. Network layer · 5. Sock puppet engineering & persona lifecycle · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 2 - Linux Investigation VMs](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-2.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Skills:** `evidence-hygiene`, `osint-methodology`
- **Topics:** Key takeaways · Architecture · 1. Hypervisor choice · 2. Snapshot strategy (Golden Master) · 3. Automated toolchain provisioning · 4. Modern distributions · 5. Python env management · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 3 - Search Engines](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-3.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tech/git](cards/tech/git.md), [tech/uncovering-cloudflare](cards/tech/uncovering-cloudflare.md)
- **Skills:** `info-and-document-disclosure`, `offensive-osint`, `web2-recon`
- **Topics:** Key takeaways · Workflow · 1. Google dorking matrix · 2. High-impact dork categories · 3. Cross-engine analysis · 4. Wayback CDX API mining · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 4 - Facebook OSINT](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-4.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [vuln/idor](cards/vuln/idor.md)
- **Skills:** `offensive-osint`, `osint-methodology`
- **Topics:** Key takeaways · Workflow · 1. Social Graph & UID resolution · 2. Legacy mobile endpoints (mbasic) · 3. Automated profile scraper · 4. Triangulating locked profiles · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 5 - Twitter / X OSINT](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-5.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md)
- **Skills:** `offensive-osint`, `osint-methodology`
- **Topics:** Key takeaways · Workflow · 1. Advanced search operators · 2. Geospatial radius triangulation · 3. Client-source attribution · 4. Reconstructing deleted tweets · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 6 - Instagram, LinkedIn & Others](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-6.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md)
- **Skills:** `enterprise-vpn-attack`, `offensive-osint`, `okta-attack`, `osint-methodology`
- **Topics:** Key takeaways · Workflow · 1. LinkedIn X-Ray dorking · 2. Mining job postings for infrastructure intel · 3. Instagram media & metadata exfiltration · 4. Badge analysis & visual credential harvesting · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 7 - Online Communities](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-7.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/database-leaks](cards/recon/database-leaks.md), [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [vuln/uuid-insecurities](cards/vuln/uuid-insecurities.md)
- **Topics:** Key takeaways · Workflow · 1. Reddit OSINT & deleted-comment recovery · 2. Discord recon & snowflake forensics · 3. Telegram scraping & forward tracing · 4. Dark web & breach-forum monitoring · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 8 - Email Addresses](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-8.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/database-leaks](cards/recon/database-leaks.md), [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md), [vuln/sensitive-information-exfiltration](cards/vuln/sensitive-information-exfiltration.md)
- **Skills:** `email-injection`
- **Topics:** Key takeaways · Workflow · 1. Direct SMTP verification · 2. Gravatar MD5 exploitation · 3. Holehe registration discovery · 4. Breach DB pivoting & password intelligence · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 9 - Usernames](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-9.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/fuzzing](cards/recon/fuzzing.md), [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md)
- **Skills:** `offensive-osint`, `web-fuzzing`
- **Topics:** Key takeaways · Workflow · 1. WhatsMyName standard · 2. CLI toolchains · 3. Username permutation generator · 4. Cross-platform avatar & bio clustering · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 10 - People Search Engines](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-10.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Skills:** `osint-methodology`
- **Topics:** Key takeaways · Workflow · 1. People search engines · 2. County property assessor & deed databases · 3. Voter registration mining · 4. Opt-out protocols · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 11 - Telephone Numbers](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-11.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Skills:** `osint-methodology`, `phone-number-injection`
- **Topics:** Key takeaways · Workflow · 1. E.164 & carrier identification · 2. HLR lookups & VoIP detection · 3. PhoneInfoga · 4. Messaging address-book syncing · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 12 - Online Maps & GEOINT](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-12.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Skills:** `osint-methodology`
- **Topics:** Key takeaways · Workflow · 1. Solar chronolocation · 2. Multi-provider satellite platforms · 3. Overpass Turbo OSM dorking · 4. Ground-level artefact triangulation · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 13 - Documents & Metadata](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-13.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [vuln/file-upload](cards/vuln/file-upload.md), [vuln/pdf-injection](cards/vuln/pdf-injection.md), [vuln/server-side-xss-dynamic-pdf](cards/vuln/server-side-xss-dynamic-pdf.md)
- **Skills:** `info-and-document-disclosure`, `pdf-injection`
- **Topics:** Key takeaways · Workflow · 1. ExifTool deep extraction · 2. Office Open XML dissection · 3. PDF object-stream forensics · 4. Flawed redaction exploit · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 14 - Photographs & Reverse Image Search](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-14.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [vuln/file-upload](cards/vuln/file-upload.md)
- **Skills:** `osint-methodology`
- **Topics:** Key takeaways · Workflow · 1. Reverse image engine comparison · 2. Biometric facial recognition (PimEyes, FaceCheck.id) · 3. GPS extraction via ExifTool · 4. Error Level Analysis · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 15 - Video Analysis & Forensics](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-15.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Skills:** `osint-methodology`
- **Topics:** Key takeaways · Workflow · 1. yt-dlp stream mining · 2. FFmpeg scene-change extraction · 3. Acoustic blast-distance · 4. ENF chronolocation · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 16 - Domain Names & DNS](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-16.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tech/django](cards/tech/django.md), [tech/uncovering-cloudflare](cards/tech/uncovering-cloudflare.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/domain-subdomain-takeover](cards/vuln/domain-subdomain-takeover.md)
- **Skills:** `enterprise-vpn-attack`, `subdomain`, `web2-recon`
- **Topics:** Key takeaways · Workflow · 1. Authoritative DNS parsing via dig · 2. CT log mining via crt.sh · 3. Automated subdomain pipeline · 4. DNS zone transfer (AXFR) testing · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 17 - IP Addresses & Networks](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-17.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [recon/reconnaissance-and-threat-intelligence-apis](cards/recon/reconnaissance-and-threat-intelligence-apis.md), [tech/uncovering-cloudflare](cards/tech/uncovering-cloudflare.md)
- **Skills:** `web2-recon`
- **Topics:** Key takeaways · Workflow · 1. BGP & ASN interrogation · 2. Passive recon via Shodan CLI · 3. JARM fingerprinting · 4. Origin-IP discovery behind Cloudflare/reverse proxies · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 18 - Government & Corporate Records](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-18.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md)
- **Skills:** `osint-methodology`
- **Topics:** Key takeaways · Workflow · 1. OpenCorporates API · 2. SEC EDGAR mining · 3. Maritime bills of lading · 4. Court dockets · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 19 - Custom Python Tools](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-19.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [vuln/registration-vulnerabilities](cards/vuln/registration-vulnerabilities.md)
- **Skills:** `m365-entra-attack`, `rate-limit-bypass`, `web2-recon`
- **Topics:** Key takeaways · Workflow · 1. Sync vs async · 2. Production async scraper · 3. Tor circuit rotation via stem · 4. Maltego entity CSV · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 20 - API Sniffing & Web Exploitation](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-20.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [vuln/graphql](cards/vuln/graphql.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/idor](cards/vuln/idor.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `api-misconfig`, `graphql`, `idor`, `jwt`
- **Topics:** Key takeaways · Workflow · 1. Intercepting hidden REST APIs · 2. Copy as cURL & CLI pipelines · 3. jq processing · 4. GraphQL introspection · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 21 - Android Emulation for OSINT](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-21.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `apk-redteam-pipeline`, `rate-limit-bypass`
- **Topics:** Key takeaways · Workflow · 1. Emulation platforms · 2. Burp CA into system store · 3. Frida pinning bypass · 4. Spoofing telemetry · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 22 - Recon-ng](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-22.md)
- **Relevance:** `osint-recon` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md)
- **Skills:** `osint-methodology`, `web2-recon`
- **Topics:** Key takeaways · Workflow · 1. Workspace & DB schema · 2. Marketplace & modules · 3. Chained workflow · 4. Report generation · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 23 - Radio Frequency & SIGINT](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-23.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Topics:** Key takeaways · Workflow · 1. RTL-SDR v4 hardware · 2. ADS-B via dump1090 · 3. AIS via rtl-ais · 4. Bypassing flight censorship · Real-world case · Defensive countermeasures · Cheat-sheet

### [OSINT Techniques: Chapter 24 - OSINT Workflow & Investigative Reporting](../knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-24.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Skills:** `bb-doctrine-reporting`, `evidence-hygiene`, `report-writing`, `triage-validation`
- **Topics:** Key takeaways · Workflow · 1. Intelligence cycle table · 2. Evidence preservation · 3. Cognitive biases & ACH · 4. BLUF executive report · Real-world case · Series conclusion · Cheat-sheet


## AppSec / DevSecOps — 12 parts · code review, threat modelling, CI/CD

### [Application Security & DevSecOps: Part 1 - Introduction & Roadmap](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-1-introduction-and-roadmap.md)
- **Relevance:** `appsec-code-review` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [tool/code-review-tools](cards/tool/code-review-tools.md), [vuln/dependency-confusion](cards/vuln/dependency-confusion.md)
- **Skills:** `security-review`, `supply-chain-attack-recon`
- **Topics:** Key Takeaways · Where will you be by the end · Who is this series for · What do the big terms mean · Why does security shift left · Roadmap · How security fits across the SDLC · Where each tool runs in the pipeline · What this looks like in code · Culture · Tool landscape table · Frameworks · Capstone

### [Application Security & SecOps: Module 1 - Introduction to Application Security Engineering](../knowledge/3bdo-fathi/appsec-devsecops/appsec-secops-module-1-introduction.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Skills:** `bb-js-drift-check`
- **Topics:** Key Takeaways · Defining AppSec · AppSec Engineer vs Penetration Tester · Development Methodologies · Understanding the SDLC · Transition to SSDLC · The three core tool families · The Course Ahead · References (OWASP ASVS/SAMM, NIST SSDF, Microsoft SDL, OWASP DevSecOps Guideline, OSI model, Cyber3rb course)

### [Application Security & DevSecOps: Part 2 - Threat Modeling with STRIDE and Threat Canvas](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-2-threat-modeling.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/clickjacking](cards/vuln/clickjacking.md), [vuln/cloud-ssrf](cards/vuln/cloud-ssrf.md), [vuln/file-upload](cards/vuln/file-upload.md), [vuln/reset-password](cards/vuln/reset-password.md), [vuln/sql-injection](cards/vuln/sql-injection.md)
- **Skills:** `ato`, `clickjacking`, `file-upload`, `sqli`
- **Topics:** Key Takeaways · What is threat modeling · Why bother (business case) · Where it sits in the SDLC · Building blocks & DFD · DFD notation at a glance · Frameworks · STRIDE in depth · Worked example · Score & prioritise · Threat libraries · Threat modeling at DevOps speed · Threats → security requirements · Good practice & pitfalls · Hands-on practice, FAQ, references (OWASP TM cheat sheet, NIST SP 800-154, PASTA paper, Shostack)

### [Application Security & DevSecOps: Part 3 - Hands-On Threat Modeling with Threat Dragon](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-3-threat-dragon.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [tech/nginx](cards/tech/nginx.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/http-request-smuggling](cards/vuln/http-request-smuggling.md), [vuln/idor](cards/vuln/idor.md), [vuln/rate-limit-bypass](cards/vuln/rate-limit-bypass.md), [vuln/timing-attacks](cards/vuln/timing-attacks.md), [vuln/webhook-security](cards/vuln/webhook-security.md)
- **Skills:** `business-logic`, `idor`, `rate-limit-bypass`
- **Topics:** Key Takeaways · STRIDE from the attacker's side · Tampering, concretely · What is Threat Dragon · Setting it up · Worked example · Good practice & pitfalls

### [Application Security & DevSecOps: Part 4 - DevSecOps, CI/CD and the Top 10 CI/CD Security Risks](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-4-devsecops-cicd.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [tech/artifactory-hacking-guide](cards/tech/artifactory-hacking-guide.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tech/git](cards/tech/git.md), [tool/code-review-tools](cards/tool/code-review-tools.md), [vuln/dependency-confusion](cards/vuln/dependency-confusion.md)
- **Skills:** `dependency-confusion`, `supply-chain-attack-recon`, `tech-saas-devtools`
- **Topics:** Key Takeaways · What is DevSecOps · Speed / security / quality balance triangle · Why you need it · Key principles · Tool landscape · CI/CD meaning · Pipeline as a train · OWASP Top 10 CI/CD Security Risks · Real-world incidents

### [Application Security & DevSecOps: Part 5 - The DevOps Pipeline, Version Control and Secret Scanning](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-5-pipeline-version-control.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [recon/wide-source-code-search](cards/recon/wide-source-code-search.md), [tech/git](cards/tech/git.md)
- **Skills:** `info-and-document-disclosure`, `supply-chain-attack-recon`, `token-scan`
- **Topics:** Key Takeaways · What is a pipeline (and automation) · Why a team needs source-code storage · What version control gives · Branching strategies · Git vs SVN · GitHub vs GitLab · Security concerns of a Git repo · The secret-in-history trap · Finding it · Fixing it properly · Preventing it · Keep secrets out · Harden the repository · Hands-on

### [Application Security & DevSecOps: Part 6 - Dependency Management and Supply-Chain Risk](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-6-dependency-management.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [tech/artifactory-hacking-guide](cards/tech/artifactory-hacking-guide.md), [vuln/dependency-confusion](cards/vuln/dependency-confusion.md), [vuln/jndi-java-naming-and-directory-interface-and-log4shell](cards/vuln/jndi-java-naming-and-directory-interface-and-log4shell.md)
- **Skills:** `dependency-confusion`, `rce`, `supply-chain-attack-recon`
- **Topics:** Key Takeaways · Are you really writing your own code · What is a dependency manager · Internal vs external dependencies · Core concerns · Why the blast radius is so large · Case study Log4Shell (CVE-2021-44228) · How to defend · Hands-on TryHackMe Intro to Pipeline Automation

### [Application Security & DevSecOps: Part 7 - Testing, Security Testing and the SAST/DAST/IAST/RASP Landscape](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-7-testing-security-testing.md)
- **Relevance:** `appsec-code-review` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [tool/code-review-tools](cards/tool/code-review-tools.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/idor](cards/vuln/idor.md), [vuln/proxy-waf-protections-bypass](cards/vuln/proxy-waf-protections-bypass.md), [vuln/sql-injection](cards/vuln/sql-injection.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `business-logic`, `idor`, `security-review`, `waf-bypass`
- **Topics:** Key Takeaways · What "testing" means · Unit testing · Integration testing · Regression testing · What SAST checks · SAST as a security gate · How DAST differs · SAST vs DAST vs IAST vs RASP · Which to run where · Tools you'll see · How controls layer across the SDLC · Do tools replace a pentester · Wiring tools into the pipeline · What the four acronyms don't cover

### [Application Security & DevSecOps: Part 8 - Secure Coding: Five Mistakes a Developer Must Not Make](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-8-secure-coding-pitfalls.md)
- **Relevance:** `appsec-code-review` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tool/code-review-tools](cards/tool/code-review-tools.md), [vuln/command-injection](cards/vuln/command-injection.md), [vuln/cors-bypass](cards/vuln/cors-bypass.md), [vuln/idor](cards/vuln/idor.md), [vuln/mass-assignment-cwe-915](cards/vuln/mass-assignment-cwe-915.md), [vuln/second-order-injection-sqlmap](cards/vuln/second-order-injection-sqlmap.md), [vuln/sensitive-information-exfiltration](cards/vuln/sensitive-information-exfiltration.md), [vuln/sql-injection](cards/vuln/sql-injection.md)
- **Skills:** `bb-local-toolkit`, `command-injection`, `cors`, `idor`, `security-review`, `sqli`
- **Topics:** Key Takeaways · The five mistakes at a glance · Mistake 1 Missing input validation · Mistake 2 AuthN vs AuthZ & IDOR · Mistake 3 Secret management · Mistake 4 Error handling & logging · Mistake 5 Insecure defaults · Putting it together

### [Application Security & DevSecOps: Part 9 - Secure SDLC: Building Security Into Every Phase](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-9-secure-sdlc.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tool/code-review-tools](cards/tool/code-review-tools.md)
- **Topics:** Key Takeaways · Is there a single switch · What is the SDLC · Phase 1 Secure requirements · Phase 2 Secure design · Phase 3 Secure implementation · Phase 4 Secure testing · Phase 5 Secure deployment · Secure SDLC at a glance table; frameworks (Microsoft SDL, OWASP SAMM, BSIMM, NIST SP 800-218 SSDF)

### [Application Security & DevSecOps: Part 10 - Secure CI/CD: Hardening the Pipeline, SCM and Dependencies](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-10-secure-cicd.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [tech/artifactory-hacking-guide](cards/tech/artifactory-hacking-guide.md), [tech/debug-and-admin-endpoints](cards/tech/debug-and-admin-endpoints.md), [tech/git](cards/tech/git.md), [vuln/dependency-confusion](cards/vuln/dependency-confusion.md)
- **Skills:** `dependency-confusion`, `rce`, `supply-chain-attack-recon`, `tech-saas-devtools`
- **Topics:** Key Takeaways · What is CI/CD · Risks CI/CD introduces · Component 1 Securing SCM (GitHub/GitLab/Bitbucket) · Component 2 Securing the pipeline & execution environment · Component 3 Securing dependency management · Secure CI/CD model at a glance (SCM / pipeline / dependencies controls)

### [Application Security & DevSecOps: Part 11 - Secure Design Principles: Least Privilege, Defense in Depth and Fail-Safe Defaults](../knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-11-secure-design-principles.md)
- **Relevance:** `appsec-code-review` · **Reference:** `bb-hunt-methodology/references/09-appsec-code-review-cicd.md`
- **Cards:** [tool/code-review-tools](cards/tool/code-review-tools.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/idor](cards/vuln/idor.md), [vuln/login-bypass](cards/vuln/login-bypass.md), [vuln/parameter-pollution](cards/vuln/parameter-pollution.md), [vuln/sensitive-information-exfiltration](cards/vuln/sensitive-information-exfiltration.md), [vuln/sql-injection](cards/vuln/sql-injection.md)
- **Skills:** `auth-bypass`, `business-logic`, `idor`, `security-review`
- **Topics:** Key Takeaways · Is secure design one control or many · Principle 1 Least privilege · Principle 2 Separation of duties · Principle 3 Defense in depth · Principle 4 Fail-safe defaults · Principle 5 Open design · Good practice & pitfalls (breach assumed, one mistake not fatal, maker/checker in pipeline, fail closed


## Android Security Internals — 13 chapters · mobile

### [Android Security Internals: Chapter 1 - Android's Security Model](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-1.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Skills:** `apk-redteam-pipeline`, `sec-88`
- **Topics:** Key takeaways · Architectural layers · Ashmem (`/dev/ashmem`) · Low Memory Killer · Paranoid networking · UID allocation matrix · Sandbox directories · Isolated processes (`android:isolatedProcess="true"`) · Boot · Zygote · Binder IPC deep dive · Inspecting Binder state · Case study CVE-2019-2215 (Bad Binder)

### [Android Security Internals: Chapter 2 - Permissions Architecture](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-2.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [vuln/idor](cards/vuln/idor.md)
- **Skills:** `apk-redteam-pipeline`, `sec-88`
- **Topics:** Declaration (`<permission>`) vs request (`<uses-permission>`) · Protection levels · Modern protection flags · PMS registration · Framework enforcement · Identity switching `Binder.clearCallingIdentity()` / `restoreCallingIdentity()` and confused-deputy risk · Content-provider URI permissions · StrandHogg task hijacking via `android:taskAffinity` (post cites CVE-2019-8660) · Chapter-3 preview + references (Elenkov ch.2, Promon, Android 12 behaviour changes, MASTG)

### [Android Security Internals: Chapter 3 - Package Management](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-3.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md)
- **Skills:** `apk-redteam-pipeline`, `sec-88`, `token-scan`
- **Topics:** Key takeaways · Binary XML (AXML) · DEX · Optimisation · Code signing · Install lifecycle · `apksigner verify -v --verbose` output interpretation · FakeID · Janus · Chapter-4 preview (multi-user, UID = userId*100000 + appId, /data/user/<id>, work profiles) + references

### [Android Security Internals: Chapter 4 - User Management](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-4.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Skills:** `sec-88`
- **Topics:** Multi-user history (Android 4.2 tablets, 5.0 phones) and the problem of UIDs already used for app sandboxing · Cross-user process isolation (no ptrace/kill across users) · Storage virtualisation · External storage · UserManagerService · ADB multi-user commands · Attack surfaces · Chapter-5 preview + references

### [Android Security Internals: Chapter 5 - Cryptographic Providers](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-5.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `apk-redteam-pipeline`, `sec-88`, `web3-audit`
- **Topics:** JCA · Stack · PRNG & entropy · CVE-2013-7372 Android PRNG flaw · ECDSA math · Anti-patterns · Chapter-6 preview + references (Android SecureRandom blog, NIST SP 800-90A, Conscrypt, MASVS-CRYPTO)

### [Android Security Internals: Chapter 6 - Network Security and PKI](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-6.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [tool/burp-suite](cards/tool/burp-suite.md)
- **Skills:** `apk-redteam-pipeline`, `sec-88`
- **Topics:** TLS stack history · Handshake flow · `TrustManagerImpl` algorithm · System CA store `/system/etc/security/cacerts/` (`<subject_hash_old>.0`, root:root 0644, ~130+ CAs) · Android 7.0 default NSC (system anchors only) and opt-in via `<debug-overrides>` with `src="user"` · Chapter-7 preview + references (NSC docs, Conscrypt, MASVS-NETWORK, PortSwigger Android config guide)

### [Android Security Internals: Chapter 7 - Credential Storage](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-7.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [vuln/2fa-bypass](cards/vuln/2fa-bypass.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `apk-redteam-pipeline`, `business-logic`, `mfa-bypass`, `sec-88`
- **Topics:** Key takeaways · Storage landscape table · keystore init.rc service definition (user keystore, group keystore drmrpc readproc) · Rust `keystore2` (Android 12) to kill memory-safety bug classes · Hardware-backed keys · Code-review notes · Key attestation · Gal Beniamini 2016 Qualcomm QSEE research · Assessment checklist (MASVS-CRYPTO/STORAGE) table · Chapter-8 preview + references

### [Android Security Internals: Chapter 8 - Online Account Management](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-8.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [vuln/account-takeover](cards/vuln/account-takeover.md), [vuln/hacking-jwt-json-web-tokens](cards/vuln/hacking-jwt-json-web-tokens.md), [vuln/oauth-to-account-takeover](cards/vuln/oauth-to-account-takeover.md)
- **Skills:** `ato`, `jwt`, `oauth`, `sec-88`
- **Topics:** Key takeaways · Components · Implementing an authenticator · Storage table · Good-authenticator rules · Who gets a token · OAuth 2.0 for Native Apps (RFC 8252) · PKCE (RFC 7636) S256 mechanics, never `plain`; AppAuth-Android example · Credential Manager API (`androidx.credentials`) & passkeys (Android 14+); legacy Google Sign-In deprecated · Attacks · Typical third-party authenticator bugs table · MASVS-AUTH assessment checklist

### [Android Security Internals: Chapter 9 - Enterprise Security](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-9.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Skills:** `mid-engagement-ir-detection`, `sec-88`
- **Topics:** Key takeaways · Components · Inspection · Implementing an admin · KNOX · Managed Profiles (Android 5.0) · Modern Android Enterprise modes · Defence

### [Android Security Internals: Chapter 10 - Device Security](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-10.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Skills:** `sec-88`
- **Topics:** Key takeaways · Classic partition layout (boot, system, recovery, cache, vendor, misc, data + crypto_footer) · Modern changes · Layout inspection commands · FDE/dm-crypt · KEK ladder (5.0–9) · FBE · Verified boot

### [Android Security Internals: Chapter 11 - NFC and Secure Elements](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-11.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [vuln/open-redirect](cards/vuln/open-redirect.md)
- **Skills:** `sec-88`
- **Topics:** Key takeaways · NFC modes · Secure elements · OMAPI (`android.se.omapi`, Android 9+; earlier seek-for-android) · Why hardware SE failed (carrier tollgate, fragmentation) · HCE pipeline · APDU format · EMV flow · AID routing rules · Attacks · Other surfaces · Assessment checklist + references (HCE docs, ISO 7816-4, EMVCo, Francis et al., OMAPI, NFCGate, ESET NGate)

### [Android Security Internals: Chapter 12 - SELinux in Android](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-12.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Skills:** `memory-corruption`, `sec-88`
- **Topics:** Key takeaways · Why DAC failed · Rollout timeline · Decision pipeline · Domains · TE rules · Treble files · Denials, `audit2allow` (usually wrong fix · Kernel-level SELinux exploitation · Chapter-13 preview + references

### [Android Security Internals: Chapter 13 - System Updates and Root Access](../knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-13.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `apk-redteam-pipeline`, `sec-88`
- **Topics:** Key takeaways · AVB chain · Boot flow branches · OTA package anatomy · A/B seamless updates via `update_engine`, slot switch, automatic rollback · Root-detection heuristics · Series retrospective architecture stack + complete index + references


## Mobile Pentesting Guide + TLS pinning playbook — 4 posts · mobile

### [Advanced Mobile Pentesting Playbook: Bypassing Modern TLS Pinning in Android & Hybrid Apps](../knowledge/3bdo-fathi/mobile-pentesting/mobile-pentesting-playbook-tls-pinning-bypass.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [tool/burp-suite](cards/tool/burp-suite.md), [vuln/idor](cards/vuln/idor.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md)
- **Skills:** `apk-redteam-pipeline`, `business-logic`, `idor`, `sec-88`, `websocket`
- **Topics:** Why simple proxies fail · Trust path · Tier 1 · Tier 2 · Frida bypass for native Java apps · Flutter/hybrid challenge · Forcing non-proxy-aware apps through Burp · Defensive counter-engineering

### [Mobile Penetration Testing Guide: Chapter 1 - Modern Lab Setup, Architecture & Testing Methodology](../knowledge/3bdo-fathi/mobile-pentesting/mobile-pentesting-guide-chapter-1.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [vuln/grpc-web-pentest](cards/vuln/grpc-web-pentest.md), [vuln/idor](cards/vuln/idor.md), [vuln/web-api-pentesting](cards/vuln/web-api-pentesting.md), [vuln/websocket-attacks](cards/vuln/websocket-attacks.md)
- **Skills:** `apk-redteam-pipeline`, `business-logic`, `grpc-web`, `idor`, `sec-88`, `websocket`
- **Topics:** MASTG 5-phase pipeline · Alternative 5-phase lifecycle diagram · Comprehensive Android AppSec checklist table (9 domains · Android architecture stack · Sandboxing · SELinux MAC in Enforcing mode; apps confined in `untrusted_app` domain · Binder IPC via /dev/binder · Lab choice · Rooted AVD prep · Core toolchain · Vulnerable practice targets · Lab cheat-sheet + references (MASVS, MASTG, AOSP security docs, MITRE ATT&CK Mobile T1404/T1418/T1426)

### [Mobile Penetration Testing Guide: Chapter 2 - APK Dissection, Reverse Engineering, Smali Patching & Native Layer Analysis](../knowledge/3bdo-fathi/mobile-pentesting/mobile-pentesting-guide-chapter-2.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [vuln/business-logic-vulnerabilities](cards/vuln/business-logic-vulnerabilities.md), [vuln/firebase-realtime-database](cards/vuln/firebase-realtime-database.md)
- **Skills:** `apk-redteam-pipeline`, `business-logic`, `sec-88`, `token-scan`
- **Topics:** Why static first; obfuscation (ProGuard, R8, DexGuard), multidex, logic moved to native via JNI · APK anatomy · Decompilation pipeline · Why Smali matters (1:1 with bytecode; safe rebuild when jadx fails on flattening/reflection) · Dalvik register architecture · Dalvik type descriptors (Z B C S I J F D V L...; [) · Core Smali instructions · Practical tampering · Rebuild, zipalign, sign, verify, install · Native layer · Static JNI naming `Java_<pkg>_<Class>_<method>`; dynamic registration via JNI_OnLoad + RegisterNatives · Frida hook at the Java/native boundary to dump decrypted secrets · MobSF static triage checklist (manifest flags, secrets, crypto, WebView settings) · Cheat-sheet + references (MASVS-CODE, MASTG, smali/baksmali, Ghidra) + ATT&CK T1406/T1407/T1444

### [Mobile Penetration Testing Guide: Chapter 3 - Android Component Security, IPC & Deep Link Hijacking to RCE](../knowledge/3bdo-fathi/mobile-pentesting/mobile-pentesting-guide-chapter-3.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/10-mobile-android.md`
- **Cards:** [vuln/client-side-path-traversal](cards/vuln/client-side-path-traversal.md), [vuln/oauth-to-account-takeover](cards/vuln/oauth-to-account-takeover.md), [vuln/open-redirect](cards/vuln/open-redirect.md), [vuln/xss-cross-site-scripting](cards/vuln/xss-cross-site-scripting.md)
- **Skills:** `apk-redteam-pipeline`, `oauth`, `open-redirect`, `sec-88`, `xss`
- **Topics:** Android IPC architecture · Explicit vs implicit intents (named class vs action/data/category resolution) · Mapping attack surface with drozer (`app.package.attacksurface`) · `android:exported` semantics and the Android 12 (API 31) rule · Exported activities & intent spoofing · Injecting intent extras (strings, floats, booleans) into exported activities · Broadcast receivers · Intent redirection / confused deputy · Hardening · IPC cheat-sheet + references (MASVS-PLATFORM, drozer, Frida, objection) + ATT&CK T1428/T1437/T1440


## Practical Reverse Engineering — 5 chapters · reference-only

### [Practical Reverse Engineering: Chapter 1 - x86 and x64 Architecture](../knowledge/3bdo-fathi/practical-reverse-engineering/practical-reverse-engineering-chapter-1.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Topics:** Execution modes · Privilege rings 0-3 (Windows/Linux use 0 and 3); CPL in %cs bits 0:1, DPL in descriptors, RPL in selectors · Register tables x86 vs x64 (RAX..R15 and sub-registers; 32-bit writes zero upper half, 16/8-bit do not) · RIP-relative addressing; RFLAGS bits (CF0, ZF6, SF7, DF10, OF11), CLD/STD · Control/system registers · Prologue/epilogue, LEAVE · Instruction semantics · Strength reduction · Windows x64 convention · Control flow · Virtual memory · Walk-through · Exercises · Cheat-sheet

### [Practical Reverse Engineering: Chapter 2 - ARM Architecture and Assembly](../knowledge/3bdo-fathi/practical-reverse-engineering/practical-reverse-engineering-chapter-2.md)
- **Relevance:** `mobile` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Skills:** `apk-redteam-pipeline`, `sec-88`
- **Topics:** RISC load-store model (LDR/ADD/STR vs x86 memory-operand add) · ARMv7-A modes · Register roles (AAPCS) · CPSR/APSR flags N Z C V, T bit5, mode bits · Barrel shifter (LSL/LSR/ASR/ROR/RRX) free on operand2; array indexing `LDR R0,[R1,R2,LSL #2]` · ARM vs Thumb vs Thumb-2; interworking via LSB of BX/BLX target · Addressing modes · 32-bit constants · Conditional execution (MOVEQ/MOVNE) and Thumb-2 IT blocks (ITTE, ITEE) · Coprocessors · Walk-through · Exercises · Cheat-sheet

### [Practical Reverse Engineering: Chapter 3 - The Windows Kernel and Rootkit Analysis](../knowledge/3bdo-fathi/practical-reverse-engineering/practical-reverse-engineering-chapter-3.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Topics:** Address-space split · KPCR/KPRCB per CPU; FS (x86) / GS (x64, SWAPGS) access; current ETHREAD at GS:[0x188]; `__readgsqword` · System call path · SERVICE_DESCRIPTOR_TABLE struct (ServiceTableBase, counter, NumberOfServices, ParamTableBase) · Pools · LIST_ENTRY circular lists, CONTAINING_RECORD macro, EPROCESS.ActiveProcessLinks · Driver architecture · IOCTL buffering · Sample A (x86 SSDT rootkit) · Sample B (x64 driver) · Exercise 1 · Exercise 2 · WinDbg cheat-sheet

### [Practical Reverse Engineering: Chapter 4 - Windows Debugging and Automation](../knowledge/3bdo-fathi/practical-reverse-engineering/practical-reverse-engineering-chapter-4.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Cards:** [vuln/wasm-linear-memory-template-overwrite-xss](cards/vuln/wasm-linear-memory-template-overwrite-xss.md)
- **Topics:** DbgEng architecture · Symbols · MASM vs C++ expression evaluators (radix, poi() vs *ptr, struct access, casts); `?`, `??`, `@@c++()` · Process/thread control · Event filters · Memory commands · Breakpoints · Scripting · Practical script 1 · Practical script 2 · DbgEng C++ SDK · Exercise 1 · Exercise 2

### [Practical Reverse Engineering: Chapter 5 - Software Obfuscation and Deobfuscation](../knowledge/3bdo-fathi/practical-reverse-engineering/practical-reverse-engineering-chapter-5.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/07-ecppt-reverse-engineering.md`
- **Skills:** `bb-doctrine-recon`
- **Topics:** White-box attack context (WBAC) and Barak et al. impossibility result; obfuscation as economic deterrence · Semantic equivalence O(P)=P'; data obfuscation · Control obfuscation · CFG flattening (Wang model) · VM-based protectors (VMProtect/Themida) · Deobfuscation · Symbolic execution + SMT (Z3) to prove MBA equivalence and solve predicates · Case study · Exercise 1 · Exercise 2 · Cheat-sheet


## Social Engineering: The Art of Human Hacking — 9 chapters · reference-only (Floor)

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 1)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-1.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Skills:** `ato`, `bb-doctrine-reporting`
- **Topics:** Intro/series framing · Key takeaways · Attack lifecycle diagram · 1. Demystifying SE · 2. Economics of attacking humans · 3. Industry data · 4. Case studies · 5. Taxonomy of social engineers · 6. SE Framework architecture · 7. Implications · Next-chapter preview, references (Mitnick, Cialdini, Ekman, MITRE T1566, CISA, NIST AT family)

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 2: Information Gathering)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-2.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Skills:** `info-and-document-disclosure`, `osint-methodology`, `web2-recon`
- **Topics:** Key takeaways · 1. Crux of every engagement · 2. Tools for storing intel · 3. Real-world recon vectors · 4. OSINT sources · 5. Communication modeling · 6. Operational communication strategy · Next-chapter preview, references (Johnny Long, Maltego, Shodan, ATT&CK T1589/T1593, OSINT Framework)

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 3: Elicitation)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-3.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Topics:** Key takeaways · 1. What is elicitation · 2. Chamber of Commerce mixer case · 3. Three rules of natural conversation · 4. Conversational preloading · 5. DHS elicitation guideline table inverted · 6. Questioning taxonomy · Next-chapter preview, references (DHS OCSO, FBI elicitation brochure, ATT&CK T1598)

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 4: Pretexting)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-4.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Skills:** `bb-doctrine-reporting`
- **Topics:** Key takeaways · Pretext construction blueprint (objective, jargon research, props, authority hook, exit strategy) · 1. Beyond acting · 2. Seven principles · 3. Cognitive dissonance (Festinger 1957) · 5. HP 2006 pretexting scandal · Next-chapter preview, references (Festinger, Ekman/Frank, FTC, ATT&CK T1656)

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 5: Mind Tricks & Psychology)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-5.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Topics:** Key takeaways · Sensory-mode diagram · 1. Cognitive sensory modes · 3. Human Buffer Overflow · 4. NLP in SE · 5. DoD interrogation tactics · 6. Instant rapport · Next-chapter preview; references (Ekman, Bandler/Grinder, Mehrabian, Barrett, Bond/DePaulo, Witkowski, FACS)

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 6: Influence & Persuasion)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-6.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Skills:** `content-spoofing`
- **Topics:** Key takeaways · Cialdini flowchart · 1. Five fundamentals · 2. Weapons of influence · 3. Framing · 4. Psychology of manipulation

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 7: The Tools of the Social Engineer)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-7.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Cards:** [vuln/content-spoofing-text-injection](cards/vuln/content-spoofing-text-injection.md)
- **Skills:** `content-spoofing`, `info-and-document-disclosure`, `tabnabbing`
- **Topics:** Key takeaways · Tools matrix · 1. Physical infiltration tools · 2. Covert surveillance/recording tools · 3. Maltego · 4. SET (Social-Engineer Toolkit) · 5. Telephony spoofing · 6. Targeted password profiling · Next-chapter preview; references (SET docs, Long, CeWL, TOOOL, CUPP)

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 8: Real-World Case Studies)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-8.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Skills:** `mid-engagement-ir-detection`
- **Topics:** Key takeaways · Sequence diagram of Mitnick DMV phone pretext (authority + urgency overcomes privacy hesitation) · 1. Mitnick case 1 (DMV) · 2. Mitnick case 2 (SSA) · 3. Hadnagy case 1 (overconfident CEO) · 4. Hadnagy case 2 (theme park) · 5. Top-secret case 1 (physical infiltration) · 6. Top-secret case 2 (rogue hacker over Notepad) · Next-chapter preview; references

### [Book Summary: Social Engineering - The Art of Human Hacking (Chapter 9: Prevention & Mitigation)](../knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-9.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Skills:** `bb-doctrine-reporting`, `mfa-bypass` · **Arsenal:** `T-0017-webauthn-origin-suffix-check-admits-any-subdomain`
- **Topics:** Key takeaways · Defence blueprint flowchart · 1. Why traditional defence fails against people · 2. Six pillars · 3. Lion's roar analogy · 4. Series master index table · References (NIST 800-53/800-50, SANS, Ponemon, CISA/NSA/FBI phishing guidance, NCSC)


## Standalone posts — 6

### [Building an Advanced Reconnaissance & DNS Enumeration Framework](../knowledge/3bdo-fathi/standalone/building-recon-dns-enumeration-framework.md)
- **Relevance:** `web-bb-core` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/external-recon-methodology](cards/recon/external-recon-methodology.md), [tech/pentesting-web](cards/tech/pentesting-web.md), [vuln/403-and-401-bypasses](cards/vuln/403-and-401-bypasses.md), [vuln/domain-subdomain-takeover](cards/vuln/domain-subdomain-takeover.md)
- **Skills:** `subdomain`, `web-fuzzing`, `web2-recon`
- **Topics:** Intro / problem · Pipeline diagram · Structured output directories · Dependency validation · DNS enumeration · Resolver testing · Zone transfer testing · Subdomain enumeration · Live host discovery · HTTP probing · WAF detection · Technology fingerprinting · Historical URL collection · Directory enumeration (full mode) · Vulnerability discovery · Framework workflow · Future improvements · Conclusion; references (RFC 1035, OWASP WSTG-INFO, ProjectDiscovery, Amass, dnsrecon)

### [Creating a Keylogger for Authorized Security Audits](../knowledge/3bdo-fathi/standalone/creating-a-keylogger-for-security-audits.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/11-social-engineering-reference.md`
- **Skills:** `xss`
- **Topics:** Intro and legal disclaimer · Introduction · Prerequisites · Project structure · Windows hook flow diagram · Building steps 1-7 · Complete code listing and testing steps (run, type, inspect log) · Important legal notes · Next steps suggested by the author · Conclusion; references (pynput docs, RotatingFileHandler, ATT&CK T1056.001, NIST SP 800-92)

### [From Dark Web Fame to Digital Attribution: The Story of How OPSEC Failures Can Destroy Years of Anonymity](../knowledge/3bdo-fathi/standalone/from-dark-web-fame-to-digital-attribution.md)
- **Relevance:** `reference-only` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/database-leaks](cards/recon/database-leaks.md), [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md)
- **Skills:** `offensive-osint`, `osint-methodology`
- **Topics:** Intro · The misconception about attribution · Who is the actor · Attribution pipeline diagram · The OSINT methodology · Step 1 username correlation · Step 2 persona reuse · Step 3 Git trail · Step 4 confirming via leaked email/phone · Step 5 professional profiles · Step 6 direct communication · Aftermath · Bigger picture · Technical skills vs OpSec · Why it attracted attention · Credits · Key takeaways

### [Building a Python-Based System Information Gathering Tool](../knowledge/3bdo-fathi/standalone/mastering-information-gathering-python-automation.md)
- **Relevance:** `infra-internal` · **Reference:** `bb-hunt-methodology/references/08-osint-recon.md`
- **Cards:** [recon/pentesting-methodology](cards/recon/pentesting-methodology.md)
- **Skills:** `web2-recon`
- **Topics:** Intro · Project overview · Code implementation · Sample output & how to read · Explanation of functions · Practical benefits · Sample report structure · Conclusion · References

### [TryHackMe Walkthrough: Intro to Pipeline Automation (DevSecOps)](../knowledge/3bdo-fathi/standalone/tryhackme-intro-to-pipeline-automation-walkthrough.md)
- **Relevance:** `appsec-code-review` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [recon/github-leaked-secrets](cards/recon/github-leaked-secrets.md), [tech/artifactory-hacking-guide](cards/tech/artifactory-hacking-guide.md), [tech/git](cards/tech/git.md), [tool/code-review-tools](cards/tool/code-review-tools.md), [vuln/2fa-bypass](cards/vuln/2fa-bypass.md), [vuln/captcha-bypass](cards/vuln/captcha-bypass.md), [vuln/dependency-confusion](cards/vuln/dependency-confusion.md), [vuln/jndi-java-naming-and-directory-interface-and-log4shell](cards/vuln/jndi-java-naming-and-directory-interface-and-log4shell.md)
- **Skills:** `captcha-bypass`, `dependency-confusion`, `mfa-bypass`, `supply-chain-attack-recon`
- **Topics:** Room map / framing · Introduction · DevOps pipelines explained · Source code & version control · Dependency management · Automated testing · CI/CD · Environments · Challenge · All answers table, where to go deeper, references

### [The Deep Infrastructure Architecture of Cloudflare](../knowledge/3bdo-fathi/standalone/understanding-how-cloudflare-really-works.md)
- **Relevance:** `web-bb-support` · **Reference:** `bb-hunt-methodology/references/02-owasp-wstg.md`
- **Cards:** [tech/uncovering-cloudflare](cards/tech/uncovering-cloudflare.md), [vuln/cache-deception](cards/vuln/cache-deception.md), [vuln/proxy-waf-protections-bypass](cards/vuln/proxy-waf-protections-bypass.md), [vuln/ssrf-server-side-request-forgery](cards/vuln/ssrf-server-side-request-forgery.md)
- **Skills:** `cache-poison`, `osint-methodology`, `waf-bypass`
- **Topics:** Intro · 1. Traffic ingestion · Inside the DC · 2. Kernel-level packet processing · 3. Application layer · Inside the edge pipeline · 4. Keyless SSL · TLS 1.3 & 0-RTT · 5. Security implications · Direct-to-origin vulnerability · Hardening · Conclusion, references


_162 posts · 1610 topics mapped._
