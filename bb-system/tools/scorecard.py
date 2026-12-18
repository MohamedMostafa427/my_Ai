#!/usr/bin/env python3
"""scorecard.py — engagement scorecard for the router (does route.py earn its place?). Desk tool; sends nothing.

Answers, per engagement and across engagements:
  recommendations used / rejected · missed tests · time saved · findings · false leads.

Ledger: <engagement>/hunt-memory/router-scorecard.jsonl — APPEND-ONLY, hash-chained JSON lines, one event per
line. It never reads or writes hunt-memory/journal.jsonl or any other engagement file. The ledger and its side
files (.lock, .torn) must be regular, single-link, non-symlink files inside <engagement>/hunt-memory/; every write
(append and repair) holds an exclusive lock.

Passive ride-along workflow (router suggests, the human reviews EVERY suggestion, the human fires):
  scorecard.py init     --engagement DIR
  scorecard.py run      --engagement DIR --surface recon/surface.txt [--context ctx.json]
  scorecard.py pending  --engagement DIR               # NEW / DEFERRED / RE-SHOWN suggestions needing a decision
  scorecard.py review   --engagement DIR --id card:vuln/idor --decision used|rejected|deferred [--reason R] [--note ...]
  scorecard.py outcome  --engagement DIR --id card:vuln/idor --result finding|refuted|unreached|blocked|false-lead
                        [--finding findings/F-001-idor] [--minutes 40] [--target /v1/projects/{id}] [--corrects E12]
  scorecard.py missed   --engagement DIR --what card:vuln/xxe-xee-xml-external-entity --evidence "POST /import text/xml"
                        [--result ...] [--finding ...] [--minutes ...] [--corrects E15] [--override "why"]
  scorecard.py time     --engagement DIR --minutes-saved 30 --basis "..." [--scope ID] [--corrects E20]
  scorecard.py withdraw --engagement DIR --corrects E12 --note "logged twice"   # removes an outcome/missed/time entry
  scorecard.py report   --engagement DIR [DIR ...] [--json]
  scorecard.py validate --engagement DIR [--expect-head SHA256] [--expect-count N]
  scorecard.py repair   --engagement DIR               # moves a torn (partial, unterminated) last line to *.torn

Model
  * A suggestion is identified by its catalog id; runs are provenance.
  * Decision per id = its latest review — except that an id with a live outcome is USED (it was tested). A review
    that contradicts a live outcome is only accepted on a LATER run than that outcome (a re-suggestion).
  * Outcomes are a list per id (one card can be tested on several targets). An entry changes only through an explicit
    correction (--corrects E<n>) or `withdraw`; corrected/withdrawn entries stop counting; a correction without
    --minutes inherits them. Exact repeats (same id, result, target) are refused.
  * finding_ref must name an existing file or directory under <engagement>/findings/ when written; it is stored
    normalised and counts once across the whole ledger (router outcomes and missed tests together).
  * missed = a test the router had NOT suggested when it was logged. A suggested id is refused; a text: entry whose
    evidence line routes to an already-suggested id is refused unless --override gives a reason. Ids that the router
    suggests only later stay in the missed count (the router missed them when it mattered) and are flagged.
  * false-lead = the router's trigger misfired; refuted = a valid lead, tested, not vulnerable.
  * minutes 0..10000 per entry; minutes_saved (operator ESTIMATE) -10000..10000.
  * Catalog membership is checked when an event is WRITTEN; stored events are re-checked for shape only, so a
    renamed card or another machine never invalidates an existing ledger.

Tamper evidence: each line carries prev_sha256 (SHA-256 of the previous line). This detects edits, insertions,
deletions and reordering BEFORE the last line, but NOT an edit of the last line, truncation of the tail, or a fully
recomputed chain. For those, record the anchor that `report`/`validate` print (head sha256 + line count) somewhere
outside the ledger (notes.md, a commit, a message to yourself) and later check it with
`validate --expect-head SHA --expect-count N`: line N must still hash to SHA, so the anchor stays checkable after
later appends. finding_ref is stored as findings/<name> (the first path component, symlinks resolved) and counts once.
"""
import argparse, datetime, fcntl, hashlib, importlib.machinery, importlib.util, json, os, posixpath, re, stat, statistics, sys, unicodedata

HERE = os.path.dirname(os.path.abspath(__file__))
sys.dont_write_bytecode = True          # loading route.py must not write __pycache__ next to the tools
SCHEMA = "bb-scorecard/2"
DECISIONS = ("used", "rejected", "deferred")
REJECT_REASONS = ("irrelevant", "out-of-scope", "already-covered", "duplicate", "precondition-false", "low-value", "other")
RESULTS = ("finding", "refuted", "unreached", "blocked", "false-lead")
TYPES = ("init", "run", "review", "outcome", "missed", "time", "note", "withdraw")
ID_RE = re.compile(r'(card:(vuln|tech|tool|recon)/[A-Za-z0-9_.-]+|playbook:[a-z0-9-]+|arsenal:[TM]-\d{4})\Z')
TEXT_RE = re.compile(r'text:[^\n\r|]{3,300}\Z')
EV_RE, RUN_RE, HEX64 = re.compile(r'E([1-9][0-9]*)\Z'), re.compile(r'R([1-9][0-9]*)\Z'), re.compile(r'[0-9a-f]{64}\Z')
MAX_MIN, MAX_SAVED = 10000, 10000
COMMON = {"schema", "ev", "type", "ts", "prev_sha256"}
FIELDS = {   # type → {field: (required, kind)}
    "init": {"engagement": (True, "str")},
    "run": {"run": (True, "run"), "surface": (True, "str"), "surface_sha256": (True, "hex"), "context": (True, "dict"),
            "router": (True, "router"), "recs": (True, "recs"), "rejected_count": (True, "uint")},
    "review": {"id": (True, "id"), "run": (True, "run"), "decision": (True, "decision"), "reason": (False, "reason"), "note": (False, "text")},
    "outcome": {"id": (True, "id"), "run": (True, "run"), "result": (True, "result"), "finding_ref": (False, "ref"),
                "minutes": (False, "minutes"), "target": (False, "text"), "corrects": (False, "ev"), "note": (False, "text")},
    "missed": {"what": (True, "what"), "evidence": (True, "text"), "result": (False, "result"), "finding_ref": (False, "ref"),
               "minutes": (False, "minutes"), "corrects": (False, "ev"), "override": (False, "text"), "note": (False, "text")},
    "time": {"minutes_saved": (True, "saved"), "basis": (True, "text"), "scope": (True, "scope"), "corrects": (False, "ev")},
    "note": {"text": (True, "text")},
    "withdraw": {"corrects": (True, "ev"), "note": (True, "text")},
}
_CATALOG = None


