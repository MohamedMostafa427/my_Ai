import {
 B as e,
 G as t,
 I as n,
 L as r,
 Mt as i,
 Pt as a,
 R as o,
 ft as s,
 k as c,
 lt as l,
 rn as u,
 tn as d,
 vt as f,
 z as p
} from "./Bz8yU5al.js";
import {
 n as m,
 r as h,
 t as g
} from "./DXb2zgSG.js";
import {
 l as _,
 u as v
} from "#entry";
import {
 t as y
} from "./D09TRy2m.js";
var b = Object.create,
 x = Object.defineProperty,
 S = Object.getOwnPropertyDescriptor,
 C = Object.getOwnPropertyNames,
 w = Object.getPrototypeOf,
 T = Object.prototype.hasOwnProperty,
 E = (e, t) => () => (t || (e((t = {
  exports: {}
 }).exports, t), e = null), t.exports),
 D = (e, t, n, r) => {
  if (t && typeof t == `object` || typeof t == `function`)
   for (var i = C(t), a = 0, o = i.length, s; a < o; a++) s = i[a], !T.call(e, s) && s !== n && x(e, s, {
    get: (e => t[e]).bind(null, s),
    enumerable: !(r = S(t, s)) || r.enumerable
   });
  return e
 },
 O = (e, t, n) => (n = e == null ? {} : b(w(e)), D(t || !e || !e.__esModule || !T.call(e, `default`) ? x(n, `default`, {
  value: e,
  enumerable: !0
 }) : n, e)),
 k = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r() : typeof define == `function` && define.amd ? define(r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs = r()
  })(e, (function() {
   var e = 1e3,
    t = 6e4,
    n = 36e5,
    r = `millisecond`,
    i = `second`,
    a = `minute`,
    o = `hour`,
    s = `day`,
    c = `week`,
    l = `month`,
    u = `quarter`,
    d = `year`,
    f = `date`,
    p = `Invalid Date`,
    m = /^(\d{4})[-/]?(\d{1,2})?[-/]?(\d{0,2})[Tt\s]*(\d{1,2})?:?(\d{1,2})?:?(\d{1,2})?[.:]?(\d+)?$/,
    h = /\[([^\]]+)]|YYYY|YY|M{1,4}|D{1,2}|d{1,4}|H{1,2}|h{1,2}|a|A|m{1,2}|s{1,2}|Z{1,2}|SSS/g,
    g = {
     name: `en`,
     weekdays: `Sunday_Monday_Tuesday_Wednesday_Thursday_Friday_Saturday`.split(`_`),
     months: `January_February_March_April_May_June_July_August_September_October_November_December`.split(`_`),
     ordinal: function(e) {
      var t = [`th`, `st`, `nd`, `rd`],
       n = e % 100;
      return `[` + e + (t[(n - 20) % 10] || t[n] || t[0]) + `]`
     }
    },
    _ = function(e, t, n) {
     var r = String(e);
     return !r || r.length >= t ? e : `` + Array(t + 1 - r.length).join(n) + e
    },
    v = {
     s: _,
     z: function(e) {
      var t = -e.utcOffset(),
       n = Math.abs(t),
       r = Math.floor(n / 60),
       i = n % 60;
      return (t <= 0 ? `+` : `-`) + _(r, 2, `0`) + `:` + _(i, 2, `0`)
     },
     m: function e(t, n) {
      if (t.date() < n.date()) return -e(n, t);
      var r = 12 * (n.year() - t.year()) + (n.month() - t.month()),
       i = t.clone().add(r, l),
       a = n - i < 0,
       o = t.clone().add(r + (a ? -1 : 1), l);
      return +(-(r + (n - i) / (a ? i - o : o - i)) || 0)
     },
     a: function(e) {
      return e < 0 ? Math.ceil(e) || 0 : Math.floor(e)
     },
     p: function(e) {
      return {
       M: l,
       y: d,
       w: c,
       d: s,
       D: f,
       h: o,
       m: a,
       s: i,
       ms: r,
       Q: u
      } [e] || String(e || ``).toLowerCase().replace(/s$/, ``)
     },
     u: function(e) {
      return e === void 0
     }
    },
    y = `en`,
    b = {};
   b[y] = g;
   var x = `$isDayjsObject`,
    S = function(e) {
     return e instanceof E || !(!e || !e[x])
    },
    C = function e(t, n, r) {
     var i;
     if (!t) return y;
     if (typeof t == `string`) {
      var a = t.toLowerCase();
      b[a] && (i = a), n && (b[a] = n, i = a);
      var o = t.split(`-`);
      if (!i && o.length > 1) return e(o[0])
     } else {
      var s = t.name;
      b[s] = t, i = s
     }
     return !r && i && (y = i), i || !r && y
    },
    w = function(e, t) {
     if (S(e)) return e.clone();
     var n = typeof t == `object` ? t : {};
     return n.date = e, n.args = arguments, new E(n)
    },
    T = v;
   T.l = C, T.i = S, T.w = function(e, t) {
    return w(e, {
     locale: t.$L,
     utc: t.$u,
     x: t.$x,
     $offset: t.$offset
    })
   };
   var E = function() {
     function g(e) {
      this.$L = C(e.locale, null, !0), this.parse(e), this.$x = this.$x || e.x || {}, this[x] = !0
     }
     var _ = g.prototype;
     return _.parse = function(e) {
      this.$d = function(e) {
       var t = e.date,
        n = e.utc;
       if (t === null) return new Date(NaN);
       if (T.u(t)) return new Date;
       if (t instanceof Date) return new Date(t);
       if (typeof t == `string` && !/Z$/i.test(t)) {
        var r = t.match(m);
        if (r) {
         var i = r[2] - 1 || 0,
          a = (r[7] || `0`).substring(0, 3);
         return n ? new Date(Date.UTC(r[1], i, r[3] || 1, r[4] || 0, r[5] || 0, r[6] || 0, a)) : new Date(r[1], i, r[3] || 1, r[4] || 0, r[5] || 0, r[6] || 0, a)
        }
       }
       return new Date(t)
      }(e), this.init()
     }, _.init = function() {
      var e = this.$d;
      this.$y = e.getFullYear(), this.$M = e.getMonth(), this.$D = e.getDate(), this.$W = e.getDay(), this.$H = e.getHours(), this.$m = e.getMinutes(), this.$s = e.getSeconds(), this.$ms = e.getMilliseconds()
     }, _.$utils = function() {
      return T
     }, _.isValid = function() {
      return this.$d.toString() !== p
     }, _.isSame = function(e, t) {
      var n = w(e);
      return this.startOf(t) <= n && n <= this.endOf(t)
     }, _.isAfter = function(e, t) {
      return w(e) < this.startOf(t)
     }, _.isBefore = function(e, t) {
      return this.endOf(t) < w(e)
     }, _.$g = function(e, t, n) {
      return T.u(e) ? this[t] : this.set(n, e)
     }, _.unix = function() {
      return Math.floor(this.valueOf() / 1e3)
     }, _.valueOf = function() {
      return this.$d.getTime()
     }, _.startOf = function(e, t) {
      var n = this,
       r = !!T.u(t) || t,
       u = T.p(e),
       p = function(e, t) {
        var i = T.w(n.$u ? Date.UTC(n.$y, t, e) : new Date(n.$y, t, e), n);
        return r ? i : i.endOf(s)
       },
       m = function(e, t) {
        return T.w(n.toDate()[e].apply(n.toDate(`s`), (r ? [0, 0, 0, 0] : [23, 59, 59, 999]).slice(t)), n)
       },
       h = this.$W,
       g = this.$M,
       _ = this.$D,
       v = `set` + (this.$u ? `UTC` : ``);
      switch (u) {
       case d:
        return r ? p(1, 0) : p(31, 11);
       case l:
        return r ? p(1, g) : p(0, g + 1);
       case c:
        var y = this.$locale().weekStart || 0,
         b = (h < y ? h + 7 : h) - y;
        return p(r ? _ - b : _ + (6 - b), g);
       case s:
       case f:
        return m(v + `Hours`, 0);
       case o:
        return m(v + `Minutes`, 1);
       case a:
        return m(v + `Seconds`, 2);
       case i:
        return m(v + `Milliseconds`, 3);
       default:
        return this.clone()
      }
     }, _.endOf = function(e) {
      return this.startOf(e, !1)
     }, _.$set = function(e, t) {
      var n, c = T.p(e),
       u = `set` + (this.$u ? `UTC` : ``),
       p = (n = {}, n[s] = u + `Date`, n[f] = u + `Date`, n[l] = u + `Month`, n[d] = u + `FullYear`, n[o] = u + `Hours`, n[a] = u + `Minutes`, n[i] = u + `Seconds`, n[r] = u + `Milliseconds`, n)[c],
       m = c === s ? this.$D + (t - this.$W) : t;
      if (c === l || c === d) {
       var h = this.clone().set(f, 1);
       h.$d[p](m), h.init(), this.$d = h.set(f, Math.min(this.$D, h.daysInMonth())).$d
      } else p && this.$d[p](m);
      return this.init(), this
     }, _.set = function(e, t) {
      return this.clone().$set(e, t)
     }, _.get = function(e) {
      return this[T.p(e)]()
     }, _.add = function(r, u) {
      var f, p = this;
      r = Number(r);
      var m = T.p(u),
       h = function(e) {
        var t = w(p);
        return T.w(t.date(t.date() + Math.round(e * r)), p)
       };
      if (m === l) return this.set(l, this.$M + r);
      if (m === d) return this.set(d, this.$y + r);
      if (m === s) return h(1);
      if (m === c) return h(7);
      var g = (f = {}, f[a] = t, f[o] = n, f[i] = e, f)[m] || 1,
       _ = this.$d.getTime() + r * g;
      return T.w(_, this)
     }, _.subtract = function(e, t) {
      return this.add(-1 * e, t)
     }, _.format = function(e) {
      var t = this,
       n = this.$locale();
      if (!this.isValid()) return n.invalidDate || p;
      var r = e || `YYYY-MM-DDTHH:mm:ssZ`,
       i = T.z(this),
       a = this.$H,
       o = this.$m,
       s = this.$M,
       c = n.weekdays,
       l = n.months,
       u = n.meridiem,
       d = function(e, n, i, a) {
        return e && (e[n] || e(t, r)) || i[n].slice(0, a)
       },
       f = function(e) {
        return T.s(a % 12 || 12, e, `0`)
       },
       m = u || function(e, t, n) {
        var r = e < 12 ? `AM` : `PM`;
        return n ? r.toLowerCase() : r
       };
      return r.replace(h, (function(e, r) {
       return r || function(e) {
        switch (e) {
         case `YY`:
          return String(t.$y).slice(-2);
         case `YYYY`:
          return T.s(t.$y, 4, `0`);
         case `M`:
          return s + 1;
         case `MM`:
          return T.s(s + 1, 2, `0`);
         case `MMM`:
          return d(n.monthsShort, s, l, 3);
         case `MMMM`:
          return d(l, s);
         case `D`:
          return t.$D;
         case `DD`:
          return T.s(t.$D, 2, `0`);
         case `d`:
          return String(t.$W);
         case `dd`:
          return d(n.weekdaysMin, t.$W, c, 2);
         case `ddd`:
          return d(n.weekdaysShort, t.$W, c, 3);
         case `dddd`:
          return c[t.$W];
         case `H`:
          return String(a);
         case `HH`:
          return T.s(a, 2, `0`);
         case `h`:
          return f(1);
         case `hh`:
          return f(2);
         case `a`:
          return m(a, o, !0);
         case `A`:
          return m(a, o, !1);
         case `m`:
          return String(o);
         case `mm`:
          return T.s(o, 2, `0`);
         case `s`:
          return String(t.$s);
         case `ss`:
          return T.s(t.$s, 2, `0`);
         case `SSS`:
          return T.s(t.$ms, 3, `0`);
         case `Z`:
          return i
        }
        return null
       }(e) || i.replace(`:`, ``)
      }))
     }, _.utcOffset = function() {
      return 15 * -Math.round(this.$d.getTimezoneOffset() / 15)
     }, _.diff = function(r, f, p) {
      var m, h = this,
       g = T.p(f),
       _ = w(r),
       v = (_.utcOffset() - this.utcOffset()) * t,
       y = this - _,
       b = function() {
        return T.m(h, _)
       };
      switch (g) {
       case d:
        m = b() / 12;
        break;
       case l:
        m = b();
        break;
       case u:
        m = b() / 3;
        break;
       case c:
        m = (y - v) / 6048e5;
        break;
       case s:
        m = (y - v) / 864e5;
        break;
       case o:
        m = y / n;
        break;
       case a:
        m = y / t;
        break;
       case i:
        m = y / e;
        break;
       default:
        m = y
      }
      return p ? m : T.a(m)
     }, _.daysInMonth = function() {
      return this.endOf(l).$D
     }, _.$locale = function() {
      return b[this.$L]
     }, _.locale = function(e, t) {
      if (!e) return this.$L;
      var n = this.clone(),
       r = C(e, t, !0);
      return r && (n.$L = r), n
     }, _.clone = function() {
      return T.w(this.$d, this)
     }, _.toDate = function() {
      return new Date(this.valueOf())
     }, _.toJSON = function() {
      return this.isValid() ? this.toISOString() : null
     }, _.toISOString = function() {
      return this.$d.toISOString()
     }, _.toString = function() {
      return this.$d.toUTCString()
     }, g
    }(),
    D = E.prototype;
   return w.prototype = D, [
    [`$ms`, r],
    [`$s`, i],
    [`$m`, a],
    [`$H`, o],
    [`$W`, s],
    [`$M`, l],
    [`$y`, d],
    [`$D`, f]
   ].forEach((function(e) {
    D[e[1]] = function(t) {
     return this.$g(t, e[0], e[1])
    }
   })), w.extend = function(e, t) {
    return e.$i ||= (e(t, E, w), !0), w
   }, w.locale = C, w.isDayjs = S, w.unix = function(e) {
    return w(1e3 * e)
   }, w.en = b[y], w.Ls = b, w.p = {}, w
  }))
 })),
 A = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r() : typeof define == `function` && define.amd ? define(r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_plugin_relativeTime = r()
  })(e, (function() {
   return function(e, t, n) {
    e ||= {};
    var r = t.prototype,
     i = {
      future: `in %s`,
      past: `%s ago`,
      s: `a few seconds`,
      m: `a minute`,
      mm: `%d minutes`,
      h: `an hour`,
      hh: `%d hours`,
      d: `a day`,
      dd: `%d days`,
      M: `a month`,
      MM: `%d months`,
      y: `a year`,
      yy: `%d years`
     };

    function a(e, t, n, i) {
     return r.fromToBase(e, t, n, i)
    }
    n.en.relativeTime = i, r.fromToBase = function(t, r, a, o, s) {
     for (var c, l, u, d = a.$locale().relativeTime || i, f = e.thresholds || [{
       l: `s`,
       r: 44,
       d: `second`
      }, {
       l: `m`,
       r: 89
      }, {
       l: `mm`,
       r: 44,
       d: `minute`
      }, {
       l: `h`,
       r: 89
      }, {
       l: `hh`,
       r: 21,
       d: `hour`
      }, {
       l: `d`,
       r: 35
      }, {
       l: `dd`,
       r: 25,
       d: `day`
      }, {
       l: `M`,
       r: 45
      }, {
       l: `MM`,
       r: 10,
       d: `month`
      }, {
       l: `y`,
       r: 17
      }, {
       l: `yy`,
       d: `year`
      }], p = f.length, m = 0; m < p; m += 1) {
      var h = f[m];
      h.d && (c = o ? n(t).diff(a, h.d, !0) : a.diff(t, h.d, !0));
      var g = (e.rounding || Math.round)(Math.abs(c));
      if (u = c > 0, g <= h.r || !h.r) {
       g <= 1 && m > 0 && (h = f[m - 1]);
       var _ = d[h.l];
       s && (g = s(`` + g)), l = typeof _ == `string` ? _.replace(`%d`, g) : _(g, r, h.l, u);
       break
      }
     }
     if (r) return l;
     var v = u ? d.future : d.past;
     return typeof v == `function` ? v(l) : v.replace(`%s`, l)
    }, r.to = function(e, t) {
     return a(e, t, this, !0)
    }, r.from = function(e, t) {
     return a(e, t, this)
    };
    var o = function(e) {
     return e.$u ? n.utc() : n()
    };
    r.toNow = function(e) {
     return this.to(o(this), e)
    }, r.fromNow = function(e) {
     return this.from(o(this), e)
    }
   }
  }))
 })),
 j = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r() : typeof define == `function` && define.amd ? define(r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_plugin_localizedFormat = r()
  })(e, (function() {
   var e = {
    LTS: `h:mm:ss A`,
    LT: `h:mm A`,
    L: `MM/DD/YYYY`,
    LL: `MMMM D, YYYY`,
    LLL: `MMMM D, YYYY h:mm A`,
    LLLL: `dddd, MMMM D, YYYY h:mm A`
   };
   return function(t, n, r) {
    var i = n.prototype,
     a = i.format;
    r.en.formats = e, i.format = function(t) {
     t === void 0 && (t = `YYYY-MM-DDTHH:mm:ssZ`);
     var n = this.$locale().formats,
      r = function(t, n) {
       return t.replace(/(\[[^\]]+])|(LTS?|l{1,4}|L{1,4})/g, (function(t, r, i) {
        var a = i && i.toUpperCase();
        return r || n[i] || e[i] || n[a].replace(/(\[[^\]]+])|(MMMM|MM|DD|dddd)/g, (function(e, t, n) {
         return t || n.slice(1)
        }))
       }))
      }(t, n === void 0 ? {} : n);
     return a.call(this, r)
    }
   }
  }))
 })),
 M = O(k()),
 N = O(A()),
 P = O(j()),
 F = {
  en: {
   lastDay: `[Yesterday at] h:mm A`,
   sameDay: `[Today at] h:mm A`,
   nextDay: `[Tomorrow at] h:mm A`,
   nextWeek: `dddd [at] h:mm A`,
   lastWeek: `[Last] dddd [at] h:mm A`,
   sameElse: `MM/DD/YYYY`
  },
  de: {
   lastDay: `[Gestern um] HH:mm`,
   sameDay: `[Heute um] HH:mm`,
   nextDay: `[Morgen um] HH:mm`,
   nextWeek: `dddd [um] HH:mm`,
   lastWeek: `[Letzten] dddd [um] HH:mm`,
   sameElse: `DD.MM.YYYY`
  },
  es: {
   lastDay: `[Ayer a las] H:mm`,
   sameDay: `[Hoy a las] H:mm`,
   nextDay: `[Mañana a las] H:mm`,
   nextWeek: `dddd [a las] H:mm`,
   lastWeek: `[El] dddd [pasado a las] H:mm`,
   sameElse: `DD/MM/YYYY`
  },
  fr: {
   lastDay: `[Hier à] HH:mm`,
   sameDay: `[Aujourd'hui à] HH:mm`,
   nextDay: `[Demain à] HH:mm`,
   nextWeek: `dddd [à] HH:mm`,
   lastWeek: `dddd [dernier à] HH:mm`,
   sameElse: `DD/MM/YYYY`
  },
  it: {
   lastDay: `[Ieri alle] HH:mm`,
   sameDay: `[Oggi alle] HH:mm`,
   nextDay: `[Domani alle] HH:mm`,
   nextWeek: `dddd [alle] HH:mm`,
   lastWeek: `[Lo scorso] dddd [alle] HH:mm`,
   sameElse: `DD/MM/YYYY`
  },
  pt: {
   lastDay: `[Ontem às] HH:mm`,
   sameDay: `[Hoje às] HH:mm`,
   nextDay: `[Amanhã às] HH:mm`,
   nextWeek: `dddd [às] HH:mm`,
   lastWeek: `dddd [passado às] HH:mm`,
   sameElse: `DD/MM/YYYY`
  },
  br: {
   lastDay: `[Ontem às] HH:mm`,
   sameDay: `[Hoje às] HH:mm`,
   nextDay: `[Amanhã às] HH:mm`,
   nextWeek: `dddd [às] HH:mm`,
   lastWeek: `dddd [passado às] HH:mm`,
   sameElse: `DD/MM/YYYY`
  }
 },
 I = F.en,
 L = (e, t, n) => {
  let r = t.prototype;
  r.calendar = function(e, t) {
   let r = F[this.$locale().name || `en`] || I,
    i = t || r,
    a = n(e || void 0).startOf(`d`),
    o = this.diff(a, `d`, !0),
    s = `sameElse`,
    c = o < -6 ? s : o < -1 ? `lastWeek` : o < 0 ? `lastDay` : o < 1 ? `sameDay` : o < 2 ? `nextDay` : o < 7 ? `nextWeek` : s,
    l = i[c] || r[c] || I[c];
   return typeof l == `function` ? l.call(this, n()) : this.format(l)
  }
 },
 R = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r() : typeof define == `function` && define.amd ? define(r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_plugin_isYesterday = r()
  })(e, (function() {
   return function(e, t, n) {
    t.prototype.isYesterday = function() {
     var e = `YYYY-MM-DD`,
      t = n().subtract(1, `day`);
     return this.format(e) === t.format(e)
    }
   }
  }))
 })),
 z = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r(k()) : typeof define == `function` && define.amd ? define([`dayjs`], r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_locale_de = r(n.dayjs)
  })(e, (function(e) {
   function t(e) {
    return e && typeof e == `object` && `default` in e ? e : {
     default: e
    }
   }
   var n = t(e),
    r = {
     s: `ein paar Sekunden`,
     m: [`eine Minute`, `einer Minute`],
     mm: `%d Minuten`,
     h: [`eine Stunde`, `einer Stunde`],
     hh: `%d Stunden`,
     d: [`ein Tag`, `einem Tag`],
     dd: [`%d Tage`, `%d Tagen`],
     M: [`ein Monat`, `einem Monat`],
     MM: [`%d Monate`, `%d Monaten`],
     y: [`ein Jahr`, `einem Jahr`],
     yy: [`%d Jahre`, `%d Jahren`]
    };

   function i(e, t, n) {
    var i = r[n];
    return Array.isArray(i) && (i = i[+!t]), i.replace(`%d`, e)
   }
   var a = {
    name: `de`,
    weekdays: `Sonntag_Montag_Dienstag_Mittwoch_Donnerstag_Freitag_Samstag`.split(`_`),
    weekdaysShort: `So._Mo._Di._Mi._Do._Fr._Sa.`.split(`_`),
    weekdaysMin: `So_Mo_Di_Mi_Do_Fr_Sa`.split(`_`),
    months: `Januar_Februar_März_April_Mai_Juni_Juli_August_September_Oktober_November_Dezember`.split(`_`),
    monthsShort: `Jan._Feb._März_Apr._Mai_Juni_Juli_Aug._Sept._Okt._Nov._Dez.`.split(`_`),
    ordinal: function(e) {
     return e + `.`
    },
    weekStart: 1,
    yearStart: 4,
    formats: {
     LTS: `HH:mm:ss`,
     LT: `HH:mm`,
     L: `DD.MM.YYYY`,
     LL: `D. MMMM YYYY`,
     LLL: `D. MMMM YYYY HH:mm`,
     LLLL: `dddd, D. MMMM YYYY HH:mm`
    },
    relativeTime: {
     future: `in %s`,
     past: `vor %s`,
     s: i,
     m: i,
     mm: i,
     h: i,
     hh: i,
     d: i,
     dd: i,
     M: i,
     MM: i,
     y: i,
     yy: i
    }
   };
   return n.default.locale(a, null, !0), a
  }))
 })),
 B = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r() : typeof define == `function` && define.amd ? define(r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_locale_en = r()
  })(e, (function() {
   return {
    name: `en`,
    weekdays: `Sunday_Monday_Tuesday_Wednesday_Thursday_Friday_Saturday`.split(`_`),
    months: `January_February_March_April_May_June_July_August_September_October_November_December`.split(`_`),
    ordinal: function(e) {
     var t = [`th`, `st`, `nd`, `rd`],
      n = e % 100;
     return `[` + e + (t[(n - 20) % 10] || t[n] || t[0]) + `]`
    }
   }
  }))
 })),
 V = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r(k()) : typeof define == `function` && define.amd ? define([`dayjs`], r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_locale_es = r(n.dayjs)
  })(e, (function(e) {
   function t(e) {
    return e && typeof e == `object` && `default` in e ? e : {
     default: e
    }
   }
   var n = t(e),
    r = {
     name: `es`,
     monthsShort: `ene_feb_mar_abr_may_jun_jul_ago_sep_oct_nov_dic`.split(`_`),
     weekdays: `domingo_lunes_martes_miércoles_jueves_viernes_sábado`.split(`_`),
     weekdaysShort: `dom._lun._mar._mié._jue._vie._sáb.`.split(`_`),
     weekdaysMin: `do_lu_ma_mi_ju_vi_sá`.split(`_`),
     months: `enero_febrero_marzo_abril_mayo_junio_julio_agosto_septiembre_octubre_noviembre_diciembre`.split(`_`),
     weekStart: 1,
     formats: {
      LT: `H:mm`,
      LTS: `H:mm:ss`,
      L: `DD/MM/YYYY`,
      LL: `D [de] MMMM [de] YYYY`,
      LLL: `D [de] MMMM [de] YYYY H:mm`,
      LLLL: `dddd, D [de] MMMM [de] YYYY H:mm`
     },
     relativeTime: {
      future: `en %s`,
      past: `hace %s`,
      s: `unos segundos`,
      m: `un minuto`,
      mm: `%d minutos`,
      h: `una hora`,
      hh: `%d horas`,
      d: `un día`,
      dd: `%d días`,
      M: `un mes`,
      MM: `%d meses`,
      y: `un año`,
      yy: `%d años`
     },
     ordinal: function(e) {
      return e + `º`
     }
    };
   return n.default.locale(r, null, !0), r
  }))
 })),
 ee = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r(k()) : typeof define == `function` && define.amd ? define([`dayjs`], r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_locale_fr = r(n.dayjs)
  })(e, (function(e) {
   function t(e) {
    return e && typeof e == `object` && `default` in e ? e : {
     default: e
    }
   }
   var n = t(e),
    r = {
     name: `fr`,
     weekdays: `dimanche_lundi_mardi_mercredi_jeudi_vendredi_samedi`.split(`_`),
     weekdaysShort: `dim._lun._mar._mer._jeu._ven._sam.`.split(`_`),
     weekdaysMin: `di_lu_ma_me_je_ve_sa`.split(`_`),
     months: `janvier_février_mars_avril_mai_juin_juillet_août_septembre_octobre_novembre_décembre`.split(`_`),
     monthsShort: `janv._févr._mars_avr._mai_juin_juil._août_sept._oct._nov._déc.`.split(`_`),
     weekStart: 1,
     yearStart: 4,
     formats: {
      LT: `HH:mm`,
      LTS: `HH:mm:ss`,
      L: `DD/MM/YYYY`,
      LL: `D MMMM YYYY`,
      LLL: `D MMMM YYYY HH:mm`,
      LLLL: `dddd D MMMM YYYY HH:mm`
     },
     relativeTime: {
      future: `dans %s`,
      past: `il y a %s`,
      s: `quelques secondes`,
      m: `une minute`,
      mm: `%d minutes`,
      h: `une heure`,
      hh: `%d heures`,
      d: `un jour`,
      dd: `%d jours`,
      M: `un mois`,
      MM: `%d mois`,
      y: `un an`,
      yy: `%d ans`
     },
     ordinal: function(e) {
      return `` + e + (e === 1 ? `er` : ``)
     }
    };
   return n.default.locale(r, null, !0), r
  }))
 })),
 te = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r(k()) : typeof define == `function` && define.amd ? define([`dayjs`], r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_locale_it = r(n.dayjs)
  })(e, (function(e) {
   function t(e) {
    return e && typeof e == `object` && `default` in e ? e : {
     default: e
    }
   }
   var n = t(e),
    r = {
     name: `it`,
     weekdays: `domenica_lunedì_martedì_mercoledì_giovedì_venerdì_sabato`.split(`_`),
     weekdaysShort: `dom_lun_mar_mer_gio_ven_sab`.split(`_`),
     weekdaysMin: `do_lu_ma_me_gi_ve_sa`.split(`_`),
     months: `gennaio_febbraio_marzo_aprile_maggio_giugno_luglio_agosto_settembre_ottobre_novembre_dicembre`.split(`_`),
     weekStart: 1,
     monthsShort: `gen_feb_mar_apr_mag_giu_lug_ago_set_ott_nov_dic`.split(`_`),
     formats: {
      LT: `HH:mm`,
      LTS: `HH:mm:ss`,
      L: `DD/MM/YYYY`,
      LL: `D MMMM YYYY`,
      LLL: `D MMMM YYYY HH:mm`,
      LLLL: `dddd D MMMM YYYY HH:mm`
     },
     relativeTime: {
      future: `tra %s`,
      past: `%s fa`,
      s: `qualche secondo`,
      m: `un minuto`,
      mm: `%d minuti`,
      h: `un'ora`,
      hh: `%d ore`,
      d: `un giorno`,
      dd: `%d giorni`,
      M: `un mese`,
      MM: `%d mesi`,
      y: `un anno`,
      yy: `%d anni`
     },
     ordinal: function(e) {
      return e + `º`
     }
    };
   return n.default.locale(r, null, !0), r
  }))
 })),
 H = E(((e, t) => {
  (function(n, r) {
   typeof e == `object` && t !== void 0 ? t.exports = r(k()) : typeof define == `function` && define.amd ? define([`dayjs`], r) : (n = typeof globalThis < `u` ? globalThis : n || self).dayjs_locale_pt = r(n.dayjs)
  })(e, (function(e) {
   function t(e) {
    return e && typeof e == `object` && `default` in e ? e : {
     default: e
    }
   }
   var n = t(e),
    r = {
     name: `pt`,
     weekdays: `domingo_segunda-feira_terça-feira_quarta-feira_quinta-feira_sexta-feira_sábado`.split(`_`),
     weekdaysShort: `dom_seg_ter_qua_qui_sex_sab`.split(`_`),
     weekdaysMin: `Do_2ª_3ª_4ª_5ª_6ª_Sa`.split(`_`),
     months: `janeiro_fevereiro_março_abril_maio_junho_julho_agosto_setembro_outubro_novembro_dezembro`.split(`_`),
     monthsShort: `jan_fev_mar_abr_mai_jun_jul_ago_set_out_nov_dez`.split(`_`),
     ordinal: function(e) {
      return e + `º`
     },
     weekStart: 1,
     yearStart: 4,
     formats: {
      LT: `HH:mm`,
      LTS: `HH:mm:ss`,
      L: `DD/MM/YYYY`,
      LL: `D [de] MMMM [de] YYYY`,
      LLL: `D [de] MMMM [de] YYYY [às] HH:mm`,
      LLLL: `dddd, D [de] MMMM [de] YYYY [às] HH:mm`
     },
     relativeTime: {
      future: `em %s`,
      past: `há %s`,
      s: `alguns segundos`,
      m: `um minuto`,
      mm: `%d minutos`,
      h: `uma hora`,
      hh: `%d horas`,
      d: `um dia`,
      dd: `%d dias`,
      M: `um mês`,
      MM: `%d meses`,
      y: `um ano`,
      yy: `%d anos`
     }
    };
   return n.default.locale(r, null, !0), r
  }))
 })),
 U = O(R());
