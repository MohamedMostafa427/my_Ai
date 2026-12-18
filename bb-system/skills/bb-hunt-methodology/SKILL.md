---
name: bb-hunt-methodology
description: The operator's hunt methodology distilled from the 3bdo-fathi archive (all 162 posts — Bug Bounty Bootcamp ×25, OWASP WSTG ×13, HTB Academy ×41, eCPPT ×10, OSINT ×24, AppSec/DevSecOps ×12, Android/mobile ×17, RE, social engineering, standalone). Holds the end-to-end hunt flow (program pick → recon → WSTG walk per category → per-class attack → chain → report), a topic→reference→card→skill router, ~30 supplementary playbooks for topics with no card (BFLA/forced browsing, verb tampering, default creds, client-side controls, CI/CD pipelines, Android IPC/deeplink/WebView, document metadata, …), and the Floor overrides for where the sources go too far. Load when planning or walking a hunt, choosing what to test next on a host, running the WSTG coverage pass, hunting a mobile app / source code / CI-CD surface, or when asked "what does our methodology say about X".
---

# Hunt methodology (3bdo-fathi archive)

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here, and §"Floor overrides" below lists exactly where the sources ask for more than the Floor allows.

**What this is.** The user designated the archive at https://3bdo-fathi.github.io/archives/ as *our methodology for hunting*. Every post (162) was mirrored to `knowledge/3bdo-fathi/` (index: `knowledge/3bdo-fathi/INDEX.md`) and distilled — every topic, technique, command and payload, paraphrased — into `references/`. Net-new items were also folded into the matching technique cards as an `## Added from 3bdo-fathi archive (2026-12-15)` section, so the cards stay the deep ladder and this skill is the *order of work* plus everything that has no card.

**How to use it.** Open `SKILL.md` for the flow and the router; open one `references/` file for depth on the topic you are on. Cards are still where Test Plans, oracles and escalation ladders live — this skill tells you *which* card to open *when*.

**Command names.** The terminal `hunt <name>` is the engagement scaffolder (`~/.claude/scripts/hunt.sh`). The in-session `/hunt`, `/recon`, `/surface` and `/autopilot` commands are separate vendored tools, not this methodology. `/autopilot` (an autonomous loop) conflicts with operator-fires and `/surface` is broken (it needs a missing `recon-ranker` agent) — do not use either on an engagement.

---

## 1 · The hunt flow (mapped onto the Loop)

The archive's books teach the same arc; we run it through the system Loop (`SYSTEM-PROMPT.md §3`):

