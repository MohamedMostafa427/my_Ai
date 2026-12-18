# Firebase Realtime Database

`pentesting-web/firebase-realtime-database.md` · **vuln** · [raw HackTricks page](../../../knowledge/raw/pentesting-web/firebase-realtime-database.md)

> Misconfigured Firebase Security Rules on a cloud JSON Realtime Database let an unauthenticated or low-privilege client read, write, or delete other users' data, including authorization fields, via the REST interface.

## Fire when you see (fingerprints)
- App/mobile/web SDK calls to https://<database>.firebaseio.com/...json
- Firebase JS/Android SDK config (databaseURL, apiKey, projectId) in bundles or APK
- REST endpoints ending in .json with auth=, access_token=, orderBy=, equalTo=, limitTo params
- Permission denied vs null responses from firebaseio.com
- Google OAuth / Firebase Auth ID token usage


## Test Plan
> Senior-tester execution order for this class. Each case — *trigger* (precondition/observable to confirm first) · *do* (exact action/payload) · *expect* (the signal that means susceptible) · *→* pass/fail routing · floor note where a rung is dangerous. This plan is the executable overlay; the Detection/Exploitation/Payloads sections below are its reference. The card feeds hypotheses — prove on-target and pass the 8-gate before it is a finding.

**P0 · Precondition & trigger-confirm**
- [P0.1] *do:* grep JS bundles / APK for `databaseURL`,`apiKey`,`projectId` and capture any live `https://<db>.firebaseio.com/....json` call · *expect:* a concrete `<db>` host + at least one real child path seen in app traffic · *→* pass: P1 · fail: no Realtime DB in use, stop (`.firestore.googleapis.com` is a different card).
- [P0.2] register two disposable test users — A (attacker), B (victim); pull each one's Firebase ID token (the REST `auth=` value) from the app auth flow; capture on (Chrome HAR); baseline the app's own `.json` requests (exact paths + query shape).

**P1 · Surface mapping**
- [P1.1] from observed traffic list every CONCRETE child path the app reads/writes (e.g. `profiles/<uid>`, `orders/<id>`) — never infer a path from its parent. One line per distinct path.
- [P1.2] flag which paths carry authorization/trust fields (`role`,`isAdmin`,`owner`,`plan`) vs other-user PII — those become the P4 targets.

**P2 · Detection probes**
- [P2.1] *trigger:* root read · *do:* `curl -i 'https://<db>.firebaseio.com/.json'` · *expect:* `401` + `{"error":"Permission denied"}` · *→* pass (locked root does NOT end it — rules are per-path): P2.2 · fail (root returns a JSON tree): whole DB world-readable → jump P3.
- [P2.2] *trigger:* a known child path · *do:* GET each `<known_path>.json` first unauthenticated, then as user A · *expect:* a JSON body of another user's record (not `null`, not Permission denied) · *→* pass: P3 · fail: try P2.3.
- [P2.3] *trigger:* plain GET denied but the client uses a query · *do:* replay the client query shape `?orderBy=%22owner%22&equalTo=%22<A_uid>%22`, then swap `equalTo` to B's uid / drop `limitTo` · *expect:* B's record returned → rule trusts the query constraint, not `auth.uid` · *→* pass: P3 · fail: next path.

**P3 · Confirmation**
- [P3.1] *do:* baseline = A reads A's own path (`200` JSON); one-changed-variable = identical request carrying B's uid/path under A's token (or no token) · *expect:* B's data returned under A's identity, deterministic and repeatable · *→* pass: P4. (read access confirmed)

