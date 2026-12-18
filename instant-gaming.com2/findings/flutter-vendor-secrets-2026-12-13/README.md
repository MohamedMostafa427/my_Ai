# Finding: vendor-platform secrets in the archived IG Hosting web app (servers.instant-gaming.com)

**Status:** CONFIRMED exposure · **READY TO FILE** (operator sends; one ticket) · **Band: Low (P4) at most, Informational likely**
**Never use either key against any system.** Never paste key material into a ticket, chat or file; fingerprints only.

## File it
1. Open https://www.instant-gaming.com/en/support/ (the programme's only intake channel).
2. Paste `submission.txt`: its first line is the subject, the rest is the body. Plain text, English. Attach nothing.
3. Send no follow-ups (IG: acknowledgement within 72 business hours, PoC handled within 5 business days).
4. Give the ticket ID back to Claude; it gets logged in `submissions.txt`, `scope.md` (IG Hosting line), this README, hunt-memory and memory.

## Scope basis
servers.instant-gaming.com is a subdomain of instant-gaming.com; IG wrote "test all subdomains related to instant-gaming.com"
(ticket 12889489, acct-B); the operator confirmed it in scope on 2026-12-13. The finding is archive-only: no request reached the host or
any vendor system, so the vendor-host "ticket first" caution (which protects live testing of third-party servers) does not apply.

## Lifecycle
| Step | Who | Result |
|---|---|---|
| Discovery | round-2 archive-analysis agent (2026-12-12) | leads A2-02 (Chatwoot) / A2-03 (FastSpring) |
| Desk validation | Opus-4.8 desk lane `secrets` (wf_f8b05476-85f) | 12 claims; verifier: 9 verified, 2 unverifiable (impact), 1 overstated (a modulus hash; SPKI fingerprint reproduces) |
| Independent validation | Opus-4.8 validator, clean context (wf_f4460174-49d) | 8/8 gates on mechanics; fresh archive fetch byte-identical; `RSA key ok` 2048-bit; fingerprints reproduce; validator band Medium |
| Adversarial review | Opus-4.8 skeptic (same workflow) | challenged gate 3 (scope) and gate 7 (band) → Low/Informational. Gate 3 since resolved by operator confirmation + ticket 12889489 wording |
| Pre-submission check | 3 Opus-4.8 agents (wf_cb394e7c-b03, 2026-12-13) | fact-check 16/19 verified, 3 overstated → fixed (vendor identity now shown by domains + shared ACM cert, DNS "parked/NODATA" not "unresolvable", HMAC-SHA256 marked inferred); leak check pass; NOT a duplicate of any of the sibling's 19 submissions; no written programme exclusion; IG history ("no bounty without impact", obsidian-docs dismissal 12889773) ⇒ expect Informational |
| Orchestrator decision | — | Band Low (P4) at most, Informational likely; file as its own ticket. Final leak check: 0 key fragments in any file here. |

All agents above were served by `claude-opus-4-8` (checked per transcript).

## Files
- `submission.txt`: what to paste (subject + plain-text body). `report-draft.md`: the same text in Markdown, for the record.
- `validation-opus48.json`: validator + skeptic output (fingerprints only; leak-scanned).
- Raw evidence: `recon/deep-recon-2026-12-12/round2/archive-js/servers-flutter/` (archive copies **contain the secrets**: keep local,
  never upload) and `recon/deep-recon-2026-12-12/round3-desk/secrets/`. Shared-cert evidence: sibling
  `recon/assets-2026-08-05.md:50` (CertSpotter 14772997081).
