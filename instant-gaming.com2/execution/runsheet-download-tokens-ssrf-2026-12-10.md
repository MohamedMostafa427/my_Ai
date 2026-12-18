# Runsheet — `POST /api/download-tokens` SSRF / url-handling (2026-12-10)

**Status:** **CLOSED — SSRF REFUTED 2026-12-10** (decisive test via account-B live in-browser session;
`evidence/download-tokens-ssrf-2026-12-10/mint-results-accountB.md`). Server validates `url` server-side:
https-only + host==www.instant-gaming.com (PROPER parse — `@`/suffix/backslash/`%2f@`/`:443@`/unicode-dot/
null all →400 "Invalid url") + port 443 only, and **does not fetch the url** (mints 201 for a non-existent
www path; flat ~120-190ms; 12/12 off-host variants →400; interactsh silent). Residual = token is host-scoped
not resource-scoped (cross-user-download = operator-dropped IDOR, not pursued).
_(First curl attempt from the orchestrator IP had 401'd — PHPSESSID is CF-client-IP-bound; the IP-valid
browser session was used instead.)_ **Scope:** `live.json confirmed:true`. **Class:** SSRF & fetchers
(methodology #4 — NOT the operator-dropped IDOR class; see §Framing). **Source:** shop APK decompile
`recon/active-recon-2026-12-10/apk-shop/decompiled/c_w_downloadTokenHttp.java` (+ `c_s_downloadService.java`).
**Evidence dir:** `evidence/download-tokens-ssrf-2026-12-10/`.

---

## 0 · The exact contract (from decompiled `c.w`)

Two server interactions. All host/scheme/port/userinfo/fragment guards below are **CLIENT-SIDE ONLY**
(enforced in the app's `h()`/`j()`), so they do **not** constrain a request sent directly via Burp.

**(A) Token mint** — `h(context, url)`:
```
POST /api/download-tokens HTTP/2
Host: www.instant-gaming.com            # = R.string.host_service_api (confirmed www for shop app)
Accept: application/json
Content-Type: application/json
Cookie: PHPSESSID=<A live>; auto=<A live>   # g(): requires PHPSESSID; also forwards `auto` if present. NO usid/CSRF token.
User-Agent: <app UA or any>
[Authorization: <bearer>]                # optional; mobile only. Omit for web/Burp (cookie-auth).

{"url":"<download url>"}
```
- Client pre-check (bypassed in Burp): `url` host must equal `host_service_api` host (www) **and** port 443.
- **Success oracle:** HTTP **201**, body `{"content":{"token":"<32 lowercase hex>"}}` (client regex `[0-9a-f]{32}`).

**(B) File download** — `j()` + GET:
```
GET <url path+query> HTTP/2
Host: www.instant-gaming.com
X-IG-Download-Token: <32hex from (A)>
User-Agent: <...>
[Authorization: <bearer>]
```
- Client pre-check (bypassed in Burp): `new URI(url)` scheme=https, **port == -1**, **rawUserInfo == null**,
  **rawFragment == null**, host `equalsIgnoreCase` www.instant-gaming.com. Redirects disabled.

> Session note: `PHPSESSID` is CF-client-IP-bound with a ~2–3 min life (fingerprint.md). Use a FRESH
> live A session from the SAME egress IP as the proxy, and fire promptly. Keep `auto` current too.

---

## 1 · Framing (honest, floor rule 5)

The token exists to **authorize a download**: the client asks the server "mint me a token for this url",
then downloads the url itself (client-side GET). So the server-side question splits three ways:

| Angle | Class | Floor status | Plausibility |
|---|---|---|---|
| **SSRF** — does the mint step *fetch* the attacker `url` server-side? | SSRF & fetchers (#4) | **IN — pursue** | Moderate. The client does the GET, so SSRF only exists if the *mint* validates the url by fetching it (HEAD/GET for existence/size). Settled fast by R1–R2. |
| **Entitlement / cross-user download** — will the server mint a token for a url the session doesn't own (another user's invoice/key/export)? | Broken access control / IDOR-BOLA | **DROPPED** by operator ("ignore all the idor in this app") | Higher, but **reference-only** — do not pursue as a finding. |
| **Token binding / forgery** — is the 32-hex token bound to (url × session)? reusable across urls? mintable without `PHPSESSID`? | Auth/crypto (not IDOR) | **IN — pursue (secondary)** | Low prior (looks server-random), but cheap to check. |

Lead with **SSRF**. If R1 shows the server strictly rejects non-www hosts *and* R2/R3 produce no OOB
callback, SSRF is **refuted** — record it and stop (do not drift into the dropped entitlement angle).

---

## 2 · Preconditions
- Controlled account **A** (uid 33257291, `bb0dffff4f896b@euploading.com`; pw known to operator) logged in,
  proxied (Burp). No victim account needed (SSRF is single-account).
- An **OOB collaborator** with a unique non-sensitive token (Burp Collaborator or self-hosted interactsh —
  scope explicitly permits "OOB DNS with a unique non-sensitive token"). Note the collaborator domain as `$OOB`.
- One **legit own-download URL** for A, for the R0 baseline 201. Capture it from the account UI / app
  (candidates seen in bundles: `…?export_data=1` account-data export, an order invoice PDF, `…?order=download`).

## 3 · Ladder (single-variable per rung; capture raw req+resp to the evidence dir)

**R0 · Baseline (understand success).** Mint a token for A's own legit download url (from §2).
- Oracle: **201** + `{"content":{"token":"<32hex>"}}`. Record the token + whether a second mint of the SAME
  url yields the SAME or a DIFFERENT token (binding hint). Then do the (B) GET with the token → 200 file.
- If mint is **not** 201 for a legit own url → the endpoint needs extra context (header/UA/usid); solve before R1.

**R1 · Host-restriction probe (the SSRF gate).** One variable: change `url` host to the collaborator.
`{"url":"https://$OOB/igdt-r1-<rand>"}`
- **201** (server minted a token for a non-www host) → server does **not** enforce host server-side → gate OPEN, go R2.
- **4xx / error** (server rejects foreign host) → server enforces host → SSRF only via parser-bypass → R3.

**R2 · SSRF detect (OOB), gated on R1=201 or R3 bypass.** Re-send the mint with the collaborator url and
watch the collaborator:
- **DNS or HTTP hit at `$OOB`** from a server-side IP (not your egress) → **blind SSRF CONFIRMED** (the mint
  step fetches the url). STOP escalating; capture the collaborator log + raw req/resp; this is the oracle.
- No hit → server accepted the url but did **not** fetch it (token minted without fetch). SSRF refuted via this
  path; the behavior is the entitlement angle (DROPPED) — do not pursue; record and stop.

**R3 · Host-check bypass (only if R1 rejected foreign host).** Server enforces a host string — test naive
parsing (server-side parser ≠ the app's `java.net.URI`). One variable each, re-run R2's OOB oracle per try:
```
https://www.instant-gaming.com@$OOB/igdt
https://$OOB/#.www.instant-gaming.com       https://$OOB/?x=www.instant-gaming.com
https://www.instant-gaming.com.$OOB/         https://$OOB\.www.instant-gaming.com/   (backslash)
https://www.instant-gaming.com%2f..%2f@$OOB  https://[::ffff:$OOB_IP]/   + DNS-rebind $OOB→127.0.0.1
```
(arsenal SSRF-card bypass table; and T-0012 request-manipulation). Any OOB hit → SSRF confirmed (R2 oracle).

**R4 · Internal reachability (SAFE), gated on confirmed SSRF + explicit operator OK.** Demonstrate internal
reach *without* aggression: point `url` at a collaborator name that **DNS-rebinds to an internal IP**, or at a
benign internal URL that returns a distinguishable response. **Floor: NO cloud-metadata dumping
(169.254.169.254 secrets), NO lateral movement, NO port-sweeping.** One probe, one record, then stop.

**R5 · Token binding/scope (secondary, non-IDOR, A-only).** With a token minted for url X: (a) replay it on
the (B) GET for a DIFFERENT own url Y — does it download Y? (token not url-bound). (b) Attempt a mint with
the `auto` cookie but **no** `PHPSESSID` — does it 201? (code says it should refuse). (c) Note token entropy
(are two mints for the same url identical/sequential/predictable?).

## 4 · Oracles (deterministic — validator will re-observe)
- **SSRF:** an inbound request at `$OOB` whose source IP ≠ operator egress, correlated to the exact mint req
  (unique `<rand>` marker). DNS-only hit = reachability; HTTP hit = full fetch.
- **Host-enforcement:** 201-with-token vs 4xx on the R1 foreign-host body (single-variable delta from R0).
- **Token binding:** cross-url token reuse succeeds/fails; no-PHPSESSID mint 201/refused.

## 5 · Floor / integrity
- Operator fires every request; proxy on; raw req+resp + collaborator logs → `evidence/download-tokens-ssrf-2026-12-10/`.
- OOB token is unique + non-sensitive. **Stop the instant the oracle fires** (one proof, no repetition).
- **Do not** pursue the entitlement/cross-user-download angle (operator-dropped IDOR) — if R2 shows "minted
  but not fetched", record `refuted (no server-side fetch); entitlement angle = dropped` and stop.
- No metadata exfiltration, no internal enumeration beyond a single safe reachability proof (R4), no lateral movement.

## 6 · Hand back to orchestrator
R0 success shape (201 + token) · R1 verdict (host enforced server-side? y/n) · R2/R3 collaborator result
(SSRF confirmed/refuted + evidence path) · R5 token-binding notes · disposition
(`confirmed` / `refuted` / `blocked-by-control`) for write-back to the arsenal (SSRF card + T-0012) and memory.
