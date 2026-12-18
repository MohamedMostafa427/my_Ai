#!/usr/bin/env python3
"""Desk analyzer for evidence/gap-batch1-2026-12-15 (sends nothing).
usage: python3 -I execution/analyze_batch1.py
Applies the pre-written oracles from execution/runsheet-gap-batch1-2026-12-15.md, using the latest fire of each rung."""
import json, os, re, sys

ENG = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
EV = os.path.join(ENG, "evidence", "gap-batch1-2026-12-15")
BASE_INIT = os.path.join(ENG, "recon", "news-api-2026-12-10", "api-init.body")

def latest():
    rows = {}
    p = os.path.join(EV, "log.tsv")
    if not os.path.exists(p):
        sys.exit("no log.tsv yet: nothing fired")
    for line in open(p):
        f = line.rstrip("\n").split("\t")
        if len(f) < 9:
            continue
        ts, r, url, code, ln, sha, ct, loc, mit = f[:9]
        rows[r] = dict(ts=ts, url=url, code=code, len=int(ln), sha=sha, ct=ct, loc=loc, mit=mit,
                       body=os.path.join(EV, f"{ts}-{r}.body"))
    return rows

def text(r):
    return open(r["body"], "rb").read().decode("utf-8", "replace")

def cls(r):
    b = text(r)
    if r["mit"].startswith("challenge") or "Just a moment" in b:
        return "CF-CHALLENGE"
    if "Sorry, you have been blocked" in b or "block_headline" in b:
        return "CF-BLOCK"
    if r["code"].startswith("3"):
        return f"REDIRECT->{r['loc']}"
    if "DTD HTML 4.01" in b and "<title>" in b:
        return "APACHE-STOCK"
    if "Oops" in b and r["code"] == "404":
        return "IG-OOPS-404"
    return f"{r['code']}-{(r['ct'] or '?').split(';')[0]}"

def keytree(o, p=""):
    out = set()
    if isinstance(o, dict):
        for k, v in o.items():
            out.add(p + "/" + k)
            out |= keytree(v, p + "/" + k)
    elif isinstance(o, list) and o:
        out |= keytree(o[0], p + "[]")
    return out

def scalars(o, p=""):
    if isinstance(o, dict):
        for k, v in o.items():
            yield from scalars(v, p + "/" + k)
    elif isinstance(o, list):
        for i, v in enumerate(o):
            yield from scalars(v, f"{p}[{i}]")
    else:
        yield p, o

def jload(path):
    try:
        return json.loads(open(path, "rb").read())
    except Exception:
        return None

rows = latest()
print("== all rungs")
for r, x in sorted(rows.items()):
    print(f"{r:3} {x['code']:>4} {x['len']:>7}B sha8={x['sha']}  {cls(x)}")

print("\n== D: robots-hidden docs pages (oracle: differs from D0 random sibling AND not Oops/login = real page)")
d0 = rows.get("D0")
for r in ("D1", "D2", "D3"):
    x = rows.get(r)
    if not x:
        continue
    same = d0 and abs(x["len"] - d0["len"]) < 200 and cls(x) == cls(d0)
    verdict = "DEAD (same as random sibling)" if same else \
              ("GATED -> stage the authed follow-up (§3 D*b)" if "login" in x["loc"].lower() or "connect" in x["loc"].lower() else
               ("REAL PAGE -> save + read" if x["code"] == "200" else "CHECK BY HAND"))
    t = re.search(r"<title>(.*?)</title>", text(x), re.S)
    print(f"{r}: {cls(x)}  title={t.group(1).strip()[:80] if t else '-'}  -> {verdict}")

print("\n== N: news init debug toggle (oracle: key-tree or non-nonce value differs from N0 = toggle)")
n0 = rows.get("N0")
j0 = jload(n0["body"]) if n0 else None
jb = jload(BASE_INIT)
if j0 is not None and jb is not None:
    print("N0 vs 12-10 baseline key tree:", "same" if keytree(j0) == keytree(jb) else
          f"DRIFT +{sorted(keytree(j0)-keytree(jb))[:10]} -{sorted(keytree(jb)-keytree(j0))[:10]}")
VOL = re.compile(r"ssid|nonce|csrf|token|time|date|expires|lastvisit", re.I)
for r in ("N1", "N2", "N3"):
    x = rows.get(r)
    if not x or j0 is None:
        continue
    j = jload(x["body"])
    if j is None:
        print(f"{r}: not JSON ({cls(x)}) -> CHECK BY HAND")
        continue
    add, rem = keytree(j) - keytree(j0), keytree(j0) - keytree(j)
    s0 = {p: v for p, v in scalars(j0) if not VOL.search(p)}
    s1 = {p: v for p, v in scalars(j) if not VOL.search(p)}
    vd = sorted(p for p in set(s0) | set(s1) if s0.get(p) != s1.get(p))
    v = "TOGGLE? -> read by hand" if (add or rem or vd) else "REFUTED (equivalent to N0 apart from volatile nonce fields)"
    print(f"{r}: +keys={sorted(add)[:8]} -keys={sorted(rem)[:8]} value-diffs={vd[:8]} -> {v}")

print("\n== W: .well-known")
for r in ("W1", "W2", "W3", "W4"):
    x = rows.get(r)
    if not x:
        continue
    j = jload(x["body"])
    note = ""
    if r == "W1" and isinstance(j, dict):
        note = f"origins={j.get('origins')}  -> any non-www origin feeds the T-0017 hypothesis (hypothesis only)"
    elif r == "W2" and isinstance(j, dict):
        paths = [p for d in (j.get("applinks", {}).get("details") or []) for p in (d.get("paths") or d.get("components") or [])]
        note = f"applinks paths={paths[:20]}"
    elif r == "W3" and isinstance(j, list):
        note = f"targets={[ (e.get('target') or {}).get('package_name') for e in j]} relations={[e.get('relation') for e in j]}"
    elif r == "W4":
        note = f"loc={x['loc']}"
    print(f"{r}: {cls(x)} {note}")
