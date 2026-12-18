;
(function($, document, undefined) {
    var pluses = /\+/g;

    function raw(s) {
        return s;
    }

    function decoded(s) {
        return decodeURIComponent(s.replace(pluses, ' '));
    }
    var config = $.cookie = function(key, value, options) {
        if (value !== undefined) {
            options = $.extend({}, config.defaults, options);
            if (value === null) {
                options.expires = -1;
            }
            if (typeof options.expires === 'number') {
                var days = options.expires,
                    t = options.expires = new Date();
                t.setDate(t.getDate() + days);
            }
            value = config.json ? JSON.stringify(value) : String(value);
            return (document.cookie = [encodeURIComponent(key), '=', config.raw ? value : encodeURIComponent(value), options.expires ? '; expires=' + options.expires.toUTCString() : '', options.path ? '; path=' + options.path : '', options.domain ? '; domain=' + options.domain : '', options.secure ? '; secure' : ''].join(''));
        }
        var decode = config.raw ? raw : decoded;
        var cookies = document.cookie.split('; ');
        for (var i = 0, l = cookies.length; i < l; i++) {
            var parts = cookies[i].split('=');
            if (decode(parts.shift()) === key) {
                var cookie = decode(parts.join('='));
                return config.json ? JSON.parse(cookie) : cookie;
            }
        }
        return null;
    };
    config.defaults = {};
    $.removeCookie = function(key, options) {
        if ($.cookie(key) !== null) {
            $.cookie(key, null, options);
            return true;
        }
        return false;
    };
})(jQuery, document);;

function AlgoliaExplainResults(a, b, c) {
    function d(a, b) {
        var c = [];
        if ("object" == typeof a && "matchedWords" in a && "value" in a) {
            for (var e = !1, f = 0; f < a.matchedWords.length; ++f) {
                var g = a.matchedWords[f];
                g in b || (b[g] = 1, e = !0)
            }
            e && c.push(a.value)
        } else if ("[object Array]" === Object.prototype.toString.call(a))
            for (var h = 0; h < a.length; ++h) {
                var i = d(a[h], b);
                c = c.concat(i)
            } else if ("object" == typeof a)
                for (var j in a) a.hasOwnProperty(j) && (c = c.concat(d(a[j], b)));
        return c
    }

    function e(a, b, c) {
        var f = a._highlightResult || a;
        if (-1 === c.indexOf(".")) return c in f ? d(f[c], b) : [];
        for (var g = c.split("."), h = f, i = 0; i < g.length; ++i) {
            if ("[object Array]" === Object.prototype.toString.call(h)) {
                for (var j = [], k = 0; k < h.length; ++k) j = j.concat(e(h[k], b, g.slice(i).join(".")));
                return j
            }
            if (!(g[i] in h)) return [];
            h = h[g[i]]
        }
        return d(h, b)
    }
    var f = {},
        g = {},
        h = e(a, g, b);
    if (f.title = h.length > 0 ? h[0] : "", f.subtitles = [], "undefined" != typeof c)
        for (var i = 0; i < c.length; ++i)
            for (var j = e(a, g, c[i]), k = 0; k < j.length; ++k) f.subtitles.push({
                attr: c[i],
                value: j[k]
            });
    return f
}
var ALGOLIA_VERSION = "2.8.0",
    AlgoliaSearch = function(a, b, c, d, e) {
        this.applicationID = a, this.apiKey = b, this.dsn = !1, this.dsnHost = null, this.hosts = [], this.currentHostIndex = 0, this.requestTimeoutInMs = 2e3, this.extraHeaders = [], this.jsonp = null;
        var f, g = "net";
        if ("string" == typeof c) f = c;
        else {
            var h = c || {};
            this._isUndefined(h.method) || (f = h.method), this._isUndefined(h.tld) || (g = h.tld), this._isUndefined(h.dsn) || (this.dsn = h.dsn), this._isUndefined(h.hosts) || (e = h.hosts), this._isUndefined(h.dsnHost) || (this.dsnHost = h.dsnHost), this._isUndefined(h.requestTimeoutInMs) || (this.requestTimeoutInMs = +h.requestTimeoutInMs), this._isUndefined(h.jsonp) || (this.jsonp = h.jsonp)
        }
        this._isUndefined(e) && (e = [this.applicationID + "-1.algolia." + g, this.applicationID + "-2.algolia." + g, this.applicationID + "-3.algolia." + g]), this.host_protocol = "http://", this._isUndefined(f) || null === f ? this.host_protocol = ("https:" == document.location.protocol ? "https" : "http") + "://" : ("https" === f || "HTTPS" === f) && (this.host_protocol = "https://");
        for (var i = 0; i < e.length; ++i) Math.random() > .5 && this.hosts.reverse(), this.hosts.push(this.host_protocol + e[i]);
        Math.random() > .5 && this.hosts.reverse(), (this.dsn || null != this.dsnHost) && this.hosts.unshift(this.dsnHost ? this.host_protocol + this.dsnHost : this.host_protocol + this.applicationID + "-dsn.algolia." + g)
    };
