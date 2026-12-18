# OAUT-05 — Discord account-link CSRF (missing `state`) → attacker Discord bound to victim → "Sign in with Discord" as victim

- **Class:** oauth-to-account-takeover (card P2.2 / P4.2 account-linking CSRF; missing/unvalidated state)
- **Surface:** `GET https://www.instant-gaming.com/user/connect/discord?context=register&...` (OAuth initiation) + its callback `/user/connect/discord` (Discord `redirect_uri`, hardcoded per sibling).
- **Evidence pointer:**
  - `ig-igv2-js-en-account.js:3083-3084` + `ig-igv2-js-en.js:7506` — Discord is both a **link** and a **login** mechanism (`loginWithDiscord`, `signin-btn-discord`), so a bound Discord identity = a login credential.
  - `~/Targets/instant-gaming.com/runsheet-discord-surface-2026-08-02.md:322` — sibling `finding-03` / `auth-surface-hunt-2026-06-15`: **"missing `state` on `/user/connect/discord`"** noted as a weakness.

## Identity / precondition
- **Operator-gated:** TWO controlled Discord accounts (attacker's + none-needed-for-victim), controlled IG victim account **D**, and the victim's own browser (operator-driven). Never coerce a real user's browser — demonstrate entirely on controlled D.

## Hypothesis
If the connect flow carries no (or an unvalidated) `state`, an attacker can: (1) begin the Discord link with the attacker's Discord, capture the resulting `?code=` callback URL *without* firing it; (2) force the controlled victim D's authenticated browser to replay `GET /user/connect/discord?context=register&code=<attacker_code>` — binding the **attacker's** Discord identity to D's IG account. Because Discord is also a *login* method here, the attacker then uses "Sign in with Discord" to log into D's account = ATO. The sibling only recorded "missing state" as a weakness; the link→login ATO ceiling was never demonstrated, and Discord-as-login (the mechanic that makes it ATO) is confirmed in the current bundle.

## Exact single variable
Presence/validation of the `state` parameter on the callback (baseline = normal flow with state; confirm = replay the callback cross-session / with state removed or reused).

## Baseline + requests (operator-driven, controlled D only)
```
# BASELINE (operator, manual, Network capture): run the normal Discord link on D once.
#   GET /user/connect/discord?context=register&guest=0&redirect_to=<in-site>
#   -> 302 discord.com/oauth2/authorize?...  (record: is there a state= param? is it bound to D's session cookie?)
#   approve -> callback GET /user/connect/discord?code=<D_code>[&state=<S>]  -> Discord linked to D
```
```js
// CONFIRM — cross-session replay: in D's authed jar, replay a callback built with the ATTACKER's captured code
// (operator pastes {{ATTACKER_DISCORD_CODE}} captured from the attacker's own aborted link flow). Single variable =
// whose code is in the callback / absence of a matching state.
fetch("https://www.instant-gaming.com/user/connect/discord?context=register&code={{ATTACKER_DISCORD_CODE}}",
  {credentials:'include', redirect:'manual'})
  .then(r=>console.log('OAUT-05 confirm', r.type, r.status));
```

## Oracle (per VALIDATORS.md oauth — account-link CSRF)
- **Susceptible:** after the cross-session replay, D's account shows the **attacker's** Discord identity linked (check `POST /en/discord/me` → `{user}` returns the attacker's Discord user), with no `state` that tied the callback to D's session. Confirm the ceiling: "Sign in with Discord" from a clean jar using the attacker's Discord logs into **D**.
- **Not vulnerable:** the callback requires a `state` bound to the initiating session (replay rejected), or linking a second identity requires step-up / re-auth.

## Escalation ladder
1. **Baseline** — map the flow; record whether `state` exists and is session-bound, and whether a given account can hold an attacker-chosen Discord binding.
2. **Confirm** — cross-session callback replay into D. Oracle = attacker Discord bound to D. Stop-if `state` enforced.
3. **Ceiling** — "Sign in with Discord" with attacker's Discord from a clean jar → identity oracle = D. One read, log out. (Login-direction ATO.)

## Why this is NOT dead ground
- Sibling `finding-03` only *noted* missing `state`; it never drove the account-link→login ATO. The decisive mechanic — Discord being a login method (`loginWithDiscord`/`signin-btn-discord`) — is confirmed only in the **current** com2 bundle, which upgrades "missing state" from a weakness note to a full ATO hypothesis. This is a different impact/rejection reason than the bare note.
- com2 is a separate workspace; the binding behavior has not been fired here. Honest caveat: if `state` turns out to be present and session-bound on com2, this is REFUTED quickly at the baseline.

## Score: 6.0  (impact H — ATO · exploitability L — needs state truly absent + a victim-browser replay step · evidence M — login mechanic confirmed, state-absence inherited from sibling + must be re-verified on com2)
