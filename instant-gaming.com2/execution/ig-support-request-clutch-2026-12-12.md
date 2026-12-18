# DRAFT — IG support-form request (clutch access + test invite code + scope)

**Send via:** https://www.instant-gaming.com/en/support/ (the program's only intake channel) — **operator sends; not sent by Claude.**
**Before sending:** fill the two `<…>` placeholders. **Do NOT paste the source IP** into the message (offer it privately
if they ask). When a ticket ID comes back, record it in `scope.md` next to the other safe-harbour tickets.
**Why one ticket:** it can unblock all three walls at once — the Cloudflare block on automated tooling, the closed-beta
invite gate, and the desktop-client scope question. (Updated 2026-12-15 after the client was analysed; see
`execution/runsheet-clutch-installer-reversed-2026-12-15.md`.)

---

**Subject:** Bug bounty testing — clutch.instant-gaming.com: Cloudflare block on automated tooling + test invite code + scope

Hello,

I'm a security researcher taking part in your bug bounty programme (scope per your published guidelines:
instant-gaming.com, its publicly discoverable subdomains and its public APIs). <Optional: my earlier ticket reference: …>

**1. Cloudflare block on automated clients.** Since about 18:50 UTC on 11 December 2026, requests to
clutch.instant-gaming.com from command-line / automated clients return the Cloudflare page "Sorry, you have been
blocked" (e.g. a plain `GET /v1/auth/providers`), while www.instant-gaming.com is unaffected from the same connection —
so it looks like a rule specific to clutch. A standard web browser reaches clutch normally, so I have been able to
continue only manual, low-volume, read-only testing in a browser; my usual automated tooling remains blocked. I have
not tried to disguise or spoof my tooling to defeat the block. Recent Cloudflare Ray IDs:
- `a6a73ceaeb7c38b8-MRS` — 15 December 2026, ~17:41 UTC
- `a68d0da38997e22c-MRS` — 12 December 2026, 13:25 UTC
- `a687c9339bd09818-MRS` — 11 December 2026, ~22:04 UTC

Could you tell me whether this block is intentional and, if you're happy for testing to continue, allowlist my testing
traffic? My IP changes periodically, so a header-based exception (a header value you choose, which I'd send on every
request) is likely more practical than an IP allowlist.

**2. Test invite code / accounts.** I've mapped the Clutch public API and have a set of low-risk authenticated test
cases ready (object-ownership / access-control checks on my own data, settings handling, etc.), but the closed-beta
invite gate blocks all testing behind login. I've confirmed the gate is correctly enforced on every account-creation
path I could reach (it cannot be bypassed), so I can't proceed without a legitimate credential. Could you provide one
Clutch beta invite code, or two test accounts, so I can test the authenticated API using only my own accounts and no
real users' data?

**3. Desktop-client scope.** The Clutch Windows desktop client is publicly downloadable without authentication via the
update API (`/v1/updates/check` returns the installer URL). Most of the authenticated auth/API flow lives in that
client. Before doing any client-side testing I'd like to confirm whether the Clutch desktop client (and gaming-cdn.com)
are in scope for the programme. I'll note that the auto-update path looked well-implemented (signed, with publisher
verification) — I'm asking about scope, not reporting an issue here.

I'm happy to share my source IP privately if that helps with the allowlist, and to hold any authenticated testing until
I have a test credential and your confirmation on scope.

Thank you,
<name / researcher handle>
