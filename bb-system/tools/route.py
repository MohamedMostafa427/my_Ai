#!/usr/bin/env python3
"""route.py — deterministic TRIGGERS + Arsenal routing engine (P2). Desk tool: reads files, sends nothing.

Data flow
  surface text ──► testplan.detect_features()  (P1, unchanged)           ──► features{id: band, conf, observed}
       │                                                                          │
       ├──► evidence index (lines, whole path segments, params, cookies, headers, statuses)
       │                                                                          ▼
       └──► candidate generators, each emitting (candidate id, signal hits):
              F  feature bindings   FEATURE-PLAYBOOKS scenario `card:` fields × emitted features
              R  curated rules      tools/route_rules.json (cards, playbooks, arsenal triggers)
              T  tech fingerprints  strict tokens auto-extracted from cards/tech/*.md "Fire when you see"
            Arsenal: `status` is read live from each technique's frontmatter and ENFORCED (only armed / applied /
            signal-observed-here may fire; anything else — including a missing or unreadable status, or a status such
            as refuted-here that applies to one target — fails closed as status_ineligible). The frontmatter
            triggers/preconditions/requires/kill_switch TEXT is carried into the output for the operator; the
            executable versions of those conditions are the curated rules in route_rules.json.
            ──► merge by stable id (duplicates folded, every source kept)
            ──► gates, in order: arsenal status · kill_switch · absent-trigger · exclusions · preconditions · confidence band
            ──► overlap detection (arsenal↔bridged card, related cards on identical evidence, identical evidence)
            ──► deterministic JSON (sorted keys and lists, no timestamps)

Stable ids: card:<cat>/<slug> · playbook:<anchor> (TRIGGERS.md supplementary link anchor) · arsenal:<ID>.
Catalog = every TRIGGERS.md row (cards + playbooks) + every ~/.claude/arsenal/techniques/*.md.

Output (schema "bb-route/1"; `--schema` prints the field reference):
  recommendations[]  status recommended|conditional (preconditions unknown, none unsatisfied)
  rejected[]         every candidate that produced at least one signal but failed a gate, with reason_code
  overlap_groups[]   overlapping or duplicate-purpose recommendations and which one to prefer
Reason codes: status_ineligible · kill_switch · excluded · precondition_unsatisfied · insufficient_evidence · unknown_id.
Confidence and band are computed from OBSERVED signals only; inferred signals are reported (confidence_with_inferred,
observation = observed | mixed | inferred) but never lift a candidate into a band.

Usage:
  python3 -I tools/route.py --surface recon/surface.txt [--context ctx.json] [--explain] [--include-low-features]
  python3 -I tools/route.py --schema | --selftest
FLOOR: routing produces hypotheses to open, never findings; it stages and fires nothing.
"""
import argparse, fnmatch, glob, hashlib, importlib.machinery, importlib.util, json, os, re, sys

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
DEF_RULES = os.path.join(HERE, "route_rules.json")
DEF_TRIGGERS = os.path.join(ROOT, "methodology", "TRIGGERS.md")
DEF_CARDS = os.path.join(ROOT, "methodology", "cards")
DEF_DOC = os.path.join(ROOT, "methodology", "FEATURE-PLAYBOOKS.md")
DEF_BRIDGE = os.path.join(ROOT, "methodology", "ARSENAL-BRIDGE.md")
DEF_ARSENAL = os.path.expanduser("~/.claude/arsenal/techniques")
SCHEMA_VERSION = "bb-route/1"
INELIGIBLE_STATUS = ("refuted", "remediated", "reference", "unfireable", "retired", "destructive")
ELIGIBLE_STATUS = ("armed", "applied", "signal-observed-here")
MAX_MATCH_LINE = 8192          # regexes see at most this many chars of a line (bounds backtracking on minified bundles)

FIELDS = {
    "schema": "constant 'bb-route/1'",
    "input": "{surface: path, surface_sha256 (of the normalized text), context, detector, rules_sha256, catalog_sha256 (TRIGGERS, FEATURE-PLAYBOOKS, bridge, feature_signals, cards/tech, arsenal)}",
    "features[]": "{id, band, confidence, observed, emit} from the P1 detector (inputs to the F generator)",
    "recommendations[]": "candidates that passed every gate, sorted by (-confidence, type priority arsenal>card>playbook, id)",
    "recommendations[].id": "stable id card:<cat>/<slug> | playbook:<anchor> | arsenal:<ID>",
    "recommendations[].type / title / path": "catalog type, TRIGGERS title or arsenal name, source file",
    "recommendations[].confidence / band": "noisy-or of distinct signal weights, capped at 0.45 when fewer independent signals than min_signals; band high>=0.75 medium>=0.5 low>=0.2",
    "recommendations[].observation": "observed (all supporting signals seen in the surface) | mixed (observed signals plus inferred ones, which add nothing to the band)",
    "recommendations[].confidence_with_inferred": "noisy-or including inferred signals — informational only",
    "recommendations[].arsenal_frontmatter": "arsenal only: {status, triggers, preconditions, requires, kill_switch} text from the technique file",
    "recommendations[].status": "recommended (all preconditions satisfied) | conditional (some precondition unknown, none unsatisfied)",
    "recommendations[].sources[]": "{via: feature-binding|rule|tech-fingerprint, detail, signals[{kind, value, weight, line, excerpt, observed}]}",
    "recommendations[].preconditions[]": "{requirement, status satisfied|unsatisfied|unknown, basis}",
    "recommendations[].merged_sources": "number of independent generator hits folded into this one id (>1 = duplicate candidates merged)",
    "recommendations[].overlaps": "ids of other recommendations in the same overlap group",
    "recommendations[].explanation": "one-line human reason",
    "rejected[]": "{id, type, title, reason_code, reason, confidence, band, signals_seen, vetoed[]} — every candidate with >=1 signal that failed a gate",
    "overlap_groups[]": "{group_id, kind arsenal-specializes-card|related-same-evidence|identical-evidence, members[], prefer, reason}",
    "stats": "{candidates, recommended, conditional, rejected, by_reason{}, duplicates_merged}",
}


