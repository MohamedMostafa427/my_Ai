# Content, Parameter, Value & Header Fuzzing — doctrine + recipes

> **[active]** = traffic to TARGET: operator-launched, bounded, in scope, per the program's automation rules. **[passive]** = desk/third-party only (archives, local lists, saved output). Output = **leads, never findings**.

## When to use
- A live in-scope host with unmapped surface (dirs, files, backups, configs, vhosts, API routes, params, headers, verbs), a `401/403/405` gate, a param to diff-fuzz, or recon output (crawl/archive/JS/API docs) to target.
- **Not** binary/parser campaigns (AFL++/CMPLOG/snapshot/grammar/differential): `~/bb-system/methodology/cards/recon/fuzzing.md`.

## Doctrine
Core rules (candidates, target lists, baseline-then-filter, limits): SKILL.md *Fuzzing doctrine*; fuzzer axes, per-position goals/payloads, human-only chains: `_sources/bootcamp-ch25-fuzzing-notes.md`. A calibrated 20-hit list you read beats a 4000-line dump. **Forbidden ≠ filtered:** `401/403/405` and odd `400`s mark gated functionality; never blanket-filter them.

Positions → tool (alternatives: each section): paths **ffuf** (§3) · vhosts ffuf `Host: FUZZ` (§4) · param names ffuf `?FUZZ=` (§5) · API routes **kiterunner** (§6) · methods ffuf `-X FUZZ` (§7) · values ffuf / Intruder (§9, §11) · headers ffuf `-H`, x8 `--headers` (§10).

katana/gau/jsluice *feed* the fuzzer. `scripts/` = `~/.claude/skills/web-fuzzing/scripts/` (polite delays; default UA `bugbounty-research`: set yours, `--ua` / `WF_UA=`).

## 1. Gate & setup (before the first request)
- [passive] Read scope + rules: in-scope hosts, **excluded paths** (`/admin`, payment, `*/delete`), automation allowed? (if not: **manual only**). Ambiguous host → verify, don't fuzz first.
- Required ID: `User-Agent: bugbounty-<handle>` / `X-Bug-Bounty: <handle>`. **Fingerprint first** (PD `httpx -td`, `whatweb`: `03` §1, §5) to pick extensions and lists.
- [active, 1 req] **Manual baseline:** bogus path → status/size/words/lines; anything diverging is a candidate. Read the body: a debug page (Django/Laravel `DEBUG`, ASP.NET detailed errors) = config-exposure lead (save; secrets report-only; no extra error probes).
```bash
SL=/usr/share/seclists; WC=$SL/Discovery/Web-Content; ID='bugbounty-<handle>'; UA="User-Agent: $ID"   # SL = your install
B=$(curl -s "https://TARGET/zzz-not-real-9f2x" | wc -c)   # → -fs "$B"
```

