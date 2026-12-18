# DRAFT — IG support-form request (scope + ownership confirmation for instant-gaming.gg)

**Send via:** https://www.instant-gaming.com/en/support/ (the program's only intake channel) — **operator sends; not sent by Claude.**
**Before sending:** fill the `<…>` placeholder. Keep this separate from the clutch ticket and from the IG Hosting secrets report
(`findings/flutter-vendor-secrets-2026-12-13/`, its own ticket). The operator confirmed servers.instant-gaming.com in scope on
2026-12-13, so this ticket no longer asks about it. It asks one scope question only (no finding).
When a ticket ID comes back, record it in `scope.md` next to the other safe-harbour tickets, with IG's answer on ownership.
**Why ask instead of test:** instant-gaming.gg is not a subdomain of instant-gaming.com, `scope.md` does not list it (not in scope,
not in the defensive-registration cluster, not in REJECTED), and its WHOIS registrant is "Aliasing DMCC" — not an established IG
identity. Floor rule 1: ambiguous scope → verify, do not test. Proving the takeover would also need an account at DNSimple, which
only the operator may create, and a zone claim, which only the program may authorise.

**Evidence behind it (passive only, nothing sent to the domain):** `recon/deep-recon-2026-12-12/round3-desk/gg/` —
parent delegation (`dns-parent-delegation.txt`), the four DNSimple nameservers answering REFUSED and public resolvers SERVFAIL
(`dns-delegated-ns-and-resolvers.txt`), 8 GoDaddy DV certificates 2025-02-03 → 2026-04-01 (`ct-exact.json`), zero Internet Archive
captures (`cdx-*.json`), and the single on-disk reference: `gameserverDomain` in the archived IG Hosting config
(`round2/archive-js/servers-flutter/core-config_cachebuster=1758915653694@20250926194053.json`). Verified by an independent
Opus-4.8 verifier (6/7 claims verified; the 7th is a low-confidence interpretation of certificate timing).

---

**Subject:** Bug bounty — scope/ownership confirmation for instant-gaming.gg

Hello,

During recon under your bug bounty programme I found the domain `instant-gaming.gg` used as the `gameserverDomain` in the
configuration of the Instant Gaming Hosting product. It is not a subdomain of instant-gaming.com, and its public WHOIS lists the
registrant as "Aliasing DMCC", so I would like to confirm ownership and scope before doing anything.

The domain is registered, but its DNS is a lame delegation: all four DNSimple nameservers it is delegated to answer REFUSED, and
public resolvers return SERVFAIL, so no zone is being served. Certificate Transparency shows certificates for it up to April 2026.
This is the "Sitting Ducks" pattern, which can allow a domain takeover if the DNS provider lets an unrelated account create the zone.

I have not attempted to claim the zone and have created nothing. Could you please:

1. Confirm whether `instant-gaming.gg` is owned or operated by Instant Gaming (or by a vendor acting for you), and whether it is in
   scope for the programme.
2. If it is in scope, authorise one reversible proof only: I would create the zone in a DNSimple account I control, publish one
   random TXT record, confirm it resolves through the delegated nameservers, and then delete the zone immediately — no other
   records, no web content, no email, no disruption.

If it is out of scope or belongs to a third party, I will record it as informational and take no further action. Either way, you
may want to remove the stale DNSimple delegation (or recreate the zone) so nobody else can claim it.

Thank you,
<name / researcher handle>