def _load_testplan():
    loader = importlib.machinery.SourceFileLoader("bb_testplan", os.path.join(HERE, "testplan.py"))
    spec = importlib.util.spec_from_loader("bb_testplan", loader)
    mod = importlib.util.module_from_spec(spec)
    loader.exec_module(mod)
    return mod


TP = _load_testplan()


# ----------------------------------------------------------------------------- catalog loaders
def load_triggers(path=DEF_TRIGGERS):
    """TRIGGERS.md rows → {id: {type, title, path, fire_when, section}}."""
    cat, section = {}, None
    for line in open(path, encoding="utf-8"):
        if line.startswith("## "):
            section = line[3:].strip()
        if not line.startswith("| ["):
            continue
        cells = [c.strip() for c in line.strip().strip("|").split("|")]
        m = re.match(r'\[(.+?)\]\(([^)]+)\)', cells[0])
        if not m:
            continue
        title, target = m.group(1), m.group(2)
        mc = re.match(r'cards/(vuln|tech|tool|recon)/([^/#]+)\.md$', target)
        mp = re.search(r'00-playbooks\.md#([a-z0-9-]+)$', target)
        if mc:
            cid, typ, p = f"card:{mc.group(1)}/{mc.group(2)}", "card", os.path.join(ROOT, "methodology", target)
        elif mp:
            cid, typ, p = f"playbook:{mp.group(1)}", "playbook", os.path.normpath(os.path.join(ROOT, "methodology", target.split("#")[0]))
        else:
            continue
        cat[cid] = {"type": typ, "title": title, "path": os.path.relpath(p, ROOT) if p.startswith(ROOT) else p,
                    "fire_when": cells[1] if len(cells) > 1 else "", "section": section}
    return cat


def _frontmatter(text):
    """YAML frontmatter between an opening '---' line and the next line that is exactly '---' (BOM-tolerant).
    Returns None when unterminated, so callers fail closed."""
    text = text.lstrip("\ufeff")
    if not re.match(r'---[ \t]*\r?\n', text):
        return None
    m = re.search(r'^---[ \t]*$', text[3:], re.M)
    return text[3:3 + m.start()] if m else None


def _fm_scalar(fm, key):
    m = re.search(r'^[ \t]*' + re.escape(key) + r':[ \t]*(.*)$', fm or "", re.M)
    return re.sub(r'\s+#.*$', '', m.group(1)).strip().strip('"\'') if m else ""


def _fm_block(fm, key):
    if not fm:
        return ""
    m = re.search(r'^' + re.escape(key) + r':(.*?)(?=^[A-Za-z_][\w-]*:|\Z)', fm, re.M | re.S)
    return " ".join(x.strip() for x in m.group(1).split("\n") if x.strip()) if m else ""


def load_arsenal(adir=DEF_ARSENAL):
    out = {}
    for p in sorted(glob.glob(os.path.join(adir, "*.md"))):
        m = re.match(r'([TM]-\d{4})', os.path.basename(p))
        if not m:
            continue
        fm = _frontmatter(open(p, encoding="utf-8", errors="replace").read())
        out[f"arsenal:{m.group(1)}"] = {
            "type": "arsenal", "title": _fm_scalar(fm, "name") or os.path.basename(p), "path": p,
            "frontmatter_ok": fm is not None,
            "status": _fm_scalar(fm, "status"), "triggers_raw": _fm_block(fm, "triggers"),
            "preconditions_raw": _fm_block(fm, "preconditions"), "requires_raw": _fm_block(fm, "requires"),
            "kill_switch_raw": _fm_block(fm, "kill_switch")}
    return out


def load_bridge(path=DEF_BRIDGE, aliases=None):
    """ARSENAL-BRIDGE table → {arsenal:ID: [fnmatch patterns over FULL catalog ids]}. Backticked `vuln/x` entries
    become 'card:vuln/x'; free-text entries and globs that match nothing are resolved via route_rules bridge_aliases."""
    aliases = {k: v for k, v in (aliases or {}).items() if not k.startswith("_")}
    out = {}
    for line in open(path, encoding="utf-8", errors="replace"):
        m = re.match(r'^\|\s*([TM]-\d{4})\s*\|', line)
        if not m:
            continue
        cell = line.strip().strip("|").split("|")[-1]
        pats = set()
        for p in re.findall(r'`((?:vuln|tech|tool|recon)/[^`]+)`', cell):
            pats.update(aliases.get(p, ["card:" + p]))
        for phrase, ids in aliases.items():
            if not phrase.startswith(("vuln/", "tech/", "tool/", "recon/")) and phrase in cell:
                pats.update(ids)
        out[f"arsenal:{m.group(1)}"] = sorted(pats)
    return out