class Reject(Exception):
    pass


def _load(name, fn):
    loader = importlib.machinery.SourceFileLoader(name, os.path.join(HERE, fn))
    spec = importlib.util.spec_from_loader(name, loader)
    mod = importlib.util.module_from_spec(spec)
    loader.exec_module(mod)
    return mod


def catalog_ids():
    global _CATALOG
    if _CATALOG is None:
        R = _load("bb_route_cat", "route.py")
        _CATALOG = set(R.load_triggers()) | set(R.load_arsenal())
    return _CATALOG


def _clean(s):
    """No control or bidi-override characters in human text (they can rewrite the terminal / report)."""
    return isinstance(s, str) and not any(unicodedata.category(c) in ("Cc", "Cf") and c not in "\t" for c in s)


def _num(s, rx):
    m = rx.match(s) if isinstance(s, str) and s.isascii() else None
    return int(m.group(1)) if m else None


def _ts(s):
    if not isinstance(s, str):
        return None
    try:
        d = datetime.datetime.fromisoformat(s)
    except ValueError:
        return None
    return d if d.tzinfo is not None and d.utcoffset() == datetime.timedelta(0) else None


def _sha(b):
    return hashlib.sha256(b).hexdigest()


# ----------------------------------------------------------------------------- safe file access
def _hm(engagement, create=False):
    eng = os.path.realpath(engagement)
    if not os.path.isdir(eng):
        raise Reject(f"engagement directory {engagement!r} does not exist")
    hm = os.path.join(eng, "hunt-memory")
    if os.path.lexists(hm) and (os.path.islink(hm) or not os.path.isdir(hm)):
        raise Reject("hunt-memory is a symlink or not a directory — refusing")
    if create and not os.path.exists(hm):
        os.mkdir(hm)
    return eng, hm


def _check_file(p, hm):
    if not os.path.lexists(p):
        return
    st = os.lstat(p)
    if stat.S_ISLNK(st.st_mode) or not stat.S_ISREG(st.st_mode):
        raise Reject(f"{p} is not a regular file (symlink?) — refusing")
    if st.st_nlink > 1:
        raise Reject(f"{p} has {st.st_nlink} hard links — refusing")
    j = os.path.join(hm, "journal.jsonl")
    if os.path.exists(j) and os.stat(j).st_ino == st.st_ino:
        raise Reject(f"{p} is the hunting journal — refusing")


def ledger_path(engagement, must_exist=False, create=False):
    eng, hm = _hm(engagement, create=create)
    p = os.path.join(hm, "router-scorecard.jsonl")
    for q in (p, p + ".lock", p + ".torn"):
        _check_file(q, hm)
    if must_exist and not os.path.exists(p):
        raise Reject(f"no ledger at {p} — run `scorecard.py init --engagement DIR` first")
    return p


def _open_safe(p, flags, dir_fd=None):
    """Open a ledger file without following symlinks; with dir_fd the name is resolved inside an already-opened,
    non-symlink hunt-memory directory, so swapping the directory for a symlink after the checks has no effect."""
    name = os.path.basename(p) if dir_fd is not None else p
    fd = os.open(name, flags | os.O_CREAT | getattr(os, "O_NOFOLLOW", 0) | getattr(os, "O_CLOEXEC", 0), 0o644, dir_fd=dir_fd)
    st = os.fstat(fd)
    if not stat.S_ISREG(st.st_mode) or st.st_nlink > 1:
        os.close(fd)
        raise Reject(f"{p} is not a regular single-link file — refusing")
    return fd


def _dir_fd(path):
    return os.open(os.path.dirname(path), os.O_RDONLY | os.O_DIRECTORY | getattr(os, "O_NOFOLLOW", 0) | getattr(os, "O_CLOEXEC", 0))


class Locked:
    def __init__(self, path):
        self.path = path

    def __enter__(self):
        self.dfd = _dir_fd(self.path)
        self.fd = _open_safe(self.path + ".lock", os.O_WRONLY, dir_fd=self.dfd)
        fcntl.flock(self.fd, fcntl.LOCK_EX)
        return self

    def read(self):
        fd = _open_safe(self.path, os.O_RDONLY, dir_fd=self.dfd)
        try:
            chunks = []
            while True:
                b = os.read(fd, 1 << 20)
                if not b:
                    break
                chunks.append(b)
            return b"".join(chunks)
        finally:
            os.close(fd)

    def __exit__(self, *exc):
        fcntl.flock(self.fd, fcntl.LOCK_UN)
        os.close(self.fd)
        os.close(self.dfd)


# ----------------------------------------------------------------------------- parsing + incremental validation
def parse(path, raw=None):
    """→ list of (line_no, bytes, obj|None, error|None). A last line without '\\n' is 'torn'."""
    if raw is None:
        if not os.path.exists(path):
            return []
        raw = open(path, "rb").read()
    if not raw:
        return []
    lines = raw.split(b"\n")
    torn = lines[-1] != b""
    out = []
    for i, b in enumerate(lines if torn else lines[:-1], 1):
        is_torn = torn and i == len(lines)
        if not b.strip():
            out.append((i, b, None, "blank line"))
            continue
        try:
            out.append((i, b, json.loads(b.decode("utf-8")), "torn" if is_torn else None))
        except (ValueError, UnicodeDecodeError) as e:
            out.append((i, b, None, "torn" if is_torn else f"not JSON ({e.__class__.__name__})"))
    return out


