#!/usr/bin/env python3
"""Cookie-jar control for a recorded crawl window over CDP (never prints cookie values).
usage (CDP_PORT selects the window):
  jar.py list                       IG cookies: name, domain, len, sha8, httpOnly, sameSite, expires
  jar.py save <name> <file>         write the full cookie object (incl. value) to <file>, chmod 600
  jar.py drop <name> [<name>...]    delete those cookies on every IG domain/path they exist on
  jar.py plant <file>               set a cookie from a saved object (same name/domain/path/flags)
Own controlled accounts only. Values stay on disk (0600) and are never echoed."""
import hashlib, json, os, sys, urllib.request
from websockets.sync.client import connect

PORT = int(os.environ.get("CDP_PORT", "9335"))


def ws():
    tabs = json.load(urllib.request.urlopen(f"http://127.0.0.1:{PORT}/json", timeout=5))
    t = [t for t in tabs if t.get("type") == "page" and "instant-gaming.com" in t.get("url", "")] or \
        [t for t in tabs if t.get("type") == "page"]
    return connect(t[0]["webSocketDebuggerUrl"], max_size=20_000_000, open_timeout=10)


def call(c, method, **params):
    call.i = getattr(call, "i", 0) + 1
    c.send(json.dumps({"id": call.i, "method": method, "params": params}))
    while True:
        m = json.loads(c.recv(timeout=30))
        if m.get("id") == call.i:
            if "error" in m:
                raise SystemExit(f"CDP error: {m['error']}")
            return m.get("result", {})


def ig(cookies):
    return [k for k in cookies if "instant-gaming.com" in k["domain"]]


a = sys.argv[1:]
with ws() as c:
    call(c, "Network.enable")
    cookies = ig(call(c, "Network.getAllCookies")["cookies"])
    if a[0] == "list":
        for k in sorted(cookies, key=lambda k: (k["name"], k["domain"])):
            print(f'{k["name"]:<22} {k["domain"]:<28} len={len(k["value"]):<4} sha8={hashlib.sha256(k["value"].encode()).hexdigest()[:8]} '
                  f'httpOnly={k.get("httpOnly")} sameSite={k.get("sameSite","-")} exp={int(k.get("expires",-1))}')
    elif a[0] == "save":
        hit = [k for k in cookies if k["name"] == a[1]]
        if not hit:
            raise SystemExit(f"no cookie {a[1]}")
        fd = os.open(a[2], os.O_WRONLY | os.O_CREAT | os.O_TRUNC, 0o600)
        os.write(fd, json.dumps(hit[0]).encode()); os.close(fd)
        print(f"saved {a[1]} domain={hit[0]['domain']} len={len(hit[0]['value'])} sha8={hashlib.sha256(hit[0]['value'].encode()).hexdigest()[:8]}")
    elif a[0] == "drop":
        n = 0
        for k in cookies:
            if k["name"] in a[1:]:
                call(c, "Network.deleteCookies", name=k["name"], domain=k["domain"], path=k["path"]); n += 1
        print(f"dropped {n}")
    elif a[0] == "plant":
        k = json.load(open(a[1]))
        p = {x: k[x] for x in ("name", "value", "domain", "path", "secure", "httpOnly") if x in k}
        if k.get("sameSite"):
            p["sameSite"] = k["sameSite"]
        if k.get("expires", -1) > 0:
            p["expires"] = k["expires"]
        r = call(c, "Network.setCookie", **p)
        print(f"planted {k['name']} ok={r.get('success')} sha8={hashlib.sha256(k['value'].encode()).hexdigest()[:8]}")
