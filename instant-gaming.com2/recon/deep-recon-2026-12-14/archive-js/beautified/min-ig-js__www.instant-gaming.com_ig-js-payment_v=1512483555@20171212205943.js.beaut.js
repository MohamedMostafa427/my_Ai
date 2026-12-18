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
        var client = algoliasearch(args.algolia_appid, args.algolia_key);
        var index = client.initIndex('produits_' + args.lang);
        var currency_format = args.currency_format;
        var currency_tx = args.currency_tx;
        var filters = args.filters;
        var mapper = args.mapper;
        var $_sw = null;
        this.keyup(function() {
            var $this = $(this);
            var query = $this.val();
            $('#ig-pm-platformfilters input[name=all_types],#ig-pm-genrefilters input[name=all_cats],#ig-pm-morefilters input[name="available_in"]').not(':checked').prop('checked', true).trigger('change');
            $('.ig-pm-resetfields:visible').click();
            $('#ig-pm-filters').find('input[name=instock],input[name=preorder],input[name=is_draft]').filter(':checked').prop('checked', false);
            index.search(query, {
                'hitsPerPage': 60,
                'filters': filters
            }, function(err, content) {
                if (content && content.query == $this.val()) {
                    if (!$_sw) {
                        $_sw = $('.search-wrapper');
                        if ($_sw.length == 0) {
                            $('#carouselAutoWrapper, #ig-panel-right, #ig-reviewspanel').hide();
                            if ($('#ig-pm-links').is(':visible'))
                                $('#ig-pm-morefilters-btn').click();
                            $_sw = $('<div class="ig-sections-main-content search-wrapper"></div>');
                            $('#ig-panel-center').empty().addClass('ig-panel-center-semiwide').append($('#ig-search-header-tpl').show()).append($_sw);
                        }
                    }
                    var hits = [];
                    for (var i = 0; i < content.hits.length; i++) {
                        var hit = content.hits[i];
                        if (mapper)
                            mapper(hit);
                        var $li = $('<li class="category-game-search">' + '<div class="ig-box-product-preorder-small-cover-search">' + '<img class="ig-box-product-preorder-small-cover-search-img" width="122px" height="170px" />' + '<a class="ig-preorders-item-overlay">' + '<span class="ig-preorders-price-listing"></span>' + '</a>' + '</div>' + '<div class="ig-search-platform-badge"></div>' + '</li>').data('dlc', hit.is_dlc).data('price', hit.price).data('region', hit.region);
                        $li.find('a').attr('href', hit.url);
                        if (hit.url_target)
                            $li.find('a').attr('target', hit.url_target);
                        $li.find('img').attr('src', hit.cover);
                        if (hit.is_dlc == 1)
                            $li.find('.ig-box-product-preorder-small-cover-search').append('<img src="/themes/igv1/modules/productsBest/ig-productlast-dlcbig.png" class="ig-dlcsmall-tag" alt="DLC">');
                        var price = hit.price;
                        if (price) {
                            price = parseFloat(price);
                            if (currency_tx)
                                price = price * currency_tx;
                            price = currency_format.replace('%s', price.toFixed(2));
                        }
                        $li.find('.ig-preorders-price-listing').text(price ? price : 'N/A').prepend($('<span class="ig-preorders-price-listing-span"></span>').text(hit.discount > 0 && hit.discount < 100 ? -hit.discount + '%' : 'N/A'));
                        $li.append($('<div class="ig-search-name">').text(hit.name));
                        $li.find('.ig-search-platform-badge').addClass(hit.platform_type);
                        hits.push($li);
                    }
                    var baseQueryUrl = $('#ig-pm-filters').attr('action') + '?query=' + content.query;
                    $('#ig-pm-filters input[name=query]').val(content.query);
                    window.history.pushState('', '', baseQueryUrl);
                    $_sw.html($('<ul class="ig-search-items"></ul>').append(hits));
                    if (content.nbPages > 1) {
                        var $pagination = $('<ul class="ig-search-pagination"></ul>').appendTo($_sw);
                        $pagination.append('<li class="selected">1</li>');
                        $pagination.append($('<li>').append($('<a>').attr('href', baseQueryUrl + '&page=2').text('2')));
                        if (content.nbPages >= 4)
                            $pagination.append('<li class="selected">...</li>');
                        if (content.nbPages > 2)
                            $pagination.append($('<li>').append($('<a>').attr('href', baseQueryUrl + '&page=' + content.nbPages).text(content.nbPages)));
                        $pagination.append($('<li>').append($('<a>').attr('href', baseQueryUrl + '&page=2').text('>')));
                    }
                }
            });
        });
    };
}(window.jQuery);;
$(function() {
    $('.ig-pm-morefilters-toggle').click(function() {
        $('#ig-pm-morefilters-wrapper').slideToggle();
        $('#ig-pm-links').toggle();
        $('#ig-pm-morefilters-btn').text($('#ig-pm-morefilters-btn').data($('#ig-pm-links').is(':visible') ? 'morefilters' : 'lessfilters'));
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
    $('#ig-pm-platformfilters').on('change', 'input', function(event) {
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
        if (event.isTrigger) {
            event.stopPropagation();
            return false;
        }
        return true;
    });
    $('#ig-pm-genrefilters').on('change', 'input', function(event) {
        if ($(this).attr('name') == 'all_cats') {
            if ($(this).is(':checked'))
                $('#ig-pm-genrefilters input[name="cat[]"]').prop('checked', false);
        } else {
            if ($(this).is(':checked'))
                $('#ig-pm-genrefilters input[name=all_cats]').prop('checked', false);
        }
        if ($('#ig-pm-genrefilters input[name="cat[]"]:checked').length == 0)
            $('#ig-pm-genrefilters input[name=all_cats]').prop('checked', true);
        if (event.isTrigger) {
            event.stopPropagation();
            return false;
        }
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

function showRegister(after_signup_action, modal, additional_params) {
    loadAugur();
    if (typeof(after_signup_action) == 'function')
        window.after_signup_callback = after_signup_action;
    else
        window.after_signup_url = after_signup_action;
    if ($('#ig-loginbox-register-ajax-container').length > 0) {
        $('#ig-productbuy-login').data('gtmtracking', additional_params && additional_params.gtm_tracking ? true : null);
        $('#ig-loginbox-contactdetails').toggle(additional_params && additional_params.contact == 1 ? true : false);
        $.fancybox.open({
            href: '#ig-loginbox-register-ajax-container',
            modal: (modal == true)
        });
    } else {
        var fancybox_href = window.signup_url ? window.signup_url : $('#ig-register-link,.ig-login-links a:first').first().attr('href');
        $.fancybox.open({
            href: fancybox_href + '?ajax=true' + (additional_params ? '&' + $.param(additional_params) : ''),
            type: 'ajax',
            modal: (modal == true)
        });
    }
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
            additional_params = {
                contact: 1
            };
        var href = $(this).attr('href') && $(this).attr('href') != '#' ? $(this).attr('href') : null;
        showRegister(href, false, additional_params);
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
! function(a, b, c) {
    "undefined" != typeof module && module.exports ? module.exports = c() : "function" == typeof define && define.amd ? define(c) : b[a] = c()
}("reqwest", this, function() {
    function handleReadyState(a, b, c) {
        return function() {
            return a._aborted ? c(a.request) : void(a.request && 4 == a.request[readyState] && (a.request.onreadystatechange = noop, twoHundo.test(a.request.status) ? b(a.request) : c(a.request)))
        }
    }

    function setHeaders(a, b) {
        var c, d = b.headers || {};
        d.Accept = d.Accept || defaultHeaders.accept[b.type] || defaultHeaders.accept["*"], !b.crossOrigin && !d[requestedWith] && (d[requestedWith] = defaultHeaders.requestedWith), d[contentType] || (d[contentType] = b.contentType || defaultHeaders.contentType);
        for (c in d) d.hasOwnProperty(c) && "setRequestHeader" in a && a.setRequestHeader(c, d[c])
    }

    function setCredentials(a, b) {
        "undefined" != typeof b.withCredentials && "undefined" != typeof a.withCredentials && (a.withCredentials = !!b.withCredentials)
    }

    function generalCallback(a) {
        lastValue = a
    }

    function urlappend(a, b) {
        return a + (/\?/.test(a) ? "&" : "?") + b
    }

    function handleJsonp(a, b, c, d) {
        var e = uniqid++,
            f = a.jsonpCallback || "callback",
            g = a.jsonpCallbackName || reqwest.getcallbackPrefix(e),
            h = new RegExp("((^|\\?|&)" + f + ")=([^&]+)"),
            i = d.match(h),
            j = doc.createElement("script"),
            k = 0,
            l = navigator.userAgent.indexOf("MSIE 10.0") !== -1;
        return i ? "?" === i[3] ? d = d.replace(h, "$1=" + g) : g = i[3] : d = urlappend(d, f + "=" + g), win[g] = generalCallback, j.type = "text/javascript", j.src = d, j.async = !0, "undefined" != typeof j.onreadystatechange && !l && (j.event = "onclick", j.htmlFor = j.id = "_reqwest_" + e), j.onload = j.onreadystatechange = function() {
            return !(j[readyState] && "complete" !== j[readyState] && "loaded" !== j[readyState] || k) && (j.onload = j.onreadystatechange = null, j.onclick && j.onclick(), b(lastValue), lastValue = void 0, head.removeChild(j), k = 1, void 0)
        }, head.appendChild(j), {
            abort: function() {
                j.onload = j.onreadystatechange = null, c({}, "Request is aborted: timeout", {}), lastValue = void 0, head.removeChild(j), k = 1
            }
        }
    }

    function getRequest(a, b) {
        var c, d = this.o,
            e = (d.method || "GET").toUpperCase(),
            f = "string" == typeof d ? d : d.url,
            g = d.processData !== !1 && d.data && "string" != typeof d.data ? reqwest.toQueryString(d.data) : d.data || null,
            h = !1;
        return ("jsonp" == d.type || "GET" == e) && g && (f = urlappend(f, g), g = null), "jsonp" == d.type ? handleJsonp(d, a, b, f) : (c = xhr(d), c.open(e, f, d.async !== !1), setHeaders(c, d), setCredentials(c, d), win[xDomainRequest] && c instanceof win[xDomainRequest] ? (c.onload = a, c.onerror = b, c.onprogress = function() {}, h = !0) : c.onreadystatechange = handleReadyState(this, a, b), d.before && d.before(c), h ? setTimeout(function() {
            c.send(g)
        }, 200) : c.send(g), c)
    }

    function Reqwest(a, b) {
        this.o = a, this.fn = b, init.apply(this, arguments)
    }

    function setType(a) {
        var b = a.match(/\.(json|jsonp|html|xml)(\?|$)/);
        return b ? b[1] : "js"
    }

    function init(o, fn) {
        function complete(a) {
            for (o.timeout && clearTimeout(self.timeout), self.timeout = null; self._completeHandlers.length > 0;) self._completeHandlers.shift()(a)
        }

        function success(resp) {
            resp = "jsonp" !== type ? self.request : resp;
            var filteredResponse = globalSetupOptions.dataFilter(resp.responseText, type),
                r = filteredResponse;
            try {
                resp.responseText = r
            } catch (e) {}
            if (r) switch (type) {
                case "json":
                    try {
                        resp = win.JSON ? win.JSON.parse(r) : eval("(" + r + ")")
                    } catch (err) {
                        return error(resp, "Could not parse JSON in response", err)
                    }
                    break;
                case "js":
                    resp = eval(r);
                    break;
                case "html":
                    resp = r;
                    break;
                case "xml":
                    resp = resp.responseXML && resp.responseXML.parseError && resp.responseXML.parseError.errorCode && resp.responseXML.parseError.reason ? null : resp.responseXML
            }
            for (self._responseArgs.resp = resp, self._fulfilled = !0, fn(resp), self._successHandler(resp); self._fulfillmentHandlers.length > 0;) resp = self._fulfillmentHandlers.shift()(resp);
            complete(resp)
        }

        function error(a, b, c) {
            for (a = self.request, self._responseArgs.resp = a, self._responseArgs.msg = b, self._responseArgs.t = c, self._erred = !0; self._errorHandlers.length > 0;) self._errorHandlers.shift()(a, b, c);
            complete(a)
        }
        this.url = "string" == typeof o ? o : o.url, this.timeout = null, this._fulfilled = !1, this._successHandler = function() {}, this._fulfillmentHandlers = [], this._errorHandlers = [], this._completeHandlers = [], this._erred = !1, this._responseArgs = {};
        var self = this,
            type = o.type || setType(this.url);
        fn = fn || function() {}, o.timeout && (this.timeout = setTimeout(function() {
            self.abort()
        }, o.timeout)), o.success && (this._successHandler = function() {
            o.success.apply(o, arguments)
        }), o.error && this._errorHandlers.push(function() {
            o.error.apply(o, arguments)
        }), o.complete && this._completeHandlers.push(function() {
            o.complete.apply(o, arguments)
        }), this.request = getRequest.call(this, success, error)
    }

    function reqwest(a, b) {
        return new Reqwest(a, b)
    }

    function normalize(a) {
        return a ? a.replace(/\r?\n/g, "\r\n") : ""
    }

    function serial(a, b) {
        var c, d, e, f, g = a.name,
            h = a.tagName.toLowerCase(),
            i = function(a) {
                a && !a.disabled && b(g, normalize(a.attributes.value && a.attributes.value.specified ? a.value : a.text))
            };
        if (!a.disabled && g) switch (h) {
            case "input":
                /reset|button|image|file/i.test(a.type) || (c = /checkbox/i.test(a.type), d = /radio/i.test(a.type), e = a.value, (!c && !d || a.checked) && b(g, normalize(c && "" === e ? "on" : e)));
                break;
            case "textarea":
                b(g, normalize(a.value));
                break;
            case "select":
                if ("select-one" === a.type.toLowerCase()) i(a.selectedIndex >= 0 ? a.options[a.selectedIndex] : null);
                else
                    for (f = 0; a.length && f < a.length; f++) a.options[f].selected && i(a.options[f])
        }
    }

    function eachFormElement() {
        var a, b, c = this,
            d = function(a, b) {
                var d, e, f;
                for (d = 0; d < b.length; d++)
                    for (f = a[byTag](b[d]), e = 0; e < f.length; e++) serial(f[e], c)
            };
        for (b = 0; b < arguments.length; b++) a = arguments[b], /input|select|textarea/i.test(a.tagName) && serial(a, c), d(a, ["input", "select", "textarea"])
    }

    function serializeQueryString() {
        return reqwest.toQueryString(reqwest.serializeArray.apply(null, arguments))
    }

    function serializeHash() {
        var a = {};
        return eachFormElement.apply(function(b, c) {
            b in a ? (a[b] && !isArray(a[b]) && (a[b] = [a[b]]), a[b].push(c)) : a[b] = c
        }, arguments), a
    }

    function buildParams(a, b, c, d) {
        var e, f, g, h = /\[\]$/;
        if (isArray(b))
            for (f = 0; b && f < b.length; f++) g = b[f], c || h.test(a) ? d(a, g) : buildParams(a + "[" + ("object" == typeof g ? f : "") + "]", g, c, d);
        else if (b && "[object Object]" === b.toString())
            for (e in b) buildParams(a + "[" + e + "]", b[e], c, d);
        else d(a, b)
    }
    var win = window,
        doc = document,
        twoHundo = /^(20\d|1223)$/,
        byTag = "getElementsByTagName",
        readyState = "readyState",
        contentType = "Content-Type",
        requestedWith = "X-Requested-With",
        head = doc[byTag]("head")[0],
        uniqid = 0,
        callbackPrefix = "reqwest_" + +new Date,
        lastValue, xmlHttpRequest = "XMLHttpRequest",
        xDomainRequest = "XDomainRequest",
        noop = function() {},
        isArray = "function" == typeof Array.isArray ? Array.isArray : function(a) {
            return a instanceof Array
        },
        defaultHeaders = {
            contentType: "application/x-www-form-urlencoded",
            requestedWith: xmlHttpRequest,
            accept: {
                "*": "text/javascript, text/html, application/xml, text/xml, */*",
                xml: "application/xml, text/xml",
                html: "text/html",
                text: "text/plain",
                json: "application/json, text/javascript",
                js: "application/javascript, text/javascript"
            }
        },
        xhr = function(a) {
            if (a.crossOrigin === !0) {
                var b = win[xmlHttpRequest] ? new XMLHttpRequest : null;
                if (b && "withCredentials" in b) return b;
                if (win[xDomainRequest]) return new XDomainRequest;
                throw new Error("Browser does not support cross-origin requests")
            }
            return win[xmlHttpRequest] ? new XMLHttpRequest : new ActiveXObject("Microsoft.XMLHTTP")
        },
        globalSetupOptions = {
            dataFilter: function(a) {
                return a
            }
        };
    return Reqwest.prototype = {
        abort: function() {
            this._aborted = !0, this.request.abort()
        },
        retry: function() {
            init.call(this, this.o, this.fn)
        },
        then: function(a, b) {
            return a = a || function() {}, b = b || function() {}, this._fulfilled ? this._responseArgs.resp = a(this._responseArgs.resp) : this._erred ? b(this._responseArgs.resp, this._responseArgs.msg, this._responseArgs.t) : (this._fulfillmentHandlers.push(a), this._errorHandlers.push(b)), this
        },
        always: function(a) {
            return this._fulfilled || this._erred ? a(this._responseArgs.resp) : this._completeHandlers.push(a), this
        },
        fail: function(a) {
            return this._erred ? a(this._responseArgs.resp, this._responseArgs.msg, this._responseArgs.t) : this._errorHandlers.push(a), this
        }
    }, reqwest.serializeArray = function() {
        var a = [];
        return eachFormElement.apply(function(b, c) {
            a.push({
                name: b,
                value: c
            })
        }, arguments), a
    }, reqwest.serialize = function() {
        if (0 === arguments.length) return "";
        var a, b, c = Array.prototype.slice.call(arguments, 0);
        return a = c.pop(), a && a.nodeType && c.push(a) && (a = null), a && (a = a.type), b = "map" == a ? serializeHash : "array" == a ? reqwest.serializeArray : serializeQueryString, b.apply(null, c)
    }, reqwest.toQueryString = function(a, b) {
        var c, d, e = b || !1,
            f = [],
            g = encodeURIComponent,
            h = function(a, b) {
                b = "function" == typeof b ? b() : null == b ? "" : b, f[f.length] = g(a) + "=" + g(b)
            };
        if (isArray(a))
            for (d = 0; a && d < a.length; d++) h(a[d].name, a[d].value);
        else
            for (c in a) a.hasOwnProperty(c) && buildParams(c, a[c], e, h);
        return f.join("&").replace(/%20/g, "+")
    }, reqwest.getcallbackPrefix = function() {
        return callbackPrefix
    }, reqwest.compat = function(a, b) {
        return a && (a.type && (a.method = a.type) && delete a.type, a.dataType && (a.type = a.dataType), a.jsonpCallback && (a.jsonpCallbackName = a.jsonpCallback) && delete a.jsonpCallback, a.jsonp && (a.jsonpCallback = a.jsonp)), new Reqwest(a, b)
    }, reqwest.ajaxSetup = function(a) {
        a = a || {};
        for (var b in a) globalSetupOptions[b] = a[b]
    }, reqwest
}),
function() {
    function a(a) {
        this.message = a
    }
    var b = "undefined" != typeof exports ? exports : this,
        c = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=";
    a.prototype = new Error, a.prototype.name = "InvalidCharacterError", b.btoa || (b.btoa = function(b) {
        for (var d, e, f = 0, g = c, h = ""; b.charAt(0 | f) || (g = "=", f % 1); h += g.charAt(63 & d >> 8 - f % 1 * 8)) {
            if (e = b.charCodeAt(f += .75), e > 255) throw new a("'btoa' failed: The string to be encoded contains characters outside of the Latin1 range.");
            d = d << 8 | e
        }
        return h
    }), b.atob || (b.atob = function(b) {
        if (b = b.replace(/=+$/, ""), b.length % 4 == 1) throw new a("'atob' failed: The string to be decoded is not correctly encoded.");
        for (var d, e, f = 0, g = 0, h = ""; e = b.charAt(g++); ~e && (d = f % 4 ? 64 * d + e : e, f++ % 4) ? h += String.fromCharCode(255 & d >> (-2 * f & 6)) : 0) e = c.indexOf(e);
        return h
    })
}();
var HiPay = function(a, b) {
    return a.allowedParameters = {
        card_number: !0,
        card_holder: !0,
        card_expiry_month: !0,
        card_expiry_year: !0,
        cvc: !0,
        multi_use: !0,
        generate_request_id: !0
    }, a.target = "production", a.username = "", a.publicKey = "", a.isCardNumberValid = function(a) {
        if (/[^0-9-\s]+/.test(a)) return !1;
        var b = 0,
            c = 0,
            d = !1;
        a = a.replace(/\D/g, "");
        for (var e = a.length - 1; e >= 0; e--) {
            var f = a.charAt(e),
                c = parseInt(f, 10);
            d && (c *= 2) > 9 && (c -= 9), b += c, d = !d
        }
        return b % 10 == 0
    }, a.isValid = function(b) {
        var c = {
                code: 0,
                message: ""
            },
            d = [];
        for (key in b) 1 != a.allowedParameters[key] && d.push(key);
        if (d.length > 0) {
            c.code = 408;
            var e = "unallowed parameters: {";
            for (key in d) console.log(d[key]), e += d[key] + " ";
            e += "}", e += " allowed parameters are: {";
            for (key in a.allowedParameters) e += key, e += " ";
            e += "}", c.message = e
        }
        return a.isCardNumberValid(b.card_number) || (c.code = 409, c.message = "cardNumber is invalid : luhn check failed"), c
    }, a.setTarget = function(b) {
        a.target = b
    }, a.getTarget = function() {
        return a.target
    }, a.setCredentials = function(b, c) {
        a.username = b, a.publicKey = c
    }, a.create = function(c, d, e) {
        if (c.card_expiry_month.length < 2 && (c.card_expiry_month = "0" + c.card_expiry_month), 2 == c.card_expiry_year.length && (c.card_expiry_year = "20" + c.card_expiry_year), errors = a.isValid(c), 0 != errors.code) e(errors);
        else {
            var f = "https://secure2-vault.hipay-tpp.com/rest/v2/token/create.json";
            "test" == a.getTarget() || "stage" == a.getTarget() ? f = "https://stage-secure2-vault.hipay-tpp.com/rest/v2/token/create.json" : "dev" == a.getTarget() && (f = "http://dev-secure2-vault.hipay-tpp.com/rest/v2/token/create.json"), "generate_request_id" in c || (c.generate_request_id = 0), b({
                url: f,
                crossOrigin: !0,
                method: "post",
                headers: {
                    Authorization: "Basic " + window.btoa(a.username + ":" + a.publicKey)
                },
                data: c,
                success: function(a) {
                    "undefined" != typeof a.code ? e({
                        code: a.code,
                        message: a.message
                    }) : d(a)
                },
                error: function(a) {
                    obj = JSON.parse(a.response), e({
                        code: obj.code,
                        message: obj.message
                    })
                }
            })
        }
    }, a
}(HiPay || {}, reqwest);;
var preorderAccepted = false;
var plat_fees_price = 0;
var ig_p = 0;
$(document).ready(function() {
    loadAugur();
    $('.payment-platform-selector').click(function() {
        var platform = $(this).data('platform');
        var $panel = $('#payment-platform-panel-' + platform);
        $('.payment-platform-selected').removeClass('payment-platform-selected');
        $(this).addClass('payment-platform-selected');
        if ($('.payment-platform-panel-selected').length > 0) {
            $('.payment-platform-panel-selected').hide().removeClass('payment-platform-panel-selected');
            $panel.show().addClass('payment-platform-panel-selected');
            if (document.documentElement.clientWidth <= 1036)
                $('html,body').animate({
                    scrollTop: ($('.payment-platforms-panels').offset().top - 40)
                });
        } else {
            $panel.show();
            $(this).addClass('payment-platform-panel-selected');
        }
        $('#plat-id').val($panel.data('platid'));
        if ($panel.data('fees')) {
            var fees = $panel.data('fees');
            if (!fees)
                fees = 0;
            var vatrate = $('#ig-vat-country-select').length > 0 ? parseFloat($('#ig-vat-country-select').find('option:selected').data('rate')) : 0;
            var fee_ht = (fees / (1 + (vatrate / 100)));
            window.plat_fees_price = fee_ht;
        } else {
            window.plat_fees_price = 0;
        }
        if ($panel.data('method'))
            $('#plat-method').val($panel.data('method'));
        updateTotalPrice();
        return false;
    });
    $('#payment-platform-panel-directdebit input[name=direct_debit_platform]').click(function() {
        $('#plat-method').val($(this).val());
        $(this).closest('.payment-platform-panel').data('method', $(this).val());
        $('.dbplatform').text($(this).data('pname'));
        $('.payment-directdebit-platforms .selected').removeClass('selected');
        $(this).closest('label').addClass('selected');
        if ($(this).val() == 'ideal') {
            $('#payment-ideal-bank-selector').show();
        } else {
            $('#payment-ideal-bank-selector').hide();
        }
    });
    $('#ewallet-checkbox').click(function() {
        updateTotalPrice();
    });
    $('#makegift-checkbox').click(function() {
        $('#payment-makegift-email').slideToggle();
    });
    $('#payment-makegift-email input[name=makegift_email]').change(function() {
        var filter = /^[a-zA-Z0-9]+[a-zA-Z0-9_.+-]*[a-zA-Z0-9_-]+@[a-zA-Z0-9]+([a-zA-Z0-9.-]+[a-zA-Z0-9]+)?\.[a-zA-Z]{2,4}$/;
        if (filter.test($(this).val())) {
            $(this).css({
                'border-color': 'green',
                'background': '#CAE0CA'
            });
        } else {
            $(this).css({
                'border-color': 'red',
                'background': '#DED9D9'
            }).addClass('error');
        }
    });
    $('body').on('change', '#pCountry', function() {
        $('#pVerif1stPhoneCountryCode').val('+' + $(this).val());
    });
    $('#pVerif1stSubmit').click(function() {
        $('.eMsg').hide();
        $('.gMsg').hide();
        var $phone = $('#pVerif1stPhone');
        if ($phone.val().trim().length < 1) {
            $('#pVerif1st-message-phone').show();
            return false;
        }
        if ($('#pCountry').val().trim().length < 1) {
            $('#pVerif1st-message-country').show();
            return false;
        }
        $('#pVerif1stLoading').show();
        $.ajax({
            type: 'POST',
            url: $('#pVerif1st-form').attr('action'),
            data: $('#pVerif1st-form').serialize(),
            dataType: 'json'
        }).done(function(data) {
            $('#pVerif1stLoading').hide();
            if (data.error) {
                alert(data.error);
                return false;
            }
            if (data.status == 0) {
                $('#pVerif1st-message-success').show();
                $('#pVerif2nd').show();
            } else if (data.status)
                $('#pVerif1st-message-error').show();
        });
        return false;
    });
    $('#pVerif2ndSubmit').click(function() {
        $('.eMsg').hide();
        $('.gMsg').hide();
        var $code = $('#pVerif2ndCode');
        if ($code.val().trim().length < 1) {
            $('#pVerif2nd-message-code').show();
            return false;
        }
        $.ajax({
            type: 'POST',
            url: $('#pVerif2nd-form').attr('action'),
            data: $('#pVerif2nd-form').serialize(),
            dataType: 'json'
        }).done(function(data) {
            if (data.error) {
                alert(data.error);
                return false;
            } else if (data.success) {
                $.fancybox.close();
                alert(data.success);
                submitPF();
            }
        });
        return false;
    });
    $('#buy-card-form').submit(function() {
        var plat_id = $('#plat-id').val();
        if (!plat_id || plat_id == '') {
            alert('Vous devez sélectionner une méthode de paiement ci-dessus.');
            return false;
        }
        if ($('#ig-input-cgu').length > 0 && $('#ig-input-cgu').is(':checked') == false) {
            $('.ig-payment-cgu').addClass('error').pulse({
                times: 2,
                duration: 200
            });
            return false;
        }
        if (window.ajax_signup_url != null) {
            $.fancybox.open({
                href: window.ajax_signup_url,
                type: 'ajax'
            });
            return false;
        }
        if (plat_id == 5 && window.p_verified != 1) {
            $.fancybox.open({
                'href': '#pVerification'
            });
            $('#pCountry').trigger('change');
            return false;
        }
        if ($('#makegift-checkbox').is(':checked') && $('input[name=makegift_email]').hasClass('error')) {
            $('input[name=makegift_email]').pulse({
                times: 3,
                duration: 200
            });
            return false;
        }
        if (plat_id == 7 && $('#plat-method').val() == 'ideal' && $('#payment-ideal-bank-selector select').val() == '') {
            $('#payment-ideal-bank-selector select').pulse({
                times: 3,
                duration: 200
            });
            return false;
        }
        submitPF();
        return false;
    });
    $('#ig-vat-country-select').change(updateTotalPrice);
    $('#ig-input-cgu').click(function() {
        if ($(this).is(':checked')) {
            $('.ig-payment-cgu').removeClass('error');
        }
    });
    $('#acceptPreorder').click(function() {
        $.fancybox.close();
        preorderAccepted = true;
        submitPF();
    });
    $('.payment-promocode input').on('keypress', function(e) {
        if (e.which == 13) {
            $('.payment-promocode a').trigger('click');
            e.stopPropagation();
            return false;
        }
        return true;
    });
    $('.payment-promocode a').click(function() {
        var curloc = window.location.href.split('?')[0];
        window.location = curloc + '?promocode=' + $('.payment-promocode input').val();
        return false;
    });
    updateTotalPrice();
    $('#hipay_tpp_payment_form').card({
        container: '#card',
        width: $('#card').data('cardwidth') ? $('#card').data('cardwidth') : null,
        formSelectors: {
            numberInput: 'input#hipay_tpp_cardnumber',
            expiryInput: 'input#hipay_tpp_expirydate',
            cvcInput: 'input#hipay_tpp_cvv',
            nameInput: 'input#hipay_tpp_cardholder'
        },
        placeholders: {
            number: '•••• •••• •••• ••••',
            expiry: 'MM/YYYY',
            cvc: '•••'
        },
        onCardTypeChange: function(cardType) {
            if (cardType == 'amex' || cardType == 'discover') {
                $('#hipay_tpp_cbnotsupported').show();
                $("#hipay_tpp_submit").prop('disabled', true);
                return;
            }
            $('#hipay_tpp_cbnotsupported').hide();
            $("#hipay_tpp_submit").prop('disabled', false);
            if (cardType == 'bcmc') {
                $('input#hipay_tpp_cvv').prop('disabled', true);
            } else if (cardType == 'unknown') {
                $('input#hipay_tpp_cvv').data('ignore', true);
            } else if (cardType == 'maestro') {
                $('input#hipay_tpp_cvv').data('ignore', true);
            } else {
                $('input#hipay_tpp_cvv').data('ignore', false);
                $('input#hipay_tpp_cvv').prop('disabled', false);
            }
        }
    });
    $('#hipay_tpp_cardnumber').on('paste', function() {
        ig_p = 1;
    });
    $('#hipay_tpp_payment_form input').change(function() {
        if ($(this).val().trim() == '' && $(this).prop('disabled') == false && !$(this).data('ignore'))
            $(this).addClass('error');
        else
            $(this).removeClass('error');
    });
    $('#hipay_tpp_expirydate').change(function() {
        if ($(this).val().length > 0 && $('#hipay_tpp_expirydate').val().split('/').length == 2) {
            var tmp = $('#hipay_tpp_expirydate').val().split(/\s*\/\s*/);
            if (tmp[1].length == 2)
                $('#hipay_tpp_expirydate').val(tmp[0] + ' / 20' + tmp[1]).trigger('change').trigger('keyup');
        }
        return true;
    });
    $("#hipay_tpp_submit").click(function() {
        $('#hipay_tpp_payment_form input').change();
        if ($('#hipay_tpp_payment_form input.error').length > 0)
            return false;
        var expiry_date = $('#hipay_tpp_expirydate').val().split('/');
        var params = {
            card_number: $('#hipay_tpp_cardnumber').val(),
            cvc: $('#hipay_tpp_cvv').val(),
            card_expiry_month: expiry_date[0].trim(),
            card_expiry_year: (expiry_date.length > 1 ? expiry_date[1].trim() : ''),
            card_holder: $('#hipay_tpp_cardholder').val(),
            multi_use: '0'
        };
        var $btn = $(this);
        $btn.prop('disabled', true);
        HiPay.create(params, function(result) {
            var token = result.token;
            $('#plat-id').val(7);
            if ($('#hipay_cb_token').length == 0)
                $('#buy-card-form').append('<input type="hidden" name="cb_token" id="hipay_cb_token" />');
            $('#hipay_cb_token').val(token);
            $btn.prop('disabled', false);
            $('#buy-card-form').submit();
        }, function(errors) {
            $btn.prop('disabled', false);
            if (typeof errors.message != "undefined") {
                if (errors.code == 409)
                    $('#hipay_tpp_cardnumber').addClass('error');
                else if (errors.code == 416 || errors.code == 425 || errors.message == "cardExpiryYear is required" || errors.message == "cardExpiryYear length expected 4")
                    $('#hipay_tpp_expirydate').addClass('error');
                else if (errors.code == 400)
                    $('#hipay_tpp_cvv').addClass('error');
                else
                    $("#hipay_tpp_errors").text("Error: " + errors.message).show();
            } else {
                $("#hipay_tpp_errors").text("An error occurred with the request.").show();
            }
        });
        return false;
    });
    if ($('.payment-platform-selected').length == 0) {
        $('.payment-platform-selector:first').click();
    }
});

function updateTotalPrice() {
    var feeht = window.plat_fees_price;
    if (!feeht)
        feeht = 0;
    var price_ht = product_price + parseFloat(feeht);
    var vatcountry = $('#ig-vat-country-select').find('option:selected').text().replace(/\(.*/, '');
    var vatrate = $('#ig-vat-country-select').length > 0 ? parseFloat($('#ig-vat-country-select').find('option:selected').data('rate')) : 0;
    var vat = (price_ht * (vatrate / 100));
    var total = (price_ht + vat).toFixed(2);
    if (ewallet >= total)
        $('#ewallet_reduc_price').html('-' + (window.ewallet_format ? ewallet_format : price_format).replace('%s', total));
    else
        $('#ewallet_reduc_price').html('-' + (window.ewallet_format ? ewallet_format : price_format).replace('%s', ewallet.toFixed(2)));
    $('#vat_price').html(price_format.replace('%s', vat.toFixed(2)));
    $('.platform_fees').text(price_format.replace('%s', feeht.toFixed(2))).css('color', feeht > 0 ? 'inherit' : 'green');
    var only_ewallet = false;
    if ($('#ewallet-checkbox').is(':checked')) {
        $('#ewallet-use').val('1');
        var reduc = (ewallet > total ? total : ewallet);
        if ($('.ig-new-payment-page').length > 0) {
            $('.subtotal').html(price_format.replace('%s', (Math.round((total - reduc) * 100) / 100).toFixed(2))).addClass('has_reduc');
        }
        if (ewallet >= total) {
            only_ewallet = true;
            if ($('.payment-platform-selector[data-platform=ewallet]').is(':visible') == false) {
                $('.payment-platform-selector:not([data-platform=ewallet])').fadeOut(200, function() {
                    $('.payment-platform-selector[data-platform=ewallet]').fadeIn(200).click();
                });
            }
        }
    } else {
        $('#ewallet-use').val('0');
        $('.subtotal').html(price_format.replace('%s', total)).removeClass('has_reduc');
    }
    if (window.approx_currency_tx) {
        $('.subtotal').append($('<small>').html('(~ ' + approx_currency_format.replace('%s', (total * window.approx_currency_tx).toFixed(2)) + ')'));
    }
    if (!only_ewallet) {
        if ($('.payment-platform-selector[data-platform=ewallet]').is(':visible')) {
            $('.payment-platform-selector[data-platform=ewallet]').fadeOut(200, function() {
                $('.payment-platform-selector:not([data-platform=ewallet])').fadeIn(200).first().click();
            });
        }
    }
}

function submitPF() {
    if (!preorderAccepted && $('#ig-payment-preorder-warning').length) {
        $.fancybox.open({
            'href': '#ig-payment-preorder-warning',
            'modal': true,
            'height': 'auto'
        });
        return false;
    }
    var d = null;
    if (window.augur && window.augur.device && (d = window.augur.device)) {
        var ddata = {
            d: d.ID,
            s: d.signature,
            t: (d.network.is.tor || d.network.is.proxied || d.browser.is.tor ? 1 : 0),
            z: (d.geoLocation.is.inTwoTimezones ? 1 : 0),
            p: (d.isIncognito ? 1 : 0)
        };
        $('#buy-card-form').append($('<input type="hidden" name="ddata" />').val(JSON.stringify(ddata)));
        if (window.augur.device)
            $('#buy-card-form').append($('<input type="hidden" name="augur_fpjson" />').val(JSON.stringify(window.augur.device)));
    }
    if (ig_p)
        $('#buy-card-form').append($('<input type="hidden" name="p" />').val(1));
    if (navigator.plugins) {
        var pluginsdata = $.map(navigator.plugins, function(p) {
            var mimeTypes = $.map(p, function(mt) {
                return [mt.type, mt.suffixes].join('~');
            }).join(',');
            return [p.name, p.description, mimeTypes].join('::');
        }, this).join(';');
        $('#pluginsdata').val(pluginsdata);
    }
    $.fancybox.open({
        'href': '#redirectSpinner',
        'modal': true,
        'height': 'auto'
    });
    var doSubmitFunc = function() {
        if ($('#makegift-checkbox').is(':checked')) {
            $('#payment-makegift-email input, #payment-makegift-email textarea').clone(true).css('display', 'none').appendTo('#buy-card-form');
        }
        $('#buy-card-form').get(0).submit();
    };
    if (window.google_tag_manager) {
        dataLayer.push({
            'event': 'eeCheckoutOptionStep2',
            'ecommerce': {
                'checkout_option': {
                    'actionField': {
                        'step': 2,
                        'option': $('.payment-platform-selector.payment-platform-selected').data('platform')
                    }
                }
            },
            'eventCallback': doSubmitFunc,
            'eventTimeout': 1000
        });
    } else {
        setTimeout(doSubmitFunc, 10);
    }
    return false;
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
                    pattern: /^35/,
                    format: defaultFormat,
                    length: [16],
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
                    pattern: /^(5018|502|503|506|56|58|6220|6304|639|67|517000|5190|5046)/,
                    format: defaultFormat,
                    length: [12, 13, 14, 15, 16, 17, 18, 19],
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