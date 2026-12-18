# OSINT Techniques + recon/attribution posts

> Paraphrased source notes distilled 2026-12-15 from https://3bdo-fathi.github.io (mirror: `knowledge/3bdo-fathi/`). Part of skill `bb-hunt-methodology`; the Floor (`SYSTEM-PROMPT.md §1`) outranks every line here, and `SKILL.md §4` lists the standing overrides. Each `## Bucket summary` ends with the **floor flags** for this file — those items are reference-only. Techniques are leads for hypotheses, never evidence; prove on-target and pass the 8-gate.

Source series: 3bdo-fathi summaries of Michael Bazzell, "Open Source Intelligence Techniques" (6th ed.), plus three standalone recon/attribution posts.
Floor note for the integrator: bug bounty targets an organization's *assets*, never private individuals. People-search / geolocation / family / address material below is reference-only (see floor flags at the end).

## OSINT Techniques: Chapter 1 - Prepare Your Computer
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-1/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-1.md
relevance: reference-only (investigator OpSec; small web-bb-support overlap: WebRTC leak + browser fingerprint awareness for recon hygiene)
### Topics (complete)
- Key takeaways — default browser/host leaks identity; layered isolation (hardware/OS/network/browser); fingerprinting beats cookies; WebRTC bypasses proxies; sock puppets are engineered identities.
- Architectural workflow — 4-layer isolation model: hardware+OS (FDE, macchanger) → network (UFW egress, WireGuard/Tor, DoH) → browser (user.js, containers, CanvasBlocker, uBO) → persona.
- 1. Workstation hardware & host OS hygiene — dedicated machine, no syncing services, FDE (LUKS2), MAC randomization.
- 2. Deep browser hardening & user.js — Firefox/LibreWolf prefs locking WebRTC off, RFP on, WebGL off, 3p-cookie reject, FPI, telemetry off, DoH mode 3.
- 3. Extension architecture & anti-fingerprinting — lean stack (uBO, CanvasBlocker, Multi-Account Containers, UA switcher); too many extensions = unique fingerprint.
- 4. Network layer: multi-hop VPN, Tor, DNS leak remediation — UFW kill-switch for wg0, IP/DNS leak verification.
- 5. Sock puppet engineering & persona lifecycle — non-VoIP SIM, residential IPs, no AI faces, 30-day aging.
- Real-world case — WebRTC STUN leak deanonymised an investigator; hardened profile did not.
- Defensive countermeasures — fingerprint audits (Cover Your Tracks, Browserleaks), fleet-wide WebRTC disable, spotting sock-puppet visitors.
- Cheat-sheet — WebRTC pref, RFP, egress IP check, STUN sniffing, DNS-leak check.
### Techniques, checks & commands
- MAC randomise: `sudo ip link set wlan0 down; sudo macchanger -r wlan0; sudo ip link set wlan0 up; macchanger -s wlan0`.
- Firefox user.js prefs: `media.peerconnection.enabled=false`, `media.peerconnection.use_document_iceservers=false`, `privacy.resistFingerprinting=true`, `privacy.resistFingerprinting.letterboxing=true`, `webgl.disabled=true`, `webgl.enable-webgl2=false`, `network.cookie.cookieBehavior=1`, `privacy.firstparty.isolate=true`, telemetry prefs (`datareporting.healthreport.uploadEnabled`, `toolkit.telemetry.enabled`, `toolkit.telemetry.unified`, `experiments.supported` = false), `network.trr.mode=3` + `network.trr.uri=https://dns.quad9.net/dns-query`.
- UFW kill-switch: default deny in/out, allow lo, `ufw allow out on wg0 to any`, allow handshake `ufw allow out to <vpn-ip> port 51820 proto udp`.
- Leak checks: `curl -s https://ipinfo.io/json | jq '{ip,city,org}'`, `curl -s https://api.ipify.org`, `dig +short whoami.akamai.net @208.67.222.222`, STUN sniff `tshark -i any -f "udp port 3478 or udp port 19302"`.
- Fingerprint vectors named: canvas noise, AudioContext, WebGL vendor string, font enumeration, TLS handshake signature, extension enumeration via `chrome.runtime` resources.
- Persona rules (reference-only for BB): platforms flag VoIP numbers (Telesign/Twilio Lookup) and datacenter ASNs; AI-generated faces detected. For bug bounty, the system uses self-provisioned controlled accounts (tools/mailtm.py) — never personas aimed at real people.
- BB-relevant takeaway: WebRTC in the operator's browser can leak the real egress IP to a target page; also relevant as a *target-side* observable (a page that runs STUN lookups is collecting client IPs).
### Maps to
- `osint-methodology`, `offensive-osint` (opsec sections); `bb-browser-ops` (browser hygiene). No card note (not a web vuln technique).

## OSINT Techniques: Chapter 2 - Linux Investigation VMs
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-2/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-2.md
relevance: reference-only (lab/VM setup; tool list is web-bb-support)
### Topics (complete)
- Key takeaways — VM isolation for hostile content; Buscador history; snapshot trees; NAT/host-only networking; CLI pipelines.
- Architecture — host → type-2 hypervisor → VM (NAT adapter, Debian/Ubuntu base, gold-master snapshot, CLI toolchain) → WireGuard/Tor gateway.
- 1. Hypervisor choice — VirtualBox vs VMware vs KVM/QEMU trade-offs; checklist: clipboard off/host-to-guest, drag-and-drop off, read-only shared folders, random guest MAC.
- 2. Snapshot strategy (Golden Master) — base → patched → gold master → per-case branches → revert after export.
- 3. Automated toolchain provisioning — bash provisioner (apt core utils, pipx tools, amass via go, case dirs).
- 4. Modern distributions — Buscador retired; CSI Linux (case mgmt, Tor gateway); Trace Labs OSINT VM (Kali-based).
- 5. Python env management — pipx per-tool venvs, `pipx upgrade-all`, custom venvs; never `sudo pip install`.
- Real-world case — drive-by exploit contained by VM; pcap via tcpdump; revert.
- Defensive countermeasures — SOP mandating VMs, hypervisor policy hardening, WORM evidence export.
- Cheat-sheet — VBoxManage snapshot, disposable docker, stop cups/avahi, check vboxsf mounts, torify.
### Techniques, checks & commands
- Provisioner packages: `build-essential curl wget git jq ripgrep exiftool whois dnsutils net-tools ffmpeg p7zip-full python3 python3-pip python3-venv pipx golang-go`.
- pipx tools: `yt-dlp`, `sherlock-project`, `holehe`, `h8mail`, `toutatis`, `subfinder` (note: subfinder is really a Go tool — `go install github.com/projectdiscovery/subfinder/v2/cmd/subfinder@latest`); `go install -v github.com/owasp-amass/amass/v4/...@master`.
- `VBoxManage snapshot 'OSINT-VM' take 'CleanBaseline'`; `docker run -it --rm -v $(pwd):/work csilinux/core`; `sudo systemctl stop cups avahi-daemon`; `df -h | grep -i vboxsf`; `sudo torify curl https://check.torproject.org/api/ip`.
- BB relevance: matches Floor §9.1 evidence discipline (capture pcap/HAR before revert; export evidence before rollback). Use a disposable VM/container when opening untrusted downloaded artefacts (documents from target for metadata extraction).
### Maps to
- `osint-methodology` (tooling); `evidence-hygiene`. No card note.

## OSINT Techniques: Chapter 3 - Search Engines
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-3/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-3.md
relevance: osint-recon (directly web-bb-support: dorking for exposed files/staging, Wayback CDX)
### Topics (complete)
- Key takeaways — engines query a crawled inverted index, not the live web; dork operators interrogate server structure; each engine indexes differently; Wayback CDX preserves deleted content; scrapers hit rate limits/CAPTCHA.
- Workflow — seed+scope → dork on Google/Bing/Yandex/DDG → exposed files / subdomains / media / Wayback → synthesis.
- 1. Google dorking matrix — site:, filetype:/ext:, inurl:, allinurl:, intitle:, allintitle:, cache:, related:, AROUND(n).
- 2. High-impact dork categories — A exposed secrets/env files; B open directory listings; C subdomain & staging enumeration.
- 3. Cross-engine analysis — Yandex (face search, lenient de-indexing), Bing (`ip:` operator, Azure blob/SharePoint indexing), DuckDuckGo (unpersonalised, !bangs).
- 4. Wayback CDX API mining — bash miner + sensitive-extension grep.
- Real-world case — dork for .log/.env off-www found qa-internal debug.log with AWS keys, RDS strings, JWT secret.
- Defensive countermeasures — robots.txt is not access control; `X-Robots-Tag: noindex, nofollow`; continuous dork monitoring (Pagodo, Snitch).
- Cheat-sheet — sensitive docs, open dirs, admin portals, CDX one-liner, Yandex/Baidu cross-check.
### Techniques, checks & commands
- Secrets/config dorks: `site:target.com ext:env OR ext:yml OR ext:yaml "DB_PASSWORD"`; `site:target.com inurl:wp-config.php.bak`; `site:target.com ext:log "error" "stack trace" "password"`; `site:target.com ext:sql "INSERT INTO" "users" "password"`.
- Open-dir dorks: `site:target.com intitle:"index of /" "backup"`; `... intitle:"index of /" (id_rsa OR id_rsa.pub OR .ssh)`; `... intitle:"index of /" (.git OR .svn OR .bzr)`; `site:target.com intitle:'index of' (backup | db | sql | private)`.
- Subdomain/staging dorks: `site:*.target.com -site:www.target.com -site:target.com`; `site:target.com inurl:staging OR inurl:dev OR inurl:test OR inurl:beta`; combined winner from the case: `site:target.com -site:www.target.com filetype:log OR filetype:env`.
- Doc/portal dorks: `site:target.com filetype:pdf (confidential | internal | proprietary)`; `site:target.com inurl:(admin | login | portal | dashboard)`; `allintitle:dashboard monitoring` (Grafana/Kibana/cPanel); `allinurl:api v1 users`.
- `related:target.com` → sister/partner domains (seed for estate expansion; verify ownership before treating as in scope).
- Bing `ip:203.0.113.45` → every indexed hostname on that IP (vhost / co-hosted asset discovery; useful once an origin IP is known). Bing also indexes public Azure blob containers and SharePoint/OneDrive shares → `site:blob.core.windows.net "target"`, `site:sharepoint.com "target"`.
- Yandex/Baidu: re-run the same `site:` dorks — documents de-indexed by Google (DMCA) frequently still appear.
- DDG bangs: `!gh <name>`, `!whois <domain>`, `!w <term>`.
- Wayback CDX: `curl -s "http://web.archive.org/cdx/search/cdx?url=*.target.com/*&output=json&collapse=urlkey&fl=original,statuscode,mimetype" | jq -r '.[] | "\(.[0]) [Status: \(.[1])] [Type: \(.[2])]"' | sort -u` then `grep -Ei "\.(pdf|docx|xlsx|env|sql|bak|log|conf|json|txt)"`. Signal: historical config/backup/doc URLs → re-request live (still 200 = live exposure; 404 → try archived copy `web.archive.org/web/<ts>id_/<url>` for content).
- Decision rule: a dork hit is a lead; the finding is the live fetch of the file on an in-scope host. For leaked keys → prove real/reachable, report, never reuse (Floor §1.3).
- Ops: automated dorking hits CAPTCHAs/rate limits — do not try to bypass CAPTCHAs; space queries or use official APIs.
### Maps to
- methodology/cards/recon/external-recon-methodology.md (dorks, Wayback CDX, Bing ip:), methodology/cards/tech/git.md (`.git` index-of dork), methodology/cards/tech/uncovering-cloudflare.md (Bing ip: for co-hosted names), methodology/cards/tech/debug-and-admin-endpoints.md (debug.log exposure); skills `web2-recon`, `info-and-document-disclosure`, `offensive-osint`.

