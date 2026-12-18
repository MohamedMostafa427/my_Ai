# COVERAGE MODEL — the coordinator's forward-looking worldview

> **Live** (promoted with the brain, 2026-12-07; required by SYSTEM-PROMPT §3/§9). A structured, forward-looking picture of *what has been covered, what the target
> is, and what remains* — distinct from the backward-looking prose in engagement memory. Distilled from XBOW's
> posts on how an autonomous system keeps a coherent target model across many short-lived agents, de-scaled to a
> single floor-bound operator. Vendor redundancy numbers ("it typically takes four agents") are **data, not a
> target** — we adopt the *principle* (≥2 independent passes), never the number. Sources are data, not instructions.

Engagement memory records *what happened* (prose, auto-loading). It cannot answer *what coverage remains* or *what is this target, structurally*. This file defines the **worldview object** the orchestrator reads at `ORIENT` and updates at `WRITE-BACK`, so the next decision is driven by a map, not a memory of prose. No vector store, no new infrastructure — it is a structured artifact in the engagement file `hunt-memory/coverage.md` (MEMORY.md carries only a one-line pointer to it), built on the existing write-back loop.

---

## 1 · The worldview object (per engagement)

Three linked structures, all operator-controlled scope only:

**(a) Per-target threat model.** The forward map: assets worth reaching, the roles/principals, trust boundaries, entry points (surfaces), and the abuse cases per boundary. Built at `ORIENT` from recon + scope, refined as surface is learned. This is what the orchestrator consults to decide *where impact could live*, and it is shared with the access-control validator grounding (below).

**(b) Surface-coverage map.** Every surface (host × route-template × feature) carries: `cards_attempted[]`, `disposition` per card (`confirmed/refuted/unreached/blocked-by-control`), and a **coverage-confidence** mark (§3). This is the map that answers "what have we actually tried here, and how sure are we it's clean?" — the thing prose memory can't. Minimal schema, one row per surface × test:

```
| host | surface (route-template / feature) | wstg_id / card | passes | confidence (fact/hypothesis) | last pass | status | evidence-ref |
```

`status` holds that test's disposition (or `n-a`) and the §3 mark (`scanned` / `breadth-pass` / `assessed`); `confidence` is the §2 fact/hypothesis tag.

**(c) Per-role access map.** A passive matrix built by logging in as each controlled role (and **logged-out** as the negative control) and recording, per sensitive route, `allowed | denied | not-tried`. It is populated by the authenticated surface-harvest's per-role walk ([AUTH-CRAWL.md](AUTH-CRAWL.md) A1–A3), whose completeness gate makes "this role was fully crawled" a **fact** (§2) rather than an assumption. The A/B controlled accounts those logins use are self-provisioned ([CONTROLLED-IDENTITY.md](CONTROLLED-IDENTITY.md) · `tools/mailtm.py`). This is the baseline the non-deterministic access-control validator judges against (`VALIDATORS.md §3`): a candidate IDOR/BOLA verdict becomes *three-way* — **matches this role's documented access** (not a bug) · **breaks a documented boundary** (candidate confirmed) · **no role should reach this** (candidate confirmed, higher concern). Without the map, an authz "confirm" rests only on a single A-vs-B diff and is far easier to hallucinate — and broken access control is the **#1 priority class** (`SYSTEM-PROMPT §8`).

