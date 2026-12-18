import {
 i as e,
 t
} from "./B0BJBb9y.js";
import {
 B as n,
 Dt as r,
 G as i,
 I as a,
 L as o,
 Mt as s,
 Pt as c,
 R as l,
 W as u,
 _t as d,
 at as f,
 ft as p,
 it as m,
 k as h,
 lt as g,
 nt as _,
 rn as v,
 st as y,
 tn as b,
 tt as ee,
 vt as x,
 z as S
} from "./Bz8yU5al.js";
import {
 Rt as C,
 ct as te
} from "./DSxfzGzR.js";
import {
 i as w,
 j as T,
 lt as E,
 n as D,
 o as O,
 r as k,
 s as A,
 t as j
} from "./DXb2zgSG.js";
import {
 n as M,
 o as N,
 s as P,
 u as F
} from "#entry";
import {
 t as I
} from "./D09TRy2m.js";
import {
 t as L
} from "./DKXZ0Tmo.js";
var R = {
  class: `highlighted-container`
 },
 z = {
  class: `listing-news listing-slider listing-horizontal`
 },
 B = {
  __name: `HomeBreakingNews`,
  props: [`content`],
  setup(e) {
   let {
    t: r
   } = k(), {
    content: i
   } = s(e);
   return (e, a) => {
    let s = t;
    return g(), n(`section`, R, [o(`h1`, null, v(c(r)(`_NEWSHOME_HIGHLIGHTED_`)), 1), o(`div`, z, [(g(!0), n(h, null, p(c(i), (e, t) => (g(), l(s, {
     key: t,
     article: e,
     "can-display-video": !1
    }, null, 8, [`article`]))), 128))])])
   }
  }
 };

