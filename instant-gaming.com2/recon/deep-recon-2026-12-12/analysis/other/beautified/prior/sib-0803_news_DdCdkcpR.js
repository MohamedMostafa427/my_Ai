import {
 _ as je
} from "./Cl6kmAhr.js";
import {
 D as ke,
 f as V,
 c as k,
 o as S,
 a as v,
 h as a,
 C as he,
 t as U,
 a4 as Oe,
 j as qe,
 L as Ae,
 n as We,
 b as Ee,
 w as ze,
 x as Me,
 y as G,
 F as ye,
 B as Ce
} from "#entry";
import {
 u as Fe
} from "./j1fBrAyu.js";
const Ne = ["data-youtube-id"],
 Re = {
  type: "button",
  class: "lazy-youtube-button"
 },
 Ve = ["src"],
 Ie = {
  __name: "LazyVideo",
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
  setup(_) {
   const $ = _,
    {
     filename: u,
     isListingVideo: o
    } = ke($),
    f = V(() => o.value ? "hqdefault" : "maxresdefault"),
    d = e => {
     const D = e.target;
     D.naturalWidth <= 120 && f.value !== "hqdefault" && (D.src = `https://img.youtube.com/vi/${u.value}/hqdefault.jpg`)
    };
   return (e, D) => (S(), k("div", {
    class: "embed-container youtube lazy",
    "data-youtube-id": a(u)
   }, [v("button", Re, [v("img", {
    src: `https://img.youtube.com/vi/${a(u)}/${a(f)}.jpg`,
    alt: "Youtube video",
    loading: "lazy",
    onLoad: d
   }, null, 40, Ve), D[0] || (D[0] = v("span", {
    class: "lazy-youtube-play"
   }, null, -1))])], 8, Ne))
  }
 },
 Je = {
  class: "note-container"
 },
 Be = {
  xmlns: "http://www.w3.org/2000/svg",
  viewBox: "0 0 36 36"
 },
 Ue = {
  "stroke-width": "2"
 },
 Pe = ["stroke-dasharray"],
 Ze = {
  __name: "RatingCircle",
  props: {
   rating: {
    type: Number,
    required: !0
   }
  },
  setup(_) {
   const $ = _,
    u = V(() => $.rating < 4 ? "" : $.rating < 7 ? "medium" : "high"),
    o = V(() => Math.max(0, Math.min(100, $.rating * 10)));
   return (f, d) => (S(), k("div", Je, [(S(), k("svg", Be, [v("g", Ue, [d[0] || (d[0] = v("circle", {
    r: "16",
    cx: "18",
    cy: "18",
    fill: "none",
    class: "circle-meter"
   }, null, -1)), v("circle", {
    r: "16",
    cx: "18",
    cy: "18",
    fill: "none",
    pathLength: "100",
    "stroke-dasharray": `${a(o)} 100`,
    class: he(["circle-meter-bar", a(u)])
   }, null, 10, Pe)])])), v("div", {
    class: he(["ig-search-reviews-avg", "rate", a(u)])
   }, U(_.rating), 3)]))
  }
 };

function fe(_) {
 return _ && _.__esModule && Object.prototype.hasOwnProperty.call(_, "default") ? _.default : _
}
var se = {
  exports: {}
 },
 Ge = se.exports,
 ve;

