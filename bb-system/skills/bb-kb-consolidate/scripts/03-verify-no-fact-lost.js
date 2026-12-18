export const meta = {
  name: 'verify-recon-merge-no-fact-lost',
  description: 'Adversarially verify the bb-doctrine-recon merge: every fact removed by compression still lives somewhere (else restore it), and every added line is Floor-safe and correct',
  phases: [
    { title: 'Verify', detail: '3 verifiers, each the single writer for its files: dropped-fact audit + new-line audit' },
  ],
}

const SK = '/home/turb0/bb-system/skills/bb-doctrine-recon'
const BAK = '<SCRATCHPAD>/bak2'

const GROUPS = [
  { key: 'v1', files: ['references/01-scope-org-estate.md', 'references/02-subdomains-dns.md', 'references/03-hosts-ports-fingerprint.md'], extra: '' },
  { key: 'v2', files: ['references/04-urls-js-sourcemaps.md', 'references/05-content-param-fuzzing.md', 'references/06-secrets-leaks-dorks.md'], extra: '' },
  { key: 'v3', files: ['references/07-browser-auth-crawl.md', 'references/08-monitoring-changewatch.md', 'references/09-quickref.md', 'SKILL.md'],
    extra: `SKILL.md extra checks (cap 12,000 bytes; YAML frontmatter must parse; description <= 1024 chars; the Recon Doctrine / Passive Recon / Active Recon / JS Mining / Fuzzing doctrine body text must be unchanged versus the snapshot apart from added pointers):
- The 'WSTG-INFO walk' table: every WSTG-INFO-01..10 name must match /home/turb0/bb-system/methodology/WSTG-CHECKLIST.md as it is NOW (another session edited that checklist after this table was written), and every reference § it cites must exist.
- The Delegation and Course-depth lines: every agent named must exist in /home/turb0/.claude/agents/, every bb-hunt-methodology reference file and part/chapter number named must exist in /home/turb0/bb-system/skills/bb-hunt-methodology/references/, and every anchor cited in /home/turb0/bb-system/methodology/COVERAGE-MODEL.md or SYSTEM-PROMPT.md must still exist (those files were edited by another session during the merge).
- You also own ${SK}/references/_sources/COVERAGE-MATRIX.md: update a row only if your work changes where its content lives.` },
]

const SCHEMA = {
  type: 'object',
  properties: {
    files: { type: 'array', items: { type: 'object', properties: {
      file: { type: 'string' },
      removed_facts_checked: { type: 'number' },
      lost_and_restored: { type: 'array', items: { type: 'string' } },
      corrections_not_losses: { type: 'array', items: { type: 'string' } },
      new_lines_checked: { type: 'number' },
      floor_fixes: { type: 'array', items: { type: 'string' } },
      correctness_fixes: { type: 'array', items: { type: 'string' } },
      matrix_impact: { type: 'array', items: { type: 'string' } },
      bytes_after: { type: 'number' } },
      required: ['file', 'removed_facts_checked', 'lost_and_restored', 'new_lines_checked', 'floor_fixes', 'correctness_fixes', 'bytes_after'] } },
    notes: { type: 'string' },
  },
  required: ['files', 'notes'],
}

const prompt = g => `You are an adversarial verifier for a merge pass that just rewrote files of the consolidated recon skill at ${SK}. The pre-merge snapshot of every file is at ${BAK}/<same relative path>. To fit new material (from the 3bdo-fathi archive in /home/turb0/bb-system/skills/bb-hunt-methodology/references/, late card notes and the wfuzz card) under a 32,000-byte cap, the writers made about 20 compressions per file and claimed they 'never dropped a fact silently'. Assume that claim is false until you have checked every removed fact. The operator's instruction for this skill is that it must hold all the web-recon knowledge and nothing may be lost.

You are the single writer for: ${g.files.map(f => SK + '/' + f).join(', ')}. Every other file is read-only (sources, sibling references). No network, no traffic to any host.

A. Dropped-fact audit (primary). For each of your files run: diff -u ${BAK}/<file> ${SK}/<file>. For every fact on a removed or changed line (a flag and its meaning, a command, a rate cap, a pitfall, a path, a wordlist, a source-bug fix, a Floor rule, an exclusion, a cross-reference, a Cut pointer), find where it lives now:
  - same file, reworded: OK;
  - a sibling reference or SKILL.md (grep ${SK}): OK, note where;
  - a Cut pointer: open the pointed source on disk and confirm the fact is really there: OK;
  - nowhere: LOST. Restore it in your file (compact; or as an exact one-line Cut pointer to an on-disk source you confirmed contains it). Keep each reference <= 32,000 bytes (wc -c) by tightening wording elsewhere, never by dropping another fact.
  An intentional correction (the old line was wrong and the new line fixes it) is not a loss: list it under corrections_not_losses with the evidence.
B. New-material audit. For every added line, check:
  - Floor-safe: [passive]/[active] tag where it is a technique; [active] steps operator-fired, in scope, rate-capped; no auth brute force, credential stuffing, default-cred login or ID spray; found secrets reported, never used (trufflehog --no-verification, no provider verification); no UA/IP/TLS/persona rotation or challenge solving (a block on the tester = stop); no people-OSINT (private individuals); Floor §1.7 (no intercepting proxy; CLI tools save their own raw output; authenticated browser traffic via Chrome direct, captured from its network log); nuclei carries $EX from 06 §8; OOB only via your own interactsh server; third-party PII = one redacted record then stop.
  - Technically correct: verify flags with the local tool (command -v <tool>, ~/go/bin/<tool> -h) where installed; where not installed, an asserted flag needs '(verify flag)' unless the cited source states it.
  - Right place, not duplicated in a sibling, no target data (generic placeholders only), paraphrased rather than copied verbatim.
  Fix problems in your files.
${g.extra}

Return the schema: one entry per file you own with removed_facts_checked (count), lost_and_restored (each fact + where you put it), corrections_not_losses, new_lines_checked (count), floor_fixes, correctness_fixes, matrix_impact (coverage-matrix rows whose 'where' your changes affect, if any), bytes_after; plus notes.`

phase('Verify')
const res = await parallel(GROUPS.map(g => () => agent(prompt(g), { label: `verify:${g.key}`, phase: 'Verify', schema: SCHEMA })))
const missing = GROUPS.filter((g, i) => !res[i]).map(g => g.key)
if (missing.length) log(`NO RESULT from: ${missing.join(', ')}`)
return { results: res.filter(Boolean), missing }
