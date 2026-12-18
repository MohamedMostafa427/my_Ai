#!/usr/bin/env python3
r"""Controlled-identity / disposable-mailbox client (methodology/CONTROLLED-IDENTITY.md).

Gives the operator (and the browser-operator sub-agent) its OWN throwaway email
addresses on mail.tm so it can self-provision CONTROLLED test accounts — attacker
(A) + victim (B), or more — and drive register / verify / forgot-password /
email-change flows end to end without a human hand-feeding addresses or forwarding
links.

FLOOR (SYSTEM-PROMPT.md §1): this tool talks ONLY to the mailbox provider, never the
target — every request is MAILTM_BASE + a fixed /path, and MAILTM_BASE defaults to
https://api.mail.tm (an explicit override is honored but warns loudly on stderr, so a
repoint is never silent). It is Claude's own infrastructure. The mailboxes are
CONTROLLED accounts (rule 2); you receive only the mail the target sends to YOUR OWN
addresses — never a real user's address or inbox. Tiers on the target side:
establishing a controlled SESSION (register / verify / login, on your own new account)
is bounded setup; every reset / email-change / token FUNCTION-TEST you then run is
active testing and obeys the target's authorization — operator-fires for a third-party
program, go-wide only on a target you own. A reset-trigger or email-change is itself a
state-changing submission: the autonomy is in reading your mailbox, not in firing the
request that fills it. Secrets seen in received mail are evidence — report, never reuse
to authenticate (rule 3).

HYGIENE: the identity store holds throwaway-mailbox credentials + session tokens, so it
must never be committed. A dot-prefixed name does NOT hide it from git; the repo ships a
.gitignore for the default store name, but the safe move is to set MAILTM_STORE to the
(git-ignored) engagement dir. mail.tm is a public service — never register anything you
actually care about, never put target/user-identifying text in an address (--local is
charset-validated as a cheap backstop), and delete mailboxes when done.

Pure stdlib (urllib); `python3 -I` safe; no network in --selftest.
Rate: mail.tm documents 8 req/s (429 otherwise) — this client self-throttles and
backs off on 429.

Usage:
  python3 tools/mailtm.py domains
  python3 tools/mailtm.py new --label A-attacker        # provision a controlled mailbox+creds
  python3 tools/mailtm.py new --label B-victim
  python3 tools/mailtm.py list
  python3 tools/mailtm.py inbox --label A-attacker
  python3 tools/mailtm.py wait  --label A-attacker --subject '(?i)verify|confirm' \
          --extract 'https?://[^\s"]*(confirm|verify|activat)[^\s"]*' --timeout 120
  python3 tools/mailtm.py read  --label A-attacker --id <MSGID> --links
  python3 tools/mailtm.py rm    --label A-attacker
  python3 tools/mailtm.py --selftest
"""
import argparse
import json
import os
import re
import secrets
import sys
import time
import urllib.error
import urllib.request
from datetime import datetime, timezone
from html import unescape as _unescape
from urllib.parse import urlparse

BASE = os.environ.get("MAILTM_BASE", "https://api.mail.tm")  # host not printed in docs; this is the known endpoint
STORE = os.environ.get("MAILTM_STORE", ".mailtm-identities.json")
UA = "bb-system-mailtm/1.0 (controlled-mailbox client; talks only to the mailbox provider)"
MIN_GAP = 0.2          # self-throttle under mail.tm's 8 req/s
_URL_RE = re.compile(r"""https?://[^\s"'<>)\]}]+""")
_last_req = [0.0]


# ------------------------------------------------------------------ transport
def _throttle():
    dt = time.monotonic() - _last_req[0]
    if dt < MIN_GAP:
        time.sleep(MIN_GAP - dt)
    _last_req[0] = time.monotonic()


def _loads(raw):
    try:
        return json.loads(raw) if raw.strip() else None
    except ValueError:
        return {"raw": raw}


