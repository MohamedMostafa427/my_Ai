# URL harvesting, JS mining, source maps & API discovery

## When to use
- Every recon pass after live-host probing (union **archive** + **crawled** URLs, mine every JS asset, dedupe + classify per vuln class), again on any change: new host, redeploy / bundle-hash change (`08` §5), new feature.
- CLI half only (cannot click, render or log in) → union with the browser harvest (`07`). Output = **leads, never findings**; secret triage → `06`, param/route fuzzing → `05`.

Tags: **[passive]** = archives / third-party indexes / files on disk (no target traffic). **[active]** = touches TARGET (operator-fired, rate-capped, in-scope, output saved).

## 1 · Archive / index URL harvest [passive]
Run all, union: each source catches URLs others miss.
```bash
gau --subs --providers wayback,commoncrawl,otx,urlscan --threads 10 --retries 3 --timeout 60 --o gau_raw.txt TARGET
waybackurls -dates TARGET | anew wayback_raw.txt
waymore -i TARGET -mode U -oU waymore_urls.txt -lcc 0 -ci none -p 5 -t 60 -r 3 -ow -v
urlfinder -d TARGET -all -rl 50 -timeout 30 -fs rdn -o urlfinder_raw.txt
cat gau_raw.txt wayback_raw.txt waymore_urls.txt urlfinder_raw.txt | grep -oE 'https?://[^"[:space:]]+' | anew all_urls.txt   # also strips -dates column
```
- **gau**: no rate flag (`--threads`, default 1, only); `--mc/--mt/--fc/--ft` = **passive index filters**, not live fetches; OTX/URLScan keys in `~/.gau.toml` (none → quietly shallower; same for waymore/urlfinder: short ≠ exhausted).
- **waybackurls**: `-dates` adds a timestamp column (strip it); `-get-versions` lists every snapshot (diff old vs new).
- **waymore** (deepest: Wayback, all CC collections, OTX, URLScan, VT, IntelX, GhostArchive): `-lcc 0` all CC collections (biggest depth lever); `-ci none` every snapshot; `-ow` overwrite (default appends); `-wrlr/-urlr` 429 waits; `-co` estimate first. VT/URLScan/IntelX keys in `~/.config/waymore/config.yml` or they **silently skip**.
  - Archived bodies (JS/secrets): `waymore -i TARGET -mode R -oR waymore_responses -oijs -url-filename -l 0 -ci d -p 5 -t 60 -v` (`-oijs` inline JS, `-ci d` one capture/day).
- **urlfinder** (PD, maintained gau successor): `-rl` global cap; `-fs dn|rdn|fqdn` scope; `-pc` provider keys.
- **katana passive** (`-ps -pss …`, v1.1.0) is **gone in v1.6.1** → gau/urlfinder.
- Direct index APIs (shapes as in gau v2.2.4 providers):
```bash
curl -s "https://web.archive.org/cdx/search/cdx?url=*.TARGET/*&fl=original&collapse=urlkey"   # big: &page=N
curl -s "https://index.commoncrawl.org/CC-MAIN-<YYYY-WW>-index?url=*.TARGET/*&output=json&fl=url"   # ids: …/collinfo.json; &showNumPages=true, &page=N
curl -s "https://otx.alienvault.com/api/v1/indicators/domain/TARGET/url_list?limit=100&page=1"   # one sub: /hostname/<sub>/
curl -s "https://urlscan.io/api/v1/search/?q=domain:TARGET&size=100"   # next: &search_after=<last sort>
```
- CDX filters: `&filter=statuscode:200`, `&filter=mimetype:application/json` (APIs) / `application/javascript`, `&collapse=digest` (identical bodies), `&from=YYYYMMDD&to=`; `&filter=original:.*\.(asp|aspx|php|jsp|cfm|ya?ml|ini|conf)$` = legacy endpoints (paths often survive on renamed hosts). `web.archive.org/web/<ts>/<url>` is rewritten (toolbar, links); `…/<ts>id_/<url>` = original bytes (hash, diff vs live, secret-scan).
- **Removed-but-still-served files** (`-G --data-urlencode` keeps `|`/`$`): `curl -sG https://web.archive.org/cdx/search/cdx --data-urlencode 'url=*.TARGET/*' --data-urlencode 'filter=original:.*\.(bak|old|sql|zip|tar\.gz|env|conf(ig)?|log|swp|pdf|docx?|xlsx?)$' -d 'output=json&collapse=urlkey&fl=timestamp,original,statuscode,mimetype' > cdx_sensitive.json` (+ same extensions over `inscope < all_urls.txt`) → [active] `jq -r '.[1:][]|.[1]' cdx_sensitive.json | inscope | httpx -x HEAD -mc 200,401,403 -sc -cl -ct -rl 10 -H 'User-Agent: bugbounty-<handle>' -o archived_live.txt` (HEAD: no dump pulled). Live 200 = exposure lead (confirm bytes: `05` §2); 404 = lead → `id_` copy (`jq -r '.[1:][]|"https://web.archive.org/web/\(.[0])id_/\(.[1])"' cdx_sensitive.json`); secret in it → `06` §10 (live only if the current deploy has it).
- API-doc dorks: `06` §6 (extras: Cut).

