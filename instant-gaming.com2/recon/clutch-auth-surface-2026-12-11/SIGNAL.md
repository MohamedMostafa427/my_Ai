# clutch.instant-gaming.com — dirsearch auth-surface pass (2026-12-11)

**Pass type:** operator-run dirsearch (2 scans), recon exception. Raw outputs persisted:
- `dirsearch-GET-root-apiroutes.txt` (124 KB, GET `/`, wordlist `apiroutes.txt` ~364k, **49%→full saved**)
- `dirsearch-POST-v1auth.txt` (POST `/v1/auth/`, wordlist `dir.txt`)

Operator's own copies: `~/reports/https_clutch.instant-gaming.com/_26-12-11_16-14-37.txt`,
`~/clutch-recon/reports/https_clutch.instant-gaming.com/_v1_auth__26-12-11_16-37-38.txt`.

---

## Noise vs signal

**Noise (790 lines):** every `307` is pure double-slash normalization (`/api//x → /api/x`,
`/v1//x → /v1/x`) driven by a generic multi-tenant `apiroutes.txt`. A 307 proves **nothing** about
whether the normalized path exists — it is the edge collapsing `//`. Discard all 307s.
The `/v1/asset/https://…`, `/v2/___https://…`, `/api/display/https://…` shapes are **wordlist artifacts**
seen only through slash-normalize — NOT evidence a URL-fetching asset proxy exists on clutch (flagged
speculative only).

**Blanket 403 families (370 lines) — almost certainly edge/catch-all, NOT real routes:**
- `/v1/user/*` + `/v2/user/*` → **403, uniform 5 KB body** on *every* arbitrary subpath tried
  (`/v1/user/26`, `/v1/user/admin`, `/v1/user/graphql`, `/v1/user/tenants/dasgerlos`, hundreds more).
  Uniformity across junk paths ⇒ prefix-level deny or CF block, not hundreds of handlers.
- `*access_log*` / `*error_log*` (across `/api/…`, `/v2/error_log`, `/v1/auth/{access,error}_log`)
  → **403, uniform 6 KB body** ⇒ a WAF rule matching the `*_log` substring. Distinct 6 KB ≠ 5 KB = a
  *different* rule/page than the user-prefix deny. → classify once, then likely drop both.

## Real, differentiated endpoints (the actual find)

| Method | Path | Status | Size | Read |
|---|---|---|---|---|
| GET | `/v1/status` | 200 | 208B | health/status |
| **GET** | **`/v1/auth/providers`** | **200** | **151B** | **unauth read — leaks configured SSO/OAuth providers** |
| GET | `/v1/me` | 401 | 115B | **real** current-user (app 401, small body — ≠ the 5KB `/v1/user/*` deny) |
| GET | `/v1/me/settings` | 401 | 115B | real user-settings |
| **POST** | **`/v1/auth/signup`** | **415** | 135B | **self-registration** — needs JSON body |
| POST | `/v1/auth/login` | 415 / (GET 405) | 135B | login — needs JSON |
| **POST** | **`/v1/auth/recovery`** | **415** | 135B | **password recovery** — needs JSON |
| POST | `/v1/auth/refresh` | 415 / (GET 405) | 135B | token refresh |
| POST | `/v1/auth/logout` | 204 / (GET 405) | 0B | logout |
| GET | `/v1/auth/providers` | (POST 405) | — | GET-only, consistent |
| GET | `/v1/notifications` | 422 | 197B | reachable unauth, needs params |
| GET | `/v1/games/search` | 422 | 182B | search (injection REFUTED prior round — endpoint real) |
| **GET** | **`/api/games/search`** | **400** | 112B | **DISTINCT handler** in `/api/` namespace ≠ refuted `/v1/games/search` |
| GET | `/v1/games/{state,jackpots,top-bettings,game-groups,icons,top-hashtags,recordings,aaa_filters}` | 404 | 104B | absent subpaths; `/v1/games/*` grammar live |

`415` on POST = "send JSON content-type" (endpoint exists, body-driven). `405` on GET = method-gated.
Both confirm a **real REST auth API**.

---

## Reconciliation vs memory — the "unauth EXHAUSTED" verdict is OVERTURNED

Four prior rounds concluded clutch's unauth surface was exhausted. They probed the account surface at the
**wrong names** — `/v1/accounts/{register,login,me,signup}` and `/v1/auth/register` → all 404 →
"register surface unlocated." The journal confirms: **only `/v1/auth/register` was ever tried; zero prior
coverage of `/v1/auth/{login,signup,recovery,refresh,logout,providers}` or `/v1/me`.**

The real auth/account API is **`/v1/auth/*` (REST verbs) + `/v1/me[/settings]`**, not `/v1/accounts/*`.
It is entirely net-new and untested. This reopens the hunt and bears directly on the memory's standing
"master-key" blocker: an open or SSO-bypassable **`/v1/auth/signup`** could mint a controlled authenticated
account **without** an operator-supplied invite code — cascading into `/v1/me`, share-token creation, and
the 4 code-gated `/v1/invitations/*` lanes.

## Dead ground — do NOT re-tread (from memory refutation ledger)
- `/v1/games/search?q=` injection — REFUTED (tokenized index, binds only `q`, all other params ignored).
  `/api/games/search` is a **different** handler → fair game; `/v1/games/search` is not.
- `/actuator/*`, `/debug/pprof/*`, `/v3/api-docs`, `/swagger*`, `/graphql`, source-maps — all 404 (absent).
- `/v1/invitations/*` unauth gate — hardened (SQLi parameterized, parser/verb/mass-assign strict). Code-gated.
- Stack = **Go stdlib net/http** (confirmed). Strict `encoding/json`, go-playground/validator. No Spring.
- **App rate-limiter is REAL** (`429 rate_limited`, retry-after ~4s, app-level). Pace ≥2s, manual low-volume
  only (Floor: no brute-force/automated abuse). A sibling session may share the origin budget.

## Cheapest first steps (operator-fires)
1. `GET /v1/auth/providers` → capture the 151B body (SSO/OAuth provider list; unauth, zero-risk).
2. One `POST /v1/auth/signup` with a valid JSON body + controlled mailtm address → read the validation
   error: does it demand an invite `code`? which fields? (single request, reveals the gate).
3. One raw body each for `/v1/user/me` (403 5KB) and `/api/access_log` (403 6KB) → classify CF-block vs app-403.
