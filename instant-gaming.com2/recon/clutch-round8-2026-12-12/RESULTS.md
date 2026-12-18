# clutch ROUND-8 — Lane-0 liveness probe (2026-12-12)

**Target:** clutch.instant-gaming.com (single in-scope host)
**Operator decision (AskUserQuestion, 2026-12-12):** "Fire liveness probe (Recommended)" — ONE benign GET to test whether the
Cloudflare block from Round-7 has expired; if restored, run net-new lanes at ≥2 s pacing.
**Proxy:** **Burp Suite** (java pid 7011) on `127.0.0.1:8080` — NOTE this session it is Burp, NOT Open Suite/ZAP
(Open Suite was down). Self-check `GET http://burp/` through the proxy → `200` 1370 B in 12 ms (Burp's own page, never
leaves the box) ⇒ pass-through, intercept not holding requests.
**Fire template:** `curl -x http://127.0.0.1:8080 -k -sS --max-time 20 -D <f>.hdr -o <f>.body <url>` — default curl UA,
no UA / TLS / header manipulation of any kind.

## What fired (1 request to the target, total)

| # | ts (UTC) | request | result |
|---|---|---|---|
| 01 | 2026-12-12T13:25:07Z | `GET /v1/auth/providers` | `403`, 5668 B, `server: cloudflare`, `cf-ray: a68d0da38997e22c-MRS`, `__cf_bm` set, **NO `x-railway-*` / `x-hikari-trace`** → origin never reached |

Known-good oracle for "restored" (from Round-5/6): `200` + `{"google":false,"discord":true,"steam":false,"passkey":true}`
+ `x-railway-request-id` + `x-hikari-trace: cdg1.*`. Not observed.

## Classification (local analysis of the saved body — zero extra traffic)

- **Page type = generic Cloudflare WAF block** — `data-translate="block_headline"`, "Sorry, you have been blocked … This
  website is using a security service to protect itself from online attacks. The action you just performed triggered the
  security solution." NOT the owner-IP-ban page (errors 1006–1008), NOT rate-limit (1015 / 429), NOT an interactive
  challenge (no Turnstile / `cf-mitigated: challenge`).
- ~~**Zone-level** … very likely covers ALL IG hosts~~ — **CORRECTED same day: the block is CLUTCH-HOST-SCOPED.** A sibling
  session's proxied `GET https://www.instant-gaming.com/…` at 13:33:24Z returned `200` 318 KB from IG's PHP origin
  (`PHPSESSID`, `x-ig-cacheable`), cf-ray `a68d19c558c6e242-MRS` — same proxy type (`200 Connection established`), same CF
  PoP, 8 min after this clutch `403` (`recon/giveaway-christmas-2026-12-12/live1.hdr`). The "unable to access
  instant-gaming" text and the zone-wide `__cf_bm` cookie domain are just CF's zone-level template, not proof of
  zone-wide application. ⇒ a **hostname-scoped rule on clutch**, consistent with a deliberate rule added ~18:50 UTC
  2026-12-11.
- **Benign request** (no payload, no query) ⇒ the block is **source-keyed** (who is sending), not payload-keyed.
- **Egress IP CHANGED since Round-7** (different IPv4 range; consistent with dynamic ISP reassignment; values deliberately
  NOT recorded) **and the new IP was blocked on its FIRST benign request.** ⇒ this is **NOT a per-IP, auto-expiring bot
  flag.** It survives an IP change, so it is keyed on one of: (a) the client fingerprint CF sees (Java TLS stack of the
  Burp/ZAP proxy + `curl/*` UA → bot-management "automated"), (b) the ISP ASN / region, or (c) a deliberate program-side
  WAF rule. Distinguishing these would need more probes — NOT fired (one-probe authorization; extra probes only feed the flag).
- **Duration:** first seen 2026-12-11 18:53 UTC → still active 2026-12-12 13:25 UTC ⇒ **~18.5 h**.
- The page template differs from Round-7 only in Ray ID, the click-to-reveal IP, and the `__CF$cv$params` timestamp token.

## Disposition

- **BLOCKED-BY-CONTROL — persisting and source-keyed.** Origin unreached.
- Every net-new lane (Round-7 runsheet Lanes A–F) and the `channel`-SQLi WAF-bypass matrix remain **UNREACHED — not
  refuted.** No clean-negative claim is made for any of them.
- **The Round-7 resume path "wait for the 1020/bot-fight flag to auto-expire" is now INVALIDATED** (survived ~18.5 h AND
  an egress-IP change).
- **NOT bypassed, NOT routed around.** Switching client stack (browser / TLS / JA3 / UA) or rotating IPs *in order to slip
  past this block* = bot-detection evasion → Floor-barred and globally prohibited, in-engagement or not. No tool, wrapper or
  subagent was used to get around it.

## Legitimate resume paths (operator / program decision)