| Step | What the methodology says (source) | System hook |
|---|---|---|
| **0 · Pick & read the program** | Asset type is the first filter (higher entry barrier → fewer dupes: mobile/API/source > web app > social site); read scope *verbatim* incl. vuln exclusions (self-XSS, clickjacking w/o action, missing headers, DoS, unproven scanner output); prefer fast response + fair payout; VDPs/large scopes for reputation; one program, dig deep (Bootcamp 1) | engagement `scope.md`, `/scope`; exclusions pre-filter leads |
| **1 · Orient** | Understand the business: money flows, data classes, acquisitions, stack from job posts/eng blogs; threat-model with DFD + STRIDE per trust-boundary crossing (AppSec 2–3, WSTG 1) | `COVERAGE-MODEL.md §1a` threat model |
| **2 · Recon (passive → active)** | org/ASN/CT/passive DNS → subdomain brute + permutation → resolve + wildcard gate → liveness/tech/screenshots → ports → archives + JS mining → content/param/vhost fuzzing (Bootcamp 5, 25; HTB 3, 4, 25, 26, 38; OSINT ch.1–3, 13, 16–17, 19–20; WSTG INFO) | `RECON.md` P1–P9, skill `bb-doctrine-recon`, agent `bb-osint-recon` |
| **3 · Map the application** | Capture every flow (Chrome network log → HAR, Floor §1.7) with two controlled accounts; catalogue every object reference, role, feature, entry point; note weird behaviour (WSTG INFO-06/07/10; Bootcamp 4) | `AUTH-CRAWL.md`, skill `bb-browser-ops`, `FEATURE-PLAYBOOKS.md` |
| **4 · Walk the WSTG categories** | CONF → IDNT → ATHN → ATHZ → SESS → INPV → ERRH → CRYP → BUSL → CLNT → APIT; each test ID has an observable and a card | `methodology/WSTG-CHECKLIST.md`, agent `bb-wstg-auditor` → orchestrator merge (contract role `planner`) |
| **5 · Attack per class** | Each class chapter: find the input → probe → confirm → bypass filters → escalate (Bootcamp 6–24; HTB 7–9, 17–20, 23, 27–31, 39; eCPPT 8) | `TRIGGERS.md` → card Test Plan; `references/01`, `03` |
| **6 · Chain & escalate** | Never report a minor bug alone if it chains: open redirect → OAuth token theft; SSRF → outbound confirmation → safe internal reachability → one metadata credential document as proof if the program allows (redacted at capture, never used; no sweeps, no lateral movement — SYSTEM-PROMPT §8/§13); XSS → action-in-victim-context; IDOR read → write → ATO; keep an *informatives log* as chain fuel (Bootcamp 2, 17) | skill `bb-doctrine-vuln-classes`, `/chain` |
| **7 · Report** | 8 parts: title (`[vuln] on [endpoint] leads to [impact]`), summary, honest severity + CVSS vector, numbered repro with prerequisites, PoC, realistic impact, mitigation, independent 8-gate validator first (VALIDATORS.md); `/triage` only as an optional pre-submit filter; manage report states and conflicts with evidence (Bootcamp 2) | skill `bb-doctrine-reporting`, `/report` |
| **8 · Sustain** | Notes per target (endpoints, features tested/untested, weird behaviours); bug-slump reset = break → build a skill → fresh angle (Bootcamp 2, 4) | `bb-learning-loop`, engagement memory |

Special surfaces, each with its own track:
- **Source code available** (repo leak, open source, JS + source maps, decompiled APK) → fast grep pass then source→sink tracing (Bootcamp 22; AppSec 8) — agent `bb-code-reviewer`, `references/09`.
- **Mobile app in scope** → static harvest of the app's web/API surface first, then component/deeplink/WebView/storage tests, dynamic only on own device (Bootcamp 23; Android Internals; Mobile guide; TLS-pinning playbook) — agent `bb-mobile-analyst`, `references/10`, skill `apk-redteam-pipeline`.
- **APIs** → enumerate (spec, JS, versions, verbs) then OWASP API Top-10 per endpoint (Bootcamp 24; HTB 23, 39; WSTG APIT) — `references/01 §API`, `03`, card `web-api-pentesting`, skill `graphql`.
- **CI/CD & supply chain** → exposed consoles, build logs, pipeline-definition injection, dependency confusion (AppSec 4, 6, 10) — `references/00-playbooks.md §CI/CD`, card `dependency-confusion`.
- **Internal / network scope** (only when `scope.md` explicitly authorises it — almost never in web BB) → `references/04`, `05`, `06`.

### Which order governs what

1. **Host order** — `tools/host_score.py` descending, money/business hosts boosted by hand (COVERAGE-MODEL §4).
2. **Next test on a host** — the ranked test plan: impact × exploitability × evidence; ties broken by the SYSTEM-PROMPT §8 class priority (broken access control > stored/client-side injection > sensitive info exposure > SSRF & fetchers > business logic); a proven arsenal ladder outranks a textbook card.
3. **WSTG category order** (CONF → … → APIT) — the order of the *coverage walk* (completeness check), not a priority.
4. **METHODOLOGY.md checklist order** — a breadth checklist by input shape, not a priority.
5. **testplan.py `rank`** — an impact tier inside generated feature scenarios; one input to (2), not the final order.

## 2 · Topic router

