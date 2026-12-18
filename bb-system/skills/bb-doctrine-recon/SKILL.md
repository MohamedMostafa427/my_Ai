---
name: bb-doctrine-recon
description: The one consolidated web-recon skill for any bug-bounty engagement. It holds recon doctrine plus the whole pipeline (scope/org/ASN/brand estate, subdomains & DNS, live hosts/ports/fingerprint/origin, URLs & JS & source maps & API discovery, content/parameter/method/header fuzzing, secrets/leaks/dorks/nuclei/OOB, browser auth-crawl, monitoring & change-watch, command quickref), with one reference file per phase. Load before any recon pass, /recon, /surface, mine-js, bundle or source-map work, fuzzing (ffuf/wfuzz/feroxbuster/Intruder), content or parameter discovery, dorking, or subdomain enumeration, and whenever a task names subfinder/amass/dnsx/puredns, crt.sh or CT logs, asnmap/mapcidr/cdncheck, httpx, naabu/nmap/masscan, Shodan/Censys/FOFA, origin IP, favicon/JARM, katana, gau/waybackurls/waymore, jsluice, Swagger/OpenAPI/GraphQL discovery, arjun/x8, 403 bypass, trufflehog/gitleaks, nuclei, interactsh, subdomain takeover, vhosts, wordlists, new-asset/JS change monitoring, or WSTG-INFO rows.
---

# Web recon: doctrine and consolidated pipeline

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here.

This skill **compacts all the web-recon knowledge** on this machine: `SKILL.md` = doctrine + pipeline map; `references/` = each phase's full knowledge, de-duplicated across every source (open only the phase you're in). **The original sources stay on disk; nothing was deleted.** Each reference ends with a `## Sources` list pointing to them for depth: `methodology/RECON.md` (the most detailed), `RECON-QUICKREF.md`, `AUTH-CRAWL.md`, `COVERAGE-MODEL.md`, `methodology/cards/recon/`, and global skills `web2-recon`, `web-fuzzing`, `subdomain`, `osint-methodology`, `offensive-osint`, `bb-local-toolkit`, `sec-88`, `info-and-document-disclosure`. Commands: `/recon`, `/surface`.

## Pipeline map: open the reference for the phase you're in

| Phase | What happens | Reference |
|---|---|---|
| P0 / P1 | scope intake + scope files · organization, ASN/IP space, WHOIS/RDAP/reverse-WHOIS, DNS/TXT tenancy, certificates · CIDR → PTR/cert identities · acquisitions and estate pivots · brand/TLD/ccTLD estate (ownership gate) · web OSINT (code, jobs, packages, public SaaS, SSO/IdP tenants, mobile apps) · confidence and asset graph | `references/01-scope-org-estate.md` |
| P2–P4 | resolvers, keys, DNS wordlists · passive and active subdomains · AXFR · brute force and permutation · vhost and CORS-origin sweeps · resolve and wildcard strip · liveness hand-off and dedup · dangling DNS and takeover · subdomain type (incl. serverless/PaaS hostnames) → hunt strategy | `references/02-subdomains-dns.md` |
| P4–P6 | scope clip + CDN strip (mapcidr, cdncheck) · live-host probing and cluster dedup · ports and services (safe NSE) · Shodan/Censys/FOFA · tech, edge-appliance, favicon/JARM fingerprints · CDN/WAF and origin IP · vhost caveats · screenshots · host ranking | `references/03-hosts-ports-fingerprint.md` |
| P7 | archives and index APIs (CDX filters) · live crawl · JS bundles and lazy chunks · JS mining (endpoints, params, secrets offline, flags, hosts) · source maps · Swagger/GraphQL/WS discovery · sink greps · URL dedup and classification | `references/04-urls-js-sourcemaps.md` |
| P8 | fuzzing doctrine · wordlists and always-on exposure paths · content/dir/vhost discovery · parameter mining · API routes · method, header and value fuzzing · 401/403 probing · response analysis | `references/05-content-param-fuzzing.md` |
| P9 | GitHub/code-search leaks · secrets in JS and app builds · paste/DB/breach leaks · buckets · Google and GitHub dorks · nuclei (`$EX` exclusion set) · interactsh OOB · secret handling and non-authenticating liveness | `references/06-secrets-leaks-dorks.md` |
| Browser | logged-out crawl, then each controlled role · safe-click walk · request capture · client code and exec sinks · API surface · files and well-knowns · storage · cross-subdomain reconciliation · completeness gate | `references/07-browser-auth-crawl.md` (+ skill `bb-browser-ops`) |
| Ongoing | continuous monitoring (anew → notify → cron) · subdomain/CT/URL/JS/GitHub watches · JS drift procedure · change-watch (what counts as new evidence) · coverage confidence and endpoint interest score · manifests, journal and learning-loop write-back | `references/08-monitoring-changewatch.md` (+ skills `bb-js-drift-check`, `bb-learning-loop`) |
| Any | prereqs, wordlists, resolvers · master chain · best one-liners per phase · tool index · kill signals and `/surface` hand-off · cap table | `references/09-quickref.md` |

