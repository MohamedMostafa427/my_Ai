export const meta = {
  name: 'verify-consolidated-recon-skill',
  description: 'Audit+fix each bb-doctrine-recon reference vs its sources, then a cross-file coverage critic',
  phases: [
    { title: 'Audit', detail: 'one independent auditor per reference file: completeness, correctness, floor, leakage — fixes in place' },
    { title: 'Coverage', detail: 'cross-file critic: source-section coverage matrix, close gaps, consistency, SKILL.md map' },
  ],
}

const R = '/home/turb0/bb-system/skills/bb-doctrine-recon'
const TOOLS = 'ffuf dirsearch arjun x8 httpx naabu nmap masscan subfinder dnsx katana gau waybackurls jsluice nuclei interactsh-client trufflehog anew uro asnmap'

const CORE = `
HARD RULES
- DESK ONLY. Read local files; edit ONLY your assigned file(s). Never modify, move or delete any source file. Never fetch a URL, never point any tool at any host, never send traffic to any target.
- You MAY verify flags by running a locally installed tool's help: \`<tool> -h\`, \`<tool> --help\`, or \`man <tool>\` (pipe through head/grep). Installed: ${TOOLS}. For tools not installed, judge flags against the source text; where a flag appears in NO source and can't be checked locally, mark it "(unverified flag)" inline rather than asserting it.
- Size: keep the file ≤ 32 KB. Never drop knowledge to save space — tighten wording, merge duplicate bullets, compress tables first. Only if still impossible, move the lowest-value items to the file's "Cut for size — see source" section with an exact pointer (path + section).
- Rewrite absolute paths "/home/turb0/" as "~/" for portability.
- Keep the file's structure: title · When to use · numbered steps · Decision gates & pitfalls · Floor & rate caps · Outputs to persist · Sources · Cut for size.

WHAT TO CHECK AND FIX (in this order)
A. COMPLETENESS — for each assigned source section, find DISTINCT knowledge (technique, tool, data source/API, exact command/flag combination that does something different, wordlist path, regex, gotcha, decision rule, rate cap, false-positive note) absent from the file and absent from its Cut list. Add high-value items compactly in the right section; list the rest in Cut with pointers. Ignore pure narration/duplicates.
B. CORRECTNESS — malformed commands, invalid/renamed flags, wrong flag semantics, broken pipes (e.g. text vs JSON output feeding the next tool), contradictions inside the file, wrong cross-references to other reference files (01-scope-org-estate, 02-subdomains-dns, 03-hosts-ports-fingerprint, 04-urls-js-sourcemaps, 05-content-param-fuzzing, 06-secrets-leaks-dorks, 07-browser-auth-crawl, 08-monitoring-changewatch, 09-quickref — all in ${R}/references/). Content the distiller added from general knowledge (look for "verify", "beyond sources", "standard flags", "my knowledge"): verify via local help or mark "(unverified flag)".
C. FLOOR — every [active] command (anything that sends traffic to the target) must carry a rate cap flag or an explicit cap note; nothing may evade a block the target placed on the tester (UA/TLS/JA3/IP/persona rotation, forging cf_clearance/challenge solving — a real browser loading a page normally is fine); no auth brute force / credential stuffing / password spraying; nothing destructive or DoS-ish (nuclei against live hosts must exclude dos,intrusive,fuzz,fuzzing,bruteforce tags; no intrusive nmap NSE categories); found secrets are reported, never used to authenticate (trufflehog verification off by default); one redacted record on third-party PII then stop; subdomain-takeover claims only with program permission; anything that sends email needs operator authorization; active steps are operator-launched, in-scope only, output = leads. Fix violations (rewrite or annotate), never silently delete knowledge — a forbidden technique may remain only as a clearly labelled "NOT DONE — floor" note if it carries knowledge value.
D. LEAKAGE — no target-specific data: no engagement names (target domains, brands, hosts), real IPs, ray IDs, account or program names, cookie values, the operator's email. Use example.com / TARGET placeholders.
E. TAGS & SOURCES — every technique tagged [passive] or [active]; every path in Sources exists (check with ls; ~ = /home/turb0).

Edit the file in place with your edit tools. Then re-read it once end-to-end to confirm it is coherent and ≤ 32 KB.`