**P4 · Exploitation ladder**
- [P4.1] read rung: capture exactly ONE of B's records (or one authorization value) as proof · floor: stop at one redacted record — do NOT enumerate the collection.
- [P4.2] inherited-write rung: *trigger:* parent `.write` grant + a child relying on `.write:false` · *do:* as user B on B's OWN record, PUT `--data '"admin"'` to `profiles/<B_uid>/role.json?auth=<B_token>` (use the PUT in Payloads) · *expect:* `200` echoing `"admin"` — child protection bypassed by the parent grant · floor: save the original value first; target the CHILD path (a parent PUT replaces its siblings); restore after.
- [P4.3] trust rung: *do:* confirm the app actually honors the written field — B's session now exposes the admin/privileged capability · *expect:* privilege visibly granted → THIS is the severity, not the raw write.
- [P4.4] delete rung: *trigger:* a field guarded only by a child `.validate` · *do:* never fire the `DELETE <test_field>.json` (nor a `PUT null`, which is the same delete) — Floor §1.4; record the null-delete as **reachable-but-unfired (unproven precondition)** from the rule shape, and prove write reach only with a reversible `PUT` of the field's own current value on B's OWN record · *expect:* `200` echoing the unchanged value = write reachable; the `.validate`-skipped-on-null invariant break is described, never demonstrated · floor: controlled record only; save the value first.

**P5 · Escalation & chaining**
- [P5.1] cross-user read = BOLA/IDOR over NoSQL → one record is the demonstrated ceiling; pivot to the `idor`/BOLA card if the object-id pattern generalizes across the REST API.
- [P5.2] trusted-role write = privilege escalation → ride to the single privileged action it unlocks, then stop; chain to `web-api-pentesting` if the elevated role opens admin REST routes.

**P6 · Validation (8-gate) & evidence**
- [P6.1] per rung capture: baseline req/resp (A on own), modified req/resp (changed uid/path/token = the ONE variable), before/after value for any write + the restore request, raw `curl` + Chrome HAR, screenshot of B's returned record (redact PII to one field). Run the 8-gate. Severity = demonstrated ceiling: read-only = IDOR; app-trusted-role write = privesc; null-delete = reachable-but-unfired precondition (not claimed). A `null` body or a denied parent alone is NOT a finding.

**P7 · Write-back**
- record confirmed / refuted / unreached / blocked-by-control (e.g. `.validate` rejected the write, or the rule actually keyed on `auth.uid`) + evidence ref to the engagement journal (`hunt-memory/journal.jsonl`, card `firebase-realtime-database`) and engagement memory; refutations first-class — a proven-locked path saves the next session.


## Validator

> Discovery ≠ validation (`methodology/VALIDATORS.md`). The finder proposes; a clean-context validator observes this oracle on a replay. The finder never sets `confirmed` or severity.

- **Oracle (signal = real):** account A (or an unauthenticated client) reads or mutates user B's record at a Firebase REST path with only the uid/path/token changed — baseline (A reads A's own path → `200` JSON) vs one-changed-variable (B's uid/path under A's token or no token) returning B's record (NOT `null`, NOT `{"error":"Permission denied"}`), deterministic and repeatable. Include the logged-out negative control: the same `<path>.json` GET with no `auth=`.
- **Success shapes:** (1) direct cross-path read — `GET <path>.json` returns another uid's JSON body; (2) query-constraint abuse — `?orderBy=%22owner%22&equalTo=%22<B_uid>%22` (JSON-quoted, URL-encoded) returns B's record → the rule trusts the query, not `auth.uid`; (3) inherited write — `PUT` to a child authz field (`profiles/<B_uid>/role.json`) returns `200` echoing the value where a child `.write:false` should block it (parent grant overrides); (4) null-delete — `DELETE <field>.json` would return `200`/`null`, skipping a child `.validate` (reference only — never fired; recorded as a reachable-but-unfired precondition). A `null` body, a denied `/.json` root, or an `auth.uid`-keyed / `.validate` rejection is a true negative (→ blocked-by-control / refute), not a positive.
- **Benign proof (floor):** one redacted B-record (or one authorization value) as read proof; for write use a disposable test user on its OWN record, save the original value first and restore after; never fire a `DELETE` / `PUT null` (Floor §1.4); target the child path (a parent PUT replaces siblings); stop at one record — never enumerate the collection.
- **Severity:** set by the oracle from demonstrated reach via `methodology/SEVERITY-RUBRIC.md` (precondition recorded separately from impact). Anchor: High — cross-account read or write of a user object (one record); rises to Critical only when an app-trusted-role write (`role=admin`) yields a demonstrated privileged action; a null-delete is a reachable-but-unfired precondition, recorded but never banded as demonstrated. Precondition (unauth vs low-priv user; a known concrete path) recorded separately.
- **Fallback:** clean deterministic oracle for the read/query/write signals; the app-trusts-the-role privesc rung is an access-control judgment → grounded in the per-role access map + threat model (three-way verdict: role legitimately holds it · breaks a documented boundary · no one should reach it).

