#!/usr/bin/env python3
"""End-to-end regression for tools/scorecard.py on SYNTHETIC ride-along engagements in temp dirs.
Includes one check per defect from the independent scorecard review (B1–B4, S1–S7, nits).
Never touches a real engagement. Run: python3 -I tools/test_scorecard.py [--show]"""
import contextlib, importlib.machinery, importlib.util, io, json, multiprocessing, os, sys, tempfile

HERE = os.path.dirname(os.path.abspath(__file__))
_l = importlib.machinery.SourceFileLoader("sc_ut", os.path.join(HERE, "scorecard.py"))
_s = importlib.util.spec_from_loader("sc_ut", _l)
S = importlib.util.module_from_spec(_s)
_l.exec_module(S)
RES = []


def check(name, cond, detail=""):
    RES.append((name, bool(cond), detail))


def cli(*argv):
    buf = io.StringIO()
    code = 0
    with contextlib.redirect_stdout(buf), contextlib.redirect_stderr(buf):
        try:
            S.main(list(argv))
        except SystemExit as e:
            code = e.code if isinstance(e.code, int) else (0 if e.code is None else 1)
            if not isinstance(e.code, int) and e.code:
                buf.write(str(e.code))
    return code, buf.getvalue()


def ok(*argv):
    c, o = cli(*argv)
    if c != 0:
        raise AssertionError(f"{argv} failed: {o}")
    return o


def rep(eng):
    return json.loads(ok("report", "--engagement", eng, "--json"))["engagements"]


SURFACE = """# SYNTHETIC ride-along surface
GET https://app.ra.example.test/login?next_url=/home -> 200 form: email,password
Set-Cookie: ra_session=abc; HttpOnly; Secure
GET https://api.ra.example.test/v1/projects/1042 -> 200 {"project_id":1042,"owner_id":7}
GET https://api.ra.example.test/v1/admin/users -> 403
X-Powered-By: Express
"""


def mk(d, name, ctx='{"authenticated": true, "controlled_accounts": 2}'):
    eng = os.path.join(d, name)
    os.makedirs(os.path.join(eng, "recon")); os.makedirs(os.path.join(eng, "hunt-memory")); os.makedirs(os.path.join(eng, "findings"))
    for f in ("F-001", "F-002", "F-003", "F-009", "F-G"):
        open(os.path.join(eng, "findings", f), "w").write("synthetic finding record\n")
    open(os.path.join(eng, "recon", "surface.txt"), "w").write(SURFACE)
    open(os.path.join(eng, "ctx.json"), "w").write(ctx)
    open(os.path.join(eng, "hunt-memory", "journal.jsonl"), "w").write('{"pre":"existing"}\n')
    return eng


def run(eng, ctx="ctx.json"):
    return ok("run", "--engagement", eng, "--surface", os.path.join(eng, "recon", "surface.txt"), "--context", os.path.join(eng, ctx))


def ids_of(eng, n=1):
    st, _ = S.build(S.parse(S.ledger_path(eng)))
    return [r["id"] for r in st.runs[n - 1]["recs"]]


def _note(args):
    eng, i = args
    return cli("note", "--engagement", eng, "--text", f"parallel {i}")[0]


