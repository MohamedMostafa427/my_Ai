#!/usr/bin/env bash
# Passive archive collection — third-party aggregators + Internet Archive ONLY.
# Zero requests to any IG/vendor host. Generic UA. Saves raw per source as it goes.
set -u
OUT=/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-14/passive/archive/raw
mkdir -p "$OUT"
GAU=/home/turb0/go/bin/gau
WB=/home/turb0/go/bin/waybackurls
UA="Mozilla/5.0 (compatible; archive-recon)"
LOG="$OUT/../collect.log.tsv"
echo -e "source\tcmd\texit\tlines\tbytes\tts" > "$LOG"

run_gau () { # name domain extra
  local name="$1" dom="$2"; shift 2
  local f="$OUT/gau-$name.txt"
  timeout 260 "$GAU" "$@" "$dom" > "$f" 2>"$f.err"
  local ec=$?
  echo -e "gau-$name\tgau $* $dom\t$ec\t$(wc -l <"$f")\t$(wc -c <"$f")\t$(date -u +%FT%TZ)" >> "$LOG"
}
run_wb () { # name domain
  local name="$1" dom="$2"
  local f="$OUT/wb-$name.txt"
  echo "$dom" | timeout 260 "$WB" > "$f" 2>"$f.err"
  local ec=$?
  echo -e "wb-$name\twaybackurls $dom\t$ec\t$(wc -l <"$f")\t$(wc -c <"$f")\t$(date -u +%FT%TZ)" >> "$LOG"
}
run_cdx () { # name url_query
  local name="$1" q="$2"
  local f="$OUT/cdx-$name.txt"
  timeout 300 curl -s --compressed -A "$UA" "$q" > "$f" 2>"$f.err"
  local ec=$?
  echo -e "cdx-$name\t$q\t$ec\t$(wc -l <"$f")\t$(wc -c <"$f")\t$(date -u +%FT%TZ)" >> "$LOG"
}

# --- gau (pulls wayback+commoncrawl+otx+urlscan; passive) ---
run_gau ig-subs   instant-gaming.com --subs &
run_gau igstaff   igstaff.com &
run_gau igteam    ig.team &

# --- waybackurls ---
run_wb ig       instant-gaming.com &
run_wb igstaff  igstaff.com &
run_wb igteam   ig.team &

# --- IA CDX collapsed streams ---
# full-history domain (all subs) collapsed -> distinct URL census
run_cdx ig-domain-collapsed "http://web.archive.org/cdx/search/cdx?url=instant-gaming.com&matchType=domain&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text" &
# recency slice since the 12-12 pass
run_cdx ig-domain-since1212 "http://web.archive.org/cdx/search/cdx?url=instant-gaming.com&matchType=domain&collapse=urlkey&from=20261212&fl=original,timestamp,statuscode,mimetype&output=text" &
# www host full-history collapsed -> closes the 340-page gap (one row per distinct URL)
run_cdx www-host-collapsed "http://web.archive.org/cdx/search/cdx?url=www.instant-gaming.com&matchType=host&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text" &
# vendor/other in-scope domains
run_cdx igstaff-domain "http://web.archive.org/cdx/search/cdx?url=igstaff.com&matchType=domain&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text" &
run_cdx igteam-domain "http://web.archive.org/cdx/search/cdx?url=ig.team&matchType=domain&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text" &

wait
echo "ALL_DONE $(date -u +%FT%TZ)"
