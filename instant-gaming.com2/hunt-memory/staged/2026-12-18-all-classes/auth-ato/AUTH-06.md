# AUTH-06 — Password-reset email-parameter pollution (second recipient; CVE-2023-7028 shape)

**Class:** reset-password (P2.3 email-param pollution). **Status:** STAGED (desk). Operator fires in a logged-out browser, one variant per IP-hour window. **Low base rate (~2-3%) — net-new on com2, decisive in one fire.**

## Surface + evidence
- `POST /en/lost-password/ process=lostpassword {email, g-recaptcha-response, usid}` — unauth, invisible reCAPTCHA v2, usid single-shot per render, **no X-IG-NONCE** (sibling `~/Targets/instant-gaming.com/runsheet-pwreset-multirecipient-2026-12-12.md` §2; com2 form `recon/deep-recon-2026-12-12/live/www/pages/en_lost-password.html` L3797-3809).
- Rate limit = **3/hr IP-keyed** (sibling §2). Reset link = `/en/lost-password/<uid>-<32char>.<ts>/` (uid identifies the account — the oracle).
- **Host-header poisoning on reset is already REFUTED** (DEADGROUND §D srv-07 "mailer base-URL fixed") — email-param pollution is a **different mechanism** (recipient smuggling at lookup/mailer, not link-host rewriting), never fired on www in either workspace (sibling §1 "staged in many places, fired in none"; com2 journal = 0 www lost-password fires).

## Identity / precondition
- Victim = owned A (`gamer-e92adsdef4`, password-only — must have **no linked social**, else the `confirm` unlink branch fires; sibling §3). Attacker inbox = a fresh owned mail.tm mailbox B (never registered on IG).
- reCAPTCHA (operator solves) + IP budget shared with AUTH-02/03.

## Hypothesis
When the `email` field is list-shaped, the reset handler resolves the account by one element but sends the reset link to an attacker-added recipient (PHP array `email[]=A&email[]=B`, or comma `A,B`) → owned mailbox B receives A's reset link (uid=A).

## Single variable
The `email` body field shape only, one change per request, against the scalar R0 baseline.

## Baseline + modified (operator; DevTools before Submit, native request)
```
R0 control:  email=<A>                               → EXPECT success JSON; one mail to A (uid=A); B empty. Capture the never-recorded success body + raw mail headers (Mailgun HTTP-API vs SMTP — settles the CRLF sub-lane).
R1 array:    email[]=<A>&email[]=<B>                  → DevTools: rename #ig-email to email[], append hidden email[]=<B>, then $(form).serialize()
R2 comma:    email=<A>,<B>   (type A,B in the field — page validator is unanchored, passes)
```
DevTools helper for R1 (from sibling §5):
```js
(() => { const f=document.getElementById('ig-lostpassword-form');
  const i=f.querySelector('input[name="email"]'); i.value='A_EMAIL'; i.name='email[]';
  const h=document.createElement('input'); h.type='hidden'; h.name='email[]'; h.value='B_EMAIL'; i.after(h);
  return $(f).serialize(); })();
```

## Oracle (`methodology/VALIDATORS.md`, reset-password)
- **CONFIRMED:** mailbox B receives an IG reset email whose link is `/en/lost-password/<A_uid>-<token>.<ts>/` (uid=A, ts=this fire's second). OR A's copy lists B in `to`/`cc` (mail.tm `inbox --json`).
- **Closed (TypeError):** `email[]` → 5xx/non-JSON (sibling: shared `getUserByEmail(string)` TypeErrors on arrays) = that family dead; a trace is a separate Info note (do not inflate).
- **Clean negative:** success shape, mail only to A — lookup resolved the stored address; no exfil.

## Escalation ladder (stop IMMEDIATELY on any delivery to B)
| rung | request | oracle | stop_if |
|---|---|---|---|
| R0 | scalar control + capture mail transport headers | success + mail to A only | — |
| R1 | `email[]` array | B gets A's link / A's copy cc's B | 5xx/TypeError → family closed |
| R2 | comma list | B gets A's link | success+A-only → lookup exact, close string family |
| usability | open the B-delivered link once in a clean profile → `302 ?process=newpassword` renders `#ig-newpassword-form` hidden `user_id=<A_uid>` → screenshot, STOP | the link opens A's reset form | — |
Do not complete a reset unless retiring a confirmed link to a known operator password.

## Honest ceiling
Pre-auth ATO of any account whose email is known (Critical), proven on owned A only — IF confirmed. Base rate low (exact-lookup + request-input-as-recipient both required). Value even on a negative: captures the never-recorded success body + mail transport headers (settles the CRLF sub-lane for the sibling).

## Why NOT dead ground
DEADGROUND srv-07 refuted **host-header** poisoning (link-host rewrite); this is **recipient smuggling** via the email field — a distinct rejection reason (lookup/mailer recipient handling), explicitly staged-but-never-fired on www in both workspaces. New evidence = none needed to re-stage (it was never fired, not refuted).

## On block
- **Likely control:** exact-match lookup + `getUserByEmail(string)` TypeError on arrays (sibling honest prior = clean negative).
- **Next single experiment:** JSON body (`Content-Type: application/json`, `{"email":["A","B"],...}`) only if R1 returned a Symfony "non-scalar" 400 hinting `getPayload()` JSON parsing (sibling §5 J0/J1).

## Floor
Owned A + owned B only; never a non-owned address; one variant per 3/hr IP window; stop on first B delivery; no reCAPTCHA automation; no IP rotation (the limiter is a control, not a target); `confirm()` dialog → Cancel + abort (unlink is a state change); redact tokens (keep first/last 4). IP budget coordinated with AUTH-02/03.
