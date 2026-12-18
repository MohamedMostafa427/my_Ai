"""P4 return-URL interceptor (CDP Fetch on A's tab, port CDP_PORT, default 9333).

Lets every request through EXCEPT the first PSP return into instant-gaming.com after the pay submit:
  - an IG document GET carrying a query string (other than itm_* / utm_*), or
  - an IG document POST to any path other than /en/payment/ (PSP post-back), or
  - an IG document POST to /en/payment/ whose Referer is off-IG (post-back to the payment page).
That request is recorded to OUT (raw, secret: stays in the scratchpad) and failed (Aborted), so IG never consumes it.
A redacted copy goes to evidence/. Exits after the capture or after TIMEOUT seconds.
Sends nothing to the target itself; it only withholds one browser request.
"""
import json, os, re, sys, time, urllib.parse, urllib.request
from websockets.sync.client import connect

PORT = int(os.environ.get("CDP_PORT", "9333"))
OUT = sys.argv[1]
EVID = sys.argv[2]
TIMEOUT = int(os.environ.get("P4_TIMEOUT", "1500"))
IG = re.compile(r"(^|\.)instant-gaming\.com$")
IGNORE_Q = re.compile(r"^(itm_|utm_|gclid|fbclid)")


def ig_tab():
    with urllib.request.urlopen(f"http://127.0.0.1:{PORT}/json", timeout=5) as r:
        tabs = [t for t in json.load(r) if t.get("type") == "page"]
    for t in tabs:
        if IG.search(urllib.parse.urlsplit(t["url"]).hostname or ""):
            return t
    raise SystemExit("no IG tab")


def redact(url):
    u = urllib.parse.urlsplit(url)
    q = [(k, (v[:6] + "…[REDACTED]") if len(v) > 12 else v) for k, v in urllib.parse.parse_qsl(u.query, keep_blank_values=True)]
    return urllib.parse.urlunsplit((u.scheme, u.netloc, u.path, urllib.parse.urlencode(q), ""))


t = ig_tab()
ws = connect(t["webSocketDebuggerUrl"], max_size=50_000_000, open_timeout=10)
mid = 0


def send(method, **params):
    global mid
    mid += 1
    ws.send(json.dumps({"id": mid, "method": method, "params": params}))
    return mid


send("Fetch.enable", patterns=[{"urlPattern": "*instant-gaming.com*", "resourceType": "Document", "requestStage": "Request"}])
print(json.dumps({"armed": time.strftime("%H:%M:%SZ", time.gmtime()), "tab": t["id"][:8]}), flush=True)
seen_pay_submit = False
end = time.time() + TIMEOUT
log = []
while time.time() < end:
    try:
        m = json.loads(ws.recv(timeout=5))
    except TimeoutError:
        continue
    if m.get("method") != "Fetch.requestPaused":
        continue
    p = m["params"]
    rq = p["request"]
    url, meth = rq["url"], rq["method"]
    u = urllib.parse.urlsplit(url)
    ref = rq.get("headers", {}).get("Referer", "")
    ref_host = urllib.parse.urlsplit(ref).hostname or ""
    qkeys = [k for k, _ in urllib.parse.parse_qsl(u.query, keep_blank_values=True) if not IGNORE_Q.match(k)]
    is_pay_submit = meth == "POST" and u.path.rstrip("/") == "/en/payment" and (not ref_host or IG.search(ref_host))
    if is_pay_submit:
        seen_pay_submit = True
    is_return = seen_pay_submit and not is_pay_submit and (
        (meth == "GET" and qkeys) or meth == "POST"
    )
    log.append({"t": time.strftime("%H:%M:%SZ", time.gmtime()), "m": meth, "path": u.path, "qkeys": qkeys,
                "ref_host": ref_host, "verdict": "CAPTURE+FAIL" if is_return else "continue"})
    print(json.dumps(log[-1]), flush=True)
    if is_return:
        rec = {"captured_at": log[-1]["t"], "method": meth, "url": url, "referer": ref, "postData": rq.get("postData")}
        json.dump(rec, open(OUT, "w"), indent=1)
        red = dict(rec, url=redact(url), referer=redact(ref) if ref else ref,
                   postData=("[REDACTED %d bytes]" % len(rec["postData"])) if rec["postData"] else None, log=log)
        json.dump(red, open(EVID, "w"), indent=1)
        send("Fetch.failRequest", requestId=p["requestId"], errorReason="Aborted")
        time.sleep(0.5)
        send("Fetch.disable")
        print(json.dumps({"CAPTURED": True, "url_redacted": red["url"], "method": meth}), flush=True)
        break
    send("Fetch.continueRequest", requestId=p["requestId"])
else:
    send("Fetch.disable")
    print(json.dumps({"CAPTURED": False, "timeout": True, "seen_pay_submit": seen_pay_submit}), flush=True)
ws.close()
