# IDOR / BOLA (Insecure Direct Object Reference)

`pentesting-web/idor.md` · **vuln** · [raw HackTricks page](../../../knowledge/raw/pentesting-web/idor.md)

> An endpoint accepts a user-controllable identifier used directly to access an object without verifying the caller is authorized, enabling horizontal/vertical escalation, mass-data exfiltration, token theft and account takeover.

## Fire when you see (fingerprints)
- Object-referencing params: path /api/user/1234, /files/<uuid>; query ?id=42, ?invoice=2024-00001; body {"user_id":321,"order_id":987}; headers/cookies X-Client-ID: 4711
- Sequential/predictable identifiers (if id=64185742, 64185741 likely exists)
- Download endpoints like /download.php?id=<int>, /view.php?username=&file=
- Multi-ID endpoints (chat_users[0]/[1]) checking only that you are logged in
- Composite IDs encoding owner+object in one client-controlled value
- Search/autocomplete/analytics endpoints backed by a secondary index
- Short IDs merely encoded (ASCII→hex/Base64) used as bearer tokens (QR/wristband)


## Test Plan
> Senior-tester execution order for this class. Each case — *trigger* (precondition/observable to confirm first) · *do* (exact action/payload) · *expect* (the signal that means susceptible) · *→* pass/fail routing · floor note where a rung is dangerous. This plan is the executable overlay; the Detection/Exploitation/Payloads sections below are its reference. The card feeds hypotheses — prove on-target and pass the 8-gate before it is a finding.

**P0 · Precondition & trigger-confirm**
- [P0.1] *trigger:* object-referencing params (path /api/user/1234 or /files/<uuid>; query ?id=42, ?invoice=2024-00001; body {"user_id":321,"order_id":987}; header/cookie X-Client-ID:4711). *do:* point at the exact client-controlled identifier. *expect:* server returns/mutates an object keyed directly on that value. *→* pass: P1 · fail: no client-controlled object ref, stop.
- [P0.2] two controlled accounts A (attacker) + B (victim), both yours; record A's and B's object ids; capture on (Chrome HAR); baseline A reading A's own object (authorized 200).

**P1 · Surface mapping**
- [P1.1] read endpoints (GET /download.php?id=<int>, /files/<uuid>, /view.php?username=&file=).
- [P1.2] write/state endpoints (PUT/PATCH/DELETE /api/lead/{id}, profile/order/settings updates).
- [P1.3] multi-ID / composite / indexed surfaces (chat_users[0]/[1], composite owner+object ids, search/autocomplete/analytics backed by a secondary index, short IDs merely ASCII→hex/Base64-encoded used as bearer tokens — QR/wristband).

**P2 · Detection probes**
- [P2.1] *do:* swap-id probe — with A's session/cookie unchanged, change ONLY the id to B's object. *expect:* no authz error; B's data returned/accepted. *→* pass: P3 · fail: P2.2.
- [P2.2] *do:* error-response oracle calibration — compare 'User not found' vs 'File does not exist' vs validation-error with a known-positive and known-negative (card Detection). *expect:* distinguishable oracle (cleanest 200-with-item vs 204; else count/length/error/timing). *→* pass: P3 (enumeration oracle live) · fail: P2.3.
- [P2.3] *do:* composite-ID identity-confusion probe — swap ONLY the owner component of a composite id (Zimbra EWS FindItem pattern). *expect:* downstream authz runs as the object owner, not the caller. *→* pass: P3 · fail: class refuted on these surfaces.

**P3 · Confirmation**
- [P3.1] *do:* deterministic confirm — A reads (or writes) B's object with ONLY the id changed and A's token held constant; diff against the A-reads-own baseline. *expect:* B's PII/record returned, or B's record provably mutated. *→* pass: P4. floor: ONE record is the proof.

**P4 · Exploitation ladder** (stop each rung at benign/one-record proof)
- [P4.1] *do:* horizontal read — retrieve ONE of B's records (PII + any embedded JWT/session token); for encoded-bearer surfaces, decode then request a neighbor (e.g. to_hex('C-285-100') then GET /memories/api?id=<hex>, per Payloads) to show cosmetic encoding adds no entropy. *expect:* B's single record / token. floor: one redacted record, then STOP — no sweep against real users.
- [P4.2] *do:* horizontal write — set a reversible benign marker on B's object (PUT /api/lead {"lead_id":<B>} with A's cookie, per Payloads). *expect:* B's object changed under A. floor: your own B only; benign, reversible change; **never delete** (Floor §1.4) — a delete capability is recorded as an unproven precondition, not claimed.
- [P4.3] *do:* controlled-sweep pattern proof — tiny bounded ffuf id-sweep across YOUR OWN two accounts' id range only (ffuf -fr 'File Not Found', per Payloads) and prove claimed rate-limiting absent by re-running the identical config (card Bypasses). *expect:* sequential ids resolve + identical throughput on rerun = enumerable + no limit. floor: never enumerate real users; stop at pattern proof (cite McHire-class mass-breach as impact, do not reproduce it).

