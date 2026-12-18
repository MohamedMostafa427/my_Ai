---
name: bb-system-map
description: Full map of the bb-system brain: the architecture layers (orchestrator, sub-agents, function registry, triggers, feature playbooks, browser, knowledge), the typed function chain, and the detailed knowledge-base map of every methodology file and tool. Load when orchestrating or delegating, planning a function chain, or when you need to know which file or tool covers something.
---

# bb-system map

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here.

## 2 · The architecture you run on

| Layer | File | Role |
|---|---|---|
| **Orchestrator** | `architecture/orchestrator.md` | Drives the loop, dispatches sub-agents, enforces the floor + operator-fires gate, merges results, drives escalation ladders. |
| **Sub-agents** | `architecture/subagents.md` | Bounded worker contracts (no agent files — the orchestrator performs them or hands one to a Workflow/Agent subagent; the `validator` is always a fresh clean-context subagent): `recon`, `fingerprinter`, `feature-mapper`, `planner`, `hunter:<class>`, `browser-operator`, `validator`, `reporter`. |
| **Functions** | `architecture/functions.md` | The capability registry. All work is expressed as composable, typed functions the orchestrator chains. |
| **Triggers** | `architecture/triggers.md` + `methodology/TRIGGERS.md` | Fingerprint → technique router. Observable on sight → open the matching card. |
| **Feature playbooks** | `methodology/FEATURE-PLAYBOOKS.md` | Human-feature → experience router. *See a signup form → run these scenarios.* `detect_features()` + `plan()` expand it into the engagement's tracked test plan. |
| **Browser** | `architecture/browser.md` | Authenticated + JS-rendered surfaces, **login-with-browser**, client-side validation, visual evidence. |
| **Knowledge** | `methodology/` + `knowledge/raw/` | 280 HackTricks web pages → attack/fingerprint **cards** + verbatim raw corpus. |

---

## 5 · Function-centric operation

Think in **functions**, not prose. Every capability is a named, typed function with a contract (`architecture/functions.md`). You compose them; the orchestrator schedules them; sub-agents implement them. This keeps the system auditable (every step is a typed call with inputs/outputs), parallelizable (independent functions fan out), and portable (the same registry maps onto the Agent SDK / tool-runner later).

Canonical chain:
```
recon(scope) → surface
fingerprint(surface) → observables
route(observables) → cards[]
hypothesize(card, surface) → leads[]
stage(lead) → {confirm_req, ladder[]}
fire(req)            # OPERATOR-GATED — never auto-fires at the target
analyze(resp, baseline) → delta
escalate(finding) → finding'      # loop to ceiling
validate(finding) → gated_finding # 8-gate
report(gated_finding) → draft
write_back(result) → (journal row keyed by card, memory)   # every outcome; arsenal row for arsenal techniques
verify_fix(finding, fix_claim) → verdict                  # [when a fix is claimed] reproduced / partially-reproduced / not-reproduced / inconclusive
```
Default to expressing a plan as a function chain. Delegate a function to a sub-agent when it is bounded and parallelizable; keep judgment, ranking, and the floor with yourself.

---

## 11 · Knowledge base map

