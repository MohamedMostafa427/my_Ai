# 08 · Continuous monitoring, change-watch & coverage write-back

Watch the target for **deltas** (new subdomains, certs, URLs, routes, JS, commits), decide when a delta is *new evidence* that justifies re-running a pass, mark how confident coverage is, and close every pass with a MANIFEST + journal line. Monitoring is the Floor's **bounded automation exception**: deliberately launched by the operator, in scope, capped, output = leads. Passive by default; the few active watches (crawl, JS-hash GETs) are capped GETs of public assets. It **never auto-fires tests or acts on its own alerts**: it only decides what to re-stage.

## When to use
- After the first full recon pass, to stand up watches (once per target).
- At every ORIENT: before re-running any pass, check whether anything changed (recall first, §7).
- When a new cachebuster/bundle hash, new host, new cert SAN, new route, or new commit is seen.
- Before firing a desk lead that was mined from an older JS corpus (drift check, §5).
- At the end of every pass (MANIFEST + write-back, §9), and when deciding whether a surface may be marked "assessed" (§8).

## 1 · Monitoring spine — anew → notify → cron [passive: local diff + your alert channel]
- **anew** is the diff engine: appends only lines not already in the file and echoes **only the new ones**; order-preserving (unlike `sort -u`). Mid-pipe **without** `-q` so only new lines flow on; `-q` = no output at all (terminal "persist uniques" step); `-d` = print the new lines, append nothing (dry run: a watch built on `-d` never advances its baseline); `-t` = trim whitespace before compare (local `anew -h`). Because every stage pipes `| anew file`, re-running any pipeline later **is** a change-watch.
- **notify** routes deltas to Slack/Discord/Telegram/Teams/email/webhook; anew is the dedup gate, so you alert on deltas, not the whole set.
```bash
go install -v github.com/tomnomnom/anew@latest
go install -v github.com/projectdiscovery/notify/cmd/notify@latest
subfinder -d target.com -silent | anew subs.txt | notify -pc ~/.config/notify/provider-config.yaml -id recon -bulk -cl 2000
```
- notify flags: `-pc` provider YAML (default `~/.config/notify/provider-config.yaml`; keys `slack_webhook_url`, `discord_webhook_url`, `telegram_api_key`+`telegram_chat_id`), `-id` profile(s) e.g. `-id recon,alerts`, `-bulk` batch lines into one message, `-cl` char limit (default 4000), `-data`/`-i` read file, `-silent`.
- Seed each watch file once without notify (or with `anew -q`) so the first cron run doesn't dump the whole baseline into the channel.
- Keep provider config, crontab scripts and API keys **out of git** (webhook secrets).
- For katana JSONL, extract with jq first (`jq -r '.request.endpoint // empty' katana.jsonl | anew all_urls.txt`): grepping raw JSON pulls junk.

## 2 · New-subdomain watch [passive]
```bash
# daily, anew form (-rl = politeness toward the OSINT sources; the target sees nothing)
subfinder -d target.com -all -rl 50 -silent | anew subs.txt | tee -a new-subs.txt | notify -id recon -bulk
```
```bash
#!/bin/bash
# subs-watch.sh — comm form (no anew), adds Chaos
export PATH="$HOME/go/bin:$PATH"; . "$HOME/monitors/keys.env"   # cron env is minimal: PDCP_API_KEY etc. (chmod 600, never in git)
TARGET="target.com"; KNOWN="$HOME/monitors/$TARGET-subs-known.txt"; FRESH="$HOME/monitors/$TARGET-subs-fresh.txt"
subfinder -d "$TARGET" -silent > "$FRESH"
chaos -d "$TARGET" -silent >> "$FRESH"   # PDCP_API_KEY (fallback CHAOS_KEY)
# raw API: curl -s "https://dns.projectdiscovery.io/dns/$TARGET/subdomains" -H "Authorization: $PDCP_API_KEY" | jq -r --arg d "$TARGET" '.subdomains[] | . + "." + $d'
NEW=$(comm -23 <(sort -u "$FRESH") <(sort -u "$KNOWN" 2>/dev/null))
[ -n "$NEW" ] && { echo "NEW SUBDOMAINS: $NEW"; echo "$NEW" >> "$KNOWN"; }
# crontab: 0 8 * * * /bin/bash ~/monitors/subs-watch.sh >> ~/monitors/cron.log 2>&1
```
- Chaos API body = `{"domain":…,"subdomains":[labels]}` (labels, no apex): web2-recon's `jq -r '.[]'` emits the domain, a JSON array and junk, never FQDNs. ~60 req/min/IP; `chaos -count` 0 = not indexed, not "no subdomains".
- `subfinder -all` = every passive source (keyed ones need provider keys). Re-running the whole subdomain union (`02` §1) on cron and diffing `subs.txt` via anew is the canonical new-subdomain watch. Alternatives: `findomain -m` (monitoring mode), sublert, CertStream (`02` §10).
- New names are **P1 leads**, never auto-probed: clip against `scope.md` (wildcard vs listed hosts, exclusions), then the operator launches the hand-off:
```bash
# [active, operator-launched, in-scope names only] resolve + CNAMEs → live probe (profile cap wins)
dnsx -l new-inscope.txt -a -cname -resp -silent -r resolvers.txt -rl 10 -o new-resolved.txt
awk '{print $1}' new-resolved.txt | sort -u | httpx -sc -title -td -j -rl 10 -H 'User-Agent: bugbounty-<handle>' -o new-live.jsonl   # pinned UA (default rotates)
```
- CNAME column → takeover triage (`02` §8): candidates only; a takeover **claim** needs program permission.

