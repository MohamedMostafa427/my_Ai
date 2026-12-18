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
/*! fancyBox v2.1.5 fancyapps.com | fancyapps.com/fancybox/#license */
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
            const $availableIn = $('#ig-pm-morefilters input[name="available_in"]');
            $availableIn.val($availableIn.data('initial-value'));
            $('#ig-pm-available-in-select').val($availableIn.data('initial-value'));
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
                        let $li = $('<div class="item force-badge">' +
                            '<a class="cover video">' +
                            '<div class="fallback"></div>' +
                            '<picture>' +
                            '<img class="picture" />' +
                            '</picture>' +
                            (!hit.platforms.includes('1') ? platformIcon : '') +
                            (hit.discount && hit.discount < 100 ? '<div class="discount"></div>' : '') +
                            '</a>' +
                            '<div class="information">' +
                            '<div class="name"></div>' +
                            (hit.price ? '<div class="price"></div>' : '') +
                            '</div>' +
                            '</div>').data('price', hit.price).data('region', hit.region);
                        $li.addClass(i <= 3 && content.hits.length > 8 ? 'categoryBest item' : 'item').fadeIn(300);
                        const $picture = $li.find('.picture');
                        $picture.attr('src', '/themes/igv2/images/lazy.svg');
                        const image = new Image();
                        image.src = hit.cover.replace('157x218', '380x218');
                        image.onload = function() {
                            $picture.attr('src', image.src + '?v=' + hit.updated_at);
                        }
                        $li.find('a').attr('href', hit.url);
                        if (hit.url_target) {
                            $li.find('a').attr('target', hit.url_target);
                        }
                        let price = hit.price;
                        if (price) {
                            price = parseFloat(price);
                            if (currency_tx) {
                                price = price * currency_tx;
                            }
                            price = currency_format.replace('%s', price.toFixed(2));
                        }
                        let fullName = hit.name;
                        if (hit.region != 'Worldwide') {
                            fullName += ' - ' + hit.region;
                        }
                        $li.find('.price').html(price ? price : 'N/A');
                        $li.find('.discount').text(hit.discount > 0 && hit.discount < 100 ? -hit.discount + '%' : 'N/A');
                        $li.find('.name,.fallback').text(fullName).attr('title', fullName);
                        if (hit.is_dlc == 1) {
                            $li.find('.name').prepend('<span class="dlc">DLC ');
                        }
                        if (hit.preorder == 1) {
                            $li.find('.name').prepend('<span class="preorder ">' + window.globalLangs._LANGUAGES_PRODUCT_BADGE_PREORDER_);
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
}(window.jQuery);;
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
        $('#ig-pm-available-in-select').val(window.defaultCountryCode).trigger('change');
        $('#ig-pm-available-in-checkbox').prop('checked', true);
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
            if ($('#search-category').val().length > 0 || $('#ig-search-sortby').val() != '' || $('#search-type').val() != '' || $('#search-platform').val() != '' || $('#game-type').val() != window.defaultGameType || $('#ig-pm-available-in-select').val() != window.defaultCountryCode || !$('#ig-pm-available-in-checkbox').prop('checked') || $('input[name="instock"]').prop('checked') || $('#min-price').data('default') != $('#min-price').val() || $('#max-price').data('default') != $('#max-price').val()) {
                $resetFiltersButton.show();
            } else {
                $resetFiltersButton.hide();
            }
        }
    }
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
            },
            error: function(xhr, errorstr) {
                if (errorstr == 'parsererror' && xhr.status == 200)
                    window.location.reload();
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
    var $bubbleContainer = $('#bubbleContainer');
    if ($bubbleContainer.length == 0)
        $bubbleContainer = $('<div id="bubbleContainer">').appendTo('body');
    var $b = $('<div class="bubble" style="display: none">').html(text).appendTo($bubbleContainer).fadeIn();
    setTimeout(function() {
        $b.fadeOut();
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
        if (window.user.isAuthenticated) {
            $(this).toggleClass('active');
        }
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
    if ($body.hasClass('neon')) {
        $('.neon-toggle').addClass('checked');
    } else {
        $('.neon-toggle').removeClass('checked');
    }
    $('.switch-theme').click(function() {
        $body.toggleClass('neon');
        $('.neon-toggle').toggleClass('checked');
        if ($body.hasClass('neon')) {
            $.cookie('neon', 1, {
                path: '/',
                expires: 365
            });
        } else {
            $.removeCookie('neon', {
                path: '/'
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
    const isSpecialContest = window.isSpecialContest,
        isIgOnly = window.isIgOnly;
    let isParticipating = window.isParticipating,
        scroller = false,
        tryCounter = 0,
        twitchFollowData = null,
        discordFollowData = null,
        cur_action = {
            'ig-contest-social-facebook': 'verify_fb_like',
            'ig-contest-social-twitter': 'action_follow_ig_tw',
            'ig-contest-social-instagram': 'action_follow_ig_instagram',
            'ig-contest-social-youtube': 'action_follow_ig_yt',
            'ig-contest-social-twitch': 'action_follow_ig_twitch',
            'ig-contest-social-partner-instagram': 'action_follow_partner_instagram',
            'ig-contest-social-partner-fb': 'action_follow_partner_fb',
            'ig-contest-social-partner-tw': 'action_follow_partner_tw',
            'ig-contest-social-partner-youtube': 'action_follow_partner_yt',
            'ig-contest-social-partner-twitch': 'action_follow_partner_twitch',
            'ig-contest-social-partner-tiktok': 'action_follow_partner_tiktok',
            'ig-contest-social-partner-discord': 'action_follow_partner_discord',
            'ig-contest-social-facebook-share': 'action_share_fb',
            'ig-contest-social-twitter-share': 'action_share_tw'
        };
    if (isSpecialContest && isIgOnly) {
        stepValidator(true);
    }
    let ctr = $('.ig-contest-countdown');
    if (ctr.length > 0) {
        let cur_date = new Date(ctr.data('current-date') * 1000 - 15).getTime();
        let end_date = new Date(ctr.data('end-date') * 1000).getTime();
        let pad = function(nb) {
            return (nb < 10 ? '0' + nb : nb);
        }
        let interval = null;
        interval = setInterval(function() {
            cur_date += 1000;
            let diff = ((end_date - cur_date) / 1000);
            if (diff < 0) {
                clearInterval(interval);
                if ($('.ig-contest-countdown-days').text() != '--') {
                    setTimeout(function() {
                        window.location.reload();
                    }, 10000);
                }
                return;
            }
            let days_left = parseInt(diff / 86400);
            diff = diff % 86400;
            let hours_left = parseInt(diff / 3600);
            diff = diff % 3600;
            let minutes_left = parseInt(diff / 60);
            diff = parseInt(diff % 60);
            $('.ig-contest-countdown-days').text(pad(days_left));
            $('.ig-contest-countdown-hours').text(pad(hours_left));
            $('.ig-contest-countdown-minutes').text(pad(minutes_left));
            $('.ig-contest-countdown-seconds').text(pad(diff));
        }, 1000);
    }
    $('.ig-contest-social-icons-link').click(function(e) {
        const $this = $(this);
        if ($this.hasClass('participated'))
            return false;
        if (isSpecialContest) {
            if (window.signup_url) {
                showRegister(function(data) {
                    window.signup_url = null;
                    $.fancybox.close();
                    $('meta[name=ig-usid]').attr('content', data.usid);
                });
                return false;
            }
        }
        tryCounter += 1;
        if (!isParticipating && !isSpecialContest) {
            if (tryCounter >= 2) {
                $('html, body').animate({
                    scrollTop: $('.ig-contest-product-choice').offset().top
                }, 'swing');
            }
            if ($('.ig-contest-game-preview').is(':visible'))
                $('.ig-contest-submit').pulse({
                    times: 3,
                    duration: 200
                });
            else
                $('.ig-contest-product-choice').pulse({
                    times: 3,
                    duration: 200
                });
            e.stopImmediatePropagation();
            return false;
        }
    });
    $('.ig-contest-social-facebook').click(function() {
        const $this = $(this);
        if ($this.hasClass('participated'))
            return false;
        if ($(this).data('action') == 'like') {
            $this.data('disabled', 1);
            const validationCallback = function() {
                $.ajax({
                    url: window.location.href,
                    type: 'post',
                    data: {
                        process: 'verify_fb_like',
                        usid: $('meta[name=ig-usid]').attr('content')
                    },
                    dataType: 'json'
                });
            }
            FB.getLoginStatus(function(data) {
                if (data.status != "connected") {
                    FB.login(function(response) {
                        if (response.authResponse) {
                            handleSocialClick($this, validationCallback);
                        } else {
                            alert(window.fbconnect_fail);
                            $this.removeClass('participated').data('disabled', false);
                        }
                    }, {
                        scope: 'email,user_location,user_likes,user_birthday,user_friends'
                    });
                } else {
                    handleSocialClick($this, validationCallback);
                }
            });
        } else if ($(this).data('action') == 'share') {
            FB.ui({
                method: 'feed',
                name: 'Instant-Gaming.com',
                link: 'http://www.instant-gaming.com',
                description: "I just won {game} for free on Instant-Gaming.com !!".replace('{game}', $('.ig-contest-contest-cover img').attr('name')),
                picture: 'http://www.instant-gaming.com' + $('.ig-contest-contest-cover img').attr('src')
            }, function(response) {
                if (response && response.post_id) {
                    $('.postFb').addClass('done').prepend('<b>✓</b>');
                    if (window.dataLayer)
                        dataLayer.push({
                            'event': 'GAEvent',
                            'dlEventCategory': 'Feedback',
                            'dlEventAction': 'Share Facebook'
                        });
                    else if (window.ga)
                        ga('send', 'event', 'Feedback', 'Share Facebook');
                }
            });
        }
    });
    $('.ig-contest-social-instagram, .ig-contest-social-partner-instagram, .ig-contest-social-tiktok, .ig-contest-social-partner-tiktok').click(function() {
        const $this = $(this);
        if ($this.hasClass('participated')) {
            return false;
        }
        if ($this.hasClass('participated')) {
            $this.removeClass('participated');
        }
        let isForTiktok = $this.attr('class').includes('tiktok'),
            process = isForTiktok ? 'tiktok_follow' : 'instagram_follow',
            isPartnerRow = $this.attr('class').includes('partner'),
            className = $this.data('type'),
            action = cur_action[className];
        handleSocialClick($this, function() {
            $.ajax({
                url: window.location.href,
                type: 'POST',
                data: {
                    process: process,
                    data: action,
                    usid: $('meta[name=ig-usid]').attr('content')
                },
                dataType: 'JSON'
            });
        });
    });
    $('.ig-contest-social-twitter,.ig-contest-social-partner-tw').click(function() {
        const $this = $(this);
        if ($this.hasClass('participated'))
            return false;
        let targetPartner = $this.hasClass('ig-contest-social-twitter') ? false : true;
        if ($this.data('action') == 'follow') {
            $.oauthpopup({
                path: '?auth_twitter=1' + ($this.hasClass('ig-contest-social-partner-tw') ? '&partner_tw=1' : ''),
                callback: function() {
                    if (targetPartner) {
                        if (window.validateTwitterData) {
                            if (validateTwitterData.verified) {
                                if (isSpecialContest) {
                                    if (targetPartner) {
                                        $('.ig-contest-like-partner').find('a').addClass('participated').fadeIn(600);
                                    } else {
                                        $('.ig-contest-like-ig').find('a').addClass('participated').fadeIn(600);
                                    }
                                    stepValidator(true);
                                }
                                return false;
                            } else {
                                alert(validateTwitterData.msg);
                            }
                        }
                        $this.removeClass('participated').data('disabled', false);
                    } else {
                        handleSocialClick($this, function() {
                            $.ajax({
                                url: window.location.href,
                                type: 'POST',
                                data: {
                                    process: 'tw_follow',
                                    data: 'action_follow_ig_tw',
                                    usid: $('meta[name=ig-usid]').attr('content')
                                },
                                dataType: 'JSON'
                            });
                        });
                    }
                }
            });
        } else if ($this.data('action') == 'post') {
            $this.addClass('participated').data('disabled', 1);
            let text = "I just won {game} for free on Instant-Gaming.com !!".replace('{game}', $('.ig-contest-contest-cover img').attr('name'));
            this.href = 'https://twitter.com/intent/tweet?' + 'text=' + encodeURIComponent(text.length > 116 ? text.substr(0, 114) + '..' : text) + '&' + 'url=' + encodeURIComponent('https://www.instant-gaming.com');
            return true;
        }
        return false;
    });
    $('.ig-contest-social-twitch, .ig-contest-social-partner-twitch').click(function() {
        const $this = $(this);
        if ($this.hasClass('participated')) {
            return false;
        }
        let targetPartner = !$this.hasClass('ig-contest-social-twitch'),
            className = $this.hasClass('ig-contest-social-twitch') ? 'ig-contest-social-twitch' : 'ig-contest-social-partner-twitch';
        handleSocialClick($this, function() {
            $.ajax({
                url: window.location.href,
                method: 'POST',
                dataType: 'JSON',
                data: {
                    process: 'twitch_follow',
                    data: cur_action[className],
                    usid: $('meta[name=ig-usid]').attr('content')
                },
            });
        });
    });
    $('.follow-button').on('click', () => {
        if (null !== twitchFollowData) {
            twitchFollowData.canTrigger = true;
        }
        if (null !== discordFollowData) {
            discordFollowData.canTrigger = true;
        }
    });
    $(window).focus(() => {
        if (null !== twitchFollowData && twitchFollowData.canTrigger && !twitchFollowData.isProcessing) {
            twitchFollowData.isProcessing = true;
            if ($.fancybox.getInstance() && $.fancybox.getInstance().isVisible) {
                $.fancybox.close();
            }
            let className = twitchFollowData.isTargetingPartner ? 'ig-contest-social-partner-twitch' : 'ig-contest-social-twitch';
            $.ajax({
                url: '/' + window.user.lang + '/user/me',
                method: 'POST',
                data: {
                    process: 'verify_twitch_follow',
                    user_id: twitchFollowData.userId,
                    twitch_token: twitchFollowData.token,
                    channel_id: twitchFollowData.channelId,
                    usid: $('meta[name=ig-usid]').attr('content'),
                    targetPartner: twitchFollowData.isTargetingPartner
                },
                dataType: 'JSON',
            }).done((data) => {
                if (data.success) {
                    if (isSpecialContest) {
                        if (twitchFollowData.isTargetingPartner) {
                            $('.ig-contest-like-partner').find('a').addClass('participated').fadeIn(600);
                        } else {
                            $('.ig-contest-like-ig').find('a').addClass('participated').fadeIn(600);
                        }
                        stepValidator(true);
                    }
                    $(`.${className}`).addClass('participated').data('disabled', true).find('div').addClass('participated');
                    $.ajax({
                        url: window.location.href,
                        method: 'POST',
                        data: {
                            process: 'twitch_follow',
                            data: cur_action[className],
                            usid: $('meta[name=ig-usid]').attr('content')
                        },
                        dataType: 'JSON'
                    }).done(() => {
                        twitchFollowData = null;
                    });
                } else {
                    let errorMessage = window.twitchFollowErrorMessage || 'It seems you\'re not following this twitch account, please try again';
                    alert(errorMessage);
                    twitchFollowData = null;
                    $(`.${className}`).removeClass('participated').data('disabled', false).find('div').removeClass('participated');
                }
            });
        }
        if (null !== discordFollowData && discordFollowData.canTrigger && !discordFollowData.isProcessing) {
            discordFollowData.isProcessing = true;
            if ($.fancybox.isOpen) {
                $.fancybox.close();
            }
            let className = 'ig-contest-social-partner-discord';
            $(`.${className}`).addClass('participated').data('disabled', true).find('div').addClass('participated');
            $.ajax({
                url: window.location.href,
                method: 'POST',
                data: {
                    process: 'verify_discord_follow',
                    usid: $('meta[name=ig-usid]').attr('content')
                },
                dataType: 'JSON',
            }).done((data) => {
                if (!data.success) {
                    let errorMessage = window.discordFollowErrorMessage || 'It seems you\'re not following this discord server, please try again';
                    alert(errorMessage);
                    $(`.${className}`).removeClass('participated').data('disabled', false).find('div').removeClass('participated');
                }
            });
            discordFollowData = null;
        }
    });
    $('.ig-contest-social-partner-fb').click(function() {
        const $this = $(this);
        if ($this.hasClass('participated'))
            return false;
        if ($this.data('action') == 'like') {
            $this.addClass('participated').data('disabled', 1);
            FB.getLoginStatus(function(data) {
                if (data.status != "connected") {
                    FB.login(function(response) {
                        if (response.authResponse) {
                            verifyPartnerFbLike($this.attr('href'));
                        } else {
                            alert(window.fbconnect_fail);
                            $this.removeClass('participated').data('disabled', false);
                        }
                    }, {
                        scope: 'email,user_location,user_likes,user_birthday,user_friends'
                    });
                } else {
                    verifyPartnerFbLike($this.attr('href'));
                }
            });
        }
        return false;
    });
    $('.ig-contest-social-youtube, .ig-contest-social-partner-youtube').click(function() {
        const $this = $(this);
        if ($this.hasClass('participated')) {
            return false;
        }
        let data = $this.hasClass('ig-contest-social-youtube') ? 'action_follow_ig_yt' : 'action_follow_partner_yt';
        let targetPartner = $this.hasClass('ig-contest-social-youtube') ? false : true;
        handleSocialClick($this, function() {
            $.ajax({
                url: window.location.href,
                type: 'post',
                data: {
                    process: 'youtube_follow',
                    data: data,
                    usid: $('meta[name=ig-usid]').attr('content')
                },
                dataType: 'json'
            });
        }, true);
    });
    $('.ig-contest-ytverify-button').click(function() {
        const $this = $(this);
        let $btn = $('.yt-target');
        let channel_id = $btn.data('channelid');
        let target = $btn.hasClass('ig-contest-social-youtube') ? 'ig-contest-social-youtube' : 'ig-contest-social-partner-youtube';
        let origtext = $this.text();
        if (!window.gapi) {
            alert("It seems you have an extension that prevents YouTube Javascript from running. If you want to use Youtube connect, please disable this extension (Adblock, ABP...).");
            return false;
        }
        $btn.addClass('participated').data('disabled', 1).removeClass('yt-target');
        $this.text('Loading...').prop('disabled', true);
        if ($btn.data('action') == 'follow') {
            gapi.auth.signIn({
                'scope': 'https://www.googleapis.com/auth/youtube.readonly',
                'cookiepolicy': 'single_host_origin',
                'callback': function(authResult) {
                    if (authResult['status']['signed_in'] && authResult['status']['method'] == 'PROMPT') {
                        let access_token = authResult.access_token;
                        setTimeout(function() {
                            $.ajax({
                                url: window.location.href,
                                type: 'post',
                                data: {
                                    process: 'verify_youtube_follow',
                                    access_token: access_token,
                                    usid: $('meta[name=ig-usid]').attr('content'),
                                    target: cur_action[target],
                                    channel_id: channel_id
                                },
                                dataType: 'json',
                                success: function(res) {
                                    if (res.success) {
                                        $.fancybox.close();
                                        if (isSpecialContest) {
                                            if (targetPartner) {
                                                $('.ig-contest-like-partner').find('a').addClass('participated').fadeIn(600);
                                            } else {
                                                $('.ig-contest-like-ig').find('a').addClass('participated').fadeIn(600);
                                            }
                                            $this.text(origtext).prop('disabled', false);
                                            stepValidator(true);
                                        }
                                        return false;
                                    } else {
                                        $btn.removeClass('participated').data('disabled', false);
                                        $this.text(origtext).prop('disabled', false);
                                        $.fancybox.close();
                                        alert(window.yt_like_error);
                                    }
                                },
                                error: function(e) {
                                    $btn.removeClass('participated').data('disabled', false);
                                    $this.text(origtext).prop('disabled', false);
                                    $.fancybox.close();
                                    alert('Il semblerait que vous ne soyez pas abonné à la chaine youtube');
                                }
                            });
                        }, 3000);
                    } else if (authResult['status']['signed_in'] == false) {
                        $btn.removeClass('participated').data('disabled', false);
                        $this.text(origtext).prop('disabled', false);
                        $.fancybox.close();
                    }
                }
            });
        }
        return false;
    });
    $('.ig-contest-social-discord, .ig-contest-social-partner-discord').click(function() {
        const $this = $(this);
        if ($this.hasClass('participated')) {
            return false;
        }
        if ($this.data('action') === 'follow') {
            $.oauthpopup({
                path: '?auth_discord=1',
                windowOptions: 'location=0,status=0,width=800,height=800',
                callback: function() {
                    if (window.validateDiscordData) {
                        if (window.validateDiscordData.verified) {
                            $this.addClass('participated').data('disabled', true).find('div').addClass('participated');
                        } else {
                            $.fancybox.open({
                                src: '#ig-contest-partner-discord-fancybox',
                            });
                            discordFollowData = {
                                isProcessing: false,
                                canTrigger: false
                            };
                        }
                    } else {
                        if (!window.isUserLogged) {
                            alert(window.notAuthenticatedErrorMessage);
                            window.location.reload();
                            return false;
                        }
                        let errorMessage = window.discordFollowErrorMessage || 'It seems you\'re not following this discord server, please try again';
                        alert(errorMessage);
                    }
                }
            });
        }
        return false;
    });
    $('.ig-contest-extbrowser-verify').click(function() {
        const $this = $(this);
        if ($this.hasClass('participated'))
            return false;
        $this.addClass('participated').data('disabled', 1);
        if (navigator.userAgent.indexOf("Firefox") != -1)
            $this.prop('href', 'https://addons.mozilla.org/en-US/firefox/addon/instant-gaming/');
        else
            $this.prop('href', 'https://chrome.google.com/webstore/detail/instant-gaming/lbnoedlobifdhbpjkcfhcbdcjhampmne');
        let i = 0;
        let myTimer = setInterval(function() {
            i++;
            $.ajax({
                method: 'post',
                url: window.location.href,
                data: {
                    process: 'verify_extbrowser',
                    usid: $('meta[name=ig-usid]').attr('content')
                },
                dataType: 'json'
            }).done(function(data) {
                if (data.success) {
                    if (isSpecialContest) {
                        $('.ig-contest-like-ig').find('a').addClass('participated').fadeIn(600);
                        stepValidator(true);
                    }
                    $this.addClass('participated').data('disabled', 1);
                    clearInterval(myTimer);
                } else {
                    $this.removeClass('participated').data('disabled', false);
                    if (i == 36 || data.error) {
                        clearInterval(myTimer);
                        $this.removeClass('loading');
                    }
                }
            });
        }, 5000);
    });
    $('.ig-contest-product-choice .validate').on('click', function() {
        $('#ig-contest-url-input').pulse({
            times: 3,
            duration: 200
        });
        return false;
    });
    $(document).ready(function() {
        $('.blink-has-won').pulse({
            times: 3,
            duration: 100
        });
    });
    $(document).ready(function() {
        $('.lost-gift').pulse({
            times: 3,
            duration: 350
        });
    });
    $('.ig-contest-product-choice').on('click', '.ig-contest-submit', function() {
        if (window.signup_url) {
            showRegister(function(data) {
                window.signup_url = null;
                $.fancybox.close();
                $('meta[name=ig-usid]').attr('content', data.usid);
                $('.ig-contest-submit').click();
            });
            return false;
        }
        let prod_id = $('#ig-contest-selected-prod-id').val();
        $.ajax({
            url: window.location.href,
            method: 'POST',
            data: {
                process: 'participate',
                prod_id: prod_id,
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json'
        }).done(function(data) {
            if (data.success) {
                isParticipating = true;
                $('.ig-contest-submit').remove();
                $('.ig-contest-participated').show();
                $('.ig-contest-product-choice').slideUp();
                $('.ig-contest-banner').addClass('ig-contest-banner-participated');
                $('.ig-contest-games-best').slideUp();
                $('.ig-contest-increase-wrapper').slideDown();
                $('.ig-contest-contest').addClass('has-participation');
                if (window.after_signup_callback)
                    window.location.reload();
            } else {
                alert(data.msg);
            }
        });
        return false;
    });
    if ($('.ig-contest-special').length) {
        $('.ig-contest-special').removeClass('ig-contest-banner ig-contest-banner-participated');
    }
    $('.ig-contest-submit-special').click(function() {
        if (!$(this).hasClass('ready')) {
            return false;
        }
        if ((isIgOnly && $('.contest-part.instantgaming').find('.participated').length > 0) || ($('.contest-part.instantgaming').find('.participated').length > 0 && $('.contest-part.partners').find('.participated').length > 0)) {
            if (window.signup_url) {
                showRegister(function(data) {
                    window.signup_url = null;
                    $.fancybox.close();
                    $('meta[name=ig-usid]').attr('content', data.usid);
                    $('.ig-contest-submit-special').click();
                });
                return false;
            }
            let igClassName = [];
            let dataToSend = [];
            $('.participated').each(function() {
                igClassName.push($(this).data('type'));
            });
            $.each(igClassName, function(cle, value) {
                cle = value;
                if (cur_action[cle])
                    dataToSend.push(cur_action[cle]);
            });
            if ($.inArray('verify_fb_like', dataToSend) !== -1) {
                verifyFbLike(false);
                dataToSend.splice($.inArray('verify_fb_like', dataToSend), 1, 'action_follow_ig_fb');
            }
            $.ajax({
                url: window.location.href,
                method: 'POST',
                data: {
                    process: 'participate',
                    prod_id: null,
                    usid: $('meta[name=ig-usid]').attr('content'),
                    data: dataToSend
                },
                dataType: 'json'
            }).done(function(data) {
                if (data.success) {
                    $('#ig-contest-nbpoints').css('display', 'none');
                    $('.ig-contest-main-wrapper').slideUp(600, function() {
                        $('.ig-contest-bonus').fadeIn(400);
                        const $contestThanksContainer = $('.contest-thanks');
                        $contestThanksContainer.fadeIn(400, function() {
                            if (window.after_signup_callback) {
                                window.location.reload();
                            } else {
                                $('html, body').animate({
                                    scrollTop: $contestThanksContainer.offset().top - 100
                                }, 250);
                                $contestThanksContainer.pulse({
                                    times: 3,
                                    duration: 500
                                });
                            }
                        });
                    });
                } else {
                    alert(data.msg);
                }
            });
        }
        return false;
    });
    $('.ig-contest-social-facebook-share').on('click', function() {
        const $this = $(this);
        if ($this.hasClass('participated'))
            return false;
        FB.ui({
            method: 'feed',
            link: window.location.href
        }, function(response) {
            if (response && (!response.error_code && !response.error_message)) {
                if ($this.data('action') == 'post') {
                    $this.addClass('participated').data('disabled', 1);
                    stepValidator(false);
                    $.ajax({
                        url: window.location.href,
                        type: 'post',
                        data: {
                            process: 'validate_fb_sharing',
                            data: 'action_share_fb',
                            usid: $('meta[name=ig-usid]').attr('content')
                        },
                        dataType: 'json'
                    });
                }
            }
        });
        return false;
    });
    $('.ig-contest-social-twitter-share').on('click', function() {
        const $this = $(this);
        if ($this.hasClass('participated'))
            return false;
        let text = window.twitter_share_text;
        this.href = 'https://twitter.com/intent/tweet?' + 'text=' + encodeURIComponent(text.length > 232 ? text.substr(0, 228) + '..' : text) + '&' + 'url=' + encodeURIComponent(window.location.href);
        if ($this.data('action') == 'post') {
            $this.addClass('participated').data('disabled', 1);
            stepValidator(false);
            $.ajax({
                url: window.location.href,
                type: 'post',
                data: {
                    process: 'validate_tw_sharing',
                    data: 'action_share_tw',
                    usid: $('meta[name=ig-usid]').attr('content')
                },
                dataType: 'json'
            });
        }
    });
    $('.ig-contest-cgu-fancybox').on('click', function(e) {
        if (window.isMobile) {
            return true;
        }
        e.preventDefault();
        $.fancybox.open({
            src: $(e.target).attr('href'),
            type: 'iframe',
            iframe: {
                preload: false
            }
        }, {
            baseClass: 'fancybox-iframe'
        });
    });
    const TWITCH_CLIENT_ID = '4gqjaizyhlijnkr34dfefm8dvko02f';

    function login_with_twitch() {
        let oauth_params = {
            response_type: 'token',
            client_id: TWITCH_CLIENT_ID,
            redirect_uri: window.location.protocol + '//' + window.location.host + '/tools/twitch_oauth_callback.php',
            scope: 'user:edit:follows user:read:follows user:read:subscriptions',
        };
        $.oauthpopup({
            path: 'https://id.twitch.tv/oauth2/authorize?' + new URLSearchParams(oauth_params).toString(),
            callback: function() {}
        });
    }

    function loadTwitchSDK(callback) {
        if (!window.TwitchJS) {
            let script = document.createElement('script');
            $('body').append(script);
            script.onload = callback;
            script.type = 'text/javascript';
            script.src = "/tools/twitch-js-2.0.0.b42.js";
        } else {
            callback();
        }
    }

    function stepValidator(scroll_down) {
        let igValidator = $('.contest-part.instantgaming').find('a').hasClass('participated');
        let isValidated = igValidator;
        if (!isIgOnly) {
            let partnerValidator = $('.contest-part.partners').find('a').hasClass('participated');
            isValidated = igValidator && partnerValidator;
        }
        if (isSpecialContest) {
            let necessaryPoints = !isIgOnly ? 2 : 1;
            let credit = 0;
            if ($('.contest-part.instantgaming').find('.participated').length > 0 && $('.contest-part.partners').find('.participated').length > 0) {
                credit = 2;
            } else if ($('.contest-part.instantgaming').find('.participated').length > 0 || $('.contest-part.partners').find('.participated').length > 0) {
                credit = 1;
            }
            if (credit >= necessaryPoints) {
                $('.ig-contest-nbpoints').removeClass('warning').addClass('success').text(window.canParticipateMessage).pulse({
                    times: 3,
                    duration: 200
                });
            } else {
                $('.ig-contest-nbpoints').pulse({
                    times: 3,
                    duration: 200
                });
            }
            if (scroll_down && isValidated) {
                const $confirmButton = $('.ig-contest-submit-special');
                if ($confirmButton.length > 0) {
                    if (scroll_down) {
                        window.scrollTo({
                            top: $confirmButton.offset().top - 300,
                            behavior: 'smooth'
                        });
                    }
                    $confirmButton.removeClass('disabled').addClass('ready').prop('disabled', false).pulse({
                        times: 3,
                        duration: 200
                    });
                }
            }
        }
    }

    function verifyFbLike(show_overlay) {
        $.ajax({
            url: window.location.href,
            type: 'post',
            data: {
                process: 'verify_fb_like',
                fbid: FB.getUserID(),
                fbtoken: FB.getAccessToken(),
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json',
            success: function(res) {
                if (res.success) {
                    if (isSpecialContest) {
                        $('.ig-contest-like-ig').find('a').addClass('participated').fadeIn(600);
                        stepValidator(true);
                    }
                    return false;
                } else if (show_overlay) {
                    $('.ig-socials-facebook,#facebook-wrapper').addClass('shadowed');
                    $('<div>').addClass('ig-minigame-overlay').appendTo('body').click(function(e, data) {
                        $(this).remove();
                        $('.ig-socials-facebook,#facebook-wrapper').removeClass('shadowed');
                        $fbw.css('z-index', 1000);
                        if (data && data.type == 'edge.create')
                            verifyFbLike(false);
                        else
                            $('.ig-contest-social-facebook').removeClass('participated').data('disabled', false);
                    });
                } else {
                    $('.ig-contest-social-facebook').removeClass('participated').data('disabled', false);
                }
            }
        });
    }

    function verifyPartnerFbLike(fb_link) {
        $.ajax({
            url: window.location.href,
            type: 'post',
            data: {
                process: 'verify_partner_fb_like',
                fbtoken: FB.getAccessToken(),
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json',
            success: function(res) {
                if (res.success) {
                    if (isSpecialContest) {
                        $('.ig-contest-like-partner').find('a').addClass('participated').fadeIn(600);
                        stepValidator(true);
                    }
                    return false;
                } else if (fb_link) {
                    let $lkdiv = $('<div class="ig-contest-partner-fb-like-box">');
                    $lkdiv.append($('<div class="fb-page" data-width="400" data-hide-cover="false" data-show-facepile="true" data-show-posts="false" data-hide-cta="true"></div>').attr('data-href', fb_link));
                    $('<div>').addClass('ig-minigame-overlay').appendTo('body').click(function(e) {
                        $lkdiv.remove();
                        $(this).remove();
                        verifyPartnerFbLike(false);
                    });
                    $('body').append($lkdiv);
                    FB.XFBML.parse($lkdiv.get(0));
                } else {
                    $('.ig-contest-social-partner-fb').removeClass('participated').data('disabled', false);
                }
            }
        });
    }
    window.fbAsyncInit2 = function() {
        if ($('.ig-contest-countdown').length > 0) {
            FB.Event.subscribe('edge.create', function(targetUrl) {
                $('.ig-minigame-overlay').trigger('click', {
                    type: 'edge.create',
                    url: targetUrl
                });
            });
            FB.Event.subscribe('edge.remove', function(targetUrl) {
                $('.ig-contest-social-facebook').removeClass('participated');
            });
        }
    };
    if (location.hash && location.hash.length > 0) {
        let page_params = Array.from(new URLSearchParams(location.hash.substring(1)).keys()).reduce((sum, value, index, arr) => {
            return Object.assign({
                [value]: new URLSearchParams(location.hash.substring(1)).get(value)
            }, sum);
        }, {});
        if (page_params.twitch_token) {
            loadTwitchSDK(function() {
                check_twitch_achievement(page_params.twitch_token);
            });
        }
    }

    function handleSocialClick($social, callback, isFastCheck = false) {
        $social.addClass('handling').data('disabled', 1).find('.button.call').addClass('button-loading');
        let timer;
        if (isFastCheck) {
            timer = Math.floor(Math.random() * 5) + 1;
        } else {
            timer = Math.floor(Math.random() * 10) + 4;
        }
        setTimeout(function() {
            callback($social);
            $social.removeClass('handling').find('.button.call').removeClass('button-loading');
            $social.addClass('participated');
            if (isSpecialContest) {
                stepValidator(true);
            }
        }, timer * 1000);
    }
});