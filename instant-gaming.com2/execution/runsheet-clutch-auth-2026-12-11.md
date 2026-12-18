# Runsheet — clutch.instant-gaming.com NET-NEW `/v1/auth/*` surface (2026-12-11)

**Provenance:** operator dirsearch 2026-12-11 (`recon/clutch-auth-surface-2026-12-11/` — raw + `SIGNAL.md`).
**Staged by:** desk workflow `wf_3e9adc30-d8e` (6 lane-stagers + adversarial rank; cards+arsenal grounded).
**Status:** ALL OPERATOR-FIRES. Nothing below has been sent to the target. These are hypotheses until the
operator fires and an independent validator observes the oracle (8-gate).

## Why this exists (the overturn)
Four prior rounds declared clutch's unauth surface "exhausted." They probed the account API at the **wrong
names** (`/v1/accounts/*`, `/v1/auth/register` → 404). This scan hit the **real** REST auth API, entirely
untested: `/v1/auth/{signup,login,recovery,refresh,logout,providers}` + `/v1/me[/settings]`.

**Master-key reframing:** the standing blocker was "every high-value lane needs an invite code/share token we
don't hold." If `POST /v1/auth/signup` is open — or an SSO path via `/v1/auth/providers` bypasses the beta
gate — the operator mints a **controlled** authenticated account **code-free**, cascading into `/v1/me`,
share-token creation, and the 4 code-gated `/v1/invitations/*` lanes.

## Floor (every request)
- **Operator fires.** Burp (or equiv) live on `127.0.0.1:8080`, proxy ON, no blind traffic.
- **Pace ≥2s** (ideally ≥4s; app `429 rate_limited` retry-after ~4s is REAL and app-level). Single-shot,
  manual, low-volume. **No brute-force / no enumeration loops / no automated abuse / no DoS.** A **sibling
  session shares the origin budget** — coordinate, never fire simultaneously.
- **Controlled accounts only** (A=`bb0dffff4f896b@euploading.com`, B=`bb7ec237c741b3@euploading.com`;
  `.mailtm-identities.json`). Read verify/OTP/reset links from **our own** inbox via `tools/mailtm.py`.
- **Stop on third-party PII after ONE redacted record.** RCE/XSS proof = benign marker only.
- Backend = **Go stdlib net/http**, strict `encoding/json` (unknown field/wrong type → 400), CF edge WAF
  (blocks literal `OR 1=1`/`-- `). Frame everything to that.

---

## ⭐ BATCH 0 — the master-key gate (fire FIRST; resolves the single biggest blocker)
Two low/zero-risk unauth requests, together they decide whether an authed account mints code-free — which
gates Lanes 1,2,5 and the cascades.

**0a · `GET /v1/auth/providers`** (zero-risk, GET-only, already 200/151B) — *the single cheapest high-value read.*
```bash
curl -sS -D - -x http://127.0.0.1:8080 -k \
  -A 'Mozilla/5.0 (X11; Linux x86_64; rv:150.0) Gecko/20100101 Firefox/150.0' \
  -H 'Accept: application/json' \
  'https://clutch.instant-gaming.com/v1/auth/providers'
```
**Oracle:** the provider set is the router. A federated IdP named (google/discord/apple/facebook/x) → arms the
SSO-bypass mint (Lane 2 / rungs R2-R6) + capture any embedded `authorize_url`/`client_id`/`redirect_uri`.
`{"providers":["password"]}` or `[]` → SSO rungs dead, fall to the local-signup gate (0b).

*(wait ≥2–4s)*

**0b · `POST /v1/auth/signup`** no invite code, controlled A — doubles as required-fields discovery + open-registration test:
```bash
curl -sS -i -x http://127.0.0.1:8080 -k \
  -X POST 'https://clutch.instant-gaming.com/v1/auth/signup' \
  -H 'Content-Type: application/json' -H 'Accept: application/json' \
  -A 'Mozilla/5.0 (X11; Linux x86_64; rv:150.0) Gecko/20100101 Firefox/150.0' \
  --data-raw '{"email":"bb0dffff4f896b@euploading.com","password":"R3con-Test-9xK!"}'
# then: python3 tools/mailtm.py --address bb0dffff4f896b@euploading.com   (own inbox; pull any verify/OTP link)
```
**Oracle:**
- **MASTER-KEY CONFIRM** — `200/201` user object, or `202` + verify mail lands in A's inbox, **no code sent** →
  a controlled authed account is mintable code-free. The whole authed surface opens.
