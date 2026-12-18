// POST form-encoded to a same-origin path; fields = array of [key,value] pairs (keeps order, allows k[] repeats)
const igqa = async (path, fields, opts = {}) => {
  const usid = document.querySelector('meta[name="ig-usid"]').content;
  const body = new URLSearchParams();
  for (const [k, v] of fields) body.append(k, v);
  if (!opts.noUsid) body.append('usid', usid);
  const t0 = performance.now();
  const r = await fetch(path, { method: 'POST', credentials: 'include',
    headers: { 'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8',
               'X-Requested-With': 'XMLHttpRequest', ...(opts.headers || {}) }, body });
  const txt = await r.text();
  const out = { status: r.status, ms: Math.round(performance.now() - t0), len: txt.length,
                ct: r.headers.get('content-type'), body: txt.slice(0, 800) };
  console.log('[IGQA]', path, JSON.stringify(fields), out); return out;
};
// GET a page and print the RAW html window after an anchor regex (raw = entities NOT decoded)
const igqaRead = async (path, anchorRe, win = 600) => {
  const h = await (await fetch(path, { credentials: 'include' })).text();
  const i = h.search(anchorRe);
  const s = i < 0 ? '(anchor not found)' : h.slice(i, i + win);
   return { len: h.length, s };
};