| Topic | Reference (depth) | Cards (ladder + oracle) | Global skills |
|---|---|---|---|
| Program selection, notes, reporting, report states | `01` Bootcamp 1–2, 4 | — | `bb-doctrine-reporting`, `report-writing`, `triage`, `validate` |
| HTTP, encoding, sessions vs tokens, JWT, SOP | `01` Bootcamp 3 | `hacking-jwt-json-web-tokens`, `cors-bypass` | `jwt`, `cors` |
| Recon pipeline, subdomains, JS, content/params | `01` Bootcamp 5, 25 · `03` HTB 3, 26, 38 · `04` HTB 4, 25 · `08` | `recon/*`, `tool/web-tool-wfuzz` | `bb-doctrine-recon`, `web-fuzzing`, `web2-recon` |
| OSINT on organisations (CT, DNS, archives, documents, code) | `08` | `external-recon-methodology`, `github-leaked-secrets`, `wide-source-code-search` | `osint-methodology` |
| XSS (reflected/stored/DOM/blind), CSP | `01` Bootcamp 6 · `03` HTB 28 | `xss-cross-site-scripting`, `dom-xss`, `content-security-policy-csp-bypass` | `xss`, `csp-bypass` |
| Open redirect | `01` Bootcamp 7 | `open-redirect`, `url-format-bypass` | `open-redirect` |
| Clickjacking | `01` Bootcamp 8 | `clickjacking` | `clickjacking` |
| CSRF | `01` Bootcamp 9 | `csrf-cross-site-request-forgery` | `csrf` |
| IDOR/BOLA, BFLA, forced browsing, verb tampering | `01` Bootcamp 10, 17 · `03` HTB 30 · `00` §BFLA, §verb tampering | `idor`, `403-and-401-bypasses`, `mass-assignment-cwe-915` | `idor`, `api-misconfig` |
| SQL injection, sqlmap | `01` Bootcamp 11 · `03` HTB 17–18 | `sql-injection`, `mysql-injection`, `second-order-injection-sqlmap`, `tool/sqlmap` | `sqli` |
| Race conditions | `01` Bootcamp 12 | `race-condition` | `race-condition` |
| SSRF | `01` Bootcamp 13 · `03` HTB 20 | `ssrf-server-side-request-forgery`, `cloud-ssrf`, `url-format-bypass` | `ssrf` |
| Insecure deserialization | `01` Bootcamp 14 | `deserialization`, `phar-deserialization`, java/.NET cards | `deserialization` |
| XXE | `01` Bootcamp 15 · `03` HTB 30 | `xxe-xee-xml-external-entity` | `xxe` |
| SSTI / template injection | `01` Bootcamp 16 · `03` HTB 20 | `ssti-server-side-template-injection`, `jinja2-ssti`, `client-side-template-injection-csti` | `ssti` |
| Logic errors, access control | `01` Bootcamp 17 · `02` BUSL/ATHZ | `business-logic-vulnerabilities`, `bypass-payment-process` | `business-logic` |
| RCE, command injection | `01` Bootcamp 18 · `03` HTB 8 · `07` eCPPT 8 | `command-injection`, `file-upload`, `file-inclusion` | `rce`, `command-injection` |
| SOP bypass: CORS, postMessage, JSONP | `01` Bootcamp 19 | `cors-bypass`, `postmessage-vulnerabilities`, `xssi-cross-site-script-inclusion` | `cors`, `postmessage`, `xssi` |
| SSO: cookie sharing, SAML, OAuth | `01` Bootcamp 20 | `saml-attacks`, `oauth-to-account-takeover` | `saml`, `oauth` |
| Information disclosure | `01` Bootcamp 21 · `00` §info-disclosure | `debug-and-admin-endpoints`, `git`, `sensitive-information-exfiltration` | `info-and-document-disclosure` |
| Code review | `01` Bootcamp 22 · `09` | `tool/code-review-tools` | `security-review` |
| Android apps | `01` Bootcamp 23 · `10` · `00` §mobile | `firebase-realtime-database`, `open-redirect` (deeplinks) | `apk-redteam-pipeline` |
| API hacking (REST, GraphQL, SOAP) | `01` Bootcamp 24 · `03` HTB 23, 39 · `02` APIT | `web-api-pentesting`, `graphql`, `dotnet-soap-wsdl-client-exploitation` | `graphql`, `api-misconfig` |
| Fuzzing | `01` Bootcamp 25 · `03` HTB 26, 38 | `recon/fuzzing` (binary), `tool/web-tool-wfuzz` | `web-fuzzing` |
| Authentication, brute-force *resistance*, reset flows | `03` HTB 6–7 · `02` ATHN | `login-bypass`, `reset-password`, `rate-limit-bypass`, `2fa-bypass` | `ato`, `mfa-bypass`, `rate-limit-bypass` |
| File inclusion / upload | `03` HTB 9, 29 · `07` eCPPT 8 | `file-inclusion`, `lfi2rce-*`, `file-upload` | `file-inclusion`, `file-upload` |
| Session security | `03` HTB 31 · `02` SESS | `hacking-with-cookies`, `cookie-tossing` | `cookie-security` |
| WordPress & common apps (Tomcat, Jenkins, GitLab, Splunk, PRTG, osTicket, WebLogic…) | `03` HTB 27 · `04` HTB 11 · `00` §common-apps | `tech/*` (`apache`, `jira`, `iis-…`, `drupal`, `joomla`, …) | `tech-cms-apps`, `tech-java-jvm` |
| WSTG coverage walk | `02` · `methodology/WSTG-CHECKLIST.md` | (per-row) | agent `bb-wstg-auditor` |
| Threat modelling, secure SDLC, CI/CD, dependencies | `09` | `dependency-confusion`, `github-leaked-secrets` | `supply-chain-attack-recon` |
| Cloudflare / CDN internals, origin discovery | `02` (standalone) | `uncovering-cloudflare`, `proxy-waf-protections-bypass` | `waf-bypass` |
| Internal: footprinting, services, shells, Metasploit, file transfers | `04` | `network-privesc-…` | `cloud-and-ad` |
| Internal: AD, Linux/Windows privesc, pivoting, CrackMapExec | `05` | — | `cloud-and-ad` |
| Passwords/hashcat, stack BOF, Wi-Fi | `06` | `hacking-jwt-…` (`-m 16500`) | `memory-corruption` |
| eCPPT (asm, BOF, network, AD, privesc, C2, client-side), Practical RE | `07` | — | — |
| Social engineering (reference only) | `11` | — | — |

