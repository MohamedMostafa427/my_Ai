#!/usr/bin/env python3
"""testplan.py — the deterministic feature-playbook expander: the FEATURE-EXPANSION part of plan().

Parses methodology/FEATURE-PLAYBOOKS.md into structured features+scenarios, validates every
`card:` binding against the real card tree, optionally filters to the features actually present
on a target's surface, and emits the feature-scenario queue (every scenario starts `planned`;
`rank` = an impact tier used only to sort scenarios inside this output). Merging in WSTG items
and matched cards, dropping assessed/known-false items and the final ranking are the
orchestrator's job, not this tool's.

FLOOR: this is a DESK tool. It reads files and emits a plan. It stages nothing, fires nothing,
and sends zero packets. Operator-fires, scope-is-law and the rate caps are unchanged. A scenario
is a hypothesis with a ladder attached, not a finding (methodology/FEATURE-PLAYBOOKS.md).

Usage:
  python3 tools/testplan.py                      # full catalog plan (no target) -> markdown
  python3 tools/testplan.py --json               # same, as JSON
  python3 tools/testplan.py --surface recon.txt  # keep only features recognised on the surface
  python3 tools/testplan.py --selftest           # structural checks against the shipped doc
Options: --doc PATH  --cards DIR
"""
import argparse, json, os, re, sys, glob

DEF_DOC = "methodology/FEATURE-PLAYBOOKS.md"
DEF_CARDS = "methodology/cards"

# Impact-first keyword tiers (first match on do+expect wins): 5 takeover/RCE/cross-tenant · 4 authz/
# IDOR/bypass/forge · 3 injection/SSRF/XSS · 2 disclosure/leak/token · 1 other. Used ONLY to sort
# scenarios inside this generated plan; it is not SYSTEM-PROMPT §8. The hunt's class priority (§8) and
# the impact × exploitability × evidence rank are applied by the orchestrator at plan merge.
IMPACT = [
    (re.compile(r'\b(takeover|ATO|RCE|cross-tenant|cross-org|arbitrary|privileged? escal|become (owner|admin)|full compromise)\b', re.I), 5),
    (re.compile(r'\b(authoriz|BFLA|BOLA|IDOR|privilege|admin-only|bypass|forge|impersonat)\b', re.I), 4),
    (re.compile(r'\b(inject|SSRF|SSTI|XSS|deserial|traversal|SQL)\b', re.I), 3),
    (re.compile(r'\b(disclos|leak|enumerat|exfil|source map|secret|token)\b', re.I), 2),
]

FIELD = {k: re.compile(r'·\s*' + k + r':\s*(.+?)(?=\s+·\s+\w|$)') for k in
         ("expect", "card", "needs", "floor", "arsenal")}
SID_RE = re.compile(r'^\s*-\s*\[\s*([a-z0-9][a-z0-9-]*\.\d+)\s*\]\s*(.*)$')
DO_RE = re.compile(r'^do:\s*(.+?)(?=\s+·\s+(?:expect|card|needs|floor|arsenal):|$)', re.S)


def card_slugs(cards_dir):
    s = set()
    for p in glob.glob(os.path.join(cards_dir, "*", "*.md")):
        s.add(os.path.splitext(os.path.basename(p))[0].lower())
    return s


def rank_of(do, expect):
    blob = (do or "") + " " + (expect or "")
    for rx, score in IMPACT:
        if rx.search(blob):
            return score
    return 1


def parse_scenario(line):
    m = SID_RE.match(line)
    if not m:
        return None
    sid, rest = m.group(1), m.group(2)
    sc = {"sid": sid}
    dm = DO_RE.match(rest)
    sc["do"] = dm.group(1).strip() if dm else rest.split(" · ")[0].strip()
    for k, rx in FIELD.items():
        fm = rx.search(rest)
        sc[k] = fm.group(1).strip() if fm else None
    sc["rank"] = rank_of(sc["do"], sc.get("expect"))
    sc["status"] = "planned"
    return sc


def card_tokens(card_field):
    if not card_field:
        return []
    return [t.strip().strip('`') for t in re.split(r'[\/,+]|\s+', card_field) if re.search(r'[a-z]', t)]


