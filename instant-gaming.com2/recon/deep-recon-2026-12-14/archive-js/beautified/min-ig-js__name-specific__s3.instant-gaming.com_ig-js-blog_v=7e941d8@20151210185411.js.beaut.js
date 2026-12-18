(function(f, b, g) {
    var a = /\+/g;

    function e(h) {
        return h
    }

    function c(h) {
        return decodeURIComponent(h.replace(a, " "))
    }
    var d = f.cookie = function(p, o, u) {
        if (o !== g) {
            u = f.extend({}, d.defaults, u);
            if (o === null) {
                u.expires = -1
            }
            if (typeof u.expires === "number") {
                var q = u.expires,
                    s = u.expires = new Date();
                s.setDate(s.getDate() + q)
            }
            o = d.json ? JSON.stringify(o) : String(o);
            return (b.cookie = [encodeURIComponent(p), "=", d.raw ? o : encodeURIComponent(o), u.expires ? "; expires=" + u.expires.toUTCString() : "", u.path ? "; path=" + u.path : "", u.domain ? "; domain=" + u.domain : "", u.secure ? "; secure" : ""].join(""))
        }
        var h = d.raw ? e : c;
        var r = b.cookie.split("; ");
        for (var n = 0, k = r.length; n < k; n++) {
            var m = r[n].split("=");
            if (h(m.shift()) === p) {
                var j = h(m.join("="));
                return d.json ? JSON.parse(j) : j
            }
        }
        return null
    };
    d.defaults = {};
    f.removeCookie = function(i, h) {
        if (f.cookie(i) !== null) {
            f.cookie(i, null, h);
            return true
        }
        return false
    }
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
            "	": "\\t",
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
(function(a, x, i, u) {
    var k = i("html"),
        g = i(a),
        e = i(x),
        j = i.fancybox = function() {
            j.open.apply(this, arguments)
        },
        o = navigator.userAgent.match(/msie/i),
        d = null,
        A = x.createTouch !== u,
        y = function(b) {
            return b && b.hasOwnProperty && b instanceof i
        },
        c = function(b) {
            return b && "string" === i.type(b)
        },
        z = function(b) {
            return c(b) && 0 < b.indexOf("%")
        },
        h = function(b, l) {
            var f = parseInt(b, 10) || 0;
            l && z(b) && (f *= j.getViewport()[l] / 100);
            return Math.ceil(f)
        },
        m = function(l, f) {
            return h(l, f) + "px"
        };
    i.extend(j, {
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
            autoCenter: !A,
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
            playSpeed: 3000,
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
                iframe: '<iframe id="fancybox-frame{rnd}" name="fancybox-frame{rnd}" class="fancybox-iframe" frameborder="0" vspace="0" hspace="0" webkitAllowFullScreen mozallowfullscreen allowFullScreen' + (o ? ' allowtransparency="true"' : "") + "></iframe>",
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
            onCancel: i.noop,
            beforeLoad: i.noop,
            afterLoad: i.noop,
            beforeShow: i.noop,
            afterShow: i.noop,
            beforeChange: i.noop,
            beforeClose: i.noop,
            afterClose: i.noop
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
        open: function(b, f) {
            if (b && (i.isPlainObject(f) || (f = {}), !1 !== j.close(!0))) {
                return i.isArray(b) || (b = y(b) ? i(b).get() : [b]), i.each(b, function(v, w) {
                    var q = {},
                        t, s, r, n, p;
                    "object" === i.type(w) && (w.nodeType && (w = i(w)), y(w) ? (q = {
                        href: w.data("fancybox-href") || w.attr("href"),
                        title: w.data("fancybox-title") || w.attr("title"),
                        isDom: !0,
                        element: w
                    }, i.metadata && i.extend(!0, q, w.metadata())) : q = w);
                    t = f.href || q.href || (c(w) ? w : null);
                    s = f.title !== u ? f.title : q.title || "";
                    n = (r = f.content || q.content) ? "html" : f.type || q.type;
                    !n && q.isDom && (n = w.data("fancybox-type"), n || (n = (n = w.prop("class").match(/fancybox\.(\w+)/)) ? n[1] : null));
                    c(t) && (n || (j.isImage(t) ? n = "image" : j.isSWF(t) ? n = "swf" : "#" === t.charAt(0) ? n = "inline" : c(w) && (n = "html", r = w)), "ajax" === n && (p = t.split(/\s+/, 2), t = p.shift(), p = p.shift()));
                    r || ("inline" === n ? t ? r = i(c(t) ? t.replace(/.*(?=#[^\s]+$)/, "") : t) : q.isDom && (r = w) : "html" === n ? r = t : !n && (!t && q.isDom) && (n = "inline", r = w));
                    i.extend(q, {
                        href: t,
                        type: n,
                        content: r,
                        title: s,
                        selector: p
                    });
                    b[v] = q
                }), j.opts = i.extend(!0, {}, j.defaults, f), f.keys !== u && (j.opts.keys = f.keys ? i.extend({}, j.defaults.keys, f.keys) : !1), j.group = b, j._start(j.opts.index)
            }
        },
        cancel: function() {
            var b = j.coming;
            b && !1 !== j.trigger("onCancel") && (j.hideLoading(), j.ajaxLoad && j.ajaxLoad.abort(), j.ajaxLoad = null, j.imgPreload && (j.imgPreload.onload = j.imgPreload.onerror = null), b.wrap && b.wrap.stop(!0, !0).trigger("onReset").remove(), j.coming = null, j.current || j._afterZoomOut(b))
        },
        close: function(b) {
            j.cancel();
            !1 !== j.trigger("beforeClose") && (j.unbindEvents(), j.isActive && (!j.isOpen || !0 === b ? (i(".fancybox-wrap").stop(!0).trigger("onReset").remove(), j._afterZoomOut()) : (j.isOpen = j.isOpened = !1, j.isClosing = !0, i(".fancybox-item, .fancybox-nav").remove(), j.wrap.stop(!0, !0).removeClass("fancybox-opened"), j.transitions[j.current.closeMethod]())))
        },
        play: function(b) {
            var l = function() {
                    clearTimeout(j.player.timer)
                },
                f = function() {
                    l();
                    j.current && j.player.isActive && (j.player.timer = setTimeout(j.next, j.current.playSpeed))
                },
                n = function() {
                    l();
                    e.unbind(".player");
                    j.player.isActive = !1;
                    j.trigger("onPlayEnd")
                };
            if (!0 === b || !j.player.isActive && !1 !== b) {
                if (j.current && (j.current.loop || j.current.index < j.group.length - 1)) {
                    j.player.isActive = !0, e.bind({
                        "onCancel.player beforeClose.player": n,
                        "onUpdate.player": f,
                        "beforeLoad.player": l
                    }), f(), j.trigger("onPlayStart")
                }
            } else {
                n()
            }
        },
        next: function(b) {
            var f = j.current;
            f && (c(b) || (b = f.direction.next), j.jumpto(f.index + 1, b, "next"))
        },
        prev: function(b) {
            var f = j.current;
            f && (c(b) || (b = f.direction.prev), j.jumpto(f.index - 1, b, "prev"))
        },
        jumpto: function(b, l, f) {
            var n = j.current;
            n && (b = h(b), j.direction = l || n.direction[b >= n.index ? "next" : "prev"], j.router = f || "jumpto", n.loop && (0 > b && (b = n.group.length + b % n.group.length), b %= n.group.length), n.group[b] !== u && (j.cancel(), j._start(b)))
        },
        reposition: function(b, n) {
            var l = j.current,
                p = l ? l.wrap : null,
                f;
            p && (f = j._getPosition(n), b && "scroll" === b.type ? (delete f.position, p.stop(!0, !0).animate(f, 200)) : (p.css(f), l.pos = i.extend({}, l.dim, f)))
        },
        update: function(b) {
            var l = b && b.type,
                f = !l || "orientationchange" === l;
            f && (clearTimeout(d), d = null);
            j.isOpen && !d && (d = setTimeout(function() {
                var n = j.current;
                n && !j.isClosing && (j.wrap.removeClass("fancybox-tmp"), (f || "load" === l || "resize" === l && n.autoResize) && j._setDimension(), "scroll" === l && n.canShrink || j.reposition(b), j.trigger("onUpdate"), d = null)
            }, f && !A ? 0 : 300))
        },
        toggle: function(b) {
            j.isOpen && (j.current.fitToView = "boolean" === i.type(b) ? b : !j.current.fitToView, A && (j.wrap.removeAttr("style").addClass("fancybox-tmp"), j.trigger("onUpdate")), j.update())
        },
        hideLoading: function() {
            e.unbind(".loading");
            i("#fancybox-loading").remove()
        },
        showLoading: function() {
            var b, f;
            j.hideLoading();
            b = i('<div id="fancybox-loading"><div></div></div>').click(j.cancel).appendTo("body");
            e.bind("keydown.loading", function(l) {
                if (27 === (l.which || l.keyCode)) {
                    l.preventDefault(), j.cancel()
                }
            });
            j.defaults.fixed || (f = j.getViewport(), b.css({
                position: "absolute",
                top: 0.5 * f.h + f.y,
                left: 0.5 * f.w + f.x
            }))
        },
        getViewport: function() {
            var b = j.current && j.current.locked || !1,
                f = {
                    x: g.scrollLeft(),
                    y: g.scrollTop()
                };
            b ? (f.w = b[0].clientWidth, f.h = b[0].clientHeight) : (f.w = A && a.innerWidth ? a.innerWidth : g.width(), f.h = A && a.innerHeight ? a.innerHeight : g.height());
            return f
        },
        unbindEvents: function() {
            j.wrap && y(j.wrap) && j.wrap.unbind(".fb");
            e.unbind(".fb");
            g.unbind(".fb")
        },
        bindEvents: function() {
            var b = j.current,
                f;
            b && (g.bind("orientationchange.fb" + (A ? "" : " resize.fb") + (b.autoCenter && !b.locked ? " scroll.fb" : ""), j.update), (f = b.keys) && e.bind("keydown.fb", function(n) {
                var p = n.which || n.keyCode,
                    l = n.target || n.srcElement;
                if (27 === p && j.coming) {
                    return !1
                }!n.ctrlKey && (!n.altKey && !n.shiftKey && !n.metaKey && (!l || !l.type && !i(l).is("[contenteditable]"))) && i.each(f, function(r, q) {
                    if (1 < b.group.length && q[p] !== u) {
                        return j[r](q[p]), n.preventDefault(), !1
                    }
                    if (-1 < i.inArray(p, q)) {
                        return j[r](), n.preventDefault(), !1
                    }
                })
            }), i.fn.mousewheel && b.mouseWheel && j.wrap.bind("mousewheel.fb", function(r, s, l, q) {
                for (var p = i(r.target || null), n = !1; p.length && !n && !p.is(".fancybox-skin") && !p.is(".fancybox-wrap");) {
                    n = p[0] && !(p[0].style.overflow && "hidden" === p[0].style.overflow) && (p[0].clientWidth && p[0].scrollWidth > p[0].clientWidth || p[0].clientHeight && p[0].scrollHeight > p[0].clientHeight), p = i(p).parent()
                }
                if (0 !== s && !n && 1 < j.group.length && !b.canShrink) {
                    if (0 < q || 0 < l) {
                        j.prev(0 < q ? "down" : "left")
                    } else {
                        if (0 > q || 0 > l) {
                            j.next(0 > q ? "up" : "right")
                        }
                    }
                    r.preventDefault()
                }
            }))
        },
        trigger: function(b, l) {
            var f, n = l || j.coming || j.current;
            if (n) {
                i.isFunction(n[b]) && (f = n[b].apply(n, Array.prototype.slice.call(arguments, 1)));
                if (!1 === f) {
                    return !1
                }
                n.helpers && i.each(n.helpers, function(q, p) {
                    if (p && j.helpers[q] && i.isFunction(j.helpers[q][b])) {
                        j.helpers[q][b](i.extend(!0, {}, j.helpers[q].defaults, p), n)
                    }
                });
                e.trigger(b)
            }
        },
        isImage: function(b) {
            return c(b) && b.match(/(^data:image\/.*,)|(\.(jp(e|g|eg)|gif|png|bmp|webp|svg)((\?|#).*)?$)/i)
        },
        isSWF: function(b) {
            return c(b) && b.match(/\.(swf)((\?|#).*)?$/i)
        },
        _start: function(b) {
            var l = {},
                f, n;
            b = h(b);
            f = j.group[b] || null;
            if (!f) {
                return !1
            }
            l = i.extend(!0, {}, j.opts, f);
            f = l.margin;
            n = l.padding;
            "number" === i.type(f) && (l.margin = [f, f, f, f]);
            "number" === i.type(n) && (l.padding = [n, n, n, n]);
            l.modal && i.extend(!0, l, {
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
            l.autoSize && (l.autoWidth = l.autoHeight = !0);
            "auto" === l.width && (l.autoWidth = !0);
            "auto" === l.height && (l.autoHeight = !0);
            l.group = j.group;
            l.index = b;
            j.coming = l;
            if (!1 === j.trigger("beforeLoad")) {
                j.coming = null
            } else {
                n = l.type;
                f = l.href;
                if (!n) {
                    return j.coming = null, j.current && j.router && "jumpto" !== j.router ? (j.current.index = b, j[j.router](j.direction)) : !1
                }
                j.isActive = !0;
                if ("image" === n || "swf" === n) {
                    l.autoHeight = l.autoWidth = !1, l.scrolling = "visible"
                }
                "image" === n && (l.aspectRatio = !0);
                "iframe" === n && A && (l.scrolling = "scroll");
                l.wrap = i(l.tpl.wrap).addClass("fancybox-" + (A ? "mobile" : "desktop") + " fancybox-type-" + n + " fancybox-tmp " + l.wrapCSS).appendTo(l.parent || "body");
                i.extend(l, {
                    skin: i(".fancybox-skin", l.wrap),
                    outer: i(".fancybox-outer", l.wrap),
                    inner: i(".fancybox-inner", l.wrap)
                });
                i.each(["Top", "Right", "Bottom", "Left"], function(q, p) {
                    l.skin.css("padding" + p, m(l.padding[q]))
                });
                j.trigger("onReady");
                if ("inline" === n || "html" === n) {
                    if (!l.content || !l.content.length) {
                        return j._error("content")
                    }
                } else {
                    if (!f) {
                        return j._error("href")
                    }
                }
                "image" === n ? j._loadImage() : "ajax" === n ? j._loadAjax() : "iframe" === n ? j._loadIframe() : j._afterLoad()
            }
        },
        _error: function(b) {
            i.extend(j.coming, {
                type: "html",
                autoWidth: !0,
                autoHeight: !0,
                minWidth: 0,
                minHeight: 0,
                scrolling: "no",
                hasError: b,
                content: j.coming.tpl.error
            });
            j._afterLoad()
        },
        _loadImage: function() {
            var b = j.imgPreload = new Image;
            b.onload = function() {
                this.onload = this.onerror = null;
                j.coming.width = this.width / j.opts.pixelRatio;
                j.coming.height = this.height / j.opts.pixelRatio;
                j._afterLoad()
            };
            b.onerror = function() {
                this.onload = this.onerror = null;
                j._error("image")
            };
            b.src = j.coming.href;
            !0 !== b.complete && j.showLoading()
        },
        _loadAjax: function() {
            var b = j.coming;
            j.showLoading();
            j.ajaxLoad = i.ajax(i.extend({}, b.ajax, {
                url: b.href,
                error: function(f, l) {
                    j.coming && "abort" !== l ? j._error("ajax", f) : j.hideLoading()
                },
                success: function(l, f) {
                    "success" === f && (b.content = l, j._afterLoad())
                }
            }))
        },
        _loadIframe: function() {
            var b = j.coming,
                f = i(b.tpl.iframe.replace(/\{rnd\}/g, (new Date).getTime())).attr("scrolling", A ? "auto" : b.iframe.scrolling).attr("src", b.href);
            i(b.wrap).bind("onReset", function() {
                try {
                    i(this).find("iframe").hide().attr("src", "//about:blank").end().empty()
                } catch (l) {}
            });
            b.iframe.preload && (j.showLoading(), f.one("load", function() {
                i(this).data("ready", 1);
                A || i(this).bind("load.fb", j.update);
                i(this).parents(".fancybox-wrap").width("100%").removeClass("fancybox-tmp").show();
                j._afterLoad()
            }));
            b.content = f.appendTo(b.inner);
            b.iframe.preload || j._afterLoad()
        },
        _preloadImages: function() {
            var b = j.group,
                q = j.current,
                p = b.length,
                r = q.preload ? Math.min(q.preload, p - 1) : 0,
                n, l;
            for (l = 1; l <= r; l += 1) {
                n = b[(q.index + l) % p], "image" === n.type && n.href && ((new Image).src = n.href)
            }
        },
        _afterLoad: function() {
            var b = j.coming,
                q = j.current,
                p, r, f, n, l;
            j.hideLoading();
            if (b && !1 !== j.isActive) {
                if (!1 === j.trigger("afterLoad", b, q)) {
                    b.wrap.stop(!0).trigger("onReset").remove(), j.coming = null
                } else {
                    q && (j.trigger("beforeChange", q), q.wrap.stop(!0).removeClass("fancybox-opened").find(".fancybox-item, .fancybox-nav").remove());
                    j.unbindEvents();
                    p = b.content;
                    r = b.type;
                    f = b.scrolling;
                    i.extend(j, {
                        wrap: b.wrap,
                        skin: b.skin,
                        outer: b.outer,
                        inner: b.inner,
                        current: b,
                        previous: q
                    });
                    n = b.href;
                    switch (r) {
                        case "inline":
                        case "ajax":
                        case "html":
                            b.selector ? p = i("<div>").html(p).find(b.selector) : y(p) && (p.data("fancybox-placeholder") || p.data("fancybox-placeholder", i('<div class="fancybox-placeholder"></div>').insertAfter(p).hide()), p = p.show().detach(), b.wrap.bind("onReset", function() {
                                i(this).find(p).length && p.hide().replaceAll(p.data("fancybox-placeholder")).data("fancybox-placeholder", !1)
                            }));
                            break;
                        case "image":
                            p = b.tpl.image.replace("{href}", n);
                            break;
                        case "swf":
                            p = '<object id="fancybox-swf" classid="clsid:D27CDB6E-AE6D-11cf-96B8-444553540000" width="100%" height="100%"><param name="movie" value="' + n + '"></param>', l = "", i.each(b.swf, function(t, s) {
                                p += '<param name="' + t + '" value="' + s + '"></param>';
                                l += " " + t + '="' + s + '"'
                            }), p += '<embed src="' + n + '" type="application/x-shockwave-flash" width="100%" height="100%"' + l + "></embed></object>"
                    }(!y(p) || !p.parent().is(b.inner)) && b.inner.append(p);
                    j.trigger("beforeShow");
                    b.inner.css("overflow", "yes" === f ? "scroll" : "no" === f ? "hidden" : f);
                    j._setDimension();
                    j.reposition();
                    j.isOpen = !1;
                    j.coming = null;
                    j.bindEvents();
                    if (j.isOpened) {
                        if (q.prevMethod) {
                            j.transitions[q.prevMethod]()
                        }
                    } else {
                        i(".fancybox-wrap").not(b.wrap).stop(!0).trigger("onReset").remove()
                    }
                    j.transitions[j.isOpened ? b.nextMethod : b.openMethod]();
                    j._preloadImages()
                }
            }
        },
        _setDimension: function() {
            var ad = j.getViewport(),
                ab = 0,
                aa = !1,
                ac = !1,
                aa = j.wrap,
                W = j.skin,
                Z = j.inner,
                Y = j.current,
                ac = Y.width,
                X = Y.height,
                V = Y.minWidth,
                K = Y.minHeight,
                U = Y.maxWidth,
                T = Y.maxHeight,
                N = Y.scrolling,
                R = Y.scrollOutside ? Y.scrollbarWidth : 0,
                l = Y.margin,
                f = h(l[1] + l[3]),
                P = h(l[0] + l[2]),
                I, b, L, O, S, J, Q, M, w;
            aa.add(W).add(Z).width("auto").height("auto").removeClass("fancybox-tmp");
            l = h(W.outerWidth(!0) - W.width());
            I = h(W.outerHeight(!0) - W.height());
            b = f + l;
            L = P + I;
            O = z(ac) ? (ad.w - b) * h(ac) / 100 : ac;
            S = z(X) ? (ad.h - L) * h(X) / 100 : X;
            if ("iframe" === Y.type) {
                if (w = Y.content, Y.autoHeight && 1 === w.data("ready")) {
                    try {
                        w[0].contentWindow.document.location && (Z.width(O).height(9999), J = w.contents().find("body"), R && J.css("overflow-x", "hidden"), S = J.outerHeight(!0))
                    } catch (E) {}
                }
            } else {
                if (Y.autoWidth || Y.autoHeight) {
                    Z.addClass("fancybox-tmp"), Y.autoWidth || Z.width(O), Y.autoHeight || Z.height(S), Y.autoWidth && (O = Z.width()), Y.autoHeight && (S = Z.height()), Z.removeClass("fancybox-tmp")
                }
            }
            ac = h(O);
            X = h(S);
            M = O / S;
            V = h(z(V) ? h(V, "w") - b : V);
            U = h(z(U) ? h(U, "w") - b : U);
            K = h(z(K) ? h(K, "h") - L : K);
            T = h(z(T) ? h(T, "h") - L : T);
            J = U;
            Q = T;
            Y.fitToView && (U = Math.min(ad.w - b, U), T = Math.min(ad.h - L, T));
            b = ad.w - f;
            P = ad.h - P;
            Y.aspectRatio ? (ac > U && (ac = U, X = h(ac / M)), X > T && (X = T, ac = h(X * M)), ac < V && (ac = V, X = h(ac / M)), X < K && (X = K, ac = h(X * M))) : (ac = Math.max(V, Math.min(ac, U)), Y.autoHeight && "iframe" !== Y.type && (Z.width(ac), X = Z.height()), X = Math.max(K, Math.min(X, T)));
            if (Y.fitToView) {
                if (Z.width(ac).height(X), aa.width(ac + l), ad = aa.width(), f = aa.height(), Y.aspectRatio) {
                    for (;
                        (ad > b || f > P) && (ac > V && X > K) && !(19 < ab++);) {
                        X = Math.max(K, Math.min(T, X - 10)), ac = h(X * M), ac < V && (ac = V, X = h(ac / M)), ac > U && (ac = U, X = h(ac / M)), Z.width(ac).height(X), aa.width(ac + l), ad = aa.width(), f = aa.height()
                    }
                } else {
                    ac = Math.max(V, Math.min(ac, ac - (ad - b))), X = Math.max(K, Math.min(X, X - (f - P)))
                }
            }
            R && ("auto" === N && X < S && ac + l + R < b) && (ac += R);
            Z.width(ac).height(X);
            aa.width(ac + l);
            ad = aa.width();
            f = aa.height();
            aa = (ad > b || f > P) && ac > V && X > K;
            ac = Y.aspectRatio ? ac < J && X < Q && ac < O && X < S : (ac < J || X < Q) && (ac < O || X < S);
            i.extend(Y, {
                dim: {
                    width: m(ad),
                    height: m(f)
                },
                origWidth: O,
                origHeight: S,
                canShrink: aa,
                canExpand: ac,
                wPadding: l,
                hPadding: I,
                wrapSpace: f - W.outerHeight(!0),
                skinSpace: W.height() - X
            });
            !w && (Y.autoHeight && X > K && X < T && !ac) && Z.height("auto")
        },
        _getPosition: function(b) {
            var q = j.current,
                p = j.getViewport(),
                r = q.margin,
                n = j.wrap.width() + r[1] + r[3],
                l = j.wrap.height() + r[0] + r[2],
                r = {
                    position: "absolute",
                    top: r[0],
                    left: r[3]
                };
            q.autoCenter && q.fixed && !b && l <= p.h && n <= p.w ? r.position = "fixed" : q.locked || (r.top += p.y, r.left += p.x);
            r.top = m(Math.max(r.top, r.top + (p.h - l) * q.topRatio));
            r.left = m(Math.max(r.left, r.left + (p.w - n) * q.leftRatio));
            return r
        },
        _afterZoomIn: function() {
            var b = j.current;
            b && (j.isOpen = j.isOpened = !0, j.wrap.css("overflow", "visible").addClass("fancybox-opened"), j.update(), (b.closeClick || b.nextClick && 1 < j.group.length) && j.inner.css("cursor", "pointer").bind("click.fb", function(f) {
                !i(f.target).is("a") && !i(f.target).parent().is("a") && (f.preventDefault(), j[b.closeClick ? "close" : "next"]())
            }), b.closeBtn && i(b.tpl.closeBtn).appendTo(j.skin).bind("click.fb", function(f) {
                f.preventDefault();
                j.close()
            }), b.arrows && 1 < j.group.length && ((b.loop || 0 < b.index) && i(b.tpl.prev).appendTo(j.outer).bind("click.fb", j.prev), (b.loop || b.index < j.group.length - 1) && i(b.tpl.next).appendTo(j.outer).bind("click.fb", j.next)), j.trigger("afterShow"), !b.loop && b.index === b.group.length - 1 ? j.play(!1) : j.opts.autoPlay && !j.player.isActive && (j.opts.autoPlay = !1, j.play()))
        },
        _afterZoomOut: function(b) {
            b = b || j.current;
            i(".fancybox-wrap").trigger("onReset").remove();
            i.extend(j, {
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
            j.trigger("afterClose", b)
        }
    });
    j.transitions = {
        getOrigPosition: function() {
            var v = j.current,
                s = v.element,
                r = v.orig,
                t = {},
                q = 50,
                p = 50,
                n = v.hPadding,
                l = v.wPadding,
                b = j.getViewport();
            !r && (v.isDom && s.is(":visible")) && (r = s.find("img:first"), r.length || (r = s));
            y(r) ? (t = r.offset(), r.is("img") && (q = r.outerWidth(), p = r.outerHeight())) : (t.top = b.y + (b.h - p) * v.topRatio, t.left = b.x + (b.w - q) * v.leftRatio);
            if ("fixed" === j.wrap.css("position") || v.locked) {
                t.top -= b.y, t.left -= b.x
            }
            return t = {
                top: m(t.top - n * v.topRatio),
                left: m(t.left - l * v.leftRatio),
                width: m(q + l),
                height: m(p + n)
            }
        },
        step: function(b, r) {
            var q, s, p = r.prop;
            s = j.current;
            var n = s.wrapSpace,
                l = s.skinSpace;
            if ("width" === p || "height" === p) {
                q = r.end === r.start ? 1 : (b - r.start) / (r.end - r.start), j.isClosing && (q = 1 - q), s = "width" === p ? s.wPadding : s.hPadding, s = b - s, j.skin[p](h("width" === p ? s : s - n * q)), j.inner[p](h("width" === p ? s : s - n * q - l * q))
            }
        },
        zoomIn: function() {
            var b = j.current,
                n = b.pos,
                l = b.openEffect,
                p = "elastic" === l,
                f = i.extend({
                    opacity: 1
                }, n);
            delete f.position;
            p ? (n = this.getOrigPosition(), b.openOpacity && (n.opacity = 0.1)) : "fade" === l && (n.opacity = 0.1);
            j.wrap.css(n).animate(f, {
                duration: "none" === l ? 0 : b.openSpeed,
                easing: b.openEasing,
                step: p ? this.step : null,
                complete: j._afterZoomIn
            })
        },
        zoomOut: function() {
            var b = j.current,
                l = b.closeEffect,
                f = "elastic" === l,
                n = {
                    opacity: 0.1
                };
            f && (n = this.getOrigPosition(), b.closeOpacity && (n.opacity = 0.1));
            j.wrap.animate(n, {
                duration: "none" === l ? 0 : b.closeSpeed,
                easing: b.closeEasing,
                step: f ? this.step : null,
                complete: j._afterZoomOut
            })
        },
        changeIn: function() {
            var b = j.current,
                q = b.nextEffect,
                p = b.pos,
                r = {
                    opacity: 1
                },
                n = j.direction,
                l;
            p.opacity = 0.1;
            "elastic" === q && (l = "down" === n || "up" === n ? "top" : "left", "down" === n || "right" === n ? (p[l] = m(h(p[l]) - 200), r[l] = "+=200px") : (p[l] = m(h(p[l]) + 200), r[l] = "-=200px"));
            "none" === q ? j._afterZoomIn() : j.wrap.css(p).animate(r, {
                duration: b.nextSpeed,
                easing: b.nextEasing,
                complete: j._afterZoomIn
            })
        },
        changeOut: function() {
            var b = j.previous,
                l = b.prevEffect,
                f = {
                    opacity: 0.1
                },
                n = j.direction;
            "elastic" === l && (f["down" === n || "up" === n ? "top" : "left"] = ("up" === n || "left" === n ? "-" : "+") + "=200px");
            b.wrap.animate(f, {
                duration: "none" === l ? 0 : b.prevSpeed,
                easing: b.prevEasing,
                complete: function() {
                    i(this).trigger("onReset").remove()
                }
            })
        }
    };
    j.helpers.overlay = {
        defaults: {
            closeClick: !0,
            speedOut: 200,
            showEarly: !0,
            css: {},
            locked: !A,
            fixed: !0
        },
        overlay: null,
        fixed: !1,
        el: i("html"),
        create: function(b) {
            b = i.extend({}, this.defaults, b);
            this.overlay && this.close();
            this.overlay = i('<div class="fancybox-overlay"></div>').appendTo(j.coming ? j.coming.parent : b.parent);
            this.fixed = !1;
            b.fixed && j.defaults.fixed && (this.overlay.addClass("fancybox-overlay-fixed"), this.fixed = !0)
        },
        open: function(b) {
            var f = this;
            b = i.extend({}, this.defaults, b);
            this.overlay ? this.overlay.unbind(".overlay").width("auto").height("auto") : this.create(b);
            this.fixed || (g.bind("resize.overlay", i.proxy(this.update, this)), this.update());
            b.closeClick && this.overlay.bind("click.overlay", function(l) {
                if (i(l.target).hasClass("fancybox-overlay")) {
                    return j.isActive ? j.close() : f.close(), !1
                }
            });
            this.overlay.css(b.css).show()
        },
        close: function() {
            var l, f;
            g.unbind("resize.overlay");
            this.el.hasClass("fancybox-lock") && (i(".fancybox-margin").removeClass("fancybox-margin"), l = g.scrollTop(), f = g.scrollLeft(), this.el.removeClass("fancybox-lock"), g.scrollTop(l).scrollLeft(f));
            i(".fancybox-overlay").remove().hide();
            i.extend(this, {
                overlay: null,
                fixed: !1
            })
        },
        update: function() {
            var l = "100%",
                f;
            this.overlay.width(l).height("100%");
            o ? (f = Math.max(x.documentElement.offsetWidth, x.body.offsetWidth), e.width() > f && (l = e.width())) : e.width() > g.width() && (l = e.width());
            this.overlay.width(l).height(e.height())
        },
        onReady: function(l, f) {
            var n = this.overlay;
            i(".fancybox-overlay").stop(!0, !0);
            n || this.create(l);
            l.locked && (this.fixed && f.fixed) && (n || (this.margin = e.height() > g.height() ? i("html").css("margin-right").replace("px", "") : !1), f.locked = this.overlay.append(f.wrap), f.fixed = !1);
            !0 === l.showEarly && this.beforeShow.apply(this, arguments)
        },
        beforeShow: function(l, f) {
            var n, p;
            f.locked && (!1 !== this.margin && (i("*").filter(function() {
                return "fixed" === i(this).css("position") && !i(this).hasClass("fancybox-overlay") && !i(this).hasClass("fancybox-wrap")
            }).addClass("fancybox-margin"), this.el.addClass("fancybox-margin")), n = g.scrollTop(), p = g.scrollLeft(), this.el.addClass("fancybox-lock"), g.scrollTop(n).scrollLeft(p));
            this.open(l)
        },
        onUpdate: function() {
            this.fixed || this.update()
        },
        afterClose: function(b) {
            this.overlay && !j.coming && this.overlay.fadeOut(b.speedOut, i.proxy(this.close, this))
        }
    };
    j.helpers.title = {
        defaults: {
            type: "float",
            position: "bottom"
        },
        beforeShow: function(b) {
            var l = j.current,
                f = l.title,
                n = b.type;
            i.isFunction(f) && (f = f.call(l.element, l));
            if (c(f) && "" !== i.trim(f)) {
                l = i('<div class="fancybox-title fancybox-title-' + n + '-wrap">' + f + "</div>");
                switch (n) {
                    case "inside":
                        n = j.skin;
                        break;
                    case "outside":
                        n = j.wrap;
                        break;
                    case "over":
                        n = j.inner;
                        break;
                    default:
                        n = j.skin, l.appendTo("body"), o && l.width(l.width()), l.wrapInner('<span class="child"></span>'), j.current.margin[2] += Math.abs(h(l.css("margin-bottom")))
                }
                l["top" === b.position ? "prependTo" : "appendTo"](n)
            }
        }
    };
    i.fn.fancybox = function(b) {
        var n, l = i(this),
            p = this.selector || "",
            f = function(v) {
                var t = i(this).blur(),
                    s = n,
                    r, q;
                !v.ctrlKey && (!v.altKey && !v.shiftKey && !v.metaKey) && !t.is(".fancybox-wrap") && (r = b.groupAttr || "data-fancybox-group", q = t.attr(r), q || (r = "rel", q = t.get(0)[r]), q && ("" !== q && "nofollow" !== q) && (t = p.length ? i(p) : l, t = t.filter("[" + r + '="' + q + '"]'), s = t.index(this)), b.index = s, !1 !== j.open(t, b) && v.preventDefault())
            };
        b = b || {};
        n = b.index || 0;
        !p || !1 === b.live ? l.unbind("click.fb-start").bind("click.fb-start", f) : e.undelegate(p, "click.fb-start").delegate(p + ":not('.fancybox-item, .fancybox-nav')", "click.fb-start", f);
        this.filter("[data-fancybox-start=1]").trigger("click");
        return this
    };
    e.ready(function() {
        var b, l;
        i.scrollbarWidth === u && (i.scrollbarWidth = function() {
            var p = i('<div style="width:50px;height:50px;overflow:auto"><div/></div>').appendTo("body"),
                n = p.children(),
                n = n.innerWidth() - n.height(99).innerWidth();
            p.remove();
            return n
        });
        if (i.support.fixedPosition === u) {
            b = i.support;
            l = i('<div style="position:fixed;top:20px;"></div>').appendTo("body");
            var f = 20 === l[0].offsetTop || 15 === l[0].offsetTop;
            l.remove();
            b.fixedPosition = f
        }
        i.extend(j.defaults, {
            scrollbarWidth: i.scrollbarWidth(),
            fixed: i.support.fixedPosition,
            parent: i("body")
        });
        b = i(a).width();
        k.addClass("fancybox-lock-test");
        l = i(a).width();
        k.removeClass("fancybox-lock-test");
        i("<style type='text/css'>.fancybox-margin{margin-right:" + (l - b) + "px;}</style>").appendTo("head")
    })
})(window, document, jQuery);
$(document).ready(function() {
    $("#ig-language-selected").click(function() {
        $("#ig-languages-flags").toggle();
        return false
    });
    $(document).click(function() {
        $("#ig-languages-flags").hide()
    });
    $("#ig-currency-selected").click(function() {
        $("#ig-currencies").toggle();
        return false
    });
    $(document).click(function() {
        $("#ig-languages-flags").hide();
        $("#ig-currencies").hide()
    });
    $(document).on("change", "#xl-products-country-select", function() {
        if ($(this).val() != "") {
            window.location.href = window.location.href.split("?")[0] + "?force_psn_geo=" + $(this).val()
        }
    })
});
! function(a) {
    var b = function(d, c) {
        this.$element = a(d);
        this.options = a.extend(true, {}, a.fn.typeahead.defaults, c);
        this.$menu = a(this.options.menu).appendTo("body");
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
            var e = this.options.ajax;
            if (typeof e === "string") {
                this.ajax = a.extend({}, a.fn.typeahead.defaults.ajax, {
                    url: e
                })
            } else {
                this.ajax = a.extend({}, a.fn.typeahead.defaults.ajax, e)
            }
            if (!this.ajax.url) {
                this.ajax = null
            }
        }
        this.listen()
    };
    b.prototype = {
        constructor: b,
        eventSupported: function(c) {
            var d = (c in this.$element);
            if (!d) {
                this.$element.setAttribute(c, "return;");
                d = typeof this.$element[c] === "function"
            }
            return d
        },
        ajaxer: function() {
            var c = this,
                d = c.$element.val();
            if (d === c.query) {
                return c
            }
            c.query = d;
            if (c.ajax.timerId) {
                clearTimeout(c.ajax.timerId);
                c.ajax.timerId = null
            }
            if (!d || d.length < c.ajax.triggerLength) {
                if (c.ajax.xhr) {
                    c.ajax.xhr.abort();
                    c.ajax.xhr = null;
                    c.ajaxToggleLoadClass(false)
                }
                return c.shown ? c.hide() : c
            }
            c.ajax.timerId = setTimeout(function() {
                a.proxy(c.ajaxExecute(d), c)
            }, c.ajax.timeout);
            return c
        },
        ajaxExecute: function(d) {
            this.ajaxToggleLoadClass(true);
            if (this.ajax.xhr) {
                this.ajax.xhr.abort()
            }
            var e = this.ajax.preDispatch ? this.ajax.preDispatch(d) : {
                query: d
            };
            var c = (this.ajax.method === "post") ? a.post : a.get;
            this.ajax.xhr = c(this.ajax.url, e, a.proxy(this.ajaxLookup, this));
            this.ajax.timerId = null
        },
        ajaxLookup: function(d) {
            var c;
            this.ajaxToggleLoadClass(false);
            if (this.ajax.preProcess) {
                d = this.ajax.preProcess(d)
            }
            this.ajax.data = d;
            c = this.grepper(this.ajax.data);
            if (!c || !c.length) {
                return this.shown ? this.hide() : this
            }
            this.ajax.xhr = null;
            return this.render(c.slice(0, this.options.items)).show()
        },
        ajaxToggleLoadClass: function(c) {
            if (!this.ajax.loadingClass) {
                return
            }
            this.$element.toggleClass(this.ajax.loadingClass, c)
        },
        lookup: function(e) {
            var d = this,
                c;
            if (d.ajax) {
                d.ajaxer()
            } else {
                d.query = d.$element.val();
                if (!d.query) {
                    return d.shown ? d.hide() : d
                }
                c = d.grepper(d.source);
                if (!c || !c.length) {
                    return d.shown ? d.hide() : d
                }
                return d.render(c.slice(0, d.options.items)).show()
            }
        },
        grepper: function(e) {
            var d = this,
                c;
            if (e && e.length && !e[0].hasOwnProperty(d.options.display)) {
                return null
            }
            c = a.grep(e, function(f) {
                return d.matcher(f[d.options.display], f)
            });
            return this.sorter(c)
        },
        matcher: function(c) {
            return ~c.toLowerCase().indexOf(this.query.toLowerCase())
        },
        sorter: function(e) {
            var h = this,
                f = [],
                d = [],
                c = [],
                g;
            while (g = e.shift()) {
                if (!g[h.options.display].toLowerCase().indexOf(this.query.toLowerCase())) {
                    f.push(g)
                } else {
                    if (~g[h.options.display].indexOf(this.query)) {
                        d.push(g)
                    } else {
                        c.push(g)
                    }
                }
            }
            return f.concat(d, c)
        },
        show: function() {
            var c = a.extend({}, this.$element.offset(), {
                height: this.$element[0].offsetHeight
            });
            this.$menu.css({
                top: c.top + c.height,
                left: c.left
            });
            this.$menu.show();
            this.shown = true;
            return this
        },
        hide: function() {
            this.$menu.hide();
            this.shown = false;
            return this
        },
        highlighter: function(c) {
            var d = this.query.replace(/[\-\[\]{}()*+?.,\\\^$|#\s]/g, "\\$&");
            return c.replace(new RegExp("(" + d + ")", "ig"), function(e, f) {
                return "<strong>" + f + "</strong>"
            })
        },
        render: function(c) {
            var d = this;
            c = a(c).map(function(e, f) {
                e = a(d.options.item).attr("data-value", f[d.options.val]);
                e.find("a").html(d.highlighter(f[d.options.display], f));
                return e[0]
            });
            c.first().addClass("active");
            this.$menu.html(c);
            return this
        },
        select: function() {
            var d = this.$menu.find(".active");
            var c = this.$element.val();
            this.$element.val(d.text()).change();
            this.options.itemSelected(d, d.attr("data-value"), d.text(), c);
            return this.hide()
        },
        next: function(d) {
            var e = this.$menu.find(".active").removeClass("active");
            var c = e.next();
            if (!c.length) {
                c = a(this.$menu.find("li")[0])
            }
            c.addClass("active")
        },
        prev: function(d) {
            var e = this.$menu.find(".active").removeClass("active");
            var c = e.prev();
            if (!c.length) {
                c = this.$menu.find("li").last()
            }
            c.addClass("active")
        },
        listen: function() {
            this.$element.on("blur", a.proxy(this.blur, this)).on("keyup", a.proxy(this.keyup, this));
            if (this.eventSupported("keydown")) {
                this.$element.on("keydown", a.proxy(this.keypress, this))
            } else {
                this.$element.on("keypress", a.proxy(this.keypress, this))
            }
            this.$menu.on("click", a.proxy(this.click, this)).on("mouseenter", "li", a.proxy(this.mouseenter, this)).on("mouseleave", "li", a.proxy(this.mouseleave, this))
        },
        keyup: function(c) {
            c.stopPropagation();
            c.preventDefault();
            switch (c.keyCode) {
                case 40:
                case 38:
                    break;
                case 9:
                case 13:
                    if (!this.shown) {
                        return
                    }
                    if (this.$menu.find(".active").length > 0) {
                        this.select()
                    } else {
                        this.$element.closest("form").submit();
                        this.hide()
                    }
                    break;
                case 27:
                    this.hide();
                    break;
                default:
                    this.lookup()
            }
        },
        keypress: function(c) {
            c.stopPropagation();
            if (!this.shown) {
                return
            }
            switch (c.keyCode) {
                case 9:
                case 13:
                case 27:
                    c.preventDefault();
                    break;
                case 38:
                    c.preventDefault();
                    this.prev();
                    break;
                case 40:
                    c.preventDefault();
                    this.next();
                    break
            }
        },
        blur: function(d) {
            var c = this;
            d.stopPropagation();
            d.preventDefault();
            setTimeout(function() {
                if (!c.$menu.is(":focus")) {
                    c.hide()
                }
            }, 150)
        },
        click: function(c) {
            c.stopPropagation();
            c.preventDefault();
            this.select()
        },
        mouseenter: function(c) {
            a(c.currentTarget).addClass("active")
        },
        mouseleave: function(c) {
            this.$menu.find(".active").removeClass("active")
        }
    };
    a.fn.typeahead = function(c) {
        return this.each(function() {
            var f = a(this),
                e = f.data("typeahead"),
                d = typeof c === "object" && c;
            if (!e) {
                f.data("typeahead", (e = new b(this, d)))
            }
            if (typeof c === "string") {
                e[c]()
            }
        })
    };
    a.fn.typeahead.defaults = {
        source: [],
        items: 8,
        menu: '<ul class="typeahead" style="display: none"></ul>',
        item: '<li><a href="#"></a></li>',
        display: "name",
        val: "id",
        itemSelected: function() {},
        ajax: {
            url: null,
            timeout: 300,
            method: "post",
            triggerLength: 3,
            loadingClass: null,
            displayField: null,
            preDispatch: null,
            preProcess: null
        }
    };
    a.fn.typeahead.Constructor = b
}(window.jQuery);
$(function() {
    $("#ig-pm-morefilters-btn").click(function() {
        $("#ig-pm-morefilters-wrapper").slideToggle();
        $("#ig-pm-platformlinks").toggle();
        $("#ig-pm-platformfilters").toggle();
        $(this).text($(this).data($("#ig-pm-platformfilters").is(":visible") ? "lessfilters" : "morefilters"));
        return false
    });
    $(".ig-pm-morefilters-grade").on("click", function() {
        var a = 7 + ((($(this).data("grade") / 10) - 1) * 34);
        $("#ig-pm-gradeselector").appendTo(this).css({
            top: -a + "px",
            left: "-7px"
        }).show()
    }).on("mouseleave", function() {
        $("#ig-pm-gradeselector").hide()
    });
    $("#ig-pm-gradeselector span").on("click", function(b) {
        var a = $(this).closest(".ig-pm-morefilters-grade");
        $("#ig-pm-gradeselector").hide().appendTo(a.parent());
        a.removeClass("ig-writereview-grade-" + a.data("grade"));
        a.addClass("ig-writereview-grade-" + $(this).data("grade")).data("grade", $(this).data("grade")).text($(this).data("grade"));
        $('input[name="' + a.data("inputname") + '"]').val($(this).data("grade")).trigger("change");
        b.stopPropagation();
        $(this).closest(".ig-sections-content").find(".ig-pm-resetfields").show();
        return false
    });
    $("#ck_noreviews").change(function() {
        $(this).closest(".ig-sections-content").find(".ig-pm-resetfields").show()
    });
    $("#ig-pm-filters").on("change", "input[type!=text],select", function() {
        if ($(this).attr("id") == "ig-pm-available-in-select") {
            $("#ig-pm-filters input[name=available_in]").val($(this).val()).prop("checked", true)
        }
        $("#ig-pm-filters").submit()
    });
    $("select[name=sort_by]").on("change", function() {
        $("#ig-pm-filters").submit()
    });
    $("#ig-pm-platformfilters").on("change", "input", function() {
        if ($(this).attr("name") == "all_types") {
            if ($(this).is(":checked")) {
                $("#ig-pm-platformfilters input[name!=all_types]").prop("checked", false)
            }
        } else {
            if ($(this).is(":checked")) {
                $("#ig-pm-platformfilters input[name=all_types]").prop("checked", false)
            }
        }
        if ($("#ig-pm-platformfilters input[name!=all_types]:checked").length == 0) {
            $("#ig-pm-platformfilters input[name=all_types]").prop("checked", true)
        }
        return true
    });
    $("#ig-pm-genrefilters").on("change", "input", function() {
        if ($(this).attr("name") == "all_cats") {
            if ($(this).is(":checked")) {
                $('#ig-pm-genrefilters input[name="cat[]"]').prop("checked", false)
            }
        } else {
            if ($(this).is(":checked")) {
                $("#ig-pm-genrefilters input[name=all_cats]").prop("checked", false)
            }
        }
        if ($('#ig-pm-genrefilters input[name="cat[]"]:checked').length == 0) {
            $("#ig-pm-genrefilters input[name=all_cats]").prop("checked", true)
        }
        return true
    });
    $("#ig-pm-filters input[type=text]").on("keyup", function(a) {
        if ([38, 40, 39, 37, 27, 32, 17, 18, 16, 9, 36].indexOf(a.keyCode) == -1) {
            if (this.submitTimeout) {
                clearTimeout(this.submitTimeout)
            }
            this.submitTimeout = setTimeout(function() {
                $("#ig-pm-filters").submit()
            }, 300)
        }
    }).on("click", function() {
        $(this).val("")
    }).on("blur", function() {
        if ($(this).val() == "") {
            $(this).val($(this).data("default"));
            $("#ig-pm-filters").submit()
        } else {
            if ($(this).val() != $(this).data("default")) {
                $(this).closest(".ig-sections-content").find(".ig-pm-resetfields").show()
            }
        }
    });
    $("#ig-pm-filters").on("submit", function() {
        if ($("select[name=sort_by]").length > 0) {
            $(this).find("input[name=sort_by]").val($("select[name=sort_by]").val())
        }
        $(this).find("input[name=noreviews]").val($("#ck_noreviews").is(":checked") ? 1 : 0);
        $(this).find("input[name=noprice]").val($("#ck_noprice").is(":checked") ? 1 : 0);
        if ($(".search-wrapper").length > 0) {
            $(".ig-search-items").css("opacity", 0.5);
            $.get($(this).attr("action"), $(this).serialize() + "&ajax=1", function(a) {
                $(".search-wrapper").html(a);
                if ($("#ig-responsive-menu-button:visible").length > 0) {
                    $("#ig-responsive-menu-drop").prop("checked", false)
                }
            });
            window.history.pushState("", "", window.location.pathname + "?" + $(this).serialize());
            return false
        }
    });
    $(".ig-pm-resetfields").click(function() {
        var a = $(this).closest(".ig-sections-content");
        if (a.attr("id") == "ig-pm-morefilters-gamersgrade") {
            a.find(".ig-pm-morefilters-grade").each(function() {
                $(this).removeClass("ig-writereview-grade-" + $(this).data("grade"));
                $(this).addClass("ig-writereview-grade-" + $(this).data("default")).data("grade", $(this).data("default")).text($(this).data("default"));
                $('input[name="' + $(this).data("inputname") + '"]').val($(this).data("grade"))
            });
            $("#ck_noreviews").prop("checked", true)
        } else {
            a.find("input").each(function() {
                $(this).val($(this).data("default"))
            });
            if (a.attr("id") == "ig-pm-morefilters-price") {
                $("#ck_noprice").prop("checked", true)
            }
        }
        $("#ig-pm-filters").submit();
        $(this).hide()
    })
});
var loginError = 0;
$(document).ready(function() {
    $(document).on("focus", ".ig-login-email", function() {
        this.value = ""
    }).on("blur", ".ig-login-email", function() {
        loginValidateEmail($(this).closest(".ig-loginbox-wrapper"), false);
        if (!this.value) {
            this.value = "Email"
        }
    });
    $(document).on("focus", ".ig-login-pass", function() {
        this.value = ""
    }).on("blur", ".ig-login-pass", function() {
        if (this.value) {
            loginValidatePass($(this).closest(".ig-loginbox-wrapper"))
        } else {
            this.value = "*********"
        }
    });
    $(document).on("click", ".ig-login-submit", function() {
        $form = $(this).closest(".ig-loginbox-wrapper");
        if (loginValidateEmail($form, true) & loginValidatePass($form)) {
            var a = $form.find("form");
            if (navigator.plugins) {
                var b = $.map(navigator.plugins, function(d) {
                    var c = $.map(d, function(e) {
                        return [e.type, e.suffixes].join("~")
                    }).join(",");
                    return [d.name, d.description, c].join("::")
                }, this).join(";");
                $('<input type="hidden" name="pluginsdata" />').val(b).appendTo(a)
            }
            $form.find("form").submit()
        }
        return false
    });
    $("#ig-logout-submit").click(function() {
        $("#ig-logout-form").submit();
        return false
    });
    $(".ig-login-fb").click(function() {
        var a = $(this).attr("href");
        registerWithFacebook(a, function() {
            window.location.reload()
        });
        return false
    });
    $(".ig-login-google").click(function() {
        var a = $(this).attr("href");
        registerWithGoogle(a, function() {
            window.location.reload()
        });
        return false
    });
    $(document).on("click", "#ig-register-manual", function() {
        window.location = window.manual_signup_url;
        return false
    });
    $(document).on("click", "#ig-productbuy-login .signin-btn-fb", function() {
        var a = $(this).attr("href");
        registerWithFacebook(a, function() {
            if (window.after_signup_url) {
                window.location = window.after_signup_url
            } else {
                if (window.after_signup_callback) {
                    window.after_signup_callback()
                } else {
                    window.location.reload()
                }
            }
        });
        return false
    });
    $(document).on("click", "#ig-productbuy-login .signin-btn-google", function() {
        var a = $(this).attr("href");
        registerWithGoogle(a, function() {
            if (window.after_signup_url) {
                window.location = window.after_signup_url
            } else {
                if (window.after_signup_callback) {
                    window.after_signup_callback()
                } else {
                    window.location.reload()
                }
            }
        });
        return false
    });
    $(document).on("submit", "#ig-productbuy-login .ig-login-form", function() {
        $.ajax({
            url: $(this).attr("action"),
            method: "post",
            data: $(this).serialize(),
            dataType: "json",
            success: function(a) {
                if (a.error) {
                    alert(a.error)
                } else {
                    if (window.after_signup_url) {
                        window.location = window.after_signup_url
                    } else {
                        if (window.after_signup_callback) {
                            window.after_signup_callback()
                        } else {
                            window.location.reload()
                        }
                    }
                }
            }
        });
        return false
    })
});

function registerWithFacebook(a, b) {
    if (!window.FB) {
        alert("It seems you have an extension that prevents Facebook Javascript from running. If you want to use Facebook connect, please disable this extension (Adblock, ABP...).");
        return false
    }
    FB.login(function(d) {
        if (d.authResponse) {
            var c = {
                action: "register",
                process: "registerFromFacebook"
            };
            FB.api("fql?q=" + encodeURIComponent("SELECT current_location FROM user WHERE uid=" + FB.getUserID()), function(e) {
                if (e && e.data && e.data[0] && e.data[0].current_location) {
                    c.country = e.data[0].current_location.country;
                    c.city = e.data[0].current_location.city
                }
                $.ajax({
                    url: a,
                    method: "POST",
                    data: c,
                    dataType: "json",
                    success: function(g) {
                        if (g.need_email) {
                            var f = prompt(g.need_email);
                            if (f) {
                                $.ajax({
                                    url: a,
                                    method: "POST",
                                    data: {
                                        action: "register",
                                        process: "registerFromFacebook",
                                        confirm_email: f
                                    },
                                    dataType: "json",
                                    success: function(h) {
                                        if (h.error) {
                                            alert(h.error);
                                            return false
                                        } else {
                                            b()
                                        }
                                    }
                                })
                            }
                        } else {
                            if (g.error) {
                                alert(g.error);
                                return false
                            } else {
                                b()
                            }
                        }
                    }
                })
            })
        }
    }, {
        scope: "email,user_location,user_birthday,user_likes"
    });
    return false
}

function registerWithGoogle(a, b) {
    if (!window.gapi) {
        alert("It seems you have an extension that prevents Google+ Javascript from running. If you want to use Google+ connect, please disable this extension (Adblock, ABP...).");
        return false
    }
    gapi.auth.signIn({
        scope: "https://www.googleapis.com/auth/plus.login https://www.googleapis.com/auth/userinfo.email https://www.googleapis.com/auth/userinfo.profile",
        cookiepolicy: "single_host_origin",
        callback: function(d) {
            if (d.status["signed_in"]) {
                var c = new Date().getTime() / 1000;
                if (c - this.calledback < 5) {
                    return
                }
                this.calledback = c;
                $.ajax({
                    url: a,
                    method: "POST",
                    data: {
                        action: "register",
                        process: "registerFromGoogle",
                        access_token: d.access_token
                    },
                    dataType: "json",
                    success: function(e) {
                        if (e.error) {
                            alert(e.error)
                        } else {
                            b()
                        }
                    }
                })
            } else {}
        }
    })
}

function loginValidateEmail(d, c) {
    var b = /^[a-zA-Z0-9]+[a-zA-Z0-9_.+-]*[a-zA-Z0-9_-]+@[a-zA-Z0-9]+([a-zA-Z0-9.-]+[a-zA-Z0-9]+)?\.[a-zA-Z]{2,4}$/;
    var a = d.find(".ig-login-email");
    if (b.test(a.val()) || (c == false && !a.val())) {
        d.find(".login-message-email").hide();
        if (loginError == 0 || loginError == 1) {
            d.find(".ig-login-message").hide();
            loginError = 0
        }
        return true
    } else {
        loginError = 1;
        d.find(".login-message-email").show();
        d.find(".ig-login-message").show();
        return false
    }
}

function loginValidatePass(a) {
    var b = a.find(".ig-login-pass").val();
    if (b.length < 4 || b == "*********") {
        loginError = 2;
        a.find(".login-message-pass").show();
        a.find(".ig-login-message").show();
        return false
    } else {
        a.find(".login-message-pass").hide();
        if (loginError == 0 || loginError == 2) {
            a.find(".ig-login-message").hide();
            loginError = 0
        }
        return true
    }
}
(function(a) {
    a.oauthpopup = function(b) {
        if (!b || !b.path) {
            throw new Error("options.path must not be empty")
        }
        b = a.extend({
            windowName: "ConnectWithOAuth",
            windowOptions: "location=0,status=0,width=800,height=400",
            callback: function() {
                window.location.reload()
            }
        }, b);
        var c = window.open(b.path, b.windowName, b.windowOptions);
        var d = window.setInterval(function() {
            if (c.closed) {
                window.clearInterval(d);
                b.callback()
            }
        }, 1000)
    };
    a.fn.oauthpopup = function(b) {
        $this = a(this);
        $this.click(a.oauthpopup.bind(this, b))
    }
})(jQuery);
(function(a) {
    a.fn.pulse = function(b) {
        var b = a.extend({
            times: 3,
            duration: 1000
        }, b);
        var c = function(d) {
            a(this).animate({
                opacity: 0
            }, b.duration, function() {
                a(this).animate({
                    opacity: 1
                }, b.duration, d)
            })
        };
        return this.each(function() {
            var e = +b.times,
                d = this,
                f = function() {
                    --e && c.call(d, f)
                };
            c.call(this, f)
        })
    }
})(jQuery);
if (typeof String.prototype.trim !== "function") {
    String.prototype.trim = function() {
        return this.replace(/^\s+|\s+$/g, "")
    }
}
$(function() {
    if ($("#backgroundLink").length > 0) {
        $(window).on("scroll", function(b) {
            var a = $(window).scrollTop();
            $("#backgroundLink").css({
                top: (a > 155 ? 0 : 155 - a)
            })
        }).trigger("scroll")
    }
});;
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
(function(a) {
    a(function() {
        a("#feedbackBox-scroller").simplyScroll({
            orientation: "vertical",
            customClass: "feedbackBox-container",
            auto: true,
            autoMode: "loop",
            frameRate: 20,
            speed: 1
        })
    })
})(jQuery);
$(function() {
    var a = new Date();
    a.setHours(24);
    a.setMinutes(0);
    a.setSeconds(0);
    a.setMilliseconds(0);
    a = a.getTime();
    var b = $("#ig-promo-counter");
    if (b.length > 0) {
        if ($("#ig-promo").hasClass("finished")) {
            b.html("00:00<span>:00</span>");
            return false
        }
        var c = function(d) {
            return (d < 10 ? "0" + d : d)
        };
        setInterval(function() {
            var e = new Date().getTime();
            var g = (a - e) / 1000;
            var d = parseInt(g / 3600);
            g = g % 3600;
            var f = parseInt(g / 60);
            g = parseInt(g % 60);
            if (g < 0) {
                $("#ig-promo").remove();
                return
            }
            b.text(c(d) + ":" + c(f)).append("<span>:" + c(g) + "</span>")
        }, 1000)
    }
});