## 2. Wordlists [passive; build script active]
Prefer **recon-derived → tech-aware generic → sized generic**; small list × many hosts or large × one host, never both; 1M lines on a fragile origin = DoS: tier up only when the small list pays. Unsure? [active] A/B both on one host (same flags/caps/UA); keep more unique hits, log both counts (not on fragile origins). Assetnote (real crawls) for content/params, else SecLists; PayloadsAllTheThings per context; catalog `09` §0. Names drift (`Django.txt` vs the script's `Django.fuzz.txt`): `find $SL -iname '*django*'`.
- **Tiers:** `$WC/common.txt` (~4.7k, smoke) → `raft-medium-{directories,files}.txt` (default; `-e` with files) → large: `09` §0. Backups: `09` §0 set + sec-88 `.bkp,.conf,.txt,.py`, WSTG `.inc,.asa,.java,.log` (source as text, `mysql_connect(` = creds: report-only); `Common-DB-Backups`, `~`, `onelistforall.txt`. arjun default `db/large.txt` (older `db/params.txt`). API + `common-api-endpoints-mazen160.txt` (verify path).
- **Always include** (minus excluded paths): `.git/{HEAD,config} .env .env.bak .DS_Store .svn/entries .hg/requirements .aws/credentials {config,wp-config}.php.bak settings.py backup.zip database.sql {composer,package}.json .well-known/security.txt {swagger,openapi}.json /api-docs /actuator/{env,heapdump} /server-{status,info} {phpinfo,info,test}.php /debug /_profiler /examples/ /docs/ /manual/ /iisstart.htm /_cat/indices /console /manager/html /wp-admin/install.php /{admin,administrator,admin.php,manage,cms,backend} /{phpmyadmin,webmail,jenkins}/ robots.txt sitemap{,_index}.xml humans.txt {crossdomain,clientaccesspolicy}.xml .htaccess web.config Dockerfile docker-compose.yml`; `robots.txt` `Disallow:` → next-tier list.
- Confirm by body (soft 404s; probes-and-wordlists §16.5): `.git/config` `[core]`/`repositoryformatversion` · `.git/HEAD` `^ref:\s` · `.env` `^\s*[A-Z_][A-Z0-9_]*\s*=` · `.DS_Store` `\x00\x00\x00\x01Bud1` · `.hg/requirements` `revlogv1|store` · `settings.py` `SECRET_KEY\s*=` · phpinfo `PHP Version` · `/actuator/env` `propertySources` · `/manager/html` 401 quoting the stock `tomcat-users.xml` (`rolename`) = real Manager (never try its creds) · `crossdomain`/`clientaccesspolicy.xml` `domain="*"`/`uri="*"` = legacy wildcard cross-domain read (now CORS: `07` A3). `.git` hit: git-dumper only with operator OK (one file proves it).
- **Dumps/archives** [active] (`.zip .tar.gz .sql .bak`, `site.zip www.tar.gz`): never pull (secrets/PII; heapdump `-I` only). `curl -sI -H "$UA" URL`; HEAD refused → `curl -s -r 0-1023 -D h.txt -H "$UA" URL | head -c 1024 | xxd | head -3` (`Content-Range` = total; `head -c` caps servers ignoring Range): `PK\x03\x04` zip, `1f 8b` gz, `CREATE TABLE|INSERT INTO` SQL.
- **Listings** [active] (CWE-548; ferox `--scan-dir-listings` in-run): `httpx -l dir_hits.txt -mr '(?i)index of /|directory listing for|\[to parent directory\]' -rl 10 -H "$UA"` → names feed the next tier; open nothing in bulk.
- **Tech → `-e` + lists:** PHP `.php,.phtml,.php5,.php7,.phps,.bak,.old` (`.phps` = source; accepted → upload bypass) + `CMS/{wordpress,drupal,joomla}` · IIS `.aspx,.asmx,.ashx,.asp,.config` + `IIS.fuzz.txt` · Java (`JSESSIONID`) `.jsp,.jspx,.do,.action` + `spring-boot.txt`, `/actuator` · Django `Django.txt`, `/admin`, `/static` · Rails `/rails/info` · Node/JSON: JS routes, kr, `.json` · CGI `/cgi-bin/` `.cgi`; Windows Tomcat CGI `/cgi/` `.bat,.cmd` (→ CGI cards, no payloads). `.php` on IIS wastes budget. Accepted ones [active, ~40 req]: `ffuf -w $WC/web-extensions.txt:FUZZ -u https://TARGET/indexFUZZ -mc all -ac -t 10 -rate 20 -H "$UA"` (stem must exist; verify path) → the `-e` set.
- **Target-derived lists (best)** from crawls, archives, JS, API docs, the Chrome HAR (`unfurl`/JS-grep one-liners, LinkFinder `-o cli` too: `09` §9):
```bash
cat katana.txt gau.txt | unfurl paths | sort -u > custom_paths.txt   # crawl, archives, saved bundles: `04` §1–§3
jsluice urls bundles.js | jq -r .url | unfurl paths >> custom_paths.txt; sort -u custom_paths.txt -o custom_paths.txt
jsluice urls bundles.js | jq -r '.queryParams[]?, .bodyParams[]?' | sort -u > js_params.txt   # → §5
```
- jsluice `-i` = ignore TLS; the sources' `jsluice query -i … | jq .url` is broken (`query` needs `-q`, no `.url`).
- Naming-convention mutation: `04` §4. [active] `scripts/build_tech_wordlist.sh <url> [outdir]` = fingerprint → extensions → merge (katana `-rl 30 -c 5`). Hashed/encoded filenames: Cut.

## 3. Content / directory discovery + recursion [active]
```bash
ffuf -u https://TARGET/FUZZ -ac -mc all -fc 404 -w $WC/raft-medium-directories.txt -t 20 -rate 30 -H "$UA"   # bootcamp (+caps, UA); dirs only: …/FUZZ/ (no 301 hop; diff vs bare)
ffuf -w $WC/raft-large-directories.txt:FUZZ -u https://TARGET/FUZZ -e .php,.aspx,.jsp,.json,.bak,.old,.zip,.config \
  -recursion -recursion-depth 2 -recursion-strategy greedy -ac -ach -mc 200,204,301,302,307,401,403,405,500 -fs 0 \
  -t 20 -rate 40 -p 0.1 -timeout 10 -maxtime-job 1800 -se -v -o ffuf_content -of all -or        # max mode (feroxbuster: `09` §9)
while read -r u; do d=${u%/*}; f=${u##*/}; printf '%s\n' "$u".{bak,old,save} "$u~" "$d/.$f.swp" "$d/${f%.*}_old.${f##*.}" "$d/Copy%20of%20$f"; done \
  < found_files.txt | httpx -mc 200 -sc -cl -ct -rl 10 -H "$UA" -o backup_hits.txt   # per FOUND file (vim: .x.swp, not -e's x.swp)
```
- **ffuf:** `-e` keeps the bare word **and** adds each extension (dirs + files in one pass): never hard-code `FUZZ.html`. `-recursion` needs `FUZZ` at the URL **end**; `-recursion-depth` default 0 = **unlimited**: set it. `greedy` recurses on every match, `default` only on redirect-derived dirs; stop `-maxtime(-job)`; `-ic` skips list comments; `-D` DirSearch compat (with `-e`).
- **feroxbuster** (deep trees; `--resume-from ferox.state`): recursion on by default, `-d 0` = infinite: set `-d`; `-L` caps parallel scans; `-E/-B/-g` collect ext/backups/words.
- **dirsearch** (max form: RECON.md P8 with `--user-agent "$ID"`, never `--random-agent`): `-f` appends the extension to every word (else only `%EXT%`); `-e '*'` = built-in php,jsp,asp,aspx,do,action,cgi,html,htm,js,tar.gz; `--max-time`; soft-404 killers `--exclude-{text,regex,redirect,response,sizes}`. `-x 429,503` only *hides* throttling; `--skip-on-status` stops.
- **gobuster dir** (`-b 404 -e -db -xl 0 -t 5 --delay 100ms`; rate ≈ `-t` ÷ delay, `03` §7): `-db` fetches `.bak/.old` of hits; `-b` silently voids `-s`: use `-b 404` alone.
- **Walk deliberately** [passive]: `scripts/gen_recursion_targets.py hits.json [--depth 2] [--codes …] [--base URL]` → `<dir>/FUZZ` seeds incl. gated dirs; `anew`-dedupe (no re-hammering).
- sec-88 one-off sweeps (`R` caps, `FUZZ/.git/config`, §8 path tricks, `Host: 127.0.0.1`, IIS): `09` §9. IIS 8.3 short names: Cut.

## 4. Virtual-host discovery [active]
Passive `subfinder`/`chaos` first; vhost brute force is noisy. `Host: FUZZ` vs a bogus-Host baseline (`curl -s -H "$UA" -H 'Host: zz9f2x.TARGET' https://TARGET/ | wc -c` → `-fs`/`-fw` = default vhost), per-IP loops (clipped IPs), Origin sweeps: `02` §5; vhost caveats: `03` §7. Size ≠ default vhost → distinct app.
```bash
ffuf -w prefixes.txt:FUZZ -u https://adminFUZZ.TARGET/ -ac -mc all -fc 0 -t 20 -rate 40 -o ffuf_vhost_url -of json   # real DNS names: wildcard scope only
```
gobuster vhost: `02` §5 (+ `-do TARGET -xs 404 -xl <default-size>`). Validate DNS hits: `dnsx -resp -rl 50` or `puredns resolve`.

## 5. Parameter mining [active; paramspider/arjun `--passive` sourcing passive]
A param exists if it **changes the response** vs the no-param baseline. A bare page naming what it lacks ("Invalid parameter", "missing id", "You don't have access!", a filename) → mine names there first (GET + POST, `-fr '<message>'`), values after on controlled data (no secret-guessing spray).
```bash
ffuf -w $WC/burp-parameter-names.txt:FUZZ -u 'https://TARGET/api/item?FUZZ=ffuzz1337' -mc all -ac -fc 400,404 \
  -fs '<no-param-baseline>' -fw '<no-param-words>' -t 20 -rate 40   # POST: -X POST -d 'FUZZ=ffuzz1337' -H 'Content-Type: application/x-www-form-urlencoded' (ffuf sends none; PHP's $_POST stays empty)
arjun -u https://TARGET/api/item -m GET -w $WC/burp-parameter-names.txt --passive -c 250 -T 15 --stable --rate-limit 40 \
  --headers $'User-Agent: bugbounty-<handle>\nAuthorization: Bearer <own-token>' -oJ arjun.json -oT arjun.txt   # -m: ONE method per run; bulk: -i urls.txt
x8 -u 'https://TARGET/api/item' -X GET POST -w $WC/burp-parameter-names.txt -t json -m 128 -c 4 -W0 --one-worker-per-host \
  -d 50 --learn-requests 9 -O json -o x8.json --verify     # JSON body: -b '{%s}' -t json (nested '{"x":{%s}}')
paramspider -d TARGET -s -p '"><9f2x' | anew paramspider_urls.txt    # [passive] Wayback; -l batch; no -o (no -s: results/<domain>.txt)
```
- **arjun:** `-c` chunk size; `--stable`/`-d` force 1 thread; `--passive` adds wayback/commoncrawl/otx names. **x8:** `-X` values **space-separated**; `-t` = data type, not threads; `-b`'s `%s` becomes joined `"k":v` pairs (RECON's `'{"x":"%s"}'` is invalid JSON).
- **Param Miner (Burp):** params/headers/cookies (list works in arjun); *Identify unkeyed input* → cache poisoning/deception; `add dynamic` learns names. Benign markers only.
- Follow-up (active, no rate flags → small inputs): `paramspider … | kxss`, `gau | grep "?" | kxss`, Dalfox, `nuclei -l parameters.txt` + `$EX` (`06` §8; never `-dast`). Params (+ `js_params.txt`) → injection/IDOR cards, single-variable diffs. wfuzz matrix/all-params: Cut.