def parse_doc(path):
    """Return the real feature blocks in §5 (skips fenced code, so the §3 schema template is ignored)."""
    features, cur, in_fence = [], None, False
    for line in open(path, encoding="utf-8").read().split("\n"):
        if line.lstrip().startswith("```"):
            in_fence = not in_fence
            continue
        if in_fence:
            continue
        mh = re.match(r'^##\s+Feature:\s*(.+?)\s*$', line)
        if mh:
            if cur:
                features.append(cur)
            cur = {"name": mh.group(1), "id": None, "recognize": None, "needs": None,
                   "chains": None, "scenarios": []}
            continue
        if cur is None:
            continue
        if re.match(r'^(##\s|---\s*$)', line):      # left §5 feature region
            features.append(cur); cur = None; continue
        mid = re.match(r'^\s*-\s*\*\*id:\*\*\s*(\S+)', line)
        if mid:
            cur["id"] = mid.group(1); continue
        for key, field in (("Recognize", "recognize"), ("Needs", "needs"), ("Chains", "chains")):
            mk = re.match(r'^\s*-\s*\*\*' + key + r'[^:]*:\*\*\s*(.+)$', line)
            if mk:
                cur[field] = mk.group(1).strip()
        sc = parse_scenario(line)
        if sc:
            cur["scenarios"].append(sc)
    if cur:
        features.append(cur)
    # a real feature has a concrete id (the §3 template's "<kebab-id>" is skipped by the fence rule anyway)
    return [f for f in features if f["id"] and "<" not in f["id"]]


def fingerprint_tokens(recognize):
    """Distinctive, matchable tokens from a Recognize line — backticked routes/params/path-stems and
    path-shaped strings — NOT generic English. Coarse by design: the feature-mapper sub-agent is the
    authoritative (semantic) recogniser; this is a deterministic pre-filter / fallback."""
    toks = set()
    low = recognize.lower()
    bticks = re.findall(r'`([^`]+)`', low)
    GENERIC_PARAM = {"url", "uri", "key", "token", "code", "type", "name", "user", "email",
                     "role", "page", "next", "lang", "file", "data", "query", "redirect", "id"}
    for b in bticks:
        for p in re.findall(r'([a-z][a-z0-9_]{2,})\s*=', b):            # query/body params: next_url, org_id, …
            if p not in GENERIC_PARAM:                                  # drop bare generic params (substring noise)
                toks.add(p)
        for p in re.findall(r'\b([a-z][a-z0-9_]*_(?:id|url|uri|token|key|secret))\b', b):
            toks.add(p)                                                 # keep compounds: next_url, org_id, …
        for m in re.findall(r'/[a-z0-9_]{2,}(?:/[a-z0-9_{}.*-]+)?', b):  # path stems
            stem = re.sub(r'/\{[^}]*\}.*$', '', m)
            stem = re.split(r'/\.\.\.|/…', stem)[0]
            if len(stem) >= 3:
                toks.add(stem)
    for m in re.findall(r'/[a-z0-9_]{3,}', low):                        # path-shaped outside backticks
        toks.add(m)
    GENERIC = {"/api", "/v1", "/v2", "/app", "/web", "/the", "/com"}
    return {t for t in toks if len(t) >= 3 and t not in GENERIC}


def recognize_present(feature, surface_text):
    """LEGACY detector (pre-2026-12-15): unsafe substring match of Recognize tokens. Kept only for
    `--detector legacy` and before/after measurement (tools/test_feature_detect.py)."""
    if not feature["recognize"]:
        return False
    sl = surface_text.lower()
    return any(t in sl for t in fingerprint_tokens(feature["recognize"]))


# ---------------------------------------------------------------------------------------------
# Detection v2 — evidence-based feature detection (spec: tools/feature_signals.json).
#   * routes match WHOLE path segments (contiguous, '*' = any one segment), never substrings;
#   * params/cookies/headers/body/text are separate signal kinds with their own weights;
#   * per-feature exclusion regexes veto signals on a matching line (recorded, not silent);
#   * ambiguous features need several independent signals (min_signals) to leave the low band;
#   * every result carries a confidence, a band, and the exact evidence lines (or "inferred");
#   * only high/medium features emit scenarios unless --include-low.
# ---------------------------------------------------------------------------------------------
DEF_SIGNALS = os.path.join(os.path.dirname(os.path.abspath(__file__)), "feature_signals.json")
KIND_WEIGHT = {"route": 0.5, "weak_route": 0.2, "param": 0.35, "qparam": 0.35, "cookie": 0.6,
               "header": 0.5, "body": 0.5, "text": 0.3}
_URL_RE = re.compile(r'https?://[^/\s"\'<>]+(/[^\s"\'<>]*)?', re.I)
_BARE_PATH_RE = re.compile(r'(?:^|(?<=[\s"\'(=:,\[]))(/[A-Za-z0-9_\-.~{}%@:*]+(?:/[A-Za-z0-9_\-.~{}%@:*]*)*)')
_COOKIE_LINE_RE = re.compile(r'\b(set-cookie|cookie)\s*:\s*(.+)$', re.I)


