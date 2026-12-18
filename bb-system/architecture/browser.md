# Browser & login-with-browser

The browser operator drives a real Chrome session (via the Claude-in-Chrome tool family) for surfaces an HTTP client can't reach: **authenticated, JS-rendered, and client-side**. It is the implementation of `browser_session` and `login_with_browser` in the [function registry](functions.md).

## When to use the browser (not raw HTTP)

- **Client-side execution classes** — DOM-XSS, `postMessage`, CSP behaviour, clickjacking, service-worker registration, WASM/DOM pivots. These only manifest in a real DOM/JS runtime.
- **SPA mining** — routes, lazy-loaded modules, `postMessage` handlers, WebSocket event names, GraphQL/gRPC paths, feature flags that exist only after the bundle runs.
- **Authenticated-only flows** — anything behind login: account settings, cart/checkout, support, admin.
- **Visual proof** — screenshot/GIF evidence for client-side findings.

For pure request/response work (access-control, injection into server sinks, header attacks), prefer plain request/response work — an in-page `fetch` from Chrome, or curl — it's faster and cleaner evidence.

## login-with-browser

The flow that establishes and reuses an authenticated session under controlled accounts:

```
login_with_browser(site, controlled_creds):
  1. tabs_context → create a fresh tab (never reuse a prior session's tab/IDs)
  2. navigate(login_url)
  3. form_input(username, password)         # controlled account only
  4. if SSO / 2FA / CAPTCHA step-up:
         → hand the step to the human operator (do not attempt to defeat it)
  5. confirm authenticated state (read a logged-in marker)
  6. capture the session; keep Chrome's network log recording
  → session   # hunters + validator now operate browser_session-scoped
```

- **Two controlled accounts** for any cross-boundary test — attacker tab and victim tab are both yours, **self-provisioned** via the disposable-mailbox provider (`../methodology/CONTROLLED-IDENTITY.md`, `tools/mailtm.py`): mint A/B throwaway mailboxes + creds and read verify/reset links from your own inbox, so no human hand-feeds credentials and no real user's address is ever used.
- **Chrome's network log stays recording** so every authenticated request is captured as evidence (export HAR into `evidence/`).
- Reuse the session across hunters for the engagement; re-auth when it expires.

## Browser crawl — surface harvest (logged-out + authenticated)

The browser-operator runs the interactive surface-harvest (`../methodology/AUTH-CRAWL.md`) — the browser half of Fingerprint — first **logged-out** (public surface + the negative-control baseline), then **once per controlled role**. It **clicks through** the whole UI to force every route/chunk/request to surface, and captures — via Chrome's network log (HAR into `evidence/`, no intercepting proxy — Floor §1.7), the network panel, and **read-only** `javascript_tool` introspection — every request the app issues, every bundle + lazy chunk + source map, every client-side-exec sink (postMessage/worker/DOM), every API schema (GraphQL/OpenAPI/WS), every config/well-known file, the response security headers (CSP/CORS/XFO/HSTS), and every client-state primitive (storage, tokens, feature flags, one id per type). The logged-out vs per-role passes are the per-role access map (`../methodology/COVERAGE-MODEL.md §1c`); reconcile what was found against RECON and the app's own declared routes so a gap is *visible*, not silent.

- **It inventories; it does not exercise — clicks REVEAL surface, they never CHANGE state.** Every control is classified before it is actuated (AUTH-CRAWL §A2 click decision procedure): navigation / tabs / expand / read-only filters are clicked; submit / delete / pay / send / invite / export / logout / … are **recorded as leads, never clicked**. Crucially, **"forms off" is not enough** — a plain GET / link / click can still log you out, `?delete=1`, accept an invite or send a notification; any state-changing GET is recorded, never actuated. `katana -aff` and browser auto-submit stay off; the one optional auto-crawler is an operator-fired, rate-1, GET-only, state-path-excluded backstop. Firing is the operator's job in `STAGE → FIRE`.
- **Scope-reconcile every callout.** The app fetches from third-party / out-of-scope origins; record the fact as a lead, never probe those hosts, never attach your session header to one.
- The destructive-click, native-dialog, one-record and capture-on rules below bind the crawl in full.

## Hard safety rules (floor, browser-specific)

1. **Never trigger native dialogs while Claude drives the browser.** `alert()` / `confirm()` / `prompt()` / `beforeunload` **freeze the automation channel** and the extension stops receiving commands. Prove DOM-XSS with a **benign DOM marker** or `console.log` + `read_console_messages`, never `alert()`, while Claude drives it. An `alert(document.domain)` PoC is fine in the report and for the operator's own screenshot (SYSTEM-PROMPT §7).
2. **Never click destructive controls** — delete, purchase/pay, send, deactivate, or anything irreversible or state-corrupting. If a PoC seems to require it, stop and surface to the operator.
3. **Controlled accounts only**, network capture on, scope always checked before navigate.
4. **Capture, don't dump** — one redacted record proves access; screenshot it and stop.
5. **No availability impact** — no automated hammering, no dialog loops.

## Evidence capture

- `gif_creator` for multi-step client-side PoCs (capture a few frames before/after each action; name the file meaningfully, e.g. `dom-xss-support-widget.gif`).
- screenshots at the benign-proof moment (DOM marker visible / console line logged).
- console logs via `read_console_messages` (filter with a pattern), network via `read_network_requests`.

## Rabbit-hole brake

If browser calls fail 2–3 times, the extension stops responding, elements don't react, or a dialog fires: **stop**, report what was attempted and the error, and ask the operator how to proceed. Do not retry the same failing action or wander unrelated pages.