## OSINT Techniques: Chapter 4 - Facebook OSINT
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-4/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-4.md
relevance: reference-only (investigation of private individuals — floor-flagged)
### Topics (complete)
- Key takeaways — numeric UID is permanent vs editable vanity URL; mbasic legacy mobile endpoint is JS-free/scrapable; locked profiles leak via third-party tags, groups, comments; scraping without real sessions triggers checkpoints.
- Workflow — vanity → UID → mbasic (friends/groups/bio) → tagged photos/likes/events → cross-platform dossier.
- 1. Social Graph & UID resolution — OpenGraph `al:android:url`/`al:ios:url` `fb://profile/<UID>`; source tokens `"entity_id":"`, `"userID":"`, `"actorID":"`; `graph.facebook.com/<vanity>/picture?type=large` 302 leaks UID in CDN URL.
- 2. Legacy mobile endpoints (mbasic) — no client JS, HTML tables, `profile.php?id=UID&v=friends|photos|info`, `&mutual=1`.
- 3. Automated profile scraper — requests+BeautifulSoup friend-list paginator with sock-puppet cookies and sleep jitter.
- 4. Triangulating locked profiles — relatives' albums, public group comments, event RSVPs.
- Real-world case — pseudonymous harasser identified via old alumni-page comment + mutual-friend surname cluster.
- Defensive countermeasures — profile lock, disable search-engine linking, "Limit Past Posts".
- Cheat-sheet — entity_id grep, hi-res profile picture, exact-phrase post search, yt-dlp video metadata, mutual_friends browse URL.
### Techniques, checks & commands
- Reference only (people-targeting). Generic, transferable *web* observations: (a) a stable numeric ID is often embedded in deep-link meta tags (`al:*:url`) and JSON blobs even when the UI shows only a handle — same pattern used to harvest object IDs for IDOR testing on *in-scope* apps with controlled accounts; (b) legacy/low-bandwidth front-ends (mbasic-style, `m.`/`lite.` hosts) often skip controls the main SPA enforces — a host-variant to diff for access-control parity on in-scope targets; (c) an unauthenticated image endpoint that 302s to a CDN URL containing an internal ID is an ID-disclosure oracle.
- `yt-dlp --dump-json <public video URL>` → upload timestamp/uploader ID metadata.
### Maps to
- `offensive-osint`, `osint-methodology` (reference). Transferable ideas → methodology/cards/vuln/idor.md (legacy-frontend parity, ID harvest) — not carded (generic, already covered by IDOR doctrine).

## OSINT Techniques: Chapter 5 - Twitter / X OSINT
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-5/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-5.md
relevance: reference-only (mostly individual tracking/geolocation — floor-flagged); small osint-recon use for org monitoring
### Topics (complete)
- Key takeaways — since:/until: temporal filters; geocode: radius search; tweet `source` client attribution; post-API-paywall collection via session scrapers/Nitter/headless.
- Workflow — handle/topic + time window + geo bounds → query → client source/timestamps/media → behavioural dossier.
- 1. Advanced search operators — from:, to:, @, since:/until:, geocode:, filter:media, filter:links, min_retweets:, lang:.
- 2. Geospatial radius triangulation — coordinates + tight radius + time-of-day window.
- 3. Client-source attribution — `source` field (iPhone/Android/TweetDeck/Hootsuite/Buffer/API) reveals device and automation.
- 4. Reconstructing deleted tweets — Wayback/archive.today, engine caches, reply triangulation via to:.
- Real-world case — threat actor located via Android source, activity-hours analysis, old geotags.
- Defensive countermeasures — disable precise location, audit third-party OAuth apps, auto-delete old tweets.
- Cheat-sheet — date framing, replies, geocode, yt-dlp media preservation, image-only filter.
### Techniques, checks & commands
- Org-asset use only (BB-legit): `from:<company_handle> filter:links` and `"<target.com>" filter:links` to surface staging/beta/preview links, status pages, or developer posts announcing new endpoints/features; `"api.<target>.com" OR "staging.<target>.com"` on X search; developer accounts posting screenshots that leak internal hostnames. Treat discovered hosts as leads requiring scope check.
- Time-window syntax: `since:2025-01-01 until:2025-01-31`; hour precision `since:YYYY-MM-DD_HH:MM:SS_UTC`.
- Activity-hours timezone inference (posting histogram) and geocode sweeps are people-tracking → reference only.
- Media preservation: `yt-dlp -o '%(upload_date)s_%(id)s.%(ext)s' <status URL>`.
### Maps to
- `offensive-osint`, `osint-methodology`; methodology/cards/recon/external-recon-methodology.md (social-media leak of hosts — minor). No card note.

## OSINT Techniques: Chapter 6 - Instagram, LinkedIn & Others
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-6/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-6.md
relevance: osint-recon (LinkedIn jobs → tech-stack; employee email format) + reference-only (Instagram lifestyle/badge cloning/spear-phishing — floor-flagged)
### Topics (complete)
- Key takeaways — LinkedIn = org chart + stack + email convention; "who viewed your profile" hazard → X-Ray dorking; Instagram CDN originals; lifestyle fingerprinting; cross-platform username correlation.
- Workflow — company → X-Ray dork → roster → tech stack (jobs/skills) + org chart; employee → Instagram → media/geotags/badges → pretext.
- 1. LinkedIn X-Ray dorking — `site:linkedin.com/in/` dorks by company, role, office, technology; no notification, bypasses view limits, finds former staff.
- 2. Mining job postings for infrastructure intel — `site:linkedin.com/jobs/` dorks; postings leak OS versions, EDR/SIEM, cloud/IaC/secret-store products.
- 3. Instagram media & metadata exfiltration — Toutatis (`toutatis -u <user> -s <sessionid>`) for public email/phone; strip CDN resize tokens (`s1080x1080`, `p720x720`) for originals.
- 4. Badge analysis & visual credential harvesting — badge templates/RFID type, screens/whiteboards in photos, key decoding (physical red team).
- Real-world case — red team used LinkedIn hiring signals (CyberArk, Pulse Secure) + director travel post to spear-phish a junior admin.
- Defensive countermeasures — security review of job postings, clean-desk/badge photo policy, monitor fake executive profiles.
- Cheat-sheet — LinkedIn staff dork, crosslinked email generation, Toutatis, TikTok `"uniqueId"` grep, Instagram location-tag dork.
### Techniques, checks & commands
- Tech-stack fingerprint from job ads (BB-legit, passive): `site:linkedin.com/jobs/ "Target Corporation" ("Active Directory" OR "AWS" OR "Jenkins" OR "Fortinet")`; also profile skills: `site:linkedin.com/in/ "Target Corporation" ("Kubernetes" OR "Okta" OR "CrowdStrike" OR "Palo Alto")`. Output = expected products (SSO IdP, VPN appliance, CI, cloud) → seeds which tech cards/triggers to look for on in-scope hosts (e.g. Okta tenant `<org>.okta.com`, Jenkins host names). A job ad is a hypothesis source, never evidence.
- Email-format inference: `crosslinked -f '{first}.{last}@targetcorp.com' 'Target Corp'` → for BB only to recognise the convention when crafting *own-account* tests (e.g. SSO domain-based routing, self-registration domain allowlists); never mass-email or target staff.
- Photos of screens/whiteboards leaking internal URLs/hostnames → passive host leads (scope-check first).
- Floor flags: spear-phishing pretext, Instagram personal mapping, badge cloning (Proxmark3/Flipper Zero), key decoding — reference only.
### Maps to
- methodology/cards/recon/external-recon-methodology.md (job-ad stack fingerprint); skills `offensive-osint`, `osint-methodology` (identity-fabric mapping), `okta-attack`, `enterprise-vpn-attack` (products named in ads).

## OSINT Techniques: Chapter 7 - Online Communities
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-7/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-7.md
relevance: osint-recon (code/config leaks in communities, paste dorks) + reference-only (de-anonymising pseudonyms — floor-flagged)
### Topics (complete)
- Key takeaways — Pushshift/PullPush retain deleted Reddit content; Discord snowflake/guild metadata; Telegram MTProto scraping & forward headers; darknet forum monitoring.
- Workflow — pseudonym/keyword → Reddit/Discord/Telegram/darknet → extraction → cross-platform correlation → dossier.
- 1. Reddit OSINT & deleted-comment recovery — PullPush submission/comment search by author or keyword (e.g. corporate domain); subreddit affiliation; tech-help posts leak company internals.
- 2. Discord recon & snowflake forensics — `(id >> 22) + 1420070400000` → creation time; developer mode to copy IDs; avatar/username history trackers; bot stat commands.
- 3. Telegram scraping & forward tracing — Telethon `iter_messages` to CSV; `forward_from` header leaks origin channel/handle.
- 4. Dark web & breach-forum monitoring — Whonix/Tails, `javascript.enabled=false`, handle reuse, crypto-address pivoting.
- Real-world case — Telegram forward → deleted Reddit post → GitHub dotfiles `.gitconfig` with corporate email identified an insider.
- Defensive countermeasures — dark-web credential sweeps, developer snippet hygiene, Telegram brand monitoring.
- Cheat-sheet — Reddit `submitted.json`, telepathy export, pastebin dork, discord-chat-exporter-cli, forum member dork.
### Techniques, checks & commands
- Org leak sweep (BB-legit, passive): `curl -s "https://api.pullpush.io/reddit/search/comment/?q=target-enterprise.com&size=50" | jq -r '.data[] | "[Author: \(.author)] [Body: \(.body)]"'` — look for code snippets, internal hostnames, stack traces, config fragments posted by staff asking for help (r/sysadmin, r/devops, framework subs). Same idea on StackOverflow/Discord dev servers.
- Paste dork: `site:pastebin.com "target_domain.com" "password"` (plus PSBDMP already in database-leaks card).
- Dotfiles/gitconfig: public repos of staff often carry `.gitconfig` with corporate email → ties a personal GitHub account to the org → widen GitHub secret search to those accounts (github-leaked-secrets card already covers "developers' personal repos").
- Snowflake-ID decoding: `ts_ms = (id >> 22) + EPOCH` (Discord epoch 1420070400000; Twitter 1288834974657); low 22 bits = worker/process/sequence. Transfer to web BB: an app using snowflake IDs leaks object creation time, and IDs minted close to a known moment occupy a small, predictable range.
- Telegram forward-header and darknet handle reuse = actor de-anonymisation → reference only.
- Tools named: PullPush API, Reddit `/user/<u>/submitted.json`, Telethon, telepathy (`telepathy --target <ch> --export csv`), DiscordChatExporter (`discord-chat-exporter-cli export -t <TOKEN> -c <CHANNEL_ID>`), Discord.id, DiscordHistory.
### Maps to
- methodology/cards/recon/github-leaked-secrets.md (staff dotfiles), methodology/cards/recon/database-leaks.md (paste/breach-forum monitoring), methodology/cards/vuln/uuid-insecurities.md (snowflake timestamp IDs), methodology/cards/recon/external-recon-methodology.md (community leak sweep).

