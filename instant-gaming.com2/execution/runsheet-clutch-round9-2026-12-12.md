# Runsheet — clutch ROUND-9 (verified · de-duplicated · EV-ranked)

**Target:** clutch.instant-gaming.com (single in-scope host; gaming-cdn.com only where marked HOLD)
**Built:** 2026-12-12 by the orchestrator. **SUPERSEDES** `runsheet-clutch-round7-netnew-2026-12-11.md`
(its ★ Lane A is refuted on disk; Lanes C/D/E were only partly covered — residue folded into Batch 3 below).
**Source:** desk-only sweep `wf_90c282bd-e6e` (5 lenses → 53 hypotheses → 22 kept / 32 killed; zero target traffic,
audited: 14 agent transcripts, 0 network-capable tool calls). **Every load-bearing claim below was re-verified by the
orchestrator against raw on-disk evidence** (paths cited inline). Full per-row probes:
`recon/clutch-round8-2026-12-12/desk-sweep-wf_90c282bd-e6e.json` → `synth.ranked_kept`.

**STATUS: STAGED — BLOCKED-BY-CONTROL. Fire NOTHING on clutch until IG replies / allowlists**
(request draft: `execution/ig-support-request-clutch-2026-12-12.md`).
**Latest check:** 2026-12-12T15:32:50Z — operator "ok go" → 3g-01 `POST /v1/invitations/download {}` → still CF `403`
(cf-ray `a68dc8b8ec0757f8-MRS`); stopped after 1 request (`recon/clutch-round9-2026-12-12/RESULTS.md`). Block ≈20.7 h.

---

## 0 · Access, tooling, pacing (read first)

- **Block:** Cloudflare `403 "Sorry, you have been blocked"` on **clutch.instant-gaming.com ONLY** — www returned `200`
  from origin from the same proxied source at 13:33Z 2026-12-12 (cf-ray `a68d19c558c6e242-MRS`,
  `recon/giveaway-christmas-2026-12-12/live1.hdr`), 8 min after clutch's `403` (`a68d0da38997e22c-MRS`). Active since
  ~2026-12-11 18:53 UTC; survived an egress-IP change ⇒ **host-scoped, source-keyed rule** (likely deliberate).
  **Never bypass it** (no UA / TLS / JA3 / client-stack switch / IP rotation to slip past it — Floor-barred).
- **Resume trigger:** IG reply. Then Batch 1 **P0 doubles as the liveness probe** — if it is the CF page, STOP.
- **Proxy:** Burp on `127.0.0.1:8080` this session (Open Suite was down). Re-confirm per session:
  `ss -ltnp | grep 8080` + `curl -x http://127.0.0.1:8080 -sS http://burp/` (local page, never leaves the box).
- **Template:** `curl -x http://127.0.0.1:8080 -k -sS --max-time 20 -D <f>.hdr -o <f>.body -w "HTTP %{http_code} %{size_download}B\n" '<url>'`
  — default client, no UA/header games.
- **Pacing:** ≥4 s between requests, batches ≤4, **stop on the first `429 rate_limited`** (retry-after ≈4 s, app-level)
  **or any Cloudflare HTML 403**. Sibling sessions share the origin budget — never fire concurrently.
- **Persist** every probe raw (`.hdr` + `.body` + UTC ts) under `recon/clutch-round9-<date>/fire/`.

## 0.1 · Oracle + fingerprint corrections (apply to ALL older clutch runsheets)

| Signal | Actual shape (verified) |
|---|---|
| Generic route-miss | `404`, **100 B** JSON `{"error":{"code":"not_found","message":"Route not found.","request_id":<24hex>}}` (`fire/oauth-exchange/_v1_auth_passkey_register.body`). The **19 B text 404 exists ONLY under `/pages/assets/`** (static FileServer). |
| Wrong method | `405`, 134 B JSON `method_not_allowed` + app-generated `Allow:` that **omits HEAD** (on disk: `POST`×9, `GET`×3, `GET, PATCH`×1 = `/v1/me`). Read Allow literally. |
| Typed resource 404s | distinct from route-miss: `game_not_found` 104 B, `share_not_found`, `unknown_channel` 113 B. |
| Unknown JSON field | `400`, **136 B** `invalid_json` "Request body is not valid JSON for this endpoint." — **never names the field**. |
| Fingerprint | Go `net/http` CONFIRMED (dirList + FileServer). **"Go 1.22 ServeMux" is UNSUPPORTED** — stock ServeMux puts HEAD in Allow and answers 405 in plain text; target does neither ⇒ custom dispatcher, Go version unknown. |

