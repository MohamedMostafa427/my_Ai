#!/usr/bin/env python3
"""Precision / recall / F1 harness for tools/route.py (P2). Desk-only, stdlib, no network.

  python3 -I tools/test_route.py                       # dev set
  python3 -I tools/test_route.py --set DIR             # any labelled set
  python3 -I tools/test_route.py --min-f1 0.8          # regression gate (exit 1 below)

A labelled set = surfaces NN-*.txt, optional NN-*.ctx.json (engagement context), and labels.json:
  {"<file>": {"context": {...}?, "expected": [ids to open], "must_reject": {"<id>": "<reason_code>"}}}
Scoring: predicted = recommendations (recommended + conditional). Micro P/R/F1 over (surface, id).
must_reject: 'exact' = rejected with the labelled reason_code; 'other-reason' = rejected for another reason;
'absent' = never became a candidate (not recommended, but unexplained); 'LEAKED' = recommended (a failure).
"""
import argparse, importlib.machinery, importlib.util, json, os, sys

HERE = os.path.dirname(os.path.abspath(__file__))


def load(path):
    loader = importlib.machinery.SourceFileLoader("route_under_test", path)
    spec = importlib.util.spec_from_loader("route_under_test", loader)
    mod = importlib.util.module_from_spec(spec)
    loader.exec_module(mod)
    return mod


def naive_route(R, text):
    import re
    low = text.lower()
    cat = {**R.load_triggers(), **R.load_arsenal()}
    hits = set()
    for cid, c in cat.items():
        src = c.get("fire_when", "") + " " + c.get("triggers_raw", "")
        words = {w for w in re.findall(r"[a-z][a-z0-9_.-]{4,}", src.lower())}
        if any(w in low for w in words):
            hits.add(cid)
    return hits


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--set", default=os.path.join(HERE, "testdata", "route", "dev"))
    ap.add_argument("--impl", default=os.path.join(HERE, "route.py"))
    ap.add_argument("--min-f1", type=float)
    ap.add_argument("--quiet", action="store_true")
    ap.add_argument("--baseline", action="store_true",
                    help="score the NAIVE keyword router instead (any >=5-letter word of a TRIGGERS fire-when cell or arsenal trigger found as a substring) — the 'model reads the Markdown' baseline")
    a = ap.parse_args()
    R = load(a.impl)
    labels = json.load(open(os.path.join(a.set, "labels.json"), encoding="utf-8"))
    tp = fp = fn = 0
    rej = {"exact": 0, "other-reason": 0, "absent": 0, "LEAKED": 0}
    print(f"impl={os.path.relpath(a.impl)}  set={os.path.relpath(a.set)}")
    for fname in sorted(k for k in labels if not k.startswith("_")):
        lab = labels[fname]
        ctxp = os.path.join(a.set, fname.rsplit(".", 1)[0] + ".ctx.json")
        ctx = lab.get("context")
        if ctx is None and os.path.exists(ctxp):
            ctx = json.load(open(ctxp, encoding="utf-8"))
        text = open(os.path.join(a.set, fname), encoding="utf-8").read()
        if a.baseline:
            out = {"recommendations": [{"id": i} for i in naive_route(R, text)], "rejected": []}
        else:
            out = R.route(text, ctx or {})
        got = {r["id"] for r in out["recommendations"]}
        exp = set(lab.get("expected", []))
        ftp, ffp, ffn = got & exp, got - exp, exp - got
        tp += len(ftp); fp += len(ffp); fn += len(ffn)
        rmap = {r["id"]: r["reason_code"] for r in out["rejected"]}
        rres = {}
        for rid, code in sorted(lab.get("must_reject", {}).items()):
            res = "LEAKED" if rid in got else ("exact" if rmap.get(rid) == code else ("other-reason" if rid in rmap else "absent"))
            rej[res] += 1
            rres[rid] = res + ("" if res != "other-reason" else f"({rmap[rid]})")
        if not a.quiet:
            print(f"  {fname:28} TP={len(ftp):2} FP={sorted(ffp)} FN={sorted(ffn)}" + (f"  must_reject={rres}" if rres else ""))
    P = tp / (tp + fp) if tp + fp else 0.0
    Rc = tp / (tp + fn) if tp + fn else 0.0
    F = 2 * P * Rc / (P + Rc) if P + Rc else 0.0
    print(f"TP={tp} FP={fp} FN={fn}  precision={P:.3f} recall={Rc:.3f} F1={F:.3f}  must_reject={rej}")
    if a.min_f1 is not None and (F < a.min_f1 or rej["LEAKED"]):
        print(f"FAIL: F1 {F:.3f} < {a.min_f1} or {rej['LEAKED']} must_reject id(s) leaked")
        sys.exit(1)


if __name__ == "__main__":
    main()
