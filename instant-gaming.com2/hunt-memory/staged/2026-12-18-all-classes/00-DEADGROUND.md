# 00-DEADGROUND — tested-hypothesis ledger (instant-gaming.com2)

> Orient-scout desk ledger, 2026-12-18. Every tested/staged hypothesis keyed by surface+class with
> disposition, rejection reason, evidence. **Floor rule 6: refuted ground needs NAMED new evidence to
> re-fire.** Dispositions: REFUTED · BLOCKED(floor/precondition) · UNREACHED(never fired) · STAGED(ready,
> unfired) · CONFIRMED/FILED. Sibling `~/Targets/instant-gaming.com/` rows ARE dead ground for com2.

## A. FILED / READY-TO-FILE (avoid dupes — program = one vuln per researcher)
| ref | sev | what | status | evidence |
|---|---|---|---|---|
| f13100531 | P1 | Stored XSS via Wizaly `@js:` eval sink on www → authed state-change | FILED (sibling) | `notes.md:12`; sibling submissions.txt |
| f43 | — | validate_password step-up bypass → attacker 2FA enrolment (chains off f13100531) | FILED (sibling) | sibling submissions.txt |
| f12889631 | P4 | verbose PHP stack-trace, igstaff UFO login | FILED (sibling) | sibling submissions.txt |
| f12889773 | P2-P3 | unauth igstaff `/obsidian-docs` internal docs | FILED (sibling) | sibling submissions.txt |
| flutter-vendor-secrets | Low/Info | FastSpring RSA key + Chatwoot key in archived servers.instant-gaming.com app | **READY TO FILE (com2)** | `findings/flutter-vendor-secrets-2026-12-13/` |
| clutch invite-gate bypass | Info | installer served unauth from update endpoint | REFUTED→not-a-finding, DO NOT FILE | `findings/clutch-installer-invite-gate-bypass-2026-12-15/validation.md` |
| (sibling drafts, not com2) | P1→P4 | phpinfo secret-leak(now 401), metabase/clutch /api/health, gitlab EE 18.11.x, rancher2 v2.8.5, auth.staging ungated, /en/user library-disclosure(→Info by-design) | sibling drafts, mostly reframed/pulled | sibling submissions.txt |

## B. www verb dispatcher — access-control / BOLA / mass-assign
| verb / surface | class | disposition | reason | evidence |
|---|---|---|---|---|
| update_nickname | mass-assign | REFUTED | echoes only nickname; priv keys ignored | notes.md:94 |
| update_communication_settings | mass-assign | REFUTED | scoped to settings[] array | notes.md:94 |
| update_profile_settings | mass-assign | REFUTED (key allowlist) | 12 priv names (level/is_admin/verified/ewallet…) all success:false | notes.md:154 |
| update_profile_settings (**path-user target**) | BFLA | **STAGED CG-02** | server always hit on session user's own page; `/en/user/<handle>` target never probed | `staged/2026-12-17-census-gap/CG-02-*.md` |
| edit_user_data | mass-assign | REFUTED | empty 200, no priv reflection; allowlisted | notes.md:97 |
| cartUpdateQuantity | price-manip | REFUTED | server clamps neg→0, caps max | notes.md:95 |
| switchPartner (userId) | BOLA | REFUTED | standalone A→B id swap: context unchanged, verb session-derived | notes.md:138 |
| change_rname (user_id inject) | IDOR | REFUTED | changed B's OWN handle, ignores client user_id | notes.md:155 |
| change_rname collision/takeover | logic | REFUTED | global case-insensitive uniqueness | notes.md:146 |
| change_rname TOCTOU race | race | REFUTED | 40-req concurrent burst, atomic uniqueness | notes.md:417-422; `evidence/change-rname-race-2026-12-16/` |
| fetchMoreSales (lastOrderId) | IDOR-read | REFUTED | match-all cursor as B → lastSales:[] (owner-scoped) | notes.md:266 |
| update_status (order path-id / body pollution) | IDOR/HPP | REFUTED | B→A 404; body order_id ignored; page 404 | `findings/www-authz-order-updatestatus-pollution.md` |
| billing-address (selectBillingAddress/address_id) | BOLA | REFUTED | — (IDOR class dropped; destructive delete = reference-only) | `findings/www-authz-billing-address-bola.md` |
| downloadPartnerInvoice (paymentId, global-seq, no usid) | BOLA | **UNREACHED (HOLD-ASK-OPERATOR, IDOR)** | needs 2nd funded partner acct; same blocker as api. supplier lane | `findings/www-authz-partner-invoice-bola.md` |
| toggle_feedback_ban | BFLA | **REFUTED 2026-12-17** | non-staff gamer-d0524d0 → "not authorized" (server role check) | `evidence/census-gap-2026-12-18/CG-01/`; `staged/.../CG-01-*.md` |
| delete_feedback_admin / delete_review_admin | BFLA | REFUTED | server-side authz present (sibling f01) | notes.md:129 |
| getUserGames vs hide_games | privacy | **STAGED CG-04 (UNREACHED)** | never fired; needs victim owning ≥1 game | `staged/.../CG-04-*.md` |
| getFriends nickname attr/HTML sink | stored-XSS | REFUTED (overstated) | nickname strip_tags'd server-side (f23) | notes.md:52; staged FS excluded-list |
| order_mat | IDOR/analytics | DEFERRED (UNREACHED, Low) | B's order already is_tracked:1 → foreign write no-op; no oracle | universe.tsv; CG run-order deferred sketch |
| CSRF on www verbs (usid omission) | CSRF | REFUTED | usid enforced, csrf_error | `evidence/csrf-usid-omission-2026-12-15/` |

