import {
 l as ke,
 j as de,
 n as ce,
 k as Oe,
 m as _t,
 D as ve,
 r as be,
 p as L,
 f as O,
 c as d,
 o as a,
 a as o,
 Q as Ne,
 F as G,
 B as oe,
 C as J,
 z as Z,
 h as e,
 t as x,
 R as Xe,
 y as M,
 S as De,
 e as Me,
 q as ye,
 v as ot,
 b as s,
 U as He,
 T as ft,
 V as gt,
 A as Ce,
 W as lt,
 L as it,
 X as ht,
 d as Se,
 x as re,
 w as Ae,
 Y as bt,
 Z as yt,
 $ as wt,
 J as Et,
 a0 as st,
 M as xt,
 O as Ct,
 a1 as kt
} from "#entry";
import {
 u as Ge,
 _ as at,
 a as Tt
} from "./BT_AvcGB.js";
import {
 _ as rt
} from "./Cl6kmAhr.js";
import {
 u as qe,
 a as Lt,
 b as Rt,
 _ as $t
} from "./DdCdkcpR.js";
import {
 u as It
} from "./CZdTPPXP.js";
import {
 u as St
} from "./DvLpOZga.js";
import "./j1fBrAyu.js";
const Mt = {
  class: "emojis"
 },
 Nt = ["onClick"],
 At = {
  class: "add-reaction"
 },
 Ot = {
  class: "panel",
  id: "emoji-panel"
 },
 Dt = ["onClick"],
 zt = {
  __name: "Reactions",
  props: {
   articleId: {
    required: !0,
    type: Number
   },
   countByReaction: {
    required: !0,
    type: Object
   },
   userReaction: {
    default: null,
    type: String,
    required: !1
   }
  },
  setup(t) {
   const {
    isUserLogged: u
   } = ke(), {
    getAPIUrl: n
   } = de(), {
    t: c
   } = ce(), {
    login: p
   } = Ge(), {
    getSsid: b
   } = Oe(), h = t, _ = _t("emojis"), {
    articleId: f,
    countByReaction: r,
    userReaction: m
   } = ve(h), g = be({
    ...B(),
    ...r.value
   }), I = L(m.value), l = L(!1), E = L(!0), W = O(() => {
    let C = [];
    Object.keys(g).forEach(A => {
     g[A] > 0 && C.push(A)
    });
    let D = C.sort((A, z) => g[z] - g[A]),
     U = [];
    return D.reverse().forEach(A => {
     U.push({
      key: A,
      value: g[A]
     })
    }), U.sort((A, z) => z.value - A.value)
   });

   function N() {
    l.value = !l.value, l && document.addEventListener("click", X)
   }

   function y(C) {
    if (!u.value) return p(), !1;
    if (!E.value) return !1;
    E.value = !1, $fetch(n(`articles/${f.value}/reactions`), {
     method: "POST",
     body: {
      reaction: I.value === C ? null : C,
      usid: b()
     },
     onResponse({
      response: D
     }) {
      D.ok ? I.value === C ? (g[C]--, I.value = null) : (I.value !== null && g[I.value]--, g[C]++, I.value = C) : alert(D._data.content.error.message)
     }
    }).finally(() => {
     E.value = !0, l.value = !1
    }).catch(() => {
     alert(c("_NEWS_INTERNAL_ERROR_"))
    })
   }

   function B() {
    let C = {};
    return _.value.forEach(D => {
     C[D] = 0
    }), C
   }

   function X(C) {
    if (!l.value) return;
    document.getElementById("emoji-panel") !== C.target && (l.value = !1, document.removeEventListener("click", X))
   }
   return (C, D) => (a(), d("div", Mt, [(a(!0), d(G, null, oe(e(W), U => (a(), d("div", {
    onClick: Z(A => y(U.key), ["prevent", "stop"]),
    class: J(["emoji", {
     selected: e(I) === U.key
    }])
   }, [o("div", {
    class: J(["emoji-s", `emoji-${U.key}`])
   }, null, 2), o("span", null, x(U.value), 1)], 10, Nt))), 256)), o("div", At, [o("div", {
    class: "emoji-m emoji-add",
    onClick: D[0] || (D[0] = Z(U => N(), ["prevent", "stop"]))
   })]), Ne(o("div", Ot, [(a(!0), d(G, null, oe(Object.keys(e(g)), U => (a(), d("div", {
    onClick: Z(A => y(U), ["prevent", "stop"]),
    class: J(["emoji-xl", `emoji-${U}`])
   }, null, 10, Dt))), 256))], 512), [
    [Xe, e(l)]
   ])]))
  }
 },
 Bt = {
  class: "buy-game"
 },
 Wt = ["href", "title"],
 Ut = ["alt", "src"],
 Pt = {
  key: 0,
  class: "discount"
 },
 Ht = {
  class: "right-content"
 },
 Vt = {
  class: "information"
 },
 Yt = {
  class: "title"
 },
 jt = {
  key: 0,
  class: "numbers"
 },
 Xt = {
  key: 0,
  class: "retail"
 },
 Gt = {
  class: "price"
 },
 qt = ["href"],
 Ft = {
  __name: "PanelBuyGame",
  props: {
   product: {
    required: !0,
    type: Object
   }
  },
  setup(t) {
   const {
    getInstantGamingProductUrl: u,
    getInstantGamingProductCoverUrl: n
   } = de(), {
    t: c
   } = ce(), p = t, b = O(() => p.product.preorder ? c("_NEWSARTICLE_PRODUCT_BUY_PREORDER_") : p.product.price > 0 && !p.product.is_free_to_play ? c("_NEWSARTICLE_PRODUCT_BUY_") : c("_NEWSARTICLE_PRODUCT_VIEW_"));
   return (h, _) => (a(), d("div", Bt, [o("a", {
    class: "cover video",
    href: e(u)(p.product),
    target: "_blank",
    title: `${p.product.name} ${p.product.price}€`
   }, [o("picture", null, [o("img", {
    class: "picture",
    loading: "lazy",
    width: "275px",
    height: "158px",
    alt: p.product.name,
    src: e(n)(p.product)
   }, null, 8, Ut)]), p.product.discount > 0 ? (a(), d("div", Pt, " -" + x(t.product.discount) + "% ", 1)) : M("", !0)], 8, Wt), o("div", Ht, [o("div", Vt, [o("span", Yt, x(t.product.name), 1), p.product.price > 0 && !p.product.is_free_to_play ? (a(), d("div", jt, [p.product.retail > 0 ? (a(), d("span", Xt, x(t.product.retail) + "€ ", 1)) : M("", !0), o("span", Gt, x(t.product.price) + "€", 1)])) : M("", !0)]), o("a", {
    class: "button",
    href: `${e(u)(p.product)}?utm_source=ign&utm_medium=article&utm_campaign=product`,
    target: "_blank"
   }, x(e(b)), 9, qt)])]))
  }
 };

function we(t, u) {
 u === void 0 && (u = {});
 var n = u.insertAt;
 if (t && typeof document < "u") {
  var c = document.head || document.getElementsByTagName("head")[0],
   p = document.createElement("style");
  p.type = "text/css", n === "top" && c.firstChild ? c.insertBefore(p, c.firstChild) : c.appendChild(p), p.styleSheet ? p.styleSheet.cssText = t : p.appendChild(document.createTextNode(t))
 }
}
we(".vel-fade-enter-active,.vel-fade-leave-active{-webkit-transition:all .3s ease;transition:all .3s ease}.vel-fade-enter-from,.vel-fade-leave-to{opacity:0}.vel-img-swiper{display:block;position:relative}.vel-modal{background:rgba(0,0,0,.5);bottom:0;left:0;margin:0;position:fixed;right:0;top:0;z-index:9998}.vel-img-wrapper{left:50%;margin:0;position:absolute;top:50%;-webkit-transform:translate(-50% -50%);transform:translate(-50% -50%);-webkit-transition:.3s linear;transition:.3s linear;will-change:transform opacity}.vel-img,.vel-img-wrapper{-webkit-user-select:none;-moz-user-select:none;-ms-user-select:none;user-select:none}.vel-img{background-color:rgba(0,0,0,.7);-webkit-box-shadow:0 5px 20px 2px rgba(0,0,0,.7);box-shadow:0 5px 20px 2px rgba(0,0,0,.7);display:block;max-height:80vh;max-width:80vw;position:relative;-webkit-transition:-webkit-transform .3s ease-in-out;transition:-webkit-transform .3s ease-in-out;transition:transform .3s ease-in-out;transition:transform .3s ease-in-out,-webkit-transform .3s ease-in-out}@media (max-width:750px){.vel-img{max-height:95vh;max-width:85vw}}.vel-btns-wrapper{position:static}.vel-btns-wrapper .btn__close,.vel-btns-wrapper .btn__next,.vel-btns-wrapper .btn__prev{-webkit-tap-highlight-color:transparent;color:#fff;cursor:pointer;font-size:32px;opacity:.6;outline:none;position:absolute;top:50%;-webkit-transform:translateY(-50%);transform:translateY(-50%);-webkit-transition:.15s linear;transition:.15s linear;-webkit-user-select:none;-moz-user-select:none;-ms-user-select:none;user-select:none}.vel-btns-wrapper .btn__close:hover,.vel-btns-wrapper .btn__next:hover,.vel-btns-wrapper .btn__prev:hover{opacity:1}.vel-btns-wrapper .btn__close.disable,.vel-btns-wrapper .btn__close.disable:hover,.vel-btns-wrapper .btn__next.disable,.vel-btns-wrapper .btn__next.disable:hover,.vel-btns-wrapper .btn__prev.disable,.vel-btns-wrapper .btn__prev.disable:hover{cursor:default;opacity:.2}.vel-btns-wrapper .btn__next{right:12px}.vel-btns-wrapper .btn__prev{left:12px}.vel-btns-wrapper .btn__close{right:10px;top:24px}@media (max-width:750px){.vel-btns-wrapper .btn__next,.vel-btns-wrapper .btn__prev{font-size:20px}.vel-btns-wrapper .btn__close{font-size:24px}.vel-btns-wrapper .btn__next{right:4px}.vel-btns-wrapper .btn__prev{left:4px}}.vel-modal.is-rtl .vel-btns-wrapper .btn__next{left:12px;right:auto}.vel-modal.is-rtl .vel-btns-wrapper .btn__prev{left:auto;right:12px}@media (max-width:750px){.vel-modal.is-rtl .vel-btns-wrapper .btn__next{left:4px;right:auto}.vel-modal.is-rtl .vel-btns-wrapper .btn__prev{left:auto;right:4px}}.vel-modal.is-rtl .vel-img-title{direction:rtl}");
we('.vel-loading{left:50%;position:absolute;top:50%;-webkit-transform:translate(-50%,-50%);transform:translate(-50%,-50%)}.vel-loading .ring{display:inline-block;height:64px;width:64px}.vel-loading .ring:after{-webkit-animation:ring 1.2s linear infinite;animation:ring 1.2s linear infinite;border-color:hsla(0,0%,100%,.7) transparent;border-radius:50%;border-style:solid;border-width:5px;content:" ";display:block;height:46px;margin:1px;width:46px}@-webkit-keyframes ring{0%{-webkit-transform:rotate(0deg);transform:rotate(0deg)}to{-webkit-transform:rotate(1turn);transform:rotate(1turn)}}@keyframes ring{0%{-webkit-transform:rotate(0deg);transform:rotate(0deg)}to{-webkit-transform:rotate(1turn);transform:rotate(1turn)}}');
we(".vel-on-error{left:50%;position:absolute;top:50%;-webkit-transform:translate(-50%,-50%);transform:translate(-50%,-50%)}.vel-on-error .icon{color:#aaa;font-size:80px}");
we(".vel-img-title{bottom:60px;color:#ccc;cursor:default;font-size:12px;left:50%;line-height:1;max-width:80%;opacity:.8;overflow:hidden;position:absolute;text-align:center;text-overflow:ellipsis;-webkit-transform:translate(-50%);transform:translate(-50%);-webkit-transition:opacity .15s;transition:opacity .15s;white-space:nowrap}.vel-img-title:hover{opacity:1}");
we(".vel-icon{fill:currentColor;height:1em;overflow:hidden;vertical-align:-.15em;width:1em}");
we(".vel-toolbar{border-radius:4px;bottom:8px;display:-webkit-box;display:-ms-flexbox;display:flex;left:50%;opacity:.9;overflow:hidden;padding:0;position:absolute;-webkit-transform:translate(-50%);transform:translate(-50%)}.vel-toolbar,.vel-toolbar .toolbar-btn{background-color:#2d2d2d;-webkit-user-select:none;-moz-user-select:none;-ms-user-select:none;user-select:none}.vel-toolbar .toolbar-btn{-ms-flex-negative:0;-webkit-tap-highlight-color:transparent;color:#fff;cursor:pointer;flex-shrink:0;font-size:20px;outline:none;padding:6px 10px}.vel-toolbar .toolbar-btn:active,.vel-toolbar .toolbar-btn:hover{background-color:#3d3d3d}");
const ie = "vel",
 ae = De({
  name: "SvgIcon",
  props: {
   type: {
    type: String,
    default: ""
   }
  },
  setup: t => () => s("svg", {
   class: `${ie}-icon icon`,
   "aria-hidden": "true"
  }, [s("use", {
   "xlink:href": `#icon-${t.type}`
  }, null)])
 }),
 ze = typeof window < "u",
 he = () => {};
