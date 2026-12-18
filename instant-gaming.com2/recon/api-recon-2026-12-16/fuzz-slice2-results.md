# /api/* bounded fuzz — slice-2 + vendor level (2026-12-16)

**Source:** operator wordlist `/home/turb0/all.txt` → 129 net-new high-signal terms (ecommerce/game-key +
auth/account + partner/B2B + system/ops), excluding the 82 already fired. Prod `api./api/<term>`, pane,
unauth GET, ~2 s, NON-recursive, operator "continue". Oracle: Symfony "Oops!" 404 = negative.

## Result: 0 new accessible routes, 0 data
- **129 terms → all Symfony "Oops!" 404** on the main PHP app, EXCEPT:
  - **`/api/vendor` → the distinct 1350 B "404 Not Found" page** (same separate upstream as `/api/spec`).
    `vendors` (plural) = normal Symfony 404 ⇒ specifically singular `/api/vendor`.
- **`/api/vendor/*` level (12 paths: login, auth, products, orders, feed, status, ping, health,
  openapi.json, v1, api, /)** → ALL 1350 B "Not Found". No routes, no data, no spec. Same as `/api/spec/*`.
- No 429 / WAF block / challenge. No 200/401 anywhere in this pass.

## What the api. surface actually is (after ~141 more probes this pass)
- **Main IG PHP/Symfony app** on `/api/*`: only `/api/ping` (public 200) and `/api/users` (401 gated)
  are real; EVERYTHING else across ~215 curated terms = 404.
- **Second upstream** mounted at `/api/spec` + `/api/vendor` (non-PHP, Werkzeug/Flask-style default 404):
  reserved mount points that 404 every path we can guess — likely a partner/vendor integration service
  whose real routes aren't discoverable by guessing (need its spec / a partner doc).

## Honest disposition
Unauthenticated enumeration is **exhausted** — it does not yield more data. The data lives behind either
(a) `/api/users` and the vendor upstream, both of which need a **credential** we don't hold, or (b) the
unknown vendor-service route grammar, which guessing won't produce. No unauth data endpoint exists on the
reachable surface. Further term-fuzzing is diminishing-returns and bumps the no-automated-abuse floor.
Lane re-PARKED. Unlocks: a real api./partner credential, or the vendor-service spec / Wayback (IA offline).
