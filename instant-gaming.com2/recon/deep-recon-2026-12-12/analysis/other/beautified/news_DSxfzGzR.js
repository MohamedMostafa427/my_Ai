import {
 $t as e,
 Bt as t,
 D as n,
 Ft as r,
 Gt as i,
 H as a,
 Ht as o,
 It as s,
 J as c,
 Jt as l,
 Lt as u,
 O as d,
 P as f,
 Q as p,
 Qt as ee,
 Rt as m,
 St as te,
 U as ne,
 Ut as re,
 V as h,
 Vt as g,
 Wt as _,
 X as v,
 Xt as y,
 Yt as ie,
 Z as ae,
 Zt as b,
 an as x,
 at as S,
 cn as oe,
 ct as se,
 en as ce,
 g as C,
 in as le,
 jt as ue,
 nt as de,
 on as fe,
 sn as pe,
 zt as me
} from "./Bz8yU5al.js";
var he = void 0,
 ge = typeof window < `u` && window.trustedTypes;
if (ge) try {
 he = ge.createPolicy(`vue`, {
  createHTML: e => e
 })
} catch {}
var _e = he ? e => he.createHTML(e) : e => e,
 ve = `http://www.w3.org/2000/svg`,
 ye = `http://www.w3.org/1998/Math/MathML`,
 w = typeof document < `u` ? document : null,
 be = w && w.createElement(`template`),
 xe = {
  insert: (e, t, n) => {
   t.insertBefore(e, n || null)
  },
  remove: e => {
   let t = e.parentNode;
   t && t.removeChild(e)
  },
  createElement: (e, t, n, r) => {
   let i = t === `svg` ? w.createElementNS(ve, e) : t === `mathml` ? w.createElementNS(ye, e) : n ? w.createElement(e, {
    is: n
   }) : w.createElement(e);
   return e === `select` && r && r.multiple != null && i.setAttribute(`multiple`, r.multiple), i
  },
  createText: e => w.createTextNode(e),
  createComment: e => w.createComment(e),
  setText: (e, t) => {
   e.nodeValue = t
  },
  setElementText: (e, t) => {
   e.textContent = t
  },
  parentNode: e => e.parentNode,
  nextSibling: e => e.nextSibling,
  querySelector: e => w.querySelector(e),
  setScopeId(e, t) {
   e.setAttribute(t, ``)
  },
  insertStaticContent(e, t, n, r, i, a) {
   let o = n ? n.previousSibling : t.lastChild;
   if (i && (i === a || i.nextSibling))
    for (; t.insertBefore(i.cloneNode(!0), n), i !== a && (i = i.nextSibling););
   else {
    be.innerHTML = _e(r === `svg` ? `<svg>${e}</svg>` : r === `mathml` ? `<math>${e}</math>` : e);
    let i = be.content;
    if (r === `svg` || r === `mathml`) {
     let e = i.firstChild;
     for (; e.firstChild;) i.appendChild(e.firstChild);
     i.removeChild(e)
    }
    t.insertBefore(i, n)
   }
   return [o ? o.nextSibling : t.firstChild, n ? n.previousSibling : t.lastChild]
  }
 },
 T = `transition`,
 E = `animation`,
 D = Symbol(`_vtc`),
 Se = {
  name: String,
  type: String,
  css: {
   type: Boolean,
   default: !0
  },
  duration: [String, Number, Object],
  enterFromClass: String,
  enterActiveClass: String,
  enterToClass: String,
  appearFromClass: String,
  appearActiveClass: String,
  appearToClass: String,
  leaveFromClass: String,
  leaveActiveClass: String,
  leaveToClass: String
 },
 Ce = u({}, d, Se),
 we = (e => (e.displayName = `Transition`, e.props = Ce, e))((e, {
  slots: t
 }) => v(n, Ee(e), t)),
 O = (e, t = []) => {
  g(e) ? e.forEach(e => e(...t)) : e && e(...t)
 },
 Te = e => e ? g(e) ? e.some(e => e.length > 1) : e.length > 1 : !1;

function Ee(e) {
 let t = {};
 for (let n in e) n in Se || (t[n] = e[n]);
 if (e.css === !1) return t;
 let {
  name: n = `v`,
  type: r,
  duration: i,
  enterFromClass: a = `${n}-enter-from`,
  enterActiveClass: o = `${n}-enter-active`,
  enterToClass: s = `${n}-enter-to`,
  appearFromClass: c = a,
  appearActiveClass: l = o,
  appearToClass: d = s,
  leaveFromClass: f = `${n}-leave-from`,
  leaveActiveClass: p = `${n}-leave-active`,
  leaveToClass: ee = `${n}-leave-to`
 } = e, m = De(i), te = m && m[0], ne = m && m[1], {
  onBeforeEnter: re,
  onEnter: h,
  onEnterCancelled: g,
  onLeave: _,
  onLeaveCancelled: v,
  onBeforeAppear: y = re,
  onAppear: ie = h,
  onAppearCancelled: ae = g
 } = t, b = (e, t, n, r) => {
  e._enterCancelled = r, A(e, t ? d : s), A(e, t ? l : o), n && n()
 }, x = (e, t) => {
  e._isLeaving = !1, A(e, f), A(e, ee), A(e, p), t && t()
 }, S = e => (t, n) => {
  let i = e ? ie : h,
   o = () => b(t, e, n);
  O(i, [t, o]), ke(() => {
   A(t, e ? c : a), k(t, e ? d : s), Te(i) || je(t, r, te, o)
  })
 };
 return u(t, {
  onBeforeEnter(e) {
   O(re, [e]), k(e, a), k(e, o)
  },
  onBeforeAppear(e) {
   O(y, [e]), k(e, c), k(e, l)
  },
  onEnter: S(!1),
  onAppear: S(!0),
  onLeave(e, t) {
   e._isLeaving = !0;
   let n = () => x(e, t);
   k(e, f), e._enterCancelled ? (k(e, p), Fe(e)) : (Fe(e), k(e, p)), ke(() => {
    e._isLeaving && (A(e, f), k(e, ee), Te(_) || je(e, r, ne, n))
   }), O(_, [e, n])
  },
  onEnterCancelled(e) {
   b(e, !1, void 0, !0), O(g, [e])
  },
  onAppearCancelled(e) {
   b(e, !0, void 0, !0), O(ae, [e])
  },
  onLeaveCancelled(e) {
   x(e), O(v, [e])
  }
 })
}

function De(e) {
 if (e == null) return null;
 if (_(e)) return [Oe(e.enter), Oe(e.leave)];
 {
  let t = Oe(e);
  return [t, t]
 }
}

function Oe(e) {
 return le(e)
}

function k(e, t) {
 t.split(/\s+/).forEach(t => t && e.classList.add(t)), (e[D] || (e[D] = new Set)).add(t)
}

