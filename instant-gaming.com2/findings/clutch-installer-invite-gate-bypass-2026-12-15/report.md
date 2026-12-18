# Closed-beta invitation gate on the Clutch client installer is bypassable via the unauthenticated update endpoint

**Target:** clutch.instant-gaming.com (Clutch desktop client — confirmed in scope, IG support, 2026-12-15)
**Severity (honest):** **Informational** — access-control observation. (See "Severity & honest triage note" — this is *not* being
claimed as a High/Critical; doing so would be inaccurate.)
**Report type:** Informational / improper access control on a beta-distribution gate.
**Reporter:** <researcher handle>   **Date:** 2026-12-15

---

## 1. Summary

The Clutch closed beta presents its client installer as invite-gated: the `/invite` page only reveals the download after a
valid invitation code, and the backing endpoint `POST /v1/invitations/download` returns **403 `invitation_invalid`** for an
invalid/absent code. However, the **same installer** (`ClutchSetup-1.1.1.exe`) is retrievable with **no invitation code and
no authentication** via the client auto-update endpoints: `GET /v1/updates/check` returns the artifact URL, and
`GET /v1/updates/artifacts/<sha256>` serves the full binary. The invite gate on *client distribution* is therefore bypassable.

Successfully demonstrated: an unauthenticated, uninvited party can obtain the closed-beta client. **It does not grant an
account or any access behind login** — account creation remains invite-gated and was separately verified to be enforced on
every path (email signup, OAuth signup, OAuth login). The demonstrated impact is limited to confidentiality of the
pre-release client binary.

## 2. Affected endpoints

- Gated (intended) path: `POST https://clutch.instant-gaming.com/v1/invitations/download`  → 403 without a valid code
- Ungated path: `GET https://clutch.instant-gaming.com/v1/updates/check?version=1.0.0&platform=windows&channel=stable`
- Artifact: `GET https://clutch.instant-gaming.com/v1/updates/artifacts/<sha256>`

## 3. Steps to reproduce (unauthenticated; no cookies, no invite code)

1. Confirm the intended gate rejects you without a code:
   `POST /v1/invitations/download` body `{"code":"ZZZZZZZZINVALID"}`
   → **403** `{"error":{"code":"invitation_invalid","message":"This invitation code is not valid."}}`
2. Retrieve the artifact URL from the unauthenticated update feed:
   `GET /v1/updates/check?version=1.0.0&platform=windows&channel=stable`
   → **200**, `release.artifact.url = https://clutch.instant-gaming.com/v1/updates/artifacts/3c08e2e7…95bb`
3. Download the installer with no code/auth:
   `GET /v1/updates/artifacts/3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb`
   → **200**, full `ClutchSetup-1.1.1.exe` (175,592,616 bytes).

## 4. Evidence

- Step 1: request_id `3287ee2872a6c3359a486363` (2026-12-15), HTTP 403 `invitation_invalid`.
- Step 2: 200, Ed25519-signed manifest, `artifact.sha256 = 3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb`, `size 175592616`.
- Step 3: downloaded file SHA-256 matches the manifest exactly (175,592,616 bytes), proving the artifact was served in full
  without authentication. (The artifact endpoint 302-redirects to a CDN origin; the top-level download completes unauthenticated.)
- Raw: `recon/clutch-resume-2026-12-15/RESULTS.md`, `evidence/clutch-installer-2026-12-15/`.

## 5. Security impact (demonstrated ceiling — stated honestly)

Verified impact: an unauthenticated party outside the closed beta can obtain the current Clutch client installer without an
invitation, defeating the invite-gating of *client distribution*. This exposes the pre-release client for offline analysis.

Explicitly NOT demonstrated / out of scope of this report (do not read more into it): no account is created, no user data is
accessed, no authenticated API or privileged function is reached. Account creation remains invite-gated on all paths (verified).
There is therefore **no confidentiality impact on user data and no integrity/availability impact** — only on the
non-public-intended client binary.

## 6. Severity & honest triage note (read before submitting)

- Realistic severity: **Informational.** A mechanical CVSS v3.1 of `AV:N/AC:L/PR:N/UI:N/S:U/C:L/I:N/A:N` (= 5.3, Medium) is
  only reachable *if* the client binary is treated as a confidential/restricted resource; we do not assert that, and inflating
  to Medium/High would be inaccurate.
- Why IG may mark this **Informative / N/A (intended):** (a) client auto-update endpoints are commonly unauthenticated by
  design (the updater runs before/without login); (b) the invitation is an account-access control, not a control over the
  binary; (c) many products intend the installer to be freely downloadable with the real gate at login.
- It is submitted as an access-control *observation* for IG's judgment, not as a claim of demonstrated high-impact compromise.

## 7. Remediation guidance

If the client binary is intended to be restricted to invited users, require the same invitation/entitlement check (or a
short-lived signed token issued by `/v1/invitations/download`) on `/v1/updates/artifacts/*` for initial acquisition, while
keeping the post-install update channel available to already-provisioned clients. If the installer is intended to be public,
no change is needed — this report can be closed as intended.
