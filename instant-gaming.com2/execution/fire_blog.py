#!/usr/bin/env python3
"""Fire one runsheet rung in a recorded window and log it to evidence.
usage: python3 -P execution/fire_blog.py <A|B> <rung> '<js expression using U,B,H,go>'
A = CDP 9333 (gamer-e92adsdef4, uid 33296479) · B = CDP 9334 (adnnin/ladnnin, uid 29394237)
Runsheet: execution/runsheet-blog-comments-xacct-2026-12-15.md"""
import datetime, json, os, subprocess, sys

side, rung, expr = sys.argv[1], sys.argv[2], sys.argv[3]
port = {"A": "9333", "B": "9334", "D": "9335"}[side]
ENG = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
EV = os.path.join(ENG, "evidence", "blog-comments-xacct-2026-12-15")
os.makedirs(EV, exist_ok=True)
PREFIX = ("(async()=>{const U=document.querySelector('meta[name=ig-usid]').content,"
          "B=location.origin+'/en/blog/23568-the-highest-rated-video-games-of-2026/comments/',"
          "H={'Content-Type':'application/x-www-form-urlencoded; charset=UTF-8','X-Requested-With':'XMLHttpRequest'};"
          "const go=(m,url,body)=>fetch(url,{method:m,credentials:'include',headers:H,body:body?new URLSearchParams({...body,usid:U}):undefined})"
          ".then(async r=>({status:r.status,body:(await r.text()).slice(0,1500)}));"
          "const RB=()=>fetch(B,{credentials:'include',headers:{'X-Requested-With':'XMLHttpRequest'}}).then(r=>r.json()).then(j=>j.content.comments.map(c=>({id:c.id,uid:c.user.user_id,content:c.content,rm:c.is_removed,mod:c.is_moderator_removed,"
          "kids:c.children.map(k=>({id:k.id,uid:k.user.user_id,content:k.content,rm:k.is_removed,mod:k.is_moderator_removed,rep_uid:k.replied_user_id}))})));"
          "const who=(window.user&&window.user.id)||null;"
          "return {who, result: await (EXPR)};})()")
js = PREFIX.replace("EXPR", expr)
env = dict(os.environ, CDP_PORT=port)
ts = datetime.datetime.now(datetime.timezone.utc).strftime("%Y%m%dT%H%M%SZ")
out = subprocess.run([sys.executable, "-P", os.path.join(ENG, "recon/authed-crawl-2026-12-15/cdp.py"), "eval", js],
                     capture_output=True, text=True, env=env, timeout=90)
try:
    res = json.loads(out.stdout)
except Exception:
    res = {"raw": out.stdout[:3000], "err": out.stderr[:1000]}
rec = {"ts": ts, "side": side, "rung": rung, "expr": expr, "response": res}
with open(os.path.join(EV, f"{ts}-{rung}-{side}.json"), "w") as f:
    json.dump(rec, f, indent=1)
print(json.dumps(rec, indent=1)[:4000])