## 3 · Certificate-transparency watch [passive]
```bash
curl -s 'https://crt.sh/?q=%25.example.com&output=json&exclude=expired&deduplicate=Y' | jq -r '.[] | (.name_value, .common_name)' | tr 'A-Z' 'a-z' | sed 's/^\*\.//' | grep -E '\.example\.com$' | sort -u | anew ct-names.txt | notify -id recon -bulk
curl -s 'https://api.certspotter.com/v1/issuances?domain=example.com&include_subdomains=true&expand=dns_names' | jq -r '.[].dns_names[]' | sed 's/^\*\.//' | anew ct-names.txt   # keyless fallback (rate-limited; free token raises it)
curl -s 'https://crt.sh/?q=Example+Corporation&output=json' | jq -r '.[].name_value' | sort -u | anew ct-org-names.txt   # org pivot (sibling brands): q= is reliable, ?O= unofficial
timeout 120 tlsx -ctl -j -o ct_stream.jsonl -silent   # live CT firehose (every domain): NEVER self-terminates, always bound it
jq -r '.subject_an[]?, .subject_cn // empty' ct_stream.jsonl | grep -E '\.example\.com$' | sort -u | anew ct-names.txt
```
- crt.sh JSON is undocumented, caps rows and times out on busy zones (`exclude=expired` itself can stall them: drop it) → retry, `psql -h crt.sh -p 5432 -U guest certwatch`, certspotter, or Censys certificates.
- `tlsx -ctl` sees only certs logged **while it runs**: a 120 s cron window samples, it doesn't watch → poll crt.sh/certspotter on cron; run `-ctl` only as a long-lived bounded collector. `-cb` streams each log from index 0 (oldest certs) and `-cti <sourceID>=<index>` sets a per-log start index: neither belongs in a short window.
- CT lag: new certs surface minutes to hours after issuance, so absence ≠ nonexistent (re-poll before concluding). CT names are historical (many dead) → resolve before calling them live. SAN/CN names (CT, or `tlsx -san -cn` live grabs = [active]) routinely include third-party hosts → leads for re-scoping, never probe targets.

