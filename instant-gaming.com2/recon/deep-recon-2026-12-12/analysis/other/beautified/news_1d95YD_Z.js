import {
 At as e,
 B as t,
 Dt as n,
 G as r,
 I as i,
 L as a,
 Pt as o,
 R as s,
 St as c,
 Tt as l,
 W as u,
 X as d,
 ft as f,
 g as p,
 gt as m,
 k as h,
 kt as g,
 lt as _,
 pt as v,
 q as y,
 rn as b,
 st as x,
 tn as S,
 vt as C,
 wt as w,
 yt as T,
 z as E
} from "./Bz8yU5al.js";
import {
 It as D,
 Pt as O,
 Rt as k,
 ct as A,
 jt as j
} from "./DSxfzGzR.js";
import {
 i as M,
 lt as ee,
 o as N,
 r as P,
 s as F,
 t as I
} from "./DXb2zgSG.js";
import {
 a as L,
 i as R,
 l as te,
 n as z,
 o as B,
 u as V
} from "#entry";
import {
 n as H,
 r as U,
 t as W
} from "./Bodlgl2W.js";
import {
 t as G
} from "./D09TRy2m.js";
import {
 t as K
} from "./jQmijgDn.js";

function q(e, t) {
 let n = t / e * 100;
 return 2 / Math.PI * 100 * Math.atan(n / 50)
}

function J(t = {}) {
 let {
  duration: n = 2e3,
  throttle: r = 200,
  hideDelay: i = 500,
  resetDelay: a = 400
 } = t, o = t.estimatedProgress || q, s = p(), c = e(0), l = e(!1), u = e(!1), d = !1, f, m, h, _, v = (e = {}) => {
  S(), u.value = !1, y(0, e)
 };

 function y(e = 0, t = {}) {
  if (s.isHydrating) return;
  if (e >= 100) return x({
   force: t.force
  });
  S(), C(), c.value = e < 0 ? 0 : e;
  let n = t.force ? 0 : r;
  n ? m = setTimeout(() => {
   l.value = !0, w()
  }, n) : (l.value = !0, w())
 }

 function b() {
  h = setTimeout(() => {
   l.value = !1, _ = setTimeout(() => {
    c.value = 0
   }, a)
  }, i)
 }

 function x(e = {}) {
  c.value = 100, d = !0, C(), S(), e.error && (u.value = !0), e.force ? (c.value = 0, l.value = !1) : b()
 }

 function S() {
  clearTimeout(h), clearTimeout(_)
 }

 function C() {
  clearTimeout(m), cancelAnimationFrame(f)
 }

 function w() {
  d = !1;
  let e;

  function t(r) {
   if (d) return;
   e ??= r;
   let i = r - e;
   c.value = Math.max(0, Math.min(100, o(n, i))), f = requestAnimationFrame(t)
  }
  f = requestAnimationFrame(t)
 }
 let T = () => {};
 {
  let e = s.hook(`page:loading:start`, () => {
    v()
   }),
   t = s.hook(`page:loading:end`, () => {
    x()
   }),
   n = s.hook(`vue:error`, () => x({
    error: !0
   }));
  T = () => {
   n(), e(), t(), C(), S()
  }
 }
 return {
  _cleanup: T,
  progress: g(c),
  isLoading: g(l),
  error: g(u),
  start: v,
  set: y,
  finish: x,
  clear: C
 }
}