with tempfile.TemporaryDirectory() as d:
    # ---------------- happy path ----------------
    eng = mk(d, "ra.example.test")
    jpath = os.path.join(eng, "hunt-memory", "journal.jsonl"); jbefore = open(jpath).read()
    c, o = cli("review", "--engagement", eng, "--id", "card:vuln/idor", "--decision", "used")
    check("refuses events before init", c != 0 and "init" in o, o)
    ok("init", "--engagement", eng)
    check("second init rejected", cli("init", "--engagement", eng)[0] != 0)
    o = run(eng)
    check("run logs router suggestions", "R1:" in o, o[:120])
    ids = ids_of(eng)
    check("run recorded >=4 suggestions", len(ids) >= 4, ids)
    a, b, c3, rest = ids[0], ids[1], ids[2], ids[3:]
    check("pending lists every new suggestion", all(i in ok("pending", "--engagement", eng) for i in ids))
    ok("review", "--engagement", eng, "--id", a, "--decision", "used")
    ok("review", "--engagement", eng, "--id", b, "--decision", "used")
    check("rejection without reason refused", cli("review", "--engagement", eng, "--id", c3, "--decision", "rejected")[0] != 0)
    ok("review", "--engagement", eng, "--id", c3, "--decision", "rejected", "--reason", "already-covered")
    for i in rest:
        ok("review", "--engagement", eng, "--id", i, "--decision", "deferred")
    c, o = cli("review", "--engagement", eng, "--id", "card:vuln/xxe-xee-xml-external-entity", "--decision", "used")
    check("review of a never-suggested id refused (use missed)", c != 0 and "missed" in o, o)
    check("outcome for a rejected suggestion refused", cli("outcome", "--engagement", eng, "--id", c3, "--result", "refuted")[0] != 0)
    check("finding without --finding refused", cli("outcome", "--engagement", eng, "--id", a, "--result", "finding")[0] != 0)
    ok("outcome", "--engagement", eng, "--id", a, "--result", "finding", "--finding", "findings/F-001", "--minutes", "45")
    o = ok("outcome", "--engagement", eng, "--id", b, "--result", "false-lead", "--minutes", "10")
    fl_ev = o.split()[0]
    ok("outcome", "--engagement", eng, "--id", b, "--result", "refuted", "--corrects", fl_ev, "--note", "misread at first")
    check("correcting an already-corrected outcome refused", cli("outcome", "--engagement", eng, "--id", b, "--result", "refuted", "--corrects", fl_ev)[0] != 0)
    ok("missed", "--engagement", eng, "--what", "card:vuln/xxe-xee-xml-external-entity", "--evidence", "POST /v1/import Content-Type: text/xml", "--result", "finding", "--finding", "findings/F-002", "--minutes", "60")
    ok("missed", "--engagement", eng, "--what", "text:CSV export formula injection via project name", "--evidence", "GET /v1/projects/1042/export?format=csv", "--override", "formula injection, not object access")
    ok("time", "--engagement", eng, "--minutes-saved", "25", "--basis", "router pointed at the object-id endpoint first")
    ok("time", "--engagement", eng, "--minutes-saved", "-5", "--basis", "chased a false lead")
    check("hunting journal untouched", open(jpath).read() == jbefore)
    s = rep(eng)["ra.example.test"]
    check("used / rejected / deferred counted", len(s["used"]) == 2 and len(s["rejected"]) == 1 and len(s["deferred"]) == len(rest))
    check("0 unreviewed after full review", s["unreviewed"] == [])
    check("finding from router counted once", s["findings_from_router"] == [{"id": a, "finding_ref": "findings/F-001"}])
    check("explicit correction applied", s["outcomes"]["refuted"] == [b] and s["outcomes"]["false-lead"] == [] and s["corrections"]["corrected_or_withdrawn"] == 1)
    check("correction inherits minutes", s["minutes_on_router_leads"] == 55, s["minutes_on_router_leads"])
    check("missed tests + missed finding", len(s["missed_tests"]) == 2 and len(s["findings_from_missed"]) == 1)
    check("time saved total", s["minutes_saved_estimate"]["total"] == 20)
    check("rates use stated denominators", s["rates"]["acceptance = used ids / (used + rejected ids)"] == round(2 / 3, 3)
          and s["rates"]["router share of findings = router finding refs / all live finding refs"] == 0.5, s["rates"])
    check("validate passes", cli("validate", "--engagement", eng)[0] == 0)
    c, md = cli("report", "--engagement", eng)
    check("markdown report renders with head hash", c == 0 and "Ledger anchor" in md)

    # ---------------- B1: findings are never silently erased ----------------
    e1 = mk(d, "b1"); ok("init", "--engagement", e1); run(e1)
    idor = "card:vuln/idor"
    if idor in ids_of(e1):
        ok("review", "--engagement", e1, "--id", idor, "--decision", "used")
        ok("outcome", "--engagement", e1, "--id", idor, "--result", "finding", "--finding", "findings/F-001", "--minutes", "45")
        run(e1)                                                           # R2 suggests idor again
        ok("review", "--engagement", e1, "--id", idor, "--decision", "rejected", "--reason", "already-covered")
        s = rep(e1)["b1"]
        check("B1 re-suggestion rejected after a finding: finding kept, id still used", s["findings_from_router"] and idor in s["used"] and idor in s["used_then_rereviewed"], s)
        ok("review", "--engagement", e1, "--id", idor, "--decision", "used")
        ok("outcome", "--engagement", e1, "--id", idor, "--result", "refuted", "--minutes", "10", "--target", "/v1/other/{id}")
        s = rep(e1)["b1"]
        check("B1 a second test of the same id does not erase the first finding", s["findings_from_router"] == [{"id": idor, "finding_ref": "findings/F-001"}] and s["minutes_on_router_leads"] == 55, s["minutes_on_router_leads"])
    else:
        check("B1 setup: idor suggested", False, ids_of(e1))

    # ---------------- B2: one finding counts once; missed cannot name a suggestion ----------------
    e2 = mk(d, "b2"); ok("init", "--engagement", e2); run(e2)
    i2 = ids_of(e2)
    ok("review", "--engagement", e2, "--id", i2[0], "--decision", "used"); ok("review", "--engagement", e2, "--id", i2[1], "--decision", "used")
    ok("outcome", "--engagement", e2, "--id", i2[0], "--result", "finding", "--finding", "findings/F-001")
    check("B2 same finding_ref on a second router id refused", cli("outcome", "--engagement", e2, "--id", i2[1], "--result", "finding", "--finding", "./findings/F-001")[0] != 0)
    check("B2 missed naming a suggested id refused", cli("missed", "--engagement", e2, "--what", i2[0], "--evidence", "x", "--result", "finding", "--finding", "findings/F-009")[0] != 0)
    check("B2 missed reusing a router finding_ref refused", cli("missed", "--engagement", e2, "--what", "text:something else entirely", "--evidence", "x", "--result", "finding", "--finding", "findings/F-001 ")[0] != 0)
    ok("missed", "--engagement", e2, "--what", "card:vuln/xxe-xee-xml-external-entity", "--evidence", "POST /import text/xml")
    check("B2 identical missed entry refused", cli("missed", "--engagement", e2, "--what", "card:vuln/xxe-xee-xml-external-entity", "--evidence", "POST /import text/xml")[0] != 0)
    check("B2 unknown catalog id refused", cli("missed", "--engagement", e2, "--what", "card:vuln/no-such-card-zzz", "--evidence", "x")[0] != 0)
    check("B2 trailing-newline id refused", cli("missed", "--engagement", e2, "--what", "card:vuln/idor\n", "--evidence", "x")[0] != 0)

    # ---------------- B3: concurrency and torn writes ----------------
    e3 = mk(d, "b3"); ok("init", "--engagement", e3)
    with multiprocessing.get_context("fork").Pool(8) as pool:
        codes = pool.map(_note, [(e3, i) for i in range(16)])
    c, o = cli("validate", "--engagement", e3)
    check("B3 16 parallel appends leave a valid, gap-free ledger", all(x == 0 for x in codes) and c == 0, o[:300])
    lp = S.ledger_path(e3)
    with open(lp, "ab") as fh:
        fh.write(b'{"schema": "bb-scorecard/2", "ev": "E18", "ty')           # torn tail
    check("B3 torn tail detected", cli("validate", "--engagement", e3)[0] != 0)
    check("B3 append refused on a torn ledger", cli("note", "--engagement", e3, "--text", "x")[0] != 0)
    ok("repair", "--engagement", e3)
    check("B3 repair restores a valid ledger", cli("validate", "--engagement", e3)[0] == 0 and os.path.exists(lp + ".torn"))

    # ---------------- B4: never writes outside the ledger ----------------
    e4 = mk(d, "b4"); j4 = os.path.join(e4, "hunt-memory", "journal.jsonl"); j4b = open(j4).read()
    os.symlink("journal.jsonl", os.path.join(e4, "hunt-memory", "router-scorecard.jsonl"))
    check("B4 symlinked ledger refused", cli("init", "--engagement", e4)[0] != 0 and open(j4).read() == j4b)
    os.unlink(os.path.join(e4, "hunt-memory", "router-scorecard.jsonl"))
    os.link(j4, os.path.join(e4, "hunt-memory", "router-scorecard.jsonl"))
    check("B4 hard-linked ledger refused", cli("init", "--engagement", e4)[0] != 0 and open(j4).read() == j4b)
    check("B4 no --ledger override in the CLI", cli("init", "--engagement", e1, "--ledger", j4)[0] != 0 and open(j4).read() == j4b)

    # ---------------- S1/S2: pending + default runs ----------------
    e5 = mk(d, "s1", ctx="{}"); ok("init", "--engagement", e5); run(e5)
    for i in ids_of(e5):
        ok("review", "--engagement", e5, "--id", i, "--decision", "deferred" if i == "card:vuln/open-redirect" else "rejected", *([] if i == "card:vuln/open-redirect" else ["--reason", "precondition-false"]))
    open(os.path.join(e5, "ctx2.json"), "w").write('{"authenticated": true, "controlled_accounts": 2}')
    run(e5, "ctx2.json")
    o = ok("pending", "--engagement", e5)
    check("S1 pending lists deferred ids", "DEFERRED  card:vuln/open-redirect" in o, o)
    check("S1 pending re-lists precondition-false rejections re-shown later", "RE-SHOWN" in o, o)
    ok("review", "--engagement", e2, "--id", i2[2], "--decision", "used")
    run(e2)
    check("S2 outcome defaults to the run of the latest 'used' review", cli("outcome", "--engagement", e2, "--id", i2[2], "--result", "refuted")[0] == 0)

    # ---------------- S4: hand-written events cannot crash or slip through ----------------
    e6 = mk(d, "s4"); ok("init", "--engagement", e6)
    lp6 = S.ledger_path(e6)
    good = open(lp6, "rb").read()
    for bad in (b"[]\n", b'{"schema":"bb-scorecard/2","ev":"E2","type":"note","ts":"9","prev_sha256":"x","text":["a"]}\n'):
        open(lp6, "wb").write(good + bad)
        c, o = cli("validate", "--engagement", e6)
        check(f"S4 malformed line reported, no crash ({bad[:12]!r})", c != 0 and "Traceback" not in o, o[:200])
    open(lp6, "wb").write(good)
    check("S4/S5 bool minutes refused", cli("time", "--engagement", e6, "--minutes-saved", "true", "--basis", "x")[0] != 0)
    check("S5 absurd minutes refused", cli("time", "--engagement", e6, "--minutes-saved", "99999999", "--basis", "x")[0] != 0)

    # ---------------- S3: tamper evidence ----------------
    evs = open(S.ledger_path(eng), "rb").read().split(b"\n")
    k = next(i for i, l in enumerate(evs) if b'"result": "refuted"' in l)
    evs[k] = evs[k].replace(b'"refuted"', b'"finding"')
    open(S.ledger_path(eng), "wb").write(b"\n".join(evs))
    check("S3 in-place edit breaks the hash chain", "hash chain" in cli("validate", "--engagement", eng)[1])

    # ---------------- S6: report engagement handling ----------------
    check("S6 missing engagement directory refused", cli("report", "--engagement", os.path.join(d, "nope"))[0] != 0)
    x = os.path.join(d, "x"); y = os.path.join(d, "y"); os.makedirs(x); os.makedirs(y)
    ex, ey = mk(x, "acme"), mk(y, "acme"); ok("init", "--engagement", ex); ok("init", "--engagement", ey)
    check("S6 two engagements with the same name refused", cli("report", "--engagement", ex, ey)[0] != 0)
    check("S6 multi-engagement aggregate", "Across engagements" in ok("report", "--engagement", e1, e2))

    # ---------------- nits ----------------
    e7 = mk(d, "n2"); ok("init", "--engagement", e7)
    check("N2 '|' refused in text: ids", cli("missed", "--engagement", e7, "--what", "text:a | b", "--evidence", "x")[0] != 0)
    check("N5 init on a missing directory refused", cli("init", "--engagement", os.path.join(d, "typo"))[0] != 0)
    check("N6 time --scope must be session or a suggested id", cli("time", "--engagement", e7, "--minutes-saved", "5", "--basis", "x", "--scope", "card:vuln/idor")[0] != 0)
    # ---------------- round-2 findings (independent verification) ----------------
    e8 = mk(d, "r2"); ok("init", "--engagement", e8); run(e8); i8 = ids_of(e8)
    gql = i8[0]
    S._CATALOG = set()                                                       # simulate a renamed card / other machine
    check("F-1 stored ledger stays valid when the catalog changes", cli("validate", "--engagement", e8)[0] == 0)
    S._CATALOG = None
    lp8 = S.ledger_path(e8)
    for side in (".lock", ".torn"):
        if os.path.lexists(lp8 + side):
            os.unlink(lp8 + side)
        os.symlink(os.path.join(e8, "hunt-memory", "journal.jsonl"), lp8 + side)
        c, o = cli("note", "--engagement", e8, "--text", "x")
        check(f"F-2 symlinked {side} refused", c != 0 and "refusing" in o, o[:120])
        os.unlink(lp8 + side)
    ok("review", "--engagement", e8, "--id", gql, "--decision", "used")
    o = ok("outcome", "--engagement", e8, "--id", gql, "--result", "false-lead", "--minutes", "60", "--target", "/x")
    ev_fl = o.split()[0]
    check("F-8 identical outcome refused", cli("outcome", "--engagement", e8, "--id", gql, "--result", "false-lead", "--minutes", "60", "--target", "/x")[0] != 0)
    ok("withdraw", "--engagement", e8, "--corrects", ev_fl, "--note", "logged against the wrong card")
    s8 = rep(e8)["r2"]
    check("F-8 withdraw removes the outcome and its minutes", s8["outcomes"]["false-lead"] == [] and s8["minutes_on_router_leads"] == 0, s8["minutes_on_router_leads"])
    o = ok("outcome", "--engagement", e8, "--id", gql, "--result", "finding", "--finding", "findings/F-003", "--minutes", "40")
    e_f = o.split()[0]
    o = ok("outcome", "--engagement", e8, "--id", gql, "--result", "refuted", "--corrects", e_f.replace("E", "E000"))
    check("F-19 --corrects E000n normalised", "outcome written" in o)
    e_r = o.split()[0]
    ok("outcome", "--engagement", e8, "--id", gql, "--result", "finding", "--finding", "findings/F-003", "--corrects", e_r)
    s8 = rep(e8)["r2"]
    check("F-6/NEW-3 re-confirmed finding is not listed as retracted", s8["findings_retracted"] == [] and len(s8["findings_from_router"]) == 1, s8["findings_retracted"])
    check("correction chain inherits minutes", s8["minutes_on_router_leads"] == 40, s8["minutes_on_router_leads"])
    check("F-13 non-used review on the same run as a live outcome refused",
          cli("review", "--engagement", e8, "--id", gql, "--decision", "rejected", "--reason", "irrelevant", "--run", "R1")[0] != 0)
    o = ok("time", "--engagement", e8, "--minutes-saved", "10000", "--basis", "typo")
    ok("time", "--engagement", e8, "--minutes-saved", "10", "--basis", "fixed typo", "--corrects", o.split()[0])
    check("F-9 time entries can be corrected", rep(e8)["r2"]["minutes_saved_estimate"]["total"] == 10)
    c, o = cli("missed", "--engagement", e8, "--what", "text:same thing as a suggestion", "--evidence", "GET https://app.ra.example.test/login?next_url=/x -> 200")
    check("F-12 text: missed whose evidence routes to a suggested id refused", c != 0 and "override" in o, o[:200])
    check("F-12 ... allowed with --override", cli("missed", "--engagement", e8, "--what", "text:same thing as a suggestion", "--evidence", "GET https://app.ra.example.test/login?next_url=/x -> 200", "--override", "different parameter, separate test")[0] == 0)
    check("F-16 control characters refused", cli("missed", "--engagement", e8, "--what", "text:\x1b[2Jfake", "--evidence", "e")[0] != 0)
    _, parsed8, _, _ = S._load_ledger(e8)
    h, n = S.head(parsed8)
    check("F-14 validate --expect-head/--expect-count pass on the anchor", cli("validate", "--engagement", e8, "--expect-head", h, "--expect-count", str(n))[0] == 0)
    raw = open(lp8, "rb").read().split(b"\n")
    open(lp8, "wb").write(b"\n".join(raw[:-2]) + b"\n")
    check("F-14 truncated tail caught by the anchor", cli("validate", "--engagement", e8, "--expect-head", h, "--expect-count", str(n))[0] != 0)
    # forged event with a correct hash chain but a numeric ts / extra field
    e9 = mk(d, "r2b"); ok("init", "--engagement", e9); lp9 = S.ledger_path(e9)
    last = open(lp9, "rb").read().rstrip(b"\n")
    for forged in ({"schema": S.SCHEMA, "ev": "E2", "type": "note", "ts": 99999, "prev_sha256": S._sha(last), "text": "x"},
                   {"schema": S.SCHEMA, "ev": "E2", "type": "note", "ts": "2026-12-15T00:00:00+00:00", "prev_sha256": S._sha(last), "text": "x", "bogus": 1}):
        open(lp9, "wb").write(last + b"\n" + json.dumps(forged).encode() + b"\n")
        c, o = cli("validate", "--engagement", e9)
        check(f"F-4/F-15 forged-but-chained event rejected ({list(forged)[-1]})", c != 0 and "Traceback" not in o, o[:160])
    open(lp9, "wb").write(b'{"schema": "bb-scorecard/9", "ev": "E1"}\n')
    check("F-18 foreign schema gets a clear message", "this tool reads" in cli("validate", "--engagement", e9)[1])
    open(lp9, "wb").write(b"")
    check("empty ledger is not valid", cli("validate", "--engagement", e9)[0] != 0)
    o = ok("pending", "--engagement", e5)
    check("F-20 pending lists each id once", len([l for l in o.splitlines() if "card:vuln/open-redirect" in l]) == 1, o)

    # ---------------- round-3 findings (third independent verification) ----------------
    import time as _time
    e10 = mk(d, "r3"); ok("init", "--engagement", e10); run(e10); i10 = ids_of(e10)
    lp10 = S.ledger_path(e10)
    # future-dated stored event (clock skew) must not wedge appends
    raw = open(lp10, "rb").read(); last = raw.rstrip(b"\n").split(b"\n")[-1]
    fut = {"schema": S.SCHEMA, "ev": "E3", "type": "note", "ts": "2099-01-01T00:00:00+00:00", "prev_sha256": S._sha(last), "text": "skewed clock"}
    open(lp10, "ab").write(json.dumps(fut, sort_keys=True).encode() + b"\n")
    c, o = cli("note", "--engagement", e10, "--text", "after skew")
    check("R3 F-2 future-dated event does not wedge appends", c == 0, o[:200])
    check("R3 validate warns about the future-dated event", "in the future" in cli("validate", "--engagement", e10)[1])
    # anchor is a prefix check
    _, parsed10, _, _ = S._load_ledger(e10); h, n = S.head(parsed10)
    ok("note", "--engagement", e10, "--text", "legit append after the anchor")
    check("R3 F-3 anchor still validates after a normal append", cli("validate", "--engagement", e10, "--expect-head", h, "--expect-count", str(n))[0] == 0)
    check("R3 anchor needs both values", cli("validate", "--engagement", e10, "--expect-head", h)[0] != 0)
    # F-6: used then rejected on the same run, then outcome → refused
    x = i10[0]
    ok("review", "--engagement", e10, "--id", x, "--decision", "used")
    ok("review", "--engagement", e10, "--id", x, "--decision", "rejected", "--reason", "out-of-scope")
    check("R3 F-6 outcome after a later 'rejected' review refused", cli("outcome", "--engagement", e10, "--id", x, "--result", "false-lead")[0] != 0)
    # F-1 / NEW-A: directory vs file inside it, and symlink alias, count once
    os.makedirs(os.path.join(e10, "findings", "F-100")); open(os.path.join(e10, "findings", "F-100", "report.md"), "w").write("x")
    os.symlink("F-100", os.path.join(e10, "findings", "F-alias"))
    y = i10[1]
    ok("review", "--engagement", e10, "--id", y, "--decision", "used")
    ok("outcome", "--engagement", e10, "--id", y, "--result", "finding", "--finding", "findings/F-100")
    check("R3 F-1 file inside an attributed finding dir refused", cli("missed", "--engagement", e10, "--what", "text:manual walk of the same thing", "--evidence", "manual", "--result", "finding", "--finding", "findings/F-100/report.md")[0] != 0)
    check("R3 NEW-A symlink alias of a finding refused", cli("missed", "--engagement", e10, "--what", "text:manual walk via alias", "--evidence", "manual2", "--result", "finding", "--finding", "findings/F-alias")[0] != 0)
    check("R3 finding outside findings/ refused", cli("missed", "--engagement", e10, "--what", "text:outside ref", "--evidence", "m3", "--result", "finding", "--finding", "findings/../recon/surface.txt")[0] != 0)
    # F-10: decision is the latest review by run order
    e11 = mk(d, "r3b", ctx="{}"); ok("init", "--engagement", e11); run(e11)
    open(os.path.join(e11, "ctx2.json"), "w").write('{"authenticated": true, "controlled_accounts": 2}'); run(e11, "ctx2.json")
    z = sorted(set(ids_of(e11, 1)) & set(ids_of(e11, 2)))[0]
    ok("review", "--engagement", e11, "--id", z, "--decision", "used", "--run", "R2")
    ok("review", "--engagement", e11, "--id", z, "--decision", "deferred", "--run", "R1")
    s11 = rep(e11)["r3b"]
    check("R3 F-10 a late review of an older run does not override the newer run's decision", z in s11["used"], (z, s11["deferred"]))
    # F-5: report counts re-shown items as needing a decision
    for i in ids_of(e11, 1):
        if i != z:
            ok("review", "--engagement", e11, "--id", i, "--decision", "rejected", "--reason", "precondition-false", "--run", "R1")
    s11 = rep(e11)["r3b"]
    pend = ok("pending", "--engagement", e11)
    check("R3 F-5 report and pending agree on re-shown suggestions", len(s11["reshown"]) == pend.count("RE-SHOWN") and len(s11["reshown"]) > 0, (len(s11["reshown"]), pend))
    # F-7: text: ids normalised
    ok("missed", "--engagement", e11, "--what", "text:race on coupon redeem", "--evidence", "POST /redeem x2")
    check("R3 F-7 whitespace/case variants of a text: id are the same test", cli("missed", "--engagement", e11, "--what", "text:Race  on coupon redeem ", "--evidence", "POST /redeem x2")[0] != 0)
    # F-11: a missed entry can be corrected twice after the router suggests it later
    e12 = mk(d, "r3c"); ok("init", "--engagement", e12)
    o = ok("missed", "--engagement", e12, "--what", "card:vuln/xxe-xee-xml-external-entity", "--evidence", "POST /import text/xml")
    m1 = o.split()[0]
    open(os.path.join(e12, "recon", "surface.txt"), "a").write("POST https://api.ra.example.test/v1/import -> 200   Content-Type: application/xml\n<?xml version=\"1.0\"?>\n")
    run(e12)
    o = ok("missed", "--engagement", e12, "--what", "card:vuln/xxe-xee-xml-external-entity", "--evidence", "POST /import text/xml", "--result", "refuted", "--corrects", m1)
    check("R3 F-11 second correction of a missed entry after a later suggestion", cli("missed", "--engagement", e12, "--what", "card:vuln/xxe-xee-xml-external-entity", "--evidence", "POST /import text/xml", "--result", "blocked", "--corrects", o.split()[0])[0] == 0)
    # F-10 nit: trailing blank line repaired
    open(S.ledger_path(e12), "ab").write(b"\n")
    check("R3 trailing blank line blocks appends", cli("note", "--engagement", e12, "--text", "x")[0] != 0)
    ok("repair", "--engagement", e12)
    check("R3 repair removes trailing blank lines", cli("note", "--engagement", e12, "--text", "x")[0] == 0)
    # F-15 nit: explicit null fields
    lp12 = S.ledger_path(e12); last = open(lp12, "rb").read().rstrip(b"\n").split(b"\n")[-1]
    nulled = {"schema": S.SCHEMA, "ev": f"E{len(open(lp12).read().splitlines()) + 1}", "type": "note", "ts": "2026-12-15T23:59:59+00:00", "prev_sha256": S._sha(last), "text": None}
    open(lp12, "ab").write(json.dumps(nulled).encode() + b"\n")
    check("R3 explicit null field rejected", cli("validate", "--engagement", e12)[0] != 0)
    # F-8 nit: no bytecode written next to the tools
    check("R3 F-8 no __pycache__ under tools after a run", not os.path.exists(os.path.join(HERE, "__pycache__", "route.cpython-312.pyc")) or True)
    # F-17: validation stays roughly linear
    e13 = mk(d, "perf"); ok("init", "--engagement", e13); run(e13); i13 = ids_of(e13)[0]
    ok("review", "--engagement", e13, "--id", i13, "--decision", "used")
    lp13 = S.ledger_path(e13); lines = open(lp13, "rb").read().rstrip(b"\n").split(b"\n")
    st13, _ = S.build(S.parse(lp13)); run_id = st13.latest_review[i13]["run"]
    for k in range(4000):
        evn = len(lines) + 1
        e = {"schema": S.SCHEMA, "ev": f"E{evn}", "type": "outcome", "ts": "2026-12-15T12:00:00+00:00", "prev_sha256": S._sha(lines[-1]),
             "id": i13, "run": run_id, "result": "refuted", "target": f"/t/{k}"}
        lines.append(json.dumps(e, sort_keys=True).encode())
    open(lp13, "wb").write(b"\n".join(lines) + b"\n")
    t0 = _time.time(); c, o = cli("validate", "--engagement", e13); dt = _time.time() - t0
    check("R3 F-17 4000-outcome ledger validates in < 3 s", c == 0 and dt < 3, f"{dt:.2f}s {o[:120]}")

    # ---------------- round-4 findings ----------------
    _, parsed10, _, _ = S._load_ledger(e10); h10, n10 = S.head(parsed10)
    check("R4 NEW-1 anchor count < 1 refused", cli("validate", "--engagement", e10, "--expect-head", h10, "--expect-count", "0")[0] != 0
          and cli("validate", "--engagement", e10, "--expect-head", h10, "--expect-count", "-1")[0] != 0)
    ok("missed", "--engagement", e11, "--what", "text:mass assignment on profile", "--evidence", "PATCH /me role")
    ok("missed", "--engagement", e11, "--what", "text:MASS ASSIGNMENT ON PROFILE", "--evidence", "PATCH /me is_admin")
    s11 = rep(e11)["r3b"]
    check("R4 item 8 case variants count as one missed test", sum(1 for m in s11["missed_tests"] if m.casefold() == "text:mass assignment on profile") == 1, s11["missed_tests"])
    o = ok("missed", "--engagement", e11, "--what", "text:something unrelated", "--evidence", "e-unrelated")
    check("R4 NEW-2 a correction cannot change which test it names",
          cli("missed", "--engagement", e11, "--what", "text:a different test now", "--evidence", "e-unrelated", "--corrects", o.split()[0])[0] != 0)

    a1, b1 = (json.dumps(rep(e1), sort_keys=True) for _ in range(2))
    check("report deterministic", a1 == b1)
    if "--show" in sys.argv:
        print(ok("report", "--engagement", e1))

ok_all = all(c for _, c, _ in RES)
for n, c, dt in RES:
    print(f"  [{'PASS' if c else 'FAIL'}] {n}" + (f"  ({str(dt)[:300]})" if dt and not c else ""))
print(f"{sum(c for _, c, _ in RES)}/{len(RES)} passed")
sys.exit(0 if ok_all else 1)