## 3 · Supplementary playbooks (topics with no card)

The card set is pinned 1:1 to the 280 HackTricks pages, so topics the archive teaches that have **no card** live as playbooks in `references/00-playbooks.md` (each: fire-when-you-see · test steps · signal · Floor note · related cards), and are routed from `methodology/TRIGGERS.md § Supplementary playbooks`. Covered there (all 30): broken function-level authorization & forced browsing · HTTP verb tampering · default credentials · client-side-only controls · weak password policy & guessable recovery · session-management lifecycle · fail-open authorization & error-handling probing · generic information disclosure · search-engine dorking & web archives · document metadata & redaction leaks · DNS record intelligence · location/distance oracles · cloud storage bucket ACLs · browser storage review · weak TLS & cleartext transport · screenshot triage at scale · CI/CD poisoned pipeline execution · exposed CI/CD consoles · common admin apps (Jenkins, GitLab, Splunk, PRTG, osTicket, WebLogic, Nagios XI, Tomcat CGI) · thick clients · program selection & engagement intake · legacy & low-priority coverage rows (INPV-13, CLNT-08/CONF-08, CONF-09, INPV-16) · Android app surface harvest · Android component/IPC attacks · deeplink → WebView · TLS interception & pinning bypass · Frida/objection · mobile local data exposure · client-integrity/attestation trust · native-app OAuth.

