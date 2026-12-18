# Coverage matrix: web-recon sources → bb-doctrine-recon

Date: 2026-12-15. Built desk-only from local files. Rows are H2 sections (whole file for small sources; H3 groups where a section splits across files).
Status: **COVERED** = knowledge in the named reference (`0N` = `references/0N-*.md`); "(+Cut `0N`)" = some long-tail items sit in that file's "Cut for size — see source" list with an exact pointer. **CUT** = only a pointer, in the named Cut section. **OUT-OF-SCOPE** = not web recon (mobile, people, auth exploitation, reporting, meta), with the reason.

| Code | Source |
|---|---|
| R | `~/bb-system/methodology/RECON.md` |
| Q | `~/bb-system/methodology/RECON-QUICKREF.md` |
| AC | `~/bb-system/methodology/AUTH-CRAWL.md` |
| CM | `~/bb-system/methodology/COVERAGE-MODEL.md` |
| CR | `~/bb-system/methodology/cards/recon/` |
| W2 | `~/.claude/skills/web2-recon/SKILL.md` |
| WF | `~/.claude/skills/web-fuzzing/` (SKILL.md, references/, scripts/) |
| SD | `~/.claude/skills/subdomain/SKILL.md` |
| S88 | `~/.claude/skills/sec-88/references/web-recon-auth.md` |
| BLT | `~/.claude/skills/bb-local-toolkit/SKILL.md` |
| OM | `~/.claude/skills/osint-methodology/SKILL.md` |
| OO | `~/.claude/skills/offensive-osint/SKILL.md` |
| OOr | `~/.claude/skills/offensive-osint/references/` |
| IDD | `~/.claude/skills/info-and-document-disclosure/SKILL.md` |
| CMD | `~/.claude/commands/` |
| BC | `~/bb-system/skills/bb-doctrine-recon/references/_sources/bootcamp-ch25-fuzzing-notes.md` |

**Totals:** 403 rows (274 + 129 in "Sources added 2026-12-15") · COVERED 293 · CUT with pointer 31 · OUT-OF-SCOPE 79 · MISSING 0. Re-pointed after the no-fact-lost verification (2026-12-15).

