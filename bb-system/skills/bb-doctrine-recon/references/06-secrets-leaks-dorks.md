# 06 · Secrets, leaks, dorks, templated scanning & OOB

Output is **leads** for the validator, never findings. **[passive]** = third-party indexes / your disk only; **[active]** = packets to target or target-owned assets (operator fires, bounded, in scope).

> **Found secrets are reported, never used**: never authenticate with a recovered credential/token/key, not even "just to check". Verification stays **off** (`trufflehog --no-verification`; key-verifying nuclei templates excluded, §8); liveness checks and the one permitted exception: §10.

## When to use
- Engagement start (cheap wins); any new org/repo/member, JS bundle or host.
- Consumes `live-hosts.txt` (`03`) and the JS set (`js_urls.txt`, `./js`; mining = `04` §4); leaked hosts/CI/API shapes seed hypotheses.

## 1 · Org, members & repos — leaked code and secrets [passive]
- Scan the org **and its developers' personal accounts** (#1 missed spot) + GitLab/Bitbucket mirrors. Tie devs to the org by corporate commit emails (`api.github.com/users/<u>/events/public`; `<repo>/commit/<sha>.patch` `From:`); include staff **dotfiles** repos (`.gitconfig .bashrc .ssh/config .aws/config` → internal hosts, AWS profile names, corp email domain; no personal data).
- Commonly missed: **PR refs** (`refs/pull/<n>/head`: survive fork deletion + history rewrites), gist revisions, **force-pushed/deleted commits**, issue/PR/gist comments, wikis, **Actions/CI logs & artifacts** (readable → downloadable; redaction not guaranteed), **public image layers** (Docker Hub/GHCR/Quay), pastes, buckets (§5).
- Prioritize repos flipped **private→public** (or forks of once-private ones): full pre-public history. Take variable names from committed `.env.example`/config templates (`DB_PASSWORD`, `*_API_KEY`); hunt them **with values** in history, gists, bundles, CI logs.
- Self-hosted forges (`gitlab.example.com`, Gitea, GHES) = **target assets → [active]**: scope-check, operator fires, clone public projects slowly, scan locally (trufflehog `--endpoint=`; `gitlab` needs a controlled-account token). GitLab `internal` projects: readable by any signed-in user, so a controlled account (open sign-up, program permitting) widens `/explore/projects` past public; mine configs, CI, test fixtures (`phpunit_*.xml` DB creds), history.

```bash
# clone every org repo (drop --depth 1 for history/PR refs; under recon/<pass>-<date>/clones)
gh repo list TargetOrg --limit 1000 --json nameWithOwner,sshUrl | jq -r '.[].sshUrl' | while read -r repo; do dst="clones/$(basename "$repo" .git)"; git clone --depth 1 "$repo" "$dst" 2>/dev/null || true; done
# PR refs + gist history BEFORE scanning (git mode then sees commits unreachable via log --all)
git -C "$REPO_DIR" fetch origin '+refs/pull/*/head:refs/remotes/origin/pr/*'
git clone https://gist.github.com/GIST_ID.git ; gitleaks git -v --log-opts="--all" GIST_ID
# all refs/tags + history grep (deleted secrets, branch-only CI/devcontainer config)
git -C "$REPO_DIR" fetch --all --tags --prune
git -C "$REPO_DIR" for-each-ref --format='%(refname:short)' refs/remotes/origin refs/tags | while read -r ref; do git -C "$REPO_DIR" grep -nI -E 'pull_request_target|workflow_call|id-token: write|secrets: inherit|remoteEnv|containerEnv' "$ref" || true; done
git -C "$REPO_DIR" log --all -p -G 'gh[pousr]_|github_pat_|BEGIN [A-Z ]+PRIVATE KEY|internal.*https?://' -- .
```

