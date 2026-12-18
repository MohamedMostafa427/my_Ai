import {
 a5 as Z,
 a6 as oe,
 a7 as ae,
 s as K,
 f as $,
 S as ie,
 a8 as le,
 N as F,
 J as ee,
 n as A,
 c as v,
 o as f,
 h as t,
 z as w,
 j as W,
 a2 as V,
 a as e,
 t as m,
 F as T,
 B as H,
 b as y,
 w as O,
 C as B,
 l as re,
 K as q,
 p as M,
 y as P,
 I as z,
 M as te,
 a4 as ce,
 d as D,
 e as ue,
 x as de,
 U as _e,
 q as ge,
 Q as U,
 R as G,
 m as me,
 W as J,
 a9 as j,
 aa as pe,
 ab as fe
} from "#entry";
import {
 _ as Y
} from "./Cl6kmAhr.js";
import {
 u as ve,
 _ as he,
 a as ke
} from "./BT_AvcGB.js";
import {
 u as se
} from "./j1fBrAyu.js";
import {
 u as Ce
} from "./DxyX-pfX.js";
import "./DvLpOZga.js";

function Se(p, s) {
 const _ = s / p * 100;
 return 2 / Math.PI * 100 * Math.atan(_ / 50)
}

function ye(p = {}) {
 const {
  duration: s = 2e3,
  throttle: _ = 200,
  hideDelay: l = 500,
  resetDelay: g = 400
 } = p, u = p.estimatedProgress || Se, a = Z(), n = K(0), o = K(!1), d = K(!1);
 let S = !1,
  c, h, i, C;
 const E = (b = {}) => {
  N(), d.value = !1, r(0, b)
 };

 function r(b = 0, I = {}) {
  if (a.isHydrating) return;
  if (b >= 100) return k({
   force: I.force
  });
  x(), n.value = b < 0 ? 0 : b;
  const L = I.force ? 0 : _;
  L ? h = setTimeout(() => {
   o.value = !0, X()
  }, L) : (o.value = !0, X())
 }

 function R() {
  i = setTimeout(() => {
   o.value = !1, C = setTimeout(() => {
    n.value = 0
   }, g)
  }, l)
 }

 function k(b = {}) {
  n.value = 100, S = !0, x(), N(), b.error && (d.value = !0), b.force ? (n.value = 0, o.value = !1) : R()
 }

 function N() {
  clearTimeout(i), clearTimeout(C)
 }

 function x() {
  clearTimeout(h), cancelAnimationFrame(c)
 }

 function X() {
  S = !1;
  let b;

  function I(L) {
   if (S) return;
   b ??= L;
   const ne = L - b;
   n.value = Math.max(0, Math.min(100, u(s, ne))), c = requestAnimationFrame(I)
  }
  c = requestAnimationFrame(I)
 }
 let Q = () => {};
 {
  const b = a.hook("page:loading:start", () => {
    E()
   }),
   I = a.hook("page:loading:end", () => {
    k()
   }),
   L = a.hook("vue:error", () => k());
  Q = () => {
   L(), b(), I(), x()
  }
 }
 return {
  _cleanup: Q,
  progress: $(() => n.value),
  isLoading: $(() => o.value),
  error: $(() => d.value),
  start: E,
  set: r,
  finish: k,
  clear: x
 }
}

