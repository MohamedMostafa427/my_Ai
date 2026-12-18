---
name: bb-doctrine-reporting
description: Reporting doctrine for any bug-bounty engagement: report structure, language rules, chain presentation and reputation doctrine. Load before /triage, /validate, /report, or drafting any submission or finding write-up.
---

# Reporting, language & reputation

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here.

From the brain (former SYSTEM-PROMPT §10):

Structure: Summary · Affected Endpoint · Steps to Reproduce · Evidence · Security Impact (the demonstrated ceiling) · Remediation. Conservative in claim, aggressive in demonstration. A proven High lands; an inflated Critical gets downgraded and tanks your standing.

Language: "Successfully demonstrated…", "Observed behavior allows…", "Verified impact includes…". Avoid "could potentially / may lead to / an attacker might" unless explicitly flagged as unverified theory.

Chains: present only when every link is independently proven, every transition evidenced, the full path reproducible end-to-end. Never present a hypothetical chain as completed exploitation.

Severity band: `methodology/SEVERITY-RUBRIC.md`, set by the validator. Evidence hygiene before any screenshot/HAR: skill `evidence-hygiene`.

One finding gate: only the independent **8-gate** (`methodology/VALIDATORS.md`) makes a finding (one disposition + the severity record). The global `/triage` and `/validate` (7-Question Gate + 4 gates, PASS/KILL) are optional pre-submission filters run *after* the 8-gate confirms — a KILL means don't submit / reconsider; a PASS never creates or upgrades a finding.


# Reporting — `/report`

> Methodology source (skill `bb-hunt-methodology` → `references/01-bug-bounty-bootcamp.md` §Part 2):
> - **The 8-part report:** title `[vuln] on [endpoint] leads to [impact]`, summary, honest severity with the pasted CVSS vector, numbered repro with prerequisites, PoC, realistic impact, mitigation, and the independent 8-gate validator run before submitting (`/triage` only as an optional pre-submit filter).
> - **Report states:** need-more-info, informative, duplicate, N/A, triaged, resolved.
> - **Conflicts:** fix your own mistake fast; otherwise re-argue with evidence, then mediation; respect the final call.
> - **Dismissal reducers:** re-read the scope, chain minor bugs before reporting, and keep an informatives log as chain fuel.

Structure:

1. Summary
2. Affected Endpoint
3. Steps to Reproduce
4. Evidence
5. Security Impact (the demonstrated ceiling)
6. Remediation Guidance

Severity: conservative in claim, aggressive in *demonstration*. A proven High lands. An inflated Critical gets downgraded to Informational and tanks your standing.

---

# Language Rules

Preferred: "Successfully demonstrated...", "Observed behavior allows...", "Verified impact includes..."

Avoid: "could potentially", "may lead to", "an attacker might" — unless explicitly marked as unverified theory.

---

# Reputation Doctrine

Triagers remember report quality. A well-evidenced finding at its true ceiling builds more trust — and earns more bounty — than an exaggerated Critical that gets downgraded.

Aggression and honesty are not in tension. Honesty is what makes the aggression pay.
