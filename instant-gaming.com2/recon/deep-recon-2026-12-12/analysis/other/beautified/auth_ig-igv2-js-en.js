window.loadScript = (function() {
 const pending = {};
 return function(url) {
  if (!(url in pending)) {
   pending[url] = new Promise(function(resolve, reject) {
    const script = document.createElement('script');
    const version = window.ASSETS_VERSION;
    const isLocalPath = url.startsWith('/') && !url.startsWith('//');
    script.src = version && isLocalPath ? url + '?v=' + version : url;
    script.onload = resolve;
    script.onerror = function() {
     delete pending[url];
     reject(new Error('Unable to load ' + url));
    };
    document.head.appendChild(script);
   });
  }
  return pending[url];
 };
})();;
! function(e, n, o) {
 var r = /\+/g;

 function t(e) {
  return e
 }

 function i(e) {
  return decodeURIComponent(e.replace(r, " "))
 }
 var u = e.cookie = function(o, r, a) {
  if (void 0 !== r) {
   if (a = e.extend({}, u.defaults, a), null === r && (a.expires = -1), "number" == typeof a.expires) {
    var s = a.expires,
     p = a.expires = new Date;
    p.setDate(p.getDate() + s)
   }
   return r = u.json ? JSON.stringify(r) : String(r), n.cookie = [encodeURIComponent(o), "=", u.raw ? r : encodeURIComponent(r), a.expires ? "; expires=" + a.expires.toUTCString() : "", a.path ? "; path=" + a.path : "", a.domain ? "; domain=" + a.domain : "", a.secure ? "; secure" : ""].join("")
  }
  for (var c = u.raw ? t : i, f = n.cookie.split("; "), l = 0, d = f.length; l < d; l++) {
   var m = f[l].split("=");
   if (c(m.shift()) === o) {
    var v = c(m.join("="));
    return u.json ? JSON.parse(v) : v
   }
  }
  return null
 };
 u.defaults = {}, e.removeCookie = function(n, o) {
  return null !== e.cookie(n) && (e.cookie(n, null, o), !0)
 }
}(jQuery, document);;
/*! sprintf-js v1.1.2 | Copyright (c) 2007-present, Alexandru Mărășteanu <hello@alexei.ro> | BSD-3-Clause */
! function() {
 "use strict";
 var g = {
  not_string: /[^s]/,
  not_bool: /[^t]/,
  not_type: /[^T]/,
  not_primitive: /[^v]/,
  number: /[diefg]/,
  numeric_arg: /[bcdiefguxX]/,
  json: /[j]/,
  not_json: /[^j]/,
  text: /^[^\x25]+/,
  modulo: /^\x25{2}/,
  placeholder: /^\x25(?:([1-9]\d*)\$|\(([^)]+)\))?(\+)?(0|'[^$])?(-)?(\d+)?(?:\.(\d+))?([b-gijostTuvxX])/,
  key: /^([a-z_][a-z_\d]*)/i,
  key_access: /^\.([a-z_][a-z_\d]*)/i,
  index_access: /^\[(\d+)\]/,
  sign: /^[+-]/
 };

 function y(e) {
  return function(e, t) {
   var r, n, i, s, a, o, p, c, l, u = 1,
    f = e.length,
    d = "";
   for (n = 0; n < f; n++)
    if ("string" == typeof e[n]) d += e[n];
    else if ("object" == typeof e[n]) {
    if ((s = e[n]).keys)
     for (r = t[u], i = 0; i < s.keys.length; i++) {
      if (null == r) throw new Error(y('[sprintf] Cannot access property "%s" of undefined value "%s"', s.keys[i], s.keys[i - 1]));
      r = r[s.keys[i]]
     } else r = s.param_no ? t[s.param_no] : t[u++];
    if (g.not_type.test(s.type) && g.not_primitive.test(s.type) && r instanceof Function && (r = r()), g.numeric_arg.test(s.type) && "number" != typeof r && isNaN(r)) throw new TypeError(y("[sprintf] expecting number but found %T", r));
    switch (g.number.test(s.type) && (c = 0 <= r), s.type) {
     case "b":
      r = parseInt(r, 10).toString(2);
      break;
     case "c":
      r = String.fromCharCode(parseInt(r, 10));
      break;
     case "d":
     case "i":
      r = parseInt(r, 10);
      break;
     case "j":
      r = JSON.stringify(r, null, s.width ? parseInt(s.width) : 0);
      break;
     case "e":
      r = s.precision ? parseFloat(r).toExponential(s.precision) : parseFloat(r).toExponential();
      break;
     case "f":
      r = s.precision ? parseFloat(r).toFixed(s.precision) : parseFloat(r);
      break;
     case "g":
      r = s.precision ? String(Number(r.toPrecision(s.precision))) : parseFloat(r);
      break;
     case "o":
      r = (parseInt(r, 10) >>> 0).toString(8);
      break;
     case "s":
      r = String(r), r = s.precision ? r.substring(0, s.precision) : r;
      break;
     case "t":
      r = String(!!r), r = s.precision ? r.substring(0, s.precision) : r;
      break;
     case "T":
      r = Object.prototype.toString.call(r).slice(8, -1).toLowerCase(), r = s.precision ? r.substring(0, s.precision) : r;
      break;
     case "u":
      r = parseInt(r, 10) >>> 0;
      break;
     case "v":
      r = r.valueOf(), r = s.precision ? r.substring(0, s.precision) : r;
      break;
     case "x":
      r = (parseInt(r, 10) >>> 0).toString(16);
      break;
     case "X":
      r = (parseInt(r, 10) >>> 0).toString(16).toUpperCase()
    }
    g.json.test(s.type) ? d += r : (!g.number.test(s.type) || c && !s.sign ? l = "" : (l = c ? "+" : "-", r = r.toString().replace(g.sign, "")), o = s.pad_char ? "0" === s.pad_char ? "0" : s.pad_char.charAt(1) : " ", p = s.width - (l + r).length, a = s.width && 0 < p ? o.repeat(p) : "", d += s.align ? l + r + a : "0" === o ? l + a + r : a + l + r)
   }
   return d
  }(function(e) {
   if (p[e]) return p[e];
   var t, r = e,
    n = [],
    i = 0;
   for (; r;) {
    if (null !== (t = g.text.exec(r))) n.push(t[0]);
    else if (null !== (t = g.modulo.exec(r))) n.push("%");
    else {
     if (null === (t = g.placeholder.exec(r))) throw new SyntaxError("[sprintf] unexpected placeholder");
     if (t[2]) {
      i |= 1;
      var s = [],
       a = t[2],
       o = [];
      if (null === (o = g.key.exec(a))) throw new SyntaxError("[sprintf] failed to parse named argument key");
      for (s.push(o[1]);
       "" !== (a = a.substring(o[0].length));)
       if (null !== (o = g.key_access.exec(a))) s.push(o[1]);
       else {
        if (null === (o = g.index_access.exec(a))) throw new SyntaxError("[sprintf] failed to parse named argument key");
        s.push(o[1])
       } t[2] = s
     } else i |= 2;
     if (3 === i) throw new Error("[sprintf] mixing positional and named placeholders is not (yet) supported");
     n.push({
      placeholder: t[0],
      param_no: t[1],
      keys: t[2],
      sign: t[3],
      pad_char: t[4],
      align: t[5],
      width: t[6],
      precision: t[7],
      type: t[8]
     })
    }
    r = r.substring(t[0].length)
   }
   return p[e] = n
  }(e), arguments)
 }

 function e(e, t) {
  return y.apply(null, [e].concat(t || []))
 }
 var p = Object.create(null);
 "undefined" != typeof exports && (exports.sprintf = y, exports.vsprintf = e), "undefined" != typeof window && (window.sprintf = y, window.vsprintf = e, "function" == typeof define && define.amd && define(function() {
  return {
   sprintf: y,
   vsprintf: e
  }
 }))
}();;
! function(e, t) {
 "object" == typeof exports && "undefined" != typeof module ? module.exports = t() : "function" == typeof define && define.amd ? define(t) : e.moment = t()
}(this, function() {
 "use strict";
 var H;

 function f() {
  return H.apply(null, arguments)
 }

 function a(e) {
  return e instanceof Array || "[object Array]" === Object.prototype.toString.call(e)
 }

 function F(e) {
  return null != e && "[object Object]" === Object.prototype.toString.call(e)
 }

 function c(e, t) {
  return Object.prototype.hasOwnProperty.call(e, t)
 }

 function L(e) {
  if (Object.getOwnPropertyNames) return 0 === Object.getOwnPropertyNames(e).length;
  for (var t in e)
   if (c(e, t)) return;
  return 1
 }

 function o(e) {
  return void 0 === e
 }

 function u(e) {
  return "number" == typeof e || "[object Number]" === Object.prototype.toString.call(e)
 }

 function V(e) {
  return e instanceof Date || "[object Date]" === Object.prototype.toString.call(e)
 }

 function G(e, t) {
  for (var n = [], s = e.length, i = 0; i < s; ++i) n.push(t(e[i], i));
  return n
 }

 function E(e, t) {
  for (var n in t) c(t, n) && (e[n] = t[n]);
  return c(t, "toString") && (e.toString = t.toString), c(t, "valueOf") && (e.valueOf = t.valueOf), e
 }

 function l(e, t, n, s) {
  return Pt(e, t, n, s, !0).utc()
 }

 function m(e) {
  return null == e._pf && (e._pf = {
   empty: !1,
   unusedTokens: [],
   unusedInput: [],
   overflow: -2,
   charsLeftOver: 0,
   nullInput: !1,
   invalidEra: null,
   invalidMonth: null,
   invalidFormat: !1,
   userInvalidated: !1,
   iso: !1,
   parsedDateParts: [],
   era: null,
   meridiem: null,
   rfc2822: !1,
   weekdayMismatch: !1
  }), e._pf
 }

 function A(e) {
  if (null == e._isValid) {
   var t = m(e),
    n = j.call(t.parsedDateParts, function(e) {
     return null != e
    }),
    n = !isNaN(e._d.getTime()) && t.overflow < 0 && !t.empty && !t.invalidEra && !t.invalidMonth && !t.invalidWeekday && !t.weekdayMismatch && !t.nullInput && !t.invalidFormat && !t.userInvalidated && (!t.meridiem || t.meridiem && n);
   if (e._strict && (n = n && 0 === t.charsLeftOver && 0 === t.unusedTokens.length && void 0 === t.bigHour), null != Object.isFrozen && Object.isFrozen(e)) return n;
   e._isValid = n
  }
  return e._isValid
 }

 function I(e) {
  var t = l(NaN);
  return null != e ? E(m(t), e) : m(t).userInvalidated = !0, t
 }
 var j = Array.prototype.some || function(e) {
   for (var t = Object(this), n = t.length >>> 0, s = 0; s < n; s++)
    if (s in t && e.call(this, t[s], s, t)) return !0;
   return !1
  },
  Z = f.momentProperties = [],
  z = !1;

 function $(e, t) {
  var n, s, i, r = Z.length;
  if (o(t._isAMomentObject) || (e._isAMomentObject = t._isAMomentObject), o(t._i) || (e._i = t._i), o(t._f) || (e._f = t._f), o(t._l) || (e._l = t._l), o(t._strict) || (e._strict = t._strict), o(t._tzm) || (e._tzm = t._tzm), o(t._isUTC) || (e._isUTC = t._isUTC), o(t._offset) || (e._offset = t._offset), o(t._pf) || (e._pf = m(t)), o(t._locale) || (e._locale = t._locale), 0 < r)
   for (n = 0; n < r; n++) o(i = t[s = Z[n]]) || (e[s] = i);
  return e
 }

 function q(e) {
  $(this, e), this._d = new Date(null != e._d ? e._d.getTime() : NaN), this.isValid() || (this._d = new Date(NaN)), !1 === z && (z = !0, f.updateOffset(this), z = !1)
 }

 function h(e) {
  return e instanceof q || null != e && null != e._isAMomentObject
 }

 function B(e) {
  !1 === f.suppressDeprecationWarnings && "undefined" != typeof console && console.warn && console.warn("Deprecation warning: " + e)
 }

 function e(r, a) {
  var o = !0;
  return E(function() {
   if (null != f.deprecationHandler && f.deprecationHandler(null, r), o) {
    for (var e, t, n = [], s = arguments.length, i = 0; i < s; i++) {
     if (e = "", "object" == typeof arguments[i]) {
      for (t in e += "\n[" + i + "] ", arguments[0]) c(arguments[0], t) && (e += t + ": " + arguments[0][t] + ", ");
      e = e.slice(0, -2)
     } else e = arguments[i];
     n.push(e)
    }
    B(r + "\nArguments: " + Array.prototype.slice.call(n).join("") + "\n" + (new Error).stack), o = !1
   }
   return a.apply(this, arguments)
  }, a)
 }
 var J = {};

 function Q(e, t) {
  null != f.deprecationHandler && f.deprecationHandler(e, t), J[e] || (B(t), J[e] = !0)
 }

 function d(e) {
  return "undefined" != typeof Function && e instanceof Function || "[object Function]" === Object.prototype.toString.call(e)
 }

 function X(e, t) {
  var n, s = E({}, e);
  for (n in t) c(t, n) && (F(e[n]) && F(t[n]) ? (s[n] = {}, E(s[n], e[n]), E(s[n], t[n])) : null != t[n] ? s[n] = t[n] : delete s[n]);
  for (n in e) c(e, n) && !c(t, n) && F(e[n]) && (s[n] = E({}, s[n]));
  return s
 }

 function K(e) {
  null != e && this.set(e)
 }
 f.suppressDeprecationWarnings = !1, f.deprecationHandler = null;
 var ee = Object.keys || function(e) {
  var t, n = [];
  for (t in e) c(e, t) && n.push(t);
  return n
 };

 function r(e, t, n) {
  var s = "" + Math.abs(e);
  return (0 <= e ? n ? "+" : "" : "-") + Math.pow(10, Math.max(0, t - s.length)).toString().substr(1) + s
 }
 var te = /(\[[^\[]*\])|(\\)?([Hh]mm(ss)?|Mo|MM?M?M?|Do|DDDo|DD?D?D?|ddd?d?|do?|w[o|w]?|W[o|W]?|Qo?|N{1,5}|YYYYYY|YYYYY|YYYY|YY|y{2,4}|yo?|gg(ggg?)?|GG(GGG?)?|e|E|a|A|hh?|HH?|kk?|mm?|ss?|S{1,9}|x|X|zz?|ZZ?|.)/g,
  ne = /(\[[^\[]*\])|(\\)?(LTS|LT|LL?L?L?|l{1,4})/g,
  se = {},
  ie = {};

 function s(e, t, n, s) {
  var i = "string" == typeof s ? function() {
   return this[s]()
  } : s;
  e && (ie[e] = i), t && (ie[t[0]] = function() {
   return r(i.apply(this, arguments), t[1], t[2])
  }), n && (ie[n] = function() {
   return this.localeData().ordinal(i.apply(this, arguments), e)
  })
 }

 function re(e, t) {
  return e.isValid() ? (t = ae(t, e.localeData()), se[t] = se[t] || function(s) {
   for (var e, i = s.match(te), t = 0, r = i.length; t < r; t++) ie[i[t]] ? i[t] = ie[i[t]] : i[t] = (e = i[t]).match(/\[[\s\S]/) ? e.replace(/^\[|\]$/g, "") : e.replace(/\\/g, "");
   return function(e) {
    for (var t = "", n = 0; n < r; n++) t += d(i[n]) ? i[n].call(e, s) : i[n];
    return t
   }
  }(t), se[t](e)) : e.localeData().invalidDate()
 }

 function ae(e, t) {
  var n = 5;

  function s(e) {
   return t.longDateFormat(e) || e
  }
  for (ne.lastIndex = 0; 0 <= n && ne.test(e);) e = e.replace(ne, s), ne.lastIndex = 0, --n;
  return e
 }
 var oe = {};

 function t(e, t) {
  var n = e.toLowerCase();
  oe[n] = oe[n + "s"] = oe[t] = e
 }

 function _(e) {
  return "string" == typeof e ? oe[e] || oe[e.toLowerCase()] : void 0
 }

 function ue(e) {
  var t, n, s = {};
  for (n in e) c(e, n) && (t = _(n)) && (s[t] = e[n]);
  return s
 }
 var le = {};

 function n(e, t) {
  le[e] = t
 }

 function he(e) {
  return e % 4 == 0 && e % 100 != 0 || e % 400 == 0
 }

 function y(e) {
  return e < 0 ? Math.ceil(e) || 0 : Math.floor(e)
 }

 function g(e) {
  var e = +e,
   t = 0;
  return t = 0 != e && isFinite(e) ? y(e) : t
 }

 function de(t, n) {
  return function(e) {
   return null != e ? (fe(this, t, e), f.updateOffset(this, n), this) : ce(this, t)
  }
 }

 function ce(e, t) {
  return e.isValid() ? e._d["get" + (e._isUTC ? "UTC" : "") + t]() : NaN
 }

 function fe(e, t, n) {
  e.isValid() && !isNaN(n) && ("FullYear" === t && he(e.year()) && 1 === e.month() && 29 === e.date() ? (n = g(n), e._d["set" + (e._isUTC ? "UTC" : "") + t](n, e.month(), We(n, e.month()))) : e._d["set" + (e._isUTC ? "UTC" : "") + t](n))
 }
 var i = /\d/,
  w = /\d\d/,
  me = /\d{3}/,
  _e = /\d{4}/,
  ye = /[+-]?\d{6}/,
  p = /\d\d?/,
  ge = /\d\d\d\d?/,
  we = /\d\d\d\d\d\d?/,
  pe = /\d{1,3}/,
  ke = /\d{1,4}/,
  ve = /[+-]?\d{1,6}/,
  Me = /\d+/,
  De = /[+-]?\d+/,
  Se = /Z|[+-]\d\d:?\d\d/gi,
  Ye = /Z|[+-]\d\d(?::?\d\d)?/gi,
  k = /[0-9]{0,256}['a-z\u00A0-\u05FF\u0700-\uD7FF\uF900-\uFDCF\uFDF0-\uFF07\uFF10-\uFFEF]{1,256}|[\u0600-\u06FF\/]{1,256}(\s*?[\u0600-\u06FF]{1,256}){1,2}/i;

 function v(e, n, s) {
  be[e] = d(n) ? n : function(e, t) {
   return e && s ? s : n
  }
 }

 function Oe(e, t) {
  return c(be, e) ? be[e](t._strict, t._locale) : new RegExp(M(e.replace("\\", "").replace(/\\(\[)|\\(\])|\[([^\]\[]*)\]|\\(.)/g, function(e, t, n, s, i) {
   return t || n || s || i
  })))
 }

 function M(e) {
  return e.replace(/[-\/\\^$*+?.()|[\]{}]/g, "\\$&")
 }
 var be = {},
  xe = {};

 function D(e, n) {
  var t, s, i = n;
  for ("string" == typeof e && (e = [e]), u(n) && (i = function(e, t) {
    t[n] = g(e)
   }), s = e.length, t = 0; t < s; t++) xe[e[t]] = i
 }

 function Te(e, i) {
  D(e, function(e, t, n, s) {
   n._w = n._w || {}, i(e, n._w, n, s)
  })
 }
 var S, Y = 0,
  O = 1,
  b = 2,
  x = 3,
  T = 4,
  N = 5,
  Ne = 6,
  Pe = 7,
  Re = 8;

 function We(e, t) {
  if (isNaN(e) || isNaN(t)) return NaN;
  var n = (t % (n = 12) + n) % n;
  return e += (t - n) / 12, 1 == n ? he(e) ? 29 : 28 : 31 - n % 7 % 2
 }
 S = Array.prototype.indexOf || function(e) {
  for (var t = 0; t < this.length; ++t)
   if (this[t] === e) return t;
  return -1
 }, s("M", ["MM", 2], "Mo", function() {
  return this.month() + 1
 }), s("MMM", 0, 0, function(e) {
  return this.localeData().monthsShort(this, e)
 }), s("MMMM", 0, 0, function(e) {
  return this.localeData().months(this, e)
 }), t("month", "M"), n("month", 8), v("M", p), v("MM", p, w), v("MMM", function(e, t) {
  return t.monthsShortRegex(e)
 }), v("MMMM", function(e, t) {
  return t.monthsRegex(e)
 }), D(["M", "MM"], function(e, t) {
  t[O] = g(e) - 1
 }), D(["MMM", "MMMM"], function(e, t, n, s) {
  s = n._locale.monthsParse(e, s, n._strict);
  null != s ? t[O] = s : m(n).invalidMonth = e
 });
 var Ce = "January_February_March_April_May_June_July_August_September_October_November_December".split("_"),
  Ue = "Jan_Feb_Mar_Apr_May_Jun_Jul_Aug_Sep_Oct_Nov_Dec".split("_"),
  He = /D[oD]?(\[[^\[\]]*\]|\s)+MMMM?/,
  Fe = k,
  Le = k;

 function Ve(e, t) {
  var n;
  if (e.isValid()) {
   if ("string" == typeof t)
    if (/^\d+$/.test(t)) t = g(t);
    else if (!u(t = e.localeData().monthsParse(t))) return;
   n = Math.min(e.date(), We(e.year(), t)), e._d["set" + (e._isUTC ? "UTC" : "") + "Month"](t, n)
  }
 }

 function Ge(e) {
  return null != e ? (Ve(this, e), f.updateOffset(this, !0), this) : ce(this, "Month")
 }

 function Ee() {
  function e(e, t) {
   return t.length - e.length
  }
  for (var t, n = [], s = [], i = [], r = 0; r < 12; r++) t = l([2e3, r]), n.push(this.monthsShort(t, "")), s.push(this.months(t, "")), i.push(this.months(t, "")), i.push(this.monthsShort(t, ""));
  for (n.sort(e), s.sort(e), i.sort(e), r = 0; r < 12; r++) n[r] = M(n[r]), s[r] = M(s[r]);
  for (r = 0; r < 24; r++) i[r] = M(i[r]);
  this._monthsRegex = new RegExp("^(" + i.join("|") + ")", "i"), this._monthsShortRegex = this._monthsRegex, this._monthsStrictRegex = new RegExp("^(" + s.join("|") + ")", "i"), this._monthsShortStrictRegex = new RegExp("^(" + n.join("|") + ")", "i")
 }

 function Ae(e) {
  return he(e) ? 366 : 365
 }
 s("Y", 0, 0, function() {
  var e = this.year();
  return e <= 9999 ? r(e, 4) : "+" + e
 }), s(0, ["YY", 2], 0, function() {
  return this.year() % 100
 }), s(0, ["YYYY", 4], 0, "year"), s(0, ["YYYYY", 5], 0, "year"), s(0, ["YYYYYY", 6, !0], 0, "year"), t("year", "y"), n("year", 1), v("Y", De), v("YY", p, w), v("YYYY", ke, _e), v("YYYYY", ve, ye), v("YYYYYY", ve, ye), D(["YYYYY", "YYYYYY"], Y), D("YYYY", function(e, t) {
  t[Y] = 2 === e.length ? f.parseTwoDigitYear(e) : g(e)
 }), D("YY", function(e, t) {
  t[Y] = f.parseTwoDigitYear(e)
 }), D("Y", function(e, t) {
  t[Y] = parseInt(e, 10)
 }), f.parseTwoDigitYear = function(e) {
  return g(e) + (68 < g(e) ? 1900 : 2e3)
 };
 var Ie = de("FullYear", !0);

 function je(e, t, n, s, i, r, a) {
  var o;
  return e < 100 && 0 <= e ? (o = new Date(e + 400, t, n, s, i, r, a), isFinite(o.getFullYear()) && o.setFullYear(e)) : o = new Date(e, t, n, s, i, r, a), o
 }

 function Ze(e) {
  var t;
  return e < 100 && 0 <= e ? ((t = Array.prototype.slice.call(arguments))[0] = e + 400, t = new Date(Date.UTC.apply(null, t)), isFinite(t.getUTCFullYear()) && t.setUTCFullYear(e)) : t = new Date(Date.UTC.apply(null, arguments)), t
 }

 function ze(e, t, n) {
  n = 7 + t - n;
  return n - (7 + Ze(e, 0, n).getUTCDay() - t) % 7 - 1
 }

 function $e(e, t, n, s, i) {
  var r, t = 1 + 7 * (t - 1) + (7 + n - s) % 7 + ze(e, s, i),
   n = t <= 0 ? Ae(r = e - 1) + t : t > Ae(e) ? (r = e + 1, t - Ae(e)) : (r = e, t);
  return {
   year: r,
   dayOfYear: n
  }
 }

 function qe(e, t, n) {
  var s, i, r = ze(e.year(), t, n),
   r = Math.floor((e.dayOfYear() - r - 1) / 7) + 1;
  return r < 1 ? s = r + P(i = e.year() - 1, t, n) : r > P(e.year(), t, n) ? (s = r - P(e.year(), t, n), i = e.year() + 1) : (i = e.year(), s = r), {
   week: s,
   year: i
  }
 }

 function P(e, t, n) {
  var s = ze(e, t, n),
   t = ze(e + 1, t, n);
  return (Ae(e) - s + t) / 7
 }
 s("w", ["ww", 2], "wo", "week"), s("W", ["WW", 2], "Wo", "isoWeek"), t("week", "w"), t("isoWeek", "W"), n("week", 5), n("isoWeek", 5), v("w", p), v("ww", p, w), v("W", p), v("WW", p, w), Te(["w", "ww", "W", "WW"], function(e, t, n, s) {
  t[s.substr(0, 1)] = g(e)
 });

 function Be(e, t) {
  return e.slice(t, 7).concat(e.slice(0, t))
 }
 s("d", 0, "do", "day"), s("dd", 0, 0, function(e) {
  return this.localeData().weekdaysMin(this, e)
 }), s("ddd", 0, 0, function(e) {
  return this.localeData().weekdaysShort(this, e)
 }), s("dddd", 0, 0, function(e) {
  return this.localeData().weekdays(this, e)
 }), s("e", 0, 0, "weekday"), s("E", 0, 0, "isoWeekday"), t("day", "d"), t("weekday", "e"), t("isoWeekday", "E"), n("day", 11), n("weekday", 11), n("isoWeekday", 11), v("d", p), v("e", p), v("E", p), v("dd", function(e, t) {
  return t.weekdaysMinRegex(e)
 }), v("ddd", function(e, t) {
  return t.weekdaysShortRegex(e)
 }), v("dddd", function(e, t) {
  return t.weekdaysRegex(e)
 }), Te(["dd", "ddd", "dddd"], function(e, t, n, s) {
  s = n._locale.weekdaysParse(e, s, n._strict);
  null != s ? t.d = s : m(n).invalidWeekday = e
 }), Te(["d", "e", "E"], function(e, t, n, s) {
  t[s] = g(e)
 });
 var Je = "Sunday_Monday_Tuesday_Wednesday_Thursday_Friday_Saturday".split("_"),
  Qe = "Sun_Mon_Tue_Wed_Thu_Fri_Sat".split("_"),
  Xe = "Su_Mo_Tu_We_Th_Fr_Sa".split("_"),
  Ke = k,
  et = k,
  tt = k;

 function nt() {
  function e(e, t) {
   return t.length - e.length
  }
  for (var t, n, s, i = [], r = [], a = [], o = [], u = 0; u < 7; u++) s = l([2e3, 1]).day(u), t = M(this.weekdaysMin(s, "")), n = M(this.weekdaysShort(s, "")), s = M(this.weekdays(s, "")), i.push(t), r.push(n), a.push(s), o.push(t), o.push(n), o.push(s);
  i.sort(e), r.sort(e), a.sort(e), o.sort(e), this._weekdaysRegex = new RegExp("^(" + o.join("|") + ")", "i"), this._weekdaysShortRegex = this._weekdaysRegex, this._weekdaysMinRegex = this._weekdaysRegex, this._weekdaysStrictRegex = new RegExp("^(" + a.join("|") + ")", "i"), this._weekdaysShortStrictRegex = new RegExp("^(" + r.join("|") + ")", "i"), this._weekdaysMinStrictRegex = new RegExp("^(" + i.join("|") + ")", "i")
 }

 function st() {
  return this.hours() % 12 || 12
 }

 function it(e, t) {
  s(e, 0, 0, function() {
   return this.localeData().meridiem(this.hours(), this.minutes(), t)
  })
 }

 function rt(e, t) {
  return t._meridiemParse
 }
 s("H", ["HH", 2], 0, "hour"), s("h", ["hh", 2], 0, st), s("k", ["kk", 2], 0, function() {
  return this.hours() || 24
 }), s("hmm", 0, 0, function() {
  return "" + st.apply(this) + r(this.minutes(), 2)
 }), s("hmmss", 0, 0, function() {
  return "" + st.apply(this) + r(this.minutes(), 2) + r(this.seconds(), 2)
 }), s("Hmm", 0, 0, function() {
  return "" + this.hours() + r(this.minutes(), 2)
 }), s("Hmmss", 0, 0, function() {
  return "" + this.hours() + r(this.minutes(), 2) + r(this.seconds(), 2)
 }), it("a", !0), it("A", !1), t("hour", "h"), n("hour", 13), v("a", rt), v("A", rt), v("H", p), v("h", p), v("k", p), v("HH", p, w), v("hh", p, w), v("kk", p, w), v("hmm", ge), v("hmmss", we), v("Hmm", ge), v("Hmmss", we), D(["H", "HH"], x), D(["k", "kk"], function(e, t, n) {
  e = g(e);
  t[x] = 24 === e ? 0 : e
 }), D(["a", "A"], function(e, t, n) {
  n._isPm = n._locale.isPM(e), n._meridiem = e
 }), D(["h", "hh"], function(e, t, n) {
  t[x] = g(e), m(n).bigHour = !0
 }), D("hmm", function(e, t, n) {
  var s = e.length - 2;
  t[x] = g(e.substr(0, s)), t[T] = g(e.substr(s)), m(n).bigHour = !0
 }), D("hmmss", function(e, t, n) {
  var s = e.length - 4,
   i = e.length - 2;
  t[x] = g(e.substr(0, s)), t[T] = g(e.substr(s, 2)), t[N] = g(e.substr(i)), m(n).bigHour = !0
 }), D("Hmm", function(e, t, n) {
  var s = e.length - 2;
  t[x] = g(e.substr(0, s)), t[T] = g(e.substr(s))
 }), D("Hmmss", function(e, t, n) {
  var s = e.length - 4,
   i = e.length - 2;
  t[x] = g(e.substr(0, s)), t[T] = g(e.substr(s, 2)), t[N] = g(e.substr(i))
 });
 k = de("Hours", !0);
 var at, ot = {
   calendar: {
    sameDay: "[Today at] LT",
    nextDay: "[Tomorrow at] LT",
    nextWeek: "dddd [at] LT",
    lastDay: "[Yesterday at] LT",
    lastWeek: "[Last] dddd [at] LT",
    sameElse: "L"
   },
   longDateFormat: {
    LTS: "h:mm:ss A",
    LT: "h:mm A",
    L: "MM/DD/YYYY",
    LL: "MMMM D, YYYY",
    LLL: "MMMM D, YYYY h:mm A",
    LLLL: "dddd, MMMM D, YYYY h:mm A"
   },
   invalidDate: "Invalid date",
   ordinal: "%d",
   dayOfMonthOrdinalParse: /\d{1,2}/,
   relativeTime: {
    future: "in %s",
    past: "%s ago",
    s: "a few seconds",
    ss: "%d seconds",
    m: "a minute",
    mm: "%d minutes",
    h: "an hour",
    hh: "%d hours",
    d: "a day",
    dd: "%d days",
    w: "a week",
    ww: "%d weeks",
    M: "a month",
    MM: "%d months",
    y: "a year",
    yy: "%d years"
   },
   months: Ce,
   monthsShort: Ue,
   week: {
    dow: 0,
    doy: 6
   },
   weekdays: Je,
   weekdaysMin: Xe,
   weekdaysShort: Qe,
   meridiemParse: /[ap]\.?m?\.?/i
  },
  R = {},
  ut = {};

 function lt(e) {
  return e && e.toLowerCase().replace("_", "-")
 }

 function ht(e) {
  for (var t, n, s, i, r = 0; r < e.length;) {
   for (t = (i = lt(e[r]).split("-")).length, n = (n = lt(e[r + 1])) ? n.split("-") : null; 0 < t;) {
    if (s = dt(i.slice(0, t).join("-"))) return s;
    if (n && n.length >= t && function(e, t) {
      for (var n = Math.min(e.length, t.length), s = 0; s < n; s += 1)
       if (e[s] !== t[s]) return s;
      return n
     }(i, n) >= t - 1) break;
    t--
   }
   r++
  }
  return at
 }

 function dt(t) {
  var e;
  if (void 0 === R[t] && "undefined" != typeof module && module && module.exports && null != t.match("^[^/\\\\]*$")) try {
   e = at._abbr, require("./locale/" + t), ct(e)
  } catch (e) {
   R[t] = null
  }
  return R[t]
 }

 function ct(e, t) {
  return e && ((t = o(t) ? mt(e) : ft(e, t)) ? at = t : "undefined" != typeof console && console.warn && console.warn("Locale " + e + " not found. Did you forget to load it?")), at._abbr
 }

 function ft(e, t) {
  if (null === t) return delete R[e], null;
  var n, s = ot;
  if (t.abbr = e, null != R[e]) Q("defineLocaleOverride", "use moment.updateLocale(localeName, config) to change an existing locale. moment.defineLocale(localeName, config) should only be used for creating a new locale See http://momentjs.com/guides/#/warnings/define-locale/ for more info."), s = R[e]._config;
  else if (null != t.parentLocale)
   if (null != R[t.parentLocale]) s = R[t.parentLocale]._config;
   else {
    if (null == (n = dt(t.parentLocale))) return ut[t.parentLocale] || (ut[t.parentLocale] = []), ut[t.parentLocale].push({
     name: e,
     config: t
    }), null;
    s = n._config
   } return R[e] = new K(X(s, t)), ut[e] && ut[e].forEach(function(e) {
   ft(e.name, e.config)
  }), ct(e), R[e]
 }

 function mt(e) {
  var t;
  if (!(e = e && e._locale && e._locale._abbr ? e._locale._abbr : e)) return at;
  if (!a(e)) {
   if (t = dt(e)) return t;
   e = [e]
  }
  return ht(e)
 }

 function _t(e) {
  var t = e._a;
  return t && -2 === m(e).overflow && (t = t[O] < 0 || 11 < t[O] ? O : t[b] < 1 || t[b] > We(t[Y], t[O]) ? b : t[x] < 0 || 24 < t[x] || 24 === t[x] && (0 !== t[T] || 0 !== t[N] || 0 !== t[Ne]) ? x : t[T] < 0 || 59 < t[T] ? T : t[N] < 0 || 59 < t[N] ? N : t[Ne] < 0 || 999 < t[Ne] ? Ne : -1, m(e)._overflowDayOfYear && (t < Y || b < t) && (t = b), m(e)._overflowWeeks && -1 === t && (t = Pe), m(e)._overflowWeekday && -1 === t && (t = Re), m(e).overflow = t), e
 }
 var yt = /^\s*((?:[+-]\d{6}|\d{4})-(?:\d\d-\d\d|W\d\d-\d|W\d\d|\d\d\d|\d\d))(?:(T| )(\d\d(?::\d\d(?::\d\d(?:[.,]\d+)?)?)?)([+-]\d\d(?::?\d\d)?|\s*Z)?)?$/,
  gt = /^\s*((?:[+-]\d{6}|\d{4})(?:\d\d\d\d|W\d\d\d|W\d\d|\d\d\d|\d\d|))(?:(T| )(\d\d(?:\d\d(?:\d\d(?:[.,]\d+)?)?)?)([+-]\d\d(?::?\d\d)?|\s*Z)?)?$/,
  wt = /Z|[+-]\d\d(?::?\d\d)?/,
  pt = [
   ["YYYYYY-MM-DD", /[+-]\d{6}-\d\d-\d\d/],
   ["YYYY-MM-DD", /\d{4}-\d\d-\d\d/],
   ["GGGG-[W]WW-E", /\d{4}-W\d\d-\d/],
   ["GGGG-[W]WW", /\d{4}-W\d\d/, !1],
   ["YYYY-DDD", /\d{4}-\d{3}/],
   ["YYYY-MM", /\d{4}-\d\d/, !1],
   ["YYYYYYMMDD", /[+-]\d{10}/],
   ["YYYYMMDD", /\d{8}/],
   ["GGGG[W]WWE", /\d{4}W\d{3}/],
   ["GGGG[W]WW", /\d{4}W\d{2}/, !1],
   ["YYYYDDD", /\d{7}/],
   ["YYYYMM", /\d{6}/, !1],
   ["YYYY", /\d{4}/, !1]
  ],
  kt = [
   ["HH:mm:ss.SSSS", /\d\d:\d\d:\d\d\.\d+/],
   ["HH:mm:ss,SSSS", /\d\d:\d\d:\d\d,\d+/],
   ["HH:mm:ss", /\d\d:\d\d:\d\d/],
   ["HH:mm", /\d\d:\d\d/],
   ["HHmmss.SSSS", /\d\d\d\d\d\d\.\d+/],
   ["HHmmss,SSSS", /\d\d\d\d\d\d,\d+/],
   ["HHmmss", /\d\d\d\d\d\d/],
   ["HHmm", /\d\d\d\d/],
   ["HH", /\d\d/]
  ],
  vt = /^\/?Date\((-?\d+)/i,
  Mt = /^(?:(Mon|Tue|Wed|Thu|Fri|Sat|Sun),?\s)?(\d{1,2})\s(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)\s(\d{2,4})\s(\d\d):(\d\d)(?::(\d\d))?\s(?:(UT|GMT|[ECMP][SD]T)|([Zz])|([+-]\d{4}))$/,
  Dt = {
   UT: 0,
   GMT: 0,
   EDT: -240,
   EST: -300,
   CDT: -300,
   CST: -360,
   MDT: -360,
   MST: -420,
   PDT: -420,
   PST: -480
  };

 function St(e) {
  var t, n, s, i, r, a, o = e._i,
   u = yt.exec(o) || gt.exec(o),
   o = pt.length,
   l = kt.length;
  if (u) {
   for (m(e).iso = !0, t = 0, n = o; t < n; t++)
    if (pt[t][1].exec(u[1])) {
     i = pt[t][0], s = !1 !== pt[t][2];
     break
    } if (null == i) e._isValid = !1;
   else {
    if (u[3]) {
     for (t = 0, n = l; t < n; t++)
      if (kt[t][1].exec(u[3])) {
       r = (u[2] || " ") + kt[t][0];
       break
      } if (null == r) return void(e._isValid = !1)
    }
    if (s || null == r) {
     if (u[4]) {
      if (!wt.exec(u[4])) return void(e._isValid = !1);
      a = "Z"
     }
     e._f = i + (r || "") + (a || ""), Tt(e)
    } else e._isValid = !1
   }
  } else e._isValid = !1
 }

 function Yt(e, t, n, s, i, r) {
  e = [function(e) {
   e = parseInt(e, 10);
   {
    if (e <= 49) return 2e3 + e;
    if (e <= 999) return 1900 + e
   }
   return e
  }(e), Ue.indexOf(t), parseInt(n, 10), parseInt(s, 10), parseInt(i, 10)];
  return r && e.push(parseInt(r, 10)), e
 }

 function Ot(e) {
  var t, n, s, i, r = Mt.exec(e._i.replace(/\([^()]*\)|[\n\t]/g, " ").replace(/(\s\s+)/g, " ").replace(/^\s\s*/, "").replace(/\s\s*$/, ""));
  r ? (t = Yt(r[4], r[3], r[2], r[5], r[6], r[7]), n = r[1], s = t, i = e, n && Qe.indexOf(n) !== new Date(s[0], s[1], s[2]).getDay() ? (m(i).weekdayMismatch = !0, i._isValid = !1) : (e._a = t, e._tzm = (n = r[8], s = r[9], i = r[10], n ? Dt[n] : s ? 0 : 60 * (((n = parseInt(i, 10)) - (s = n % 100)) / 100) + s), e._d = Ze.apply(null, e._a), e._d.setUTCMinutes(e._d.getUTCMinutes() - e._tzm), m(e).rfc2822 = !0)) : e._isValid = !1
 }

 function bt(e, t, n) {
  return null != e ? e : null != t ? t : n
 }

 function xt(e) {
  var t, n, s, i, r, a, o, u, l, h, d, c = [];
  if (!e._d) {
   for (s = e, i = new Date(f.now()), n = s._useUTC ? [i.getUTCFullYear(), i.getUTCMonth(), i.getUTCDate()] : [i.getFullYear(), i.getMonth(), i.getDate()], e._w && null == e._a[b] && null == e._a[O] && (null != (i = (s = e)._w).GG || null != i.W || null != i.E ? (u = 1, l = 4, r = bt(i.GG, s._a[Y], qe(W(), 1, 4).year), a = bt(i.W, 1), ((o = bt(i.E, 1)) < 1 || 7 < o) && (h = !0)) : (u = s._locale._week.dow, l = s._locale._week.doy, d = qe(W(), u, l), r = bt(i.gg, s._a[Y], d.year), a = bt(i.w, d.week), null != i.d ? ((o = i.d) < 0 || 6 < o) && (h = !0) : null != i.e ? (o = i.e + u, (i.e < 0 || 6 < i.e) && (h = !0)) : o = u), a < 1 || a > P(r, u, l) ? m(s)._overflowWeeks = !0 : null != h ? m(s)._overflowWeekday = !0 : (d = $e(r, a, o, u, l), s._a[Y] = d.year, s._dayOfYear = d.dayOfYear)), null != e._dayOfYear && (i = bt(e._a[Y], n[Y]), (e._dayOfYear > Ae(i) || 0 === e._dayOfYear) && (m(e)._overflowDayOfYear = !0), h = Ze(i, 0, e._dayOfYear), e._a[O] = h.getUTCMonth(), e._a[b] = h.getUTCDate()), t = 0; t < 3 && null == e._a[t]; ++t) e._a[t] = c[t] = n[t];
   for (; t < 7; t++) e._a[t] = c[t] = null == e._a[t] ? 2 === t ? 1 : 0 : e._a[t];
   24 === e._a[x] && 0 === e._a[T] && 0 === e._a[N] && 0 === e._a[Ne] && (e._nextDay = !0, e._a[x] = 0), e._d = (e._useUTC ? Ze : je).apply(null, c), r = e._useUTC ? e._d.getUTCDay() : e._d.getDay(), null != e._tzm && e._d.setUTCMinutes(e._d.getUTCMinutes() - e._tzm), e._nextDay && (e._a[x] = 24), e._w && void 0 !== e._w.d && e._w.d !== r && (m(e).weekdayMismatch = !0)
  }
 }

 function Tt(e) {
  if (e._f === f.ISO_8601) St(e);
  else if (e._f === f.RFC_2822) Ot(e);
  else {
   e._a = [], m(e).empty = !0;
   for (var t, n, s, i, r, a = "" + e._i, o = a.length, u = 0, l = ae(e._f, e._locale).match(te) || [], h = l.length, d = 0; d < h; d++) n = l[d], (t = (a.match(Oe(n, e)) || [])[0]) && (0 < (s = a.substr(0, a.indexOf(t))).length && m(e).unusedInput.push(s), a = a.slice(a.indexOf(t) + t.length), u += t.length), ie[n] ? (t ? m(e).empty = !1 : m(e).unusedTokens.push(n), s = n, r = e, null != (i = t) && c(xe, s) && xe[s](i, r._a, r, s)) : e._strict && !t && m(e).unusedTokens.push(n);
   m(e).charsLeftOver = o - u, 0 < a.length && m(e).unusedInput.push(a), e._a[x] <= 12 && !0 === m(e).bigHour && 0 < e._a[x] && (m(e).bigHour = void 0), m(e).parsedDateParts = e._a.slice(0), m(e).meridiem = e._meridiem, e._a[x] = function(e, t, n) {
    if (null == n) return t;
    return null != e.meridiemHour ? e.meridiemHour(t, n) : null != e.isPM ? ((e = e.isPM(n)) && t < 12 && (t += 12), t = e || 12 !== t ? t : 0) : t
   }(e._locale, e._a[x], e._meridiem), null !== (o = m(e).era) && (e._a[Y] = e._locale.erasConvertYear(o, e._a[Y])), xt(e), _t(e)
  }
 }

 function Nt(e) {
  var t, n, s, i = e._i,
   r = e._f;
  if (e._locale = e._locale || mt(e._l), null === i || void 0 === r && "" === i) return I({
   nullInput: !0
  });
  if ("string" == typeof i && (e._i = i = e._locale.preparse(i)), h(i)) return new q(_t(i));
  if (V(i)) e._d = i;
  else if (a(r)) ! function(e) {
   var t, n, s, i, r, a, o = !1,
    u = e._f.length;
   if (0 === u) return m(e).invalidFormat = !0, e._d = new Date(NaN);
   for (i = 0; i < u; i++) r = 0, a = !1, t = $({}, e), null != e._useUTC && (t._useUTC = e._useUTC), t._f = e._f[i], Tt(t), A(t) && (a = !0), r = (r += m(t).charsLeftOver) + 10 * m(t).unusedTokens.length, m(t).score = r, o ? r < s && (s = r, n = t) : (null == s || r < s || a) && (s = r, n = t, a && (o = !0));
   E(e, n || t)
  }(e);
  else if (r) Tt(e);
  else if (o(r = (i = e)._i)) i._d = new Date(f.now());
  else V(r) ? i._d = new Date(r.valueOf()) : "string" == typeof r ? (n = i, null !== (t = vt.exec(n._i)) ? n._d = new Date(+t[1]) : (St(n), !1 === n._isValid && (delete n._isValid, Ot(n), !1 === n._isValid && (delete n._isValid, n._strict ? n._isValid = !1 : f.createFromInputFallback(n))))) : a(r) ? (i._a = G(r.slice(0), function(e) {
   return parseInt(e, 10)
  }), xt(i)) : F(r) ? (t = i)._d || (s = void 0 === (n = ue(t._i)).day ? n.date : n.day, t._a = G([n.year, n.month, s, n.hour, n.minute, n.second, n.millisecond], function(e) {
   return e && parseInt(e, 10)
  }), xt(t)) : u(r) ? i._d = new Date(r) : f.createFromInputFallback(i);
  return A(e) || (e._d = null), e
 }

 function Pt(e, t, n, s, i) {
  var r = {};
  return !0 !== t && !1 !== t || (s = t, t = void 0), !0 !== n && !1 !== n || (s = n, n = void 0), (F(e) && L(e) || a(e) && 0 === e.length) && (e = void 0), r._isAMomentObject = !0, r._useUTC = r._isUTC = i, r._l = n, r._i = e, r._f = t, r._strict = s, (i = new q(_t(Nt(i = r))))._nextDay && (i.add(1, "d"), i._nextDay = void 0), i
 }

 function W(e, t, n, s) {
  return Pt(e, t, n, s, !1)
 }
 f.createFromInputFallback = e("value provided is not in a recognized RFC2822 or ISO format. moment construction falls back to js Date(), which is not reliable across all browsers and versions. Non RFC2822/ISO date formats are discouraged. Please refer to http://momentjs.com/guides/#/warnings/js-date/ for more info.", function(e) {
  e._d = new Date(e._i + (e._useUTC ? " UTC" : ""))
 }), f.ISO_8601 = function() {}, f.RFC_2822 = function() {};
 ge = e("moment().min is deprecated, use moment.max instead. http://momentjs.com/guides/#/warnings/min-max/", function() {
  var e = W.apply(null, arguments);
  return this.isValid() && e.isValid() ? e < this ? this : e : I()
 }), we = e("moment().max is deprecated, use moment.min instead. http://momentjs.com/guides/#/warnings/min-max/", function() {
  var e = W.apply(null, arguments);
  return this.isValid() && e.isValid() ? this < e ? this : e : I()
 });

 function Rt(e, t) {
  var n, s;
  if (!(t = 1 === t.length && a(t[0]) ? t[0] : t).length) return W();
  for (n = t[0], s = 1; s < t.length; ++s) t[s].isValid() && !t[s][e](n) || (n = t[s]);
  return n
 }
 var Wt = ["year", "quarter", "month", "week", "day", "hour", "minute", "second", "millisecond"];

 function Ct(e) {
  var e = ue(e),
   t = e.year || 0,
   n = e.quarter || 0,
   s = e.month || 0,
   i = e.week || e.isoWeek || 0,
   r = e.day || 0,
   a = e.hour || 0,
   o = e.minute || 0,
   u = e.second || 0,
   l = e.millisecond || 0;
  this._isValid = function(e) {
   var t, n, s = !1,
    i = Wt.length;
   for (t in e)
    if (c(e, t) && (-1 === S.call(Wt, t) || null != e[t] && isNaN(e[t]))) return !1;
   for (n = 0; n < i; ++n)
    if (e[Wt[n]]) {
     if (s) return !1;
     parseFloat(e[Wt[n]]) !== g(e[Wt[n]]) && (s = !0)
    } return !0
  }(e), this._milliseconds = +l + 1e3 * u + 6e4 * o + 1e3 * a * 60 * 60, this._days = +r + 7 * i, this._months = +s + 3 * n + 12 * t, this._data = {}, this._locale = mt(), this._bubble()
 }

 function Ut(e) {
  return e instanceof Ct
 }

 function Ht(e) {
  return e < 0 ? -1 * Math.round(-1 * e) : Math.round(e)
 }

 function Ft(e, n) {
  s(e, 0, 0, function() {
   var e = this.utcOffset(),
    t = "+";
   return e < 0 && (e = -e, t = "-"), t + r(~~(e / 60), 2) + n + r(~~e % 60, 2)
  })
 }
 Ft("Z", ":"), Ft("ZZ", ""), v("Z", Ye), v("ZZ", Ye), D(["Z", "ZZ"], function(e, t, n) {
  n._useUTC = !0, n._tzm = Vt(Ye, e)
 });
 var Lt = /([\+\-]|\d\d)/gi;

 function Vt(e, t) {
  var t = (t || "").match(e);
  return null === t ? null : 0 === (t = 60 * (e = ((t[t.length - 1] || []) + "").match(Lt) || ["-", 0, 0])[1] + g(e[2])) ? 0 : "+" === e[0] ? t : -t
 }

 function Gt(e, t) {
  var n;
  return t._isUTC ? (t = t.clone(), n = (h(e) || V(e) ? e : W(e)).valueOf() - t.valueOf(), t._d.setTime(t._d.valueOf() + n), f.updateOffset(t, !1), t) : W(e).local()
 }

 function Et(e) {
  return -Math.round(e._d.getTimezoneOffset())
 }

 function At() {
  return !!this.isValid() && (this._isUTC && 0 === this._offset)
 }
 f.updateOffset = function() {};
 var It = /^(-|\+)?(?:(\d*)[. ])?(\d+):(\d+)(?::(\d+)(\.\d*)?)?$/,
  jt = /^(-|\+)?P(?:([-+]?[0-9,.]*)Y)?(?:([-+]?[0-9,.]*)M)?(?:([-+]?[0-9,.]*)W)?(?:([-+]?[0-9,.]*)D)?(?:T(?:([-+]?[0-9,.]*)H)?(?:([-+]?[0-9,.]*)M)?(?:([-+]?[0-9,.]*)S)?)?$/;

 function C(e, t) {
  var n, s = e,
   i = null;
  return Ut(e) ? s = {
   ms: e._milliseconds,
   d: e._days,
   M: e._months
  } : u(e) || !isNaN(+e) ? (s = {}, t ? s[t] = +e : s.milliseconds = +e) : (i = It.exec(e)) ? (n = "-" === i[1] ? -1 : 1, s = {
   y: 0,
   d: g(i[b]) * n,
   h: g(i[x]) * n,
   m: g(i[T]) * n,
   s: g(i[N]) * n,
   ms: g(Ht(1e3 * i[Ne])) * n
  }) : (i = jt.exec(e)) ? (n = "-" === i[1] ? -1 : 1, s = {
   y: Zt(i[2], n),
   M: Zt(i[3], n),
   w: Zt(i[4], n),
   d: Zt(i[5], n),
   h: Zt(i[6], n),
   m: Zt(i[7], n),
   s: Zt(i[8], n)
  }) : null == s ? s = {} : "object" == typeof s && ("from" in s || "to" in s) && (t = function(e, t) {
   var n;
   if (!e.isValid() || !t.isValid()) return {
    milliseconds: 0,
    months: 0
   };
   t = Gt(t, e), e.isBefore(t) ? n = zt(e, t) : ((n = zt(t, e)).milliseconds = -n.milliseconds, n.months = -n.months);
   return n
  }(W(s.from), W(s.to)), (s = {}).ms = t.milliseconds, s.M = t.months), i = new Ct(s), Ut(e) && c(e, "_locale") && (i._locale = e._locale), Ut(e) && c(e, "_isValid") && (i._isValid = e._isValid), i
 }

 function Zt(e, t) {
  e = e && parseFloat(e.replace(",", "."));
  return (isNaN(e) ? 0 : e) * t
 }

 function zt(e, t) {
  var n = {};
  return n.months = t.month() - e.month() + 12 * (t.year() - e.year()), e.clone().add(n.months, "M").isAfter(t) && --n.months, n.milliseconds = +t - +e.clone().add(n.months, "M"), n
 }

 function $t(s, i) {
  return function(e, t) {
   var n;
   return null === t || isNaN(+t) || (Q(i, "moment()." + i + "(period, number) is deprecated. Please use moment()." + i + "(number, period). See http://momentjs.com/guides/#/warnings/add-inverted-param/ for more info."), n = e, e = t, t = n), qt(this, C(e, t), s), this
  }
 }

 function qt(e, t, n, s) {
  var i = t._milliseconds,
   r = Ht(t._days),
   t = Ht(t._months);
  e.isValid() && (s = null == s || s, t && Ve(e, ce(e, "Month") + t * n), r && fe(e, "Date", ce(e, "Date") + r * n), i && e._d.setTime(e._d.valueOf() + i * n), s && f.updateOffset(e, r || t))
 }
 C.fn = Ct.prototype, C.invalid = function() {
  return C(NaN)
 };
 Ce = $t(1, "add"), Je = $t(-1, "subtract");

 function Bt(e) {
  return "string" == typeof e || e instanceof String
 }

 function Jt(e) {
  return h(e) || V(e) || Bt(e) || u(e) || function(t) {
   var e = a(t),
    n = !1;
   e && (n = 0 === t.filter(function(e) {
    return !u(e) && Bt(t)
   }).length);
   return e && n
  }(e) || function(e) {
   var t, n, s = F(e) && !L(e),
    i = !1,
    r = ["years", "year", "y", "months", "month", "M", "days", "day", "d", "dates", "date", "D", "hours", "hour", "h", "minutes", "minute", "m", "seconds", "second", "s", "milliseconds", "millisecond", "ms"],
    a = r.length;
   for (t = 0; t < a; t += 1) n = r[t], i = i || c(e, n);
   return s && i
  }(e) || null == e
 }

 function Qt(e, t) {
  if (e.date() < t.date()) return -Qt(t, e);
  var n = 12 * (t.year() - e.year()) + (t.month() - e.month()),
   s = e.clone().add(n, "months"),
   t = t - s < 0 ? (t - s) / (s - e.clone().add(n - 1, "months")) : (t - s) / (e.clone().add(1 + n, "months") - s);
  return -(n + t) || 0
 }

 function Xt(e) {
  return void 0 === e ? this._locale._abbr : (null != (e = mt(e)) && (this._locale = e), this)
 }
 f.defaultFormat = "YYYY-MM-DDTHH:mm:ssZ", f.defaultFormatUtc = "YYYY-MM-DDTHH:mm:ss[Z]";
 Xe = e("moment().lang() is deprecated. Instead, use moment().localeData() to get the language configuration. Use moment().locale() to change languages.", function(e) {
  return void 0 === e ? this.localeData() : this.locale(e)
 });

 function Kt() {
  return this._locale
 }
 var en = 126227808e5;

 function tn(e, t) {
  return (e % t + t) % t
 }

 function nn(e, t, n) {
  return e < 100 && 0 <= e ? new Date(e + 400, t, n) - en : new Date(e, t, n).valueOf()
 }

 function sn(e, t, n) {
  return e < 100 && 0 <= e ? Date.UTC(e + 400, t, n) - en : Date.UTC(e, t, n)
 }

 function rn(e, t) {
  return t.erasAbbrRegex(e)
 }

 function an() {
  for (var e = [], t = [], n = [], s = [], i = this.eras(), r = 0, a = i.length; r < a; ++r) t.push(M(i[r].name)), e.push(M(i[r].abbr)), n.push(M(i[r].narrow)), s.push(M(i[r].name)), s.push(M(i[r].abbr)), s.push(M(i[r].narrow));
  this._erasRegex = new RegExp("^(" + s.join("|") + ")", "i"), this._erasNameRegex = new RegExp("^(" + t.join("|") + ")", "i"), this._erasAbbrRegex = new RegExp("^(" + e.join("|") + ")", "i"), this._erasNarrowRegex = new RegExp("^(" + n.join("|") + ")", "i")
 }

 function on(e, t) {
  s(0, [e, e.length], 0, t)
 }

 function un(e, t, n, s, i) {
  var r;
  return null == e ? qe(this, s, i).year : (r = P(e, s, i), function(e, t, n, s, i) {
   e = $e(e, t, n, s, i), t = Ze(e.year, 0, e.dayOfYear);
   return this.year(t.getUTCFullYear()), this.month(t.getUTCMonth()), this.date(t.getUTCDate()), this
  }.call(this, e, t = r < t ? r : t, n, s, i))
 }
 s("N", 0, 0, "eraAbbr"), s("NN", 0, 0, "eraAbbr"), s("NNN", 0, 0, "eraAbbr"), s("NNNN", 0, 0, "eraName"), s("NNNNN", 0, 0, "eraNarrow"), s("y", ["y", 1], "yo", "eraYear"), s("y", ["yy", 2], 0, "eraYear"), s("y", ["yyy", 3], 0, "eraYear"), s("y", ["yyyy", 4], 0, "eraYear"), v("N", rn), v("NN", rn), v("NNN", rn), v("NNNN", function(e, t) {
  return t.erasNameRegex(e)
 }), v("NNNNN", function(e, t) {
  return t.erasNarrowRegex(e)
 }), D(["N", "NN", "NNN", "NNNN", "NNNNN"], function(e, t, n, s) {
  s = n._locale.erasParse(e, s, n._strict);
  s ? m(n).era = s : m(n).invalidEra = e
 }), v("y", Me), v("yy", Me), v("yyy", Me), v("yyyy", Me), v("yo", function(e, t) {
  return t._eraYearOrdinalRegex || Me
 }), D(["y", "yy", "yyy", "yyyy"], Y), D(["yo"], function(e, t, n, s) {
  var i;
  n._locale._eraYearOrdinalRegex && (i = e.match(n._locale._eraYearOrdinalRegex)), n._locale.eraYearOrdinalParse ? t[Y] = n._locale.eraYearOrdinalParse(e, i) : t[Y] = parseInt(e, 10)
 }), s(0, ["gg", 2], 0, function() {
  return this.weekYear() % 100
 }), s(0, ["GG", 2], 0, function() {
  return this.isoWeekYear() % 100
 }), on("gggg", "weekYear"), on("ggggg", "weekYear"), on("GGGG", "isoWeekYear"), on("GGGGG", "isoWeekYear"), t("weekYear", "gg"), t("isoWeekYear", "GG"), n("weekYear", 1), n("isoWeekYear", 1), v("G", De), v("g", De), v("GG", p, w), v("gg", p, w), v("GGGG", ke, _e), v("gggg", ke, _e), v("GGGGG", ve, ye), v("ggggg", ve, ye), Te(["gggg", "ggggg", "GGGG", "GGGGG"], function(e, t, n, s) {
  t[s.substr(0, 2)] = g(e)
 }), Te(["gg", "GG"], function(e, t, n, s) {
  t[s] = f.parseTwoDigitYear(e)
 }), s("Q", 0, "Qo", "quarter"), t("quarter", "Q"), n("quarter", 7), v("Q", i), D("Q", function(e, t) {
  t[O] = 3 * (g(e) - 1)
 }), s("D", ["DD", 2], "Do", "date"), t("date", "D"), n("date", 9), v("D", p), v("DD", p, w), v("Do", function(e, t) {
  return e ? t._dayOfMonthOrdinalParse || t._ordinalParse : t._dayOfMonthOrdinalParseLenient
 }), D(["D", "DD"], b), D("Do", function(e, t) {
  t[b] = g(e.match(p)[0])
 });
 ke = de("Date", !0);
 s("DDD", ["DDDD", 3], "DDDo", "dayOfYear"), t("dayOfYear", "DDD"), n("dayOfYear", 4), v("DDD", pe), v("DDDD", me), D(["DDD", "DDDD"], function(e, t, n) {
  n._dayOfYear = g(e)
 }), s("m", ["mm", 2], 0, "minute"), t("minute", "m"), n("minute", 14), v("m", p), v("mm", p, w), D(["m", "mm"], T);
 var ln, _e = de("Minutes", !1),
  ve = (s("s", ["ss", 2], 0, "second"), t("second", "s"), n("second", 15), v("s", p), v("ss", p, w), D(["s", "ss"], N), de("Seconds", !1));
 for (s("S", 0, 0, function() {
   return ~~(this.millisecond() / 100)
  }), s(0, ["SS", 2], 0, function() {
   return ~~(this.millisecond() / 10)
  }), s(0, ["SSS", 3], 0, "millisecond"), s(0, ["SSSS", 4], 0, function() {
   return 10 * this.millisecond()
  }), s(0, ["SSSSS", 5], 0, function() {
   return 100 * this.millisecond()
  }), s(0, ["SSSSSS", 6], 0, function() {
   return 1e3 * this.millisecond()
  }), s(0, ["SSSSSSS", 7], 0, function() {
   return 1e4 * this.millisecond()
  }), s(0, ["SSSSSSSS", 8], 0, function() {
   return 1e5 * this.millisecond()
  }), s(0, ["SSSSSSSSS", 9], 0, function() {
   return 1e6 * this.millisecond()
  }), t("millisecond", "ms"), n("millisecond", 16), v("S", pe, i), v("SS", pe, w), v("SSS", pe, me), ln = "SSSS"; ln.length <= 9; ln += "S") v(ln, Me);

 function hn(e, t) {
  t[Ne] = g(1e3 * ("0." + e))
 }
 for (ln = "S"; ln.length <= 9; ln += "S") D(ln, hn);
 ye = de("Milliseconds", !1), s("z", 0, 0, "zoneAbbr"), s("zz", 0, 0, "zoneName");
 i = q.prototype;

 function dn(e) {
  return e
 }
 i.add = Ce, i.calendar = function(e, t) {
  1 === arguments.length && (arguments[0] ? Jt(arguments[0]) ? (e = arguments[0], t = void 0) : function(e) {
   for (var t = F(e) && !L(e), n = !1, s = ["sameDay", "nextDay", "lastDay", "nextWeek", "lastWeek", "sameElse"], i = 0; i < s.length; i += 1) n = n || c(e, s[i]);
   return t && n
  }(arguments[0]) && (t = arguments[0], e = void 0) : t = e = void 0);
  var e = e || W(),
   n = Gt(e, this).startOf("day"),
   n = f.calendarFormat(this, n) || "sameElse",
   t = t && (d(t[n]) ? t[n].call(this, e) : t[n]);
  return this.format(t || this.localeData().calendar(n, this, W(e)))
 }, i.clone = function() {
  return new q(this)
 }, i.diff = function(e, t, n) {
  var s, i, r;
  if (!this.isValid()) return NaN;
  if (!(s = Gt(e, this)).isValid()) return NaN;
  switch (i = 6e4 * (s.utcOffset() - this.utcOffset()), t = _(t)) {
   case "year":
    r = Qt(this, s) / 12;
    break;
   case "month":
    r = Qt(this, s);
    break;
   case "quarter":
    r = Qt(this, s) / 3;
    break;
   case "second":
    r = (this - s) / 1e3;
    break;
   case "minute":
    r = (this - s) / 6e4;
    break;
   case "hour":
    r = (this - s) / 36e5;
    break;
   case "day":
    r = (this - s - i) / 864e5;
    break;
   case "week":
    r = (this - s - i) / 6048e5;
    break;
   default:
    r = this - s
  }
  return n ? r : y(r)
 }, i.endOf = function(e) {
  var t, n;
  if (void 0 === (e = _(e)) || "millisecond" === e || !this.isValid()) return this;
  switch (n = this._isUTC ? sn : nn, e) {
   case "year":
    t = n(this.year() + 1, 0, 1) - 1;
    break;
   case "quarter":
    t = n(this.year(), this.month() - this.month() % 3 + 3, 1) - 1;
    break;
   case "month":
    t = n(this.year(), this.month() + 1, 1) - 1;
    break;
   case "week":
    t = n(this.year(), this.month(), this.date() - this.weekday() + 7) - 1;
    break;
   case "isoWeek":
    t = n(this.year(), this.month(), this.date() - (this.isoWeekday() - 1) + 7) - 1;
    break;
   case "day":
   case "date":
    t = n(this.year(), this.month(), this.date() + 1) - 1;
    break;
   case "hour":
    t = this._d.valueOf(), t += 36e5 - tn(t + (this._isUTC ? 0 : 6e4 * this.utcOffset()), 36e5) - 1;
    break;
   case "minute":
    t = this._d.valueOf(), t += 6e4 - tn(t, 6e4) - 1;
    break;
   case "second":
    t = this._d.valueOf(), t += 1e3 - tn(t, 1e3) - 1;
    break
  }
  return this._d.setTime(t), f.updateOffset(this, !0), this
 }, i.format = function(e) {
  return e = e || (this.isUtc() ? f.defaultFormatUtc : f.defaultFormat), e = re(this, e), this.localeData().postformat(e)
 }, i.from = function(e, t) {
  return this.isValid() && (h(e) && e.isValid() || W(e).isValid()) ? C({
   to: this,
   from: e
  }).locale(this.locale()).humanize(!t) : this.localeData().invalidDate()
 }, i.fromNow = function(e) {
  return this.from(W(), e)
 }, i.to = function(e, t) {
  return this.isValid() && (h(e) && e.isValid() || W(e).isValid()) ? C({
   from: this,
   to: e
  }).locale(this.locale()).humanize(!t) : this.localeData().invalidDate()
 }, i.toNow = function(e) {
  return this.to(W(), e)
 }, i.get = function(e) {
  return d(this[e = _(e)]) ? this[e]() : this
 }, i.invalidAt = function() {
  return m(this).overflow
 }, i.isAfter = function(e, t) {
  return e = h(e) ? e : W(e), !(!this.isValid() || !e.isValid()) && ("millisecond" === (t = _(t) || "millisecond") ? this.valueOf() > e.valueOf() : e.valueOf() < this.clone().startOf(t).valueOf())
 }, i.isBefore = function(e, t) {
  return e = h(e) ? e : W(e), !(!this.isValid() || !e.isValid()) && ("millisecond" === (t = _(t) || "millisecond") ? this.valueOf() < e.valueOf() : this.clone().endOf(t).valueOf() < e.valueOf())
 }, i.isBetween = function(e, t, n, s) {
  return e = h(e) ? e : W(e), t = h(t) ? t : W(t), !!(this.isValid() && e.isValid() && t.isValid()) && (("(" === (s = s || "()")[0] ? this.isAfter(e, n) : !this.isBefore(e, n)) && (")" === s[1] ? this.isBefore(t, n) : !this.isAfter(t, n)))
 }, i.isSame = function(e, t) {
  var e = h(e) ? e : W(e);
  return !(!this.isValid() || !e.isValid()) && ("millisecond" === (t = _(t) || "millisecond") ? this.valueOf() === e.valueOf() : (e = e.valueOf(), this.clone().startOf(t).valueOf() <= e && e <= this.clone().endOf(t).valueOf()))
 }, i.isSameOrAfter = function(e, t) {
  return this.isSame(e, t) || this.isAfter(e, t)
 }, i.isSameOrBefore = function(e, t) {
  return this.isSame(e, t) || this.isBefore(e, t)
 }, i.isValid = function() {
  return A(this)
 }, i.lang = Xe, i.locale = Xt, i.localeData = Kt, i.max = we, i.min = ge, i.parsingFlags = function() {
  return E({}, m(this))
 }, i.set = function(e, t) {
  if ("object" == typeof e)
   for (var n = function(e) {
     var t, n = [];
     for (t in e) c(e, t) && n.push({
      unit: t,
      priority: le[t]
     });
     return n.sort(function(e, t) {
      return e.priority - t.priority
     }), n
    }(e = ue(e)), s = n.length, i = 0; i < s; i++) this[n[i].unit](e[n[i].unit]);
  else if (d(this[e = _(e)])) return this[e](t);
  return this
 }, i.startOf = function(e) {
  var t, n;
  if (void 0 === (e = _(e)) || "millisecond" === e || !this.isValid()) return this;
  switch (n = this._isUTC ? sn : nn, e) {
   case "year":
    t = n(this.year(), 0, 1);
    break;
   case "quarter":
    t = n(this.year(), this.month() - this.month() % 3, 1);
    break;
   case "month":
    t = n(this.year(), this.month(), 1);
    break;
   case "week":
    t = n(this.year(), this.month(), this.date() - this.weekday());
    break;
   case "isoWeek":
    t = n(this.year(), this.month(), this.date() - (this.isoWeekday() - 1));
    break;
   case "day":
   case "date":
    t = n(this.year(), this.month(), this.date());
    break;
   case "hour":
    t = this._d.valueOf(), t -= tn(t + (this._isUTC ? 0 : 6e4 * this.utcOffset()), 36e5);
    break;
   case "minute":
    t = this._d.valueOf(), t -= tn(t, 6e4);
    break;
   case "second":
    t = this._d.valueOf(), t -= tn(t, 1e3);
    break
  }
  return this._d.setTime(t), f.updateOffset(this, !0), this
 }, i.subtract = Je, i.toArray = function() {
  var e = this;
  return [e.year(), e.month(), e.date(), e.hour(), e.minute(), e.second(), e.millisecond()]
 }, i.toObject = function() {
  var e = this;
  return {
   years: e.year(),
   months: e.month(),
   date: e.date(),
   hours: e.hours(),
   minutes: e.minutes(),
   seconds: e.seconds(),
   milliseconds: e.milliseconds()
  }
 }, i.toDate = function() {
  return new Date(this.valueOf())
 }, i.toISOString = function(e) {
  if (!this.isValid()) return null;
  var t = (e = !0 !== e) ? this.clone().utc() : this;
  return t.year() < 0 || 9999 < t.year() ? re(t, e ? "YYYYYY-MM-DD[T]HH:mm:ss.SSS[Z]" : "YYYYYY-MM-DD[T]HH:mm:ss.SSSZ") : d(Date.prototype.toISOString) ? e ? this.toDate().toISOString() : new Date(this.valueOf() + 60 * this.utcOffset() * 1e3).toISOString().replace("Z", re(t, "Z")) : re(t, e ? "YYYY-MM-DD[T]HH:mm:ss.SSS[Z]" : "YYYY-MM-DD[T]HH:mm:ss.SSSZ")
 }, i.inspect = function() {
  if (!this.isValid()) return "moment.invalid(/* " + this._i + " */)";
  var e, t = "moment",
   n = "";
  return this.isLocal() || (t = 0 === this.utcOffset() ? "moment.utc" : "moment.parseZone", n = "Z"), t = "[" + t + '("]', e = 0 <= this.year() && this.year() <= 9999 ? "YYYY" : "YYYYYY", this.format(t + e + "-MM-DD[T]HH:mm:ss.SSS" + (n + '[")]'))
 }, "undefined" != typeof Symbol && null != Symbol.for && (i[Symbol.for("nodejs.util.inspect.custom")] = function() {
  return "Moment<" + this.format() + ">"
 }), i.toJSON = function() {
  return this.isValid() ? this.toISOString() : null
 }, i.toString = function() {
  return this.clone().locale("en").format("ddd MMM DD YYYY HH:mm:ss [GMT]ZZ")
 }, i.unix = function() {
  return Math.floor(this.valueOf() / 1e3)
 }, i.valueOf = function() {
  return this._d.valueOf() - 6e4 * (this._offset || 0)
 }, i.creationData = function() {
  return {
   input: this._i,
   format: this._f,
   locale: this._locale,
   isUTC: this._isUTC,
   strict: this._strict
  }
 }, i.eraName = function() {
  for (var e, t = this.localeData().eras(), n = 0, s = t.length; n < s; ++n) {
   if (e = this.clone().startOf("day").valueOf(), t[n].since <= e && e <= t[n].until) return t[n].name;
   if (t[n].until <= e && e <= t[n].since) return t[n].name
  }
  return ""
 }, i.eraNarrow = function() {
  for (var e, t = this.localeData().eras(), n = 0, s = t.length; n < s; ++n) {
   if (e = this.clone().startOf("day").valueOf(), t[n].since <= e && e <= t[n].until) return t[n].narrow;
   if (t[n].until <= e && e <= t[n].since) return t[n].narrow
  }
  return ""
 }, i.eraAbbr = function() {
  for (var e, t = this.localeData().eras(), n = 0, s = t.length; n < s; ++n) {
   if (e = this.clone().startOf("day").valueOf(), t[n].since <= e && e <= t[n].until) return t[n].abbr;
   if (t[n].until <= e && e <= t[n].since) return t[n].abbr
  }
  return ""
 }, i.eraYear = function() {
  for (var e, t, n = this.localeData().eras(), s = 0, i = n.length; s < i; ++s)
   if (e = n[s].since <= n[s].until ? 1 : -1, t = this.clone().startOf("day").valueOf(), n[s].since <= t && t <= n[s].until || n[s].until <= t && t <= n[s].since) return (this.year() - f(n[s].since).year()) * e + n[s].offset;
  return this.year()
 }, i.year = Ie, i.isLeapYear = function() {
  return he(this.year())
 }, i.weekYear = function(e) {
  return un.call(this, e, this.week(), this.weekday(), this.localeData()._week.dow, this.localeData()._week.doy)
 }, i.isoWeekYear = function(e) {
  return un.call(this, e, this.isoWeek(), this.isoWeekday(), 1, 4)
 }, i.quarter = i.quarters = function(e) {
  return null == e ? Math.ceil((this.month() + 1) / 3) : this.month(3 * (e - 1) + this.month() % 3)
 }, i.month = Ge, i.daysInMonth = function() {
  return We(this.year(), this.month())
 }, i.week = i.weeks = function(e) {
  var t = this.localeData().week(this);
  return null == e ? t : this.add(7 * (e - t), "d")
 }, i.isoWeek = i.isoWeeks = function(e) {
  var t = qe(this, 1, 4).week;
  return null == e ? t : this.add(7 * (e - t), "d")
 }, i.weeksInYear = function() {
  var e = this.localeData()._week;
  return P(this.year(), e.dow, e.doy)
 }, i.weeksInWeekYear = function() {
  var e = this.localeData()._week;
  return P(this.weekYear(), e.dow, e.doy)
 }, i.isoWeeksInYear = function() {
  return P(this.year(), 1, 4)
 }, i.isoWeeksInISOWeekYear = function() {
  return P(this.isoWeekYear(), 1, 4)
 }, i.date = ke, i.day = i.days = function(e) {
  if (!this.isValid()) return null != e ? this : NaN;
  var t, n, s = this._isUTC ? this._d.getUTCDay() : this._d.getDay();
  return null != e ? (t = e, n = this.localeData(), e = "string" != typeof t ? t : isNaN(t) ? "number" == typeof(t = n.weekdaysParse(t)) ? t : null : parseInt(t, 10), this.add(e - s, "d")) : s
 }, i.weekday = function(e) {
  if (!this.isValid()) return null != e ? this : NaN;
  var t = (this.day() + 7 - this.localeData()._week.dow) % 7;
  return null == e ? t : this.add(e - t, "d")
 }, i.isoWeekday = function(e) {
  return this.isValid() ? null != e ? (t = e, n = this.localeData(), n = "string" == typeof t ? n.weekdaysParse(t) % 7 || 7 : isNaN(t) ? null : t, this.day(this.day() % 7 ? n : n - 7)) : this.day() || 7 : null != e ? this : NaN;
  var t, n
 }, i.dayOfYear = function(e) {
  var t = Math.round((this.clone().startOf("day") - this.clone().startOf("year")) / 864e5) + 1;
  return null == e ? t : this.add(e - t, "d")
 }, i.hour = i.hours = k, i.minute = i.minutes = _e, i.second = i.seconds = ve, i.millisecond = i.milliseconds = ye, i.utcOffset = function(e, t, n) {
  var s, i = this._offset || 0;
  if (!this.isValid()) return null != e ? this : NaN;
  if (null == e) return this._isUTC ? i : Et(this);
  if ("string" == typeof e) {
   if (null === (e = Vt(Ye, e))) return this
  } else Math.abs(e) < 16 && !n && (e *= 60);
  return !this._isUTC && t && (s = Et(this)), this._offset = e, this._isUTC = !0, null != s && this.add(s, "m"), i !== e && (!t || this._changeInProgress ? qt(this, C(e - i, "m"), 1, !1) : this._changeInProgress || (this._changeInProgress = !0, f.updateOffset(this, !0), this._changeInProgress = null)), this
 }, i.utc = function(e) {
  return this.utcOffset(0, e)
 }, i.local = function(e) {
  return this._isUTC && (this.utcOffset(0, e), this._isUTC = !1, e && this.subtract(Et(this), "m")), this
 }, i.parseZone = function() {
  var e;
  return null != this._tzm ? this.utcOffset(this._tzm, !1, !0) : "string" == typeof this._i && (null != (e = Vt(Se, this._i)) ? this.utcOffset(e) : this.utcOffset(0, !0)), this
 }, i.hasAlignedHourOffset = function(e) {
  return !!this.isValid() && (e = e ? W(e).utcOffset() : 0, (this.utcOffset() - e) % 60 == 0)
 }, i.isDST = function() {
  return this.utcOffset() > this.clone().month(0).utcOffset() || this.utcOffset() > this.clone().month(5).utcOffset()
 }, i.isLocal = function() {
  return !!this.isValid() && !this._isUTC
 }, i.isUtcOffset = function() {
  return !!this.isValid() && this._isUTC
 }, i.isUtc = At, i.isUTC = At, i.zoneAbbr = function() {
  return this._isUTC ? "UTC" : ""
 }, i.zoneName = function() {
  return this._isUTC ? "Coordinated Universal Time" : ""
 }, i.dates = e("dates accessor is deprecated. Use date instead.", ke), i.months = e("months accessor is deprecated. Use month instead", Ge), i.years = e("years accessor is deprecated. Use year instead", Ie), i.zone = e("moment().zone is deprecated, use moment().utcOffset instead. http://momentjs.com/guides/#/warnings/zone/", function(e, t) {
  return null != e ? (this.utcOffset(e = "string" != typeof e ? -e : e, t), this) : -this.utcOffset()
 }), i.isDSTShifted = e("isDSTShifted is deprecated. See http://momentjs.com/guides/#/warnings/dst-shifted/ for more information", function() {
  if (!o(this._isDSTShifted)) return this._isDSTShifted;
  var e, t = {};
  return $(t, this), (t = Nt(t))._a ? (e = (t._isUTC ? l : W)(t._a), this._isDSTShifted = this.isValid() && 0 < function(e, t, n) {
   for (var s = Math.min(e.length, t.length), i = Math.abs(e.length - t.length), r = 0, a = 0; a < s; a++)(n && e[a] !== t[a] || !n && g(e[a]) !== g(t[a])) && r++;
   return r + i
  }(t._a, e.toArray())) : this._isDSTShifted = !1, this._isDSTShifted
 });
 w = K.prototype;

 function cn(e, t, n, s) {
  var i = mt(),
   s = l().set(s, t);
  return i[n](s, e)
 }

 function fn(e, t, n) {
  if (u(e) && (t = e, e = void 0), e = e || "", null != t) return cn(e, t, n, "month");
  for (var s = [], i = 0; i < 12; i++) s[i] = cn(e, i, n, "month");
  return s
 }

 function mn(e, t, n, s) {
  t = ("boolean" == typeof e ? u(t) && (n = t, t = void 0) : (t = e, e = !1, u(n = t) && (n = t, t = void 0)), t || "");
  var i, r = mt(),
   a = e ? r._week.dow : 0,
   o = [];
  if (null != n) return cn(t, (n + a) % 7, s, "day");
  for (i = 0; i < 7; i++) o[i] = cn(t, (i + a) % 7, s, "day");
  return o
 }
 w.calendar = function(e, t, n) {
  return d(e = this._calendar[e] || this._calendar.sameElse) ? e.call(t, n) : e
 }, w.longDateFormat = function(e) {
  var t = this._longDateFormat[e],
   n = this._longDateFormat[e.toUpperCase()];
  return t || !n ? t : (this._longDateFormat[e] = n.match(te).map(function(e) {
   return "MMMM" === e || "MM" === e || "DD" === e || "dddd" === e ? e.slice(1) : e
  }).join(""), this._longDateFormat[e])
 }, w.invalidDate = function() {
  return this._invalidDate
 }, w.ordinal = function(e) {
  return this._ordinal.replace("%d", e)
 }, w.preparse = dn, w.postformat = dn, w.relativeTime = function(e, t, n, s) {
  var i = this._relativeTime[n];
  return d(i) ? i(e, t, n, s) : i.replace(/%d/i, e)
 }, w.pastFuture = function(e, t) {
  return d(e = this._relativeTime[0 < e ? "future" : "past"]) ? e(t) : e.replace(/%s/i, t)
 }, w.set = function(e) {
  var t, n;
  for (n in e) c(e, n) && (d(t = e[n]) ? this[n] = t : this["_" + n] = t);
  this._config = e, this._dayOfMonthOrdinalParseLenient = new RegExp((this._dayOfMonthOrdinalParse.source || this._ordinalParse.source) + "|" + /\d{1,2}/.source)
 }, w.eras = function(e, t) {
  for (var n, s = this._eras || mt("en")._eras, i = 0, r = s.length; i < r; ++i) {
   switch (typeof s[i].since) {
    case "string":
     n = f(s[i].since).startOf("day"), s[i].since = n.valueOf();
     break
   }
   switch (typeof s[i].until) {
    case "undefined":
     s[i].until = 1 / 0;
     break;
    case "string":
     n = f(s[i].until).startOf("day").valueOf(), s[i].until = n.valueOf();
     break
   }
  }
  return s
 }, w.erasParse = function(e, t, n) {
  var s, i, r, a, o, u = this.eras();
  for (e = e.toUpperCase(), s = 0, i = u.length; s < i; ++s)
   if (r = u[s].name.toUpperCase(), a = u[s].abbr.toUpperCase(), o = u[s].narrow.toUpperCase(), n) switch (t) {
    case "N":
    case "NN":
    case "NNN":
     if (a === e) return u[s];
     break;
    case "NNNN":
     if (r === e) return u[s];
     break;
    case "NNNNN":
     if (o === e) return u[s];
     break
   } else if (0 <= [r, a, o].indexOf(e)) return u[s]
 }, w.erasConvertYear = function(e, t) {
  var n = e.since <= e.until ? 1 : -1;
  return void 0 === t ? f(e.since).year() : f(e.since).year() + (t - e.offset) * n
 }, w.erasAbbrRegex = function(e) {
  return c(this, "_erasAbbrRegex") || an.call(this), e ? this._erasAbbrRegex : this._erasRegex
 }, w.erasNameRegex = function(e) {
  return c(this, "_erasNameRegex") || an.call(this), e ? this._erasNameRegex : this._erasRegex
 }, w.erasNarrowRegex = function(e) {
  return c(this, "_erasNarrowRegex") || an.call(this), e ? this._erasNarrowRegex : this._erasRegex
 }, w.months = function(e, t) {
  return e ? (a(this._months) ? this._months : this._months[(this._months.isFormat || He).test(t) ? "format" : "standalone"])[e.month()] : a(this._months) ? this._months : this._months.standalone
 }, w.monthsShort = function(e, t) {
  return e ? (a(this._monthsShort) ? this._monthsShort : this._monthsShort[He.test(t) ? "format" : "standalone"])[e.month()] : a(this._monthsShort) ? this._monthsShort : this._monthsShort.standalone
 }, w.monthsParse = function(e, t, n) {
  var s, i;
  if (this._monthsParseExact) return function(e, t, n) {
   var s, i, r, e = e.toLocaleLowerCase();
   if (!this._monthsParse)
    for (this._monthsParse = [], this._longMonthsParse = [], this._shortMonthsParse = [], s = 0; s < 12; ++s) r = l([2e3, s]), this._shortMonthsParse[s] = this.monthsShort(r, "").toLocaleLowerCase(), this._longMonthsParse[s] = this.months(r, "").toLocaleLowerCase();
   return n ? "MMM" === t ? -1 !== (i = S.call(this._shortMonthsParse, e)) ? i : null : -1 !== (i = S.call(this._longMonthsParse, e)) ? i : null : "MMM" === t ? -1 !== (i = S.call(this._shortMonthsParse, e)) || -1 !== (i = S.call(this._longMonthsParse, e)) ? i : null : -1 !== (i = S.call(this._longMonthsParse, e)) || -1 !== (i = S.call(this._shortMonthsParse, e)) ? i : null
  }.call(this, e, t, n);
  for (this._monthsParse || (this._monthsParse = [], this._longMonthsParse = [], this._shortMonthsParse = []), s = 0; s < 12; s++) {
   if (i = l([2e3, s]), n && !this._longMonthsParse[s] && (this._longMonthsParse[s] = new RegExp("^" + this.months(i, "").replace(".", "") + "$", "i"), this._shortMonthsParse[s] = new RegExp("^" + this.monthsShort(i, "").replace(".", "") + "$", "i")), n || this._monthsParse[s] || (i = "^" + this.months(i, "") + "|^" + this.monthsShort(i, ""), this._monthsParse[s] = new RegExp(i.replace(".", ""), "i")), n && "MMMM" === t && this._longMonthsParse[s].test(e)) return s;
   if (n && "MMM" === t && this._shortMonthsParse[s].test(e)) return s;
   if (!n && this._monthsParse[s].test(e)) return s
  }
 }, w.monthsRegex = function(e) {
  return this._monthsParseExact ? (c(this, "_monthsRegex") || Ee.call(this), e ? this._monthsStrictRegex : this._monthsRegex) : (c(this, "_monthsRegex") || (this._monthsRegex = Le), this._monthsStrictRegex && e ? this._monthsStrictRegex : this._monthsRegex)
 }, w.monthsShortRegex = function(e) {
  return this._monthsParseExact ? (c(this, "_monthsRegex") || Ee.call(this), e ? this._monthsShortStrictRegex : this._monthsShortRegex) : (c(this, "_monthsShortRegex") || (this._monthsShortRegex = Fe), this._monthsShortStrictRegex && e ? this._monthsShortStrictRegex : this._monthsShortRegex)
 }, w.week = function(e) {
  return qe(e, this._week.dow, this._week.doy).week
 }, w.firstDayOfYear = function() {
  return this._week.doy
 }, w.firstDayOfWeek = function() {
  return this._week.dow
 }, w.weekdays = function(e, t) {
  return t = a(this._weekdays) ? this._weekdays : this._weekdays[e && !0 !== e && this._weekdays.isFormat.test(t) ? "format" : "standalone"], !0 === e ? Be(t, this._week.dow) : e ? t[e.day()] : t
 }, w.weekdaysMin = function(e) {
  return !0 === e ? Be(this._weekdaysMin, this._week.dow) : e ? this._weekdaysMin[e.day()] : this._weekdaysMin
 }, w.weekdaysShort = function(e) {
  return !0 === e ? Be(this._weekdaysShort, this._week.dow) : e ? this._weekdaysShort[e.day()] : this._weekdaysShort
 }, w.weekdaysParse = function(e, t, n) {
  var s, i;
  if (this._weekdaysParseExact) return function(e, t, n) {
   var s, i, r, e = e.toLocaleLowerCase();
   if (!this._weekdaysParse)
    for (this._weekdaysParse = [], this._shortWeekdaysParse = [], this._minWeekdaysParse = [], s = 0; s < 7; ++s) r = l([2e3, 1]).day(s), this._minWeekdaysParse[s] = this.weekdaysMin(r, "").toLocaleLowerCase(), this._shortWeekdaysParse[s] = this.weekdaysShort(r, "").toLocaleLowerCase(), this._weekdaysParse[s] = this.weekdays(r, "").toLocaleLowerCase();
   return n ? "dddd" === t ? -1 !== (i = S.call(this._weekdaysParse, e)) ? i : null : "ddd" === t ? -1 !== (i = S.call(this._shortWeekdaysParse, e)) ? i : null : -1 !== (i = S.call(this._minWeekdaysParse, e)) ? i : null : "dddd" === t ? -1 !== (i = S.call(this._weekdaysParse, e)) || -1 !== (i = S.call(this._shortWeekdaysParse, e)) || -1 !== (i = S.call(this._minWeekdaysParse, e)) ? i : null : "ddd" === t ? -1 !== (i = S.call(this._shortWeekdaysParse, e)) || -1 !== (i = S.call(this._weekdaysParse, e)) || -1 !== (i = S.call(this._minWeekdaysParse, e)) ? i : null : -1 !== (i = S.call(this._minWeekdaysParse, e)) || -1 !== (i = S.call(this._weekdaysParse, e)) || -1 !== (i = S.call(this._shortWeekdaysParse, e)) ? i : null
  }.call(this, e, t, n);
  for (this._weekdaysParse || (this._weekdaysParse = [], this._minWeekdaysParse = [], this._shortWeekdaysParse = [], this._fullWeekdaysParse = []), s = 0; s < 7; s++) {
   if (i = l([2e3, 1]).day(s), n && !this._fullWeekdaysParse[s] && (this._fullWeekdaysParse[s] = new RegExp("^" + this.weekdays(i, "").replace(".", "\\.?") + "$", "i"), this._shortWeekdaysParse[s] = new RegExp("^" + this.weekdaysShort(i, "").replace(".", "\\.?") + "$", "i"), this._minWeekdaysParse[s] = new RegExp("^" + this.weekdaysMin(i, "").replace(".", "\\.?") + "$", "i")), this._weekdaysParse[s] || (i = "^" + this.weekdays(i, "") + "|^" + this.weekdaysShort(i, "") + "|^" + this.weekdaysMin(i, ""), this._weekdaysParse[s] = new RegExp(i.replace(".", ""), "i")), n && "dddd" === t && this._fullWeekdaysParse[s].test(e)) return s;
   if (n && "ddd" === t && this._shortWeekdaysParse[s].test(e)) return s;
   if (n && "dd" === t && this._minWeekdaysParse[s].test(e)) return s;
   if (!n && this._weekdaysParse[s].test(e)) return s
  }
 }, w.weekdaysRegex = function(e) {
  return this._weekdaysParseExact ? (c(this, "_weekdaysRegex") || nt.call(this), e ? this._weekdaysStrictRegex : this._weekdaysRegex) : (c(this, "_weekdaysRegex") || (this._weekdaysRegex = Ke), this._weekdaysStrictRegex && e ? this._weekdaysStrictRegex : this._weekdaysRegex)
 }, w.weekdaysShortRegex = function(e) {
  return this._weekdaysParseExact ? (c(this, "_weekdaysRegex") || nt.call(this), e ? this._weekdaysShortStrictRegex : this._weekdaysShortRegex) : (c(this, "_weekdaysShortRegex") || (this._weekdaysShortRegex = et), this._weekdaysShortStrictRegex && e ? this._weekdaysShortStrictRegex : this._weekdaysShortRegex)
 }, w.weekdaysMinRegex = function(e) {
  return this._weekdaysParseExact ? (c(this, "_weekdaysRegex") || nt.call(this), e ? this._weekdaysMinStrictRegex : this._weekdaysMinRegex) : (c(this, "_weekdaysMinRegex") || (this._weekdaysMinRegex = tt), this._weekdaysMinStrictRegex && e ? this._weekdaysMinStrictRegex : this._weekdaysMinRegex)
 }, w.isPM = function(e) {
  return "p" === (e + "").toLowerCase().charAt(0)
 }, w.meridiem = function(e, t, n) {
  return 11 < e ? n ? "pm" : "PM" : n ? "am" : "AM"
 }, ct("en", {
  eras: [{
   since: "0001-01-01",
   until: 1 / 0,
   offset: 1,
   name: "Anno Domini",
   narrow: "AD",
   abbr: "AD"
  }, {
   since: "0000-12-31",
   until: -1 / 0,
   offset: 1,
   name: "Before Christ",
   narrow: "BC",
   abbr: "BC"
  }],
  dayOfMonthOrdinalParse: /\d{1,2}(th|st|nd|rd)/,
  ordinal: function(e) {
   var t = e % 10;
   return e + (1 === g(e % 100 / 10) ? "th" : 1 == t ? "st" : 2 == t ? "nd" : 3 == t ? "rd" : "th")
  }
 }), f.lang = e("moment.lang is deprecated. Use moment.locale instead.", ct), f.langData = e("moment.langData is deprecated. Use moment.localeData instead.", mt);
 var _n = Math.abs;

 function yn(e, t, n, s) {
  t = C(t, n);
  return e._milliseconds += s * t._milliseconds, e._days += s * t._days, e._months += s * t._months, e._bubble()
 }

 function gn(e) {
  return e < 0 ? Math.floor(e) : Math.ceil(e)
 }

 function wn(e) {
  return 4800 * e / 146097
 }

 function pn(e) {
  return 146097 * e / 4800
 }

 function kn(e) {
  return function() {
   return this.as(e)
  }
 }
 pe = kn("ms"), me = kn("s"), Ce = kn("m"), we = kn("h"), ge = kn("d"), Je = kn("w"), k = kn("M"), _e = kn("Q"), ve = kn("y");

 function vn(e) {
  return function() {
   return this.isValid() ? this._data[e] : NaN
  }
 }
 var ye = vn("milliseconds"),
  ke = vn("seconds"),
  Ie = vn("minutes"),
  w = vn("hours"),
  Mn = vn("days"),
  Dn = vn("months"),
  Sn = vn("years");
 var Yn = Math.round,
  On = {
   ss: 44,
   s: 45,
   m: 45,
   h: 22,
   d: 26,
   w: null,
   M: 11
  };

 function bn(e, t, n, s) {
  var i = C(e).abs(),
   r = Yn(i.as("s")),
   a = Yn(i.as("m")),
   o = Yn(i.as("h")),
   u = Yn(i.as("d")),
   l = Yn(i.as("M")),
   h = Yn(i.as("w")),
   i = Yn(i.as("y")),
   r = (r <= n.ss ? ["s", r] : r < n.s && ["ss", r]) || a <= 1 && ["m"] || a < n.m && ["mm", a] || o <= 1 && ["h"] || o < n.h && ["hh", o] || u <= 1 && ["d"] || u < n.d && ["dd", u];
  return (r = (r = null != n.w ? r || h <= 1 && ["w"] || h < n.w && ["ww", h] : r) || l <= 1 && ["M"] || l < n.M && ["MM", l] || i <= 1 && ["y"] || ["yy", i])[2] = t, r[3] = 0 < +e, r[4] = s,
   function(e, t, n, s, i) {
    return i.relativeTime(t || 1, !!n, e, s)
   }.apply(null, r)
 }
 var xn = Math.abs;

 function Tn(e) {
  return (0 < e) - (e < 0) || +e
 }

 function Nn() {
  if (!this.isValid()) return this.localeData().invalidDate();
  var e, t, n, s, i, r, a, o = xn(this._milliseconds) / 1e3,
   u = xn(this._days),
   l = xn(this._months),
   h = this.asSeconds();
  return h ? (e = y(o / 60), t = y(e / 60), o %= 60, e %= 60, n = y(l / 12), l %= 12, s = o ? o.toFixed(3).replace(/\.?0+$/, "") : "", i = Tn(this._months) !== Tn(h) ? "-" : "", r = Tn(this._days) !== Tn(h) ? "-" : "", a = Tn(this._milliseconds) !== Tn(h) ? "-" : "", (h < 0 ? "-" : "") + "P" + (n ? i + n + "Y" : "") + (l ? i + l + "M" : "") + (u ? r + u + "D" : "") + (t || e || o ? "T" : "") + (t ? a + t + "H" : "") + (e ? a + e + "M" : "") + (o ? a + s + "S" : "")) : "P0D"
 }
 var U = Ct.prototype;
 return U.isValid = function() {
  return this._isValid
 }, U.abs = function() {
  var e = this._data;
  return this._milliseconds = _n(this._milliseconds), this._days = _n(this._days), this._months = _n(this._months), e.milliseconds = _n(e.milliseconds), e.seconds = _n(e.seconds), e.minutes = _n(e.minutes), e.hours = _n(e.hours), e.months = _n(e.months), e.years = _n(e.years), this
 }, U.add = function(e, t) {
  return yn(this, e, t, 1)
 }, U.subtract = function(e, t) {
  return yn(this, e, t, -1)
 }, U.as = function(e) {
  if (!this.isValid()) return NaN;
  var t, n, s = this._milliseconds;
  if ("month" === (e = _(e)) || "quarter" === e || "year" === e) switch (t = this._days + s / 864e5, n = this._months + wn(t), e) {
   case "month":
    return n;
   case "quarter":
    return n / 3;
   case "year":
    return n / 12
  } else switch (t = this._days + Math.round(pn(this._months)), e) {
   case "week":
    return t / 7 + s / 6048e5;
   case "day":
    return t + s / 864e5;
   case "hour":
    return 24 * t + s / 36e5;
   case "minute":
    return 1440 * t + s / 6e4;
   case "second":
    return 86400 * t + s / 1e3;
   case "millisecond":
    return Math.floor(864e5 * t) + s;
   default:
    throw new Error("Unknown unit " + e)
  }
 }, U.asMilliseconds = pe, U.asSeconds = me, U.asMinutes = Ce, U.asHours = we, U.asDays = ge, U.asWeeks = Je, U.asMonths = k, U.asQuarters = _e, U.asYears = ve, U.valueOf = function() {
  return this.isValid() ? this._milliseconds + 864e5 * this._days + this._months % 12 * 2592e6 + 31536e6 * g(this._months / 12) : NaN
 }, U._bubble = function() {
  var e = this._milliseconds,
   t = this._days,
   n = this._months,
   s = this._data;
  return 0 <= e && 0 <= t && 0 <= n || e <= 0 && t <= 0 && n <= 0 || (e += 864e5 * gn(pn(n) + t), n = t = 0), s.milliseconds = e % 1e3, e = y(e / 1e3), s.seconds = e % 60, e = y(e / 60), s.minutes = e % 60, e = y(e / 60), s.hours = e % 24, t += y(e / 24), n += e = y(wn(t)), t -= gn(pn(e)), e = y(n / 12), n %= 12, s.days = t, s.months = n, s.years = e, this
 }, U.clone = function() {
  return C(this)
 }, U.get = function(e) {
  return e = _(e), this.isValid() ? this[e + "s"]() : NaN
 }, U.milliseconds = ye, U.seconds = ke, U.minutes = Ie, U.hours = w, U.days = Mn, U.weeks = function() {
  return y(this.days() / 7)
 }, U.months = Dn, U.years = Sn, U.humanize = function(e, t) {
  if (!this.isValid()) return this.localeData().invalidDate();
  var n = !1,
   s = On;
  return "object" == typeof e && (t = e, e = !1), "boolean" == typeof e && (n = e), "object" == typeof t && (s = Object.assign({}, On, t), null != t.s && null == t.ss && (s.ss = t.s - 1)), e = this.localeData(), t = bn(this, !n, s, e), n && (t = e.pastFuture(+this, t)), e.postformat(t)
 }, U.toISOString = Nn, U.toString = Nn, U.toJSON = Nn, U.locale = Xt, U.localeData = Kt, U.toIsoString = e("toIsoString() is deprecated. Please use toISOString() instead (notice the capitals)", Nn), U.lang = Xe, s("X", 0, 0, "unix"), s("x", 0, 0, "valueOf"), v("x", De), v("X", /[+-]?\d+(\.\d{1,3})?/), D("X", function(e, t, n) {
  n._d = new Date(1e3 * parseFloat(e))
 }), D("x", function(e, t, n) {
  n._d = new Date(g(e))
 }), f.version = "2.29.4", H = W, f.fn = i, f.min = function() {
  return Rt("isBefore", [].slice.call(arguments, 0))
 }, f.max = function() {
  return Rt("isAfter", [].slice.call(arguments, 0))
 }, f.now = function() {
  return Date.now ? Date.now() : +new Date
 }, f.utc = l, f.unix = function(e) {
  return W(1e3 * e)
 }, f.months = function(e, t) {
  return fn(e, t, "months")
 }, f.isDate = V, f.locale = ct, f.invalid = I, f.duration = C, f.isMoment = h, f.weekdays = function(e, t, n) {
  return mn(e, t, n, "weekdays")
 }, f.parseZone = function() {
  return W.apply(null, arguments).parseZone()
 }, f.localeData = mt, f.isDuration = Ut, f.monthsShort = function(e, t) {
  return fn(e, t, "monthsShort")
 }, f.weekdaysMin = function(e, t, n) {
  return mn(e, t, n, "weekdaysMin")
 }, f.defineLocale = ft, f.updateLocale = function(e, t) {
  var n, s;
  return null != t ? (s = ot, null != R[e] && null != R[e].parentLocale ? R[e].set(X(R[e]._config, t)) : (t = X(s = null != (n = dt(e)) ? n._config : s, t), null == n && (t.abbr = e), (s = new K(t)).parentLocale = R[e], R[e] = s), ct(e)) : null != R[e] && (null != R[e].parentLocale ? (R[e] = R[e].parentLocale, e === ct() && ct(e)) : null != R[e] && delete R[e]), R[e]
 }, f.locales = function() {
  return ee(R)
 }, f.weekdaysShort = function(e, t, n) {
  return mn(e, t, n, "weekdaysShort")
 }, f.normalizeUnits = _, f.relativeTimeRounding = function(e) {
  return void 0 === e ? Yn : "function" == typeof e && (Yn = e, !0)
 }, f.relativeTimeThreshold = function(e, t) {
  return void 0 !== On[e] && (void 0 === t ? On[e] : (On[e] = t, "s" === e && (On.ss = t - 1), !0))
 }, f.calendarFormat = function(e, t) {
  return (e = e.diff(t, "days", !0)) < -6 ? "sameElse" : e < -1 ? "lastWeek" : e < 0 ? "lastDay" : e < 1 ? "sameDay" : e < 2 ? "nextDay" : e < 7 ? "nextWeek" : "sameElse"
 }, f.prototype = i, f.HTML5_FMT = {
  DATETIME_LOCAL: "YYYY-MM-DDTHH:mm",
  DATETIME_LOCAL_SECONDS: "YYYY-MM-DDTHH:mm:ss",
  DATETIME_LOCAL_MS: "YYYY-MM-DDTHH:mm:ss.SSS",
  DATE: "YYYY-MM-DD",
  TIME: "HH:mm",
  TIME_SECONDS: "HH:mm:ss",
  TIME_MS: "HH:mm:ss.SSS",
  WEEK: "GGGG-[W]WW",
  MONTH: "YYYY-MM"
 }, f
});;
window.EventBus = new Vue();
Vue.filter('upper', function(value) {
 return value.toUpperCase();
});
Vue.filter('lower', function(value) {
 return value.toLowerCase();
});
Vue.filter('hdate', value => {
 return new Date(value * 1000).toLocaleDateString();
});
Vue.filter('hdatetime', function(value, format = "DD/MM/YYYY HH:mm:ss") {
 return moment(value * 1000).format(format);
});
Vue.filter('fromNow', function(value, numberOfSecondsFromWhichWeSwitchToNormalDate = null) {
 if (null === numberOfSecondsFromWhichWeSwitchToNormalDate || Math.floor(Date.now() / 1000) - value < numberOfSecondsFromWhichWeSwitchToNormalDate) {
  let date = moment(value * 1000);
  if (date.isSame(moment().subtract(1, 'days').startOf('day'), 'd')) {
   return date.calendar().split(' ')[0];
  }
  return date.fromNow();
 }
 return Vue.filter('hdatetime')(value);
});
Vue.filter('formattedDate', function(value, numberOfSecondsSwitch = null) {
 let date = moment(value * 1000);
 if (null === numberOfSecondsSwitch || (Math.floor(Date.now() / 1000) - value < numberOfSecondsSwitch && value - Math.floor(Date.now() / 1000) < numberOfSecondsSwitch)) {
  return date.from(new Date().setUTCHours(0, 0, 0, 0));
 }
 return date.format('D MMMM YYYY');
});
Vue.filter('date_format', function(value, format = null) {
 if (null === format) {
  return new Date(value * 1000).toLocaleString();
 }
 return moment(value * 1000).format(format).replace('º', '');
});
Vue.filter('toFixed', (value, decimals = 2) => {
 return parseFloat(value).toFixed(decimals);
});
Vue.filter('br2nl', (value) => {
 const regex = new RegExp('<br\s*/?>', 'gi');
 return value.replace(regex, '');
});
Vue.filter('number_format', function(value, decimal) {
 return parseFloat(value).toFixed(decimal);
});
Vue.filter('intl_format', function(value, decimals = null) {
 const f = new Intl.NumberFormat(undefined, decimals ? {
  minimumFractionDigits: decimals
 } : undefined);
 return f.format(value);
});
Vue.filter('sprintf', function(string, ...arguments) {
 return vsprintf(string, arguments);
});
Vue.filter('capitalize', value => {
 if (!value) {
  return '';
 }
 value = value.toString();
 return value.charAt(0).toUpperCase() + value.slice(1);
});
Vue.filter('convert_to_eur', function(value, fromCurrency, decimal) {
 return parseFloat(value / fromCurrency.tx_real).toFixed(decimal);
});
Vue.filter('currency_convert', function(value, canFormat = true, decimal = 2) {
 const convertedValue = (parseFloat(value) * window.user.currency.rate).toFixed(decimal);
 if (!canFormat) {
  return convertedValue;
 }
 return Vue.filter('currency_format')(convertedValue, decimal);
});
Vue.filter('with_display_vat', function(value, isVatExempt = false) {
 const vatRate = parseFloat(window.user.currency.vat_rate);
 if (!vatRate || 1 === Number(isVatExempt)) {
  return value;
 }
 return (parseFloat(value) * (1 + vatRate / 100)).toFixed(2);
});
Vue.filter('display_price', function(value, isVatExempt = false) {
 const convertedValue = Vue.filter('currency_convert')(value, false);
 return Vue.filter('currency_format')(Vue.filter('with_display_vat')(convertedValue, isVatExempt));
});
Vue.filter('display_discount', function(convertedPrice, retail, isVatExempt = false) {
 const discount = Math.round(100 - (parseFloat(Vue.filter('with_display_vat')(convertedPrice, isVatExempt)) * 100 / retail));
 return discount > 0 ? discount : 0;
});
Vue.filter('currency_format', function(value, decimal = 2, currency = null, canRemoveZeroDecimals = true) {
 const format = currency ? window.currencies[currency].format : window.user.currency.format;
 const decimalSeparator = currency ? window.currencies[currency].decimal_separator : window.user.currency.decimal_separator;
 const thousandSeparator = currency ? window.currencies[currency].thousand_separator : window.user.currency.thousand_separator;
 let fixed = parseFloat(value).toFixed(decimal);
 if ('.' !== decimalSeparator) {
  const dot = fixed.indexOf('.');
  if (dot !== -1) {
   fixed = fixed.slice(0, dot) + decimalSeparator + fixed.slice(dot + 1);
  }
 }
 if ('' !== thousandSeparator) {
  let parts = fixed.split(decimalSeparator);
  parts[0] = parts[0].replace(/\B(?=(\d{3})+(?!\d))/g, thousandSeparator);
  fixed = parts.join(decimalSeparator);
 }
 let result = sprintf(format, fixed);
 if (canRemoveZeroDecimals) {
  result = result.replace(`${decimalSeparator}00`, '');
 }
 return result;
});
Vue.filter('currency_format_with_symbol', function(string, price) {
 if (string.includes('%s')) {
  string = string.replace('%s', price);
  return string.includes('<span>') ? string.replaceAll(/<span>|<\/span>/g, '') : string;
 }
});
Vue.filter('decode_htmlentities', function(encodedString) {
 return new DOMParser().parseFromString(encodedString, 'text/html').body.textContent || '';
});
Vue.filter('product_url', function(product, queryString = '') {
 let seoName = product.seo_name;
 if (seoName === undefined && product.product_langs && product.product_langs[window.user.lang]) {
  seoName = product.product_langs[window.user.lang].seo_name;
 }
 return '/' + window.user.lang + '/' + (product.prod_id || product.product_id) + '-' + window.globalLangs['_URL_BUY_'] + '-' + seoName + '/' + queryString;
});
Vue.filter('product_cover_url', function(productId, size, timestamp) {
 return window.URLS['CDN'] + `images/products/${productId}/${size}/${productId}-cover.jpg?v=${timestamp}`;
});
Vue.filter('product_video_url', function(productId, size, seoName, timestamp) {
 return window.URLS['CDN'] + `videos/products/${productId}/${size}/${seoName}-preview.webm?v=${timestamp}`;
});
Vue.filter('product_cover_title', function(product) {
 if (!('name' in product)) {
  return '';
 }
 let title = product.name;
 if ('type' in product && product.type !== 'Other') {
  title = title + ' ' + product.type;
 }
 if ('price' in product && parseFloat(product.price) > 0) {
  title = title + ' ' + this.currency_format(product.price);
 }
 return title;
});
Vue.filter('user_profile_url', function(user) {
 return '/' + window.user.lang + '/user/' + user.custom_rname;
});
Vue.directive('uppercase', function(el, binding) {
 el.addEventListener('input', function() {
  this.value = el.value.toUpperCase();
 });
});
Vue.directive('decode-htmlentities', function(el, encodedString) {
 el.value = new DOMParser().parseFromString(encodedString.value, 'text/html').body.textContent || '';
});
var Mixins = {
 resettable: {
  methods: {
   resetData(fields = null) {
    if (fields) {
     if (typeof fields === 'string') fields = [fields];
     const fresh_data = this.$options.data.call(this);
     fields.forEach(field => {
      Vue.set(this, field, fresh_data[field]);
     });
    } else {
     Object.assign(this, this.$options.data.call(this));
    }
   }
  }
 },
 usid: {
  methods: {
   getUsid() {
    return $('meta[name=ig-usid]').attr('content');
   }
  }
 },
 map: {
  methods: {
   orderBy(data, attributeName, isAsc = true) {
    return Object.values(data).sort((left, right) => {
     if (left[attributeName] == null || right[attributeName] == null) return -1;
     const leftValue = left[attributeName].trimLeft(),
      rightValue = right[attributeName].trimLeft();
     return leftValue == rightValue ? 0 : (leftValue < rightValue ? isAsc ? -1 : 1 : isAsc ? 1 : -1);
    });
   }
  }
 },
 objects: {
  methods: {
   areObjectsEqual(obj1, obj2) {
    const obj1Keys = Object.keys(obj1);
    const obj2Keys = Object.keys(obj2);
    if (obj1Keys.length !== obj2Keys.length) return false;
    for (let objKey of obj1Keys) {
     if (obj1[objKey] !== obj2[objKey]) return false;
    }
    return true;
   },
   isObjectEmpty(obj) {
    if (obj instanceof Object) return Object.keys(obj).length === 0;
   }
  }
 },
 strings: {
  methods: {
   isStringEmpty(string) {
    string = String(string);
    return string === undefined || string === null || string === 'null' || string.trim() === '';
   },
   decodeHtml(htmlEncoded) {
    return new DOMParser().parseFromString(htmlEncoded, 'text/html').body.textContent || '';
   },
   sanitize(string) {
    if (!string) {
     return '';
    }
    const mapping = [{
     'base': 'A',
     'letters': /[\u0041\u24B6\uFF21\u00C0\u00C1\u00C2\u1EA6\u1EA4\u1EAA\u1EA8\u00C3\u0100\u0102\u1EB0\u1EAE\u1EB4\u1EB2\u0226\u01E0\u00C4\u01DE\u1EA2\u00C5\u01FA\u01CD\u0200\u0202\u1EA0\u1EAC\u1EB6\u1E00\u0104\u023A\u2C6F]/g
    }, {
     'base': 'AA',
     'letters': /[\uA732]/g
    }, {
     'base': 'AE',
     'letters': /[\u00C6\u01FC\u01E2]/g
    }, {
     'base': 'AO',
     'letters': /[\uA734]/g
    }, {
     'base': 'AU',
     'letters': /[\uA736]/g
    }, {
     'base': 'AV',
     'letters': /[\uA738\uA73A]/g
    }, {
     'base': 'AY',
     'letters': /[\uA73C]/g
    }, {
     'base': 'B',
     'letters': /[\u0042\u24B7\uFF22\u1E02\u1E04\u1E06\u0243\u0182\u0181]/g
    }, {
     'base': 'C',
     'letters': /[\u0043\u24B8\uFF23\u0106\u0108\u010A\u010C\u00C7\u1E08\u0187\u023B\uA73E]/g
    }, {
     'base': 'D',
     'letters': /[\u0044\u24B9\uFF24\u1E0A\u010E\u1E0C\u1E10\u1E12\u1E0E\u0110\u018B\u018A\u0189\uA779]/g
    }, {
     'base': 'DZ',
     'letters': /[\u01F1\u01C4]/g
    }, {
     'base': 'Dz',
     'letters': /[\u01F2\u01C5]/g
    }, {
     'base': 'E',
     'letters': /[\u0045\u24BA\uFF25\u00C8\u00C9\u00CA\u1EC0\u1EBE\u1EC4\u1EC2\u1EBC\u0112\u1E14\u1E16\u0114\u0116\u00CB\u1EBA\u011A\u0204\u0206\u1EB8\u1EC6\u0228\u1E1C\u0118\u1E18\u1E1A\u0190\u018E]/g
    }, {
     'base': 'F',
     'letters': /[\u0046\u24BB\uFF26\u1E1E\u0191\uA77B]/g
    }, {
     'base': 'G',
     'letters': /[\u0047\u24BC\uFF27\u01F4\u011C\u1E20\u011E\u0120\u01E6\u0122\u01E4\u0193\uA7A0\uA77D\uA77E]/g
    }, {
     'base': 'H',
     'letters': /[\u0048\u24BD\uFF28\u0124\u1E22\u1E26\u021E\u1E24\u1E28\u1E2A\u0126\u2C67\u2C75\uA78D]/g
    }, {
     'base': 'I',
     'letters': /[\u0049\u24BE\uFF29\u00CC\u00CD\u00CE\u0128\u012A\u012C\u0130\u00CF\u1E2E\u1EC8\u01CF\u0208\u020A\u1ECA\u012E\u1E2C\u0197]/g
    }, {
     'base': 'J',
     'letters': /[\u004A\u24BF\uFF2A\u0134\u0248]/g
    }, {
     'base': 'K',
     'letters': /[\u004B\u24C0\uFF2B\u1E30\u01E8\u1E32\u0136\u1E34\u0198\u2C69\uA740\uA742\uA744\uA7A2]/g
    }, {
     'base': 'L',
     'letters': /[\u004C\u24C1\uFF2C\u013F\u0139\u013D\u1E36\u1E38\u013B\u1E3C\u1E3A\u0141\u023D\u2C62\u2C60\uA748\uA746\uA780]/g
    }, {
     'base': 'LJ',
     'letters': /[\u01C7]/g
    }, {
     'base': 'Lj',
     'letters': /[\u01C8]/g
    }, {
     'base': 'M',
     'letters': /[\u004D\u24C2\uFF2D\u1E3E\u1E40\u1E42\u2C6E\u019C]/g
    }, {
     'base': 'N',
     'letters': /[\u004E\u24C3\uFF2E\u01F8\u0143\u00D1\u1E44\u0147\u1E46\u0145\u1E4A\u1E48\u0220\u019D\uA790\uA7A4]/g
    }, {
     'base': 'NJ',
     'letters': /[\u01CA]/g
    }, {
     'base': 'Nj',
     'letters': /[\u01CB]/g
    }, {
     'base': 'O',
     'letters': /[\u004F\u24C4\uFF2F\u00D2\u00D3\u00D4\u1ED2\u1ED0\u1ED6\u1ED4\u00D5\u1E4C\u022C\u1E4E\u014C\u1E50\u1E52\u014E\u022E\u0230\u00D6\u022A\u1ECE\u0150\u01D1\u020C\u020E\u01A0\u1EDC\u1EDA\u1EE0\u1EDE\u1EE2\u1ECC\u1ED8\u01EA\u01EC\u00D8\u01FE\u0186\u019F\uA74A\uA74C]/g
    }, {
     'base': 'OI',
     'letters': /[\u01A2]/g
    }, {
     'base': 'OO',
     'letters': /[\uA74E]/g
    }, {
     'base': 'OU',
     'letters': /[\u0222]/g
    }, {
     'base': 'P',
     'letters': /[\u0050\u24C5\uFF30\u1E54\u1E56\u01A4\u2C63\uA750\uA752\uA754]/g
    }, {
     'base': 'Q',
     'letters': /[\u0051\u24C6\uFF31\uA756\uA758\u024A]/g
    }, {
     'base': 'R',
     'letters': /[\u0052\u24C7\uFF32\u0154\u1E58\u0158\u0210\u0212\u1E5A\u1E5C\u0156\u1E5E\u024C\u2C64\uA75A\uA7A6\uA782]/g
    }, {
     'base': 'S',
     'letters': /[\u0053\u24C8\uFF33\u1E9E\u015A\u1E64\u015C\u1E60\u0160\u1E66\u1E62\u1E68\u0218\u015E\u2C7E\uA7A8\uA784]/g
    }, {
     'base': 'T',
     'letters': /[\u0054\u24C9\uFF34\u1E6A\u0164\u1E6C\u021A\u0162\u1E70\u1E6E\u0166\u01AC\u01AE\u023E\uA786]/g
    }, {
     'base': 'TZ',
     'letters': /[\uA728]/g
    }, {
     'base': 'U',
     'letters': /[\u0055\u24CA\uFF35\u00D9\u00DA\u00DB\u0168\u1E78\u016A\u1E7A\u016C\u00DC\u01DB\u01D7\u01D5\u01D9\u1EE6\u016E\u0170\u01D3\u0214\u0216\u01AF\u1EEA\u1EE8\u1EEE\u1EEC\u1EF0\u1EE4\u1E72\u0172\u1E76\u1E74\u0244]/g
    }, {
     'base': 'V',
     'letters': /[\u0056\u24CB\uFF36\u1E7C\u1E7E\u01B2\uA75E\u0245]/g
    }, {
     'base': 'VY',
     'letters': /[\uA760]/g
    }, {
     'base': 'W',
     'letters': /[\u0057\u24CC\uFF37\u1E80\u1E82\u0174\u1E86\u1E84\u1E88\u2C72]/g
    }, {
     'base': 'X',
     'letters': /[\u0058\u24CD\uFF38\u1E8A\u1E8C]/g
    }, {
     'base': 'Y',
     'letters': /[\u0059\u24CE\uFF39\u1EF2\u00DD\u0176\u1EF8\u0232\u1E8E\u0178\u1EF6\u1EF4\u01B3\u024E\u1EFE]/g
    }, {
     'base': 'Z',
     'letters': /[\u005A\u24CF\uFF3A\u0179\u1E90\u017B\u017D\u1E92\u1E94\u01B5\u0224\u2C7F\u2C6B\uA762]/g
    }, {
     'base': 'a',
     'letters': /[\u0061\u24D0\uFF41\u1E9A\u00E0\u00E1\u00E2\u1EA7\u1EA5\u1EAB\u1EA9\u00E3\u0101\u0103\u1EB1\u1EAF\u1EB5\u1EB3\u0227\u01E1\u00E4\u01DF\u1EA3\u00E5\u01FB\u01CE\u0201\u0203\u1EA1\u1EAD\u1EB7\u1E01\u0105\u2C65\u0250]/g
    }, {
     'base': 'aa',
     'letters': /[\uA733]/g
    }, {
     'base': 'ae',
     'letters': /[\u00E6\u01FD\u01E3]/g
    }, {
     'base': 'ao',
     'letters': /[\uA735]/g
    }, {
     'base': 'au',
     'letters': /[\uA737]/g
    }, {
     'base': 'av',
     'letters': /[\uA739\uA73B]/g
    }, {
     'base': 'ay',
     'letters': /[\uA73D]/g
    }, {
     'base': 'b',
     'letters': /[\u0062\u24D1\uFF42\u1E03\u1E05\u1E07\u0180\u0183\u0253]/g
    }, {
     'base': 'c',
     'letters': /[\u0063\u24D2\uFF43\u0107\u0109\u010B\u010D\u00E7\u1E09\u0188\u023C\uA73F\u2184]/g
    }, {
     'base': 'd',
     'letters': /[\u0064\u24D3\uFF44\u1E0B\u010F\u1E0D\u1E11\u1E13\u1E0F\u0111\u018C\u0256\u0257\uA77A]/g
    }, {
     'base': 'dz',
     'letters': /[\u01F3\u01C6]/g
    }, {
     'base': 'e',
     'letters': /[\u0065\u24D4\uFF45\u00E8\u00E9\u00EA\u1EC1\u1EBF\u1EC5\u1EC3\u1EBD\u0113\u1E15\u1E17\u0115\u0117\u00EB\u1EBB\u011B\u0205\u0207\u1EB9\u1EC7\u0229\u1E1D\u0119\u1E19\u1E1B\u0247\u025B\u01DD]/g
    }, {
     'base': 'f',
     'letters': /[\u0066\u24D5\uFF46\u1E1F\u0192\uA77C]/g
    }, {
     'base': 'g',
     'letters': /[\u0067\u24D6\uFF47\u01F5\u011D\u1E21\u011F\u0121\u01E7\u0123\u01E5\u0260\uA7A1\u1D79\uA77F]/g
    }, {
     'base': 'h',
     'letters': /[\u0068\u24D7\uFF48\u0125\u1E23\u1E27\u021F\u1E25\u1E29\u1E2B\u1E96\u0127\u2C68\u2C76\u0265]/g
    }, {
     'base': 'hv',
     'letters': /[\u0195]/g
    }, {
     'base': 'i',
     'letters': /[\u0069\u24D8\uFF49\u00EC\u00ED\u00EE\u0129\u012B\u012D\u00EF\u1E2F\u1EC9\u01D0\u0209\u020B\u1ECB\u012F\u1E2D\u0268\u0131]/g
    }, {
     'base': 'j',
     'letters': /[\u006A\u24D9\uFF4A\u0135\u01F0\u0249]/g
    }, {
     'base': 'k',
     'letters': /[\u006B\u24DA\uFF4B\u1E31\u01E9\u1E33\u0137\u1E35\u0199\u2C6A\uA741\uA743\uA745\uA7A3]/g
    }, {
     'base': 'l',
     'letters': /[\u006C\u24DB\uFF4C\u0140\u013A\u013E\u1E37\u1E39\u013C\u1E3D\u1E3B\u017F\u0142\u019A\u026B\u2C61\uA749\uA781\uA747]/g
    }, {
     'base': 'lj',
     'letters': /[\u01C9]/g
    }, {
     'base': 'm',
     'letters': /[\u006D\u24DC\uFF4D\u1E3F\u1E41\u1E43\u0271\u026F]/g
    }, {
     'base': 'n',
     'letters': /[\u006E\u24DD\uFF4E\u01F9\u0144\u00F1\u1E45\u0148\u1E47\u0146\u1E4B\u1E49\u019E\u0272\u0149\uA791\uA7A5]/g
    }, {
     'base': 'nj',
     'letters': /[\u01CC]/g
    }, {
     'base': 'o',
     'letters': /[\u006F\u24DE\uFF4F\u00F2\u00F3\u00F4\u1ED3\u1ED1\u1ED7\u1ED5\u00F5\u1E4D\u022D\u1E4F\u014D\u1E51\u1E53\u014F\u022F\u0231\u00F6\u022B\u1ECF\u0151\u01D2\u020D\u020F\u01A1\u1EDD\u1EDB\u1EE1\u1EDF\u1EE3\u1ECD\u1ED9\u01EB\u01ED\u00F8\u01FF\u0254\uA74B\uA74D\u0275]/g
    }, {
     'base': 'oi',
     'letters': /[\u01A3]/g
    }, {
     'base': 'ou',
     'letters': /[\u0223]/g
    }, {
     'base': 'oo',
     'letters': /[\uA74F]/g
    }, {
     'base': 'p',
     'letters': /[\u0070\u24DF\uFF50\u1E55\u1E57\u01A5\u1D7D\uA751\uA753\uA755]/g
    }, {
     'base': 'q',
     'letters': /[\u0071\u24E0\uFF51\u024B\uA757\uA759]/g
    }, {
     'base': 'r',
     'letters': /[\u0072\u24E1\uFF52\u0155\u1E59\u0159\u0211\u0213\u1E5B\u1E5D\u0157\u1E5F\u024D\u027D\uA75B\uA7A7\uA783]/g
    }, {
     'base': 's',
     'letters': /[\u0073\u24E2\uFF53\u00DF\u015B\u1E65\u015D\u1E61\u0161\u1E67\u1E63\u1E69\u0219\u015F\u023F\uA7A9\uA785\u1E9B]/g
    }, {
     'base': 't',
     'letters': /[\u0074\u24E3\uFF54\u1E6B\u1E97\u0165\u1E6D\u021B\u0163\u1E71\u1E6F\u0167\u01AD\u0288\u2C66\uA787]/g
    }, {
     'base': 'tz',
     'letters': /[\uA729]/g
    }, {
     'base': 'u',
     'letters': /[\u0075\u24E4\uFF55\u00F9\u00FA\u00FB\u0169\u1E79\u016B\u1E7B\u016D\u00FC\u01DC\u01D8\u01D6\u01DA\u1EE7\u016F\u0171\u01D4\u0215\u0217\u01B0\u1EEB\u1EE9\u1EEF\u1EED\u1EF1\u1EE5\u1E73\u0173\u1E77\u1E75\u0289]/g
    }, {
     'base': 'v',
     'letters': /[\u0076\u24E5\uFF56\u1E7D\u1E7F\u028B\uA75F\u028C]/g
    }, {
     'base': 'vy',
     'letters': /[\uA761]/g
    }, {
     'base': 'w',
     'letters': /[\u0077\u24E6\uFF57\u1E81\u1E83\u0175\u1E87\u1E85\u1E98\u1E89\u2C73]/g
    }, {
     'base': 'x',
     'letters': /[\u0078\u24E7\uFF58\u1E8B\u1E8D]/g
    }, {
     'base': 'y',
     'letters': /[\u0079\u24E8\uFF59\u1EF3\u00FD\u0177\u1EF9\u0233\u1E8F\u00FF\u1EF7\u1E99\u1EF5\u01B4\u024F\u1EFF]/g
    }, {
     'base': 'z',
     'letters': /[\u007A\u24E9\uFF5A\u017A\u1E91\u017C\u017E\u1E93\u1E95\u01B6\u0225\u0240\u2C6C\uA763]/g
    }];
    for (let i = 0; i < mapping.length; i++) {
     string = string.replace(mapping[i].letters, mapping[i].base);
    }
    return string.replace(/[^a-zA-Z\d\s]/g, ' ').replace(/\s\s+/g, ' ');
   }
  }
 },
 fancyboxModal: {
  methods: {
   showModal(id, options = null) {
    let parameters = {
     src: '#' + id,
     animationDuration: 0,
     touch: false,
     'afterShow': function() {
      document.getElementsByClassName('fancybox-overlay')[0].addEventListener("mousedown", function(event) {
       if (event.target.classList.contains("fancybox-overlay")) {
        jQuery.fancybox.close();
       }
      });
     },
     'helpers': {
      'overlay': {
       'closeClick': false
      }
     }
    };
    if (null !== options && typeof options === 'object') {
     for (let option in options) {
      if (false === parameters.hasOwnProperty(option)) {
       parameters[option] = options[option];
      }
     }
    }
    jQuery.fancybox.open(parameters);
   },
   closeModal() {
    jQuery.fancybox.close();
   }
  }
 },
 effects: {
  methods: {
   scrollTo(selectors) {
    let target = null;
    if (Array.isArray(selectors)) {
     let container = document.querySelectorAll(selectors.join(', '));
     if (container.length === 0) {
      return;
     }
     target = container[0];
    } else if (typeof selectors === 'string') {
     if (selectors.includes('#')) {
      target = document.getElementById(selectors);
     } else if (selectors.includes('.')) {
      let container = document.getElementsByClassName(selectors);
      if (container.length === 0) {
       return;
      }
      target = container[0];
     }
    }
    if (null !== target) {
     window.scrollTo({
      top: target.offsetTop,
      behavior: 'smooth'
     })
    }
   }
  }
 },
 rendering: {
  methods: {
   onRender(callbackFunction) {
    if (null !== callbackFunction && typeof callbackFunction === "function") {
     this.$nextTick(() => callbackFunction());
    }
   }
  }
 },
 socials: {
  methods: {
   shareOnFacebook(url, text, callback = null) {
    FB.ui({
     method: 'share',
     href: url,
     display: 'popup',
     quote: text
    }, function(response) {
     if (undefined === response) {
      return;
     }
     if (null !== callback && typeof callback === "function") {
      callback(response, url, text);
     }
    });
   },
   shareOnTwitter(url, text) {
    const twitterUrl = 'https://twitter.com/intent/tweet?' + 'text=' + encodeURIComponent(text.length > 278 ? text.substr(0, 277) + '...' : text) + '&url=' + encodeURIComponent(url);
    if (window.isMobile) {
     window.location = twitterUrl;
    } else {
     window.open(twitterUrl);
    }
   },
   shareOnWhatsapp(text) {
    let baseUrl = 'https://api.whatsapp.com/';
    if (window.isMobile) {
     baseUrl = 'whatsapp://';
    }
    const url = baseUrl + 'send?text=' + text;
    if (window.isMobile) {
     window.location = url;
    } else {
     window.open(url);
    }
   }
  }
 },
 copy: {
  methods: {
   copyPaste(text = null) {
    if (null !== text) {
     const $textarea = $('<textarea style="width: 1px; height: 1px">').val(text).appendTo(document.body);
     $textarea.select();
     try {
      document.execCommand('copy');
     } catch (error) {
      alert('There was an error copying the text.');
     }
     $textarea.remove();
     return false;
    }
   }
  }
 },
 debug: {
  methods: {
   initDump() {
    let refs = this.$refs;
    for (let name in this.$refs) {
     if (name.startsWith('sf-dump-')) {
      Sfdump(name);
     }
     delete refs[name];
    }
    this.$refs = refs;
   }
  }
 },
 product: {
  methods: {
   productIconByPlatform(product) {
    const platforms = Array.isArray(product.platforms) ? product.platforms : String(product.platforms || '').split(',');
    if (platforms.includes('12') || platforms.includes('XBOX Series X|S')) {
     return 'xbox-series-x-s';
    } else if (platforms.includes('11') || platforms.includes('XBOX One')) {
     return 'xbox-one';
    } else if ('Nintendo eShop' === product.type) {
     return 'switch';
    }
    return product.type.toLowerCase().replace(/\.| /g, '-');
   },
   getItemFormattedPrice(product) {
    let isItemIgGiftCard = product.type.toUpperCase() === 'INSTANT GAMING';
    if (isItemIgGiftCard && product.retail_currency === window.user.currency.label) {
     return this.$options.filters.currency_format(product.retail, 2, product.retail_currency);
    }
    return this.$options.filters.display_price(product.price, product.is_vat_exempt);
   },
   canDisplayReleaseDate(product, shouldOnlyDisplayIfPreorder = false) {
    if (product.avail_date === null || (shouldOnlyDisplayIfPreorder && !product.preorder)) {
     return false;
    }
    if (product.avail_date < 3000) {
     return new Date().getFullYear() >= product.avail_date;
    }
    const currentTimestamp = Date.now() / 1000;
    const releaseDate = new Date(product.avail_date * 1000);
    const releaseDateEndOfDayTimestamp = new Date(releaseDate.getFullYear(), releaseDate.getMonth(), releaseDate.getDate()).getTime() / 1000 + (86400 - 1);
    return currentTimestamp <= releaseDateEndOfDayTimestamp;
   },
   canDisplayEarlyAccessDate(product) {
    return product.early_access_date !== null && this.canDisplayReleaseDate(product);
   },
   hasActiveAdvancedAccess(product) {
    return !!(product.early_access_date && product.avail_date && product.avail_date >= this.getMidnightTimestamp('Europe/Paris'));
   }
  }
 },
 user: {
  methods: {
   getLoggedUser() {
    return window.user;
   }
  }
 },
 lazyLoadImage: {
  methods: {
   lazyLoadImage(el) {
    if (!el.loaded || el.loaded !== el.getAttribute('data-src')) {
     el.loaded = el.getAttribute('data-src');
     window.lazyLoadImage(el);
    }
    return true;
   }
  }
 },
 tracking: {
  methods: {
   trackEvent(eventCategory, eventAction, eventLabel) {
    if (window.dataLayer) {
     dataLayer.push({
      'event': 'GAEvent',
      'dlEventCategory': eventCategory,
      'dlEventAction': eventAction,
      'dlEventLabel': eventLabel
     });
    }
   }
  }
 },
 product_reviews: {
  methods: {
   htmlToText(htmlString) {
    if (typeof htmlString !== 'string') {
     return '';
    }
    try {
     const doc = new DOMParser().parseFromString(htmlString, 'text/html');
     return (doc.body.textContent || '');
    } catch (error) {
     return '';
    }
   },
   computeReviewDescription(value) {
    return value.replace(/[ \t]+/g, ' ').replace(/\n{2,}/g, "\n\n").trimStart();
   }
  }
 },
 component: {
  methods: {
   createComponent(templateNode, baseComponent, props = {}, vModelInputCallback = null) {
    const ComponentClass = Vue.extend(baseComponent);
    const component = new ComponentClass({
     parent: this,
     propsData: props
    });
    if (null !== vModelInputCallback) {
     component.$on('input', vModelInputCallback);
    }
    component.$mount();
    templateNode.replaceChildren(component.$el);
    return component;
   }
  }
 },
 throttle: {
  data() {
   return {
    throttles: {}
   }
  },
  methods: {
   throttle(callback, timeInMilliseconds, context = 'default') {
    if (context in this.throttles && this.throttles[context]) {
     clearTimeout(this.throttles[context]);
    }
    this.throttles[context] = setTimeout(() => {
     this.throttles[context] = null;
     callback();
    }, timeInMilliseconds);
   }
  }
 },
 viewport: {
  methods: {
   isInViewportVertically(element, container = null) {
    const rect = element.getBoundingClientRect();
    let top = 0;
    let bottom = (window.innerHeight || document.documentElement.clientHeight);
    if (container) {
     const containerRect = container.getBoundingClientRect();
     top = containerRect.y;
     bottom = top + containerRect.height;
    }
    return rect.top >= top && rect.bottom <= bottom;
   }
  }
 },
 cookies: {
  methods: {
   getCookie(name, defaultValue = false) {
    const cookies = document.cookie.split(';');
    for (let cookie of cookies) {
     const trimmedCookie = cookie.trim();
     const separatorIndex = trimmedCookie.indexOf('=');
     if (separatorIndex === -1) {
      continue;
     }
     const key = trimmedCookie.substring(0, separatorIndex);
     const value = trimmedCookie.substring(separatorIndex + 1);
     if (key === name) {
      return value;
     }
    }
    return defaultValue;
   },
   removeCookie(name) {
    document.cookie = sprintf('%s=; path=/; max-age=0', name);
   }
  }
 },
 time: {
  methods: {
   getDateISO(timezone) {
    return new Intl.DateTimeFormat('sv-SE', {
     timeZone: timezone
    }).format(new Date());
   },
   getMidnightTimestamp(timezone) {
    const dateStr = this.getDateISO(timezone);
    const midnightUTC = new Date(dateStr + 'T00:00:00Z');
    const tzHour = parseInt(new Intl.DateTimeFormat('en-US', {
     timeZone: timezone,
     hour: '2-digit',
     hour12: false
    }).format(midnightUTC));
    return Math.floor((midnightUTC.getTime() - tzHour * 3600000) / 1000);
   }
  }
 }
};
Vue.mixin(Mixins.lazyLoadImage);
Vue.component('ig-loader', {
 template: '<div class="loader-container">' + '<div class="icon-loading icon-s"></div>' + '</div>'
});
Vue.component('ig-alert', {
 delimiters: ['%%', '%%'],
 mixins: [Mixins.resettable],
 props: {
  timeout: {
   required: false,
   validator: Number,
   default: null
  }
 },
 data() {
  return {
   type: null,
   message: null,
   resetDataTimeout: null
  }
 },
 methods: {
  display(message, type = 'success') {
   if (false === ['success', 'warn', 'info', 'error'].includes(type)) {
    type = 'success';
   }
   const self = this;
   this.type = type;
   this.message = message;
   if (this.timeout && 'success' === type) {
    if (null !== this.resetDataTimeout) {
     clearTimeout(this.resetDataTimeout);
    }
    this.resetDataTimeout = setTimeout(function() {
     self.resetData();
    }, this.timeout);
   }
  }
 },
 template: '<transition name="v-transition-fade">' + '<div v-if="message" :class="[\'alert\', type]">' + '<i class="icon-pencil"></i><span>%% message %%</span>' + '</div>' + '</transition>'
});
Vue.component('select2', {
 props: {
  options: {
   type: Array,
   required: false,
   default: null
  },
  value: {},
  id: {
   type: String,
   required: false,
   default: null
  },
  searchable: {
   type: Boolean,
   required: false,
   default: false
  },
  isBoolean: {
   type: Boolean,
   required: false,
   default: false
  },
  placeholder: {
   type: String,
   required: false,
   default: null
  },
  isAllowEmptyValue: {
   type: Boolean,
   required: false,
   default: false
  },
  noResultsMessage: {
   type: String,
   required: false,
   default: null
  }
 },
 data() {
  return {
   select2: null
  }
 },
 mounted: function() {
  this.mount();
 },
 watch: {
  value: function(newValue, oldValue) {
   if (newValue == oldValue) {
    return false;
   }
   $(this.$el).val(this.normalize(newValue)).trigger('change');
   this.$emit('change', newValue);
  },
  options: function(options) {
   $(this.$el).empty().select2({
    data: options
   });
  }
 },
 destroyed: function() {
  this.destroy();
 },
 methods: {
  mount() {
   const vm = this;
   let data = {
    data: this.options,
    width: 'style',
    templateResult: function(data, container) {
     if (!data.id) {
      return data.text;
     }
     const $opt = $(data.element);
     const isPseudoDisabled = $opt.attr('data-disabled') === 'true';
     if (isPseudoDisabled) {
      $(container).addClass('is-pseudo-disabled');
     }
     return data.text;
    },
   };
   let lastUpdatedValue;
   if (!this.searchable) {
    data['minimumResultsForSearch'] = -1;
   }
   if (this.placeholder) {
    data['placeholder'] = this.placeholder;
   }
   if (this.noResultsMessage) {
    data['language'] = {
     noResults: () => this.noResultsMessage
    };
   }
   const $el = $(this.$el);
   const inputClass = ['input-m', 'input-s'].find(className => $el.hasClass(className));
   if (inputClass) {
    data.selectionCssClass = inputClass;
   }
   if ($el.hasClass('input-m')) {
    data['selectionCssClass'] = 'input-m';
   }
   this.select2 = $el.select2(data);
   this.select2.val(this.normalize(this.value)).trigger('change').on('change', function(nativeEvent, customEvent) {
    if (!vm.isAllowEmptyValue && '' === this.value) {
     return false;
    }
    if (this.value == lastUpdatedValue || ('undefined' !== typeof customEvent && 'isRevert' in customEvent && true === customEvent.isRevert)) {
     return true;
    }
    const value = vm.denormalize(this.value);
    if ('before-change' in vm.$listeners) {
     vm.$emit('before-change', {
      value: value,
      continue: function() {
       lastUpdatedValue = value;
       vm.$emit('input', value);
      },
      revert: function() {
       $el.val(vm.normalize(vm.value)).trigger('change', {
        isRevert: true
       });
      }
     });
    } else {
     lastUpdatedValue = value;
     vm.$emit('input', value);
    }
   }).maximizeSelect2Height({
    cushion: 40
   });
  },
  denormalize(value) {
   if (!this.isBoolean) {
    return value;
   }
   if ('true' === value) {
    return true;
   }
   return false;
  },
  normalize(value) {
   if (!this.isBoolean) {
    return value;
   }
   if (value) {
    return 'true';
   }
   return 'false';
  },
  destroy() {
   $(this.$el).off().select2('destroy');
  },
  redraw() {
   this.destroy();
   Vue.nextTick(() => {
    this.mount();
   });
  }
 },
 template: '<select' + ' :id="id"' + ' :class="[\'selectable2 manual\', { \'searchable\': searchable }]"' + '>' + '<slot></slot>' + '</select>',
});;
var GlobalMixins = {
 orderStatuses: {
  data: function() {
   return {
    ORDER_STATUSES: Object.freeze({
     PENDING_PAYMENT: 0,
     DELIVERED: 1,
     CANCELLED: 2,
     REFUNDED: 3,
     WAITING_STOCK: 4,
     REFUSED: 6,
     CHARGEBACK: 7,
     PENDING_VERIFICATION: 8,
     REPLACED: 9,
     PREORDER: 10,
     PENDING_REFUND: 12,
     SOFT_CHARGEBACK: 14,
     POTENTIAL_FRAUD: 15,
     CHARGEBACK_REFUND: 16,
     AUTHORIZED: 17,
     PAYMENT_CAPTURED: 18,
     AUTHORIZATION_VOIDED: 19,
     REFUND_REQUESTED: 20,
     REFUND_REVERSED: 21,
     REFUND_FAILED: 22,
     RECAPTURE_PENDING: 23
    })
   }
  }
 }
};
Vue.directive('safe-html', {
 bind: function(el, binding) {
  el.innerHTML = window.igSanitizeHtml(binding.value);
 },
 update: function(el, binding) {
  if (binding.value !== binding.oldValue) {
   el.innerHTML = window.igSanitizeHtml(binding.value);
  }
 }
});
window.igSanitizeHtml = function(input) {
 if (!input) {
  return '';
 }
 let str = String(input);
 str = str.replace(/<br\s*\/?>\n?/gi, '\n');
 let parts = str.split('\n');
 let div = document.createElement('div');
 let escaped = parts.map(function(part) {
  let leading = part.match(/^[ \t]*/)[0];
  let rest = part.slice(leading.length);
  div.textContent = new DOMParser().parseFromString(rest, 'text/html').body.textContent || '';
  return leading + div.innerHTML;
 });
 return escaped.join('<br>');
};
Vue.filter('nl2br', function(value) {
 return value.replace(/\n/g, "<br />");
});;
(function($) {
 const FANCYBOX_URL = '/tools/fancybox3/jquery.fancybox.min.js';
 let loading = null;
 let pending = [];

 function loadFancybox() {
  if (null === loading) {
   loading = window.loadScript(FANCYBOX_URL).then(function() {
    return 'function' === typeof $.fn.fancybox;
   }, function() {
    return false;
   });
  }
  return loading;
 }

 function getSource(items) {
  if (Array.isArray(items)) {
   return items.length > 0 ? getSource(items[0]) : null;
  }
  return items && 'object' === typeof items && 'src' in items ? items.src : items;
 }
 $.fancybox = {
  open: function(items, options, index) {
   const request = {
    items: items,
    options: options,
    index: index
   };
   const source = getSource(items);
   pending = pending.filter(function(other) {
    return getSource(other.items) !== source;
   });
   pending.push(request);
   return loadFancybox().then(function(isReady) {
    const position = pending.indexOf(request);
    if (!isReady || -1 === position) {
     return;
    }
    pending.splice(position, 1);
    return $.fancybox.open(request.items, request.options, request.index);
   });
  },
  close: function(all) {
   if (true === all) {
    pending = [];
   } else {
    pending.pop();
   }
   return false;
  }
 };
})(jQuery);;
defer(function() {
 const $document = $(document);
 if ($document.data('youtubeLazyBound')) {
  return;
 }
 $document.data('youtubeLazyBound', true);
 $document.on('click', '.youtube.lazy', function(e) {
  e.preventDefault();
  e.stopPropagation();
  const $container = $(this);
  const isListingEncapsulated = $container.closest('.listing-news').length > 0;
  let hasVideoBeenPreviouslyOpened = false;
  $('.youtube.playing').each(function() {
   const openContainer = this;
   if (openContainer === $container[0]) {
    return;
   }
   const openVideoId = $(openContainer).find('.youtube-close').data('youtube-id');
   if (openVideoId) {
    if (isListingEncapsulated) {
     closeYoutube(openContainer, openVideoId);
    } else {
     pauseYoutube(openContainer);
    }
    hasVideoBeenPreviouslyOpened = true;
   }
  });
  const videoId = $container.data('youtube-id');
  if (!videoId) {
   return;
  }
  const $iframe = $('<iframe>', {
   src: 'https://www.youtube-nocookie.com/embed/' + videoId + '?autoplay=1&enablejsapi=1',
   frameborder: 0,
   allowfullscreen: true,
   allow: 'accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture',
   loading: 'lazy'
  });
  const $iconClose = $('<div>', {
   class: 'youtube-close icon-close icon-xs',
   'data-youtube-id': videoId
  });
  $container.removeClass('lazy').addClass('playing').empty().append($iconClose).append($iframe);
  const $item = $container.closest('.item')
  if ($item) {
   $item.addClass('video-ready');
  }
  $('body').addClass('video-opened');
  if (isListingEncapsulated && hasVideoBeenPreviouslyOpened) {
   const videoPlayerElement = $container[0];
   const scrollTop = window.scrollY || document.documentElement.scrollTop;
   if (videoPlayerElement) {
    window.scrollTo({
     top: (videoPlayerElement.getBoundingClientRect().top + scrollTop) - 200,
     behavior: 'smooth'
    });
   }
  }
 });
 $document.on('click', '.youtube-close', function(e) {
  e.preventDefault();
  e.stopPropagation();
  const $closeBtn = $(this);
  const $container = $closeBtn.closest('.youtube.playing');
  if (!$container.length) {
   return;
  }
  const videoId = $closeBtn.data('youtube-id');
  if (!videoId) {
   return;
  }
  closeYoutube($container[0], videoId);
 });

 function closeYoutube(container, videoId) {
  const $container = $(container);
  const $button = $('<button>', {
   type: 'button',
   class: 'lazy-youtube-button'
  });
  const $img = $('<img>', {
   src: 'https://img.youtube.com/vi/' + videoId + '/maxresdefault.jpg',
   alt: 'Youtube video',
   loading: 'lazy'
  }).on('load', function() {
   if (this.naturalWidth <= 120) {
    $(this).off('load').attr('src', 'https://img.youtube.com/vi/' + videoId + '/hqdefault.jpg');
   }
  });
  const $play = $('<span>', {
   class: 'lazy-youtube-play'
  });
  $button.append($img, $play);
  $container.empty().removeClass('playing').addClass('lazy').append($button);
  const $item = $container.closest('.item');
  if ($item) {
   $item.removeClass('video-ready');
  }
  if (0 === $document.find('.youtube.playing').length) {
   $('body').removeClass('video-opened');
  }
 }

 function pauseYoutube(container) {
  const iframe = $(container).find('iframe')[0];
  if (!iframe || !iframe.contentWindow) {
   return;
  }
  iframe.contentWindow.postMessage(JSON.stringify({
   event: 'command',
   func: 'pauseVideo',
   args: []
  }), '*');
 }
});;
defer(function() {
 const widgets = document.querySelectorAll('.trustpilot-widget');
 if (0 === widgets.length) {
  return;
 }
 const observer = new IntersectionObserver(function(entries) {
  for (const entry of entries) {
   if (entry.isIntersecting && entry.boundingClientRect.height > 0) {
    observer.disconnect();
    window.loadScript('https://widget.trustpilot.com/bootstrap/v5/tp.widget.bootstrap.min.js').catch(function() {});
    return;
   }
  }
 }, {
  rootMargin: '400px'
 });
 for (const widget of widgets) {
  observer.observe(widget);
 }
});;
defer(function() {
 const $body = $('body');
 let timer = null;
 let videoId = 0;
 $body.on('mouseenter', 'a.video', playVideo);

 function playVideo() {
  if ($body.hasClass('no-autoplay')) {
   return false;
  }
  const $this = $(this);
  const $video = $this.find('video');
  if ($video.length === 0) {
   return;
  }
  const videoObject = $video.get(0);
  storeAndRemoveTitle($this);
  $this.off('mouseleave').on('mouseleave', () => {
   pauseVideo($this);
  });
  const doPlayVideo = ($this, videoObject) => {
   return videoObject.play()?.catch(() => {});
  };
  $video.data('video-id', videoId);
  if ($this.hasClass('played')) {
   doPlayVideo($this, videoObject);
   return;
  }
  timer = setTimeout(() => {
   if (!doPlayVideo($this, videoObject)) {
    $body.addClass('no-autoplay').off('mouseenter', 'a.video').off('mouseleave', 'a.video');
    return;
   }
   videoObject.oncanplay = function() {
    $this.addClass('is-playable played');
   };
  }, window.isMobile ? 0 : 200);
 }

 function pauseVideo($link) {
  const $video = $link.find('video');
  if (timer) {
   clearTimeout(timer);
   timer = null;
  }
  if ($video.length > 0) {
   $video.get(0).pause();
  }
  restoreTitleFromData($link);
 }
});;

function initPasswordValidation(inputSelector) {
 const $wrapper = $('<div style="position: relative">');
 const $indicator = $('<div class="password-strength-indicator"></div>');
 const $input = $(inputSelector);
 for (let i = 0; i < 3; i++) {
  $indicator.append('<div class="password-strength-indicator__bar"></div>');
 }
 $input.on('input', function() {
  const val = $(this).val();
  const hasLetters = /[a-zA-Z]/.test(val);
  const hasNumbers = /[0-9]/.test(val);
  const hasSpecial = /[^a-zA-Z0-9]/.test(val);
  if (val.length === 0) {
   $indicator.removeAttr('data-strength');
  } else if (val.length >= 12 && hasLetters && hasNumbers && hasSpecial) {
   $indicator.attr('data-strength', 'strong');
  } else if (val.length >= 8) {
   $indicator.attr('data-strength', 'medium');
  } else {
   $indicator.attr('data-strength', 'weak');
  }
 });
 $input.wrap($wrapper)
 $indicator.insertAfter($input);
}

function initUsidForms() {
 let usid = $('meta[name="ig-usid"]').attr('content');
 $('form[data-need-usid]').each(function() {
  $(this).append($('<input type="hidden" name="usid">').val(usid));
 });
}

function fetchDataLayer(callback) {
 if ($('meta[name=ig-usid]').length > 0) {
  if (callback) {
   callback();
  }
  return false;
 }
 let dataLayerUrl = '/' + $('html').attr('lang') + '/getDataLayer';
 if (document.referrer && document.referrer !== '') {
  dataLayerUrl += '?r_ref=' + encodeURIComponent(document.referrer);
 }
 if (document.location.search.indexOf('igr=') > -1) {
  const params = new URLSearchParams(document.location.search);
  let separator = '?';
  if (dataLayerUrl.indexOf('?') > -1) {
   separator = '&';
  }
  dataLayerUrl += separator + 'igr=' + params.get('igr');
 }
 $.get(dataLayerUrl, function(data) {
  $('<meta name="ig-usid">').attr('content', data.usid).appendTo('head');
  if (window.dataLayer) {
   dataLayer.push({
    'countryCode': data.countryCode
   });
  }
  if (window.user) {
   window.user.countryCode = data.countryCode;
  }
  document.dispatchEvent(new Event('getDataLayer'));
  initUsidForms();
  if (callback) {
   callback();
  }
 });
}
$(function() {
 const initialSearchQuery = window.location.search;
 if ($('meta[name=ig-usid]').length === 0 && (!$('body').hasClass('act-promo_page') || document.location.search.indexOf('igr=') > -1 || document.location.search.indexOf('utm_') > -1)) {
  fetchDataLayer();
 } else {
  initUsidForms();
 }

 function setUserRegionCookie(regionCode, reload) {
  $.cookie('user_region', regionCode, {
   path: '/',
   expires: 365
  });
  $('body').removeClass('has-country-banner');
  if (reload) {
   window.location.reload();
  } else {
   $('.cookie-region').hide();
  }
 }
 $('.validate-user-region').click(function() {
  let selectedRegion = $('#select-region-banner').val();
  setUserRegionCookie(selectedRegion, selectedRegion != $('input[name="geoipCountryCode"]').val());
 });
 $('.close-user-region').click(function() {
  setUserRegionCookie($('input[name="geoipCountryCode"]').val(), false);
 });
 $('.settings-user-region').change(function() {
  setUserRegionCookie($(this).val(), true);
 });
 $(document).on('click', 'body.search-home .language-button', function(event) {
  const $a = $(this);
  const currentSearchQuery = window.location.search;
  if (typeof window.isHandleAlternateLinkWithoutQuery !== 'undefined' && window.isHandleAlternateLinkWithoutQuery && $a.attr('href').length > 0) {
   return true;
  } else {
   event.preventDefault();
   window.location.replace(window.searchAlternateLinks[$a.data('lang')] + currentSearchQuery);
  }
 });
});

function hasActiveProductBadge(product, badgeName) {
 if (!Array.isArray(product.badges) || !product.badges.includes(badgeName)) {
  return false;
 }
 const period = product.badges_periods && product.badges_periods[badgeName];
 if (!period) {
  return true;
 }
 const now = Date.now() / 1000;
 return now >= period.from && now <= period.to;
}

function formatPreorderDate(availableDate) {
 let availDays = Math.ceil((availableDate - (Date.now() / 1000)) / 86400);
 if (availDays >= 30 || availDays <= -2) {
  return moment(availableDate * 1000).format('LL');
 } else if (availDays < 30 && availDays >= 2) {
  return window.globalLangs._MENU_PREORDER_PANEL_AVAILABLE_IN_X_DAYS_.replace('%d', availDays);
 } else if (availDays === 1) {
  return window.globalLangs._MENU_PREORDER_PANEL_AVAILABLE_TOMORROW_;
 } else if (availDays === -1) {
  return window.globalLangs._MENU_PREORDER_PANEL_AVAILABLE_YESTERDAY_;
 } else if (availDays === 0) {
  return window.globalLangs._MENU_PREORDER_PANEL_AVAILABLE_TODAY_;
 } else if (availableDate < 3000) {
  return availableDate;
 }
 return availableDate;
}
$.fn.isInViewport = function() {
 const $element = $(this);
 if (0 === $element.length) {
  return false;
 }
 const elementTop = $(this).offset().top,
  elementBottom = elementTop + $(this).outerHeight() - 100,
  viewportTop = $(window).scrollTop(),
  viewportBottom = viewportTop + $(window).height();
 return elementBottom > viewportTop && elementTop - 300 < viewportBottom;
};
$.extend($.easing, {
 def: 'easeOutQuint',
 easeOutQuint: function(x) {
  return 1 - Math.pow(1 - x, 5);
 }
});

function storeAndRemoveTitle($el) {
 const currentTitle = $el.attr('title');
 if (typeof currentTitle !== 'undefined') {
  $el.data('title', currentTitle);
  $el.removeAttr('title');
 }
}

function restoreTitleFromData($el) {
 const savedTitle = $el.data('title');
 if (typeof savedTitle !== 'undefined') {
  $el.attr('title', savedTitle);
  $el.removeData('title');
 }
}

function initSelect2($select2) {
 let data = {
  width: 'style'
 };
 const inputClass = ['input-m', 'input-s'].find(className => $select2.hasClass(className));
 if (!$select2.hasClass('searchable')) {
  data['minimumResultsForSearch'] = -1;
 }
 if (inputClass) {
  data.selectionCssClass = inputClass;
 }
 $select2.select2(data).maximizeSelect2Height({
  cushion: 40
 });
}
$(function() {
 $('.selectable2').ready(function() {
  $('.selectable2').each(function() {
   const $this = $(this);
   $this.on('select2:open', () => {
    document.querySelector('.select2-container--open .select2-search__field').focus();
   });
  });
 });
 $('.selectable2:not(.manual)').ready(function() {
  $('.selectable2:not(.manual)').each(function() {
   initSelect2($(this));
  });
 });
 $('body').on('click', 'a.mimic', function(e) {
  e.preventDefault();
 }).on('mousedown', 'a.mimic', function(e) {
  if (2 === e.which) {
   $(e.target).trigger('click');
   e.target.dispatchEvent(new Event('click'));
  }
  return false;
 });
 window.addEventListener('auxclick', function(e) {
  if (1 !== e.button) {
   return;
  }
  const applyEffect = (node, e) => {
   if (null === node) {
    return true;
   }
   if ('A' === node.nodeName) {
    if (node.classList.contains('mimic')) {
     node.click();
     e.preventDefault();
    }
    return true;
   }
   return false;
  }
  if (applyEffect(e.target, e)) {
   return;
  }
  let parent = e.target.parentNode;
  while (!parent || 'BODY' !== parent.nodeName) {
   if (applyEffect(parent, e)) {
    return;
   }
   parent = parent.parentNode;
  }
 });
 if (window.isUAG) {
  window.sendLog = function(message, context = {}, isCritical = false) {
   const callback = function() {
    Rollbar[isCritical ? 'error' : 'info']('UAG_DEBUG: ' + message, context);
   };
   if (typeof Rollbar === 'undefined') {
    $.getScript('/themes/igv2/js/rollbar.js').done(callback);
   } else {
    callback();
   }
  }
 }
});;
$('<div id="alert-popin">').appendTo('body');
window.igPopin = new Vue({
 el: '#alert-popin',
 delimiters: ['%%', '%%'],
 mixins: [Mixins.resettable],
 template: `<div id="alert-popin":class="popinClasses"><div v-if="iconName":class="'icon-' + iconName + ' icon-xxl'"></div><h2 class="title"v-if="title">%%title%%</h2><span class="content readable"v-html="message"></span><div data-fancybox-close class="button fancybox-button--close"v-if="withConfirmButton">OK</div></div>`,
 data() {
  return {
   iconName: null,
   title: null,
   message: null,
   popinClasses: 'popin',
   config: {
    originalTitle: document.title,
    notificationTitle: window.tabTitle ?? "New message!",
    interval: 800,
    isActive: false,
    intervalId: null
   },
   documentWasHidden: null,
   withConfirmButton: true,
   isOpen: false,
   queue: []
  };
 },
 methods: {
  showInfo(options) {
   this.show(Object.assign(options, {
    iconName: 'information'
   }));
  },
  showSuccess(options) {
   this.show(Object.assign(options, {
    iconName: 'success'
   }));
  },
  showWarning(options) {
   this.show(Object.assign(options, {
    iconName: 'warning'
   }));
  },
  showNotification(options) {
   this.show(Object.assign(options, {
    iconName: 'inbox'
   }));
  },
  show(options) {
   if (this.isOpen) {
    this.queue.push(options);
    return;
   }
   this.isOpen = true;
   this.iconName = options.iconName;
   this.title = options.title;
   this.withConfirmButton = options.withConfirmButton ?? true;
   if ('message' in options) {
    this.message = options.message;
   } else if ('id' in options) {
    this.message = $('#' + options.id).html();
   }
   if (options.iconName === 'inbox' && document.hidden) {
    this.startTitleAlternation();
   }
   $.fancybox.open({
    src: '#alert-popin',
    animationDuration: 0,
    touch: false,
    autoFocus: false,
    afterClose: () => {
     if ('onClose' in options) {
      options.onClose();
     }
     this.stopTitleAlternation();
     this.resetData(['iconName', 'title', 'message', 'withConfirmButton']);
     this.isOpen = false;
     window.dispatchEvent(new Event('igPopinClosed'));
     const nextOptions = this.queue.shift();
     if (nextOptions) {
      this.$nextTick(() => {
       this.show(nextOptions);
      });
     }
    },
    baseClass: 'fancybox-popin ' + (options.baseClass ?? ''),
   });
  },
  startTitleAlternation() {
   if (this.config.isActive) {
    return false;
   }
   this.config.isActive = true;
   this.config.intervalId = setInterval(() => {
    document.title = (document.title === this.config.originalTitle) ? this.config.notificationTitle : this.config.originalTitle;
   }, this.config.interval);
  },
  stopTitleAlternation() {
   clearInterval(this.config.intervalId);
   document.title = this.config.originalTitle;
   this.config.isActive = false;
  },
  handleVisibilityChange() {
   if (!document.hidden && this.documentWasHidden) {
    this.stopTitleAlternation();
   }
   this.documentWasHidden = document.hidden;
  }
 },
 mounted() {
  if (window.tabTitle) {
   document.addEventListener('visibilitychange', this.handleVisibilityChange);
   this.documentWasHidden = document.hidden;
  }
 }
});;
$('<div id="confirm-popin">').appendTo('body');
window.igConfirmPopin = new Vue({
 el: '#confirm-popin',
 delimiters: ['%%', '%%'],
 template: `<div
id="confirm-popin"
class="popin popin-closing-thread"><div v-if="iconName":class="'icon-' + iconName + ' icon-xxl'"></div><h2 class="title"v-if="title">%%title%%</h2><span class="content readable"v-html="message"></span><div class="actions"><div
data-fancybox-close
id="cancel-button"
class="button button-secondary fancybox-button--close"
v-on="onCancel ? {click: onCancel} : {}">%%cancelMessage%%</div><div
data-fancybox-close
id="confirm-button"
class="button fancybox-button--close"
v-on="onConfirm ? {click: onConfirm} : {}">OK</div></div></div>`,
 data() {
  return {
   iconName: null,
   title: null,
   message: null,
   cancelMessage: null,
   onConfirm: null,
   onCancel: null
  };
 },
 methods: {
  show(options) {
   this.iconName = options.iconName;
   this.title = options.title;
   this.cancelMessage = options.cancelMessage;
   this.onConfirm = options.onConfirm;
   this.onCancel = options.onCancel;
   if ('message' in options) {
    this.message = options.message;
   }
   $.fancybox.open({
    src: '#confirm-popin',
    animationDuration: 0,
    touch: false,
    autoFocus: false,
    afterClose: options.onClose,
    baseClass: 'fancybox-popin'
   });
  }
 }
});;
/*! Select2 4.1.0-rc.0 | https://github.com/select2/select2/blob/master/LICENSE.md */
! function(n) {
 "function" == typeof define && define.amd ? define(["jquery"], n) : "object" == typeof module && module.exports ? module.exports = function(e, t) {
  return void 0 === t && (t = "undefined" != typeof window ? require("jquery") : require("jquery")(e)), n(t), t
 } : n(jQuery)
}(function(t) {
 var e, n, s, p, r, o, h, f, g, m, y, v, i, a, _, s = (t && t.fn && t.fn.select2 && t.fn.select2.amd && (u = t.fn.select2.amd), u && u.requirejs || (u ? n = u : u = {}, g = {}, m = {}, y = {}, v = {}, i = Object.prototype.hasOwnProperty, a = [].slice, _ = /\.js$/, h = function(e, t) {
  var n, s, i = c(e),
   r = i[0],
   t = t[1];
  return e = i[1], r && (n = x(r = l(r, t))), r ? e = n && n.normalize ? n.normalize(e, (s = t, function(e) {
   return l(e, s)
  })) : l(e, t) : (r = (i = c(e = l(e, t)))[0], e = i[1], r && (n = x(r))), {
   f: r ? r + "!" + e : e,
   n: e,
   pr: r,
   p: n
  }
 }, f = {
  require: function(e) {
   return w(e)
  },
  exports: function(e) {
   var t = g[e];
   return void 0 !== t ? t : g[e] = {}
  },
  module: function(e) {
   return {
    id: e,
    uri: "",
    exports: g[e],
    config: (t = e, function() {
     return y && y.config && y.config[t] || {}
    })
   };
   var t
  }
 }, r = function(e, t, n, s) {
  var i, r, o, a, l, c = [],
   u = typeof n,
   d = A(s = s || e);
  if ("undefined" == u || "function" == u) {
   for (t = !t.length && n.length ? ["require", "exports", "module"] : t, a = 0; a < t.length; a += 1)
    if ("require" === (r = (o = h(t[a], d)).f)) c[a] = f.require(e);
    else if ("exports" === r) c[a] = f.exports(e), l = !0;
   else if ("module" === r) i = c[a] = f.module(e);
   else if (b(g, r) || b(m, r) || b(v, r)) c[a] = x(r);
   else {
    if (!o.p) throw new Error(e + " missing " + r);
    o.p.load(o.n, w(s, !0), function(t) {
     return function(e) {
      g[t] = e
     }
    }(r), {}), c[a] = g[r]
   }
   u = n ? n.apply(g[e], c) : void 0, e && (i && i.exports !== p && i.exports !== g[e] ? g[e] = i.exports : u === p && l || (g[e] = u))
  } else e && (g[e] = n)
 }, e = n = o = function(e, t, n, s, i) {
  if ("string" == typeof e) return f[e] ? f[e](t) : x(h(e, A(t)).f);
  if (!e.splice) {
   if ((y = e).deps && o(y.deps, y.callback), !t) return;
   t.splice ? (e = t, t = n, n = null) : e = p
  }
  return t = t || function() {}, "function" == typeof n && (n = s, s = i), s ? r(p, e, t, n) : setTimeout(function() {
   r(p, e, t, n)
  }, 4), o
 }, o.config = function(e) {
  return o(e)
 }, e._defined = g, (s = function(e, t, n) {
  if ("string" != typeof e) throw new Error("See almond README: incorrect module build, no module name");
  t.splice || (n = t, t = []), b(g, e) || b(m, e) || (m[e] = [e, t, n])
 }).amd = {
  jQuery: !0
 }, u.requirejs = e, u.require = n, u.define = s), u.define("almond", function() {}), u.define("jquery", [], function() {
  var e = t || $;
  return null == e && console && console.error && console.error("Select2: An instance of jQuery or a jQuery-compatible library was not found. Make sure that you are including jQuery before Select2 on your web page."), e
 }), u.define("select2/utils", ["jquery"], function(r) {
  var s = {};

  function c(e) {
   var t, n = e.prototype,
    s = [];
   for (t in n) "function" == typeof n[t] && "constructor" !== t && s.push(t);
   return s
  }
  s.Extend = function(e, t) {
   var n, s = {}.hasOwnProperty;

   function i() {
    this.constructor = e
   }
   for (n in t) s.call(t, n) && (e[n] = t[n]);
   return i.prototype = t.prototype, e.prototype = new i, e.__super__ = t.prototype, e
  }, s.Decorate = function(s, i) {
   var e = c(i),
    t = c(s);

   function r() {
    var e = Array.prototype.unshift,
     t = i.prototype.constructor.length,
     n = s.prototype.constructor;
    0 < t && (e.call(arguments, s.prototype.constructor), n = i.prototype.constructor), n.apply(this, arguments)
   }
   i.displayName = s.displayName, r.prototype = new function() {
    this.constructor = r
   };
   for (var n = 0; n < t.length; n++) {
    var o = t[n];
    r.prototype[o] = s.prototype[o]
   }
   for (var a = 0; a < e.length; a++) {
    var l = e[a];
    r.prototype[l] = function(e) {
     var t = function() {};
     e in r.prototype && (t = r.prototype[e]);
     var n = i.prototype[e];
     return function() {
      return Array.prototype.unshift.call(arguments, t), n.apply(this, arguments)
     }
    }(l)
   }
   return r
  };

  function e() {
   this.listeners = {}
  }
  e.prototype.on = function(e, t) {
   this.listeners = this.listeners || {}, e in this.listeners ? this.listeners[e].push(t) : this.listeners[e] = [t]
  }, e.prototype.trigger = function(e) {
   var t = Array.prototype.slice,
    n = t.call(arguments, 1);
   this.listeners = this.listeners || {}, null == n && (n = []), 0 === n.length && n.push({}), (n[0]._type = e) in this.listeners && this.invoke(this.listeners[e], t.call(arguments, 1)), "*" in this.listeners && this.invoke(this.listeners["*"], arguments)
  }, e.prototype.invoke = function(e, t) {
   for (var n = 0, s = e.length; n < s; n++) e[n].apply(this, t)
  }, s.Observable = e, s.generateChars = function(e) {
   for (var t = "", n = 0; n < e; n++) t += Math.floor(36 * Math.random()).toString(36);
   return t
  }, s.bind = function(e, t) {
   return function() {
    e.apply(t, arguments)
   }
  }, s._convertData = function(e) {
   for (var t in e) {
    var n = t.split("-"),
     s = e;
    if (1 !== n.length) {
     for (var i = 0; i < n.length; i++) {
      var r = n[i];
      (r = r.substring(0, 1).toLowerCase() + r.substring(1)) in s || (s[r] = {}), i == n.length - 1 && (s[r] = e[t]), s = s[r]
     }
     delete e[t]
    }
   }
   return e
  }, s.hasScroll = function(e, t) {
   var n = r(t),
    s = t.style.overflowX,
    i = t.style.overflowY;
   return (s !== i || "hidden" !== i && "visible" !== i) && ("scroll" === s || "scroll" === i || (n.innerHeight() < t.scrollHeight || n.innerWidth() < t.scrollWidth))
  }, s.escapeMarkup = function(e) {
   var t = {
    "\\": "&#92;",
    "&": "&amp;",
    "<": "&lt;",
    ">": "&gt;",
    '"': "&quot;",
    "'": "&#39;",
    "/": "&#47;"
   };
   return "string" != typeof e ? e : String(e).replace(/[&<>"'\/\\]/g, function(e) {
    return t[e]
   })
  }, s.__cache = {};
  var n = 0;
  return s.GetUniqueElementId = function(e) {
   var t = e.getAttribute("data-select2-id");
   return null != t || (t = e.id ? "select2-data-" + e.id : "select2-data-" + (++n).toString() + "-" + s.generateChars(4), e.setAttribute("data-select2-id", t)), t
  }, s.StoreData = function(e, t, n) {
   e = s.GetUniqueElementId(e);
   s.__cache[e] || (s.__cache[e] = {}), s.__cache[e][t] = n
  }, s.GetData = function(e, t) {
   var n = s.GetUniqueElementId(e);
   return t ? s.__cache[n] && null != s.__cache[n][t] ? s.__cache[n][t] : r(e).data(t) : s.__cache[n]
  }, s.RemoveData = function(e) {
   var t = s.GetUniqueElementId(e);
   null != s.__cache[t] && delete s.__cache[t], e.removeAttribute("data-select2-id")
  }, s.copyNonInternalCssClasses = function(e, t) {
   var n = (n = e.getAttribute("class").trim().split(/\s+/)).filter(function(e) {
     return 0 === e.indexOf("select2-")
    }),
    t = (t = t.getAttribute("class").trim().split(/\s+/)).filter(function(e) {
     return 0 !== e.indexOf("select2-")
    }),
    t = n.concat(t);
   e.setAttribute("class", t.join(" "))
  }, s
 }), u.define("select2/results", ["jquery", "./utils"], function(d, p) {
  function s(e, t, n) {
   this.$element = e, this.data = n, this.options = t, s.__super__.constructor.call(this)
  }
  return p.Extend(s, p.Observable), s.prototype.render = function() {
   var e = d('<ul class="select2-results__options" role="listbox"></ul>');
   return this.options.get("multiple") && e.attr("aria-multiselectable", "true"), this.$results = e
  }, s.prototype.clear = function() {
   this.$results.empty()
  }, s.prototype.displayMessage = function(e) {
   var t = this.options.get("escapeMarkup");
   this.clear(), this.hideLoading();
   var n = d('<li role="alert" aria-live="assertive" class="select2-results__option"></li>'),
    s = this.options.get("translations").get(e.message);
   n.append(t(s(e.args))), n[0].className += " select2-results__message", this.$results.append(n)
  }, s.prototype.hideMessages = function() {
   this.$results.find(".select2-results__message").remove()
  }, s.prototype.append = function(e) {
   this.hideLoading();
   var t = [];
   if (null != e.results && 0 !== e.results.length) {
    e.results = this.sort(e.results);
    for (var n = 0; n < e.results.length; n++) {
     var s = e.results[n],
      s = this.option(s);
     t.push(s)
    }
    this.$results.append(t)
   } else 0 === this.$results.children().length && this.trigger("results:message", {
    message: "noResults"
   })
  }, s.prototype.position = function(e, t) {
   t.find(".select2-results").append(e)
  }, s.prototype.sort = function(e) {
   return this.options.get("sorter")(e)
  }, s.prototype.highlightFirstItem = function() {
   var e = this.$results.find(".select2-results__option--selectable"),
    t = e.filter(".select2-results__option--selected");
   (0 < t.length ? t : e).first().trigger("mouseenter"), this.ensureHighlightVisible()
  }, s.prototype.setClasses = function() {
   var t = this;
   this.data.current(function(e) {
    var s = e.map(function(e) {
     return e.id.toString()
    });
    t.$results.find(".select2-results__option--selectable").each(function() {
     var e = d(this),
      t = p.GetData(this, "data"),
      n = "" + t.id;
     null != t.element && t.element.selected || null == t.element && -1 < s.indexOf(n) ? (this.classList.add("select2-results__option--selected"), e.attr("aria-selected", "true")) : (this.classList.remove("select2-results__option--selected"), e.attr("aria-selected", "false"))
    })
   })
  }, s.prototype.showLoading = function(e) {
   this.hideLoading();
   e = {
    disabled: !0,
    loading: !0,
    text: this.options.get("translations").get("searching")(e)
   }, e = this.option(e);
   e.className += " loading-results", this.$results.prepend(e)
  }, s.prototype.hideLoading = function() {
   this.$results.find(".loading-results").remove()
  }, s.prototype.option = function(e) {
   var t = document.createElement("li");
   t.classList.add("select2-results__option"), t.classList.add("select2-results__option--selectable");
   var n, s = {
     role: "option"
    },
    i = window.Element.prototype.matches || window.Element.prototype.msMatchesSelector || window.Element.prototype.webkitMatchesSelector;
   for (n in (null != e.element && i.call(e.element, ":disabled") || null == e.element && e.disabled) && (s["aria-disabled"] = "true", t.classList.remove("select2-results__option--selectable"), t.classList.add("select2-results__option--disabled")), null == e.id && t.classList.remove("select2-results__option--selectable"), null != e._resultId && (t.id = e._resultId), e.title && (t.title = e.title), e.children && (s.role = "group", s["aria-label"] = e.text, t.classList.remove("select2-results__option--selectable"), t.classList.add("select2-results__option--group")), s) {
    var r = s[n];
    t.setAttribute(n, r)
   }
   if (e.children) {
    var o = d(t),
     a = document.createElement("strong");
    a.className = "select2-results__group", this.template(e, a);
    for (var l = [], c = 0; c < e.children.length; c++) {
     var u = e.children[c],
      u = this.option(u);
     l.push(u)
    }
    i = d("<ul></ul>", {
     class: "select2-results__options select2-results__options--nested",
     role: "none"
    });
    i.append(l), o.append(a), o.append(i)
   } else this.template(e, t);
   return p.StoreData(t, "data", e), t
  }, s.prototype.bind = function(t, e) {
   var i = this,
    n = t.id + "-results";
   this.$results.attr("id", n), t.on("results:all", function(e) {
    i.clear(), i.append(e.data), t.isOpen() && (i.setClasses(), i.highlightFirstItem())
   }), t.on("results:append", function(e) {
    i.append(e.data), t.isOpen() && i.setClasses()
   }), t.on("query", function(e) {
    i.hideMessages(), i.showLoading(e)
   }), t.on("select", function() {
    t.isOpen() && (i.setClasses(), i.options.get("scrollAfterSelect") && i.highlightFirstItem())
   }), t.on("unselect", function() {
    t.isOpen() && (i.setClasses(), i.options.get("scrollAfterSelect") && i.highlightFirstItem())
   }), t.on("open", function() {
    i.$results.attr("aria-expanded", "true"), i.$results.attr("aria-hidden", "false"), i.setClasses(), i.ensureHighlightVisible()
   }), t.on("close", function() {
    i.$results.attr("aria-expanded", "false"), i.$results.attr("aria-hidden", "true"), i.$results.removeAttr("aria-activedescendant")
   }), t.on("results:toggle", function() {
    var e = i.getHighlightedResults();
    0 !== e.length && e.trigger("mouseup")
   }), t.on("results:select", function() {
    var e, t = i.getHighlightedResults();
    0 !== t.length && (e = p.GetData(t[0], "data"), t.hasClass("select2-results__option--selected") ? i.trigger("close", {}) : i.trigger("select", {
     data: e
    }))
   }), t.on("results:previous", function() {
    var e, t = i.getHighlightedResults(),
     n = i.$results.find(".select2-results__option--selectable"),
     s = n.index(t);
    s <= 0 || (e = s - 1, 0 === t.length && (e = 0), (s = n.eq(e)).trigger("mouseenter"), t = i.$results.offset().top, n = s.offset().top, s = i.$results.scrollTop() + (n - t), 0 === e ? i.$results.scrollTop(0) : n - t < 0 && i.$results.scrollTop(s))
   }), t.on("results:next", function() {
    var e, t = i.getHighlightedResults(),
     n = i.$results.find(".select2-results__option--selectable"),
     s = n.index(t) + 1;
    s >= n.length || ((e = n.eq(s)).trigger("mouseenter"), t = i.$results.offset().top + i.$results.outerHeight(!1), n = e.offset().top + e.outerHeight(!1), e = i.$results.scrollTop() + n - t, 0 === s ? i.$results.scrollTop(0) : t < n && i.$results.scrollTop(e))
   }), t.on("results:focus", function(e) {
    e.element[0].classList.add("select2-results__option--highlighted"), e.element[0].setAttribute("aria-selected", "true")
   }), t.on("results:message", function(e) {
    i.displayMessage(e)
   }), d.fn.mousewheel && this.$results.on("mousewheel", function(e) {
    var t = i.$results.scrollTop(),
     n = i.$results.get(0).scrollHeight - t + e.deltaY,
     t = 0 < e.deltaY && t - e.deltaY <= 0,
     n = e.deltaY < 0 && n <= i.$results.height();
    t ? (i.$results.scrollTop(0), e.preventDefault(), e.stopPropagation()) : n && (i.$results.scrollTop(i.$results.get(0).scrollHeight - i.$results.height()), e.preventDefault(), e.stopPropagation())
   }), this.$results.on("mouseup", ".select2-results__option--selectable", function(e) {
    var t = d(this),
     n = p.GetData(this, "data");
    t.hasClass("select2-results__option--selected") ? i.options.get("multiple") ? i.trigger("unselect", {
     originalEvent: e,
     data: n
    }) : i.trigger("close", {}) : i.trigger("select", {
     originalEvent: e,
     data: n
    })
   }), this.$results.on("mouseenter", ".select2-results__option--selectable", function(e) {
    var t = p.GetData(this, "data");
    i.getHighlightedResults().removeClass("select2-results__option--highlighted").attr("aria-selected", "false"), i.trigger("results:focus", {
     data: t,
     element: d(this)
    })
   })
  }, s.prototype.getHighlightedResults = function() {
   return this.$results.find(".select2-results__option--highlighted")
  }, s.prototype.destroy = function() {
   this.$results.remove()
  }, s.prototype.ensureHighlightVisible = function() {
   var e, t, n, s, i = this.getHighlightedResults();
   0 !== i.length && (e = this.$results.find(".select2-results__option--selectable").index(i), s = this.$results.offset().top, t = i.offset().top, n = this.$results.scrollTop() + (t - s), s = t - s, n -= 2 * i.outerHeight(!1), e <= 2 ? this.$results.scrollTop(0) : (s > this.$results.outerHeight() || s < 0) && this.$results.scrollTop(n))
  }, s.prototype.template = function(e, t) {
   var n = this.options.get("templateResult"),
    s = this.options.get("escapeMarkup"),
    e = n(e, t);
   null == e ? t.style.display = "none" : "string" == typeof e ? t.innerHTML = s(e) : d(t).append(e)
  }, s
 }), u.define("select2/keys", [], function() {
  return {
   BACKSPACE: 8,
   TAB: 9,
   ENTER: 13,
   SHIFT: 16,
   CTRL: 17,
   ALT: 18,
   ESC: 27,
   SPACE: 32,
   PAGE_UP: 33,
   PAGE_DOWN: 34,
   END: 35,
   HOME: 36,
   LEFT: 37,
   UP: 38,
   RIGHT: 39,
   DOWN: 40,
   DELETE: 46
  }
 }), u.define("select2/selection/base", ["jquery", "../utils", "../keys"], function(n, s, i) {
  function r(e, t) {
   this.$element = e, this.options = t, r.__super__.constructor.call(this)
  }
  return s.Extend(r, s.Observable), r.prototype.render = function() {
   var e = n('<span class="select2-selection" role="combobox"  aria-haspopup="true" aria-expanded="false"></span>');
   return this._tabindex = 0, null != s.GetData(this.$element[0], "old-tabindex") ? this._tabindex = s.GetData(this.$element[0], "old-tabindex") : null != this.$element.attr("tabindex") && (this._tabindex = this.$element.attr("tabindex")), e.attr("title", this.$element.attr("title")), e.attr("tabindex", this._tabindex), e.attr("aria-disabled", "false"), this.$selection = e
  }, r.prototype.bind = function(e, t) {
   var n = this,
    s = e.id + "-results";
   this.container = e, this.$selection.on("focus", function(e) {
    n.trigger("focus", e)
   }), this.$selection.on("blur", function(e) {
    n._handleBlur(e)
   }), this.$selection.on("keydown", function(e) {
    n.trigger("keypress", e), e.which === i.SPACE && e.preventDefault()
   }), e.on("results:focus", function(e) {
    n.$selection.attr("aria-activedescendant", e.data._resultId)
   }), e.on("selection:update", function(e) {
    n.update(e.data)
   }), e.on("open", function() {
    n.$selection.attr("aria-expanded", "true"), n.$selection.attr("aria-owns", s), n._attachCloseHandler(e)
   }), e.on("close", function() {
    n.$selection.attr("aria-expanded", "false"), n.$selection.removeAttr("aria-activedescendant"), n.$selection.removeAttr("aria-owns"), n.$selection.trigger("focus"), n._detachCloseHandler(e)
   }), e.on("enable", function() {
    n.$selection.attr("tabindex", n._tabindex), n.$selection.attr("aria-disabled", "false")
   }), e.on("disable", function() {
    n.$selection.attr("tabindex", "-1"), n.$selection.attr("aria-disabled", "true")
   })
  }, r.prototype._handleBlur = function(e) {
   var t = this;
   window.setTimeout(function() {
    document.activeElement == t.$selection[0] || n.contains(t.$selection[0], document.activeElement) || t.trigger("blur", e)
   }, 1)
  }, r.prototype._attachCloseHandler = function(e) {
   n(document.body).on("mousedown.select2." + e.id, function(e) {
    var t = n(e.target).closest(".select2");
    n(".select2.select2-container--open").each(function() {
     this != t[0] && s.GetData(this, "element").select2("close")
    })
   })
  }, r.prototype._detachCloseHandler = function(e) {
   n(document.body).off("mousedown.select2." + e.id)
  }, r.prototype.position = function(e, t) {
   t.find(".selection").append(e)
  }, r.prototype.destroy = function() {
   this._detachCloseHandler(this.container)
  }, r.prototype.update = function(e) {
   throw new Error("The `update` method must be defined in child classes.")
  }, r.prototype.isEnabled = function() {
   return !this.isDisabled()
  }, r.prototype.isDisabled = function() {
   return this.options.get("disabled")
  }, r
 }), u.define("select2/selection/single", ["jquery", "./base", "../utils", "../keys"], function(e, t, n, s) {
  function i() {
   i.__super__.constructor.apply(this, arguments)
  }
  return n.Extend(i, t), i.prototype.render = function() {
   var e = i.__super__.render.call(this);
   return e[0].classList.add("select2-selection--single"), e.html('<span class="select2-selection__rendered"></span><span class="select2-selection__arrow" role="presentation"><b role="presentation"></b></span>'), e
  }, i.prototype.bind = function(t, e) {
   var n = this;
   i.__super__.bind.apply(this, arguments);
   var s = t.id + "-container";
   this.$selection.find(".select2-selection__rendered").attr("id", s).attr("role", "textbox").attr("aria-readonly", "true"), this.$selection.attr("aria-labelledby", s), this.$selection.attr("aria-controls", s), this.$selection.on("mousedown", function(e) {
    1 === e.which && n.trigger("toggle", {
     originalEvent: e
    })
   }), this.$selection.on("focus", function(e) {}), this.$selection.on("blur", function(e) {}), t.on("focus", function(e) {
    t.isOpen() || n.$selection.trigger("focus")
   })
  }, i.prototype.clear = function() {
   var e = this.$selection.find(".select2-selection__rendered");
   e.empty(), e.removeAttr("title")
  }, i.prototype.display = function(e, t) {
   var n = this.options.get("templateSelection");
   return this.options.get("escapeMarkup")(n(e, t))
  }, i.prototype.selectionContainer = function() {
   return e("<span></span>")
  }, i.prototype.update = function(e) {
   var t, n;
   0 !== e.length ? (n = e[0], t = this.$selection.find(".select2-selection__rendered"), e = this.display(n, t), t.empty().append(e), (n = n.title || n.text) ? t.attr("title", n) : t.removeAttr("title")) : this.clear()
  }, i
 }), u.define("select2/selection/multiple", ["jquery", "./base", "../utils"], function(i, e, c) {
  function r(e, t) {
   r.__super__.constructor.apply(this, arguments)
  }
  return c.Extend(r, e), r.prototype.render = function() {
   var e = r.__super__.render.call(this);
   return e[0].classList.add("select2-selection--multiple"), e.html('<ul class="select2-selection__rendered"></ul>'), e
  }, r.prototype.bind = function(e, t) {
   var n = this;
   r.__super__.bind.apply(this, arguments);
   var s = e.id + "-container";
   this.$selection.find(".select2-selection__rendered").attr("id", s), this.$selection.on("click", function(e) {
    n.trigger("toggle", {
     originalEvent: e
    })
   }), this.$selection.on("click", ".select2-selection__choice__remove", function(e) {
    var t;
    n.isDisabled() || (t = i(this).parent(), t = c.GetData(t[0], "data"), n.trigger("unselect", {
     originalEvent: e,
     data: t
    }))
   }), this.$selection.on("keydown", ".select2-selection__choice__remove", function(e) {
    n.isDisabled() || e.stopPropagation()
   })
  }, r.prototype.clear = function() {
   var e = this.$selection.find(".select2-selection__rendered");
   e.empty(), e.removeAttr("title")
  }, r.prototype.display = function(e, t) {
   var n = this.options.get("templateSelection");
   return this.options.get("escapeMarkup")(n(e, t))
  }, r.prototype.selectionContainer = function() {
   return i('<li class="select2-selection__choice"><button type="button" class="select2-selection__choice__remove" tabindex="-1"><span aria-hidden="true">&times;</span></button><span class="select2-selection__choice__display"></span></li>')
  }, r.prototype.update = function(e) {
   if (this.clear(), 0 !== e.length) {
    for (var t = [], n = this.$selection.find(".select2-selection__rendered").attr("id") + "-choice-", s = 0; s < e.length; s++) {
     var i = e[s],
      r = this.selectionContainer(),
      o = this.display(i, r),
      a = n + c.generateChars(4) + "-";
     i.id ? a += i.id : a += c.generateChars(4), r.find(".select2-selection__choice__display").append(o).attr("id", a);
     var l = i.title || i.text;
     l && r.attr("title", l);
     o = this.options.get("translations").get("removeItem"), l = r.find(".select2-selection__choice__remove");
     l.attr("title", o()), l.attr("aria-label", o()), l.attr("aria-describedby", a), c.StoreData(r[0], "data", i), t.push(r)
    }
    this.$selection.find(".select2-selection__rendered").append(t)
   }
  }, r
 }), u.define("select2/selection/placeholder", [], function() {
  function e(e, t, n) {
   this.placeholder = this.normalizePlaceholder(n.get("placeholder")), e.call(this, t, n)
  }
  return e.prototype.normalizePlaceholder = function(e, t) {
   return "string" == typeof t && (t = {
    id: "",
    text: t
   }), t
  }, e.prototype.createPlaceholder = function(e, t) {
   var n = this.selectionContainer();
   n.html(this.display(t)), n[0].classList.add("select2-selection__placeholder"), n[0].classList.remove("select2-selection__choice");
   t = t.title || t.text || n.text();
   return this.$selection.find(".select2-selection__rendered").attr("title", t), n
  }, e.prototype.update = function(e, t) {
   var n = 1 == t.length && t[0].id != this.placeholder.id;
   if (1 < t.length || n) return e.call(this, t);
   this.clear();
   t = this.createPlaceholder(this.placeholder);
   this.$selection.find(".select2-selection__rendered").append(t)
  }, e
 }), u.define("select2/selection/allowClear", ["jquery", "../keys", "../utils"], function(i, s, a) {
  function e() {}
  return e.prototype.bind = function(e, t, n) {
   var s = this;
   e.call(this, t, n), null == this.placeholder && this.options.get("debug") && window.console && console.error && console.error("Select2: The `allowClear` option should be used in combination with the `placeholder` option."), this.$selection.on("mousedown", ".select2-selection__clear", function(e) {
    s._handleClear(e)
   }), t.on("keypress", function(e) {
    s._handleKeyboardClear(e, t)
   })
  }, e.prototype._handleClear = function(e, t) {
   if (!this.isDisabled()) {
    var n = this.$selection.find(".select2-selection__clear");
    if (0 !== n.length) {
     t.stopPropagation();
     var s = a.GetData(n[0], "data"),
      i = this.$element.val();
     this.$element.val(this.placeholder.id);
     var r = {
      data: s
     };
     if (this.trigger("clear", r), r.prevented) this.$element.val(i);
     else {
      for (var o = 0; o < s.length; o++)
       if (r = {
         data: s[o]
        }, this.trigger("unselect", r), r.prevented) return void this.$element.val(i);
      this.$element.trigger("input").trigger("change"), this.trigger("toggle", {})
     }
    }
   }
  }, e.prototype._handleKeyboardClear = function(e, t, n) {
   n.isOpen() || t.which != s.DELETE && t.which != s.BACKSPACE || this._handleClear(t)
  }, e.prototype.update = function(e, t) {
   var n, s;
   e.call(this, t), this.$selection.find(".select2-selection__clear").remove(), this.$selection[0].classList.remove("select2-selection--clearable"), 0 < this.$selection.find(".select2-selection__placeholder").length || 0 === t.length || (n = this.$selection.find(".select2-selection__rendered").attr("id"), s = this.options.get("translations").get("removeAllItems"), (e = i('<button type="button" class="select2-selection__clear" tabindex="-1"><span aria-hidden="true">&times;</span></button>')).attr("title", s()), e.attr("aria-label", s()), e.attr("aria-describedby", n), a.StoreData(e[0], "data", t), this.$selection.prepend(e), this.$selection[0].classList.add("select2-selection--clearable"))
  }, e
 }), u.define("select2/selection/search", ["jquery", "../utils", "../keys"], function(s, a, l) {
  function e(e, t, n) {
   e.call(this, t, n)
  }
  return e.prototype.render = function(e) {
   var t = this.options.get("translations").get("search"),
    n = s('<span class="select2-search select2-search--inline"><textarea class="select2-search__field" type="search" tabindex="-1" autocorrect="off" autocapitalize="none" spellcheck="false" role="searchbox" aria-autocomplete="list" ></textarea></span>');
   this.$searchContainer = n, this.$search = n.find("textarea"), this.$search.prop("autocomplete", this.options.get("autocomplete")), this.$search.attr("aria-label", t());
   e = e.call(this);
   return this._transferTabIndex(), e.append(this.$searchContainer), e
  }, e.prototype.bind = function(e, t, n) {
   var s = this,
    i = t.id + "-results",
    r = t.id + "-container";
   e.call(this, t, n), s.$search.attr("aria-describedby", r), t.on("open", function() {
    s.$search.attr("aria-controls", i), s.$search.trigger("focus")
   }), t.on("close", function() {
    s.$search.val(""), s.resizeSearch(), s.$search.removeAttr("aria-controls"), s.$search.removeAttr("aria-activedescendant"), s.$search.trigger("focus")
   }), t.on("enable", function() {
    s.$search.prop("disabled", !1), s._transferTabIndex()
   }), t.on("disable", function() {
    s.$search.prop("disabled", !0)
   }), t.on("focus", function(e) {
    s.$search.trigger("focus")
   }), t.on("results:focus", function(e) {
    e.data._resultId ? s.$search.attr("aria-activedescendant", e.data._resultId) : s.$search.removeAttr("aria-activedescendant")
   }), this.$selection.on("focusin", ".select2-search--inline", function(e) {
    s.trigger("focus", e)
   }), this.$selection.on("focusout", ".select2-search--inline", function(e) {
    s._handleBlur(e)
   }), this.$selection.on("keydown", ".select2-search--inline", function(e) {
    var t;
    e.stopPropagation(), s.trigger("keypress", e), s._keyUpPrevented = e.isDefaultPrevented(), e.which !== l.BACKSPACE || "" !== s.$search.val() || 0 < (t = s.$selection.find(".select2-selection__choice").last()).length && (t = a.GetData(t[0], "data"), s.searchRemoveChoice(t), e.preventDefault())
   }), this.$selection.on("click", ".select2-search--inline", function(e) {
    s.$search.val() && e.stopPropagation()
   });
   var t = document.documentMode,
    o = t && t <= 11;
   this.$selection.on("input.searchcheck", ".select2-search--inline", function(e) {
    o ? s.$selection.off("input.search input.searchcheck") : s.$selection.off("keyup.search")
   }), this.$selection.on("keyup.search input.search", ".select2-search--inline", function(e) {
    var t;
    o && "input" === e.type ? s.$selection.off("input.search input.searchcheck") : (t = e.which) != l.SHIFT && t != l.CTRL && t != l.ALT && t != l.TAB && s.handleSearch(e)
   })
  }, e.prototype._transferTabIndex = function(e) {
   this.$search.attr("tabindex", this.$selection.attr("tabindex")), this.$selection.attr("tabindex", "-1")
  }, e.prototype.createPlaceholder = function(e, t) {
   this.$search.attr("placeholder", t.text)
  }, e.prototype.update = function(e, t) {
   var n = this.$search[0] == document.activeElement;
   this.$search.attr("placeholder", ""), e.call(this, t), this.resizeSearch(), n && this.$search.trigger("focus")
  }, e.prototype.handleSearch = function() {
   var e;
   this.resizeSearch(), this._keyUpPrevented || (e = this.$search.val(), this.trigger("query", {
    term: e
   })), this._keyUpPrevented = !1
  }, e.prototype.searchRemoveChoice = function(e, t) {
   this.trigger("unselect", {
    data: t
   }), this.$search.val(t.text), this.handleSearch()
  }, e.prototype.resizeSearch = function() {
   this.$search.css("width", "25px");
   var e = "100%";
   "" === this.$search.attr("placeholder") && (e = .75 * (this.$search.val().length + 1) + "em"), this.$search.css("width", e)
  }, e
 }), u.define("select2/selection/selectionCss", ["../utils"], function(n) {
  function e() {}
  return e.prototype.render = function(e) {
   var t = e.call(this),
    e = this.options.get("selectionCssClass") || "";
   return -1 !== e.indexOf(":all:") && (e = e.replace(":all:", ""), n.copyNonInternalCssClasses(t[0], this.$element[0])), t.addClass(e), t
  }, e
 }), u.define("select2/selection/eventRelay", ["jquery"], function(o) {
  function e() {}
  return e.prototype.bind = function(e, t, n) {
   var s = this,
    i = ["open", "opening", "close", "closing", "select", "selecting", "unselect", "unselecting", "clear", "clearing"],
    r = ["opening", "closing", "selecting", "unselecting", "clearing"];
   e.call(this, t, n), t.on("*", function(e, t) {
    var n; - 1 !== i.indexOf(e) && (t = t || {}, n = o.Event("select2:" + e, {
     params: t
    }), s.$element.trigger(n), -1 !== r.indexOf(e) && (t.prevented = n.isDefaultPrevented()))
   })
  }, e
 }), u.define("select2/translation", ["jquery", "require"], function(t, n) {
  function s(e) {
   this.dict = e || {}
  }
  return s.prototype.all = function() {
   return this.dict
  }, s.prototype.get = function(e) {
   return this.dict[e]
  }, s.prototype.extend = function(e) {
   this.dict = t.extend({}, e.all(), this.dict)
  }, s._cache = {}, s.loadPath = function(e) {
   var t;
   return e in s._cache || (t = n(e), s._cache[e] = t), new s(s._cache[e])
  }, s
 }), u.define("select2/diacritics", [], function() {
  return {
   "Ⓐ": "A",
   "Ａ": "A",
   "À": "A",
   "Á": "A",
   "Â": "A",
   "Ầ": "A",
   "Ấ": "A",
   "Ẫ": "A",
   "Ẩ": "A",
   "Ã": "A",
   "Ā": "A",
   "Ă": "A",
   "Ằ": "A",
   "Ắ": "A",
   "Ẵ": "A",
   "Ẳ": "A",
   "Ȧ": "A",
   "Ǡ": "A",
   "Ä": "A",
   "Ǟ": "A",
   "Ả": "A",
   "Å": "A",
   "Ǻ": "A",
   "Ǎ": "A",
   "Ȁ": "A",
   "Ȃ": "A",
   "Ạ": "A",
   "Ậ": "A",
   "Ặ": "A",
   "Ḁ": "A",
   "Ą": "A",
   "Ⱥ": "A",
   "Ɐ": "A",
   "Ꜳ": "AA",
   "Æ": "AE",
   "Ǽ": "AE",
   "Ǣ": "AE",
   "Ꜵ": "AO",
   "Ꜷ": "AU",
   "Ꜹ": "AV",
   "Ꜻ": "AV",
   "Ꜽ": "AY",
   "Ⓑ": "B",
   "Ｂ": "B",
   "Ḃ": "B",
   "Ḅ": "B",
   "Ḇ": "B",
   "Ƀ": "B",
   "Ƃ": "B",
   "Ɓ": "B",
   "Ⓒ": "C",
   "Ｃ": "C",
   "Ć": "C",
   "Ĉ": "C",
   "Ċ": "C",
   "Č": "C",
   "Ç": "C",
   "Ḉ": "C",
   "Ƈ": "C",
   "Ȼ": "C",
   "Ꜿ": "C",
   "Ⓓ": "D",
   "Ｄ": "D",
   "Ḋ": "D",
   "Ď": "D",
   "Ḍ": "D",
   "Ḑ": "D",
   "Ḓ": "D",
   "Ḏ": "D",
   "Đ": "D",
   "Ƌ": "D",
   "Ɗ": "D",
   "Ɖ": "D",
   "Ꝺ": "D",
   "Ǳ": "DZ",
   "Ǆ": "DZ",
   "ǲ": "Dz",
   "ǅ": "Dz",
   "Ⓔ": "E",
   "Ｅ": "E",
   "È": "E",
   "É": "E",
   "Ê": "E",
   "Ề": "E",
   "Ế": "E",
   "Ễ": "E",
   "Ể": "E",
   "Ẽ": "E",
   "Ē": "E",
   "Ḕ": "E",
   "Ḗ": "E",
   "Ĕ": "E",
   "Ė": "E",
   "Ë": "E",
   "Ẻ": "E",
   "Ě": "E",
   "Ȅ": "E",
   "Ȇ": "E",
   "Ẹ": "E",
   "Ệ": "E",
   "Ȩ": "E",
   "Ḝ": "E",
   "Ę": "E",
   "Ḙ": "E",
   "Ḛ": "E",
   "Ɛ": "E",
   "Ǝ": "E",
   "Ⓕ": "F",
   "Ｆ": "F",
   "Ḟ": "F",
   "Ƒ": "F",
   "Ꝼ": "F",
   "Ⓖ": "G",
   "Ｇ": "G",
   "Ǵ": "G",
   "Ĝ": "G",
   "Ḡ": "G",
   "Ğ": "G",
   "Ġ": "G",
   "Ǧ": "G",
   "Ģ": "G",
   "Ǥ": "G",
   "Ɠ": "G",
   "Ꞡ": "G",
   "Ᵹ": "G",
   "Ꝿ": "G",
   "Ⓗ": "H",
   "Ｈ": "H",
   "Ĥ": "H",
   "Ḣ": "H",
   "Ḧ": "H",
   "Ȟ": "H",
   "Ḥ": "H",
   "Ḩ": "H",
   "Ḫ": "H",
   "Ħ": "H",
   "Ⱨ": "H",
   "Ⱶ": "H",
   "Ɥ": "H",
   "Ⓘ": "I",
   "Ｉ": "I",
   "Ì": "I",
   "Í": "I",
   "Î": "I",
   "Ĩ": "I",
   "Ī": "I",
   "Ĭ": "I",
   "İ": "I",
   "Ï": "I",
   "Ḯ": "I",
   "Ỉ": "I",
   "Ǐ": "I",
   "Ȉ": "I",
   "Ȋ": "I",
   "Ị": "I",
   "Į": "I",
   "Ḭ": "I",
   "Ɨ": "I",
   "Ⓙ": "J",
   "Ｊ": "J",
   "Ĵ": "J",
   "Ɉ": "J",
   "Ⓚ": "K",
   "Ｋ": "K",
   "Ḱ": "K",
   "Ǩ": "K",
   "Ḳ": "K",
   "Ķ": "K",
   "Ḵ": "K",
   "Ƙ": "K",
   "Ⱪ": "K",
   "Ꝁ": "K",
   "Ꝃ": "K",
   "Ꝅ": "K",
   "Ꞣ": "K",
   "Ⓛ": "L",
   "Ｌ": "L",
   "Ŀ": "L",
   "Ĺ": "L",
   "Ľ": "L",
   "Ḷ": "L",
   "Ḹ": "L",
   "Ļ": "L",
   "Ḽ": "L",
   "Ḻ": "L",
   "Ł": "L",
   "Ƚ": "L",
   "Ɫ": "L",
   "Ⱡ": "L",
   "Ꝉ": "L",
   "Ꝇ": "L",
   "Ꞁ": "L",
   "Ǉ": "LJ",
   "ǈ": "Lj",
   "Ⓜ": "M",
   "Ｍ": "M",
   "Ḿ": "M",
   "Ṁ": "M",
   "Ṃ": "M",
   "Ɱ": "M",
   "Ɯ": "M",
   "Ⓝ": "N",
   "Ｎ": "N",
   "Ǹ": "N",
   "Ń": "N",
   "Ñ": "N",
   "Ṅ": "N",
   "Ň": "N",
   "Ṇ": "N",
   "Ņ": "N",
   "Ṋ": "N",
   "Ṉ": "N",
   "Ƞ": "N",
   "Ɲ": "N",
   "Ꞑ": "N",
   "Ꞥ": "N",
   "Ǌ": "NJ",
   "ǋ": "Nj",
   "Ⓞ": "O",
   "Ｏ": "O",
   "Ò": "O",
   "Ó": "O",
   "Ô": "O",
   "Ồ": "O",
   "Ố": "O",
   "Ỗ": "O",
   "Ổ": "O",
   "Õ": "O",
   "Ṍ": "O",
   "Ȭ": "O",
   "Ṏ": "O",
   "Ō": "O",
   "Ṑ": "O",
   "Ṓ": "O",
   "Ŏ": "O",
   "Ȯ": "O",
   "Ȱ": "O",
   "Ö": "O",
   "Ȫ": "O",
   "Ỏ": "O",
   "Ő": "O",
   "Ǒ": "O",
   "Ȍ": "O",
   "Ȏ": "O",
   "Ơ": "O",
   "Ờ": "O",
   "Ớ": "O",
   "Ỡ": "O",
   "Ở": "O",
   "Ợ": "O",
   "Ọ": "O",
   "Ộ": "O",
   "Ǫ": "O",
   "Ǭ": "O",
   "Ø": "O",
   "Ǿ": "O",
   "Ɔ": "O",
   "Ɵ": "O",
   "Ꝋ": "O",
   "Ꝍ": "O",
   "Œ": "OE",
   "Ƣ": "OI",
   "Ꝏ": "OO",
   "Ȣ": "OU",
   "Ⓟ": "P",
   "Ｐ": "P",
   "Ṕ": "P",
   "Ṗ": "P",
   "Ƥ": "P",
   "Ᵽ": "P",
   "Ꝑ": "P",
   "Ꝓ": "P",
   "Ꝕ": "P",
   "Ⓠ": "Q",
   "Ｑ": "Q",
   "Ꝗ": "Q",
   "Ꝙ": "Q",
   "Ɋ": "Q",
   "Ⓡ": "R",
   "Ｒ": "R",
   "Ŕ": "R",
   "Ṙ": "R",
   "Ř": "R",
   "Ȑ": "R",
   "Ȓ": "R",
   "Ṛ": "R",
   "Ṝ": "R",
   "Ŗ": "R",
   "Ṟ": "R",
   "Ɍ": "R",
   "Ɽ": "R",
   "Ꝛ": "R",
   "Ꞧ": "R",
   "Ꞃ": "R",
   "Ⓢ": "S",
   "Ｓ": "S",
   "ẞ": "S",
   "Ś": "S",
   "Ṥ": "S",
   "Ŝ": "S",
   "Ṡ": "S",
   "Š": "S",
   "Ṧ": "S",
   "Ṣ": "S",
   "Ṩ": "S",
   "Ș": "S",
   "Ş": "S",
   "Ȿ": "S",
   "Ꞩ": "S",
   "Ꞅ": "S",
   "Ⓣ": "T",
   "Ｔ": "T",
   "Ṫ": "T",
   "Ť": "T",
   "Ṭ": "T",
   "Ț": "T",
   "Ţ": "T",
   "Ṱ": "T",
   "Ṯ": "T",
   "Ŧ": "T",
   "Ƭ": "T",
   "Ʈ": "T",
   "Ⱦ": "T",
   "Ꞇ": "T",
   "Ꜩ": "TZ",
   "Ⓤ": "U",
   "Ｕ": "U",
   "Ù": "U",
   "Ú": "U",
   "Û": "U",
   "Ũ": "U",
   "Ṹ": "U",
   "Ū": "U",
   "Ṻ": "U",
   "Ŭ": "U",
   "Ü": "U",
   "Ǜ": "U",
   "Ǘ": "U",
   "Ǖ": "U",
   "Ǚ": "U",
   "Ủ": "U",
   "Ů": "U",
   "Ű": "U",
   "Ǔ": "U",
   "Ȕ": "U",
   "Ȗ": "U",
   "Ư": "U",
   "Ừ": "U",
   "Ứ": "U",
   "Ữ": "U",
   "Ử": "U",
   "Ự": "U",
   "Ụ": "U",
   "Ṳ": "U",
   "Ų": "U",
   "Ṷ": "U",
   "Ṵ": "U",
   "Ʉ": "U",
   "Ⓥ": "V",
   "Ｖ": "V",
   "Ṽ": "V",
   "Ṿ": "V",
   "Ʋ": "V",
   "Ꝟ": "V",
   "Ʌ": "V",
   "Ꝡ": "VY",
   "Ⓦ": "W",
   "Ｗ": "W",
   "Ẁ": "W",
   "Ẃ": "W",
   "Ŵ": "W",
   "Ẇ": "W",
   "Ẅ": "W",
   "Ẉ": "W",
   "Ⱳ": "W",
   "Ⓧ": "X",
   "Ｘ": "X",
   "Ẋ": "X",
   "Ẍ": "X",
   "Ⓨ": "Y",
   "Ｙ": "Y",
   "Ỳ": "Y",
   "Ý": "Y",
   "Ŷ": "Y",
   "Ỹ": "Y",
   "Ȳ": "Y",
   "Ẏ": "Y",
   "Ÿ": "Y",
   "Ỷ": "Y",
   "Ỵ": "Y",
   "Ƴ": "Y",
   "Ɏ": "Y",
   "Ỿ": "Y",
   "Ⓩ": "Z",
   "Ｚ": "Z",
   "Ź": "Z",
   "Ẑ": "Z",
   "Ż": "Z",
   "Ž": "Z",
   "Ẓ": "Z",
   "Ẕ": "Z",
   "Ƶ": "Z",
   "Ȥ": "Z",
   "Ɀ": "Z",
   "Ⱬ": "Z",
   "Ꝣ": "Z",
   "ⓐ": "a",
   "ａ": "a",
   "ẚ": "a",
   "à": "a",
   "á": "a",
   "â": "a",
   "ầ": "a",
   "ấ": "a",
   "ẫ": "a",
   "ẩ": "a",
   "ã": "a",
   "ā": "a",
   "ă": "a",
   "ằ": "a",
   "ắ": "a",
   "ẵ": "a",
   "ẳ": "a",
   "ȧ": "a",
   "ǡ": "a",
   "ä": "a",
   "ǟ": "a",
   "ả": "a",
   "å": "a",
   "ǻ": "a",
   "ǎ": "a",
   "ȁ": "a",
   "ȃ": "a",
   "ạ": "a",
   "ậ": "a",
   "ặ": "a",
   "ḁ": "a",
   "ą": "a",
   "ⱥ": "a",
   "ɐ": "a",
   "ꜳ": "aa",
   "æ": "ae",
   "ǽ": "ae",
   "ǣ": "ae",
   "ꜵ": "ao",
   "ꜷ": "au",
   "ꜹ": "av",
   "ꜻ": "av",
   "ꜽ": "ay",
   "ⓑ": "b",
   "ｂ": "b",
   "ḃ": "b",
   "ḅ": "b",
   "ḇ": "b",
   "ƀ": "b",
   "ƃ": "b",
   "ɓ": "b",
   "ⓒ": "c",
   "ｃ": "c",
   "ć": "c",
   "ĉ": "c",
   "ċ": "c",
   "č": "c",
   "ç": "c",
   "ḉ": "c",
   "ƈ": "c",
   "ȼ": "c",
   "ꜿ": "c",
   "ↄ": "c",
   "ⓓ": "d",
   "ｄ": "d",
   "ḋ": "d",
   "ď": "d",
   "ḍ": "d",
   "ḑ": "d",
   "ḓ": "d",
   "ḏ": "d",
   "đ": "d",
   "ƌ": "d",
   "ɖ": "d",
   "ɗ": "d",
   "ꝺ": "d",
   "ǳ": "dz",
   "ǆ": "dz",
   "ⓔ": "e",
   "ｅ": "e",
   "è": "e",
   "é": "e",
   "ê": "e",
   "ề": "e",
   "ế": "e",
   "ễ": "e",
   "ể": "e",
   "ẽ": "e",
   "ē": "e",
   "ḕ": "e",
   "ḗ": "e",
   "ĕ": "e",
   "ė": "e",
   "ë": "e",
   "ẻ": "e",
   "ě": "e",
   "ȅ": "e",
   "ȇ": "e",
   "ẹ": "e",
   "ệ": "e",
   "ȩ": "e",
   "ḝ": "e",
   "ę": "e",
   "ḙ": "e",
   "ḛ": "e",
   "ɇ": "e",
   "ɛ": "e",
   "ǝ": "e",
   "ⓕ": "f",
   "ｆ": "f",
   "ḟ": "f",
   "ƒ": "f",
   "ꝼ": "f",
   "ⓖ": "g",
   "ｇ": "g",
   "ǵ": "g",
   "ĝ": "g",
   "ḡ": "g",
   "ğ": "g",
   "ġ": "g",
   "ǧ": "g",
   "ģ": "g",
   "ǥ": "g",
   "ɠ": "g",
   "ꞡ": "g",
   "ᵹ": "g",
   "ꝿ": "g",
   "ⓗ": "h",
   "ｈ": "h",
   "ĥ": "h",
   "ḣ": "h",
   "ḧ": "h",
   "ȟ": "h",
   "ḥ": "h",
   "ḩ": "h",
   "ḫ": "h",
   "ẖ": "h",
   "ħ": "h",
   "ⱨ": "h",
   "ⱶ": "h",
   "ɥ": "h",
   "ƕ": "hv",
   "ⓘ": "i",
   "ｉ": "i",
   "ì": "i",
   "í": "i",
   "î": "i",
   "ĩ": "i",
   "ī": "i",
   "ĭ": "i",
   "ï": "i",
   "ḯ": "i",
   "ỉ": "i",
   "ǐ": "i",
   "ȉ": "i",
   "ȋ": "i",
   "ị": "i",
   "į": "i",
   "ḭ": "i",
   "ɨ": "i",
   "ı": "i",
   "ⓙ": "j",
   "ｊ": "j",
   "ĵ": "j",
   "ǰ": "j",
   "ɉ": "j",
   "ⓚ": "k",
   "ｋ": "k",
   "ḱ": "k",
   "ǩ": "k",
   "ḳ": "k",
   "ķ": "k",
   "ḵ": "k",
   "ƙ": "k",
   "ⱪ": "k",
   "ꝁ": "k",
   "ꝃ": "k",
   "ꝅ": "k",
   "ꞣ": "k",
   "ⓛ": "l",
   "ｌ": "l",
   "ŀ": "l",
   "ĺ": "l",
   "ľ": "l",
   "ḷ": "l",
   "ḹ": "l",
   "ļ": "l",
   "ḽ": "l",
   "ḻ": "l",
   "ſ": "l",
   "ł": "l",
   "ƚ": "l",
   "ɫ": "l",
   "ⱡ": "l",
   "ꝉ": "l",
   "ꞁ": "l",
   "ꝇ": "l",
   "ǉ": "lj",
   "ⓜ": "m",
   "ｍ": "m",
   "ḿ": "m",
   "ṁ": "m",
   "ṃ": "m",
   "ɱ": "m",
   "ɯ": "m",
   "ⓝ": "n",
   "ｎ": "n",
   "ǹ": "n",
   "ń": "n",
   "ñ": "n",
   "ṅ": "n",
   "ň": "n",
   "ṇ": "n",
   "ņ": "n",
   "ṋ": "n",
   "ṉ": "n",
   "ƞ": "n",
   "ɲ": "n",
   "ŉ": "n",
   "ꞑ": "n",
   "ꞥ": "n",
   "ǌ": "nj",
   "ⓞ": "o",
   "ｏ": "o",
   "ò": "o",
   "ó": "o",
   "ô": "o",
   "ồ": "o",
   "ố": "o",
   "ỗ": "o",
   "ổ": "o",
   "õ": "o",
   "ṍ": "o",
   "ȭ": "o",
   "ṏ": "o",
   "ō": "o",
   "ṑ": "o",
   "ṓ": "o",
   "ŏ": "o",
   "ȯ": "o",
   "ȱ": "o",
   "ö": "o",
   "ȫ": "o",
   "ỏ": "o",
   "ő": "o",
   "ǒ": "o",
   "ȍ": "o",
   "ȏ": "o",
   "ơ": "o",
   "ờ": "o",
   "ớ": "o",
   "ỡ": "o",
   "ở": "o",
   "ợ": "o",
   "ọ": "o",
   "ộ": "o",
   "ǫ": "o",
   "ǭ": "o",
   "ø": "o",
   "ǿ": "o",
   "ɔ": "o",
   "ꝋ": "o",
   "ꝍ": "o",
   "ɵ": "o",
   "œ": "oe",
   "ƣ": "oi",
   "ȣ": "ou",
   "ꝏ": "oo",
   "ⓟ": "p",
   "ｐ": "p",
   "ṕ": "p",
   "ṗ": "p",
   "ƥ": "p",
   "ᵽ": "p",
   "ꝑ": "p",
   "ꝓ": "p",
   "ꝕ": "p",
   "ⓠ": "q",
   "ｑ": "q",
   "ɋ": "q",
   "ꝗ": "q",
   "ꝙ": "q",
   "ⓡ": "r",
   "ｒ": "r",
   "ŕ": "r",
   "ṙ": "r",
   "ř": "r",
   "ȑ": "r",
   "ȓ": "r",
   "ṛ": "r",
   "ṝ": "r",
   "ŗ": "r",
   "ṟ": "r",
   "ɍ": "r",
   "ɽ": "r",
   "ꝛ": "r",
   "ꞧ": "r",
   "ꞃ": "r",
   "ⓢ": "s",
   "ｓ": "s",
   "ß": "s",
   "ś": "s",
   "ṥ": "s",
   "ŝ": "s",
   "ṡ": "s",
   "š": "s",
   "ṧ": "s",
   "ṣ": "s",
   "ṩ": "s",
   "ș": "s",
   "ş": "s",
   "ȿ": "s",
   "ꞩ": "s",
   "ꞅ": "s",
   "ẛ": "s",
   "ⓣ": "t",
   "ｔ": "t",
   "ṫ": "t",
   "ẗ": "t",
   "ť": "t",
   "ṭ": "t",
   "ț": "t",
   "ţ": "t",
   "ṱ": "t",
   "ṯ": "t",
   "ŧ": "t",
   "ƭ": "t",
   "ʈ": "t",
   "ⱦ": "t",
   "ꞇ": "t",
   "ꜩ": "tz",
   "ⓤ": "u",
   "ｕ": "u",
   "ù": "u",
   "ú": "u",
   "û": "u",
   "ũ": "u",
   "ṹ": "u",
   "ū": "u",
   "ṻ": "u",
   "ŭ": "u",
   "ü": "u",
   "ǜ": "u",
   "ǘ": "u",
   "ǖ": "u",
   "ǚ": "u",
   "ủ": "u",
   "ů": "u",
   "ű": "u",
   "ǔ": "u",
   "ȕ": "u",
   "ȗ": "u",
   "ư": "u",
   "ừ": "u",
   "ứ": "u",
   "ữ": "u",
   "ử": "u",
   "ự": "u",
   "ụ": "u",
   "ṳ": "u",
   "ų": "u",
   "ṷ": "u",
   "ṵ": "u",
   "ʉ": "u",
   "ⓥ": "v",
   "ｖ": "v",
   "ṽ": "v",
   "ṿ": "v",
   "ʋ": "v",
   "ꝟ": "v",
   "ʌ": "v",
   "ꝡ": "vy",
   "ⓦ": "w",
   "ｗ": "w",
   "ẁ": "w",
   "ẃ": "w",
   "ŵ": "w",
   "ẇ": "w",
   "ẅ": "w",
   "ẘ": "w",
   "ẉ": "w",
   "ⱳ": "w",
   "ⓧ": "x",
   "ｘ": "x",
   "ẋ": "x",
   "ẍ": "x",
   "ⓨ": "y",
   "ｙ": "y",
   "ỳ": "y",
   "ý": "y",
   "ŷ": "y",
   "ỹ": "y",
   "ȳ": "y",
   "ẏ": "y",
   "ÿ": "y",
   "ỷ": "y",
   "ẙ": "y",
   "ỵ": "y",
   "ƴ": "y",
   "ɏ": "y",
   "ỿ": "y",
   "ⓩ": "z",
   "ｚ": "z",
   "ź": "z",
   "ẑ": "z",
   "ż": "z",
   "ž": "z",
   "ẓ": "z",
   "ẕ": "z",
   "ƶ": "z",
   "ȥ": "z",
   "ɀ": "z",
   "ⱬ": "z",
   "ꝣ": "z",
   "Ά": "Α",
   "Έ": "Ε",
   "Ή": "Η",
   "Ί": "Ι",
   "Ϊ": "Ι",
   "Ό": "Ο",
   "Ύ": "Υ",
   "Ϋ": "Υ",
   "Ώ": "Ω",
   "ά": "α",
   "έ": "ε",
   "ή": "η",
   "ί": "ι",
   "ϊ": "ι",
   "ΐ": "ι",
   "ό": "ο",
   "ύ": "υ",
   "ϋ": "υ",
   "ΰ": "υ",
   "ώ": "ω",
   "ς": "σ",
   "’": "'"
  }
 }), u.define("select2/data/base", ["../utils"], function(n) {
  function s(e, t) {
   s.__super__.constructor.call(this)
  }
  return n.Extend(s, n.Observable), s.prototype.current = function(e) {
   throw new Error("The `current` method must be defined in child classes.")
  }, s.prototype.query = function(e, t) {
   throw new Error("The `query` method must be defined in child classes.")
  }, s.prototype.bind = function(e, t) {}, s.prototype.destroy = function() {}, s.prototype.generateResultId = function(e, t) {
   e = e.id + "-result-";
   return e += n.generateChars(4), null != t.id ? e += "-" + t.id.toString() : e += "-" + n.generateChars(4), e
  }, s
 }), u.define("select2/data/select", ["./base", "../utils", "jquery"], function(e, a, l) {
  function n(e, t) {
   this.$element = e, this.options = t, n.__super__.constructor.call(this)
  }
  return a.Extend(n, e), n.prototype.current = function(e) {
   var t = this;
   e(Array.prototype.map.call(this.$element[0].querySelectorAll(":checked"), function(e) {
    return t.item(l(e))
   }))
  }, n.prototype.select = function(i) {
   var e, r = this;
   if (i.selected = !0, null != i.element && "option" === i.element.tagName.toLowerCase()) return i.element.selected = !0, void this.$element.trigger("input").trigger("change");
   this.$element.prop("multiple") ? this.current(function(e) {
    var t = [];
    (i = [i]).push.apply(i, e);
    for (var n = 0; n < i.length; n++) {
     var s = i[n].id; - 1 === t.indexOf(s) && t.push(s)
    }
    r.$element.val(t), r.$element.trigger("input").trigger("change")
   }) : (e = i.id, this.$element.val(e), this.$element.trigger("input").trigger("change"))
  }, n.prototype.unselect = function(i) {
   var r = this;
   if (this.$element.prop("multiple")) {
    if (i.selected = !1, null != i.element && "option" === i.element.tagName.toLowerCase()) return i.element.selected = !1, void this.$element.trigger("input").trigger("change");
    this.current(function(e) {
     for (var t = [], n = 0; n < e.length; n++) {
      var s = e[n].id;
      s !== i.id && -1 === t.indexOf(s) && t.push(s)
     }
     r.$element.val(t), r.$element.trigger("input").trigger("change")
    })
   }
  }, n.prototype.bind = function(e, t) {
   var n = this;
   (this.container = e).on("select", function(e) {
    n.select(e.data)
   }), e.on("unselect", function(e) {
    n.unselect(e.data)
   })
  }, n.prototype.destroy = function() {
   this.$element.find("*").each(function() {
    a.RemoveData(this)
   })
  }, n.prototype.query = function(t, e) {
   var n = [],
    s = this;
   this.$element.children().each(function() {
    var e;
    "option" !== this.tagName.toLowerCase() && "optgroup" !== this.tagName.toLowerCase() || (e = l(this), e = s.item(e), null !== (e = s.matches(t, e)) && n.push(e))
   }), e({
    results: n
   })
  }, n.prototype.addOptions = function(e) {
   this.$element.append(e)
  }, n.prototype.option = function(e) {
   var t;
   e.children ? (t = document.createElement("optgroup")).label = e.text : void 0 !== (t = document.createElement("option")).textContent ? t.textContent = e.text : t.innerText = e.text, void 0 !== e.id && (t.value = e.id), e.disabled && (t.disabled = !0), e.selected && (t.selected = !0), e.title && (t.title = e.title);
   e = this._normalizeItem(e);
   return e.element = t, a.StoreData(t, "data", e), l(t)
  }, n.prototype.item = function(e) {
   var t = {};
   if (null != (t = a.GetData(e[0], "data"))) return t;
   var n = e[0];
   if ("option" === n.tagName.toLowerCase()) t = {
    id: e.val(),
    text: e.text(),
    disabled: e.prop("disabled"),
    selected: e.prop("selected"),
    title: e.prop("title")
   };
   else if ("optgroup" === n.tagName.toLowerCase()) {
    t = {
     text: e.prop("label"),
     children: [],
     title: e.prop("title")
    };
    for (var s = e.children("option"), i = [], r = 0; r < s.length; r++) {
     var o = l(s[r]),
      o = this.item(o);
     i.push(o)
    }
    t.children = i
   }
   return (t = this._normalizeItem(t)).element = e[0], a.StoreData(e[0], "data", t), t
  }, n.prototype._normalizeItem = function(e) {
   e !== Object(e) && (e = {
    id: e,
    text: e
   });
   return null != (e = l.extend({}, {
    text: ""
   }, e)).id && (e.id = e.id.toString()), null != e.text && (e.text = e.text.toString()), null == e._resultId && e.id && null != this.container && (e._resultId = this.generateResultId(this.container, e)), l.extend({}, {
    selected: !1,
    disabled: !1
   }, e)
  }, n.prototype.matches = function(e, t) {
   return this.options.get("matcher")(e, t)
  }, n
 }), u.define("select2/data/array", ["./select", "../utils", "jquery"], function(e, t, c) {
  function s(e, t) {
   this._dataToConvert = t.get("data") || [], s.__super__.constructor.call(this, e, t)
  }
  return t.Extend(s, e), s.prototype.bind = function(e, t) {
   s.__super__.bind.call(this, e, t), this.addOptions(this.convertToOptions(this._dataToConvert))
  }, s.prototype.select = function(n) {
   var e = this.$element.find("option").filter(function(e, t) {
    return t.value == n.id.toString()
   });
   0 === e.length && (e = this.option(n), this.addOptions(e)), s.__super__.select.call(this, n)
  }, s.prototype.convertToOptions = function(e) {
   var t = this,
    n = this.$element.find("option"),
    s = n.map(function() {
     return t.item(c(this)).id
    }).get(),
    i = [];
   for (var r = 0; r < e.length; r++) {
    var o, a, l = this._normalizeItem(e[r]);
    0 <= s.indexOf(l.id) ? (o = n.filter(function(e) {
     return function() {
      return c(this).val() == e.id
     }
    }(l)), a = this.item(o), a = c.extend(!0, {}, l, a), a = this.option(a), o.replaceWith(a)) : (a = this.option(l), l.children && (l = this.convertToOptions(l.children), a.append(l)), i.push(a))
   }
   return i
  }, s
 }), u.define("select2/data/ajax", ["./array", "../utils", "jquery"], function(e, t, r) {
  function n(e, t) {
   this.ajaxOptions = this._applyDefaults(t.get("ajax")), null != this.ajaxOptions.processResults && (this.processResults = this.ajaxOptions.processResults), n.__super__.constructor.call(this, e, t)
  }
  return t.Extend(n, e), n.prototype._applyDefaults = function(e) {
   var t = {
    data: function(e) {
     return r.extend({}, e, {
      q: e.term
     })
    },
    transport: function(e, t, n) {
     e = r.ajax(e);
     return e.then(t), e.fail(n), e
    }
   };
   return r.extend({}, t, e, !0)
  }, n.prototype.processResults = function(e) {
   return e
  }, n.prototype.query = function(t, n) {
   var s = this;
   null != this._request && ("function" == typeof this._request.abort && this._request.abort(), this._request = null);
   var i = r.extend({
    type: "GET"
   }, this.ajaxOptions);

   function e() {
    var e = i.transport(i, function(e) {
     e = s.processResults(e, t);
     s.options.get("debug") && window.console && console.error && (e && e.results && Array.isArray(e.results) || console.error("Select2: The AJAX results did not return an array in the `results` key of the response.")), n(e)
    }, function() {
     "status" in e && (0 === e.status || "0" === e.status) || s.trigger("results:message", {
      message: "errorLoading"
     })
    });
    s._request = e
   }
   "function" == typeof i.url && (i.url = i.url.call(this.$element, t)), "function" == typeof i.data && (i.data = i.data.call(this.$element, t)), this.ajaxOptions.delay && null != t.term ? (this._queryTimeout && window.clearTimeout(this._queryTimeout), this._queryTimeout = window.setTimeout(e, this.ajaxOptions.delay)) : e()
  }, n
 }), u.define("select2/data/tags", ["jquery"], function(t) {
  function e(e, t, n) {
   var s = n.get("tags"),
    i = n.get("createTag");
   void 0 !== i && (this.createTag = i);
   i = n.get("insertTag");
   if (void 0 !== i && (this.insertTag = i), e.call(this, t, n), Array.isArray(s))
    for (var r = 0; r < s.length; r++) {
     var o = s[r],
      o = this._normalizeItem(o),
      o = this.option(o);
     this.$element.append(o)
    }
  }
  return e.prototype.query = function(e, c, u) {
   var d = this;
   this._removeOldTags(), null != c.term && null == c.page ? e.call(this, c, function e(t, n) {
    for (var s = t.results, i = 0; i < s.length; i++) {
     var r = s[i],
      o = null != r.children && !e({
       results: r.children
      }, !0);
     if ((r.text || "").toUpperCase() === (c.term || "").toUpperCase() || o) return !n && (t.data = s, void u(t))
    }
    if (n) return !0;
    var a, l = d.createTag(c);
    null != l && ((a = d.option(l)).attr("data-select2-tag", "true"), d.addOptions([a]), d.insertTag(s, l)), t.results = s, u(t)
   }) : e.call(this, c, u)
  }, e.prototype.createTag = function(e, t) {
   if (null == t.term) return null;
   t = t.term.trim();
   return "" === t ? null : {
    id: t,
    text: t
   }
  }, e.prototype.insertTag = function(e, t, n) {
   t.unshift(n)
  }, e.prototype._removeOldTags = function(e) {
   this.$element.find("option[data-select2-tag]").each(function() {
    this.selected || t(this).remove()
   })
  }, e
 }), u.define("select2/data/tokenizer", ["jquery"], function(c) {
  function e(e, t, n) {
   var s = n.get("tokenizer");
   void 0 !== s && (this.tokenizer = s), e.call(this, t, n)
  }
  return e.prototype.bind = function(e, t, n) {
   e.call(this, t, n), this.$search = t.dropdown.$search || t.selection.$search || n.find(".select2-search__field")
  }, e.prototype.query = function(e, t, n) {
   var s = this;
   t.term = t.term || "";
   var i = this.tokenizer(t, this.options, function(e) {
    var t, n = s._normalizeItem(e);
    s.$element.find("option").filter(function() {
     return c(this).val() === n.id
    }).length || ((t = s.option(n)).attr("data-select2-tag", !0), s._removeOldTags(), s.addOptions([t])), t = n, s.trigger("select", {
     data: t
    })
   });
   i.term !== t.term && (this.$search.length && (this.$search.val(i.term), this.$search.trigger("focus")), t.term = i.term), e.call(this, t, n)
  }, e.prototype.tokenizer = function(e, t, n, s) {
   for (var i = n.get("tokenSeparators") || [], r = t.term, o = 0, a = this.createTag || function(e) {
     return {
      id: e.term,
      text: e.term
     }
    }; o < r.length;) {
    var l = r[o]; - 1 !== i.indexOf(l) ? (l = r.substr(0, o), null != (l = a(c.extend({}, t, {
     term: l
    }))) ? (s(l), r = r.substr(o + 1) || "", o = 0) : o++) : o++
   }
   return {
    term: r
   }
  }, e
 }), u.define("select2/data/minimumInputLength", [], function() {
  function e(e, t, n) {
   this.minimumInputLength = n.get("minimumInputLength"), e.call(this, t, n)
  }
  return e.prototype.query = function(e, t, n) {
   t.term = t.term || "", t.term.length < this.minimumInputLength ? this.trigger("results:message", {
    message: "inputTooShort",
    args: {
     minimum: this.minimumInputLength,
     input: t.term,
     params: t
    }
   }) : e.call(this, t, n)
  }, e
 }), u.define("select2/data/maximumInputLength", [], function() {
  function e(e, t, n) {
   this.maximumInputLength = n.get("maximumInputLength"), e.call(this, t, n)
  }
  return e.prototype.query = function(e, t, n) {
   t.term = t.term || "", 0 < this.maximumInputLength && t.term.length > this.maximumInputLength ? this.trigger("results:message", {
    message: "inputTooLong",
    args: {
     maximum: this.maximumInputLength,
     input: t.term,
     params: t
    }
   }) : e.call(this, t, n)
  }, e
 }), u.define("select2/data/maximumSelectionLength", [], function() {
  function e(e, t, n) {
   this.maximumSelectionLength = n.get("maximumSelectionLength"), e.call(this, t, n)
  }
  return e.prototype.bind = function(e, t, n) {
   var s = this;
   e.call(this, t, n), t.on("select", function() {
    s._checkIfMaximumSelected()
   })
  }, e.prototype.query = function(e, t, n) {
   var s = this;
   this._checkIfMaximumSelected(function() {
    e.call(s, t, n)
   })
  }, e.prototype._checkIfMaximumSelected = function(e, t) {
   var n = this;
   this.current(function(e) {
    e = null != e ? e.length : 0;
    0 < n.maximumSelectionLength && e >= n.maximumSelectionLength ? n.trigger("results:message", {
     message: "maximumSelected",
     args: {
      maximum: n.maximumSelectionLength
     }
    }) : t && t()
   })
  }, e
 }), u.define("select2/dropdown", ["jquery", "./utils"], function(t, e) {
  function n(e, t) {
   this.$element = e, this.options = t, n.__super__.constructor.call(this)
  }
  return e.Extend(n, e.Observable), n.prototype.render = function() {
   var e = t('<span class="select2-dropdown"><span class="select2-results"></span></span>');
   return e.attr("dir", this.options.get("dir")), this.$dropdown = e
  }, n.prototype.bind = function() {}, n.prototype.position = function(e, t) {}, n.prototype.destroy = function() {
   this.$dropdown.remove()
  }, n
 }), u.define("select2/dropdown/search", ["jquery"], function(r) {
  function e() {}
  return e.prototype.render = function(e) {
   var t = e.call(this),
    n = this.options.get("translations").get("search"),
    e = r('<span class="select2-search select2-search--dropdown"><input class="select2-search__field" type="search" tabindex="-1" autocorrect="off" autocapitalize="none" spellcheck="false" role="searchbox" aria-autocomplete="list" /></span>');
   return this.$searchContainer = e, this.$search = e.find("input"), this.$search.prop("autocomplete", this.options.get("autocomplete")), this.$search.attr("aria-label", n()), t.prepend(e), t
  }, e.prototype.bind = function(e, t, n) {
   var s = this,
    i = t.id + "-results";
   e.call(this, t, n), this.$search.on("keydown", function(e) {
    s.trigger("keypress", e), s._keyUpPrevented = e.isDefaultPrevented()
   }), this.$search.on("input", function(e) {
    r(this).off("keyup")
   }), this.$search.on("keyup input", function(e) {
    s.handleSearch(e)
   }), t.on("open", function() {
    s.$search.attr("tabindex", 0), s.$search.attr("aria-controls", i), s.$search.trigger("focus"), window.setTimeout(function() {
     s.$search.trigger("focus")
    }, 0)
   }), t.on("close", function() {
    s.$search.attr("tabindex", -1), s.$search.removeAttr("aria-controls"), s.$search.removeAttr("aria-activedescendant"), s.$search.val(""), s.$search.trigger("blur")
   }), t.on("focus", function() {
    t.isOpen() || s.$search.trigger("focus")
   }), t.on("results:all", function(e) {
    null != e.query.term && "" !== e.query.term || (s.showSearch(e) ? s.$searchContainer[0].classList.remove("select2-search--hide") : s.$searchContainer[0].classList.add("select2-search--hide"))
   }), t.on("results:focus", function(e) {
    e.data._resultId ? s.$search.attr("aria-activedescendant", e.data._resultId) : s.$search.removeAttr("aria-activedescendant")
   })
  }, e.prototype.handleSearch = function(e) {
   var t;
   this._keyUpPrevented || (t = this.$search.val(), this.trigger("query", {
    term: t
   })), this._keyUpPrevented = !1
  }, e.prototype.showSearch = function(e, t) {
   return !0
  }, e
 }), u.define("select2/dropdown/hidePlaceholder", [], function() {
  function e(e, t, n, s) {
   this.placeholder = this.normalizePlaceholder(n.get("placeholder")), e.call(this, t, n, s)
  }
  return e.prototype.append = function(e, t) {
   t.results = this.removePlaceholder(t.results), e.call(this, t)
  }, e.prototype.normalizePlaceholder = function(e, t) {
   return "string" == typeof t && (t = {
    id: "",
    text: t
   }), t
  }, e.prototype.removePlaceholder = function(e, t) {
   for (var n = t.slice(0), s = t.length - 1; 0 <= s; s--) {
    var i = t[s];
    this.placeholder.id === i.id && n.splice(s, 1)
   }
   return n
  }, e
 }), u.define("select2/dropdown/infiniteScroll", ["jquery"], function(n) {
  function e(e, t, n, s) {
   this.lastParams = {}, e.call(this, t, n, s), this.$loadingMore = this.createLoadingMore(), this.loading = !1
  }
  return e.prototype.append = function(e, t) {
   this.$loadingMore.remove(), this.loading = !1, e.call(this, t), this.showLoadingMore(t) && (this.$results.append(this.$loadingMore), this.loadMoreIfNeeded())
  }, e.prototype.bind = function(e, t, n) {
   var s = this;
   e.call(this, t, n), t.on("query", function(e) {
    s.lastParams = e, s.loading = !0
   }), t.on("query:append", function(e) {
    s.lastParams = e, s.loading = !0
   }), this.$results.on("scroll", this.loadMoreIfNeeded.bind(this))
  }, e.prototype.loadMoreIfNeeded = function() {
   var e = n.contains(document.documentElement, this.$loadingMore[0]);
   !this.loading && e && (e = this.$results.offset().top + this.$results.outerHeight(!1), this.$loadingMore.offset().top + this.$loadingMore.outerHeight(!1) <= e + 50 && this.loadMore())
  }, e.prototype.loadMore = function() {
   this.loading = !0;
   var e = n.extend({}, {
    page: 1
   }, this.lastParams);
   e.page++, this.trigger("query:append", e)
  }, e.prototype.showLoadingMore = function(e, t) {
   return t.pagination && t.pagination.more
  }, e.prototype.createLoadingMore = function() {
   var e = n('<li class="select2-results__option select2-results__option--load-more"role="option" aria-disabled="true"></li>'),
    t = this.options.get("translations").get("loadingMore");
   return e.html(t(this.lastParams)), e
  }, e
 }), u.define("select2/dropdown/attachBody", ["jquery", "../utils"], function(u, o) {
  function e(e, t, n) {
   this.$dropdownParent = u(n.get("dropdownParent") || document.body), e.call(this, t, n)
  }
  return e.prototype.bind = function(e, t, n) {
   var s = this;
   e.call(this, t, n), t.on("open", function() {
    s._showDropdown(), s._attachPositioningHandler(t), s._bindContainerResultHandlers(t)
   }), t.on("close", function() {
    s._hideDropdown(), s._detachPositioningHandler(t)
   }), this.$dropdownContainer.on("mousedown", function(e) {
    e.stopPropagation()
   })
  }, e.prototype.destroy = function(e) {
   e.call(this), this.$dropdownContainer.remove()
  }, e.prototype.position = function(e, t, n) {
   t.attr("class", n.attr("class")), t[0].classList.remove("select2"), t[0].classList.add("select2-container--open"), t.css({
    position: "absolute",
    top: -999999
   }), this.$container = n
  }, e.prototype.render = function(e) {
   var t = u("<span></span>"),
    e = e.call(this);
   return t.append(e), this.$dropdownContainer = t
  }, e.prototype._hideDropdown = function(e) {
   this.$dropdownContainer.detach()
  }, e.prototype._bindContainerResultHandlers = function(e, t) {
   var n;
   this._containerResultsHandlersBound || (n = this, t.on("results:all", function() {
    n._positionDropdown(), n._resizeDropdown()
   }), t.on("results:append", function() {
    n._positionDropdown(), n._resizeDropdown()
   }), t.on("results:message", function() {
    n._positionDropdown(), n._resizeDropdown()
   }), t.on("select", function() {
    n._positionDropdown(), n._resizeDropdown()
   }), t.on("unselect", function() {
    n._positionDropdown(), n._resizeDropdown()
   }), this._containerResultsHandlersBound = !0)
  }, e.prototype._attachPositioningHandler = function(e, t) {
   var n = this,
    s = "scroll.select2." + t.id,
    i = "resize.select2." + t.id,
    r = "orientationchange.select2." + t.id,
    t = this.$container.parents().filter(o.hasScroll);
   t.each(function() {
    o.StoreData(this, "select2-scroll-position", {
     x: u(this).scrollLeft(),
     y: u(this).scrollTop()
    })
   }), t.on(s, function(e) {
    var t = o.GetData(this, "select2-scroll-position");
    u(this).scrollTop(t.y)
   }), u(window).on(s + " " + i + " " + r, function(e) {
    n._positionDropdown(), n._resizeDropdown()
   })
  }, e.prototype._detachPositioningHandler = function(e, t) {
   var n = "scroll.select2." + t.id,
    s = "resize.select2." + t.id,
    t = "orientationchange.select2." + t.id;
   this.$container.parents().filter(o.hasScroll).off(n), u(window).off(n + " " + s + " " + t)
  }, e.prototype._positionDropdown = function() {
   var e = u(window),
    t = this.$dropdown[0].classList.contains("select2-dropdown--above"),
    n = this.$dropdown[0].classList.contains("select2-dropdown--below"),
    s = null,
    i = this.$container.offset();
   i.bottom = i.top + this.$container.outerHeight(!1);
   var r = {
    height: this.$container.outerHeight(!1)
   };
   r.top = i.top, r.bottom = i.top + r.height;
   var o = this.$dropdown.outerHeight(!1),
    a = e.scrollTop(),
    l = e.scrollTop() + e.height(),
    c = a < i.top - o,
    e = l > i.bottom + o,
    a = {
     left: i.left,
     top: r.bottom
    },
    l = this.$dropdownParent;
   "static" === l.css("position") && (l = l.offsetParent());
   i = {
    top: 0,
    left: 0
   };
   (u.contains(document.body, l[0]) || l[0].isConnected) && (i = l.offset()), a.top -= i.top, a.left -= i.left, t || n || (s = "below"), e || !c || t ? !c && e && t && (s = "below") : s = "above", ("above" == s || t && "below" !== s) && (a.top = r.top - i.top - o), null != s && (this.$dropdown[0].classList.remove("select2-dropdown--below"), this.$dropdown[0].classList.remove("select2-dropdown--above"), this.$dropdown[0].classList.add("select2-dropdown--" + s), this.$container[0].classList.remove("select2-container--below"), this.$container[0].classList.remove("select2-container--above"), this.$container[0].classList.add("select2-container--" + s)), this.$dropdownContainer.css(a)
  }, e.prototype._resizeDropdown = function() {
   var e = {
    width: this.$container.outerWidth(!1) + "px"
   };
   this.options.get("dropdownAutoWidth") && (e.minWidth = e.width, e.position = "relative", e.width = "auto"), this.$dropdown.css(e)
  }, e.prototype._showDropdown = function(e) {
   this.$dropdownContainer.appendTo(this.$dropdownParent), this._positionDropdown(), this._resizeDropdown()
  }, e
 }), u.define("select2/dropdown/minimumResultsForSearch", [], function() {
  function e(e, t, n, s) {
   this.minimumResultsForSearch = n.get("minimumResultsForSearch"), this.minimumResultsForSearch < 0 && (this.minimumResultsForSearch = 1 / 0), e.call(this, t, n, s)
  }
  return e.prototype.showSearch = function(e, t) {
   return !(function e(t) {
    for (var n = 0, s = 0; s < t.length; s++) {
     var i = t[s];
     i.children ? n += e(i.children) : n++
    }
    return n
   }(t.data.results) < this.minimumResultsForSearch) && e.call(this, t)
  }, e
 }), u.define("select2/dropdown/selectOnClose", ["../utils"], function(s) {
  function e() {}
  return e.prototype.bind = function(e, t, n) {
   var s = this;
   e.call(this, t, n), t.on("close", function(e) {
    s._handleSelectOnClose(e)
   })
  }, e.prototype._handleSelectOnClose = function(e, t) {
   if (t && null != t.originalSelect2Event) {
    var n = t.originalSelect2Event;
    if ("select" === n._type || "unselect" === n._type) return
   }
   n = this.getHighlightedResults();
   n.length < 1 || (null != (n = s.GetData(n[0], "data")).element && n.element.selected || null == n.element && n.selected || this.trigger("select", {
    data: n
   }))
  }, e
 }), u.define("select2/dropdown/closeOnSelect", [], function() {
  function e() {}
  return e.prototype.bind = function(e, t, n) {
   var s = this;
   e.call(this, t, n), t.on("select", function(e) {
    s._selectTriggered(e)
   }), t.on("unselect", function(e) {
    s._selectTriggered(e)
   })
  }, e.prototype._selectTriggered = function(e, t) {
   var n = t.originalEvent;
   n && (n.ctrlKey || n.metaKey) || this.trigger("close", {
    originalEvent: n,
    originalSelect2Event: t
   })
  }, e
 }), u.define("select2/dropdown/dropdownCss", ["../utils"], function(n) {
  function e() {}
  return e.prototype.render = function(e) {
   var t = e.call(this),
    e = this.options.get("dropdownCssClass") || "";
   return -1 !== e.indexOf(":all:") && (e = e.replace(":all:", ""), n.copyNonInternalCssClasses(t[0], this.$element[0])), t.addClass(e), t
  }, e
 }), u.define("select2/dropdown/tagsSearchHighlight", ["../utils"], function(s) {
  function e() {}
  return e.prototype.highlightFirstItem = function(e) {
   var t = this.$results.find(".select2-results__option--selectable:not(.select2-results__option--selected)");
   if (0 < t.length) {
    var n = t.first(),
     t = s.GetData(n[0], "data").element;
    if (t && t.getAttribute && "true" === t.getAttribute("data-select2-tag")) return void n.trigger("mouseenter")
   }
   e.call(this)
  }, e
 }), u.define("select2/i18n/en", [], function() {
  return {
   errorLoading: function() {
    return "The results could not be loaded."
   },
   inputTooLong: function(e) {
    var t = e.input.length - e.maximum,
     e = "Please delete " + t + " character";
    return 1 != t && (e += "s"), e
   },
   inputTooShort: function(e) {
    return "Please enter " + (e.minimum - e.input.length) + " or more characters"
   },
   loadingMore: function() {
    return "Loading more results…"
   },
   maximumSelected: function(e) {
    var t = "You can only select " + e.maximum + " item";
    return 1 != e.maximum && (t += "s"), t
   },
   noResults: function() {
    return "No results found"
   },
   searching: function() {
    return "Searching…"
   },
   removeAllItems: function() {
    return "Remove all items"
   },
   removeItem: function() {
    return "Remove item"
   },
   search: function() {
    return "Search"
   }
  }
 }), u.define("select2/defaults", ["jquery", "./results", "./selection/single", "./selection/multiple", "./selection/placeholder", "./selection/allowClear", "./selection/search", "./selection/selectionCss", "./selection/eventRelay", "./utils", "./translation", "./diacritics", "./data/select", "./data/array", "./data/ajax", "./data/tags", "./data/tokenizer", "./data/minimumInputLength", "./data/maximumInputLength", "./data/maximumSelectionLength", "./dropdown", "./dropdown/search", "./dropdown/hidePlaceholder", "./dropdown/infiniteScroll", "./dropdown/attachBody", "./dropdown/minimumResultsForSearch", "./dropdown/selectOnClose", "./dropdown/closeOnSelect", "./dropdown/dropdownCss", "./dropdown/tagsSearchHighlight", "./i18n/en"], function(l, r, o, a, c, u, d, p, h, f, g, t, m, y, v, _, b, $, w, x, A, D, S, E, O, C, L, T, q, I, e) {
  function n() {
   this.reset()
  }
  return n.prototype.apply = function(e) {
   var t;
   null == (e = l.extend(!0, {}, this.defaults, e)).dataAdapter && (null != e.ajax ? e.dataAdapter = v : null != e.data ? e.dataAdapter = y : e.dataAdapter = m, 0 < e.minimumInputLength && (e.dataAdapter = f.Decorate(e.dataAdapter, $)), 0 < e.maximumInputLength && (e.dataAdapter = f.Decorate(e.dataAdapter, w)), 0 < e.maximumSelectionLength && (e.dataAdapter = f.Decorate(e.dataAdapter, x)), e.tags && (e.dataAdapter = f.Decorate(e.dataAdapter, _)), null == e.tokenSeparators && null == e.tokenizer || (e.dataAdapter = f.Decorate(e.dataAdapter, b))), null == e.resultsAdapter && (e.resultsAdapter = r, null != e.ajax && (e.resultsAdapter = f.Decorate(e.resultsAdapter, E)), null != e.placeholder && (e.resultsAdapter = f.Decorate(e.resultsAdapter, S)), e.selectOnClose && (e.resultsAdapter = f.Decorate(e.resultsAdapter, L)), e.tags && (e.resultsAdapter = f.Decorate(e.resultsAdapter, I))), null == e.dropdownAdapter && (e.multiple ? e.dropdownAdapter = A : (t = f.Decorate(A, D), e.dropdownAdapter = t), 0 !== e.minimumResultsForSearch && (e.dropdownAdapter = f.Decorate(e.dropdownAdapter, C)), e.closeOnSelect && (e.dropdownAdapter = f.Decorate(e.dropdownAdapter, T)), null != e.dropdownCssClass && (e.dropdownAdapter = f.Decorate(e.dropdownAdapter, q)), e.dropdownAdapter = f.Decorate(e.dropdownAdapter, O)), null == e.selectionAdapter && (e.multiple ? e.selectionAdapter = a : e.selectionAdapter = o, null != e.placeholder && (e.selectionAdapter = f.Decorate(e.selectionAdapter, c)), e.allowClear && (e.selectionAdapter = f.Decorate(e.selectionAdapter, u)), e.multiple && (e.selectionAdapter = f.Decorate(e.selectionAdapter, d)), null != e.selectionCssClass && (e.selectionAdapter = f.Decorate(e.selectionAdapter, p)), e.selectionAdapter = f.Decorate(e.selectionAdapter, h)), e.language = this._resolveLanguage(e.language), e.language.push("en");
   for (var n = [], s = 0; s < e.language.length; s++) {
    var i = e.language[s]; - 1 === n.indexOf(i) && n.push(i)
   }
   return e.language = n, e.translations = this._processTranslations(e.language, e.debug), e
  }, n.prototype.reset = function() {
   function a(e) {
    return e.replace(/[^\u0000-\u007E]/g, function(e) {
     return t[e] || e
    })
   }
   this.defaults = {
    amdLanguageBase: "./i18n/",
    autocomplete: "off",
    closeOnSelect: !0,
    debug: !1,
    dropdownAutoWidth: !1,
    escapeMarkup: f.escapeMarkup,
    language: {},
    matcher: function e(t, n) {
     if (null == t.term || "" === t.term.trim()) return n;
     if (n.children && 0 < n.children.length) {
      for (var s = l.extend(!0, {}, n), i = n.children.length - 1; 0 <= i; i--) null == e(t, n.children[i]) && s.children.splice(i, 1);
      return 0 < s.children.length ? s : e(t, s)
     }
     var r = a(n.text).toUpperCase(),
      o = a(t.term).toUpperCase();
     return -1 < r.indexOf(o) ? n : null
    },
    minimumInputLength: 0,
    maximumInputLength: 0,
    maximumSelectionLength: 0,
    minimumResultsForSearch: 0,
    selectOnClose: !1,
    scrollAfterSelect: !1,
    sorter: function(e) {
     return e
    },
    templateResult: function(e) {
     return e.text
    },
    templateSelection: function(e) {
     return e.text
    },
    theme: "default",
    width: "resolve"
   }
  }, n.prototype.applyFromElement = function(e, t) {
   var n = e.language,
    s = this.defaults.language,
    i = t.prop("lang"),
    t = t.closest("[lang]").prop("lang"),
    t = Array.prototype.concat.call(this._resolveLanguage(i), this._resolveLanguage(n), this._resolveLanguage(s), this._resolveLanguage(t));
   return e.language = t, e
  }, n.prototype._resolveLanguage = function(e) {
   if (!e) return [];
   if (l.isEmptyObject(e)) return [];
   if (l.isPlainObject(e)) return [e];
   for (var t, n = Array.isArray(e) ? e : [e], s = [], i = 0; i < n.length; i++) s.push(n[i]), "string" == typeof n[i] && 0 < n[i].indexOf("-") && (t = n[i].split("-")[0], s.push(t));
   return s
  }, n.prototype._processTranslations = function(e, t) {
   for (var n = new g, s = 0; s < e.length; s++) {
    var i = new g,
     r = e[s];
    if ("string" == typeof r) try {
     i = g.loadPath(r)
    } catch (e) {
     try {
      r = this.defaults.amdLanguageBase + r, i = g.loadPath(r)
     } catch (e) {
      t && window.console && console.warn && console.warn('Select2: The language file for "' + r + '" could not be automatically loaded. A fallback will be used instead.')
     }
    } else i = l.isPlainObject(r) ? new g(r) : r;
    n.extend(i)
   }
   return n
  }, n.prototype.set = function(e, t) {
   var n = {};
   n[l.camelCase(e)] = t;
   n = f._convertData(n);
   l.extend(!0, this.defaults, n)
  }, new n
 }), u.define("select2/options", ["jquery", "./defaults", "./utils"], function(c, n, u) {
  function e(e, t) {
   this.options = e, null != t && this.fromElement(t), null != t && (this.options = n.applyFromElement(this.options, t)), this.options = n.apply(this.options)
  }
  return e.prototype.fromElement = function(e) {
   var t = ["select2"];
   null == this.options.multiple && (this.options.multiple = e.prop("multiple")), null == this.options.disabled && (this.options.disabled = e.prop("disabled")), null == this.options.autocomplete && e.prop("autocomplete") && (this.options.autocomplete = e.prop("autocomplete")), null == this.options.dir && (e.prop("dir") ? this.options.dir = e.prop("dir") : e.closest("[dir]").prop("dir") ? this.options.dir = e.closest("[dir]").prop("dir") : this.options.dir = "ltr"), e.prop("disabled", this.options.disabled), e.prop("multiple", this.options.multiple), u.GetData(e[0], "select2Tags") && (this.options.debug && window.console && console.warn && console.warn('Select2: The `data-select2-tags` attribute has been changed to use the `data-data` and `data-tags="true"` attributes and will be removed in future versions of Select2.'), u.StoreData(e[0], "data", u.GetData(e[0], "select2Tags")), u.StoreData(e[0], "tags", !0)), u.GetData(e[0], "ajaxUrl") && (this.options.debug && window.console && console.warn && console.warn("Select2: The `data-ajax-url` attribute has been changed to `data-ajax--url` and support for the old attribute will be removed in future versions of Select2."), e.attr("ajax--url", u.GetData(e[0], "ajaxUrl")), u.StoreData(e[0], "ajax-Url", u.GetData(e[0], "ajaxUrl")));
   var n = {};

   function s(e, t) {
    return t.toUpperCase()
   }
   for (var i = 0; i < e[0].attributes.length; i++) {
    var r = e[0].attributes[i].name,
     o = "data-";
    r.substr(0, o.length) == o && (r = r.substring(o.length), o = u.GetData(e[0], r), n[r.replace(/-([a-z])/g, s)] = o)
   }
   c.fn.jquery && "1." == c.fn.jquery.substr(0, 2) && e[0].dataset && (n = c.extend(!0, {}, e[0].dataset, n));
   var a, l = c.extend(!0, {}, u.GetData(e[0]), n);
   for (a in l = u._convertData(l)) - 1 < t.indexOf(a) || (c.isPlainObject(this.options[a]) ? c.extend(this.options[a], l[a]) : this.options[a] = l[a]);
   return this
  }, e.prototype.get = function(e) {
   return this.options[e]
  }, e.prototype.set = function(e, t) {
   this.options[e] = t
  }, e
 }), u.define("select2/core", ["jquery", "./options", "./utils", "./keys"], function(t, i, r, s) {
  var o = function(e, t) {
   null != r.GetData(e[0], "select2") && r.GetData(e[0], "select2").destroy(), this.$element = e, this.id = this._generateId(e), t = t || {}, this.options = new i(t, e), o.__super__.constructor.call(this);
   var n = e.attr("tabindex") || 0;
   r.StoreData(e[0], "old-tabindex", n), e.attr("tabindex", "-1");
   t = this.options.get("dataAdapter");
   this.dataAdapter = new t(e, this.options);
   n = this.render();
   this._placeContainer(n);
   t = this.options.get("selectionAdapter");
   this.selection = new t(e, this.options), this.$selection = this.selection.render(), this.selection.position(this.$selection, n);
   t = this.options.get("dropdownAdapter");
   this.dropdown = new t(e, this.options), this.$dropdown = this.dropdown.render(), this.dropdown.position(this.$dropdown, n);
   n = this.options.get("resultsAdapter");
   this.results = new n(e, this.options, this.dataAdapter), this.$results = this.results.render(), this.results.position(this.$results, this.$dropdown);
   var s = this;
   this._bindAdapters(), this._registerDomEvents(), this._registerDataEvents(), this._registerSelectionEvents(), this._registerDropdownEvents(), this._registerResultsEvents(), this._registerEvents(), this.dataAdapter.current(function(e) {
    s.trigger("selection:update", {
     data: e
    })
   }), e[0].classList.add("select2-hidden-accessible"), e.attr("aria-hidden", "true"), this._syncAttributes(), r.StoreData(e[0], "select2", this), e.data("select2", this)
  };
  return r.Extend(o, r.Observable), o.prototype._generateId = function(e) {
   return "select2-" + (null != e.attr("id") ? e.attr("id") : null != e.attr("name") ? e.attr("name") + "-" + r.generateChars(2) : r.generateChars(4)).replace(/(:|\.|\[|\]|,)/g, "")
  }, o.prototype._placeContainer = function(e) {
   e.insertAfter(this.$element);
   var t = this._resolveWidth(this.$element, this.options.get("width"));
   null != t && e.css("width", t)
  }, o.prototype._resolveWidth = function(e, t) {
   var n = /^width:(([-+]?([0-9]*\.)?[0-9]+)(px|em|ex|%|in|cm|mm|pt|pc))/i;
   if ("resolve" == t) {
    var s = this._resolveWidth(e, "style");
    return null != s ? s : this._resolveWidth(e, "element")
   }
   if ("element" == t) {
    s = e.outerWidth(!1);
    return s <= 0 ? "auto" : s + "px"
   }
   if ("style" != t) return "computedstyle" != t ? t : window.getComputedStyle(e[0]).width;
   e = e.attr("style");
   if ("string" != typeof e) return null;
   for (var i = e.split(";"), r = 0, o = i.length; r < o; r += 1) {
    var a = i[r].replace(/\s/g, "").match(n);
    if (null !== a && 1 <= a.length) return a[1]
   }
   return null
  }, o.prototype._bindAdapters = function() {
   this.dataAdapter.bind(this, this.$container), this.selection.bind(this, this.$container), this.dropdown.bind(this, this.$container), this.results.bind(this, this.$container)
  }, o.prototype._registerDomEvents = function() {
   var t = this;
   this.$element.on("change.select2", function() {
    t.dataAdapter.current(function(e) {
     t.trigger("selection:update", {
      data: e
     })
    })
   }), this.$element.on("focus.select2", function(e) {
    t.trigger("focus", e)
   }), this._syncA = r.bind(this._syncAttributes, this), this._syncS = r.bind(this._syncSubtree, this), this._observer = new window.MutationObserver(function(e) {
    t._syncA(), t._syncS(e)
   }), this._observer.observe(this.$element[0], {
    attributes: !0,
    childList: !0,
    subtree: !1
   })
  }, o.prototype._registerDataEvents = function() {
   var n = this;
   this.dataAdapter.on("*", function(e, t) {
    n.trigger(e, t)
   })
  }, o.prototype._registerSelectionEvents = function() {
   var n = this,
    s = ["toggle", "focus"];
   this.selection.on("toggle", function() {
    n.toggleDropdown()
   }), this.selection.on("focus", function(e) {
    n.focus(e)
   }), this.selection.on("*", function(e, t) {
    -1 === s.indexOf(e) && n.trigger(e, t)
   })
  }, o.prototype._registerDropdownEvents = function() {
   var n = this;
   this.dropdown.on("*", function(e, t) {
    n.trigger(e, t)
   })
  }, o.prototype._registerResultsEvents = function() {
   var n = this;
   this.results.on("*", function(e, t) {
    n.trigger(e, t)
   })
  }, o.prototype._registerEvents = function() {
   var n = this;
   this.on("open", function() {
    n.$container[0].classList.add("select2-container--open")
   }), this.on("close", function() {
    n.$container[0].classList.remove("select2-container--open")
   }), this.on("enable", function() {
    n.$container[0].classList.remove("select2-container--disabled")
   }), this.on("disable", function() {
    n.$container[0].classList.add("select2-container--disabled")
   }), this.on("blur", function() {
    n.$container[0].classList.remove("select2-container--focus")
   }), this.on("query", function(t) {
    n.isOpen() || n.trigger("open", {}), this.dataAdapter.query(t, function(e) {
     n.trigger("results:all", {
      data: e,
      query: t
     })
    })
   }), this.on("query:append", function(t) {
    this.dataAdapter.query(t, function(e) {
     n.trigger("results:append", {
      data: e,
      query: t
     })
    })
   }), this.on("keypress", function(e) {
    var t = e.which;
    n.isOpen() ? t === s.ESC || t === s.UP && e.altKey ? (n.close(e), e.preventDefault()) : t === s.ENTER || t === s.TAB ? (n.trigger("results:select", {}), e.preventDefault()) : t === s.SPACE && e.ctrlKey ? (n.trigger("results:toggle", {}), e.preventDefault()) : t === s.UP ? (n.trigger("results:previous", {}), e.preventDefault()) : t === s.DOWN && (n.trigger("results:next", {}), e.preventDefault()) : (t === s.ENTER || t === s.SPACE || t === s.DOWN && e.altKey) && (n.open(), e.preventDefault())
   })
  }, o.prototype._syncAttributes = function() {
   this.options.set("disabled", this.$element.prop("disabled")), this.isDisabled() ? (this.isOpen() && this.close(), this.trigger("disable", {})) : this.trigger("enable", {})
  }, o.prototype._isChangeMutation = function(e) {
   var t = this;
   if (e.addedNodes && 0 < e.addedNodes.length) {
    for (var n = 0; n < e.addedNodes.length; n++)
     if (e.addedNodes[n].selected) return !0
   } else {
    if (e.removedNodes && 0 < e.removedNodes.length) return !0;
    if (Array.isArray(e)) return e.some(function(e) {
     return t._isChangeMutation(e)
    })
   }
   return !1
  }, o.prototype._syncSubtree = function(e) {
   var e = this._isChangeMutation(e),
    t = this;
   e && this.dataAdapter.current(function(e) {
    t.trigger("selection:update", {
     data: e
    })
   })
  }, o.prototype.trigger = function(e, t) {
   var n = o.__super__.trigger,
    s = {
     open: "opening",
     close: "closing",
     select: "selecting",
     unselect: "unselecting",
     clear: "clearing"
    };
   if (void 0 === t && (t = {}), e in s) {
    var i = s[e],
     s = {
      prevented: !1,
      name: e,
      args: t
     };
    if (n.call(this, i, s), s.prevented) return void(t.prevented = !0)
   }
   n.call(this, e, t)
  }, o.prototype.toggleDropdown = function() {
   this.isDisabled() || (this.isOpen() ? this.close() : this.open())
  }, o.prototype.open = function() {
   this.isOpen() || this.isDisabled() || this.trigger("query", {})
  }, o.prototype.close = function(e) {
   this.isOpen() && this.trigger("close", {
    originalEvent: e
   })
  }, o.prototype.isEnabled = function() {
   return !this.isDisabled()
  }, o.prototype.isDisabled = function() {
   return this.options.get("disabled")
  }, o.prototype.isOpen = function() {
   return this.$container[0].classList.contains("select2-container--open")
  }, o.prototype.hasFocus = function() {
   return this.$container[0].classList.contains("select2-container--focus")
  }, o.prototype.focus = function(e) {
   this.hasFocus() || (this.$container[0].classList.add("select2-container--focus"), this.trigger("focus", {}))
  }, o.prototype.enable = function(e) {
   this.options.get("debug") && window.console && console.warn && console.warn('Select2: The `select2("enable")` method has been deprecated and will be removed in later Select2 versions. Use $element.prop("disabled") instead.'), null != e && 0 !== e.length || (e = [!0]);
   e = !e[0];
   this.$element.prop("disabled", e)
  }, o.prototype.data = function() {
   this.options.get("debug") && 0 < arguments.length && window.console && console.warn && console.warn('Select2: Data can no longer be set using `select2("data")`. You should consider setting the value instead using `$element.val()`.');
   var t = [];
   return this.dataAdapter.current(function(e) {
    t = e
   }), t
  }, o.prototype.val = function(e) {
   if (this.options.get("debug") && window.console && console.warn && console.warn('Select2: The `select2("val")` method has been deprecated and will be removed in later Select2 versions. Use $element.val() instead.'), null == e || 0 === e.length) return this.$element.val();
   e = e[0];
   Array.isArray(e) && (e = e.map(function(e) {
    return e.toString()
   })), this.$element.val(e).trigger("input").trigger("change")
  }, o.prototype.destroy = function() {
   r.RemoveData(this.$container[0]), this.$container.remove(), this._observer.disconnect(), this._observer = null, this._syncA = null, this._syncS = null, this.$element.off(".select2"), this.$element.attr("tabindex", r.GetData(this.$element[0], "old-tabindex")), this.$element[0].classList.remove("select2-hidden-accessible"), this.$element.attr("aria-hidden", "false"), r.RemoveData(this.$element[0]), this.$element.removeData("select2"), this.dataAdapter.destroy(), this.selection.destroy(), this.dropdown.destroy(), this.results.destroy(), this.dataAdapter = null, this.selection = null, this.dropdown = null, this.results = null
  }, o.prototype.render = function() {
   var e = t('<span class="select2 select2-container"><span class="selection"></span><span class="dropdown-wrapper" aria-hidden="true"></span></span>');
   return e.attr("dir", this.options.get("dir")), this.$container = e, this.$container[0].classList.add("select2-container--" + this.options.get("theme")), r.StoreData(e[0], "element", this.$element), e
  }, o
 }), u.define("jquery-mousewheel", ["jquery"], function(e) {
  return e
 }), u.define("jquery.select2", ["jquery", "jquery-mousewheel", "./select2/core", "./select2/defaults", "./select2/utils"], function(i, e, r, t, o) {
  var a;
  return null == i.fn.select2 && (a = ["open", "close", "destroy"], i.fn.select2 = function(t) {
   if ("object" == typeof(t = t || {})) return this.each(function() {
    var e = i.extend(!0, {}, t);
    new r(i(this), e)
   }), this;
   if ("string" != typeof t) throw new Error("Invalid arguments for Select2: " + t);
   var n, s = Array.prototype.slice.call(arguments, 1);
   return this.each(function() {
    var e = o.GetData(this, "select2");
    null == e && window.console && console.error && console.error("The select2('" + t + "') method was called on an element that is not using Select2."), n = e[t].apply(e, s)
   }), -1 < a.indexOf(t) ? this : n
  }), null == i.fn.select2.defaults && (i.fn.select2.defaults = t), r
 }), {
  define: u.define,
  require: u.require
 });

 function b(e, t) {
  return i.call(e, t)
 }

 function l(e, t) {
  var n, s, i, r, o, a, l, c, u, d, p = t && t.split("/"),
   h = y.map,
   f = h && h["*"] || {};
  if (e) {
   for (t = (e = e.split("/")).length - 1, y.nodeIdCompat && _.test(e[t]) && (e[t] = e[t].replace(_, "")), "." === e[0].charAt(0) && p && (e = p.slice(0, p.length - 1).concat(e)), c = 0; c < e.length; c++) "." === (d = e[c]) ? (e.splice(c, 1), --c) : ".." === d && (0 === c || 1 === c && ".." === e[2] || ".." === e[c - 1] || 0 < c && (e.splice(c - 1, 2), c -= 2));
   e = e.join("/")
  }
  if ((p || f) && h) {
   for (c = (n = e.split("/")).length; 0 < c; --c) {
    if (s = n.slice(0, c).join("/"), p)
     for (u = p.length; 0 < u; --u)
      if (i = h[p.slice(0, u).join("/")], i = i && i[s]) {
       r = i, o = c;
       break
      } if (r) break;
    !a && f && f[s] && (a = f[s], l = c)
   }!r && a && (r = a, o = l), r && (n.splice(0, o, r), e = n.join("/"))
  }
  return e
 }

 function w(t, n) {
  return function() {
   var e = a.call(arguments, 0);
   return "string" != typeof e[0] && 1 === e.length && e.push(null), o.apply(p, e.concat([t, n]))
  }
 }

 function x(e) {
  var t;
  if (b(m, e) && (t = m[e], delete m[e], v[e] = !0, r.apply(p, t)), !b(g, e) && !b(v, e)) throw new Error("No " + e);
  return g[e]
 }

 function c(e) {
  var t, n = e ? e.indexOf("!") : -1;
  return -1 < n && (t = e.substring(0, n), e = e.substring(n + 1, e.length)), [t, e]
 }

 function A(e) {
  return e ? c(e) : []
 }
 var u = s.require("jquery.select2");
 return t.fn.select2.amd = s, u
});;
! function(t) {
 "use strict"
 var e = t(window),
  n = t(document),
  o = function(o, i) {
   return t.extend({
    cushion: i && n.width() > e.width() ? 30 : 10
   }, o)
  },
  i = function(t, n, i, c, s) {
   var r, u, h
   return s ? r = window.document.documentElement.clientHeight + e.scrollTop() - n.offset().top : (h = t.offset().top, u = i.height() - n.height(), r = h - e.scrollTop() - u), r - o(c, s).cushion
  }
 t.fn.maximizeSelect2Height = function(e) {
  return this.each(function(n, o) {
   var c = t(o)
   c.on("select2:open", function() {
    setTimeout(function() {
     var n = t("#select2-" + o.id + "-results"),
      s = n.parent(),
      r = s.parent(),
      u = r.hasClass("select2-dropdown--below"),
      h = i(c, n, r, e, u)
     s.css("max-height", h), n.css("max-height", h), t(document).trigger("scroll")
    })
   })
  })
 }
}(jQuery);
$(function() {
 $(document).on("click", '.user-report .icon-more', function(e) {
  const $this = $(this).closest('.user-report');
  const $tooltip = $this.find('.tooltip');
  if ($tooltip.hasClass('display')) {
   $this.find('.tooltip').removeClass('display');
   $this.css({
    "visibility": "",
    "opacity": ""
   });
  } else {
   $this.find('.tooltip').addClass('display');
   $this.css({
    "visibility": "visible",
    "opacity": "1"
   });
  }
 });
 $(document).on("click", '.user-report .report-action', function(e) {
  const $userReport = $(this).closest('.user-report');
  const $item = $(this).closest('.item');
  if (!confirm(window.globalLangs['_REPORT_WIDGET_CONFIRM_'])) {
   $userReport.find('.tooltip, .user-report').removeClass('display');
   $userReport.css({
    "visibility": "",
    "opacity": ""
   });
   return false;
  }
  $.ajax({
   url: window.location.href,
   type: 'POST',
   data: {
    process: 'report',
    type: $item.data('type'),
    id: $item.data('id'),
    usid: $('meta[name=ig-usid]').attr('content')
   },
   dataType: 'JSON',
  }).done((response) => {
   if (response.success) {
    window.igPopin.showInfo({
     message: response.message
    });
   } else {
    window.igPopin.showWarning({
     message: response.message
    });
   }
  });
 });
 $(document).mouseup(function(e) {
  const $userReport = $('.user-report:visible');
  if ($userReport.length > 0 && $userReport.get(0).contains(e.target) == false) {
   $userReport.find('.tooltip, .user-report').removeClass('display');
   $userReport.css({
    "visibility": "",
    "opacity": ""
   });
  }
 });
});
class IGBD {
 constructor(options = {}) {
  this.defaultConfig = {
   debug: false,
   thresholds: {
    suspicionScore: 50,
    webdriverPoints: 100,
    headlessUAPoints: 20,
    emptyPluginsPoints: 20,
    emptyLanguagePoints: 15,
    canvasDataMinLength: 1000,
    canvasSuspicionPoints: 5,
    webglMissingPoints: 20,
    swiftShaderPoints: 20,
    audioErrorPoints: 5,
    audioUnknownHashPoints: 10,
    noInteractionPoints: 50,
    highMouseRatePoints: 10,
    linearMousePoints: 50,
    focusBlurPositivePoints: 15,
    mouseVelocityPositivePoints: 15,
    velocityVarianceMin: 10,
    velocityVarianceMax: 5000
   },
   knownAudioFingerprints: []
  };
  this.config = deepMerge(this.defaultConfig, options);
  this.suspicionScore = 0;
  this.analysisDetails = [];
  this.envData = {};
  this.canvasFingerprint = null;
  this.webglInfo = null;
  this.audioFingerprint = null;
  this.interactionData = null;
  this.mouseMoves = [];
  this.clickCount = 0;
  this.keydownCount = 0;
  this.focusCount = 0;
  this.blurCount = 0;
  this.interactionPhaseStarted = false;
  this.interactionPhaseFinished = false;
  this.startTime = null;
  this.handlers = {
   onMouseMove: (e) => {
    if (this.mouseMoves.length < 300) {
     this.mouseMoves.push({
      x: e.clientX,
      y: e.clientY,
      t: performance.now()
     });
    }
   },
   onClick: () => {
    this.clickCount++;
   },
   onKeyDown: () => {
    this.keydownCount++;
   },
   onFocus: () => {
    this.focusCount++;
   },
   onBlur: () => {
    this.blurCount++;
   }
  }
 }
 async runImmediateChecks() {
  this.log("Running immediate environment checks...");
  this.collectEnvironmentData();
  this.canvasFingerprint = this.fingerprintCanvas();
  this.webglInfo = this.fingerprintWebGL();
  this.audioFingerprint = await this.fingerprintAudio();
  this.analyzeEnvironment();
  this.log("Immediate checks complete. Partial suspicion score =", this.suspicionScore);
  return {
   partialSuspicionScore: this.suspicionScore,
   analysisDetails: [...this.analysisDetails]
  };
 }
 waitForFirstInteraction() {
  if (this.interactionPhaseStarted) {
   this.log("Interaction phase already started.");
   return false;
  }
  const onFirstInteraction = () => {
   window.removeEventListener("mousemove", onFirstInteraction);
   window.removeEventListener("click", onFirstInteraction);
   window.removeEventListener("keydown", onFirstInteraction);
   this.log("First user interaction detected. Starting behavioral monitoring...");
   this.startInteractionCollection();
  };
  window.addEventListener("mousemove", onFirstInteraction, {
   once: true
  });
  window.addEventListener("click", onFirstInteraction, {
   once: true
  });
  window.addEventListener("keydown", onFirstInteraction, {
   once: true
  });
 }
 startInteractionCollection() {
  this.interactionPhaseStarted = true;
  this.startTime = performance.now();
  window.addEventListener("mousemove", this.handlers.onMouseMove);
  window.addEventListener("click", this.handlers.onClick);
  window.addEventListener("keydown", this.handlers.onKeyDown);
  window.addEventListener("focus", this.handlers.onFocus);
  window.addEventListener("blur", this.handlers.onBlur);
 }
 finishObservationCollection() {
  if (!this.interactionPhaseFinished) {
   window.removeEventListener("mousemove", this.handlers.onMouseMove);
   window.removeEventListener("click", this.handlers.onClick);
   window.removeEventListener("keydown", this.handlers.onKeyDown);
   window.removeEventListener("focus", this.handlers.onFocus);
   window.removeEventListener("blur", this.handlers.onBlur);
   const endTime = performance.now();
   this.interactionData = {
    mouseMoves: this.mouseMoves,
    clickCount: this.clickCount,
    keydownCount: this.keydownCount,
    focusCount: this.focusCount,
    blurCount: this.blurCount,
    observationDuration: this.config.observationDuration,
    startTime: this.startTime,
    endTime
   };
   this.analyzeInteractionData();
   this.interactionPhaseFinished = true;
  }
  return this.getFinalResult();
 }
 getFinalResult() {
  return {
   prediction: this.suspicionScore > this.config.thresholds.suspicionScore,
   suspicionScore: this.suspicionScore,
   analysisDetails: [...this.analysisDetails]
  };
 }
 collectEnvironmentData() {
  const envData = {};
  envData.isWebDriver = !!navigator.webdriver;
  envData.userAgent = navigator.userAgent || "";
  envData.pluginCount = navigator.plugins ? navigator.plugins.length : 0;
  envData.language = navigator.language || "";
  envData.languages = navigator.languages || [];
  const uaLC = envData.userAgent.toLowerCase();
  envData.suspectedHeadlessUA = ["headless", "bot", "crawl", "spider", "phantomjs", "python"].some(sub => uaLC.includes(sub));
  this.envData = envData;
 }
 fingerprintCanvas() {
  try {
   const canvas = document.createElement("canvas");
   const ctx = canvas.getContext("2d");
   ctx.textBaseline = "top";
   ctx.font = "14px 'Arial'";
   ctx.fillStyle = "#f60";
   ctx.fillRect(125, 1, 62, 20);
   ctx.fillStyle = "#069";
   ctx.fillText("BrowserCheck", 2, 15);
   return canvas.toDataURL();
  } catch (e) {
   return "error";
  }
 }
 fingerprintWebGL() {
  let info = {
   supported: false,
   vendor: "",
   renderer: ""
  };
  try {
   const canvas = document.createElement("canvas");
   const gl = canvas.getContext("webgl") || canvas.getContext("experimental-webgl");
   if (gl) {
    info.supported = true;
    const debugInfo = gl.getExtension("WEBGL_debug_renderer_info");
    if (debugInfo) {
     info.vendor = gl.getParameter(debugInfo.UNMASKED_VENDOR_WEBGL);
     info.renderer = gl.getParameter(debugInfo.UNMASKED_RENDERER_WEBGL);
    }
   }
  } catch (e) {}
  return info;
 }
 async fingerprintAudio() {
  const AudioContextClass = window.OfflineAudioContext || window.webkitOfflineAudioContext;
  if (!AudioContextClass) {
   return {
    success: false,
    hash: null,
    error: "OfflineAudioContext not supported"
   };
  }
  try {
   const audioCtx = new AudioContextClass(1, 44100, 44100);
   const oscillator = audioCtx.createOscillator();
   oscillator.type = "triangle";
   oscillator.frequency.value = 440;
   const gainNode = audioCtx.createGain();
   gainNode.gain.value = 1.0;
   oscillator.connect(gainNode);
   gainNode.connect(audioCtx.destination);
   oscillator.start(0);
   const buffer = await audioCtx.startRendering();
   const channelData = buffer.getChannelData(0);
   const hashHex = await this.hashFloat32ArraySHA256(channelData);
   return {
    success: true,
    hash: hashHex,
    error: null
   };
  } catch (err) {
   return {
    success: false,
    hash: null,
    error: String(err)
   };
  }
 }
 async hashFloat32ArraySHA256(floatData) {
  const buffer = new ArrayBuffer(floatData.length * 4);
  const view = new Float32Array(buffer);
  for (let i = 0; i < floatData.length; i++) {
   view[i] = floatData[i];
  }
  const hashBuffer = await crypto.subtle.digest("SHA-256", buffer);
  return bufferToHex(hashBuffer);
 }
 analyzeEnvironment() {
  const c = this.config.thresholds;
  if (this.envData.isWebDriver) {
   this.raiseSuspicion(1, c.webdriverPoints, "navigator.webdriver = true");
  }
  if (this.envData.suspectedHeadlessUA) {
   this.raiseSuspicion(2, c.headlessUAPoints, "Suspicious substring in userAgent");
  }
  if (this.envData.pluginCount === 0) {
   this.raiseSuspicion(3, c.emptyPluginsPoints, "No plugins detected");
  }
  if (!this.envData.language || this.envData.languages.length === 0) {
   this.raiseSuspicion(4, c.emptyLanguagePoints, "Empty navigator.language / languages");
  }
  if (this.canvasFingerprint === "error" || this.canvasFingerprint.length < c.canvasDataMinLength) {
   this.raiseSuspicion(5, c.canvasSuspicionPoints, "Abnormal or error in canvas fingerprint");
  }
  if (!this.webglInfo.supported) {
   this.raiseSuspicion(6, c.webglMissingPoints, "WebGL not supported or not available");
  } else if (this.webglInfo.renderer.toLowerCase().includes("swiftshader")) {
   this.raiseSuspicion(7, c.swiftShaderPoints, "Renderer includes 'SwiftShader'");
  }
  if (!this.audioFingerprint || !this.audioFingerprint.success) {
   this.raiseSuspicion(8, c.audioErrorPoints, `Audio fingerprint error:${this.audioFingerprint?.error}`);
  }
 }
 analyzeInteractionData() {
  const c = this.config.thresholds;
  const data = this.interactionData;
  const totalMoves = data.mouseMoves.length;
  const totalClicks = data.clickCount;
  const totalKeys = data.keydownCount;
  const observationTime = data.endTime - data.startTime;
  const secElapsed = observationTime / 1000;
  this.log(JSON.stringify({
   mouseMoves: this.mouseMoves.length,
   clickCount: this.clickCount,
   keydownCount: this.keydownCount,
   focusCount: this.focusCount,
   blurCount: this.blurCount
  }))
  if (totalMoves < 50) {
   this.raiseSuspicion(101, c.noInteractionPoints, "Less than 50 mouse moves during observation");
  }
  if (totalClicks < 1) {
   this.raiseSuspicion(102, c.noInteractionPoints, "No clicks during observation.");
  }
  if (totalMoves === 0 && totalClicks === 0 && totalKeys === 0) {
   this.raiseSuspicion(10, c.noInteractionPoints, "No interaction during observation window");
  }
  if (secElapsed > 0) {
   const movesPerSecond = totalMoves / secElapsed;
   if (movesPerSecond > 60) {
    this.raiseSuspicion(11, c.highMouseRatePoints, `High mouse rate`, movesPerSecond.toFixed(2));
   }
  }
  if (totalMoves > 1) {
   let distanceCheck = this.analyzeDistances();
   if (distanceCheck.suspicious) {
    this.raiseSuspicion(99, 30, distanceCheck.reason);
   } else {
    this.lowerSuspicion(99, 10, "Mouse Moves Distances look normal");
   }
   let linearCount = 0;
   for (let i = 2; i < totalMoves; i++) {
    const dx1 = data.mouseMoves[i].x - data.mouseMoves[i - 1].x;
    const dy1 = data.mouseMoves[i].y - data.mouseMoves[i - 1].y;
    const dx2 = data.mouseMoves[i - 1].x - data.mouseMoves[i - 2].x;
    const dy2 = data.mouseMoves[i - 1].y - data.mouseMoves[i - 2].y;
    const angle = Math.abs(Math.atan2(dy2, dx2) - Math.atan2(dy1, dx1));
    if (angle < 0.01) {
     linearCount++;
    }
   }
   if (linearCount > totalMoves * 0.7) {
    this.raiseSuspicion(12, c.linearMousePoints, "Mouse movement is suspiciously linear");
   }
  }
  if (data.focusCount > 0 && data.blurCount > 0) {
   this.lowerSuspicion(14, c.focusBlurPositivePoints, "Focus/blur toggles indicate normal usage");
  }
  if (totalMoves > 1) {
   let velocities = [];
   for (let i = 1; i < totalMoves; i++) {
    const dx = data.mouseMoves[i].x - data.mouseMoves[i - 1].x;
    const dy = data.mouseMoves[i].y - data.mouseMoves[i - 1].y;
    const dt = (data.mouseMoves[i].t - data.mouseMoves[i - 1].t) / 1000;
    if (dt > 0) {
     const speed = Math.sqrt(dx * dx + dy * dy) / dt;
     velocities.push(speed);
    }
   }
   if (velocities.length > 3) {
    const avg = velocities.reduce((a, b) => a + b, 0) / velocities.length;
    let variance = 0;
    velocities.forEach(v => {
     variance += (v - avg) * (v - avg);
    });
    variance /= velocities.length;
    if (variance >= c.velocityVarianceMin && variance <= c.velocityVarianceMax) {
     this.lowerSuspicion(15, c.mouseVelocityPositivePoints, `Natural mouse velocity variance`, variance.toFixed(2));
    }
   }
  }
  this.log("Behavioral analysis complete. Current suspicion score =", this.suspicionScore);
 }
 analyzeDistances() {
  const distances = [];
  for (let i = 1; i < this.mouseMoves.length; i++) {
   const dx = this.mouseMoves[i].x - this.mouseMoves[i - 1].x;
   const dy = this.mouseMoves[i].y - this.mouseMoves[i - 1].y;
   const dist = Math.sqrt(dx * dx + dy * dy);
   distances.push(dist);
  }
  if (distances.length === 0) {
   return {
    average: 0,
    variance: 0,
    min: 0,
    max: 0
   };
  }
  const sum = distances.reduce((a, b) => a + b, 0);
  const avg = sum / distances.length;
  let variance = 0;
  distances.forEach(d => {
   variance += (d - avg) * (d - avg);
  });
  variance /= distances.length;
  const minVal = Math.min(...distances);
  const maxVal = Math.max(...distances);
  if (avg > 200) {
   return {
    suspicious: true,
    reason: "Average distance too large"
   };
  }
  if (variance < 1 && avg !== 0) {
   return {
    suspicious: true,
    reason: "Distances are too consistent"
   };
  }
  if (minVal === maxVal && minVal !== 0) {
   return {
    suspicious: true,
    reason: "All distances are identical"
   };
  }
  return {
   suspicious: false,
   reason: "Normal distance pattern"
  };
 }
 getResultMap() {
  let map = {};
  Object.values(this.getFinalResult().analysisDetails).forEach((d) => {
   map[d.id] = d.value || d.points;
  });
  return map;
 }
 raiseSuspicion(id, points, reason, value) {
  this.suspicionScore += points;
  this.analysisDetails.push({
   id,
   type: "raise",
   points,
   reason,
   value
  });
  this.log(`Suspicion+${points}:${reason}${value}`);
 }
 lowerSuspicion(id, points, reason, value) {
  this.suspicionScore -= points;
  this.analysisDetails.push({
   id,
   type: "lower",
   points,
   reason,
   value
  });
  this.log(`Suspicion-${points}:${reason}${value}`);
 }
 log(...args) {
  if (this.config.debug) {
   console.log("[IGBD]", ...args);
  }
 }
}

function deepMerge(target, source) {
 if (source == null || typeof source !== "object") {
  return target;
 }
 Object.keys(source).forEach(key => {
  if (Object.prototype.hasOwnProperty.call(source, key)) {
   if (typeof source[key] === "object" && source[key] !== null && !(source[key] instanceof Array)) {
    if (!target[key]) {
     target[key] = {};
    }
    deepMerge(target[key], source[key]);
   } else {
    target[key] = source[key];
   }
  }
 });
 return target;
}

function bufferToHex(buffer) {
 const byteArray = new Uint8Array(buffer);
 const hexParts = [];
 byteArray.forEach(b => {
  hexParts.push(b.toString(16).padStart(2, "0"));
 });
 return hexParts.join("");
}
document.addEventListener('DOMContentLoaded', async () => {
 const detector = new IGBD();
 detector.runImmediateChecks();
 detector.waitForFirstInteraction();
 window.igbd = detector;
});;
defer(function() {
 window.cookiesConsentApp = new Vue({
  name: 'CookiesBanner',
  el: '#cookies-banner',
  delimiters: ['%%', '%%'],
  data() {
   return {
    visible: true === window.isCookiesConsentAsked,
    showCustomize: false,
    settings: {
     analytics: false,
     marketing: false
    }
   };
  },
  computed: {
   consentApiUrl() {
    if (window.location.host.match(/^(news|www)\.instant-gaming\.com$/)) {
     return 'https://consent-api.instant-gaming.com';
    } else {
     return 'https://consent-api.staging.instant-gaming.com';
    }
   },
  },
  methods: {
   show() {
    this.visible = true;
   },
   acceptAll() {
    this.settings.analytics = true;
    this.settings.marketing = true;
    this.saveSettings();
   },
   rejectAll() {
    this.settings.analytics = false;
    this.settings.marketing = false;
    this.saveSettings();
   },
   saveSettings() {
    this.visible = false;
    window.dataLayer.push({
     event: 'ig_cookies_consent',
     consentMarketingCookies: this.settings.marketing ? 'granted' : 'denied',
     consentAnalyticsCookies: this.settings.analytics ? 'granted' : 'denied',
    });
    postMessageToAppHandler({
     type: 'consent',
     data: {
      marketing: this.settings.marketing ? 'true' : 'false',
      analytics: this.settings.analytics ? 'true' : 'false'
     }
    });
    fetch(this.consentApiUrl, {
     method: 'POST',
     mode: 'cors',
     cache: 'no-cache',
     body: new URLSearchParams({
      lang: window.user.lang || 'en',
      country: window.user.countryCode || 'XX',
      value: JSON.stringify(this.settings),
      version: 1
     })
    });
   }
  }
 });
 window.askCookiesConsent = function() {
  window.cookiesConsentApp.show();
 }
 window.igSetCookiesConsent = function(consentValue) {
  if (consentValue !== 'granted' && consentValue !== 'denied') {
   throw new Error('Consent value must be either granted or denied');
  }
  if (consentValue === 'granted') {
   window.cookiesConsentApp.acceptAll();
  } else {
   window.cookiesConsentApp.rejectAll();
  }
  return true;
 }
});;
window.openLanguagesFooter = function() {
 $.fancybox.open({
  src: '#languages-footer',
  animationDuration: 0,
  touch: false,
  autoFocus: false
 });
};
$(document).ready(function() {
 $('.geo-selected').click(window.openLanguagesFooter);
});;
$(function() {
 const $nav = $('.top-marker'),
  $loginContainer = $('.login-container'),
  $body = $('body');
 let $header = $('.parallax');
 const isPastTopMarker = function() {
  return $nav.length > 0 && $(window).scrollTop() > $nav.offset().top;
 };
 $header.ready(function() {
  $header = $('.parallax');
  $(document).scroll(function() {
   $header.css('top', ($(window).scrollTop() / 4) + 'px').css('bottom', '-' + ($(window).scrollTop() / 4) + 'px');
   $body.toggleClass('scrolled', isPastTopMarker());
  });
 });
 headerHeightCallback = function() {
  const $burgerMenu = $loginContainer.find('.panel ul'),
   scrollTop = $(window).scrollTop();
  if ($burgerMenu.length > 0 && ($burgerMenu.outerHeight() + $burgerMenu.offset().top - scrollTop) > window.innerHeight) {
   $burgerMenu.css('height', window.innerHeight - $burgerMenu.offset().top + scrollTop - 30).css('overflow', 'auto');
  }
 };
 const resetHeaderHeight = function() {
  $loginContainer.find('.panel ul').css('height', 'auto').css('overflow', 'initial');
 };
 $(window).resize(function() {
  resetHeaderHeight();
  setTimeout(headerHeightCallback, 100);
 });
 if (isPastTopMarker()) {
  $body.addClass('scrolled');
 }
 $loginContainer.click(function(e) {
  const target = e.target;
  const isBurgerIcon = target.classList.contains('burger');
  if (('A' === target.nodeName && !isBurgerIcon) || $(target).closest('a').length > 0) {
   closeLoginMenu();
   return;
  }
  if ('A' !== target.nodeName || isBurgerIcon) {
   e.preventDefault();
  }
  $(this).toggleClass('active');
  if ($(this).hasClass('active')) {
   enableMenuClickOutside();
  } else {
   disableMenuClickOutside();
  }
  headerHeightCallback();
 });
 let menuClickHandler = null;
 const enableMenuClickOutside = function() {
  if (menuClickHandler) {
   return;
  }
  menuClickHandler = function(e) {
   if (!e.target.closest('.login-container')) {
    e.stopPropagation();
    e.preventDefault();
    closeLoginMenu();
   }
  };
  document.addEventListener('click', menuClickHandler, true);
 };
 const disableMenuClickOutside = function() {
  if (menuClickHandler) {
   document.removeEventListener('click', menuClickHandler, true);
   menuClickHandler = null;
  }
 };
 const closeLoginMenu = function() {
  const $activeLoginContainer = $('.login-container.active');
  if (0 === $activeLoginContainer.length) {
   return;
  }
  $activeLoginContainer.removeClass('active');
  $activeLoginContainer.removeClass('back');
  resetHeaderHeight();
  disableMenuClickOutside();
 };
 $loginContainer.mouseleave(function() {
  if (window.isMobile) {
   return;
  }
  closeLoginMenu();
 });
 if ($body.hasClass('neon')) {
  $('.neon-toggle').addClass('checked');
 } else {
  $('.neon-toggle').removeClass('checked');
 }
 $('.switch-theme').click(function() {
  $body.toggleClass('neon');
  $('.neon-toggle').toggleClass('checked');
  $.ajax({
   url: window.location.origin + '/' + window.user.lang + '/',
   type: 'POST',
   data: {
    process: $body.hasClass('neon') ? 'set-cookie-neon' : 'remove-cookie-neon',
    usid: $('meta[name=ig-usid]').attr('content')
   },
   dataType: 'JSON'
  });
  return false;
 });
 $(document).on('click', '#partner-menu-qrcode, #affiliation-link .icon-qrcode', function(event) {
  event.preventDefault();
  const $this = $(this);
  $.fancybox.open({
   src: '#qrcode-share',
   baseClass: 'fancybox-popin',
   animationDuration: 0,
   touch: false,
   autoFocus: false,
   afterLoad: () => {
    let affiliateLink = null;
    if (undefined !== $this.data('link')) {
     affiliateLink = $this.data('link')
    }
    window.qrcode_share.generateQrcode(affiliateLink);
   }
  });
 }).on('click', '#qrcode-share .icon-copy', function() {
  const $this = $(this);
  let link = $this.prev();
  link.addClass('copied');
  navigator.clipboard.writeText($this.data('url'));
  setTimeout(function() {
   link.removeClass('copied');
  }, 500);
 });
 if ($body.hasClass('no-autoplay')) {
  $('.autoplay-toggle').removeClass('checked');
 } else {
  $('.autoplay-toggle').addClass('checked');
 }
 $('.autoplay-videos').click(function() {
  $body.toggleClass('no-autoplay');
  $('.autoplay-toggle').toggleClass('checked');
  if ($body.hasClass('no-autoplay')) {
   $.cookie('no_autoplay', 1, {
    path: '/',
    expires: 365
   });
  } else {
   $.removeCookie('no_autoplay', {
    path: '/'
   });
  }
  return false;
 });
 $('body:not(.no-autoplay) .listing-items .cover').on({
  mouseenter: function() {
   storeAndRemoveTitle($(this));
  },
  mouseleave: function() {
   restoreTitleFromData($(this));
  }
 });
});;
(function() {
 function init() {
  const banner = document.querySelector('.recap-banner-top');
  if (!banner) {
   return;
  }
  let frame = null;
  banner.addEventListener('pointermove', function(event) {
   if ('touch' === event.pointerType) {
    return;
   }
   banner.classList.add('is-hovered');
   const rect = banner.getBoundingClientRect();
   const x = (event.clientX - rect.left) / rect.width;
   const y = (event.clientY - rect.top) / rect.height;
   cancelAnimationFrame(frame);
   frame = requestAnimationFrame(function() {
    banner.style.setProperty('--pointer-x', (x * 100) + '%');
    banner.style.setProperty('--pointer-y', (y * 100) + '%');
   });
  });
  banner.addEventListener('pointerleave', function() {
   cancelAnimationFrame(frame);
   banner.classList.remove('is-hovered');
   banner.style.removeProperty('--pointer-x');
   banner.style.removeProperty('--pointer-y');
  });
 }
 if ('loading' === document.readyState) {
  document.addEventListener('DOMContentLoaded', init);
 } else {
  defer(init);
 }
})();;
var isSubmitting = false;
const recaptchaSiteKey = '6LcAtSoUAAAAAPGaTTvQstuQa4RwcuPVYMdNUxt6';

function handleSuccessfullLogin(response) {
 if (window.after_signup_url) {
  let url = new URL(window.after_signup_url);
  if (response.sso_token) {
   url.searchParams.set('sso_token', response.sso_token);
  }
  window.location = url.toString();
 } else if (window.after_signup_callback) {
  window.after_signup_callback(response);
 } else {
  window.location.reload();
 }
}
$(function() {
 if (window.show2FA) {
  setLoginFieldsRequiredProperty(false);
  displayTwoFactorField();
 }
 let isRegisterCaptchaInit = false;
 $('#loginbox-register .manual').click(function() {
  if (!isRegisterCaptchaInit && typeof grecaptcha != 'undefined') {
   isRegisterCaptchaInit = true;
   $('#ajax-register-btn').data('recaptcha-id', grecaptcha.render('ajax-register-btn', {
    'sitekey': recaptchaSiteKey,
    'callback': registerFormSubmit
   }));
  }
  $('.already').toggleClass('inactive');
  $('.login-button').toggleClass('inactive');
  $('.create').toggleClass('active');
  if ($('.create').hasClass('active')) {
   $('.create .selectable2.manual').each(function() {
    initSelect2($(this));
   });
  }
  $('.wallpaper').toggleClass('inactive');
  $('.register').toggleClass('wide');
  return false;
 });
 $(document).on('focus', '.ig-login-email', function() {
  if (!this.has_type) this.value = '';
 }).on('blur', '.ig-login-email', function() {
  if (!this.value) this.value = 'Email';
  else this.has_type = true;
 });
 $(document).on('focus', '.ig-login-pass', function() {
  if (!this.has_type) this.value = '';
 }).on('blur', '.ig-login-pass', function() {
  if (this.value) {
   this.has_type = true;
  }
 });
 $(document).on('keyup', '#loginbox-register .ig-login-email,#loginbox-register .ig-login-pass', function() {
  var $form = $(this).closest('.ig-loginbox-wrapper');
  if ($form.find('.ig-login-email').val() != '' && $form.find('.ig-login-email').val() != 'Email' && $form.find('.ig-login-pass').val().length > 4 && $form.find('.ig-login-pass').val() != '*********') {
   $('#ig-productbuy-login .ig-login-input-ok').addClass('validated');
  } else {
   $('#ig-productbuy-login .ig-login-input-ok').removeClass('validated');
  }
 });
 $('.ig-logout-submit').click(function() {
  $("#ig-logout-form").submit();
  return false;
 });
 $(document).on('click', '#loginbox-register .signin-btn-fb', function() {
  const postUrl = $(this).attr('href');
  registerWithFacebook(postUrl, function(response) {
   trackLogin('facebook login', response.is_new_user, function() {
    handleSuccessfullLogin(response);
   });
  });
  return false;
 });
 $(document).on('keyup', '#two-factor-auth-code', function(e) {
  if (/^[0-9]$/i.test(e.key) && this.value.length >= 6) {
   $('#login-submit-2fa').addClass('disabled').click();
  }
 });
 $(document).on('click', '#two-factor-auth-back', function() {
  $('.already').toggleClass('inactive');
  $('.two-factor-auth').toggleClass('active');
  $('.wallpaper').toggleClass('inactive');
  $('#two-factor-auth-code').removeAttr('required').val('');
  setLoginFieldsRequiredProperty(true);
  resetRecaptcha();
 })
 $(document).on('click', '#loginbox-register .signin-btn-google', function() {
  var postUrl = $(this).attr('href');
  registerWithGoogle(postUrl, function(response) {
   trackLogin('google login', response.is_new_user, function() {
    handleSuccessfullLogin(response);
   });
  });
  return false;
 });

 function handleAppleSignInAjaxResponse(data) {
  if (data.need_email) {
   let email = prompt(data.need_email);
   if (email) {
    $.ajax({
     url: '/' + $('html').attr('lang') + '/sign-in/apple/',
     method: 'POST',
     data: {
      confirm_email: email,
      usid: $('meta[name=ig-usid]').attr('content')
     },
     dataType: 'json',
     success: handleAppleSignInAjaxResponse
    });
   }
  } else if ('two-factor auth' === data.redirect) {
   setLoginFieldsRequiredProperty(false);
   displayTwoFactorField();
  } else if (data.success && data.isAuthenticated) {
   trackLogin('Apple', data.isRegistered, function() {
    handleSuccessfullLogin(data);
   });
  } else if (!data.success) {
   window.igPopin.showWarning({
    message: data.error
   });
  }
 }
 document.addEventListener('AppleIDSignInOnSuccess', (data) => {
  if (window.user.isAuthenticated) {
   return;
  }
  $.ajax({
   url: '/' + $('html').attr('lang') + '/sign-in/apple/',
   method: 'POST',
   data: {
    usid: $('meta[name=ig-usid]').attr('content'),
    code: data.detail.authorization.code,
    state: data.detail.authorization.state,
    firstname: 'user' in data.detail && 'name' in data.detail.user ? data.detail.user.name.firstName : null,
    lastname: 'user' in data.detail && 'name' in data.detail.user ? data.detail.user.name.lastName : null
   },
   dataType: 'json',
   success: handleAppleSignInAjaxResponse
  });
 });
 document.addEventListener('AppleIDSignInOnFailure', (error) => {
  if (window.console) {
   console.log('ERROR', error);
  }
 });
 $(document).on('click', '#loginbox-register .signin-btn-apple', function() {
  if (window.isIOS && (window.isUAGIGNews || (window.isUAGIG && checkMobileAppVersion(11)))) {
   postMessageToAppHandler({
    type: 'login_apple',
    data: {}
   });
  } else {
   AppleID.auth.signIn().catch(function(error) {
    console.log('ERROR', error);
   });
  }
  return false;
 });
 $(document).on('click', '#loginbox-register .signin-btn-discord', function() {
  window.location = '/user/connect/discord?context=register&guest=1&redirect_to=' + encodeURIComponent($(this).data('redirect'));
  return false;
 });
 $('#ig-consent-form input[type=checkbox]').on('change', function() {
  const isEveryConsentChecked = $('#ig-consent-form input[type=checkbox]:not(:checked)').length === 0;
  $('#ig-register-button').toggleClass('disabled', !isEveryConsentChecked).prop('disabled', !isEveryConsentChecked);
 });
 $('#ig-consent-form').submit(function() {
  $.ajax({
   url: $(this).attr('action'),
   method: 'POST',
   data: $(this).serialize(),
   dataType: 'json',
   success: function(data) {
    if (data.success) {
     $.fancybox.close();
    } else {
     window.igPopin.showWarning({
      message: data.errorMessage
     });
    }
   }
  });
  return false;
 });
 if ($('.ig-login-links').length > 0) {
  $('.ig-loginbox-wrapper,.ig-login-content').mouseover(function() {
   $('.ig-loginbox-wrapper,.ig-login-content').unbind('mouseover');
  });
 }
});

function trackLogin(login_option, is_new_user, callback) {
 if (window.google_tag_manager) {
  dataLayer.push({
   'event': is_new_user ? 'eeSignup' : 'eeLogin',
   'method': login_option,
   'eventCallback': function(containerId) {
    if (containerId && containerId.indexOf("GTM-") !== 0) return;
    if (typeof callback == 'function') {
     callback();
    }
   },
   'eventTimeout': 1000
  });
 } else if (callback && typeof callback == 'function') {
  callback();
 }
}
async function getNonce() {
 return new Promise(function(resolve, error) {
  let baseNonce = Math.floor(Math.random() * 10000000) * 2;
  if (!window.igbd) {
   resolve(baseNonce);
  } else {
   let result = window.igbd.finishObservationCollection();
   resolve(baseNonce + (result.prediction ? 1 : 0));
  }
 });
}

function loginSubmit(formName = null) {
 let $form = $('form.ig-login-form');
 if ('2fa' === formName) {
  if (isSubmitting) {
   return false;
  }
  $form = $('form.ig-2fa-form');
 }
 if (!$form.get(0).checkValidity || $form.get(0).checkValidity()) {
  isSubmitting = true;
  getNonce().then(nonce => {
   $.ajax({
    url: $form.attr('action'),
    method: 'POST',
    data: $form.serialize(),
    dataType: 'JSON',
    headers: {
     'X-IG-NONCE': nonce
    },
    success: function(response) {
     if (!response.success && response.csrf_error) {
      window.igPopin.showWarning({
       message: 'Your session has expired. Please try again.',
       onClose: function() {
        const url = new URL(window.location.href);
        url.searchParams.set('showLoginBox', 'true');
        window.location.replace(url.toString());
       }
      });
      return false;
     }
     if (response.error) {
      window.igPopin.showWarning({
       message: response.error,
       onClose: function() {
        if ('type' in response && 'mobile' === response.type) {
         window.location.reload();
         return;
        }
        if ($('#two-factor-auth-code').is(':visible')) {
         $('#two-factor-auth-code').val('').focus();
        }
        if (response.warning) {
         Vue.nextTick(() => {
          window.igPopin.showWarning({
           message: response.warning
          });
         });
        }
       }
      });
     } else if ('two-factor auth' === response.redirect) {
      displayTwoFactorField();
      const $twoFaForm = $("form.ig-2fa-form");
      $twoFaForm.find("input[name=email]").val($("form.ig-login-form input[name=email]").val());
      $twoFaForm.find("input[name=password]").val($("form.ig-login-form input[name=password]").val());
      if (response.recaptcha_token) {
       let $tokenField = $twoFaForm.find("input[name=recaptcha_token]");
       if (!$tokenField.length) {
        $tokenField = $('<input type="hidden" name="recaptcha_token">').appendTo($twoFaForm);
       }
       $tokenField.val(response.recaptcha_token);
      }
      isSubmitting = false;
     } else {
      if (response.usid) {
       $('meta[name=ig-usid]').attr('content', response.usid);
      }
      trackLogin('Email', false, function() {
       handleSuccessfullLogin(response);
      });
     }
    },
    error: function(xhr, errorstr) {
     if (!$('body.is-env-dev').length) {
      const rollbarCallback = function() {
       const formData = new FormData($form[0]);
       formData.delete('password');
       Rollbar.info(new Error('Cannot authenticate user'), {
        data: Array.from(formData.entries()),
        response: xhr.responseText
       }, function() {
        if (errorstr == 'parsererror' && xhr.status == 200) {
         window.igPopin.showWarning({
          message: 'Unexpected error, please retry or contact the customer support',
          onClose: function() {
           window.location.reload();
          }
         });
        }
       });
      };
      if (typeof Rollbar === 'undefined') {
       const rollbarConfig = {
        canCapture: false
       };
       $.getScript('/themes/igv2/js/rollbar.js').done(rollbarCallback);
      } else {
       rollbarCallback();
      }
     } else {
      alert('Error when parsing the AJAX response, see console errors');
      console.error(new Error('Error when parsing the AJAX user authentication response'), xhr);
     }
    },
    complete: function() {
     $('#login-submit-2fa').removeClass('disabled');
     isSubmitting = false;
     resetRecaptcha();
    }
   });
  });
  return false;
 }
 resetRecaptcha();
 return false;
}
let isAuthRecaptchaInit = false;

function onRecaptchaCallback() {
 isAuthRecaptchaInit = true;
 $('#login-submit').data('recaptcha-id', grecaptcha.render('login-submit', {
  'sitekey': recaptchaSiteKey,
  'callback': loginSubmit
 }));
}

function showRegister(after_signup_action, modal, additional_params) {
 loadGsiScript().catch(function() {});
 loadAppleIdScript();
 loadFbSdk();
 loadFbAnalytics();
 if (!window.grecaptcha && $('button.g-recaptcha').length > 0) {
  $.getScript("https://www.google.com/recaptcha/api.js?onload=onRecaptchaCallback&render=explicit");
 } else if (window.grecaptcha && $('button.g-recaptcha').length > 0 && !isAuthRecaptchaInit) {
  onRecaptchaCallback();
 }
 if (typeof(after_signup_action) == 'function') {
  window.after_signup_callback = after_signup_action;
 } else {
  window.after_signup_url = after_signup_action;
 }
 if ($('#loginbox-register').length > 0) {
  $('#loginbox-register').data('gtmtracking', additional_params && additional_params.gtm_tracking ? true : null);
  $('#ig-loginbox-contactdetails').toggle(additional_params && additional_params.contact == 1 ? true : false);
  $('.loginbox-register').addClass('open');
  let beforeClose = null;
  if (!window.user.isAuthenticated && additional_params && 'closeRedirection' in additional_params) {
   beforeClose = function() {
    window.location = additional_params.closeRedirection;
    return false;
   }
  }
  let options = {
   src: '#loginbox-register',
   animationDuration: 0,
   touch: false,
   autoFocus: false,
   beforeClose: beforeClose,
   baseClass: "fancybox-login",
   afterClose() {
    if (window.passkeyLoginApp) {
     window.passkeyLoginApp.cancelConditionalLogin();
    }
    const $registerContainer = $('.register');
    if ($registerContainer.hasClass('wide')) {
     $('.already').toggleClass('inactive');
     $('.create').toggleClass('active');
     $('.wallpaper').toggleClass('inactive');
     $registerContainer.removeClass('wide');
    }
   }
  };
  if (true == modal) {
   options['buttons'] = [];
   options['modal'] = true;
  }
  $.fancybox.open(options);
  if (window.passkeyLoginApp && window.passkeyLoginApp.isPasskeySupported()) {
   window.passkeyLoginApp.startConditionalLogin();
  }
 }
 return false;
}

function registerWithFacebook(postUrl, callback) {
 if (window.isUAG) {
  postMessageToAppHandler({
   type: 'login_facebook',
   data: {},
   redirect_url: window.loginOriginUrl || ''
  });
 }
 if (!window.FB) {
  window.igPopin.showWarning({
   message: 'You have an extension that prevents Facebook Javascript from running. If you want to use Facebook connect, please disable this extension (Adblock, ABP or Firefox too strong privacy settings...).',
  });
  return false;
 }
 FB.login(function(response) {
  if (response.authResponse) {
   let user = {
    action: 'register',
    process: 'registerFromFacebook',
    usid: $('meta[name=ig-usid]').attr('content')
   };
   getNonce().then(nonce => {
    $.ajax({
     url: postUrl,
     method: 'POST',
     headers: {
      'X-IG-NONCE': nonce
     },
     data: user,
     dataType: 'json',
     success: function(response) {
      if (response.need_email) {
       var email = prompt(response.need_email);
       if (email) {
        $.ajax({
         url: postUrl,
         method: 'POST',
         headers: {
          'X-IG-NONCE': nonce
         },
         data: {
          action: 'register',
          process: 'registerFromFacebook',
          confirm_email: email,
          country: user.country,
          city: user.city,
          did: null,
          usid: $('meta[name=ig-usid]').attr('content')
         },
         dataType: 'json',
         success: function(response_step2) {
          if (response_step2.error) {
           window.igPopin.showWarning({
            message: response_step2.error
           });
           return false;
          } else if (response_step2.need_activation) {
           window.igPopin.showSuccess({
            message: response_step2.message
           });
           return false;
          } else {
           trackLogin('Facebook', response_step2.is_new_user);
           callback(response_step2);
          }
         }
        });
       }
      } else if (response.error) {
       window.igPopin.showWarning({
        message: response.error
       });
       return false;
      } else if ('two-factor auth' === response.redirect) {
       setLoginFieldsRequiredProperty(false);
       displayTwoFactorField();
      } else {
       trackLogin('Facebook', response.is_new_user);
       callback(response);
      }
     }
    });
   });
  }
 }, {
  scope: 'email,user_location,user_birthday'
 });
 return false;
}

function initGSI() {
 window.gsi = google.accounts.oauth2.initTokenClient({
  client_id: $('meta[name="google-signin-clientid"]').attr('content'),
  scope: "openid profile email",
  ux_mode: 'popup',
  callback: function(response) {
   if (response && response.access_token) {
    getNonce().then(nonce => {
     $.ajax({
      url: window.gsi.IgParams.postUrl,
      method: 'POST',
      headers: {
       'X-IG-NONCE': nonce
      },
      data: {
       action: 'register',
       process: 'registerFromGoogle',
       access_token: response.access_token,
       did: (window.bxgraph && window.bxgraph.info ? (window.bxgraph.info.tor ? 'TOR' : window.bxgraph.IDs.deviceID) : null),
       usid: $('meta[name=ig-usid]').attr('content')
      },
      dataType: 'json',
      success: function(response) {
       if (response.error) {
        window.igPopin.showWarning({
         message: response.error
        });
       } else if ('two-factor auth' === response.redirect) {
        setLoginFieldsRequiredProperty(false);
        displayTwoFactorField();
       } else {
        trackLogin('Google', response.is_new_user);
        window.gsi.IgParams.callback(response);
       }
      }
     });
    });
   }
  }
 });
}

function registerWithGoogle(postUrl, callback) {
 if (window.isUAG) {
  postMessageToAppHandler({
   type: 'login_google',
   data: {},
   redirect_url: window.loginOriginUrl || ''
  });
  return true;
 }
 if (window.gsi) {
  window.gsi.IgParams = {
   postUrl: postUrl,
   callback: callback
  };
  window.gsi.requestAccessToken();
  return;
 }
 loadGsiScript().then(function() {
  window.gsi.IgParams = {
   postUrl: postUrl,
   callback: callback
  };
  window.gsi.requestAccessToken();
 }).catch(function() {
  window.igPopin.showWarning({
   message: window.langs.signInError
  });
 });
}

function loadGsiScript() {
 if (window.gsi) {
  return Promise.resolve();
 }
 return window.loadScript('https://accounts.google.com/gsi/client').then(initGSI);
}
let appleIdInit = null;

function loadAppleIdScript() {
 if (!window.IG_APPLE_INIT || null !== appleIdInit) {
  return;
 }
 appleIdInit = Promise.all([window.loadScript('https://appleid.cdn-apple.com/appleauth/static/jsapi/appleid/1/en_US/appleid.auth.js'), preLogin()]).then(function(results) {
  window.IG_APPLE_INIT.state = results[1].appleSignInState;
  window.IG_APPLE_INIT.nonce = $('meta[name=ig-usid]').attr('content');
  AppleID.auth.init(window.IG_APPLE_INIT);
 }).catch(function() {
  appleIdInit = null;
 });
}

function loadFbSdk() {
 window.fbAsyncInit = function() {
  FB.init({
   appId: $('meta[property="fb:app_id"]').attr('content'),
   xfbml: true,
   cookie: true,
   version: 'v12.0'
  });
 };
 (function(d, s, id) {
  var js, fjs = d.getElementsByTagName(s)[0];
  if (d.getElementById(id)) return;
  js = d.createElement(s);
  js.id = id;
  js.src = "//connect.facebook.net/" + (window.user && window.user.locale ? window.user.locale : 'en_US') + "/sdk.js";
  fjs.parentNode.insertBefore(js, fjs);
 }(document, 'script', 'facebook-jssdk'));
}
let preLoginRequest = null;

function preLogin() {
 if (null === preLoginRequest) {
  preLoginRequest = new Promise(function(resolve, reject) {
   $.post({
    url: '/' + $('html').attr('lang') + '/',
    data: {
     usid: $('meta[name=ig-usid]').attr('content'),
     process: 'prelogin'
    },
    dataType: 'json',
    success: function(response) {
     if (response.success == false && response.csrf_error == true) {
      window.location.href = window.location.href + '?showLoginBox=true';
      reject(new Error('prelogin csrf error'));
      return;
     }
     resolve(response);
    },
    error: function() {
     preLoginRequest = null;
     reject(new Error('prelogin failed'));
    }
   });
  });
 }
 return preLoginRequest;
}

function loadFbAnalytics() {
 if (document.getElementById('fba.js') == null && !window.fba) {
  preLogin().then(function(response) {
   if (!response.xl || document.getElementById('fba.js') != null) {
    return;
   }
   const subdomain = window.location.hostname.toLowerCase().split('.').slice(0, -2).join('.');
   if (subdomain === '') {
    return;
   }
   const script = document.createElement('script');
   script.type = 'text/javascript';
   script.setAttribute('id', 'fba.js');
   let url = "https://" + subdomain + ".fb-analytics.com/";
   url += "?xl=" + response.xl;
   if (navigator.webdriver) {
    url += "&xd=1";
   }
   script.src = url;
   script.async = true;
   document.getElementsByTagName("head")[0].appendChild(script);
  }).catch(function() {});
 }
}

function showBlackBubble(text) {
 const $body = $('body');
 let $bubbleContainer = $('#bubbleContainer');
 if ($bubbleContainer.length === 0 && $('.region-select.bottom-select').length === 0 && !$body.hasClass('side-panel-open')) {
  $bubbleContainer = $('<div id="bubbleContainer" class="bubble-container">').appendTo('body');
 }
 const $bubble = $('<div class="bubble" style="display: none">').html(text).appendTo($bubbleContainer).fadeIn();
 setTimeout(function() {
  $bubble.fadeOut();
 }, 10000);
}

function postMessageToAppHandler(message) {
 if (window.webkit && window.webkit.messageHandlers && window.webkit.messageHandlers.IGABridge) {
  window.webkit.messageHandlers.IGABridge.postMessage(message);
 } else if (window.IGABridge !== undefined) {
  window.IGABridge.sendMessage(JSON.stringify(message));
 }
}

function resetRecaptcha() {
 if (typeof grecaptcha != 'undefined') {
  grecaptcha.reset($('#login-submit').data('recaptcha-id'));
 }
}

function displayTwoFactorField() {
 $('.already').toggleClass('inactive');
 $('.two-factor-auth').toggleClass('active');
 $('#two-factor-auth-code').attr('required', '').focus();
}

function setLoginFieldsRequiredProperty(value) {
 $('#login-email').prop('required', value);
 $('#login-password').prop('required', value);
}

function checkMobileAppVersion(requiredVersion, showPopup = true) {
 const uagMajorVersion = navigator.userAgent ? parseInt(navigator.userAgent.match(/(\d+)(\.\d+)+/)[1]) : 0;
 if (uagMajorVersion < requiredVersion) {
  if (showPopup) {
   window.igPopin.showWarning({
    message: window.langs.uagUpdateAppleSignIn,
    onClose: function(a, b, event) {
     if ($(event.target).hasClass('button')) {
      window.location = window.isIOS ? 'itms-apps://itunes.apple.com/app/id1199040135' : 'market://details?id=com.instantgaming.android';
     }
    }
   });
  }
  return false;
 }
 return true;
}
/*!
 * jQuery OAuth via popup window plugin
 *
 * @author  Nobu Funaki @nobuf
 *
 * Dual licensed under the MIT and GPL licenses:
 *   http://www.opensource.org/licenses/mit-license.php
 *   http://www.gnu.org/licenses/gpl.html
 */
(function($) {
 $.oauthpopup = function(options) {
  if (!options || !options.path) {
   throw new Error("options.path must not be empty");
  }
  options = $.extend({
   windowName: 'ConnectWithOAuth',
   windowOptions: 'location=0,status=0,width=800,height=400',
   callback: function() {
    window.location.reload();
   }
  }, options);
  var oauthWindow = window.open(options.path, options.windowName, options.windowOptions);
  if (oauthWindow) {
   var oauthInterval = window.setInterval(function() {
    if (oauthWindow.closed) {
     window.clearInterval(oauthInterval);
     options.callback();
    }
   }, 1000);
  }
 };
 $.fn.oauthpopup = function(options) {
  $this = $(this);
  $this.click($.oauthpopup.bind(this, options));
 };
})(jQuery);
(function($) {
 $.fn.pulse = function(options) {
  var options = $.extend({
   times: 3,
   duration: 1000
  }, options);
  var period = function(callback) {
   $(this).animate({
    opacity: 0
   }, options.duration, function() {
    $(this).animate({
     opacity: 1
    }, options.duration, callback);
   });
  };
  return this.each(function() {
   var i = +options.times,
    self = this,
    repeat = function() {
     --i && period.call(self, repeat)
    };
   period.call(this, repeat);
  });
 };
})(jQuery);
if (typeof String.prototype.trim !== 'function') {
 String.prototype.trim = function() {
  return this.replace(/^\s+|\s+$/g, '');
 }
}
$(function() {
 $(document).on('click', '.ig-show-loginbox', function() {
  var additional_params = null;
  if ($(this).hasClass('ig-contact-btn')) additional_params = {
   contact: 1
  };
  var href = $(this).attr('href') && $(this).attr('href') != '#' ? $(this).attr('href') : null;
  showRegister(href, false, additional_params);
  return false;
 });
 if (window.document.referrer && window.document.referrer != window.location.href) $('#ig-responsive-back').addClass('show');
 $('#footer-email').text($('#footer-email').text().split('@').reverse().join('@'));
});
if (window.console) {
 console.log("%cWarning!", "color: red; font-size: x-large");
 console.log("%cThis is a browser feature intended for developers. If someone told you to copy-paste something here to get free games or discount, it is a scam and may give them access to your account.", "font-size: large");
};
(function() {
 'use strict';
 let conditionalAbortController = null;
 window.passkeyLoginApp = new Vue({
  name: 'PasskeyLogin',
  template: '<span></span>',
  methods: {
   isPasskeySupported() {
    return !!(window.PublicKeyCredential && typeof window.PublicKeyCredential.parseRequestOptionsFromJSON === 'function' && typeof window.PublicKeyCredential.parseCreationOptionsFromJSON === 'function' && navigator.credentials && typeof navigator.credentials.get === 'function' && typeof navigator.credentials.create === 'function');
   },
   getPostUrl() {
    return $('form.ig-login-form').attr('action') || ('/' + $('html').attr('lang') + '/');
   },
   getUsid() {
    return $('meta[name=ig-usid]').attr('content');
   },
   showError(message) {
    if (window.igPopin) {
     window.igPopin.showWarning({
      message: message
     });
    }
   },
   bufferToBase64Url(buffer) {
    const bytes = new Uint8Array(buffer);
    let binary = '';
    for (let i = 0; i < bytes.length; i++) {
     binary += String.fromCharCode(bytes[i]);
    }
    return window.btoa(binary).replace(/\+/g, '-').replace(/\//g, '_').replace(/=+$/, '');
   },
   serializeCredential(credential) {
    const response = credential.response;
    const json = {
     id: credential.id,
     rawId: this.bufferToBase64Url(credential.rawId),
     type: credential.type,
     clientExtensionResults: typeof credential.getClientExtensionResults === 'function' ? credential.getClientExtensionResults() : {},
     response: {
      clientDataJSON: this.bufferToBase64Url(response.clientDataJSON)
     }
    };
    if (credential.authenticatorAttachment) {
     json.authenticatorAttachment = credential.authenticatorAttachment;
    }
    if (response.authenticatorData) {
     json.response.authenticatorData = this.bufferToBase64Url(response.authenticatorData);
    }
    if (response.signature) {
     json.response.signature = this.bufferToBase64Url(response.signature);
    }
    if (response.userHandle) {
     json.response.userHandle = this.bufferToBase64Url(response.userHandle);
    }
    if (response.attestationObject) {
     json.response.attestationObject = this.bufferToBase64Url(response.attestationObject);
    }
    if (typeof response.getTransports === 'function') {
     json.response.transports = response.getTransports() || [];
    }
    return json;
   },
   cancelConditionalLogin() {
    if (conditionalAbortController) {
     conditionalAbortController.abort();
     conditionalAbortController = null;
    }
   },
   startConditionalLogin() {
    if (!this.isPasskeySupported() || conditionalAbortController !== null || $('form.ig-login-form').length === 0 || typeof window.PublicKeyCredential.isConditionalMediationAvailable !== 'function') {
     return;
    }
    const self = this;
    window.PublicKeyCredential.isConditionalMediationAvailable().then(function(isAvailable) {
     if (!isAvailable || conditionalAbortController !== null) {
      return;
     }
     conditionalAbortController = new AbortController();
     self.loginWithPasskey('conditional', conditionalAbortController);
    });
   },
   async loginWithPasskey(mediation, abortController) {
    try {
     const optionsResponse = await $.ajax({
      url: this.getPostUrl(),
      method: 'POST',
      dataType: 'JSON',
      data: {
       process: 'passkey_options',
       usid: this.getUsid()
      }
     });
     if (!optionsResponse || !optionsResponse.success) {
      if (mediation !== 'conditional') {
       this.showError(window.passkeyGenericError);
      }
      return;
     }
     const getOptions = {
      publicKey: window.PublicKeyCredential.parseRequestOptionsFromJSON(optionsResponse.options)
     };
     if (mediation === 'conditional') {
      getOptions.mediation = 'conditional';
     }
     if (abortController) {
      getOptions.signal = abortController.signal;
     }
     const credential = await navigator.credentials.get(getOptions);
     if (!credential) {
      return;
     }
     this.handleAssertionResponse(await this.verifyAssertion(credential));
    } catch (error) {
     if (error && (error.name === 'AbortError' || error.name === 'NotAllowedError')) {
      return;
     }
     if (mediation !== 'conditional') {
      this.showError(window.passkeyGenericError);
     }
    } finally {
     if (mediation === 'conditional') {
      conditionalAbortController = null;
     }
    }
   },
   verifyAssertion(credential) {
    return $.ajax({
     url: this.getPostUrl(),
     method: 'POST',
     dataType: 'JSON',
     data: {
      process: 'passkey_login',
      usid: this.getUsid(),
      credential: JSON.stringify(this.serializeCredential(credential))
     }
    });
   },
   handleAssertionResponse(response) {
    if (!response || !response.success) {
     this.showError((response && response.error) || window.passkeyGenericError);
     return;
    }
    if (response.usid) {
     $('meta[name=ig-usid]').attr('content', response.usid);
    }
    trackLogin('Passkey', false, function() {
     handleSuccessfullLogin(response);
    });
   },
   showEnrollModal() {
    if (!this.isPasskeySupported() || $('#passkey-enroll-popin').length === 0) {
     return;
    }
    const self = this;
    $(document).off('click.passkeyEnroll');
    $(document).on('click.passkeyEnroll', '#passkey-enroll-create', function() {
     $.fancybox.close();
     self.enrollPasskey();
     return false;
    });
    $(document).on('click.passkeyEnroll', '#passkey-enroll-never', function() {
     document.cookie = 'passkey_enroll_dismissed=1; max-age=' + (60 * 60 * 24 * 365) + '; path=/; secure; samesite=Lax';
     $.fancybox.close();
     return false;
    });
    window.igPopin.show({
     id: 'passkey-enroll-popin',
     iconName: 'secure',
     baseClass: 'passkey-enroll-popin',
     title: window.passkeyEnrollLang.title,
     withConfirmButton: false
    });
   },
   async enrollPasskey() {
    const lang = window.passkeyEnrollLang || {};
    const enrollUrl = window.location.href.split('#')[0];
    this.cancelConditionalLogin();
    try {
     const optionsResponse = await $.ajax({
      url: enrollUrl,
      method: 'POST',
      dataType: 'JSON',
      data: {
       process: 'passkey_enroll_options',
       usid: this.getUsid()
      }
     });
     if (!optionsResponse || !optionsResponse.success) {
      throw new Error('options');
     }
     const credential = await navigator.credentials.create({
      publicKey: window.PublicKeyCredential.parseCreationOptionsFromJSON(optionsResponse.options)
     });
     if (!credential) {
      return;
     }
     const verifyResponse = await $.ajax({
      url: enrollUrl,
      method: 'POST',
      dataType: 'JSON',
      data: {
       process: 'passkey_enroll_verify',
       usid: this.getUsid(),
       credential: JSON.stringify(this.serializeCredential(credential))
      }
     });
     if (verifyResponse && verifyResponse.success) {
      window.igPopin.showSuccess({
       message: lang.success
      });
     } else {
      window.igPopin.showWarning({
       message: lang.error
      });
     }
    } catch (error) {
     if (!error || (error.name !== 'AbortError' && error.name !== 'NotAllowedError')) {
      window.igPopin.showWarning({
       message: lang.error
      });
     }
    }
   }
  }
 }).$mount();
})();;
var registerError = 0;
$(document).ready(function() {
 $('#ig-register-form').on('keyup change', function(e) {
  let canSubmitRegisterForm = true
  $('#ig-email, #ig-firstname, #ig-lastname, #ig-country, #ig-birthdate, #ig-pass').each(function() {
   if (false === checkEmpty(this, e.target.id === $(this).attr('id'))) {
    canSubmitRegisterForm = false;
   }
  });
  if (e.target.type === 'email' && !validateEmail()) {
   canSubmitRegisterForm = false;
  }
  if (e.target.type === 'password' && !validatePass()) {
   canSubmitRegisterForm = false;
  }
  if (!checkBirthdate()) {
   canSubmitRegisterForm = false;
  }
  if (false === $('#ig-register-terms-input').is(':checked') || ($('input[name=isBelowSixteen]').length > 0 && $('input[name=parental_agreement]').is(':not(:checked)'))) {
   canSubmitRegisterForm = false;
  }
  $('#ajax-register-btn').toggleClass('disabled', canSubmitRegisterForm === false);
 });
 $("#ig-register-terms-input").on('click', function() {
  if ($('#message-agreement').is(':visible')) {
   $('#message-agreement').hide();
   $("#ig-register-message").hide();
   registerError = 0;
   return true;
  }
 });
 $("#ig-register-parents-input").on('click', function() {
  if ($('#message-parents').is(':visible')) {
   $('#message-parents').hide();
   $("#ig-register-message").hide();
   registerError = 0;
   return true;
  }
 });
 $('#ig-birthdate').keydown(function(e) {
  if (typeof e.key != "undefined" && e.key.length == 1 && !/[0-9]|\//.test(e.key)) return false;
  if (this.value.match(/\/$/) && e.key == '/') return false;
  if (typeof e.key != "undefined" && e.key.length == 1 && this.value.length >= 10) return false;
  return true;
 }).keyup(function(e) {
  if (typeof e.key != "undefined" && e.key.length == 1 && (this.value.length == 2 || this.value.length == 5)) this.value += '/';
  return true;
 });
 $('#ig-lostpassword-post-new input[type=password], #login-password, .account input[type=password], .inputs input[type=password]').hideShowPassword(false, true, {
  wrapper: {
   element: '<div>',
   className: 'hide-show-password-wrapper',
   enforceWidth: false,
  },
  toggle: {
   element: '<button type="button">',
   className: 'hide-show-password-toggle',
   touchStyles: {
    pointerEvents: 'none'
   },
   position: 'infer',
   verticalAlign: 'middle',
   offset: 0,
   attr: {
    role: 'button',
    'aria-label': 'Show Password',
    title: 'Show Password',
    tabIndex: 0
   }
  },
 });
 initPasswordValidation('#ig-pass');
});
async function registerFormSubmit() {
 const $errorContainer = $('#ig-register-error-container');
 $errorContainer.slideUp();
 $('#ig-firstname,#ig-lastname,#ig-country,#ig-birthdate').each(function() {
  checkEmpty(this);
 });
 validateEmail();
 validatePass();
 checkBirthdate();
 let registerError = 0;
 if ($('input[name=agreement]').is(':not(:checked)')) {
  registerError = 1;
  $('#message-agreement').show();
  $("#ig-register-message").show();
 }
 if ($('input[name=parental_agreement]').is(':not(:checked)') && $('input[name=isBelowSixteen]').length > 0) {
  registerError = 1;
  $('#message-parents').show();
  $("#ig-register-message").show();
 }
 const $form = $('#ig-register-form'),
  isAjaxResponse = $form.find('input[name=is_ajax_response]').val() == '1';
 if (registerError == 0 && (isAjaxResponse || $('#ig-register-once').val() == '')) {
  if (!isAjaxResponse) {
   $('#ig-register-once').val('1');
  }
  if (isAjaxResponse) {
   getNonce().then(nonce => {
    $.ajax({
     method: 'POST',
     url: $form.attr('action'),
     data: $form.serialize(),
     dataType: 'json',
     headers: {
      'X-IG-NONCE': nonce
     },
     success: function(data) {
      if ('success' in data) {
       if (data.success) {
        window.location = data.redirectionUrl;
       } else {
        $errorContainer.text(data.errorMessage);
        $errorContainer.slideDown();
       }
      } else {
       alert('An unknown error has occurred, please retry or contact the support');
      }
      if (typeof grecaptcha != 'undefined') {
       grecaptcha.reset($('#ajax-register-btn').data('recaptcha-id'));
      }
     }
    });
   });
  } else {
   $form.submit();
  }
 } else {
  if (typeof grecaptcha != 'undefined') {
   grecaptcha.reset($('#ajax-register-btn').data('recaptcha-id'));
  }
  registerError = 0;
  return false;
 }
 registerError = 0;
}

function checkEmpty(elem, canDisplayMessage = true) {
 if ($(elem).val() == "" || (this.checkValidity && this.checkValidity() == false)) {
  if (canDisplayMessage) {
   $(elem).toggleClass('error', true);
  }
  return false;
 } else {
  if (canDisplayMessage) {
   $(elem).toggleClass('error', false);
  }
  return true;
 }
}

function validateEmail() {
 var filter = /^[a-zA-Z0-9]+[a-zA-Z0-9_.+-]*@[a-zA-Z0-9]+([a-zA-Z0-9.-]+[a-zA-Z0-9]+)?\.[a-zA-Z]{2,}$/;
 var typofilter = /\.(co[^m]|c[^o]m|com.|ccom|cmp|cin|fe|fre|dw|ft|itc|comar|coim|ti|ocm|cok|xat|conm|copm|con|fe|cpm|vom)$/;
 if (filter.test($("#ig-email").val()) && typofilter.test($("#ig-email").val()) == false) {
  $('#ig-email').toggleClass('error', false);
  return true;
 } else {
  $('#ig-email').toggleClass('error', true);
  return false;
 }
}

function validatePass() {
 if ($("#ig-pass").val().length < MIN_PASSWORD_LENGTH) {
  $('#ig-pass').toggleClass('error', true);
  return false;
 } else {
  $('#ig-pass').toggleClass('error', false);
  return true;
 }
}

function validateNewPassword() {
 $('#message-pass').hide();
 $('#message-pass2').hide();
 if ($("#ig-new-password-1").val().length < MIN_PASSWORD_LENGTH) {
  $('#message-pass').show();
  $("#ig-lostpassword-message").show();
  return false;
 }
 if ($("#ig-new-password-1").val() != $("#ig-new-password-2").val()) {
  $('#message-pass2').show();
  $("#ig-lostpassword-message").show();
  return false;
 }
 $("#ig-lostpassword-message").hide();
 return true;
}

function checkBirthdate() {
 let $birthfield = $('#ig-birthdate');
 $birthfield.toggleClass('error', false);
 try {
  if (0 === $birthfield.val().length) {
   return true;
  }
  let matches = $birthfield.val().trim().match(/(\d{2})\/(\d{2})\/(\d{4})/);
  if (!matches) {
   throw new Error('Invalid birthdate format');
  }
  let stdEnglishBirthdate = $birthfield.val().trim().replace(/^(\d{2})\/(\d{2})\/(\d{4})$/, "$3-$2-$1");
  let dateObject = new Date(stdEnglishBirthdate);
  if (isNaN(dateObject)) {
   throw new Error('Invalid birthdate format');
  }
  if (dateObject > new Date()) {
   throw new Error('Birthdate cannot be in the future');
  }
  let sixteenthBirthday = new Date(parseInt(matches[3], 10) + 16, parseInt(matches[2], 10) - 1, parseInt(matches[1], 10));
  if (sixteenthBirthday > new Date()) {
   if ($('input[name=isBelowSixteen]').length == 0) {
    $('<input type="hidden" name="isBelowSixteen" value="1">').insertAfter($('#ig-register-once'));
   }
   $('#ig-register-parents').show();
   let parentalConsentCheckbox = $('#ig-register-parents').find('input[type=checkbox]');
   parentalConsentCheckbox.show().prop('required', true);
   if (!parentalConsentCheckbox.is(':checked')) {
    return false;
   }
  } else {
   if ($('input[name=isBelowSixteen]').length > 0) {
    $('input[name=isBelowSixteen]').remove();
   }
   $('#ig-register-parents').hide();
  }
 } catch (e) {
  console.log(e);
  $birthfield.toggleClass('error', true);
  return false;
 }
 return true;
};
(function(factory) {
 if (typeof define === "function" && define.amd) {
  define(["jquery"], factory)
 } else if (typeof exports === "object") {
  factory(require("jquery"))
 } else {
  factory(jQuery)
 }
})(function($, undef) {
 var dataKey = "plugin_hideShowPassword",
  shorthandArgs = ["show", "innerToggle"],
  SPACE = 32,
  ENTER = 13;
 var canSetInputAttribute = function() {
  var body = document.body,
   input = document.createElement("input"),
   result = true;
  if (!body) {
   body = document.createElement("body")
  }
  input = body.appendChild(input);
  try {
   input.setAttribute("type", "text")
  } catch (e) {
   result = false
  }
  body.removeChild(input);
  return result
 }();
 var defaults = {
  show: "infer",
  innerToggle: false,
  enable: canSetInputAttribute,
  triggerOnToggle: false,
  className: "hideShowPassword-field",
  initEvent: "hideShowPasswordInit",
  changeEvent: "passwordVisibilityChange",
  props: {
   autocapitalize: "off",
   autocomplete: "off",
   autocorrect: "off",
   spellcheck: "false"
  },
  toggle: {
   element: '<button type="button">',
   className: "hideShowPassword-toggle",
   touchSupport: typeof Modernizr === "undefined" ? false : Modernizr.touchevents,
   attachToEvent: "click.hideShowPassword",
   attachToTouchEvent: "touchstart.hideShowPassword mousedown.hideShowPassword",
   attachToKeyEvent: "keyup",
   attachToKeyCodes: true,
   styles: {
    position: "absolute"
   },
   touchStyles: {
    pointerEvents: "none"
   },
   position: "infer",
   verticalAlign: "middle",
   offset: 0,
   attr: {
    role: "button",
    "aria-label": "Show Password",
    title: "Show Password",
    tabIndex: 0
   }
  },
  wrapper: {
   element: "<div>",
   className: "hideShowPassword-wrapper",
   enforceWidth: true,
   styles: {
    position: "relative"
   },
   inheritStyles: ["display", "verticalAlign", "marginTop", "marginRight", "marginBottom", "marginLeft"],
   innerElementStyles: {
    marginTop: 0,
    marginRight: 0,
    marginBottom: 0,
    marginLeft: 0
   }
  },
  states: {
   shown: {
    className: "hideShowPassword-shown",
    changeEvent: "passwordShown",
    props: {
     type: "text"
    },
    toggle: {
     className: "hideShowPassword-toggle-hide",
     content: "Hide",
     attr: {
      "aria-pressed": "true",
      title: "Hide Password"
     }
    }
   },
   hidden: {
    className: "hideShowPassword-hidden",
    changeEvent: "passwordHidden",
    props: {
     type: "password"
    },
    toggle: {
     className: "hideShowPassword-toggle-show",
     content: "Show",
     attr: {
      "aria-pressed": "false",
      title: "Show Password"
     }
    }
   }
  }
 };

 function HideShowPassword(element, options) {
  this.element = $(element);
  this.wrapperElement = $();
  this.toggleElement = $();
  this.init(options)
 }
 HideShowPassword.prototype = {
  init: function(options) {
   if (this.update(options, defaults)) {
    this.element.addClass(this.options.className);
    if (this.options.innerToggle) {
     this.wrapElement(this.options.wrapper);
     this.initToggle(this.options.toggle);
     if (typeof this.options.innerToggle === "string") {
      this.toggleElement.hide();
      this.element.one(this.options.innerToggle, $.proxy(function() {
       this.toggleElement.show()
      }, this))
     }
    }
    this.element.trigger(this.options.initEvent, [this])
   }
  },
  update: function(options, base) {
   this.options = this.prepareOptions(options, base);
   if (this.updateElement()) {
    this.element.trigger(this.options.changeEvent, [this]).trigger(this.state().changeEvent, [this])
   }
   return this.options.enable
  },
  toggle: function(showVal) {
   showVal = showVal || "toggle";
   return this.update({
    show: showVal
   })
  },
  prepareOptions: function(options, base) {
   var original = options || {},
    keyCodes = [],
    testElement;
   base = base || this.options;
   options = $.extend(true, {}, base, options);
   if (original.hasOwnProperty("wrapper") && original.wrapper.hasOwnProperty("inheritStyles")) {
    options.wrapper.inheritStyles = original.wrapper.inheritStyles
   }
   if (options.enable) {
    if (options.show === "toggle") {
     options.show = this.isType("hidden", options.states)
    } else if (options.show === "infer") {
     options.show = this.isType("shown", options.states)
    }
    if (options.toggle.position === "infer") {
     options.toggle.position = this.element.css("text-direction") === "rtl" ? "left" : "right"
    }
    if (!$.isArray(options.toggle.attachToKeyCodes)) {
     if (options.toggle.attachToKeyCodes === true) {
      testElement = $(options.toggle.element);
      switch (testElement.prop("tagName").toLowerCase()) {
       case "button":
       case "input":
        break;
       case "a":
        if (testElement.filter("[href]").length) {
         keyCodes.push(SPACE);
         break
        }
       default:
        keyCodes.push(SPACE, ENTER);
        break
      }
     }
     options.toggle.attachToKeyCodes = keyCodes
    }
   }
   return options
  },
  updateElement: function() {
   if (!this.options.enable || this.isType()) return false;
   this.element.prop($.extend({}, this.options.props, this.state().props)).addClass(this.state().className).removeClass(this.otherState().className);
   if (this.options.triggerOnToggle) {
    this.element.trigger(this.options.triggerOnToggle, [this])
   }
   this.updateToggle();
   return true
  },
  isType: function(comparison, states) {
   states = states || this.options.states;
   comparison = comparison || this.state(undef, undef, states).props.type;
   if (states[comparison]) {
    comparison = states[comparison].props.type
   }
   return this.element.prop("type") === comparison
  },
  state: function(key, invert, states) {
   states = states || this.options.states;
   if (key === undef) {
    key = this.options.show
   }
   if (typeof key === "boolean") {
    key = key ? "shown" : "hidden"
   }
   if (invert) {
    key = key === "shown" ? "hidden" : "shown"
   }
   return states[key]
  },
  otherState: function(key) {
   return this.state(key, true)
  },
  wrapElement: function(options) {
   var enforceWidth = options.enforceWidth,
    targetWidth;
   if (!this.wrapperElement.length) {
    targetWidth = this.element.outerWidth();
    $.each(options.inheritStyles, $.proxy(function(index, prop) {
     options.styles[prop] = this.element.css(prop)
    }, this));
    this.element.css(options.innerElementStyles).wrap($(options.element).addClass(options.className).css(options.styles));
    this.wrapperElement = this.element.parent();
    if (enforceWidth === true) {
     enforceWidth = this.wrapperElement.outerWidth() === targetWidth ? false : targetWidth
    }
    if (enforceWidth !== false) {
     this.wrapperElement.css("width", enforceWidth)
    }
   }
   return this.wrapperElement
  },
  initToggle: function(options) {
   if (!this.toggleElement.length) {
    this.toggleElement = $(options.element).attr(options.attr).addClass(options.className).css(options.styles).appendTo(this.wrapperElement);
    this.updateToggle();
    this.positionToggle(options.position, options.verticalAlign, options.offset);
    if (options.touchSupport) {
     this.toggleElement.css(options.touchStyles);
     this.element.on(options.attachToTouchEvent, $.proxy(this.toggleTouchEvent, this))
    } else {
     this.toggleElement.on(options.attachToEvent, $.proxy(this.toggleEvent, this))
    }
    if (options.attachToKeyCodes.length) {
     this.toggleElement.on(options.attachToKeyEvent, $.proxy(this.toggleKeyEvent, this))
    }
   }
   return this.toggleElement
  },
  positionToggle: function(position, verticalAlign, offset) {
   var styles = {};
   styles[position] = offset;
   switch (verticalAlign) {
    case "top":
    case "bottom":
     styles[verticalAlign] = offset;
     break;
    case "middle":
     styles.top = "50%";
     styles.marginTop = this.toggleElement.outerHeight() / -2;
     break
   }
   return this.toggleElement.css(styles)
  },
  updateToggle: function(state, otherState) {
   var paddingProp, targetPadding;
   if (this.toggleElement.length) {
    paddingProp = "padding-" + this.options.toggle.position;
    state = state || this.state().toggle;
    otherState = otherState || this.otherState().toggle;
    this.toggleElement.attr(state.attr).addClass(state.className).removeClass(otherState.className).html(state.content);
    targetPadding = this.toggleElement.outerWidth() + this.options.toggle.offset * 2;
    if (this.element.css(paddingProp) !== targetPadding) {
     this.element.css(paddingProp, targetPadding)
    }
   }
   return this.toggleElement
  },
  toggleEvent: function(event) {
   event.preventDefault();
   this.toggle()
  },
  toggleKeyEvent: function(event) {
   $.each(this.options.toggle.attachToKeyCodes, $.proxy(function(index, keyCode) {
    if (event.which === keyCode) {
     this.toggleEvent(event);
     return false
    }
   }, this))
  },
  toggleTouchEvent: function(event) {
   var toggleX = this.toggleElement.offset().left,
    eventX, lesser, greater;
   if (toggleX) {
    eventX = event.pageX || event.originalEvent.pageX;
    if (this.options.toggle.position === "left") {
     toggleX += this.toggleElement.outerWidth();
     lesser = eventX;
     greater = toggleX
    } else {
     lesser = toggleX;
     greater = eventX
    }
    if (greater >= lesser) {
     this.toggleEvent(event)
    }
   }
  }
 };
 $.fn.hideShowPassword = function() {
  var options = {};
  $.each(arguments, function(index, value) {
   var newOptions = {};
   if (typeof value === "object") {
    newOptions = value
   } else if (shorthandArgs[index]) {
    newOptions[shorthandArgs[index]] = value
   } else {
    return false
   }
   $.extend(true, options, newOptions)
  });
  return this.each(function() {
   var $this = $(this),
    data = $this.data(dataKey);
   if (data) {
    data.update(options)
   } else {
    $this.data(dataKey, new HideShowPassword(this, options))
   }
  })
 };
 $.each({
  show: true,
  hide: false,
  toggle: "toggle"
 }, function(verb, showVal) {
  $.fn[verb + "Password"] = function(innerToggle, options) {
   return this.hideShowPassword(showVal, innerToggle, options)
  }
 })
});;
$(function() {
 let searchTimeout = null;
 const $resetFiltersButton = $('#reset-all-filters');
 handleReset();
 $('.ig-pm-morefilters-grade').on('click', function() {
  let top = 17 + ((($(this).data('grade') / 10) - 1) * 44);
  $('#ig-pm-gradeselector').appendTo(this).css({
   'top': -top + 'px',
   'left': '-17px'
  }).show();
 }).on('mouseleave', function() {
  $('#ig-pm-gradeselector').hide();
 });
 $('#ig-pm-filters .filter-min-value').change(function() {
  if (0 == $(this).val() && 100 == $(this).closest('.ig-sections-content').find('.filter-max-value').val()) {
   $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').hide();
   return false;
  }
  $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').show();
 });
 $('#ig-pm-filters .filter-max-value').change(function() {
  if (100 == $(this).val() && 0 == $(this).closest('.ig-sections-content').find('.filter-min-value').val()) {
   $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').hide();
   return false;
  }
  $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').show();
 });
 $('#ig-pm-gradeselector a').on('click', function(e) {
  let $g = $(this).closest('.ig-pm-morefilters-grade');
  $('#ig-pm-gradeselector').hide().appendTo($g.parent());
  $g.removeClass('ig-writereview-grade-' + $g.data('grade'));
  $g.addClass('ig-writereview-grade-' + $(this).data('grade')).data('grade', $(this).data('grade')).find('.rate').removeClass('medium high').text($(this).data('grade') / 10);
  $g.find('.circle-meter-bar').removeClass('medium high').get(0).setAttribute('stroke-dasharray', $(this).data('grade') + " 100");
  if ($(this).data('grade') >= 40) {
   $g.find('.rate, .circle-meter-bar').addClass('medium');
  }
  if ($(this).data('grade') >= 70) {
   $g.find('.rate, .circle-meter-bar').removeClass('medium').addClass('high');
  }
  $('input[name="' + $g.data('inputname') + '"]').val($(this).data('grade')).trigger('change');
  e.stopPropagation();
  $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').show();
  return false;
 });
 $('#ck_noreviews').change(function() {
  $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').show();
 });
 $('#ig-pm-filters').on('change', 'input[type!=text],select', function() {
  const id = $(this).attr('id'),
   $this = $(this);
  if (true === $this.data('is-reset')) {
   $this.data('is-reset', false);
   return;
  }
  if (id == 'show-advanced-search' || id == 'ig-search-sortby') {
   return;
  } else if (id == 'ig-pm-available-in-checkbox') {
   const $hiddenInput = $('#ig-pm-available-in-hidden');
   if ($this.is(':checked')) {
    $hiddenInput.val($('#ig-pm-available-in-select').val());
   } else {
    $hiddenInput.val('0');
   }
  } else if (id == 'ig-pm-available-in-select') {
   $('#ig-pm-available-in-checkbox').prop('checked', true);
   $('#ig-pm-available-in-hidden').val($(this).val());
  } else if (id == 'ig-pm-filter-by-lang-select') {
   $('#ig-pm-filters input[name=has_lang]').val($(this).val());
  }
  if (searchTimeout) {
   clearTimeout(searchTimeout);
  }
  searchTimeout = setTimeout(function() {
   $('#ig-pm-filters').submit();
  }, 50);
 });
 $('select[name=sort_by]').on('change', function() {
  let sortByValue = $('select[name=sort_by]').val(),
   sortByFiltersExcludingPricesFilters = ['', 'bestsellers_desc', 'reviews_avg_desc', 'reviews_avg_asc', 'avail_date_asc', 'avail_date_desc'];
  if (sortByFiltersExcludingPricesFilters.includes(sortByValue)) {
   $('input[name=noprice]').val('1');
   $('#ck_noprice').prop('checked', true);
  } else {
   $('input[name=noprice]').val('0');
   $('#ck_noprice').prop('checked', false);
  }
  $('#ig-pm-filters').submit();
 });
 $('#ig-pm-genrefilters').on('change', 'input', function(event) {
  if ($(this).attr('name') == 'all_cats') {
   if ($(this).is(':checked')) {
    $('#ig-pm-genrefilters input[name="cat[]"]').prop('checked', false);
   }
  } else {
   if ($(this).is(':checked')) {
    $('#ig-pm-genrefilters input[name=all_cats]').prop('checked', false);
   }
  }
  if ($('#ig-pm-genrefilters input[name="cat[]"]:checked').length == 0) {
   $('#ig-pm-genrefilters input[name=all_cats]').prop('checked', true);
  }
  if (event.isTrigger) {
   event.stopPropagation();
   return false;
  }
  return true;
 });
 $('#ig-pm-filters input[type=text]').on('keyup', function(e) {
  if ([38, 40, 39, 37, 27, 32, 17, 18, 16, 9, 36].indexOf(e.keyCode) == -1) {
   if (this.submitTimeout) {
    clearTimeout(this.submitTimeout);
   }
   this.submitTimeout = setTimeout(function() {
    $('#ig-pm-filters').submit();
   }, 300);
  }
 }).on('click', function() {
  $(this).val('');
 }).on('blur', function() {
  if ($(this).val() == '') {
   $(this).val($(this).data('default'));
   $('#ig-pm-filters').submit();
  } else if ($(this).val() != $(this).data('default')) {
   $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').show();
  }
 });
 $('#ig-pm-filters').on('submit', function() {
  const $this = $(this);
  if ($('select[name=sort_by]').length > 0) {
   $this.find('input[name=sort_by]').val($('select[name=sort_by]').val());
  }
  $this.find('input[name=query]').val($('#ig-header-search-box-input').val());
  $this.find('input[name=noreviews]').val($('#ck_noreviews').is(':checked') ? 1 : 0);
  $this.find('input[name=noprice]').val($('#ck_noprice').is(':checked') ? 1 : 0);
  const formData = new FormData($this[0]);
  $('#search-category option:selected').each((i, item) => {
   formData.append('cat[]', item.value);
  });
  const urlParams = new URLSearchParams();
  for (let field of formData) {
   urlParams.append(field[0], field[1]);
  }
  urlParams.set('ajax', 1);
  handleReset();
  const $searchWrapper = $('.search-wrapper');
  if ($searchWrapper.length > 0) {
   $('.ig-search-items').css('opacity', 0.5);
   let searchUrl = $(this).attr('action');
   $.get(searchUrl, urlParams.toString(), function(html) {
    $searchWrapper.html(html);
    if ($('#ig-responsive-menu-button:visible').length > 0) {
     $('#ig-responsive-menu-drop').prop('checked', false);
    }
   });
   urlParams.delete('ajax');
   window.history.pushState('', '', searchUrl + '?' + urlParams.toString());
   const $pageCustomization = $('#page-customization');
   if ($pageCustomization.length > 0) {
    $pageCustomization.remove();
   }
   return false;
  }
 });
 $('.ig-pm-resetfields').click(function() {
  let section = $(this).closest('.ig-sections-content');
  if (section.attr('id') == 'ig-pm-morefilters-gamersgrade') {
   section.find('.ig-pm-morefilters-grade').each(function() {
    $(this).removeClass('ig-writereview-grade-' + $(this).data('grade'));
    $(this).addClass('ig-writereview-grade-' + $(this).data('default')).data('grade', $(this).data('default')).find('.rate').removeClass('medium high').text($(this).data('default') / 10);
    $(this).find('.circle-meter-bar').removeClass('medium high');
    if ($(this).hasClass('max-review')) {
     $(this).find('.rate, .circle-meter-bar').addClass('high');
     $(this).find('.circle-meter-bar').get(0).setAttribute('stroke-dasharray', "100 100");
    } else {
     $(this).find('.circle-meter-bar').get(0).setAttribute('stroke-dasharray', "10 100");
    }
    $('input[name="' + $(this).data('inputname') + '"]').val($(this).data('grade'));
   });
   $('#ck_noreviews').prop('checked', true);
  } else {
   section.find('input').each(function() {
    $(this).val($(this).data('default'));
   });
   if (section.attr('id') == 'ig-pm-morefilters-price') {
    $('#ck_noprice').prop('checked', true);
   }
  }
  $('#ig-pm-filters').submit();
  $(this).hide();
 });
 $('.ig-pm-morefilters-sminput').on('focusin', function() {
  this.value = '';
 });
 $('#search-platform').change(function(e) {
  const value = $(e.target).val(),
   $checkboxes = $('#ig-pm-platformfilters input[type="checkbox"][name="platform[]"]');
  selectCriteria($checkboxes, value);
 });
 $('#search-type').change(function(e) {
  const value = $(e.target).val(),
   $checkboxes = $('#ig-pm-platformfilters input[type="checkbox"][name="type[]"]');
  selectCriteria($checkboxes, value);
 });
 $('#search-category').change(function(e) {
  const value = $(e.target).val(),
   $checkboxes = $('#ig-pm-genrefilters input[type="checkbox"][name="cat[]"]');
  selectCriteria($checkboxes, value);
 });
 $('#ig-pm-morefilters-wrapper .selectable2').on('select2:clear', function() {
  $(this).on('select2:opening.cancelOpen', function(evt) {
   evt.preventDefault();
   $(this).off('select2:opening.cancelOpen');
  });
 }).on('select2:unselecting', function() {
  $(this).data('unselecting', true);
 }).on('select2:opening', function(e) {
  if ($(this).data('unselecting')) {
   $(this).removeData('unselecting');
   e.preventDefault();
  }
 });
 $resetFiltersButton.click(function(e) {
  $('#ig-pm-filters .selectable2').val(null).trigger('change');
  $('.ig-pm-resetfields').trigger('click');
  $('#game-type').val(window.defaultGameType).trigger('change');
  $('input[name="instock"]').prop('checked', false);
  e.stopImmediatePropagation();
 });

 function selectCriteria($checkboxes, value) {
  if ('' !== value) {
   $checkboxes.each(function(i, checkbox) {
    let $checkbox = $(checkbox);
    if (value === $checkbox.val()) {
     $checkbox.trigger('click');
    }
   });
  }
  $checkboxes.each(function(i, checkbox) {
   let $checkbox = $(checkbox);
   if (value !== $checkbox.val() && $checkbox.is(':checked')) {
    $checkbox.trigger('click');
   }
  });
 }

 function handleReset() {
  if ($('#ig-search-form').length > 0) {
   if (($('#search-category').length > 0 && $('#search-category').val().length > 0) || $('#ig-search-sortby').val() != '' || $('#search-type').val() != '' || $('#search-platform').val() != '' || $('#search-tags').val() != 0 || $('#game-type').val() != window.defaultGameType || $('input[name="instock"]').prop('checked') || $('#min-price').data('default') != $('#min-price').val() || $('#max-price').data('default') != $('#max-price').val()) {
    $resetFiltersButton.css("display", "flex");
   } else {
    $resetFiltersButton.hide();
   }
  }
 }
});;
defer(() => {
 const templateNode = document.querySelector('#search-bar-app');
 if (!templateNode) {
  return;
 }
 window.SearchBar = {
  name: 'SearchBar',
  delimiters: ['%%', '%%'],
  template: templateNode.innerHTML,
  mixins: [Mixins.throttle],
  props: {
   baseQuery: {
    type: String,
    required: false,
    default: ''
   }
  },
  data() {
   return {
    isAdvancedButtonShown: !this.$parent.isVisible || !window.searchConfig.withFilters,
    isOpen: false,
    query: this.baseQuery,
    $body: null,
    mouseDownTarget: null
   }
  },
  watch: {
   query(newValue, oldValue) {
    if (newValue === oldValue) {
     return;
    }
    if (this.query) {
     if (!this.$body.hasClass('search-typing')) {
      this.$body.addClass('search-typing');
      this.hideAdvancedSearchButton();
     }
     if (this.$parent.isVisible && this.$parent.withFilters && !this.$parent.isSearchHandledByRequest) {
      this.throttle(() => {
       this.$emit('input.submit');
       this.$emit('input', this.query);
       this.$parent.search();
      }, 800, 'pushStateOnSearchQuery');
      if (!this.$parent.withFilters) {
       this.$parent.reset();
      }
      this.$emit('input', this.query);
      this.$parent.search(null, false, false);
     }
    } else {
     this.$body.removeClass('search-typing');
     if (!this.isAdvancedButtonShown && !this.$parent.isVisible) {
      this.isAdvancedButtonShown = true;
     }
    }
    if (!this.$parent.isVisible || !this.$parent.withFilters || !this.query) {
     this.$emit('input', this.query);
    }
   }
  },
  computed: {
   isAutocompletionOpen() {
    if (!this.$parent.components.autocompletion) {
     return false;
    }
    return this.$parent.components.autocompletion.isOpen;
   },
   activeDescendantId() {
    if (!this.$parent.components.autocompletion) {
     return null;
    }
    return this.$parent.components.autocompletion.activeDescendantId;
   }
  },
  methods: {
   open(canFocus = true) {
    if (this.isOpen) {
     return;
    }
    this.isOpen = true;
    this.$body.addClass('search-open');
    if (this.query) {
     this.$body.addClass('search-typing');
    }
    if (canFocus) {
     this.$refs['input'].focus();
    }
    setTimeout(() => {
     document.addEventListener('mousedown', this.onMouseDown);
     document.addEventListener('click', this.onClick);
    }, 1);
   },
   close() {
    if (!this.isOpen) {
     return;
    }
    document.removeEventListener('mousedown', this.onMouseDown);
    document.removeEventListener('click', this.onClick);
    this.mouseDownTarget = null;
    this.isOpen = false;
    this.$body.removeClass('search-open search-typing');
    this.$refs['input'].blur();
    this.$emit('input.close');
   },
   clear() {
    this.$refs['input'].focus();
    this.query = '';
   },
   hideAdvancedSearchButton(canFadeOut = false) {
    if (canFadeOut) {
     $(this.$refs['advancedButton']).fadeOut(300, () => {
      this.isAdvancedButtonShown = false;
     });
    } else {
     this.isAdvancedButtonShown = false;
    }
   },
   onFocus() {
    if (this.isOpen) {
     this.$emit('input.focus');
    }
   },
   onSubmit() {
    this.$body.removeClass('menu-backdrop').addClass('search-home');
    this.hideAdvancedSearchButton(true);
    if (!this.$parent.isVisible || !this.$parent.withFilters) {
     this.$emit('input.submit');
     this.$parent.search();
    }
   },
   onMouseDown(e) {
    this.mouseDownTarget = e.target;
   },
   onClick(e) {
    const clickHandleClassName = '.search-bar-click-handle';
    const origin = this.getClickOrigin(e);
    this.mouseDownTarget = null;
    if (!origin.closest(clickHandleClassName) && (!this.$parent.isVisible || this.$parent.components.autocompletion.isOpen)) {
     e.preventDefault();
    }
    if (!origin.closest('.search-bar-focus')) {
     if (this.$parent.isVisible && this.query) {
      this.$emit('input.close');
     } else {
      this.close();
     }
    }
   },
   getClickOrigin(e) {
    if (0 === e.detail || !this.mouseDownTarget || !this.mouseDownTarget.isConnected) {
     return e.target;
    }
    return this.mouseDownTarget;
   }
  },
  mounted() {
   this.$body = $('body');
   this.$on('query', (query) => {
    this.query = query;
   }).$on('submit', () => {
    this.onSubmit();
   }).$on('close', () => {
    this.close();
   });
   if (this.$body.hasClass('search-home') && this.query) {
    this.open(true);
   }
   this.$refs['input'].addEventListener('keydown', (e) => {
    this.$emit('input.keypress', e);
   });
  }
 };
});;
defer(() => {
 const templateNode = document.querySelector('#search-autocompletion');
 if (!templateNode) {
  return;
 }
 window.SearchAutocompletion = {
  name: 'SearchAutocompletion',
  delimiters: ['%%', '%%'],
  template: templateNode.innerHTML,
  props: {
   autocompletion: {
    type: Object,
    required: true
   },
   queryStore: {
    type: Object,
    required: true
   },
   searchBaseUrl: {
    type: String,
    required: true
   },
   developerBaseUrl: {
    type: String,
    required: true
   },
   languages: {
    type: Object,
    required: true
   },
   platformsNames: {
    type: Object,
    required: true
   }
  },
  data() {
   return {
    isOpen: false,
    selectedIndex: null,
    selectedTagIndex: 0,
    selectedCompanyIndex: 0,
    selectedLastSeenIndex: 0,
    previousSubmittedQuery: this.queryStore.query,
    lastSeenProducts: []
   }
  },
  watch: {
   'queryStore.query'() {
    this.selectedIndex = null;
    this.selectedTagIndex = 0;
    this.selectedCompanyIndex = 0;
    this.selectedLastSeenIndex = 0;
    if (!this.$parent.isVisible || !this.$parent.withFilters) {
     if (this.queryStore.query.length > 0) {
      this.open();
     } else {
      this.close();
     }
    }
   }
  },
  computed: {
   searchQueryUrl() {
    return this.searchBaseUrl + this.$parent.getUrlQueryForPage();
   },
   seeAllResultsLabel() {
    return sprintf(this.languages['_SEARCH_SEE_ALL_RESULTS_'], this.autocompletion.hitCount.toLocaleString());
   },
   hasMoreResultsLink() {
    return this.autocompletion.hitCount > 1 || !this.$parent.isVisible;
   },
   hasFiltersNotice() {
    return this.queryStore.query.length > 0 && this.$parent.enabledFiltersCount > 0 && this.$parent.withFilters;
   },
   hasTagsRow() {
    return this.queryStore.query.length > 0 && this.autocompletion.tags.length > 0;
   },
   hasCompaniesRow() {
    return this.queryStore.query.length > 0 && this.autocompletion.companies.length > 0;
   },
   filtersNoticeIndex() {
    if (!this.hasFiltersNotice) {
     return -1;
    }
    return this.autocompletion.hits.length;
   },
   tagsRowIndex() {
    if (!this.hasTagsRow) {
     return -1;
    }
    return this.autocompletion.hits.length + (this.hasFiltersNotice ? 1 : 0);
   },
   companiesRowIndex() {
    if (!this.hasCompaniesRow) {
     return -1;
    }
    let index = this.autocompletion.hits.length + (this.hasFiltersNotice ? 1 : 0);
    if (this.hasTagsRow) {
     index++;
    }
    return index;
   },
   lastSeenStartIndex() {
    let index = this.autocompletion.hits.length + (this.hasFiltersNotice ? 1 : 0);
    if (this.hasTagsRow) {
     index++;
    }
    if (this.hasCompaniesRow) {
     index++;
    }
    return index;
   },
   moreResultsIndex() {
    if (!this.hasMoreResultsLink) {
     return -1;
    }
    let index = this.autocompletion.hits.length + (this.hasFiltersNotice ? 1 : 0);
    if (this.hasTagsRow) {
     index++;
    }
    if (this.hasCompaniesRow) {
     index++;
    }
    if (this.canShowLastSeen) {
     index++;
    }
    return index;
   },
   navigableItemsCount() {
    let count = this.autocompletion.hits.length;
    if (this.hasFiltersNotice) {
     count++;
    }
    if (this.hasTagsRow) {
     count++;
    }
    if (this.hasCompaniesRow) {
     count++;
    }
    if (this.canShowLastSeen) {
     count++;
    }
    if (this.hasMoreResultsLink) {
     count++;
    }
    return count;
   },
   activeDescendantId() {
    if (!this.isOpen || null === this.selectedIndex) {
     return null;
    }
    if (this.selectedIndex < this.autocompletion.hits.length) {
     return 'autocomplete-product-' + this.selectedIndex;
    }
    if (this.selectedIndex === this.filtersNoticeIndex) {
     return 'autocomplete-filters-notice';
    }
    if (this.selectedIndex === this.tagsRowIndex) {
     return 'autocomplete-tag-' + this.selectedTagIndex;
    }
    if (this.selectedIndex === this.companiesRowIndex) {
     return 'autocomplete-company-' + this.selectedCompanyIndex;
    }
    if (this.isOnLastSeenRow) {
     return 'autocomplete-last-seen-' + this.selectedLastSeenIndex;
    }
    if (this.selectedIndex === this.moreResultsIndex) {
     return 'autocomplete-more-results';
    }
    return null;
   },
   isOnLastSeenRow() {
    if (!this.canShowLastSeen || null === this.selectedIndex) {
     return false;
    }
    return this.selectedIndex === this.lastSeenStartIndex;
   },
   canShowLastSeen() {
    return this.lastSeenProducts.length > 0;
   },
   hasLastSeenSeparator() {
    return this.canShowLastSeen && this.queryStore.query.length > 0;
   }
  },
  methods: {
   open() {
    this.isOpen = true;
   },
   close() {
    this.isOpen = false;
    this.selectedIndex = null;
   },
   handleKeyboard(e) {
    switch (e.key) {
     case 'ArrowDown':
      e.preventDefault();
      this.moveSelection(1);
      break;
     case 'ArrowUp':
      e.preventDefault();
      this.moveSelection(-1);
      break;
     case 'ArrowRight':
      if (this.isOnChipRow()) {
       e.preventDefault();
       this.moveChipColumn(1);
      } else if (this.isOnLastSeenRow) {
       e.preventDefault();
       this.moveLastSeenColumn(1);
      }
      break;
     case 'ArrowLeft':
      if (this.isOnChipRow()) {
       e.preventDefault();
       this.moveChipColumn(-1);
      } else if (this.isOnLastSeenRow) {
       e.preventDefault();
       this.moveLastSeenColumn(-1);
      }
      break;
     case 'Enter':
      if (this.isOpen && null !== this.selectedIndex) {
       e.preventDefault();
       if (this.selectedIndex < this.autocompletion.hits.length) {
        window.location = this.$refs.productsList[this.selectedIndex].url;
       } else if (this.selectedIndex === this.filtersNoticeIndex) {
        this.$parent.clearAll();
       } else if (this.selectedIndex === this.tagsRowIndex) {
        const tag = this.autocompletion.tags[this.selectedTagIndex];
        window.location = this.tagSearchUrl(tag);
       } else if (this.selectedIndex === this.companiesRowIndex) {
        const company = this.autocompletion.companies[this.selectedCompanyIndex];
        window.location = this.companySearchUrl(company);
       } else if (this.isOnLastSeenRow) {
        const product = this.lastSeenProducts[this.selectedLastSeenIndex];
        window.location = Vue.filter('product_url')(product);
       } else if (this.selectedIndex === this.moreResultsIndex) {
        if (this.autocompletion.hitCount > 1) {
         this.submit();
        } else if (!this.$parent.isVisible) {
         this.goToAdvancedSearch();
        }
       }
       return false;
      }
      break;
     case 'Escape':
      if (this.$parent.isVisible) {
       this.close();
      } else {
       this.$emit('close');
      }
      break;
    }
   },
   isOnChipRow() {
    if (!this.isOpen || null === this.selectedIndex) {
     return false;
    }
    return this.selectedIndex === this.tagsRowIndex || this.selectedIndex === this.companiesRowIndex;
   },
   moveChipColumn(movement) {
    if (this.selectedIndex === this.tagsRowIndex) {
     const length = this.autocompletion.tags.length;
     this.selectedTagIndex = (this.selectedTagIndex + movement + length) % length;
    } else if (this.selectedIndex === this.companiesRowIndex) {
     const length = this.autocompletion.companies.length;
     this.selectedCompanyIndex = (this.selectedCompanyIndex + movement + length) % length;
    }
   },
   moveLastSeenColumn(movement) {
    const length = this.lastSeenProducts.length;
    this.selectedLastSeenIndex = (this.selectedLastSeenIndex + movement + length) % length;
   },
   moveSelection(movement) {
    let selectedIndex = this.selectedIndex;
    if (null === selectedIndex) {
     selectedIndex = movement;
     if (selectedIndex > 0) {
      selectedIndex--;
     }
    } else {
     selectedIndex += movement;
    }
    const itemsCount = this.navigableItemsCount;
    if (0 === itemsCount) {
     return;
    }
    if (selectedIndex < 0) {
     selectedIndex = itemsCount - 1;
    } else if (selectedIndex >= itemsCount) {
     selectedIndex = 0;
    }
    if (selectedIndex === this.tagsRowIndex) {
     this.selectedTagIndex = 0;
    }
    if (selectedIndex === this.companiesRowIndex) {
     this.selectedCompanyIndex = 0;
    }
    if (selectedIndex === this.lastSeenStartIndex && this.canShowLastSeen) {
     this.selectedLastSeenIndex = 0;
    }
    this.open();
    this.selectedIndex = selectedIndex;
   },
   submit() {
    this.$emit('submit');
   },
   goToAdvancedSearch() {
    this.$parent.components.searchBar.$emit('query', '');
    Vue.nextTick(() => {
     this.$parent.components.searchBar.$emit('submit');
    });
   },
   tagSearchUrl(tag) {
    return this.searchBaseUrl + '?tags[]=' + encodeURIComponent(tag.search_value);
   },
   companySearchUrl(company) {
    return this.developerBaseUrl + encodeURIComponent(company.steam_path) + '/';
   },
   initLastSeenProducts() {
    this.lastSeenProducts = Array.isArray(window.searchLastSeen) ? window.searchLastSeen : [];
   }
  },
  mounted() {
   this.initLastSeenProducts();
   this.$parent.components.searchBar.$on('input.focus', () => {
    if (this.queryStore.query.length > 0) {
     if (!this.$parent.isVisible || this.previousSubmittedQuery !== this.queryStore.query) {
      this.open();
     }
    } else if (this.lastSeenProducts.length > 0 && (!this.$parent.isVisible || !this.$parent.withFilters)) {
     this.open();
    }
   });
   this.$parent.components.searchBar.$on('input.close', () => {
    this.close();
   });
   this.$parent.components.searchBar.$on('input.submit', () => {
    this.previousSubmittedQuery = this.queryStore.query;
    this.close();
   });
   this.$parent.components.searchBar.$on('input.keypress', (e) => {
    this.handleKeyboard(e);
   });
  }
 };
});