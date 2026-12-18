# Clutch dynamic-analysis runbook — disposable Windows VM (2026-12-15)

**Who runs it:** OPERATOR, on a THROWAWAY Windows VM (snapshot first; never your daily machine). Claude does not execute
the installer. Claude analyses whatever you capture.
**Scope:** Clutch desktop client is in scope (IG 2026-12-15). Benign markers only; controlled identity only; no attacking
other users. **No invite code** → account-gated features are unreachable; this runbook targets the PRE-AUTH / LOCAL surface,
which is where static review left open questions.
**Binary:** ClutchSetup-1.1.1.exe, sha256 3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb
(verified copy: evidence/clutch-installer-2026-12-15/raw/). Download (real browser):
https://clutch.instant-gaming.com/v1/updates/artifacts/3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb

## Tools to have on the VM
Process Monitor + Process Explorer (Sysinternals), TCPView / `netstat -ano -b`, Autoruns, `reg query`, a MITM proxy
(mitmproxy/Fiddler) with its CA trusted in the VM, and optionally Wireshark. Take a clean snapshot BEFORE installing.

## Capture plan (map each to a static residual we could not close)

### 1. Install-time behaviour (privilege / persistence)
- Does the installer require **admin/UAC**? Where does it install (per-user `%LOCALAPPDATA%` vs `Program Files`)?
- Autoruns: what **autostart** entries are added (Run key / Startup / scheduled task)?
- Procmon (filter the installer PID): file writes + registry writes.
- CAPTURE: install location, UAC yes/no, autostart entries, anything world-writable under an auto-run path.

### 2. clutch:// protocol registration  (static said: no setAsDefaultProtocolClient, second-instance drops argv)
- `reg query HKCR\clutch /s` and `HKCU\Software\Classes\clutch /s` — is a handler registered, and does its command
  line contain `"%1"` (raw URL passed to the app)?
- With Clutch running, from a browser open `clutch://updates?probe=MARKER123` and `clutch://profile/..%2f..%2fMARKER`.
- CAPTURE: the exact `shell\open\command`, and whether the app reacts to the arg (route change / any Procmon/Process
  Explorer child-process or file op) vs just focusing the window. Confirms (or overturns) the "argv dropped" static call.

### 3. Local listeners — the key pre-auth lane (native ClutchBackend + GSI + overlay + OAuth catcher)
- `netstat -ano -b` while Clutch runs: list every LISTENING socket and its owning process (ClutchBackend.exe, Clutch.exe).
- For each 127.0.0.1 port: is it **loopback-only** or 0.0.0.0 (LAN-exposed)? Is there any auth/Origin check?
- From a SEPARATE low-priv local process (or another browser tab via a form/fetch to `http://127.0.0.1:<port>/`),
  probe each: the **engine/backend control channel** (our static `backend.command` verb grammar — can another local
  process send SET_FPS / audio / mic / path verbs WITHOUT the app's IPC key?), the **CS2 GSI** port (empty-token window),
  the **overlay**, the **OAuth loopback catcher** (`/clutch-auth`). Benign marker only; do NOT send destructive verbs.
- CAPTURE: port→process→bind-address→auth table, and any command another local process can land. **A local port that
  takes privileged/engine commands with no auth = a real local-attack-surface finding (LPE/cross-process).**

### 4. Native ClutchBackend.exe
- Note its path + whether it runs elevated. If you want, zip it and drop it in evidence/ — I can static-RE it
  (Ghidra/strings) to close the `backend.command` and `clutchcloud://` verb grammars that JS analysis could not.

### 5. Update flow (over MITM, with the Ed25519 trust already known)
- Let the app check for updates through the proxy. Observe `/v1/updates/check` → artifact fetch (does it 302 to R2?).
- OPTIONAL integrity test (lab only): tamper one byte of a served manifest/binary via the proxy and confirm the client
  REJECTS it (invalid_signature / checksum_mismatch). This confirms the CWE-494 refutation dynamically. Do NOT serve
  anything to a real user; VM + your own proxy only.

### 6. Just-looking
- Screenshot the UI (invite/login shell is all you'll reach without a code). Confirms "how it looks".

## What would actually be reportable from this pass
- **#3** is the highest-value: an unauthenticated **local** port that accepts engine/privileged commands, or a LAN-exposed
  bind, or a GSI/OAuth endpoint another process can drive → local/cross-process attack surface (benign-marker proof).
- **#1/#2**: a world-writable auto-run path, or a `clutch://` that actually forwards argv to a sink.
- Everything else is expected/hardening. Capture raw (Procmon PML, netstat output, reg exports, proxy flows) into
  evidence/clutch-dynamic-<date>/ and hand it back — I'll triage against the static map and run anything real through the 8-gate.