## C. www — injection (SQLi/SSTI/CSTI/stored-XSS/CRLF) — lane FIRED 2026-12-15, all REFUTED
| lead | class | disposition | reason | evidence |
|---|---|---|---|---|
| SL-01 update_social_links (ea_app_url/discord_url) | stored-XSS | REFUTED | ea_app_url in title attr DOUBLE-encoded, href='#'; discord_url validated | journal "injection runsheet fired"; `staged/2026-12-15-injection/leads.json` |
| FLD-01 edit_user_data field= | column SQLi | REFUTED | invalid/backtick/array all success:false byte-identical, no write (allowlist) | journal |
| VAL-01 firstname render | SSTI/CSTI/XSS | REFUTED | `"'<b>` HTML-enc; {{7*7}}/${}/#{}/<%=%> literal; %% gets server ZWSP | journal |
| ST-01 update_status current_statuses | SQLi | REFUTED (no oracle) | has_update:true for every value incl real → dead | journal |
| EM-01 profile string → mail template | injection | UNREACHED (staged, not in fire result) | — | `staged/2026-12-15-injection/leads.json` |
| search `q` (/en/search/) | SQLi | REFUTED | `hogwarts' OR '1'='1`→0 tiles (literal term); CF-WAF 403s keywords (DiD) | notes.md:116 |
| prelogin (email WHERE) | SQLi | UNREACHED (no oracle) | uniform nonce blob, no differential | notes.md:119 |
| wishlist sort | SQLi | REFUTED | — | `evidence/sqli-wishlist-sort-2026-12-15/` |
| www /en/search/ q reflected/DOM/CSTI (5 contexts) | XSS | REFUTED | all encoded (title entity, script JS-escaped, attr-enc, no DOM sink, {{}} literal) | `reports/overnight-hunt-2026-12-16.md` |

