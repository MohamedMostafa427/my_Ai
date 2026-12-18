import {
 At as e,
 B as t,
 C as n,
 Dt as r,
 Et as i,
 F as a,
 I as o,
 J as s,
 Kt as c,
 Nt as l,
 Pt as u,
 Q as d,
 S as f,
 St as p,
 Tt as m,
 X as h,
 _ as g,
 an as _,
 bt as v,
 cn as y,
 ct as b,
 dt as x,
 g as S,
 gt as C,
 jt as w,
 n as T,
 on as E,
 q as D,
 qt as O,
 rt as ee,
 sn as te,
 st as ne,
 tt as re,
 ut as ie,
 wt as ae
} from "./Bz8yU5al.js";
import {
 $ as oe,
 Ct as se,
 St as ce,
 Tt as le,
 _t as ue,
 c as de,
 ft as k,
 gt as fe,
 lt as pe,
 o as me,
 vt as he,
 xt as ge,
 yt as _e
} from "./DSxfzGzR.js";
var ve = /"(?:_|\\u0{2}5[Ff]){2}(?:p|\\u0{2}70)(?:r|\\u0{2}72)(?:o|\\u0{2}6[Ff])(?:t|\\u0{2}74)(?:o|\\u0{2}6[Ff])(?:_|\\u0{2}5[Ff]){2}"\s*:/,
 ye = /"(?:c|\\u0063)(?:o|\\u006[Ff])(?:n|\\u006[Ee])(?:s|\\u0073)(?:t|\\u0074)(?:r|\\u0072)(?:u|\\u0075)(?:c|\\u0063)(?:t|\\u0074)(?:o|\\u006[Ff])(?:r|\\u0072)"\s*:/,
 be = /^\s*["[{]|^\s*-?\d{1,16}(\.\d{1,17})?([Ee][+-]?\d+)?\s*$/;

function xe(e, t) {
 if (e === `__proto__` || e === `constructor` && t && typeof t == `object` && `prototype` in t) {
  Se(e);
  return
 }
 return t
}

function Se(e) {
 console.warn(`[destr] Dropping "${e}" key to prevent prototype pollution.`)
}

function Ce(e, t = {}) {
 if (typeof e != `string`) return e;
 if (e[0] === `"` && e[e.length - 1] === `"` && e.indexOf(`\\`) === -1) return e.slice(1, -1);
 let n = e.trim();
 if (n.length <= 9) switch (n.toLowerCase()) {
  case `true`:
   return !0;
  case `false`:
   return !1;
  case `undefined`:
   return;
  case `null`:
   return null;
  case `nan`:
   return NaN;
  case `infinity`:
   return 1 / 0;
  case `-infinity`:
   return -1 / 0
 }
 if (!be.test(e)) {
  if (t.strict) throw SyntaxError(`[destr] Invalid JSON`);
  return e
 }
 try {
  if (ve.test(e) || ye.test(e)) {
   if (t.strict) throw Error(`[destr] Possible prototype pollution`);
   return JSON.parse(e, xe)
  }
  return JSON.parse(e)
 } catch (n) {
  if (t.strict) throw n;
  return e
 }
}
var we = class extends Error {
 constructor(e, t) {
  super(e, t), this.name = `FetchError`, t?.cause && !this.cause && (this.cause = t.cause)
 }
};

function Te(e) {
 let t = e.error?.message || e.error?.toString() || ``,
  n = e.request?.method || e.options?.method || `GET`,
  r = e.request?.url || String(e.request) || `/`,
  i = new we(`${`[${n}] ${JSON.stringify(r)}`}: ${e.response?`${e.response.status} ${e.response.statusText}`:`<no response>`}${t?` ${t}`:``}`, e.error ? {
   cause: e.error
  } : void 0);
 for (let t of [`request`, `options`, `response`]) Object.defineProperty(i, t, {
  get() {
   return e[t]
  }
 });
 for (let [t, n] of [
   [`data`, `_data`],
   [`status`, `status`],
   [`statusCode`, `status`],
   [`statusText`, `statusText`],
   [`statusMessage`, `statusText`]
  ]) Object.defineProperty(i, t, {
  get() {
   return e.response && e.response[n]
  }
 });
 return i
}
var Ee = new Set(Object.freeze([`PATCH`, `POST`, `PUT`, `DELETE`]));

function De(e = `GET`) {
 return Ee.has(e.toUpperCase())
}

function Oe(e) {
 if (e === void 0) return !1;
 let t = typeof e;
 return t === `string` || t === `number` || t === `boolean` || t === null ? !0 : t === `object` ? Array.isArray(e) ? !0 : e.buffer || e instanceof FormData || e instanceof URLSearchParams ? !1 : e.constructor && e.constructor.name === `Object` || typeof e.toJSON == `function` : !1
}
var ke = new Set([`image/svg`, `application/xml`, `application/xhtml`, `application/html`]),
 Ae = /^application\/(?:[\w!#$%&*.^`~-]*\+)?json(;.+)?$/i;

function je(e = ``) {
 if (!e) return `json`;
 let t = e.split(`;`).shift() || ``;
 return Ae.test(t) ? `json` : t === `text/event-stream` ? `stream` : ke.has(t) || t.startsWith(`text/`) ? `text` : `blob`
}

function Me(e, t, n, r) {
 let i = Ne(t?.headers ?? e?.headers, n?.headers, r),
  a;
 return (n?.query || n?.params || t?.params || t?.query) && (a = {
  ...n?.params,
  ...n?.query,
  ...t?.params,
  ...t?.query
 }), {
  ...n,
  ...t,
  query: a,
  params: a,
  headers: i
 }
}

function Ne(e, t, n) {
 if (!t) return new n(e);
 let r = new n(t);
 if (e)
  for (let [t, i] of Symbol.iterator in e || Array.isArray(e) ? e : new n(e)) r.set(t, i);
 return r
}
async function A(e, t) {
 if (t) {
  if (Array.isArray(t))
   for (let n of t) await n(e);
  else await t(e)
 }
}
var Pe = new Set([408, 409, 425, 429, 500, 502, 503, 504]),
 Fe = new Set([101, 204, 205, 304]);

function Ie(e = {}) {
 let {
  fetch: t = globalThis.fetch,
  Headers: n = globalThis.Headers,
  AbortController: r = globalThis.AbortController
 } = e;
 async function i(e) {
  let t = e.error && e.error.name === `AbortError` && !e.options.timeout || !1;
  if (e.options.retry !== !1 && !t) {
   let t;
   t = typeof e.options.retry == `number` ? e.options.retry : +!De(e.options.method);
   let n = e.response && e.response.status || 500;
   if (t > 0 && (Array.isArray(e.options.retryStatusCodes) ? e.options.retryStatusCodes.includes(n) : Pe.has(n))) {
    let n = typeof e.options.retryDelay == `function` ? e.options.retryDelay(e) : e.options.retryDelay || 0;
    return n > 0 && await new Promise(e => setTimeout(e, n)), a(e.request, {
     ...e.options,
     retry: t - 1
    })
   }
  }
  let n = Te(e);
  throw Error.captureStackTrace && Error.captureStackTrace(n, a), n
 }
 let a = async function(a, o = {}) {
  let s = {
   request: a,
   options: Me(a, o, e.defaults, n),
   response: void 0,
   error: void 0
  };
  if (s.options.method && (s.options.method = s.options.method.toUpperCase()), s.options.onRequest && (await A(s, s.options.onRequest), s.options.headers instanceof n || (s.options.headers = new n(s.options.headers || {}))), typeof s.request == `string` && (s.options.baseURL && (s.request = ge(s.request, s.options.baseURL)), s.options.query && (s.request = ce(s.request, s.options.query), delete s.options.query), `query` in s.options && delete s.options.query, `params` in s.options && delete s.options.params), s.options.body && De(s.options.method)) {
   if (Oe(s.options.body)) {
    let e = s.options.headers.get(`content-type`);
    typeof s.options.body != `string` && (s.options.body = e === `application/x-www-form-urlencoded` ? new URLSearchParams(s.options.body).toString() : JSON.stringify(s.options.body)), e || s.options.headers.set(`content-type`, `application/json`), s.options.headers.has(`accept`) || s.options.headers.set(`accept`, `application/json`)
   } else(`pipeTo` in s.options.body && typeof s.options.body.pipeTo == `function` || typeof s.options.body.pipe == `function`) && (`duplex` in s.options || (s.options.duplex = `half`))
  }
  let c;
  if (!s.options.signal && s.options.timeout) {
   let e = new r;
   c = setTimeout(() => {
    let t = Error(`[TimeoutError]: The operation was aborted due to timeout`);
    t.name = `TimeoutError`, t.code = 23, e.abort(t)
   }, s.options.timeout), s.options.signal = e.signal
  }
  try {
   s.response = await t(s.request, s.options)
  } catch (e) {
   return s.error = e, s.options.onRequestError && await A(s, s.options.onRequestError), await i(s)
  } finally {
   c && clearTimeout(c)
  }
  if ((s.response.body || s.response._bodyInit) && !Fe.has(s.response.status) && s.options.method !== `HEAD`) {
   let e = (s.options.parseResponse ? `json` : s.options.responseType) || je(s.response.headers.get(`content-type`) || ``);
   switch (e) {
    case `json`: {
     let e = await s.response.text(),
      t = s.options.parseResponse || Ce;
     s.response._data = t(e);
     break
    }
    case `stream`:
     s.response._data = s.response.body || s.response._bodyInit;
     break;
    default:
     s.response._data = await s.response[e]()
   }
  }
  return s.options.onResponse && await A(s, s.options.onResponse), !s.options.ignoreResponseError && s.response.status >= 400 && s.response.status < 600 ? (s.options.onResponseError && await A(s, s.options.onResponseError), await i(s)) : s.response
 }, o = async function(e, t) {
  return (await a(e, t))._data
 };
 return o.raw = a, o.native = (...e) => t(...e), o.create = (t = {}, n = {}) => Ie({
  ...e,
  ...n,
  defaults: {
   ...e.defaults,
   ...n.defaults,
   ...t
  }
 }), o
}
var j = (function() {
  if (typeof globalThis < `u`) return globalThis;
  if (typeof self < `u`) return self;
  if (typeof window < `u`) return window;
  if (typeof global < `u`) return global;
  throw Error(`unable to locate global object`)
 })(),
 Le = j.fetch ? (...e) => j.fetch(...e) : () => Promise.reject(Error(`[ofetch] global.fetch is not supported!`)),
 Re = j.Headers,
 ze = j.AbortController,
 Be = Ie({
  fetch: Le,
  Headers: Re,
  AbortController: ze
 }),
 Ve = () => window?.__NUXT__?.config || window?.useNuxtApp?.().payload?.config,
 He = () => Ve().app,
 Ue = () => He().baseURL,
 We = () => He().buildAssetsDir,
 Ge = (...e) => fe(Ke(), We(), ...e),
 Ke = (...e) => {
  let t = He(),
   n = t.cdnURL || t.baseURL;
  return e.length ? fe(n, ...e) : n
 };
globalThis.__buildAssetsURL = Ge, globalThis.__publicAssetsURL = Ke, globalThis.$fetch || (globalThis.$fetch = Be.create({
 baseURL: Ue()
}));
var qe = globalThis.$fetch,
 Je = y({
  docsBase: E,
  reporters: te
 });

function Ye(e) {}

function Xe(e) {}

function M(e) {
 if (typeof e != `object`) return e;
 var t, n, r = Object.prototype.toString.call(e);
 if (r === `[object Object]`) {
  if (e.constructor !== Object && typeof e.constructor == `function`)
   for (t in n = new e.constructor, e) e.hasOwnProperty(t) && n[t] !== e[t] && (n[t] = M(e[t]));
  else
   for (t in n = {}, e) t === `__proto__` ? Object.defineProperty(n, t, {
    value: M(e[t]),
    configurable: !0,
    enumerable: !0,
    writable: !0
   }) : n[t] = M(e[t]);
  return n
 }
 if (r === `[object Array]`) {
  for (t = e.length, n = Array(t); t--;) n[t] = M(e[t]);
  return n
 }
 return r === `[object Set]` ? (n = new Set, e.forEach(function(e) {
  n.add(M(e))
 }), n) : r === `[object Map]` ? (n = new Map, e.forEach(function(e, t) {
  n.set(M(t), M(e))
 }), n) : r === `[object Date]` ? new Date(+e) : r === `[object RegExp]` ? (n = new RegExp(e.source, e.flags), n.lastIndex = e.lastIndex, n) : r === `[object DataView]` ? new e.constructor(M(e.buffer)) : r === `[object ArrayBuffer]` ? e.slice(0) : r.slice(-6) === `Array]` ? new e.constructor(e) : e
}
var Ze = 3456e4;

function Qe(e, t, n) {
 let r = e.indexOf(`;`, t);
 return r === -1 ? n : r
}

function $e(e, t, n) {
 let r = e.indexOf(`=`, t);
 return r < n ? r : -1
}

function et(e, t, n) {
 if (t === n) return ``;
 let r = t,
  i = n;
 do {
  let t = e.charCodeAt(r);
  if (t !== 32 && t !== 9) break
 } while (++r < i);
 for (; i > r;) {
  let t = e.charCodeAt(i - 1);
  if (t !== 32 && t !== 9) break;
  i--
 }
 return e.slice(r, i)
}
var tt = (() => {
 let e = function() {};
 return e.prototype = Object.create(null), e
})();

function nt(e, t) {
 let n = new tt,
  r = e.length;
 if (r < 2) return n;
 let i = t?.decode || rt,
  a = t?.allowMultiple || !1,
  o = 0;
 do {
  let s = $e(e, o, r);
  if (s === -1) break;
  let c = Qe(e, o, r);
  if (s > c) {
   o = e.lastIndexOf(`;`, s - 1) + 1;
   continue
  }
  let l = et(e, o, s);
  if (t?.filter && !t.filter(l)) {
   o = c + 1;
   continue
  }
  let u = i(et(e, s + 1, c));
  if (a) {
   let e = n[l];
   e === void 0 ? n[l] = u : Array.isArray(e) ? e.push(u) : n[l] = [e, u]
  } else n[l] === void 0 && (n[l] = u);
  o = c + 1
 } while (o < r);
 return n
}

function rt(e) {
 if (!e.includes(`%`)) return e;
 try {
  return decodeURIComponent(e)
 } catch {
  return e
 }
}
var it = /^[\u0021-\u003A\u003C\u003E-\u007E]+$/,
 at = /^[\u0021-\u003A\u003C-\u007E]*$/,
 ot = /^([.]?[a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?)([.][a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?)*$/i,
 st = /^[\u0020-\u003A\u003C-\u007E]*$/,
 ct = Object.prototype.toString;

function lt(e, t, n) {
 let r = typeof e == `object` && !!e,
  i = r ? t : n,
  a = i?.stringify || JSON.stringify,
  o = r ? e : {
   ...n,
   name: e,
   value: t == null ? `` : typeof t == `string` ? t : a(t)
  },
  s = i?.encode || encodeURIComponent;
 if (!it.test(o.name)) throw TypeError(`argument name is invalid: ${o.name}`);
 let c = o.value ? s(o.value) : ``;
 if (!at.test(c)) throw TypeError(`argument val is invalid: ${o.value}`);
 if (!o.secure) {
  if (o.partitioned) throw TypeError(`Partitioned cookies must have the Secure attribute`);
  if (o.sameSite && String(o.sameSite).toLowerCase() === `none`) throw TypeError(`SameSite=None cookies must have the Secure attribute`);
  if (o.name.length > 9 && o.name.charCodeAt(0) === 95 && o.name.charCodeAt(1) === 95) {
   let e = o.name.toLowerCase();
   if (e.startsWith(`__secure-`) || e.startsWith(`__host-`)) throw TypeError(`${o.name} cookies must have the Secure attribute`)
  }
 }
 if (o.name.length > 7 && o.name.charCodeAt(0) === 95 && o.name.charCodeAt(1) === 95 && o.name.toLowerCase().startsWith(`__host-`)) {
  if (o.path !== `/`) throw TypeError(`__Host- cookies must have Path=/`);
  if (o.domain) throw TypeError(`__Host- cookies must not have a Domain attribute`)
 }
 let l = o.name + `=` + c;
 if (o.maxAge !== void 0) {
  if (!Number.isInteger(o.maxAge)) throw TypeError(`option maxAge is invalid: ${o.maxAge}`);
  l += `; Max-Age=` + Math.max(0, Math.min(o.maxAge, Ze))
 }
 if (o.domain) {
  if (!ot.test(o.domain)) throw TypeError(`option domain is invalid: ${o.domain}`);
  l += `; Domain=` + o.domain
 }
 if (o.path) {
  if (!st.test(o.path)) throw TypeError(`option path is invalid: ${o.path}`);
  l += `; Path=` + o.path
 }
 if (o.expires) {
  if (!ut(o.expires) || !Number.isFinite(o.expires.valueOf())) throw TypeError(`option expires is invalid: ${o.expires}`);
  l += `; Expires=` + o.expires.toUTCString()
 }
 if (o.httpOnly && (l += `; HttpOnly`), o.secure && (l += `; Secure`), o.partitioned && (l += `; Partitioned`), o.priority) switch (typeof o.priority == `string` ? o.priority.toLowerCase() : void 0) {
  case `low`:
   l += `; Priority=Low`;
   break;
  case `medium`:
   l += `; Priority=Medium`;
   break;
  case `high`:
   l += `; Priority=High`;
   break;
  default:
   throw TypeError(`option priority is invalid: ${o.priority}`)
 }
 if (o.sameSite) switch (typeof o.sameSite == `string` ? o.sameSite.toLowerCase() : o.sameSite) {
  case !0:
  case `strict`:
   l += `; SameSite=Strict`;
   break;
  case `lax`:
   l += `; SameSite=Lax`;
   break;
  case `none`:
   l += `; SameSite=None`;
   break;
  default:
   throw TypeError(`option sameSite is invalid: ${o.sameSite}`)
 }
 return l
}

function ut(e) {
 return ct.call(e) === `[object Date]`
}

function dt(e) {
 return typeof e == `string` ? `'${e}'` : new mt().serialize(e)
}
var ft = ` _-,;:!?.'"()[]{}@*/\\&#%\`^+<=>|~$0123456789abcdefghijklmnopqrstuvwxyz`,
 N = (function() {
  let e = new Uint8Array(128);
  for (let t = 0; t < 69; t++) e[ft.charCodeAt(t)] = t + 1;
  for (let t = 65; t <= 90; t++) e[t] = e[t + 32];
  return e
 })();

function pt(e, t) {
 if (e === t) return 0;
 let n = Math.min(e.length, t.length),
  r = 0;
 for (let i = 0; i < n; i++) {
  let n = e.charCodeAt(i),
   a = t.charCodeAt(i);
  if (n === a) continue;
  let o = n < 128 && N[n] ? N[n] : n + 128,
   s = a < 128 && N[a] ? N[a] : a + 128;
  if (o !== s) return o < s ? -1 : 1;
  r === 0 && (r = n > a ? -1 : 1)
 }
 return e.length === t.length ? r : e.length < t.length ? -1 : 1
}
var mt = (function() {
 class e {
  #e = new Map;
  compare(e, t) {
   let n = typeof e,
    r = typeof t;
   return n === `string` && r === `string` ? pt(e, t) : n === `number` && r === `number` ? e - t : pt(this.serialize(e, !0), this.serialize(t, !0))
  }
  serialize(e, t) {
   if (e === null) return `null`;
   switch (typeof e) {
    case `string`:
     return t ? e : `'${e}'`;
    case `bigint`:
     return `${e}n`;
    case `object`:
     return this.$object(e);
    case `function`:
     return this.$function(e)
   }
   return String(e)
  }
  serializeObject(e) {
   let t = Object.prototype.toString.call(e);
   if (t !== `[object Object]`) return this.serializeBuiltInType(t.length < 10 ? `unknown:${t}` : t.slice(8, -1), e);
   let n = e.constructor,
    r = n === Object || n === void 0 ? `` : n.name;
   if (r !== `` && globalThis[r] === n) return this.serializeBuiltInType(r, e);
   if (`toJSON` in e && typeof e.toJSON == `function`) {
    let t = e.toJSON();
    return r + (typeof t == `object` && t ? this.$object(t) : `(${this.serialize(t)})`)
   }
   let i = Object.keys(e).sort(pt),
    a = `${r}{`;
   for (let t = 0; t < i.length; t++) {
    let n = i[t];
    a += `${n}:${this.serialize(e[n])}`, t < i.length - 1 && (a += `,`)
   }
   return a + `}`
  }
  serializeBuiltInType(e, t) {
   let n = this[`$` + e];
   if (n) return n.call(this, t);
   if (typeof t.entries == `function`) return this.serializeObjectEntries(e, t.entries());
   throw Error(`Cannot serialize ${e}`)
  }
  serializeObjectEntries(e, t) {
   let n = Array.from(t).sort((e, t) => this.compare(e[0], t[0])),
    r = `${e}{`;
   for (let e = 0; e < n.length; e++) {
    let [t, i] = n[e];
    r += `${this.serialize(t,!0)}:${this.serialize(i)}`, e < n.length - 1 && (r += `,`)
   }
   return r + `}`
  }
  $object(e) {
   let t = this.#e.get(e);
   return t === void 0 && (this.#e.set(e, `#${this.#e.size}`), t = this.serializeObject(e), this.#e.set(e, t)), t
  }
  $function(e) {
   let t = Function.prototype.toString.call(e);
   return t.slice(-15) === `[native code] }` ? `${e.name||``}()[native]` : `${e.name}(${e.length})${t.replace(/\s*\n\s*/g,``)}`
  }
  $Array(e) {
   let t = `[`;
   for (let n = 0; n < e.length; n++) t += this.serialize(e[n]), n < e.length - 1 && (t += `,`);
   return t + `]`
  }
  $Date(e) {
   try {
    return `Date(${e.toISOString()})`
   } catch {
    return `Date(null)`
   }
  }
  $ArrayBuffer(e) {
   return `ArrayBuffer[${new Uint8Array(e).join(`,`)}]`
  }
  $Set(e) {
   return `Set${this.$Array(Array.from(e).sort((e,t)=>this.compare(e,t)))}`
  }
  $Map(e) {
   return this.serializeObjectEntries(`Map`, e.entries())
  }
 }
 for (let t of [`Error`, `RegExp`, `URL`]) e.prototype[`$` + t] = function(e) {
  return `${t}(${e})`
 };
 for (let t of [`Int8Array`, `Uint8Array`, `Uint8ClampedArray`, `Int16Array`, `Uint16Array`, `Int32Array`, `Uint32Array`, `Float32Array`, `Float64Array`]) e.prototype[`$` + t] = function(e) {
  return `${t}[${e.join(`,`)}]`
 };
 for (let t of [`BigInt64Array`, `BigUint64Array`]) e.prototype[`$` + t] = function(e) {
  return `${t}[${e.join(`n,`)}${e.length>0?`n`:``}]`
 };
 return e
})();

function ht(e, t) {
 return e === t || dt(e) === dt(t)
}

function gt(e) {
 if (e !== `undefined`) try {
  let t = JSON.parse(e);
  return typeof t == `number` && String(t) !== e ? e : t
 } catch {
  return e
 }
}
var _t = {
  path: `/`,
  watch: !0,
  decode: e => e && gt(decodeURIComponent(e)),
  encode: e => {
   if (typeof e != `string` || e === `undefined`) return encodeURIComponent(JSON.stringify(e));
   try {
    if (typeof JSON.parse(e) != `string`) return encodeURIComponent(JSON.stringify(e))
   } catch {}
   return encodeURIComponent(e)
  },
  refresh: !1
 },
 P = globalThis.cookieStore;

function vt(e, t) {
 let n = {
  ..._t,
  ...t
 };
 n.filter ??= t => t === e;
 let i = yt(n) || {},
  a;
 n.maxAge === void 0 ? n.expires && (a = n.expires.getTime() - Date.now()) : a = n.maxAge * 1e3;
 let o = a !== void 0 && a <= 0,
  s = o || i[e] === void 0 || i[e] === null,
  c = M(o ? void 0 : i[e] ?? n.default?.()),
  l = a && !o ? Tt(c, a, n.watch && n.watch !== `shallow`) : r(c);
 {
  let t = null;
  try {
   !P && typeof BroadcastChannel < `u` && (t = new BroadcastChannel(`nuxt:cookies:${e}`))
  } catch {}
  let r = (r = !1) => {
    (r || !n.readonly && !ht(l.value, i[e])) && (Ct(e, l.value === null || l.value === void 0 ? void 0 : n.encode(l.value), n), i[e] = M(l.value), t?.postMessage({
     value: n.encode(l.value)
    }))
   },
   a = t => {
    let r = t.refresh ? yt(n)?.[e] : n.decode(t.value);
    o = !0, l.value = r, i[e] = M(r), re(() => {
     o = !1
    })
   },
   o = !1,
   c = !!p();
  if (c && m(() => {
    o = !0, r(), t?.close()
   }), P) {
   let t = t => {
    let n = t.changed.find(t => t.name === e),
     r = t.deleted.find(t => t.name === e);
    n && a({
     value: n.value
    }), r && a({
     value: null
    })
   };
   P.addEventListener(`change`, t), c && m(() => P.removeEventListener(`change`, t))
  } else t && (t.onmessage = ({
   data: e
  }) => a(e));
  n.watch && C(l, () => {
   o || r(n.refresh)
  }, {
   deep: n.watch !== `shallow`
  }), s && r(s)
 }
 return l
}

function yt(e = {}) {
 return nt(document.cookie, e)
}
var bt = e => e;

function xt(e) {
 let {
  encode: t,
  decode: n,
  ...r
 } = e;
 return {
  ...r,
  encode: bt
 }
}

function St(e, t, n = {}) {
 let r = xt(n);
 return t === void 0 ? lt(e, ``, {
  ...r,
  maxAge: -1
 }) : lt(e, t, r)
}

function Ct(e, t, n = {}) {
 document.cookie = St(e, t, n)
}
var wt = 2147483647;

function Tt(e, t, n) {
 let i, a, o = 0,
  s = n ? r(e) : {
   value: e
  };
 return p() && m(() => {
  a?.(), clearTimeout(i)
 }), v((e, r) => {
  n && (a = C(s, r));

  function c() {
   let e = t - o,
    n = e < wt ? e : wt;
   i = setTimeout(() => {
    if (o += n, o < t) return c();
    s.value = void 0, r()
   }, n)
  }

  function l() {
   o = 0, clearTimeout(i), c()
  }
  return {
   get() {
    return e(), s.value
   },
   set(e) {
    l(), s.value = e, r()
   }
  }
 })
}

function Et(e) {
 return new URL(globalThis.location.href)
}
var Dt = `$s`;

function F(...e) {
 let t = typeof e[e.length - 1] == `string` ? e.pop() : void 0;
 typeof e[0] != `string` && e.unshift(t);
 let [n, r] = e;
 if (!n || typeof n != `string`) throw Je.NUXT_E7009({
  key: n
 });
 if (r !== void 0 && typeof r != `function`) throw Je.NUXT_E7007({
  type: typeof r
 });
 let i = Dt + n,
  a = S(),
  o = w(a.payload.state, i);
 if (r && (a._state[i] ??= {
   _default: r
  }), o.value === void 0 && r) {
  let e = r();
  if (ae(e)) return a.payload.state[i] = e, e;
  o.value = e
 }
 return o
}
var Ot = [`de`, `en`, `es`, `fr`, `it`, `pt`],
 kt = {
  de: [],
  en: [],
  es: [],
  fr: [],
  it: [],
  pt: []
 },
 At = [],
 I = [{
  code: `de`,
  language: `de-DE`,
  name: `Deutsch`,
  domains: [],
  defaultForDomains: []
 }, {
  code: `en`,
  language: `en-GB`,
  name: `English`,
  domains: [],
  defaultForDomains: []
 }, {
  code: `es`,
  language: `es-ES`,
  name: `Español`,
  domains: [],
  defaultForDomains: []
 }, {
  code: `fr`,
  language: `fr-FR`,
  name: `Français`,
  domains: [],
  defaultForDomains: []
 }, {
  code: `it`,
  language: `it-IT`,
  name: `Italiano`,
  domains: [],
  defaultForDomains: []
 }, {
  code: `pt`,
  language: `pt-PT`,
  name: `Português`,
  domains: [],
  defaultForDomains: []
 }],
 jt = typeof window < `u`,
 Mt = (e, t = !1) => t ? Symbol.for(e) : Symbol(e),
 Nt = (e, t, n) => Pt({
  l: e,
  k: t,
  s: n
 }),
 Pt = e => JSON.stringify(e).replace(/\u2028/g, `\\u2028`).replace(/\u2029/g, `\\u2029`).replace(/\u0027/g, `\\u0027`),
 Ft = e => typeof e == `number` && isFinite(e),
 It = e => V(e) === `[object Date]`,
 Lt = e => V(e) === `[object RegExp]`,
 Rt = e => Yt(e) && Object.keys(e).length === 0,
 L = Object.assign,
 zt = Object.create,
 Bt = (e = null) => zt(e),
 Vt, Ht = () => Vt ||= typeof globalThis < `u` ? globalThis : typeof self < `u` ? self : typeof window < `u` ? window : typeof global < `u` ? global : Bt(),
 Ut = Object.prototype.hasOwnProperty;

function Wt(e, t) {
 return Ut.call(e, t)
}
var R = Array.isArray,
 Gt = e => typeof e == `function`,
 z = e => typeof e == `string`,
 Kt = e => typeof e == `boolean`,
 B = e => typeof e == `object` && !!e,
 qt = e => B(e) && Gt(e.then) && Gt(e.catch),
 Jt = Object.prototype.toString,
 V = e => Jt.call(e),
 Yt = e => V(e) === `[object Object]`,
 Xt = e => e == null ? `` : R(e) || Yt(e) && e.toString === Jt ? JSON.stringify(e, null, 2) : String(e);

function Zt(e, t = ``) {
 return e.reduce((e, n, r) => r === 0 ? e + n : e + t + n, ``)
}

function Qt(e, t) {
 typeof console < `u` && (console.warn(`[intlify] ` + e), t && console.warn(t.stack))
}

function $t(e) {
 return e.replace(/&/g, `&amp;`).replace(/</g, `&lt;`).replace(/>/g, `&gt;`).replace(/"/g, `&quot;`).replace(/'/g, `&apos;`).replace(/\//g, `&#x2F;`).replace(/=/g, `&#x3D;`)
}

function en(e) {
 return e.replace(/&(?![a-z0-9#]{2,6};)/gi, `&amp;`).replace(/"/g, `&quot;`).replace(/'/g, `&apos;`).replace(/</g, `&lt;`).replace(/>/g, `&gt;`)
}
var tn = /^javascript:/i,
 nn = /^(?:href|src|action|formaction)$/i,
 rn = /&#(?:x([0-9a-f]+)|(\d+));?/gi,
 an = /&(?:Tab|NewLine);/g,
 on = /&colon;?/gi,
 sn = /[\u0000-\u0020\u007f-\u009f]/g,
 cn = /(?:^|[\s"'<>/])on\w+\s*=\s*["']?[^"'>]+["']?/i,
 ln = /(^|[\s"'<>/])on(\w+\s*=)/gi,
 un = /(^|[\s"'<>/])((?:href|src|action|formaction)\s*=\s*)([^\s"'=<>`]+)/gi;

function dn(e, t, n) {
 let r = t || n;
 if (!r) return e;
 let i = Number.parseInt(r, t ? 16 : 10);
 return i <= 127 ? String.fromCharCode(i) : e
}

function fn(e) {
 let t = e.replace(rn, dn).replace(an, ``).replace(on, `:`).replace(sn, ``);
 return tn.test(t)
}

function pn(e) {
 let t = /url\s*\(/gi,
  n = ``,
  r = 0,
  i;
 for (;
  (i = t.exec(e)) !== null;) {
  let a = i.index,
   o = t.lastIndex - 1,
   s = o + 1,
   c = 1,
   l = null;
  for (; s < e.length; s++) {
   let t = e[s];
   if (l) {
    t === l && (l = null);
    continue
   }
   if (t === `"` || t === `'`) l = t;
   else if (t === `(`) c++;
   else if (t === `)` && (c--, c === 0)) break
  }
  if (c !== 0) break;
  let u = e.slice(o + 1, s).trim(),
   d = u.startsWith(`"`) && u.endsWith(`"`) || u.startsWith(`'`) && u.endsWith(`'`) ? u.slice(1, -1).trim() : u;
  n += e.slice(r, a), n += fn(d) ? `url(about:blank)` : e.slice(a, s + 1), r = s + 1
 }
 return n + e.slice(r)
}

function mn(e, t) {
 return nn.test(e) && fn(t) ? `about:blank` : en(e.toLowerCase() === `style` ? pn(t) : t)
}

function hn(e) {
 return e = e.replace(/([\w:-]+)\s*=\s*"([^"]*)"/g, (e, t, n) => `${t}="${mn(t,n)}"`), e = e.replace(/([\w:-]+)\s*=\s*'([^']*)'/g, (e, t, n) => `${t}='${mn(t,n)}'`), cn.test(e) && (e = e.replace(ln, `$1&#111;n$2`)), e = e.replace(un, (e, t, n, r) => fn(r) ? `${t}${n}about:blank` : e), e
}
var gn = e => !B(e) || R(e);

function _n(e, t) {
 if (gn(e) || gn(t)) throw Error(`Invalid value`);
 let n = [{
  src: e,
  des: t
 }];
 for (; n.length;) {
  let {
   src: e,
   des: t
  } = n.pop();
  Object.keys(e).forEach(r => {
   if (r === `__proto__`) return;
   let i = e[r];
   if (R(i)) {
    let e = [];
    e.length = i.length, t[r] = e, n.push({
     src: i,
     des: e
    })
   } else B(i) ? ((!B(t[r]) || R(t[r])) && (t[r] = Bt()), n.push({
    src: i,
    des: t[r]
   })) : t[r] = i
  })
 }
}

function vn(e) {
 let t = e.length,
  n = 0,
  r = 0,
  i = 8997,
  a = 0,
  o = 33826,
  s = 0,
  c = 40164,
  l = 0,
  u = 52210;
 for (; n < t;) i ^= e.charCodeAt(n++), r = i * 435, a = o * 435, s = c * 435, l = u * 435, s += i << 8, l += o << 8, a += r >>> 16, i = r & 65535, s += a >>> 16, o = a & 65535, u = l + (s >>> 16) & 65535, c = s & 65535;
 return {
  high: (u << 16 | c) >>> 0,
  low: (o << 16 | i) >>> 0
 }
}

function yn(e) {
 let {
  high: t,
  low: n
 } = vn(e);
 return BigInt(t) << 32n | BigInt(n)
}
var bn = `0123456789abcdef`;
Array.from({
 length: 256
}, (e, t) => bn.charAt(t >> 4) + bn.charAt(t & 15));

function xn(e) {
 return yn(e).toString(36)
}

function H(e, t) {
 if (e === null) return `L`;
 let n, r = 0,
  i = e,
  a = typeof e;
 if (a !== `object`) return a === `number` ? e - e === 0 ? `n` + e : `L` : a === `string` ? `s` + e : a === `bigint` ? `n` + e : a === `boolean` ? e ? `T` : `F` : void 0;
 let o = Array.isArray(e);
 if (!o) {
  if (e instanceof Date) return `d` + +e;
  if (e instanceof RegExp) return `r` + e.source + e.flags
 }
 if (a = t.indexOf(e), ~a) return `~` + (a + 1);
 if (typeof e.toJSON == `function` && !ArrayBuffer.isView(e)) {
  if (e = e.toJSON(), typeof e != `object` || !e) return H(e, t);
  if (a = t.indexOf(e), ~a) return `~` + (a + 1);
  o = Array.isArray(e)
 }
 if (t.push(i), o)
  for (n = `a`; r < e.length; n += (a = H(e[r++], t)) === void 0 ? `L` : a);
 else if (e instanceof Set) {
  n = `e`;
  for (let r of e) n += (a = H(r, t)) === void 0 ? `L` : a
 } else if (e instanceof Map)
  for (i = [...e.keys()], i.length > 1 && i.sort(), n = `o`; r < i.length; r++)(a = H(e.get(i[r]), t)) !== void 0 && (n += i[r] + a);
 else if (e[Symbol.toStringTag] === void 0 || ArrayBuffer.isView(e))
  for (i = Object.keys(e), i.length > 1 && i.sort(), n = `o`; r < i.length; r++)(a = H(e[i[r]], t)) !== void 0 && (n += i[r] + a);
 else throw Error(`Unsupported value`);
 return t.pop(), n
}

function Sn(e) {
 return H(e, []) ?? `U`
}

function U(e) {
 return xn(Sn(e))
}

function Cn(e, t = {}) {
 let n, r = !1,
  i = [],
  a, o, s = (t, n) => {
   let i = wn(e, t, n);
   return a = i, i.finally(() => {
    if (a = void 0, o && !r) {
     let e = o;
     o = void 0, s(t, e)
    }
   }), i
  };
 return function(...e) {
  return o = e, a || new Promise(a => {
   let c = t.leading && !r;
   r || (r = !0, x(() => {
    r = !1;
    let a = o ?? e;
    o = void 0;
    let c = t.leading ? n : s(this, a);
    for (let e of i) e(c);
    i = []
   })), c ? (n = s(this, e), a(n)) : i.push(a)
  })
 }
}
async function wn(e, t, n) {
 return await e.apply(t, n)
}
D({
 name: `ServerPlaceholder`,
 render() {
  return t(`div`)
 }
});
var Tn = Symbol.for(`nuxt:client-only`),
 En = `<div></div>`;

function Dn(e) {
 return e.nodeName === `#comment` && e.nodeValue === `placeholder`
}

function On(e) {
 return e && !Dn(e) ? me(e, En) : h(`div`)
}
D({
 name: `ClientOnly`,
 inheritAttrs: !1,
 props: [`fallback`, `placeholder`, `placeholderTag`, `fallbackTag`],
 setup(n, {
  slots: r,
  attrs: i
 }) {
  let o = e(!1);
  ne(() => {
   o.value = !0
  });
  let c = s();
  return c && (c._nuxtClientOnly = !0), ie(Tn, !0), () => {
   if (o.value) {
    let e = r.default?.();
    return e && e.length === 1 ? [a(e[0], i)] : e
   }
   let e = r.fallback || r.placeholder;
   if (e) return h(e);
   let s = n.fallback || n.placeholder || ``,
    c = de(n.fallbackTag || n.placeholderTag, `span`);
   return t(c, i, s)
  }
 }
});
var kn = new WeakMap;

function An(t) {
 if (kn.has(t)) return kn.get(t);
 let n = {
  ...t
 };
 return n.render ? n.render = (e, n, r, i, o, s) => {
  if (i.mounted$ ?? e.mounted$) {
   let c = t.render?.bind(e)(e, n, r, i, o, s);
   return c.children === null || typeof c.children == `string` ? a(c) : h(c)
  }
  return On(e._.vnode.el)
 } : n.template &&= `
      <template v-if="mounted$">${t.template}</template>
      <template v-else><div></div></template>
    `, n.setup = (r, i) => {
  let o = S(),
   c = e(o.isHydrating === !1),
   l = s();
  if (o.isHydrating) {
   let e = {
     ...l.attrs
    },
    t = jn(l);
   for (let t in e) delete l.attrs[t];
   ne(() => {
    Object.assign(l.attrs, e), l.vnode.dirs = t
   })
  }
  ne(() => {
   c.value = !0
  });
  let u = t.setup?.(r, i) || {};
  return O(u) ? Promise.resolve(u).then(e => typeof e == `function` ? (...t) => {
   if (c.value || !o.isHydrating) {
    let n = e(...t);
    return n.children === null || typeof n.children == `string` ? a(n) : h(n)
   }
   return On(l?.vnode.el)
  } : (e ||= {}, e.mounted$ = c, e)) : typeof u == `function` ? (...e) => {
   if (c.value) {
    let t = u(...e),
     r = n.inheritAttrs === !1 ? void 0 : i.attrs;
    return t.children === null || typeof t.children == `string` ? a(t, r) : h(t, r)
   }
   return On(l?.vnode.el)
  } : Object.assign(u, {
   mounted$: c
  })
 }, kn.set(t, n), n
}

function jn(e) {
 if (!e || !e.vnode.dirs) return null;
 let t = e.vnode.dirs;
 return e.vnode.dirs = null, t
}

function Mn(e) {
 return Object.defineProperty(function() {
  throw _.NUXT_E1007({
   name: e.name
  })
 }, "__nuxt_factory", {
  enumerable: !1,
  get: () => e.factory
 })
}
var W = y({
  docsBase: E,
  reporters: te
 }),
 Nn = Mn({
  name: `createUseAsyncData`,
  factory(e = {}) {
   function t(...t) {
    let n = typeof t[t.length - 1] == `string` ? t.pop() : void 0;
    Fn(t[0], t[1]) && t.unshift(n);
    let [r, i, a = {}] = t, c = !1, u = ae(r) || typeof r == `function`, h = u ? o(() => l(r)) : {
     value: r
    };
    if (!h.value || typeof h.value != `string`) throw W.NUXT_E3008();
    if (typeof i != `function`) throw W.NUXT_E3009();
    let g = typeof e == `function`,
     _ = S(),
     v = g ? e(a) : e;
    if (!g)
     for (let e in v) v[e] !== void 0 && a[e] === void 0 && (a[e] = v[e]);
    if (a.server ??= !0, a.default ??= zn, a.getCachedData ??= Bn, a.lazy ??= !1, a.immediate ??= !0, a.deep ??= f.deep, a.dedupe ??= `cancel`, a.enabled ??= !0, g)
     for (let e in v) v[e] !== void 0 && (a[e] = v[e]);
    _._asyncData[h.value];

    function y() {
     let e = {
       cause: `initial`,
       dedupe: a.dedupe
      },
      t = _._asyncData[h.value];
     return t?._init ? _._asyncDataPromises[h.value] && (e.cachedData = t._initialCachedData) : (e.cachedData = a.getCachedData(h.value, _, {
      cause: `initial`
     }), _._asyncData[h.value] = Rn(_, h.value, i, a, e.cachedData), _._asyncData[h.value]._initialCachedData = e.cachedData), () => _._asyncData[h.value].execute(e)
    }
    let w = y(),
     T = _._asyncData[h.value];
    T._deps++;
    let E = a.server !== !1 && _.payload.serverRendered;
    {
     let e = s();
     if (e && E && a.immediate && !e.sp && (e.sp = []), e && !e._nuxtOnBeforeMountCbs) {
      e._nuxtOnBeforeMountCbs = [];
      let t = e._nuxtOnBeforeMountCbs;
      ee(() => {
       t.forEach(e => {
        e()
       }), t.splice(0, t.length)
      }), b(() => t.splice(0, t.length))
     }
     let t = e && (e._nuxtClientOnly || d(Tn, !1));
     E && _.isHydrating && (T.error.value || T.data.value !== void 0) ? T.status.value = T.error.value ? `error` : `success` : e && (!t && _.payload.serverRendered && _.isHydrating || a.lazy) && a.immediate ? e._nuxtOnBeforeMountCbs.push(w) : a.immediate && T.status.value !== `success` && w();

     function n(e) {
      let t = _._asyncData[e];
      t?._deps && (t._deps--, t._deps === 0 && t?._off())
     }
     let r = p(),
      o = () => {},
      f = u ? C(h, (e, t) => {
       if ((e || t) && e !== t) {
        c = !0;
        let r = _._asyncData[t]?.data.value !== void 0,
         o = _._asyncDataPromises[t] !== void 0,
         s = {
          cause: `initial`,
          dedupe: a.dedupe
         };
        if (!_._asyncData[e]?._init) {
         let n = a.getCachedData(e, _, {
          cause: `initial`
         });
         s.cachedData = n;
         let o = t && r && n === void 0 ? _._asyncData[t].data.value : n;
         _._asyncData[e] = Rn(_, e, i, a, o), _._asyncData[e]._initialCachedData = n
        }
        _._asyncData[e]._deps++, t && n(t), a._keyTriggersExecute !== !1 && (a.immediate || r || o) && _._asyncData[e].execute(s), x(() => {
         c = !1
        })
       }
      }, {
       flush: `sync`
      }) : o,
      g = a.watch ? C(a.watch, () => {
       c || _._asyncData[h.value]?._execute({
        cause: `watch`,
        dedupe: a.dedupe
       })
      }) : o,
      v = ae(a.enabled) || typeof a.enabled == `function` ? C(() => l(a.enabled), e => {
       let t = _._asyncData[h.value];
       !e && t && _._asyncDataPromises[h.value] && (t._abortController?.abort(new DOMException("AsyncData request cancelled by `enabled: false`", `AbortError`)), t._abortController = void 0, delete _._asyncDataPromises[h.value], t.status.value = `idle`)
      }) : o;
     r && m(() => {
      f(), g(), v(), n(h.value)
     })
    }
    let D = {
      data: G(() => _._asyncData[h.value]?.data),
      pending: G(() => _._asyncData[h.value]?.pending),
      status: G(() => _._asyncData[h.value]?.status),
      error: G(() => _._asyncData[h.value]?.error),
      refresh: (...e) => _._asyncData[h.value]?._init ? _._asyncData[h.value].execute(...e) : y()(),
      execute: (...e) => D.refresh(...e),
      clear: () => {
       let e = _._asyncData[h.value];
       if (e?._abortController) try {
        e._abortController.abort(new DOMException(`AsyncData aborted by user.`, `AbortError`))
       } finally {
        e._abortController = void 0
       }
       In(_, h.value)
      }
     },
     O = Promise.resolve(_._asyncDataPromises[h.value]).then(() => D);
    return Object.assign(O, D), Object.defineProperties(O, {
     then: {
      enumerable: !0,
      value: O.then.bind(O)
     },
     catch: {
      enumerable: !0,
      value: O.catch.bind(O)
     },
     finally: {
      enumerable: !0,
      value: O.finally.bind(O)
     }
    }), O
   }
   return t
  }
 }),
 Pn = Nn.__nuxt_factory();
Nn.__nuxt_factory({
 lazy: !0,
 _functionName: `useLazyAsyncData`
});

function G(e) {
 return o({
  get() {
   return e()?.value
  },
  set(t) {
   let n = e();
   n && (n.value = t)
  }
 })
}

function Fn(e, t) {
 return !(typeof e == `string` || typeof e == `object` && e || typeof e == `function` && typeof t == `function`)
}

function In(e, t) {
 delete e.payload.data[t], delete e.payload._errors[t], e._asyncData[t] && (e._asyncData[t].data.value = u(e._asyncData[t]._default()), e._asyncData[t].error.value = void 0, e._asyncData[t].status.value = `idle`, e._asyncData[t]._initialCachedData = void 0), delete e._asyncDataPromises[t]
}

function Ln(e, t) {
 let n = {};
 for (let r of t) n[r] = e[r];
 return n
}

function Rn(t, n, i, a, s) {
 t.payload._errors[n] ??= void 0;
 let c = a.getCachedData !== Bn,
  d = i,
  f = a.deep ? r : e,
  p = s !== void 0,
  m = t.hook(`app:data:refresh`, async e => {
   (!e || e.includes(n)) && await h.execute({
    cause: `refresh:hook`
   })
  }),
  h = {
   data: f(p ? s : a.default()),
   pending: o(() => h.status.value === `pending`),
   error: w(t.payload._errors, n),
   status: e(`idle`),
   execute: (...e) => {
    let [r, i = void 0] = e, o = r && i === void 0 && typeof r == `object` ? r : {};
    if (t._asyncDataPromises[n] && (o.dedupe ?? a.dedupe) === `defer`) return t._asyncDataPromises[n];
    {
     let e = `cachedData` in o ? o.cachedData : a.getCachedData(n, t, {
      cause: o.cause ?? `refresh:manual`
     });
     if (e !== void 0) return t.payload.data[n] = h.data.value = e, h.error.value = void 0, h.status.value = `success`, Promise.resolve(e)
    }
    if (l(a.enabled) === !1) return Promise.resolve(h.data.value);
    h._abortController && h._abortController.abort(new DOMException(`AsyncData request cancelled by deduplication`, `AbortError`)), h._abortController = new AbortController, h.status.value = `pending`;
    let s = new AbortController,
     c = new Promise((e, n) => {
      try {
       let r = o.timeout ?? a.timeout,
        i = Vn([h._abortController?.signal, o?.signal], s.signal, r);
       if (i.aborted) {
        let e = i.reason;
        n(e instanceof Error ? e : new DOMException(String(e ?? `Aborted`), `AbortError`));
        return
       }
       return i.addEventListener(`abort`, () => {
        let e = i.reason;
        n(e instanceof Error ? e : new DOMException(String(e ?? `Aborted`), `AbortError`))
       }, {
        once: !0,
        signal: s.signal
       }), Promise.resolve(d(t, {
        signal: i
       })).then(e, n)
      } catch (e) {
       n(e)
      }
     }).then(async e => {
      if (t._asyncDataPromises[n] !== c) return;
      let r = e;
      a.transform && (r = await a.transform(e)), a.pick && (r = Ln(r, a.pick)), t.payload.data[n] = r, h.data.value = r, h.error.value = void 0, h.status.value = `success`
     }).catch(e => {
      if (t._asyncDataPromises[n] !== c || h._abortController?.signal.aborted) return t._asyncDataPromises[n];
      if (typeof DOMException < `u` && e instanceof DOMException && e.name === `AbortError`) return h.status.value = `idle`, t._asyncDataPromises[n];
      h.error.value = oe(e), h.data.value = u(a.default()), h.status.value = `error`
     }).finally(() => {
      s.abort(), t._asyncDataPromises[n] === c && delete t._asyncDataPromises[n]
     });
    return t._asyncDataPromises[n] = c, t._asyncDataPromises[n]
   },
   _execute: Cn((...e) => h.execute(...e)),
   _default: a.default,
   _deps: 0,
   _init: !0,
   _hash: void 0,
   _off: () => {
    m(), t._asyncData[n]?._init && (t._asyncData[n]._init = !1), t._asyncDataPromises[n] && (h._abortController?.abort(new DOMException(`AsyncData request cancelled by unmount`, `AbortError`)), delete t._asyncDataPromises[n], h.status.value === `pending` && (h.status.value = `idle`)), c || re(() => {
     t._asyncData[n]?._init || (In(t, n), h.execute = () => Promise.resolve())
    })
   }
  };
 return h
}
var zn = () => void 0,
 Bn = (e, t, n) => {
  if (t.isHydrating) return t.payload.data[e];
  if (n.cause !== `refresh:manual` && n.cause !== `refresh:hook`) return t.static.data[e]
 };

function Vn(e, t, n) {
 let r = e.filter(e => !!e);
 if (typeof n == `number` && n >= 0) {
  let e = AbortSignal.timeout?.(n);
  e && r.push(e)
 }
 if (AbortSignal.any) return AbortSignal.any(r);
 let i = new AbortController;
 for (let e of r)
  if (e.aborted) {
   let t = e.reason ?? new DOMException(`Aborted`, `AbortError`);
   try {
    i.abort(t)
   } catch {
    i.abort()
   }
   return i.signal
  } let a = () => {
  let e = r.find(e => e.aborted)?.reason ?? new DOMException(`Aborted`, `AbortError`);
  try {
   i.abort(e)
  } catch {
   i.abort()
  }
 };
 for (let e of r) e.addEventListener?.(`abort`, a, {
  once: !0,
  signal: t
 });
 return i.signal
}
var Hn = qe,
 Un = [`method`, `baseURL`, `query`, `params`, `body`, `headers`];

function Wn(e) {
 let t = [l(e.method)?.toUpperCase() || `GET`, l(e.baseURL)];
 for (let n of [e.query || e.params]) {
  let e = l(n);
  if (!e) continue;
  let r = {};
  for (let [t, n] of Object.entries(e)) r[l(t)] = l(n);
  t.push(r)
 }
 if (e.body) {
  let n = l(e.body);
  if (!n) t.push(U(n));
  else if (n instanceof ArrayBuffer) t.push(U(Object.fromEntries([...new Uint8Array(n).entries()].map(([e, t]) => [e, t.toString()]))));
  else if (n instanceof FormData) {
   let e = [];
   for (let t of n.entries()) {
    let [n, r] = t;
    e.push([n, r instanceof File ? `${r.name}:${r.size}:${r.lastModified}` : r])
   }
   t.push(U(e))
  } else if (c(n)) t.push(U(i(n)));
  else try {
   t.push(U(n))
  } catch {
   W.NUXT_E3002({
    cause: n
   })
  }
 }
 return t
}
var Gn = Mn({
  name: `createUseFetch`,
  factory(e = {}) {
   function t(t, r, a) {
    let [s = {}, c] = typeof r == `string` ? [{}, r] : [r, a], u = typeof e == `function` ? e(s) : e, {
     server: d,
     lazy: f,
     default: p,
     transform: m,
     pick: h,
     watch: g,
     immediate: _,
     getCachedData: v,
     deep: y,
     dedupe: b,
     timeout: x,
     enabled: S,
     ...C
    } = {
     ...typeof e == `function` ? {} : u,
     ...s,
     ...typeof e == `function` ? u : {}
    }, w = o(() => l(t)), T = o(() => l(C.key) || `$f` + U([c, typeof w.value == `string` ? w.value : ``, ...Wn(C)]));
    if (!C.baseURL && typeof w.value == `string` && w.value[0] === `/` && w.value[1] === `/`) throw W.NUXT_E3001({
     url: w.value
    });
    let E = i({
      ...n,
      ...C,
      cache: typeof C.cache == `boolean` ? void 0 : C.cache
     }),
     D = {
      server: d,
      lazy: f,
      default: p,
      transform: m,
      pick: h,
      immediate: _,
      getCachedData: v,
      deep: y,
      dedupe: b,
      timeout: x,
      enabled: S,
      watch: g === !1 ? [] : [...g || [], E]
     };
    return g === !1 && (D._keyTriggersExecute = !1), Pn(T, (e, {
     signal: t
    }) => {
     let n = C.$fetch || Hn,
      r = {
       signal: t,
       ...E
      };
     for (let e of Un) typeof r[e] == `function` && (r[e] = l(r[e]));
     return n(w.value, r)
    }, D)
   }
   return t
  }
 }),
 Kn = Gn.__nuxt_factory();
Gn.__nuxt_factory({
 lazy: !0,
 _functionName: `useLazyFetch`
});

function qn(e = 0) {
 return t => {
  let n = (typeof t == `string` ? t : t.pathname).split(`?`)[0].split(`/`);
  return n[0] === `` && n.shift(), n.length > e && n[e] || ``
 }
}
var K = `___`,
 Jn = `___default`;

function Yn(e) {
 return typeof e == `string` ? e : e == null ? `` : e.toString()
}

function q(e) {
 return Yn(typeof e == `object` ? e?.name : e).split(K)[0]
}

function Xn(e, t, n) {
 return n ? e + K + t + Jn : e + K + t
}
var Zn = e => e ? se : le;

function Qn(e, t, n) {
 return n.routing && (e !== t || n.strategy === `prefix`)
}
var $n = qn(0),
 J = e => $n(e),
 er = e => e.split(K).at(1) ?? ``;

function tr(e) {
 return String(typeof e == `object` ? e?.name || e?.path || `` : e)
}

function nr(e) {
 let t = tr(e);
 return t[0] === `/` ? J(t) : er(t) || (typeof e == `object` && e?.path ? J(String(e.path)) : ``)
}

function rr(e, t) {
 return !t.routing && !t.domains ? e => Yn(e) : (t, n) => {
  let r = Yn(t),
   i = Xn(r, n, !0);
  return e(i) ? i : Xn(r, n, !1)
 }
}

function ir(e, t) {
 return t.routing ? t.strategy === `prefix` ? (t, n) => {
  let r = `/` + n + (t.path === `/` ? `` : t.path),
   i = e.options.routes.find(e => e.path === r);
  return i == null ? t : e.resolve(L({}, t, i, {
   path: r
  }))
 } : t => e.resolve(t) : e => e
}
var Y = (e = ``) => e.replace(/^https?:\/\//i, ``).toLowerCase();

function X(e, t) {
 return !!e?.domains.some(e => Y(e) === t)
}

function ar(e, t, n) {
 let r = e.find(e => e.code === n);
 return !r?.domains.length || X(r, t) ? `here` : e.some(e => X(e, t)) ? `other-domain` : `off-host`
}

function or(e, t, n) {
 return ar(e, t, n) !== `other-domain`
}
var sr = e => e?.defaultForDomains[0] || e?.domain || e?.domains[0];

function cr(e, t, n) {
 if (!or(n, e, t)) return sr(n.find(e => e.code === t))
}

function lr(e, t, n) {
 let r = e.filter(e => X(e, t));
 return (r.find(e => e.code === n) || r.find(e => e.defaultForDomains.some(e => Y(e) === t)) || r[0])?.code
}

function ur(e, t) {
 let n = t.replace(/^\./, ``).replace(/:\d+$/, ``).toLowerCase();
 return e.every(e => e.domains.concat(e.domain || []).every(e => {
  let t = Y(e).replace(/:\d+$/, ``);
  return t === n || t.endsWith(`.` + n)
 }))
}
var dr = (e, t) => k(e, {
 strict: !0
}) ? e : t.protocol + `//` + e;

function fr(e, t, n, r = I) {
 let i = r.find(e => e.code === n),
  a = e?.[n]?.domain || i?.domain || i?.domains.find(e => Y(e) === t.host) || cr(t.host, n, r);
 if (a) return dr(a, t)
}

function pr(e, t, n = I) {
 let r;
 for (let i of n) {
  let n = mr(i, e);
  for (let e of [n.domain, ...n.domains]) e && Y(e) === t.host && (!r || !k(r, {
   strict: !0
  }) && k(e, {
   strict: !0
  })) && (r = e)
 }
 return r && dr(r, t)
}

function mr(e, t) {
 if (typeof e == `string`) return e;
 let n = e,
  r = t[n.code]?.domain;
 return !r || r === n.domain ? e : {
  ...n,
  domain: r,
  domains: [r],
  defaultForDomains: n.defaultForDomains.length ? [r] : []
 }
}

function hr(e) {
 let t = {};
 for (let n of Ot) {
  let r = gr(e, [n]);
  t[n] = {
   fallbacks: r,
   cacheable: vr(n, r)
  }
 }
 return t
}

function gr(e, t) {
 if (e === !1) return [];
 if (R(e)) return e;
 let n = [];
 if (z(e)) return t.every(t => t !== e) && n.push(e), n;
 let r = [...t, `default`];
 for (let t of r) t in e != 0 && (n = [...n, ...e[t].filter(Boolean)]);
 return n
}

function _r(e) {
 return kt[e] != null && kt[e].every(e => e.cache !== !1)
}

function vr(e, t) {
 return _r(e) && t.every(e => _r(e))
}

function yr(e, t = I) {
 return t.find(t => t.defaultForDomains.some(t => Y(t) === e))?.code
}

function br(e, t, n = I) {
 return yr(e, n) || t || (n.some(e => e.domains.length) ? n[0]?.code : ``) || ``
}
var Z = e => Ot.includes(e || ``),
 xr = e => Z(e) ? e : void 0,
 Sr = e => !!e.path && !e.name;

function Cr(e) {
 let {
  router: t,
  defaultLocale: n,
  strictSeo: r,
  compactRoutes: i
 } = e, a = {
  strategy: e.strategy,
  routing: e.routing,
  domains: e.domains
 }, o = Zn(e.trailingSlash), s = rr(e => t.hasRoute(e), a);

 function c(e, n) {
  e.name = q(e.name || t.currentRoute.value);
  let r = s(e.name, n);
  if (t.hasRoute(r)) e.name = r, i && e.params && delete e.params.locale;
  else if (i && Z(n) && d().has(e.name)) return e.params = {
   ...e.params || {},
   locale: n
  }, e;
  return e.name = r, e
 }
 let l = ir(t, a),
  u;

 function d() {
  if (u) return u;
  if (u = new Set, i)
   for (let e of t.getRoutes()) e.name != null && /^\/:locale\(/.test(e.path) && u.add(String(e.name));
  return u
 }

 function f(e, r) {
  let c = l(e, r),
   u = q(c);
  if (u) {
   let e = s(u, r);
   if (t.hasRoute(e)) {
    c.name = e;
    let t = c;
    return i && t.params && delete t.params.locale, c
   }
   if (i && d().has(u)) {
    let e = c;
    return e.name = u, e.params = {
     ...e.params || {},
     locale: r
    }, e
   }
   return c.name = e, c
  }
  return Qn(r, n, a) && (c.path = `/` + r + c.path), c.path = o(c.path, !0), c
 }
 let p = () => t.currentRoute.value.meta.nuxtI18nInternal ?? {},
  m = (e, t = p()) => r && !!e && Object.keys(t).length > 0 && !t[e],
  h = a.strategy === `prefix_except_default` || a.strategy === `prefix_and_default`,
  g = (t, n, r) => !!t && br(Y(t), e.configuredDefaultLocale, r) === n,
  _ = e => (t, n, r, i) => {
   let a = e(n);
   return a ? (h && g(sr(r), n, i) && J(t) === n && (t = t.slice(n.length + 1) || `/`), ue(a, t)) : t
  },
  v = _(e.getBaseUrl),
  y = _(e.getCanonicalBaseUrl);
 return {
  router: t,
  getLocale: e.getLocale,
  getLocales: e.getLocales,
  getBaseUrl: e.getBaseUrl,
  getRouteBaseName: q,
  getRouteLocalizedParams: p,
  getLocalizedDynamicParams: t => {
   let n = e.getLocalePathPayload?.();
   return n ? n[t] || {} : p()?.[t]
  },
  afterSwitchLocalePath: (t, n) => {
   if (m(n)) return ``;
   if (!a.domains) return t;
   let r = e.getHost() ?? ``,
    i = e.getLocales(),
    o = i.find(e => e.code === n);
   return X(o, r) || !t ? t : v(t, n, o, i)
  },
  getAlternatePath: (t, n) => {
   if (n !== e.getLocale() && m(n)) return ``;
   if (!a.domains || !t) return t;
   let r = e.getLocales();
   return y(t, n, r.find(e => e.code === n), r)
  },
  resolveLocalizedRouteObject: (e, t) => Sr(e) ? f(e, t) : c(e, t)
 }
}

function Q(e) {
 let t = e?._nuxtI18n?.composableCtx;
 if (!t) throw Error(`i18n context is not initialized. Ensure the i18n plugin is installed and the composable is used within a Vue component or setup function.`);
 return t
}

function wr(e, t = S()) {
 let n = Tr(t);
 return {
  ...Cr({
   router: pe(),
   defaultLocale: e.getDefaultLocale(),
   configuredDefaultLocale: e.config.defaultLocale || ``,
   getLocale: e.getLocale,
   getLocales: e.getLocales,
   getBaseUrl: e.getBaseUrl,
   getCanonicalBaseUrl: e.getCanonicalBaseUrl,
   getHost: () => Et({
    xForwardedHost: !0
   }).host,
   getLocalePathPayload: () => !1,
   strategy: `prefix`,
   routing: !0,
   domains: !1,
   trailingSlash: !1,
   strictSeo: !1,
   compactRoutes: !1
  }),
  strictSeo: !1,
  _head: void 0,
  get head() {
   return this._head ??= T({}), this._head
  },
  metaState: {
   htmlAttrs: {},
   meta: [],
   link: []
  },
  seoSettings: {
   dir: !1,
   lang: !1,
   seo: typeof e.config.experimental.strictSeo == `object` && e.config.experimental.strictSeo || !1
  },
  localePathPayload: n,
  routingOptions: {
   defaultLocale: e.config.defaultLocale || ``,
   domains: !1,
   strictCanonicals: e.config.experimental.alternateLinkCanonicalQueries ?? !0,
   hreflangLinks: !0
  }
 }
}

function Tr(e = S()) {
 let t = document.querySelector(`[data-nuxt-i18n-slp="${e._id}"]`)?.textContent;
 return JSON.parse(t || `{}`)
}

function Er(e, t, n = e.getLocale()) {
 if (z(t) && k(t, {
   acceptRelative: !0
  })) return t;
 try {
  return kr(e, t, n).fullPath
 } catch {
  return ``
 }
}

function Dr(e, t, n = e.getLocale()) {
 try {
  return kr(e, t, n)
 } catch {
  return
 }
}

function Or(e) {
 if (!z(e)) return L({}, e);
 if (e[0] === `/`) {
  let {
   pathname: t,
   search: n,
   hash: r
  } = he(e);
  return {
   path: t,
   query: _e(n),
   hash: r
  }
 }
 return {
  name: e
 }
}

function kr(e, t, n) {
 let r = Or(t),
  i = e.resolveLocalizedRouteObject(r, n);
 i.name && (i.path = void 0);
 let a = e.router.resolve(i);
 return a.name ? a : e.router.resolve(t)
}

function Ar(e, t, n = e.router.currentRoute.value) {
 let r = e.getRouteBaseName(n);
 if (!r) return ``;
 let i = Er(e, {
  name: r,
  params: L({}, n.params, e.getLocalizedDynamicParams(t)),
  fullPath: n.fullPath,
  query: n.query,
  hash: n.hash,
  meta: n.meta
 }, t);
 return e.afterSwitchLocalePath(i, t)
}

function jr(e, t = e.getCurrentLanguage(), n = e.getCurrentDirection()) {
 let r = {
  htmlAttrs: {},
  link: [],
  meta: []
 };
 if (e.dir && (r.htmlAttrs.dir = n), e.lang && t && (r.htmlAttrs.lang = t), e.seo) {
  let t = e.strictCanonicals ? e.getRouteWithoutQuery() : void 0,
   n = Nr(e, t),
   i = Fr(e, t);
  r.link = r.link.concat(n, Ir(e, i)), r.meta = r.meta.concat(Rr(e, i), zr(e), Vr(e, Br(e, n)))
 }
 return r
}

function Mr(e) {
 let t = new Map;
 for (let n of e) {
  if (!n.language) {
   console.warn("Locale `language` ISO code is required to generate alternate link");
   continue
  }
  let [e, r] = n.language.split(`-`);
  e && r && (n.isCatchallLocale || !t.has(e)) && t.set(e, n), t.set(n.language, n)
 }
 return t
}

function Nr(e, t = e.strictCanonicals ? e.getRouteWithoutQuery() : void 0) {
 if (!e.hreflangLinks) return [];
 let n = [],
  r = Mr(e.locales),
  i = new Map;
 for (let [a, o] of r.entries()) {
  let r = i.get(o.code) ?? Pr(o.code, e, t);
  if (!r) continue;
  i.set(o.code, r);
  let s = e.strictSeo ? {
   rel: `alternate`,
   href: r,
   hreflang: a
  } : {
   [e.key]: `i18n-alt-${a}`,
   rel: `alternate`,
   href: r,
   hreflang: a
  };
  n.push(s), e.defaultLocale && e.defaultLocale === o.code && n[0].hreflang !== `x-default` && n.unshift(e.strictSeo ? {
   rel: `alternate`,
   href: r,
   hreflang: `x-default`
  } : {
   [e.key]: `i18n-xd`,
   rel: `alternate`,
   href: r,
   hreflang: `x-default`
  })
 }
 return n
}

function Pr(e, t, n = t.strictCanonicals ? t.getRouteWithoutQuery() : void 0) {
 let r = t.getLocalizedRoute(e, n);
 if (r) return ce(ge(r, t.baseUrl), t.strictCanonicals ? Lr(t) : {})
}

function Fr(e, t = e.strictCanonicals ? e.getRouteWithoutQuery() : void 0) {
 let n = e.getLocalizedRoute(e.currentLocale, t);
 return n ? ce(ge(n, e.baseUrl), Lr(e)) : ``
}

function Ir(e, t = Fr(e)) {
 return t ? [e.strictSeo ? {
  rel: `canonical`,
  href: t
 } : {
  [e.key]: `i18n-can`,
  rel: `canonical`,
  href: t
 }] : []
}

function Lr(e, t = e.getCurrentRoute()) {
 if (!e.canonicalQueries.length) return {};
 let n = e.getLocaleRoute(Object.assign({}, t, {
   path: void 0,
   name: e.getRouteBaseName(t)
  }))?.query ?? {},
  r = {};
 for (let t of e.canonicalQueries.filter(e => e in n)) {
  r[t] ??= [];
  for (let e of Hr(n[t])) r[t].push(e || ``)
 }
 return r
}

function Rr(e, t = Fr(e)) {
 return t ? [e.strictSeo ? {
  property: `og:url`,
  content: t
 } : {
  [e.key]: `i18n-og-url`,
  property: `og:url`,
  content: t
 }] : []
}

function zr(e, t = e.getCurrentLanguage()) {
 return t ? [e.strictSeo ? {
  property: `og:locale`,
  content: $(t)
 } : {
  [e.key]: `i18n-og`,
  property: `og:locale`,
  content: $(t)
 }] : []
}

function Br(e, t) {
 let n = e.locales.map(e => e.language || e.code);
 if (!e.strictSeo) return n;
 let r = new Set(t.map(e => e.hreflang));
 return n.filter(e => r.has(e))
}

function Vr(e, t, n = e.getCurrentLanguage()) {
 return t.filter(e => e && e !== n).map(t => e.strictSeo ? {
  property: `og:locale:alternate`,
  content: $(t)
 } : {
  [e.key]: `i18n-og-alt-${t}`,
  property: `og:locale:alternate`,
  content: $(t)
 })
}

function $(e = ``) {
 return e.replace(/-/g, `_`)
}

function Hr(e) {
 return Array.isArray(e) ? e : [e]
}

function Ur(e, t, n = e.getLocale(), r = e.getLocales(), i = e.routingOptions.domains ? e.getBaseUrl(n) : e.getBaseUrl()) {
 let a = r.find(e => e.code === n) || {
   code: n
  },
  o = [...new Set(typeof t.seo == `object` && t.seo?.canonicalQueries || [])],
  s = {
   ...e,
   afterSwitchLocalePath: e.getAlternatePath
  };
 if (!i && !e.routingOptions.domains) {
  if (e.strictSeo) throw Error("I18n `baseUrl` is required to generate valid SEO tag links.");
  console.warn("I18n `baseUrl` is required to generate valid SEO tag links.")
 }
 return {
  ...t,
  key: e.strictSeo ? `key` : `id`,
  strictSeo: e.strictSeo,
  locales: r,
  currentLocale: n,
  baseUrl: i,
  canonicalQueries: o,
  hreflangLinks: e.routingOptions.hreflangLinks,
  defaultLocale: e.routingOptions.defaultLocale,
  strictCanonicals: e.strictSeo || e.routingOptions.strictCanonicals,
  getRouteBaseName: e.getRouteBaseName,
  getCurrentRoute: () => e.router.currentRoute.value,
  getCurrentLanguage: () => a.language,
  getCurrentDirection: () => a.dir || `ltr`,
  getLocaleRoute: t => Dr(e, t),
  getLocalizedRoute: (e, t) => Ar(s, e, t),
  getRouteWithoutQuery: () => {
   try {
    return L({}, e.router.resolve({
     query: {}
    }), {
     meta: e.router.currentRoute.value.meta
    })
   } catch {
    return
   }
  }
 }
}

function Wr(e, {
 dir: t = !0,
 lang: n = !0,
 seo: r = !0
}) {
 return jr(Ur(e, {
  dir: t,
  lang: n,
  seo: r
 }))
}

function Gr(e = S()) {
 let t = Q(e);
 return e => {
  if (e != null) return t.getRouteBaseName(e) || void 0
 }
}

function Kr(e = S()) {
 let t = Q(e);
 return (e, n) => Er(t, e, n)
}

function qr(e = S()) {
 let t = Q(e);
 return (e, n) => Dr(t, e, n)
}

function Jr(e = S()) {
 let t = Q(e);
 return e => Ar(t, e)
}

function Yr() {
 let e = F(`lang`, () => window.location.pathname.substring(1, 3)),
  t = F(`availableLangs`, () => []);

 function n(n) {
  t.value.length > 0 && !t.value.includes(n) && (n = `en`), e.value = n
 }
 return {
  availableLangs: t,
  lang: e,
  setLang: n
 }
}

function Xr() {
 let e = F(`env`, () => null),
  t = {
   DEV: `dev`,
   STAGING: `staging`,
   PRODUCTION: `prod`
  };

 function n(t) {
  e.value = t
 }
 return {
  setEnv: n,
  isDev: o(() => e.value === t.DEV),
  isStaging: o(() => e.value === t.STAGING),
  isProduction: o(() => e.value === t.PRODUCTION)
 }
}

function Zr() {
 let {
  lang: e
 } = Yr(), {
  isDev: t,
  isStaging: n
 } = Xr();

 function r(t = !1) {
  let n = `https://${window.location.host}`;
  return t && (n += `/${e.value}`), n
 }

 function i() {
  return `https://${t.value?`local`:n.value?`staging`:`www`}.instant-gaming.com`
 }

 function a() {
  return t.value ? `https://s1.local.gaming-cdn.com` : `https://gaming-cdn.com`
 }

 function o() {
  return `https://auth.${t.value?`local.`:n.value?`staging.`:``}instant-gaming.com`
 }
 return {
  getCDNDomain: a,
  getInstantGamingDomain: i,
  getNewsDomain: r,
  getAuthDomain: o
 }
}

function Qr() {
 let e = F(`defines`, () => {});

 function t(t) {
  e.value = t
 }

 function n(t) {
  return e.value[t] ? e.value[t] : ``
 }
 return {
  setDefines: t,
  defines: e,
  t: n
 }
}

function $r() {
 let e = F(`mediaRules`, () => ({})),
  t = Object.freeze({
   COVER: `cover`,
   IMAGE: `image`
  }),
  n = Object.freeze({
   ARTICLE: `article`,
   LISTING: `listing`,
   HIGHLIGHT: `highlight`,
   SCREENSHOT: `screenshot`
  }),
  r = Object.freeze({
   "96_55": `96x55`,
   "150_86": `150x86`,
   "250_143": `250x143`,
   "380_218": `380x218`,
   "450_258": `450x258`,
   "616_353": `616x353`
  });

 function i(t, n) {
  return !(t in e.value) || !(n in e.value[t]) ? !1 : Object.keys(e.value[t][n]).filter(e => e !== "default").map(r => ({
   maxWidth: r,
   size: e.value[t][n][r]
  }))
 }

 function a(t, n) {
  return !(t in e.value) || !(n in e.value[t]) ? !1 : e.value[t][n].default
 }

 function o() {
  return Object.values(t)
 }

 function s(t) {
  e.value = t
 }
 return {
  Medias: t,
  MediasType: n,
  getMediasAsArray: o,
  getMediaSrcset: i,
  getMediaOriginalSize: a,
  setMediaRules: s,
  ProductCoverSize: r
 }
}

function ei() {
 let e = F(`routes`, () => {}),
  t = Kr(),
  {
   getInstantGamingDomain: n,
   getNewsDomain: r,
   getCDNDomain: i,
   getAuthDomain: a
  } = Zr(),
  {
   lang: o
  } = Yr(),
  {
   t: s
  } = Qr(),
  {
   Medias: c,
   getMediasAsArray: l,
   ProductCoverSize: u
  } = $r(),
  d = g();

 function f(t) {
  e.value = t
 }

 function p(e) {
  return t({
   name: `articles-id`,
   params: {
    id: `${e.id}-${e.seo_name}`
   }
  })
 }

 function m(e) {
  return t({
   name: `categories-slug`,
   params: {
    slug: e
   }
  })
 }

 function h(e) {
  return `${r()}${p(e)}`
 }

 function _(e, t, n, r, a = null) {
  if (l().includes(r)) return a === `original` ? `${i()}/images/news/articles/${e}/${r}/${t}-${n}.jpg` : `${i()}/images/news/articles/${e}/${r}/${a}/${t}-${n}.jpg`
 }

 function v(e) {
  return `${r()}${T()}/${d.public.apiBase}/${e}`
 }

 function y(e) {
  let t = n();
  return e.startsWith(`authentication`) && (t = a()), `${t+T()}/${e}`
 }

 function b() {
  return `${n()}${T(!0)}`
 }

 function x() {
  return `${n()}${T(!0)}${s(`_URL_UPCOMING_GAMES_`)}/`
 }

 function S(e) {
  return `${n()}${T()}/${e.prod_id}-${s(`_URL_BUY_`)}-${e.seo_name}/`
 }

 function C(e) {
  return `${n()}${T()}/${e}/`
 }

 function w(e, t = u[`380_218`]) {
  return `${i()}/images/products/${e.prod_id}/${t}/${e.seo_name}-cover.jpg?v=${Math.ceil(Date.now()/1e3)}`
 }

 function T(e = !1) {
  return e ? `/${o.value}/` : `/${o.value}`
 }

 function E(e, t = {}) {
  let n = new URL(e);
  return t.source ||= `ign`, n.searchParams.keys().filter(e => e.startsWith(`utm_`)).forEach(e => n.searchParams.delete(e)), n.searchParams.set(`utm_source`, t.source), t.medium && n.searchParams.set(`utm_medium`, t.medium), t.campaign && n.searchParams.set(`utm_campaign`, t.campaign), n.toString()
 }

 function D(e) {
  return !!e?.startsWith(`https://discord.com/channels/`)
 }

 function O(e, t = 60, n = 15) {
  if (e.length <= t) return e;
  let r = t - n - 5;
  return `${e.slice(0,r)}[...]${e.slice(-n)}`
 }
 return {
  setRoutes: f,
  routes: e,
  buildArticleRoute: p,
  buildCategoryRoute: m,
  buildMediaUrl: _,
  buildCanonicalUrl: h,
  buildUrlWithUtm: E,
  getAPIUrl: v,
  getInstantGamingUrl: C,
  getInstantGamingAPIUrl: y,
  getInstantGamingProductUrl: S,
  getInstantGamingProductCoverUrl: w,
  getInstantGamingHomeUrl: b,
  getInstantGamingUpcomingGamesUrl: x,
  isDiscordChannelUrl: D,
  cropUrl: O
 }
}
export {
 Zt as $, q as A, Wt as B, X as C, nr as D, mr as E, _n as F, Rt as G, R as H, $t as I, B as J, Gt as K, Pt as L, An as M, L as N, J as O, Bt as P, z as Q, Nt as R, fr as S, lr as T, Kt as U, jt as V, It as W, qt as X, Yt as Y, Lt as Z, Z as _, Xr as a, Ot as at, ur as b, qr as c, At as ct, Wr as d, vt as dt, Mt as et, Er as f, Xe as ft, hr as g, Q as h, Zr as i, Qt as it, Kn as j, Xn as k, Gr as l, F as lt, wr as m, qe as mt, $r as n, Xt as nt, Yr as o, kt as ot, Ar as p, Ye as pt, Ft as q, Qr as r, V as rt, Kr as s, I as st, ei as t, hn as tt, Jr as u, Et as ut, br as v, or as w, pr as x, xr as y, Ht as z
};