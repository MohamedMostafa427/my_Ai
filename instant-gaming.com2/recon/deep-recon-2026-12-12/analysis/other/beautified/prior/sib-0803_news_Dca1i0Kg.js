import {
 e as Je,
 r as Se,
 f as D,
 s as Qe,
 g as ee,
 h as e,
 i as ue,
 j as J,
 k as Ze,
 l as ce,
 m as ne,
 n as U,
 p as $,
 q as Q,
 v as Ee,
 x as q,
 o as v,
 c as y,
 y as R,
 a as t,
 t as b,
 z as te,
 T as et,
 A as be,
 b as W,
 F as B,
 B as z,
 C as Te,
 D as oe,
 E as tt,
 G as $e,
 H as nt,
 I as Pe,
 w as ke,
 d as Ne,
 J as de,
 K as Le,
 L as Ae,
 M as ot,
 N as st,
 O as at,
 P as lt
} from "#entry";
import {
 u as Ce
} from "./j1fBrAyu.js";
import {
 _ as se,
 u as Ie
} from "./DdCdkcpR.js";
import {
 u as xe
} from "./DvLpOZga.js";
import {
 _ as Me
} from "./Cl6kmAhr.js";
import {
 u as it
} from "./CZdTPPXP.js";
const rt = typeof window < "u" && typeof document < "u";
typeof WorkerGlobalScope < "u" && globalThis instanceof WorkerGlobalScope;
const ut = Object.prototype.toString,
 ct = u => ut.call(u) === "[object Object]";

function ie(u) {
 return Array.isArray(u) ? u : [u]
}

function dt(u, d, c) {
 return Je(u, d, {
  ...c,
  immediate: !0
 })
}
const ft = rt ? window : void 0;

function _t(u) {
 var d;
 const c = ee(u);
 return (d = c?.$el) !== null && d !== void 0 ? d : c
}

function re(...u) {
 const d = (r, l, p, f) => (r.addEventListener(l, p, f), () => r.removeEventListener(l, p, f)),
  c = D(() => {
   const r = ie(ee(u[0])).filter(l => l != null);
   return r.every(l => typeof l != "string") ? r : void 0
  });
 return dt(() => {
  var r, l;
  return [(r = (l = c.value) === null || l === void 0 ? void 0 : l.map(p => _t(p))) !== null && r !== void 0 ? r : [ft].filter(p => p != null), ie(ee(c.value ? u[1] : u[0])), ie(e(c.value ? u[2] : u[1])), ee(c.value ? u[3] : u[2])]
 }, ([r, l, p, f], i, s) => {
  if (!r?.length || !l?.length || !p?.length) return;
  const n = ct(f) ? {
    ...f
   } : f,
   m = r.flatMap(g => l.flatMap(o => p.map(S => d(g, o, S, n))));
  s(() => {
   m.forEach(g => g())
  })
 }, {
  flush: "post"
 })
}

function vt(u, d = {}) {
 const {
  threshold: c = 50,
  onSwipe: r,
  onSwipeEnd: l,
  onSwipeStart: p,
  passive: f = !0
 } = d, i = Se({
  x: 0,
  y: 0
 }), s = Se({
  x: 0,
  y: 0
 }), n = D(() => i.x - s.x), m = D(() => i.y - s.y), {
  max: g,
  abs: o
 } = Math, S = D(() => g(o(n.value), o(m.value)) >= c), P = Qe(!1), T = D(() => S.value ? o(n.value) > o(m.value) ? n.value > 0 ? "left" : "right" : m.value > 0 ? "up" : "down" : "none"), k = w => [w.touches[0].clientX, w.touches[0].clientY], C = (w, E) => {
  i.x = w, i.y = E
 }, M = (w, E) => {
  s.x = w, s.y = E
 }, I = {
  passive: f,
  capture: !f
 }, Y = w => {
  P.value && l?.(w, T.value), P.value = !1
 }, O = [re(u, "touchstart", w => {
  if (w.touches.length !== 1) return;
  const [E, N] = k(w);
  C(E, N), M(E, N), p?.(w)
 }, I), re(u, "touchmove", w => {
  if (w.touches.length !== 1) return;
  const [E, N] = k(w);
  M(E, N), I.capture && !I.passive && Math.abs(n.value) > Math.abs(m.value) && w.preventDefault(), !P.value && S.value && (P.value = !0), P.value && r?.(w)
 }, I), re(u, ["touchend", "touchcancel"], Y, I)];
 return {
  isSwiping: P,
  direction: T,
  coordsStart: i,
  coordsEnd: s,
  lengthX: n,
  lengthY: m,
  stop: () => O.forEach(w => w())
 }
}

