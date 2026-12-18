# OSINT brand-estate / reverse-ownership pass — 2026-12-14

**Engagement:** instant-gaming.com2 · **Operator goal (this pass):** "huge recon + OSINT; IG has many
in-scope domains that aren't named IG — discover more assets to hunt." (support said asset-discovery is OK)

**Mode:** 100% PASSIVE to the target. Zero HTTP/TCP to any IG host. Traffic went only to registries
(rdap.org bootstrap → authoritative registry RDAP, port-43 whois incl. whois.ripe.net), CT (crt.sh JSON),
public resolvers 1.1.1.1 (A/NS/MX/SOA/PTR), aggregators (urlscan.io, web.archive.org CDX+replay),
GitHub code-search (gh, authed), and a best-effort Censys v2 call (403 — key format, see below).
Generic User-Agents only; no client-identifying data sent to any service.

**Window:** 2026-12-14 ~02:30–03:10 UTC. **Scripts (not in engagement tree):**
`/tmp/claude-1000/s/103760212632/scratchpad/{rdap_sig.py,brand_sweep.py,censys_estate.py}`.

---

## Bottom line

The external estate is **tightly bounded and already well-mapped**. This pass found **no net-new
*testable* asset**, but it (a) hardened ownership attribution of the known estate into a single reusable
signature, (b) **ruled out** the brand-variant ccTLD cluster and the price-comparison competitors, and
(c) surfaced **one ownership-unconfirmed lead** — `logic-sunrise.com` — for the operator's support channel.

### The IG ownership signature (now a reusable gate)
Every confirmed-IG apex shares ALL of:
1. **Cloudflare NS pair `bob.ns.cloudflare.com` + `gail.ns.cloudflare.com`** (one CF account). Empirically
   UNIQUE to IG across 905 brand-variant candidates tested — no unrelated CF-hosted variant collided onto it.
2. **Registrar = GoDaddy.com, LLC** · **Registrant = Domains By Proxy, LLC** (GDPR privacy → reverse-WHOIS dead).
3. **Bulk-renewal fingerprint:** all `.com` updated **2026-12-03**, expiry clustered at `…-12-02T11:59:59Z`
   (2027 or 2029). A single GoDaddy batch renewal.
4. Google Workspace MX on customer-facing apexes; Mailgun on mail subdomains.

### No ASN/netblock pivot exists
`ig.team` origin → **89.149.243.151 / 89.149.222.204 = Leaseweb NL, AS60781, `89.149.192.0/18`** (shared
hosting; PTR `hosted-by.leaseweb.com`). IG owns no IP space — origin is Leaseweb + Cloudflare front. An
ASN pivot would only surface Leaseweb's other tenants (noise). Dead end, correctly.

---

## Sources & yield
| channel | result | artifact |
|---|---|---|
| RDAP signature (14 apexes) | GoDaddy+DBP+bob/gail+renew-cluster confirmed across known estate | `analysis/rdap-signature.tsv`, `raw/rdap/` |
| DNS NS/A/MX (14 apexes) | NS-pair ownership gate; competitors on different accounts | `raw/dns/summary.tsv` |
| Brand/ccTLD sweep (905 candidates, 16 stems × ~49 TLDs) | 120 registered; **only 7 on bob+gail = known IG + logic-sunrise** | `analysis/brand-sweep.tsv`, `.summary.txt` |
| WHOIS registrant recovery | all DBP-proxied; transactial.com = DBP+Google-MX but off-CF-account, 0 certs | `raw/whois/` |
| Origin IP whois (RIPE) | Leaseweb NL AS60781, no IG netblock | `raw/whois/ip-*.txt` |
| crt.sh cert history (leads) | logic-sunrise 305 certs (own brand, no IG tie); transactial 0 certs (parked) | `raw/crtsh/` |
| urlscan (appID 6048502; fb-analytics/gaming-cdn co-occurrence; logic-sunrise) | appID=0; co-occ = piracy/weebly hotlinkers of IG image CDN; LS result not retrievable | `raw/censys/urlscan-*.json` |
| GitHub code-search (fb-analytics, gaming-cdn, igstaff, ig.team, 6048502) | **no leaked secrets, no net-new IG domains** — only blocklists/tracker-wikis/giveaway tools | `raw/github/` |
| Wayback (logic-sunrise identity) | 15-yr French console-hack/homebrew community (forums, jailbreak news) — own brand | `raw/wayback/` |
| DDG Tracker Radar (gaming-cdn owner) | owner = **"Unknown"** (only prevalence/co-occurrence; NOT an ownership signal) | `raw/trackerradar/` |
| Censys v2 hosts search | **HTTP 403** — stored key is a single token, not legacy `ID:SECRET` basic-auth. Censys data already folded in via subfinder in prior passes | `analysis/censys.log` |

