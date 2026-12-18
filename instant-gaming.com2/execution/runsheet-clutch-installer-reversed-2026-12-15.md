# Clutch — post-installer-reversal runsheet (2026-12-15)

Source: static RE of `ClutchSetup-1.1.1.exe` (sha `3c08e2e7…`), extracted app at
`evidence/clutch-installer-2026-12-15/unpacked/app/`. Workflow `wf_32503698-d93` (desk-only, adversarially verified).

**Firing rules (unchanged):** clutch CF-blocks our automated source → fire via the REAL browser (built-in pane / Chrome),
paced ≥2 s, stop-at-429 (app-level limiter real). Controlled identities only (mail.tm A/B). Account creation + any
state change = operator approval. One object per sibling endpoint. No brute-force. Desktop-client-side RCE claims are
SCOPE-AMBIGUOUS (desktop client not in VDP scope list) → need written IG confirmation before any such claim.

## Verified server API map (from `main.bundle.cjs`, single host `https://clutch.instant-gaming.com`)
Auth:   /v1/auth/{providers, signup, login, login/challenge, login/mfa, refresh, recovery, logout,
                  password/forgot, password/reset, email/verify, email/resend, desktop/start, desktop/exchange}
Me:     /v1/me, /v1/me/{settings, email, email/confirm, password, reauth, delete, export, security, security/events,
                  devices, devices/current, devices/{id}, sessions, sessions/{id}, sessions/revoke-all,
                  sessions/revoke-others, identities, identities/{id}, passkeys, passkeys/{id},
                  mfa/totp/{setup,confirm,disable}, mfa/recovery-codes}
Cloud:  /v1/cloud/{account, account/activate, sync, uploads, uploads/{id}, clips/{id}, shares, shares/{id}}
License:/v1/licensing/{catalog, certificate, history, me, redeem}
Games:  /v1/games/{search, resolve, {id}/artwork}
Other:  /v1/invitations/check, /v1/client/config, /v1/telemetry/events, /v1/diagnostics/crashes

## RANKED LANES (operator-fires)

### ★ Batch 0 — OAuth closed-beta GATE BYPASS (the 9-round master key)  [T-0011]
Client calls IPC `account:browser-start(provider,intent,inviteCode)` → main POSTs **unauthenticated**
`POST /v1/auth/desktop/start {provider, intent, code_challenge, redirect_port, locale, device}` and appends
`invite_code` **ONLY when intent="signup" AND a non-empty code was typed**. Gate is client-tab-only on the start call.
- Rung 1 (CODE-FREE, benign, no account, no Discord): PKCE verifier=base64url(32B), challenge=base64url(SHA256(verifier)).
  `POST /v1/auth/desktop/start {"provider":"discord","intent":"signup","code_challenge":<challenge>,"redirect_port":0,"locale":"en","device":{…}}` **with NO invite_code**.
  Oracle: returns `{transaction_id, browser_url}` → gate NOT enforced at start (deferred to callback = bypass plausible).
  400/403 invite_required → gate enforced early (bypass likely dead). Repeat intent="login".
- Rung 2 (needs controlled Discord acct = operator drives IdP): complete the browser flow for intent=signup w/o invite_code
  → does `/v1/auth/desktop/exchange` provision an account? If yes → **closed-beta gate defeated, controlled account minted CODE-FREE** → cascades into every authed lane below. Ceiling: membership/access-control bypass (not ATO by itself).

### Authed-API matrix (needs ONE controlled account A/B — minted by Batch 0 if it lands, else operator-supplied)
1. **Cloud-clip BOLA** `GET/PATCH/DELETE /v1/cloud/clips/{id}` + share-mint — A uploads clip, B fetches A's id with B bearer. Oracle 200=cross-account read; escalate modify/share-mint/delete (one id, prefer reversible). Ceiling: cross-account private-clip read→public-share-mint→destroy (contingent on id entropy — observe id format first, do NOT claim mass-enum).
2. **Share-token cross-user** `GET /v1/cloud/shares/{token}/stats` (+revoke) — B reads A's share analytics; DELETE only if reversible.
3. **`PATCH /v1/me/settings` mass-assign** — body `{op_id,base_version,schema_version,changes:[{key,value}]}`; probe unknown key echo-back + entitlement write (`plan:premium`). Self-scoped; ceiling self-privesc IF keyspace unvalidated.
4. **`/v1/me/{sessions,passkeys,identities,devices}/{id}` cross-user delete** — IF /me resolution is id-based not owner-based → cross-user session-revoke (DoS) / passkey-unlink (MFA degradation). Prefer reversible `sessions`. Note `/v1/me/identities/{id}` is the one path NOT URL-encoded.
5. **`POST /v1/licensing/redeem {code}` double-redeem race** — brute refuted (payload entropy); test double-SPEND of ONE real test code via concurrent requests IF redemption non-atomic. Monetary (game keys) ceiling.
6. **Password reset** `/v1/auth/password/{forgot,reset}` — host-header reset-link poisoning + token analysis (needs B minted).

## REFUTED / CLEAN (do not re-chase without new evidence)
- **Secrets: CLEAN NEGATIVE.** No private keys/secrets/tokens embedded. Public Ed25519 keyrings (rel-2026-12/-b, lic-2026-12) + Riot LoL public CA cert + PKCE loopback OAuth (no client_secret) + safeStorage/DPAPI at-rest (no plaintext fallback; dev-only `ipc.dev.token` unreachable when `app.isPackaged`).
- **CWE-494 installer-update-RCE: REFUTED BY CODE.** Ed25519 verify unconditional + pre-execution, trust baked (not server-overridable), Authenticode required (CN "Aliasing DMCC"), rollback_refused, checksum-bound download, anti-TOCTOU launch. Hardening notes only (all local-precondition, no remote code-exec): single `authenticodeRequired` boolean; `CLUTCH_SERVER_URL`+`CLUTCH_ALLOW_SERVER_OVERRIDE=1` override (gated; confirm shipped build `app.isPackaged===true`); wildcard R2 host pin `*.r2.cloudflarestorage.com`; localhost plaintext-HTTP exception.
- **invitations/check scale-enum: REFUTED** (high-entropy codes); residual = logged-out can validate a held code (email_bound/expires_at) pre-signup.
- **Loopback OAuth catcher local-inject: REFUTED** (122-bit single-use timing-safe transaction UUID + PKCE).

## GAP
- deeplink-ipc dimension (clutch:// {updates,settings,profile,clips} + preload IPC channels) — workflow agent failed schema; not analyzed. Scope-ambiguous (client-side). Re-run or grep inline if pursued.
- Publisher identity "Aliasing DMCC" (Dubai free-zone) — confirm legit IG/Clutch signer (OSINT, zero-traffic).