class State:
    """Everything validation and scoring need, built incrementally (one pass over the ledger)."""
    def __init__(self):
        self.events, self.by_ev = [], {}
        self.init = None
        self.runs = []                     # run events in order
        self.shown_at = {}                 # id -> [run number, …]
        self.reviews = []
        self.latest_review = {}            # id -> review event
        self.used_reviewed = {}            # id -> [run numbers of 'used' reviews]
        self.entries = {"outcome": {}, "missed": {}, "time": {}}   # ev -> event (all, incl. corrected)
        self.dead = set()                  # evs corrected or withdrawn
        self.last_ts = None
        # incremental indexes (keep validation linear in ledger size)
        self.live_map = {"outcome": {}, "missed": {}, "time": {}}
        self.refs = {}                     # canonical finding_ref -> live ev
        self.okeys = {}                    # (id, result, target) -> live outcome ev
        self.mkeys = {}                    # (casefolded what, evidence) -> live missed ev
        self.live_out_by_id = {}           # id -> {live outcome evs}
        self.first_shown_ev = {}           # id -> event number of the first run that suggested it
        self.root_of = {}                  # ev -> first event of its --corrects chain

    def live(self, kind):
        return self.live_map[kind]

    def live_refs(self):
        return self.refs

    def _kill(self, ev):
        self.dead.add(ev)
        for kind, m in self.live_map.items():
            e = m.pop(ev, None)
            if e is None:
                continue
            if e.get("result") == "finding" and self.refs.get(e.get("finding_ref")) == ev:
                del self.refs[e["finding_ref"]]
            if kind == "outcome":
                self.okeys.pop((e["id"], e["result"], e.get("target")), None)
                self.live_out_by_id.get(e["id"], set()).discard(ev)
            if kind == "missed":
                self.mkeys.pop((_text_key(e["what"]), e["evidence"]), None)

    def root(self, ev):
        """first event of a --corrects chain (cached on apply)"""
        return self.root_of.get(ev, ev)

    def review_key(self, e):
        return (_num(e["run"], RUN_RE), _num(e["ev"], EV_RE))

    def shown_before(self, ev_num):
        """ids shown by runs written before event number ev_num."""
        return {i for i, n in self.first_shown_ev.items() if n < ev_num}

    def was_shown_before(self, cid, ev_num):
        return self.first_shown_ev.get(cid, 10**18) < ev_num

    def apply(self, e):
        self.events.append(e)
        self.by_ev[e["ev"]] = e
        self.last_ts = _ts(e["ts"])
        t = e["type"]
        if t == "init":
            self.init = e
        elif t == "run":
            self.runs.append(e)
            n = _num(e["run"], RUN_RE)
            for r in e["recs"]:
                self.shown_at.setdefault(r["id"], []).append(n)
                self.first_shown_ev.setdefault(r["id"], _num(e["ev"], EV_RE))
        elif t == "review":
            self.reviews.append(e)
            cur = self.latest_review.get(e["id"])
            if cur is None or self.review_key(e) >= self.review_key(cur):      # latest by (run, event), not file order
                self.latest_review[e["id"]] = e
            if e["decision"] == "used":
                self.used_reviewed.setdefault(e["id"], []).append(_num(e["run"], RUN_RE))
        elif t in self.entries:
            self.entries[t][e["ev"]] = e
            self.root_of[e["ev"]] = self.root_of.get(e["corrects"], e["corrects"]) if e.get("corrects") else e["ev"]
            if e.get("corrects"):
                self._kill(e["corrects"])
            self.live_map[t][e["ev"]] = e
            if e.get("result") == "finding":
                self.refs[e["finding_ref"]] = e["ev"]
            if t == "outcome":
                self.okeys[(e["id"], e["result"], e.get("target"))] = e["ev"]
                self.live_out_by_id.setdefault(e["id"], set()).add(e["ev"])
            if t == "missed":
                self.mkeys[(_text_key(e["what"]), e["evidence"])] = e["ev"]
        elif t == "withdraw":
            self._kill(e["corrects"])
            self.dead.add(e["ev"])


def _kind_ok(kind, v, st, writing):
    if kind == "str":
        return _str(v, 300)
    if kind == "text":
        return _str(v, 4000)
    if kind == "hex":
        return isinstance(v, str) and bool(HEX64.match(v))
    if kind == "dict":
        return isinstance(v, dict) and len(json.dumps(v)) < 4000
    if kind == "uint":
        return type(v) is int and 0 <= v <= 100000
    if kind == "run":
        return _num(v, RUN_RE) is not None
    if kind == "ev":
        return _num(v, EV_RE) is not None
    if kind == "id":
        return isinstance(v, str) and bool(ID_RE.match(v))
    if kind == "decision":
        return v in DECISIONS
    if kind == "reason":
        return v in REJECT_REASONS
    if kind == "result":
        return v in RESULTS
    if kind == "ref":
        return isinstance(v, str) and bool(re.fullmatch(r'findings/[A-Za-z0-9._ -]{1,200}', v)) and v.split("/")[1] not in (".", "..") and v == v.strip()
    if kind == "minutes":
        return type(v) is int and 0 <= v <= MAX_MIN
    if kind == "saved":
        return type(v) is int and -MAX_SAVED <= v <= MAX_SAVED
    if kind == "what":
        return isinstance(v, str) and _clean(v) and bool(ID_RE.match(v) or TEXT_RE.match(v))
    if kind == "scope":
        return v == "session" or (isinstance(v, str) and bool(ID_RE.match(v)))
    if kind == "router":
        return isinstance(v, dict) and set(v) == {"route_sha256", "rules_sha256", "catalog_sha256"} and all(isinstance(x, str) and HEX64.match(x) for x in v.values())
    if kind == "recs":
        if not isinstance(v, list) or len(v) > 500:
            return False
        keys = {"id", "rank", "confidence", "band", "status", "observation"}
        for i, r in enumerate(v, 1):
            if not (isinstance(r, dict) and set(r) == keys and isinstance(r["id"], str) and ID_RE.match(r["id"])
                    and type(r["rank"]) is int and r["rank"] == i and isinstance(r["confidence"], (int, float)) and not isinstance(r["confidence"], bool)
                    and 0 <= r["confidence"] <= 1 and r["band"] in ("high", "medium", "low", "none")
                    and r["status"] in ("recommended", "conditional") and r["observation"] in ("observed", "mixed", "inferred")):
                return False
        return len({r["id"] for r in v}) == len(v)
    return False


def _text_key(w):
    return " ".join(w.split()).casefold() if isinstance(w, str) else w


