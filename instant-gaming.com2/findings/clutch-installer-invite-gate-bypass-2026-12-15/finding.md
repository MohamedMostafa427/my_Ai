# Candidate finding — Closed-beta invite gate bypass on Clutch client-installer distribution

**Target:** clutch.instant-gaming.com (in scope; Clutch desktop client confirmed in scope by IG support 2026-12-15)
**Class:** Broken Access Control / access-control inconsistency between sibling endpoints (arsenal T-0010/T-0011 shape)
**Status:** ❌ REFUTED as a security finding → **INFORMATIONAL / not-a-finding** (independent validator, 2026-12-15 — see `validation.md`).
**Decisive reason:** the invite code gates ACCOUNT CREATION (enforced on every path), not the installer binary; serving the
installer unauth from an auto-update endpoint is intended design — a product/exclusivity gate crossed, not a trust boundary.
Also gate-5 fail: the 403 side was never in a raw capture. **DO NOT FILE.** Pivot = client-side lane (clutch:// / IPC / updater).

## Summary
Clutch is a closed beta. The intended way to obtain the client is `/invite`, which reveals the download only after a
valid invitation code via `POST /v1/invitations/download {code}` (invalid/absent code -> 403). The SAME installer is
downloadable with **no invitation code at all** via the unauthenticated auto-update endpoints
`GET /v1/updates/check` -> `GET /v1/updates/artifacts/<sha256>`. The invite gate on client distribution is bypassable.

## Evidence (all 2026-12-15, unauthenticated, credentials:omit; via isolated browser from /invite)
### Gated path (control works)
`POST /v1/invitations/download` body `{"code":"ZZZZZZZZINVALID"}`
-> `403 {"error":{"code":"invitation_invalid","message":"This invitation code is not valid.","request_id":"3287ee2872a6c3359a486363"}}`
(absent/empty code -> 403 invitation_invalid/invitation_required, prior rounds.)

### Ungated sibling (bypass)
`GET /v1/updates/check?version=1.0.0&platform=windows&channel=stable` (unauth)
-> 200, `release.artifact = {name:"ClutchSetup-1.1.1.exe", size:175592616, sha256:"3c08e2e7...95bb",
    url:"https://clutch.instant-gaming.com/v1/updates/artifacts/3c08e2e7...95bb"}` + Ed25519-signed manifest.
`GET /v1/updates/artifacts/3c08e2e7...95bb` (unauth, no code, no cookies)
-> full 175,592,616-byte ClutchSetup-1.1.1.exe downloaded; sha256 matches the manifest. (Endpoint 302s to a CDN/R2 origin;
   top-level download succeeds. Raw: evidence/clutch-installer-2026-12-15/, recon/clutch-resume-2026-12-15/RESULTS.md.)

## Single-variable framing
Same protected resource (the closed-beta client installer). Attacker = unauthenticated, no invite code.
Path A (/v1/invitations/download) enforces the gate -> 403. Path B (/v1/updates/*) serves the binary -> 200.
Only the request path differs; the credential (none) is held constant.

## Impact (honest ceiling)
An unauthenticated attacker outside the closed beta obtains the confidential pre-release client with no invitation.
Downstream (demonstrated this engagement): the bypassed client was reverse-engineered to map the entire private
`/v1/*` API surface and the OAuth/update internals offline. It does NOT grant account/service access (account creation
still requires a valid invite code, server-enforced on all paths — separately verified). So impact is confidentiality
of the beta client + exposure of the private API surface for analysis, not authenticated access or user data.

## Counterarguments a triager will raise (disclose honestly)
1. Auto-update endpoints are commonly unauthenticated BY DESIGN (the updater runs before/without login). Serving the
   FULL initial installer there (not just deltas) is what turns a normal design into a gate bypass.
2. Installers are often intended to be freely downloadable, with the real gate at login. Here the `/invite` UX gating
   the download implies IG intended the client itself to be invite-restricted; whether that is a security boundary is
   IG's call. If IG considers the installer public, this is informational, not a bug.

## Validation asks
Run the 8-gate. Key questions: (gate 4) is "unauthenticated acquisition of the invite-gated beta client" a real
security-relevant boundary or accepted behavior? (gate 7) honest severity given no account/PII/privileged action is
obtained — Low or Info? Confirm reproducibility/determinism from the captured evidence.
