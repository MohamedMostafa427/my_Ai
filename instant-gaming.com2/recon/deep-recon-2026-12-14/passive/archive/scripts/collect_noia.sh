#!/usr/bin/env bash
# Non-IA passive sources (gau providers != wayback, urlscan.io, OTX). Serial, gentle.
# Zero requests to any IG/vendor host. Generic UA. Saves raw per source.
set -u
OUT=/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-14/passive/archive/raw
mkdir -p "$OUT"
GAU=/home/turb0/go/bin/gau
UA="Mozilla/5.0 (compatible; archive-recon)"
LOG="$OUT/../collect-noia.log.tsv"
echo -e "source\texit\tlines\tbytes\tts" > "$LOG"
logit(){ echo -e "$1\t$2\t$(wc -l <"$3" 2>/dev/null)\t$(wc -c <"$3" 2>/dev/null)\t$(date -u +%FT%TZ)" >> "$LOG"; }

# --- gau non-wayback providers (otx,commoncrawl,urlscan) ---
for pair in "ig-subs:instant-gaming.com:--subs" "igstaff:igstaff.com:" "igteam:ig.team:"; do
  name="${pair%%:*}"; rest="${pair#*:}"; dom="${rest%%:*}"; flag="${rest#*:}"
  f="$OUT/gau2-$name.txt"
  timeout 220 "$GAU" --providers otx,commoncrawl,urlscan $flag "$dom" > "$f" 2>"$f.err"
  logit "gau2-$name" "$?" "$f"
done

# --- urlscan.io search API (JSON; page.url + task.url) ---
for dom in instant-gaming.com igstaff.com ig.team; do
  f="$OUT/urlscan-$dom.json"
  timeout 60 curl -s --compressed -A "$UA" "https://urlscan.io/api/v1/search/?q=domain:$dom&size=10000" > "$f" 2>"$f.err"
  logit "urlscan-$dom" "$?" "$f"
done

# --- OTX AlienVault url_list (paginated) ---
for dom in instant-gaming.com igstaff.com ig.team; do
  for p in 1 2 3 4 5; do
    f="$OUT/otx-$dom-p$p.json"
    timeout 40 curl -s --compressed -A "$UA" "https://otx.alienvault.com/api/v1/indicators/domain/$dom/url_list?limit=500&page=$p" > "$f" 2>"$f.err"
    logit "otx-$dom-p$p" "$?" "$f"
    # stop paginating this domain if page has no urls
    if ! grep -q '"url"' "$f" 2>/dev/null; then break; fi
  done
done

echo "NOIA_DONE $(date -u +%FT%TZ)"
