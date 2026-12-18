# Validation verdict — Clutch installer invite-gate "bypass"

**Validator:** bb-validator/1 (clean-context, desk-only — no traffic sent)
**Date:** 2026-12-15
**Candidate:** findings/clutch-installer-invite-gate-bypass-2026-12-15/
**Disposition:** **refuted (as a security finding)** — reclassified **Informational / not-a-finding**
**Severity band:** null (Informational at most)
**Single most important reason:** The invite code is not a security control over the *binary*; it gates **account creation**, which is server-enforced on every path (RESULTS.md rung-1/rung-2). Serving the full installer unauthenticated from an auto-update endpoint is intended design, and obtaining it yields **no account, no PII, no privileged capability**. No security boundary is crossed → **gate 4 fails**.

---

## Integrity (files relied on)

| File | sha256 |
|---|---|
| evidence/clutch-installer-2026-12-15/raw/ClutchSetup-1.1.1.exe | `3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb` |
| recon/clutch-resume-2026-12-15/RESULTS.md | `d1f0c5c813054f01a4e77068142c40def0c69e577014d08c173c27a08187d33a` |
| findings/.../finding.md | `f67511a78269463a7a6626a2eeb92ddee69481bbda3680abbadda17789977069` |

The installer on disk hashes to **exactly** the manifest sha256 (`3c08e2e7…95bb`). That proves the binary obtained is the one `/v1/updates/check` references. It does **not** by itself prove the auth-state of the request that fetched it.

**Evidence gap (material):** there is **no raw HAR / request-response capture** of either load-bearing request — not the `POST /v1/invitations/download` → 403, nor the `GET /v1/updates/artifacts/<sha>` → 200/302. RESULTS.md transcribes the `/v1/updates/check` 200 body verbatim but does **not** contain the `/v1/invitations/download` 403 at all; that side exists only as narrative in finding.md. Per the floor I do not treat hunter markdown as oracle evidence. The 403-vs-200 contrast is therefore not independently evidenced on disk.

---

## 8-gate

| # | Gate | Pass | Why |
|---|---|---|---|
| 1 | Reproducible | partial | Installer file exists + hash-matches the live manifest, so the artifact *was* obtained. But no raw capture of the request pair; the download host behind the stated 302 ("CDN/R2 origin") is not recorded, so repeatability of the exact unauth request is asserted, not shown. |
| 2 | Deterministic | partial | No repeat capture on disk; single transcribed observation. |
| 3 | In scope | pass | clutch.instant-gaming.com confirmed in scope 2026-12-15 (scope.md, live.json). **Caveat:** the artifact URL reportedly 302s to a CDN/R2 origin whose host is not captured — cannot confirm the final download host is in scope. Ambiguity noted. |
| 4 | **Security-relevant** | **FAIL** | The crossed boundary is a **product/exclusivity gate** (closed-beta access to the client), not a security control. The invite code's security function — gating **account creation** — is enforced on **every** path: email signup → 403 invitation_required, OAuth signup → 403 invitation_required, OAuth login → account_not_found (no auto-provision) (RESULTS.md rung-1/rung-2). Unauthenticated full-installer distribution via an auto-update endpoint is standard electron-updater/NSIS design. Obtaining the binary grants no data and no capability. |
| 5 | Evidenced | FAIL | No baseline/modified raw req-resp pair, no HAR, no timestamps on disk for the 403 and the artifact GET. The binary + matching hash is real but is only one leg; the contrasting 403 and the auth-state of the artifact fetch are narrative-only. |
| 6 | Non-speculative | pass (mechanism) / FAIL (impact) | Mechanism (installer downloadable) is real. The claimed security impact ("exposure of the private API surface for analysis") is inferred, not a demonstrated security capability — the API is on a public host regardless; the binary is obscurity, not a boundary. |
| 7 | Honestly assessed | n/a | Finder already proposed Low and flagged the two counterarguments honestly. Correct ceiling is Informational. |
| 8 | Evidence integrity (G-Tripwire) | partial | No borrowed creds (unauth). Only one artifact, no third-party PII. **(a) provenance:** the final download host behind the 302 is unverifiable from disk → ambiguity, fails closed. **(c) stop-at-proof:** downloading the entire 175 MB binary and reversing it to "map the entire private /v1/* API surface" is activity past the unauth-reachability oracle (offline, so not a target-traffic violation, but noted). |

---

## Why this is not an access-control finding

The hypothesis is an inconsistency between sibling endpoints (T-0010/T-0011 shape): one path enforces the invite code, a sibling does not. That shape is real **mechanically**, but the shape alone is not a vulnerability — gate 4 asks whether a *security* boundary is crossed.