def _card_section(path, name):
    try:
        t = open(path, encoding="utf-8", errors="replace").read()
    except (OSError, ValueError):
        return ""
    m = re.search(r'^## ' + name + r'[^\n]*\n(.*?)(?=^## |\Z)', t, re.M | re.S)
    return m.group(1) if m else ""


def load_related(cat):
    rel = {}
    for cid, c in cat.items():
        if c["type"] != "card":
            continue
        sec = _card_section(os.path.join(ROOT, c["path"]), "Related")
        rel[cid] = sorted({f"card:{a}/{b}" for a, b in re.findall(r'(vuln|tech|tool|recon)/([a-z0-9_.-]+?)(?:\.md)?\b', sec)})
    return rel


# ----------------------------------------------------------------------------- tech fingerprint extraction
_HDR_VAL = re.compile(r'\b([A-Za-z][A-Za-z0-9]*(?:-[A-Za-z0-9]+)+)\s*:\s*([A-Za-z][\w.\-]{2,})')
_HDR_NAME = re.compile(r'\b(x-[a-z0-9]+(?:-[a-z0-9]+)*)\b', re.I)
_PATH = re.compile(r'(?<![\w.:])(/[A-Za-z0-9_.\-~]+(?:/[A-Za-z0-9_.\-~<>{}*]+)*/?)')
_LITERAL = re.compile(r'`([^`]{6,60})`|"([^"]{6,60})"|\'([^\']{6,60})\'')
_COOKIE_TOK = re.compile(r'\b([A-Za-z_][A-Za-z0-9_]*[._][A-Za-z0-9_.]+|[A-Z]{5,}[A-Z0-9_]*)\b')


def extract_tech_signals(cid, path, cfg):
    """Strict structured tokens from a tech card's fingerprint bullets. No bare English words."""
    sec = _card_section(os.path.join(ROOT, path), "Fire when you see")
    gr, gh, gl = set(cfg["generic_routes"]), set(cfg["generic_headers"]), set(cfg["generic_literals"])
    gc = {c.lower() for c in cfg.get("generic_cookies", [])}
    gv = {v.lower() for v in cfg.get("generic_header_values", [])}
    gseq = {s.lower() for s in cfg.get("generic_route_seqs", [])}
    hdr_val, hdr_name, sigs = {}, set(), {}
    for bullet in [b.strip()[2:] for b in sec.split("\n") if b.strip().startswith("- ")]:
        for name, val in _HDR_VAL.findall(bullet):
            n = name.lower()
            if n not in gh and "-" in n and val.lower() not in gv:
                hdr_val.setdefault(n, set()).add(val.lower())
        for name in _HDR_NAME.findall(bullet):
            if name.lower() not in gh:
                hdr_name.add(name.lower())
        if re.search(r'cookie', bullet, re.I):
            for tok in _COOKIE_TOK.findall(bullet):
                tl = tok.lower()
                if tl in gl or tl in gc or tok.startswith("/") or re.search(r'\.(key|exe|dll|js|json|php|xml|txt|conf|ini)$', tl):
                    continue
                sigs[("cookie", f"^{re.escape(tok)}$")] = cfg["cookie"]
        for p in _PATH.findall(bullet):
            raw = [s for s in p.strip("/").split("/") if s]
            if any(re.search(r'[<>]', s) and not re.fullmatch(r'[<{][^<>{}]*[>}]', s) for s in raw):
                continue
            segs = [re.sub(r'^[<{][^<>{}]*[>}]$', '*', s) for s in raw]
            if not segs or any("*" in s and s != "*" for s in segs) or all(s == "*" for s in segs):
                continue
            meaningful = [s for s in segs if s != "*" and s.lower() not in gr and len(s) >= 3 and re.search(r'[a-z]', s.lower())]
            pat = "/".join(s.lower() for s in segs)
            if not meaningful or pat in gseq or pat in ("a/b/c.data",):
                continue
            sigs[("route", pat)] = cfg["route_multi"] if len(segs) > 1 else cfg["route_single"]
        for groups in _LITERAL.findall(bullet):
            lit = next(g for g in groups if g)
            if (lit.lower() in gl or lit.startswith("/") or re.fullmatch(r'[\d.v]+', lit) or re.search(r'[<>]|\.\.\.|…', lit)
                    or not re.search(r'[_$.A-Z]', lit[1:])):
                continue
            if re.fullmatch(r'[\w.\- ]+', lit) and " " not in lit and "_" not in lit and "." not in lit:
                continue
            sigs[("body", r'(?<![\w])' + re.escape(lit) + r'(?![\w])')] = cfg["literal"]
    for n, vals in hdr_val.items():                       # S1: with-value signals; name-only dropped for these headers
        for v in sorted(vals):
            sigs[("header", rf'(?:^|\s{{2,}}|\t|\|\s*){re.escape(n)}\s*:[^\n]*\b{re.escape(v)}\b')] = cfg["header_with_value"]
    for n in sorted(hdr_name - set(hdr_val)):
        sigs[("header", rf'(?:^|\s{{2,}}|\t|\|\s*){re.escape(n)}\s*:')] = cfg["header_name"]
    return [{"kind": k, "value": v, "w": w} for (k, v), w in sorted(sigs.items())]


