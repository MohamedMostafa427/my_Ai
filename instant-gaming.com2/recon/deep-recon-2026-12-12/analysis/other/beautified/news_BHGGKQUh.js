import {
 B as e,
 Dt as t,
 G as n,
 L as r,
 Pt as i,
 R as a,
 gt as o,
 lt as s,
 rn as c,
 st as l,
 z as u
} from "./Bz8yU5al.js";
import {
 ct as d
} from "./DSxfzGzR.js";
import {
 j as f,
 r as p,
 t as m
} from "./DXb2zgSG.js";
import {
 n as h,
 t as g
} from "./qCiR3Eb8.js";
var _ = {
  id: `news-reviews`,
  class: `search`
 },
 v = {
  key: 0,
  class: `icon-loading icon-m`
 },
 y = {
  key: 1,
  class: `search-content`
 },
 b = {
  key: 2,
  class: `noresult-browse`
 },
 x = Object.assign({
  name: `ReviewsPage`
 }, {
  __name: `reviews`,
  setup(x) {
   let S = d(),
    {
     t: C
    } = p(),
    {
     getAPIUrl: w
    } = m(),
    T = t([]),
    E = t(null),
    D = t(1),
    O = t(!1);
   o(() => S.query.page, () => {
    k(S.query.page)
   }), l(() => {
    let e = `page` in S.query && !isNaN(parseInt(S.query.page)) ? parseInt(S.query.page) : null;
    k(e !== null && e > 0 ? e : 1)
   });
   async function k(e) {
    if (O.value) return !1;
    O.value = !0;
    let t = `reviews`;
    e !== 1 && (t += `?page=${e}`), await f(w(t), `$vuKOx7PUIh`).then(t => {
     let {
      data: n
     } = t;
     T.value = n.value.content.reviews, E.value = n.value.content.totalPageCount, D.value = parseInt(e), O.value = !1
    })
   }
   return (t, o) => {
    let l = h,
     d = g;
    return s(), e(`div`, _, [i(O) ? (s(), e(`div`, v)) : u(``, !0), !i(O) && i(T).length > 0 ? (s(), e(`div`, y, [n(l, {
     hits: i(T),
     "container-title": i(C)(`_NEWSHOME_LAST_REVIEWS_`)
    }, null, 8, [`hits`, `container-title`]), i(E) > 1 ? (s(), a(d, {
     key: 0,
     page: i(D),
     "nb-pages": i(E)
    }, null, 8, [`page`, `nb-pages`])) : u(``, !0)])) : !i(O) && i(T).length === 0 ? (s(), e(`div`, b, [o[0] ||= r(`div`, {
     class: `icon-search icon-l`
    }, null, -1), r(`h3`, null, c(i(C)(`_NEWS_SEARCH_NO_RESULT_TITLE_`)), 1), r(`span`, null, c(i(C)(`_NEWS_SEARCH_NO_RESULT_`)), 1)])) : u(``, !0)])
   }
  }
 });
export {
 x as
 default
};