#!/usr/bin/env python3
"""V2: archive URL delta + route-template diff + segment-aware hunt-interest ranking.
Normalizes BOTH fresh and baseline URLs with the SAME normalizer. Pure stdlib, run -I."""
import json, os, re, sys, glob
from urllib.parse import urlsplit, parse_qsl

ARCH = "/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-14/passive/archive"
RAW = f"{ARCH}/raw"; DIFFD = f"{ARCH}/diff"
os.makedirs(DIFFD, exist_ok=True)
BASELINES = [
    "/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-12/passive/archive/archive-urls-merged.txt",
    "/home/turb0/Targets/instant-gaming.com2/recon/deep-recon-2026-12-12/round2/census/net-new-urls.txt",
]

UUID = re.compile(r"^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$")
HEXTOK = re.compile(r"^[0-9a-fA-F]{16,}$")
B64 = re.compile(r"^[A-Za-z0-9_-]{24,}$")
NUM = re.compile(r"^\d+$")
IDSLUG = re.compile(r"^(\d{2,})-(.+)$")
GAMER = re.compile(r"^gamer-[0-9a-fA-F]+$")
TWO = re.compile(r"^[a-z]{2}$")
# functional multiword routes to KEEP literal (not collapse as content slug)
FUNC_KEEP = {
 "create-an-account","lost-password","my-account","passwort-vergessen","crea-tu-cuenta",
 "meine-bestellungen","mon-compte","mes-commandes","my-orders","sign-in","create-account",
 "reset-password","change-password","two-factor","gift-card","gift-cards","my-wallet",
 "my-games","order-history","twitch_oauth_callback","twitter_oauth_callback","fetch_media_from_s3",
 "well-known",".well-known","create-an","i-tuoi-giochi","le-mie-attivita",
}
# content dirs whose trailing wordy segment is a title/slug -> collapse
CONTENT_DIRS = {"publishers","developers","discover","decouvrir","descubre","entdecken","esplora",
 "explorar","editores","editori","herausgeber","developpeurs","desenvolvedores","editeurs",
 "games","game","buy","acheter","comprar","kaufen","acquista","series","franchise","saga",
 "tag","tags","genre","genres","platform","category","categories","collection"}

def seg_norm(seg, i, segs):
    s = seg
    if s == "": return s
    low = s.lower()
    if i == 0 and TWO.match(low): return "{lang}"
    if GAMER.match(s): return "{handle}"
    if UUID.match(s): return "{uuid}"
    if NUM.match(s): return "{id}"
    if HEXTOK.match(s): return "{hex}"
    if IDSLUG.match(s): return "{id}-{slug}"
    prev = segs[i-1].lower() if i > 0 else ""
    if prev in ("igr","user","giveaway","u","profile","gamer"): return "{handle}"
    if low in FUNC_KEEP: return s
    # content-dir trailing slug
    if prev in CONTENT_DIRS and "-" in s and not NUM.match(s): return "{slug}"
    # generic content slug: 3+ kebab parts, or very long, or opaque b64-ish
    if s.count("-") >= 3: return "{slug}"
    if len(s) > 28 and re.search(r"[a-z]", low): return "{slug}"
    if B64.match(s) and not re.search(r"[a-z]{4,}", low.replace('-','').replace('_','')): return "{token}"
    return s

def normalize(url):
    try: u = urlsplit(url.strip())
    except Exception: return None, None
    host = (u.hostname or "").lower()
    if not host: return None, None
    segs = u.path.strip("/").split("/") if u.path.strip("/") else []
    npath = "/" + "/".join(seg_norm(s,i,segs) for i,s in enumerate(segs))
    npath = re.sub(r"/{2,}","/",npath)
    if len(npath) > 1: npath = npath.rstrip("/")
    keys = sorted({k for k,_ in parse_qsl(u.query, keep_blank_values=True)})
    return host, host + npath + (("?"+"&".join(keys)) if keys else "")

def tokens(template):
    """path segments (incl placeholders) + query keys, lowercased."""
    hostpath, _, q = template.partition("?")
    segs = hostpath.split("/")[1:]  # drop host
    ql = [k.lower() for k in q.split("&")] if q else []
    return [s.lower() for s in segs], ql, hostpath