const FILES = [
  { f: '01-scope-org-estate.md', src: `~/bb-system/methodology/RECON.md §0–§2 (lines 1–90) and P1 (lines 91–634); ~/.claude/skills/osint-methodology/SKILL.md (seed discovery, asset expansion, scale tactics, identity fabric where it reveals web assets, typosquat generation); ~/.claude/skills/offensive-osint/SKILL.md + references/ (web-asset-discovery parts: WHOIS/RDAP, DNS record catalog, ASN/BGP, reverse DNS, job postings, package registries, SaaS public surfaces, identity fabric); ~/bb-system/methodology/cards/recon/external-recon-methodology.md and reconnaissance-and-threat-intelligence-apis.md; ~/.claude/skills/bb-local-toolkit/SKILL.md (HackerOne scope retrieval, Phase 1 recon ~line 265+); ~/.claude/skills/web2-recon/SKILL.md (asset/scope parts); ~/.claude/skills/sec-88/references/web-recon-auth.md (Big-Scope Orgs, horizontal enumeration); ~/bb-system/methodology/AUTH-CRAWL.md §A9.` },
  { f: '02-subdomains-dns.md', src: `~/bb-system/methodology/RECON.md P2 (lines 635–869), P3 (870–1306), P4 DNS/wildcard part (1307–1503), §10 dedup (3215–3241), §13 wordlists & resolvers (3333–3345); ~/.claude/skills/subdomain/SKILL.md (whole); ~/.claude/skills/web2-recon/SKILL.md (subdomain parts, takeover false positives, wordlist priorities); ~/.claude/skills/offensive-osint/references/recon-stack.md and probes-and-wordlists.md (subdomain source stack, crt.sh fallback chain, takeover fingerprints, prefix sweep); ~/.claude/skills/bb-local-toolkit/SKILL.md ("Subdomain Type -> Hunt Strategy" ~line 461, "Subdomain Takeover" ~line 1160); ~/.claude/skills/sec-88/references/web-recon-auth.md (Subdomain Enumeration). Also make sure the takeover 404-body fingerprints (which the hosts reference deliberately left to this file) are present here or pointed to.` },
  { f: '03-hosts-ports-fingerprint.md', src: `~/bb-system/methodology/RECON.md §1 (45–60), P4 live-host probing (1307–1503), P5 (1504–1850), P6 (1851–2186), §12 Shodan/FOFA dorks (3302–3332); ~/.claude/skills/sec-88/references/web-recon-auth.md ("WAF Bypass / Origin-IP Discovery", "Fingerprinting Checklist", masscan/nmap pipelines); ~/.claude/skills/web2-recon/SKILL.md (live host discovery, stack-to-bug-class map); ~/bb-system/methodology/cards/recon/pentesting-methodology.md and reconnaissance-and-threat-intelligence-apis.md; ~/.claude/skills/osint-methodology/SKILL.md (WAF/CDN + origin discovery, detection-aware probing); ~/.claude/skills/bb-local-toolkit/SKILL.md (Phase 1 host/port parts); ~/bb-system/methodology/COVERAGE-MODEL.md (host scoring).` },
  { f: '04-urls-js-sourcemaps.md', src: `~/bb-system/methodology/RECON.md P7 (lines 2187–2575) and §1 (45–60); ~/.claude/skills/web2-recon/SKILL.md (URL crawling, JS analysis); ~/.claude/skills/sec-88/references/web-recon-auth.md ("API Recon", "Recon One-Liners" JS endpoint extraction); ~/.claude/skills/bb-local-toolkit/SKILL.md ("Step 5: JS secrets" ~line 284, "Source Code Recon" + dangerous patterns ~346–460). The distiller says it added items not in any source (direct archive-API URLs, secret-prefix regexes, source-map header discovery, sourcemapper -jsurl, clairvoyance, graphw00f, WS/gRPC-web greps) — check each: keep if correct and clearly useful, mark "(unverified flag)" where a flag can't be verified.` },
  { f: '05-content-param-fuzzing.md', src: `${R}/references/_sources/bootcamp-ch25-fuzzing-notes.md (EVERY point must be represented — this is the operator's newly added source); ~/.claude/skills/web-fuzzing/SKILL.md + ALL references/*.md (ffuf-flags, filtering-recipes, forbidden-bypass, http-methods, wordlists) + scripts/ (by path); ~/bb-system/methodology/RECON.md P8 (2576–2884) and §13 (3333–3345); ~/bb-system/methodology/cards/recon/fuzzing.md (web parts); ~/.claude/skills/sec-88/references/web-recon-auth.md ("Fuzzing Tips", port-scan+fuzz pipeline); ~/.claude/skills/bb-local-toolkit/SKILL.md (ffuf usage ~230–265). The distiller says wfuzz flags and Burp Intruder attack-type notes came from general knowledge — verify (wfuzz is not installed: check internal consistency with common wfuzz syntax and mark "(unverified flag)" if unsure).` },
  { f: '06-secrets-leaks-dorks.md', src: `~/bb-system/methodology/RECON.md P9 (2885–3214), §11 Google dorks (3242–3301), §12 GitHub dorks (3302–3332); ~/bb-system/methodology/cards/recon/github-leaked-secrets.md, database-leaks.md, wide-source-code-search.md; ~/.claude/skills/sec-88/references/web-recon-auth.md ("Information Disclosure — Dorking"); ~/.claude/skills/info-and-document-disclosure/SKILL.md (recon-relevant discovery). Verify the trufflehog flags (installed: run trufflehog --help, check --no-verification / --results semantics) and the gitleaks exit-code claim against the source text.` },
  { f: '07-browser-auth-crawl.md', src: `~/bb-system/methodology/AUTH-CRAWL.md (whole file — every step A0–A9, collection targets, safe-click rules, completeness gate, handoff); ~/bb-system/architecture/browser.md (browser-operator role, evidence capture); ~/bb-system/skills/bb-browser-ops/SKILL.md (consistency only). Capture method must stay generic (proxy history OR browser network log/HAR) — consistent with the current Floor rule 7 in ~/bb-system/SYSTEM-PROMPT.md.` },
  { f: '08-monitoring-changewatch.md', src: `~/bb-system/methodology/RECON.md P9 continuous-monitoring parts (2885–3214); ~/.claude/skills/web2-recon/SKILL.md (continuous monitoring scripts); ~/bb-system/methodology/COVERAGE-MODEL.md (coverage confidence, change-watch, budgets); ~/bb-system/skills/bb-js-drift-check/SKILL.md; ~/bb-system/skills/bb-learning-loop/SKILL.md. Verify the anew flag claims via local \`anew -h\`.` },
  { f: '09-quickref.md', src: `~/bb-system/methodology/RECON-QUICKREF.md; ~/bb-system/methodology/RECON.md §2 (61–90), §13 (3333–3345), §14 master chain (3346–3386), §15 tool index (3387–3494); ~/.claude/commands/recon.md and surface.md; ~/.claude/skills/web2-recon/SKILL.md (pipeline commands); ~/.claude/skills/bb-local-toolkit/SKILL.md ("Standard Recon Pipeline" ~265–345); ~/.claude/skills/sec-88/references/web-recon-auth.md ("Recon One-Liners & Quick Wins", recon only); ${R}/references/_sources/bootcamp-ch25-fuzzing-notes.md (Commands block). The distiller reported these verbatim commands lack rate caps — add caps: sec-88/web2-recon naabu/masscan/uncover lines, \`nuclei -l JS.txt\`, the bootcamp ffuf lines, the dnsx|httpx quick path. Also make the quickref consistent with the per-phase reference files 01–08 (same caps, same nuclei -etags, same corrected flags).` },
]

