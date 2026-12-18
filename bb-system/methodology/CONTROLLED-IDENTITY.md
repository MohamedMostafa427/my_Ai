# CONTROLLED-IDENTITY — Self-provisioned mailboxes & test accounts (mail.tm)

`methodology/CONTROLLED-IDENTITY.md` · **controlled-account provider** · operator-authored companion to [AUTH-CRAWL.md](AUTH-CRAWL.md) (2026-12-09). Not a HackTricks card — the `ato`/`oauth`/`mfa-bypass`/`sec-88` skills are its deep references.

> Gives the system its **own** throwaway email addresses so it can self-provision **controlled** test accounts — attacker (A) + victim (B), or more — and drive **register → verify → login → forgot-password → email/profile-update** and any email-gated flow (OTP, magic-link, invite, OAuth) **end to end**, without a human hand-feeding addresses or forwarding confirmation links. It is the enabler the Floor's *"controlled accounts, both sides"* rule needs, made self-service. The mailbox side is **Claude's own infrastructure** — it never touches the target; the browser ([AUTH-CRAWL.md](AUTH-CRAWL.md)) does the target side, and the target-side authorization gate is unchanged.

---

## 0 · What this is (and where it sits)

Every authenticated test needs controlled accounts, and the strongest access-control work needs **two same-role** accounts (A attacker / B victim) so a cross-boundary read is proven on *your own* data, never a real user's. Until now that meant the operator hand-creating mailboxes, registering, and forwarding every verification/reset link. This capability removes that friction: a disposable-mailbox API ([mail.tm](https://docs.mail.tm)) + a small client (`tools/mailtm.py`) let the system mint an address, register it on the target, **read its own inbox over the API**, pull the confirm/reset link, and hand it to the browser — repeatably, and for as many controlled identities as a test needs.

- **Input:** scope/authorization (an authorized engagement). No target credentials from the operator — the system provisions its own.
- **Driver:** `tools/mailtm.py` (the mailbox side — provider only) + the browser-operator ([AUTH-CRAWL.md](AUTH-CRAWL.md) A1, the target side).
- **Output:** a persistent **controlled-identity store** (`{label, address, password, account_id, token}` per mailbox) reused across sessions, feeding AUTH-CRAWL A1 sessions and the COVERAGE per-role access map; plus the email-lifecycle **leads** (reset/verify/update) routed to the `ato`/`oauth`/`mfa-bypass` cards.
- **Separation of concerns (the Floor hinge):** `mailtm.py` talks **only** to the mailbox provider — never the target. Triggering the target to *send* mail (signup, reset) and acting on the link is the browser's job, under the target's authorization. The mailbox is yours; the target is not.

---

## 1 · The controlled-identity Floor

- **Controlled = YOUR mailbox, both sides.** Every address is one the system just created on the provider. A + B are both yours. You receive only mail the target sends **to your own addresses**. **Never** register, log in as, point a reset at, or read the inbox of a **real user's** address — that is someone else's account, not a controlled one (`SYSTEM-PROMPT §1 rule 2`).
- **The provider is an external service — minimize exposure.** `mailtm.py` sends the provider only random local-parts + passwords it generated. **Never** put target-identifying or user-identifying text in an address, and never paste engagement context, found secrets, or the user's details into the provider. Mailbox contents (the target's emails to you) are **evidence** — redact third-party data and secrets in reports (`SYSTEM-PROMPT §1 rule 3`). mail.tm is public and ephemeral: never register anything you actually care about there, and never treat a mailbox as confidential.
- **Provisioning is autonomous; target-side *function-tests* keep the operator-fires gate.** Three tiers. **(1) Mailbox side** — creating mailboxes and reading your own inbox — is Claude's own infrastructure: fully autonomous, no target traffic, no operator-fire ever. **(2) Establishing a controlled session** on the target (register, verify, log in, on your own new account) is bounded setup — the same deliberately-launched exception `login-with-browser` runs under. **(3) Feature function-tests** — triggering a password reset, changing an email, submitting a confirm/reset token, OAuth consent, and every manipulation variant (host-header injection, token tampering, without-reauth) — are **active testing**: on a **third-party program** each is **staged for the operator to fire** (`SYSTEM-PROMPT §1 rule 6`); on a target **you own**, go wide. A reset-trigger or email-change *is* a state-changing submission, so it sits in tier 3, not tier 2 — the autonomy is in reading your mailbox, never in firing the request that fills it. Same line AUTH-CRAWL draws (`../architecture/browser.md`: a submit/send/change is recorded as a lead, never auto-clicked).
- **Secrets are report-only.** A reset token, OTP, or session value you receive is **evidence**, demonstrated on your controlled accounts — never reused to authenticate elsewhere, never used against a real user's account (`rule 3`).
- **Bounded — no mass registration.** A handful of controlled accounts (A/B + a few) is testing; scripting hundreds of signups hammers the target's signup/mail-send and is availability/abuse (`rule 4`). Keep it to what the test needs.
- **Respect program rules.** Many programs **forbid disposable-email signups** or **cap request rate**; some apps block mail.tm's domains outright. If the program forbids it, don't — provision differently or ask the operator. `mailtm.py` self-throttles under mail.tm's documented **8 req/s**.