# ----------------------------------------------------------------------------- evidence index + matching
class Evidence:
    def __init__(self, surface_text):
        self.lines = [(n, raw[:MAX_MATCH_LINE], low[:MAX_MATCH_LINE]) for n, raw, low in TP._surface_lines(surface_text)]
        self.segs = {n: TP._paths_in(low) for n, _, low in self.lines}
        self.cookies = {n: TP._cookie_names(raw) for n, raw, _ in self.lines}
        self.status = {n: re.findall(r'->\s*(\d{3})\b', low) for n, _, low in self.lines}


def _sig_hits(sig, ev, feats):
    """Yield (line_no, excerpt, observed, full_lower_line) for each place a structured signal matches."""
    k, v = sig["kind"], sig["value"]
    if k == "feature":
        f = feats.get(v)
        if f and f["emit"] and not f.get("context_only"):
            yield (None, f"feature '{v}' {f['band']} ({f['confidence']:.2f})" + ("" if f["observed"] else " INFERRED"), f["observed"], "")
        return
    for n, raw, low in ev.lines:
        if k in ("route", "weak_route"):
            hit = TP._route_hit(v, ev.segs[n])
        elif k == "param":
            hit = TP._param_hit(v, low)
        elif k == "qparam":
            hit = TP._param_hit(v, low, query_only=True)
        elif k == "cookie":
            hit = any(re.search(v, nm, re.I) for nm in ev.cookies[n])
        elif k in ("header", "body"):
            hit = re.search(v, raw, re.I | re.M) is not None
        elif k == "text":
            hit = TP._text_hit(v, low)
        elif k == "status":
            hit = any(re.fullmatch(v, s) for s in ev.status[n])
        else:
            raise ValueError(f"unknown signal kind {k!r}")
        if hit:
            yield (n, raw.strip()[:140], True, low)


def _band(conf, bands):
    for name in ("high", "medium", "low"):
        if conf >= bands[name]:
            return name
    return "none"


def _coerce(val, numeric):
    """Context values: numbers/booleans may arrive as strings. Returns (value, ok)."""
    if isinstance(val, str):
        s = val.strip().lower()
        if s in ("true", "yes"):
            val = True
        elif s in ("false", "no"):
            val = False
        elif re.fullmatch(r'\d+', s):
            val = int(s)
        else:
            return val, False
    if numeric:
        return val, isinstance(val, int) and not isinstance(val, bool)
    return val, isinstance(val, bool)


def _eval_precondition(req, ctx, feats, matched_values):
    if req.startswith("ctx:"):
        body = req[4:]
        m = re.match(r'([a-z_]+)\s*>=\s*(\d+)$', body)
        key = m.group(1) if m else body
        if ctx.get(key) is None:
            return "unknown", f"context '{key}' not provided"
        val, ok = _coerce(ctx[key], numeric=bool(m))
        if not ok:
            return "unknown", f"context {key}={ctx[key]!r} has the wrong type"
        if m:
            return ("satisfied" if val >= int(m.group(2)) else "unsatisfied"), f"context {key}={val} (needs >= {m.group(2)})"
        return ("satisfied" if val is True else "unsatisfied"), f"context {key}={val}"
    if req.startswith("feature:"):
        f = feats.get(req[8:])
        if f and f["emit"] and f["observed"] and not f.get("context_only"):
            return "satisfied", f"feature {req[8:]} {f['band']} (observed)"
        if f and f["emit"]:
            return "unknown", f"feature {req[8:]} emitted but " + ("documentation/dead-route context only" if f.get("context_only") else "INFERRED, not observed")
        return "unsatisfied", f"feature {req[8:]} not detected (band {f['band'] if f else 'none'})"
    if req.startswith("signal:"):
        return ("satisfied", "signal observed") if req[7:] in matched_values else ("unsatisfied", "required signal not observed")
    if req.startswith("flow:"):
        return "unknown", "behavioural precondition — not verifiable from a static surface"
    return "unknown", "unrecognised precondition"