- **REFUTE** — `400/403/422` naming a missing/invalid `code|invite|invitation_code` (go-playground/validator
  field error, or `{"error":{"code":"invitation_required"}}`), no account, no mail → signup is invite-gated
  server-side; residual stays blocked on an operator-supplied code.
- **SCHEMA** — a 422 listing *other* required fields (username/password policy) and NOT a code → one follow-up
  no-code signup with those filled, re-read for gate-vs-schema.

> If 0a/0b mint an account, everything in Lanes 1 & 2 and the cascades unlock. If both refute, the hunt
> continues on the **unauth hedge (Lane 3)** below, and the authed lanes stay code-gated.

---

## RANK #1 — Lane SIGNUP master-key  ·  ceiling: Critical (chain) / Medium (standalone gate-bypass)  ·  conf: med
Covered by **Batch 0b**. If minted, escalate:
1. Read activation link from **our own** A inbox → complete activation → one controlled session. *(ours only)*
2. `GET /v1/me` + `/v1/me/settings` with the session → capture the user-object schema (feeds IDOR map + the
   mass-assign field list). One each, paced.
3. **Mass-assign (LIKELY-DEAD — one cheap confirm, not a matrix):** re-run signup adding **one** privileged
   field at a time — `role` → `is_admin` → `verified` → `email_verified` → `beta` → `plan` → `entitlements`.
   Go strict decoder already rejected unknowns on `/invitations` (→400), so expect `400 unknown field` =
   not bound. A silent-accept → **re-GET `/v1/me` to prove it PERSISTED, not merely echoed**, before any claim.
4. Cascade (each its own hypothesis + oracle): share-token creation → share-IDOR (one redacted record, STOP) +
   `reports.reason` stored-XSS (benign DOM marker, own token); the 4 `/v1/invitations/*` lanes.
- **Adversarial kill:** closed-beta → signup most likely code-gated; mass-assign near-dead vs strict decoder.
  Even on refute the gate determination is decisive → still fires first.

## RANK #2 — Lane PROVIDERS / SSO-OAuth  ·  ceiling: Critical (code-theft / T-0014 ATO on a mint) / Info (list leak)  ·  conf: low-med
Starts with **Batch 0a**. If 0a names a federated IdP:
- **R2** SSO signup/login bypass of the beta gate → `/v1/me` returns an authed identity post-callback = master-key.
- **R3** `redirect_uri` validation / open-redirect in clutch's own OAuth start (change one var to an operator
  host; lookalike / subpath / `trusted@attacker` / backslash / IDN). Seam: the shop APK's loose
  `contains('authorize')+getHost()` check (`recon/active-recon-2026-12-10/apk-shop/decompiled/a_o_urlValidator.java`).
- **R4** account-linking / pre-ATO (register clutch with B's email before B's SSO link; email vs iss+sub trust).
- **R5** arsenal **T-0014** add-login-skips-reauth → add attacker credential with bearer alone, no current-pw =
  permanent-ATO primitive (controlled A+B; the make-primary/delete-SSO rung is **DESTRUCTIVE → reference-only, STOP**).
- **R6** `state`-param CSRF on the callback (own B only).
- **Scope guard:** test **only clutch's own callback/redirect/state handling**. IdP hosts
  (accounts.google.com, discord.com, …) and `auth.instant-gaming.com` are OUT of this single-host scope — context, never targets.
- **Adversarial kill:** the 151B body may be password-only (all SSO rungs dead); its mint-ceiling overlaps
  Lane 1 — do not double-count severity.