| Src | Section | Status | Where |
|---|---|---|---|
| R | §0 What this is / doctrine | COVERED | SKILL.md doctrine + pipeline map; `01` §0 |
| R | §1 The recon Floor | COVERED | every file "Floor & rate caps"; SKILL.md "Shared conventions" |
| R | §2 Prereqs | COVERED | `09` §0 (installs, incl. the former `02` §0 ones); `07` §0 (+Cut `09`) |
| R | P1 Org/ASN/IP, certs, WHOIS | COVERED | `01` §1–§8; `08` §3; `09` §2 (+Cut `01`, `08`) |
| R | P2 Passive subdomains | COVERED | `02` §1; `08` §2; `09` §3 (+Cut `02`, `08`) |
| R | P3 Active subdomains | COVERED | `02` §2–§5; `09` §4 (+Cut `02`) |
| R | P4 Resolve, wildcard strip, live probe | COVERED | `02` §6–§7; `03` §0–§2; `09` §5 (+Cut `02`, `03`) |
| R | P5 Ports, services, vuln scripts | COVERED | `03` §3; `09` §6 (+Cut `03`) |
| R | P6 Search engines, fingerprint, visual triage | COVERED | `03` §4–§8; `09` §7 (+Cut `03`) |
| R | P7 URL & JS harvesting, crawl, classify | COVERED | `04` §1–§8; `07` A4; `08` §4–§5; `09` §8 (+Cut `04`) |
| R | P8 Content/dir/vhost, params | COVERED | `05` §1–§12; `02` §5; `03` §7; `09` §9 (+Cut `05`) |
| R | P9 Secrets, templated scans, OOB, monitoring | COVERED | `06` §1–§10; `08` §1–§7; `09` §10 (+Cut `06`, `08`) |
| R | §10 Dedup & unique-host triage | COVERED | `02` §7; `03` §1, §9; `04` §8 |
| R | §11 Google dork catalog | COVERED | `06` §6 (+Cut `06`: domain-less dorks, §6 long tail) |
| R | §12 GitHub/Shodan/FOFA dorks | COVERED | `06` §7; `03` §4 (+Cut `06`: §7 long tail; Cut `03`: dork table) |
| R | §13 Wordlists & resolvers | COVERED | `02` §0; `05` §2; `09` §0 |
| R | §14 Master one-shot chain | COVERED | `09` §1 |
| R | §15 Tool index | COVERED | `09` §11 (+Cut `09`: glossaries) |
| R | Related | OUT-OF-SCOPE | navigation links |
| Q | whole file (P1–P9 one-shots) | COVERED | `09` §1–§10 |
| AC | §0 What this is | COVERED | `07` When to use |
| AC | §1 Crawl Floor | COVERED | `07` Floor |
| AC | §2 Prereqs | COVERED | `07` §0 (+Cut `07`: installs, roles.txt) |
| AC | A0 Logged-out crawl | COVERED | `07` A0 |
| AC | A1 Sessions per role | COVERED | `07` A1 |
| AC | A2 UI walk | COVERED | `07` A2 |
| AC | A3 Request capture | COVERED | `07` A3 |
| AC | A4 Client-code harvest | COVERED | `07` A4; `04` §3, §4 (per-file jsluice loop), §5 |
| AC | A4b Client-side exec surface | COVERED | `07` A4b; `04` §7 |
| AC | A5 API surface | COVERED | `07` A5; `04` §6 |
| AC | A6 Files & assets | COVERED | `07` A6 |
| AC | A7 Client state & storage | COVERED | `07` A7 |
| AC | A8 Cross-subdomain reconciliation | COVERED | `07` A8; `01` §8 |
| AC | A9 Brand-estate tie-in | COVERED | `07` A9; `01` §8, §10 (rule of three) |
| AC | Completeness gate | COVERED | `07` Completeness gate (+Cut `07`: 'Miss looks like' column) |
| AC | Handoff & write-back | COVERED | `07` Outputs; `08` §9 (+Cut `07`: TRIGGERS examples) |
| AC | Related | CUT | → `07`#Cut (architecture/function contracts) |
| CM | §1 Worldview object | COVERED | `08` §8; `07` (+Cut `08`: DFD/STRIDE) |
| CM | §2 Adjudication on entry | COVERED | `08` §8 |
| CM | §3 Coverage confidence | COVERED | `08` §8; `07` Completeness gate |
| CM | §4 Host scoring | COVERED | `03` §9 (usage, input keys, `tech[]` token form; formula/weights via pointer → CM §4, `host_score.py`) (+Cut `08`) |
| CM | §5 Effort & stop budget | COVERED | `08` §8 |
| CM | §6 Change-watch | COVERED | `08` §7 |
| CM | §7 Storage & floor | COVERED | `08` Floor, §9 |
| CR | README.md | OUT-OF-SCOPE | index of the cards below |
| CR | database-leaks.md | COVERED | `06` §4 (short engine list; full list + selector/data-class choice via pointer → card) |
| CR | external-recon-methodology.md | COVERED | `01`; `02` (+Cut `02`: RapidDNS/crt.sh greps) |
| CR | fuzzing.md | COVERED | `05` (web parts) (+Cut `05`: mini-language, stateful web fuzzing); binary/harness campaign fuzzing out of scope |
| CR | github-leaked-secrets.md | COVERED | `06` §1–§3 (+Cut `06`: long-tail scanners, Frida, §7 long-tail dorks → card 'Payloads') |
| CR | pentesting-methodology.md | COVERED | `03`; `07` (web-recon steps); physical/phishing/post-ex out of scope |
| CR | proof-assistant-formal-verification-security.md | OUT-OF-SCOPE | excluded by the task |
| CR | reconnaissance-and-threat-intelligence-apis.md | COVERED | `01`; `03` §4; `06` (+Cut `01`: API catalog) |
| CR | wide-source-code-search.md | COVERED | `06` §2 (+Cut `06`: §2 extras, `rg` sweep) |
| W2 | SETUP | COVERED | `09` §0 |
| W2 | THE 5-MINUTE RULE | COVERED | `09` gates (`03` §9 points there) (+Cut `01`, `08`) |
| W2 | STANDARD RECON PIPELINE | COVERED | `02`–`06`; `09` §1 |
| W2 | ATTACK SURFACE TRIAGE | COVERED | `04` §8; `09` §8 |
| W2 | JS ANALYSIS | COVERED | `04` §3–§5 |
| W2 | DIRECTORY FUZZING | COVERED | `05` §3; `09` §9 (+Cut `09`: ID spray, NOT DONE) |
| W2 | TARGET SCORING — GO / NO-GO | CUT | → `01`#Cut, `08`#Cut |
| W2 | TECH STACK DETECTION | COVERED | `03` §5 (signals, stack priors; sink names via pointer → W2) |
| W2 | CONTINUOUS MONITORING SETUP | COVERED | `08` §1–§6 |
| W2 | PORT SCANNING | COVERED | `03` §3; `09` §6 |
| W2 | SECRET SCANNING IN JS BUNDLES | COVERED | `04` §4; `06` §3 |
| W2 | GITHUB DORKING FOR TARGET | COVERED | `06` §7 |
| W2 | 30-MINUTE RECON PROTOCOL | COVERED | `01` §0; `07`; `09` gates (hand-off order) |
| W2 | Toolchain fallback | COVERED | `09` §5 (dig loop); `03` §1 (curl `%header{server}` fix; curl loop via pointer → W2) (+Cut `02`) |
| W2 | API Spec / Swagger / OpenAPI Discovery | COVERED | `04` §6 (incl. apidetector); `09` §8 (+Cut `04`: full swagger-paths.txt; Cut `09`: malformed ffuf) |
| W2 | Related Skills & Chains | OUT-OF-SCOPE | navigation links |
| W2 | Operator Notes | COVERED | `02` §3 (priorities list: pointer); `03` §5; `04`; `09` |
| WF | §0 Scope & rate gate | COVERED | `05` §1, Floor |
| WF | §1 Pick the mode | COVERED | `05` Doctrine ('Positions → tool' line) |
| WF | §2 Wordlist strategy | COVERED | `05` §2 |
| WF | §3 Filtering & calibration | COVERED | `05` Response analysis |
| WF | §4 Forbidden codes | COVERED | `05` §8 |
| WF | §5 Scope & rate discipline | COVERED | `05` Floor & rate caps |
| WF | §6 Output & chaining | COVERED | `05` §12, Outputs |
| WF | §7 Annotated examples | COVERED | `05` §3–§11 |
| WF | Reference index | OUT-OF-SCOPE | index of the references below |
| WF | Bundled scripts (5) | COVERED | `05` §2, §7, §8, §12 |
| WF | references/ffuf-flags.md | COVERED | `05` §3, §11, gates (+Cut `05`: flag map) |
| WF | references/filtering-recipes.md | COVERED | `05` Response analysis |
| WF | references/forbidden-bypass.md | COVERED | `05` §8 (+Cut `05`: Steps 1–2 variants/headers + why) |
| WF | references/http-methods.md | COVERED | `05` §7 |
| WF | references/wordlists.md | COVERED | `05` §2; `09` §0 (catalog) |
| SD | Crown Jewel Targets | COVERED | `02` §8 |
| SD | Attack Surface Signals | COVERED | `02` §8 |
| SD | Step-by-Step Hunting Methodology | COVERED | `02` §1–§8 |
| SD | Payload & Detection Patterns | COVERED | `02` §8 |
| SD | Common Root Causes | CUT | → `02`#Cut |
| SD | Bypass Techniques | COVERED | `02` §8 |
| SD | Gate 0 Validation | COVERED | `02` §8 |
| SD | Real Impact Examples | COVERED | `02` §8 (impact needs a chain) |
| SD | Disclosed Report Citations (Backfill +4 — 2022-2025) | CUT | → `02`#Cut |
| SD | Chains & Compositions (Senior Hunting) | CUT | → `02`#Cut (chain-impact rule kept in `02` §8) |
| SD | Related Skills & Chains | OUT-OF-SCOPE | navigation links |
| SD | Subdomain Takeover | COVERED | `02` §8 |
| SD | Related sec-88 references (left in place, not dismantled) | OUT-OF-SCOPE | navigation links |
| SD | Cards | OUT-OF-SCOPE | navigation (takeover card cited in `02` Sources) |
| SD | Fire when you see (fingerprints) | COVERED | `02` §8 |
| SD | Detection | COVERED | `02` §8 |
| SD | Exploitation | COVERED | `02` §8 (claim = operator decision + program permission) |
| SD | Escalation | COVERED | `02` §8 (chain list) |
| SD | Bypasses | COVERED | `02` §8 |
| SD | Payloads | COVERED | `02` §8 |
| SD | Tools | COVERED | `02` §8 |
| SD | Notes | COVERED | `02` §8 |
| SD | Related | OUT-OF-SCOPE | navigation links |
| S88 | Contents | OUT-OF-SCOPE | table of contents |
| S88 | Subdomain Enumeration | COVERED | `02` §1–§5 |
| S88 | API Recon | COVERED | `04` §6; `05` §6 (+Cut `04`: API dorks) |
| S88 | Recon One-Liners & Quick Wins | COVERED | `03`; `04`; `09` (+Cut `04`: CVE PoCs, SQLi sweep) |
| S88 | WAF Bypass / Origin-IP Discovery | COVERED | `03` §6 |
| S88 | Fingerprinting Checklist | COVERED | `03` §5; `09` §7 (+Cut `09`) |
| S88 | Fuzzing Tips | COVERED | `05` §3; `09` §9 (R-capped sweeps, path tricks) (+Cut `05`) |
| S88 | Big-Scope Orgs | COVERED | `01`; `02`; `06` (+Cut `05`, `09`) |
| S88 | Google Dorks (replace `[TARGET]`) | COVERED | `06` §6 (+Cut `06`: SQL/PHP errors, signup, Struts, `/proc/self/*`, cgi-bin) |
| S88 | GitHub Dorks | COVERED | `06` §7 (+Cut `06`: vendor `NOT sandbox.` filter) |
| S88 | Shodan Dorks | COVERED | `03` §4 (3 dorks) (+Cut `03`: rest) |
| S88 | Static Analysis | COVERED | `04` §4, §7 (+Cut `04`: manual helpers) |
| S88 | Dynamic Analysis (DevTools console) | CUT | → `04`#Cut (`monitor(fn)`, hooks, DOM breakpoints; stub in `04` §7); static sink pass: `07` A4b |
| S88 | Improper Assets Management | COVERED | `05` §6; `04` §6 |
| S88 | Hacking unpredictable IDORs (where to leak IDs) | COVERED | `04` §1, §8 |
| S88 | Header-name bypass (set each to an internal IP, e.g. `127.0.0.1`) | COVERED | `05` §8 (+Cut `05`: full header list) |
| S88 | URL-path payload bypass (insert between base path and target) | COVERED | `05` §8 (+Cut `05`: path corpus) |
| S88 | Automation | CUT | → `05`#Cut (DotDotPwn) |
| S88 | Per-parameter injection payloads | CUT | → `05`#Cut |
| S88 | # JSON Request Testing (H1, no H2) | CUT | → `05`#Cut |
| S88 | 46 other H2 (Quick Auth-Bypass Tricks … Other ATO vectors) | OUT-OF-SCOPE | auth/JWT/SAML/OAuth/BAC/IDOR/registration/ATO; default creds also floor |
| BLT | CRITICAL RULES | COVERED | `01` §0, Floor (+Cut `01`: program selection) |
| BLT | Go Binaries | COVERED | `09` §0 |
| BLT | Tools to Install When Needed | COVERED | `09` §0 |
| BLT | FFUF Advanced Techniques | COVERED | `05` §3, §6 (+Cut `09`: ID spray, NOT DONE) |
| BLT | Standard Recon Pipeline | COVERED | `02`–`06`; `09` §1 |
| BLT | Cloud Asset Enumeration | COVERED | `06` §5; `09` §10 |
| BLT | API Endpoint Discovery | COVERED | `05` §6; `09` §9 |
| BLT | HackerOne Scope Retrieval | COVERED | `01` §0 (+Cut `09`) |
| BLT | Quick Wins Checklist | COVERED | `09` §10 (+Cut `09`) |
| BLT | Technology Fingerprinting | COVERED | `03` §5 |
| BLT | Framework Quick Wins | CUT | → `03`#Cut |
| BLT | Source Code Recon | COVERED | `04` §7 (+Cut `04`: non-JS rows) |
| BLT | "What Changed" Method | COVERED | `04` §7; `08` §5 |
| BLT | 6 Key Patterns from Top Reports | COVERED | `04` §7 |
| BLT | Subdomain Type -> Hunt Strategy | COVERED | `02` §9 |
| BLT | GraphQL | COVERED | `04` §6 (discovery/introspection); attack checklist out of scope |
| BLT | CI/CD Pipeline — GitHub Actions Security | COVERED | `06` §1–§2 (workflow-file recon); GHA exploitation out of scope |
| BLT | Subdomain Takeover | COVERED | `02` §8 |
| BLT | Cloud / Infra Misconfigs | COVERED | `06` §5 (bucket listing); IMDS/K8s/Docker exploitation out of scope |
| BLT | Learning | COVERED | `02` §1 (Chaos); rest out of scope |
| BLT | Wordlists | COVERED | `05` §2; `09` §0 |
| BLT | Payload Databases | COVERED | `06` §9 (interactsh); rest out of scope |
| BLT | 50 other H2 (mindset, A→B, Semgrep, AI tools, vuln checklists, gates, report templates, install) | OUT-OF-SCOPE | not recon |
| OM | §0 When to use | OUT-OF-SCOPE | meta |
| OM | §1 Authorization & legal | OUT-OF-SCOPE | meta; engagement floor governs |
| OM | §2 Confidence levels | COVERED | `01` §10 (+Cut `01`: §2.1 upgrades) |
| OM | §3 Output format | OUT-OF-SCOPE | meta |
| OM | §4 Source hygiene | OUT-OF-SCOPE | meta |
| OM | §5 Do NOT | COVERED | `01` §10 (rule of three); every Floor |
| OM | §6 OpSec | COVERED | `06` §10 (§6.3); every Floor (§6.4) (+Cut `01`: §6.2 tags; Cut `03`: §6.4 rotation ladder, NOT DONE); §6.1 out of scope |
| OM | §7 External red-team recon pipeline | COVERED | `01` §10 (Stages 1–2, §7.5); `01` §0 (§7.6 time budget: pointer); `03`–`06` (Stages 3–4) (+Cut `01`) |
| OM | §8 Asset graph discipline | COVERED | `01` §10; `02` (§8.5) (+Cut `01`: §8.2–8.3) |
| OM | §9 Findings rubric & severity | OUT-OF-SCOPE | severity is the validator's rubric |
| OM | §10 BB / red-team pivot modes | COVERED | `01` §0 (§10.1 per-size tactics: pointer), §10 |
| OM | §11 Identity fabric mapping | COVERED | `01` §9 (+Cut `01`: §11.10) |
| OM | §12 API & auth-map | COVERED | `04` §6 (§12.1); `08` §8 (§12.2–12.3) (+Cut `08`: §12.4) |
| OM | §13 JavaScript deep analysis | COVERED | `04` §3–§6, Floor (§13.8 budget) |
| OM | §14 Mobile attack surface | COVERED | `01` §9 (§14.1–14.2) (+Cut `01`: §14.3–14.8) |
| OM | §15 Cloud attack surface | COVERED | `06` §5 (+Cut `02`: §15.1 permutations) |
| OM | §16 Cryptocurrency | OUT-OF-SCOPE | not web recon |
| OM | §17 Image analysis | OUT-OF-SCOPE | not web recon |
| OM | §18 Video analysis | OUT-OF-SCOPE | not web recon |
| OM | §19 Chronolocation | OUT-OF-SCOPE | not web recon |
| OM | §20 Threat-actor investigation | OUT-OF-SCOPE | not web recon |
| OM | §21 People & social media | CUT | → `01`#Cut (LinkedIn/email patterns) |
| OM | §22 Breach × identity | CUT | → `01`#Cut |
| OM | §23 Infrastructure OSINT | COVERED | `01`; `02` §1; `03` §4 (§23.1–23.2); §23.3–23.4 out of scope |
| OM | §24 Automation & case management | COVERED | `08` §8–§9 (§24.1, §24.2, §24.4); `06` §6 (§24.3) |
| OM | §25 Synthetic media | OUT-OF-SCOPE | not web recon |
| OM | §26 Anti-patterns | COVERED | `06` §6; `08` §3 (web-relevant items) |
| OM | §27 WAF/CDN bypass & origin discovery | COVERED | `03` §6; `02` |
| OM | §28 CVE/EPSS/KEV prioritization | CUT | → `03`#Cut |
| OM | §29 Phishing infra & pretext | COVERED | `01` §8 (§29.1 typosquat lists); §29.2–29.5 out of scope (phishing) |
| OM | §30 BB submission | OUT-OF-SCOPE | reporting skill |
| OM | §31 Client deliverables | OUT-OF-SCOPE | reporting |
| OM | §32 Self-test | OUT-OF-SCOPE | meta |
| OM | §33 Changelog | OUT-OF-SCOPE | meta |
| OM | Related Skills & Chains | OUT-OF-SCOPE | navigation links |
| OO | §0 When to use | OUT-OF-SCOPE | meta |
| OO | §1 Authorization | OUT-OF-SCOPE | meta |
| OO | §2 Confidence levels | COVERED | `01` §10 |
| OO | §3 Output format | OUT-OF-SCOPE | meta |
| OO | §4 Source hygiene | OUT-OF-SCOPE | meta |
| OO | §5 Do NOT | COVERED | every Floor; `06` §10 |
| OO | §6 General OSINT bookmarks | OUT-OF-SCOPE | link list |
| OO | How to use this skill | OUT-OF-SCOPE | meta |
| OO | References Index | OUT-OF-SCOPE | index (references mapped below) |
| OO | §20 Endpoint interest score | COVERED | `08` §8 (+Cut `08`: thresholds) |
| OO | §21 Mobile app ownership | CUT | → `01`#Cut |
| OO | §39 Attack-path hints | CUT | → `08`#Cut (NOT DONE parts) |
| OO | §49 Self-test | OUT-OF-SCOPE | meta |
| OO | §50 Changelog | OUT-OF-SCOPE | meta |
| OO | Related Skills & Chains | OUT-OF-SCOPE | navigation links |
| OOr | probes-and-wordlists 16.1 Swagger/OpenAPI paths | COVERED | `04` §6 (must-haves) (+Cut `04`: rest → web2-recon list + §16.1) |
| OOr | probes-and-wordlists 16.2 GraphQL paths | COVERED | `04` §6 |
| OOr | probes-and-wordlists 16.3 High-risk ports | CUT | → `03`#Cut (port numbers); service list kept in `03` §9 |
| OOr | probes-and-wordlists 16.4 Missing security headers | CUT | → `03`#Cut |
| OOr | probes-and-wordlists 16.5 Always-on HTTP checks | COVERED | `05` §2 |
| OOr | probes-and-wordlists 16.6 SAML metadata | COVERED | `01` §9 (technique; paths via pointer → §16.6) |
| OOr | probes-and-wordlists 16.7 SSO subdomain prefixes | COVERED | `01` §9; `02` |
| OOr | probes-and-wordlists 16.8 Cloud bucket permutations | COVERED | `06` §5 (+Cut `02`) |
| OOr | probes-and-wordlists 16.9 JS guess-paths | COVERED | `04` §3 |
| OOr | probes-and-wordlists 16.10 Endpoint regex tiers | COVERED | `04` §4 |
| OOr | probes-and-wordlists 16.11 Internal-host leakage | COVERED | `04` §4 |
| OOr | probes-and-wordlists 16.12 Takeover fingerprints | COVERED | `02` §8 (subset; long tail via pointer → §16.12) |
| OOr | probes-and-wordlists 16.13 Copy-paste probes | COVERED | `05` §2; `01` §9; `06` §5; `04` §6; `03` §1 (+Cut `06`: validators) |
| OOr | probes-and-wordlists 16.14 Email security analysis | COVERED | `01` §1 (SPF include tenants, DMARC vendors; rest via pointer → §16.14) |
| OOr | probes-and-wordlists 16.15 Origin discovery / CDN bypass | COVERED | `03` §6 |
| OOr | probes-and-wordlists 16.16 Vendor product fingerprints | COVERED | `03` §5 (+Cut `03`) |
| OOr | probes-and-wordlists 16.17 Cloud-native fingerprints | COVERED | `02` §9 (subset; rest via pointer → §16.17) |
| OOr | probes-and-wordlists 16.18 Container & K8s exposure | CUT | → `03`#Cut |
| OOr | probes-and-wordlists 16.19 CI/CD platform exposure | CUT | → `03`#Cut |
| OOr | probes-and-wordlists 16.20 Documentation/wiki leak paths | COVERED | `01` §9 (paths via pointer → §16.20) |
| OOr | probes-and-wordlists 16.21 WHOIS/RDAP/historical | COVERED | `01` §1–§2 (subset; web fallback, status flags, abuse contact, DomainTools API via pointer → §16.21) |
| OOr | probes-and-wordlists 16.22 DNS record catalog | COVERED | `01` §1 (subset; rest via pointer → §16.22) |
| OOr | probes-and-wordlists 16.23 Wayback CDX deep usage | COVERED | `04` §1 |
| OOr | probes-and-wordlists 16.24 Common-prefix sweep | COVERED | `02` §1, §3 (prefix list via pointer → §16.24) (+Cut `02`) |
| OOr | recon-stack §27, §27.0.1 subdomain source stack | COVERED | `02` §1 (+Cut `02`: keyless one-liners) |
| OOr | recon-stack §27.1 wordlist sources | COVERED | `02` §0; `05` §2 |
| OOr | recon-stack §28–§28.3 infra, CT, web/TLS fingerprint | COVERED | `01` §3, §6; `03` §5 |
| OOr | recon-stack §28.4 TLS deep audit | CUT | → `03`#Cut |
| OOr | recon-stack §28.5 rDNS & IPv6 | COVERED | `01` §5 (+Cut `01`: BGP; Cut `02`) |
| OOr | recon-techniques §41 LinkedIn enumeration | CUT | → `01`#Cut |
| OOr | recon-techniques §42 job-posting stack | COVERED | `01` §9 (platform list via pointer → §42) |
| OOr | recon-techniques §43 chat workspaces | CUT | → `01`#Cut |
| OOr | recon-techniques §44 package registries | COVERED | `01` §9 (registry URLs via pointer → §44) (+Cut `01`: tarball scan, typosquat loop) |
| OOr | recon-techniques §45 satellite imagery | OUT-OF-SCOPE | physical recon |
| OOr | saas-public-surfaces §24 Postman | COVERED | `01` §9 (Postman body/drift fix via pointer → §24) (+Cut `01`: per-workspace walk) |
| OOr | saas-public-surfaces §25 Stack Exchange | CUT | → `01`#Cut |
| OOr | saas-public-surfaces §26 SaaS collaboration | COVERED | `01` §9 |
| OOr | identity-fabric §22.1–22.7 | COVERED | `01` §9 (technique; issuer patterns, tenant-ID PCREs via pointer → §22.1–22.7) |
| OOr | identity-fabric §22.8 M365 deep | CUT | → `01`#Cut |
| OOr | identity-fabric §22.9 GraphQL field suggestion | COVERED | `04` §6 |
| OOr | dork-corpus §18 | COVERED | `06` §6 (+Cut `06`) |
| OOr | dork-corpus §19 | COVERED | `06` §7 (+Cut `06`) |
| OOr | secret-patterns §17 | COVERED | `04` §4 (+Cut `06`: 48-regex catalog) |
| OOr | secret-validators §23 | CUT | → `06`#Cut (permission-gated, `06` §10) |
| OOr | tooling-install §46 | CUT | → `09`#Cut |
| OOr | helpers-and-automation §34, §36 | COVERED | `08` §9 |
| OOr | helpers-and-automation §33, §35, §48 | OUT-OF-SCOPE | AI platforms, generic automation, helper script |
| OOr | breach-and-credentials §11, §12, §15 | CUT | → `01`#Cut (`06` §4 breach indexes) |
| OOr | people-osint §14 company information | COVERED | `01` §7 |
| OOr | people-osint §7–§13 | OUT-OF-SCOPE | people OSINT |
| OOr | severity-matrix §40 | OUT-OF-SCOPE | severity is the validator's rubric |
| OOr | sector-notes §47 | OUT-OF-SCOPE | sector notes, not web recon |
| OOr | specialized-osint §29–§38 | OUT-OF-SCOPE | threat intel, crypto, media, geo, messaging |
| IDD | Fire when you see | COVERED | `06` §1–§5; `05` §2 |
| IDD | Detection | COVERED | `06` §6–§8 (+Cut `06`: debug/metrics sweep) |
| IDD | Exploitation | OUT-OF-SCOPE | exploitation |
| IDD | Escalation ladder | OUT-OF-SCOPE | exploitation; "authenticate with a leaked cred" = NOT DONE (floor) |
| IDD | Bypasses | COVERED | `04` §5 (CDN `.map` suffix, T-0009); config/PDF bypasses out of scope |
| IDD | Payloads | OUT-OF-SCOPE | PDF/CSV/HTML-to-PDF payloads |
| IDD | Tools | COVERED | `05` §2 (git-dumper); `04` §5; `06` §1; `06` §6 (PDF/OOXML metadata tooling) |
| IDD | Notes | COVERED | `06` (C:N rule) |
| IDD | Sources | OUT-OF-SCOPE | meta |
| IDD | Live results | OUT-OF-SCOPE | meta |
| CMD | commands/recon.md (whole) | COVERED | `09` §1–§10, gates; `02`–`06` |
| CMD | commands/surface.md (whole) | COVERED | `09` gates (hand-off ranking); `03` §9 |
| BC | Model | COVERED | SKILL.md Fuzzing doctrine; `05` Doctrine; fuzzer axes stay in BC itself |
| BC | What to fuzz | COVERED | `05` Doctrine ('Positions → tool'); per-position goals/payloads stay in BC itself |
| BC | Payloads | COVERED | `05` §2, §9 (+Cut `05`: boundary values) |
| BC | Detecting hits | COVERED | `05` §1, Response analysis |
| BC | Pipeline | COVERED | SKILL.md Fuzzing doctrine; `05` §12 (→ `09` §8–§10, `06` §8) |
| BC | Commands (+ gaps) | COVERED | `05` §3, §5, §7, §9, §10; `09` §9 (recursion, `?FUZZ=test`, method one-liners), §10 (nuclei sweep) |
| BC | Limits and doctrine | COVERED | `05` Doctrine, Floor; SKILL.md |

