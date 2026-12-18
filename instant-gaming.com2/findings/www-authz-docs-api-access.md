# STAGED LADDER — www /en/docs/api/ role-gated API documentation (docs-api-access)

> **This is a STAGING artifact for the operator to fire. Nothing here is a finding.**
> No request below has been sent. No severity is asserted. Disposition is decided by an
> independent validator after the operator fires. Read-only GETs only; one request per account.

- **Class:** access-control / BAC (role-gated doc route) + recon disclosure
- **Card:** `methodology/cards/vuln/idor.md` (+ `403-and-401-bypasses.md` for on-block)
- **Endpoint:** `GET https://www.instant-gaming.com/en/docs/api/`
- **Owner key:** no object id — the access dimension is **role** (partner vs customer vs anon) on the
  path segment `docs/api`. Partner-docs namespace sibling `/en/docs/banners/` is linked from the
  partnership "Integrations" tab; `/en/docs/bugbounty/` is a truly-public 200 doc.
- **CSRF/usid:** GET only — `usid` is required for POST `process=<verb>` dispatch, **not** for doc GETs.
  Cross-account firing needs only each account's own session cookie. No CSRF token blocks this.

## Evidence (on disk — real request shapes, not invented)
- `recon/authed-crawl-2026-12-15/out-20261215T142630Z/endpoints.tsv:71` →
  `GET www.instant-gaming.com /en/docs/api/ 404 text/html 2 in` (2-byte dynamic body).
  Account identity of that crawl = **A** (uid 33296479), proven by the `uid=33296479` tk-tracking
  beacons in the same crawl's `requests.tsv:7-39`.
- `recon/authed-crawl-2026-12-15/out-20261215T142630Z/requests.tsv:505,573` — A hit `/en/docs/api/`
  twice (2026-12-15 18:09:52Z, 18:22:16Z), both **404**.
- `recon/authed-crawl-2026-12-15/out-20261215T142630Z/resp-headers.tsv:63` — response is
  `no-store,no-cache` DYNAMIC, CF, SAMEORIGIN, nosniff (app-generated 404, not a static page).