### trufflehog (v3) — detectors, verification OFF [passive: disk / GitHub API]
Install `go install github.com/trufflesecurity/trufflehog/v3@latest` (`/v3` required; pip `trufflehog3` = another tool).
```bash
trufflehog filesystem ./js ./extracted ./clones --no-verification --filter-unverified --json --concurrency=16 --archive-max-depth=8 --no-update 2>/dev/null | tee th_fs.jsonl
trufflehog git file://./clones/REPO --no-verification --json --concurrency=16 --no-update 2>/dev/null | tee th_git.jsonl
GITHUB_TOKEN=$GH_PAT trufflehog github --org=TargetOrg --no-verification --include-members --include-wikis --issue-comments --pr-comments --gist-comments --json --concurrency=8 --no-update 2>/dev/null | tee th_gh.jsonl
GITHUB_TOKEN=$GH_PAT trufflehog github-experimental --repo=https://github.com/TargetOrg/repo.git --object-discovery --no-verification --json --no-update 2>/dev/null | tee th_ghx.jsonl
trufflehog docker --image=targetorg/app:latest --no-verification --json --no-update | tee th_docker.jsonl  # or --namespace=targetorg / ghcr.io/<ns>
```
- Sources: filesystem|git|github|github-experimental|gitlab|docker|s3|gcs|postman|jenkins|elasticsearch|huggingface|circleci|travisci|syslog|stdin|multi-scan.
- `--no-verification` ⇒ every hit is `unverified` (detector match): report those. `--results=` only filters (default verified,unverified,unknown): `verified` + `--no-verification` = empty. Noise: `--filter-unverified`, `--filter-entropy=3.0`. git: `--max-depth`; `--trust-local-git-config` skips the temp re-clone (own clones only: foreign `.git/config` can run commands).
- github: classic PAT (fine-grained unsupported for org scans), `--concurrency ≤8` (API limits), `--include-wikis`, gists on by default (`--ignore-gists`). `github-experimental --object-discovery` = unreachable/deleted-commit blobs no clone sees. Other flags: Cut.
- **Verification = a read-only call authenticated with the secret** (sts:GetCallerIdentity, Slack auth.test…) = using it. Only if the engagement explicitly permits: drop `--no-verification`, add `--results=verified,unknown` (`unknown` = provider unreachable ≠ dead). `trufflehog analyze` (enumerates the key's permissions) = **NOT DONE — floor**.

### gitleaks — regex+entropy, full history, no verification [passive]
```bash
gitleaks git -v --log-opts="--all" --max-archive-depth 8 --redact=80 --report-format json --report-path gl_git.json /path/to/repo
gitleaks dir -v --max-archive-depth 8 --redact=80 --report-format json --report-path gl_dir.json /path/to/js-or-extracted
curl -s https://TARGET/app.js | gitleaks stdin -v --redact=80  # [active] one fetch
```
- `--max-archive-depth` default **0 = off**; `--redact[=N]` % (bare = 100); `-b` baseline suppresses known; `-c` `.gitleaks.toml` for org prefixes. **No `--fail`/183**: exits **1** on leaks (`--exit-code <int>`). Modes, `--log-opts` ranges, `-f`/`-r`, config precedence, upstream status: Cut.

### Others (breadth / scale) [passive]
```bash
noseyparker scan --datastore np.datastore --jobs 8 --github-org TargetOrg ./clones 2>/dev/null; noseyparker report --datastore np.datastore --format json > np-report.json
ggshield secret scan path -r . ; ggshield secret scan repo {path-or-url}
python3 ~/tools/GitDorker/GitDorker.py -t "$GH_PAT" -d ~/tools/GitDorker/Dorks/alldorksv3 -q "$TARGET" -org
```
- noseyparker: datastore dedups a key across forks; no verification. **Retired → Praetorian Titus**; flags version-dependent (Cut).
- ggshield scans via the GitGuardian API (key) → content leaves your box: public material only. gitleaks = breadth/history; trufflehog = detector depth.

## 2 · Wide source-code search engines [passive]
Platforms: GitHub Code Search (UI = regex; REST/`gh search code` = legacy, **no regex, default branch only**), GitLab Exact Code Search (Zoekt; files <1 MB, <20,000 trigrams) + Advanced Search (comments/commits/wikis), Sourcegraph (`type:diff`/`type:commit`: no-clone pivot to deleted/branch strings), Sourcebot, SearchCode, Grep.app. Syntax differs: adapt dorks.
Method: index search → repos/owners/paths → **high-signal files** (CI/CD, IaC, devcontainers, SSO/OIDC/SAML, internal URLs, sinks: exec, template render, SSRF fetchers, deserializers, ZIP extract, YAML load) → clone for history/PCRE2 → secret scanners.
```text
org:target path:.github/workflows ("pull_request_target" OR "workflow_run" OR "ACTIONS_STEP_DEBUG")
org:target path:.github/workflows ("workflow_call" OR "secrets: inherit" OR "id-token: write" OR "self-hosted")
org:target path:.github/workflows ("uses:" AND NOT /@[0-9a-f]{40}/)
org:target (path:terraform OR path:helm OR language:HCL OR language:YAML) ("role_arn" OR "assume_role" OR "client_secret" OR "access_key")
org:target (path:.devcontainer OR path:devcontainer.json) ("remoteEnv" OR "containerEnv" OR "initializeCommand" OR "postCreateCommand" OR "mounts")
org:target ("devcontainer-feature.json" OR "install.sh") ("curl " OR "wget " OR "docker.sock" OR "sudo ")
```
- Also: `.gitlab-ci.yml azure-pipelines.yml cloudbuild.yaml Jenkinsfile buildkite* atlantis.yaml terragrunt.hcl helmfile.yaml skaffold.yaml argocd*`, `.github/actions/`, `action.yml`. Secret-bearing: `.env web.config appsettings.json settings.py config.php Dockerfile docker-compose.yml`, K8s manifests/SA tokens, connection strings, JWT secrets.
- Devcontainer configs can be **branch-specific** (several `.devcontainer/<variant>/`).

## 3 · Secrets in harvested JS & app builds [passive on disk · active when fetching]
```bash
find ./js -name '*.js' | jsluice secrets -c 10 --patterns=custom-patterns.json | tee jsluice-secrets.jsonl
find ./js -name '*.js' | jsluice urls -c 10 -S -u -R https://TARGET/ | tee jsluice-urls.jsonl
echo https://TARGET/app.js | jsluice secrets -c 5 -C 'session=...' -H 'Authorization: Bearer ...'  # [active] one fetch (no rate flag)
cat js_urls.txt | mantra -t 10 -ua '<fixed UA>' -d -c 'session=...' -ep '(?i)(internal|staging)[_-]?(token|key|secret)'  # [active] -t ≤10
python3 SecretFinder.py -i 'https://TARGET' -e -o cli -H 'Cookie: session=...' | tee secretfinder.txt  # [active] serial: one page + its scripts
grep -rn "api_key\|apiKey\|client_secret\|access_token\|private_key\|AWS_SECRET\|AKIA" ./js/
grep -rhoE '(NEXT_PUBLIC|VITE|REACT_APP)_[A-Z0-9_]+' ./js/ | sort -u  # build-time env inlined into bundles: public by design, a real secret there IS the leak
```
- Flags: `04` §4, plus: jsluice `-u` = unique **per file**; raw JSONL ≠ URL list (`jq -r .url … | anew urls.txt`). Mantra = `Brosck/mantra` fork (defaults `-t 50`, UA `Mantra`; `-s` silent). SecretFinder `-e` = every linked script, `-r` custom regex; venv; prefer saved bundles.
- Mobile builds [passive; ownership gate `01` §9] via apktool/jadx: `res/values/strings.xml`, `assets/` (config JSON, bundled JS), `res/raw` (`.p12/.pem/.key`), `strings -n 8 lib/*/*.so | grep -iE 'https?://|key|secret'`; then trufflehog/gitleaks over the tree.

## 4 · Database, breach & paste leaks [passive]
- Breach: DeHashed, HIBP, BreachDirectory, LeakCheck · infostealer: **SpyCloud** (domain → infected identities + stolen session cookies) · paste: PSBDMP · multi-source: Intelligence X · CLI: `vflame6/leaker`. Full list + choice by selector/data class: card `database-leaks.md`; API caveats: `reconnaissance-and-threat-intelligence-apis.md`.
- Authorized use only; minimal retention; breach creds/cookies are **never used** (no stuffing, no session replay): report exposure (PII + hosted-API rules: Floor).

## 5 · Cloud storage discovery [passive index · active probes]
```bash
# [passive] pre-indexed public buckets/files
curl -s "https://buckets.grayhatwarfare.com/api/v2/buckets?keywords=target&access_token=$GHW_KEY" | jq
curl -s "https://buckets.grayhatwarfare.com/api/v2/files?keywords=target%20.env&access_token=$GHW_KEY" | jq
# [active vs provider] name brute across AWS/Azure/GCP
cloud_enum -kf keywords.txt -m mutations.txt -t 5 -l cloud_enum-out.txt
# [active] permission oracle on candidates (repeat per -provider)
s3scanner -bucket-file candidate-buckets.txt -provider aws -enumerate -threads 8 -json | tee s3scan.jsonl
```
- GrayHatWarfare seeds S3Scanner without touching the target (params: Cut).
- cloud_enum: S3 · Azure blob/file/queue/web-app/db · GCP storage/app/functions; keywords = name stems; `-t` default **5, keep ≤5** (DNS stage ignores it). S3Scanner: `-provider` aws|gcp|digitalocean|dreamhost|linode|scaleway|custom, `-threads` default 4 (≤8). Other flags, installs: Cut.
- Oracle: exists (HEAD 200/301/403) = FIRM; **listable/readable with target data = CONFIRMED** → capture **one** object, stop; HEAD/GET only (Floor). Bucket dorks: §6.
- Listable? [active] one request per candidate: `curl -s -H "$UA" 'https://<b>.s3.amazonaws.com/?list-type=2&max-keys=5'` (`<ListBucketResult>` = listable). Denied → once, signed by your own unrelated AWS account (`aws s3api list-objects-v2 --bucket <b> --max-items 5 --page-size 5 --profile <own>`, verify flags): success = legacy `Authenticated Users` ACL (any AWS account). Never found keys; depth: Cut.
- Signed URLs in JS/archives (`X-Amz-Signature`+`X-Amz-Expires`, `X-Goog-Signature`, Azure SAS `sig=`/`se=`) are bearer credentials: read lifetime/scope from the params and report; don't fetch.

## 6 · Google dork catalog [passive]
Replace `example.com` with each in-scope apex.
```text
site:example.com ext:log|ext:txt|ext:conf|ext:cnf|ext:ini|ext:env|ext:sh|ext:bak|ext:backup|ext:swp|ext:old|ext:~|ext:git|ext:svn|ext:htpasswd|ext:htaccess|ext:json|ext:xml|ext:reg|ext:inf|ext:rdp|ext:cfg|ext:ora|ext:bkf|ext:bkp
site:example.com ext:sql|ext:db|ext:dbf|ext:mdb|ext:sql.gz|ext:db.gz
site:example.com ext:sql "INSERT INTO" · site:example.com ext:env|ext:yml "DB_PASSWORD" · site:example.com inurl:wp-config.php.bak   # content-anchored
site:example.com -site:www.example.com ext:log|ext:env   # non-www hosts (host sweep: 02 §1)
site:example.com intitle:"index of" · site:example.com intitle:"index of /" ("backup"|".git"|".svn"|".bzr")   # listings → 05 §3 recursion seeds
inurl:"/.git" example.com -site:github.com
inurl:"error"|intitle:"exception"|intitle:"failure"|intitle:"server at"|inurl:exception|"database error"|"SQL syntax"|"undefined index"|"unhandled exception"|"stack trace" site:example.com
ext:php intitle:phpinfo "published by the PHP Group" · intitle:"phpinfo()"|inurl:/phpmyadmin/|inurl:server-status
inurl:<param>= inurl:& site:example.com   # params by bug class (lists: Cut)
inurl:apidocs|inurl:api-docs|inurl:swagger|inurl:api-explorer|inurl:redoc|inurl:openapi|intitle:"Swagger UI" site:example.com
site:example.com intext:"confidential"|intext:"Not for Public Release"|intext:"internal use only"|intext:"do not distribute"
site:example.com ext:txt|ext:pdf|ext:xml|ext:xls|ext:xlsx|ext:ppt|ext:pptx|ext:doc|ext:docx
site:example.com inurl:wp-config.php intext:DB_PASSWORD · site:example.com intitle:"Index of" wp-admin
intitle:index.of id_rsa -id_rsa.pub · intitle:"Index of /" ".ssh" · filetype:env intext:DB_USERNAME · inurl:.env|filetype:.env|ext:env · intitle:"index of" "config.yml" · filetype:xls inurl:"email.xls" · intext:"ArcGIS REST Services Directory"
# third-party / cloud / paste pivots (no site: on target; {a|b} = run each)
intext:example.com AND (site:s3.amazonaws.com|site:s3-external-1.amazonaws.com) (+ per-region, s3.dualstack.<region>)
site:{blob.core.windows.net|storage.googleapis.com|googleapis.com|digitaloceanspaces.com} "example.com"
site:{drive.google.com|dropbox.com/s|sharepoint.com|onedrive.live.com} "example.com" · site:docs.google.com inurl:"/d/" "example.com"
site:dev.azure.com AND intext:secret|password|apikey · site:{dev.azure.com|github.com|gitlab.com|bitbucket.org|jfrog.io|firebaseio.com|trello.com} "example.com"
site:{pastebin.com|jsfiddle.net|codepen.io|codebeautify.org|repl.it|rentry.co|hastebin.com} "example.com" · also ghostbin, scribd, npmjs
site:openbugbounty.org inurl:reports intext:"example.com" · site:groups.google.com "example.com"
# wildcard / Bing
site:*example.* · Bing: ip:<addr> · contains:<ext> (links to that file type) · inbody:example · instreamset:(title url):example
```
- `site:example.com <kw>`: password, dbpassword, secret, api_key, access_token, private_key, aws_secret, slack_token, gh_token, client_secret, x-api-key, `.npmrc _auth`, `.htpasswd`, `id_rsa`, `.env`, `settings.py SECRET_KEY`, `"https://hooks.slack.com/services/"` (file names via `inurl:`/`ext:`: `filename:` is GitHub-only).
- Indexes differ: re-run in-scope `site:` dorks on Bing and Yandex (Baidu: CN-hosted estates); they keep files Google de-indexed (DMCA, removals). Bing also indexes public Azure blob/SharePoint/OneDrive shares (run the cloud pivots there).
- Google rate-limits automated dorking: bulk via a search API / `uncover -e google`, slowly; never script the HTML endpoint or solve a CAPTCHA. Multi-engine corpus runs: token bucket per engine, dedup by URL, classify URL → title → snippet; a snippet-only hit is TENTATIVE until the page is read (osint-methodology §24.3, §26).

### Document metadata [active fetch, serial · passive parse]
Doc URLs: `ext:` dorks above (docs, images) + CDX doc extensions (`04` §1), `inscope`-clipped (`04` §8); fresh dir, pinned `$UA` (§8), ≤1 req/s.
```bash
mkdir -p docs/raw; inscope < doc_urls.txt | while read -r u; do f="docs/raw/$(printf %s "$u" | sha256sum | cut -c1-16)"; curl -sf -H "$UA" "$u" -o "$f" && printf '%s\t%s\n' "$f" "$u" >> docs/INDEX.tsv; sleep 1; done; sha256sum docs/raw/* > docs/SHA256SUMS
exiftool -csv -r -PDF:Creator -Producer -CreatorTool -Application -AppVersion -Company -CreateDate -ModifyDate docs/raw/ > docs/meta.csv   # no person tags
exiftool -T -r -Author -XML:Creator -XMP:Creator -LastModifiedBy docs/raw/ | tr '\t' '\n' | awk '$0!="-"' | sed -E 's/[a-z]/a/g;s/[A-Z]/A/g;s/[0-9]/9/g' | sort | uniq -c   # name SHAPES only
unzip -o -q f.docx -d x/; cat x/docProps/app.xml; grep -rhoE '(\\\\[^"<]+|file:///[^"<]+)' x/   # OOXML = ZIP (core.xml persons: shapes only); UNC/file targets in word/_rels, customXml
pdfid f.pdf; pdf-parser --search '<term>' f.pdf; pdfdetach -list f.pdf; pdfimages -list f.pdf; pdftotext -layout f.pdf -
```
- Tags → recon: Producer/Creator/CreatorTool = software + version (server-side PDF/report generator = `TRIGGERS.md` lead); UNC/template paths = internal host naming; Company = legal-entity/subsidiary seed (`01` §7). Person tags → convention only (`a.aaaa`, `AAAA\aaaa99` = DOMAIN\user; the AD domain is org data); never keep a name roster.
- PDF: xref/trailer/startxref > 1 = incremental saves holding old text (or linearized); `/JS`, `/OpenAction` = active content; thumbnails may show pre-edit content; `pdftotext` reads text under vector black-box "redactions". Third-party PII → one redacted record. exiftool: verify flags; depth: Cut.

## 7 · GitHub dork catalog [passive]
Pivot on org name, apex domains, internal hostnames, unique strings; scope each dork `org:TargetOrg`, repeat per member (`user:`). `|`/`·` = alternatives, run each (GitHub booleans: uppercase `AND`/`OR`/`NOT`; regex UI-only).
```text
org:TargetOrg "api_key" | "apikey" | "secret" | "token" | "password" | "passwd" | "pwd" | "private" | "dbpassword" | "credentials"
org:TargetOrg (token: OR pass: OR secret: OR api_key: OR access_token:)
org:TargetOrg "Authorization: Bearer" | "aws_access_key_id" | "AKIA" | "BEGIN RSA PRIVATE KEY" | "PRIVATE KEY"
org:TargetOrg https:// · user:<member> <keyword>
filename:.env DB_PASSWORD · filename:.git-credentials · filename:.npmrc _auth · filename:.dockercfg auth · filename:id_rsa OR filename:id_dsa · extension:pem private
filename:wp-config.php · filename:config.php dbpasswd · filename:settings.py SECRET_KEY · filename:credentials aws_access_key_id
"example.com" password | api_key | "s3.amazonaws.com" | "Authorization:" | "jdbc:" | "mongodb://" | "postgres://"
"internal.example.com" | "api.example.com"
```
```bash
gh search code 'org:TargetOrg AKIA' --json path,repository,textMatches,url --limit 100 | jq -r '.[] | "\(.repository.nameWithOwner)  \(.path)"'
gh search code --owner TargetOrg --filename .env --json path,repository,url  # also --language yaml 'password' · --extension pem 'PRIVATE KEY'
```
- `gh search code`: `--owner/--repo/--language/--filename/--extension/--match file|path/--size/--limit` (default 30); `textMatches` = snippet. Triage only (§2: legacy engine), never replaces clone + gitleaks/trufflehog github.
- Token-prefix dorks (shapes: `04` §4): `ghp_ gho_ ghu_ ghs_ ghr_ github_pat_ xox[bpasce]- sk-ant- sk- AIza AKIA` + `AZURE_*`/`GOOGLE_API_KEY` env names. Helpers: vsec7.github.io, lopseg dork-helper.

## 8 · Templated scanning — nuclei [active]
Update templates weekly: `nuclei -ut` (`-nt` = only templates new in the latest release).
```bash
# after each -ut: token templates that send the found key to its provider
grep -rlE '^flow:|@Host:|^\s+- "https?://[^{]' ~/nuclei-templates/http/exposures/tokens > tok_verify.txt
EX='-etags dos,intrusive,fuzz,fuzzing,bruteforce,default-login,creds-stuffing -et tok_verify.txt'  # on EVERY live run
UA='User-Agent: bugbounty-<handle>'   # pin: nuclei randomizes UA per request
# A — by severity, self-hosted OOB, full evidence; -H = own controlled-account session only
nuclei -l live-hosts.txt -t ~/nuclei-templates/ -severity critical,high,medium,low $EX -rl 100 -c 20 -bs 20 -iserver https://oob.YOURVPS.tld -itoken $ISH_TOKEN -H "Authorization: Bearer $OWN_TOKEN" -H "$UA" -o nuclei.txt -je nuclei.json -me nuclei-md/ -sresp -srd nuclei-resp/ -stats -si 30 -or -duc
# B/C — same $EX/$UA/-rl/-c/-bs/-iserver/-itoken/-je flags; template set = -tags cve,exposure,misconfig,takeover -itags oast (OOB templates on) or -as (Wappalyzer tech → tag-mapped)
nuclei -l live-hosts.txt -t http/exposures/apis/ $EX -H "$UA" -rl 100 -ni  # default API-spec paths
nuclei {SAME flags incl. $EX/$UA/-rl/-iserver} -resume {resume-*.cfg printed on Ctrl-C}  # file = progress only; never on a first run
```
- Selection `-t -w -id -a -s -tags/-etags/-itags -as`, `-et`/`-eid` exclude; output `-je`/`-jle`/`-se` (**no `-sarif`**)/`-me`; `-sresp -srd <dir>` = every req/resp (evidence), safe with `-or`. Other flags: Cut.
- Throughput: `-rl` req/s (default **150**), `-c` templates parallel (25), `-bs` hosts per template (25), bounded by `-rl`. Profile caps (`execution/profiles/live.json`: `max_rps_global`, concurrency) **override** (1 rps → `-rl 1 -c 1 -bs 1`).
- OOB: default = ProjectDiscovery's **public** `oast.pro/.live/.site/.online/.fun/.me` pool → always `-iserver/-itoken` (self-hosted) or `-ni` (disables OAST + its templates).
- **Always `$EX`** (cited by every file): `default-login` (POSTs vendor default creds) and `creds-stuffing` (login-check) = credential guessing, not tagged `bruteforce` → **NOT DONE — floor**; `-et tok_verify.txt` drops key-verifying token templates. Never add `-dast`/`-fuzz` or `-esc` (self-contained → third-party hosts: token-spray, cloud creds-stuffing). Single-quoted `'$TOKEN'` sends the literal.

## 9 · OOB interaction — self-hosted interactsh [passive receiver]
```bash
interactsh-server -domain oob.YOURVPS.tld -ip <VPS_PUBLIC_IP> -token $ISH_TOKEN -http-port 80 -https-port 443 -wildcard
interactsh-client -server oob.YOURVPS.tld -token $ISH_TOKEN -sf ish.session -json -o interactions.jsonl -v
```
- Server: domain's NS + glue → the VPS; `-wildcard` (data-bearing subdomains, DNS exfil); auto-ACME wildcard TLS if 80/443 reachable (`-sa` + own `-cert/-privkey`). Default ports DNS 53, SMTP 25, LDAP 389, SMTPS 587: open per OOB class.
- Client: default = public oast.* pool (shared servers leak target identifiers in callbacks): set yours; `-sf` session file (same payload domain across restarts); `-dns-only`/`-http-only`/`-smtp-only`. Other flags: Cut.
- Confirms blind SSRF/RCE/XXE/SQLi/log4j and document-renderer egress. Receiver never touches the target; oracle = validator replays the PoC and sees the **same** interaction.

## 10 · Secret handling & non-authenticating liveness [passive: offline]
- Record where (URL/repo/commit/line), when (timestamped raw copy), type (detector/prefix), value **redacted**.
- Liveness without using it: present in a **currently served** asset or default-branch HEAD; recent commit; valid prefix/format/checksum; referenced by live code paths. Let the program rotate/verify.
- Provider read-only verification (trufflehog verified, nuclei token templates, Android-restricted Google keys + `X-Android-Package`/`X-Android-Cert`) still uses the secret: only if the engagement explicitly permits, one read-only call, never against the target app. Floor overrides sources that say "authenticate with the leaked cred to prove it".
- Presence ≠ finding: browser `AIza…` keys, `pk_live_`, `NEXT_PUBLIC_`-style config (`04` §4), default framework strings, public docs, intentional metadata = false positives.
- Honest severity: a key with no demonstrated capability is Low/Info at most; a leak that only *suggests* a bug is C:N, not C:L.

## Decision gates & pitfalls
- GitHub search = default branch only, oversized files skipped → clean search ≠ clean repo; clone PR refs, gists, tags, history. An org's secret-scan CI on `actions/checkout` without `fetch-depth: 0` only saw HEAD: history is unswept.
- Bucket/GrayHatWarfare/cloud_enum/dork hits often belong to namesakes → ownership + scope check before any probe.
- nuclei hits without `-sresp` evidence can't be validated; a CVE template match is `unreached` until reachability is shown. Attribute each scanner hit by its own `host`/`ip`/`matched-at` (multi-host output interleaves hosts): a CDN-edge or co-hosted IP hit is not the in-scope app's (`03` §0). Dedupe all scanners' hits.
- Challenge/WAF pages saved as "JS" = garbage hits: quarantine.
- Dumped/foreign `.git` dirs, downloaded archives and documents (macros, PDF `/JS`) are untrusted: own directory each; scan a fresh local `git clone`, never in place with their config; parse docs with CLI extractors only (exiftool, unzip, poppler `pdf*`, `python3 -I` for pdfid/pdf-parser), never an office suite or JS-capable viewer.
- Google `cache:` is retired (2024): old versions → Wayback (`04` §1). `related:` (if still answered) ranks look-alikes (competitors, partners), not owned sites: at most a TENTATIVE lead for the `01` §8 gate.
- FOCA is a Windows GUI (no `foca --domain` CLI); metagoofil scrapes Google's HTML results, ruled out in §6 (verify): feed the doc loop from API dork + CDX URL lists.

## Floor & rate caps
- Scope is law (clip lists before any scanner). Operator fires every [active] item; output = leads. A program ban on automation/brute force (`manual_low_volume`) wins: no bulk nuclei/cloud_enum/S3Scanner runs.
- Caps: nuclei `-rl ≤100` (or profile cap) + `$EX` + pinned `$UA` (re-passed on `-resume`); trufflehog github `--concurrency ≤8`; cloud_enum `-t ≤5`; S3Scanner `-threads ≤8`; Mantra `-t ≤10` + one fixed UA; jsluice/SecretFinder/gitleaks-stdin live fetches = serial one-shots; doc downloads serial ≤1 req/s; Google dorking slow / via API.
- One redacted record on third-party PII (buckets, leaks, pastes, doc metadata), then stop; one proof object from a listable bucket; never write to buckets.
- Found secrets/breach creds/cookies/signed URLs: report, never authenticate/replay.
- Takeover: detection only; claims need program permission (`02` §8). No UA/IP/TLS rotation or challenge solving past a block on the tester: stop, log.
- Hosted APIs (GrayHatWarfare, leak engines, Shodan, GitGuardian…) get the bare indicator only: no secrets, PII or client context. Keep notify/PAT configs out of git.
- OOB only to your own interactsh.

## Outputs to persist
`recon/<pass>-<date>/`: every `-o`/`-je`/`-me`/`-srd`/`tee` target above, repos + SHAs scanned, dorks run + hit URLs (dated), `candidate-buckets.txt` (+ one redacted proof object), `docs/` (raw, INDEX, SHA256SUMS, meta.csv), `tok_verify.txt`, MANIFEST. Secrets stored **redacted** only. Write-back: `08` §9.

## Sources
- `~/bb-system/methodology/RECON.md`: §1 recon Floor; P9 (tool entries, Chaining, One-shot); §11 Google dorks (TakSec/Proviesec); §12 GitHub dorks.
- `~/bb-system/methodology/cards/recon/github-leaked-secrets.md` (+ "Added from 3bdo-fathi archive"), `database-leaks.md`, `wide-source-code-search.md`, `external-recon-methodology.md` ("Added from 3bdo-fathi archive": osint ch3, ch13); pointer `reconnaissance-and-threat-intelligence-apis.md`.
- `~/bb-system/skills/bb-hunt-methodology/references/02-owasp-wstg.md`: Part 2 INFO-01, Part 3 CONF-11; `03-htb-web.md`: Part 15; `04-htb-services-apps-footprinting.md`: Part 11; `08-osint-recon.md`: Ch3, Ch13; `00-playbooks.md`: "Cloud storage bucket ACLs", "Document metadata & redaction leaks".
- `~/bb-system/knowledge/3bdo-fathi/osint-techniques/osint-techniques-chapter-3.md`: §1 (`cache:`, `related:`), §3 (Bing `contains:`).
- `~/.claude/skills/sec-88/references/web-recon-auth.md`: Information Disclosure — Dorking (Google, GitHub); Big-Scope Orgs (wildcard/Bing).
- `~/.claude/skills/web2-recon/SKILL.md`: SECRET SCANNING IN JS BUNDLES; GITHUB DORKING FOR TARGET; nuclei steps.
- `~/.claude/skills/info-and-document-disclosure/SKILL.md`: Fire when you see (configs/secrets, client env, signed URLs, file metadata); Detection; Notes (C:N).
- Checked locally 2026-12-15 (help + `~/nuclei-templates`): trufflehog 3.95.2, nuclei v3.8.0, interactsh-client, jsluice, gh, unzip, poppler 24.02 `pdfdetach`/`pdfimages`/`pdftotext`; per sources (not installed): gitleaks, Mantra, SecretFinder, cloud_enum, S3Scanner, noseyparker, ggshield, interactsh-server, exiftool, pdfid, pdf-parser, aws.

## Cut for size — see source
- Shodan/FOFA/Censys dorks → `03` §4 (+ `RECON.md` §12 and P9 "Shodan / FOFA / Censys dorks"; sec-88 "Shodan Dorks").
- Domain-less Google dorks (program finding: security.txt, "powered by bugcrowd/hackerone"; internet-wide server-status/WordPress/Drupal/Joomla) → `RECON.md` §11 "Platform-level"; sec-88 "Find BB/VDP programs".
- §6 long tail → `RECON.md` §11 (surface shaping, param-by-class lists, AEM, `inurl:conf|env|cgi…`, login, test/dev, upload); sec-88 `web-recon-auth.md` "Google Dorks" (SQL/PHP errors, signup, Struts, `/proc/self/*`, cgi-bin creds, redirect extras); offensive-osint `dork-corpus.md` §18.1, §18.7–18.8 (Grafana…Drone CI titles; pem/pcap/hprof/dmp/rdb/bson).
- 48-regex secret catalog + FP notes (SendGrid…Sentry DSN, `user:pass@` URLs) → offensive-osint `references/secret-patterns.md` §17; full dork corpus (sector dorks, result classes) + GitHub target dorks → `dork-corpus.md` §18–19; read-only validators (permission-gated, §10) → `secret-validators.md` §23.
- §7 long tail (AWS/S3 env names, `.env` variants, `master.key`, `prod.secret.exs`, `googleusercontent client_secret`, `mysql dump`, HEROKU/shodan/jsforce/FIREBASE/SECRET_KEY_BASE/WORDPRESS keys) → github-leaked-secrets card "Payloads"; vendor `NOT sandbox.` filter → sec-88 "GitHub Dorks".
- Long-tail scanners (betterleaks, Leakos, RExpository, detect-secrets, gitGraber, shhgit, gitrob, git-secrets…) → github-leaked-secrets card "Tools"; §2 extras (secret-prefix, `.env`/`values.yaml`/`credentials` path, internal-URL dorks) + `rg --pcre2` token sweep over clones (add `xox[baprs]-`) → `wide-source-code-search.md`.
- Debug/metrics/admin sweep (pprof, expvar, Prometheus, Envoy, Consul) → info-and-document-disclosure "Detection"; artifact paths (`.git`, `.svn`, backups) → `05` §2.
- Monitoring (`notify`, `anew + cron`, JS-hash delta → secret re-scan) → `08` §1, §5; `RECON.md` P9.
- P9 one-shot chain → `RECON.md` P9 "One-shot (phase)"; `09` P9.
- Install lines + remaining flags (trufflehog, gitleaks `/v8`, noseyparker, nuclei incl. `-p`: unused, Floor §1.7; interactsh, cloud_enum, S3Scanner, GrayHatWarfare, Mantra, jsluice modes/`-r`/`-F`, SecretFinder URL loop) → `RECON.md` P9 tool entries; web2-recon "SECRET SCANNING IN JS BUNDLES".
- Frida-hooking native `getApiKey()` → github-leaked-secrets card "Added from 3bdo-fathi archive" (mobile-pentesting-guide-chapter-2); skill `apk-redteam-pipeline`.
- bb-hunt-methodology `00-playbooks.md`: "Document metadata & redaction leaks" (in-app masked exports across roles, own-media EXIF/GPS re-serve, hidden sheets, pivot caches, comments, tracked changes, PDF revisions; `08-osint-recon.md` Ch13: `--object`, `-saveall`) · "Cloud storage bucket ACLs" (anonymous CLI, Azure/GCS/Firebase, ACL reads, SAS scope, `?versions`, write-proof policy).
