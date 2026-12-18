---
name: bb-learning-loop
description: Close-out and learning loop for bug-bounty sessions: decide what to write where (journal, project skill, global skill, arsenal, memory topic file, memory index) after a task, keep memory bounded, and turn repeatable procedures and hard-won fixes into skills. Use at the end of every completed task or hunt pass, after an operator correction, and when MEMORY.md or a memory file grows large.
---

# Learning loop — close-out

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here.

Adapted from the Hermes Agent design: **skills are procedural memory, MEMORY.md is a small curated index, the journal is the searchable episodic log.** The point is that the next session starts from what this one learned, without re-deriving it from long prose.

## When to use
- A task or hunt pass finished (confirmed, refuted, unreached or blocked-by-control).
- A multi-step workflow worked that will be needed again.
- An error or dead end led to the working path.
- The operator corrected how you work.
- MEMORY.md is over ~2,500 chars, or a memory topic file is over ~10k chars.

## Procedure — route each lesson to exactly one home
| What you learned | Where it goes |
|---|---|
| What was fired and what happened (every pass) | one line in `hunt-memory/journal.jsonl` (ts, phase, target, action, result, evidence path) — for a fired technique, the row also carries the FINDING-LIFECYCLE §6 Live-results fields (card, scenario/wstg_id, disposition, oracle, severity, evidence-ref) |
| A technique's outcome on this target | `## Live results` per the Brain (§3 Write-back) — engagement `hunt-memory/`, never onto shared symlinked cards; arsenal entries also get their own `## Live results` row |
| A repeatable **procedure** specific to this target | project skill `<engagement>/.claude/skills/<target>-<slug>/SKILL.md` |
| A repeatable procedure that would work on **any** target | `~/bb-system/skills/bb-<slug>/SKILL.md`, then link it: `ln -s ~/bb-system/skills/bb-<slug> ~/.claude/skills/bb-<slug>` |
| A proven attack **primitive** (cross-target) | the arsenal, via skill `writeup-ingest` (`source_type: internal-hunt`) — never a second arsenal |
| A durable **fact** / state / operator decision | the memory topic file it belongs to (patch it), plus one index line in MEMORY.md if it is a new topic |

Skill format: frontmatter `name` + `description` (the description says *when to load it*), then **When to use / Procedure / Pitfalls / Verification**. Prefer patching an existing skill to creating a near-duplicate. A skill holds steps; it never holds scope, severity, or authorization.

## Memory budget (Hermes caps, adapted)
- **MEMORY.md is an index**: one line per topic file, each ≤ ~200 chars, whole file ≲ 2,500 chars. Near the cap → consolidate (merge topics, drop superseded lines) before adding.
- **Topic files** stay ≲ 10k chars: keep dispositions, evidence paths, "don't re-fire" rules and open blockers; drop narration and step-by-step logs (they belong in the journal / evidence manifests). Keep refutations — they are first-class.
- Facts change → patch the topic file; never let the index line and the topic file disagree.
- Never store secrets, cookies or third-party PII in memory or skills.

## Recall before you act
Before staging anything, search the journal (`grep`/`jq` over `hunt-memory/journal.jsonl`), the memory files, `notes.md`, and past session transcripts for the endpoint / verb / technique. Refuted or exhausted → it needs new evidence before it is fired again.

## Verification
- The journal line exists for this pass.
- Every new lesson landed in exactly one home above, and the MEMORY.md index still fits its budget.
- Any new skill appears in the session's skill list (new project and `~/.claude/skills` skills register live).