function K() {
 return ve || (ve = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o()
  })(Ge, (function() {
   var u = 1e3,
    o = 6e4,
    f = 36e5,
    d = "millisecond",
    e = "second",
    D = "minute",
    M = "hour",
    h = "day",
    g = "week",
    r = "month",
    T = "quarter",
    H = "year",
    O = "date",
    q = "Invalid Date",
    E = /^(\d{4})[-/]?(\d{1,2})?[-/]?(\d{0,2})[Tt\s]*(\d{1,2})?:?(\d{1,2})?:?(\d{1,2})?[.:]?(\d+)?$/,
    F = /\[([^\]]+)]|Y{1,4}|M{1,4}|D{1,2}|d{1,4}|H{1,2}|h{1,2}|a|A|m{1,2}|s{1,2}|Z{1,2}|SSS/g,
    z = {
     name: "en",
     weekdays: "Sunday_Monday_Tuesday_Wednesday_Thursday_Friday_Saturday".split("_"),
     months: "January_February_March_April_May_June_July_August_September_October_November_December".split("_"),
     ordinal: function(l) {
      var s = ["th", "st", "nd", "rd"],
       t = l % 100;
      return "[" + l + (s[(t - 20) % 10] || s[t] || s[0]) + "]"
     }
    },
    N = function(l, s, t) {
     var i = String(l);
     return !i || i.length >= s ? l : "" + Array(s + 1 - i.length).join(t) + l
    },
    R = {
     s: N,
     z: function(l) {
      var s = -l.utcOffset(),
       t = Math.abs(s),
       i = Math.floor(t / 60),
       n = t % 60;
      return (s <= 0 ? "+" : "-") + N(i, 2, "0") + ":" + N(n, 2, "0")
     },
     m: function l(s, t) {
      if (s.date() < t.date()) return -l(t, s);
      var i = 12 * (t.year() - s.year()) + (t.month() - s.month()),
       n = s.clone().add(i, r),
       m = t - n < 0,
       c = s.clone().add(i + (m ? -1 : 1), r);
      return +(-(i + (t - n) / (m ? n - c : c - n)) || 0)
     },
     a: function(l) {
      return l < 0 ? Math.ceil(l) || 0 : Math.floor(l)
     },
     p: function(l) {
      return {
       M: r,
       y: H,
       w: g,
       d: h,
       D: O,
       h: M,
       m: D,
       s: e,
       ms: d,
       Q: T
      } [l] || String(l || "").toLowerCase().replace(/s$/, "")
     },
     u: function(l) {
      return l === void 0
     }
    },
    j = "en",
    y = {};
   y[j] = z;
   var J = "$isDayjsObject",
    C = function(l) {
     return l instanceof re || !(!l || !l[J])
    },
    te = function l(s, t, i) {
     var n;
     if (!s) return j;
     if (typeof s == "string") {
      var m = s.toLowerCase();
      y[m] && (n = m), t && (y[m] = t, n = m);
      var c = s.split("-");
      if (!n && c.length > 1) return l(c[0])
     } else {
      var Y = s.name;
      y[Y] = s, n = Y
     }
     return !i && n && (j = n), n || !i && j
    },
    L = function(l, s) {
     if (C(l)) return l.clone();
     var t = typeof s == "object" ? s : {};
     return t.date = l, t.args = arguments, new re(t)
    },
    p = R;
   p.l = te, p.i = C, p.w = function(l, s) {
    return L(l, {
     locale: s.$L,
     utc: s.$u,
     x: s.$x,
     $offset: s.$offset
    })
   };
   var re = (function() {
     function l(t) {
      this.$L = te(t.locale, null, !0), this.parse(t), this.$x = this.$x || t.x || {}, this[J] = !0
     }
     var s = l.prototype;
     return s.parse = function(t) {
      this.$d = (function(i) {
       var n = i.date,
        m = i.utc;
       if (n === null) return new Date(NaN);
       if (p.u(n)) return new Date;
       if (n instanceof Date) return new Date(n);
       if (typeof n == "string" && !/Z$/i.test(n)) {
        var c = n.match(E);
        if (c) {
         var Y = c[2] - 1 || 0,
          x = (c[7] || "0").substring(0, 3);
         return m ? new Date(Date.UTC(c[1], Y, c[3] || 1, c[4] || 0, c[5] || 0, c[6] || 0, x)) : new Date(c[1], Y, c[3] || 1, c[4] || 0, c[5] || 0, c[6] || 0, x)
        }
       }
       return new Date(n)
      })(t), this.init()
     }, s.init = function() {
      var t = this.$d;
      this.$y = t.getFullYear(), this.$M = t.getMonth(), this.$D = t.getDate(), this.$W = t.getDay(), this.$H = t.getHours(), this.$m = t.getMinutes(), this.$s = t.getSeconds(), this.$ms = t.getMilliseconds()
     }, s.$utils = function() {
      return p
     }, s.isValid = function() {
      return this.$d.toString() !== q
     }, s.isSame = function(t, i) {
      var n = L(t);
      return this.startOf(i) <= n && n <= this.endOf(i)
     }, s.isAfter = function(t, i) {
      return L(t) < this.startOf(i)
     }, s.isBefore = function(t, i) {
      return this.endOf(i) < L(t)
     }, s.$g = function(t, i, n) {
      return p.u(t) ? this[i] : this.set(n, t)
     }, s.unix = function() {
      return Math.floor(this.valueOf() / 1e3)
     }, s.valueOf = function() {
      return this.$d.getTime()
     }, s.startOf = function(t, i) {
      var n = this,
       m = !!p.u(i) || i,
       c = p.p(t),
       Y = function(Z, A) {
        var B = p.w(n.$u ? Date.UTC(n.$y, A, Z) : new Date(n.$y, A, Z), n);
        return m ? B : B.endOf(h)
       },
       x = function(Z, A) {
        return p.w(n.toDate()[Z].apply(n.toDate("s"), (m ? [0, 0, 0, 0] : [23, 59, 59, 999]).slice(A)), n)
       },
       b = this.$W,
       w = this.$M,
       W = this.$D,
       Q = "set" + (this.$u ? "UTC" : "");
      switch (c) {
       case H:
        return m ? Y(1, 0) : Y(31, 11);
       case r:
        return m ? Y(1, w) : Y(0, w + 1);
       case g:
        var P = this.$locale().weekStart || 0,
         X = (b < P ? b + 7 : b) - P;
        return Y(m ? W - X : W + (6 - X), w);
       case h:
       case O:
        return x(Q + "Hours", 0);
       case M:
        return x(Q + "Minutes", 1);
       case D:
        return x(Q + "Seconds", 2);
       case e:
        return x(Q + "Milliseconds", 3);
       default:
        return this.clone()
      }
     }, s.endOf = function(t) {
      return this.startOf(t, !1)
     }, s.$set = function(t, i) {
      var n, m = p.p(t),
       c = "set" + (this.$u ? "UTC" : ""),
       Y = (n = {}, n[h] = c + "Date", n[O] = c + "Date", n[r] = c + "Month", n[H] = c + "FullYear", n[M] = c + "Hours", n[D] = c + "Minutes", n[e] = c + "Seconds", n[d] = c + "Milliseconds", n)[m],
       x = m === h ? this.$D + (i - this.$W) : i;
      if (m === r || m === H) {
       var b = this.clone().set(O, 1);
       b.$d[Y](x), b.init(), this.$d = b.set(O, Math.min(this.$D, b.daysInMonth())).$d
      } else Y && this.$d[Y](x);
      return this.init(), this
     }, s.set = function(t, i) {
      return this.clone().$set(t, i)
     }, s.get = function(t) {
      return this[p.p(t)]()
     }, s.add = function(t, i) {
      var n, m = this;
      t = Number(t);
      var c = p.p(i),
       Y = function(w) {
        var W = L(m);
        return p.w(W.date(W.date() + Math.round(w * t)), m)
       };
      if (c === r) return this.set(r, this.$M + t);
      if (c === H) return this.set(H, this.$y + t);
      if (c === h) return Y(1);
      if (c === g) return Y(7);
      var x = (n = {}, n[D] = o, n[M] = f, n[e] = u, n)[c] || 1,
       b = this.$d.getTime() + t * x;
      return p.w(b, this)
     }, s.subtract = function(t, i) {
      return this.add(-1 * t, i)
     }, s.format = function(t) {
      var i = this,
       n = this.$locale();
      if (!this.isValid()) return n.invalidDate || q;
      var m = t || "YYYY-MM-DDTHH:mm:ssZ",
       c = p.z(this),
       Y = this.$H,
       x = this.$m,
       b = this.$M,
       w = n.weekdays,
       W = n.months,
       Q = n.meridiem,
       P = function(A, B, ee, ne) {
        return A && (A[B] || A(i, m)) || ee[B].slice(0, ne)
       },
       X = function(A) {
        return p.s(Y % 12 || 12, A, "0")
       },
       Z = Q || function(A, B, ee) {
        var ne = A < 12 ? "AM" : "PM";
        return ee ? ne.toLowerCase() : ne
       };
      return m.replace(F, (function(A, B) {
       return B || (function(ee) {
        switch (ee) {
         case "YY":
          return String(i.$y).slice(-2);
         case "YYYY":
          return p.s(i.$y, 4, "0");
         case "M":
          return b + 1;
         case "MM":
          return p.s(b + 1, 2, "0");
         case "MMM":
          return P(n.monthsShort, b, W, 3);
         case "MMMM":
          return P(W, b);
         case "D":
          return i.$D;
         case "DD":
          return p.s(i.$D, 2, "0");
         case "d":
          return String(i.$W);
         case "dd":
          return P(n.weekdaysMin, i.$W, w, 2);
         case "ddd":
          return P(n.weekdaysShort, i.$W, w, 3);
         case "dddd":
          return w[i.$W];
         case "H":
          return String(Y);
         case "HH":
          return p.s(Y, 2, "0");
         case "h":
          return X(1);
         case "hh":
          return X(2);
         case "a":
          return Z(Y, x, !0);
         case "A":
          return Z(Y, x, !1);
         case "m":
          return String(x);
         case "mm":
          return p.s(x, 2, "0");
         case "s":
          return String(i.$s);
         case "ss":
          return p.s(i.$s, 2, "0");
         case "SSS":
          return p.s(i.$ms, 3, "0");
         case "Z":
          return c
        }
        return null
       })(A) || c.replace(":", "")
      }))
     }, s.utcOffset = function() {
      return 15 * -Math.round(this.$d.getTimezoneOffset() / 15)
     }, s.diff = function(t, i, n) {
      var m, c = this,
       Y = p.p(i),
       x = L(t),
       b = (x.utcOffset() - this.utcOffset()) * o,
       w = this - x,
       W = function() {
        return p.m(c, x)
       };
      switch (Y) {
       case H:
        m = W() / 12;
        break;
       case r:
        m = W();
        break;
       case T:
        m = W() / 3;
        break;
       case g:
        m = (w - b) / 6048e5;
        break;
       case h:
        m = (w - b) / 864e5;
        break;
       case M:
        m = w / f;
        break;
       case D:
        m = w / o;
        break;
       case e:
        m = w / u;
        break;
       default:
        m = w
      }
      return n ? m : p.a(m)
     }, s.daysInMonth = function() {
      return this.endOf(r).$D
     }, s.$locale = function() {
      return y[this.$L]
     }, s.locale = function(t, i) {
      if (!t) return this.$L;
      var n = this.clone(),
       m = te(t, i, !0);
      return m && (n.$L = m), n
     }, s.clone = function() {
      return p.w(this.$d, this)
     }, s.toDate = function() {
      return new Date(this.valueOf())
     }, s.toJSON = function() {
      return this.isValid() ? this.toISOString() : null
     }, s.toISOString = function() {
      return this.$d.toISOString()
     }, s.toString = function() {
      return this.$d.toUTCString()
     }, l
    })(),
    pe = re.prototype;
   return L.prototype = pe, [
    ["$ms", d],
    ["$s", e],
    ["$m", D],
    ["$H", M],
    ["$W", h],
    ["$M", r],
    ["$y", H],
    ["$D", O]
   ].forEach((function(l) {
    pe[l[1]] = function(s) {
     return this.$g(s, l[0], l[1])
    }
   })), L.extend = function(l, s) {
    return l.$i || (l(s, re, L), l.$i = !0), L
   }, L.locale = te, L.isDayjs = C, L.unix = function(l) {
    return L(1e3 * l)
   }, L.en = y[j], L.Ls = y, L.p = {}, L
  }))
 })(se)), se.exports
}
var Qe = K();
const I = fe(Qe);
var ae = {
  exports: {}
 },
 Ke = ae.exports,
 ge;