let ct = !1;
if (ze) try {
 const t = {};
 Object.defineProperty(t, "passive", {
  get() {
   ct = !0
  }
 }), window.addEventListener("test-passive", he, t)
} catch {}
const Ke = function(t, u, n) {
  let c = arguments.length > 3 && arguments[3] !== void 0 && arguments[3];
  ze && t.addEventListener(u, n, !!ct && {
   capture: !1,
   passive: c
  })
 },
 Ze = (t, u, n) => {
  ze && t.removeEventListener(u, n)
 },
 Kt = t => {
  t.preventDefault()
 },
 Zt = Object.prototype.toString,
 Fe = t => u => Zt.call(u).slice(8, -1) === t,
 Jt = t => !!t && Fe("Object")(t),
 Je = t => !!t && Fe("String")(t);

function Qt(t) {
 return t != null
}
const en = De({
  name: "Toolbar",
  props: {
   zoomIn: {
    type: Function,
    default: he
   },
   zoomOut: {
    type: Function,
    default: he
   },
   rotateLeft: {
    type: Function,
    default: he
   },
   rotateRight: {
    type: Function,
    default: he
   },
   resize: {
    type: Function,
    default: he
   },
   rotateDisabled: {
    type: Boolean,
    default: !1
   },
   zoomDisabled: {
    type: Boolean,
    default: !1
   }
  },
  setup: t => () => s("div", {
   class: `${ie}-toolbar`
  }, [!t.zoomDisabled && s(G, null, [s("div", {
   role: "button",
   "aria-label": "zoom in button",
   class: "toolbar-btn toolbar-btn__zoomin",
   onClick: t.zoomIn
  }, [s(ae, {
   type: "zoomin"
  }, null)]), s("div", {
   role: "button",
   "aria-label": "zoom out button",
   class: "toolbar-btn toolbar-btn__zoomout",
   onClick: t.zoomOut
  }, [s(ae, {
   type: "zoomout"
  }, null)])]), s("div", {
   role: "button",
   "aria-label": "resize image button",
   class: "toolbar-btn toolbar-btn__resize",
   onClick: t.resize
  }, [s(ae, {
   type: "resize"
  }, null)]), !t.rotateDisabled && s(G, null, [s("div", {
   role: "button",
   "aria-label": "image rotate left button",
   class: "toolbar-btn toolbar-btn__rotate",
   onClick: t.rotateLeft
  }, [s(ae, {
   type: "rotate-left"
  }, null)]), s("div", {
   role: "button",
   "aria-label": "image rotate right button",
   class: "toolbar-btn toolbar-btn__rotate",
   onClick: t.rotateRight
  }, [s(ae, {
   type: "rotate-right"
  }, null)])])])
 }),
 tn = () => s("div", {
  class: `${ie}-loading`
 }, [s("div", {
  class: "ring"
 }, null)]),
 nn = () => s("div", {
  class: `${ie}-on-error`
 }, [s("div", {
  class: "ring"
 }, null), s(ae, {
  type: "img-broken"
 }, null)]),
 on = (t, u) => {
  let {
   slots: n
  } = u;
  return s("div", {
   class: `${ie}-img-title`
  }, [n.default ? n.default() : ""])
 },
 ln = De({
  name: "DefaultIcons",
  setup: () => () => s("svg", {
   "aria-hidden": !0,
   style: "position: absolute; width: 0; height: 0; overflow: hidden; visibility: hidden;"
  }, [s("symbol", {
   id: "icon-rotate-right",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M275.199914 450.496179v20.031994c0.384-38.079988 12.543996-67.423979 36.479989-87.967973 22.431993-20.351994 49.215985-30.55999 80.319975-30.55999 32.06399 0 59.295981 10.175997 81.759974 30.55999 22.815993 20.543994 34.591989 49.887984 35.359989 87.967973v123.935961c-0.768 37.887988-12.543996 67.135979-35.359989 87.679973-22.431993 20.351994-49.695984 30.75199-81.759974 31.10399a120.255962 120.255962 0 0 1-72.991978-24.895992c-21.503993-15.839995-35.359989-38.751988-41.567987-68.735979h60.831981c9.247997 23.007993 27.167992 34.495989 53.759983 34.49599 37.535988-0.384 56.863982-21.407993 57.983982-63.071981v-38.751988c-28.095991 8.863997-54.303983 13.119996-78.623975 12.735996a91.263971 91.263971 0 0 1-68.447979-27.711991c-18.847994-18.303994-28.095991-47.231985-27.711991-86.847973z m62.55998 24.863992c7.103998 24.799992 25.215992 37.343988 54.271983 37.663989 27.103992-0.288 44.703986-11.327996 52.831984-33.11999 3.135999-8.383997 2.655999-29.599991-1.28-38.559988-8.607997-19.615994-25.791992-29.695991-51.551984-30.20799-28.383991 0.576-46.303986 12.639996-53.759983 36.159988a58.719982 58.719982 0 0 0-0.512 28.063991z m390.335878 115.711964v-116.895963c-1.12-41.311987-20.447994-62.335981-57.983981-63.07198-37.727988 0.768-56.959982 21.791993-57.695982 63.07198v116.895963c0.768 41.663987 19.999994 62.68798 57.695982 63.071981 37.535988-0.384 56.863982-21.407993 57.983981-63.071981z m-174.815945 3.391999v-123.935961c0.384-38.079988 12.543996-67.423979 36.479989-87.967973 22.431993-20.351994 49.215985-30.55999 80.319975-30.55999 32.06399 0 59.295981 10.175997 81.759974 30.55999 22.815993 20.543994 34.591989 49.887984 35.359989 87.967973v123.935961c-0.768 37.887988-12.543996 67.135979-35.359989 87.679973-22.431993 20.351994-49.695984 30.75199-81.759974 31.10399-31.10399-0.384-57.887982-10.751997-80.319975-31.10399-23.935993-20.543994-36.127989-49.791984-36.479989-87.679973z m282.559912-479.07185A509.887841 509.887841 0 0 0 511.99984 0.00032C229.215928 0.00032 0 229.216248 0 512.00016s229.215928 511.99984 511.99984 511.99984 511.99984-229.215928 511.99984-511.99984c0-3.743999-0.032-7.455998-0.128-11.167997-1.631999-11.295996-8.159997-27.103992-31.87199-27.103991-27.487991 0-31.67999 21.247993-32.03199 32.06399l0.032 4.127999a30.62399 30.62399 0 0 0 0.16 2.079999H959.9997c0 247.423923-200.575937 447.99986-447.99986 447.99986S63.99998 759.424083 63.99998 512.00016 264.575917 64.0003 511.99984 64.0003a446.079861 446.079861 0 0 1 277.439913 96.22397l-94.91197 91.679971c-25.439992 24.607992-17.439995 44.991986 17.887994 45.599986l188.031942 3.295999a64.31998 64.31998 0 0 0 65.055979-62.84798l3.295999-188.127942C969.407697 15.040315 949.311703 5.792318 923.871711 30.368311l-87.999972 85.023973z",
   fill: ""
  }, null)]), s("symbol", {
   id: "icon-rotate-left",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M275.199914 450.496179v20.031994c0.384-38.079988 12.543996-67.423979 36.479989-87.967973 22.431993-20.351994 49.215985-30.55999 80.319975-30.55999 32.06399 0 59.295981 10.175997 81.759974 30.55999 22.815993 20.543994 34.591989 49.887984 35.359989 87.967973v123.935961c-0.768 37.887988-12.543996 67.135979-35.359989 87.679973-22.431993 20.351994-49.695984 30.75199-81.759974 31.10399a120.255962 120.255962 0 0 1-72.991978-24.895992c-21.503993-15.839995-35.359989-38.751988-41.567987-68.735979h60.831981c9.247997 23.007993 27.167992 34.495989 53.759983 34.49599 37.535988-0.384 56.863982-21.407993 57.983982-63.071981v-38.751988c-28.095991 8.863997-54.303983 13.119996-78.623975 12.735996a91.263971 91.263971 0 0 1-68.447979-27.711991c-18.847994-18.303994-28.095991-47.231985-27.711991-86.847973z m62.55998 24.863992c7.103998 24.799992 25.215992 37.343988 54.271983 37.663989 27.103992-0.288 44.703986-11.327996 52.831984-33.11999 3.135999-8.383997 2.655999-29.599991-1.28-38.559988-8.607997-19.615994-25.791992-29.695991-51.551984-30.20799-28.383991 0.576-46.303986 12.639996-53.759983 36.159988a58.719982 58.719982 0 0 0-0.512 28.063991z m390.335878 115.711964v-116.895963c-1.12-41.311987-20.447994-62.335981-57.983981-63.07198-37.727988 0.768-56.959982 21.791993-57.695982 63.07198v116.895963c0.768 41.663987 19.999994 62.68798 57.695982 63.071981 37.535988-0.384 56.863982-21.407993 57.983981-63.071981z m-174.815945 3.391999v-123.935961c0.384-38.079988 12.543996-67.423979 36.479989-87.967973 22.431993-20.351994 49.215985-30.55999 80.319975-30.55999 32.06399 0 59.295981 10.175997 81.759974 30.55999 22.815993 20.543994 34.591989 49.887984 35.359989 87.967973v123.935961c-0.768 37.887988-12.543996 67.135979-35.359989 87.679973-22.431993 20.351994-49.695984 30.75199-81.759974 31.10399-31.10399-0.384-57.887982-10.751997-80.319975-31.10399-23.935993-20.543994-36.127989-49.791984-36.479989-87.679973zM188.159941 115.392284A509.887841 509.887841 0 0 1 511.99984 0.00032c282.783912 0 511.99984 229.215928 511.99984 511.99984s-229.215928 511.99984-511.99984 511.99984S0 794.784072 0 512.00016c0-3.743999 0.032-7.455998 0.128-11.167997 1.631999-11.295996 8.159997-27.103992 31.87199-27.103991 27.487991 0 31.67999 21.247993 32.03199 32.06399L63.99998 509.920161a30.62399 30.62399 0 0 1-0.16 2.079999H63.99998c0 247.423923 200.575937 447.99986 447.99986 447.99986s447.99986-200.575937 447.99986-447.99986S759.423763 64.0003 511.99984 64.0003a446.079861 446.079861 0 0 0-277.439913 96.22397l94.91197 91.679971c25.439992 24.607992 17.439995 44.991986-17.887994 45.599986L123.551961 300.800226a64.31998 64.31998 0 0 1-65.055979-62.84798l-3.295999-188.127942C54.591983 15.040315 74.687977 5.792318 100.127969 30.368311l87.999972 85.023973z",
   fill: ""
  }, null)]), s("symbol", {
   id: "icon-resize",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M456.036919 791.8108 270.553461 791.8108 460.818829 601.572038l-39.593763-39.567157L231.314785 751.915162l0.873903-183.953615c0-15.465227-12.515035-27.981285-27.981285-27.981285s-27.981285 12.515035-27.981285 27.981285l0 251.829516c0 8.3072 3.415796 14.975063 8.826016 19.564591 5.082762 5.192256 12.132318 8.416693 19.947308 8.416693l251.036453 0c15.46625 0 27.981285-12.514012 27.981285-27.981285C484.018204 804.325835 471.504192 791.8108 456.036919 791.8108zM838.945819 184.644347c-5.082762-5.191232-12.132318-8.416693-19.947308-8.416693L567.961034 176.227654c-15.46625 0-27.981285 12.515035-27.981285 27.981285 0 15.46625 12.514012 27.981285 27.981285 27.981285l185.483458 0L563.206754 422.427962l39.567157 39.567157 189.910281-189.910281-0.873903 183.953615c0 15.46625 12.514012 27.981285 27.981285 27.981285s27.981285-12.514012 27.981285-27.981285L847.772858 204.208938C847.771835 195.902762 844.356039 189.234899 838.945819 184.644347zM847.771835 64.303538 176.227142 64.303538c-61.809741 0-111.924115 50.115398-111.924115 111.924115l0 671.544693c0 61.809741 50.114374 111.924115 111.924115 111.924115l671.544693 0c61.809741 0 111.924115-50.114374 111.924115-111.924115l0-671.544693C959.69595 114.418936 909.581576 64.303538 847.771835 64.303538zM903.733381 847.772346c0 30.878265-25.056676 55.962569-55.962569 55.962569L176.227142 903.734916c-30.90487 0-55.962569-25.084305-55.962569-55.962569l0-671.544693c0-30.9325 25.056676-55.962569 55.962569-55.962569l671.544693 0c30.90487 0 55.962569 25.03007 55.962569 55.962569L903.734404 847.772346z"
  }, null)]), s("symbol", {
   id: "icon-img-broken",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M810.666667 128H213.333333c-46.933333 0-85.333333 38.4-85.333333 85.333333v597.333334c0 46.933333 38.4 85.333333 85.333333 85.333333h597.333334c46.933333 0 85.333333-38.4 85.333333-85.333333V213.333333c0-46.933333-38.4-85.333333-85.333333-85.333333z m0 682.666667H213.333333v-195.413334l42.24 42.24 170.666667-170.666666 170.666667 170.666666 170.666666-170.24L810.666667 530.346667V810.666667z m0-401.493334l-43.093334-43.093333-170.666666 171.093333-170.666667-170.666666-170.666667 170.666666-42.24-42.666666V213.333333h597.333334v195.84z"
  }, null)]), s("symbol", {
   id: "icon-prev",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M784.652701 955.6957 346.601985 517.644983c-2.822492-2.822492-2.822492-7.902977 0-11.289967l439.179713-439.179713c6.77398-6.77398 10.725469-16.370452 10.725469-25.966924L796.507166 36.692393c0-20.32194-16.370452-36.692393-36.692393-36.692393l-4.515987 0c-9.596472 0-19.192944 3.951488-25.966924 10.725469L250.072767 489.420066c-12.418964 12.418964-12.418964 32.740904 0 45.159868l477.565601 477.565601c7.338479 7.338479 17.499449 11.854465 28.224917 11.854465l0 0c22.015436 0 40.079383-18.063947 40.079383-40.079383l0 0C796.507166 973.759647 791.99118 963.598677 784.652701 955.6957z"
  }, null)]), s("symbol", {
   id: "icon-next",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M246.121279 955.6957l438.050717-438.050717c2.822492-2.822492 2.822492-7.902977 0-11.289967L244.992282 67.175303c-6.77398-6.77398-10.725469-16.370452-10.725469-25.966924L234.266814 36.692393C234.266814 16.370452 250.637266 0 270.959206 0l4.515987 0c9.596472 0 19.192944 3.951488 25.966924 10.725469l478.694598 478.694598c12.418964 12.418964 12.418964 32.740904 0 45.159868l-477.565601 477.565601c-7.338479 7.338479-17.499449 11.854465-28.224917 11.854465l0 0c-22.015436 0-40.079383-18.063947-40.079383-40.079383l0 0C234.266814 973.759647 238.7828 963.598677 246.121279 955.6957z"
  }, null)]), s("symbol", {
   id: "icon-zoomin",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M725.504 652.864c46.4-61.44 71.744-136.448 71.744-218.752C797.248 230.464 632.768 64 430.656 64S64 230.464 64 434.112C64 639.36 228.48 805.76 430.656 805.76c86.656 0 164.48-30.144 227.52-81.088L889.984 960 960 891.264l-234.496-238.4z m-294.848 67.456c-155.776 0-282.624-128.896-282.624-286.208s126.848-286.208 282.624-286.208 282.624 128.896 282.624 286.208-126.912 286.208-282.624 286.208z"
  }, null), s("path", {
   d: "M235.712 369.92h390.72v127.104H235.712z"
  }, null), s("path", {
   d: "M367.488 238.144h127.104v390.72H367.488z"
  }, null)]), s("symbol", {
   id: "icon-close",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M570.24 512l259.2 259.2-58.88 58.24L512 570.24l-261.12 261.12-58.24-58.24L453.76 512 194.56 252.8l58.24-58.24L512 453.76l261.12-261.12 58.24 58.24z"
  }, null)]), s("symbol", {
   id: "icon-zoomout",
   viewBox: "0 0 1024 1024"
  }, [s("path", {
   d: "M725.504 652.864c46.4-61.44 71.744-136.448 71.744-218.752C797.248 230.464 632.768 64 430.656 64S64 230.464 64 434.112C64 639.36 228.48 805.76 430.656 805.76c86.656 0 164.48-30.144 227.52-81.088L889.984 960 960 891.264l-234.496-238.4z m-294.848 67.456c-155.776 0-282.624-128.896-282.624-286.208s126.848-286.208 282.624-286.208 282.624 128.896 282.624 286.208-126.912 286.208-282.624 286.208z"
  }, null), s("path", {
   d: "M235.712 369.92h390.72v127.104H235.712z"
  }, null)])])
 }),
 xe = ze ? window : global;
