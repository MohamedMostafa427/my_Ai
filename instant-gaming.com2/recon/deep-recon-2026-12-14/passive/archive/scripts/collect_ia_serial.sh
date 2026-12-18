#!/usr/bin/env bash
# Serial IA CDX pulls (one at a time -> avoids load-shedding). Offline-page retry (no sleep).
set -u
OUT=/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-14/passive/archive/raw
UA="Mozilla/5.0 (compatible; archive-recon)"
LOG="$OUT/../collect-ia-serial.log.tsv"
echo -e "name\texit\tlines\tbytes\toffline_retries\tts" > "$LOG"

cdx(){ # name  max  query
  local name="$1" mx="$2" q="$3" f tries=0
  f="$OUT/cdx-$name.txt"
  while :; do
    timeout "$mx" curl -s --compressed -A "$UA" "$q" > "$f" 2>"$f.err"; local ec=$?
    if grep -qi "Temporarily Offline" "$f" 2>/dev/null; then
      tries=$((tries+1)); [ "$tries" -ge 3 ] && { echo -e "$name\t$ec\tOFFLINE\t$(wc -c<"$f")\t$tries\t$(date -u +%FT%TZ)">>"$LOG"; break; }
      continue
    fi
    echo -e "$name\t$ec\t$(wc -l<"$f")\t$(wc -c<"$f")\t$tries\t$(date -u +%FT%TZ)">>"$LOG"; break
  done
}

# 1) www functional surface: collapsed, drop product (/{id}-{slug}) + user-profile noise -> full keyspace, small output
cdx www-functional 460 "http://web.archive.org/cdx/search/cdx?url=www.instant-gaming.com&matchType=host&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text&filter=!original:.*/[0-9]{2,}-.*&filter=!original:.*/user/gamer-[0-9a-f].*"
# 2) recency slice since the 12-12 pass (all subs)
cdx ig-domain-since1212 180 "http://web.archive.org/cdx/search/cdx?url=instant-gaming.com&matchType=domain&collapse=urlkey&from=20261212&fl=original,timestamp,statuscode,mimetype&output=text"
# 3) targeted www non-lang functional dirs (belt-and-suspenders for the tail)
cdx www-tail-dirs 200 "http://web.archive.org/cdx/search/cdx?url=www.instant-gaming.com&matchType=host&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text&filter=original:.*/(tools|igr|sixpack|api|admin|_|account|ajax|graphql|rest|internal|debug|staging|webhook|callback|oauth|sso|upload|import|export|config)([/?].*|$)"
# 4) vendor/other in-scope domains
cdx igstaff-domain 120 "http://web.archive.org/cdx/search/cdx?url=igstaff.com&matchType=domain&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text"
cdx igteam-domain 120 "http://web.archive.org/cdx/search/cdx?url=ig.team&matchType=domain&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text"
# 5) key subs (host-collapsed, bounded)
cdx auth-host 150 "http://web.archive.org/cdx/search/cdx?url=auth.instant-gaming.com&matchType=host&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text"
cdx search-host 150 "http://web.archive.org/cdx/search/cdx?url=search.instant-gaming.com&matchType=host&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text"
cdx servers-host 150 "http://web.archive.org/cdx/search/cdx?url=servers.instant-gaming.com&matchType=host&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text"
cdx news-host 150 "http://web.archive.org/cdx/search/cdx?url=news.instant-gaming.com&matchType=host&collapse=urlkey&fl=original,timestamp,statuscode,mimetype&output=text"

echo "IA_SERIAL_DONE $(date -u +%FT%TZ)"