1. **Contact IG through the support form** (`https://www.instant-gaming.com/en/support/` — the program's ONLY intake
   channel): state authorized VDP testing of clutch.instant-gaming.com, cite the Ray IDs (`a68d0da38997e22c-MRS`,
   `a687c9339bd09818-MRS`), ask whether the block is intentional, and request allowlisting of the testing source or a
   testing header. This is the standard, correct researcher move when a program's WAF blocks authorized testing — and the
   only path that is both legitimate and likely to work.
2. **Program-sanctioned origin-direct** (same channel): owner-supplied origin + Host / bypass secret = authorized, not evasion.
3. ~~(informational www check)~~ — **answered by a sibling session:** www is reachable from the same source ⇒ the rule is
   scoped to clutch. Mention this in the support request (draft: `execution/ig-support-request-clutch-2026-12-12.md`).

## Evidence

- `fire/00-burp-selfcheck.{hdr,body}` — Burp's local page (no target traffic).
- `fire/01-lane0-providers.{hdr,body,meta}` — the single probe (`meta` holds the UTC fire time + curl summary).
- ⚠️ **The `.body` files contain the tester's own egress IP** inside Cloudflare's click-to-reveal span → **REDACT before
  sharing anywhere** (report, ticket, paste).

## Integrity (G-Tripwire)

- 1 request to the target, in-scope host only, via Burp, no payload, no retry, no evasion, no credential used.
- No oracle fired (nothing to stop-after). No finding claimed.

---

## Round-8b — desk sweep, raw-evidence verification, OSINT (later 2026-12-12)

**Desk sweep** `wf_90c282bd-e6e` (5 lenses: go-stdlib / api-twin / edge-cache / authed-ready / installer-acq + an
adversarial pruner; resumed once after a checkpoint failure). 53 hypotheses → **22 kept / 32 killed**. Integrity
audit: 14 agent transcripts, **0 network-capable tool calls** (WebSearch for public research only). Result persisted
raw: `desk-sweep-wf_90c282bd-e6e.json`.

**Orchestrator verification against raw evidence (the finder never confirms its own claims):**
- **Round-7 ★ Lane A (`/api/*` twin) — REFUTED on disk.** `dirsearch-GET-root-apiroutes.txt` requested `/api/me`
  (wl 336), `/api/v1/me` (3047), `/api/auth/signup` (61315), `/api/auth/providers` (1978), `/api/notifications` (2291),
  `/api/updates/check` (1212), `/api/shares` (116630) → all filtered as route-miss, while POST-only
  `/v1/auth/{login,refresh,logout}` appear as `405 134B` in the same scan; 0×429, 0 CF blocks (all 370 403s =
  `/v[12]/user*` + `*_log`), reached wl line 363,663/364,056. `/api/games/search` = same app (same envelope,
  request_id format, worker `cdg1.e9jw`). Residual 1-request closure staged (round-9 3a).
- **Rank-1 channel oracle verified** (`clutch-invite-2026-12-10/fire5/`): beta/dev → `200 140B "channel":"stable"`;
  canary/internal/nightly → `404 113B unknown_channel` (lookup, not validator).
- **Rank-2 baselines verified:** signup no-code `403 169B`, login `401 125B`, unknown field `400 136B invalid_json`
  (message never names the field); privileged fields never sent in any fired body.
- **Corrections:** route-miss = `404 100B` JSON (19 B only under `/pages/assets/`); `Allow` never includes HEAD + JSON 405
  ⇒ "Go 1.22 ServeMux" unsupported (custom dispatcher; Go version unknown); pruner **over-killed** Lanes C/D/E — 10
  paths + 5 well-known files were never requested on clutch → round-9 Batch 3 (unreached, not refuted).

**OSINT — installer acquisition (zero IG traffic, `osint/`): CLOSED, clean negative.**
- Wayback CDX: `clutch.instant-gaming.com/*` → **0 captures**; prefixes `gaming-cdn.com/{clutch,download,downloads,
  releases,updates,update,files}`, `www.gaming-cdn.com/clutch`, `www.instant-gaming.com/{clutch,en/clutch}` → 0
  (`gaming-cdn.com/app*` → one 2023 `app-ads.txt` 404, noise). Domain-wide regex queries → 504 (server-side).
- CommonCrawl: "No Captures found for: clutch.instant-gaming.com/" in CC-MAIN-2026-25/-30/-34/-43/-47; -39 = 504 (unreached).
- CT: certspotter IG pagination complete (100 + 16 issuances; nothing net-new — the 12-10 pull WAS truncated at the
  100-row cap); gaming-cdn.com 30 issuances (`*.gaming-cdn.com`, `*.staging.gaming-cdn.com`, apex, www) — wildcard certs
  hide any download host. crt.sh → 404 (unavailable).
- ⇒ No crawler ever archived clutch (closed beta, no inbound links) — consistent with the round-2/4 zero-footprint OSINT.

**Deliverables:** `execution/runsheet-clutch-round9-2026-12-12.md` (supersedes round-7) ·
`execution/ig-support-request-clutch-2026-12-12.md` (draft; operator sends) · arsenal M-0002 / T-0010 / M-0003
`## Live results` += 2026-12-12 "REFUTED (this surface)".
