# Sub-agents — the workers

Sub-agents are bounded roles the [orchestrator](orchestrator.md) dispatches. Each has a **contract**: typed inputs, typed outputs, allowed tools, and the floor. A sub-agent proposes and produces — it never fires at the target unprompted and cannot grant a floor exception. They return **structured data, not prose**.

> Two substrates implement a sub-agent: (a) a background **Agent/Task** for exploratory work, (b) a **Workflow** step for deterministic fan-out (see [functions.md](functions.md#execution-substrate)). The roster below is substrate-agnostic.

## Roster & contracts

| Sub-agent | Input | Output (typed) | Tools | Fires at target? |
|---|---|---|---|---|
| **`recon`** (`bb-recon`) | engagement dir + phases to run | `surface{hosts[], endpoints[], params[], bundles[], storage[]}` + raw `observables[]` + `skipped[]`/`blocked[]`/`needs_scope_confirmation[]` | RECON.md P2–P9 tools via Bash (httpx/dnsx/katana/jsluice/ffuf…), rate flags from live.json `rules` | Bounded recon only — operator-launched, unauthenticated, GET/HEAD, scope-clipped, rate-capped; fail-closed launch gate on `confirmed:true` |
| **`fingerprinter`** *(contract)* | `surface` | `observables[]{where, signal, value}` | http client, header/bundle/error inspection | No — reads responses already captured |
| **`feature-mapper`** *(contract)* | `surface` | `features[]{id, where_seen, confidence}` | the surface inventory + `../methodology/FEATURE-PLAYBOOKS.md` | No — reads the harvested surface |
| **`planner`** *(contract)* | `features[]`, `cards[]`, `surface`, `coverage` | `test_plan{scenarios[]{id, feature, card, action, expect, rank, status}}` | `FEATURE-PLAYBOOKS.md`, the bound cards, `tools/testplan.py` | No — desk; stages and fires nothing |
| **`hunter:<class>`** (`bb-hunter`) | `card`, `surface`, controlled creds | `leads[]{endpoint, capability, expected_signal, variable, confirm_req, ladder[]}` | request staging (in-page fetch / curl), the card, browser (if client-side) | **No** — stages only; operator fires |
| **`browser-operator`** *(contract)* | `url`/flow, controlled creds | `session`, **authenticated surface inventory** (routes·endpoints·params·bundles·schemas·files·state), DOM/JS findings, screenshots/GIF | Claude-in-Chrome, its network log | Authenticated browsing + non-destructive crawl, controlled accounts only |
| **`validator`** (`bb-validator`) | candidate dir (+ operator's replay capture) | `gated_finding{disposition, gates[8]{pass, why}, severity{band, cvss_v3_1, demonstrated_reach, precondition}, evidence[]}` | stage 1 replay plan → operator fires → stage 2 verdict; Bash for local parsing only | **No** — operator re-fires; always a fresh clean-context spawn |
| **`reporter`** *(contract)* | `gated_finding` | `draft{summary, steps, evidence, impact, remediation}` | templates | No |
| **`wstg-auditor`** | `surface`, `coverage`, `../methodology/WSTG-CHECKLIST.md` | `items[]{wstg_id, test, status, surface[], evidence, cards[]}` + `not_applicable[]` | Read/Grep only | **No** — desk; walks every OWASP WSTG test ID against the harvested surface and returns the applicable-but-unattempted ones for `planner` |
| **`code-reviewer`** | source on disk (repo, JS bundles + maps, decompiled APK) | `leads[]{file, line, source, sink, missing_control, class, card}` + `secrets[]` (redacted) + `deps[]` | Read/Grep only | **No** — desk; source→sink tracing (Bootcamp ch.22 method + AppSec pitfall greps) |
| **`mobile-analyst`** | in-scope APK on disk | `{app, web_surface[], secrets[], components[], webviews[], pinning, leads[]}` | local jadx/apktool/grep, no network | **No** — static only; dynamic (Frida/objection/pinning bypass) is staged for the operator |
| **`osint-recon`** | org name, `scope` | `assets[]{type, value, source, ownership}` + `leaks[]` + `hints[]` | third-party sources only (search, CT logs, archives, code search) | **No** — passive, never touches target hosts; organisation assets only, never private individuals |
| **`researcher`** (`bb-researcher`) | fingerprinted stack (product+version, features) | `stack[]`, `cves[]{match, preconditions, public_poc}`, `techniques[]`, `already_covered[]`, `ingest_candidates[]` | Read/Grep/Write + WebSearch/WebFetch (third-party sources, searched by product not target) | **No** — desk; a version match is `unreached`; candidates go to `writeup-ingest` via the orchestrator |
| **`kb-distiller`** *(maintenance)* | a batch of mirrored source docs | `<bucket>.md` (topics · techniques · maps-to) + `<bucket>.cardnotes.jsonl` | Read/Grep/Write in the central install | **No** — knowledge ingestion only, never in an engagement |

The non-*(contract)* rows are defined as Claude Code agents in `~/bb-system/agents/bb-*.md` (symlinked into `~/.claude/agents/`) with the Floor in their own prompts, because a spawned agent definition does not otherwise see `SYSTEM-PROMPT.md`. Their method detail lives in skill `bb-hunt-methodology` (`references/`), distilled from the 3bdo-fathi archive (`../knowledge/3bdo-fathi/`).

> **Contract-only roles.** `agents/` holds nine (`bb-recon`, `bb-researcher`, `bb-hunter`, `bb-validator`, `bb-wstg-auditor`, `bb-code-reviewer`, `bb-mobile-analyst`, `bb-osint-recon`, `bb-kb-distiller`). The rows still marked *(contract)* — `fingerprinter`, `feature-mapper`, `planner`, `browser-operator`, `reporter` — have **no agent file**: the orchestrator (main session) performs them, or hands the contract to a Workflow/Agent subagent. The `validator` must always be a **fresh clean-context subagent** (Floor §1.9). `tools/testplan.py` implements only the feature-expansion part of `plan()` (flags `--doc` / `--cards` / `--surface` / `--json` / `--selftest`; every scenario starts `planned`); merging WSTG items and cards, dropping assessed/known-false items and the final ranking are done by the orchestrator until a `planner` exists.

## Standing rules for every sub-agent prompt

1. **Floor first.** Scope, controlled-accounts-only, stop-on-PII (one record), no-destructive, honest-severity, capture-on — restated in the prompt, not assumed.
2. **One in-scope target.** Name it explicitly. Ambiguity → return "needs scope confirmation," do not test.
3. **Raw observables back.** Headers, cookie names, param shapes, banners, bundle strings, error text — not a prose summary. The orchestrator runs the trigger match.
4. **Leads, not findings.** Especially recon/automation output. A card is a hypothesis source, never evidence.
5. **No auto-fire, no escalation decisions.** Stage the confirm + ladder; the orchestrator + human decide what gets sent.

## Blindness & trigger-matching

Built-in exploration/search agents do **not** inherit this system prompt (and some omit project `CLAUDE.md` entirely). Therefore:
- Never ask a floor-blind agent to "find vulns" or match triggers.
- When delegating recon to one, **paste the relevant fingerprint rows** from `methodology/TRIGGERS.md` into its prompt and demand raw observables.
- Run the routing match yourself on what returns.

## Fan-out discipline

- Delegate when work is **bounded and parallelizable**; one `hunter:<class>` per vuln family can run concurrently when they don't interfere.
- Each `hunter` loads exactly its card(s) — small, focused context beats a monolith.
- Hunters run in parallel only while they **stage**; when the operator fires, state-changing leads on the same controlled accounts go one at a time so they can't disturb each other's state.
- Sub-agents cannot spawn sub-agents: the main session is always the orchestrator, and it spawns `bb-validator` fresh for each candidate.
- Dedupe and **rank** on return; the orchestrator owns ranking, the sub-agents don't.
- Blind-to-each-other by design: a multi-angle sweep surfaces more than one agent trying to cover everything.

## Authenticated surface-harvest

The browser-operator's bounded recon pass is the **interactive browser crawl** (`../methodology/AUTH-CRAWL.md`): safely **click through** the whole UI — **logged-out first, then once per controlled role** — where clicks REVEAL surface (navigation / tabs / expand / read-only filters) and never change state (submit/delete/pay/send/export/logout are recorded as leads, not clicked — and a GET/link can be state-changing too). Return the **surface inventory** (routes · endpoints+params · response-security-headers · bundles+lazy-chunks · source maps · client-side-exec sinks · GraphQL/OpenAPI/WS schemas · config/well-known files · client-state + one id per type) together with the per-role access map. Like all recon it yields **leads, never findings**, and it **never fires** the state-changing requests it records — those are staged for the operator. Its completeness gate (every surface class collected + reconciled, normalized per-namespace, against RECON and the app's declared routes) is what lets a host be marked *covered* rather than merely *visited*. The controlled accounts it logs in as are **self-provisioned** — mint throwaway mailboxes + creds via `tools/mailtm.py` (A attacker + B victim, or more) and read the own inbox for verify/reset/OTP links, so no human hand-feeds credentials and no real user's address is used; the mailbox is Claude's own infra, never the target (`../methodology/CONTROLLED-IDENTITY.md`).

## Feature mapping & planning

`feature-mapper` is the human-level counterpart to the trigger router: it reads the reconciled surface inventory (`../methodology/AUTH-CRAWL.md`) and marks which **features** from `../methodology/FEATURE-PLAYBOOKS.md` are present (*a `/signup` form → `register` is present*), returning each match with where-seen + a confidence mark — never prose. `planner` then expands each present feature's experience-ordered scenarios against the concrete routes/params/roles, merges them with the tech-trigger `cards[]`, drops what `COVERAGE-MODEL.md` already marks `assessed` or whose precondition is known-false, ranks by impact × exploitability × evidence, and returns one status-tracked `test_plan`. Both are **desk** workers: they produce *what to try* and never stage or fire. `tools/testplan.py` is the deterministic expansion; the recognition, merge and ranking a script can't do fall to these roles — today performed by the orchestrator (contract-only, see above).