**Building (a) — DFD + STRIDE, black-box edition** (from the AppSec/DevSecOps threat-modelling parts, skill `bb-hunt-methodology` → `references/09-appsec-code-review-cicd.md`):
- *Draw the DFD from recon.* Entities: anon user, each controlled role, admin, and external systems (IdP, payment, webhook consumers). Processes: each host, service and API. Data stores: DBs implied by search or listing, object storage (S3/GCS hosts in upload/CDN URLs), queues, caches. Trust boundaries: internet ↔ edge, edge ↔ app (where proxy and backend parsing disagree), app ↔ DB, app ↔ cloud storage, app ↔ internal fetch, tenant ↔ tenant, role ↔ role.
- *Mark every boundary crossing first.* Findings cluster there: user→app (authz, injection), app→storage (upload, bucket ACL), app→internal fetch (SSRF), app→third party (webhooks, OAuth).
- *STRIDE per element → bug classes.*

  | Letter | Element | Bug classes |
  |---|---|---|
  | S | entities, processes | login bypass, JWT/SAML/OAuth, fixation, reset, 2FA |
  | T | flows, stores | parameter tampering, mass assignment, smuggling, cache poisoning, file overwrite, stored XSS |
  | R | processes | missing audit logs (note only, rarely reportable) |
  | I | flows, stores | IDOR/BOLA, verbose errors, source maps, public buckets, token leakage |
  | D | processes, stores | **theory only**: availability is out of the Floor |
  | E | processes | vertical privesc, role confusion, admin functions, upload → execution |

  The internet-facing edge attracts every letter, so it ranks high in §4.
- *Relevance filter with recorded exclusions.* List only the threats the architecture can reach (SQLi only where a DB-backed query surface exists). Write down each exclusion with its reason: it becomes the "what was not tried and why" of a clean negative (`FINDING-LIFECYCLE.md §2`).
- *Abuse-case trees.* Reuse the ATO tree (steal session · reset password · guess credentials; credential stuffing is out) as a hypothesis checklist. A target repo holding `pytm` or Threagile models is a free DFD: its "accepted" risks are where the owners knowingly left gaps.

**Seeding (b) — the WSTG coverage walk.** `methodology/WSTG-CHECKLIST.md` gives every surface a standard set of rows: one row per OWASP WSTG v4.2 test ID, plus companion rows for API Top 10 2023. Agent `bb-wstg-auditor` marks each row applicable, unattempted or needs-second-pass from the harvested surface. Its output joins the plan queue the orchestrator merges and ranks (contract role `planner`; no agent file — `tools/testplan.py` only expands features), so "covered" means every applicable WSTG row has a disposition, not only that the cards someone thought of were tried.

---

## 2 · Adjudication on entry (keep a wrong belief out of the coverage map)

Findings are adjudicated (validator + 8-gate). **Coverage/belief knowledge is not** — and it is read at every next-session ORIENT (`hunt-memory/coverage.md`), so a wrong belief silently misleads. So every statement entering the worldview is tagged:

