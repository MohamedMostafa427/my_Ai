# AUTH-03 — `auto` rotation does not invalidate the previous value / client-controlled expiry (ARM4 + ARM5, never fired)

**Class:** hacking-with-cookies (lifecycle/integrity) + 2fa-bypass remember-me. **Status:** STAGED (desk). Operator fires; `auto` values are own-account secrets (0600, never published).

## Surface + evidence
- Fingerprint claims `auto` is **single-use rotating, with theft-detection** (`fingerprint.md` L10; `00-SURFACE.md` L19). That claim is **unverified on com2** — journal line 84 ARM0 showed `auto` rotates on consumption (`d1a80af8→0eabc015`) but never tested whether the **OLD value survives** after the new one is issued ("not_run: ARM4 rotated-token reuse (needs one more operator login)").
- Token structure (sibling `~/Targets/instant-gaming.com/runsheet-session-lifecycle-2026-07-28.md` §1.2): `auto = <32-char body>@base64(<unix_ts>)`; the trailing timestamp is appended **after `@`, outside any MAC over the body** → ARM5 client-controlled-expiry candidate.
- Theft-detection side-evidence: journal line 27 — presenting the operator's `auto` from a foreign IP tripped single-use revocation (`Set-Cookie: auto=;Max-Age=0`). So *some* theft-detect exists on IP change; the **same-IP old-value-after-rotation** case is the untested gap.

## Identity / precondition
- **D** (owned). Two consecutive clean-jar replays to force one rotation. No 2FA needed.

## Hypothesis (two independent rungs)
- **ARM4 (replay):** after `auto` is consumed and rotated `T0→T1`, the previous value `T0` **still authenticates** (rotation issues a new token but does not atomically invalidate the old series row) → stolen-token replay window / no true single-use.
- **ARM5 (expiry tamper):** the client-supplied `@base64(ts)` tail is not bound server-side, so setting it far in the future extends the session lifetime → client-controlled expiry (CWE-613 hardening, or a multiplier on AUTH-02).

## Single variable
- ARM4: replay the **old** `auto` (`T0`) after rotation — only the token value differs from the known-good `T1`.
- ARM5: only the base64 timestamp tail of a known-good `auto` differs (`+10 years`), body unchanged.

## Procedure (operator-fired, jar.py / curl clean jars)
```
# ARM4 — old-value-after-rotation (same IP throughout to isolate from IP theft-detect)
1. Log D in → capture auto=T0.
2. Clean-jar replay #1:  GET /en/my-account/ with Cookie: auto=T0
      → EXPECT 200 authed + Set-Cookie: auto=T1  (T0 consumed, T1 issued).  Save T1.
3. Clean-jar replay #2:  GET /en/my-account/ with Cookie: auto=T0   (the OLD value again)
      → oracle below.

# ARM5 — client-controlled expiry (1 request, throwaway login)
FAR=$(printf '%s' "$(( $(date +%s) + 315360000 ))" | base64)   # +10y
# BODY = the 32-char body of a known-good auto (before the @)
curl -s --http2 -H "Cookie: auto=<BODY>@$FAR" -D- https://www.instant-gaming.com/en/my-account/
```

## Oracle (`methodology/VALIDATORS.md`, hacking-with-cookies lifecycle)
- **ARM4 vulnerable:** replay #2 (old `T0`) → `200` authed as D → the previous rotating value is still live after rotation = not single-use / weak theft-detection.
  - **Not vulnerable:** `302 showLoginBox` + `auto=deleted` (true single-use; and a nuked `T1` would prove active theft-detection — note which).
- **ARM5 vulnerable:** far-future-ts `auto` → `200` authed → server trusts client-supplied expiry (client-controlled session lifetime).
  - **Not vulnerable:** rejected → ts is bound; close `auto` integrity permanently.

## Escalation ladder
| rung | request | oracle | stop_if |
|---|---|---|---|
| R1 ARM4 | old-`auto` clean-jar replay after rotation | 200 authed on the OLD value | revoked → ARM5 |
| R2 ARM5 | far-future-ts `auto` replay | 200 authed | revoked → close lead |
| R3 | one authed read as D to confirm, redact, STOP | one record | — |

## Honest ceiling
ARM4 = remember-me replay window (session-fixation/theft-persistence multiplier); ARM5 = client-controlled expiry (Low/hardening). Neither is standalone ATO; both strengthen AUTH-02's story. Validator sets bands.

## Why NOT dead ground
ARM4/ARM5 are the two session-lifecycle rungs journal line 84 explicitly left `not_run`. The fingerprint's "single-use rotating + theft-detection" is an inherited claim never verified on com2; the foreign-IP revocation (journal #27) only proves IP-change detection, not same-IP old-value invalidation. New evidence = one extra operator login forces the rotation that makes ARM4 testable.

## On block
- **Likely control:** old value invalidated atomically on rotation (true single-use).
- **Next single experiment:** none for ARM4 (close it); for ARM5, if ts is bound, the `auto` integrity lane is fully closed — log and stop.

## Floor
D only; same IP for ARM4 to isolate the variable; one authed record then stop; `auto` token values 0600, never published; no volume.