function Ve() {
 const {
  youtubeVideos: u
 } = ue(), {
  getAPIUrl: d
 } = J(), {
  getSsid: c
 } = Ze(), {
  isUserLogged: r
 } = ce(), l = ne("seenVideoIds", () => []);

 function p() {
  !u.value || u.value.length === 0 || (l.value = u.value.filter(s => s.isSeen === !0).map(s => s.videoId))
 }
 async function f(s) {
  if (!(!r.value || !s || l.value.includes(s))) {
   l.value.push(s);
   try {
    await $fetch(d("shorts/seen"), {
     method: "POST",
     body: {
      videoId: s,
      usid: c()
     }
    })
   } catch {
    const m = l.value.indexOf(s);
    m > -1 && l.value.splice(m, 1)
   }
  }
 }

 function i(s) {
  return s ? l.value.includes(s) : !0
 }
 return {
  markShortAsSeen: f,
  isShortSeen: i,
  initializeSeenState: p,
  seenVideoIds: l
 }
}
const De = globalThis.setInterval,
 ht = {
  class: "shorts-viewer-container"
 },
 pt = ["aria-label"],
 mt = {
  class: "shorts-player-wrap"
 },
 yt = {
  key: 0,
  class: "shorts-player-placeholder"
 },
 gt = {
  class: "shorts-nav"
 },
 wt = ["disabled", "aria-label"],
 St = ["disabled", "aria-label"],
 bt = {
  class: "shorts-indicator"
 },
 Re = {
  __name: "UtilsShortsViewer",
  setup(u, {
   expose: d
  }) {
   const {
    youtubeVideos: c
   } = ue(), {
    isDesktop: r
   } = Ce(), {
    markShortAsSeen: l
   } = Ve(), {
    t: p
   } = U(), f = $(!1), i = $(0), s = D(() => (c.value || []).map(a => a?.videoId).filter(Boolean));
   let n = null,
    m = !1,
    g = !1,
    o = null;
   const S = new Promise(a => {
    o = a
   });
   let P = !1,
    T = !0,
    k = 100,
    C = null,
    M = 0;
   const I = $(0),
    Y = $(0),
    O = $(0),
    H = $(!1),
    w = $(null),
    E = $(!1),
    N = $(!1);
   let G = null;
   const X = D(() => f.value && !r.value && (E.value || m === !1 || N.value === !1));
   vt(w, {
    threshold: 50,
    onSwipeEnd(a, _) {
     if (r.value || !f.value) return;
     const A = Date.now();
     A - M < 250 || (M = A, _ === "down" ? F() : _ === "left" ? K() : _ === "right" && ae())
    }
   });

   function h(a) {
    G = a || null, N.value = !1, E.value = !0
   }

   function L(a) {
    if (r.value || !f.value) return;
    const _ = a.touches?.[0];
    _ && (I.value = _.clientX, Y.value = _.clientY, O.value = Date.now(), H.value = !0)
   }

   function j(a) {
    if (r.value || !f.value) {
     V();
     return
    }
    const _ = Date.now();
    if (_ - M < 250) {
     V();
     return
    }
    const A = a.changedTouches?.[0];
    if (!A || !H.value) {
     V();
     return
    }
    const ge = A.clientX - I.value,
     je = A.clientY - Y.value,
     Xe = Math.abs(ge),
     Fe = Math.abs(je),
     Ke = _ - O.value,
     we = 10;
    Ke <= 250 && Xe <= we && Fe <= we && (M = _, We()), V()
   }

   function x() {
    V()
   }

   function V() {
    H.value = !1, I.value = 0, Y.value = 0, O.value = 0
   }

   function Ye() {
    fe(), C = De(() => {
     if (!(!f.value || !n || !m)) try {
      if (typeof n.isMuted == "function" && (T = !!n.isMuted()), typeof n.getVolume == "function") {
       const a = n.getVolume();
       typeof a == "number" && !Number.isNaN(a) && (k = Math.max(0, Math.min(100, a)))
      }
     } catch {}
    }, 300)
   }

   function fe() {
    C && (clearInterval(C), C = null)
   }

   function _e() {
    if (!(!n || !m)) {
     try {
      typeof n.setVolume == "function" && n.setVolume(k)
     } catch {}
     if (T) {
      try {
       n.mute()
      } catch {}
      return
     }
     try {
      n.unMute()
     } catch {}
    }
   }

   function Z() {
    if (fe(), !!n) {
     try {
      n.stopVideo()
     } catch {}
     try {
      n.destroy()
     } catch {}
     n = null, m = !1, E.value = !0, N.value = !1
    }
   }

   function Oe(a) {
    i.value = Math.max(0, Math.min(a, s.value.length - 1)), M = 0, V()
   }
   async function Ge(a = 0) {
    !s.value.length || P || (P = !0, Oe(a), f.value = !0, h(s.value[i.value]), le(!0), be(async () => {
     try {
      if (!f.value) return;
      await Ue(), Z(), pe()
     } finally {
      P = !1
     }
    }))
   }

   function F() {
    f.value = !1, le(!1), Z(), V(), M = 0, E.value = !1, N.value = !1, G = null
   }

   function ae() {
    i.value <= 0 || (i.value--, ve(!0))
   }

   function K() {
    i.value >= s.value.length - 1 || (i.value++, ve(!0))
   }

   function ve(a = !1) {
    if (!n || !m) return;
    const _ = s.value[i.value];
    if (_) {
     l(_), h(_);
     try {
      if (typeof n.isMuted == "function" && (T = !!n.isMuted()), typeof n.getVolume == "function") {
       const A = n.getVolume();
       typeof A == "number" && !Number.isNaN(A) && (k = Math.max(0, Math.min(100, A)))
      }
     } catch {}
     try {
      n.loadVideoById({
       videoId: _,
       startSeconds: 0
      })
     } catch {
      try {
       n.cueVideoById({
        videoId: _,
        startSeconds: 0
       })
      } catch {}
     }
     if (a) {
      _e();
      try {
       n.playVideo()
      } catch {}
     }
    }
   }

   function We() {
    if (!(!n || !m)) try {
     if (n.getPlayerState?.() === window.YT.PlayerState.PLAYING) {
      n.pauseVideo();
      return
     }
     n.playVideo()
    } catch {}
   }

   function le(a) {
    typeof document > "u" || (document.body.style.overflow = a ? "hidden" : "")
   }
   async function Ue() {
    window.YT && window.YT.Player || (he(), await S)
   }

   function he() {
    if (window.YT && window.YT.Player) {
     typeof o == "function" && (o(), o = null);
     return
    }
    if (g) return;
    if (g = !0, !document.getElementById("youtube-iframe-api")) {
     const _ = document.createElement("script");
     _.id = "youtube-iframe-api", _.src = "https://www.youtube.com/iframe_api";
     const A = document.getElementsByTagName("script")[0];
     A.parentNode.insertBefore(_, A)
    }
    const a = window.onYouTubeIframeAPIReady;
    window.onYouTubeIframeAPIReady = () => {
     if (typeof a == "function") try {
      a()
     } catch {}
     g = !1, typeof o == "function" && (o(), o = null)
    }
   }

   function pe() {
    if (n) return;
    const a = s.value[i.value];
    a && (n = new window.YT.Player("shorts-player", {
     height: "100%",
     width: "100%",
     videoId: a,
     playerVars: {
      playsinline: 1,
      controls: 1,
      rel: 0,
      autoplay: 1
     },
     events: {
      onReady: He,
      onStateChange: qe,
      onError: ze
     }
    }))
   }

   function He(a) {
    m = !0, l(s.value[i.value]), _e();
    try {
     a.target.playVideo()
    } catch {}
    Ye()
   }

   function qe(a) {
    if (n) {
     try {
      typeof n.isMuted == "function" && (T = !!n.isMuted())
     } catch {}
     if (a.data === window.YT.PlayerState.PLAYING) {
      let _ = null;
      try {
       _ = a?.target?.getVideoData?.()?.video_id || null
      } catch {}
      G && _ && G === _ && (N.value = !0, E.value = !1)
     }
     a.data === window.YT.PlayerState.ENDED && i.value < s.value.length - 1 && setTimeout(() => {
      K()
     }, 300)
    }
   }

   function ze(a) {
    if (i.value < s.value.length - 1) {
     K();
     return
    }
    F()
   }

   function me(a) {
    f.value && (a.key === "Escape" ? (a.preventDefault(), F()) : a.key === "ArrowLeft" ? (a.preventDefault(), ae()) : a.key === "ArrowRight" && (a.preventDefault(), K()))
   }

   function ye() {
    if (f.value) {
     if (document.hidden === !0) {
      try {
       n?.pauseVideo?.()
      } catch {}
      return
     }
     h(s.value[i.value]), Z(), be(() => {
      f.value && pe()
     })
    }
   }
   return Q(() => {
    he(), document.addEventListener("keydown", me), document.addEventListener("visibilitychange", ye)
   }), Ee(() => {
    document.removeEventListener("keydown", me), document.removeEventListener("visibilitychange", ye), le(!1), Z()
   }), d({
    open: Ge,
    close: F
   }), (a, _) => (v(), q(et, {
    to: "body"
   }, [e(f) ? (v(), y("div", {
    key: 0,
    class: "shorts-viewer-overlay",
    onClick: te(F, ["self"])
   }, [t("div", ht, [t("button", {
    class: "shorts-viewer-close",
    onClick: F,
    "aria-label": e(p)("_NEWS_CLOSE_")
   }, [..._[0] || (_[0] = [t("div", {
    class: "icon-close icon-s"
   }, null, -1)])], 8, pt), t("div", mt, [_[2] || (_[2] = t("div", {
    id: "shorts-player",
    class: "shorts-player"
   }, null, -1)), e(X) ? (v(), y("div", yt, [..._[1] || (_[1] = [t("div", {
    class: "shorts-player-placeholder-inner"
   }, [t("div", {
    class: "shorts-player-placeholder-spinner"
   })], -1)])])) : R("", !0), e(r) ? R("", !0) : (v(), y("div", {
    key: 1,
    ref_key: "gestureLayerRef",
    ref: w,
    class: "shorts-gesture-layer",
    onTouchstartPassive: L,
    onTouchendPassive: j,
    onTouchcancelPassive: x
   }, null, 544))]), t("div", gt, [t("button", {
    class: "button button-secondary shorts-nav-btn shorts-nav-prev",
    disabled: e(i) === 0,
    onClick: ae,
    "aria-label": e(p)("_NEWSARTICLE_PREVIOUS_")
   }, [..._[3] || (_[3] = [t("div", {
    class: "icon-arrow icon-s"
   }, null, -1)])], 8, wt), t("button", {
    class: "button button-secondary shorts-nav-btn shorts-nav-next",
    disabled: e(i) === e(s).length - 1,
    onClick: K,
    "aria-label": e(p)("_NEWSARTICLE_NEXT_")
   }, [..._[4] || (_[4] = [t("div", {
    class: "icon-arrow icon-s"
   }, null, -1)])], 8, St)]), t("div", bt, b(e(i) + 1) + " / " + b(e(s).length), 1)])])) : R("", !0)]))
  }
 },
 Et = {
  key: 0,
  class: "shorts-bubbles"
 },
 Tt = {
  class: "headline"
 },
 $t = ["href"],
 Pt = ["onClick", "title"],
 kt = {
  class: "bubble-image"
 },
 Nt = ["src", "alt"],
 Lt = ["href"],
 At = {
  __name: "HomeShortsContainer",
  setup(u) {
   const {
    t: d
   } = U(), {
    youtubeVideos: c,
    youtubeChannel: r
   } = ue(), {
    markShortAsSeen: l,
    isShortSeen: p,
    initializeSeenState: f
   } = Ve(), {
    isUserLogged: i
   } = ce(), s = $(null), n = D(() => `https://www.youtube.com/${r.value}`);

   function m(o) {
    return `https://img.youtube.com/vi/${o}/mqdefault.jpg`
   }

   function g(o, S) {
    l(o), s.value && s.value.open(S)
   }
   return Q(() => {
    f()
   }), (o, S) => {
    const P = Re;
    return v(), y(B, null, [e(c).length > 0 ? (v(), y("section", Et, [t("div", Tt, [S[0] || (S[0] = t("h3", null, " Video News ", -1)), t("a", {
     href: e(n),
     target: "_blank",
     class: "button button-secondary"
    }, b(e(d)("_NEWS_SEE_ALL_")), 9, $t)]), (v(!0), y(B, null, z(e(c), (T, k) => (v(), y("div", {
     key: T.videoId,
     class: Te(["shorts-bubble", {
      new: e(i) && !e(p)(T.videoId)
     }]),
     type: "button",
     onClick: C => g(T.videoId, k),
     title: T.title
    }, [t("div", kt, [t("picture", null, [t("img", {
     class: "thumbnail",
     src: m(T.videoId),
     alt: T.title,
     loading: "lazy"
    }, null, 8, Nt)])]), t("span", null, b(T.title), 1)], 10, Pt))), 128)), t("a", {
     href: e(n),
     target: "_blank",
     class: "view-more button button-secondary"
    }, [...S[1] || (S[1] = [t("div", {
     class: "icon-add icon-xs"
    }, null, -1)])], 8, Lt)])) : R("", !0), W(P, {
     ref_key: "shortsViewerRef",
     ref: s
    }, null, 512)], 64)
   }
  }
 },
 Ct = {
  class: "highlighted-container"
 },
 It = {
  class: "listing-news listing-slider listing-horizontal"
 },
 xt = {
  __name: "HomeBreakingNews",
  props: ["content"],
  setup(u) {
   const {
    t: d
   } = U(), c = u, {
    content: r
   } = oe(c);
   return (l, p) => {
    const f = se;
    return v(), y("section", Ct, [t("h1", null, b(e(d)("_NEWSHOME_HIGHLIGHTED_")), 1), t("div", It, [(v(!0), y(B, null, z(e(r), (i, s) => (v(), q(f, {
     key: s,
     article: i,
     "can-display-video": !1
    }, null, 8, ["article"]))), 128))])])
   }
  }
 };

