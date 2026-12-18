# Scope — instant-gaming.com2

> **Authorization boundary.** Inherited verbatim from the verified sibling engagement
> `~/Targets/instant-gaming.com/scope.md` (official self-hosted IG Bug Bounty Program
> Guidelines, parsed 2026-06-02; reporting channel = support contact form only).
> `com2` is the new-system (hybrid-layout) workspace for the SAME target.
>
> ✅ ACTIVE. `execution/profiles/live.json` is `confirmed:true` (operator, in-session instruction, 2026-12-10). That file is the
> source of truth; this banner said "STAGED / confirmed:false" until 2026-12-13 and misled a validator agent.

## In scope
- **instant-gaming.com and every PUBLICLY DISCOVERABLE subdomain** (wildcard, limited to
  hosts discoverable via public means — passive enum / CT logs / DNS; guessing-only or
  non-resolvable hosts are out of the spirit of scope).
- **Public APIs** — any API reachable without privileged/internal access. (Verb dispatcher:
  single entry point, `process=<verb>`, form-encoded, exact-match dispatch.)
- **Mobile applications** — "Instant Gaming" and "Instant Gaming News" (iOS + Android) + their backends.
- **igstaff.com** (+ `staging.igstaff.com`, `backoffice.php`) — IG staff/back-office portal.
  **Safe-harbour basis: ticket `12889489`** (IG written confirm: "Yes it is! Feel free to report";
  acct-B also: "test all subdomains related to instant-gaming.com").
- **ig.team** (apex + `gitlab.ig.team`, `rancher2.ig.team`, `metabase.ig.team`) — IG backend apex
  (shared origin `89.149.222.204`, same IG-ACP gate). **Operator-confirmed in scope 2026-06-14.**
  ⚠️ SUBMISSION TICKET-ID PENDING — hunt freely, HOLD submissions until the program-reply ID is logged.
- **Vendor-operated hosts wearing an IG name (confirmed in scope 2026-07-25):**
  `tk.instant-gaming.com` (Wizaly → `wizaly.net`), `email.n.instant-gaming.com` (Mailgun → `mailgun.org`),
  `fb-analytics.com` and `gaming-cdn.com` (both IG-operated: RDAP triple-match + shared New Relic appID 6048502).
  ⚠️ ARCHIVE the support ticket ID before submitting any finding on these four. Keep volume minimal +
  strictly non-destructive (No-DoS / no-automated-abuse applies to third-party servers with extra force).
- **IG Hosting — `servers.instant-gaming.com` (parked; white-label run by the pockethost.app / xrealm.com hosting operator per a
  shared ACM cert) — operator-confirmed in scope 2026-12-13 (chat: "yes its in scope").** Safe-harbour basis: subdomain of
  instant-gaming.com + IG's written "test all subdomains related to instant-gaming.com" (ticket 12889489). The archived-secrets
  finding `findings/flutter-vendor-secrets-2026-12-13/` is archive-only (no request reached the host or vendor), so it may be
  filed directly as its own ticket: log its ticket ID here. LIVE testing of vendor systems (pockethost.app, xrealm.cloud/.com)
  is NOT covered. Does NOT cover `instant-gaming.gg` (separate domain, ownership unconfirmed) unless the operator says so.
- **Clutch Windows desktop client — IG support confirmed IN SCOPE 2026-12-15 (operator-relayed in-session); same confirmation reconfirmed `gaming-cdn.com` (already in scope) and granted a Cloudflare testing allowlist for clutch.** ⚠️ SUBMISSION TICKET-ID PENDING — record the support ticket ID here before filing any client-side finding. The client is publicly downloadable UNAUTHENTICATED via `clutch.instant-gaming.com/v1/updates/*` (build `ClutchSetup-1.1.1.exe`, extracted at `evidence/clutch-installer-2026-12-15/unpacked/app/`). Covers static analysis of that build + the `clutch://` handler + updater/IPC flows; client-side RCE proven with **benign markers only**; does NOT cover attacking other users' installations. **CF allowlist:** record the exact exception here (header name+value, or IP) once the operator supplies it; until then keep using a real browser for clutch. **Authenticated API testing still blocked — IG did NOT provide an invite code/test account, so the mapped `/v1/*` authed lanes stay parked until a legitimate credential exists.**



