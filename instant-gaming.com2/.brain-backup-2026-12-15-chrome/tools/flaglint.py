#!/usr/bin/env python3
r"""flaglint - check a Markdown runbook's shell commands against the tools installed here.

Per ```bash fence it checks:
  - syntax (bash -n) and, if installed, shellcheck (noisy codes filtered out)
  - every tool's flags against that tool's own help output, subcommand-aware
    (naabu -nmap-cli '...' and rustscan -- ... are checked as nmap commands)
  - escaping artifacts: unquoted \n, double-escaped regex inside single quotes
    ('\\.'), and \" where a plain quote was meant
  - pipelines hidden in trailing comments (they never run when pasted)
  - unquoted <placeholders> (bash parses <x> as a redirection)
  - nuclei -tags / -etags / -itags values against your local template store
Across the doc: tools documented in more than one '### `tool`' section.

It never runs the doc's commands. It only runs `<tool> -h` / `--help`, the
version flag that help advertises, `man` for a few system tools, `bash -n`
and `shellcheck`.

  flaglint.py RECON.md                       # Markdown report on stdout
  flaglint.py RECON.md --report r.md --json r.json
  flaglint.py RECON.md --no-run              # static checks only, runs no tools
  flaglint.py RECON.md --only nuclei,httpx   # restrict the flag checks
  flaglint.py RECON.md --config flaglint.json --strict

Exit status: 0 clean, 1 errors (or warnings with --strict), 2 usage error.
An optional JSON config extends DEFAULT_CONFIG below: list keys are merged,
dict keys are updated, scalar keys are replaced. Example flaglint.json:

  {"scripts": {"SecretFinder.py": {"path": "~/tools/SecretFinder/SecretFinder.py",
                                   "python": "~/tools/SecretFinder/.venv/bin/python"},
               "favUp.py": "~/tools/fav-up/favUp.py"},
   "nuclei_templates": "~/nuclei-templates",
   "skip": ["whatweb"]}

Unknown flags are checked against the build on THIS machine: run it where you
hunt, after tool updates, and keep the report with the doc as its "verified" stamp.
"""
from __future__ import annotations

import argparse
import dataclasses
import datetime
import difflib
import glob
import json
import os
import platform
import re
import shutil
import subprocess
import sys
import tempfile

__version__ = "1.0"

DEFAULT_CONFIG = {
    # Never flag-checked: shell builtins, coreutils, installers, generic glue.
    "skip": [
        ".", ":", "[", "[[", "alias", "apt", "apt-get", "awk", "base64", "basename", "bash",
        "brew", "cargo", "cat", "cd", "chmod", "chown", "clear", "column", "comm", "cp",
        "crontab", "curl", "cut", "date", "declare", "diff", "dirname", "docker", "echo",
        "egrep", "eval", "exit", "export", "false", "fgrep", "find", "gawk", "git", "go",
        "grep", "gunzip", "head", "history", "iptables", "jq", "kill", "less", "ln", "local",
        "ls", "make", "md5sum", "mkdir", "more", "mv", "nano", "npm", "open", "paste", "pip",
        "pip3", "pipx", "popd", "printf", "pushd", "pwd", "read", "return", "rev", "rm",
        "rsync", "scp", "sed", "seq", "set", "sh", "sha256sum", "shift", "shuf", "sleep",
        "sort", "source", "split", "ssh", "tail", "tar", "tee", "test", "touch", "tr", "trap",
        "true", "type", "ulimit", "umask", "uniq", "unset", "unzip", "vi", "vim", "wait",
        "wc", "wget", "which", "xdg-open", "yes", "zcat", "zsh",
    ],
    # Subcommand words per tool. Nested levels are listed too (gowitness scan file).
    "subcommands": {
        "amass": ["intel", "enum", "subs", "track", "viz", "db", "engine", "assoc", "emit"],
        "censys": ["search", "view", "config", "asm", "account", "subdomains", "history", "hnri"],
        "cencli": ["search", "view", "config"],
        "eyeballer.py": ["predict", "train", "evaluate"],
        "gh": ["search", "code", "repos", "issues", "commits"],
        "gitleaks": ["git", "dir", "files", "directory", "stdin", "detect", "protect", "version"],
        "gobuster": ["dir", "dns", "vhost", "fuzz", "s3", "gcs", "tftp", "version"],
        "gowitness": ["scan", "report", "file", "cidr", "nmap", "nessus", "single", "server",
                      "list", "merge", "convert", "version"],
        "ipinfo": ["bulk", "asn", "prips", "summarize", "grepip", "map", "init", "myip",
                   "range2cidr", "cidr2range", "splitcidr", "mmdb", "tool", "download",
                   "config", "quota"],
        "jsluice": ["urls", "secrets", "tree", "query", "format"],
        "kr": ["scan", "brute", "kb", "convert", "compile", "wordlist", "list", "replay",
               "version"],
        "metabigor": ["net", "cert", "related", "ip", "github", "cluster", "url", "cdn"],
        "netlas": ["search", "query", "count", "download", "host", "stat", "savekey",
                   "indices", "datastore", "profile"],
        "noseyparker": ["scan", "report", "summarize", "rules", "datastore", "github",
                        "generate"],
        "puredns": ["bruteforce", "resolve"],
        "shodan": ["search", "stats", "count", "download", "parse", "host", "init", "info",
                   "myip", "scan", "stream", "alert", "data", "domain", "honeyscore", "org",
                   "radar", "version", "convert"],
        "sj": ["endpoints", "automate", "prepare", "brute", "convert", "version"],
        "trufflehog": ["filesystem", "git", "github", "github-experimental", "gitlab",
                       "docker", "s3", "gcs", "postman", "jenkins", "elasticsearch",
                       "huggingface", "syslog", "stdin", "multi-scan", "circleci",
                       "travisci", "analyze", "bitbucket"],
    },
    # Help invocations per tool: arg lists appended after the binary (and any
    # subcommands). Default is [["-h"], ["--help"]]; first usable output wins.
    "help_args": {
        "gh": [["--help"]],
        "host": [[]],
        "kr": [["--help"]],
        "masscan": [["--help"]],
        "nslookup": [],          # no help flag: man page only
        "trufflehog": [["--help"]],
        "whois": [["--help"]],
    },
    # System tools whose man page is merged into the help text when man works.
    "man": ["dig", "host", "nslookup", "whois", "nmap", "masscan"],
    # Tools whose CLI help is only a summary: without a man page, an unknown
    # flag is reported as unverified (warning) instead of an error.
    "summary_help": ["nmap", "masscan"],
    # Tools whose options also start with '+'. dig accepts unique abbreviations.
    "plus_flags": ["dig"],
    # Tokens after a bare '--' belong to another tool.
    "passthrough": {"rustscan": "nmap"},
    # Flags whose value is a whole command line, checked as its own command.
    "embedded": {"naabu": ["-nmap-cli"]},
    # Go flag / goflags style: -long and --long are interchangeable.
    "dual_dash": [
        "alterx", "amass", "anew", "aquatone", "asnmap", "assetfinder", "cdncheck", "cero",
        "chaos", "dnsx", "ffuf", "fofax", "getJS", "gf", "github-subdomains",
        "gitlab-subdomains", "gotator", "hakip2host", "hakrawler", "httprobe", "httpx",
        "interactsh-client", "interactsh-server", "katana", "mantra", "mapcidr", "naabu",
        "notify", "nuclei", "pdtm", "qsreplace", "s3scanner", "shuffledns", "subfinder",
        "subjs", "tlsx", "uncover", "unfurl", "urlfinder", "waybackurls", "webanalyze",
    ],
    # Python scripts: name -> path, or {"path": ..., "python": ...}. Unlisted
    # scripts are searched for (3 levels deep) under script_dirs.
    "scripts": {},
    "script_dirs": ["~/tools", "~/src", "~/git", "~/opt", "/opt", "/usr/share"],
    # A binary named like the tool whose help contains one of these strings is
    # a different program (e.g. the Python httpx client shadowing PD httpx).
    "wrong_binary": {"httpx": ["next generation HTTP client"]},
    # nuclei template store: a dir (TEMPLATES-STATS.json or *.yaml) or a stats .json.
    "nuclei_templates": "~/nuclei-templates",
    "nuclei_tag_flags": ["-tags", "-etags", "-exclude-tags", "-itags", "-include-tags"],
    "shellcheck_exclude": [
        "SC1083", "SC1091", "SC2001", "SC2002", "SC2010", "SC2016", "SC2034", "SC2046",
        "SC2086", "SC2129", "SC2155", "SC2164", "SC2206", "SC2207",
    ],
    # Doc headings that open a tool section: first word of the code span = tool.
    "heading_regex": r"^#{2,4}\s+`([^`]+)`",
    # Fence languages that are shell.
    "shell_langs": ["bash", "sh", "shell", "zsh"],
}

