---
name: bb-js-drift-check
description: Detect whether a target redeployed its front-end JS (cachebuster / bundle hash change) and whether the bundles gained new endpoints, verbs, flags or sinks since the last harvest. Use when a new cachebuster or bundle hash is seen, or before firing desk leads derived from an older JS corpus.
---

# JS drift check

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here.

## When to use
- A bundle URL's cachebuster (`?v=`, content hash in the filename) differs from the last one recorded in engagement memory.
- Before firing a desk lead that was mined from an older JS corpus.
- Not as a periodic "just in case" pass: with no new cachebuster it only re-confirms.

## Floor gate
Live GETs of the app's own public assets — recon exception, but the operator says "go" first. Logged out, no cookies, spaced requests, in-scope hosts only.

## Procedure
1. **Baseline from disk** (no traffic): the last harvest's hashes / verb list / endpoint list under `recon/` (engagement memory says where).
2. **Current cachebuster:** load one public page, read the bundle refs. Same as recorded → **STOP**, log one line.
3. **Re-harvest:** fetch every referenced bundle and lazy chunk (plus any `.map`). If plain HTTP fetches get a bot challenge, use a real browser — load the page normally, then same-origin `fetch` the assets. Never craft clearance cookies or headers to slip a challenge.
4. **Diff structure:** UTF-8 byte length + sha256 per bundle; extract endpoints/URL strings, RPC verbs/actions, feature flags, and sink counts (`innerHTML`, `v-html`, `dangerouslySetInnerHTML`, `.html(`, `eval`, `postMessage` listeners, sanitizer calls).
5. **Classify:** byte-identical → cachebuster-only, no re-mine · changed but 0 net-new → routine rebuild, lead-set stays current · any net-new → re-mine that bundle and feed each new item into Hypothesize.
6. **Persist** under `recon/js-drift-<date>/`: hashes, verbs, NETNEW lists, short MANIFEST.md (Brain §9.1).
7. **Write back:** one `journal.jsonl` line; update the recorded cachebuster in engagement memory (and in the target's project skill if it has one).

## Pitfalls
- A challenge/interstitial page saved as a "bundle" shows up as changed bytes — quarantine, never diff it.
- JS string `.length` ≠ bytes on minified UTF-8 — use `new TextEncoder().encode(s).length`.
- Browser-tool output may redact or truncate minified JS — keep the structural extract when raw bytes can't be saved cleanly.
- CDN-cached pages: use a cache-busting control before concluding "unchanged".

## Verification
Every bundle fetched 200 with no challenge body · counts compared against the recorded baseline · results + new cachebuster written to disk and memory.