function Y(e = {}) {
 let t = p(),
  n = t._loadingIndicator ||= J(e);
 return c() && (t._loadingIndicatorDeps ||= 0, t._loadingIndicatorDeps++, l(() => {
  t._loadingIndicatorDeps--, t._loadingIndicatorDeps === 0 && (n._cleanup(), delete t._loadingIndicator)
 })), n
}
var X = y({
  name: `NuxtLoadingIndicator`,
  props: {
   throttle: {
    type: Number,
    default: 200
   },
   duration: {
    type: Number,
    default: 2e3
   },
   hideDelay: {
    type: Number,
    default: 500
   },
   resetDelay: {
    type: Number,
    default: 400
   },
   height: {
    type: Number,
    default: 3
   },
   color: {
    type: [String, Boolean],
    default: `repeating-linear-gradient(to right,#00dc82 0%,#34cdfe 50%,#0047e1 100%)`
   },
   errorColor: {
    type: String,
    default: `repeating-linear-gradient(to right,#f87171 0%,#ef4444 100%)`
   },
   estimatedProgress: {
    type: Function,
    required: !1
   }
  },
  setup(e, {
   slots: t,
   expose: n
  }) {
   let {
    progress: r,
    isLoading: i,
    error: a,
    start: o,
    finish: s,
    clear: c
   } = Y({
    duration: e.duration,
    throttle: e.throttle,
    hideDelay: e.hideDelay,
    resetDelay: e.resetDelay,
    estimatedProgress: e.estimatedProgress
   });
   return n({
    progress: r,
    isLoading: i,
    error: a,
    start: o,
    finish: s,
    clear: c
   }), () => d(`div`, {
    class: `nuxt-loading-indicator`,
    style: {
     position: `fixed`,
     top: 0,
     right: 0,
     left: 0,
     pointerEvents: `none`,
     width: `auto`,
     height: `${e.height}px`,
     opacity: +!!i.value,
     background: a.value ? e.errorColor : e.color || void 0,
     backgroundSize: `${r.value>0?100/r.value*100:0}% auto`,
     transform: `scaleX(${r.value}%)`,
     transformOrigin: `left`,
     transition: `transform 0.1s, height 0.4s, opacity 0.4s`,
     zIndex: 999999
    }
   }, t)
  }
 }),
 Z = [`href`, `title`],
 Q = {
  __name: `MenuHeader`,
  setup(e) {
   let {
    refreshHome: n
   } = z(), {
    getNewsDomain: r
   } = M(), {
    t: i
   } = P();
   return (e, a) => (_(), t(`a`, {
    class: `logo-news`,
    onClick: a[0] ||= k((...e) => o(n) && o(n)(...e), [`prevent`]),
    href: o(r)(!0),
    title: o(i)(`_NEWS_HOME_`)
   }, null, 8, Z))
  }
 },
 ne = [`aria-label`, `aria-expanded`],
 re = {
  id: `categories-list`
 },
 ie = {
  __name: `MenuCategories`,
  emits: [`toggleShowCategoriesPanel`],
  setup(e, {
   emit: n
  }) {
   let s = n,
    {
     buildCategoryRoute: c
    } = I(),
    {
     t: l
    } = P(),
    {
     categories: u,
     selectedCategorySlug: d,
     toggleShowCategoriesPanel: p,
     canShowCategoriesPanel: m
    } = R(),
    g = i(() => u.value.sort((e, t) => e.label.localeCompare(t.label))),
    v = () => {
     p(), s(`toggleShowCategoriesPanel`)
    };
   return (e, n) => {
    let i = V;
    return _(), t(h, null, [a(`a`, {
     class: `item mimic`,
     href: `#`,
     onClick: n[0] ||= k(e => v(), [`prevent`])
    }, [n[1] ||= a(`div`, {
     class: `icon-arrow icon-xxs`
    }, null, -1), a(`span`, null, b(o(l)(`_NEWS_BACK_`)), 1)]), a(`nav`, {
     class: `categories`,
     "aria-label": o(l)(`_NEWS_NAV_CATEGORIES_`),
     "aria-expanded": o(m),
     "aria-controls": `categories-list`
    }, [a(`ul`, re, [(_(!0), t(h, null, f(o(g), e => (_(), t(`li`, {
     key: e
    }, [r(i, {
     to: o(c)(e.slug),
     class: S([`item`, `closable`, {
      selected: o(d) === e.slug
     }])
    }, {
     default: C(() => [a(`span`, null, b(e.label), 1)]),
     _: 2
    }, 1032, [`to`, `class`])]))), 128))])], 8, ne)], 64)
   }
  }
 },
 ae = {
  class: `profile`
 },
 oe = {
  key: 0,
  class: `user`
 },
 se = {
  key: 0,
  class: `panel-user`
 },
 ce = [`href`],
 le = {
  __name: `Profile`,
  setup(e) {
   let {
    isUserLogged: s,
    user: c
   } = B(), {
    routes: l,
    getInstantGamingUrl: u
   } = I(), {
    login: d,
    logout: f
   } = H(), {
    t: p
   } = P(), {
    lang: m
   } = N(), h = n(!1), g = i(() => s.value ? c.value.avatar_url : null);

   function v() {
    h.value = !h.value
   }
   return (e, n) => {
    let i = U;
    return _(), t(`div`, ae, [o(s) ? (_(), t(`div`, oe, [a(`div`, {
     onClick: n[0] ||= e => v(),
     class: `avatar`
    }, [r(i, {
     url: o(g)
    }, null, 8, [`url`])]), o(h) ? (_(), t(`div`, se, [a(`a`, {
     class: `item closable`,
     href: o(u)(o(p)(`_URL_ACCOUNT_`)),
     target: `_blank`
    }, [n[3] ||= a(`div`, {
     class: `icon-settings icon-xs`
    }, null, -1), a(`span`, null, b(o(p)(`_NEWS_SETTINGS_`)), 1), n[4] ||= a(`div`, {
     class: `icon-external-link icon-xxs`
    }, null, -1)], 8, ce), a(`div`, {
     onClick: n[1] ||= k(e => o(f)(), [`prevent`]),
     class: `item closable logout`
    }, [n[5] ||= a(`div`, {
     class: `icon-logout icon-xs`
    }, null, -1), a(`span`, null, b(o(p)(`_NEWS_LOGOUT_`)), 1)])])) : E(``, !0)])) : (_(), t(`div`, {
     key: 1,
     onClick: n[2] ||= e => o(d)(),
     class: `item closable`
    }, [n[6] ||= a(`div`, {
     class: `icon-user icon-xs`
    }, null, -1), a(`span`, null, b(o(p)(`_NEWS_LOGIN_`)), 1)]))])
   }
  }
 },
 ue = [`href`],
 de = [`href`],
 fe = [`href`],
 pe = {
  __name: `MenuBody`,
  emits: [`toggleShowCategoriesPanel`],
  setup(e, {
   emit: n
  }) {
   let {
    selectedCategorySlug: s,
    toggleShowCategoriesPanel: c
   } = R(), l = n, {
    getInstantGamingHomeUrl: u
   } = I(), {
    getInstantGamingUpcomingGamesUrl: d
   } = I(), {
    t: f
   } = P(), {
    navigateToHome: p,
    isHome: m
   } = z(), g = F(), v = A(), y = i(() => v.name.includes(`reviews`)), x = () => {
    c(), l(`toggleShowCategoriesPanel`)
   };
   return (e, n) => {
    let i = le,
     c = V;
    return _(), t(h, null, [r(i), a(`a`, {
     class: S([`item closable`, {
      selected: o(m)
     }]),
     href: `#`,
     onClick: n[0] ||= k(e => o(p)(), [`prevent`])
    }, [n[2] ||= a(`div`, {
     class: `icon-home icon-xs`
    }, null, -1), a(`span`, null, b(o(f)(`_NEWS_HOME_`)), 1)], 2), a(`a`, {
     class: S([`item mimic`, {
      selected: o(s) !== ``
     }]),
     href: `#`,
     onClick: n[1] ||= k(e => x(), [`prevent`])
    }, [n[3] ||= a(`div`, {
     class: `icon-category icon-xs`
    }, null, -1), a(`span`, null, b(o(f)(`_NEWS_CATEGORIES_`)), 1), n[4] ||= a(`div`, {
     class: `icon-arrow icon-xxs home`
    }, null, -1)], 2), r(c, {
     class: S([`item closable`, {
      selected: o(y)
     }]),
     to: o(g)({
      name: `reviews`
     })
    }, {
     default: C(() => [n[5] ||= a(`div`, {
      class: `icon-reviews icon-xs`
     }, null, -1), a(`span`, null, b(o(f)(`_NEWSHOME_LAST_REVIEWS_`)), 1)]),
     _: 1
    }, 8, [`class`, `to`]), a(`a`, {
     class: `item closable`,
     href: `${o(u)()}?utm_source=ign&utm_medium=nav&utm_campaign=shop`,
     target: `_blank`
    }, [n[6] ||= a(`div`, {
     class: `icon-cart icon-xs`
    }, null, -1), a(`span`, null, b(o(f)(`_NEWS_STORE_`)), 1)], 8, ue), a(`a`, {
     class: `item closable`,
     href: `${o(d)()}?utm_source=ign&utm_medium=nav&utm_campaign=upcoming`,
     target: `_blank`
    }, [n[7] ||= a(`div`, {
     class: `icon-calendar icon-xs`
    }, null, -1), a(`span`, null, b(o(f)(`_NEWS_UPCOMING_`)), 1)], 8, de), a(`a`, {
     class: `item closable`,
     href: `${o(u)()}discord`,
     target: `_blank`
    }, [n[8] ||= a(`div`, {
     class: `icon-discord icon-xs`
    }, null, -1), a(`span`, null, b(o(f)(`_NEWS_DISCORD_`)), 1)], 8, fe)], 64)
   }
  }
 };
