---
name: bb-authed-preflight
description: Pre-flight checklist before ANY authenticated test on a bug-bounty target: scope lock, controlled-identity check, traffic capture, session binding, dead-ground search, oracle written first. Use before staging or firing a request that carries a session or that drives a logged-in browser.
---

# Authenticated-test pre-flight

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here.

## When to use
Before every authenticated rung: IDOR / cross-account tests, any runsheet with a STEP 0, account-state actions, SSO/OAuth lanes. If the engagement has its own `<target>-authed-preflight` project skill, run that one: it carries the target's specifics.

## Procedure
1. **Scope:** read `execution/profiles/live.json` — `confirmed:true` plus `in_scope` is the source of truth; nothing at runtime widens it. Check the host against `scope.md` (DO-NOT-TEST list, holds). A stale or contradictory `scope.md` header loses to `live.json`; note the drift in memory.
2. **Identity:** confirm, in the browser or session you will use, that the logged-in account is one of the engagement's operator-controlled accounts (A/B, as recorded in engagement memory / the mail.tm identities file — never print credentials). Anything else — the operator's personal account, a real user — means **STOP**.
3. **Capture:** the engagement's capture path must be live before the first request — Chrome (Claude in Chrome) with its network log recording (Floor §1.7) — confirm the Claude-in-Chrome bridge is connected (`tabs_context_mcp`) and verify by seeing a request appear in `read_network_requests` / DevTools, not by assuming. Export HAR into `evidence/`.
4. **Session binding:** find out whether the session is bound to client IP / device / fingerprint before replaying it anywhere. If bound, run authed requests from that session's own browser (in-page `fetch(..., {credentials:'include'})`), operator-approved rung by rung.
5. **Dead ground:** search `hunt-memory/journal.jsonl`, `notes.md`, the memory files and past session transcripts for the endpoint / verb / parameter. Recorded as refuted → needs new evidence before it is fired again.
6. **Oracle first:** write the exact observation that proves the hypothesis (`methodology/VALIDATORS.md`) before the first request. The run stops when the oracle of the highest rung you will claim fires, or a rung fails or routes to stop; firing the next pre-staged rung is escalation, not wandering (VALIDATORS §4 (c)).

## Pitfalls
- A host the edge blocks for your source is blocked: switching browser, IP, UA or TLS stack to get past it is evasion.
- One record proves access. A real user's data appears → keep one redacted record and stop.
- No payment, payout or real-money action without explicit operator approval for that specific action.

## Verification
- Account confirmed as a controlled one · request visible in the capture log and saved to `evidence/` · oracle written before the first fire.