function Xe() {
 return ge || (ge = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o()
  })(Ke, (function() {
   return function(u, o, f) {
    u = u || {};
    var d = o.prototype,
     e = {
      future: "in %s",
      past: "%s ago",
      s: "a few seconds",
      m: "a minute",
      mm: "%d minutes",
      h: "an hour",
      hh: "%d hours",
      d: "a day",
      dd: "%d days",
      M: "a month",
      MM: "%d months",
      y: "a year",
      yy: "%d years"
     };

    function D(h, g, r, T) {
     return d.fromToBase(h, g, r, T)
    }
    f.en.relativeTime = e, d.fromToBase = function(h, g, r, T, H) {
     for (var O, q, E, F = r.$locale().relativeTime || e, z = u.thresholds || [{
       l: "s",
       r: 44,
       d: "second"
      }, {
       l: "m",
       r: 89
      }, {
       l: "mm",
       r: 44,
       d: "minute"
      }, {
       l: "h",
       r: 89
      }, {
       l: "hh",
       r: 21,
       d: "hour"
      }, {
       l: "d",
       r: 35
      }, {
       l: "dd",
       r: 25,
       d: "day"
      }, {
       l: "M",
       r: 45
      }, {
       l: "MM",
       r: 10,
       d: "month"
      }, {
       l: "y",
       r: 17
      }, {
       l: "yy",
       d: "year"
      }], N = z.length, R = 0; R < N; R += 1) {
      var j = z[R];
      j.d && (O = T ? f(h).diff(r, j.d, !0) : r.diff(h, j.d, !0));
      var y = (u.rounding || Math.round)(Math.abs(O));
      if (E = O > 0, y <= j.r || !j.r) {
       y <= 1 && R > 0 && (j = z[R - 1]);
       var J = F[j.l];
       H && (y = H("" + y)), q = typeof J == "string" ? J.replace("%d", y) : J(y, g, j.l, E);
       break
      }
     }
     if (g) return q;
     var C = E ? F.future : F.past;
     return typeof C == "function" ? C(q) : C.replace("%s", q)
    }, d.to = function(h, g) {
     return D(h, g, this, !0)
    }, d.from = function(h, g) {
     return D(h, g, this)
    };
    var M = function(h) {
     return h.$u ? f.utc() : f()
    };
    d.toNow = function(h) {
     return this.to(M(this), h)
    }, d.fromNow = function(h) {
     return this.from(M(this), h)
    }
   }
  }))
 })(ae)), ae.exports
}
var et = Xe();
const tt = fe(et);
var ie = {
  exports: {}
 },
 rt = ie.exports,
 Ye;

