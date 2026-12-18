import {
 Dt as e,
 Et as t
} from "./Bz8yU5al.js";
import {
 ct as n,
 lt as r,
 ot as i
} from "./DSxfzGzR.js";
import {
 j as a,
 lt as o,
 s,
 t as c
} from "./DXb2zgSG.js";

function l() {
 let {
  getAPIUrl: l
 } = c(), u = s(), d = r(), f = n(), p = o(`isSearchBarOpen`, () => !1), m = o(`searchQuery`, () => f.query.q || ``), h = t([]), g = e(0), _ = e(1), v = e(!1), y = 0;
 async function b(e, t) {
  let n = ++y;
  e ||= ``, t = parseInt(t) || 1, v.value = !0, m.value !== e && (m.value = e);
  let r = `articles/search?query=${encodeURIComponent(e)}&page=${t}`;
  return await a(l(r), `$jupFcJbHCf`).then(e => {
   if (n !== y) return;
   let t = e.data.value?.content ?? {};
   for (; h.length > 0;) h.pop();
   for (let e of t.hits ?? []) h.push(e);
   g.value = t.nbPages ?? 0, _.value = (t.page ?? 0) + 1
  }).finally(() => {
   n === y && (v.value = !1)
  })
 }

 function x(e = null, t = null) {
  e === null && (e = f.query.q), t === null && (t = f.query.page), d.push({
   query: {
    q: e,
    page: t
   }
  })
 }

 function S(e) {
  i({
   path: u({
    name: `search`
   }),
   query: {
    q: e,
    page: 1
   }
  })
 }
 return {
  redirectToSearch: S,
  isSearchLoading: v,
  isSearchBarOpen: p,
  hits: h,
  nbPages: g,
  page: _,
  doSearch: b,
  pushQuery: x,
  searchQuery: m
 }
}
export {
 l as t
};