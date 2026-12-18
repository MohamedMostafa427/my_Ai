#!/usr/bin/env bash
# One-command recorded crawl for instant-gaming.com2.
#   ./crawl.sh            -> opens a dedicated Chrome window; browse; CLOSE THE WINDOW when done.
# Everything on in-scope IG hosts is recorded (full requests + responses) via a local mitmproxy.
# Other sites (Google, trackers, ...) are passed through untouched and not decrypted.
# On close: HAR is saved, secrets are scrubbed from it, and the surface inventory is built.
set -euo pipefail
ENG="$(cd "$(dirname "$0")" && pwd)"
TOOLS="$ENG/recon/authed-crawl-2026-12-15"          # har_harvest.py + har_scrub.py live here
PASS="$ENG/recon/authed-crawl-$(date -u +%F)"
TS="$(date -u +%Y%m%dT%H%M%SZ)${CRAWL_ID:+-$CRAWL_ID}"
HAR="$PASS/raw/crawl-$TS.har"
PROFILE="$ENG/.crawl-chrome-profile${CRAWL_ID:+-$CRAWL_ID}"   # persists per CRAWL_ID, so you only log in once
PORT="${PROXY_PORT:-8089}"   # 2nd identity: CRAWL_ID=b PROXY_PORT=8090 CDP_PORT=9334 ./crawl.sh
SPKI="$(openssl x509 -in "$HOME/.mitmproxy/mitmproxy-ca-cert.pem" -pubkey -noout | openssl pkey -pubin -outform der | openssl dgst -sha256 -binary | base64)"
SCOPE='(^|\.)(instant-gaming\.com|gaming-cdn\.com|igstaff\.com|ig\.team|fb-analytics\.com)(:\d+)?$'

mkdir -p "$PASS/raw" "$PASS/out-$TS"
echo "[crawl] recording to $HAR"
mitmdump -q --listen-host 127.0.0.1 -p "$PORT" --set allow_hosts="$SCOPE" --set hardump="$HAR" \
  -w "$PASS/raw/crawl-$TS.flows" >"$PASS/raw/mitmdump-$TS.log" 2>&1 &   # .flows = live stream, readable mid-crawl
MITM=$!
trap 'kill -INT $MITM 2>/dev/null || true' EXIT
sleep 1.5
kill -0 "$MITM" 2>/dev/null || { echo "[crawl] mitmdump failed to start, see $PASS/raw/mitmdump-$TS.log"; exit 1; }

echo "[crawl] Chrome window opening. Log in if asked, browse, then CLOSE THE WINDOW."
# CDP_PORT=9333 ./crawl.sh  -> also lets Claude drive the window (localhost-only DevTools port)
CDP_ARGS=(); [ -n "${CDP_PORT:-}" ] && CDP_ARGS=(--remote-debugging-port="$CDP_PORT" --remote-debugging-address=127.0.0.1 --remote-allow-origins="http://127.0.0.1:$CDP_PORT")
google-chrome "${CDP_ARGS[@]}" --user-data-dir="$PROFILE" --no-first-run --no-default-browser-check \
  --proxy-server="http://127.0.0.1:$PORT" --ignore-certificate-errors-spki-list="$SPKI" \
  --disable-quic --new-window "https://www.instant-gaming.com/en/" >/dev/null 2>&1 || true

echo "[crawl] window closed, saving HAR..."
kill -INT "$MITM" 2>/dev/null || true
wait "$MITM" 2>/dev/null || true
trap - EXIT
[ -s "$HAR" ] || { echo "[crawl] no HAR written (did any IG page load?)"; exit 1; }
python3 -I "$TOOLS/har_scrub.py" "$HAR" && rm -f "$PASS/raw/crawl-$TS.flows"   # raw stream holds clear-text creds; HAR is the scrubbed copy
python3 -I "$TOOLS/har_harvest.py" "$PASS/out-$TS" "$HAR"
echo "[crawl] done -> $PASS/out-$TS  (tell Claude: done)"