def _norm_text_id(w):
    return "text:" + " ".join(w[5:].split()) if isinstance(w, str) and w.startswith("text:") else w


def canonical_ref(eng, ref):
    """findings/<name>: the first component under <engagement>/findings/, symlinks resolved; must stay inside."""
    fdir = os.path.realpath(os.path.join(eng, "findings"))
    real = os.path.realpath(os.path.join(eng, ref.strip().replace("\\", "/")))
    if os.path.commonpath([real, fdir]) != fdir or real == fdir:
        raise Reject(f"--finding {ref!r} must point inside {fdir}")
    if not os.path.exists(real):
        raise Reject(f"--finding {ref!r} does not exist — create the finding record first")
    return "findings/" + os.path.relpath(real, fdir).split(os.sep)[0]


def _str(x, n):
    return isinstance(x, str) and 0 < len(x) <= n and _clean(x)


def _norm_ref(v):
    v = v.strip().replace("\\", "/")
    v = posixpath.normpath(v)
    return v[2:] if v.startswith("./") else v


def validate_event(ev, st, writing=False, eng=None):
    """Errors for one event given the state of everything before it. writing=True adds the checks that depend on
    the outside world at write time (catalog membership, finding file exists, clock)."""
    if not isinstance(ev, dict):
        return ["event is not a JSON object"]
    t = ev.get("type")
    if t not in TYPES:
        return [f"unknown event type {t!r}"]
    errs = []
    spec = FIELDS[t]
    extra = set(ev) - COMMON - set(spec)
    if extra:
        errs.append(f"{t}: unexpected field(s) {sorted(extra)}")
    for f, (req, kind) in spec.items():
        if f in ev and ev[f] is None:
            errs.append(f"{t}: field '{f}' is null")
        elif f not in ev:
            if req:
                errs.append(f"{t}: missing field '{f}'")
        elif not _kind_ok(kind, ev[f], st, writing):
            errs.append(f"{t}: field '{f}' has an invalid value")
    if errs:
        return errs
    ts = _ts(ev.get("ts"))
    if ts is None:
        return [f"{t}: ts must be an ISO-8601 UTC timestamp"]
    if st.last_ts and ts < st.last_ts:
        errs.append("timestamp goes backwards")
    if writing and ts > datetime.datetime.now(datetime.timezone.utc) + datetime.timedelta(minutes=5) and ts != st.last_ts:
        errs.append("timestamp is in the future")            # a ts clamped to an earlier (future-dated) event is allowed
    if t != "init" and st.init is None:
        return ["ledger has no init event"]
    n_ev = _num(ev.get("ev"), EV_RE) or 0
    if t == "init":
        if st.init is not None:
            errs.append("ledger already initialised")
    elif t == "run":
        if _num(ev["run"], RUN_RE) != len(st.runs) + 1:
            errs.append(f"run: id {ev['run']} out of sequence")
        if writing:
            bad = [r["id"] for r in ev["recs"] if r["id"] not in catalog_ids()]
            if bad:
                errs.append(f"run: not catalog ids: {bad[:3]}")
    elif t == "review":
        cid, rn = ev["id"], _num(ev["run"], RUN_RE)
        if rn not in st.shown_at.get(cid, []):
            errs.append(f"review: {cid} was not suggested in {ev['run']} (never-suggested tests go in `missed`)")
        if (ev["decision"] == "rejected") != (ev.get("reason") is not None):
            errs.append("review: --reason is required for, and only for, a rejection")
        live_runs = [_num(st.by_ev[x]["run"], RUN_RE) for x in st.live_out_by_id.get(cid, ())]
        if live_runs and ev["decision"] != "used" and rn <= max(live_runs):
            errs.append(f"review: {cid} has a live outcome from R{max(live_runs)}; a non-'used' review is only valid on a later re-suggestion (correct or withdraw the outcome instead)")
    elif t in ("outcome", "missed"):
        corr = ev.get("corrects")
        target = st.by_ev.get(corr) if corr else None
        if corr and (target is None or target["type"] != t or corr in st.dead or (t == "outcome" and target["id"] != ev["id"])):
            errs.append(f"{t}: --corrects {corr} must name an earlier live {t}" + (" of the same id" if t == "outcome" else ""))
        if t == "outcome":
            cid = ev["id"]
            if cid not in st.used_reviewed:
                errs.append("outcome: only for a suggestion reviewed as 'used'")
            elif _num(ev["run"], RUN_RE) not in st.used_reviewed[cid]:
                errs.append(f"outcome: {ev['run']} is not a run where {cid} was reviewed 'used'")
            elif st.latest_review.get(cid, {}).get("decision") != "used" and not st.live_out_by_id.get(cid) and not corr:
                errs.append(f"outcome: {cid}'s latest review is '{st.latest_review[cid]['decision']}', not 'used'")
            if not corr and (cid, ev["result"], ev.get("target")) in st.okeys:
                errs.append("outcome: an identical live outcome (id, result, target) exists — use --corrects or withdraw")
        else:
            w = ev["what"]
            when = _num(st.root(target["ev"]), EV_RE) if target else n_ev
            if st.was_shown_before(w, when):
                errs.append(f"missed: {w} WAS suggested by the router — review/outcome it instead")
            if target is not None and _text_key(target["what"]) != _text_key(w):
                errs.append(f"missed: a correction must keep the same test ({target['what']!r}); withdraw and log a new entry instead")
            if w.startswith("text:") and w != _norm_text_id(w):
                errs.append("missed: text: id must be whitespace-normalised")
            if writing and ID_RE.match(w) and w not in catalog_ids():
                errs.append(f"missed: {w} is not in the catalog (use text:<description>)")
            if st.mkeys.get((_text_key(w), ev["evidence"]), corr) != corr:
                errs.append("missed: identical (what, evidence) already logged")
            if writing and w.startswith("text:") and not ev.get("override"):
                hit = sorted(_route_ids(ev["evidence"]) & st.shown_before(when or 10**9))
                if hit:
                    errs.append(f"missed: the evidence routes to already-suggested {hit} — review those, or pass --override \"why this is a separate test\"")
        res, fr = ev.get("result"), ev.get("finding_ref")
        if (res == "finding") != (fr is not None):
            errs.append(f"{t}: --finding is required for, and only for, result 'finding'")
        if res == "finding" and fr is not None:
            owner = st.live_refs().get(fr)
            if owner is not None and owner != corr:
                errs.append(f"{t}: finding {fr} is already attributed to {owner} — one finding counts once")
            if writing and eng is not None and not os.path.exists(os.path.join(eng, fr)):
                errs.append(f"{t}: {fr} does not exist under the engagement — create the finding record first")

    elif t == "time":
        corr = ev.get("corrects")
        if corr and (corr not in st.entries["time"] or corr in st.dead):
            errs.append(f"time: --corrects {corr} must name an earlier live time entry")
        if ev["scope"] != "session" and ev["scope"] not in st.shown_at:
            errs.append("time: --scope must be 'session' or a suggested id")
    elif t == "withdraw":
        corr = ev["corrects"]
        if corr not in st.by_ev or st.by_ev[corr]["type"] not in ("outcome", "missed", "time") or corr in st.dead:
            errs.append(f"withdraw: {corr} must name a live outcome, missed or time entry")
    return errs