function V() {
 let e = E(`canShowBreakingNews`, () => !0);

 function t(t) {
  typeof t == `boolean` && (e.value = t)
 }
 return {
  canShowBreakingNews: e,
  setCanShowBreakingNews: t
 }
}
var H = {
  key: 0
 },
 U = [`aria-label`],
 W = {
  class: `pagination`
 },
 G = {
  key: 0
 },
 K = [`onClick`],
 ne = {
  key: 1
 },
 q = {
  __name: `ListingContainer`,
  props: {
   content: {
    type: Array,
    required: !0
   },
   totalPageCount: {
    type: Number,
    required: !0
   },
   pageCountBySection: {
    type: Number,
    default: 5,
    required: !1
   },
   isEmbedToHome: {
    type: Boolean,
    default: !1,
    required: !1
   },
   type: {
    type: String,
    required: !0
   }
  },
  emits: [`sectionChange`],
  setup(e, {
   emit: i
  }) {
   let {
    getAPIUrl: u
   } = j(), {
    t: d
   } = k(), {
    setCanShowBreakingNews: x
   } = V(), {
    user: te,
    isUserLogged: w
   } = N(), {
    client: E
   } = P(), {
    content: D,
    totalPageCount: O,
    pageCountBySection: A,
    type: M
   } = s(e), F = r(1), I = r(1), L = !1, R = !0, z = null, B = r(null), q = i, J = Math.ceil(O.value / A.value), Y = a(() => [...D.value].sort((e, t) => e.published_at - t.published_at).find(e => {
    if (e.published_at > E.value.last_visit) return e
   }) ?? null), X = a(() => {
    let e = [];
    return J <= 1 ? e : (I.value > 1 && (I.value > 2 && (e.push(1), I.value > 3 && e.push(`...`)), e.push(I.value - 1)), e.push(I.value), I.value < J && (e.push(I.value + 1), I.value < J - 2 && e.push(`...`), I.value < J - 1 && e.push(J)), e)
   }), re = a(() => I.value > 1 || F.value === A.value && F.value < O.value);
   async function Z() {
    if (L || F.value === O.value) return !1;
    L = !0;
    let e = F.value + 1;
    await T(u(`articles/${M.value}?page=${e}`), `$e8NT4rScK2`).then(t => {
     let {
      data: n
     } = t;
     F.value = e, ae(n.value.content.latestNews), L = !1, F.value % A.value === 0 && (R = !1)
    }), await ee(), $()
   }

   function ie(e) {
    return Y.value !== null && typeof Y.value == `object` && `id` in Y.value && Y.value.id === e.id
   }

   function ae(e) {
    e.forEach(e => {
     D.value.push(e)
    })
   }

   function oe(e) {
    if (typeof e != `number`) return !1;
    Q(e)
   }

   function se() {
    if (I.value === 1) return !1;
    Q(I.value - 1)
   }

   function ce() {
    if (I.value === J) return !1;
    Q(I.value + 1)
   }

   function Q(e) {
    D.value.splice(0, D.value.length), I.value = e, F.value = (I.value - 1) * A.value, R = !0, x(e === 1), q(`sectionChange`, e), Z()
   }

   function $() {
    z !== null && B.value !== null && (z.unobserve(B.value), z.observe(B.value))
   }
   return y(() => {
    z = new IntersectionObserver(e => {
     e[0].isIntersecting && R && Z()
    }, {
     rootMargin: `0px 0px 100% 0px`
    }), $()
   }), _(() => {
    $()
   }), f(() => {
    z?.disconnect()
   }), m(() => {
    z?.disconnect()
   }), (e, r) => {
    let i = t;
    return g(), n(h, null, [(g(!0), n(h, null, p(c(D), (e, t) => (g(), l(i, {
     key: t,
     article: e,
     "can-display-video": !0,
     "can-show-separator": ie(e)
    }, null, 8, [`article`, `can-show-separator`]))), 128)), o(`div`, {
     ref_key: `loadMoreTrigger`,
     ref: B,
     class: `load-more-trigger`
    }, null, 512), c(L) ? (g(), n(`div`, H, v(c(d)(`_NEWS_LOADING_`)), 1)) : S(``, !0), c(re) ? (g(), n(`nav`, {
     key: 1,
     "aria-label": c(d)(`_MENU_NAV_PAGINATION_`)
    }, [o(`ol`, W, [c(I) === 1 ? S(``, !0) : (g(), n(`li`, G, [o(`a`, {
     class: `button button-m button-back button-round button-secondary`,
     onClick: r[0] ||= C(e => se(), [`prevent`])
    }, [...r[2] ||= [o(`div`, {
     class: `icon-arrow icon-xs`
    }, null, -1)]])])), (g(!0), n(h, null, p(c(X), e => (g(), n(`li`, {
     class: b(e === `...` ? `dotted` : `section-item`)
    }, [e !== c(I) && e !== `...` ? (g(), n(`a`, {
     key: 0,
     onClick: C(t => oe(e), [`prevent`]),
     class: `button button-m button-round button-secondary`
    }, v(e), 9, K)) : (g(), n(`span`, {
     key: 1,
     class: b([{
      "button button-m button-round button-secondary": e !== `...`,
      selected: e === c(I)
     }])
    }, v(e), 3))], 2))), 256)), c(I) === c(J) ? S(``, !0) : (g(), n(`li`, ne, [o(`a`, {
     class: `button button-m button-round button-secondary`,
     onClick: r[1] ||= C(e => ce(), [`prevent`])
    }, [...r[3] ||= [o(`div`, {
     class: `icon-arrow icon-xs`
    }, null, -1)]])]))])], 8, U)) : S(``, !0)], 64)
   }
  }
 },
 J = {
  class: `listing-news listing-vertical`
 },
 Y = {
  __name: `HomeLatestNews`,
  props: {
   content: {
    required: !0,
    type: Array
   },
   totalPageCount: {
    required: !0,
    type: Number
   }
  },
  setup(e) {
   let {
    t
   } = k(), a = r(), s = function() {
    window.scrollTo({
     top: 0
    })
   };
   return (r, l) => {
    let u = q;
    return g(), n(h, null, [o(`h2`, {
     ref_key: `topElement`,
     ref: a
    }, v(c(t)(`_NEWSHOME_LATEST_NEWS_`)), 513), o(`div`, J, [i(u, {
     onSectionChange: s,
     content: e.content,
     "total-page-count": e.totalPageCount,
     type: `latest`
    }, null, 8, [`content`, `total-page-count`])])], 64)
   }
  }
 },
 X = {
  key: 0,
  class: `reviews`
 },
 re = {
  class: `headline`
 },
 Z = {
  class: `listing-news`
 },
 ie = {
  __name: `PanelReviews`,
  props: [`content`],
  setup(e) {
   let {
    t: r
   } = k(), a = A(), {
    content: d
   } = s(e);
   return (e, s) => {
    let f = F,
     m = t;
    return c(d) && c(d).length ? (g(), n(`section`, X, [o(`div`, re, [o(`h3`, null, v(c(r)(`_NEWSHOME_LAST_REVIEWS_`)), 1), i(f, {
     to: c(a)({
      name: `reviews`
     }),
     transition: {
      name: `slide-right`
     },
     class: `button button-m button-secondary`
    }, {
     default: x(() => [u(v(c(r)(`_NEWS_SEE_ALL_`)), 1)]),
     _: 1
    }, 8, [`to`])]), o(`div`, Z, [(g(!0), n(h, null, p(c(d), (e, t) => (g(), l(m, {
     key: t,
     article: e,
     "can-display-video": !1
    }, null, 8, [`article`]))), 128))])])) : S(``, !0)
   }
  }
 },
 ae = {
  class: `headline`
 },
 oe = {
  class: `listing-news articles`
 },
 se = {
  __name: `PanelStories`,
  props: [`content`],
  setup(e) {
   let {
    t: r
   } = k(), a = A(), {
    content: d
   } = s(e);
   return (e, s) => {
    let f = F,
     m = t;
    return g(), n(`section`, null, [o(`div`, ae, [o(`h3`, null, v(c(r)(`_NEWSHOME_LAST_STORIES_`)), 1), i(f, {
     to: c(a)({
      name: `stories`
     }) + `?page=1`,
     transition: {
      name: `slide-right`
     },
     class: `button button-m button-secondary`
    }, {
     default: x(() => [u(v(c(r)(`_NEWS_SEE_ALL_`)), 1)]),
     _: 1
    }, 8, [`to`])]), o(`div`, oe, [(g(!0), n(h, null, p(c(d), (e, t) => (g(), l(m, {
     key: t,
     article: e,
     "can-display-video": !1
    }, null, 8, [`article`]))), 128))])])
   }
  }
 },
 ce = {
  class: `headline`
 },
 Q = [`href`, `title`],
 $ = {
  class: `trending-container`
 },
 le = [`href`],
 ue = {
  class: `cover`
 },
 de = [`alt`, `src`],
 fe = {
  class: `content`
 },
 pe = {
  class: `text`
 },
 me = {
  class: `date`
 },
 he = {
  class: `tag`
 },
 ge = {
  class: `number`
 },
 _e = {
  class: `price`
 },
 ve = {
  __name: `PanelTrendingGames`,
  setup(t) {
   let {
    routes: r,
    getInstantGamingProductUrl: i,
    getInstantGamingProductCoverUrl: a
   } = j(), {
    getInstantGamingDomain: s
   } = w(), {
    format: l
   } = e(), {
    lang: u
   } = O(), {
    ProductCoverSize: d
   } = D(), {
    t: f
   } = k(), m = E(`trending`), _ = `${s()}${r.value.search}`;
   return (e, t) => (g(), n(`section`, null, [o(`div`, ce, [o(`h3`, null, v(c(f)(`_NEWS_TRENDING_GAMES_`)), 1), o(`a`, {
    href: `${_}?utm_source=ign&utm_campaign=trendings`,
    target: `_blank`,
    title: c(f)(`_NEWS_TRENDING_GAMES_`),
    class: `button button-m button-secondary`
   }, v(c(f)(`_NEWS_SEE_ALL_`)), 9, Q)]), o(`div`, $, [(g(!0), n(h, null, p(c(m), (e, t) => (g(), n(`a`, {
    key: t,
    href: `${c(i)(e)}?utm_source=ign&utm_campaign=productTrending`,
    target: `_blank`,
    class: `item`
   }, [o(`picture`, ue, [o(`img`, {
    class: `picture`,
    loading: `lazy`,
    alt: e.name,
    src: c(a)(e, c(d)[`150_86`])
   }, null, 8, de)]), o(`div`, fe, [o(`div`, pe, v(e.name), 1), o(`div`, me, [o(`div`, he, v(e.type), 1), o(`div`, ge, v(c(l)(e.avail_date)), 1)])]), o(`div`, _e, v(e.price) + `€ `, 1)], 8, le))), 128))])]))
  }
 },
 ye = {
  class: `headline`
 },
 be = [`href`, `title`],
 xe = {
  class: `awaited-container`
 },
 Se = [`href`],
 Ce = {
  class: `cover`
 },
 we = [`alt`, `src`],
 Te = {
  class: `content`
 },
 Ee = {
  class: `text`
 },
 De = {
  class: `date`
 },
 Oe = {
  class: `tag`
 },
 ke = {
  class: `number`
 },
 Ae = {
  __name: `PanelMostAwaited`,
  setup(t) {
   let {
    routes: r,
    getInstantGamingProductUrl: i,
    getInstantGamingProductCoverUrl: a
   } = j(), {
    ProductCoverSize: s
   } = D(), {
    getInstantGamingDomain: l
   } = w(), {
    format: u
   } = e(), {
    lang: d
   } = O(), {
    t: f
   } = k(), m = E(`mostAwaited`), _ = `${l()}${r.value.preorders}`;
   return (e, t) => (g(), n(`section`, null, [o(`div`, ye, [o(`h3`, null, v(c(f)(`_NEWS_MOST_AWAITED_`)), 1), o(`a`, {
    href: `${_}?utm_source=ign&utm_campaign=awaited`,
    target: `_blank`,
    title: c(f)(`_NEWS_MOST_AWAITED_`),
    class: `button button-m button-secondary`
   }, v(c(f)(`_NEWS_SEE_ALL_`)), 9, be)]), o(`div`, xe, [(g(!0), n(h, null, p(c(m), (e, t) => (g(), n(`a`, {
    key: t,
    href: `${c(i)(e)}?utm_source=ign&utm_campaign=productAwaited`,
    target: `_blank`,
    class: `item`
   }, [o(`div`, Ce, [o(`picture`, null, [o(`img`, {
    class: `picture`,
    loading: `lazy`,
    alt: e.name,
    src: c(a)(e, c(s)[`150_86`])
   }, null, 8, we)])]), o(`div`, Te, [o(`div`, Ee, v(e.name), 1), o(`div`, De, [o(`div`, Oe, v(e.type), 1), o(`div`, ke, v(c(u)(e.avail_date)), 1)])])], 8, Se))), 128))])]))
  }
 };

