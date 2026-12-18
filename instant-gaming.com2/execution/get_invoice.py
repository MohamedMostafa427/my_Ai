#!/usr/bin/env python3
"""Download B's own order invoice in-page (window B, CDP 9334) and write it to evidence/…/pdf/<label>.pdf + .txt (pdftotext).
usage: python3 -P execution/get_invoice.py <label>   -- the PDF holds the operator's own billing data: local evidence only, never published."""
import base64, json, os, subprocess, sys
label = sys.argv[1]
ENG = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = os.path.join(ENG, "evidence/inpv14-order-invoice-2026-12-15/pdf")
js = ("(async()=>{const r=await fetch(location.origin+'/en/my-orders/?order=download_invoice&order_id=175040813',{credentials:'include'});"
      "const b=new Uint8Array(await r.arrayBuffer());let s='';for(let i=0;i<b.length;i+=0x8000)s+=String.fromCharCode.apply(null,b.subarray(i,i+0x8000));"
      "return {who:window.user.id,ct:r.headers.get('content-type'),b64:btoa(s)}})()")
o = subprocess.run([sys.executable, "-P", os.path.join(ENG, "recon/authed-crawl-2026-12-15/cdp.py"), "eval", js],
                   capture_output=True, text=True, env=dict(os.environ, CDP_PORT="9334"), timeout=120)
d = json.loads(o.stdout)
assert d["who"] == 29394237, d["who"]
p = os.path.join(OUT, label + ".pdf"); open(p, "wb").write(base64.b64decode(d["b64"]))
subprocess.run(["pdftotext", "-layout", p, p[:-4] + ".txt"], check=True)
print(json.dumps({"who": d["who"], "ct": d["ct"], "bytes": os.path.getsize(p), "pdf": p}))
