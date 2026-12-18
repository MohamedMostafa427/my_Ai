# clutch resume hunt — 2026-12-15

Tooling: built-in browser pane (isolated, logged-out, real-browser fingerprint), top-level GET navigations.
Origin REACHED (CF host-block that stopped rounds 7-8 does not block the real-browser client).

## Liveness
GET /v1/auth/providers -> 200
{"providers":[{"name":"google","enabled":false},{"name":"discord","enabled":true},{"name":"steam","enabled":false},{"name":"passkey","enabled":true}]}
DRIFT: shape changed from Dec-11 flat object {"google":false,...} to array of {name,enabled}. Same enablement (discord+passkey). => backend redeployed.

## channel SQLi concat-identity oracle (rank-1, was blocked-by-control, NOW app-tested)
GET /v1/updates/check?version=1.0.0&platform=windows&channel=<X>
- stable            -> 200  full release object (SEE BELOW - feed now POPULATED)
- clutchcanary0000  -> 404  {"error":{"code":"unknown_channel",...}}
- sta'\n'ble (%27%0A%27) -> 422 {"error":{"code":"validation_failed","fields":{"channel":"is invalid"}}}
- sta'||'ble (%27%7C%7C%27) -> 422 {"error":{"code":"validation_failed","fields":{"channel":"is invalid"}}}

VERDICT: channel SQLi REFUTED. Metachars rejected at the go-playground validation layer (422 validation_failed, channel "is invalid")
BEFORE any query - not SQL-evaluated (would be 200 "stable"), not passed as literal to a parameterized query (would be 404 unknown_channel).
Strict charset validator on `channel`. Keyword-free concat does not help: charset validation, not keyword WAF. Lane CLOSED.

## MAJOR DRIFT: /v1/updates/* feed now POPULATED (was empty every prior round) -> UNAUTH installer manifest + artifact URL
channel=stable 200 body:
{"channel":"stable","update_available":true,"mandatory":false,"current_version_status":"ok",
 "release":{"id":"7332b3f1-e901-400c-8654-5214f40db112","version":"1.1.1","channel":"stable",
  "notes":"Clutch 1.1.1 ... (FR release notes)",
  "published_at":"2026-12-13T10:07:20.832109Z",
  "manifest":"<base64>",  # decodes to schema/product/channel/version/platform/arch/artifact{name,size,sha256,sha512}/created_at
  "signature":"CCuyavA5tkrvjgqpWMUsZAlDFuq1jTIRZ4QDvT+Lc1bfdg0rGyOHsZxkDvC2opjU/4d0zoseeAzgoqRLzGcuDg==",  # ~64B -> Ed25519
  "key_id":"rel-2026-12",
  "artifact":{"name":"ClutchSetup-1.1.1.exe","size":175592616,"sha256":"3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb",
   "url":"https://clutch.instant-gaming.com/v1/updates/artifacts/3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb"}},
 "checked_at":"2026-12-15T17:05:35Z"}