## 2 · Live crawl [active]
```bash
katana -u https://TARGET -d 5 -jc -jsl -kf all -fx -iqp -fs rdn -c 10 -p 10 -rl 100 -rd 1 -timeout 15 -retry 2 -H headers.txt -j -o katana.jsonl
katana -u https://TARGET -hl -sc -nos -jc -jsl -kf all -fx -xhr -iqp -d 5 -c 10 -rl 100 -rd 1 -j -o katana_hl.jsonl   # headless SPA mode
katana -list live_hosts.txt -d 3 -jc -kf all -ot '{{qurl}}' -c 10 -rl 100 -silent -o katana_qurl.txt   # param-bearing URLs
jq -r '.request.endpoint // empty' katana.jsonl | anew all_urls.txt   # jq, not grep, over JSON
gospider -S live_hosts.txt -o gospider_out -c 10 -t 20 -d 5 --js -a -w --sitemap --robots -k 1 -K 2 --blacklist "\.(png|jpg|jpeg|gif|css|woff2?|svg|ico)$" -q
cat gospider_out/* | grep -oE 'https?://[^ ]+' | anew all_urls.txt
echo https://TARGET | hakrawler -d 5 -subs -u -s -insecure -t 5 -timeout 30 | anew all_urls.txt   # unauthenticated only
```
- httpx host lists with `-sc/-title/-td` columns: `awk '{print $1}'` first.
- **katana** (v1.6.1): `-kf` needs depth ≥3; `-fsu` collapses `/users/123` siblings; `-e cdn|private-ips|<cidr>|<regex>` drops hosts; `-fs rdn` follows every subdomain → `-fs fqdn` or `-cs` for non-wildcard scopes; `-sr -srd <dir>` raw req/resp (evidence); `-xhr` needs `-hl`; `-field` deprecated → `-ot '{{<field>}}'`. **Default `-rl` 150**: pin it; `-hrl` per host, `-ct`/`-mdp` duration/page caps. **`-aff` fills AND SUBMITS forms** → off. Headless trips bot detection → stop, don't evade (`07`).
- **gospider**: `-d 0` = infinite (never); `-r` also **requests** the `-a` Archive/CC/VT/OTX URLs unfiltered → only with an in-scope `--whitelist`; authed `--burp req.txt` → state-path regex in `--blacklist`; default UA `web` = random per request → pin `-u '<fixed UA>'` (unverified flag); output = folder (flatten).
- **hakrawler**: stdin only; `-timeout` = per-input time cap, **not** a rate limit; **no rate or exclude flag** → `-t 5`, unauthenticated only.

## 3 · JS asset collection (bundles + lazy chunks)
- [passive] **Lowest-traffic:** `.js` from crawls already run (`inscope`: §8): `jq -r '.request.endpoint // empty' katana.jsonl | grep -iE '\.js($|\?)' | inscope | anew js_urls.txt`; same over the HAR.
- [passive] `cat targets.txt | gau | grep -iE '\.js($|\?)' | sort -u`: archived JS often keeps endpoints/keys since removed (bodies: waymore `-mode R`).
- [active] `cat inscope_urls.txt | subjs -c 5 -t 15 | grep -iE '\.js($|\?)' | inscope | anew js_urls.txt`: fetches every page; `-c` = only throttle; **no proxy flag**.
- [active] `getJS -input inscope_urls.txt -complete -resolve -threads 5 -timeout 15s -output js_urls_getjs.txt`: `-resolve` (needs `-complete`) = 1 request per JS, omit = no traffic; no `--insecure`/proxy flag.
- **Save every bundle once, mine offline** (evidence, re-minable):
```bash
mkdir -p js; while read -r u; do f="js/$(printf %s "$u" | sha256sum | cut -c1-16).js"; curl -sf "$u" -o "$f" && printf '%s\t%s\n' "$f" "$u" >> js/INDEX.tsv; sleep 1; done < js_urls.txt   # [active] 1 req/s
sha256sum js/*.js > js/SHA256SUMS   # hash list for change-watch (08 §5)
```
  [active] alternatives: `wget -q -x -i js_urls.txt -P js/ --wait=1` (`-x` mirrors host/path); page→JS one level: `wget -q -r -l 1 -A '*.js' --wait=1 -P js/ https://TARGET` (challenge pages saved as "JS": quarantine, `06`).
