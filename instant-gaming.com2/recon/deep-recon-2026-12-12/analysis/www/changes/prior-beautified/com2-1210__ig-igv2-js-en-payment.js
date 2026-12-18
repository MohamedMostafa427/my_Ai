(function($) {
    "use strict";
    var combinators = [" ", ">", "+", "~"];
    var fraternisers = ["+", "~"];
    var complexTypes = ["ATTR", "PSEUDO", "ID", "CLASS"];

    function grok(msobserver) {
        if (!$.find.tokenize) {
            msobserver.isCombinatorial = true;
            msobserver.isFraternal = true;
            msobserver.isComplex = true;
            return
        }
        msobserver.isCombinatorial = false;
        msobserver.isFraternal = false;
        msobserver.isComplex = false;
        var token = $.find.tokenize(msobserver.selector);
        for (var i = 0; i < token.length; i++) {
            for (var j = 0; j < token[i].length; j++) {
                if (combinators.indexOf(token[i][j].type) != -1) msobserver.isCombinatorial = true;
                if (fraternisers.indexOf(token[i][j].type) != -1) msobserver.isFraternal = true;
                if (complexTypes.indexOf(token[i][j].type) != -1) msobserver.isComplex = true
            }
        }
    }
    var MutationSelectorObserver = function(selector, callback, options) {
        this.selector = selector.trim();
        this.callback = callback;
        this.options = options;
        grok(this)
    };
    var msobservers = [];
    msobservers.initialize = function(selector, callback, options) {
        var seen = [];
        var callbackOnce = function() {
            if (seen.indexOf(this) == -1) {
                seen.push(this);
                $(this).each(callback)
            }
        };
        $(options.target).find(selector).each(callbackOnce);
        var msobserver = new MutationSelectorObserver(selector, callbackOnce, options);
        this.push(msobserver);
        var observer = new MutationObserver(function(mutations) {
            var matches = [];
            for (var m = 0; m < mutations.length; m++) {
                if (mutations[m].type == "attributes") {
                    if (mutations[m].target.matches(msobserver.selector)) matches.push(mutations[m].target);
                    if (msobserver.isFraternal) matches.push.apply(matches, mutations[m].target.parentElement.querySelectorAll(msobserver.selector));
                    else matches.push.apply(matches, mutations[m].target.querySelectorAll(msobserver.selector))
                }
                if (mutations[m].type == "childList") {
                    for (var n = 0; n < mutations[m].addedNodes.length; n++) {
                        if (!(mutations[m].addedNodes[n] instanceof Element)) continue;
                        if (mutations[m].addedNodes[n].matches(msobserver.selector)) matches.push(mutations[m].addedNodes[n]);
                        if (msobserver.isFraternal) matches.push.apply(matches, mutations[m].addedNodes[n].parentElement.querySelectorAll(msobserver.selector));
                        else matches.push.apply(matches, mutations[m].addedNodes[n].querySelectorAll(msobserver.selector))
                    }
                }
            }
            for (var i = 0; i < matches.length; i++) $(matches[i]).each(msobserver.callback)
        });
        var defaultObeserverOpts = {
            childList: true,
            subtree: true,
            attributes: msobserver.isComplex
        };
        observer.observe(options.target, options.observer || defaultObeserverOpts);
        return observer
    };
    $.fn.initialize = function(callback, options) {
        return msobservers.initialize(this.selector, callback, $.extend({}, $.initialize.defaults, options))
    };
    $.initialize = function(selector, callback, options) {
        return msobservers.initialize(selector, callback, $.extend({}, $.initialize.defaults, options))
    };
    $.initialize.defaults = {
        target: document.documentElement,
        observer: null
    }
})(jQuery);;
var QRCode;
! function() {
    function a(a) {
        this.mode = c.MODE_8BIT_BYTE, this.data = a, this.parsedData = [];
        for (var b = [], d = 0, e = this.data.length; e > d; d++) {
            var f = this.data.charCodeAt(d);
            f > 65536 ? (b[0] = 240 | (1835008 & f) >>> 18, b[1] = 128 | (258048 & f) >>> 12, b[2] = 128 | (4032 & f) >>> 6, b[3] = 128 | 63 & f) : f > 2048 ? (b[0] = 224 | (61440 & f) >>> 12, b[1] = 128 | (4032 & f) >>> 6, b[2] = 128 | 63 & f) : f > 128 ? (b[0] = 192 | (1984 & f) >>> 6, b[1] = 128 | 63 & f) : b[0] = f, this.parsedData = this.parsedData.concat(b)
        }
        this.parsedData.length != this.data.length && (this.parsedData.unshift(191), this.parsedData.unshift(187), this.parsedData.unshift(239))
    }

    function b(a, b) {
        this.typeNumber = a, this.errorCorrectLevel = b, this.modules = null, this.moduleCount = 0, this.dataCache = null, this.dataList = []
    }

    function i(a, b) {
        if (void 0 == a.length) throw new Error(a.length + "/" + b);
        for (var c = 0; c < a.length && 0 == a[c];) c++;
        this.num = new Array(a.length - c + b);
        for (var d = 0; d < a.length - c; d++) this.num[d] = a[d + c]
    }

    function j(a, b) {
        this.totalCount = a, this.dataCount = b
    }

    function k() {
        this.buffer = [], this.length = 0
    }

    function m() {
        return "undefined" != typeof CanvasRenderingContext2D
    }

    function n() {
        var a = !1,
            b = navigator.userAgent;
        return /android/i.test(b) && (a = !0, aMat = b.toString().match(/android ([0-9]\.[0-9])/i), aMat && aMat[1] && (a = parseFloat(aMat[1]))), a
    }

    function r(a, b) {
        for (var c = 1, e = s(a), f = 0, g = l.length; g >= f; f++) {
            var h = 0;
            switch (b) {
                case d.L:
                    h = l[f][0];
                    break;
                case d.M:
                    h = l[f][1];
                    break;
                case d.Q:
                    h = l[f][2];
                    break;
                case d.H:
                    h = l[f][3]
            }
            if (h >= e) break;
            c++
        }
        if (c > l.length) throw new Error("Too long data");
        return c
    }

    function s(a) {
        var b = encodeURI(a).toString().replace(/\%[0-9a-fA-F]{2}/g, "a");
        return b.length + (b.length != a ? 3 : 0)
    }
    a.prototype = {
        getLength: function() {
            return this.parsedData.length
        },
        write: function(a) {
            for (var b = 0, c = this.parsedData.length; c > b; b++) a.put(this.parsedData[b], 8)
        }
    }, b.prototype = {
        addData: function(b) {
            var c = new a(b);
            this.dataList.push(c), this.dataCache = null
        },
        isDark: function(a, b) {
            if (0 > a || this.moduleCount <= a || 0 > b || this.moduleCount <= b) throw new Error(a + "," + b);
            return this.modules[a][b]
        },
        getModuleCount: function() {
            return this.moduleCount
        },
        make: function() {
            this.makeImpl(!1, this.getBestMaskPattern())
        },
        makeImpl: function(a, c) {
            this.moduleCount = 4 * this.typeNumber + 17, this.modules = new Array(this.moduleCount);
            for (var d = 0; d < this.moduleCount; d++) {
                this.modules[d] = new Array(this.moduleCount);
                for (var e = 0; e < this.moduleCount; e++) this.modules[d][e] = null
            }
            this.setupPositionProbePattern(0, 0), this.setupPositionProbePattern(this.moduleCount - 7, 0), this.setupPositionProbePattern(0, this.moduleCount - 7), this.setupPositionAdjustPattern(), this.setupTimingPattern(), this.setupTypeInfo(a, c), this.typeNumber >= 7 && this.setupTypeNumber(a), null == this.dataCache && (this.dataCache = b.createData(this.typeNumber, this.errorCorrectLevel, this.dataList)), this.mapData(this.dataCache, c)
        },
        setupPositionProbePattern: function(a, b) {
            for (var c = -1; 7 >= c; c++)
                if (!(-1 >= a + c || this.moduleCount <= a + c))
                    for (var d = -1; 7 >= d; d++) - 1 >= b + d || this.moduleCount <= b + d || (this.modules[a + c][b + d] = c >= 0 && 6 >= c && (0 == d || 6 == d) || d >= 0 && 6 >= d && (0 == c || 6 == c) || c >= 2 && 4 >= c && d >= 2 && 4 >= d ? !0 : !1)
        },
        getBestMaskPattern: function() {
            for (var a = 0, b = 0, c = 0; 8 > c; c++) {
                this.makeImpl(!0, c);
                var d = f.getLostPoint(this);
                (0 == c || a > d) && (a = d, b = c)
            }
            return b
        },
        createMovieClip: function(a, b, c) {
            var d = a.createEmptyMovieClip(b, c),
                e = 1;
            this.make();
            for (var f = 0; f < this.modules.length; f++)
                for (var g = f * e, h = 0; h < this.modules[f].length; h++) {
                    var i = h * e,
                        j = this.modules[f][h];
                    j && (d.beginFill(0, 100), d.moveTo(i, g), d.lineTo(i + e, g), d.lineTo(i + e, g + e), d.lineTo(i, g + e), d.endFill())
                }
            return d
        },
        setupTimingPattern: function() {
            for (var a = 8; a < this.moduleCount - 8; a++) null == this.modules[a][6] && (this.modules[a][6] = 0 == a % 2);
            for (var b = 8; b < this.moduleCount - 8; b++) null == this.modules[6][b] && (this.modules[6][b] = 0 == b % 2)
        },
        setupPositionAdjustPattern: function() {
            for (var a = f.getPatternPosition(this.typeNumber), b = 0; b < a.length; b++)
                for (var c = 0; c < a.length; c++) {
                    var d = a[b],
                        e = a[c];
                    if (null == this.modules[d][e])
                        for (var g = -2; 2 >= g; g++)
                            for (var h = -2; 2 >= h; h++) this.modules[d + g][e + h] = -2 == g || 2 == g || -2 == h || 2 == h || 0 == g && 0 == h ? !0 : !1
                }
        },
        setupTypeNumber: function(a) {
            for (var b = f.getBCHTypeNumber(this.typeNumber), c = 0; 18 > c; c++) {
                var d = !a && 1 == (1 & b >> c);
                this.modules[Math.floor(c / 3)][c % 3 + this.moduleCount - 8 - 3] = d
            }
            for (var c = 0; 18 > c; c++) {
                var d = !a && 1 == (1 & b >> c);
                this.modules[c % 3 + this.moduleCount - 8 - 3][Math.floor(c / 3)] = d
            }
        },
        setupTypeInfo: function(a, b) {
            for (var c = this.errorCorrectLevel << 3 | b, d = f.getBCHTypeInfo(c), e = 0; 15 > e; e++) {
                var g = !a && 1 == (1 & d >> e);
                6 > e ? this.modules[e][8] = g : 8 > e ? this.modules[e + 1][8] = g : this.modules[this.moduleCount - 15 + e][8] = g
            }
            for (var e = 0; 15 > e; e++) {
                var g = !a && 1 == (1 & d >> e);
                8 > e ? this.modules[8][this.moduleCount - e - 1] = g : 9 > e ? this.modules[8][15 - e - 1 + 1] = g : this.modules[8][15 - e - 1] = g
            }
            this.modules[this.moduleCount - 8][8] = !a
        },
        mapData: function(a, b) {
            for (var c = -1, d = this.moduleCount - 1, e = 7, g = 0, h = this.moduleCount - 1; h > 0; h -= 2)
                for (6 == h && h--;;) {
                    for (var i = 0; 2 > i; i++)
                        if (null == this.modules[d][h - i]) {
                            var j = !1;
                            g < a.length && (j = 1 == (1 & a[g] >>> e));
                            var k = f.getMask(b, d, h - i);
                            k && (j = !j), this.modules[d][h - i] = j, e--, -1 == e && (g++, e = 7)
                        }
                    if (d += c, 0 > d || this.moduleCount <= d) {
                        d -= c, c = -c;
                        break
                    }
                }
        }
    }, b.PAD0 = 236, b.PAD1 = 17, b.createData = function(a, c, d) {
        for (var e = j.getRSBlocks(a, c), g = new k, h = 0; h < d.length; h++) {
            var i = d[h];
            g.put(i.mode, 4), g.put(i.getLength(), f.getLengthInBits(i.mode, a)), i.write(g)
        }
        for (var l = 0, h = 0; h < e.length; h++) l += e[h].dataCount;
        if (g.getLengthInBits() > 8 * l) throw new Error("code length overflow. (" + g.getLengthInBits() + ">" + 8 * l + ")");
        for (g.getLengthInBits() + 4 <= 8 * l && g.put(0, 4); 0 != g.getLengthInBits() % 8;) g.putBit(!1);
        for (;;) {
            if (g.getLengthInBits() >= 8 * l) break;
            if (g.put(b.PAD0, 8), g.getLengthInBits() >= 8 * l) break;
            g.put(b.PAD1, 8)
        }
        return b.createBytes(g, e)
    }, b.createBytes = function(a, b) {
        for (var c = 0, d = 0, e = 0, g = new Array(b.length), h = new Array(b.length), j = 0; j < b.length; j++) {
            var k = b[j].dataCount,
                l = b[j].totalCount - k;
            d = Math.max(d, k), e = Math.max(e, l), g[j] = new Array(k);
            for (var m = 0; m < g[j].length; m++) g[j][m] = 255 & a.buffer[m + c];
            c += k;
            var n = f.getErrorCorrectPolynomial(l),
                o = new i(g[j], n.getLength() - 1),
                p = o.mod(n);
            h[j] = new Array(n.getLength() - 1);
            for (var m = 0; m < h[j].length; m++) {
                var q = m + p.getLength() - h[j].length;
                h[j][m] = q >= 0 ? p.get(q) : 0
            }
        }
        for (var r = 0, m = 0; m < b.length; m++) r += b[m].totalCount;
        for (var s = new Array(r), t = 0, m = 0; d > m; m++)
            for (var j = 0; j < b.length; j++) m < g[j].length && (s[t++] = g[j][m]);
        for (var m = 0; e > m; m++)
            for (var j = 0; j < b.length; j++) m < h[j].length && (s[t++] = h[j][m]);
        return s
    };
    for (var c = {
            MODE_NUMBER: 1,
            MODE_ALPHA_NUM: 2,
            MODE_8BIT_BYTE: 4,
            MODE_KANJI: 8
        }, d = {
            L: 1,
            M: 0,
            Q: 3,
            H: 2
        }, e = {
            PATTERN000: 0,
            PATTERN001: 1,
            PATTERN010: 2,
            PATTERN011: 3,
            PATTERN100: 4,
            PATTERN101: 5,
            PATTERN110: 6,
            PATTERN111: 7
        }, f = {
            PATTERN_POSITION_TABLE: [
                [],
                [6, 18],
                [6, 22],
                [6, 26],
                [6, 30],
                [6, 34],
                [6, 22, 38],
                [6, 24, 42],
                [6, 26, 46],
                [6, 28, 50],
                [6, 30, 54],
                [6, 32, 58],
                [6, 34, 62],
                [6, 26, 46, 66],
                [6, 26, 48, 70],
                [6, 26, 50, 74],
                [6, 30, 54, 78],
                [6, 30, 56, 82],
                [6, 30, 58, 86],
                [6, 34, 62, 90],
                [6, 28, 50, 72, 94],
                [6, 26, 50, 74, 98],
                [6, 30, 54, 78, 102],
                [6, 28, 54, 80, 106],
                [6, 32, 58, 84, 110],
                [6, 30, 58, 86, 114],
                [6, 34, 62, 90, 118],
                [6, 26, 50, 74, 98, 122],
                [6, 30, 54, 78, 102, 126],
                [6, 26, 52, 78, 104, 130],
                [6, 30, 56, 82, 108, 134],
                [6, 34, 60, 86, 112, 138],
                [6, 30, 58, 86, 114, 142],
                [6, 34, 62, 90, 118, 146],
                [6, 30, 54, 78, 102, 126, 150],
                [6, 24, 50, 76, 102, 128, 154],
                [6, 28, 54, 80, 106, 132, 158],
                [6, 32, 58, 84, 110, 136, 162],
                [6, 26, 54, 82, 110, 138, 166],
                [6, 30, 58, 86, 114, 142, 170]
            ],
            G15: 1335,
            G18: 7973,
            G15_MASK: 21522,
            getBCHTypeInfo: function(a) {
                for (var b = a << 10; f.getBCHDigit(b) - f.getBCHDigit(f.G15) >= 0;) b ^= f.G15 << f.getBCHDigit(b) - f.getBCHDigit(f.G15);
                return (a << 10 | b) ^ f.G15_MASK
            },
            getBCHTypeNumber: function(a) {
                for (var b = a << 12; f.getBCHDigit(b) - f.getBCHDigit(f.G18) >= 0;) b ^= f.G18 << f.getBCHDigit(b) - f.getBCHDigit(f.G18);
                return a << 12 | b
            },
            getBCHDigit: function(a) {
                for (var b = 0; 0 != a;) b++, a >>>= 1;
                return b
            },
            getPatternPosition: function(a) {
                return f.PATTERN_POSITION_TABLE[a - 1]
            },
            getMask: function(a, b, c) {
                switch (a) {
                    case e.PATTERN000:
                        return 0 == (b + c) % 2;
                    case e.PATTERN001:
                        return 0 == b % 2;
                    case e.PATTERN010:
                        return 0 == c % 3;
                    case e.PATTERN011:
                        return 0 == (b + c) % 3;
                    case e.PATTERN100:
                        return 0 == (Math.floor(b / 2) + Math.floor(c / 3)) % 2;
                    case e.PATTERN101:
                        return 0 == b * c % 2 + b * c % 3;
                    case e.PATTERN110:
                        return 0 == (b * c % 2 + b * c % 3) % 2;
                    case e.PATTERN111:
                        return 0 == (b * c % 3 + (b + c) % 2) % 2;
                    default:
                        throw new Error("bad maskPattern:" + a)
                }
            },
            getErrorCorrectPolynomial: function(a) {
                for (var b = new i([1], 0), c = 0; a > c; c++) b = b.multiply(new i([1, g.gexp(c)], 0));
                return b
            },
            getLengthInBits: function(a, b) {
                if (b >= 1 && 10 > b) switch (a) {
                    case c.MODE_NUMBER:
                        return 10;
                    case c.MODE_ALPHA_NUM:
                        return 9;
                    case c.MODE_8BIT_BYTE:
                        return 8;
                    case c.MODE_KANJI:
                        return 8;
                    default:
                        throw new Error("mode:" + a)
                } else if (27 > b) switch (a) {
                    case c.MODE_NUMBER:
                        return 12;
                    case c.MODE_ALPHA_NUM:
                        return 11;
                    case c.MODE_8BIT_BYTE:
                        return 16;
                    case c.MODE_KANJI:
                        return 10;
                    default:
                        throw new Error("mode:" + a)
                } else {
                    if (!(41 > b)) throw new Error("type:" + b);
                    switch (a) {
                        case c.MODE_NUMBER:
                            return 14;
                        case c.MODE_ALPHA_NUM:
                            return 13;
                        case c.MODE_8BIT_BYTE:
                            return 16;
                        case c.MODE_KANJI:
                            return 12;
                        default:
                            throw new Error("mode:" + a)
                    }
                }
            },
            getLostPoint: function(a) {
                for (var b = a.getModuleCount(), c = 0, d = 0; b > d; d++)
                    for (var e = 0; b > e; e++) {
                        for (var f = 0, g = a.isDark(d, e), h = -1; 1 >= h; h++)
                            if (!(0 > d + h || d + h >= b))
                                for (var i = -1; 1 >= i; i++) 0 > e + i || e + i >= b || (0 != h || 0 != i) && g == a.isDark(d + h, e + i) && f++;
                        f > 5 && (c += 3 + f - 5)
                    }
                for (var d = 0; b - 1 > d; d++)
                    for (var e = 0; b - 1 > e; e++) {
                        var j = 0;
                        a.isDark(d, e) && j++, a.isDark(d + 1, e) && j++, a.isDark(d, e + 1) && j++, a.isDark(d + 1, e + 1) && j++, (0 == j || 4 == j) && (c += 3)
                    }
                for (var d = 0; b > d; d++)
                    for (var e = 0; b - 6 > e; e++) a.isDark(d, e) && !a.isDark(d, e + 1) && a.isDark(d, e + 2) && a.isDark(d, e + 3) && a.isDark(d, e + 4) && !a.isDark(d, e + 5) && a.isDark(d, e + 6) && (c += 40);
                for (var e = 0; b > e; e++)
                    for (var d = 0; b - 6 > d; d++) a.isDark(d, e) && !a.isDark(d + 1, e) && a.isDark(d + 2, e) && a.isDark(d + 3, e) && a.isDark(d + 4, e) && !a.isDark(d + 5, e) && a.isDark(d + 6, e) && (c += 40);
                for (var k = 0, e = 0; b > e; e++)
                    for (var d = 0; b > d; d++) a.isDark(d, e) && k++;
                var l = Math.abs(100 * k / b / b - 50) / 5;
                return c += 10 * l
            }
        }, g = {
            glog: function(a) {
                if (1 > a) throw new Error("glog(" + a + ")");
                return g.LOG_TABLE[a]
            },
            gexp: function(a) {
                for (; 0 > a;) a += 255;
                for (; a >= 256;) a -= 255;
                return g.EXP_TABLE[a]
            },
            EXP_TABLE: new Array(256),
            LOG_TABLE: new Array(256)
        }, h = 0; 8 > h; h++) g.EXP_TABLE[h] = 1 << h;
    for (var h = 8; 256 > h; h++) g.EXP_TABLE[h] = g.EXP_TABLE[h - 4] ^ g.EXP_TABLE[h - 5] ^ g.EXP_TABLE[h - 6] ^ g.EXP_TABLE[h - 8];
    for (var h = 0; 255 > h; h++) g.LOG_TABLE[g.EXP_TABLE[h]] = h;
    i.prototype = {get: function(a) {
            return this.num[a]
        },
        getLength: function() {
            return this.num.length
        },
        multiply: function(a) {
            for (var b = new Array(this.getLength() + a.getLength() - 1), c = 0; c < this.getLength(); c++)
                for (var d = 0; d < a.getLength(); d++) b[c + d] ^= g.gexp(g.glog(this.get(c)) + g.glog(a.get(d)));
            return new i(b, 0)
        },
        mod: function(a) {
            if (this.getLength() - a.getLength() < 0) return this;
            for (var b = g.glog(this.get(0)) - g.glog(a.get(0)), c = new Array(this.getLength()), d = 0; d < this.getLength(); d++) c[d] = this.get(d);
            for (var d = 0; d < a.getLength(); d++) c[d] ^= g.gexp(g.glog(a.get(d)) + b);
            return new i(c, 0).mod(a)
        }
    }, j.RS_BLOCK_TABLE = [
        [1, 26, 19],
        [1, 26, 16],
        [1, 26, 13],
        [1, 26, 9],
        [1, 44, 34],
        [1, 44, 28],
        [1, 44, 22],
        [1, 44, 16],
        [1, 70, 55],
        [1, 70, 44],
        [2, 35, 17],
        [2, 35, 13],
        [1, 100, 80],
        [2, 50, 32],
        [2, 50, 24],
        [4, 25, 9],
        [1, 134, 108],
        [2, 67, 43],
        [2, 33, 15, 2, 34, 16],
        [2, 33, 11, 2, 34, 12],
        [2, 86, 68],
        [4, 43, 27],
        [4, 43, 19],
        [4, 43, 15],
        [2, 98, 78],
        [4, 49, 31],
        [2, 32, 14, 4, 33, 15],
        [4, 39, 13, 1, 40, 14],
        [2, 121, 97],
        [2, 60, 38, 2, 61, 39],
        [4, 40, 18, 2, 41, 19],
        [4, 40, 14, 2, 41, 15],
        [2, 146, 116],
        [3, 58, 36, 2, 59, 37],
        [4, 36, 16, 4, 37, 17],
        [4, 36, 12, 4, 37, 13],
        [2, 86, 68, 2, 87, 69],
        [4, 69, 43, 1, 70, 44],
        [6, 43, 19, 2, 44, 20],
        [6, 43, 15, 2, 44, 16],
        [4, 101, 81],
        [1, 80, 50, 4, 81, 51],
        [4, 50, 22, 4, 51, 23],
        [3, 36, 12, 8, 37, 13],
        [2, 116, 92, 2, 117, 93],
        [6, 58, 36, 2, 59, 37],
        [4, 46, 20, 6, 47, 21],
        [7, 42, 14, 4, 43, 15],
        [4, 133, 107],
        [8, 59, 37, 1, 60, 38],
        [8, 44, 20, 4, 45, 21],
        [12, 33, 11, 4, 34, 12],
        [3, 145, 115, 1, 146, 116],
        [4, 64, 40, 5, 65, 41],
        [11, 36, 16, 5, 37, 17],
        [11, 36, 12, 5, 37, 13],
        [5, 109, 87, 1, 110, 88],
        [5, 65, 41, 5, 66, 42],
        [5, 54, 24, 7, 55, 25],
        [11, 36, 12],
        [5, 122, 98, 1, 123, 99],
        [7, 73, 45, 3, 74, 46],
        [15, 43, 19, 2, 44, 20],
        [3, 45, 15, 13, 46, 16],
        [1, 135, 107, 5, 136, 108],
        [10, 74, 46, 1, 75, 47],
        [1, 50, 22, 15, 51, 23],
        [2, 42, 14, 17, 43, 15],
        [5, 150, 120, 1, 151, 121],
        [9, 69, 43, 4, 70, 44],
        [17, 50, 22, 1, 51, 23],
        [2, 42, 14, 19, 43, 15],
        [3, 141, 113, 4, 142, 114],
        [3, 70, 44, 11, 71, 45],
        [17, 47, 21, 4, 48, 22],
        [9, 39, 13, 16, 40, 14],
        [3, 135, 107, 5, 136, 108],
        [3, 67, 41, 13, 68, 42],
        [15, 54, 24, 5, 55, 25],
        [15, 43, 15, 10, 44, 16],
        [4, 144, 116, 4, 145, 117],
        [17, 68, 42],
        [17, 50, 22, 6, 51, 23],
        [19, 46, 16, 6, 47, 17],
        [2, 139, 111, 7, 140, 112],
        [17, 74, 46],
        [7, 54, 24, 16, 55, 25],
        [34, 37, 13],
        [4, 151, 121, 5, 152, 122],
        [4, 75, 47, 14, 76, 48],
        [11, 54, 24, 14, 55, 25],
        [16, 45, 15, 14, 46, 16],
        [6, 147, 117, 4, 148, 118],
        [6, 73, 45, 14, 74, 46],
        [11, 54, 24, 16, 55, 25],
        [30, 46, 16, 2, 47, 17],
        [8, 132, 106, 4, 133, 107],
        [8, 75, 47, 13, 76, 48],
        [7, 54, 24, 22, 55, 25],
        [22, 45, 15, 13, 46, 16],
        [10, 142, 114, 2, 143, 115],
        [19, 74, 46, 4, 75, 47],
        [28, 50, 22, 6, 51, 23],
        [33, 46, 16, 4, 47, 17],
        [8, 152, 122, 4, 153, 123],
        [22, 73, 45, 3, 74, 46],
        [8, 53, 23, 26, 54, 24],
        [12, 45, 15, 28, 46, 16],
        [3, 147, 117, 10, 148, 118],
        [3, 73, 45, 23, 74, 46],
        [4, 54, 24, 31, 55, 25],
        [11, 45, 15, 31, 46, 16],
        [7, 146, 116, 7, 147, 117],
        [21, 73, 45, 7, 74, 46],
        [1, 53, 23, 37, 54, 24],
        [19, 45, 15, 26, 46, 16],
        [5, 145, 115, 10, 146, 116],
        [19, 75, 47, 10, 76, 48],
        [15, 54, 24, 25, 55, 25],
        [23, 45, 15, 25, 46, 16],
        [13, 145, 115, 3, 146, 116],
        [2, 74, 46, 29, 75, 47],
        [42, 54, 24, 1, 55, 25],
        [23, 45, 15, 28, 46, 16],
        [17, 145, 115],
        [10, 74, 46, 23, 75, 47],
        [10, 54, 24, 35, 55, 25],
        [19, 45, 15, 35, 46, 16],
        [17, 145, 115, 1, 146, 116],
        [14, 74, 46, 21, 75, 47],
        [29, 54, 24, 19, 55, 25],
        [11, 45, 15, 46, 46, 16],
        [13, 145, 115, 6, 146, 116],
        [14, 74, 46, 23, 75, 47],
        [44, 54, 24, 7, 55, 25],
        [59, 46, 16, 1, 47, 17],
        [12, 151, 121, 7, 152, 122],
        [12, 75, 47, 26, 76, 48],
        [39, 54, 24, 14, 55, 25],
        [22, 45, 15, 41, 46, 16],
        [6, 151, 121, 14, 152, 122],
        [6, 75, 47, 34, 76, 48],
        [46, 54, 24, 10, 55, 25],
        [2, 45, 15, 64, 46, 16],
        [17, 152, 122, 4, 153, 123],
        [29, 74, 46, 14, 75, 47],
        [49, 54, 24, 10, 55, 25],
        [24, 45, 15, 46, 46, 16],
        [4, 152, 122, 18, 153, 123],
        [13, 74, 46, 32, 75, 47],
        [48, 54, 24, 14, 55, 25],
        [42, 45, 15, 32, 46, 16],
        [20, 147, 117, 4, 148, 118],
        [40, 75, 47, 7, 76, 48],
        [43, 54, 24, 22, 55, 25],
        [10, 45, 15, 67, 46, 16],
        [19, 148, 118, 6, 149, 119],
        [18, 75, 47, 31, 76, 48],
        [34, 54, 24, 34, 55, 25],
        [20, 45, 15, 61, 46, 16]
    ], j.getRSBlocks = function(a, b) {
        var c = j.getRsBlockTable(a, b);
        if (void 0 == c) throw new Error("bad rs block @ typeNumber:" + a + "/errorCorrectLevel:" + b);
        for (var d = c.length / 3, e = [], f = 0; d > f; f++)
            for (var g = c[3 * f + 0], h = c[3 * f + 1], i = c[3 * f + 2], k = 0; g > k; k++) e.push(new j(h, i));
        return e
    }, j.getRsBlockTable = function(a, b) {
        switch (b) {
            case d.L:
                return j.RS_BLOCK_TABLE[4 * (a - 1) + 0];
            case d.M:
                return j.RS_BLOCK_TABLE[4 * (a - 1) + 1];
            case d.Q:
                return j.RS_BLOCK_TABLE[4 * (a - 1) + 2];
            case d.H:
                return j.RS_BLOCK_TABLE[4 * (a - 1) + 3];
            default:
                return void 0
        }
    }, k.prototype = {get: function(a) {
            var b = Math.floor(a / 8);
            return 1 == (1 & this.buffer[b] >>> 7 - a % 8)
        },
        put: function(a, b) {
            for (var c = 0; b > c; c++) this.putBit(1 == (1 & a >>> b - c - 1))
        },
        getLengthInBits: function() {
            return this.length
        },
        putBit: function(a) {
            var b = Math.floor(this.length / 8);
            this.buffer.length <= b && this.buffer.push(0), a && (this.buffer[b] |= 128 >>> this.length % 8), this.length++
        }
    };
    var l = [
            [17, 14, 11, 7],
            [32, 26, 20, 14],
            [53, 42, 32, 24],
            [78, 62, 46, 34],
            [106, 84, 60, 44],
            [134, 106, 74, 58],
            [154, 122, 86, 64],
            [192, 152, 108, 84],
            [230, 180, 130, 98],
            [271, 213, 151, 119],
            [321, 251, 177, 137],
            [367, 287, 203, 155],
            [425, 331, 241, 177],
            [458, 362, 258, 194],
            [520, 412, 292, 220],
            [586, 450, 322, 250],
            [644, 504, 364, 280],
            [718, 560, 394, 310],
            [792, 624, 442, 338],
            [858, 666, 482, 382],
            [929, 711, 509, 403],
            [1003, 779, 565, 439],
            [1091, 857, 611, 461],
            [1171, 911, 661, 511],
            [1273, 997, 715, 535],
            [1367, 1059, 751, 593],
            [1465, 1125, 805, 625],
            [1528, 1190, 868, 658],
            [1628, 1264, 908, 698],
            [1732, 1370, 982, 742],
            [1840, 1452, 1030, 790],
            [1952, 1538, 1112, 842],
            [2068, 1628, 1168, 898],
            [2188, 1722, 1228, 958],
            [2303, 1809, 1283, 983],
            [2431, 1911, 1351, 1051],
            [2563, 1989, 1423, 1093],
            [2699, 2099, 1499, 1139],
            [2809, 2213, 1579, 1219],
            [2953, 2331, 1663, 1273]
        ],
        o = function() {
            var a = function(a, b) {
                this._el = a, this._htOption = b
            };
            return a.prototype.draw = function(a) {
                function g(a, b) {
                    var c = document.createElementNS("http://www.w3.org/2000/svg", a);
                    for (var d in b) b.hasOwnProperty(d) && c.setAttribute(d, b[d]);
                    return c
                }
                var b = this._htOption,
                    c = this._el,
                    d = a.getModuleCount();
                Math.floor(b.width / d), Math.floor(b.height / d), this.clear();
                var h = g("svg", {
                    viewBox: "0 0 " + String(d) + " " + String(d),
                    width: "100%",
                    height: "100%",
                    fill: b.colorLight
                });
                h.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:xlink", "http://www.w3.org/1999/xlink"), c.appendChild(h), h.appendChild(g("rect", {
                    fill: b.colorDark,
                    width: "1",
                    height: "1",
                    id: "template"
                }));
                for (var i = 0; d > i; i++)
                    for (var j = 0; d > j; j++)
                        if (a.isDark(i, j)) {
                            var k = g("use", {
                                x: String(i),
                                y: String(j)
                            });
                            k.setAttributeNS("http://www.w3.org/1999/xlink", "href", "#template"), h.appendChild(k)
                        }
            }, a.prototype.clear = function() {
                for (; this._el.hasChildNodes();) this._el.removeChild(this._el.lastChild)
            }, a
        }(),
        p = "svg" === document.documentElement.tagName.toLowerCase(),
        q = p ? o : m() ? function() {
            function a() {
                this._elImage.src = this._elCanvas.toDataURL("image/png"), this._elImage.style.display = "block", this._elCanvas.style.display = "none"
            }

            function d(a, b) {
                var c = this;
                if (c._fFail = b, c._fSuccess = a, null === c._bSupportDataURI) {
                    var d = document.createElement("img"),
                        e = function() {
                            c._bSupportDataURI = !1, c._fFail && _fFail.call(c)
                        },
                        f = function() {
                            c._bSupportDataURI = !0, c._fSuccess && c._fSuccess.call(c)
                        };
                    return d.onabort = e, d.onerror = e, d.onload = f, d.src = "data:image/gif;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAFCAYAAACNbyblAAAAHElEQVQI12P4//8/w38GIAXDIBKE0DHxgljNBAAO9TXL0Y4OHwAAAABJRU5ErkJggg==", void 0
                }
                c._bSupportDataURI === !0 && c._fSuccess ? c._fSuccess.call(c) : c._bSupportDataURI === !1 && c._fFail && c._fFail.call(c)
            }
            if (this._android && this._android <= 2.1) {
                var b = 1 / window.devicePixelRatio,
                    c = CanvasRenderingContext2D.prototype.drawImage;
                CanvasRenderingContext2D.prototype.drawImage = function(a, d, e, f, g, h, i, j) {
                    if ("nodeName" in a && /img/i.test(a.nodeName))
                        for (var l = arguments.length - 1; l >= 1; l--) arguments[l] = arguments[l] * b;
                    else "undefined" == typeof j && (arguments[1] *= b, arguments[2] *= b, arguments[3] *= b, arguments[4] *= b);
                    c.apply(this, arguments)
                }
            }
            var e = function(a, b) {
                this._bIsPainted = !1, this._android = n(), this._htOption = b, this._elCanvas = document.createElement("canvas"), this._elCanvas.width = b.width, this._elCanvas.height = b.height, a.appendChild(this._elCanvas), this._el = a, this._oContext = this._elCanvas.getContext("2d"), this._bIsPainted = !1, this._elImage = document.createElement("img"), this._elImage.style.display = "none", this._el.appendChild(this._elImage), this._bSupportDataURI = null
            };
            return e.prototype.draw = function(a) {
                var b = this._elImage,
                    c = this._oContext,
                    d = this._htOption,
                    e = a.getModuleCount(),
                    f = d.width / e,
                    g = d.height / e,
                    h = Math.round(f),
                    i = Math.round(g);
                b.style.display = "none", this.clear();
                for (var j = 0; e > j; j++)
                    for (var k = 0; e > k; k++) {
                        var l = a.isDark(j, k),
                            m = k * f,
                            n = j * g;
                        c.strokeStyle = l ? d.colorDark : d.colorLight, c.lineWidth = 1, c.fillStyle = l ? d.colorDark : d.colorLight, c.fillRect(m, n, f, g), c.strokeRect(Math.floor(m) + .5, Math.floor(n) + .5, h, i), c.strokeRect(Math.ceil(m) - .5, Math.ceil(n) - .5, h, i)
                    }
                this._bIsPainted = !0
            }, e.prototype.makeImage = function() {
                this._bIsPainted && d.call(this, a)
            }, e.prototype.isPainted = function() {
                return this._bIsPainted
            }, e.prototype.clear = function() {
                this._oContext.clearRect(0, 0, this._elCanvas.width, this._elCanvas.height), this._bIsPainted = !1
            }, e.prototype.round = function(a) {
                return a ? Math.floor(1e3 * a) / 1e3 : a
            }, e
        }() : function() {
            var a = function(a, b) {
                this._el = a, this._htOption = b
            };
            return a.prototype.draw = function(a) {
                for (var b = this._htOption, c = this._el, d = a.getModuleCount(), e = Math.floor(b.width / d), f = Math.floor(b.height / d), g = ['<table style="border:0;border-collapse:collapse;">'], h = 0; d > h; h++) {
                    g.push("<tr>");
                    for (var i = 0; d > i; i++) g.push('<td style="border:0;border-collapse:collapse;padding:0;margin:0;width:' + e + "px;height:" + f + "px;background-color:" + (a.isDark(h, i) ? b.colorDark : b.colorLight) + ';"></td>');
                    g.push("</tr>")
                }
                g.push("</table>"), c.innerHTML = g.join("");
                var j = c.childNodes[0],
                    k = (b.width - j.offsetWidth) / 2,
                    l = (b.height - j.offsetHeight) / 2;
                k > 0 && l > 0 && (j.style.margin = l + "px " + k + "px")
            }, a.prototype.clear = function() {
                this._el.innerHTML = ""
            }, a
        }();
    QRCode = function(a, b) {
        if (this._htOption = {
                width: 256,
                height: 256,
                typeNumber: 4,
                colorDark: "#000000",
                colorLight: "#ffffff",
                correctLevel: d.H
            }, "string" == typeof b && (b = {
                text: b
            }), b)
            for (var c in b) this._htOption[c] = b[c];
        "string" == typeof a && (a = document.getElementById(a)), this._android = n(), this._el = a, this._oQRCode = null, this._oDrawing = new q(this._el, this._htOption), this._htOption.text && this.makeCode(this._htOption.text)
    }, QRCode.prototype.makeCode = function(a) {
        this._oQRCode = new b(r(a, this._htOption.correctLevel), this._htOption.correctLevel), this._oQRCode.addData(a), this._oQRCode.make(), this._oDrawing.draw(this._oQRCode), this.makeImage()
    }, QRCode.prototype.makeImage = function() {
        "function" == typeof this._oDrawing.makeImage && (!this._android || this._android >= 3) && this._oDrawing.makeImage()
    }, QRCode.prototype.clear = function() {
        this._oDrawing.clear()
    }, QRCode.CorrectLevel = d
}();;
Vue.component('hipay-cards', {
    name: 'HiPay-Cards',
    delimiters: ['%%', '%%'],
    data() {
        return {
            brandSelector: {
                networks: [],
                selectedNetwork: '',
                brandCatalog: {
                    'cb': {
                        label: 'CB',
                        iconClass: 'icon-cb'
                    },
                    'visa': {
                        label: 'Visa',
                        iconClass: 'icon-visa'
                    },
                    'mastercard': {
                        label: 'Mastercard',
                        iconClass: 'icon-mastercard'
                    },
                    'maestro': {
                        label: 'Maestro',
                        iconClass: 'icon-maestro'
                    },
                    'bcmc': {
                        label: 'Bancontact',
                        iconClass: 'icon-bancontact'
                    },
                    'american express': {
                        label: 'American Express',
                        iconClass: 'icon-amex'
                    }
                },
                isLoading: false,
                lookupSeq: 0,
                lastProbedBin: '',
                tokenizeTimestamps: [],
                isSupported: true,
            },
            isCvcDisabled: false
        }
    },
    watch: {
        'brandSelector.selectedNetwork' (network) {
            $('#hipay-payment-product').val(network || '');
            this.applyCardTypeRules(network);
        }, 'brandSelector.isLoading' () {
            Vue.nextTick(() => {
                this.setPaymentState();
            });
        }, 'brandSelector.isSupported' () {
            Vue.nextTick(() => {
                this.setPaymentState();
            });
        }
    },
    computed: {
        isSingleNetwork() {
            return this.brandSelector.networks.length === 1;
        }
    },
    methods: {
        setPaymentState() {
            EventBus.$emit('payment_is_valid_set', this.brandSelector.isSupported && !this.brandSelector.isLoading);
        }, brandMeta(network) {
            return this.brandSelector.brandCatalog[network] || {
                label: network,
                iconClass: ''
            };
        }, selectNetwork(network) {
            if (this.isSingleNetwork) {
                return;
            }
            this.brandSelector.selectedNetwork = network;
        }, isNetworkSelected(network) {
            return !this.isSingleNetwork && network === this.brandSelector.selectedNetwork;
        }, setNetworks(networks) {
            if (!Array.isArray(networks) || networks.length === 0) {
                this.brandSelector.networks = [];
                this.brandSelector.selectedNetwork = '';
                return;
            }
            this.brandSelector.networks = networks;
            this.brandSelector.selectedNetwork = networks[0];
        }, isCardNumberComplete(digits) {
            return digits.length >= 13 && digits.length <= 19 && this.luhnIsValid(digits);
        }, luhnIsValid(digits) {
            let sum = 0;
            let alt = false;
            for (let i = digits.length - 1; i >= 0; i--) {
                let n = parseInt(digits.charAt(i), 10);
                if (isNaN(n)) {
                    return false;
                }
                if (alt) {
                    n *= 2;
                    if (n > 9) {
                        n -= 9;
                    }
                }
                sum += n;
                alt = !alt;
            }
            return sum > 0 && sum % 10 === 0;
        }, onCardNumberInput(value) {
            const digits = value.replace(/\s/g, '');
            const seq = ++this.brandSelector.lookupSeq;
            if (!this.isCardNumberComplete(digits)) {
                this.setNetworks([]);
                this.brandSelector.lastProbedBin = '';
                this.brandSelector.isLoading = false;
                return;
            }
            this.probeBrandsForCardNumber(digits, seq);
        }, isProbeRateLimited() {
            const MAX_CALLS = 10;
            const WINDOW_MS = 60000;
            const now = Date.now();
            this.brandSelector.tokenizeTimestamps = this.brandSelector.tokenizeTimestamps.filter((timestamp) => {
                return now - timestamp < WINDOW_MS;
            });
            return this.brandSelector.tokenizeTimestamps.length >= MAX_CALLS;
        }, applyCardTypeRules(cardType) {
            this.brandSelector.isSupported = true;
            this.isCvcDisabled = cardType === 'bcmc';
            if (cardType === 'american express') {
                this.brandSelector.isSupported = false;
            }
        }, probeBrandsForCardNumber(digits, seq) {
            const bin = digits.substring(0, 8);
            if (bin === this.brandSelector.lastProbedBin) {
                return;
            }
            if (!window.ig_hipay || typeof window.ig_hipay.tokenize !== 'function') {
                return;
            }
            if (this.isProbeRateLimited()) {
                return;
            }
            this.brandSelector.lastProbedBin = bin;
            this.brandSelector.tokenizeTimestamps.push(Date.now());
            this.setNetworks([]);
            this.brandSelector.isLoading = true;
            const probeParams = {
                cardNumber: digits,
                cvc: '000',
                expiryMonth: '12',
                expiryYear: '30',
                cardHolder: 'PROBE',
                multiUse: 0
            };
            window.ig_hipay.tokenize(probeParams).then((result) => {
                if (seq !== this.brandSelector.lookupSeq) {
                    return;
                }
                this.brandSelector.isLoading = false;
                const networks = [];
                const brand = result && result.brand ? String(result.brand).toLowerCase() : null;
                const domestic = result && result.domestic_network ? String(result.domestic_network).toLowerCase() : null;
                if (domestic) {
                    networks.push(domestic);
                }
                if (brand && brand !== domestic) {
                    networks.push(brand);
                }
                this.setNetworks(networks);
            }).catch(() => {
                if (seq !== this.brandSelector.lookupSeq) {
                    return;
                }
                this.brandSelector.isLoading = false;
                this.brandSelector.lastProbedBin = '';
            });
        }
    }
});;
Vue.component('hipay-mbway', {
    name: 'HiPay-MBWay',
    delimiters: ['%%', '%%'],
    data() {
        return {
            phone: '',
            isInvalid: false
        }
    },
    watch: {
        phone() {
            this.validate();
        }
    },
    methods: {
        validate($event = null) {
            const length = this.phone.length;
            if (length > 9) {
                this.isInvalid = true;
            } else if (9 === length) {
                this.isInvalid = null === this.phone.match(/^9\d{8}$/);
            } else if (null !== $event && length > 0 && 9 !== length) {
                this.isInvalid = true;
            }
        }, isFormValid(paymentMethod = null) {
            if ('MB_WAY' !== paymentMethod) {
                return true;
            }
            if ('' === this.phone) {
                this.isInvalid = true;
            } else {
                this.validate();
            }
            if (this.isInvalid) {
                const $input = $(this.$refs.input);
                window.scrollTo({
                    top: $input.closest('.payment-platform-row').offset().top - 100,
                    behavior: 'smooth'
                });
                setTimeout(() => {
                    $(this.$refs.errorMessage).pulse({
                        times: 4,
                        duration: 200
                    });
                }, 300);
            }
            return !this.isInvalid;
        }
    }
});;
const staticPayByLinkOrderData = {
    orderId: null,
    orderStatus: null,
    orderHistoryUrl: null,
    updateInterval: {
        interval: null,
        iterationCount: 0
    },
    payByLinkUrl: null,
    isPaymentLinkExpired: false,
}
Vue.component('pay-by-link', {
    name: 'payByLink',
    delimiters: ['%%', '%%'],
    data() {
        return {
            isLoading: false,
            order: staticPayByLinkOrderData
        }
    },
    watch: {
        'order.orderId' () {
            this.checkForOrderStatusUpdate();
        }
    },
    methods: {
        renderPayByLinkUrl() {
            if (!validateSubmit(false, false)) {
                return false;
            }
            this.isLoading = true;
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: $('#buy-card-form').serialize(),
                dataType: 'JSON',
            }).done((data) => {
                this.order.orderId = data.reference;
                this.order.orderStatus = 0;
                this.order.orderHistoryUrl = data.returnUrl;
                this.order.payByLinkUrl = data.url;
                this.renderQRCode();
                this.isLoading = false;
            });
        }, renderQRCode() {
            new QRCode('qrcode', {
                text: this.order.payByLinkUrl,
                colorDark: '#272727'
            });
        }, checkForOrderStatusUpdate() {
            const intervalTimer = 5000;
            this.order.updateInterval.interval = setInterval(() => {
                if (this.order.updateInterval.iterationCount > 200) {
                    clearInterval(this.order.updateInterval.interval);
                    this.order.updateInterval.interval = null;
                    this.order.isPaymentLinkExpired = true;
                }
                ++this.order.updateInterval.iterationCount;
                $.ajax({
                    url: window.historyListingUrl + this.order.orderId + '/',
                    data: {
                        process: 'update_status',
                        current_statuses: String(this.order.orderStatus),
                        usid: $('meta[name=ig-usid]').attr('content')
                    },
                    type: 'POST',
                    dataType: 'JSON'
                }).done((data) => {
                    if (!data.has_update) {
                        return;
                    }
                    clearInterval(this.order.updateInterval.interval);
                    this.order.updateInterval.interval = null;
                    window.location.href = this.order.orderHistoryUrl;
                });
            }, intervalTimer);
        }
    },
    mounted() {
        if (this.order.payByLinkUrl !== null) {
            this.renderQRCode();
        }
    }
});;
Vue.component('pagbrasil-pix', {
    name: 'pagBrasilPix',
    delimiters: ['%%', '%%'],
    data() {
        return {
            isMobile: window.isMobile,
            isLoading: false,
            isQrCodeVisible: false,
            order: {
                orderId: null,
                orderStatus: null,
                orderHistoryUrl: null,
                updateInterval: {
                    interval: null,
                    iterationCount: 0
                },
                pagBrasilPixUrl: null,
                pagBrasilPixCode: null,
                isPaymentLinkExpired: false
            }
        }
    },
    watch: {
        'order.orderId' () {
            this.checkForOrderStatusUpdate();
        }
    },
    methods: {
        renderPagBrasilPixCode(type) {
            if (!validateSubmit(false, false)) {
                return false;
            }
            if ('copiedCode' === type && this.order.pagBrasilPixCode !== null) {
                this.copyCodeToClipboard();
                return false;
            }
            if ('qrCode' === type && this.order.pagBrasilPixUrl !== null) {
                this.isQrCodeVisible = true;
                return false;
            }
            this.isLoading = true;
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: $('#buy-card-form').serialize(),
                dataType: 'JSON',
            }).done((data) => {
                if (data.success === false) {
                    let options = {
                        message: data.error.description
                    };
                    if (data.error.title) {
                        options.title = data.error.title;
                    }
                    window.igPopin.showWarning(options);
                    this.isLoading = false;
                    return false;
                }
                this.order.orderId = data.order.order_id;
                this.order.orderStatus = 0;
                this.order.orderHistoryUrl = data.order.redirect_url;
                this.order.pagBrasilPixCode = data.order.pix_code;
                this.order.pagBrasilPixUrl = data.order.pix_image;
                if (type === 'copiedCode') {
                    this.copyCodeToClipboard();
                    this.isLoading = false;
                    return false;
                } else if (type === 'qrCode') {
                    this.isQrCodeVisible = true;
                }
                this.isLoading = false;
            });
        }, checkForOrderStatusUpdate() {
            const intervalTimer = 7200;
            this.order.updateInterval.interval = setInterval(() => {
                if (this.order.updateInterval.iterationCount > 200) {
                    clearInterval(this.order.updateInterval.interval);
                    this.order.updateInterval.interval = null;
                    this.order.isPaymentLinkExpired = true;
                }
                ++this.order.updateInterval.iterationCount;
                $.ajax({
                    url: window.historyListingUrl + this.order.orderId + '/',
                    data: {
                        process: 'update_status',
                        current_statuses: String(this.order.orderStatus),
                        usid: $('meta[name=ig-usid]').attr('content')
                    },
                    type: 'POST',
                    dataType: 'JSON'
                }).done((data) => {
                    if (!data.has_update) {
                        return;
                    }
                    clearInterval(this.order.updateInterval.interval);
                    this.order.updateInterval.interval = null;
                    window.location.href = this.order.orderHistoryUrl;
                });
            }, intervalTimer);
        }, copyCodeToClipboard() {
            navigator.clipboard.writeText(this.order.pagBrasilPixCode);
            window.igPopin.showInfo({
                message: window.paymentLangs.copiedCode
            });
        }
    },
    mounted() {
        if (this.order.pagBrasilPixUrl !== null) {
            this.renderQRCode();
        }
    }
});;
const PAGBRASIL_CARDHOLDER_MAX_LENGTH = 30;
const PAGBRASIL_DECLINE_FIELDS = {
    '07': {
        key: 'cardnumber',
        selector: '#pagbrasil_cardnumber',
        lang: 'cardNumberInvalid'
    },
    '10': {
        key: 'expiration',
        selector: '#pagbrasil_expiration',
        lang: 'cardExpired'
    },
    '15': {
        key: 'cvv',
        selector: '#pagbrasil_cvv',
        lang: 'cardCvvInvalid'
    },
    '19': {
        key: 'expiration',
        selector: '#pagbrasil_expiration',
        lang: 'cardExpiryInvalid'
    },
};
const PAGBRASIL_DECLINE_REASONS = {
    '01': 'bank',
    '02': 'bank',
    '03': 'bank',
    '05': 'bank',
    '12': 'bank',
    '04': 'retry',
    '13': 'retry',
    '09': 'limit',
    '11': 'notAllowed',
    '14': 'notAllowed',
    '16': 'notAllowed',
    '17': 'installments',
};
Vue.component('pagbrasil-card', {
    name: 'pagBrasilCard',
    delimiters: ['%%', '%%'],
    data() {
        return {
            is_loading: false,
            is_pending_capture: false,
            is_mpi_ready: null,
            three_ds_timeout: null,
            selected_installments: 1,
            installment_plans: [],
            errors: {
                cardnumber: null,
                expiration: null,
                cvv: null,
                holder: null,
                cpf: null,
            },
            order: {
                order_id: null,
                order_history_url: null,
            }
        }
    },
    watch: {
        selected_installments() {
            EventBus.$emit('pagbrasil:installment_fee_changed', this.selectedPlan ? .feePercent || 0);
        },
    },
    computed: {
        selectedPlan() {
            return this.installment_plans.find((plan) => plan.n === this.selected_installments) || null;
        }, currentAmountBrl() {
            return parseFloat(this.selectedPlan ? .totalBrl) || 0;
        },
    },
    methods: {
        validateTaxId(value) {
            return this.isCpfValid(value) || this.isCnpjValid(value);
        }, isCpfValid(value) {
            const cpf = String(value || '').replace(/[^0-9]/g, '');
            if (cpf.length !== 11 || new Set(cpf).size === 1) {
                return false;
            }
            let sum = 0;
            for (let i = 0; i < 9; i++) {
                sum += parseInt(cpf[i]) * (10 - i);
            }
            if (parseInt(cpf[9]) !== ((10 * sum) % 11) % 10) {
                return false;
            }
            sum = 0;
            for (let i = 0; i < 10; i++) {
                sum += parseInt(cpf[i]) * (11 - i);
            }
            return parseInt(cpf[10]) === ((10 * sum) % 11) % 10;
        }, isCnpjValid(value) {
            const cnpj = this.normalizeTaxIdValue(value);
            if (cnpj.length !== 14 || new Set(cnpj).size === 1) {
                return false;
            }
            let j = 5;
            let k = 6;
            let sum1 = 0;
            let sum2 = 0;
            for (let i = 0; i < 13; i++) {
                if (j === 1) {
                    j = 9;
                }
                if (k === 1) {
                    k = 9;
                }
                const a = cnpj.charCodeAt(i) - 48;
                sum2 += a * k;
                if (i < 12) {
                    sum1 += a * j;
                }
                j--;
                k--;
            }
            const digit1 = sum1 % 11 < 2 ? 0 : 11 - (sum1 % 11);
            const digit2 = sum2 % 11 < 2 ? 0 : 11 - (sum2 % 11);
            return parseInt(cnpj[12]) === digit1 && parseInt(cnpj[13]) === digit2;
        }, normalizeTaxIdValue(value) {
            return String(value || '').toUpperCase().replace(/[^A-Z0-9]/g, '');
        }, normalizedTaxId() {
            return this.normalizeTaxIdValue($('input[name=pagbrasil_cpf]').val());
        }, get3DSDiagnostic() {
            if (typeof $PB === 'undefined' || typeof $PB.getAuth3DS !== 'function') {
                return null;
            }
            const auth = $PB.getAuth3DS();
            if (!auth) {
                return null;
            }
            return {
                type: auth.type || null,
                method: auth.method || null,
                eci: auth.eci || null,
                version: auth.version || null,
                xid: auth.xid || null,
                reference_id: auth.reference_id || null,
                return_code: auth.returnCode || null,
                return_message: auth.returnMessage || null,
            };
        }, logPaymentError(message, details, level) {
            if (typeof Rollbar === 'undefined') {
                return;
            }
            const method = (level === 'warning') ? 'warning' : 'error';
            Rollbar[method](new Error('Cannot pay with PagBrasil: ' + message), {
                order_id: this.order.order_id,
                installments: this.selected_installments,
                auth_3ds: this.get3DSDiagnostic(),
                details: details || {},
            });
        }, resetFieldErrors() {
            this.errors = {
                cardnumber: null,
                expiration: null,
                cvv: null,
                holder: null,
                cpf: null,
            };
        }, markFieldError($field) {
            const $form = $('#pagbrasil_payment_form');
            $field.addClass('error').pulse({
                times: 3,
                duration: 200
            });
            if ($form.offset().top < $(window).scrollTop()) {
                $([document.documentElement, document.body]).animate({
                    scrollTop: $form.offset().top - 200
                }, 500);
            }
        }, setFieldError(key, $field, message) {
            this.errors[key] = message;
            this.markFieldError($field);
        }, isCardFormValid() {
            this.resetFieldErrors();
            const number = $('#pagbrasil_cardnumber').val().replace(/\s/g, '');
            const expiry = $('#pagbrasil_expiration').val();
            const cvv = $('#pagbrasil_cvv').val();
            const holder = $('#pagbrasil_holder').val().trim();
            if (!this.isCardNumberValid(number)) {
                this.setFieldError('cardnumber', $('#pagbrasil_cardnumber'), window.paymentLangs.cardNumberInvalid);
                return false;
            }
            const expiryYear = expiry.replace(/\s/g, '').split('/')[1] || '';
            const expiryParts = Payment.fns.cardExpiryVal(expiry);
            if (expiryYear.length !== 2 || !Payment.fns.validateCardExpiry(expiryParts.month, expiryParts.year)) {
                this.setFieldError('expiration', $('#pagbrasil_expiration'), window.paymentLangs.cardExpiryInvalid);
                return false;
            }
            if (!Payment.fns.validateCardCVC(cvv)) {
                this.setFieldError('cvv', $('#pagbrasil_cvv'), window.paymentLangs.cardCvvInvalid);
                return false;
            }
            if (!holder) {
                this.setFieldError('holder', $('#pagbrasil_holder'), window.paymentLangs.cardHolderRequired);
                return false;
            }
            if (holder.length > PAGBRASIL_CARDHOLDER_MAX_LENGTH) {
                this.setFieldError('holder', $('#pagbrasil_holder'), window.paymentLangs.cardHolderTooLong);
                return false;
            }
            return true;
        }, isCardNumberValid(digits) {
            if (!/^\d{14,19}$/.test(digits)) {
                return false;
            }
            let sum = 0;
            let alt = false;
            for (let i = digits.length - 1; i >= 0; i--) {
                let n = parseInt(digits.charAt(i), 10);
                if (alt) {
                    n *= 2;
                    if (n > 9) {
                        n -= 9;
                    }
                }
                sum += n;
                alt = !alt;
            }
            return sum > 0 && sum % 10 === 0;
        }, onPayClicked() {
            if (this.is_loading || this.is_pending_capture) {
                return false;
            }
            if (!validateSubmit(false, false)) {
                return false;
            }
            if (!this.isCardFormValid()) {
                return false;
            }
            if (!this.validateTaxId($('input[name=pagbrasil_cpf]').val())) {
                this.setFieldError('cpf', $('input[name=pagbrasil_cpf]'), window.paymentLangs.invalidCpf);
                return false;
            }
            if (!this.isSdkLoaded() || !this.is_mpi_ready) {
                window.igPopin.showWarning({
                    message: window.paymentLangs.genericError
                });
                return false;
            }
            this.is_loading = true;
            $.fancybox.open({
                src: '#pagbrasilCardProcessing',
                baseClass: 'fancybox-fullpage',
                modal: true,
                buttons: []
            });
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: $('#buy-card-form').serialize(),
                dataType: 'JSON',
            }).done((data) => {
                if (data.success === false) {
                    let options = {
                        message: data.error ? .description || window.paymentLangs.genericError
                    };
                    if (data.error ? .title) {
                        options.title = data.error.title;
                    }
                    this.logPaymentError('order creation refused by IG', {
                        error: data.error,
                    });
                    $.fancybox.close();
                    window.igPopin.showWarning(options);
                    this.is_loading = false;
                    return false;
                }
                this.order.order_id = data.order.order_id;
                this.order.order_history_url = data.order.redirect_url;
                if (window.isDevMode) {
                    window.location.href = data.order.redirect_url;
                    return;
                }
                this.startPagBrasilAuth(data.order);
            }).fail((xhr, errorType) => {
                this.logPaymentError('order creation request failed', {
                    status: xhr.status,
                    response: xhr.responseText,
                    error_type: errorType,
                });
                $.fancybox.close();
                window.igPopin.showWarning({
                    message: window.paymentLangs.genericError
                });
                this.is_loading = false;
            });
        }, extractCep(address) {
            const match = (address || '').match(/\b(\d{5})-?(\d{3})\b/);
            return match ? match[1] + match[2] : window.pagBrasilConfig.billing.cepFallback;
        }, startPagBrasilAuth(orderData) {
            const addressValue = $('input[name=address]').val();
            const cep = this.extractCep(addressValue);
            $PB.setOrder({
                order: String(orderData.order_id),
                product_name: orderData.product_name,
                amount_brl: parseFloat(orderData.amount_brl),
            });
            const merchantConfig = {
                pbtoken: window.pagBrasilConfig.pbToken,
                merchant: window.pagBrasilConfig.merchant,
                cc_authentication: '2',
                cc_authentication_onfailure: '1',
            };
            if (window.isDevMode) {
                merchantConfig.homolog = true;
            }
            $PB.setMerchant(merchantConfig);
            $PB.setCustomer({
                customer_name: $('input[name=fullname]').val(),
                customer_taxid: this.normalizedTaxId(),
                customer_email: window.pagBrasilConfig.userEmail,
                customer_phone: window.pagBrasilConfig.billing.phone,
                address_street: addressValue,
                address_zip: cep,
                address_city: window.pagBrasilConfig.billing.city,
                address_state: window.pagBrasilConfig.billing.state,
            });
            $PB.setPayment({
                payment_method: 'C',
                cc_installments: orderData.cc_installments
            });
            $PB.setCard({
                cc_save: 0,
                cc_auth: 1,
                cc_installments: orderData.cc_installments,
                cc_holder: document.querySelector('input[PB_cc_holder]').value.trim(),
                cc_number: document.querySelector('input[PB_cc_number]').value.replace(/\s/g, ''),
                cc_expiration: document.querySelector('input[PB_cc_expiration]').value.replace(/\s/g, ''),
                cc_cvv: document.querySelector('input[PB_cc_cvv]').value.trim(),
            });
            this.populate3DSFields(orderData);
            this.three_ds_timeout = setTimeout(() => {
                if (this.is_loading) {
                    this.onCardOrderError('3DS did not resolve within 10 minutes', {
                        is_mpi_ready: this.is_mpi_ready !== null,
                    });
                }
            }, 600000);
            this.is_mpi_ready.then(() => {
                this.submitCardOrder(orderData);
            });
        }, resolveDeclineOutcome(errorCode) {
            const code = String(errorCode ? ? '').padStart(2, '0');
            const field = PAGBRASIL_DECLINE_FIELDS[code];
            if (field) {
                return {
                    level: 'warning',
                    field: field
                };
            }
            const reason = PAGBRASIL_DECLINE_REASONS[code];
            if (!reason) {
                return {
                    level: 'error',
                    userMessage: window.paymentLangs.genericError
                };
            }
            return {
                level: 'warning',
                userMessage: window.paymentLangs.cardDeclined[reason]
            };
        }, onCardOrderError(message, details, options) {
            const settings = options || {};
            this.logPaymentError(message, details, settings.level);
            clearTimeout(this.three_ds_timeout);
            $.fancybox.close();
            if (settings.field) {
                this.setFieldError(settings.field.key, $(settings.field.selector), window.paymentLangs[settings.field.lang]);
            } else if (settings.userMessage) {
                window.igPopin.showWarning({
                    message: settings.userMessage
                });
            } else {
                this.markFieldError($('#pagbrasil_cardnumber'));
            }
            this.is_loading = false;
        }, submitCardOrder(orderData) {
            setTimeout(() => {
                $.ajax({
                    type: 'POST',
                    url: window.location.href,
                    data: {
                        process: 'pagbrasil_oauth_token',
                        usid: $('meta[name=ig-usid]').attr('content'),
                    },
                    dataType: 'JSON',
                }).done((tokenData) => {
                    if (!tokenData.success || !tokenData.access_token) {
                        this.onCardOrderError('OAuth token missing', {
                            response: tokenData,
                        });
                        return;
                    }
                    $PB.setOAuthToken(tokenData.access_token);
                    try {
                        $PB.doAddOrder((ret) => {
                            clearTimeout(this.three_ds_timeout);
                            if (ret.order_status === 'PA') {
                                const auth = $PB.getAuth3DS();
                                if (!auth) {
                                    this.onCardOrderError('3DS authentication data missing', {
                                        order_status: ret.order_status,
                                    });
                                    return;
                                }
                                this.notifyServerCardAuthorized(auth.eci, auth.version, ret.cc_brand);
                            } else {
                                this.onCardOrderError('order not authorized', {
                                    order_status: ret.order_status,
                                    error_code: ret.error_code,
                                    error_code_brand: ret.error_code_brand,
                                    add_order_return: ret,
                                }, this.resolveDeclineOutcome(ret.error_code));
                            }
                        }, (sdkError) => {
                            if (sdkError === null) {
                                this.onCardOrderError('3DS authentication refused', {}, {
                                    level: 'warning',
                                    userMessage: window.paymentLangs.card3dsFailed,
                                });
                                return;
                            }
                            this.onCardOrderError('doAddOrder rejected', {
                                sdk_error: sdkError,
                            });
                        });
                    } catch (e) {
                        this.onCardOrderError('doAddOrder threw', {
                            exception: e ? .msg || e ? .message || String(e),
                            code: e ? .cod ? ? e ? .code ? ? null,
                        });
                    }
                }).fail((xhr, errorType) => {
                    this.onCardOrderError('OAuth token request failed', {
                        status: xhr.status,
                        response: xhr.responseText,
                        error_type: errorType,
                    });
                });
            }, 0);
        }, populate3DSFields(orderData) {
            const set = (id, value) => {
                let el = document.querySelector('#' + id);
                if (!el) {
                    el = document.createElement('input');
                    el.type = 'hidden';
                    el.id = id;
                    document.body.appendChild(el);
                }
                el.value = String(value ? ? '');
            };
            const amountCents = Math.round(parseFloat(orderData.amount_brl) * 100);
            set('PB_3ds_order_number', orderData.order_id);
            set('PB_3ds_amount_brl_cents', amountCents);
            set('PB_3ds_payment_method', 'C');
            set('PB_3ds_cc_installments', orderData.cc_installments);
            set('PB_3ds_customer_taxid', this.normalizedTaxId());
            set('PB_3ds_billto_contactname', $('input[name=fullname]').val());
            set('PB_3ds_billTo_email', window.pagBrasilConfig.userEmail);
            set('PB_3ds_billTo_phonenumber', window.pagBrasilConfig.billing.phone);
            const addressValue = $('input[name=address]').val();
            set('PB_3ds_billTo_street1', addressValue);
            set('PB_3ds_billTo_city', window.pagBrasilConfig.billing.city);
            set('PB_3ds_billTo_state', window.pagBrasilConfig.billing.state);
            set('PB_3ds_billto_zipcode', this.extractCep(addressValue));
        }, notifyServerCardAuthorized(eci, version, ccBrand) {
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: {
                    process: 'pagbrasil_card_authorize',
                    order_id: this.order.order_id,
                    usid: $('meta[name=ig-usid]').attr('content'),
                    eci: (eci != null && eci !== '') ? eci : null,
                    version: (version != null && version !== '') ? version : null,
                    cc_brand: (ccBrand != null && ccBrand !== '') ? ccBrand : null
                },
                dataType: 'JSON',
            }).done((data) => {
                if (data.success === false) {
                    let options = {
                        message: data.error ? .description || window.paymentLangs.genericError
                    };
                    if (data.error ? .title) {
                        options.title = data.error.title;
                    }
                    this.logPaymentError('card authorized but IG refused the capture', {
                        error: data.error,
                    });
                    $.fancybox.close();
                    window.igPopin.showWarning(options);
                    this.is_loading = false;
                    return false;
                }
                this.is_pending_capture = true;
                this.is_loading = false;
                window.location.href = this.order.order_history_url;
            }).fail((xhr, errorType) => {
                this.logPaymentError('card authorized but IG notification failed', {
                    status: xhr.status,
                    response: xhr.responseText,
                    error_type: errorType,
                });
                $.fancybox.close();
                window.igPopin.showWarning({
                    message: window.paymentLangs.genericError
                });
                this.is_loading = false;
            });
        }, isSdkLoaded() {
            return typeof $PB !== 'undefined';
        }, bootstrapMpi() {
            if (this.is_mpi_ready) {
                return;
            }
            if (!this.isSdkLoaded()) {
                this.logPaymentError('SDK not loaded', {}, 'warning');
                return;
            }
            this.is_mpi_ready = new Promise((resolve) => {
                $PB.setCallbackAuthenticateReady(resolve);
            });
            $PB.setOrder({
                order: '0',
                amount_brl: 0
            });
            const merchantBootstrapConfig = {
                pbtoken: window.pagBrasilConfig.pbToken,
                merchant: window.pagBrasilConfig.merchant,
                cc_authentication: '2',
                cc_authentication_onfailure: '1',
            };
            if (window.isDevMode) {
                merchantBootstrapConfig.homolog = true;
            }
            $PB.setMerchant(merchantBootstrapConfig);
            this.populate3DSFields({
                order_id: '0',
                amount_brl: this.currentAmountBrl,
                cc_installments: this.selected_installments
            });
        },
    },
    created() {
        this.installment_plans = window.pagBrasilConfig.installmentPlans;
    },
    mounted() {
        const self = this;
        $('#pagbrasil_payment_form').on('input change', '.pagbrasil-input', function() {
            $(this).removeClass('error');
            const key = $(this).data('error-key');
            if (key && self.errors[key]) {
                self.errors[key] = null;
            }
        });
    },
});;
const REVOLUT_CARD_STATUS = Object.freeze({
    IDLE: 'idle',
    MOUNTING: 'mounting',
    MOUNTED: 'mounted',
    SUBMITTING: 'submitting',
});
const REVOLUT_SAVED_CARD_STATUS = Object.freeze({
    IDLE: 'idle',
    CHARGING: 'charging',
    DONE: 'done',
});
const REVOLUT_CARD_MODE = Object.freeze({
    SAVED: 'saved',
    FRESH: 'fresh',
});
const REVOLUT_SAVED_CARD_STATE_INTERVAL = 1000;
const REVOLUT_SAVED_CARD_STATE_MAX_ATTEMPTS = 30;
const REVOLUT_SAVED_CARD_CHALLENGE_STATE_INTERVAL = 3000;
const REVOLUT_SAVED_CARD_CHALLENGE_STATE_MAX_ATTEMPTS = 200;
Vue.component('revolut-card', {
    name: 'revolutCard',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid],
    props: ['userCards'],
    data() {
        return {
            mode: this.userCards && this.userCards.length > 0 ? REVOLUT_CARD_MODE.SAVED : REVOLUT_CARD_MODE.FRESH,
            lastTotalPrice: null,
            card: {
                status: REVOLUT_CARD_STATUS.IDLE,
                isValid: false,
                shouldSave: false,
                isFormOpen: !(this.userCards && this.userCards.length > 0),
                mountedTotalPrice: null,
                refreshTimeout: null,
            },
            savedCard: {
                status: REVOLUT_SAVED_CARD_STATUS.IDLE,
                list: (this.userCards ? ? []).slice(),
                selectedToken: null,
                chargeXhr: null,
                guardId: 0,
                orderId: null,
                fallbackUrl: null,
                stateAttempts: 0,
                stateTimeout: null,
                isChallengeOpen: false,
            },
        }
    },
    computed: {
        isSavedCardMode() {
            return REVOLUT_CARD_MODE.SAVED === this.mode;
        }, isFreshCardMode() {
            return REVOLUT_CARD_MODE.FRESH === this.mode;
        }, isCardFormOpen() {
            return this.card.isFormOpen || 0 === this.savedCard.list.length;
        }, isCardPayDisabled() {
            return REVOLUT_CARD_STATUS.MOUNTED !== this.card.status || !this.card.isValid;
        }, isSavedCardPayDisabled() {
            return REVOLUT_SAVED_CARD_STATUS.IDLE !== this.savedCard.status || !this.savedCard.selectedToken;
        },
    },
    methods: {
        refresh(shouldDisplay, totalPrice) {
            this.lastTotalPrice = Number(totalPrice).toFixed(2);
            if (REVOLUT_SAVED_CARD_STATUS.IDLE !== this.savedCard.status) {
                return;
            }
            clearTimeout(this.card.refreshTimeout);
            if (REVOLUT_CARD_STATUS.SUBMITTING === this.card.status) {
                return;
            }
            if (!shouldDisplay || !this.isCardFormOpen) {
                if (REVOLUT_CARD_STATUS.IDLE !== this.card.status) {
                    this.resetCard();
                }
                return;
            }
            this.card.refreshTimeout = setTimeout(() => {
                if (REVOLUT_CARD_STATUS.SUBMITTING === this.card.status) {
                    return;
                }
                if (REVOLUT_CARD_STATUS.IDLE === this.card.status || this.lastTotalPrice !== this.card.mountedTotalPrice) {
                    this.mountCard(this.lastTotalPrice);
                }
            }, 500);
        }, onPayClicked() {
            if (REVOLUT_CARD_STATUS.MOUNTING === this.card.status || REVOLUT_CARD_STATUS.SUBMITTING === this.card.status) {
                return;
            }
            if (REVOLUT_CARD_STATUS.MOUNTED !== this.card.status) {
                this.mountCard(this.lastTotalPrice);
                return;
            }
            this.card.status = REVOLUT_CARD_STATUS.SUBMITTING;
            this.submitCard();
        }, mountCard(totalPrice) {
            this.card.status = REVOLUT_CARD_STATUS.MOUNTING;
            this.card.isValid = false;
            this.card.mountedTotalPrice = totalPrice;
            window.mountRevolutCardField(totalPrice, {
                onMounted: () => {
                    this.card.status = REVOLUT_CARD_STATUS.MOUNTED;
                },
                onValidation: (isValid) => {
                    this.card.isValid = isValid;
                },
                onDecline: () => {
                    if (REVOLUT_CARD_STATUS.SUBMITTING === this.card.status) {
                        this.mountCard(this.card.mountedTotalPrice);
                    } else {
                        this.resetCard();
                    }
                },
                onError: () => {
                    const wasSubmitting = REVOLUT_CARD_STATUS.SUBMITTING === this.card.status;
                    const lastMountedTotalPrice = this.card.mountedTotalPrice;
                    this.resetCard();
                    if (wasSubmitting) {
                        this.mountCard(lastMountedTotalPrice);
                    }
                },
                onUnavailable: () => {
                    this.resetCard();
                    this.$emit('unavailable');
                },
                onFocus: () => {
                    this.selectNewCard();
                },
            });
        }, submitCard() {
            const submitted = window.submitRevolutCardField({
                onTimeout: () => {
                    this.resetCard();
                },
                onFailure: () => {
                    this.card.status = REVOLUT_CARD_STATUS.MOUNTED;
                },
                onExpired: (amount) => {
                    if (amount) {
                        this.lastTotalPrice = Number(amount).toFixed(2);
                    }
                    this.mountCard(this.lastTotalPrice);
                },
            }, this.card.shouldSave);
            if (!submitted) {
                this.card.status = REVOLUT_CARD_STATUS.MOUNTED;
            }
        }, resetCard() {
            window.destroyRevolutCardField();
            this.card.status = REVOLUT_CARD_STATUS.IDLE;
            this.card.isValid = false;
            this.card.mountedTotalPrice = null;
        }, useAnotherCard() {
            if (REVOLUT_SAVED_CARD_STATUS.IDLE !== this.savedCard.status) {
                return;
            }
            this.card.isFormOpen = true;
            this.selectNewCard();
            if (REVOLUT_CARD_STATUS.IDLE === this.card.status) {
                this.mountCard(this.lastTotalPrice);
            }
        }, selectNewCard() {
            if (REVOLUT_SAVED_CARD_STATUS.IDLE !== this.savedCard.status) {
                return;
            }
            this.mode = REVOLUT_CARD_MODE.FRESH;
            this.savedCard.selectedToken = null;
        }, useSavedCard() {
            if (REVOLUT_CARD_STATUS.SUBMITTING === this.card.status) {
                this.savedCard.selectedToken = null;
                return;
            }
            this.mode = REVOLUT_CARD_MODE.SAVED;
        }, deleteSavedCard(userCard) {
            window.igConfirmPopin.show({
                iconName: 'warning',
                message: window.paymentLangs._PAYMENT_CARDS_CONFIRM_DELETION_,
                cancelMessage: window.paymentLangs._PAYMENT_CARDS_CANCEL_DELETION_,
                onConfirm: () => {
                    const showError = () => {
                        window.igPopin.showWarning({
                            title: window.paymentLangs._PAYMENT_TITLE_ERROR_,
                            message: window.paymentLangs._PAYMENT_ERROR_MESSAGE_INTERNAL_
                        });
                    };
                    $.ajax({
                        type: 'POST',
                        url: window.accountHref,
                        data: {
                            process: 'deleteCard',
                            user_card: userCard.token,
                            type: userCard.type,
                            usid: this.getUsid()
                        },
                        dataType: 'JSON',
                        success: (data) => {
                            if (!data || !data.success) {
                                showError();
                                return;
                            }
                            this.savedCard.list = this.savedCard.list.filter((card) => card.token !== userCard.token);
                            if (this.savedCard.selectedToken === userCard.token) {
                                this.savedCard.selectedToken = null;
                            }
                            if (0 === this.savedCard.list.length) {
                                this.useAnotherCard();
                            }
                        },
                        error: showError
                    });
                }
            });
        }, collectBrowserEnvironment() {
            return {
                type: 'browser',
                time_zone_utc_offset: new Date().getTimezoneOffset(),
                color_depth: screen.colorDepth,
                screen_width: screen.width,
                screen_height: screen.height,
                java_enabled: (function() {
                    try {
                        return navigator.javaEnabled();
                    } catch (e) {
                        return false;
                    }
                })(),
                challenge_window_width: 500,
                browser_url: window.location.href
            };
        }, onSavedCardPay() {
            if (REVOLUT_SAVED_CARD_STATUS.IDLE !== this.savedCard.status) {
                return;
            }
            if (!this.savedCard.selectedToken) {
                window.igPopin.showWarning({
                    message: window.missingCreditCard
                });
                return;
            }
            this.savedCard.status = REVOLUT_SAVED_CARD_STATUS.CHARGING;
            window.openRevolutCardProcessingPopin();
            this.savedCard.guardId++;
            this.savedCard.stateAttempts = 0;
            this.savedCard.orderId = null;
            this.savedCard.fallbackUrl = null;
            this.savedCard.isChallengeOpen = false;
            const guardId = this.savedCard.guardId;
            const data = $('#buy-card-form').serializeArray().concat([{
                name: 'environment',
                value: JSON.stringify(this.collectBrowserEnvironment())
            }, {
                name: 'is_ajax_response',
                value: 1
            }]);
            this.sendSavedCardRequest(data, guardId, () => {
                this.leaveForHistory();
            });
        }, sendSavedCardRequest(data, guardId, onFailure) {
            this.savedCard.chargeXhr = $.ajax({
                type: 'POST',
                url: window.location.href,
                data: data,
                dataType: 'JSON'
            });
            this.savedCard.chargeXhr.always(() => {
                this.savedCard.chargeXhr = null;
            });
            this.savedCard.chargeXhr.then((response) => {
                if (guardId !== this.savedCard.guardId) {
                    return;
                }
                this.onSavedCardChargeResponse(response);
            }, (jqXHR, textStatus) => {
                if ('abort' === textStatus || guardId !== this.savedCard.guardId) {
                    return;
                }
                onFailure();
            });
        }, onSavedCardChargeResponse(response) {
            if (!response.success && this.savedCard.orderId && !response.error) {
                this.leaveForHistory();
                return;
            }
            if (!response.success) {
                this.savedCard.status = REVOLUT_SAVED_CARD_STATUS.IDLE;
                this.closeSavedCardPopins();
                if (response.redirection && response.redirection !== 'undefined') {
                    window.location.href = response.redirection;
                    return;
                }
                window.igPopin.showWarning({
                    title: (response.error && response.error.title) || window.paymentLangs._PAYMENT_TITLE_ERROR_,
                    message: (response.error && response.error.description) || window.paymentLangs._PAYMENT_ERROR_MESSAGE_INTERNAL_
                });
                return;
            }
            if (response.pending || response.action) {
                this.savedCard.orderId = response.order_id;
                this.savedCard.fallbackUrl = response.redirect_url;
                if (response.action && !this.savedCard.isChallengeOpen) {
                    this.openSavedCardChallenge(response.action.url);
                }
                this.scheduleSavedCardStateCheck();
                return;
            }
            this.savedCard.status = REVOLUT_SAVED_CARD_STATUS.DONE;
            window.location.href = response.redirect_url;
        }, openSavedCardChallenge(url) {
            this.savedCard.isChallengeOpen = true;
            this.savedCard.stateAttempts = 0;
            window.openRevolutCardChallengePopin(url, () => {
                this.cancelSavedCardCharge();
            });
        }, closeSavedCardPopins() {
            this.savedCard.isChallengeOpen = false;
            window.closeRevolutCardChallengePopin();
            window.closeRevolutCardProcessingPopin();
        }, scheduleSavedCardStateCheck() {
            const maxAttempts = this.savedCard.isChallengeOpen ? REVOLUT_SAVED_CARD_CHALLENGE_STATE_MAX_ATTEMPTS : REVOLUT_SAVED_CARD_STATE_MAX_ATTEMPTS;
            if (this.savedCard.stateAttempts >= maxAttempts) {
                this.leaveForHistory();
                return;
            }
            const guardId = this.savedCard.guardId;
            this.savedCard.stateTimeout = setTimeout(() => {
                if (guardId !== this.savedCard.guardId) {
                    return;
                }
                this.savedCard.stateAttempts++;
                this.fetchSavedCardState(guardId);
            }, this.savedCard.isChallengeOpen ? REVOLUT_SAVED_CARD_CHALLENGE_STATE_INTERVAL : REVOLUT_SAVED_CARD_STATE_INTERVAL);
        }, leaveForHistory() {
            this.savedCard.status = REVOLUT_SAVED_CARD_STATUS.DONE;
            window.location.href = this.savedCard.fallbackUrl || window.historyListingUrl;
        }, fetchSavedCardState(guardId) {
            const data = {
                process: 'revolut_saved_card_state',
                order_id: this.savedCard.orderId,
                usid: this.getUsid()
            };
            this.sendSavedCardRequest(data, guardId, () => {
                this.scheduleSavedCardStateCheck();
            });
        }, cancelSavedCardCharge() {
            clearTimeout(this.savedCard.stateTimeout);
            if (REVOLUT_SAVED_CARD_STATUS.IDLE === this.savedCard.status) {
                return;
            }
            this.savedCard.guardId++;
            if (this.savedCard.chargeXhr) {
                this.savedCard.chargeXhr.abort();
                this.savedCard.chargeXhr = null;
            }
            this.savedCard.status = REVOLUT_SAVED_CARD_STATUS.IDLE;
            this.closeSavedCardPopins();
        },
    },
    destroyed() {
        clearTimeout(this.card.refreshTimeout);
        this.cancelSavedCardCharge();
        window.destroyRevolutCardField();
    },
});;
Vue.component('payment-methods', {
    name: 'paymentMethods',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.resettable, Mixins.usid],
    props: ['productPrice', 'vatAmount', 'ewalletAmount', 'realEwalletAmount', 'isUsingEwallet', 'isUsingEwalletOnly', 'paymentMethods', 'currency', 'currencies', 'isEuroCurrency', 'paymentMethodsNames', 'revolutUserCards', 'paymentMethodGroups'],
    data() {
        return {
            subtotal: null,
            fakeWithFees: false,
            currentMethodType: window.isMobile ? null : this.firstPositionMethodType,
            isUAG: window.isUAG,
            isIOS: window.isIOS,
            isMounted: false,
            firstPositionMethodType: null,
            userPaypalAgreements: window.userPaypalAgreements,
            userPaypalAgreementId: null !== window.userPaypalAgreementId ? window.userPaypalAgreementId : null,
            showSwitchPaypalAgreementLink: null !== this.userPaypalAgreementId,
            pagbrasil_installment_fee_rate: 0,
        }
    },
    watch: {
        currentPlatformId(newValue, oldValue) {
            if (newValue !== oldValue) {
                if (window.isAdyenEnabled) {
                    this.toggleAdyenRequiredAttribute(newValue);
                }
                this.onRenderPaymentMethod();
            }
        }, fakeWithFees() {
            window.updateTotalPrice();
        }, canDisplayPagBrasilCardTemplate(newValue) {
            if (!(window.pagBrasilConfig && window.pagBrasilConfig.installmentPlans)) {
                return;
            }
            if (newValue) {
                EventBus.$on('pagbrasil:installment_fee_changed', this.onPagBrasilInstallmentFeeChanged);
                this.$nextTick(() => {
                    if (!this.$refs.pagbrasilCard) {
                        return;
                    }
                    this.initPagBrasilCardForm();
                    this.$refs.pagbrasilCard.bootstrapMpi();
                });
            } else {
                EventBus.$off('pagbrasil:installment_fee_changed', this.onPagBrasilInstallmentFeeChanged);
            }
        }, currentMethodType(newValue, oldValue) {
            if (newValue === 'APPLE_PAY') {
                if (this.canDisplayHipayApplePayTemplate) {
                    this.$nextTick(() => {
                        if (typeof window.initHipayApplePayButton === 'function') {
                            window.initHipayApplePayButton();
                        }
                    });
                }
            }
            if (newValue !== oldValue && undefined !== oldValue) {
                window.updateTotalPrice();
                if (this.canDisplayHipayCreditCardTemplate) {
                    this.$nextTick(() => {
                        this.initHipayPaymentForm();
                    });
                }
                if (window.dataLayer) {
                    window.dataLayer.push({
                        'event': 'eeCheckoutAddPaymentMethod',
                        'ecommerce': {
                            'payment_type': this.currentMethodType,
                            'actionField': {
                                'step': 2,
                                'option': this.currentMethodType
                            },
                            'totalCurrencyValue': this.subTotal
                        }
                    });
                }
                if (null !== newValue && screen.width < 800) {
                    window.scrollTo({
                        top: this.$refs.paymentMethodsContainer.offsetTop + 10,
                        behavior: 'smooth'
                    });
                }
            }
        }, isUsingEwalletOnly(newValue) {
            if (newValue) {
                this.currentMethodType = 'EWALLET';
            } else {
                this.resetData('currentMethodType');
            }
        }
    },
    computed: {
        currentMethod() {
            return this.currentMethodType && this.currentMethodType in this.paymentMethods ? this.paymentMethods[this.currentMethodType] : null;
        }, currentGroupKey() {
            const groupKey = Object.keys(this.paymentMethodGroups).find((key) => {
                return this.paymentMethodGroups[key].includes(this.currentMethodType);
            });
            return groupKey || null;
        }, currentFees() {
            if (this.currentMethod) {
                let base = this.computeFees(this.currentMethod.payment_platform_method);
                if (window.pagBrasilConfig && window.pagBrasilConfig.installmentPlans && this.canDisplayPagBrasilCardTemplate && this.pagbrasil_installment_fee_rate > 0) {
                    let amount = this.productPrice;
                    if (this.isUsingEwallet) {
                        amount -= this.realEwalletAmount;
                    }
                    base = parseFloat(base) + parseFloat(((amount + this.vatAmount) * (this.pagbrasil_installment_fee_rate / 100)).toFixed(2));
                }
                return base;
            }
        }, currentPlatformId() {
            if (this.currentMethod) {
                return this.currentMethod.payment_platform_method.payment_platform_id;
            }
        }, currentPlatformMethodId() {
            if (this.currentMethod) {
                return this.currentMethod.payment_platform_method_id;
            }
        }, currentPlatformName() {
            if (this.currentMethod) {
                return this.currentMethod.payment_platform_method.payment_platform.name
            }
        }, canDisplayHipayCreditCardTemplate() {
            return 'Hipay' === this.currentPlatformName && 'CARD' === this.currentMethodType && !this.shouldHideCreditCard;
        }, canDisplayHipayApplePayTemplate() {
            return 'Hipay' === this.currentPlatformName && 'APPLE_PAY' === this.currentMethodType;
        }, canDisplayAdyenTemplate() {
            return 'Adyen' === this.currentPlatformName;
        }, canDisplayPayByLinkTemplate() {
            return 'Adyen' === this.currentPlatformName && 'PAY_BY_LINK' === this.currentMethodType;
        }, canDisplayPagBrasilPixTemplate() {
            return 'PagBrasil' === this.currentPlatformName && 'PIX' === this.currentMethodType;
        }, canDisplayPagBrasilCardTemplate() {
            return 'PagBrasil' === this.currentPlatformName && 'CARD' === this.currentMethodType;
        }, canDisplayCaixaCreditCardTemplate() {
            return 'CARD' === this.currentMethodType && 'Caixa' === this.currentPlatformName && !this.shouldHideCreditCard;
        }, canDisplayEwalletTemplate() {
            return 'EWALLET' === this.currentMethodType && 'Ewallet' === this.currentPlatformName;
        }, canDisplayApplePayTemplate() {
            return ['Adyen', 'Hipay'].includes(this.currentPlatformName) && 'APPLE_PAY' === this.currentMethodType;
        }, canDisplayRevolutTemplate() {
            return 'Revolut' === this.currentPlatformName && 'REVOLUT_PAY' === this.currentMethodType;
        }, canDisplayRevolutCreditCardTemplate() {
            return 'Revolut' === this.currentPlatformName && 'CARD' === this.currentMethodType && !this.shouldHideCreditCard;
        }, hasOwnSubmitFlow() {
            return this.canDisplayAdyenTemplate || this.canDisplayRevolutCreditCardTemplate;
        }, canDisplayDefaultTemplate() {
            return this.currentMethodType && !this.canDisplayAdyenTemplate && !this.canDisplayHipayCreditCardTemplate && !this.canDisplayEwalletTemplate && !this.canDisplayCaixaCreditCardTemplate && !this.canDisplayApplePayTemplate && !this.canDisplayPaypal && !this.canDisplayRevolutTemplate && !this.canDisplayRevolutCreditCardTemplate && !this.canDisplayPagBrasilPixTemplate && !this.canDisplayPagBrasilCardTemplate;
        }, canDisplayIdealSelector() {
            return 'IDEAL' === this.currentMethodType;
        }, canDisplayMbWaySelector() {
            return 'MB_WAY' === this.currentMethodType;
        }, canDisplayFakePayment() {
            return 'FAKE' === this.currentMethodType;
        }, canDisplayGooglePay() {
            return !window.isUAG;
        }, canDisplayPaypal() {
            return 'PAYPAL' === this.currentMethodType;
        }, isUsingEwalletAsInt() {
            return +this.isUsingEwallet;
        }, subTotal() {
            return ((this.productPrice + this.vatAmount + this.currentFees) - (this.isUsingEwallet ? this.realEwalletAmount : 0)).toFixed(2);
        }, renderPrice() {
            return Vue.filter('currency_format')(this.subTotal);
        }, renderFees() {
            return Vue.filter('currency_format')(parseFloat(this.currentFees).toFixed(2));
        }, renderPaymentMethods() {
            let paymentMethods = Object.assign({}, this.paymentMethods);
            if (this.shouldHideCreditCard) {
                if ('CARD' in paymentMethods) {
                    delete paymentMethods['CARD'];
                }
                if (Object.keys(paymentMethods).length > 0) {
                    this.currentMethodType = Object.values(paymentMethods)[0].payment_platform_method.type;
                }
            }
            if ('APPLE_PAY' in paymentMethods && (this.shouldHideApplePay || ('Hipay' === paymentMethods['APPLE_PAY'].payment_platform_method.payment_platform.name && this.shouldHideApplePayForHipay))) {
                delete paymentMethods['APPLE_PAY'];
            }
            if (!this.canDisplayGooglePay && 'GOOGLE_PAY' in paymentMethods) {
                delete paymentMethods['GOOGLE_PAY'];
            }
            if ((window.isUAG || this.canDisplayGooglePay) && 'PAY_BY_LINK' in paymentMethods) {
                delete paymentMethods['PAY_BY_LINK'];
            }
            for (let methodType in paymentMethods) {
                paymentMethods[methodType].name = this.paymentMethodsNames[paymentMethods[methodType].payment_platform_method.type];
                const feeValue = this.computeFees(paymentMethods[methodType].payment_platform_method);
                paymentMethods[methodType].fees = feeValue > 0 ? Vue.filter('currency_format')(feeValue.toFixed(2)) : null;
            }
            return paymentMethods;
        }, shouldHideCreditCard() {
            return 'CARD' === this.currentMethodType && parseFloat(this.subTotal) < 1;
        }, canFoldMethods() {
            return null !== this.currentMethodType && 'EWALLET' !== this.currentMethodType;
        }, canDisplayMethods() {
            return !window.isMobile || !this.isUsingEwalletOnly;
        }, canDisplaySwitchPaypalAgreementLink() {
            return this.canDisplayPaypal && this.showSwitchPaypalAgreementLink && this.userPaypalAgreements.length > 0;
        }, canDisplayPaypalAgreements() {
            return !this.showSwitchPaypalAgreementLink;
        }, shouldHideApplePay() {
            return window.isMobile && !window.isIOS;
        }, shouldHideApplePayForHipay() {
            if (window.isIOS) {
                return !(this.isSafariBrowser || this.isChromeBrowser);
            }
            return false;
        }, isSafariBrowser() {
            return navigator.vendor && navigator.vendor.includes('Apple') && navigator.userAgent && !navigator.userAgent.includes('CriOS') && !navigator.userAgent.includes('FxiOS');
        }, isChromeBrowser() {
            if (navigator.userAgent.includes('CriOS')) {
                return true;
            }
            return /Chrome/.test(navigator.userAgent) && /Google Inc/.test(navigator.vendor) && !navigator.userAgent.includes('Edg');
        }, hasServiceFees() {
            return ['TWINT', 'KLARNA', 'KLARNA_PAYNOW', 'KLARNA_ACCOUNT'].includes(this.currentMethodType)
        }
    },
    methods: {
        computeFees(paymentMethod) {
            let feeValue = 0.0;
            if (paymentMethod.fee_type === 'percent') {
                let amount = this.productPrice;
                if (this.isUsingEwallet) {
                    amount -= this.realEwalletAmount;
                }
                feeValue = computePercentOfAmount(amount + this.vatAmount, parseFloat(paymentMethod.fee_value), 5);
            } else {
                if (parseInt(this.currencies[this.currency].native) !== 0) {
                    feeValue = parseFloat(paymentMethod.fee_value * this.currencies[this.currency].tx).toFixed(2);
                }
            }
            if (this.fakeWithFees && paymentMethod.type === 'FAKE') {
                let amount = this.productPrice;
                if (this.isUsingEwallet) {
                    amount -= this.realEwalletAmount;
                }
                feeValue = parseFloat(feeValue) + parseFloat(((amount + this.vatAmount) * (2 / 100)).toFixed(2));
            }
            return parseFloat(feeValue);
        }, getPaymentMethod(methodType) {
            if (!this.isMounted || !(methodType in this.renderPaymentMethods)) {
                return null;
            }
            return this.paymentMethods[methodType];
        }, isGroupSelected(groupKey) {
            return groupKey === this.currentGroupKey;
        }, selectGroup(groupKey) {
            if (this.isGroupSelected(groupKey)) {
                return;
            }
            this.currentMethodType = this.paymentMethodGroups[groupKey][0];
        }, onUpdateTotalPrice({
            totalPrice
        }) {
            if (this.canDisplayRevolutTemplate) {
                window.mountRevolutDropin();
            }
            if (this.$refs.revolutCard) {
                this.$refs.revolutCard.refresh(this.canDisplayRevolutCreditCardTemplate, totalPrice);
            }
        }, onPagBrasilInstallmentFeeChanged(feeRate) {
            this.pagbrasil_installment_fee_rate = feeRate;
            window.updateTotalPrice();
        }, initPagBrasilCardForm() {
            this.pagbrasil_installment_fee_rate = 0;
            $('#pagbrasil_payment_form').card({
                container: '#pagbrasil_card_preview',
                formSelectors: {
                    numberInput: 'input#pagbrasil_cardnumber',
                    expiryInput: 'input#pagbrasil_expiration',
                    cvcInput: 'input#pagbrasil_cvv',
                    nameInput: 'input#pagbrasil_holder'
                },
                placeholders: {
                    number: '•••• •••• •••• ••••',
                    expiry: 'MM/AA',
                    cvc: 'CVV'
                }
            });
        }, initHipayPaymentForm() {
            $('#hipay_payment_form').card({
                container: '#card',
                width: $('#card').data('cardwidth') ? $('#card').data('cardwidth') : null,
                formSelectors: {
                    numberInput: 'input#hipay_cardnumber',
                    expiryInput: 'input#hipay_expirydate',
                    cvcInput: 'input#hipay_cvv',
                    nameInput: 'input#hipay_cardholder'
                },
                placeholders: {
                    number: '•••• •••• •••• ••••',
                    expiry: 'MM/YY',
                    cvc: '•••'
                }
            });
        }, toggleAdyenRequiredAttribute(platformId) {
            if ('BLIK' in window.jsonPaymentMethods) {
                $('.adyen-checkout__blik .adyen-checkout__input').attr('required', 12 == platformId);
            }
            $('.adyen-checkout__card__holderName__input').attr('required', 12 == platformId);
        }, submitPaymentForm() {
            if (window.isAdyenEnabled) {
                this.toggleAdyenRequiredAttribute(this.currentPlatformId);
            }
            if ('methods' in this.$refs) {
                let components = this.$refs['methods'];
                if ('Array' !== typeof components) {
                    components = [components];
                }
                for (const component of components) {
                    if ('isFormValid' in component && 'function' === typeof component.isFormValid && !component.isFormValid(this.currentMethodType)) {
                        return;
                    }
                }
            }
            Vue.nextTick(() => {
                $(this.$root.$refs.paymentForm).submit();
            });
        }, onRenderPaymentMethod() {
            if (this.canDisplayCaixaCreditCardTemplate) {
                this.$nextTick(() => {
                    let caixaInitilization = null,
                        $payClickArea = null;
                    caixaInitilization = setInterval(function() {
                        $payClickArea = $('#epgjs-cashier-quickpay-row');
                        if ($payClickArea.length > 0) {
                            clearInterval(caixaInitilization);
                            const $payButton = $('#epgjs-cashier-quickpay-row-heading');
                            if ($payClickArea.data('init')) {
                                return;
                            }

                            function initLoader() {
                                let $loaderContainer = $caixaContainer.find('.loader-container');
                                if ($loaderContainer.length === 0) {
                                    $loaderContainer = $('<div />').addClass('loader-container');
                                    $loaderContainer.append($('<div class="centered"><div class="lds-ellipsis"><div></div><div></div><div></div><div></div></div></div>'));
                                    $caixaContainer.prepend($loaderContainer);
                                } else {
                                    $loaderContainer.show();
                                }
                            }

                            function selectPaymentMethod() {
                                $('#epgjs-cashier-paysol-dropdown').val('CreditCards');
                                const changeEvent = document.createEvent('HTMLEvents');
                                changeEvent.initEvent('change', false, true);
                                document.getElementById('epgjs-cashier-paysol-dropdown').dispatchEvent(changeEvent);
                                $payButton.hide();
                                $('#epgjs-cashier-paysol-form-panel').hide();
                                $('#epgjs-cashier-quickpay-form').submit(function() {
                                    if (!EPGJS.getValidPan()) {
                                        return;
                                    }
                                    initLoader();
                                });
                            }
                            $payClickArea.trigger('click');
                            selectPaymentMethod($payClickArea);
                            $payClickArea.data('init', true);
                            $payClickArea.click(function(e) {
                                if (!$(e.target).parent().hasClass('quickpay-button')) {
                                    return true;
                                }
                                selectPaymentMethod($payClickArea);
                            });
                            const $caixaContainer = $('#epgjs-cashier-div');
                            $caixaContainer.find('.card-list-row').click(function() {
                                $caixaContainer.addClass('saved-card');
                                $payButton.show();
                                $.initialize('#epgjs-cashier-pay-form', function() {
                                    $('#epgjs-cashier-pay-form').submit(function() {
                                        initLoader();
                                    });
                                });
                            });
                            $caixaContainer.find('.quickpay-button').click(function() {
                                $caixaContainer.removeClass('saved-card')
                            });
                        }
                    }, 1);
                });
            }
        }, unselect() {
            this.currentMethodType = null;
            window.scrollTo({
                top: this.$refs.paymentMethodsContainer.offsetTop + 10,
                behavior: 'smooth'
            });
        }, getUserPaypalAgreementEmail() {
            if (this.userPaypalAgreementId === null) {
                return '';
            }
            const agreement = this.userPaypalAgreements.find(a => a.agreement_id == this.userPaypalAgreementId);
            if (!agreement) {
                return '';
            }
            return agreement.paypal_email;
        }, showPaypalAgreements() {
            this.showSwitchPaypalAgreementLink = false;
        }, hidePaypalAgreements() {
            this.showSwitchPaypalAgreementLink = true;
        }, useExistingAgreement() {
            this.userPaypalAgreementId = this.userPaypalAgreements[0].agreement_id;
        }, deleteAgreement(agreementId) {
            if (!confirm(window.paymentLangs._PAYMENT_PAYPAL_CONFIRM_AGREEMENT_DELETION_)) {
                return false;
            }
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: {
                    process: 'deletePaypalAgreement',
                    agreement_id: agreementId,
                    usid: this.getUsid()
                },
                dataType: 'json'
            }).done((data) => {
                if (data.success) {
                    const index = this.userPaypalAgreements.findIndex(a => a.agreement_id == agreementId);
                    if (index !== -1) {
                        this.userPaypalAgreements.splice(index, 1);
                    }
                    if (agreementId === this.userPaypalAgreementId) {
                        if (this.userPaypalAgreements.length > 0) {
                            this.useExistingAgreement();
                        } else {
                            this.userPaypalAgreementId = null;
                        }
                    }
                }
            });
            return false;
        }
    },
    mounted() {
        EventBus.$on('updateTotalPrice', this.onUpdateTotalPrice);
        if (this.canDisplayHipayCreditCardTemplate) {
            this.initHipayPaymentForm();
        }
        let paymentMethods = this.renderPaymentMethods;
        const keys = Object.keys(paymentMethods);
        if (keys.length > 0) {
            this.firstPositionMethodType = paymentMethods[keys[0]].payment_platform_method.type;
            if (window.isMobile) {
                this.currentMethodType = null;
            } else if (window.isDevMode) {
                this.currentMethodType = 'FAKE';
            } else {
                this.currentMethodType = paymentMethods[keys[0]].payment_platform_method.type;
            }
        }
        this.isMounted = true;
    },
    beforeDestroy() {
        EventBus.$off('updateTotalPrice', this.onUpdateTotalPrice);
        if (window.pagBrasilConfig && window.pagBrasilConfig.installmentPlans) {
            EventBus.$off('pagbrasil:installment_fee_changed', this.onPagBrasilInstallmentFeeChanged);
        }
    }
});;
let ig_p = 0,
    ig_f = 0,
    ig_c = 0;