const AUDIT_SCHEMA = {
  type: 'object',
  properties: {
    file: { type: 'string' },
    bytes_before: { type: 'integer' },
    bytes_after: { type: 'integer' },
    missing_added: { type: 'array', items: { type: 'string' } },
    missing_cut_listed: { type: 'array', items: { type: 'string' } },
    corrections: { type: 'array', items: { type: 'string' } },
    floor_fixes: { type: 'array', items: { type: 'string' } },
    leakage_fixes: { type: 'array', items: { type: 'string' } },
    unverified_flags: { type: 'array', items: { type: 'string' } },
    source_conflicts: { type: 'array', items: { type: 'string' }, description: 'places where a SOURCE itself contradicts the floor or is wrong (report only; sources are not edited)' },
    notes: { type: 'string' },
  },
  required: ['file', 'bytes_after', 'missing_added', 'corrections', 'floor_fixes', 'leakage_fixes'],
}

phase('Audit')
const audits = await pipeline(FILES, (item) => agent(
  `You are an independent auditor-fixer for one reference file of the consolidated web-recon skill at ${R}. A different agent distilled it from the sources below; your job is to make it complete, correct and floor-safe against those sources, fixing it in place.

ASSIGNED FILE: ${R}/references/${item.f}
ITS SOURCES: ${item.src}
Also read the file's own "## Sources" and "Cut for size" sections and treat any source listed there as assigned.
${CORE}

Return the structured report (be specific: name the tool/flag/section for every item).`,
  { label: `audit:${item.f}`, phase: 'Audit', schema: AUDIT_SCHEMA, agentType: 'general-purpose' }))

