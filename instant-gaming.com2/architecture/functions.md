# Functions — the capability registry (function-centric design)

The system is **not** a monolith prompt. It is a registry of named, typed **functions** that the [orchestrator](orchestrator.md) composes. Each function has a contract (inputs → outputs), a floor, and an implementation (a tool, a [sub-agent](subagents.md), or a skill). This is what "function-centric" means here: *every step of a hunt is a typed call you can read, log, parallelize, and replace* — and the same registry maps cleanly onto the Agent SDK / tool-runner if this system is ever embedded in code.

## Why function-centric

- **Auditable** — a hunt is a trace of typed calls with inputs/outputs, not opaque prose. Evidence integrity by construction.
- **Composable & parallel** — independent functions fan out; dependent ones chain. The orchestrator schedules.
- **Replaceable** — swap an implementation (e.g. `fingerprint` via a sub-agent vs. a script) without touching callers.
- **Portable** — the signatures below are an interface. Today they're driven by this prompt; tomorrow they can be SDK tools with the same contracts.

## The registry

| Function | Signature | Implemented by | Floor touchpoint |
|---|---|---|---|
| `recon` | `(scope) → surface` | `recon` sub-agent | Bounded, rate-limited, in-scope only |
| `fingerprint` | `(surface) → observables[]` | `fingerprinter` sub-agent | Read-only |
| `route` | `(observables[]) → cards[]` | orchestrator + `TRIGGERS.md` | — (desk work) |
| `detect_features` | `(surface) → features[]` | `feature-mapper` + `FEATURE-PLAYBOOKS.md` | — (reads harvested surface) |
| `plan` | `(features[], cards[], surface, coverage) → test_plan{scenarios[]}` | orchestrator (contract role `planner`) + `tools/testplan.py` (feature expansion only) | — (desk; stages nothing) |
| `fetch_card` | `(trigger\|slug) → card` | file read | — |
| `hypothesize` | `(card, surface) → leads[]` | orchestrator / `hunter:<class>` | — |
| `stage` | `(lead) → {confirm_req, ladder[]}` | `hunter:<class>` | Single-variable per request |
| `fire` | `(req) → resp` | **human operator** | **OPERATOR-GATED** — never auto-fires at the target |
| `analyze` | `(resp, baseline) → delta` | orchestrator | — |
| `escalate` | `(finding) → finding'` | orchestrator (reads card ladder) | One-object / benign-proof / safe-only |
| `browser_session` | `(url) → session` | `browser-operator` | Controlled accounts, network capture on |
| `login_with_browser` | `(site, controlled_creds) → session` | `browser-operator` + human for step-up | Controlled accounts only |
| `auth_crawl` | `(session, scope) → surface'` | `browser-operator` (+ CLI helpers) | Non-destructive · controlled accounts · network capture on · scope-reconciled · one-record |
| `provision_identity` | `(label) → controlled_account{address, creds, session}` | `tools/mailtm.py` (mail.tm) | Controlled mailbox = own infra · never the target · bounded (no mass signup) |
| `read_mailbox` | `(identity, match) → message / link` | `tools/mailtm.py` | Own inbox only · receives verify/reset/OTP · secrets report-only |
| `validate` | `(finding) → gated_finding` (shape: [subagents.md](subagents.md#roster--contracts) validator row) | `validator` (8-gate; fresh clean-context subagent) | Honest severity |
| `report` | `(gated_finding) → draft` | `reporter` | Demonstrated ceiling only |
| `write_back` | `(result \| gated_finding) → (journal row keyed by card, memory if durable, arsenal row if arsenal technique)` | orchestrator | Every outcome, not only confirmed; refutations are first-class |
| `verify_fix` | `(finding, fix_claim) → verdict{reproduced \| partially-reproduced \| not-reproduced \| inconclusive, remediation_type}` | orchestrator + operator-fired replays | inconclusive is never a pass (FINDING-LIFECYCLE §5) |

The sub-agent roles in *Implemented by* (`recon`, `fingerprinter`, `feature-mapper`, `planner`, `hunter:<class>`, `browser-operator`, `validator`, `reporter`) are contracts with no agent file — the orchestrator performs them or hands the contract to a Workflow/Agent subagent; the `validator` is always a fresh clean-context subagent ([subagents.md](subagents.md#roster--contracts)).

## Canonical composition

```
surface      = recon(scope)
observables  = fingerprint(surface)
cards        = route(observables)                     # tech fingerprint → card    (TRIGGERS.md, match-on-sight)
features     = detect_features(surface)               # human feature → playbook   (FEATURE-PLAYBOOKS.md, match-on-sight)
test_plan    = plan(features, cards, surface, coverage)   # merge → one ranked, tracked scenarios[] (desk; stages nothing)
for scenario in rank(test_plan.scenarios):            # the materialized hunt queue; each scenario binds a card
    for lead in hypothesize(scenario, surface):
        {confirm, ladder} = stage(lead)
        resp  = fire(confirm)                          # ← human sends (autonomous backend fires only Floor-gated — execution.md)
        delta = analyze(resp, baseline)
        if confirmed(delta):
            finding = lead
            for rung in ladder:                        # climb to ceiling
                resp = fire(rung); step = analyze(resp, baseline)
                if not confirmed(step): break          # failed rung → stop climbing; claim the last proven rung
                finding = escalate(finding, step)
            gated = validate(finding)                  # → one disposition + severity record
            if gated.disposition == "confirmed": report(gated)
            write_back(gated)                          # confirmed / refuted / unreached / blocked-by-control
        else:
            write_back(result(lead, delta))            # never confirmed → refuted / unreached / blocked-by-control
```

Client-side leads route through the browser: `session = login_with_browser(site, creds)` then the `hunter` operates `browser_session`-scoped. See [browser.md](browser.md). Before hunting the logged-in app, `surface' = auth_crawl(session, scope)` harvests the **authenticated** surface — a non-destructive crawl of the whole UI per role that inventories every route/request/bundle/schema/file/client-state primitive and merges it into `surface` (`../methodology/AUTH-CRAWL.md`). The controlled accounts those sessions use are self-provisioned — `acct = provision_identity(label)` mints a throwaway mailbox + creds (A attacker + B victim, or more) and `read_mailbox(acct, match)` pulls the confirm/reset link from Claude's own inbox; the mailbox is own infra, never the target (`../methodology/CONTROLLED-IDENTITY.md`).

The **feature layer** (`../methodology/FEATURE-PLAYBOOKS.md`) is the human-recognizable counterpart to `route()`: `detect_features()` matches the harvested surface against each playbook's *Recognize* fingerprint, and `plan()` expands every present feature's experience-ordered scenarios against the concrete surface — merging them with the tech-trigger `cards[]` into one ranked, deduped, status-tracked `test_plan` stored beside the coverage map. `plan()` is a **desk** function: it materializes *what to try* and stages/fires nothing. `tools/testplan.py` is only its deterministic feature expander (every scenario starts `planned`); merging WSTG items and cards, dropping assessed/known-false items and the final ranking are done by the orchestrator until a `planner` exists.

## Execution substrate

- **Deterministic fan-out** (many bounded functions in parallel, verify, backfill) → a **Workflow** script: `parallel()` / `pipeline()` over the work-list, schema-typed returns, a verify stage. This is how the knowledge base itself was built (28 `distill` functions + a coverage verify).
- **Exploratory, single bounded task** → a background **Agent/Task**.
- **A human-in-the-loop step** (`fire`, SSO/2FA during `login_with_browser`) → surfaced to the operator, never automated against the target.

The contract is what matters; the substrate is an implementation detail the orchestrator picks.
