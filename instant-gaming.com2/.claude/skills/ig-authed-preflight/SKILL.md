---
name: ig-authed-preflight
description: Pre-flight checklist before ANY authenticated test on instant-gaming.com. Use it before staging or firing a request that carries a session (accounts A/B, cross-account tests, runsheet-authed-pack, SSO lanes) or that drives the operator's Chrome.
---

# IG authed pre-flight

## When to use
Before every authenticated rung: an IDOR or cross-account test, a runsheet with a STEP 0, a giveaway or partner action, an SSO-mint lane, or anything in `execution/runsheet-authed-pack-2026-12-13.md`.

## Procedure
1. **Scope:** read `execution/profiles/live.json` (`confirmed:true` is the source of truth). Do NOT go by the `scope.md` header: it still says "not active" and is stale. Check the host against the DO-NOT-TEST list and the holds in `scope.md`.
2. **Identity:** in the browser you will use, read the header "My account" link. It must be **A = `gamer-10288f3`** or **B = `gamer-32b736d`**. Anything else, such as the operator's personal account, means **STOP**: do not act in that session. Identities live in `.mailtm-identities.json` (never print them).
3. **Browser:** authed target traffic goes through Chrome (Claude in Chrome), direct, with no intercepting proxy. Confirm the Claude-in-Chrome bridge is connected (`tabs_context_mcp`) and capture every rung from Chrome's network log (`read_network_requests` / DevTools → HAR into `evidence/`).
4. **Session binding:** IG `PHPSESSID` is **bound to the CF client IP**. A pasted session returns 401 from another IP, and replaying `auto` off-IP revokes it. Run authed requests from that session's own browser, using an in-page `fetch(..., {credentials:'include'})` that the operator approves rung by rung.
5. **Dead ground:** before staging, search `hunt-memory/journal.jsonl`, `notes.md` and the memory files for the endpoint or verb. If it is recorded as refuted, it needs new evidence before you fire it again.
6. **Oracle:** write down the exact observation that proves the hypothesis (`methodology/VALIDATORS.md`) BEFORE the first request. The run stops the moment it fires.

## Pitfalls
- clutch.instant-gaming.com is CF-blocked for our source. Do not reach it through a different browser, IP or client stack, because that is evasion.
- One record proves access. If a real user's data appears, keep one redacted record and stop.
- No payment, payout or real-money actions without explicit operator approval for that specific action.

## Verification
- The account name has been confirmed as A or B.
- The request appears in Chrome's network log and is saved to `evidence/`.
- The oracle was written down before the first fire.