def _req(method, path, token=None, body=None, _retries=3):
    """One JSON request to the mailbox provider (BASE + a fixed /path). Returns (status, parsed|None)."""
    url = BASE + path                                    # BASE-pinned: never a response-supplied URL
    data = json.dumps(body).encode() if body is not None else None
    headers = {"Accept": "application/json", "User-Agent": UA}
    if body is not None:
        headers["Content-Type"] = "application/json"
    if token:
        headers["Authorization"] = "Bearer " + token
    req = urllib.request.Request(url, data=data, headers=headers, method=method)
    _throttle()
    try:
        with urllib.request.urlopen(req, timeout=30) as r:  # noqa: S310 (BASE-pinned https host)
            return r.status, _loads(r.read().decode("utf-8", "replace"))
    except urllib.error.HTTPError as e:                  # HTTPError is a URLError subclass — catch it first
        if e.code == 429 and _retries > 0:          # over 8 req/s — back off and retry
            time.sleep(1.5)
            return _req(method, path, token, body, _retries - 1)
        return e.code, _loads(e.read().decode("utf-8", "replace") if e.fp else "")
    except (urllib.error.URLError, TimeoutError) as e:   # DNS / reset / timeout — transient, retry then give up
        if _retries > 0:
            time.sleep(1.0)
            return _req(method, path, token, body, _retries - 1)
        raise SystemExit(f"network error talking to {urlparse(BASE).hostname}: {e}")


def _members(obj):
    """Unwrap a Hydra list response (mail.tm wraps collections in hydra:member)."""
    if isinstance(obj, dict):
        return obj.get("hydra:member", [])
    return obj or []


# ------------------------------------------------------------------ store
def load_store(path):
    if not os.path.exists(path):
        return []
    with open(path, encoding="utf-8") as f:
        return json.load(f)


def save_store(path, rows):
    tmp = path + ".tmp"
    # create 0600 up front — the file holds mailbox creds + bearer tokens, never group/world-readable,
    # not even transiently. os.replace preserves the mode, so there is no post-hoc chmod window.
    fd = os.open(tmp, os.O_WRONLY | os.O_CREAT | os.O_TRUNC, 0o600)
    with os.fdopen(fd, "w", encoding="utf-8") as f:
        json.dump(rows, f, indent=2)
    os.replace(tmp, path)


def find(rows, label=None, address=None):
    for r in rows:
        if (label and r.get("label") == label) or (address and r.get("address") == address):
            return r
    return None


# ------------------------------------------------------------------ parsing (selftestable, offline)
def html_to_text(html):
    """mail.tm returns `html` as an ARRAY of strings; join, strip tags, unescape entities."""
    if isinstance(html, list):
        html = "\n".join(html)
    html = html or ""
    html = re.sub(r"(?is)<(script|style).*?</\1>", " ", html)
    return _unescape(re.sub(r"(?s)<[^>]+>", " ", html))


def extract_links(msg, pattern=None):
    """All URLs in a message's text+html, optionally filtered by `pattern` (regex).

    Search the RAW html (joined), not the tag-stripped body — the useful links
    (confirm/reset) live in href/src attributes that tag-stripping would delete.
    """
    html = msg.get("html")
    if isinstance(html, list):
        html = "\n".join(html)
    # unescape HTML entities first: a valid-HTML href encodes & as &amp;, so firing
    # token=A&amp;uid=5 as-is would split the query wrong and silently lose a param.
    blob = _unescape((msg.get("text") or "") + "\n" + (html or ""))
    urls = []
    seen = set()
    for u in _URL_RE.findall(blob):
        u = u.rstrip(".,);]'\"")
        if u not in seen:
            seen.add(u)
            urls.append(u)
    if pattern:
        rx = re.compile(pattern)
        urls = [u for u in urls if rx.search(u)]
    return urls


