import {
 j as P,
 I as d,
 ac as b,
 M as j,
 m as i,
 r as w,
 p as c,
 ad as O
} from "#entry";
import {
 u as Q
} from "./DvLpOZga.js";

function B() {
 const {
  getAPIUrl: h
 } = P(), f = d(), p = b(), u = j(), v = i("isSearchBarOpen", () => !1), r = i("searchQuery", () => u.query.q || ""), s = w([]), o = c(0), l = c(1), n = c(!1);
 async function g(e, a) {
  if (n.value) return !1;
  for (n.value = !0; s.length > 0;) s.pop();
  return r.value !== e && (r.value = e), await Q(h(`articles/search?query=${e}&page=${a}`), "$ZPwa_9WWW_").then(m => {
   let {
    data: t
   } = m;
   if (typeof t.value.content == "object" && Object.keys(t.value.content).length > 0) {
    for (const q of t.value.content.hits) s.push(q);
    o.value = t.value.content.nbPages, l.value = t.value.content.page + 1
   }
   n.value = !1
  })
 }

 function y(e = null, a = null) {
  e === null && (e = u.query.q), a === null && (a = u.query.page), p.push({
   query: {
    q: e,
    page: a
   }
  })
 }

 function S(e) {
  O({
   path: f({
    name: "search"
   }),
   query: {
    q: e,
    page: 1
   }
  })
 }
 return {
  redirectToSearch: S,
  isSearchLoading: n,
  isSearchBarOpen: v,
  hits: s,
  nbPages: o,
  page: l,
  doSearch: g,
  pushQuery: y,
  searchQuery: r
 }
}
export {
 B as u
};