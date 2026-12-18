# bb-system — central install

This is the **central, target-agnostic** install of the Web Bug-Bounty System (promoted from `bb-system-test/`, 2026-12-07). It is the source of truth that per-engagement folders reference.

**You are in the CENTRAL dir — this is for maintaining the system, not for hunting.** There is no target here and no `scope.md`, so the Floor's scope gate denies all active testing by design. To run an engagement, scaffold one:

```
hunt <name>            # creates ~/Targets/<name>/ (hybrid layout) and wires this brain in
hunt <name> --go       # …then cd into it and launch the session
```

The operating brain follows. Every path it names (`methodology/`, `architecture/`, `knowledge/`, `tools/`, `execution/`) is relative to **this** directory (`~/bb-system/`).

@SYSTEM-PROMPT.md

---

## Maintaining this system

- **Knowledge base:** `methodology/` (METHODOLOGY · TRIGGERS · PLAYBOOK · FEATURE-PLAYBOOKS · VALIDATORS · FINDING-LIFECYCLE · SEVERITY-RUBRIC · COVERAGE-MODEL · ARSENAL-BRIDGE) + `methodology/cards/{vuln,tech,tool,recon}/` + `knowledge/raw/` (280 verbatim HackTricks pages).
- **Proven primitives** live in `~/.claude/arsenal/` (global, cross-target) and are bridged in via `methodology/ARSENAL-BRIDGE.md`. New primitives are filed there with the `writeup-ingest` skill — never duplicated into this tree.
- **Skills** auto-load from the global `~/.claude/skills/` (112 skills) in every session; they are not bundled here.
- **bb-* skills** (`skills/bb-*/`, linked into `~/.claude/skills/`) are the brain's on-demand half (SYSTEM-PROMPT §13). Edit them here, never the links' targets elsewhere; keep the Floor and the Loop in `SYSTEM-PROMPT.md`. Existing engagements hold their own COPY of `SYSTEM-PROMPT.md` (layout A/C) — re-sync it into a target to give it the slim brain.
- **Floor code:** `execution/floor.py` (+ `tests/`, `profiles/`) is a proven fail-closed library; `proof_slice.py` is a no-traffic staging/scope-check demo. The autonomous backend (`loop.py`, `backends/`) is intentionally unbuilt — the supported mode is **operator-in-the-loop** (SYSTEM-PROMPT §1 rule 6). (Currently absent: `execution/` was moved to the Trash on 2026-12-10 — see STATUS.md; the gate command below cannot run until it is restored.)
- **Gate before trusting a change:** `python3 execution/tests/test_floor.py && python3 execution/tests/test_floor_adversarial.py && python3 execution/proof_slice.py`. After editing a methodology doc with runnable shell one-shots (notably `methodology/RECON.md`), also run `python3 tools/flaglint.py methodology/RECON.md --no-run` — expect **0 errors** (its warnings/notes are by-design: placeholder fill-ins and per-phase tool re-documentation). After changing `methodology/FEATURE-PLAYBOOKS.md` or `tools/testplan.py`, also run `python3 tools/testplan.py --selftest` — expect **OK** (every scenario parses and every `card:` binding resolves).
- **Hunt methodology (operator-designated, 2026-12-15):** the 3bdo-fathi archive (162 posts), mirrored at `knowledge/3bdo-fathi/` (`INDEX.md`; reference only, not redistributable). It is distilled into skill `bb-hunt-methodology` (`SKILL.md` = the flow, router and Floor overrides; `references/00-playbooks.md` = playbooks for topics with no card; `references/01–11` = per-series notes) and into `methodology/WSTG-CHECKLIST.md` and `methodology/HUNT-TOPIC-MAP.md`. Net-new card items sit in each card's `## Added from 3bdo-fathi archive (2026-12-15)` section, which is idempotent: re-applying replaces it. New topics become **playbooks, not cards**, because the card total stays pinned to the 280 HackTricks raw pages. Ingest the next large source the same way with agent `bb-kb-distiller`.
- **Agents:** `agents/bb-*.md` (symlinked into `~/.claude/agents/`) are the sub-agents: `recon` (active, operator-launched, rate-capped from live.json), `researcher` (stack → CVEs/writeups), `hunter` (one spawn per vuln class, stages only), `validator` (fresh clean context, 8-gate), plus the desk agents `wstg-auditor`, `code-reviewer`, `mobile-analyst`, `osint-recon` and `kb-distiller`. Sub-agents cannot spawn sub-agents, so the main session is always the orchestrator. Edit them here. Each carries the Floor in its own prompt, because an agent definition does not load `SYSTEM-PROMPT.md`.
- **Provenance / backlog:** `STATUS.md`, `XBOW-LESSONS.md`, `research/xbow/` (not auto-loaded).