function A(e, t) {
 t.split(/\s+/).forEach(t => t && e.classList.remove(t));
 let n = e[D];
 n && (n.delete(t), n.size || (e[D] = void 0))
}

function ke(e) {
 requestAnimationFrame(() => {
  requestAnimationFrame(e)
 })
}
var Ae = 0;

function je(e, t, n, r) {
 let i = e._endId = ++Ae,
  a = () => {
   i === e._endId && r()
  };
 if (n != null) return setTimeout(a, n);
 let {
  type: o,
  timeout: s,
  propCount: c
 } = Me(e, t);
 if (!o) return r();
 let l = o + `end`,
  u = 0,
  d = () => {
   e.removeEventListener(l, f), a()
  },
  f = t => {
   t.target === e && ++u >= c && d()
  };
 setTimeout(() => {
  u < c && d()
 }, s + 1), e.addEventListener(l, f)
}

function Me(e, t) {
 let n = window.getComputedStyle(e),
  r = e => (n[e] || ``).split(`, `),
  i = r(`${T}Delay`),
  a = r(`${T}Duration`),
  o = Ne(i, a),
  s = r(`${E}Delay`),
  c = r(`${E}Duration`),
  l = Ne(s, c),
  u = null,
  d = 0,
  f = 0;
 t === T ? o > 0 && (u = T, d = o, f = a.length) : t === E ? l > 0 && (u = E, d = l, f = c.length) : (d = Math.max(o, l), u = d > 0 ? o > l ? T : E : null, f = u ? u === T ? a.length : c.length : 0);
 let p = u === T && /\b(?:transform|all)(?:,|$)/.test(r(`${T}Property`).toString());
 return {
  type: u,
  timeout: d,
  propCount: f,
  hasTransform: p
 }
}

function Ne(e, t) {
 for (; e.length < t.length;) e = e.concat(e);
 return Math.max(...t.map((t, n) => Pe(t) + Pe(e[n])))
}

function Pe(e) {
 return e === `auto` ? 0 : Number(e.slice(0, -1).replace(`,`, `.`)) * 1e3
}

function Fe(e) {
 return (e ? e.ownerDocument : document).body.offsetHeight
}

function Ie(e, t, n) {
 let r = e[D];
 r && (t = (t ? [t, ...r] : [...r]).join(` `)), t == null ? e.removeAttribute(`class`) : n ? e.setAttribute(`class`, t) : e.className = t
}
var j = Symbol(`_vod`),
 Le = Symbol(`_vsh`),
 Re = {
  name: `show`,
  beforeMount(e, {
   value: t
  }, {
   transition: n
  }) {
   e[j] = e.style.display === `none` ? `` : e.style.display, n && t ? n.beforeEnter(e) : M(e, t)
  },
  mounted(e, {
   value: t
  }, {
   transition: n
  }) {
   n && t && n.enter(e)
  },
  updated(e, {
   value: t,
   oldValue: n
  }, {
   transition: r
  }) {
   !t != !n && (r ? t ? (r.beforeEnter(e), M(e, !0), r.enter(e)) : r.leave(e, () => {
    M(e, !1)
   }) : M(e, t))
  },
  beforeUnmount(e, {
   value: t
  }) {
   M(e, t)
  }
 };

function M(e, t) {
 e.style.display = t ? e[j] : `none`, e[Le] = !t
}
var ze = Symbol(``),
 Be = /(?:^|;)\s*display\s*:/;

function Ve(e, t, n) {
 let r = e.style,
  i = y(n),
  a = !1;
 if (n && !i) {
  if (t) {
   if (y(t))
    for (let e of t.split(`;`)) {
     let t = e.slice(0, e.indexOf(`:`)).trim();
     n[t] ?? P(r, t, ``)
    } else
     for (let e in t) n[e] ?? P(r, e, ``)
  }
  for (let i in n) {
   i === `display` && (a = !0);
   let o = n[i];
   o == null ? P(r, i, ``) : We(e, i, !y(t) && t ? t[i] : void 0, o) || P(r, i, o)
  }
 } else if (i) {
  if (t !== n) {
   let e = r[ze];
   e && (n += `;` + e), r.cssText = n, a = Be.test(n)
  }
 } else t && e.removeAttribute(`style`);
 j in e && (e[j] = a ? r.display : ``, e[Le] && (r.display = `none`))
}
var N = /\s*!important$/;

function P(e, t, n) {
 if (g(n)) n.forEach(n => P(e, t, n));
 else if (n ??= ``, t.startsWith(`--`)) N.test(n) ? e.setProperty(t, n.replace(N, ``), `important`) : e.setProperty(t, n);
 else {
  let r = Ue(e, t);
  N.test(n) ? e.setProperty(m(r), n.replace(N, ``), `important`) : e[r] = n
 }
}
var He = [`Webkit`, `Moz`, `ms`],
 F = {};

function Ue(e, t) {
 let n = F[t];
 if (n) return n;
 let i = r(t);
 if (i !== `filter` && i in e) return F[t] = i;
 i = s(i);
 for (let n = 0; n < He.length; n++) {
  let r = He[n] + i;
  if (r in e) return F[t] = r
 }
 return t
}

function We(e, t, n, r) {
 return e.tagName === `TEXTAREA` && (t === `width` || t === `height`) && y(r) && n === r
}
var Ge = `http://www.w3.org/1999/xlink`;

function Ke(e, t, n, r, i, a = ie(t)) {
 r && t.startsWith(`xlink:`) ? n == null ? e.removeAttributeNS(Ge, t.slice(6, t.length)) : e.setAttributeNS(Ge, t, n) : n == null || a && !me(n) ? e.removeAttribute(t) : e.setAttribute(t, a ? `` : b(n) ? String(n) : n)
}

function qe(e, t, n, r, i) {
 if (t === `innerHTML` || t === `textContent`) {
  n != null && (e[t] = t === `innerHTML` ? _e(n) : n);
  return
 }
 let a = e.tagName;
 if (t === `value` && a !== `PROGRESS` && !a.includes(`-`)) {
  let r = a === `OPTION` ? e.getAttribute(`value`) || `` : e.value,
   i = n == null ? e.type === `checkbox` ? `on` : `` : String(n);
  (r !== i || !(`_value` in e)) && (e.value = i), n ?? e.removeAttribute(t), e._value = n;
  return
 }
 let o = !1;
 if (n === `` || n == null) {
  let r = typeof e[t];
  r === `boolean` ? n = me(n) : n == null && r === `string` ? (n = ``, o = !0) : r === `number` && (n = 0, o = !0)
 }
 try {
  e[t] = n
 } catch {}
 o && e.removeAttribute(i || t)
}

function I(e, t, n, r) {
 e.addEventListener(t, n, r)
}

function Je(e, t, n, r) {
 e.removeEventListener(t, n, r)
}
var Ye = Symbol(`_vei`);

