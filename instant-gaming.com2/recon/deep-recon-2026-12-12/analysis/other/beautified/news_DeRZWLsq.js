import {
 i as e,
 n as t,
 r as n,
 t as r
} from "./B0BJBb9y.js";
import {
 $ as i,
 At as a,
 B as o,
 Dt as s,
 Et as c,
 G as l,
 I as u,
 L as d,
 M as f,
 Mt as p,
 Nt as m,
 Pt as h,
 R as g,
 W as _,
 _t as v,
 ct as y,
 ft as b,
 gt as x,
 it as S,
 k as C,
 lt as w,
 q as T,
 rn as E,
 st as ee,
 tn as D,
 tt as O,
 vt as k,
 wt as A,
 yt as j,
 z as M
} from "./Bz8yU5al.js";
import {
 $ as N,
 Ft as P,
 It as F,
 Lt as I,
 Pt as L,
 Rt as R,
 ct as z,
 jt as B,
 t as te
} from "./DSxfzGzR.js";
import {
 i as V,
 j as H,
 lt as U,
 mt as W,
 n as G,
 r as K,
 s as q,
 t as J
} from "./DXb2zgSG.js";
import {
 c as ne,
 o as Y,
 r as re,
 u as ie
} from "#entry";
import {
 n as X,
 r as ae,
 t as Z
} from "./Bodlgl2W.js";
import {
 t as oe
} from "./BhuynIs2.js";
import {
 t as se
} from "./DKXZ0Tmo.js";

function ce() {
 let {
  getAPIUrl: e
 } = J(), {
  getSsid: t,
  setSsid: n
 } = re(), {
  setUser: r,
  clearUser: i
 } = Y();
 async function a() {
  let t = await W(e(`init`));
  n(t.content.ssid), t.content.user.user_id ? r(t.content.user) : i()
 }

 function o(n, r) {
  return W.raw(e(n), {
   ...r,
   body: {
    ...r.body,
    usid: t()
   },
   ignoreResponseError: !0
  })
 }
 async function s(e, n = {}) {
  let r = t(),
   i = await o(e, n);
  if (i.status !== 401) return i;
  try {
   await a()
  } catch {
   return i
  }
  return r === t() ? i : o(e, n)
 }
 return {
  send: s,
  refreshSession: a
 }
}
var le = {
  class: `emojis`
 },
 ue = [`onClick`],
 de = {
  class: `add-reaction`
 },
 fe = {
  class: `panel`,
  id: `emoji-panel`
 },
 pe = [`onClick`],
 me = {
  __name: `Reactions`,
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
  setup(e) {
   let {
    isUserLogged: t
   } = Y(), {
    t: n
   } = K(), {
    login: r
   } = X(), {
    send: i
   } = ce(), a = e, l = U(`emojis`), {
    articleId: f,
    countByReaction: m,
    userReaction: g
   } = p(a), _ = c({
    ...O(),
    ...m.value
   }), v = s(g.value), y = s(!1), x = s(!0), S = u(() => {
    let e = [];
    Object.keys(_).forEach(t => {
     _[t] > 0 && e.push(t)
    });
    let t = e.sort((e, t) => _[t] - _[e]),
     n = [];
    return t.reverse().forEach(e => {
     n.push({
      key: e,
      value: _[e]
     })
    }), n.sort((e, t) => t.value - e.value)
   });

   function T() {
    y.value = !y.value, y && document.addEventListener(`click`, k)
   }
   async function ee(e) {
    if (!t.value) return r(), !1;
    if (!x.value) return !1;
    x.value = !1;
    try {
     let t = await i(`articles/${f.value}/reactions`, {
      method: `POST`,
      body: {
       reaction: v.value === e ? null : e
      }
     });
     t.ok ? v.value === e ? (_[e]--, v.value = null) : (v.value !== null && _[v.value]--, _[e]++, v.value = e) : alert(t._data.content.error.message)
    } catch {
     alert(n(`_NEWS_INTERNAL_ERROR_`))
    } finally {
     x.value = !0, y.value = !1
    }
   }

   function O() {
    let e = {};
    return l.value.forEach(t => {
     e[t] = 0
    }), e
   }

   function k(e) {
    y.value && document.getElementById(`emoji-panel`) !== e.target && (y.value = !1, document.removeEventListener(`click`, k))
   }
   return (e, t) => (w(), o(`div`, le, [(w(!0), o(C, null, b(h(S), e => (w(), o(`div`, {
    onClick: R(t => ee(e.key), [`prevent`, `stop`]),
    class: D([`emoji`, {
     selected: h(v) === e.key
    }])
   }, [d(`div`, {
    class: D([`emoji-s`, `emoji-${e.key}`])
   }, null, 2), d(`span`, null, E(e.value), 1)], 10, ue))), 256)), d(`div`, de, [d(`div`, {
    class: `emoji-m emoji-add`,
    onClick: t[0] ||= R(e => T(), [`prevent`, `stop`])
   })]), j(d(`div`, fe, [(w(!0), o(C, null, b(Object.keys(h(_)), e => (w(), o(`div`, {
    onClick: R(t => ee(e), [`prevent`, `stop`]),
    class: D([`emoji-xl`, `emoji-${e}`])
   }, null, 10, pe))), 256))], 512), [
    [F, h(y)]
   ])]))
  }
 },
 he = {
  class: `buy-game`
 },
 ge = [`href`, `title`],
 _e = [`alt`, `src`],
 ve = {
  key: 0,
  class: `discount`
 },
 ye = {
  class: `right-content`
 },
 be = {
  class: `information`
 },
 xe = {
  class: `title`
 },
 Se = {
  key: 0,
  class: `numbers`
 },
 Ce = {
  key: 0,
  class: `retail`
 },
 we = {
  class: `price`
 },
 Te = [`href`],
 Ee = {
  __name: `PanelBuyGame`,
  props: {
   product: {
    required: !0,
    type: Object
   }
  },
  setup(e) {
   let {
    getInstantGamingProductUrl: t,
    getInstantGamingProductCoverUrl: n
   } = J(), {
    t: r
   } = K(), i = e, a = u(() => i.product.preorder ? r(`_NEWSARTICLE_PRODUCT_BUY_PREORDER_`) : i.product.price > 0 && !i.product.is_free_to_play ? r(`_NEWSARTICLE_PRODUCT_BUY_`) : r(`_NEWSARTICLE_PRODUCT_VIEW_`));
   return (r, s) => (w(), o(`div`, he, [d(`a`, {
    class: `cover video`,
    href: `${h(t)(i.product)}?utm_source=ign&utm_medium=article&utm_campaign=product`,
    target: `_blank`,
    title: `${i.product.name} ${i.product.price}€`
   }, [d(`picture`, null, [d(`img`, {
    class: `picture`,
    loading: `lazy`,
    width: `275px`,
    height: `158px`,
    alt: i.product.name,
    src: h(n)(i.product)
   }, null, 8, _e)]), i.product.discount > 0 ? (w(), o(`div`, ve, ` -` + E(e.product.discount) + `% `, 1)) : M(``, !0)], 8, ge), d(`div`, ye, [d(`div`, be, [d(`span`, xe, E(e.product.name), 1), i.product.price > 0 && !i.product.is_free_to_play ? (w(), o(`div`, Se, [i.product.retail > 0 ? (w(), o(`span`, Ce, E(e.product.retail) + `€ `, 1)) : M(``, !0), d(`span`, we, E(e.product.price) + `€ `, 1)])) : M(``, !0)]), d(`a`, {
    class: `button`,
    href: `${h(t)(i.product)}?utm_source=ign&utm_medium=article&utm_campaign=product`,
    target: `_blank`
   }, E(h(a)), 9, Te)])]))
  }
 };

function De(e, t) {
 t === void 0 && (t = {});
 var n = t.insertAt;
 if (e && typeof document < `u`) {
  var r = document.head || document.getElementsByTagName(`head`)[0],
   i = document.createElement(`style`);
  i.type = `text/css`, n === `top` && r.firstChild ? r.insertBefore(i, r.firstChild) : r.appendChild(i), i.styleSheet ? i.styleSheet.cssText = e : i.appendChild(document.createTextNode(e))
 }
}
De(`.vel-fade-enter-active,.vel-fade-leave-active{-webkit-transition:all .3s ease;transition:all .3s ease}.vel-fade-enter-from,.vel-fade-leave-to{opacity:0}.vel-img-swiper{display:block;position:relative}.vel-modal{background:rgba(0,0,0,.5);bottom:0;left:0;margin:0;position:fixed;right:0;top:0;z-index:9998}.vel-img-wrapper{left:50%;margin:0;position:absolute;top:50%;-webkit-transform:translate(-50% -50%);transform:translate(-50% -50%);-webkit-transition:.3s linear;transition:.3s linear;will-change:transform opacity}.vel-img,.vel-img-wrapper{-webkit-user-select:none;-moz-user-select:none;-ms-user-select:none;user-select:none}.vel-img{background-color:rgba(0,0,0,.7);-webkit-box-shadow:0 5px 20px 2px rgba(0,0,0,.7);box-shadow:0 5px 20px 2px rgba(0,0,0,.7);display:block;max-height:80vh;max-width:80vw;position:relative;-webkit-transition:-webkit-transform .3s ease-in-out;transition:-webkit-transform .3s ease-in-out;transition:transform .3s ease-in-out;transition:transform .3s ease-in-out,-webkit-transform .3s ease-in-out}@media (max-width:750px){.vel-img{max-height:95vh;max-width:85vw}}.vel-btns-wrapper{position:static}.vel-btns-wrapper .btn__close,.vel-btns-wrapper .btn__next,.vel-btns-wrapper .btn__prev{-webkit-tap-highlight-color:transparent;color:#fff;cursor:pointer;font-size:32px;opacity:.6;outline:none;position:absolute;top:50%;-webkit-transform:translateY(-50%);transform:translateY(-50%);-webkit-transition:.15s linear;transition:.15s linear;-webkit-user-select:none;-moz-user-select:none;-ms-user-select:none;user-select:none}.vel-btns-wrapper .btn__close:hover,.vel-btns-wrapper .btn__next:hover,.vel-btns-wrapper .btn__prev:hover{opacity:1}.vel-btns-wrapper .btn__close.disable,.vel-btns-wrapper .btn__close.disable:hover,.vel-btns-wrapper .btn__next.disable,.vel-btns-wrapper .btn__next.disable:hover,.vel-btns-wrapper .btn__prev.disable,.vel-btns-wrapper .btn__prev.disable:hover{cursor:default;opacity:.2}.vel-btns-wrapper .btn__next{right:12px}.vel-btns-wrapper .btn__prev{left:12px}.vel-btns-wrapper .btn__close{right:10px;top:24px}@media (max-width:750px){.vel-btns-wrapper .btn__next,.vel-btns-wrapper .btn__prev{font-size:20px}.vel-btns-wrapper .btn__close{font-size:24px}.vel-btns-wrapper .btn__next{right:4px}.vel-btns-wrapper .btn__prev{left:4px}}.vel-modal.is-rtl .vel-btns-wrapper .btn__next{left:12px;right:auto}.vel-modal.is-rtl .vel-btns-wrapper .btn__prev{left:auto;right:12px}@media (max-width:750px){.vel-modal.is-rtl .vel-btns-wrapper .btn__next{left:4px;right:auto}.vel-modal.is-rtl .vel-btns-wrapper .btn__prev{left:auto;right:4px}}.vel-modal.is-rtl .vel-img-title{direction:rtl}`), De(`.vel-loading{left:50%;position:absolute;top:50%;-webkit-transform:translate(-50%,-50%);transform:translate(-50%,-50%)}.vel-loading .ring{display:inline-block;height:64px;width:64px}.vel-loading .ring:after{-webkit-animation:ring 1.2s linear infinite;animation:ring 1.2s linear infinite;border-color:hsla(0,0%,100%,.7) transparent;border-radius:50%;border-style:solid;border-width:5px;content:" ";display:block;height:46px;margin:1px;width:46px}@-webkit-keyframes ring{0%{-webkit-transform:rotate(0deg);transform:rotate(0deg)}to{-webkit-transform:rotate(1turn);transform:rotate(1turn)}}@keyframes ring{0%{-webkit-transform:rotate(0deg);transform:rotate(0deg)}to{-webkit-transform:rotate(1turn);transform:rotate(1turn)}}`), De(`.vel-on-error{left:50%;position:absolute;top:50%;-webkit-transform:translate(-50%,-50%);transform:translate(-50%,-50%)}.vel-on-error .icon{color:#aaa;font-size:80px}`), De(`.vel-img-title{bottom:60px;color:#ccc;cursor:default;font-size:12px;left:50%;line-height:1;max-width:80%;opacity:.8;overflow:hidden;position:absolute;text-align:center;text-overflow:ellipsis;-webkit-transform:translate(-50%);transform:translate(-50%);-webkit-transition:opacity .15s;transition:opacity .15s;white-space:nowrap}.vel-img-title:hover{opacity:1}`), De(`.vel-icon{fill:currentColor;height:1em;overflow:hidden;vertical-align:-.15em;width:1em}`), De(`.vel-toolbar{border-radius:4px;bottom:8px;display:-webkit-box;display:-ms-flexbox;display:flex;left:50%;opacity:.9;overflow:hidden;padding:0;position:absolute;-webkit-transform:translate(-50%);transform:translate(-50%)}.vel-toolbar,.vel-toolbar .toolbar-btn{background-color:#2d2d2d;-webkit-user-select:none;-moz-user-select:none;-ms-user-select:none;user-select:none}.vel-toolbar .toolbar-btn{-ms-flex-negative:0;-webkit-tap-highlight-color:transparent;color:#fff;cursor:pointer;flex-shrink:0;font-size:20px;outline:none;padding:6px 10px}.vel-toolbar .toolbar-btn:active,.vel-toolbar .toolbar-btn:hover{background-color:#3d3d3d}`);
var Q = `vel`,
 $ = T({
  name: `SvgIcon`,
  props: {
   type: {
    type: String,
    default: ``
   }
  },
  setup: e => () => l(`svg`, {
   class: `${Q}-icon icon`,
   "aria-hidden": `true`
  }, [l(`use`, {
   "xlink:href": `#icon-${e.type}`
  }, null)])
 }),
 Oe = typeof window < `u`,
 ke = () => {},
 Ae = !1;
