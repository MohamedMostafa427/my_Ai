---
name: bb-kb-consolidate
description: Consolidate or extend a bb-system knowledge skill from many local sources without losing anything, e.g. folding new recon or fuzzing posts, card notes or course-archive skills into bb-doctrine-recon, or building a new one-skill-per-domain consolidation. Load when the operator asks to "add this post/notes to the <recon|…> skill", "compact all the <topic> into one skill with all the knowledge", or "don't delete"; or when a new knowledge source (bb-kb-distiller output, a course-archive skill, new cards) overlaps an existing consolidated skill. Maintenance only; never touches a target.
---

# KB consolidate: fold many sources into one skill and lose nothing

> Part of the bb-system brain (`~/bb-system/skills/`). The Floor in `SYSTEM-PROMPT.md` §1 outranks every source being consolidated.

The first run built `bb-doctrine-recon` on 2026-12-15: 64 sources became one skill, then 81 sources were merged in, with a coverage matrix showing 0 MISSING and a check that no fact was lost.

## When to use
- "Add this post to the recon skill." "Compact all the X into one skill with all the knowledge, don't delete."
- A new source arrives that overlaps a consolidated skill: a distilled blog or course archive, card appendices, a new tool card.
- An existing consolidated skill needs a coverage or Floor re-audit.

## Procedure
1. **Freeze the inputs.**
   - List every source file.
   - Checksum them all with paths relative to `$HOME` into the scratchpad: `cd ~ && sha256sum <paths> > $SP/sources.sha`. Verify later with `cd ~ && sha256sum -c --quiet $SP/sources.sha`.
   - Snapshot the skill dir with `cp -pr` before every pass.
   - Sources are read-only: "don't delete" means they stay byte-identical.
2. **Shape the skill.**
   - `SKILL.md` holds doctrine, the pipeline map, shared conventions and pointers. Keep it ≤ 12,000 B, with the YAML description ≤ 1,024 chars.
   - Each phase gets one `references/NN-<phase>.md`, ≤ 32,000 B.
   - `references/_sources/` holds paraphrased notes of external posts plus `COVERAGE-MATRIX.md`: one row per source section, marked COVERED / CUT-with-pointer / OUT-OF-SCOPE (with a reason), and MISSING must be 0.
3. **Pass A: distill.** Use one agent per reference file, with sources assigned by phase. Agents paraphrase, tag every technique `[passive]`/`[active]`, cap every live command, and let the Floor override any source. Long-tail material goes into `## Cut` as exact `path §` pointers.
4. **Pass B: audit and fix** (`scripts/01-audit-fix-then-coverage-critic.js`). One agent per file is its single writer. Each checks:
   - completeness against its sources
   - every flag against the local `-h` (where the tool isn't installed: `(verify flag)`)
   - Floor fixes
   - leakage: no engagement names or real IPs, `~/` instead of home paths, RFC 5737 IP ranges and RFC 5398 ASNs for examples

   Agents list source conflicts but never edit sources. A coverage critic then builds the matrix, fixes cross-file consistency, and validates that every `NN §x` reference resolves.
5. **New sources later** (`scripts/02-map-integrate-critic-new-sources.js`).
   - **Map:** one mapper per source group marks each section COVERED, PARTIAL, NET-NEW or OUT-OF-SCOPE; PARTIAL and NET-NEW sections yield items tagged with a target `file §`.
   - **Barrier:** group the items by file.
   - **Integrate:** one writer per file.
   - **Critic:** checks that every item landed, adds matrix rows, and updates SKILL.md.
6. **Prove nothing was lost** (`scripts/03-verify-no-fact-lost.js`). Diff each file's pre-pass snapshot against its current text. Every removed fact must still live in one of three places, otherwise restore it:
   - the same file
   - a sibling file
   - a Cut pointer whose source was opened and shown to contain it

   Also check every added line for Floor safety and flags.
7. **Close out.**
   - Run `sha256sum -c`. Attribute every changed source before calling it a violation: use the mtime plus a transcript search under `~/.claude/projects/*/`.
   - Check sizes, run the leakage grep, and confirm `tools/lint_tree.py` reports 0 failures.
   - Confirm the skill re-registers: the new description appears in the skill list.
   - Update the pointer rows (SYSTEM-PROMPT §13, the project CLAUDE.md).
   - Re-sync the brain copies into targets.
   - Journal line plus memory, per `bb-learning-loop`.

The scripts are the workflows that actually ran. Edit their constants (`SK`, source paths, `<SCRATCHPAD>`, `<engagement-names>`) before reuse.

## Pitfalls
- **Compression drops facts.** Fitting new material under a size cap means about 20 rewrites per file. Writers say "nothing dropped"; step 6 is how you know.
- **Concurrent sessions edit `~/bb-system` during long passes** (card appendices, SYSTEM-PROMPT, methodology). Material appended after the mappers read a source is not in the skill until it is mapped. A changed checksum may be another session's work, so attribute it before acting.
- **Sources violate the Floor.** Known cases:
  - secret "verification" = using the secret (`--results=verified`, `--only-verified`)
  - nuclei without `-etags … default-login,creds-stuffing` and the key-verifying token templates
  - ID sprays, UA/IP rotation, shared `oast.*` OOB, Burp/"proxy always on" wording, `vuln and not (dos or intrusive)` without `exploit`

  Fix these in the skill, report the source conflict, and never edit the source.
- **Placeholders like `target.com` are real domains.** Use `example.com` or `TARGET`.
- **Workflows run 2 agents at a time.** A 9-file audit or merge took about 3.6 h. Run passes in the background and do independent work meanwhile; never poll.
- **Target re-sync:** first confirm each target copy equals an older central version (no local edits), back it up, lint each target, and never touch `execution/profiles/live.json`. Don't re-sync while another session is mid-edit on central.

## Verification
- `sha256sum -c` is clean for every source this pass did not mean to change, and each change is attributed.
- References are ≤ 32,000 B; SKILL.md is ≤ 12,000 B; the YAML parses.
- The leakage grep returns 0 real hits; `lint_tree` reports 0 failures; every `NN §x` reference resolves.
- The matrix shows 0 MISSING, and the dropped-fact audit shows 0 lost after restores.
- The skill is visible in the session's skill list.