function Xe(e, t, n, r, i = null) {
 let a = e[Ye] || (e[Ye] = {}),
  o = a[t];
 if (r && o) o.value = r;
 else {
  let [n, s] = $e(t);
  r ? I(e, n, a[t] = rt(r, i), s) : o && (Je(e, n, o, s), a[t] = void 0)
 }
}
var Ze = /(Once|Passive|Capture)$/,
 Qe = /^on:?(?:Once|Passive|Capture)$/;

function $e(e) {
 let t, n;
 for (;
  (n = e.match(Ze)) && !Qe.test(e);) t ||= {}, e = e.slice(0, e.length - n[1].length), t[n[1].toLowerCase()] = !0;
 return [e[2] === `:` ? e.slice(3) : m(e.slice(2)), t]
}
var et = 0,
 tt = Promise.resolve(),
 nt = () => et ||= (tt.then(() => et = 0), Date.now());

function rt(e, t) {
 let n = e => {
  if (!e._vts) e._vts = Date.now();
  else if (e._vts <= n.attached) return;
  let r = n.value;
  if (g(r)) {
   let n = e.stopImmediatePropagation;
   e.stopImmediatePropagation = () => {
    n.call(e), e._stopped = !0
   };
   let i = r.slice(),
    a = [e];
   for (let n = 0; n < i.length && !e._stopped; n++) {
    let e = i[n];
    e && f(e, t, 5, a)
   }
  } else f(r, t, 5, [e])
 };
 return n.value = e, n.attached = nt(), n
}
var it = e => e.charCodeAt(0) === 111 && e.charCodeAt(1) === 110 && e.charCodeAt(2) > 96 && e.charCodeAt(2) < 123,
 at = (e, t, n, a, o, s) => {
  let c = o === `svg`;
  t === `class` ? Ie(e, a, c) : t === `style` ? Ve(e, n, a) : i(t) ? re(t) || Xe(e, t, n, a, s) : (t[0] === `.` ? (t = t.slice(1), 1) : t[0] === `^` ? (t = t.slice(1), 0) : ot(e, t, a, c)) ? (qe(e, t, a), !e.tagName.includes(`-`) && (t === `value` || t === `checked` || t === `selected`) && Ke(e, t, a, c, s, t !== `value`)) : e._isVueCE && (st(e, t) || e._def.__asyncLoader && (/[A-Z]/.test(t) || !y(a))) ? qe(e, r(t), a, s, t) : (t === `true-value` ? e._trueValue = a : t === `false-value` && (e._falseValue = a), Ke(e, t, a, c))
 };

function ot(e, t, n, r) {
 if (r) return !!(t === `innerHTML` || t === `textContent` || t in e && it(t) && o(n));
 if (t === `spellcheck` || t === `draggable` || t === `translate` || t === `autocorrect` || t === `sandbox` && e.tagName === `IFRAME` || t === `form` || t === `list` && e.tagName === `INPUT` || t === `type` && e.tagName === `TEXTAREA`) return !1;
 if (t === `width` || t === `height`) {
  let t = e.tagName;
  if (t === `IMG` || t === `VIDEO` || t === `CANVAS` || t === `SOURCE`) return !1
 }
 return it(t) && y(n) ? !1 : t in e
}

function st(e, t) {
 let n = e._def.props;
 if (!n) return !1;
 let i = r(t);
 return Array.isArray(n) ? n.some(e => r(e) === i) : Object.keys(n).some(e => r(e) === i)
}
var L = e => {
 let n = e.props[`onUpdate:modelValue`] || !1;
 return g(n) ? e => t(n, e) : n
};

function ct(e) {
 e.target.composing = !0
}

function lt(e) {
 let t = e.target;
 t.composing && (t.composing = !1, t.dispatchEvent(new Event(`input`)))
}
var R = Symbol(`_assign`),
 z = Symbol(`_initialValue`);

function B(e, t, n) {
 return t && (e = e.trim()), n && (e = ce(e)), e
}
var ut = {
  created(e, {
   modifiers: {
    lazy: t,
    trim: n,
    number: r
   }
  }, i) {
   e.parentNode && (e.type === `text` ? e[z] = e.defaultValue.replace(/[\r\n]/g, ``) : e.type === `textarea` && (e[z] = e.defaultValue.replace(/\r\n?/g, `
`))), e[R] = L(i);
   let a = r || i.props && i.props.type === `number`;
   I(e, t ? `change` : `input`, t => {
    t.target.composing || e[R](B(e.value, n, a))
   }), (n || a) && I(e, `change`, () => {
    e.value = B(e.value, n, a)
   }), t || (I(e, `compositionstart`, ct), I(e, `compositionend`, lt), I(e, `change`, lt))
  },
  mounted(e, {
   value: t,
   modifiers: {
    trim: n,
    number: r
   }
  }) {
   let i = t ?? ``,
    a = e[z];
   delete e[z], a !== void 0 && (e.type === `text` || e.type === `textarea`) && e.value !== a ? e[R](B(e.value, n, r)) : e.value = i
  },
  beforeUpdate(e, {
   value: t,
   oldValue: n,
   modifiers: {
    lazy: r,
    trim: i,
    number: a
   }
  }, o) {
   if (e[R] = L(o), e.composing) return;
   let s = (a || e.type === `number`) && !/^0\d/.test(e.value) ? ce(e.value) : e.value,
    c = t ?? ``;
   if (s === c) return;
   let l = e.getRootNode();
   (l instanceof Document || l instanceof ShadowRoot) && l.activeElement === e && e.type !== `range` && (r && t === n || i && e.value.trim() === c) || (e.value = c)
  }
 },
 dt = {
  deep: !0,
  created(t, n, r) {
   t[R] = L(r), I(t, `change`, () => {
    let n = t._modelValue,
     r = pt(t),
     i = t.checked,
     a = t[R];
    if (g(n)) {
     let t = e(n, r),
      o = t !== -1;
     if (i && !o) a(n.concat(r));
     else if (!i && o) {
      let e = [...n];
      e.splice(t, 1), a(e)
     }
    } else if (l(n)) {
     let e = new Set(n);
     i ? e.add(r) : e.delete(r), a(e)
    } else a(mt(t, i))
   })
  },
  mounted: ft,
  beforeUpdate(e, t, n) {
   e[R] = L(n), ft(e, t, n)
  }
 };

function ft(t, {
 value: n,
 oldValue: r
}, i) {
 t._modelValue = n;
 let a;
 if (g(n)) a = e(n, i.props.value) > -1;
 else if (l(n)) a = n.has(i.props.value);
 else {
  if (n === r) return;
  a = ee(n, mt(t, !0))
 }
 t.checked !== a && (t.checked = a)
}

function pt(e) {
 return `_value` in e ? e._value : e.value
}