function Be() {
 const u = ne("canShowBreakingNews", () => !0);

 function d(c) {
  typeof c == "boolean" && (u.value = c)
 }
 return {
  canShowBreakingNews: u,
  setCanShowBreakingNews: d
 }
}
const Mt = {
  key: 0
 },
 Vt = ["aria-label"],
 Dt = {
  class: "pagination"
 },
 Rt = {
  key: 0
 },
 Bt = ["onClick"],
 Yt = {
  key: 1
 },
 Ot = {
  key: 1
 },
 Gt = {
  __name: "ListingContainer",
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
  emits: ["sectionChange"],
  setup(u, {
   emit: d
  }) {
   const {
    getAPIUrl: c
   } = J(), {
    t: r
   } = U(), {
    setCanShowBreakingNews: l
   } = Be();
   ce();
   const {
    client: p
   } = tt(), f = u, {
    content: i,
    totalPageCount: s,
    pageCountBySection: n,
    type: m
   } = oe(f);
   let g = $(1),
    o = $(1),
    S = !1,
    P = !0;
   const T = d,
    k = Math.ceil(s.value / n.value),
    C = D(() => [...i.value].sort((h, L) => h.published_at - L.published_at).find(h => {
     if (h.published_at > p.value.last_visit) return h
    }) ?? null),
    M = D(() => {
     let h = [];
     return k <= 1 || (o.value > 1 && (o.value > 2 && (h.push(1), o.value > 3 && h.push("...")), h.push(o.value - 1)), h.push(o.value), o.value < k && (h.push(o.value + 1), o.value < k - 2 && h.push("..."), o.value < k - 1 && h.push(k))), h
    }),
    I = D(() => o.value > 1 || g.value === n.value && g.value < s.value);
   async function Y() {
    if (S || g.value === s.value) return !1;
    S = !0;
    let h = g.value + 1;
    await xe(c(`articles/${m.value}?page=${h}`), "$0JV3jqKq1f").then(L => {
     let {
      data: j
     } = L;
     g.value = h, H(j.value.content.latestNews), S = !1, g.value % n.value === 0 && (P = !1)
    })
   }

   function O(h) {
    return C.value !== null && typeof C.value == "object" && "id" in C.value && C.value.id === h.id
   }

   function H(h) {
    h.forEach(L => {
     i.value.push(L)
    })
   }

   function w(h) {
    if (typeof h != "number") return !1;
    G(h)
   }

   function E() {
    if (o.value === 1) return !1;
    G(o.value - 1)
   }

   function N() {
    if (o.value === k) return !1;
    G(o.value + 1)
   }

   function G(h) {
    i.value.splice(0, i.value.length), o.value = h, g.value = (o.value - 1) * n.value, P = !0, l(h === 1), T("sectionChange", h), Y()
   }

   function X() {
    if (!P) return !1;
    Math.max(window.scrollY, document.documentElement.scrollTop, document.body.scrollTop) + window.innerHeight >= Math.round(document.documentElement.offsetHeight * .5) && Y()
   }
   return $e(() => {
    window.onscroll = () => X()
   }), Q(() => {
    window.onscroll = () => X()
   }), nt(() => {
    window.onscroll = () => null
   }), (h, L) => {
    const j = se;
    return v(), y(B, null, [(v(!0), y(B, null, z(e(i), (x, V) => (v(), q(j, {
     key: V,
     article: x,
     "can-display-video": !0,
     "can-show-separator": O(x)
    }, null, 8, ["article", "can-show-separator"]))), 128)), e(S) ? (v(), y("div", Mt, b(e(r)("_NEWS_LOADING_")), 1)) : R("", !0), e(I) ? (v(), y("nav", {
     key: 1,
     "aria-label": e(r)("_MENU_NAV_PAGINATION_")
    }, [t("ol", Dt, [e(o) !== 1 ? (v(), y("li", Rt, [t("a", {
     class: "arrow left",
     onClick: L[0] || (L[0] = te(x => E(), ["prevent"]))
    }, [...L[2] || (L[2] = [t("div", {
     class: "icon-arrow icon-xs"
    }, null, -1)])])])) : R("", !0), (v(!0), y(B, null, z(e(M), x => (v(), y("li", {
     class: Te(["section-item", {
      selected: x === e(o),
      dotted: x === "..."
     }])
    }, [x !== e(o) && x !== "..." ? (v(), y("a", {
     key: 0,
     onClick: te(V => w(x), ["prevent"])
    }, b(x), 9, Bt)) : (v(), y("span", Yt, b(x), 1))], 2))), 256)), e(o) !== e(k) ? (v(), y("li", Ot, [t("a", {
     class: "arrow right",
     onClick: L[1] || (L[1] = te(x => N(), ["prevent"]))
    }, [...L[3] || (L[3] = [t("div", {
     class: "icon-arrow icon-xs"
    }, null, -1)])])])) : R("", !0)])], 8, Vt)) : R("", !0)], 64)
   }
  }
 },
 Wt = {
  class: "listing-news listing-vertical"
 },
 Ut = {
  __name: "HomeLatestNews",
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
  setup(u) {
   const {
    t: d
   } = U(), c = $(), r = function() {
    window.scrollTo({
     top: 0
    })
   };
   return (l, p) => {
    const f = Gt;
    return v(), y(B, null, [t("h2", {
     ref_key: "topElement",
     ref: c
    }, b(e(d)("_NEWSHOME_LATEST_NEWS_")), 513), t("div", Wt, [W(f, {
     onSectionChange: r,
     content: u.content,
     "total-page-count": u.totalPageCount,
     type: "latest"
    }, null, 8, ["content", "total-page-count"])])], 64)
   }
  }
 },
 Ht = {
  key: 0,
  class: "reviews"
 },
 qt = {
  class: "headline"
 },
 zt = {
  class: "listing-news"
 },
 jt = {
  __name: "PanelReviews",
  props: ["content"],
  setup(u) {
   const {
    t: d
   } = U(), c = Pe(), r = u, {
    content: l
   } = oe(r);
   return (p, f) => {
    const i = Me,
     s = se;
    return e(l) && e(l).length ? (v(), y("section", Ht, [t("div", qt, [t("h3", null, b(e(d)("_NEWSHOME_LAST_REVIEWS_")), 1), W(i, {
     to: e(c)({
      name: "reviews"
     }),
     transition: {
      name: "slide-right"
     },
     class: "button button-secondary"
    }, {
     default: ke(() => [Ne(b(e(d)("_NEWS_SEE_ALL_")), 1)]),
     _: 1
    }, 8, ["to"])]), t("div", zt, [(v(!0), y(B, null, z(e(l), (n, m) => (v(), q(s, {
     key: m,
     article: n,
     "can-display-video": !1
    }, null, 8, ["article"]))), 128))])])) : R("", !0)
   }
  }
 },
 Xt = {
  class: "headline"
 },
 Ft = {
  class: "listing-news articles"
 },
 Kt = {
  __name: "PanelStories",
  props: ["content"],
  setup(u) {
   const {
    t: d
   } = U(), c = Pe(), r = u, {
    content: l
   } = oe(r);
   return (p, f) => {
    const i = Me,
     s = se;
    return v(), y("section", null, [t("div", Xt, [t("h3", null, b(e(d)("_NEWSHOME_LAST_STORIES_")), 1), W(i, {
     to: e(c)({
      name: "stories"
     }) + "?page=1",
     transition: {
      name: "slide-right"
     },
     class: "button button-secondary"
    }, {
     default: ke(() => [Ne(b(e(d)("_NEWS_SEE_ALL_")), 1)]),
     _: 1
    }, 8, ["to"])]), t("div", Ft, [(v(!0), y(B, null, z(e(l), (n, m) => (v(), q(s, {
     key: m,
     article: n,
     "can-display-video": !1
    }, null, 8, ["article"]))), 128))])])
   }
  }
 },
 Jt = {
  class: "headline"
 },
 Qt = ["href", "title"],
 Zt = {
  class: "trending-container"
 },
 en = ["href"],
 tn = {
  class: "cover"
 },
 nn = ["alt", "src"],
 on = {
  class: "content"
 },
 sn = {
  class: "text"
 },
 an = {
  class: "date"
 },
 ln = {
  class: "tag"
 },
 rn = {
  class: "number"
 },
 un = {
  class: "price"
 },
 cn = {
  __name: "PanelTrendingGames",
  setup(u) {
   const {
    routes: d,
    getInstantGamingProductUrl: c,
    getInstantGamingProductCoverUrl: r
   } = J(), {
    getInstantGamingDomain: l
   } = de(), {
    format: p
   } = Ie();
   Le();
   const {
    ProductCoverSize: f
   } = Ae(), {
    t: i
   } = U(), s = ne("trending"), n = `${l()}${d.value.search}`;
   return (m, g) => (v(), y("section", null, [t("div", Jt, [t("h3", null, b(e(i)("_NEWS_TRENDING_GAMES_")), 1), t("a", {
    href: `${n}?utm_source=ign&utm_campaign=trendings`,
    target: "_blank",
    title: e(i)("_NEWS_TRENDING_GAMES_"),
    class: "button button-secondary"
   }, b(e(i)("_NEWS_SEE_ALL_")), 9, Qt)]), t("div", Zt, [(v(!0), y(B, null, z(e(s), (o, S) => (v(), y("a", {
    key: S,
    href: `${e(c)(o)}?utm_source=ign&utm_campaign=productTrending`,
    target: "_blank",
    class: "item"
   }, [t("picture", tn, [t("img", {
    class: "picture",
    loading: "lazy",
    alt: o.name,
    src: e(r)(o, e(f)["150_86"])
   }, null, 8, nn)]), t("div", on, [t("div", sn, b(o.name), 1), t("div", an, [t("div", ln, b(o.type), 1), t("div", rn, b(e(p)(o.avail_date)), 1)])]), t("div", un, b(o.price) + "€", 1)], 8, en))), 128))])]))
  }
 },
 dn = {
  class: "headline"
 },
 fn = ["href", "title"],
 _n = {
  class: "awaited-container"
 },
 vn = ["href"],
 hn = {
  class: "cover"
 },
 pn = ["alt", "src"],
 mn = {
  class: "content"
 },
 yn = {
  class: "text"
 },
 gn = {
  class: "date"
 },
 wn = {
  class: "tag"
 },
 Sn = {
  class: "number"
 },
 bn = {
  __name: "PanelMostAwaited",
  setup(u) {
   const {
    routes: d,
    getInstantGamingProductUrl: c,
    getInstantGamingProductCoverUrl: r
   } = J(), {
    ProductCoverSize: l
   } = Ae(), {
    getInstantGamingDomain: p
   } = de(), {
    format: f
   } = Ie();
   Le();
   const {
    t: i
   } = U(), s = ne("mostAwaited"), n = `${p()}${d.value.preorders}`;
   return (m, g) => (v(), y("section", null, [t("div", dn, [t("h3", null, b(e(i)("_NEWS_MOST_AWAITED_")), 1), t("a", {
    href: `${n}?utm_source=ign&utm_campaign=awaited`,
    target: "_blank",
    title: e(i)("_NEWS_MOST_AWAITED_"),
    class: "button button-secondary"
   }, b(e(i)("_NEWS_SEE_ALL_")), 9, fn)]), t("div", _n, [(v(!0), y(B, null, z(e(s), (o, S) => (v(), y("a", {
    key: S,
    href: `${e(c)(o)}?utm_source=ign&utm_campaign=productAwaited`,
    target: "_blank",
    class: "item"
   }, [t("div", hn, [t("picture", null, [t("img", {
    class: "picture",
    loading: "lazy",
    alt: o.name,
    src: e(r)(o, e(l)["150_86"])
   }, null, 8, pn)])]), t("div", mn, [t("div", yn, b(o.name), 1), t("div", gn, [t("div", wn, b(o.type), 1), t("div", Sn, b(e(f)(o.avail_date)), 1)])])], 8, vn))), 128))])]))
  }
 };