function nt() {
 return Ye || (Ye = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o()
  })(rt, (function() {
   var u = {
    LTS: "h:mm:ss A",
    LT: "h:mm A",
    L: "MM/DD/YYYY",
    LL: "MMMM D, YYYY",
    LLL: "MMMM D, YYYY h:mm A",
    LLLL: "dddd, MMMM D, YYYY h:mm A"
   };
   return function(o, f, d) {
    var e = f.prototype,
     D = e.format;
    d.en.formats = u, e.format = function(M) {
     M === void 0 && (M = "YYYY-MM-DDTHH:mm:ssZ");
     var h = this.$locale().formats,
      g = (function(r, T) {
       return r.replace(/(\[[^\]]+])|(LTS?|l{1,4}|L{1,4})/g, (function(H, O, q) {
        var E = q && q.toUpperCase();
        return O || T[q] || u[q] || T[E].replace(/(\[[^\]]+])|(MMMM|MM|DD|dddd)/g, (function(F, z, N) {
         return z || N.slice(1)
        }))
       }))
      })(M, h === void 0 ? {} : h);
     return D.call(this, g)
    }
   }
  }))
 })(ie)), ie.exports
}
var st = nt();
const at = fe(st),
 Te = {
  en: {
   lastDay: "[Yesterday at] h:mm A",
   sameDay: "[Today at] h:mm A",
   nextDay: "[Tomorrow at] h:mm A",
   nextWeek: "dddd [at] h:mm A",
   lastWeek: "[Last] dddd [at] h:mm A",
   sameElse: "MM/DD/YYYY"
  },
  de: {
   lastDay: "[Gestern um] HH:mm",
   sameDay: "[Heute um] HH:mm",
   nextDay: "[Morgen um] HH:mm",
   nextWeek: "dddd [um] HH:mm",
   lastWeek: "[Letzten] dddd [um] HH:mm",
   sameElse: "DD.MM.YYYY"
  },
  es: {
   lastDay: "[Ayer a las] H:mm",
   sameDay: "[Hoy a las] H:mm",
   nextDay: "[Mañana a las] H:mm",
   nextWeek: "dddd [a las] H:mm",
   lastWeek: "[El] dddd [pasado a las] H:mm",
   sameElse: "DD/MM/YYYY"
  },
  fr: {
   lastDay: "[Hier à] HH:mm",
   sameDay: "[Aujourd'hui à] HH:mm",
   nextDay: "[Demain à] HH:mm",
   nextWeek: "dddd [à] HH:mm",
   lastWeek: "dddd [dernier à] HH:mm",
   sameElse: "DD/MM/YYYY"
  },
  it: {
   lastDay: "[Ieri alle] HH:mm",
   sameDay: "[Oggi alle] HH:mm",
   nextDay: "[Domani alle] HH:mm",
   nextWeek: "dddd [alle] HH:mm",
   lastWeek: "[Lo scorso] dddd [alle] HH:mm",
   sameElse: "DD/MM/YYYY"
  },
  pt: {
   lastDay: "[Ontem às] HH:mm",
   sameDay: "[Hoje às] HH:mm",
   nextDay: "[Amanhã às] HH:mm",
   nextWeek: "dddd [às] HH:mm",
   lastWeek: "dddd [passado às] HH:mm",
   sameElse: "DD/MM/YYYY"
  },
  br: {
   lastDay: "[Ontem às] HH:mm",
   sameDay: "[Hoje às] HH:mm",
   nextDay: "[Amanhã às] HH:mm",
   nextWeek: "dddd [às] HH:mm",
   lastWeek: "dddd [passado às] HH:mm",
   sameElse: "DD/MM/YYYY"
  }
 },
 De = Te.en,
 it = (_, $, u) => {
  const o = $.prototype;
  o.calendar = function(f, d) {
   const e = this.$locale().name || "en",
    D = Te[e] || De,
    M = d || D,
    h = u(f || void 0).startOf("d"),
    g = this.diff(h, "d", !0),
    r = "sameElse",
    T = g < -6 ? r : g < -1 ? "lastWeek" : g < 0 ? "lastDay" : g < 1 ? "sameDay" : g < 2 ? "nextDay" : g < 7 ? "nextWeek" : r,
    H = M[T] || D[T] || De[T];
   return typeof H == "function" ? H.call(this, u()) : this.format(H)
  }
 };