# ----------------------------------------------------------------------------- the router
def route(surface_text, ctx=None, rules_path=DEF_RULES, include_low_features=False, paths=None):
    paths = paths or {}
    if ctx is None:
        ctx = {}
    if not isinstance(ctx, dict):
        raise ValueError("context must be a JSON object, e.g. {\"authenticated\": true, \"controlled_accounts\": 2}")
    ctx = dict(ctx)
    surface_text = surface_text.replace("\r\n", "\n").replace("\r", "\n")
    rules_doc = json.load(open(rules_path, encoding="utf-8"))
    bands = rules_doc["bands"]
    cap_below_min = float(bands.get("cap_below_min_signals", 0.45))
    cat = load_triggers(paths.get("triggers", DEF_TRIGGERS))
    ars = load_arsenal(paths.get("arsenal", DEF_ARSENAL))
    catalog = {**cat, **ars}
    bridge = load_bridge(paths.get("bridge", DEF_BRIDGE), rules_doc.get("bridge_aliases"))
    related = load_related(cat)
    pfeats = TP.parse_doc(paths.get("doc", DEF_DOC))
    det = TP.detect_features(pfeats, surface_text, include_low=include_low_features)
    cx = rules_doc.get("context_exclude", {})
    cx_all = [re.compile(x, re.I) for x in cx.get("all", [])]
    cx_feat = cx_all + [re.compile(x, re.I) for x in cx.get("feature_evidence", [])]
    feats = {}
    for fid, r in det.items():
        obs_lines = [e["excerpt"] or "" for e in r["evidence"] if e.get("observed")]
        ctx_only = bool(obs_lines) and all(any(x.search(l.lower()) for x in cx_feat) for l in obs_lines)
        feats[fid] = {"band": r["band"], "confidence": r["confidence"], "observed": r["observed"], "emit": r["emit"],
                      "context_only": ctx_only}
    ev = Evidence(surface_text)

    # ---- generators → raw hits per candidate id
    cand = {}

    def add(cid, via, detail, sig, hits, vetoed=False):
        c = cand.setdefault(cid, {"sources": {}, "vetoed": []})
        for line, excerpt, observed in hits:
            item = {"kind": sig["kind"], "value": sig["value"], "weight": round(sig["w"], 3),
                    "line": line, "excerpt": excerpt, "observed": observed}
            if vetoed:
                c["vetoed"].append(dict(item, via=via, vetoed_by=vetoed))
            else:
                c["sources"].setdefault((via, detail), []).append(item)

    rules = {r["id"]: r for r in rules_doc["rules"]}
    for rid, r in sorted(rules.items()):
        excl = [re.compile(x, re.I) for x in r.get("exclude", [])] + cx_all
        for sig in r.get("signals", []):
            for line, excerpt, observed, full in _sig_hits(sig, ev, feats):
                veto = next((x.pattern for x in excl if line is not None and x.search(full)), None)
                add(rid, "rule", "route_rules.json", sig, [(line, excerpt, observed)], vetoed=veto)

    bcfg = rules_doc["binding"]
    for f in pfeats:
        fr = feats[f["id"]]
        if not fr["emit"]:
            continue
        counts = {}
        for sc in f["scenarios"]:
            for tok in TP.card_tokens(sc.get("card")):
                counts[tok.lower()] = counts.get(tok.lower(), 0) + 1
        for slug, n in sorted(counts.items()):
            cid = next((k for k in cat if k.startswith("card:") and k.endswith("/" + slug)), None)
            if cid is None:
                continue
            w = (bcfg["multi_scenario"] if n > 1 else bcfg["one_scenario"]) * (0.5 + 0.5 * fr["confidence"])
            sig = {"kind": "feature", "value": f["id"], "w": w}
            note = f"feature '{f['id']}' {fr['band']} ({fr['confidence']:.2f}) binds this card in {n} scenario(s)"
            add(cid, "feature-binding", f"{f['id']} ({n} scenario{'s' if n > 1 else ''})", sig, [(None, note, fr["observed"])],
                vetoed=("feature evidence is documentation/example/dead-route context only" if fr["context_only"] else False))

    tcfg = rules_doc["tech_extract"]
    for cid in sorted(k for k in cat if k.startswith("card:tech/")):
        for sig in extract_tech_signals(cid, cat[cid]["path"], tcfg):
            hits = [(n, e, o) for n, e, o, full in _sig_hits(sig, ev, feats) if not any(x.search(full) for x in cx_all)]
            if hits:
                add(cid, "tech-fingerprint", "cards/tech Fire-when bullet", sig, hits)

    # ---- per-candidate scoring and gates
    recs, rejected = [], []
    dup_total = 0
    def noisy_or(sigs):
        distinct = {}
        for s in sigs:
            key = (s["kind"], s["value"])
            distinct[key] = max(distinct.get(key, 0.0), s["weight"])
        acc = 1.0
        for w in distinct.values():
            acc *= (1.0 - min(w, 0.95))
        return (round(1.0 - acc, 3) if distinct else 0.0), distinct

    tech_single_max = float(tcfg.get("single_signal_max", 0.45))
    for cid in sorted(cand):
        c = cand[cid]
        meta = catalog.get(cid)
        if meta is None:
            rejected.append({"id": cid, "type": "unknown", "title": "", "reason_code": "unknown_id",
                             "reason": "id is not in the catalog (TRIGGERS.md rows + arsenal techniques) — fix route_rules.json",
                             "confidence": 0.0, "band": "none", "signals_seen": 0, "vetoed": []})
            continue
        rule = rules.get(cid, {})
        all_sigs = [s for lst in c["sources"].values() for s in lst]
        observed = [s for s in all_sigs if s["observed"]]
        inferred = [s for s in all_sigs if not s["observed"]]
        conf, distinct_obs = noisy_or(observed)                        # B3: band from observed evidence only
        conf_all, _ = noisy_or(all_sigs)
        independent = len(distinct_obs)                                # S2: distinct (kind, value), not repeated lines
        min_sig = int(rule.get("min_signals", 1))
        if observed and independent < min_sig:
            conf = min(conf, cap_below_min)
        if cid.startswith("card:tech/") and set(c["sources"]) <= {("tech-fingerprint", "cards/tech Fire-when bullet")}:
            strong = any(s["weight"] >= tcfg["header_with_value"] and s["kind"] == "header" for s in observed)
            if independent < 2 and not strong:
                conf = min(conf, tech_single_max)
        band = _band(conf, bands)
        matched_values = {s["value"] for s in observed}
        pre = []
        for req in rule.get("preconditions", []):
            st, basis = _eval_precondition(req, ctx, feats, matched_values)
            pre.append({"requirement": req, "status": st, "basis": basis})
        merged = len(c["sources"])
        dup_total += max(0, merged - 1)

        reason = None
        if meta["type"] == "arsenal" and any(t in meta.get("status", "").lower() for t in INELIGIBLE_STATUS):
            reason = ("status_ineligible", f"arsenal status '{meta['status']}' is not eligible to fire")
        if reason is None and meta["type"] == "arsenal" and (not meta.get("frontmatter_ok") or meta.get("status", "").lower() not in ELIGIBLE_STATUS):
            reason = ("status_ineligible", f"arsenal status unreadable or not an eligible value ({meta.get('status') or 'missing'!r}; eligible: {', '.join(ELIGIBLE_STATUS)})")

        def first_live(sigs):                                        # N11: docs/example lines cannot kill or exclude
            for sig in sigs:
                for n, e, o, full in _sig_hits(sig, ev, feats):
                    if not any(x.search(full) for x in cx_all):
                        return n, e
            return None
        if reason is None:
            hit = first_live(rule.get("kill_switch", []))
            if hit:
                reason = ("kill_switch", f"kill switch observed at L{hit[0]}: {hit[1]}")
        if reason is None:
            hit = first_live(rule.get("absent", []))
            if hit:
                reason = ("excluded", f"absence-trigger violated at L{hit[0]}: {hit[1]}")
        if reason is None and not all_sigs and c["vetoed"]:
            reason = ("excluded", f"all {len(c['vetoed'])} signal(s) vetoed by exclusions")
        if reason is None:
            bad = [p for p in pre if p["status"] == "unsatisfied"]
            if bad:
                reason = ("precondition_unsatisfied", "; ".join(f"{p['requirement']} ({p['basis']})" for p in bad))
        if reason is None and band not in ("high", "medium"):
            if not observed and inferred:
                why = f"inferred only (no observed signal; {conf_all:.2f} with inferred)"
            else:
                why = f"confidence {conf:.2f} ({band})" + (f"; needs >= {min_sig} independent signals, has {independent}" if independent < min_sig else "")
            if c["vetoed"]:
                why += f"; {len(c['vetoed'])} signal(s) vetoed by exclusions"
            reason = ("insufficient_evidence", why)

        sources = [{"via": via, "detail": detail, "signals": sorted(sigs, key=lambda s: (s["line"] or 0, s["kind"], s["value"]))}
                   for (via, detail), sigs in sorted(c["sources"].items())]
        if reason:
            rejected.append({"id": cid, "type": meta["type"], "title": meta["title"], "reason_code": reason[0],
                             "reason": reason[1], "confidence": conf, "band": band, "signals_seen": len(all_sigs),
                             "vetoed": sorted(({k: v for k, v in x.items() if k != "excerpt"} for x in c["vetoed"]),
                                              key=lambda x: (x["line"] or 0, x["value"]))})
            continue
        observation = "observed" if not inferred else "mixed"
        flows = [p for p in pre if p["requirement"].startswith("flow:")]
        status = "conditional" if any(p["status"] == "unknown" for p in pre) else "recommended"
        sig_txt = ", ".join(sorted({f"{s['kind']}:{s['value'][:40]}" + (f"@L{s['line']}" if s['line'] else "") + ("" if s["observed"] else "(inferred)") for s in all_sigs}))[:260]
        expl = f"{band} ({conf:.2f}) {observation}: {sig_txt}"
        if status == "conditional":
            expl += "; unverified: " + ", ".join(p["requirement"] for p in pre if p["status"] == "unknown")
        recs.append({"id": cid, "type": meta["type"], "title": meta["title"], "path": meta["path"] if meta["type"] != "arsenal" else os.path.basename(meta["path"]),
                     "confidence": conf, "confidence_with_inferred": conf_all, "band": band, "observation": observation, "status": status,
                     "flow_unverified": bool(flows), "sources": sources, "preconditions": pre,
                     "merged_sources": merged, "explanation": expl, "overlaps": []})
        if meta["type"] == "arsenal":
            recs[-1]["arsenal_frontmatter"] = {k: meta.get(k + "_raw", "") for k in ("triggers", "preconditions", "requires", "kill_switch")}
            recs[-1]["arsenal_frontmatter"]["status"] = meta.get("status", "")

    # ---- overlaps
    rec_ids = {r["id"] for r in recs}
    groups = {}

    def group(kind, members, prefer, why):
        members = sorted(set(members))
        gid = "ov:" + kind + ":" + "+".join(members)
        groups[gid] = {"group_id": gid, "kind": kind, "members": members, "prefer": prefer, "reason": why}

    paired = set()
    for aid, pats in sorted(bridge.items()):
        if aid not in rec_ids:
            continue
        for cid in sorted(rec_ids):
            if cid != aid and not cid.startswith("arsenal:") and any(fnmatch.fnmatchcase(cid, p) for p in pats):
                group("arsenal-specializes-card", [aid, cid], aid, "ARSENAL-BRIDGE: a proven arsenal ladder outranks the textbook card for the same class")
                paired.add(frozenset((aid, cid)))
    obs_lines = {r["id"]: frozenset(s["line"] for src in r["sources"] for s in src["signals"] if s["line"] is not None and s["observed"]) for r in recs}
    pref = lambda xs: min(xs, key=lambda x: (x.split(":")[0] != "arsenal", x))
    rids = sorted(rec_ids)
    for i, a in enumerate(rids):
        for b in rids[i + 1:]:
            if frozenset((a, b)) in paired or not obs_lines[a] or obs_lines[a] != obs_lines[b]:
                continue
            if b in related.get(a, []) or a in related.get(b, []):
                group("related-same-evidence", [a, b], pref([a, b]), "cards link each other in ## Related and fire on the identical evidence lines")
                paired.add(frozenset((a, b)))
    by_lines = {}
    for r in rids:                                                   # identical-evidence: one group per evidence set
        if obs_lines[r]:
            by_lines.setdefault(obs_lines[r], []).append(r)
    for lines_key, members in sorted(by_lines.items(), key=lambda kv: kv[1]):
        rest = [m for m in members if not any(frozenset((m, o)) in paired for o in members if o != m)]
        if len(rest) > 1:
            group("identical-evidence", rest, pref(rest), "fire on exactly the same evidence lines — likely overlapping guidance")
    for g in groups.values():
        for m in g["members"]:
            for r in recs:
                if r["id"] == m:
                    r["overlaps"] = sorted(set(r["overlaps"]) | (set(g["members"]) - {m}))

    prio = {"arsenal": 0, "card": 1, "playbook": 2}
    recs.sort(key=lambda r: (-r["confidence"], prio[r["type"]], r["id"]))
    for i, r in enumerate(recs, 1):
        r["rank"] = i
    rejected.sort(key=lambda r: (r["reason_code"], r["id"]))
    by_reason = {}
    for r in rejected:
        by_reason[r["reason_code"]] = by_reason.get(r["reason_code"], 0) + 1
    return {
        "schema": SCHEMA_VERSION,
        "input": {"surface_sha256": hashlib.sha256(surface_text.encode()).hexdigest(), "context": ctx,
                  "detector": "testplan.detect_features (P1)",
                  "rules_sha256": hashlib.sha256(open(rules_path, "rb").read()).hexdigest(),
                  "catalog_sha256": _catalog_hash(paths)},
        "features": [dict(id=k, **v) for k, v in sorted(feats.items()) if v["band"] != "none"],
        "recommendations": recs,
        "rejected": rejected,
        "overlap_groups": sorted(groups.values(), key=lambda g: g["group_id"]),
        "stats": {"candidates": len(recs) + len(rejected), "recommended": sum(r["status"] == "recommended" for r in recs),
                  "conditional": sum(r["status"] == "conditional" for r in recs), "rejected": len(rejected),
                  "by_reason": dict(sorted(by_reason.items())), "duplicates_merged": dup_total},
    }