## Sources added 2026-12-15 (3bdo-fathi archive, late card notes, wfuzz card)

One row per mapped source section (web-recon parts only; the files' other parts are vuln classes, internal/AD, mobile, file transfers, shells or meta, routed by skill `bb-hunt-methodology`). Status as above: mapper PARTIAL/NET-NEW rows are COVERED once their items landed; CUT = CUT-with-pointer. BHM-NN = `~/bb-system/skills/bb-hunt-methodology/references/NN-*.md` (raw posts read alongside: `~/bb-system/knowledge/3bdo-fathi/`); BHM SKILL = that skill's `SKILL.md`; CR as above; CT = `~/bb-system/methodology/cards/tool/`; AG = `~/.claude/agents/`.

| Source | Status | Where |
|---|---|---|
| BHM-01 Part 1 Picking a Bug Bounty Program (scope intake) | COVERED | `01` §0 (`out_of_scope_vulns.txt`), `02` §9 (non-prod exclusion check); program selection: `01` Cut |
| BHM-01 Part 5 Web Hacking Reconnaissance | COVERED | `01` §7, §9 (acquisitions, jobs, eng blogs); `02` §1–§6; `03` §1, §3, §5 (Java → deserialization), §8, §9 (money/acquisition boost, stack groups); `04` §1–§4 (storage refs, auth/key grep), §8; `05` §2, §3, §5; `06` §8; `08` §1; `09` §1 |
| BHM-01 Part 21 Information Disclosure (recon facts) | COVERED | `03` §5 (error provocation); `04` §3–§5; `05` §2 (leak paths, first-bytes proof, listings); `06` §1, §4–§6, §10; `07` A3 (banner/`X-*` sweep); impact/escalation → validator |
| BHM-01 Part 24 API Hacking (discovery) | COVERED | `04` §6 (local Postman, graphql-cop, Voyager), Floor (Postman CLI); `05` §6 (kr rationale); `07` A3 (response-key inventory), A5 (HAR → OpenAPI); testing → `api-misconfig`/`graphql`/`idor`/`jwt` |
| BHM-01 Part 25 Automated Vulnerability Discovery with Fuzzers | COVERED | SKILL.md Fuzzing doctrine; `05` Doctrine, §2 (list A/B), §11 (sort by Length), Response analysis (outliers), Outputs; `09` §9; `_sources/bootcamp-ch25-fuzzing-notes.md` |
| BHM-01 Bucket summary (bbb-a) | OUT-OF-SCOPE | meta summary of Parts 1–12 (report writing, program selection); its floor flag is enforced in `05` §7, §9 and `09` Floor |
| BHM-01 Bucket summary (bbb-b) | COVERED | via the Part 21/24/25 rows: leak paths `05` §2, error provocation `03` §5, header banners `07` A3; forced browsing/verb drift `05` §3, §6, §7; android candidate = mobile (out of scope) |
| BHM-02 Part 2 Information Gathering: topics, takeaways, workflow | COVERED | SKILL.md Recon Doctrine, JS Mining, WSTG-INFO walk; `07` Completeness gate; `08` §8 |
| BHM-02 WSTG-INFO-01 Search engine discovery & reconnaissance | COVERED | `06` §4, §6 (`intitle:"index of"`), §7; `04` §1 (removed-but-still-served re-probe); `03` §4; `08` §4 |
| BHM-02 WSTG-INFO-02 Fingerprint web server | COVERED | `03` §1, §3, §5 (malformed-request/header-order behaviour); nikto: `03` §5 caveat, `05` Cut |
| BHM-02 WSTG-INFO-03 Review webserver metafiles | COVERED | `05` §2 (`sitemap_index.xml`, `humans.txt`, cross-domain policies); `07` A0, A6; `03` §5 (meta generator); `01` §9 |
| BHM-02 WSTG-INFO-04 Enumerate applications on webserver | COVERED | `03` §3 (2083/7001/10000), §7 (default vhost); `02` §1–§2, §5; `05` §2–§4 (admin/forgotten apps) |
| BHM-02 WSTG-INFO-05 Review webpage content for leakage | COVERED | `04` §3–§5 (HTML comments, hidden inputs, `.map` JSON check, offline rebuild); `07` A4; `06` §3, §10 |
| BHM-02 WSTG-INFO-06 Identify application entry points | COVERED | `07` A3 (`req-names.txt`); `04` §4, §8 (logic params); `05` §5; Attack Surface Detector: `04` Cut |
| BHM-02 WSTG-INFO-07 Map execution paths | COVERED | `07` A2 (`workflows.md`), Completeness gate; `04` §2; `08` §8 |
| BHM-02 WSTG-INFO-08 Fingerprint web application framework | COVERED | `03` §5 (`csrftoken`/`wp-settings-*`, version files, stock error pages, floor-safe wpscan); `04` §3 |
| BHM-02 WSTG-INFO-09 Fingerprint web application (merged into INFO-08 in v4.2) | COVERED | `03` §5 (appliance probes, searchsploit), Decision gates (back-port pitfall); CVE/EPSS/KEV order: `03` Cut |
| BHM-02 WSTG-INFO-10 Map application architecture | COVERED | `03` §0, §2 (edge/LB signals, WAF probe, LB drift, cache status), §6; `07` A3 |
| BHM-02 Part 2 worked chain: source map → admin API | COVERED | `04` §4–§5 |
| BHM-02 Part 3 Configuration & Deployment: topics, takeaways | COVERED | CONF rows below; DotGit-style extensions: `07` Decision gates |
| BHM-02 WSTG-CONF-01 Network infrastructure configuration | COVERED | `03` §3 (admin ports, safe NSE), §5 (searchsploit), Decision gates; default-cred login = floor |
| BHM-02 WSTG-CONF-02 Application platform configuration | COVERED | `05` §1 (debug page in the baseline body), §2 (samples/defaults); Laravel horizon/telescope: `03` Cut |
| BHM-02 WSTG-CONF-03 File extensions handling | COVERED | `05` §2 (`.inc,.asa,.java,.log`; source served as text) |
| BHM-02 WSTG-CONF-04 Old, backup & unreferenced files | COVERED | `05` §2 (`.hg`, `.aws`, archives size-only), §3 (per-file backup names); `04` §1, §4 |
| BHM-02 WSTG-CONF-05 Infrastructure & application admin interfaces | COVERED | `05` §2 (admin path set); `03` §3; `02` §9; `07` A2 |
| BHM-02 WSTG-CONF-06 HTTP methods | COVERED | `05` §7 (nmap `http-methods` safe mode, `Allow` can lie, override on own objects), §8 |
| BHM-02 WSTG-CONF-07 HTTP Strict Transport Security | OUT-OF-SCOPE | a config check, not discovery (header already captured in `07` A3; usually program-excluded) |
| BHM-02 WSTG-CONF-08 RIA cross-domain policy | COVERED | `05` §2 (`crossdomain.xml`/`clientaccesspolicy.xml` + wildcard signal) |
| BHM-02 WSTG-CONF-09 File permission | OUT-OF-SCOPE | gray-box server-side review, not external web recon |
| BHM-02 WSTG-CONF-10 Subdomain takeover | COVERED | `02` §8 (+Cut `02`: remediation order) |
| BHM-02 WSTG-CONF-11 Cloud storage | COVERED | `06` §5 (anonymous list, own-identity ACL re-test), §6; `04` §4 (bucket refs); `02` §8; depth: `06` Cut |
| BHM-02 Part 3 worked example (.git) + Capital One | COVERED | `05` §2; `06` §1, Decision gates |
| BHM-02 Part 13 introspection + WSTG-APIT-01 | COVERED | `04` §6; `07` A5, Completeness gate |
| BHM-02 Part 13 authz, injection, DoS, batching, fix markers | OUT-OF-SCOPE | exploitation/hunting (skills `graphql`, `idor`, `rate-limit-bypass`) |
| BHM-02 Part 13 generic API Top 10 + REST steps | COVERED | `04` §6; `05` §6; `07` A3, A5 |
| BHM-02 Cloudflare internals (Anycast, Unimog, XDP, Pingora, Quicksilver, Keyless SSL) | OUT-OF-SCOPE | architecture background, no recon action |
| BHM-02 Cloudflare: fingerprint | COVERED | `03` §0, §2 (`cf-ray`, edge cache status) |
| BHM-02 Cloudflare: direct-to-origin hypothesis + origin-leak list | COVERED | `03` §6 (+ MX/SPF candidates, fetcher egress IP) |
| BHM-02 Cloudflare: origin-lock assessment, 0-RTT replay, WAF mechanics | CUT | → `03`#Cut (origin locks, 0-RTT, WAF-before-cache); decode-mismatch rung: `04` §5 |
| BHM-02 Bucket summary (wstg) | COVERED | floor flags match `06` §5, §10 and `05` §7; bucket-ACL candidate → `06` §5 |
| BHM-02 Maps-to lines (Parts 2, 3, 13, Cloudflare) | OUT-OF-SCOPE | navigation links |
| BHM-03 Part 3 Information Gathering (Web Edition) | COVERED | `01` §1–§2, §7 (Wayback apex history); `02` §2 (zone by IP), §3 (dnsenum), §5 (nested vhost re-seed); `03` §5 (meta generator, distro banner, nikto), §7 (`--append-domain`, no-DNS hits); `04` §1, §2, §4 (HTML comments, bucket refs); `05` §2 |
| BHM-03 Part 26 Attacking Web Applications with Ffuf | COVERED | `05` §2 (accepted extensions, `.phps/.php7`), §3, §4, §5 (Content-Type, error oracle), §9, §11 (`-e` vs keywords, clusterbomb size), Response analysis (lists/ranges); `02` §5 |
| BHM-03 Part 38 Web Fuzzing | COVERED | `05` §1, §2 (HEAD/Range proof, autoindex), §3 (`-e` bare word, dir-only pass), §5, §9, Response analysis; `02` §3, §5 |
| BHM-03 Part 14 Using Web Proxies (fuzzer/discovery features) | COVERED | `05` §9 (`-enc` chain order), §11 (Intruder); `09` Decision gates (see what a tool sends, no proxy); interception/ZAP Active Scan out (Floor §1.7) |
| BHM-03 Part 15 Vulnerability Assessment (scanning facts) | COVERED | `06` §8, Decision gates (attribute each hit to its host/ip); `03` §0, §3 |
| BHM-03 Part 27 Hacking WordPress (enumeration) | COVERED | `03` §5 (plugin `readme.txt` Stable tag, floor-safe wpscan), Cut (WP user lists); skill `tech-cms-apps` |
| BHM-03 Part 23 API Attacks (discovery) | COVERED | `05` §6 (`v0` version drift); `03` §5 (Kestrel); `04` §6; `07` A3 |
| BHM-03 Part 39 Web Service & API Attacks (discovery) | COVERED | `04` §6 (SOAP/WSDL discovery), Cut (SOAP/REST exploitation); `05` §2 (mazen160 list) |
| BHM-03 Bucket summary (htb-web-a) | OUT-OF-SCOPE | meta + non-recon card candidates; floor flags recorded by the mapper |
| BHM-03 Bucket summary (htb-web-b) | OUT-OF-SCOPE | vuln-class candidates; its ffuf-card gap is filled by `05` §2–§11 |
| BHM-04 Part 4 Footprinting: DNS (NS/AXFR, sub-zones, brute at the target NS) | COVERED | `02` §0 (`fierce-hostlist.txt`), §2 (sub-zone AXFR), §3 (NS-direct brute), Floor (cap) |
| BHM-04 Part 4 IMAP/POP3 cert commonName/organizationName | COVERED | `03` §3 (tlsx `993,995`) |
| BHM-04 Part 4 banner grabs, full-range + TCP/UDP scans, odd ports | COVERED | `03` §3 |
| BHM-04 Part 4 FTP/SMB/RPC/NFS, SMTP user enum, SNMP, SQL, Oracle TNS, IPMI, labs | OUT-OF-SCOPE | non-web service attack (BHM-04); brute/anonymous logins = floor |
| BHM-04 Part 25 port scanning (`-p-`, `-sV -sC`, `-oA`, `--script-updatedb`, UDP caps) | COVERED | `03` §3 |
| BHM-04 Part 25 OS guess from reply TTL | COVERED | `03` §3 (`--reason` TTL) |
| BHM-04 Part 25 `-oA` XML → xsltproc report | COVERED | `03` Outputs |
| BHM-04 Part 25 NSE `--script vuln` (http-enum → robots.txt) | COVERED | `03` §3 (safe-NSE rule); `05` §2 (robots.txt) |
| BHM-04 Part 25 DNS server version (`dns-nsid`) | COVERED | `02` §2 (NS software) |
| BHM-04 Part 25 firewall/IDS evasion labs (decoys, source port 53) | OUT-OF-SCOPE | floor: no block/IDS evasion; network-level |
| BHM-04 Part 25 defense blueprint, MITRE ATT&CK/CWE | OUT-OF-SCOPE | course narrative |
| BHM-04 Part 11 triage sweep (web ports → EyeWitness/aquatone) | COVERED | `03` §3 (8180/10000 …), §8 (+Cut `03`: aquatone/EyeWitness) |
| BHM-04 Part 11 vhost discovery (Host fuzz, hosts file) | COVERED | `02` §5; `03` §7 (no-DNS hits, operator hosts-file line); `05` Response analysis |
| BHM-04 Part 11 WordPress (slugs, readme Stable tag, wpscan + API token) | COVERED | `03` §5 |
| BHM-04 Part 11 version files (Joomla, Drupal, Tomcat, ColdFusion) | COVERED | `03` §5 (CMS versions) (+Cut `03`: tech-* skills, BHM-04 Part 11) |
| BHM-04 Part 11 Jenkins version | COVERED | `03` §5 (`X-Jenkins` header); the default-cred route = floor |
| BHM-04 Part 11 Splunk, PRTG, osTicket, WebLogic versions | COVERED | `03` §3 (7001/8000 …), §5 (appliances/devtools list) |
| BHM-04 Part 11 GitLab (`/help`, explore public + internal, user enum) | COVERED | `03` §5 (`/help`); `06` §1 (internal projects); user enumeration = floor |
| BHM-04 Part 11 CGI discovery (`.bat/.cmd`, `/cgi-bin/`, zero-length 200) | COVERED | `05` §2, Response analysis |
| BHM-04 Part 11 IIS tilde (8.3 short names) | CUT | → `05`#Cut (scanner + prefix expansion; skill `tech-dotnet-iis`) |
| BHM-04 Part 11 searchsploit | COVERED | `03` §5 (Feed the router) |
| BHM-04 Part 11 exploitation and non-discovery content | OUT-OF-SCOPE | exploitation (tech-* and vuln skills); many floor conflicts |
| BHM-04 Part 10 Attacking DNS (`dig ns`, brute at the target NS, sub-zone AXFR) | COVERED | `02` §2, §3 |
| BHM-04 Part 10 misc (CoreFTP HTTPS store, FTP on odd ports) | COVERED | `03` §3; `05` §8 |
| BHM-04 Part 10 FTP/SMB/SQL/RDP/email attacks, labs | OUT-OF-SCOPE | non-web service attack |
| BHM-04 Completeness pass: Tomcat manager roles without credentials | COVERED | `05` §2 (Confirm by body) |
| BHM-04 Completeness pass: hidden vhost via a GitLab README | COVERED | `02` §5 (re-seed the Host list) |
| BHM-04 Completeness pass: secrets in commit history | COVERED | `06` §1 |
| BHM-04 Completeness pass: Nagios XI version after login | OUT-OF-SCOPE | post-login with found credentials (Floor §1.3); lab flag |
| BHM-08 Ch1 Prepare Your Computer | OUT-OF-SCOPE | investigator OpSec and personas (skill `bb-browser-ops`); persona engineering conflicts with no-evasion |
| BHM-08 Ch2 Linux Investigation VMs | OUT-OF-SCOPE | lab provisioning |
| BHM-08 Ch3 Search Engines | COVERED | `06` §6 (cross-engine re-runs, off-www and content-anchored dorks, Bing `contains:`), Decision gates (`cache:`/`related:`); `04` §1 (CDX sensitive sweep, `id_` bytes); `08` §4 (dork watch); `02` §1 |
| BHM-08 Ch4 Facebook OSINT | OUT-OF-SCOPE | people-OSINT |
| BHM-08 Ch5 Twitter / X OSINT | OUT-OF-SCOPE | tracking individuals |
| BHM-08 Ch6 Instagram, LinkedIn & Others | OUT-OF-SCOPE | staff rosters, social engineering (job postings: `01` §9) |
| BHM-08 Ch7 Online Communities | COVERED | `01` §9 (PullPush), Cut (Stack Exchange, chat workspaces); `06` §1, §4, §6 |
| BHM-08 Ch8 Email Addresses (org format only) | COVERED | `01` §1, §9 (SMTP `RCPT`/`VRFY` NOT DONE; format from role addresses, commits, doc metadata), Decision gates (DMARC `p=none`) |
| BHM-08 Ch9 Usernames | OUT-OF-SCOPE | tracking individuals across platforms |
| BHM-08 Ch10 People Search Engines | OUT-OF-SCOPE | private individuals |
| BHM-08 Ch11 Telephone Numbers | OUT-OF-SCOPE | private individuals |
| BHM-08 Ch12 Online Maps & GEOINT | OUT-OF-SCOPE | geolocation of media |
| BHM-08 Ch13 Documents & Metadata | COVERED | `06` §6 (Document metadata: harvest loop, shape-only person tags, OOXML, PDF), Decision gates (untrusted docs, FOCA/metagoofil), Cut (in-app leaks → playbooks) |
| BHM-08 Ch14 Photographs & Reverse Image Search | OUT-OF-SCOPE | facial recognition, image forensics (favicon pivot: `03` §5) |
| BHM-08 Ch15 Video Analysis & Forensics | OUT-OF-SCOPE | media forensics |
| BHM-08 Ch16 Domain Names & DNS | COVERED | `01` §1 (`stripe-verification=`, `servers.mcsv.net`), §2, §6, §7; `02` §1, §2, §8; `03` §1; `08` §3 |
| BHM-08 Ch17 IP Addresses & Networks | COVERED | `01` §1, §3, §5; `03` §4, §6 (cert serial pivot, `Received:` hops) |
| BHM-08 Ch18 Government & Corporate Records (org records only) | COVERED | `01` §7 (Exhibit 21, OpenCorporates), Decision gates |
| BHM-08 Ch19 Custom Python Tools | COVERED | `03` Floor; `05` Response analysis; `08` §9; `01` §9; `04` §8 |
| BHM-08 Ch20 API Sniffing & Web Exploitation (discovery) | COVERED | `07` §0, A3 (response-key inventory), A5; `04` §6 (`includeDeprecated`); `05` §6 |
| BHM-08 Ch21 Android Emulation for OSINT | OUT-OF-SCOPE | mobile (skill `apk-redteam-pipeline`) and locating people |
| BHM-08 Ch22 Methodology & Automation with Recon-ng | CUT | → `01`#Cut (Recon-ng v5 workspace, `contacts` unused); named in `02` §1 |
| BHM-08 Ch23 Radio Frequency & SIGINT | OUT-OF-SCOPE | not web |
| BHM-08 Ch24 OSINT Workflow & Investigative Reporting | COVERED | `08` §9 (reproduction package); ACH/BLUF → validation and reporting skills |
| BHM-08 From Dark Web Fame to Digital Attribution | OUT-OF-SCOPE | attribution of a named individual |
| BHM-08 Building a Python-Based System Information Gathering Tool | OUT-OF-SCOPE | LAN nmap wrapper (web parts already in `03` §3, §5) |
| BHM-08 Building an Advanced Reconnaissance & DNS Enumeration Framework | COVERED | `01` §1 (SRV labels); `02` §3, §6 (wildcard gate); `03` §0, §2, §6 (resolver diff); `05` Doctrine, §3; `09` §0–§1 |
| BHM-08 Bucket summary (osint) | COVERED | SKILL.md Course depth (`00-playbooks.md`); floor flags match the Floor |
| CR external-recon-methodology.md "Added from 3bdo-fathi archive" → bug-bounty-bootcamp-part-5 | COVERED | `01` §7, §9, §10; `02` §1; `04` §4, §8; `05` §2, §3, §5; `06` §1, §3; `08` §1 |
| CR external-recon-methodology.md addendum → htb-academy-part-13 | COVERED | `02` §2, §5; `03` §3 (gnmap census), §7 (no-DNS hits); `05` §4 |
| CR external-recon-methodology.md addendum → osint-techniques-chapter-3 | COVERED | `06` §6 (multi-engine, content-anchored); `02` §1 (search-engine sweep); `04` §1 (CDX slice, `id_`); `01` §7 |
| CR external-recon-methodology.md addendum → osint-techniques-chapter-16 | COVERED | `01` §1; `08` §3; `02` §10; `03` §9 |
| CR external-recon-methodology.md addendum → osint-techniques-chapter-6 | COVERED | `01` §9 (job-ad stack dork, ads only) |
| CR external-recon-methodology.md addendum → osint-techniques-chapter-7 | COVERED | `01` §9 (PullPush, bodies only), Cut (chat workspaces) |
| CR external-recon-methodology.md addendum → osint-techniques-chapter-13 | COVERED | `06` §6 (Document metadata, naming shapes only), Cut (playbook depth) |
| CR external-recon-methodology.md addendum → osint-techniques-chapter-18 | COVERED | `01` §7 (Exhibit 21) |
| CR external-recon-methodology.md addendum → osint-techniques-chapter-22 | CUT | → `01`#Cut (Recon-ng workspace); named in `02` §1 |
| CR external-recon-methodology.md addendum → building-recon-dns-enumeration-framework | COVERED | `01` §1 (CAA, SOA, SRV); `02` §6 (wildcard gate); `03` §1, §6 (resolver diff); `05` §3 |
| CR fuzzing.md addendum → bug-bounty-bootcamp-part-25 | COVERED | `05` §2, §7, §9, Response analysis; SKILL.md Fuzzing doctrine |
| CR github-leaked-secrets.md addendum → appsec-devsecops-part-5 | COVERED | `06` §1, Decision gates (`fetch-depth: 0`) |
| CR github-leaked-secrets.md addendum → bug-bounty-bootcamp-part-21 | COVERED | `06` §1, §7, §10; `04` §4 |
| CR github-leaked-secrets.md addendum → mobile-pentesting-guide-chapter-2 | COVERED | `06` §3, §10, Cut (Frida) |
| CR github-leaked-secrets.md addendum → osint-techniques-chapter-9 | COVERED | `06` §1 (commit-email tie to the org) |
| CR github-leaked-secrets.md addendum → osint-techniques-chapter-7 | COVERED | `06` §1 (staff dotfiles: org strings only) |
| CT web-tool-wfuzz.md (whole card + raw page) | COVERED | `05` §8 (fuzzhttpbypass), §11 (flags, `BBB` baseline, `--hs/--ss`, iterators), Decision gates (letter clashes), Floor (NOT DONE brute/UA fuzzing, cap row), Cut (matrix params, `-V`, encoders, `--ip`); `09` §0 (install) |
| CT third-party-tools-and-resources.md (recon rows) | COVERED | `01` §5; `02` §1; `03` §1, §3, §4; `04` §2; `06` §1; long tail: `09` Cut |
| CM `COVERAGE-MODEL.md` L23–42 (DFD + STRIDE, WSTG seeding) | OUT-OF-SCOPE | threat modelling = Orient (`08` §8, +Cut `08`: DFD/STRIDE); WSTG seeding → SKILL.md WSTG-INFO walk |
| AG bb-osint-recon.md | COVERED | SKILL.md Delegation (contract `architecture/subagents.md`) |
| BHM SKILL recon routing rows (§1 hunt flow, §2 router, §4 Floor overrides) | COVERED | SKILL.md Course depth (flow step 2, Cloudflare depth for `03` §6, wfuzz card for `05`, Floor overrides) |