ANSI_RE = re.compile(r"\x1b\[[0-9;?]*[ -/]*[@-~]|\x1b\][^\x07]*\x07")
BACKSPACE_RE = re.compile(r".\x08")
VERSION_RE = re.compile(r"\bv?(\d+\.\d+(?:\.\d+)?(?:[-+~][0-9A-Za-z.\-]+)?)")
HELP_FLAG_RE = re.compile(r"(?<![\w/.+-])(--?[A-Za-z0-9][\w.-]*|\+\[no\][a-z][\w-]*|\+[a-z][\w-]*)")
PLACEHOLDER_RE = re.compile(r"(?<![<\w])<([A-Za-z][\w.:-]*)>")
REGEX_META = set(".*+?()[]{}|^$")
SEPARATORS = {";", "&&", "||", "|", "|&", "&", "(", ")", ";;", ";&"}
RESERVED = {"!", "{", "}", "then", "else", "elif", "fi", "do", "done", "esac", "if",
            "while", "until", "time", "coproc"}
HEADERS = {"for", "select", "case", "function"}
OPERATORS = ["&>>", "<<<", "<<-", "&&", "||", ";;", ";&", "|&", "&>", "<<", "<>", "<&",
             ">>", ">|", ">&", "|", "&", ";", "(", ")", "<", ">"]


def merge_config(base, extra):
    cfg = json.loads(json.dumps(base))
    for key, val in (extra or {}).items():
        if isinstance(val, list) and isinstance(cfg.get(key), list):
            cfg[key] = cfg[key] + [v for v in val if v not in cfg[key]]
        elif isinstance(val, dict) and isinstance(cfg.get(key), dict):
            cfg[key].update(val)
        else:
            cfg[key] = val
    return cfg


# ---------------------------------------------------------------- markdown
@dataclasses.dataclass
class Fence:
    lang: str
    start: int  # doc line of the opening ``` marker
    text: str

    @property
    def first(self):  # doc line of the first content line
        return self.start + 1


def read_markdown(lines):
    fences, inline = [], []
    open_re = re.compile(r"^\s*(`{3,}|~{3,})\s*([\w+-]*)")
    i, n = 0, len(lines)
    while i < n:
        m = open_re.match(lines[i])
        if m:
            marker = m.group(1)
            close_re = re.compile(r"^\s*" + re.escape(marker[0]) + "{" + str(len(marker)) + r",}\s*$")
            j = i + 1
            while j < n and not close_re.match(lines[j]):
                j += 1
            fences.append(Fence(m.group(2).lower(), i + 1, "\n".join(lines[i + 1:j])))
            i = j + 1
            continue
        for cm in re.finditer(r"(?<!`)`([^`\n]+)`(?!`)", lines[i]):
            inline.append((i + 1, cm.group(1)))
        i += 1
    return fences, inline


# ------------------------------------------------------------ shell scanner
@dataclasses.dataclass
class Word:
    text: str
    line: int
    quoted: bool = False


@dataclasses.dataclass
class Op:
    text: str
    line: int


@dataclasses.dataclass
class Comment:
    line: int
    text: str
    trailing: bool  # code precedes it on the same line