**Coverage-ledger rule (saves origin budget):** before staging ANY path, run
`grep -n -x -F '<path>' /home/turb0/apiroutes.txt`. Listed **and** absent from
`recon/clutch-auth-surface-2026-12-11/dirsearch-GET-root-apiroutes.txt` ⇒ route-miss for **every** method (POST-only
routes appear in that GET scan as 405; the scan reached wordlist line ≥363,663/364,056 with 0×429 and 0 CF blocks —
all 370 403s are the `/v[12]/user*` + `*_log` zone rules). Paths NOT in the wordlist were never requested — check
`recon/clutch-*` fire dirs before assuming coverage.

---

## Batch 1 — FIRST FIRE · `channel` SQLi, keyword-free concatenation identity (rank 1) · creds-free

**Why first:** the last BLOCKED-not-refuted lane. Verified binary oracle on disk (`recon/clutch-invite-2026-12-10/fire5/`):
`beta`/`dev` → `200 140B {"channel":"stable",…}` (alias-resolved); `canary`/`internal`/`nightly` → `404 113B
unknown_channel` — a **lookup** 404, not a validator 422 (contrast `platform`) ⇒ the value reaches a map or a query.
No SQL keywords anywhere ⇒ clears the CF keyword WAF that confounded round 2. **Prior ≈3%** (a Go map/switch is likelier);
**ceiling Critical** (the DB holds accounts, invite codes, store-backed tokens).

| # | Request (`GET /v1/updates/check?version=1.0.0&platform=windows&channel=…`) | Expect / meaning |
|---|---|---|
| P0 | `channel=stable` | `200 140B {"channel":"stable",…}` **+ `x-railway-request-id`** = access restored + baseline. CF 403 → **STOP**. |
| P1 | `channel=canary` | `404 113B unknown_channel` (negative control) |
| P2 | `channel=sta%27%0A%27ble` | adjacent-literal concat (PostgreSQL needs the newline; MySQL accepts it) |
| P3 | `channel=sta%27%7C%7C%27ble` | `\|\|` concat (PostgreSQL / SQLite) |
| P4 | `channel=stable%27` — **only if P2 and P3 are both 404** | quote parity |
| P5 | `channel=stable%00` — **OPTIONAL** (may 5xx once; skip if zero-5xx wanted) | DB-reach discriminator |

**Oracle.** CONFIRMED = P2 **or** P3 → `200` echoing `"channel":"stable"` while P1 is `404` ⇒ server-side string
concatenation. Corroboration: P4 → 5xx / non-envelope. REFUTED = P2, P3, P4 byte-identical `404 113B unknown_channel`, or
`422 validation_failed` naming `channel`. P5: `404 unknown_channel` ⇒ Go-side map/switch (lane closed for good);
5xx ⇒ value is bound into PostgreSQL (PG rejects NUL in text, SQLSTATE 22021).
**On confirm:** ONE benign scalar boolean to fingerprint the DBMS for severity — PG:
`channel=sta'||left('ble',3*(length(version())>0)::int)||'` → 200 = true / 404 = false — then **STOP** and hand the
replay to an independent validator. Never read users / invitations / token tables (third-party data).
**Floor:** GET only, ≤6 requests, ≥4 s, no time-based / stacked / OR / `--` / UNION.

## Batch 2 — strict-decoder struct-field census (rank 2) · creds-free · operator mail.tm mailbox A

**Why:** `DisallowUnknownFields` turns the decoder into a **field-existence oracle** (unknown key → 400 136 B; known key
passes decode → hits the gate). Privileged / alternate-branch fields were **never sent** (verified: they appear only in
staged runsheets, never in a fired body or the journal). On-disk order = decode → validate → gate
(`gate-bypass/su-code` 400, `0b-signup` 422, `0bc-signup-complete` 403). Gate-rejected signups persist nothing (proven).