function mt(e, t) {
 let n = t ? `_trueValue` : `_falseValue`;
 return n in e ? e[n] : t
}
var ht = [`ctrl`, `shift`, `alt`, `meta`],
 gt = {
  stop: e => e.stopPropagation(),
  prevent: e => e.preventDefault(),
  self: e => e.target !== e.currentTarget,
  ctrl: e => !e.ctrlKey,
  shift: e => !e.shiftKey,
  alt: e => !e.altKey,
  meta: e => !e.metaKey,
  left: e => `button` in e && e.button !== 0,
  middle: e => `button` in e && e.button !== 1,
  right: e => `button` in e && e.button !== 2,
  exact: (e, t) => ht.some(n => e[`${n}Key`] && !t.includes(n))
 },
 _t = (e, t) => {
  if (!e) return e;
  let n = e._withMods ||= {},
   r = t.join(`.`);
  return n[r] || (n[r] = ((n, ...r) => {
   for (let e = 0; e < t.length; e++) {
    let r = gt[t[e]];
    if (r && r(n, t)) return
   }
   return e(n, ...r)
  }))
 },
 vt = {
  esc: `escape`,
  space: ` `,
  up: `arrow-up`,
  left: `arrow-left`,
  right: `arrow-right`,
  down: `arrow-down`,
  delete: `backspace`
 },
 yt = (e, t) => {
  let n = e._withKeys ||= {},
   r = t.join(`.`);
  return n[r] || (n[r] = (n => {
   if (!(`key` in n)) return;
   let r = m(n.key);
   if (t.some(e => e === r || vt[e] === r)) return e(n)
  }))
 },
 bt = u({
  patchProp: at
 }, xe),
 V, xt = !1;

function St() {
 return V ||= a(bt)
}

function Ct() {
 return V = xt ? V : h(bt), xt = !0, V
}
var wt = ((...e) => {
  let t = St().createApp(...e),
   {
    mount: n
   } = t;
  return t.mount = e => {
   let r = Dt(e);
   if (!r) return;
   let i = t._component;
   !o(i) && !i.render && !i.template && (i.template = r.innerHTML), r.nodeType === 1 && (r.textContent = ``);
   let a = n(r, !1, Et(r));
   return r instanceof Element && (r.removeAttribute(`v-cloak`), r.setAttribute(`data-v-app`, ``)), a
  }, t
 }),
 Tt = ((...e) => {
  let t = Ct().createApp(...e),
   {
    mount: n
   } = t;
  return t.mount = e => {
   let t = Dt(e);
   if (t) return n(t, !0, Et(t))
  }, t
 });

function Et(e) {
 if (e instanceof SVGElement) return `svg`;
 if (typeof MathMLElement == `function` && e instanceof MathMLElement) return `mathml`
}

function Dt(e) {
 return y(e) ? document.querySelector(e) : e
}
var Ot = /bot\b|chrome-lighthouse|facebookexternalhit|google\b/i;

function kt(e) {
 return Ot.test(e)
}
import.meta.url.replace(/\/app\/.*$/, `/`);
var At = Symbol(`layout-meta`),
 jt = Symbol(`layout`),
 Mt = Symbol(`route`),
 H = oe({
  docsBase: fe,
  reporters: pe
 });
String.fromCharCode;
var Nt = /#/g,
 Pt = /&/g,
 Ft = /\//g,
 It = /=/g,
 Lt = /\?/g,
 U = /\+/g,
 Rt = /%5e/gi,
 zt = /%60/gi,
 Bt = /%7c/gi,
 Vt = /%20/gi,
 Ht = /%2f/gi,
 Ut = /%252f/gi;

function Wt(e) {
 return encodeURI(`` + e).replace(Bt, `|`)
}

function Gt(e) {
 return Wt(typeof e == `string` ? e : JSON.stringify(e)).replace(U, `%2B`).replace(Vt, `+`).replace(Nt, `%23`).replace(Pt, `%26`).replace(zt, "`").replace(Rt, `^`).replace(Ft, `%2F`)
}

function Kt(e) {
 return Gt(e).replace(It, `%3D`)
}

function qt(e) {
 return Wt(e).replace(Nt, `%23`).replace(Lt, `%3F`).replace(Ut, `%2F`).replace(Pt, `%26`).replace(U, `%2B`)
}

function W(e = ``) {
 try {
  return decodeURIComponent(`` + e)
 } catch {
  return `` + e
 }
}

function Jt(e) {
 return W(e.replace(Ht, `%252F`))
}

function Yt(e) {
 return W(e.replace(U, ` `))
}

function Xt(e) {
 return W(e.replace(U, ` `))
}

function Zt(e = ``) {
 let t = Object.create(null);
 e[0] === `?` && (e = e.slice(1));
 for (let n of e.split(`&`)) {
  let e = n.match(/([^=]+)=?(.*)/) || [];
  if (e.length < 2) continue;
  let r = Yt(e[1]);
  if (r === `__proto__` || r === `constructor`) continue;
  let i = Xt(e[2] || ``);
  t[r] === void 0 ? t[r] = i : Array.isArray(t[r]) ? t[r].push(i) : t[r] = [t[r], i]
 }
 return t
}

function Qt(e, t) {
 return (typeof t == `number` || typeof t == `boolean`) && (t = String(t)), t ? Array.isArray(t) ? t.map(t => `${Kt(e)}=${Gt(t)}`).join(`&`) : `${Kt(e)}=${Gt(t)}` : Kt(e)
}

function $t(e) {
 return Object.keys(e).filter(t => e[t] !== void 0).map(t => Qt(t, e[t])).filter(Boolean).join(`&`)
}
var en = /^[\s\w\0+.-]{2,}:([/\\]{1,2})/,
 tn = /^[\s\w\0+.-]{2,}:([/\\]{2})?/,
 nn = /^([/\\]\s*){2,}[^/\\]/,
 rn = /^[\s\0]*(blob|data|javascript|vbscript):$/i,
 an = /\/$|\/\?|\/#/,
 on = /^\.?\//;

function G(e, t = {}) {
 return typeof t == `boolean` && (t = {
  acceptRelative: t
 }), t.strict ? en.test(e) : tn.test(e) || (t.acceptRelative ? nn.test(e) : !1)
}

function sn(e) {
 return !!e && rn.test(e)
}

function cn(e = ``, t) {
 return t ? an.test(e) : e.endsWith(`/`)
}

function K(e = ``, t) {
 if (!t) return (cn(e) ? e.slice(0, -1) : e) || `/`;
 if (!cn(e, !0)) return e || `/`;
 let n = e,
  r = ``,
  i = e.indexOf(`#`);
 i !== -1 && (n = e.slice(0, i), r = e.slice(i));
 let [a, ...o] = n.split(`?`);
 return ((a.endsWith(`/`) ? a.slice(0, -1) : a) || `/`) + (o.length > 0 ? `?${o.join(`?`)}` : ``) + r
}

