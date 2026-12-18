#!/usr/bin/env python3
"""Unit regressions for tools/route.py — one test per defect found in the independent P2 review.
Desk-only, stdlib, synthetic inputs only. Run: python3 -I tools/test_route_unit.py"""
import importlib.machinery, importlib.util, json, os, sys, tempfile, time

HERE = os.path.dirname(os.path.abspath(__file__))
_l = importlib.machinery.SourceFileLoader("route_ut", os.path.join(HERE, "route.py"))
_s = importlib.util.spec_from_loader("route_ut", _l)
R = importlib.util.module_from_spec(_s)
_l.exec_module(R)

RESULTS = []


def check(name, cond, detail=""):
    RESULTS.append((name, bool(cond), detail))


def recs(text, ctx=None, **kw):
    out = R.route(text, ctx or {}, **kw)
    return {r["id"]: r for r in out["recommendations"]}, {r["id"]: r for r in out["rejected"]}, out


# B1 — arsenal status gate fails closed on nested / BOM / unterminated / missing status
with tempfile.TemporaryDirectory() as d:
    cases = {"T-0016-nested.md": "---\nid: T-0016\nmetadata:\n  status: refuted-here\n---\nbody\n",
             "T-0015-bom.md": "﻿---\nid: T-0015\nstatus: armed\n---\n",
             "T-0012-unterm.md": "---\nid: T-0012\nstatus: armed\nno closing delimiter\n",
             "T-0013-nostatus.md": "---\nid: T-0013\nname: x\nrelated: vuln/cookie-bomb---onerror-xs-leak\n---\n"}
    for fn, body in cases.items():
        open(os.path.join(d, fn), "w", encoding="utf-8").write(body)
    a = R.load_arsenal(d)
    check("B1 nested status parsed", a["arsenal:T-0016"]["status"] == "refuted-here", a["arsenal:T-0016"]["status"])
    check("B1 BOM frontmatter parsed", a["arsenal:T-0015"]["status"] == "armed" and a["arsenal:T-0015"]["frontmatter_ok"])
    check("B1 unterminated frontmatter marked not ok", not a["arsenal:T-0012"]["frontmatter_ok"])
    check("B1 '---' inside a value does not cut the frontmatter", a["arsenal:T-0013"]["frontmatter_ok"] and a["arsenal:T-0013"]["status"] == "")
    surf = "GET https://x.test/a?x=<script>alert(1) -> 403\nGET https://x.test/login?next_url=/a -> 200\nGET https://x.test/b -> 403\nGET https://x.test/c/verify-password -> 200\n"
    rec, rej, _ = recs(surf, paths={"arsenal": d})
    leaked = [i for i in ("arsenal:T-0016", "arsenal:T-0015", "arsenal:T-0012", "arsenal:T-0013") if i in rec]
    check("B1 refuted / unterminated / missing status never recommended", "arsenal:T-0016" not in rec and "arsenal:T-0012" not in rec and "arsenal:T-0013" not in rec, leaked)

# B2 — generic substrings no longer recommend
rec, rej, _ = recs("GET https://x.test/api/alerts -> 403\nGET https://x.test/maps/tiles.mapbox.json -> 403\nPOST https://x.test/api/check-in -> 200\n")
check("B2 /api/alerts 403 does not fire T-0016", "arsenal:T-0016" not in rec)
check("B2 .mapbox.json 403 does not fire T-0009", "arsenal:T-0009" not in rec)
check("B2 /check-in does not fire T-0010", "arsenal:T-0010" not in rec)
rec, rej, _ = recs("Set-Cookie: JSESSIONID=abc; HttpOnly\nWWW-Authenticate: Basic realm=\"x\"\nGET https://x.test/user/register -> 200\nGET https://x.test/rest/v1/items -> 200\n<script src=/js/jquery-3.37.2.min.js>\n")
bad = [i for i in ("card:tech/servicenow", "card:tech/put-method-webdav", "card:tech/drupal", "card:tech/supabase-postgrest", "card:tech/swagger-openapi-ui") if i in rec]
check("B2 tech cards not recommended on one generic token", not bad, bad)

# B3 — inferred signals never lift the band; observation says mixed
rec, rej, _ = recs("GET https://x.test/login -> 200 form: email,password\n", include_low_features=True)
leak = [r for r in rec.values() if r["observation"] == "observed" and any(not s["observed"] for src in r["sources"] for s in src["signals"])]
check("B3 no record labelled observed while carrying inferred signals", not leak, [r["id"] for r in leak])
hwc = rec.get("card:vuln/hacking-with-cookies") or rej.get("card:vuln/hacking-with-cookies")
check("B3 hacking-with-cookies not lifted by the inferred session feature", "card:vuln/hacking-with-cookies" not in rec, hwc and hwc.get("band"))