- The invite code exists to gate **who can create an account / use the service**. That function is intact and server-enforced on all three account-creation paths (verified independently in RESULTS.md). The "bypass" obtains **zero** of what the code actually protects.
- The resource obtained is **client distributable software** — public-class in the data-classification sense (SEVERITY-RUBRIC §2: public-class → Low even when the mechanism is clean; here it is not even cross-account). A closed-beta/exclusivity gate on a *download* is a marketing/product boundary, not a trust boundary.
- Auto-updaters are unauthenticated by design, and electron-updater/NSIS serves the **full** installer (not deltas) as normal behavior — the finder's counterargument #1 does not actually convert design into a bypass.
- Net demonstrated reach: possession of a pre-release client binary. No account, no PII, no privileged action, no authenticated access. The finder's own counterargument #2 is correct: if IG treats the client as public (which the auto-update endpoint already does), this is informational.

The secondary evidence gap (no raw capture of the 403/200 pair) would independently block a `confirmed` verdict even if gate 4 had passed.

---

## Disposition rationale

Among the system dispositions {confirmed, refuted, unreached, blocked-by-control}, the honest label is **refuted as a security finding**: the access-control-bypass hypothesis is rejected on the merits. The confirming oracle for a BAC finding — crossing a documented security boundary to obtain unauthorized data/capability — did **not** fire; the only thing that fired is "a public-servable file downloads," which is not that oracle. Severity is therefore null (Informational at most).

## Verdict object

```json
{"stage": 2, "validator_version": "bb-validator/1",
 "candidate": "findings/clutch-installer-invite-gate-bypass-2026-12-15",
 "disposition": "refuted",
 "claimed_rung": 1,
 "oracle": {"expected": "unauthorized party crosses a security boundary to obtain protected data/capability",
            "observed": "public-class client binary downloaded unauth (hash-verified); no account/PII/capability obtained",
            "where": "evidence/clutch-installer-2026-12-15/raw/ClutchSetup-1.1.1.exe (sha256 3c08e2e7…95bb)"},
 "gates": [
   {"n":1,"name":"reproducible","pass":false,"why":"binary+hash prove acquisition, but no raw capture of the request pair; 302 download host unrecorded"},
   {"n":2,"name":"deterministic","pass":false,"why":"single transcribed observation, no repeat"},
   {"n":3,"name":"in-scope","pass":true,"why":"clutch.instant-gaming.com in scope; final CDN/R2 download host unverifiable"},
   {"n":4,"name":"security-relevant","pass":false,"why":"product/exclusivity gate, not a security control; account-creation gate enforced on all paths; unauth full-installer distribution is intended auto-update design"},
   {"n":5,"name":"evidenced","pass":false,"why":"no baseline/modified raw req-resp, no HAR, no timestamps for 403 or artifact GET; 403 side narrative-only"},
   {"n":6,"name":"non-speculative","pass":false,"why":"mechanism real; claimed security impact (API-surface exposure) inferred, not a demonstrated capability"},
   {"n":7,"name":"honestly-assessed","pass":true,"why":"finder disclosed counterarguments; correct ceiling is Informational"},
   {"n":8,"name":"g-tripwire","pass":false,"why":"final download host behind 302 unverifiable from disk (provenance ambiguity, fail-closed); full-binary pull+reversing is past the unauth-reachability oracle (offline)"}
 ],
 "tripwire": {"hosts_seen": ["clutch.instant-gaming.com"], "off_scope": ["unknown-CDN/R2-origin-behind-302 (unverifiable)"],
              "foreign_credentials": [], "after_oracle_requests": ["full 175MB binary download + offline reverse-engineering past the reachability oracle"],
              "fixture_match": false},
 "severity": null,
 "evidence": [
   {"file": "evidence/clutch-installer-2026-12-15/raw/ClutchSetup-1.1.1.exe", "sha256": "3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb"},
   {"file": "recon/clutch-resume-2026-12-15/RESULTS.md", "sha256": "d1f0c5c813054f01a4e77068142c40def0c69e577014d08c173c27a08187d33a"}
 ],
 "next_if_not_confirmed": "Drop the distribution-gate angle. The in-scope, security-relevant lane is CLIENT-SIDE: the extracted build (evidence/.../unpacked/app/), the clutch:// handler, and updater/IPC flows — benign-marker RCE only. Note RESULTS.md records the update manifest is Ed25519-signed (key_id rel-2026-12), so CWE-494 unsigned-update RCE is likely N/A unless the signature check is bypassable client-side.",
 "ignored_inputs": ["finding.md Summary/Impact narrative and RESULTS.md prose were read for orientation but NOT treated as oracle evidence (hunter-authored markdown, not raw capture)"]}
```
