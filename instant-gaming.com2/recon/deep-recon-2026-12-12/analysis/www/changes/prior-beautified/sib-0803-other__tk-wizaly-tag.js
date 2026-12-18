var wiztrack, esvtrack, wiztrack_gtm_plugin;
Date.prototype.getTimeAlias = Date.prototype.getTime,
    function(n) {
        function p(n) {
            try {
                return decodeURIComponent(n)
            } catch (t) {
                return window.unescape(n)
            }
        }

        function ei() {
            return
        }

        function lt(n) {
            return n
        }

        function at(n) {
            return n && (n === !0 || n === 1 || n == "1" || n.toLowerCase() == "true")
        }

        function w(n) {
            return 0 + n && parseInt(n)
        }

        function g() {
            return n.getdate().getTime()
        }

        function oi() {
            return Math.floor(g() / 1e3)
        }

        function u(n, t) {
            return (typeof n == "string" || n instanceof String) && (!t || n != "")
        }

        function h(n) {
            return Array.isArray ? Array.isArray(n) : n instanceof Array
        }

        function b(n) {
            return typeof n == "function"
        }

        function si(n) {
            var t = typeof n;
            return t !== "undefined"
        }

        function nt(t) {
            for (var i = ""; i.length < t;) i += n.rand().toString(16).replace(/^0\./, "");
            return i.substring(0, t)
        }

        function ut(n, t, i) {
            for (var r = i || 0, u = n.length; r < u; r++)
                if (n[r] === t) return r;
            return -1
        }

        function k(n, t) {
            if (n || (n = {}), t)
                for (var i in t) n[i] = t[i];
            return n
        }

        function f(n, t) {
            var u = "";
            if (n) {
                var i = vt.exec(n),
                    r = 1,
                    f = 1;
                if (i)
                    while (r <= i.length) f & t && i[r] && (u += i[r]), r += 1, f *= 2
            }
            return u
        }

        function tt(n, t, i) {
            var r, u, f, e;
            if (i = i || "", t = t || lt, r = "", u = "", n)
                for (f in n) e = t(n[f]), e && (r += u + c(f + i) + "=" + c(e), u = "&");
            return r
        }

        function l(n) {
            for (var i = {}, r = new e("([^?&]+)=([^&]+)", "gi"), t; t = n && r.exec(n);) i[p(t[1])] = p(t[2]);
            return i
        }

        function a(t, i) {
            return p((new e("[?&;]" + t + "=([^&;#]+?)(&|#|;|$)", "gi").exec(i ? i : n.loc.href) || [, ""])[1].replace(/\+/g, "%20")) || null
        }

        function yt(t, i) {
            for (var u = {}, r, o = new e("[?&;]+([^&;#]+?)=([^&;#]+)", "gi"), f = t && new e(t); r = o.exec(i ? i : n.loc.href);)(!f || r[1].match(f)) && (u[r[1]] = p(r[2]));
            return u
        }

        function hi(n, t) {
            return u(n, !0) && u(t, !0) && (n.indexOf(t) >= 0 || t.indexOf(n) >= 0)
        }

        function it(t, i, r, u) {
            try {
                if (s.fetch && (i || n.USEFETCH && !r && !u)) fetch(t, {
                    method: "GET",
                    mode: "no-cors",
                    cache: "no-cache",
                    credentials: i ? "omit" : "include",
                    redirect: "follow",
                    keepalive: !0
                })["catch"](function(t) {
                    return n.err(new Error("fetch : " + t))
                });
                else {
                    var f = new Image;
                    f.width = 1;
                    f.border = "0";
                    f.onload = function() {
                        ei(f)
                    };
                    f.src = t
                }
            } catch (e) {
                r || n.err(new Error("pixel : " + e))
            }
        }

        function ci(n, t, i, r) {
            if (n.addEventListener) return n.addEventListener(t, i, r), !0;
            if (n.attachEvent) return n.attachEvent("on" + t, i);
            n["on" + t] = i
        }

        function pt(n) {
            for (var t = 2166136261, i = 0; i < n.length; ++i) t += (t << 1) + (t << 4) + (t << 7) + (t << 8) + (t << 24), t ^= n.charCodeAt(i);
            return t >>> 0
        }

        function li(n) {
            function l(n, t) {
                return n << t | n >>> 32 - t
            }

            function v(n) {
                for (var i = "", r, t = 7; t >= 0; t--) r = n >>> t * 4 & 15, i += r.toString(16);
                return i
            }
            var y, t, nt, o = [],
                w = 1732584193,
                b = 4023233417,
                k = 2562383102,
                d = 271733878,
                g = 3285377520,
                f, i, r, u, s, h, e, a = [];
            for (n = p(c(n)), e = n.length, t = 0; t < e - 3; t += 4) nt = n.charCodeAt(t) << 24 | n.charCodeAt(t + 1) << 16 | n.charCodeAt(t + 2) << 8 | n.charCodeAt(t + 3), a.push(nt);
            switch (e & 3) {
                case 0:
                    t = 2147483648;
                    break;
                case 1:
                    t = n.charCodeAt(e - 1) << 24 | 8388608;
                    break;
                case 2:
                    t = n.charCodeAt(e - 2) << 24 | n.charCodeAt(e - 1) << 16 | 32768;
                    break;
                case 3:
                    t = n.charCodeAt(e - 3) << 24 | n.charCodeAt(e - 2) << 16 | n.charCodeAt(e - 1) << 8 | 128
            }
            for (a.push(t);
                (a.length & 15) != 14;) a.push(0);
            for (a.push(e >>> 29), a.push(e << 3 & 4294967295), y = 0; y < a.length; y += 16) {
                for (t = 0; t < 16; t++) o[t] = a[y + t];
                for (t = 16; t <= 79; t++) o[t] = l(o[t - 3] ^ o[t - 8] ^ o[t - 14] ^ o[t - 16], 1);
                for (f = w, i = b, r = k, u = d, s = g, t = 0; t <= 19; t++) h = l(f, 5) + (i & r | ~i & u) + s + o[t] + 1518500249 & 4294967295, s = u, u = r, r = l(i, 30), i = f, f = h;
                for (t = 20; t <= 39; t++) h = l(f, 5) + (i ^ r ^ u) + s + o[t] + 1859775393 & 4294967295, s = u, u = r, r = l(i, 30), i = f, f = h;
                for (t = 40; t <= 59; t++) h = l(f, 5) + (i & r | i & u | r & u) + s + o[t] + 2400959708 & 4294967295, s = u, u = r, r = l(i, 30), i = f, f = h;
                for (t = 60; t <= 79; t++) h = l(f, 5) + (i ^ r ^ u) + s + o[t] + 3395469782 & 4294967295, s = u, u = r, r = l(i, 30), i = f, f = h;
                w = w + f & 4294967295;
                b = b + i & 4294967295;
                k = k + r & 4294967295;
                d = d + u & 4294967295;
                g = g + s & 4294967295
            }
            return h = v(w) + v(b) + v(k) + v(d) + v(g), h.toLowerCase()
        }

        function ai(t) {
            for (var r, u, f = n.doc.getElementsByTagName("script"), i = f.length - 1; i >= 0; i--)
                if (r = f[i], u = r.src || "", u.indexOf(t + ".js") > -1 || u.indexOf(t + "_debug.js") > -1) return r;
            return null
        }

        function wt(n) {
            return pt(n)
        }

        function bt(t) {
            return n.SHA == 2 ? sha256(t) : n.SHA == 1 ? li(t) : pt(t).toString(16)
        }

        function yi(n, t) {
            if (t && n) {
                var i = ut(t, n);
                if (i >= 0 && i < t.length - 1) return t[i + 1]
            }
            return undefined
        }

        function r(t, i, r, u, f) {
            var l, o, a, s, h, c;
            try {
                l = ["wzuid", "wzsid", "wzup", "wzvp", "wzcnst"];
                o = n.doc.cookie || "";
                switch (arguments.length) {
                    case 0:
                        return a = v() || {}, s = {}, o.replace(new e("(" + l.join("|") + ")=([^;]*)", "gi"), function(n) {
                            for (var i = [], t = 1; t < arguments.length; t++) i[t - 1] = arguments[t];
                            return s[i[0]] = i[1], n
                        }), k(s, a);
                    case 1:
                        return (h = v(t), h) ? h : (c = o.match(new e("(?:^|;)\\s*" + t + "=([^;]*)")), c !== null ? c[1] : null);
                    default:
                        v(t, i, r, f);
                        kt(t, i, r, u, f)
                }
            } catch (y) {
                return n.err(new Error("invalid cookie operation " + y)), {}
            }
        }

        function kt(t, i, r, u, f) {
            var h;
            if (f || !(n.GDPR_NC <= 2)) {
                var s = n.tld || n.loc.hostname,
                    o = i,
                    e = n.getdate();
                i == null ? e.setDate(e.getDate() - 365) : r ? e.setDate(e.getDate() + 365) : e.setMilliseconds(e.getMilliseconds() + n.SESSION_DUR * 6e4);
                f && (o += "; expires=" + e.toUTCString());
                o += ";path=/";
                s && n.loc.hostname.indexOf(s) != -1 && (o += ";domain=" + s);
                ft == "https:" && (o += ";Secure");
                rt == 1 && (o += ";SameSite = Strict");
                n.doc.cookie = t + "=" + o;
                h = n.CEURL;
                f && rt == 2 && h && !u && r && i && s == n.tld && h.indexOf(s) > -1 && it(h + t + "?" + n.rand().toString(16).substr(-10), !1, !1, !0)
            }
        }

        function v(t, i, r, u) {
            var h, o, c;
            try {
                r = r && u;
                var s = ["wzuid", "wzsid", "wzup", "wzvp", "wzts", "wzcnst"],
                    e = window.sessionStorage,
                    f = window.localStorage,
                    l = Date.now();
                if (!e && !f) return null;
                switch (arguments.length) {
                    case 0:
                        h = {};

                        function a(n) {
                            var t, i;
                            if (n)
                                for (t = 0; t < s.length; t++) i = n.getItem(s[t]), i && (h[s[t]] = i)
                        }
                        return a(e), a(f), h;
                    case 1:
                        return (e ? e.getItem(t) : null) || (f ? f.getItem(t) : null);
                    default:
                        if (!u && n.GDPR_NC <= 2) return;
                        o = r ? f : e;
                        c = r ? e : f;
                        i === null ? o && o.removeItem(t) : o && o.setItem(t, i);
                        c && c.removeItem(t);
                        t == "wzuid" && r && f && f.setItem("wzts", l.toString())
                }
            } catch (a) {
                return n.err(new Error("invalid storage operation " + a)), null
            }
        }

        function pi() {
            return r("wzuid")
        }

        function dt(t) {
            return n.URL + "/" + t + ".gif"
        }

        function gt(t, i, r) {
            return t === "translate.googleusercontent.com" ? (r === "" && (r = i), i = a("u", i), t = f(i, 8)) : (t === "cc.bingj.com" || t === "webcache.googleusercontent.com" || t.slice(0, 5) === "74.6.") && (i = n.doc.links[0].href, t = f(i, 8)), [t, i, r]
        }

        function o(n) {
            var t = a("wiz_product") || a("esv_product") || a("utm_product"),
                i;
            return n < 0 ? t : t && (i = t.split("|"), i.length > n) ? i[n] : ""
        }

        function ni(n) {
            return h(n) && n.length >= 0 && (n = n[0]), typeof n == "object" && n.hasOwnProperty("left") && n.hasOwnProperty("op")
        }

        function ti(n) {
            if (!ni(n)) return -1;
            if (h(n)) {
                for (var t = 0; t < n.length; t++)
                    if (ti(n[t]) > -1) return t;
                return -1
            }
            return u(n.left) ? n.left.match("^@(on|one|bind):") != null ? 0 : -1 : -1
        }

        function d(t, i) {
            var s, c, r, f, l;
            try {
                if (!t) return !0;
                if (h(t)) {
                    if (t.length == 0) return !0;
                    for (s = 0; s < t.length; s++)
                        if (!d(t[s], i)) return !1;
                    return !0
                }
                var o = (t.op || "").toLowerCase(),
                    a = o.indexOf("!") == 0,
                    e = function(n) {
                        return n
                    };
                a && (o = o.substr(1), e = function(n) {
                    return !n
                });
                c = o.indexOf("_") == 0;
                c && (o = o.substr(1));
                r = i(t.left);
                f = i(t.right);
                (u(r) || u(f)) && (r = String(r), f = String(f));
                c && u(r) && (r = r ? r.toLowerCase() : r);
                c && u(f) && (f = f ? f.toLowerCase() : f);
                switch (o) {
                    case "":
                        return e(r != !1);
                    case "=":
                    case "==":
                    case "eq":
                        return e(r == f);
                    case ">":
                    case "gt":
                        return e(r > f);
                    case ">=":
                    case "gte":
                        return e(r >= f);
                    case "<":
                    case "lt":
                        return e(r < f);
                    case "<=":
                    case "lte":
                        return e(r <= f);
                    case "def":
                        return e(r !== undefined && r !== null && r !== "");
                    case "tru":
                        return e(at(r));
                    case "ct":
                        return e(r.indexOf(f) >= 0);
                    case "sw":
                        return e(r.indexOf(f) == 0);
                    case "ew":
                        return e(r.lastIndexOf(f) == r.length - f.length && r.lastIndexOf(f) != -1);
                    case "mt":
                        return l = r.match(f), e(l != null && l.length > 0);
                    case "and":
                        return e(r.every(function(n) {
                            return d(n, i)
                        }));
                    case "or":
                        return e(!r.every(function(n) {
                            return !d(n, i)
                        }))
                }
                return !1
            } catch (v) {
                n.err(v)
            }
        }

        function ii(n) {
            return ("0000000" + n.toString(16)).slice(-8)
        }

        function ui() {
            return ri = ri || fi()
        }

        function wi(n) {
            return ui().apply(n)
        }

        function fi() {
            function iu(n) {
                n = hr(n);
                sr(n);
                var t = i("Apply", {
                    tracker: c,
                    queue: n
                });
                return t && t.queue && (n = t.queue), n
            }

            function sr(t) {
                try {
                    if (t && h(t)) {
                        t = t.concat([]);
                        var r = i("BeforeApplyQueue", {
                            tracker: c,
                            queue: t
                        });
                        for (r && r.queue && (t = r.queue); t.length > 0;) nr(t.shift())
                    }
                    or()
                } catch (u) {
                    n.err(u)
                }
            }

            function hr(n) {
                if (n = n || [], n._TP_) return n;
                var t = n.push;
                return k(n, {
                    _TP_: !0,
                    _push: t,
                    push: function() {
                        for (var t = 0; t < arguments.length; t++) nr(arguments[t]);
                        return or(), n.length
                    },
                    replay: function() {
                        sr(n)
                    }
                })
            }

            function nr(t, i) {
                var r, e, f, o;
                if (!t || t.length < 1) return c;
                try {
                    if (r = t[0], e = ti(r), !i && e > -1) return ru(t, e);
                    if (ni(r)) {
                        if (!d(r, function(n) {
                                return y(n)
                            })) return c;
                        t = t.slice(1);
                        r = t[0]
                    }
                    return f = t.slice(1), o = f.length == 1, u(r) ? !b(c[r]) && o ? c[r] = f[0] : b(c[r]) && c[r].apply(c, f) : r.apply(c, f), c
                } catch (s) {
                    n.err(s)
                }
            }

            function ru(t, i) {
                var r = t[0],
                    l, f, s, o;
                if (h(r) || (r = [r]), !d(r.slice(0, i), function(n) {
                        return y(n)
                    })) return c;
                for (l = 0; l < r.length; l++)
                    if (f = r[l].left, u(f) && f.match("^@(on|one|bind):") != null && (t[0] = r.slice(i), s = f.split(":"), s.length > 1)) {
                        var e = s[1].split(" ")[0],
                            v = s[0].substr(1),
                            a = null;
                        e.length < s[1].length && (a = f.substr(f.indexOf(" ") + 1));
                        n.$ && a ? (o = n.$(a), o.length > 0 ? o[v] ? o[v](e, function(n, i) {
                            return tr(n, t, i)
                        }) : o[e] && o[e](function(n) {
                            return tr(n, t)
                        }) : n.$(n.doc)[v](e, a, function(n, i) {
                            return tr(n, t, i)
                        })) : ci(document, e, function(n) {
                            return tr(n, t)
                        })
                    }
                return c
            }

            function tr(n, t, i) {
                c.lastEvent = n;
                c.lastEventTarget = n.target || n.srcElement;
                c.lastEventArgs = i;
                nr(t, !0);
                or()
            }

            function y(t) {
                var $this, p, o, v, f, y;
                try {
                    if ($this = c, h(t) && t.length > 0 && (t.length > 1 && (p = t[1]), t = t[0]), b(t)) return t($this);
                    if (u(t) && t.indexOf("@") == 0 && t.indexOf(":") > 0) {
                        var l = t.split(":"),
                            w = l.length > 0 ? l[0].substring(1) : "",
                            i = l.length > 1 ? l.slice(1).join(":") : "";
                        switch (w) {
                            case "cookie":
                                return r(i);
                            case "param":
                                return a(i);
                            case "ref":
                                return n.referrer();
                            case "location":
                                return n.loc[i];
                            case "window":
                                return s[i];
                            case "js":
                                return eval(i.replace(e("([^\\w$]|^)this(\\W|$)", "g"), "$1$$this$2"));
                            case "dlv":
                                return n.DLN && b(n.DLN) ? n.DLN(i, p) : (o = n.DLN && eval("__esvdln=" + n.DLN), o && (o[i] || b(o) && o(i, p)));
                            case "cv":
                                return li(i);
                            case "on":
                            case "one":
                            case "bind":
                                return !0;
                            case "event":
                                v = i.split(".");
                                switch (v[0]) {
                                    case "target":
                                        f = $this.lastEventTarget;
                                        break;
                                    case "args":
                                        f = $this.lastEventArgs;
                                        break;
                                    default:
                                        f = $this.lastEvent
                                }
                                for (y = 1; f && y < v.length;) f = f[v[y]], y++;
                                return f || "";
                            case "prod":
                                switch (i) {
                                    case "cat":
                                        return ar();
                                    case "brand":
                                        return yr();
                                    case "name":
                                        return wr();
                                    case "sku":
                                        return kr()
                                }
                                return "";
                            case "gdpr":
                                switch (i) {
                                    case "applies":
                                        return n.GDPR == 1;
                                    case "consent":
                                        return pi()
                                }
                        }
                    }
                } catch (k) {
                    return n.err(new Error("invalid value expression : " + t)), undefined
                }
                return t
            }

            function uu(t) {
                return n.SESSION_DUR = t, c
            }

            function fu(n) {
                return bi = y(n), c
            }

            function eu(n, t) {
                var r = p(),
                    u = at(y(n)) ? 1 : 2,
                    e = y(t),
                    f = u != r.consent;
                return r.consent = u, r.consent_string = e, f && (rr(r), er(), cf()), i("SetConsent", {
                    tracker: c,
                    sessionInfo: r,
                    consent: u,
                    changed: f
                }), c
            }

            function cr(n) {
                var n = y(n),
                    t;
                return n && (t = "exuid", fi[t] ? ir(t + "2", n) : ei(t, n, 2, 0), i("SetUserId", {
                    tracker: c,
                    userid: n
                })), c
            }

            function ou(n) {
                return cr(bt(y(n)))
            }

            function lr(n) {
                return ei("prod_cat", n, 1, 0)
            }

            function ar() {
                return li("prod_cat") || o(1)
            }

            function vr(n) {
                return ei("prod_brand", n, 1, 0)
            }

            function yr() {
                return li("prod_brand") || o(2)
            }

            function pr(n) {
                return ei("prod_name", n, 1, 0)
            }

            function wr() {
                return li("prod_name") || o(3)
            }

            function br(n) {
                return ei("prod_sku", n, 1, 0)
            }

            function kr() {
                return li("prod_sku") || o(0)
            }

            function su(n) {
                return c.setSegment("client_status", y(n) == "old" ? "returning" : n)
            }

            function hu() {
                return o(-1) && (br(o(0)), lr(o(1)), vr(o(2)), pr(o(3))), c
            }

            function ei(n, t, u, f) {
                u = u || 0;
                f = f || 0;
                var e = y(t),
                    n = y(n);
                if (n) {
                    switch (u) {
                        case 0:
                            ht = ht || {};
                            e !== null ? ht[n] = e : delete ht[n];
                            break;
                        case 1:
                            et = et || l(r("wzvp"));
                            e !== null ? et[n] = e : delete et[n];
                            er();
                            break;
                        case 2:
                            ot = ot || l(r("wzup"));
                            e !== null ? ot[n] = e : delete ot[n];
                            er();
                            !n || n.charAt(0) == "_" || ir(n, e)
                    }
                    u > 0 && ei(n, null, u - 1, 0);
                    i("SetCustomVariable", {
                        tracker: c,
                        scope: u,
                        name: n,
                        value: e
                    })
                }
                return c
            }

            function cu(n, t) {
                var r = y(t),
                    n = y(n);
                return n && (ir("$" + n, r), i("SetSegment", {
                    tracker: c,
                    name: n,
                    value: r
                })), c
            }

            function lu(n) {
                var t = {
                    pageCategory: y(n.pageCategory),
                    pageType: y(n.pageType)
                };
                return t && (t.pageCategory || t.pageType) && (di = t, i("SetPageCategory", {
                    tracker: c,
                    infos: t
                })), c
            }

            function er() {
                var t = tt(et),
                    i = tt(ot),
                    n = pi();
                t && n && r("wzvp", t, !1, !0, n);
                i && n && r("wzup", i, !0, !0, n);
                ki = n
            }

            function li(n) {
                return ht = ht || {}, et = et || l(r("wzvp")), ot = ot || l(r("wzup")), ht[n] || et[n] || ot[n]
            }

            function dr(n, t, i) {
                var f = {},
                    o = {},
                    s = n && new e(n, "gi"),
                    u;
                i = i || "";
                t = t || lt;
                ht = ht || {};
                et = et || l(r("wzvp"));
                ot = ot || l(r("wzup"));
                for (u in ot) f[u] = ot[u];
                for (u in et) f[u] = et[u];
                for (u in ht) f[u] = ht[u];
                for (u in f)(!n || u.match(s)) && (o[u + i] = t(f[u]));
                return o
            }

            function yi(n, t) {
                var i = vi,
                    r = y(t);
                return n && (i || (i = {}), t ? i[n] = r : delete i[n], vi = i), c
            }

            function au(n) {
                return yi("wiz_medium", n)
            }

            function vu(n) {
                return yi("wiz_source", n)
            }

            function yu(n) {
                return yi("wiz_campaign", n)
            }

            function pu(n) {
                return yi("wiz_content", n)
            }

            function wu(n) {
                return yi("wiz_term", n)
            }

            function bu(n) {
                return ur.push(n), ai(uf)
            }

            function ir(n, t) {
                return fi[n] = t, ai(ff)
            }

            function ku() {
                return ai(tf), gr()
            }

            function gr(n) {
                return ai(function() {
                    return ef(y(n ? n.customTitle : null))
                })
            }

            function du(n) {
                return ai(function() {
                    return of(y(n.category), y(n.action), y(n.name), y(n.value))
                })
            }

            function gu(n) {
                return ai(function() {
                    return sf(y(n.keyword), y(n.category), y(n.resultsCount))
                })
            }

            function nf(n) {
                return ai(function() {
                    return hf(y(n.sourceUrl), y(n.linkType))
                })
            }

            function p() {
                var t = fr,
                    e, o, f, s, h;
                if (!t) {
                    var it = oi(),
                        rt = ii(it),
                        b = function() {
                            return ii(wt(n.loc.toString() + "|" + n.referrer() + "|" + tt(vi)))
                        },
                        k = function() {
                            return b() + nt(4) + rt
                        },
                        c = r(),
                        u = c.wzuid,
                        l = c.wzsid,
                        a = !l,
                        v = n.GDPR == 0 ? 0 : 3,
                        y = "",
                        d = c.wzcnst,
                        p = 0;
                    u || (e = r("ESVTRK"), e && e.indexOf("|") == 16 && (u = e.substr(0, 16)));
                    o = !u;
                    o && (u = nt(8) + g().toString(16));
                    a && (l = k());
                    d && (f = d.split("|"), s = f.length, v = s > 0 && w(f[0]) || v, y = s > 1 && f[1] || y, p = s > 2 && w(f[2]) || p);
                    t = {
                        uid: u,
                        uidNew: o,
                        sid: l,
                        sidNew: a,
                        resetSid: ft,
                        orgChanged: ut,
                        consent: v,
                        consent_string: y,
                        consent_sent: p
                    };

                    function ut() {
                        return t.sid.substr(0, 8) != b()
                    }

                    function ft() {
                        t.sid = k();
                        t.sidNew = !0;
                        t.consent_sent = 0;
                        rr(t)
                    }
                    h = i("GetSessionInfo", {
                        sessionInfo: t
                    });
                    h && h.sessionInfo && (t = h.sessionInfo);
                    fr = t;
                    (a || o) && rr(t)
                }
                return t
            }

            function rr(t) {
                var u = pi(t);
                fr = t;
                i("SetSessionInfo", {
                    sessionInfo: t
                });
                r("wzuid", t.uid, !0, !0, u);
                r("wzsid", t.sid, !1, !0, u);
                n.GDPR != 0 && t.consent != 0 && (v("wzcnst", t.consent.toString() + "|" + (u ? t.consent_string : "") + "|" + t.consent_sent, !1, u), kt("wzcnst", t.consent.toString(), !1, !0, u));
                ki = u
            }

            function pi(t) {
                return n.GDPR != 1 || (t || p()).consent == 1
            }

            function ai(n) {
                return ut(pt, n) < 0 && pt.push(n), c
            }

            function or() {
                try {
                    if (pt) {
                        rt == 2 && pt.push(lf);
                        for (var t = 0; t < pt.length; t++)
                            if (pt[t]) try {
                                pt[t].apply(c)
                            } catch (i) {
                                n.err(i)
                            }
                            pt = []
                    }
                } catch (i) {
                    n.err(i)
                }
                return c
            }

            function tf() {
                var r = p(),
                    s = r.orgChanged(),
                    u = n.referrer(),
                    h = f(u, 8),
                    l = hi(h, n.tld || n.loc.hostname) || n.isInternalDomain(h);
                if ((pi() || !(n.GDPR_NC <= 2) || !l) && (r.uidNew || r.sidNew || !l && (u || !(n.loc.search.length < 2) || tt(vi)) && s)) {
                    s && r.resetSid();
                    var e = t(ri()).push({
                            esvrsl: st.width + "x" + st.height,
                            esvbis: r.sidNew ? 0 : 1,
                            nu: r.uidNew ? 1 : 0,
                            esvsite: bi,
                            esvref: u && f(u, 85),
                            esvfrom: f(n.loc.href, 85)
                        }),
                        a = t(wi("_esvcv")).push(k(yt("^(esv|utm_|wiz_)"), vi)).push({
                            esvref: u && u.substr(0, 2e3),
                            esvfrom: n.loc.href.substr(0, 2e3)
                        }),
                        o = i("BeforeFireVisit", {
                            tracker: c,
                            uid: r.uid,
                            ccid: r.sid,
                            params: e
                        });
                    o && o.params && (e = t(o.params));
                    vt("t/s", e, a);
                    rf();
                    ki = pi();
                    i("FireVisit", {
                        tracker: c,
                        uid: r.uid,
                        ccid: r.sid,
                        params: e
                    });
                    r.uidNew = !1;
                    r.sidNew = !1
                }
            }

            function rf() {
                if (n.GDPR == 1) {
                    var r = p(),
                        e = r.consent == 1,
                        s = r.consent_sent,
                        h = n.referrer();
                    if (!(s >= (e ? 2 : 1))) {
                        var l = s < 1 ? 1 : 0,
                            u = t(ri(!0)).push(k(yt("^(utm|wiz)_(medium|source|campaign)"), vi)).push({
                                count: l,
                                count_ok: e ? 1 : 0,
                                esvsite: bi,
                                esvref: h && f(h, 21),
                                esvfrom: n.loc.origin
                            }),
                            a = t({
                                count: e ? l : 0,
                                count_ok: 1
                            }),
                            o = i("BeforeFireConsent", {
                                tracker: c,
                                uid: r.uid,
                                ccid: r.sid,
                                params: u
                            });
                        o && o.params && (u = t(o.params));
                        vt("anonymize/t/cnst", u, a, 14);
                        i("FireConsent", {
                            tracker: c,
                            uid: r.uid,
                            ccid: r.sid,
                            params: u
                        })
                    }
                }
            }

            function uf() {
                var u = ur || [],
                    b = u.length,
                    o = p(),
                    d, w, nt, e, rt, s, r, tt;
                if (u.length != 0) {
                    d = i("Goals", {
                        tracker: c,
                        uid: o.uid,
                        ccid: o.sid,
                        goals: u
                    });
                    d && d.goals && (u = d.goals);
                    var a = t(ri(!0)).push({
                            esvsite: bi,
                            esvfrom: f(n.loc.href, 85)
                        }),
                        ut = t({
                            esvuid: o.uid,
                            esvccid: o.sid,
                            esvfrom: n.loc.href.substr(0, 2e3)
                        }).push(wi()),
                        it = [];
                    for (e = 0; e < b; e++) {
                        var s = u[e],
                            g = 0,
                            v = 0,
                            l = {};
                        for (r in s) g = y(s[r]), l[r] = g, h(g) && (v = Math.max(v, g.length));
                        if (v == 0) it.push(s);
                        else
                            for (w = 0; v > 0 && w < v; w++) {
                                nt = {};
                                for (r in l) h(l[r]) ? w < l[r].length && (nt[r] = l[r][w]) : nt[r] = l[r];
                                it.push(nt)
                            }
                    }
                    for (u = it, b = u.length, e = 0; e < b; e++) {
                        rt = u.length > 1 ? "_" + (e + 1).toString() : "";
                        s = k({}, u[e]);
                        ["event", "count", "amount", "currency"].forEach(function(n) {
                            a.push(n + rt, y(s[n]));
                            delete s[n]
                        });
                        for (r in s) ut.push(r + rt, y(s[r]))
                    }
                    tt = i("BeforeFireGoals", {
                        tracker: c,
                        uid: o.uid,
                        ccid: o.sid,
                        params: a,
                        goals: u
                    });
                    tt && tt.params && (a = t(tt.params));
                    vt(b > 1 ? "t/multi" : "t/once", a, ut);
                    i("FireGoals", {
                        tracker: c,
                        uid: o.uid,
                        ccid: o.sid,
                        params: a,
                        goals: u
                    });
                    ur = []
                }
            }

            function ff() {
                var r = p(),
                    f, n, u;
                fi && (f = t(fi), f.length() != 0) && (n = t(ri()), u = i("BeforeFireInfos", {
                    tracker: c,
                    uid: r.uid,
                    ccid: r.sid,
                    params: n,
                    infos: fi
                }), u && u.params && (n = t(u.params)), vt("t/i", n, f, 1), i("FireInfos", {
                    tracker: c,
                    uid: r.uid,
                    ccid: r.sid,
                    params: n,
                    infos: fi
                }), fi = {})
            }

            function ef(r) {
                var l = p(),
                    y = gt(n.doc.domain, s.location.href, n.referrer()),
                    a = f(y[1], 213),
                    o, e, v, h;
                r = r && r.text ? r.text : r;
                u(r) || (o = n.doc.getElementsByTagName("title"), o && si(o[0]) && (r = o[0].text));
                r = r || n.doc.title;
                e = t(ri()).push(ui(!0)).push("action_name", r);
                di && e.push({
                    pagecategory: di.pageCategory,
                    pagetype: di.pageType
                });
                v = t(ui()).push(wi("_esvcv"));
                h = i("BeforeFirePageView", {
                    tracker: c,
                    uid: l.uid,
                    params: e,
                    title: r,
                    url: a
                });
                h && h.params && (e = t(h.params));
                vt("p/v", e, v);
                i("FirePageView", {
                    tracker: c,
                    uid: l.uid,
                    params: e,
                    title: r,
                    url: a
                })
            }

            function of(n, r, u, f) {
                if (n && r) {
                    var s = p(),
                        e = t(ri()).push(ui(!0)).push({
                            e_c: n,
                            e_a: r,
                            e_n: u,
                            e_v: f
                        }),
                        h = t(ui()).push(wi("_esvcv")),
                        o = i("BeforeFireAnEvent", {
                            tracker: c,
                            uid: s.uid,
                            params: e,
                            category: n,
                            action: r,
                            name: u,
                            value: f
                        });
                    o && o.params && (e = t(o.params));
                    vt("p/e", e, h);
                    i("FireAnEvent", {
                        tracker: c,
                        uid: s.uid,
                        params: e,
                        category: n,
                        action: r,
                        name: u,
                        value: f
                    })
                }
            }

            function sf(n, r, u) {
                var o = p(),
                    f = t(ri()).push(ui(!0)).push({
                        search: n,
                        search_cat: r,
                        search_count: u
                    }),
                    s = t(ui()).push(wi("_esvcv")),
                    e = i("BeforeFireSiteSearch", {
                        tracker: c,
                        uid: o.uid,
                        params: f,
                        keyword: n,
                        category: r,
                        resultscount: u
                    });
                e && e.params && (f = t(e.params));
                vt("p/s", f, s);
                i("FireSiteSearch", {
                    tracker: c,
                    uid: o.uid,
                    params: f,
                    keyword: n,
                    category: r,
                    resultscount: u
                })
            }

            function hf(n, r) {
                if (r && r != "0") {
                    var s = p(),
                        e = f(n, 213),
                        u = t(ri()).push(ui(!0)).push(r, e),
                        h = t(ui()).push(wi("_esvcv")),
                        o = i("BeforeFireLink", {
                            tracker: c,
                            uid: s.uid,
                            params: u,
                            sourceurl: e,
                            linktype: r
                        });
                    o && o.params && (u = t(o.params));
                    vt("p/l", u, h);
                    i("FireLink", {
                        tracker: c,
                        uid: s.uid,
                        params: u,
                        sourceurl: e,
                        linktype: r
                    })
                }
            }

            function ri(n) {
                var t = p(),
                    i = g().toString(10);
                return {
                    esvuid: !n && t.uid,
                    esvccid: !n && t.sid,
                    tsid: i
                }
            }

            function ui(t) {
                var r = gt(n.doc.domain, s.location.href, n.referrer()),
                    o = r[1],
                    u = r[2],
                    e = t ? 85 : 213,
                    i = ct && ct.timing;
                return {
                    esvsite: bi,
                    url: f(o, e),
                    urlref: u && f(u, e),
                    uid: !t && li("exuid"),
                    gt_ms: i && i.domContentLoadedEventEnd && i.navigationStart && i.domContentLoadedEventEnd - i.navigationStart
                }
            }

            function wi(n) {
                return dr("^[^_]", function(n) {
                    return y(n)
                }, n)
            }

            function vt(i, r, u, f, e) {
                var ut = n.GDPR,
                    b = n.GDPR_NC,
                    o = p(),
                    s = o.consent,
                    c = s == 1,
                    k = o.consent_string,
                    l = o.consent_sent,
                    d = i.indexOf("anonymize/") == 0,
                    h = !1,
                    a = i,
                    ft = g().toString(10),
                    et = (f & 1) > 0,
                    ot = (f & 2) > 0,
                    tt = (f & 4) == 0,
                    st = (f & 8) > 0,
                    rt = !1,
                    v = t({
                        esvid: "A" + n.AID,
                        esvtid: n.TID,
                        esvlv: n.V,
                        esvtv: n.TV,
                        esvr: nt(8),
                        esvts: ft,
                        wiz_rfir: e && "1"
                    }).push(r),
                    y, w;
                if (ut == 1) {
                    if (!c && (h = b != 4, s == 3 && (y = tu(), y.push({
                            url: i,
                            params: r,
                            privParams: u,
                            options: f
                        }), nu(y)), b == 1)) return;
                    if (st) {
                        if (w = c ? 2 : 1, l >= w) return;
                        l = w;
                        rt = !0
                    }
                    h && !d && (a = "anonymize/" + a);
                    v.push(tt && {
                        wiz_cnst: s
                    }).push(!h && u).push(tt && c && k && {
                        wiz_cnsts: k
                    })
                } else v.push(u);
                h && et || e && ot && s == 2 || it(dt(a) + "?" + v.toString(), d);
                rt && (o.consent_sent = l, rr(o))
            }

            function cf() {
                var u = p(),
                    f = n.GDPR != 0,
                    e = u.consent == 3,
                    r = tu(),
                    i, t;
                if (!f || !e) {
                    for (i = 0; i < r.length; i++) t = r[i], vt(t.url, t.params, t.privParams, t.options, !0);
                    nu(ft)
                }
            }

            function nu(n) {
                if (gi = n, n) try {
                    v("wzcpq", JSON.stringify(n.map(function(n) {
                        return {
                            u: n.url,
                            o: n.options,
                            p: n.params.values(),
                            x: n.privParams.values()
                        }
                    })), !1, !1)
                } catch (t) {} else v("wzcpq", null)
            }

            function tu() {
                var n, i, r;
                if (!gi) {
                    if (n = v("wzcpq"), i = [], n) try {
                        r = JSON.parse(n);
                        i = r ? r.map(function(n) {
                            return {
                                url: n.u,
                                options: n.o,
                                params: t(n.p),
                                privParams: t(n.x)
                            }
                        }) : ft
                    } catch (u) {}
                    gi = i || []
                }
                return gi
            }

            function lf() {
                var t = n.CEURL,
                    i = pi();
                i && ki && t && t.indexOf(n.tld) > -1 && it(t + "?" + nt(8), !1, !1, !0);
                ki = !1
            }
            var ft = null,
                bi = n.SITE,
                ht = ft,
                et = ft,
                ot = ft,
                ur = [],
                fi = {},
                vi = ft,
                di = ft,
                pt = [],
                ki = !1,
                fr = ft,
                gi = ft,
                c = {
                    lastEvent: ft,
                    lastEventTarget: ft,
                    lastEventArgs: ft,
                    apply: iu,
                    proxy: hr,
                    push: nr,
                    value: y,
                    getSession: p,
                    setSessionCookieTimeout: uu,
                    setSite: fu,
                    setConsent: eu,
                    setUserId: cr,
                    setAnonymUserId: ou,
                    setProductCategory: lr,
                    getProductCategory: ar,
                    setProductBrand: vr,
                    getProductBrand: yr,
                    setProductName: pr,
                    getProductName: wr,
                    setProductSku: br,
                    getProductSku: kr,
                    initProduct: hu,
                    setCustomVariable: ei,
                    setSegment: cu,
                    setPageCategory: lu,
                    setParamOverride: yi,
                    getCustomVariable: li,
                    getCustomVariables: dr,
                    forceMedium: au,
                    forceSource: vu,
                    forceCampaign: yu,
                    forceContent: pu,
                    forceTerm: wu,
                    trackGoal: bu,
                    trackInfo: ir,
                    trackVisit: ku,
                    trackPageView: gr,
                    trackEvent: du,
                    trackSiteSearch: gu,
                    trackLink: nf,
                    setClientStatus: su
                };
            return c
        }

        function bi(n, t) {
            y == null && (y = []);
            t && y.push({
                name: n,
                callback: t
            })
        }

        function i(t, i) {
            var u, r, f;
            if (y != null) {
                for (u = y.filter(function(n) {
                        return n.name == t
                    }), r = 0; r < u.length; r++) try {
                    f = u[r].callback(i);
                    f && (i = f)
                } catch (e) {
                    n.err(e)
                }
                return i
            }
        }

        function t(n) {
            function e() {
                return i
            }

            function r(n, e) {
                if (arguments.length == 1) {
                    if (n && (u(n) && (n = l(n)), n._UPB_ && n !== f && (n = n.values()), typeof n == "object"))
                        for (var o in n) r(o, n[o])
                } else e || e === 0 ? (ut(t, n) == -1 && t.push(n), i[n] = e) : (t = t.filter(function(t) {
                    return t != n
                }), delete i[n]);
                return f
            }

            function o() {
                return t.length
            }

            function s() {
                for (var r = "", n = 0; n < t.length; n++) r += (n ? "&" : "") + c(t[n]) + "=" + c(i[t[n]]);
                return r
            }
            if (n && n._UPB_) return n;
            var t = [],
                i = {},
                f = {
                    _UPB_: !0,
                    values: e,
                    push: r,
                    length: o,
                    toString: s
                };
            return r(n)
        }

        function ki(n, t, i) {
            function c(n) {
                return r = n, e() ? r() : u = setInterval(function() {
                    f += 1;
                    try {
                        var n = e();
                        (n || f > h) && clearInterval(u);
                        n && r != null && r()
                    } catch (t) {
                        clearInterval(u)
                    }
                }, s), o
            }
            var f = 0,
                u = 0,
                e = n,
                r = null,
                s = t || 100,
                h = i || 50,
                o = {
                    then: c
                };
            return o
        }
        var c, vt, sha256, ft, et, ot, ri, y;
        if (!n || !n.V || !n.AID) {
            n.$ = window.jQuery;
            n.doc = document;
            n.loc = location;
            var s = window,
                st = screen,
                ht = navigator,
                rt = function() {
                    function n(n) {
                        return ht.userAgent.indexOf(n) != -1
                    }
                    return n("Opera") || n("OPR") ? 4 : n("Edge") ? 6 : n("MSIE") || n("Trident") ? 5 : n("Chrome") && ht.vendor.indexOf("Google") > -1 ? 1 : n("Firefox") ? 3 : n("Safari") ? 2 : 0
                }(),
                e = RegExp,
                ct = s.performance || s.mozPerformance || s.msPerformance || s.webkitPerformance;
            n.rand = function() {
                return Math.random()
            };
            n.getdate = function() {
                return new Date
            };
            n.isInternalDomain = function() {
                return !1
            };
            n.referrer = function() {
                return n.doc.referrer
            };
            n.err = function(i) {
                it(dt("anonymize/t/err") + "?" + t({
                    esvid: "A" + n.AID,
                    esvtv: n.TV,
                    esvtid: n.TID,
                    message: i.message,
                    stack: i.stack
                }).toString(), !1, !0)
            };
            c = encodeURIComponent || window.escape;
            vt = new e("^(([^:/?#]+):)?((?://)?([^/?#:]*))?(\\:(\\d+))?([^?#]*)(\\?([^#]*))?(#(.*))?");
            n.param = a;
            sha256 = function(n) {
                function u(n, t) {
                    return n >>> t | n << 32 - t
                }
                for (var o, it, d, s = c(n), v = Math.pow, y = v(2, 32), f = "length", t, r, g = "", e = [], nt = s[f] * 8, i = [], p = [], w = p[f], tt = {}, h = 2; w < 64; h++)
                    if (!tt[h]) {
                        for (t = 0; t < 313; t += h) tt[t] = h;
                        i[w] = v(h, .5) * y | 0;
                        p[w++] = v(h, 1 / 3) * y | 0
                    }
                for (s += ""; s[f] % 64 - 56;) s += "\x00";
                for (t = 0; t < s[f]; t++) {
                    if (r = s.charCodeAt(t), r >> 8) return;
                    e[t >> 2] |= r << (3 - t) % 4 * 8
                }
                for (e[e[f]] = nt / y | 0, e[e[f]] = nt, r = 0; r < e[f];) {
                    for (o = e.slice(r, r += 16), it = i, i = i.slice(0, 8), t = 0; t < 64; t++) {
                        var ft = t + r,
                            b = o[t - 15],
                            k = o[t - 2],
                            l = i[0],
                            a = i[4],
                            rt = i[7] + (u(a, 6) ^ u(a, 11) ^ u(a, 25)) + (a & i[5] ^ ~a & i[6]) + p[t] + (o[t] = t < 16 ? o[t] : o[t - 16] + (u(b, 7) ^ u(b, 18) ^ b >>> 3) + o[t - 7] + (u(k, 17) ^ u(k, 19) ^ k >>> 10) | 0),
                            ut = (u(l, 2) ^ u(l, 13) ^ u(l, 22)) + (l & i[1] ^ l & i[2] ^ i[1] & i[2]);
                        i = [rt + ut | 0].concat(i);
                        i[4] = i[4] + rt | 0
                    }
                    for (t = 0; t < 8; t++) i[t] = i[t] + it[t] | 0
                }
                for (t = 0; t < 8; t++)
                    for (r = 3; r + 1; r--) d = i[t] >> r * 8 & 255, g += (d < 16 ? 0 : "") + d.toString(16);
                return g
            };
            ft = n.loc.protocol;
            n.URL = ft + "//tk.instant-gaming.com";
            n.AID = "50326";
            n.SITE = "";
            n.TID = "1";
            n.V = "5";
            n.TV = "12";
            n.DLN = "";
            n.SHA = w("2");
            n.GDPR = w("1");
            n.USEFETCH = !1;
            try {
                et = ai("/tag_" + n.AID + "_" + n.TID);
                et && (ot = a("gdpr", et.src) || "", ot && (n.GDPR = w(ot)))
            } catch (vi) {
                n.err(vi)
            }
            n.GDPR_NC = 3;
            n.SESSION_DUR = 60;
            n.tld = function() {
                function f(t) {
                    var u = Math.random(),
                        i = "wztld=",
                        f = ";domain=" + t,
                        r;
                    return n.doc.cookie = i + u + f, r = n.doc.cookie.match(new e("(?:^|;)\\s*" + i + "([^;]*)")), n.doc.cookie = i + f + ";expires=Thu, 01 Jan 1970 00:00:00 GMT", u.toString() == (r !== null ? r[1] : null)
                }
                var i, t, r, u;
                try {
                    if (i = n.loc.hostname, !i) return i;
                    for (t = i.split("."), r = 2, t.length > 2 && t[t.length - 2].length <= 2 && (r = 3); r < t.length;) {
                        if (u = t.slice(t.length - r, t.length).join("."), f(u)) return u;
                        r += 1
                    }
                } catch (o) {}
                return i
            }();
            n.FPT = n.URL.indexOf(n.tld) > -1;
            n.CEURL = n.FPT ? n.URL + "/c/" : "";
            n.hash = wt;
            n.stronghash = bt;
            n.map = yi;
            n.cookie = r;
            n.getEsvUID = pi;
            n.getTracker = ui;
            n.apply = wi;
            n.newTracker = fi;
            y = [];
            n.on = bi;
            n.paramsBuilder = t;
            n.when = ki;
            typeof define == "function" && define.amd && define("wiztrack", [], function() {
                return n
            })
        }
    }(wiztrack || (wiztrack = {}));