## 4 · New-URL / route watch [passive archives · active crawl]
```bash
TARGET=target.com; TARGET_RE=${TARGET//./[.]}; inscope(){ grep -iE "^https?://([a-z0-9-]+[.])*${TARGET_RE}(:[0-9]+)?(/|\$)"; }   # wildcard scope; listed hosts → allowlist grep
gau --subs --fp --blacklist png,jpg,css,woff,svg,ico "$TARGET" | inscope | anew urls.txt | notify -id recon -bulk   # [passive] archives
gau --subs --from "$(date -d '1 month ago' +%Y%m)" "$TARGET" | inscope | anew urls.txt                              # [passive] recent-feature window
uncover -q dorks.txt -e google -j -l 20 -silent | jq -r '.url // empty' | inscope | anew dork-hits.txt | notify -id recon -bulk   # [passive] dork watch (weekly)
K="katana-$(date +%F).jsonl"; katana -u "https://$TARGET" -d 3 -jc -rl 100 -rd 1 -ct 30m -j -o "$K" -silent >/dev/null   # [active] capped + time-boxed
jq -r '.request.endpoint // empty' "$K" | inscope | anew urls.txt | notify -id recon -bulk
jq -r '.request.endpoint // empty' "$K" | inscope | unfurl -u format '%d%p' | anew routes.txt | tee "routes-netnew-$(date +%F).txt"   # [offline] route-list diff
```
- `gau --from/--to YYYYMM` = recent-feature hunting; `--fp` drops param variants, `--blacklist` static noise (archive-side filters, no target traffic).
- katana is **[active]**: `-rl 100 -rd 1` at most (lower to the profile cap); default `-fs rdn` follows every subdomain → `-fs fqdn` or `-cs <regex>` when scope isn't a wildcard; never `-aff` (fills **and submits** forms).
- Archive tools return out-of-scope siblings → `inscope` before anew, so alerts and anything active downstream stay in scope.
- **Dork watch** [passive: search API, not the target]: `dorks.txt` = the `06` §6 file-exposure dorks per in-scope apex, one per line (split `·` alternatives, drop `#` trailers). uncover `google` = Google Custom Search JSON API (key + CX: `google` entry `KEY:CX` in its provider-config or `GOOGLE_API_KEY`+`GOOGLE_API_CX`; verify access); built-in pace 1 call/3 s, ≤10 results per call → keep `-l` small; default `-f` prints only the host → `-j` + `.url`. A newly indexed config/log/backup = new evidence (§7) → scope check, then the operator's [active] one-shot HEAD re-check (`04` §1). Pagodo/Snitch-type monitors only via an official API, never by scraping HTML (CAPTCHA wall, `06` §6).
- Net-new routes (COVERAGE-MODEL §6) mark that surface `changed` (§7). Crawls vary run to run: confirm a "new" route against the JS/route table before resetting confidence.

## 5 · JS change detection [active — GETs of public assets]
```bash
#!/bin/bash
# js.sh — save + hash each bundle (≈1 req/s), alert on new/changed; rebuild js-urls.txt from the entry page first (drift step 2)
export PATH="$HOME/go/bin:$PATH"; cd "$HOME/monitors" || exit 1; d="js/$(date +%F)"; mkdir -p "$d"
while read -r u; do sleep 1; f="$d/$(printf %s "$u" | sha256sum | cut -c1-16).js"
  curl -sf --max-time 30 "$u" -o "$f" || { echo "FETCH-FAIL $u" >&2; continue; }
  head -c 512 "$f" | grep -qiE '<!doctype|<html' && { mv "$f" "$f.challenge"; continue; }   # interstitial ≠ change: quarantine
  echo "$u $(sha256sum < "$f" | cut -d' ' -f1)"
done < js-urls.txt | anew js-hashes.txt | notify -id jswatch -bulk
# crontab: 0 */6 * * * /bin/bash ~/monitors/js.sh >> ~/monitors/cron.log 2>&1
```
- A frozen `js-urls.txt` misses renamed/content-hashed bundles and new `?v=` cachebusters → re-derive the bundle refs from the entry page each run, then hash.
- A changed/new hash → re-mine **that bundle only, from the saved copy** (no extra traffic): `trufflehog filesystem <file> --no-verification`, `jsluice urls`/`secrets` (`04` §4, `06` §3); Mantra re-fetches live ([active], `-t ≤10`). New JS is the single highest-yield re-scan trigger.
- **Drift procedure** (skill `bb-js-drift-check`, `~/bb-system/skills/bb-js-drift-check/SKILL.md`): (1) baseline from disk, no traffic (last harvest's hashes/verbs/endpoints under `recon/`; memory says where) → (2) read the current cachebuster from one public page; **same as recorded → STOP, log one line** → (3) re-harvest every referenced bundle + lazy chunk + `.map`; on a bot challenge use a real browser loading the page normally, then same-origin `fetch`; never craft clearance cookies/headers or solve challenges with tooling; a hard block on your source = stop → (4) diff UTF-8 bytes + sha256 per bundle and the extracted endpoints/URL strings, RPC verbs/actions, feature flags and sink counts (`innerHTML`, `v-html`, `dangerouslySetInnerHTML`, `.html(`, `eval`, `postMessage` listeners, sanitizer calls) → (5) classify **byte-identical** (cachebuster-only, no re-mine) · **changed, 0 net-new** (routine rebuild, lead-set stays current) · **any net-new** (re-mine that bundle, feed each item to Hypothesize) → (6) persist `recon/js-drift-<date>/` (hashes, verbs, NETNEW lists, short MANIFEST.md) → (7) journal line; new cachebuster into engagement memory (and the target's project skill, if it has one).
- Verify: every bundle fetched 200 with no challenge body · counts compared against the recorded baseline · results + new cachebuster on disk and in memory.
- Pitfalls: a challenge/interstitial saved as a "bundle" looks like a change → quarantine, never diff; JS `.length` ≠ bytes on minified UTF-8 (in-browser `new TextEncoder().encode(s).length`; on disk `wc -c`); browser tools may redact/truncate minified JS (keep the structural extract); CDN-cached pages need a cache-busting control before "unchanged".

