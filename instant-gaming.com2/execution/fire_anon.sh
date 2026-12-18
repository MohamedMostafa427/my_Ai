#!/usr/bin/env bash
# Fire ONE staged logged-out rung from runsheet-gap-batch1-2026-12-15.md. Operator-run only.
# usage: execution/fire_anon.sh <RUNG>      e.g. execution/fire_anon.sh D0
# No cookies are sent or kept. Saves .hdr (Set-Cookie values redacted) + .body + a log.tsv line.
# Enforces >= 2 s since the previous fire and refuses unknown rungs.
set -euo pipefail
ENG="$(cd "$(dirname "$0")/.." && pwd)"
EV="$ENG/evidence/gap-batch1-2026-12-15"
mkdir -p "$EV"
UA="Mozilla/5.0 (X11; Linux x86_64) bugbounty-igqa"
W=https://www.instant-gaming.com
N=https://news.instant-gaming.com

declare -A URL=(
  [D0]="$W/en/docs/zzigqa7d1/"
  [D1]="$W/en/docs/api/"
  [D2]="$W/en/docs/guidelines/"
  [D3]="$W/en/docs/banners/"
  [N0]="$N/en/api/init"
  [N1]="$N/en/api/init?debug=1"
  [N2]="$N/en/api/init?env=dev"
  [N3]="$N/en/api/init?debug=true"
  [W1]="$W/.well-known/webauthn"
  [W2]="$W/.well-known/apple-app-site-association"
  [W3]="$W/.well-known/assetlinks.json"
  [W4]="$W/.well-known/change-password"
)
R="${1:-}"
[[ -n "$R" && -n "${URL[$R]+x}" ]] || { echo "unknown rung '$R'; valid: ${!URL[*]}"; exit 2; }

LAST="$EV/.last"
if [[ -f "$LAST" ]]; then
  gap=$(( $(date +%s) - $(cat "$LAST") ))
  (( gap >= 2 )) || { echo "wait: only ${gap}s since last fire (min 2s)"; exit 3; }
fi
date +%s > "$LAST"

TS=$(date -u +%Y%m%dT%H%M%SZ)
OUT="$EV/$TS-$R"
code=$(curl -sS -o "$OUT.body" -D "$OUT.hdr.raw" -w '%{http_code}' \
  -A "$UA" -H 'Accept: text/html,application/json;q=0.9,*/*;q=0.8' \
  --max-time 20 "${URL[$R]}" || echo "ERR")
sed -E 's/^(set-cookie: *[^=]+=)[^;]*/\1REDACTED/I' "$OUT.hdr.raw" > "$OUT.hdr" && rm -f "$OUT.hdr.raw"
len=$(wc -c < "$OUT.body")
sha=$(sha256sum "$OUT.body" | cut -c1-8)
loc=$(grep -i '^location:' "$OUT.hdr" | tr -d '\r' | cut -d' ' -f2- || true)
mit=$(grep -i '^cf-mitigated:' "$OUT.hdr" | tr -d '\r' | cut -d' ' -f2- || true)
ct=$(grep -i '^content-type:' "$OUT.hdr" | tr -d '\r' | cut -d' ' -f2- || true)
printf '%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\n' "$TS" "$R" "${URL[$R]}" "$code" "$len" "$sha" "$ct" "${loc:--}" "${mit:--}" >> "$EV/log.tsv"
echo "$R  $code  ${len}B  sha8=$sha  ct=$ct  loc=${loc:--}  cf-mitigated=${mit:--}"
[[ "$mit" == challenge* ]] && echo "!! CF CHALLENGE: stop this rung. Do not retry with curl; re-run it once as fetch() in the logged-out browser pane."
exit 0