if (Oe) try {
 let e = {};
 Object.defineProperty(e, "passive", {
  get() {
   Ae = !0
  }
 }), window.addEventListener(`test-passive`, ke, e)
} catch {}
var je = function(e, t, n) {
  let r = arguments.length > 3 && arguments[3] !== void 0 && arguments[3];
  Oe && e.addEventListener(t, n, !!Ae && {
   capture: !1,
   passive: r
  })
 },
 Me = (e, t, n) => {
  Oe && e.removeEventListener(t, n)
 },
 Ne = e => {
  e.preventDefault()
 },
 Pe = Object.prototype.toString,
 Fe = e => t => Pe.call(t).slice(8, -1) === e,
 Ie = e => !!e && Fe(`Object`)(e),
 Le = e => !!e && Fe(`String`)(e);

function Re(e) {
 return e != null
}
var ze = T({
  name: `Toolbar`,
  props: {
   zoomIn: {
    type: Function,
    default: ke
   },
   zoomOut: {
    type: Function,
    default: ke
   },
   rotateLeft: {
    type: Function,
    default: ke
   },
   rotateRight: {
    type: Function,
    default: ke
   },
   resize: {
    type: Function,
    default: ke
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
  setup: e => () => l(`div`, {
   class: `${Q}-toolbar`
  }, [!e.zoomDisabled && l(C, null, [l(`div`, {
   role: `button`,
   "aria-label": `zoom in button`,
   class: `toolbar-btn toolbar-btn__zoomin`,
   onClick: e.zoomIn
  }, [l($, {
   type: `zoomin`
  }, null)]), l(`div`, {
   role: `button`,
   "aria-label": `zoom out button`,
   class: `toolbar-btn toolbar-btn__zoomout`,
   onClick: e.zoomOut
  }, [l($, {
   type: `zoomout`
  }, null)])]), l(`div`, {
   role: `button`,
   "aria-label": `resize image button`,
   class: `toolbar-btn toolbar-btn__resize`,
   onClick: e.resize
  }, [l($, {
   type: `resize`
  }, null)]), !e.rotateDisabled && l(C, null, [l(`div`, {
   role: `button`,
   "aria-label": `image rotate left button`,
   class: `toolbar-btn toolbar-btn__rotate`,
   onClick: e.rotateLeft
  }, [l($, {
   type: `rotate-left`
  }, null)]), l(`div`, {
   role: `button`,
   "aria-label": `image rotate right button`,
   class: `toolbar-btn toolbar-btn__rotate`,
   onClick: e.rotateRight
  }, [l($, {
   type: `rotate-right`
  }, null)])])])
 }),
 Be = () => l(`div`, {
  class: `${Q}-loading`
 }, [l(`div`, {
  class: `ring`
 }, null)]),
 Ve = () => l(`div`, {
  class: `${Q}-on-error`
 }, [l(`div`, {
  class: `ring`
 }, null), l($, {
  type: `img-broken`
 }, null)]),
 He = (e, t) => {
  let {
   slots: n
  } = t;
  return l(`div`, {
   class: `${Q}-img-title`
  }, [n.default ? n.default() : ``])
 },
 Ue = T({
  name: `DefaultIcons`,
  setup: () => () => l(`svg`, {
   "aria-hidden": !0,
   style: `position: absolute; width: 0; height: 0; overflow: hidden; visibility: hidden;`
  }, [l(`symbol`, {
   id: `icon-rotate-right`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M275.199914 450.496179v20.031994c0.384-38.079988 12.543996-67.423979 36.479989-87.967973 22.431993-20.351994 49.215985-30.55999 80.319975-30.55999 32.06399 0 59.295981 10.175997 81.759974 30.55999 22.815993 20.543994 34.591989 49.887984 35.359989 87.967973v123.935961c-0.768 37.887988-12.543996 67.135979-35.359989 87.679973-22.431993 20.351994-49.695984 30.75199-81.759974 31.10399a120.255962 120.255962 0 0 1-72.991978-24.895992c-21.503993-15.839995-35.359989-38.751988-41.567987-68.735979h60.831981c9.247997 23.007993 27.167992 34.495989 53.759983 34.49599 37.535988-0.384 56.863982-21.407993 57.983982-63.071981v-38.751988c-28.095991 8.863997-54.303983 13.119996-78.623975 12.735996a91.263971 91.263971 0 0 1-68.447979-27.711991c-18.847994-18.303994-28.095991-47.231985-27.711991-86.847973z m62.55998 24.863992c7.103998 24.799992 25.215992 37.343988 54.271983 37.663989 27.103992-0.288 44.703986-11.327996 52.831984-33.11999 3.135999-8.383997 2.655999-29.599991-1.28-38.559988-8.607997-19.615994-25.791992-29.695991-51.551984-30.20799-28.383991 0.576-46.303986 12.639996-53.759983 36.159988a58.719982 58.719982 0 0 0-0.512 28.063991z m390.335878 115.711964v-116.895963c-1.12-41.311987-20.447994-62.335981-57.983981-63.07198-37.727988 0.768-56.959982 21.791993-57.695982 63.07198v116.895963c0.768 41.663987 19.999994 62.68798 57.695982 63.071981 37.535988-0.384 56.863982-21.407993 57.983981-63.071981z m-174.815945 3.391999v-123.935961c0.384-38.079988 12.543996-67.423979 36.479989-87.967973 22.431993-20.351994 49.215985-30.55999 80.319975-30.55999 32.06399 0 59.295981 10.175997 81.759974 30.55999 22.815993 20.543994 34.591989 49.887984 35.359989 87.967973v123.935961c-0.768 37.887988-12.543996 67.135979-35.359989 87.679973-22.431993 20.351994-49.695984 30.75199-81.759974 31.10399-31.10399-0.384-57.887982-10.751997-80.319975-31.10399-23.935993-20.543994-36.127989-49.791984-36.479989-87.679973z m282.559912-479.07185A509.887841 509.887841 0 0 0 511.99984 0.00032C229.215928 0.00032 0 229.216248 0 512.00016s229.215928 511.99984 511.99984 511.99984 511.99984-229.215928 511.99984-511.99984c0-3.743999-0.032-7.455998-0.128-11.167997-1.631999-11.295996-8.159997-27.103992-31.87199-27.103991-27.487991 0-31.67999 21.247993-32.03199 32.06399l0.032 4.127999a30.62399 30.62399 0 0 0 0.16 2.079999H959.9997c0 247.423923-200.575937 447.99986-447.99986 447.99986S63.99998 759.424083 63.99998 512.00016 264.575917 64.0003 511.99984 64.0003a446.079861 446.079861 0 0 1 277.439913 96.22397l-94.91197 91.679971c-25.439992 24.607992-17.439995 44.991986 17.887994 45.599986l188.031942 3.295999a64.31998 64.31998 0 0 0 65.055979-62.84798l3.295999-188.127942C969.407697 15.040315 949.311703 5.792318 923.871711 30.368311l-87.999972 85.023973z`,
   fill: ``
  }, null)]), l(`symbol`, {
   id: `icon-rotate-left`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M275.199914 450.496179v20.031994c0.384-38.079988 12.543996-67.423979 36.479989-87.967973 22.431993-20.351994 49.215985-30.55999 80.319975-30.55999 32.06399 0 59.295981 10.175997 81.759974 30.55999 22.815993 20.543994 34.591989 49.887984 35.359989 87.967973v123.935961c-0.768 37.887988-12.543996 67.135979-35.359989 87.679973-22.431993 20.351994-49.695984 30.75199-81.759974 31.10399a120.255962 120.255962 0 0 1-72.991978-24.895992c-21.503993-15.839995-35.359989-38.751988-41.567987-68.735979h60.831981c9.247997 23.007993 27.167992 34.495989 53.759983 34.49599 37.535988-0.384 56.863982-21.407993 57.983982-63.071981v-38.751988c-28.095991 8.863997-54.303983 13.119996-78.623975 12.735996a91.263971 91.263971 0 0 1-68.447979-27.711991c-18.847994-18.303994-28.095991-47.231985-27.711991-86.847973z m62.55998 24.863992c7.103998 24.799992 25.215992 37.343988 54.271983 37.663989 27.103992-0.288 44.703986-11.327996 52.831984-33.11999 3.135999-8.383997 2.655999-29.599991-1.28-38.559988-8.607997-19.615994-25.791992-29.695991-51.551984-30.20799-28.383991 0.576-46.303986 12.639996-53.759983 36.159988a58.719982 58.719982 0 0 0-0.512 28.063991z m390.335878 115.711964v-116.895963c-1.12-41.311987-20.447994-62.335981-57.983981-63.07198-37.727988 0.768-56.959982 21.791993-57.695982 63.07198v116.895963c0.768 41.663987 19.999994 62.68798 57.695982 63.071981 37.535988-0.384 56.863982-21.407993 57.983981-63.071981z m-174.815945 3.391999v-123.935961c0.384-38.079988 12.543996-67.423979 36.479989-87.967973 22.431993-20.351994 49.215985-30.55999 80.319975-30.55999 32.06399 0 59.295981 10.175997 81.759974 30.55999 22.815993 20.543994 34.591989 49.887984 35.359989 87.967973v123.935961c-0.768 37.887988-12.543996 67.135979-35.359989 87.679973-22.431993 20.351994-49.695984 30.75199-81.759974 31.10399-31.10399-0.384-57.887982-10.751997-80.319975-31.10399-23.935993-20.543994-36.127989-49.791984-36.479989-87.679973zM188.159941 115.392284A509.887841 509.887841 0 0 1 511.99984 0.00032c282.783912 0 511.99984 229.215928 511.99984 511.99984s-229.215928 511.99984-511.99984 511.99984S0 794.784072 0 512.00016c0-3.743999 0.032-7.455998 0.128-11.167997 1.631999-11.295996 8.159997-27.103992 31.87199-27.103991 27.487991 0 31.67999 21.247993 32.03199 32.06399L63.99998 509.920161a30.62399 30.62399 0 0 1-0.16 2.079999H63.99998c0 247.423923 200.575937 447.99986 447.99986 447.99986s447.99986-200.575937 447.99986-447.99986S759.423763 64.0003 511.99984 64.0003a446.079861 446.079861 0 0 0-277.439913 96.22397l94.91197 91.679971c25.439992 24.607992 17.439995 44.991986-17.887994 45.599986L123.551961 300.800226a64.31998 64.31998 0 0 1-65.055979-62.84798l-3.295999-188.127942C54.591983 15.040315 74.687977 5.792318 100.127969 30.368311l87.999972 85.023973z`,
   fill: ``
  }, null)]), l(`symbol`, {
   id: `icon-resize`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M456.036919 791.8108 270.553461 791.8108 460.818829 601.572038l-39.593763-39.567157L231.314785 751.915162l0.873903-183.953615c0-15.465227-12.515035-27.981285-27.981285-27.981285s-27.981285 12.515035-27.981285 27.981285l0 251.829516c0 8.3072 3.415796 14.975063 8.826016 19.564591 5.082762 5.192256 12.132318 8.416693 19.947308 8.416693l251.036453 0c15.46625 0 27.981285-12.514012 27.981285-27.981285C484.018204 804.325835 471.504192 791.8108 456.036919 791.8108zM838.945819 184.644347c-5.082762-5.191232-12.132318-8.416693-19.947308-8.416693L567.961034 176.227654c-15.46625 0-27.981285 12.515035-27.981285 27.981285 0 15.46625 12.514012 27.981285 27.981285 27.981285l185.483458 0L563.206754 422.427962l39.567157 39.567157 189.910281-189.910281-0.873903 183.953615c0 15.46625 12.514012 27.981285 27.981285 27.981285s27.981285-12.514012 27.981285-27.981285L847.772858 204.208938C847.771835 195.902762 844.356039 189.234899 838.945819 184.644347zM847.771835 64.303538 176.227142 64.303538c-61.809741 0-111.924115 50.115398-111.924115 111.924115l0 671.544693c0 61.809741 50.114374 111.924115 111.924115 111.924115l671.544693 0c61.809741 0 111.924115-50.114374 111.924115-111.924115l0-671.544693C959.69595 114.418936 909.581576 64.303538 847.771835 64.303538zM903.733381 847.772346c0 30.878265-25.056676 55.962569-55.962569 55.962569L176.227142 903.734916c-30.90487 0-55.962569-25.084305-55.962569-55.962569l0-671.544693c0-30.9325 25.056676-55.962569 55.962569-55.962569l671.544693 0c30.90487 0 55.962569 25.03007 55.962569 55.962569L903.734404 847.772346z`
  }, null)]), l(`symbol`, {
   id: `icon-img-broken`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M810.666667 128H213.333333c-46.933333 0-85.333333 38.4-85.333333 85.333333v597.333334c0 46.933333 38.4 85.333333 85.333333 85.333333h597.333334c46.933333 0 85.333333-38.4 85.333333-85.333333V213.333333c0-46.933333-38.4-85.333333-85.333333-85.333333z m0 682.666667H213.333333v-195.413334l42.24 42.24 170.666667-170.666666 170.666667 170.666666 170.666666-170.24L810.666667 530.346667V810.666667z m0-401.493334l-43.093334-43.093333-170.666666 171.093333-170.666667-170.666666-170.666667 170.666666-42.24-42.666666V213.333333h597.333334v195.84z`
  }, null)]), l(`symbol`, {
   id: `icon-prev`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M784.652701 955.6957 346.601985 517.644983c-2.822492-2.822492-2.822492-7.902977 0-11.289967l439.179713-439.179713c6.77398-6.77398 10.725469-16.370452 10.725469-25.966924L796.507166 36.692393c0-20.32194-16.370452-36.692393-36.692393-36.692393l-4.515987 0c-9.596472 0-19.192944 3.951488-25.966924 10.725469L250.072767 489.420066c-12.418964 12.418964-12.418964 32.740904 0 45.159868l477.565601 477.565601c7.338479 7.338479 17.499449 11.854465 28.224917 11.854465l0 0c22.015436 0 40.079383-18.063947 40.079383-40.079383l0 0C796.507166 973.759647 791.99118 963.598677 784.652701 955.6957z`
  }, null)]), l(`symbol`, {
   id: `icon-next`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M246.121279 955.6957l438.050717-438.050717c2.822492-2.822492 2.822492-7.902977 0-11.289967L244.992282 67.175303c-6.77398-6.77398-10.725469-16.370452-10.725469-25.966924L234.266814 36.692393C234.266814 16.370452 250.637266 0 270.959206 0l4.515987 0c9.596472 0 19.192944 3.951488 25.966924 10.725469l478.694598 478.694598c12.418964 12.418964 12.418964 32.740904 0 45.159868l-477.565601 477.565601c-7.338479 7.338479-17.499449 11.854465-28.224917 11.854465l0 0c-22.015436 0-40.079383-18.063947-40.079383-40.079383l0 0C234.266814 973.759647 238.7828 963.598677 246.121279 955.6957z`
  }, null)]), l(`symbol`, {
   id: `icon-zoomin`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M725.504 652.864c46.4-61.44 71.744-136.448 71.744-218.752C797.248 230.464 632.768 64 430.656 64S64 230.464 64 434.112C64 639.36 228.48 805.76 430.656 805.76c86.656 0 164.48-30.144 227.52-81.088L889.984 960 960 891.264l-234.496-238.4z m-294.848 67.456c-155.776 0-282.624-128.896-282.624-286.208s126.848-286.208 282.624-286.208 282.624 128.896 282.624 286.208-126.912 286.208-282.624 286.208z`
  }, null), l(`path`, {
   d: `M235.712 369.92h390.72v127.104H235.712z`
  }, null), l(`path`, {
   d: `M367.488 238.144h127.104v390.72H367.488z`
  }, null)]), l(`symbol`, {
   id: `icon-close`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M570.24 512l259.2 259.2-58.88 58.24L512 570.24l-261.12 261.12-58.24-58.24L453.76 512 194.56 252.8l58.24-58.24L512 453.76l261.12-261.12 58.24 58.24z`
  }, null)]), l(`symbol`, {
   id: `icon-zoomout`,
   viewBox: `0 0 1024 1024`
  }, [l(`path`, {
   d: `M725.504 652.864c46.4-61.44 71.744-136.448 71.744-218.752C797.248 230.464 632.768 64 430.656 64S64 230.464 64 434.112C64 639.36 228.48 805.76 430.656 805.76c86.656 0 164.48-30.144 227.52-81.088L889.984 960 960 891.264l-234.496-238.4z m-294.848 67.456c-155.776 0-282.624-128.896-282.624-286.208s126.848-286.208 282.624-286.208 282.624 128.896 282.624 286.208-126.912 286.208-282.624 286.208z`
  }, null), l(`path`, {
   d: `M235.712 369.92h390.72v127.104H235.712z`
  }, null)])])
 }),
 We = Oe ? window : global,
 Ge = Date.now();