# segment-aware categories (whole-token, kills substring FPs)
VERB_SEGS = {"do","exec","run","submit","send","create","update","delete","add","remove","set","process","participate","exportcatalog","logout","login","register"}
API_SEGS = {"api","rest","graphql","xhr","ajax","gql","rpc"}
ADMIN_SEGS = {"admin","internal","debug","staging","manage","dashboard","console","backend","igr","sysadmin","administrator","adminer","phpmyadmin"}
AUTH_SEGS = {"oauth","sso","callback","webhook","login","signin","sign-in","auth","logout","session","token","reset","lost-password","passwort-vergessen","twitch_oauth_callback","twitter_oauth_callback","connect","discord","twitter","twitch","steam","facebook","google","apple"}
AUTH_KEYS = {"token","ba_token","contest_key","oauth_token","oauth_verifier","auth_twitter","auth_twitter_cb","session","code","state","access_token","id_token","jwt","api_key","apikey","key","secret","partner_tw","showloginbox","afterlogin"}
FILE_SEGS = {"upload","import","export","download","media","file","attachment","files","uploads","fetch_media_from_s3","csv"}
CONFIG_SUFFIX = (".json",".yaml",".yml",".map",".env",".xml",".ini",".conf",".bak",".config",".txt~",".old",".sql",".zip",".tar",".gz")
CONFIG_SEGS = {"well-known",".well-known","manifest","config","configuration","swagger","openapi","actuator","graphiql"}
REDIR_KEYS = {"redirect","r_url","r_ref","return","returnurl","next","continue","callback","cancel_order","url","dest","destination","goto","redirect_uri","redir","back"}
PAY_SEGS = {"payment","bezahlung","pagamento","paiement","pago","checkout","order","orders","wallet","refund","coupon","gift","preorder","preorders","giveaway","cart","panier","basket","pay","billing","invoice","subscription"}

WEIGHT = {"verb":5,"api":5,"admin":6,"authtok":5,"config":5,"fileop":4,"idbearing":2,"redirect":3,"payment":3}

def categorize(template):
    segs, qk, hostpath = tokens(template)
    segset = set(segs); qset = set(qk)
    cats = []
    getx = any(re.match(r"get[a-z0-9]+$", s) and len(s) > 4 for s in segs) or "getdatalayer" in segset
    if segset & VERB_SEGS or "process" in qset or "action" in qset or "action2" in qset or getx: cats.append("verb")
    if segset & API_SEGS or getx or any(s.endswith(".json") for s in segs) or re.search(r"(^|/)v\d+(/|$)", hostpath): cats.append("api")
    if segset & ADMIN_SEGS or any(s.startswith("_") and len(s)>1 for s in segs): cats.append("admin")
    if segset & AUTH_SEGS or qset & AUTH_KEYS: cats.append("authtok")
    if segset & CONFIG_SEGS or any(s.endswith(CONFIG_SUFFIX) for s in segs): cats.append("config")
    if segset & FILE_SEGS: cats.append("fileop")
    if re.search(r"\{(id|uuid|hex|token|handle)\}", template): cats.append("idbearing")
    if qset & REDIR_KEYS or "redirect" in segset: cats.append("redirect")
    if segset & PAY_SEGS: cats.append("payment")
    score = sum(WEIGHT[c] for c in cats)
    if "?" in template: score += min(template.count("&")+1, 4)
    return cats, score

def load_fresh():
    urls=set(); meta={}; files=[]
    for fp in sorted(glob.glob(f"{RAW}/cdx-*.txt")):
        if fp.endswith(".err"): continue
        files.append(os.path.basename(fp))
        for line in open(fp,encoding="utf-8",errors="replace"):
            line=line.rstrip("\n")
            if not line or line[0]=="<": continue
            p=line.split(" "); u=p[0]
            if not u.startswith("http"): continue
            urls.add(u)
            if len(p)>=4: meta.setdefault(u,(p[2],p[3]))
    for fp in sorted(glob.glob(f"{RAW}/urlscan-*.json")):
        files.append(os.path.basename(fp))
        try: d=json.load(open(fp,encoding="utf-8",errors="replace"))
        except Exception: continue
        for r in d.get("results",[]):
            for k in ("page","task"):
                v=(r.get(k) or {}).get("url")
                if v: urls.add(v)
    for fp in sorted(glob.glob(f"{RAW}/gau*.txt")):
        if fp.endswith(".err"): continue
        files.append(os.path.basename(fp))
        for line in open(fp,encoding="utf-8",errors="replace"):
            line=line.strip()
            if line.startswith("http"): urls.add(line)
    return urls, meta, sorted(set(files))

def load_base():
    s=set()
    for fp in BASELINES:
        if not os.path.exists(fp): continue
        for line in open(fp,encoding="utf-8",errors="replace"):
            line=line.strip()
            if line.startswith("http"): s.add(line)
    return s

