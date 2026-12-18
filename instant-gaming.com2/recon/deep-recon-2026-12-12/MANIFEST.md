# MANIFEST — deep recon + JS collection, round 1 (2026-12-12)

Operator ask (chat): "lets deep recon on ig then collecting js". Workflow `wf_a668054d-725` (9 agents).
Full structured result (all verdicts, leads, gaps): `analysis/RESULT-round1.json`.

## Floor / evidence integrity
- **Live traffic: 146 GETs total** — www 103 (cap 110) · news 28 · auth 8 · tk 2 · igstaff 2 · www.fb-analytics 1 ·
  auth.staging 1 · metabase.igstaff 1. All via Burp `127.0.0.1:8080` (http://burp/ checked first), ≥2 s spacing,
  one at a time, no cookies/auth, GET only. www stage ran first, other hosts after (one stream on the CF zone at a time).
- **Zero Cloudflare blocks/challenges/429s.** clutch.instant-gaming.com NOT contacted (source-blocked, see memory).
- Passive stages: zero target traffic (aggregators, CT, IA CDX, public DNS resolvers only).
- Third-party PII in archive output (8 IA captures of `?action2=newsletter_unsubscribe&email=…&uSid=…`, old phpBB sids)
  was **redacted in place** (raw archive files are therefore not byte-exact). Post-run scan: no user emails on disk.
- Not run: authenticated browser crawl — operator Chrome is not routed through Burp (memory `browser-burp-routing`).

## Layout
| Dir | What |
|---|---|
| `passive/subs/` | subdomain delta (subfinder -all, crt.sh JSON + **crt.sh Postgres replica**, certspotter, hackertarget, rapiddns, urlscan) + DNSSEC-NSEC classification. `MANIFEST.md` inside. |
| `passive/archive/` | IA CDX / gau / waybackurls / urlscan delta vs 12-10 `all-urls.txt`; `raw/cdx-www-min.txt` = 23,648 historical `/min/` URLs (5,013 builds). |
| `baseline/` | prior-knowledge baseline: `prior-js.tsv`, `prior-verbs.txt` (111 verbs), `prior-action2.txt`, `prior-endpoints.txt`, `prior-hosts.txt`, `www-bundle-candidates.txt` (40 names), `other-js-candidates.txt` (326). |
| `live/www/` | 16 pages (html+hdr), 45 JS (`js/INVENTORY.tsv`), 28 `.map` probes (all IG-origin 404), `requests.tsv`, `pages/script-refs.tsv`. |
| `live/{news,auth,tk,igstaff,cdn,hosts}/` | news full Nuxt build (23 chunks, BFS closed), auth page+JS, Wizaly tag, gate re-checks. `requests-other.tsv`. |
| `analysis/www/`, `analysis/other/` | beautified JS, verbs.tsv (89 verbs www), endpoints.tsv (219 www / 233 other), sinks, secrets (0 real), GTM container dissection (`www/gtm/`), diffs vs prior copies (`changes/`). |

## Delta vs prior knowledge (verified by an independent adversarial pass — 77 claims, 0 unverified)
**Hosts:** 0 net-new live hosts. 4 net-new CT names (`bastien-network-tmp`, `divi`, `footest` = 2024 test certs, NSEC says
nonexistent; `_dmarc` = TXT only). 0/54 change-watch names revived. New DNS facts: zone is DNSSEC compact-denial → 16 prior
"NODATA" names proven nonexistent, 3 exist without A (n, n3, servers); `*.staging-news` is a CF wildcard (new);
`*.int.igstaff.com` wildcard cert but no public DNS. crt.sh JSON API was degraded for instant-gaming.com (prior CT pass incomplete).

**JS (www):** 45 files — 16 new to corpus, 12 changed, 17 same. Absent: contest, faq, privacy, prod, promo_page, terms,
tutorials, userLibrary, blog, dailyDeals, landing_pages (loader now returns **0 B** — no longer distinguishes unknown vs empty).
- New bundles: `recap` (public share-link mint), `userFriends`, `giftCard` (461 B), first-party GTM proxy `/obh8/` (GTM-K27NW62 v101 + service worker), vendor libs.
- Changed: main (+48/-11, search client `toAlgoliaHit→toHit`), supportThread (+57/-23, server-driven markdown media handlers,
  client size gate), discordBot (`redirect=`→`redirect_to=`, guild_id now via IG `/user/connect/discord`, client-built Discord
  authorize URL removed), userFriends/user_profile (`getUserGames`, toggle_feedback_ban UI), historyDetails (discord_channel_url,
  fancybox src hardening), account (Algolia Places removed), banner partner loader (content only).
- **Net-new verb: `getUserGames`** (POST `/{lang}/user/{handle}/` `{process,page,usid}` → `{success,html,hasMore}`, html `.append`ed). Verb total 89 (www).

**JS (other):** news = same build as 12-10 (entry unchanged) but **13 route chunks never collected before** (coverage gap, not drift);
new `DiscordChannel` component binds `:href` with no scheme allow-list (news sends no CSP). auth main = www main minus cart/report
blocks (8 verbs, all known). Wizaly tag = patched build (Last-Modified 2026-08-19), T-0005 static re-confirm **refuted-here**.
igstaff/auth.staging = IG-ACP Basic gate unchanged (covers static assets too); metabase.igstaff = mTLS gate unchanged.

**Secrets:** 0 real. All public client IDs (Rollbar post_client, NR browser key, reCAPTCHA sitekey, Apple/Twitch/FB client IDs,
GTM/GA4/Ads/UA + 6 ad-pixel IDs incl. an OpenAI ads pixel).

**Corrections to prior notes:** `search.instant-gaming.com` HAS a route — `GET /search/products` (Typesense-backed proxy; the 12-10
"no routes" negative was wrong). The `/min/` 1-byte-absent oracle is now 0 B.

## Leads (staged, NOT fired — operator-fires)
| # | Lead | Verdict | Ceiling | Next |
|---|---|---|---|---|
| 1 | `getUserGames` pager may skip the `hide_games` privacy setting (M-0002/T-0010 shape) | confirmed-new | Low | A sets hide_games=1 → logged-out + B POST `process=getUserGames` to A's profile. Needs A to own ≥1 game. |
| 2 | Search proxy `search.instant-gaming.com/search/products` — client-built facets/sort/field filters | **overstated** (no raw-DSL passthrough proven; sort_by from server presets) | Info/Low | 1 baseline GET, then ≤10 single-variable GETs (facets=_nb_orders, filter-expression chars, other collections). |
| 3 | Recap public share link — token entropy / data exposure | confirmed-new | Info/Low | authed capture of `window.recapConfig`, mint 1 link on a controlled acct. |
| 4 | news `DiscordChannel` `:href` no scheme check | confirmed-new (latent) | none unless a non-staff writer of `discord_channel_url` exists | desk: find any user/partner write path. |
| 5 | supportThread client size gate | **overstated** (server side untested; gate not new) | Info | 1 max+1 upload to own ticket via proxy. |
| — | Already known/open (re-confirmed in current code): SSO `redirect=b:` → sso_token lane, registerFromGoogle audience, passkey enroll w/o step-up (f40), news CSPT (S09), toggle_feedback_ban, discord redirect_to/guild_id, twitch hash auto-fire, @mention attribution. Already refuted: Wizaly eval, fb-analytics dynamic host, comment v-html, consent→staging, news search CSPT (fixed). |

## Unharvested (completeness critic — see RESULT-round1.json `gaps`)
Blocked on operator: authed crawl (Chrome→Burp), order-dependent logic (no orders on A/B), iOS IPAs, clutch allowlist.
Not blocked: dangling-DNS re-check of previously live names, auth-host bundle census, more page types, search baseline GET,
discord connect first hop, own public profiles, legacy IA JS (ig-igv1/ig-js families, 74 files), servers.instant-gaming.com
Flutter app (IA), own-inbox email link shapes, browser-extension re-download → **round 2**.

---
# Round 2 (same day) — gap-fill. Workflow `wf_f6d29c6c-2ed` (10 agents). Full result: `round2/RESULT-round2.json`

## Floor / evidence integrity
- **Target GETs: 49** (auth 33 · www 11 · news 1 · search 1 · consent-api 1 · consent-api.staging 1 · email.email 1) + **1 orchestrator
  health-check** (www `/robots.txt` 21:44Z → 200, cf-ray a68fe8855d3a5eeb-MRS). All via Burp, ≥3 s spacing, GET-only, no cookies.
- **STOP rule fired once:** `GET /en/user/gamer-10288f3/` (own acct A) → CF **managed challenge** (`cf-mitigated: challenge`, ray
  a68f21d5489318a5-MRS, 19:28:26Z). Path-scoped and long-standing (sibling `recon/gapreview-2026-09-07/FINDINGS-INDEX.md:410`);
  agent halted all zone lanes, no retry/evasion. Health check 2h16m later = clean ⇒ **source NOT flagged**. Not sent as a result:
  profile B + 6 legacy-bundle existence checks (`round2/RESULT-round2.json` → archive_pulls.legacy_live_checks).
- Passive: 1,058 DNS queries (1.1.1.1/8.8.8.8 only); ~373 Internet Archive requests; Common Crawl unreachable; mail.tm reads of our
  own A/B/C inboxes (no link opened).
- **Sensitive material on disk:** `round2/archive-js/servers-flutter/main.dart@20250926194050.js` and `core-config_cachebuster=*.json`
  are RAW public-archive copies that contain real secret material (see leads). Keep local; never upload/share; redact in any report.
- The passkey_added mail on B at 18:29Z is the PARALLEL sibling session's T-0017 enrolment (passkey 46657), not this pass.

## Results
| Area | Result |
|---|---|
| Dangling DNS | 113 names, **0 dangling** (no NXDOMAIN hop, no lame NS/MX in-estate). 7 vendor CNAMEs (consent-api×2 → ghs.googlehosted.com, email.{email,n,news,test-email} → mailgun.org, tk → wizaly.net) all live/claimed. Hygiene: test-email SPF `~all`; Mailgun DKIM 1024-bit. |
| Auth host | `/min/` census complete: only `register` + `user_profile` served (byte-identical to www); main = strict subset of www; `/en/sign-in/apple/` + `/en/lost-password/` 404 on auth; no auth-only verbs/endpoints. |
| www page types | preorder, gift-card, blog article, developers, streamer giveaway (es), tutorial, promo(302). New page globals only (blogArticleId/reactions, window.partner). es bundles = localization only. |
| Search API | baseline `GET search.instant-gaming.com/search/products` → 200 JSON, found=82, `hits[].document` 29 fields, static ACAO www; sorts use `_nb_orders`/`_trending_score` presets. Variants staged (operator). |
| Discord first hop | logged-out 302 → `/en/?showLoginBox=true&afterLogin=1&redirect=b:<connect URL>`; no OAuth state issued logged-out. |
| Inbox shapes | activation `<uid8>-<alnum32>` (Mailgun-click-wrapped), reset `<uid8>-<alnum32>.<epoch10>` (direct), verify-device `<uid8>-<hex32>`; Mailgun `/c/` `/o/` = signed v=2 zlib blobs embedding recipient email. No newsletter mail ⇒ uSid binding UNREACHED. |
| Archive JS | 102 files: ig-igv1 (32), ig-js (22), absent ig-igv2 (9), 12 historical news builds, **servers.instant-gaming.com Flutter app (IG Hosting white-label by PocketHost/xRealm)**. 21 dormant verbs (getLinks, check_rname, per-network giveaway verbs, verify_* token verbs …). |
| Census | 80/420 www CDX pages + subdomain tail: 267,824 URLs, 1,048 net-new functional route templates (`round2/census/`). Archive-only host `ts.instant-gaming.com` (2018, NODATA). |

## Leads (verified) — all staged, NOT fired
| Lead | Verdict | Note |
|---|---|---|
| **instant-gaming.gg — lame DNSimple delegation (Sitting-Ducks shape)** | confirmed-new | Registered 2025-02-03 (registrant hidden); all 4 DNSimple NS answer REFUSED; resolvers SERVFAIL. Referenced as `gameserverDomain` in the IG-Hosting Flutter config. **NOT a subdomain of instant-gaming.com; ownership (IG vs vendor) unknown ⇒ OUT of confirmed scope until the program confirms.** No claim attempted (would need a 3rd-party account + written approval). |
| **Flutter app secrets (archive copy)** — Chatwoot identity-validation HMAC key; FastSpring SBL RSA private key (hard-coded default) | confirmed (key exposure) / impact overstated | Real secret material on a formerly-IG subdomain (now parked). Vendor-side systems; validity/pairing unknown; **report-only, never used**. |
| `/{lang}/my-orders/{order}/reveal-image/?i=true&k=` per-object subpath (M-0002) | confirmed-new | cross-account game-key image; needs B to own an order (purchase = operator approval). |
| dormant `getLinks` profile verb (privacy twin) | confirmed-new | Low. |
| `session=` param on www home/giveaway (2021-22) | confirmed-new | 1 logged-out GET would show if adopted (fixation). |
| giveaway partner code inside inline JS template literal | known-open | benign-marker G1/G2 GETs staged (www, no CSP). |
| search proxy variants · discord redirect_to off-host · reset-token splice T1 | known-open | staged in round2 analysis files. |

---
# Round 3 (2026-12-13) — "do all": staged leads fired + desk lanes on Opus 4.8
Pointers only (details there): live firing `evidence/do-all-2026-12-13/MANIFEST.md` (32 GETs, all refuted/dead); desk lanes
`round3-desk/RESULT-opus48.json` (+ `_stopped-opus-5-5-run1/` partial run kept for the record); finding
`findings/flutter-vendor-secrets-2026-12-13/` (Low, HOLD); scope ticket draft `execution/ig-support-request-instant-gaming-gg-2026-12-13.md`;
authed runsheet `execution/runsheet-authed-pack-2026-12-13.md`.
