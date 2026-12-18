import {
 _ as v,
 a as E
} from "./kebCyjqW.js";
import {
 M as N,
 n as P,
 j as k,
 p as c,
 e as q,
 q as C,
 c as i,
 y as g,
 h as e,
 b as I,
 x as L,
 a as m,
 t as f,
 o
} from "#entry";
import {
 u as O
} from "./DxyX-pfX.js";
import {
 u as R
} from "./DvLpOZga.js";
import "./DdCdkcpR.js";
import "./Cl6kmAhr.js";
import "./j1fBrAyu.js";
const T = {
  id: "news-stories",
  class: "search"
 },
 b = {
  key: 0,
  class: "icon-loading icon-m"
 },
 w = {
  key: 1,
  class: "search-content"
 },
 A = {
  key: 2,
  class: "noresult-browse"
 },
 Q = Object.assign({
  name: "StoriesPage"
 }, {
  __name: "stories",
  setup(B) {
   const n = N(),
    {
     t: u
    } = P(),
    {
     getAPIUrl: S
    } = k(),
    {
     pushQuery: y
    } = O(),
    r = c([]),
    _ = c(null),
    d = c(1),
    a = c(!1);
   q(() => n.query.page, () => {
    h(n.query.page)
   }), C(() => {
    let s = "page" in n.query && !isNaN(parseInt(n.query.page)) ? parseInt(n.query.page) : null,
     t = 1;
    s === null || s <= 0 ? y(null, t) : t = s, h(t)
   });
   async function h(s) {
    if (a.value) return !1;
    a.value = !0;
    let t = "stories";
    s !== 1 && (t += `?page=${s}`), await R(S(t), "$QYPDOLJ1Wd").then(p => {
     let {
      data: l
     } = p;
     r.value = l.value.content.stories, _.value = l.value.content.totalPageCount, d.value = parseInt(s), a.value = !1
    })
   }
   return (s, t) => {
    const p = v,
     l = E;
    return o(), i("div", T, [e(a) ? (o(), i("div", b)) : g("", !0), !e(a) && e(r).length > 0 ? (o(), i("div", w, [I(p, {
     hits: e(r),
     "container-title": e(u)("_NEWSHOME_LAST_STORIES_")
    }, null, 8, ["hits", "container-title"]), e(_) > 1 ? (o(), L(l, {
     key: 0,
     page: e(d),
     "nb-pages": e(_)
    }, null, 8, ["page", "nb-pages"])) : g("", !0)])) : !e(a) && e(r).length === 0 ? (o(), i("div", A, [t[0] || (t[0] = m("div", {
     class: "icon-search icon-l"
    }, null, -1)), m("h3", null, f(e(u)("_NEWS_SEARCH_NO_RESULT_TITLE_")), 1), m("span", null, f(e(u)("_NEWS_SEARCH_NO_RESULT_")), 1)])) : g("", !0)])
   }
  }
 });
export {
 Q as
 default
};