function je() {
 let e = r(!1),
  t = null;

 function n(t) {
  e.value = t.matches
 }
 return y(() => {
  t = window.matchMedia(`(max-width: 999px)`), e.value = t.matches, t.addEventListener(`change`, n)
 }), m(() => {
  t?.removeEventListener(`change`, n)
 }), {
  isMobileLayout: e
 }
}

function Me() {
 let e = E(`trending`, () => []);

 function t(t) {
  e.value = t
 }
 return {
  trending: e,
  setTrending: t
 }
}

function Ne() {
 let e = E(`mostAwaited`, () => []);

 function t(t) {
  e.value = t
 }
 return {
  mostAwaited: e,
  setMostAwaited: t
 }
}
var Pe = globalThis.setInterval,
 Fe = {
  id: `news-home`,
  class: `news-container home`
 },
 Ie = {
  class: `news`
 },
 Le = {
  class: `columns-container`
 },
 Re = {
  class: `panel-left`
 },
 ze = {
  class: `panel-store panel-home`
 },
 Be = Object.assign({
  name: `HomePage`
 }, {
  __name: `index`,
  async setup(e) {
   let t, s;
   te();
   let {
    buildMetas: u
   } = L(), {
    getNewsDomain: p
   } = w(), {
    getAPIUrl: m
   } = j(), {
    t: h
   } = k(), {
    canShowBreakingNews: v
   } = V(), {
    pageTransitionState: b
   } = M(), {
    isDesktop: ee
   } = I(), {
    isMobileLayout: x
   } = je(), {
    setTrending: C
   } = Me(), {
    setMostAwaited: E
   } = Ne(), D = window.appData && window.appData.content.homeDataPreloaded, O = D ? window.appData : ([t, s] = d(() => T(m(`home`), `$CO2zFxphyd`)), t = await t, s(), t).data.value, A = r(O.content.latestNews), N = r(O.content.latestBreakingNews), P = r(O.content.latestStories), F = r(O.content.latestReviews), R = O.content.totalPageCount;
   C(O.content.trendingProducts), E(O.content.mostAwaitedProducts);
   let z = r(0),
    H = a(() => `index` in b.value && b.value.index),
    U = null;

   function W() {
    let e = 0;
    U = Pe(() => {
     e >= 1e3 && clearInterval(U), e += 10, H.value && G()
    }, 10)
   }

   function G() {
    U !== null && clearInterval(U), window.history.state.forward === null && z.value > 0 && K()
   }

   function K() {
    setTimeout(() => {
     window.scrollTo(0, z.value)
    }, 30)
   }
   return _(() => {
    ee.value ? G() : W()
   }), f(() => {
    z.value = window.scrollY
   }), y(() => {
    K()
   }), u(O.content.meta.title, O.content.meta.description, `Instant, gaming, news, video, games`, p(!0)), D && (window.appData.content.homeDataPreloaded = !1), (e, t) => {
    let r = B,
     a = Y,
     s = ie,
     u = se,
     d = ve,
     f = Ae;
    return g(), n(`main`, Fe, [o(`div`, Ie, [c(v) ? (g(), l(r, {
     key: 0,
     content: c(N)
    }, null, 8, [`content`])) : S(``, !0), o(`div`, Le, [o(`section`, Re, [i(a, {
     content: c(A),
     "total-page-count": c(R)
    }, null, 8, [`content`, `total-page-count`])]), t[0] ||= o(`hr`, null, null, -1), o(`section`, ze, [i(s, {
     content: c(F)
    }, null, 8, [`content`]), i(u, {
     content: c(P)
    }, null, 8, [`content`]), i(d), i(f)])])])])
   }
  }
 });
export {
 Be as
 default
};