z(), B(), V(), ee(), te(), H(), M.default.extend(N.default), M.default.extend(P.default), M.default.extend(L), M.default.extend(U.default);

function W() {
 let {
  locale: e
 } = _();

 function t(t) {
  let n = (0, M.default)(t * 1e3).locale(e.value);
  return n.isYesterday() ? n.calendar().split(` `)[0] : n.fromNow()
 }

 function n(t) {
  return (0, M.default)(t * 1e3).locale(e.value).fromNow()
 }

 function r(t, n = `YYYY-MM-DD`) {
  return (0, M.default)(t * 1e3).locale(e.value).format(n)
 }

 function i() {
  return (0, M.default)().unix()
 }
 return {
  dayjs: M.default,
  getTimeAgo: n,
  getTimeAgoWithCustomDateMarkers: t,
  format: r,
  currentTimestamp: i
 }
}
var G = [`data-youtube-id`],
 K = {
  type: `button`,
  class: `lazy-youtube-button`
 },
 q = [`src`],
 J = {
  __name: `LazyVideo`,
  props: {
   filename: {
    type: String,
    required: !0
   },
   isListingVideo: {
    type: Boolean,
    required: !1,
    default: !1
   }
  },
  setup(t) {
   let {
    filename: o,
    isListingVideo: s
   } = i(t), c = n(() => s.value ? `hqdefault` : `maxresdefault`), u = e => {
    let t = e.target;
    t.naturalWidth <= 120 && c.value !== `hqdefault` && (t.src = `https://img.youtube.com/vi/${o.value}/hqdefault.jpg`)
   };
   return (t, n) => (l(), e(`div`, {
    class: `embed-container youtube lazy`,
    "data-youtube-id": a(o)
   }, [r(`button`, K, [r(`img`, {
    src: `https://img.youtube.com/vi/${a(o)}/${a(c)}.jpg`,
    alt: `Youtube video`,
    loading: `lazy`,
    onLoad: u
   }, null, 40, q), n[0] ||= r(`span`, {
    class: `lazy-youtube-play`
   }, null, -1)])], 8, G))
  }
 },
 Y = {
  class: `note-container`
 },
 X = {
  xmlns: `http://www.w3.org/2000/svg`,
  viewBox: `0 0 36 36`
 },
 Z = {
  "stroke-width": `2`
 },
 ne = [`stroke-dasharray`],
 Q = {
  __name: `RatingCircle`,
  props: {
   rating: {
    type: Number,
    required: !0
   }
  },
  setup(t) {
   let i = t,
    o = n(() => i.rating < 4 ? `` : i.rating < 7 ? `medium` : `high`),
    s = n(() => Math.max(0, Math.min(100, i.rating * 10)));
   return (n, i) => (l(), e(`div`, Y, [(l(), e(`svg`, X, [r(`g`, Z, [i[0] ||= r(`circle`, {
    r: `16`,
    cx: `18`,
    cy: `18`,
    fill: `none`,
    class: `circle-meter`
   }, null, -1), r(`circle`, {
    r: `16`,
    cx: `18`,
    cy: `18`,
    fill: `none`,
    pathLength: `100`,
    "stroke-dasharray": `${a(s)} 100`,
    class: d([`circle-meter-bar`, a(o)])
   }, null, 10, ne)])])), r(`div`, {
    class: d([`ig-search-reviews-avg`, `rate`, a(o)])
   }, u(t.rating), 3)]))
  }
 },
 re = {
  key: 2,
  class: `cover`
 },
 ie = [`srcset`, `media`],
 ae = [`loading`, `src`, `alt`],
 oe = {
  class: `content-news`
 },
 se = {
  class: `news-info`
 },
 ce = {
  key: 0,
  class: `tag-trending`
 },
 le = {
  key: 1,
  class: `tag-trending`
 },
 ue = {
  class: `tag-time`
 },
 de = {
  class: `title`
 },
 fe = [`innerHTML`],
 pe = {
  key: 0,
  class: `article-data`
 },
 $ = {
  key: 0,
  class: `comments`
 },
 me = {
  key: 1,
  class: `reactions`
 },
 he = {
  key: 2,
  class: `videos`
 },
 ge = {
  key: 3,
  class: `pictures`
 },
 _e = {
  key: 0,
  class: `listing-separator listing-separator-unseen`
 },
 ve = {
  key: 1
 },
 ye = {
  __name: `ListingCard`,
  props: {
   article: {
    type: Object,
    required: !0
   },
   canDisplayVideo: {
    type: Boolean,
    default: !0
   },
   canShowSeparator: {
    type: Boolean,
    default: !1
   }
  },
  setup(_) {
   let {
    getTimeAgoWithCustomDateMarkers: b,
    getTimeAgo: x
   } = W(), {
    buildMediaUrl: S,
    buildArticleRoute: C
   } = g(), {
    Medias: w,
    MediasType: T,
    getMediaSrcset: E,
    getMediaOriginalSize: D
   } = m(), {
    t: O
   } = h(), {
    isDesktop: k
   } = y(), {
    article: A,
    canDisplayVideo: j,
    canShowSeparator: M
   } = i(_), N = n(() => j.value && A.value.video_filename !== null), P = n(() => A.value.is_highlighted && (A.value.is_breaking_news || k.value)), F = n(() => A.value.is_breaking_news || A.value.is_story_type ? T.HIGHLIGHT : T.LISTING), I = A.value.video_count + A.value.embed_video_count, L = n(() => I > 1), R = n(() => A.value.is_review_type && A.value.rating !== null && A.value.rating !== void 0), z = n(() => A.value.is_review_type);
   return (n, i) => {
    let m = v;
    return l(), e(c, null, [r(`article`, null, [t(m, {
     to: a(C)(a(A)),
     class: d([`item`, {
      "breaking-news": a(A).is_breaking_news,
      highlighted: a(P),
      "video-news": a(A).video_filename,
      "video-ready": a(A).canPlayVideo,
      review: a(z)
     }])
    }, {
     default: f(() => [a(R) ? (l(), o(Q, {
      key: 0,
      rating: a(A).rating
     }, null, 8, [`rating`])) : p(``, !0), a(N) ? (l(), o(J, {
      key: 1,
      filename: a(A).video_filename,
      "is-listing-video": !0
     }, null, 8, [`filename`])) : (l(), e(`picture`, re, [(l(!0), e(c, null, s(a(E)(a(w).COVER, a(F)), t => (l(), e(`source`, {
      srcset: a(S)(a(A).id, a(A).seo_name, a(A).cover_filename, a(w).COVER, t.size),
      media: `(max-width: ${t.maxWidth}px)`
     }, null, 8, ie))), 256)), r(`img`, {
      itemprop: `image`,
      width: `100%`,
      height: `100%`,
      loading: a(A).is_breaking_news === !1 ? `lazy` : null,
      src: a(S)(a(A).id, a(A).seo_name, a(A).cover_filename, a(w).COVER, a(D)(a(w).COVER, a(F))),
      alt: a(A).title
     }, null, 8, ae)])), r(`div`, oe, [r(`div`, se, [a(A).is_breaking_news ? (l(), e(`div`, ce, [...i[0] ||= [r(`div`, {
      class: `icon-fire icon-xs`
     }, null, -1), r(`span`, {
      class: `type`
     }, ` Trending `, -1)]])) : a(A).is_story_type ? (l(), e(`div`, le, [...i[1] ||= [r(`div`, {
      class: `icon-news icon-xs`
     }, null, -1), r(`span`, {
      class: `type`
     }, ` Story `, -1)]])) : p(``, !0), r(`span`, ue, u(a(b)(a(A).published_at)), 1)]), r(`div`, de, u(a(A).title), 1), r(`div`, {
      class: `text`,
      innerHTML: a(A).text_preview
     }, null, 8, fe), a(A).comment_count || a(A).reaction_count || a(L) || a(A).image_count ? (l(), e(`div`, pe, [a(A).comment_count ? (l(), e(`div`, $, [i[2] ||= r(`div`, {
      class: `icon-comment icon-xs`
     }, null, -1), r(`span`, null, u(a(A).comment_count), 1)])) : p(``, !0), a(A).reaction_count ? (l(), e(`div`, me, [i[3] ||= r(`div`, {
      class: `icon-smiley icon-xs`
     }, null, -1), r(`span`, null, u(a(A).reaction_count), 1)])) : p(``, !0), a(L) ? (l(), e(`div`, he, [i[4] ||= r(`div`, {
      class: `icon-video icon-xs`
     }, null, -1), r(`span`, null, u(a(I)), 1)])) : p(``, !0), a(A).image_count ? (l(), e(`div`, ge, [i[5] ||= r(`div`, {
      class: `icon-picture icon-xs`
     }, null, -1), r(`span`, null, u(a(A).image_count), 1)])) : p(``, !0)])) : p(``, !0)])]),
     _: 1
    }, 8, [`to`, `class`])]), a(M) ? (l(), e(`div`, _e, [r(`span`, null, u(a(O)(`_NEWSHOME_UNSEEN_NEWS_`)), 1)])) : (l(), e(`hr`, ve))], 64)
   }
  }
 };
export {
 W as i, Q as n, J as r, ye as t
};