class Scanner:
    """Bash-ish tokenizer: enough to find simple commands, their words and comments.
    $(...), `...` and <(...) are scanned recursively as commands of their own."""

    def __init__(self):
        self.commands = []   # list[list[Word]]
        self.comments = []   # list[Comment]

    def scan(self, src, line):
        toks = []
        n = len(src)
        i = 0
        buf, started, quoted, wline = [], False, False, line
        code_on_line = False
        redirect_next = False
        heredocs = []

        def start():
            nonlocal started, wline, code_on_line
            if not started:
                started, wline, code_on_line = True, line, True

        def flush():
            nonlocal buf, started, quoted, redirect_next
            if started:
                if redirect_next:
                    redirect_next = False
                else:
                    toks.append(Word("".join(buf), wline, quoted))
            buf, started, quoted = [], False, False

        while i < n:
            c = src[i]
            if c == "\\":
                if i + 1 < n and src[i + 1] == "\n":       # line continuation
                    i += 2
                    line += 1
                    continue
                start()
                if i + 1 < n:
                    buf.append(src[i + 1])
                i += 2
                continue
            if c == "'":
                start()
                j = src.find("'", i + 1)
                j = n if j < 0 else j
                seg = src[i + 1:j]
                buf.append(seg)
                quoted = True
                line += seg.count("\n")
                i = j + 1
                continue
            if c == "$" and src.startswith("$'", i):           # ANSI-C quoting
                start()
                j = i + 2
                while j < n and src[j] != "'":
                    j += 2 if src[j] == "\\" else 1
                seg = src[i + 2:j]
                buf.append(seg)
                quoted = True
                line += seg.count("\n")
                i = j + 1
                continue
            if c == '"':
                start()
                quoted = True
                i, line = self._dquote(src, i + 1, line, buf)
                continue
            if c == "$" and src.startswith("$((", i):
                start()
                j = self._match(src, i + 3, "(", ")", depth=2)
                buf.append("$((...))")
                line += src[i:j + 1].count("\n")
                i = j + 1
                continue
            if c == "$" and src.startswith("$(", i):
                start()
                j = self._match(src, i + 2, "(", ")")
                inner = src[i + 2:j]
                self.scan(inner, line)
                buf.append("$(...)")
                line += inner.count("\n")
                i = j + 1
                continue
            if c == "$" and src.startswith("${", i):
                start()
                j = self._match(src, i + 2, "{", "}")
                buf.append(src[i:j + 1])
                line += src[i:j + 1].count("\n")
                i = j + 1
                continue
            if c == "`":
                start()
                j = i + 1
                while j < n and src[j] != "`":
                    j += 2 if src[j] == "\\" else 1
                inner = src[i + 1:j]
                self.scan(inner, line)
                buf.append("`...`")
                line += inner.count("\n")
                i = j + 1
                continue
            if c == "#" and not started:
                j = src.find("\n", i)
                j = n if j < 0 else j
                self.comments.append(Comment(line, src[i + 1:j].strip(), code_on_line))
                i = j
                continue
            if c in " \t\r":
                flush()
                i += 1
                continue
            if c == "\n":
                flush()
                toks.append(Op(";", line))
                line += 1
                code_on_line = False
                i += 1
                if heredocs:
                    i, line = self._skip_heredocs(src, i, line, heredocs)
                    heredocs = []
                continue
            if c in "|&;()<>":
                if c in "<>" and src.startswith("(", i + 1) and not started:   # <( ) >( )
                    j = self._match(src, i + 2, "(", ")")
                    inner = src[i + 2:j]
                    self.scan(inner, line)
                    start()
                    buf.append(c + "(...)")
                    line += inner.count("\n")
                    i = j + 1
                    continue
                if c in "<>" and started and not quoted and "".join(buf).isdigit():
                    buf, started = [], False                                 # 2> fd prefix
                flush()
                op = next(o for o in OPERATORS if src.startswith(o, i))
                i += len(op)
                if op in ("<<", "<<-"):
                    j = i
                    while j < n and src[j] in " \t":
                        j += 1
                    k = j
                    while k < n and src[k] not in " \t\n;|&<>()":
                        k += 1
                    delim = src[j:k].strip("'\"")
                    if delim:
                        heredocs.append(delim)
                    i = k
                    continue
                if op in ("<", ">", ">>", "<<<", "<>", ">|", "&>", "&>>"):
                    redirect_next = True
                    continue
                if op in (">&", "<&"):
                    j = i
                    while j < n and (src[j].isdigit() or src[j] == "-"):
                        j += 1
                    if j == i:
                        redirect_next = True
                    i = j
                    continue
                toks.append(Op(op, line))
                continue
            start()
            buf.append(c)
            i += 1
        flush()
        cur = []
        for t in toks:
            if isinstance(t, Op) and t.text in SEPARATORS:
                if cur:
                    self.commands.append(cur)
                cur = []
            elif isinstance(t, Word):
                cur.append(t)
        if cur:
            self.commands.append(cur)

    def _dquote(self, src, i, line, buf):
        n = len(src)
        while i < n:
            c = src[i]
            if c == '"':
                return i + 1, line
            if c == "\\" and i + 1 < n:
                nxt = src[i + 1]
                if nxt == "\n":
                    line += 1
                elif nxt in '$`"\\':
                    buf.append(nxt)
                else:
                    buf.append(c + nxt)
                i += 2
                continue
            if src.startswith("$((", i):
                j = self._match(src, i + 3, "(", ")", depth=2)
                buf.append("$((...))")
                line += src[i:j + 1].count("\n")
                i = j + 1
                continue
            if src.startswith("$(", i):
                j = self._match(src, i + 2, "(", ")")
                inner = src[i + 2:j]
                self.scan(inner, line)
                buf.append("$(...)")
                line += inner.count("\n")
                i = j + 1
                continue
            if src.startswith("${", i):
                j = self._match(src, i + 2, "{", "}")
                buf.append(src[i:j + 1])
                i = j + 1
                continue
            if c == "`":
                j = i + 1
                while j < n and src[j] != "`":
                    j += 2 if src[j] == "\\" else 1
                self.scan(src[i + 1:j], line)
                buf.append("`...`")
                i = j + 1
                continue
            if c == "\n":
                line += 1
            buf.append(c)
            i += 1
        return n, line

    @staticmethod
    def _match(src, i, opener, closer, depth=1):
        n = len(src)
        while i < n:
            c = src[i]
            if c == "\\":
                i += 2
                continue
            if c == "'":
                j = src.find("'", i + 1)
                i = n if j < 0 else j + 1
                continue
            if c == '"':
                j = i + 1
                while j < n and src[j] != '"':
                    j += 2 if src[j] == "\\" else 1
                i = j + 1
                continue
            if c == opener:
                depth += 1
            elif c == closer:
                depth -= 1
                if depth == 0:
                    return i
            i += 1
        return n - 1

    @staticmethod
    def _skip_heredocs(src, i, line, delims):
        n = len(src)
        for delim in delims:
            while i < n:
                j = src.find("\n", i)
                j = n if j < 0 else j
                body = src[i:j]
                i = j + 1
                line += 1
                if body.strip() == delim:
                    break
        return i, line


# ------------------------------------------------------ command analysis
@dataclasses.dataclass
class Cmd:
    tool: str
    args: list
    line: int
    script: str | None = None  # python script path as written


