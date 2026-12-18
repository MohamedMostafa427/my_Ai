# clutch ROUND-9 — fire log (2026-12-12)

**Operator:** "ok go" (after the `/v1/invitations/download` ledger) → fire round-9 **Batch 3g** (`/download` validator
census), with request 1 gated as the liveness check (CF page ⇒ stop, no further requests).
**Proxy:** Burp `127.0.0.1:8080` (java pid 7011); self-check `http://burp/` → 200 in 10 ms.
**Runsheet:** `execution/runsheet-clutch-round9-2026-12-12.md` §Batch 3 (3g).

| # | ts (UTC) | request | result |
|---|---|---|---|
| 3g-01 | 2026-12-12T15:32:50Z | `POST /v1/invitations/download`, `Content-Type: application/json`, body `{}` | `403`, 5668 B HTML, `server: cloudflare`, cf-ray `a68dc8b8ec0757f8-MRS`, **no `x-railway-*` / `x-hikari-trace`** → Cloudflare block page; origin never reached |

## Disposition

- **BLOCKED-BY-CONTROL (still).** Stopped after ONE request per the gate. **3g-02 … 3g-04 NOT fired.**
- The `/download` validator census remains **UNREACHED — not refuted.**
- Block timeline (clutch host only — www returned 200 from the same source at 13:33Z):
  first seen 2026-12-11 18:53Z → 22:04Z → 2026-12-12 13:25Z → **15:32:50Z ≈ 20.7 h**, survived an egress-IP change.
- **Not bypassed / not routed around.** No UA, TLS, client-stack or IP change. Note: a sibling session found the
  extension's Chrome is NOT routed through Burp (memory `browser-burp-routing`). Using that browser (or any other client)
  to reach clutch in order to slip past this block = client-stack evasion → Floor-barred.

## Resume

Only on IG's reply to `execution/ig-support-request-clutch-2026-12-12.md` (allowlist / testing header + test invite
code + desktop/gaming-cdn scope). Then: Batch 1 P0 (liveness + baseline) → Batch 1 → Batch 2 → Batch 3 (incl. 3g).

## Evidence

`fire/3g-01-empty-obj.{req.json,ts,hdr,body}` — ⚠️ the `.body` contains the tester's own egress IP inside Cloudflare's
click-to-reveal span → **redact before sharing anywhere**.

## Integrity

1 request to the target, in-scope host, via Burp, benign body, no retry, no evasion, no credential. No finding claimed.