## RANK #3 — Lane PARAM-ENDPOINTS (the unauth HEDGE — fire in PARALLEL with Batch 0)  ·  ceiling: High (cross-user over-read) / Med  ·  conf: med
The only substantive hunting that survives a master-key failure — both sub-lanes are unauth **now**.
**First gap to close: capture the actual 400/112B and 422/197B response bodies** (dirsearch logged status+size only).

**A · `/api/games/search`** (DISTINCT `/api/` handler ≠ refuted `/v1/games/search`; test FRESH, CF-safe non-keyword oracle):
```bash
# A0 param-discovery (read the 400 body, then flip one param/shot until 400->200):
curl -isS -x http://127.0.0.1:8080 -k -A 'Mozilla/5.0' 'https://clutch.instant-gaming.com/api/games/search'
curl -isS ... 'https://clutch.instant-gaming.com/api/games/search?q=portal'      # also try query= name= term= id=
# A1 quote-parity (CF does NOT block a bare quote). {P}=live param:
#   {P}=portal (N) · {P}=portalZZZ (stable 200) · {P}=portal%27 (500/err/x-clutch-degraded flip==interp) · {P}=portal%27%27 (recovers)
# A2 LIKE-wildcard: {P}=portal%25 vs {P}=portalX  (count delta == % is a live wildcard)
# A3 ONLY if A1 fires an error: ONE bounded <=2-5s sleep OR single sentinel read, non-keyword idiom, operator-approved, STOP.
```
Oracle — CONFIRM: `portal%27`→500/DB-error/degraded-flip while `portal%27%27`+`portalZZZ` stay stable 200 same
count (re-fire 2× deterministic); or `%`/`_` count-delta. REFUTE: byte-identical to `portalX` + no `%`/`_`
delta → tokenized/parameterized like the v1 twin; write-back refuted.

**B · `/v1/notifications`** (422 unauth):
```bash
curl -isS ... 'https://clutch.instant-gaming.com/v1/notifications'                 # B0 read 422 body -> required params
curl -isS ... -X POST 'https://clutch.instant-gaming.com/v1/notifications'         # B0b 405 allow:GET==reader | POST-ok==writer
# B1 IDOR (reader): ?{ID}=<A> baseline -> swap ONLY {ID} to <B>; B's record returned unauth == over-read -> ONE redacted record, STOP
# B2 email-header-inj (writer only, OWN inboxes): email=<A>\r\nCc:<B>  -> does inbox B receive it?
```
Oracle — B1 CONFIRM: foreign `{ID}` returns B's record with no session (cross-user over-read); REFUTE: generic
not-found == object authz enforced / global feed.
- **Adversarial kill:** `/api/games/search` may front the SAME tokenized index (refutation may transfer despite
  the distinct door); `/v1/notifications` id is probably session-derived (collapses to 401) or a global feed.

## RANK #4 — Lane RECOVERY → ATO  ·  ceiling: Critical (full ATO of controlled B) / Med (enum alone)  ·  conf: low-med
**Gated on a registered controlled B (needs Batch 0 to mint first).** Highest standalone ceiling.
```bash
# baseline (B registered): POST /v1/auth/recovery {"email":"<B>"} -> save body+hdr; read reset mail at OWN inbox (tools/mailtm.py)
# enum arm (>=2s later): same, {"email":"no-such-user-7f3a2b@example.invalid"} -> diff status/Content-Length/error.code
```
Ladder: (1) token-in-body oracle; (2) user-enum delta (1 pair, no loop); (3) token structure/entropy
(uuid-version nibble / JWT / hex); (4) **Host / X-Forwarded-Host / X-Forwarded-Proto / Forwarded poisoning** of
the reset link (one header/shot; oracle = link host in OUR mail flips to the injected origin; CF may strip raw
Host → the XF-* family is the live arm); (5) token reuse / non-expiry / cross-account confirm at the
reset-redeem endpoint (harvest from the mail link + SPA bundle); (6) TAKEOVER of controlled B → login as B,
read `/v1/me`, STOP. Make-permanent rung = DESTRUCTIVE → reference-only.
- **Adversarial kill:** every rung needs registered B (same mint dependency); CF likely strips X-Forwarded-Host;
  the redeem endpoint + token param are unknown → harvest from the SPA bundle first. **Not a fire-first lane.**

