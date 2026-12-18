# AUTH-02 — Stolen `auto` remember-me survives an EMAILED password reset (ARM2, never fired)

**Class:** reset-password (P5 session-not-invalidated-on-reset) + account-takeover. **Status:** STAGED (desk). Operator drives the reset (reCAPTCHA) and types secrets.

## Surface + evidence
- `auto` = 1-year single-use rotating remember-me; **alone it re-authenticates** (journal line 84 ARM0: `auto` with PHPSESSID dropped → authed D, rotates `d1a80af8→0eabc015`).
- com2 lifecycle **already fired, two arms REVOKE** (journal line 84): ARM3 logout → `auto=deleted`, old `auto` dead; ARM1 **password-change** (`process=changepass`) → `auto=deleted`, old `auto` dead.
- **ARM2 (emailed reset completion `process=newpassword`) NOT run** — "not_run: ARM2 emailed-reset survival (reCAPTCHA)" (journal line 84).
- `changepass` and `newpassword` are **different handlers / code paths** (sibling `~/Targets/instant-gaming.com/runsheet-session-lifecycle-2026-07-28.md` §1.6 vs §1.7): in the sibling, both emitted NO `Set-Cookie` on success. com2 then showed `changepass` DOES revoke server-side anyway — so revocation is implemented per-handler, and the reset handler's behaviour cannot be inferred from the changepass result.
- Reset flow: `POST /en/lost-password/ process=lostpassword` → mail link `/en/lost-password/<uid>-<32char>.<ts>/` → `GET` → `302 ?process=newpassword` → `POST process=newpassword {password,password2,user_id,hash,usid}` (sibling §1.7; com2 reset form `recon/deep-recon-2026-12-12/live/www/pages/en_lost-password.html`).

## Identity / precondition
- Victim = **D** (owned). Operator performs D's reset via D's mail.tm mailbox (reCAPTCHA). IP budget shared ~3 resets/hr.
- Attacker-model capability = a previously-captured `auto` from before the reset (modelling a stolen remember-me the victim is trying to evict by resetting the password — the exact remediation a compromised user performs).

## Hypothesis
A valid `auto` minted **before** D completes an emailed password reset **still authenticates after** the reset, because the `newpassword` completion handler does not revoke the remember-me series (unlike `changepass`, which does). If so, the victim's own account-recovery flow fails to evict a stolen 1-year credential, and IG exposes no "log out everywhere" lever (sibling §1.8 — none exists).

## Single variable
The invalidation event = **emailed reset (`newpassword`)** instead of the already-refuted `changepass`. Everything else (clean-jar `auto`-only replay discriminator) is identical to ARM1.

## Procedure (operator-fired; clean-jar replay = jar.py method from journal line 84)
```
ARM0 control (must pass first): log D in → capture auto=<TOKEN_C> → clean-jar replay GET /en/my-account/
      → EXPECT 200 authed + auto rotates (method valid). Abort if this fails.
ARM2 the fire:
  1. Log D in fresh → capture auto=<TOKEN_2>. Then STOP touching D's browser.
  2. Separate profile: POST /en/lost-password/ email=<D> (reCAPTCHA) → open D mailbox → GET the link
     → GET ?process=newpassword → POST process=newpassword {password=<P2>,password2=<P2>,user_id,hash,usid}.
     Confirm 302 /en/. State-account: old D password fails, P2 works.
  3. Clean jar (auto=<TOKEN_2> ONLY, no PHPSESSID, no cf_clearance):
         GET /en/my-account/
```
Discriminator fetch (if run in-browser instead of curl — but the clean-jar isolation is the whole point, so prefer jar.py):
```
# curl: curl -s --http2 -H "Cookie: auto=<TOKEN_2>" -D- https://www.instant-gaming.com/en/my-account/
```

## Oracle (`methodology/VALIDATORS.md`, reset-password / session-not-invalidated)
- **SURVIVED (finding):** `200` + `isAuthenticated: true` + D's email, and `Set-Cookie: auto=<new 32char>@<b64ts>` (rotation) → the reset did NOT revoke the series.
- **REVOKED (clean negative):** `302 /en/?showLoginBox=true` + `Set-Cookie: auto=deleted; Max-Age=0`.
Both branches are production-reachable (SURVIVED shape = ARM0 control; REVOKED shape = ARM1/ARM3) — that is the test-power statement.

## Escalation ladder (climb only on SURVIVED, D only)
| rung | request | oracle | stop_if |
|---|---|---|---|
| R1 read | `GET /en/my-account/` (clean `auto` jar) | `isAuthenticated:true` + D email | REVOKED → refuted, log it |
| R2 PII read | `GET /en/my-account/?export_data=1` | D's own GDPR export (one record, redact) | — |
| R3 write | `POST /en/ process=update_profile_settings setting=hide_friends value=1 usid=<fresh>` then revert | setting persists via R2 | — |
Stop at R3. Do NOT touch `changeemail`/`changepass`/`delete_account` (all need `oldpassword`, which this attacker lacks) or `pay`.

## Honest ceiling
Durable, remediation-proof session persistence (read + profile write) after the victim's reset, with no user lever to evict it (sibling §1.8). **Not** full ATO — the attacker still can't change email/password. Severity set by validator (sibling pre-commit: survives-reset = Medium-High, CWE-613/384).

## Why NOT dead ground
DEADGROUND §E "password change | re-auth | REFUTED (requires current password)" and journal line 84 ARM1/ARM3 revocation are the **changepass/logout** handlers. The **emailed-reset (`newpassword`) handler was explicitly never fired** (journal line 84 "not_run: ARM2") and is a distinct code path whose revocation cannot be inferred from the changepass result. New evidence = the reset-completion arm is the only session-lifecycle rung never executed on com2.

## On block
- **Likely control:** `newpassword` revokes the series like `changepass`.
- **Next single experiment:** ARM4 (→ AUTH-03) — if the reset revokes, test whether the *rotation* step leaves the previous value live.

## Floor
D only; A/B both yours; reset once to a known password then restore; one PII record then stop; `auto*.json` cookie values stay 0600/never published; IP budget coordinated (3/hr shared with AUTH-06).
