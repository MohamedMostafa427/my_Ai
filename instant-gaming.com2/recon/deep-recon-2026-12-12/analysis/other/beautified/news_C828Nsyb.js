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
 t as h
} from "./jQmijgDn.js";
import {
 n as g,
 t as _
} from "./qCiR3Eb8.js";
var v = {
  id: `news-stories`,
  class: `search`
 },
 y = {
  key: 0,
  class: `icon-loading icon-m`
 },
 b = {
  key: 1,
  class: `search-content`
 },
 x = {
  key: 2,
  class: `noresult-browse`
 },
 S = Object.assign({
  name: `StoriesPage`
 }, {
  __name: `stories`,
  setup(S) {
   let C = d(),
    {
     t: w
    } = p(),
    {
     getAPIUrl: T
    } = m(),
    {
     pushQuery: E
    } = h(),
    D = t([]),
    O = t(null),
    k = t(1),
    A = t(!1);
   o(() => C.query.page, () => {
    j(C.query.page)
   }), l(() => {
    let e = `page` in C.query && !isNaN(parseInt(C.query.page)) ? parseInt(C.query.page) : null,
     t = 1;
    e === null || e <= 0 ? E(null, t) : t = e, j(t)
   });
   async function j(e) {
    if (A.value) return !1;
    A.value = !0;
    let t = `stories`;
    e !== 1 && (t += `?page=${e}`), await f(T(t), `$rTysWCDBYq`).then(t => {
     let {
      data: n
     } = t;
     D.value = n.value.content.stories, O.value = n.value.content.totalPageCount, k.value = parseInt(e), A.value = !1
    })
   }
   return (t, o) => {
    let l = g,
     d = _;
    return s(), e(`div`, v, [i(A) ? (s(), e(`div`, y)) : u(``, !0), !i(A) && i(D).length > 0 ? (s(), e(`div`, b, [n(l, {
     hits: i(D),
     "container-title": i(w)(`_NEWSHOME_LAST_STORIES_`)
    }, null, 8, [`hits`, `container-title`]), i(O) > 1 ? (s(), a(d, {
     key: 0,
     page: i(k),
     "nb-pages": i(O)
    }, null, 8, [`page`, `nb-pages`])) : u(``, !0)])) : !i(A) && i(D).length === 0 ? (s(), e(`div`, x, [o[0] ||= r(`div`, {
     class: `icon-search icon-l`
    }, null, -1), r(`h3`, null, c(i(w)(`_NEWS_SEARCH_NO_RESULT_TITLE_`)), 1), r(`span`, null, c(i(w)(`_NEWS_SEARCH_NO_RESULT_`)), 1)])) : u(``, !0)])
   }
  }
 });
export {
 S as
 default
};