var oe = {
  exports: {}
 },
 ot = oe.exports,
 $e;

function ut() {
 return $e || ($e = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o()
  })(ot, (function() {
   return function(u, o, f) {
    o.prototype.isYesterday = function() {
     var d = "YYYY-MM-DD",
      e = f().subtract(1, "day");
     return this.format(d) === e.format(d)
    }
   }
  }))
 })(oe)), oe.exports
}
var dt = ut();
const lt = fe(dt);
var ue = {
  exports: {}
 },
 mt = ue.exports,
 xe;

function ct() {
 return xe || (xe = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o(K())
  })(mt, (function(u) {
   function o(M) {
    return M && typeof M == "object" && "default" in M ? M : {
     default: M
    }
   }
   var f = o(u),
    d = {
     s: "ein paar Sekunden",
     m: ["eine Minute", "einer Minute"],
     mm: "%d Minuten",
     h: ["eine Stunde", "einer Stunde"],
     hh: "%d Stunden",
     d: ["ein Tag", "einem Tag"],
     dd: ["%d Tage", "%d Tagen"],
     M: ["ein Monat", "einem Monat"],
     MM: ["%d Monate", "%d Monaten"],
     y: ["ein Jahr", "einem Jahr"],
     yy: ["%d Jahre", "%d Jahren"]
    };

   function e(M, h, g) {
    var r = d[g];
    return Array.isArray(r) && (r = r[h ? 0 : 1]), r.replace("%d", M)
   }
   var D = {
    name: "de",
    weekdays: "Sonntag_Montag_Dienstag_Mittwoch_Donnerstag_Freitag_Samstag".split("_"),
    weekdaysShort: "So._Mo._Di._Mi._Do._Fr._Sa.".split("_"),
    weekdaysMin: "So_Mo_Di_Mi_Do_Fr_Sa".split("_"),
    months: "Januar_Februar_März_April_Mai_Juni_Juli_August_September_Oktober_November_Dezember".split("_"),
    monthsShort: "Jan._Feb._März_Apr._Mai_Juni_Juli_Aug._Sept._Okt._Nov._Dez.".split("_"),
    ordinal: function(M) {
     return M + "."
    },
    weekStart: 1,
    yearStart: 4,
    formats: {
     LTS: "HH:mm:ss",
     LT: "HH:mm",
     L: "DD.MM.YYYY",
     LL: "D. MMMM YYYY",
     LLL: "D. MMMM YYYY HH:mm",
     LLLL: "dddd, D. MMMM YYYY HH:mm"
    },
    relativeTime: {
     future: "in %s",
     past: "vor %s",
     s: e,
     m: e,
     mm: e,
     h: e,
     hh: e,
     d: e,
     dd: e,
     M: e,
     MM: e,
     y: e,
     yy: e
    }
   };
   return f.default.locale(D, null, !0), D
  }))
 })(ue)), ue.exports
}
ct();
var de = {
  exports: {}
 },
 _t = de.exports,
 He;

