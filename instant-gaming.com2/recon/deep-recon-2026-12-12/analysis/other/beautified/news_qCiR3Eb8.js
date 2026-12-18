import {
 t as e
} from "./B0BJBb9y.js";
import {
 B as t,
 I as n,
 L as r,
 Mt as i,
 Pt as a,
 R as o,
 ft as s,
 k as c,
 lt as l,
 rn as u,
 tn as d,
 z as f
} from "./Bz8yU5al.js";
import {
 Rt as p
} from "./DSxfzGzR.js";
import {
 r as m
} from "./DXb2zgSG.js";
import {
 t as h
} from "./jQmijgDn.js";
var g = {
  class: `search-container listing-news listing-vertical`
 },
 _ = {
  key: 0
 },
 v = {
  __name: `SearchContainer`,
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
  setup(n) {
   let r = n,
    {
     t: d
    } = m(),
    {
     hits: p,
     containerTitle: h,
     isStoriesContainer: v
    } = i(r);
   return (n, r) => {
    let i = e;
    return l(), t(`div`, g, [a(h) === null ? f(``, !0) : (l(), t(`h1`, _, u(a(h)), 1)), a(p).length > 0 ? (l(!0), t(c, {
     key: 1
    }, s(a(p), (e, t) => (l(), o(i, {
     key: t,
     article: e,
     "can-display-video": !0
    }, null, 8, [`article`]))), 128)) : f(``, !0)])
   }
  }
 },
 y = [`aria-label`],
 b = {
  class: `pagination`
 },
 x = {
  key: 0
 },
 S = [`onClick`],
 C = {
  key: 1
 },
 w = {
  __name: `SearchPaginator`,
  props: {
   nbPages: {
    type: Number,
    default: 10
   },
   page: {
    type: Number
   }
  },
  setup(e) {
   let o = e,
    {
     pushQuery: g
    } = h(),
    {
     t: _
    } = m(),
    {
     nbPages: v,
     page: w
    } = i(o),
    T = n(() => {
     let e = [];
     return v.value <= 1 ? e : (w.value > 1 && (w.value > 2 && (e.push(1), w.value > 3 && e.push(`...`)), e.push(w.value - 1)), e.push(w.value), w.value < v.value && (e.push(w.value + 1), w.value < v.value - 2 && e.push(`...`), w.value < v.value - 1 && e.push(v.value)), e)
    });

   function E() {
    w.value !== 1 && g(null, w.value - 1)
   }

   function D(e) {
    g(null, e)
   }

   function O() {
    w.value !== v.value && g(null, w.value + 1)
   }
   return (e, n) => (l(), t(`nav`, {
    "aria-label": a(_)(`_MENU_NAV_PAGINATION_`),
    class: `search-pagination`
   }, [r(`ol`, b, [a(w) === 1 ? f(``, !0) : (l(), t(`li`, x, [r(`a`, {
    class: `button button-m button-back button-round button-secondary`,
    onClick: n[0] ||= p(e => E(), [`prevent`])
   }, [...n[2] ||= [r(`div`, {
    class: `icon-arrow icon-xs`
   }, null, -1)]])])), (l(!0), t(c, null, s(a(T), e => (l(), t(`li`, {
    class: d(e === `...` ? `dotted` : `section-item`)
   }, [e !== a(w) && e !== `...` ? (l(), t(`a`, {
    key: 0,
    onClick: p(t => D(e), [`prevent`]),
    class: `button button-m button-round button-secondary`
   }, u(e), 9, S)) : (l(), t(`span`, {
    key: 1,
    class: d([{
     "button button-m button-round button-secondary": e !== `...`,
     selected: e === a(w)
    }])
   }, u(e), 3))], 2))), 256)), a(w) === a(v) ? f(``, !0) : (l(), t(`li`, C, [r(`a`, {
    class: `button button-m button-round button-secondary`,
    onClick: n[1] ||= p(e => O(), [`prevent`])
   }, [...n[3] ||= [r(`div`, {
    class: `icon-arrow icon-xs`
   }, null, -1)]])]))])], 8, y))
  }
 };
export {
 v as n, w as t
};