WRAPPER_VALUE_OPTS = {
    "sudo": {"-u", "-g", "-C", "-h", "-p", "-U", "-r", "-t", "-T", "-D"},
    "timeout": {"-s", "-k", "--signal", "--kill-after"},
    "env": {"-u", "-C", "--unset", "--chdir"},
    "nice": {"-n", "--adjustment"},
    "xargs": {"-n", "-P", "-I", "-d", "-L", "-s", "-a", "-E", "--max-args", "--max-procs",
              "--delimiter", "--arg-file", "--max-lines", "--max-chars"},
}
PY_VALUE_OPTS = {"-W", "-X"}
ASSIGN_RE = re.compile(r"^[A-Za-z_][A-Za-z0-9_]*(\[[^\]]*\])?\+?=")


def classify(words, cfg):
    w = list(words)
    while w and w[0].text in RESERVED and not w[0].quoted:
        w.pop(0)
    if not w or (w[0].text in HEADERS and not w[0].quoted):
        return None
    while w and not w[0].quoted and ASSIGN_RE.match(w[0].text):
        w.pop(0)
    while w and w[0].text in ("sudo", "timeout", "nohup", "exec", "command", "builtin",
                              "time", "env", "nice", "stdbuf", "xargs"):
        name = w.pop(0).text
        value_opts = WRAPPER_VALUE_OPTS.get(name, set())
        while w and w[0].text.startswith("-") and w[0].text != "-":
            opt = w.pop(0).text
            if opt in value_opts and w:
                w.pop(0)
        if name == "env":
            while w and ASSIGN_RE.match(w[0].text):
                w.pop(0)
        if name == "timeout" and w:
            w.pop(0)  # duration
    if not w:
        return None
    head = w[0]
    if "://" in head.text or head.text.startswith(("http", "<", ">", "$")):
        return None  # desk-reference URL, placeholder or variable, not a command
    base = os.path.basename(head.text)
    script = None
    if re.fullmatch(r"(python|pypy)(\d+(\.\d+)?)?", base):
        w.pop(0)
        while w and w[0].text.startswith("-"):
            opt = w.pop(0).text
            if opt == "-c":
                return None
            if opt == "-m" and w:
                mod = w.pop(0)
                return Cmd(mod.text, w, mod.line)
            if opt in PY_VALUE_OPTS and w:
                w.pop(0)
        if not w:
            return None
        head = w[0]
        script = head.text
        base = os.path.basename(script)
    tool = base
    if (not tool or tool.startswith("$") or "$(" in tool or "://" in tool
            or tool.startswith(("http", "<", ">", "-", "/")) or "<" in tool):
        return None
    if tool in cfg["skip"] and script is None:
        return None
    if not re.fullmatch(r"[\w.+-]+", tool):
        return None
    if "." in tool and not re.search(r"\.(py|sh|rb|pl)$", tool):
        return None  # a domain, IP or version string, not a command
    return Cmd(tool, w[1:], head.line, script)


def is_flag(text, tool, cfg):
    if len(text) < 2 or text in ("--", "-"):
        return False
    name = text.split("=", 1)[0]
    if re.search(r"\s", name):
        return False
    if text.startswith("-"):
        if re.fullmatch(r"-\d+(\.\d+)?", name):
            return False
        return bool(re.match(r"^--?[A-Za-z0-9]", name))
    if text.startswith("+") and tool in cfg["plus_flags"]:
        return bool(re.match(r"^\+[a-z]", name))
    return False


@dataclasses.dataclass
class Usage:
    tool: str
    sub: tuple
    script: str | None
    flags: dict = dataclasses.field(default_factory=dict)  # flag -> set(lines)
    lines: set = dataclasses.field(default_factory=set)


def collect(cmd, cfg, usages, all_cmds, depth=0):
    """Record subcommands + flags of cmd; recurse into embedded/passthrough commands."""
    all_cmds.append(cmd)
    subs = set(cfg["subcommands"].get(cmd.tool, []))
    args = cmd.args
    sub = []
    k = 0
    while k < len(args) and not args[k].text.startswith("-") and args[k].text in subs:
        sub.append(args[k].text)
        k += 1
    key = (cmd.tool, tuple(sub))
    u = usages.setdefault(key, Usage(cmd.tool, tuple(sub), cmd.script))
    u.lines.add(cmd.line)
    rest = args[k:]
    j = 0
    while j < len(rest):
        word = rest[j]
        if word.text == "--":
            target = cfg["passthrough"].get(cmd.tool)
            if target and depth < 3:
                collect(Cmd(target, rest[j + 1:], word.line), cfg, usages, all_cmds, depth + 1)
            break
        if is_flag(word.text, cmd.tool, cfg):
            name = word.text.split("=", 1)[0]
            u.flags.setdefault(name, set()).add(word.line)
            if name in cfg["embedded"].get(cmd.tool, []) and "=" not in word.text \
                    and j + 1 < len(rest) and depth < 3:
                inner = rest[j + 1]
                sc = Scanner()
                sc.scan(inner.text, inner.line)
                for ws in sc.commands:
                    c2 = classify(ws, cfg)
                    if c2:
                        collect(c2, cfg, usages, all_cmds, depth + 1)
                j += 2
                continue
        j += 1


def flag_values(cmd, names):
    out = []
    args = cmd.args
    for idx, word in enumerate(args):
        name, _, val = word.text.partition("=")
        if name in names:
            if val:
                out.append((name, val, word.line))
            elif idx + 1 < len(args):
                out.append((name, args[idx + 1].text, args[idx + 1].line))
    return out


# --------------------------------------------------------- running tools
def run(argv, timeout, cwd=None):
    env = dict(os.environ, NO_COLOR="1", TERM="dumb", COLUMNS="200", PAGER="cat",
               MANPAGER="cat", MANWIDTH="200", GIT_PAGER="cat")
    try:
        p = subprocess.run(argv, stdin=subprocess.DEVNULL, capture_output=True,
                           timeout=timeout, env=env, cwd=cwd)
        out = (p.stdout or b"") + b"\n" + (p.stderr or b"")
    except subprocess.TimeoutExpired as e:
        out = (e.stdout or b"") + b"\n" + (e.stderr or b"")
    except OSError:
        return ""
    text = out.decode("utf-8", "replace")
    return BACKSPACE_RE.sub("", ANSI_RE.sub("", text))


