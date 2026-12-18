# Fingerprint — instant-gaming.com2

> ⚠️ SEEDED from the verified sibling `~/Targets/instant-gaming.com/fingerprint.md`
> (assembled 2026-07-31 from existing artifacts). These are PRIOR observations of the
> same target — **RE-VERIFY live** before relying on any of them; a stack can drift.
> Drives the arsenal routing table (match-on-sight) + the bb-rules retrieval join.

## Stack / observations (inherited — re-verify)
- **Server / headers:** www origin = **Apache** directly behind CF (stock 405/400/404 pages, ServerSignature Off, Allow lists TRACE; verified 2026-12-15). nginx/1.29.4 was seen on clutch/api only, never on www; Cloudflare AS13335 fronts every apex; PHP 8.5.7 (seen on igstaff, not www).
- **Cookies:** `PHPSESSID` (CF-client-IP-bound, ~2–3 min life, origin-direct→302); `auto` remember-me (single-use rotating, theft-detection); CSRF `ig-usid` (www) / `ssid` (news/Nuxt).
- **JS bundles / frameworks:** Vue (www, compiled); Nuxt (news, separate bundle+session). ~47 client verbs; 7 server-only auth verbs (zero overlap).
- **Vendors / third-party tags:** New Relic appID 6048502 (IG ownership fingerprint); Rollbar (public token); GTM; Wizaly (`tk.`→wizaly.net); Mailgun (`email.n.`); Discord integration.
- **Notable URL shapes / endpoints / params:** verb dispatcher `?process=<verb>` (form-encoded, exact-match); client `eval()` sink via `?wiz_product|esv_product|utm_product=@js:…` (www, unauth, 1-GET, no CSP) — **already a FILED P1 (f13100531)**; `switchPartner&userId` (partner BOLA lead, B-gated); markers `uFlex`, `psv1`; 8-digit user IDs.
- **Internal tooling:** GitLab EE 18.11.x (`gitlab.ig.team`==`gitlab.igstaff.com`); Rancher v2.8.5/k3s (`rancher2.ig.team`); Metabase (`metabase.igstaff.com`). All off the IG-ACP perimeter, CF-fronted.
- **PDF generation (2026-12-15, operator crawl):** partner invoices `auto_invoice_partner_<YYYYMMDD>-<5-digit seq>.pdf` are **TCPDF** (6.11.2 on 2026-10-19 → 6.11.4 on 2026-11-24, so the library is kept current). Author `Aliasing DMCC`. Invoice number is a global sequential counter (32262→32900 in ~5 weeks). The PDF appears generated once at payout and re-served on later downloads.
- **Order invoices (2026-12-15):** `GET /en/my-orders/?order=download_invoice&order_id=` is regenerated per request, Producer **TCPDF 8.92.1** (tc-lib line). Partner invoices: 302 → presigned S3 `com.instant-gaming.partners-files` (eu-central-1), key `<paymentId>/auto_invoice_partner_<date>-<id>.pdf`. A stock Apache 405 page suggests Apache behind nginx.
- **Tenancy:** customer (www) / partner-affiliate / staff (igstaff ACP + ig.team, gated by IG-ACP 401).

## Retrieval tags

```
php  nginx  vue  nuxt  cloudflare  self-hosted-bounty  e-commerce  game-keys
verb-dispatcher  form-encoded  session-cookie  remember-me-token  totp  webauthn
multi-origin  staff-portal  partner-tenancy  gitlab-selfhosted  wizaly  mailgun  discord-oauth
tcpdf  pdf-generation  aws-s3  apache
```
> ^ bb-rules reads the first fenced block under this heading.

## Known-exhausted surface (inherited — do NOT re-fire without new evidence)
Unauth surface · `process=` router fuzzing / LFI · JWT forging · SSO redirect chain (exact-host
allowlist enforced) · password-reset `user_id`↔`hash` binding · web cache deception (remediated
estate-wide 2026-07-14) · JS distinct-code surface (~97% pages reuse existing bundles).

**news `/en/api/*` (recon'd 2026-12-10, `recon/news-api-2026-12-10/`):** backend = **PHP** (PHPSESSID on
every news-API response) behind the Nuxt SSR frontend, CF-fronted. Top-level resources
(`init/home/stories/reviews/guidelines/privacy/terms`) = **content-only / closed**; `/en/api/init` now
**200** (was 404 sibling-era) serving `env:prod` + category table + `ssid` per-session nonce +
`user_permissions:null`, **no secrets**. `error_log`/`access_log` 403 = **CF keyword block, not a file
oracle** (random → origin Smarty-404). Net-new **SSO** endpoint `/<lang>/api/authentication/login?sso_token=`
(ex-APK, journal #21) = **UNTESTED**, top news lead.