function q(e = ``, t) {
 if (!t) return e.endsWith(`/`) ? e : e + `/`;
 if (cn(e, !0)) return e || `/`;
 let n = e,
  r = ``,
  i = e.indexOf(`#`);
 if (i !== -1 && (n = e.slice(0, i), r = e.slice(i), !n)) return r;
 let [a, ...o] = n.split(`?`);
 return a + `/` + (o.length > 0 ? `?${o.join(`?`)}` : ``) + r
}

function ln(e = ``) {
 return e.startsWith(`/`)
}

function un(e = ``) {
 return ln(e) ? e : `/` + e
}

function dn(e, t) {
 if (mn(t) || G(e)) return e;
 let n = K(t);
 if (e.startsWith(n)) {
  let t = e[n.length];
  if (!t || t === `/` || t === `?`) return e
 }
 return gn(n, e)
}

function fn(e, t) {
 if (mn(t)) return e;
 let n = K(t);
 if (!e.startsWith(n)) return e;
 let r = e[n.length];
 return r && r !== `/` && r !== `?` ? e : `/` + e.slice(n.length).replace(/^\/+/, ``)
}

function pn(e, t) {
 let n = J(e);
 return n.search = $t({
  ...Zt(n.search),
  ...t
 }), Sn(n)
}

function mn(e) {
 return !e || e === `/`
}

function hn(e) {
 return e && e !== `/`
}

function gn(e, ...t) {
 let n = e || ``;
 for (let e of t.filter(e => hn(e)))
  if (n) {
   let t = e.replace(on, ``);
   n = q(n) + t
  } else n = e;
 return n
}

function _n(...e) {
 let t = /\/(?!\/)/,
  n = e.filter(Boolean),
  r = [],
  i = 0;
 for (let e of n)
  if (e && e !== `/`) {
   for (let [n, a] of e.split(t).entries())
    if (a && a !== `.`) {
     if (a === `..`) {
      if (r.length === 1 && G(r[0])) continue;
      r.pop(), i--;
      continue
     }
     if (n === 1 && r[r.length - 1]?.endsWith(`:/`)) {
      r[r.length - 1] += `/` + a;
      continue
     }
     r.push(a), i++
    }
  } let a = r.join(`/`);
 return i >= 0 ? n[0]?.startsWith(`/`) && !a.startsWith(`/`) ? a = `/` + a : n[0]?.startsWith(`./`) && !a.startsWith(`./`) && (a = `./` + a) : a = `../`.repeat(-1 * i) + a, n[n.length - 1]?.endsWith(`/`) && !a.endsWith(`/`) && (a += `/`), a
}

function vn(e, t) {
 return W(K(e)) === W(K(t))
}

function yn(e, t, n = {}) {
 return n.trailingSlash || (e = q(e), t = q(t)), n.leadingSlash || (e = un(e), t = un(t)), n.encoding || (e = W(e), t = W(t)), e === t
}
var bn = Symbol.for(`ufo:protocolRelative`);