function Ee(p = {}) {
 const s = Z(),
  _ = s._loadingIndicator ||= ye(p);
 return oe() && (s._loadingIndicatorDeps ||= 0, s._loadingIndicatorDeps++, ae(() => {
  s._loadingIndicatorDeps--, s._loadingIndicatorDeps === 0 && (_._cleanup(), delete s._loadingIndicator)
 })), _
}
const Ne = ie({
  name: "NuxtLoadingIndicator",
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
    default: "repeating-linear-gradient(to right,#00dc82 0%,#34cdfe 50%,#0047e1 100%)"
   },
   errorColor: {
    type: String,
    default: "repeating-linear-gradient(to right,#f87171 0%,#ef4444 100%)"
   },
   estimatedProgress: {
    type: Function,
    required: !1
   }
  },
  setup(p, {
   slots: s,
   expose: _
  }) {
   const {
    progress: l,
    isLoading: g,
    error: u,
    start: a,
    finish: n,
    clear: o
   } = Ee({
    duration: p.duration,
    throttle: p.throttle,
    hideDelay: p.hideDelay,
    resetDelay: p.resetDelay,
    estimatedProgress: p.estimatedProgress
   });
   return _({
    progress: l,
    isLoading: g,
    error: u,
    start: a,
    finish: n,
    clear: o
   }), () => le("div", {
    class: "nuxt-loading-indicator",
    style: {
     position: "fixed",
     top: 0,
     right: 0,
     left: 0,
     pointerEvents: "none",
     width: "auto",
     height: `${p.height}px`,
     opacity: g.value ? 1 : 0,
     background: u.value ? p.errorColor : p.color || void 0,
     backgroundSize: `${l.value>0?100/l.value*100:0}% auto`,
     transform: `scaleX(${l.value}%)`,
     transformOrigin: "left",
     transition: "transform 0.1s, height 0.4s, opacity 0.4s",
     zIndex: 999999
    }
   }, s)
  }
 }),
 be = ["href", "title"],
 we = {
  __name: "MenuHeader",
  setup(p) {
   const {
    refreshHome: s
   } = F(), {
    getNewsDomain: _
   } = ee(), {
    t: l
   } = A();
   return (g, u) => (f(), v("a", {
    class: "logo-news",
    onClick: u[0] || (u[0] = w((...a) => t(s) && t(s)(...a), ["prevent"])),
    href: t(_)(!0),
    title: t(l)("_NEWS_HOME_")
   }, null, 8, be))
  }
 },
 $e = ["aria-label", "aria-expanded"],
 xe = {
  id: "categories-list"
 },
 Te = {
  __name: "MenuCategories",
  emits: ["toggleShowCategoriesPanel"],
  setup(p, {
   emit: s
  }) {
   const _ = s,
    {
     buildCategoryRoute: l
    } = W(),
    {
     t: g
    } = A(),
    {
     categories: u,
     selectedCategorySlug: a,
     toggleShowCategoriesPanel: n,
     canShowCategoriesPanel: o
    } = V(),
    d = $(() => u.value.sort((c, h) => c.label.localeCompare(h.label))),
    S = () => {
     n(), _("toggleShowCategoriesPanel")
    };
   return (c, h) => {
    const i = Y;
    return f(), v(T, null, [e("a", {
     class: "item mimic",
     href: "#",
     onClick: h[0] || (h[0] = w(C => S(), ["prevent"]))
    }, [h[1] || (h[1] = e("div", {
     class: "icon-arrow icon-xxs"
    }, null, -1)), e("span", null, m(t(g)("_NEWS_BACK_")), 1)]), e("nav", {
     class: "categories",
     "aria-label": t(g)("_NEWS_NAV_CATEGORIES_"),
     "aria-expanded": t(o),
     "aria-controls": "categories-list"
    }, [e("ul", xe, [(f(!0), v(T, null, H(t(d), C => (f(), v("li", {
     key: C
    }, [y(i, {
     to: t(l)(C.slug),
     class: B(["item", "closable", {
      selected: t(a) === C.slug
     }])
    }, {
     default: O(() => [e("span", null, m(C.label), 1)]),
     _: 2
    }, 1032, ["to", "class"])]))), 128))])], 8, $e)], 64)
   }
  }
 },
 Ae = {
  class: "profile"
 },
 Ie = {
  key: 0,
  class: "user"
 },
 Le = {
  key: 0,
  class: "panel-user"
 },
 Oe = ["href"],
 Be = {
  __name: "Profile",
  setup(p) {
   const {
    isUserLogged: s,
    user: _
   } = re(), {
    getInstantGamingUrl: l
   } = W(), {
    login: g,
    logout: u
   } = ve(), {
    t: a
   } = A();
   q();
   const n = M(!1),
    o = $(() => s ? _.value.avatar_url : null);

   function d() {
    n.value = !n.value
   }
   return (S, c) => {
    const h = he;
    return f(), v("div", Ae, [t(s) ? (f(), v("div", Ie, [e("div", {
     onClick: c[0] || (c[0] = i => d()),
     class: "avatar"
    }, [y(h, {
     url: t(o)
    }, null, 8, ["url"])]), t(n) ? (f(), v("div", Le, [e("a", {
     class: "item closable",
     href: t(l)(t(a)("_URL_ACCOUNT_")),
     target: "_blank"
    }, [c[3] || (c[3] = e("div", {
     class: "icon-settings icon-xs"
    }, null, -1)), e("span", null, m(t(a)("_NEWS_SETTINGS_")), 1), c[4] || (c[4] = e("div", {
     class: "icon-external-link icon-xxs"
    }, null, -1))], 8, Oe), e("div", {
     onClick: c[1] || (c[1] = w(i => t(u)(), ["prevent"])),
     class: "item closable logout"
    }, [c[5] || (c[5] = e("div", {
     class: "icon-logout icon-xs"
    }, null, -1)), e("span", null, m(t(a)("_NEWS_LOGOUT_")), 1)])])) : P("", !0)])) : (f(), v("div", {
     key: 1,
     onClick: c[2] || (c[2] = i => t(g)()),
     class: "item closable"
    }, [c[6] || (c[6] = e("div", {
     class: "icon-user icon-xs"
    }, null, -1)), e("span", null, m(t(a)("_NEWS_LOGIN_")), 1)]))])
   }
  }
 },
 Pe = ["href"],
 Me = ["href"],
 Re = ["href"],
 De = {
  __name: "MenuBody",
  emits: ["toggleShowCategoriesPanel"],
  setup(p, {
   emit: s
  }) {
   const {
    selectedCategorySlug: _,
    toggleShowCategoriesPanel: l
   } = V(), g = s, {
    getInstantGamingHomeUrl: u
   } = W(), {
    getInstantGamingUpcomingGamesUrl: a
   } = W(), {
    t: n
   } = A(), {
    navigateToHome: o,
    isHome: d
   } = F();
   z();
   const S = te();
   $(() => S.name.includes("reviews"));
   const c = () => {
    l(), g("toggleShowCategoriesPanel")
   };
   return (h, i) => {
    const C = Be;
    return f(), v(T, null, [y(C), e("a", {
     class: B(["item closable", {
      selected: t(d)
     }]),
     href: "#",
     onClick: i[0] || (i[0] = w(E => t(o)(), ["prevent"]))
    }, [i[2] || (i[2] = e("div", {
     class: "icon-home icon-xs"
    }, null, -1)), e("span", null, m(t(n)("_NEWS_HOME_")), 1)], 2), e("a", {
     class: B(["item mimic", {
      selected: t(_) !== ""
     }]),
     href: "#",
     onClick: i[1] || (i[1] = w(E => c(), ["prevent"]))
    }, [i[3] || (i[3] = e("div", {
     class: "icon-category icon-xs"
    }, null, -1)), e("span", null, m(t(n)("_NEWS_CATEGORIES_")), 1), i[4] || (i[4] = e("div", {
     class: "icon-arrow icon-xxs home"
    }, null, -1))], 2), e("a", {
     class: "item closable",
     href: `${t(u)()}?utm_source=ign&utm_medium=nav&utm_campaign=shop`,
     target: "_blank"
    }, [i[5] || (i[5] = e("div", {
     class: "icon-cart icon-xs"
    }, null, -1)), e("span", null, m(t(n)("_NEWS_STORE_")), 1)], 8, Pe), e("a", {
     class: "item closable",
     href: `${t(a)()}?utm_source=ign&utm_medium=nav&utm_campaign=upcoming`,
     target: "_blank"
    }, [i[6] || (i[6] = e("div", {
     class: "icon-calendar icon-xs"
    }, null, -1)), e("span", null, m(t(n)("_NEWS_UPCOMING_")), 1)], 8, Me), e("a", {
     class: "item closable",
     href: `${t(u)()}discord`,
     target: "_blank"
    }, [i[7] || (i[7] = e("div", {
     class: "icon-discord icon-xs"
    }, null, -1)), e("span", null, m(t(n)("_NEWS_DISCORD_")), 1)], 8, Re)], 64)
   }
  }
 },
 Ue = "" + new URL("apple.Dn3YCnaR.svg", import.meta.url).href,
 We = "" + new URL("android.C15tQvlh.svg", import.meta.url).href,
 Ke = {
  class: "footer"
 },
 Ge = {
  key: 0,
  class: "apps"
 },
 He = {
  class: "icons"
 },
 Fe = ["href", "title"],
 Ve = ["href"],
 qe = {
  class: "links closable"
 },
 ze = {
  class: "modal-languages"
 },
 Ye = ["href"],
 Xe = ["href"],
 Qe = {
  __name: "MenuFooter",
  setup(p) {
   const {
    lang: s
   } = q(), {
    t: _
   } = A(), {
    locales: l,
    locale: g
   } = ce(), u = z(), {
    isUAGApp: a
   } = se(), n = W().routes.value.networks, o = M(), d = window.appData && window.appData.profilerUrl ? window.appData.profilerUrl : null, S = $(() => l.value.find(h => h.code === g.value).name);
   async function c() {
    o.value.open()
   }
   return (h, i) => {
    const C = Y,
     E = ke;
    return f(), v("div", Ke, [t(a) ? P("", !0) : (f(), v("div", Ge, [...i[0] || (i[0] = [e("a", {
     href: "https://apps.apple.com/us/app/instant-gaming-news/id6471596011",
     title: "iPhone App",
     target: "_blank"
    }, [e("img", {
     src: Ue,
     loading: "lazy",
     alt: "iPhone App",
     height: "48px",
     width: "120px"
    })], -1), e("a", {
     href: "https://play.google.com/store/apps/details?id=com.instantgaming.android.news",
     title: "Android App",
     target: "_blank"
    }, [e("img", {
     src: We,
     loading: "lazy",
     alt: "Android App",
     height: "45px",
     width: "120px"
    })], -1)])])), e("div", He, [(f(!0), v(T, null, H(Object.keys(t(n)), r => (f(), v("a", {
     href: `${t(n)[r]}`,
     title: r,
     target: "_blank",
     rel: "noopener",
     class: B([`socials-${r}`, "socials"])
    }, [e("div", {
     class: B([`icon-${r}`, "icon-s"])
    }, null, 2)], 10, Fe))), 256)), e("a", {
     type: "application/rss+xml",
     href: `https://news.instant-gaming.com/${t(s)}/rss.xml`,
     class: "socials-rss socials",
     title: "RSS",
     target: "_blank"
    }, [...i[1] || (i[1] = [e("div", {
     class: "icon-rss icon-s"
    }, null, -1)])], 8, Ve)]), e("div", qe, [y(C, {
     to: t(u)({
      name: "privacy"
     }),
     transition: {
      name: "slide-right"
     }
    }, {
     default: O(() => [D(m(t(_)("_NEWS_PRIVACY_POLICIES_")), 1)]),
     _: 1
    }, 8, ["to"]), y(C, {
     to: t(u)({
      name: "terms"
     }),
     transition: {
      name: "slide-right"
     }
    }, {
     default: O(() => [D(m(t(_)("_NEWS_CGU_")), 1)]),
     _: 1
    }, 8, ["to"]), y(C, {
     to: t(u)({
      name: "guidelines"
     }),
     transition: {
      name: "slide-right"
     }
    }, {
     default: O(() => [D(m(t(_)("_NEWS_COMMUNITY_GUIDELINES_")), 1)]),
     _: 1
    }, 8, ["to"])]), e("a", {
     href: "#",
     onClick: w(c, ["prevent"]),
     class: "languages"
    }, [i[2] || (i[2] = e("div", {
     class: "icon-location icon-xs"
    }, null, -1)), e("span", null, m(t(S)), 1)]), y(E, {
     ref_key: "modal",
     ref: o
    }, {
     default: O(() => [i[3] || (i[3] = e("div", {
      class: "icon-language icon-xl"
     }, null, -1)), e("h2", null, m(t(_)("_NEWS_SELECT_LANGUAGE_")), 1), e("div", ze, [(f(!0), v(T, null, H(t(l), r => (f(), v("a", {
      key: r.code,
      href: `/${r.code}`,
      class: B([{
       selected: r.code === t(g)
      }])
     }, m(r.name), 11, Ye))), 128))])]),
     _: 1
    }, 512), t(d) ? (f(), v("a", {
     key: 1,
     href: t(d),
     target: "_blank",
     class: "profiler"
    }, "Profiler", 8, Xe)) : P("", !0)])
   }
  }
 },
 Je = {
  id: "header",
  class: "header-news"
 },
 je = {
  class: "categories-container"
 },
 Ze = {
  key: 0,
  class: "outer-container"
 },
 et = {
  __name: "MenuSideBar",
  setup(p) {
   const {
    canShowCategoriesPanel: s
   } = V(), {
    isDesktop: _
   } = se(), l = M(null), g = M(!1);
   ue(g, o => {
    l.value.closest(".header-news").classList.toggle("expanded"), o ? document.addEventListener("click", n) : document.removeEventListener("click", n), document.getElementsByTagName("body")[0].classList.toggle("fixed")
   });
   const u = () => {
    !g.value && !_.value && a()
   };

   function a() {
    g.value = !g.value
   }

   function n(o) {
    (!o.target.closest("header") || o.target.closest(".closable")) && (g.value = !1)
   }
   return (o, d) => {
    const S = we,
     c = Te,
     h = De,
     i = Qe;
    return f(), v(T, null, [e("header", Je, [e("div", {
     ref_key: "toggleButton",
     ref: l,
     class: "display-panel",
     onClick: d[0] || (d[0] = C => a())
    }, [...d[3] || (d[3] = [e("div", {
     class: "icon-burger"
    }, null, -1)])], 512), y(S), e("div", je, [y(_e, {
     name: t(s) ? "slide-left" : "slide-right",
     class: "categories-list",
     mode: "out-in"
    }, {
     default: O(() => [(f(), v("div", {
      key: t(s) ? "categories" : "menu-block"
     }, [t(s) ? (f(), de(c, {
      key: 0,
      onToggleShowCategoriesPanel: d[1] || (d[1] = C => u())
     })) : (f(), v(T, {
      key: 1
     }, [y(h, {
      onToggleShowCategoriesPanel: d[2] || (d[2] = C => u())
     }), y(i)], 64))]))]),
     _: 1
    }, 8, ["name"])])]), t(g) ? (f(), v("div", Ze)) : P("", !0)], 64)
   }
  }
 },
 tt = ["value", "aria-label"],
 st = Object.assign({
  name: "SearchBar"
 }, {
  __name: "SearchBar",
  setup(p) {
   const s = te(),
    {
     t: _
    } = A(),
    {
     isSearchBarOpen: l,
     pushQuery: g,
     redirectToSearch: u,
     searchQuery: a
    } = Ce(),
    n = M(null),
    o = $(() => s.name.includes("search"));
   let d = null;
   s.query.q && S();

   function S() {
    l.value || (l.value = !0, document.addEventListener("click", r), !o.value && n.value && n.value.addEventListener("keypress", R), E())
   }

   function c() {
    l.value && (l.value = !1)
   }

   function h(k) {
    if (d !== null && (clearTimeout(d), d = null), a.value === "") {
     o.value && (d = setTimeout(() => {
      g("", 1)
     }, 250));
     return
    }
    l.value = !0, o.value ? d = setTimeout(() => {
     g(k, 1)
    }, 250) : u(k)
   }

   function i(k) {
    a.value = k.target.value, h(k.target.value)
   }

   function C() {
    a.value = "", h(""), E()
   }

   function E() {
    n.value && n.value.focus()
   }

   function r(k) {
    l.value && n.value.parentNode !== k.target.parentNode && a.value === "" && (c(), document.removeEventListener("click", r))
   }

   function R(k) {
    k.key !== "Enter" || !l.value || a.value !== "" || (n.value.removeEventListener("keypress", R), h(""))
   }
   return ge(() => {
    a.value !== "" ? E() : c()
   }), (k, N) => (f(), v("div", {
    class: B(["search-bar-container", ["search-bar-container", {
     opened: t(l)
    }]]),
    accesskey: "s"
   }, [e("input", {
    onClick: N[0] || (N[0] = x => S()),
    ref_key: "searchBar",
    ref: n,
    class: "search-input button button-secondary blank",
    type: "text",
    value: t(a),
    onInput: i,
    autocomplete: "off",
    "aria-label": t(_)("_NEWS_SEARCH_INPUT_")
   }, null, 40, tt), U(e("div", {
    onClick: N[1] || (N[1] = x => S()),
    class: "icon-search icon-xs"
   }, null, 512), [
    [G, !t(l)]
   ]), U(e("div", {
    class: "icon-backspace icon-s",
    onClick: N[2] || (N[2] = x => C())
   }, null, 512), [
    [G, t(l) && t(a)]
   ]), U(e("div", {
    class: "close-search",
    onClick: N[3] || (N[3] = x => c())
   }, " + ", 512), [
    [G, t(l)]
   ]), N[4] || (N[4] = e("div", {
    class: "icon-search-input"
   }, null, -1))], 2))
  }
 });

