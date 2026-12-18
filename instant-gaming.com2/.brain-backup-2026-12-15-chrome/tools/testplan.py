#!/usr/bin/env python3
"""testplan.py — the deterministic feature-playbook expander (the engine behind plan()).

Parses methodology/FEATURE-PLAYBOOKS.md into structured features+scenarios, validates every
`card:` binding against the real card tree, optionally filters to the features actually present
on a target's surface, and emits the engagement's materialized TEST PLAN (one ranked, status-
tracked scenario queue).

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

# SYSTEM-PROMPT §8 priority order → a deterministic first-pass rank the planner later refines.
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
    if not feature["recognize"]:
        return False
    sl = surface_text.lower()
    return any(t in sl for t in fingerprint_tokens(feature["recognize"]))


def build(doc, cards_dir, surface_path=None):
    slugs = card_slugs(cards_dir)
    feats = parse_doc(doc)
    surface = open(surface_path, encoding="utf-8").read() if surface_path else None
    out, bad = [], []
    for f in feats:
        present = True if surface is None else recognize_present(f, surface)
        for sc in f["scenarios"]:
            toks = card_tokens(sc.get("card"))
            sc["card_ok"] = all(t == "NEEDS-INGEST" or t.lower() in slugs for t in toks) if toks else False
            if not sc["card_ok"]:
                bad.append((sc["sid"], sc.get("card")))
        out.append({**f, "present": present})
    return out, bad


def emit_markdown(feats, surface_path):
    present = [f for f in feats if f["present"]]
    scen = [(f, s) for f in present for s in f["scenarios"]]
    scen.sort(key=lambda fs: (-fs[1]["rank"], fs[0]["id"], fs[1]["sid"]))
    print("# TEST PLAN — materialized from FEATURE-PLAYBOOKS × surface")
    print(f"\n> {'target surface: ' + surface_path if surface_path else 'NO SURFACE — full catalog (all features assumed present)'}")
    print(f"> {len(present)} features present · {len(scen)} scenarios · desk artifact: stages nothing, operator fires.\n")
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


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--doc", default=DEF_DOC)
    ap.add_argument("--cards", default=DEF_CARDS)
    ap.add_argument("--surface")
    ap.add_argument("--json", action="store_true")
    ap.add_argument("--selftest", action="store_true")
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
        ok = all(c[1] for c in checks)
        print(f"testplan.py selftest — {a.doc}")
        print(f"  features={len(feats)} scenarios={nscen}")
        for name, passed, detail in checks:
            print(f"  [{'PASS' if passed else 'FAIL'}] {name}" + (f"  ({detail})" if detail else ""))
        print("OK" if ok else "FAILED")
        sys.exit(0 if ok else 1)

    feats, bad = build(a.doc, a.cards, a.surface)
    if a.json:
        print(json.dumps({"doc": a.doc, "surface": a.surface,
                          "feature_count": len(feats),
                          "present": sum(1 for f in feats if f["present"]),
                          "scenario_count": sum(len(f["scenarios"]) for f in feats),
                          "invalid_bindings": bad, "features": feats}, indent=2))
    else:
        emit_markdown(feats, a.surface)
    if bad:
        sys.stderr.write(f"\n[warn] {len(bad)} scenario(s) bind a card slug that does not resolve: {bad[:8]}\n")


if __name__ == "__main__":
    main()
