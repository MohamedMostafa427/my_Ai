# Clutch dynamic-analysis runbook v2 — disposable Windows VM (2026-12-16)

> **Supersedes** `runsheet-clutch-dynamic-vm-2026-12-15.md`. Same contract, plus the ROUND-13
> deep-reverse targets (Electron fuses, asar-integrity, native `webPort` WS server, encoder IPC-token).
> **Who runs it:** OPERATOR, on a THROWAWAY Windows VM (snapshot first; never your daily machine).
> Claude does NOT execute the installer or run elevated/exploit steps — Claude triages what you capture
> through the 8-gate. **Why a real Windows VM:** the escalations below hinge on NTFS install-dir ACLs and
> native Win32 processes (ClutchBackend.exe) that Wine/Linux cannot faithfully reproduce.

**Scope / Floor:** Clutch desktop client in scope (IG 2026-12-15). **Benign markers only** (a text/file
marker, a `console.log`/DNS canary — never `alert`, never destructive verbs, never another user's data).
Controlled identity only; no attacking other users' installs. No invite code → account-gated `/v1` features
are unreachable; this pass targets the **PRE-AUTH / LOCAL** surface. Capture raw into
`evidence/clutch-dynamic-2026-12-16/` and hand back.

**Binary:** `ClutchSetup-1.1.1.exe`, sha256 `3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb`
(verified copy already at `evidence/clutch-installer-2026-12-15/raw/`; the live feed still serves this exact
build as of 2026-12-16 09:51Z — see round-12). Download URL (real browser only; curl/automated clients hit CF-403):
`https://clutch.instant-gaming.com/v1/updates/artifacts/3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb`

## VM + tools
Windows 10/11 throwaway VM, **clean snapshot BEFORE install**, plus a **SECOND low-priv local user** (call it
`attacker`) — several escalations below are "can user B tamper with user A's install". Tools: Sysinternals
**Process Explorer** (env tab) + **Process Monitor** + **Autoruns** + **TCPView**, `netstat -ano -b`, `icacls`,
`reg query`, `sigcheck`, a MITM proxy (mitmproxy/Fiddler, CA trusted in VM), optionally Wireshark.

---

## PRIORITY A — ROUND-13 net-new (these are why we're standing up the VM)

### A1 ★ asar-integrity + install-dir ACL → the one High-ceiling candidate
Static CONFIRMED (from Clutch.exe fuse bytes): `EnableEmbeddedAsarIntegrityValidation=OFF`,
`OnlyLoadAppFromAsar=OFF`, no embedded integrity hash, no `asarIntegrity` in package.json ⇒ **`app.asar` is
swappable on disk with NO runtime check.** The only open question = **is the install dir writable by a lower-priv
user?** (decides Info/Low → High cross-user code-exec/persistence).
- Find the install dir (from A4): usually `%LOCALAPPDATA%\Programs\Clutch\` (per-user) or `C:\Program Files\Clutch\`.
- `icacls "<installdir>\resources\app.asar"` and `icacls "<installdir>"` — record every ACE. **Look for any
  `(F)`/`(M)`/`(W)` granted to `Users`, `Authenticated Users`, `Everyone`, or `BUILTIN\Users`.**
- IF a non-admin ACE has write: as the low-priv `attacker` user, replace `app.asar` (or, since OnlyLoadAppFromAsar
  is off, drop an `app/` dir) with a **benign marker** build — e.g. a one-line main that writes
  `%TEMP%\clutch_asar_marker.txt` and exits. Relaunch Clutch as the VICTIM user → marker file present = **cross-user
  code execution in the Electron MAIN process (full Node, no sandbox)**. That is the reportable finding.
- CAPTURE: `icacls` output for installdir + app.asar; whether the swap executed as the victim; Procmon of the load.
  **STOP at the benign marker** — do not go further than proving execution.

### A2 ★ native `webPort` WebSocket server — Origin check? (d4-L4)
The app is a WS **client**: `new WebSocket('ws://127.0.0.1:${config.webPort}')`. The **listening** peer is a native
process (ClutchBackend.exe or a game engine) — its bind addr + Origin/auth posture is unknowable from JS.
- `netstat -ano -b` with Clutch running → find the `webPort` LISTENER and its owning process. Record bind
  (127.0.0.1 vs 0.0.0.0).
- From a browser tab on a throwaway page, run `new WebSocket('ws://127.0.0.1:<webPort>')` (cross-origin, no app
  Origin) → does the handshake **succeed**? If it does, send one BENIGN message and observe whether the native
  server acts on it. **Success with no Origin rejection = cross-origin WebSocket hijack (CSWSH)** drivable from any
  webpage the victim visits. (Contrast: the CS2-GSI HTTP listener already rejects any `Origin` header — static-confirmed.)
- Also DNS-rebind variant only if the port is a plain HTTP/WS with no Host allowlist.
- CAPTURE: port→process→bind, handshake accept/reject, any message effect. This is the single net-new *remote-ish* lead.

### A3 Electron fuses — confirm the LOLbin / injection primitives (Low, local)
Static CONFIRMED: RunAsNode=ON, EnableNodeOptionsEnvironmentVariable=ON, EnableNodeCliInspectArguments=ON,
EnableCookieEncryption=OFF. Each = arbitrary Node in the **Authenticode-signed** (publisher "Aliasing DMCC") process.
- `sigcheck -a "<installdir>\Clutch.exe"` → confirm the signature/publisher first.
- RunAsNode: `set ELECTRON_RUN_AS_NODE=1 & "<installdir>\Clutch.exe" -e "require('fs').writeFileSync(process.env.TEMP+'\\clutch_runasnode.txt','x')"` → file written = signed binary ran as a Node interpreter (signed-binary-proxy-execution / AV-bypass).
- NODE_OPTIONS: `set NODE_OPTIONS=--require=%TEMP%\benign.js & "<installdir>\Clutch.exe"` → benign.js loads at startup.
- `--inspect`: launch with `--inspect-brk=127.0.0.1:0`, attach, evaluate a benign expression.
- CookieEncryption: open the Clutch profile `Network\Cookies` SQLite → are cookie values DPAPI-wrapped or plaintext?
- CAPTURE: sigcheck output + which primitives produced the benign marker. All are LOCAL (precondition = already-local);
  report as a desktop-hardening cluster, honest ceiling Low unless A1 lands the cross-user write.

### A4 install-time behaviour (feeds A1/A3)
- UAC prompt yes/no? Install location (per-user `%LOCALAPPDATA%` vs `Program Files`)?
- Autoruns: autostart entries added (Run key / Startup / scheduled task) — note the path + its ACL (world-writable auto-run path = finding).
- Procmon (installer PID): file + registry writes.

### A5 encoder IPC-token leak (d3-L2, Low, local)
Static: the editor encoder spawn `Rt()` does NOT strip `CLUTCH_IPC_TOKEN` from the child env (the engine spawn `LT()` does).
- Process Explorer → ClutchEncoder.exe → **Environment tab**: is `CLUTCH_IPC_TOKEN` present in the encoder's env?
- If yes, it's readable by anything that can read that process's env (same-user). Chains with A3's binary-substitution
  (`CLUTCH_EDITOR_FFMPEG`/`FFMPEG_PATH` env selects the ffmpeg binary → a substituted "ffmpeg" inherits the live token).
- CAPTURE: encoder env dump (redact the token value — prove presence, not the secret).

---

## PRIORITY B — carry-over from v1 (still worth capturing in the same pass)

### B1 clutch:// protocol registration (static said: NOT OS-registered, second-instance drops argv)
- `reg query HKCR\clutch /s` and `reg query HKCU\Software\Classes\clutch /s` — handler registered? command line contain `"%1"`?
- With Clutch running, browser-open `clutch://updates?probe=MARKER123` and `clutch://profile/..%2f..%2fMARKER`.
- CAPTURE: exact `shell\open\command`; does the app react to the arg (route change / child proc / file op) or just focus?
  (Round-13 MSIX dim reconfirmed NO protocol extension + NO NSIS reg key statically — this is the live cross-check.)

### B2 all local listeners table (CS2-GSI, OAuth catcher, overlay, backend control IPC)
- `netstat -ano -b` while Clutch runs → every LISTENING socket + owning process; loopback vs 0.0.0.0.
- From a SEPARATE low-priv process / browser tab probe each (benign marker only): the backend control channel
  (can another local process send SET_FPS/audio/mic/path verbs WITHOUT the IPC key? static says loopback+token+DACL
  blocks cross-user — confirm/refute), CS2-GSI (empty-token window), overlay, OAuth catcher `/clutch-auth`.
- CAPTURE: port→process→bind→auth table; any command another local process can land unauthenticated = local LPE/cross-process finding.

### B3 native ClutchBackend.exe
- Path + elevated? Static-RE already done (loopback+CLUTCH_IPC_TOKEN+fail-closed+protected SYSTEM/current-user DACL).
  Dynamic goal = confirm port refuses no-token commands + the socket/pipe DACL denies the low-priv `attacker` user.

### B4 update flow over MITM (confirm CWE-494 refutation dynamically)
- Let the app check updates through the proxy: `/v1/updates/check` → artifact fetch (302 to R2?).
- LAB-ONLY integrity test: tamper one byte of a served manifest/binary via the proxy → confirm client REJECTS it
  (invalid_signature/checksum_mismatch). VM + your own proxy only; never serve a real user.

### B5 just-looking
- Screenshot the invite/login shell (all that's reachable without a code).

---

## What is actually reportable from this pass (ranked)
1. **A1** install-dir writable by lower-priv user + asar-swap executes as victim → **cross-user code-exec / persistence (High).**
2. **A2** native `webPort` WS server accepts cross-origin handshakes with no Origin check → **CSWSH from the web (Medium–High).**
3. **B2** a local port taking privileged/engine commands with no auth, or a LAN (0.0.0.0) bind → local LPE/cross-process.
4. **A3/A5/A4** Electron fuses + encoder token + world-writable auto-run path → **desktop-hardening cluster (Low/Info)**; submittable as one hardening ticket if IG wants it.
5. Everything else = expected/hardening (confirms the static refutations).

Capture raw (Procmon .PML, `netstat` output, `icacls`/`reg` exports, sigcheck, proxy flows, env dumps — tokens/cookies
REDACTED) into `evidence/clutch-dynamic-2026-12-16/` and hand back. Claude triages against the static map and runs
anything real through the 8-gate (independent validator) before any submission draft.