def load_signals(path=DEF_SIGNALS):
    with open(path, encoding="utf-8") as fh:
        return json.load(fh)


def _surface_lines(text):
    """(line_no, raw, lower) for evidence lines. '#' comment lines are metadata, never evidence."""
    out = []
    for i, raw in enumerate(text.split("\n"), 1):
        s = raw.strip()
        if s and not s.startswith("#"):
            out.append((i, raw, raw.lower()))
    return out


def _paths_in(line_lower):
    """Path segment lists found in one line: from full URLs and from bare paths that START a token
    (so 'member/admin/owner' in prose is not a path, but '-> 302 /login' is)."""
    found = []
    for m in _URL_RE.finditer(line_lower):
        if m.group(1):
            found.append(m.group(1))
    url_spans = [m.span() for m in _URL_RE.finditer(line_lower)]
    for m in _BARE_PATH_RE.finditer(line_lower):
        if not any(a <= m.start(1) < b for a, b in url_spans):
            found.append(m.group(1))
    segs = []
    for p in found:
        p = re.split(r'[?#]', p, 1)[0]
        s = [x for x in p.split("/") if x]
        if s:
            segs.append(s)
    return segs


def _route_hit(pattern, seg_lists):
    pat = [x for x in pattern.lower().strip("/").split("/") if x]
    for segs in seg_lists:
        for i in range(len(segs) - len(pat) + 1):
            if all(p == "*" or p == segs[i + j] for j, p in enumerate(pat)):
                return True
    return False


def _param_hit(name, line_lower, query_only=False):
    n = re.escape(name.lower())
    if re.search(r'[?&;]' + n + r'=', line_lower):
        return True
    if query_only:
        return False
    if re.search(r'"' + n + r'"\s*:', line_lower) or re.search(r'(?<![\w-])' + n + r'\s*[=:]', line_lower):
        return True
    mf = re.search(r'\b(form|fields)\s*:\s*([^\n]+)', line_lower)       # "form: email,password"
    return bool(mf and name.lower() in re.split(r'[\s,;+]+', mf.group(2)))


def _cookie_names(line_raw):
    m = _COOKIE_LINE_RE.search(line_raw)
    if not m:
        return []
    kind, rest = m.group(1).lower(), m.group(2)
    parts = [rest.split(";", 1)[0]] if kind == "set-cookie" else rest.split(";")
    return [p.split("=", 1)[0].strip() for p in parts if "=" in p]


def _text_hit(phrase, line_lower):
    return re.search(r'(?<![a-z0-9])' + re.escape(phrase.lower()) + r'(?![a-z0-9])', line_lower) is not None


def _band(conf, bands):
    if conf >= bands["high"]:
        return "high"
    if conf >= bands["medium"]:
        return "medium"
    if conf >= bands["low"]:
        return "low"
    return "none"


