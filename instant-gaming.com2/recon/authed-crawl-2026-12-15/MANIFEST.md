# authed-crawl-2026-12-15 — operator-driven browser crawl (AUTH-CRAWL A1/A3/A4)

Status: READY, waiting for the operator's crawl.
- Identity: A = gamer-10288f3 (mail.tm label A-attacker). IG password store `execution/.ig-accounts.json` is MISSING,
  so the operator resets A's IG password and keeps the new one; Claude reads the reset/new-device mail from A's mailbox.
- Chrome default profile is logged into a NON-test IG account (`adnnin`). Crawl must run in an isolated profile/window
  logged in as A. Preflight STOP otherwise.
- Capture: DevTools Network (Preserve log + Disable cache) → Export HAR (sanitized) → `raw/<label>.har`.
  Backup: Claude pulls Chrome's network log for the MCP tab group.
- Harvest: `python3 -I har_harvest.py out raw/*.har` → out/{endpoints,requests,params,verbs,hosts,resp-headers}.tsv,
  cookies.txt, bodies/{js,json,html}/ (in-scope only, deduped, secret values masked).

## Result of crawl #1 (operator, as operator-owned `adnnin`, ended ~12:05Z)
- **Capture FAILED.** The Claude-in-Chrome network log was empty at pull time despite tracking being armed at 11:57Z and the tab
  navigating afterwards (it's unreliable as a primary capture). No DevTools HAR was exported. Only salvage:
  - `raw/page-snapshot-partnership-2026-12-15T1157Z.md` (script/tag list of /en/partnership/)
  - ~/Downloads side effects of the crawl (left in place, NOT copied — they carry the operator's own payout PII):
    `auto_invoice_partner_20261019-32262.pdf`, `auto_invoice_partner_20261124-32900.pdf` (each downloaded 2x), `qrcode (1).png` (not decoded).
- **Net-new fingerprint:** invoice PDFs = TCPDF 6.11.2 → 6.11.4 (pdfinfo only). Fills the "engine unknown" gap in the
  invoice-PDF injection lead (journal 2026-12-10 #37). `adnnin` is a funded partner account, so that lane is no longer blocked
  on "needs a funded payout". BUT any test means changing payout identity on a real-money account → explicit operator approval only.
- **Next:** redo the crawl with DevTools Network open (Preserve log + Disable cache) → Export HAR → raw/*.har → har_harvest.py.

## Zero-effort capture (added 2026-12-15 after crawl #1 failed)
`./crawl.sh` (engagement root): starts mitmdump on 127.0.0.1:8089 (TLS interception ONLY for in-scope IG hosts via allow_hosts;
everything else passes through untouched) + a dedicated Chrome (`.crawl-chrome-profile`, persists the login; mitm CA trusted by
SPKI pin for that profile only, QUIC off). Operator browses, closes the window → HAR → `har_scrub.py` (cookies/auth/Referer
query/secret form+JSON fields redacted in place) → `har_harvest.py` → `recon/authed-crawl-<date>/out-<ts>/`.
Tested end-to-end on example.com (no target traffic): TLS ok, HAR written, synthetic secrets 0 left.

## Claude-driven mode (2026-12-15 12:18Z)
`CDP_PORT=9333 ./crawl.sh` (background task) → same recorder + localhost DevTools port. Claude drives the IG tab with
`python3 -P recon/authed-crawl-2026-12-15/cdp.py {tabs|nav|eval|text|links|shot}` (selects the instant-gaming.com tab only;
never types credentials). Live stream: `raw/crawl-20261215T121827Z.flows` (read with `mitmdump -nr`). Verified 12:20Z:
84 GET + 7 POST www, 39 gaming-cdn, 7 tk., 1 fb-analytics recorded; Google sign-in passes through unrecorded.