## 6 · GitHub commit & org watch [passive: GitHub API, not the target]
```bash
#!/bin/bash
# github-watch.sh — alert on new commits touching security-relevant code
REPO="TargetOrg/target-app"; LAST_SHA="$HOME/monitors/$(echo $REPO | tr / _)-last-sha.txt"
GH(){ curl -s ${GITHUB_TOKEN:+-H "Authorization: Bearer $GITHUB_TOKEN"} "https://api.github.com/repos/$REPO/$1"; }   # own token: unauthenticated = 60 req/h
CURRENT=$(GH 'commits?per_page=1' | jq -r '.[0]?.sha // empty' 2>/dev/null)
[ -z "$CURRENT" ] && exit 1   # API error / rate limit: keep the old marker
KNOWN=$(cat "$LAST_SHA" 2>/dev/null)
if [ "$CURRENT" != "$KNOWN" ]; then
  echo "New commit on $REPO: $CURRENT"; echo "$CURRENT" > "$LAST_SHA"
  GH "commits/$CURRENT" | jq -r '.files[]?.filename' | grep -E "auth|middleware|route|permission|role|admin"
fi
# crontab: */30 * * * * /bin/bash ~/monitors/github-watch.sh >> ~/monitors/cron.log 2>&1
```
- `per_page=1` inspects only the newest commit → on a delta walk the whole range in your clone: `git -C clone fetch -q && git -C clone log --name-only --format= "$KNOWN..$CURRENT" | sort -u`.
- Range secret scan (own clone; `06` §1): `trufflehog git file://./clone --since-commit "$KNOWN" --no-verification --json --no-update --fail` (exit 183 = hits → alert) · `gitleaks git -v --log-opts="--all $KNOWN..$CURRENT" --redact=80 -b gl_prev.json -f json -r gl_new.json ./clone` (`-b` baseline suppresses already-known leaks; exits 1 on leaks, tune `--exit-code`; no `--fail`).
- Org watch: `gh repo list TargetOrg -L 1000 --json nameWithOwner,pushedAt -q '.[] | .nameWithOwner + " " + .pushedAt' | anew org-repos.txt | notify -id recon -bulk` (new repo or push) · `gh api orgs/TargetOrg/members --paginate -q '.[].login' | anew org-members.txt` (public members; personal repos = #1 missed spot). gh in cron reads `GH_TOKEN`/`GITHUB_TOKEN`. New repo/member/gist → full secret pass (`06` §1).
- A self-hosted forge (`gitlab.example.com`, Gitea, GHES) is a target asset → [active]: operator-launched, slow.

## 7 · Change-watch doctrine — when to re-run, when not [passive: desk]
**New evidence (re-run the affected pass, scoped to the delta):**
- Redeploy with real change: new cachebuster/bundle hash **and** bytes differ → drift check (§5); net-new verbs/endpoints/sinks → re-mine + re-stage.
- New in-scope host/subdomain/cert SAN (after scope check), new route/endpoint in the route list, new feature/product page, new API schema version.
- New repo/commit/member/gist in the org; new leak source naming the target.
- Program changes (scope expansion, new asset) or a control change observed on a previously blocked lead.
- Mark the surface `changed` on the coverage map, **reset its coverage confidence**, and re-rank it up: `recently_changed: true` in the host signals → `w_fresh` in `~/bb-system/tools/host_score.py` (`03` §9).
- Not target evidence, but a cheap scoped re-run: a nuclei template release → `nuclei -ut`, then [active] `nuclei -l live-hosts.txt -nt $EX -H 'User-Agent: bugbounty-<handle>' -rl 50 -ni` (`-nt` = only templates new in the latest release; `$EX` = `-etags dos,intrusive,fuzz,fuzzing,bruteforce,default-login,creds-stuffing -et tok_verify.txt`, `06` §8; rebuild `tok_verify.txt` after `-ut`).

**Not new evidence (do NOT re-run):**
- No new cachebuster → a "just in case" drift pass only re-confirms.
- Cachebuster bump with byte-identical bundles → record hashes, no re-mine.
- Passes recorded as **exhausted** in memory/journal, with nothing changed: re-firing dead ground.
- Passive deep-recon re-runs with no new host/feature/redeploy: expect 0 net-new.
- A host that blocks your source (WAF/CDN block on the tester): repeated probes won't clear it and read as evasion → stop, log, route through the program (allowlist request). Never bot-evade.

**Recall first:** grep/jq `hunt-memory/journal.jsonl`, memory topic files, `notes.md` and past session transcripts for the host/endpoint/verb/technique before staging; refuted or exhausted → it needs new evidence before it is fired again.

**Snapshot every engagement:** JS-bundle hashes + route/endpoint list per host, so the next visit can diff. Change-watch decides *what to re-stage*; operator still fires. Enterprise PR/CI/webhook (GitHub-Action) automation against the target is not adopted (out of scope).

## 8 · Coverage confidence marks [passive: desk]
- **Worldview object** (COVERAGE-MODEL §1), kept in engagement memory beside the prose log (no vector store): **(a)** per-target threat model (assets, roles, trust boundaries, entry points; record each threat excluded as unreachable *with its reason*: it becomes the "not tried and why" of a clean negative); **(b)** surface-coverage map (below); **(c)** per-role access map, `allowed | denied | not-tried` per sensitive route with logged-out as negative control (`07` A0–A3), the baseline for judging IDOR/BOLA.
- "Covered" = every applicable `~/bb-system/methodology/WSTG-CHECKLIST.md` row has a disposition (agent `bb-wstg-auditor`), not only the cards someone thought of. The materialized test plan (`FEATURE-PLAYBOOKS.md` → `plan()` → `~/bb-system/tools/testplan.py`) = *what to try* (scenario + `status`); the coverage map = *what was tried*; one store, and a scenario's terminal disposition updates the map directly.
- Every statement entering coverage memory is tagged **fact** (validator-passed, operator-confirmed, or deterministic observation like a 404/header) or **hypothesis** (hunch, unverified "looks clean"). Only facts may drive a stop decision; promoting a hypothesis to fact takes the same oracle discipline as a finding.
- Per surface (host × route-template × feature): `cards_attempted[]`, disposition per card `confirmed | refuted | unreached | blocked-by-control`, plus a confidence mark:

| Mark | Meaning |
|---|---|
| `scanned (low-confidence, 1 pass)` | one non-deterministic pass: **never** "clear" |
| `assessed / no-signal (≥2)` | ≥2 **independent fresh-context** passes agree (different angle, not the same transcript continued) |
| `changed` | delta observed since last assessment → confidence reset |

- ≥2 is the principle, not a vendor number (never import XBOW's "4"); the count is an operator call per the effort budget. Passes stay floor-bound (`max_rps_global` / concurrency caps, operator fires).
- **Effort budget** = operator-set ceiling (time / number of staged-fire rungs) allocated by host score (`03` §9): top-ranked surface gets the ≥2-pass treatment, low-ranked a single breadth pass. One in-scope host → scoring is a no-op.
- A target is `assessed` deliberately: ranked surfaces meet the ≥2 bar **and** the budget is spent, not when tired. "Assessed" is a fact and goes to memory with the coverage map, so the next session resumes instead of restarting.
- A clean negative names what was enumerated and resolved to nothing (tools, sources, hosts, payload sets) so the next pass doesn't re-burn it. A version/fingerprint match alone is `unreached`, not a finding.
- **Endpoint interest score** (ordering prior for staging, never a severity: the validator bands severity; offensive-osint SKILL §20, osint-methodology §12.2–12.3). Classify each endpoint from the capture/spec (or one OPTIONS + one logged-out GET, [active]): `url, method, source[], auth_required` (logged-out 200 vs 401/403), `auth_type` (`WWW-Authenticate`), `rate_limited` (`RateLimit-*`/`X-RateLimit-*`), `cors_policy`, keywords, schema leaks, verbs (`Allow`). Points: unauth write +40 (seen in capture/spec; never fire anonymous writes to score it) · open GraphQL introspection +35 · undocumented method accessible +30 · ACAO reflects Origin + `Allow-Credentials: true` +25 · path keyword (`admin internal debug user password token key export upload backup config secret private delete purge wipe`) +20 · stack trace/ORM class in an error +20 · `api_key=`/`apikey=`/`token=`/`access_token=` in the URL +15 · ACAO `*` +10 · no rate-limit headers +10 (read headers; never burst to test). ≥70 → stage first.
- All of this is planning and accounting: it stages nothing and fires nothing.

## 9 · Per-pass MANIFEST + journal write-back [passive: desk]
- **Collect everything as you go** (Brain §9.1): anything fetched/rendered/fired hits disk raw *before* reasoning; named, dated, deduped (hash/normalize), written as collected (a dropped session leaves the harvest on disk). Redact cookies/secrets/PII in anything that ships; never persist a PII dump.
- **MANIFEST.md** in `recon/<pass>-<date>/` (or `recon/js-drift-<date>/`): what was collected (files, counts, hashes), tools + exact commands + caps used, scope clip applied, **net-new vs the inherited fingerprint/baseline**, what remains unharvested, dispositions, coverage marks changed.
- **Journal**: one line per pass in `hunt-memory/journal.jsonl`: `ts, phase, target, action, result, evidence path`.
- **Reproduction package** (osint-methodology §24.2–24.4): per run a JSONL log (`run_id`, UTC timestamps, tool versions), SHA-256 of every downloaded artifact, raw req/resp, screenshots/WARC or SingleFile page archives, evidence stored read-only; late-arriving tool output joins via JSON sidecar files + the MANIFEST, not by re-running earlier stages.
- **Live results**: technique outcomes go to engagement `hunt-memory/` (never onto shared symlinked cards); arsenal techniques also get their own `## Live results` row. Refutations are first-class.
- **Memory**: patch the topic file (dispositions, evidence paths, don't-re-fire rules, open blockers, current cachebuster); narration and step logs belong in the journal/manifests. MEMORY.md stays an index (one ≤~200-char line per topic, ≲2,500 chars total; near the cap consolidate: merge topics, drop superseded lines); topic files ≲10k. Index line and topic file must never disagree. Never store secrets, cookies or third-party PII.
- **Route each lesson to exactly one home** (skill `bb-learning-loop`, `~/bb-system/skills/bb-learning-loop/SKILL.md`): pass log → journal · technique outcome → `## Live results` · target-specific repeatable procedure → project skill `<engagement>/.claude/skills/<target>-<slug>/SKILL.md` · any-target procedure → `~/bb-system/skills/bb-<slug>/SKILL.md` + `ln -s ~/bb-system/skills/bb-<slug> ~/.claude/skills/bb-<slug>` · proven cross-target primitive → arsenal via `writeup-ingest` (`source_type: internal-hunt`), never a second arsenal · durable fact/decision → memory topic file (+ index line if a new topic).
- Skill format: frontmatter `name` + `description` (says *when to load*), then When to use / Procedure / Pitfalls / Verification; patch an existing skill before making a near-duplicate; a skill holds steps, never scope, severity or authorization.
- Run the loop when a pass finishes (any outcome), a multi-step workflow worked, a dead end led to the working path, the operator corrected you, or memory exceeds its budget. Check: journal line exists · each lesson in exactly one home · MEMORY.md within budget · a new skill shows in the session's skill list.

## Decision gates & pitfalls
- anew `-q` mid-pipe silently stops forwarding; `-d` never writes. `uro -o` appends (opens the file `a+`): stale results accumulate → `rm` first in re-run scripts.
- cron runs with a minimal env: PATH lacks `~/go/bin`, shell-rc keys are absent, and crontab env lines are not expanded (`PATH=$HOME/bin:$PATH` fails, `man 5 crontab`) → `export PATH` + source a chmod-600 key file inside each script. An unescaped `%` in a crontab command line = newline (keep `date +%F` inside scripts). Log stderr: a silently failing job looks like "no change".
- `httpx` name clash: a pip-installed Python `httpx` CLI can shadow ProjectDiscovery's in PATH (`which -a httpx`) → call `~/go/bin/httpx` in scripts.
- Chaos raw API: labels under `.subdomains`, no apex (§2). Commit watch: `per_page=1` sees one commit; an API error must not overwrite the last-SHA marker.
- `tlsx -ctl` never terminates → always `timeout`; a short window only samples. `dnsx -rl` default `-1` = unlimited → always set.
- crt.sh: `?O=` (Subject-O) is unofficial → `q=<org>`; drop `exclude=expired` when a busy zone stalls.
- Monitoring alerts are leads; nothing alerts → fires. A new name/URL goes through scope check before any active tool.
- Don't treat a challenge page, CDN-cached HTML or a truncated browser extract as a JS change; a frozen JS URL list misses renamed bundles.
- One pass ≠ clear; a coverage claim without a fact tag must not close a surface.

## Floor & rate caps
- Passive by default. Active pieces (katana crawl, JS-hash GETs, drift re-harvest, new-name resolve/probe) are in-scope GETs of public assets, logged out (no session cookies), spaced (JS ≈1 req/s), capped (`katana -rl 100 -rd 1`, `dnsx`/`httpx -rl 10`, or the engagement profile cap: `max_rps_global` / concurrency caps win), operator-launched (installing the crontab is the launch).
- Manual/low-volume profiles (`manual_low_volume=true`, 1 rps): the cron runs passive watches only (subfinder, Chaos, crt.sh/certspotter, gau, search-API dorks, GitHub); active watches become operator one-shots.
- Cron schedules stay modest (subs daily, dorks weekly, JS every 6h, commits every 30 min against GitHub, not the target).
- Alerts never trigger tools: new names/URLs/bundles are scope-checked and re-staged; the operator fires. Takeover candidates: claims need program permission (`02` §8).
- Hosted APIs (Chaos, crt.sh, certspotter, Google CSE, GitHub) receive only the bare indicator. notify posts to a third-party chat service → names/URLs/hashes only, private channel; never pipe secret-scanner output, cookies or PII into it. Keys/webhooks stay out of git.
- Secrets from re-fired scans are reported, never used: `trufflehog --no-verification` (verification = authenticating with the secret; `06` §10). Third-party PII in a new commit or archive: one redacted record, then stop.
- No state-changing crawl options (`katana -aff`). Never bot-evade: a real browser loading pages normally only, no clearance-cookie/header crafting, challenge solvers or UA/IP/TLS rotation; a block on your source → stop, log, route through the program.
- nuclei re-runs (§7) always carry `$EX` (`06` §8: `dos,intrusive,fuzz,fuzzing,bruteforce,default-login,creds-stuffing` tags + `-et tok_verify.txt`), `-rl`, a pinned UA, and no shared OOB (`-ni` or your own interactsh); never `-esc`/`-dast`/`-fuzz`.

## Outputs to persist
Monitor state in `~/monitors/` (scripts without secrets, `keys.env` chmod 600 outside git, `cron.log`); copy acted-on deltas into `recon/<pass>-<date>/`. Files: `subs.txt`, `new-subs.txt`, `ct-names.txt`, `ct-org-names.txt`, `urls.txt`, `dorks.txt` + `dork-hits.txt`, `katana-<date>.jsonl`, `routes.txt` + `routes-netnew-<date>.txt`, `js-hashes.txt` + `js/<date>/` (saved bodies, `*.challenge` quarantined), `*-last-sha.txt`, `org-repos.txt`, `org-members.txt`, `recon/<pass>-<date>/MANIFEST.md`, `recon/js-drift-<date>/` (hashes, verbs, NETNEW lists, MANIFEST), coverage-map updates (marks + fact/hypothesis tags, `recently_changed`), `hunt-memory/journal.jsonl` line, memory topic patch + index line.

## Sources
- `~/bb-system/methodology/RECON.md`: §1 The recon Floor; P1 `crt.sh` (q= vs O=), `tlsx` (-ctl); P2 `chaos`, `findomain` (-m), `crt.sh + certspotter fallback`, `anew`, P2→P3 handoff; P4/P7 `anew`, `gau` (--from/--to, --fp, --blacklist), `katana` caps, `unfurl`, `uro`, P7 one-shot `inscope()`; P9 Floor caveats, `trufflehog`/`gitleaks` (--fail/183, --exit-code, -b, range), `nuclei` (-nt, -etags), `notify`, `anew + cron`, Chaining (6); §10 Incremental dedup across runs.
- `~/bb-system/methodology/COVERAGE-MODEL.md`: §1 worldview object (a/b/c, WSTG seeding), §2 adjudication on entry, §3 coverage confidence, §4 host scoring, §5 effort & stop budget, §6 change-watch, §7 storage & floor.
- `~/bb-system/skills/bb-js-drift-check/SKILL.md`: When to use, Floor gate, Procedure, Pitfalls, Verification.
- `~/bb-system/skills/bb-learning-loop/SKILL.md`: When to use, Procedure (routing, skill format), Memory budget, Recall before you act, Verification.
- `~/bb-system/SYSTEM-PROMPT.md`: §1 Floor, §3 Write-back, §9.1 Collect everything.
- `~/.claude/skills/web2-recon/SKILL.md`: CONTINUOUS MONITORING SETUP (New Subdomain Alerts, GitHub Commit Watch).
- `~/.claude/skills/offensive-osint/SKILL.md` §20; `references/helpers-and-automation.md` §34 (evidence handling), §36 (sidecars) · `~/.claude/skills/osint-methodology/SKILL.md` §12.2–12.3, §24.2–24.4, §26 (CT lag).
- `~/bb-system/skills/bb-hunt-methodology/references/08-osint-recon.md`: "OSINT Techniques: Chapter 3 - Search Engines" (Topics: Defensive countermeasures, continuous dork monitoring; Ops: CAPTCHAs → official APIs) · `~/bb-system/knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-3.md`: Defensive Countermeasures & OpSec Recommendations (continuous dork monitoring).
- Local checks 2026-12-15: `anew -h`, `gau -h`, `katana -h`, `dnsx -h`, `subfinder -h`, `nuclei -h`, `trufflehog --help`, `uro -h`, `gh repo list/api --help`, `gh help environment`, `man 5 crontab`; Go-module-cache source of chaos-client v0.5.2 (API body, `PDCP_API_KEY`), tlsx v1.4.0 (`-ctl/-cb/-cti`, `subject_an`/`subject_cn`) and uncover v1.2.1 (`-q` file, `-e google` agent, `GOOGLE_API_KEY`/`GOOGLE_API_CX`, 1 call/3 s, `num` ≤10, default `-f` → host, `-j` `.url`); jq filters tested.

## Cut for size — see source
- DFD + STRIDE table, abuse-case trees, `pytm`/Threagile models (threat model (a)): COVERAGE-MODEL.md §1 "Building (a)".
- Host-score formula, weights, signal keys: COVERAGE-MODEL.md §4 + `~/bb-system/tools/host_score.py` (`03` §9 only points there).
- Full secrets/scanning glossaries (trufflehog, gitleaks, jsluice, Mantra, SecretFinder, noseyparker, nuclei modes, interactsh, cloud_enum, S3Scanner, GrayHatWarfare, dorks): RECON.md P9 + `06`.
- crt.sh `?id=<n>` single-cert pull; tlsx live-scan max flags (`-sa -san -cn -so -jarm -ja3 …`): RECON.md P1 `crt.sh`/`tlsx` + `01` §6.
- subfinder keyed-source list, `-cs` provenance, `-rls` per-provider caps: RECON.md P2 `subfinder` + `02` §1.
- web2-recon go/no-go scoring ("recent code/feature changes +1") and 5-minute rule: web2-recon SKILL.md "TARGET SCORING", "THE 5-MINUTE RULE".
- Interest-score severity bands (≥90/70/50/25) and per-signal attack-path hint templates (exploitation steps, many floor-violating writes/claims: NOT DONE): offensive-osint SKILL §20 "Thresholds", §39; osint-methodology §12.4.