let Qe = Date.now();

function sn(t) {
 const u = Date.now(),
  n = Math.max(0, 16 - (u - Qe)),
  c = setTimeout(t, n);
 return Qe = u + n, c
}

function Ve(t) {
 return (xe.requestAnimationFrame || sn).call(xe, t)
}

function et(t) {
 (xe.cancelAnimationFrame || xe.clearTimeout).call(xe, t)
}

function tt(t, u) {
 const n = t.clientX - u.clientX,
  c = t.clientY - u.clientY;
 return Math.sqrt(n * n + c * c)
}

function Ye(t) {
 return typeof t == "function" || Object.prototype.toString.call(t) === "[object Object]" && !gt(t)
}
var je = De({
 name: "VueEasyLightbox",
 props: {
  imgs: {
   type: [Array, String],
   default: () => ""
  },
  visible: {
   type: Boolean,
   default: !1
  },
  index: {
   type: Number,
   default: 0
  },
  scrollDisabled: {
   type: Boolean,
   default: !0
  },
  escDisabled: {
   type: Boolean,
   default: !1
  },
  moveDisabled: {
   type: Boolean,
   default: !1
  },
  titleDisabled: {
   type: Boolean,
   default: !1
  },
  maskClosable: {
   type: Boolean,
   default: !0
  },
  teleport: {
   type: [String, Object],
   default: null
  },
  swipeTolerance: {
   type: Number,
   default: 50
  },
  loop: {
   type: Boolean,
   default: !1
  },
  rtl: {
   type: Boolean,
   default: !1
  },
  zoomScale: {
   type: Number,
   default: .12
  },
  maxZoom: {
   type: Number,
   default: 3
  },
  minZoom: {
   type: Number,
   default: .1
  },
  rotateDisabled: {
   type: Boolean,
   default: !1
  },
  zoomDisabled: {
   type: Boolean,
   default: !1
  },
  pinchDisabled: {
   type: Boolean,
   default: !1
  },
  dblclickDisabled: {
   type: Boolean,
   default: !1
  }
 },
 emits: {
  hide: () => !0,
  "on-error": t => !0,
  "on-prev": (t, u) => !0,
  "on-next": (t, u) => !0,
  "on-prev-click": (t, u) => !0,
  "on-next-click": (t, u) => !0,
  "on-index-change": (t, u) => !0,
  "on-rotate": t => !0
 },
 setup(t, u) {
  let {
   emit: n,
   slots: c
  } = u;
  const {
   imgRef: p,
   imgState: b,
   setImgSize: h
  } = (() => {
   const i = L(),
    v = be({
     width: 0,
     height: 0,
     maxScale: 1
    });
   return {
    imgRef: i,
    imgState: v,
    setImgSize: () => {
     if (i.value) {
      const {
       width: $,
       height: K,
       naturalWidth: le
      } = i.value;
      v.maxScale = le / $, v.width = $, v.height = K
     }
    }
   }
  })(), _ = L(t.index), f = L(""), r = be({
   scale: 1,
   lastScale: 1,
   rotateDeg: 0,
   top: 0,
   left: 0,
   initX: 0,
   initY: 0,
   lastX: 0,
   lastY: 0,
   touches: []
  }), m = be({
   loadError: !1,
   loading: !1,
   dragging: !1,
   gesturing: !1,
   wheeling: !1
  }), g = O((() => {
   return i = t.imgs, Fe("Array")(i) ? t.imgs.map((v => typeof v == "string" ? {
    src: v
   } : (function($) {
    return Jt($) && Je($.src)
   })(v) ? v : void 0)).filter(Qt) : Je(t.imgs) ? [{
    src: t.imgs
   }] : [];
   var i
  })), I = O((() => g.value[_.value])), l = O((() => g.value[_.value]?.src)), E = O((() => g.value[_.value]?.title)), W = O((() => g.value[_.value]?.alt)), N = O((() => ({
   cursor: m.loadError ? "default" : t.moveDisabled ? m.dragging ? "grabbing" : "grab" : "move",
   top: `calc(50% + ${r.top}px)`,
   left: `calc(50% + ${r.left}px)`,
   transition: m.dragging || m.gesturing ? "none" : "",
   transform: `translate(-50%, -50%) scale(${r.scale}) rotate(${r.rotateDeg}deg)`
  }))), y = () => {
   n("hide")
  }, B = () => {
   r.scale = 1, r.lastScale = 1, r.rotateDeg = 0, r.top = 0, r.left = 0, m.loadError = !1, m.dragging = !1, m.loading = !0
  }, X = (i, v) => {
   const $ = _.value;
   B(), _.value = i, g.value[_.value] === g.value[i] && Ce((() => {
    m.loading = !1
   })), t.visible && $ !== i && (v && v($, i), n("on-index-change", $, i))
  }, C = () => {
   const i = _.value,
    v = t.loop ? (i + 1) % g.value.length : i + 1;
   !t.loop && v > g.value.length - 1 || X(v, (($, K) => {
    n("on-next", $, K), n("on-next-click", $, K)
   }))
  }, D = () => {
   const i = _.value;
   let v = i - 1;
   if (i === 0) {
    if (!t.loop) return;
    v = g.value.length - 1
   }
   X(v, (($, K) => {
    n("on-prev", $, K), n("on-prev-click", $, K)
   }))
  }, U = i => {
   Math.abs(1 - i) < .05 ? i = 1 : Math.abs(b.maxScale - i) < .05 && (i = b.maxScale), r.lastScale = r.scale, r.scale = i
  }, A = () => {
   const i = r.scale + t.zoomScale;
   i < b.maxScale * t.maxZoom && U(i)
  }, z = () => {
   const i = r.scale - t.zoomScale;
   i > t.minZoom && U(i)
  }, F = () => {
   const i = r.rotateDeg % 360;
   n("on-rotate", Math.abs(i < 0 ? i + 360 : i))
  }, V = () => {
   r.rotateDeg -= 90, F()
  }, Q = () => {
   r.rotateDeg += 90, F()
  }, P = () => {
   r.scale = 1, r.top = 0, r.left = 0
  }, R = function() {
   let i = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : 0;
   return !t.moveDisabled && i === 0
  }, {
   onMouseDown: Y,
   onMouseMove: T,
   onMouseUp: k
  } = ((i, v, $) => {
   let K, le = !1;
   return {
    onMouseDown: j => {
     i.initX = i.lastX = j.clientX, i.initY = i.lastY = j.clientY, v.dragging = !0, le = !1, j.stopPropagation()
    },
    onMouseUp: j => {
     $(j.button) && et(K), v.dragging = !1, le = !1
    },
    onMouseMove: j => {
     if (v.dragging)
      if ($(j.button)) {
       if (le) return;
       le = !0, K = Ve((() => {
        const {
         top: fe,
         left: ge,
         lastY: ne,
         lastX: Pe
        } = i;
        i.top = fe - ne + j.clientY, i.left = ge - Pe + j.clientX, i.lastX = j.clientX, i.lastY = j.clientY, le = !1
       }))
      } else i.lastX = j.clientX, i.lastY = j.clientY;
     j.stopPropagation()
    }
   }
  })(r, m, R), {
   onTouchStart: w,
   onTouchMove: H,
   onTouchEnd: ee
  } = ((i, v, $, K, le) => {
   let j, fe = !1;
   return {
    onTouchStart: ge => {
     const {
      touches: ne
     } = ge;
     ne.length > 1 && le() ? ($.gesturing = !0, v.touches = ne) : (v.initX = v.lastX = ne[0].clientX, v.initY = v.lastY = ne[0].clientY, $.dragging = !0), ge.stopPropagation()
    },
    onTouchMove: ge => {
     if (fe) return;
     const {
      touches: ne
     } = ge, {
      lastX: Pe,
      lastY: dt,
      left: mt,
      top: pt,
      scale: vt
     } = v;
     if (!$.gesturing && $.dragging) {
      if (!ne[0]) return;
      const {
       clientX: Ee,
       clientY: pe
      } = ne[0];
      K() ? j = Ve((() => {
       v.lastX = Ee, v.lastY = pe, v.top = pt - dt + pe, v.left = mt - Pe + Ee, fe = !1
      })) : (v.lastX = Ee, v.lastY = pe)
     } else $.gesturing && v.touches.length > 1 && ne.length > 1 && le() && (j = Ve((() => {
      const Ee = (tt(v.touches[0], v.touches[1]) - tt(ne[0], ne[1])) / i.width;
      v.touches = ne;
      const pe = vt - 1.3 * Ee;
      pe > .5 && pe < 1.5 * i.maxScale && (v.scale = pe), fe = !1
     })))
    },
    onTouchEnd: () => {
     et(j), $.dragging = !1, $.gesturing = !1, fe = !1
    }
   }
  })(b, r, m, R, (() => !t.pinchDisabled)), me = () => {
   t.dblclickDisabled || (r.scale !== b.maxScale ? (r.lastScale = r.scale, r.scale = b.maxScale) : r.scale = r.lastScale)
  }, te = i => {
   m.loadError || m.gesturing || m.loading || m.dragging || m.wheeling || !t.scrollDisabled || t.zoomDisabled || (m.wheeling = !0, setTimeout((() => {
    m.wheeling = !1
   }), 80), i.deltaY < 0 ? A() : z())
  }, ue = i => {
   const v = i;
   t.visible && (!t.escDisabled && v.key === "Escape" && t.visible && y(), v.key === "ArrowLeft" && (t.rtl ? C() : D()), v.key === "ArrowRight" && (t.rtl ? D() : C()))
  }, _e = () => {
   t.maskClosable && y()
  }, Te = () => {
   h()
  }, Be = () => {
   m.loading = !1
  }, We = i => {
   m.loading = !1, m.loadError = !0, n("on-error", i)
  }, Le = () => {
   t.visible && h()
  };
  Me((() => t.index), (i => {
   i < 0 || i >= g.value.length || X(i)
  })), Me((() => m.dragging), ((i, v) => {
   const $ = !i && v;
   if (!R() && $) {
    const K = r.lastX - r.initX,
     le = r.lastY - r.initY,
     j = t.swipeTolerance;
    Math.abs(K) > Math.abs(le) && (K < -1 * j ? C() : K > j && D())
   }
  })), Me((() => t.visible), (i => {
   if (i) {
    B();
    const v = g.value.length;
    if (v === 0) return _.value = 0, m.loading = !1, void Ce((() => m.loadError = !0));
    _.value = t.index >= v ? v - 1 : t.index < 0 ? 0 : t.index, t.scrollDisabled && Re()
   } else t.scrollDisabled && $e()
  }));
  const Re = () => {
    document && (f.value = document.body.style.overflowY, document.body.style.overflowY = "hidden")
   },
   $e = () => {
    document && (document.body.style.overflowY = f.value)
   };
  ye((() => {
   Ke(document, "keydown", ue), Ke(window, "resize", Le)
  })), ot((() => {
   Ze(document, "keydown", ue), Ze(window, "resize", Le), t.scrollDisabled && $e()
  }));
  const Ue = () => m.loading ? c.loading ? c.loading({
    key: "loading"
   }) : s(tn, {
    key: "img-loading"
   }, null) : m.loadError ? c.onerror ? c.onerror({
    key: "onerror"
   }) : s(nn, {
    key: "img-on-error"
   }, null) : s("div", {
    class: `${ie}-img-wrapper`,
    style: N.value,
    key: "img-wrapper"
   }, [s("img", {
    alt: W.value,
    ref: p,
    draggable: "false",
    class: `${ie}-img`,
    src: l.value,
    onMousedown: Y,
    onMouseup: k,
    onMousemove: T,
    onTouchstart: w,
    onTouchmove: H,
    onTouchend: ee,
    onLoad: Te,
    onDblclick: me,
    onDragstart: i => {
     i.preventDefault()
    }
   }, null)]),
   Ie = () => {
    if (c["prev-btn"]) return c["prev-btn"]({
     prev: D
    });
    if (g.value.length <= 1) return;
    const i = !t.loop && _.value <= 0;
    return s("div", {
     role: "button",
     "aria-label": "previous image button",
     class: "btn__prev " + (i ? "disable" : ""),
     onClick: D
    }, [t.rtl ? s(ae, {
     type: "next"
    }, null) : s(ae, {
     type: "prev"
    }, null)])
   },
   q = () => {
    if (c["next-btn"]) return c["next-btn"]({
     next: C
    });
    if (g.value.length <= 1) return;
    const i = !t.loop && _.value >= g.value.length - 1;
    return s("div", {
     role: "button",
     "aria-label": "next image button",
     class: "btn__next " + (i ? "disable" : ""),
     onClick: C
    }, [t.rtl ? s(ae, {
     type: "prev"
    }, null) : s(ae, {
     type: "next"
    }, null)])
   },
   S = () => {
    if (!(t.titleDisabled || m.loading || m.loadError)) return c.title ? c.title({
     currentImg: I.value
    }) : E.value ? s(on, null, {
     default: () => [E.value]
    }) : void 0
   },
   se = () => {
    let i;
    if (t.visible) return s("div", {
     onTouchmove: Kt,
     class: [`${ie}-modal`, t.rtl ? "is-rtl" : ""],
     onClick: Z(_e, ["self"]),
     onWheel: te
    }, [s(ln, null, null), s(He, {
     name: `${ie}-fade`,
     mode: "out-in"
    }, Ye(i = Ue()) ? i : {
     default: () => [i]
    }), s("img", {
     style: "display:none;",
     src: l.value,
     onError: We,
     onLoad: Be
    }, null), s("div", {
     class: `${ie}-btns-wrapper`
    }, [Ie(), q(), S(), c["close-btn"] ? c["close-btn"]({
     close: y
    }) : s("div", {
     role: "button",
     "aria-label": "close image preview button",
     class: "btn__close",
     onClick: y
    }, [s(ae, {
     type: "close"
    }, null)]), c.toolbar ? c.toolbar({
     toolbarMethods: {
      zoomIn: A,
      zoomOut: z,
      rotate: V,
      rotateLeft: V,
      rotateRight: Q,
      resize: P
     },
     zoomIn: A,
     zoomOut: z,
     rotate: V,
     rotateLeft: V,
     rotateRight: Q,
     resize: P
    }) : s(en, {
     zoomIn: A,
     zoomOut: z,
     resize: P,
     rotateLeft: V,
     rotateRight: Q,
     rotateDisabled: t.rotateDisabled,
     zoomDisabled: t.zoomDisabled
    }, null)])])
   };
  return () => {
   let i;
   if (t.teleport) {
    let v;
    return s(ft, {
     to: t.teleport
    }, {
     default: () => [s(He, {
      name: `${ie}-fade`
     }, Ye(v = se()) ? v : {
      default: () => [v]
     })]
    })
   }
   return s(He, {
    name: `${ie}-fade`
   }, Ye(i = se()) ? i : {
    default: () => [i]
   })
  }
 }
});
const an = function() {
  let t = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : {
   imgs: ""
  };
  const {
   imgs: u = "",
   initIndex: n = 0
  } = t, c = L(u), p = L(n), b = L(!1), h = function() {
   let _ = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : p.value;
   p.value = _
  };
  return {
   imgsRef: c,
   indexRef: p,
   visibleRef: b,
   show: function() {
    let _ = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : p.value;
    typeof _ == "number" ? h(_) : lt(_) && typeof _.value == "number" ? h(_.value) : _ instanceof Event && h(p.value), b.value = !0
   },
   onHide: () => {
    b.value = !1
   },
   changeIndex: h
  }
 },
 rn = Object.assign(je, {
  install: t => {
   t.component(je.name, je)
  }
 }),
 cn = {
  class: "article-details",
  itemscope: "",
  itemtype: "https://schema.org/NewsArticle"
 },
 un = {
  class: "header"
 },
 dn = {
  class: "title",
  itemprop: "headline"
 },
 mn = {
  class: "badge"
 },
 pn = {
  key: 0,
  class: "tag-trending"
 },
 vn = {
  class: "type"
 },
 _n = {
  class: "tag-time"
 },
 fn = ["content"],
 gn = {
  class: "author",
  itemprop: "author",
  itemscope: "",
  itemtype: "https://schema.org/Person"
 },
 hn = ["content"],
 bn = {
  class: "actions"
 },
 yn = ["href"],
 wn = {
  key: 0,
  class: "copied"
 },
 En = {
  class: "cover"
 },
 xn = ["srcset", "media"],
 Cn = ["src", "alt"],
 kn = ["content"],
 Tn = ["innerHTML"],
 Ln = {
  key: 0,
  class: "visuals"
 },
 Rn = {
  key: 1,
  class: "screenshots"
 },
 $n = ["onClick"],
 In = ["srcset", "media"],
 Sn = ["src", "alt"],
 Mn = {
  key: 1,
  class: "review-summary-container",
  itemscope: "",
  itemtype: "https://schema.org/Review"
 },
 Nn = {
  key: 0,
  itemprop: "reviewRating",
  itemscope: "",
  itemtype: "https://schema.org/Rating"
 },
 An = ["content"],
 On = {
  itemprop: "itemReviewed",
  itemscope: "",
  itemtype: "https://schema.org/VideoGame"
 },
 Dn = ["content"],
 zn = {
  class: "review-summary"
 },
 Bn = ["innerHTML"],
 Wn = {
  key: 0,
  class: "pros-cons",
  itemprop: "positiveNotes",
  itemscope: "",
  itemtype: "https://schema.org/ItemList"
 },
 Un = ["content"],
 Pn = {
  itemprop: "name"
 },
 Hn = {
  key: 1,
  class: "pros-cons",
  itemprop: "negativeNotes",
  itemscope: "",
  itemtype: "https://schema.org/ItemList"
 },
 Vn = ["content"],
 Yn = {
  itemprop: "name"
 },
 jn = {
  class: "interactions"
 },
 Xn = {
  class: "text"
 },
 Gn = ["href"],
 qn = {
  key: 1,
  class: "tags"
 },
 Fn = {
  key: 0,
  class: "panel-store panel-store-article"
 },
 Kn = {
  __name: "ArticleContent",
  props: ["content", "product", "reactions"],
  setup(t) {
   const u = t,
    {
     content: n,
     product: c,
     reactions: p
    } = ve(u),
    {
     dayjs: b,
     format: h
    } = qe(),
    {
     buildMediaUrl: _,
     buildUrlWithUtm: f,
     buildCategoryRoute: r
    } = de(),
    {
     Medias: m,
     MediasType: g,
     getMediaSrcset: I,
     getMediaOriginalSize: l
    } = it(),
    {
     t: E
    } = ce(),
    {
     show: W,
     onHide: N,
     visibleRef: y,
     indexRef: B,
     imgsRef: X
    } = an({
     imgs: n.value.screenshot_filenames.map(P => _(n.value.id, n.value.seo_name, P, m.IMAGE, "original")),
     initIndex: 0
    }),
    C = L(),
    D = L(!1),
    U = (P, {
     selector: R,
     scriptId: Y,
     scriptSrc: T
    }) => {
     const k = document.getElementById(Y);
     if (k && k.remove(), P.querySelector(R)) {
      const w = document.createElement("script");
      w.src = T, w.id = Y, document.head.appendChild(w)
     }
    },
    A = P => {
     window.twttr?.widgets?.load ? window.twttr.widgets.load(P) : (U(P, {
      selector: ".embed-container.twitter",
      scriptId: "twitter-script",
      scriptSrc: "https://platform.twitter.com/widgets.js"
     }), U(P, {
      selector: ".embed-container.x",
      scriptId: "x-script",
      scriptSrc: "https://platform.x.com/widgets.js"
     }))
    };
   Me(C, P => {
    A(P)
   });
   let z = null,
    F = window.innerWidth;
   const V = () => {
    clearTimeout(z), z = setTimeout(() => {
     const P = window.innerWidth;
     Math.abs(P - F) > 50 && C.value && (F = P, A(C.value))
    }, 300)
   };
   ye(() => {
    window.addEventListener("resize", V), window.addEventListener("orientationchange", V)
   }), ht(() => {
    window.removeEventListener("resize", V), window.removeEventListener("orientationchange", V), clearTimeout(z)
   });

   function Q() {
    const P = n.value.title,
     R = f(window.location.href, {
      medium: "share",
      campaign: "article"
     });
    if (navigator.canShare) navigator.share({
     title: P,
     url: R
    });
    else {
     if (window.isUAG && !window.isIOS) return;
     navigator.clipboard.writeText(R), D.value = !0, setTimeout(() => {
      D.value = !1
     }, 3e3)
    }
   }
   return (P, R) => {
    const Y = zt,
     T = rt,
     k = Ft;
    return a(), d(G, null, [o("article", cn, [o("div", un, [o("h1", dn, x(e(n).title), 1), o("div", mn, [e(n).is_breaking_news ? (a(), d("div", pn, [R[1] || (R[1] = o("div", {
     class: "icon-fire icon-xs"
    }, null, -1)), o("span", vn, x(e(E)("_NEWS_TRENDING_")), 1)])) : M("", !0), o("div", _n, [o("span", {
     itemprop: "datePublished",
     content: e(b)(e(n).published_at * 1e3).toISOString()
    }, x(e(h)(e(n).published_at, "LLL")) + ", ", 9, fn), R[2] || (R[2] = Se()), o("span", gn, [o("meta", {
     itemprop: "name",
     content: e(n).author_name
    }, null, 8, hn), Se(" " + x(e(E)("_NEWSARTICLE_WRITTEN_BY_")), 1)]), R[3] || (R[3] = Se()), o("span", null, x(e(n).author_name), 1)]), o("div", bn, [e(n).ufo_url ? (a(), d("a", {
     key: 0,
     href: e(n).ufo_url,
     target: "_blank",
     class: "icon-edit icon-s"
    }, null, 8, yn)) : M("", !0), o("div", {
     onClick: R[0] || (R[0] = Z(w => Q(), ["prevent", "stop"])),
     class: "icon-share icon-s"
    })])]), e(D) ? (a(), d("div", wn, x(e(E)("_NEWS_COPY_URL_SUCCESS_")), 1)) : M("", !0), o("picture", En, [(a(!0), d(G, null, oe(e(I)(e(m).COVER, e(g).ARTICLE), w => (a(), d("source", {
     srcset: e(_)(e(n).id, e(n).seo_name, e(n).cover_filename, e(m).COVER, w.size),
     media: `(max-width: ${w.maxWidth}px)`
    }, null, 8, xn))), 256)), o("img", {
     itemprop: "image",
     loading: "lazy",
     src: e(_)(e(n).id, e(n).seo_name, e(n).cover_filename, e(m).COVER, e(l)(e(m).COVER, e(g).ARTICLE)),
     alt: e(n).title
    }, null, 8, Cn)])]), o("meta", {
     itemprop: "description",
     content: e(n).text_preview
    }, null, 8, kn), o("div", {
     class: "description readable",
     innerHTML: e(n).html_content,
     ref_key: "contentNode",
     ref: C,
     itemprop: "articleBody"
    }, null, 8, Tn), e(n).videos_filenames.length > 0 || e(n).screenshot_filenames.length > 0 ? (a(), d("div", Ln, [o("h2", null, x(e(E)("_NEWSARTICLE_MEDIA_LABEL_")), 1), e(n).videos_filenames.length > 0 ? (a(), d("div", {
     key: 0,
     class: J(["videos", {
      "dual-item": e(n).screenshot_filenames.length > 0
     }])
    }, [(a(!0), d(G, null, oe(e(n).videos_filenames, w => (a(), re(Lt, {
     filename: w
    }, null, 8, ["filename"]))), 256))], 2)) : M("", !0), e(n).screenshot_filenames.length > 0 ? (a(), d("div", Rn, [(a(!0), d(G, null, oe(e(n).screenshot_filenames, (w, H) => (a(), d("picture", {
     key: H,
     onClick: ee => e(W)(H)
    }, [(a(!0), d(G, null, oe(e(I)(e(m).IMAGE, e(g).SCREENSHOT), ee => (a(), d("source", {
     srcset: e(_)(e(n).id, e(n).seo_name, w, e(m).IMAGE, ee.size),
     media: `(max-width: ${ee.maxWidth}px)`
    }, null, 8, In))), 256)), o("img", {
     itemprop: "image",
     src: e(_)(e(n).id, e(n).seo_name, w, e(m).IMAGE, e(l)(e(m).IMAGE, e(g).SCREENSHOT)),
     alt: `Screenshot ${H+1}`
    }, null, 8, Sn)], 8, $n))), 128)), s(e(rn), {
     visible: e(y),
     imgs: e(X),
     index: e(B),
     "move-disabled": !0,
     onHide: e(N)
    }, null, 8, ["visible", "imgs", "index", "onHide"])])) : M("", !0)])) : M("", !0), e(n).review ? (a(), d("div", Mn, [e(n).review.rating !== null ? (a(), d("div", Nn, [o("meta", {
     itemprop: "ratingValue",
     content: e(n).review.rating
    }, null, 8, An), R[4] || (R[4] = o("meta", {
     itemprop: "bestRating",
     content: "10"
    }, null, -1)), R[5] || (R[5] = o("meta", {
     itemprop: "worstRating",
     content: "0"
    }, null, -1))])) : M("", !0), R[7] || (R[7] = o("div", {
     itemprop: "author",
     itemscope: "",
     itemtype: "https://schema.org/Organization"
    }, [o("meta", {
     itemprop: "name",
     content: "Instant Gaming News"
    })], -1)), o("div", On, [o("meta", {
     itemprop: "name",
     content: e(c)?.name ?? e(n).title
    }, null, 8, Dn)]), s(Rt, {
     rating: e(n).review.rating
    }, null, 8, ["rating"]), R[8] || (R[8] = o("hr", null, null, -1)), o("div", zn, [o("div", {
     class: "readable",
     itemprop: "reviewBody",
     innerHTML: e(n).review.html_summary
    }, null, 8, Bn), R[6] || (R[6] = o("hr", null, null, -1)), e(n).review.pros && e(n).review.pros.length ? (a(), d("ul", Wn, [(a(!0), d(G, null, oe(e(n).review.pros, (w, H) => (a(), d("li", {
     key: `pro-${H}`,
     class: "pros",
     itemprop: "itemListElement",
     itemscope: "",
     itemtype: "https://schema.org/ListItem"
    }, [o("meta", {
     itemprop: "position",
     content: H + 1
    }, null, 8, Un), o("span", Pn, x(w), 1)]))), 128))])) : M("", !0), e(n).review.cons && e(n).review.cons.length ? (a(), d("ul", Hn, [(a(!0), d(G, null, oe(e(n).review.cons, (w, H) => (a(), d("li", {
     key: `con-${H}`,
     class: "cons",
     itemprop: "itemListElement",
     itemscope: "",
     itemtype: "https://schema.org/ListItem"
    }, [o("meta", {
     itemprop: "position",
     content: H + 1
    }, null, 8, Vn), o("span", Yn, x(w), 1)]))), 128))])) : M("", !0)])])) : M("", !0), o("div", jn, [s(Y, {
     "article-id": e(n).id,
     "count-by-reaction": e(p).count_by_reaction,
     "user-reaction": e(p).user_reaction
    }, null, 8, ["article-id", "count-by-reaction", "user-reaction"]), e(n).sources ? (a(), d("span", {
     key: 0,
     class: J(["sources", {
      "dual-info": e(n).categories.length > 0
     }])
    }, [o("span", Xn, x(e(E)("_NEWSARTICLE_SOURCE_LABEL_")), 1), o("a", {
     class: "source-link",
     href: e(n).sources,
     target: "_blank",
     rel: "nofollow"
    }, x(e(n).source_domain), 9, Gn)], 2)) : M("", !0), e(n).categories.length > 0 ? (a(), d("span", qn, [(a(!0), d(G, null, oe(e(n).categories, w => (a(), re(T, {
     to: e(r)(w.slug),
     class: "tag"
    }, {
     default: Ae(() => [Se(x(w.label), 1)]),
     _: 2
    }, 1032, ["to"]))), 256))])) : M("", !0)])]), e(c) ? (a(), d("aside", Fn, [s(k, {
     product: e(c)
    }, null, 8, ["product"])])) : M("", !0)], 64)
   }
  }
 },
 Zn = {
  class: "swipe"
 },
 Jn = {
  class: "texts"
 },
 Qn = {
  class: "guide"
 },
 eo = {
  class: "title"
 },
 to = {
  key: 1,
  class: "swiper-separator"
 },
 no = {
  class: "texts"
 },
 oo = {
  class: "guide"
 },
 lo = {
  class: "title"
 },
 io = {
  __name: "ArticleNavigation",
  props: ["content"],
  setup(t) {
   const {
    t: u
   } = ce(), {
    buildArticleRoute: n
   } = de(), c = t, {
    content: p
   } = ve(c), {
    previous: b,
    next: h
   } = p.value;
   return (_, f) => {
    const r = rt;
    return a(), d("aside", Zn, [o("nav", {
     class: J(["swipers", {
      "no-previous": e(h) !== null
     }])
    }, [e(b) !== null ? (a(), re(r, {
     key: 0,
     to: e(n)(e(b)),
     rel: "prev",
     "aria-label": `${e(u)("_NEWSARTICLE_PREVIOUS_")} : ${e(b).title}`,
     class: "news-previous"
    }, {
     default: Ae(() => [f[0] || (f[0] = o("div", {
      class: "cta"
     }, [o("div", {
      class: "icon-arrow icon-xxs"
     })], -1)), o("div", Jn, [o("div", Qn, x(e(u)("_NEWSARTICLE_PREVIOUS_")), 1), o("div", eo, x(e(b).title), 1)])]),
     _: 1
    }, 8, ["to", "aria-label"])) : M("", !0), e(h) !== null && e(b) !== null ? (a(), d("hr", to)) : M("", !0), e(h) !== null ? (a(), re(r, {
     key: 2,
     to: e(n)(e(h)),
     rel: "next",
     "aria-label": `${e(u)("_NEWSARTICLE_NEXT_")} : ${e(h).title}`,
     class: "news-next"
    }, {
     default: Ae(() => [f[1] || (f[1] = o("div", {
      class: "cta"
     }, [o("div", {
      class: "icon-arrow icon-xxs"
     })], -1)), o("div", no, [o("div", oo, x(e(u)("_NEWSARTICLE_NEXT_")), 1), o("div", lo, x(e(h).title), 1)])]),
     _: 1
    }, 8, ["to", "aria-label"])) : M("", !0)], 2)])
   }
  }
 };

