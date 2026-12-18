# DRAFT — IG support-form request (ownership/scope confirmation for logic-sunrise.com)

**Send via:** https://www.instant-gaming.com/en/support/ (the program's only intake channel) — **operator sends; not sent by Claude.**
**Before sending:** fill the `<…>` placeholder. Keep this separate from the clutch ticket, the instant-gaming.gg ticket
(`execution/ig-support-request-instant-gaming-gg-2026-12-13.md`), and the IG Hosting secrets report. It asks one scope question
only (no finding). When a ticket ID comes back, record it in `scope.md` next to the other safe-harbour tickets, with IG's answer
on ownership. Do NOT paste the source IP or any personal detail into the message.
**Why ask instead of test:** logic-sunrise.com is not a subdomain of instant-gaming.com, `scope.md` does not list it (not in scope,
not in the defensive-registration cluster, not in REJECTED), and ownership is unconfirmed. Floor rule 1: ambiguous scope → verify,
do not test. Your support team confirmed asset-discovery is in bounds, which is why this is a question and not a test.

**Evidence behind it (passive only — registry/DNS/CT/archive; nothing was sent to logic-sunrise.com):**
Pass `recon/osint-estate-2026-12-14/` (see `MANIFEST.md`).
- Signals *for* an IG tie (each shared with the confirmed estate, none of them IG-exclusive):
  - Cloudflare nameserver pair `bob.ns.cloudflare.com` + `gail.ns.cloudflare.com` — identical to instant-gaming.com and
    gaming-cdn.com, and (across the 905 brand-variant candidates swept this pass) seen only on IG-linked domains
    (`raw/dns/summary.tsv`, `analysis/brand-sweep.*`). Caveat: Cloudflare NS pairs are drawn from a shared pool and are
    **not** account-unique, so co-occurrence ≠ same account.
  - Registrar GoDaddy.com, LLC, with the same `11:59:59Z` expiry-time convention (`raw/rdap/logic-sunrise.com.json`).
  - Mail: Google Workspace MX **plus** Mailgun-EU (`mxa/mxb.eu.mailgun.org`) — IG uses Mailgun elsewhere
    (email.n.instant-gaming.com). Here it is secondary to Google MX (`raw/dns/summary.tsv`).
- Signals *against* / independent-origin: registered 2006-05-22 (≈20 yrs); **does not** share IG's bulk-renewal fingerprint
  (its registrar record last changed 2024-12-05 / expires 2029-12-31, whereas the confirmed IG .com estate was swept into a
  2026-12-03 batch expiring `…-12-02`); content is a long-running independent French console-modding community
  (`raw/wayback/logicsunrise-contact.html`, `raw/wayback/logicsunrise-cdx.txt`); no certificate, content or registrant tie to IG
  (`raw/crtsh/logic-sunrise.com.json`, `raw/censys/urlscan-logicsunrise*.json`).
- Honest read: TENTATIVE ownership. A cluster of registrar/CDN co-occurrence signals, none IG-exclusive, and it misses the one
  IG-specific fingerprint (the 2026-12-03 bulk renewal). Could equally be an IG-acquired property or a Cloudflare-pool coincidence.
  Cannot be resolved from outside without either IG's confirmation or one operator-fired read of the homepage for an IG-specific
  marker (New Relic appID `6048502` / GTM container / fb-analytics.com beacon) — held pending your decision.

---

**Subject:** Bug bounty — ownership/scope confirmation for logic-sunrise.com

Hello,

Your support team confirmed that discovering related assets is in scope for the programme, so I'm checking one domain before
doing anything with it. During that asset-discovery work I found `logic-sunrise.com`, which shares some infrastructure with your
known domains: it sits on the same Cloudflare nameserver pair as instant-gaming.com and gaming-cdn.com, uses the same domain
registrar, and lists your email provider (Mailgun, EU region) among its mail servers.

I'm not able to confirm ownership from the outside, though — its website is a long-running, independent French console-community
site, I found no certificate or content link back to Instant Gaming, and it does not share the registration/renewal pattern of
your other domains. So it may be a property you acquired, or it may simply be an unrelated site that happens to share a Cloudflare
nameserver pair.

I have sent nothing to `logic-sunrise.com` — this is based only on public registry, DNS, certificate-transparency and web-archive
records. Could you please confirm:

1. Whether `logic-sunrise.com` is owned or operated by Instant Gaming (or by a vendor acting for you); and
2. If it is, whether it is in scope for the programme.

If it is out of scope or belongs to a third party, I will record it as informational and take no further action.

Thank you,
<name / researcher handle>