Significance: across 8 rounds the "master key" was a code-free installer to static-reverse /v1/accounts/*, OAuth routes, clutch:// scheme.
Installer was declared "unobtainable code-free" (download gated, /v1/updates releases empty). That is now FALSE: the stable update feed
hands out an UNAUTHENTICATED artifact URL + sha256. NOT itself a vuln (public download), but it UNBLOCKS the whole creds-gated side as desk recon.
Manifest is Ed25519-signed (key_id rel-2026-12) => CWE-494 unsigned-update likely N/A; update-RCE would need the client (scope-ambiguous per round-8b).

## Decoded manifest
{"schema":1,"product":"clutch","channel":"stable","version":"1.1.1","platform":"windows","arch":"x64",
 "artifact":{"name":"ClutchSetup-1.1.1.exe","size":175592616,
   "sha256":"3c08e2e7a864519393dd1f35c6cf20f2f153b87350f8872f679e63e0d63395bb",
   "sha512":"+DF0noh3zzoSqRXl1m9bXdFVTNguHiZoamU5borXNA6ksTZkPL141nwV6qGomHFB7kg9CsC+YO5dgHEosSxyYw=="},
 "created_at":"2026-12-13T10:04:14Z"}

## NOT done (needs operator decision)
- Did NOT fetch the artifact URL (175MB download => needs explicit permission; also confirms unauth reachability).
- Did NOT probe other channels/versions/platforms of the now-live feed.

## Batch-0 rung-1 FIRED 2026-12-15 (operator "Fire rung 1") — OAuth gate-ordering, built-in browser from /invite
Exact body from main.bundle.cjs: {provider,intent,code_challenge,redirect_port,locale,device{installation_id,name,platform,arch,os_version,app_version}} (no code_challenge_method; adding it -> 400 invalid_json, strict Go decoder).
POST /v1/auth/desktop/start  (unauth, credentials:omit, PKCE S256, no invite_code):
- intent=signup -> 403 invitation_required ("An invitation code is required to create an account during the closed beta")  => GATE SERVER-ENFORCED on OAuth signup start (NOT client-tab-only).
- intent=login  -> 201 {transaction_id, browser_url:/auth/browser/<tok>, expires_in:600}  => login start open w/o invite (expected; start mints no account, just a 600s pending txn).

VERDICT: the "signup without invite_code bypasses the gate" hypothesis is REFUTED server-side. No account created, no state change (benign pending txn).
RESIDUAL master-key (rung 2, operator-driven): intent=login with a FRESH Discord identity that has NO Clutch account -> does /v1/auth/desktop/exchange AUTO-PROVISION an account (=bypass) or reject (=gate holds)? Requires completing Discord OAuth = controlled Discord account + operator drives IdP (Claude cannot auth to 3rd-party IdP, Floor). The start endpoint gates invite only on intent=signup; intent=login is the uncovered path.

## Batch-0 rung-2 FIRED 2026-12-15 (operator "Go" + drove throwaway Discord) — OAuth login auto-provision REFUTED
start(intent=login,no invite) -> 201 transaction_id c59350f8-f9ab-4728-8024-91efd7f4ea85.
browser_url -> Discord OAuth authorize. Captured net-new (public):
  Discord client_id=1420050089946382541, redirect_uri=https://clutch.instant-gaming.com/auth/callback/discord, scope=identify+email, PKCE S256.
Operator authorized with a FRESH Discord identity (no Clutch account). Clutch callback -> loopback redirect:
  /clutch-auth?error=account_not_found&transaction=c59350f8...   (NO code issued)
exchange(transaction_id, code="", verifier) -> 200 {"status":"failed","error":"account_not_found"}.

VERDICT: intent=login does NOT auto-provision; it requires a pre-existing Clutch account (account_not_found).
Combined with rung-1 (signup -> 403 invitation_required), the closed-beta gate is enforced on EVERY account-creation path:
email signup (invite required), OAuth signup (invite required), OAuth login (no auto-create). CODE-FREE controlled-account mint = REFUTED.
No state change (no account created). The mapped authed API matrix stays gated on a LEGITIMATELY-issued invite code.

## NET-NEW ENDPOINT SWEEP 2026-12-15 (operator "still hunt"; endpoints from the installer route map, never probed by rounds 1-8) — via /invite browser fetch, paced
- GET /v1/client/config (app_version+installation_id UUID) -> 200 UNAUTH. Leaks ONLY operational config + 2 feature flags:
  config{refresh/crash-upload-enabled/max-reports-20/games-cache/featured_games[ids]/notif+telemetry limits/updates-interval},
  flags{clip_sharing:on, cloud_storage:on}. NO secrets/URLs/staff/debug flags. => INFO-at-most / intended client bootstrap. NOT a finding.
- POST /v1/diagnostics/crashes -> 422 UNAUTH WRITE SINK: requires {app_version(semver), installation_id(UUID), reports[1..10]{id:UUID, kind:crash|error|hang, component:<ALLOWLISTED - 'renderer' rejected>, ...}}. Free-text fields live past the allowlisted component. ONLY plausible impact = BLIND stored-injection into IG's INTERNAL crash viewer -> UNCONFIRMABLE from outside (no GET to self-retrieve; route map has POST only). Rate-limited (max_reports_per_day=20). Staged hypothesis, NOT a validatable finding (fails gate-6 non-speculative: no observable oracle).
- POST /v1/telemetry/events -> 422 UNAUTH WRITE: {app_version, batch_id:UUID, events[1..100], installation_id}. Structured; same blind/unconfirmable posture; lower stored-XSS odds than crashes.
- POST /v1/auth/password/forgot -> 409 email_recovery_unavailable ("use a recovery code, passkey or admin recovery token"). EMAIL RESET DISABLED ENTIRELY => host-header-reset-poisoning + email-enumeration classes REFUTED (no email reset flow exists).
- POST /v1/auth/email/resend -> 401 missing_token (auth-gated). GET /v1/licensing/catalog -> 404 route-miss. GET /v1/games/resolve?name=/executable= -> game_not_found (public resolver, same family as refuted /games/search; low EV).

NET: net-new endpoints add only unauth config disclosure (info/intended) + two unauth write sinks whose sole angle (blind stored-injection into IG internal tooling) is UNCONFIRMABLE from the researcher side. NO confirmed finding. clutch unauth surface now exhausted incl. the installer-revealed routes.