---

## Asset classification (ownership ≠ scope)

### A. IN SCOPE — already (confirmed IG, being hunted elsewhere in the tree)
- `instant-gaming.com` + every publicly-discoverable subdomain (www, news, auth, clutch, staging*, tk, email.n, servers, n/n3)
- Public APIs (verb dispatcher) · Mobile apps + backends
- `igstaff.com` (+ staging, int) — ticket 12889489
- `ig.team` (+ gitlab/rancher2/metabase/n8n/airflow/node/cc/prometheus) — submissions HELD pending ticket ID
- `fb-analytics.com`, `gaming-cdn.com` (IG-operated; archive ticket ID before submit) · vendor `tk.` (Wizaly), `email.n.` (Mailgun)

### B. IG-OWNED but DO-NOT-TEST (defensive registrations — ownership CONFIRMED this pass, testing excluded by operator)
- `press-start.com` (bob+gail, GoDaddy, DBP, renew-2026-12-03 → **confirmed same CF account = IG**)
- `abonnement-xbox-live.com` (bob+gail, GoDaddy, DBP, renew-2026-12-03 → **confirmed IG**)
- `instant-gaming.fr` (SEPARATE: o2switch NL→FR host, TLD Registrar Solutions, NOT on CF account — French-entity/registrar split; already DO-NOT-TEST)
- Brand-variant ccTLD cluster — see D.

### C. NEW LEAD — ownership UNCONFIRMED, DO NOT TEST until verified (TENTATIVE→FIRM)
- **`logic-sunrise.com`** — the ONLY non-IG-named domain outside the known estate on IG's exact CF account
  (bob+gail; unique across 905 variants) + GoDaddy + Mailgun-EU. BUT: content is a wholly-independent
  15-yr French console-modding community; no cert/content/registrant tie to IG; could be a CF-pair
  coincidence. **Decision belongs to the operator/IG support, not to testing.** If IG confirms ownership
  AND authorizes it, this is net-new surface (community forum → different attack surface: IPB/vBulletin,
  user content, account system).

### D. OUT OF SCOPE — third-party / squatted / dead (ruled out this pass)
- Competitors (different CF accounts / hosts): `dlcompare.fr` (crystal+karl CF, OX mail), `blizzboygames.net`
  (graham+zoe CF), `allkeyshop.com` (OVH). Appear only in IG archive/outbound links — affiliates/competitors.
- Brand-variant ccTLDs (`instant-gaming.{net,org,io,co,eu,de,es,it,…}`, `instantgaming.{com,fr,us,gg,…}`,
  `press-start.*`, etc.): all on parking/squatter NS (sedo, afternic, GoDaddy-parking, ztomy, parklogic,
  namefind, dns-parking) — **NOT IG**. The "defensive cluster" is mostly squatted by others, not registered by IG.
- Piracy/hotlink sites leeching `gaming-cdn.com` images (72 weebly/netlify/pages.dev + portwatch-vi.xyz, pixelbuys.com, pivigames.blog).
- `transactial.com` — DBP+Google-MX (IG-ish) but off the CF account, no A, **0 certs = parked, no web surface**. Nothing to test regardless of ownership.

### E. PENDING program/operator reply (unchanged from prior memory)
- `instant-gaming.gg` — not resolving, RDAP 404; awaiting IG reply (`execution/ig-support-request-instant-gaming-gg-2026-12-13.md`).
- `ig.team` submission ticket ID · clutch CF unblock.

---

## What's still unharvested / next
- **logic-sunrise ownership** — resolve via (1) IG support ("is logic-sunrise.com yours / in scope?"), or
  (2) ONE operator-fired passive-ish read of its homepage to check for IG's New Relic appID `6048502` /
  GTM container / `fb-analytics.com` beacon (a positive = strong confirmation). Do NOT fire unprompted.
- **Historical pre-GDPR registrant email** for instant-gaming.com (2005) / press-start.com (2003) via
  whoxy `history=` or viewdns reverse-WHOIS — the one channel that could surface an oddly-named IG domain
  (how `fb-analytics`/`transactial` likely entered the picture originally). No whoxy key here; needs a key or viewdns web pull.
- Subdomain change-watch is current as of 2026-12-12 (net-new=4, all dead). Refresh optional.
- Censys direct API needs the legacy `ID:SECRET` key (or new Platform PAT) to run cert/host cross-check.