**P5 · Escalation & chaining**
- [P5.1] *do:* vertical — low-priv A reaches an admin-only object/function by id. *expect:* privileged data/action returned to A. pivot: admin object id guessable/leaked.
- [P5.2] *do:* ATO chain — use a leaked id/token to drive password-reset or token theft of B (card Escalation; Related: ATO, stale-authorization). *expect:* B's account actioned from A. pivot: response embeds reset token / session; IDOR+default-admin-creds is reference-only (do not brute real creds). floor: your own B account.
- [P5.3] *do:* search-index substring oracle — constrain the query to one accessible object so object-presence = membership test, then extract a hidden indexed field char-by-char from a distinctive marker (@ or ://), bidirectional, keeping the object filter fixed (card Notes; GET /api/search?query=... pattern in Payloads). *expect:* hidden field substring recovered. floor: extract the minimal proof substring, not the whole corpus.

**P6 · Validation (8-gate) & evidence**
- [P6.1] capture: A-reads-own baseline + A-reads/writes-B modified + the single changed variable (the id) + before/after of B's object for a write + raw req/resp + screenshot/HAR with B's PII redacted (one record). Run the 8-gate; severity = demonstrated ceiling (one-record read vs write vs vertical/ATO), not the imagined mass breach.

**P7 · Write-back**
- record the disposition (confirmed / refuted / unreached / blocked-by-control) + evidence path in the engagement journal (`hunt-memory/journal.jsonl`, card `idor`) and engagement memory; note endpoint, id shape (sequential / composite / encoded), and whether writes were reachable — refutations first-class (an endpoint that enforces object authz stops re-testing it).


## Validator

> Discovery ≠ validation (`methodology/VALIDATORS.md`). The finder proposes; a clean-context validator observes this oracle on a replay. The finder never sets `confirmed` or severity.

- **Oracle (signal = real):** clean-context validator replays the request with account A's session held constant and ONLY the object identifier changed to account B's object (both operator-controlled), and observes B's record returned or B's object provably mutated — diffed against the A-reads-own baseline; judged against the per-role access map (does this break a DOCUMENTED boundary, or is it access A legitimately holds?); with a logged-out negative control (identical request, no session → MUST be denied).
- **Success shapes:** horizontal read — B's PII/record/embedded JWT-or-session token returned where the baseline returned only A's · horizontal write — B's object changed under A's token (reversible benign marker, before/after diff; delete is never performed) · vertical — low-priv A reaches an admin-only object/action by id · composite-ID identity confusion — swapping ONLY the owner component runs downstream authz as the object owner (Zimbra EWS `FindItem` shape) · encoded-bearer surface — decode (ASCII-hex/Base64) then request a neighbor resolves with no session binding · enumeration oracle — 200-with-item vs 204/404, else count/length/error/timing delta, calibrated on a known-positive and known-negative. A generic "not found"/validation error IDENTICAL for owned and foreign ids is a true negative.
- **Benign proof (floor):** ONE redacted B-record, then STOP — no sweep of real users; writes only on your OWN B, benign and reversible (revert after); enumeration proven as a bounded pattern across your own two ids only — never enumerate real users (cite McHire-class breach as impact, do not reproduce it).
- **Severity:** set by the oracle from demonstrated reach via `methodology/SEVERITY-RUBRIC.md` (precondition recorded separately from impact). Anchor: cross-account read/write of one user object = High; vertical / privileged-action / token-or-reset ATO chain on controlled accounts = Critical; own-data quirk or cross-account read of a non-sensitive field only = Low–Medium.
- **Fallback:** clean deterministic oracle (A-vs-B diff on the one changed id); the "breaks a documented boundary" judgment grounded in the per-role access map + threat model (`COVERAGE-MODEL.md`), three-way verdict (matches-role / breaks-boundary / no-role-should-reach).

**Dedup:** per-input · key = {route-template × object class} with the id normalised to `{id}` — each endpoint/object that misses object-level authz is its own finding and fix (`methodology/FINDING-LIFECYCLE.md §4`)


## Detection
- Use an authenticated low-privilege session; change ONLY the ID keeping the same token/cookie — absence of an authz error signals IDOR
- Prefer GET/PUT/PATCH/DELETE endpoints that read or update data
- Manual tamper in Burp Repeater (change lead_id/object id)
- Explore hidden/alternate flows that expose extra APIs
- Error-response oracle: compare 'User not found' vs 'File does not exist' vs validation error to enumerate users/files
- Calibrate search oracle with known-positive and known-negative terms; 200-with-item vs 204-no-item is cleanest, but count/length/error/timing also work


## Exploitation
- Decrement/increment numeric ID to retrieve other users' records (PII + embedded JWT/session token)
- ffuf download-ID sweep with valid cookie + -fr 'File Not Found' to filter 404 templates
- Combinatorial dual-ID fuzz (ffuf -w seq:NUM1 -w seq:NUM2) + jq to drop symmetric (A,B)/(B,A) duplicates
- Username-param fuzz holding benign filename, filter on 'User not found' to find valid users, then request their files directly
- Composite-ID identity confusion: owner component both selects object AND initializes authz context (Zimbra EWS FindItem) — downstream checks run as object owner not caller
- Search-index blind substring oracle: constrain query to one accessible object so object presence = membership test for attacker text in hidden indexed field; bidirectional extend() from a distinctive marker (@ or ://) prepending/appending alphabet chars, backtracking on multiple hits
- Encoded-ID bearer brute: Burp Intruder Pitchfork/ClusterBomb with payload-processing ASCII-hex prefix/suffix rule + grep-match on valid-response markers


## Escalation
- Horizontal: read/update (reversible marker) other controlled users' data; delete is described, never performed
- Vertical: low-priv user reaches admin-only functionality
- Mass-data breach when IDs sequential (e.g. McHire ~64M applicant records) — state scale from the one-object proof + the ID-space shape; never enumerate (Floor §1.3)
- Account takeover via stolen token / password reset of other users
- IDOR + default admin creds (123456:123456) → company-wide critical breach


## Bypasses
- Encoding (ASCII→hex/Base64) adds no entropy — short IDs stay enumerable despite cosmetic encoding
- Claimed rate-limiting proven absent by rerunning identical Intruder config and seeing identical throughput/hit-rate
- Normalizing 200/204 responses only obscures the oracle signal, does not fix the authz failure


## Payloads
```
PUT /api/lead/cem-xhr {"lead_id":64185741} with another account's cookie
ffuf -u 'http://host/download.php?id=FUZZ' -H 'Cookie: PHPSESSID=..' -w <(seq 0 6000) -fr 'File Not Found'
ffuf -u 'http://t/chat.php?chat_users[0]=NUM1&chat_users[1]=NUM2' -w <(seq 1 62):NUM1 -w <(seq 1 62):NUM2 -ac
GET /api/search?query={candidate}%20AND%20((workspaceId=1%20AND%20ITEM_DETAILS:ITEM_ID=23)) with low-priv session
to_hex('C-285-100')=='432d3238352d313030' then GET /memories/api?id=<hex>
```


## Tools
- Burp Suite: Repeater, Intruder (Pitchfork/ClusterBomb, payload-processing encode rules), extensions Authorize, Auto Repeater, Turbo Intruder (Authorize / Auto Repeater: reference only — no intercepting proxy on engagements, Floor §1.7; capture via Chrome HAR, re-send via Burp Repeater / curl as raw send tools)
- OWASP ZAP: Auth Matrix, Forced Browse (reference only — no intercepting proxy on engagements, Floor §1.7)
- ffuf + jq
- curl loop
- GitHub: bwapp-idor-scanner, Blindy (bulk IDOR)


## Notes
- One object proves the pattern — capture one redacted record then stop (floor: no mass enumeration against real users).
- A substring oracle does NOT identify position zero; every char anywhere in the hidden value tests positive — start from a distinctive marker and extend both directions.
- Keep the object filter fixed during oracle extraction or unrelated docs cause false positives; don't blindly keep the first successful extension (multiple branches possible).
- Fix: object- and field-level authz BEFORE query evaluation; unguessable UUIDv4/ULID; central RBAC/ABAC middleware; rate-limit + log enumeration.


## Related
- session-scoped authorization state reuse (403-and-401-bypasses)
- stale authorization after role/membership/key changes
- API identity-context confusion (web-api-pentesting)
- mass-assignment
- OWASP A01 Broken Access Control


## Added from 3bdo-fathi archive (2026-12-15)

> Paraphrased study notes from https://3bdo-fathi.github.io (summaries of Bug Bounty Bootcamp, OWASP WSTG, HTB Academy, eCPPT and others). Leads for hypotheses, never evidence. Full source notes: skill `bb-hunt-methodology` → `references/`; mirror: `knowledge/3bdo-fathi/`.

*appsec-devsecops-part-8-secure-coding-pitfalls*
- Twin-route tell: a safe /api/me (id from session) usually has a legacy/admin /api/users/<id> sibling taking the id from the URL; test the id-param twin with A's token and B's id.
- Inspect your OWN profile/object JSON for over-returned fields (password hash, tokens, internal flags); an IDOR on that route then leaks them cross-account, raising the demonstrated ceiling.

*appsec-devsecops-part-11-secure-design-principles*
- When an authz gate exists, look for check/use mismatch: check reads req.params.id but lookup uses query/body id, or check first duplicated param and use last -> swap only the used copy to B's id.
- Verb asymmetry: ownership check wired on GET only; replay the same resource id with PUT/PATCH as A against B's controlled object (benign, reversible marker); an open DELETE is recorded as reachable-but-unfired, never sent (Floor §1.4).

*bug-bounty-bootcamp-part-10-insecure-direct-object-references-idor*
- Authz diff by HAR replay (Floor §1.7: no intercepting proxy): replay each captured HAR request (DevTools Copy as fetch / curl) with the other account's session cookies and tag it Bypassed / Enforced / Is enforced??? — manually confirm each Bypassed.
- Same object, every verb: loop GET/POST/PUT/PATCH with A's cookie on B's object id (curl -w '%{http_code}') — protected GET often hides an open PUT/DELETE; writes use a reversible marker, DELETE is never fired (record it as an unproven precondition — Floor §1.4).
- Legacy/parallel routes: replay the request on /api/v1/ vs /api/v2/ and against the mobile backend — the ownership check is often missing on one of them.
- UUID objects: find where controlled B's UUID leaks to A (search / list / notification), then reuse that one id — never harvest real users' ids (Floor §1.2/§1.3); also try the alternate key (username/email/slug).
- Look for ids nested in JSON (`{"account":{"id":7}}`), arrays, secondary params, or base64-encoded values; blind write IDORs confirm only via side effects on account B.

*bug-bounty-bootcamp-part-17-application-logic-errors-and-broken-access-control*
- Passive BFLA: replay each admin HAR request with the low-priv session; flag if still 200 with the same body (Floor §1.7: no intercepting proxy).
- Forced-browse unlinked admin routes as low-priv: `ffuf -u https://target/FUZZ -H 'Cookie: session=<user>' -mc 200,302 -w /usr/share/seclists/Discovery/Web-Content/AdminPanels.txt`.
- Version/prefix drift loop: `for v in v1 v2 internal; do curl -s -H 'Cookie: session=<user>' https://target/api/$v/admin/users -o /dev/null -w "$v %{http_code}\n"; done` — older/internal prefixes often skip the check.
- Tenant swap: `GET /api/org/<ORG-B-ID>/invoices` with an org-A session (both controlled orgs); verb gap: protected GET vs unprotected PUT/POST on the same object.

*htb-academy-part-30-web-attacks*
- Encoded refs: `contract=MQ%3D%3D` = urlencode(base64('1')); regenerate via `echo -n $i | base64 -w 0 | jq -sRr @uri`, fetch with `curl -s -O -J`; contract_<md5(id)>.pdf names are computable from JS.
- Role carried in a cookie (`role=employee`): flip to the role named in an error ('...for admins only') on read endpoints; a full profile of another uid returned = vertical+horizontal IDOR.
- uuid/secret-as-guard on PUT is defeated when a GET IDOR leaks the uuid - chain read-IDOR into write-IDOR, demonstrating the write on your own second account only.
- Per-user token endpoints (/api.php/token/<uid>) returning another user's reset token chain straight to ATO via the reset handler; if POST reset is checked, retry as GET.
- Intruder numeric sweep: sort by response Length; a single outlier marks the object with extra content - stop at one object per endpoint.

*owasp-wstg-part-4-identity-management*
- Provisioning authz (IDNT-03): as a mid role (team manager) create a user with a role above your own, or disable a higher-priv account — all accounts operator-controlled; replay the admin provisioning request with a low-priv session — 2xx = vertical escalation. Revert after.
- Build the role x function permission matrix (anon/customer/support/admin, expected yes/no per cell) before testing; it is the oracle the HAR-replay (A↔B session swap) results are diffed against.

*owasp-wstg-part-6-authorization*
- Static-resource IDOR: user-keyed static paths (/images/users/<id>/avatar.png, /exports/report_<n>.pdf) are often served by the web tier with no app authz — request B's path with A's session or none.
- Inject an id where none exists: add user_id/account_id to a request that normally infers the owner from the session; some handlers prefer the client value when present.
- Multi-step flows: the ID is often checked at step 1 and trusted at step 2/confirm — swap only the step-2 ID to B's object.
- Operation IDOR: on transfer/move style actions swap the source (from=) not the destination; the check is often only on who receives.