- `recon/deep-recon-2026-12-12/round2/live/healthcheck-robots.txt:67-69` — robots disallows
  `/*/docs/api`, `/*/docs/guidelines`, `/*/docs/banners` → the route is **real** and deliberately
  de-indexed (A's 404 is a role-gated hide, not a non-existent path).
- `recon/authed-crawl-2026-12-15/out-20261215T144634Z-b/bodies/html/..._partnership_.e8e6de0a7ed5.html:4893`
  — partner page (account B) links `https://www.instant-gaming.com/en/docs/banners/`; has an
  "Integrations" tab (lines 4148-4151) → partners are the audience for the `/en/docs/*` partner docs.
- `recon/api-recon-2026-12-16/MANIFEST.md` — the `api.instant-gaming.com` `/api/*` route grammar is
  currently "unrecoverable from any on-disk artifact"; a partner API-docs page is the one plausible
  on-surface disclosure of that grammar (recon bridge to the parked api. lane).

## Net-new determination
NET-NEW vs the refuted set. Distinct route `/en/docs/api/`; NOT my-orders IDOR, support IDOR,
CSRF(usid), wishlist sort (all refuted), NOT blog-comment (closed), NOT payment lane (parked), NOT
switchPartner&userId BOLA (B-gated). A's crawl 404 was a bare probe — never escalated with the partner
role (B) or contrasted against a fresh customer (D) / anon. No journal entry fires this route.

## Honest ceiling (prior, not a finding)
- Most likely outcome: **B(partner)=200, A/D/anon=404** → proper RBAC, **NO finding**; value is pure
  recon (partner API route grammar → feeds the parked api. lane). Treat as recon win, not a vuln.
- Finding only if a **non-partner** identity (A/D customer, or anon) gets **200** with the same docs
  content → BAC: Info/Low if it only names routes; up to Medium **only if** the page itself discloses
  live secrets / tokens / an auth-bypass flow (assess on observed content, do not assume).

---

## Rung 1 — confirm the route exists and B (partner) is authorized  [baseline]
Establishes the authorized baseline + captures the partner API route grammar (recon).

```http
GET /en/docs/api/ HTTP/2
Host: www.instant-gaming.com
User-Agent: Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0 Safari/537.36
Accept: text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8
Accept-Language: en-US,en;q=0.9
Referer: https://www.instant-gaming.com/en/partnership/
Cookie: {{B_COOKIE}}
```
- Fire as (equivalent in-page): `fetch("https://www.instant-gaming.com/en/docs/api/",{credentials:"include"})` in a tab logged in as **B (ladnnin, uid 29394237, partner)**.
- **Oracle:** HTTP **200** with a substantive HTML doc body (not the 2-byte 404). Confirms the route is
  real and partner-gated, and yields the API route grammar.
- **Stop/floor:** read-only, ONE GET. Capture the response body ONCE to `evidence/`. Record route/param
  names for recon. These are IG's own API docs (not user PII) — capture structure, do not harvest at
  volume, do not act on any credential/token the page may contain (redact + stop; see Rung 4 guard).
- If B also gets **404** → route is not partner-gated-visible to B either; whole lead collapses to the
  on-block path below (wrong path segment / staff-only).

## Rung 2 — BAC test: can a plain customer read partner-only API docs?  [the finding question]
Single changed variable vs Rung 1: the **identity** (partner → customer). Path/headers identical.

Fire A (re-confirm the crawl 404 under escalation) AND D (net-new fresh customer). One GET each.

```http
# 2a — as A (gamer-e92adsdef4, uid 33296479, customer w/ SSO + orders)
GET /en/docs/api/ HTTP/2
Host: www.instant-gaming.com
User-Agent: Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0 Safari/537.36
Accept: text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8
Accept-Language: en-US,en;q=0.9
Cookie: {{A_COOKIE}}
```
```http
# 2b — as D (gamer-26e8c53, uid 33301295, fresh throwaway customer)
GET /en/docs/api/ HTTP/2
Host: www.instant-gaming.com
User-Agent: Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0 Safari/537.36
Accept: text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8
Accept-Language: en-US,en;q=0.9
Cookie: {{D_COOKIE}}
```
- **Oracle:**
  - A/D → **404** (matching A's crawl) or **403**/redirect-to-partnership = RBAC enforced → **BAC
    REFUTED**, lane closes to recon-only.
  - A/D → **200** with the same docs content Rung 1 returned = **BAC CONFIRMED** (customer reads
    partner-only API docs). This is the finding; stop climbing and hand to validator.
- **Stop/floor:** ONE GET per account. The oracle is the status + whether the partner doc body renders.
  Do NOT loop or vary the path. If 2a/2b disagree (one 200 one 404), capture both and stop — that is
  the full result.

## Rung 3 — anon boundary: is it gated at all, or just de-indexed-but-public?
Only run if Rung 2 returned 200 for a customer, to pin whether the "gate" is login or nothing.
Single variable vs Rung 2: drop the cookie.

```http
GET /en/docs/api/ HTTP/2
Host: www.instant-gaming.com
User-Agent: Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0 Safari/537.36
Accept: text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8
Accept-Language: en-US,en;q=0.9
```
- Fire logged-out (built-in isolated pane / no cookies), `credentials:"omit"`.
- **Oracle:** 200 = route is fully public (de-indexed only → Info-level disclosure, not an access-control
  break); 404/403 = login-gated (confirms the Rung-2 200 was a real customer-vs-partner BAC).
- **Stop/floor:** ONE GET, no cookies, no path variation.

## Rung 4 — content-impact grading (NON-destructive, read-only, guarded)
Only if a non-partner identity got 200 (Rung 2/3). Grade what the disclosure actually contains to set
the ceiling honestly — do NOT escalate by using anything found.
- Read the already-captured body (from Rung 1/2) for: documented `process=` verbs / routes / params
  (recon grammar), api. route grammar, and any **live secret / API key / token / signed example**.
- **Oracle / ceiling:** route-grammar only → Info/Low. A live reusable secret/token visible to a
  non-partner → Medium (document existence + that it is reachable by the wrong role).
- **Stop/floor — HARD:** if the page contains a credential/token, record ONE redacted existence proof
  and STOP. Never authenticate with it, never call api. with it, never exfiltrate it, no second record.
  This is the no-exfil / one-redacted-record floor.

## Cleanup
None required — every rung is a read-only GET that creates no server-side object/state. No artifact to
remove. (Avatar/support-attachment style cleanup N/A here.)

## On block
- **Likely control:** server-side role check returning a uniform 2-byte 404 to non-partners (existence
  hide), OR the real partner-docs path differs (e.g. staff-only `/en/docs/api` served only inside the
  partner SPA shell / behind the `partner-app` component).
- **Next single-variable experiment (from the 403/401-bypasses + idor cards), one at a time:**
  1. trailing-slash / case variants observed in robots are `/*/docs/api` (no slash) — try
     `GET /en/docs/api` (no trailing slash) as B, in case the trailing-slash route is the de-indexed one.
  2. locale swap — `GET /fr/docs/api/` as B (robots disallow is `/*/docs/api`, locale-agnostic).
  3. If B gets 404 everywhere but the partnership SPA references an in-app docs fetch, mine
     `..._en-partnership.716900d18aad.js` for the real XHR path to the docs content (route-grammar is
     the goal) rather than guessing further paths.
- Do NOT brute-force the `/en/docs/<slug>/` namespace — known real slugs are only
  `api`, `guidelines`, `banners` (robots) + `bugbounty` (public). Test those, stop.
