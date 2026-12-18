# Burp Suite — Intruder payloads & multi-session authz testing

`pentesting-web/burp-suite.md` · **tool** · [raw HackTricks page](../../../knowledge/raw/pentesting-web/burp-suite.md)

> Burp Suite tooling reference: Intruder payload generators, companion extensions, and the Session Switcher workflow for identity-differential (IDOR/BOLA/tenant) authorization testing.

## Fire when you see (fingerprints)
- Not a target fingerprint — this is a tooling page used across any web engagement
- Applies whenever testing authorization/IDOR/BOLA across multiple accounts, roles, or tenants
- Applies when fuzzing parameters/paths with Intruder payload lists
- Burp project with proxy history and Repeater staging available


## Detection
- Use Intruder payload types to drive fuzzing: Simple list, Runtime file (large lists, not loaded into memory), Case modification, Numbers (sequential/random), Brute forcer (charset+length permutations)
- DetectDynamicJS-style comparison and Collaborator OOB validation tie captured request to interaction for same test


## Exploitation
- Session Switcher (Burp 2025.5+): store cookies + uncommon headers as named credential profiles (e.g. tenant-a-user, tenant-b-admin), then replay the SAME request switching only the acting identity
- Identity-differential workflow: keep resource/action and acting identity as separate variables; replay request for object owned by account A while selecting account B's profile (object-level), or replay privileged action with lower-priv profile (function-level)
- Compare response DATA and observable state changes, not only status codes
- Object-level (BOLA) check: foreign object id + victim session; function-level check: privileged action + low-priv session
- Collabfiltrator extension: execute commands and exfil output via DNS to Burp Collaborator


## Escalation
- Prove horizontal access, vertical role boundary, and tenant isolation breaks by one-object-per-sibling-endpoint replays
- Chain into IDOR/BOLA findings (see idor.md) via the web-vulnerabilities-methodology


## Tools
- Burp Intruder
- Session Switcher (doyensec, Burp 2025.5+)
- Collabfiltrator
- Burp Suite Exporter
- HTTP Script Generator
- Burp MCP (OOB validation)
- Wsdler


## Notes
- Session Switcher is a REPLAY aid, NOT an authorization bypass
- Injection semantics matter: Mirror (replace cookie set), Update existing (follow rotating values), Add all (keep extra values — verify no stale identity leaks), Do nothing (exclude a credential class) — a hybrid request mixing two identities invalidates the comparison
- Auto Update rules: all conditions in one rule are AND (put restrictive checks first); implement OR with multiple rules; use a stable discriminator (dedicated header, UA marker, cookie, X-PwnFox-Color, JWT claim) + scope/domain/path conditions
- Saved profiles live in the Burp project; JSON project exports include cookies/headers — treat as live credential material, restrict and delete after engagement


## Related
- idor.md
- web-vulnerabilities-methodology.md
- burp-mcp.md


## Added from 3bdo-fathi archive (2026-12-15)

> Paraphrased study notes from https://3bdo-fathi.github.io (summaries of Bug Bounty Bootcamp, OWASP WSTG, HTB Academy, eCPPT and others). Leads for hypotheses, never evidence. Full source notes: skill `bb-hunt-methodology` → `references/`; mirror: `knowledge/3bdo-fathi/`.

*bug-bounty-bootcamp-part-4-environment-and-burp*
- Comparer: diff baseline vs single-param-modified response to isolate exactly what one change altered — useful for subtle authz/IDOR deltas that status codes hide.
- Decoder Smart Decode: decode an opaque token, tweak one field, re-encode and replay; save evidence with right-click Copy as curl / Copy to file at fire time.
- No traffic in proxy history? Check the Burp CA is imported as a trusted authority and the browser proxy points at 127.0.0.1:8080 before debugging anything else.
- Useful BApps for authz/scale work: Autorize and Auth Analyzer (2-session replay, flags Bypassed/Enforced), Param Miner, Turbo Intruder, Logger++.

*htb-academy-part-14-using-web-proxies*
- Intruder Payload Processing rules run in order per payload (Add prefix → Hash MD5 / Base64-encode → Encode ASCII-hex) — rebuild a cookie's exact encoding chain in reverse so each fuzzed value is well-formed.
- See what a CLI tool really sends: Metasploit `set PROXIES HTTP:127.0.0.1:8080` (others: --proxy) → replay by hand when a module misbehaves (coldfusion_locale_traversal hits /CFIDE/administrator/..).
- Intercept the response as well (Do intercept → Response to this request) to strip `disabled`/client validation or read Set-Cookie before the browser consumes it.
- Non-deterministic handlers: replay the same Repeater request several times and diff each response before calling it negative.

*mobile-pentesting-playbook-tls-pinning-bypass*
- Android 7+ apps ignore user CAs: `openssl x509 -inform DER -in burp.der -out burp.pem`, rename to `<subject_hash_old>.0`, push to /system/etc/security/cacerts/ (rooted/AVD -writable-system), chmod 644.
- Non-proxy-aware apps (Flutter/custom stacks) skip the system proxy: enable 'Support invisible proxying' and DNAT on device: `iptables -t nat -A OUTPUT -p tcp --dport 443 -j DNAT --to-destination <burp>:8080`.
- Interception triage: no traffic = app not proxy-aware; handshake errors = CA trust (check network_security_config.xml for src="user"); per-host failures = pinning -> objection `android sslpinning disable`.
- Flutter APKs (lib/*/libflutter.so) bundle BoringSSL and ignore Java hooks: hook the cert-verify routine in libflutter.so natively (force return 0) plus the iptables redirect.