# B4 — feature precondition: inferred or context-only → unknown, not satisfied
st, why = R._eval_precondition("feature:session", {}, {"session": {"emit": True, "observed": False, "band": "low"}}, set())
check("B4 inferred feature precondition is unknown", st == "unknown", why)
st, why = R._eval_precondition("feature:webhooks", {}, {"webhooks": {"emit": True, "observed": True, "band": "medium", "context_only": True}}, set())
check("B4 context-only feature precondition is unknown", st == "unknown", why)

# S1 — header name not double-counted with its with-value signal
rec, rej, out = recs("X-Powered-By: Express\n")
r = rec.get("card:tech/nodejs-express") or rej.get("card:tech/nodejs-express")
check("S1 one header line counts once (nodejs-express not high)", r is None or r["band"] != "high", r and (r["band"], r["confidence"]))

# S2 — one signal repeated on two lines is not two independent signals
rec, rej, _ = recs('POST https://x.test/w/options -> 200 {"rpId":"x.test"}\nPOST https://x.test/w/options2 -> 200 {"rpId":"x.test"}\n')
check("S2 T-0017 (min 2) not recommended on one repeated signal", "arsenal:T-0017" not in rec)

# S3 — exclusion vetoes see the whole line
pad = "x" * 160
rec, rej, _ = recs(f"GET https://x.test/{pad}/docs/guide?next_url=/a -> 200\n")
check("S3 /docs/ after 150 chars still vetoes", "card:vuln/open-redirect" not in rec)

# S4 — generic exclusion words no longer veto real evidence
rec, rej, _ = recs('POST https://x.test/upload -> 200 multipart/form-data <input type="file" placeholder="choose">\n')
check("S4 'placeholder=' does not veto file-upload evidence", "card:vuln/file-upload" in rec or rej.get("card:vuln/file-upload", {}).get("reason_code") != "excluded")

# S6 — unknown ids surface as rejected/unknown_id
with tempfile.TemporaryDirectory() as d:
    rules = json.load(open(R.DEF_RULES, encoding="utf-8"))
    rules["rules"].append({"id": "card:vuln/does-not-exist", "min_signals": 1, "signals": [{"kind": "status", "value": "403", "w": 0.9}]})
    p = os.path.join(d, "rules.json"); json.dump(rules, open(p, "w"))
    _, rej, _ = recs("GET https://x.test/a -> 403\n", rules_path=p)
    check("S6 unknown rule id reported as unknown_id", rej.get("card:vuln/does-not-exist", {}).get("reason_code") == "unknown_id")

# S7 — context coercion and type checks
st, _ = R._eval_precondition("ctx:controlled_accounts>=2", {"controlled_accounts": "2"}, {}, set())
check("S7 '2' string coerces to 2", st == "satisfied")
st, _ = R._eval_precondition("ctx:authenticated", {"authenticated": "true"}, {}, set())
check("S7 'true' string coerces to True", st == "satisfied")
st, _ = R._eval_precondition("ctx:controlled_accounts>=1", {"controlled_accounts": True}, {}, set())
check("S7 bool is not a count", st == "unknown")
try:
    R.route("GET https://x.test/ -> 200\n", ["not", "a", "dict"])
    check("S7 non-dict context rejected", False)
except ValueError:
    check("S7 non-dict context rejected", True)

# S8 — long lines stay fast
t0 = time.time()
R.route("POST https://x.test/" + "a" * 400000 + " -> 500\n")
check("S8 400 KB line routes in under 5 s", time.time() - t0 < 5, f"{time.time() - t0:.2f}s")

# N4 — CR-only line endings normalised in route()
a = json.dumps(R.route("GET https://x.test/a -> 403\rGET https://x.test/b -> 200\r"), sort_keys=True)
b = json.dumps(R.route("GET https://x.test/a -> 403\nGET https://x.test/b -> 200\n"), sort_keys=True)
check("N4 CR and LF inputs route identically", a == b)

# N1 — a pair already grouped by the bridge is not also listed as identical-evidence
_, _, out = recs("GET https://x.test/login?next_url=/a -> 200\n")
pairs = [tuple(g["members"]) for g in out["overlap_groups"]]
check("N1 no duplicate overlap pairs", len(pairs) == len(set(pairs)), pairs)

ok = all(c for _, c, _ in RESULTS)
for name, cond, detail in RESULTS:
    print(f"  [{'PASS' if cond else 'FAIL'}] {name}" + (f"  ({detail})" if detail and not cond else ""))
print(f"{sum(c for _, c, _ in RESULTS)}/{len(RESULTS)} passed")
sys.exit(0 if ok else 1)
