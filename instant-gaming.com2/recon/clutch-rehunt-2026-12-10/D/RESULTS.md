
## STREAM 1 — Brand/Clutch disclosure OSINT (passive, 2026-12-11)
GREEN FIELD: zero public security prior-art for Instant Gaming / Clutch.
- NVD: 0 CVEs ("instant gaming"/"instant-gaming"). HackerOne/Bugcrowd/YesWeHack/Intigriti: NO program.
- openbugbounty: none. GitHub repos/code/issues: 0 (clutch.instant-gaming, instant-gaming.com/v1 not leaked).
- HIBP: NO IG breach (only unrelated InstantCheckmate). archive.org: 0 snapshots of clutch.instant-gaming.com.
- "Clutch" desktop app: no prior art; all hits are name-collisions (Razer Cortex, Insights.gg, SteelSeries Moments, HyperX controller, Maverick game, Clutch "Instagram for gamers", Clutchd).
- No dupes = clean submission. No prior researcher on this surface.

REAL FINDING: IG runs a SELF-HOSTED VDP (instant-gaming.com/en/docs/bugbounty/) — NOT H1/BC/YWH/Intigriti.
  Scope: instant-gaming.com + ALL public subdomains (=> clutch.* IN SCOPE), public APIs (=> /v1/* IN SCOPE), IG + IG News mobile apps (iOS/Android).
  OUT: DoS, spam/brute-force, social eng, physical. Severity=CVSS, no published amounts, dupes partial/none, safe-harbor present. Resolves engagement "Platform: TBD".

STACK-PIVOT (not brand prior-art; triggered by the desktop auto-updater + unknown framework):
- electron-updater sig-bypass -> RCE: Doyensec 2020 (<4.2.2, PowerShell parse-err), <4.3.1 partial-fix, CVE-2024-39698/GHSA-9jxc-qjr9-vjxq Win code-sign bypass (fixed 6.3.0-alpha.6). Blocked: installer not obtained + framework unconfirmed.
- Squirrel.Windows DLL-hijack CVE-2022-46330 (<=2.0.1); NSIS LPE CVE-2023-37378(<=3.08)/CVE-2025-43715(<3.11)/CVE-2026-42171(3.06.1-3.11.1). Blocked: installer not obtained.
- Framework-agnostic: client trusts server-supplied installer {url} via location.assign() if https:// (per /v1/invitations/download) + custom /v1/updates/check updater (latest.yml/RELEASES/appcast all 404) = RCE-on-update IF server steerable. Aligns w/ MEMORY "installer-URL leak" lane.