def _route_ids(line):
    try:
        R = _load("bb_route_wd", "route.py")
        return {r["id"] for r in R.route(line + "\n", {})["recommendations"]}
    except Exception:
        return set()


def build(parsed):
    """One pass: (state, errors)."""
    st, errs, prev_b = State(), [], None
    if not parsed:
        return st, ["ledger is empty"]
    first = parsed[0][2]
    if isinstance(first, dict) and first.get("schema") not in (SCHEMA, None):
        return st, [f"ledger written by schema {first.get('schema')!r}; this tool reads {SCHEMA} — use the matching tool version (no migration exists yet)"]
    for line_no, b, obj, err in parsed:
        if err:
            errs.append(f"line {line_no}: " + ("torn last line (run `repair`)" if err == "torn" else err))
            prev_b = b
            continue
        expect = _sha(prev_b) if prev_b is not None else "0" * 64
        prev_b = b
        if not isinstance(obj, dict):
            errs.append(f"line {line_no}: not a JSON object")
            continue
        if obj.get("schema") != SCHEMA:
            errs.append(f"line {line_no}: schema {obj.get('schema')!r} != {SCHEMA}")
        if _num(obj.get("ev"), EV_RE) != len(st.events) + 1:
            errs.append(f"line {line_no}: event id {obj.get('ev')!r} out of sequence (expected E{len(st.events) + 1})")
        if obj.get("prev_sha256") != expect:
            errs.append(f"line {line_no}: hash chain broken (an earlier line was edited, removed or inserted)")
        try:
            e = validate_event(obj, st)
        except Exception as x:
            e = [f"malformed event ({type(x).__name__})"]
        if e:
            errs += [f"line {line_no} ({obj.get('ev', '?')!r}): {m}" for m in e]
            continue
        st.apply(obj)
    if st.init is None and not errs:
        errs.append("ledger has no init event")
    return st, errs


def head(parsed):
    return (_sha(parsed[-1][1]) if parsed else "0" * 64), len(parsed)


# ----------------------------------------------------------------------------- writes
def append(engagement, ev_type, fields):
    eng, _ = _hm(engagement, create=(ev_type == "init"))
    path = ledger_path(engagement, must_exist=(ev_type != "init"), create=(ev_type == "init"))
    with Locked(path) as lk:
        ledger_path(engagement, must_exist=(ev_type != "init"))
        parsed = parse(path, lk.read())
        if parsed:
            st, errs = build(parsed)
            if errs:
                raise Reject("ledger is invalid — fix it (or `repair` a torn tail) before appending:\n  - " + "\n  - ".join(errs[:10]))
        elif ev_type != "init":
            raise Reject("ledger is empty — run init")
        else:
            st = State()
        fields = {k: v for k, v in fields.items() if v is not None}
        if "corrects" in fields:
            n = _num(fields["corrects"], re.compile(r'E0*([1-9][0-9]*)\Z'))
            fields["corrects"] = f"E{n}" if n else fields["corrects"]
        if "finding_ref" in fields:
            fields["finding_ref"] = canonical_ref(eng, fields["finding_ref"])
        if "what" in fields:
            fields["what"] = _norm_text_id(fields["what"])
        if ev_type == "run":
            fields["run"] = f"R{len(st.runs) + 1}"
        if ev_type in ("review", "outcome") and "run" not in fields:
            cid = fields.get("id")
            if ev_type == "review":
                runs = st.shown_at.get(cid, [])
            else:
                runs = st.used_reviewed.get(cid, [])
            if runs:
                fields["run"] = f"R{runs[-1]}"
            elif ev_type == "review":
                raise Reject(f"rejected, nothing written: {cid!r} was not suggested in any router run — log it with `missed` instead")
            else:
                raise Reject(f"rejected, nothing written: {cid!r} has no 'used' review — review it as used first")
        if ev_type == "outcome" and "corrects" in fields and "minutes" not in fields:
            pass                                              # inherited at scoring time
        now = datetime.datetime.now(datetime.timezone.utc).replace(microsecond=0)
        if st.last_ts and now < st.last_ts:
            now = st.last_ts
        ev = {"schema": SCHEMA, "ev": f"E{len(st.events) + 1}", "type": ev_type, "ts": now.isoformat(),
              "prev_sha256": _sha(parsed[-1][1]) if parsed else "0" * 64, **fields}
        errs = validate_event(ev, st, writing=True, eng=eng)
        if errs:
            raise Reject("rejected, nothing written:\n  - " + "\n  - ".join(errs))
        data = (json.dumps(ev, sort_keys=True, ensure_ascii=False) + "\n").encode("utf-8")
        fd = _open_safe(path, os.O_WRONLY | os.O_APPEND, dir_fd=lk.dfd)
        try:
            os.write(fd, data)
            os.fsync(fd)
        finally:
            os.close(fd)
        return ev