- **Lazy chunks** [active, save loop]: webpack/Vite split code per route/role → pull the **full declared** set (manifests, chunk map, `__NEXT_DATA__`/`__NUXT__`: `07` A4, A2; also Next `_ssgManifest.js`), never-loaded (flag/role-gated) chunks too.
- No `<script src>`/manifest → also read `<link rel=modulepreload>` hrefs, then guess [active, few GETs] `/main.js /app.js /bundle.js /runtime.js /vendor.js /index.js /static/js/main.js /assets/index.js`; try `<bundle>.map` for each (§5).
- Bundle paths → framework: `/_next/static/` Next.js · `/static/js/main.*.chunk.js` CRA · `/packs/` Webpacker · `/_nuxt/` (`/__nuxt/`) Nuxt · `/assets/` + hashed names Vite · `runtime.*.js`+`polyfills.*.js`+`main.*.js` Angular CLI.
- Workers (not webpack chunks: fetch separately [active]), `sw.js` precache list (free route manifest), client config (`config.json`, `env.js`, `/api/config`): `07` A4b, A6.
- Old libraries [passive]: RetireJS (extension or CLI over `js/`) → version lookup (e.g. security.snyk.io); a version match alone = `unreached`, not a finding.
- Token detection runs **offline** (§4). **NOT DONE — floor:** live `nuclei -t http/exposures/` without `$EX`: 16 `exposures/tokens/` templates (GitHub, GitLab, Slack, Stripe, npm, Telegram, Gemini…) send the found key to the provider. Floor-safe [active]: `nuclei -l js_urls.txt -t http/exposures/tokens/ $EX -H 'User-Agent: bugbounty-<handle>' -rl 10 -o js_exposures.txt` (`$EX`, `tok_verify.txt`, other `exposures/` append paths → hosts: `06` §8).

## 4 · JS mining: endpoints, params, secrets, flags, hosts [passive on saved copies]
```bash
# jsluice (AST: finds built/template URLs regex misses); each file's own URL as -R base
while IFS=$'\t' read -r f u; do jsluice urls -R "$u" "$f"; done < js/INDEX.tsv | jq -r '.url' | anew js_endpoints.txt
find ./js -name '*.js' | jsluice secrets -c 10 --patterns=custom-patterns.json | tee js_secrets.jsonl   # filenames on stdin: no -j
jsluice secrets -j < bundle.js | jq   # raw JS on stdin NEEDS -j (same for curl -s "$u" | jsluice urls -j -R "$u")
# LinkFinder (regex, noisy: always -r, corroborate with jsluice); saved files
python3 linkfinder.py -i 'js/*' -o cli -r "^/(api|v[0-9]|internal|admin|graphql)"
python3 linkfinder.py -i https://TARGET -d -o cli   # [active] whole-domain JS; serial, no rate flag
# xnLinkFinder: best on a browser HAR (no new traffic); also emits PARAMETER names
xnLinkFinder -i capture.har -sf TARGET -o xnl_links.txt -op xnl_params.txt -sp https://TARGET -spo -orig -inc -ra "api|internal|v[0-9]|graphql" -s429 -s403 -v
# SecretFinder (other ruleset: run both)
python3 SecretFinder.py -i 'js/*.js' -o cli | tee js_secrets_sf.txt   # -e: page → <script src> → secrets [active]
# also 06 §1/§3 (flags there; gitleaks stdin = one blob): trufflehog filesystem ./js ./waymore_responses + gitleaks dir ./js (verification OFF), bulk jsluice urls, Mantra [active] sweep
```
- Flag gotchas: jsluice `-I` = **skip string-literal matches** (cuts recall: leave off), `-S` = add source line (swapped in some notes, incl. RECON.md P7), `-i` = ignore TLS (not input); output always has `filename` (`-f` matters only in `query`); no `-j` → stdin lines are filenames (empty stdout, `error: open …`); `http(s)://` inputs get fetched = [active]; `-w` (WARC) needs `application/http; msgtype=response` (space): wget WARCs (`…;msgtype=…`) are skipped. xnLinkFinder `-t` = **timeout** (`-p` = processes), `-sf` required on live input, `-d N` = [active]. §4 tools' other flags: Cut.
- Regex fallbacks (saved `js/`):
```bash
grep -roh "\"\/[a-zA-Z0-9_/?=&]*\"" js/ | sed -e 's/^"//' -e 's/"$//' | sort -u   # quoted paths
grep -rhoP "(?<=(\"|'|\`))\/[a-zA-Z0-9_?&=\/\-\#\.]*(?=(\"|'|\`))" js/ | sort -u   # Angular-style paths (PCRE)
grep -rE "aws_access_key|aws_secret_key|api key|passwd|heroku|slack|firebase|swagger|secret|config|admin|\.env|ssh key|\.git|access key|oauth_token|smtp|GTM-" js/
grep -rnoiE "['\"]?(authorization|api[_-]?key|client_secret|access_token|private_key|aws_secret\w*)['\"]?[[:space:]]*[:=][[:space:]]*['\"\`][^'\"\`]{1,120}" js/ | grep -v '\${'   # literal values, any case, ${tpl} dropped; bare names: 06 §3
grep -rhoE '([a-z0-9.-]+\.)?(s3[a-z0-9.-]*\.amazonaws\.com|storage\.googleapis\.com|blob\.core\.windows\.net|digitaloceanspaces\.com|firebaseio\.com)(/[A-Za-z0-9._-]+)?' js/ srcmaps/ responses/ rendered/ | sort -u > bucket_refs.txt   # host prefix or 1st path segment = bucket
```
  Hits: report-only, redacted (`06` §10); bucket names → `candidate-buckets.txt` after the ownership + scope gate (`06` §5).
