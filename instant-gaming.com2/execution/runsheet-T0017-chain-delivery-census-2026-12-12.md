# Runsheet — T-0017 chain delivery census: "JS on any *.instant-gaming.com origin" (2026-12-12)

DESK cross-application only (CLAUDE.md arsenal rule 4) — built from today's deep-recon artifacts, zero new traffic.
Owner of the T-0017 live work: the parallel sibling session (`~/Targets/instant-gaming.com/notes.md` "2026-12-12 PM — passkey_login
forged-assertion batteries"): server-side **R10c CONFIRMED** — `passkey_login` accepts assertions whose `clientDataJSON.origin` is
`https://news.instant-gaming.com` (host-suffix check). Chain rung 3 is BLOCKED on a JS-execution primitive on any `*.instant-gaming.com`
origin. This census answers "which origins could provide one?" using the complete host inventory from
`recon/deep-recon-2026-12-12/` (round 1 + round 2: 113-name DNS sweep, all live hosts fingerprinted).

Note: rpId = `instant-gaming.com`, so only origins under that registrable domain count. igstaff.com, ig.team, gaming-cdn.com,
fb-analytics.com and instant-gaming.gg are DIFFERENT registrable domains ⇒ irrelevant to this chain.
Note: an XSS on www (or auth, same app) is already ATO by itself — T-0017 matters for the OTHER subdomains.

## Census (every serving *.instant-gaming.com origin)
| Origin | What it serves | Gate | Known JS-exec primitive | Prior |
|---|---|---|---|---|
| **news.** | Nuxt 3 SSR app — **no CSP**, no HSTS | none | none proven. Refuted: comment body/nickname v-html (escape-first linkify; nickname strip_tags). Latent: `DiscordChannel :href` no scheme check (`news_DeRZWLsq.js:2446`) but fed by staff CMS `discord_channel_url`. **Open: S09 CSPT** — `articles/${route.params.id}` (`DeRZWLsq.js:2507`), `categories/${slug}` (`CUxUMl8_.js:84,104`) → responses feed innerHTML (`html_content` :1315, `review.html_summary` :1344, `text_preview` `B0BJBb9y.js:1162`) | **★ best candidate** — origin already proven accepted (R10c) |
| auth. | same PHP app as www (subset build) | none | same classes as www (refuted) | n/a (www-equivalent) |
| tk. | Wizaly vendor (CNAME wizaly.net, nginx/AWS): tag JS only; `_debug.js` 404 (31 IA captures) | none | none (tag executes on the *www* origin, not tk; T-0005 patched) | low — would be a Wizaly bug |
| consent-api. / consent-api.staging. | Google App Engine (IG): `GET /` 200 0 B; POST-JSON recorder; staging ungated, same app | none | none (11-req verbose battery = 0 bytes) | low |
| api. / api.staging. | Symfony `/api/*` JSON backend; CF challenge at root | partial | none (JSON; mailgun webhook HMAC enforced, sibling 12-06) | low |
| search. | Typesense proxy, `application/json` only, ACAO www | none | none | low (only a JSONP/HTML error route would change this) |
| email.email. / email.n. / email.news. / email.test-email. | Mailgun tracking (Go 404 router, signed `/c/` redirects, `/o/` pixel) | none | none (forged `/c/` → bare 404) | low |
| o1.n3. / o1.news. | SendGrid tracking IP 167.89.51.161 | none | none known | low (not probed) |
| staging. / staging-news. / auth.staging. | IG-ACP Basic gate (covers static assets) | Basic | n/a | gated |
| `*.staging.` (wildcard) | CF catch-all 404 (9 B) | — | none | dead |
| **`*.staging-news.` (wildcard — NEW 12-12)** | DNS wildcard → CF; **HTTP never requested** | ? | ? | **unknown** — if the origin's default vhost serves an app (e.g. ungated staging-news) on arbitrary labels, that is new attack surface on a *.instant-gaming.com origin |
| clutch. | Go JSON API (Railway) | CF blocks our source | n/a | blocked |
| ads. | Apache 403 | 403 | n/a | gated |
| fps. / ig-httpd.ig.ig-prod. | CF 526 / 523 | — | none | non-serving |
| servers. | parked (no A, TXT `-all`; was S3/CloudFront Flutter app) | — | none | dead |
| Dangling DNS | **113 names swept, 0 dangling** | — | subdomain-takeover delivery **refuted today** | — |

## Staged next steps (operator-fires; nothing fired here)
1. **S09 gadget hunt (desk first, then ≤3 benign browser navigations via Burp):** from `recon/deep-recon-2026-12-12/analysis/other/`
   enumerate every same-origin news JSON route the traversed `articles/<id>` / `categories/<slug>` fetch could be redirected to, and
   check whether any response places attacker-influenced text where the sink reads it (`content.article.html_content`,
   `review.html_summary`, `content.hits[].text_preview`). Only a gadget whose user-controlled text lands under those exact keys turns S09
   into news-origin XSS. Benign marker only; never `alert()`.
2. **`*.staging-news` wildcard control:** ONE GET to a random label (e.g. `zq9x7k2q.staging-news.instant-gaming.com`) through Burp to see
   what the origin serves on an arbitrary label (CF 404 vs app vs 401). Scope note: a random label is "guessing-only" — operator decides.
3. Everything else above = low prior; no action unless new evidence (e.g. a Mailgun/SendGrid/Wizaly HTML route) appears.

Kill switch for the chain: no JS primitive on any listed origin ⇒ R10c stays a Low defense-in-depth finding (exact-origin allowlist fix).
