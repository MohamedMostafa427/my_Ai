# MANIFEST — change-watch (deep recon) 2026-12-16

Operator ask (chat): "do deep recon /recon /bb-doctrine-recon".
Posture: passive recon is proven-exhausted across ≥3 independent fresh-context passes (12-12, 12-14, 12-15),
all 0 net-new. Doctrine + memory forbid re-running exhausted breadth without NEW evidence. So this pass is a
**change-watch**: detect only what redeployed / newly resolved / newly archived since the 12-15 baseline.

## Floor / evidence integrity
- **Live stream = built-in browser pane (isolated, logged-out, no personal session).** Single homepage load of
  `https://www.instant-gaming.com/en/` (no CF challenge) + same-origin `fetch(..., {credentials:'omit'})` of the
  30 `/min/` bundles to read sizes/sha. GET-only, static assets, ~30 tiny fetches spaced ~120ms, generic UA.
  No cookies, never `/en/user/*`, never clutch, no payloads, nothing fired. Recon exception only.
- **Passive stream = third-party only** (bb-osint-recon subagent): certspotter + hackertarget/rapiddns/urlscan +
  (attempted) IA CDX. Zero packets to any target host. Raw under `passive/`.
- The changed bundle persisted at `live/ig-igv2-js-en-partnership-3516b901.js` is a baseline+substitution
  reconstruction whose sha256[:16] was asserted == the live-observed `c0df7e7ac8a0127a` (byte-identical to live).

## Streams
| Stream | Result | Raw |
|---|---|---|
| Live JS redeploy/drift vs `?v=04f86024` | **REDEPLOY CONFIRMED** `04f86024`→`3516b901`; 29/30 bundles byte-identical; **1 changed: `partnership`** | `live/hashes-3516b901.tsv`, `live/partnership-diff.txt`, `live/ig-igv2-js-en-partnership-3516b901.js` |
| Passive subdomain/CT delta vs union-113 | **0 net-new in-scope hosts, 0 takeover candidates** (certspotter 5 apexes + pDNS). `*.staging-news.instant-gaming.com` wildcard SAN only (not a concrete host). crt.sh skipped→certspotter substitute. | `passive/certspotter-all.txt`, `passive/pdns-all.txt`, `passive/set-diff.txt`, `passive/SOURCE-STATUS.txt` |
| Passive archive-recency delta (from=20261214) | **UNREACHED** — web.archive.org CDX host-blocked in this env (not transient). Honest gap, not a clean negative. | — |

## Bottom line (adversarially verified)
The www app **redeployed** since 12-15, and the **sole code change in the whole deploy** is one 3-byte
client-side expression in the `partnership` bundle's partner payment-transfer gate:

```
- canTransferMoney(){return null!==this.$root.partner.tfa_secret||window.hasTransferMoneyPermission;}
+ canTransferMoney(){return this.$root.partner.is_tfa_enabled      ||window.hasTransferMoneyPermission;}
```

Proven single-edit: reversing it on the live bundle reproduces the exact baseline sha `7d05f434d64f1561`;
`tfa_secret` is now referenced nowhere in the live bundle.

- **Zero net-new attack surface** — no new verb/endpoint/param; sink set unchanged (`.html(`=2, no
  innerHTML/eval/@js:/igSanitizeHtml); partner tokens (switchPartner, downloadPartnerInvoice, paymentId,
  userId) unchanged.
- This is a **defensive hardening**: the client stopped reading the raw partner TOTP secret to gate the
  money-transfer modal, now reads boolean `is_tfa_enabled`. Implies the server partner bootstrap stopped
  shipping the raw `tfa_secret`. Client gate is server-enforced regardless → not a finding.
- **No finding. No new live lane.** 

## Residual (near-nil EV, operator/B-gated — do NOT fire now)
One authed-partner check worth adding to the B-gated runsheet: confirm current prod `window.partner` no longer
exposes raw `tfa_secret` to the logged-in partner. If the OLD build leaked it, that was self-exposure of the
partner's OWN TOTP seed (Low/Info) and is now **remediated-upstream** (un-demonstrable on current prod). Not
worth a dedicated session.

## Carry-forward (completeness only)
- Archive-recency delta unreached (IA CDX blocked). To close: operator runs
  `curl -s 'https://web.archive.org/cdx/search/cdx?url=instant-gaming.com&matchType=domain&from=20261214&output=text&fl=original&collapse=urlkey'`
  and feeds output back. Low EV (last full CDX pass = 0 net-new across 971,340 URLs).
- New baseline for next change-watch: www `?v=3516b901`, partnership sha `c0df7e7ac8a0127a`, host union still 113.
