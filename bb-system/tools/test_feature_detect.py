#!/usr/bin/env python3
"""Precision / recall / F1 harness for testplan.py feature detection (desk-only, stdlib, no network).

Usage:
  python3 -I tools/test_feature_detect.py                      # dev set, current testplan.py
  python3 -I tools/test_feature_detect.py --set DIR            # any labelled set (DIR/labels.json + surfaces)
  python3 -I tools/test_feature_detect.py --impl OLD.py        # measure another testplan.py (e.g. a backup)
  python3 -I tools/test_feature_detect.py --min-f1 0.85        # exit 1 if F1 falls below the bar (regression gate)

A labelled set is a directory of synthetic surface files plus labels.json:
  {"<file>": {"present": [feature ids truly present], "notes": {...}}}
Every catalog feature not listed in "present" counts as absent. Scoring is micro-averaged over
(surface, feature) pairs. A feature counts as "detected" when the implementation would emit test
scenarios for it by default (v2: band high/medium; legacy: any token hit).
"""
import argparse, importlib.machinery, importlib.util, json, os, sys

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)


def load_impl(path):
    loader = importlib.machinery.SourceFileLoader("tp_under_test", path)   # any extension (e.g. a .orig backup)
    spec = importlib.util.spec_from_loader("tp_under_test", loader)
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    return mod


def detected_ids(mod, feats, surface_text):
    if hasattr(mod, "detect_features"):                       # v2 API
        res = mod.detect_features(feats, surface_text)
        return {fid for fid, r in res.items() if r["emit"]}
    return {f["id"] for f in feats if mod.recognize_present(f, surface_text)}   # legacy API


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--set", default=os.path.join(HERE, "testdata", "feature-detect", "dev"))
    ap.add_argument("--impl", default=os.path.join(HERE, "testplan.py"))
    ap.add_argument("--doc", default=os.path.join(ROOT, "methodology", "FEATURE-PLAYBOOKS.md"))
    ap.add_argument("--min-f1", type=float, default=None)
    ap.add_argument("--quiet", action="store_true")
    a = ap.parse_args()

    mod = load_impl(a.impl)
    feats = mod.parse_doc(a.doc)
    catalog = {f["id"] for f in feats}
    labels = json.load(open(os.path.join(a.set, "labels.json"), encoding="utf-8"))
    tp = fp = fn = tn = 0
    rows = []
    for fname in sorted(labels):
        truth = set(labels[fname]["present"])
        unknown = truth - catalog
        if unknown:
            sys.exit(f"labels.json: {fname} names unknown feature ids {sorted(unknown)}")
        text = open(os.path.join(a.set, fname), encoding="utf-8").read()
        got = detected_ids(mod, feats, text)
        ftp, ffp, ffn = got & truth, got - truth, truth - got
        tp += len(ftp); fp += len(ffp); fn += len(ffn); tn += len(catalog) - len(got | truth)
        rows.append((fname, len(ftp), sorted(ffp), sorted(ffn)))
    P = tp / (tp + fp) if tp + fp else 0.0
    R = tp / (tp + fn) if tp + fn else 0.0
    F = 2 * P * R / (P + R) if P + R else 0.0
    print(f"impl={os.path.relpath(a.impl)}  set={os.path.relpath(a.set)}  api={'v2' if hasattr(mod, 'detect_features') else 'legacy'}")
    if not a.quiet:
        for fname, ntp, ffp, ffn in rows:
            print(f"  {fname:32} TP={ntp:2}  FP={ffp}  FN={ffn}")
    print(f"TP={tp} FP={fp} FN={fn} TN={tn}  precision={P:.3f} recall={R:.3f} F1={F:.3f}")
    if a.min_f1 is not None and F < a.min_f1:
        print(f"FAIL: F1 {F:.3f} < {a.min_f1}")
        sys.exit(1)


if __name__ == "__main__":
    main()