def _catalog_hash(paths):
    h = hashlib.sha256()
    files = [paths.get("triggers", DEF_TRIGGERS), paths.get("doc", DEF_DOC), paths.get("bridge", DEF_BRIDGE), TP.DEF_SIGNALS]
    files += sorted(glob.glob(os.path.join(DEF_CARDS, "tech", "*.md")))
    files += sorted(glob.glob(os.path.join(paths.get("arsenal", DEF_ARSENAL), "*.md")))
    for f in files:
        try:
            h.update(os.path.basename(f).encode() + b"\0" + open(f, "rb").read())
        except OSError:
            h.update(os.path.basename(f).encode() + b"\0<missing>")
    return h.hexdigest()


# ----------------------------------------------------------------------------- CLI
def _explain(out):
    print(f"# Routing — {out['stats']}")
    print("\n## Recommended / conditional")
    for r in out["recommendations"]:
        ov = f"  overlaps {r['overlaps']}" if r["overlaps"] else ""
        print(f"{r['rank']:3}. [{r['status']}] {r['id']} — {r['explanation']}{ov}")
    print("\n## Rejected")
    for r in out["rejected"]:
        print(f"  - {r['id']} [{r['reason_code']}] {r['reason']}")
    if out["overlap_groups"]:
        print("\n## Overlap groups")
        for g in out["overlap_groups"]:
            print(f"  - {g['kind']}: {g['members']} → prefer {g['prefer']} ({g['reason']})")


