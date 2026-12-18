#!/usr/bin/env python3
"""Drive the crawl.sh Chrome over its localhost DevTools port (CDP_PORT, default 9333).
usage:
  cdp.py tabs                      list page tabs
  cdp.py nav <url>                 navigate the first page tab, wait for load
  cdp.py eval '<js expr>'          evaluate in the page, print JSON result (await ok)
  cdp.py text [maxchars]           visible text of the page
  cdp.py links                     same-site links on the page (query values stripped)
  cdp.py shot <file.png>           screenshot
Never types credentials: login is the operator's."""
import base64, json, os, sys, time, urllib.parse, urllib.request
from websockets.sync.client import connect

PORT = int(os.environ.get("CDP_PORT", "9333"))


def tabs():
    with urllib.request.urlopen(f"http://127.0.0.1:{PORT}/json", timeout=5) as r:
        return [t for t in json.load(r) if t.get("type") == "page"]


class Tab:
    def __init__(self):
        want = os.environ.get("CDP_TAB", "instant-gaming.com")   # never drive a non-IG tab (e.g. Google sign-in)
        t = [t for t in tabs() if want in (urllib.parse.urlsplit(t["url"]).hostname or "")]
        if not t:
            raise SystemExit(f"no tab on a host containing {want!r} — open one first")
        self.ws = connect(t[0]["webSocketDebuggerUrl"], max_size=50_000_000, open_timeout=10)
        self.i = 0

    def call(self, method, **params):
        self.i += 1
        mid = self.i
        self.ws.send(json.dumps({"id": mid, "method": method, "params": params}))
        while True:
            m = json.loads(self.ws.recv(timeout=60))
            if m.get("id") == mid:
                if "error" in m:
                    raise SystemExit(f"CDP error: {m['error']}")
                return m.get("result", {})

    def eval(self, expr):
        r = self.call("Runtime.evaluate", expression=expr, awaitPromise=True, returnByValue=True)
        if r.get("exceptionDetails"):
            return {"exception": r["exceptionDetails"].get("exception", {}).get("description", "error")}
        return r.get("result", {}).get("value")

    def wait_load(self, timeout=30):
        end = time.time() + timeout
        while time.time() < end:
            if self.eval("document.readyState") == "complete":
                return True
            time.sleep(0.5)
        return False


def main():
    a = sys.argv[1:] or ["tabs"]
    if a[0] == "tabs":
        for t in tabs():
            print(t["id"][:8], t["url"][:120], "|", t.get("title", "")[:60])
        return
    t = Tab()
    if a[0] == "nav":
        t.call("Page.enable")
        t.call("Page.navigate", url=a[1])
        time.sleep(1)
        t.wait_load()
        print(json.dumps({"url": t.eval("location.origin+location.pathname"), "title": t.eval("document.title")}))
    elif a[0] == "eval":
        print(json.dumps(t.eval(a[1]), indent=1)[:200000])
    elif a[0] == "text":
        n = int(a[1]) if len(a) > 1 else 20000
        print((t.eval("document.body ? document.body.innerText : ''") or "")[:n])
    elif a[0] == "links":
        js = ("[...new Set([...document.querySelectorAll('a[href]')].map(a=>{try{const u=new URL(a.href);"
              "return u.hostname.endsWith('instant-gaming.com')?u.origin+u.pathname+(u.search?'?'+[...u.searchParams.keys()].join('&'):''):null}catch(e){return null}}).filter(Boolean))]")
        print("\n".join(t.eval(js) or []))
    elif a[0] == "shot":
        d = t.call("Page.captureScreenshot", format="png")
        open(a[1], "wb").write(base64.b64decode(d["data"]))
        print(a[1])


if __name__ == "__main__":
    main()