Shared conventions (every reference): `[passive]` = no packet to target-owned infra, `[active]` = operator-fired, in scope, rate-capped; scope files `in_scope.txt`, `in_scope_cidrs.txt`, `out_of_scope.txt`, `out_of_scope_cidrs.txt` (`01` §0); every live nuclei run carries `$EX` (`06` §8); pin one identifying UA with `-H 'User-Agent: bugbounty-<handle>'` (httpx and nuclei rotate it by default); found secrets are reported, never used.

Recorded source notes: `references/_sources/` (Bootcamp ch.25 fuzzing notes; `COVERAGE-MATRIX.md`: every source section → reference section, Cut pointer or out-of-scope reason).

**Course depth:** skill `bb-hunt-methodology` (3bdo-fathi archive) runs recon as hunt-flow step 2 (after Orient's DFD/STRIDE, before app mapping = `07`) and routes recon back here. Its recon `references/`: `01-bug-bounty-bootcamp` parts 5, 21, 24, 25 · `02-owasp-wstg` parts 2, 3, 13 + "The Deep Infrastructure Architecture of Cloudflare" (origin locks; cards `uncovering-cloudflare`, `proxy-waf-protections-bypass`) · `03-htb-web` parts 3, 14, 15, 23, 26, 27, 38, 39 · `04-htb-services-apps-footprinting` parts 4, 10, 11, 25 · `08-osint-recon` ch. 3, 7, 8, 13, 16-20, 22, 24 + DNS-enumeration framework (org assets only) · `00-playbooks.md` (dorks/archives, doc metadata, DNS records, screenshots, admin apps). Cards: `tool/web-tool-wfuzz`; "Added from 3bdo-fathi archive" notes in `recon/{external-recon-methodology,fuzzing,github-leaked-secrets}`. Its SKILL.md §4 Floor overrides (no Tor/proxy rotation, no people-OSINT, never test a leaked key) bind every recon source.

**Delegation:** active recon (the P2–P9 phases you name, scope-clipped, rate-capped from live.json `rules`, unauthenticated) can go to agent `bb-recon` — launching it is the deliberate operator launch; passive organisation OSINT can go to agent `bb-osint-recon` (contract `architecture/subagents.md`): third-party sources only (never target hosts), raw JSON observables back (`assets[]`, redacted `leaks[]`, `hints[]`, `needs_scope_confirmation[]`). Paste matching Trigger cells into its prompt; run `TRIGGERS.md` + arsenal routing yourself on what returns (global `CLAUDE.md` rule 9), and scope-check every asset before any active rung. Per-host coverage gaps: agent `bb-wstg-auditor`.

## WSTG-INFO walk: recon's rows
Recon seeds coverage, it does not close it. In the per-host WSTG walk (`methodology/WSTG-CHECKLIST.md`, agent `bb-wstg-auditor`, COVERAGE-MODEL §1 "Seeding (b)") the INFO rows are this skill's output: give each applicable row a disposition (`08` §8) and cite `WSTG-v42-<ID>` in clean negatives.

| WSTG ID | Test | Where |
|---|---|---|
| INFO-01 | Search engine discovery & reconnaissance | `06` §4, §6–§7; `04` §1; `03` §4; `08` §4 |
| INFO-02 | Fingerprint web server | `03` §1, §3, §5 |
| INFO-03 | Review webserver metafiles | `05` §2; `07` A0, A6; `03` §5; `01` §9 |
| INFO-04 | Enumerate applications on webserver | `03` §3, §7; `02` §1–§2, §5; `05` §2–§4 |
| INFO-05 | Review webpage content for leakage | `04` §3–§5; `07` A4; `06` §3 |
| INFO-06 | Identify application entry points | `07` A3; `04` §4, §8; `05` §5 |
| INFO-07 | Map execution paths | `07` A2, Completeness gate; `04` §2; `08` §8 |
| INFO-08 | Fingerprint web application framework | `03` §5; `04` §3 |
| INFO-09 | Fingerprint web application (merged into INFO-08 in v4.2) | `03` §5, Decision gates, Cut |
| INFO-10 | Map application architecture | `03` §0, §2, §6; `07` A3 |

CONF rows recon also seeds: CONF-01 → `03` §3, §5 · CONF-02–05, -08 → `05` §1–§3 · CONF-06 → `05` §7 · CONF-10 → `02` §8 · CONF-11 → `06` §5.

---

# Recon Doctrine

Recon generates hypotheses, not findings. Run it to **exhaust** the in-scope surface.

Check engagement memory (MEMORY.md, `hunt-memory/journal.jsonl`) first: passes recorded as exhausted are not re-run without new evidence (a redeploy, a new host, a new feature).

- **Passive first, then active.** Passive steps (third-party sources, archives, certificate logs, code search) never touch the target. Active steps send traffic to it: the operator launches them deliberately, bounded and rate-capped, against in-scope hosts verified in `scope.md` and `execution/profiles/live.json`.
- **Every output is a lead.** Fuzzers, scanners and crawlers generate *candidates*. A human, and then an independent validator, decides what is real.
- **Persist raw as you go** under `recon/<pass>-<date>/`, and end each pass with a `MANIFEST.md` (what was collected, what's net-new, what's still unharvested) plus one `journal.jsonl` line (Brain §9.1, skill `bb-learning-loop`).
- **Observables feed the router.** Headers, cookies, bundle strings, banners and URL shapes go to `fingerprint.md`, `methodology/TRIGGERS.md` and the arsenal routing table *before* you form hypotheses.

---

## Passive Recon

* ASN/IP mapping
* subdomain enumeration (every variant)
* historical DNS
* acquisition/legacy domain discovery
* Wayback review
* JS bundle collection — all of them
* source-map discovery
* CDN/origin analysis
* technology fingerprinting

---

## Active Recon

Targeted, bounded, intentional — but cover everything in scope:

* endpoint enumeration
* hidden API discovery
* GraphQL introspection
* parameter mining
* cache behavior analysis
* auth-flow tracing
* payment-state mapping
* rendering surface discovery

Tempo is high but bounded: **saturate the surface, never the server.** Availability impact is out of bounds.

---

# JS Mining (Mandatory, Exhaustive)

Every major JS bundle gets analyzed. No exceptions.

Extract:

* hidden endpoints
* internal API paths
* feature flags / debug toggles
* admin routes
* upload handlers
* rendering libraries
* webhook paths

Search for:

* secrets / tokens
* environment configs
* telemetry configs
* cloud references
* internal service names

Analyze:

* source maps
* route tables
* lazy-loaded modules
* admin panels
* hidden feature gates

Workflow: katana → jsluice → grep → manual review. High-signal manual analysis beats blind automation, but you do both and miss nothing.

---

# Fuzzing doctrine (Bug Bounty Bootcamp ch.25, merged with `web-fuzzing`)

- **A fuzzer generates candidates; it is not a bug oracle.** Fuzz five positions: paths, parameter names, parameter values, headers, HTTP method. Mutate real captured requests with curated lists.
- **Lists built from the target win.** Build wordlists from the app's own JS, API docs, recon output and archived URLs before falling back to generic SecLists.
- **Take a baseline, then filter.** Never trust status codes alone. Auto-calibrate (`-ac`) and filter or match on size, words, lines, regex, timing, a unique reflected marker, and error signatures. Tuning the filters is most of the work.
- **Pipeline:** recon → `httpx` → ffuf/wfuzz/feroxbuster/Intruder → `nuclei` known-issue pass → triage → manual confirmation.
- **Limits:** fuzzers find surface and signatures, not logic. The bugs that pay (access control, logic, chains) need a human, and fuzz-only methodology produces duplicates.
- **Floor:** fuzzing is the easiest way to overload a service or drift out of scope. It must be operator-launched, in scope and rate-capped (`-rate`/`-p`), follow the program's automation rules, never brute-force authentication, and keep its raw output.

Details and every command: `references/05-content-param-fuzzing.md`.
