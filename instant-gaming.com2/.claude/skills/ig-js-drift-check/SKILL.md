---
name: ig-js-drift-check
description: Check whether www.instant-gaming.com redeployed its JS (the ?v= cachebuster) and whether the /min/ bundles gained new verbs, endpoints or sinks. Use when a new ?v= value is seen, before firing any desk lead that comes from the JS corpus, or when the operator asks "did the JS change?".
---

# IG JS drift check

## When to use
- A `?v=` value appears on `/min/ig-igv2-js-en*.js` that differs from the last recorded one (currently `04f86024`, 2026-12-15; byte-identical to 0bd3808d).
- Before firing a desk lead that comes from the JS corpus (getFriends, getUserGames, supportThread markdown, recap, toggle_feedback_ban, discord redirect_to, backoffice upload).
- Do NOT use it as a periodic "just in case" recon pass. Without a new `?v=` value it only re-confirms what is already known.

## Floor gate (first)
This sends live GETs to www, so the **operator must say "go"** before you start. www only: never clutch (blocked for our source) and never `/en/user/*`. No cookies, and the browser must be **logged out**.

## Procedure
1. **Read the baseline from disk** (no traffic): `recon/deep-recon-2026-12-14/verify/js-drift/`
   `baseline-verbs-union.txt` (125 known verbs), `live-verbs-c60f23d9.txt`, `hashes-0bd3808d.txt`, `MANIFEST.md`.
2. **Get the current cachebuster:** in the **built-in browser** (isolated, with no personal session), load `https://www.instant-gaming.com/en/` and read the `?v=` on the `/min/` script tags. If it matches the last recorded value, **STOP**: no drift, log one line, done.
3. **Re-harvest:** from that same page, run a same-origin `fetch` on each of the ~30 `/min/ig-igv2-js-en-*.js?v=<new>` bundles. The browser has already passed the CF managed challenge, so each one should return 200. Space the requests out; never run them in parallel bursts.
4. **Diff in-page and keep only the structure:** compare UTF-8 byte length and sha256 against the hashes file, then extract `process:` verbs, URL/endpoint strings and sink counts (`innerHTML`, `v-html`, `.html(`, `igSanitizeHtml`, `igRenderMarkdown`).
5. **Classify:**
   - every bundle byte-identical → cachebuster-only deploy, so no re-mine is owed
   - bytes changed but 0 net-new verbs, endpoints or sinks → routine rebuild, and the lead-set stays current
   - any net-new verb, endpoint or sink → **re-mine that bundle**, then run each new item through the hypothesis loop
6. **Save before you reason:** create `recon/js-drift-<date>/` holding `hashes-<v>.txt`, `live-verbs-<v>.txt`, `NETNEW-*.txt` and a short `MANIFEST.md`.
7. **Write back:** add one line to `hunt-memory/journal.jsonl`, and update the "last recorded ?v=" in this skill and in the memory file `deep-recon-changewatch-2026-12-14`.

## Pitfalls
- **curl on `/min/` is dead.** Since 2026-12-14 it gets a CF managed challenge (403, "Just a moment…"). Do not craft headers or a `cf_clearance` to get past it; that is bot evasion and the floor forbids it. Use the browser.
- **A challenge page is not a bundle.** A 403 interstitial will show up as "changed bytes" in a hash diff. Quarantine those files and never diff them.
- **Count bytes, not characters.** JS string `.length` gives fake deltas on minified UTF-8. Use `new TextEncoder().encode(s).length`.
- **Claude-in-Chrome redacts minified JS** in its output, so you cannot save raw bytes through it. Keep the structural extract, and only save raw files when you can do it cleanly.
- **The operator's real Chrome may be logged into a NON-controlled account**, so use the built-in browser for this check.
- **Bare `/en/` is CF-cached.** Use a cache-busting control when a response looks the same as before.

## Verification
- Every `/min/` fetch returned 200 and none of the bodies is a challenge page.
- The verb count was compared against the 125-verb union, and the result was written to disk.
- The journal line and the new `?v=` were recorded.