defer(function() {
    loadFnet();
    let element = new Image();
    const $igMainContainer = $('#ig-main-container');
    Object.defineProperty(element, 'id', {get: function() {
            ig_c = 1;
        }
    });
    setTimeout(function() {
        console.dir(element);
    }, 1);
    $igMainContainer.on('change', '#ig-vat-country-select', updateTotalPrice);
    $igMainContainer.on('keypress', '.payment-promocode input', function(e) {
        if (e.which == 13) {
            $('.payment-promocode a').trigger('click');
            e.stopPropagation();
            return false;
        }
        return true;
    });
    $igMainContainer.on('input', '.payment-promocode input', function() {
        $('.payment-promocode a').toggleClass('button-disabled', '' === $(this).val().trim());
    });
    $igMainContainer.on('click', '.payment-promocode a', function() {
        let url = new URL(window.location.href),
            promoCode = $('.payment-promocode input').val();
        if ('' === promoCode.trim()) {
            return false;
        }
        url.searchParams.set('promocode', promoCode);
        window.location = url.href;
        return false;
    });
    $igMainContainer.on('click', '.address-form .icon-edit', function() {
        $('.address-form').removeClass('registered');
    });
    $igMainContainer.on('click', '.games.long', function() {
        $('.games').addClass('deploy');
    });
    $igMainContainer.on('submit', '#buy-card-form', function() {
        if (window.payment_app.$refs.paymentMethods.hasOwnSubmitFlow) {
            return false;
        }
        return validateSubmit();
    });
    $igMainContainer.on('paste', '#hipay_cardnumber', function() {
        ig_p = 1;
    });
    $igMainContainer.on('change', '#hipay_payment_form input', function() {
        if ($(this).val().trim() == '' && $(this).prop('disabled') == false && !$(this).data('ignore')) {
            $(this).addClass('error');
        } else {
            $(this).removeClass('error');
        }
    });
    $igMainContainer.on('click', ".hipay_submit", function() {
        let $button = $(this);
        $button.prop('disabled', true);
        $('#hipay_errors').hide();
        if ($('#hipay_payment_form input[name=use_user_card]').val() == 1) {
            if ($('input[name="user_card"]:checked').length === 0) {
                $button.prop('disabled', false);
                alert(window.missingCreditCard);
                return false;
            }
            if ($('input[name="pan_revalidation"]').length != 0 && $('input[name="pan_revalidation"]').val().length == 0) {
                $('input[name="pan_revalidation"]').addClass('error');
                $button.prop('disabled', false);
                alert(window.enter_pan_text);
                return false;
            }
            $('#buy-card-form').submit();
            return false;
        }
        $('#hipay_payment_form input').change();
        if ($('#hipay_payment_form input.error').length > 0) {
            let $field;
            if ($('#hipay_cardnumber').val() == '') {
                $field = $('#hipay_cardnumber');
            } else if ($('#hipay_cardholder').val() == '') {
                $field = $('#hipay_cardholder');
            } else if ($('#hipay_expirydate').val() == '') {
                $field = $('#hipay_expirydate');
            } else if ($('#hipay_cvv').val() == '') {
                $field = $('#hipay_cvv');
            }
            $field.addClass('error').pulse({
                times: 3,
                duration: 200
            });
            $button.prop('disabled', false);
            const $form = $('#hipay_payment_form');
            if ($form.offset().top < $(window).scrollTop()) {
                $([document.documentElement, document.body]).animate({
                    scrollTop: $form.offset().top - 200
                }, 500);
            }
            return false;
        }
        if ($('#hipay_cvv').val() == '' && $('#hipay-payment-product').val() != 'bcmc') {
            $('#hipay_cvv').prop('disabled', false).addClass('error').pulse({
                times: 3,
                duration: 200
            });
            $button.prop('disabled', false);
            const $form = $('#hipay_payment_form');
            if ($form.offset().top < $(window).scrollTop()) {
                $([document.documentElement, document.body]).animate({
                    scrollTop: $form.offset().top - 200
                }, 500);
            }
            return false;
        }
        if (!window.ig_hipay || typeof window.ig_hipay.tokenize !== 'function') {
            $('#hipay_errors').text(window.hipayNotLoadedText).show();
            $button.prop('disabled', false);
            return false;
        }
        let expiry_date = $('#hipay_expirydate').val().split('/');
        let params = {
            cardNumber: $('#hipay_cardnumber').val().replace(/\s/g, ''),
            cvc: $('#hipay_cvv').val(),
            expiryMonth: expiry_date[0].trim(),
            expiryYear: (expiry_date.length > 1 ? expiry_date[1].trim().replace(/\d?\d?(\d\d)/, '$1') : ''),
            cardHolder: removeAccents($('#hipay_cardholder').val().replace(/-/g, ' ')),
            multiUse: $('#enable_1click').is(':checked') ? 1 : 0
        };
        window.ig_hipay.tokenize(params).then(function(result) {
            if ($('#hipay_cb_token').length == 0) {
                $('#buy-card-form').append('<input type="hidden" name="cb_token" id="hipay_cb_token" />');
                $('#buy-card-form').append('<input type="hidden" name="cb_id" id="hipay_cb_id" />');
            }
            $('#hipay_cb_token').val(result.token);
            $('#hipay_cb_id').val(result.card_id);
            if ($('#hipay_ioBB').length == 0) {
                $('#buy-card-form').append('<input type="hidden" name="ioBB" id="hipay_ioBB" />');
            }
            $('#hipay_ioBB').val(window.ig_hipay.getDeviceFingerprint());
            if ($('#hipay_BI').length == 0) {
                $('#buy-card-form').append('<input type="hidden" name="bi" id="hipay_BI" />');
            }
            $('#hipay_BI').val(JSON.stringify(result.browser_info));
            $button.prop('disabled', false);
            $('#buy-card-form').submit();
        }).catch(function(error) {
            let $errorInput;
            if (error.match(/ERROR_CARD_NUMBER/) !== null) {
                $errorInput = $('#hipay_cardnumber');
            } else if (error.match(/ERROR_CARD_HOLDER/) !== null) {
                $errorInput = $('#hipay_cardholder');
            } else if (error.match(/ERROR_EXPIRY/) !== null) {
                $errorInput = $('#hipay_expirydate')
            } else if (error.match(/ERROR_CARD_CVC/) !== null) {
                $errorInput = $('#hipay_cvv')
            } else {
                $errorInput = $('#hipay_errors');
                $errorInput.text("An error occurred with the request.").show();
            }
            if ($errorInput.offset().top < $(window).scrollTop()) {
                $([document.documentElement, document.body]).animate({
                    scrollTop: $errorInput.offset().top - 100
                }, 500);
            }
            $errorInput.addClass('error').pulse({
                times: 3,
                duration: 200
            });
            $button.prop('disabled', false);
        });
        return false;
    });
    $igMainContainer.on('change', '#hipay_payment_form input[type="radio"]', function() {
        $('.revalidation-message').hide();
        let $userCards = $('.user-card');
        $userCards.find('input[name="pan_revalidation"]').remove();
        $userCards.removeClass('is-active');
        let $currentUserCard = $(this).closest('label.user-card');
        $('<input class="blank" type="text" name="pan_revalidation" id="revalidate-card-pan" autocomplete="no-autocomplete" placeholder="••••" maxlength="4" />').appendTo($currentUserCard.find('.partial-pan'));
        $currentUserCard.addClass('is-active');
        $currentUserCard.find('.revalidation-message').slideDown('fast');
    });
    $(document).on('keyup', 'input[name="pan_revalidation"]', function() {
        if ($('input[name="pan_revalidation"]').val().length == 4) {
            $('input[name="pan_revalidation"]').addClass('validated');
            $('.revalidation-message').hide();
        } else if ($('input[name="pan_revalidation"]').val().length == 0) {
            $(this).closest('div.validation').find('.revalidation-message').show();
        }
    });
    $igMainContainer.on('click', '#hipay_use_other_card', function() {
        $('.hipay_usercards_form').remove();
        $('.hipay_cc_form').show();
        return false;
    });
    $igMainContainer.on('click', '.hipay_usercards_form .user-card-delete', function() {
        if (!confirm('Are you sure you want to delete this card ?')) {
            return false;
        }
        let $user_card_row = $(this).closest('.user-card'),
            user_card = $user_card_row.find('input[type=radio]').val();
        $.ajax({
            type: 'POST',
            url: $(this).attr('href'),
            data: {
                process: 'deleteCard',
                user_card: user_card,
                type: 'hipay',
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json'
        }).done(function(data) {
            if (data.success) {
                $user_card_row.fadeOut();
            }
        });
        return false;
    });
    $(window).on('blur', function() {
        ig_f = 1;
    });
    window.payment_app = new Vue({
        name: 'Payment',
        delimiters: ['%%', '%%'],
        el: '#payment-app',
        data() {
            return {
                productPrice: window.product_price,
                vatRate: window.selected_vat,
                vatAmount: null,
                ewalletAmount: window.ewallet,
                realEwalletAmount: this.ewalletAmount,
                isUsingEwallet: false,
                isUsingEwalletOnly: false,
                paymentMethods: window.jsonPaymentMethods,
                currency: window.currency,
                currencies: window.currencies,
                isEuroCurrency: window.isEuroCurrency,
                paymentMethodsNames: window.paymentMethodsNames,
                revolutUserCards: window.revolutUserCards ? ? [],
                paymentMethodGroups: window.paymentMethodGroups,
                productPriceSubjectToVat: window.productPriceSubjectToVat,
                isMounted: false,
                isCartValid: window.isCartValid,
                isPaymentValid: true,
                isBillingAddressComplete: true,
                isApplePayAvailable: true
            }
        },
        watch: {
            isUsingEwallet(newValue, oldValue) {
                if (newValue !== oldValue) {
                    window.updateTotalPrice();
                }
            }, vatRate(newValue, oldValue) {
                if (parseFloat(newValue) !== parseFloat(oldValue)) {
                    this.$nextTick(() => {
                        this.computeVatAmount();
                        window.updateTotalPrice();
                    });
                }
            }
        },
        methods: {
            computeVatAmount() {
                this.vatAmount = parseFloat(this.productPriceSubjectToVat) > 0 && parseFloat(this.vatRate) > 0 ? computePercentOfAmount(parseFloat(this.productPriceSubjectToVat), parseFloat(this.vatRate), 3) : 0;
            }, pay() {
                if (!this.canProcessPayment) {
                    return false;
                }
                if (!this.$refs.paymentMethods.canDisplayAdyenTemplate) {
                    alert('Unexpected error, please contact the support');
                    return false;
                }
                window[this.$refs.paymentMethods.currentMethodType + 'Dropin'].submit();
            }, summaryPanelDisplay() {
                let $panel = $('.panel');
                $panel.toggleClass('show');
            }, canDisplayPaymentMethods(paymentMethodType, paymentPlatofrmId) {
                return this.$refs.paymentMethods.currentMethodType === paymentMethodType && this.paymentMethods[paymentMethodType].payment_platform_method.payment_platform_id === paymentPlatofrmId;
            }
        },
        computed: {
            isAppMounted() {
                return this.isMounted && 'paymentMethods' in this.$refs;
            }, canProcessPayment() {
                return this.isCartValid && this.isPaymentValid;
            }
        },
        created() {
            const keys = Object.keys(this.paymentMethods);
            if (keys.length > 0) {
                this.firstPositionMethodType = this.paymentMethods[keys[0]].payment_platform_method.type;
            }
            EventBus.$on('payment_is_valid_set', (value) => {
                this.isPaymentValid = !!value;
            });
            EventBus.$on('apple_pay_available_set', (value) => {
                this.isApplePayAvailable = !!value;
            });
            this.computeVatAmount();
        },
        mounted() {
            this.isMounted = true;
            this.isBillingAddressComplete = !isBillingAddressIncomplete();
            updateTotalPrice();
        }
    });
    $(document).on('input change', '.address-form.raw input, .address-form.raw select', function() {
        window.payment_app.isBillingAddressComplete = !isBillingAddressIncomplete();
    });
    $('.billing-address-container .address-form.raw select').change(function() {
        const $this = $(this),
            $vatRate = $('#ig-vat'),
            paymentApp = window.payment_app;
        if ($this.val() in window.jsonVatRates) {
            paymentApp.vatRate = window.jsonVatRates[$this.val()]['rate'];
            $vatRate.find('.ig-vat-percentage span').text(parseFloat(window.jsonVatRates[$this.val()]['rate']));
        } else {
            paymentApp.vatRate = 0;
            $vatRate.find('.ig-vat-percentage span').text('0');
        }
    });
    $('#payment_country_code').trigger('change');
});

function computePercentOfAmount(amount, percent, percentScale) {
    const amountCents = Math.round(amount * 100);
    const factor = Math.trunc(Math.round(percent * 1e6) / Math.pow(10, 8 - percentScale));
    let product = amountCents * factor;
    if (percentScale > 3) {
        product = Math.trunc(product / Math.pow(10, percentScale - 3));
    } else {
        product *= Math.pow(10, 3 - percentScale);
    }
    return Math.sign(product) * Math.floor((Math.abs(product) + 500) / 1000) / 100;
}

function updateTotalPrice() {
    if (window.isPaymentUnavailable) {
        return;
    }
    Vue.nextTick(() => {
        let paymentApp = window.payment_app;
        let isUsingEwallet = paymentApp.isUsingEwallet;
        let vatAmount = paymentApp.vatAmount;
        let feePrice = paymentApp.$refs.paymentMethods.currentFees ? paymentApp.$refs.paymentMethods.currentFees : 0;
        let totalPrice = (paymentApp.productPrice + vatAmount + feePrice).toFixed(2).replace(/\.00/g, '');
        let ewalletAmount = paymentApp.ewalletAmount;
        let ewalletMaxAmount = totalPrice - paymentApp.currencies[paymentApp.currency].tx;
        if (ewalletAmount >= totalPrice) {
            ewalletMaxAmount = totalPrice;
        } else if (ewalletAmount < ewalletMaxAmount) {
            ewalletMaxAmount = ewalletAmount;
        }
        paymentApp.realEwalletAmount = ewalletMaxAmount;
        $('#ewallet_reduc_price').html('-' + Vue.filter('currency_format')(ewalletMaxAmount >= totalPrice ? totalPrice : ewalletMaxAmount.toFixed(2)));
        const $vatPrice = $('#ig-vat .ig-vat-value span');
        $vatPrice.html(Vue.filter('currency_format')(vatAmount.toFixed(2)).replace(/\.00/g, ''));
        const $paymentFees = $('.payment-fees');
        if (feePrice > 0) {
            $paymentFees.removeClass('hidden');
        } else if (!$paymentFees.hasClass('hidden')) {
            $paymentFees.addClass('hidden');
        }
        const $subtotal = $('.subtotal');
        let subTotalPrice = totalPrice;
        if (isUsingEwallet) {
            let reduction = (ewalletMaxAmount > totalPrice ? totalPrice : ewalletMaxAmount);
            subTotalPrice = (Math.round((totalPrice - reduction) * 100) / 100).toFixed(2);
            $subtotal.html(Vue.filter('currency_format')(subTotalPrice)).addClass('is-free').data('total-price', subTotalPrice);
            paymentApp.isUsingEwalletOnly = ewalletAmount >= totalPrice;
        } else {
            paymentApp.isUsingEwalletOnly = false;
            $subtotal.html(Vue.filter('currency_format')(totalPrice)).removeClass('is-free').data('total-price', totalPrice);
        }
        EventBus.$emit('updateTotalPrice', {
            totalPrice: subTotalPrice,
            currency: paymentApp.currency
        });
        if (window.approx_currency_tx) {
            $subtotal.append($('<small>').html('(~ ' + window.approx_currency_format.replace('%s', (totalPrice * window.approx_currency_tx).toFixed(2)) + ')'));
        }
    });
}

function submitPF(isSubmittingForm = true, isLoaderDisplayed = true) {
    if (window.bxgraph && window.bxgraph.IDs && window.bxgraph.info) {
        let ddata = {
            d: window.bxgraph.IDs.deviceID,
            t: (window.bxgraph.info.tor || window.bxgraph.info.proxy ? 1 : 0),
            x: (window.bxgraph.info.isSpoofed ? 1 : 0),
            z: (window.bxgraph.info.inTwoTimezones ? 1 : 0),
            p: (window.bxgraph.info.PM ? 1 : 0)
        };
        $('#buy-card-form').append($('<input type="hidden" name="ddata" />').val(JSON.stringify(ddata)));
    }
    if (ig_p) {
        $('#buy-card-form').append($('<input type="hidden" name="p" />').val(1));
    }
    if (ig_f) {
        $('#buy-card-form').append($('<input type="hidden" name="f" />').val(1));
    }
    if (ig_c) {
        $('#buy-card-form').append($('<input type="hidden" name="c" />').val(1));
    }
    if (isLoaderDisplayed) {
        $.fancybox.open({
            src: '#redirectSpinner',
            baseClass: 'fancybox-fullpage',
            modal: true,
            buttons: []
        });
    }
    let doSubmitFunc = function(containerId) {
        if (containerId && containerId.indexOf("GTM-") !== 0)
            return;
        if (isSubmittingForm) {
            if (window.isUAG && ['PaySafeCard', 'Paypal'].includes(window.payment_app.$refs.paymentMethods.currentPlatformName)) {
                let hasLeftWebsite = false;
                const callback = () => {
                    if (document.visibilityState == 'visible') {
                        if (hasLeftWebsite) {
                            $.fancybox.close({
                                src: '#redirectSpinner',
                                baseClass: 'fancybox-fullpage',
                                modal: true,
                                buttons: []
                            });
                            document.removeEventListener('visibilitychange', callback);
                        }
                    } else {
                        hasLeftWebsite = true;
                    }
                };
                document.addEventListener('visibilitychange', callback);
            }
            $('#buy-card-form').get(0).submit();
        }
    };
    setTimeout(doSubmitFunc, 10);
    return false;
}

function removeAccents(s) {
    let accents = 'ÀÁÂÃÄÅàáâãäåÒÓÔÕÕÖØòóôõöøÈÉÊËèéêëðÇçÐÌÍÎÏìíîïÙÚÛÜùúûüÑñŠšŸÿýŽž'.split('');
    let accentsOut = "AAAAAAaaaaaaOOOOOOOooooooEEEEeeeeeCcDIIIIiiiiUUUUuuuuNnSsYyyZz".split('');
    let map = {};
    accents.forEach(function(el, idx) {
        map[el] = accentsOut[idx]
    });
    return s.split('').map(c => map[c] || c).join('');
}

function loadFnet() {
    let script = document.createElement('script');
    script.src = "https://c.paypal.com/da/r/fb.js";
    document.body.appendChild(script);
}

function isBillingAddressIncomplete() {
    const $billingAddressRaw = $('.address-form.raw');
    return $billingAddressRaw.length > 0 && (!$billingAddressRaw.find('select[name="country_code"]').val() || !$billingAddressRaw.find('input[name="fullname"]').val() || !$billingAddressRaw.find('input[name="address"]').val());
}

function validateSubmit(isSubmittingForm = true, isLoaderDisplayed = true) {
    if (!window.user.isAuthenticated) {
        return false;
    }
    if (!window.payment_app.canProcessPayment) {
        return false;
    }
    let plat_id = window.payment_app.$refs.paymentMethods.currentPlatformId;
    if (!plat_id || plat_id == '') {
        alert(window.paymentLangs._PAYMENT_NO_METHOD_SELECTED_);
        return false;
    }
    let $firstRegistration = $('#billing_addresses_app #isFirstRegistration');
    if ($firstRegistration.length > 0 && $firstRegistration.val() == "true") {
        if (!($('#billing_addresses_app input[name=country_code]').val() && $('#billing_addresses_app input[name=address]').val().trim() !== '' && $('#billing_addresses_app input[name=fullname]').val().trim() !== '')) {
            window.billing_addresses_app.setFieldEmptyError(function() {
                window.scrollTo({
                    top: document.querySelectorAll('.alert, .error')[0].offsetTop - 100,
                    behavior: 'smooth'
                });
            });
            alert(missingBillingAddress);
            return false;
        }
    }
    if (window.ajax_signup_url != null) {
        $.fancybox.open({
            href: window.ajax_signup_url,
            type: 'ajax'
        });
        return false;
    }
    if (plat_id == 7 && 'IDEAL' === window.payment_app.$refs.paymentMethods.currentMethod.payment_platform_method.type && '' === $('#payment-ideal-bank-selector select').val()) {
        const $container = $('#payment-ideal-bank-selector');
        window.scrollTo({
            top: $container.offset().top - 200,
            behavior: 'smooth'
        });
        $container.pulse({
            times: 3,
            duration: 200
        });
        return false;
    }
    let $billingAddressAlert = $('#billing-address-error');
    $billingAddressAlert.fadeOut('fast');
    if (isBillingAddressIncomplete()) {
        $billingAddressAlert.css('display', 'flex');
        window.scrollTo({
            top: document.querySelectorAll('.address-form.raw')[0].offsetTop - 100,
            behavior: 'smooth'
        });
        return false;
    }
    submitPF(isSubmittingForm, isLoaderDisplayed);
    return !isSubmittingForm;
};
var card = (function(modules) {
        var installedModules = {};

        function __webpack_require__(moduleId) {
            if (installedModules[moduleId])
                return installedModules[moduleId].exports;
            var module = installedModules[moduleId] = {
                exports: {},
                id: moduleId,
                loaded: false
            };
            modules[moduleId].call(module.exports, module, module.exports, __webpack_require__);
            module.loaded = true;
            return module.exports;
        }
        __webpack_require__.m = modules;
        __webpack_require__.c = installedModules;
        __webpack_require__.p = "";
        return __webpack_require__(0);
    })
    ([(function(module, exports, __webpack_require__) {
        var $, Card, slice = [].slice;
        Card = __webpack_require__(1);
        $ = __webpack_require__(12);
        $.card = {};
        $.card.fn = {};
        $.fn.card = function(opts) {
            return $.card.fn.construct.apply(this, opts);
        };
        $.fn.extend({
            card: function() {
                var args, option;
                option = arguments[0], args = 2 <= arguments.length ? slice.call(arguments, 1) : [];
                return this.each(function() {
                    var $this, data;
                    $this = $(this);
                    data = $this.data('card');
                    if (!data) {
                        $.each(option, (function(_this) {
                            return function(key, value) {
                                if (value instanceof jQuery) {
                                    return option[key] = value[0];
                                }
                            };
                        })(this));
                        option['form'] = this;
                        $this.data('card', (data = new Card(option)));
                    }
                    if (typeof option === 'string') {
                        return data[option].apply(data, args);
                    }
                });
            }
        });
    }), (function(module, exports, __webpack_require__) {
        (function(global) {
            var Card, QJ, extend, payment, bind = function(fn, me) {
                return function() {
                    return fn.apply(me, arguments);
                };
            };
            __webpack_require__(2);
            QJ = __webpack_require__(6);
            payment = __webpack_require__(7);
            extend = __webpack_require__(9);
            Card = (function() {
                var bindVal;
                Card.prototype.initializedDataAttr = "data-jp-card-initialized";
                Card.prototype.cardTemplate = '' + '<div class="jp-card-container">' + '<div class="jp-card">' + '<div class="jp-card-front">' + '<div class="jp-card-logo jp-card-elo">' + '<div class="e">e</div>' + '<div class="l">l</div>' + '<div class="o">o</div>' + '</div>' + '<div class="jp-card-logo jp-card-visa">Visa</div>' + '<div class="jp-card-logo jp-card-visaelectron">Visa<div class="elec">Electron</div></div>' + '<div class="jp-card-logo jp-card-mastercard">Mastercard</div>' + '<div class="jp-card-logo jp-card-maestro">Maestro</div>' + '<div class="jp-card-logo jp-card-amex"></div>' + '<div class="jp-card-logo jp-card-discover">discover</div>' + '<div class="jp-card-logo jp-card-dinersclub"></div>' + '<div class="jp-card-logo jp-card-dankort"><div class="dk"><div class="d"></div><div class="k"></div></div></div>' + '<div class="jp-card-logo jp-card-bcmc">Bancontact<div class="mc">Mister Cash</div><div class="x"></div></div>' + '<div class="jp-card-logo jp-card-jcb">' + '<div class="j">J</div>' + '<div class="c">C</div>' + '<div class="b">B</div>' + '</div>' + '<div class="jp-card-logo jp-card-bcmc">Bancontact<div class="mc">Mister Cash</div><div class="x"></div></div>' + '<div class="jp-card-lower">' + '<div class="jp-card-shiny"></div>' + '<div class="jp-card-cvc jp-card-display">{{cvc}}</div>' + '<div class="jp-card-number jp-card-display">{{number}}</div>' + '<div class="jp-card-name jp-card-display">{{name}}</div>' + '<div class="jp-card-expiry jp-card-display" data-before="{{monthYear}}" data-after="{{validDate}}">{{expiry}}</div>' + '</div>' + '</div>' + '<div class="jp-card-back">' + '<div class="jp-card-bar"></div>' + '<div class="jp-card-cvc jp-card-display">{{cvc}}</div>' + '<div class="jp-card-shiny"></div>' + '</div>' + '</div>' + '</div>';
                Card.prototype.template = function(tpl, data) {
                    return tpl.replace(/\{\{(.*?)\}\}/g, function(match, key, str) {
                        return data[key];
                    });
                };
                Card.prototype.cardTypes = ['jp-card-amex', 'jp-card-dankort', 'jp-card-dinersclub', 'jp-card-discover', 'jp-card-jcb', 'jp-card-laser', 'jp-card-maestro', 'jp-card-mastercard', 'jp-card-unionpay', 'jp-card-visa', 'jp-card-visaelectron', 'jp-card-elo', 'jp-card-bcmc'];
                Card.prototype.defaults = {
                    formatting: true,
                    formSelectors: {
                        numberInput: 'input[name="number"]',
                        expiryInput: 'input[name="expiry"]',
                        cvcInput: 'input[name="cvc"]',
                        nameInput: 'input[name="name"]'
                    },
                    cardSelectors: {
                        cardContainer: '.jp-card-container',
                        card: '.jp-card',
                        numberDisplay: '.jp-card-number',
                        expiryDisplay: '.jp-card-expiry',
                        cvcDisplay: '.jp-card-cvc',
                        nameDisplay: '.jp-card-name'
                    },
                    messages: {
                        validDate: 'valid\nthru',
                        monthYear: 'month/year'
                    },
                    placeholders: {
                        number: '&bull;&bull;&bull;&bull; &bull;&bull;&bull;&bull; &bull;&bull;&bull;&bull; &bull;&bull;&bull;&bull;',
                        cvc: '&bull;&bull;&bull;',
                        expiry: '&bull;&bull;/&bull;&bull;',
                        name: 'Full Name'
                    },
                    masks: {
                        cardNumber: false
                    },
                    classes: {
                        valid: 'jp-card-valid',
                        invalid: 'jp-card-invalid'
                    },
                    debug: false,
                    onCardTypeChange: null
                };

                function Card(opts) {
                    this.maskCardNumber = bind(this.maskCardNumber, this);
                    var toInitialize;
                    this.options = extend(true, this.defaults, opts);
                    if (!this.options.form) {
                        console.log("Please provide a form");
                        return;
                    }
                    this.$el = QJ(this.options.form);
                    if (!this.options.container) {
                        console.log("Please provide a container");
                        return;
                    }
                    this.$container = QJ(this.options.container);
                    toInitialize = QJ.isDOMElement(this.$container) ? this.$container : this.$container[0];
                    if (toInitialize.getAttribute(this.initializedDataAttr)) {
                        return;
                    }
                    toInitialize.setAttribute(this.initializedDataAttr, true);
                    this.render();
                    this.attachHandlers();
                    this.handleInitialPlaceholders();
                }
                Card.prototype.render = function() {
                    var $cardContainer, baseWidth, name, obj, ref, ref1, selector, ua;
                    QJ.append(this.$container, this.template(this.cardTemplate, extend({}, this.options.messages, this.options.placeholders)));
                    ref = this.options.cardSelectors;
                    for (name in ref) {
                        selector = ref[name];
                        this["$" + name] = QJ.find(this.$container, selector);
                    }
                    ref1 = this.options.formSelectors;
                    for (name in ref1) {
                        selector = ref1[name];
                        selector = this.options[name] ? this.options[name] : selector;
                        obj = QJ.find(this.$el, selector);
                        if (!obj.length && this.options.debug) {
                            console.error("Card can't find a " + name + " in your form.");
                        }
                        this["$" + name] = obj;
                    }
                    if (this.options.formatting) {
                        Payment.formatCardNumber(this.$numberInput);
                        Payment.formatCardCVC(this.$cvcInput);
                        Payment.formatCardExpiry(this.$expiryInput);
                    }
                    if (this.options.width) {
                        $cardContainer = QJ(this.options.cardSelectors.cardContainer)[0];
                        baseWidth = parseInt($cardContainer.clientWidth || window.getComputedStyle($cardContainer).width);
                        $cardContainer.style.transform = "scale(" + (this.options.width / baseWidth) + ")";
                    }
                    if (typeof navigator !== "undefined" && navigator !== null ? navigator.userAgent : void 0) {
                        ua = navigator.userAgent.toLowerCase();
                        if (ua.indexOf('safari') !== -1 && ua.indexOf('chrome') === -1) {
                            QJ.addClass(this.$card, 'jp-card-safari');
                        }
                    }
                    if (/MSIE 10\./i.test(navigator.userAgent)) {
                        QJ.addClass(this.$card, 'jp-card-ie-10');
                    }
                    if (/rv:11.0/i.test(navigator.userAgent)) {
                        return QJ.addClass(this.$card, 'jp-card-ie-11');
                    }
                };
                Card.prototype.attachHandlers = function() {
                    var expiryFilters, numberInputFilters;
                    numberInputFilters = [this.validToggler('cardNumber')];
                    if (this.options.masks.cardNumber) {
                        numberInputFilters.push(this.maskCardNumber);
                    }
                    bindVal(this.$numberInput, this.$numberDisplay, {
                        fill: false,
                        filters: numberInputFilters
                    });
                    QJ.on(this.$numberInput, 'payment.cardType', this.handle('setCardType'));
                    expiryFilters = [function(val) {
                        return val.replace(/(\s+)/g, '');
                    }];
                    expiryFilters.push(this.validToggler('cardExpiry'));
                    bindVal(this.$expiryInput, this.$expiryDisplay, {
                        join: function(text) {
                            if (text[0].length === 2 || text[1]) {
                                return "/";
                            } else {
                                return "";
                            }
                        },
                        filters: expiryFilters
                    });
                    bindVal(this.$cvcInput, this.$cvcDisplay, {
                        filters: this.validToggler('cardCVC')
                    });
                    QJ.on(this.$cvcInput, 'focus', this.handle('flipCard'));
                    QJ.on(this.$cvcInput, 'blur', this.handle('unflipCard'));
                    return bindVal(this.$nameInput, this.$nameDisplay, {
                        fill: false,
                        filters: this.validToggler('cardHolderName'),
                        join: ' '
                    });
                };
                Card.prototype.handleInitialPlaceholders = function() {
                    var el, name, ref, results, selector;
                    ref = this.options.formSelectors;
                    results = [];
                    for (name in ref) {
                        selector = ref[name];
                        el = this["$" + name];
                        if (QJ.val(el)) {
                            QJ.trigger(el, 'paste');
                            results.push(setTimeout(function() {
                                return QJ.trigger(el, 'keyup');
                            }));
                        } else {
                            results.push(void 0);
                        }
                    }
                    return results;
                };
                Card.prototype.handle = function(fn) {
                    return (function(_this) {
                        return function(e) {
                            var args;
                            args = Array.prototype.slice.call(arguments);
                            args.unshift(e.target);
                            return _this.handlers[fn].apply(_this, args);
                        };
                    })(this);
                };
                Card.prototype.validToggler = function(validatorName) {
                    var isValid;
                    if (validatorName === "cardExpiry") {
                        isValid = function(val) {
                            var objVal;
                            objVal = Payment.fns.cardExpiryVal(val);
                            return Payment.fns.validateCardExpiry(objVal.month, objVal.year);
                        };
                    } else if (validatorName === "cardCVC") {
                        isValid = (function(_this) {
                            return function(val) {
                                return Payment.fns.validateCardCVC(val, _this.cardType);
                            };
                        })(this);
                    } else if (validatorName === "cardNumber") {
                        isValid = function(val) {
                            return Payment.fns.validateCardNumber(val);
                        };
                    } else if (validatorName === "cardHolderName") {
                        isValid = function(val) {
                            return val !== "";
                        };
                    }
                    return (function(_this) {
                        return function(val, $in, $out) {
                            var result;
                            result = isValid(val);
                            _this.toggleValidClass($in, result);
                            _this.toggleValidClass($out, result);
                            return val;
                        };
                    })(this);
                };
                Card.prototype.toggleValidClass = function(el, test) {
                    QJ.toggleClass(el, this.options.classes.valid, test);
                    return QJ.toggleClass(el, this.options.classes.invalid, !test);
                };
                Card.prototype.maskCardNumber = function(val, el, out) {
                    var mask, numbers;
                    mask = this.options.masks.cardNumber;
                    numbers = val.split(' ');
                    if (numbers.length >= 3) {
                        numbers.forEach(function(item, idx) {
                            if (idx !== numbers.length - 1) {
                                return numbers[idx] = numbers[idx].replace(/\d/g, mask);
                            }
                        });
                        return numbers.join(' ');
                    } else {
                        return val.replace(/\d/g, mask);
                    }
                };
                Card.prototype.handlers = {
                    setCardType: function($el, e) {
                        var cardType;
                        cardType = e.data;
                        if (!QJ.hasClass(this.$card, cardType)) {
                            QJ.removeClass(this.$card, 'jp-card-unknown');
                            QJ.removeClass(this.$card, this.cardTypes.join(' '));
                            QJ.addClass(this.$card, "jp-card-" + cardType);
                            QJ.toggleClass(this.$card, 'jp-card-identified', cardType !== 'unknown');
                            this.cardType = cardType;
                            if (this.options.onCardTypeChange) {
                                return this.options.onCardTypeChange(cardType);
                            }
                        }
                    },
                    flipCard: function() {
                        return QJ.addClass(this.$card, 'jp-card-flipped');
                    },
                    unflipCard: function() {
                        return QJ.removeClass(this.$card, 'jp-card-flipped');
                    }
                };
                bindVal = function(el, out, opts) {
                    var joiner, o, outDefaults;
                    if (opts == null) {
                        opts = {};
                    }
                    opts.fill = opts.fill || false;
                    opts.filters = opts.filters || [];
                    if (!(opts.filters instanceof Array)) {
                        opts.filters = [opts.filters];
                    }
                    opts.join = opts.join || "";
                    if (!(typeof opts.join === "function")) {
                        joiner = opts.join;
                        opts.join = function() {
                            return joiner;
                        };
                    }
                    outDefaults = (function() {
                        var j, len, results;
                        results = [];
                        for (j = 0, len = out.length; j < len; j++) {
                            o = out[j];
                            results.push(o.textContent);
                        }
                        return results;
                    })();
                    QJ.on(el, 'focus', function() {
                        return QJ.addClass(out, 'jp-card-focused');
                    });
                    QJ.on(el, 'blur', function() {
                        return QJ.removeClass(out, 'jp-card-focused');
                    });
                    QJ.on(el, 'keyup change paste', function(e) {
                        var elem, filter, i, j, join, k, len, len1, outEl, outVal, ref, results, val;
                        val = (function() {
                            var j, len, results;
                            results = [];
                            for (j = 0, len = el.length; j < len; j++) {
                                elem = el[j];
                                results.push(QJ.val(elem));
                            }
                            return results;
                        })();
                        join = opts.join(val);
                        val = val.join(join);
                        if (val === join) {
                            val = "";
                        }
                        ref = opts.filters;
                        for (j = 0, len = ref.length; j < len; j++) {
                            filter = ref[j];
                            val = filter(val, el, out);
                        }
                        results = [];
                        for (i = k = 0, len1 = out.length; k < len1; i = ++k) {
                            outEl = out[i];
                            if (opts.fill) {
                                outVal = val + outDefaults[i].substring(val.length);
                            } else {
                                outVal = val || outDefaults[i];
                            }
                            results.push(outEl.textContent = outVal);
                        }
                        return results;
                    });
                    return el;
                };
                return Card;
            })();
            module.exports = Card;
            global.Card = Card;
        }.call(exports, (function() {
            return this;
        }())))
    }), (function(module, exports, __webpack_require__) {
        var content = __webpack_require__(3);
        if (typeof content === 'string') content = [
            [module.id, content, '']
        ];
        var update = __webpack_require__(5)(content, {});
        if (content.locals) module.exports = content.locals;
        if (false) {
            if (!content.locals) {
                module.hot.accept("!!../../node_modules/css-loader/index.js!../../node_modules/sass-loader/index.js!./card.scss", function() {
                    var newContent = require("!!../../node_modules/css-loader/index.js!../../node_modules/sass-loader/index.js!./card.scss");
                    if (typeof newContent === 'string') newContent = [
                        [module.id, newContent, '']
                    ];
                    update(newContent);
                });
            }
            module.hot.dispose(function() {
                update();
            });
        }
    }), (function(module, exports, __webpack_require__) {
        exports = module.exports = __webpack_require__(4)();
        exports.push([module.id, ".jp-card.jp-card-safari.jp-card-identified .jp-card-front:before, .jp-card.jp-card-safari.jp-card-identified .jp-card-back:before {\n  background-image: repeating-linear-gradient(45deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(135deg, rgba(255, 255, 255, 0.05) 1px, rgba(255, 255, 255, 0) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.03) 4px), repeating-linear-gradient(90deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(210deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), -webkit-linear-gradient(-245deg, rgba(255, 255, 255, 0) 50%, rgba(255, 255, 255, 0.2) 70%, rgba(255, 255, 255, 0) 90%);\n  background-image: repeating-linear-gradient(45deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(135deg, rgba(255, 255, 255, 0.05) 1px, rgba(255, 255, 255, 0) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.03) 4px), repeating-linear-gradient(90deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(210deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), linear-gradient(-25deg, rgba(255, 255, 255, 0) 50%, rgba(255, 255, 255, 0.2) 70%, rgba(255, 255, 255, 0) 90%); }\n\n.jp-card.jp-card-ie-10.jp-card-flipped, .jp-card.jp-card-ie-11.jp-card-flipped {\n  -webkit-transform: 0deg;\n  -moz-transform: 0deg;\n  -ms-transform: 0deg;\n  -o-transform: 0deg;\n  transform: 0deg; }\n  .jp-card.jp-card-ie-10.jp-card-flipped .jp-card-front, .jp-card.jp-card-ie-11.jp-card-flipped .jp-card-front {\n    -webkit-transform: rotateY(0deg);\n    -moz-transform: rotateY(0deg);\n    -ms-transform: rotateY(0deg);\n    -o-transform: rotateY(0deg);\n    transform: rotateY(0deg); }\n  .jp-card.jp-card-ie-10.jp-card-flipped .jp-card-back, .jp-card.jp-card-ie-11.jp-card-flipped .jp-card-back {\n    -webkit-transform: rotateY(0deg);\n    -moz-transform: rotateY(0deg);\n    -ms-transform: rotateY(0deg);\n    -o-transform: rotateY(0deg);\n    transform: rotateY(0deg); }\n    .jp-card.jp-card-ie-10.jp-card-flipped .jp-card-back:after, .jp-card.jp-card-ie-11.jp-card-flipped .jp-card-back:after {\n      left: 18%; }\n    .jp-card.jp-card-ie-10.jp-card-flipped .jp-card-back .jp-card-cvc, .jp-card.jp-card-ie-11.jp-card-flipped .jp-card-back .jp-card-cvc {\n      -webkit-transform: rotateY(180deg);\n      -moz-transform: rotateY(180deg);\n      -ms-transform: rotateY(180deg);\n      -o-transform: rotateY(180deg);\n      transform: rotateY(180deg);\n      left: 5%; }\n    .jp-card.jp-card-ie-10.jp-card-flipped .jp-card-back .jp-card-shiny, .jp-card.jp-card-ie-11.jp-card-flipped .jp-card-back .jp-card-shiny {\n      left: 84%; }\n      .jp-card.jp-card-ie-10.jp-card-flipped .jp-card-back .jp-card-shiny:after, .jp-card.jp-card-ie-11.jp-card-flipped .jp-card-back .jp-card-shiny:after {\n        left: -480%;\n        -webkit-transform: rotateY(180deg);\n        -moz-transform: rotateY(180deg);\n        -ms-transform: rotateY(180deg);\n        -o-transform: rotateY(180deg);\n        transform: rotateY(180deg); }\n\n.jp-card.jp-card-ie-10.jp-card-amex .jp-card-back, .jp-card.jp-card-ie-11.jp-card-amex .jp-card-back {\n  display: none; }\n\n.jp-card-logo {\n  height: 36px;\n  width: 60px;\n  font-style: italic; }\n  .jp-card-logo, .jp-card-logo:before, .jp-card-logo:after {\n    box-sizing: border-box; }\n\n.jp-card-logo.jp-card-amex {\n  text-transform: uppercase;\n  font-size: 4px;\n  font-weight: bold;\n  color: white;\n  background-image: repeating-radial-gradient(circle at center, #FFF 1px, #999 2px);\n  background-image: repeating-radial-gradient(circle at center, #FFF 1px, #999 2px);\n  border: 1px solid #EEE; }\n  .jp-card-logo.jp-card-amex:before, .jp-card-logo.jp-card-amex:after {\n    width: 28px;\n    display: block;\n    position: absolute;\n    left: 16px; }\n  .jp-card-logo.jp-card-amex:before {\n    height: 28px;\n    content: \"american\";\n    top: 3px;\n    text-align: left;\n    padding-left: 2px;\n    padding-top: 11px;\n    background: #267AC3; }\n  .jp-card-logo.jp-card-amex:after {\n    content: \"express\";\n    bottom: 11px;\n    text-align: right;\n    padding-right: 2px; }\n\n.jp-card.jp-card-amex.jp-card-flipped {\n  -webkit-transform: none;\n  -moz-transform: none;\n  -ms-transform: none;\n  -o-transform: none;\n  transform: none; }\n\n.jp-card.jp-card-amex.jp-card-identified .jp-card-front:before, .jp-card.jp-card-amex.jp-card-identified .jp-card-back:before {\n  background-color: #108168; }\n\n.jp-card.jp-card-amex.jp-card-identified .jp-card-front .jp-card-logo.jp-card-amex {\n  opacity: 1; }\n\n.jp-card.jp-card-amex.jp-card-identified .jp-card-front .jp-card-cvc {\n  visibility: visible; }\n\n.jp-card.jp-card-amex.jp-card-identified .jp-card-front:after {\n  opacity: 1; }\n\n.jp-card-logo.jp-card-discover {\n  background: #FF6600;\n  color: #111;\n  text-transform: uppercase;\n  font-style: normal;\n  font-weight: bold;\n  font-size: 10px;\n  text-align: center;\n  overflow: hidden;\n  z-index: 1;\n  padding-top: 9px;\n  letter-spacing: .03em;\n  border: 1px solid #EEE; }\n  .jp-card-logo.jp-card-discover:before, .jp-card-logo.jp-card-discover:after {\n    content: \" \";\n    display: block;\n    position: absolute; }\n  .jp-card-logo.jp-card-discover:before {\n    background: white;\n    width: 200px;\n    height: 200px;\n    border-radius: 200px;\n    bottom: -5%;\n    right: -80%;\n    z-index: -1; }\n  .jp-card-logo.jp-card-discover:after {\n    width: 8px;\n    height: 8px;\n    border-radius: 4px;\n    top: 10px;\n    left: 27px;\n    background-color: #FF6600;\n    background-image: -webkit-radial-gradient(#FF6600, #fff);\n    background-image: radial-gradient(  #FF6600, #fff);\n    content: \"network\";\n    font-size: 4px;\n    line-height: 24px;\n    text-indent: -7px; }\n\n.jp-card .jp-card-front .jp-card-logo.jp-card-discover {\n  right: 12%;\n  top: 18%; }\n\n.jp-card.jp-card-discover.jp-card-identified .jp-card-front:before, .jp-card.jp-card-discover.jp-card-identified .jp-card-back:before {\n  background-color: #86B8CF; }\n\n.jp-card.jp-card-discover.jp-card-identified .jp-card-logo.jp-card-discover {\n  opacity: 1; }\n\n.jp-card.jp-card-discover.jp-card-identified .jp-card-front:after {\n  -webkit-transition: 400ms;\n  -moz-transition: 400ms;\n  transition: 400ms;\n  content: \" \";\n  display: block;\n  background-color: #FF6600;\n  background-image: -webkit-linear-gradient(#FF6600, #ffa366, #FF6600);\n  background-image: linear-gradient(#FF6600, #ffa366, #FF6600);\n  height: 50px;\n  width: 50px;\n  border-radius: 25px;\n  position: absolute;\n  left: 100%;\n  top: 15%;\n  margin-left: -25px;\n  box-shadow: inset 1px 1px 3px 1px rgba(0, 0, 0, 0.5); }\n\n.jp-card-logo.jp-card-visa {\n  text-transform: uppercase;\n  color: white;\n  text-align: center;\n  font-weight: bold;\n  font-size: 24px;\n  line-height: 18px;\n  margin-top: 5px; }\n  .jp-card-logo.jp-card-visa:before, .jp-card-logo.jp-card-visa:after {\n    content: \" \";\n    display: block;\n    width: 100%;\n    height: 25%; }\n  .jp-card-logo.jp-card-visa:before {\n    position: absolute;\n    left: -4px;\n    width: 0;\n    height: 0;\n    border-style: solid;\n    border-width: 0 12px 6px 0;\n    border-color: transparent #ffffff transparent transparent; }\n\n.jp-card.jp-card-visa.jp-card-identified .jp-card-front:before, .jp-card.jp-card-visa.jp-card-identified .jp-card-back:before {\n  background-color: #191278; }\n\n.jp-card.jp-card-visa.jp-card-identified .jp-card-logo.jp-card-visa {\n  opacity: 1;\n  box-shadow: none; }\n\n.jp-card-logo.jp-card-visaelectron {\n  background: white;\n  text-transform: uppercase;\n  color: #1A1876;\n  text-align: center;\n  font-weight: bold;\n  font-size: 15px;\n  line-height: 18px; }\n  .jp-card-logo.jp-card-visaelectron:before, .jp-card-logo.jp-card-visaelectron:after {\n    content: \" \";\n    display: block;\n    width: 100%;\n    height: 25%; }\n  .jp-card-logo.jp-card-visaelectron:before {\n    background: #1A1876; }\n  .jp-card-logo.jp-card-visaelectron:after {\n    background: #E79800; }\n  .jp-card-logo.jp-card-visaelectron .elec {\n    float: right;\n    font-family: arial;\n    font-size: 9px;\n    margin-right: 1px;\n    margin-top: -5px;\n    text-transform: none; }\n\n.jp-card.jp-card-visaelectron.jp-card-identified .jp-card-front:before, .jp-card.jp-card-visaelectron.jp-card-identified .jp-card-back:before {\n  background-color: #191278; }\n\n.jp-card.jp-card-visaelectron.jp-card-identified .jp-card-logo.jp-card-visaelectron {\n  opacity: 1; }\n\n.jp-card-logo.jp-card-mastercard {\n  color: white;\n  font-style: normal;\n  text-transform: lowercase;\n  font-weight: bold;\n  text-align: center;\n  font-size: 9px;\n  line-height: 84px;\n  z-index: 1;\n  text-shadow: 1px 1px rgba(0, 0, 0, 0.6); }\n  .jp-card-logo.jp-card-mastercard:before, .jp-card-logo.jp-card-mastercard:after {\n    content: \" \";\n    display: block;\n    width: 36px;\n    top: 0;\n    position: absolute;\n    height: 36px;\n    border-radius: 18px; }\n  .jp-card-logo.jp-card-mastercard:before {\n    left: 0;\n    background: #EB001B;\n    z-index: -1;\n    opacity: 0.9; }\n  .jp-card-logo.jp-card-mastercard:after {\n    right: 0;\n    background: #FF5F00;\n    z-index: -2; }\n\n.jp-card.jp-card-mastercard.jp-card-identified .jp-card-front .jp-card-logo.jp-card-mastercard, .jp-card.jp-card-mastercard.jp-card-identified .jp-card-back .jp-card-logo.jp-card-mastercard {\n  box-shadow: none; }\n\n.jp-card.jp-card-mastercard.jp-card-identified .jp-card-front:before, .jp-card.jp-card-mastercard.jp-card-identified .jp-card-back:before {\n  background-color: #0061A8; }\n\n.jp-card.jp-card-mastercard.jp-card-identified .jp-card-logo.jp-card-mastercard {\n  opacity: 1; }\n\n.jp-card-logo.jp-card-maestro {\n  color: white;\n  font-style: normal;\n  text-transform: lowercase;\n  font-weight: bold;\n  text-align: center;\n  font-size: 14px;\n  line-height: 84px;\n  z-index: 1;\n  text-shadow: 1px 1px rgba(0, 0, 0, 0.6); }\n  .jp-card-logo.jp-card-maestro:before, .jp-card-logo.jp-card-maestro:after {\n    content: \" \";\n    display: block;\n    width: 36px;\n    top: 0;\n    position: absolute;\n    height: 36px;\n    border-radius: 18px; }\n  .jp-card-logo.jp-card-maestro:before {\n    left: 0;\n    background: #EB001B;\n    z-index: -2; }\n  .jp-card-logo.jp-card-maestro:after {\n    right: 0;\n    background: #00A2E5;\n    z-index: -1;\n    opacity: 0.8; }\n\n.jp-card.jp-card-maestro.jp-card-identified .jp-card-front .jp-card-logo.jp-card-maestro, .jp-card.jp-card-maestro.jp-card-identified .jp-card-back .jp-card-logo.jp-card-maestro {\n  box-shadow: none; }\n\n.jp-card.jp-card-maestro.jp-card-identified .jp-card-front:before, .jp-card.jp-card-maestro.jp-card-identified .jp-card-back:before {\n  background-color: #0B2C5F; }\n\n.jp-card.jp-card-maestro.jp-card-identified .jp-card-logo.jp-card-maestro {\n  opacity: 1; }\n\n.jp-card-logo.jp-card-dankort {\n  width: 60px;\n  height: 36px;\n  padding: 3px;\n  border-radius: 8px;\n  border: #000000 1px solid;\n  background-color: #FFFFFF; }\n  .jp-card-logo.jp-card-dankort .dk {\n    position: relative;\n    width: 100%;\n    height: 100%;\n    overflow: hidden; }\n    .jp-card-logo.jp-card-dankort .dk:before {\n      background-color: #ED1C24;\n      content: '';\n      position: absolute;\n      width: 100%;\n      height: 100%;\n      display: block;\n      border-radius: 6px; }\n    .jp-card-logo.jp-card-dankort .dk:after {\n      content: '';\n      position: absolute;\n      top: 50%;\n      margin-top: -7.7px;\n      right: 0;\n      width: 0;\n      height: 0;\n      border-style: solid;\n      border-width: 7px 7px 10px 0;\n      border-color: transparent #ED1C24 transparent transparent;\n      z-index: 1; }\n  .jp-card-logo.jp-card-dankort .d, .jp-card-logo.jp-card-dankort .k {\n    position: absolute;\n    top: 50%;\n    width: 50%;\n    display: block;\n    height: 15.4px;\n    margin-top: -7.7px;\n    background: white; }\n  .jp-card-logo.jp-card-dankort .d {\n    left: 0;\n    border-radius: 0 8px 10px 0; }\n    .jp-card-logo.jp-card-dankort .d:before {\n      content: '';\n      position: absolute;\n      top: 50%;\n      left: 50%;\n      display: block;\n      background: #ED1C24;\n      border-radius: 2px 4px 6px 0px;\n      height: 5px;\n      width: 7px;\n      margin: -3px 0 0 -4px; }\n  .jp-card-logo.jp-card-dankort .k {\n    right: 0; }\n    .jp-card-logo.jp-card-dankort .k:before, .jp-card-logo.jp-card-dankort .k:after {\n      content: '';\n      position: absolute;\n      right: 50%;\n      width: 0;\n      height: 0;\n      border-style: solid;\n      margin-right: -1px; }\n    .jp-card-logo.jp-card-dankort .k:before {\n      top: 0;\n      border-width: 8px 5px 0 0;\n      border-color: #ED1C24 transparent transparent transparent; }\n    .jp-card-logo.jp-card-dankort .k:after {\n      bottom: 0;\n      border-width: 0 5px 8px 0;\n      border-color: transparent transparent #ED1C24 transparent; }\n\n.jp-card.jp-card-dankort.jp-card-identified .jp-card-front:before, .jp-card.jp-card-dankort.jp-card-identified .jp-card-back:before {\n  background-color: #0055C7; }\n\n.jp-card.jp-card-dankort.jp-card-identified .jp-card-logo.jp-card-dankort {\n  opacity: 1; }\n\n.jp-card-logo.jp-card-elo {\n  height: 50px;\n  width: 50px;\n  border-radius: 100%;\n  background: black;\n  color: white;\n  text-align: center;\n  text-transform: lowercase;\n  font-size: 21px;\n  font-style: normal;\n  letter-spacing: 1px;\n  font-weight: bold;\n  padding-top: 13px; }\n  .jp-card-logo.jp-card-elo .e, .jp-card-logo.jp-card-elo .l, .jp-card-logo.jp-card-elo .o {\n    display: inline-block;\n    position: relative; }\n  .jp-card-logo.jp-card-elo .e {\n    -webkit-transform: rotate(-15deg);\n    -moz-transform: rotate(-15deg);\n    -ms-transform: rotate(-15deg);\n    -o-transform: rotate(-15deg);\n    transform: rotate(-15deg); }\n  .jp-card-logo.jp-card-elo .o {\n    position: relative;\n    display: inline-block;\n    width: 12px;\n    height: 12px;\n    right: 0;\n    top: 7px;\n    border-radius: 100%;\n    background-image: -webkit-linear-gradient( yellow 50%, red 50%);\n    background-image: linear-gradient( yellow 50%, red 50%);\n    -webkit-transform: rotate(40deg);\n    -moz-transform: rotate(40deg);\n    -ms-transform: rotate(40deg);\n    -o-transform: rotate(40deg);\n    transform: rotate(40deg);\n    text-indent: -9999px; }\n    .jp-card-logo.jp-card-elo .o:before {\n      content: \"\";\n      position: absolute;\n      width: 49%;\n      height: 49%;\n      background: black;\n      border-radius: 100%;\n      text-indent: -99999px;\n      top: 25%;\n      left: 25%; }\n\n.jp-card.jp-card-elo.jp-card-identified .jp-card-front:before, .jp-card.jp-card-elo.jp-card-identified .jp-card-back:before {\n  background-color: #6F6969; }\n\n.jp-card.jp-card-elo.jp-card-identified .jp-card-logo.jp-card-elo {\n  opacity: 1; }\n\n.jp-card-logo.jp-card-jcb {\n  border-radius: 5px 0px 5px 0px;\n  -moz-border-radius: 5px 0px 5px 0px;\n  -webkit-border-radius: 5px 0px 5px 0px;\n  background-color: white;\n  font-style: normal;\n  color: white;\n  width: 50px;\n  padding: 2px 0 0 2px; }\n  .jp-card-logo.jp-card-jcb > div {\n    width: 15px;\n    margin-right: 1px;\n    display: inline-block;\n    text-align: center;\n    text-shadow: 1px 1px rgba(0, 0, 0, 0.6);\n    border-radius: 5px 0px 5px 0px;\n    -moz-border-radius: 5px 0px 5px 0px;\n    -webkit-border-radius: 5px 0px 5px 0px; }\n    .jp-card-logo.jp-card-jcb > div:before, .jp-card-logo.jp-card-jcb > div:after {\n      content: \" \";\n      display: block;\n      height: 8px; }\n    .jp-card-logo.jp-card-jcb > div.j {\n      background-color: #000063;\n      background-image: -webkit-linear-gradient(left, #000063, #008cff);\n      background-image: linear-gradient(to right,#000063, #008cff); }\n    .jp-card-logo.jp-card-jcb > div.c {\n      background-color: #630000;\n      background-image: -webkit-linear-gradient(left, #630000, #ff008d);\n      background-image: linear-gradient(to right,#630000, #ff008d); }\n    .jp-card-logo.jp-card-jcb > div.b {\n      background-color: #006300;\n      background-image: -webkit-linear-gradient(left, #006300, #00ff00);\n      background-image: linear-gradient(to right,#006300, #00ff00); }\n\n.jp-card.jp-card-jcb.jp-card-identified .jp-card-front:before, .jp-card.jp-card-jcb.jp-card-identified .jp-card-back:before {\n  background-color: #CB8000; }\n\n.jp-card.jp-card-jcb.jp-card-identified .jp-card-logo.jp-card-jcb {\n  opacity: 1;\n  box-shadow: none; }\n\n.jp-card-logo.jp-card-dinersclub {\n  font-family: serif;\n  height: 40px;\n  width: 100px;\n  color: white;\n  font-size: 17px;\n  font-style: normal;\n  letter-spacing: 1px; }\n  .jp-card-logo.jp-card-dinersclub::before, .jp-card-logo.jp-card-dinersclub::after {\n    display: block;\n    position: relative; }\n  .jp-card-logo.jp-card-dinersclub::before {\n    content: 'Diners Club'; }\n  .jp-card-logo.jp-card-dinersclub::after {\n    content: 'International';\n    text-transform: uppercase;\n    font-size: 0.6em; }\n\n.jp-card.jp-card-dinersclub .jp-card-front .jp-card-logo {\n  box-shadow: none !important; }\n\n.jp-card.jp-card-dinersclub.jp-card-identified .jp-card-front:before, .jp-card.jp-card-dinersclub.jp-card-identified .jp-card-back:before {\n  background-color: #999; }\n\n.jp-card.jp-card-dinersclub.jp-card-identified .jp-card-logo.jp-card-dinersclub {\n  opacity: 1; }\n\n.jp-card-logo.jp-card-bcmc {\n  font-family: serif;\n  height: 40px;\n  width: 75px;\n  color: #4183bd;\n  background: white;\n  font-size: 12px;\n  font-weight: bold;\n  font-style: normal;\n  text-align: center;\n  border-radius: 5px;\n  border-color: #4183bd; }\n  .jp-card-logo.jp-card-bcmc .mc {\n    line-height: 42px; }\n  .jp-card-logo.jp-card-bcmc::before, .jp-card-logo.jp-card-bcmc::after {\n    display: block;\n    position: absolute;\n    content: ' ';\n    height: 7px;\n    top: 50%;\n    width: 32px; }\n  .jp-card-logo.jp-card-bcmc::before {\n    background: #4183bd;\n    left: 10px; }\n  .jp-card-logo.jp-card-bcmc::after {\n    background: #ffd50d;\n    margin-top: -7px;\n    right: 10px; }\n  .jp-card-logo.jp-card-bcmc .x {\n    content: ' ';\n    position: absolute;\n    border-left: 7px solid #ffd50d;\n    border-right: 7px solid #4183bd;\n    top: 50%;\n    left: 50%;\n    height: 9px;\n    z-index: 10;\n    margin: -5px 0 0 -7px;\n    transform: rotate(20deg); }\n\n.jp-card.jp-card-bcmc.jp-card-identified .jp-card-front:before, .jp-card.jp-card-bcmc.jp-card-identified .jp-card-back:before {\n  background-color: #3177b3; }\n\n.jp-card.jp-card-bcmc.jp-card-identified .jp-card-logo.jp-card-bcmc {\n  opacity: 1; }\n\n.jp-card-container {\n  -webkit-perspective: 1000px;\n  -moz-perspective: 1000px;\n  perspective: 1000px;\n  width: 350px;\n  max-width: 100%;\n  height: 200px;\n  margin: auto;\n  z-index: 1;\n  position: relative; }\n\n.jp-card {\n  font-family: \"Helvetica Neue\", Helvetica, Arial, sans-serif;\n  line-height: 1;\n  position: relative;\n  width: 100%;\n  height: 100%;\n  min-width: 315px;\n  border-radius: 10px;\n  -webkit-transform-style: preserve-3d;\n  -moz-transform-style: preserve-3d;\n  -ms-transform-style: preserve-3d;\n  -o-transform-style: preserve-3d;\n  transform-style: preserve-3d;\n  -webkit-transition: all 400ms linear;\n  -moz-transition: all 400ms linear;\n  transition: all 400ms linear; }\n  .jp-card > *, .jp-card > *:before, .jp-card > *:after {\n    -moz-box-sizing: border-box;\n    -webkit-box-sizing: border-box;\n    box-sizing: border-box;\n    font-family: inherit; }\n  .jp-card.jp-card-flipped {\n    -webkit-transform: rotateY(180deg);\n    -moz-transform: rotateY(180deg);\n    -ms-transform: rotateY(180deg);\n    -o-transform: rotateY(180deg);\n    transform: rotateY(180deg); }\n  .jp-card .jp-card-front, .jp-card .jp-card-back {\n    -webkit-backface-visibility: hidden;\n    backface-visibility: hidden;\n    -webkit-transform-style: preserve-3d;\n    -moz-transform-style: preserve-3d;\n    -ms-transform-style: preserve-3d;\n    -o-transform-style: preserve-3d;\n    transform-style: preserve-3d;\n    -webkit-transition: all 400ms linear;\n    -moz-transition: all 400ms linear;\n    transition: all 400ms linear;\n    width: 100%;\n    height: 100%;\n    position: absolute;\n    top: 0;\n    left: 0;\n    overflow: hidden;\n    border-radius: 10px;\n    background: #DDD; }\n    .jp-card .jp-card-front:before, .jp-card .jp-card-back:before {\n      content: \" \";\n      display: block;\n      position: absolute;\n      width: 100%;\n      height: 100%;\n      top: 0;\n      left: 0;\n      opacity: 0;\n      border-radius: 10px;\n      -webkit-transition: all 400ms ease;\n      -moz-transition: all 400ms ease;\n      transition: all 400ms ease; }\n    .jp-card .jp-card-front:after, .jp-card .jp-card-back:after {\n      content: \" \";\n      display: block; }\n    .jp-card .jp-card-front .jp-card-display, .jp-card .jp-card-back .jp-card-display {\n      color: white;\n      font-weight: normal;\n      opacity: 0.5;\n      -webkit-transition: opacity 400ms linear;\n      -moz-transition: opacity 400ms linear;\n      transition: opacity 400ms linear; }\n      .jp-card .jp-card-front .jp-card-display.jp-card-focused, .jp-card .jp-card-back .jp-card-display.jp-card-focused {\n        opacity: 1;\n        font-weight: 700; }\n    .jp-card .jp-card-front .jp-card-cvc, .jp-card .jp-card-back .jp-card-cvc {\n      font-family: \"Bitstream Vera Sans Mono\", Consolas, Courier, monospace;\n      font-size: 14px; }\n    .jp-card .jp-card-front .jp-card-shiny, .jp-card .jp-card-back .jp-card-shiny {\n      width: 50px;\n      height: 35px;\n      border-radius: 5px;\n      background: #CCC;\n      position: relative; }\n      .jp-card .jp-card-front .jp-card-shiny:before, .jp-card .jp-card-back .jp-card-shiny:before {\n        content: \" \";\n        display: block;\n        width: 70%;\n        height: 60%;\n        border-top-right-radius: 5px;\n        border-bottom-right-radius: 5px;\n        background: #d9d9d9;\n        position: absolute;\n        top: 20%; }\n  .jp-card .jp-card-front .jp-card-logo {\n    position: absolute;\n    opacity: 0;\n    right: 5%;\n    top: 8%;\n    -webkit-transition: 400ms;\n    -moz-transition: 400ms;\n    transition: 400ms; }\n  .jp-card .jp-card-front .jp-card-lower {\n    width: 80%;\n    position: absolute;\n    left: 10%;\n    bottom: 30px; }\n    @media only screen and (max-width: 480px) {\n      .jp-card .jp-card-front .jp-card-lower {\n        width: 90%;\n        left: 5%; } }\n    .jp-card .jp-card-front .jp-card-lower .jp-card-cvc {\n      visibility: hidden;\n      float: right;\n      position: relative;\n      bottom: 5px; }\n    .jp-card .jp-card-front .jp-card-lower .jp-card-number {\n      font-family: \"Bitstream Vera Sans Mono\", Consolas, Courier, monospace;\n      font-size: 24px;\n      clear: both;\n      margin-bottom: 30px; }\n    .jp-card .jp-card-front .jp-card-lower .jp-card-expiry {\n      font-family: \"Bitstream Vera Sans Mono\", Consolas, Courier, monospace;\n      letter-spacing: 0em;\n      position: relative;\n      float: right;\n      width: 25%; }\n      .jp-card .jp-card-front .jp-card-lower .jp-card-expiry:before, .jp-card .jp-card-front .jp-card-lower .jp-card-expiry:after {\n        font-family: \"Helvetica Neue\", Helvetica, Arial, sans-serif;\n        font-weight: bold;\n        font-size: 7px;\n        white-space: pre;\n        display: block;\n        opacity: .5; }\n      .jp-card .jp-card-front .jp-card-lower .jp-card-expiry:before {\n        content: attr(data-before);\n        margin-bottom: 2px;\n        font-size: 7px;\n        text-transform: uppercase; }\n      .jp-card .jp-card-front .jp-card-lower .jp-card-expiry:after {\n        position: absolute;\n        content: attr(data-after);\n        text-align: right;\n        right: 100%;\n        margin-right: 5px;\n        margin-top: 2px;\n        bottom: 0; }\n    .jp-card .jp-card-front .jp-card-lower .jp-card-name {\n      text-transform: uppercase;\n      font-family: \"Bitstream Vera Sans Mono\", Consolas, Courier, monospace;\n      font-size: 20px;\n      max-height: 45px;\n      position: absolute;\n      bottom: 0;\n      width: 190px;\n      display: -webkit-box;\n      -webkit-line-clamp: 2;\n      -webkit-box-orient: horizontal;\n      overflow: hidden;\n      text-overflow: ellipsis; }\n  .jp-card .jp-card-back {\n    -webkit-transform: rotateY(180deg);\n    -moz-transform: rotateY(180deg);\n    -ms-transform: rotateY(180deg);\n    -o-transform: rotateY(180deg);\n    transform: rotateY(180deg); }\n    .jp-card .jp-card-back .jp-card-bar {\n      background-color: #444;\n      background-image: -webkit-linear-gradient(#444, #333);\n      background-image: linear-gradient(#444, #333);\n      width: 100%;\n      height: 20%;\n      position: absolute;\n      top: 10%; }\n    .jp-card .jp-card-back:after {\n      content: \" \";\n      display: block;\n      background-color: #FFF;\n      background-image: -webkit-linear-gradient(#FFF, #FFF);\n      background-image: linear-gradient(#FFF, #FFF);\n      width: 80%;\n      height: 16%;\n      position: absolute;\n      top: 40%;\n      left: 2%; }\n    .jp-card .jp-card-back .jp-card-cvc {\n      position: absolute;\n      top: 40%;\n      left: 85%;\n      -webkit-transition-delay: 600ms;\n      -moz-transition-delay: 600ms;\n      transition-delay: 600ms; }\n    .jp-card .jp-card-back .jp-card-shiny {\n      position: absolute;\n      top: 66%;\n      left: 2%; }\n      .jp-card .jp-card-back .jp-card-shiny:after {\n        content: \"This card has been issued by Jesse Pollak and is licensed for anyone to use anywhere for free. It comes with no warranty. For support issues, please visit: github.com/jessepollak/card.\";\n        position: absolute;\n        left: 120%;\n        top: 5%;\n        color: white;\n        font-size: 7px;\n        width: 230px;\n        opacity: .5; }\n  .jp-card.jp-card-identified {\n    box-shadow: 0 0 20px rgba(0, 0, 0, 0.3); }\n    .jp-card.jp-card-identified .jp-card-front, .jp-card.jp-card-identified .jp-card-back {\n      background-color: #000;\n      background-color: rgba(0, 0, 0, 0.5); }\n      .jp-card.jp-card-identified .jp-card-front:before, .jp-card.jp-card-identified .jp-card-back:before {\n        -webkit-transition: all 400ms ease;\n        -moz-transition: all 400ms ease;\n        transition: all 400ms ease;\n        background-image: repeating-linear-gradient(45deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(135deg, rgba(255, 255, 255, 0.05) 1px, rgba(255, 255, 255, 0) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.03) 4px), repeating-linear-gradient(90deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(210deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-radial-gradient(circle at 30% 30%, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-radial-gradient(circle at 70% 70%, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-radial-gradient(circle at 90% 20%, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-radial-gradient(circle at 15% 80%, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), -webkit-linear-gradient(-245deg, rgba(255, 255, 255, 0) 50%, rgba(255, 255, 255, 0.2) 70%, rgba(255, 255, 255, 0) 90%);\n        background-image: repeating-linear-gradient(45deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(135deg, rgba(255, 255, 255, 0.05) 1px, rgba(255, 255, 255, 0) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.03) 4px), repeating-linear-gradient(90deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(210deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-radial-gradient(circle at 30% 30%, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-radial-gradient(circle at 70% 70%, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-radial-gradient(circle at 90% 20%, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-radial-gradient(circle at 15% 80%, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), linear-gradient(-25deg, rgba(255, 255, 255, 0) 50%, rgba(255, 255, 255, 0.2) 70%, rgba(255, 255, 255, 0) 90%);\n        opacity: 1; }\n      .jp-card.jp-card-identified .jp-card-front .jp-card-logo, .jp-card.jp-card-identified .jp-card-back .jp-card-logo {\n        box-shadow: 0 0 0 2px rgba(255, 255, 255, 0.3); }\n    .jp-card.jp-card-identified.no-radial-gradient .jp-card-front:before, .jp-card.jp-card-identified.no-radial-gradient .jp-card-back:before {\n      background-image: repeating-linear-gradient(45deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(135deg, rgba(255, 255, 255, 0.05) 1px, rgba(255, 255, 255, 0) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.03) 4px), repeating-linear-gradient(90deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(210deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), -webkit-linear-gradient(-245deg, rgba(255, 255, 255, 0) 50%, rgba(255, 255, 255, 0.2) 70%, rgba(255, 255, 255, 0) 90%);\n      background-image: repeating-linear-gradient(45deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(135deg, rgba(255, 255, 255, 0.05) 1px, rgba(255, 255, 255, 0) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.03) 4px), repeating-linear-gradient(90deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), repeating-linear-gradient(210deg, rgba(255, 255, 255, 0) 1px, rgba(255, 255, 255, 0.03) 2px, rgba(255, 255, 255, 0.04) 3px, rgba(255, 255, 255, 0.05) 4px), linear-gradient(-25deg, rgba(255, 255, 255, 0) 50%, rgba(255, 255, 255, 0.2) 70%, rgba(255, 255, 255, 0) 90%); }\n", ""]);
    }), (function(module, exports) {
        module.exports = function() {
            var list = [];
            list.toString = function toString() {
                var result = [];
                for (var i = 0; i < this.length; i++) {
                    var item = this[i];
                    if (item[2]) {
                        result.push("@media " + item[2] + "{" + item[1] + "}");
                    } else {
                        result.push(item[1]);
                    }
                }
                return result.join("");
            };
            list.i = function(modules, mediaQuery) {
                if (typeof modules === "string")
                    modules = [
                        [null, modules, ""]
                    ];
                var alreadyImportedModules = {};
                for (var i = 0; i < this.length; i++) {
                    var id = this[i][0];
                    if (typeof id === "number")
                        alreadyImportedModules[id] = true;
                }
                for (i = 0; i < modules.length; i++) {
                    var item = modules[i];
                    if (typeof item[0] !== "number" || !alreadyImportedModules[item[0]]) {
                        if (mediaQuery && !item[2]) {
                            item[2] = mediaQuery;
                        } else if (mediaQuery) {
                            item[2] = "(" + item[2] + ") and (" + mediaQuery + ")";
                        }
                        list.push(item);
                    }
                }
            };
            return list;
        };
    }), (function(module, exports, __webpack_require__) {
        var stylesInDom = {},
            memoize = function(fn) {
                var memo;
                return function() {
                    if (typeof memo === "undefined") memo = fn.apply(this, arguments);
                    return memo;
                };
            },
            isOldIE = memoize(function() {
                return /msie [6-9]\b/.test(self.navigator.userAgent.toLowerCase());
            }),
            getHeadElement = memoize(function() {
                return document.head || document.getElementsByTagName("head")[0];
            }),
            singletonElement = null,
            singletonCounter = 0,
            styleElementsInsertedAtTop = [];
        module.exports = function(list, options) {
            if (false) {
                if (typeof document !== "object") throw new Error("The style-loader cannot be used in a non-browser environment");
            }
            options = options || {};
            if (typeof options.singleton === "undefined") options.singleton = isOldIE();
            if (typeof options.insertAt === "undefined") options.insertAt = "bottom";
            var styles = listToStyles(list);
            addStylesToDom(styles, options);
            return function update(newList) {
                var mayRemove = [];
                for (var i = 0; i < styles.length; i++) {
                    var item = styles[i];
                    var domStyle = stylesInDom[item.id];
                    domStyle.refs--;
                    mayRemove.push(domStyle);
                }
                if (newList) {
                    var newStyles = listToStyles(newList);
                    addStylesToDom(newStyles, options);
                }
                for (var i = 0; i < mayRemove.length; i++) {
                    var domStyle = mayRemove[i];
                    if (domStyle.refs === 0) {
                        for (var j = 0; j < domStyle.parts.length; j++)
                            domStyle.parts[j]();
                        delete stylesInDom[domStyle.id];
                    }
                }
            };
        }

        function addStylesToDom(styles, options) {
            for (var i = 0; i < styles.length; i++) {
                var item = styles[i];
                var domStyle = stylesInDom[item.id];
                if (domStyle) {
                    domStyle.refs++;
                    for (var j = 0; j < domStyle.parts.length; j++) {
                        domStyle.parts[j](item.parts[j]);
                    }
                    for (; j < item.parts.length; j++) {
                        domStyle.parts.push(addStyle(item.parts[j], options));
                    }
                } else {
                    var parts = [];
                    for (var j = 0; j < item.parts.length; j++) {
                        parts.push(addStyle(item.parts[j], options));
                    }
                    stylesInDom[item.id] = {
                        id: item.id,
                        refs: 1,
                        parts: parts
                    };
                }
            }
        }

        function listToStyles(list) {
            var styles = [];
            var newStyles = {};
            for (var i = 0; i < list.length; i++) {
                var item = list[i];
                var id = item[0];
                var css = item[1];
                var media = item[2];
                var sourceMap = item[3];
                var part = {
                    css: css,
                    media: media,
                    sourceMap: sourceMap
                };
                if (!newStyles[id])
                    styles.push(newStyles[id] = {
                        id: id,
                        parts: [part]
                    });
                else
                    newStyles[id].parts.push(part);
            }
            return styles;
        }

        function insertStyleElement(options, styleElement) {
            var head = getHeadElement();
            var lastStyleElementInsertedAtTop = styleElementsInsertedAtTop[styleElementsInsertedAtTop.length - 1];
            if (options.insertAt === "top") {
                if (!lastStyleElementInsertedAtTop) {
                    head.insertBefore(styleElement, head.firstChild);
                } else if (lastStyleElementInsertedAtTop.nextSibling) {
                    head.insertBefore(styleElement, lastStyleElementInsertedAtTop.nextSibling);
                } else {
                    head.appendChild(styleElement);
                }
                styleElementsInsertedAtTop.push(styleElement);
            } else if (options.insertAt === "bottom") {
                head.appendChild(styleElement);
            } else {
                throw new Error("Invalid value for parameter 'insertAt'. Must be 'top' or 'bottom'.");
            }
        }

        function removeStyleElement(styleElement) {
            styleElement.parentNode.removeChild(styleElement);
            var idx = styleElementsInsertedAtTop.indexOf(styleElement);
            if (idx >= 0) {
                styleElementsInsertedAtTop.splice(idx, 1);
            }
        }

        function createStyleElement(options) {
            var styleElement = document.createElement("style");
            styleElement.type = "text/css";
            insertStyleElement(options, styleElement);
            return styleElement;
        }

        function createLinkElement(options) {
            var linkElement = document.createElement("link");
            linkElement.rel = "stylesheet";
            insertStyleElement(options, linkElement);
            return linkElement;
        }

        function addStyle(obj, options) {
            var styleElement, update, remove;
            if (options.singleton) {
                var styleIndex = singletonCounter++;
                styleElement = singletonElement || (singletonElement = createStyleElement(options));
                update = applyToSingletonTag.bind(null, styleElement, styleIndex, false);
                remove = applyToSingletonTag.bind(null, styleElement, styleIndex, true);
            } else if (obj.sourceMap && typeof URL === "function" && typeof URL.createObjectURL === "function" && typeof URL.revokeObjectURL === "function" && typeof Blob === "function" && typeof btoa === "function") {
                styleElement = createLinkElement(options);
                update = updateLink.bind(null, styleElement);
                remove = function() {
                    removeStyleElement(styleElement);
                    if (styleElement.href)
                        URL.revokeObjectURL(styleElement.href);
                };
            } else {
                styleElement = createStyleElement(options);
                update = applyToTag.bind(null, styleElement);
                remove = function() {
                    removeStyleElement(styleElement);
                };
            }
            update(obj);
            return function updateStyle(newObj) {
                if (newObj) {
                    if (newObj.css === obj.css && newObj.media === obj.media && newObj.sourceMap === obj.sourceMap)
                        return;
                    update(obj = newObj);
                } else {
                    remove();
                }
            };
        }
        var replaceText = (function() {
            var textStore = [];
            return function(index, replacement) {
                textStore[index] = replacement;
                return textStore.filter(Boolean).join('\n');
            };
        })();

        function applyToSingletonTag(styleElement, index, remove, obj) {
            var css = remove ? "" : obj.css;
            if (styleElement.styleSheet) {
                styleElement.styleSheet.cssText = replaceText(index, css);
            } else {
                var cssNode = document.createTextNode(css);
                var childNodes = styleElement.childNodes;
                if (childNodes[index]) styleElement.removeChild(childNodes[index]);
                if (childNodes.length) {
                    styleElement.insertBefore(cssNode, childNodes[index]);
                } else {
                    styleElement.appendChild(cssNode);
                }
            }
        }

        function applyToTag(styleElement, obj) {
            var css = obj.css;
            var media = obj.media;
            if (media) {
                styleElement.setAttribute("media", media)
            }
            if (styleElement.styleSheet) {
                styleElement.styleSheet.cssText = css;
            } else {
                while (styleElement.firstChild) {
                    styleElement.removeChild(styleElement.firstChild);
                }
                styleElement.appendChild(document.createTextNode(css));
            }
        }

        function updateLink(linkElement, obj) {
            var css = obj.css;
            var sourceMap = obj.sourceMap;
            if (sourceMap) {
                css += "\n/*# sourceMappingURL=data:application/json;base64," + btoa(unescape(encodeURIComponent(JSON.stringify(sourceMap)))) + " */";
            }
            var blob = new Blob([css], {
                type: "text/css"
            });
            var oldSrc = linkElement.href;
            linkElement.href = URL.createObjectURL(blob);
            if (oldSrc)
                URL.revokeObjectURL(oldSrc);
        }
    }), (function(module, exports) {
        (function() {
            var QJ, rreturn, rtrim;
            QJ = function(selector) {
                if (QJ.isDOMElement(selector)) {
                    return selector;
                }
                return document.querySelectorAll(selector);
            };
            QJ.isDOMElement = function(el) {
                return el && (el.nodeName != null);
            };
            rtrim = /^[\s\uFEFF\xA0]+|[\s\uFEFF\xA0]+$/g;
            QJ.trim = function(text) {
                if (text === null) {
                    return "";
                } else {
                    return (text + "").replace(rtrim, "");
                }
            };
            rreturn = /\r/g;
            QJ.val = function(el, val) {
                var ret;
                if (arguments.length > 1) {
                    return el.value = val;
                } else {
                    ret = el.value;
                    if (typeof ret === "string") {
                        return ret.replace(rreturn, "");
                    } else {
                        if (ret === null) {
                            return "";
                        } else {
                            return ret;
                        }
                    }
                }
            };
            QJ.preventDefault = function(eventObject) {
                if (typeof eventObject.preventDefault === "function") {
                    eventObject.preventDefault();
                    return;
                }
                eventObject.returnValue = false;
                return false;
            };
            QJ.normalizeEvent = function(e) {
                var original;
                original = e;
                e = {
                    which: original.which != null ? original.which : void 0,
                    target: original.target || original.srcElement,
                    preventDefault: function() {
                        return QJ.preventDefault(original);
                    },
                    originalEvent: original,
                    data: original.data || original.detail
                };
                if (e.which == null) {
                    e.which = original.charCode != null ? original.charCode : original.keyCode;
                }
                return e;
            };
            QJ.on = function(element, eventName, callback) {
                var el, i, j, len, len1, multEventName, originalCallback, ref;
                if (element.length) {
                    for (i = 0, len = element.length; i < len; i++) {
                        el = element[i];
                        QJ.on(el, eventName, callback);
                    }
                    return;
                }
                if (eventName.match(" ")) {
                    ref = eventName.split(" ");
                    for (j = 0, len1 = ref.length; j < len1; j++) {
                        multEventName = ref[j];
                        QJ.on(element, multEventName, callback);
                    }
                    return;
                }
                originalCallback = callback;
                callback = function(e) {
                    e = QJ.normalizeEvent(e);
                    return originalCallback(e);
                };
                if (element.addEventListener) {
                    return element.addEventListener(eventName, callback, false);
                }
                if (element.attachEvent) {
                    eventName = "on" + eventName;
                    return element.attachEvent(eventName, callback);
                }
                element['on' + eventName] = callback;
            };
            QJ.addClass = function(el, className) {
                var e;
                if (el.length) {
                    return (function() {
                        var i, len, results;
                        results = [];
                        for (i = 0, len = el.length; i < len; i++) {
                            e = el[i];
                            results.push(QJ.addClass(e, className));
                        }
                        return results;
                    })();
                }
                if (el.classList) {
                    return el.classList.add(className);
                } else {
                    return el.className += ' ' + className;
                }
            };
            QJ.hasClass = function(el, className) {
                var e, hasClass, i, len;
                if (el.length) {
                    hasClass = true;
                    for (i = 0, len = el.length; i < len; i++) {
                        e = el[i];
                        hasClass = hasClass && QJ.hasClass(e, className);
                    }
                    return hasClass;
                }
                if (el.classList) {
                    return el.classList.contains(className);
                } else {
                    return new RegExp('(^| )' + className + '( |$)', 'gi').test(el.className);
                }
            };
            QJ.removeClass = function(el, className) {
                var cls, e, i, len, ref, results;
                if (el.length) {
                    return (function() {
                        var i, len, results;
                        results = [];
                        for (i = 0, len = el.length; i < len; i++) {
                            e = el[i];
                            results.push(QJ.removeClass(e, className));
                        }
                        return results;
                    })();
                }
                if (el.classList) {
                    ref = className.split(' ');
                    results = [];
                    for (i = 0, len = ref.length; i < len; i++) {
                        cls = ref[i];
                        results.push(el.classList.remove(cls));
                    }
                    return results;
                } else {
                    return el.className = el.className.replace(new RegExp('(^|\\b)' + className.split(' ').join('|') + '(\\b|$)', 'gi'), ' ');
                }
            };
            QJ.toggleClass = function(el, className, bool) {
                var e;
                if (el.length) {
                    return (function() {
                        var i, len, results;
                        results = [];
                        for (i = 0, len = el.length; i < len; i++) {
                            e = el[i];
                            results.push(QJ.toggleClass(e, className, bool));
                        }
                        return results;
                    })();
                }
                if (bool) {
                    if (!QJ.hasClass(el, className)) {
                        return QJ.addClass(el, className);
                    }
                } else {
                    return QJ.removeClass(el, className);
                }
            };
            QJ.append = function(el, toAppend) {
                var e;
                if (el.length) {
                    return (function() {
                        var i, len, results;
                        results = [];
                        for (i = 0, len = el.length; i < len; i++) {
                            e = el[i];
                            results.push(QJ.append(e, toAppend));
                        }
                        return results;
                    })();
                }
                return el.insertAdjacentHTML('beforeend', toAppend);
            };
            QJ.find = function(el, selector) {
                if (el instanceof NodeList || el instanceof Array) {
                    el = el[0];
                }
                return el.querySelectorAll(selector);
            };
            QJ.trigger = function(el, name, data) {
                var e, error, ev;
                try {
                    ev = new CustomEvent(name, {
                        detail: data
                    });
                } catch (error) {
                    e = error;
                    ev = document.createEvent('CustomEvent');
                    if (ev.initCustomEvent) {
                        ev.initCustomEvent(name, true, true, data);
                    } else {
                        ev.initEvent(name, true, true, data);
                    }
                }
                return el.dispatchEvent(ev);
            };
            module.exports = QJ;
        }).call(this);
    }), (function(module, exports, __webpack_require__) {
        (function(global) {
            (function() {
                var Payment, QJ, cardFromNumber, cardFromType, cards, defaultFormat, formatBackCardNumber, formatBackExpiry, formatCardNumber, formatExpiry, formatForwardExpiry, formatForwardSlash, formatMonthExpiry, hasTextSelected, luhnCheck, reFormatCardNumber, restrictCVC, restrictCardNumber, restrictCombinedExpiry, restrictExpiry, restrictMonthExpiry, restrictNumeric, restrictYearExpiry, setCardType, indexOf = [].indexOf || function(item) {
                    for (var i = 0, l = this.length; i < l; i++) {
                        if (i in this && this[i] === item) return i;
                    }
                    return -1;
                };
                QJ = __webpack_require__(8);
                defaultFormat = /(\d{1,4})/g;
                cards = [{
                    type: 'amex',
                    pattern: /^3[47]/,
                    format: /(\d{1,4})(\d{1,6})?(\d{1,5})?/,
                    length: [15],
                    cvcLength: [4],
                    luhn: true
                }, {
                    type: 'bcmc',
                    pattern: /^6703/,
                    format: defaultFormat,
                    length: [12, 13, 14, 15, 16, 17, 18, 19],
                    cvcLength: [0],
                    luhn: true
                }, {
                    type: 'dankort',
                    pattern: /^5019/,
                    format: defaultFormat,
                    length: [16],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'hipercard',
                    pattern: /^(384100|384140|384160|606282|637095|637568|60(?!11))/,
                    format: defaultFormat,
                    length: [14, 15, 16, 17, 18, 19],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'dinersclub',
                    pattern: /^(36|38|30[0-5])/,
                    format: /(\d{1,4})(\d{1,6})?(\d{1,4})?/,
                    length: [14],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'discover',
                    pattern: /^(6011|65|64[4-9]|622)/,
                    format: defaultFormat,
                    length: [16],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'jcb',
                    pattern: /^(308[8-9]|309[0-3]|3094[0]{4}|309[6-9]|310[0-2]|311[2-9]|3120|315[8-9]|333[7-9]|334[0-9]|352[8-9]|35[3-8][0-9])/,
                    format: defaultFormat,
                    length: [10, 11, 12, 13, 14, 15, 16, 17, 18, 19],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'laser',
                    pattern: /^(6706|6771|6709)/,
                    format: defaultFormat,
                    length: [16, 17, 18, 19],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'maestro',
                    pattern: /^(5018|502|503|506|56|58|6220|6304|639|67|517000|5190|5046|5010|0604)/,
                    format: defaultFormat,
                    length: [8, 12, 13, 14, 15, 16, 17, 18, 19],
                    cvcLength: [0, 3],
                    luhn: true
                }, {
                    type: 'mastercard',
                    pattern: /^(5[1-5]|2[2-7])/,
                    format: defaultFormat,
                    length: [16, 19],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'unionpay',
                    pattern: /^62/,
                    format: defaultFormat,
                    length: [16, 17, 18, 19],
                    cvcLength: [3],
                    luhn: false
                }, {
                    type: 'visaelectron',
                    pattern: /^4(026|17500|405|508|844|91[37])/,
                    format: defaultFormat,
                    length: [16],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'elo',
                    pattern: /^(4011(78|79)|43(1274|8935)|45(1416|7393|763(1|2))|50(4175|6699|67[0-7][0-9]|9000)|627780|63(6297|6368)|650(03([^4])|04([0-9])|05(0|1)|4(0[5-9]|3[0-9]|8[5-9]|9[0-9])|5([0-2][0-9]|3[0-8])|9([2-6][0-9]|7[0-8])|541|700|720|901)|651652|655000|655021)/,
                    format: defaultFormat,
                    length: [16],
                    cvcLength: [3],
                    luhn: true
                }, {
                    type: 'visa',
                    pattern: /^4/,
                    format: defaultFormat,
                    length: [13, 16, 19],
                    cvcLength: [3],
                    luhn: true
                }];
                cardFromNumber = function(num) {
                    var card, j, len;
                    num = (num + '').replace(/\D/g, '');
                    for (j = 0, len = cards.length; j < len; j++) {
                        card = cards[j];
                        if (card.pattern.test(num)) {
                            return card;
                        }
                    }
                };
                cardFromType = function(type) {
                    var card, j, len;
                    for (j = 0, len = cards.length; j < len; j++) {
                        card = cards[j];
                        if (card.type === type) {
                            return card;
                        }
                    }
                };
                luhnCheck = function(num) {
                    var digit, digits, j, len, odd, sum;
                    odd = true;
                    sum = 0;
                    digits = (num + '').split('').reverse();
                    for (j = 0, len = digits.length; j < len; j++) {
                        digit = digits[j];
                        digit = parseInt(digit, 10);
                        if ((odd = !odd)) {
                            digit *= 2;
                        }
                        if (digit > 9) {
                            digit -= 9;
                        }
                        sum += digit;
                    }
                    return sum % 10 === 0;
                };
                hasTextSelected = function(target) {
                    var e, error, ref;
                    try {
                        if ((target.selectionStart != null) && target.selectionStart !== target.selectionEnd) {
                            return true;
                        }
                        if ((typeof document !== "undefined" && document !== null ? (ref = document.selection) != null ? ref.createRange : void 0 : void 0) != null) {
                            if (document.selection.createRange().text) {
                                return true;
                            }
                        }
                    } catch (error) {
                        e = error;
                    }
                    return false;
                };
                reFormatCardNumber = function(e) {
                    return setTimeout((function(_this) {
                        return function() {
                            var target, value;
                            target = e.target;
                            value = QJ.val(target);
                            value = Payment.fns.formatCardNumber(value);
                            QJ.val(target, value);
                            return QJ.trigger(target, 'change');
                        };
                    })(this));
                };
                formatCardNumber = function(maxLength) {
                    return function(e) {
                        var card, digit, i, j, len, length, re, target, upperLength, upperLengths, value;
                        digit = String.fromCharCode(e.which);
                        if (!/^\d+$/.test(digit)) {
                            return;
                        }
                        target = e.target;
                        value = QJ.val(target);
                        card = cardFromNumber(value + digit);
                        length = (value.replace(/\D/g, '') + digit).length;
                        upperLengths = [16];
                        if (card) {
                            upperLengths = card.length;
                        }
                        if (maxLength) {
                            upperLengths = upperLengths.filter(function(x) {
                                return x <= maxLength;
                            });
                        }
                        for (i = j = 0, len = upperLengths.length; j < len; i = ++j) {
                            upperLength = upperLengths[i];
                            if (length >= upperLength && upperLengths[i + 1]) {
                                continue;
                            }
                            if (length >= upperLength) {
                                return;
                            }
                        }
                        if (hasTextSelected(target)) {
                            return;
                        }
                        if (card && card.type === 'amex') {
                            re = /^(\d{4}|\d{4}\s\d{6})$/;
                        } else {
                            re = /(?:^|\s)(\d{4})$/;
                        }
                        if (re.test(value)) {
                            e.preventDefault();
                            QJ.val(target, value + ' ' + digit);
                            return QJ.trigger(target, 'change');
                        }
                    };
                };
                formatBackCardNumber = function(e) {
                    var target, value;
                    target = e.target;
                    value = QJ.val(target);
                    if (e.meta) {
                        return;
                    }
                    if (e.which !== 8) {
                        return;
                    }
                    if (hasTextSelected(target)) {
                        return;
                    }
                    if (/\d\s$/.test(value)) {
                        e.preventDefault();
                        QJ.val(target, value.replace(/\d\s$/, ''));
                        return QJ.trigger(target, 'change');
                    } else if (/\s\d?$/.test(value)) {
                        e.preventDefault();
                        QJ.val(target, value.replace(/\s\d?$/, ''));
                        return QJ.trigger(target, 'change');
                    }
                };
                formatExpiry = function(e) {
                    var digit, target, val;
                    digit = String.fromCharCode(e.which);
                    if (!/^\d+$/.test(digit)) {
                        return;
                    }
                    target = e.target;
                    val = QJ.val(target) + digit;
                    if (/^\d$/.test(val) && (val !== '0' && val !== '1')) {
                        e.preventDefault();
                        QJ.val(target, "0" + val + " / ");
                        return QJ.trigger(target, 'change');
                    } else if (/^\d\d$/.test(val)) {
                        e.preventDefault();
                        QJ.val(target, val + " / ");
                        return QJ.trigger(target, 'change');
                    }
                };
                formatMonthExpiry = function(e) {
                    var digit, target, val;
                    digit = String.fromCharCode(e.which);
                    if (!/^\d+$/.test(digit)) {
                        return;
                    }
                    target = e.target;
                    val = QJ.val(target) + digit;
                    if (/^\d$/.test(val) && (val !== '0' && val !== '1')) {
                        e.preventDefault();
                        QJ.val(target, "0" + val);
                        return QJ.trigger(target, 'change');
                    } else if (/^\d\d$/.test(val)) {
                        e.preventDefault();
                        QJ.val(target, "" + val);
                        return QJ.trigger(target, 'change');
                    }
                };
                formatForwardExpiry = function(e) {
                    var digit, target, val;
                    digit = String.fromCharCode(e.which);
                    if (!/^\d+$/.test(digit)) {
                        return;
                    }
                    target = e.target;
                    val = QJ.val(target);
                    if (/^\d\d$/.test(val)) {
                        QJ.val(target, val + " / ");
                        return QJ.trigger(target, 'change');
                    }
                };
                formatForwardSlash = function(e) {
                    var slash, target, val;
                    slash = String.fromCharCode(e.which);
                    if (slash !== '/') {
                        return;
                    }
                    target = e.target;
                    val = QJ.val(target);
                    if (/^\d$/.test(val) && val !== '0') {
                        QJ.val(target, "0" + val + " / ");
                        return QJ.trigger(target, 'change');
                    }
                };
                formatBackExpiry = function(e) {
                    var target, value;
                    if (e.metaKey) {
                        return;
                    }
                    target = e.target;
                    value = QJ.val(target);
                    if (e.which !== 8) {
                        return;
                    }
                    if (hasTextSelected(target)) {
                        return;
                    }
                    if (/\d(\s|\/)+$/.test(value)) {
                        e.preventDefault();
                        QJ.val(target, value.replace(/\d(\s|\/)*$/, ''));
                        return QJ.trigger(target, 'change');
                    } else if (/\s\/\s?\d?$/.test(value)) {
                        e.preventDefault();
                        QJ.val(target, value.replace(/\s\/\s?\d?$/, ''));
                        return QJ.trigger(target, 'change');
                    }
                };
                restrictNumeric = function(e) {
                    var input;
                    if (e.metaKey || e.ctrlKey) {
                        return true;
                    }
                    if (e.which === 32) {
                        return e.preventDefault();
                    }
                    if (e.which === 0) {
                        return true;
                    }
                    if (e.which < 33) {
                        return true;
                    }
                    input = String.fromCharCode(e.which);
                    if (!/[\d\s]/.test(input)) {
                        return e.preventDefault();
                    }
                };
                restrictCardNumber = function(maxLength) {
                    return function(e) {
                        var card, digit, length, target, value;
                        target = e.target;
                        digit = String.fromCharCode(e.which);
                        if (!/^\d+$/.test(digit)) {
                            return;
                        }
                        if (hasTextSelected(target)) {
                            return;
                        }
                        value = (QJ.val(target) + digit).replace(/\D/g, '');
                        card = cardFromNumber(value);
                        length = 16;
                        if (card) {
                            length = card.length[card.length.length - 1];
                        }
                        if (maxLength) {
                            length = Math.min(length, maxLength);
                        }
                        if (!(value.length <= length)) {
                            return e.preventDefault();
                        }
                    };
                };
                restrictExpiry = function(e, length) {
                    var digit, target, value;
                    target = e.target;
                    digit = String.fromCharCode(e.which);
                    if (!/^\d+$/.test(digit)) {
                        return;
                    }
                    if (hasTextSelected(target)) {
                        return;
                    }
                    value = QJ.val(target) + digit;
                    value = value.replace(/\D/g, '');
                    if (value.length > length) {
                        return e.preventDefault();
                    }
                };
                restrictCombinedExpiry = function(e) {
                    return restrictExpiry(e, 6);
                };
                restrictMonthExpiry = function(e) {
                    return restrictExpiry(e, 2);
                };
                restrictYearExpiry = function(e) {
                    return restrictExpiry(e, 4);
                };
                restrictCVC = function(e) {
                    var digit, target, val;
                    target = e.target;
                    digit = String.fromCharCode(e.which);
                    if (!/^\d+$/.test(digit)) {
                        return;
                    }
                    if (hasTextSelected(target)) {
                        return;
                    }
                    val = QJ.val(target) + digit;
                    if (!(val.length <= 4)) {
                        return e.preventDefault();
                    }
                };
                setCardType = function(e) {
                    var allTypes, card, cardType, target, val;
                    target = e.target;
                    val = QJ.val(target);
                    cardType = Payment.fns.cardType(val) || 'unknown';
                    if (!QJ.hasClass(target, cardType)) {
                        allTypes = (function() {
                            var j, len, results;
                            results = [];
                            for (j = 0, len = cards.length; j < len; j++) {
                                card = cards[j];
                                results.push(card.type);
                            }
                            return results;
                        })();
                        QJ.removeClass(target, 'unknown');
                        QJ.removeClass(target, allTypes.join(' '));
                        QJ.addClass(target, cardType);
                        QJ.toggleClass(target, 'identified', cardType !== 'unknown');
                        return QJ.trigger(target, 'payment.cardType', cardType);
                    }
                };
                Payment = (function() {
                    function Payment() {}
                    Payment.fns = {
                        cardExpiryVal: function(value) {
                            var month, prefix, ref, year;
                            value = value.replace(/\s/g, '');
                            ref = value.split('/', 2), month = ref[0], year = ref[1];
                            if ((year != null ? year.length : void 0) === 2 && /^\d+$/.test(year)) {
                                prefix = (new Date).getFullYear();
                                prefix = prefix.toString().slice(0, 2);
                                year = prefix + year;
                            }
                            month = parseInt(month, 10);
                            year = parseInt(year, 10);
                            return {
                                month: month,
                                year: year
                            };
                        },
                        validateCardNumber: function(num) {
                            var card, ref;
                            num = (num + '').replace(/\s+|-/g, '');
                            if (!/^\d+$/.test(num)) {
                                return false;
                            }
                            card = cardFromNumber(num);
                            if (!card) {
                                return false;
                            }
                            return (ref = num.length, indexOf.call(card.length, ref) >= 0) && (card.luhn === false || luhnCheck(num));
                        },
                        validateCardExpiry: function(month, year) {
                            var currentTime, expiry, prefix, ref, ref1;
                            if (typeof month === 'object' && 'month' in month) {
                                ref = month, month = ref.month, year = ref.year;
                            } else if (typeof month === 'string' && indexOf.call(month, '/') >= 0) {
                                ref1 = Payment.fns.cardExpiryVal(month), month = ref1.month, year = ref1.year;
                            }
                            if (!(month && year)) {
                                return false;
                            }
                            month = QJ.trim(month);
                            year = QJ.trim(year);
                            if (!/^\d+$/.test(month)) {
                                return false;
                            }
                            if (!/^\d+$/.test(year)) {
                                return false;
                            }
                            month = parseInt(month, 10);
                            if (!(month && month <= 12)) {
                                return false;
                            }
                            if (year.length === 2) {
                                prefix = (new Date).getFullYear();
                                prefix = prefix.toString().slice(0, 2);
                                year = prefix + year;
                            }
                            expiry = new Date(year, month);
                            currentTime = new Date;
                            expiry.setMonth(expiry.getMonth() - 1);
                            expiry.setMonth(expiry.getMonth() + 1, 1);
                            return expiry > currentTime;
                        },
                        validateCardCVC: function(cvc, type) {
                            var ref, ref1;
                            cvc = QJ.trim(cvc);
                            if (!/^\d+$/.test(cvc)) {
                                return false;
                            }
                            if (type && cardFromType(type)) {
                                return ref = cvc.length, indexOf.call((ref1 = cardFromType(type)) != null ? ref1.cvcLength : void 0, ref) >= 0;
                            } else {
                                return cvc.length >= 3 && cvc.length <= 4;
                            }
                        },
                        cardType: function(num) {
                            var ref;
                            if (!num) {
                                return null;
                            }
                            return ((ref = cardFromNumber(num)) != null ? ref.type : void 0) || null;
                        },
                        formatCardNumber: function(num) {
                            var card, groups, ref, upperLength;
                            card = cardFromNumber(num);
                            if (!card) {
                                return num;
                            }
                            upperLength = card.length[card.length.length - 1];
                            num = num.replace(/\D/g, '');
                            num = num.slice(0, upperLength);
                            if (card.format.global) {
                                return (ref = num.match(card.format)) != null ? ref.join(' ') : void 0;
                            } else {
                                groups = card.format.exec(num);
                                if (groups == null) {
                                    return;
                                }
                                groups.shift();
                                groups = groups.filter(function(n) {
                                    return n;
                                });
                                return groups.join(' ');
                            }
                        }
                    };
                    Payment.restrictNumeric = function(el) {
                        return QJ.on(el, 'keypress', restrictNumeric);
                    };
                    Payment.cardExpiryVal = function(el) {
                        return Payment.fns.cardExpiryVal(QJ.val(el));
                    };
                    Payment.formatCardCVC = function(el) {
                        Payment.restrictNumeric(el);
                        QJ.on(el, 'keypress', restrictCVC);
                        return el;
                    };
                    Payment.formatCardExpiry = function(el) {
                        var month, year;
                        Payment.restrictNumeric(el);
                        if (el.length && el.length === 2) {
                            month = el[0], year = el[1];
                            this.formatCardExpiryMultiple(month, year);
                        } else {
                            QJ.on(el, 'keypress', restrictCombinedExpiry);
                            QJ.on(el, 'keypress', formatExpiry);
                            QJ.on(el, 'keypress', formatForwardSlash);
                            QJ.on(el, 'keypress', formatForwardExpiry);
                            QJ.on(el, 'keydown', formatBackExpiry);
                        }
                        return el;
                    };
                    Payment.formatCardExpiryMultiple = function(month, year) {
                        QJ.on(month, 'keypress', restrictMonthExpiry);
                        QJ.on(month, 'keypress', formatMonthExpiry);
                        return QJ.on(year, 'keypress', restrictYearExpiry);
                    };
                    Payment.formatCardNumber = function(el, maxLength) {
                        Payment.restrictNumeric(el);
                        QJ.on(el, 'keypress', restrictCardNumber(maxLength));
                        QJ.on(el, 'keypress', formatCardNumber(maxLength));
                        QJ.on(el, 'keydown', formatBackCardNumber);
                        QJ.on(el, 'keyup blur', setCardType);
                        QJ.on(el, 'paste', reFormatCardNumber);
                        QJ.on(el, 'input', reFormatCardNumber);
                        return el;
                    };
                    Payment.getCardArray = function() {
                        return cards;
                    };
                    Payment.setCardArray = function(cardArray) {
                        cards = cardArray;
                        return true;
                    };
                    Payment.addToCardArray = function(cardObject) {
                        return cards.push(cardObject);
                    };
                    Payment.removeFromCardArray = function(type) {
                        var key, value;
                        for (key in cards) {
                            value = cards[key];
                            if (value.type === type) {
                                cards.splice(key, 1);
                            }
                        }
                        return true;
                    };
                    return Payment;
                })();
                module.exports = Payment;
                global.Payment = Payment;
            }).call(this);
        }.call(exports, (function() {
            return this;
        }())))
    }), (function(module, exports) {
        (function() {
            var QJ, rreturn, rtrim;
            QJ = function(selector) {
                if (QJ.isDOMElement(selector)) {
                    return selector;
                }
                return document.querySelectorAll(selector);
            };
            QJ.isDOMElement = function(el) {
                return el && (el.nodeName != null);
            };
            rtrim = /^[\s\uFEFF\xA0]+|[\s\uFEFF\xA0]+$/g;
            QJ.trim = function(text) {
                if (text === null) {
                    return "";
                } else {
                    return (text + "").replace(rtrim, "");
                }
            };
            rreturn = /\r/g;
            QJ.val = function(el, val) {
                var ret;
                if (arguments.length > 1) {
                    return el.value = val;
                } else {
                    ret = el.value;
                    if (typeof ret === "string") {
                        return ret.replace(rreturn, "");
                    } else {
                        if (ret === null) {
                            return "";
                        } else {
                            return ret;
                        }
                    }
                }
            };
            QJ.preventDefault = function(eventObject) {
                if (typeof eventObject.preventDefault === "function") {
                    eventObject.preventDefault();
                    return;
                }
                eventObject.returnValue = false;
                return false;
            };
            QJ.normalizeEvent = function(e) {
                var original;
                original = e;
                e = {
                    which: original.which != null ? original.which : void 0,
                    target: original.target || original.srcElement,
                    preventDefault: function() {
                        return QJ.preventDefault(original);
                    },
                    originalEvent: original,
                    data: original.data || original.detail
                };
                if (e.which == null) {
                    e.which = original.charCode != null ? original.charCode : original.keyCode;
                }
                return e;
            };
            QJ.on = function(element, eventName, callback) {
                var el, i, j, len, len1, multEventName, originalCallback, ref;
                if (element.length) {
                    for (i = 0, len = element.length; i < len; i++) {
                        el = element[i];
                        QJ.on(el, eventName, callback);
                    }
                    return;
                }
                if (eventName.match(" ")) {
                    ref = eventName.split(" ");
                    for (j = 0, len1 = ref.length; j < len1; j++) {
                        multEventName = ref[j];
                        QJ.on(element, multEventName, callback);
                    }
                    return;
                }
                originalCallback = callback;
                callback = function(e) {
                    e = QJ.normalizeEvent(e);
                    return originalCallback(e);
                };
                if (element.addEventListener) {
                    return element.addEventListener(eventName, callback, false);
                }
                if (element.attachEvent) {
                    eventName = "on" + eventName;
                    return element.attachEvent(eventName, callback);
                }
                element['on' + eventName] = callback;
            };
            QJ.addClass = function(el, className) {
                var e;
                if (el.length) {
                    return (function() {
                        var i, len, results;
                        results = [];
                        for (i = 0, len = el.length; i < len; i++) {
                            e = el[i];
                            results.push(QJ.addClass(e, className));
                        }
                        return results;
                    })();
                }
                if (el.classList) {
                    return el.classList.add(className);
                } else {
                    return el.className += ' ' + className;
                }
            };
            QJ.hasClass = function(el, className) {
                var e, hasClass, i, len;
                if (el.length) {
                    hasClass = true;
                    for (i = 0, len = el.length; i < len; i++) {
                        e = el[i];
                        hasClass = hasClass && QJ.hasClass(e, className);
                    }
                    return hasClass;
                }
                if (el.classList) {
                    return el.classList.contains(className);
                } else {
                    return new RegExp('(^| )' + className + '( |$)', 'gi').test(el.className);
                }
            };
            QJ.removeClass = function(el, className) {
                var cls, e, i, len, ref, results;
                if (el.length) {
                    return (function() {
                        var i, len, results;
                        results = [];
                        for (i = 0, len = el.length; i < len; i++) {
                            e = el[i];
                            results.push(QJ.removeClass(e, className));
                        }
                        return results;
                    })();
                }
                if (el.classList) {
                    ref = className.split(' ');
                    results = [];
                    for (i = 0, len = ref.length; i < len; i++) {
                        cls = ref[i];
                        results.push(el.classList.remove(cls));
                    }
                    return results;
                } else {
                    return el.className = el.className.replace(new RegExp('(^|\\b)' + className.split(' ').join('|') + '(\\b|$)', 'gi'), ' ');
                }
            };
            QJ.toggleClass = function(el, className, bool) {
                var e;
                if (el.length) {
                    return (function() {
                        var i, len, results;
                        results = [];
                        for (i = 0, len = el.length; i < len; i++) {
                            e = el[i];
                            results.push(QJ.toggleClass(e, className, bool));
                        }
                        return results;
                    })();
                }
                if (bool) {
                    if (!QJ.hasClass(el, className)) {
                        return QJ.addClass(el, className);
                    }
                } else {
                    return QJ.removeClass(el, className);
                }
            };
            QJ.append = function(el, toAppend) {
                var e;
                if (el.length) {
                    return (function() {
                        var i, len, results;
                        results = [];
                        for (i = 0, len = el.length; i < len; i++) {
                            e = el[i];
                            results.push(QJ.append(e, toAppend));
                        }
                        return results;
                    })();
                }
                return el.insertAdjacentHTML('beforeend', toAppend);
            };
            QJ.find = function(el, selector) {
                if (el instanceof NodeList || el instanceof Array) {
                    el = el[0];
                }
                return el.querySelectorAll(selector);
            };
            QJ.trigger = function(el, name, data) {
                var e, error, ev;
                try {
                    ev = new CustomEvent(name, {
                        detail: data
                    });
                } catch (error) {
                    e = error;
                    ev = document.createEvent('CustomEvent');
                    if (ev.initCustomEvent) {
                        ev.initCustomEvent(name, true, true, data);
                    } else {
                        ev.initEvent(name, true, true, data);
                    }
                }
                return el.dispatchEvent(ev);
            };
            module.exports = QJ;
        }).call(this);
    }), (function(module, exports, __webpack_require__) {
        'use strict';
        module.exports = __webpack_require__(10);
    }), (function(module, exports, __webpack_require__) {
        'use strict';
        /*!
         * node.extend
         * Copyright 2011, John Resig
         * Dual licensed under the MIT or GPL Version 2 licenses.
         * http://jquery.org/license
         *
         * @fileoverview
         * Port of jQuery.extend that actually works on node.js
         */
        var is = __webpack_require__(11);
        var extend = function extend() {
            var target = arguments[0] || {};
            var i = 1;
            var length = arguments.length;
            var deep = false;
            var options, name, src, copy, copyIsArray, clone;
            if (typeof target === 'boolean') {
                deep = target;
                target = arguments[1] || {};
                i = 2;
            }
            if (typeof target !== 'object' && !is.fn(target)) {
                target = {};
            }
            for (; i < length; i++) {
                options = arguments[i];
                if (options != null) {
                    if (typeof options === 'string') {
                        options = options.split('');
                    }
                    for (name in options) {
                        src = target[name];
                        copy = options[name];
                        if (target === copy) {
                            continue;
                        }
                        if (deep && copy && (is.hash(copy) || (copyIsArray = is.array(copy)))) {
                            if (copyIsArray) {
                                copyIsArray = false;
                                clone = src && is.array(src) ? src : [];
                            } else {
                                clone = src && is.hash(src) ? src : {};
                            }
                            target[name] = extend(deep, clone, copy);
                        } else if (typeof copy !== 'undefined') {
                            target[name] = copy;
                        }
                    }
                }
            }
            return target;
        };
        extend.version = '1.1.3';
        module.exports = extend;
    }), (function(module, exports) {
        'use strict';
        var objProto = Object.prototype;
        var owns = objProto.hasOwnProperty;
        var toStr = objProto.toString;
        var symbolValueOf;
        if (typeof Symbol === 'function') {
            symbolValueOf = Symbol.prototype.valueOf;
        }
        var isActualNaN = function(value) {
            return value !== value;
        };
        var NON_HOST_TYPES = {
            'boolean': 1,
            number: 1,
            string: 1,
            undefined: 1
        };
        var base64Regex = /^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$/;
        var hexRegex = /^[A-Fa-f0-9]+$/;
        var is = {};
        is.a = is.type = function(value, type) {
            return typeof value === type;
        };
        is.defined = function(value) {
            return typeof value !== 'undefined';
        };
        is.empty = function(value) {
            var type = toStr.call(value);
            var key;
            if (type === '[object Array]' || type === '[object Arguments]' || type === '[object String]') {
                return value.length === 0;
            }
            if (type === '[object Object]') {
                for (key in value) {
                    if (owns.call(value, key)) {
                        return false;
                    }
                }
                return true;
            }
            return !value;
        };
        is.equal = function equal(value, other) {
            if (value === other) {
                return true;
            }
            var type = toStr.call(value);
            var key;
            if (type !== toStr.call(other)) {
                return false;
            }
            if (type === '[object Object]') {
                for (key in value) {
                    if (!is.equal(value[key], other[key]) || !(key in other)) {
                        return false;
                    }
                }
                for (key in other) {
                    if (!is.equal(value[key], other[key]) || !(key in value)) {
                        return false;
                    }
                }
                return true;
            }
            if (type === '[object Array]') {
                key = value.length;
                if (key !== other.length) {
                    return false;
                }
                while (key--) {
                    if (!is.equal(value[key], other[key])) {
                        return false;
                    }
                }
                return true;
            }
            if (type === '[object Function]') {
                return value.prototype === other.prototype;
            }
            if (type === '[object Date]') {
                return value.getTime() === other.getTime();
            }
            return false;
        };
        is.hosted = function(value, host) {
            var type = typeof host[value];
            return type === 'object' ? !!host[value] : !NON_HOST_TYPES[type];
        };
        is.instance = is['instanceof'] = function(value, constructor) {
            return value instanceof constructor;
        };
        is.nil = is['null'] = function(value) {
            return value === null;
        };
        is.undef = is.undefined = function(value) {
            return typeof value === 'undefined';
        };
        is.args = is.arguments = function(value) {
            var isStandardArguments = toStr.call(value) === '[object Arguments]';
            var isOldArguments = !is.array(value) && is.arraylike(value) && is.object(value) && is.fn(value.callee);
            return isStandardArguments || isOldArguments;
        };
        is.array = Array.isArray || function(value) {
            return toStr.call(value) === '[object Array]';
        };
        is.args.empty = function(value) {
            return is.args(value) && value.length === 0;
        };
        is.array.empty = function(value) {
            return is.array(value) && value.length === 0;
        };
        is.arraylike = function(value) {
            return !!value && !is.bool(value) && owns.call(value, 'length') && isFinite(value.length) && is.number(value.length) && value.length >= 0;
        };
        is.bool = is['boolean'] = function(value) {
            return toStr.call(value) === '[object Boolean]';
        };
        is['false'] = function(value) {
            return is.bool(value) && Boolean(Number(value)) === false;
        };
        is['true'] = function(value) {
            return is.bool(value) && Boolean(Number(value)) === true;
        };
        is.date = function(value) {
            return toStr.call(value) === '[object Date]';
        };
        is.date.valid = function(value) {
            return is.date(value) && !isNaN(Number(value));
        };
        is.element = function(value) {
            return value !== undefined && typeof HTMLElement !== 'undefined' && value instanceof HTMLElement && value.nodeType === 1;
        };
        is.error = function(value) {
            return toStr.call(value) === '[object Error]';
        };
        is.fn = is['function'] = function(value) {
            var isAlert = typeof window !== 'undefined' && value === window.alert;
            if (isAlert) {
                return true;
            }
            var str = toStr.call(value);
            return str === '[object Function]' || str === '[object GeneratorFunction]' || str === '[object AsyncFunction]';
        };
        is.number = function(value) {
            return toStr.call(value) === '[object Number]';
        };
        is.infinite = function(value) {
            return value === Infinity || value === -Infinity;
        };
        is.decimal = function(value) {
            return is.number(value) && !isActualNaN(value) && !is.infinite(value) && value % 1 !== 0;
        };
        is.divisibleBy = function(value, n) {
            var isDividendInfinite = is.infinite(value);
            var isDivisorInfinite = is.infinite(n);
            var isNonZeroNumber = is.number(value) && !isActualNaN(value) && is.number(n) && !isActualNaN(n) && n !== 0;
            return isDividendInfinite || isDivisorInfinite || (isNonZeroNumber && value % n === 0);
        };
        is.integer = is['int'] = function(value) {
            return is.number(value) && !isActualNaN(value) && value % 1 === 0;
        };
        is.maximum = function(value, others) {
            if (isActualNaN(value)) {
                throw new TypeError('NaN is not a valid value');
            } else if (!is.arraylike(others)) {
                throw new TypeError('second argument must be array-like');
            }
            var len = others.length;
            while (--len >= 0) {
                if (value < others[len]) {
                    return false;
                }
            }
            return true;
        };
        is.minimum = function(value, others) {
            if (isActualNaN(value)) {
                throw new TypeError('NaN is not a valid value');
            } else if (!is.arraylike(others)) {
                throw new TypeError('second argument must be array-like');
            }
            var len = others.length;
            while (--len >= 0) {
                if (value > others[len]) {
                    return false;
                }
            }
            return true;
        };
        is.nan = function(value) {
            return !is.number(value) || value !== value;
        };
        is.even = function(value) {
            return is.infinite(value) || (is.number(value) && value === value && value % 2 === 0);
        };
        is.odd = function(value) {
            return is.infinite(value) || (is.number(value) && value === value && value % 2 !== 0);
        };
        is.ge = function(value, other) {
            if (isActualNaN(value) || isActualNaN(other)) {
                throw new TypeError('NaN is not a valid value');
            }
            return !is.infinite(value) && !is.infinite(other) && value >= other;
        };
        is.gt = function(value, other) {
            if (isActualNaN(value) || isActualNaN(other)) {
                throw new TypeError('NaN is not a valid value');
            }
            return !is.infinite(value) && !is.infinite(other) && value > other;
        };
        is.le = function(value, other) {
            if (isActualNaN(value) || isActualNaN(other)) {
                throw new TypeError('NaN is not a valid value');
            }
            return !is.infinite(value) && !is.infinite(other) && value <= other;
        };
        is.lt = function(value, other) {
            if (isActualNaN(value) || isActualNaN(other)) {
                throw new TypeError('NaN is not a valid value');
            }
            return !is.infinite(value) && !is.infinite(other) && value < other;
        };
        is.within = function(value, start, finish) {
            if (isActualNaN(value) || isActualNaN(start) || isActualNaN(finish)) {
                throw new TypeError('NaN is not a valid value');
            } else if (!is.number(value) || !is.number(start) || !is.number(finish)) {
                throw new TypeError('all arguments must be numbers');
            }
            var isAnyInfinite = is.infinite(value) || is.infinite(start) || is.infinite(finish);
            return isAnyInfinite || (value >= start && value <= finish);
        };
        is.object = function(value) {
            return toStr.call(value) === '[object Object]';
        };
        is.primitive = function isPrimitive(value) {
            if (!value) {
                return true;
            }
            if (typeof value === 'object' || is.object(value) || is.fn(value) || is.array(value)) {
                return false;
            }
            return true;
        };
        is.hash = function(value) {
            return is.object(value) && value.constructor === Object && !value.nodeType && !value.setInterval;
        };
        is.regexp = function(value) {
            return toStr.call(value) === '[object RegExp]';
        };
        is.string = function(value) {
            return toStr.call(value) === '[object String]';
        };
        is.base64 = function(value) {
            return is.string(value) && (!value.length || base64Regex.test(value));
        };
        is.hex = function(value) {
            return is.string(value) && (!value.length || hexRegex.test(value));
        };
        is.symbol = function(value) {
            return typeof Symbol === 'function' && toStr.call(value) === '[object Symbol]' && typeof symbolValueOf.call(value) === 'symbol';
        };
        module.exports = is;
    }), (function(module, exports) {
        module.exports = jQuery;
    })]);