AlgoliaSearch.prototype = {
        deleteIndex: function(a, b) {
            this._jsonRequest({
                method: "DELETE",
                url: "/1/indexes/" + encodeURIComponent(a),
                callback: b
            })
        },
        moveIndex: function(a, b, c) {
            var d = {
                operation: "move",
                destination: b
            };
            this._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(a) + "/operation",
                body: d,
                callback: c
            })
        },
        copyIndex: function(a, b, c) {
            var d = {
                operation: "copy",
                destination: b
            };
            this._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(a) + "/operation",
                body: d,
                callback: c
            })
        },
        getLogs: function(a, b, c) {
            this._isUndefined(b) && (b = 0), this._isUndefined(c) && (c = 10), this._jsonRequest({
                method: "GET",
                url: "/1/logs?offset=" + b + "&length=" + c,
                callback: a
            })
        },
        listIndexes: function(a, b) {
            var c = b ? "?page=" + b : "";
            this._jsonRequest({
                method: "GET",
                url: "/1/indexes" + c,
                callback: a
            })
        },
        initIndex: function(a) {
            return new this.Index(this, a)
        },
        listUserKeys: function(a) {
            this._jsonRequest({
                method: "GET",
                url: "/1/keys",
                callback: a
            })
        },
        getUserKeyACL: function(a, b) {
            this._jsonRequest({
                method: "GET",
                url: "/1/keys/" + a,
                callback: b
            })
        },
        deleteUserKey: function(a, b) {
            this._jsonRequest({
                method: "DELETE",
                url: "/1/keys/" + a,
                callback: b
            })
        },
        addUserKey: function(a, b) {
            var c = {};
            c.acl = a, this._jsonRequest({
                method: "POST",
                url: "/1/keys",
                body: c,
                callback: b
            })
        },
        addUserKeyWithValidity: function(a, b, c, d, e) {
            var f = this,
                g = {};
            g.acl = a, g.validity = b, g.maxQueriesPerIPPerHour = c, g.maxHitsPerQuery = d, this._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + f.indexName + "/keys",
                body: g,
                callback: e
            })
        },
        setSecurityTags: function(a) {
            if ("[object Array]" === Object.prototype.toString.call(a)) {
                for (var b = [], c = 0; c < a.length; ++c)
                    if ("[object Array]" === Object.prototype.toString.call(a[c])) {
                        for (var d = [], e = 0; e < a[c].length; ++e) d.push(a[c][e]);
                        b.push("(" + d.join(",") + ")")
                    } else b.push(a[c]);
                a = b.join(",")
            }
            this.tagFilters = a
        },
        setUserToken: function(a) {
            this.userToken = a
        },
        startQueriesBatch: function() {
            this.batch = []
        },
        addQueryInBatch: function(a, b, c) {
            var d = "query=" + encodeURIComponent(b);
            this._isUndefined(c) || null === c || (d = this._getSearchParams(c, d)), this.batch.push({
                indexName: a,
                params: d
            })
        },
        clearCache: function() {
            this.cache = {}
        },
        sendQueriesBatch: function(a, b) {
            var c = this,
                d = {
                    requests: [],
                    apiKey: this.apiKey,
                    appID: this.applicationID
                };
            this.userToken && (d["X-Algolia-UserToken"] = this.userToken), this.tagFilters && (d["X-Algolia-TagFilters"] = this.tagFilters);
            for (var e = 0; e < c.batch.length; ++e) d.requests.push(c.batch[e]);
            if (window.clearTimeout(c.onDelayTrigger), !this._isUndefined(b) && null !== b && b > 0) {
                var f = window.setTimeout(function() {
                    c._sendQueriesBatch(d, a)
                }, b);
                c.onDelayTrigger = f
            } else this._sendQueriesBatch(d, a)
        },
        setRequestTimeout: function(a) {
            a && (this.requestTimeoutInMs = parseInt(a, 10))
        },
        Index: function(a, b) {
            this.indexName = b, this.as = a, this.typeAheadArgs = null, this.typeAheadValueOption = null
        },
        setExtraHeader: function(a, b) {
            this.extraHeaders.push({
                key: a,
                value: b
            })
        },
        _sendQueriesBatch: function(a, b) {
            if (null === this.jsonp) {
                var c = this;
                this._jsonRequest({
                    cache: this.cache,
                    method: "POST",
                    url: "/1/indexes/*/queries",
                    body: a,
                    callback: function(d, e) {
                        d ? (c.jsonp = !1, b && b(d, e)) : (c.jsonp = !0, c._sendQueriesBatch(a, b))
                    }
                })
            } else if (this.jsonp) {
                for (var d = "", e = 0; e < a.requests.length; ++e) {
                    var f = "/1/indexes/" + encodeURIComponent(a.requests[e].indexName) + "?" + a.requests[e].params;
                    d += e + "=" + encodeURIComponent(f) + "&"
                }
                this._jsonRequest({
                    cache: this.cache,
                    method: "GET",
                    url: "/1/indexes/*",
                    body: {
                        params: d
                    },
                    callback: b
                })
            } else this._jsonRequest({
                cache: this.cache,
                method: "POST",
                url: "/1/indexes/*/queries",
                body: a,
                callback: b
            })
        },
        _jsonRequest: function(a) {
            var b = 0,
                c = this,
                d = a.callback,
                e = null,
                f = a.url;
            if (this._isUndefined(a.body) || (f = a.url + "_body_" + JSON.stringify(a.body)), !this._isUndefined(a.cache) && (e = a.cache, !this._isUndefined(e[f]))) return void(this._isUndefined(d) || setTimeout(function() {
                d(!0, e[f])
            }, 1));
            var g = function() {
                return b >= c.hosts.length ? void(c._isUndefined(d) || (b = 0, d(!1, {
                    message: "Cannot connect the Algolia's Search API. Please send an email to support@algolia.com to report the issue."
                }))) : (a.callback = function(h, i, j, k) {
                    i || c._isUndefined(k) || window.console && console.log("Error: " + k.message), i && !c._isUndefined(a.cache) && (e[f] = k), !i && h ? (c.currentHostIndex = ++c.currentHostIndex % c.hosts.length, b += 1, g()) : (b = 0, c._isUndefined(d) || d(i, k))
                }, a.hostname = c.hosts[c.currentHostIndex], void c._jsonRequestByHost(a))
            };
            g()
        },
        _jsonRequestByHost: function(a) {
            var b = a.hostname + a.url;
            this.jsonp ? this._makeJsonpRequestByHost(b, a) : this._makeXmlHttpRequestByHost(b, a)
        },
        _makeJsonpRequestByHost: function(a, b) {
            if ("GET" !== b.method) return void b.callback(!0, !1, null, {
                message: "Method " + b.method + " " + a + " is not supported by JSONP."
            });
            this.jsonpCounter = this.jsonpCounter || 0, this.jsonpCounter += 1;
            var c = document.getElementsByTagName("head")[0],
                d = document.createElement("script"),
                e = "algoliaJSONP_" + this.jsonpCounter,
                f = !1,
                g = null;
            window[e] = function(a) {
                b.callback(!1, !0, null, a);
                try {
                    delete window[e]
                } catch (c) {
                    window[e] = void 0
                }
            }, d.type = "text/javascript", d.src = a + "?callback=" + e + "," + this.applicationID + "," + this.apiKey, b.body["X-Algolia-TagFilters"] && (d.src += "&X-Algolia-TagFilters=" + encodeURIComponent(b.body["X-Algolia-TagFilters"])), b.body["X-Algolia-UserToken"] && (d.src += "&X-Algolia-UserToken=" + encodeURIComponent(b.body["X-Algolia-UserToken"])), b.body && b.body.params && (d.src += "&" + b.body.params), g = setTimeout(function() {
                d.onload = d.onreadystatechange = d.onerror = null, window[e] = function() {
                    try {
                        delete window[e]
                    } catch (a) {
                        window[e] = void 0
                    }
                }, b.callback(!0, !1, null, {
                    message: "Timeout - Failed to load JSONP script."
                }), c.removeChild(d), clearTimeout(g), g = null
            }, this.requestTimeoutInMs), d.onload = d.onreadystatechange = function() {
                if (clearTimeout(g), g = null, !(f || this.readyState && "loaded" != this.readyState && "complete" != this.readyState)) {
                    if (f = !0, "undefined" == typeof window[e + "_loaded"]) {
                        b.callback(!0, !1, null, {
                            message: "Failed to load JSONP script."
                        });
                        try {
                            delete window[e]
                        } catch (a) {
                            window[e] = void 0
                        }
                    } else try {
                        delete window[e + "_loaded"]
                    } catch (a) {
                        window[e + "_loaded"] = void 0
                    }
                    d.onload = d.onreadystatechange = null, c.removeChild(d)
                }
            }, d.onerror = function() {
                clearTimeout(g), g = null, b.callback(!0, !1, null, {
                    message: "Failed to load JSONP script."
                }), c.removeChild(d);
                try {
                    delete window[e]
                } catch (a) {
                    window[e] = void 0
                }
            }, c.appendChild(d)
        },
        _makeXmlHttpRequestByHost: function(a, b) {
            var c = this,
                d = window.XMLHttpRequest ? new XMLHttpRequest : {},
                e = null,
                f = null;
            if (this._isUndefined(b.body) || (e = JSON.stringify(b.body)), "withCredentials" in d) {
                d.open(b.method, a, !0), (this._isUndefined(b.removeCustomHTTPHeaders) || !b.removeCustomHTTPHeaders) && (d.setRequestHeader("X-Algolia-API-Key", this.apiKey), d.setRequestHeader("X-Algolia-Application-Id", this.applicationID)), d.timeout = this.requestTimeoutInMs;
                for (var g = 0; g < this.extraHeaders.length; ++g) d.setRequestHeader(this.extraHeaders[g].key, this.extraHeaders[g].value);
                null !== e && d.setRequestHeader("Content-type", "application/json")
            } else {
                if ("undefined" == typeof XDomainRequest) return void b.callback(!1, !1, null, {
                    message: "CORS not supported"
                });
                d = new XDomainRequest, d.open(b.method, a)
            }
            f = setTimeout(function() {
                return d.abort(), d.aborted === !0 ? void stopLoadAnimation() : (b.callback(!0, !1, null, {
                    message: "Timeout - Could not connect to endpoint " + a
                }), clearTimeout(f), void(f = null))
            }, this.requestTimeoutInMs), d.onload = function(a) {
                if (clearTimeout(f), f = null, c._isUndefined(a) || null === a.target) b.callback(!1, !0, a, JSON.parse(d.responseText));
                else {
                    var e = 0 === a.target.status || 503 === a.target.status,
                        g = !1,
                        h = null;
                    "undefined" != typeof XDomainRequest ? (h = a.target.responseText, g = h && h.length > 0) : (h = a.target.response, g = 200 === a.target.status || 201 === a.target.status), b.callback(e, g, a.target, h ? JSON.parse(h) : null)
                }
            }, d.ontimeout = function() {}, d.onerror = function(a) {
                clearTimeout(f), f = null, b.callback(!0, !1, null, {
                    message: "Could not connect to host",
                    error: a
                })
            }, d.send(e)
        },
        _getSearchParams: function(a, b) {
            if (this._isUndefined(a) || null === a) return b;
            for (var c in a) null !== c && a.hasOwnProperty(c) && (b += 0 === b.length ? "?" : "&", b += c + "=" + encodeURIComponent("[object Array]" === Object.prototype.toString.call(a[c]) ? JSON.stringify(a[c]) : a[c]));
            return b
        },
        _isUndefined: function(a) {
            return void 0 === a
        },
        applicationID: null,
        apiKey: null,
        tagFilters: null,
        userToken: null,
        hosts: [],
        cache: {},
        extraHeaders: []
    }, AlgoliaSearch.prototype.Index.prototype = {
        clearCache: function() {
            this.cache = {}
        },
        addObject: function(a, b, c) {
            var d = this;
            this.as._jsonRequest(this.as._isUndefined(c) ? {
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(d.indexName),
                body: a,
                callback: b
            } : {
                method: "PUT",
                url: "/1/indexes/" + encodeURIComponent(d.indexName) + "/" + encodeURIComponent(c),
                body: a,
                callback: b
            })
        },
        addObjects: function(a, b) {
            for (var c = this, d = {
                    requests: []
                }, e = 0; e < a.length; ++e) {
                var f = {
                    action: "addObject",
                    body: a[e]
                };
                d.requests.push(f)
            }
            this.as._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/batch",
                body: d,
                callback: b
            })
        },
        getObject: function(a, b, c) {
            var d = this,
                e = "";
            if (!this.as._isUndefined(c)) {
                e = "?attributes=";
                for (var f = 0; f < c.length; ++f) 0 !== f && (e += ","), e += c[f]
            }
            this.as._jsonRequest({
                method: "GET",
                url: "/1/indexes/" + encodeURIComponent(d.indexName) + "/" + encodeURIComponent(a) + e,
                callback: b
            })
        },
        partialUpdateObject: function(a, b) {
            var c = this;
            this.as._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/" + encodeURIComponent(a.objectID) + "/partial",
                body: a,
                callback: b
            })
        },
        partialUpdateObjects: function(a, b) {
            for (var c = this, d = {
                    requests: []
                }, e = 0; e < a.length; ++e) {
                var f = {
                    action: "partialUpdateObject",
                    objectID: a[e].objectID,
                    body: a[e]
                };
                d.requests.push(f)
            }
            this.as._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/batch",
                body: d,
                callback: b
            })
        },
        saveObject: function(a, b) {
            var c = this;
            this.as._jsonRequest({
                method: "PUT",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/" + encodeURIComponent(a.objectID),
                body: a,
                callback: b
            })
        },
        saveObjects: function(a, b) {
            for (var c = this, d = {
                    requests: []
                }, e = 0; e < a.length; ++e) {
                var f = {
                    action: "updateObject",
                    objectID: a[e].objectID,
                    body: a[e]
                };
                d.requests.push(f)
            }
            this.as._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/batch",
                body: d,
                callback: b
            })
        },
        deleteObject: function(a, b) {
            if (null === a || 0 === a.length) return void b(!1, {
                message: "empty objectID"
            });
            var c = this;
            this.as._jsonRequest({
                method: "DELETE",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/" + encodeURIComponent(a),
                callback: b
            })
        },
        search: function(a, b, c, d) {
            var e = this,
                f = "query=" + encodeURIComponent(a);
            if (this.as._isUndefined(c) || null === c || (f = this.as._getSearchParams(c, f)), window.clearTimeout(e.onDelayTrigger), !this.as._isUndefined(d) && null !== d && d > 0) {
                var g = window.setTimeout(function() {
                    e._search(f, b)
                }, d);
                e.onDelayTrigger = g
            } else this._search(f, b)
        },
        browse: function(a, b, c) {
            var d = this,
                e = "?page=" + a;
            this.as._isUndefined(c) || (e += "&hitsPerPage=" + c), this.as._jsonRequest({
                method: "GET",
                url: "/1/indexes/" + encodeURIComponent(d.indexName) + "/browse" + e,
                callback: b
            })
        },
        ttAdapter: function(a) {
            var b = this;
            return function(c, d) {
                b.search(c, function(a, b) {
                    a && d(b.hits)
                }, a)
            }
        },
        waitTask: function(a, b) {
            var c = this;
            this.as._jsonRequest({
                method: "GET",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/task/" + a,
                callback: function(d, e) {
                    d ? "published" === e.status ? b(!0, e) : setTimeout(function() {
                        c.waitTask(a, b)
                    }, 100) : b(!1, e)
                }
            })
        },
        clearIndex: function(a) {
            var b = this;
            this.as._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(b.indexName) + "/clear",
                callback: a
            })
        },
        getSettings: function(a) {
            var b = this;
            this.as._jsonRequest({
                method: "GET",
                url: "/1/indexes/" + encodeURIComponent(b.indexName) + "/settings",
                callback: a
            })
        },
        setSettings: function(a, b) {
            var c = this;
            this.as._jsonRequest({
                method: "PUT",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/settings",
                body: a,
                callback: b
            })
        },
        listUserKeys: function(a) {
            var b = this;
            this.as._jsonRequest({
                method: "GET",
                url: "/1/indexes/" + encodeURIComponent(b.indexName) + "/keys",
                callback: a
            })
        },
        getUserKeyACL: function(a, b) {
            var c = this;
            this.as._jsonRequest({
                method: "GET",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/keys/" + a,
                callback: b
            })
        },
        deleteUserKey: function(a, b) {
            var c = this;
            this.as._jsonRequest({
                method: "DELETE",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/keys/" + a,
                callback: b
            })
        },
        addUserKey: function(a, b) {
            var c = this,
                d = {};
            d.acl = a, this.as._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(c.indexName) + "/keys",
                body: d,
                callback: b
            })
        },
        addUserKeyWithValidity: function(a, b, c, d, e) {
            var f = this,
                g = {};
            g.acl = a, g.validity = b, g.maxQueriesPerIPPerHour = c, g.maxHitsPerQuery = d, this.as._jsonRequest({
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(f.indexName) + "/keys",
                body: g,
                callback: e
            })
        },
        _search: function(a, b) {
            var c = {
                params: a,
                apiKey: this.as.apiKey,
                appID: this.as.applicationID
            };
            if (this.as.tagFilters && (c["X-Algolia-TagFilters"] = this.as.tagFilters), this.as.userToken && (c["X-Algolia-UserToken"] = this.as.userToken), null === this.as.jsonp) {
                var d = this;
                this.as._jsonRequest({
                    cache: this.cache,
                    method: "POST",
                    url: "/1/indexes/" + encodeURIComponent(this.indexName) + "/query",
                    body: c,
                    callback: function(c, e) {
                        c ? (d.as.jsonp = !1, b && b(c, e)) : (d.as.jsonp = !0, d._search(a, b))
                    }
                })
            } else this.as._jsonRequest(this.as.jsonp ? {
                cache: this.cache,
                method: "GET",
                url: "/1/indexes/" + encodeURIComponent(this.indexName),
                body: c,
                callback: b
            } : {
                cache: this.cache,
                method: "POST",
                url: "/1/indexes/" + encodeURIComponent(this.indexName) + "/query",
                body: c,
                callback: b
            })
        },
        as: null,
        indexName: null,
        cache: {},
        typeAheadArgs: null,
        typeAheadValueOption: null,
        emptyConstructor: function() {}
    },
    function() {
        var a = function(a) {
            a = a || {};
            for (var b = 1; b < arguments.length; b++)
                if (arguments[b])
                    for (var c in arguments[b]) arguments[b].hasOwnProperty(c) && (a[c] = arguments[b][c]);
            return a
        };
        window.AlgoliaSearchHelper = function(b, c, d) {
            var e = {
                facets: [],
                disjunctiveFacets: [],
                hitsPerPage: 20
            };
            this.init(b, c, a({}, e, d))
        }, AlgoliaSearchHelper.prototype = {
            init: function(a, b, c) {
                this.client = a, this.index = b, this.options = c, this.page = 0, this.refinements = {}, this.disjunctiveRefinements = {}, this.extraQueries = []
            },
            search: function(a, b, c) {
                this.q = a, this.searchCallback = b, this.searchParams = c || {}, this.page = this.page || 0, this.refinements = this.refinements || {}, this.disjunctiveRefinements = this.disjunctiveRefinements || {}, this._search()
            },
            clearRefinements: function() {
                this.disjunctiveRefinements = {}, this.refinements = {}
            },
            addDisjunctiveRefine: function(a, b) {
                this.disjunctiveRefinements = this.disjunctiveRefinements || {}, this.disjunctiveRefinements[a] = this.disjunctiveRefinements[a] || {}, this.disjunctiveRefinements[a][b] = !0
            },
            removeDisjunctiveRefine: function(a, b) {
                this.disjunctiveRefinements = this.disjunctiveRefinements || {}, this.disjunctiveRefinements[a] = this.disjunctiveRefinements[a] || {};
                try {
                    delete this.disjunctiveRefinements[a][b]
                } catch (c) {
                    this.disjunctiveRefinements[a][b] = void 0
                }
            },
            addRefine: function(a, b) {
                var c = a + ":" + b;
                this.refinements = this.refinements || {}, this.refinements[c] = !0
            },
            removeRefine: function(a, b) {
                var c = a + ":" + b;
                this.refinements = this.refinements || {}, this.refinements[c] = !1
            },
            toggleRefine: function(a, b) {
                for (var c = 0; c < this.options.facets.length; ++c)
                    if (this.options.facets[c] == a) {
                        var d = a + ":" + b;
                        return this.refinements[d] = !this.refinements[d], this.page = 0, this._search(), !0
                    } this.disjunctiveRefinements[a] = this.disjunctiveRefinements[a] || {};
                for (var e = 0; e < this.options.disjunctiveFacets.length; ++e)
                    if (this.options.disjunctiveFacets[e] == a) return this.disjunctiveRefinements[a][b] = !this.disjunctiveRefinements[a][b], this.page = 0, this._search(), !0;
                return !1
            },
            isRefined: function(a, b) {
                var c = a + ":" + b;
                return this.refinements[c] ? !0 : this.disjunctiveRefinements[a] && this.disjunctiveRefinements[a][b] ? !0 : !1
            },
            nextPage: function() {
                this._gotoPage(this.page + 1)
            },
            previousPage: function() {
                this.page > 0 && this._gotoPage(this.page - 1)
            },
            gotoPage: function(a) {
                this._gotoPage(a)
            },
            setPage: function(a) {
                this.page = a
            },
            setIndex: function(a) {
                this.index = a
            },
            getIndex: function() {
                return this.index
            },
            clearExtraQueries: function() {
                this.extraQueries = []
            },
            addExtraQuery: function(a, b, c) {
                this.extraQueries.push({
                    index: a,
                    query: b,
                    params: c || {}
                })
            },
            _gotoPage: function(a) {
                this.page = a, this._search()
            },
            _search: function() {
                this.client.startQueriesBatch(), this.client.addQueryInBatch(this.index, this.q, this._getHitsSearchParams());
                for (var a = 0; a < this.options.disjunctiveFacets.length; ++a) this.client.addQueryInBatch(this.index, this.q, this._getDisjunctiveFacetSearchParams(this.options.disjunctiveFacets[a]));
                for (var a = 0; a < this.extraQueries.length; ++a) this.client.addQueryInBatch(this.extraQueries[a].index, this.extraQueries[a].query, this.extraQueries[a].params);
                var b = this;
                this.client.sendQueriesBatch(function(a, c) {
                    if (!a) return void b.searchCallback(!1, c);
                    var d = c.results[0];
                    d.disjunctiveFacets = {}, d.facetStats = {};
                    for (var e = 0; e < b.options.disjunctiveFacets.length; ++e) {
                        for (var f in c.results[e + 1].facets)
                            if (d.disjunctiveFacets[f] = c.results[e + 1].facets[f], b.disjunctiveRefinements[f])
                                for (var g in b.disjunctiveRefinements[f]) !d.disjunctiveFacets[f][g] && b.disjunctiveRefinements[f][g] && (d.disjunctiveFacets[f][g] = 0);
                        for (var h in c.results[e + 1].facets_stats) d.facetStats[h] = c.results[e + 1].facets_stats[h]
                    }
                    if (0 === b.extraQueries.length) b.searchCallback(!0, d);
                    else {
                        for (var i = {
                                results: [d]
                            }, e = 0; e < b.extraQueries.length; ++e) i.results.push(c.results[1 + b.options.disjunctiveFacets.length + e]);
                        b.searchCallback(!0, i)
                    }
                })
            },
            _getHitsSearchParams: function() {
                return a({}, {
                    hitsPerPage: this.options.hitsPerPage,
                    page: this.page,
                    facets: this.options.facets,
                    facetFilters: this._getFacetFilters()
                }, this.searchParams)
            },
            _getDisjunctiveFacetSearchParams: function(b) {
                return a({}, this.searchParams, {
                    hitsPerPage: 1,
                    page: 0,
                    attributesToRetrieve: [],
                    attributesToHighlight: [],
                    attributesToSnippet: [],
                    facets: b,
                    facetFilters: this._getFacetFilters(b)
                })
            },
            _getFacetFilters: function(a) {
                var b = [];
                for (var c in this.refinements) this.refinements[c] && b.push(c);
                for (var d in this.disjunctiveRefinements)
                    if (d != a) {
                        var e = [];
                        for (var f in this.disjunctiveRefinements[d]) this.disjunctiveRefinements[d][f] && e.push(d + ":" + f);
                        e.length > 0 && b.push(e)
                    } return b
            }
        }
    }(),
    function() {
        window.AlgoliaPlaces = function(a, b) {
            this.init(a, b)
        }, AlgoliaPlaces.prototype = {
            init: function(a, b) {
                this.client = new AlgoliaSearch(a, b, "http", !0, ["places-1.algolia.io", "places-2.algolia.io", "places-3.algolia.io"]), this.cache = {}
            },
            search: function(a, b, c) {
                var d = "query=" + encodeURIComponent(a);
                this.client._isUndefined(c) || null == c || (d = this.client._getSearchParams(c, d));
                var e = {
                    params: d,
                    apiKey: this.client.apiKey,
                    appID: this.client.applicationID
                };
                this.client._jsonRequest({
                    cache: this.cache,
                    method: "POST",
                    url: "/1/places/query",
                    body: e,
                    callback: b,
                    removeCustomHTTPHeaders: !0
                })
            }
        }
    }(), "object" != typeof JSON && (JSON = {}),
    function() {
        "use strict";

        function f(a) {
            return 10 > a ? "0" + a : a
        }

        function quote(a) {
            return escapable.lastIndex = 0, escapable.test(a) ? '"' + a.replace(escapable, function(a) {
                var b = meta[a];
                return "string" == typeof b ? b : "\\u" + ("0000" + a.charCodeAt(0).toString(16)).slice(-4)
            }) + '"' : '"' + a + '"'
        }

        function str(a, b) {
            var c, d, e, f, g, h = gap,
                i = b[a];
            switch (i && "object" == typeof i && "function" == typeof i.toJSON && (i = i.toJSON(a)), "function" == typeof rep && (i = rep.call(b, a, i)), typeof i) {
                case "string":
                    return quote(i);
                case "number":
                    return isFinite(i) ? String(i) : "null";
                case "boolean":
                case "null":
                    return String(i);
                case "object":
                    if (!i) return "null";
                    if (gap += indent, g = [], "[object Array]" === Object.prototype.toString.apply(i)) {
                        for (f = i.length, c = 0; f > c; c += 1) g[c] = str(c, i) || "null";
                        return e = 0 === g.length ? "[]" : gap ? "[\n" + gap + g.join(",\n" + gap) + "\n" + h + "]" : "[" + g.join(",") + "]", gap = h, e
                    }
                    if (rep && "object" == typeof rep)
                        for (f = rep.length, c = 0; f > c; c += 1) "string" == typeof rep[c] && (d = rep[c], e = str(d, i), e && g.push(quote(d) + (gap ? ": " : ":") + e));
                    else
                        for (d in i) Object.prototype.hasOwnProperty.call(i, d) && (e = str(d, i), e && g.push(quote(d) + (gap ? ": " : ":") + e));
                    return e = 0 === g.length ? "{}" : gap ? "{\n" + gap + g.join(",\n" + gap) + "\n" + h + "}" : "{" + g.join(",") + "}", gap = h, e
            }
        }
        "function" != typeof Date.prototype.toJSON && (Date.prototype.toJSON = function() {
            return isFinite(this.valueOf()) ? this.getUTCFullYear() + "-" + f(this.getUTCMonth() + 1) + "-" + f(this.getUTCDate()) + "T" + f(this.getUTCHours()) + ":" + f(this.getUTCMinutes()) + ":" + f(this.getUTCSeconds()) + "Z" : null
        }, String.prototype.toJSON = Number.prototype.toJSON = Boolean.prototype.toJSON = function() {
            return this.valueOf()
        });
        var cx, escapable, gap, indent, meta, rep;
        "function" != typeof JSON.stringify && (escapable = /[\\\"\x00-\x1f\x7f-\x9f\u00ad\u0600-\u0604\u070f\u17b4\u17b5\u200c-\u200f\u2028-\u202f\u2060-\u206f\ufeff\ufff0-\uffff]/g, meta = {
            "\b": "\\b",
            " ": "\\t",
            "\n": "\\n",
            "\f": "\\f",
            "\r": "\\r",
            '"': '\\"',
            "\\": "\\\\"
        }, JSON.stringify = function(a, b, c) {
            var d;
            if (gap = "", indent = "", "number" == typeof c)
                for (d = 0; c > d; d += 1) indent += " ";
            else "string" == typeof c && (indent = c);
            if (rep = b, b && "function" != typeof b && ("object" != typeof b || "number" != typeof b.length)) throw new Error("JSON.stringify");
            return str("", {
                "": a
            })
        }), "function" != typeof JSON.parse && (cx = /[\u0000\u00ad\u0600-\u0604\u070f\u17b4\u17b5\u200c-\u200f\u2028-\u202f\u2060-\u206f\ufeff\ufff0-\uffff]/g, JSON.parse = function(text, reviver) {
            function walk(a, b) {
                var c, d, e = a[b];
                if (e && "object" == typeof e)
                    for (c in e) Object.prototype.hasOwnProperty.call(e, c) && (d = walk(e, c), void 0 !== d ? e[c] = d : delete e[c]);
                return reviver.call(a, b, e)
            }
            var j;
            if (text = String(text), cx.lastIndex = 0, cx.test(text) && (text = text.replace(cx, function(a) {
                    return "\\u" + ("0000" + a.charCodeAt(0).toString(16)).slice(-4)
                })), /^[\],:{}\s]*$/.test(text.replace(/\\(?:["\\\/bfnrt]|u[0-9a-fA-F]{4})/g, "@").replace(/"[^"\\\n\r]*"|true|false|null|-?\d+(?:\.\d*)?(?:[eE][+\-]?\d+)?/g, "]").replace(/(?:^|:|,)(?:\s*\[)+/g, ""))) return j = eval("(" + text + ")"), "function" == typeof reviver ? walk({
                "": j
            }, "") : j;
            throw new SyntaxError("JSON.parse")
        })
    }();;
(function(r, G, f, v) {
    var J = f("html"),
        n = f(r),
        p = f(G),
        b = f.fancybox = function() {
            b.open.apply(this, arguments)
        },
        I = navigator.userAgent.match(/msie/i),
        B = null,
        s = G.createTouch !== v,
        t = function(a) {
            return a && a.hasOwnProperty && a instanceof f
        },
        q = function(a) {
            return a && "string" === f.type(a)
        },
        E = function(a) {
            return q(a) && 0 < a.indexOf("%")
        },
        l = function(a, d) {
            var e = parseInt(a, 10) || 0;
            d && E(a) && (e *= b.getViewport()[d] / 100);
            return Math.ceil(e)
        },
        w = function(a, b) {
            return l(a, b) + "px"
        };
    f.extend(b, {
        version: "2.1.5",
        defaults: {
            padding: 15,
            margin: 20,
            width: 800,
            height: 600,
            minWidth: 100,
            minHeight: 100,
            maxWidth: 9999,
            maxHeight: 9999,
            pixelRatio: 1,
            autoSize: !0,
            autoHeight: !1,
            autoWidth: !1,
            autoResize: !0,
            autoCenter: !s,
            fitToView: !0,
            aspectRatio: !1,
            topRatio: 0.5,
            leftRatio: 0.5,
            scrolling: "auto",
            wrapCSS: "",
            arrows: !0,
            closeBtn: !0,
            closeClick: !1,
            nextClick: !1,
            mouseWheel: !0,
            autoPlay: !1,
            playSpeed: 3E3,
            preload: 3,
            modal: !1,
            loop: !0,
            ajax: {
                dataType: "html",
                headers: {
                    "X-fancyBox": !0
                }
            },
            iframe: {
                scrolling: "auto",
                preload: !0
            },
            swf: {
                wmode: "transparent",
                allowfullscreen: "true",
                allowscriptaccess: "always"
            },
            keys: {
                next: {
                    13: "left",
                    34: "up",
                    39: "left",
                    40: "up"
                },
                prev: {
                    8: "right",
                    33: "down",
                    37: "right",
                    38: "down"
                },
                close: [27],
                play: [32],
                toggle: [70]
            },
            direction: {
                next: "left",
                prev: "right"
            },
            scrollOutside: !0,
            index: 0,
            type: null,
            href: null,
            content: null,
            title: null,
            tpl: {
                wrap: '<div class="fancybox-wrap" tabIndex="-1"><div class="fancybox-skin"><div class="fancybox-outer"><div class="fancybox-inner"></div></div></div></div>',
                image: '<img class="fancybox-image" src="{href}" alt="" />',
                iframe: '<iframe id="fancybox-frame{rnd}" name="fancybox-frame{rnd}" class="fancybox-iframe" frameborder="0" vspace="0" hspace="0" webkitAllowFullScreen mozallowfullscreen allowFullScreen' +
                    (I ? ' allowtransparency="true"' : "") + "></iframe>",
                error: '<p class="fancybox-error">The requested content cannot be loaded.<br/>Please try again later.</p>',
                closeBtn: '<a title="Close" class="fancybox-item fancybox-close" href="javascript:;"></a>',
                next: '<a title="Next" class="fancybox-nav fancybox-next" href="javascript:;"><span></span></a>',
                prev: '<a title="Previous" class="fancybox-nav fancybox-prev" href="javascript:;"><span></span></a>'
            },
            openEffect: "fade",
            openSpeed: 250,
            openEasing: "swing",
            openOpacity: !0,
            openMethod: "zoomIn",
            closeEffect: "fade",
            closeSpeed: 250,
            closeEasing: "swing",
            closeOpacity: !0,
            closeMethod: "zoomOut",
            nextEffect: "elastic",
            nextSpeed: 250,
            nextEasing: "swing",
            nextMethod: "changeIn",
            prevEffect: "elastic",
            prevSpeed: 250,
            prevEasing: "swing",
            prevMethod: "changeOut",
            helpers: {
                overlay: !0,
                title: !0
            },
            onCancel: f.noop,
            beforeLoad: f.noop,
            afterLoad: f.noop,
            beforeShow: f.noop,
            afterShow: f.noop,
            beforeChange: f.noop,
            beforeClose: f.noop,
            afterClose: f.noop
        },
        group: {},
        opts: {},
        previous: null,
        coming: null,
        current: null,
        isActive: !1,
        isOpen: !1,
        isOpened: !1,
        wrap: null,
        skin: null,
        outer: null,
        inner: null,
        player: {
            timer: null,
            isActive: !1
        },
        ajaxLoad: null,
        imgPreload: null,
        transitions: {},
        helpers: {},
        open: function(a, d) {
            if (a && (f.isPlainObject(d) || (d = {}), !1 !== b.close(!0))) return f.isArray(a) || (a = t(a) ? f(a).get() : [a]), f.each(a, function(e, c) {
                var k = {},
                    g, h, j, m, l;
                "object" === f.type(c) && (c.nodeType && (c = f(c)), t(c) ? (k = {
                    href: c.data("fancybox-href") || c.attr("href"),
                    title: c.data("fancybox-title") || c.attr("title"),
                    isDom: !0,
                    element: c
                }, f.metadata && f.extend(!0, k, c.metadata())) : k = c);
                g = d.href || k.href || (q(c) ? c : null);
                h = d.title !== v ? d.title : k.title || "";
                m = (j = d.content || k.content) ? "html" : d.type || k.type;
                !m && k.isDom && (m = c.data("fancybox-type"), m || (m = (m = c.prop("class").match(/fancybox\.(\w+)/)) ? m[1] : null));
                q(g) && (m || (b.isImage(g) ? m = "image" : b.isSWF(g) ? m = "swf" : "#" === g.charAt(0) ? m = "inline" : q(c) && (m = "html", j = c)), "ajax" === m && (l = g.split(/\s+/, 2), g = l.shift(), l = l.shift()));
                j || ("inline" === m ? g ? j = f(q(g) ? g.replace(/.*(?=#[^\s]+$)/, "") : g) : k.isDom && (j = c) : "html" === m ? j = g : !m && (!g && k.isDom) && (m = "inline", j = c));
                f.extend(k, {
                    href: g,
                    type: m,
                    content: j,
                    title: h,
                    selector: l
                });
                a[e] = k
            }), b.opts = f.extend(!0, {}, b.defaults, d), d.keys !== v && (b.opts.keys = d.keys ? f.extend({}, b.defaults.keys, d.keys) : !1), b.group = a, b._start(b.opts.index)
        },
        cancel: function() {
            var a = b.coming;
            a && !1 !== b.trigger("onCancel") && (b.hideLoading(), b.ajaxLoad && b.ajaxLoad.abort(), b.ajaxLoad = null, b.imgPreload && (b.imgPreload.onload = b.imgPreload.onerror = null), a.wrap && a.wrap.stop(!0, !0).trigger("onReset").remove(), b.coming = null, b.current || b._afterZoomOut(a))
        },
        close: function(a) {
            b.cancel();
            !1 !== b.trigger("beforeClose") && (b.unbindEvents(), b.isActive && (!b.isOpen || !0 === a ? (f(".fancybox-wrap").stop(!0).trigger("onReset").remove(), b._afterZoomOut()) : (b.isOpen = b.isOpened = !1, b.isClosing = !0, f(".fancybox-item, .fancybox-nav").remove(), b.wrap.stop(!0, !0).removeClass("fancybox-opened"), b.transitions[b.current.closeMethod]())))
        },
        play: function(a) {
            var d = function() {
                    clearTimeout(b.player.timer)
                },
                e = function() {
                    d();
                    b.current && b.player.isActive && (b.player.timer = setTimeout(b.next, b.current.playSpeed))
                },
                c = function() {
                    d();
                    p.unbind(".player");
                    b.player.isActive = !1;
                    b.trigger("onPlayEnd")
                };
            if (!0 === a || !b.player.isActive && !1 !== a) {
                if (b.current && (b.current.loop || b.current.index < b.group.length - 1)) b.player.isActive = !0, p.bind({
                    "onCancel.player beforeClose.player": c,
                    "onUpdate.player": e,
                    "beforeLoad.player": d
                }), e(), b.trigger("onPlayStart")
            } else c()
        },
        next: function(a) {
            var d = b.current;
            d && (q(a) || (a = d.direction.next), b.jumpto(d.index + 1, a, "next"))
        },
        prev: function(a) {
            var d = b.current;
            d && (q(a) || (a = d.direction.prev), b.jumpto(d.index - 1, a, "prev"))
        },
        jumpto: function(a, d, e) {
            var c = b.current;
            c && (a = l(a), b.direction = d || c.direction[a >= c.index ? "next" : "prev"], b.router = e || "jumpto", c.loop && (0 > a && (a = c.group.length + a % c.group.length), a %= c.group.length), c.group[a] !== v && (b.cancel(), b._start(a)))
        },
        reposition: function(a, d) {
            var e = b.current,
                c = e ? e.wrap : null,
                k;
            c && (k = b._getPosition(d), a && "scroll" === a.type ? (delete k.position, c.stop(!0, !0).animate(k, 200)) : (c.css(k), e.pos = f.extend({}, e.dim, k)))
        },
        update: function(a) {
            var d = a && a.type,
                e = !d || "orientationchange" === d;
            e && (clearTimeout(B), B = null);
            b.isOpen && !B && (B = setTimeout(function() {
                var c = b.current;
                c && !b.isClosing && (b.wrap.removeClass("fancybox-tmp"), (e || "load" === d || "resize" === d && c.autoResize) && b._setDimension(), "scroll" === d && c.canShrink || b.reposition(a), b.trigger("onUpdate"), B = null)
            }, e && !s ? 0 : 300))
        },
        toggle: function(a) {
            b.isOpen && (b.current.fitToView = "boolean" === f.type(a) ? a : !b.current.fitToView, s && (b.wrap.removeAttr("style").addClass("fancybox-tmp"), b.trigger("onUpdate")), b.update())
        },
        hideLoading: function() {
            p.unbind(".loading");
            f("#fancybox-loading").remove()
        },
        showLoading: function() {
            var a, d;
            b.hideLoading();
            a = f('<div id="fancybox-loading"><div></div></div>').click(b.cancel).appendTo("body");
            p.bind("keydown.loading", function(a) {
                if (27 === (a.which || a.keyCode)) a.preventDefault(), b.cancel()
            });
            b.defaults.fixed || (d = b.getViewport(), a.css({
                position: "absolute",
                top: 0.5 * d.h + d.y,
                left: 0.5 * d.w + d.x
            }))
        },
        getViewport: function() {
            var a = b.current && b.current.locked || !1,
                d = {
                    x: n.scrollLeft(),
                    y: n.scrollTop()
                };
            a ? (d.w = a[0].clientWidth, d.h = a[0].clientHeight) : (d.w = s && r.innerWidth ? r.innerWidth : n.width(), d.h = s && r.innerHeight ? r.innerHeight : n.height());
            return d
        },
        unbindEvents: function() {
            b.wrap && t(b.wrap) && b.wrap.unbind(".fb");
            p.unbind(".fb");
            n.unbind(".fb")
        },
        bindEvents: function() {
            var a = b.current,
                d;
            a && (n.bind("orientationchange.fb" + (s ? "" : " resize.fb") + (a.autoCenter && !a.locked ? " scroll.fb" : ""), b.update), (d = a.keys) && p.bind("keydown.fb", function(e) {
                var c = e.which || e.keyCode,
                    k = e.target || e.srcElement;
                if (27 === c && b.coming) return !1;
                !e.ctrlKey && (!e.altKey && !e.shiftKey && !e.metaKey && (!k || !k.type && !f(k).is("[contenteditable]"))) && f.each(d, function(d, k) {
                    if (1 < a.group.length && k[c] !== v) return b[d](k[c]), e.preventDefault(), !1;
                    if (-1 < f.inArray(c, k)) return b[d](), e.preventDefault(), !1
                })
            }), f.fn.mousewheel && a.mouseWheel && b.wrap.bind("mousewheel.fb", function(d, c, k, g) {
                for (var h = f(d.target || null), j = !1; h.length && !j && !h.is(".fancybox-skin") && !h.is(".fancybox-wrap");) j = h[0] && !(h[0].style.overflow && "hidden" === h[0].style.overflow) && (h[0].clientWidth && h[0].scrollWidth > h[0].clientWidth || h[0].clientHeight && h[0].scrollHeight > h[0].clientHeight), h = f(h).parent();
                if (0 !== c && !j && 1 < b.group.length && !a.canShrink) {
                    if (0 < g || 0 < k) b.prev(0 < g ? "down" : "left");
                    else if (0 > g || 0 > k) b.next(0 > g ? "up" : "right");
                    d.preventDefault()
                }
            }))
        },
        trigger: function(a, d) {
            var e, c = d || b.coming || b.current;
            if (c) {
                f.isFunction(c[a]) && (e = c[a].apply(c, Array.prototype.slice.call(arguments, 1)));
                if (!1 === e) return !1;
                c.helpers && f.each(c.helpers, function(d, e) {
                    if (e && b.helpers[d] && f.isFunction(b.helpers[d][a])) b.helpers[d][a](f.extend(!0, {}, b.helpers[d].defaults, e), c)
                });
                p.trigger(a)
            }
        },
        isImage: function(a) {
            return q(a) && a.match(/(^data:image\/.*,)|(\.(jp(e|g|eg)|gif|png|bmp|webp|svg)((\?|#).*)?$)/i)
        },
        isSWF: function(a) {
            return q(a) && a.match(/\.(swf)((\?|#).*)?$/i)
        },
        _start: function(a) {
            var d = {},
                e, c;
            a = l(a);
            e = b.group[a] || null;
            if (!e) return !1;
            d = f.extend(!0, {}, b.opts, e);
            e = d.margin;
            c = d.padding;
            "number" === f.type(e) && (d.margin = [e, e, e, e]);
            "number" === f.type(c) && (d.padding = [c, c, c, c]);
            d.modal && f.extend(!0, d, {
                closeBtn: !1,
                closeClick: !1,
                nextClick: !1,
                arrows: !1,
                mouseWheel: !1,
                keys: null,
                helpers: {
                    overlay: {
                        closeClick: !1
                    }
                }
            });
            d.autoSize && (d.autoWidth = d.autoHeight = !0);
            "auto" === d.width && (d.autoWidth = !0);
            "auto" === d.height && (d.autoHeight = !0);
            d.group = b.group;
            d.index = a;
            b.coming = d;
            if (!1 === b.trigger("beforeLoad")) b.coming = null;
            else {
                c = d.type;
                e = d.href;
                if (!c) return b.coming = null, b.current && b.router && "jumpto" !== b.router ? (b.current.index = a, b[b.router](b.direction)) : !1;
                b.isActive = !0;
                if ("image" === c || "swf" === c) d.autoHeight = d.autoWidth = !1, d.scrolling = "visible";
                "image" === c && (d.aspectRatio = !0);
                "iframe" === c && s && (d.scrolling = "scroll");
                d.wrap = f(d.tpl.wrap).addClass("fancybox-" + (s ? "mobile" : "desktop") + " fancybox-type-" + c + " fancybox-tmp " + d.wrapCSS).appendTo(d.parent || "body");
                f.extend(d, {
                    skin: f(".fancybox-skin", d.wrap),
                    outer: f(".fancybox-outer", d.wrap),
                    inner: f(".fancybox-inner", d.wrap)
                });
                f.each(["Top", "Right", "Bottom", "Left"], function(a, b) {
                    d.skin.css("padding" + b, w(d.padding[a]))
                });
                b.trigger("onReady");
                if ("inline" === c || "html" === c) {
                    if (!d.content || !d.content.length) return b._error("content")
                } else if (!e) return b._error("href");
                "image" === c ? b._loadImage() : "ajax" === c ? b._loadAjax() : "iframe" === c ? b._loadIframe() : b._afterLoad()
            }
        },
        _error: function(a) {
            f.extend(b.coming, {
                type: "html",
                autoWidth: !0,
                autoHeight: !0,
                minWidth: 0,
                minHeight: 0,
                scrolling: "no",
                hasError: a,
                content: b.coming.tpl.error
            });
            b._afterLoad()
        },
        _loadImage: function() {
            var a = b.imgPreload = new Image;
            a.onload = function() {
                this.onload = this.onerror = null;
                b.coming.width = this.width / b.opts.pixelRatio;
                b.coming.height = this.height / b.opts.pixelRatio;
                b._afterLoad()
            };
            a.onerror = function() {
                this.onload = this.onerror = null;
                b._error("image")
            };
            a.src = b.coming.href;
            !0 !== a.complete && b.showLoading()
        },
        _loadAjax: function() {
            var a = b.coming;
            b.showLoading();
            b.ajaxLoad = f.ajax(f.extend({}, a.ajax, {
                url: a.href,
                error: function(a, e) {
                    b.coming && "abort" !== e ? b._error("ajax", a) : b.hideLoading()
                },
                success: function(d, e) {
                    "success" === e && (a.content = d, b._afterLoad())
                }
            }))
        },
        _loadIframe: function() {
            var a = b.coming,
                d = f(a.tpl.iframe.replace(/\{rnd\}/g, (new Date).getTime())).attr("scrolling", s ? "auto" : a.iframe.scrolling).attr("src", a.href);
            f(a.wrap).bind("onReset", function() {
                try {
                    f(this).find("iframe").hide().attr("src", "//about:blank").end().empty()
                } catch (a) {}
            });
            a.iframe.preload && (b.showLoading(), d.one("load", function() {
                f(this).data("ready", 1);
                s || f(this).bind("load.fb", b.update);
                f(this).parents(".fancybox-wrap").width("100%").removeClass("fancybox-tmp").show();
                b._afterLoad()
            }));
            a.content = d.appendTo(a.inner);
            a.iframe.preload || b._afterLoad()
        },
        _preloadImages: function() {
            var a = b.group,
                d = b.current,
                e = a.length,
                c = d.preload ? Math.min(d.preload, e - 1) : 0,
                f, g;
            for (g = 1; g <= c; g += 1) f = a[(d.index + g) % e], "image" === f.type && f.href && ((new Image).src = f.href)
        },
        _afterLoad: function() {
            var a = b.coming,
                d = b.current,
                e, c, k, g, h;
            b.hideLoading();
            if (a && !1 !== b.isActive)
                if (!1 === b.trigger("afterLoad", a, d)) a.wrap.stop(!0).trigger("onReset").remove(), b.coming = null;
                else {
                    d && (b.trigger("beforeChange", d), d.wrap.stop(!0).removeClass("fancybox-opened").find(".fancybox-item, .fancybox-nav").remove());
                    b.unbindEvents();
                    e = a.content;
                    c = a.type;
                    k = a.scrolling;
                    f.extend(b, {
                        wrap: a.wrap,
                        skin: a.skin,
                        outer: a.outer,
                        inner: a.inner,
                        current: a,
                        previous: d
                    });
                    g = a.href;
                    switch (c) {
                        case "inline":
                        case "ajax":
                        case "html":
                            a.selector ? e = f("<div>").html(e).find(a.selector) : t(e) && (e.data("fancybox-placeholder") || e.data("fancybox-placeholder", f('<div class="fancybox-placeholder"></div>').insertAfter(e).hide()), e = e.show().detach(), a.wrap.bind("onReset", function() {
                                f(this).find(e).length && e.hide().replaceAll(e.data("fancybox-placeholder")).data("fancybox-placeholder", !1)
                            }));
                            break;
                        case "image":
                            e = a.tpl.image.replace("{href}", g);
                            break;
                        case "swf":
                            e = '<object id="fancybox-swf" classid="clsid:D27CDB6E-AE6D-11cf-96B8-444553540000" width="100%" height="100%"><param name="movie" value="' + g + '"></param>', h = "", f.each(a.swf, function(a, b) {
                                e += '<param name="' + a + '" value="' + b + '"></param>';
                                h += " " + a + '="' + b + '"'
                            }), e += '<embed src="' + g + '" type="application/x-shockwave-flash" width="100%" height="100%"' + h + "></embed></object>"
                    }(!t(e) || !e.parent().is(a.inner)) && a.inner.append(e);
                    b.trigger("beforeShow");
                    a.inner.css("overflow", "yes" === k ? "scroll" : "no" === k ? "hidden" : k);
                    b._setDimension();
                    b.reposition();
                    b.isOpen = !1;
                    b.coming = null;
                    b.bindEvents();
                    if (b.isOpened) {
                        if (d.prevMethod) b.transitions[d.prevMethod]()
                    } else f(".fancybox-wrap").not(a.wrap).stop(!0).trigger("onReset").remove();
                    b.transitions[b.isOpened ? a.nextMethod : a.openMethod]();
                    b._preloadImages()
                }
        },
        _setDimension: function() {
            var a = b.getViewport(),
                d = 0,
                e = !1,
                c = !1,
                e = b.wrap,
                k = b.skin,
                g = b.inner,
                h = b.current,
                c = h.width,
                j = h.height,
                m = h.minWidth,
                u = h.minHeight,
                n = h.maxWidth,
                p = h.maxHeight,
                s = h.scrolling,
                q = h.scrollOutside ? h.scrollbarWidth : 0,
                x = h.margin,
                y = l(x[1] + x[3]),
                r = l(x[0] + x[2]),
                v, z, t, C, A, F, B, D, H;
            e.add(k).add(g).width("auto").height("auto").removeClass("fancybox-tmp");
            x = l(k.outerWidth(!0) - k.width());
            v = l(k.outerHeight(!0) - k.height());
            z = y + x;
            t = r + v;
            C = E(c) ? (a.w - z) * l(c) / 100 : c;
            A = E(j) ? (a.h - t) * l(j) / 100 : j;
            if ("iframe" === h.type) {
                if (H = h.content, h.autoHeight && 1 === H.data("ready")) try {
                    H[0].contentWindow.document.location && (g.width(C).height(9999), F = H.contents().find("body"), q && F.css("overflow-x", "hidden"), A = F.outerHeight(!0))
                } catch (G) {}
            } else if (h.autoWidth || h.autoHeight) g.addClass("fancybox-tmp"), h.autoWidth || g.width(C), h.autoHeight || g.height(A), h.autoWidth && (C = g.width()), h.autoHeight && (A = g.height()), g.removeClass("fancybox-tmp");
            c = l(C);
            j = l(A);
            D = C / A;
            m = l(E(m) ? l(m, "w") - z : m);
            n = l(E(n) ? l(n, "w") - z : n);
            u = l(E(u) ? l(u, "h") - t : u);
            p = l(E(p) ? l(p, "h") - t : p);
            F = n;
            B = p;
            h.fitToView && (n = Math.min(a.w - z, n), p = Math.min(a.h - t, p));
            z = a.w - y;
            r = a.h - r;
            h.aspectRatio ? (c > n && (c = n, j = l(c / D)), j > p && (j = p, c = l(j * D)), c < m && (c = m, j = l(c / D)), j < u && (j = u, c = l(j * D))) : (c = Math.max(m, Math.min(c, n)), h.autoHeight && "iframe" !== h.type && (g.width(c), j = g.height()), j = Math.max(u, Math.min(j, p)));
            if (h.fitToView)
                if (g.width(c).height(j), e.width(c + x), a = e.width(), y = e.height(), h.aspectRatio)
                    for (;
                        (a > z || y > r) && (c > m && j > u) && !(19 < d++);) j = Math.max(u, Math.min(p, j - 10)), c = l(j * D), c < m && (c = m, j = l(c / D)), c > n && (c = n, j = l(c / D)), g.width(c).height(j), e.width(c + x), a = e.width(), y = e.height();
                else c = Math.max(m, Math.min(c, c - (a - z))), j = Math.max(u, Math.min(j, j - (y - r)));
            q && ("auto" === s && j < A && c + x + q < z) && (c += q);
            g.width(c).height(j);
            e.width(c + x);
            a = e.width();
            y = e.height();
            e = (a > z || y > r) && c > m && j > u;
            c = h.aspectRatio ? c < F && j < B && c < C && j < A : (c < F || j < B) && (c < C || j < A);
            f.extend(h, {
                dim: {
                    width: w(a),
                    height: w(y)
                },
                origWidth: C,
                origHeight: A,
                canShrink: e,
                canExpand: c,
                wPadding: x,
                hPadding: v,
                wrapSpace: y - k.outerHeight(!0),
                skinSpace: k.height() - j
            });
            !H && (h.autoHeight && j > u && j < p && !c) && g.height("auto")
        },
        _getPosition: function(a) {
            var d = b.current,
                e = b.getViewport(),
                c = d.margin,
                f = b.wrap.width() + c[1] + c[3],
                g = b.wrap.height() + c[0] + c[2],
                c = {
                    position: "absolute",
                    top: c[0],
                    left: c[3]
                };
            d.autoCenter && d.fixed && !a && g <= e.h && f <= e.w ? c.position = "fixed" : d.locked || (c.top += e.y, c.left += e.x);
            c.top = w(Math.max(c.top, c.top + (e.h - g) * d.topRatio));
            c.left = w(Math.max(c.left, c.left + (e.w - f) * d.leftRatio));
            return c
        },
        _afterZoomIn: function() {
            var a = b.current;
            a && (b.isOpen = b.isOpened = !0, b.wrap.css("overflow", "visible").addClass("fancybox-opened"), b.update(), (a.closeClick || a.nextClick && 1 < b.group.length) && b.inner.css("cursor", "pointer").bind("click.fb", function(d) {
                !f(d.target).is("a") && !f(d.target).parent().is("a") && (d.preventDefault(), b[a.closeClick ? "close" : "next"]())
            }), a.closeBtn && f(a.tpl.closeBtn).appendTo(b.skin).bind("click.fb", function(a) {
                a.preventDefault();
                b.close()
            }), a.arrows && 1 < b.group.length && ((a.loop || 0 < a.index) && f(a.tpl.prev).appendTo(b.outer).bind("click.fb", b.prev), (a.loop || a.index < b.group.length - 1) && f(a.tpl.next).appendTo(b.outer).bind("click.fb", b.next)), b.trigger("afterShow"), !a.loop && a.index === a.group.length - 1 ? b.play(!1) : b.opts.autoPlay && !b.player.isActive && (b.opts.autoPlay = !1, b.play()))
        },
        _afterZoomOut: function(a) {
            a = a || b.current;
            f(".fancybox-wrap").trigger("onReset").remove();
            f.extend(b, {
                group: {},
                opts: {},
                router: !1,
                current: null,
                isActive: !1,
                isOpened: !1,
                isOpen: !1,
                isClosing: !1,
                wrap: null,
                skin: null,
                outer: null,
                inner: null
            });
            b.trigger("afterClose", a)
        }
    });
    b.transitions = {
        getOrigPosition: function() {
            var a = b.current,
                d = a.element,
                e = a.orig,
                c = {},
                f = 50,
                g = 50,
                h = a.hPadding,
                j = a.wPadding,
                m = b.getViewport();
            !e && (a.isDom && d.is(":visible")) && (e = d.find("img:first"), e.length || (e = d));
            t(e) ? (c = e.offset(), e.is("img") && (f = e.outerWidth(), g = e.outerHeight())) : (c.top = m.y + (m.h - g) * a.topRatio, c.left = m.x + (m.w - f) * a.leftRatio);
            if ("fixed" === b.wrap.css("position") || a.locked) c.top -= m.y, c.left -= m.x;
            return c = {
                top: w(c.top - h * a.topRatio),
                left: w(c.left - j * a.leftRatio),
                width: w(f + j),
                height: w(g + h)
            }
        },
        step: function(a, d) {
            var e, c, f = d.prop;
            c = b.current;
            var g = c.wrapSpace,
                h = c.skinSpace;
            if ("width" === f || "height" === f) e = d.end === d.start ? 1 : (a - d.start) / (d.end - d.start), b.isClosing && (e = 1 - e), c = "width" === f ? c.wPadding : c.hPadding, c = a - c, b.skin[f](l("width" === f ? c : c - g * e)), b.inner[f](l("width" === f ? c : c - g * e - h * e))
        },
        zoomIn: function() {
            var a = b.current,
                d = a.pos,
                e = a.openEffect,
                c = "elastic" === e,
                k = f.extend({
                    opacity: 1
                }, d);
            delete k.position;
            c ? (d = this.getOrigPosition(), a.openOpacity && (d.opacity = 0.1)) : "fade" === e && (d.opacity = 0.1);
            b.wrap.css(d).animate(k, {
                duration: "none" === e ? 0 : a.openSpeed,
                easing: a.openEasing,
                step: c ? this.step : null,
                complete: b._afterZoomIn
            })
        },
        zoomOut: function() {
            var a = b.current,
                d = a.closeEffect,
                e = "elastic" === d,
                c = {
                    opacity: 0.1
                };
            e && (c = this.getOrigPosition(), a.closeOpacity && (c.opacity = 0.1));
            b.wrap.animate(c, {
                duration: "none" === d ? 0 : a.closeSpeed,
                easing: a.closeEasing,
                step: e ? this.step : null,
                complete: b._afterZoomOut
            })
        },
        changeIn: function() {
            var a = b.current,
                d = a.nextEffect,
                e = a.pos,
                c = {
                    opacity: 1
                },
                f = b.direction,
                g;
            e.opacity = 0.1;
            "elastic" === d && (g = "down" === f || "up" === f ? "top" : "left", "down" === f || "right" === f ? (e[g] = w(l(e[g]) - 200), c[g] = "+=200px") : (e[g] = w(l(e[g]) + 200), c[g] = "-=200px"));
            "none" === d ? b._afterZoomIn() : b.wrap.css(e).animate(c, {
                duration: a.nextSpeed,
                easing: a.nextEasing,
                complete: b._afterZoomIn
            })
        },
        changeOut: function() {
            var a = b.previous,
                d = a.prevEffect,
                e = {
                    opacity: 0.1
                },
                c = b.direction;
            "elastic" === d && (e["down" === c || "up" === c ? "top" : "left"] = ("up" === c || "left" === c ? "-" : "+") + "=200px");
            a.wrap.animate(e, {
                duration: "none" === d ? 0 : a.prevSpeed,
                easing: a.prevEasing,
                complete: function() {
                    f(this).trigger("onReset").remove()
                }
            })
        }
    };
    b.helpers.overlay = {
        defaults: {
            closeClick: !0,
            speedOut: 200,
            showEarly: !0,
            css: {},
            locked: !s,
            fixed: !0
        },
        overlay: null,
        fixed: !1,
        el: f("html"),
        create: function(a) {
            a = f.extend({}, this.defaults, a);
            this.overlay && this.close();
            this.overlay = f('<div class="fancybox-overlay"></div>').appendTo(b.coming ? b.coming.parent : a.parent);
            this.fixed = !1;
            a.fixed && b.defaults.fixed && (this.overlay.addClass("fancybox-overlay-fixed"), this.fixed = !0)
        },
        open: function(a) {
            var d = this;
            a = f.extend({}, this.defaults, a);
            this.overlay ? this.overlay.unbind(".overlay").width("auto").height("auto") : this.create(a);
            this.fixed || (n.bind("resize.overlay", f.proxy(this.update, this)), this.update());
            a.closeClick && this.overlay.bind("click.overlay", function(a) {
                if (f(a.target).hasClass("fancybox-overlay")) return b.isActive ? b.close() : d.close(), !1
            });
            this.overlay.css(a.css).show()
        },
        close: function() {
            var a, b;
            n.unbind("resize.overlay");
            this.el.hasClass("fancybox-lock") && (f(".fancybox-margin").removeClass("fancybox-margin"), a = n.scrollTop(), b = n.scrollLeft(), this.el.removeClass("fancybox-lock"), n.scrollTop(a).scrollLeft(b));
            f(".fancybox-overlay").remove().hide();
            f.extend(this, {
                overlay: null,
                fixed: !1
            })
        },
        update: function() {
            var a = "100%",
                b;
            this.overlay.width(a).height("100%");
            I ? (b = Math.max(G.documentElement.offsetWidth, G.body.offsetWidth), p.width() > b && (a = p.width())) : p.width() > n.width() && (a = p.width());
            this.overlay.width(a).height(p.height())
        },
        onReady: function(a, b) {
            var e = this.overlay;
            f(".fancybox-overlay").stop(!0, !0);
            e || this.create(a);
            a.locked && (this.fixed && b.fixed) && (e || (this.margin = p.height() > n.height() ? f("html").css("margin-right").replace("px", "") : !1), b.locked = this.overlay.append(b.wrap), b.fixed = !1);
            !0 === a.showEarly && this.beforeShow.apply(this, arguments)
        },
        beforeShow: function(a, b) {
            var e, c;
            b.locked && (!1 !== this.margin && (f("*").filter(function() {
                return "fixed" === f(this).css("position") && !f(this).hasClass("fancybox-overlay") && !f(this).hasClass("fancybox-wrap")
            }).addClass("fancybox-margin"), this.el.addClass("fancybox-margin")), e = n.scrollTop(), c = n.scrollLeft(), this.el.addClass("fancybox-lock"), n.scrollTop(e).scrollLeft(c));
            this.open(a)
        },
        onUpdate: function() {
            this.fixed || this.update()
        },
        afterClose: function(a) {
            this.overlay && !b.coming && this.overlay.fadeOut(a.speedOut, f.proxy(this.close, this))
        }
    };
    b.helpers.title = {
        defaults: {
            type: "float",
            position: "bottom"
        },
        beforeShow: function(a) {
            var d = b.current,
                e = d.title,
                c = a.type;
            f.isFunction(e) && (e = e.call(d.element, d));
            if (q(e) && "" !== f.trim(e)) {
                d = f('<div class="fancybox-title fancybox-title-' + c + '-wrap">' + e + "</div>");
                switch (c) {
                    case "inside":
                        c = b.skin;
                        break;
                    case "outside":
                        c = b.wrap;
                        break;
                    case "over":
                        c = b.inner;
                        break;
                    default:
                        c = b.skin, d.appendTo("body"), I && d.width(d.width()), d.wrapInner('<span class="child"></span>'), b.current.margin[2] += Math.abs(l(d.css("margin-bottom")))
                }
                d["top" === a.position ? "prependTo" : "appendTo"](c)
            }
        }
    };
    f.fn.fancybox = function(a) {
        var d, e = f(this),
            c = this.selector || "",
            k = function(g) {
                var h = f(this).blur(),
                    j = d,
                    k, l;
                !g.ctrlKey && (!g.altKey && !g.shiftKey && !g.metaKey) && !h.is(".fancybox-wrap") && (k = a.groupAttr || "data-fancybox-group", l = h.attr(k), l || (k = "rel", l = h.get(0)[k]), l && ("" !== l && "nofollow" !== l) && (h = c.length ? f(c) : e, h = h.filter("[" + k + '="' + l + '"]'), j = h.index(this)), a.index = j, !1 !== b.open(h, a) && g.preventDefault())
            };
        a = a || {};
        d = a.index || 0;
        !c || !1 === a.live ? e.unbind("click.fb-start").bind("click.fb-start", k) : p.undelegate(c, "click.fb-start").delegate(c + ":not('.fancybox-item, .fancybox-nav')", "click.fb-start", k);
        this.filter("[data-fancybox-start=1]").trigger("click");
        return this
    };
    p.ready(function() {
        var a, d;
        f.scrollbarWidth === v && (f.scrollbarWidth = function() {
            var a = f('<div style="width:50px;height:50px;overflow:auto"><div/></div>').appendTo("body"),
                b = a.children(),
                b = b.innerWidth() - b.height(99).innerWidth();
            a.remove();
            return b
        });
        if (f.support.fixedPosition === v) {
            a = f.support;
            d = f('<div style="position:fixed;top:20px;"></div>').appendTo("body");
            var e = 20 === d[0].offsetTop || 15 === d[0].offsetTop;
            d.remove();
            a.fixedPosition = e
        }
        f.extend(b.defaults, {
            scrollbarWidth: f.scrollbarWidth(),
            fixed: f.support.fixedPosition,
            parent: f("body")
        });
        a = f(r).width();
        J.addClass("fancybox-lock-test");
        d = f(r).width();
        J.removeClass("fancybox-lock-test");
        f("<style type='text/css'>.fancybox-margin{margin-right:" + (d - a) + "px;}</style>").appendTo("head")
    })
})(window, document, jQuery);;
(function() {
    Object.assign || Object.defineProperty(Object, "assign", {
        enumerable: !1,
        configurable: !0,
        writable: !0,
        value: function(e) {
            "use strict";
            if (void 0 === e || null === e) throw new TypeError("Cannot convert first argument to object");
            for (var r = Object(e), t = 1; t < arguments.length; t++) {
                var n = arguments[t];
                if (void 0 !== n && null !== n) {
                    n = Object(n);
                    for (var o = Object.keys(Object(n)), a = 0, c = o.length; c > a; a++) {
                        var i = o[a],
                            b = Object.getOwnPropertyDescriptor(n, i);
                        void 0 !== b && b.enumerable && (r[i] = n[i])
                    }
                }
            }
            return r
        }
    });
    var sixpack = {
        base_url: "http://localhost:5000",
        ip_address: null,
        user_agent: null,
        timeout: 1000,
        persist: true,
        cookie_name: "sixpack_client_id",
        cookie_domain: null,
        ignore_alternates_warning: null
    };
    var on_node = false;
    if (typeof window === "undefined") {
        on_node = true;
    } else {
        window["sixpack"] = sixpack;
    }
    sixpack.generate_client_id = function() {
        var client_id = 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function(c) {
            var r = Math.random() * 16 | 0,
                v = c == 'x' ? r : (r & 0x3 | 0x8);
            return v.toString(16);
        });
        if (!on_node && this.persist) {
            var cookie_value = this.cookie_name + "=" + client_id + "; expires=Tue, 19 Jan 2038 03:14:07 GMT; path=/";
            if (this.cookie_domain) {
                cookie_value += '; domain=' + this.cookie_domain;
            }
            document.cookie = cookie_value;
        }
        return client_id;
    };
    sixpack.persisted_client_id = function() {
        var result;
        return (result = new RegExp('(?:^|; )' + encodeURIComponent(this.cookie_name) + '=([^;]*)').exec(document.cookie)) ? (result[1]) : null;
    }
    sixpack.Session = function(options) {
        Object.assign(this, sixpack, options);
        if (!this.client_id) {
            if (this.persist && !on_node) {
                var persisted_id = this.persisted_client_id();
                this.client_id = persisted_id !== null ? persisted_id : this.generate_client_id();
            } else {
                this.client_id = this.generate_client_id();
            }
        }
        if (!on_node) {
            this.user_agent = this.user_agent || (window && window.navigator && window.navigator.userAgent);
        }
    };
    sixpack.Session.prototype = {
        participate: function(experiment_name, alternatives, traffic_fraction, force, callback) {
            if (typeof traffic_fraction === "function") {
                callback = traffic_fraction;
                traffic_fraction = null;
                force = null;
            } else if (typeof traffic_fraction === "string") {
                callback = force;
                force = traffic_fraction;
                traffic_fraction = null;
            }
            if (typeof force === "function") {
                callback = force;
                force = null;
            }
            if (!callback) {
                throw new Error("Callback is not specified");
            }
            if (!experiment_name || !(/^[a-z0-9][a-z0-9\-_ ]*$/).test(experiment_name)) {
                return callback(new Error("Bad experiment_name"));
            }
            if (alternatives.length < 2 && this.ignore_alternates_warning !== true) {
                return callback(new Error("Must specify at least 2 alternatives"));
            }
            for (var i = 0; i < alternatives.length; i += 1) {
                if (!(/^[a-z0-9][a-z0-9\-_ ]*$/).test(alternatives[i])) {
                    return callback(new Error("Bad alternative name: " + alternatives[i]));
                }
            }
            var params = {
                client_id: this.client_id,
                experiment: experiment_name,
                alternatives: alternatives
            };
            if (!on_node && force == null) {
                var regex = new RegExp("[\\?&]sixpack-force-" + experiment_name + "=([^&#]*)");
                var results = regex.exec(window.location.search);
                if (results != null) {
                    force = decodeURIComponent(results[1].replace(/\+/g, " "));
                }
            }
            if (traffic_fraction !== null && !isNaN(traffic_fraction)) {
                params.traffic_fraction = traffic_fraction;
            }
            if (force != null && _in_array(alternatives, force)) {
                return callback(null, {
                    "status": "ok",
                    "alternative": {
                        "name": force
                    },
                    "experiment": {
                        "version": 0,
                        "name": experiment_name
                    },
                    "client_id": this.client_id
                });
            }
            if (this.ip_address) {
                params.ip_address = this.ip_address;
            }
            if (this.user_agent) {
                params.user_agent = this.user_agent;
            }
            return _request(this.base_url + "/participate", params, this.timeout, function(err, res) {
                if (err) {
                    res = {
                        status: "failed",
                        error: err,
                        alternative: {
                            name: alternatives[0]
                        }
                    };
                }
                return callback(null, res);
            });
        },
        convert: function(experiment_name, kpi, callback) {
            if (typeof kpi === 'function') {
                callback = kpi;
                kpi = null;
            }
            if (!callback) {
                callback = function(err) {
                    if (err && console && console.error) {
                        console.error(err);
                    }
                }
            }
            if (!experiment_name || !(/^[a-z0-9][a-z0-9\-_ ]*$/).test(experiment_name)) {
                return callback(new Error("Bad experiment_name"));
            }
            var params = {
                client_id: this.client_id,
                experiment: experiment_name
            };
            if (this.ip_address) {
                params.ip_address = this.ip_address;
            }
            if (this.user_agent) {
                params.user_agent = this.user_agent;
            }
            if (kpi) {
                params.kpi = kpi;
            }
            return _request(this.base_url + "/convert", params, this.timeout, function(err, res) {
                if (err) {
                    res = {
                        status: "failed",
                        error: err
                    };
                }
                return callback(null, res);
            });
        }
    };
    var counter = 0;
    var _request = function(uri, params, timeout, callback) {
        var timed_out = false;
        var timeout_handle = setTimeout(function() {
            timed_out = true;
            return callback(new Error("request timed out"));
        }, timeout);
        if (!on_node) {
            var cb = "callback" + (++counter);
            params.callback = "sixpack." + cb
            sixpack[cb] = function(res) {
                if (!timed_out) {
                    clearTimeout(timeout_handle);
                    return callback(null, res);
                }
            }
        }
        var url = _request_uri(uri, params);
        if (!on_node) {
            script = document.createElement('script');
            script.type = 'text/javascript';
            script.src = url;
            script.async = true;
            document.body.appendChild(script);
        } else {
            var http = require('http');
            var req = http.get(url, function(res) {
                var body = "";
                res.on('data', function(chunk) {
                    return body += chunk;
                });
                return res.on('end', function() {
                    var data;
                    if (res.statusCode == 500) {
                        data = {
                            status: "failed",
                            response: body
                        };
                    } else {
                        data = JSON.parse(body);
                    }
                    if (!timed_out) {
                        clearTimeout(timeout_handle);
                        return callback(null, data);
                    }
                });
            });
            req.on('error', function(err) {
                if (!timed_out) {
                    clearTimeout(timeout_handle);
                    return callback(err);
                }
            });
        }
    };
    var _request_uri = function(endpoint, params) {
        var query_string = [];
        var e = encodeURIComponent;
        for (var key in params) {
            if (params.hasOwnProperty(key)) {
                var vals = params[key];
                if (Object.prototype.toString.call(vals) !== '[object Array]') {
                    vals = [vals];
                }
                for (var i = 0; i < vals.length; i += 1) {
                    query_string.push(e(key) + '=' + e(vals[i]));
                }
            }
        }
        if (query_string.length) {
            endpoint += '?' + query_string.join('&');
        }
        return endpoint;
    };
    var _in_array = function(a, v) {
        for (var i = 0; i < a.length; i++) {
            if (a[i] === v) {
                return true;
            }
        }
        return false;
    };
    if (typeof module !== "undefined" && typeof require !== "undefined") {
        module.exports = sixpack;
    }
})();;
$(document).ready(function() {
    $('.ig-language-selected').click(function() {
        $('.ig-languages-flags').toggle();
        return false;
    });
    $(document).click(function() {
        $('.ig-languages-flags').hide();
    });
    $('.ig-currency-selected').click(function() {
        $('.ig-currencies').toggle();
        return false;
    });
    $(document).click(function() {
        $('.ig-languages-flags').hide();
        $('.ig-currencies').hide();
    });
    $(document).on('change', '#xl-products-country-select', function() {
        if ($(this).val() != '')
            window.location.href = window.location.href.split('?')[0] + '?force_psn_geo=' + $(this).val();
    });
});;
! function($) {
    "use strict";
    var Typeahead = function(element, options) {
        this.$element = $(element);
        this.options = $.extend(true, {}, $.fn.typeahead.defaults, options);
        this.$menu = $(this.options.menu).appendTo('body');
        this.shown = false;
        this.eventSupported = this.options.eventSupported || this.eventSupported;
        this.grepper = this.options.grepper || this.grepper;
        this.highlighter = this.options.highlighter || this.highlighter;
        this.lookup = this.options.lookup || this.lookup;
        this.matcher = this.options.matcher || this.matcher;
        this.render = this.options.render || this.render;
        this.select = this.options.select || this.select;
        this.sorter = this.options.sorter || this.sorter;
        this.source = this.options.source || this.source;
        if (!this.source.length) {
            var ajax = this.options.ajax;
            if (typeof ajax === 'string') {
                this.ajax = $.extend({}, $.fn.typeahead.defaults.ajax, {
                    url: ajax
                });
            } else {
                this.ajax = $.extend({}, $.fn.typeahead.defaults.ajax, ajax);
            }
            if (!this.ajax.url) {
                this.ajax = null;
            }
        }
        this.listen();
    }
    Typeahead.prototype = {
        constructor: Typeahead,
        eventSupported: function(eventName) {
            var isSupported = (eventName in this.$element);
            if (!isSupported) {
                this.$element.setAttribute(eventName, 'return;');
                isSupported = typeof this.$element[eventName] === 'function';
            }
            return isSupported;
        },
        ajaxer: function() {
            var that = this,
                query = that.$element.val();
            if (query === that.query) {
                return that;
            }
            that.query = query;
            if (that.ajax.timerId) {
                clearTimeout(that.ajax.timerId);
                that.ajax.timerId = null;
            }
            if (!query || query.length < that.ajax.triggerLength) {
                if (that.ajax.xhr) {
                    that.ajax.xhr.abort();
                    that.ajax.xhr = null;
                    that.ajaxToggleLoadClass(false);
                }
                return that.shown ? that.hide() : that;
            }
            that.ajax.timerId = setTimeout(function() {
                $.proxy(that.ajaxExecute(query), that)
            }, that.ajax.timeout);
            return that;
        },
        ajaxExecute: function(query) {
            this.ajaxToggleLoadClass(true);
            if (this.ajax.xhr) this.ajax.xhr.abort();
            var params = this.ajax.preDispatch ? this.ajax.preDispatch(query) : {
                query: query
            };
            var jAjax = (this.ajax.method === "post") ? $.post : $.get;
            this.ajax.xhr = jAjax(this.ajax.url, params, $.proxy(this.ajaxLookup, this));
            this.ajax.timerId = null;
        },
        ajaxLookup: function(data) {
            var items;
            this.ajaxToggleLoadClass(false);
            if (this.ajax.preProcess) {
                data = this.ajax.preProcess(data);
            }
            this.ajax.data = data;
            items = this.grepper(this.ajax.data);
            if (!items || !items.length) {
                return this.shown ? this.hide() : this;
            }
            this.ajax.xhr = null;
            return this.render(items.slice(0, this.options.items)).show();
        },
        ajaxToggleLoadClass: function(enable) {
            if (!this.ajax.loadingClass) return;
            this.$element.toggleClass(this.ajax.loadingClass, enable);
        },
        lookup: function(event) {
            var that = this,
                items;
            if (that.ajax) {
                that.ajaxer();
            } else {
                that.query = that.$element.val();
                if (!that.query) {
                    return that.shown ? that.hide() : that;
                }
                items = that.grepper(that.source);
                if (!items || !items.length) {
                    return that.shown ? that.hide() : that;
                }
                return that.render(items.slice(0, that.options.items)).show();
            }
        },
        grepper: function(data) {
            var that = this,
                items;
            if (data && data.length && !data[0].hasOwnProperty(that.options.display)) {
                return null;
            }
            items = $.grep(data, function(item) {
                return that.matcher(item[that.options.display], item);
            });
            return this.sorter(items);
        },
        matcher: function(item) {
            return ~item.toLowerCase().indexOf(this.query.toLowerCase());
        },
        sorter: function(items) {
            var that = this,
                beginswith = [],
                caseSensitive = [],
                caseInsensitive = [],
                item;
            while (item = items.shift()) {
                if (!item[that.options.display].toLowerCase().indexOf(this.query.toLowerCase())) {
                    beginswith.push(item);
                } else if (~item[that.options.display].indexOf(this.query)) {
                    caseSensitive.push(item);
                } else {
                    caseInsensitive.push(item);
                }
            }
            return beginswith.concat(caseSensitive, caseInsensitive);
        },
        show: function() {
            var pos = $.extend({}, this.$element.offset(), {
                height: this.$element[0].offsetHeight
            });
            this.$menu.css({
                top: pos.top + pos.height,
                left: pos.left
            });
            this.$menu.show();
            this.shown = true;
            return this;
        },
        hide: function() {
            this.$menu.hide();
            this.shown = false;
            return this;
        },
        highlighter: function(item) {
            var query = this.query.replace(/[\-\[\]{}()*+?.,\\\^$|#\s]/g, '\\$&');
            return item.replace(new RegExp('(' + query + ')', 'ig'), function($1, match) {
                return '<strong>' + match + '</strong>';
            });
        },
        render: function(items) {
            var that = this;
            items = $(items).map(function(i, item) {
                i = $(that.options.item).attr('data-value', item[that.options.val]);
                i.find('a').html(that.highlighter(item[that.options.display], item));
                return i[0];
            });
            items.first().addClass('active');
            this.$menu.html(items);
            return this;
        },
        select: function(e) {
            var $selectedItem = this.$menu.find('.active');
            var origQuery = this.$element.val();
            this.$element.val($selectedItem.text()).change();
            this.options.itemSelected($selectedItem, $selectedItem.attr('data-value'), $selectedItem.text(), origQuery, e);
            return this.hide();
        },
        next: function(event) {
            var active = this.$menu.find('.active').removeClass('active');
            var next = active.next();
            if (!next.length) {
                next = $(this.$menu.find('li')[0]);
            }
            next.addClass('active');
        },
        prev: function(event) {
            var active = this.$menu.find('.active').removeClass('active');
            var prev = active.prev();
            if (!prev.length) {
                prev = this.$menu.find('li').last();
            }
            prev.addClass('active');
        },
        listen: function() {
            this.$element.on('blur', $.proxy(this.blur, this)).on('keyup', $.proxy(this.keyup, this));
            if (this.eventSupported('keydown')) {
                this.$element.on('keydown', $.proxy(this.keypress, this));
            } else {
                this.$element.on('keypress', $.proxy(this.keypress, this));
            }
            this.$menu.on('click', $.proxy(this.click, this)).on('mouseenter', 'li', $.proxy(this.mouseenter, this)).on('mouseleave', 'li', $.proxy(this.mouseleave, this));
        },
        keyup: function(e) {
            e.stopPropagation();
            e.preventDefault();
            switch (e.keyCode) {
                case 40:
                case 38:
                    break;
                case 9:
                case 13:
                    if (!this.shown) {
                        return;
                    }
                    if (this.$menu.find('.active').length > 0) {
                        this.select(e);
                    } else {
                        this.$element.closest('form').submit();
                        this.hide();
                    }
                    break;
                case 27:
                    this.hide();
                    break;
                default:
                    this.lookup();
            }
        },
        keypress: function(e) {
            e.stopPropagation();
            if (!this.shown) {
                return;
            }
            switch (e.keyCode) {
                case 9:
                case 13:
                case 27:
                    e.preventDefault();
                    break;
                case 38:
                    e.preventDefault();
                    this.prev();
                    break;
                case 40:
                    e.preventDefault();
                    this.next();
                    break;
            }
        },
        blur: function(e) {
            var that = this;
            e.stopPropagation();
            e.preventDefault();
            setTimeout(function() {
                if (!that.$menu.is(':focus')) {
                    that.hide();
                }
            }, 150)
        },
        click: function(e) {
            this.select(e);
        },
        mouseenter: function(e) {
            $(e.currentTarget).addClass('active');
        },
        mouseleave: function(e) {
            this.$menu.find('.active').removeClass('active');
        }
    }
    $.fn.typeahead = function(option) {
        return this.each(function() {
            var $this = $(this),
                data = $this.data('typeahead'),
                options = typeof option === 'object' && option;
            if (!data) {
                $this.data('typeahead', (data = new Typeahead(this, options)));
            }
            if (typeof option === 'string') {
                data[option]();
            }
        });
    }
    $.fn.typeahead.defaults = {
        source: [],
        items: 8,
        menu: '<ul class="typeahead" style="display: none"></ul>',
        item: '<li><a href="#"></a></li>',
        display: 'name',
        val: 'id',
        itemSelected: function() {},
        ajax: {
            url: null,
            timeout: 300,
            method: 'post',
            triggerLength: 3,
            loadingClass: null,
            displayField: null,
            preDispatch: null,
            preProcess: null
        }
    }
    $.fn.typeahead.Constructor = Typeahead;
}(window.jQuery);;
$(function() {
    $('#ig-pm-morefilters-btn').click(function() {
        $('#ig-pm-morefilters-wrapper').slideToggle();
        $('#ig-pm-platformlinks').toggle();
        $('#ig-pm-platformfilters').toggle();
        $(this).text($(this).data($('#ig-pm-platformfilters').is(':visible') ? 'lessfilters' : 'morefilters'));
        return false;
    });
    $('.ig-pm-morefilters-grade').on('click', function() {
        var top = 7 + ((($(this).data('grade') / 10) - 1) * 34);
        $('#ig-pm-gradeselector').appendTo(this).css({
            'top': -top + 'px',
            'left': '-7px'
        }).show();
    }).on('mouseleave', function() {
        $('#ig-pm-gradeselector').hide();
    });
    $('#ig-pm-gradeselector span').on('click', function(e) {
        var $g = $(this).closest('.ig-pm-morefilters-grade');
        $('#ig-pm-gradeselector').hide().appendTo($g.parent());
        $g.removeClass('ig-writereview-grade-' + $g.data('grade'));
        $g.addClass('ig-writereview-grade-' + $(this).data('grade')).data('grade', $(this).data('grade')).text($(this).data('grade'));
        $('input[name="' + $g.data('inputname') + '"]').val($(this).data('grade')).trigger('change');
        e.stopPropagation();
        $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').show();
        return false;
    });
    $('#ck_noreviews').change(function() {
        $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').show();
    });
    $('#ig-pm-filters').on('change', 'input[type!=text],select', function() {
        if ($(this).attr('id') == 'ig-pm-available-in-select') {
            $('#ig-pm-filters input[name=available_in]').val($(this).val());
            $('#ig-pm-filters input[name=only_available_in]').prop('checked', true);
        }
        $('#ig-pm-filters').submit();
    });
    $('input[name="only_available_in"]').on('change', function() {
        if ($(this).is(':checked')) {
            $('#ig-pm-filters input[name=available_in]').val($('#ig-pm-available-in-select').val());
        } else {
            $('#ig-pm-filters input[name=available_in]').val('0');
        }
    });
    $('select[name=sort_by]').on('change', function() {
        $('#ig-pm-filters').submit();
    });
    $('#ig-pm-platformfilters').on('change', 'input', function() {
        if ($(this).attr('name') == 'all_types') {
            if ($(this).is(':checked')) {
                $('#ig-pm-platformfilters input[name!=all_types]').prop('checked', false);
            }
        } else {
            if ($(this).is(':checked'))
                $('#ig-pm-platformfilters input[name=all_types]').prop('checked', false);
        }
        if ($('#ig-pm-platformfilters input[name!=all_types]:checked').length == 0)
            $('#ig-pm-platformfilters input[name=all_types]').prop('checked', true);
        return true;
    });
    $('#ig-pm-genrefilters').on('change', 'input', function() {
        if ($(this).attr('name') == 'all_cats') {
            if ($(this).is(':checked'))
                $('#ig-pm-genrefilters input[name="cat[]"]').prop('checked', false);
        } else {
            if ($(this).is(':checked'))
                $('#ig-pm-genrefilters input[name=all_cats]').prop('checked', false);
        }
        if ($('#ig-pm-genrefilters input[name="cat[]"]:checked').length == 0)
            $('#ig-pm-genrefilters input[name=all_cats]').prop('checked', true);
        return true;
    });
    $('#ig-pm-filters input[type=text]').on('keyup', function(e) {
        if ([38, 40, 39, 37, 27, 32, 17, 18, 16, 9, 36].indexOf(e.keyCode) == -1) {
            if (this.submitTimeout)
                clearTimeout(this.submitTimeout);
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
        } else if ($(this).val() != $(this).data('default'))
            $(this).closest('.ig-sections-content').find('.ig-pm-resetfields').show();
    });
    $('#ig-pm-filters').on('submit', function() {
        if ($('select[name=sort_by]').length > 0)
            $(this).find('input[name=sort_by]').val($('select[name=sort_by]').val());
        $(this).find('input[name=query]').val($('#ig-header-search-box-input').val());
        $(this).find('input[name=noreviews]').val($('#ck_noreviews').is(':checked') ? 1 : 0);
        $(this).find('input[name=noprice]').val($('#ck_noprice').is(':checked') ? 1 : 0);
        if ($('.search-wrapper').length > 0) {
            $('.ig-search-items').css('opacity', 0.5);
            $.get($(this).attr('action'), $(this).serialize() + '&ajax=1', function(html) {
                $('.search-wrapper').html(html);
                if ($('#ig-responsive-menu-button:visible').length > 0)
                    $('#ig-responsive-menu-drop').prop('checked', false);
            });
            window.history.pushState('', '', $('#ig-pm-filters').attr('action') + '?' + $(this).serialize());
            return false;
        }
    });
    $('.ig-pm-resetfields').click(function() {
        var section = $(this).closest('.ig-sections-content');
        if (section.attr('id') == 'ig-pm-morefilters-gamersgrade') {
            section.find('.ig-pm-morefilters-grade').each(function() {
                $(this).removeClass('ig-writereview-grade-' + $(this).data('grade'));
                $(this).addClass('ig-writereview-grade-' + $(this).data('default')).data('grade', $(this).data('default')).text($(this).data('default'));
                $('input[name="' + $(this).data('inputname') + '"]').val($(this).data('grade'))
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
});;
var loginError = 0;
$(document).ready(function() {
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
    $(document).on('keyup', '#ig-productbuy-login .ig-login-email,#ig-productbuy-login .ig-login-pass', function() {
        var $form = $(this).closest('.ig-loginbox-wrapper');
        if ($form.find('.ig-login-email').val() != '' && $form.find('.ig-login-email').val() != 'Email' && $form.find('.ig-login-pass').val().length > 4 && $form.find('.ig-login-pass').val() != '*********') {
            $('#ig-productbuy-login .ig-login-input-ok').addClass('validated');
        } else {
            $('#ig-productbuy-login .ig-login-input-ok').removeClass('validated');
        }
    });
    $(document).on('submit', '.ig-login-form', function() {
        var $form = $(this).closest('.ig-loginbox-wrapper');
        var $form_el = $form.find('form');
        if (!$form_el.get(0).checkValidity || $form_el.get(0).checkValidity()) {
            if (window.augur && window.augur.device)
                $('<input type="hidden" name="did" />').val(window.augur.device.ID).appendTo($form_el);
            if (navigator.plugins) {
                var pluginsdata = $.map(navigator.plugins, function(p) {
                    var mimeTypes = $.map(p, function(mt) {
                        return [mt.type, mt.suffixes].join('~');
                    }).join(',');
                    return [p.name, p.description, mimeTypes].join('::');
                }, this).join(';');
                $('<input type="hidden" name="pluginsdata" />').val(pluginsdata).appendTo($form_el);
            }
            return true;
        }
        return false;
    });
    $('#ig-logout-submit').click(function() {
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
    $(document).on('click', '#ig-register-manual', function() {
        trackCheckoutStep('register');
        if (window.manual_signup_url) {
            window.location = window.manual_signup_url;
            return false;
        }
        return true;
    });
    $(document).on('click', '#ig-productbuy-login .signin-btn-fb', function() {
        var postUrl = $(this).attr('href');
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
    $(document).on('click', '#ig-productbuy-login .signin-btn-google', function() {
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
    $(document).on('submit', '#ig-productbuy-login .ig-login-form', function() {
        $.ajax({
            url: $(this).attr('action'),
            method: 'post',
            data: $(this).serialize(),
            dataType: 'json',
            success: function(response) {
                if (response.error)
                    alert(response.error);
                else {
                    trackCheckoutStep('email login', function() {
                        if (window.after_signup_url)
                            window.location = window.after_signup_url;
                        else if (window.after_signup_callback)
                            window.after_signup_callback(response);
                        else
                            window.location.reload();
                    });
                }
            }
        });
        return false;
    });

    function trackCheckoutStep(login_option, callback) {
        if (window.dataLayer && $('#ig-productbuy-login').data('gtmtracking')) {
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
                'eventCallback': callback,
                'eventTimeout': 1000
            });
        }
    }
    if ($('.ig-login-links').length > 0) {
        $('.ig-loginbox-wrapper,.ig-login-content').mouseover(function() {
            loadAugur();
            $('.ig-loginbox-wrapper,.ig-login-content').unbind('mouseover');
        });
    }
    if ($('body').hasClass('load_augur')) {
        loadAugur(function(json) {
            if (json && json.device) {
                $.ajax({
                    url: $('.ig-login-links a:first').attr('href'),
                    method: 'post',
                    data: {
                        process: 'update_did',
                        did: (json.device.isTor ? 'TOR' : json.device.ID),
                        usid: $('meta[name=ig-usid]').attr('content')
                    },
                    dataType: 'json',
                    success: function(response) {}
                });
            }
        });
    }
    if (window.Hammer) {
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

function showRegister(after_signup_action, modal, gtm_track_options, additional_params) {
    loadAugur();
    if (typeof(after_signup_action) == 'function')
        window.after_signup_callback = after_signup_action;
    else
        window.after_signup_url = after_signup_action;
    var fancybox_href = window.signup_url ? window.signup_url : $('.ig-login-links a:first').attr('href');
    $.fancybox.open({
        href: fancybox_href + '?ajax=true' + (gtm_track_options ? '&gtm_tracking=true' : '') + (additional_params ? '&' + additional_params : ''),
        type: 'ajax',
        modal: (modal == true)
    });
    return false;
}

function registerWithFacebook(postUrl, callback) {
    if (!window.FB) {
        alert("It seems you have an extension that prevents Facebook Javascript from running. If you want to use Facebook connect, please disable this extension (Adblock, ABP...).");
        return false;
    }
    FB.login(function(response) {
        if (response.authResponse) {
            var user = {
                action: 'register',
                process: 'registerFromFacebook',
                usid: $('meta[name=ig-usid]').attr('content')
            };
            user.did = (window.augur && window.augur.device ? (window.augur.device.isTor ? 'TOR' : window.augur.device.ID) : null);
            $.ajax({
                url: postUrl,
                method: 'POST',
                data: user,
                dataType: 'json',
                success: function(data) {
                    if (data.need_email) {
                        var email = prompt(data.need_email);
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
                                success: function(data) {
                                    if (data.error) {
                                        alert(data.error);
                                        return false;
                                    } else {
                                        callback(data);
                                    }
                                }
                            });
                        }
                    } else if (data.error) {
                        alert(data.error);
                        return false;
                    } else {
                        callback(data);
                    }
                }
            });
        }
    }, {
        scope: 'email,user_location,user_birthday,user_likes,user_friends'
    });
    return false;
}

function initGapi() {
    gapi.load('auth');
}

function registerWithGoogle(postUrl, callback) {
    if (!window.gapi) {
        alert("It seems you have an extension that prevents Google+ Javascript from running. If you want to use Google+ connect, please disable this extension (Adblock, ABP...).");
        return false;
    }
    gapi.auth.signIn({
        'scope': 'https://www.googleapis.com/auth/plus.login https://www.googleapis.com/auth/userinfo.email https://www.googleapis.com/auth/userinfo.profile',
        'cookiepolicy': 'single_host_origin',
        'callback': function(authResult) {
            if (authResult['status']['signed_in']) {
                var now = new Date().getTime() / 1000;
                if (now - this.calledback < 5)
                    return;
                this.calledback = now;
                $.ajax({
                    url: postUrl,
                    method: 'POST',
                    data: {
                        action: 'register',
                        process: 'registerFromGoogle',
                        access_token: authResult.access_token,
                        did: (window.augur && window.augur.device ? (window.augur.device.isTor ? 'TOR' : window.augur.device.ID) : null),
                        usid: $('meta[name=ig-usid]').attr('content')
                    },
                    dataType: 'json',
                    success: function(response) {
                        if (response.error) {
                            alert(response.error);
                        } else {
                            callback(response);
                        }
                    }
                });
            } else {}
        }
    });
}

function loadAugur() {
    if (document.getElementById('augur.js') == null && !window.augur) {
        var cb_name = null;
        if (arguments.length > 0) {
            cb_name = 'augur_cb_' + Math.random().toString(36).substring(3);
            window[cb_name] = arguments[0];
        }
        var script = document.createElement('script');
        script.type = 'text/javascript';
        script.setAttribute('id', 'augur.js');
        script.setAttribute('data-warpspeed', 'trv#');
        script.setAttribute('data-silent', 1);
        script.setAttribute('data-noci', 1);
        script.setAttribute('data-schema', 'v4');
        script.setAttribute('data-nosr', 1);
        if (cb_name)
            script.setAttribute('data-callback', cb_name);
        script.src = "//cdn.augur.io/augur.min.js";
        document.getElementsByTagName("head")[0].appendChild(script);
    }
}

function showBlackBubble(text) {
    var $bubbleContainer = $('#bubbleContainer');
    if ($bubbleContainer.length == 0)
        $bubbleContainer = $('<div id="bubbleContainer">').appendTo('body');
    var $b = $('<div class="black_bubble" style="display: none">').html("<span>i</span> " + text).appendTo($bubbleContainer).fadeIn();
    setTimeout(function() {
        $b.fadeOut();
    }, 10000);
}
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
        var oauthInterval = window.setInterval(function() {
            if (oauthWindow.closed) {
                window.clearInterval(oauthInterval);
                options.callback();
            }
        }, 1000);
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
    var $bgLink = $('#backgroundLink');
    var $body = $('body');
    $(window).on('scroll touchmove', function(e) {
        if (document.documentElement.clientWidth <= 1036) {
            $body.toggleClass('tiny-header', $(document).scrollTop() > 45);
        } else if ($bgLink.length > 0) {
            var scrollTop = $(window).scrollTop();
            var main_container_pos = $('#ig-main-container').position().top;
            $('#backgroundLink').css({
                'top': (scrollTop > main_container_pos ? 0 : main_container_pos - scrollTop)
            });
        }
    }).trigger('scroll');
    $(window).resize(function() {
        $(window).trigger('scroll');
    });
    $('.ig-show-loginbox').click(function() {
        var additional_params = null;
        if ($(this).hasClass('ig-contact-btn'))
            additional_params = 'contact=1';
        showRegister($(this).attr('href'), false, null, additional_params);
        return false;
    });
    if (window.document.referrer && window.document.referrer != window.location.href)
        $('#ig-responsive-back').addClass('show');
    $('#ig-logo').click(function() {
        if ($('body').hasClass('tiny-header')) {
            $("html, body").animate({
                scrollTop: 0
            });
            return false;
        }
        return true;
    });
    $('#footer-email').text($('#footer-email').text().split('@').reverse().join('@'));
});
if (window.console) {
    console.log("%cWarning!", "color: red; font-size: x-large");
    console.log("%cThis is a browser feature intended for developers. If someone told you to copy-paste something here to get free games or discount, it is a scam and may give them access to your account.", "font-size: large");
};
(function(c, j, i) {
    c.fn.simplyScroll = function(a) {
        return this.each(function() {
            new c.simplyScroll(this, a)
        })
    };
    var h = {
        customClass: "simply-scroll",
        frameRate: 24,
        speed: 1,
        orientation: "horizontal",
        auto: !0,
        autoMode: "loop",
        manualMode: "end",
        direction: "forwards",
        pauseOnHover: !0,
        pauseOnTouch: !0,
        pauseButton: !1,
        startOnLoad: !1
    };
    c.simplyScroll = function(a, b) {
        var g = this;
        this.o = c.extend({}, h, b || {});
        this.isAuto = !1 !== this.o.auto && null !== this.o.autoMode.match(/^loop|bounce$/);
        this.isRTL = (this.isHorizontal = null !== this.o.orientation.match(/^horizontal|vertical$/) && this.o.orientation == h.orientation) && "rtl" == c("html").attr("dir");
        this.isForwards = !this.isAuto || this.isAuto && (null !== this.o.direction.match(/^forwards|backwards$/) && this.o.direction == h.direction) && !this.isRTL;
        this.isLoop = this.isAuto && "loop" == this.o.autoMode || !this.isAuto && "loop" == this.o.manualMode;
        this.events = (this.supportsTouch = "createTouch" in document) ? {
            start: "touchstart MozTouchDown",
            move: "touchmove MozTouchMove",
            end: "touchend touchcancel MozTouchRelease"
        } : {
            start: "mouseenter",
            end: "mouseleave"
        };
        this.$list = c(a);
        var d = this.$list.children();
        this.$list.addClass("simply-scroll-list").wrap('<div class="simply-scroll-clip"></div>').parent().wrap('<div class="' + this.o.customClass + ' simply-scroll-container"></div>');
        this.isAuto ? this.o.pauseButton && (this.$list.parent().parent().prepend('<div class="simply-scroll-btn simply-scroll-btn-pause"></div>'), this.o.pauseOnHover = !1) : this.$list.parent().parent().prepend('<div class="simply-scroll-forward"></div>').prepend('<div class="simply-scroll-back"></div>');
        if (1 < d.length) {
            var f = !1,
                e = 0;
            this.isHorizontal ? (d.each(function() {
                e = e + c(this).outerWidth(true)
            }), f = d.eq(0).outerWidth(!0) * d.length !== e) : (d.each(function() {
                e = e + c(this).outerHeight(true)
            }), f = d.eq(0).outerHeight(!0) * d.length !== e);
            f && (this.$list = this.$list.wrap("<div></div>").parent().addClass("simply-scroll-list"), this.isHorizontal ? this.$list.children().css({
                "float": "left",
                width: e + "px"
            }) : this.$list.children().css({
                height: e + "px"
            }))
        }
        this.o.startOnLoad ? c(j).load(function() {
            g.init()
        }) : this.init()
    };
    c.simplyScroll.fn = c.simplyScroll.prototype = {};
    c.simplyScroll.fn.extend = c.simplyScroll.extend = c.extend;
    c.simplyScroll.fn.extend({
        init: function() {
            this.$items = this.$list.children();
            this.$clip = this.$list.parent();
            this.$container = this.$clip.parent();
            this.$btnBack = c(".simply-scroll-back", this.$container);
            this.$btnForward = c(".simply-scroll-forward", this.$container);
            this.isHorizontal ? (this.itemMax = this.$items.eq(0).outerWidth(!0), this.clipMax = this.$clip.width(), this.dimension = "width", this.moveBackClass = "simply-scroll-btn-left", this.moveForwardClass = "simply-scroll-btn-right", this.scrollPos = "Left") : (this.itemMax = this.$items.eq(0).outerHeight(!0), this.clipMax = this.$clip.height(), this.dimension = "height", this.moveBackClass = "simply-scroll-btn-up", this.moveForwardClass = "simply-scroll-btn-down", this.scrollPos = "Top");
            this.posMin = 0;
            this.posMax = this.$items.length * this.itemMax;
            var a = Math.ceil(this.clipMax / this.itemMax);
            if (this.isAuto && "loop" == this.o.autoMode) this.$list.css(this.dimension, this.posMax + this.itemMax * a + "px"), this.posMax += this.clipMax - this.o.speed, this.isForwards ? (this.$items.slice(0, a).clone(!0).appendTo(this.$list), this.resetPosition = 0) : (this.$items.slice(-a).clone(!0).prependTo(this.$list), this.resetPosition = this.$items.length * this.itemMax, this.isRTL && (this.$clip[0].dir = "ltr", this.$items.css("float", "right")));
            else if (!this.isAuto && "loop" == this.o.manualMode) {
                this.posMax += this.itemMax * a;
                this.$list.css(this.dimension, this.posMax + this.itemMax * a + "px");
                this.posMax += this.clipMax - this.o.speed;
                this.$items.slice(0, a).clone(!0).appendTo(this.$list);
                this.$items.slice(-a).clone(!0).prependTo(this.$list);
                this.resetPositionForwards = this.resetPosition = a * this.itemMax;
                this.resetPositionBackwards = this.$items.length * this.itemMax;
                var b = this;
                this.$btnBack.bind(this.events.start, function() {
                    b.isForwards = false;
                    b.resetPosition = b.resetPositionBackwards
                });
                this.$btnForward.bind(this.events.start, function() {
                    b.isForwards = true;
                    b.resetPosition = b.resetPositionForwards
                })
            } else this.$list.css(this.dimension, this.posMax + "px"), this.isForwards ? this.resetPosition = 0 : (this.resetPosition = this.$items.length * this.itemMax, this.isRTL && (this.$clip[0].dir = "ltr", this.$items.css("float", "right")));
            this.resetPos();
            this.interval = null;
            this.intervalDelay = Math.floor(1E3 / this.o.frameRate);
            if (this.isAuto || "end" != this.o.manualMode)
                for (; 0 !== this.itemMax % this.o.speed;)
                    if (this.o.speed--, 0 === this.o.speed) {
                        this.o.speed = 1;
                        break
                    } b = this;
            this.trigger = null;
            this.funcMoveBack = function(a) {
                a !== i && a.preventDefault();
                b.trigger = !b.isAuto && b.o.manualMode == "end" ? this : null;
                b.isAuto ? b.isForwards ? b.moveBack() : b.moveForward() : b.moveBack()
            };
            this.funcMoveForward = function(a) {
                a !== i && a.preventDefault();
                b.trigger = !b.isAuto && b.o.manualMode == "end" ? this : null;
                b.isAuto ? b.isForwards ? b.moveForward() : b.moveBack() : b.moveForward()
            };
            this.funcMovePause = function() {
                b.movePause()
            };
            this.funcMoveStop = function() {
                b.moveStop()
            };
            this.funcMoveResume = function() {
                b.moveResume()
            };
            if (this.isAuto) {
                this.paused = !1;
                var g = function() {
                    if (b.paused === false) {
                        b.paused = true;
                        b.funcMovePause()
                    } else {
                        b.paused = false;
                        b.funcMoveResume()
                    }
                    return b.paused
                };
                this.supportsTouch && this.$items.find("a").length && (this.supportsTouch = !1);
                if (this.isAuto && this.o.pauseOnHover && !this.supportsTouch) this.$clip.bind(this.events.start, this.funcMovePause).bind(this.events.end, this.funcMoveResume);
                else if (this.isAuto && this.o.pauseOnTouch && !this.o.pauseButton && this.supportsTouch) {
                    var d, f;
                    this.$clip.bind(this.events.start, function(a) {
                        g();
                        var c = a.originalEvent.touches[0];
                        d = b.isHorizontal ? c.pageX : c.pageY;
                        f = b.$clip[0]["scroll" + b.scrollPos];
                        a.stopPropagation();
                        a.preventDefault()
                    }).bind(this.events.move, function(a) {
                        a.stopPropagation();
                        a.preventDefault();
                        a = a.originalEvent.touches[0];
                        a = d - (b.isHorizontal ? a.pageX : a.pageY) + f;
                        if (a < 0) a = 0;
                        else if (a > b.posMax) a = b.posMax;
                        b.$clip[0]["scroll" + b.scrollPos] = a;
                        b.funcMovePause();
                        b.paused = true
                    })
                } else this.o.pauseButton && (this.$btnPause = c(".simply-scroll-btn-pause", this.$container).bind("click", function(a) {
                    a.preventDefault();
                    g() ? c(this).addClass("active") : c(this).removeClass("active")
                }));
                this.funcMoveForward()
            } else this.$btnBack.addClass("simply-scroll-btn " + this.moveBackClass).bind(this.events.start, this.funcMoveBack).bind(this.events.end, this.funcMoveStop), this.$btnForward.addClass("simply-scroll-btn " + this.moveForwardClass).bind(this.events.start, this.funcMoveForward).bind(this.events.end, this.funcMoveStop), "end" == this.o.manualMode && (!this.isRTL ? this.$btnBack.addClass("disabled") : this.$btnForward.addClass("disabled"))
        },
        moveForward: function() {
            var a = this;
            this.movement = "forward";
            null !== this.trigger && this.$btnBack.removeClass("disabled");
            a.interval = setInterval(function() {
                a.$clip[0]["scroll" + a.scrollPos] < a.posMax - a.clipMax ? a.$clip[0]["scroll" + a.scrollPos] += a.o.speed : a.isLoop ? a.resetPos() : a.moveStop(a.movement)
            }, a.intervalDelay)
        },
        moveBack: function() {
            var a = this;
            this.movement = "back";
            null !== this.trigger && this.$btnForward.removeClass("disabled");
            a.interval = setInterval(function() {
                a.$clip[0]["scroll" + a.scrollPos] > a.posMin ? a.$clip[0]["scroll" + a.scrollPos] -= a.o.speed : a.isLoop ? a.resetPos() : a.moveStop(a.movement)
            }, a.intervalDelay)
        },
        movePause: function() {
            clearInterval(this.interval)
        },
        moveStop: function(a) {
            this.movePause();
            null !== this.trigger && ("undefined" !== typeof a && c(this.trigger).addClass("disabled"), this.trigger = null);
            this.isAuto && "bounce" == this.o.autoMode && ("forward" == a ? this.moveBack() : this.moveForward())
        },
        moveResume: function() {
            "forward" == this.movement ? this.moveForward() : this.moveBack()
        },
        resetPos: function() {
            this.$clip[0]["scroll" + this.scrollPos] = this.resetPosition
        }
    })
})(jQuery, window);;
$(function() {
    $("#feedbackBox-scroller").simplyScroll({
        orientation: 'vertical',
        customClass: 'feedbackBox-container',
        auto: true,
        autoMode: 'loop',
        frameRate: 20,
        speed: 1
    });
});