## Focus areas / accepted impacts
Not enumerated by the program. High-value surface for an e-commerce game-key retailer:
- Public APIs (cart, checkout, order, wallet/gift-card, affiliate payout) — verb-dispatcher BOLA/logic.
- Partner/affiliate tenancy (`switchPartner&userId` standing BOLA lead, B-gated).
- Customer↔staff boundary (igstaff ACP; one confirmed leak f34 — ACP `ff.js` staff directory).
- OAuth / SSO / account-link (Discord integration), WebAuthn/passkey + TOTP step-up flows.
- Business logic on price/coupon/gift-card/preorder. Mobile backends + hardcoded secrets.

## Bounty bands
| Severity | Band |
|---|---|
| P1 Critical | CVSS-based "standard ranges" — amounts NOT published |
| P2 High | CVSS-based — not published |
| P3 Medium | CVSS-based — not published |
| P4 Low | CVSS-based — not published |
| P5 Info | likely unrewarded |
> Reward = severity (CVSS + internal risk) × scope × report quality. Duplicates may receive partial/none.
> **One submission per vuln per researcher. One finding per ticket.**

## Engagement rules / safe harbor
- **Safe harbor: YES** for good-faith testing (authorized access; no legal action; research account not
  suspended; they defend against 3rd-party legal action). **Hard limits:** no privacy violations, no data
  destruction, **no EXFILTRATION**, no service disruption.
  ⚠️ RCE ⇒ prove with **benign markers only** (`id`/`whoami`/`hostname`, OOB DNS with a unique non-sensitive
  token). Do NOT dump DB rows / other-user PII / secrets beyond a minimal existence proof; no lateral movement.
- **Only test accounts you own** (or have explicit permission for).
- **Intake: support contact form ONLY** (https://www.instant-gaming.com/en/support/). Off-channel forfeits
  safe harbour. One finding per ticket · no follow-ups/reminders · ack 72h · PoC ≤5 business days · **video PoC preferred**.
- No published rate cap, but "no automated abuse" ⇒ keep volume low + manual.

## Account / testing setup
- Test account(s) (operator-owned, authorized; updated 2026-12-15). Mailboxes are in `.mailtm-identities.json`. Claude never holds IG passwords.
  - **A** `gamer-e92adsdef4`, uid 33296479: Google SSO, owns orders 190338557/592. Recorded profile `.crawl-chrome-profile`.
  - **B** `ladnnin` (nickname `admin`), uid 29394237: the operator's real funded partner. It cannot post blog comments. Profile `-b`.
  - **D** `gamer-26e8c53`, uid 33301295: mail.tm `D-commenter`, a fresh throwaway. Profile `-c`.
  - Legacy `gamer-10288f3` (uid 33257291, mail.tm `A-attacker`): its password is lost and the reset is pending. `E-spare` is a minted mailbox with no IG account.
  - Do NOT reuse the sibling's sessions or cookies (no borrowed credentials).
- Production vs QA: **production is in scope** (no separate QA). Extra care — no-disruption clause is strict.
- Mobile builds (APK/IPA): pull from App Store / Play Store (apkpure/apkmirror fallback).
- Auth notes: PHPSESSID (CF-client-IP-bound, ~2–3 min life) · `auto` remember-me (single-use rotating) ·
  `ig-usid` CSRF on www / `ssid` on news (Nuxt) · TOTP + WebAuthn/passkey · markers `uFlex`, `psv1`.

> After the operator verifies, `in_scope_draft` → `in_scope` and `confirmed:true` (with confirmed_by/at)
> in execution/profiles/live.json. The floor DENIES all active actions while confirmed:false.