## D. www — server-layer (cache/traversal/header) — lane FIRED 2026-12-15, all REFUTED
| lead | class | disposition | reason | evidence |
|---|---|---|---|---|
| srv-01 X-Fwd-Host→cached-JS poison | web-cache-poisoning | REFUTED | loader.js?igqa nonce → CF HIT shared key (query not in cache key); no fwd-header reflection | journal "server-layer runsheet fired"; `staged/2026-12-15-server-layer/srv-01/` |
| srv-02 WCD (dispatcher/partnership/discord-me + %3F/%23) | web-cache-deception | REFUTED | W1-W7 all IG Oops 404 | journal |
| srv-03 layer-map / mod_status·mod_info | info-disclosure | REFUTED | CF→Apache direct; ServerSignature Off; /server-status,/server-info = Oops 404 | journal |
| srv-04/05 nginx alias off-by-slash / htaccess bypass (/themes..) | source-disclosure | REFUTED | A0-A4 all identical IG static Oops 404; nginx NOT on www | journal |
| srv-06 XFF/X-Real-IP client-IP trust | session/spoof | REFUTED | no marker reflected | journal |
| srv-07 pwreset X-Fwd-Host poisoning | host-injection | REFUTED/BLOCKED | mailer base-URL fixed; email reset path disabled | journal; sibling pwreset runsheets |
| www host-header→cache-poison (XFH/XFS/X-Host/X-Original-URL) | cache | REFUTED | not reflected, canonical server-fixed | `reports/overnight-hunt-2026-12-16.md` |
| clutch header-crlf-cache (hdr-01 X-Fwd-Host etc.) | cache-poison | STAGED (unfired; Host/Referer unfireable via fetch) | — | `staged/2026-12-15-header-crlf-cache/steps.md` |

## E. Auth / SSO / session lifecycle
| lead | class | disposition | reason | evidence |
|---|---|---|---|---|
| email change / password change | re-auth | REFUTED | both require current password | notes.md:98 |
| login redirect=b:base64 open-redirect | open-redirect | REFUTED | external target not honored (direct nav + post-login) | notes.md:100 |
| open-redirect incl. YouTube-target recheck | open-redirect | REFUTED | all param names + b:base64 stripped/not-processed | notes.md:400-401 |
| auth-host redirect=/redirectTo= (unauth) | open-redirect | REFUTED (f07-parity) | off-origin coerced to bare auth origin / stripped | notes.md:320-335; `recon/auth-redirect-2026-12-10/` |
| news SSO consume `?sso_token=` (invalid-token unauth) | — | REFUTED (unauth half) | garbage token → 302 home, anon session; redirect ignored pre-valid-token; no CORS; GET-only | notes.md:310-317 |
| news SSO consume with **VALID token** (T1-proper/replay/TTL/A-token-in-B/post-auth redirect) | ATO/token | **UNREACHED (operator-gated)** | needs valid A sso_token | notes.md:258-262; `runsheet-news-sso-2026-12-10` |
| SSO mint M1 (2FA-response sso_token leak) / M2·M3 OAuth audience-confusion / M6 confirm_email | ATO | **UNREACHED (operator-gated)** | needs operator Google/FB test identities + Burp | `memory/sso-mint-lane-status.md` |
| forged Google-token slice | SSO | REFUTED | — | `memory/sso-mint-lane-status.md`; `evidence/sso-mint-forged-2026-12-12/` |
| verify-device link-hash forge | ATO-protection | REFUTED | hash salted/HMAC, unforgeable | notes.md:178 |
| CG-03 login 2FA tfa_code omission (2FA-ON state) | authbypass | **STAGED CG-03 (UNREACHED)** | no account ever in 2FA-ON login state; needs TOTP on D (operator types) | `staged/.../CG-03-*.md` |
| passkey enroll w/o step-up (f40) / WebAuthn rp.id=apex (T-0017) | authbypass | KNOWN (Low, chain-blocked) | rp.id=apex re-confirmed Low | `reports/overnight-hunt-2026-12-16.md` |
| weak pw policy (4-char min) | config | Low/Info (not pursued) | — | notes.md:111 |

## F. Friend-system lane — NEVER FIRED (UNREACHED), all STAGED
| lead | class | disposition | note | evidence |
|---|---|---|---|---|
| FS-01 getFriends vs hide_friends privacy | privacy-bypass | STAGED | — | `staged/2026-12-17-friend-system/FS-01.md` |
| FS-02 confirm_friend self-confirm (no pending req) | logic | STAGED | — | FS-02.md |
| FS-03 add/confirm_friend URL-handle vs body-uid precedence | actor-forgery | STAGED | — | FS-03.md |
| FS-04 getFriends over-fetch / pending-req leak | info-exposure | STAGED | read-only | FS-04.md |
| FS-05 add_friend vs disable_requests (rendered-button gate) | logic | STAGED | — | FS-05.md |

