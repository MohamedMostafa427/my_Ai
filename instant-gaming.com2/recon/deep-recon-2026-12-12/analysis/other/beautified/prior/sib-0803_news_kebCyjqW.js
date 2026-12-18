import {
 _ as $
} from "./DdCdkcpR.js";
import {
 n as g,
 D as C,
 c as a,
 o as s,
 y as p,
 h as n,
 t as m,
 F as x,
 B as S,
 x as w,
 f as B,
 a as u,
 z as y,
 C as T
} from "#entry";
import {
 u as P
} from "./DxyX-pfX.js";
const A = {
  class: "search-container listing-news listing-vertical"
 },
 q = {
  key: 0
 },
 O = {
  __name: "SearchContainer",
  props: {
   hits: {
    type: Array,
    required: !1,
    default: null
   },
   containerTitle: {
    type: String,
    required: !1,
    default: null
   },
   isStoriesContainer: {
    type: Boolean,
    required: !1,
    default: !1
   }
  },
  setup(f) {
   const v = f;
   g();
   const {
    hits: l,
    containerTitle: c,
    isStoriesContainer: i
   } = C(v);
   return (e, k) => {
    const _ = $;
    return s(), a("div", A, [n(c) !== null ? (s(), a("h1", q, m(n(c)), 1)) : p("", !0), n(l).length > 0 ? (s(!0), a(x, {
     key: 1
    }, S(n(l), (d, h) => (s(), w(_, {
     key: h,
     article: d,
     "can-display-video": !0
    }, null, 8, ["article"]))), 128)) : p("", !0)])
   }
  }
 },
 D = ["aria-label"],
 N = {
  class: "pagination"
 },
 V = {
  key: 0
 },
 z = ["onClick"],
 E = {
  key: 1
 },
 F = {
  key: 1
 },
 Q = {
  __name: "SearchPaginator",
  props: {
   nbPages: {
    type: Number,
    default: 10
   },
   page: {
    type: Number
   }
  },
  setup(f) {
   const v = f,
    {
     pushQuery: l
    } = P(),
    {
     t: c
    } = g(),
    {
     nbPages: i,
     page: e
    } = C(v),
    k = B(() => {
     let t = [];
     return i.value <= 1 || (e.value > 1 && (e.value > 2 && (t.push(1), e.value > 3 && t.push("...")), t.push(e.value - 1)), t.push(e.value), e.value < i.value && (t.push(e.value + 1), e.value < i.value - 2 && t.push("..."), e.value < i.value - 1 && t.push(i.value))), t
    });

   function _() {
    e.value !== 1 && l(null, e.value - 1)
   }

   function d(t) {
    l(null, t)
   }

   function h() {
    e.value !== i.value && l(null, e.value + 1)
   }
   return (t, r) => (s(), a("nav", {
    "aria-label": n(c)("_MENU_NAV_PAGINATION_"),
    class: "search-pagination"
   }, [u("ol", N, [n(e) !== 1 ? (s(), a("li", V, [u("a", {
    class: "arrow left",
    onClick: r[0] || (r[0] = y(o => _(), ["prevent"]))
   }, [...r[2] || (r[2] = [u("div", {
    class: "icon-arrow icon-xs"
   }, null, -1)])])])) : p("", !0), (s(!0), a(x, null, S(n(k), o => (s(), a("li", {
    class: T(["section-item", {
     selected: o === n(e),
     dotted: o === "..."
    }])
   }, [o !== n(e) && o !== "..." ? (s(), a("a", {
    key: 0,
    onClick: y(I => d(o), ["prevent"])
   }, m(o), 9, z)) : (s(), a("span", E, m(o), 1))], 2))), 256)), n(e) !== n(i) ? (s(), a("li", F, [u("a", {
    class: "arrow right",
    onClick: r[1] || (r[1] = y(o => h(), ["prevent"]))
   }, [...r[3] || (r[3] = [u("div", {
    class: "icon-arrow icon-xs"
   }, null, -1)])])])) : p("", !0)])], 8, D))
  }
 };
export {
 O as _, Q as a
};