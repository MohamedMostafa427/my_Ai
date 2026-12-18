import {
 j as g,
 J as _,
 l as h,
 D as v,
 c as f,
 o as m,
 h as p,
 p as u,
 a as d,
 ab as U,
 C as $
} from "#entry";

function A() {
 const {
  getAPIUrl: a,
  getInstantGamingAPIUrl: r,
  routes: e
 } = g(), {
  getAuthDomain: s
 } = _(), {
  clearUser: n
 } = h();
 async function l() {
  return await $fetch(a("authentication/logout"), {
   method: "POST"
  }), $fetch(r("authentication/logout"), {
   credentials: "include"
  })
 }

 function t(i) {
  return "b:" + btoa(i)
 }
 async function o() {
  const i = new URL(a("authentication/login"));
  i.searchParams.set("redirectTo", t(window.location.href)), window.location.replace(`${s()}${e.value.createAccount}?redirect=${encodeURI(t(i.toString()))}&external_login=1`)
 }
 async function c() {
  l().then(() => {
   n(), window.location.reload()
  })
 }
 return {
  login: o,
  logout: c
 }
}
const w = ["src"],
 P = {
  __name: "ProfilePicture",
  props: {
   url: {
    required: !0,
    type: String
   }
  },
  setup(a) {
   const r = a,
    {
     url: e
    } = v(r);
   return (s, n) => (m(), f("img", {
    src: p(e),
    onerror: "this.src='/themes/igv2/images/avatar2.svg';",
    alt: "avatar"
   }, null, 8, w))
  }
 },
 y = {
  class: "modal"
 },
 x = {
  __name: "UtilsModal",
  setup(a, {
   expose: r
  }) {
   const e = u(!1),
    s = u();
   async function n(t = null) {
    return t === null || t.target === s.value ? (e.value = !1, !1) : !0
   }
   async function l() {
    e.value = !0
   }
   return r({
    open: l,
    close: n
   }), (t, o) => (m(), f("div", {
    class: $(["modal-container", {
     opened: p(e)
    }]),
    ref_key: "container",
    ref: s,
    onClick: o[1] || (o[1] = c => n(c))
   }, [d("div", y, [d("div", {
    class: "icon-close icon-xs",
    onClick: o[0] || (o[0] = c => n())
   }), U(t.$slots, "default")])], 2))
  }
 };
export {
 P as _, x as a, A as u
};