**Dedup:** per-input · key = each concrete DB path + broken rule (`<db>.firebaseio.com/<path>.json` route-template, one of: readable-child / query-trusting / inherited-write / null-delete) is its own fix; a single world-readable ancestor rule collapses by root cause (`methodology/FINDING-LIFECYCLE.md §4`)


## Detection
- Extract concrete path names from the app's database calls (do not infer from parent)
- Request each known child path as unauthenticated client and as low-priv test users: curl -i 'https://<db>.firebaseio.com/<known_path>.json'
- A denied /.json root does NOT rule out a readable child; a readable parent .read exposes ALL descendants even if child rule is false
- Reproduce the client's query shape when a plain GET is denied: rules may require query.orderByChild/equalTo/limit
- Test write inheritance: parent .write grant overrides child .write:false (unless a .validate rejects)
- Assess deletion from the rules only (.validate skipped on null) — never fire it


## Exploitation
- Read private child path directly after a denied root read (rules evaluated per-path)
- Query-constraint abuse: supply the required orderBy/equalTo (JSON-quoted, URL-encoded), then swap equalTo to another test user's uid or drop the limit to pull another user's record
- Inherited write: PUT to a child authorization field (e.g. profiles/<uid>/role) when parent grants owner write but relies on a child .write:false that does not actually protect it
- Deletion bypass: DELETE a field to null to evade a child .validate requiring the field; if app trusts the DB value, invariant is broken
- Auth: pass Firebase ID token as REST auth=<id_token>; Google OAuth access token as access_token= or bearer header


## Escalation
- Cross-user data read (BOLA/IDOR over NoSQL) -> capture one record as proof
- Write to authorization field (role=admin) that the application trusts for privileges -> privilege escalation
- Deletion of required fields -> integrity/DoS of records (described, never fired)


## Bypasses
- Denied parent read does not imply denied child (per-path evaluation)
- Child .write:false / .read:false cannot revoke an inherited parent grant
- Insufficient query constraint trusted by rule (orderBy/equalTo/limit) instead of auth.uid
- null-delete skips .validate


## Payloads
```
curl -i 'https://<db>.firebaseio.com/<known_path>.json'
curl -i 'https://<db>.firebaseio.com/<collection>.json?orderBy=%22owner%22&equalTo=%22<test_uid>%22'
curl -i -X PUT -H 'Content-Type: application/json' --data '"admin"' 'https://<db>.firebaseio.com/profiles/<test_uid>/role.json?auth=<test_id_token>'
curl -i -X DELETE 'https://<db>.firebaseio.com/profiles/<test_uid>/<test_field>.json?auth=<test_id_token>'
```


## Tools
- curl
- HackTricks Cloud GCP Firebase enumeration guide


## Notes
- Realtime DB rules evaluated at the requested path, not as a tree filter
- PUT to parent replaces its other children — target the child path to avoid destructive overwrite
- Save original value and restore after write tests; never fire a DELETE / PUT null (Floor §1.4); use disposable test users only
- Finding = successful read/write of another user's or an authorization value; a null-delete is a reachable-but-unfired precondition, not a finding; a null value or denied parent alone is not a finding


## Related
- web-api-pentesting.md
- HackTricks Cloud - GCP Firebase enumeration
- idor / BOLA


## Added from 3bdo-fathi archive (2026-12-15)

> Paraphrased study notes from https://3bdo-fathi.github.io (summaries of Bug Bounty Bootcamp, OWASP WSTG, HTB Academy, eCPPT and others). Leads for hypotheses, never evidence. Full source notes: skill `bb-hunt-methodology` → `references/`; mirror: `knowledge/3bdo-fathi/`.

*mobile-pentesting-guide-chapter-2*
- In APKs the google-services plugin writes firebase_database_url, google_api_key, google_app_id, project_id, google_storage_bucket into res/values/strings.xml — grep apktool output there too.