## 4 · Floor overrides (where the sources go further than we may)

The sources are textbooks and lab walkthroughs; several steps are fine in a lab and forbidden in a live program. **The Floor wins every time:**

| Source says | We do instead |
|---|---|
| XSS PoC that exfiltrates cookies/localStorage, logs keystrokes, or rewrites the page into a fake login (Bootcamp 6, HTB 28, 31) | Benign DOM marker / `console.log` in another controlled user's context; impact *described*, not performed. Never `alert/confirm/prompt` while Claude drives the browser (freezes automation); an `alert(document.domain)` PoC is fine in the report. |
| "Test the leaked key" — `aws sts get-caller-identity`, enumerate-iam, log in with a found secret (Bootcamp 21, AppSec 5/8) | Prove the secret is real and reachable *without using it* (format, scope, where exposed); report. Credentials are never used to authenticate anywhere (Floor §1.3). |
| SSRF/XXE → read IAM credentials from metadata; Gopher to Redis/MySQL; SSRFmap port sweeps (Bootcamp 13, 15; HTB 20) | Outbound confirmation + safe reachability, then **one** metadata credential document as proof unless the program's rules forbid it — secret values redacted at capture, reported, never used, validated or reused (SYSTEM-PROMPT §8). No state-changing internal protocol (no Gopher to Redis/MySQL), no metadata or port sweeps, no lateral movement. |
| sqlmap `--dump`, `--os-shell`, `--file-write`, `INTO OUTFILE` web shell, `xp_cmdshell`, `--risk=3` on write sinks, `DROP/UPDATE` demos (Bootcamp 11, HTB 17–18, 39, AppSec 11) | One row / version banner / `current_user` proves it; everything past that is an operator-approval rung, write/exec rungs reference-only. |
| Web-shell upload, RFI/log-poisoning reverse shells, weevely, LinPEAS/pspy (Bootcamp 18, HTB 9, 29, eCPPT 8); delete files to prove a delete primitive | A file-write proof is a non-executing benign marker (a `.txt`, or a static `<?php echo '<token>'; ?>` with no input handling), removed right after proof (cleanup of your own artifacts is restoration, VALIDATORS §5); an exec proof is a benign marker (`id`/hostname once) or a bare OOB callback; no persistent file, no command-taking shell, no post-exploitation. A delete primitive is recorded as reachable-but-unfired, never fired (Floor §1.4). |
| Login/OTP/security-question brute force, password spraying, rockyou via xmlrpc (HTB 6, 7, 23, 27) | Low-volume lockout/rate-limit test **on a controlled account**; the absence of a limit is the finding. Never iterate real users. |
| IDOR DELETE on another user's object, ID enumeration sweeps (Bootcamp 10, HTB 30) | Writes only on your own B account, as a reversible benign marker; never delete (Floor §1.4) — a delete capability is recorded as an unproven precondition; enumeration shown as a bounded pattern across your own two IDs. |
| Race conditions on money endpoints, CSRF fund transfers, clickjacking an account-delete button (Bootcamp 8, 9, 12) | Minimal proof on controlled accounts with no real value moved; frame a non-destructive action. |
| Billion-laughs, GraphQL nested-query DoS, ReDoS, SMS-OTP flooding (Bootcamp 15, 24; HTB 23, 39) | Availability attacks are out. A tiny bounded batch on your own account proves a missing limit. |
| CORS PoC that ships the victim's response to a collaborator (Bootcamp 19) | Render the read response inside the PoC page only. |
| Common-app admin-console RCE: Jenkins Groovy, Tomcat WAR, Splunk app, PRTG notification, theme editor, Drupalgeddon admin creation (HTB 11, 27) | Reaching the console / version leak / default-cred login (reported, not used further) is the proof; code execution only with explicit program authorisation and a benign marker. |
| Internal network/AD: Responder, spraying, Kerberoasting, DCSync, pivoting, privesc exploits, EternalBlue (HTB 10, 12–13, 16, 21–22, 33–34; eCPPT 3–7) | Reference only unless `scope.md` explicitly authorises internal testing. |
| Wi-Fi/WPS/WEP attacks, buffer-overflow exploit dev (HTB 35–37, 40–41; eCPPT 1–2) | Reference only. |
| Social engineering, pretexting, phishing, physical intrusion, keyloggers (SE ch.1–9, keylogger post, OSINT ch.1/6, HTB 24) | Reference only; the Floor forbids targeting real people. |
| Investigating private individuals: people search, geolocation, facial recognition, dating-app trilateration, breach-data pivoting on people (OSINT ch.4–7, 9–12, 14–15, 18, 21, 23; attribution post) | Never. OSINT here is about *organisation assets* only; an API that leaks user location is reported from your own controlled accounts. |
| Tor/proxy rotation to evade a target's rate limits (OSINT ch.19) | Never evade the target's controls at volume; pause-on-signal applies. |
| Repackaging/patching a third-party app, using leaked attestation keyboxes (Mobile guide ch.2, Android ch.13) | Own copy on own device only, as tooling; third-party key material is never used. |

