# Passive subdomain DELTA — 2026-12-12

**Engagement:** instant-gaming.com2 · **Roots:** instant-gaming.com, igstaff.com, ig.team, gaming-cdn.com, fb-analytics.com
**Mode:** PASSIVE. **Zero HTTP/TCP to any target host.** Traffic went only to third-party aggregators
(subfinder passive providers, crt.sh HTTPS + crt.sh public Postgres replica `crt.sh:5432/certwatch`,
api.certspotter.com, api.hackertarget.com, jldc.me → anubisdb.com, rapiddns.io, urlscan.io) and to
public DNS resolvers 1.1.1.1 / 8.8.8.8 (A, AAAA, CNAME chain; DO-bit NSEC for non-answers).
**Window:** collection 2026-12-12 15:16–15:23 UTC, crt.sh-psql 15:3x UTC, resolution right after.
**Scripts (not in engagement tree):** `/home/turb0/.claude/jobs/39130622/tmp/deep-recon/{collect.sh,pipeline.py,analyze.py}`

## Bottom line
| metric | value |
|---|---|
| unique in-estate names this run (`all-names.txt`) | **96** |
| baseline names (`baseline-names.txt`, 10 prior files) | 109 |
| **net-new** (`net-new.txt`) | **4**, and **none resolves to A/AAAA/CNAME** |
| change-watch names re-resolved | 54 |
| **revived** | **0** |
| **probe candidates** (`probe-candidates.txt`) | **none** |
| baseline-only (not seen by any source this run) | 17 (APK-string names, prior control labels, manual notes) |

Three of the 4 net-new names came **only** from the crt.sh Postgres replica. See the crt.sh caveat below.

