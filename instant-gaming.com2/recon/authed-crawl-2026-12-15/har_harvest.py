#!/usr/bin/env python3
"""HAR -> surface inventory (AUTH-CRAWL A3/A4). Desk-only: reads HAR files, sends nothing.

usage: python3 -I har_harvest.py <out_dir> <file.har> [more.har ...]

Writes into <out_dir>:
  endpoints.tsv     method  host  route_template  statuses  mimes  count  scope   (deduped)
  requests.tsv      every request: time  method  status  url(secrets masked)  resourceType
  params.tsv        host  route  location(query|body|json)  key  example(masked)
  verbs.tsv         process=<verb> dispatcher calls: verb  host  route  body-keys
  hosts.tsv         host  count  scope(in|OUT)       -- OUT = record as a lead, never probe
  resp-headers.tsv  host route  CSP/CORS/HSTS/Cache-Control/X-Frame  + Set-Cookie NAMES+flags (no values)
  cookies.txt       cookie names seen (no values)
  bodies/js/, bodies/json/, bodies/html/   response bodies, deduped by sha1, named by host+path
  MANIFEST-har.md   counts + file list
Secrets (cookie/authorization values, password/token/usid/otp/code params) are never written.
"""
import base64, hashlib, json, os, re, sys
from collections import defaultdict
from urllib.parse import urlsplit, parse_qsl

IN_SCOPE_SUFFIXES = ("instant-gaming.com", "igstaff.com", "ig.team", "fb-analytics.com", "gaming-cdn.com")
DO_NOT_TEST = ("instant-gaming.fr", "press-start.com", "abonnement-xbox-live.com")
SECRET_KEY = re.compile(r"pass|pwd|token|secret|usid|ssid|csrf|otp|code|auto|auth|session|key|sig|captcha|g-recaptcha|cf_|redirectresult|pares|threeds|payload|holdername|\bhash\b", re.I)
SEC_HDRS = ("content-security-policy", "access-control-allow-origin", "access-control-allow-credentials",
            "strict-transport-security", "cache-control", "x-frame-options", "x-content-type-options",
            "server", "x-powered-by", "cf-cache-status", "vary")

_UUID = re.compile(r"[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}")
_HEX = re.compile(r"(?<![A-Za-z0-9])[0-9a-fA-F]{16,}(?![A-Za-z0-9])")
_NUM = re.compile(r"(?<=/)\d{2,}(?=/|$|-)")
_TOK = re.compile(r"(?<=/)[A-Za-z0-9_-]{28,}(?=/|$)")


def scope(host):
    h = host.lower()
    if any(h == d or h.endswith("." + d) for d in DO_NOT_TEST):
        return "DO-NOT-TEST"
    return "in" if any(h == d or h.endswith("." + d) for d in IN_SCOPE_SUFFIXES) else "OUT"


def route(path):
    p = _UUID.sub("{uuid}", path)
    p = _TOK.sub("{token}", p)
    p = _HEX.sub("{hex}", p)
    return _NUM.sub("{id}", p) or "/"


def mask(k, v):
    return "***" if SECRET_KEY.search(k or "") else (v or "")[:80]


def mask_url(u):
    s = urlsplit(u)
    q = "&".join(f"{k}={mask(k, v)}" for k, v in parse_qsl(s.query, keep_blank_values=True))
    return f"{s.scheme}://{s.netloc}{s.path}" + (f"?{q}" if q else "")


def body_params(req):
    pd = req.get("postData") or {}
    mt = (pd.get("mimeType") or "").lower()
    txt = pd.get("text") or ""
    out = []
    if pd.get("params"):
        out = [("body", p.get("name", ""), p.get("value", "")) for p in pd["params"]]
    elif "json" in mt or txt[:1] in "{[":
        try:
            j = json.loads(txt)
            def walk(o, pre=""):
                if isinstance(o, dict):
                    for k, v in o.items():
                        walk(v, f"{pre}.{k}" if pre else k)
                elif isinstance(o, list) and o:
                    walk(o[0], pre + "[]")
                else:
                    out.append(("json", pre, json.dumps(o)[:80]))
            walk(j)
        except Exception:
            pass
    elif "form" in mt or "=" in txt:
        out = [("body", k, v) for k, v in parse_qsl(txt, keep_blank_values=True)]
    return out


