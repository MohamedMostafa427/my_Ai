#!/usr/bin/env python3
"""Fire one staged rung as an in-page fetch in a recorded identity window, log req+resp to evidence.
usage: python3 -P execution/fire.py <evidence-subdir> <A|B|C> <rung> '<js expr using U, go(method,url,body), O>'
  U  = page usid (meta ig-usid)        O = location.origin
  go = fetch(url,{method,credentials:'include',X-Requested-With, form-encoded body (+usid)}) -> {status,location,ctype,body<=3000}
Identity windows: A=CDP 9333 (gamer-e92adsdef4, uid 33296479) · B=CDP 9334 (ladnnin, uid 29394237) · C=CDP 9335.
Every record carries `who` = window.user.id at fire time, so the identity is evidenced per request."""
import datetime, json, os, subprocess, sys

evsub, side, rung, expr = sys.argv[1:5]
PFX = os.environ.get("FIRE_PREFIX")
port = {"A": "9333", "B": "9334", "C": "9335", "D": "9335"}[side]
ENG = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
EV = os.path.join(ENG, "evidence", evsub)
os.makedirs(EV, exist_ok=True)
PREFIX = ("(async()=>{const U=(document.querySelector('meta[name=ig-usid]')||{}).content,O=location.origin;"
          "const go=(m,url,body,extraH)=>fetch(url,{method:m,credentials:'include',redirect:'manual',"
          "headers:Object.assign(body?{'Content-Type':'application/x-www-form-urlencoded; charset=UTF-8'}:{},{'X-Requested-With':'XMLHttpRequest'},extraH||{}),"
          "body:body?new URLSearchParams({...body,usid:U}):undefined})"
          ".then(async r=>({status:r.status,type:r.type,ctype:r.headers.get('content-type'),body:(await r.text()).slice(0,3000)}));"
          "const who=(window.user&&window.user.id)||null;"
          "return {who, page:location.pathname, result: await (EXPR)};})()")
js = PREFIX.replace("EXPR", expr) if not PFX else ("(async()=>{" + open(PFX).read() + "\nconst who=(window.user&&window.user.id)||null;return {who, page:location.pathname, result: await (" + expr + ")};})()")
env = dict(os.environ, CDP_PORT=port)
ts = datetime.datetime.now(datetime.timezone.utc).strftime("%Y%m%dT%H%M%SZ")
out = subprocess.run([sys.executable, "-P", os.path.join(ENG, "recon/authed-crawl-2026-12-15/cdp.py"), "eval", js],
                     capture_output=True, text=True, env=env, timeout=120)
try:
    res = json.loads(out.stdout)
except Exception:
    res = {"raw": out.stdout[:3000], "err": out.stderr[:1000]}
rec = {"ts": ts, "side": side, "rung": rung, "expr": expr, "response": res}
with open(os.path.join(EV, f"{ts}-{rung}-{side}.json"), "w") as f:
    json.dump(rec, f, indent=1)
print(json.dumps(rec, indent=1)[:5000])
