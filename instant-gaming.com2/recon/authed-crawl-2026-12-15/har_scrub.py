#!/usr/bin/env python3
"""Redact secrets in a HAR in place: cookie/auth header values and secret-looking form/query/JSON fields.
usage: python3 -I har_scrub.py <file.har>   -- local only, sends nothing."""
import json, re, sys
from urllib.parse import parse_qsl, urlencode, urlsplit, urlunsplit

HDR = {"cookie", "set-cookie", "authorization", "proxy-authorization", "x-ig-download-token", "x-csrf-token"}
KEY = re.compile(r"pass|pwd|token|secret|usid|ssid|csrf|otp|code|auto|captcha|recaptcha|cf_|session|totp|credential|assertion|signature|iban|card|cvv|cvc|redirectresult|pares|threeds|payload|\bbin\b|holdername|ewallet|\bhash\b", re.I)
R = "[REDACTED]"
PATH_TOK = re.compile(r"(/(?:lost-password|create-an-account|verify-device)/\d+-)[A-Za-z0-9.]{8,}")


def scrub_qs(qs):
    return urlencode([(k, R if KEY.search(k) else v) for k, v in parse_qsl(qs, keep_blank_values=True)])


def scrub_json(o):
    if isinstance(o, dict):
        return {k: (R if KEY.search(k) and not isinstance(v, (dict, list)) else scrub_json(v)) for k, v in o.items()}
    if isinstance(o, list):
        return [scrub_json(x) for x in o]
    return o


p = sys.argv[1]
har = json.load(open(p, encoding="utf-8", errors="replace"))
n = 0
for e in har["log"]["entries"]:
    for side in (e["request"], e["response"]):
        for h in side.get("headers", []):
            if h["name"].lower() in ("referer", "location", "origin") and "?" in h["value"]:
                ru = urlsplit(h["value"])
                h["value"] = urlunsplit(ru._replace(query=scrub_qs(ru.query)))
            if h["name"].lower() in HDR:
                v = h["value"]
                if h["name"].lower() == "cookie":
                    h["value"] = "; ".join(c.split("=", 1)[0].strip() + "=" + R for c in v.split(";") if c.strip())
                elif h["name"].lower() == "set-cookie":
                    parts = v.split(";")
                    h["value"] = parts[0].split("=", 1)[0] + "=" + R + (";" + ";".join(parts[1:]) if len(parts) > 1 else "")
                else:
                    h["value"] = R
                n += 1
        for c in side.get("cookies", []):
            c["value"] = R
    rc = e["response"].get("content") or {}
    if "json" in (rc.get("mimeType") or "").lower() and rc.get("text") and rc.get("encoding") != "base64":
        try:
            rc["text"] = json.dumps(scrub_json(json.loads(rc["text"])))
        except Exception:
            pass
    rq = e["request"]
    for q in rq.get("queryString", []):
        if KEY.search(q.get("name", "")):
            q["value"] = R
    u = urlsplit(rq["url"])
    if u.query:
        rq["url"] = urlunsplit(u._replace(query=scrub_qs(u.query)))
    pd = rq.get("postData")
    if pd:
        for prm in pd.get("params", []) or []:
            if KEY.search(prm.get("name", "")):
                prm["value"] = R
        t = pd.get("text") or ""
        mt = (pd.get("mimeType") or "").lower()
        if t:
            if "json" in mt or t[:1] in "{[":
                try:
                    pd["text"] = json.dumps(scrub_json(json.loads(t)))
                except Exception:
                    pass
            elif "multipart" in mt:
                pd["text"] = re.sub(r'(name="[^"]*(?:pass|pwd|token|usid|code|otp|captcha)[^"]*"\r?\n\r?\n)[^\r\n]*', r"\1" + R, t, flags=re.I)
            elif "=" in t:
                pd["text"] = scrub_qs(t)
json.dump(har, open(p, "w"))
_txt = open(p).read()
open(p, "w").write(PATH_TOK.sub(r"\1" + R, _txt))
print(f"scrubbed {p}: {len(har['log']['entries'])} entries, {n} secret headers redacted")