## 5 · Agents that carry this methodology

Defined in `~/bb-system/agents/` (linked into `~/.claude/agents/`), each carrying the Floor in its own prompt; contracts in `architecture/subagents.md`:
`bb-recon` (active recon P2–P9, operator-launched, rate-capped) · `bb-researcher` (stack → CVEs/writeups) · `bb-hunter` (one spawn per vuln class; stages confirm + ladder) · `bb-validator` (fresh clean context; 8-gate verdict) · `bb-wstg-auditor` (WSTG coverage gaps → plan items) · `bb-code-reviewer` (source→sink leads) · `bb-mobile-analyst` (APK static → web surface + component leads) · `bb-osint-recon` (passive org-asset OSINT) · `bb-kb-distiller` (maintenance: ingest the next source the same way).

## 6 · References

| File | Covers | Relevance |
|---|---|---|
| `references/00-playbooks.md` | supplementary playbooks for no-card topics (§3) | web-bb-core |
| `references/01-bug-bounty-bootcamp.md` | Bootcamp parts 1–25 | web-bb-core |
| `references/02-owasp-wstg.md` | WSTG parts 1–13 + Cloudflare internals + pipeline automation | web-bb-core |
| `references/03-htb-web.md` | HTB 1, 3, 6–9, 14–15, 17–18, 20, 23–24, 26–31, 38–39 | web-bb-core |
| `references/04-htb-services-apps-footprinting.md` | HTB 2, 4, 10, 11, 16, 25, 33 | web-bb-support / infra |
| `references/05-internal-ad-privesc-pivoting.md` | HTB 5, 12, 13, 21, 22, 34 | infra-internal |
| `references/06-passwords-bof-wireless.md` | HTB 19, 32, 35–37, 40–41 | infra / reference |
| `references/07-ecppt-reverse-engineering.md` | eCPPT 1–10, Practical RE 1–5 | mixed / reference |
| `references/08-osint-recon.md` | OSINT 1–24, attribution, Python info-gathering, DNS framework | osint-recon |
| `references/09-appsec-code-review-cicd.md` | AppSec/DevSecOps 1–11, SecOps module 1 | appsec-code-review |
| `references/10-mobile-android.md` | Android Security Internals 1–13, Mobile guide 1–3, TLS pinning | mobile |
| `references/11-social-engineering-reference.md` | SE ch.1–9, keylogger post | reference-only |

Each reference keeps, per post: the complete topic checklist, the techniques/commands, what it maps to, and the bucket's floor flags. Mirror of the originals: `knowledge/3bdo-fathi/` (Jekyll stripped every `{{…}}`/`{%…%}` at publish time, so template payloads in the mirror are blank; the SSTI cards are authoritative).