function Ke(e) {
 let t = Date.now(),
  n = Math.max(0, 16 - (t - Ge)),
  r = setTimeout(e, n);
 return Ge = t + n, r
}

function qe(e) {
 return (We.requestAnimationFrame || Ke).call(We, e)
}

function Je(e) {
 (We.cancelAnimationFrame || We.clearTimeout).call(We, e)
}

function Ye(e, t) {
 let n = e.clientX - t.clientX,
  r = e.clientY - t.clientY;
 return Math.sqrt(n * n + r * r)
}

function Xe(e) {
 return typeof e == `function` || Object.prototype.toString.call(e) === `[object Object]` && !i(e)
}
var Ze = T({
  name: `VueEasyLightbox`,
  props: {
   imgs: {
    type: [Array, String],
    default: () => ``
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
   "on-error": e => !0,
   "on-prev": (e, t) => !0,
   "on-next": (e, t) => !0,
   "on-prev-click": (e, t) => !0,
   "on-next-click": (e, t) => !0,
   "on-index-change": (e, t) => !0,
   "on-rotate": e => !0
  },
  setup(e, t) {
   let {
    emit: n,
    slots: r
   } = t, {
    imgRef: i,
    imgState: a,
    setImgSize: o
   } = (() => {
    let e = s(),
     t = c({
      width: 0,
      height: 0,
      maxScale: 1
     });
    return {
     imgRef: e,
     imgState: t,
     setImgSize: () => {
      if (e.value) {
       let {
        width: n,
        height: r,
        naturalWidth: i
       } = e.value;
       t.maxScale = i / n, t.width = n, t.height = r
      }
     }
    }
   })(), d = s(e.index), p = s(``), m = c({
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
   }), h = c({
    loadError: !1,
    loading: !1,
    dragging: !1,
    gesturing: !1,
    wheeling: !1
   }), g = u((() => {
    return t = e.imgs, Fe(`Array`)(t) ? e.imgs.map((e => typeof e == `string` ? {
     src: e
    } : function(e) {
     return Ie(e) && Le(e.src)
    }(e) ? e : void 0)).filter(Re) : Le(e.imgs) ? [{
     src: e.imgs
    }] : [];
    var t
   })), _ = u((() => g.value[d.value])), v = u((() => g.value[d.value]?.src)), y = u((() => g.value[d.value]?.title)), b = u((() => g.value[d.value]?.alt)), C = u((() => ({
    cursor: h.loadError ? `default` : e.moveDisabled ? h.dragging ? `grabbing` : `grab` : `move`,
    top: `calc(50% + ${m.top}px)`,
    left: `calc(50% + ${m.left}px)`,
    transition: h.dragging || h.gesturing ? `none` : ``,
    transform: `translate(-50%, -50%) scale(${m.scale}) rotate(${m.rotateDeg}deg)`
   }))), w = () => {
    n(`hide`)
   }, T = () => {
    m.scale = 1, m.lastScale = 1, m.rotateDeg = 0, m.top = 0, m.left = 0, h.loadError = !1, h.dragging = !1, h.loading = !0
   }, E = (t, r) => {
    let i = d.value;
    T(), d.value = t, g.value[d.value] === g.value[t] && O((() => {
     h.loading = !1
    })), e.visible && i !== t && (r && r(i, t), n(`on-index-change`, i, t))
   }, D = () => {
    let t = d.value,
     r = e.loop ? (t + 1) % g.value.length : t + 1;
    !e.loop && r > g.value.length - 1 || E(r, ((e, t) => {
     n(`on-next`, e, t), n(`on-next-click`, e, t)
    }))
   }, k = () => {
    let t = d.value,
     r = t - 1;
    if (t === 0) {
     if (!e.loop) return;
     r = g.value.length - 1
    }
    E(r, ((e, t) => {
     n(`on-prev`, e, t), n(`on-prev-click`, e, t)
    }))
   }, A = e => {
    Math.abs(1 - e) < .05 ? e = 1 : Math.abs(a.maxScale - e) < .05 && (e = a.maxScale), m.lastScale = m.scale, m.scale = e
   }, j = () => {
    let t = m.scale + e.zoomScale;
    t < a.maxScale * e.maxZoom && A(t)
   }, M = () => {
    let t = m.scale - e.zoomScale;
    t > e.minZoom && A(t)
   }, N = () => {
    let e = m.rotateDeg % 360;
    n(`on-rotate`, Math.abs(e < 0 ? e + 360 : e))
   }, P = () => {
    m.rotateDeg -= 90, N()
   }, F = () => {
    m.rotateDeg += 90, N()
   }, I = () => {
    m.scale = 1, m.top = 0, m.left = 0
   }, L = function() {
    let t = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : 0;
    return !e.moveDisabled && t === 0
   }, {
    onMouseDown: z,
    onMouseMove: te,
    onMouseUp: V
   } = ((e, t, n) => {
    let r, i = !1;
    return {
     onMouseDown: n => {
      e.initX = e.lastX = n.clientX, e.initY = e.lastY = n.clientY, t.dragging = !0, i = !1, n.stopPropagation()
     },
     onMouseUp: e => {
      n(e.button) && Je(r), t.dragging = !1, i = !1
     },
     onMouseMove: a => {
      if (t.dragging) {
       if (n(a.button)) {
        if (i) return;
        i = !0, r = qe((() => {
         let {
          top: t,
          left: n,
          lastY: r,
          lastX: o
         } = e;
         e.top = t - r + a.clientY, e.left = n - o + a.clientX, e.lastX = a.clientX, e.lastY = a.clientY, i = !1
        }))
       } else e.lastX = a.clientX, e.lastY = a.clientY
      }
      a.stopPropagation()
     }
    }
   })(m, h, L), {
    onTouchStart: H,
    onTouchMove: U,
    onTouchEnd: W
   } = ((e, t, n, r, i) => {
    let a, o = !1;
    return {
     onTouchStart: e => {
      let {
       touches: r
      } = e;
      r.length > 1 && i() ? (n.gesturing = !0, t.touches = r) : (t.initX = t.lastX = r[0].clientX, t.initY = t.lastY = r[0].clientY, n.dragging = !0), e.stopPropagation()
     },
     onTouchMove: s => {
      if (o) return;
      let {
       touches: c
      } = s, {
       lastX: l,
       lastY: u,
       left: d,
       top: f,
       scale: p
      } = t;
      if (!n.gesturing && n.dragging) {
       if (!c[0]) return;
       let {
        clientX: e,
        clientY: n
       } = c[0];
       r() ? a = qe((() => {
        t.lastX = e, t.lastY = n, t.top = f - u + n, t.left = d - l + e, o = !1
       })) : (t.lastX = e, t.lastY = n)
      } else n.gesturing && t.touches.length > 1 && c.length > 1 && i() && (a = qe((() => {
       let n = (Ye(t.touches[0], t.touches[1]) - Ye(c[0], c[1])) / e.width;
       t.touches = c;
       let r = p - 1.3 * n;
       r > .5 && r < 1.5 * e.maxScale && (t.scale = r), o = !1
      })))
     },
     onTouchEnd: () => {
      Je(a), n.dragging = !1, n.gesturing = !1, o = !1
     }
    }
   })(a, m, h, L, (() => !e.pinchDisabled)), G = () => {
    e.dblclickDisabled || (m.scale === a.maxScale ? m.scale = m.lastScale : (m.lastScale = m.scale, m.scale = a.maxScale))
   }, K = t => {
    h.loadError || h.gesturing || h.loading || h.dragging || h.wheeling || !e.scrollDisabled || e.zoomDisabled || (h.wheeling = !0, setTimeout((() => {
     h.wheeling = !1
    }), 80), t.deltaY < 0 ? j() : M())
   }, q = t => {
    let n = t;
    e.visible && (!e.escDisabled && n.key === `Escape` && e.visible && w(), n.key === `ArrowLeft` && (e.rtl ? D() : k()), n.key === `ArrowRight` && (e.rtl ? k() : D()))
   }, J = () => {
    e.maskClosable && w()
   }, ne = () => {
    o()
   }, Y = () => {
    h.loading = !1
   }, re = e => {
    h.loading = !1, h.loadError = !0, n(`on-error`, e)
   }, ie = () => {
    e.visible && o()
   };
   x((() => e.index), (e => {
    e < 0 || e >= g.value.length || E(e)
   })), x((() => h.dragging), ((t, n) => {
    let r = !t && n;
    if (!L() && r) {
     let t = m.lastX - m.initX,
      n = m.lastY - m.initY,
      r = e.swipeTolerance;
     Math.abs(t) > Math.abs(n) && (t < -1 * r ? D() : t > r && k())
    }
   })), x((() => e.visible), (t => {
    if (t) {
     T();
     let t = g.value.length;
     if (t === 0) return d.value = 0, h.loading = !1, void O((() => h.loadError = !0));
     d.value = e.index >= t ? t - 1 : e.index < 0 ? 0 : e.index, e.scrollDisabled && X()
    } else e.scrollDisabled && ae()
   }));
   let X = () => {
     document && (p.value = document.body.style.overflowY, document.body.style.overflowY = `hidden`)
    },
    ae = () => {
     document && (document.body.style.overflowY = p.value)
    };
   ee((() => {
    je(document, `keydown`, q), je(window, `resize`, ie)
   })), S((() => {
    Me(document, `keydown`, q), Me(window, `resize`, ie), e.scrollDisabled && ae()
   }));
   let Z = () => h.loading ? r.loading ? r.loading({
     key: `loading`
    }) : l(Be, {
     key: `img-loading`
    }, null) : h.loadError ? r.onerror ? r.onerror({
     key: `onerror`
    }) : l(Ve, {
     key: `img-on-error`
    }, null) : l(`div`, {
     class: `${Q}-img-wrapper`,
     style: C.value,
     key: `img-wrapper`
    }, [l(`img`, {
     alt: b.value,
     ref: i,
     draggable: `false`,
     class: `${Q}-img`,
     src: v.value,
     onMousedown: z,
     onMouseup: V,
     onMousemove: te,
     onTouchstart: H,
     onTouchmove: U,
     onTouchend: W,
     onLoad: ne,
     onDblclick: G,
     onDragstart: e => {
      e.preventDefault()
     }
    }, null)]),
    oe = () => {
     if (r[`prev-btn`]) return r[`prev-btn`]({
      prev: k
     });
     if (g.value.length <= 1) return;
     let t = !e.loop && d.value <= 0;
     return l(`div`, {
      role: `button`,
      "aria-label": `previous image button`,
      class: `btn__prev ` + (t ? `disable` : ``),
      onClick: k
     }, [e.rtl ? l($, {
      type: `next`
     }, null) : l($, {
      type: `prev`
     }, null)])
    },
    se = () => {
     if (r[`next-btn`]) return r[`next-btn`]({
      next: D
     });
     if (g.value.length <= 1) return;
     let t = !e.loop && d.value >= g.value.length - 1;
     return l(`div`, {
      role: `button`,
      "aria-label": `next image button`,
      class: `btn__next ` + (t ? `disable` : ``),
      onClick: D
     }, [e.rtl ? l($, {
      type: `prev`
     }, null) : l($, {
      type: `next`
     }, null)])
    },
    ce = () => {
     if (!(e.titleDisabled || h.loading || h.loadError)) return r.title ? r.title({
      currentImg: _.value
     }) : y.value ? l(He, null, {
      default: () => [y.value]
     }) : void 0
    },
    le = () => {
     let t;
     if (e.visible) return l(`div`, {
      onTouchmove: Ne,
      class: [`${Q}-modal`, e.rtl ? `is-rtl` : ``],
      onClick: R(J, [`self`]),
      onWheel: K
     }, [l(Ue, null, null), l(B, {
      name: `${Q}-fade`,
      mode: `out-in`
     }, Xe(t = Z()) ? t : {
      default: () => [t]
     }), l(`img`, {
      style: `display:none;`,
      src: v.value,
      onError: re,
      onLoad: Y
     }, null), l(`div`, {
      class: `${Q}-btns-wrapper`
     }, [oe(), se(), ce(), r[`close-btn`] ? r[`close-btn`]({
      close: w
     }) : l(`div`, {
      role: `button`,
      "aria-label": `close image preview button`,
      class: `btn__close`,
      onClick: w
     }, [l($, {
      type: `close`
     }, null)]), r.toolbar ? r.toolbar({
      toolbarMethods: {
       zoomIn: j,
       zoomOut: M,
       rotate: P,
       rotateLeft: P,
       rotateRight: F,
       resize: I
      },
      zoomIn: j,
      zoomOut: M,
      rotate: P,
      rotateLeft: P,
      rotateRight: F,
      resize: I
     }) : l(ze, {
      zoomIn: j,
      zoomOut: M,
      resize: I,
      rotateLeft: P,
      rotateRight: F,
      rotateDisabled: e.rotateDisabled,
      zoomDisabled: e.zoomDisabled
     }, null)])])
    };
   return () => {
    let t;
    if (e.teleport) {
     let t;
     return l(f, {
      to: e.teleport
     }, {
      default: () => [l(B, {
       name: `${Q}-fade`
      }, Xe(t = le()) ? t : {
       default: () => [t]
      })]
     })
    }
    return l(B, {
     name: `${Q}-fade`
    }, Xe(t = le()) ? t : {
     default: () => [t]
    })
   }
  }
 }),
 Qe = function() {
  let {
   imgs: e = ``,
   initIndex: t = 0
  } = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : {
   imgs: ``
  }, n = s(e), r = s(t), i = s(!1), a = function() {
   let e = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : r.value;
   r.value = e
  };
  return {
   imgsRef: n,
   indexRef: r,
   visibleRef: i,
   show: function() {
    let e = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : r.value;
    typeof e == `number` ? a(e) : A(e) && typeof e.value == `number` ? a(e.value) : e instanceof Event && a(r.value), i.value = !0
   },
   onHide: () => {
    i.value = !1
   },
   changeIndex: a
  }
 },
 $e = Object.assign(Ze, {
  install: e => {
   e.component(Ze.name, Ze)
  }
 });

function et(e = []) {
 let {
  show: t,
  onHide: n,
  visibleRef: r,
  indexRef: i
 } = Qe({
  imgs: [],
  initIndex: 0
 }), o = a([]), s = u(() => o.value.map(e => e.src)), c = u(() => [...s.value, ...m(e)]);

 function l(e) {
  o.value = e.filter(e => e).flatMap(e => [...e.querySelectorAll(`picture.markdown-image`)]).map(e => {
   let t = e.parentElement?.tagName === `A` ? e.parentElement : null;
   return {
    picture: e,
    src: t ? t.href : e.querySelector(`img`)?.src
   }
  }).filter(e => e.src)
 }

 function d(e) {
  let n = e.target.closest(`picture.markdown-image`),
   r = n ? o.value.findIndex(e => e.picture === n) : -1;
  r !== -1 && (e.preventDefault(), t(r))
 }

 function f(e) {
  t(s.value.length + e)
 }
 return {
  images: c,
  visibleRef: r,
  indexRef: i,
  onHide: n,
  indexContentImages: l,
  openFromContent: d,
  showMedia: f
 }
}
var tt = {
  class: `header`
 },
 nt = {
  class: `title`,
  itemprop: `headline`
 },
 rt = {
  class: `subtitle`
 },
 it = {
  key: 0,
  class: `tag-trending`
 },
 at = {
  class: `type`
 },
 ot = {
  class: `tag-time`
 },
 st = [`content`],
 ct = {
  class: `author`,
  itemprop: `author`,
  itemscope: ``,
  itemtype: `https://schema.org/Person`
 },
 lt = [`content`],
 ut = {
  class: `actions`
 },
 dt = [`href`],
 ft = {
  key: 0,
  class: `copied`
 },
 pt = {
  class: `cover`
 },
 mt = [`srcset`, `media`],
 ht = [`src`, `alt`],
 gt = [`content`],
 _t = [`innerHTML`],
 vt = {
  key: 0,
  class: `review-summary-container`,
  itemscope: ``,
  itemtype: `https://schema.org/Review`
 },
 yt = {
  key: 0,
  itemprop: `reviewRating`,
  itemscope: ``,
  itemtype: `https://schema.org/Rating`
 },
 bt = [`content`],
 xt = {
  itemprop: `itemReviewed`,
  itemscope: ``,
  itemtype: `https://schema.org/VideoGame`
 },
 St = [`content`],
 Ct = {
  class: `review-summary`
 },
 wt = [`innerHTML`],
 Tt = {
  key: 0,
  class: `pros-cons`,
  itemprop: `positiveNotes`,
  itemscope: ``,
  itemtype: `https://schema.org/ItemList`
 },
 Et = [`content`],
 Dt = {
  itemprop: `name`
 },
 Ot = {
  key: 1,
  class: `pros-cons`,
  itemprop: `negativeNotes`,
  itemscope: ``,
  itemtype: `https://schema.org/ItemList`
 },
 kt = [`content`],
 At = {
  itemprop: `name`
 },
 jt = {
  key: 1,
  class: `visuals`
 },
 Mt = {
  key: 1,
  class: `screenshots`
 },
 Nt = [`onClick`],
 Pt = [`srcset`, `media`],
 Ft = [`src`, `alt`],
 It = {
  class: `interactions`
 },
 Lt = {
  class: `text`
 },
 Rt = [`href`],
 zt = {
  key: 1,
  class: `tags-container`
 },
 Bt = {
  key: 0,
  class: `panel-store panel-store-article`
 },
 Vt = {
  __name: `ArticleContent`,
  props: [`content`, `product`, `reactions`, `discordChannelUrl`],
  setup(r) {
   let {
    content: i,
    product: a,
    reactions: c,
    discordChannelUrl: f
   } = p(r), {
    dayjs: m,
    format: v
   } = e(), {
    buildMediaUrl: S,
    buildUrlWithUtm: T,
    buildCategoryRoute: O
   } = J(), {
    Medias: A,
    MediasType: j,
    getMediaSrcset: N,
    getMediaOriginalSize: P
   } = G(), {
    t: F
   } = K(), {
    images: I,
    visibleRef: L,
    indexRef: z,
    onHide: B,
    indexContentImages: te,
    openFromContent: V,
    showMedia: H
   } = et(u(() => i.value.screenshot_filenames.map(e => S(i.value.id, i.value.seo_name, e, A.IMAGE, `original`)))), U = s(), W = s(), q = s(!1), ne = (e, {
    selector: t,
    scriptId: n,
    scriptSrc: r
   }) => {
    let i = document.getElementById(n);
    if (i && i.remove(), e.querySelector(t)) {
     let e = document.createElement(`script`);
     e.src = r, e.id = n, document.head.appendChild(e)
    }
   }, Y = e => {
    window.twttr?.widgets?.load ? window.twttr.widgets.load(e) : (ne(e, {
     selector: `.embed-container.twitter`,
     scriptId: `twitter-script`,
     scriptSrc: `https://platform.twitter.com/widgets.js`
    }), ne(e, {
     selector: `.embed-container.x`,
     scriptId: `x-script`,
     scriptSrc: `https://platform.x.com/widgets.js`
    }))
   }, re = e => {
    ne(e, {
     selector: `.embed-container.reddit`,
     scriptId: `reddit-script`,
     scriptSrc: `https://embed.reddit.com/widgets.js`
    })
   };
   x(U, e => {
    Y(e), re(e)
   }), x([U, W, () => i.value.html_content, () => i.value.review?.html_summary], () => {
    te([U.value, W.value])
   }, {
    flush: `post`
   });
   let X = null,
    ae = window.innerWidth,
    Z = () => {
     clearTimeout(X), X = setTimeout(() => {
      let e = window.innerWidth;
      Math.abs(e - ae) > 50 && U.value && (ae = e, Y(U.value))
     }, 300)
    };
   ee(() => {
    window.addEventListener(`resize`, Z), window.addEventListener(`orientationchange`, Z)
   }), y(() => {
    window.removeEventListener(`resize`, Z), window.removeEventListener(`orientationchange`, Z), clearTimeout(X)
   });

   function oe() {
    let e = i.value.title,
     t = T(window.location.href, {
      medium: `share`,
      campaign: `article`
     });
    if (navigator.canShare) navigator.share({
     title: e,
     url: t
    });
    else {
     if (window.isUAG && !window.isIOS) return;
     navigator.clipboard.writeText(t), q.value = !0, setTimeout(() => {
      q.value = !1
     }, 3e3)
    }
   }
   return (e, r) => {
    let s = me,
     u = ie,
     f = Ee;
    return w(), o(C, null, [d(`article`, {
     class: D([`article-details`, {
      "game-review": h(i).review
     }]),
     itemscope: ``,
     itemtype: `https://schema.org/NewsArticle`
    }, [d(`div`, tt, [d(`h1`, nt, E(h(i).title), 1), d(`div`, rt, [h(i).is_breaking_news ? (w(), o(`div`, it, [r[3] ||= d(`div`, {
     class: `icon-fire icon-xs`
    }, null, -1), d(`span`, at, E(h(F)(`_NEWS_TRENDING_`)), 1)])) : M(``, !0), d(`div`, ot, [d(`span`, {
     itemprop: `datePublished`,
     content: h(m)(h(i).published_at * 1e3).toISOString()
    }, E(h(v)(h(i).published_at, `LLL`)) + `, `, 9, st), d(`span`, ct, [d(`meta`, {
     itemprop: `name`,
     content: h(i).author_name
    }, null, 8, lt), _(` ` + E(h(F)(`_NEWSARTICLE_WRITTEN_BY_`)), 1)]), r[4] ||= _(), d(`span`, null, E(h(i).author_name), 1)]), d(`div`, ut, [h(i).ufo_url ? (w(), o(`a`, {
     key: 0,
     href: h(i).ufo_url,
     target: `_blank`,
     class: `icon-edit icon-s`
    }, null, 8, dt)) : M(``, !0), d(`div`, {
     onClick: r[0] ||= R(e => oe(), [`prevent`, `stop`]),
     class: `icon-share icon-s`
    })])]), h(q) ? (w(), o(`div`, ft, E(h(F)(`_NEWS_COPY_URL_SUCCESS_`)), 1)) : M(``, !0), d(`picture`, pt, [(w(!0), o(C, null, b(h(N)(h(A).COVER, h(j).ARTICLE), e => (w(), o(`source`, {
     srcset: h(S)(h(i).id, h(i).seo_name, h(i).cover_filename, h(A).COVER, e.size),
     media: `(max-width: ${e.maxWidth}px)`
    }, null, 8, mt))), 256)), d(`img`, {
     itemprop: `image`,
     src: h(S)(h(i).id, h(i).seo_name, h(i).cover_filename, h(A).COVER, h(P)(h(A).COVER, h(j).ARTICLE)),
     alt: h(i).title,
     fetchpriority: `high`
    }, null, 8, ht)])]), d(`meta`, {
     itemprop: `description`,
     content: h(i).text_preview
    }, null, 8, gt), d(`div`, {
     class: `description markdown-content readable`,
     innerHTML: h(i).html_content,
     ref_key: `contentNode`,
     ref: U,
     itemprop: `articleBody`,
     onClick: r[1] ||= (...e) => h(V) && h(V)(...e)
    }, null, 8, _t), h(i).review ? (w(), o(`div`, vt, [h(i).review.rating === null ? M(``, !0) : (w(), o(`div`, yt, [d(`meta`, {
     itemprop: `ratingValue`,
     content: h(i).review.rating
    }, null, 8, bt), r[5] ||= d(`meta`, {
     itemprop: `bestRating`,
     content: `10`
    }, null, -1), r[6] ||= d(`meta`, {
     itemprop: `worstRating`,
     content: `0`
    }, null, -1)])), r[8] ||= d(`div`, {
     itemprop: `author`,
     itemscope: ``,
     itemtype: `https://schema.org/Organization`
    }, [d(`meta`, {
     itemprop: `name`,
     content: `Instant Gaming News`
    })], -1), d(`div`, xt, [d(`meta`, {
     itemprop: `name`,
     content: h(a)?.name ?? h(i).title
    }, null, 8, St)]), l(t, {
     rating: h(i).review.rating
    }, null, 8, [`rating`]), r[9] ||= d(`hr`, null, null, -1), d(`div`, Ct, [d(`div`, {
     class: `readable`,
     itemprop: `reviewBody`,
     innerHTML: h(i).review.html_summary,
     ref_key: `reviewNode`,
     ref: W,
     onClick: r[2] ||= (...e) => h(V) && h(V)(...e)
    }, null, 8, wt), r[7] ||= d(`hr`, null, null, -1), h(i).review.pros && h(i).review.pros.length ? (w(), o(`ul`, Tt, [(w(!0), o(C, null, b(h(i).review.pros, (e, t) => (w(), o(`li`, {
     key: `pro-${t}`,
     class: `pros`,
     itemprop: `itemListElement`,
     itemscope: ``,
     itemtype: `https://schema.org/ListItem`
    }, [d(`meta`, {
     itemprop: `position`,
     content: t + 1
    }, null, 8, Et), d(`span`, Dt, E(e), 1)]))), 128))])) : M(``, !0), h(i).review.cons && h(i).review.cons.length ? (w(), o(`ul`, Ot, [(w(!0), o(C, null, b(h(i).review.cons, (e, t) => (w(), o(`li`, {
     key: `con-${t}`,
     class: `cons`,
     itemprop: `itemListElement`,
     itemscope: ``,
     itemtype: `https://schema.org/ListItem`
    }, [d(`meta`, {
     itemprop: `position`,
     content: t + 1
    }, null, 8, kt), d(`span`, At, E(e), 1)]))), 128))])) : M(``, !0)])])) : M(``, !0), h(i).videos_filenames.length > 0 || h(i).screenshot_filenames.length > 0 ? (w(), o(`div`, jt, [d(`h2`, null, E(h(F)(`_NEWSARTICLE_MEDIA_LABEL_`)), 1), h(i).videos_filenames.length > 0 ? (w(), o(`div`, {
     key: 0,
     class: D([`videos`, {
      "dual-item": h(i).screenshot_filenames.length > 0
     }])
    }, [(w(!0), o(C, null, b(h(i).videos_filenames, e => (w(), g(n, {
     filename: e
    }, null, 8, [`filename`]))), 256))], 2)) : M(``, !0), h(i).screenshot_filenames.length > 0 ? (w(), o(`div`, Mt, [(w(!0), o(C, null, b(h(i).screenshot_filenames, (e, t) => (w(), o(`picture`, {
     key: t,
     onClick: e => h(H)(t)
    }, [(w(!0), o(C, null, b(h(N)(h(A).IMAGE, h(j).SCREENSHOT), t => (w(), o(`source`, {
     srcset: h(S)(h(i).id, h(i).seo_name, e, h(A).IMAGE, t.size),
     media: `(max-width: ${t.maxWidth}px)`
    }, null, 8, Pt))), 256)), d(`img`, {
     itemprop: `image`,
     src: h(S)(h(i).id, h(i).seo_name, e, h(A).IMAGE, h(P)(h(A).IMAGE, h(j).SCREENSHOT)),
     alt: `Screenshot ${t+1}`
    }, null, 8, Ft)], 8, Nt))), 128))])) : M(``, !0)])) : M(``, !0), l(h($e), {
     visible: h(L),
     imgs: h(I),
     index: h(z),
     teleport: `body`,
     onHide: h(B)
    }, null, 8, [`visible`, `imgs`, `index`, `onHide`]), d(`div`, It, [l(s, {
     "article-id": h(i).id,
     "count-by-reaction": h(c).count_by_reaction,
     "user-reaction": h(c).user_reaction
    }, null, 8, [`article-id`, `count-by-reaction`, `user-reaction`]), h(i).sources ? (w(), o(`span`, {
     key: 0,
     class: D([`sources`, {
      "dual-info": h(i).categories.length > 0
     }])
    }, [d(`span`, Lt, E(h(F)(`_NEWSARTICLE_SOURCE_LABEL_`)), 1), d(`a`, {
     class: `source-link`,
     href: h(i).sources,
     target: `_blank`,
     rel: `nofollow`
    }, E(h(i).source_domain), 9, Rt)], 2)) : M(``, !0), h(i).categories.length > 0 ? (w(), o(`span`, zt, [(w(!0), o(C, null, b(h(i).categories, e => (w(), g(u, {
     to: h(O)(e.slug),
     class: `tag button button-secondary`
    }, {
     default: k(() => [_(E(e.label), 1)]),
     _: 2
    }, 1032, [`to`]))), 256))])) : M(``, !0)])], 2), h(a) ? (w(), o(`aside`, Bt, [l(f, {
     product: h(a)
    }, null, 8, [`product`])])) : M(``, !0)], 64)
   }
  }
 },
 Ht = {
  class: `swipe`
 },
 Ut = {
  class: `texts`
 },
 Wt = {
  class: `guide`
 },
 Gt = {
  class: `title`
 },
 Kt = {
  key: 1,
  class: `swiper-separator`
 },
 qt = {
  class: `texts`
 },
 Jt = {
  class: `guide`
 },
 Yt = {
  class: `title`
 },
 Xt = {
  __name: `ArticleNavigation`,
  props: [`content`],
  setup(e) {
   let {
    t
   } = K(), {
    buildArticleRoute: n
   } = J(), {
    content: r
   } = p(e), {
    previous: i,
    next: a
   } = r.value;
   return (e, r) => {
    let s = ie;
    return w(), o(`aside`, Ht, [d(`nav`, {
     class: D([`swipers`, {
      "no-previous": h(a) !== null
     }])
    }, [h(i) === null ? M(``, !0) : (w(), g(s, {
     key: 0,
     to: h(n)(h(i)),
     rel: `prev`,
     "aria-label": `${h(t)(`_NEWSARTICLE_PREVIOUS_`)} : ${h(i).title}`,
     class: `news-previous`
    }, {
     default: k(() => [r[0] ||= d(`div`, {
      class: `button button-m button-back button-round button-secondary`
     }, [d(`div`, {
      class: `icon-arrow icon-xxs`
     })], -1), d(`div`, Ut, [d(`div`, Wt, E(h(t)(`_NEWSARTICLE_PREVIOUS_`)), 1), d(`div`, Gt, E(h(i).title), 1)])]),
     _: 1
    }, 8, [`to`, `aria-label`])), h(a) !== null && h(i) !== null ? (w(), o(`hr`, Kt)) : M(``, !0), h(a) === null ? M(``, !0) : (w(), g(s, {
     key: 2,
     to: h(n)(h(a)),
     rel: `next`,
     "aria-label": `${h(t)(`_NEWSARTICLE_NEXT_`)} : ${h(a).title}`,
     class: `news-next`
    }, {
     default: k(() => [r[1] ||= d(`div`, {
      class: `button button-m button-round button-secondary`
     }, [d(`div`, {
      class: `icon-arrow icon-xxs`
     })], -1), d(`div`, qt, [d(`div`, Jt, E(h(t)(`_NEWSARTICLE_NEXT_`)), 1), d(`div`, Yt, E(h(a).title), 1)])]),
     _: 1
    }, 8, [`to`, `aria-label`]))], 2)])
   }
  }
 },
 Zt = {
  key: 0,
  class: `write-box-container`
 },
 Qt = {
  class: `avatar`
 },
 $t = [`placeholder`],
 en = {
  key: 0,
  class: `icon-loading icon-s`
 },
 tn = {
  key: 0
 },
 nn = 1e3,
 rn = {
  __name: `ArticleCommentWriteBox`,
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
  emits: [`save-comment`, `cancel-edit`],
  setup(e, {
   expose: t,
   emit: n
  }) {
   let {
    user: r,
    isUserLogged: i
   } = Y(), {
    decodeHtml: a
   } = oe(), {
    t: c
   } = K(), {
    isShowingByDefault: f,
    originalText: m,
    currentCommentId: g,
    parentCommentId: _,
    repliedCommentId: v,
    repliedUserId: y,
    repliedUserNickname: b
   } = p(e), x = s(null), S = s(null), C = s(!1), T = s(!1), k = n, N = u(() => i.value ? r.value.avatar_url : null), F = u(() => b.value ? a(`${c(`_NEWSARTICLE_COMMENT_REPLY_TO_PLACEHOLDER_`)} ${b.value}`) : c(`_NEWSARTICLE_COMMENT_INPUT_PLACEHOLDER_`)), L = u(() => S.value === null ? 0 : S.value.length);

   function z() {
    if (!i.value || T.value || S.value === null || S.value === `` || m.value !== null && m.value.replace(/<br\s*[\/]?>/gi, ``) === S.value) return !1;
    T.value = !0, k(`save-comment`, {
     content: S.value,
     current_comment_id: g.value,
     parent_comment_id: _.value,
     replied_comment_id: v.value,
     replied_user_id: y.value,
     onComplete: B
    })
   }

   function B(e) {
    T.value = !1, e && H()
   }

   function V() {
    q(), C.value = !0, O(() => {
     W(), x.value?.focus()
    })
   }

   function H() {
    f.value || (C.value = !1, k(`cancel-edit`, !0)), q(), G()
   }

   function U(e) {
    e.key === `Enter` && !e.shiftKey && (e.preventDefault(), z())
   }

   function W() {
    x.value !== null && (G(), x.value.style.height = `${x.value.scrollHeight}px`)
   }

   function G() {
    x.value !== null && (x.value.style.height = `auto`)
   }

   function q() {
    m.value === null ? S.value = null : S.value = m.value.replace(/<br\s*[\/]?>/gi, ``)
   }
   return ee(() => {
    q(), f.value && (C.value = f.value)
   }), te(() => {
    W()
   }), t({
    show: V
   }), (e, t) => {
    let n = ae;
    return h(C) ? (w(), o(`div`, Zt, [d(`div`, {
     class: D([`write`, {
      "reply-box": h(v)
     }])
    }, [d(`div`, Qt, [l(n, {
     url: h(N)
    }, null, 8, [`url`])]), j(d(`textarea`, {
     id: `write-box-textarea`,
     ref_key: `textAreaRef`,
     ref: x,
     "onUpdate:modelValue": t[0] ||= e => A(S) ? S.value = e : null,
     onKeydown: I(U, [`enter`]),
     onInput: W,
     placeholder: h(F),
     maxlength: nn
    }, null, 40, $t), [
     [P, h(S)]
    ]), h(T) ? (w(), o(`div`, en)) : (w(), o(`div`, {
     key: 1,
     onClick: t[1] ||= R(e => z(), [`prevent`]),
     class: D([`icon-send icon-m`, {
      "edit-submit": !h(f) && h(g) !== null
     }])
    }, null, 2)), h(f) ? M(``, !0) : (w(), o(`div`, {
     key: 2,
     onClick: t[2] ||= R(e => H(), [`prevent`]),
     class: `icon-close icon-xs`
    }))], 2), d(`div`, {
     class: D([`character-count-container`, {
      "minus-width": h(v) || h(m) !== null
     }])
    }, [h(L) === 0 ? M(``, !0) : (w(), o(`span`, tn, E(`${h(L)}/${nn}`), 1))], 2)])) : M(``, !0)
   }
  }
 },
 an = {
  class: `votes`
 },
 on = {
  class: `positive`
 },
 sn = {
  class: `negative`
 },
 cn = {
  __name: `ArticleCommentVotes`,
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
  setup(e) {
   let {
    isUserLogged: t
   } = Y(), {
    t: n
   } = K(), {
    login: r
   } = X(), {
    send: i
   } = ce(), {
    articleId: a,
    commentId: l,
    voteCount: u,
    userChoosenVote: f,
    isVoteActivated: m
   } = p(e), g = c({
    ...u.value
   }), _ = s(f.value), v = m.value;
   async function y(e = !1) {
    if (!t.value) return r(), !1;
    if (!v) return !1;
    v = !1;
    let o = e ? `upvote` : `downvote`;
    try {
     let e = await i(`articles/${a.value}/comments/${l.value}/votes`, {
      method: `POST`,
      body: {
       vote: _.value === o ? null : o
      }
     });
     e.ok ? _.value === o ? (g[o]--, _.value = null) : (_.value !== null && g[_.value]--, g[o]++, _.value = o) : alert(e._data.content.error.message)
    } catch {
     alert(n(`_NEWS_INTERNAL_ERROR_`))
    } finally {
     v = !0
    }
   }
   return (e, t) => (w(), o(`div`, an, [d(`a`, {
    href: `#`,
    class: D([`vote`, `button`, `button-m`, `button-secondary`, `ig-product-review-vote-up`, {
     voted: h(_) === `upvote`,
     activated: h(m)
    }]),
    onClick: t[0] ||= R(e => y(!0), [`prevent`])
   }, [t[2] ||= d(`div`, {
    class: `icon-like icon-xs`
   }, null, -1), d(`span`, on, E(h(g).upvote), 1)], 2), d(`a`, {
    href: `#`,
    class: D([`vote`, `button`, `button-m`, `button-secondary`, `ig-product-review-vote-down`, {
     voted: h(_) === `downvote`,
     activated: h(m)
    }]),
    onClick: t[1] ||= R(e => y(!1), [`prevent`])
   }, [t[3] ||= d(`div`, {
    class: `icon-dislike icon-xs`
   }, null, -1), d(`span`, sn, E(h(g).downvote), 1)], 2)]))
  }
 },
 ln = {
  class: `modal-title`
 },
 un = {
  class: `checkbox readable`
 },
 dn = {
  class: `modal-actions`
 },
 fn = {
  __name: `ArticleCommentModerateModal`,
  setup(e, {
   expose: t
  }) {
   let {
    t: n
   } = K(), r = s(), i = s(!1), a = s(null);

   function o() {
    return i.value = !1, r.value.open(), new Promise(function(e) {
     a.value = e
    })
   }

   function c(e) {
    if (a.value === null) return;
    let t = a.value;
    a.value = null, t({
     isConfirmed: e,
     addGuidelinesLink: e && i.value
    })
   }

   function l() {
    c(!1), r.value.close()
   }

   function u() {
    c(!0), r.value.close()
   }
   return t({
    open: o
   }), (e, t) => {
    let a = Z;
    return w(), g(a, {
     ref_key: `modalRef`,
     ref: r,
     onClose: t[1] ||= e => c(!1)
    }, {
     default: k(() => [t[3] ||= d(`div`, {
      class: `icon-delete icon-xxl`
     }, null, -1), d(`h2`, ln, E(h(n)(`_NEWSARTICLE_COMMENT_REMOVE_CONFIRM_`)), 1), d(`label`, un, [j(d(`input`, {
      "onUpdate:modelValue": t[0] ||= e => A(i) ? i.value = e : null,
      type: `checkbox`
     }, null, 512), [
      [L, h(i)]
     ]), t[2] ||= d(`span`, {
      class: `checkmark`
     }, null, -1), _(` ` + E(h(n)(`_NEWSARTICLE_COMMENT_MODERATE_MODAL_GUIDELINES_OPTION_`)), 1)]), d(`div`, dn, [d(`button`, {
      class: `button button-secondary`,
      onClick: l
     }, E(h(n)(`_NEWSARTICLE_COMMENT_MODERATE_MODAL_CANCEL_BUTTON_`)), 1), d(`button`, {
      class: `button`,
      onClick: u
     }, E(h(n)(`_NEWSARTICLE_COMMENT_REMOVE_ACTION_`)), 1)])]),
     _: 1
    }, 512)
   }
  }
 };

function pn() {
 let {
  getNewsDomain: e,
  getInstantGamingDomain: t
 } = V(), {
  cropUrl: n
 } = J(), r = /(\b(https?|ftp):\/\/[-A-Z0-9+&@#\/%?=~_|!:,.;]*[-A-Z0-9+&@#\/%=~_|])/gim, i = `__BR__`;

 function a(e) {
  return e ? (e = e.replace(/<br\s*\/?>\s*\n/gi, `<br>`).replace(/<br\s*\/?>/gi, i), e = s(e).replaceAll(i, `<br>`).replace(/\r?\n/g, `<br>`), e.replace(r, e => o(e) ? `<a href="${e}" rel="noopener noreferrer" class="comment-link internal">${n(e)}</a>` : `<a href="${e}" target="_blank" rel="noopener noreferrer nofollow" class="comment-link external" data-external-link="${e}">${n(e)}</a>`)) : ``
 }

 function o(n) {
  let r;
  try {
   r = new URL(n).hostname
  } catch {
   return !1
  }
  let i = new URL(e()).hostname,
   a = new URL(t()).hostname;
  return r === i || r === a || r.endsWith(`.instant-gaming.com`)
 }

 function s(e) {
  return e.replace(/&/g, `&amp;`).replace(/</g, `&lt;`).replace(/>/g, `&gt;`).replace(/"/g, `&quot;`).replace(/'/g, `&#039;`)
 }
 return {
  linkify: a
 }
}
var mn = [`id`],
 hn = {
  class: `profile`
 },
 gn = [`href`],
 _n = {
  key: 1,
  class: `avatar`
 },
 vn = {
  class: `text`
 },
 yn = {
  key: 0,
  class: `nickname`
 },
 bn = {
  key: 1,
  class: `nickname`
 },
 xn = [`innerHTML`],
 Sn = {
  key: 0,
  class: `badge badge-staff`
 },
 Cn = {
  class: `tag-time`
 },
 wn = {
  class: `infos`
 },
 Tn = [`href`, `innerHTML`],
 En = [`innerHTML`],
 Dn = {
  key: 0,
  class: `see-more`
 },
 On = {
  class: `actions`
 },
 kn = {
  class: `delete-text`
 },
 An = {
  key: 0,
  class: `action-dot`
 },
 jn = {
  class: `tooltip`
 },
 Mn = 300,
 Nn = {
  __name: `ArticleCommentEntity`,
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
  emits: [`custom-event`],
  setup(t, {
   emit: n
  }) {
   let {
    user: r,
    isUserLogged: i,
    isUserAllowedToComment: a
   } = Y(), {
    getTimeAgoWithCustomDateMarkers: c
   } = e(), {
    t: f
   } = K(), {
    Permissions: m,
    hasPermission: v
   } = ne(), {
    send: y
   } = ce(), {
    linkify: b
   } = pn(), x = q(), {
    comment: T,
    articleId: A,
    emitOptions: N
   } = p(t), P = n, I = u(() => T.value.parent_comment_id === null), L = s(!1), z = s(null), B = s(null), te = s(), V = s(), H = s(), U = s(!1), W = u(() => T.value.is_removed), G = u(() => T.value.is_author_removed), J = u(() => T.value.user?.user_id === r.value?.user_id), re = u(() => r.value?.feedback), X = u(() => {
    let e = new Date(T.value.created_at * 1e3),
     t = new Date,
     n = new Date;
    return n.setDate(t.getDate() - 1), a.value && J.value && !W.value && e.getTime() > n.getTime() && e.getTime() < t.getTime()
   }), Z = u(() => i.value && !J.value), oe = u(() => a.value), se = u(() => i.value && v(m.NEWS_DISABLE_COMMENTS)), le = u(() => i.value && J.value), ue = u(() => !W.value && (se.value || le.value)), de = u(() => z.value === null ? null : z.value.offsetHeight), fe = u(() => de.value !== null && de.value > Mn), pe = u(() => se.value ? `${f(`_NEWSARTICLE_COMMENT_DISABLE_ACTION_`)} (admin)` : f(`_NEWSARTICLE_COMMENT_REMOVE_ACTION_`)), me = u(() => T.value.is_moderator_removed ? f(`_NEWSARTICLE_COMMENT_DELETED_BY_MODERATOR_`) : W.value ? f(`_NEWSARTICLE_COMMENT_DELETED_`) : b(T.value.content)), he = u(() => {
    let e = c(T.value.created_at);
    return T.value.created_at !== T.value.updated_at && (e += ` ${f(`_NEWSARTICLE_COMMENT_EDITED_`)}`), e
   });

   function ge() {
    if (!X.value) return !1;
    L.value = !0, Te()
   }

   function _e() {
    L.value = !1
   }

   function ve() {
    U.value = !U.value
   }

   function ye() {
    return se.value ? H.value.open() : Promise.resolve({
     isConfirmed: confirm(f(`_NEWSARTICLE_COMMENT_REMOVE_CONFIRM_`)),
     addGuidelinesLink: !1
    })
   }
   async function be() {
    if (!ue.value) return !1;
    let {
     isConfirmed: e,
     addGuidelinesLink: t
    } = await ye();
    if (!e) return !1;
    (await y(`articles/${A.value}/comments/${T.value.id}`, {
     method: `DELETE`,
     body: {
      isAdminDisable: se.value,
      addGuidelinesLink: t
     }
    })).ok && P(`custom-event`, {
     type: N.value.REMOVE,
     id: T.value.id,
     is_parent: I.value,
     is_admin_disable: se.value,
     has_guidelines_link: t
    })
   }
   async function xe() {
    if (!confirm(f(`_NEWSARTICLE_COMMENT_REPORT_`))) return !1;
    await y(`articles/${A.value}/comments/${T.value.id}/report`, {
     method: `PATCH`
    }), P(`custom-event`, {
     type: N.value.REPORT,
     id: T.value.id,
     is_parent: I.value
    })
   }

   function Se(e) {
    P(`custom-event`, {
     type: N.value.HIGHLIGHT,
     id: e,
     is_parent: I.value
    })
   }

   function Ce(e) {
    P(`custom-event`, {
     type: N.value.SAVE,
     ...e
    })
   }

   function we() {
    O(() => {
     te.value.show()
    })
   }

   function Te() {
    O(() => {
     V.value.show()
    })
   }

   function Ee(e) {
    let t = e.target.closest(`a.external`);
    if (!t) return;
    e.preventDefault();
    let n = t.dataset.externalLink;
    n && P(`custom-event`, {
     type: N.value.OPEN_EXTERNAL_LINK_MODAL,
     url: n
    })
   }
   return ee(() => {
    fe.value && (U.value = !0), B.value && B.value.addEventListener(`click`, Ee)
   }), S(() => {
    B.value && B.value.removeEventListener(`click`, Ee)
   }), (e, t) => {
    let n = rn,
     r = ae,
     i = cn,
     a = fn,
     s = ie;
    return w(), o(C, null, [t[12] ||= d(`hr`, null, null, -1), d(`div`, {
     id: `comment-${h(T).id}`,
     class: D([`comment`, h(I) ? `main` : `reply`, {
      deleted: h(W)
     }])
    }, [j(l(n, {
     ref_key: `editWriteBox`,
     ref: V,
     "original-text": h(T).content,
     "current-comment-id": h(T).id,
     "parent-comment-id": h(T).parent_comment_id,
     onCancelEdit: _e,
     onSaveComment: Ce
    }, null, 8, [`original-text`, `current-comment-id`, `parent-comment-id`]), [
     [F, h(L)]
    ]), j(d(`div`, null, [d(`div`, hn, [h(G) ? (w(), o(`span`, _n, [l(r, {
     url: `/themes/igv2/images/avatar2.svg`
    })])) : (w(), o(`a`, {
     key: 0,
     href: h(T).user.profile_url,
     target: `_blank`,
     class: `avatar`
    }, [l(r, {
     url: h(T).user.avatar_url
    }, null, 8, [`url`])], 8, gn)), d(`div`, vn, [h(G) ? (w(), o(`div`, yn, E(h(f)(`_NEWSARTICLE_COMMENT_DELETED_ACCOUNT_`)), 1)) : (w(), o(`div`, bn, [d(`span`, {
     innerHTML: h(T).user.nickname
    }, null, 8, xn), h(T).user.is_staff ? (w(), o(`span`, Sn, E(h(f)(`_NEWSARTICLE_COMMENT_STAFF_`)), 1)) : M(``, !0)])), d(`div`, Cn, E(h(he)), 1)])]), d(`div`, wn, [d(`div`, {
     ref_key: `reactionDivRef`,
     ref: z,
     class: D([`reaction`, {
      overflow: h(U)
     }])
    }, [!h(I) && !h(W) ? (w(), o(`a`, {
     key: 0,
     href: `#comment-${h(T).replied_comment_id}`,
     onClick: t[0] ||= e => Se(h(T).replied_comment_id),
     innerHTML: `@` + h(T).replied_user_nickname + `: `
    }, null, 8, Tn)) : M(``, !0), d(`span`, {
     ref_key: `commentTextRef`,
     ref: B,
     class: D({
      italic: h(W)
     }),
     innerHTML: h(me)
    }, null, 10, En)], 2), h(fe) ? (w(), o(`div`, Dn, [h(U) ? (w(), o(`span`, {
     key: 0,
     onClick: t[1] ||= e => ve()
    }, E(h(f)(`_NEWSARTICLE_COMMENT_READ_MORE_`)), 1)) : (w(), o(`span`, {
     key: 1,
     onClick: t[2] ||= e => ve()
    }, E(h(f)(`_NEWSARTICLE_COMMENT_SHOW_LESS_`)), 1))])) : M(``, !0), d(`div`, On, [l(i, {
     "article-id": h(A),
     "comment-id": h(T).id,
     "vote-count": h(T).votes,
     "user-choosen-vote": h(T).user_vote,
     "is-vote-activated": !h(W)
    }, null, 8, [`article-id`, `comment-id`, `vote-count`, `user-choosen-vote`, `is-vote-activated`]), h(oe) ? (w(), o(`a`, {
     key: 0,
     class: `reply-icon`,
     onClick: t[3] ||= R(e => we(), [`prevent`])
    }, [t[7] ||= d(`div`, {
     class: `icon-customer-support icon-xs`,
     title: `Reply to comment`
    }, null, -1), d(`span`, null, E(h(f)(`_NEWSARTICLE_COMMENT_REPLY_ACTION_`)), 1)])) : M(``, !0), h(X) && !h(W) ? (w(), o(`a`, {
     key: 1,
     class: `edit`,
     onClick: t[4] ||= R(e => ge(), [`prevent`])
    }, [t[8] ||= d(`div`, {
     class: `icon-edit icon-xs`,
     title: `Edit comment`
    }, null, -1), d(`span`, null, E(h(f)(`_NEWSARTICLE_COMMENT_EDIT_ACTION_`)), 1)])) : M(``, !0), h(ue) ? (w(), o(`a`, {
     key: 2,
     class: `delete`,
     onClick: t[5] ||= R(e => be(), [`prevent`])
    }, [t[9] ||= d(`div`, {
     class: `icon-delete icon-xs`,
     title: `Delete comment`
    }, null, -1), d(`span`, kn, E(h(pe)), 1)])) : M(``, !0)])]), h(Z) && h(re) ? (w(), o(`div`, An, [t[11] ||= d(`div`, {
     class: `icon-more icon-xs`
    }, null, -1), d(`div`, jn, [d(`a`, {
     onClick: t[6] ||= R(e => xe(), [`prevent`]),
     class: `report`
    }, [t[10] ||= d(`div`, {
     class: `icon-flag icon-xs`,
     title: `Report comment`
    }, null, -1), d(`span`, null, E(h(f)(`_NEWSARTICLE_COMMENT_REPORT_ACTION_`)), 1)])])])) : M(``, !0), l(n, {
     ref_key: `replyWriteBox`,
     ref: te,
     "parent-comment-id": h(T).parent_comment_id,
     "replied-user-id": h(T).user?.user_id,
     "replied-comment-id": h(T).id,
     "replied-user-nickname": h(T).user?.nickname,
     onSaveComment: Ce
    }, null, 8, [`parent-comment-id`, `replied-user-id`, `replied-comment-id`, `replied-user-nickname`]), h(se) ? (w(), g(a, {
     key: 1,
     ref_key: `moderateModal`,
     ref: H
    }, null, 512)) : M(``, !0)], 512), [
     [F, !h(L)]
    ]), h(T).has_guidelines_link ? (w(), g(s, {
     key: 0,
     to: h(x)({
      name: `guidelines`
     }),
     class: `button button-m button-secondary guidelines-link`
    }, {
     default: k(() => [_(E(h(f)(`_NEWS_COMMUNITY_GUIDELINES_`)), 1)]),
     _: 1
    }, 8, [`to`])) : M(``, !0)], 10, mn)], 64)
   }
  }
 },
 Pn = {
  class: `comments`
 },
 Fn = {
  __name: `ArticleCommentThread`,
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
  emits: [`remove-comment`, `report-comment`, `highlight-comment`, `save-comment`, `edit-comment`, `open-external-link-modal`],
  setup(e, {
   emit: t
  }) {
   let {
    thread: n,
    articleId: r
   } = p(e), i = {
    REMOVE: `remove-comment`,
    REPORT: `report-comment`,
    HIGHLIGHT: `highlight-comment`,
    SAVE: `save-comment`,
    EDIT: `edit-comment`,
    OPEN_EXTERNAL_LINK_MODAL: `open-external-link-modal`
   }, a = t;

   function s(e) {
    if (!Object.values(i).includes(e.type)) return !1;
    if (e.type === i.OPEN_EXTERNAL_LINK_MODAL) {
     a(e.type, e.url);
     return
    }
    e.is_parent || (e.parent_comment_id = n.value.id), a(e.type, e)
   }
   return (e, t) => {
    let a = Nn;
    return w(), o(`div`, Pn, [(w(), g(a, {
     comment: h(n),
     key: `comment-${h(n).id}`,
     "article-id": h(r),
     "emit-options": i,
     onCustomEvent: s
    }, null, 8, [`comment`, `article-id`])), h(n).children ? (w(!0), o(C, {
     key: 0
    }, b(h(n).children, e => (w(), g(a, {
     comment: e,
     key: `comment-${e.id}`,
     "article-id": h(r),
     "emit-options": i,
     onCustomEvent: s,
     class: `children-container`
    }, null, 8, [`comment`, `article-id`]))), 128)) : M(``, !0)])
   }
  }
 },
 In = {
  class: `modal-title`
 },
 Ln = {
  class: `modal-message readable`
 },
 Rn = {
  class: `url-text`
 },
 zn = {
  class: `modal-actions`
 },
 Bn = {
  __name: `ArticleCommentExternalLinkModal`,
  emits: [`stay`, `visit`],
  setup(e, {
   expose: t,
   emit: n
  }) {
   let {
    t: r
   } = K(), {
    cropUrl: i
   } = J(), a = n, c = s(``), l = s(null), f = u(() => i(c.value));

   function p(e) {
    return c.value = e, new Promise(e => {
     l.value = e
    })
   }

   function m() {
    a(`stay`), l.value &&= (l.value(!1), null)
   }

   function g() {
    a(`visit`), l.value &&= (l.value(!0), null)
   }
   return t({
    open: p
   }), (e, t) => (w(), o(C, null, [t[1] ||= d(`div`, {
    class: `icon-external-link icon-xxl`
   }, null, -1), d(`h2`, In, E(h(r)(`_NEWSARTICLE_COMMENT_EXTERNAL_LINK_MODAL_WARNING_TITLE_`)), 1), d(`p`, Ln, [_(E(h(r)(`_NEWSARTICLE_COMMENT_EXTERNAL_LINK_MODAL_WARNING_MESSAGE_`)) + `: `, 1), t[0] ||= d(`br`, null, null, -1), d(`span`, Rn, E(h(f)), 1)]), d(`div`, zn, [d(`button`, {
    class: `button button-secondary`,
    onClick: m
   }, E(h(r)(`_NEWSARTICLE_COMMENT_EXTERNAL_LINK_MODAL_STAY_BUTTON_`)), 1), d(`button`, {
    class: `button`,
    onClick: g
   }, E(h(r)(`_NEWSARTICLE_COMMENT_EXTERNAL_LINK_MODAL_VISIT_BUTTON_`)), 1)])], 64))
  }
 },
 Vn = {
  key: 0
 },
 Hn = {
  __name: `ArticleCommentContainer`,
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
   let {
    getAPIUrl: n
   } = J(), {
    user: r,
    isUserLogged: i,
    isUserAllowedToComment: a
   } = Y(), {
    currentTimestamp: f
   } = e(), {
    login: p
   } = X(), {
    t: m
   } = K(), {
    Permissions: _
   } = ne(), {
    send: v
   } = ce(), y = t, x = s(y.articleId), T = s(null), D = s(), O = s(), A = c([]), j = s(y.totalCommentsCount), N = s(!1), P = s(!1), F = null, I = null, L = 0, z = null, B = u(() => !P.value), te = u(() => `${j.value} ${j.value>1?m(`_NEWSARTICLE_COMMENT_PLURAL_`):m(`_NEWSARTICLE_COMMENT_SINGLE_`)}`), V = u(() => !1);

   function H() {
    N.value = !0, U()
   }
   async function U() {
    let e = `articles/${x.value}/comments`;
    A.length > 0 && (e += `?from=${A[A.length-1].id}`), await W(n(`${e}`), {
     method: `GET`,
     onResponse({
      response: e
     }) {
      if (e.ok) {
       P.value = !0;
       for (let t of s(e._data.content.comments).value) A.push(t);
       L += e._data.content.commentsCount
      } else alert(e._data.content)
     }
    })
   }
   async function G({
    onComplete: e,
    ...t
   }) {
    try {
     let n = await v(`articles/${x.value}/comments`, {
      method: `POST`,
      body: t
     });
     if (!n.ok) {
      e(!1), alert(n._data.content.error.message);
      return
     }
     let {
      comment: r,
      isNew: i
     } = n._data.content, a = r.parent_comment_id, o = r.id, s = a ? A.findIndex(e => e.id === a) : A.findIndex(e => e.id === o);
     if (i) s > -1 ? A[s].children.push(r) : (A.length >= 20 && A.pop(), A.unshift(r));
     else if (a) {
      let e = A[s].children.findIndex(e => e.id === o);
      A[s].children[e] = r
     } else A[s].content = r.content;
     j.value++, L++, e(!0)
    } catch {
     e(!1), alert(m(`_NEWS_INTERNAL_ERROR_`))
    }
   }

   function q(e) {
    let t = A.findIndex(t => t.id === (e.parent_comment_id || e.id)),
     n = e.parent_comment_id !== void 0 && e.parent_comment_id !== null ? A[t].children.find(t => t.id === e.id) : A[t];
    n.is_removed = !0, n.is_moderator_removed = e.is_admin_disable, n.has_guidelines_link = e.has_guidelines_link, j.value--
   }

   function re(e) {
    let t = A.findIndex(t => t.id === (e.parent_comment_id || e.id));
    if (e.parent_comment_id !== void 0 && e.parent_comment_id !== null) {
     let n = A[t].children.findIndex(t => t.id === e.id);
     A[t].children[n].is_reported = !0
    } else A[t].is_reported = !0
   }

   function ie(e) {
    F !== null && (I.classList.remove(`highlight`), I = null, clearTimeout(F)), I = document.getElementById(`comment-${e.id}`), I.classList.add(`highlight`), F = setTimeout(() => {
     I.classList.remove(`highlight`), I = null, F = null
    }, 3e3)
   }
   async function ae(e) {
    if (!D.value || !O.value) return !1;
    D.value.open();
    let t = await O.value.open(e);
    return t && window.open(e, `_blank`, `noopener,noreferrer`), t
   }

   function oe() {
    D.value && D.value.close()
   }
   return ee(() => {
    z = new IntersectionObserver(e => {
     e[0].isIntersecting && !N.value && (H(), z.disconnect())
    }, {
     rootMargin: `0px 0px 300px 0px`
    }), z.observe(T.value)
   }), S(() => {
    z?.disconnect()
   }), (e, t) => {
    let n = rn,
     r = Fn,
     s = Bn,
     c = Z;
    return w(), o(`section`, {
     class: `comments-container`,
     ref_key: `container`,
     ref: T
    }, [d(`h2`, null, E(h(te)), 1), h(B) ? (w(), o(`div`, Vn, E(h(m)(`_NEWS_LOADING_`)), 1)) : (w(), o(C, {
     key: 1
    }, [h(a) ? (w(), g(n, {
     key: 0,
     "is-showing-by-default": !0,
     onSaveComment: G
    })) : M(``, !0), h(i) ? M(``, !0) : (w(), o(`a`, {
     key: 1,
     onClick: t[0] ||= R(e => h(p)(), [`prevent`]),
     href: `#`,
     class: `write-login input`
    }, E(h(m)(`_NEWSARTICLE_COMMENT_LOGIN_`)), 1)), (w(!0), o(C, null, b(h(A), e => (w(), g(r, {
     key: `thread-${e.id}`,
     thread: e,
     "article-id": h(x),
     onRemoveComment: q,
     onReportComment: re,
     onHighlightComment: ie,
     onSaveComment: G,
     onOpenExternalLinkModal: ae
    }, null, 8, [`thread`, `article-id`]))), 128)), h(V) ? (w(), o(`a`, {
     key: 2,
     onClick: R(U, [`prevent`]),
     href: `#`,
     class: `see-more button button-m button-secondary`
    }, [d(`span`, null, E(h(m)(`_NEWS_LOAD_MORE_`)), 1), t[1] ||= d(`div`, {
     class: `icon-arrow icon-xxs`
    }, null, -1)])) : M(``, !0)], 64)), l(c, {
     ref_key: `externalLinkModalRef`,
     ref: D
    }, {
     default: k(() => [l(s, {
      ref_key: `externalLinkContentRef`,
      ref: O,
      onStay: oe,
      onVisit: oe
     }, null, 512)]),
     _: 1
    }, 512)], 512)
   }
  }
 },
 Un = [`href`, `target`, `rel`],
 Wn = {
  __name: `DiscordChannel`,
  props: {
   url: {
    required: !1,
    type: String,
    default: null
   }
  },
  setup(e) {
   let {
    t
   } = K(), {
    isDiscordChannelUrl: n
   } = J(), r = e, i = u(() => n(r.url));
   return (e, n) => r.url ? (w(), o(`a`, {
    key: 0,
    class: `button button-discord button-secondary discord-channel`,
    href: r.url,
    target: h(i) ? `_blank` : null,
    rel: h(i) ? `noopener` : null
   }, [n[0] ||= d(`div`, {
    class: `icon-discord icon-s`
   }, null, -1), d(`span`, null, E(h(t)(`_DISCORD_CHANNEL_JOIN_`)), 1)], 8, Un)) : M(``, !0)
  }
 },
 Gn = {
  class: `gonna-like`
 },
 Kn = {
  class: `listing-news listing-vertical`
 },
 qn = {
  __name: `ArticleSuggestions`,
  props: [`content`],
  setup(e) {
   let {
    t
   } = K();
   return (n, i) => {
    let a = r;
    return w(), o(`aside`, Gn, [d(`section`, null, [d(`h2`, null, E(h(t)(`_NEWSARTICLE_PROBABLY_GONNA_LIKE_`)), 1), d(`div`, Kn, [(w(!0), o(C, null, b(e.content, (e, t) => (w(), g(a, {
     key: t,
     article: e,
     "can-display-video": !1
    }, null, 8, [`article`]))), 128))])])])
   }
  }
 },
 Jn = {
  class: `news-container article`
 },
 Yn = {
  class: `banner`
 },
 Xn = [`srcset`, `media`],
 Zn = [`src`],
 Qn = {
  __name: `[id]`,
  async setup(e) {
   let t, n, r = z(),
    {
     buildCanonicalUrl: i,
     buildMediaUrl: a,
     getAPIUrl: c
    } = J(),
    {
     buildMetas: u
    } = se(),
    {
     Medias: f,
     MediasType: p,
     getMediaSrcset: m,
     getMediaOriginalSize: _
    } = G(),
    {
     t: y
    } = K(),
    x = window.appData && window.appData.content.article && r.params.id.startsWith(window.appData.content.article.id + `-`),
    S = x ? window.appData : ([t, n] = v(() => H(c(`articles/${r.params.id}`), {
     onResponseError({
      response: e
     }) {
      if (e.status === 404) throw N({
       statusCode: 404,
       statusMessage: `Page Not Found`
      })
     }
    }, `$cDj43Bm9uF`)), t = await t, n(), t).data.value,
    T = s(S.content.article),
    E = s(S.content.comments),
    D = s(S.content.product),
    O = s(S.content.similar_articles),
    k = s(S.content.reactions),
    A = s(S.content.alongside_articles),
    j = s(S.content.discord_channel_url ?? null);
   return u(T.value.title + ` - IG News`, S.content.meta.description, T.value.seo_name.replaceAll(`-`, `, `), i(T.value), T.value.seo_name), x && (window.appData.content.article = null), ee(() => {
    document.getElementById(`news-article-jsonld`)?.remove()
   }), (e, t) => {
    let n = Vt,
     r = Xt,
     i = Hn,
     s = Wn,
     c = qn;
    return w(), o(`div`, Jn, [d(`div`, Yn, [d(`picture`, null, [(w(!0), o(C, null, b(h(m)(h(f).COVER, h(p).ARTICLE), e => (w(), o(`source`, {
     srcset: h(a)(h(T).id, h(T).seo_name, h(T).cover_filename, h(f).COVER, e.size),
     media: `(max-width: ${e.maxWidth}px)`
    }, null, 8, Xn))), 256)), d(`img`, {
     src: h(a)(h(T).id, h(T).seo_name, h(T).cover_filename, h(f).COVER, h(_)(h(f).COVER, h(p).ARTICLE)),
     fetchpriority: `high`
    }, null, 8, Zn)])]), h(T) ? (w(), g(n, {
     key: 0,
     content: h(T),
     product: h(D),
     reactions: h(k),
     "discord-channel-url": h(j)
    }, null, 8, [`content`, `product`, `reactions`, `discord-channel-url`])) : M(``, !0), l(r, {
     content: h(A)
    }, null, 8, [`content`]), l(i, {
     "total-comments-count": h(E).total_count,
     "article-id": h(T).id
    }, null, 8, [`total-comments-count`, `article-id`]), l(s, {
     url: h(j)
    }, null, 8, [`url`]), h(O).length ? (w(), g(c, {
     key: 1,
     content: h(O)
    }, null, 8, [`content`])) : M(``, !0)])
   }
  }
 };
export {
 Qn as
 default
};