function ft() {
 return He || (He = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o()
  })(_t, (function() {
   return {
    name: "en",
    weekdays: "Sunday_Monday_Tuesday_Wednesday_Thursday_Friday_Saturday".split("_"),
    months: "January_February_March_April_May_June_July_August_September_October_November_December".split("_"),
    ordinal: function(u) {
     var o = ["th", "st", "nd", "rd"],
      f = u % 100;
     return "[" + u + (o[(f - 20) % 10] || o[f] || o[0]) + "]"
    }
   }
  }))
 })(de)), de.exports
}
ft();
var le = {
  exports: {}
 },
 ht = le.exports,
 Le;

function pt() {
 return Le || (Le = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o(K())
  })(ht, (function(u) {
   function o(e) {
    return e && typeof e == "object" && "default" in e ? e : {
     default: e
    }
   }
   var f = o(u),
    d = {
     name: "es",
     monthsShort: "ene_feb_mar_abr_may_jun_jul_ago_sep_oct_nov_dic".split("_"),
     weekdays: "domingo_lunes_martes_miércoles_jueves_viernes_sábado".split("_"),
     weekdaysShort: "dom._lun._mar._mié._jue._vie._sáb.".split("_"),
     weekdaysMin: "do_lu_ma_mi_ju_vi_sá".split("_"),
     months: "enero_febrero_marzo_abril_mayo_junio_julio_agosto_septiembre_octubre_noviembre_diciembre".split("_"),
     weekStart: 1,
     formats: {
      LT: "H:mm",
      LTS: "H:mm:ss",
      L: "DD/MM/YYYY",
      LL: "D [de] MMMM [de] YYYY",
      LLL: "D [de] MMMM [de] YYYY H:mm",
      LLLL: "dddd, D [de] MMMM [de] YYYY H:mm"
     },
     relativeTime: {
      future: "en %s",
      past: "hace %s",
      s: "unos segundos",
      m: "un minuto",
      mm: "%d minutos",
      h: "una hora",
      hh: "%d horas",
      d: "un día",
      dd: "%d días",
      M: "un mes",
      MM: "%d meses",
      y: "un año",
      yy: "%d años"
     },
     ordinal: function(e) {
      return e + "º"
     }
    };
   return f.default.locale(d, null, !0), d
  }))
 })(le)), le.exports
}
pt();
var me = {
  exports: {}
 },
 Mt = me.exports,
 be;

function yt() {
 return be || (be = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o(K())
  })(Mt, (function(u) {
   function o(e) {
    return e && typeof e == "object" && "default" in e ? e : {
     default: e
    }
   }
   var f = o(u),
    d = {
     name: "fr",
     weekdays: "dimanche_lundi_mardi_mercredi_jeudi_vendredi_samedi".split("_"),
     weekdaysShort: "dim._lun._mar._mer._jeu._ven._sam.".split("_"),
     weekdaysMin: "di_lu_ma_me_je_ve_sa".split("_"),
     months: "janvier_février_mars_avril_mai_juin_juillet_août_septembre_octobre_novembre_décembre".split("_"),
     monthsShort: "janv._févr._mars_avr._mai_juin_juil._août_sept._oct._nov._déc.".split("_"),
     weekStart: 1,
     yearStart: 4,
     formats: {
      LT: "HH:mm",
      LTS: "HH:mm:ss",
      L: "DD/MM/YYYY",
      LL: "D MMMM YYYY",
      LLL: "D MMMM YYYY HH:mm",
      LLLL: "dddd D MMMM YYYY HH:mm"
     },
     relativeTime: {
      future: "dans %s",
      past: "il y a %s",
      s: "quelques secondes",
      m: "une minute",
      mm: "%d minutes",
      h: "une heure",
      hh: "%d heures",
      d: "un jour",
      dd: "%d jours",
      M: "un mois",
      MM: "%d mois",
      y: "un an",
      yy: "%d ans"
     },
     ordinal: function(e) {
      return "" + e + (e === 1 ? "er" : "")
     }
    };
   return f.default.locale(d, null, !0), d
  }))
 })(me)), me.exports
}
yt();
var ce = {
  exports: {}
 },
 vt = ce.exports,
 Se;