def detect_features(feats, surface_text, signals=None, include_low=False):
    """Return {feature_id: result}. result = {confidence, band, emit, observed, independent,
    min_signals, evidence[], excluded[], explanation}. Pure function; no I/O beyond the spec load."""
    spec = signals or load_signals()
    bands = spec["_bands"]
    lines = _surface_lines(surface_text)
    seg_cache = {n: _paths_in(low) for n, _, low in lines}
    res = {}
    for f in feats:
        fid = f["id"]
        s = spec["features"].get(fid)
        if s is None:
            res[fid] = {"confidence": 0.0, "band": "none", "emit": False, "observed": False,
                        "independent": 0, "min_signals": None, "evidence": [], "excluded": [],
                        "explanation": "no detection spec for this feature (tools/feature_signals.json)"}
            continue
        w = dict(KIND_WEIGHT, **s.get("weights", {}))
        excl = [re.compile(x, re.I) for x in s.get("exclude", [])]
        ev, ex = [], []
        for n, raw, low in lines:
            hits = []
            segs = seg_cache[n]
            for kind, key in (("route", "routes"), ("weak_route", "weak_routes")):
                hits += [(kind, p) for p in s.get(key, []) if _route_hit(p, segs)]
            hits += [("param", p) for p in s.get("params", []) if _param_hit(p, low)]
            hits += [("qparam", p) for p in s.get("qparams", []) if _param_hit(p, low, query_only=True)]
            names = _cookie_names(raw)
            hits += [("cookie", c) for c in s.get("cookies", []) if any(re.search(c, nm, re.I) for nm in names)]
            hits += [("header", h) for h in s.get("header", []) if re.search(h, low, re.I)]
            hits += [("body", b) for b in s.get("body", []) if re.search(b, raw, re.I)]
            hits += [("text", t) for t in s.get("text", []) if _text_hit(t, low)]
            if not hits:
                continue
            veto = next((x.pattern for x in excl if x.search(low)), None)
            for kind, sig in hits:
                item = {"kind": kind, "signal": sig, "line": n, "excerpt": raw.strip()[:140], "weight": w[kind]}
                (ex.append(dict(item, vetoed_by=veto)) if veto else ev.append(dict(item, observed=True)))
        distinct = {}
        for e in ev:
            distinct.setdefault((e["kind"], e["signal"]), e["weight"])
        conf = 1.0
        for wt in distinct.values():
            conf *= (1.0 - wt)
        conf = 1.0 - conf if distinct else 0.0
        independent = max(len({e["line"] for e in ev}), len({e["kind"] for e in ev})) if ev else 0
        min_sig = int(s.get("min_signals", 1))
        capped = bool(ev) and independent < min_sig
        if capped:
            conf = min(conf, bands["cap_below_min_signals"])
        res[fid] = {"confidence": round(conf, 3), "band": _band(conf, bands), "observed": bool(ev),
                    "independent": independent, "min_signals": min_sig, "evidence": ev, "excluded": ex,
                    "capped_below_min_signals": capped}
    # inferred features: no observed evidence, implied by an observed, emitted feature (always low band)
    for f in feats:
        fid = f["id"]
        s = spec["features"].get(fid) or {}
        r = res[fid]
        if r["observed"]:
            continue
        for rule in s.get("infer_from", []):
            src = res.get(rule["feature"])
            if src and src["observed"] and src["band"] in ("high", "medium"):
                conf = min(float(rule.get("conf", 0.35)), bands["medium"] - 0.01)
                r.update(confidence=round(conf, 3), band=_band(conf, bands),
                         evidence=[{"kind": "inferred", "signal": f"implied by '{rule['feature']}'",
                                    "line": None, "excerpt": None, "weight": conf, "observed": False}])
                break
    for fid, r in res.items():
        r["emit"] = r["band"] in ("high", "medium") or (include_low and r["band"] == "low")
        if "explanation" in r:
            continue
        if not r["evidence"]:
            why = "no signal"
        elif not r["observed"]:
            why = f"INFERRED, not observed ({r['evidence'][0]['signal']})"
        else:
            sig = ", ".join(sorted({f"{e['kind']}:{e['signal']}@L{e['line']}" for e in r["evidence"]}))[:300]
            why = f"{r['independent']} independent signal(s) [{sig}]"
            if r["capped_below_min_signals"]:
                why += f"; capped: needs >= {r['min_signals']} independent signals"
        if r["excluded"]:
            why += f"; {len(r['excluded'])} signal(s) vetoed by exclusions"
        r["explanation"] = f"{r['band']} ({r['confidence']:.2f}): {why}" + ("" if r["emit"] else " -> no scenarios")
    return res


def build(doc, cards_dir, surface_path=None, detector="v2", include_low=False):
    slugs = card_slugs(cards_dir)
    feats = parse_doc(doc)
    surface = open(surface_path, encoding="utf-8").read() if surface_path else None
    det = detect_features(feats, surface, include_low=include_low) if (surface is not None and detector == "v2") else None
    out, bad = [], []
    for f in feats:
        if surface is None:
            present = True
        elif det is not None:
            present = det[f["id"]]["emit"]
        else:
            present = recognize_present(f, surface)
        for sc in f["scenarios"]:
            toks = card_tokens(sc.get("card"))
            sc["card_ok"] = all(t == "NEEDS-INGEST" or t.lower() in slugs for t in toks) if toks else False
            if not sc["card_ok"]:
                bad.append((sc["sid"], sc.get("card")))
        rec = {**f, "present": present}
        if det is not None:
            rec["detection"] = det[f["id"]]
        out.append(rec)
    return out, bad


