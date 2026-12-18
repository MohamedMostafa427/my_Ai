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
            mapper = args.mapper;
        let currency_format = args.currency_format,
            $searchWrapper = $('.search-wrapper'),
            htmlGet = null;
        this.keyup(function() {
            const $this = $(this),
                query = $this.val().trim();
            if (0 === query.length) {
                return;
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
                $('#home-top-banner-wrapper').hide();
                $('.ig-mainwrapper').addClass('rounded');
                $('#ig-panel-center').empty().removeClass().append('<div class="search-wrapper search-container"></div>');
                $searchWrapper = $('.search-wrapper');
                $('.search-filters-container').removeClass('hidden');
            }
            index.search(query, {
                'hitsPerPage': 59,
                'filters': args.filters
            }, function(err, content) {
                if (content && content.query == $this.val()) {
                    let hits = [];
                    for (let i = 0; i < content.hits.length; i++) {
                        const hit = content.hits[i];
                        if (mapper) {
                            mapper(hit);
                        }
                        const shouldDisplayPrice = hit.price > 0 && (hit.is_delivered == 1 || hit.preorder == 1);
                        let $li = $('<div>' +
                            '<a class="cover">' +
                            '<div class="badge"></div>' +
                            '<img class="picture" />' +
                            '<div class="shadow">' +
                            (hit.discount && hit.discount < 100 ? '<div class="discount"></div>' : '') +
                            (shouldDisplayPrice ? '<div class="price"></div>' : '') +
                            '</div>' +
                            '</a>' +
                            '<div class="name"></div>' +
                            '</div>').data('dlc', hit.is_dlc).data('price', hit.price).data('region', hit.region);
                        $li.addClass('item force-badge');
                        const $picture = $li.find('.picture');
                        $picture.attr('src', '/themes/igv1/images/lazy.svg');
                        const image = new Image();
                        image.src = hit.cover.replace('157x218', '271x377');
                        image.onload = function() {
                            $picture.attr('src', image.src);
                        }
                        $li.find('a').attr('href', hit.url);
                        if (hit.url_target) {
                            $li.find('a').attr('target', hit.url_target);
                        }
                        if (hit.is_dlc == 1) {
                            $li.find('.cover').append('<img src="/themes/igv1/images/dlc.png" class="dlc" alt="DLC">');
                        }
                        let price = hit.price;
                        if (price) {
                            price = parseFloat(price);
                            if (currency_tx) {
                                price = price * currency_tx;
                            }
                            price = currency_format.replace('%s', price.toFixed(2));
                        }
                        $li.find('.price').html(price ? price : 'N/A');
                        $li.find('.discount').text(hit.discount > 0 && hit.discount < 100 ? -hit.discount + '%' : 'N/A');
                        $li.find('.name').text(hit.name);
                        $li.find('.badge').addClass(hit.platform_type);
                        hits.push($li);
                    }
                    const baseQueryUrl = $('#ig-search-form').attr('action') + '?query=' + content.query;
                    $('#ig-pm-filters input[name=query]').val(content.query);
                    window.history.pushState('', '', baseQueryUrl);
                    $searchWrapper.html($('<div class="search">').append(hits));
                    if (content.nbPages > 1) {
                        const $pagination = $('<ul class="pagination"></ul>').appendTo($searchWrapper),
                            numberOfPages = Math.ceil((parseInt(content.nbHits) - 59) / 60) + 1;
                        $pagination.append('<li class="selected">1</li>');
                        $pagination.append($('<li>').append($('<a>').attr('href', baseQueryUrl + '&page=2').text('2')));
                        if (content.nbPages >= 4) {
                            $pagination.append('<li class="selected">...</li>');
                        }
                        if (content.nbPages > 2) {
                            $pagination.append($('<li>').append($('<a>').attr('href', baseQueryUrl + '&page=' + numberOfPages).text(numberOfPages)));
                        }
                        $pagination.append($('<li>').append($('<a>').attr('href', baseQueryUrl + '&page=2').text('>')));
                    }
                    if (content.nbHits == 0) {
                        if (!htmlGet) {
                            $.get(window.location.pathname, {
                                noresult: 1,
                                ajax: 1
                            }, function(html) {
                                htmlGet = html;
                                $('.search-wrapper').html(htmlGet);
                            });
                        } else {
                            $('.search-wrapper').html(htmlGet);
                        }
                    }
                }
            });
        });
    };
}(window.jQuery);;
$(function() {
    let searchTimeout = null;
    $('.ig-pm-morefilters-grade').on('click', function() {
        let top = 7 + ((($(this).data('grade') / 10) - 1) * 34);
        $('#ig-pm-gradeselector').appendTo(this).css({
            'top': -top + 'px',
            'left': '-7px'
        }).show();
    }).on('mouseleave', function() {
        $('#ig-pm-gradeselector').hide();
    });
    $('#ig-pm-gradeselector a').on('click', function(e) {
        let $g = $(this).closest('.ig-pm-morefilters-grade');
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
        if ($('select[name=sort_by]').length > 0) {
            $(this).find('input[name=sort_by]').val($('select[name=sort_by]').val());
        }
        $(this).find('input[name=query]').val($('#ig-header-search-box-input').val());
        $(this).find('input[name=noreviews]').val($('#ck_noreviews').is(':checked') ? 1 : 0);
        $(this).find('input[name=noprice]').val($('#ck_noprice').is(':checked') ? 1 : 0);
        if ($('.search-wrapper').length > 0) {
            $('.ig-search-items').css('opacity', 0.5);
            $.get($(this).attr('action'), $(this).serialize() + '&ajax=1', function(html) {
                $('.search-wrapper').html(html);
                if ($('#ig-responsive-menu-button:visible').length > 0) {
                    $('#ig-responsive-menu-drop').prop('checked', false);
                }
            });
            window.history.pushState('', '', $('#ig-pm-filters').attr('action') + '?' + $(this).serialize());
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
            if (window.bxgraph && window.bxgraph.IDs)
                $('<input type="hidden" name="did" />').val(window.bxgraph.IDs.deviceID).appendTo($form_el);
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
        if (!$('.ajax-register').length) {
            $.fancybox.close();
            return false;
        }
        $('.ajax-register').show(0, function() {
            $.fancybox.update();
            if (isMobileResolution()) {
                let $fancybox = $('.fancybox-inner');
                $fancybox.animate({
                    scrollTop: $fancybox.height()
                }, 700);
            }
        });
        return false;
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
    $(document).on('click', '#ig-productbuy-login .signin-btn-apple', function() {
        AppleID.auth.signIn();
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
            },
            error: function(xhr, errorstr) {
                if (errorstr == 'parsererror' && xhr.status == 200)
                    window.location.reload();
            }
        });
        return false;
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
        if (window.google_tag_manager && $('#ig-productbuy-login').data('gtmtracking')) {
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
                    if (containerId.indexOf("GTM-") !== 0)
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
    if ($('#ig-loginbox-register-ajax-container').length > 0) {
        $('.ajax-register').hide();
        $('#ig-productbuy-login').data('gtmtracking', additional_params && additional_params.gtm_tracking ? true : null);
        $('#ig-loginbox-contactdetails').toggle(additional_params && additional_params.contact == 1 ? true : false);
        let beforeClose = null;
        if (modal && window.isMobile && !window.isUserAuthentified && additional_params && 'closeRedirection' in additional_params) {
            modal = false;
            beforeClose = function() {
                window.location = additional_params.closeRedirection;
                return false;
            }
        }
        $.fancybox.open({
            href: '#ig-loginbox-register-ajax-container',
            modal: modal,
            beforeClose: beforeClose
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
    var $b = $('<div class="black_bubble" style="display: none">').html(text).appendTo($bubbleContainer).fadeIn();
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
    $(window).on('scroll touchmove resize', function(e) {
        if (document.documentElement.clientWidth <= 1036) {
            $('body').toggleClass('tiny-header', $(document).scrollTop() > 45);
        } else {
            if ($('#ig-main-container').length > 0) {
                let main_container_pos = $('#ig-main-container').position().top;
                if ($(window).scrollTop() > main_container_pos) {
                    $('#backgroundLink').addClass('fixed');
                } else {
                    $('#backgroundLink').removeClass('fixed');
                }
            }
        }
    }).trigger('scroll');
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
        $('#ig-responsive-back').show();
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
    $('.fancybox, .ig-fancybox').fancybox();
    $('.ig-logged-link-darkmode').click(function() {
        $('body').toggleClass('darkmode');
        if ($('body').hasClass('darkmode'))
            $.cookie('ig_dm', 1, {
                path: '/',
                expires: 365
            });
        else
            $.removeCookie('ig_dm', {
                path: '/'
            });
    });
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
    $('#ig-lostpassword-post-new input[type=password], .account input[type=password], .ig-register input[type=password]').hideShowPassword(false, true, {
        wrapper: {
            element: '<div>',
            className: 'hideShowPassword-wrapper',
            enforceWidth: false,
            styles: {
                position: 'relative',
            },
            inheritStyles: ['display', 'verticalAlign', 'marginTop', 'marginRight', 'marginBottom', 'marginLeft'],
        },
        toggle: {
            element: '<button type="button">',
            className: 'hideShowPassword-toggle',
            styles: {
                position: 'absolute',
                top: '32% !important',
                right: '2% !important'
            },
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

function checkBirthdate() {
    var birthdate = $('#ig-birthdate').val().trim().replace(/^(\d{2})\/(\d{2})\/(\d{4})$/, "$2/$1/$3");
    var birthTimestamp = (new Date(birthdate).getTime() / 1000 | 0);
    var sixteenYearsAgo = ((Date.now() / 1000 | 0) - 86400 * 365 * 16);
    if (birthTimestamp > sixteenYearsAgo) {
        if ($('input[name=isBelowSixteen]').length == 0)
            $('<input type="hidden" name="isBelowSixteen" value="1">').insertAfter($('#ig-register-once'));
        $('.ig-register-parents-container').show().find('input[type=checkbox]').prop('required', true);
    } else {
        if ($('input[name=isBelowSixteen]').length > 0)
            $('input[name=isBelowSixteen]').remove();
        $('.ig-register-parents-container').hide();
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
/*!
 * Vue.js v2.5.16
 * (c) 2014-2018 Evan You
 * Released under the MIT License.
 */
! function(e, t) {
    "object" == typeof exports && "undefined" != typeof module ? module.exports = t() : "function" == typeof define && define.amd ? define(t) : e.Vue = t()
}(this, function() {
    "use strict";
    var y = Object.freeze({});

    function M(e) {
        return null == e
    }

    function D(e) {
        return null != e
    }

    function S(e) {
        return !0 === e
    }

    function T(e) {
        return "string" == typeof e || "number" == typeof e || "symbol" == typeof e || "boolean" == typeof e
    }

    function P(e) {
        return null !== e && "object" == typeof e
    }
    var r = Object.prototype.toString;

    function l(e) {
        return "[object Object]" === r.call(e)
    }

    function i(e) {
        var t = parseFloat(String(e));
        return 0 <= t && Math.floor(t) === t && isFinite(e)
    }

    function t(e) {
        return null == e ? "" : "object" == typeof e ? JSON.stringify(e, null, 2) : String(e)
    }

    function F(e) {
        var t = parseFloat(e);
        return isNaN(t) ? e : t
    }

    function s(e, t) {
        for (var n = Object.create(null), r = e.split(","), i = 0; i < r.length; i++) n[r[i]] = !0;
        return t ? function(e) {
            return n[e.toLowerCase()]
        } : function(e) {
            return n[e]
        }
    }
    var c = s("slot,component", !0),
        u = s("key,ref,slot,slot-scope,is");

    function f(e, t) {
        if (e.length) {
            var n = e.indexOf(t);
            if (-1 < n) return e.splice(n, 1)
        }
    }
    var n = Object.prototype.hasOwnProperty;

    function p(e, t) {
        return n.call(e, t)
    }

    function e(t) {
        var n = Object.create(null);
        return function(e) {
            return n[e] || (n[e] = t(e))
        }
    }
    var o = /-(\w)/g,
        g = e(function(e) {
            return e.replace(o, function(e, t) {
                return t ? t.toUpperCase() : ""
            })
        }),
        d = e(function(e) {
            return e.charAt(0).toUpperCase() + e.slice(1)
        }),
        a = /\B([A-Z])/g,
        _ = e(function(e) {
            return e.replace(a, "-$1").toLowerCase()
        });
    var v = Function.prototype.bind ? function(e, t) {
        return e.bind(t)
    } : function(n, r) {
        function e(e) {
            var t = arguments.length;
            return t ? 1 < t ? n.apply(r, arguments) : n.call(r, e) : n.call(r)
        }
        return e._length = n.length, e
    };

    function h(e, t) {
        t = t || 0;
        for (var n = e.length - t, r = new Array(n); n--;) r[n] = e[n + t];
        return r
    }

    function m(e, t) {
        for (var n in t) e[n] = t[n];
        return e
    }

    function b(e) {
        for (var t = {}, n = 0; n < e.length; n++) e[n] && m(t, e[n]);
        return t
    }

    function $(e, t, n) {}
    var O = function(e, t, n) {
            return !1
        },
        w = function(e) {
            return e
        };

    function C(t, n) {
        if (t === n) return !0;
        var e = P(t),
            r = P(n);
        if (!e || !r) return !e && !r && String(t) === String(n);
        try {
            var i = Array.isArray(t),
                o = Array.isArray(n);
            if (i && o) return t.length === n.length && t.every(function(e, t) {
                return C(e, n[t])
            });
            if (i || o) return !1;
            var a = Object.keys(t),
                s = Object.keys(n);
            return a.length === s.length && a.every(function(e) {
                return C(t[e], n[e])
            })
        } catch (e) {
            return !1
        }
    }

    function x(e, t) {
        for (var n = 0; n < e.length; n++)
            if (C(e[n], t)) return n;
        return -1
    }

    function R(e) {
        var t = !1;
        return function() {
            t || (t = !0, e.apply(this, arguments))
        }
    }
    var E = "data-server-rendered",
        k = ["component", "directive", "filter"],
        A = ["beforeCreate", "created", "beforeMount", "mounted", "beforeUpdate", "updated", "beforeDestroy", "destroyed", "activated", "deactivated", "errorCaptured"],
        j = {
            optionMergeStrategies: Object.create(null),
            silent: !1,
            productionTip: !1,
            devtools: !1,
            performance: !1,
            errorHandler: null,
            warnHandler: null,
            ignoredElements: [],
            keyCodes: Object.create(null),
            isReservedTag: O,
            isReservedAttr: O,
            isUnknownElement: O,
            getTagNamespace: $,
            parsePlatformTagName: w,
            mustUseProp: O,
            _lifecycleHooks: A
        };

    function N(e, t, n, r) {
        Object.defineProperty(e, t, {
            value: n,
            enumerable: !!r,
            writable: !0,
            configurable: !0
        })
    }
    var L = /[^\w.$]/;
    var I, H = "__proto__" in {},
        B = "undefined" != typeof window,
        U = "undefined" != typeof WXEnvironment && !!WXEnvironment.platform,
        V = U && WXEnvironment.platform.toLowerCase(),
        z = B && window.navigator.userAgent.toLowerCase(),
        K = z && /msie|trident/.test(z),
        J = z && 0 < z.indexOf("msie 9.0"),
        q = z && 0 < z.indexOf("edge/"),
        W = (z && z.indexOf("android"), z && /iphone|ipad|ipod|ios/.test(z) || "ios" === V),
        G = (z && /chrome\/\d+/.test(z), {}.watch),
        Z = !1;
    if (B) try {
        var X = {};
        Object.defineProperty(X, "passive", {
            get: function() {
                Z = !0
            }
        }), window.addEventListener("test-passive", null, X)
    } catch (e) {}
    var Y = function() {
            return void 0 === I && (I = !B && !U && "undefined" != typeof global && "server" === global.process.env.VUE_ENV), I
        },
        Q = B && window.__VUE_DEVTOOLS_GLOBAL_HOOK__;

    function ee(e) {
        return "function" == typeof e && /native code/.test(e.toString())
    }
    var te, ne = "undefined" != typeof Symbol && ee(Symbol) && "undefined" != typeof Reflect && ee(Reflect.ownKeys);
    te = "undefined" != typeof Set && ee(Set) ? Set : function() {
        function e() {
            this.set = Object.create(null)
        }
        return e.prototype.has = function(e) {
            return !0 === this.set[e]
        }, e.prototype.add = function(e) {
            this.set[e] = !0
        }, e.prototype.clear = function() {
            this.set = Object.create(null)
        }, e
    }();
    var re = $,
        ie = 0,
        oe = function() {
            this.id = ie++, this.subs = []
        };
    oe.prototype.addSub = function(e) {
        this.subs.push(e)
    }, oe.prototype.removeSub = function(e) {
        f(this.subs, e)
    }, oe.prototype.depend = function() {
        oe.target && oe.target.addDep(this)
    }, oe.prototype.notify = function() {
        for (var e = this.subs.slice(), t = 0, n = e.length; t < n; t++) e[t].update()
    }, oe.target = null;
    var ae = [];

    function se(e) {
        oe.target && ae.push(oe.target), oe.target = e
    }

    function ce() {
        oe.target = ae.pop()
    }
    var le = function(e, t, n, r, i, o, a, s) {
            this.tag = e, this.data = t, this.children = n, this.text = r, this.elm = i, this.ns = void 0, this.context = o, this.fnContext = void 0, this.fnOptions = void 0, this.fnScopeId = void 0, this.key = t && t.key, this.componentOptions = a, this.componentInstance = void 0, this.parent = void 0, this.raw = !1, this.isStatic = !1, this.isRootInsert = !0, this.isComment = !1, this.isCloned = !1, this.isOnce = !1, this.asyncFactory = s, this.asyncMeta = void 0, this.isAsyncPlaceholder = !1
        },
        ue = {
            child: {
                configurable: !0
            }
        };
    ue.child.get = function() {
        return this.componentInstance
    }, Object.defineProperties(le.prototype, ue);
    var fe = function(e) {
        void 0 === e && (e = "");
        var t = new le;
        return t.text = e, t.isComment = !0, t
    };

    function pe(e) {
        return new le(void 0, void 0, void 0, String(e))
    }

    function de(e) {
        var t = new le(e.tag, e.data, e.children, e.text, e.elm, e.context, e.componentOptions, e.asyncFactory);
        return t.ns = e.ns, t.isStatic = e.isStatic, t.key = e.key, t.isComment = e.isComment, t.fnContext = e.fnContext, t.fnOptions = e.fnOptions, t.fnScopeId = e.fnScopeId, t.isCloned = !0, t
    }
    var ve = Array.prototype,
        he = Object.create(ve);
    ["push", "pop", "shift", "unshift", "splice", "sort", "reverse"].forEach(function(o) {
        var a = ve[o];
        N(he, o, function() {
            for (var e = [], t = arguments.length; t--;) e[t] = arguments[t];
            var n, r = a.apply(this, e),
                i = this.__ob__;
            switch (o) {
                case "push":
                case "unshift":
                    n = e;
                    break;
                case "splice":
                    n = e.slice(2)
            }
            return n && i.observeArray(n), i.dep.notify(), r
        })
    });
    var me = Object.getOwnPropertyNames(he),
        ye = !0;

    function ge(e) {
        ye = e
    }
    var _e = function(e) {
        (this.value = e, this.dep = new oe, this.vmCount = 0, N(e, "__ob__", this), Array.isArray(e)) ? ((H ? be : $e)(e, he, me), this.observeArray(e)) : this.walk(e)
    };

    function be(e, t, n) {
        e.__proto__ = t
    }

    function $e(e, t, n) {
        for (var r = 0, i = n.length; r < i; r++) {
            var o = n[r];
            N(e, o, t[o])
        }
    }

    function we(e, t) {
        var n;
        if (P(e) && !(e instanceof le)) return p(e, "__ob__") && e.__ob__ instanceof _e ? n = e.__ob__ : ye && !Y() && (Array.isArray(e) || l(e)) && Object.isExtensible(e) && !e._isVue && (n = new _e(e)), t && n && n.vmCount++, n
    }

    function Ce(n, e, r, t, i) {
        var o = new oe,
            a = Object.getOwnPropertyDescriptor(n, e);
        if (!a || !1 !== a.configurable) {
            var s = a && a.get;
            s || 2 !== arguments.length || (r = n[e]);
            var c = a && a.set,
                l = !i && we(r);
            Object.defineProperty(n, e, {
                enumerable: !0,
                configurable: !0,
                get: function() {
                    var e = s ? s.call(n) : r;
                    return oe.target && (o.depend(), l && (l.dep.depend(), Array.isArray(e) && function e(t) {
                        for (var n = void 0, r = 0, i = t.length; r < i; r++)(n = t[r]) && n.__ob__ && n.__ob__.dep.depend(), Array.isArray(n) && e(n)
                    }(e))), e
                },
                set: function(e) {
                    var t = s ? s.call(n) : r;
                    e === t || e != e && t != t || (c ? c.call(n, e) : r = e, l = !i && we(e), o.notify())
                }
            })
        }
    }

    function xe(e, t, n) {
        if (Array.isArray(e) && i(t)) return e.length = Math.max(e.length, t), e.splice(t, 1, n), n;
        if (t in e && !(t in Object.prototype)) return e[t] = n;
        var r = e.__ob__;
        return e._isVue || r && r.vmCount ? n : r ? (Ce(r.value, t, n), r.dep.notify(), n) : e[t] = n
    }

    function ke(e, t) {
        if (Array.isArray(e) && i(t)) e.splice(t, 1);
        else {
            var n = e.__ob__;
            e._isVue || n && n.vmCount || p(e, t) && (delete e[t], n && n.dep.notify())
        }
    }
    _e.prototype.walk = function(e) {
        for (var t = Object.keys(e), n = 0; n < t.length; n++) Ce(e, t[n])
    }, _e.prototype.observeArray = function(e) {
        for (var t = 0, n = e.length; t < n; t++) we(e[t])
    };
    var Ae = j.optionMergeStrategies;

    function Oe(e, t) {
        if (!t) return e;
        for (var n, r, i, o = Object.keys(t), a = 0; a < o.length; a++) r = e[n = o[a]], i = t[n], p(e, n) ? l(r) && l(i) && Oe(r, i) : xe(e, n, i);
        return e
    }

    function Se(n, r, i) {
        return i ? function() {
            var e = "function" == typeof r ? r.call(i, i) : r,
                t = "function" == typeof n ? n.call(i, i) : n;
            return e ? Oe(e, t) : t
        } : r ? n ? function() {
            return Oe("function" == typeof r ? r.call(this, this) : r, "function" == typeof n ? n.call(this, this) : n)
        } : r : n
    }

    function Te(e, t) {
        return t ? e ? e.concat(t) : Array.isArray(t) ? t : [t] : e
    }

    function Ee(e, t, n, r) {
        var i = Object.create(e || null);
        return t ? m(i, t) : i
    }
    Ae.data = function(e, t, n) {
        return n ? Se(e, t, n) : t && "function" != typeof t ? e : Se(e, t)
    }, A.forEach(function(e) {
        Ae[e] = Te
    }), k.forEach(function(e) {
        Ae[e + "s"] = Ee
    }), Ae.watch = function(e, t, n, r) {
        if (e === G && (e = void 0), t === G && (t = void 0), !t) return Object.create(e || null);
        if (!e) return t;
        var i = {};
        for (var o in m(i, e), t) {
            var a = i[o],
                s = t[o];
            a && !Array.isArray(a) && (a = [a]), i[o] = a ? a.concat(s) : Array.isArray(s) ? s : [s]
        }
        return i
    }, Ae.props = Ae.methods = Ae.inject = Ae.computed = function(e, t, n, r) {
        if (!e) return t;
        var i = Object.create(null);
        return m(i, e), t && m(i, t), i
    }, Ae.provide = Se;
    var je = function(e, t) {
        return void 0 === t ? e : t
    };

    function Ne(n, r, i) {
        "function" == typeof r && (r = r.options),
            function(e, t) {
                var n = e.props;
                if (n) {
                    var r, i, o = {};
                    if (Array.isArray(n))
                        for (r = n.length; r--;) "string" == typeof(i = n[r]) && (o[g(i)] = {
                            type: null
                        });
                    else if (l(n))
                        for (var a in n) i = n[a], o[g(a)] = l(i) ? i : {
                            type: i
                        };
                    e.props = o
                }
            }(r),
            function(e, t) {
                var n = e.inject;
                if (n) {
                    var r = e.inject = {};
                    if (Array.isArray(n))
                        for (var i = 0; i < n.length; i++) r[n[i]] = {
                            from: n[i]
                        };
                    else if (l(n))
                        for (var o in n) {
                            var a = n[o];
                            r[o] = l(a) ? m({
                                from: o
                            }, a) : {
                                from: a
                            }
                        }
                }
            }(r),
            function(e) {
                var t = e.directives;
                if (t)
                    for (var n in t) {
                        var r = t[n];
                        "function" == typeof r && (t[n] = {
                            bind: r,
                            update: r
                        })
                    }
            }(r);
        var e = r.extends;
        if (e && (n = Ne(n, e, i)), r.mixins)
            for (var t = 0, o = r.mixins.length; t < o; t++) n = Ne(n, r.mixins[t], i);
        var a, s = {};
        for (a in n) c(a);
        for (a in r) p(n, a) || c(a);

        function c(e) {
            var t = Ae[e] || je;
            s[e] = t(n[e], r[e], i, e)
        }
        return s
    }

    function Le(e, t, n, r) {
        if ("string" == typeof n) {
            var i = e[t];
            if (p(i, n)) return i[n];
            var o = g(n);
            if (p(i, o)) return i[o];
            var a = d(o);
            return p(i, a) ? i[a] : i[n] || i[o] || i[a]
        }
    }

    function Ie(e, t, n, r) {
        var i = t[e],
            o = !p(n, e),
            a = n[e],
            s = Pe(Boolean, i.type);
        if (-1 < s)
            if (o && !p(i, "default")) a = !1;
            else if ("" === a || a === _(e)) {
            var c = Pe(String, i.type);
            (c < 0 || s < c) && (a = !0)
        }
        if (void 0 === a) {
            a = function(e, t, n) {
                if (!p(t, "default")) return;
                var r = t.default;
                if (e && e.$options.propsData && void 0 === e.$options.propsData[n] && void 0 !== e._props[n]) return e._props[n];
                return "function" == typeof r && "Function" !== Me(t.type) ? r.call(e) : r
            }(r, i, e);
            var l = ye;
            ge(!0), we(a), ge(l)
        }
        return a
    }

    function Me(e) {
        var t = e && e.toString().match(/^\s*function (\w+)/);
        return t ? t[1] : ""
    }

    function De(e, t) {
        return Me(e) === Me(t)
    }

    function Pe(e, t) {
        if (!Array.isArray(t)) return De(t, e) ? 0 : -1;
        for (var n = 0, r = t.length; n < r; n++)
            if (De(t[n], e)) return n;
        return -1
    }

    function Fe(e, t, n) {
        if (t)
            for (var r = t; r = r.$parent;) {
                var i = r.$options.errorCaptured;
                if (i)
                    for (var o = 0; o < i.length; o++) try {
                        if (!1 === i[o].call(r, e, t, n)) return
                    } catch (e) {
                        Re(e, r, "errorCaptured hook")
                    }
            }
        Re(e, t, n)
    }

    function Re(e, t, n) {
        if (j.errorHandler) try {
            return j.errorHandler.call(null, e, t, n)
        } catch (e) {
            He(e, null, "config.errorHandler")
        }
        He(e, t, n)
    }

    function He(e, t, n) {
        if (!B && !U || "undefined" == typeof console) throw e;
        console.error(e)
    }
    var Be, Ue, Ve = [],
        ze = !1;

    function Ke() {
        ze = !1;
        for (var e = Ve.slice(0), t = Ve.length = 0; t < e.length; t++) e[t]()
    }
    var Je = !1;
    if ("undefined" != typeof setImmediate && ee(setImmediate)) Ue = function() {
        setImmediate(Ke)
    };
    else if ("undefined" == typeof MessageChannel || !ee(MessageChannel) && "[object MessageChannelConstructor]" !== MessageChannel.toString()) Ue = function() {
        setTimeout(Ke, 0)
    };
    else {
        var qe = new MessageChannel,
            We = qe.port2;
        qe.port1.onmessage = Ke, Ue = function() {
            We.postMessage(1)
        }
    }
    if ("undefined" != typeof Promise && ee(Promise)) {
        var Ge = Promise.resolve();
        Be = function() {
            Ge.then(Ke), W && setTimeout($)
        }
    } else Be = Ue;

    function Ze(e, t) {
        var n;
        if (Ve.push(function() {
                if (e) try {
                    e.call(t)
                } catch (e) {
                    Fe(e, t, "nextTick")
                } else n && n(t)
            }), ze || (ze = !0, Je ? Ue() : Be()), !e && "undefined" != typeof Promise) return new Promise(function(e) {
            n = e
        })
    }
    var Xe = new te;

    function Ye(e) {
        ! function e(t, n) {
            var r, i;
            var o = Array.isArray(t);
            if (!o && !P(t) || Object.isFrozen(t) || t instanceof le) return;
            if (t.__ob__) {
                var a = t.__ob__.dep.id;
                if (n.has(a)) return;
                n.add(a)
            }
            if (o)
                for (r = t.length; r--;) e(t[r], n);
            else
                for (i = Object.keys(t), r = i.length; r--;) e(t[i[r]], n)
        }(e, Xe), Xe.clear()
    }
    var Qe, et = e(function(e) {
        var t = "&" === e.charAt(0),
            n = "~" === (e = t ? e.slice(1) : e).charAt(0),
            r = "!" === (e = n ? e.slice(1) : e).charAt(0);
        return {
            name: e = r ? e.slice(1) : e,
            once: n,
            capture: r,
            passive: t
        }
    });

    function tt(e) {
        function i() {
            var e = arguments,
                t = i.fns;
            if (!Array.isArray(t)) return t.apply(null, arguments);
            for (var n = t.slice(), r = 0; r < n.length; r++) n[r].apply(null, e)
        }
        return i.fns = e, i
    }

    function nt(e, t, n, r, i) {
        var o, a, s, c;
        for (o in e) a = e[o], s = t[o], c = et(o), M(a) || (M(s) ? (M(a.fns) && (a = e[o] = tt(a)), n(c.name, a, c.once, c.capture, c.passive, c.params)) : a !== s && (s.fns = a, e[o] = s));
        for (o in t) M(e[o]) && r((c = et(o)).name, t[o], c.capture)
    }

    function rt(e, t, n) {
        var r;
        e instanceof le && (e = e.data.hook || (e.data.hook = {}));
        var i = e[t];

        function o() {
            n.apply(this, arguments), f(r.fns, o)
        }
        M(i) ? r = tt([o]) : D(i.fns) && S(i.merged) ? (r = i).fns.push(o) : r = tt([i, o]), r.merged = !0, e[t] = r
    }

    function it(e, t, n, r, i) {
        if (D(t)) {
            if (p(t, n)) return e[n] = t[n], i || delete t[n], !0;
            if (p(t, r)) return e[n] = t[r], i || delete t[r], !0
        }
        return !1
    }

    function ot(e) {
        return T(e) ? [pe(e)] : Array.isArray(e) ? function e(t, n) {
            var r = [];
            var i, o, a, s;
            for (i = 0; i < t.length; i++) M(o = t[i]) || "boolean" == typeof o || (a = r.length - 1, s = r[a], Array.isArray(o) ? 0 < o.length && (at((o = e(o, (n || "") + "_" + i))[0]) && at(s) && (r[a] = pe(s.text + o[0].text), o.shift()), r.push.apply(r, o)) : T(o) ? at(s) ? r[a] = pe(s.text + o) : "" !== o && r.push(pe(o)) : at(o) && at(s) ? r[a] = pe(s.text + o.text) : (S(t._isVList) && D(o.tag) && M(o.key) && D(n) && (o.key = "__vlist" + n + "_" + i + "__"), r.push(o)));
            return r
        }(e) : void 0
    }

    function at(e) {
        return D(e) && D(e.text) && !1 === e.isComment
    }

    function st(e, t) {
        return (e.__esModule || ne && "Module" === e[Symbol.toStringTag]) && (e = e.default), P(e) ? t.extend(e) : e
    }

    function ct(e) {
        return e.isComment && e.asyncFactory
    }

    function lt(e) {
        if (Array.isArray(e))
            for (var t = 0; t < e.length; t++) {
                var n = e[t];
                if (D(n) && (D(n.componentOptions) || ct(n))) return n
            }
    }

    function ut(e, t, n) {
        n ? Qe.$once(e, t) : Qe.$on(e, t)
    }

    function ft(e, t) {
        Qe.$off(e, t)
    }

    function pt(e, t, n) {
        Qe = e, nt(t, n || {}, ut, ft), Qe = void 0
    }

    function dt(e, t) {
        var n = {};
        if (!e) return n;
        for (var r = 0, i = e.length; r < i; r++) {
            var o = e[r],
                a = o.data;
            if (a && a.attrs && a.attrs.slot && delete a.attrs.slot, o.context !== t && o.fnContext !== t || !a || null == a.slot)(n.default || (n.default = [])).push(o);
            else {
                var s = a.slot,
                    c = n[s] || (n[s] = []);
                "template" === o.tag ? c.push.apply(c, o.children || []) : c.push(o)
            }
        }
        for (var l in n) n[l].every(vt) && delete n[l];
        return n
    }

    function vt(e) {
        return e.isComment && !e.asyncFactory || " " === e.text
    }

    function ht(e, t) {
        t = t || {};
        for (var n = 0; n < e.length; n++) Array.isArray(e[n]) ? ht(e[n], t) : t[e[n].key] = e[n].fn;
        return t
    }
    var mt = null;

    function yt(e) {
        for (; e && (e = e.$parent);)
            if (e._inactive) return !0;
        return !1
    }

    function gt(e, t) {
        if (t) {
            if (e._directInactive = !1, yt(e)) return
        } else if (e._directInactive) return;
        if (e._inactive || null === e._inactive) {
            e._inactive = !1;
            for (var n = 0; n < e.$children.length; n++) gt(e.$children[n]);
            _t(e, "activated")
        }
    }

    function _t(t, n) {
        se();
        var e = t.$options[n];
        if (e)
            for (var r = 0, i = e.length; r < i; r++) try {
                e[r].call(t)
            } catch (e) {
                Fe(e, t, n + " hook")
            }
        t._hasHookEvent && t.$emit("hook:" + n), ce()
    }
    var bt = [],
        $t = [],
        wt = {},
        Ct = !1,
        xt = !1,
        kt = 0;

    function At() {
        var e, t;
        for (xt = !0, bt.sort(function(e, t) {
                return e.id - t.id
            }), kt = 0; kt < bt.length; kt++) t = (e = bt[kt]).id, wt[t] = null, e.run();
        var n = $t.slice(),
            r = bt.slice();
        kt = bt.length = $t.length = 0, wt = {}, Ct = xt = !1,
            function(e) {
                for (var t = 0; t < e.length; t++) e[t]._inactive = !0, gt(e[t], !0)
            }(n),
            function(e) {
                var t = e.length;
                for (; t--;) {
                    var n = e[t],
                        r = n.vm;
                    r._watcher === n && r._isMounted && _t(r, "updated")
                }
            }(r), Q && j.devtools && Q.emit("flush")
    }
    var Ot = 0,
        St = function(e, t, n, r, i) {
            this.vm = e, i && (e._watcher = this), e._watchers.push(this), r ? (this.deep = !!r.deep, this.user = !!r.user, this.lazy = !!r.lazy, this.sync = !!r.sync) : this.deep = this.user = this.lazy = this.sync = !1, this.cb = n, this.id = ++Ot, this.active = !0, this.dirty = this.lazy, this.deps = [], this.newDeps = [], this.depIds = new te, this.newDepIds = new te, this.expression = "", "function" == typeof t ? this.getter = t : (this.getter = function(e) {
                if (!L.test(e)) {
                    var n = e.split(".");
                    return function(e) {
                        for (var t = 0; t < n.length; t++) {
                            if (!e) return;
                            e = e[n[t]]
                        }
                        return e
                    }
                }
            }(t), this.getter || (this.getter = function() {})), this.value = this.lazy ? void 0 : this.get()
        };
    St.prototype.get = function() {
        var e;
        se(this);
        var t = this.vm;
        try {
            e = this.getter.call(t, t)
        } catch (e) {
            if (!this.user) throw e;
            Fe(e, t, 'getter for watcher "' + this.expression + '"')
        } finally {
            this.deep && Ye(e), ce(), this.cleanupDeps()
        }
        return e
    }, St.prototype.addDep = function(e) {
        var t = e.id;
        this.newDepIds.has(t) || (this.newDepIds.add(t), this.newDeps.push(e), this.depIds.has(t) || e.addSub(this))
    }, St.prototype.cleanupDeps = function() {
        for (var e = this.deps.length; e--;) {
            var t = this.deps[e];
            this.newDepIds.has(t.id) || t.removeSub(this)
        }
        var n = this.depIds;
        this.depIds = this.newDepIds, this.newDepIds = n, this.newDepIds.clear(), n = this.deps, this.deps = this.newDeps, this.newDeps = n, this.newDeps.length = 0
    }, St.prototype.update = function() {
        this.lazy ? this.dirty = !0 : this.sync ? this.run() : function(e) {
            var t = e.id;
            if (null == wt[t]) {
                if (wt[t] = !0, xt) {
                    for (var n = bt.length - 1; kt < n && bt[n].id > e.id;) n--;
                    bt.splice(n + 1, 0, e)
                } else bt.push(e);
                Ct || (Ct = !0, Ze(At))
            }
        }(this)
    }, St.prototype.run = function() {
        if (this.active) {
            var e = this.get();
            if (e !== this.value || P(e) || this.deep) {
                var t = this.value;
                if (this.value = e, this.user) try {
                    this.cb.call(this.vm, e, t)
                } catch (e) {
                    Fe(e, this.vm, 'callback for watcher "' + this.expression + '"')
                } else this.cb.call(this.vm, e, t)
            }
        }
    }, St.prototype.evaluate = function() {
        this.value = this.get(), this.dirty = !1
    }, St.prototype.depend = function() {
        for (var e = this.deps.length; e--;) this.deps[e].depend()
    }, St.prototype.teardown = function() {
        if (this.active) {
            this.vm._isBeingDestroyed || f(this.vm._watchers, this);
            for (var e = this.deps.length; e--;) this.deps[e].removeSub(this);
            this.active = !1
        }
    };
    var Tt = {
        enumerable: !0,
        configurable: !0,
        get: $,
        set: $
    };

    function Et(e, t, n) {
        Tt.get = function() {
            return this[t][n]
        }, Tt.set = function(e) {
            this[t][n] = e
        }, Object.defineProperty(e, n, Tt)
    }

    function jt(e) {
        e._watchers = [];
        var t = e.$options;
        t.props && function(n, r) {
            var i = n.$options.propsData || {},
                o = n._props = {},
                a = n.$options._propKeys = [];
            n.$parent && ge(!1);
            var e = function(e) {
                a.push(e);
                var t = Ie(e, r, i, n);
                Ce(o, e, t), e in n || Et(n, "_props", e)
            };
            for (var t in r) e(t);
            ge(!0)
        }(e, t.props), t.methods && function(e, t) {
            e.$options.props;
            for (var n in t) e[n] = null == t[n] ? $ : v(t[n], e)
        }(e, t.methods), t.data ? function(e) {
            var t = e.$options.data;
            l(t = e._data = "function" == typeof t ? function(e, t) {
                se();
                try {
                    return e.call(t, t)
                } catch (e) {
                    return Fe(e, t, "data()"), {}
                } finally {
                    ce()
                }
            }(t, e) : t || {}) || (t = {});
            var n = Object.keys(t),
                r = e.$options.props,
                i = (e.$options.methods, n.length);
            for (; i--;) {
                var o = n[i];
                r && p(r, o) || (void 0, 36 !== (a = (o + "").charCodeAt(0)) && 95 !== a && Et(e, "_data", o))
            }
            var a;
            we(t, !0)
        }(e) : we(e._data = {}, !0), t.computed && function(e, t) {
            var n = e._computedWatchers = Object.create(null),
                r = Y();
            for (var i in t) {
                var o = t[i],
                    a = "function" == typeof o ? o : o.get;
                r || (n[i] = new St(e, a || $, $, Nt)), i in e || Lt(e, i, o)
            }
        }(e, t.computed), t.watch && t.watch !== G && function(e, t) {
            for (var n in t) {
                var r = t[n];
                if (Array.isArray(r))
                    for (var i = 0; i < r.length; i++) Mt(e, n, r[i]);
                else Mt(e, n, r)
            }
        }(e, t.watch)
    }
    var Nt = {
        lazy: !0
    };

    function Lt(e, t, n) {
        var r = !Y();
        "function" == typeof n ? (Tt.get = r ? It(t) : n, Tt.set = $) : (Tt.get = n.get ? r && !1 !== n.cache ? It(t) : n.get : $, Tt.set = n.set ? n.set : $), Object.defineProperty(e, t, Tt)
    }

    function It(t) {
        return function() {
            var e = this._computedWatchers && this._computedWatchers[t];
            if (e) return e.dirty && e.evaluate(), oe.target && e.depend(), e.value
        }
    }

    function Mt(e, t, n, r) {
        return l(n) && (n = (r = n).handler), "string" == typeof n && (n = e[n]), e.$watch(t, n, r)
    }

    function Dt(t, e) {
        if (t) {
            for (var n = Object.create(null), r = ne ? Reflect.ownKeys(t).filter(function(e) {
                    return Object.getOwnPropertyDescriptor(t, e).enumerable
                }) : Object.keys(t), i = 0; i < r.length; i++) {
                for (var o = r[i], a = t[o].from, s = e; s;) {
                    if (s._provided && p(s._provided, a)) {
                        n[o] = s._provided[a];
                        break
                    }
                    s = s.$parent
                }
                if (!s && "default" in t[o]) {
                    var c = t[o].default;
                    n[o] = "function" == typeof c ? c.call(e) : c
                }
            }
            return n
        }
    }

    function Pt(e, t) {
        var n, r, i, o, a;
        if (Array.isArray(e) || "string" == typeof e)
            for (n = new Array(e.length), r = 0, i = e.length; r < i; r++) n[r] = t(e[r], r);
        else if ("number" == typeof e)
            for (n = new Array(e), r = 0; r < e; r++) n[r] = t(r + 1, r);
        else if (P(e))
            for (o = Object.keys(e), n = new Array(o.length), r = 0, i = o.length; r < i; r++) a = o[r], n[r] = t(e[a], a, r);
        return D(n) && (n._isVList = !0), n
    }

    function Ft(e, t, n, r) {
        var i, o = this.$scopedSlots[e];
        if (o) n = n || {}, r && (n = m(m({}, r), n)), i = o(n) || t;
        else {
            var a = this.$slots[e];
            a && (a._rendered = !0), i = a || t
        }
        var s = n && n.slot;
        return s ? this.$createElement("template", {
            slot: s
        }, i) : i
    }

    function Rt(e) {
        return Le(this.$options, "filters", e) || w
    }

    function Ht(e, t) {
        return Array.isArray(e) ? -1 === e.indexOf(t) : e !== t
    }

    function Bt(e, t, n, r, i) {
        var o = j.keyCodes[t] || n;
        return i && r && !j.keyCodes[t] ? Ht(i, r) : o ? Ht(o, e) : r ? _(r) !== t : void 0
    }

    function Ut(n, r, i, o, a) {
        if (i)
            if (P(i)) {
                var s;
                Array.isArray(i) && (i = b(i));
                var e = function(t) {
                    if ("class" === t || "style" === t || u(t)) s = n;
                    else {
                        var e = n.attrs && n.attrs.type;
                        s = o || j.mustUseProp(r, e, t) ? n.domProps || (n.domProps = {}) : n.attrs || (n.attrs = {})
                    }
                    t in s || (s[t] = i[t], a && ((n.on || (n.on = {}))["update:" + t] = function(e) {
                        i[t] = e
                    }))
                };
                for (var t in i) e(t)
            } else;
        return n
    }

    function Vt(e, t) {
        var n = this._staticTrees || (this._staticTrees = []),
            r = n[e];
        return r && !t || Kt(r = n[e] = this.$options.staticRenderFns[e].call(this._renderProxy, null, this), "__static__" + e, !1), r
    }

    function zt(e, t, n) {
        return Kt(e, "__once__" + t + (n ? "_" + n : ""), !0), e
    }

    function Kt(e, t, n) {
        if (Array.isArray(e))
            for (var r = 0; r < e.length; r++) e[r] && "string" != typeof e[r] && Jt(e[r], t + "_" + r, n);
        else Jt(e, t, n)
    }

    function Jt(e, t, n) {
        e.isStatic = !0, e.key = t, e.isOnce = n
    }

    function qt(e, t) {
        if (t)
            if (l(t)) {
                var n = e.on = e.on ? m({}, e.on) : {};
                for (var r in t) {
                    var i = n[r],
                        o = t[r];
                    n[r] = i ? [].concat(i, o) : o
                }
            } else;
        return e
    }

    function Wt(e) {
        e._o = zt, e._n = F, e._s = t, e._l = Pt, e._t = Ft, e._q = C, e._i = x, e._m = Vt, e._f = Rt, e._k = Bt, e._b = Ut, e._v = pe, e._e = fe, e._u = ht, e._g = qt
    }

    function Gt(e, t, n, o, r) {
        var a, s = r.options;
        p(o, "_uid") ? (a = Object.create(o))._original = o : o = (a = o)._original;
        var i = S(s._compiled),
            c = !i;
        this.data = e, this.props = t, this.children = n, this.parent = o, this.listeners = e.on || y, this.injections = Dt(s.inject, o), this.slots = function() {
            return dt(n, o)
        }, i && (this.$options = s, this.$slots = this.slots(), this.$scopedSlots = e.scopedSlots || y), s._scopeId ? this._c = function(e, t, n, r) {
            var i = rn(a, e, t, n, r, c);
            return i && !Array.isArray(i) && (i.fnScopeId = s._scopeId, i.fnContext = o), i
        } : this._c = function(e, t, n, r) {
            return rn(a, e, t, n, r, c)
        }
    }

    function Zt(e, t, n, r) {
        var i = de(e);
        return i.fnContext = n, i.fnOptions = r, t.slot && ((i.data || (i.data = {})).slot = t.slot), i
    }

    function Xt(e, t) {
        for (var n in t) e[g(n)] = t[n]
    }
    Wt(Gt.prototype);
    var Yt = {
            init: function(e, t, n, r) {
                if (e.componentInstance && !e.componentInstance._isDestroyed && e.data.keepAlive) {
                    var i = e;
                    Yt.prepatch(i, i)
                } else {
                    (e.componentInstance = function(e, t, n, r) {
                        var i = {
                                _isComponent: !0,
                                parent: t,
                                _parentVnode: e,
                                _parentElm: n || null,
                                _refElm: r || null
                            },
                            o = e.data.inlineTemplate;
                        D(o) && (i.render = o.render, i.staticRenderFns = o.staticRenderFns);
                        return new e.componentOptions.Ctor(i)
                    }(e, mt, n, r)).$mount(t ? e.elm : void 0, t)
                }
            },
            prepatch: function(e, t) {
                var n = t.componentOptions;
                ! function(e, t, n, r, i) {
                    var o = !!(i || e.$options._renderChildren || r.data.scopedSlots || e.$scopedSlots !== y);
                    if (e.$options._parentVnode = r, e.$vnode = r, e._vnode && (e._vnode.parent = r), e.$options._renderChildren = i, e.$attrs = r.data.attrs || y, e.$listeners = n || y, t && e.$options.props) {
                        ge(!1);
                        for (var a = e._props, s = e.$options._propKeys || [], c = 0; c < s.length; c++) {
                            var l = s[c],
                                u = e.$options.props;
                            a[l] = Ie(l, u, t, e)
                        }
                        ge(!0), e.$options.propsData = t
                    }
                    n = n || y;
                    var f = e.$options._parentListeners;
                    e.$options._parentListeners = n, pt(e, n, f), o && (e.$slots = dt(i, r.context), e.$forceUpdate())
                }(t.componentInstance = e.componentInstance, n.propsData, n.listeners, t, n.children)
            },
            insert: function(e) {
                var t, n = e.context,
                    r = e.componentInstance;
                r._isMounted || (r._isMounted = !0, _t(r, "mounted")), e.data.keepAlive && (n._isMounted ? ((t = r)._inactive = !1, $t.push(t)) : gt(r, !0))
            },
            destroy: function(e) {
                var t = e.componentInstance;
                t._isDestroyed || (e.data.keepAlive ? function e(t, n) {
                    if (!(n && (t._directInactive = !0, yt(t)) || t._inactive)) {
                        t._inactive = !0;
                        for (var r = 0; r < t.$children.length; r++) e(t.$children[r]);
                        _t(t, "deactivated")
                    }
                }(t, !0) : t.$destroy())
            }
        },
        Qt = Object.keys(Yt);

    function en(e, t, n, r, i) {
        if (!M(e)) {
            var o = n.$options._base;
            if (P(e) && (e = o.extend(e)), "function" == typeof e) {
                var a, s, c, l, u, f, p;
                if (M(e.cid) && void 0 === (e = function(t, n, e) {
                        if (S(t.error) && D(t.errorComp)) return t.errorComp;
                        if (D(t.resolved)) return t.resolved;
                        if (S(t.loading) && D(t.loadingComp)) return t.loadingComp;
                        if (!D(t.contexts)) {
                            var r = t.contexts = [e],
                                i = !0,
                                o = function() {
                                    for (var e = 0, t = r.length; e < t; e++) r[e].$forceUpdate()
                                },
                                a = R(function(e) {
                                    t.resolved = st(e, n), i || o()
                                }),
                                s = R(function(e) {
                                    D(t.errorComp) && (t.error = !0, o())
                                }),
                                c = t(a, s);
                            return P(c) && ("function" == typeof c.then ? M(t.resolved) && c.then(a, s) : D(c.component) && "function" == typeof c.component.then && (c.component.then(a, s), D(c.error) && (t.errorComp = st(c.error, n)), D(c.loading) && (t.loadingComp = st(c.loading, n), 0 === c.delay ? t.loading = !0 : setTimeout(function() {
                                M(t.resolved) && M(t.error) && (t.loading = !0, o())
                            }, c.delay || 200)), D(c.timeout) && setTimeout(function() {
                                M(t.resolved) && s(null)
                            }, c.timeout))), i = !1, t.loading ? t.loadingComp : t.resolved
                        }
                        t.contexts.push(e)
                    }(a = e, o, n))) return s = a, c = t, l = n, u = r, f = i, (p = fe()).asyncFactory = s, p.asyncMeta = {
                    data: c,
                    context: l,
                    children: u,
                    tag: f
                }, p;
                t = t || {}, dn(e), D(t.model) && function(e, t) {
                    var n = e.model && e.model.prop || "value",
                        r = e.model && e.model.event || "input";
                    (t.props || (t.props = {}))[n] = t.model.value;
                    var i = t.on || (t.on = {});
                    D(i[r]) ? i[r] = [t.model.callback].concat(i[r]) : i[r] = t.model.callback
                }(e.options, t);
                var d = function(e, t, n) {
                    var r = t.options.props;
                    if (!M(r)) {
                        var i = {},
                            o = e.attrs,
                            a = e.props;
                        if (D(o) || D(a))
                            for (var s in r) {
                                var c = _(s);
                                it(i, a, s, c, !0) || it(i, o, s, c, !1)
                            }
                        return i
                    }
                }(t, e);
                if (S(e.options.functional)) return function(e, t, n, r, i) {
                    var o = e.options,
                        a = {},
                        s = o.props;
                    if (D(s))
                        for (var c in s) a[c] = Ie(c, s, t || y);
                    else D(n.attrs) && Xt(a, n.attrs), D(n.props) && Xt(a, n.props);
                    var l = new Gt(n, a, i, r, e),
                        u = o.render.call(null, l._c, l);
                    if (u instanceof le) return Zt(u, n, l.parent, o);
                    if (Array.isArray(u)) {
                        for (var f = ot(u) || [], p = new Array(f.length), d = 0; d < f.length; d++) p[d] = Zt(f[d], n, l.parent, o);
                        return p
                    }
                }(e, d, t, n, r);
                var v = t.on;
                if (t.on = t.nativeOn, S(e.options.abstract)) {
                    var h = t.slot;
                    t = {}, h && (t.slot = h)
                }! function(e) {
                    for (var t = e.hook || (e.hook = {}), n = 0; n < Qt.length; n++) {
                        var r = Qt[n];
                        t[r] = Yt[r]
                    }
                }(t);
                var m = e.options.name || i;
                return new le("vue-component-" + e.cid + (m ? "-" + m : ""), t, void 0, void 0, void 0, n, {
                    Ctor: e,
                    propsData: d,
                    listeners: v,
                    tag: i,
                    children: r
                }, a)
            }
        }
    }
    var tn = 1,
        nn = 2;

    function rn(e, t, n, r, i, o) {
        return (Array.isArray(n) || T(n)) && (i = r, r = n, n = void 0), S(o) && (i = nn),
            function(e, t, n, r, i) {
                if (D(n) && D(n.__ob__)) return fe();
                D(n) && D(n.is) && (t = n.is);
                if (!t) return fe();
                Array.isArray(r) && "function" == typeof r[0] && ((n = n || {}).scopedSlots = {
                    default: r[0]
                }, r.length = 0);
                i === nn ? r = ot(r) : i === tn && (r = function(e) {
                    for (var t = 0; t < e.length; t++)
                        if (Array.isArray(e[t])) return Array.prototype.concat.apply([], e);
                    return e
                }(r));
                var o, a;
                if ("string" == typeof t) {
                    var s;
                    a = e.$vnode && e.$vnode.ns || j.getTagNamespace(t), o = j.isReservedTag(t) ? new le(j.parsePlatformTagName(t), n, r, void 0, void 0, e) : D(s = Le(e.$options, "components", t)) ? en(s, n, e, r, t) : new le(t, n, r, void 0, void 0, e)
                } else o = en(t, n, e, r);
                return Array.isArray(o) ? o : D(o) ? (D(a) && function e(t, n, r) {
                    t.ns = n;
                    "foreignObject" === t.tag && (n = void 0, r = !0);
                    if (D(t.children))
                        for (var i = 0, o = t.children.length; i < o; i++) {
                            var a = t.children[i];
                            D(a.tag) && (M(a.ns) || S(r) && "svg" !== a.tag) && e(a, n, r)
                        }
                }(o, a), D(n) && function(e) {
                    P(e.style) && Ye(e.style);
                    P(e.class) && Ye(e.class)
                }(n), o) : fe()
            }(e, t, n, r, i)
    }
    var on, an, sn, cn, ln, un, fn, pn = 0;

    function dn(e) {
        var t = e.options;
        if (e.super) {
            var n = dn(e.super);
            if (n !== e.superOptions) {
                e.superOptions = n;
                var r = function(e) {
                    var t, n = e.options,
                        r = e.extendOptions,
                        i = e.sealedOptions;
                    for (var o in n) n[o] !== i[o] && (t || (t = {}), t[o] = vn(n[o], r[o], i[o]));
                    return t
                }(e);
                r && m(e.extendOptions, r), (t = e.options = Ne(n, e.extendOptions)).name && (t.components[t.name] = e)
            }
        }
        return t
    }

    function vn(e, t, n) {
        if (Array.isArray(e)) {
            var r = [];
            n = Array.isArray(n) ? n : [n], t = Array.isArray(t) ? t : [t];
            for (var i = 0; i < e.length; i++)(0 <= t.indexOf(e[i]) || n.indexOf(e[i]) < 0) && r.push(e[i]);
            return r
        }
        return e
    }

    function hn(e) {
        this._init(e)
    }

    function mn(e) {
        e.cid = 0;
        var a = 1;
        e.extend = function(e) {
            e = e || {};
            var t = this,
                n = t.cid,
                r = e._Ctor || (e._Ctor = {});
            if (r[n]) return r[n];
            var i = e.name || t.options.name,
                o = function(e) {
                    this._init(e)
                };
            return ((o.prototype = Object.create(t.prototype)).constructor = o).cid = a++, o.options = Ne(t.options, e), o.super = t, o.options.props && function(e) {
                var t = e.options.props;
                for (var n in t) Et(e.prototype, "_props", n)
            }(o), o.options.computed && function(e) {
                var t = e.options.computed;
                for (var n in t) Lt(e.prototype, n, t[n])
            }(o), o.extend = t.extend, o.mixin = t.mixin, o.use = t.use, k.forEach(function(e) {
                o[e] = t[e]
            }), i && (o.options.components[i] = o), o.superOptions = t.options, o.extendOptions = e, o.sealedOptions = m({}, o.options), r[n] = o
        }
    }

    function yn(e) {
        return e && (e.Ctor.options.name || e.tag)
    }

    function gn(e, t) {
        return Array.isArray(e) ? -1 < e.indexOf(t) : "string" == typeof e ? -1 < e.split(",").indexOf(t) : (n = e, "[object RegExp]" === r.call(n) && e.test(t));
        var n
    }

    function _n(e, t) {
        var n = e.cache,
            r = e.keys,
            i = e._vnode;
        for (var o in n) {
            var a = n[o];
            if (a) {
                var s = yn(a.componentOptions);
                s && !t(s) && bn(n, o, r, i)
            }
        }
    }

    function bn(e, t, n, r) {
        var i = e[t];
        !i || r && i.tag === r.tag || i.componentInstance.$destroy(), e[t] = null, f(n, t)
    }
    hn.prototype._init = function(e) {
        var t, n, r, i, o = this;
        o._uid = pn++, o._isVue = !0, e && e._isComponent ? function(e, t) {
                var n = e.$options = Object.create(e.constructor.options),
                    r = t._parentVnode;
                n.parent = t.parent, n._parentVnode = r, n._parentElm = t._parentElm, n._refElm = t._refElm;
                var i = r.componentOptions;
                n.propsData = i.propsData, n._parentListeners = i.listeners, n._renderChildren = i.children, n._componentTag = i.tag, t.render && (n.render = t.render, n.staticRenderFns = t.staticRenderFns)
            }(o, e) : o.$options = Ne(dn(o.constructor), e || {}, o),
            function(e) {
                var t = e.$options,
                    n = t.parent;
                if (n && !t.abstract) {
                    for (; n.$options.abstract && n.$parent;) n = n.$parent;
                    n.$children.push(e)
                }
                e.$parent = n, e.$root = n ? n.$root : e, e.$children = [], e.$refs = {}, e._watcher = null, e._inactive = null, e._directInactive = !1, e._isMounted = !1, e._isDestroyed = !1, e._isBeingDestroyed = !1
            }((o._renderProxy = o)._self = o),
            function(e) {
                e._events = Object.create(null), e._hasHookEvent = !1;
                var t = e.$options._parentListeners;
                t && pt(e, t)
            }(o),
            function(i) {
                i._vnode = null, i._staticTrees = null;
                var e = i.$options,
                    t = i.$vnode = e._parentVnode,
                    n = t && t.context;
                i.$slots = dt(e._renderChildren, n), i.$scopedSlots = y, i._c = function(e, t, n, r) {
                    return rn(i, e, t, n, r, !1)
                }, i.$createElement = function(e, t, n, r) {
                    return rn(i, e, t, n, r, !0)
                };
                var r = t && t.data;
                Ce(i, "$attrs", r && r.attrs || y, null, !0), Ce(i, "$listeners", e._parentListeners || y, null, !0)
            }(o), _t(o, "beforeCreate"), (n = Dt((t = o).$options.inject, t)) && (ge(!1), Object.keys(n).forEach(function(e) {
                Ce(t, e, n[e])
            }), ge(!0)), jt(o), (i = (r = o).$options.provide) && (r._provided = "function" == typeof i ? i.call(r) : i), _t(o, "created"), o.$options.el && o.$mount(o.$options.el)
    }, on = hn, an = {
        get: function() {
            return this._data
        }
    }, sn = {
        get: function() {
            return this._props
        }
    }, Object.defineProperty(on.prototype, "$data", an), Object.defineProperty(on.prototype, "$props", sn), on.prototype.$set = xe, on.prototype.$delete = ke, on.prototype.$watch = function(e, t, n) {
        if (l(t)) return Mt(this, e, t, n);
        (n = n || {}).user = !0;
        var r = new St(this, e, t, n);
        return n.immediate && t.call(this, r.value),
            function() {
                r.teardown()
            }
    }, ln = /^hook:/, (cn = hn).prototype.$on = function(e, t) {
        if (Array.isArray(e))
            for (var n = 0, r = e.length; n < r; n++) this.$on(e[n], t);
        else(this._events[e] || (this._events[e] = [])).push(t), ln.test(e) && (this._hasHookEvent = !0);
        return this
    }, cn.prototype.$once = function(e, t) {
        var n = this;

        function r() {
            n.$off(e, r), t.apply(n, arguments)
        }
        return r.fn = t, n.$on(e, r), n
    }, cn.prototype.$off = function(e, t) {
        var n = this;
        if (!arguments.length) return n._events = Object.create(null), n;
        if (Array.isArray(e)) {
            for (var r = 0, i = e.length; r < i; r++) this.$off(e[r], t);
            return n
        }
        var o = n._events[e];
        if (!o) return n;
        if (!t) return n._events[e] = null, n;
        if (t)
            for (var a, s = o.length; s--;)
                if ((a = o[s]) === t || a.fn === t) {
                    o.splice(s, 1);
                    break
                } return n
    }, cn.prototype.$emit = function(t) {
        var n = this,
            e = n._events[t];
        if (e) {
            e = 1 < e.length ? h(e) : e;
            for (var r = h(arguments, 1), i = 0, o = e.length; i < o; i++) try {
                e[i].apply(n, r)
            } catch (e) {
                Fe(e, n, 'event handler for "' + t + '"')
            }
        }
        return n
    }, (un = hn).prototype._update = function(e, t) {
        var n = this;
        n._isMounted && _t(n, "beforeUpdate");
        var r = n.$el,
            i = n._vnode,
            o = mt;
        (mt = n)._vnode = e, i ? n.$el = n.__patch__(i, e) : (n.$el = n.__patch__(n.$el, e, t, !1, n.$options._parentElm, n.$options._refElm), n.$options._parentElm = n.$options._refElm = null), mt = o, r && (r.__vue__ = null), n.$el && (n.$el.__vue__ = n), n.$vnode && n.$parent && n.$vnode === n.$parent._vnode && (n.$parent.$el = n.$el)
    }, un.prototype.$forceUpdate = function() {
        this._watcher && this._watcher.update()
    }, un.prototype.$destroy = function() {
        var e = this;
        if (!e._isBeingDestroyed) {
            _t(e, "beforeDestroy"), e._isBeingDestroyed = !0;
            var t = e.$parent;
            !t || t._isBeingDestroyed || e.$options.abstract || f(t.$children, e), e._watcher && e._watcher.teardown();
            for (var n = e._watchers.length; n--;) e._watchers[n].teardown();
            e._data.__ob__ && e._data.__ob__.vmCount--, e._isDestroyed = !0, e.__patch__(e._vnode, null), _t(e, "destroyed"), e.$off(), e.$el && (e.$el.__vue__ = null), e.$vnode && (e.$vnode.parent = null)
        }
    }, Wt((fn = hn).prototype), fn.prototype.$nextTick = function(e) {
        return Ze(e, this)
    }, fn.prototype._render = function() {
        var t, n = this,
            e = n.$options,
            r = e.render,
            i = e._parentVnode;
        i && (n.$scopedSlots = i.data.scopedSlots || y), n.$vnode = i;
        try {
            t = r.call(n._renderProxy, n.$createElement)
        } catch (e) {
            Fe(e, n, "render"), t = n._vnode
        }
        return t instanceof le || (t = fe()), t.parent = i, t
    };
    var $n, wn, Cn, xn = [String, RegExp, Array],
        kn = {
            KeepAlive: {
                name: "keep-alive",
                abstract: !0,
                props: {
                    include: xn,
                    exclude: xn,
                    max: [String, Number]
                },
                created: function() {
                    this.cache = Object.create(null), this.keys = []
                },
                destroyed: function() {
                    for (var e in this.cache) bn(this.cache, e, this.keys)
                },
                mounted: function() {
                    var e = this;
                    this.$watch("include", function(t) {
                        _n(e, function(e) {
                            return gn(t, e)
                        })
                    }), this.$watch("exclude", function(t) {
                        _n(e, function(e) {
                            return !gn(t, e)
                        })
                    })
                },
                render: function() {
                    var e = this.$slots.default,
                        t = lt(e),
                        n = t && t.componentOptions;
                    if (n) {
                        var r = yn(n),
                            i = this.include,
                            o = this.exclude;
                        if (i && (!r || !gn(i, r)) || o && r && gn(o, r)) return t;
                        var a = this.cache,
                            s = this.keys,
                            c = null == t.key ? n.Ctor.cid + (n.tag ? "::" + n.tag : "") : t.key;
                        a[c] ? (t.componentInstance = a[c].componentInstance, f(s, c), s.push(c)) : (a[c] = t, s.push(c), this.max && s.length > parseInt(this.max) && bn(a, s[0], s, this._vnode)), t.data.keepAlive = !0
                    }
                    return t || e && e[0]
                }
            }
        };
    $n = hn, Cn = {
        get: function() {
            return j
        }
    }, Object.defineProperty($n, "config", Cn), $n.util = {
        warn: re,
        extend: m,
        mergeOptions: Ne,
        defineReactive: Ce
    }, $n.set = xe, $n.delete = ke, $n.nextTick = Ze, $n.options = Object.create(null), k.forEach(function(e) {
        $n.options[e + "s"] = Object.create(null)
    }), m(($n.options._base = $n).options.components, kn), $n.use = function(e) {
        var t = this._installedPlugins || (this._installedPlugins = []);
        if (-1 < t.indexOf(e)) return this;
        var n = h(arguments, 1);
        return n.unshift(this), "function" == typeof e.install ? e.install.apply(e, n) : "function" == typeof e && e.apply(null, n), t.push(e), this
    }, $n.mixin = function(e) {
        return this.options = Ne(this.options, e), this
    }, mn($n), wn = $n, k.forEach(function(n) {
        wn[n] = function(e, t) {
            return t ? ("component" === n && l(t) && (t.name = t.name || e, t = this.options._base.extend(t)), "directive" === n && "function" == typeof t && (t = {
                bind: t,
                update: t
            }), this.options[n + "s"][e] = t) : this.options[n + "s"][e]
        }
    }), Object.defineProperty(hn.prototype, "$isServer", {
        get: Y
    }), Object.defineProperty(hn.prototype, "$ssrContext", {
        get: function() {
            return this.$vnode && this.$vnode.ssrContext
        }
    }), Object.defineProperty(hn, "FunctionalRenderContext", {
        value: Gt
    }), hn.version = "2.5.16";
    var An = s("style,class"),
        On = s("input,textarea,option,select,progress"),
        Sn = function(e, t, n) {
            return "value" === n && On(e) && "button" !== t || "selected" === n && "option" === e || "checked" === n && "input" === e || "muted" === n && "video" === e
        },
        Tn = s("contenteditable,draggable,spellcheck"),
        En = s("allowfullscreen,async,autofocus,autoplay,checked,compact,controls,declare,default,defaultchecked,defaultmuted,defaultselected,defer,disabled,enabled,formnovalidate,hidden,indeterminate,inert,ismap,itemscope,loop,multiple,muted,nohref,noresize,noshade,novalidate,nowrap,open,pauseonexit,readonly,required,reversed,scoped,seamless,selected,sortable,translate,truespeed,typemustmatch,visible"),
        jn = "http://www.w3.org/1999/xlink",
        Nn = function(e) {
            return ":" === e.charAt(5) && "xlink" === e.slice(0, 5)
        },
        Ln = function(e) {
            return Nn(e) ? e.slice(6, e.length) : ""
        },
        In = function(e) {
            return null == e || !1 === e
        };

    function Mn(e) {
        for (var t = e.data, n = e, r = e; D(r.componentInstance);)(r = r.componentInstance._vnode) && r.data && (t = Dn(r.data, t));
        for (; D(n = n.parent);) n && n.data && (t = Dn(t, n.data));
        return function(e, t) {
            if (D(e) || D(t)) return Pn(e, Fn(t));
            return ""
        }(t.staticClass, t.class)
    }

    function Dn(e, t) {
        return {
            staticClass: Pn(e.staticClass, t.staticClass),
            class: D(e.class) ? [e.class, t.class] : t.class
        }
    }

    function Pn(e, t) {
        return e ? t ? e + " " + t : e : t || ""
    }

    function Fn(e) {
        return Array.isArray(e) ? function(e) {
            for (var t, n = "", r = 0, i = e.length; r < i; r++) D(t = Fn(e[r])) && "" !== t && (n && (n += " "), n += t);
            return n
        }(e) : P(e) ? function(e) {
            var t = "";
            for (var n in e) e[n] && (t && (t += " "), t += n);
            return t
        }(e) : "string" == typeof e ? e : ""
    }
    var Rn = {
            svg: "http://www.w3.org/2000/svg",
            math: "http://www.w3.org/1998/Math/MathML"
        },
        Hn = s("html,body,base,head,link,meta,style,title,address,article,aside,footer,header,h1,h2,h3,h4,h5,h6,hgroup,nav,section,div,dd,dl,dt,figcaption,figure,picture,hr,img,li,main,ol,p,pre,ul,a,b,abbr,bdi,bdo,br,cite,code,data,dfn,em,i,kbd,mark,q,rp,rt,rtc,ruby,s,samp,small,span,strong,sub,sup,time,u,var,wbr,area,audio,map,track,video,embed,object,param,source,canvas,script,noscript,del,ins,caption,col,colgroup,table,thead,tbody,td,th,tr,button,datalist,fieldset,form,input,label,legend,meter,optgroup,option,output,progress,select,textarea,details,dialog,menu,menuitem,summary,content,element,shadow,template,blockquote,iframe,tfoot"),
        Bn = s("svg,animate,circle,clippath,cursor,defs,desc,ellipse,filter,font-face,foreignObject,g,glyph,image,line,marker,mask,missing-glyph,path,pattern,polygon,polyline,rect,switch,symbol,text,textpath,tspan,use,view", !0),
        Un = function(e) {
            return Hn(e) || Bn(e)
        };

    function Vn(e) {
        return Bn(e) ? "svg" : "math" === e ? "math" : void 0
    }
    var zn = Object.create(null);
    var Kn = s("text,number,password,search,email,tel,url");

    function Jn(e) {
        if ("string" == typeof e) {
            var t = document.querySelector(e);
            return t || document.createElement("div")
        }
        return e
    }
    var qn = Object.freeze({
            createElement: function(e, t) {
                var n = document.createElement(e);
                return "select" !== e || t.data && t.data.attrs && void 0 !== t.data.attrs.multiple && n.setAttribute("multiple", "multiple"), n
            },
            createElementNS: function(e, t) {
                return document.createElementNS(Rn[e], t)
            },
            createTextNode: function(e) {
                return document.createTextNode(e)
            },
            createComment: function(e) {
                return document.createComment(e)
            },
            insertBefore: function(e, t, n) {
                e.insertBefore(t, n)
            },
            removeChild: function(e, t) {
                e.removeChild(t)
            },
            appendChild: function(e, t) {
                e.appendChild(t)
            },
            parentNode: function(e) {
                return e.parentNode
            },
            nextSibling: function(e) {
                return e.nextSibling
            },
            tagName: function(e) {
                return e.tagName
            },
            setTextContent: function(e, t) {
                e.textContent = t
            },
            setStyleScope: function(e, t) {
                e.setAttribute(t, "")
            }
        }),
        Wn = {
            create: function(e, t) {
                Gn(t)
            },
            update: function(e, t) {
                e.data.ref !== t.data.ref && (Gn(e, !0), Gn(t))
            },
            destroy: function(e) {
                Gn(e, !0)
            }
        };

    function Gn(e, t) {
        var n = e.data.ref;
        if (D(n)) {
            var r = e.context,
                i = e.componentInstance || e.elm,
                o = r.$refs;
            t ? Array.isArray(o[n]) ? f(o[n], i) : o[n] === i && (o[n] = void 0) : e.data.refInFor ? Array.isArray(o[n]) ? o[n].indexOf(i) < 0 && o[n].push(i) : o[n] = [i] : o[n] = i
        }
    }
    var Zn = new le("", {}, []),
        Xn = ["create", "activate", "update", "remove", "destroy"];

    function Yn(e, t) {
        return e.key === t.key && (e.tag === t.tag && e.isComment === t.isComment && D(e.data) === D(t.data) && function(e, t) {
            if ("input" !== e.tag) return !0;
            var n, r = D(n = e.data) && D(n = n.attrs) && n.type,
                i = D(n = t.data) && D(n = n.attrs) && n.type;
            return r === i || Kn(r) && Kn(i)
        }(e, t) || S(e.isAsyncPlaceholder) && e.asyncFactory === t.asyncFactory && M(t.asyncFactory.error))
    }

    function Qn(e, t, n) {
        var r, i, o = {};
        for (r = t; r <= n; ++r) D(i = e[r].key) && (o[i] = r);
        return o
    }
    var er = {
        create: tr,
        update: tr,
        destroy: function(e) {
            tr(e, Zn)
        }
    };

    function tr(e, t) {
        (e.data.directives || t.data.directives) && function(t, n) {
            var e, r, i, o = t === Zn,
                a = n === Zn,
                s = rr(t.data.directives, t.context),
                c = rr(n.data.directives, n.context),
                l = [],
                u = [];
            for (e in c) r = s[e], i = c[e], r ? (i.oldValue = r.value, ir(i, "update", n, t), i.def && i.def.componentUpdated && u.push(i)) : (ir(i, "bind", n, t), i.def && i.def.inserted && l.push(i));
            if (l.length) {
                var f = function() {
                    for (var e = 0; e < l.length; e++) ir(l[e], "inserted", n, t)
                };
                o ? rt(n, "insert", f) : f()
            }
            u.length && rt(n, "postpatch", function() {
                for (var e = 0; e < u.length; e++) ir(u[e], "componentUpdated", n, t)
            });
            if (!o)
                for (e in s) c[e] || ir(s[e], "unbind", t, t, a)
        }(e, t)
    }
    var nr = Object.create(null);

    function rr(e, t) {
        var n, r, i, o = Object.create(null);
        if (!e) return o;
        for (n = 0; n < e.length; n++)(r = e[n]).modifiers || (r.modifiers = nr), (o[(i = r, i.rawName || i.name + "." + Object.keys(i.modifiers || {}).join("."))] = r).def = Le(t.$options, "directives", r.name);
        return o
    }

    function ir(t, n, r, e, i) {
        var o = t.def && t.def[n];
        if (o) try {
            o(r.elm, t, r, e, i)
        } catch (e) {
            Fe(e, r.context, "directive " + t.name + " " + n + " hook")
        }
    }
    var or = [Wn, er];

    function ar(e, t) {
        var n = t.componentOptions;
        if (!(D(n) && !1 === n.Ctor.options.inheritAttrs || M(e.data.attrs) && M(t.data.attrs))) {
            var r, i, o = t.elm,
                a = e.data.attrs || {},
                s = t.data.attrs || {};
            for (r in D(s.__ob__) && (s = t.data.attrs = m({}, s)), s) i = s[r], a[r] !== i && sr(o, r, i);
            for (r in (K || q) && s.value !== a.value && sr(o, "value", s.value), a) M(s[r]) && (Nn(r) ? o.removeAttributeNS(jn, Ln(r)) : Tn(r) || o.removeAttribute(r))
        }
    }

    function sr(e, t, n) {
        -1 < e.tagName.indexOf("-") ? cr(e, t, n) : En(t) ? In(n) ? e.removeAttribute(t) : (n = "allowfullscreen" === t && "EMBED" === e.tagName ? "true" : t, e.setAttribute(t, n)) : Tn(t) ? e.setAttribute(t, In(n) || "false" === n ? "false" : "true") : Nn(t) ? In(n) ? e.removeAttributeNS(jn, Ln(t)) : e.setAttributeNS(jn, t, n) : cr(e, t, n)
    }

    function cr(t, e, n) {
        if (In(n)) t.removeAttribute(e);
        else {
            if (K && !J && "TEXTAREA" === t.tagName && "placeholder" === e && !t.__ieph) {
                var r = function(e) {
                    e.stopImmediatePropagation(), t.removeEventListener("input", r)
                };
                t.addEventListener("input", r), t.__ieph = !0
            }
            t.setAttribute(e, n)
        }
    }
    var lr = {
        create: ar,
        update: ar
    };

    function ur(e, t) {
        var n = t.elm,
            r = t.data,
            i = e.data;
        if (!(M(r.staticClass) && M(r.class) && (M(i) || M(i.staticClass) && M(i.class)))) {
            var o = Mn(t),
                a = n._transitionClasses;
            D(a) && (o = Pn(o, Fn(a))), o !== n._prevClass && (n.setAttribute("class", o), n._prevClass = o)
        }
    }
    var fr, pr, dr, vr, hr, mr, yr = {
            create: ur,
            update: ur
        },
        gr = /[\w).+\-_$\]]/;

    function _r(e) {
        var t, n, r, i, o, a = !1,
            s = !1,
            c = !1,
            l = !1,
            u = 0,
            f = 0,
            p = 0,
            d = 0;
        for (r = 0; r < e.length; r++)
            if (n = t, t = e.charCodeAt(r), a) 39 === t && 92 !== n && (a = !1);
            else if (s) 34 === t && 92 !== n && (s = !1);
        else if (c) 96 === t && 92 !== n && (c = !1);
        else if (l) 47 === t && 92 !== n && (l = !1);
        else if (124 !== t || 124 === e.charCodeAt(r + 1) || 124 === e.charCodeAt(r - 1) || u || f || p) {
            switch (t) {
                case 34:
                    s = !0;
                    break;
                case 39:
                    a = !0;
                    break;
                case 96:
                    c = !0;
                    break;
                case 40:
                    p++;
                    break;
                case 41:
                    p--;
                    break;
                case 91:
                    f++;
                    break;
                case 93:
                    f--;
                    break;
                case 123:
                    u++;
                    break;
                case 125:
                    u--
            }
            if (47 === t) {
                for (var v = r - 1, h = void 0; 0 <= v && " " === (h = e.charAt(v)); v--);
                h && gr.test(h) || (l = !0)
            }
        } else void 0 === i ? (d = r + 1, i = e.slice(0, r).trim()) : m();

        function m() {
            (o || (o = [])).push(e.slice(d, r).trim()), d = r + 1
        }
        if (void 0 === i ? i = e.slice(0, r).trim() : 0 !== d && m(), o)
            for (r = 0; r < o.length; r++) i = br(i, o[r]);
        return i
    }

    function br(e, t) {
        var n = t.indexOf("(");
        if (n < 0) return '_f("' + t + '")(' + e + ")";
        var r = t.slice(0, n),
            i = t.slice(n + 1);
        return '_f("' + r + '")(' + e + (")" !== i ? "," + i : i)
    }

    function $r(e) {
        console.error("[Vue compiler]: " + e)
    }

    function wr(e, t) {
        return e ? e.map(function(e) {
            return e[t]
        }).filter(function(e) {
            return e
        }) : []
    }

    function Cr(e, t, n) {
        (e.props || (e.props = [])).push({
            name: t,
            value: n
        }), e.plain = !1
    }

    function xr(e, t, n) {
        (e.attrs || (e.attrs = [])).push({
            name: t,
            value: n
        }), e.plain = !1
    }

    function kr(e, t, n) {
        e.attrsMap[t] = n, e.attrsList.push({
            name: t,
            value: n
        })
    }

    function Ar(e, t, n, r, i, o) {
        var a;
        (r = r || y).capture && (delete r.capture, t = "!" + t), r.once && (delete r.once, t = "~" + t), r.passive && (delete r.passive, t = "&" + t), "click" === t && (r.right ? (t = "contextmenu", delete r.right) : r.middle && (t = "mouseup")), r.native ? (delete r.native, a = e.nativeEvents || (e.nativeEvents = {})) : a = e.events || (e.events = {});
        var s = {
            value: n.trim()
        };
        r !== y && (s.modifiers = r);
        var c = a[t];
        Array.isArray(c) ? i ? c.unshift(s) : c.push(s) : a[t] = c ? i ? [s, c] : [c, s] : s, e.plain = !1
    }

    function Or(e, t, n) {
        var r = Sr(e, ":" + t) || Sr(e, "v-bind:" + t);
        if (null != r) return _r(r);
        if (!1 !== n) {
            var i = Sr(e, t);
            if (null != i) return JSON.stringify(i)
        }
    }

    function Sr(e, t, n) {
        var r;
        if (null != (r = e.attrsMap[t]))
            for (var i = e.attrsList, o = 0, a = i.length; o < a; o++)
                if (i[o].name === t) {
                    i.splice(o, 1);
                    break
                } return n && delete e.attrsMap[t], r
    }

    function Tr(e, t, n) {
        var r = n || {},
            i = r.number,
            o = "$$v",
            a = o;
        r.trim && (a = "(typeof $$v === 'string'? $$v.trim(): $$v)"), i && (a = "_n(" + a + ")");
        var s = Er(t, a);
        e.model = {
            value: "(" + t + ")",
            expression: '"' + t + '"',
            callback: "function ($$v) {" + s + "}"
        }
    }

    function Er(e, t) {
        var n = function(e) {
            if (e = e.trim(), fr = e.length, e.indexOf("[") < 0 || e.lastIndexOf("]") < fr - 1) return -1 < (vr = e.lastIndexOf(".")) ? {
                exp: e.slice(0, vr),
                key: '"' + e.slice(vr + 1) + '"'
            } : {
                exp: e,
                key: null
            };
            pr = e, vr = hr = mr = 0;
            for (; !Nr();) Lr(dr = jr()) ? Mr(dr) : 91 === dr && Ir(dr);
            return {
                exp: e.slice(0, hr),
                key: e.slice(hr + 1, mr)
            }
        }(e);
        return null === n.key ? e + "=" + t : "$set(" + n.exp + ", " + n.key + ", " + t + ")"
    }

    function jr() {
        return pr.charCodeAt(++vr)
    }

    function Nr() {
        return fr <= vr
    }

    function Lr(e) {
        return 34 === e || 39 === e
    }

    function Ir(e) {
        var t = 1;
        for (hr = vr; !Nr();)
            if (Lr(e = jr())) Mr(e);
            else if (91 === e && t++, 93 === e && t--, 0 === t) {
            mr = vr;
            break
        }
    }

    function Mr(e) {
        for (var t = e; !Nr() && (e = jr()) !== t;);
    }
    var Dr, Pr = "__r",
        Fr = "__c";

    function Rr(e, t, n, r, i) {
        var o, a, s, c, l;
        t = (o = t)._withTask || (o._withTask = function() {
            Je = !0;
            var e = o.apply(null, arguments);
            return Je = !1, e
        }), n && (a = t, s = e, c = r, l = Dr, t = function e() {
            null !== a.apply(null, arguments) && Hr(s, e, c, l)
        }), Dr.addEventListener(e, t, Z ? {
            capture: r,
            passive: i
        } : r)
    }

    function Hr(e, t, n, r) {
        (r || Dr).removeEventListener(e, t._withTask || t, n)
    }

    function Br(e, t) {
        if (!M(e.data.on) || !M(t.data.on)) {
            var n = t.data.on || {},
                r = e.data.on || {};
            Dr = t.elm,
                function(e) {
                    if (D(e[Pr])) {
                        var t = K ? "change" : "input";
                        e[t] = [].concat(e[Pr], e[t] || []), delete e[Pr]
                    }
                    D(e[Fr]) && (e.change = [].concat(e[Fr], e.change || []), delete e[Fr])
                }(n), nt(n, r, Rr, Hr, t.context), Dr = void 0
        }
    }
    var Ur = {
        create: Br,
        update: Br
    };

    function Vr(e, t) {
        if (!M(e.data.domProps) || !M(t.data.domProps)) {
            var n, r, i, o, a = t.elm,
                s = e.data.domProps || {},
                c = t.data.domProps || {};
            for (n in D(c.__ob__) && (c = t.data.domProps = m({}, c)), s) M(c[n]) && (a[n] = "");
            for (n in c) {
                if (r = c[n], "textContent" === n || "innerHTML" === n) {
                    if (t.children && (t.children.length = 0), r === s[n]) continue;
                    1 === a.childNodes.length && a.removeChild(a.childNodes[0])
                }
                if ("value" === n) {
                    var l = M(a._value = r) ? "" : String(r);
                    o = l, (i = a).composing || "OPTION" !== i.tagName && ! function(e, t) {
                        var n = !0;
                        try {
                            n = document.activeElement !== e
                        } catch (e) {}
                        return n && e.value !== t
                    }(i, o) && ! function(e, t) {
                        var n = e.value,
                            r = e._vModifiers;
                        if (D(r)) {
                            if (r.lazy) return !1;
                            if (r.number) return F(n) !== F(t);
                            if (r.trim) return n.trim() !== t.trim()
                        }
                        return n !== t
                    }(i, o) || (a.value = l)
                } else a[n] = r
            }
        }
    }
    var zr = {
            create: Vr,
            update: Vr
        },
        Kr = e(function(e) {
            var n = {},
                r = /:(.+)/;
            return e.split(/;(?![^(]*\))/g).forEach(function(e) {
                if (e) {
                    var t = e.split(r);
                    1 < t.length && (n[t[0].trim()] = t[1].trim())
                }
            }), n
        });

    function Jr(e) {
        var t = qr(e.style);
        return e.staticStyle ? m(e.staticStyle, t) : t
    }

    function qr(e) {
        return Array.isArray(e) ? b(e) : "string" == typeof e ? Kr(e) : e
    }
    var Wr, Gr = /^--/,
        Zr = /\s*!important$/,
        Xr = function(e, t, n) {
            if (Gr.test(t)) e.style.setProperty(t, n);
            else if (Zr.test(n)) e.style.setProperty(t, n.replace(Zr, ""), "important");
            else {
                var r = Qr(t);
                if (Array.isArray(n))
                    for (var i = 0, o = n.length; i < o; i++) e.style[r] = n[i];
                else e.style[r] = n
            }
        },
        Yr = ["Webkit", "Moz", "ms"],
        Qr = e(function(e) {
            if (Wr = Wr || document.createElement("div").style, "filter" !== (e = g(e)) && e in Wr) return e;
            for (var t = e.charAt(0).toUpperCase() + e.slice(1), n = 0; n < Yr.length; n++) {
                var r = Yr[n] + t;
                if (r in Wr) return r
            }
        });

    function ei(e, t) {
        var n = t.data,
            r = e.data;
        if (!(M(n.staticStyle) && M(n.style) && M(r.staticStyle) && M(r.style))) {
            var i, o, a = t.elm,
                s = r.staticStyle,
                c = r.normalizedStyle || r.style || {},
                l = s || c,
                u = qr(t.data.style) || {};
            t.data.normalizedStyle = D(u.__ob__) ? m({}, u) : u;
            var f = function(e, t) {
                var n, r = {};
                if (t)
                    for (var i = e; i.componentInstance;)(i = i.componentInstance._vnode) && i.data && (n = Jr(i.data)) && m(r, n);
                (n = Jr(e.data)) && m(r, n);
                for (var o = e; o = o.parent;) o.data && (n = Jr(o.data)) && m(r, n);
                return r
            }(t, !0);
            for (o in l) M(f[o]) && Xr(a, o, "");
            for (o in f)(i = f[o]) !== l[o] && Xr(a, o, null == i ? "" : i)
        }
    }
    var ti = {
        create: ei,
        update: ei
    };

    function ni(t, e) {
        if (e && (e = e.trim()))
            if (t.classList) - 1 < e.indexOf(" ") ? e.split(/\s+/).forEach(function(e) {
                return t.classList.add(e)
            }) : t.classList.add(e);
            else {
                var n = " " + (t.getAttribute("class") || "") + " ";
                n.indexOf(" " + e + " ") < 0 && t.setAttribute("class", (n + e).trim())
            }
    }

    function ri(t, e) {
        if (e && (e = e.trim()))
            if (t.classList) - 1 < e.indexOf(" ") ? e.split(/\s+/).forEach(function(e) {
                return t.classList.remove(e)
            }) : t.classList.remove(e), t.classList.length || t.removeAttribute("class");
            else {
                for (var n = " " + (t.getAttribute("class") || "") + " ", r = " " + e + " "; 0 <= n.indexOf(r);) n = n.replace(r, " ");
                (n = n.trim()) ? t.setAttribute("class", n): t.removeAttribute("class")
            }
    }

    function ii(e) {
        if (e) {
            if ("object" == typeof e) {
                var t = {};
                return !1 !== e.css && m(t, oi(e.name || "v")), m(t, e), t
            }
            return "string" == typeof e ? oi(e) : void 0
        }
    }
    var oi = e(function(e) {
            return {
                enterClass: e + "-enter",
                enterToClass: e + "-enter-to",
                enterActiveClass: e + "-enter-active",
                leaveClass: e + "-leave",
                leaveToClass: e + "-leave-to",
                leaveActiveClass: e + "-leave-active"
            }
        }),
        ai = B && !J,
        si = "transition",
        ci = "animation",
        li = "transition",
        ui = "transitionend",
        fi = "animation",
        pi = "animationend";
    ai && (void 0 === window.ontransitionend && void 0 !== window.onwebkittransitionend && (li = "WebkitTransition", ui = "webkitTransitionEnd"), void 0 === window.onanimationend && void 0 !== window.onwebkitanimationend && (fi = "WebkitAnimation", pi = "webkitAnimationEnd"));
    var di = B ? window.requestAnimationFrame ? window.requestAnimationFrame.bind(window) : setTimeout : function(e) {
        return e()
    };

    function vi(e) {
        di(function() {
            di(e)
        })
    }

    function hi(e, t) {
        var n = e._transitionClasses || (e._transitionClasses = []);
        n.indexOf(t) < 0 && (n.push(t), ni(e, t))
    }

    function mi(e, t) {
        e._transitionClasses && f(e._transitionClasses, t), ri(e, t)
    }

    function yi(t, e, n) {
        var r = _i(t, e),
            i = r.type,
            o = r.timeout,
            a = r.propCount;
        if (!i) return n();
        var s = i === si ? ui : pi,
            c = 0,
            l = function() {
                t.removeEventListener(s, u), n()
            },
            u = function(e) {
                e.target === t && ++c >= a && l()
            };
        setTimeout(function() {
            c < a && l()
        }, o + 1), t.addEventListener(s, u)
    }
    var gi = /\b(transform|all)(,|$)/;

    function _i(e, t) {
        var n, r = window.getComputedStyle(e),
            i = r[li + "Delay"].split(", "),
            o = r[li + "Duration"].split(", "),
            a = bi(i, o),
            s = r[fi + "Delay"].split(", "),
            c = r[fi + "Duration"].split(", "),
            l = bi(s, c),
            u = 0,
            f = 0;
        return t === si ? 0 < a && (n = si, u = a, f = o.length) : t === ci ? 0 < l && (n = ci, u = l, f = c.length) : f = (n = 0 < (u = Math.max(a, l)) ? l < a ? si : ci : null) ? n === si ? o.length : c.length : 0, {
            type: n,
            timeout: u,
            propCount: f,
            hasTransform: n === si && gi.test(r[li + "Property"])
        }
    }

    function bi(n, e) {
        for (; n.length < e.length;) n = n.concat(n);
        return Math.max.apply(null, e.map(function(e, t) {
            return $i(e) + $i(n[t])
        }))
    }

    function $i(e) {
        return 1e3 * Number(e.slice(0, -1))
    }

    function wi(n, e) {
        var r = n.elm;
        D(r._leaveCb) && (r._leaveCb.cancelled = !0, r._leaveCb());
        var t = ii(n.data.transition);
        if (!M(t) && !D(r._enterCb) && 1 === r.nodeType) {
            for (var i = t.css, o = t.type, a = t.enterClass, s = t.enterToClass, c = t.enterActiveClass, l = t.appearClass, u = t.appearToClass, f = t.appearActiveClass, p = t.beforeEnter, d = t.enter, v = t.afterEnter, h = t.enterCancelled, m = t.beforeAppear, y = t.appear, g = t.afterAppear, _ = t.appearCancelled, b = t.duration, $ = mt, w = mt.$vnode; w && w.parent;) $ = (w = w.parent).context;
            var C = !$._isMounted || !n.isRootInsert;
            if (!C || y || "" === y) {
                var x = C && l ? l : a,
                    k = C && f ? f : c,
                    A = C && u ? u : s,
                    O = C && m || p,
                    S = C && "function" == typeof y ? y : d,
                    T = C && g || v,
                    E = C && _ || h,
                    j = F(P(b) ? b.enter : b),
                    N = !1 !== i && !J,
                    L = ki(S),
                    I = r._enterCb = R(function() {
                        N && (mi(r, A), mi(r, k)), I.cancelled ? (N && mi(r, x), E && E(r)) : T && T(r), r._enterCb = null
                    });
                n.data.show || rt(n, "insert", function() {
                    var e = r.parentNode,
                        t = e && e._pending && e._pending[n.key];
                    t && t.tag === n.tag && t.elm._leaveCb && t.elm._leaveCb(), S && S(r, I)
                }), O && O(r), N && (hi(r, x), hi(r, k), vi(function() {
                    mi(r, x), I.cancelled || (hi(r, A), L || (xi(j) ? setTimeout(I, j) : yi(r, o, I)))
                })), n.data.show && (e && e(), S && S(r, I)), N || L || I()
            }
        }
    }

    function Ci(e, t) {
        var n = e.elm;
        D(n._enterCb) && (n._enterCb.cancelled = !0, n._enterCb());
        var r = ii(e.data.transition);
        if (M(r) || 1 !== n.nodeType) return t();
        if (!D(n._leaveCb)) {
            var i = r.css,
                o = r.type,
                a = r.leaveClass,
                s = r.leaveToClass,
                c = r.leaveActiveClass,
                l = r.beforeLeave,
                u = r.leave,
                f = r.afterLeave,
                p = r.leaveCancelled,
                d = r.delayLeave,
                v = r.duration,
                h = !1 !== i && !J,
                m = ki(u),
                y = F(P(v) ? v.leave : v),
                g = n._leaveCb = R(function() {
                    n.parentNode && n.parentNode._pending && (n.parentNode._pending[e.key] = null), h && (mi(n, s), mi(n, c)), g.cancelled ? (h && mi(n, a), p && p(n)) : (t(), f && f(n)), n._leaveCb = null
                });
            d ? d(_) : _()
        }

        function _() {
            g.cancelled || (e.data.show || ((n.parentNode._pending || (n.parentNode._pending = {}))[e.key] = e), l && l(n), h && (hi(n, a), hi(n, c), vi(function() {
                mi(n, a), g.cancelled || (hi(n, s), m || (xi(y) ? setTimeout(g, y) : yi(n, o, g)))
            })), u && u(n, g), h || m || g())
        }
    }

    function xi(e) {
        return "number" == typeof e && !isNaN(e)
    }

    function ki(e) {
        if (M(e)) return !1;
        var t = e.fns;
        return D(t) ? ki(Array.isArray(t) ? t[0] : t) : 1 < (e._length || e.length)
    }

    function Ai(e, t) {
        !0 !== t.data.show && wi(t)
    }
    var Oi = function(e) {
        var r, t, g = {},
            n = e.modules,
            _ = e.nodeOps;
        for (r = 0; r < Xn.length; ++r)
            for (g[Xn[r]] = [], t = 0; t < n.length; ++t) D(n[t][Xn[r]]) && g[Xn[r]].push(n[t][Xn[r]]);

        function o(e) {
            var t = _.parentNode(e);
            D(t) && _.removeChild(t, e)
        }

        function b(e, t, n, r, i, o, a) {
            if (D(e.elm) && D(o) && (e = o[a] = de(e)), e.isRootInsert = !i, ! function(e, t, n, r) {
                    var i = e.data;
                    if (D(i)) {
                        var o = D(e.componentInstance) && i.keepAlive;
                        if (D(i = i.hook) && D(i = i.init) && i(e, !1, n, r), D(e.componentInstance)) return d(e, t), S(o) && function(e, t, n, r) {
                            for (var i, o = e; o.componentInstance;)
                                if (o = o.componentInstance._vnode, D(i = o.data) && D(i = i.transition)) {
                                    for (i = 0; i < g.activate.length; ++i) g.activate[i](Zn, o);
                                    t.push(o);
                                    break
                                } u(n, e.elm, r)
                        }(e, t, n, r), !0
                    }
                }(e, t, n, r)) {
                var s = e.data,
                    c = e.children,
                    l = e.tag;
                D(l) ? (e.elm = e.ns ? _.createElementNS(e.ns, l) : _.createElement(l, e), f(e), v(e, c, t), D(s) && h(e, t)) : S(e.isComment) ? e.elm = _.createComment(e.text) : e.elm = _.createTextNode(e.text), u(n, e.elm, r)
            }
        }

        function d(e, t) {
            D(e.data.pendingInsert) && (t.push.apply(t, e.data.pendingInsert), e.data.pendingInsert = null), e.elm = e.componentInstance.$el, $(e) ? (h(e, t), f(e)) : (Gn(e), t.push(e))
        }

        function u(e, t, n) {
            D(e) && (D(n) ? n.parentNode === e && _.insertBefore(e, t, n) : _.appendChild(e, t))
        }

        function v(e, t, n) {
            if (Array.isArray(t))
                for (var r = 0; r < t.length; ++r) b(t[r], n, e.elm, null, !0, t, r);
            else T(e.text) && _.appendChild(e.elm, _.createTextNode(String(e.text)))
        }

        function $(e) {
            for (; e.componentInstance;) e = e.componentInstance._vnode;
            return D(e.tag)
        }

        function h(e, t) {
            for (var n = 0; n < g.create.length; ++n) g.create[n](Zn, e);
            D(r = e.data.hook) && (D(r.create) && r.create(Zn, e), D(r.insert) && t.push(e))
        }

        function f(e) {
            var t;
            if (D(t = e.fnScopeId)) _.setStyleScope(e.elm, t);
            else
                for (var n = e; n;) D(t = n.context) && D(t = t.$options._scopeId) && _.setStyleScope(e.elm, t), n = n.parent;
            D(t = mt) && t !== e.context && t !== e.fnContext && D(t = t.$options._scopeId) && _.setStyleScope(e.elm, t)
        }

        function y(e, t, n, r, i, o) {
            for (; r <= i; ++r) b(n[r], o, e, t, !1, n, r)
        }

        function w(e) {
            var t, n, r = e.data;
            if (D(r))
                for (D(t = r.hook) && D(t = t.destroy) && t(e), t = 0; t < g.destroy.length; ++t) g.destroy[t](e);
            if (D(t = e.children))
                for (n = 0; n < e.children.length; ++n) w(e.children[n])
        }

        function C(e, t, n, r) {
            for (; n <= r; ++n) {
                var i = t[n];
                D(i) && (D(i.tag) ? (a(i), w(i)) : o(i.elm))
            }
        }

        function a(e, t) {
            if (D(t) || D(e.data)) {
                var n, r = g.remove.length + 1;
                for (D(t) ? t.listeners += r : t = function(e, t) {
                        function n() {
                            0 == --n.listeners && o(e)
                        }
                        return n.listeners = t, n
                    }(e.elm, r), D(n = e.componentInstance) && D(n = n._vnode) && D(n.data) && a(n, t), n = 0; n < g.remove.length; ++n) g.remove[n](e, t);
                D(n = e.data.hook) && D(n = n.remove) ? n(e, t) : t()
            } else o(e.elm)
        }

        function x(e, t, n, r) {
            for (var i = n; i < r; i++) {
                var o = t[i];
                if (D(o) && Yn(e, o)) return i
            }
        }

        function k(e, t, n, r) {
            if (e !== t) {
                var i = t.elm = e.elm;
                if (S(e.isAsyncPlaceholder)) D(t.asyncFactory.resolved) ? O(e.elm, t, n) : t.isAsyncPlaceholder = !0;
                else if (S(t.isStatic) && S(e.isStatic) && t.key === e.key && (S(t.isCloned) || S(t.isOnce))) t.componentInstance = e.componentInstance;
                else {
                    var o, a = t.data;
                    D(a) && D(o = a.hook) && D(o = o.prepatch) && o(e, t);
                    var s = e.children,
                        c = t.children;
                    if (D(a) && $(t)) {
                        for (o = 0; o < g.update.length; ++o) g.update[o](e, t);
                        D(o = a.hook) && D(o = o.update) && o(e, t)
                    }
                    M(t.text) ? D(s) && D(c) ? s !== c && function(e, t, n, r, i) {
                        for (var o, a, s, c = 0, l = 0, u = t.length - 1, f = t[0], p = t[u], d = n.length - 1, v = n[0], h = n[d], m = !i; c <= u && l <= d;) M(f) ? f = t[++c] : M(p) ? p = t[--u] : Yn(f, v) ? (k(f, v, r), f = t[++c], v = n[++l]) : Yn(p, h) ? (k(p, h, r), p = t[--u], h = n[--d]) : Yn(f, h) ? (k(f, h, r), m && _.insertBefore(e, f.elm, _.nextSibling(p.elm)), f = t[++c], h = n[--d]) : (Yn(p, v) ? (k(p, v, r), m && _.insertBefore(e, p.elm, f.elm), p = t[--u]) : (M(o) && (o = Qn(t, c, u)), M(a = D(v.key) ? o[v.key] : x(v, t, c, u)) ? b(v, r, e, f.elm, !1, n, l) : Yn(s = t[a], v) ? (k(s, v, r), t[a] = void 0, m && _.insertBefore(e, s.elm, f.elm)) : b(v, r, e, f.elm, !1, n, l)), v = n[++l]);
                        u < c ? y(e, M(n[d + 1]) ? null : n[d + 1].elm, n, l, d, r) : d < l && C(0, t, c, u)
                    }(i, s, c, n, r) : D(c) ? (D(e.text) && _.setTextContent(i, ""), y(i, null, c, 0, c.length - 1, n)) : D(s) ? C(0, s, 0, s.length - 1) : D(e.text) && _.setTextContent(i, "") : e.text !== t.text && _.setTextContent(i, t.text), D(a) && D(o = a.hook) && D(o = o.postpatch) && o(e, t)
                }
            }
        }

        function A(e, t, n) {
            if (S(n) && D(e.parent)) e.parent.data.pendingInsert = t;
            else
                for (var r = 0; r < t.length; ++r) t[r].data.hook.insert(t[r])
        }
        var m = s("attrs,class,staticClass,staticStyle,key");

        function O(e, t, n, r) {
            var i, o = t.tag,
                a = t.data,
                s = t.children;
            if (r = r || a && a.pre, t.elm = e, S(t.isComment) && D(t.asyncFactory)) return t.isAsyncPlaceholder = !0;
            if (D(a) && (D(i = a.hook) && D(i = i.init) && i(t, !0), D(i = t.componentInstance))) return d(t, n), !0;
            if (D(o)) {
                if (D(s))
                    if (e.hasChildNodes())
                        if (D(i = a) && D(i = i.domProps) && D(i = i.innerHTML)) {
                            if (i !== e.innerHTML) return !1
                        } else {
                            for (var c = !0, l = e.firstChild, u = 0; u < s.length; u++) {
                                if (!l || !O(l, s[u], n, r)) {
                                    c = !1;
                                    break
                                }
                                l = l.nextSibling
                            }
                            if (!c || l) return !1
                        }
                else v(t, s, n);
                if (D(a)) {
                    var f = !1;
                    for (var p in a)
                        if (!m(p)) {
                            f = !0, h(t, n);
                            break
                        }! f && a.class && Ye(a.class)
                }
            } else e.data !== t.text && (e.data = t.text);
            return !0
        }
        return function(e, t, n, r, i, o) {
            if (!M(t)) {
                var a, s = !1,
                    c = [];
                if (M(e)) s = !0, b(t, c, i, o);
                else {
                    var l = D(e.nodeType);
                    if (!l && Yn(e, t)) k(e, t, c, r);
                    else {
                        if (l) {
                            if (1 === e.nodeType && e.hasAttribute(E) && (e.removeAttribute(E), n = !0), S(n) && O(e, t, c)) return A(t, c, !0), e;
                            a = e, e = new le(_.tagName(a).toLowerCase(), {}, [], void 0, a)
                        }
                        var u = e.elm,
                            f = _.parentNode(u);
                        if (b(t, c, u._leaveCb ? null : f, _.nextSibling(u)), D(t.parent))
                            for (var p = t.parent, d = $(t); p;) {
                                for (var v = 0; v < g.destroy.length; ++v) g.destroy[v](p);
                                if (p.elm = t.elm, d) {
                                    for (var h = 0; h < g.create.length; ++h) g.create[h](Zn, p);
                                    var m = p.data.hook.insert;
                                    if (m.merged)
                                        for (var y = 1; y < m.fns.length; y++) m.fns[y]()
                                } else Gn(p);
                                p = p.parent
                            }
                        D(f) ? C(0, [e], 0, 0) : D(e.tag) && w(e)
                    }
                }
                return A(t, c, s), t.elm
            }
            D(e) && w(e)
        }
    }({
        nodeOps: qn,
        modules: [lr, yr, Ur, zr, ti, B ? {
            create: Ai,
            activate: Ai,
            remove: function(e, t) {
                !0 !== e.data.show ? Ci(e, t) : t()
            }
        } : {}].concat(or)
    });
    J && document.addEventListener("selectionchange", function() {
        var e = document.activeElement;
        e && e.vmodel && Mi(e, "input")
    });
    var Si = {
        inserted: function(e, t, n, r) {
            "select" === n.tag ? (r.elm && !r.elm._vOptions ? rt(n, "postpatch", function() {
                Si.componentUpdated(e, t, n)
            }) : Ti(e, t, n.context), e._vOptions = [].map.call(e.options, Ni)) : ("textarea" === n.tag || Kn(e.type)) && (e._vModifiers = t.modifiers, t.modifiers.lazy || (e.addEventListener("compositionstart", Li), e.addEventListener("compositionend", Ii), e.addEventListener("change", Ii), J && (e.vmodel = !0)))
        },
        componentUpdated: function(e, t, n) {
            if ("select" === n.tag) {
                Ti(e, t, n.context);
                var r = e._vOptions,
                    i = e._vOptions = [].map.call(e.options, Ni);
                if (i.some(function(e, t) {
                        return !C(e, r[t])
                    }))(e.multiple ? t.value.some(function(e) {
                    return ji(e, i)
                }) : t.value !== t.oldValue && ji(t.value, i)) && Mi(e, "change")
            }
        }
    };

    function Ti(e, t, n) {
        Ei(e, t, n), (K || q) && setTimeout(function() {
            Ei(e, t, n)
        }, 0)
    }

    function Ei(e, t, n) {
        var r = t.value,
            i = e.multiple;
        if (!i || Array.isArray(r)) {
            for (var o, a, s = 0, c = e.options.length; s < c; s++)
                if (a = e.options[s], i) o = -1 < x(r, Ni(a)), a.selected !== o && (a.selected = o);
                else if (C(Ni(a), r)) return void(e.selectedIndex !== s && (e.selectedIndex = s));
            i || (e.selectedIndex = -1)
        }
    }

    function ji(t, e) {
        return e.every(function(e) {
            return !C(e, t)
        })
    }

    function Ni(e) {
        return "_value" in e ? e._value : e.value
    }

    function Li(e) {
        e.target.composing = !0
    }

    function Ii(e) {
        e.target.composing && (e.target.composing = !1, Mi(e.target, "input"))
    }

    function Mi(e, t) {
        var n = document.createEvent("HTMLEvents");
        n.initEvent(t, !0, !0), e.dispatchEvent(n)
    }

    function Di(e) {
        return !e.componentInstance || e.data && e.data.transition ? e : Di(e.componentInstance._vnode)
    }
    var Pi = {
            model: Si,
            show: {
                bind: function(e, t, n) {
                    var r = t.value,
                        i = (n = Di(n)).data && n.data.transition,
                        o = e.__vOriginalDisplay = "none" === e.style.display ? "" : e.style.display;
                    r && i ? (n.data.show = !0, wi(n, function() {
                        e.style.display = o
                    })) : e.style.display = r ? o : "none"
                },
                update: function(e, t, n) {
                    var r = t.value;
                    !r != !t.oldValue && ((n = Di(n)).data && n.data.transition ? (n.data.show = !0, r ? wi(n, function() {
                        e.style.display = e.__vOriginalDisplay
                    }) : Ci(n, function() {
                        e.style.display = "none"
                    })) : e.style.display = r ? e.__vOriginalDisplay : "none")
                },
                unbind: function(e, t, n, r, i) {
                    i || (e.style.display = e.__vOriginalDisplay)
                }
            }
        },
        Fi = {
            name: String,
            appear: Boolean,
            css: Boolean,
            mode: String,
            type: String,
            enterClass: String,
            leaveClass: String,
            enterToClass: String,
            leaveToClass: String,
            enterActiveClass: String,
            leaveActiveClass: String,
            appearClass: String,
            appearActiveClass: String,
            appearToClass: String,
            duration: [Number, String, Object]
        };

    function Ri(e) {
        var t = e && e.componentOptions;
        return t && t.Ctor.options.abstract ? Ri(lt(t.children)) : e
    }

    function Hi(e) {
        var t = {},
            n = e.$options;
        for (var r in n.propsData) t[r] = e[r];
        var i = n._parentListeners;
        for (var o in i) t[g(o)] = i[o];
        return t
    }

    function Bi(e, t) {
        if (/\d-keep-alive$/.test(t.tag)) return e("keep-alive", {
            props: t.componentOptions.propsData
        })
    }
    var Ui = {
            name: "transition",
            props: Fi,
            abstract: !0,
            render: function(e) {
                var t = this,
                    n = this.$slots.default;
                if (n && (n = n.filter(function(e) {
                        return e.tag || ct(e)
                    })).length) {
                    var r = this.mode,
                        i = n[0];
                    if (function(e) {
                            for (; e = e.parent;)
                                if (e.data.transition) return !0
                        }(this.$vnode)) return i;
                    var o = Ri(i);
                    if (!o) return i;
                    if (this._leaving) return Bi(e, i);
                    var a = "__transition-" + this._uid + "-";
                    o.key = null == o.key ? o.isComment ? a + "comment" : a + o.tag : T(o.key) ? 0 === String(o.key).indexOf(a) ? o.key : a + o.key : o.key;
                    var s, c, l = (o.data || (o.data = {})).transition = Hi(this),
                        u = this._vnode,
                        f = Ri(u);
                    if (o.data.directives && o.data.directives.some(function(e) {
                            return "show" === e.name
                        }) && (o.data.show = !0), f && f.data && (s = o, (c = f).key !== s.key || c.tag !== s.tag) && !ct(f) && (!f.componentInstance || !f.componentInstance._vnode.isComment)) {
                        var p = f.data.transition = m({}, l);
                        if ("out-in" === r) return this._leaving = !0, rt(p, "afterLeave", function() {
                            t._leaving = !1, t.$forceUpdate()
                        }), Bi(e, i);
                        if ("in-out" === r) {
                            if (ct(o)) return u;
                            var d, v = function() {
                                d()
                            };
                            rt(l, "afterEnter", v), rt(l, "enterCancelled", v), rt(p, "delayLeave", function(e) {
                                d = e
                            })
                        }
                    }
                    return i
                }
            }
        },
        Vi = m({
            tag: String,
            moveClass: String
        }, Fi);

    function zi(e) {
        e.elm._moveCb && e.elm._moveCb(), e.elm._enterCb && e.elm._enterCb()
    }

    function Ki(e) {
        e.data.newPos = e.elm.getBoundingClientRect()
    }

    function Ji(e) {
        var t = e.data.pos,
            n = e.data.newPos,
            r = t.left - n.left,
            i = t.top - n.top;
        if (r || i) {
            e.data.moved = !0;
            var o = e.elm.style;
            o.transform = o.WebkitTransform = "translate(" + r + "px," + i + "px)", o.transitionDuration = "0s"
        }
    }
    delete Vi.mode;
    var qi = {
        Transition: Ui,
        TransitionGroup: {
            props: Vi,
            render: function(e) {
                for (var t = this.tag || this.$vnode.data.tag || "span", n = Object.create(null), r = this.prevChildren = this.children, i = this.$slots.default || [], o = this.children = [], a = Hi(this), s = 0; s < i.length; s++) {
                    var c = i[s];
                    c.tag && null != c.key && 0 !== String(c.key).indexOf("__vlist") && (o.push(c), ((n[c.key] = c).data || (c.data = {})).transition = a)
                }
                if (r) {
                    for (var l = [], u = [], f = 0; f < r.length; f++) {
                        var p = r[f];
                        p.data.transition = a, p.data.pos = p.elm.getBoundingClientRect(), n[p.key] ? l.push(p) : u.push(p)
                    }
                    this.kept = e(t, null, l), this.removed = u
                }
                return e(t, null, o)
            },
            beforeUpdate: function() {
                this.__patch__(this._vnode, this.kept, !1, !0), this._vnode = this.kept
            },
            updated: function() {
                var e = this.prevChildren,
                    r = this.moveClass || (this.name || "v") + "-move";
                e.length && this.hasMove(e[0].elm, r) && (e.forEach(zi), e.forEach(Ki), e.forEach(Ji), this._reflow = document.body.offsetHeight, e.forEach(function(e) {
                    if (e.data.moved) {
                        var n = e.elm,
                            t = n.style;
                        hi(n, r), t.transform = t.WebkitTransform = t.transitionDuration = "", n.addEventListener(ui, n._moveCb = function e(t) {
                            t && !/transform$/.test(t.propertyName) || (n.removeEventListener(ui, e), n._moveCb = null, mi(n, r))
                        })
                    }
                }))
            },
            methods: {
                hasMove: function(e, t) {
                    if (!ai) return !1;
                    if (this._hasMove) return this._hasMove;
                    var n = e.cloneNode();
                    e._transitionClasses && e._transitionClasses.forEach(function(e) {
                        ri(n, e)
                    }), ni(n, t), n.style.display = "none", this.$el.appendChild(n);
                    var r = _i(n);
                    return this.$el.removeChild(n), this._hasMove = r.hasTransform
                }
            }
        }
    };
    hn.config.mustUseProp = Sn, hn.config.isReservedTag = Un, hn.config.isReservedAttr = An, hn.config.getTagNamespace = Vn, hn.config.isUnknownElement = function(e) {
        if (!B) return !0;
        if (Un(e)) return !1;
        if (e = e.toLowerCase(), null != zn[e]) return zn[e];
        var t = document.createElement(e);
        return -1 < e.indexOf("-") ? zn[e] = t.constructor === window.HTMLUnknownElement || t.constructor === window.HTMLElement : zn[e] = /HTMLUnknownElement/.test(t.toString())
    }, m(hn.options.directives, Pi), m(hn.options.components, qi), hn.prototype.__patch__ = B ? Oi : $, hn.prototype.$mount = function(e, t) {
        return e = e && B ? Jn(e) : void 0, r = e, i = t, (n = this).$el = r, n.$options.render || (n.$options.render = fe), _t(n, "beforeMount"), new St(n, function() {
            n._update(n._render(), i)
        }, $, null, !0), i = !1, null == n.$vnode && (n._isMounted = !0, _t(n, "mounted")), n;
        var n, r, i
    }, B && setTimeout(function() {
        j.devtools && Q && Q.emit("init", hn)
    }, 0);
    var Wi = /\{\{((?:.|\n)+?)\}\}/g,
        Gi = /[-.*+?^${}()|[\]\/\\]/g,
        Zi = e(function(e) {
            var t = e[0].replace(Gi, "\\$&"),
                n = e[1].replace(Gi, "\\$&");
            return new RegExp(t + "((?:.|\\n)+?)" + n, "g")
        });
    var Xi = {
        staticKeys: ["staticClass"],
        transformNode: function(e, t) {
            t.warn;
            var n = Sr(e, "class");
            n && (e.staticClass = JSON.stringify(n));
            var r = Or(e, "class", !1);
            r && (e.classBinding = r)
        },
        genData: function(e) {
            var t = "";
            return e.staticClass && (t += "staticClass:" + e.staticClass + ","), e.classBinding && (t += "class:" + e.classBinding + ","), t
        }
    };
    var Yi, Qi = {
            staticKeys: ["staticStyle"],
            transformNode: function(e, t) {
                t.warn;
                var n = Sr(e, "style");
                n && (e.staticStyle = JSON.stringify(Kr(n)));
                var r = Or(e, "style", !1);
                r && (e.styleBinding = r)
            },
            genData: function(e) {
                var t = "";
                return e.staticStyle && (t += "staticStyle:" + e.staticStyle + ","), e.styleBinding && (t += "style:(" + e.styleBinding + "),"), t
            }
        },
        eo = function(e) {
            return (Yi = Yi || document.createElement("div")).innerHTML = e, Yi.textContent
        },
        to = s("area,base,br,col,embed,frame,hr,img,input,isindex,keygen,link,meta,param,source,track,wbr"),
        no = s("colgroup,dd,dt,li,options,p,td,tfoot,th,thead,tr,source"),
        ro = s("address,article,aside,base,blockquote,body,caption,col,colgroup,dd,details,dialog,div,dl,dt,fieldset,figcaption,figure,footer,form,h1,h2,h3,h4,h5,h6,head,header,hgroup,hr,html,legend,li,menuitem,meta,optgroup,option,param,rp,rt,source,style,summary,tbody,td,tfoot,th,thead,title,tr,track"),
        io = /^\s*([^\s"'<>\/=]+)(?:\s*(=)\s*(?:"([^"]*)"+|'([^']*)'+|([^\s"'=<>`]+)))?/,
        oo = "[a-zA-Z_][\\w\\-\\.]*",
        ao = "((?:" + oo + "\\:)?" + oo + ")",
        so = new RegExp("^<" + ao),
        co = /^\s*(\/?)>/,
        lo = new RegExp("^<\\/" + ao + "[^>]*>"),
        uo = /^<!DOCTYPE [^>]+>/i,
        fo = /^<!\--/,
        po = /^<!\[/,
        vo = !1;
    "x".replace(/x(.)?/g, function(e, t) {
        vo = "" === t
    });
    var ho = s("script,style,textarea", !0),
        mo = {},
        yo = {
            "&lt;": "<",
            "&gt;": ">",
            "&quot;": '"',
            "&amp;": "&",
            "&#10;": "\n",
            "&#9;": "\t"
        },
        go = /&(?:lt|gt|quot|amp);/g,
        _o = /&(?:lt|gt|quot|amp|#10|#9);/g,
        bo = s("pre,textarea", !0),
        $o = function(e, t) {
            return e && bo(e) && "\n" === t[0]
        };
    var wo, Co, xo, ko, Ao, Oo, So, To, Eo = /^@|^v-on:/,
        jo = /^v-|^@|^:/,
        No = /([^]*?)\s+(?:in|of)\s+([^]*)/,
        Lo = /,([^,\}\]]*)(?:,([^,\}\]]*))?$/,
        Io = /^\(|\)$/g,
        Mo = /:(.*)$/,
        Do = /^:|^v-bind:/,
        Po = /\.[^.]+/g,
        Fo = e(eo);

    function Ro(e, t, n) {
        return {
            type: 1,
            tag: e,
            attrsList: t,
            attrsMap: function(e) {
                for (var t = {}, n = 0, r = e.length; n < r; n++) t[e[n].name] = e[n].value;
                return t
            }(t),
            parent: n,
            children: []
        }
    }

    function Ho(e, p) {
        wo = p.warn || $r, Oo = p.isPreTag || O, So = p.mustUseProp || O, To = p.getTagNamespace || O, xo = wr(p.modules, "transformNode"), ko = wr(p.modules, "preTransformNode"), Ao = wr(p.modules, "postTransformNode"), Co = p.delimiters;
        var d, v, h = [],
            i = !1 !== p.preserveWhitespace,
            m = !1,
            y = !1;

        function g(e) {
            e.pre && (m = !1), Oo(e.tag) && (y = !1);
            for (var t = 0; t < Ao.length; t++) Ao[t](e, p)
        }
        return function(i, d) {
            for (var e, v, h = [], m = d.expectHTML, y = d.isUnaryTag || O, g = d.canBeLeftOpenTag || O, a = 0; i;) {
                if (e = i, v && ho(v)) {
                    var r = 0,
                        o = v.toLowerCase(),
                        t = mo[o] || (mo[o] = new RegExp("([\\s\\S]*?)(</" + o + "[^>]*>)", "i")),
                        n = i.replace(t, function(e, t, n) {
                            return r = n.length, ho(o) || "noscript" === o || (t = t.replace(/<!\--([\s\S]*?)-->/g, "$1").replace(/<!\[CDATA\[([\s\S]*?)]]>/g, "$1")), $o(o, t) && (t = t.slice(1)), d.chars && d.chars(t), ""
                        });
                    a += i.length - n.length, i = n, A(o, a - r, a)
                } else {
                    var s = i.indexOf("<");
                    if (0 === s) {
                        if (fo.test(i)) {
                            var c = i.indexOf("--\x3e");
                            if (0 <= c) {
                                d.shouldKeepComment && d.comment(i.substring(4, c)), C(c + 3);
                                continue
                            }
                        }
                        if (po.test(i)) {
                            var l = i.indexOf("]>");
                            if (0 <= l) {
                                C(l + 2);
                                continue
                            }
                        }
                        var u = i.match(uo);
                        if (u) {
                            C(u[0].length);
                            continue
                        }
                        var f = i.match(lo);
                        if (f) {
                            var p = a;
                            C(f[0].length), A(f[1], p, a);
                            continue
                        }
                        var _ = x();
                        if (_) {
                            k(_), $o(v, i) && C(1);
                            continue
                        }
                    }
                    var b = void 0,
                        $ = void 0,
                        w = void 0;
                    if (0 <= s) {
                        for ($ = i.slice(s); !(lo.test($) || so.test($) || fo.test($) || po.test($) || (w = $.indexOf("<", 1)) < 0);) s += w, $ = i.slice(s);
                        b = i.substring(0, s), C(s)
                    }
                    s < 0 && (b = i, i = ""), d.chars && b && d.chars(b)
                }
                if (i === e) {
                    d.chars && d.chars(i);
                    break
                }
            }

            function C(e) {
                a += e, i = i.substring(e)
            }

            function x() {
                var e = i.match(so);
                if (e) {
                    var t, n, r = {
                        tagName: e[1],
                        attrs: [],
                        start: a
                    };
                    for (C(e[0].length); !(t = i.match(co)) && (n = i.match(io));) C(n[0].length), r.attrs.push(n);
                    if (t) return r.unarySlash = t[1], C(t[0].length), r.end = a, r
                }
            }

            function k(e) {
                var t = e.tagName,
                    n = e.unarySlash;
                m && ("p" === v && ro(t) && A(v), g(t) && v === t && A(t));
                for (var r, i, o, a = y(t) || !!n, s = e.attrs.length, c = new Array(s), l = 0; l < s; l++) {
                    var u = e.attrs[l];
                    vo && -1 === u[0].indexOf('""') && ("" === u[3] && delete u[3], "" === u[4] && delete u[4], "" === u[5] && delete u[5]);
                    var f = u[3] || u[4] || u[5] || "",
                        p = "a" === t && "href" === u[1] ? d.shouldDecodeNewlinesForHref : d.shouldDecodeNewlines;
                    c[l] = {
                        name: u[1],
                        value: (r = f, i = p, o = i ? _o : go, r.replace(o, function(e) {
                            return yo[e]
                        }))
                    }
                }
                a || (h.push({
                    tag: t,
                    lowerCasedTag: t.toLowerCase(),
                    attrs: c
                }), v = t), d.start && d.start(t, c, a, e.start, e.end)
            }

            function A(e, t, n) {
                var r, i;
                if (null == t && (t = a), null == n && (n = a), e && (i = e.toLowerCase()), e)
                    for (r = h.length - 1; 0 <= r && h[r].lowerCasedTag !== i; r--);
                else r = 0;
                if (0 <= r) {
                    for (var o = h.length - 1; r <= o; o--) d.end && d.end(h[o].tag, t, n);
                    h.length = r, v = r && h[r - 1].tag
                } else "br" === i ? d.start && d.start(e, [], !0, t, n) : "p" === i && (d.start && d.start(e, [], !1, t, n), d.end && d.end(e, t, n))
            }
            A()
        }(e, {
            warn: wo,
            expectHTML: p.expectHTML,
            isUnaryTag: p.isUnaryTag,
            canBeLeftOpenTag: p.canBeLeftOpenTag,
            shouldDecodeNewlines: p.shouldDecodeNewlines,
            shouldDecodeNewlinesForHref: p.shouldDecodeNewlinesForHref,
            shouldKeepComment: p.comments,
            start: function(e, t, n) {
                var r = v && v.ns || To(e);
                K && "svg" === r && (t = function(e) {
                    for (var t = [], n = 0; n < e.length; n++) {
                        var r = e[n];
                        Ko.test(r.name) || (r.name = r.name.replace(Jo, ""), t.push(r))
                    }
                    return t
                }(t));
                var i, o, a, s, c, l = Ro(e, t, v);
                r && (l.ns = r), "style" !== (i = l).tag && ("script" !== i.tag || i.attrsMap.type && "text/javascript" !== i.attrsMap.type) || Y() || (l.forbidden = !0);
                for (var u = 0; u < ko.length; u++) l = ko[u](l, p) || l;
                if (m || (null != Sr(o = l, "v-pre") && (o.pre = !0), l.pre && (m = !0)), Oo(l.tag) && (y = !0), m ? function(e) {
                        var t = e.attrsList.length;
                        if (t)
                            for (var n = e.attrs = new Array(t), r = 0; r < t; r++) n[r] = {
                                name: e.attrsList[r].name,
                                value: JSON.stringify(e.attrsList[r].value)
                            };
                        else e.pre || (e.plain = !0)
                    }(l) : l.processed || (Uo(l), function(e) {
                        var t = Sr(e, "v-if");
                        if (t) e.if = t, Vo(e, {
                            exp: t,
                            block: e
                        });
                        else {
                            null != Sr(e, "v-else") && (e.else = !0);
                            var n = Sr(e, "v-else-if");
                            n && (e.elseif = n)
                        }
                    }(l), null != Sr(a = l, "v-once") && (a.once = !0), Bo(l, p)), d ? h.length || d.if && (l.elseif || l.else) && Vo(d, {
                        exp: l.elseif,
                        block: l
                    }) : d = l, v && !l.forbidden)
                    if (l.elseif || l.else) s = l, (c = function(e) {
                        var t = e.length;
                        for (; t--;) {
                            if (1 === e[t].type) return e[t];
                            e.pop()
                        }
                    }(v.children)) && c.if && Vo(c, {
                        exp: s.elseif,
                        block: s
                    });
                    else if (l.slotScope) {
                    v.plain = !1;
                    var f = l.slotTarget || '"default"';
                    (v.scopedSlots || (v.scopedSlots = {}))[f] = l
                } else v.children.push(l), l.parent = v;
                n ? g(l) : (v = l, h.push(l))
            },
            end: function() {
                var e = h[h.length - 1],
                    t = e.children[e.children.length - 1];
                t && 3 === t.type && " " === t.text && !y && e.children.pop(), h.length -= 1, v = h[h.length - 1], g(e)
            },
            chars: function(e) {
                if (v && (!K || "textarea" !== v.tag || v.attrsMap.placeholder !== e)) {
                    var t, n, r = v.children;
                    if (e = y || e.trim() ? "script" === (t = v).tag || "style" === t.tag ? e : Fo(e) : i && r.length ? " " : "") !m && " " !== e && (n = function(e, t) {
                        var n = t ? Zi(t) : Wi;
                        if (n.test(e)) {
                            for (var r, i, o, a = [], s = [], c = n.lastIndex = 0; r = n.exec(e);) {
                                c < (i = r.index) && (s.push(o = e.slice(c, i)), a.push(JSON.stringify(o)));
                                var l = _r(r[1].trim());
                                a.push("_s(" + l + ")"), s.push({
                                    "@binding": l
                                }), c = i + r[0].length
                            }
                            return c < e.length && (s.push(o = e.slice(c)), a.push(JSON.stringify(o))), {
                                expression: a.join("+"),
                                tokens: s
                            }
                        }
                    }(e, Co)) ? r.push({
                        type: 2,
                        expression: n.expression,
                        tokens: n.tokens,
                        text: e
                    }) : " " === e && r.length && " " === r[r.length - 1].text || r.push({
                        type: 3,
                        text: e
                    })
                }
            },
            comment: function(e) {
                v.children.push({
                    type: 3,
                    text: e,
                    isComment: !0
                })
            }
        }), d
    }

    function Bo(e, t) {
        var n, r, i, o;
        (r = Or(n = e, "key")) && (n.key = r), e.plain = !e.key && !e.attrsList.length, (o = Or(i = e, "ref")) && (i.ref = o, i.refInFor = function(e) {
                for (var t = e; t;) {
                    if (void 0 !== t.for) return !0;
                    t = t.parent
                }
                return !1
            }(i)),
            function(e) {
                if ("slot" === e.tag) e.slotName = Or(e, "name");
                else {
                    var t;
                    "template" === e.tag ? (t = Sr(e, "scope"), e.slotScope = t || Sr(e, "slot-scope")) : (t = Sr(e, "slot-scope")) && (e.slotScope = t);
                    var n = Or(e, "slot");
                    n && (e.slotTarget = '""' === n ? '"default"' : n, "template" === e.tag || e.slotScope || xr(e, "slot", n))
                }
            }(e),
            function(e) {
                var t;
                (t = Or(e, "is")) && (e.component = t);
                null != Sr(e, "inline-template") && (e.inlineTemplate = !0)
            }(e);
        for (var a = 0; a < xo.length; a++) e = xo[a](e, t) || e;
        ! function(e) {
            var t, n, r, i, o, a, s, c = e.attrsList;
            for (t = 0, n = c.length; t < n; t++)
                if (r = i = c[t].name, o = c[t].value, jo.test(r))
                    if (e.hasBindings = !0, (a = zo(r)) && (r = r.replace(Po, "")), Do.test(r)) r = r.replace(Do, ""), o = _r(o), s = !1, a && (a.prop && (s = !0, "innerHtml" === (r = g(r)) && (r = "innerHTML")), a.camel && (r = g(r)), a.sync && Ar(e, "update:" + g(r), Er(o, "$event"))), s || !e.component && So(e.tag, e.attrsMap.type, r) ? Cr(e, r, o) : xr(e, r, o);
                    else if (Eo.test(r)) r = r.replace(Eo, ""), Ar(e, r, o, a, !1);
            else {
                var l = (r = r.replace(jo, "")).match(Mo),
                    u = l && l[1];
                u && (r = r.slice(0, -(u.length + 1))), p = r, d = i, v = o, h = u, m = a, ((f = e).directives || (f.directives = [])).push({
                    name: p,
                    rawName: d,
                    value: v,
                    arg: h,
                    modifiers: m
                }), f.plain = !1
            } else xr(e, r, JSON.stringify(o)), !e.component && "muted" === r && So(e.tag, e.attrsMap.type, r) && Cr(e, r, "true");
            var f, p, d, v, h, m
        }(e)
    }

    function Uo(e) {
        var t;
        if (t = Sr(e, "v-for")) {
            var n = function(e) {
                var t = e.match(No);
                if (!t) return;
                var n = {};
                n.for = t[2].trim();
                var r = t[1].trim().replace(Io, ""),
                    i = r.match(Lo);
                i ? (n.alias = r.replace(Lo, ""), n.iterator1 = i[1].trim(), i[2] && (n.iterator2 = i[2].trim())) : n.alias = r;
                return n
            }(t);
            n && m(e, n)
        }
    }

    function Vo(e, t) {
        e.ifConditions || (e.ifConditions = []), e.ifConditions.push(t)
    }

    function zo(e) {
        var t = e.match(Po);
        if (t) {
            var n = {};
            return t.forEach(function(e) {
                n[e.slice(1)] = !0
            }), n
        }
    }
    var Ko = /^xmlns:NS\d+/,
        Jo = /^NS\d+:/;

    function qo(e) {
        return Ro(e.tag, e.attrsList.slice(), e.parent)
    }
    var Wo = [Xi, Qi, {
        preTransformNode: function(e, t) {
            if ("input" === e.tag) {
                var n, r = e.attrsMap;
                if (!r["v-model"]) return;
                if ((r[":type"] || r["v-bind:type"]) && (n = Or(e, "type")), r.type || n || !r["v-bind"] || (n = "(" + r["v-bind"] + ").type"), n) {
                    var i = Sr(e, "v-if", !0),
                        o = i ? "&&(" + i + ")" : "",
                        a = null != Sr(e, "v-else", !0),
                        s = Sr(e, "v-else-if", !0),
                        c = qo(e);
                    Uo(c), kr(c, "type", "checkbox"), Bo(c, t), c.processed = !0, c.if = "(" + n + ")==='checkbox'" + o, Vo(c, {
                        exp: c.if,
                        block: c
                    });
                    var l = qo(e);
                    Sr(l, "v-for", !0), kr(l, "type", "radio"), Bo(l, t), Vo(c, {
                        exp: "(" + n + ")==='radio'" + o,
                        block: l
                    });
                    var u = qo(e);
                    return Sr(u, "v-for", !0), kr(u, ":type", n), Bo(u, t), Vo(c, {
                        exp: i,
                        block: u
                    }), a ? c.else = !0 : s && (c.elseif = s), c
                }
            }
        }
    }];
    var Go, Zo, Xo, Yo = {
            expectHTML: !0,
            modules: Wo,
            directives: {
                model: function(e, t, n) {
                    var r, i, o, a, s, c, l, u, f, p, d, v, h, m, y, g, _ = t.value,
                        b = t.modifiers,
                        $ = e.tag,
                        w = e.attrsMap.type;
                    if (e.component) return Tr(e, _, b), !1;
                    if ("select" === $) h = e, m = _, g = (g = 'var $$selectedVal = Array.prototype.filter.call($event.target.options,function(o){return o.selected}).map(function(o){var val = "_value" in o ? o._value : o.value;return ' + ((y = b) && y.number ? "_n(val)" : "val") + "});") + " " + Er(m, "$event.target.multiple ? $$selectedVal : $$selectedVal[0]"), Ar(h, "change", g, null, !0);
                    else if ("input" === $ && "checkbox" === w) c = e, l = _, f = (u = b) && u.number, p = Or(c, "value") || "null", d = Or(c, "true-value") || "true", v = Or(c, "false-value") || "false", Cr(c, "checked", "Array.isArray(" + l + ")?_i(" + l + "," + p + ")>-1" + ("true" === d ? ":(" + l + ")" : ":_q(" + l + "," + d + ")")), Ar(c, "change", "var $$a=" + l + ",$$el=$event.target,$$c=$$el.checked?(" + d + "):(" + v + ");if(Array.isArray($$a)){var $$v=" + (f ? "_n(" + p + ")" : p) + ",$$i=_i($$a,$$v);if($$el.checked){$$i<0&&(" + Er(l, "$$a.concat([$$v])") + ")}else{$$i>-1&&(" + Er(l, "$$a.slice(0,$$i).concat($$a.slice($$i+1))") + ")}}else{" + Er(l, "$$c") + "}", null, !0);
                    else if ("input" === $ && "radio" === w) r = e, i = _, a = (o = b) && o.number, s = Or(r, "value") || "null", Cr(r, "checked", "_q(" + i + "," + (s = a ? "_n(" + s + ")" : s) + ")"), Ar(r, "change", Er(i, s), null, !0);
                    else if ("input" === $ || "textarea" === $) ! function(e, t, n) {
                        var r = e.attrsMap.type,
                            i = n || {},
                            o = i.lazy,
                            a = i.number,
                            s = i.trim,
                            c = !o && "range" !== r,
                            l = o ? "change" : "range" === r ? Pr : "input",
                            u = "$event.target.value";
                        s && (u = "$event.target.value.trim()"), a && (u = "_n(" + u + ")");
                        var f = Er(t, u);
                        c && (f = "if($event.target.composing)return;" + f), Cr(e, "value", "(" + t + ")"), Ar(e, l, f, null, !0), (s || a) && Ar(e, "blur", "$forceUpdate()")
                    }(e, _, b);
                    else if (!j.isReservedTag($)) return Tr(e, _, b), !1;
                    return !0
                },
                text: function(e, t) {
                    t.value && Cr(e, "textContent", "_s(" + t.value + ")")
                },
                html: function(e, t) {
                    t.value && Cr(e, "innerHTML", "_s(" + t.value + ")")
                }
            },
            isPreTag: function(e) {
                return "pre" === e
            },
            isUnaryTag: to,
            mustUseProp: Sn,
            canBeLeftOpenTag: no,
            isReservedTag: Un,
            getTagNamespace: Vn,
            staticKeys: (Go = Wo, Go.reduce(function(e, t) {
                return e.concat(t.staticKeys || [])
            }, []).join(","))
        },
        Qo = e(function(e) {
            return s("type,tag,attrsList,attrsMap,plain,parent,children,attrs" + (e ? "," + e : ""))
        });

    function ea(e, t) {
        e && (Zo = Qo(t.staticKeys || ""), Xo = t.isReservedTag || O, function e(t) {
            t.static = function(e) {
                if (2 === e.type) return !1;
                if (3 === e.type) return !0;
                return !(!e.pre && (e.hasBindings || e.if || e.for || c(e.tag) || !Xo(e.tag) || function(e) {
                    for (; e.parent;) {
                        if ("template" !== (e = e.parent).tag) return !1;
                        if (e.for) return !0
                    }
                    return !1
                }(e) || !Object.keys(e).every(Zo)))
            }(t);
            if (1 === t.type) {
                if (!Xo(t.tag) && "slot" !== t.tag && null == t.attrsMap["inline-template"]) return;
                for (var n = 0, r = t.children.length; n < r; n++) {
                    var i = t.children[n];
                    e(i), i.static || (t.static = !1)
                }
                if (t.ifConditions)
                    for (var o = 1, a = t.ifConditions.length; o < a; o++) {
                        var s = t.ifConditions[o].block;
                        e(s), s.static || (t.static = !1)
                    }
            }
        }(e), function e(t, n) {
            if (1 === t.type) {
                if ((t.static || t.once) && (t.staticInFor = n), t.static && t.children.length && (1 !== t.children.length || 3 !== t.children[0].type)) return void(t.staticRoot = !0);
                if (t.staticRoot = !1, t.children)
                    for (var r = 0, i = t.children.length; r < i; r++) e(t.children[r], n || !!t.for);
                if (t.ifConditions)
                    for (var o = 1, a = t.ifConditions.length; o < a; o++) e(t.ifConditions[o].block, n)
            }
        }(e, !1))
    }
    var ta = /^([\w$_]+|\([^)]*?\))\s*=>|^function\s*\(/,
        na = /^[A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*|\['[^']*?']|\["[^"]*?"]|\[\d+]|\[[A-Za-z_$][\w$]*])*$/,
        ra = {
            esc: 27,
            tab: 9,
            enter: 13,
            space: 32,
            up: 38,
            left: 37,
            right: 39,
            down: 40,
            delete: [8, 46]
        },
        ia = {
            esc: "Escape",
            tab: "Tab",
            enter: "Enter",
            space: " ",
            up: ["Up", "ArrowUp"],
            left: ["Left", "ArrowLeft"],
            right: ["Right", "ArrowRight"],
            down: ["Down", "ArrowDown"],
            delete: ["Backspace", "Delete"]
        },
        oa = function(e) {
            return "if(" + e + ")return null;"
        },
        aa = {
            stop: "$event.stopPropagation();",
            prevent: "$event.preventDefault();",
            self: oa("$event.target !== $event.currentTarget"),
            ctrl: oa("!$event.ctrlKey"),
            shift: oa("!$event.shiftKey"),
            alt: oa("!$event.altKey"),
            meta: oa("!$event.metaKey"),
            left: oa("'button' in $event && $event.button !== 0"),
            middle: oa("'button' in $event && $event.button !== 1"),
            right: oa("'button' in $event && $event.button !== 2")
        };

    function sa(e, t, n) {
        var r = t ? "nativeOn:{" : "on:{";
        for (var i in e) r += '"' + i + '":' + ca(i, e[i]) + ",";
        return r.slice(0, -1) + "}"
    }

    function ca(t, e) {
        if (!e) return "function(){}";
        if (Array.isArray(e)) return "[" + e.map(function(e) {
            return ca(t, e)
        }).join(",") + "]";
        var n = na.test(e.value),
            r = ta.test(e.value);
        if (e.modifiers) {
            var i = "",
                o = "",
                a = [];
            for (var s in e.modifiers)
                if (aa[s]) o += aa[s], ra[s] && a.push(s);
                else if ("exact" === s) {
                var c = e.modifiers;
                o += oa(["ctrl", "shift", "alt", "meta"].filter(function(e) {
                    return !c[e]
                }).map(function(e) {
                    return "$event." + e + "Key"
                }).join("||"))
            } else a.push(s);
            return a.length && (i += "if(!('button' in $event)&&" + a.map(la).join("&&") + ")return null;"), o && (i += o), "function($event){" + i + (n ? "return " + e.value + "($event)" : r ? "return (" + e.value + ")($event)" : e.value) + "}"
        }
        return n || r ? e.value : "function($event){" + e.value + "}"
    }

    function la(e) {
        var t = parseInt(e, 10);
        if (t) return "$event.keyCode!==" + t;
        var n = ra[e],
            r = ia[e];
        return "_k($event.keyCode," + JSON.stringify(e) + "," + JSON.stringify(n) + ",$event.key," + JSON.stringify(r) + ")"
    }
    var ua = {
            on: function(e, t) {
                e.wrapListeners = function(e) {
                    return "_g(" + e + "," + t.value + ")"
                }
            },
            bind: function(t, n) {
                t.wrapData = function(e) {
                    return "_b(" + e + ",'" + t.tag + "'," + n.value + "," + (n.modifiers && n.modifiers.prop ? "true" : "false") + (n.modifiers && n.modifiers.sync ? ",true" : "") + ")"
                }
            },
            cloak: $
        },
        fa = function(e) {
            this.options = e, this.warn = e.warn || $r, this.transforms = wr(e.modules, "transformCode"), this.dataGenFns = wr(e.modules, "genData"), this.directives = m(m({}, ua), e.directives);
            var t = e.isReservedTag || O;
            this.maybeComponent = function(e) {
                return !t(e.tag)
            }, this.onceId = 0, this.staticRenderFns = []
        };

    function pa(e, t) {
        var n = new fa(t);
        return {
            render: "with(this){return " + (e ? da(e, n) : '_c("div")') + "}",
            staticRenderFns: n.staticRenderFns
        }
    }

    function da(e, t) {
        if (e.staticRoot && !e.staticProcessed) return va(e, t);
        if (e.once && !e.onceProcessed) return ha(e, t);
        if (e.for && !e.forProcessed) return f = t, v = (u = e).for, h = u.alias, m = u.iterator1 ? "," + u.iterator1 : "", y = u.iterator2 ? "," + u.iterator2 : "", u.forProcessed = !0, (d || "_l") + "((" + v + "),function(" + h + m + y + "){return " + (p || da)(u, f) + "})";
        if (e.if && !e.ifProcessed) return ma(e, t);
        if ("template" !== e.tag || e.slotTarget) {
            if ("slot" === e.tag) return function(e, t) {
                var n = e.slotName || '"default"',
                    r = _a(e, t),
                    i = "_t(" + n + (r ? "," + r : ""),
                    o = e.attrs && "{" + e.attrs.map(function(e) {
                        return g(e.name) + ":" + e.value
                    }).join(",") + "}",
                    a = e.attrsMap["v-bind"];
                !o && !a || r || (i += ",null");
                o && (i += "," + o);
                a && (i += (o ? "" : ",null") + "," + a);
                return i + ")"
            }(e, t);
            var n;
            if (e.component) a = e.component, c = t, l = (s = e).inlineTemplate ? null : _a(s, c, !0), n = "_c(" + a + "," + ya(s, c) + (l ? "," + l : "") + ")";
            else {
                var r = e.plain ? void 0 : ya(e, t),
                    i = e.inlineTemplate ? null : _a(e, t, !0);
                n = "_c('" + e.tag + "'" + (r ? "," + r : "") + (i ? "," + i : "") + ")"
            }
            for (var o = 0; o < t.transforms.length; o++) n = t.transforms[o](e, n);
            return n
        }
        return _a(e, t) || "void 0";
        var a, s, c, l, u, f, p, d, v, h, m, y
    }

    function va(e, t) {
        return e.staticProcessed = !0, t.staticRenderFns.push("with(this){return " + da(e, t) + "}"), "_m(" + (t.staticRenderFns.length - 1) + (e.staticInFor ? ",true" : "") + ")"
    }

    function ha(e, t) {
        if (e.onceProcessed = !0, e.if && !e.ifProcessed) return ma(e, t);
        if (e.staticInFor) {
            for (var n = "", r = e.parent; r;) {
                if (r.for) {
                    n = r.key;
                    break
                }
                r = r.parent
            }
            return n ? "_o(" + da(e, t) + "," + t.onceId++ + "," + n + ")" : da(e, t)
        }
        return va(e, t)
    }

    function ma(e, t, n, r) {
        return e.ifProcessed = !0,
            function e(t, n, r, i) {
                if (!t.length) return i || "_e()";
                var o = t.shift();
                return o.exp ? "(" + o.exp + ")?" + a(o.block) + ":" + e(t, n, r, i) : "" + a(o.block);

                function a(e) {
                    return r ? r(e, n) : e.once ? ha(e, n) : da(e, n)
                }
            }(e.ifConditions.slice(), t, n, r)
    }

    function ya(e, t) {
        var n, r, i = "{",
            o = function(e, t) {
                var n = e.directives;
                if (!n) return;
                var r, i, o, a, s = "directives:[",
                    c = !1;
                for (r = 0, i = n.length; r < i; r++) {
                    o = n[r], a = !0;
                    var l = t.directives[o.name];
                    l && (a = !!l(e, o, t.warn)), a && (c = !0, s += '{name:"' + o.name + '",rawName:"' + o.rawName + '"' + (o.value ? ",value:(" + o.value + "),expression:" + JSON.stringify(o.value) : "") + (o.arg ? ',arg:"' + o.arg + '"' : "") + (o.modifiers ? ",modifiers:" + JSON.stringify(o.modifiers) : "") + "},")
                }
                if (c) return s.slice(0, -1) + "]"
            }(e, t);
        o && (i += o + ","), e.key && (i += "key:" + e.key + ","), e.ref && (i += "ref:" + e.ref + ","), e.refInFor && (i += "refInFor:true,"), e.pre && (i += "pre:true,"), e.component && (i += 'tag:"' + e.tag + '",');
        for (var a = 0; a < t.dataGenFns.length; a++) i += t.dataGenFns[a](e);
        if (e.attrs && (i += "attrs:{" + wa(e.attrs) + "},"), e.props && (i += "domProps:{" + wa(e.props) + "},"), e.events && (i += sa(e.events, !1, t.warn) + ","), e.nativeEvents && (i += sa(e.nativeEvents, !0, t.warn) + ","), e.slotTarget && !e.slotScope && (i += "slot:" + e.slotTarget + ","), e.scopedSlots && (i += (n = e.scopedSlots, r = t, "scopedSlots:_u([" + Object.keys(n).map(function(e) {
                return ga(e, n[e], r)
            }).join(",") + "]),")), e.model && (i += "model:{value:" + e.model.value + ",callback:" + e.model.callback + ",expression:" + e.model.expression + "},"), e.inlineTemplate) {
            var s = function(e, t) {
                var n = e.children[0];
                if (1 === n.type) {
                    var r = pa(n, t.options);
                    return "inlineTemplate:{render:function(){" + r.render + "},staticRenderFns:[" + r.staticRenderFns.map(function(e) {
                        return "function(){" + e + "}"
                    }).join(",") + "]}"
                }
            }(e, t);
            s && (i += s + ",")
        }
        return i = i.replace(/,$/, "") + "}", e.wrapData && (i = e.wrapData(i)), e.wrapListeners && (i = e.wrapListeners(i)), i
    }

    function ga(e, t, n) {
        return t.for && !t.forProcessed ? (r = e, o = n, a = (i = t).for, s = i.alias, c = i.iterator1 ? "," + i.iterator1 : "", l = i.iterator2 ? "," + i.iterator2 : "", i.forProcessed = !0, "_l((" + a + "),function(" + s + c + l + "){return " + ga(r, i, o) + "})") : "{key:" + e + ",fn:" + ("function(" + String(t.slotScope) + "){return " + ("template" === t.tag ? t.if ? t.if+"?" + (_a(t, n) || "undefined") + ":undefined" : _a(t, n) || "undefined" : da(t, n)) + "}") + "}";
        var r, i, o, a, s, c, l
    }

    function _a(e, t, n, r, i) {
        var o = e.children;
        if (o.length) {
            var a = o[0];
            if (1 === o.length && a.for && "template" !== a.tag && "slot" !== a.tag) return (r || da)(a, t);
            var s = n ? function(e, t) {
                    for (var n = 0, r = 0; r < e.length; r++) {
                        var i = e[r];
                        if (1 === i.type) {
                            if (ba(i) || i.ifConditions && i.ifConditions.some(function(e) {
                                    return ba(e.block)
                                })) {
                                n = 2;
                                break
                            }(t(i) || i.ifConditions && i.ifConditions.some(function(e) {
                                return t(e.block)
                            })) && (n = 1)
                        }
                    }
                    return n
                }(o, t.maybeComponent) : 0,
                c = i || $a;
            return "[" + o.map(function(e) {
                return c(e, t)
            }).join(",") + "]" + (s ? "," + s : "")
        }
    }

    function ba(e) {
        return void 0 !== e.for || "template" === e.tag || "slot" === e.tag
    }

    function $a(e, t) {
        return 1 === e.type ? da(e, t) : 3 === e.type && e.isComment ? (r = e, "_e(" + JSON.stringify(r.text) + ")") : "_v(" + (2 === (n = e).type ? n.expression : Ca(JSON.stringify(n.text))) + ")";
        var n, r
    }

    function wa(e) {
        for (var t = "", n = 0; n < e.length; n++) {
            var r = e[n];
            t += '"' + r.name + '":' + Ca(r.value) + ","
        }
        return t.slice(0, -1)
    }

    function Ca(e) {
        return e.replace(/\u2028/g, "\\u2028").replace(/\u2029/g, "\\u2029")
    }
    new RegExp("\\b" + "do,if,for,let,new,try,var,case,else,with,await,break,catch,class,const,super,throw,while,yield,delete,export,import,return,switch,default,extends,finally,continue,debugger,function,arguments".split(",").join("\\b|\\b") + "\\b"), new RegExp("\\b" + "delete,typeof,void".split(",").join("\\s*\\([^\\)]*\\)|\\b") + "\\s*\\([^\\)]*\\)");

    function xa(t, n) {
        try {
            return new Function(t)
        } catch (e) {
            return n.push({
                err: e,
                code: t
            }), $
        }
    }
    var ka, Aa, Oa = (ka = function(e, t) {
        var n = Ho(e.trim(), t);
        !1 !== t.optimize && ea(n, t);
        var r = pa(n, t);
        return {
            ast: n,
            render: r.render,
            staticRenderFns: r.staticRenderFns
        }
    }, function(s) {
        function e(e, t) {
            var n = Object.create(s),
                r = [],
                i = [];
            if (n.warn = function(e, t) {
                    (t ? i : r).push(e)
                }, t)
                for (var o in t.modules && (n.modules = (s.modules || []).concat(t.modules)), t.directives && (n.directives = m(Object.create(s.directives || null), t.directives)), t) "modules" !== o && "directives" !== o && (n[o] = t[o]);
            var a = ka(e, n);
            return a.errors = r, a.tips = i, a
        }
        return {
            compile: e,
            compileToFunctions: (c = e, l = Object.create(null), function(e, t, n) {
                (t = m({}, t)).warn, delete t.warn;
                var r = t.delimiters ? String(t.delimiters) + e : e;
                if (l[r]) return l[r];
                var i = c(e, t),
                    o = {},
                    a = [];
                return o.render = xa(i.render, a), o.staticRenderFns = i.staticRenderFns.map(function(e) {
                    return xa(e, a)
                }), l[r] = o
            })
        };
        var c, l
    })(Yo).compileToFunctions;

    function Sa(e) {
        return (Aa = Aa || document.createElement("div")).innerHTML = e ? '<a href="\n"/>' : '<div a="\n"/>', 0 < Aa.innerHTML.indexOf("&#10;")
    }
    var Ta = !!B && Sa(!1),
        Ea = !!B && Sa(!0),
        ja = e(function(e) {
            var t = Jn(e);
            return t && t.innerHTML
        }),
        Na = hn.prototype.$mount;
    return hn.prototype.$mount = function(e, t) {
        if ((e = e && Jn(e)) === document.body || e === document.documentElement) return this;
        var n = this.$options;
        if (!n.render) {
            var r = n.template;
            if (r)
                if ("string" == typeof r) "#" === r.charAt(0) && (r = ja(r));
                else {
                    if (!r.nodeType) return this;
                    r = r.innerHTML
                }
            else e && (r = function(e) {
                {
                    if (e.outerHTML) return e.outerHTML;
                    var t = document.createElement("div");
                    return t.appendChild(e.cloneNode(!0)), t.innerHTML
                }
            }(e));
            if (r) {
                var i = Oa(r, {
                        shouldDecodeNewlines: Ta,
                        shouldDecodeNewlinesForHref: Ea,
                        delimiters: n.delimiters,
                        comments: n.comments
                    }, this),
                    o = i.render,
                    a = i.staticRenderFns;
                n.render = o, n.staticRenderFns = a
            }
        }
        return Na.call(this, e, t)
    }, hn.compile = Oa, hn
});;
window.EventBus = new Vue();
if ('moment' in window && 'userLang' in window) {
    moment.locale(window.userLang, {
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
Vue.filter('date_format', function(value, dateOnly) {
    return dateOnly ? new Date(value * 1000).toLocaleDateString() : new Date(value * 1000).toLocaleString();
});
Vue.filter('toFixed', (value, decimals = 2) => {
    return parseFloat(value).toFixed(decimals);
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
Vue.filter('currency_convert', function(value, currency, decimal) {
    return parseFloat(value / window.currencies[currency].tx_real).toFixed(decimal);
});
Vue.filter('decode_htmlentities', function(encodedString) {
    var textArea = document.createElement('textarea');
    textArea.innerHTML = encodedString;
    var find = '&lt;br /&gt;';
    var regexp = new RegExp(find, 'g');
    textArea.innerHTML = textArea.innerHTML.replace(regexp, '');
    return textArea.innerHTML;
});
Vue.filter('product_cover_url', function(productId, size) {
    return window.URLS['CDN'].replace('{ id }', Math.floor(Math.random() * 3) + 1) +
        `/images/products/${productId}/${size}/${productId}-cover.jpg`;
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
                    'href': '#' + id,
                    'openEffect': 'fade',
                    'openSpeed': 500,
                    'closeEffect': 'fade',
                    'closeSpeed': 500,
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
                return product.type.toLowerCase().replace(/ /g, '-');
            }
        }
    }
};
Vue.component('ig-loader', {
    template: '<div class="centered"><div class="lds-ellipsis"><div></div><div></div><div></div><div></div></div></div>'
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
if (typeof VueSelect != "undefined") {
    VueSelect.VueSelect.props.transition.default = "";
    Vue.component('v-select', VueSelect.VueSelect);
};
Vue.component('transition-slide', {
    data() {
        return {
            maxHeight: null
        }
    },
    methods: {
        show(el) {
            const self = this;
            this.setMaxHeight(el);
            setTimeout(function() {
                el.style.maxHeight = self.maxHeight;
            }, 10);
        },
        hide(el) {
            el.style.maxHeight = '0px';
        },
        clear(el) {
            el.style.maxHeight = '';
            this.maxHeight = null;
        },
        initAndHide(el) {
            this.setMaxHeight(el);
            el.style.maxHeight = this.maxHeight;
            const self = this;
            setTimeout(function() {
                self.hide(el);
            }, 10);
        },
        setMaxHeight(el) {
            if (this.maxHeight) {
                return this.maxHeight;
            }
            const position = el.style.position,
                maxHeight = el.style.maxHeight;
            el.style.position = 'absolute';
            el.style.visibility = 'hidden';
            el.style.maxHeight = 'initial';
            this.maxHeight = el.offsetHeight + 'px';
            el.style.maxHeight = maxHeight;
            el.style.position = position;
            el.style.visibility = 'visible';
        }
    },
    mounted() {
        if (this.$el.style && 'none' !== this.$el.style.display && null === this.maxHeight) {
            this.setMaxHeight(this.$el);
            this.$el.style.maxHeight = this.maxHeight;
        }
    },
    template: '<transition ' +
        'name="v-transition-slide" ' +
        '@before-enter="hide" ' +
        '@enter="show" ' +
        '@after-enter="clear" ' +
        '@leave="initAndHide"' +
        '>' +
        '<slot></slot>' +
        '</transition>'
});;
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
Vue.component('payment-methods', {
    name: 'paymentMethods',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.resettable],
    props: ['productPrice', 'vatAmount', 'ewalletAmount', 'isUsingEwallet', 'isUsingEwalletOnly', 'paymentMethods', 'firstPositionMethodType', 'currency', 'currencies', 'isEuroCurrency', ],
    data() {
        return {
            subtotal: null,
            currentMethodType: this.firstPositionMethodType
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
        },
        currentMethodType(newValue, oldValue) {
            if (newValue !== oldValue) {
                window.updateTotalPrice();
                if (this.canDisplayHipayCreditCardTemplate) {
                    this.$nextTick(() => {
                        this.initHipayPaymentForm();
                    });
                }
            }
        },
        isUsingEwalletOnly(newValue) {
            if (newValue) {
                this.currentMethodType = 'EWALLET';
            } else {
                this.resetData('currentMethodType');
            }
        }
    },
    computed: {
        currentMethod() {
            return this.paymentMethods.find((paymentMethod) => {
                return paymentMethod.payment_platform_method.type === this.currentMethodType;
            });
        },
        currentFees() {
            let fees = this.isUsingEwallet ? this.currentMethod.payment_platform_method.extra_fields.fee_site_ewallet : this.currentMethod.payment_platform_method.extra_fields.fee_site;
            if (!this.isUsingEwallet && !this.isEuroCurrency) {
                fees = fees * this.currencies[this.currency].tx_real;
            }
            return fees;
        },
        currentPlatformId() {
            return this.currentMethod.payment_platform_method.payment_platform_id;
        },
        currentPlatformName() {
            return this.currentMethod.payment_platform_method.payment_platform.name
        },
        canDisplayHipayCreditCardTemplate() {
            return 'Hipay-TPP' === this.currentPlatformName && 'CREDIT_CARD' === this.currentMethodType && !this.shouldHideCreditCard;
        },
        canDisplayAdyenTemplate() {
            return 'Adyen' === this.currentPlatformName;
        },
        canDisplayCaixaCreditCardTemplate() {
            return 'CREDIT_CARD' === this.currentMethodType && 'Caixa' === this.currentPlatformName && !this.shouldHideCreditCard;
        },
        canDisplayEwalletTemplate() {
            return 'EWALLET' === this.currentMethodType && 'Ewallet' === this.currentPlatformName;
        },
        canDisplayDefaultTemplate() {
            return !this.canDisplayAdyenTemplate && !this.canDisplayHipayCreditCardTemplate && !this.canDisplayEwalletTemplate && !this.canDisplayCaixaCreditCardTemplate;
        },
        canDisplayIdealSelector() {
            return 'IDEAL' === this.currentMethodType;
        },
        canDisplayFakePayment() {
            return 'FAKE' === this.currentMethodType;
        },
        isUsingEwalletAsInt() {
            return +this.isUsingEwallet;
        },
        subTotal() {
            return ((this.productPrice + this.vatAmount + this.currentFees) -
                (this.isUsingEwallet ? this.ewalletAmount : 0)).toFixed(2);
        },
        renderPrice() {
            return window.price_format.replace('%s', this.subTotal);
        },
        renderFees() {
            return window.price_format.replace('%s', parseFloat(this.currentFees).toFixed(2));
        },
        renderPaymentMethods() {
            let paymentMethods = this.paymentMethods;
            if (this.shouldHideCreditCard) {
                paymentMethods = paymentMethods.filter((paymentMethod) => {
                    return 'CREDIT_CARD' !== paymentMethod.payment_platform_method.type;
                });
                if (paymentMethods.length > 0) {
                    this.currentMethodType = paymentMethods[0].payment_platform_method.type;
                }
            }
            return paymentMethods;
        },
        shouldHideCreditCard() {
            return 'CREDIT_CARD' === this.currentMethodType && parseFloat(this.subTotal) < 1;
        }
    },
    methods: {
        initHipayPaymentForm() {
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
                    expiry: 'MM/YY',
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
                    $('#enable_1click').closest('.hipay_tpp_control').hide();
                    if (cardType === 'bcmc') {
                        $('input#hipay_tpp_cvv').prop('disabled', true);
                    } else if (cardType === 'unknown') {
                        $('input#hipay_tpp_cvv').data('ignore', true);
                    } else if (cardType === 'maestro') {
                        $('input#hipay_tpp_cvv').data('ignore', true);
                    } else {
                        $('input#hipay_tpp_cvv').data('ignore', false);
                        $('input#hipay_tpp_cvv').prop('disabled', false);
                        if (cardType == 'visa' || cardType == 'mastercard') {
                            $('#enable_1click').closest('.hipay_tpp_control').show();
                        }
                    }
                }
            });
        },
        toggleAdyenRequiredAttribute(platformId) {
            $('.adyen-checkout__card__holderName__input').attr('required', 12 == platformId);
        },
        submitPaymentForm() {
            if (window.isAdyenEnabled) {
                this.toggleAdyenRequiredAttribute(this.currentPlatformId);
            }
            Vue.nextTick(() => {
                $(this.$root.$refs.paymentForm).submit();
            });
        },
        onRenderPaymentMethod() {
            if (window.dataLayer) {
                window.dataLayer.push({
                    'event': 'eeCheckoutAddPaymentMethod',
                    'ecommerce': {
                        'payment_type': this.currentMethodType
                    }
                });
            }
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
                                $payButton.show();
                                $.initialize('#epgjs-cashier-pay-form', function() {
                                    $('#epgjs-cashier-pay-form').submit(function() {
                                        initLoader();
                                    });
                                });
                            });
                        }
                    }, 1);
                });
            }
        }
    },
    mounted() {
        if (this.canDisplayHipayCreditCardTemplate) {
            this.initHipayPaymentForm();
        }
        this.onRenderPaymentMethod();
    }
});;
var preorderAccepted = false;
var plat_fees_price = 0;
var ig_p = 0;
var ig_f = 0;
var ig_c = 0;
$(document).ready(function() {
    loadAugur();
    loadFnet();
    var element = new Image();
    Object.defineProperty(element, 'id', {
        get: function() {
            ig_c = 1;
        }
    });
    setTimeout(function() {
        console.dir(element);
    }, 1);
    setTimeout(function() {
        $('input[name=payment-platform]:checked').click();
    }, 100);
    $('#ig-main-container').on('change', '#ig-vat-country-select', updateTotalPrice);
    $('#ig-main-container').on('keypress', '.payment-promocode input', function(e) {
        if (e.which == 13) {
            $('.payment-promocode a').trigger('click');
            e.stopPropagation();
            return false;
        }
        return true;
    });
    $('#ig-main-container').on('click', '.payment-promocode a', function() {
        let url = new URL(window.location.href),
            promoCode = $('.payment-promocode input').val();
        if (!url.searchParams.has('promocode')) {
            url.searchParams.append('promocode', promoCode);
        } else if ('' === url.searchParams.get('promocode')) {
            url.searchParams.set('promocode', promoCode);
        }
        window.location = url.href;
        return false;
    });
    $('#ig-main-container').on('change', 'input[name="makegift_method"]', function() {
        let show = $(this).val() == 'email' && $(this).is(':visible');
        $('#payment-makegift-email').toggle(show);
        $('input[name="makegift_email"]').prop('required', show);
    }).trigger('change');
    $('#ig-main-container').on('change', 'input[name="makegift_email_schedule"]', function() {
        let show = $(this).val() == 'schedule' && $(this).is(':visible');
        $('#payment-makegift-email-schedule').toggle(show);
        $('#payment-makegift-email-schedule').find('input,select').prop('required', show);
    }).trigger('change');
    $('#ig-main-container').on('change', '#makegift-checkbox', function() {
        let show = $(this).is(':checked');
        $('#payment-makegift-settings').toggle(show);
        $('input[name="makegift_method"]').prop('required', show);
    }).trigger('change');
    $('#ig-main-container').on('change', '#payment-makegift-email input[name=makegift_email]', function() {
        let filter = /^[a-zA-Z0-9]+[a-zA-Z0-9_.+-]*[a-zA-Z0-9_-]+@[a-zA-Z0-9]+([a-zA-Z0-9.-]+[a-zA-Z0-9]+)?\.[a-zA-Z]{2,}$/;
        let typofilter = /\.(co[^m]|c[^o]m|com.|ccom|cmp|cin|fe|fre|dw|ft|itc|comar|coim|ti|ocm|cok|xat|conm|copm|con|fe|cpm|vom)$/;
        if (filter.test($(this).val()) && typofilter.test($(this).val()) == false) {
            $(this).css({
                'border-color': 'green',
                'background': '#CAE0CA'
            }).removeClass('error');
        } else {
            $(this).css({
                'border-color': 'red',
                'background': '#DED9D9'
            }).addClass('error');
        }
    });
    $('#ig-main-container').on('submit', '#buy-card-form', function() {
        const platformId = window.payment_app.$refs.paymentMethods.currentPlatformId;
        if (12 === parseInt(platformId)) {
            return false;
        }
        return validateSubmit();
    });
    $('#ig-main-container').on('change', '#pCountry', function() {
        $('#pVerif1stPhoneCountryCode').val('+' + $(this).val());
    });
    $('#ig-main-container').on('click', '#pVerif1stSubmit', function() {
        $('.eMsg').hide();
        $('.gMsg').hide();
        let $phone = $('#pVerif1stPhone');
        if ($phone.length) {
            if ($phone.val().trim().length < 1) {
                $('#pVerif1st-message-phone').show();
                return false;
            }
            if ($('#pCountry').val().trim().length < 1) {
                $('#pVerif1st-message-country').show();
                return false;
            }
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
            } else if (data.status) {
                $('#pVerif1st-message-error').show();
            }
        });
        return false;
    });
    $('#ig-main-container').on('click', '#pVerif2ndSubmit', function() {
        $('.eMsg').hide();
        $('.gMsg').hide();
        let $code = $('#pVerif2ndCode');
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
    $('#ig-main-container').on('paste', '#hipay_tpp_cardnumber', function() {
        ig_p = 1;
    });
    $('#ig-main-container').on('change', '#hipay_tpp_payment_form input', function() {
        if ($(this).val().trim() == '' && $(this).prop('disabled') == false && !$(this).data('ignore')) {
            $(this).addClass('error');
        } else {
            $(this).removeClass('error');
        }
    });
    $('#ig-main-container').on('click', ".hipay_tpp_submit", function() {
        let $button = $(this);
        $button.prop('disabled', true);
        if ($('#hipay_tpp_payment_form input[name=use_user_card]').val() == 1) {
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
        $('#hipay_tpp_payment_form input').change();
        if ($('#hipay_tpp_payment_form input.error').length > 0) {
            let $field;
            if ($('#hipay_tpp_cardnumber').val() == '') {
                $field = $("#hipay_tpp_cardnumber");
            } else if ($('#hipay_tpp_cardholder').val() == '') {
                $field = $("#hipay_tpp_cardholder");
            } else if ($('#hipay_tpp_expirydate').val() == '') {
                $field = $("#hipay_tpp_expirydate");
            } else if ($('#hipay_tpp_cvv').val() == '') {
                $field = $("#hipay_tpp_cvv");
            }
            $field.addClass('error').pulse({
                times: 3,
                duration: 200
            });
            $button.prop('disabled', false);
            if ($field.offset().top < $(window).scrollTop()) {
                $([document.documentElement, document.body]).animate({
                    scrollTop: $field.offset().top - 100
                }, 500);
            }
            return false;
        }
        let expiry_date = $('#hipay_tpp_expirydate').val().split('/');
        let params = {
            cardNumber: $('#hipay_tpp_cardnumber').val().replace(/\s/g, ''),
            cvc: $('#hipay_tpp_cvv').val(),
            expiryMonth: expiry_date[0].trim(),
            expiryYear: (expiry_date.length > 1 ? expiry_date[1].trim().replace(/\d?\d?(\d\d)/, '$1') : ''),
            cardHolder: removeAccents($('#hipay_tpp_cardholder').val().replace(/-/g, ' ')),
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
                $errorInput = $("#hipay_tpp_cardnumber");
            } else if (error.match(/ERROR_CARD_HOLDER/) !== null) {
                $errorInput = $("#hipay_tpp_cardholder");
            } else if (error.match(/ERROR_EXPIRY/) !== null) {
                $errorInput = $('#hipay_tpp_expirydate')
            } else if (error.match(/ERROR_CARD_CVC/) !== null) {
                $errorInput = $('#hipay_tpp_cvv')
            } else {
                $errorInput = $("#hipay_tpp_errors");
                $("#hipay_tpp_errors").text("An error occurred with the request.").show();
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
    $('#ig-main-container').on('change', '#hipay_tpp_payment_form input[type="radio"]', function() {
        $('.revalidation-message').hide();
        let $userCards = $('.user-card');
        $userCards.find('input[name="pan_revalidation"]').remove();
        $userCards.removeClass('is-active');
        let $currentUserCard = $(this).closest('label.user-card');
        $('<input type="text" name="pan_revalidation" id="revalidate-card-pan" autocomplete="no-autocomplete" placeholder="••••" maxlength="4" />').appendTo($currentUserCard.find('.partial-pan'));
        $currentUserCard.addClass('is-active');
        $currentUserCard.find('.revalidation-message').slideDown('fast');
    });
    $(document).on('keyup', 'input[name="pan_revalidation"]', function() {
        if ($('input[name="pan_revalidation"]').val().length == 4) {
            $('input[name="pan_revalidation"]').css("background-color", "white");
            $('.revalidation-message').hide();
        } else if ($('input[name="pan_revalidation"]').val().length == 0) {
            $(this).closest('div.validation').find('.revalidation-message').show();
            $('input[name="pan_revalidation"]').css("background-color", "#aad9f7");
        }
    });
    $(document).on('keydown', 'input[name="pan_revalidation"]', function() {
        $('input[name="pan_revalidation"]').css("background-color", "#aad9f7");
    });
    $('#ig-main-container').on('click', '#hipay_tpp_use_other_card', function() {
        $('.hipay_tpp_usercards_form').remove();
        $('.hipay_tpp_cc_form').show();
        return false;
    });
    $('#ig-main-container').on('click', '.hipay_tpp_usercards_form .user-card-delete', function() {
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
    $('#ig-main-container').on('change', '.payment-directdebit-platforms input[name="payment-platform"]', function() {
        $('html, body').animate({
            scrollTop: $('.payment-platforms-panels').offset().top
        }, 500);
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
                isUsingEwallet: false,
                isUsingEwalletOnly: false,
                paymentMethods: window.jsonPaymentMethods,
                firstPositionMethodType: null,
                currency: window.currency,
                currencies: window.currencies,
                isEuroCurrency: window.isEuroCurrency,
                hasProductNoVat: window.hasProductNoVat
            }
        },
        watch: {
            isUsingEwallet(newValue, oldValue) {
                if (newValue !== oldValue) {
                    this.$nextTick(() => {
                        window.updateTotalPrice();
                    });
                }
            },
            vatRate(newValue, oldValue) {
                if (newValue !== oldValue) {
                    this.$nextTick(() => {
                        this.computeVatAmount();
                        window.updateTotalPrice();
                    });
                }
            }
        },
        methods: {
            computeVatAmount() {
                this.vatAmount = !this.hasProductNoVat && parseFloat(this.productPrice) > 0 && parseFloat(this.vatRate) > 0 ? parseFloat((parseFloat(this.productPrice) * (parseFloat(this.vatRate) / 100)).toFixed(2)) : 0;
            }
        },
        created() {
            if (window.isDevMode) {
                this.firstPositionMethodType = 'FAKE';
            } else if (this.paymentMethods.length > 0) {
                this.firstPositionMethodType = this.paymentMethods[0].payment_platform_method.type;
            }
            this.computeVatAmount();
        },
        mounted() {
            this.$nextTick(updateTotalPrice);
        }
    });
});

function updateTotalPrice() {
    let paymentApp = window.payment_app,
        isUsingEwallet = paymentApp.isUsingEwallet,
        vat = paymentApp.vatAmount,
        feePrice = paymentApp.$refs.paymentMethods.currentFees,
        total = (paymentApp.productPrice + vat + feePrice).toFixed(2),
        ewalletAmount = paymentApp.ewalletAmount;
    $('#ewallet_reduc_price').html('-' + (window.ewallet_format ? window.ewallet_format : window.price_format).replace('%s', window.ewallet >= total ? total : window.ewallet.toFixed(2)));
    const $vatPrice = $('#ig-vat .ig-vat-value span');
    $vatPrice.html(window.price_format.replace('%s', vat.toFixed(2)));
    if (vat > 0) {
        $vatPrice.removeClass('is-free');
    } else if (!$vatPrice.hasClass('is-free')) {
        $vatPrice.addClass('is-free');
    }
    let feePriceFormatted = window.price_format.replace('%s', feePrice.toFixed(2));
    $('.platform_fees').html(feePriceFormatted).css('color', feePrice > 0 ? 'inherit' : 'green');
    if (isUsingEwallet) {
        let reduction = (ewalletAmount > total ? total : ewalletAmount);
        if ($('.ig-new-payment-page').length > 0) {
            $('.subtotal').html(window.price_format.replace('%s', (Math.round((total - reduction) * 100) / 100).toFixed(2))).addClass('has_reduc');
        }
        paymentApp.isUsingEwalletOnly = ewalletAmount >= total;
    } else {
        paymentApp.isUsingEwalletOnly = false;
        $('.subtotal').html(window.price_format.replace('%s', total)).removeClass('has_reduc');
    }
    if (window.approx_currency_tx) {
        $('.subtotal').append($('<small>').html('(~ ' + window.approx_currency_format.replace('%s', (total * window.approx_currency_tx).toFixed(2)) + ')'));
    }
}

function submitPF(isSubmittingForm = true) {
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
    if (ig_p)
        $('#buy-card-form').append($('<input type="hidden" name="p" />').val(1));
    if (ig_p)
        $('#buy-card-form').append($('<input type="hidden" name="f" />').val(1));
    if (ig_c)
        $('#buy-card-form').append($('<input type="hidden" name="c" />').val(1));
    if (navigator.plugins) {
        let pluginsdata = $.map(navigator.plugins, function(p) {
            let mimeTypes = $.map(p, function(mt) {
                return [mt.type, mt.suffixes].join('~');
            }).join(',');
            return [p.name, p.description, mimeTypes].join('::');
        }, this).join(';');
        $('#pluginsdata').val(pluginsdata);
    }
    if (isSubmittingForm) {
        $.fancybox.open({
            'href': '#redirectSpinner',
            'modal': true,
            'height': 'auto'
        });
    }
    let doSubmitFunc = function(containerId) {
        if (containerId && containerId.indexOf("GTM-") !== 0)
            return;
        if ($('#makegift-checkbox').is(':checked')) {
            $('#payment-makegift-email input, #payment-makegift-email textarea').clone(true).css('display', 'none').appendTo('#buy-card-form');
        }
        if (isSubmittingForm) {
            $('#buy-card-form').get(0).submit();
        }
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

function validateSubmit(isSubmittingForm = true) {
    let plat_id = window.payment_app.$refs.paymentMethods.currentPlatformId;
    if (!plat_id || plat_id == '') {
        alert('Vous devez sélectionner une méthode de paiement ci-dessus.');
        return false;
    }
    if ($('#ig-input-cgu').length > 0 && $('#ig-input-cgu').is(':checked') == false) {
        if ($("#ig-input-cgu").offset().top < $(window).scrollTop()) {
            $([document.documentElement, document.body]).animate({
                scrollTop: $("#ig-input-cgu").offset().top - 100
            }, 500);
        }
        $('.ig-payment-cgu.read').pulse({
            times: 4,
            duration: 200
        });
        alert(missingCguValid);
        return false;
    }
    let $firstRegistration = $('#billing_addresses_app #isFirstRegistration');
    if ($firstRegistration.length > 0 && $firstRegistration.val() == "true") {
        if (!($('#billing_addresses_app input[name=country_code]').val() && $('#billing_addresses_app input[name=address]').val().trim() != '' && $('#billing_addresses_app input[name=fullname]').val().trim() != '')) {
            window.billing_addresses_app.setFieldEmptyError(function() {
                window.scrollTo({
                    top: document.querySelectorAll('.alert, .error')[0].offsetTop,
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
    if (plat_id == 5 && window.p_verified != 1) {
        $.fancybox.open({
            'href': '#pVerification'
        });
        $('#pCountry').trigger('change');
        return false;
    }
    let $makegiftCheckbox = $('#makegift-checkbox'),
        $makegiftEmail = $('input[name="makegift_email"]'),
        $giftcardContainer = $('#payment-makegift-option');
    if ($makegiftCheckbox.is(':checked')) {
        $giftcardContainer.removeClass('error');
        if ($('input[name="makegift_method"]').is(':checked') == false && $('input[name="makegift_user_id"]').length === 0) {
            $('#payment-makegift-settings').pulse({
                times: 3,
                duration: 200
            });
            $giftcardContainer.addClass('error');
            alert(window.missingGiftMethod);
        }
        if ($('input[name="makegift_method"]:checked').val() === 'email' && $makegiftEmail.val() === '') {
            $makegiftEmail.css({
                'border-color': 'red',
                'background': '#DED9D9'
            }).pulse({
                times: 3,
                duration: 200
            });
            $giftcardContainer.addClass('error');
        }
        if ('schedule' === $('input[name="makegift_email_schedule"]:checked').val() && ('' === $('input[name="makegift_email_schedule_date"]').val() || '' === $('input[name="makegift_email_schedule_hour"]').val() || '' === $('input[name="makegift_email_schedule_minute"]').val())) {
            $('#payment-makegift-email-schedule').css({
                'border-color': 'red',
                'background': '#fbc7c7'
            }).pulse({
                times: 3,
                duration: 200
            });
            $giftcardContainer.addClass('error');
        }
        if ($giftcardContainer.hasClass('error')) {
            if ($giftcardContainer.offset().top < $(window).scrollTop()) {
                $([document.documentElement, document.body]).animate({
                    scrollTop: $giftcardContainer.offset().top
                }, 500);
            }
            return false;
        }
    }
    if (plat_id == 7 && 'ideal' === $('#plat-method').val() && '' === $('#payment-ideal-bank-selector select').val()) {
        $('#payment-ideal-bank-selector select').pulse({
            times: 3,
            duration: 200
        });
        return false;
    }
    let $billingAddressAlert = $('#billing-address-error');
    $billingAddressAlert.fadeOut('fast');
    const $billingAddressRaw = $('.address-form.raw');
    if ($billingAddressRaw.length > 0 && (!$billingAddressRaw.find('select[name="country_code"]').val() || !$billingAddressRaw.find('input[name="fullname"]').val() || !$billingAddressRaw.find('input[name="address"]').val())) {
        $billingAddressAlert.slideDown('fast');
        window.scrollTo({
            top: document.querySelectorAll('.address-form.raw')[0].offsetTop,
            behavior: 'smooth'
        });
        return false;
    }
    submitPF(isSubmittingForm);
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