function so() {
 function t(n) {
  const c = document.createElement("textarea");
  return c.innerHTML = n, c.value
 }

 function u(n) {
  return n ? n.charAt(0).toUpperCase() + n.slice(1).toLowerCase() : ""
 }
 return {
  decodeHtml: t,
  capitalize: u
 }
}
const ao = {
  key: 0,
  class: "write-box-container"
 },
 ro = {
  class: "avatar"
 },
 co = ["placeholder"],
 uo = {
  key: 0
 },
 nt = 1e3,
 ut = {
  __name: "ArticleCommentWriteBox",
  props: {
   isShowingByDefault: {
    default: !1,
    Type: Boolean
   },
   originalText: {
    default: null,
    Type: String
   },
   currentCommentId: {
    default: null,
    Type: String
   },
   parentCommentId: {
    default: null,
    Type: Number
   },
   repliedCommentId: {
    default: null,
    Type: Number
   },
   repliedUserId: {
    default: null,
    Type: Number
   },
   repliedUserNickname: {
    default: null,
    Type: String
   }
  },
  emits: ["save-comment", "cancel-edit"],
  setup(t, {
   expose: u,
   emit: n
  }) {
   const {
    user: c,
    isUserLogged: p
   } = ke(), {
    decodeHtml: b
   } = so(), {
    t: h
   } = ce(), _ = t, {
    isShowingByDefault: f,
    originalText: r,
    currentCommentId: m,
    parentCommentId: g,
    repliedCommentId: I,
    repliedUserId: l,
    repliedUserNickname: E
   } = ve(_), W = L(null), N = L(null), y = L(!1), B = n, X = O(() => p ? c.value.avatar_url : null), C = O(() => E.value ? b(`${h("_NEWSARTICLE_COMMENT_REPLY_TO_PLACEHOLDER_")} ${E.value}`) : h("_NEWSARTICLE_COMMENT_INPUT_PLACEHOLDER_")), D = O(() => N.value === null ? 0 : N.value.length);

   function U() {
    if (!p || N.value === null || N.value === "" || r.value !== null && r.value.replace(/<br\s*[\/]?>/gi, "") === N.value) return !1;
    B("save-comment", {
     content: N.value,
     current_comment_id: m.value,
     parent_comment_id: g.value,
     replied_comment_id: I.value,
     replied_user_id: l.value
    }), z()
   }

   function A() {
    P(), y.value = !0, Ce(() => {
     V(), W.value?.focus()
    })
   }

   function z() {
    f.value || (y.value = !1, B("cancel-edit", !0)), P(), Q()
   }

   function F(R) {
    R.key === "Enter" && !R.shiftKey && (R.preventDefault(), U())
   }

   function V() {
    W.value !== null && (Q(), W.value.style.height = `${W.value.scrollHeight}px`)
   }

   function Q() {
    W.value !== null && (W.value.style.height = "auto")
   }

   function P() {
    r.value !== null ? N.value = r.value.replace(/<br\s*[\/]?>/gi, "") : N.value = null
   }
   return ye(() => {
    P(), f.value && (y.value = f.value)
   }), bt(() => {
    V()
   }), u({
    show: A
   }), (R, Y) => {
    const T = at;
    return e(y) ? (a(), d("div", ao, [o("div", {
     class: J(["write", {
      "reply-box": e(I)
     }])
    }, [o("div", ro, [s(T, {
     url: e(X)
    }, null, 8, ["url"])]), Ne(o("textarea", {
     id: "write-box-textarea",
     ref_key: "textAreaRef",
     ref: W,
     "onUpdate:modelValue": Y[0] || (Y[0] = k => lt(N) ? N.value = k : null),
     onKeydown: wt(F, ["enter"]),
     onInput: V,
     placeholder: e(C),
     maxlength: nt
    }, null, 40, co), [
     [yt, e(N)]
    ]), o("div", {
     onClick: Y[1] || (Y[1] = Z(k => U(), ["prevent"])),
     class: J(["icon-send icon-m", {
      "edit-submit": !e(f) && e(m) !== null
     }])
    }, null, 2), e(f) ? M("", !0) : (a(), d("div", {
     key: 0,
     onClick: Y[2] || (Y[2] = Z(k => z(), ["prevent"])),
     class: "icon-close icon-xs"
    }))], 2), o("div", {
     class: J(["character-count-container", {
      "minus-width": e(I) || e(r) !== null
     }])
    }, [e(D) !== 0 ? (a(), d("span", uo, x(`${e(D)}/${nt}`), 1)) : M("", !0)], 2)])) : M("", !0)
   }
  }
 },
 mo = {
  class: "votes"
 },
 po = {
  class: "positive"
 },
 vo = {
  class: "negative"
 },
 _o = {
  __name: "ArticleCommentVotes",
  props: {
   articleId: {
    required: !0,
    type: Number
   },
   commentId: {
    required: !0,
    type: Number
   },
   voteCount: {
    required: !0,
    type: Object
   },
   userChoosenVote: {
    default: null,
    required: !1,
    type: String
   },
   isVoteActivated: {
    default: !0,
    type: Boolean
   }
  },
  setup(t) {
   const {
    isUserLogged: u
   } = ke(), {
    getAPIUrl: n
   } = de(), {
    t: c
   } = ce(), {
    login: p
   } = Ge(), {
    getSsid: b
   } = Oe(), h = t, {
    articleId: _,
    commentId: f,
    voteCount: r,
    userChoosenVote: m,
    isVoteActivated: g
   } = ve(h), I = be({
    ...r.value
   }), l = L(m.value);
   let E = g.value;

   function W(N = !1) {
    if (!u.value) return p(), !1;
    if (!E) return !1;
    E = !1;
    let y = N ? "upvote" : "downvote";
    $fetch(n(`articles/${_.value}/comments/${f.value}/votes`), {
     method: "POST",
     body: {
      vote: l.value === y ? null : y,
      usid: b()
     },
     onResponse({
      response: B
     }) {
      B.ok ? l.value === y ? (I[y]--, l.value = null) : (l.value !== null && I[l.value]--, I[y]++, l.value = y) : alert(B._data.content.error.message)
     }
    }).finally(() => {
     E = !0
    }).catch(() => {
     alert(c("_NEWS_INTERNAL_ERROR_"))
    })
   }
   return (N, y) => (a(), d("div", mo, [o("a", {
    href: "#",
    class: J(["vote", "ig-product-review-vote-up", {
     voted: e(l) === "upvote",
     activated: e(g)
    }]),
    onClick: y[0] || (y[0] = Z(B => W(!0), ["prevent"]))
   }, [y[2] || (y[2] = o("div", {
    class: "icon-like icon-xxs"
   }, null, -1)), o("span", po, x(e(I).upvote), 1)], 2), o("a", {
    href: "#",
    class: J(["vote", "ig-product-review-vote-up", {
     voted: e(l) === "downvote",
     activated: e(g)
    }]),
    onClick: y[1] || (y[1] = Z(B => W(!1), ["prevent"]))
   }, [y[3] || (y[3] = o("div", {
    class: "icon-dislike icon-xxs"
   }, null, -1)), o("span", vo, x(e(I).downvote), 1)], 2)]))
  }
 };

