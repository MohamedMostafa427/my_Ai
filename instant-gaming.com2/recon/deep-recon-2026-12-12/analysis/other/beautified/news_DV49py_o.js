import {
 B as e,
 G as t,
 L as n,
 Pt as r,
 R as i,
 gt as a,
 lt as o,
 rn as s,
 st as c,
 z as l
} from "./Bz8yU5al.js";
import {
 D as u,
 ct as d
} from "./DSxfzGzR.js";
import {
 r as f
} from "./DXb2zgSG.js";
import {
 t as p
} from "./jQmijgDn.js";
import {
 n as m,
 t as h
} from "./qCiR3Eb8.js";
var g = {
  id: `news-search`,
  class: `search`
 },
 _ = {
  key: 0,
  class: `icon-loading icon-m`
 },
 v = {
  key: 1,
  class: `search-content`
 },
 y = {
  key: 2,
  class: `noresult-browse`
 },
 b = Object.assign({
  name: `SearchPage`
 }, {
  __name: `search`,
  setup(b) {
   let x = d(),
    {
     t: S
    } = f(),
    {
     isSearchLoading: C,
     hits: w,
     nbPages: T,
     page: E,
     doSearch: D,
     pushQuery: O,
     searchQuery: k
    } = p();
   return a(() => x.query, () => {
    D(x.query.q, x.query.page)
   }), c(() => {
    if (!(`q` in x.query) || !(`page` in x.query)) return C.value = !0, O(``, 1), !1;
    D(x.query.q, x.query.page).then(() => {
     if (localStorage.getItem(`searchLocalStorage`) !== null) {
      let e = JSON.parse(localStorage.getItem(`searchLocalStorage`));
      window.history.state.forward !== null && e.query === x.query.q && e.page === x.query.page && setTimeout(() => {
       window.scrollTo(0, e.scrollY)
      }, 30), localStorage.removeItem(`searchLocalStorage`)
     }
    })
   }), u(() => {
    k.value = ``, localStorage.setItem(`searchLocalStorage`, JSON.stringify({
     query: x.query.q,
     page: x.query.page,
     scrollY: window.scrollY
    }))
   }), (a, c) => {
    let u = m,
     d = h;
    return o(), e(`div`, g, [r(C) ? (o(), e(`div`, _)) : r(w).length > 0 ? (o(), e(`div`, v, [t(u, {
     hits: r(w)
    }, null, 8, [`hits`]), r(T) > 1 ? (o(), i(d, {
     key: 0,
     page: r(E),
     "nb-pages": r(T)
    }, null, 8, [`page`, `nb-pages`])) : l(``, !0)])) : (o(), e(`div`, y, [c[0] ||= n(`div`, {
     class: `icon-search icon-l`
    }, null, -1), n(`h3`, null, s(r(S)(`_NEWS_SEARCH_NO_RESULT_TITLE_`)), 1), n(`span`, null, s(r(S)(`_NEWS_SEARCH_NO_RESULT_`)), 1)]))])
   }
  }
 });
export {
 b as
 default
};