def repair(engagement):
    path = ledger_path(engagement, must_exist=True)
    with Locked(path) as lk:
        ledger_path(engagement, must_exist=True)
        raw = lk.read()
        stripped = raw.rstrip(b"\n \t\r")
        if raw.endswith(b"\n") and raw[:len(stripped) + 1] == stripped + b"\n" and len(raw) > len(stripped) + 1:
            cut, tail = len(stripped) + 1, raw[len(stripped) + 1:]          # trailing blank lines only
        elif not raw or raw.endswith(b"\n"):
            return "nothing to repair (ledger ends with a complete line)"
        else:
            cut = raw.rfind(b"\n") + 1
            tail = raw[cut:]
        fd = _open_safe(path + ".torn", os.O_WRONLY | os.O_APPEND, dir_fd=lk.dfd)
        try:
            os.write(fd, tail + b"\n")
        finally:
            os.close(fd)
        fd = _open_safe(path, os.O_WRONLY, dir_fd=lk.dfd)
        try:
            os.ftruncate(fd, cut)
            os.fsync(fd)
        finally:
            os.close(fd)
        return f"moved a torn {len(raw) - cut}-byte tail to {path}.torn"


# ----------------------------------------------------------------------------- scorecard
def _minutes(e, st):
    seen = set()
    while e is not None and e["ev"] not in seen:
        seen.add(e["ev"])
        if e.get("minutes") is not None:
            return e["minutes"]
        e = st.by_ev.get(e.get("corrects")) if e.get("corrects") else None
    return 0


def score(st):
    outs, missed, times = st.live("outcome"), st.live("missed"), st.live("time")
    outs_by_id = {}
    for o in outs.values():
        outs_by_id.setdefault(o["id"], []).append(o)
    shown = sorted(st.shown_at)
    decision = {i: rv["decision"] for i, rv in st.latest_review.items()}
    rereviewed = sorted(i for i in outs_by_id if decision.get(i) != "used")
    for i in outs_by_id:
        decision[i] = "used"
    used = sorted(i for i, d in decision.items() if d == "used")
    rejected = sorted(i for i, d in decision.items() if d == "rejected")
    deferred = sorted(i for i, d in decision.items() if d == "deferred")
    res = {k: sorted({o["id"] for o in outs.values() if o["result"] == k}) for k in RESULTS}
    first_form = {}
    for m in sorted(missed.values(), key=lambda e: _num(e["ev"], EV_RE)):
        first_form.setdefault(_text_key(m["what"]), m["what"])
    missed_tests = sorted(first_form.values())
    later_suggested = sorted(w for w in missed_tests if w in st.shown_at)
    union_tests_keys = {_text_key(i) for i in used} | set(first_form)
    router_refs = sorted({(o["id"], o["finding_ref"]) for o in outs.values() if o["result"] == "finding"}, key=lambda x: (x[1], x[0]))
    missed_refs = sorted({(m["what"], m["finding_ref"]) for m in missed.values() if m.get("result") == "finding"}, key=lambda x: (x[1], x[0]))
    live_refs = {f for _, f in router_refs} | {f for _, f in missed_refs}
    dead = {}
    for kind in ("outcome", "missed"):
        for k, e in st.entries[kind].items():
            if k in st.dead and e.get("result") == "finding" and e["finding_ref"] not in live_refs:
                dead.setdefault(e["finding_ref"], e.get("id") or e.get("what"))
    dead_refs = sorted(((w, f) for f, w in dead.items()), key=lambda x: (x[1], x[0]))
    tested = [i for i in used if i in outs_by_id]
    with_finding = sorted({o["id"] for o in outs.values() if o["result"] == "finding"})
    saved = [t["minutes_saved"] for t in times.values()]
    union_tests = union_tests_keys
    ratio = lambda a, b: round(a / b, 3) if b else None
    return {
        "runs": len(st.runs), "router_versions": len({json.dumps(r["router"], sort_keys=True) for r in st.runs}),
        "shown": len(shown), "unreviewed": sorted(set(shown) - set(decision)), "reshown": _reshown(st, used),
        "used": used, "rejected": rejected, "deferred": deferred, "used_then_rereviewed": rereviewed,
        "rejected_by_reason": {r: sorted(i for i in rejected if st.latest_review[i].get("reason") == r)
                               for r in REJECT_REASONS if any(st.latest_review[i].get("reason") == r for i in rejected)},
        "outcomes": res, "outcome_entries": len(outs), "used_without_outcome": sorted(set(used) - set(outs_by_id)),
        "missed_tests": missed_tests, "missed_later_suggested": later_suggested, "missed_entries": len(missed),
        "findings_from_router": [{"id": i, "finding_ref": f} for i, f in router_refs],
        "findings_from_missed": [{"what": w, "finding_ref": f} for w, f in missed_refs],
        "findings_retracted": [{"entry": w, "finding_ref": f} for w, f in dead_refs],
        "minutes_on_router_leads": sum(_minutes(o, st) for o in outs.values()),
        "minutes_on_missed_tests": sum(_minutes(m, st) for m in missed.values()),
        "minutes_saved_estimate": {"total": sum(saved), "entries": len(saved), "median": float(statistics.median(saved)) if saved else None},
        "corrections": {"corrected_or_withdrawn": len(st.dead & set().union(*[set(st.entries[k]) for k in st.entries])),
                        "reviews_superseded": len(st.reviews) - len(st.latest_review)},
        "rates": {
            "acceptance = used ids / (used + rejected ids)": ratio(len(used), len(used) + len(rejected)),
            "yield = used ids with a live finding / used ids with >=1 outcome": ratio(len(with_finding), len(tested)),
            "findings per tested id = distinct router finding refs / used ids with >=1 outcome": ratio(len({f for _, f in router_refs}), len(tested)),
            "false-lead rate = false-lead ids / used ids with >=1 outcome": ratio(len(res["false-lead"]), len(tested)),
            "miss share = distinct missed tests / (used ids ∪ missed tests)": ratio(len(missed_tests), len(union_tests)),
            "router share of findings = router finding refs / all live finding refs": ratio(len({f for _, f in router_refs}), len(live_refs)),
        },
    }


def _cell(x):
    s = "".join(c if unicodedata.category(c) not in ("Cc", "Cf") else " " for c in str(x))
    return s.replace("|", "\\|")


