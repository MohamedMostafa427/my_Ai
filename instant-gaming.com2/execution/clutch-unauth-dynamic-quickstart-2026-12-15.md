# Clutch UNAUTH dynamic test — quickstart (run on a disposable Windows VM)

PRE: snapshot the VM. Install ClutchSetup-1.1.1.exe. Launch Clutch (stop at the invite/login wall — we do NOT need an account).
Grab Sysinternals (Process Explorer, Autoruns, accesschk, Procmon) + have PowerShell. Benign markers only; no destructive verbs.

Everything below writes to C:\clutch-capture\ — zip that folder and hand it back (drop in evidence/clutch-dynamic-2026-12-15/).

## A. One-shot recon capture (paste into an elevated PowerShell)
```powershell
$o="C:\clutch-capture"; mkdir $o -Force | Out-Null
# listening sockets + owning process
netstat -ano | Select-String LISTENING | Out-File $o\netstat.txt
Get-Process Clutch,ClutchBackend,ClutchEncoder -ErrorAction SilentlyContinue |
  Select Id,ProcessName,Path | Out-File $o\procs.txt
# map the ClutchBackend PID -> its listening 127.0.0.1 port
$be=(Get-Process ClutchBackend -ErrorAction SilentlyContinue).Id
Get-NetTCPConnection -State Listen -ErrorAction SilentlyContinue |
  ? {$_.OwningProcess -in @((Get-Process Clutch,ClutchBackend -ErrorAction SilentlyContinue).Id)} |
  Select LocalAddress,LocalPort,OwningProcess | Out-File $o\clutch-listeners.txt
# clutch:// protocol registration (does the command line carry "%1" ?)
reg query HKCR\clutch /s > $o\proto_hkcr.txt 2>&1
reg query "HKCU\Software\Classes\clutch" /s > $o\proto_hkcu.txt 2>&1
# autostart + install location
reg query "HKCU\Software\Microsoft\Windows\CurrentVersion\Run" > $o\run_hkcu.txt 2>&1
schtasks /query /fo LIST /v | Select-String -Context 0,6 clutch > $o\schtasks.txt
# backend command line + ENV (is CLUTCH_IPC_TOKEN on argv? is ALLOW_UNAUTHENTICATED set?)
Get-CimInstance Win32_Process -Filter "Name='ClutchBackend.exe'" |
  Select CommandLine | Format-List * | Out-File $o\backend_cmdline.txt
# named-pipe ACLs (look for Everyone / Users write)  -- needs accesschk.exe in PATH
accesschk.exe -accepteula -q \pipe\ 2>$null | Select-String -Context 0,3 clutch > $o\pipe_acls.txt
```

## B. Interactive probes (oracles)

### B1. clutch:// argv delivery (static said argv is dropped — confirm)
From a browser in the VM, open:  `clutch://updates?probe=MARKER123`
- In Process Explorer, watch Clutch.exe: does it spawn a child / do a file op, or just focus the window?
- ORACLE: window only focuses, no route change / no child = static "argv dropped" holds. Any reaction to MARKER = re-open the lead.

### B2. Control-IPC token gate (the key unauth test)
Read the 127.0.0.1 control port from clutch-listeners.txt (the ClutchBackend / Clutch owner). Then, as a SEPARATE
process (and ideally as a DIFFERENT, lower-priv local user), try to talk to it WITHOUT the token:
```powershell
$port = <PORT_FROM_clutch-listeners.txt>
$c = New-Object Net.Sockets.TcpClient; $c.Connect("127.0.0.1",$port)
$s = $c.GetStream(); $w=New-Object IO.StreamWriter($s); $r=New-Object IO.StreamReader($s)
$w.WriteLine('{"type":"SET_FPS","value":60}'); $w.Flush()      # benign verb, sane value
Start-Sleep 1; if($s.DataAvailable){$r.ReadToEnd()} else {"(no response / closed)"}
$c.Close()
```
- ORACLE: connection refused, closed, or an auth/`unauthorized` error = **fail-closed token gate HOLDS (expected, no finding)**.
  If it ACCEPTS the command without a token (FPS actually changes / an ack returns) = **local unauth control = a real finding** — stop, capture the raw exchange, do NOT send any further/destructive verbs.
- STRONGER case: run the probe as a second, lower-privileged Windows user. If that cross-user connect is accepted =
  cross-user local control = the one genuinely reportable local bug. Capture and stop.

### B3. CS2 GSI loopback (low impact, optional)
If a separate loopback port is bound for game-state, POST a tiny benign JSON to it with no token and see if it triggers a
clip/toast. Same-user local, low severity — note only.

## C. Hand back
Zip C:\clutch-capture\ + any raw probe transcripts into evidence/clutch-dynamic-2026-12-15/ and tell me. I will triage
against the static map (NATIVE-BACKEND-RE.md) and run anything that accepts an unauth/cross-user command through the 8-gate.
Expected result, honestly: B2 refuses (hardened). The only path to a finding is B2/B1 reacting when they shouldn't.
```
