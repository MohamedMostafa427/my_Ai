# Recon — clutch.instant-gaming.com/invite (2026-12-10)

Operator directive: `HUNT ON https://clutch.instant-gaming.com/invite`.
Method: 2 read-only recon GETs (operator-directed, bounded recon exception) — the page + its own
referenced JS asset. ZERO active/attack requests fired. Raw in `raw/`.

## What `/invite` is
Server-rendered **Clutch closed-beta invitation gate**. `GET /invite` → 200 HTML
(`raw/invite_GET.{hdr,body}`). Title "You are invited to the Clutch closed beta". A single
code-check form (`<input id=code maxlength=40>` — client-side limit only) + a hidden
"Download Clutch for Windows" button revealed on a valid code. Flow text: "Install Clutch,
then create your account **in the app** with this invitation code."

State strings (data-attrs on `#invite`):
- valid   → "This invitation is valid."
- invalid → "This invitation is not valid."
- bound   → "It is reserved for a specific email address."
- error   → "Try again in a few minutes."  ← implies a rate-limit / lockout control

## API contract (from `raw/invite.js` — the deferred client logic)
All calls: `fetch(path, {method:'POST', headers:{'Content-Type':'application/json'},
body: JSON.stringify(body), credentials:'omit', referrerPolicy:'no-referrer'})` → **unauthenticated**.

1. **`POST /v1/invitations/check`**  body `{ "code": <input> }`
   - `!res.ok`        → error state (rate-limit/5xx)
   - `data.valid===false` → invalid
   - `data.email_bound`   → appends "reserved for a specific email address"
   - Response JSON observed fields (client-read): `valid` (bool), `email_bound` (bool).
     **Client ignores any other fields → check raw wire for over-fetch (email/inviter/expiry).**
2. **`POST /v1/invitations/download`**  body `{ "code": <input> }`
   - Response `{ "url": <string> }`; client runs `location.assign(url)` iff `/^https:\/\//`.
   - = installer URL minted from a code. **Does /download re-check validity, or trust the
     client to only call it post-/check? (client-side-only gate → T-0011).**

- Code prefill: `location.hash` → `#<code>` auto-fills input (then `history.replaceState` clears it). No auto-submit.
- CSP on page: `default-src 'none'; script-src 'self'; connect-src 'self'; form-action 'none'; frame-ancestors 'none'; base-uri 'none'` → validator API is same-origin (clutch); very tight.

## Stack / fingerprint (clutch)
- **JVM backend**: `x-hikari-trace: cdg1.<rand>` (HikariCP JDBC pool → **SQL DB behind it**). Rotates per request.
- **Railway PaaS** (`x-railway-request-id`, `x-railway-edge: cdg1` = Paris), CF-fronted. `x-request-id` (24-hex).
- Uniform JSON 404 `{"error":{"code":"not_found","message":"Route not found.","request_id":...}}`.
- `/status` lists components: **accounts · api · sharing · updates · game_database** → a `/v1/accounts/*`,
  `/v1/sharing/*`, `/v1/updates/*`, `/v1/game_database/*` surface almost certainly exists (unmapped).
- Separate codebase from PHP www/news estate → sibling's "IDOR/XSS/mass-assign all defended" does NOT transfer here.
- `__cf_bm` cookie scoped `Domain=instant-gaming.com` (CF bot-mgmt, whole-domain). Not a finding alone.

## Top staged lanes (→ execution/runsheet-clutch-invite-2026-12-10.md; OPERATOR-FIRES)
1. **SQLi on `code` via the `valid` boolean oracle** (JVM/JDBC; T-0004/T-0008). Highest ceiling. Boolean-blind confirm, stop at proof, NO PII dump.
2. **Download-gate bypass / client-side-only beta gate + installer-URL disclosure** (T-0011). Does /download mint a URL without a valid code? Does the URL leak infra (bucket/signed/internal host)?
3. **Invite-code enumeration weakness** — unauth secret-code validator: characterize entropy + rate-limit with MINIMAL volume (no brute-force — Floor). valid/invalid distinguishable? rate-limit per-IP/bypassable? timing?
4. **Email-binding bypass → invite hijack** + map `/v1/accounts/*` register (where bound-email is actually enforced; T-0010 validate-twin / M-0007 async-create).
5. **check/download twin authz asymmetry (T-0010), malformed-body stack-trace infra disclosure (H9), `/v1/*` route grammar enumeration (M-0002).**

Floor: operator fires every active request; manual/low-vol/surgical; no brute-force/DoS; one redacted record then stop; benign markers; controlled accts A/B only.
