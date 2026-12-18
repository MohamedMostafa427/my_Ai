import {
 B as e,
 Dt as t,
 L as n,
 Mt as r,
 Pt as i,
 lt as a,
 pt as o,
 tn as s
} from "./Bz8yU5al.js";
import {
 i as c,
 mt as l,
 t as u
} from "./DXb2zgSG.js";
import {
 o as d
} from "#entry";
var f = [`src`],
 p = {
  __name: `ProfilePicture`,
  props: {
   url: {
    required: !0,
    type: String
   }
  },
  setup(t) {
   let {
    url: n
   } = r(t);
   return (t, r) => (a(), e(`img`, {
    src: i(n),
    onerror: `this.src='/themes/igv2/images/avatar2.svg';`,
    alt: `avatar`
   }, null, 8, f))
  }
 };

function m() {
 let {
  getAPIUrl: e,
  getInstantGamingAPIUrl: t,
  routes: n
 } = u(), {
  getAuthDomain: r
 } = c(), {
  setUser: i,
  clearUser: a
 } = d();
 async function o() {
  return await l(e(`authentication/logout`), {
   method: `POST`
  }), l(t(`authentication/logout`), {
   credentials: `include`
  })
 }

 function s(e) {
  return `b:` + btoa(e)
 }
 async function f() {
  let t = new URL(e(`authentication/login`));
  t.searchParams.set(`redirectTo`, s(window.location.href)), window.location.replace(`${r()}${n.value.createAccount}?redirect=${encodeURIComponent(s(t.toString()))}&external_login=1`)
 }
 async function p() {
  o().then(() => {
   a(), window.location.reload()
  })
 }
 return {
  login: f,
  logout: p
 }
}
var h = {
  class: `modal`
 },
 g = {
  __name: `UtilsModal`,
  emits: [`close`],
  setup(r, {
   expose: c,
   emit: l
  }) {
   let u = l,
    d = t(!1),
    f = t();
   async function p(e = null) {
    return e === null || e.target === f.value ? (d.value = !1, u(`close`), !1) : !0
   }
   async function m() {
    d.value = !0
   }
   return c({
    open: m,
    close: p
   }), (t, r) => (a(), e(`div`, {
    class: s([`modal-container`, {
     opened: i(d)
    }]),
    ref_key: `container`,
    ref: f,
    onClick: r[1] ||= e => p(e)
   }, [n(`div`, h, [n(`div`, {
    class: `icon-close icon-xs`,
    onClick: r[0] ||= e => p()
   }), o(t.$slots, `default`)])], 2))
  }
 };
export {
 m as n, p as r, g as t
};