- Secret/token shapes: `(AKIA|ASIA)[0-9A-Z]{16}` (AWS) · `AIza[0-9A-Za-z_-]{35}` (Google) · `gh[pousr]_[A-Za-z0-9]{36,}` `github_pat_` · `xox[abeoprs]-` (Slack) · `(sk|rk)_(live|test)_` (Stripe) · `sk-ant-` · `sk-(proj|svcacct|admin)-…T3BlbkFJ…`, legacy `sk-[A-Za-z0-9]{48}` (OpenAI) · `-----BEGIN [A-Z ]*PRIVATE KEY-----` · `eyJ[A-Za-z0-9_-]+\.eyJ[A-Za-z0-9_-]+\.` (JWT) · `https://[a-z0-9-]+\.firebaseio\.com`. Public by design (presence ≠ finding, `06` §10): `AIza…` browser keys, `pk_live_`, `GTM-`/`UA-` IDs.
- **Feature flags / gates:** `grep -rnoiE "(feature[_-]?flag|isEnabled|enable[A-Z_][A-Za-z_]*|experiment|beta|toggle|launchdarkly|unleash|growthbook|split\.io|optimizely|isAdmin|isStaff|role ?===|plan ?===)" js/` → `flags.txt`; client-only paid/admin gates = leads.
- **Internal/sibling hosts** → `hosts_from_js.txt`: `grep -rhoE "[a-z0-9.-]+\.(internal|local|corp|intra|lan|svc\.cluster\.local)" js/` · `grep -rhoE "(dev|stg|staging|qa|uat|preprod|sandbox|test)[.-][a-z0-9.-]+" js/` · private IPs `\b(10\.|172\.(1[6-9]|2[0-9]|3[01])\.|192\.168\.)[0-9.]+` · sibling TLDs `grep -rhoE '[a-z0-9.-]+\.(io|app|one|dev|test|cloud|ai|co)\b' js/` (`\b` keeps `.co` out of `.com`). New hosts/apexes = **re-scope leads** (ownership: WHOIS / cert CA → `01` §7–8), never probe targets.
- Also mine: GraphQL ops, WS URLs + event names, tenant/account id formats, role/plan names, `TODO|FIXME|HACK|UNSAFE` (`| grep -iv "test\|spec"`).
- **Saved HTML** (`responses/`, `rendered/`): comments `grep -rhzoP '(?s)<!--.*?-->' responses/ rendered/ | tr '\n\0' ' \n' | sort -u > html_comments.txt` (creds, TODOs, dev hosts, keys, commented-out `href`/`src`/`action` routes → §8); hidden fields `grep -rhoiE "<input[^>]+type=[\"']?hidden[^>]*>" responses/ rendered/ | sort -u > hidden_inputs.txt` (`admin=no`, `role`, `price`, `debug` = BUSL/authz leads, never flipped in recon). Keys report-only; emails = naming pattern only.
- Manual: take ≥10 endpoints (prefer ID-bearing), learn the naming convention (`get`/`update`/`list`), mutate into unseen siblings (payment/admin first), feed quoted strings into a target-vocabulary wordlist. Helpers: Cut.

## 5 · Source maps: discovery and recovery
- Discovery: [passive] trailing `//# sourceMappingURL=<file>.map` (or inline `data:` base64), `sourcesContent`, `.map` in archives (`gau … | grep '\.map$'`); [active, 1 GET per bundle, capped] `SourceMap:`/`X-SourceMap:` header, `.map` appended to each bundle URL: a 200 counts only as JSON with `sources`/`mappings` (SPA catch-alls answer 200 HTML).
- Recover [active, one GET per map]:
```bash
sourcemapper -url "https://HOST/assets/app.HASH.js.map" -output srcmaps/HOST-app   # from a .map URL
sourcemapper -jsurl "https://HOST/assets/app.HASH.js" -output srcmaps/HOST-app   # follow sourceMappingURL from the JS (unverified flag)
jq -r '.sources[]' app.js.map | head   # [passive] list original files
```
  Alternatives: `unwebpack-sourcemap`, DevTools Sources pane (maps auto-applied). [passive] Saved map with `sourcesContent` = offline rebuild (`sources[i]` ↔ `sourcesContent[i]`; `sourcemapper -url <saved .map>`, verify flag); its paths are target-controlled (`webpack:///`, leading `/`, `../`): normalize so nothing lands outside `srcmaps/`. `source-map-explorer` only visualizes.