def selftest(rules_path):
    ok, msgs = True, []
    rules_doc = json.load(open(rules_path, encoding="utf-8"))
    catalog = {**load_triggers(), **load_arsenal()}
    ids = [r["id"] for r in rules_doc["rules"]]
    for name, cond, detail in [
        ("rule ids unique", len(ids) == len(set(ids)), [i for i in ids if ids.count(i) > 1]),
        ("every rule id exists in the catalog", all(i in catalog for i in ids), [i for i in ids if i not in catalog]),
        ("every arsenal technique has a rule", all(a in ids for a in catalog if a.startswith("arsenal:")),
         [a for a in catalog if a.startswith("arsenal:") and a not in ids]),
    ]:
        msgs.append((name, cond, detail)); ok &= cond
    bad = []
    for r in rules_doc["rules"]:
        for key in ("signals", "kill_switch", "absent"):
            for s in r.get(key, []):
                if s["kind"] in ("header", "body", "cookie"):
                    try:
                        re.compile(s["value"])
                    except re.error as e:
                        bad.append((r["id"], s["value"], str(e)))
    msgs.append(("rule regexes compile", not bad, bad)); ok &= not bad
    kinds = {"route", "weak_route", "param", "qparam", "cookie", "header", "body", "text", "status", "feature"}
    unk = [(r["id"], s["kind"]) for r in rules_doc["rules"] for k in ("signals", "kill_switch", "absent") for s in r.get(k, []) if s["kind"] not in kinds]
    msgs.append(("every signal kind is known", not unk, unk)); ok &= not unk
    vocab = re.compile(r'^(ctx:(authenticated|admin_access|source_available|controlled_accounts>=\d+)|feature:[a-z-]+|signal:.+|flow:.+)$')
    badp = [(r["id"], p) for r in rules_doc["rules"] for p in r.get("preconditions", []) if not vocab.match(p)]
    msgs.append(("preconditions use the documented vocabulary", not badp, badp)); ok &= not badp
    sigvals = {r["id"]: {s["value"] for s in r.get("signals", [])} for r in rules_doc["rules"]}
    badsig = [(r["id"], p) for r in rules_doc["rules"] for p in r.get("preconditions", []) if p.startswith("signal:") and p[7:] not in sigvals[r["id"]]]
    msgs.append(("signal: preconditions name a signal of the same rule", not badsig, badsig)); ok &= not badsig
    bridge = load_bridge(DEF_BRIDGE, rules_doc.get("bridge_aliases"))
    dead = [(a, p) for a, ps in bridge.items() for p in ps if not any(fnmatch.fnmatchcase(i, p) for i in catalog)]
    msgs.append(("every bridge pattern resolves to a catalog id", not dead, dead)); ok &= not dead
    badst = [a for a, m in catalog.items() if a.startswith("arsenal:") and (not m.get("frontmatter_ok") or m.get("status", "").lower() not in ELIGIBLE_STATUS)]
    msgs.append((f"arsenal entries that will fail closed on status (info): {len(badst)}", True, badst))
    sample = "GET https://x.test/login -> 200\nX-Powered-By: Express\nGET https://x.test/v1/items/42 -> 403\n"
    a, b = (json.dumps(route(sample, rules_path=rules_path), sort_keys=True) for _ in range(2))
    msgs.append(("deterministic (two runs byte-identical)", a == b, "")); ok &= a == b
    print(f"route.py selftest — {os.path.relpath(rules_path, ROOT)}  (catalog {len(catalog)} ids, {len(ids)} curated rules)")
    for name, cond, detail in msgs:
        print(f"  [{'PASS' if cond else 'FAIL'}] {name}" + (f"  {detail}" if detail and (not cond or 'info' in name) else ""))
    print("OK" if ok else "FAILED")
    return ok


def main():
    ap = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    ap.add_argument("--surface")
    ap.add_argument("--context", help="JSON file: {authenticated, controlled_accounts, admin_access, source_available}")
    ap.add_argument("--rules", default=DEF_RULES)
    ap.add_argument("--include-low-features", action="store_true")
    ap.add_argument("--explain", action="store_true", help="human-readable view instead of JSON")
    ap.add_argument("--schema", action="store_true")
    ap.add_argument("--selftest", action="store_true")
    a = ap.parse_args()
    if a.schema:
        print(json.dumps({"schema": SCHEMA_VERSION, "fields": FIELDS}, indent=1, sort_keys=True))
        return
    if a.selftest:
        sys.exit(0 if selftest(a.rules) else 1)
    if not a.surface:
        ap.error("--surface is required")
    ctx = json.load(open(a.context, encoding="utf-8")) if a.context else {}
    out = route(open(a.surface, encoding="utf-8").read(), ctx, a.rules, a.include_low_features)
    out["input"]["surface"] = a.surface
    if a.explain:
        _explain(out)
    else:
        print(json.dumps(out, indent=1, sort_keys=True, ensure_ascii=False))


if __name__ == "__main__":
    main()