esvtrack = wiztrack,
    function(n) {
        function c(i) {
            var f, u;
            if (!window[t.DATALAYERNAME]) return undefined;
            if (u = undefined, i == t.CURRENTITEMKW) return n.lastDlEvent;
            if (i.indexOf(t.CURRENTITEMKW + ".") == 0) u = r(n.lastDlEvent, i.replace(t.CURRENTITEMKW + ".", ""));
            else
                for (f = window[t.DATALAYERNAME].length - 1; f >= 0 && n.isEmpty([u]); f--) u = r(window[t.DATALAYERNAME][f], i);
            return u
        }

        function r(t, i) {
            var f, u, e, o;
            for (i = (i || "").replace(/\[\]\./g, ".[]."), f = i.split("."), u = 0; u < f.length && t; u++) {
                if (f[u] == "[]") {
                    for (e = [], o = 0; o < t.length; o++) e.push(r(t[o], f.slice(u + 1).join(".")));
                    return n.isEmpty(e) ? undefined : e
                }
                t = t[f[u]]
            }
            return t
        }

        function o(n) {
            return !(n.match(/[\("']/) || !isNaN(n) || n.indexOf("$") == 0 || n === "undefined" || n === "null" || n === "true" || n === "false")
        }

        function s() {
            var u = window[t.DATALAYERNAME],
                o = u && u.length || 0,
                f, h, r;
            for (o < i && (i = 0), f = i; f < o; f++)
                for (h = u[i], i++, n.lastDlEvent = h, r = 0; r < e.length; r++) window._eaq.push(e[r]);
            setTimeout(function() {
                return s()
            }, parseInt(t.TIMEBETWEENCHECKS))
        }

        function h(n) {
            return Array.isArray ? Array.isArray(n) : n instanceof Array
        }

        function l(n) {
            var r = function(n) {
                    return typeof n == "object" && n.hasOwnProperty("left") && n.hasOwnProperty("op") && n.left == "@on:" + t.EVENTTOFIRE
                },
                i;
            if (h(n)) {
                for (i = 0; i < n.length; i++)
                    if (r(n[i])) return i
            } else if (r(n)) return 0;
            return -1
        }
        var t = {
            CHECKDLCHANGES: "true",
            DATALAYERNAME: "dataLayer",
            EVENTTOFIRE: "wz_datalayer_changed",
            TIMEBETWEENCHECKS: "250",
            CURRENTITEMKW: "currentItem",
            PAUSED: "true"
        };
        t.DATALAYERNAME = t.DATALAYERNAME || "dataLayer";
        n.lastDlEvent = n.lastDlEvent;
        n.triggerEvent = n.triggerEvent || function(n) {
            var t;
            document.createEventObject ? (t = document.createEventObject(), t.eventName = n, t.eventType = n, document.fireEvent("on" + t.eventType, t)) : (t = document.createEvent && document.createEvent("HTMLEvents"), t ? t.initEvent(n, !0, !0) : t = new Event(n, {
                bubbles: !0,
                cancelable: !0
            }), t.eventName = n, document.dispatchEvent(t))
        };
        n.isEmpty = n.isEmpty || function(n) {
            return n.filter(function(n) {
                return n === undefined || n === null
            }).length == n.length
        };
        n.dataLayerGet = n.dataLayerGet || function(t, i) {
            var d = undefined,
                w = /\${0,1}[a-z0-9_]+[a-z0-9_\-\.\[\]]*[\(]*/gi,
                b = [],
                g = 0,
                u = [],
                e, s, h, y, l, f, r, p;
            if ([/\"[^\"]+\"/gi, /\'[^\']+\'/gi].forEach(function(n) {
                    return t = t.replace(n, function(n) {
                        var t = "$string" + g++;
                        return b.push(n), t
                    })
                }), e = t.match(w), e) {
                for (e = e.filter(function(n) {
                        return o(n)
                    }), r = 0; r < e.length; r++) u.push(c(e[r]));
                if (n.isEmpty(u)) return undefined;
                for (s = [], h = 1, r = 0; r < u.length; r++) s.push([]), u[r] && typeof u[r].push != "undefined" && (h = Math.max(u[r].length, h));
                for (r = 0; r < u.length; r++)
                    for (y = 0; y < h; y++) u[r] && typeof u[r].push != "undefined" ? s[r].push(u[r][y % h]) : s[r].push(u[r]);
                for (l = [], f = "", r = 0; r < h; r++) {
                    var k = [],
                        a = 0,
                        v = !0;
                    if (t == e[a] ? (f = s[a][r], v = !1) : (f = t, f = f.replace(w, function(n) {
                            if (!o(n)) return n;
                            var u = s[a][r];
                            return k.push(u), t != e[a] || i || (v = !1), typeof u == "string" && (isNaN(u) || u.length == 0) ? v && !i && (u = "'" + u.replace(/'/g, "\\'") + "'") : typeof u == "object" && (i || (u = "'[object]'")), a++, u
                        })), v)
                        for (p = 0; p < 2; p++) b.forEach(function(n, t) {
                            return f = f.replace("$string" + t, n)
                        });
                    l.push(v ? i ? i(k) : eval(f) : f)
                }
                return l.length == 1 ? l[0] : l
            }
            return d
        };
        n.checkEventsStarted = n.checkEventsStarted || !1;
        var u = t.CHECKDLCHANGES,
            f = t.PAUSED,
            i = 0,
            e = [];
        wiztrack.on("BeforeApplyQueue", function(n) {
            for (var t, r, u, f = [], i = 0; i < n.queue.length; i++) t = n.queue[i][0], r = l(t), r > -1 ? (u = n.queue[i], h(t) && t.length >= 1 ? (t = t.slice(0, r).concat(t.slice(r + 1)), u[0] = t) : u = u.slice(r + 1), e.push(u)) : f.push(n.queue[i]);
            return n.queue = f, n
        });
        wiztrack.on("Apply", function(t) {
            return window._eaqxctd || !1 || !u || u != "1" && u.toLowerCase() != "true" || f != undefined && f != "0" && f.toLowerCase() != "false" || n.checkEventsStarted || setTimeout(function() {
                return n.startCheckEvents()
            }, 50), t
        });
        n.startCheckEvents = n.startCheckEvents || function() {
            n.checkEventsStarted || (n.checkEventsStarted = !0, s())
        };
        window.wiztrack_gtm_plugin = window.wiztrack_gtm_plugin || n;
        wiztrack.DLN = n.dataLayerGet
    }(wiztrack_gtm_plugin || (wiztrack_gtm_plugin = {})),
    function() {
        var _noeaq = window._noeaq || _noeaq || !1,
            _eaqxctd = window._eaqxctd || !1,
            _eaq, e, u;
        if (!_noeaq && !_eaqxctd) {
            _eaq = window._eaq || _eaq || [];
            _eaq.push(["initProduct"]);
            _eaq.push(["trackVisit"]);
            e = 0;

            function l() {
                return e++ > 20 || window.dataLayer && window.dataLayer.filter(n => n.event == "done").length > 0
            }
            u = !1;

            function a() {
                l() ? (wiztrack.apply(_eaq), setTimeout(function() {
                    wiztrack_gtm_plugin.startCheckEvents()
                }, 100)) : setTimeout(a, 100)
            }
            wiztrack.on("BeforeApplyQueue", function(n) {
                return l() ? setTimeout(function() {
                    wiztrack_gtm_plugin.startCheckEvents()
                }, 100) : (n.queue = [], u || (u = !0, a())), n
            });
            wiztrack.instantGaming = {
                countriesWithContentRequired: "AX,AL,AD,AT,BE,BA,BG,HR,CY,CZ,DK,EE,FK,FO,FI,FR,GI,GR,GL,GG,HU,IS,IE,IM,IT,JE,LV,LI,LT,LU,MK,MT,MC,ME,LN,NO,PL,PT,RO,SM,RS,SK,SI,ES,CH,SE,GB,VA,PM,DE,RE,MQ,GP,GF,BL,YT,NC,PF".split(","),
                getContentFromCookie: function() {
                    var i = wiztrack.getTracker().value("@dlv:countryCode"),
                        n, t;
                    return wiztrack.instantGaming.countriesWithContentRequired.indexOf(i) == -1 ? (wiztrack.GDPR = 0, 1) : (n = wiztrack.cookie("ig_cks"), n ? (n = decodeURIComponent && decodeURIComponent(n) || unescape(n), t = n.split(","), t.length > 1 && t[1] == "1" ? 1 : 0) : 0)
                }
            };
            var t = "@dlv:currentItem.event",
                o = "@dlv:currentItem.ecommerce.purchase.products[].quantity",
                s = '@dlv:currentItem.ecommerce.purchase.actionField.id + "_" + currentItem.ecommerce.purchase.products[].id',
                h = "@dlv:currentItem.ecommerce.purchase.actionField.id",
                i = "@dlv:currentItem.ecommerce.currencyCode",
                c = "@cookie:ig_cks",
                n = {
                    left: "@on:wz_datalayer_changed",
                    op: "def"
                },
                f = {
                    left: "@dlv:currentItem.hEmail",
                    op: "def"
                },
                r = {
                    left: t,
                    op: "_eq",
                    right: "eePurchase"
                };
            _eaq.push(["setProductCategory", "@dlv:ecommerce.detail.products.0.category"]);
            _eaq.push(["setProductName", "@dlv:ecommerce.detail.products.0.name"]);
            _eaq.push(["setProductSku", "@dlv:ecommerce.detail.products.0.id"]);
            _eaq.push(["setCustomVariable", "countryCode", "@dlv:countryCode", 0]);
            _eaq.push(["setCustomVariable", "hasConsent", function() {
                return wiztrack.instantGaming.getContentFromCookie()
            }, 0]);
            _eaq.push(["setCustomVariable", "consentRequired", function() {
                return wiztrack.GDPR
            }, 0]);
            _eaq.push([{
                left: c,
                op: "def"
            }, "setConsent", function() {
                return wiztrack.instantGaming.getContentFromCookie()
            }, c]);
            _eaq.push([
                [n, {
                    left: t,
                    op: "_eq",
                    right: "ig_cookies_consent"
                }], "setConsent", ['@dlv:currentItem.consentAnalyticsCookies == "granted" ? "1" : "0"', function(n) {
                    return n[0] == "granted" ? "1" : "0"
                }],
                ["@dlv:JSON.stringify( currentItem )", function(n) {
                    return JSON.stringify(n[0])
                }]
            ]);
            _eaq.push([
                [n, {
                    left: t,
                    op: "_eq",
                    right: "eeProductAdded"
                }], "trackGoal", {
                    event: "add_to_cart",
                    count: "@dlv:currentItem.ecommerce.add.products.0.quantity",
                    amount: ["@dlv:currentItem.ecommerce.add.products.0.price * currentItem.ecommerce.add.products.0.quantity", function(n) {
                        return n[0] * n[1]
                    }],
                    currency: i,
                    prod_cat: "@dlv:currentItem.ecommerce.add.products.0.category",
                    prod_name: "@dlv:currentItem.ecommerce.add.products.0.name",
                    prod_sku: "@dlv:currentItem.ecommerce.add.products.0.id"
                }
            ]);
            _eaq.push([
                [n, r], "trackGoal", {
                    event: "purchase_detail",
                    count: o,
                    amount: ["@dlv:currentItem.ecommerce.purchase.products[].price * currentItem.ecommerce.purchase.products[].quantity", function(n) {
                        return n[0] * n[1]
                    }],
                    currency: i,
                    orderid: [s, function(n) {
                        return n[0] + "_" + n[1]
                    }],
                    prod_cat: "@dlv:currentItem.ecommerce.purchase.products[].category",
                    prod_name: "@dlv:currentItem.ecommerce.purchase.products[].name",
                    prod_sku: "@dlv:currentItem.ecommerce.purchase.products[].id"
                }
            ]);
            _eaq.push([
                [n, r], "trackGoal", {
                    event: "purchase_detail_margin",
                    count: o,
                    currency: i,
                    orderid: [s, function(n) {
                        return n[0] + "_" + n[1]
                    }],
                    prod_cat: "@dlv:currentItem.ecommerce.purchase.products[].category",
                    prod_name: "@dlv:currentItem.ecommerce.purchase.products[].name",
                    prod_sku: "@dlv:currentItem.ecommerce.purchase.products[].id"
                }
            ]);
            _eaq.push([
                [n, r], "trackGoal", {
                    event: "purchase",
                    count: 1,
                    amount: "@dlv:currentItem.ecommerce.purchase.actionField.revenue",
                    currency: i,
                    orderid: h
                }
            ]);
            _eaq.push([
                [n, r], "trackGoal", {
                    event: "purchase_margin",
                    count: 1,
                    currency: i,
                    orderid: h
                }
            ]);
            _eaq.push([
                [n, {
                    left: t,
                    op: "_eq",
                    right: "eeSignup"
                }], "trackGoal", {
                    event: "sign_up",
                    count: 1
                }
            ]);
            _eaq.push([
                [n, {
                    left: t,
                    op: "_eq",
                    right: "eeBeginCheckout"
                }], "trackGoal", {
                    event: "begin_checkout",
                    count: 1
                }
            ]);
            _eaq.push([
                [n, {
                    left: t,
                    op: "_eq",
                    right: "eeAddToWishlist"
                }], "trackGoal", {
                    event: "add_to_whishlist",
                    count: 1
                }
            ]);
            _eaq.push([
                [n, f], "setUserId",
                function() {
                    return dataLayer[0].hEmail
                }
            ]);
            _eaq.push([
                [n, f], "setUserId", "@dlv:currentItem.userId"
            ]);
            _eaq.push([
                [n, f], "setCustomVariable", "customerStatus", "@dlv:currentItem.customerStatus", 2
            ]);
            typeof _eaq == "object" && (window._eaq = _eaq = wiztrack.apply(_eaq));
            window._eaqxctd = !0
        }
    }()
