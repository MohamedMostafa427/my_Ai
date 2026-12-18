#!/usr/bin/env python3
"""Honest net-new at PATH level (query stripped) vs census route-templates.txt path-shapes.
Removes query-param-combo explosion. Pure stdlib."""
import re, sys
ARCH="/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-14/passive/archive"
CENSUS="/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-12/round2/census/route-templates.txt"

def canon_path(t):
    t=t.split("?",1)[0].strip().lower()
    t=re.sub(r"\{(n|id|uuid|hex|token|redacted|handle|slug)\}","{v}",t)
    t=re.sub(r"(\{v\})(-\{v\})+","{v}",t)
    t=re.sub(r"/{2,}","/",t)
    if len(t)>1: t=t.rstrip("/")
    return t

# census known path-shapes
known=set()
for line in open(CENSUS,encoding="utf-8",errors="replace"):
    if line.startswith("#"): continue
    c=line.rstrip("\n").split("\t")
    if c and c[0]: known.add(canon_path(c[0]))

# my fresh path-templates (from net-new-templates.txt = already excludes my thin baseline;
# but re-diff vs census path shapes to be authoritative). Aggregate query-param sets per path.
from collections import defaultdict
path_params=defaultdict(set); path_ex={}; path_cnt=defaultdict(int)
for line in open(f"{ARCH}/diff/net-new-routes-interesting.tsv",encoding="utf-8",errors="replace"):
    c=line.rstrip("\n").split("\t")
    if len(c)<7 or c[0]=="score": continue
    tpl=c[1]; host=c[5]; ex=c[6]
    base,_,q=tpl.partition("?")
    cp=canon_path(base)
    if cp in known: continue          # path already known to census
    path_cnt[base]+=1
    if q:
        for k in q.split("&"):
            if k: path_params[base].add(k)
    path_ex.setdefault(base,ex)

# tracking params to ignore when judging "functional"
TRACK=set("utm_campaign utm_medium utm_source utm_content utm_term fbclid gclid msclkid _gl gad_source gad_campaignid gbraid ntm_source icid share_app_id share_iid share_link_id ug_btm ugbiz_name __cf_chl_tk _up _gs ScCid scid ref".lower().split())

# interesting-path scoring (segment-based, reuse simple)
INTERESTING=re.compile(r"(?i)(\{id\}|\{handle\}|\{hex\}|\{uuid\}|\{token\}|/api/|/igr|payment|paiement|bezahlung|pagamento|order|bestellung|pedido|ordini|orden|giveaway|discord|steam|wallet|coupon|gift|checkout|cart|/send$|/tools|sixpack|oauth|callback|webhook|sso|login|sign-in|reset|password|account|getdatalayer|export|upload|import|admin|internal|debug|staging|graphql|\.json$)")
rows=[]
for base,cnt in path_cnt.items():
    params=sorted(path_params.get(base,set()))
    func_params=[p for p in params if p.lower() not in TRACK]
    inter = bool(INTERESTING.search(base)) or bool(func_params)
    if not inter: continue
    rows.append((base, cnt, func_params, params, path_ex.get(base,"")))
# rank: functional-param richness + idbearing + path keywords
def score(r):
    base,cnt,fp,allp,ex=r
    s=len(fp)*2
    if re.search(r"\{id\}|\{handle\}|\{hex\}|\{uuid\}|\{token\}",base): s+=3
    if re.search(r"(?i)(payment|paiement|bezahlung|pagamento|order|bestellung|pedido|ordini|orden|giveaway|/api/|/igr|/send$|oauth|callback|login|sign-in|reset|admin)",base): s+=4
    return s
rows.sort(key=lambda r:(-score(r), r[0]))

with open(f"{ARCH}/diff/net-new-PATHS-honest.tsv","w") as fh:
    fh.write("score\tpath_template\tn_query_variants\tfunctional_params\tall_params(sample)\texample\n")
    for r in rows:
        base,cnt,fp,allp,ex=r
        fh.write(f"{score(r)}\t{base}\t{cnt}\t{','.join(fp) or '-'}\t{','.join(allp[:12])}\t{ex}\n")

# lang-dedup display
seen=set(); disp=[]
for r in rows:
    k=re.sub(r"\{lang\}","",r[0])
    if k in seen: continue
    seen.add(k); disp.append(r)
print(f"[*] census known path-shapes: {len(known)}",file=sys.stderr)
print(f"[*] net-new interesting PATHS (query-stripped, census-filtered): {len(rows)}  lang-deduped: {len(disp)}",file=sys.stderr)
print("=== HONEST NET-NEW functional PATHS (lang-deduped) ===")
for r in disp:
    base,cnt,fp,allp,ex=r
    print(f"{score(r)}\t{base}\tfuncparams=[{','.join(fp) or '-'}]\tvariants={cnt}")