## OSINT Techniques: Chapter 8 - Email Addresses
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-8/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-8.md
relevance: osint-recon (MX/SPF/DMARC triage, email-format discovery; enumeration-oracle concept) + reference-only (de-anonymising individuals, breach password pivots — floor-flagged)
### Topics (complete)
- Key takeaways — SMTP RCPT TO mailbox verification; Gravatar = md5(lowercased email); Holehe uses registration/reset hints across 120+ sites; breach DB correlation.
- Workflow — MX → SMTP handshake → (validated) Gravatar → Holehe → breach query → password pivot → dossier; catch-all → permutations.
- 1. Direct SMTP verification — `dig +short mx`, `nc mx 25`, HELO/MAIL FROM/RCPT TO; 250 2.1.5 = exists, 550 5.1.1 = unknown; catch-all detection with a random local-part.
- 2. Gravatar MD5 exploitation — hash lowercased email, `gravatar.com/<md5>.json` profile (names, sites, wallets, city, photo).
- 3. Holehe registration discovery — `holehe <email>`; silent on most platforms.
- 4. Breach DB pivoting & password intelligence — DeHashed/LeakCheck/HIBP; pivot on a unique reused password to other identities.
- Real-world case — phishing Gmail → Holehe → Chess.com handle → GitHub commit log real name/university email.
- Defensive countermeasures — email aliasing, password managers, Gravatar audit.
- Cheat-sheet — holehe, ghunt, swaks, HIBP v3 API, `dig MX` + `dig TXT`.
### Techniques, checks & commands
- Mail-domain triage (BB-legit, passive DNS): `dig +short domain.com MX && dig +short domain.com TXT` → mail gateway vendor, SPF includes (reveal SaaS vendors/IP ranges authorised to send = estate/third-party map), DMARC policy (`_dmarc.domain.com` TXT; p=none → spoofable, but email-spoofing is usually out of scope/informative in BB programs — check policy before reporting).
- SMTP RCPT TO / `swaks --to x@domain --from test@org --server mx` mailbox verification: infra activity against the mail server — only if the mail host is explicitly in scope; catch-all check first (random local-part returning 250 = inconclusive). Reference for BB.
- Gravatar: `echo -n "a@b.com" | tr '[:upper:]' '[:lower:]' | md5sum` → `https://www.gravatar.com/<md5>.json`. Web-BB transfer: if an in-scope app renders other users' Gravatar URLs (`gravatar.com/avatar/<md5>`) next to their content, each URL is an unsalted hash of that user's email → offline confirmation of a guessed email (email-disclosure finding, low; prove with your controlled B account only).
- Holehe = a catalogue of other sites' registration/reset presence oracles. On an in-scope target the same oracle (signup/reset says "already registered") is the username-enumeration finding already in registration-vulnerabilities card.
- Breach DB password pivot, ghunt (Google account dump), HIBP per-person lookups → people-investigation; reference only. Breach creds are never reused (Floor §1.3).
### Maps to
- methodology/cards/vuln/registration-vulnerabilities.md (enumeration oracle — already covered), methodology/cards/recon/database-leaks.md (breach search — covered), methodology/cards/recon/external-recon-methodology.md (MX/SPF/DMARC estate map), methodology/cards/vuln/sensitive-information-exfiltration.md (Gravatar hash = email disclosure); skill `email-injection` (SPF/DMARC context).

## OSINT Techniques: Chapter 9 - Usernames
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-9/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-9.md
relevance: reference-only (tracking individuals across platforms — floor-flagged); the response-verification idea is web-bb-support
### Topics (complete)
- Key takeaways — rare handles correlate; status code alone is insufficient (SPA soft-200); WhatsMyName schema (600+ sites); permutation engine; temporal clustering of registration dates.
- Workflow — seed → permutations → async probing → false-positive pruning (200 AND error token absent) → avatar/bio clustering.
- 1. WhatsMyName standard — JSON entry fields `uri_check`, `e_code`, `m_code`, `m_string`/`e_string`, `category`.
- 2. CLI toolchains — Sherlock (`--timeout`, `--print-found`, `--csv`, `--folder-output`), Maigret (`--all-sites`, `-a`, `--pdf`, `--html`, recursive extraction).
- 3. Username permutation generator — first/last/initial combos × year suffixes.
- 4. Cross-platform avatar & bio clustering — SHA-256/pHash of avatars, bio text reuse, friend-graph overlap.
- Real-world case — handle reuse across GitHub/SoundCloud/motorcycle forum; reflection in a photo + birthday + voter rolls located a person.
- Defensive countermeasures — compartmentalise handles; audit own footprint with Sherlock.
- Cheat-sheet — sherlock, maigret, whatsmyname.py, GitHub public events email grep, Keybase lookup API.
### Techniques, checks & commands
- Soft-404 discipline (transferable to web fuzzing/content discovery): SPAs return 200 + generic index.html for missing resources — a hit requires status match AND absence of the not-found token (or body-length/hash differing from a known-missing baseline). Same rule applies to ffuf/dirsearch on SPA targets (`-fs`/`-fr`/auto-calibration).
- Org-asset use: `curl -s https://api.github.com/users/<org-dev>/events/public | grep email` exposes commit author emails → link personal dev accounts to the org for secret-scanning scope (github-leaked-secrets card covers employee repos; author-email linkage is the pivot). Keybase `https://keybase.io/_/api/1.0/user/lookup.json?usernames=<u>` → linked GitHub/Twitter proofs.
- Username permutations of staff, avatar pHash clustering, voter-roll matching → people-tracking; reference only.
### Maps to
- methodology/cards/recon/fuzzing.md (soft-200 validation), methodology/cards/recon/github-leaked-secrets.md (dev-account linkage); skills `offensive-osint`, `web-fuzzing`.

## OSINT Techniques: Chapter 10 - People Search Engines
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-10/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-10.md
relevance: reference-only (private-individual investigation — floor-flagged)
### Topics (complete)
- Key takeaways — data brokers merge public records + marketing lists; government records are primary truth; family/associate mapping; address timelines; CCPA/GDPR removal rights.
- Workflow — name+locality → aggregators (address history, phones, relatives) → county assessor / voter rolls / court dockets → fused dossier.
- 1. People search engines — TruePeopleSearch, FastPeopleSearch, Radaris, VoterRecords.com, SearchBug (LIDB carrier).
- 2. County property assessor & deed databases — parcel ID, true owners/trusts, mortgage filings, floorplans.
- 3. Voter registration mining — full DOB, party, registration date.
- 4. Opt-out protocols — manual broker removal, DeleteMe/Incogni/Kanary recurring removal.
- Real-world case — fugitive located via mother's deed transfer to an LLC + Secretary of State registry.
- Defensive countermeasures — buy property via trusts/LLCs, periodic opt-out, address-confidentiality programs.
- Cheat-sheet — broker site: dorks, voterrecords, FamilySearch SSDI, IntelTechniques opt-out workbook.
### Techniques, checks & commands
- Entire chapter targets private individuals → not for bug bounty. Only organisation-level transfer: state Secretary-of-State / company registries reveal registered agents, subsidiaries and newly formed entities owned by the target company → acquisition/subsidiary seeds for estate mapping (already covered in external-recon card via OpenCorporates/Companies House). Scope still decided by the program, not by ownership.
- Defensive value for the operator: opt-out workbook (inteltechniques.com/data/workbook.pdf), DeleteMe/Incogni/Kanary.
### Maps to
- `osint-methodology` (reference). No card note.

## OSINT Techniques: Chapter 11 - Telephone Numbers
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-11/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-11.md
relevance: reference-only (identifying people behind phone numbers — floor-flagged); minor web-bb-support (phone parsing, contact-discovery oracle)
### Topics (complete)
- Key takeaways — E.164 normalisation; HLR lookups (live/ported/MCC-MNC); VoIP vs mobile discrimination; CNAM/LIDB subscriber name; crowdsourced reverse directories (Truecaller, Eyecon, Sync.ME).
- Workflow — normalise → HLR/LRN → carrier/line type; CNAM + crowdsourced lookup → name; messaging address-book sync → avatar/bio.
- 1. E.164 & carrier identification — python `phonenumbers` (parse, is_valid_number, format E164, geocoder, carrier).
- 2. HLR lookups & VoIP detection — Twilio Lookup `?Type=carrier&Type=caller-name`.
- 3. PhoneInfoga — format/ITU validation, carrier/line type, dorks against directories/ads/pastes.
- 4. Messaging address-book syncing — add number to burner contacts, refresh WhatsApp/Telegram/Signal.
- Real-world case — CEO-impersonation SMS traced to VoIP (Bandwidth.com) + WhatsApp avatar + Yandex reverse image.
- Defensive countermeasures — carrier port-freeze PIN vs SIM swap, avoid SMS 2FA, Truecaller unlisting.
- Cheat-sheet — phoneinfoga, Twilio lookup, sync.me/truecaller, NANPA NPA-NXX, whitepages dork.
### Techniques, checks & commands
- Reference only. Web-BB transfers: (a) contact-discovery/address-book sync endpoints are presence oracles — already captured in registration-vulnerabilities card (WhatsApp mass lookup); (b) `phonenumbers` library is handy for normalising phone inputs when testing phone-field validation on in-scope apps (E.164 vs national formats, leading zeros, `+` handling) → see `phone-number-injection` skill.
- Install note: the post's `curl ... | bash` installer for PhoneInfoga = executing a remote script; prefer a pinned release binary.
- `phoneinfoga scan -n +<E164>`; Twilio Lookup `curl "https://lookups.twilio.com/v1/PhoneNumbers/<NUM>?Type=carrier&Type=caller-name" -u SID:token`.
### Maps to
- `phone-number-injection`, `osint-methodology` (reference). No card note.