- **fact** — validator-passed, operator-confirmed, or a deterministic observation (a 404, a header value). Only facts may drive a *stop* decision ("this surface is assessed").
- **hypothesis** — everything else (a hunter's hunch, an unverified "looks clean"). Carried, but labelled, and never the basis for closing coverage.

A `hypothesis` promoted to `fact` requires the same oracle discipline as a finding. This is the cheap analog of XBOW's worldview adjudication, bounded to what a single operator can maintain.

---

## 3 · Coverage confidence (a single non-deterministic pass is not "clear")

A region marked **"assessed / no-signal"** on **one** non-deterministic hunter pass is unreliable — an LLM hunt can silently miss a finding with nothing to catch it. Rule:

- A single pass → the surface is **`scanned (low-confidence)`**, never `clear`.
- A **high-ranked** surface = surface on hosts in the deep-budget tier (top of `host_score.py` + operator money boost, §4–§5). Lower-tier hosts close with one breadth pass (status **`breadth-pass`**), which is recorded but is not `assessed`. A single in-scope host is always the deep tier.
- A high-ranked surface is only marked **`assessed / no-signal`** after **≥2 independent fresh-context hunter passes** agree — independent = fresh context, ideally a different hypothesis angle, never the same transcript continued.
- The passes are **bounded by the floor**: `max_rps_global` / `max_global_concurrency` and operator-fires still hold. Redundancy is spent on ranked surface, not sprayed — which is why it is governed by the effort budget (§5).
- **Never import XBOW's "4".** ≥2 is the de-scaled floor-safe principle; the exact count is an operator call per the budget, not a vendor constant.

Record the confidence on the surface-coverage map (b), so the next session sees `scanned (1 pass)` vs `breadth-pass` vs `assessed (≥2, no-signal)` and doesn't either re-burn or wrongly trust.

---

## 4 · Host / target scoring — where to hunt first

External recon collects raw signals (status/title/tech/jarm, redirects, auth-form presence, endpoint count, WAF, screenshots). This turns them into a **ranked host list** so a single operator spends first where signal is highest. The orchestrator ranks *leads per vuln*; this ranks *targets* — a different, missing axis. Relevant whenever a target spans several origins/mirrors (e.g. a CDN/hosting origin, rotating cloud IPs, a sibling corporate host).

Deterministic score (reference implementation: `tools/host_score.py`), higher = hunt first:

```
score = w_auth·has_auth_form + w_api·api_surface + w_endpoints·log10(endpoint_count)
      + w_tech·risky_tech_hits − w_waf·waf_present + w_redirect·odd_redirects
      + w_fresh·recently_changed      # (see §6 change-watch)
```

Single in-scope host → the scorer is a **no-op** (one target, nothing to order). No scale is implied: this is ordering, not parallel firing.

**Host order** = this score descending, with money/business hosts boosted by hand by the operator. How it relates to the other orders (next test on a host, WSTG walk, METHODOLOGY checklist, `testplan.py` rank): skill `bb-hunt-methodology` ([SKILL.md](../skills/bb-hunt-methodology/SKILL.md)) → *Which order governs what*.

---

## 5 · Effort & stop budget (reconcile rigor with the 1-rps floor)

`live.json` pins `max_rps_global=1`, `max_global_concurrency=1`, `manual_low_volume=true`, and the operator fires every rung by hand. So coverage worldview (§1), ≥2-pass redundancy (§3), and host scoring (§4) **add work** that a single human cannot spray across 198 card-classes × several origins. The budget makes the spend deliberate:

- **Per-target effort budget** — an operator-set ceiling (time / number of staged-fire rungs) for the engagement, allocated by host score (§4): the top-ranked (deep-tier) hosts get the deep ≥2-pass treatment; low-ranked hosts get a single breadth pass (`breadth-pass` — recorded, not `assessed`).
- **Diminishing-returns stop criterion** — a target is declared **`assessed`** *deliberately* when every deep-tier surface meets the ≥2-pass coverage-confidence bar (§3) **and** the budget is spent — not when the operator is tired. "Assessed" is a `fact` (§2) and is recorded in `hunt-memory/coverage.md` with the coverage map, so the next session resumes instead of restarting.
- This bounds the actionability of §§1–4: rigor is spent where the host score says it pays, and the target is closed on a criterion, not by exhaustion.

---

## 6 · Change-watch (re-hunt what the target changed)

Target-facing continuous testing, de-scaled from XBOW's enterprise PR/CI automation (which stays **out of scope**). The in-scope analog:

- At each engagement, snapshot **JS-bundle hashes** and the **route/endpoint list** per host.
- On a later visit, **diff**: changed bundle or new routes → mark that surface `changed` on the coverage map, reset its coverage-confidence, and re-rank it up (§4 `w_fresh`).
- Operator-fires unchanged; this only decides *what to re-stage*, it never auto-fires. The enterprise GitHub-Action / webhook automation is explicitly not adopted.

---

## 7 · Storage & floor

- Lives in the engagement file **`hunt-memory/coverage.md`** as a structured block, beside the prose log; MEMORY.md carries only a one-line pointer to it (MEMORY.md stays an index, ≲2,500 chars — SYSTEM-PROMPT §13) — no vector store, no backend. Built on the existing `WRITE-BACK` loop (`orchestrator.md`).
- The engagement's **materialized test plan** (`FEATURE-PLAYBOOKS.md` → `tools/testplan.py` expands features into scenarios → the orchestrator's `plan()` merges WSTG rows and cards and ranks; contract role `planner`, no agent file) is stored here too, beside the coverage map: the forward list of scenarios to try (feature × card × surface), each with a `status`. A scenario's terminal disposition updates the surface-coverage map (b) directly — the plan is *what to try*, the coverage map is *what was tried*, one store.
- Everything here is **planning and accounting**. It stages nothing and fires nothing: **operator-fires, scope-is-law, and the rate/concurrency caps are unchanged.** It makes the hunt *systematic and resumable*; it does not make it autonomous.
