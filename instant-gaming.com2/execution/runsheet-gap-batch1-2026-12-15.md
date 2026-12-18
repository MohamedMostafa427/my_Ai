# RUNSHEET: WSTG gap batch 1 (logged-out), 2026-12-15

Source: `recon/wstg-gap-audit-2026-12-15/AUDIT.md` §2 items 1, 3 and 4 (each gap verified on disk, §3).
**Staged only. Nothing in this file has been sent.** The operator fires every rung, one at a time.

- **Hosts:** `www.instant-gaming.com`, `news.instant-gaming.com`. Both are in scope (live.json `in_scope[0]`, `confirmed:true`). No other host.
- **Identity:** none. Logged out, no cookies sent or kept (curl). There is no CDP window and no A/B/D session.
- **Budget:** 12 unconditional GETs + up to 3 conditional = **at most 15**. All GET, all public, read-only.
- **Pace:** ≥ 2 s apart (the helper enforces it).
- **Stop rule:** a CF challenge (`cf-mitigated: challenge` / "Just a moment") or a CF block → stop that rung. Never evade: no UA/IP/TLS change, no retry loop. At most, re-run that single rung once as an in-page `fetch()` in the logged-out built-in browser pane, as any visitor would.
- **Fire:** `execution/fire_anon.sh <RUNG>` → `evidence/gap-batch1-2026-12-15/<ts>-<RUNG>.{hdr,body}` + `log.tsv`. Set-Cookie values are redacted in the saved headers.
- **Read results (desk):** `python3 -I execution/analyze_batch1.py` applies the oracles below.

## 1. Block D: robots-hidden partner docs (AUDIT item 1, WSTG-INFO-03)
robots.txt:67-69 disallows `/*/docs/api`, `/*/docs/guidelines` and `/*/docs/banners`. The partnership page links `/en/docs/banners/`. None of the three has ever been fetched.

| id | request | oracle (written before firing) | stop / next |
|---|---|---|---|
| D0 | `GET /en/docs/zzigqa7d1/` (random sibling) | **Baseline.** Expect IG Oops 404 (~5.7–6.8 KB) or a redirect. D1–D3 are judged against this | CF challenge → stop the block |
| D1 | `GET /en/docs/api/` | **200 page that differs from D0** documenting a partner/affiliate API (endpoints, auth scheme, key format, base host) = net-new entry points → save, read, route through TRIGGERS. Same shape as D0 = dead | 302 to login → §3 |
| D2 | `GET /en/docs/guidelines/` | same oracle (expect brand/affiliate guidelines; look for API or host references) | same |
| D3 | `GET /en/docs/banners/` | same oracle (expect banner embed docs; look for `/api/banner/partner/*` params and the partner-id format) | same |

## 2. Block N: news `api/init` debug toggle (AUDIT item 3, WSTG-CONF-02)
Planned on 12-10 (`notes.md:253`, journal line 24) and never sent. Baseline from 12-10: `recon/news-api-2026-12-10/api-init.body` (env:prod, categories, ssid nonce, user_permissions:null).

| id | request | oracle | stop / next |
|---|---|---|---|
| N0 | `GET news /en/api/init` | **Fresh baseline**; the analyzer diffs its key tree against the 12-10 copy (detects drift) | CF challenge → stop the block |
| N1 | `GET news /en/api/init?debug=1` | Extra keys, `env` ≠ prod, config, stack or timing info vs N0 = **debug toggle**. Equivalent to N0 apart from ssid/nonce = **refuted** | toggle → STOP, save, hand to the validator. Do not explore further params |
| N2 | `GET news /en/api/init?env=dev` | same | same |
| N3 | `GET news /en/api/init?debug=true` | same | same |

## 3. Block W: www `.well-known` (AUDIT item 4, WSTG-INFO-03)
The sibling dirsearch showed AASA (200, 267 B) and assetlinks (200, 418 B), but no bodies were saved. webauthn and change-password have never been checked.

| id | request | oracle | next |
|---|---|---|---|
| W1 | `GET /.well-known/webauthn` | JSON `origins[]` naming any non-www origin = input to the T-0017 passkey/rpId hypothesis (**hypothesis only, not a finding**). 404 = none | — |
| W2 | `GET /.well-known/apple-app-site-association` | `applinks` paths = deep-link routes into the iOS WebView → INFO-06 feed; compare with the routes in `recon/mobile-2026-12-10/` | — |
| W3 | `GET /.well-known/assetlinks.json` | package names + cert fingerprints; must match `com.instantgaming.*` from the APKs. An unexpected package = note it | — |
| W4 | `GET /.well-known/change-password` | 302 → password-change page = well-formed; record only | — |

## 4. Conditional: gated docs (only if D1–D3 redirect to login)
**D1b–D3b:** the same GET, read-only, made by simply **browsing** to the page in a logged-in window. Use identity A (CDP 9333, non-partner) first. If the page is partner-only, viewing it as `adnnin` (B) is a crawl-type page view, not a fire. Per memory, adnnin is "crawl OK, no fires". **Operator decides** whether that view is acceptable. No form submits, no API keys generated.

## 5. Already refuted: do not fire
news `error_log`/`access_log` 403 (CF keyword block) · `init` disclosure without a toggle param (12-10 clean) · source maps · `.git`/`.env` · origin-direct. See AUDIT §4.

## 6. Afterwards
Run the analyzer, then I write the dispositions (confirmed / refuted / blocked-by-control) to `hunt-memory/journal.jsonl` and MEMORY. Any survivor goes to a fresh `bb-validator`.