function fo() {
 const {
  getNewsDomain: t,
  getInstantGamingDomain: u
 } = Et(), {
  cropUrl: n
 } = de(), c = /(\b(https?|ftp):\/\/[-A-Z0-9+&@#\/%?=~_|!:,.;]*[-A-Z0-9+&@#\/%=~_|])/gim, p = "__BR__";

 function b(f) {
  return f ? (f = f.replace(/<br\s*\/?>\s*\n/gi, "<br>").replace(/<br\s*\/?>/gi, p), f = _(f).replaceAll(p, "<br>").replace(/\r?\n/g, "<br>"), f.replace(c, r => h(r) ? `<a href="${r}" rel="noopener noreferrer" class="comment-link internal">${n(r)}</a>` : `<a href="${r}" target="_blank" rel="noopener noreferrer nofollow" class="comment-link external" data-external-link="${r}">${n(r)}</a>`)) : ""
 }

 function h(f) {
  let r;
  try {
   r = new URL(f).hostname
  } catch {
   return !1
  }
  const m = new URL(t()).hostname,
   g = new URL(u()).hostname;
  return r === m || r === g || r.endsWith(".instant-gaming.com")
 }

 function _(f) {
  return f.replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;").replace(/"/g, "&quot;").replace(/'/g, "&#039;")
 }
 return {
  linkify: b
 }
}
const go = ["id"],
 ho = {
  class: "profile"
 },
 bo = ["href"],
 yo = {
  class: "text"
 },
 wo = ["innerHTML"],
 Eo = {
  class: "tag-time"
 },
 xo = {
  class: "infos"
 },
 Co = ["href", "innerHTML"],
 ko = ["innerHTML"],
 To = {
  key: 0,
  class: "see-more"
 },
 Lo = {
  class: "actions"
 },
 Ro = {
  class: "delete-text"
 },
 $o = {
  key: 0,
  class: "action-dot"
 },
 Io = {
  class: "tooltip"
 },
 So = 300,
 Mo = {
  __name: "ArticleCommentEntity",
  props: {
   comment: {
    required: !0,
    type: Object
   },
   articleId: {
    required: !0,
    type: Number
   },
   emitOptions: {
    required: !0,
    type: Object
   }
  },
  emits: ["custom-event"],
  setup(t, {
   emit: u
  }) {
   const {
    user: n,
    isUserLogged: c,
    isUserAllowedToComment: p
   } = ke(), {
    getTimeAgoWithCustomDateMarkers: b
   } = qe(), {
    t: h
   } = ce(), {
    Permissions: _,
    hasPermission: f
   } = st(), {
    getAPIUrl: r
   } = de(), {
    getSsid: m
   } = Oe(), {
    linkify: g
   } = fo(), I = t, {
    comment: l,
    articleId: E,
    emitOptions: W
   } = ve(I), N = u, y = O(() => l.value.parent_comment_id === null), B = L(!1), X = L(null), C = L(null), D = L(), U = L(), A = L(!1), z = O(() => l.value.is_removed), F = O(() => l.value.user.user_id === n.value.user_id), V = O(() => n.value.feedback), Q = O(() => {
    let q = new Date(l.value.created_at * 1e3),
     S = new Date,
     se = new Date;
    return se.setDate(S.getDate() - 1), p.value && F.value && !z.value && q.getTime() > se.getTime() && q.getTime() < S.getTime()
   }), P = O(() => c.value && !F.value), R = O(() => p.value), Y = O(() => c.value && f(_.NEWS_DISABLE_COMMENTS)), T = O(() => c.value && F.value), k = O(() => !z.value && (Y.value || T.value)), w = O(() => X.value === null ? null : X.value.offsetHeight), H = O(() => w.value !== null && w.value > So), ee = O(() => Y.value ? `${h("_NEWSARTICLE_COMMENT_DISABLE_ACTION_")} (admin)` : h("_NEWSARTICLE_COMMENT_REMOVE_ACTION_")), me = O(() => z.value ? h("_NEWSARTICLE_COMMENT_DELETED_") : g(l.value.content)), te = O(() => {
    let q = b(l.value.created_at);
    return l.value.created_at !== l.value.updated_at && (q += ` ${h("_NEWSARTICLE_COMMENT_EDITED_")}`), q
   });

   function ue() {
    if (!Q.value) return !1;
    B.value = !0, Ue()
   }

   function _e() {
    B.value = !1
   }

   function Te() {
    A.value = !A.value
   }
   async function Be() {
    if (!k.value || !confirm(h("_NEWSARTICLE_COMMENT_REMOVE_CONFIRM_"))) return !1;
    await $fetch(r(`articles/${E.value}/comments/${l.value.id}`), {
     method: "DELETE",
     body: {
      isAdminDisable: Y.value,
      usid: m()
     },
     onResponse({
      response: q
     }) {
      q.ok && N("custom-event", {
       type: W.value.REMOVE,
       id: l.value.id,
       is_parent: y.value,
       is_admin_disable: Y.value
      })
     }
    })
   }
   async function We() {
    if (!confirm(h("_NEWSARTICLE_COMMENT_REPORT_"))) return !1;
    $fetch(r(`articles/${E.value}/comments/${l.value.id}/report`), {
     method: "PATCH",
     body: {
      usid: m()
     },
     onResponse() {
      N("custom-event", {
       type: W.value.REPORT,
       id: l.value.id,
       is_parent: y.value
      })
     }
    })
   }

   function Le(q) {
    N("custom-event", {
     type: W.value.HIGHLIGHT,
     id: q,
     is_parent: y.value
    })
   }

   function Re(q) {
    N("custom-event", {
     type: W.value.SAVE,
     ...q
    }), _e()
   }

   function $e() {
    Ce(() => {
     D.value.show()
    })
   }

   function Ue() {
    Ce(() => {
     U.value.show()
    })
   }

   function Ie(q) {
    const S = q.target.closest("a.external");
    if (!S) return;
    q.preventDefault();
    const se = S.dataset.externalLink;
    se && N("custom-event", {
     type: W.value.OPEN_EXTERNAL_LINK_MODAL,
     url: se
    })
   }
   return ye(() => {
    H.value && (A.value = !0), C.value && C.value.addEventListener("click", Ie)
   }), ot(() => {
    C.value && C.value.removeEventListener("click", Ie)
   }), (q, S) => {
    const se = ut,
     i = at,
     v = _o;
    return a(), d(G, null, [S[12] || (S[12] = o("hr", null, null, -1)), o("div", {
     id: `comment-${e(l).id}`,
     class: J(["comment", e(y) ? "main" : "reply", {
      deleted: e(z)
     }])
    }, [Ne(s(se, {
     ref_key: "editWriteBox",
     ref: U,
     "original-text": e(l).content,
     "current-comment-id": e(l).id,
     "parent-comment-id": e(l).parent_comment_id,
     onCancelEdit: _e,
     onSaveComment: Re
    }, null, 8, ["original-text", "current-comment-id", "parent-comment-id"]), [
     [Xe, e(B)]
    ]), Ne(o("div", null, [o("div", ho, [o("a", {
     href: e(l).user.profile_url,
     target: "_blank",
     class: "avatar"
    }, [s(i, {
     url: e(l).user.avatar_url
    }, null, 8, ["url"])], 8, bo), o("div", yo, [o("div", {
     class: "nickname",
     innerHTML: e(l).user.nickname
    }, null, 8, wo), o("div", Eo, x(e(te)), 1)])]), o("div", xo, [o("div", {
     ref_key: "reactionDivRef",
     ref: X,
     class: J(["reaction", {
      overflow: e(A)
     }])
    }, [!e(y) && !e(z) ? (a(), d("a", {
     key: 0,
     href: `#comment-${e(l).replied_comment_id}`,
     onClick: S[0] || (S[0] = $ => Le(e(l).replied_comment_id)),
     innerHTML: "@" + e(l).replied_user_nickname + ": "
    }, null, 8, Co)) : M("", !0), o("span", {
     ref_key: "commentTextRef",
     ref: C,
     class: J({
      italic: e(z)
     }),
     innerHTML: e(me)
    }, null, 10, ko)], 2), e(H) ? (a(), d("div", To, [e(A) ? (a(), d("span", {
     key: 0,
     onClick: S[1] || (S[1] = $ => Te())
    }, x(e(h)("_NEWSARTICLE_COMMENT_READ_MORE_")), 1)) : (a(), d("span", {
     key: 1,
     onClick: S[2] || (S[2] = $ => Te())
    }, x(e(h)("_NEWSARTICLE_COMMENT_SHOW_LESS_")), 1))])) : M("", !0), o("div", Lo, [s(v, {
     "article-id": e(E),
     "comment-id": e(l).id,
     "vote-count": e(l).votes,
     "user-choosen-vote": e(l).user_vote,
     "is-vote-activated": !e(z)
    }, null, 8, ["article-id", "comment-id", "vote-count", "user-choosen-vote", "is-vote-activated"]), e(R) ? (a(), d("a", {
     key: 0,
     class: "reply-icon",
     onClick: S[3] || (S[3] = Z($ => $e(), ["prevent"]))
    }, [S[7] || (S[7] = o("div", {
     class: "icon-customer-support icon-xs",
     title: "Reply to comment"
    }, null, -1)), o("span", null, x(e(h)("_NEWSARTICLE_COMMENT_REPLY_ACTION_")), 1)])) : M("", !0), e(Q) && !e(z) ? (a(), d("a", {
     key: 1,
     class: "edit",
     onClick: S[4] || (S[4] = Z($ => ue(), ["prevent"]))
    }, [S[8] || (S[8] = o("div", {
     class: "icon-edit icon-xs",
     title: "Edit comment"
    }, null, -1)), o("span", null, x(e(h)("_NEWSARTICLE_COMMENT_EDIT_ACTION_")), 1)])) : M("", !0), e(k) ? (a(), d("a", {
     key: 2,
     class: "delete",
     onClick: S[5] || (S[5] = Z($ => Be(), ["prevent"]))
    }, [S[9] || (S[9] = o("div", {
     class: "icon-delete icon-xs",
     title: "Delete comment"
    }, null, -1)), o("span", Ro, x(e(ee)), 1)])) : M("", !0)])]), e(P) && e(V) ? (a(), d("div", $o, [S[11] || (S[11] = o("div", {
     class: "icon-more icon-xs"
    }, null, -1)), o("div", Io, [o("a", {
     onClick: S[6] || (S[6] = Z($ => We(), ["prevent"])),
     class: "report"
    }, [S[10] || (S[10] = o("div", {
     class: "icon-flag icon-xs",
     title: "Report comment"
    }, null, -1)), o("span", null, x(e(h)("_NEWSARTICLE_COMMENT_REPORT_ACTION_")), 1)])])])) : M("", !0), s(se, {
     ref_key: "replyWriteBox",
     ref: D,
     "parent-comment-id": e(l).parent_comment_id,
     "replied-user-id": e(l).user.user_id,
     "replied-comment-id": e(l).id,
     "replied-user-nickname": e(l).user.nickname,
     onSaveComment: Re
    }, null, 8, ["parent-comment-id", "replied-user-id", "replied-comment-id", "replied-user-nickname"])], 512), [
     [Xe, !e(B)]
    ])], 10, go)], 64)
   }
  }
 },
 No = {
  class: "comments"
 },
 Ao = {
  __name: "ArticleCommentThread",
  props: {
   thread: {
    required: !0,
    type: Object
   },
   articleId: {
    required: !0,
    type: Number
   }
  },
  emits: ["remove-comment", "report-comment", "highlight-comment", "save-comment", "edit-comment", "open-external-link-modal"],
  setup(t, {
   emit: u
  }) {
   const n = t,
    {
     thread: c,
     articleId: p
    } = ve(n),
    b = {
     REMOVE: "remove-comment",
     REPORT: "report-comment",
     HIGHLIGHT: "highlight-comment",
     SAVE: "save-comment",
     EDIT: "edit-comment",
     OPEN_EXTERNAL_LINK_MODAL: "open-external-link-modal"
    },
    h = u;

   function _(f) {
    if (!Object.values(b).includes(f.type)) return !1;
    if (f.type === b.OPEN_EXTERNAL_LINK_MODAL) {
     h(f.type, f.url);
     return
    }
    f.is_parent || (f.parent_comment_id = c.value.id), h(f.type, f)
   }
   return (f, r) => {
    const m = Mo;
    return a(), d("div", No, [(a(), re(m, {
     comment: e(c),
     key: `comment-${e(c).id}`,
     "article-id": e(p),
     "emit-options": b,
     onCustomEvent: _
    }, null, 8, ["comment", "article-id"])), e(c).children ? (a(!0), d(G, {
     key: 0
    }, oe(e(c).children, g => (a(), re(m, {
     comment: g,
     key: `comment-${g.id}`,
     "article-id": e(p),
     "emit-options": b,
     onCustomEvent: _,
     class: "children-container"
    }, null, 8, ["comment", "article-id"]))), 128)) : M("", !0)])
   }
  }
 },
 Oo = {
  class: "modal-title"
 },
 Do = {
  class: "modal-message readable"
 },
 zo = {
  class: "modal-url"
 },
 Bo = {
  class: "url-text"
 },
 Wo = {
  class: "modal-actions"
 },
 Uo = {
  __name: "ArticleCommentExternalLinkModal",
  emits: ["stay", "visit"],
  setup(t, {
   expose: u,
   emit: n
  }) {
   const {
    t: c
   } = ce(), {
    cropUrl: p
   } = de(), b = n, h = L(""), _ = L(null), f = O(() => p(h.value));

   function r(I) {
    return h.value = I, new Promise(l => {
     _.value = l
    })
   }

   function m() {
    b("stay"), _.value && (_.value(!1), _.value = null)
   }

   function g() {
    b("visit"), _.value && (_.value(!0), _.value = null)
   }
   return u({
    open: r
   }), (I, l) => (a(), d(G, null, [l[0] || (l[0] = o("div", {
    class: "icon-external-link icon-xxl"
   }, null, -1)), o("h2", Oo, x(e(c)("_NEWSARTICLE_COMMENT_EXTERNAL_LINK_MODAL_WARNING_TITLE_")), 1), o("p", Do, x(e(c)("_NEWSARTICLE_COMMENT_EXTERNAL_LINK_MODAL_WARNING_MESSAGE_")), 1), o("div", zo, [o("span", Bo, x(e(f)), 1)]), o("div", Wo, [o("button", {
    class: "button button-secondary",
    onClick: m
   }, x(e(c)("_NEWSARTICLE_COMMENT_EXTERNAL_LINK_MODAL_STAY_BUTTON_")), 1), o("button", {
    class: "button",
    onClick: g
   }, x(e(c)("_NEWSARTICLE_COMMENT_EXTERNAL_LINK_MODAL_VISIT_BUTTON_")), 1)])], 64))
  }
 };

function Po() {
 function t(u, n = 0) {
  return u ? u.getBoundingClientRect().top - (window.innerHeight || document.documentElement.clientHeight) - n < 0 : !1
 }
 return {
  isInViewport: t
 }
}
const Ho = {
  key: 0
 },
 Vo = {
  __name: "ArticleCommentContainer",
  props: {
   totalCommentsCount: {
    required: !0,
    type: Number
   },
   articleId: {
    required: !0,
    type: Number
   }
  },
  setup(t) {
   const {
    getAPIUrl: u
   } = de(), {
    isUserLogged: n,
    isUserAllowedToComment: c
   } = ke();
   qe();
   const {
    login: p
   } = Ge(), {
    t: b
   } = ce();
   st();
   const {
    isInViewport: h
   } = Po(), {
    getSsid: _
   } = Oe(), f = t, r = L(f.articleId), m = L(null), g = L(), I = L();
   let l = be([]),
    E = L(f.totalCommentsCount),
    W = L(!1),
    N = L(!1),
    y = null,
    B = null,
    X = 0;
   const C = O(() => !N.value),
    D = O(() => `${E.value} ${E.value>1?b("_NEWSARTICLE_COMMENT_PLURAL_"):b("_NEWSARTICLE_COMMENT_SINGLE_")}`),
    U = O(() => !1);

   function A() {
    W.value = !0, z()
   }
   async function z() {
    let T = `articles/${r.value}/comments`;
    l.length > 0 && (T += `?from=${l[l.length-1].id}`), await $fetch(u(`${T}`), {
     method: "GET",
     onResponse({
      response: k
     }) {
      if (k.ok) {
       N.value = !0;
       for (const w of L(k._data.content.comments).value) l.push(w);
       X += k._data.content.commentsCount
      } else alert(k._data.content)
     }
    })
   }

   function F(T) {
    $fetch(u(`articles/${r.value}/comments`), {
     method: "POST",
     body: {
      ...T,
      usid: _()
     },
     onResponse({
      response: k
     }) {
      if (k.ok) {
       let {
        comment: w,
        isNew: H
       } = k._data.content;
       const ee = w.parent_comment_id,
        me = w.id,
        te = ee ? l.findIndex(ue => ue.id === ee) : l.findIndex(ue => ue.id === me);
       if (H) te > -1 ? l[te].children.push(w) : (l.length >= 20 && l.pop(), l.unshift(w));
       else if (ee) {
        const ue = l[te].children.findIndex(_e => _e.id === me);
        l[te].children[ue] = w
       } else l[te].content = w.content;
       E.value++, X++
      }
     }
    })
   }

   function V(T) {
    const k = l.findIndex(w => w.id === (T.parent_comment_id || T.id));
    if (T.parent_comment_id !== void 0 && T.parent_comment_id !== null) {
     const w = l[k].children.findIndex(H => H.id === T.id);
     T.is_admin_disable ? l[k].children.splice(w, 1) : l[k].children[w].is_removed = !0
    } else T.is_admin_disable ? l.splice(k, 1) : l[k].is_removed = !0;
    E.value--
   }

   function Q(T) {
    const k = l.findIndex(w => w.id === (T.parent_comment_id || T.id));
    if (T.parent_comment_id !== void 0 && T.parent_comment_id !== null) {
     const w = l[k].children.findIndex(H => H.id === T.id);
     l[k].children[w].is_reported = !0
    } else l[k].is_reported = !0
   }

   function P(T) {
    y !== null && (B.classList.remove("highlight"), B = null, clearTimeout(y)), B = document.getElementById(`comment-${T.id}`), B.classList.add("highlight"), y = setTimeout(() => {
     B.classList.remove("highlight"), B = null, y = null
    }, 3e3)
   }
   async function R(T) {
    if (!g.value || !I.value) return !1;
    g.value.open();
    const k = await I.value.open(T);
    return k && window.open(T, "_blank", "noopener,noreferrer"), k
   }

   function Y() {
    g.value && g.value.close()
   }
   return ye(() => {
    const T = () => {
     W.value || h(m.value, 300) && (A(), document.removeEventListener("scroll", T))
    };
    document.addEventListener("scroll", T), T()
   }), (T, k) => {
    const w = ut,
     H = Ao,
     ee = Uo,
     me = Tt;
    return a(), d("section", {
     class: "comments-container",
     ref_key: "container",
     ref: m
    }, [o("h2", null, x(e(D)), 1), e(C) ? (a(), d("div", Ho, x(e(b)("_NEWS_LOADING_")), 1)) : (a(), d(G, {
     key: 1
    }, [e(c) ? (a(), re(w, {
     key: 0,
     "is-showing-by-default": !0,
     onSaveComment: F
    })) : M("", !0), e(n) ? M("", !0) : (a(), d("a", {
     key: 1,
     onClick: k[0] || (k[0] = Z(te => e(p)(), ["prevent"])),
     href: "#",
     class: "write-login input"
    }, x(e(b)("_NEWSARTICLE_COMMENT_LOGIN_")), 1)), (a(!0), d(G, null, oe(e(l), te => (a(), re(H, {
     key: `thread-${te.id}`,
     thread: te,
     "article-id": e(r),
     onRemoveComment: V,
     onReportComment: Q,
     onHighlightComment: P,
     onSaveComment: F,
     onOpenExternalLinkModal: R
    }, null, 8, ["thread", "article-id"]))), 128)), e(U) ? (a(), d("a", {
     key: 2,
     onClick: Z(z, ["prevent"]),
     href: "#",
     class: "see-more button button-m button-secondary"
    }, [o("span", null, x(e(b)("_NEWS_LOAD_MORE_")), 1), k[1] || (k[1] = o("div", {
     class: "icon-arrow icon-xxs"
    }, null, -1))])) : M("", !0)], 64)), s(me, {
     ref_key: "externalLinkModalRef",
     ref: g
    }, {
     default: Ae(() => [s(ee, {
      ref_key: "externalLinkContentRef",
      ref: I,
      onStay: Y,
      onVisit: Y
     }, null, 512)]),
     _: 1
    }, 512)], 512)
   }
  }
 },
 Yo = {
  class: "gonna-like"
 },
 jo = {
  class: "listing-news listing-vertical"
 },
 Xo = {
  __name: "ArticleSuggestions",
  props: ["content"],
  setup(t) {
   const {
    t: u
   } = ce();
   return (n, c) => {
    const p = $t;
    return a(), d("aside", Yo, [o("section", null, [o("h2", null, x(e(u)("_NEWSARTICLE_PROBABLY_GONNA_LIKE_")), 1), o("div", jo, [(a(!0), d(G, null, oe(t.content, (b, h) => (a(), re(p, {
     key: h,
     article: b,
     "can-display-video": !1
    }, null, 8, ["article"]))), 128))])])])
   }
  }
 },
 Go = {
  class: "news-container article"
 },
 qo = {
  class: "banner"
 },
 Fo = ["srcset", "media"],
 Ko = ["src"],
 ll = {
  __name: "[id]",
  async setup(t) {
   let u, n;
   const c = xt(),
    {
     buildCanonicalUrl: p,
     buildMediaUrl: b,
     getAPIUrl: h
    } = de(),
    {
     buildMetas: _
    } = It(),
    {
     Medias: f,
     MediasType: r,
     getMediaSrcset: m,
     getMediaOriginalSize: g
    } = it();
   ce();
   let I = window.appData && window.appData.content.article && c.params.id.startsWith(window.appData.content.article.id + "-");
   const l = I ? window.appData : ([u, n] = Ct(() => St(h(`articles/${c.params.id}`), {
     onResponseError({
      response: C
     }) {
      if (C.status === 404) throw kt({
       statusCode: 404,
       statusMessage: "Page Not Found"
      })
     }
    }, "$pxxh7i0jjk")), u = await u, n(), u).data.value,
    E = L(l.content.article),
    W = L(l.content.comments),
    N = L(l.content.product),
    y = L(l.content.similar_articles),
    B = L(l.content.reactions),
    X = L(l.content.alongside_articles);
   return _(E.value.title + " - IG News", E.value.title, E.value.seo_name.replaceAll("-", ", "), p(E.value), E.value.seo_name), I && (window.appData.content.article = null), ye(() => {
    document.getElementById("news-article-jsonld")?.remove()
   }), (C, D) => {
    const U = Kn,
     A = io,
     z = Vo,
     F = Xo;
    return a(), d("div", Go, [o("div", qo, [o("picture", null, [(a(!0), d(G, null, oe(e(m)(e(f).COVER, e(r).ARTICLE), V => (a(), d("source", {
     srcset: e(b)(e(E).id, e(E).seo_name, e(E).cover_filename, e(f).COVER, V.size),
     media: `(max-width: ${V.maxWidth}px)`
    }, null, 8, Fo))), 256)), o("img", {
     src: e(b)(e(E).id, e(E).seo_name, e(E).cover_filename, e(f).COVER, e(g)(e(f).COVER, e(r).ARTICLE))
    }, null, 8, Ko)])]), e(E) ? (a(), re(U, {
     key: 0,
     content: e(E),
     product: e(N),
     reactions: e(B)
    }, null, 8, ["content", "product", "reactions"])) : M("", !0), s(A, {
     content: e(X)
    }, null, 8, ["content"]), s(z, {
     "total-comments-count": e(W).total_count,
     "article-id": e(E).id
    }, null, 8, ["total-comments-count", "article-id"]), e(y).length ? (a(), re(F, {
     key: 1,
     content: e(y)
    }, null, 8, ["content"])) : M("", !0)])
   }
  }
 };
export {
 ll as
 default
};