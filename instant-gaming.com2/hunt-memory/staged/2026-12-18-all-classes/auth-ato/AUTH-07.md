# AUTH-07 — Unicode/best-fit email-canonicalization collision (identity vs delivery mismatch)

**Class:** unicode-normalization + account-takeover (Unicode arm) + registration-vulnerabilities (canonical-collision). **Status:** STAGED (desk). Operator registers (reCAPTCHA). **Low prior — net-new on com2, decisive in one register fire.**

## Surface + evidence
- Email equality is load-bearing across register / `changeemail` / reset-lookup. The uniqueness/identity check and the delivery/stored-identity step are separate canonicalization points; the bug exists iff they disagree (sibling `~/Targets/instant-gaming.com/runsheet-bs1-unicode-email-normalization-2026-12-03.md` — **staged, never fired**, held on Burp+live.json which are now satisfied).
- IG Smarty **does** HTML-encode user fields on server-rendered output (journal line 38 nickname probe) but **Unicode/NFKC email canonicalization has never been probed** on com2 — no record in journal/DEADGROUND.
- Register is reCAPTCHA-gated; D/E spare mailboxes exist (journal line 75).

## Identity / precondition
- Owned "victim" base = an operator-controlled mailbox (e.g. `victimbox@<owned-collab-domain>`), so every collision target is yours. Attacker registers a Unicode twin. Operator solves reCAPTCHA for the register fires.

## Hypothesis
The uniqueness lookup at register (or reset-lookup) canonicalizes an address (NFKC/casefold/best-fit) differently from the delivery/stored-identity step, so a raw Unicode twin (`ｖｉｃｔｉｍｂｏｘ@…`, U+FF56… → NFKC → `victimbox`) either (a) collides onto the victim's canonical identity while the confirm link ships to the attacker's raw mailbox, or (b) creates two accounts that share a folded delivery target — a zero-interaction ATO / account-linking primitive.

## Single variable
One Unicode transform per register attempt, against the recorded ASCII baseline (fullwidth local-part first; then fullwidth structural `＠`/`．`; then compatibility ligature; then KELVIN `K`→`k`).

## Baseline + modified (operator)
```
Rung 0: register victimbox@<owned-domain> normally; record account existence, stored email, confirm-link target.
Rung 1: register (or changeemail-to) the fullwidth twin ｖｉｃｔｉｍｂｏｘ@<owned-domain>  (one transform)
        bytes: %ef%bd%96%ef%bd%89%ef%bd%83%ef%bd%94%ef%bd%89%ef%bd%8d%ef%bd%82%ef%bd%8f%ef%bd%98@...
```
Local echo check (desk, no traffic): `python3 -I -c "import unicodedata,urllib.parse as u;print(u.quote(unicodedata.normalize('NFKC','ｖｉｃｔｉｍｂｏｘ')))"` confirms the fold target before firing.

## Oracle (`methodology/VALIDATORS.md`, unicode-normalization / registration)
- **Vulnerable:** uniqueness check rejects the twin as duplicate (Point 1 folds) **AND** the confirm link delivers to the attacker's raw fullwidth mailbox while the account binds the victim's canonical identity → collision/linking primitive; OR uniqueness accepts it as new but the two accounts share one folded delivery target (reset/confirm drivable to the attacker box).
- **Clean negative (honest prior):** both points canonicalize identically → accepted-and-isolated, no collision. Log the algorithm (NFC/NFKC/casefold) and move to the next transform; close after the structural-delimiter variant.
- **False-positive trap:** a homoglyph that merely *looks* alike but does not fold to identical bytes is a true negative, not a miss (capture the normalized downstream value).

## Escalation ladder (controlled accounts, one-record proof)
| rung | request | oracle | stop_if |
|---|---|---|---|
| R1 | register fullwidth twin | duplicate-reject (fold) or accept-new | both-isolated → next transform |
| R2 | if fold: observe which mailbox the confirm link hits | link → attacker raw box, identity → victim canonical | → collision confirmed |
| R3 | if accept-new-shared: drive victim reset/confirm to the attacker box | attacker box receives victim artifact | — |
Stop at the benign proof (account-linking demonstrated on two owned accounts). Never a real user's domain.

## Honest ceiling
Zero-interaction ATO via cross-endpoint normalization mismatch (High/Critical) IF confirmed; realistic prior = clean negative (well-built PHP/Symfony folds consistently). Validator sets the band. Also the sibling alternate vector: test the **reset-lookup** email path (separate code path from register) before abandoning the class.

## Why NOT dead ground
Unicode email canonicalization has never been fired on com2 (no journal/DEADGROUND record). The nickname-encoding probe (journal line 38) covers HTML output encoding, a different property. Sibling BS1 was staged-but-never-fired (prereqs now met). New evidence = the class is genuinely untouched here.

## On block
- **Likely control:** consistent NFKC fold on both points → isolated accounts.
- **Next single experiment:** fullwidth structural delimiters `victimbox＠owned．domain` (U+FF20/U+FF0E) — tests whether the parser NFKC-folds routing chars (higher impact, changes routing not just local-part).

## Floor
Owned mailboxes + owned collab domain for every "victim"; never a real user's domain (would target a third party); benign markers; one-record-and-stop on any third-party data; register fires are reCAPTCHA-gated (operator), low volume.