def help_flag_set(text):
    return {f.rstrip(".-") for f in HELP_FLAG_RE.findall(text)}


class Toolbox:
    def __init__(self, cfg, timeout):
        self.cfg = cfg
        self.timeout = timeout
        self.help_cache = {}
        self.version_cache = {}
        self.man_merged = {}
        self.man_ok = shutil.which("man") is not None

    def resolve(self, tool, script):
        if script is not None or tool.endswith(".py"):
            entry = self.cfg["scripts"].get(tool)
            python = shutil.which("python3") or sys.executable
            path = None
            if isinstance(entry, dict):
                path, python = entry.get("path"), entry.get("python", python)
            elif isinstance(entry, str):
                path = entry
            if not path and script:
                cand = os.path.expanduser(script)
                if os.path.isfile(cand) and (os.path.isabs(cand) or "/" in script):
                    path = cand
            if not path:
                for d in self.cfg["script_dirs"]:
                    d = os.path.expanduser(d)
                    for pattern in ("*/" + tool, "*/*/" + tool, "*/*/*/" + tool):
                        hits = sorted(glob.glob(os.path.join(d, pattern)))
                        if hits:
                            path = hits[0]
                            break
                    if path:
                        break
            if not path:
                return None
            return [os.path.expanduser(python), os.path.expanduser(path)]
        found = shutil.which(tool)
        return [found] if found else None

    def help(self, base, tool, sub):
        key = (tuple(base), tuple(sub))
        if key in self.help_cache:
            return self.help_cache[key]
        variants = self.cfg["help_args"].get(tool, [["-h"], ["--help"]])
        cwd = os.path.dirname(base[-1]) if len(base) > 1 else None
        best, best_n = "", -1
        for args in variants:      # keep the variant that lists the most flags
            text = run(base + list(sub) + list(args), self.timeout, cwd)
            n_flags = len(help_flag_set(text))
            if n_flags > best_n:
                best, best_n = text, n_flags
        merged = False
        if not sub and tool in self.cfg["man"] and self.man_ok:
            page = run(["man", "-P", "cat", tool], self.timeout)
            real = ("No manual entry" not in page and "has been minimized" not in page
                    and (re.search(r"(?m)^\s*NAME\s*$", page) or
                         re.search(re.escape(tool.upper()) + r"\(\d\w*\)", page))
                    and len(help_flag_set(page)) >= 3)
            if real:
                best += "\n" + page
                merged = True
        self.man_merged[key] = merged
        self.help_cache[key] = best
        return best

    def version(self, base, tool, help_text):
        if tool in self.version_cache:
            return self.version_cache[tool]
        candidates = []
        if re.search(r"(?<![\w-])--version(?![\w-])", help_text):
            candidates.append(["--version"])
        if re.search(r"(?<![\w-])-version(?![\w-])", help_text):
            candidates.append(["-version"])
        if re.search(r"(?<![\w-])-V\b[^\n]{0,80}version", help_text, re.I):
            candidates.append(["-V"])
        if re.search(r"(?<![\w-])-v\b[^\n]{0,40}version", help_text, re.I):
            candidates.append(["-v"])
        if re.search(r"(?m)^\s+version\s+\S", help_text) and tool in self.cfg["subcommands"]:
            candidates.append(["version"])
        found = ""
        for args in candidates:
            text = run(base + args, min(self.timeout, 15))
            for ln in text.splitlines():
                if re.search(r"not defined|unknown|invalid|usage|error", ln, re.I):
                    continue
                m = VERSION_RE.search(ln)
                if m:
                    found = m.group(1)
                    break
            if found:
                break
        self.version_cache[tool] = found
        return found


def match_flag(flag, text, flagset, dual, argparse_style, plus):
    def present(f):
        return re.search(r"(?<![\w-])" + re.escape(f) + r"(?![\w-])", text) is not None

    if plus and flag.startswith("+"):
        name = flag[1:]
        bare = name[2:] if name.startswith("no") and len(name) > 2 else name
        if present(flag) or present("+[no]" + bare) or present("+" + bare):
            return "ok", flag
        # dig accepts unique abbreviations of + options
        opts = {re.sub(r"^\+(\[no\])?", "", f) for f in flagset if f.startswith("+")}
        hits = sorted(o for o in opts if o.startswith(bare))
        if hits:
            return "fuzzy", "+" + hits[0]
        return "unknown", None
    if present(flag):
        return "ok", flag
    if dual:
        alt = flag[1:] if flag.startswith("--") else ("-" + flag if len(flag) > 2 else None)
        if alt and present(alt):
            return "ok", alt
    m = re.fullmatch(r"(-[A-Za-z]{1,2}?)(\d[\w,:.\-]*|-)", flag)   # -T3, -p-, -p1-65535,U:53, -W0
    if m and present(m.group(1)):
        return "fuzzy", m.group(1)
    if re.fullmatch(r"-[A-Za-z]{2}", flag) and re.search(r"/" + re.escape(flag[1:]) + r"(?![\w-])", text):
        return "fuzzy", flag                                  # -sT in "-sS/sT/sA"
    if argparse_style and flag.startswith("--"):
        cands = sorted(c for c in flagset if c.startswith(flag))
        if len(cands) == 1:
            return "fuzzy", cands[0]
    return "unknown", None


# ------------------------------------------------------------ static checks
def quote_states(line):
    """Yield (index, char, state) with state in {'n', 's', 'd'} (normal/single/double)."""
    state, i, n = "n", 0, len(line)
    out = []
    while i < n:
        c = line[i]
        out.append((i, c, state))
        if state == "n":
            if c == "\\":
                if i + 1 < n:
                    out.append((i + 1, line[i + 1], "esc"))
                i += 2
                continue
            if c == "'":
                state = "s"
            elif c == '"':
                state = "d"
        elif state == "s":
            if c == "'":
                state = "n"
        elif state == "d":
            if c == "\\":
                if i + 1 < n:
                    out.append((i + 1, line[i + 1], "esc"))
                i += 2
                continue
            if c == '"':
                state = "n"
        i += 1
    return out