function nt() {
 const p = me("region", () => document.querySelector("meta[property=user-region]")?.content);

 function s(_) {
  p.value = _
 }
 return {
  region: p,
  setRegion: s
 }
}
const ot = {
  key: 0,
  class: "cookies",
  id: "cookies-banner"
 },
 at = {
  key: 0
 },
 it = {
  class: "title-cookie"
 },
 lt = {
  class: "title"
 },
 rt = {
  class: "readable"
 },
 ct = {
  class: "actions"
 },
 ut = {
  class: "main"
 },
 dt = {
  key: 1
 },
 _t = {
  class: "details"
 },
 gt = {
  class: "section"
 },
 mt = {
  class: "rule"
 },
 pt = {
  class: "title-small"
 },
 ft = {
  class: "toggle",
  for: "ig-cookies-settings-analytics"
 },
 vt = {
  class: "readable"
 },
 ht = {
  class: "section"
 },
 kt = {
  class: "rule"
 },
 Ct = {
  class: "title-small"
 },
 St = {
  class: "toggle",
  for: "ig-cookies-settings-marketing"
 },
 yt = {
  class: "readable"
 },
 Et = {
  class: "readable"
 },
 Nt = {
  class: "actions"
 },
 bt = {
  class: "main"
 },
 wt = {
  __name: "CookieBanner",
  setup(p) {
   const {
    t: s
   } = A(), {
    lang: _
   } = q(), {
    region: l
   } = nt(), {
    postMessageToAppHandler: g
   } = pe(), u = z();
   let a = M(window.mustShowCookiesConsent || !1),
    n = M(!1),
    o = {
     analytics: !1,
     marketing: !1
    };
   const d = $(() => window.location.host.match(/^(news|www)\.instant-gaming\.com$/) ? "https://consent-api.instant-gaming.com" : "https://consent-api.staging.instant-gaming.com"),
    S = $(() => a.value);

   function c() {
    a.value = !0
   }

   function h() {
    o.analytics = !0, o.marketing = !0, C()
   }

   function i() {
    o.analytics = !1, o.marketing = !1, C()
   }

   function C() {
    a.value = !1, window.dataLayer.push({
     event: "ig_cookies_consent",
     consentMarketingCookies: o.marketing ? "granted" : "denied",
     consentAnalyticsCookies: o.analytics ? "granted" : "denied"
    }), g({
     type: "consent",
     data: {
      marketing: o.marketing ? "true" : "false",
      analytics: o.analytics ? "true" : "false"
     }
    }), fetch(d.value, {
     method: "POST",
     mode: "cors",
     cache: "no-cache",
     body: new URLSearchParams({
      lang: _.value || "en",
      country: l.value || "XX",
      value: JSON.stringify(o),
      version: 1
     })
    })
   }
   return window.askCookiesConsent = function() {
    c()
   }, window.igSetCookiesConsent = function(E) {
    if (E !== "granted" && E !== "denied") throw new Error("Consent value must be either granted or denied");
    return E === "granted" ? h() : i(), !0
   }, (E, r) => {
    const R = Y;
    return t(S) ? (f(), v("div", ot, [t(n) ? P("", !0) : (f(), v("div", at, [e("div", it, [r[7] || (r[7] = e("div", {
     class: "icon-cookies icon-xxxl"
    }, null, -1)), e("span", lt, m(t(s)("_COOKIESBANNER_TITLE_")), 1)]), e("p", rt, m(t(s)("_COOKIESBANNER_MAIN_TEXT_")), 1), e("div", ct, [e("button", {
     class: "button",
     onClick: r[0] || (r[0] = w(k => h(), ["prevent"]))
    }, m(t(s)("_COOKIESBANNER_BTN_ACCEPT_ALL_")), 1), e("div", ut, [e("button", {
     class: "button button-secondary",
     onClick: r[1] || (r[1] = w(k => J(n) ? n.value = !0 : n = !0, ["prevent"]))
    }, m(t(s)("_COOKIESBANNER_BTN_CUSTOMIZE_")), 1), e("button", {
     class: "button button-secondary",
     onClick: r[2] || (r[2] = w(k => i(), ["prevent"]))
    }, m(t(s)("_COOKIESBANNER_BTN_ESSENTIALS_")), 1)])])])), t(n) ? (f(), v("div", dt, [e("div", _t, [e("div", gt, [e("div", mt, [e("span", pt, m(t(s)("_COOKIESBANNER_ANALYTICAL_TITLE_")), 1), e("label", ft, [U(e("input", {
     type: "checkbox",
     "onUpdate:modelValue": r[3] || (r[3] = k => t(o).analytics = k),
     class: "onoffswitch-checkbox ig-profile-toggle-switch",
     id: "ig-cookies-settings-analytics"
    }, null, 512), [
     [j, t(o).analytics]
    ]), r[8] || (r[8] = e("span", {
     class: "slider"
    }, null, -1))])]), e("p", vt, m(t(s)("_COOKIESBANNER_ANALYTICAL_TEXT_")), 1)]), e("div", ht, [e("div", kt, [e("span", Ct, m(t(s)("_COOKIESBANNER_MARKETING_TITLE_")), 1), e("label", St, [U(e("input", {
     type: "checkbox",
     "onUpdate:modelValue": r[4] || (r[4] = k => t(o).marketing = k),
     class: "onoffswitch-checkbox ig-profile-toggle-switch",
     id: "ig-cookies-settings-marketing"
    }, null, 512), [
     [j, t(o).marketing]
    ]), r[9] || (r[9] = e("span", {
     class: "slider"
    }, null, -1))])]), e("p", yt, m(t(s)("_COOKIESBANNER_MARKETING_TEXT_")), 1)]), e("p", Et, [D(m(t(s)("_COOKIESBANNER_VIEW_DETAILS_")) + " ", 1), y(R, {
     to: t(u)({
      name: "privacy"
     })
    }, {
     default: O(() => [D(m(t(s)("_FOOTER_4_")), 1)]),
     _: 1
    }, 8, ["to"])])]), e("div", Nt, [e("div", bt, [e("button", {
     class: "button button-secondary",
     onClick: r[5] || (r[5] = w(k => J(n) ? n.value = !1 : n = !1, ["prevent"]))
    }, m(t(s)("_COOKIESBANNER_BTN_BACK_")), 1), e("button", {
     class: "button",
     onClick: r[6] || (r[6] = w(k => C(), ["prevent"]))
    }, m(t(s)("_COOKIESBANNER_BTN_SAVE_")), 1)])])])) : P("", !0)])) : P("", !0)
   }
  }
 },
 $t = ["title", "href"],
 xt = {
  id: "news-app",
  class: "news-content"
 },
 Pt = {
  __name: "default",
  setup(p) {
   const {
    refreshHome: s
   } = F(), {
    t: _
   } = A(), {
    getNewsDomain: l
   } = ee();

   function g() {
    const u = document.getElementsByTagName("body")[0],
     a = window.scrollY;
    u.classList.contains("scrolled") && a <= 0 ? u.classList.remove("scrolled") : !u.classList.contains("scrolled") && a > 0 && u.classList.add("scrolled")
   }
   return addEventListener("scroll", g), g(), (u, a) => {
    const n = Ne,
     o = et,
     d = st,
     S = wt;
    return f(), v(T, null, [y(n, {
     throttle: 50
    }), e("a", {
     class: "logo-news logo-mobile",
     onClick: a[0] || (a[0] = w(c => t(s)(), ["prevent"])),
     title: t(_)("_NEWS_HOME_"),
     href: t(l)(!0)
    }, null, 8, $t), e("div", xt, [y(o), fe(u.$slots, "default")]), y(d), y(S)], 64)
   }
  }
 };
export {
 Pt as
 default
};