def render(name, s, hd):
    lst = lambda xs: _cell(", ".join(xs)) if xs else "—"
    print(f"## Router scorecard — {_cell(name)}")
    print(f"\n{s['runs']} router run(s), {s['router_versions']} router version(s)"
          + ("  ⚠ suggestions came from different router versions" if s["router_versions"] > 1 else ""))
    print(f"\nLedger anchor — record this outside the ledger: head sha256 {hd[0]} · {hd[1]} line(s)")
    print("\n| Measure | Count | Ids |\n|---|---|---|")
    ub = sorted(set(s["outcomes"]["unreached"]) | set(s["outcomes"]["blocked"]))
    rows = [
        ("Suggestions shown (unique ids)", s["shown"], ""),
        ("**Needs a decision** — new + re-shown (passive mode requires 0)", len(s["unreviewed"]) + len(s["reshown"]), lst(s["unreviewed"] + [f"{i} (re-shown)" for i, _ in s["reshown"]])),
        ("Used (tested)", len(s["used"]), lst(s["used"])),
        ("— of which re-reviewed on a later re-suggestion", len(s["used_then_rereviewed"]), lst(s["used_then_rereviewed"])),
        ("Rejected", len(s["rejected"]), _cell("; ".join(f"{r}: {', '.join(v)}" for r, v in s["rejected_by_reason"].items())) or "—"),
        ("Deferred (still open)", len(s["deferred"]), lst(s["deferred"])),
        ("Findings from router suggestions (distinct refs)", len({f['finding_ref'] for f in s["findings_from_router"]}), lst([f"{f['id']} → {f['finding_ref']}" for f in s["findings_from_router"]])),
        ("False leads (trigger misfired)", len(s["outcomes"]["false-lead"]), lst(s["outcomes"]["false-lead"])),
        ("Refuted (valid lead, not vulnerable)", len(s["outcomes"]["refuted"]), lst(s["outcomes"]["refuted"])),
        ("Unreached / blocked", len(ub), lst(ub)),
        ("Used, no outcome logged yet", len(s["used_without_outcome"]), lst(s["used_without_outcome"])),
        ("**Missed tests** (router had not suggested them when logged)", len(s["missed_tests"]), lst(s["missed_tests"])),
        ("— of which the router suggested later", len(s["missed_later_suggested"]), lst(s["missed_later_suggested"])),
        ("Findings from missed tests (distinct refs)", len(s["findings_from_missed"]), lst([f"{f['what']} → {f['finding_ref']}" for f in s["findings_from_missed"]])),
        ("Findings retracted by a correction", len(s["findings_retracted"]), lst([f"{f['entry']} → {f['finding_ref']}" for f in s["findings_retracted"]])),
        ("Minutes on router leads / on missed tests", f"{s['minutes_on_router_leads']} / {s['minutes_on_missed_tests']}", ""),
        ("Time saved (operator estimate, minutes)", s["minutes_saved_estimate"]["total"], f"{s['minutes_saved_estimate']['entries']} estimate(s), median {s['minutes_saved_estimate']['median']}"),
    ]
    for m, c, ids in rows:
        print(f"| {m} | {c} | {ids} |")
    print("\n| Rate | Value |\n|---|---|")
    for k, v in s["rates"].items():
        print(f"| {k} | {'—' if v is None else v} |")
    c = s["corrections"]
    if any(c.values()):
        print(f"\n> corrections: {c['corrected_or_withdrawn']} entr(y/ies) corrected or withdrawn; {c['reviews_superseded']} review(s) superseded by a later review")


def aggregate(scores):
    agg = {"engagements": len(scores), "runs": sum(s["runs"] for s in scores.values()), "shown": sum(s["shown"] for s in scores.values())}
    for k in ("unreviewed", "reshown", "used", "rejected", "deferred", "used_without_outcome", "missed_tests",
              "findings_from_router", "findings_from_missed", "findings_retracted"):
        agg[k] = sum(len(s[k]) for s in scores.values())
    for r in RESULTS:
        agg["outcome_" + r] = sum(len(s["outcomes"][r]) for s in scores.values())
    agg["minutes_saved_estimate_total"] = sum(s["minutes_saved_estimate"]["total"] for s in scores.values())
    return agg


def _reshown(st, used):
    reshown = []
    for i, rv in sorted(st.latest_review.items()):
        if i in used or rv["decision"] == "deferred":
            continue
        rn = _num(rv["run"], RUN_RE)
        later = [n for n in st.shown_at[i] if n > rn]
        if not later:
            continue
        old = next(r for r in st.runs[rn - 1]["recs"] if r["id"] == i)
        new = next(r for r in st.runs[later[-1] - 1]["recs"] if r["id"] == i)
        if rv.get("reason") == "precondition-false" or (old["status"], old["band"], old["observation"]) != (new["status"], new["band"], new["observation"]):
            reshown.append([i, f"re-shown in R{later[-1]} as {new['status']}/{new['band']}/{new['observation']} after '{rv['decision']}' in R{rn}"])
    return reshown


def pending(st):
    s = score(st)
    return s, s["reshown"]


# ----------------------------------------------------------------------------- CLI
def main(argv=None):
    ap = argparse.ArgumentParser(description="engagement router scorecard (append-only, hash-chained ledger)")
    sub = ap.add_subparsers(dest="cmd", required=True)

    def p(name):
        sp = sub.add_parser(name)
        sp.add_argument("--engagement", required=True, nargs="+" if name == "report" else None)
        return sp
    p("init")
    sp = p("run"); sp.add_argument("--surface", required=True); sp.add_argument("--context")
    p("pending")
    sp = p("review"); sp.add_argument("--id", required=True); sp.add_argument("--decision", required=True, choices=DECISIONS)
    sp.add_argument("--reason", choices=REJECT_REASONS); sp.add_argument("--note"); sp.add_argument("--run")
    sp = p("outcome"); sp.add_argument("--id", required=True); sp.add_argument("--result", required=True, choices=RESULTS)
    sp.add_argument("--finding"); sp.add_argument("--minutes", type=int); sp.add_argument("--target"); sp.add_argument("--corrects"); sp.add_argument("--note"); sp.add_argument("--run")
    sp = p("missed"); sp.add_argument("--what", required=True); sp.add_argument("--evidence", required=True)
    sp.add_argument("--result", choices=RESULTS); sp.add_argument("--finding"); sp.add_argument("--minutes", type=int)
    sp.add_argument("--corrects"); sp.add_argument("--override"); sp.add_argument("--note")
    sp = p("time"); sp.add_argument("--minutes-saved", type=int, required=True); sp.add_argument("--basis", required=True)
    sp.add_argument("--scope", default="session"); sp.add_argument("--corrects")
    sp = p("withdraw"); sp.add_argument("--corrects", required=True); sp.add_argument("--note", required=True)
    sp = p("note"); sp.add_argument("--text", required=True)
    sp = p("report"); sp.add_argument("--json", action="store_true")
    sp = p("validate"); sp.add_argument("--expect-head"); sp.add_argument("--expect-count", type=int)
    p("repair")
    a = ap.parse_args(argv)
    try:
        return _dispatch(a)
    except Reject as e:
        sys.exit(str(e))
    except (OSError, ValueError) as e:
        sys.exit(f"error: {type(e).__name__}: {e}")