## G. news / comments / search
| lead | class | disposition | reason | evidence |
|---|---|---|---|---|
| articles/search query= (SQLi/SSTI/NoSQL/Lucene query_string) | injection | REFUTED by-name | Algolia-style tokenized index; counts track literal tokens; timing uniform; WAF DiD | notes.md:187-209 |
| articles/search page= | numeric SQLi | REFUTED | strict Number() coercion, arithmetic not evaluated | notes.md:196 |
| /en/api/init infra/secret disclosure | info-disclosure | REFUTED | env:prod + categories only, no secrets/version/debug | notes.md:222-226 |
| error_log/access_log 403 | file-oracle | REFUTED | CF keyword block not file oracle; origin-direct already filed f26/f38 | notes.md:228-232 |
| content endpoints PII/draft over-exposure | info-exposure | REFUTED | public published metadata only | notes.md:233-236 |
| www blog comments edit/delete/admin-flag/reply-spoof/XSS/vote | IDOR/XSS | REFUTED (CLOSED) | A↔D edit/remove/admin-flag/reply-target all refuted; content XSS desk-refuted | `recon/authed-crawl-2026-12-15/LEADS.md` row1 |
| news-comments-01 x-acct edit (news controller) | BOLA | STAGED (operator decision) | risky; files real moderation state | `staged/2026-12-17-news-comments/news-comments-01-*.md` |
| news-comments-02 report-subpath admin-flag | BOLA | STAGED (operator decision — files real report) | — | news-comments-02-*.md |
| news-comments-03 JSON author mass-assign | mass-assign | STAGED (lowest rank) | — | news-comments-03-*.md |
| news-comments-04 nickname→innerHTML / -05 body-render+votes | XSS/integrity | DESK CLEAN NEGATIVE (not staged) | no unsanitized input→sink path | news-comments-04/05-*.md |
| news client HTML-injection sinks / igSanitizeHtml audit | DOM-XSS | REFUTED | sanitizer robust; no v-html on content; article body author-role-gated | notes.md:359-365; `recon/news-xss-2026-12-10/` |
| news DiscordChannel :href no scheme check | XSS (latent) | UNREACHED (no non-staff writer) | needs user/partner write path | `recon/deep-recon-2026-12-12/MANIFEST.md` lead4 |
| search.instant-gaming.com /search/products facets/filter/collections | injection/BOLA | REFUTED (overstated) | no raw-DSL passthrough; users/orders/admin→404; filter_by→400 | `reports/overnight-hunt-2026-12-16.md` |

