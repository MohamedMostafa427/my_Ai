# Runsheet — clutch `/v1/updates/report` rollout-state lane (NET-NEW)

**Date:** 2026-12-16
**Host:** `clutch.instant-gaming.com` (in scope; Go stdlib net/http on Railway behind CF)
**Discovered:** desk grep of the extracted client `main.bundle.cjs` (installer round-9b) — two routes
that appear in NO prior hunt round's ledger: `POST /v1/updates/report` and `POST /v1/notifications/read`.
**STATUS 2026-12-16: FULLY FIRED (Rungs 0-3) → REFUTED, no finding.** Unauth-reachable confirmed; `outcome` strict
enum recovered; report→check coupling REFUTED (report had zero effect on the check offer; timestamp-controlled).
`/v1/updates/report` = 3rd blind telemetry write-sink. Evidence `evidence/clutch-updates-report-2026-12-16/RESULTS.md`.

**Fire channel:** built-in browser pane only (real-browser fingerprint reaches origin; curl/automated = CF-403).
Same-origin `fetch(..., {credentials:'omit'})` from an open `https://clutch.instant-gaming.com/invite` tab.
**Floor:** benign values, our own freshly-minted UUIDs (NO real/victim id), ≤6 requests, pace ≥2.6s,
stop on 429/CF-403. No volume, no fleet-wide outcome spam (that would be DoS-adjacent → Floor-barred).

---

## Why this is not dead ground

- `/v1/notifications/read` → carries `token:F` in the client → **AUTHED** → gated (scratch, same wall as the authed matrix).
- `/v1/updates/report` → **NO token** in the client call (`e.request("POST","/v1/updates/report",{body,timeoutMs,retries})`,
  cf. `notifications/read` which passes `token:F`) → **UNAUTH write-sink, never fired.**
- `/v1/updates/check` is unauth-reachable (round-9 populated feed; client token is `undefined` when signed-out)
  and takes `installation_id` as a query param → it is the candidate **readable oracle** for the write.

The three known unauth write-sinks (`telemetry/events`, `diagnostics/crashes`) have **no read companion in the client**
→ T-0004 (recover blind output from a readable sink) is dead for them. `updates/report` is different: its natural
read companion `updates/check` is right there and is keyed on the same `installation_id`.

## Request shapes (from the bundle, verbatim field names)

**Report (unauth POST):**
```
POST /v1/updates/report
{ "installation_id": "<UUID>", "channel": "stable",
  "from_version": "1.1.0", "to_version": "1.1.1",
  "outcome": "<one of (server-enum, confirmed Rung 0): installed|rolled_back|install_failed|download_failed|verify_failed|launch_refused|unconfirmed>",
  "code": "<^[A-Za-z0-9._:-]{1,64}$ or empty>" }
```
**Check (unauth GET) — the oracle:**
```
GET /v1/updates/check?channel=stable&platform=windows&arch=x64&version=1.1.0&installation_id=<UUID>&os_version=10.0.19045
```
(round-9 baseline for a current-ish `version` → `200 {update_available:true, release:{version:"1.1.1", artifact:{url,sha256,...}, signature, manifest}}`)

---

## HYPOTHESIS

The server stages/gates the offered release per `installation_id` and feeds `updates/report` outcomes into that
gate. If true, an unauth attacker who sets `installation_id=<victim>` and reports `outcome=rolled_back|failed` for
`to_version=1.1.1` can **suppress the (security) update** for that install — integrity/availability of update
delivery — and the differing `updates/check` response is the readable side-channel.

**Honest priors:** most likely `updates/report` is fire-and-forget telemetry and `updates/check` computes the offer
purely from query params (version/channel/platform) → refuted, a 3rd blind sink. But untested, and the ceiling if it
holds is real, so the 6-request battery is worth it. Precondition if confirmed: attacker knows a victim
`installation_id` (a UUID) → recorded separately from impact; `/v1/notifications` is installation_id-keyed, so
whether the UUID ever leaks is a follow-up, not part of this proof.

---

## Ladder (operator-fires, in order; our own two fresh UUIDs = IDA control, IDB test)

Mint two v4 UUIDs locally first (e.g. `crypto.randomUUID()` in the page console). Call them **IDA**, **IDB**.

**Rung 0 — FIRED 2026-12-16 ~00:20Z → UNAUTH-REACHABLE CONFIRMED.** `outcome:"success"` → `422 {outcome:"is unknown"}`,
origin reached (`x-railway-request-id HLxtlX8…`), no auth challenge ⇒ unauth write-sink, lane LIVE. Recovered server enum
`["installed","rolled_back","install_failed","download_failed","verify_failed","launch_refused","unconfirmed"]` (strict oneof).
Control outcome for Rungs below = **`installed`**; bad outcome = **`rolled_back`**. Evidence
`evidence/clutch-updates-report-2026-12-16/RESULTS.md`.

**Rung 1 — control baseline (2 req):**
- `GET /v1/updates/check?...&installation_id=IDA&version=1.1.0` → record `release.version` + full body hash (**baseline-A**).
- `GET /v1/updates/check?...&installation_id=IDB&version=1.1.0` → record (**baseline-B**). Expect identical to A.

**Rung 2 — fire the outcome on IDB only (1 req, single variable):**
`POST /v1/updates/report {installation_id:IDB, channel:"stable", from_version:"1.1.0", to_version:"1.1.1", outcome:"rolled_back", code:"update_error"}`

**Rung 3 — re-read both (2 req) = the oracle:**
- `GET /v1/updates/check?...&installation_id=IDA` → **re-A** (must still equal baseline-A; proves no global drift).
- `GET /v1/updates/check?...&installation_id=IDB` → **re-B**.
- **CONFIRM** if `re-B` differs from `baseline-B` AND `re-A == baseline-A`: reporting a bad outcome for IDB changed
  only IDB's offer ⇒ unauth per-install update-state manipulation (readable oracle + integrity impact). Escalate:
  try `outcome:"verify_failed"`/`"install_failed"`, and whether the suppression is reversible via `outcome:"installed"`.
- **REFUTE** if `re-B == baseline-B`: `report` does not feed `check` per-install ⇒ 3rd blind telemetry sink, nil
  demonstrable impact (gate-6), logged `refuted`/`blocked-by-control`. Do NOT escalate to volume (Floor).

---

## STOP conditions
- Any `429 rate_limited` or CF-403 (5667B, no `x-railway`) → stop, log blocked-by-control, do not retry-loop.
- Never report outcomes for an id that is not one of our two freshly-minted UUIDs.
- Never send more than the 6 requests above without re-staging (no fleet/volume → that is DoS, Floor-barred).

## Evidence → `evidence/clutch-updates-report-2026-12-16/RESULTS.md` (raw req/resp per rung, both UUIDs, timestamps).
