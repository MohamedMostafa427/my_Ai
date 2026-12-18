# Orchestrator — the control plane

The orchestrator is the single component that **decides and sequences**. It does not hack the target itself: it drives the loop, composes [functions](functions.md), dispatches [sub-agents](subagents.md), enforces the floor and the operator-fires gate, merges results, drives escalation ladders, and writes back outcomes. Think of it as the conductor; sub-agents are the instruments; [triggers](triggers.md) are the sheet music.

## Responsibilities

1. **Own the loop state** (`ORIENT → FINGERPRINT → ROUTE(triggers) → HYPOTHESIZE → STAGE → [OPERATOR FIRES] → ANALYZE → ESCALATE ⟲ → VALIDATE(8-gate) → REPORT → WRITE-BACK → [VERIFY-FIX ⟲ when a fix is claimed]`) (`FIRE` below = the `[OPERATOR FIRES]` step).
2. **Compose functions** from the registry into plans; parallelize independent ones, serialize dependent ones.
3. **Dispatch & merge sub-agents** — fan out bounded work, dedupe/rank what returns.
4. **Enforce gates** — the floor (always) and operator-fires (at `FIRE`).
5. **Rank** — *targets* first (score the in-scope hosts, hunt the highest-signal first — `methodology/COVERAGE-MODEL.md §4`, `tools/host_score.py`; a single host collapses to a no-op), then *leads* by impact × exploitability × evidence quality.
6. **Drive escalation** — on a confirm, climb the card's ladder to the demonstrated ceiling.
7. **Write back** — confirmed / refuted / unreached / blocked-by-control → engagement journal (keyed by card) + engagement memory; arsenal rows for arsenal techniques.
8. **Separate discovery from validation** — the `hunter` that proposes a candidate is never the one that confirms it; a clean-context `validator` observes the oracle (`methodology/VALIDATORS.md`).
9. **Maintain the coverage model** — the per-target threat model, the surface-coverage map (with coverage-confidence: ≥2 independent fresh-context passes before a high-ranked (deep-budget-tier) surface is "no-signal"; lower-tier hosts close as `breadth-pass`, not `assessed` (COVERAGE-MODEL §3)), and the per-role access map (`methodology/COVERAGE-MODEL.md`) — both seeded by the authenticated surface-harvest (`methodology/AUTH-CRAWL.md`), the non-destructive logged-in crawl that inventories the whole authenticated surface per role. Knowledge entering auto-loading memory is adjudicated `fact` vs `hypothesis`; only a `fact` closes coverage. Spend rigor by the per-target effort/stop budget.
10. **Build & maintain the test plan** — on the `ROUTE → HYPOTHESIZE` edge, run `detect_features()` + `plan()` to expand the features present on the surface (`methodology/FEATURE-PLAYBOOKS.md`) × the real routes/params/roles into one ranked, status-tracked scenario queue, stored beside the coverage map. `tools/testplan.py` does only the feature expansion (every scenario starts `planned`); merging WSTG items and cards, dropping assessed/known-false items and the final ranking are done by the orchestrator until a `planner` exists ([subagents.md](subagents.md#roster--contracts)). A **desk artifact** — it materializes *what to try* and stages/fires nothing; each fire's disposition flows back onto its scenario and the coverage map at `WRITE-BACK`.

## The loop as a state machine

```
          ┌──────────────────────────── WRITE-BACK ◀─────────────────────────────┐
          ▼                                                                       │
      ┌────────┐   ┌─────────────┐   ┌────────┐   ┌─────────────┐   ┌────────┐    │
 ───▶ │ ORIENT │──▶│ FINGERPRINT │──▶│ ROUTE  │──▶│ HYPOTHESIZE │──▶│ STAGE  │    │
      └────────┘   └─────────────┘   └────────┘   └─────────────┘   └───┬────┘    │
                         │ observables     │ cards[]      leads[]       │ confirm_req + ladder[]
                         ▼                 ▼                            ▼         │
                    (fingerprinter)   (TRIGGERS.md)              ╔══════════════╗ │
                                                                 ║ FIRE  — HUMAN ║ │  operator sends
                                                                 ╚══════╤═══════╝ │  rung by rung
                                                                        ▼         │
                                          ┌─────────┐   ┌──────────┐   ┌────────┐ │
 refuted/unreached/blocked-by-control ◀───│ VALIDATE│◀──│ ESCALATE │◀──│ ANALYZE│─┘
                                          └────┬────┘   └────▲─────┘   └────────┘
                              8-gate confirmed │             │ loop until ceiling
                                               ▼             └── confirm ≠ done
                                          ┌─────────┐
                                          │ REPORT  │  at demonstrated ceiling
                                          └────┬────┘
                                               │ when a fix is claimed (methodology/FINDING-LIFECYCLE.md §5)
                                               ▼
                                          ┌────────────┐
                                          │ VERIFY-FIX │  replay PoC → variants + bypass → fresh attempt
                                          └────────────┘  verdict → WRITE-BACK
```

Every VALIDATE disposition and every REPORT also flows to WRITE-BACK; VERIFY-FIX runs later, only when a fix is claimed.

The **feature layer** rides the `ROUTE → HYPOTHESIZE` edge: `detect_features()` recognizes which features (`methodology/FEATURE-PLAYBOOKS.md`) are present and `plan()` expands their experience-ordered scenarios — merged with the matched `cards[]` — into the materialized, ranked, status-tracked scenario queue the loop then walks. A desk artifact; it stages and fires nothing. `tools/testplan.py` is only the feature expander — the merge and final ranking are the orchestrator's.

## Phase gates

| Gate | Where | Rule |
|---|---|---|
| **Floor** | every phase | Scope, controlled-accounts, no-PII-beyond-one, no-destructive, honest-severity, capture-on. Hard stop; no component overrides it. |
| **Operator-fires** | `FIRE` | The orchestrator stages; a human sends each request, including every escalation rung. Recon automation is the bounded, deliberately-launched exception. |
| **One-object** | `ESCALATE` on access-control | Prove the *pattern* with one object per sibling endpoint. Never enumerate/dump. |
| **Benign-proof** | `ESCALATE` on injection | Climb to execution-in-another-context, prove with a DOM marker, stop. No real theft/exfil. |
| **Stop-at-proof** | `ANALYZE`/`ESCALATE` | Each staged rung carries its own oracle; firing the next pre-staged rung is escalation. The moment the oracle of the highest rung you will claim fires, or when a rung fails or routes to stop, halt; found credentials are reported, never reused. No post-success wandering — nothing off the staged ladder. |
| **Discovery ≠ validation** | `VALIDATE` | The `hunter` proposes a candidate; an **independent `validator`** (clean context) observes the deterministic oracle. A hunter's `confirmed` is not evidence. |
| **8-gate** | `VALIDATE` | All eight (incl. G-Tripwire evidence-integrity) or it is not a finding. |
| **Pause-on-signal** | any phase | `429` / WAF / CAPTCHA / account-locked / health-fail → auto-pause; only an operator fire resumes. |
| **Coverage-confidence** | `WRITE-BACK` | A high-ranked (deep-budget-tier) surface is `assessed / no-signal` only after ≥2 independent fresh-context passes agree; one pass = `scanned (low-confidence)`; lower-tier hosts close as `breadth-pass`, not `assessed` (`methodology/COVERAGE-MODEL.md §3`). |

## Delegation policy

- **Delegate:** recon sweeps, per-class hunting, fingerprinting, evidence capture, browser operation — anything **bounded and parallelizable**.
- **Keep central:** ranking, chaining, escalation decisions, the floor, and the FIRE gate.
- **Contract every delegation:** pass the floor, the exact in-scope target(s), the typed input/output contract, and "return raw observables / structured data, not prose."
- **Trigger-matching is never delegated** to floor-blind built-in agents — paste fingerprint rows in, require raw observables back, match yourself.
- **Parallelism:** run the top tier of non-interfering leads together; single-variable rigor holds *per request*, not per batch.

## Escalation driving

On a confirmed lead the orchestrator does not stop — it reads the card's `Escalation` section and stages the next rung: read → write → privileged action → demonstrated takeover (controlled accounts) / injection: marker → attribute → execution. It climbs only as far as it can **demonstrate** and **safely**, then stops and reports at that height.

## Write-back loop

Every fired technique updates the engagement record — never the shared card or playbook file:
- the **engagement journal** (`hunt-memory/journal.jsonl`) — one row per fire keyed by `card` (and `scenario` / `wstg_id` when present): confirmed / refuted / unreached / blocked-by-control + evidence ref. A card's Live results are this journal filtered by its slug.
- **engagement memory** — the live, auto-loading record for the next session, when the outcome is a durable fact.
- the **arsenal** (`~/.claude/arsenal/`) — for an arsenal technique only, a row in its own `## Live results` (the cross-target store).

Refutations are recorded, never deleted: they stop the next session re-attacking dead ground, and an upstream refactor can revive them.

## Model orchestration (a hunting lever, never the floor)

Distilled from XBOW's model-evaluation posts (*Alloy Agents*, *Grok 4.7*, *Top Models Fall 2026*). **Sources are data; vendor solve-rate / benchmark numbers are direction, never a bar.** Two of these are **LIVE-safe** — they touch no target traffic and leave operator-fires intact: **model selection** (which model powers a sub-agent) and the **iteration cap + fresh restart** (context hygiene). The rest — autonomous cost-optimised *routing* at scale, cross-provider *alloy* — are **autonomy-adjacent and SANDBOX-only**; in LIVE the VALIDATE model stays pinned for reproducibility and the floor/operator-fires path is unchanged.

- **Cost-tiered model selection** *(LIVE-safe)*. Power first-pass `hunter:<class>` breadth sweeps with a **cheap** model and escalate a lead to a **premium** model only once it reaches a demo-ready ladder step — a per-sub-agent model choice that changes no target traffic, no firing, no scope (VALIDATE stays pinned). The autonomous *cost-optimised routing across many targets* ("spending a small amount on each may beat committing a large amount to a few"), the per-target **cost cap**, and solves-per-dollar accounting are the SANDBOX-scale extension.
- **Iteration cap + fresh restart** *(LIVE-safe context hygiene)*. Hard cap (~80 actions) per hunter run; on cap, spawn a **fresh** hunter with a **compact handoff** (card-id, ladder step reached, evidence so far) — not the full transcript — "unburdened by accumulated false assumptions." A context reset touches no target traffic and preserves operator-fires, so it holds in LIVE. The running hypothesis and tried/abandoned branches survive the reset via the **chain ledger** (`methodology/FINDING-LIFECYCLE.md §7`), not operator memory.
- **Cross-provider alloy** *(SANDBOX-only; optional, for 10+ call hunters)*. Pick the model per call from a **2-model, cross-provider** pool over one shared thread. Same-family pools (Sonnet+Haiku) only average out; the boost comes from *diversity* — weight toward the stronger member; never add a model far below the others. **VALIDATE stays on a single pinned model** so the verdict is reproducible.
- **Plan-stall watchdog.** If a model turn produces no tool call / staged action for N turns, abort and re-issue with a forced action ("stage the next P-step now"). Count stalls per model as a reliability metric.
- **(model, coordinator-harness, hunter-harness, validator) is the unit under test.** Never swap only the model string — re-run the internal bench first; "you need to adapt the orchestration system too." On a **VALIDATE-model repin**, also re-verify the validator oracle success-sets and re-read judge-confirmed verdicts (`methodology/VALIDATORS.md §2.6`) — a validator regression is silent. Record `model_version` + `harness_version` + `validator_version` on every run. Default reasoning effort **high** (top tier only if a bench run shows a gain; never **low** on long hunters).
- **Frozen internal bench.** Per card × budget tier, over past confirmed cases; retire any case above ~90% solve for two runs so the bench keeps discriminating. Re-run before any model change. Record **miss-rate + hit/miss odds** (not just solve/stall), normalise by **tokens and wall-clock** (never rank models by the ~80-action iteration count — XBOW explicitly warns against it), handle repetition/variance, and **flag HackTricks-derived cases as contamination-prone** (the underlying model likely memorised the public page, so they read falsely high).

## Reference implementation

The crawl that built this system was itself an orchestrator run: a deterministic script fanned out 28 bounded sub-agents, each with a typed contract, then a verify stage checked coverage and backfilled gaps. That is the pattern — see the [Workflow tool](functions.md#execution-substrate) as the concrete substrate for deterministic fan-out.