| # | Request | Expect |
|---|---|---|
| B1 | `POST /v1/auth/signup` `{"email":"<mailtm-A>","password":"<pw>","display_name":"bbA","device":{"app_version":"1.0.0","arch":"x64","installation_id":"<uuid4>","name":"bb-a","platform":"windows"}}` | `403 169B invitation_required` |
| S1–S6 | B1 + ONE key each: `"is_admin":true` · `"role":"admin"` · `"beta":true` · `"email_verified":true` · `"invited_by":"x"` · `"referral_code":"x"` | 400 136B = field absent; baseline/422 = field exists |
| B2 | `POST /v1/auth/login` `{"email":"<mailtm-A>","password":"<pw>","device":{…same…}}` | `401 125B invalid_credentials` |
| L1–L6 | B2 + ONE key each: `"code":"000000"` · `"otp":"000000"` · `"mfa_code":"000000"` · `"remember_me":true` · `"id_token":"x"` · `"device_token":"x"` | same oracle; maps the hidden 2FA/OAuth/device branch |
| O1 | `PATCH /v1/me` **no Authorization**, `{"zz_census":1}` | `401 115B` = auth runs first (close) · `400 136B` = decode-before-auth → re-run S1–S6 on unauth `PATCH /v1/me` |

**Lead:** a signup key moves `403` → `201/200` or to a different gate code (gate bypass via a bound field); a login key
yields `422`/2xx exposing an MFA/OAuth/device branch. **Trap:** a KNOWN field with the wrong JSON type also returns 400 —
use natural types (bool for `is_*`/`*_verified`/`beta`, string otherwise). Re-fire any flip once (determinism).
**Escalate:** field exists → ONE value-variation shot (e.g. `beta:true`); on `201` STOP at the controlled mint → validator.
**Floor:** 15 requests, ≥4 s, operator-owned mailbox only, same credentials every shot.

## Batch 3 — closures + never-requested census (low prior, mostly Info) · creds-free