const ok = audits.filter(Boolean)
log(`Audit done: ${ok.length}/${FILES.length} files reported`)
const missingReports = FILES.filter((_, i) => !audits[i]).map(x => x.f)
if (missingReports.length) log(`No audit report for: ${missingReports.join(', ')} — critic will re-check those fully`)

const CRITIC_SCHEMA = {
  type: 'object',
  properties: {
    coverage_matrix_path: { type: 'string' },
    source_sections_total: { type: 'integer' },
    covered: { type: 'integer' },
    cut_with_pointer: { type: 'integer' },
    missing_fixed: { type: 'array', items: { type: 'string' } },
    still_missing: { type: 'array', items: { type: 'string' } },
    duplication_fixes: { type: 'array', items: { type: 'string' } },
    consistency_fixes: { type: 'array', items: { type: 'string' } },
    skill_md_fixes: { type: 'array', items: { type: 'string' } },
    file_sizes: { type: 'array', items: { type: 'string' } },
    notes: { type: 'string' },
  },
  required: ['coverage_matrix_path', 'source_sections_total', 'covered', 'cut_with_pointer', 'still_missing'],
}

phase('Coverage')
const critic = await agent(
  `You are the cross-file completeness critic for the consolidated web-recon skill at ${R} (SKILL.md + references/01..09). Nine per-file auditors just audited and fixed each reference file; their reports are below. Your job: prove the skill "has all the knowledge" of the web-recon sources, close remaining gaps, and make the files consistent with each other.

PER-FILE AUDIT REPORTS (JSON): ${JSON.stringify(ok)}
FILES WITH NO AUDIT REPORT (check these fully yourself): ${JSON.stringify(missingReports)}

SOURCE UNIVERSE (web recon only; mobile/cloud-IAM/AD/network-internal content is out of scope for this skill):
- ~/bb-system/methodology/RECON.md — every "## " section (§0–§15, P1–P9; use: grep -n '^## \\|^### ' to list them)
- ~/bb-system/methodology/RECON-QUICKREF.md, AUTH-CRAWL.md (every A-section + completeness gate), COVERAGE-MODEL.md (recon-relevant sections)
- ~/bb-system/methodology/cards/recon/*.md (each file; proof-assistant-formal-verification-security.md is out of scope — just note it)
- ~/.claude/skills/web2-recon/SKILL.md, web-fuzzing/SKILL.md + references/*.md, subdomain/SKILL.md (each H2 section)
- ~/.claude/skills/sec-88/references/web-recon-auth.md (recon/dorking/fuzzing/WAF/fingerprinting sections; the auth/access-control parts are out of scope)
- ~/.claude/skills/bb-local-toolkit/SKILL.md (recon parts), osint-methodology/SKILL.md + offensive-osint (web-asset-discovery parts only), info-and-document-disclosure/SKILL.md (discovery parts)
- ~/.claude/commands/recon.md, surface.md
- ${R}/references/_sources/bootcamp-ch25-fuzzing-notes.md (operator's newly added source — every point must be covered)

TASKS
1. Build a coverage matrix: one row per source section (H2 level for big files; whole file for small ones) → which reference file(s) cover it, or "CUT → <file>#Cut" if listed in a Cut section with a pointer, or "OUT-OF-SCOPE (reason)", or "MISSING". Write it to ${R}/references/_sources/COVERAGE-MATRIX.md (a compact markdown table + totals + date 2026-12-15).
2. For every MISSING row: add the distinct knowledge compactly to the best-fitting reference file, or add a Cut pointer there. Re-mark the row.
3. Cross-file consistency: the same tool must carry the same rate-cap guidance, the same corrected flags and the same nuclei -etags everywhere; cross-references between files must be correct; remove large duplicated blocks across files in favour of a pointer ("see 05 §3") — small duplicates that keep a file self-contained are fine.
4. SKILL.md: check its pipeline-map table and descriptions match what the reference files actually contain; fix SKILL.md if not (do not change its frontmatter name; you may improve its description's trigger words; keep the original "Recon Doctrine" / "JS Mining" text verbatim).
5. Keep each reference ≤ 32 KB (tighten wording before cutting; never drop knowledge without a Cut pointer).
${CORE.replace('edit ONLY your assigned file(s)', 'edit ONLY files under ' + R)}

Return the structured report.`,
  { label: 'critic:coverage', phase: 'Coverage', schema: CRITIC_SCHEMA, agentType: 'general-purpose' })

return { audits: ok, missingReports, critic }