def _load_ledger(eng):
    path = ledger_path(eng, must_exist=True)
    parsed = parse(path)
    st, errs = build(parsed)
    return path, parsed, st, errs


def _dispatch(a):
    if a.cmd == "report":
        scores, heads, seen = {}, {}, {}
        for eng in a.engagement:
            _, parsed, st, errs = _load_ledger(eng)
            if errs:
                raise Reject(f"{eng}: ledger invalid — run validate:\n  - " + "\n  - ".join(errs[:20]))
            name = st.init["engagement"]
            if name in seen:
                raise Reject(f"two engagements are both named {name!r} ({seen[name]} and {os.path.realpath(eng)})")
            seen[name] = os.path.realpath(eng)
            scores[name], heads[name] = score(st), head(parsed)
        if a.json:
            print(json.dumps({"schema": SCHEMA, "engagements": scores,
                              "ledger_anchors": {k: {"head_sha256": v[0], "lines": v[1]} for k, v in heads.items()},
                              "aggregate": aggregate(scores)}, indent=1, sort_keys=True, ensure_ascii=True))
        else:
            for name in sorted(scores):
                render(name, scores[name], heads[name])
            if len(scores) > 1:
                print("\n## Across engagements\n\n| Measure | Value |\n|---|---|")
                for k, v in aggregate(scores).items():
                    print(f"| {k} | {v} |")
        return
    if a.cmd == "init":
        ev = append(a.engagement, "init", {"engagement": os.path.basename(os.path.realpath(a.engagement))})
        print(f"{ev['ev']} init written"); return
    if a.cmd == "validate":
        path, parsed, st, errs = _load_ledger(a.engagement)
        hd = head(parsed)
        if (a.expect_head is None) != (a.expect_count is None):
            raise Reject("--expect-head and --expect-count go together (they are one anchor)")
        if a.expect_head is not None:
            if a.expect_count < 1:
                raise Reject("--expect-count must be >= 1")
            if hd[1] < a.expect_count:
                errs.append(f"{hd[1]} line(s) < anchored {a.expect_count} (ledger truncated since the anchor)")
            elif _sha(parsed[a.expect_count - 1][1]) != a.expect_head:
                errs.append(f"line {a.expect_count} no longer hashes to the anchor (ledger rewritten since the anchor)")
        if st.last_ts and st.last_ts > datetime.datetime.now(datetime.timezone.utc) + datetime.timedelta(minutes=5):
            print(f"warning: the last event is dated {st.last_ts.isoformat()} (in the future — clock skew?); appends reuse that time until the clock passes it")
        print(f"{path}: {hd[1]} line(s), head sha256 {hd[0]} — " + ("valid" if not errs else f"{len(errs)} error(s)"))
        for e in errs:
            print("  -", e)
        sys.exit(1 if errs else 0)
    if a.cmd == "repair":
        print(repair(a.engagement)); return
    if a.cmd == "pending":
        _, _, st, errs = _load_ledger(a.engagement)
        if errs:
            raise Reject("ledger invalid — run validate")
        s, reshown = pending(st)
        print(f"{len(s['unreviewed'])} new, {len(s['deferred'])} deferred, {len(reshown)} re-shown needing a fresh look:")
        for i in s["unreviewed"]:
            print(f"  NEW       {i}")
        for i in s["deferred"]:
            print(f"  DEFERRED  {i}")
        for i, why in reshown:
            print(f"  RE-SHOWN  {i}  ({why})")
        if s["used_without_outcome"]:
            print(f"{len(s['used_without_outcome'])} used without an outcome: {', '.join(s['used_without_outcome'])}")
        return
    if a.cmd == "run":
        eng = os.path.realpath(a.engagement)
        R = _load("bb_route", "route.py")
        text = open(a.surface, encoding="utf-8").read()
        ctx = json.load(open(a.context, encoding="utf-8")) if a.context else {}
        if not isinstance(ctx, dict):
            raise Reject("--context must contain a JSON object")
        out = R.route(text, ctx)
        recs = [{k: r[k] for k in ("id", "rank", "confidence", "band", "status", "observation")} for r in out["recommendations"]]
        sp = os.path.realpath(a.surface)
        surface = os.path.relpath(sp, eng) if os.path.commonpath([sp, eng]) == eng else sp
        ev = append(a.engagement, "run", {"surface": surface, "surface_sha256": out["input"]["surface_sha256"], "context": ctx,
                                          "router": {"route_sha256": _sha(open(os.path.join(HERE, "route.py"), "rb").read()),
                                                     "rules_sha256": out["input"]["rules_sha256"], "catalog_sha256": out["input"]["catalog_sha256"]},
                                          "recs": recs, "rejected_count": len(out["rejected"])})
        print(f"{ev['run']}: {len(recs)} suggestion(s) logged for review ({len(out['rejected'])} candidates rejected by the router)")
        for r in recs:
            print(f"  {r['rank']:3}. [{r['status']}] {r['id']}  {r['band']} {r['confidence']:.2f} {r['observation']}")
        return
    f = {k: getattr(a, k) for k in ("id", "run", "decision", "reason", "note", "result", "minutes", "target", "corrects",
                                     "what", "evidence", "override", "basis", "scope", "text") if hasattr(a, k)}
    if a.cmd == "outcome" or a.cmd == "missed":
        f["finding_ref"] = a.finding
    if a.cmd == "time":
        f["minutes_saved"] = a.minutes_saved
    ev = append(a.engagement, a.cmd, f)
    print(f"{ev['ev']} {ev['type']} written" + (f" ({ev['run']})" if "run" in ev else ""))


if __name__ == "__main__":
    main()