function En() {
 const d = $(!1);
 let c = null;

 function r(l) {
  d.value = l.matches
 }
 return Q(() => {
  c = window.matchMedia("(max-width: 999px)"), d.value = c.matches, c.addEventListener("change", r)
 }), Ee(() => {
  c?.removeEventListener("change", r)
 }), {
  isMobileLayout: d
 }
}
const Tn = {
  id: "news-home",
  class: "news-container home"
 },
 $n = {
  class: "news"
 },
 Pn = {
  class: "columns-container"
 },
 kn = {
  class: "panel-left"
 },
 Nn = {
  class: "panel-store panel-home"
 },
 Dn = Object.assign({
  name: "HomePage"
 }, {
  __name: "index",
  async setup(u) {
   let d, c;
   ot();
   const {
    buildMetas: r
   } = it(), {
    getNewsDomain: l
   } = de(), {
    getAPIUrl: p
   } = J();
   U();
   const {
    canShowBreakingNews: f
   } = Be(), {
    pageTransitionState: i
   } = st(), {
    isDesktop: s
   } = Ce(), {
    isMobileLayout: n
   } = En();
   let m = window.appData && window.appData.content.homeDataPreloaded;
   const g = m ? window.appData : ([d, c] = at(() => xe(p("home"), "$orW8SXrfeA")), d = await d, c(), d).data.value,
    o = $(g.content.latestNews),
    S = $(g.content.latestBreakingNews),
    P = $(g.content.latestStories),
    T = $(g.content.latestReviews),
    k = g.content.totalPageCount,
    C = $(0),
    M = D(() => "index" in i.value && i.value.index);
   let I = null;

   function Y() {
    let N = 0;
    I = De(() => {
     N >= 1e3 && clearInterval(I), N += 10, M.value && O()
    }, 10)
   }

   function O() {
    I !== null && clearInterval(I), window.history.state.forward === null && C.value > 0 && H()
   }

   function H() {
    setTimeout(() => {
     window.scrollTo(0, C.value)
    }, 30)
   }
   return $e(() => {
    s.value ? O() : Y()
   }), lt(() => {
    C.value = window.scrollY
   }), Q(() => {
    H()
   }), r(g.content.meta.title, g.content.meta.description, "Instant, gaming, news, video, games", l(!0)), m && (window.appData.content.homeDataPreloaded = !1), (w, E) => {
    const N = At,
     G = xt,
     X = Ut,
     h = jt,
     L = Kt,
     j = cn,
     x = bn,
     V = Re;
    return v(), y("main", Tn, [t("div", $n, [e(n) ? (v(), q(N, {
     key: 0
    })) : R("", !0), e(f) ? (v(), q(G, {
     key: 1,
     content: e(S)
    }, null, 8, ["content"])) : R("", !0), t("div", Pn, [t("section", kn, [W(X, {
     content: e(o),
     "total-page-count": e(k)
    }, null, 8, ["content", "total-page-count"])]), E[0] || (E[0] = t("hr", null, null, -1)), t("section", Nn, [e(n) ? R("", !0) : (v(), q(N, {
     key: 0
    })), W(h, {
     content: e(T)
    }, null, 8, ["content"]), W(L, {
     content: e(P)
    }, null, 8, ["content"]), W(j), W(x)])])]), W(V, {
     ref: "shortsViewerRef"
    }, null, 512)])
   }
  }
 });
export {
 Dn as
 default
};