def emit_markdown(feats, surface_path, explain=False):
    present = [f for f in feats if f["present"]]
    scen = [(f, s) for f in present for s in f["scenarios"]]
    scen.sort(key=lambda fs: (-fs[1]["rank"], fs[0]["id"], fs[1]["sid"]))
    print("# TEST PLAN — materialized from FEATURE-PLAYBOOKS × surface")
    print(f"\n> {'target surface: ' + surface_path if surface_path else 'NO SURFACE — full catalog (all features assumed present)'}")
    print(f"> {len(present)} features present · {len(scen)} scenarios · desk artifact: stages nothing, operator fires.\n")
    if any("detection" in f for f in feats):
        held = [f for f in feats if not f["present"] and f["detection"]["band"] != "none"]
        print("## Detection (v2 — tools/feature_signals.json)")
        for f in sorted(feats, key=lambda x: -x.get("detection", {}).get("confidence", 0)):
            d = f.get("detection")
            if d and (d["band"] != "none" or explain):
                print(f"- `{f['id']}` — {d['explanation']}")
                if explain:
                    for e in d["evidence"]:
                        src = f"L{e['line']}: {e['excerpt']}" if e["observed"] else "inferred"
                        print(f"    - {e['kind']} `{e['signal']}` (w={e['weight']}) · {src}")
                    for e in d["excluded"]:
                        print(f"    - EXCLUDED {e['kind']} `{e['signal']}` · L{e['line']} vetoed by /{e['vetoed_by']}/")
        if held:
            print(f"\n> {len(held)} low-confidence feature(s) produce NO scenarios (re-run with --include-low to plan them).")
    cur = None
    for f, s in sorted(scen, key=lambda fs: (fs[0]["id"], fs[1]["sid"])):
        if f["id"] != cur:
            cur = f["id"]
            print(f"\n## {f['id']} — {f['name']}")
            if f.get("recognize"):
                print(f"*recognize:* {f['recognize'][:160]}")
        ars = f"  [arsenal:{s['arsenal']}]" if s.get("arsenal") else ""
        fl = f"  ⚠ floor:{s['floor']}" if s.get("floor") else ""
        card = s.get("card") or "—"
        mark = "" if s["card_ok"] else "  ❌CARD?"
        print(f"- [ ] (r{s['rank']}) `{s['sid']}` → card:{card}{mark} · {s['do'][:150]}{ars}{fl}")


def _spec_regex_ok(spec):
    try:
        for s in spec["features"].values():
            for key in ("exclude", "cookies", "header", "body"):
                for rx in s.get(key, []):
                    re.compile(rx)
        return True
    except re.error:
        return False


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--doc", default=DEF_DOC)
    ap.add_argument("--cards", default=DEF_CARDS)
    ap.add_argument("--surface")
    ap.add_argument("--json", action="store_true")
    ap.add_argument("--selftest", action="store_true")
    ap.add_argument("--detector", choices=["v2", "legacy"], default="v2",
                    help="v2 = evidence-based (default); legacy = old substring matcher, for comparison only")
    ap.add_argument("--include-low", action="store_true",
                    help="also emit scenarios for low-confidence (or inferred-only) features")
    ap.add_argument("--explain", action="store_true", help="print every evidence line and exclusion")
    a = ap.parse_args()

    if a.selftest:
        feats, bad = build(a.doc, a.cards)
        ids = [f["id"] for f in feats]
        nscen = sum(len(f["scenarios"]) for f in feats)
        checks = [
            ("features parsed (>=25)", len(feats) >= 25, len(feats)),
            ("unique ids", len(ids) == len(set(ids)), f"{len(ids)} ids / {len(set(ids))} unique"),
            ("every feature has recognize", all(f["recognize"] for f in feats), ""),
            ("every scenario has do+expect+card",
             all(s["do"] and s.get("expect") and s.get("card") for f in feats for s in f["scenarios"]), ""),
            ("all card bindings resolve", not bad, bad[:8]),
        ]
        spec = load_signals()
        spec_ids = set(spec["features"])
        checks += [
            ("detection spec covers every feature", set(ids) <= spec_ids, sorted(set(ids) - spec_ids)),
            ("detection spec has no unknown ids", spec_ids <= set(ids), sorted(spec_ids - set(ids))),
            ("detection spec regexes compile", _spec_regex_ok(spec), ""),
        ]
        ok = all(c[1] for c in checks)
        print(f"testplan.py selftest — {a.doc}")
        print(f"  features={len(feats)} scenarios={nscen}")
        for name, passed, detail in checks:
            print(f"  [{'PASS' if passed else 'FAIL'}] {name}" + (f"  ({detail})" if detail else ""))
        print("OK" if ok else "FAILED")
        sys.exit(0 if ok else 1)

    feats, bad = build(a.doc, a.cards, a.surface, detector=a.detector, include_low=a.include_low)
    if a.json:
        print(json.dumps({"doc": a.doc, "surface": a.surface,
                          "feature_count": len(feats),
                          "present": sum(1 for f in feats if f["present"]),
                          "scenario_count": sum(len(f["scenarios"]) for f in feats),
                          "invalid_bindings": bad, "features": feats}, indent=2))
    else:
        emit_markdown(feats, a.surface, explain=a.explain)
    if bad:
        sys.stderr.write(f"\n[warn] {len(bad)} scenario(s) bind a card slug that does not resolve: {bad[:8]}\n")


if __name__ == "__main__":
    main()