def main():
    fresh,meta,files = load_fresh()
    base = load_base()
    base_tpl=set()
    for u in base:
        _,t=normalize(u)
        if t: base_tpl.add(t)
    netnew_urls = fresh - base
    fresh_tpl={}
    for u in fresh:
        h,t=normalize(u)
        if not t: continue
        d=fresh_tpl.get(t)
        if d is None: d={"count":0,"hosts":set(),"st":{},"mm":{},"ex":u,"nn":0}; fresh_tpl[t]=d
        d["count"]+=1; d["hosts"].add(h)
        if u in netnew_urls: d["nn"]+=1
        st,mm=meta.get(u,("",""))
        if st: d["st"][st]=d["st"].get(st,0)+1
        if mm: d["mm"][mm]=d["mm"].get(mm,0)+1
    netnew_tpl={t:d for t,d in fresh_tpl.items() if t not in base_tpl}

    open(f"{DIFFD}/net-new-urls.txt","w").write("\n".join(sorted(netnew_urls))+"\n")
    open(f"{DIFFD}/net-new-templates.txt","w").write("\n".join(sorted(netnew_tpl))+"\n")

    rows=[]
    for t,d in netnew_tpl.items():
        cats,score=categorize(t)
        host=t.split("/",1)[0]
        rows.append((score,t,cats,d["count"],d["nn"],d["st"],d["mm"],host,d["ex"]))
    rows.sort(key=lambda r:(-r[0],r[1]))
    with open(f"{DIFFD}/net-new-routes-ranked.tsv","w") as fh:
        fh.write("score\ttemplate\tcats\turls\tnet_new_urls\tstatuses\tmimes\thost\texample_url\n")
        for sc,t,cats,cnt,nn,st,mm,host,ex in rows:
            fh.write(f"{sc}\t{t}\t{'|'.join(cats)}\t{cnt}\t{nn}\t{','.join(f'{k}:{v}' for k,v in sorted(st.items()))}\t{','.join(f'{k}:{v}' for k,v in sorted(mm.items()))}\t{host}\t{ex}\n")
    interesting=[r for r in rows if r[0]>0]
    with open(f"{DIFFD}/net-new-routes-interesting.tsv","w") as fh:
        fh.write("score\ttemplate\tcats\turls\tnet_new_urls\thost\texample_url\n")
        for sc,t,cats,cnt,nn,st,mm,host,ex in interesting:
            fh.write(f"{sc}\t{t}\t{'|'.join(cats)}\t{cnt}\t{nn}\t{host}\t{ex}\n")

    jsu=sorted(u for u in netnew_urls if u.lower().split("?")[0].endswith((".js",".mjs")))
    open(f"{DIFFD}/net-new-js-urls.txt","w").write("\n".join(jsu)+"\n")
    params={}
    for u in netnew_urls:
        try: q=urlsplit(u).query
        except Exception: continue
        for k,_ in parse_qsl(q,keep_blank_values=True): params[k]=params.get(k,0)+1
    with open(f"{DIFFD}/net-new-params.tsv","w") as fh:
        fh.write("param\tcount\n")
        for k,v in sorted(params.items(),key=lambda x:(-x[1],x[0])): fh.write(f"{k}\t{v}\n")

    hosts={}
    for u in fresh:
        h=urlsplit(u).hostname
        if h: hosts[h]=hosts.get(h,0)+1
    bh=set(urlsplit(u).hostname for u in base)
    # in-scope host filter for net-new hosts
    IGSCOPE=re.compile(r"(instant-gaming\.com|igstaff\.com|ig\.team|gaming-cdn\.com|fb-analytics\.com)$")
    netnew_hosts_all=sorted(set(hosts)-bh)
    netnew_hosts_inscope=[h for h in netnew_hosts_all if IGSCOPE.search(h)]
    fresh_hosts_inscope=sorted(h for h in hosts if IGSCOPE.search(h))

    # by-host interesting counts
    byhost={}
    for sc,t,cats,cnt,nn,st,mm,host,ex in interesting:
        byhost[host]=byhost.get(host,0)+1

    summary={
      "fresh_distinct_urls":len(fresh),"baseline_distinct_urls":len(base),
      "net_new_urls":len(netnew_urls),"fresh_templates":len(fresh_tpl),
      "baseline_templates":len(base_tpl),"net_new_templates":len(netnew_tpl),
      "net_new_templates_interesting":len(interesting),"net_new_js_urls":len(jsu),
      "net_new_params":len(params),"fresh_hosts":len(hosts),
      "fresh_hosts_inscope":fresh_hosts_inscope,
      "net_new_hosts_inscope":netnew_hosts_inscope,
      "net_new_hosts_offscope_count":len(netnew_hosts_all)-len(netnew_hosts_inscope),
      "interesting_by_host":dict(sorted(byhost.items(),key=lambda x:-x[1])),
      "source_files":files,
    }
    json.dump(summary,open(f"{DIFFD}/summary.json","w"),indent=1)
    print(json.dumps(summary,indent=1))
    # also dump top-40 interesting, deduped by lang-variant
    print("\n=== TOP 60 net-new interesting (score>=5) ===", file=sys.stderr)
    seen=set(); shown=0
    for sc,t,cats,cnt,nn,st,mm,host,ex in interesting:
        if sc<5: break
        key=re.sub(r"\{lang\}","",t)
        if key in seen: continue
        seen.add(key)
        print(f"{sc}\t{'|'.join(cats):28}\t{t}", file=sys.stderr); shown+=1
        if shown>=60: break

if __name__=="__main__": main()
