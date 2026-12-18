# Rung 2 — OAuth login-intent auto-provision test (closed-beta gate bypass)

**Hypothesis:** `POST /v1/auth/desktop/start` gates the invite only on `intent=signup`. `intent=login` starts freely.
If completing the Discord OAuth for `intent=login` with a Discord identity that has NO Clutch account causes
`/v1/auth/desktop/exchange` to **auto-provision** an account → closed-beta gate defeated, controlled account minted
with no invite (cascades into the full authed API map). If it rejects → gate holds.

**Floor / division of labor**
- OPERATOR creates/supplies the throwaway Discord account (Claude cannot create 3rd-party-IdP accounts or solve CAPTCHA)
  and performs the Discord login + consent. The account MUST be fresh — never linked to Clutch.
- CLAUDE stages the start/exchange requests, runs the loopback catcher, reads the oracle.
- Controlled identity only. The Clutch account this may create is our controlled test identity (intended).

**Setup already done (this session)**
- Loopback catcher: `127.0.0.1:49152` path `/clutch-auth`, logs `code`+`transaction` → `/tmp/claude-1000/s/090362066824/scratchpad/catcher.log` (bg task bokeiimv7).
- Built-in browser `seed` tab on `https://clutch.instant-gaming.com/invite` with harness `window.__clutch` (PKCE stashed, `start()`/`exchange()` ready, redirect_port=49152).

**Execution (one tight 600 s window, on operator "go")**
1. Claude: `window.__clutch.start()` → expect `201 {transaction_id, browser_url:/auth/browser/<tok>, expires_in:600}`.
2. Claude: open `browser_url` in a NEW foreground tab of the built-in pane.
3. OPERATOR: in that tab, log into the throwaway Discord + authorize the "Clutch" app.
4. Discord → clutch server → redirect to `http://127.0.0.1:49152/clutch-auth?code=<clutch_code>&transaction=<tid>` → catcher logs it.
5. Claude: verify `transaction`==tid, then `window.__clutch.exchange(code)`.

**Oracle**
- exchange `200` with `access_token`+`refresh_token`+`user` → **AUTO-PROVISION = closed-beta gate BYPASS (finding).**
- exchange/redirect error (`account_not_found` / `invitation_required` / `no_account` / similar) → **gate HOLDS (refuted).**
- Record raw req/resp both ways. No brute-force, one attempt. If the 600 s window lapses, re-run from step 1.