def message_matches(m, subject=None, sender=None, any_re=None):
    """Does a message-list item match the given regexes? (subject / from.address / any field)"""
    subj = m.get("subject") or ""
    frm = ((m.get("from") or {}).get("address") or "") + " " + ((m.get("from") or {}).get("name") or "")
    intro = m.get("intro") or ""
    if subject and not re.search(subject, subj):
        return False
    if sender and not re.search(sender, frm):
        return False
    if any_re and not re.search(any_re, subj + " " + frm + " " + intro):
        return False
    return True


def _now():
    return datetime.now(timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ")


# ------------------------------------------------------------------ provider ops
def pick_domain():
    st, obj = _req("GET", "/domains")
    doms = [d for d in _members(obj) if d.get("isActive") and not d.get("isPrivate")]
    if not doms:
        raise SystemExit(f"no active public mail.tm domain (status {st})")
    return doms[0]["domain"]


def provision(rows, path, label, password=None, local=None):
    if find(rows, label=label):
        raise SystemExit(f"label {label!r} already in store — pick another or `rm` it first")
    if local is not None and not re.fullmatch(r"[a-z0-9]{3,40}", local):
        raise SystemExit("--local must be opaque lowercase alnum (3-40 chars) so no target/user "
                         "identity reaches the external provider. Omit it to auto-generate.")
    domain = pick_domain()
    local = local or ("bb" + secrets.token_hex(6))        # opaque, no target/user identity
    password = password or (secrets.token_urlsafe(18))
    address = f"{local}@{domain}"
    st, obj = _req("POST", "/accounts", body={"address": address, "password": password})
    if st not in (200, 201, 204):                         # 2xx = created (mail.tm returns 201 + body)
        raise SystemExit(f"account create failed ({st}): {obj}")
    acct_id = (obj or {}).get("id")
    tok = fetch_token(address, password)
    if not acct_id:                                       # empty-body success — recover the id (rm needs it)
        _, me = _req("GET", "/me", token=tok)
        acct_id = (me or {}).get("id")
    rows.append({"label": label, "address": address, "password": password,
                 "account_id": acct_id, "token": tok, "created_at": _now()})
    save_store(path, rows)
    return address


def fetch_token(address, password):
    st, obj = _req("POST", "/token", body={"address": address, "password": password})
    if st not in (200, 201) or not obj or "token" not in obj:
        raise SystemExit(f"token fetch failed ({st}): {obj}")
    return obj["token"]


def authed_token(rows, path, row):
    """Return a working bearer token for a stored identity, refreshing on 401."""
    tok = row.get("token")
    if tok:
        st, _ = _req("GET", "/me", token=tok)
        if st == 200:
            return tok
    tok = fetch_token(row["address"], row["password"])
    row["token"] = tok
    save_store(path, rows)
    return tok


def list_messages(token, page=1):
    st, obj = _req("GET", f"/messages?page={page}", token=token)
    if st != 200:
        raise SystemExit(f"inbox fetch failed ({st})")
    return _members(obj)


def get_message(token, mid):
    st, obj = _req("GET", f"/messages/{mid}", token=token)
    if st != 200 or not obj:
        raise SystemExit(f"message fetch failed ({st})")
    return obj


# ------------------------------------------------------------------ CLI
def _resolve(rows, args):
    row = find(rows, label=getattr(args, "label", None), address=getattr(args, "address", None))
    if not row:
        raise SystemExit("no stored identity for that --label/--address (see `list`)")
    return row


def cmd_domains(args, rows, path):
    st, obj = _req("GET", "/domains")
    for d in _members(obj):
        print(f"{'*' if d.get('isActive') else ' '} {d.get('domain')}")


def cmd_new(args, rows, path):
    addr = provision(rows, path, args.label, password=args.password, local=args.local)
    print(addr)


def cmd_list(args, rows, path):
    for r in rows:
        print(f"{r.get('label',''):16} {r.get('address',''):40} id={r.get('account_id','?')} "
              f"created={r.get('created_at','?')} token={'set' if r.get('token') else '-'}")


def cmd_token(args, rows, path):
    row = _resolve(rows, args)
    print(authed_token(rows, path, row))


def cmd_inbox(args, rows, path):
    row = _resolve(rows, args)
    tok = authed_token(rows, path, row)
    msgs = list_messages(tok, page=args.page)
    if args.json:
        print(json.dumps(msgs, indent=2))
        return
    for m in msgs:
        flag = " " if m.get("seen") else "N"
        print(f"[{flag}] {m.get('id')}  {((m.get('from') or {}).get('address') or '?'):32}  {m.get('subject','')}")


def cmd_read(args, rows, path):
    row = _resolve(rows, args)
    tok = authed_token(rows, path, row)
    m = get_message(tok, args.id)
    print(f"From:    {(m.get('from') or {}).get('address')}")
    print(f"Subject: {m.get('subject')}")
    print(f"Date:    {m.get('createdAt')}")
    if args.links:
        for u in extract_links(m, args.extract):
            print("LINK " + u)
    else:
        print("\n" + (m.get("text") or html_to_text(m.get("html"))).strip())


def cmd_wait(args, rows, path):
    row = _resolve(rows, args)
    deadline = time.monotonic() + args.timeout
    while time.monotonic() < deadline:
        tok = authed_token(rows, path, row)      # re-mint if the bearer expired mid-wait
        for m in list_messages(tok):
            if message_matches(m, subject=args.subject, sender=getattr(args, "from"), any_re=args.match):
                full = get_message(tok, m["id"])
                if args.extract:
                    links = extract_links(full, args.extract)
                    if not links:
                        continue   # matched the envelope but not the link we need — keep waiting
                    print(links[0])
                    return
                print(f"MATCH {m['id']}  {m.get('subject','')}")
                print((full.get("text") or html_to_text(full.get("html"))).strip())
                return
        time.sleep(args.interval)
    raise SystemExit(f"timeout: no matching message in {args.timeout}s")


def cmd_rm(args, rows, path):
    row = _resolve(rows, args)
    tok = authed_token(rows, path, row)
    st, _ = _req("DELETE", f"/accounts/{row['account_id']}", token=tok)
    if st in (204, 404):                         # 404 = already gone — safe to forget
        rows[:] = [r for r in rows if r is not row]
        save_store(path, rows)
        print(f"deleted {row['address']} ({st})")
    else:                                        # keep the row so the operator can retry the delete
        print(f"delete NOT confirmed for {row['address']} (status {st}) — store entry kept; retry `rm`")


# ------------------------------------------------------------------ selftest (offline)
def selftest():
    ok = True

    def check(name, cond):
        nonlocal ok
        print(f"[{'ok ' if cond else 'FAIL'}] {name}")
        ok = ok and cond

    html = ["<p>Confirm: <a href=\"https://app.target.test/verify?token=abc123\">here</a></p>",
            "<style>a{color:red}</style>"]
    msg = {"text": "Reset at https://app.target.test/reset/TKN9 . Ignore if not you.",
           "html": html}
    links = extract_links(msg)
    check("extract finds text link", "https://app.target.test/reset/TKN9" in links)
    check("extract finds html link", "https://app.target.test/verify?token=abc123" in links)
    check("extract strips style/script", not any("color:red" in u for u in links))
    vonly = extract_links(msg, r"(verify|confirm)")
    check("extract filter (verify)", vonly == ["https://app.target.test/verify?token=abc123"])
    check("html_to_text joins array + keeps visible text", "here" in html_to_text(html) and "Confirm" in html_to_text(html))
    check("trailing-punct stripped", all(not u.endswith(".") for u in links))

    ent = {"text": "", "html": ["<a href=\"https://app.target.test/verify?token=A&amp;uid=5&amp;sig=x\">go</a>"]}
    elinks = extract_links(ent)
    check("entity &amp; decoded in link", "https://app.target.test/verify?token=A&uid=5&sig=x" in elinks)
    check("entity link not split/mangled", not any("amp;" in u for u in elinks))

    m = {"subject": "Verify your email", "from": {"address": "no-reply@target.test", "name": "Target"},
         "intro": "click to confirm"}
    check("match subject", message_matches(m, subject=r"(?i)verify"))
    check("match sender", message_matches(m, sender=r"no-reply@"))
    check("match any", message_matches(m, any_re=r"confirm"))
    check("no false match", not message_matches(m, subject=r"password reset"))

    check("hydra unwrap", _members({"hydra:member": [1, 2]}) == [1, 2])
    check("hydra unwrap plain", _members([3]) == [3])
    check("local-part opaque", re.fullmatch(r"bb[0-9a-f]{12}", "bb" + secrets.token_hex(6)) is not None)

    print("OK" if ok else "FAILURES")
    return 0 if ok else 1


def build_parser():
    p = argparse.ArgumentParser(description="Controlled disposable-mailbox client (mail.tm). Talks only to the mailbox provider, never the target.")
    p.add_argument("--selftest", action="store_true", help="run offline self-tests and exit")
    p.add_argument("--store", default=STORE, help=f"identity store path (default {STORE}; holds creds — keep out of git)")
    sub = p.add_subparsers(dest="cmd")

    sub.add_parser("domains", help="list available mail.tm domains")

    pn = sub.add_parser("new", help="provision a new controlled mailbox + creds + session")
    pn.add_argument("--label", required=True, help="your name for it, e.g. A-attacker / B-victim")
    pn.add_argument("--password", help="override the generated password")
    pn.add_argument("--local", help="override the local-part; validated opaque lowercase alnum 3-40 (no target/user identity to the provider)")

    sub.add_parser("list", help="list stored identities (creds masked)")

    for name, helptext in (("token", "(re)fetch a session token"), ("rm", "delete the mailbox + store entry")):
        q = sub.add_parser(name, help=helptext)
        q.add_argument("--label")
        q.add_argument("--address")

    pi = sub.add_parser("inbox", help="list messages")
    pi.add_argument("--label"); pi.add_argument("--address")
    pi.add_argument("--page", type=int, default=1); pi.add_argument("--json", action="store_true")

    pr = sub.add_parser("read", help="read one message")
    pr.add_argument("--label"); pr.add_argument("--address")
    pr.add_argument("--id", required=True)
    pr.add_argument("--links", action="store_true", help="print extracted URLs instead of the body")
    pr.add_argument("--extract", help="regex to filter links (with --links)")

    pw = sub.add_parser("wait", help="poll until a matching message arrives, then print it / extract a link")
    pw.add_argument("--label"); pw.add_argument("--address")
    pw.add_argument("--subject", help="regex on subject"); pw.add_argument("--from", dest="from", help="regex on sender")
    pw.add_argument("--match", help="regex on subject+from+intro")
    pw.add_argument("--extract", help="print the first link matching this regex (e.g. the confirm/reset URL)")
    pw.add_argument("--timeout", type=int, default=120); pw.add_argument("--interval", type=int, default=3)
    return p


def _check_base():
    """Loud stderr warning if MAILTM_BASE was repointed off the default provider host."""
    u = urlparse(BASE)
    if u.scheme != "https" or u.hostname != "api.mail.tm":
        print(f"WARNING: MAILTM_BASE={BASE!r} is not the default https://api.mail.tm — every request "
              f"(incl. credentials + bearer token) goes there. It must be a mailbox provider you "
              f"control, NEVER the target.", file=sys.stderr)


def main(argv=None):
    args = build_parser().parse_args(argv)
    if args.selftest:
        return selftest()
    if not args.cmd:
        build_parser().print_help()
        return 2
    _check_base()
    rows = load_store(args.store)
    return {
        "domains": cmd_domains, "new": cmd_new, "list": cmd_list, "token": cmd_token,
        "inbox": cmd_inbox, "read": cmd_read, "wait": cmd_wait, "rm": cmd_rm,
    }[args.cmd](args, rows, args.store) or 0


if __name__ == "__main__":
    raise SystemExit(main())
