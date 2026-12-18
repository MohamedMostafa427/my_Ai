# www session vs api./api/users — REFUTED (2026-12-16)

**Operator:** "try the www session." **Hypothesis:** the authenticated www session cookie
(scoped `.instant-gaming.com`) authenticates to `api./api/users`, turning the unauth 401 into data.
**Pre-flight (ig-authed-preflight):** scope ✓ (api. in scope); identity confirmed **B = `ladnnin`**
(operator's controlled funded-partner account, "My account" → /en/user/ladnnin); same browser/IP as the
session (PHPSESSID CF-IP-bound) ✓; net-new ✓. **Oracle (pre-written):** `include` → 2xx + user data =
confirmed; `include` → 401 = refuted. No-exfil: capture only JSON shape/key-names + counts, 1 record max.

## Test (Chrome, B logged into www, same-origin fetch from api. tab)
| creds | GET /api/users | body |
|---|---|---|
| `omit` (unauth) | **401** | Symfony "Oops!" + NREUM, 31329 B, text/html |
| `include` (B www session) | **401** | Symfony "Oops!" + NREUM, 30215 B, text/html |

## Verdict: REFUTED
- B's logged-in www session does NOT authenticate `api./api/users` — still 401.
- The ~1.1 KB body-length delta (30215 vs 31329) shows the session cookies **did reach api.**
  (`.instant-gaming.com` domain-scoped) and the error page rendered with user context — but auth was
  still denied. So **api. auth is independent of the www customer/partner cookie session**: `/api/users`
  requires api-specific credentials (partner token / JWT / role), not the website login.
- No PII touched (both 401 error pages; no JSON body).

## Implication
The "www session as api. credential" path is dead. The remaining way into `/api/users` (and the
`/api/spec`+`/api/vendor` upstream) is a genuine api./partner credential or token-mint flow — which ties
to the parked SSO/token-mint lane ([[sso-mint-lane-status]]), not the plain www login. Lane stays parked.
