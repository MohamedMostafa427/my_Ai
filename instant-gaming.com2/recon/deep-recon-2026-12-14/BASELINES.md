# Deep-recon 2026-12-14 — baseline pointers (diff against these)

Prior full snapshot = `recon/deep-recon-2026-12-12/` (rounds 1-3). Diff everything against it.

## Subdomains / DNS
- Known names (96):            recon/deep-recon-2026-12-12/passive/subs/all-names.txt
- Change-watch names:          recon/deep-recon-2026-12-12/passive/subs/changewatch-names.txt
- DNS facts / dangling (0):    recon/deep-recon-2026-12-12/round2/dns/{summary.json,flagged.tsv,chains.tsv,names.txt}

## Archive / URLs / routes
- Merged archive URLs (107625): recon/deep-recon-2026-12-12/passive/archive/archive-urls-merged.txt
- Net-new routes (prior pass):  recon/deep-recon-2026-12-12/passive/archive/net-new-routes.tsv
- Census route-templates:       recon/deep-recon-2026-12-12/round2/census/route-templates.txt  (+ net-new.txt)
- Census note: only 80/420 www CDX pages were page-mined -> 340 remain (gap to close)

## JS corpora (12-12 LIVE copies — re-derive from these, no re-fetch)
- www JS (45):                  recon/deep-recon-2026-12-12/live/www/js/   (INVENTORY.tsv, ?v=9ce43c62)
- www verbs (89) / endpoints:   recon/deep-recon-2026-12-12/analysis/www/{verbs.tsv,endpoints.tsv}
- news/auth/tk/cdn/igstaff JS:  recon/deep-recon-2026-12-12/live/{news,auth,tk,cdn,igstaff}/
- Prior verbs (111 all-time):   recon/deep-recon-2026-12-12/baseline/prior-verbs.txt

## Archive JS (dormant-surface source)
- Legacy + servers + news builds: recon/deep-recon-2026-12-12/round2/archive-js/
  (min-ig-igv1-js/ 32, ig-js, news-nuxt-builds/, servers-flutter/, INDEX.tsv)