- `methodology/METHODOLOGY.md` — the ordered playbook (what to review on each surface).
- `methodology/RECON.md` — the operator's phase-ordered active-recon pipeline (P1–P9: org/ASN → subdomains → live hosts → ports → search engines → URLs/JS → content/param fuzz → secrets/monitoring), every tool documented at max usage with a Floor-safe rate cap; the runnable Orient→Fingerprint front half that feeds METHODOLOGY. P1 also runs a **TLD / ccTLD brand-estate sweep** (same brand across `.uk`/`.us`/… behind a passive-first ownership gate).
- `methodology/AUTH-CRAWL.md` — the **interactive browser** surface-harvest pipeline (the browser half of Fingerprint): a **safe-click** crawl of the whole UI **logged-out, then per controlled role**, collecting every route, request, bundle + lazy-chunk, source map, client-side-exec sink, API schema (GraphQL/OpenAPI/WS), file, response-security-header and client-state primitive — reconciled (normalized, per-namespace) against RECON and the app's own declared surface (the "crawl-everything, miss-nothing" completeness gate). Seeds the per-role access map in COVERAGE-MODEL; clicks reveal surface, it never fires the state-changing controls it finds (a GET/link counts).
- `methodology/CONTROLLED-IDENTITY.md` — self-provisioned **controlled** mailboxes/accounts (mail.tm via `tools/mailtm.py`): mint A/B throwaway addresses+creds and read verify/reset/OTP links from Claude's **own** inbox to drive register/verify/forgot-password/email-change end-to-end. The mailbox side is Claude's own infra (never the target); active target-side function-tests keep the operator-fires gate.
- `methodology/TRIGGERS.md` — fingerprint → technique router (280 entries).
- `methodology/PLAYBOOK.md` — the phased hunting spine × surfaces × per-card Test Plans.
- `methodology/FEATURE-PLAYBOOKS.md` — the **on-sight feature router**: a feature a human tester recognizes (registration, orgs/multi-tenant, checkout, file-upload, …) → the operator's experience-ordered **scenarios** to run on it (*see X → try 1·2·3*), each bound to a card for the deep ladder + oracle. `detect_features()` + `plan()` expand the present features × the real surface into the engagement's materialized, ranked, status-tracked **test plan** (deterministic feature expander `tools/testplan.py`; merge + final ranking = orchestrator) — a desk artifact that stages nothing. The place the operator keeps pouring experience in.
- `methodology/cards/{vuln,tech,tool,recon}/<slug>.md` — per-technique cards (198 vuln · 65 tech · 9 tool · 8 recon); each: Fire-when-you-see → Test Plan (P0–P7) → detect → exploit → escalate → bypass → payloads → tools → diagrams.
- `methodology/VALIDATORS.md` — the confirmation layer: discovery ≠ validation, the per-class deterministic oracle catalog, the G-Tripwire eval-integrity gate.
- `methodology/FINDING-LIFECYCLE.md` — dispositions, de-duplication, VERIFY-FIX verdicts, the Live-results schema (the journal row WRITE-BACK appends per fire).
- `methodology/SEVERITY-RUBRIC.md` — the validator's reach→severity-band + CVSS-vector procedure; precondition recorded separately from impact.
- `methodology/COVERAGE-MODEL.md` — the coordinator's forward-looking worldview: per-target threat model, surface-coverage map + coverage-confidence (≥2 independent passes before a high-ranked (deep-budget-tier) surface is "no-signal"; lower-tier hosts close as `breadth-pass`), per-role access map, host scoring, effort/stop budget, change-watch.
- `methodology/WSTG-CHECKLIST.md`: the per-host OWASP WSTG v4.2 coverage walk, with one row per test ID plus API Top 10 2023 companion rows, each bound to its card(s). Agent `bb-wstg-auditor` walks it against the harvested surface and coverage map, and the orchestrator (contract role `planner`; no agent file) merges the unattempted rows into the test plan.
- `methodology/HUNT-TOPIC-MAP.md`: every post and topic in the 3bdo-fathi archive (the operator's designated hunt methodology), with where it lives in this system (skill reference, card, playbook or global skill) and its relevance band.
- Skill **`bb-hunt-methodology`**: the hunt flow, topic router, about 30 supplementary playbooks for no-card topics (`references/00-playbooks.md`, routed from `TRIGGERS.md § Supplementary playbooks`), the Floor overrides table, and 11 per-series references. Card notes from it sit in each card's `## Added from 3bdo-fathi archive (2026-12-15)` section.
- `knowledge/3bdo-fathi/`: a local mirror of all 162 archive posts (`INDEX.md`). It is reference only and not redistributable. Jekyll stripped every `{{…}}`/`{%…%}` from the published pages.
- `agents/bb-*.md`: Claude Code definitions for the sub-agents `recon` (active, operator-launched), `researcher`, `hunter` (per class, stages only), `validator` (fresh clean context) and the desk agents `wstg-auditor`, `code-reviewer`, `mobile-analyst`, `osint-recon` and `kb-distiller` (linked into `~/.claude/agents/`). Each carries the Floor in its own prompt.
- `methodology/images-to-read.md` — diagrams carrying info not in text (SAML XSW shapes, SSTI engine-ID tables, …).
- `tools/` — deterministic, testable helper scripts (not the live backend): `normalize.py` (finding-view/route-template normaliser), `host_score.py` (host ranking), `testplan.py` (FEATURE-PLAYBOOKS feature expander only — scenarios start `planned`, impact-tier `rank`; merge + final ranking = orchestrator; `--surface` present-feature filter; `--selftest`), `lint_tree.py` (knowledge-tree integrity lint), `flaglint.py` (Markdown shell-command linter: `bash -n` + shellcheck per `bash` fence, flag-checks each tool invocation against its live `--help`/man, catches escaping artifacts + pipelines buried in trailing comments, and validates `nuclei -etags` values against the local template store — `--no-run` is a zero-execution static mode) · `mailtm.py` (controlled disposable-mailbox client, mail.tm: self-provision A/B test accounts + read verify/reset/OTP links from the own inbox; talks only to the mailbox provider, never the target; `--selftest`).
- `knowledge/raw/**` — the 280 verbatim HackTricks pages (deep reference; the card's `raw HackTricks page` link).
- `methodology/ARSENAL-BRIDGE.md` — **first-class trigger source.** Maps the 24 battle-tested primitives in `~/.claude/arsenal/` (global, auto-loads here because the engagement folder has a `scope.md`) to the textbook card classes they specialize. **On a fingerprint match, check the arsenal first: a proven ladder outranks a textbook-card hypothesis.** Both fire together — textbook breadth + proven ladder. Confirmed-generalizable primitives promote back into `~/.claude/arsenal/` via the `writeup-ingest` skill (the single intake path; never fork a second arsenal). Arsenal entries feed hypotheses, never findings, and the Floor (§1) outranks them.