function gt() {
 return Se || (Se = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o(K())
  })(vt, (function(u) {
   function o(e) {
    return e && typeof e == "object" && "default" in e ? e : {
     default: e
    }
   }
   var f = o(u),
    d = {
     name: "it",
     weekdays: "domenica_lunedì_martedì_mercoledì_giovedì_venerdì_sabato".split("_"),
     weekdaysShort: "dom_lun_mar_mer_gio_ven_sab".split("_"),
     weekdaysMin: "do_lu_ma_me_gi_ve_sa".split("_"),
     months: "gennaio_febbraio_marzo_aprile_maggio_giugno_luglio_agosto_settembre_ottobre_novembre_dicembre".split("_"),
     weekStart: 1,
     monthsShort: "gen_feb_mar_apr_mag_giu_lug_ago_set_ott_nov_dic".split("_"),
     formats: {
      LT: "HH:mm",
      LTS: "HH:mm:ss",
      L: "DD/MM/YYYY",
      LL: "D MMMM YYYY",
      LLL: "D MMMM YYYY HH:mm",
      LLLL: "dddd D MMMM YYYY HH:mm"
     },
     relativeTime: {
      future: "tra %s",
      past: "%s fa",
      s: "qualche secondo",
      m: "un minuto",
      mm: "%d minuti",
      h: "un'ora",
      hh: "%d ore",
      d: "un giorno",
      dd: "%d giorni",
      M: "un mese",
      MM: "%d mesi",
      y: "un anno",
      yy: "%d anni"
     },
     ordinal: function(e) {
      return e + "º"
     }
    };
   return f.default.locale(d, null, !0), d
  }))
 })(ce)), ce.exports
}
gt();
var _e = {
  exports: {}
 },
 Yt = _e.exports,
 we;

function Dt() {
 return we || (we = 1, (function(_, $) {
  (function(u, o) {
   _.exports = o(K())
  })(Yt, (function(u) {
   function o(e) {
    return e && typeof e == "object" && "default" in e ? e : {
     default: e
    }
   }
   var f = o(u),
    d = {
     name: "pt",
     weekdays: "domingo_segunda-feira_terça-feira_quarta-feira_quinta-feira_sexta-feira_sábado".split("_"),
     weekdaysShort: "dom_seg_ter_qua_qui_sex_sab".split("_"),
     weekdaysMin: "Do_2ª_3ª_4ª_5ª_6ª_Sa".split("_"),
     months: "janeiro_fevereiro_março_abril_maio_junho_julho_agosto_setembro_outubro_novembro_dezembro".split("_"),
     monthsShort: "jan_fev_mar_abr_mai_jun_jul_ago_set_out_nov_dez".split("_"),
     ordinal: function(e) {
      return e + "º"
     },
     weekStart: 1,
     yearStart: 4,
     formats: {
      LT: "HH:mm",
      LTS: "HH:mm:ss",
      L: "DD/MM/YYYY",
      LL: "D [de] MMMM [de] YYYY",
      LLL: "D [de] MMMM [de] YYYY [às] HH:mm",
      LLLL: "dddd, D [de] MMMM [de] YYYY [às] HH:mm"
     },
     relativeTime: {
      future: "em %s",
      past: "há %s",
      s: "alguns segundos",
      m: "um minuto",
      mm: "%d minutos",
      h: "uma hora",
      hh: "%d horas",
      d: "um dia",
      dd: "%d dias",
      M: "um mês",
      MM: "%d meses",
      y: "um ano",
      yy: "%d anos"
     }
    };
   return f.default.locale(d, null, !0), d
  }))
 })(_e)), _e.exports
}
Dt();
I.extend(tt);
I.extend(at);
I.extend(it);
I.extend(lt);