## H. api.instant-gaming.com — FULLY EXHAUSTED for unauth
| lead | disposition | reason | evidence |
|---|---|---|---|
| /api/* content discovery (~215 terms, 2 slices) | REFUTED/EXHAUSTED | only /api/ping(public) + /api/users(401); spec+vendor=separate 404-only upstream; rest Symfony 404 | `memory/api-dotnet-surface-2026-12-16.md` |
| /api/users 401-bypass battery (T-0012: XFF/X-Original-URL/case/.json/traversal/HEAD) | REFUTED | consistently-enforced app gate; no bypass | `memory/api-dotnet-surface...`; arsenal T-0012 Live results |
| /api/users via www cookie session (B) | REFUTED | still 401; api auth independent of www session | same (WWW-SESSION line) |
| /api/users authz (real test) | **UNREACHED (BLOCKED)** | needs genuine api/partner credential | parked |
| api. .NET→PHP intra-day flap; staging dev-mode/profiler | REFUTED | api.staging same prod-Symfony, not softer | `recon/api-recon-2026-12-16/` |

## I. clutch.instant-gaming.com — unauth surface EXHAUSTED/HARDENED
| lead | class | disposition | reason | evidence |
|---|---|---|---|---|
| /v1/invitations/check `code` SQLi | SQLi | REFUTED (T-0004) | app-reaching payloads byte-identical {valid:false}; typed JVM/JDBC | `recon/clutch-invite-2026-12-10/.../RESULTS.md` |
| download gate bypass / check-download twin asymmetry | BAC | REFUTED (T-0011/T-0010) | server-enforced both | same |
| /v1/* route grammar (accounts/auth/sharing/game_database) | recon | NOT-LOCATED unauth | uniform not_found 404 | same |
| /v1/updates/check | info | INFO-only | no url/version/infra | same |
| clutch client (rounds 1-14e: IPC/updater/renderer-XSS/fuses/MSIX/MITM/dynamic-VM) | client-side RCE | REFUTED/EXHAUSTED | RunAsNode+asar-integrity-off = Low same-user hardening-note only | `memory/clutch-rebuild-invite-surface.md` |
| rxss-01..04 (/invite query+header, games/resolve names[], updates os_version) | reflected-XSS | STAGED (unfired) | — | `staged/2026-12-16-reflected-xss/` |
| invite-gated authed /v1 matrix | BOLA/logic | **UNREACHED (BLOCKED)** | IG declined invite/test account | scope.md; clutch memory |

## J. Other surfaces
| surface/lead | class | disposition | reason | evidence |
|---|---|---|---|---|
| gaming-cdn.com 19-probe battery (resize/igr/traversal/sourcemap/CORS/autoindex/banner-IDOR) | misc | REFUTED/SWEPT | allowlist, no processor | `memory/gaming-cdn-surface.md` |
| gaming-cdn SSO-avatar-import SSRF | SSRF | folds into SSO-mint lane (no independent unauth action) | — | same |
| POST /api/download-tokens | SSRF/forgery | REFUTED | server-side https+host+port validation, token one-time/URL-bound | notes.md:273; `evidence/download-tokens-ssrf-2026-12-10/` |
| Firebase (project instant-gaming) | cloud | REFUTED-hardened | RTDB deactivated(423), Storage 404, API key off-device restricted | notes.md:289 |
| GCS buckets (appspot/gaming-cdn/cloudbuild) | cloud | REFUTED | all 404 at storage.googleapis, no public listing | notes.md:159 |
| consent-api(+staging) CORS/debug | misc | REFUTED/low-value | staging==prod, no PII/debug; browser-gated 200 path | notes.md:150-151 |
| CORS on www | CORS | REFUTED | no ACAO/ACAC; same-origin only | notes.md:156 |
| security headers www | config | Low/Info | missing CSP (ctx for filed f13100531); HSTS+nosniff present (news lacks HSTS) | notes.md:157 |
| cookies __cf_bm / PHPSESSID flags | config | well-flagged | HttpOnly+Secure+SameSite+Partitioned | notes.md:158 |
| mobile WebViewActivity intent-inject / IGABridge / secrets | mobile | REFUTED-hardened | host allowlist; IGABridge news=DiD XSS-chain-only; no secrets | notes.md:286-290 |
| igstaff/staging/ig.team perimeter (M-0005 webhook carve-out, M-0006 file oracle) | access-control | REFUTED/BLOCKED | uniform 401 Basic pre-resolution; no exempt path; rancher2/metabase NXDOMAIN now | notes.md:162-167 |
| fb-analytics.com | misc | REFUTED | dormant, empty root/404, /eck/ backend dead, not referenced by site | `reports/overnight-hunt-2026-12-16.md` |
| social-task followIg server-verify | logic | UNREACHED (BLOCKED) | participation-gated server-side; needs purchasing+un-followed acct | `memory/social-task-verification-lead-2026-12-16.md` |
| ticket-cap bypass / support attachment upload | logic/upload | REFUTED | server-enforced cap; SVG+script=CF-WAF-403, images validated, attachment only in staff ACP 401-gated | `memory/upload-surface-map-2026-12-16.md`; ticket 13913309 |
| verify_youtube_partner / verify_twitch_partner | SSRF-shape | DEFERRED (UNREACHED) | likely API-lookup not arbitrary fetch; control risks opening real ticket | universe.tsv; CG run-order deferred sketch |
| getLinks (dormant) | privacy | DROPPED (no boundary) | handler fed already-public profile links | CG run-order |

## K. Payment / money lane — Tier-1 EXHAUSTED, Tier-2 PARKED (operator declined PayPal 2026-12-15)
| lead | disposition | reason | evidence |
|---|---|---|---|
| P1 fee/method mismatch | REFUTED | fee follows platform | notes.md:382 |
| P2 method-allowlist (platform_method) | CLOSED no-impact | ignored | notes.md:382 |
| P3 unsigned Adyen IPN success:false | REFUTED-inconclusive | no state change; merchant/ref guessed (money-gated for decisive) | notes.md:383 |
| P4 return-hash (HiPay) cross-order binding/replay | REFUTED | return not authoritative, settled S2S | notes.md:384 |
| P6 currency-switch mid-PayPal | ABORTED (operator declined sign-in) | order snapshots currency at creation | notes.md:385 |
| invoice-field injection (billing name/addr, entities/full-width) | REFUTED | printed literally on TCPDF | notes.md:386-387 |
| Tier-2: ewallet double-spend race, promocode HPP, transfer_money, partnerPayment, pagbrasil/revolut | PARKED (operator-declined money) | — | `memory/payment-flow-lane-2026-12-15.md` |

## L. Recon / estate / archive
| item | disposition | evidence |
|---|---|---|
| subdomain union (113 hosts), dangling/takeover | 0 net-new, 0 takeover (≥3 passes) | `memory/subdomain-resurvey-2026-12-16.md`; deep-recon-12-12/14/16 |
| www JS drift (?v=9ce43c62→c60f23d9→04f86024→3516b901→3c6cf48a) | routine rebuilds, 0 net-new verbs/endpoints | `memory/changewatch-2026-12-16.md`; notes.md:58-77 |
| source maps (www .js.map, Nuxt chunks) | REFUTED 404 / none | notes.md:124 |
| secrets/API-spec OSINT (GitHub/Sourcegraph/dorks/SwaggerHub/Postman/grep.app/publicwww) | CLEAN NEGATIVE | `memory/wstg-gap-audit-2026-12-15.md` |
| brand estate OSINT (logic-sunrise.com unconfirmed; instant-gaming.gg separate) | BOUNDED, ask support | `memory/osint-estate-2026-12-14.md` |
| archive route-grammar (IA CDX) | UNREACHED (IA offline / env-blocked) | retry when IA up |

---

## 10 LEAST-TESTED reachable surfaces (orient-scout judgment, 2026-12-18)
1. **news SSO consume with a VALID sso_token** (replay / TTL / A-token-in-B-browser bearer / post-auth redirect) — unauth half refuted, valid-token half never touched; highest-value, operator-gated. §E
2. **SSO mint lane M1/M2/M3/M6** (2FA-response token leak, OAuth audience-confusion, confirm_email) — never fired; needs operator Google/FB test identities. §E
3. **CG-03 login 2FA tfa_code omission in the 2FA-ON state** — no account was ever in that state; staged, needs TOTP on D. §E
4. **Friend-system FS-01..05** — entire lane UNREACHED (journal L103), 5 staged leads, reachable with A/D, no purchase. §F
5. **CG-04 getUserGames vs hide_games privacy** — staged since 12-12, never fired; B usable. §B
6. **CG-02 update_profile_settings path-user (BFLA)** — the mass-assign arm is refuted but target-user resolution from `/en/user/<handle>` was never probed. §B
7. **clutch rxss-01..04** (/invite query+header reflection, /v1/games/resolve names[] injection, /v1/updates/check os_version) — staged, never fired; unauth. §I
8. **news-comments-01/02 (news controller x-acct edit / report-subpath admin-flag)** — staged but unfired (both file real moderation state → operator decision). §G
9. **verify_youtube_partner / verify_twitch_partner (SSRF-shape)** — dormant verbs, never fired; deferred pending a ticket-safe control. §J
10. **downloadPartnerInvoice paymentId BOLA (partner-vs-partner)** — only fireable with a 2nd funded partner acct; IDOR-class so **HOLD-ASK-OPERATOR**. §B / api. supplier lane

**Counts:** surfaces inventoried ≈ **11 host-groups / 153-verb universe + ~25 non-verb endpoints** (00-SURFACE.md); dead-ground rows catalogued = **~95** across sections A-L; genuinely untested/least-tested reachable surfaces = **10** (above), of which 7 are operator/precondition-gated and 3 (FS lane, CG-02, CG-04) are fireable now with controlled accounts A/B/D.