## Sources
| source | status | instant-gaming.com | igstaff.com | ig.team | gaming-cdn.com | fb-analytics.com | notes |
|---|---|---|---|---|---|---|---|
| subfinder `-all -cs` | OK | 41 | 18 | 21 | 6 | 2 | providers that hit: chaos, thc, virustotal, shodan, hackertarget, dnsdumpster, certspotter, waybackarchive, rapiddns, crtsh, urlscan, bevigil, hudsonrock. stderr empty |
| crt.sh JSON `q=%25.<root>` | OK, **degraded** | 1 | 13 | 19 | 2 | 3 | 502s and a 404 cleared on retry. **instant-gaming.com: 244 rows, all apex/`*.` only, byte-identical to the 2026-12-10 file.** The result is incomplete (see the psql row) |
| crt.sh Postgres replica | OK | 30 | 13 | 19 | 6 | 3 | `certificate_and_identities` FTS. Gives the first and last notBefore per name. **The DB lags: newest notBefore is about 2026-10-17** |
| certspotter (unauth, paged) | OK, partial | 20 | 7 | 4 | 3 | 1 | current to **2026-12-12T00:21Z**. fb-analytics page 2 hit **429 rate_limited** (page 1 complete; subfinder's keyed certspotter also covered it) |
| hackertarget hostsearch | OK | 20 | 5 | 4 | 1 | 1 | |
| rapiddns `?full=1` | OK | 11 | 3 | 8 | 4 | 2 | |
| urlscan search (unauth) | OK | 5 | 0 | 0 | 4 | 2 | totals: 61 / 0 / 0 / 69 / 1 scans |
| anubis | **FAILED (no data)** | 0 | 0 | 0 | 0 | 0 | jldc.me returns a Cloudflare **301**. anubisdb.com returns 200 `[]` for all 5 roots. Zero yield |

Raw responses: `raw/` (66 files, 1.6 MB). Per-call log: `sources-log.tsv`. Parsed status: `sources-status.json`.

## Net-new (all-names minus baseline)
| host | dns (1.1.1.1 + 8.8.8.8 agree) | wildcard_suspect | sources | notes |
|---|---|---|---|---|
| `_dmarc.instant-gaming.com` | NODATA for A/AAAA/CNAME. The name **exists** (NSEC full bitmap). TXT `v=DMARC1; p=reject; rua=…@inbound.dmarcdigests.com` | false | subfinder:shodan | Mail-policy record, not a web host. Strict DMARC `p=reject` (spoofing control in place) |
| `bastien-network-tmp.instant-gaming.com` | NODATA, **NSEC NXNAME (name does not exist)** | false | crtsh-psql | 2 certs, notBefore 2024-04-24 only. Sibling of the known dead `bastien-26032024` / `divi-network-tmp` test names. Dead |
| `divi.instant-gaming.com` | NODATA, **NSEC NXNAME (name does not exist)** | false | crtsh-psql | 2 certs, 2024-03-27 to 2024-03-29. Dead |
| `footest.instant-gaming.com` | NODATA, **NSEC NXNAME (name does not exist)** | false | crtsh-psql | 1 cert, 2024-03-25. Dead |

Wildcard control for the only parent with net-new names (`instant-gaming.com`): 2 random labels each returned NODATA with NSEC NXNAME, so the zone has no A wildcard.

## Revived
**None.** None of the 54 change-watch names (34 prior `nxdomain-cross-resolver.txt` + 20 prior
`noerror-no-web-records.txt`, which already include bastien-26032024, divi-25032024 and divi-network-tmp)
now returns an A, AAAA or CNAME record.

## Change-watch refinement: the NODATA ambiguity is resolved
The 2026-12-10 pass logged 20 instant-gaming.com names as "NOERROR/NODATA, indistinguishable from nonexistent".
`instant-gaming.com` is **DNSSEC-signed on Cloudflare with compact denial of existence**. With the DO bit set, a
nonexistent name returns `NSEC \000.<name>. RRSIG NSEC TYPE128` (TYPE128 = NXNAME). An existing name with no
A record, or an empty non-terminal, returns the full type bitmap instead. Both resolvers agree. Verified
against known-existing `n.` and the ENT `ig-prod.`.

| now | names |
|---|---|
| **Definitively NONEXISTENT (NXNAME)** | 01net, bastien-26032024, divi-25032024, divi-network-tmp, dmarc, emailing, etcwmg, local, n2, s1, s2, s3, server, staging.news, track, ufo (all `.instant-gaming.com`) |
| **Exists, no A/AAAA/CNAME** | `n.instant-gaming.com` (MX mxa/mxb.mailgun.org; TXT `v=spf1 include:mailgun.org -all`) · `n3.instant-gaming.com` (no TXT/MX, so an empty non-terminal above known `o1.n3` SendGrid) · `servers.instant-gaming.com` (TXT `v=spf1 -all` only) |
| NODATA (unsigned zone) | `staging.gaming-cdn.com`: empty non-terminal above the `*.staging.gaming-cdn.com` wildcard. Unchanged |
| NXDOMAIN (unchanged) | all 34 prior NXDOMAIN names: admin/airflow/battleroyal/cc/int/m/mlflow/n8n/rancher2/staart/whw/ww45/www.igstaff.com · airflow/airflow2/airflow-old/cc/metabase/metabase2/metabase23/metabase-old/n8n/node-staging/prod/prometheus.prod/prometheus.staging/rancher/rancher2/staging/wildcard.staging/www.ig.team · s1/s2/s3.gaming-cdn.com |

Full per-name detail: `changewatch-resolved.ndjson`. Summary: `delta-result.json` → `changewatch`.

## Wildcard / zone state (random-label controls, DNS only)
| zone | DNS wildcard? | answer | context |
|---|---|---|---|
| `*.staging.instant-gaming.com` | **YES** (known) | A 104.18.4.124, 104.18.5.124 (CF) | fresh wildcard cert seen by certspotter 2026-12-11T21:08Z |
| `*.staging-news.instant-gaming.com` | **YES (not in the 2026-12-10 manifest)** | A 104.18.4.124, 104.18.5.124 (CF) | wildcard cert 2024-03-29 to 2026-09-01. Any `<x>.staging-news.` name is wildcard_suspect |
| `*.staging.igstaff.com` | YES (known) | A 104.26.6.4, 104.26.7.4, 172.67.74.124 + AAAA (CF) | |
| `*.staging.gaming-cdn.com` | YES (known) | A 104.18.14.72, 104.18.15.72 + AAAA (CF) | |
| `*.int.igstaff.com` | no (NXDOMAIN) | — | **wildcard cert exists (2026-07-27 to 2026-09-01)** but there is no public DNS. Probably an internal or split-horizon namespace. Not publicly resolvable, so not testable under scope |
| `*.staging.ig.team` | no (NXDOMAIN) | — | wildcard cert until 2026-06-13. DNS removed (`staging.ig.team` NXDOMAIN) |
| apexes igstaff.com, ig.team, gaming-cdn.com, fb-analytics.com | no | clean NXDOMAIN | |
| apex instant-gaming.com | no | NODATA + NSEC NXNAME | compact denial, not a wildcard |

Raw: `controls.ndjson`, `wildcard-cert-zone-controls.ndjson`, `dns-addenda.txt`.

## Probe candidates
**None.** No net-new or revived host resolves to a real, non-wildcard A/AAAA/CNAME. Exclusions
(clutch.instant-gaming.com, instant-gaming.fr, press-start.com, abonnement-xbox-live.com, transactial.com,
instant-gaming.uk/.us/.co.uk/.org/.biz/.info) were applied but matched nothing.

## Caveats
- **crt.sh JSON is not reliable for instant-gaming.com.** The 2026-12-10 pass relied on it, so earlier CT coverage
  for that root was incomplete. Prefer the Postgres replica, which is still the crt.sh third party. Its DB lags by
  about 8 weeks, and certspotter covers that gap.
- `wildcard_suspect` follows the task's rule: same answer as the random-label control. In a CF-proxied wildcard
  zone, an explicit CF-proxied record gives the same anycast IPs and would be flagged too. No net-new name sits in
  such a zone this run.
- NODATA names are not proof of a live host. The NSEC NXNAME check gives a definitive "nonexistent" for signed
  instant-gaming.com only. The other four apexes are unsigned and answer NXDOMAIN cleanly.
- Not re-resolved here (outside this step): the prior *positive* names, for example to catch dangling CNAMEs.

## Files
`all-names.txt` · `baseline-names.txt` (+ `baseline-sources.json`) · `net-new.txt` · `net-new-resolved.ndjson` ·
`changewatch-names.txt` · `changewatch-resolved.ndjson` · `controls.ndjson` · `wildcard-cert-zone-controls.ndjson` ·
`dns-addenda.txt` · `probe-candidates.txt` (empty) · `name-sources.json` · `per-source-names/*.txt` ·
`sources-log.tsv` · `sources-status.json` · `delta-result.json` · `raw/` · `collect.done`