`` + new URL(`apple.Dn3YCnaR.svg`, import.meta.url).href, `` + new URL(`android.C15tQvlh.svg`, import.meta.url).href;
var me = {
  class: `footer`
 },
 he = {
  key: 0,
  class: `apps`
 },
 ge = {
  class: `icons`
 },
 _e = [`href`, `title`],
 ve = [`href`],
 ye = {
  class: `links closable`
 },
 be = {
  class: `modal-languages`
 },
 xe = [`href`],
 Se = [`href`],
 Ce = {
  __name: `MenuFooter`,
  setup(e) {
   let {
    lang: s
   } = N(), {
    t: c
   } = P(), {
    locales: l,
    locale: d
   } = te(), p = F(), {
    isUAGApp: m
   } = G(), g = I().routes.value.networks, v = n(), y = window.appData && window.appData.profilerUrl ? window.appData.profilerUrl : null, x = i(() => l.value.find(e => e.code === d.value).name);
   async function w() {
    v.value.open()
   }
   return (e, n) => {
    let i = V,
     T = W;
    return _(), t(`div`, me, [o(m) ? E(``, !0) : (_(), t(`div`, he, [...n[0] ||= [a(`a`, {
     href: `https://apps.apple.com/us/app/instant-gaming-news/id6471596011`,
     title: `iPhone App`,
     target: `_blank`
    }, [a(`img`, {
     src: `` + new URL(`apple.Dn3YCnaR.svg`, import.meta.url).href,
     loading: `lazy`,
     alt: `iPhone App`,
     height: `48px`,
     width: `120px`
    })], -1), a(`a`, {
     href: `https://play.google.com/store/apps/details?id=com.instantgaming.android.news`,
     title: `Android App`,
     target: `_blank`
    }, [a(`img`, {
     src: `` + new URL(`android.C15tQvlh.svg`, import.meta.url).href,
     loading: `lazy`,
     alt: `Android App`,
     height: `45px`,
     width: `120px`
    })], -1)]])), a(`div`, ge, [(_(!0), t(h, null, f(Object.keys(o(g)), e => (_(), t(`a`, {
     href: `${o(g)[e]}`,
     title: e,
     target: `_blank`,
     rel: `noopener`,
     class: S([`socials-${e}`, `socials`])
    }, [a(`div`, {
     class: S([`icon-${e}`, `icon-s`])
    }, null, 2)], 10, _e))), 256)), a(`a`, {
     type: `application/rss+xml`,
     href: `https://news.instant-gaming.com/${o(s)}/rss.xml`,
     class: `socials-rss socials`,
     title: `RSS`,
     target: `_blank`
    }, [...n[1] ||= [a(`div`, {
     class: `icon-rss icon-s`
    }, null, -1)]], 8, ve)]), a(`div`, ye, [r(i, {
     to: o(p)({
      name: `privacy`
     }),
     transition: {
      name: `slide-right`
     }
    }, {
     default: C(() => [u(b(o(c)(`_NEWS_PRIVACY_POLICIES_`)), 1)]),
     _: 1
    }, 8, [`to`]), r(i, {
     to: o(p)({
      name: `terms`
     }),
     transition: {
      name: `slide-right`
     }
    }, {
     default: C(() => [u(b(o(c)(`_NEWS_CGU_`)), 1)]),
     _: 1
    }, 8, [`to`]), r(i, {
     to: o(p)({
      name: `guidelines`
     }),
     transition: {
      name: `slide-right`
     }
    }, {
     default: C(() => [u(b(o(c)(`_NEWS_COMMUNITY_GUIDELINES_`)), 1)]),
     _: 1
    }, 8, [`to`])]), a(`a`, {
     href: `#`,
     onClick: k(w, [`prevent`]),
     class: `languages`
    }, [n[2] ||= a(`div`, {
     class: `icon-location icon-xs`
    }, null, -1), a(`span`, null, b(o(x)), 1)]), r(T, {
     ref_key: `modal`,
     ref: v
    }, {
     default: C(() => [n[3] ||= a(`div`, {
      class: `icon-language icon-xl`
     }, null, -1), a(`h2`, null, b(o(c)(`_NEWS_SELECT_LANGUAGE_`)), 1), a(`div`, be, [(_(!0), t(h, null, f(o(l), e => (_(), t(`a`, {
      key: e.code,
      href: `/${e.code}`,
      class: S([{
       selected: e.code === o(d)
      }])
     }, b(e.name), 11, xe))), 128))])]),
     _: 1
    }, 512), o(y) ? (_(), t(`a`, {
     key: 1,
     href: o(y),
     target: `_blank`,
     class: `profiler`
    }, `Profiler`, 8, Se)) : E(``, !0)])
   }
  }
 },
 we = {
  id: `header`,
  class: `header-news`
 },
 Te = {
  class: `categories-container`
 },
 Ee = {
  key: 0,
  class: `outer-container`
 },
 De = {
  __name: `MenuSideBar`,
  setup(e) {
   let {
    canShowCategoriesPanel: i,
    toggleShowCategoriesPanel: c
   } = R(), {
    isDesktop: l
   } = G(), u = n(null), d = n(!1);
   m(d, e => {
    u.value.closest(`.header-news`).classList.toggle(`expanded`), e ? document.addEventListener(`click`, g) : document.removeEventListener(`click`, g), document.getElementsByTagName(`body`)[0].classList.toggle(`fixed`)
   });
   let f = () => {
    !d.value && !l.value && p()
   };

   function p() {
    d.value = !d.value
   }

   function g(e) {
    (!e.target.closest(`header`) || e.target.closest(`.closable`)) && (d.value = !1)
   }
   return (e, n) => {
    let c = Q,
     l = ie,
     m = pe,
     g = Ce;
    return _(), t(h, null, [a(`header`, we, [a(`div`, {
     ref_key: `toggleButton`,
     ref: u,
     class: `button button-round button-secondary display-panel`,
     onClick: n[0] ||= e => p()
    }, [...n[3] ||= [a(`div`, {
     class: `icon-burger icon-s`
    }, null, -1)]], 512), r(c), a(`div`, Te, [r(j, {
     name: o(i) ? `slide-left` : `slide-right`,
     class: `categories-list`,
     mode: `out-in`
    }, {
     default: C(() => [(_(), t(`div`, {
      key: o(i) ? `categories` : `menu-block`
     }, [o(i) ? (_(), s(l, {
      key: 0,
      onToggleShowCategoriesPanel: n[1] ||= e => f()
     })) : (_(), t(h, {
      key: 1
     }, [r(m, {
      onToggleShowCategoriesPanel: n[2] ||= e => f()
     }), r(g)], 64))]))]),
     _: 1
    }, 8, [`name`])])]), o(d) ? (_(), t(`div`, Ee)) : E(``, !0)], 64)
   }
  }
 },
 Oe = [`value`, `aria-label`],
 ke = Object.assign({
  name: `SearchBar`
 }, {
  __name: `SearchBar`,
  setup(e) {
   let r = A(),
    {
     t: s
    } = P(),
    {
     isSearchBarOpen: c,
     pushQuery: l,
     redirectToSearch: u,
     searchQuery: d
    } = K(),
    f = n(null),
    p = i(() => r.name.includes(`search`)),
    m = null;
   r.query.q && h();

   function h() {
    c.value || (c.value = !0, document.addEventListener(`click`, w), !p.value && f.value && f.value.addEventListener(`keypress`, E), C())
   }

   function g() {
    c.value &&= !1
   }

   function v(e) {
    if (m !== null && (clearTimeout(m), m = null), d.value === ``) {
     p.value && (m = setTimeout(() => {
      l(``, 1)
     }, 250));
     return
    }
    c.value = !0, p.value ? m = setTimeout(() => {
     l(e, 1)
    }, 250) : u(e)
   }

   function y(e) {
    d.value = e.target.value, v(e.target.value)
   }

   function b() {
    d.value = ``, v(``), C()
   }

   function C() {
    f.value && f.value.focus()
   }

   function w(e) {
    c.value && f.value.parentNode !== e.target.parentNode && d.value === `` && (g(), document.removeEventListener(`click`, w))
   }

   function E(e) {
    e.key === `Enter` && c.value && d.value === `` && (f.value.removeEventListener(`keypress`, E), v(``))
   }
   return x(() => {
    d.value === `` ? g() : C()
   }), (e, n) => (_(), t(`div`, {
    class: S([`search-bar-container`, [`search-bar-container`, {
     opened: o(c)
    }]]),
    accesskey: `s`
   }, [a(`input`, {
    onClick: n[0] ||= e => h(),
    ref_key: `searchBar`,
    ref: f,
    class: S([`search-input`, `button`, `button-secondary`, `blank`, {
     "button-round": !o(c)
    }]),
    type: `text`,
    value: o(d),
    onInput: y,
    autocomplete: `off`,
    "aria-label": o(s)(`_NEWS_SEARCH_INPUT_`)
   }, null, 42, Oe), T(a(`div`, {
    onClick: n[1] ||= e => h(),
    class: `icon-search`
   }, null, 512), [
    [D, !o(c)]
   ]), T(a(`div`, {
    class: `icon-backspace icon-s`,
    onClick: n[2] ||= e => b()
   }, null, 512), [
    [D, o(c) && o(d)]
   ]), T(a(`div`, {
    class: `close-search`,
    onClick: n[3] ||= e => g()
   }, ` + `, 512), [
    [D, o(c)]
   ]), n[4] ||= a(`div`, {
    class: `icon-search-input`
   }, null, -1)], 2))
  }
 });

