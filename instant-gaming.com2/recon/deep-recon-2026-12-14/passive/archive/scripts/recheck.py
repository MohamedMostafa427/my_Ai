#!/usr/bin/env python3
"""Cross-check my net-new interesting templates against the authoritative census
route-templates.txt (2770) with placeholder canonicalization -> HONEST net-new delta."""
import re, sys
ARCH="/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-14/passive/archive"
CENSUS_TPL="/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-12/round2/census/route-templates.txt"

def canon(t):
    # unify all id-like placeholders -> {V}; keep {lang}; lowercase; strip scheme; drop trailing slash
    t=t.strip().lower()
    t=re.sub(r"\{(n|id|uuid|hex|token|redacted|handle|slug)\}","{v}",t)
    t=re.sub(r"(\{v\})(-\{v\})+","{v}",t)      # {v}-{v} -> {v}
    t=re.sub(r"/{2,}","/",t)
    # canonical query: sort keys
    base,_,q=t.partition("?")
    if q:
        keys="&".join(sorted(k for k in q.split("&") if k))
        t=base+("?"+keys if keys else "")
    if len(t)>1: t=t.rstrip("/")
    return t

# load census known templates (col1) + their example urls (col -1) both canonicalized
known=set()
with open(CENSUS_TPL,encoding="utf-8",errors="replace") as fh:
    for line in fh:
        if line.startswith("#"): continue
        cols=line.rstrip("\n").split("\t")
        if not cols or not cols[0]: continue
        known.add(canon(cols[0]))
print(f"[*] census known templates (canon): {len(known)}",file=sys.stderr)

# re-filter my interesting list
truly=[]; dropped=0
with open(f"{ARCH}/diff/net-new-routes-interesting.tsv",encoding="utf-8",errors="replace") as fh:
    hdr=fh.readline()
    for line in fh:
        cols=line.rstrip("\n").split("\t")
        if len(cols)<7: continue
        score,tpl,cats,urls,nn,host,ex=cols[:7]
        if canon(tpl) in known: dropped+=1; continue
        truly.append((int(score),tpl,cats,urls,nn,host,ex))
truly.sort(key=lambda r:(-r[0],r[1]))
with open(f"{ARCH}/diff/net-new-routes-TRULY.tsv","w") as fh:
    fh.write(hdr)
    for sc,tpl,cats,urls,nn,host,ex in truly:
        fh.write(f"{sc}\t{tpl}\t{cats}\t{urls}\t{nn}\t{host}\t{ex}\n")
print(f"[*] interesting before: {len(truly)+dropped}  dropped-as-known: {dropped}  TRULY net-new interesting: {len(truly)}",file=sys.stderr)

# lang-dedup for display
seen=set(); disp=[]
for sc,tpl,cats,urls,nn,host,ex in truly:
    k=re.sub(r"\{lang\}","",tpl)
    if k in seen: continue
    seen.add(k); disp.append((sc,cats,tpl,urls))
print(f"[*] lang-deduped truly-net-new: {len(disp)}",file=sys.stderr)
print("\n=== TRULY NET-NEW interesting functional routes (lang-deduped, top 50) ===")
for sc,cats,tpl,urls in disp[:50]:
    print(f"{sc}\t{cats:26}\t{tpl}\t(urls={urls})")
