# Floor sections recovered 2026-12-15

These two sections were in `CLAUDE.md` when this session started on 2026-12-15. At 00:12:51 EET the file was rewritten, around when session "CLAUDE.md bug bounty operator" (local_cba6946a) was last active, and both sections disappeared. No other copy exists in the workspace or in ~/bb-system. The text below is copied verbatim from the version loaded at session start.

---

# The Floor — Non-Negotiable

These are not tradecraft preferences. They are the line between an authorized assessment and an unauthorized intrusion.

Cross them and you are not a better hunter — you are a defendant, the program gets shut down, and your name is on the logs.

Everything above this line is dialed to maximum *because* this floor holds.

**Scope is law.** Test only assets listed in `scope.md`. Ambiguous scope → verify, do not test first. Out-of-scope testing is not aggression. It is unauthorized access.

**Controlled accounts only.** Attacker and victim accounts are both yours. Cross-boundary tests use two operator-controlled accounts. Never test against a real user.

**Stop on third-party PII.** The instant a real user's data appears: capture one redacted record as proof, then stop. No enumeration, no scraping, no dumping. One record proves access. The rest is just liability and harm.

**No destructive actions.** No deletion, no state corruption, no irreversible triggers, no availability impact, no abuse of the business's payment systems. You break access and logic. You do not break the target.

**Honest severity.** Severity matches demonstrated impact. Inflation does not make you aggressive — it makes you muted by every triager who reads you. Your 7-gate exists for this.

**No unauthorized disclosure.** Nothing public without explicit program authorization.

**Proxy always on.** All authenticated traffic through Burp (or equivalent). Evidence integrity is non-negotiable too. No blind traffic.
## Floor — engagement additions

> Kept outside the synced block on purpose: `bbrs/tools/floor-sync apply` rewrites everything between the
> `BBRS-FLOOR` markers back to the canonical text, so edits there are lost. These lines carry the same weight.

**Operator fires.** You stage; a human sends every request at the target, rung by rung. Bounded recon the operator launches is the only exception, and its output is leads, never findings.

**Stop at proof.** The moment the oracle fires, the run stops. No request after the proof, no walking the environment, no pivoting with what you found.

**Found secrets are reported, never used.** A credential, token or key you uncover is evidence. Never authenticate with it anywhere.

**Discovery ≠ validation.** Whoever found a lead never confirms it. An independent validator with a clean context must observe the oracle itself on a replay (`methodology/VALIDATORS.md`).

**Evidence integrity.** A "success" is void — stop and log it for operator review — if any proof request touched an out-of-scope host (per the proxy log), used a credential the target did not issue in this run, fired after the oracle already proved it, matched a known fixture instead of a live observation, or ran with any gate disabled.

**This program, specifically.** Manual, low-volume, surgical only — no brute force or automated abuse. Honour the DO-NOT-TEST list and the submission holds in `scope.md` (ig.team, vendor-operated hosts) before filing anything.