function $t() {
 const {
  locale: _
 } = Oe();

 function $(d) {
  let e = I(d * 1e3).locale(_.value);
  return e.isYesterday() ? e.calendar().split(" ")[0] : e.fromNow()
 }

 function u(d) {
  return I(d * 1e3).locale(_.value).fromNow()
 }

 function o(d, e = "YYYY-MM-DD") {
  return I(d * 1e3).locale(_.value).format(e)
 }

 function f() {
  return I().unix()
 }
 return {
  dayjs: I,
  getTimeAgo: u,
  getTimeAgoWithCustomDateMarkers: $,
  format: o,
  currentTimestamp: f
 }
}
const xt = {
  key: 2,
  class: "cover"
 },
 Ht = ["srcset", "media"],
 Lt = ["loading", "src", "alt"],
 bt = {
  class: "content-news"
 },
 St = {
  class: "badge"
 },
 wt = {
  key: 0,
  class: "tag-trending"
 },
 kt = {
  key: 1,
  class: "tag-trending"
 },
 Tt = {
  class: "tag-time"
 },
 jt = {
  class: "title"
 },
 Ot = ["innerHTML"],
 qt = {
  key: 0,
  class: "article-data"
 },
 At = {
  key: 0,
  class: "comments"
 },
 Wt = {
  key: 1,
  class: "reactions"
 },
 Et = {
  key: 2,
  class: "videos"
 },
 zt = {
  key: 3,
  class: "pictures"
 },
 Ct = {
  key: 0,
  class: "listing-separator listing-separator-unseen"
 },
 Ft = {
  key: 1
 },
 It = {
  __name: "ListingCard",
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
   const {
    getTimeAgoWithCustomDateMarkers: $
   } = $t(), {
    buildMediaUrl: u,
    buildArticleRoute: o
   } = qe(), {
    Medias: f,
    MediasType: d,
    getMediaSrcset: e,
    getMediaOriginalSize: D
   } = Ae(), {
    t: M
   } = We(), {
    isDesktop: h
   } = Fe(), g = _, {
    article: r,
    canDisplayVideo: T,
    canShowSeparator: H
   } = ke(g), O = V(() => T.value && r.value.video_filename !== null), q = V(() => r.value.is_highlighted && (r.value.is_breaking_news || h.value)), E = V(() => r.value.is_breaking_news || r.value.is_story_type ? d.HIGHLIGHT : d.LISTING);
   let F = r.value.video_count + r.value.embed_video_count;
   const z = V(() => F > 1),
    N = V(() => r.value.is_review_type && r.value.rating !== null && r.value.rating !== void 0),
    R = V(() => r.value.is_review_type);
   return (j, y) => {
    const J = je;
    return S(), k(ye, null, [v("article", null, [Ee(J, {
     to: a(o)(a(r)),
     class: he(["item", {
      "breaking-news": a(r).is_breaking_news,
      highlighted: a(q),
      "video-news": a(r).video_filename,
      "video-ready": a(r).canPlayVideo,
      review: a(R)
     }])
    }, {
     default: ze(() => [a(N) ? (S(), Me(Ze, {
      key: 0,
      rating: a(r).rating
     }, null, 8, ["rating"])) : G("", !0), a(O) ? (S(), Me(Ie, {
      key: 1,
      filename: a(r).video_filename,
      "is-listing-video": !0
     }, null, 8, ["filename"])) : (S(), k("picture", xt, [(S(!0), k(ye, null, Ce(a(e)(a(f).COVER, a(E)), C => (S(), k("source", {
      srcset: a(u)(a(r).id, a(r).seo_name, a(r).cover_filename, a(f).COVER, C.size),
      media: `(max-width: ${C.maxWidth}px)`
     }, null, 8, Ht))), 256)), v("img", {
      itemprop: "image",
      width: "100%",
      height: "100%",
      loading: a(r).is_breaking_news === !1 ? "lazy" : null,
      src: a(u)(a(r).id, a(r).seo_name, a(r).cover_filename, a(f).COVER, a(D)(a(f).COVER, a(E))),
      alt: a(r).title
     }, null, 8, Lt)])), v("div", bt, [v("div", St, [a(r).is_breaking_news ? (S(), k("div", wt, [...y[0] || (y[0] = [v("div", {
      class: "icon-fire icon-xs"
     }, null, -1), v("span", {
      class: "type"
     }, "Trending", -1)])])) : a(r).is_story_type ? (S(), k("div", kt, [...y[1] || (y[1] = [v("div", {
      class: "icon-news icon-xs"
     }, null, -1), v("span", {
      class: "type"
     }, "Story", -1)])])) : G("", !0), v("span", Tt, U(a($)(a(r).published_at)), 1)]), v("div", jt, U(a(r).title), 1), v("div", {
      class: "text",
      innerHTML: a(r).text_preview
     }, null, 8, Ot), a(r).comment_count || a(r).reaction_count || a(z) || a(r).image_count ? (S(), k("div", qt, [a(r).comment_count ? (S(), k("div", At, [y[2] || (y[2] = v("div", {
      class: "icon-comment icon-xs"
     }, null, -1)), v("span", null, U(a(r).comment_count), 1)])) : G("", !0), a(r).reaction_count ? (S(), k("div", Wt, [y[3] || (y[3] = v("div", {
      class: "icon-smiley icon-xs"
     }, null, -1)), v("span", null, U(a(r).reaction_count), 1)])) : G("", !0), a(z) ? (S(), k("div", Et, [y[4] || (y[4] = v("div", {
      class: "icon-video icon-xs"
     }, null, -1)), v("span", null, U(a(F)), 1)])) : G("", !0), a(r).image_count ? (S(), k("div", zt, [y[5] || (y[5] = v("div", {
      class: "icon-picture icon-xs"
     }, null, -1)), v("span", null, U(a(r).image_count), 1)])) : G("", !0)])) : G("", !0)])]),
     _: 1
    }, 8, ["to", "class"])]), a(H) ? (S(), k("div", Ct, [v("span", null, U(a(M)("_NEWSHOME_UNSEEN_NEWS_")), 1)])) : (S(), k("hr", Ft))], 64)
   }
  }
 };
export {
 It as _, Ie as a, Ze as b, $t as u
};