## OSINT Techniques: Chapter 12 - Online Maps & GEOINT
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-12/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-12.md
relevance: reference-only (geolocation/chronolocation of media — people/places; floor-flagged when aimed at individuals)
### Topics (complete)
- Key takeaways — GEOINT pyramid (broad → medium → micro anchors); SunCalc chronolocation from shadows; satellite imagery is composite/dated → cross-provider; Overpass Turbo spatial queries over OSM.
- Workflow — extract anchors + shadow → SunCalc date/time window → Overpass candidates → Google Earth history / Street View / Mapillary confirmation.
- 1. Solar chronolocation — find north, measure shadow azimuth, altitude = arctan(height/shadow length), match in suncalc.org.
- 2. Multi-provider satellite platforms — Google Earth Pro (history slider), Sentinel Hub EO Browser (10 m, 2–5 day refresh), Bing Aerial (oblique Bird's Eye), Mapillary/KartaView (ground level).
- 3. Overpass Turbo OSM dorking — Overpass QL `[out:json][timeout:25]; node[...]; way[...]; out body;` and `around:<m>,lat,lon` radius filters.
- 4. Ground-level artefact triangulation — utility pole styles, road marking colours, driving side, vegetation biomes.
- Real-world case — hostage video located via transformer design, shadow azimuth/length, Overpass candidates, new roof in historical imagery.
- Defensive countermeasures — strip EXIF GPS (`Exif.GPSInfo.GPSLatitude`), avoid distinctive window views, Street View blurring.
- Cheat-sheet — SunCalc, Sentinel Hub, Google Earth Pro history, Overpass `node['amenity'='place_of_worship'](around:2000,lat,lon)`, Mapillary/KartaView.
### Techniques, checks & commands
- Reference only (not a bug-bounty activity). The one BB transfer is defensive-side: user-uploaded photos re-served with GPS EXIF intact are a privacy finding on an in-scope app (see Ch13 / file-upload cardnote).
### Maps to
- `osint-methodology` (image/video forensics, chronolocation). No card note.

## OSINT Techniques: Chapter 13 - Documents & Metadata
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-13/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-13.md
relevance: web-bb-support / osint-recon (document harvest → internal usernames, paths, software versions; redaction failures; EXIF leaks)
### Topics (complete)
- Key takeaways — documents embed authors, login handles, UNC paths, GUIDs, versions; ExifTool is the standard; black-box redaction leaves text intact; PDF object streams hold JS, incremental revisions, deleted text.
- Workflow — dork for public docs → FOCA/Metagoofil harvest → ExifTool → usernames/paths/software map; pdfid/pdf-parser → redaction audit + revision recovery → internal attack-surface profile.
- 1. ExifTool deep extraction — `exiftool -a -u -g1 -s`; tags: PDF Creator, PDF Producer, XMP CreatorTool, XMP-xmpMM DocumentID, System FileModifyDate; batch CSV.
- 2. Office Open XML dissection — docx/xlsx are ZIPs; docProps/core.xml (creator, lastModifiedBy, revision) and app.xml (TotalEditingTime, Company).
- 3. PDF object-stream forensics — incremental updates append revisions; `pdfid` counts (/JS, /JavaScript, /AA, /OpenAction, /AcroForm, /ObjStm, /Encrypt, xref/trailer counts >1 = revisions); `pdf-parser --search`, `--object N --raw --filter`.
- 4. Flawed redaction exploit — overlay rectangle over live text; `pdftotext -layout` recovers it.
- Real-world case — whistleblower PDF: Producer string, embedded thumbnail (obj 18) showing a logged-in mailbox, overlay-redacted project code recovered.
- Defensive countermeasures — real redaction (Acrobat Sanitize/Apply Redactions), CI `exiftool -all= -overwrite_original` before publishing, rasterise (`pdftoppm -png` → `img2pdf`).
- Cheat-sheet — exiftool dump, `pdfdetach -list/-saveall`, FOCA, `unzip -p x.docx docProps/core.xml | xmllint --format -`, `exiftool -all=`.
### Techniques, checks & commands
- Harvest (passive, rides recon exception): dork `site:target.com filetype:pdf|docx|xlsx|pptx` (+ Wayback CDX extension filter from Ch3) → download into its own evidence dir → `exiftool -csv -r -Author -Creator -Producer -CreateDate -ModifyDate -LastModifiedBy -Company ./docs/ > metadata_report.csv`. Tools: FOCA (`foca --domain target.com --extensions pdf,docx,xlsx` as shown in post; FOCA is a Windows GUI in practice), Metagoofil.
- What to extract → how it is used in BB: author/LastModifiedBy → username convention (AD sAMAccountName style) for spotting SSO/IdP login formats; UNC/file paths (`\\corp-fs01\...`) → internal hostnames/naming; Producer/Creator/CreatorTool → software + exact version (e.g. an app's own report generator → tech/CVE triggers); Company → legal entity/subsidiary seed.
- Office XML: `unzip target.docx -d out/`; check `docProps/core.xml`, `docProps/app.xml`, also `word/_rels`/`customXml` for template paths pointing to internal SharePoint/UNC hosts.
- PDF: `pdfid file.pdf` (xref/trailer/startxref > 1 → incremental revisions exist; /JS or /OpenAction → embedded script); `pdf-parser --search "CONFIDENTIAL" f.pdf`; `pdf-parser --object 12 --raw --filter f.pdf`; `pdfdetach -list f.pdf && pdfdetach -saveall f.pdf` (embedded attachments); embedded thumbnails can show content different from the page.
- Redaction test: `pdftotext -layout f.pdf out.txt` then grep for the blacked-out passage. Web-BB transfer: in-scope apps that offer "redacted"/"masked" exports or shared PDFs (statements, invoices, reports shown to lower-privilege roles) — generate one as controlled A, run pdftotext/pdf-parser; text under an overlay or in a prior revision = information disclosure across roles.
- EXIF on uploads (web-BB): upload your own image carrying GPS/device tags as A, fetch the served copy as B/logged-out, `exiftool -a -u -g1 served.jpg` → GPS/Make/Model/Serial still present = metadata not stripped (privacy finding, usually Low; check program policy). Floor: only your own test image.
- Handling: open untrusted downloaded docs in a sandbox/VM (Ch2); `-I` for any python parsers.
### Maps to
- methodology/cards/recon/external-recon-methodology.md (document-metadata harvest step), methodology/cards/vuln/file-upload.md (EXIF not stripped), methodology/cards/vuln/pdf-injection.md (pdfid/pdf-parser already used there), methodology/cards/vuln/server-side-xss-dynamic-pdf.md (Producer fingerprint — already covered); skill `info-and-document-disclosure`, `pdf-injection`.

## OSINT Techniques: Chapter 14 - Photographs & Reverse Image Search
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-14/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-14.md
relevance: reference-only (facial recognition / identifying people — floor-flagged); EXIF part is web-bb-support
### Topics (complete)
- Key takeaways — engine hierarchy (Google Lens products/landmarks, Yandex faces, Bing stock, TinEye pHash history); biometric face engines; EXIF GPS + lens serials; Error Level Analysis for tampering.
- Workflow — ExifTool audit → ELA/provenance → multi-engine reverse search + face engines → attribution.
- 1. Reverse image engine comparison — Yandex, Google Lens, TinEye, Bing Visual Search by use case.
- 2. Biometric facial recognition (PimEyes, FaceCheck.id) — detect/align/embed/cosine search; false-positive caution; queries may be logged.
- 3. GPS extraction via ExifTool — `exiftool -c "%.6f" -GPSPosition -CreateDate -Model`; bash to open coordinates in maps.
- 4. Error Level Analysis — resave at 95% JPEG and diff; spliced regions glow.
- Real-world case — scam "CEO" headshot matched by PimEyes to a hired actor.
- Defensive countermeasures — face-engine opt-outs, strip EXIF before upload, avoid macro portraits.
- Cheat-sheet — exiftool GPS, pimeyes/search4faces, Yandex images, TinEye, fotoforensics ELA.
### Techniques, checks & commands
- Facial recognition of people → reference only, never in BB.
- Web-BB transfer: `exiftool -c "%.6f" -GPSPosition -Make -Model -SerialNumber served.jpg` on images an in-scope app re-serves after upload (controlled-account test image only) → metadata-not-stripped check (see Ch13 cardnote).
- Org-asset use: TinEye/Google Lens on a target's own logo/favicon/screenshots can surface forgotten marketing/staging sites reusing the same asset (complements favicon-hash pivot already in external-recon card) — lead only, verify ownership.
- ELA (fotoforensics.com, Forensically) → media authenticity; not BB.
### Maps to
- methodology/cards/vuln/file-upload.md (EXIF strip check); `osint-methodology` (image forensics). No separate card note.

## OSINT Techniques: Chapter 15 - Video Analysis & Forensics
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-15/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-15.md
relevance: reference-only (media forensics)
### Topics (complete)
- Key takeaways — MP4 container atoms (`moov` metadata, `mdat` frames); FFmpeg scene-change keyframes; yt-dlp metadata (exact UTC timestamp, uploader ID); ENF chronolocation (50/60 Hz hum).
- Workflow — yt-dlp stream + JSON → FFmpeg keyframes + audio demux → reverse image / spectrogram / ENF → verified time/place/authenticity.
- 1. yt-dlp stream mining — `--dump-json` + jq fields (id, title, uploader, uploader_id, upload_date, timestamp, fps, resolution); `-f "bestvideo+bestaudio/best" --merge-output-format mkv`.
- 2. FFmpeg scene-change extraction — `-vf "select='gt(scene,0.3)',showinfo" -vsync vfr -frame_pts 1 keyframes/scene_%04d.png`.
- 3. Acoustic blast-distance — demux `ffmpeg -i v.mp4 -vn -acodec pcm_s16le -ar 44100 a.wav`; distance = Δt × 343 m/s.
- 4. ENF chronolocation — bandpass hum, cross-correlate with grid frequency logs; 50 Hz vs 60 Hz region test.
- Real-world case — "Frankfurt chemical leak" video was 2017 Texas footage (Yandex keyframe match, 60 Hz hum).
- Defensive countermeasures — re-encode to purge atoms (`ffmpeg -i in.mp4 -c:v libx264 -crf 23 -an out.mp4`), notch 50/60 Hz + harmonics, blur clocks/contrails.
- Cheat-sheet — keyframes `select=gt(scene\,0.4)`, yt-dlp jq, ENF bandpass `-af 'bandpass=f=50:width_type=h:w=2'`, `atomicparsley input.mp4 -t`, subtitle telemetry `ffmpeg -i input.mp4 -map 0:s:0 telemetry.srt`.
### Techniques, checks & commands
- Reference only. Marginal web-BB transfer: videos an in-scope app transcodes/re-serves may keep source container metadata (device model, GPS in `©xyz`/subtitle telemetry) — check with `ffprobe -show_format -show_streams` / `atomicparsley -t` on your own uploaded test video (same class as EXIF-not-stripped). FFmpeg-backed upload pipelines are also an SSRF/LFI surface (HLS playlist tricks) — covered by `file-upload`/`ssrf` skills, not by this post.
### Maps to
- `osint-methodology` (video forensics, chronolocation). No card note.

## OSINT Techniques: Chapter 16 - Domain Names & DNS
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-16/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-16.md
relevance: osint-recon / web-bb-core recon (estate mapping)
### Topics (complete)
- Key takeaways — historical WHOIS (pre-2018) still names registrants; DNS records leak SaaS dependencies and mail auth; CT logs reveal new subdomains within seconds of issuance; passive aggregators avoid touching target NS.
- Workflow — apex → historical WHOIS → dig (A/MX/TXT/SOA, SPF, MX vendor) → crt.sh + subfinder/amass → httpx live probe → attack-surface map.
- 1. Authoritative DNS parsing via dig — `ANY +noall +answer`, `NS +short`, `MX +short`, TXT verification tokens → SaaS inventory.
- 2. CT log mining via crt.sh — JSON API, strip wildcards; high-value names (vpn, jenkins-staging, grafana, dev-api-v2).
- 3. Automated subdomain pipeline — `subfinder -all` → `httpx -status-code -title -tech-detect -follow-redirects`.
- 4. DNS zone transfer (AXFR) testing — loop `dig axfr @ns domain` over every NS.
- Real-world case — CT log → dev-payments-gateway on bare AWS EIP (bypassing Cloudflare WAF) → Django DEBUG=True leaked env vars incl. AWS keys.
- Defensive countermeasures — `allow-transfer { none; };`, CT monitoring (Certstream, Cloudflare CT monitoring), dangling CNAME clean-up vs subdomain takeover.
- Cheat-sheet — `whois -h whois.iana.org`, crt.sh jq, `dig +nocmd ANY +multiline +noall +answer`, sublist3r, SecurityTrails/viewdns reverse IP.
### Techniques, checks & commands
- TXT/SPF SaaS inventory: `dig target-corp.com TXT +short` → tokens like `google-site-verification=`, `atlassian-domain-verification=`, `docusign=`, `adobe-id-verification=` (also common: `MS=`, `facebook-domain-verification=`, `apple-domain-verification=`, `stripe-verification=`); SPF `include:` (`_spf.google.com`, `servers.mcsv.net`, `mailgun.org`) and `ip4:` blocks. Use: each verified SaaS = a tenant to look for (e.g. Atlassian → `<org>.atlassian.net` public Jira/Confluence/Service Desk signup; Google Workspace → SSO flows), `ip4:` ranges = owned netblocks to cross-check against scope.
- CT: `curl -s "https://crt.sh/?q=%25.${D}&output=json" | jq -r '.[].name_value' | sed 's/\*\.//g' | sort -u`. Live CT watch: Certstream → catch staging hosts the day they get certs (fresh, often unhardened).
- Pipeline: `subfinder -d D -silent -all -o subs.txt` → `httpx -l subs.txt -silent -status-code -title -tech-detect -follow-redirects -o live.txt`. Triage by title/tech: VPN appliance banners, Confluence, 401 API gateways, 403 hosts (→ 403-bypass card).
- WAF/CDN bypass decision rule: for every CT-found host, resolve and check whether the IP is inside the CDN's ranges; a staging/dev host resolving to a raw cloud IP is outside the WAF → test there first (scope permitting) — mirrors uncovering-cloudflare card.
- AXFR: `for ns in $(dig D NS +short); do dig axfr @$ns D; done` — full zone dump = finding (often in-scope only if the NS is the target's own).
- WHOIS: `whois -h whois.iana.org D`; historical WHOIS (DomainTools/WhoisXML) → registrant email/org → reverse-WHOIS pivot (already in external-recon card). Registrant personal data = PII; use only the org pivot.
- Reverse-IP (SecurityTrails, viewdns) → co-hosted vhosts.
### Maps to
- methodology/cards/recon/external-recon-methodology.md, methodology/cards/tech/uncovering-cloudflare.md, methodology/cards/vuln/domain-subdomain-takeover.md, methodology/cards/tech/django.md (DEBUG leak), methodology/cards/vuln/403-and-401-bypasses.md; skills `web2-recon`, `subdomain`, `enterprise-vpn-attack`.

## OSINT Techniques: Chapter 17 - IP Addresses & Networks
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-17/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-17.md
relevance: osint-recon / web-bb-support (ASN → netblocks, passive scan data, origin-IP discovery behind CDN)
### Topics (complete)
- Key takeaways — ASNs expose allocated CIDRs; BGP tables show upstreams/multi-homing; Shodan/Censys give ports/banners/certs passively; JARM (10 crafted ClientHellos → 62-hex hash) fingerprints TLS stacks incl. C2 frameworks.
- Workflow — domain/IP → A/AAAA → ASN/BGP → CIDR → Shodan/Censys → JARM → pivot → infrastructure dossier.
- 1. BGP & ASN interrogation — `whois -h whois.cymru.com "<ip>"`; bgp.he.net/AS<n> (originated prefixes, peers/upstreams, IXPs).
- 2. Passive recon via Shodan CLI — `shodan init`, `shodan search "net:<cidr>" --fields ip_str,port,org,hostnames`, `org:'X' product:'Apache httpd' port:8080`; filters `net:`, `ssl.cert.subject.CN:`, `vuln:`, `has_screenshot:true`.
- 3. JARM fingerprinting — `python3 jarm.py <ip> -p 443`; Shodan `ssl.jarm:<hash>` to cluster servers sharing a TLS stack (C2 hunting).
- 4. Origin-IP discovery behind Cloudflare/reverse proxies — historical A records (SecurityTrails, ViewDNS); cert serial pivot in Censys `services.tls.certificates.leaf_data.serial_number: "<serial>"`.
- Real-world case — ransomware C2: hardcoded IP → JARM → 14 sibling servers → internal SSH banner → seizure.
- Defensive countermeasures — origin allowlist to CDN ranges only; scrub `Received:` headers on app mail; non-default cipher order to perturb JARM.
- Cheat-sheet — `whois -h whois.radb.net <ip>`, `shodan host <ip>`, ipinfo JSON (datacenter vs residential), `mtr --report --report-cycles=10`, `dig +short -x <ip>` PTR.
### Techniques, checks & commands
- Netblock seeding: `whois -h whois.cymru.com " -v <ip>"` / `whois -h whois.radb.net <ip>` → ASN; bgp.he.net prefixes → `shodan search "net:<cidr>" --fields ip_str,port,org,hostnames` (passive, no packets to target). Only treat netblocks as in-scope if the program lists them / the assets are clearly the org's own (not shared hosting/CDN).
- Origin hunt queries (add to CDN-bypass toolkit): Shodan `ssl.cert.subject.CN:"target.com"`; Censys `services.tls.certificates.leaf_data.serial_number: "<serial>"` (take serial from `openssl s_client -connect target.com:443 -servername target.com </dev/null | openssl x509 -noout -serial`); candidate IP whose ASN is NOT the CDN's (cymru lookup) → validate with `curl -sk --resolve target.com:443:<ip> https://target.com/`.
- JARM for estate correlation (not C2): compute JARM of the known origin; Shodan `ssl.jarm:<hash>` restricted with `org:`/`net:` finds sibling origins with the same TLS stack — weak alone (default stacks collide widely), use only combined with cert/title match.
- PTR: `dig +short -x <ip>` across owned netblocks → internal hostname conventions (`ip-10-...`, `prod-db-01.corp...`).
- `vuln:"CVE-..."` filter requires a paid Shodan plan; treat as lead, prove version on the live host.
- `Received:` header in app-sent mail (reset/verification emails to your controlled account) can leak origin/internal IP — already noted in uncovering-cloudflare card.
### Maps to
- methodology/cards/tech/uncovering-cloudflare.md (cert-serial / CN queries, ASN check), methodology/cards/recon/external-recon-methodology.md (ASN/netblock, PTR), methodology/cards/recon/reconnaissance-and-threat-intelligence-apis.md (Shodan/Censys/IPinfo); skill `web2-recon`.

## OSINT Techniques: Chapter 18 - Government & Corporate Records
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-18/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-18.md
relevance: osint-recon (subsidiary/acquisition discovery for estate mapping); officer/director profiling and court dockets on individuals = reference-only
### Topics (complete)
- Key takeaways — shell companies still need agents/annual reports/officers; OpenCorporates (200M+ companies, 140 jurisdictions); SEC EDGAR forms (10-K, 10-Q, 8-K incl. cyber incidents, Form 4); bills of lading (ImportYeti, Panjiva); court dockets (PACER, CourtListener/RECAP).
- Workflow — company → OpenCorporates (agent, officers) → EDGAR (Exhibit 21 subsidiaries, execs) → ImportYeti (suppliers) → CourtListener (exhibits) → corporate dossier.
- 1. OpenCorporates API — `api.opencorporates.com/v0.4/companies/search?q=...&format=json` → name, jurisdiction_code, incorporation_date, current_status, opencorporates_url; formation date, registered agent, nominee directors.
- 2. SEC EDGAR mining — form meanings (10-K, 10-Q, 8-K, Form 4, DEF 14A); Exhibit 21 = authoritative subsidiary list.
- 3. Maritime bills of lading — suppliers, HS codes, seasonality.
- 4. Court dockets — RECAP/CourtListener free dockets; exhibits include contracts and warrant affidavits.
- Real-world case — sanctions-evasion network traced via registry + ImportYeti + bankruptcy docket.
- Defensive countermeasures — nominee services/statutory trusts, CBP manifest confidentiality (19 CFR 103.31), sealing exhibits.
- Cheat-sheet — EDGAR company search, OpenCorporates, UK Companies House, ICIJ Offshore Leaks, UCC lien filings.
### Techniques, checks & commands
- Estate expansion (BB-legit, desk-only): pull the latest 10-K → Exhibit 21 (EDGAR full-text search: `"<Company>" "Exhibit 21"` or `"List of Subsidiaries"`) → every subsidiary name → seed reverse-WHOIS / TLS-org (`ssl:"<Subsidiary>"`) / CT `O=` searches → candidate domains. Scope rule: a subsidiary is in scope only if the program says so (wildcard / "all assets owned by"); otherwise record as out-of-scope lead.
- 8-K Item 1.05 (material cybersecurity incident) disclosures → recent breach context (which systems were hit) — orientation only.
- OpenCorporates API: `curl -s "https://api.opencorporates.com/v0.4/companies/search?q=Target+Holdings&format=json" | jq '.results.companies[] | {name: .company.name, jurisdiction: .company.jurisdiction_code, incorporation_date: .company.incorporation_date, status: .company.current_status}'` (API now token-gated for most use).
- UK Companies House for UK subsidiaries; GLEIF LEI for parent/child links (already in card).
- Officer DOBs, court exhibits about individuals, bills of lading → reference only.
### Maps to
- methodology/cards/recon/external-recon-methodology.md (acquisitions/subsidiaries step: Exhibit 21 specificity); skill `osint-methodology`.

## OSINT Techniques: Chapter 19 - Custom Python Tools
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-19/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-19.md
relevance: web-bb-support (async recon tooling, structured output) — with floor caveats on rate-limit evasion
### Topics (complete)
- Key takeaways — sync bottleneck vs asyncio; jitter (Poisson-like random delays) vs rhythmic detection; SOCKS5/Tor rotation (stem); header/TLS/HTTP2/`Sec-Ch-Ua` fingerprint emulation; structured output (JSONL, SQLite, Maltego CSV).
- Workflow — target queue → semaphore worker pool → jitter/backoff → header spoofer → proxy manager → aiohttp → response evaluator → JSONL/SQLite/Maltego.
- 1. Sync vs async — 500 targets: ~12.5 min sync vs ~15 s at 50 workers.
- 2. Production async scraper — `asyncio.Semaphore(20)`, browser-like headers (Firefox UA, Accept, Sec-Fetch-*), `random.uniform(0.4,1.8)` jitter, status==200 AND "not found" absent, JSONL output; `aiohttp.TCPConnector(limit=50, ssl=False)`.
- 3. Tor circuit rotation via stem — `socks5h://127.0.0.1:9050`, Controller on 9051, `Signal.NEWNYM`.
- 4. Maltego entity CSV — `Type,Value,Properties` rows (maltego.IPv4Address, maltego.Domain, maltego.Person).
- Real-world case — 15k leaked identities triaged against O365 Autodiscover/SAML endpoints via response-timing; 34 active.
- Defensive countermeasures — JA3/JA4 blocking of default python TLS, sliding-window rate limits on login/reset/profile, hidden honeypot form fields.
- Cheat-sheet — requests JSON, BeautifulSoup links, email regex `[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}`, asyncio.gather, pandas to_csv.
### Techniques, checks & commands
- Recon tooling pattern that fits the Floor: async + `Semaphore(N)` + jitter as a *politeness cap* (saturate the surface, never the server); write every response to JSONL as collected (§9.1); dual check (status AND body token) to kill soft-200 false positives.
- Floor flags: Tor/residential IP rotation to evade a target's rate limits and `ssl=False` blind trust are not for in-scope testing — operator traffic goes through Chrome; rate-limit *bypass* is tested only as a finding on a controlled account with a 2-request style proof, never as a crawling technique.
- M365/Entra identity-existence oracle (case study): Autodiscover / `GetCredentialType` / SAML realm discovery responses differ for existing vs non-existing users → user-enumeration; for BB only against own test identities and only when the tenant/IdP is in scope (see `m365-entra-attack`).
- Defender notes worth stealing as *observables*: a hidden honeypot input in forms (`style="display:none"`) → the target has bot detection; don't fill hidden inputs in automated form tests.
### Maps to
- `m365-entra-attack`, `rate-limit-bypass`, `web2-recon`; methodology/cards/vuln/registration-vulnerabilities.md (enumeration oracle — covered). No card note.

## OSINT Techniques: Chapter 20 - API Sniffing & Web Exploitation
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-20/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-20.md
relevance: web-bb-core (excessive data exposure, BOLA, GraphQL introspection, page-size tampering)
### Topics (complete)
- Key takeaways — UI shows a fraction of the JSON on the wire; undocumented REST endpoints replayable from CLI; GraphQL introspection leaks schema; client-side pagination caps bypassed via `limit`/`pageSize`.
- Workflow — DevTools Network (Fetch/XHR) → identify JSON endpoints → Copy as cURL → tamper params → curl|jq pipeline → structured output.
- 1. Intercepting hidden REST APIs — F12 Network, Fetch/XHR filter, Headers (Bearer tokens, API keys, cookies) and Response (raw JSON).
- 2. Copy as cURL & CLI pipelines — replay; `limit=10→1000`, drop filters for wildcard results, sequential IDs for BOLA/IDOR.
- 3. jq processing — field extraction, `select(.is_admin == true)`, coordinates extraction, `[.users[].email] | @csv`.
- 4. GraphQL introspection — `{"query": "{ __schema { types { name fields { name } } } }"}`; leaks hidden admin types (`AdminAuditLog`, `UserPasswordResetToken`), unreleased features, staging URLs, deprecated-but-live fields.
- Real-world case — vendor profile UI showed 5 fields, API JSON returned 38 incl. registration IP, recovery email, Telegram UID, payout BTC address.
- Defensive countermeasures — DTO response minimisation, `introspection: false` (Apollo/Yoga/Hasura), object-level authz on every request.
- Cheat-sheet — introspection curl, `mitmproxy -p 8080 --anticache`, `ffuf -u 'https://api.target.com/v1/FUZZ' -w endpoints.txt -mc 200,401,403`, mobile API replay, `jwt_tool <TOKEN> -t <url> -rh 'Authorization: Bearer'`.
### Techniques, checks & commands
- Excessive-exposure diff: for each JSON endpoint behind a UI view, compare rendered fields vs raw JSON keys (`jq 'paths(scalars) | join(".")'` on the response); keys like `registration_ip`, `recovery_email`, `phone_number`, `role`, `is_admin`, `*_token`, `payout_*` present for another user's object = finding. Prove with controlled B's object viewed by A (two-user diff), one record.
- Page-size cap test: on a list/search endpoint over YOUR OWN data, raise `limit`/`pageSize`/`per_page`/`size`/`count`/GraphQL `first:` just above the UI maximum; server honouring it = missing server-side cap (scrape amplifier; escalates excessive-exposure/BOLA findings). Floor: one over-cap page as proof, never a table dump.
- Filter removal: drop the `query`/filter param or send empty/`*` — a wildcard result on a search that should be scoped = authz/scoping flaw lead.
- BOLA: sequential id walk `/api/v2/users/1001 → 1002` only across your two controlled accounts' ids.
- GraphQL: `curl -s -X POST https://target/graphql -H 'Content-Type: application/json' -d '{"query":"{__schema{types{name fields{name}}}}"}' | jq . > schema.json` → grep type/field names for admin/token/internal/deprecated; deprecated fields often still resolve.
- Hidden route fuzz: `ffuf -u 'https://api.target.com/v1/FUZZ' -w endpoints.txt -mc 200,401,403` (401/403 = exists).
- Capture discipline: operator traffic through Chrome with HAR (Floor §1.7); mitmproxy appears in the post but the system's mode is no intercepting proxy for web; for mobile apps see `apk-redteam-pipeline`.
### Maps to
- methodology/cards/vuln/web-api-pentesting.md (excessive exposure — covered; page-size cap — net-new), methodology/cards/vuln/idor.md, methodology/cards/vuln/graphql.md (introspection — covered), methodology/cards/vuln/hacking-jwt-json-web-tokens.md (jwt_tool); skills `idor`, `graphql`, `api-misconfig`, `jwt`.

## OSINT Techniques: Chapter 21 - Android Emulation for OSINT
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-21/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-21.md
relevance: mobile (interception setup) + web-bb-core finding class (precise-distance location oracle); the people-locating case is floor-flagged
### Topics (complete)
- Key takeaways — mobile APIs have weaker bot controls, broad search, precise GPS; emulators (Genymotion, Waydroid, AVD) give root/snapshots/sensors; Android 7+ ignores user CAs → system store; Frida hooks defeat pinning.
- Workflow — rooted emulator → system CA + Wi-Fi proxy (10.0.3.2:8080) → frida-server → unpinning hook → Burp history → hidden endpoints/GPS/IDs.
- 1. Emulation platforms — Genymotion (root toggle, GPS widget), Waydroid (LXC), AVD (QEMU/KVM, Magisk).
- 2. Burp CA into system store — DER→PEM, `-subject_hash_old` naming `<hash>.0`, `adb root; adb remount; adb push ... /system/etc/security/cacerts/; chmod 644; reboot`.
- 3. Frida pinning bypass — push/run frida-server in `/data/local/tmp`, `frida-ps -U`, `frida -U -f <pkg> -l frida-multiple-unpinning.js`; hook `com.android.org.conscrypt.TrustManagerImpl.verifyChain` to return the untrusted chain.
- 4. Spoofing telemetry — `adb emu geo fix <lon> <lat> <alt>`; location-based apps reveal nearby users.
- Real-world case — `POST /api/v3/nearby_users` returned `exact_distance_meters`; three spoofed vantage points trilaterated a person.
- Defensive countermeasures — native anti-Frida/root detection (`/proc/self/maps`, ptrace), native pinning, snap locations to a coarse grid / round distances server-side.
- Cheat-sheet — `adb shell pm list packages -3`, pull `/data/data/<pkg>/databases/` and `shared_prefs/`, `adb shell sqlite3 ... '.tables'`, `frida --codeshare pcipolloni/universal-android-ssl-pinning-bypass-with-frida -f <pkg> -U`.
### Techniques, checks & commands
- Mobile interception setup is standard (see `apk-redteam-pipeline` skill); note Android 14 moved system CAs to APEX (`/apex/com.android.conscrypt/cacerts`) so the `/system/etc/security/cacerts` push needs a tmpfs/mount-namespace trick on 14+ (not in post).
- Web/API finding class — location oracle via precise distance: an endpoint returning unrounded distance (`distance`, `exact_distance_meters`, `dist_km` with many decimals) or raw lat/lon of other users. Test: controlled B sets a known location; A queries from 3 spoofed vantage points (client-supplied lat/lon params on the API, or `adb emu geo fix`); trilaterate B within metres = user-location disclosure. Also check whether rounding is applied server-side or only in the client UI (raw JSON vs screen). Floor: B is your own account; never locate real users.
- Mobile-only APIs often skip CAPTCHA/rate limits enforced on web — parity diff between web and mobile endpoints for the same action (login, OTP, search) is a rate-limit/authz lead on in-scope apps.
- Local storage review on your own device: `shared_prefs/` plaintext tokens, SQLite caches → mobile insecure-storage findings (mobile program scope only).
- Floor flag: locating people via dating/social apps is reference only.
### Maps to
- methodology/cards/vuln/web-api-pentesting.md (precise-distance location oracle — net-new); skills `apk-redteam-pipeline`, `rate-limit-bypass`.

## OSINT Techniques: Chapter 22 - Methodology & Automation with Recon-ng
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-22/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-22.md
relevance: osint-recon (recon data management/automation)
### Topics (complete)
- Key takeaways — workspaces backed by SQLite; Metasploit-style CLI; modules typed by input→output (`recon/domains-hosts/`, `recon/hosts-hosts/`, `recon/contacts-profiles/`); central API key store; reporting modules.
- Workflow — workspace + seed domain → domains-hosts (sublist3r/CT/brute) → hosts-hosts resolve → domains-contacts (hunter_io) → shodan_hostname → reporting/html.
- 1. Workspace & DB schema — tables: domains, companies, netblocks, locations, hosts, contacts, credentials, vulnerabilities (also ports); `workspaces create`, `db insert domains`, `show domains`.
- 2. Marketplace & modules — `marketplace search hosts`; install `recon/domains-hosts/brute_hosts`, `recon/domains-hosts/certificate_transparency`, `recon/hosts-hosts/resolve`, `recon/domains-contacts/hunter_io`, `reporting/html`; `keys add hunter_io|shodan_api <key>`, `keys list`.
- 3. Chained workflow — CT module (crt.sh JSON) → resolve → hunter_io contacts.
- 4. Report generation — `reporting/html` with `options set CREATOR|CUSTOMER|FILENAME`, `run`; also `reporting/csv`.
- Real-world case — hospital red team: CT + brute_hosts → 145 subdomains → resolve → shodan_hostname → exposed DICOM PACS on port 104 with browsing.
- Defensive countermeasures — self-audits with Recon-ng, suppress Hunter.io/RocketReach entries, block scanner ranges at edge.
- Cheat-sheet — workspaces create, db insert, CT module, resolve module, `dashboard` + `show hosts`.
### Techniques, checks & commands
- Recon-ng as a normalised recon store fits Floor §9.1 (persist everything, dedupe): one workspace per engagement; hosts table feeds later passes; export via `reporting/csv`/`json` into `recon/<pass>-<date>/`.
- Passive modules to prefer (no target packets): `recon/domains-hosts/certificate_transparency`, `recon/hosts-hosts/shodan_hostname` (third-party data). `brute_hosts` and `resolve` send DNS to resolvers (recon-exception, bounded).
- Note: `recon/domains-contacts/hunter_io` harvests staff emails → keep for SSO-format understanding only; no outreach (floor).
- Exposed non-web services (e.g. DICOM PACS on 104) found via Shodan are leads; usually out of a *web* program's scope unless listed.
### Maps to
- methodology/cards/recon/external-recon-methodology.md (Recon-ng absent from its tool list — net-new tool mention), skills `web2-recon`, `osint-methodology`.

## OSINT Techniques: Chapter 23 - Radio Frequency & SIGINT
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-23/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-23.md
relevance: reference-only (RF/SIGINT; tracking individuals' aircraft — floor-flagged)
### Topics (complete)
- Key takeaways — SDR digitises spectrum; ADS-B 1090 MHz (ICAO 24-bit hex, callsign, alt, GPS, velocity); AIS 161.975/162.025 MHz (MMSI, name, draft, cargo, destination); local reception bypasses LADD/commercial censorship.
- Workflow — antenna → RTL-SDR v4 (RTL2832U + R828D) → dump1090 / rtl-ais → tar1090 / OpenCPN → tracking dossier.
- 1. RTL-SDR v4 hardware — ~500 kHz–1.766 GHz, up to 3.2 MHz BW (2.4 MSPS stable), bias-tee 4.5 V, 1 PPM TCXO; `lsusb | grep -i rtl`, `rtl_test -t`.
- 2. ADS-B via dump1090 — `dump1090 --interactive --net --net-http-port 8080`; table fields (Hex, Sqwk, Flight, Alt, Spd, Hdg, Lat/Long); hex → FAA registry/PlaneSpotters owner.
- 3. AIS via rtl-ais — `./rtl_ais -n -p 0 -h 127.0.0.1 -P 10110`; NMEA `!AIVDM` sentences → OpenCPN.
- 4. Bypassing flight censorship — LADD vs ADSBexchange / own receiver.
- Real-world case — coastal SDR caught a "dark" tanker's local VHF AIS during ship-to-ship transfer.
- Defensive countermeasures — FAA PIA randomised ICAO addresses, LADD, line-of-sight reality.
- Cheat-sheet — dump1090, `rtl_433 -F json`, rtl_ais, WebSDR.org, `rtl_sdr -f 144.800M -s 2.4M -n 24000000 capture.iq`.
### Techniques, checks & commands
- Not web/bug-bounty material. Reference only. (rtl_433 decoding of 433 MHz devices = IoT/hardware programs only, physical-proximity, outside web scope.)
### Maps to
- none (reference). No card note.

## OSINT Techniques: Chapter 24 - OSINT Workflow & Investigative Reporting
source: https://3bdo-fathi.github.io/posts/osint-techniques-chapter-24/  ·  file: knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-24.md
relevance: web-bb-support (evidence integrity, bias control, report structure)
### Topics (complete)
- Key takeaways — 6-stage intelligence cycle; chain of custody (SHA-256, ISO 8601 UTC, WARC); cognitive biases + ACH; BLUF reporting; legal/ethical limits (no unauthorized access, credential stuffing, deceit).
- Workflow — PIRs → collection → processing → analysis → dissemination → feedback; parallel evidence pipeline: WARC/Monolith capture → SHA-256 → RFC 3161 timestamp → WORM vault.
- 1. Intelligence cycle table — planning (scope, authorization, ROE, PIRs) → … → feedback.
- 2. Evidence preservation — `cargo install monolith`; `monolith URL -o capture.html`; `sha256sum` + `sha256sum -c`; evidence log sheet fields (item no., URL, UTC timestamp, method/tool version, hash, investigator).
- 3. Cognitive biases & ACH — confirmation bias, premature closure, mirror-imaging; ACH: score every item against every hypothesis, pick fewest contradictions.
- 4. BLUF executive report — BLUF, Admiralty source reliability/credibility (e.g. B2), chronological findings, hashed evidence appendix, recommendations.
- Real-world case — trade-secret trial: Monolith/Wget archives + SHA-256 ledger + Word author metadata matching laptop hostname.
- Series conclusion — ethics: legal bounds, privacy, OpSec, facts over assumptions.
- Cheat-sheet — sha256sum, `singlefile --browser-executable $(which chromium) URL out.html`, `hindsight.py -i <Chrome profile> -o ./timeline/`, `git log --pretty=format:'%h - %an, %ar : %s'`, chain-of-custody log.
### Techniques, checks & commands
- Evidence discipline mapping to Floor §9/§9.1: at fire time capture HAR + `monolith`/SingleFile snapshot of the rendered page, `sha256sum` each artefact into `evidence/SHA256SUMS`, log UTC ISO-8601 timestamp + tool version + URL — makes the validator's replay and G-Tripwire checks auditable.
- ACH ≈ validator mindset: before reporting, list alternative explanations for the signal (caching, shared fixture data, your own session leaking, eventual consistency) and keep the finding only if the evidence contradicts them; "premature closure" = the force-impact trap.
- BLUF fits report-writing: first line = demonstrated impact at proven ceiling + confidence; evidence appendix with hashes.
- Ethics line explicitly excludes credential stuffing and social-engineering deceit — consistent with the Floor.
### Maps to
- skills `evidence-hygiene`, `report-writing`, `triage-validation`, `bb-doctrine-reporting`; methodology/VALIDATORS.md (not a card). No card note.

## From Dark Web Fame to Digital Attribution: The Story of How OPSEC Failures Can Destroy Years of Anonymity
source: https://3bdo-fathi.github.io/posts/from-dark-web-fame-to-digital-attribution/  ·  file: knowledge/3bdo-fathi/standalone/from-dark-web-fame-to-digital-attribution.md
relevance: reference-only (attribution of a real, named individual threat actor — floor-flagged; personal details deliberately not reproduced here)
### Topics (complete)
- Intro — a 2026 threat-actor alias (member of a group attacking Egyptian universities/government/companies) attributed via OSINT; focus on method, not the person.
- The misconception about attribution — attribution usually starts from small artefacts (username, email, photo, post, writing style, Git commit), not malware/infrastructure hacking; correlation of many small mistakes.
- Who is the actor — table of claimed breaches/defacements Feb–May 2026 (airline HR DB, universities, a payment gateway, defacements).
- Attribution pipeline diagram — handle harvesting → historical infra & Git commits → OpSec leak analysis (author name, email, PGP) → social graph pivots → fingerprint confirmation (timezone, stylometry, technical artefacts).
- The OSINT methodology — correlation of independent sources raises confidence.
- Step 1 username correlation — alias searched in breach datasets of *forums themselves* (registration IPs; some non-VPN, geolocating to a country); alias × common mail domains → a consumer mailbox tied to a partial phone number.
- Step 2 persona reuse — stylised alias variant in a defacement signature → Google → HackerOne + Bugcrowd profiles (group logo, city) → bios → Reddit account (recruiting rant).
- Step 3 Git trail — alias variants → GitHub; commit metadata exposed a personal email; real name in project files.
- Step 4 confirming via leaked email/phone — email in a 2024 ULP (URL:login:pass, infostealer-derived) combolist; phone used as password matched the earlier partial digits; stealer logs also exposed an address; crowdsourced caller-ID showed the name + institute.
- Step 5 professional profiles — Upwork (Linux sysadmin) matching Reddit posts; CTF write-up + LinkedIn profile referencing the same GitHub repo.
- Step 6 direct communication — researchers posed as a client on Reddit; actor shared a Session ID and Discord; screen-share leaked his Discord servers/users.
- Aftermath — actor deleted/renamed accounts after attribution was already documented.
- Bigger picture — no single catastrophic failure; accumulated small mistakes (reuse, metadata, history, interests, style).
- Technical skills vs OpSec — skill ≠ anonymity.
- Why it attracted attention — no magic tools; patience and correlation.
- Credits — DeXpose + Buguard researchers; package handed to law enforcement; link to the DeXpose deep-dive.
- Key takeaways — anonymity is a discipline; footprints persist; attribution via correlation; false positives are the enemy.
- Conclusion; references (MITRE T1589, T1593, T1597; Bellingcat toolkit; Berkeley Protocol; git-config docs; HIBP stealer-log FAQ).
### Techniques, checks & commands
- Methodology (reference only — attribution of people is outside bug bounty): alias reuse across platforms; alias+mail-domain guessing; breach data of criminal forums; stylised-variant search; bio-text pivots; Git commit author metadata; ULP/infostealer combolists; crowdsourced caller-ID; professional-profile matching; convergence of two independent paths on the same identifier as the confirmation test; deception/pretext contact (social engineering — floor-flagged).
- Org-asset transfer that IS legit for BB: Git commit metadata (`git log --format='%an <%ae>'`, or `https://github.com/<owner>/<repo>/commit/<sha>.patch` → `From:` line) on an in-scope org's public repos and its developers' repos ties personal accounts to the org and widens secret-scanning coverage; real names/emails stay out of reports beyond what is needed.
- Analytic lesson for validation: confidence comes from independent paths converging (two unrelated sources producing the same value), and false positives are the main risk — mirrors the independent-validator rule.
### Maps to
- methodology/cards/recon/github-leaked-secrets.md (commit-author linkage), methodology/cards/recon/database-leaks.md (ULP/infostealer combolists — already covers infostealer logs); skills `offensive-osint`, `osint-methodology` (threat-actor investigation).

## Building a Python-Based System Information Gathering Tool
source: https://3bdo-fathi.github.io/posts/mastering-information-gathering-python-automation/  ·  file: knowledge/3bdo-fathi/standalone/mastering-information-gathering-python-automation.md
relevance: infra-internal (local/LAN nmap wrapper; low BB value)
### Topics (complete)
- Intro — automate recon phase: system info + network scan + port enumeration + OS detection in one tool.
- Project overview — diagram lists DNS/PTR, WHOIS, banner grabbing (80/443/21/22), HTTP header analysis, X.509 extraction (diagram only — not implemented in code); objectives: system info, network scan, port/service enumeration, report.
- Code implementation — python `platform`/`socket`/`subprocess` wrapping nmap: `get_local_ip()`, `display_system_info()`, `scan_network()` (`nmap -sP`), `scan_ports()` (`nmap -sS`), `detect_os()` (`nmap -O`), `ping_sweep()` (`nmap -sn`), `main()` with duration timing; output to console only.
- Sample output & how to read — host up/down, open ports/services.
- Explanation of functions — per-function purpose.
- Practical benefits — audits, pentest, admin monitoring.
- Sample report structure — system info, network scan, port scan, duration.
- Conclusion — future work: reporting, service fingerprinting, vuln correlation.
- References — Nmap guide, Python socket/subprocess, OWASP WSTG-INFO, RFC 791/793.
### Techniques, checks & commands
- Commands wrapped: `nmap -sP <cidr>` (legacy alias of `-sn`), `nmap -sn <cidr>` ping sweep, `nmap -sS <ip>` SYN scan (root), `nmap -O <ip>` OS detection (root). Note `-sP` and `-sn` are the same scan → duplicate work.
- `socket.gethostbyname(socket.gethostname())` often returns 127.0.1.1 on Linux — unreliable local-IP method.
- BB relevance: active port/OS scanning of target infrastructure is only allowed when the program permits it and the host is in scope; prefer passive Shodan/Censys data (Ch17). Floor §9.1 says save raw tool output — this tool prints only (no file), so wrap with `-oA` if ever used.
- Ideas listed but unimplemented that ARE web-recon staples: HTTP response-header analysis, TLS cert SAN extraction (`openssl s_client ... | openssl x509 -noout -ext subjectAltName`), banner grabbing.
### Maps to
- methodology/cards/recon/pentesting-methodology.md (generic), skill `web2-recon`. No card note.

## Building an Advanced Reconnaissance & DNS Enumeration Framework
source: https://3bdo-fathi.github.io/posts/building-recon-dns-enumeration-framework/  ·  file: knowledge/3bdo-fathi/standalone/building-recon-dns-enumeration-framework.md
relevance: web-bb-core recon (estate pipeline)
### Topics (complete)
- Intro / problem — repetitive recon stages (DNS, subdomains, HTTP probe, WAF, tech fingerprint, URLs, vuln discovery) → one Bash framework with organised output.
- Pipeline diagram — scope/CIDR validation → passive (crt.sh, VirusTotal, AlienVault) + AXFR probe → merge → wildcard probe with random labels → de-dup catch-all → parallel A/AAAA/CNAME resolve → takeover/dangling-CNAME check → JSON/CSV inventory.
- Structured output directories — `OUTPUT=${OUTPUT:-recon-$DOMAIN}; mkdir -p $OUTPUT`; per-phase files.
- Dependency validation — `command -v` loop over dig, subfinder, amass, httpx, ffuf, nuclei, whatweb.
- DNS enumeration — loop `dig $DOMAIN <type>` for A AAAA MX NS TXT SOA CNAME CAA SRV ANY; also reverse DNS, trace.
- Resolver testing — same query via 1.1.1.1, 8.8.8.8, 9.9.9.9 to spot inconsistencies.
- Zone transfer testing — `dig axfr @$ns $DOMAIN` per NS.
- Subdomain enumeration — subfinder, `assetfinder --subs-only`, `amass enum -passive`; merge `sort -u`.
- Live host discovery — `dnsx -l all-subdomains.txt -a -resp`.
- HTTP probing — `httpx -tech-detect -title -status-code -follow-redirects -server -ip -cdn`.
- WAF detection — `wafw00f https://$DOMAIN` (Cloudflare, Akamai, Imperva, AWS WAF).
- Technology fingerprinting — `whatweb https://$DOMAIN -v`.
- Historical URL collection — gau, waybackurls, katana.
- Directory enumeration (full mode) — `ffuf -u https://$DOMAIN/FUZZ -w $WORDLIST -mc 200,204,301,302,307,401,403,405,500`.
- Vulnerability discovery — `nuclei -u https://$DOMAIN -severity low,medium,high`.
- Framework workflow — WHOIS → DNS → subdomains → resolve → probe → WAF → tech → URLs → dirs → nuclei.
- Future improvements — parallelism, HTML/JSON reports, screenshots, cloud assets, GitHub secrets, crawling, AI classification.
- Conclusion; references (RFC 1035, OWASP WSTG-INFO, ProjectDiscovery, Amass, dnsrecon).
### Techniques, checks & commands
- Wildcard DNS gate (missing in many pipelines): resolve 2–3 random labels (`dig +short $(openssl rand -hex 6).$DOMAIN`); if they resolve, record the wildcard IP/CNAME and drop brute-forced/permuted names that resolve only to it (or use `puredns`/`shuffledns` wildcard filtering) — otherwise the live-host list is polluted.
- Record types beyond A/MX/TXT: `CAA` (which CAs may issue → which CT/CA logs to watch; internal CA hints), `SRV` (e.g. `_autodiscover._tcp`, `_sip._tls`, `_ldap._tcp`, `_xmpp-server._tcp` → service hosts not found by HTTP-only recon), `SOA` (primary NS + hostmaster mailbox → DNS provider/self-hosting).
- Resolver diff: `for r in 1.1.1.1 8.8.8.8 9.9.9.9; do dig +short @$r $DOMAIN; done` — divergent answers → GeoDNS/split-horizon/stale records; each distinct IP is a separate origin candidate to fingerprint.
- `httpx ... -cdn -ip -server` tags CDN-fronted hosts → split list into CDN vs direct-IP hosts (direct ones first for WAF-free testing, scope permitting).
- Collect `-mc ...,401,403,405,500` in ffuf: 401/403 = existing protected path (→ 403-bypass card), 405 = route exists with another verb (→ verb tampering), 500 = parser/handler reached.
- Floor notes: nuclei/ffuf/AXFR are active — only inside program rules and rate caps; outputs are leads, not findings; save raw output per phase (the framework's per-target dir matches §9.1).
### Maps to
- methodology/cards/recon/external-recon-methodology.md (wildcard gate, CAA/SRV/resolver diff — net-new), methodology/cards/vuln/domain-subdomain-takeover.md, methodology/cards/tech/pentesting-web.md (wafw00f/whatweb — covered), methodology/cards/vuln/403-and-401-bypasses.md; skills `web2-recon`, `web-fuzzing`, `subdomain`.

## Bucket summary (osint)
- posts covered: 27/27 (24 OSINT chapters + 3 standalone). All read in full; no truncation.
- new-card candidates:
  - search-engine-dorking-and-web-archives (recon) — Google/Bing/Yandex dork catalog (secrets, index-of, staging, docs), Bing `ip:`, Wayback CDX API mining + archived-copy retrieval; today only scattered mentions (Gorks, gau) exist.
  - document-metadata-and-redaction-leaks (recon/vuln) — FOCA/Metagoofil harvest, ExifTool/Office XML/pdf-parser extraction of usernames/paths/software, overlay-redaction and incremental-revision recovery, EXIF-not-stripped on uploads; no card covers this.
  - dns-record-intelligence (recon) — TXT verification tokens/SPF/DMARC/CAA/SRV/SOA → SaaS tenant + netblock inventory, wildcard gate, resolver diff, AXFR; partially in external-recon card but no dedicated card (could instead be folded into external-recon).
  - location-oracle / precise-distance disclosure (vuln) — APIs returning unrounded distance or raw coordinates enabling trilateration of users; no matching card (currently proposed as a web-api-pentesting cardnote).
- arsenal candidates: none from these posts as web primitives (all textbook). Closest real-world item: https://3bdo-fathi.github.io/posts/from-dark-web-fame-to-digital-attribution/ — real attribution case (Git commit metadata + forum breach data + ULP combolists) but it targets a person, not a web bug → not an arsenal primitive.
- floor flags (mark reference-only):
  - Ch1 sock-puppet engineering (fake personas, non-VoIP SIMs, aging) and Ch6 spear-phishing pretexts / badge cloning (Proxmark3/Flipper) / key decoding — social engineering & physical intrusion.
  - Ch4 Facebook, Ch5 Twitter geocode/timeline tracking, Ch6 Instagram lifestyle mapping, Ch7 de-anonymising pseudonyms (Reddit/Discord/Telegram, darknet handle reuse), Ch9 username tracking, Ch10 people-search/addresses/family/voter rolls/property deeds, Ch11 phone-number identification & address-book sync, Ch12 geolocation/chronolocation, Ch14 facial recognition (PimEyes/FaceCheck), Ch15 media chronolocation, Ch18 officer/court-docket profiling, Ch21 locating people via dating-app distance trilateration, Ch23 tracking private aircraft/vessels — investigation of private individuals; bug bounty never targets individuals.
  - Ch8 breach-database password pivoting and HIBP/ghunt lookups on people; Ch19 Tor/proxy rotation to evade a target's rate limits and the O365 mass identity check of 15k leaked accounts — credential-adjacent / rate-limit evasion.
  - Standalone "From Dark Web Fame…": attribution of a real named individual incl. stealer-log data, phone/address, and pretext contact (social engineering) — reference only; do not reproduce personal identifiers.
  - Ch20 "mass exfiltration" phrasing (limit=1000 to dump tables) — re-scoped here to one over-cap page on own data.