- Recovered trees: route tables (markers: `07` A2), API clients, flags, comments, sometimes secrets → run §4 + §7 over `srcmaps/`.
- **Edge block on `.map` suffix** (CDN 403/"Request blocked", sibling assets 200; CDN matches the raw URI, origin decodes): a `%2e` variant may pass (arsenal T-0009) = resource access-control test, one single-variable [active] rung, operator-fired. Rate-limit/challenge/IP block on *you* → stop.
- No live `.map` → archived copies (waymore `-mode R`), older bundle hashes.

## 6 · API discovery: specs, GraphQL, SOAP, realtime
**OpenAPI/Swagger** [active]: often the richest artifact (every route, method, param type, model).
```bash
httpx -l live-hosts.txt -path swagger-paths.txt -mc 200 -mr "swagger|openapi" -rl 50 -H 'User-Agent: bugbounty-<handle>' -json | tee swagger-hits.jsonl   # PD httpx (03 §1)
curl -s "https://HOST/<hit path>" -o schemas/openapi.json   # save once (07's completeness gate reads this name)
jq -r '.paths | keys[]' schemas/openapi.json > spec_endpoints.txt   # [passive] → IDOR/BOLA list (staged A/B, own accounts)
jq '.components.schemas // .definitions' schemas/openapi.json > schemas.json   # OAS3 // Swagger 2 → mass-assignment fields (isAdmin, role, tenantId)
sj automate -u https://HOST/swagger/v1/swagger.json -q -i --all-content-types -o sj_automate.txt
```
- Read-only spec replay/map: kiterunner `--force-method GET`, `sj endpoints` (`05` §6). sj: no rate flag (one-shot); `automate` probes every documented operation → confirm your build sends no POST/PUT/PATCH/DELETE, else only `endpoints`/`prepare`.
- `swagger-paths.txt` = web2-recon's full list (Cut); must-haves `/swagger/v1/swagger.json /api/swagger/v1/swagger.json /nswag /openapi.json /.well-known/openapi /v{2,3}/api-docs /actuator/mappings /api-docs(.json) /{internal,admin,management}/swagger`, Quarkus `/q/openapi`; also `SecLists/Discovery/Web-Content/swagger.txt`, Assetnote `apiroutes-*` / kiterunner `.kite` lists.
- **404/403 on `/swagger` ≠ no spec** (.NET often serves the `/api/` variant): test the full list. Also: `apidetector`, `XSSwagger` (vulnerable Swagger-UI, CVE-2018-25031 family), nuclei `http/exposures/apis/` (`06` §8). Chain analysis: `api-misconfig` skill.
- Specs also seed hidden routes (`/internal /debug /v0 /legacy`) and payloads that pass type/format/enum validation (ASP.NET Core binders reject malformed input before the controller).
- Spec/HAR → **local** Postman collection [passive] (staging aid): `postman spec generate collection schemas/openapi.json -n TARGET-api --folder-strategy Tags` · `postman collection import capture-ROLE.har --name TARGET-ROLE -o postman/TARGET-ROLE` (holds the HAR's tokens: not in evidence/git) · [active] one staged request, own account, UA pinned in the collection: `postman collection run postman/TARGET-ROLE -i 'Folder/Request' --delay-request 1000 --ignore-redirects --no-report-events --output runs/`.

**GraphQL** [active]: `/graphql /graphiql /playground /altair /voyager /graphql/console /graphql-explorer /api/graphql /v1/graphql`. Error shape `{"errors":[{"message":`.
```bash
curl -s https://HOST/graphql -H 'content-type: application/json' \
  --data '{"query":"query{__schema{queryType{name} mutationType{name} types{name kind fields(includeDeprecated:true){name isDeprecated} enumValues(includeDeprecated:true){name isDeprecated}}}}"}' > schemas/graphql.json
jq -r '.data.__schema.types[]|.name as $t|((.fields//[])[],(.enumValues//[])[])|select(.isDeprecated)|"\($t).\(.name)"' schemas/graphql.json   # [passive] deprecated: hidden by default, often still resolve
get-graphql-schema https://HOST/graphql > schemas/graphql.sdl   # prisma-labs; [passive] local GraphQL Voyager: sensitive-field paths, mutations
clairvoyance -o schemas/graphql-clairvoyance.json -w wordlist.txt https://HOST/graphql   # introspection OFF (unverified flags)
python3 graphql-cop.py -t https://HOST/graphql -o json -H '{"User-Agent":"bugbounty-<handle>"}' > schemas/graphql-cop.json   # [active] one-shot (verify flags)
```
- Introspection off: (1) [passive] ops from bundles/maps (`gql\``, `query `/`mutation ` names, persisted-query `sha256Hash`/`extensions.persistedQuery`); (2) field-suggestion oracle (`Did you mean …`; clairvoyance: many requests → operator-fired, lowest concurrency); (3) GET vs POST, form-urlencoded, whitespace/newline after `__schema` beat naive regex blocks. Engine: `graphw00f` [active, small probe set]. Introspection is a read; **mutations are leads, never fired**.
- graphql-cop: introspection, suggestions, GraphiQL, tracing, unhandled errors, GET/url-encoded queries + GET mutations (CSRF), alias/batch/directive limits; give the full path (bare host = path walk); DoS-class checks one request each = detection only; no Tor/proxy; batching → rate-limit-bypass lead, never a login/OTP batch. Schema leads → `graphql` skill.

**SOAP/WSDL** [active, a few GETs, ≤1 req/s]: triggers `text/xml` + `SOAPAction`, XML bodies, `.asmx`/`/wsdl` paths, XML login forms (often front SOAP). `?wsdl` `/wsdl?wsdl` `.asmx?wsdl` `?disco` → `schemas/<host>.wsdl`; [passive] `grep -hoE '<(wsdl:)?(operation|part) name="[^"]+"|soapAction="[^"]*"|location="[^"]*"' schemas/*.wsdl | sort -u` (operation ≈ method, parts = params, `location` = real endpoint: scope-check). Operations = leads, never invoked (exploits: Cut).

**WebSocket / SSE / gRPC-web** [passive grep]: `new WebSocket(` `wss?://` `/socket.io/?EIO=` `new EventSource(` `.subscribe(` `.emit('` → each URL + event/channel names into `api-ops.txt`. gRPC-web: `application/grpc-web(+proto|-text)`, `/package.Service/Method` paths, `MethodDescriptor`/`*ServiceClient`, `-connect`/`-web` endpoints, `.proto` names.

## 7 · Dangerous-sink grep (client code + recovered source) [passive]
Over `js/`, `srcmaps/` and saved rendered HTML (`rendered/`: inline `<script>` + hydration blobs live only there; browser capture `07` or katana `-sr`).
```bash
grep -rnoE "addEventListener\(['\"]message['\"]|onmessage[[:space:]]*=|new (Shared)?Worker\(|importScripts\(" js/ srcmaps/ rendered/ | sort -u >> client-sinks.txt
grep -rnoE "innerHTML|outerHTML|insertAdjacentHTML|document\.write|eval\(|new Function\(|dangerouslySetInnerHTML|v-html|\[innerHTML\]|bypassSecurityTrust" js/ srcmaps/ rendered/ | sort -u >> client-sinks.txt
grep -rnoE "(location(\.href)?|window\.open|\.src|\.href)[[:space:]]*=|set(Timeout|Interval)\(['\"\`]|\.html\(|[$]\([^)]*\+|jQuery\.parseHTML" js/ srcmaps/ | sort -u >> client-sinks.txt   # [$]: "\$(" in a double-quoted ERE = anchor
grep -rnoE "location\.(hash|search)|document\.(referrer|URL|cookie)|window\.name|URLSearchParams|postMessage\(" js/ srcmaps/ | sort -u >> client-sources.txt
grep -rn "__proto__\|constructor\[\|prototype\[" js/ srcmaps/ | grep -v node_modules >> client-sinks.txt   # prototype pollution
grep -rniE "===.*(token|secret|hash)|child_process|execSync|spawn\(" srcmaps/ | grep -v node_modules   # server code; timingSafeEqual here, === there = strongest
grep -rnE "fetch\(|axios\." js/ srcmaps/ | grep -E "req\.|params\.|query\."   # request data → fetch/axios (SSRF/CSPT)
grep -rnoE "__INITIAL_STATE__|__APOLLO_STATE__|__NEXT_DATA__|__NUXT__|window\.__CONFIG__" rendered/ js/   # hydration state: endpoints, tokens, tenant ids, flags
```
- Route: as `07` A4b (postMessage, DOM sinks, `fetch(` from URL params); `__proto__` merges → `prototype-pollution`.
- DevTools tracing recipes (own browser, read-only): Cut.
- Full source / public repo: `SECURITY.md`; `CHANGELOG.md | grep -i "security\|fix\|CVE"`; `git log --oneline --all --grep="security\|CVE\|fix\|vuln"`. "What changed": grep recovered source for a disclosed fix diff's anti-pattern (same stack).

## 8 · Dedupe, slice, classify, stage [passive: zero network]
```bash
TARGET_RE=${TARGET//./[.]}; inscope(){ grep -iE "^https?://([a-z0-9-]+[.])*${TARGET_RE}(:[0-9]+)?(/|\$)"; }   # wildcard scope; host list → allowlist grep
inscope < all_urls.txt | anew -q inscope_urls.txt
rm -f uro_clean.txt; uro -i inscope_urls.txt -o uro_clean.txt   # uro APPENDS to -o (a+) → rm first
cat uro_clean.txt | unfurl -u keys > param_names.txt
cat all_urls.txt  | unfurl -u apexes > new_apex_candidates.txt   # → re-scope leads
cat all_urls.txt  | unfurl -u format '%d%p' > host_path.txt   # endpoint inventory
for p in xss ssrf sqli idor lfi rce redirect ssti debug_logic; do gf "$p" < uro_clean.txt | tee "gf_${p}.txt"; done
cat gf_xss.txt | uro | qsreplace '"><svg/onload=XNLMARKER>' | anew xss_fuzz.txt
cat gf_redirect.txt | uro | qsreplace '//canary.example' | anew redirect_fuzz.txt
cat uro_clean.txt | httpx -mc 200,301,302,401,403,405 -rl 50 -H 'User-Agent: bugbounty-<handle>' -o live_urls.txt   # [active] deduped set only
```
- uro `-w`/`-b` take comma or space lists (`-b` replaces the built-in), `-f hasparams` = injectable surface; unfurl JSON = `json` verb (no flag), `format '%e'` = extensions; gf `-dump <p>` audits a regex; anew echoes only new lines (re-run = change-watch diff); qsreplace replaces every value (dedupes host+path+param sets), `-a <v>` **appends**, bare `-a` = dedupe. Benign markers only (never `alert()`); SSRF → own interactsh; LFI → benign traversal canary. Rest: Cut.
- Interest greps: params, API, upload, admin, auth (verbatim in `09` §8) · logic `[?&](debug|test|is_?admin|admin|role|price|amount|discount|trust[a-z]*)=` → `logic_params.txt` (BUSL/mass-assignment; never flipped in recon) · leaked object IDs (unpredictable-IDOR seeds; also Referer, OAuth buttons, hard-coded) `[0-9a-f]{8}(-[0-9a-f]{4}){3}-[0-9a-f]{12}` · PII in URLs `[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}` (one redacted record, stop).
- Handoff: param lists (`unfurl keys` + `xnl -op`) → arjun/x8/ffuf + `burp-parameter-names.txt` (`05` §5); recon wordlist → `05` §2; 401/403 → `05` §8; gf lists → class hunters (dalfox XSS, manual IDOR; nuclei DAST/fuzz stays excluded); new apexes → scope check, then dnsx/httpx + wildcard-DNS check (`02` §6).

## Decision gates & pitfalls
- Scope gate (§8 `inscope`) **before** any active step: archives/crawlers surface third-party hosts; a harvested URL, SAN or JS-referenced host never widens scope.
- Entry bundle only ≠ mined: diff declared vs loaded chunks (unmined flag-gated chunks = classic miss); a `.map` present but never pulled = gap.
- `httpx` on PATH may be the Python client: use ProjectDiscovery httpx (`03` §1).

## Floor & rate caps
- Operator fires every [active] step, in scope, output saved: CLI tools write `-o/-j/-sr`; browser traffic = Chrome network log/HAR, no intercepting proxy (Floor §1.7).
- Caps = values pinned in each command above (lower to the profile's global RPS if set); JS save ≤40 apps × 40 files (deep 120 × 80), ≤2 MiB + 10 s/file; nuclei `-rl ≤100 $EX`; xnLinkFinder live `-p ≤5 -s429 -s403`. No rate flag (LinkFinder `-d`, SecretFinder `-e`, sj, clairvoyance, graphw00f, graphql-cop) = serial operator one-shots.
- Authed crawls: no state-changing GETs (katana `-cos` regex `07` A4, gospider `--blacklist`, hakrawler never authed); session headers to in-scope hosts only. sj and GraphQL: no state-changing calls.
- Postman CLI: never `-w` (uploads to Postman cloud) or `run` without `-i` (fires every request, writes too, at delay 0); `run`/`spec lint` report events to its API Catalog unless `--no-report-events` (don't lint target specs).
- **NOT DONE — floor:** katana `-tlsi` (JA3 randomization), `-csp/-csk` (CAPTCHA solver), `-al user:pass` (creds in the crawler; log in via browser, `07` A1), `-ns` (scope off); gospider random per-request UA (pin one); wget `--random-wait`; any UA/IP/TLS rotation or challenge solving past a block on the tester → stop, log.
- Secrets: **reported, never used to authenticate**: trufflehog `--no-verification`, verifying nuclei token templates excluded (§3); provider verification = authenticating (explicit approval only, `06` §10).
- Third-party PII in archived responses or URLs: one redacted record, then stop. OOB markers → your own interactsh, never shared `oast.*`.
- Hosted APIs (URLScan/OTX/VT/CommonCrawl): bare indicator only, no client context or keys. urlscan.io = **search only**, never submit a scan (public by default: disclosure + traffic to the target).

## Outputs to persist (`recon/<pass>-<date>/`)
Every `-o`/`-oU`/`-oR`/`-srd`/`tee`/`anew`/`>` target above, notably `js/` (+ `INDEX.tsv`, `SHA256SUMS`), `srcmaps/`, `schemas/`, `rendered/`, `waymore_responses/`, `gospider_out/`, `runs/`; secret outputs (`js_secrets*`, trufflehog/gitleaks JSON) report-only, redacted · `MANIFEST.md` (what ran, counts, caps, missing keys, gaps).

## Sources
- `~/bb-system/methodology/RECON.md`: §1 "The recon Floor"; P7 "URL & JS harvesting, crawling & classification" (all); P8 `kiterunner`, `sj (Swagger Jacker)`, Chaining; P9 `trufflehog`, `gitleaks`, `jsluice`, `Mantra`, `SecretFinder`, Chaining (JS-hash re-scan); §11 Google dork catalog.
- `~/bb-system/methodology/AUTH-CRAWL.md`: §A4, §A4b, §A5, §A6.
- `~/.claude/skills/web2-recon/SKILL.md`: Step 4–5, ATTACK SURFACE TRIAGE, gf Patterns, JS ANALYSIS, SECRET SCANNING IN JS BUNDLES, TECH STACK DETECTION, API Spec / Swagger / OpenAPI Discovery, Operator Notes.
- `~/.claude/skills/sec-88/references/web-recon-auth.md`: "API Recon", "Recon One-Liners & Quick Wins", "Client-Side — JavaScript Analysis" (Static + Dynamic).
- `~/.claude/skills/osint-methodology/SKILL.md` §12.1, §13; `~/.claude/skills/offensive-osint/references/probes-and-wordlists.md` §16.1–16.2, §16.9–16.11, §16.23.
- `~/.claude/skills/bb-local-toolkit/SKILL.md`: "Step 5: JS secrets", "Source Code Recon", "Language-Specific Grep Patterns" (JS rows), "What Changed" / "6 Key Patterns".
- `~/bb-system/skills/bb-hunt-methodology/references/`: `01-bug-bounty-bootcamp.md` Part 5 (JS grep patterns), Part 24 (CHECKLIST 1, 10; Tools); `02-owasp-wstg.md` Part 2 (INFO-01 Archives, INFO-05, INFO-06, worked chain), Part 3 (CONF-04, -05, -11); `03-htb-web.md` Part 3, Part 39; `08-osint-recon.md` Ch3, Ch20. Card `~/bb-system/methodology/cards/recon/external-recon-methodology.md` "Added from 3bdo-fathi archive (2026-12-15)"; raw `~/bb-system/knowledge/3bdo-fathi/` bug-bounty-bootcamp parts 5, 24, osint-techniques ch3 §4, ch20 §4.
- Checked locally 2026-12-15: katana v1.6.1, gau v2.2.4 (providers → API shapes), waybackurls, jsluice, trufflehog 3.95.2, nuclei (`-tl`; token templates → key shapes), uro, anew, gitleaks v8.30.1, wget, PD httpx v1.12.0, Postman CLI v1.73.0; new greps/jq run on synthetic data. Not in sources: index-API URLs, secret shapes, flag/host regexes, SourceMap header, `sourcemapper -jsurl`, clairvoyance/graphw00f, WS/gRPC-web greps, `includeDeprecated`; uncheckable flags → "(unverified flag)"/"(verify flag)".

## Cut for size — see source
- Install lines + full flag glossaries of every P7 tool above (e.g. waymore filters/`-x*` source toggles, xnLinkFinder `-m` memory %, unfurl format codes, upstream-proxy flags): `~/bb-system/methodology/RECON.md` P7.
- noseyparker / GitHub-org secret scanning (`RECON.md` P9; covered in `06` §1–3).
- Non-JS grep rows + Solidity "Dangerous patterns" row: `~/.claude/skills/bb-local-toolkit/SKILL.md` "Source Code Recon", "Language-Specific Grep Patterns".
- `~/.claude/skills/sec-88/references/web-recon-auth.md`: "Recon One-Liners & Quick Wins" outside URL/JS recon (CIDR/org lookup, `__proto__` page-fetch sweep, sitemap time-based SQLi, FortiOS/Ivanti PoCs, naabu→httpx→dirsearch); "API Recon" (dorks `intitle:api | developer`, index-of `api.yaml`/`apikey.txt`, `API_SECRET*` in env/yml); "Client-Side — JavaScript Analysis" (FindSomething, `endext`, JSMiner/BCheck `Certain-leaks-checker`, script-src bookmarklet; DevTools `monitor(fn)`, JSON-sender wrap, `location` getter/setter hooks, plugin stack trace, DOM breakpoints).
- Well-knowns, PWA manifest, export/upload shapes, storage dumps: `~/bb-system/methodology/AUTH-CRAWL.md` §A6–A7 (→ `07` A6–A7).
- Full `swagger-paths.txt`: `~/.claude/skills/web2-recon/SKILL.md` "Default discovery path wordlist" + probes §16.1.
- OWASP Attack Surface Detector (gray-box endpoints + params from server source; in-scope public/leaked repos only): `~/bb-system/skills/bb-hunt-methodology/references/02-owasp-wstg.md` Part 2 INFO-06.
- SOAP/REST exploitation (SOAPAction dispatch spoofing, SOAP-envelope SQLi, encoded-slash path traversal): `~/bb-system/skills/bb-hunt-methodology/references/03-htb-web.md` Part 39; `~/bb-system/methodology/cards/vuln/dotnet-soap-wsdl-client-exploitation.md`.