---

## 2 · Provider — mail.tm (`tools/mailtm.py`)

[mail.tm](https://docs.mail.tm) is a free disposable-mailbox service with a clean API: no signup/API-key to use, a programmatic **session token**, and unlimited addresses — exactly what self-provisioning needs. API facts the client implements (host `https://api.mail.tm`, verified against the docs 2026-12-09):

- `GET /domains` → active domains (Hydra-wrapped: list under `hydra:member`). Pick an `isActive && !isPrivate` domain.
- `POST /accounts` body `{"address","password"}` → creates the mailbox (no auth). `422` = bad/invalid address (incl. taken).
- `POST /token` body `{"address","password"}` → `{"id","token"}`; send `Authorization: Bearer <token>` on everything else. (Token type/expiry undocumented — the client refetches on `401`.)
- `GET /messages[?page=]` (Bearer) → inbox (Hydra `hydra:member`; each item has `from{address,name}`, `to[]`, `subject`, `intro`, `seen`, `id`).
- `GET /messages/{id}` (Bearer) → full message; `text` is a string, **`html` is an array of strings** (join before scanning).
- `DELETE /accounts/{id}` (Bearer) → `204`, irreversible. `GET /me`, `PATCH /messages/{id}` (mark read) also exist.

The client is **provider-pluggable in spirit** — if a program blocks mail.tm, the same flow works against another API (MailSlurp, a self-hosted catch-all domain, etc.); add a sibling client. `mailtm.py` is stdlib-only, `python3 -I` safe, self-throttling, and never contacts the target.

---

## 3 · Provision controlled identities

```bash
# Point the store at the engagement dir (it holds throwaway creds+tokens — keep it OUT of git):
export MAILTM_STORE="$HOME/Targets/<engagement>/identities.json"
python3 tools/mailtm.py --selftest            # offline sanity (link-extraction + matching); run once
python3 tools/mailtm.py domains               # confirm an active domain exists / isn't blocked
python3 tools/mailtm.py new --label A-attacker   # mint mailbox + random creds + session → prints the address
python3 tools/mailtm.py new --label B-victim      # a 2nd controlled account → enables A/B authz testing
python3 tools/mailtm.py list                  # labels + addresses (creds stay in the store, masked here)
```

- **A + B are the point.** Two same-role controlled accounts are the baseline for IDOR/BOLA/tenant tests (`COVERAGE-MODEL.md §1c`): A reads/writes, B is the controlled victim — a cross-boundary hit is proven on *your* data, never a real user's.
- **More, on demand.** `new --label <name>` as many times as the test needs (role tiers, a 2nd tenant, an OAuth-IdP account) — bounded per §1.
- **Reuse across sessions.** The store persists each identity; later sessions `list`/`inbox` the same mailboxes instead of re-minting.

---

## 4 · The flows it unlocks (mailbox side autonomous · target side per authorization)

For each: the mailbox API does the receive/extract (autonomous, your infra); the target action is the **operator's to fire** on a third-party program (go wide only on a target you own) — and that includes the *baseline* state-changing submission (the reset-trigger, the email-change, the token submit), not merely the manipulation variants. Only establishing the controlled session (register/verify/login) and the inbox read run without an operator fire.

- **Register → verify** (tier-2 establish-session — bounded setup). Sign up on the target with the controlled address, then read the confirmation (autonomous inbox read):
  ```bash
  python3 tools/mailtm.py wait --label A-attacker --subject '(?i)ver(ify|ification)|confirm|activat' \
     --extract 'https?://[^\s"]*(confirm|verify|activat|token)[^\s"]*' --timeout 120
  ```
  → prints the confirm URL; open it in the browser → account live. (Account now feeds AUTH-CRAWL A1.)
- **Login.** Controlled creds from the store → `login_with_browser` (AUTH-CRAWL A1).
- **Forgot-password ("forget").** The operator fires the reset-trigger **to your own address** (staged on a third-party program; auto on a target you own); the mailbox read that follows is autonomous:
  ```bash
  python3 tools/mailtm.py wait --label A-attacker --subject '(?i)reset|password' \
     --extract 'https?://[^\s"]*(reset|token|recover)[^\s"]*' --timeout 120
  ```
  → the reset link/token (reading your own inbox is autonomous). **Submitting** that token back — and every reset-security test — are leads for the `ato` card, **staged/operator-fired on a third-party target**: token predictability/entropy, **host-header-injection** redirecting the reset link to an attacker host, token reuse-after-consume, token-not-invalidated-on-use, reset-without-old-password, user-enumeration via reset response/timing.
- **Email / profile update.** The email-change submit is operator-fired (staged on a third-party program); point it at a **2nd controlled mailbox** and the confirm-read there is autonomous. Staged tests: email-change-**without-reauth**, confirm-token tampering, change-of-record side effects.
- **MFA / OTP / magic-link.** If the app emails an OTP or magic link, `wait --subject '(?i)code|otp|sign.?in|magic'` receives it (autonomous read); submitting it to continue the flow is operator-fired on a third-party program. Active MFA-bypass tests → the `mfa-bypass` card, staged.
- **OAuth / SSO.** A controlled mailbox also gives you a controlled account at an email-based IdP for the `authorize`/callback flow on controlled accounts; the consent/callback submit is operator-fired on a third-party program. `redirect_uri`/`state`/account-link tampering → the `oauth` card, staged.
- **Invites / sharing.** The invite-send from A and the accept by B are operator-fired (both controlled accounts; staged on a third-party program); B's mailbox receives it autonomously — exercising tenant/role-grant logic with both sides controlled.

---

## 5 · Persistence & hygiene

- **Store = creds.** `MAILTM_STORE` holds mailbox passwords + session tokens (throwaway, but still secrets). The client writes it `0600`; keep it in the engagement dir, **git-ignored**, never published, redacted from evidence.
- **Reuse, then retire.** Reuse identities across sessions; `python3 tools/mailtm.py rm --label <name>` deletes the mailbox (and store row) when the engagement ends.
- **Tokens refresh themselves.** On a `401` the client silently re-fetches the token from the stored creds — no action needed.

---

## 6 · Handoff & write-back

- **Identities → [AUTH-CRAWL.md](AUTH-CRAWL.md) A1** (sessions, per role) **and `COVERAGE-MODEL.md §1c`** (the A/B + logged-out columns of the per-role access map — the access-control validator's baseline).
- **Email-lifecycle leads → cards:** reset/verify/update observations → `cards/vuln/` via the `ato` / `oauth` / `mfa-bypass` skills + [METHODOLOGY.md](METHODOLOGY.md) → `STAGE → [operator fires]` → the 8-gate ([VALIDATORS.md](VALIDATORS.md)).
- **Write-back:** controlled identities used + which lifecycle flows were observed vs staged → engagement memory (`FINDING-LIFECYCLE.md`); refutations (e.g. "reset token is a 256-bit CSPRNG, not predictable") are first-class.

---

## Related

- **Architecture:** [functions.md](../architecture/functions.md) (`provision_identity`, `read_mailbox`) · [browser.md](../architecture/browser.md) + [subagents.md](../architecture/subagents.md) (the browser-operator consumes the identities) · [AUTH-CRAWL.md](AUTH-CRAWL.md) (A1 sessions; the target side of every flow here).
- **Tool:** `tools/mailtm.py` (`--selftest` · `new` · `list` · `inbox` · `wait` · `read` · `rm`).
- **Skills (auto-load globally):** `ato` (reset/email-change/MFA/OAuth account-takeover paths) · `oauth` · `mfa-bypass` · `sec-88` (per-feature registration/reset/email-change abuse playbooks) · `jwt` (token shapes).
- **Cards (deep reference):** the account-takeover / password-reset / OAuth / registration vuln cards the lifecycle leads route to.
