# MANIFEST — survey-2026-12-16 (P4 liveness/fingerprint re-survey)

Pass: operator-launched bounded re-survey of under-tested in-scope subdomains.
Floor: manual, low-volume, ONE GET per host (https, http fallback), no redirect-follow
(Location classified from header; node:8443 = single permitted hop), rate <=2 rps, generic UA,
no fuzz/dirsearch/nuclei/auth/port-scan/screenshot. Launch gate passed (scope.md + live.json confirmed:true).

## Collected
- `in_scope.txt` / `out_of_scope.txt` / `wildcards.txt` — scope clip (35 hosts, all in scope, 0 dropped)
- `p4/dnsx.jsonl` — DNS resolution, 35 records (A/CNAME/SOA/status)
- `p4/resolved.txt` — 6 A-record hosts
- `p4/probe.txt` — 6 web-probe candidates
- `p4/curl-summary.tsv` — one-GET-per-host result table
- `p4/hdr/*.hdr` + `p4/hdr/*.err` — raw response headers / curl errors per host+scheme
- `p4/body/*.body` — raw response bodies (ads/api/search/node)
- `commands.log` — every command, UTC timestamp, exit code

## Results (35 hosts = 24 instant-gaming.com + 11 igstaff.com)
- 6 A-record resolving; 19 NODATA (NOERROR, name-in-zone, no A/AAAA); 10 NXDOMAIN (all igstaff.com).
- No CNAME on any host => NO dangling-CNAME takeover candidate.

### Web-reachable / distinct surface
- `search.instant-gaming.com` — LIVE JSON API, CF-fronted, 404 `{"message":"not found"}` at `/`. Directly reachable unauth. (matches prior "search route" note)
- `node.igstaff.com` — http 302 -> `https://node.igstaff.com:8443/`; :8443 origin = CF 522 (origin down). Non-standard-port service lead, origin unreachable now.
- `api.instant-gaming.com` — CF JS challenge (`cf-mitigated: challenge`, "Just a moment..."). CF-BLOCK.
- `ads.instant-gaming.com` — CF-fronted origin Apache "403 Forbidden" + CF challenge script; sets `ig_pid` cookie. Origin denies.
- `o1.n3.instant-gaming.com`, `o1.news.instant-gaming.com` — A 167.89.51.161 (SendGrid), HTTP 80/443 timeout. Mail/link host, no web listener.

## New vs prior passes
- No net-new reachable web app. `search` API re-confirmed live. `node.igstaff.com:8443` 302->8443 with dead origin (522) = fresh observable not in MEMORY; everything else (CF-fronted www apex IPs, igstaff NXDOMAIN estate) consistent with prior recon.
- 19 instant-gaming.com NODATA hosts (01net, divi*, bastien*, s1-3, n/n2/n3, server, local, footest, etcwmg, ufo, track, test-email) resolve-in-zone but serve no A record — no web surface.

## Skipped (floor: manual_low_volume / operator instruction)
- P5 ports/naabu/nmap; P6 screenshots; P3 brute/permutation; P7-P9 crawl/fuzz/JS/secrets. cdncheck not installed (CDN inferred from IP: 104.18/104.26/172.67 = Cloudflare; 167.89 = SendGrid).

## Still unharvested
- `search.instant-gaming.com` API route/verb surface (out of this liveness pass' scope — ONE GET only).
- `node.igstaff.com:8443` — re-check if origin (522) comes back up.