- **3a Lane-A closure (1 req):** `POST /api/games/search` body `{}` → expect `405 134B` + `Allow: GET` ⇒ `/api` shares the
  `/v1` dispatcher's 405 semantics ⇒ the dirsearch route-miss of `/api/{me,auth/signup,…}` is conclusive.
  Anything else (404 on a known GET route's wrong method) → **re-open Lane A**.
- **3b Allow census (rank 5):** `OPTIONS /v1/me/settings` · `OPTIONS /v1/notifications` · `OPTIONS /v1/updates/releases`.
  Lead = any write verb (a write twin on the bearer-less, installation_id-keyed `/v1/notifications` matters most).
  Do NOT re-fire already-mapped routes (`/v1/me`=GET,PATCH; shares GET/POST; invitations POST; auth/* POST; providers GET).
- **3c Well-known (rank 8, never requested):** `GET /.well-known/apple-app-site-association` · `/apple-app-site-association` ·
  `/.well-known/assetlinks.json` · `/.well-known/webauthn` · `/.well-known/passkey-endpoints`. Hit = 200 JSON ≠ 100 B
  route-miss (TeamID.bundleID / package + cert sha256 / related RP origins / passkey enrol URLs).
- **3d Legacy + installer-delivery (rank 6):** `GET /admin/releases` · `/files/zz0` · `/download` · `/download/verify` ·
  `/covers/t_thumb/zz0.jpg` · `/auth/health` · `/v1/invitations/zz0` · `/v1/invitations/zz0/download` · `/v1/downloads/zz0` ·
  `/v1/updates/releases/zz0`. EXISTS = anything ≠ route-miss (401/403 naming a secret header, 405+Allow, typed 4xx such as
  `invitation_not_found`/`release_not_found`, a 3xx Location → record the storage host, **never follow binaries**).
  Judge `.jpg/.txt` by BODY (they carry a long public Cache-Control even on route-miss).
- **3e Never-requested ops / alt-version:** `GET /version.json` · `/build.json` · `/buildinfo` · `/config` · `/sitemap.xml` ·
  `/ws` · `/v1/notifications/stream` · `/v2/games/1` · `/v0/me` · `/v1.1/me`.
- **3f Trace-ID adoption (Low):** `GET /v1/auth/providers` with `X-Request-Id: bbcanary0001` → echoed into
  `request_id`/`x-request-id` = staff trace tooling trusts client IDs (log forging).
- **3g `POST /v1/invitations/download` validator census (Info, 4 req):** bodies `{}` · `{"code":""}` · `{"code":"A"}` ·
  `{"code":"<41×A>"}` → does a server-side `required` / length / format rule answer (`422` naming `code` with a rule
  message = **code-format leak**), or does everything fall through to `403 127B invitation_invalid`?
  *Fired history (all on disk, all invalid codes):* `{"code":"IGQZ9"}`→`403 invitation_invalid` (fire1/b5) ·
  overbind `{code,url,platform,channel}`→`400 invalid_json` (rehunt D3) · `code` as array/number/object→`400` (D6) ·
  `OPTIONS`→`405 Allow: POST` (D5). Empty/absent/null code was only ever tested on `/check` (always `200 valid:false`).
  *Client gives no format rule:* `/invite` input is `maxlength="40" required`, no `pattern`/placeholder; `invite.js` POSTs
  the raw value, follows any `^https://` `data.url`. **Rate-limit-key bypass (XFF) on /check+/download is deprioritized:**
  the ≤40-char UI suggests long codes, so even a bypass is low-impact — fire it only if 3g reveals a short format, as ONE
  known-invalid code, ≤20 requests, never guessing codes.

**Floor:** GET/OPTIONS only (+ one empty-body POST in 3a); ≥4 s; batches ≤4; stop on 429 / CF page.

## Batch 4 — change-watch (rank 7) · after access is restored · ≤1×/day, ≤3 req

`GET /v1/updates/releases` · `GET /v1/updates/check?version=0.0.1&platform=windows&channel=stable` ·
`GET /v1/notifications?app_version=0.0.1&installation_id=<ONE fixed self-generated UUIDv4>`.
Diff vs baselines: `recon/clutch-rehunt-2026-12-10/B/B3_releases.body` (`{"releases":[]}`),
`recon/clutch-invite-2026-12-10/fire4/uv_001.body`, `recon/clutch-auth-surface-2026-12-11/fire/L3-notif-valid.body`.
Hit = `releases[]` non-empty / `update_available:true` / new `url|download_url|sha256|signature` keys / a broadcast
notice ⇒ installer host + filename **code-free**. Record whether a signature/hash field exists (absence supports CWE-494).

## HOLD — gaming-cdn.com updater manifests (rank 9) — only after IG confirms gaming-cdn scope in the ticket

P0 liveness on one known gaming-cdn asset (CF page → STOP) · absent baseline `GET /clutch/zz0-absent.yml` · then ≤6:
`/clutch/RELEASES` · `/clutch/releases.win.json` · `/clutch/latest.yml` · `/clutch/Clutch.appinstaller` · `/clutch/latest.json` ·
`HEAD /clutch/Clutch-win-Setup.exe`. Hit = differs from baseline AND parses as a feed (Squirrel RELEASES line, Velopack
`Assets[]`, electron-builder YAML, AppInstaller XML `Uri=`, Tauri JSON). ≤8 req, ≥3 s, HEAD for binaries, no recursion,
**no Host/edge tricks to reach clutch (domain fronting = barred)**. Archive the ticket ID before any submission.

---

## AUTHED-READY ladders (ranks 10–22) — fire only once a LEGITIMATELY issued credential exists

| Rank | Lane | Needs | Honest ceiling |
|---|---|---|---|
| 16 | Valid-code `/v1/invitations/check` over-fetch + email-binding — **the first 1-request fire when a code arrives** — then `POST /v1/invitations/download {code}`: record the `{url}` host (gaming-cdn? bucket? Railway?), presigned vs static, expiry, whether it is bound to the code or reusable by anyone, any extra fields (version / sha256 / signature / email / inviter), and whether an email-bound code downloads without proof of that email. Downloading the installer with a legit code is normal use; client-side findings need desktop-scope confirmation (rank 18). | invite code | Low–Med (High if the URL/response over-discloses infra or PII) |
| 11 | Discord OAuth exchange: state/PKCE binding, account-link CSRF, does Discord signup skip `invitation_required` (T-0011 flow asymmetry) | code (→ app) + operator Discord accts | High–Crit (link/ATO); Med (gate bypass) |
| 14 | Passkey enrolment without step-up (T-0014) / WebAuthn ceremony not bound to initiator (T-0013) | minted A+B + app routes | Crit (P2) |
| 15 | Recovery-token lifecycle (single-use, survives regen / pw change, structure) | A+B | High |
| 10 | Opaque-token lifecycle (T-0006): refresh/access confusion, rotation w/o revocation, survival after logout / pw change | minted acct | Med (High chained) |
| 12 | Share token entropy + unauth share-object over-fetch + revocation | own share token | High if predictable |
| 13 | Share report `reason` → stored/blind injection in the moderation consumer | own token + program OK on blind XSS vs staff tooling | High |
| 20 | Pre-ATO: unverified local signup merged by a later Discord login (same email) | code + Discord | High (precondition recorded separately) |
| 17 | `PATCH /v1/me` privileged mass-assign + email change without re-auth | minted | Low → Med–High |
| 19 | Device/session IDOR (path id without owner predicate) | A+B + app routes | Med |
| 22 | `/v1/notifications` cross-installation read (installation_id as bearer-less capability) | A+B | Med |
| 21 | Single-use invite double-redeem race (2-request) | >1 code or single-use confirmed | Low–Med |
| 18 | Desktop client: `clutch://` arg injection / openExternal / renderer XSS / updater signature | installer **+ WRITTEN desktop-scope confirmation** — the IG VDP scope lists apex/subdomains/public APIs/**mobile** apps; the desktop client is NOT listed | Crit if in scope |

Also staged from the completeness critic: account-enumeration ordering (signup without a code using a REGISTERED
email → `email_taken` before the gate = unauth enumeration oracle, Low; needs one controlled registered account) and
share `events` view-count inflation (needs an own token, a handful of requests, Low).

---

## KILLED — verified on disk (do NOT re-stage)

- **Round-7 Lane A `/api/*` twin** (M-0002 / T-0010 / M-0003): the round-5 dirsearch GET requested
  `/api/me` (wl 336), `/api/v1/me` (3047), `/api/auth/signup` (61315), `/api/auth/providers` (1978),
  `/api/notifications` (2291), `/api/updates/check` (1212), `/api/shares` (116630) → **all route-miss**, while POST-only
  `/v1/auth/{login,refresh,logout}` showed as `405 134B` in the same scan; `/api/games/search` is the same app (same error
  envelope, same request_id format, same worker `cdg1.e9jw`). Residual: closure probe 3a.
- **Round-7 Lane C (partial):** `/metrics` `/health` `/version` `/status` `/robots.txt` route-miss (active-recon api-probe);
  `/healthz` `/readyz` `/livez` `/ping` `/.env` fired in round 2 (`recon/clutch-rehunt-2026-12-10/A,B`). Residue → 3e.
- **Lane D:** `/v1/{ws,realtime,stream,subscribe,events}` route-miss (dirsearch). Residue (`/ws`, `/v1/notifications/stream`) → 3e.
- **Lane E:** `/v2/me`, `/v2/` route-miss; `/v[12]/user/*` are CF zone rules, not routes. Residue → 3e.
- **Lane F:** conditional on a softer `/api` twin — none exists.
- **Edge/cache class:** Web Cache Deception on `/v1/me` (Bearer-only, no ambient credentials); X-Forwarded-Host cache
  poisoning (all API JSON is `cf-cache-status: DYNAMIC`); CF↔Railway desync / CONNECT / bare-LF smuggling (CF re-frames;
  shared edge = third-party tenants); Railway Host-routing confusion (out of scope); T-0009 decode-mismatch (no route
  behind the 403s; refuted on this zone).
- **Go-stdlib class:** HEAD-skips-auth (HEAD dispatches into the same GET chain, rehunt D5); trailing-slash twins and
  `%2F` wildcard confusion (exact routing, custom dispatcher); Content-Type parser fallback (Batch D: 415).
- **Installer-acquisition OSINT — CLOSED 2026-12-12 (zero IG traffic; `recon/clutch-round8-2026-12-12/osint/`):**
  Wayback **0 captures** of clutch, 0 under `gaming-cdn.com/{clutch,download(s),releases,update(s),files,app*}` and
  `www.instant-gaming.com/{clutch,en/clutch}`; CommonCrawl "No Captures" for clutch in Jun/Jul/Aug/Oct/Nov-2026 crawls
  (Sep = 504, unreached); CT complete (certspotter IG 116 issuances, gaming-cdn 30) — wildcard certs, no net-new host;
  crt.sh unavailable (404). Remaining optional: rank 3 (VirusTotal / Hybrid-Analysis / urlscan / ANY.RUN corpora,
  Discord App Directory) = needs the operator's own API keys; zero IG traffic.

## Floor (every batch)

Controlled accounts only (A+B operator-owned) · STOP on third-party PII after ONE redacted record · STOP the moment an
oracle fires and hand to an independent validator · no destructive actions, no DoS, no brute force, no bot evasion ·
proxy always on · persist raw as you go · write the disposition back (journal + memory + arsenal `## Live results`).