def escape_artifacts(line, shell=True):
    """Return list of (kind, snippet) for JSON-style escaping leftovers in one line."""
    found = []
    states = quote_states(line)
    for k, (i, c, st) in enumerate(states):
        if st == "s" and c == "\\" and line.startswith("\\\\", i) and i + 2 < len(line) \
                and line[i + 2] in REGEX_META:
            found.append(("double-escaped regex in single quotes", line[max(0, i - 12):i + 14]))
        if st == "s" and c == "\\" and line.startswith('\\"', i):
            found.append(('\\" inside single quotes', line[max(0, i - 12):i + 14]))
        if shell and st == "n" and c == "\\" and i + 1 < len(line) and line[i + 1] == "n" \
                and (i + 2 >= len(line) or not line[i + 2].isalnum()):
            found.append(("literal \\n outside quotes", line[max(0, i - 12):i + 14]))
        if shell and st == "n" and c == "\\" and line.startswith('\\"', i):
            found.append(('escaped \\" outside quotes (passes a literal quote)',
                          line[max(0, i - 12):i + 14]))
    first, counts = {}, {}
    for kind, snip in found:                    # one entry per kind per line
        first.setdefault(kind, snip)
        counts[kind] = counts.get(kind, 0) + 1
    return [(k if counts[k] == 1 else "%s (x%d)" % (k, counts[k]), first[k]) for k in first]


def comment_start(line):
    """Index where an unquoted shell comment starts in this line, or len(line)."""
    for i, c, st in quote_states(line):
        if st == "n" and c == "#" and (i == 0 or line[i - 1] in " \t;|&()"):
            return i
    return len(line)


def placeholders(line):
    out = []
    states = {i: st for i, _, st in quote_states(line)}
    cut = comment_start(line)
    for m in PLACEHOLDER_RE.finditer(line):
        if m.start() >= cut or line[m.end():m.end() + 1] == "(":
            continue
        out.append((m.group(0), states.get(m.start(), "n") == "n"))
    return out


def bash_syntax(text, first_line):
    bash = shutil.which("bash")
    if not bash:
        return []
    with tempfile.NamedTemporaryFile("w", suffix=".sh", delete=False) as fh:
        fh.write(text + "\n")
        path = fh.name
    try:
        p = subprocess.run([bash, "-n", path], capture_output=True, text=True, timeout=30)
        errs = []
        for ln in p.stderr.splitlines():
            m = re.search(r"line (\d+): (.*)", ln)
            if m and not m.group(2).startswith("`"):   # skip bash's echo of the source line
                errs.append((first_line + int(m.group(1)) - 1, m.group(2)))
        return errs
    finally:
        os.unlink(path)


def shellcheck(text, first_line, exclude):
    sc = shutil.which("shellcheck")
    if not sc:
        return None
    with tempfile.NamedTemporaryFile("w", suffix=".sh", delete=False) as fh:
        fh.write(text + "\n")
        path = fh.name
    try:
        args = [sc, "-s", "bash", "-f", "json1", "-S", "warning"]
        if exclude:
            args += ["-e", ",".join(exclude)]
        p = subprocess.run(args + [path], capture_output=True, text=True, timeout=60)
        try:
            data = json.loads(p.stdout or "{}")
        except ValueError:
            return []
        return [(first_line + c["line"] - 1, "SC%d" % c["code"], c["level"], c["message"])
                for c in data.get("comments", [])]
    finally:
        os.unlink(path)


def load_nuclei_tags(path):
    """Return (tags dict name->count or None, default-ignored set, source description)."""
    path = os.path.expanduser(path or "")
    stats, root = None, None
    if os.path.isfile(path) and path.endswith(".json"):
        stats, root = path, os.path.dirname(path)
    elif os.path.isdir(path):
        root = path
        cand = os.path.join(path, "TEMPLATES-STATS.json")
        stats = cand if os.path.isfile(cand) else None
    else:
        return None, set(), "no template store at %s" % (path or "?")
    tags = {}
    if stats:
        with open(stats, encoding="utf-8") as fh:
            for item in json.load(fh).get("tags", []):
                tags[str(item.get("name", "")).lower()] = item.get("count", 0)
        source = stats
    else:
        tag_re = re.compile(r"^\s*tags:\s*(.+?)\s*$", re.M)
        for f in glob.glob(os.path.join(root, "**", "*.yaml"), recursive=True):
            try:
                with open(f, encoding="utf-8", errors="replace") as fh:
                    m = tag_re.search(fh.read(4096))
            except OSError:
                continue
            if m:
                for t in m.group(1).strip("'\"[]").split(","):
                    t = t.strip(" '\"").lower()
                    if t:
                        tags[t] = tags.get(t, 0) + 1
        source = root + " (scanned *.yaml)"
    ignored = set()
    ign = os.path.join(root, ".nuclei-ignore") if root else ""
    if ign and os.path.isfile(ign):
        in_tags = False
        for ln in open(ign, encoding="utf-8", errors="replace"):
            if re.match(r"^tags:", ln):
                in_tags = True
                continue
            if re.match(r"^\S", ln):
                in_tags = False
            m = re.match(r'^\s+-\s+"?([^"\s]+)"?', ln)
            if in_tags and m:
                ignored.add(m.group(1).lower())
    return tags, ignored, source


# -------------------------------------------------------------------- main
def lines_str(lines, limit=8):
    s = sorted(lines)
    out = ", ".join(str(x) for x in s[:limit])
    return out + (" (+%d more)" % (len(s) - limit) if len(s) > limit else "")