## 6. API route discovery [active; spec conversion passive]
```bash
kr scan hosts.txt -A 'apiroutes-240528;50000' -x 5 -j 10 -d 1 --delay 50ms --fail-status-codes 400,404,501,502 --ignore-length 34 \
  --wildcard-detection -H 'Authorization: Bearer <own-token>' -o json > kr_scan.json   # 1 host: -w routes-large.kite -j 1 -o pretty; dirs: kr brute … -e json,xml,asp,aspx
printf '%s\n' v0 v1 v2 v3 api api/v0 api/v1 api/v2 internal legacy > versions.txt
ffuf -w versions.txt:VER -w api_routes.txt:FUZZ -u https://TARGET/VER/FUZZ -mode clusterbomb -ac -mc all -fc 400,404 -t 20 -rate 30 -p 0.1
sj endpoints -u https://TARGET/swagger/v1/swagger.json -q -i --all-content-types -A "$ID"   # 1 req; -l spec.json = [passive]
```
- **kiterunner:** quote `-A` (semicolon); spec → `kr kb convert swagger.json target.kite` (positional) → `kr scan … -w target.kite -j 1 -o json`; `kr wordlist list` [passive] = presets (date tags drift). Keep 401/403 **and 429** out of `--fail-status-codes` (RECON's 429 hides back-off). No req/s cap: low `-x/-j` + `--delay`. `kr scan` replays each route's method + content-type (beats dir lists on API hosts; PUT/DELETE too) → `--force-method GET` on real-data hosts (a 405 still proves the route).
- **sj:** `endpoints`/`prepare` map, `brute` guesses spec paths; no rate flag + `automate` write caveat: `04` §6.
- Docs first: `/openapi.json`, swagger lists, GraphQL introspection (`get-graphql-schema`); dorks `06` §6. **Pair every route hit with §7**: half of API authz bugs are GET-denied/POST-allowed; retired `v0` keeps routes the spec dropped, minus newer authz (`api-misconfig`, own accounts).

## 7. HTTP-method fuzzing [active]
```bash
printf '%s\n' GET HEAD OPTIONS TRACE PROPFIND FOO > methods_safe.txt          # any object
printf '%s\n' GET POST PUT DELETE PATCH OPTIONS HEAD TRACE CONNECT FOO PURGE PROPFIND PROPPATCH MKCOL COPY MOVE LOCK UNLOCK > methods.txt   # owned/throwaway objects ONLY
ffuf -u 'https://TARGET/api/user/<own-id>' -X FUZZ -w methods.txt -mc all -t 10 -rate 20 -o methods.json -of json
curl -sk -X OPTIONS https://TARGET/api/user/1 -D - -o /dev/null | grep -i '^allow\|access-control-allow-methods'
nmap -p 443 --script http-methods --script-args "http-methods.url-path=/path,http.useragent=$ID" TARGET   # OPTIONS + random verb + GET/HEAD/POST; never .test-all/.retest (DELETE…)
scripts/method_matrix.sh urls.txt [--destructive] [--ua "UA"] [--delay 0.3]   # default still sends bodyless POST/PATCH/PURGE; --destructive adds PUT DELETE COPY MOVE MKCOL
```
- Verbs (risk map: `web-fuzzing/references/http-methods.md`): `GET 403 → POST 200` = method authz bypass · PUT write/upload · PATCH mass assignment · DELETE: prove via status/`Allow`, **never delete real data** · HEAD may skip GET-only filters · TRACE XST · PROPFIND 207 = WebDAV · PURGE unauth purge (cache-busted URL) · `FOO` treated as GET slips verb-based WAF/authz · override `X-HTTP-Method-Override:`/POST `_method=` (own objects: an override to DELETE is a DELETE).
- Flag: non-GET 2xx/3xx where GET is 401/403; PUT/PATCH/DELETE 2xx or `405`+`Allow`; fat `Allow`/`Access-Control-Allow-Methods` (+ permissive ACAO with credentials = CORS lead). Objects you don't own: `methods_safe.txt`, then reason from `Allow` (it can omit or list unrouted verbs); "safe" ≠ side-effect-free.

## 8. 401/403 forbidden-bypass probing [active]
**Caveat:** only for a control applying to every client (app gate on `/admin`, CDN rule denying `.map` to all). A block keyed to **you** (IP/source block, ban, bot challenge) is not a target: bypassing it is **evasion, NOT DONE**; stop, ask the program. Same deny page everywhere = WAF; body varying per path = app gate. Tricks exploit proxy↔origin normalization gaps.
```bash
curl -sk https://TARGET/admin -o base.body -D base.hdr -w "%{http_code} %{size_download}\n"; BASE_HASH=$(sha1sum base.body | cut -d' ' -f1)
scripts/try_403_bypass.sh https://TARGET/admin [--ua "UA"] [--delay 0.3]      # flags only body-hash ≠ baseline
printf '%s\n' '/' '/.' '/./' '//' '/%2e/' '%20' '%09' '..;/' ';/' '.json' ';.css' '~' > 403paths.txt
ffuf -u https://TARGET/adminFUZZ -w 403paths.txt -mc all -t 10 -rate 20
for hp in "X-Original-URL: /admin|/" "X-Rewrite-URL: /admin|/" "X-Forwarded-For: 127.0.0.1|/admin" "X-Forwarded-Host: localhost|/admin" \
  "X-Custom-IP-Authorization: 127.0.0.1|/admin" "Referer: https://TARGET/admin|/admin"; do h=${hp%|*}; b=$(curl -sk -H "$h" "https://TARGET${hp##*|}")
  printf "%s | %s | sha=%s\n" "$h" "$(printf '%s' "$b" | wc -c)" "$(printf '%s' "$b" | sha1sum | cut -c1-10)"; sleep 0.3; done   # rewrite headers → '/', rest → gated path
nomore403 -u https://TARGET/admin -k headers,endpaths,midpaths,double-encoding,unicode,http-versions,path-case -d 300 -m 5 -l -a "$ID" --unique --json -o nomore403.json
```
- More variants, headers (value `127.0.0.1` or the path; ports 443/4443/80/8080/8443, http/https): Cut. CLI tools drop a literal `#` (send `%23`); ffuf can't send `%u002e%u002e/` (Go rejects it, even `-raw`): a raw socket (`03` §5).
- **Method/version:** GET→POST/HEAD, HTTP/1.0; for a `405`, the verbs in `Allow`. **401 Basic:** empty/default creds only if the program permits, **never brute-force**. Sibling unauth routes (e.g. `/api/...`) reaching the same app; Wayback for alternate paths.
- **A real bypass** needs all four: body hash ≠ baseline; meaningful length change **and** protected markers (admin UI, data, other `<title>`), not an error/login page; it reproduces (edge/cache flaps cause one-off 200s); the app gate, not the WAF.
  - Packaged runners (`nomore403 byp4xx 4-ZERO-3 dontgo403 bypass-403 403-bypass B1pass3r fuzzhttpbypass`) print status-only 200s: same rules. nomore403's default `-k` adds `verbs` (DELETE/PUT/MOVE/COPY/LOCK…), hence the explicit list; `-l` halts on 429. Check for a 403 where the action **still executed**. Stop at minimal proof.

## 9. Value / payload fuzzing (reflected markers, diffs, OOB) [active]
```bash
M="fz$(openssl rand -hex 4)"; sed "s/FUZZmarker/$M/g" payloads.txt > p.txt   # [passive] per-run token, same value in payloads
ffuf -u "https://TARGET/search?q=FUZZ" -w p.txt -mr "$M" -t 10 -rate 20
ffuf -u "https://TARGET/api/order?id=FUZZ" -w ids.txt -ac -mc all -mr "order_total|customer" -t 10 -rate 20   # IDOR signal, controlled IDs
ffuf -request req.txt -request-proto https -w list.txt:FUZZ -mode sniper -ac -mc all -fc 400,404 -t 20 -rate 40 -o ffuf_req -of json
cat urls.txt | gf ssrf | qsreplace 'http://PAYLOAD.<your-oob-host>' | httpx -silent -rl 10 -H "$UA"   # scope-clipped urls; only SENDS
```
- **`-mr` (ffuf v2)** swaps keywords for the regex-quoted current payload (`-mr FUZZ` = reflects it verbatim; bootcamp's `-mr 'FUZZmarker'` isn't literal), scans headers + body: use a keyword-free token.
- Raw request files (Burp/DevTools, `FUZZ` swapped in) carry auth: **controlled accounts and objects**, small value sets. One object proves the pattern; never `seq 1 10000`-spray IDs (`-w -` reads stdin).
- `-mt '>5000'` = >5 s to first byte (time-based candidate); quote it (bare `-mt 5000` errors, bare `>` redirects); verify by hand vs the baseline.
- `-enc 'FUZZ:pre.tmpl b64encode hexencode'` chains encoders left to right (`md5 sha256 b64encode hexencode urlencode …`; `pre.tmpl` = `PREFIX#PAYLOAD#` via `printf`; Intruder rules: top-down): rebuild a layered id/cookie's chain per payload, controlled objects only. `-raw` disables URI encoding.
- OOB: **your own `interactsh-server`/`-client`** (`06` §9), never the shared `oast.*` pool (client default; bootcamp's `PAYLOAD.oast.fun`): target identifiers in callbacks leak.

## 10. Header fuzzing [active]
```bash
ffuf -u https://TARGET/ -H 'X-Forwarded-For: FUZZ' -w ips.txt -t 10 -rate 20    # bootcamp (+caps)
x8 -u https://TARGET/ --headers -w headers.txt -d 50 --one-worker-per-host      # hidden headers (CLI analogue of Param Miner)
```
Targets: `Host` (injection, routing), `X-Forwarded-For/-Host` (IP trust, poisoning), auth and debug `X-*` headers, cache keys. Unkeyed headers → cache cards.

## 11. Templated fuzzing: ffuf modes, wfuzz, Burp Intruder [active]
- **ffuf:** `-w a.txt:W1 -w b.txt:W2` + `-mode clusterbomb` (all combinations, default), `pitchfork` (paired lines) or `sniper` (one position at a time). Clusterbomb sends the **product**: size first (`echo $(( $(wc -l <a.txt) * $(wc -l <b.txt) ))` ÷ `-rate` = s); side lists = confirmed hits, ≤1 big list, `-maxtime-job`. `-e` extends only `FUZZ` (like `-ac`); renamed keywords need `-w exts.txt:EXT` (`…/PATHFUZZEXT`).
- **wfuzz** (`-t` conns, `-s` delay: verify flag): `wfuzz -c -z file,list.txt --hc 404 -t 10 -s 0.1 -H "$UA" -f wfuzz.json,json "https://TARGET/FUZZ"`; hide `--hc/--hl/--hw/--hh`, show `--sc/--sl/--sw/--sh` (code/lines/words/chars), regex `--hs/--ss`; `-d` body; `-z list,a-b-c`/`-w` lists fill `FUZZ`, `FUZ2Z`…: product, `-m zip` 1:1, `-m chain` in turn. Baseline: `FUZZ{zz-not-real-9f2x}` sends that value first as `BBB` (`--hc BBB`, `--hh BBB`, `--filter "c=200 and h!=BBB"`) = wfuzz's `-ac`; not the card's `--hc 400,404,403` (hides gated 403s).
- **Burp Intruder:** mark `§positions§`; Sniper / Battering ram / Pitchfork / Cluster bomb; throttle via a **resource pool** (max concurrency + delay); Grep-Match/Extract, sort by Length for outliers. Small deliberate sets (e.g. 50–100 controlled IDs on a 401/403 IDOR check), not sprays.

## 12. Pipeline [active; parse step passive]
Pipeline: SKILL.md (nuclei = coverage, not creativity; raw output = evidence). Liveness (`-mc 200,301,302,401,403,405 -rl 50`): `09` §8. Known-issue pass: `06` §8 (`$EX`; `-t http/exposures/apis/` on API hits). Non-web ports → `dirsearch --stdin`: `09` §9.
```bash
scripts/parse_ffuf_json.py out.json [--codes 200,301,403] [--urls-only] [--min-size N]   # [passive] ffuf/dirsearch/ferox JSON → deduped URLs (+ soft-404 hint)
```
Next: paths → manual review · 401/403 → §8 (arsenal T-0012; `%2e` CDN edge-suffix block on `.map`/`.bak` → T-0009; §8 caveat) · routes → §7 · params → injection/IDOR cards · unkeyed inputs → cache cards.

## Response analysis [passive]
- **Outliers first:** rare (status, size) buckets before the bulk: `jq -r '.results[]|"\(.status) \(.length)"' ffuf.json | sort | uniq -c | sort -n | head` (ffuf v2 keys `status length words lines url`).
- ffuf match `-m*` / filter `-f*` on status `c`, size `s`, words `w`, lines `l` (lists + ranges: `-fs 780-781,986`), regex `r`, time `t`; `-mmode/-fmode and|or` (default `or`). **Calibration:** `-ac` filters the soft-404 (`FUZZ` only; other keywords `-ack <KW>`); `-ach` per host; `-acc '<str>'`/`-acs` imply `-ac`.
- **Recipes** (workflow: SKILL.md): signals `-mr 'X-Powered|<title>Admin|"id":'` · all-200 site: `-mc all -ac -fs $(curl -s https://TARGET/zzz-x | wc -c)` or `-fr 'not found'` · size jitters (timestamps, nonces): `-fw`/`-fl`, `-mr`, or `-mc 301,302,307,401,403` + read `Location` · drop empties: `-fs 0`, not on `/cgi-bin/` (a CGI printing nothing = empty 200).
- **WAF/rate-limit noise** = sudden uniform 403/406/429/503, challenge HTML, same-size responses: confirm in a browser, hash the block page, back off (a block on you: stop).

## Decision gates & pitfalls
- **Never `-fc 401,403,405`.** ffuf's default `-mc` (`200-299,301,302,307,401,403,405,500`) keeps gated codes; or `-mc all` and triage after. Overrides source snippets with `-fc 404,403`, `-mc 200`-only param discovery, httpx `-fc …405`.
- **Same letter, different meaning:** `-x` proxy (ffuf/x8) / extensions (ferox) / exclude-status (dirsearch) / conns per host (kr) · `-p` delay (ffuf) / proxy (ferox, wfuzz) · `-t` threads / data type (x8) / method (nomore403) · `-d` body (ffuf/dirsearch/wfuzz) / delay (x8 ms, arjun s, nomore403 ms, gobuster) / preflight (kr) · method `-X` (ffuf/x8/wfuzz) / `-m` (dirsearch/gobuster/arjun; wfuzz iterator) · `-e` extensions / encoder list (wfuzz) · `-L` scan cap (ferox) / follow redirects (wfuzz) · `-b` body (x8) / cookie (wfuzz) · wfuzz `-V` = all-params, not verbose.
- **dirsearch:** trust `dirsearch -h`, not the apt manpage (`--recursion-depth`, `-s` = delay). Installed apt 0.4.3: `-R/--max-recursion-depth`, `-s` = session, `--format json`, `-O` = `--overwrite-extensions` (master-style `-O json` misfires); master: `-O/--output-formats`. Spelling: dirsearch `--force-recursive`, ferox `--force-recursion`.
- Unbounded recursion (ffuf depth 0, ferox `-d 0`, dirsearch `-R 0`) hammers the target; a wrong `-e` wastes requests; `-p` only delays. sec-88's `ffuf -recursive` is invalid (`09` §9); its `python3 dirsearch.py` assumes a clone (installed: `dirsearch`).
- A different status isn't a bypass; a hit is a finding only once reproduced, hand-proven on controlled objects and validated.
- Never fuzz destructive/state-changing surface blind (DELETE, admin actions, forms; keep `katana -aff` off): note it, test by hand. One variable per request.

## Floor & rate caps
- Operator fires each run; in-scope hosts only, after clipping + CDN strip (`mapcidr`, `cdncheck`: `03` §0). SAN/CNAME/rDNS names are leads, not targets; clip gau/paramspider/katana output before replay.
- No auth brute force (incl. OTP/reset-token enumeration, e.g. `seq -w 000000 999999` into `?token=FUZZ`; wfuzz card's OTP `-z range`, `-m zip` user:pass, `--basic/--ntlm FUZZ:FUZ2Z`, login lists): show a missing limit by a low-volume test on a controlled account. No DoS, no WAF/source-block evasion. **NOT DONE (floor):** UA/IP rotation (`--random-agent` in dirsearch/nomore403, ferox `-A`, gobuster `-rua`, sj `--randomize-user-agent`, dirsearch `--tor`/`--proxy-file`, wfuzz `-H 'User-Agent: FUZZ'`); keep the fixed identifying UA.
- Auth headers/raw requests: **your controlled accounts'** tokens only; authed CLI runs save their own raw output (`-o`/`-of json`; Floor §1.7: no intercepting proxy). Proxy flags (ffuf `-x` all / `-replay-proxy` matched hits, dirsearch `--proxy`, x8 `-x`/`-B`, wfuzz `-p`, ferox `--burp*`): only where an engagement runs a capture proxy (default none). Found secrets: report, never use. Third-party PII: one redacted record, stop.
- Concurrency (`-t`/`-c`) is **not** a rate: set a true rate limit where one exists. One-off `curl` = 1 request, by hand; loops `sleep`.

| Tool | Polite cap |
|---|---|
| ffuf | `-t 20 -rate 30 -p 0.1` (`-p 0.1-0.3` jitter) · prod `-t 10 -rate 20 -p 0.2` · ceiling `-rate 40 -maxtime-job 1800 -se` (`-sf` stops at >95% 403; `-sa` both) · fragile origin `-rate 5 -t 10`. Defaults (40 threads, unlimited) too hot |
| feroxbuster | `--rate-limit 40 -t 20 --auto-tune --time-limit 30m -L 4 -d ≤3` |
| dirsearch / gobuster | `-t 20 --max-rate 30–40 --delay 0.1 --skip-on-status 429,503` / `-t 5 --delay 100ms` (no rate flag) |
| kiterunner / nomore403 / wfuzz | `-x 5 -j ≤10 --delay 50ms` (no rate flag) / `-d 300 -m 5 -l` / `-t 10 -s 0.1` (verify flag; card's `-t 100` too hot) |
| arjun / x8 / Param Miner / sj | `--rate-limit 40 --stable` / `-d 50 --one-worker-per-host` / delay + concurrency caps / small input list |
| httpx / nuclei / naabu / dnsx / katana | `-rl 50` / `-rl ≤100` + `$EX` (`06` §8), pinned UA / `-rate` / **always `-rl`** (default `-1` = off) / `-rl 30 -c 5` |

Back off on the first 429/503/challenge. Size the list to the origin; the method matrix sends methods × URLs: pace it.

## Outputs to persist
- Raw output under `recon/<pass>-<date>/` via each recipe's JSON flag (ffuf `-od dir` keeps bodies; x8 `--save-responses dir`; nuclei `-sresp -srd`). Re-triage beats re-fuzz.
- Per run: baseline (status/size/words/sha1, `Server`/`WWW-Authenticate`/`Allow`), list + flags, deduped hits (`parse_ffuf_json.py`, `anew all_hits.txt`), recursion seeds, method matrix, 403 diff bodies; clean negatives (list, host, flags) in the coverage model; manifest.

## Sources
- `_sources/bootcamp-ch25-fuzzing-notes.md`: all sections.
- `~/.claude/skills/web-fuzzing/SKILL.md` §0–§7.10; `references/{ffuf-flags,filtering-recipes,forbidden-bypass,http-methods,wordlists}.md`; `scripts/` (all 5).
- `~/bb-system/methodology/RECON.md`: §1 The recon Floor; P8 (tool entries + Chaining); §13 Wordlists & resolvers.
- `~/bb-system/methodology/cards/recon/fuzzing.md`: campaign pointer, web parts, bootcamp addendum.
- `~/.claude/skills/sec-88/references/web-recon-auth.md`: API Recon; Quick port scan + fuzz pipeline; Fuzzing Tips; Big-Scope Orgs; Client-Side — JavaScript Analysis; 403 / 401 Bypass; Parameters — Manual Testing.
- `~/.claude/skills/bb-local-toolkit/SKILL.md`: FFUF Advanced Techniques (+ API brute list).
- `~/bb-system/skills/bb-hunt-methodology/references/`: `01-bug-bounty-bootcamp.md` Parts 21, 24 (CHECKLIST 1), 25 (deltas); `02-owasp-wstg.md` INFO-02–04, CONF-02–06, CONF-08, .git example; `03-htb-web.md` Parts 14, 23, 26, 27, 38, 39; `04-htb-services-apps-footprinting.md` Part 11 + completeness pass.
- Raw `~/bb-system/knowledge/3bdo-fathi/`: `bug-bounty-bootcamp/bug-bounty-bootcamp-part-21-information-disclosure.md` (leak table, cheat sheet), `htb-academy/htb-academy-part-38-web-fuzzing.md` (Validating Findings); `~/bb-system/methodology/WSTG-CHECKLIST.md`: CONF-02/03/08.
- `~/bb-system/methodology/cards/tool/web-tool-wfuzz.md`: all; raw `~/bb-system/knowledge/raw/pentesting-web/web-tool-wfuzz.md`: all sections.
- Flags checked locally 2026-12-15 (`-h`; ffuf v2.1.0 source incl. pencode; nmap 7.94 `http-methods.nse`; `curl --help all`); wfuzz, kr, nikto not installed.

## Cut for size — see source
- Flag tables, verification notes, installs (ferox `-n -D -I --thorough --auto-bail --smart --extract-links --no-state`, dirsearch `--suffixes --prefixes --subdirs`, kr `--disable-precheck`/`kb compile`, arjun `-oB --include --casing --disable-redirects`, x8 `--reflected-only -P --encode --mimic-browser`/`standart`, gobuster `dns`): RECON.md P8 (`--strict`: `x8 -h`); map: `web-fuzzing/references/ffuf-flags.md`.
- sec-88 "Fuzzing Tips" extras [active, `R` caps]: IIS `'…/(A(ABCD))/FUZZ'`, `'…/bin::$INDEX_ALLOCATION/FUZZ.dll'` (single quotes; its `-e` on `FUZZ.dll` gives `x.asp.dll`); encoded wordlists `-w md5.txt:W1 -w exts.txt:W2 -u …/path/W1.W2` (its `:/W1` aborts), then params (`<md5>.php?cmd=`).
- IIS 8.3 short names [active, one host, ≤5 threads; verify flag]: `java -jar iis_shortname_scanner.jar 0 5 URL` (decline its proxy prompt) → prefixes → local lists → ffuf `-e .aspx,.asp`: `04-htb-services-apps-footprinting.md` Part 11; skill `tech-dotnet-iis`.
- 403 path variants/primitives, full header list (`X-Forwarded-* X-Remote-* X-Originating-IP X-Real-Ip X-Client-IP X-Host X-True-IP Client-IP X-Proxy-Url Request-Uri`, `Host: TARGET.`…): sec-88 "403 / 401 Bypass" + `forbidden-bypass.md` Steps 1–2 (+ why).
- DotDotPwn traversal runs (`-m http-url … -d 20 -b`: thousands of requests, keep its delay; `-f "/???/??ss??" -e "%00.png"` dodges name filters): sec-88 "Parameters — Manual Testing".
- Resolvers: `02` §0. Per-parameter injection payloads; JSON auth-fuzz cheat sheet (type confusion, duplicate keys, Content-Type swap): sec-88 "Per-parameter injection payloads" / "JSON Request Testing".
- JS path/secret greps (quoted-path `grep -Po`), big-scope corpus building (`rush -j10` LinkFinder, bbot, dorks): sec-88 "Client-Side — JavaScript Analysis" / "Big-Scope Orgs" → `04`, `06`, `02`.
- Mini-language params (CFITSIO → SSRF/file), stateful multi-step fuzzing: `cards/recon/fuzzing.md` web parts.
- nikto (if fired: one host, `-Tuning 123be -Pause`, pinned `-useragent`; never `-evasion`, `-mutate`, tuning 0/4–9/a/c; verify flags): `02-owasp-wstg.md` INFO-02, CONF-02.
- wfuzz extras [active, own values, wfuzz caps]: matrix params (`…/path%3BFUZZ=FUZZ`, `--hw` baseline), `-V allvars/allpost` (every existing param), encoders, `-R/-L/-Z`, `--ip` host pin, recipes, output fields: wfuzz card; raw `web-tool-wfuzz.md`.
- Boundary values, bootcamp one-liners (`?FUZZ=test`, method on `/api/users/1`, recursion `-rate 50`): `_sources/bootcamp-ch25-fuzzing-notes.md`, `09` §9.