def main():
    if len(sys.argv) < 3:
        sys.exit(__doc__)
    od = sys.argv[1]
    for d in ("bodies/js", "bodies/json", "bodies/html"):
        os.makedirs(os.path.join(od, d), exist_ok=True)
    eps = defaultdict(lambda: {"st": set(), "mt": set(), "n": 0})
    params, verbs, hosts, hdrs, cookies, reqs, seen_body = set(), set(), defaultdict(int), {}, set(), [], set()
    nbodies = 0
    for har in sys.argv[2:]:
        entries = json.load(open(har, encoding="utf-8", errors="replace"))["log"]["entries"]
        for e in entries:
            rq, rs = e["request"], e["response"]
            u = urlsplit(rq["url"])
            if u.scheme not in ("http", "https"):
                continue
            host, rt, m = u.hostname or "", route(u.path), rq["method"]
            sc = scope(host)
            hosts[host] += 1
            mime = ((rs.get("content") or {}).get("mimeType") or "").split(";")[0]
            k = (m, host, rt)
            eps[k]["st"].add(str(rs.get("status")))
            eps[k]["mt"].add(mime)
            eps[k]["n"] += 1
            reqs.append((e.get("startedDateTime", ""), m, str(rs.get("status")), mask_url(rq["url"]), e.get("_resourceType", "")))
            for qk, qv in parse_qsl(u.query, keep_blank_values=True):
                params.add((host, rt, "query", qk, mask(qk, qv)))
            bp = body_params(rq)
            for loc, bk, bv in bp:
                params.add((host, rt, loc, bk, mask(bk, bv)))
            pv = [v for loc, bk, v in bp if bk == "process"] + [v for qk, v in parse_qsl(u.query) if qk == "process"]
            for v in pv:
                verbs.add((v, host, rt, ",".join(sorted({bk for _, bk, _ in bp if bk != "process"}))))
            for h in rq.get("headers", []):
                if h["name"].lower() == "cookie":
                    cookies.update(c.split("=", 1)[0].strip() for c in h["value"].split(";") if "=" in c)
            if sc == "in" and (host, rt) not in hdrs:
                rh = {h["name"].lower(): h["value"] for h in rs.get("headers", [])}
                sck = [h["value"].split("=", 1)[0] + "|" + ";".join(x.strip().split("=")[0] for x in h["value"].split(";")[1:])
                       for h in rs.get("headers", []) if h["name"].lower() == "set-cookie"]
                hdrs[(host, rt)] = [rh.get(x, "")[:200] for x in SEC_HDRS] + [" ".join(sck)]
            c = rs.get("content") or {}
            txt = c.get("text")
            if sc == "in" and txt and rs.get("status") == 200:
                raw = base64.b64decode(txt) if c.get("encoding") == "base64" else txt.encode("utf-8", "replace")
                kind = "js" if "javascript" in mime else "json" if "json" in mime else "html" if "html" in mime else None
                hsh = hashlib.sha1(raw).hexdigest()[:12]
                if kind and hsh not in seen_body:
                    seen_body.add(hsh)
                    name = re.sub(r"[^A-Za-z0-9._-]", "_", f"{host}{u.path}")[:150]
                    ext = {"js": ".js", "json": ".json", "html": ".html"}[kind]
                    open(os.path.join(od, "bodies", kind, f"{name}.{hsh}{ext}" if not name.endswith(ext) else f"{name[:-len(ext)]}.{hsh}{ext}"), "wb").write(raw)
                    nbodies += 1

    def w(fn, header, rows):
        with open(os.path.join(od, fn), "w") as f:
            f.write("\t".join(header) + "\n")
            for r in rows:
                f.write("\t".join(str(x).replace("\t", " ").replace("\n", " ") for x in r) + "\n")

    w("endpoints.tsv", ["method", "host", "route", "statuses", "mimes", "count", "scope"],
      sorted((m, h, r, ",".join(sorted(v["st"])), ",".join(sorted(v["mt"])), v["n"], scope(h)) for (m, h, r), v in eps.items()))
    w("requests.tsv", ["time", "method", "status", "url", "type"], reqs)
    w("params.tsv", ["host", "route", "loc", "key", "example"], sorted(params))
    w("verbs.tsv", ["verb", "host", "route", "body_keys"], sorted(verbs))
    w("hosts.tsv", ["host", "count", "scope"], sorted(((h, n, scope(h)) for h, n in hosts.items()), key=lambda x: (x[2], -x[1])))
    w("resp-headers.tsv", ["host", "route"] + list(SEC_HDRS) + ["set-cookie(name|flags)"], [(h, r, *v) for (h, r), v in sorted(hdrs.items())])
    open(os.path.join(od, "cookies.txt"), "w").write("\n".join(sorted(cookies)) + "\n")
    summary = (f"# HAR harvest\n\nInputs: {', '.join(os.path.basename(x) for x in sys.argv[2:])}\n\n"
               f"- requests: {len(reqs)}\n- unique endpoints: {len(eps)}\n- in-scope hosts: {sum(1 for h in hosts if scope(h)=='in')}"
               f" / OUT-of-scope hosts: {sum(1 for h in hosts if scope(h)!='in')}\n- params: {len(params)}\n- dispatcher verbs: {len({v[0] for v in verbs})}\n"
               f"- bodies saved (js/json/html, deduped): {nbodies}\n")
    open(os.path.join(od, "MANIFEST-har.md"), "w").write(summary)
    print(summary)


if __name__ == "__main__":
    main()
