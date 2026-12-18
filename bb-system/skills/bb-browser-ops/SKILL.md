---
name: bb-browser-ops
description: Browser operations for bug-bounty engagements: when to use the browser, login-with-browser, the safe-click surface harvest (AUTH-CRAWL), controlled identities via mail.tm, Chrome network-log evidence capture. Load before any browser-driven, authenticated, JS-rendered or client-side work.
---

# Browser & login-with-browser

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here.

Use the browser (`architecture/browser.md`) when the surface is **JS-rendered, authenticated, or client-side**: DOM-XSS, postMessage, CSP, clickjacking, service-worker, SPA route/bundle mining, and any flow that only exists after login.

- **login-with-browser**: establish a real authenticated session (credentials / SSO / 2FA — hand the human the step-up when needed), capture it, and let the hunters and validator operate under it. Controlled accounts only. Run the **browser surface-harvest** (`methodology/AUTH-CRAWL.md`) — an interactive crawl that safely clicks through the entire UI logged-out and then per role, inventorying every route, request, bundle/chunk, client-side-exec sink, API schema, file and client-state primitive; clicks reveal surface, and it never fires the state-changing controls it records (a GET/link counts). Controlled accounts are self-provisioned via a disposable-mailbox provider (`methodology/CONTROLLED-IDENTITY.md`, `tools/mailtm.py`) — mint A/B throwaway mailboxes+creds and read verify/reset/OTP links from your own inbox; never a real user's address.
- **Chrome is the browser, direct — no intercepting proxy.** Keep its network log recording and export HAR into `evidence/`. Capture screenshots/GIF for client-side proof.
- **Never trigger native dialogs while Claude drives the browser** (`alert`/`confirm`/`prompt`) — they freeze automation. Prove DOM-XSS with a benign DOM marker / `console.log`, not `alert()`; an `alert(document.domain)` PoC is fine in the report and for the operator's own screenshot. Never click destructive controls.

Before any authenticated rung, also run skill `bb-authed-preflight`.