def main(argv=None):
    ap = argparse.ArgumentParser(description="Check a Markdown runbook's shell commands "
                                 "against the tools installed on this machine.")
    ap.add_argument("doc", help="Markdown file to check")
    ap.add_argument("--config", help="JSON config extending the defaults")
    ap.add_argument("--report", help="write the Markdown report here (default: stdout)")
    ap.add_argument("--json", help="also write a JSON report here")
    ap.add_argument("--only", help="comma-separated tools to flag-check (others skipped)")
    ap.add_argument("--skip", help="comma-separated tools to leave out of flag checks")
    ap.add_argument("--timeout", type=int, default=20, help="seconds per help/version call")
    ap.add_argument("--no-run", action="store_true", help="static checks only; run no tools")
    ap.add_argument("--no-shellcheck", action="store_true")
    ap.add_argument("--nuclei-templates", help="template dir or TEMPLATES-STATS.json")
    ap.add_argument("--strict", action="store_true", help="warnings also fail the run")
    ap.add_argument("--version", action="version", version="flaglint " + __version__)
    a = ap.parse_args(argv)

    try:
        with open(a.doc, encoding="utf-8") as fh:
            doc_lines = fh.read().splitlines()
    except OSError as e:
        print("flaglint: %s" % e, file=sys.stderr)
        return 2
    extra = {}
    if a.config:
        try:
            with open(a.config, encoding="utf-8") as fh:
                extra = json.load(fh)
        except (OSError, ValueError) as e:
            print("flaglint: config: %s" % e, file=sys.stderr)
            return 2
    cfg = merge_config(DEFAULT_CONFIG, extra)
    if a.skip:
        cfg["skip"] += [t.strip() for t in a.skip.split(",") if t.strip()]
    only = {t.strip() for t in a.only.split(",")} if a.only else None

    fences, inline = read_markdown(doc_lines)
    shell_fences = [f for f in fences if f.lang in cfg["shell_langs"]]
    findings = []   # dicts: severity, kind, lines, message, (tool, flag, detail)

    def add(severity, kind, lines, message, **extra_fields):
        d = {"severity": severity, "kind": kind, "lines": sorted(set(lines)), "message": message}
        d.update(extra_fields)
        findings.append(d)

    # --- per-fence static checks + command collection
    usages, all_cmds, comments = {}, [], []
    shellcheck_missing = False
    for f in shell_fences:
        syntax_errors = bash_syntax(f.text, f.first)
        for ln, err in syntax_errors:
            add("error", "syntax", [ln], err, fence=f.start,
                detail="flags in this fence are not checked until it parses")
        if not a.no_shellcheck:
            res = shellcheck(f.text, f.first, cfg["shellcheck_exclude"])
            if res is None:
                shellcheck_missing = True
            else:
                for ln, code, level, msg in res:
                    add("note", "shellcheck", [ln], "%s (%s): %s" % (code, level, msg),
                        code=code, fence=f.start)
        for off, raw in enumerate(f.text.split("\n")):
            ln = f.first + off
            for kind, snip in escape_artifacts(raw):
                add("warning", "escape", [ln], kind, detail=snip.strip())
            for ph, unquoted in placeholders(raw):
                if unquoted:
                    add("warning", "placeholder", [ln],
                        "unquoted %s: bash reads it as a redirection" % ph, detail=ph)
        sc = Scanner()
        sc.scan(f.text, f.first)
        comments += sc.comments
        if syntax_errors:
            continue  # tokens from a fence bash can't parse are unreliable
        for words in sc.commands:
            cmd = classify(words, cfg)
            if cmd:
                collect(cmd, cfg, usages, all_cmds)
    for ln, code in inline:
        for kind, snip in escape_artifacts(code, shell=False):
            add("warning", "escape", [ln], kind + " (inline code)", detail=snip.strip())

    known_tools = {u.tool for u in usages.values()}
    for c in comments:
        if c.trailing and "|" in c.text:
            words = set(re.split(r"[\s|;()]+", c.text))
            hit = sorted(words & known_tools)
            if hit:
                add("warning", "comment-code", [c.line],
                    "pipeline inside a trailing comment never runs when pasted (%s)" % ", ".join(hit),
                    detail=c.text[:120])

    # --- duplicate tool sections
    head_re = re.compile(cfg["heading_regex"])
    sections = {}
    for idx, ln in enumerate(doc_lines, 1):
        m = head_re.match(ln)
        if m:
            name = m.group(1).split()[0].lower()
            sections.setdefault(name, []).append(idx)
    for name, where in sorted(sections.items()):
        if len(where) > 1:
            add("note", "duplicate", where, "`%s` is documented in %d sections" % (name, len(where)),
                tool=name)

    # --- nuclei tags
    nuclei_cmds = [c for c in all_cmds if c.tool == "nuclei"]
    if nuclei_cmds:
        tags, ignored, source = load_nuclei_tags(a.nuclei_templates or cfg["nuclei_templates"])
        if tags is None:
            add("note", "nuclei-tags", [nuclei_cmds[0].line],
                "nuclei tag values not checked: %s (use --nuclei-templates)" % source)
        else:
            for c in nuclei_cmds:
                for flag, val, ln in flag_values(c, set(cfg["nuclei_tag_flags"])):
                    for tag in [t.strip().lower() for t in val.split(",") if t.strip()]:
                        if tag in tags:
                            continue
                        excl = flag in ("-etags", "-exclude-tags")
                        close = difflib.get_close_matches(tag, list(tags), n=3, cutoff=0.7)
                        msg = "nuclei %s %s matches no template tag%s" % (
                            flag, tag, " (so it excludes nothing)" if excl else "")
                        add("error" if excl else "warning", "nuclei-tags", [ln], msg, tag=tag,
                            flag=flag, closest=close,
                            default_ignored=sorted(t for t in close if t in ignored))
            add("note", "nuclei-store", [], "nuclei tags checked against %s (%d tags; default-"
                "ignored: %s)" % (source, len(tags), ", ".join(sorted(ignored)) or "none"))

    # --- flag checks against installed tools
    tools_report = {}
    if not a.no_run:
        box = Toolbox(cfg, a.timeout)
        for key in sorted(usages, key=lambda k: (k[0].lower(), k[1])):
            u = usages[key]
            if only is not None and u.tool not in only:
                continue
            if u.tool in cfg["skip"]:
                continue
            base = box.resolve(u.tool, u.script)
            rep = tools_report.setdefault(u.tool, {"path": base[-1] if base else None,
                                                   "version": "", "status": "ok",
                                                   "checked": 0, "unknown": 0})
            if not base:
                rep["status"] = "not installed"
                continue
            root_help = box.help(base, u.tool, ())
            if len(help_flag_set(root_help)) < 3 and re.search(
                    r"Traceback \(most recent call last\)|LoadError|cannot load such file|"
                    r"ModuleNotFoundError|ImportError|error while loading shared libraries", root_help):
                rep["status"] = "broken install"
                continue
            if not rep["version"]:
                rep["version"] = box.version(base, u.tool, root_help)
            hints = [h for h in cfg["wrong_binary"].get(u.tool, []) if h.lower() in root_help.lower()]
            if hints:
                rep["status"] = "wrong binary"
                add("warning", "wrong-binary", sorted(u.lines)[:1],
                    "`%s` on PATH (%s) is a different program (help mentions %r)"
                    % (u.tool, base[-1], hints[0]), tool=u.tool)
                continue
            text = root_help
            prefix = []
            sub_ok = True
            for word in u.sub:
                level_help = box.help(base, u.tool, tuple(prefix)) if prefix else root_help
                if not re.search(r"(?<![\w-])" + re.escape(word) + r"(?![\w-])", level_help):
                    add("error", "subcommand", sorted(u.lines),
                        "`%s %s` is not a subcommand in this build's help" % (u.tool, " ".join(prefix + [word])),
                        tool=u.tool)
                    sub_ok = False
                    break
                prefix.append(word)
                text += "\n" + box.help(base, u.tool, tuple(prefix))
            if not sub_ok:
                continue
            flagset = help_flag_set(text)
            if len(flagset) < 2:
                rep["status"] = "no usable help"
                continue
            # Go flag ("Usage of x:") and goflags ("-l, -list") accept -long and --long;
            # cobra/pflag ("-b, --baseline-path") and argparse do not.
            dual = (u.tool in cfg["dual_dash"] or re.search(r"(?m)^Usage of ", text) is not None
                    or re.search(r"(?m)^\s+-\w+, -[A-Za-z][\w-]+", text) is not None)
            argparse_style = (re.search(r"(?m)^usage: ", text) is not None and
                              re.search(r"(?mi)^(options|optional arguments):", text) is not None)
            plus = u.tool in cfg["plus_flags"]
            label = " ".join((u.tool,) + u.sub)
            for flag, where in sorted(u.flags.items()):
                rep["checked"] += 1
                status, matched = match_flag(flag, text, flagset, dual, argparse_style, plus)
                if status == "unknown":
                    close = difflib.get_close_matches(flag, sorted(flagset), n=3, cutoff=0.6)
                    if u.tool in cfg["summary_help"] and not box.man_merged.get((tuple(base), ())):
                        add("warning", "unverified-flag", where,
                            "`%s %s` is not in the -h summary and no man page is installed "
                            "here: check `man %s`" % (label, flag, u.tool),
                            tool=u.tool, flag=flag, closest=close)
                        continue
                    rep["unknown"] += 1
                    add("error", "unknown-flag", where,
                        "`%s %s` is not in this build's help" % (label, flag),
                        tool=u.tool, flag=flag, sub=list(u.sub), closest=close)
                elif status == "fuzzy":
                    add("note", "fuzzy-flag", where, "`%s %s` matched loosely as %s"
                        % (label, flag, matched), tool=u.tool, flag=flag)

    # --- report
    order = {"error": 0, "warning": 1, "note": 2}
    findings.sort(key=lambda d: (order[d["severity"]], d["kind"], d["lines"][:1] or [0]))
    count = {s: sum(1 for d in findings if d["severity"] == s) for s in order}
    out = []
    w = out.append
    w("# flaglint report: %s" % os.path.basename(a.doc))
    w("")
    w("Generated %s on %s (%s) by flaglint %s. %d shell fences, %d commands."
      % (datetime.datetime.now().strftime("%Y-%m-%d %H:%M"), platform.node(),
         platform.platform(terse=True), __version__, len(shell_fences), len(all_cmds)))
    w("")
    w("**%d errors · %d warnings · %d notes**" % (count["error"], count["warning"], count["note"]))
    if a.no_run:
        w("")
        w("_--no-run: flags were not checked against installed tools._")
    if shellcheck_missing:
        w("")
        w("_shellcheck not installed: shellcheck notes skipped._")

    def table(rows, headers):
        if not rows:
            return
        w("")
        w("| " + " | ".join(headers) + " |")
        w("|" + "---|" * len(headers))
        for r in rows:
            w("| " + " | ".join(str(x).replace("|", "\\|").replace("\n", " ") for x in r) + " |")

    def section(title, kinds, sev=None, cols=("Lines", "Finding", "Detail")):
        rows = [d for d in findings if d["kind"] in kinds and (sev is None or d["severity"] == sev)]
        if not rows:
            return
        w("")
        w("## %s (%d)" % (title, len(rows)))
        table([(lines_str(d["lines"]), d["message"],
                d.get("detail") or (", ".join(d.get("closest") or []) and
                                    "closest: " + ", ".join(d.get("closest"))) or "")
               for d in rows], cols)

    section("Unknown flags", {"unknown-flag"})
    section("Unknown subcommands", {"subcommand"})
    section("Bash syntax errors", {"syntax"})
    section("nuclei tags", {"nuclei-tags"})
    section("Escaping artifacts", {"escape"})
    section("Code hidden in trailing comments", {"comment-code"})
    section("Unquoted placeholders", {"placeholder"})
    section("Wrong binary on PATH", {"wrong-binary"})
    section("Unverified flags (summary-only help, no man page)", {"unverified-flag"})
    section("Loose flag matches (check by eye)", {"fuzzy-flag"})
    sc_rows = [d for d in findings if d["kind"] == "shellcheck"]
    if sc_rows:
        by_code = {}
        for d in sc_rows:
            by_code.setdefault(d["code"], []).append(d)
        w("")
        w("## shellcheck (%d, noisy codes excluded)" % len(sc_rows))
        table([(code, len(ds), lines_str([x["lines"][0] for x in ds], 6),
                ds[0]["message"].split(": ", 1)[-1][:110]) for code, ds in sorted(by_code.items())],
              ("Code", "Count", "Lines", "Message"))
    section("Tools documented in more than one section", {"duplicate"},
            cols=("Lines", "Finding", "Detail"))
    stores = [d for d in findings if d["kind"] == "nuclei-store"]
    for d in stores:
        w("")
        w("_%s_" % d["message"])
    if tools_report:
        present_tools = sorted(((t, r) for t, r in tools_report.items()
                                if r["status"] != "not installed"), key=lambda x: x[0].lower())
        missing = sorted((t for t, r in tools_report.items() if r["status"] == "not installed"),
                         key=str.lower)
        w("")
        w("## Tools checked (%d)" % len(present_tools))
        table([(t, r["status"], r["version"] or "?", r["checked"], r["unknown"], r["path"] or "")
               for t, r in present_tools],
              ("Tool", "Status", "Version", "Flags checked", "Unknown", "Path"))
        if missing:
            w("")
            w("**Not installed here (%d), so not verified:** %s" % (len(missing), ", ".join(missing)))
    report = "\n".join(out) + "\n"
    if a.report:
        with open(a.report, "w", encoding="utf-8") as fh:
            fh.write(report)
    else:
        sys.stdout.write(report)
    if a.json:
        with open(a.json, "w", encoding="utf-8") as fh:
            json.dump({"doc": a.doc, "generated": datetime.datetime.now().isoformat(),
                       "flaglint": __version__, "counts": count, "tools": tools_report,
                       "findings": findings}, fh, indent=2)
    failed = count["error"] > 0 or (a.strict and count["warning"] > 0)
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