## RANK #5 — Lane LOGIN / REFRESH tokens  ·  ceiling: Critical (forge/type-confusion/non-revocation on a captured token) / Low  ·  conf: low
Cheap zero-dep pieces fire now; the rest needs a controlled token (Batch 0).
```bash
# STEP 0 zero-dep schema probe: POST /v1/auth/login {}  -> 422 names real field set (email|username? password? code?)
# ARM2 zero-dep: login {unknown-controlled-addr, wrong-pw}  (baseline + mechanism recon: Set-Cookie? JWT? WWW-Authenticate?)
# ARM1 (after mint): login {B, SAME wrong-pw}  -> body delta vs ARM2 == user-enum oracle (if identical, timing via Burp, NOT a loop)
```
Then (BLOCKED on a captured controlled token): RUNG1 capture+classify token (JWT vs opaque vs session+refresh);
RUNG2 JWT forge channels (alg:none, unsigned claim tamper, RS256→HS256, kid traversal/SQLi, jwk/jku→benign OOB);
RUNG3 token-type confusion (refresh-as-access, access-as-refresh); RUNG4 **refresh rotation-without-revocation
(arsenal T-0006)** — replay OLD RT after refresh; also survive logout / password-change; RUNG5 **single**
rate-limit-key-bypass proof (`X-Forwarded-For`/dup-XFF/path-canon) — **one proof, never a spray** (Floor).
- **Adversarial kill:** nearly all severity rungs blocked on the mint AND on login issuing a JWT (opaque bearer /
  server session → forge channel N/A); limiter bypass brushes the no-brute Floor → cap at Low proof-of-weakness.

## RANK #6 — Classify the two blanket 403 families  ·  **DROP as a hunting lane** (hygiene GETs only)  ·  conf: low
Not a finding — a 2-minute noise-clear. Fire the read-only classify batch (persists to `recon/.../oracle-403class/`):
`/v1/user/me` + `/v1/user/zzzz-nope-9f3` (byte-identity → catch-all) + `/v2/user/sso/configuration` + `/api/site/error_log`,
vs the `/v1/me` 401 control.
**Decision:** `text/html` CF-block body + byte-identical + no `request_id` ⇒ **NOISE, write-back refuted-here, drop both.**
`application/json` Go envelope + varying `request_id` ⇒ app prefix guard (low prob). **Do NOT run the T-0012
verb/path/header bypass matrix** — impact-nil on the IG sibling (CF decodes `%2e`; IG-ACP header-spoof all 401);
the `*_log` family already matches the news.instant-gaming.com CF managed-rule refutation.
**Deferred (post-mint only):** re-fire `/v2/user/{sso/configuration,csrf,device/register,auth/intercom/token}`
AUTHENTICATED — 200+data ⇒ a real authed namespace (then IDOR across A/B, one record, STOP); still 403 ⇒ dead.

---

## Coverage gaps → next recon pass (desk/collection, operator-fired)
- **Mine the clutch SPA JS bundle + lazy chunks** — the #1 gap. Holds: the reset-confirm/redeem route + token
  param (Lane 4), the OAuth start/callback + `client_id`/`redirect_uri` (Lane 2), the authed share-token-CREATION
  route, the authed `/v1/invitations/*` verbs. Grep: `recovery|reset|confirm|token`, `/v1/`, `client_id`,
  `redirect_uri`, `state`, `wss://`.
- **Clean (non-double-slash) enum of `/api/v1/*`** — a distinct tree seen only through 307 normalization; never mapped.
- **Verb grammar (Go ServeMux 405+Allow):** OPTIONS/HEAD/PUT/PATCH/DELETE on `/v1/me`, `/v1/me/settings`,
  `/v1/notifications`, `/api/games/search`, each `/v1/auth/*` → readers vs hidden mutators (feeds T-0014 add-login hunt).
- **WebSocket:** `/v1/notifications` may be WS-backed — check bundle for `wss://`, try `Upgrade` on it.
- **Rate-limiter KEY dimension** (IP vs token vs global vs path) — needed to set safe pacing + bound the Lane-5 single bypass proof.