function J(e = ``, t) {
 let n = e.match(/^[\s\0]*(blob:|data:|javascript:|vbscript:)(.*)/i);
 if (n) {
  let [, e, t = ``] = n;
  return {
   protocol: e.toLowerCase(),
   pathname: t,
   href: e + t,
   auth: ``,
   host: ``,
   search: ``,
   hash: ``
  }
 }
 if (!G(e, {
   acceptRelative: !0
  })) return t ? J(t + e) : xn(e);
 let [, r = ``, i, a = ``] = e.replace(/\\/g, `/`).match(/^[\s\0]*([\w+.-]{2,}:)?\/\/([^/@]+@)?(.*)/) || [], [, o = ``, s = ``] = a.match(/([^#/?]*)(.*)?/) || [];
 r === `file:` && (s = s.replace(/\/(?=[A-Za-z]:)/, ``));
 let {
  pathname: c,
  search: l,
  hash: u
 } = xn(s);
 return {
  protocol: r.toLowerCase(),
  auth: i ? i.slice(0, Math.max(0, i.length - 1)) : ``,
  host: o,
  pathname: c,
  search: l,
  hash: u,
  [bn]: !r
 }
}

function xn(e = ``) {
 let [t = ``, n = ``, r = ``] = (e.match(/([^#?]*)(\?[^#]*)?(#.*)?/) || []).splice(1);
 return {
  pathname: t,
  search: n,
  hash: r
 }
}

function Sn(e) {
 let t = e.pathname || ``,
  n = e.search ? (e.search.startsWith(`?`) ? `` : `?`) + e.search : ``,
  r = e.hash || ``,
  i = e.auth ? e.auth + `@` : ``,
  a = e.host || ``;
 return (e.protocol || e[bn] ? (e.protocol || ``) + `//` : ``) + i + a + t + n + r
}

function Cn(e) {
 if (typeof e != `object` || !e) return !1;
 let t = Object.getPrototypeOf(e);
 return t !== null && t !== Object.prototype && Object.getPrototypeOf(t) !== null || Symbol.iterator in e ? !1 : Symbol.toStringTag in e ? Object.prototype.toString.call(e) === `[object Module]` : !0
}

function wn(e, t, n = `.`, r) {
 if (!Cn(t)) return wn(e, {}, n, r);
 let i = {
  ...t
 };
 for (let t of Object.keys(e)) {
  if (t === `__proto__` || t === `constructor`) continue;
  let a = e[t];
  a != null && (r && r(i, t, a, n) || (i[t] = Array.isArray(a) && Array.isArray(i[t]) ? [...a, ...i[t]] : Cn(a) && Cn(i[t]) ? wn(a, i[t], (n ? `${n}.` : ``) + t.toString(), r) : a))
 }
 return i
}

function Tn(e) {
 return (...t) => t.reduce((t, n) => wn(t, n, ``, e), {})
}
var En = Tn();

function Dn(e, t) {
 try {
  return t in e
 } catch {
  return !1
 }
}
var On = class extends Error {
 static __h3_error__ = !0;
 statusCode = 500;
 fatal = !1;
 unhandled = !1;
 statusMessage;
 data;
 cause;
 constructor(e, t = {}) {
  super(e, t), t.cause && !this.cause && (this.cause = t.cause)
 }
 toJSON() {
  let e = {
   message: this.message,
   statusCode: Nn(this.statusCode, 500)
  };
  return this.statusMessage && (e.statusMessage = Mn(this.statusMessage)), this.data !== void 0 && (e.data = this.data), e
 }
};

function kn(e) {
 if (typeof e == `string`) return new On(e);
 if (An(e)) return e;
 let t = new On(e.message ?? e.statusMessage ?? ``, {
  cause: e.cause || e
 });
 if (Dn(e, `stack`)) try {
  Object.defineProperty(t, "stack", {
   get() {
    return e.stack
   }
  })
 } catch {
  try {
   t.stack = e.stack
  } catch {}
 }
 if (e.data && (t.data = e.data), e.statusCode ? t.statusCode = Nn(e.statusCode, t.statusCode) : e.status && (t.statusCode = Nn(e.status, t.statusCode)), e.statusMessage ? t.statusMessage = e.statusMessage : e.statusText && (t.statusMessage = e.statusText), t.statusMessage) {
  let e = t.statusMessage;
  Mn(t.statusMessage) !== e && console.warn("[h3] Please prefer using `message` for longer error messages instead of `statusMessage`. In the future, `statusMessage` will be sanitized by default.")
 }
 return e.fatal !== void 0 && (t.fatal = e.fatal), e.unhandled !== void 0 && (t.unhandled = e.unhandled), t
}

function An(e) {
 return e?.constructor?.__h3_error__ === !0
}
var jn = /[^\u0009\u0020-\u007E]/g;

function Mn(e = ``) {
 return e.replace(jn, ``)
}

function Nn(e, t = 200) {
 return !e || (typeof e == `string` && (e = Number.parseInt(e, 10)), e < 100 || e > 999) ? t : e
}
globalThis.Headers, globalThis.Response;
var Y = () => C()?.$router;

function Pn(e) {
 let t = e.scope,
  n = te();
 for (; n;) {
  if (n === t) return !0;
  n = n.parent
 }
 return !1
}
var Fn = (() => {
 if (ae()) {
  let e = c();
  if (!e || Pn(e)) return p(Mt, C()._route)
 }
 return C()._route
});

function In(e) {
 return e
}
var Ln = (e, t, n = {}) => {
  let r = C(),
   i = n.global || typeof e != `string`,
   a = typeof e == `string` ? t : e;
  if (!a) {
   H.NUXT_E2006({
    cause: e
   });
   return
  }
  i ? r._middleware.global.push(a) : r._middleware.named[e] = a
 },
 Rn = () => {
  try {
   if (C()._processingMiddleware) return !0
  } catch {
   return !1
  }
  return !1
 },
 zn = (e, t) => {
  e ||= `/`;
  let n = typeof e == `string` ? e : `path` in e ? Bn(e) : Y().resolve(e).href;
  if (t?.open) {
   let {
    protocol: e
   } = new URL(n, window.location.href);
   if (e && sn(e)) throw H.NUXT_E2002({
    toPath: n,
    protocol: e
   });
   let {
    target: r = `_blank`,
    windowFeatures: i = {}
   } = t.open, a = [];
   for (let [e, t] of Object.entries(i)) t !== void 0 && a.push(`${e.toLowerCase()}=${t}`);
   return open(n, r, a.join(`, `)), Promise.resolve()
  }
  let r = G(n, {
    acceptRelative: !0
   }),
   i = t?.external || r;
  if (i) {
   if (!t?.external) throw H.NUXT_E2001({
    toPath: n
   });
   let {
    protocol: e
   } = new URL(n, window.location.href);
   if (e && sn(e)) throw H.NUXT_E2002({
    toPath: n,
    protocol: e
   })
  }
  let a = Rn();
  if (!i && a) {
   if (t?.replace) {
    if (typeof e == `string`) {
     let {
      pathname: t,
      search: n,
      hash: r
     } = J(e);
     return {
      path: t,
      ...n && {
       query: Zt(n)
      },
      ...r && {
       hash: r
      },
      replace: !0
     }
    }
    return {
     ...e,
     replace: !0
    }
   }
   return e
  }
  let o = Y(),
   s = C();
  if (i) return s._scope.stop(), t?.replace ? location.replace(n) : location.href = n, a ? s.isHydrating ? new Promise(() => {}) : !1 : Promise.resolve();
  let c = typeof e == `string` ? Vn(e) : e;
  return t?.replace ? o.replace(c) : o.push(c)
 };

function Bn(e) {
 return pn(e.path || ``, e.query || {}) + (e.hash || ``)
}

function Vn(e) {
 let t = J(e);
 return qt(Jt(t.pathname)) + t.search + t.hash
}
var Hn = `__nuxt_error`,
 Un = () => ue(C().payload, `error`),
 Wn = e => {
  let t = Yn(e);
  try {
   let e = Un();
   C().hooks.callHook(`app:error`, t), e.value ||= t
  } catch {
   throw t
  }
  return t
 },
 Gn = (e, t) => {
  let n = e.callHook(`app:error`, Yn(t));
  return x.NUXT_E1012({
   userAgent: navigator.userAgent,
   cause: t
  }), n
 },
 Kn = async (e, t) => {
  if (kt(navigator.userAgent)) {
   await Gn(e, t);
   return
  }
  await e.runWithContext(() => Wn(t))
 }, qn = async (e = {}) => {
  let t = C(),
   n = Un();
  t.callHook(`app:error:cleared`, e), e.redirect && await Y().replace(e.redirect), n.value = void 0
 }, Jn = e => !!e && typeof e == `object` && `__nuxt_error` in e, Yn = e => {
  typeof e != `string` && e.statusText && (e.message ??= e.statusText);
  let t = kn(e);
  return Object.defineProperty(t, Hn, {
   value: !0,
   configurable: !1,
   writable: !1
  }), Object.defineProperty(t, "status", {
   get: () => t.statusCode,
   configurable: !0
  }), Object.defineProperty(t, "statusText", {
   get: () => t.statusMessage,
   configurable: !0
  }), t
 }, Xn = e => e.startsWith(`/`);

function Zn(e) {
 return typeof e == `object` || `displayName` in e || `props` in e || `__vccOpts` in e
}

function Qn(e) {
 return e.__esModule || e[Symbol.toStringTag] === `Module` || e.default && Zn(e.default)
}
var $n = Object.assign;

function er(e, t) {
 let n = {};
 for (let r in t) {
  let i = t[r];
  n[r] = X(i) ? i.map(e) : e(i)
 }
 return n
}
var tr = () => {},
 X = Array.isArray;

function nr(e, t) {
 let n = {};
 for (let r in e) n[r] = r in t ? t[r] : e[r];
 return n
}
var rr = Symbol(``);

function ir(e, t) {
 return $n(Error(), {
  type: e,
  [rr]: !0
 }, t)
}

function ar(e, t) {
 return e instanceof Error && rr in e && (t == null || !!(e.type & t))
}
var or = Symbol(``),
 sr = Symbol(``),
 cr = Symbol(``),
 lr = Symbol(``),
 ur = Symbol(``);

function dr(e) {
 return p(lr)
}
var fr = typeof document < `u`,
 pr = /#/g,
 mr = /&/g,
 hr = /\//g,
 gr = /=/g,
 _r = /\?/g,
 vr = /\+/g,
 yr = /%5B/g,
 br = /%5D/g,
 xr = /%5E/g,
 Sr = /%60/g,
 Cr = /%7B/g,
 wr = /%7C/g,
 Tr = /%7D/g,
 Er = /%20/g;

function Dr(e) {
 return e == null ? `` : encodeURI(`` + e).replace(wr, `|`).replace(yr, `[`).replace(br, `]`)
}

function Or(e) {
 return Dr(e).replace(Cr, `{`).replace(Tr, `}`).replace(xr, `^`)
}

function kr(e) {
 return Dr(e).replace(vr, `%2B`).replace(Er, `+`).replace(pr, `%23`).replace(mr, `%26`).replace(Sr, "`").replace(Cr, `{`).replace(Tr, `}`).replace(xr, `^`)
}

function Ar(e) {
 return kr(e).replace(gr, `%3D`)
}

function jr(e) {
 return Dr(e).replace(pr, `%23`).replace(_r, `%3F`)
}

function Mr(e) {
 return jr(e).replace(hr, `%2F`)
}

function Z(e) {
 if (e == null) return null;
 try {
  return decodeURIComponent(`` + e)
 } catch {}
 return `` + e
}
var Nr = /\/$/,
 Pr = e => e.replace(Nr, ``);

function Fr(e, t, n = `/`) {
 let r, i = {},
  a = ``,
  o = ``,
  s = t.indexOf(`#`),
  c = t.indexOf(`?`);
 return c = s >= 0 && c > s ? -1 : c, c >= 0 && (r = t.slice(0, c), a = t.slice(c, s > 0 ? s : t.length), i = e(a.slice(1))), s >= 0 && (r ||= t.slice(0, s), o = t.slice(s, t.length)), r = Hr(r ?? t, n), {
  fullPath: r + a + o,
  path: r,
  query: i,
  hash: Z(o)
 }
}

function Ir(e, t) {
 let n = t.query ? e(t.query) : ``;
 return t.path + (n && `?`) + n + (t.hash || ``)
}

function Lr(e, t) {
 return !t || !e.toLowerCase().startsWith(t.toLowerCase()) ? e : e.slice(t.length) || `/`
}

function Rr(e, t, n) {
 let r = t.matched.length - 1,
  i = n.matched.length - 1;
 return r > -1 && r === i && Q(t.matched[r], n.matched[i]) && zr(t.params, n.params) && e(t.query) === e(n.query) && t.hash === n.hash
}

function Q(e, t) {
 return (e.aliasOf || e) === (t.aliasOf || t)
}

function zr(e, t) {
 if (Object.keys(e).length !== Object.keys(t).length) return !1;
 for (var n in e)
  if (!Br(e[n], t[n])) return !1;
 return !0
}

function Br(e, t) {
 return X(e) ? Vr(e, t) : X(t) ? Vr(t, e) : (e && e.valueOf()) === (t && t.valueOf())
}

function Vr(e, t) {
 return X(t) ? e.length === t.length && e.every((e, n) => e === t[n]) : e.length === 1 && e[0] === t
}

function Hr(e, t) {
 if (Xn(e)) return e;
 if (!e) return t;
 let n = t.split(`/`),
  r = e.split(`/`),
  i = r[r.length - 1];
 (i === `..` || i === `.`) && r.push(``);
 let a = n.length - 1,
  o, s;
 for (o = 0; o < r.length; o++)
  if (s = r[o], s !== `.`) {
   if (s === `..`) a > 1 && a--;
   else break
  } return n.slice(0, a).join(`/`) + `/` + r.slice(o).join(`/`)
}
var Ur = {
 path: `/`,
 name: void 0,
 params: {},
 query: {},
 hash: ``,
 fullPath: `/`,
 matched: [],
 meta: {},
 redirectedFrom: void 0
};

function Wr(e) {
 if (!e) {
  if (fr) {
   let t = document.querySelector(`base`);
   e = t && t.getAttribute(`href`) || `/`, e = e.replace(/^\w+:\/\/[^/]+/, ``)
  } else e = `/`
 }
 return e[0] !== `/` && e[0] !== `#` && (e = `/` + e), Pr(e)
}
var Gr = /^[^#]+#/;

function Kr(e, t) {
 return e.replace(Gr, `#`) + t
}

function qr(e, t) {
 let n = document.documentElement.getBoundingClientRect(),
  r = e.getBoundingClientRect();
 return {
  behavior: t.behavior,
  left: r.left - n.left - (t.left || 0),
  top: r.top - n.top - (t.top || 0)
 }
}
var Jr = () => history.scrollRestoration === `manual` ? {
 left: window.scrollX,
 top: window.scrollY
} : null;

function Yr(e) {
 let t;
 if (`el` in e) {
  let n = e.el,
   r = typeof n == `string` && n.startsWith(`#`),
   i = typeof n == `string` ? r ? document.getElementById(n.slice(1)) : document.querySelector(n) : n;
  if (!i) return;
  t = qr(i, e)
 } else t = e;
 `scrollBehavior` in document.documentElement.style ? window.scrollTo(t) : window.scrollTo(t.left == null ? window.scrollX : t.left, t.top == null ? window.scrollY : t.top)
}

function Xr(e, t) {
 return (history.state ? history.state.position - t : -1) + e
}
var Zr = new Map;

function Qr(e) {
 Zr.set(e, Jr())
}

function $r(e) {
 let t = Zr.get(e);
 return Zr.delete(e), t
}

function ei(e) {
 return typeof e == `string` || e && typeof e == `object`
}

function ti(e) {
 return typeof e == `string` || typeof e == `symbol`
}

function ni(e) {
 let t = {};
 if (e === `` || e === `?`) return t;
 let n = (e[0] === `?` ? e.slice(1) : e).split(`&`);
 for (let e = 0; e < n.length; ++e) {
  let r = n[e].replace(vr, ` `),
   i = r.indexOf(`=`),
   a = Z(i < 0 ? r : r.slice(0, i)),
   o = i < 0 ? null : Z(r.slice(i + 1));
  if (a in t) {
   let e = t[a];
   X(e) || (e = t[a] = [e]), e.push(o)
  } else t[a] = o
 }
 return t
}

function ri(e) {
 let t = ``;
 for (let n in e) {
  let r = e[n];
  if (n = Ar(n), r == null) {
   r !== void 0 && (t += (t.length ? `&` : ``) + n);
   continue
  }(X(r) ? r.map(e => e && kr(e)) : [r && kr(r)]).forEach(e => {
   e !== void 0 && (t += (t.length ? `&` : ``) + n, e != null && (t += `=` + e))
  })
 }
 return t
}

function ii(e) {
 let t = {};
 for (let n in e) {
  let r = e[n];
  r !== void 0 && (t[n] = X(r) ? r.map(e => e == null ? null : `` + e) : r == null ? r : `` + r)
 }
 return t
}

function ai() {
 let e = [];

 function t(t) {
  return e.push(t), () => {
   let n = e.indexOf(t);
   n > -1 && e.splice(n, 1)
  }
 }

 function n() {
  e = []
 }
 return {
  add: t,
  list: () => e.slice(),
  reset: n
 }
}

function oi(e, t, n) {
 let r = e.value;
 if (!r) return;
 let i = r,
  a = () => {
   i[t].delete(n)
  };
 se(a), S(a), de(() => {
  let r = e.value;
  r && (i = r), i[t].add(n)
 }), i[t].add(n)
}

function si(e) {
 oi(p(or, {}), `leaveGuards`, e)
}

function ci(e, t, n, r, i, a = e => e()) {
 let o = r && (r.enterCallbacks[i] = r.enterCallbacks[i] || []);
 return () => new Promise((s, c) => {
  let l = e => {
    e === !1 ? c(ir(4, {
     from: n,
     to: t
    })) : e instanceof Error ? c(e) : ei(e) ? c(ir(2, {
     from: t,
     to: e
    })) : (o && r.enterCallbacks[i] === o && typeof e == `function` && o.push(e), s())
   },
   u = a(() => e.call(r && r.instances[i], t, n, l)),
   d = Promise.resolve(u);
  e.length < 3 && (d = d.then(l)), d.catch(e => c(e))
 })
}

function li(e, t, n, r, i = e => e()) {
 let a = [];
 for (let o of e)
  for (let e in o.components) {
   let s = o.components[e];
   if (t === `beforeRouteEnter` || o.instances[e]) {
    if (Zn(s)) {
     let c = (s.__vccOpts || s)[t];
     c && a.push(ci(c, n, r, o, e, i))
    } else {
     let c = s();
     a.push(() => c.then(a => {
      if (!a) throw Error(`Couldn't resolve component "${e}" at "${o.path}"`);
      let s = Qn(a) ? a.default : a;
      o.mods[e] = a, o.components[e] = s;
      let c = (s.__vccOpts || s)[t];
      return c && ci(c, n, r, o, e, i)()
     }))
    }
   }
  }
 return a
}

function ui(e, t) {
 let n = [],
  r = [],
  i = [],
  a = Math.max(t.matched.length, e.matched.length);
 for (let o = 0; o < a; o++) {
  let a = t.matched[o];
  a && (e.matched.find(e => Q(e, a)) ? r.push(a) : n.push(a));
  let s = e.matched[o];
  s && (t.matched.find(e => Q(e, s)) || i.push(s))
 }
 return [n, r, i]
}
var di = (e, t) => ({
  default: () => e ? v(we, e === !0 ? {} : e, t) : t.default?.()
 }),
 fi = /(:\w+)\([^)]+\)/g,
 pi = /(:\w+)[?+*]/g,
 mi = /:\w+/g;

function hi(e) {
 let t = e?.meta.key ?? e.path.replace(fi, `$1`).replace(pi, `$1`).replace(mi, t => e.params[t.slice(1)]?.toString() || ``);
 return typeof t == `function` ? t(e) : t
}

function gi(e, t) {
 return e === t || t === Ur ? !1 : hi(e) !== hi(t) || !e.matched.every((e, n) => e.components && e.components.default === t.matched[n]?.components?.default)
}
var _i = /^[a-z][a-z0-9-]*$/i;

function vi(e, t) {
 return e && _i.test(e) ? e : t
}

function yi(e, t = !1) {
 if (e) {
  if (e.nodeName === `#comment` && e.nodeValue === `[`) return bi(e, [], t);
  if (t) {
   let t = e.cloneNode(!0);
   return t.querySelectorAll(`[data-island-slot]`).forEach(e => {
    e.innerHTML = ``
   }), [t.outerHTML]
  }
  return [e.outerHTML]
 }
}

function bi(e, t = [], n = !1) {
 if (e && e.nodeName) {
  if (Ci(e)) return t;
  if (!Si(e)) {
   let r = e.cloneNode(!0);
   n && r.querySelectorAll?.(`[data-island-slot]`).forEach(e => {
    e.innerHTML = ``
   }), t.push(r.outerHTML)
  }
  bi(e.nextSibling, t, n)
 }
 return t
}

function xi(e, t) {
 let n = e ? yi(e) : t ? [t] : void 0;
 return n ? ne(n.join(``), n.length) : v(`div`)
}

function Si(e) {
 return e.nodeName === `#comment` && e.nodeValue === `[`
}

function Ci(e) {
 return e.nodeName === `#comment` && e.nodeValue === `]`
}

function wi(e) {
 return Array.isArray(e) ? e : [e]
}

function Ti(e) {
 let t = [];
 for (let n of e) n && t.push({
  ...n,
  onAfterLeave: n.onAfterLeave ? wi(n.onAfterLeave) : void 0,
  onBeforeLeave: n.onBeforeLeave ? wi(n.onBeforeLeave) : void 0
 });
 return En(...t)
}
var $ = globalThis.requestIdleCallback || (e => {
  let t = Date.now(),
   n = {
    didTimeout: !1,
    timeRemaining: () => Math.max(0, 50 - (Date.now() - t))
   };
  return setTimeout(() => {
   e(n)
  }, 1)
 }),
 Ei = globalThis.cancelIdleCallback || (e => {
  clearTimeout(e)
 }),
 Di = e => {
  let t = C();
  t.isHydrating ? t.hooks.hookOnce(`app:suspense:resolve`, () => {
   $(() => e())
  }) : $(() => e())
 };
export {
 Yn as $, Qr as A, kt as At, X as B, zr as C, q as Ct, si as D, At as Dt, ii as E, H as Et, ai as F, ut as Ft, lr as G, or as H, er as I, Re as It, dr as J, cr as K, $n as L, yt as Lt, ri as M, wt as Mt, Ir as N, Tt as Nt, ni as O, jt as Ot, Lr as P, dt as Pt, qn as Q, ir as R, _t as Rt, Rr as S, pn as St, Wr as T, K as Tt, nr as U, ar as V, tr as W, Gn as X, sr as Y, Kn as Z, $r as _, gn as _t, di as a, Vn as at, fr as b, J as bt, vi as c, Fn as ct, Kr as d, En as dt, Jn as et, Z as f, G as ft, li as g, _n as gt, ui as h, sn as ht, Ti as i, In as it, Yr as j, we as jt, Fr as k, Mt as kt, Ur as l, Y as lt, Mr as m, vn as mt, Ei as n, Un as nt, xi as o, zn as ot, Or as p, yn as pt, ur as q, $ as r, Ln as rt, gi as s, Bn as st, Di as t, Wn as tt, Jr as u, Tn as ut, Xr as v, xn as vt, Q as w, fn as wt, ti as x, dn as xt, ci as y, Zt as yt, Xn as z
};