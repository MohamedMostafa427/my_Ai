;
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
/*! sprintf-js v1.1.2 | Copyright (c) 2007-present, Alexandru Mărășteanu <[REDACTED-EMAIL]> | BSD-3-Clause */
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
window.EventBus = new Vue();
if ('moment' in window) {
    moment.locale(window.user.lang, {
        months: [window.globalLangs._LANGUAGES_DATE_MONTH_JANUARY_, window.globalLangs._LANGUAGES_DATE_MONTH_FEBRUARY_, window.globalLangs._LANGUAGES_DATE_MONTH_MARCH_, window.globalLangs._LANGUAGES_DATE_MONTH_APRIL_, window.globalLangs._LANGUAGES_DATE_MONTH_MAY_, window.globalLangs._LANGUAGES_DATE_MONTH_JUNE_, window.globalLangs._LANGUAGES_DATE_MONTH_JULY_, window.globalLangs._LANGUAGES_DATE_MONTH_AUGUST_, window.globalLangs._LANGUAGES_DATE_MONTH_SEPTEMBER_, window.globalLangs._LANGUAGES_DATE_MONTH_OCTOBER_, window.globalLangs._LANGUAGES_DATE_MONTH_NOVEMBER_, window.globalLangs._LANGUAGES_DATE_MONTH_DECEMBER_],
        monthsShort: [window.globalLangs._LANGUAGES_DATE_MONTH_JANUARY_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_FEBRUARY_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_MARCH_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_APRIL_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_MAY_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_JUNE_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_JULY_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_AUGUST_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_SEPTEMBER_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_OCTOBER_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_NOVEMBER_SHORT_, window.globalLangs._LANGUAGES_DATE_MONTH_DECEMBER_SHORT_],
        weekdays: [window.globalLangs._LANGUAGES_DATE_DAY_MONDAY_, window.globalLangs._LANGUAGES_DATE_DAY_TUESDAY_, window.globalLangs._LANGUAGES_DATE_DAY_WEDNESDAY_, window.globalLangs._LANGUAGES_DATE_DAY_THURSDAY_, window.globalLangs._LANGUAGES_DATE_DAY_FRIDAY_, window.globalLangs._LANGUAGES_DATE_DAY_SATURDAY_, window.globalLangs._LANGUAGES_DATE_DAY_SUNDAY_],
        weekdaysShort: [window.globalLangs._LANGUAGES_DATE_DAY_MONDAY_SHORT_, window.globalLangs._LANGUAGES_DATE_DAY_TUESDAY_SHORT_, window.globalLangs._LANGUAGES_DATE_DAY_WEDNESDAY_SHORT_, window.globalLangs._LANGUAGES_DATE_DAY_THURSDAY_SHORT_, window.globalLangs._LANGUAGES_DATE_DAY_FRIDAY_SHORT_, window.globalLangs._LANGUAGES_DATE_DAY_SATURDAY_SHORT_, window.globalLangs._LANGUAGES_DATE_DAY_SUNDAY_SHORT_],
        relativeTime: {
            future: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_FUTURE_,
            past: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_PAST_,
            s: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_SECOND_,
            ss: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_SECONDS_,
            m: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_MINUTE_,
            mm: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_MINUTES_,
            h: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_HOUR_,
            hh: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_HOURS_,
            d: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_DAY_,
            dd: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_DAYS_,
            w: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_WEEK_,
            ww: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_WEEKS_,
            M: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_MONTH_,
            MM: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_MONTHS_,
            y: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_YEAR_,
            yy: window.globalLangs._LANGUAGES_HUMAN_READABLE_RELATIVE_DATE_YEARS_
        }
    });
}
Vue.filter('upper', function(value) {
    return value.toUpperCase();
});
Vue.filter('lower', function(value) {
    return value.toLowerCase();
});
Vue.filter('hdate', value => {
    return new Date(value * 1000).toLocaleDateString();
});
Vue.filter('hdatetime', value => {
    return moment(value * 1000).format("DD/MM/YYYY HH:mm:ss");
});
Vue.filter('fromNow', value => {
    return moment(value * 1000).fromNow();
});
Vue.filter('date_format', function(value, format = null) {
    if (null === format) {
        return new Date(value * 1000).toLocaleString();
    }
    return moment(value * 1000).format(format);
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
Vue.filter('currency_convert', function(value, canFormat = true, decimal = 2) {
    const convertedValue = (parseFloat(value) * window.user.currency.rate).toFixed(decimal);
    if (!canFormat) {
        return convertedValue;
    }
    return Vue.filter('currency_format')(convertedValue, decimal);
});
Vue.filter('currency_format', function(value, decimal = 2) {
    return sprintf(window.user.currency.format, parseFloat(value).toFixed(decimal)).replace('.00', '');
});
Vue.filter('decode_htmlentities', function(encodedString) {
    var textArea = document.createElement('textarea');
    textArea.innerHTML = encodedString;
    var find = '&lt;br /&gt;';
    var regexp = new RegExp(find, 'g');
    textArea.innerHTML = textArea.innerHTML.replace(regexp, '');
    return textArea.innerHTML;
});
Vue.filter('product_url', function(product) {
    return '/' + window.user.lang + '/' + (product.prod_id || product.product_id) + '-' + product.seo_name + '/';
});
Vue.filter('product_cover_url', function(productId, size, timestamp) {
    return window.URLS['CDN'].replace('{ id }', Math.floor(Math.random() * 3) + 1) +
        `images/products/${productId}/${size}/${productId}-cover.jpg?v=${timestamp}`;
});
Vue.directive('uppercase', function(el, binding) {
    el.addEventListener('input', function() {
        this.value = el.value.toUpperCase();
    });
});
Vue.directive('decode-htmlentities', function(el, encodedString) {
    var textArea = document.createElement('textarea');
    textArea.innerHTML = encodedString.value;
    el.value = textArea.innerHTML;
});
var Mixins = {
    resettable: {
        methods: {
            resetData(fields = null) {
                if (fields) {
                    if (typeof fields === 'string')
                        fields = [fields];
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
                    if (left[attributeName] == null || right[attributeName] == null)
                        return -1;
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
                if (obj1Keys.length !== obj2Keys.length)
                    return false;
                for (let objKey of obj1Keys) {
                    if (obj1[objKey] !== obj2[objKey])
                        return false;
                }
                return true;
            },
            isObjectEmpty(obj) {
                if (obj instanceof Object)
                    return Object.keys(obj).length === 0;
            }
        }
    },
    strings: {
        methods: {
            isStringEmpty(string) {
                string = String(string);
                return string === undefined || string === null || string.trim() === '';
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
                const twitterUrl = 'https://twitter.com/intent/tweet?' +
                    'text=' + encodeURIComponent(text.length > 278 ? text.substr(0, 277) + '...' : text) +
                    '&url=' + encodeURIComponent(url);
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
                        alert('There was an error copying the code.');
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
            productIconByPlatform(product, canNormalizeMultiplePlatformsProducts = true) {
                if (canNormalizeMultiplePlatformsProducts) {
                    if (product.platforms.includes('Xbox serie X S')) {
                        return 'xbox-serie-x-s';
                    } else if (product.platforms.includes('Xbox One')) {
                        return 'xbox-one';
                    } else if (product.platforms.includes('Xbox 360')) {
                        return 'xbox-360';
                    } else if (product.platforms.includes('Switch')) {
                        return 'switch';
                    }
                }
                return product.type.toLowerCase().replace(/\s|\./g, '-');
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
        }
    },
    mounted: function() {
        const vm = this;
        let data = {
            data: this.options,
            width: 'style'
        };
        if (!this.searchable) {
            data['minimumResultsForSearch'] = -1;
        }
        $(this.$el).select2(data).val(this.normalize(this.value)).trigger('change').on('change', function() {
            vm.$emit('input', vm.denormalize(this.value));
        }).maximizeSelect2Height({
            cushion: 40
        });
    },
    watch: {
        value: function(value) {
            $(this.$el).val(this.normalize(value)).trigger('change');
            this.$emit('change', value);
        },
        options: function(options) {
            $(this.$el).empty().select2({
                data: options
            });
        }
    },
    destroyed: function() {
        $(this.$el).off().select2('destroy');
    },
    methods: {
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
    },
    template: '<select' +
        ' :id="id"' +
        ' :class="[\'selectable2 manual\', { \'searchable\': searchable }]"' +
        '>' +
        '<slot></slot>' +
        '</select>',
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
                    REFUND_REVERSED: 21
                })
            }
        }
    }
};;
! function(t, e, n, o) {
    "use strict";

    function i(t, e) {
        var o, i, a, s = [],
            r = 0;
        t && t.isDefaultPrevented() || (t.preventDefault(), e = e || {}, t && t.data && (e = h(t.data.options, e)), o = e.$target || n(t.currentTarget).trigger("blur"), (a = n.fancybox.getInstance()) && a.$trigger && a.$trigger.is(o) || (e.selector ? s = n(e.selector) : (i = o.attr("data-fancybox") || "", i ? (s = t.data ? t.data.items : [], s = s.length ? s.filter('[data-fancybox="' + i + '"]') : n('[data-fancybox="' + i + '"]')) : s = [o]), r = n(s).index(o), r < 0 && (r = 0), a = n.fancybox.open(s, e, r), a.$trigger = o))
    }
    if (t.console = t.console || {
            info: function(t) {}
        }, n) {
        if (n.fn.fancybox) return void console.info("fancyBox already initialized");
        var a = {
                closeExisting: !1,
                loop: !1,
                gutter: 50,
                keyboard: !0,
                preventCaptionOverlap: !0,
                arrows: !0,
                infobar: !0,
                smallBtn: "auto",
                toolbar: "auto",
                buttons: ["zoom", "slideShow", "thumbs", "close"],
                idleTime: 3,
                protect: !1,
                modal: !1,
                image: {
                    preload: !1
                },
                ajax: {
                    settings: {
                        data: {
                            fancybox: !0
                        }
                    }
                },
                iframe: {
                    tpl: '<iframe id="fancybox-frame{rnd}" name="fancybox-frame{rnd}" class="fancybox-iframe" allowfullscreen="allowfullscreen" allow="autoplay; fullscreen" src=""></iframe>',
                    preload: !0,
                    css: {},
                    attr: {
                        scrolling: "auto"
                    }
                },
                video: {
                    tpl: '<video class="fancybox-video" controls controlsList="nodownload" poster="{{poster}}"><source src="{{src}}" type="{{format}}" />Sorry, your browser doesn\'t support embedded videos, <a href="{{src}}">download</a> and watch with your favorite video player!</video>',
                    format: "",
                    autoStart: !0
                },
                defaultType: "image",
                animationEffect: "zoom",
                animationDuration: 366,
                zoomOpacity: "auto",
                transitionEffect: "fade",
                transitionDuration: 366,
                slideClass: "",
                baseClass: "",
                baseTpl: '<div class="fancybox-container" role="dialog" tabindex="-1"><div class="fancybox-bg"></div><div class="fancybox-inner"><div class="fancybox-infobar"><span data-fancybox-index></span>&nbsp;/&nbsp;<span data-fancybox-count></span></div><div class="fancybox-toolbar">{{buttons}}</div><div class="fancybox-navigation">{{arrows}}</div><div class="fancybox-stage"></div><div class="fancybox-caption"><div class="fancybox-caption__body"></div></div></div></div>',
                spinnerTpl: '<div class="fancybox-loading"></div>',
                errorTpl: '<div class="fancybox-error"><p>{{ERROR}}</p></div>',
                btnTpl: {
                    download: '<a download data-fancybox-download class="fancybox-button fancybox-button--download" title="{{DOWNLOAD}}" href="javascript:;"><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M18.62 17.09V19H5.38v-1.91zm-2.97-6.96L17 11.45l-5 4.87-5-4.87 1.36-1.32 2.68 2.64V5h1.92v7.77z"/></svg></a>',
                    zoom: '<button data-fancybox-zoom class="fancybox-button fancybox-button--zoom" title="{{ZOOM}}"><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M18.7 17.3l-3-3a5.9 5.9 0 0 0-.6-7.6 5.9 5.9 0 0 0-8.4 0 5.9 5.9 0 0 0 0 8.4 5.9 5.9 0 0 0 7.7.7l3 3a1 1 0 0 0 1.3 0c.4-.5.4-1 0-1.5zM8.1 13.8a4 4 0 0 1 0-5.7 4 4 0 0 1 5.7 0 4 4 0 0 1 0 5.7 4 4 0 0 1-5.7 0z"/></svg></button>',
                    close: '<button data-fancybox-close class="fancybox-button fancybox-button--close" title="{{CLOSE}}"><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M12 10.6L6.6 5.2 5.2 6.6l5.4 5.4-5.4 5.4 1.4 1.4 5.4-5.4 5.4 5.4 1.4-1.4-5.4-5.4 5.4-5.4-1.4-1.4-5.4 5.4z"/></svg></button>',
                    arrowLeft: '<button data-fancybox-prev class="fancybox-button fancybox-button--arrow_left" title="{{PREV}}"><div><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M11.28 15.7l-1.34 1.37L5 12l4.94-5.07 1.34 1.38-2.68 2.72H19v1.94H8.6z"/></svg></div></button>',
                    arrowRight: '<button data-fancybox-next class="fancybox-button fancybox-button--arrow_right" title="{{NEXT}}"><div><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M15.4 12.97l-2.68 2.72 1.34 1.38L19 12l-4.94-5.07-1.34 1.38 2.68 2.72H5v1.94z"/></svg></div></button>',
                    smallBtn: '<button type="button" data-fancybox-close class="fancybox-button fancybox-close-small" title="{{CLOSE}}"><svg xmlns="http://www.w3.org/2000/svg" version="1" viewBox="0 0 24 24"><path d="M13 12l5-5-1-1-5 5-5-5-1 1 5 5-5 5 1 1 5-5 5 5 1-1z"/></svg></button>'
                },
                parentEl: "body",
                hideScrollbar: !0,
                autoFocus: !0,
                backFocus: !0,
                trapFocus: !0,
                fullScreen: {
                    autoStart: !1
                },
                touch: {
                    vertical: !0,
                    momentum: !0
                },
                hash: null,
                media: {},
                slideShow: {
                    autoStart: !1,
                    speed: 3e3
                },
                thumbs: {
                    autoStart: !1,
                    hideOnClose: !0,
                    parentEl: ".fancybox-container",
                    axis: "y"
                },
                wheel: "auto",
                onInit: n.noop,
                beforeLoad: n.noop,
                afterLoad: n.noop,
                beforeShow: n.noop,
                afterShow: n.noop,
                beforeClose: n.noop,
                afterClose: n.noop,
                onActivate: n.noop,
                onDeactivate: n.noop,
                clickContent: function(t, e) {
                    return "image" === t.type && "zoom"
                },
                clickSlide: "close",
                clickOutside: "close",
                dblclickContent: !1,
                dblclickSlide: !1,
                dblclickOutside: !1,
                mobile: {
                    preventCaptionOverlap: !1,
                    idleTime: !1,
                    clickContent: function(t, e) {
                        return "image" === t.type && "toggleControls"
                    },
                    clickSlide: function(t, e) {
                        return "image" === t.type ? "toggleControls" : "close"
                    },
                    dblclickContent: function(t, e) {
                        return "image" === t.type && "zoom"
                    },
                    dblclickSlide: function(t, e) {
                        return "image" === t.type && "zoom"
                    }
                },
                lang: "en",
                i18n: {
                    en: {
                        CLOSE: "Close",
                        NEXT: "Next",
                        PREV: "Previous",
                        ERROR: "The requested content cannot be loaded. <br/> Please try again later.",
                        PLAY_START: "Start slideshow",
                        PLAY_STOP: "Pause slideshow",
                        FULL_SCREEN: "Full screen",
                        THUMBS: "Thumbnails",
                        DOWNLOAD: "Download",
                        SHARE: "Share",
                        ZOOM: "Zoom"
                    },
                    de: {
                        CLOSE: "Schlie&szlig;en",
                        NEXT: "Weiter",
                        PREV: "Zur&uuml;ck",
                        ERROR: "Die angeforderten Daten konnten nicht geladen werden. <br/> Bitte versuchen Sie es sp&auml;ter nochmal.",
                        PLAY_START: "Diaschau starten",
                        PLAY_STOP: "Diaschau beenden",
                        FULL_SCREEN: "Vollbild",
                        THUMBS: "Vorschaubilder",
                        DOWNLOAD: "Herunterladen",
                        SHARE: "Teilen",
                        ZOOM: "Vergr&ouml;&szlig;ern"
                    }
                }
            },
            s = n(t),
            r = n(e),
            c = 0,
            l = function(t) {
                return t && t.hasOwnProperty && t instanceof n
            },
            d = function() {
                return t.requestAnimationFrame || t.webkitRequestAnimationFrame || t.mozRequestAnimationFrame || t.oRequestAnimationFrame || function(e) {
                    return t.setTimeout(e, 1e3 / 60)
                }
            }(),
            u = function() {
                return t.cancelAnimationFrame || t.webkitCancelAnimationFrame || t.mozCancelAnimationFrame || t.oCancelAnimationFrame || function(e) {
                    t.clearTimeout(e)
                }
            }(),
            f = function() {
                var t, n = e.createElement("fakeelement"),
                    o = {
                        transition: "transitionend",
                        OTransition: "oTransitionEnd",
                        MozTransition: "transitionend",
                        WebkitTransition: "webkitTransitionEnd"
                    };
                for (t in o)
                    if (void 0 !== n.style[t]) return o[t];
                return "transitionend"
            }(),
            p = function(t) {
                return t && t.length && t[0].offsetHeight
            },
            h = function(t, e) {
                var o = n.extend(!0, {}, t, e);
                return n.each(e, function(t, e) {
                    n.isArray(e) && (o[t] = e)
                }), o
            },
            g = function(t) {
                var o, i;
                return !(!t || t.ownerDocument !== e) && (n(".fancybox-container").css("pointer-events", "none"), o = {
                    x: t.getBoundingClientRect().left + t.offsetWidth / 2,
                    y: t.getBoundingClientRect().top + t.offsetHeight / 2
                }, i = e.elementFromPoint(o.x, o.y) === t, n(".fancybox-container").css("pointer-events", ""), i)
            },
            b = function(t, e, o) {
                var i = this;
                i.opts = h({
                    index: o
                }, n.fancybox.defaults), n.isPlainObject(e) && (i.opts = h(i.opts, e)), n.fancybox.isMobile && (i.opts = h(i.opts, i.opts.mobile)), i.id = i.opts.id || ++c, i.currIndex = parseInt(i.opts.index, 10) || 0, i.prevIndex = null, i.prevPos = null, i.currPos = 0, i.firstRun = !0, i.group = [], i.slides = {}, i.addContent(t), i.group.length && i.init()
            };
        n.extend(b.prototype, {
                init: function() {
                    var o, i, a = this,
                        s = a.group[a.currIndex],
                        r = s.opts;
                    r.closeExisting && n.fancybox.close(!0), n("body").addClass("fancybox-active"), !n.fancybox.getInstance() && !1 !== r.hideScrollbar && !n.fancybox.isMobile && e.body.scrollHeight > t.innerHeight && (n("head").append('<style id="fancybox-style-noscroll" type="text/css">.compensate-for-scrollbar{margin-right:' + (t.innerWidth - e.documentElement.clientWidth) + "px;}</style>"), n("body").addClass("compensate-for-scrollbar")), i = "", n.each(r.buttons, function(t, e) {
                        i += r.btnTpl[e] || ""
                    }), o = n(a.translate(a, r.baseTpl.replace("{{buttons}}", i).replace("{{arrows}}", r.btnTpl.arrowLeft + r.btnTpl.arrowRight))).attr("id", "fancybox-container-" + a.id).addClass(r.baseClass).data("FancyBox", a).appendTo(r.parentEl), a.$refs = {
                        container: o
                    }, ["bg", "inner", "infobar", "toolbar", "stage", "caption", "navigation"].forEach(function(t) {
                        a.$refs[t] = o.find(".fancybox-" + t)
                    }), a.trigger("onInit"), a.activate(), a.jumpTo(a.currIndex)
                },
                translate: function(t, e) {
                    var n = t.opts.i18n[t.opts.lang] || t.opts.i18n.en;
                    return e.replace(/\{\{(\w+)\}\}/g, function(t, e) {
                        return void 0 === n[e] ? t : n[e]
                    })
                },
                addContent: function(t) {
                    var e, o = this,
                        i = n.makeArray(t);
                    n.each(i, function(t, e) {
                        var i, a, s, r, c, l = {},
                            d = {};
                        n.isPlainObject(e) ? (l = e, d = e.opts || e) : "object" === n.type(e) && n(e).length ? (i = n(e), d = i.data() || {}, d = n.extend(!0, {}, d, d.options), d.$orig = i, l.src = o.opts.src || d.src || i.attr("href"), l.type || l.src || (l.type = "inline", l.src = e)) : l = {
                            type: "html",
                            src: e + ""
                        }, l.opts = n.extend(!0, {}, o.opts, d), n.isArray(d.buttons) && (l.opts.buttons = d.buttons), n.fancybox.isMobile && l.opts.mobile && (l.opts = h(l.opts, l.opts.mobile)), a = l.type || l.opts.type, r = l.src || "", !a && r && ((s = r.match(/\.(mp4|mov|ogv|webm)((\?|#).*)?$/i)) ? (a = "video", l.opts.video.format || (l.opts.video.format = "video/" + ("ogv" === s[1] ? "ogg" : s[1]))) : r.match(/(^data:image\/[a-z0-9+\/=]*,)|(\.(jp(e|g|eg)|gif|png|bmp|webp|svg|ico)((\?|#).*)?$)/i) ? a = "image" : r.match(/\.(pdf)((\?|#).*)?$/i) ? (a = "iframe", l = n.extend(!0, l, {
                            contentType: "pdf",
                            opts: {
                                iframe: {
                                    preload: !1
                                }
                            }
                        })) : "#" === r.charAt(0) && (a = "inline")), a ? l.type = a : o.trigger("objectNeedsType", l), l.contentType || (l.contentType = n.inArray(l.type, ["html", "inline", "ajax"]) > -1 ? "html" : l.type), l.index = o.group.length, "auto" == l.opts.smallBtn && (l.opts.smallBtn = n.inArray(l.type, ["html", "inline", "ajax"]) > -1), "auto" === l.opts.toolbar && (l.opts.toolbar = !l.opts.smallBtn), l.$thumb = l.opts.$thumb || null, l.opts.$trigger && l.index === o.opts.index && (l.$thumb = l.opts.$trigger.find("img:first"), l.$thumb.length && (l.opts.$orig = l.opts.$trigger)), l.$thumb && l.$thumb.length || !l.opts.$orig || (l.$thumb = l.opts.$orig.find("img:first")), l.$thumb && !l.$thumb.length && (l.$thumb = null), l.thumb = l.opts.thumb || (l.$thumb ? l.$thumb[0].src : null), "function" === n.type(l.opts.caption) && (l.opts.caption = l.opts.caption.apply(e, [o, l])), "function" === n.type(o.opts.caption) && (l.opts.caption = o.opts.caption.apply(e, [o, l])), l.opts.caption instanceof n || (l.opts.caption = void 0 === l.opts.caption ? "" : l.opts.caption + ""), "ajax" === l.type && (c = r.split(/\s+/, 2), c.length > 1 && (l.src = c.shift(), l.opts.filter = c.shift())), l.opts.modal && (l.opts = n.extend(!0, l.opts, {
                            trapFocus: !0,
                            infobar: 0,
                            toolbar: 0,
                            smallBtn: 0,
                            keyboard: 0,
                            slideShow: 0,
                            fullScreen: 0,
                            thumbs: 0,
                            touch: 0,
                            clickContent: !1,
                            clickSlide: !1,
                            clickOutside: !1,
                            dblclickContent: !1,
                            dblclickSlide: !1,
                            dblclickOutside: !1
                        })), o.group.push(l)
                    }), Object.keys(o.slides).length && (o.updateControls(), (e = o.Thumbs) && e.isActive && (e.create(), e.focus()))
                },
                addEvents: function() {
                    var e = this;
                    e.removeEvents(), e.$refs.container.on("click.fb-close", "[data-fancybox-close]", function(t) {
                        t.stopPropagation(), t.preventDefault(), e.close(t)
                    }).on("touchstart.fb-prev click.fb-prev", "[data-fancybox-prev]", function(t) {
                        t.stopPropagation(), t.preventDefault(), e.previous()
                    }).on("touchstart.fb-next click.fb-next", "[data-fancybox-next]", function(t) {
                        t.stopPropagation(), t.preventDefault(), e.next()
                    }).on("click.fb", "[data-fancybox-zoom]", function(t) {
                        e[e.isScaledDown() ? "scaleToActual" : "scaleToFit"]()
                    }), s.on("orientationchange.fb resize.fb", function(t) {
                        t && t.originalEvent && "resize" === t.originalEvent.type ? (e.requestId && u(e.requestId), e.requestId = d(function() {
                            e.update(t)
                        })) : (e.current && "iframe" === e.current.type && e.$refs.stage.hide(), setTimeout(function() {
                            e.$refs.stage.show(), e.update(t)
                        }, n.fancybox.isMobile ? 600 : 250))
                    }), r.on("keydown.fb", function(t) {
                        var o = n.fancybox ? n.fancybox.getInstance() : null,
                            i = o.current,
                            a = t.keyCode || t.which;
                        if (9 == a) return void(i.opts.trapFocus && e.focus(t));
                        if (!(!i.opts.keyboard || t.ctrlKey || t.altKey || t.shiftKey || n(t.target).is("input,textarea,video,audio,select"))) return 8 === a || 27 === a ? (t.preventDefault(), void e.close(t)) : 37 === a || 38 === a ? (t.preventDefault(), void e.previous()) : 39 === a || 40 === a ? (t.preventDefault(), void e.next()) : void e.trigger("afterKeydown", t, a)
                    }), e.group[e.currIndex].opts.idleTime && (e.idleSecondsCounter = 0, r.on("mousemove.fb-idle mouseleave.fb-idle mousedown.fb-idle touchstart.fb-idle touchmove.fb-idle scroll.fb-idle keydown.fb-idle", function(t) {
                        e.idleSecondsCounter = 0, e.isIdle && e.showControls(), e.isIdle = !1
                    }), e.idleInterval = t.setInterval(function() {
                        ++e.idleSecondsCounter >= e.group[e.currIndex].opts.idleTime && !e.isDragging && (e.isIdle = !0, e.idleSecondsCounter = 0, e.hideControls())
                    }, 1e3))
                },
                removeEvents: function() {
                    var e = this;
                    s.off("orientationchange.fb resize.fb"), r.off("keydown.fb .fb-idle"), this.$refs.container.off(".fb-close .fb-prev .fb-next"), e.idleInterval && (t.clearInterval(e.idleInterval), e.idleInterval = null)
                },
                previous: function(t) {
                    return this.jumpTo(this.currPos - 1, t)
                },
                next: function(t) {
                    return this.jumpTo(this.currPos + 1, t)
                },
                jumpTo: function(t, e) {
                    var o, i, a, s, r, c, l, d, u, f = this,
                        h = f.group.length;
                    if (!(f.isDragging || f.isClosing || f.isAnimating && f.firstRun)) {
                        if (t = parseInt(t, 10), !(a = f.current ? f.current.opts.loop : f.opts.loop) && (t < 0 || t >= h)) return !1;
                        if (o = f.firstRun = !Object.keys(f.slides).length, r = f.current, f.prevIndex = f.currIndex, f.prevPos = f.currPos, s = f.createSlide(t), h > 1 && ((a || s.index < h - 1) && f.createSlide(t + 1), (a || s.index > 0) && f.createSlide(t - 1)), f.current = s, f.currIndex = s.index, f.currPos = s.pos, f.trigger("beforeShow", o), f.updateControls(), s.forcedDuration = void 0, n.isNumeric(e) ? s.forcedDuration = e : e = s.opts[o ? "animationDuration" : "transitionDuration"], e = parseInt(e, 10), i = f.isMoved(s), s.$slide.addClass("fancybox-slide--current"), o) return s.opts.animationEffect && e && f.$refs.container.css("transition-duration", e + "ms"), f.$refs.container.addClass("fancybox-is-open").trigger("focus"), f.loadSlide(s), void f.preload("image");
                        c = n.fancybox.getTranslate(r.$slide), l = n.fancybox.getTranslate(f.$refs.stage), n.each(f.slides, function(t, e) {
                            n.fancybox.stop(e.$slide, !0)
                        }), r.pos !== s.pos && (r.isComplete = !1), r.$slide.removeClass("fancybox-slide--complete fancybox-slide--current"), i ? (u = c.left - (r.pos * c.width + r.pos * r.opts.gutter), n.each(f.slides, function(t, o) {
                            o.$slide.removeClass("fancybox-animated").removeClass(function(t, e) {
                                return (e.match(/(^|\s)fancybox-fx-\S+/g) || []).join(" ")
                            });
                            var i = o.pos * c.width + o.pos * o.opts.gutter;
                            n.fancybox.setTranslate(o.$slide, {
                                top: 0,
                                left: i - l.left + u
                            }), o.pos !== s.pos && o.$slide.addClass("fancybox-slide--" + (o.pos > s.pos ? "next" : "previous")), p(o.$slide), n.fancybox.animate(o.$slide, {
                                top: 0,
                                left: (o.pos - s.pos) * c.width + (o.pos - s.pos) * o.opts.gutter
                            }, e, function() {
                                o.$slide.css({
                                    transform: "",
                                    opacity: ""
                                }).removeClass("fancybox-slide--next fancybox-slide--previous"), o.pos === f.currPos && f.complete()
                            })
                        })) : e && s.opts.transitionEffect && (d = "fancybox-animated fancybox-fx-" + s.opts.transitionEffect, r.$slide.addClass("fancybox-slide--" + (r.pos > s.pos ? "next" : "previous")), n.fancybox.animate(r.$slide, d, e, function() {
                            r.$slide.removeClass(d).removeClass("fancybox-slide--next fancybox-slide--previous")
                        }, !1)), s.isLoaded ? f.revealContent(s) : f.loadSlide(s), f.preload("image")
                    }
                },
                createSlide: function(t) {
                    var e, o, i = this;
                    return o = t % i.group.length, o = o < 0 ? i.group.length + o : o, !i.slides[t] && i.group[o] && (e = n('<div class="fancybox-slide"></div>').appendTo(i.$refs.stage), i.slides[t] = n.extend(!0, {}, i.group[o], {
                        pos: t,
                        $slide: e,
                        isLoaded: !1
                    }), i.updateSlide(i.slides[t])), i.slides[t]
                },
                scaleToActual: function(t, e, o) {
                    var i, a, s, r, c, l = this,
                        d = l.current,
                        u = d.$content,
                        f = n.fancybox.getTranslate(d.$slide).width,
                        p = n.fancybox.getTranslate(d.$slide).height,
                        h = d.width,
                        g = d.height;
                    l.isAnimating || l.isMoved() || !u || "image" != d.type || !d.isLoaded || d.hasError || (l.isAnimating = !0, n.fancybox.stop(u), t = void 0 === t ? .5 * f : t, e = void 0 === e ? .5 * p : e, i = n.fancybox.getTranslate(u), i.top -= n.fancybox.getTranslate(d.$slide).top, i.left -= n.fancybox.getTranslate(d.$slide).left, r = h / i.width, c = g / i.height, a = .5 * f - .5 * h, s = .5 * p - .5 * g, h > f && (a = i.left * r - (t * r - t), a > 0 && (a = 0), a < f - h && (a = f - h)), g > p && (s = i.top * c - (e * c - e), s > 0 && (s = 0), s < p - g && (s = p - g)), l.updateCursor(h, g), n.fancybox.animate(u, {
                        top: s,
                        left: a,
                        scaleX: r,
                        scaleY: c
                    }, o || 366, function() {
                        l.isAnimating = !1
                    }), l.SlideShow && l.SlideShow.isActive && l.SlideShow.stop())
                },
                scaleToFit: function(t) {
                    var e, o = this,
                        i = o.current,
                        a = i.$content;
                    o.isAnimating || o.isMoved() || !a || "image" != i.type || !i.isLoaded || i.hasError || (o.isAnimating = !0, n.fancybox.stop(a), e = o.getFitPos(i), o.updateCursor(e.width, e.height), n.fancybox.animate(a, {
                        top: e.top,
                        left: e.left,
                        scaleX: e.width / a.width(),
                        scaleY: e.height / a.height()
                    }, t || 366, function() {
                        o.isAnimating = !1
                    }))
                },
                getFitPos: function(t) {
                    var e, o, i, a, s = this,
                        r = t.$content,
                        c = t.$slide,
                        l = t.width || t.opts.width,
                        d = t.height || t.opts.height,
                        u = {};
                    return !!(t.isLoaded && r && r.length) && (e = n.fancybox.getTranslate(s.$refs.stage).width, o = n.fancybox.getTranslate(s.$refs.stage).height, e -= parseFloat(c.css("paddingLeft")) + parseFloat(c.css("paddingRight")) + parseFloat(r.css("marginLeft")) + parseFloat(r.css("marginRight")), o -= parseFloat(c.css("paddingTop")) + parseFloat(c.css("paddingBottom")) + parseFloat(r.css("marginTop")) + parseFloat(r.css("marginBottom")), l && d || (l = e, d = o), i = Math.min(1, e / l, o / d), l *= i, d *= i, l > e - .5 && (l = e), d > o - .5 && (d = o), "image" === t.type ? (u.top = Math.floor(.5 * (o - d)) + parseFloat(c.css("paddingTop")), u.left = Math.floor(.5 * (e - l)) + parseFloat(c.css("paddingLeft"))) : "video" === t.contentType && (a = t.opts.width && t.opts.height ? l / d : t.opts.ratio || 16 / 9, d > l / a ? d = l / a : l > d * a && (l = d * a)), u.width = l, u.height = d, u)
                },
                update: function(t) {
                    var e = this;
                    n.each(e.slides, function(n, o) {
                        e.updateSlide(o, t)
                    })
                },
                updateSlide: function(t, e) {
                    var o = this,
                        i = t && t.$content,
                        a = t.width || t.opts.width,
                        s = t.height || t.opts.height,
                        r = t.$slide;
                    o.adjustCaption(t), i && (a || s || "video" === t.contentType) && !t.hasError && (n.fancybox.stop(i), n.fancybox.setTranslate(i, o.getFitPos(t)), t.pos === o.currPos && (o.isAnimating = !1, o.updateCursor())), o.adjustLayout(t), r.length && (r.trigger("refresh"), t.pos === o.currPos && o.$refs.toolbar.add(o.$refs.navigation.find(".fancybox-button--arrow_right")).toggleClass("compensate-for-scrollbar", r.get(0).scrollHeight > r.get(0).clientHeight)), o.trigger("onUpdate", t, e)
                },
                centerSlide: function(t) {
                    var e = this,
                        o = e.current,
                        i = o.$slide;
                    !e.isClosing && o && (i.siblings().css({
                        transform: "",
                        opacity: ""
                    }), i.parent().children().removeClass("fancybox-slide--previous fancybox-slide--next"), n.fancybox.animate(i, {
                        top: 0,
                        left: 0,
                        opacity: 1
                    }, void 0 === t ? 0 : t, function() {
                        i.css({
                            transform: "",
                            opacity: ""
                        }), o.isComplete || e.complete()
                    }, !1))
                },
                isMoved: function(t) {
                    var e, o, i = t || this.current;
                    return !!i && (o = n.fancybox.getTranslate(this.$refs.stage), e = n.fancybox.getTranslate(i.$slide), !i.$slide.hasClass("fancybox-animated") && (Math.abs(e.top - o.top) > .5 || Math.abs(e.left - o.left) > .5))
                },
                updateCursor: function(t, e) {
                    var o, i, a = this,
                        s = a.current,
                        r = a.$refs.container;
                    s && !a.isClosing && a.Guestures && (r.removeClass("fancybox-is-zoomable fancybox-can-zoomIn fancybox-can-zoomOut fancybox-can-swipe fancybox-can-pan"), o = a.canPan(t, e), i = !!o || a.isZoomable(), r.toggleClass("fancybox-is-zoomable", i), n("[data-fancybox-zoom]").prop("disabled", !i), o ? r.addClass("fancybox-can-pan") : i && ("zoom" === s.opts.clickContent || n.isFunction(s.opts.clickContent) && "zoom" == s.opts.clickContent(s)) ? r.addClass("fancybox-can-zoomIn") : s.opts.touch && (s.opts.touch.vertical || a.group.length > 1) && "video" !== s.contentType && r.addClass("fancybox-can-swipe"))
                },
                isZoomable: function() {
                    var t, e = this,
                        n = e.current;
                    if (n && !e.isClosing && "image" === n.type && !n.hasError) {
                        if (!n.isLoaded) return !0;
                        if ((t = e.getFitPos(n)) && (n.width > t.width || n.height > t.height)) return !0
                    }
                    return !1
                },
                isScaledDown: function(t, e) {
                    var o = this,
                        i = !1,
                        a = o.current,
                        s = a.$content;
                    return void 0 !== t && void 0 !== e ? i = t < a.width && e < a.height : s && (i = n.fancybox.getTranslate(s), i = i.width < a.width && i.height < a.height), i
                },
                canPan: function(t, e) {
                    var o = this,
                        i = o.current,
                        a = null,
                        s = !1;
                    return "image" === i.type && (i.isComplete || t && e) && !i.hasError && (s = o.getFitPos(i), void 0 !== t && void 0 !== e ? a = {
                        width: t,
                        height: e
                    } : i.isComplete && (a = n.fancybox.getTranslate(i.$content)), a && s && (s = Math.abs(a.width - s.width) > 1.5 || Math.abs(a.height - s.height) > 1.5)), s
                },
                loadSlide: function(t) {
                    var e, o, i, a = this;
                    if (!t.isLoading && !t.isLoaded) {
                        if (t.isLoading = !0, !1 === a.trigger("beforeLoad", t)) return t.isLoading = !1, !1;
                        switch (e = t.type, o = t.$slide, o.off("refresh").trigger("onReset").addClass(t.opts.slideClass), e) {
                            case "image":
                                a.setImage(t);
                                break;
                            case "iframe":
                                a.setIframe(t);
                                break;
                            case "html":
                                a.setContent(t, t.src || t.content);
                                break;
                            case "video":
                                a.setContent(t, t.opts.video.tpl.replace(/\{\{src\}\}/gi, t.src).replace("{{format}}", t.opts.videoFormat || t.opts.video.format || "").replace("{{poster}}", t.thumb || ""));
                                break;
                            case "inline":
                                n(t.src).length ? a.setContent(t, n(t.src)) : a.setError(t);
                                break;
                            case "ajax":
                                a.showLoading(t), i = n.ajax(n.extend({}, t.opts.ajax.settings, {
                                    url: t.src,
                                    success: function(e, n) {
                                        "success" === n && a.setContent(t, e)
                                    },
                                    error: function(e, n) {
                                        e && "abort" !== n && a.setError(t)
                                    }
                                })), o.one("onReset", function() {
                                    i.abort()
                                });
                                break;
                            default:
                                a.setError(t)
                        }
                        return !0
                    }
                },
                setImage: function(t) {
                    var o, i = this;
                    setTimeout(function() {
                        var e = t.$image;
                        i.isClosing || !t.isLoading || e && e.length && e[0].complete || t.hasError || i.showLoading(t)
                    }, 50), i.checkSrcset(t), t.$content = n('<div class="fancybox-content"></div>').addClass("fancybox-is-hidden").appendTo(t.$slide.addClass("fancybox-slide--image")), !1 !== t.opts.preload && t.opts.width && t.opts.height && t.thumb && (t.width = t.opts.width, t.height = t.opts.height, o = e.createElement("img"), o.onerror = function() {
                        n(this).remove(), t.$ghost = null
                    }, o.onload = function() {
                        i.afterLoad(t)
                    }, t.$ghost = n(o).addClass("fancybox-image").appendTo(t.$content).attr("src", t.thumb)), i.setBigImage(t)
                },
                checkSrcset: function(e) {
                    var n, o, i, a, s = e.opts.srcset || e.opts.image.srcset;
                    if (s) {
                        i = t.devicePixelRatio || 1, a = t.innerWidth * i, o = s.split(",").map(function(t) {
                            var e = {};
                            return t.trim().split(/\s+/).forEach(function(t, n) {
                                var o = parseInt(t.substring(0, t.length - 1), 10);
                                if (0 === n) return e.url = t;
                                o && (e.value = o, e.postfix = t[t.length - 1])
                            }), e
                        }), o.sort(function(t, e) {
                            return t.value - e.value
                        });
                        for (var r = 0; r < o.length; r++) {
                            var c = o[r];
                            if ("w" === c.postfix && c.value >= a || "x" === c.postfix && c.value >= i) {
                                n = c;
                                break
                            }
                        }!n && o.length && (n = o[o.length - 1]), n && (e.src = n.url, e.width && e.height && "w" == n.postfix && (e.height = e.width / e.height * n.value, e.width = n.value), e.opts.srcset = s)
                    }
                },
                setBigImage: function(t) {
                    var o = this,
                        i = e.createElement("img"),
                        a = n(i);
                    t.$image = a.one("error", function() {
                        o.setError(t)
                    }).one("load", function() {
                        var e;
                        t.$ghost || (o.resolveImageSlideSize(t, this.naturalWidth, this.naturalHeight), o.afterLoad(t)), o.isClosing || (t.opts.srcset && (e = t.opts.sizes, e && "auto" !== e || (e = (t.width / t.height > 1 && s.width() / s.height() > 1 ? "100" : Math.round(t.width / t.height * 100)) + "vw"), a.attr("sizes", e).attr("srcset", t.opts.srcset)), t.$ghost && setTimeout(function() {
                            t.$ghost && !o.isClosing && t.$ghost.hide()
                        }, Math.min(300, Math.max(1e3, t.height / 1600))), o.hideLoading(t))
                    }).addClass("fancybox-image").attr("src", t.src).appendTo(t.$content), (i.complete || "complete" == i.readyState) && a.naturalWidth && a.naturalHeight ? a.trigger("load") : i.error && a.trigger("error")
                },
                resolveImageSlideSize: function(t, e, n) {
                    var o = parseInt(t.opts.width, 10),
                        i = parseInt(t.opts.height, 10);
                    t.width = e, t.height = n, o > 0 && (t.width = o, t.height = Math.floor(o * n / e)), i > 0 && (t.width = Math.floor(i * e / n), t.height = i)
                },
                setIframe: function(t) {
                    var e, o = this,
                        i = t.opts.iframe,
                        a = t.$slide;
                    t.$content = n('<div class="fancybox-content' + (i.preload ? " fancybox-is-hidden" : "") + '"></div>').css(i.css).appendTo(a), a.addClass("fancybox-slide--" + t.contentType), t.$iframe = e = n(i.tpl.replace(/\{rnd\}/g, (new Date).getTime())).attr(i.attr).appendTo(t.$content), i.preload ? (o.showLoading(t), e.on("load.fb error.fb", function(e) {
                        this.isReady = 1, t.$slide.trigger("refresh"), o.afterLoad(t)
                    }), a.on("refresh.fb", function() {
                        var n, o, s = t.$content,
                            r = i.css.width,
                            c = i.css.height;
                        if (1 === e[0].isReady) {
                            try {
                                n = e.contents(), o = n.find("body")
                            } catch (t) {}
                            o && o.length && o.children().length && (a.css("overflow", "visible"), s.css({
                                width: "100%",
                                "max-width": "100%",
                                height: "9999px"
                            }), void 0 === r && (r = Math.ceil(Math.max(o[0].clientWidth, o.outerWidth(!0)))), s.css("width", r || "").css("max-width", ""), void 0 === c && (c = Math.ceil(Math.max(o[0].clientHeight, o.outerHeight(!0)))), s.css("height", c || ""), a.css("overflow", "auto")), s.removeClass("fancybox-is-hidden")
                        }
                    })) : o.afterLoad(t), e.attr("src", t.src), a.one("onReset", function() {
                        try {
                            n(this).find("iframe").hide().unbind().attr("src", "//about:blank")
                        } catch (t) {}
                        n(this).off("refresh.fb").empty(), t.isLoaded = !1, t.isRevealed = !1
                    })
                },
                setContent: function(t, e) {
                    var o = this;
                    o.isClosing || (o.hideLoading(t), t.$content && n.fancybox.stop(t.$content), t.$slide.empty(), l(e) && e.parent().length ? ((e.hasClass("fancybox-content") || e.parent().hasClass("fancybox-content")) && e.parents(".fancybox-slide").trigger("onReset"), t.$placeholder = n("<div>").hide().insertAfter(e), e.css("display", "flex")) : t.hasError || ("string" === n.type(e) && (e = n("<div>").append(n.trim(e)).contents()), t.opts.filter && (e = n("<div>").html(e).find(t.opts.filter))), t.$slide.one("onReset", function() {
                        n(this).find("video,audio").trigger("pause"), t.$placeholder && (t.$placeholder.after(e.removeClass("fancybox-content").hide()).remove(), t.$placeholder = null), t.$smallBtn && (t.$smallBtn.remove(), t.$smallBtn = null), t.hasError || (n(this).empty(), t.isLoaded = !1, t.isRevealed = !1)
                    }), n(e).appendTo(t.$slide), n(e).is("video,audio") && (n(e).addClass("fancybox-video"), n(e).wrap("<div></div>"), t.contentType = "video", t.opts.width = t.opts.width || n(e).attr("width"), t.opts.height = t.opts.height || n(e).attr("height")), t.$content = t.$slide.children().filter("div,form,main,video,audio,article,.fancybox-content").first(), t.$content.siblings().hide(), t.$content.length || (t.$content = t.$slide.wrapInner("<div></div>").children().first()), t.$content.addClass("fancybox-content"), t.$slide.addClass("fancybox-slide--" + t.contentType), o.afterLoad(t))
                },
                setError: function(t) {
                    t.hasError = !0, t.$slide.trigger("onReset").removeClass("fancybox-slide--" + t.contentType).addClass("fancybox-slide--error"), t.contentType = "html", this.setContent(t, this.translate(t, t.opts.errorTpl)), t.pos === this.currPos && (this.isAnimating = !1)
                },
                showLoading: function(t) {
                    var e = this;
                    (t = t || e.current) && !t.$spinner && (t.$spinner = n(e.translate(e, e.opts.spinnerTpl)).appendTo(t.$slide).hide().fadeIn("fast"))
                },
                hideLoading: function(t) {
                    var e = this;
                    (t = t || e.current) && t.$spinner && (t.$spinner.stop().remove(), delete t.$spinner)
                },
                afterLoad: function(t) {
                    var e = this;
                    e.isClosing || (t.isLoading = !1, t.isLoaded = !0, e.trigger("afterLoad", t), e.hideLoading(t), !t.opts.smallBtn || t.$smallBtn && t.$smallBtn.length || (t.$smallBtn = n(e.translate(t, t.opts.btnTpl.smallBtn)).appendTo(t.$content)), t.opts.protect && t.$content && !t.hasError && (t.$content.on("contextmenu.fb", function(t) {
                        return 2 == t.button && t.preventDefault(), !0
                    }), "image" === t.type && n('<div class="fancybox-spaceball"></div>').appendTo(t.$content)), e.adjustCaption(t), e.adjustLayout(t), t.pos === e.currPos && e.updateCursor(), e.revealContent(t))
                },
                adjustCaption: function(t) {
                    var e, n = this,
                        o = t || n.current,
                        i = o.opts.caption,
                        a = o.opts.preventCaptionOverlap,
                        s = n.$refs.caption,
                        r = !1;
                    s.toggleClass("fancybox-caption--separate", a), a && i && i.length && (o.pos !== n.currPos ? (e = s.clone().appendTo(s.parent()), e.children().eq(0).empty().html(i), r = e.outerHeight(!0), e.empty().remove()) : n.$caption && (r = n.$caption.outerHeight(!0)), o.$slide.css("padding-bottom", r || ""))
                },
                adjustLayout: function(t) {
                    var e, n, o, i, a = this,
                        s = t || a.current;
                    s.isLoaded && !0 !== s.opts.disableLayoutFix && (s.$content.css("margin-bottom", ""), s.$content.outerHeight() > s.$slide.height() + .5 && (o = s.$slide[0].style["padding-bottom"], i = s.$slide.css("padding-bottom"), parseFloat(i) > 0 && (e = s.$slide[0].scrollHeight, s.$slide.css("padding-bottom", 0), Math.abs(e - s.$slide[0].scrollHeight) < 1 && (n = i), s.$slide.css("padding-bottom", o))), s.$content.css("margin-bottom", n))
                },
                revealContent: function(t) {
                    var e, o, i, a, s = this,
                        r = t.$slide,
                        c = !1,
                        l = !1,
                        d = s.isMoved(t),
                        u = t.isRevealed;
                    return t.isRevealed = !0, e = t.opts[s.firstRun ? "animationEffect" : "transitionEffect"], i = t.opts[s.firstRun ? "animationDuration" : "transitionDuration"], i = parseInt(void 0 === t.forcedDuration ? i : t.forcedDuration, 10), !d && t.pos === s.currPos && i || (e = !1), "zoom" === e && (t.pos === s.currPos && i && "image" === t.type && !t.hasError && (l = s.getThumbPos(t)) ? c = s.getFitPos(t) : e = "fade"), "zoom" === e ? (s.isAnimating = !0, c.scaleX = c.width / l.width, c.scaleY = c.height / l.height, a = t.opts.zoomOpacity, "auto" == a && (a = Math.abs(t.width / t.height - l.width / l.height) > .1), a && (l.opacity = .1, c.opacity = 1), n.fancybox.setTranslate(t.$content.removeClass("fancybox-is-hidden"), l), p(t.$content), void n.fancybox.animate(t.$content, c, i, function() {
                        s.isAnimating = !1, s.complete()
                    })) : (s.updateSlide(t), e ? (n.fancybox.stop(r), o = "fancybox-slide--" + (t.pos >= s.prevPos ? "next" : "previous") + " fancybox-animated fancybox-fx-" + e, r.addClass(o).removeClass("fancybox-slide--current"), t.$content.removeClass("fancybox-is-hidden"), p(r), "image" !== t.type && t.$content.hide().show(0), void n.fancybox.animate(r, "fancybox-slide--current", i, function() {
                        r.removeClass(o).css({
                            transform: "",
                            opacity: ""
                        }), t.pos === s.currPos && s.complete()
                    }, !0)) : (t.$content.removeClass("fancybox-is-hidden"), u || !d || "image" !== t.type || t.hasError || t.$content.hide().fadeIn("fast"), void(t.pos === s.currPos && s.complete())))
                },
                getThumbPos: function(t) {
                    var e, o, i, a, s, r = !1,
                        c = t.$thumb;
                    return !(!c || !g(c[0])) && (e = n.fancybox.getTranslate(c), o = parseFloat(c.css("border-top-width") || 0), i = parseFloat(c.css("border-right-width") || 0), a = parseFloat(c.css("border-bottom-width") || 0), s = parseFloat(c.css("border-left-width") || 0), r = {
                        top: e.top + o,
                        left: e.left + s,
                        width: e.width - i - s,
                        height: e.height - o - a,
                        scaleX: 1,
                        scaleY: 1
                    }, e.width > 0 && e.height > 0 && r)
                },
                complete: function() {
                    var t, e = this,
                        o = e.current,
                        i = {};
                    !e.isMoved() && o.isLoaded && (o.isComplete || (o.isComplete = !0, o.$slide.siblings().trigger("onReset"), e.preload("inline"), p(o.$slide), o.$slide.addClass("fancybox-slide--complete"), n.each(e.slides, function(t, o) {
                        o.pos >= e.currPos - 1 && o.pos <= e.currPos + 1 ? i[o.pos] = o : o && (n.fancybox.stop(o.$slide), o.$slide.off().remove())
                    }), e.slides = i), e.isAnimating = !1, e.updateCursor(), e.trigger("afterShow"), o.opts.video.autoStart && o.$slide.find("video,audio").filter(":visible:first").trigger("play").one("ended", function() {
                        Document.exitFullscreen ? Document.exitFullscreen() : this.webkitExitFullscreen && this.webkitExitFullscreen(), e.next()
                    }), o.opts.autoFocus && "html" === o.contentType && (t = o.$content.find("input[autofocus]:enabled:visible:first"), t.length ? t.trigger("focus") : e.focus(null, !0)), o.$slide.scrollTop(0).scrollLeft(0))
                },
                preload: function(t) {
                    var e, n, o = this;
                    o.group.length < 2 || (n = o.slides[o.currPos + 1], e = o.slides[o.currPos - 1], e && e.type === t && o.loadSlide(e), n && n.type === t && o.loadSlide(n))
                },
                focus: function(t, o) {
                    var i, a, s = this,
                        r = ["a[href]", "area[href]", 'input:not([disabled]):not([type="hidden"]):not([aria-hidden])', "select:not([disabled]):not([aria-hidden])", "textarea:not([disabled]):not([aria-hidden])", "button:not([disabled]):not([aria-hidden])", "iframe", "object", "embed", "video", "audio", "[contenteditable]", '[tabindex]:not([tabindex^="-"])'].join(",");
                    s.isClosing || (i = !t && s.current && s.current.isComplete ? s.current.$slide.find("*:visible" + (o ? ":not(.fancybox-close-small)" : "")) : s.$refs.container.find("*:visible"), i = i.filter(r).filter(function() {
                        return "hidden" !== n(this).css("visibility") && !n(this).hasClass("disabled")
                    }), i.length ? (a = i.index(e.activeElement), t && t.shiftKey ? (a < 0 || 0 == a) && (t.preventDefault(), i.eq(i.length - 1).trigger("focus")) : (a < 0 || a == i.length - 1) && (t && t.preventDefault(), i.eq(0).trigger("focus"))) : s.$refs.container.trigger("focus"))
                },
                activate: function() {
                    var t = this;
                    n(".fancybox-container").each(function() {
                        var e = n(this).data("FancyBox");
                        e && e.id !== t.id && !e.isClosing && (e.trigger("onDeactivate"), e.removeEvents(), e.isVisible = !1)
                    }), t.isVisible = !0, (t.current || t.isIdle) && (t.update(), t.updateControls()), t.trigger("onActivate"), t.addEvents()
                },
                close: function(t, e) {
                    var o, i, a, s, r, c, l, u = this,
                        f = u.current,
                        h = function() {
                            u.cleanUp(t)
                        };
                    return !u.isClosing && (u.isClosing = !0, !1 === u.trigger("beforeClose", t) ? (u.isClosing = !1, d(function() {
                        u.update()
                    }), !1) : (u.removeEvents(), a = f.$content, o = f.opts.animationEffect, i = n.isNumeric(e) ? e : o ? f.opts.animationDuration : 0, f.$slide.removeClass("fancybox-slide--complete fancybox-slide--next fancybox-slide--previous fancybox-animated"), !0 !== t ? n.fancybox.stop(f.$slide) : o = !1, f.$slide.siblings().trigger("onReset").remove(), i && u.$refs.container.removeClass("fancybox-is-open").addClass("fancybox-is-closing").css("transition-duration", i + "ms"), u.hideLoading(f), u.hideControls(!0), u.updateCursor(), "zoom" !== o || a && i && "image" === f.type && !u.isMoved() && !f.hasError && (l = u.getThumbPos(f)) || (o = "fade"), "zoom" === o ? (n.fancybox.stop(a), s = n.fancybox.getTranslate(a), c = {
                        top: s.top,
                        left: s.left,
                        scaleX: s.width / l.width,
                        scaleY: s.height / l.height,
                        width: l.width,
                        height: l.height
                    }, r = f.opts.zoomOpacity, "auto" == r && (r = Math.abs(f.width / f.height - l.width / l.height) > .1), r && (l.opacity = 0), n.fancybox.setTranslate(a, c), p(a), n.fancybox.animate(a, l, i, h), !0) : (o && i ? n.fancybox.animate(f.$slide.addClass("fancybox-slide--previous").removeClass("fancybox-slide--current"), "fancybox-animated fancybox-fx-" + o, i, h) : !0 === t ? setTimeout(h, i) : h(), !0)))
                },
                cleanUp: function(e) {
                    var o, i, a, s = this,
                        r = s.current.opts.$orig;
                    s.current.$slide.trigger("onReset"), s.$refs.container.empty().remove(), s.trigger("afterClose", e), s.current.opts.backFocus && (r && r.length && r.is(":visible") || (r = s.$trigger), r && r.length && (i = t.scrollX, a = t.scrollY, r.trigger("focus"), n("html, body").scrollTop(a).scrollLeft(i))), s.current = null, o = n.fancybox.getInstance(), o ? o.activate() : (n("body").removeClass("fancybox-active compensate-for-scrollbar"), n("#fancybox-style-noscroll").remove())
                },
                trigger: function(t, e) {
                    var o, i = Array.prototype.slice.call(arguments, 1),
                        a = this,
                        s = e && e.opts ? e : a.current;
                    if (s ? i.unshift(s) : s = a, i.unshift(a), n.isFunction(s.opts[t]) && (o = s.opts[t].apply(s, i)), !1 === o) return o;
                    "afterClose" !== t && a.$refs ? a.$refs.container.trigger(t + ".fb", i) : r.trigger(t + ".fb", i)
                },
                updateControls: function() {
                    var t = this,
                        o = t.current,
                        i = o.index,
                        a = t.$refs.container,
                        s = t.$refs.caption,
                        r = o.opts.caption;
                    o.$slide.trigger("refresh"), r && r.length ? (t.$caption = s, s.children().eq(0).html(r)) : t.$caption = null, t.hasHiddenControls || t.isIdle || t.showControls(), a.find("[data-fancybox-count]").html(t.group.length), a.find("[data-fancybox-index]").html(i + 1), a.find("[data-fancybox-prev]").prop("disabled", !o.opts.loop && i <= 0), a.find("[data-fancybox-next]").prop("disabled", !o.opts.loop && i >= t.group.length - 1), "image" === o.type ? a.find("[data-fancybox-zoom]").show().end().find("[data-fancybox-download]").attr("href", o.opts.image.src || o.src).show() : o.opts.toolbar && a.find("[data-fancybox-download],[data-fancybox-zoom]").hide(), n(e.activeElement).is(":hidden,[disabled]") && t.$refs.container.trigger("focus")
                },
                hideControls: function(t) {
                    var e = this,
                        n = ["infobar", "toolbar", "nav"];
                    !t && e.current.opts.preventCaptionOverlap || n.push("caption"), this.$refs.container.removeClass(n.map(function(t) {
                        return "fancybox-show-" + t
                    }).join(" ")), this.hasHiddenControls = !0
                },
                showControls: function() {
                    var t = this,
                        e = t.current ? t.current.opts : t.opts,
                        n = t.$refs.container;
                    t.hasHiddenControls = !1, t.idleSecondsCounter = 0, n.toggleClass("fancybox-show-toolbar", !(!e.toolbar || !e.buttons)).toggleClass("fancybox-show-infobar", !!(e.infobar && t.group.length > 1)).toggleClass("fancybox-show-caption", !!t.$caption).toggleClass("fancybox-show-nav", !!(e.arrows && t.group.length > 1)).toggleClass("fancybox-is-modal", !!e.modal)
                },
                toggleControls: function() {
                    this.hasHiddenControls ? this.showControls() : this.hideControls()
                }
            }), n.fancybox = {
                version: "3.5.7",
                defaults: a,
                getInstance: function(t) {
                    var e = n('.fancybox-container:not(".fancybox-is-closing"):last').data("FancyBox"),
                        o = Array.prototype.slice.call(arguments, 1);
                    return e instanceof b && ("string" === n.type(t) ? e[t].apply(e, o) : "function" === n.type(t) && t.apply(e, o), e)
                },
                open: function(t, e, n) {
                    return new b(t, e, n)
                },
                close: function(t) {
                    var e = this.getInstance();
                    e && (e.close(), !0 === t && this.close(t))
                },
                destroy: function() {
                    this.close(!0), r.add("body").off("click.fb-start", "**")
                },
                isMobile: /Android|webOS|iPhone|iPad|iPod|BlackBerry|IEMobile|Opera Mini/i.test(navigator.userAgent),
                use3d: function() {
                    var n = e.createElement("div");
                    return t.getComputedStyle && t.getComputedStyle(n) && t.getComputedStyle(n).getPropertyValue("transform") && !(e.documentMode && e.documentMode < 11)
                }(),
                getTranslate: function(t) {
                    var e;
                    return !(!t || !t.length) && (e = t[0].getBoundingClientRect(), {
                        top: e.top || 0,
                        left: e.left || 0,
                        width: e.width,
                        height: e.height,
                        opacity: parseFloat(t.css("opacity"))
                    })
                },
                setTranslate: function(t, e) {
                    var n = "",
                        o = {};
                    if (t && e) return void 0 === e.left && void 0 === e.top || (n = (void 0 === e.left ? t.position().left : e.left) + "px, " + (void 0 === e.top ? t.position().top : e.top) + "px", n = this.use3d ? "translate3d(" + n + ", 0px)" : "translate(" + n + ")"), void 0 !== e.scaleX && void 0 !== e.scaleY ? n += " scale(" + e.scaleX + ", " + e.scaleY + ")" : void 0 !== e.scaleX && (n += " scaleX(" + e.scaleX + ")"), n.length && (o.transform = n), void 0 !== e.opacity && (o.opacity = e.opacity), void 0 !== e.width && (o.width = e.width), void 0 !== e.height && (o.height = e.height), t.css(o)
                },
                animate: function(t, e, o, i, a) {
                    var s, r = this;
                    n.isFunction(o) && (i = o, o = null), r.stop(t), s = r.getTranslate(t), t.on(f, function(c) {
                        (!c || !c.originalEvent || t.is(c.originalEvent.target) && "z-index" != c.originalEvent.propertyName) && (r.stop(t), n.isNumeric(o) && t.css("transition-duration", ""), n.isPlainObject(e) ? void 0 !== e.scaleX && void 0 !== e.scaleY && r.setTranslate(t, {
                            top: e.top,
                            left: e.left,
                            width: s.width * e.scaleX,
                            height: s.height * e.scaleY,
                            scaleX: 1,
                            scaleY: 1
                        }) : !0 !== a && t.removeClass(e), n.isFunction(i) && i(c))
                    }), n.isNumeric(o) && t.css("transition-duration", o + "ms"), n.isPlainObject(e) ? (void 0 !== e.scaleX && void 0 !== e.scaleY && (delete e.width, delete e.height, t.parent().hasClass("fancybox-slide--image") && t.parent().addClass("fancybox-is-scaling")), n.fancybox.setTranslate(t, e)) : t.addClass(e), t.data("timer", setTimeout(function() {
                        t.trigger(f)
                    }, o + 33))
                },
                stop: function(t, e) {
                    t && t.length && (clearTimeout(t.data("timer")), e && t.trigger(f), t.off(f).css("transition-duration", ""), t.parent().removeClass("fancybox-is-scaling"))
                }
            }, n.fn.fancybox = function(t) {
                var e;
                return t = t || {}, e = t.selector || !1, e ? n("body").off("click.fb-start", e).on("click.fb-start", e, {
                    options: t
                }, i) : this.off("click.fb-start").on("click.fb-start", {
                    items: this,
                    options: t
                }, i), this
            }, r.on("click.fb-start", "[data-fancybox]", i), r.on("click.fb-start", "[data-fancybox-trigger]", function(t) {
                n('[data-fancybox="' + n(this).attr("data-fancybox-trigger") + '"]').eq(n(this).attr("data-fancybox-index") || 0).trigger("click.fb-start", {
                    $trigger: n(this)
                })
            }),
            function() {
                var t = null;
                r.on("mousedown mouseup focus blur", ".fancybox-button", function(e) {
                    switch (e.type) {
                        case "mousedown":
                            t = n(this);
                            break;
                        case "mouseup":
                            t = null;
                            break;
                        case "focusin":
                            n(".fancybox-button").removeClass("fancybox-focus"), n(this).is(t) || n(this).is("[disabled]") || n(this).addClass("fancybox-focus");
                            break;
                        case "focusout":
                            n(".fancybox-button").removeClass("fancybox-focus")
                    }
                })
            }()
    }
}(window, document, jQuery),
function(t) {
    "use strict";
    var e = {
            youtube: {
                matcher: /(youtube\.com|youtu\.be|youtube\-nocookie\.com)\/(watch\?(.*&)?v=|v\/|u\/|embed\/?)?(videoseries\?list=(.*)|[\w-]{11}|\?listType=(.*)&list=(.*))(.*)/i,
                params: {
                    autoplay: 1,
                    autohide: 1,
                    fs: 1,
                    rel: 0,
                    hd: 1,
                    wmode: "transparent",
                    enablejsapi: 1,
                    html5: 1
                },
                paramPlace: 8,
                type: "iframe",
                url: "https://www.youtube-nocookie.com/embed/$4",
                thumb: "https://img.youtube.com/vi/$4/hqdefault.jpg"
            },
            vimeo: {
                matcher: /^.+vimeo.com\/(.*\/)?([\d]+)(.*)?/,
                params: {
                    autoplay: 1,
                    hd: 1,
                    show_title: 1,
                    show_byline: 1,
                    show_portrait: 0,
                    fullscreen: 1
                },
                paramPlace: 3,
                type: "iframe",
                url: "//player.vimeo.com/video/$2"
            },
            instagram: {
                matcher: /(instagr\.am|instagram\.com)\/p\/([a-zA-Z0-9_\-]+)\/?/i,
                type: "image",
                url: "//$1/p/$2/media/?size=l"
            },
            gmap_place: {
                matcher: /(maps\.)?google\.([a-z]{2,3}(\.[a-z]{2})?)\/(((maps\/(place\/(.*)\/)?\@(.*),(\d+.?\d+?)z))|(\?ll=))(.*)?/i,
                type: "iframe",
                url: function(t) {
                    return "//maps.google." + t[2] + "/?ll=" + (t[9] ? t[9] + "&z=" + Math.floor(t[10]) + (t[12] ? t[12].replace(/^\//, "&") : "") : t[12] + "").replace(/\?/, "&") + "&output=" + (t[12] && t[12].indexOf("layer=c") > 0 ? "svembed" : "embed")
                }
            },
            gmap_search: {
                matcher: /(maps\.)?google\.([a-z]{2,3}(\.[a-z]{2})?)\/(maps\/search\/)(.*)/i,
                type: "iframe",
                url: function(t) {
                    return "//maps.google." + t[2] + "/maps?q=" + t[5].replace("query=", "q=").replace("api=1", "") + "&output=embed"
                }
            }
        },
        n = function(e, n, o) {
            if (e) return o = o || "", "object" === t.type(o) && (o = t.param(o, !0)), t.each(n, function(t, n) {
                e = e.replace("$" + t, n || "")
            }), o.length && (e += (e.indexOf("?") > 0 ? "&" : "?") + o), e
        };
    t(document).on("objectNeedsType.fb", function(o, i, a) {
        var s, r, c, l, d, u, f, p = a.src || "",
            h = !1;
        s = t.extend(!0, {}, e, a.opts.media), t.each(s, function(e, o) {
            if (c = p.match(o.matcher)) {
                if (h = o.type, f = e, u = {}, o.paramPlace && c[o.paramPlace]) {
                    d = c[o.paramPlace], "?" == d[0] && (d = d.substring(1)), d = d.split("&");
                    for (var i = 0; i < d.length; ++i) {
                        var s = d[i].split("=", 2);
                        2 == s.length && (u[s[0]] = decodeURIComponent(s[1].replace(/\+/g, " ")))
                    }
                }
                return l = t.extend(!0, {}, o.params, a.opts[e], u), p = "function" === t.type(o.url) ? o.url.call(this, c, l, a) : n(o.url, c, l), r = "function" === t.type(o.thumb) ? o.thumb.call(this, c, l, a) : n(o.thumb, c), "youtube" === e ? p = p.replace(/&t=((\d+)m)?(\d+)s/, function(t, e, n, o) {
                    return "&start=" + ((n ? 60 * parseInt(n, 10) : 0) + parseInt(o, 10))
                }) : "vimeo" === e && (p = p.replace("&%23", "#")), !1
            }
        }), h ? (a.opts.thumb || a.opts.$thumb && a.opts.$thumb.length || (a.opts.thumb = r), "iframe" === h && (a.opts = t.extend(!0, a.opts, {
            iframe: {
                preload: !1,
                attr: {
                    scrolling: "no"
                }
            }
        })), t.extend(a, {
            type: h,
            src: p,
            origSrc: a.src,
            contentSource: f,
            contentType: "image" === h ? "image" : "gmap_place" == f || "gmap_search" == f ? "map" : "video"
        })) : p && (a.type = a.opts.defaultType)
    });
    var o = {
        youtube: {
            src: "https://www.youtube.com/iframe_api",
            class: "YT",
            loading: !1,
            loaded: !1
        },
        vimeo: {
            src: "https://player.vimeo.com/api/player.js",
            class: "Vimeo",
            loading: !1,
            loaded: !1
        },
        load: function(t) {
            var e, n = this;
            if (this[t].loaded) return void setTimeout(function() {
                n.done(t)
            });
            this[t].loading || (this[t].loading = !0, e = document.createElement("script"), e.type = "text/javascript", e.src = this[t].src, "youtube" === t ? window.onYouTubeIframeAPIReady = function() {
                n[t].loaded = !0, n.done(t)
            } : e.onload = function() {
                n[t].loaded = !0, n.done(t)
            }, document.body.appendChild(e))
        },
        done: function(e) {
            var n, o, i;
            "youtube" === e && delete window.onYouTubeIframeAPIReady, (n = t.fancybox.getInstance()) && (o = n.current.$content.find("iframe"), "youtube" === e && void 0 !== YT && YT ? i = new YT.Player(o.attr("id"), {
                events: {
                    onStateChange: function(t) {
                        0 == t.data && n.next()
                    }
                }
            }) : "vimeo" === e && void 0 !== Vimeo && Vimeo && (i = new Vimeo.Player(o), i.on("ended", function() {
                n.next()
            })))
        }
    };
    t(document).on({
        "afterShow.fb": function(t, e, n) {
            e.group.length > 1 && ("youtube" === n.contentSource || "vimeo" === n.contentSource) && o.load(n.contentSource)
        }
    })
}(jQuery),
function(t, e, n) {
    "use strict";
    var o = function() {
            return t.requestAnimationFrame || t.webkitRequestAnimationFrame || t.mozRequestAnimationFrame || t.oRequestAnimationFrame || function(e) {
                return t.setTimeout(e, 1e3 / 60)
            }
        }(),
        i = function() {
            return t.cancelAnimationFrame || t.webkitCancelAnimationFrame || t.mozCancelAnimationFrame || t.oCancelAnimationFrame || function(e) {
                t.clearTimeout(e)
            }
        }(),
        a = function(e) {
            var n = [];
            e = e.originalEvent || e || t.e, e = e.touches && e.touches.length ? e.touches : e.changedTouches && e.changedTouches.length ? e.changedTouches : [e];
            for (var o in e) e[o].pageX ? n.push({
                x: e[o].pageX,
                y: e[o].pageY
            }) : e[o].clientX && n.push({
                x: e[o].clientX,
                y: e[o].clientY
            });
            return n
        },
        s = function(t, e, n) {
            return e && t ? "x" === n ? t.x - e.x : "y" === n ? t.y - e.y : Math.sqrt(Math.pow(t.x - e.x, 2) + Math.pow(t.y - e.y, 2)) : 0
        },
        r = function(t) {
            if (t.is('a,area,button,[role="button"],input,label,select,summary,textarea,video,audio,iframe') || n.isFunction(t.get(0).onclick) || t.data("selectable")) return !0;
            for (var e = 0, o = t[0].attributes, i = o.length; e < i; e++)
                if ("data-fancybox-" === o[e].nodeName.substr(0, 14)) return !0;
            return !1
        },
        c = function(e) {
            var n = t.getComputedStyle(e)["overflow-y"],
                o = t.getComputedStyle(e)["overflow-x"],
                i = ("scroll" === n || "auto" === n) && e.scrollHeight > e.clientHeight,
                a = ("scroll" === o || "auto" === o) && e.scrollWidth > e.clientWidth;
            return i || a
        },
        l = function(t) {
            for (var e = !1;;) {
                if (e = c(t.get(0))) break;
                if (t = t.parent(), !t.length || t.hasClass("fancybox-stage") || t.is("body")) break
            }
            return e
        },
        d = function(t) {
            var e = this;
            e.instance = t, e.$bg = t.$refs.bg, e.$stage = t.$refs.stage, e.$container = t.$refs.container, e.destroy(), e.$container.on("touchstart.fb.touch mousedown.fb.touch", n.proxy(e, "ontouchstart"))
        };
    d.prototype.destroy = function() {
        var t = this;
        t.$container.off(".fb.touch"), n(e).off(".fb.touch"), t.requestId && (i(t.requestId), t.requestId = null), t.tapped && (clearTimeout(t.tapped), t.tapped = null)
    }, d.prototype.ontouchstart = function(o) {
        var i = this,
            c = n(o.target),
            d = i.instance,
            u = d.current,
            f = u.$slide,
            p = u.$content,
            h = "touchstart" == o.type;
        if (h && i.$container.off("mousedown.fb.touch"), (!o.originalEvent || 2 != o.originalEvent.button) && f.length && c.length && !r(c) && !r(c.parent()) && (c.is("img") || !(o.originalEvent.clientX > c[0].clientWidth + c.offset().left))) {
            if (!u || d.isAnimating || u.$slide.hasClass("fancybox-animated")) return o.stopPropagation(), void o.preventDefault();
            i.realPoints = i.startPoints = a(o), i.startPoints.length && (u.touch && o.stopPropagation(), i.startEvent = o, i.canTap = !0, i.$target = c, i.$content = p, i.opts = u.opts.touch, i.isPanning = !1, i.isSwiping = !1, i.isZooming = !1, i.isScrolling = !1, i.canPan = d.canPan(), i.startTime = (new Date).getTime(), i.distanceX = i.distanceY = i.distance = 0, i.canvasWidth = Math.round(f[0].clientWidth), i.canvasHeight = Math.round(f[0].clientHeight), i.contentLastPos = null, i.contentStartPos = n.fancybox.getTranslate(i.$content) || {
                top: 0,
                left: 0
            }, i.sliderStartPos = n.fancybox.getTranslate(f), i.stagePos = n.fancybox.getTranslate(d.$refs.stage), i.sliderStartPos.top -= i.stagePos.top, i.sliderStartPos.left -= i.stagePos.left, i.contentStartPos.top -= i.stagePos.top, i.contentStartPos.left -= i.stagePos.left, n(e).off(".fb.touch").on(h ? "touchend.fb.touch touchcancel.fb.touch" : "mouseup.fb.touch mouseleave.fb.touch", n.proxy(i, "ontouchend")).on(h ? "touchmove.fb.touch" : "mousemove.fb.touch", n.proxy(i, "ontouchmove")), n.fancybox.isMobile && e.addEventListener("scroll", i.onscroll, !0), ((i.opts || i.canPan) && (c.is(i.$stage) || i.$stage.find(c).length) || (c.is(".fancybox-image") && o.preventDefault(), n.fancybox.isMobile && c.parents(".fancybox-caption").length)) && (i.isScrollable = l(c) || l(c.parent()), n.fancybox.isMobile && i.isScrollable || o.preventDefault(), (1 === i.startPoints.length || u.hasError) && (i.canPan ? (n.fancybox.stop(i.$content), i.isPanning = !0) : i.isSwiping = !0, i.$container.addClass("fancybox-is-grabbing")), 2 === i.startPoints.length && "image" === u.type && (u.isLoaded || u.$ghost) && (i.canTap = !1, i.isSwiping = !1, i.isPanning = !1, i.isZooming = !0, n.fancybox.stop(i.$content), i.centerPointStartX = .5 * (i.startPoints[0].x + i.startPoints[1].x) - n(t).scrollLeft(), i.centerPointStartY = .5 * (i.startPoints[0].y + i.startPoints[1].y) - n(t).scrollTop(), i.percentageOfImageAtPinchPointX = (i.centerPointStartX - i.contentStartPos.left) / i.contentStartPos.width, i.percentageOfImageAtPinchPointY = (i.centerPointStartY - i.contentStartPos.top) / i.contentStartPos.height, i.startDistanceBetweenFingers = s(i.startPoints[0], i.startPoints[1]))))
        }
    }, d.prototype.onscroll = function(t) {
        var n = this;
        n.isScrolling = !0, e.removeEventListener("scroll", n.onscroll, !0)
    }, d.prototype.ontouchmove = function(t) {
        var e = this;
        return void 0 !== t.originalEvent.buttons && 0 === t.originalEvent.buttons ? void e.ontouchend(t) : e.isScrolling ? void(e.canTap = !1) : (e.newPoints = a(t), void((e.opts || e.canPan) && e.newPoints.length && e.newPoints.length && (e.isSwiping && !0 === e.isSwiping || t.preventDefault(), e.distanceX = s(e.newPoints[0], e.startPoints[0], "x"), e.distanceY = s(e.newPoints[0], e.startPoints[0], "y"), e.distance = s(e.newPoints[0], e.startPoints[0]), e.distance > 0 && (e.isSwiping ? e.onSwipe(t) : e.isPanning ? e.onPan() : e.isZooming && e.onZoom()))))
    }, d.prototype.onSwipe = function(e) {
        var a, s = this,
            r = s.instance,
            c = s.isSwiping,
            l = s.sliderStartPos.left || 0;
        if (!0 !== c) "x" == c && (s.distanceX > 0 && (s.instance.group.length < 2 || 0 === s.instance.current.index && !s.instance.current.opts.loop) ? l += Math.pow(s.distanceX, .8) : s.distanceX < 0 && (s.instance.group.length < 2 || s.instance.current.index === s.instance.group.length - 1 && !s.instance.current.opts.loop) ? l -= Math.pow(-s.distanceX, .8) : l += s.distanceX), s.sliderLastPos = {
            top: "x" == c ? 0 : s.sliderStartPos.top + s.distanceY,
            left: l
        }, s.requestId && (i(s.requestId), s.requestId = null), s.requestId = o(function() {
            s.sliderLastPos && (n.each(s.instance.slides, function(t, e) {
                var o = e.pos - s.instance.currPos;
                n.fancybox.setTranslate(e.$slide, {
                    top: s.sliderLastPos.top,
                    left: s.sliderLastPos.left + o * s.canvasWidth + o * e.opts.gutter
                })
            }), s.$container.addClass("fancybox-is-sliding"))
        });
        else if (Math.abs(s.distance) > 10) {
            if (s.canTap = !1, r.group.length < 2 && s.opts.vertical ? s.isSwiping = "y" : r.isDragging || !1 === s.opts.vertical || "auto" === s.opts.vertical && n(t).width() > 800 ? s.isSwiping = "x" : (a = Math.abs(180 * Math.atan2(s.distanceY, s.distanceX) / Math.PI), s.isSwiping = a > 45 && a < 135 ? "y" : "x"), "y" === s.isSwiping && n.fancybox.isMobile && s.isScrollable) return void(s.isScrolling = !0);
            r.isDragging = s.isSwiping, s.startPoints = s.newPoints, n.each(r.slides, function(t, e) {
                var o, i;
                n.fancybox.stop(e.$slide), o = n.fancybox.getTranslate(e.$slide), i = n.fancybox.getTranslate(r.$refs.stage), e.$slide.css({
                    transform: "",
                    opacity: "",
                    "transition-duration": ""
                }).removeClass("fancybox-animated").removeClass(function(t, e) {
                    return (e.match(/(^|\s)fancybox-fx-\S+/g) || []).join(" ")
                }), e.pos === r.current.pos && (s.sliderStartPos.top = o.top - i.top, s.sliderStartPos.left = o.left - i.left), n.fancybox.setTranslate(e.$slide, {
                    top: o.top - i.top,
                    left: o.left - i.left
                })
            }), r.SlideShow && r.SlideShow.isActive && r.SlideShow.stop()
        }
    }, d.prototype.onPan = function() {
        var t = this;
        if (s(t.newPoints[0], t.realPoints[0]) < (n.fancybox.isMobile ? 10 : 5)) return void(t.startPoints = t.newPoints);
        t.canTap = !1, t.contentLastPos = t.limitMovement(), t.requestId && i(t.requestId), t.requestId = o(function() {
            n.fancybox.setTranslate(t.$content, t.contentLastPos)
        })
    }, d.prototype.limitMovement = function() {
        var t, e, n, o, i, a, s = this,
            r = s.canvasWidth,
            c = s.canvasHeight,
            l = s.distanceX,
            d = s.distanceY,
            u = s.contentStartPos,
            f = u.left,
            p = u.top,
            h = u.width,
            g = u.height;
        return i = h > r ? f + l : f, a = p + d, t = Math.max(0, .5 * r - .5 * h), e = Math.max(0, .5 * c - .5 * g), n = Math.min(r - h, .5 * r - .5 * h), o = Math.min(c - g, .5 * c - .5 * g), l > 0 && i > t && (i = t - 1 + Math.pow(-t + f + l, .8) || 0), l < 0 && i < n && (i = n + 1 - Math.pow(n - f - l, .8) || 0), d > 0 && a > e && (a = e - 1 + Math.pow(-e + p + d, .8) || 0), d < 0 && a < o && (a = o + 1 - Math.pow(o - p - d, .8) || 0), {
            top: a,
            left: i
        }
    }, d.prototype.limitPosition = function(t, e, n, o) {
        var i = this,
            a = i.canvasWidth,
            s = i.canvasHeight;
        return n > a ? (t = t > 0 ? 0 : t, t = t < a - n ? a - n : t) : t = Math.max(0, a / 2 - n / 2), o > s ? (e = e > 0 ? 0 : e, e = e < s - o ? s - o : e) : e = Math.max(0, s / 2 - o / 2), {
            top: e,
            left: t
        }
    }, d.prototype.onZoom = function() {
        var e = this,
            a = e.contentStartPos,
            r = a.width,
            c = a.height,
            l = a.left,
            d = a.top,
            u = s(e.newPoints[0], e.newPoints[1]),
            f = u / e.startDistanceBetweenFingers,
            p = Math.floor(r * f),
            h = Math.floor(c * f),
            g = (r - p) * e.percentageOfImageAtPinchPointX,
            b = (c - h) * e.percentageOfImageAtPinchPointY,
            m = (e.newPoints[0].x + e.newPoints[1].x) / 2 - n(t).scrollLeft(),
            v = (e.newPoints[0].y + e.newPoints[1].y) / 2 - n(t).scrollTop(),
            y = m - e.centerPointStartX,
            x = v - e.centerPointStartY,
            w = l + (g + y),
            $ = d + (b + x),
            S = {
                top: $,
                left: w,
                scaleX: f,
                scaleY: f
            };
        e.canTap = !1, e.newWidth = p, e.newHeight = h, e.contentLastPos = S, e.requestId && i(e.requestId), e.requestId = o(function() {
            n.fancybox.setTranslate(e.$content, e.contentLastPos)
        })
    }, d.prototype.ontouchend = function(t) {
        var o = this,
            s = o.isSwiping,
            r = o.isPanning,
            c = o.isZooming,
            l = o.isScrolling;
        if (o.endPoints = a(t), o.dMs = Math.max((new Date).getTime() - o.startTime, 1), o.$container.removeClass("fancybox-is-grabbing"), n(e).off(".fb.touch"), e.removeEventListener("scroll", o.onscroll, !0), o.requestId && (i(o.requestId), o.requestId = null), o.isSwiping = !1, o.isPanning = !1, o.isZooming = !1, o.isScrolling = !1, o.instance.isDragging = !1, o.canTap) return o.onTap(t);
        o.speed = 100, o.velocityX = o.distanceX / o.dMs * .5, o.velocityY = o.distanceY / o.dMs * .5, r ? o.endPanning() : c ? o.endZooming() : o.endSwiping(s, l)
    }, d.prototype.endSwiping = function(t, e) {
        var o = this,
            i = !1,
            a = o.instance.group.length,
            s = Math.abs(o.distanceX),
            r = "x" == t && a > 1 && (o.dMs > 130 && s > 10 || s > 50);
        o.sliderLastPos = null, "y" == t && !e && Math.abs(o.distanceY) > 50 ? (n.fancybox.animate(o.instance.current.$slide, {
            top: o.sliderStartPos.top + o.distanceY + 150 * o.velocityY,
            opacity: 0
        }, 200), i = o.instance.close(!0, 250)) : r && o.distanceX > 0 ? i = o.instance.previous(300) : r && o.distanceX < 0 && (i = o.instance.next(300)), !1 !== i || "x" != t && "y" != t || o.instance.centerSlide(200), o.$container.removeClass("fancybox-is-sliding")
    }, d.prototype.endPanning = function() {
        var t, e, o, i = this;
        i.contentLastPos && (!1 === i.opts.momentum || i.dMs > 350 ? (t = i.contentLastPos.left, e = i.contentLastPos.top) : (t = i.contentLastPos.left + 500 * i.velocityX, e = i.contentLastPos.top + 500 * i.velocityY), o = i.limitPosition(t, e, i.contentStartPos.width, i.contentStartPos.height), o.width = i.contentStartPos.width, o.height = i.contentStartPos.height, n.fancybox.animate(i.$content, o, 366))
    }, d.prototype.endZooming = function() {
        var t, e, o, i, a = this,
            s = a.instance.current,
            r = a.newWidth,
            c = a.newHeight;
        a.contentLastPos && (t = a.contentLastPos.left, e = a.contentLastPos.top, i = {
            top: e,
            left: t,
            width: r,
            height: c,
            scaleX: 1,
            scaleY: 1
        }, n.fancybox.setTranslate(a.$content, i), r < a.canvasWidth && c < a.canvasHeight ? a.instance.scaleToFit(150) : r > s.width || c > s.height ? a.instance.scaleToActual(a.centerPointStartX, a.centerPointStartY, 150) : (o = a.limitPosition(t, e, r, c), n.fancybox.animate(a.$content, o, 150)))
    }, d.prototype.onTap = function(e) {
        var o, i = this,
            s = n(e.target),
            r = i.instance,
            c = r.current,
            l = e && a(e) || i.startPoints,
            d = l[0] ? l[0].x - n(t).scrollLeft() - i.stagePos.left : 0,
            u = l[0] ? l[0].y - n(t).scrollTop() - i.stagePos.top : 0,
            f = function(t) {
                var o = c.opts[t];
                if (n.isFunction(o) && (o = o.apply(r, [c, e])), o) switch (o) {
                    case "close":
                        r.close(i.startEvent);
                        break;
                    case "toggleControls":
                        r.toggleControls();
                        break;
                    case "next":
                        r.next();
                        break;
                    case "nextOrClose":
                        r.group.length > 1 ? r.next() : r.close(i.startEvent);
                        break;
                    case "zoom":
                        "image" == c.type && (c.isLoaded || c.$ghost) && (r.canPan() ? r.scaleToFit() : r.isScaledDown() ? r.scaleToActual(d, u) : r.group.length < 2 && r.close(i.startEvent))
                }
            };
        if ((!e.originalEvent || 2 != e.originalEvent.button) && (s.is("img") || !(d > s[0].clientWidth + s.offset().left))) {
            if (s.is(".fancybox-bg,.fancybox-inner,.fancybox-outer,.fancybox-container")) o = "Outside";
            else if (s.is(".fancybox-slide")) o = "Slide";
            else {
                if (!r.current.$content || !r.current.$content.find(s).addBack().filter(s).length) return;
                o = "Content"
            }
            if (i.tapped) {
                if (clearTimeout(i.tapped), i.tapped = null, Math.abs(d - i.tapX) > 50 || Math.abs(u - i.tapY) > 50) return this;
                f("dblclick" + o)
            } else i.tapX = d, i.tapY = u, c.opts["dblclick" + o] && c.opts["dblclick" + o] !== c.opts["click" + o] ? i.tapped = setTimeout(function() {
                i.tapped = null, r.isAnimating || f("click" + o)
            }, 500) : f("click" + o);
            return this
        }
    }, n(e).on("onActivate.fb", function(t, e) {
        e && !e.Guestures && (e.Guestures = new d(e))
    }).on("beforeClose.fb", function(t, e) {
        e && e.Guestures && e.Guestures.destroy()
    })
}(window, document, jQuery),
function(t, e) {
    "use strict";
    e.extend(!0, e.fancybox.defaults, {
        btnTpl: {
            slideShow: '<button data-fancybox-play class="fancybox-button fancybox-button--play" title="{{PLAY_START}}"><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M6.5 5.4v13.2l11-6.6z"/></svg><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M8.33 5.75h2.2v12.5h-2.2V5.75zm5.15 0h2.2v12.5h-2.2V5.75z"/></svg></button>'
        },
        slideShow: {
            autoStart: !1,
            speed: 3e3,
            progress: !0
        }
    });
    var n = function(t) {
        this.instance = t, this.init()
    };
    e.extend(n.prototype, {
        timer: null,
        isActive: !1,
        $button: null,
        init: function() {
            var t = this,
                n = t.instance,
                o = n.group[n.currIndex].opts.slideShow;
            t.$button = n.$refs.toolbar.find("[data-fancybox-play]").on("click", function() {
                t.toggle()
            }), n.group.length < 2 || !o ? t.$button.hide() : o.progress && (t.$progress = e('<div class="fancybox-progress"></div>').appendTo(n.$refs.inner))
        },
        set: function(t) {
            var n = this,
                o = n.instance,
                i = o.current;
            i && (!0 === t || i.opts.loop || o.currIndex < o.group.length - 1) ? n.isActive && "video" !== i.contentType && (n.$progress && e.fancybox.animate(n.$progress.show(), {
                scaleX: 1
            }, i.opts.slideShow.speed), n.timer = setTimeout(function() {
                o.current.opts.loop || o.current.index != o.group.length - 1 ? o.next() : o.jumpTo(0)
            }, i.opts.slideShow.speed)) : (n.stop(), o.idleSecondsCounter = 0, o.showControls())
        },
        clear: function() {
            var t = this;
            clearTimeout(t.timer), t.timer = null, t.$progress && t.$progress.removeAttr("style").hide()
        },
        start: function() {
            var t = this,
                e = t.instance.current;
            e && (t.$button.attr("title", (e.opts.i18n[e.opts.lang] || e.opts.i18n.en).PLAY_STOP).removeClass("fancybox-button--play").addClass("fancybox-button--pause"), t.isActive = !0, e.isComplete && t.set(!0), t.instance.trigger("onSlideShowChange", !0))
        },
        stop: function() {
            var t = this,
                e = t.instance.current;
            t.clear(), t.$button.attr("title", (e.opts.i18n[e.opts.lang] || e.opts.i18n.en).PLAY_START).removeClass("fancybox-button--pause").addClass("fancybox-button--play"), t.isActive = !1, t.instance.trigger("onSlideShowChange", !1), t.$progress && t.$progress.removeAttr("style").hide()
        },
        toggle: function() {
            var t = this;
            t.isActive ? t.stop() : t.start()
        }
    }), e(t).on({
        "onInit.fb": function(t, e) {
            e && !e.SlideShow && (e.SlideShow = new n(e))
        },
        "beforeShow.fb": function(t, e, n, o) {
            var i = e && e.SlideShow;
            o ? i && n.opts.slideShow.autoStart && i.start() : i && i.isActive && i.clear()
        },
        "afterShow.fb": function(t, e, n) {
            var o = e && e.SlideShow;
            o && o.isActive && o.set()
        },
        "afterKeydown.fb": function(n, o, i, a, s) {
            var r = o && o.SlideShow;
            !r || !i.opts.slideShow || 80 !== s && 32 !== s || e(t.activeElement).is("button,a,input") || (a.preventDefault(), r.toggle())
        },
        "beforeClose.fb onDeactivate.fb": function(t, e) {
            var n = e && e.SlideShow;
            n && n.stop()
        }
    }), e(t).on("visibilitychange", function() {
        var n = e.fancybox.getInstance(),
            o = n && n.SlideShow;
        o && o.isActive && (t.hidden ? o.clear() : o.set())
    })
}(document, jQuery),
function(t, e) {
    "use strict";
    var n = function() {
        for (var e = [
                ["requestFullscreen", "exitFullscreen", "fullscreenElement", "fullscreenEnabled", "fullscreenchange", "fullscreenerror"],
                ["webkitRequestFullscreen", "webkitExitFullscreen", "webkitFullscreenElement", "webkitFullscreenEnabled", "webkitfullscreenchange", "webkitfullscreenerror"],
                ["webkitRequestFullScreen", "webkitCancelFullScreen", "webkitCurrentFullScreenElement", "webkitCancelFullScreen", "webkitfullscreenchange", "webkitfullscreenerror"],
                ["mozRequestFullScreen", "mozCancelFullScreen", "mozFullScreenElement", "mozFullScreenEnabled", "mozfullscreenchange", "mozfullscreenerror"],
                ["msRequestFullscreen", "msExitFullscreen", "msFullscreenElement", "msFullscreenEnabled", "MSFullscreenChange", "MSFullscreenError"]
            ], n = {}, o = 0; o < e.length; o++) {
            var i = e[o];
            if (i && i[1] in t) {
                for (var a = 0; a < i.length; a++) n[e[0][a]] = i[a];
                return n
            }
        }
        return !1
    }();
    if (n) {
        var o = {
            request: function(e) {
                e = e || t.documentElement, e[n.requestFullscreen](e.ALLOW_KEYBOARD_INPUT)
            },
            exit: function() {
                t[n.exitFullscreen]()
            },
            toggle: function(e) {
                e = e || t.documentElement, this.isFullscreen() ? this.exit() : this.request(e)
            },
            isFullscreen: function() {
                return Boolean(t[n.fullscreenElement])
            },
            enabled: function() {
                return Boolean(t[n.fullscreenEnabled])
            }
        };
        e.extend(!0, e.fancybox.defaults, {
            btnTpl: {
                fullScreen: '<button data-fancybox-fullscreen class="fancybox-button fancybox-button--fsenter" title="{{FULL_SCREEN}}"><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M7 14H5v5h5v-2H7v-3zm-2-4h2V7h3V5H5v5zm12 7h-3v2h5v-5h-2v3zM14 5v2h3v3h2V5h-5z"/></svg><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M5 16h3v3h2v-5H5zm3-8H5v2h5V5H8zm6 11h2v-3h3v-2h-5zm2-11V5h-2v5h5V8z"/></svg></button>'
            },
            fullScreen: {
                autoStart: !1
            }
        }), e(t).on(n.fullscreenchange, function() {
            var t = o.isFullscreen(),
                n = e.fancybox.getInstance();
            n && (n.current && "image" === n.current.type && n.isAnimating && (n.isAnimating = !1, n.update(!0, !0, 0), n.isComplete || n.complete()), n.trigger("onFullscreenChange", t), n.$refs.container.toggleClass("fancybox-is-fullscreen", t), n.$refs.toolbar.find("[data-fancybox-fullscreen]").toggleClass("fancybox-button--fsenter", !t).toggleClass("fancybox-button--fsexit", t))
        })
    }
    e(t).on({
        "onInit.fb": function(t, e) {
            var i;
            if (!n) return void e.$refs.toolbar.find("[data-fancybox-fullscreen]").remove();
            e && e.group[e.currIndex].opts.fullScreen ? (i = e.$refs.container, i.on("click.fb-fullscreen", "[data-fancybox-fullscreen]", function(t) {
                t.stopPropagation(), t.preventDefault(), o.toggle()
            }), e.opts.fullScreen && !0 === e.opts.fullScreen.autoStart && o.request(), e.FullScreen = o) : e && e.$refs.toolbar.find("[data-fancybox-fullscreen]").hide()
        },
        "afterKeydown.fb": function(t, e, n, o, i) {
            e && e.FullScreen && 70 === i && (o.preventDefault(), e.FullScreen.toggle())
        },
        "beforeClose.fb": function(t, e) {
            e && e.FullScreen && e.$refs.container.hasClass("fancybox-is-fullscreen") && o.exit()
        }
    })
}(document, jQuery),
function(t, e) {
    "use strict";
    var n = "fancybox-thumbs";
    e.fancybox.defaults = e.extend(!0, {
        btnTpl: {
            thumbs: '<button data-fancybox-thumbs class="fancybox-button fancybox-button--thumbs" title="{{THUMBS}}"><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M14.59 14.59h3.76v3.76h-3.76v-3.76zm-4.47 0h3.76v3.76h-3.76v-3.76zm-4.47 0h3.76v3.76H5.65v-3.76zm8.94-4.47h3.76v3.76h-3.76v-3.76zm-4.47 0h3.76v3.76h-3.76v-3.76zm-4.47 0h3.76v3.76H5.65v-3.76zm8.94-4.47h3.76v3.76h-3.76V5.65zm-4.47 0h3.76v3.76h-3.76V5.65zm-4.47 0h3.76v3.76H5.65V5.65z"/></svg></button>'
        },
        thumbs: {
            autoStart: !1,
            hideOnClose: !0,
            parentEl: ".fancybox-container",
            axis: "y"
        }
    }, e.fancybox.defaults);
    var o = function(t) {
        this.init(t)
    };
    e.extend(o.prototype, {
        $button: null,
        $grid: null,
        $list: null,
        isVisible: !1,
        isActive: !1,
        init: function(t) {
            var e = this,
                n = t.group,
                o = 0;
            e.instance = t, e.opts = n[t.currIndex].opts.thumbs, t.Thumbs = e, e.$button = t.$refs.toolbar.find("[data-fancybox-thumbs]");
            for (var i = 0, a = n.length; i < a && (n[i].thumb && o++, !(o > 1)); i++);
            o > 1 && e.opts ? (e.$button.removeAttr("style").on("click", function() {
                e.toggle()
            }), e.isActive = !0) : e.$button.hide()
        },
        create: function() {
            var t, o = this,
                i = o.instance,
                a = o.opts.parentEl,
                s = [];
            o.$grid || (o.$grid = e('<div class="' + n + " " + n + "-" + o.opts.axis + '"></div>').appendTo(i.$refs.container.find(a).addBack().filter(a)), o.$grid.on("click", "a", function() {
                i.jumpTo(e(this).attr("data-index"))
            })), o.$list || (o.$list = e('<div class="' + n + '__list">').appendTo(o.$grid)), e.each(i.group, function(e, n) {
                t = n.thumb, t || "image" !== n.type || (t = n.src), s.push('<a href="javascript:;" tabindex="0" data-index="' + e + '"' + (t && t.length ? ' style="background-image:url(' + t + ')"' : 'class="fancybox-thumbs-missing"') + "></a>")
            }), o.$list[0].innerHTML = s.join(""), "x" === o.opts.axis && o.$list.width(parseInt(o.$grid.css("padding-right"), 10) + i.group.length * o.$list.children().eq(0).outerWidth(!0))
        },
        focus: function(t) {
            var e, n, o = this,
                i = o.$list,
                a = o.$grid;
            o.instance.current && (e = i.children().removeClass("fancybox-thumbs-active").filter('[data-index="' + o.instance.current.index + '"]').addClass("fancybox-thumbs-active"), n = e.position(), "y" === o.opts.axis && (n.top < 0 || n.top > i.height() - e.outerHeight()) ? i.stop().animate({
                scrollTop: i.scrollTop() + n.top
            }, t) : "x" === o.opts.axis && (n.left < a.scrollLeft() || n.left > a.scrollLeft() + (a.width() - e.outerWidth())) && i.parent().stop().animate({
                scrollLeft: n.left
            }, t))
        },
        update: function() {
            var t = this;
            t.instance.$refs.container.toggleClass("fancybox-show-thumbs", this.isVisible), t.isVisible ? (t.$grid || t.create(), t.instance.trigger("onThumbsShow"), t.focus(0)) : t.$grid && t.instance.trigger("onThumbsHide"), t.instance.update()
        },
        hide: function() {
            this.isVisible = !1, this.update()
        },
        show: function() {
            this.isVisible = !0, this.update()
        },
        toggle: function() {
            this.isVisible = !this.isVisible, this.update()
        }
    }), e(t).on({
        "onInit.fb": function(t, e) {
            var n;
            e && !e.Thumbs && (n = new o(e), n.isActive && !0 === n.opts.autoStart && n.show())
        },
        "beforeShow.fb": function(t, e, n, o) {
            var i = e && e.Thumbs;
            i && i.isVisible && i.focus(o ? 0 : 250)
        },
        "afterKeydown.fb": function(t, e, n, o, i) {
            var a = e && e.Thumbs;
            a && a.isActive && 71 === i && (o.preventDefault(), a.toggle())
        },
        "beforeClose.fb": function(t, e) {
            var n = e && e.Thumbs;
            n && n.isVisible && !1 !== n.opts.hideOnClose && n.$grid.hide()
        }
    })
}(document, jQuery),
function(t, e) {
    "use strict";

    function n(t) {
        var e = {
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#39;",
            "/": "&#x2F;",
            "`": "&#x60;",
            "=": "&#x3D;"
        };
        return String(t).replace(/[&<>"'`=\/]/g, function(t) {
            return e[t]
        })
    }
    e.extend(!0, e.fancybox.defaults, {
        btnTpl: {
            share: '<button data-fancybox-share class="fancybox-button fancybox-button--share" title="{{SHARE}}"><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="M2.55 19c1.4-8.4 9.1-9.8 11.9-9.8V5l7 7-7 6.3v-3.5c-2.8 0-10.5 2.1-11.9 4.2z"/></svg></button>'
        },
        share: {
            url: function(t, e) {
                return !t.currentHash && "inline" !== e.type && "html" !== e.type && (e.origSrc || e.src) || window.location
            },
            tpl: '<div class="fancybox-share"><h1>{{SHARE}}</h1><p><a class="fancybox-share__button fancybox-share__button--fb" href="https://www.facebook.com/sharer/sharer.php?u={{url}}"><svg viewBox="0 0 512 512" xmlns="http://www.w3.org/2000/svg"><path d="m287 456v-299c0-21 6-35 35-35h38v-63c-7-1-29-3-55-3-54 0-91 33-91 94v306m143-254h-205v72h196" /></svg><span>Facebook</span></a><a class="fancybox-share__button fancybox-share__button--tw" href="https://twitter.com/intent/tweet?url={{url}}&text={{descr}}"><svg viewBox="0 0 512 512" xmlns="http://www.w3.org/2000/svg"><path d="m456 133c-14 7-31 11-47 13 17-10 30-27 37-46-15 10-34 16-52 20-61-62-157-7-141 75-68-3-129-35-169-85-22 37-11 86 26 109-13 0-26-4-37-9 0 39 28 72 65 80-12 3-25 4-37 2 10 33 41 57 77 57-42 30-77 38-122 34 170 111 378-32 359-208 16-11 30-25 41-42z" /></svg><span>Twitter</span></a><a class="fancybox-share__button fancybox-share__button--pt" href="https://www.pinterest.com/pin/create/button/?url={{url}}&description={{descr}}&media={{media}}"><svg viewBox="0 0 512 512" xmlns="http://www.w3.org/2000/svg"><path d="m265 56c-109 0-164 78-164 144 0 39 15 74 47 87 5 2 10 0 12-5l4-19c2-6 1-8-3-13-9-11-15-25-15-45 0-58 43-110 113-110 62 0 96 38 96 88 0 67-30 122-73 122-24 0-42-19-36-44 6-29 20-60 20-81 0-19-10-35-31-35-25 0-44 26-44 60 0 21 7 36 7 36l-30 125c-8 37-1 83 0 87 0 3 4 4 5 2 2-3 32-39 42-75l16-64c8 16 31 29 56 29 74 0 124-67 124-157 0-69-58-132-146-132z" fill="#fff"/></svg><span>Pinterest</span></a></p><p><input class="fancybox-share__input" type="text" value="{{url_raw}}" onclick="select()" /></p></div>'
        }
    }), e(t).on("click", "[data-fancybox-share]", function() {
        var t, o, i = e.fancybox.getInstance(),
            a = i.current || null;
        a && ("function" === e.type(a.opts.share.url) && (t = a.opts.share.url.apply(a, [i, a])), o = a.opts.share.tpl.replace(/\{\{media\}\}/g, "image" === a.type ? encodeURIComponent(a.src) : "").replace(/\{\{url\}\}/g, encodeURIComponent(t)).replace(/\{\{url_raw\}\}/g, n(t)).replace(/\{\{descr\}\}/g, i.$caption ? encodeURIComponent(i.$caption.text()) : ""), e.fancybox.open({
            src: i.translate(i, o),
            type: "html",
            opts: {
                touch: !1,
                animationEffect: !1,
                afterLoad: function(t, e) {
                    i.$refs.container.one("beforeClose.fb", function() {
                        t.close(null, 0)
                    }), e.$content.find(".fancybox-share__button").click(function() {
                        return window.open(this.href, "Share", "width=550, height=450"), !1
                    })
                },
                mobile: {
                    autoFocus: !1
                }
            }
        }))
    })
}(document, jQuery),
function(t, e, n) {
    "use strict";

    function o() {
        var e = t.location.hash.substr(1),
            n = e.split("-"),
            o = n.length > 1 && /^\+?\d+$/.test(n[n.length - 1]) ? parseInt(n.pop(-1), 10) || 1 : 1,
            i = n.join("-");
        return {
            hash: e,
            index: o < 1 ? 1 : o,
            gallery: i
        }
    }

    function i(t) {
        "" !== t.gallery && n("[data-fancybox='" + n.escapeSelector(t.gallery) + "']").eq(t.index - 1).focus().trigger("click.fb-start")
    }

    function a(t) {
        var e, n;
        return !!t && (e = t.current ? t.current.opts : t.opts, "" !== (n = e.hash || (e.$orig ? e.$orig.data("fancybox") || e.$orig.data("fancybox-trigger") : "")) && n)
    }
    n.escapeSelector || (n.escapeSelector = function(t) {
        return (t + "").replace(/([\0-\x1f\x7f]|^-?\d)|^-$|[^\x80-\uFFFF\w-]/g, function(t, e) {
            return e ? "\0" === t ? "�" : t.slice(0, -1) + "\\" + t.charCodeAt(t.length - 1).toString(16) + " " : "\\" + t
        })
    }), n(function() {
        !1 !== n.fancybox.defaults.hash && (n(e).on({
            "onInit.fb": function(t, e) {
                var n, i;
                !1 !== e.group[e.currIndex].opts.hash && (n = o(), (i = a(e)) && n.gallery && i == n.gallery && (e.currIndex = n.index - 1))
            },
            "beforeShow.fb": function(n, o, i, s) {
                var r;
                i && !1 !== i.opts.hash && (r = a(o)) && (o.currentHash = r + (o.group.length > 1 ? "-" + (i.index + 1) : ""), t.location.hash !== "#" + o.currentHash && (s && !o.origHash && (o.origHash = t.location.hash), o.hashTimer && clearTimeout(o.hashTimer), o.hashTimer = setTimeout(function() {
                    "replaceState" in t.history ? (t.history[s ? "pushState" : "replaceState"]({}, e.title, t.location.pathname + t.location.search + "#" + o.currentHash), s && (o.hasCreatedHistory = !0)) : t.location.hash = o.currentHash, o.hashTimer = null
                }, 300)))
            },
            "beforeClose.fb": function(n, o, i) {
                i && !1 !== i.opts.hash && (clearTimeout(o.hashTimer), o.currentHash && o.hasCreatedHistory ? t.history.back() : o.currentHash && ("replaceState" in t.history ? t.history.replaceState({}, e.title, t.location.pathname + t.location.search + (o.origHash || "")) : t.location.hash = o.origHash), o.currentHash = null)
            }
        }), n(t).on("hashchange.fb", function() {
            var t = o(),
                e = null;
            n.each(n(".fancybox-container").get().reverse(), function(t, o) {
                var i = n(o).data("FancyBox");
                if (i && i.currentHash) return e = i, !1
            }), e ? e.currentHash === t.gallery + "-" + t.index || 1 === t.index && e.currentHash == t.gallery || (e.currentHash = null, e.close()) : "" !== t.gallery && i(t)
        }), setTimeout(function() {
            n.fancybox.getInstance() || i(o())
        }, 50))
    })
}(window, document, jQuery),
function(t, e) {
    "use strict";
    var n = (new Date).getTime();
    e(t).on({
        "onInit.fb": function(t, e, o) {
            e.$refs.stage.on("mousewheel DOMMouseScroll wheel MozMousePixelScroll", function(t) {
                var o = e.current,
                    i = (new Date).getTime();
                e.group.length < 2 || !1 === o.opts.wheel || "auto" === o.opts.wheel && "image" !== o.type || (t.preventDefault(), t.stopPropagation(), o.$slide.hasClass("fancybox-animated") || (t = t.originalEvent || t, i - n < 250 || (n = i, e[(-t.deltaY || -t.deltaX || t.wheelDelta || -t.detail) < 0 ? "next" : "previous"]())))
            })
        }
    })
}(document, jQuery);;
$(function() {
    const $body = $('body');
    let timer = null;
    let videoId = 0;
    let videoPromises = [];
    $body.on('mouseenter', 'a.video', playVideo).on('mouseleave', 'a.video', pauseVideo);

    function playVideo() {
        if ($body.hasClass('no-autoplay')) {
            return false;
        }
        const $this = $(this);
        const $video = $this.find('video');
        const videoObject = $video.get(0);
        if ($video.length > 0) {
            if ($this.hasClass('played')) {
                videoObject.play();
            } else {
                timer = setTimeout(() => {
                    $video.data('video-id', videoId);
                    const promise = videoObject.play();
                    if (promise) {
                        videoPromises[videoId++] = promise;
                    } else {
                        $body.addClass('no-autoplay').off('mouseenter', 'a.video').off('mouseleave', 'a.video');
                        return;
                    }
                    videoObject.oncanplay = function() {
                        $this.addClass('is-playable');
                        if (!$this.hasClass('played')) {
                            $this.addClass('played');
                        }
                    }
                }, window.isMobile ? 0 : 200);
            }
            $this.data('title', $this.attr('title'));
            $this.removeAttr('title');
        }
    }

    function pauseVideo() {
        const $this = $(this);
        const $video = $this.find('video');
        if (timer) {
            clearTimeout(timer);
        }
        if ($video.length > 0) {
            if ($video.data('video-id')) {
                const currentVideoId = parseInt($video.data('video-id'));
                videoPromises[currentVideoId].then(function() {
                    $video.get(0).pause();
                    delete videoPromises[currentVideoId];
                    $video.data('video-id', false);
                })
            } else {
                $video.get(0).pause();
            }
        }
        $this.attr('title', $this.data('title'));
        $this.removeData('title');
    }
});;

function formatPreorderDate(availableDate) {
    let availDays = Math.ceil((availableDate - (Date.now() / 1000)) / 86400);
    if (availDays >= 30 || availDays <= -2) {
        return moment(availableDate * 1000).format("MMMM Do YYYY");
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
            const $this = $(this);
            let data = {
                width: 'style'
            };
            if (!$this.hasClass('searchable')) {
                data['minimumResultsForSearch'] = -1;
            }
            $this.select2(data).maximizeSelect2Height({
                cushion: 40
            });
        });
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
$(function() {
    window.cart_app = new Vue({
        name: 'Cart',
        el: $('#cart-app').length ? '#cart-app' : null,
        delimiters: ['%%', '%%'],
        mixins: [Mixins.usid],
        data() {
            return {
                counter: window.cartCounter
            };
        },
        computed: {
            readableCounter() {
                return this.counter > 99 ? '99+' : this.counter;
            }
        },
        watch: {
            counter() {
                this.$nextTick(() => {
                    $(this.$el).pulse({
                        times: 2,
                        duration: 150
                    });
                });
            }
        },
        methods: {
            add(productId, isFromWishlist, callback) {
                return this._doCartAjax({
                    process: 'cartAdd',
                    productId: productId,
                    isFromWishlist: isFromWishlist ? 1 : 0
                }, callback);
            },
            updateQuantity(productId, quantity, callback) {
                return this._doCartAjax({
                    process: 'cartUpdateQuantity',
                    productId: productId,
                    quantity: quantity
                }, callback);
            },
            moveToWishlist(productId, callback) {
                return this._doCartAjax({
                    process: 'cartMoveToWishlist',
                    productId: productId,
                }, callback);
            },
            _doCartAjax(postData, callback) {
                const self = this;
                postData.usid = this.getUsid();
                return $.ajax({
                    type: 'POST',
                    url: window.location.href,
                    data: postData,
                    dataType: 'json',
                    success: function(data) {
                        if (data.success) {
                            self.counter = data.counter;
                        } else if (data.error) {
                            alert(data.error);
                        }
                        if (callback) {
                            callback(data);
                        }
                    }
                });
            }
        }
    });
});;
$(document).ready(function() {
    $('.geo-selected').click(function() {
        $.fancybox.open({
            src: '#user-geo',
            animationDuration: 0,
            touch: false,
            autoFocus: false
        });
    });
});;
$(function() {
    const $nav = $('.top-marker'),
        $headerContainer = $('body, .header-container, .nav-panel'),
        $loginContainer = $('.login-container'),
        $body = $('body');
    let $header = $('.parallax');
    $header.ready(function() {
        $header = $('.parallax');
        $(document).scroll(function() {
            $header.css('background-position', '50% calc(50% + ' + ($(window).scrollTop() / 4) + 'px)');
            $headerContainer.toggleClass('scrolled', $(window).scrollTop() > $nav.height());
        });
    });
    headerHeightCallback = function() {
        const $activeNav = $('.nav.active .nav-panel .content'),
            $burgerMenu = $loginContainer.find('.panel ul'),
            scrollTop = $(window).scrollTop();
        if ($activeNav.length > 0 && ($activeNav.outerHeight() + $activeNav.offset().top - scrollTop) > window.innerHeight) {
            $activeNav.css('height', window.innerHeight - $activeNav.offset().top + scrollTop - 10).css('overflow', 'auto');
            $body.addClass('fixed');
        } else if ($burgerMenu.length > 0 && ($burgerMenu.outerHeight() + $burgerMenu.offset().top - scrollTop) > window.innerHeight) {
            $burgerMenu.css('height', window.innerHeight - $burgerMenu.offset().top + scrollTop - 30).css('overflow', 'auto');
        }
    };
    const resetHeaderHeight = function() {
        $('.nav.active .nav-panel .content').css('height', 'auto').css('overflow', 'initial');
        $loginContainer.find('.panel ul').css('height', 'auto').css('overflow', 'initial');
    };
    $(window).resize(function() {
        resetHeaderHeight();
        setTimeout(headerHeightCallback, 100);
    });
    if ($(window).scrollTop() > $nav.height()) {
        $headerContainer.addClass('scrolled');
    }
    $loginContainer.click(function(e) {
        const target = e.target;
        const isBurgerIcon = target.classList.contains('burger');
        if ('A' === target.nodeName && !isBurgerIcon) {
            closeLoginMenu();
            return;
        }
        if ('A' !== target.nodeName || isBurgerIcon) {
            e.preventDefault();
        }
        $(this).toggleClass('active');
        headerHeightCallback();
    });
    const closeLoginMenu = function() {
        const $activeLoginContainer = $('.login-container.active');
        if (0 === $activeLoginContainer.length) {
            return;
        }
        $activeLoginContainer.removeClass('active');
        $activeLoginContainer.removeClass('back');
        resetHeaderHeight();
    };
    $loginContainer.mouseleave(function() {
        if (window.isMobile) {
            return;
        }
        closeLoginMenu();
    });
    const $navs = $('.nav');
    const closeNavCallback = function() {
        const $activeNav = $('.nav.active');
        if (0 === $activeNav.length) {
            return;
        }
        $('.search-input').removeClass('back');
        resetHeaderHeight();
        if ($body.hasClass('fixed')) {
            $body.removeClass('fixed');
        }
        $activeNav.removeClass('active');
    };
    $navs.click(function(e) {
        const $this = $(this);
        if ($this.hasClass('active')) {
            const $navButton = $(this).find('a.access'),
                target = e.target;
            if ('A' === target.nodeName || $navButton.is(target) || $navButton.has(target).length > 0) {
                closeNavCallback();
            }
        } else {
            if (window.isMobile) {
                closeNavCallback();
            }
            $this.addClass('active');
            headerHeightCallback();
        }
    });
    $(document).click(function(e) {
        if (!window.isMobile) {
            return;
        }
        const $activeNav = $('.nav.active');
        const $activeLoginContainer = $('.login-container.active');
        const target = e.target;
        if ((0 === $activeNav.length || $activeNav.is(target) || $activeNav.has(target).length > 0) && (0 === $activeLoginContainer.length || $activeLoginContainer.is(target) || $activeLoginContainer.has(target).length > 0)) {
            return true;
        }
        e.preventDefault();
        closeNavCallback();
        closeLoginMenu();
        return false;
    });
    $navs.mouseleave(function() {
        if (window.isMobile) {
            return;
        }
        closeNavCallback();
    });
    const $regionSelect = $('.region-select');
    if ($regionSelect.length) {
        $body.addClass('region');
        $('.footer-container').after('<div class="region-spacer"></div>');
        $('.region-spacer').css('height', $regionSelect.outerHeight());
    }
    if ($body.hasClass('neon')) {
        $('.neon-toggle').addClass('checked');
    } else {
        $('.neon-toggle').removeClass('checked');
    }
    $('.switch-theme').click(function() {
        $body.toggleClass('neon');
        $('.neon-toggle').toggleClass('checked');
        if ($body.hasClass('neon')) {
            $.ajax({
                url: window.location.href,
                type: 'POST',
                data: {
                    process: 'set-cookie-neon',
                },
                dataType: 'JSON'
            });
        } else {
            $.ajax({
                url: window.location.href,
                type: 'POST',
                data: {
                    process: 'remove-cookie-neon',
                },
                dataType: 'JSON'
            });
        }
        return false;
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
    $('body:not(.no-autoplay) .listing-games .cover').on('mouseenter', function() {
        $(this).removeAttr('title');
    });

    function setUserRegionCookie(regionCode) {
        $.cookie('user_region', regionCode, {
            path: '/',
            expires: 365
        });
        window.location.reload();
    }
    $('.validate-user-region').click(function() {
        setUserRegionCookie($('#select-region-banner').val());
    });
    $('.close-user-region').click(function() {
        setUserRegionCookie($('input[name="geoipCountryCode"]').val());
    });
    $('.settings-user-region').change(function() {
        setUserRegionCookie($(this).val());
    });
});;
var loginError = 0;
$(function() {
    $('#loginbox-register .manual').click(function() {
        $('.already').toggleClass('inactive');
        $('.create').toggleClass('active');
        $('.wallpaper').toggleClass('inactive');
        $('.register').toggleClass('wide');
    });
    $(document).on('focus', '.ig-login-email', function() {
        if (!this.has_type)
            this.value = '';
    }).on('blur', '.ig-login-email', function() {
        if (!this.value)
            this.value = 'Email';
        else
            this.has_type = true;
    });
    $(document).on('focus', '.ig-login-pass', function() {
        if (!this.has_type)
            this.value = '';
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
    $(document).on('submit', '.ig-login-form', function() {
        const $form = $(this);
        if (!$form.get(0).checkValidity || $form.get(0).checkValidity()) {
            if (window.bxgraph && window.bxgraph.IDs)
                $('<input type="hidden" name="did" />').val(window.bxgraph.IDs.deviceID).appendTo($form);
            if (navigator.plugins) {
                var pluginsdata = $.map(navigator.plugins, function(p) {
                    var mimeTypes = $.map(p, function(mt) {
                        return [mt.type, mt.suffixes].join('~');
                    }).join(',');
                    return [p.name, p.description, mimeTypes].join('::');
                }, this).join(';');
                $('<input type="hidden" name="pluginsdata" />').val(pluginsdata).appendTo($form);
            }
            return true;
        }
        return false;
    });
    $('.ig-logout-submit').click(function() {
        $("#ig-logout-form").submit();
        return false;
    });
    $('.ig-login-fb').click(function() {
        var postUrl = $(this).attr('href');
        registerWithFacebook(postUrl, function(response) {
            window.location.reload();
        });
        return false;
    });
    $('.ig-login-google').click(function() {
        var postUrl = $(this).attr('href');
        registerWithGoogle(postUrl, function(response) {
            window.location.reload();
        });
        return false;
    });
    $(document).on('click', '#register-manual', function() {
        trackCheckoutStep('register');
        if (!$('.ajax-register').length) {
            $.fancybox.close();
            return false;
        }
        if (isMobileResolution()) {
            let $fancybox = $('.fancybox-inner');
            $fancybox.animate({
                scrollTop: $fancybox.height()
            }, 700);
        }
        return false;
    });
    $(document).on('click', '#loginbox-register .signin-btn-fb', function() {
        const postUrl = $(this).attr('href');
        registerWithFacebook(postUrl, function(response) {
            trackCheckoutStep('facebook login', function() {
                if (window.after_signup_url)
                    window.location = window.after_signup_url;
                else if (window.after_signup_callback)
                    window.after_signup_callback(response);
                else
                    window.location.reload();
            });
        });
        return false;
    });
    $(document).on('click', '#loginbox-register .signin-btn-google', function() {
        var postUrl = $(this).attr('href');
        registerWithGoogle(postUrl, function(response) {
            trackCheckoutStep('google login', function() {
                if (window.after_signup_url)
                    window.location = window.after_signup_url;
                else if (window.after_signup_callback)
                    window.after_signup_callback(response);
                else
                    window.location.reload();
            });
        });
        return false;
    });
    document.addEventListener('AppleIDSignInOnSuccess', (data) => {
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
            success: function(data) {
                if (data.success && data.isAuthenticated) {
                    if (data.isRegistered) {
                        trackRegisterEvent('Apple');
                        window.location.reload();
                    } else {
                        trackCheckoutStep('apple login', function() {
                            if (window.after_signup_url) {
                                window.location = window.after_signup_url;
                            } else if (window.after_signup_callback) {
                                window.after_signup_callback();
                            } else {
                                window.location.reload();
                            }
                        });
                    }
                } else if (!data.success) {
                    alert(data.error);
                }
            }
        });
    });
    document.addEventListener('AppleIDSignInOnFailure', (error) => {
        if (window.console) {
            console.log('ERROR', error);
        }
    });
    $(document).on('click', '#loginbox-register .signin-btn-apple', function() {
        AppleID.auth.signIn();
        return false;
    });
    $(document).on('submit', '#loginbox-register .ig-login-form', function() {
        const $form = $(this);
        $.ajax({
            url: $form.attr('action'),
            method: 'POST',
            data: $form.serialize(),
            dataType: 'JSON',
            success: function(response) {
                if (!response.success && response.csrf_error) {
                    alert('Unexpected error, please retry or contact the customer support');
                    window.location.reload();
                    return false;
                }
                if (response.error) {
                    alert(response.error);
                    if ('type' in response && 'mobile' === response.type) {
                        window.location.reload();
                    }
                } else {
                    trackCheckoutStep('email login', function() {
                        if (window.after_signup_url)
                            window.location = window.after_signup_url;
                        else if (window.after_signup_callback)
                            window.after_signup_callback(response);
                        else
                            window.location.reload();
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
                                alert('Unexpected error, please retry or contact the customer support');
                                window.location.reload();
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
            }
        });
        return false;
    });
    $('#ig-register-terms-input').click(function() {
        $submitButton = $('#ig-register-button');
        if ($('#ig-register-terms-input').is(':checked')) {
            $submitButton.removeClass('disabled');
            $submitButton.prop('disabled', false);
        } else {
            $submitButton.addClass('disabled');
            $submitButton.prop('disabled', true);
        }
    });
    $('#ig-consent-form').submit(function() {
        $.ajax({
            url: $(this).attr('action'),
            method: 'POST',
            data: $(this).serialize(),
            dataType: 'json',
            success: function() {
                $.fancybox.close();
            }
        });
        return false;
    });

    function trackCheckoutStep(login_option, callback) {
        if (window.google_tag_manager && $('#loginbox-register').data('gtmtracking')) {
            dataLayer.push({
                'event': 'eeCheckoutOptionStep1',
                'ecommerce': {
                    'checkout_option': {
                        'actionField': {
                            'step': 1,
                            'option': login_option
                        }
                    }
                },
                'eventCallback': function(containerId) {
                    if (containerId && containerId.indexOf("GTM-") !== 0)
                        return;
                    if (typeof callback == 'function') {
                        callback();
                    }
                },
                'eventTimeout': 1000
            });
        } else if (callback) {
            callback();
        }
    }
    if ($('.ig-login-links').length > 0) {
        $('.ig-loginbox-wrapper,.ig-login-content').mouseover(function() {
            loadAugur();
            $('.ig-loginbox-wrapper,.ig-login-content').unbind('mouseover');
        });
    }
    if (window.Hammer) {
        delete Hammer.defaults.cssProps.userSelect;
        var hmr = new Hammer(document.body);
        hmr.on('swipeleft swiperight', function(ev) {
            if (ev.direction == Hammer.DIRECTION_LEFT) {
                $('#ig-responsive-menu-drop').prop('checked', true);
                ev.preventDefault();
            } else if (ev.direction == Hammer.DIRECTION_RIGHT) {
                if ($('#ig-responsive-menu-drop').is(':checked')) {
                    $('#ig-responsive-menu-drop').prop('checked', false);
                    ev.preventDefault();
                }
            }
            return true;
        });
    }
});

function showRegister(after_signup_action, modal, additional_params) {
    loadAugur();
    if (!window.grecaptcha && $('button.g-recaptcha[data-sitekey]').length > 0) {
        $.getScript("https://www.google.com/recaptcha/api.js");
    }
    if (typeof(after_signup_action) == 'function')
        window.after_signup_callback = after_signup_action;
    else
        window.after_signup_url = after_signup_action;
    if ($('#loginbox-register').length > 0) {
        $('#loginbox-register').data('gtmtracking', additional_params && additional_params.gtm_tracking ? true : null);
        $('#ig-loginbox-contactdetails').toggle(additional_params && additional_params.contact == 1 ? true : false);
        $('.loginbox-register').addClass('open');
        let beforeClose = null;
        if (modal && window.isMobile && !window.user.isAuthentified && additional_params && 'closeRedirection' in additional_params) {
            modal = false;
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
    } else {
        alert('Fix login box, this case should not appear anymore');
    }
    return false;
}

function trackRegisterEvent(source) {
    if (window.google_tag_manager) {
        dataLayer.push({
            'event': 'GAEvent',
            'dlEventCategory': 'Account',
            'dlEventAction': 'Create',
            'dlEventLabel': source,
            'eventTimeout': 1000
        });
    }
}

function registerWithFacebook(postUrl, callback) {
    if (!window.FB) {
        alert("You have an extension that prevents Facebook Javascript from running. If you want to use Facebook connect, please disable this extension (Adblock, ABP or Firefox too strong privacy settings...).");
        return false;
    }
    FB.login(function(response) {
        if (response.authResponse) {
            let user = {
                action: 'register',
                process: 'registerFromFacebook',
                usid: $('meta[name=ig-usid]').attr('content')
            };
            user.did = (window.bxgraph && window.bxgraph.info ? (window.bxgraph.info.tor ? 'TOR' : window.bxgraph.IDs.deviceID) : null);
            $.ajax({
                url: postUrl,
                method: 'POST',
                data: user,
                dataType: 'json',
                success: function(response) {
                    if (response.need_email) {
                        var email = prompt(response.need_email);
                        if (email) {
                            $.ajax({
                                url: postUrl,
                                method: 'POST',
                                data: {
                                    action: 'register',
                                    process: 'registerFromFacebook',
                                    confirm_email: email,
                                    country: user.country,
                                    city: user.city,
                                    did: user.did,
                                    usid: $('meta[name=ig-usid]').attr('content')
                                },
                                dataType: 'json',
                                success: function(response_step2) {
                                    if (response_step2.error) {
                                        alert(response_step2.error);
                                        return false;
                                    } else {
                                        if (response_step2.is_new_user)
                                            trackRegisterEvent('Facebook');
                                        callback(response_step2);
                                    }
                                }
                            });
                        }
                    } else if (response.error) {
                        alert(response.error);
                        return false;
                    } else {
                        if (response.is_new_user)
                            trackRegisterEvent('Facebook');
                        callback(response);
                    }
                }
            });
        }
    }, {
        scope: 'email,user_location,user_birthday'
    });
    return false;
}

function isMobileResolution() {
    return window.innerWidth <= 800;
}

function initGapi() {
    gapi.load('auth2', function() {
        window.auth2 = gapi.auth2.init({
            client_id: $('meta[name="google-signin-clientid"]').attr('content'),
            cookiepolicy: 'single_host_origin',
            scope: 'openid',
        });
    });
}

function registerWithGoogle(postUrl, callback) {
    if (!window.gapi || !window.gapi.auth2) {
        alert("It seems you have an extension that prevents Google+ Javascript from running. If you want to use Google+ connect, please disable this extension (Adblock, ABP...).");
        return false;
    }
    gapi.auth2.getAuthInstance().signIn().then(function(googleUser) {
        $.ajax({
            url: postUrl,
            method: 'POST',
            data: {
                action: 'register',
                process: 'registerFromGoogle',
                access_token: googleUser.getAuthResponse().id_token,
                did: (window.bxgraph && window.bxgraph.info ? (window.bxgraph.info.tor ? 'TOR' : window.bxgraph.IDs.deviceID) : null),
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json',
            success: function(response) {
                if (response.error) {
                    alert(response.error);
                } else {
                    if (response.is_new_user)
                        trackRegisterEvent('Google');
                    callback(response);
                }
            }
        });
    }, function(error) {
        if (console)
            console.log(error);
    });
}

function loadAugur() {
    if (document.getElementById('c.js') == null && !window.bxgraph) {
        var script = document.createElement('script');
        script.type = 'text/javascript';
        script.setAttribute('id', 'c.js');
        script.setAttribute('data-warpspeed', 'trv#');
        script.setAttribute('data-gdis', 1);
        script.src = "https://pixel.cdnwidget.com/cdn/c.min.js";
        script.async = true;
        document.getElementsByTagName("head")[0].appendChild(script);
    }
}

function showBlackBubble(text) {
    let $bubbleContainer = $('#bubbleContainer');
    if ($bubbleContainer.length === 0 && $('.region-select.bottom-select').length === 0) {
        $bubbleContainer = $('<div id="bubbleContainer">').appendTo('body');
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
        if ($(this).hasClass('ig-contact-btn'))
            additional_params = {
                contact: 1
            };
        var href = $(this).attr('href') && $(this).attr('href') != '#' ? $(this).attr('href') : null;
        showRegister(href, false, additional_params);
        return false;
    });
    if (window.document.referrer && window.document.referrer != window.location.href)
        $('#ig-responsive-back').addClass('show');
    $('#footer-email').text($('#footer-email').text().split('@').reverse().join('@'));
    $('.fancybox, .ig-fancybox').fancybox();
});
if (window.console) {
    console.log("%cWarning!", "color: red; font-size: x-large");
    console.log("%cThis is a browser feature intended for developers. If someone told you to copy-paste something here to get free games or discount, it is a scam and may give them access to your account.", "font-size: large");
};
var registerError = 0;
$(document).ready(function() {
    $("#ig-birthdate").blur(checkBirthdate);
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
        if (typeof e.key != "undefined" && e.key.length == 1 && !/[0-9]|\//.test(e.key))
            return false;
        if (this.value.match(/\/$/) && e.key == '/')
            return false;
        if (typeof e.key != "undefined" && e.key.length == 1 && this.value.length >= 10)
            return false;
        return true;
    }).keyup(function(e) {
        if (typeof e.key != "undefined" && e.key.length == 1 && (this.value.length == 2 || this.value.length == 5))
            this.value += '/';
        return true;
    });
    $('#ig-lostpassword-post-new input[type=password], .account input[type=password], .inputs input[type=password]').hideShowPassword(false, true, {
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
    $('#ig-newpassword-form').submit(function() {
        return validateNewPassword();
    });
});

function registerFormSubmit() {
    const $errorContainer = $('#ig-register-error-container');
    $errorContainer.slideUp();
    $('#ig-firstname,#ig-lastname,#ig-country,#ig-birthdate').each(function() {
        checkEmpty(this);
    });
    validateEmail();
    validatePass();
    checkBirthdate();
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
        $('#ig-register-post input[name=did]').val(window.bxgraph && window.bxgraph.info ? (window.bxgraph.info.tor ? 'TOR' : window.bxgraph.IDs && window.bxgraph.IDs.deviceID ? window.bxgraph.IDs.deviceID : null) : null);
        if (isAjaxResponse) {
            $.ajax({
                method: 'POST',
                url: $form.attr('action'),
                data: $form.serialize(),
                dataType: 'json',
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
                        grecaptcha.reset();
                    }
                }
            });
        } else {
            $form.submit();
        }
    } else {
        if (typeof grecaptcha != 'undefined') {
            grecaptcha.reset();
        }
        registerError = 0;
        return false;
    }
    registerError = 0;
}

function checkEmpty(elem) {
    if ($(elem).val() == "" || (this.checkValidity && this.checkValidity() == false)) {
        registerError = $(elem).attr('name');
        $('#message-' + $(elem).attr('name')).show();
        $("#ig-register-message").show();
        return false;
    } else {
        $('#message-' + $(elem).attr('name')).hide();
        if (registerError == 0 || registerError == $(elem).attr('name')) {
            $("#ig-register-message").hide();
            registerError = 0;
        }
        return true;
    }
}

function validateEmail() {
    var filter = /^[a-zA-Z0-9]+[a-zA-Z0-9_.+-]*@[a-zA-Z0-9]+([a-zA-Z0-9.-]+[a-zA-Z0-9]+)?\.[a-zA-Z]{2,}$/;
    var typofilter = /\.(co[^m]|c[^o]m|com.|ccom|cmp|cin|fe|fre|dw|ft|itc|comar|coim|ti|ocm|cok|xat|conm|copm|con|fe|cpm|vom)$/;
    if (filter.test($("#ig-email").val()) && typofilter.test($("#ig-email").val()) == false) {
        $('#message-email').hide();
        if (registerError == 0 || registerError == 1) {
            $("#ig-register-message").hide();
            registerError = 0;
        }
        return true;
    } else {
        registerError = 1;
        $('#message-email').show();
        $("#ig-register-message").show();
        return false;
    }
}

function validatePass() {
    if ($("#ig-pass").val().length < 6) {
        registerError = 3;
        $('#message-pass').show();
        $("#ig-register-message").show();
        return false;
    } else {
        $('#message-pass').hide();
        if (registerError == 0 || registerError == 3) {
            $("#ig-register-message").hide();
            registerError = 0;
        }
        return true;
    }
}

function validateNewPassword() {
    $('#message-pass').hide();
    $('#message-pass2').hide();
    if ($("#ig-new-password-1").val().length < 4) {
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
    var birthdate = $('#ig-birthdate').val().trim().replace(/^(\d{2})\/(\d{2})\/(\d{4})$/, "$3-$2-$1");
    var birthTimestamp = (new Date(birthdate).getTime() / 1000 | 0);
    var sixteenYearsAgo = ((Date.now() / 1000 | 0) - 86400 * 365 * 16);
    if (birthTimestamp > sixteenYearsAgo) {
        if ($('input[name=isBelowSixteen]').length == 0) {
            $('<input type="hidden" name="isBelowSixteen" value="1">').insertAfter($('#ig-register-once'));
        }
        $('#ig-register-parents').show().find('input[type=checkbox]').prop('required', true);
    } else {
        if ($('input[name=isBelowSixteen]').length > 0) {
            $('input[name=isBelowSixteen]').remove();
        }
        $('#ig-register-parents').hide();
    }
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
        handleReset();
        const $searchWrapper = $('.search-wrapper, .search-wrapper-ajax');
        if ($searchWrapper.length > 0) {
            $('.ig-search-items').css('opacity', 0.5);
            let searchUrl = $('body').hasClass('act-topsales') ? $(this).attr('action') : window.location.pathname;
            $.get(searchUrl, $this.serialize() + '&ajax=1', function(html) {
                $searchWrapper.html(html);
                if ($('#ig-responsive-menu-button:visible').length > 0) {
                    $('#ig-responsive-menu-drop').prop('checked', false);
                }
            });
            window.history.pushState('', '', searchUrl + '?' + $this.serialize());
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
    $resetFiltersButton.click(function() {
        $('.selectable2').val(null).trigger('change');
        $('.ig-pm-resetfields').trigger('click');
        $('#game-type').val(window.defaultGameType).trigger('change');
        $('input[name="instock"]').prop('checked', false);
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
            if ($('#search-category').val().length > 0 || $('#ig-search-sortby').val() != '' || $('#search-type').val() != '' || $('#search-platform').val() != '' || $('#game-type').val() != window.defaultGameType || $('input[name="instock"]').prop('checked') || $('#min-price').data('default') != $('#min-price').val() || $('#max-price').data('default') != $('#max-price').val()) {
                $resetFiltersButton.show();
            } else {
                $resetFiltersButton.hide();
            }
        }
    }
});;
/*! algoliasearch 3.24.7 | © 2014, 2015 Algolia SAS | github.com/algolia/algoliasearch-client-js */
! function(e) {
    if ("object" == typeof exports && "undefined" != typeof module) module.exports = e();
    else if ("function" == typeof define && define.amd) define([], e);
    else {
        var t;
        t = "undefined" != typeof window ? window : "undefined" != typeof global ? global : "undefined" != typeof self ? self : this, t.algoliasearch = e()
    }
}(function() {
    var e;
    return function t(e, o, r) {
        function n(s, a) {
            if (!o[s]) {
                if (!e[s]) {
                    var c = "function" == typeof require && require;
                    if (!a && c) return c(s, !0);
                    if (i) return i(s, !0);
                    var u = new Error("Cannot find module '" + s + "'");
                    throw u.code = "MODULE_NOT_FOUND", u
                }
                var l = o[s] = {
                    exports: {}
                };
                e[s][0].call(l.exports, function(t) {
                    var o = e[s][1][t];
                    return n(o ? o : t)
                }, l, l.exports, t, e, o, r)
            }
            return o[s].exports
        }
        for (var i = "function" == typeof require && require, s = 0; s < r.length; s++) n(r[s]);
        return n
    }({
        1: [function(e, t, o) {
            (function(r) {
                function n() {
                    return !("undefined" == typeof window || !window.process || "renderer" !== window.process.type) || ("undefined" != typeof document && document.documentElement && document.documentElement.style && document.documentElement.style.WebkitAppearance || "undefined" != typeof window && window.console && (window.console.firebug || window.console.exception && window.console.table) || "undefined" != typeof navigator && navigator.userAgent && navigator.userAgent.toLowerCase().match(/firefox\/(\d+)/) && parseInt(RegExp.$1, 10) >= 31 || "undefined" != typeof navigator && navigator.userAgent && navigator.userAgent.toLowerCase().match(/applewebkit\/(\d+)/))
                }

                function i(e) {
                    var t = this.useColors;
                    if (e[0] = (t ? "%c" : "") + this.namespace + (t ? " %c" : " ") + e[0] + (t ? "%c " : " ") + "+" + o.humanize(this.diff), t) {
                        var r = "color: " + this.color;
                        e.splice(1, 0, r, "color: inherit");
                        var n = 0,
                            i = 0;
                        e[0].replace(/%[a-zA-Z%]/g, function(e) {
                            "%%" !== e && (n++, "%c" === e && (i = n))
                        }), e.splice(i, 0, r)
                    }
                }

                function s() {
                    return "object" == typeof console && console.log && Function.prototype.apply.call(console.log, console, arguments)
                }

                function a(e) {
                    try {
                        null == e ? o.storage.removeItem("debug") : o.storage.debug = e
                    } catch (t) {}
                }

                function c() {
                    var e;
                    try {
                        e = o.storage.debug
                    } catch (t) {}
                    return !e && "undefined" != typeof r && "env" in r && (e = r.env.DEBUG), e
                }

                function u() {
                    try {
                        return window.localStorage
                    } catch (e) {}
                }
                o = t.exports = e(2), o.log = s, o.formatArgs = i, o.save = a, o.load = c, o.useColors = n, o.storage = "undefined" != typeof chrome && "undefined" != typeof chrome.storage ? chrome.storage.local : u(), o.colors = ["lightseagreen", "forestgreen", "goldenrod", "dodgerblue", "darkorchid", "crimson"], o.formatters.j = function(e) {
                    try {
                        return JSON.stringify(e)
                    } catch (t) {
                        return "[UnexpectedJSONParseError]: " + t.message
                    }
                }, o.enable(c())
            }).call(this, e(11))
        }, {
            11: 11,
            2: 2
        }],
        2: [function(e, t, o) {
            function r(e) {
                var t, r = 0;
                for (t in e) r = (r << 5) - r + e.charCodeAt(t), r |= 0;
                return o.colors[Math.abs(r) % o.colors.length]
            }

            function n(e) {
                function t() {
                    if (t.enabled) {
                        var e = t,
                            r = +new Date,
                            n = r - (u || r);
                        e.diff = n, e.prev = u, e.curr = r, u = r;
                        for (var i = new Array(arguments.length), s = 0; s < i.length; s++) i[s] = arguments[s];
                        i[0] = o.coerce(i[0]), "string" != typeof i[0] && i.unshift("%O");
                        var a = 0;
                        i[0] = i[0].replace(/%([a-zA-Z%])/g, function(t, r) {
                            if ("%%" === t) return t;
                            a++;
                            var n = o.formatters[r];
                            if ("function" == typeof n) {
                                var s = i[a];
                                t = n.call(e, s), i.splice(a, 1), a--
                            }
                            return t
                        }), o.formatArgs.call(e, i);
                        var c = t.log || o.log || console.log.bind(console);
                        c.apply(e, i)
                    }
                }
                return t.namespace = e, t.enabled = o.enabled(e), t.useColors = o.useColors(), t.color = r(e), "function" == typeof o.init && o.init(t), t
            }

            function i(e) {
                o.save(e), o.names = [], o.skips = [];
                for (var t = ("string" == typeof e ? e : "").split(/[\s,]+/), r = t.length, n = 0; n < r; n++) t[n] && (e = t[n].replace(/\*/g, ".*?"), "-" === e[0] ? o.skips.push(new RegExp("^" + e.substr(1) + "$")) : o.names.push(new RegExp("^" + e + "$")))
            }

            function s() {
                o.enable("")
            }

            function a(e) {
                var t, r;
                for (t = 0, r = o.skips.length; t < r; t++)
                    if (o.skips[t].test(e)) return !1;
                for (t = 0, r = o.names.length; t < r; t++)
                    if (o.names[t].test(e)) return !0;
                return !1
            }

            function c(e) {
                return e instanceof Error ? e.stack || e.message : e
            }
            o = t.exports = n.debug = n["default"] = n, o.coerce = c, o.disable = s, o.enable = i, o.enabled = a, o.humanize = e(8), o.names = [], o.skips = [], o.formatters = {};
            var u
        }, {
            8: 8
        }],
        3: [function(t, o, r) {
            (function(n, i) {
                ! function(t, n) {
                    "object" == typeof r && "undefined" != typeof o ? o.exports = n() : "function" == typeof e && e.amd ? e(n) : t.ES6Promise = n()
                }(this, function() {
                    "use strict";

                    function e(e) {
                        var t = typeof e;
                        return null !== e && ("object" === t || "function" === t)
                    }

                    function o(e) {
                        return "function" == typeof e
                    }

                    function r(e) {
                        Y = e
                    }

                    function s(e) {
                        z = e
                    }

                    function a() {
                        return function() {
                            return n.nextTick(f)
                        }
                    }

                    function c() {
                        return "undefined" != typeof G ? function() {
                            G(f)
                        } : p()
                    }

                    function u() {
                        var e = 0,
                            t = new Z(f),
                            o = document.createTextNode("");
                        return t.observe(o, {
                                characterData: !0
                            }),
                            function() {
                                o.data = e = ++e % 2
                            }
                    }

                    function l() {
                        var e = new MessageChannel;
                        return e.port1.onmessage = f,
                            function() {
                                return e.port2.postMessage(0)
                            }
                    }

                    function p() {
                        var e = setTimeout;
                        return function() {
                            return e(f, 1)
                        }
                    }

                    function f() {
                        for (var e = 0; e < V; e += 2) {
                            var t = oe[e],
                                o = oe[e + 1];
                            t(o), oe[e] = void 0, oe[e + 1] = void 0
                        }
                        V = 0
                    }

                    function d() {
                        try {
                            var e = t,
                                o = e("vertx");
                            return G = o.runOnLoop || o.runOnContext, c()
                        } catch (r) {
                            return p()
                        }
                    }

                    function h(e, t) {
                        var o = arguments,
                            r = this,
                            n = new this.constructor(m);
                        void 0 === n[ne] && P(n);
                        var i = r._state;
                        return i ? ! function() {
                            var e = o[i - 1];
                            z(function() {
                                return C(i, n, e, r._result)
                            })
                        }() : k(r, n, e, t), n
                    }

                    function y(e) {
                        var t = this;
                        if (e && "object" == typeof e && e.constructor === t) return e;
                        var o = new t(m);
                        return x(o, e), o
                    }

                    function m() {}

                    function g() {
                        return new TypeError("You cannot resolve a promise with itself")
                    }

                    function v() {
                        return new TypeError("A promises callback cannot return that same promise.")
                    }

                    function b(e) {
                        try {
                            return e.then
                        } catch (t) {
                            return ce.error = t, ce
                        }
                    }

                    function w(e, t, o, r) {
                        try {
                            e.call(t, o, r)
                        } catch (n) {
                            return n
                        }
                    }

                    function _(e, t, o) {
                        z(function(e) {
                            var r = !1,
                                n = w(o, t, function(o) {
                                    r || (r = !0, t !== o ? x(e, o) : j(e, o))
                                }, function(t) {
                                    r || (r = !0, O(e, t))
                                }, "Settle: " + (e._label || " unknown promise"));
                            !r && n && (r = !0, O(e, n))
                        }, e)
                    }

                    function T(e, t) {
                        t._state === se ? j(e, t._result) : t._state === ae ? O(e, t._result) : k(t, void 0, function(t) {
                            return x(e, t)
                        }, function(t) {
                            return O(e, t)
                        })
                    }

                    function S(e, t, r) {
                        t.constructor === e.constructor && r === h && t.constructor.resolve === y ? T(e, t) : r === ce ? (O(e, ce.error), ce.error = null) : void 0 === r ? j(e, t) : o(r) ? _(e, t, r) : j(e, t)
                    }

                    function x(t, o) {
                        t === o ? O(t, g()) : e(o) ? S(t, o, b(o)) : j(t, o)
                    }

                    function A(e) {
                        e._onerror && e._onerror(e._result), I(e)
                    }

                    function j(e, t) {
                        e._state === ie && (e._result = t, e._state = se, 0 !== e._subscribers.length && z(I, e))
                    }

                    function O(e, t) {
                        e._state === ie && (e._state = ae, e._result = t, z(A, e))
                    }

                    function k(e, t, o, r) {
                        var n = e._subscribers,
                            i = n.length;
                        e._onerror = null, n[i] = t, n[i + se] = o, n[i + ae] = r, 0 === i && e._state && z(I, e)
                    }

                    function I(e) {
                        var t = e._subscribers,
                            o = e._state;
                        if (0 !== t.length) {
                            for (var r = void 0, n = void 0, i = e._result, s = 0; s < t.length; s += 3) r = t[s], n = t[s + o], r ? C(o, r, n, i) : n(i);
                            e._subscribers.length = 0
                        }
                    }

                    function E() {
                        this.error = null
                    }

                    function R(e, t) {
                        try {
                            return e(t)
                        } catch (o) {
                            return ue.error = o, ue
                        }
                    }

                    function C(e, t, r, n) {
                        var i = o(r),
                            s = void 0,
                            a = void 0,
                            c = void 0,
                            u = void 0;
                        if (i) {
                            if (s = R(r, n), s === ue ? (u = !0, a = s.error, s.error = null) : c = !0, t === s) return void O(t, v())
                        } else s = n, c = !0;
                        t._state !== ie || (i && c ? x(t, s) : u ? O(t, a) : e === se ? j(t, s) : e === ae && O(t, s))
                    }

                    function N(e, t) {
                        try {
                            t(function(t) {
                                x(e, t)
                            }, function(t) {
                                O(e, t)
                            })
                        } catch (o) {
                            O(e, o)
                        }
                    }

                    function q() {
                        return le++
                    }

                    function P(e) {
                        e[ne] = le++, e._state = void 0, e._result = void 0, e._subscribers = []
                    }

                    function D(e, t) {
                        this._instanceConstructor = e, this.promise = new e(m), this.promise[ne] || P(this.promise), K(t) ? (this.length = t.length, this._remaining = t.length, this._result = new Array(this.length), 0 === this.length ? j(this.promise, this._result) : (this.length = this.length || 0, this._enumerate(t), 0 === this._remaining && j(this.promise, this._result))) : O(this.promise, U())
                    }

                    function U() {
                        return new Error("Array Methods must be provided an Array")
                    }

                    function M(e) {
                        return new D(this, e).promise
                    }

                    function H(e) {
                        var t = this;
                        return new t(K(e) ? function(o, r) {
                            for (var n = e.length, i = 0; i < n; i++) t.resolve(e[i]).then(o, r)
                        } : function(e, t) {
                            return t(new TypeError("You must pass an array to race."))
                        })
                    }

                    function J(e) {
                        var t = this,
                            o = new t(m);
                        return O(o, e), o
                    }

                    function F() {
                        throw new TypeError("You must pass a resolver function as the first argument to the promise constructor")
                    }

                    function $() {
                        throw new TypeError("Failed to construct 'Promise': Please use the 'new' operator, this object constructor cannot be called as a function.")
                    }

                    function L(e) {
                        this[ne] = q(), this._result = this._state = void 0, this._subscribers = [], m !== e && ("function" != typeof e && F(), this instanceof L ? N(this, e) : $())
                    }

                    function B() {
                        var e = void 0;
                        if ("undefined" != typeof i) e = i;
                        else if ("undefined" != typeof self) e = self;
                        else try {
                            e = Function("return this")()
                        } catch (t) {
                            throw new Error("polyfill failed because global object is unavailable in this environment")
                        }
                        var o = e.Promise;
                        if (o) {
                            var r = null;
                            try {
                                r = Object.prototype.toString.call(o.resolve())
                            } catch (t) {}
                            if ("[object Promise]" === r && !o.cast) return
                        }
                        e.Promise = L
                    }
                    var X = void 0;
                    X = Array.isArray ? Array.isArray : function(e) {
                        return "[object Array]" === Object.prototype.toString.call(e)
                    };
                    var K = X,
                        V = 0,
                        G = void 0,
                        Y = void 0,
                        z = function(e, t) {
                            oe[V] = e, oe[V + 1] = t, V += 2, 2 === V && (Y ? Y(f) : re())
                        },
                        Q = "undefined" != typeof window ? window : void 0,
                        W = Q || {},
                        Z = W.MutationObserver || W.WebKitMutationObserver,
                        ee = "undefined" == typeof self && "undefined" != typeof n && "[object process]" === {}.toString.call(n),
                        te = "undefined" != typeof Uint8ClampedArray && "undefined" != typeof importScripts && "undefined" != typeof MessageChannel,
                        oe = new Array(1e3),
                        re = void 0;
                    re = ee ? a() : Z ? u() : te ? l() : void 0 === Q && "function" == typeof t ? d() : p();
                    var ne = Math.random().toString(36).substring(16),
                        ie = void 0,
                        se = 1,
                        ae = 2,
                        ce = new E,
                        ue = new E,
                        le = 0;
                    return D.prototype._enumerate = function(e) {
                        for (var t = 0; this._state === ie && t < e.length; t++) this._eachEntry(e[t], t)
                    }, D.prototype._eachEntry = function(e, t) {
                        var o = this._instanceConstructor,
                            r = o.resolve;
                        if (r === y) {
                            var n = b(e);
                            if (n === h && e._state !== ie) this._settledAt(e._state, t, e._result);
                            else if ("function" != typeof n) this._remaining--, this._result[t] = e;
                            else if (o === L) {
                                var i = new o(m);
                                S(i, e, n), this._willSettleAt(i, t)
                            } else this._willSettleAt(new o(function(t) {
                                return t(e)
                            }), t)
                        } else this._willSettleAt(r(e), t)
                    }, D.prototype._settledAt = function(e, t, o) {
                        var r = this.promise;
                        r._state === ie && (this._remaining--, e === ae ? O(r, o) : this._result[t] = o), 0 === this._remaining && j(r, this._result)
                    }, D.prototype._willSettleAt = function(e, t) {
                        var o = this;
                        k(e, void 0, function(e) {
                            return o._settledAt(se, t, e)
                        }, function(e) {
                            return o._settledAt(ae, t, e)
                        })
                    }, L.all = M, L.race = H, L.resolve = y, L.reject = J, L._setScheduler = r, L._setAsap = s, L._asap = z, L.prototype = {
                        constructor: L,
                        then: h,
                        "catch": function(e) {
                            return this.then(null, e)
                        }
                    }, L.polyfill = B, L.Promise = L, L
                })
            }).call(this, t(11), "undefined" != typeof global ? global : "undefined" != typeof self ? self : "undefined" != typeof window ? window : {})
        }, {
            11: 11
        }],
        4: [function(e, t, o) {
            var r = Object.prototype.hasOwnProperty,
                n = Object.prototype.toString;
            t.exports = function(e, t, o) {
                if ("[object Function]" !== n.call(t)) throw new TypeError("iterator must be a function");
                var i = e.length;
                if (i === +i)
                    for (var s = 0; s < i; s++) t.call(o, e[s], s, e);
                else
                    for (var a in e) r.call(e, a) && t.call(o, e[a], a, e)
            }
        }, {}],
        5: [function(e, t, o) {
            (function(e) {
                var o;
                o = "undefined" != typeof window ? window : "undefined" != typeof e ? e : "undefined" != typeof self ? self : {}, t.exports = o
            }).call(this, "undefined" != typeof global ? global : "undefined" != typeof self ? self : "undefined" != typeof window ? window : {})
        }, {}],
        6: [function(e, t, o) {
            "function" == typeof Object.create ? t.exports = function(e, t) {
                e.super_ = t, e.prototype = Object.create(t.prototype, {
                    constructor: {
                        value: e,
                        enumerable: !1,
                        writable: !0,
                        configurable: !0
                    }
                })
            } : t.exports = function(e, t) {
                e.super_ = t;
                var o = function() {};
                o.prototype = t.prototype, e.prototype = new o, e.prototype.constructor = e
            }
        }, {}],
        7: [function(e, t, o) {
            var r = {}.toString;
            t.exports = Array.isArray || function(e) {
                return "[object Array]" == r.call(e)
            }
        }, {}],
        8: [function(e, t, o) {
            function r(e) {
                if (e = String(e), !(e.length > 100)) {
                    var t = /^((?:\d+)?\.?\d+) *(milliseconds?|msecs?|ms|seconds?|secs?|s|minutes?|mins?|m|hours?|hrs?|h|days?|d|years?|yrs?|y)?$/i.exec(e);
                    if (t) {
                        var o = parseFloat(t[1]),
                            r = (t[2] || "ms").toLowerCase();
                        switch (r) {
                            case "years":
                            case "year":
                            case "yrs":
                            case "yr":
                            case "y":
                                return o * p;
                            case "days":
                            case "day":
                            case "d":
                                return o * l;
                            case "hours":
                            case "hour":
                            case "hrs":
                            case "hr":
                            case "h":
                                return o * u;
                            case "minutes":
                            case "minute":
                            case "mins":
                            case "min":
                            case "m":
                                return o * c;
                            case "seconds":
                            case "second":
                            case "secs":
                            case "sec":
                            case "s":
                                return o * a;
                            case "milliseconds":
                            case "millisecond":
                            case "msecs":
                            case "msec":
                            case "ms":
                                return o;
                            default:
                                return
                        }
                    }
                }
            }

            function n(e) {
                return e >= l ? Math.round(e / l) + "d" : e >= u ? Math.round(e / u) + "h" : e >= c ? Math.round(e / c) + "m" : e >= a ? Math.round(e / a) + "s" : e + "ms"
            }

            function i(e) {
                return s(e, l, "day") || s(e, u, "hour") || s(e, c, "minute") || s(e, a, "second") || e + " ms"
            }

            function s(e, t, o) {
                if (!(e < t)) return e < 1.5 * t ? Math.floor(e / t) + " " + o : Math.ceil(e / t) + " " + o + "s"
            }
            var a = 1e3,
                c = 60 * a,
                u = 60 * c,
                l = 24 * u,
                p = 365.25 * l;
            t.exports = function(e, t) {
                t = t || {};
                var o = typeof e;
                if ("string" === o && e.length > 0) return r(e);
                if ("number" === o && isNaN(e) === !1) return t["long"] ? i(e) : n(e);
                throw new Error("val is not a non-empty string or a valid number. val=" + JSON.stringify(e))
            }
        }, {}],
        9: [function(e, t, o) {
            "use strict";
            var r = Object.prototype.hasOwnProperty,
                n = Object.prototype.toString,
                i = Array.prototype.slice,
                s = e(10),
                a = Object.prototype.propertyIsEnumerable,
                c = !a.call({
                    toString: null
                }, "toString"),
                u = a.call(function() {}, "prototype"),
                l = ["toString", "toLocaleString", "valueOf", "hasOwnProperty", "isPrototypeOf", "propertyIsEnumerable", "constructor"],
                p = function(e) {
                    var t = e.constructor;
                    return t && t.prototype === e
                },
                f = {
                    $console: !0,
                    $external: !0,
                    $frame: !0,
                    $frameElement: !0,
                    $frames: !0,
                    $innerHeight: !0,
                    $innerWidth: !0,
                    $outerHeight: !0,
                    $outerWidth: !0,
                    $pageXOffset: !0,
                    $pageYOffset: !0,
                    $parent: !0,
                    $scrollLeft: !0,
                    $scrollTop: !0,
                    $scrollX: !0,
                    $scrollY: !0,
                    $self: !0,
                    $webkitIndexedDB: !0,
                    $webkitStorageInfo: !0,
                    $window: !0
                },
                d = function() {
                    if ("undefined" == typeof window) return !1;
                    for (var e in window) try {
                        if (!f["$" + e] && r.call(window, e) && null !== window[e] && "object" == typeof window[e]) try {
                            p(window[e])
                        } catch (t) {
                            return !0
                        }
                    } catch (t) {
                        return !0
                    }
                    return !1
                }(),
                h = function(e) {
                    if ("undefined" == typeof window || !d) return p(e);
                    try {
                        return p(e)
                    } catch (t) {
                        return !1
                    }
                },
                y = function(e) {
                    var t = null !== e && "object" == typeof e,
                        o = "[object Function]" === n.call(e),
                        i = s(e),
                        a = t && "[object String]" === n.call(e),
                        p = [];
                    if (!t && !o && !i) throw new TypeError("Object.keys called on a non-object");
                    var f = u && o;
                    if (a && e.length > 0 && !r.call(e, 0))
                        for (var d = 0; d < e.length; ++d) p.push(String(d));
                    if (i && e.length > 0)
                        for (var y = 0; y < e.length; ++y) p.push(String(y));
                    else
                        for (var m in e) f && "prototype" === m || !r.call(e, m) || p.push(String(m));
                    if (c)
                        for (var g = h(e), v = 0; v < l.length; ++v) g && "constructor" === l[v] || !r.call(e, l[v]) || p.push(l[v]);
                    return p
                };
            y.shim = function() {
                if (Object.keys) {
                    var e = function() {
                        return 2 === (Object.keys(arguments) || "").length
                    }(1, 2);
                    if (!e) {
                        var t = Object.keys;
                        Object.keys = function(e) {
                            return t(s(e) ? i.call(e) : e)
                        }
                    }
                } else Object.keys = y;
                return Object.keys || y
            }, t.exports = y
        }, {
            10: 10
        }],
        10: [function(e, t, o) {
            "use strict";
            var r = Object.prototype.toString;
            t.exports = function(e) {
                var t = r.call(e),
                    o = "[object Arguments]" === t;
                return o || (o = "[object Array]" !== t && null !== e && "object" == typeof e && "number" == typeof e.length && e.length >= 0 && "[object Function]" === r.call(e.callee)), o
            }
        }, {}],
        11: [function(e, t, o) {
            function r() {
                throw new Error("setTimeout has not been defined")
            }

            function n() {
                throw new Error("clearTimeout has not been defined")
            }

            function i(e) {
                if (p === setTimeout) return setTimeout(e, 0);
                if ((p === r || !p) && setTimeout) return p = setTimeout, setTimeout(e, 0);
                try {
                    return p(e, 0)
                } catch (t) {
                    try {
                        return p.call(null, e, 0)
                    } catch (t) {
                        return p.call(this, e, 0)
                    }
                }
            }

            function s(e) {
                if (f === clearTimeout) return clearTimeout(e);
                if ((f === n || !f) && clearTimeout) return f = clearTimeout, clearTimeout(e);
                try {
                    return f(e)
                } catch (t) {
                    try {
                        return f.call(null, e)
                    } catch (t) {
                        return f.call(this, e)
                    }
                }
            }

            function a() {
                m && h && (m = !1, h.length ? y = h.concat(y) : g = -1, y.length && c())
            }

            function c() {
                if (!m) {
                    var e = i(a);
                    m = !0;
                    for (var t = y.length; t;) {
                        for (h = y, y = []; ++g < t;) h && h[g].run();
                        g = -1, t = y.length
                    }
                    h = null, m = !1, s(e)
                }
            }

            function u(e, t) {
                this.fun = e, this.array = t
            }

            function l() {}
            var p, f, d = t.exports = {};
            ! function() {
                try {
                    p = "function" == typeof setTimeout ? setTimeout : r
                } catch (e) {
                    p = r
                }
                try {
                    f = "function" == typeof clearTimeout ? clearTimeout : n
                } catch (e) {
                    f = n
                }
            }();
            var h, y = [],
                m = !1,
                g = -1;
            d.nextTick = function(e) {
                var t = new Array(arguments.length - 1);
                if (arguments.length > 1)
                    for (var o = 1; o < arguments.length; o++) t[o - 1] = arguments[o];
                y.push(new u(e, t)), 1 !== y.length || m || i(c)
            }, u.prototype.run = function() {
                this.fun.apply(null, this.array)
            }, d.title = "browser", d.browser = !0, d.env = {}, d.argv = [], d.version = "", d.versions = {}, d.on = l, d.addListener = l, d.once = l, d.off = l, d.removeListener = l, d.removeAllListeners = l, d.emit = l, d.binding = function(e) {
                throw new Error("process.binding is not supported")
            }, d.cwd = function() {
                return "/"
            }, d.chdir = function(e) {
                throw new Error("process.chdir is not supported")
            }, d.umask = function() {
                return 0
            }
        }, {}],
        12: [function(e, t, o) {
            "use strict";

            function r(e, t) {
                if (e.map) return e.map(t);
                for (var o = [], r = 0; r < e.length; r++) o.push(t(e[r], r));
                return o
            }
            var n = function(e) {
                switch (typeof e) {
                    case "string":
                        return e;
                    case "boolean":
                        return e ? "true" : "false";
                    case "number":
                        return isFinite(e) ? e : "";
                    default:
                        return ""
                }
            };
            t.exports = function(e, t, o, a) {
                return t = t || "&", o = o || "=", null === e && (e = void 0), "object" == typeof e ? r(s(e), function(s) {
                    var a = encodeURIComponent(n(s)) + o;
                    return i(e[s]) ? r(e[s], function(e) {
                        return a + encodeURIComponent(n(e))
                    }).join(t) : a + encodeURIComponent(n(e[s]))
                }).join(t) : a ? encodeURIComponent(n(a)) + o + encodeURIComponent(n(e)) : ""
            };
            var i = Array.isArray || function(e) {
                    return "[object Array]" === Object.prototype.toString.call(e)
                },
                s = Object.keys || function(e) {
                    var t = [];
                    for (var o in e) Object.prototype.hasOwnProperty.call(e, o) && t.push(o);
                    return t
                }
        }, {}],
        13: [function(e, t, o) {
            (function(o) {
                function r(t, o, r) {
                    var i = e(1)("algoliasearch"),
                        s = e(21),
                        a = e(7),
                        u = e(26),
                        l = "Usage: algoliasearch(applicationID, apiKey, opts)";
                    if (r._allowEmptyCredentials !== !0 && !t) throw new c.AlgoliaSearchError("Please provide an application ID. " + l);
                    if (r._allowEmptyCredentials !== !0 && !o) throw new c.AlgoliaSearchError("Please provide an API key. " + l);
                    this.applicationID = t, this.apiKey = o, this.hosts = {
                        read: [],
                        write: []
                    }, r = r || {};
                    var p = r.protocol || "https:";
                    if (this._timeouts = r.timeouts || {
                            connect: 1e3,
                            read: 2e3,
                            write: 3e4
                        }, r.timeout && (this._timeouts.connect = this._timeouts.read = this._timeouts.write = r.timeout), /:$/.test(p) || (p += ":"), "http:" !== r.protocol && "https:" !== r.protocol) throw new c.AlgoliaSearchError("protocol must be `http:` or `https:` (was `" + r.protocol + "`)");
                    if (this._checkAppIdData(), r.hosts) a(r.hosts) ? (this.hosts.read = s(r.hosts), this.hosts.write = s(r.hosts)) : (this.hosts.read = s(r.hosts.read), this.hosts.write = s(r.hosts.write));
                    else {
                        var f = u(this._shuffleResult, function(e) {
                            return t + "-" + e + ".algolianet.com"
                        });
                        this.hosts.read = [this.applicationID + "-dsn.algolia.net"].concat(f), this.hosts.write = [this.applicationID + ".algolia.net"].concat(f)
                    }
                    this.hosts.read = u(this.hosts.read, n(p)), this.hosts.write = u(this.hosts.write, n(p)), this.extraHeaders = {}, this.cache = r._cache || {}, this._ua = r._ua, this._useCache = !(void 0 !== r._useCache && !r._cache) || r._useCache, this._useFallback = void 0 === r.useFallback || r.useFallback, this._setTimeout = r._setTimeout, i("init done, %j", this)
                }

                function n(e) {
                    return function(t) {
                        return e + "//" + t.toLowerCase()
                    }
                }

                function i(e) {
                    if (void 0 === Array.prototype.toJSON) return JSON.stringify(e);
                    var t = Array.prototype.toJSON;
                    delete Array.prototype.toJSON;
                    var o = JSON.stringify(e);
                    return Array.prototype.toJSON = t, o
                }

                function s(e) {
                    for (var t, o, r = e.length; 0 !== r;) o = Math.floor(Math.random() * r), r -= 1, t = e[r], e[r] = e[o], e[o] = t;
                    return e
                }

                function a(e) {
                    var t = {};
                    for (var o in e)
                        if (Object.prototype.hasOwnProperty.call(e, o)) {
                            var r;
                            r = "x-algolia-api-key" === o || "x-algolia-application-id" === o ? "**hidden for security purposes**" : e[o], t[o] = r
                        } return t
                }
                t.exports = r;
                var c = e(24),
                    u = e(25),
                    l = e(14),
                    p = e(30),
                    f = 500,
                    d = o.env.RESET_APP_DATA_TIMER && parseInt(o.env.RESET_APP_DATA_TIMER, 10) || 12e4;
                r.prototype.initIndex = function(e) {
                    return new l(this, e)
                }, r.prototype.setExtraHeader = function(e, t) {
                    this.extraHeaders[e.toLowerCase()] = t
                }, r.prototype.getExtraHeader = function(e) {
                    return this.extraHeaders[e.toLowerCase()]
                }, r.prototype.unsetExtraHeader = function(e) {
                    delete this.extraHeaders[e.toLowerCase()]
                }, r.prototype.addAlgoliaAgent = function(e) {
                    this._ua.indexOf(";" + e) === -1 && (this._ua += ";" + e)
                }, r.prototype._jsonRequest = function(t) {
                    function o(e, u) {
                        function f(e) {
                            var t = e && e.body && e.body.message && e.body.status || e.statusCode || e && e.body && 200;
                            s("received response: statusCode: %s, computed statusCode: %d, headers: %j", e.statusCode, t, e.headers);
                            var o = 2 === Math.floor(t / 100),
                                i = new Date;
                            if (g.push({
                                    currentHost: S,
                                    headers: a(n),
                                    content: r || null,
                                    contentLength: void 0 !== r ? r.length : null,
                                    method: u.method,
                                    timeouts: u.timeouts,
                                    url: u.url,
                                    startTime: T,
                                    endTime: i,
                                    duration: i - T,
                                    statusCode: t
                                }), o) return d._useCache && p && (p[_] = e.responseText), e.body;
                            var l = 4 !== Math.floor(t / 100);
                            if (l) return h += 1, b();
                            s("unrecoverable error");
                            var f = new c.AlgoliaSearchError(e.body && e.body.message, {
                                debugData: g,
                                statusCode: t
                            });
                            return d._promise.reject(f)
                        }

                        function v(e) {
                            s("error: %s, stack: %s", e.message, e.stack);
                            var o = new Date;
                            return g.push({
                                currentHost: S,
                                headers: a(n),
                                content: r || null,
                                contentLength: void 0 !== r ? r.length : null,
                                method: u.method,
                                timeouts: u.timeouts,
                                url: u.url,
                                startTime: T,
                                endTime: o,
                                duration: o - T
                            }), e instanceof c.AlgoliaSearchError || (e = new c.Unknown(e && e.message, e)), h += 1, e instanceof c.Unknown || e instanceof c.UnparsableJSON || h >= d.hosts[t.hostType].length && (y || !m) ? (e.debugData = g, d._promise.reject(e)) : e instanceof c.RequestTimeout ? w() : b()
                        }

                        function b() {
                            return s("retrying request"), d._incrementHostIndex(t.hostType), o(e, u)
                        }

                        function w() {
                            return s("retrying request with higher timeout"), d._incrementHostIndex(t.hostType), d._incrementTimeoutMultipler(), u.timeouts = d._getTimeoutsForRequest(t.hostType), o(e, u)
                        }
                        d._checkAppIdData();
                        var _, T = new Date;
                        if (d._useCache && (_ = t.url), d._useCache && r && (_ += "_body_" + u.body), d._useCache && p && void 0 !== p[_]) return s("serving response from cache"), d._promise.resolve(JSON.parse(p[_]));
                        if (h >= d.hosts[t.hostType].length) return !m || y ? (s("could not get any response"), d._promise.reject(new c.AlgoliaSearchError("Cannot connect to the AlgoliaSearch API. Send an email to support@algolia.com to report and resolve the issue. Application id was: " + d.applicationID, {
                            debugData: g
                        }))) : (s("switching to fallback"), h = 0, u.method = t.fallback.method, u.url = t.fallback.url, u.jsonBody = t.fallback.body, u.jsonBody && (u.body = i(u.jsonBody)), n = d._computeRequestHeaders(l), u.timeouts = d._getTimeoutsForRequest(t.hostType), d._setHostIndexByType(0, t.hostType), y = !0, o(d._request.fallback, u));
                        var S = d._getHostByType(t.hostType),
                            x = S + u.url,
                            A = {
                                body: u.body,
                                jsonBody: u.jsonBody,
                                method: u.method,
                                headers: n,
                                timeouts: u.timeouts,
                                debug: s
                            };
                        return s("method: %s, url: %s, headers: %j, timeouts: %d", A.method, x, A.headers, A.timeouts), e === d._request.fallback && s("using fallback"), e.call(d, x, A).then(f, v)
                    }
                    this._checkAppIdData();
                    var r, n, s = e(1)("algoliasearch:" + t.url),
                        l = t.additionalUA || "",
                        p = t.cache,
                        d = this,
                        h = 0,
                        y = !1,
                        m = d._useFallback && d._request.fallback && t.fallback;
                    this.apiKey.length > f && void 0 !== t.body && (void 0 !== t.body.params || void 0 !== t.body.requests) ? (t.body.apiKey = this.apiKey, n = this._computeRequestHeaders(l, !1)) : n = this._computeRequestHeaders(l), void 0 !== t.body && (r = i(t.body)), s("request start");
                    var g = [],
                        v = o(d._request, {
                            url: t.url,
                            method: t.method,
                            body: r,
                            jsonBody: t.body,
                            timeouts: d._getTimeoutsForRequest(t.hostType)
                        });
                    return "function" != typeof t.callback ? v : void v.then(function(e) {
                        u(function() {
                            t.callback(null, e)
                        }, d._setTimeout || setTimeout)
                    }, function(e) {
                        u(function() {
                            t.callback(e)
                        }, d._setTimeout || setTimeout)
                    })
                }, r.prototype._getSearchParams = function(e, t) {
                    if (void 0 === e || null === e) return t;
                    for (var o in e) null !== o && void 0 !== e[o] && e.hasOwnProperty(o) && (t += "" === t ? "" : "&", t += o + "=" + encodeURIComponent("[object Array]" === Object.prototype.toString.call(e[o]) ? i(e[o]) : e[o]));
                    return t
                }, r.prototype._computeRequestHeaders = function(t, o) {
                    var r = e(4),
                        n = t ? this._ua + ";" + t : this._ua,
                        i = {
                            "x-algolia-agent": n,
                            "x-algolia-application-id": this.applicationID
                        };
                    return o !== !1 && (i["x-algolia-api-key"] = this.apiKey), this.userToken && (i["x-algolia-usertoken"] = this.userToken), this.securityTags && (i["x-algolia-tagfilters"] = this.securityTags), r(this.extraHeaders, function(e, t) {
                        i[t] = e
                    }), i
                }, r.prototype.search = function(t, o, r) {
                    var n = e(7),
                        i = e(26),
                        s = "Usage: client.search(arrayOfQueries[, callback])";
                    if (!n(t)) throw new Error(s);
                    "function" == typeof o ? (r = o, o = {}) : void 0 === o && (o = {});
                    var a = this,
                        c = {
                            requests: i(t, function(e) {
                                var t = "";
                                return void 0 !== e.query && (t += "query=" + encodeURIComponent(e.query)), {
                                    indexName: e.indexName,
                                    params: a._getSearchParams(e.params, t)
                                }
                            })
                        },
                        u = i(c.requests, function(e, t) {
                            return t + "=" + encodeURIComponent("/1/indexes/" + encodeURIComponent(e.indexName) + "?" + e.params)
                        }).join("&"),
                        l = "/1/indexes/*/queries";
                    return void 0 !== o.strategy && (l += "?strategy=" + o.strategy), this._jsonRequest({
                        cache: this.cache,
                        method: "POST",
                        url: l,
                        body: c,
                        hostType: "read",
                        fallback: {
                            method: "GET",
                            url: "/1/indexes/*",
                            body: {
                                params: u
                            }
                        },
                        callback: r
                    })
                }, r.prototype.setSecurityTags = function(e) {
                    if ("[object Array]" === Object.prototype.toString.call(e)) {
                        for (var t = [], o = 0; o < e.length; ++o)
                            if ("[object Array]" === Object.prototype.toString.call(e[o])) {
                                for (var r = [], n = 0; n < e[o].length; ++n) r.push(e[o][n]);
                                t.push("(" + r.join(",") + ")")
                            } else t.push(e[o]);
                        e = t.join(",")
                    }
                    this.securityTags = e
                }, r.prototype.setUserToken = function(e) {
                    this.userToken = e
                }, r.prototype.clearCache = function() {
                    this.cache = {}
                }, r.prototype.setRequestTimeout = function(e) {
                    e && (this._timeouts.connect = this._timeouts.read = this._timeouts.write = e)
                }, r.prototype.setTimeouts = function(e) {
                    this._timeouts = e
                }, r.prototype.getTimeouts = function() {
                    return this._timeouts
                }, r.prototype._getAppIdData = function() {
                    var e = p.get(this.applicationID);
                    return null !== e && this._cacheAppIdData(e), e
                }, r.prototype._setAppIdData = function(e) {
                    return e.lastChange = (new Date).getTime(), this._cacheAppIdData(e), p.set(this.applicationID, e)
                }, r.prototype._checkAppIdData = function() {
                    var e = this._getAppIdData(),
                        t = (new Date).getTime();
                    return null === e || t - e.lastChange > d ? this._resetInitialAppIdData(e) : e
                }, r.prototype._resetInitialAppIdData = function(e) {
                    var t = e || {};
                    return t.hostIndexes = {
                        read: 0,
                        write: 0
                    }, t.timeoutMultiplier = 1, t.shuffleResult = t.shuffleResult || s([1, 2, 3]), this._setAppIdData(t)
                }, r.prototype._cacheAppIdData = function(e) {
                    this._hostIndexes = e.hostIndexes, this._timeoutMultiplier = e.timeoutMultiplier, this._shuffleResult = e.shuffleResult
                }, r.prototype._partialAppIdDataUpdate = function(t) {
                    var o = e(4),
                        r = this._getAppIdData();
                    return o(t, function(e, t) {
                        r[t] = e
                    }), this._setAppIdData(r)
                }, r.prototype._getHostByType = function(e) {
                    return this.hosts[e][this._getHostIndexByType(e)]
                }, r.prototype._getTimeoutMultiplier = function() {
                    return this._timeoutMultiplier
                }, r.prototype._getHostIndexByType = function(e) {
                    return this._hostIndexes[e]
                }, r.prototype._setHostIndexByType = function(t, o) {
                    var r = e(21),
                        n = r(this._hostIndexes);
                    return n[o] = t, this._partialAppIdDataUpdate({
                        hostIndexes: n
                    }), t
                }, r.prototype._incrementHostIndex = function(e) {
                    return this._setHostIndexByType((this._getHostIndexByType(e) + 1) % this.hosts[e].length, e)
                }, r.prototype._incrementTimeoutMultipler = function() {
                    var e = Math.max(this._timeoutMultiplier + 1, 4);
                    return this._partialAppIdDataUpdate({
                        timeoutMultiplier: e
                    })
                }, r.prototype._getTimeoutsForRequest = function(e) {
                    return {
                        connect: this._timeouts.connect * this._timeoutMultiplier,
                        complete: this._timeouts[e] * this._timeoutMultiplier
                    }
                }
            }).call(this, e(11))
        }, {
            1: 1,
            11: 11,
            14: 14,
            21: 21,
            24: 24,
            25: 25,
            26: 26,
            30: 30,
            4: 4,
            7: 7
        }],
        14: [function(e, t, o) {
            function r(e, t) {
                this.indexName = t, this.as = e, this.typeAheadArgs = null, this.typeAheadValueOption = null, this.cache = {}
            }
            var n = e(20),
                i = e(22),
                s = e(23);
            t.exports = r, r.prototype.clearCache = function() {
                this.cache = {}
            }, r.prototype.search = n("query"), r.prototype.similarSearch = n("similarQuery"), r.prototype.browse = function(t, o, r) {
                var n, i, s = e(27),
                    a = this;
                0 === arguments.length || 1 === arguments.length && "function" == typeof arguments[0] ? (n = 0, r = arguments[0], t = void 0) : "number" == typeof arguments[0] ? (n = arguments[0], "number" == typeof arguments[1] ? i = arguments[1] : "function" == typeof arguments[1] && (r = arguments[1], i = void 0), t = void 0, o = void 0) : "object" == typeof arguments[0] ? ("function" == typeof arguments[1] && (r = arguments[1]), o = arguments[0], t = void 0) : "string" == typeof arguments[0] && "function" == typeof arguments[1] && (r = arguments[1], o = void 0), o = s({}, o || {}, {
                    page: n,
                    hitsPerPage: i,
                    query: t
                });
                var c = this.as._getSearchParams(o, "");
                return this.as._jsonRequest({
                    method: "POST",
                    url: "/1/indexes/" + encodeURIComponent(a.indexName) + "/browse",
                    body: {
                        params: c
                    },
                    hostType: "read",
                    callback: r
                })
            }, r.prototype.browseFrom = function(e, t) {
                return this.as._jsonRequest({
                    method: "POST",
                    url: "/1/indexes/" + encodeURIComponent(this.indexName) + "/browse",
                    body: {
                        cursor: e
                    },
                    hostType: "read",
                    callback: t
                })
            }, r.prototype.searchForFacetValues = function(t, o) {
                var r = e(21),
                    n = e(28),
                    i = "Usage: index.searchForFacetValues({facetName, facetQuery, ...params}[, callback])";
                if (void 0 === t.facetName || void 0 === t.facetQuery) throw new Error(i);
                var s = t.facetName,
                    a = n(r(t), function(e) {
                        return "facetName" === e
                    }),
                    c = this.as._getSearchParams(a, "");
                return this.as._jsonRequest({
                    method: "POST",
                    url: "/1/indexes/" + encodeURIComponent(this.indexName) + "/facets/" + encodeURIComponent(s) + "/query",
                    hostType: "read",
                    body: {
                        params: c
                    },
                    callback: o
                })
            }, r.prototype.searchFacet = i(function(e, t) {
                return this.searchForFacetValues(e, t)
            }, s("index.searchFacet(params[, callback])", "index.searchForFacetValues(params[, callback])")), r.prototype._search = function(e, t, o, r) {
                return this.as._jsonRequest({
                    cache: this.cache,
                    method: "POST",
                    url: t || "/1/indexes/" + encodeURIComponent(this.indexName) + "/query",
                    body: {
                        params: e
                    },
                    hostType: "read",
                    fallback: {
                        method: "GET",
                        url: "/1/indexes/" + encodeURIComponent(this.indexName),
                        body: {
                            params: e
                        }
                    },
                    callback: o,
                    additionalUA: r
                })
            }, r.prototype.getObject = function(e, t, o) {
                var r = this;
                1 !== arguments.length && "function" != typeof t || (o = t, t = void 0);
                var n = "";
                if (void 0 !== t) {
                    n = "?attributes=";
                    for (var i = 0; i < t.length; ++i) 0 !== i && (n += ","), n += t[i]
                }
                return this.as._jsonRequest({
                    method: "GET",
                    url: "/1/indexes/" + encodeURIComponent(r.indexName) + "/" + encodeURIComponent(e) + n,
                    hostType: "read",
                    callback: o
                })
            }, r.prototype.getObjects = function(t, o, r) {
                var n = e(7),
                    i = e(26),
                    s = "Usage: index.getObjects(arrayOfObjectIDs[, callback])";
                if (!n(t)) throw new Error(s);
                var a = this;
                1 !== arguments.length && "function" != typeof o || (r = o, o = void 0);
                var c = {
                    requests: i(t, function(e) {
                        var t = {
                            indexName: a.indexName,
                            objectID: e
                        };
                        return o && (t.attributesToRetrieve = o.join(",")), t
                    })
                };
                return this.as._jsonRequest({
                    method: "POST",
                    url: "/1/indexes/*/objects",
                    hostType: "read",
                    body: c,
                    callback: r
                })
            }, r.prototype.as = null, r.prototype.indexName = null, r.prototype.typeAheadArgs = null, r.prototype.typeAheadValueOption = null
        }, {
            20: 20,
            21: 21,
            22: 22,
            23: 23,
            26: 26,
            27: 27,
            28: 28,
            7: 7
        }],
        15: [function(e, t, o) {
            "use strict";
            var r = e(13),
                n = e(16);
            t.exports = n(r, "(lite) ")
        }, {
            13: 13,
            16: 16
        }],
        16: [function(e, t, o) {
            (function(o) {
                "use strict";
                var r = e(5),
                    n = r.Promise || e(3).Promise;
                t.exports = function(t, i) {
                    function s(t, o, r) {
                        var n = e(21),
                            i = e(17);
                        return r = n(r || {}), void 0 === r.protocol && (r.protocol = i()), r._ua = r._ua || s.ua, new a(t, o, r)
                    }

                    function a() {
                        t.apply(this, arguments)
                    }
                    var c = e(6),
                        u = e(24),
                        l = e(18),
                        p = e(19),
                        f = e(29);
                    i = i || "", "debug" === o.env.NODE_ENV && e(1).enable("algoliasearch*"), s.version = e(31), s.ua = "Algolia for vanilla JavaScript " + i + s.version, s.initPlaces = f(s), r.__algolia = {
                        debug: e(1),
                        algoliasearch: s
                    };
                    var d = {
                        hasXMLHttpRequest: "XMLHttpRequest" in r,
                        hasXDomainRequest: "XDomainRequest" in r
                    };
                    return d.hasXMLHttpRequest && (d.cors = "withCredentials" in new XMLHttpRequest), c(a, t), a.prototype._request = function(e, t) {
                        return new n(function(o, r) {
                            function n() {
                                if (!h) {
                                    clearTimeout(f);
                                    var e;
                                    try {
                                        e = {
                                            body: JSON.parse(m.responseText),
                                            responseText: m.responseText,
                                            statusCode: m.status,
                                            headers: m.getAllResponseHeaders && m.getAllResponseHeaders() || {}
                                        }
                                    } catch (t) {
                                        e = new u.UnparsableJSON({
                                            more: m.responseText
                                        })
                                    }
                                    e instanceof u.UnparsableJSON ? r(e) : o(e)
                                }
                            }

                            function i(e) {
                                h || (clearTimeout(f), r(new u.Network({
                                    more: e
                                })))
                            }

                            function s() {
                                h = !0, m.abort(), r(new u.RequestTimeout)
                            }

                            function a() {
                                g = !0, clearTimeout(f), f = setTimeout(s, t.timeouts.complete)
                            }

                            function c() {
                                g || a()
                            }

                            function p() {
                                !g && m.readyState > 1 && a()
                            }
                            if (!d.cors && !d.hasXDomainRequest) return void r(new u.Network("CORS not supported"));
                            e = l(e, t.headers);
                            var f, h, y = t.body,
                                m = d.cors ? new XMLHttpRequest : new XDomainRequest,
                                g = !1;
                            f = setTimeout(s, t.timeouts.connect), m.onprogress = c, "onreadystatechange" in m && (m.onreadystatechange = p), m.onload = n, m.onerror = i, m instanceof XMLHttpRequest ? m.open(t.method, e, !0) : m.open(t.method, e), d.cors && (y && ("POST" === t.method ? m.setRequestHeader("content-type", "application/x-www-form-urlencoded") : m.setRequestHeader("content-type", "application/json")), m.setRequestHeader("accept", "application/json")), m.send(y)
                        })
                    }, a.prototype._request.fallback = function(e, t) {
                        return e = l(e, t.headers), new n(function(o, r) {
                            p(e, t, function(e, t) {
                                return e ? void r(e) : void o(t);
                            })
                        })
                    }, a.prototype._promise = {
                        reject: function(e) {
                            return n.reject(e)
                        },
                        resolve: function(e) {
                            return n.resolve(e)
                        },
                        delay: function(e) {
                            return new n(function(t) {
                                setTimeout(t, e)
                            })
                        }
                    }, s
                }
            }).call(this, e(11))
        }, {
            1: 1,
            11: 11,
            17: 17,
            18: 18,
            19: 19,
            21: 21,
            24: 24,
            29: 29,
            3: 3,
            31: 31,
            5: 5,
            6: 6
        }],
        17: [function(e, t, o) {
            "use strict";

            function r() {
                var e = window.document.location.protocol;
                return "http:" !== e && "https:" !== e && (e = "http:"), e
            }
            t.exports = r
        }, {}],
        18: [function(e, t, o) {
            "use strict";

            function r(e, t) {
                return e += /\?/.test(e) ? "&" : "?", e + n(t)
            }
            t.exports = r;
            var n = e(12)
        }, {
            12: 12
        }],
        19: [function(e, t, o) {
            "use strict";

            function r(e, t, o) {
                function r() {
                    t.debug("JSONP: success"), m || f || (m = !0, p || (t.debug("JSONP: Fail. Script loaded but did not call the callback"), a(), o(new n.JSONPScriptFail)))
                }

                function s() {
                    "loaded" !== this.readyState && "complete" !== this.readyState || r()
                }

                function a() {
                    clearTimeout(g), h.onload = null, h.onreadystatechange = null, h.onerror = null, d.removeChild(h)
                }

                function c() {
                    try {
                        delete window[y], delete window[y + "_loaded"]
                    } catch (e) {
                        window[y] = window[y + "_loaded"] = void 0
                    }
                }

                function u() {
                    t.debug("JSONP: Script timeout"), f = !0, a(), o(new n.RequestTimeout)
                }

                function l() {
                    t.debug("JSONP: Script error"), m || f || (a(), o(new n.JSONPScriptError))
                }
                if ("GET" !== t.method) return void o(new Error("Method " + t.method + " " + e + " is not supported by JSONP."));
                t.debug("JSONP: start");
                var p = !1,
                    f = !1;
                i += 1;
                var d = document.getElementsByTagName("head")[0],
                    h = document.createElement("script"),
                    y = "algoliaJSONP_" + i,
                    m = !1;
                window[y] = function(e) {
                    return c(), f ? void t.debug("JSONP: Late answer, ignoring") : (p = !0, a(), void o(null, {
                        body: e
                    }))
                }, e += "&callback=" + y, t.jsonBody && t.jsonBody.params && (e += "&" + t.jsonBody.params);
                var g = setTimeout(u, t.timeouts.complete);
                h.onreadystatechange = s, h.onload = r, h.onerror = l, h.async = !0, h.defer = !0, h.src = e, d.appendChild(h)
            }
            t.exports = r;
            var n = e(24),
                i = 0
        }, {
            24: 24
        }],
        20: [function(e, t, o) {
            function r(e, t) {
                return function(o, r, i) {
                    if ("function" == typeof o && "object" == typeof r || "object" == typeof i) throw new n.AlgoliaSearchError("index.search usage is index.search(query, params, cb)");
                    0 === arguments.length || "function" == typeof o ? (i = o, o = "") : 1 !== arguments.length && "function" != typeof r || (i = r, r = void 0), "object" == typeof o && null !== o ? (r = o, o = void 0) : void 0 !== o && null !== o || (o = "");
                    var s = "";
                    void 0 !== o && (s += e + "=" + encodeURIComponent(o));
                    var a;
                    return void 0 !== r && (r.additionalUA && (a = r.additionalUA, delete r.additionalUA), s = this.as._getSearchParams(r, s)), this._search(s, t, i, a)
                }
            }
            t.exports = r;
            var n = e(24)
        }, {
            24: 24
        }],
        21: [function(e, t, o) {
            t.exports = function(e) {
                return JSON.parse(JSON.stringify(e))
            }
        }, {}],
        22: [function(e, t, o) {
            t.exports = function(e, t) {
                function o() {
                    return r || (console.warn(t), r = !0), e.apply(this, arguments)
                }
                var r = !1;
                return o
            }
        }, {}],
        23: [function(e, t, o) {
            t.exports = function(e, t) {
                var o = e.toLowerCase().replace(/[\.\(\)]/g, "");
                return "algoliasearch: `" + e + "` was replaced by `" + t + "`. Please see https://github.com/algolia/algoliasearch-client-javascript/wiki/Deprecated#" + o
            }
        }, {}],
        24: [function(e, t, o) {
            "use strict";

            function r(t, o) {
                var r = e(4),
                    n = this;
                "function" == typeof Error.captureStackTrace ? Error.captureStackTrace(this, this.constructor) : n.stack = (new Error).stack || "Cannot get a stacktrace, browser is too old", this.name = "AlgoliaSearchError", this.message = t || "Unknown error", o && r(o, function(e, t) {
                    n[t] = e
                })
            }

            function n(e, t) {
                function o() {
                    var o = Array.prototype.slice.call(arguments, 0);
                    "string" != typeof o[0] && o.unshift(t), r.apply(this, o), this.name = "AlgoliaSearch" + e + "Error"
                }
                return i(o, r), o
            }
            var i = e(6);
            i(r, Error), t.exports = {
                AlgoliaSearchError: r,
                UnparsableJSON: n("UnparsableJSON", "Could not parse the incoming response as JSON, see err.more for details"),
                RequestTimeout: n("RequestTimeout", "Request timedout before getting a response"),
                Network: n("Network", "Network issue, see err.more for details"),
                JSONPScriptFail: n("JSONPScriptFail", "<script> was loaded but did not call our provided callback"),
                JSONPScriptError: n("JSONPScriptError", "<script> unable to load due to an `error` event on it"),
                Unknown: n("Unknown", "Unknown error occured")
            }
        }, {
            4: 4,
            6: 6
        }],
        25: [function(e, t, o) {
            t.exports = function(e, t) {
                t(e, 0)
            }
        }, {}],
        26: [function(e, t, o) {
            var r = e(4);
            t.exports = function(e, t) {
                var o = [];
                return r(e, function(r, n) {
                    o.push(t(r, n, e))
                }), o
            }
        }, {
            4: 4
        }],
        27: [function(e, t, o) {
            var r = e(4);
            t.exports = function n(e) {
                var t = Array.prototype.slice.call(arguments);
                return r(t, function(t) {
                    for (var o in t) t.hasOwnProperty(o) && ("object" == typeof e[o] && "object" == typeof t[o] ? e[o] = n({}, e[o], t[o]) : void 0 !== t[o] && (e[o] = t[o]))
                }), e
            }
        }, {
            4: 4
        }],
        28: [function(e, t, o) {
            t.exports = function(t, o) {
                var r = e(9),
                    n = e(4),
                    i = {};
                return n(r(t), function(e) {
                    o(e) !== !0 && (i[e] = t[e])
                }), i
            }
        }, {
            4: 4,
            9: 9
        }],
        29: [function(e, t, o) {
            function r(t) {
                return function(o, r, i) {
                    var s = e(21);
                    i = i && s(i) || {}, i.hosts = i.hosts || ["places-dsn.algolia.net", "places-1.algolianet.com", "places-2.algolianet.com", "places-3.algolianet.com"], 0 !== arguments.length && "object" != typeof o && void 0 !== o || (o = "", r = "", i._allowEmptyCredentials = !0);
                    var a = t(o, r, i),
                        c = a.initIndex("places");
                    return c.search = n("query", "/1/places/query"), c.getObject = function(e, t) {
                        return this.as._jsonRequest({
                            method: "GET",
                            url: "/1/places/" + encodeURIComponent(e),
                            hostType: "read",
                            callback: t
                        })
                    }, c
                }
            }
            t.exports = r;
            var n = e(20)
        }, {
            20: 20,
            21: 21
        }],
        30: [function(e, t, o) {
            (function(o) {
                function r(e, t) {
                    return c("localStorage failed with", t), s(), a = l, a.get(e)
                }

                function n(e, t) {
                    return 1 === arguments.length ? a.get(e) : a.set(e, t)
                }

                function i() {
                    try {
                        return "localStorage" in o && null !== o.localStorage && (o.localStorage[u] || o.localStorage.setItem(u, JSON.stringify({})), !0)
                    } catch (e) {
                        return !1
                    }
                }

                function s() {
                    try {
                        o.localStorage.removeItem(u)
                    } catch (e) {}
                }
                var a, c = e(1)("algoliasearch:src/hostIndexState.js"),
                    u = "algoliasearch-client-js",
                    l = {
                        state: {},
                        set: function(e, t) {
                            return this.state[e] = t, this.state[e]
                        },
                        get: function(e) {
                            return this.state[e] || null
                        }
                    },
                    p = {
                        set: function(e, t) {
                            l.set(e, t);
                            try {
                                var n = JSON.parse(o.localStorage[u]);
                                return n[e] = t, o.localStorage[u] = JSON.stringify(n), n[e]
                            } catch (i) {
                                return r(e, i)
                            }
                        },
                        get: function(e) {
                            try {
                                return JSON.parse(o.localStorage[u])[e] || null
                            } catch (t) {
                                return r(e, t)
                            }
                        }
                    };
                a = i() ? p : l, t.exports = {
                    get: n,
                    set: n,
                    supportsLocalStorage: i
                }
            }).call(this, "undefined" != typeof global ? global : "undefined" != typeof self ? self : "undefined" != typeof window ? window : {})
        }, {
            1: 1
        }],
        31: [function(e, t, o) {
            "use strict";
            t.exports = "3.24.7"
        }, {}]
    }, {}, [15])(15)
});;
! function($) {
    $.fn.igsearchbox = function(args) {
        const client = algoliasearch(args.algolia_appid, args.algolia_key),
            index = client.initIndex(args.algolia_index + args.lang),
            currency_tx = args.currency_tx,
            mapper = args.mapper,
            $this = $(this);
        let currency_format = args.currency_format,
            $searchWrapper = $('.search-wrapper'),
            htmlGet = null;
        $('#ig-header-search-box-submit').click(function() {
            initSearchPage();
        });
        this.keyup(function() {
            initSearchPage();
        });

        function initSearchPage() {
            const query = $this.val().trim(),
                $glossy = $('.glossy');
            if ($glossy.hasClass('backdrop')) {
                $glossy.removeClass('backdrop');
            }
            $('#search-platform, #search-type, #search-category, #ig-search-sortby').each(function(i, item) {
                const $this = $(item);
                if ($this.val()) {
                    $this.data('is-reset', true).val(null).trigger('change');
                }
            });
            $('.ig-pm-resetfields:visible').click();
            $('#ig-pm-filters').find('input[name=instock],input[name=preorder],input[name=is_draft]').filter(':checked').prop('checked', false);
            if (0 === $searchWrapper.length) {
                $searchWrapper = $('.search-wrapper-ajax');
                const $body = $('body');
                $('.search-filters-container,.search-wrapper-ajax').removeClass('hidden');
                $body.removeClass('blur').addClass('shadowed');
                $('#ig-header-search-box-submit').fadeOut(300);
                $('.main-content,.actions-footer').hide();
                initSearchSelects();
            }
            index.search(query, {
                'hitsPerPage': 60,
                'filters': args.filters
            }, function(err, content) {
                if (content && content.query == $this.val()) {
                    let hits = [];
                    for (let i = 0; i < content.hits.length; i++) {
                        const hit = content.hits[i];
                        if (mapper) {
                            mapper(hit);
                        }
                        if (hit.platforms.includes('12')) {
                            hit.platform_type = 'xbox-series-x-s';
                        } else if (hit.platforms.includes('11')) {
                            hit.platform_type = 'xbox-one';
                        } else if (hit.platforms.includes('10')) {
                            hit.platform_type = 'xbox-360';
                        }
                        let platformIcon = '<div class="platform platform-' + hit.platform_type + '">' +
                            '<div class="icon-' + hit.platform_type + ' icon-s"></div>' +
                            '</div>';
                        const canDisplayVideoPreview = hit.can_display_video_preview === '1';
                        let $li = $('<div class="item force-badge">' +
                            '<a class="cover ' + (canDisplayVideoPreview ? 'video' : '') + '">' +
                            '<div class="fallback"></div>' +
                            '<picture>' +
                            '<img class="picture" />' +
                            '</picture>' +
                            (canDisplayVideoPreview ? '<video class="video-preview" loop="" muted="" preload="none"><source type="video/webm" /></video>' : '') +
                            (!hit.platforms.includes('1') ? platformIcon : '') +
                            (hit.discount && hit.discount < 100 ? '<div class="discount"></div>' : '') +
                            '</a>' +
                            '<div class="information">' +
                            '<div class="text">' +
                            '<div class="name"><div class="title"></div></div>' +
                            (hit.preorder == 1 ? '<div class="date"></div>' : '') +
                            '</div>' +
                            (hit.price ? '<div class="price"></div>' : '') +
                            '</div>' +
                            '</div>').data('price', hit.price).data('region', hit.region);
                        $li.addClass(i <= 3 && content.hits.length > 8 ? 'categoryBest item' : 'item').fadeIn(300);
                        const $videoPreview = $li.find('.video-preview');
                        if ($videoPreview.length > 0) {
                            $videoPreview.find('source').attr('src', `/videos/products/${hit.prod_id}/800x450/${hit.seo_name}-preview.webm?v=${hit.video_preview_updated_at}`);
                        }
                        const $picture = $li.find('.picture');
                        $picture.attr('src', '/themes/igv2/images/lazy.svg');
                        const image = new Image();
                        image.src = hit.cover.replace('157x218', '380x218') + '?v=' + hit.updated_at;
                        image.onload = function() {
                            $picture.attr('src', image.src);
                        }
                        $li.find('a').attr('href', hit.url);
                        if (hit.url_target) {
                            $li.find('a').attr('target', hit.url_target);
                        }
                        let price = hit.price;
                        if (price) {
                            price = parseFloat(price);
                            if (price <= 0) {
                                price = null;
                            } else {
                                if (currency_tx) {
                                    price = price * currency_tx;
                                }
                                price = currency_format.replace('%s', price.toFixed(2));
                            }
                        }
                        let fullName = hit.name;
                        if (hit.region != 'Worldwide') {
                            fullName += ' - ' + hit.region;
                        }
                        $li.find('.price').html(price ? price : 'N/A');
                        $li.find('.discount').text(hit.discount > 0 && hit.discount < 100 ? -hit.discount + '%' : 'N/A');
                        $li.find('.title,.fallback').text(fullName).attr('title', fullName);
                        if (hit.is_dlc == 1) {
                            $li.find('.name').prepend('<span class="dlc">DLC ');
                        }
                        if (hit.preorder == 1) {
                            $li.find('.date').append('<span class="preorder ">' + window.globalLangs._LANGUAGES_PRODUCT_BADGE_PREORDER_).append(formatPreorderDate(hit.avail_date));
                        }
                        hits.push($li);
                    }
                    const baseQueryUrl = $('#ig-search-form').attr('action') + '?query=' + content.query;
                    $('#ig-pm-filters input[name=query]').val(content.query);
                    window.history.pushState('', '', baseQueryUrl);
                    $searchWrapper.html($('<div class="search listing-games">').append(hits));
                    if (content.nbPages > 1) {
                        const $pagination = $('<ul class="pagination"></ul>').appendTo($searchWrapper),
                            numberOfPages = Math.ceil((parseInt(content.nbHits) - 59) / 60) + 1;
                        $pagination.append('<li class="selected">1</li>');
                        $pagination.append($('<li>').append($('<a>').attr('href', baseQueryUrl + '&page=2').text('2')));
                        if (content.nbPages >= 4) {
                            $pagination.append('<li class="dotted">...</li>');
                        }
                        if (content.nbPages > 2) {
                            $pagination.append($('<li>').append($('<a>').attr('href', baseQueryUrl + '&page=' + numberOfPages).text(numberOfPages)));
                        }
                        $pagination.append($('<li>').append($('<a class="arrow"><div class="icon-arrow icon-xs"></div>').attr('href', baseQueryUrl + '&page=2')));
                    }
                    if (content.nbHits == 0) {
                        if (!htmlGet) {
                            $.get(window.location.pathname, {
                                noresult: 1,
                                ajax: 1
                            }, function(html) {
                                htmlGet = html;
                                $('.search-wrapper-ajax').html(htmlGet);
                            });
                        } else {
                            $('.search-wrapper-ajax').html(htmlGet);
                        }
                    }
                }
            });
        }
    };
}(window.jQuery);