function Ae() {
 let e = ee(`region`, () => document.querySelector(`meta[property=user-region]`)?.content);

 function t(t) {
  e.value = t
 }
 return {
  region: e,
  setRegion: t
 }
}
var je = {
  key: 0,
  class: `cookies-container`,
  id: `cookies-banner`
 },
 Me = {
  key: 0,
  class: `cookies`
 },
 Ne = {
  class: `title-cookie`
 },
 Pe = {
  class: `title`
 },
 Fe = {
  class: `readable`
 },
 Ie = {
  class: `actions`
 },
 Le = {
  class: `main`
 },
 Re = {
  key: 1,
  class: `details`
 },
 ze = {
  class: `rule`
 },
 Be = {
  class: `toggle`,
  for: `ig-cookies-settings-analytics`
 },
 Ve = {
  class: `title-small`
 },
 $ = {
  class: `readable`
 },
 He = {
  class: `rule`
 },
 Ue = {
  class: `toggle`,
  for: `ig-cookies-settings-marketing`
 },
 We = {
  class: `title-small`
 },
 Ge = {
  class: `readable`
 },
 Ke = {
  class: `readable`
 },
 qe = {
  class: `actions`
 },
 Je = {
  __name: `CookieBanner`,
  setup(e) {
   let {
    t: s
   } = P(), {
    lang: c
   } = N(), {
    region: l
   } = Ae(), {
    postMessageToAppHandler: d
   } = L(), f = F(), p = n(window.mustShowCookiesConsent || !1), m = n(!1), h = {
    analytics: !1,
    marketing: !1
   }, g = i(() => window.location.host.match(/^(news|www)\.instant-gaming\.com$/) ? `https://consent-api.instant-gaming.com` : `https://consent-api.staging.instant-gaming.com`), v = i(() => p.value);

   function y() {
    p.value = !0
   }

   function x() {
    h.analytics = !0, h.marketing = !0, D()
   }

   function S() {
    h.analytics = !1, h.marketing = !1, D()
   }

   function D() {
    p.value = !1, window.dataLayer.push({
     event: `ig_cookies_consent`,
     consentMarketingCookies: h.marketing ? `granted` : `denied`,
     consentAnalyticsCookies: h.analytics ? `granted` : `denied`
    }), d({
     type: `consent`,
     data: {
      marketing: h.marketing ? `true` : `false`,
      analytics: h.analytics ? `true` : `false`
     }
    }), fetch(g.value, {
     method: `POST`,
     mode: `cors`,
     cache: `no-cache`,
     body: new URLSearchParams({
      lang: c.value || `en`,
      country: l.value || `XX`,
      value: JSON.stringify(h),
      version: 1
     })
    })
   }
   return window.askCookiesConsent = function() {
    y()
   }, window.igSetCookiesConsent = function(e) {
    if (e !== `granted` && e !== `denied`) throw Error(`Consent value must be either granted or denied`);
    return e === `granted` ? x() : S(), !0
   }, (e, n) => {
    let i = V;
    return o(v) ? (_(), t(`div`, je, [o(m) ? E(``, !0) : (_(), t(`div`, Me, [a(`div`, Ne, [n[7] ||= a(`div`, {
     class: `icon-cookies icon-xl`
    }, null, -1), a(`span`, Pe, b(o(s)(`_COOKIESBANNER_TITLE_`)), 1)]), a(`p`, Fe, b(o(s)(`_COOKIESBANNER_MAIN_TEXT_`)), 1), a(`div`, Ie, [a(`button`, {
     class: `button`,
     onClick: n[0] ||= k(e => x(), [`prevent`])
    }, b(o(s)(`_COOKIESBANNER_BTN_ACCEPT_ALL_`)), 1), a(`div`, Le, [a(`button`, {
     class: `button button-secondary`,
     onClick: n[1] ||= k(e => w(m) ? m.value = !0 : m = !0, [`prevent`])
    }, b(o(s)(`_COOKIESBANNER_BTN_CUSTOMIZE_`)), 1), a(`button`, {
     class: `button button-secondary`,
     onClick: n[2] ||= k(e => S(), [`prevent`])
    }, b(o(s)(`_COOKIESBANNER_BTN_ESSENTIALS_`)), 1)])])])), o(m) ? (_(), t(`div`, Re, [a(`div`, ze, [a(`label`, Be, [T(a(`input`, {
     type: `checkbox`,
     "onUpdate:modelValue": n[3] ||= e => o(h).analytics = e,
     class: `onoffswitch-checkbox ig-profile-toggle-switch`,
     id: `ig-cookies-settings-analytics`
    }, null, 512), [
     [O, o(h).analytics]
    ]), n[8] ||= a(`span`, {
     class: `slider`
    }, null, -1)]), a(`span`, Ve, b(o(s)(`_COOKIESBANNER_ANALYTICAL_TITLE_`)), 1)]), a(`p`, $, b(o(s)(`_COOKIESBANNER_ANALYTICAL_TEXT_`)), 1), a(`div`, He, [a(`label`, Ue, [T(a(`input`, {
     type: `checkbox`,
     "onUpdate:modelValue": n[4] ||= e => o(h).marketing = e,
     class: `onoffswitch-checkbox ig-profile-toggle-switch`,
     id: `ig-cookies-settings-marketing`
    }, null, 512), [
     [O, o(h).marketing]
    ]), n[9] ||= a(`span`, {
     class: `slider`
    }, null, -1)]), a(`span`, We, b(o(s)(`_COOKIESBANNER_MARKETING_TITLE_`)), 1)]), a(`p`, Ge, b(o(s)(`_COOKIESBANNER_MARKETING_TEXT_`)), 1), a(`p`, Ke, [u(b(o(s)(`_COOKIESBANNER_VIEW_DETAILS_`)) + ` `, 1), r(i, {
     to: o(f)({
      name: `privacy`
     })
    }, {
     default: C(() => [u(b(o(s)(`_FOOTER_4_`)), 1)]),
     _: 1
    }, 8, [`to`])]), a(`div`, qe, [a(`button`, {
     class: `button button-secondary`,
     onClick: n[5] ||= k(e => w(m) ? m.value = !1 : m = !1, [`prevent`])
    }, b(o(s)(`_COOKIESBANNER_BTN_BACK_`)), 1), a(`button`, {
     class: `button`,
     onClick: n[6] ||= k(e => D(), [`prevent`])
    }, b(o(s)(`_COOKIESBANNER_BTN_SAVE_`)), 1)])])) : E(``, !0)])) : E(``, !0)
   }
  }
 },
 Ye = [`title`, `href`],
 Xe = {
  id: `news-app`,
  class: `news-content`
 },
 Ze = {
  __name: `default`,
  setup(e) {
   let {
    refreshHome: n
   } = z(), {
    t: i
   } = P(), {
    getNewsDomain: s
   } = M();

   function c() {
    let e = document.getElementsByTagName(`body`)[0],
     t = window.scrollY;
    e.classList.contains(`scrolled`) && t <= 0 ? e.classList.remove(`scrolled`) : !e.classList.contains(`scrolled`) && t > 0 && e.classList.add(`scrolled`)
   }
   return addEventListener(`scroll`, c), c(), (e, c) => {
    let l = X,
     u = De,
     d = ke,
     f = Je;
    return _(), t(h, null, [r(l, {
     throttle: 50
    }), a(`a`, {
     class: `logo-news logo-mobile`,
     onClick: c[0] ||= k(e => o(n)(), [`prevent`]),
     title: o(i)(`_NEWS_HOME_`),
     href: o(s)(!0)
    }, null, 8, Ye), a(`div`, Xe, [r(u), v(e.$slots, `default`)]), r(d), r(f)], 64)
   }
  }
 };
export {
 Ze as
 default
};