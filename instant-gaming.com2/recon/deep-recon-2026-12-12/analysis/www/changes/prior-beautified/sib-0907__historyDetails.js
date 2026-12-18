;
/*!
 * jQuery Raty - A Star Rating Plugin
 *
 * Licensed under The MIT License
 *
 * @version        2.5.2
 * @author         Washington Botelho
 * @documentation  wbotelhos.com/raty
 *
 */
(function(b) {
    var a = {
        init: function(c) {
            return this.each(function() {
                a.destroy.call(this);
                this.opt = b.extend(true, {}, b.fn.raty.defaults, c);
                var e = b(this),
                    g = ["number", "readOnly", "score", "scoreName"];
                a._callback.call(this, g);
                if (this.opt.precision) {
                    a._adjustPrecision.call(this);
                }
                this.opt.number = a._between(this.opt.number, 0, this.opt.numberMax);
                this.opt.path = this.opt.path || "";
                if (this.opt.path && this.opt.path.slice(this.opt.path.length - 1, this.opt.path.length) !== "/") {
                    this.opt.path += "/";
                }
                this.stars = a._createStars.call(this);
                this.score = a._createScore.call(this);
                a._apply.call(this, this.opt.score);
                var f = this.opt.space ? 4 : 0,
                    d = this.opt.width || (this.opt.number * this.opt.size + this.opt.number * f);
                if (this.opt.cancel) {
                    this.cancel = a._createCancel.call(this);
                    d += (this.opt.size + f);
                }
                if (this.opt.readOnly) {
                    a._lock.call(this);
                } else {
                    e.css("cursor", "pointer");
                    a._binds.call(this);
                }
                if (this.opt.width !== false) {
                    e.css("width", d);
                }
                a._target.call(this, this.opt.score);
                e.data({
                    settings: this.opt,
                    raty: true
                });
            });
        },
        _adjustPrecision: function() {
            this.opt.targetType = "score";
            this.opt.half = true;
        },
        _apply: function(c) {
            if (c && c > 0) {
                c = a._between(c, 0, this.opt.number);
                this.score.val(c);
            }
            a._fill.call(this, c);
            if (c) {
                a._roundStars.call(this, c);
            }
        },
        _between: function(e, d, c) {
            return Math.min(Math.max(parseFloat(e), d), c);
        },
        _binds: function() {
            if (this.cancel) {
                a._bindCancel.call(this);
            }
            a._bindClick.call(this);
            a._bindOut.call(this);
            a._bindOver.call(this);
        },
        _bindCancel: function() {
            a._bindClickCancel.call(this);
            a._bindOutCancel.call(this);
            a._bindOverCancel.call(this);
        },
        _bindClick: function() {
            var c = this,
                d = b(c);
            c.stars.on("click.raty", function(e) {
                c.score.val((c.opt.half || c.opt.precision) ? d.data("score") : this.alt);
                if (c.opt.click) {
                    c.opt.click.call(c, parseFloat(c.score.val()), e);
                }
            });
        },
        _bindClickCancel: function() {
            var c = this;
            c.cancel.on("click.raty", function(d) {
                c.score.removeAttr("value");
                if (c.opt.click) {
                    c.opt.click.call(c, null, d);
                }
            });
        },
        _bindOut: function() {
            var c = this;
            b(this).on("mouseleave.raty", function(d) {
                var e = parseFloat(c.score.val()) || undefined;
                a._apply.call(c, e);
                a._target.call(c, e, d);
                if (c.opt.mouseout) {
                    c.opt.mouseout.call(c, e, d);
                }
            });
        },
        _bindOutCancel: function() {
            var c = this;
            c.cancel.on("mouseleave.raty", function(d) {
                b(this).attr("src", c.opt.path + c.opt.cancelOff);
                if (c.opt.mouseout) {
                    c.opt.mouseout.call(c, c.score.val() || null, d);
                }
            });
        },
        _bindOverCancel: function() {
            var c = this;
            c.cancel.on("mouseover.raty", function(d) {
                b(this).attr("src", c.opt.path + c.opt.cancelOn);
                c.stars.attr("src", c.opt.path + c.opt.starOff);
                a._target.call(c, null, d);
                if (c.opt.mouseover) {
                    c.opt.mouseover.call(c, null);
                }
            });
        },
        _bindOver: function() {
            var c = this,
                d = b(c),
                e = c.opt.half ? "mousemove.raty" : "mouseover.raty";
            c.stars.on(e, function(g) {
                var h = parseInt(this.alt, 10);
                if (c.opt.half) {
                    var f = parseFloat((g.pageX - b(this).offset().left) / c.opt.size),
                        j = (f > 0.5) ? 1 : 0.5;
                    h = h - 1 + j;
                    a._fill.call(c, h);
                    if (c.opt.precision) {
                        h = h - j + f;
                    }
                    a._roundStars.call(c, h);
                    d.data("score", h);
                } else {
                    a._fill.call(c, h);
                }
                a._target.call(c, h, g);
                if (c.opt.mouseover) {
                    c.opt.mouseover.call(c, h, g);
                }
            });
        },
        _callback: function(c) {
            for (i in c) {
                if (typeof this.opt[c[i]] === "function") {
                    this.opt[c[i]] = this.opt[c[i]].call(this);
                }
            }
        },
        _createCancel: function() {
            var e = b(this),
                c = this.opt.path + this.opt.cancelOff,
                d = b("<img />", {
                    src: c,
                    alt: "x",
                    title: this.opt.cancelHint,
                    "class": "raty-cancel"
                });
            if (this.opt.cancelPlace == "left") {
                e.prepend("&#160;").prepend(d);
            } else {
                e.append("&#160;").append(d);
            }
            return d;
        },
        _createScore: function() {
            return b("<input />", {
                type: "hidden",
                name: this.opt.scoreName
            }).appendTo(this);
        },
        _createStars: function() {
            var e = b(this);
            for (var c = 1; c <= this.opt.number; c++) {
                var f = a._getHint.call(this, c),
                    d = (this.opt.score && this.opt.score >= c) ? "starOn" : "starOff";
                d = this.opt.path + this.opt[d];
                b("<img />", {
                    src: d,
                    alt: c,
                    title: f
                }).appendTo(this);
                if (this.opt.space) {
                    e.append((c < this.opt.number) ? "&#160;" : "");
                }
            }
            return e.children("img");
        },
        _error: function(c) {
            b(this).html(c);
            b.error(c);
        },
        _fill: function(d) {
            var m = this,
                e = 0;
            for (var f = 1; f <= m.stars.length; f++) {
                var g = m.stars.eq(f - 1),
                    l = m.opt.single ? (f == d) : (f <= d);
                if (m.opt.iconRange && m.opt.iconRange.length > e) {
                    var j = m.opt.iconRange[e],
                        h = j.on || m.opt.starOn,
                        c = j.off || m.opt.starOff,
                        k = l ? h : c;
                    if (f <= j.range) {
                        g.attr("src", m.opt.path + k);
                    }
                    if (f == j.range) {
                        e++;
                    }
                } else {
                    var k = l ? "starOn" : "starOff";
                    g.attr("src", this.opt.path + this.opt[k]);
                }
            }
        },
        _getHint: function(d) {
            var c = this.opt.hints[d - 1];
            return (c === "") ? "" : (c || d);
        },
        _lock: function() {
            var d = parseInt(this.score.val(), 10),
                c = d ? a._getHint.call(this, d) : this.opt.noRatedMsg;
            b(this).data("readonly", true).css("cursor", "").attr("title", c);
            this.score.attr("readonly", "readonly");
            this.stars.attr("title", c);
            if (this.cancel) {
                this.cancel.hide();
            }
        },
        _roundStars: function(e) {
            var d = (e - Math.floor(e)).toFixed(2);
            if (d > this.opt.round.down) {
                var c = "starOn";
                if (this.opt.halfShow && d < this.opt.round.up) {
                    c = "starHalf";
                } else {
                    if (d < this.opt.round.full) {
                        c = "starOff";
                    }
                }
                this.stars.eq(Math.ceil(e) - 1).attr("src", this.opt.path + this.opt[c]);
            }
        },
        _target: function(f, d) {
            if (this.opt.target) {
                var e = b(this.opt.target);
                if (e.length === 0) {
                    a._error.call(this, "Target selector invalid or missing!");
                }
                if (this.opt.targetFormat.indexOf("{score}") < 0) {
                    a._error.call(this, 'Template "{score}" missing!');
                }
                var c = d && d.type == "mouseover";
                if (f === undefined) {
                    f = this.opt.targetText;
                } else {
                    if (f === null) {
                        f = c ? this.opt.cancelHint : this.opt.targetText;
                    } else {
                        if (this.opt.targetType == "hint") {
                            f = a._getHint.call(this, Math.ceil(f));
                        } else {
                            if (this.opt.precision) {
                                f = parseFloat(f).toFixed(1);
                            }
                        }
                        if (!c && !this.opt.targetKeep) {
                            f = this.opt.targetText;
                        }
                    }
                }
                if (f) {
                    f = this.opt.targetFormat.toString().replace("{score}", f);
                }
                if (e.is(":input")) {
                    e.val(f);
                } else {
                    e.html(f);
                }
            }
        },
        _unlock: function() {
            b(this).data("readonly", false).css("cursor", "pointer").removeAttr("title");
            this.score.removeAttr("readonly", "readonly");
            for (var c = 0; c < this.opt.number; c++) {
                this.stars.eq(c).attr("title", a._getHint.call(this, c + 1));
            }
            if (this.cancel) {
                this.cancel.css("display", "");
            }
        },
        cancel: function(c) {
            return this.each(function() {
                if (b(this).data("readonly") !== true) {
                    a[c ? "click" : "score"].call(this, null);
                    this.score.removeAttr("value");
                }
            });
        },
        click: function(c) {
            return b(this).each(function() {
                if (b(this).data("readonly") !== true) {
                    a._apply.call(this, c);
                    if (!this.opt.click) {
                        a._error.call(this, 'You must add the "click: function(score, evt) { }" callback.');
                    }
                    this.opt.click.call(this, c, {
                        type: "click"
                    });
                    a._target.call(this, c);
                }
            });
        },
        destroy: function() {
            return b(this).each(function() {
                var d = b(this),
                    c = d.data("raw");
                if (c) {
                    d.off(".raty").empty().css({
                        cursor: c.style.cursor,
                        width: c.style.width
                    }).removeData("readonly");
                } else {
                    d.data("raw", d.clone()[0]);
                }
            });
        },
        getScore: function() {
            var d = [],
                c;
            b(this).each(function() {
                c = this.score.val();
                d.push(c ? parseFloat(c) : undefined);
            });
            return (d.length > 1) ? d : d[0];
        },
        readOnly: function(c) {
            return this.each(function() {
                var d = b(this);
                if (d.data("readonly") !== c) {
                    if (c) {
                        d.off(".raty").children("img").off(".raty");
                        a._lock.call(this);
                    } else {
                        a._binds.call(this);
                        a._unlock.call(this);
                    }
                    d.data("readonly", c);
                }
            });
        },
        reload: function() {
            return a.set.call(this, {});
        },
        score: function() {
            return arguments.length ? a.setScore.apply(this, arguments) : a.getScore.call(this);
        },
        set: function(c) {
            return this.each(function() {
                var e = b(this),
                    f = e.data("settings"),
                    d = b.extend({}, f, c);
                e.raty(d);
            });
        },
        setScore: function(c) {
            return b(this).each(function() {
                if (b(this).data("readonly") !== true) {
                    a._apply.call(this, c);
                    a._target.call(this, c);
                }
            });
        }
    };
    b.fn.raty = function(c) {
        if (a[c]) {
            return a[c].apply(this, Array.prototype.slice.call(arguments, 1));
        } else {
            if (typeof c === "object" || !c) {
                return a.init.apply(this, arguments);
            } else {
                b.error("Method " + c + " does not exist!");
            }
        }
    };
    b.fn.raty.defaults = {
        cancel: false,
        cancelHint: "Cancel this rating!",
        cancelOff: "images/cancel-off.png",
        cancelOn: "images/cancel-on.png",
        cancelPlace: "left",
        click: undefined,
        half: false,
        halfShow: true,
        hints: ["bad", "poor", "regular", "good", "gorgeous"],
        iconRange: undefined,
        mouseout: undefined,
        mouseover: undefined,
        noRatedMsg: "Not rated yet!",
        number: 5,
        numberMax: 20,
        path: "",
        precision: false,
        readOnly: false,
        round: {
            down: 0.25,
            full: 0.6,
            up: 0.76
        },
        score: undefined,
        scoreName: "score",
        single: false,
        size: 16,
        space: true,
        starHalf: "images/star-half.png",
        starOff: "images/star-off.png",
        starOn: "images/star-on.png",
        target: undefined,
        targetFormat: "{score}",
        targetKeep: false,
        targetText: "",
        targetType: "hint",
        width: undefined
    };
})(jQuery);;
Vue.component('my-orders-details-cancel-preorder-modal', {
    delimiters: ['%%', '%%'],
    name: 'HistoryDetailsCancelPreorderModal',
    mixins: [Mixins.resettable, Mixins.usid],
    data() {
        return {
            order: null,
            form: {
                reason: null,
                customReason: null,
                method: null,
                isSubmitting: false,
                errorMessage: null
            }
        }
    },
    computed: {
        isCustomReason() {
                return null !== this.form.reason && !['found cheaper on another site', 'doesnt want game anymore'].includes(this.form.reason);
            },
            canSubmit() {
                return !this.form.isSubmitting && null !== this.form.method && ((null !== this.form.reason && !this.isCustomReason) || (this.isCustomReason && null != this.form.customReason && '' != this.form.customReason));
            },
            canDisplayRefundOnOriginalPaymentMethod() {
                return null != this.order && !this.order.restrict_platform_refund;
            }
    },
    methods: {
        open(order) {
                this.order = order;
                if (order.restrict_platform_refund) {
                    this.form.method = 'ewallet';
                }
                $.fancybox.open({
                    src: '#cancel-preorder',
                    animationDuration: 0,
                    touch: false,
                    autoFocus: false,
                    baseClass: 'cancel-preorder-panel',
                    afterClose: () => {
                        this.resetData();
                    }
                });
            },
            close() {
                $.fancybox.close();
            },
            submit() {
                if (this.form.isSubmitting) {
                    return false;
                }
                this.form.isSubmitting = true;
                const self = this;
                $.ajax({
                    url: window.location.href,
                    data: {
                        process: 'cancel_preorder',
                        refundReason: self.isCustomReason ? self.form.customReason : self.form.reason,
                        refundMethod: self.form.method,
                        order_id: self.order.order_id,
                        usid: self.getUsid()
                    },
                    type: 'POST',
                    dataType: 'json',
                    success: function(data) {
                        if (!data.success) {
                            if (data.error) {
                                self.form.errorMessage = data.error;
                            }
                            return;
                        }
                        if (null !== data.ewallet) {
                            $('.ig-logged-link-credits .notification .generic-ewallet-amount span').text(data.ewallet);
                        }
                        self.$parent.setOrder(data.order);
                        self.close();
                    }
                }).always(function() {
                    self.form.isSubmitting = false;
                });
            }
    }
});;
Vue.component('my-orders-details-game', {
    delimiters: ['%%', '%%'],
    template: '#my-orders-details-game-template',
    name: 'HistoryDetailsGame',
    props: {
        order: {
            type: Object,
            required: true,
        },
    },
    mixins: [Mixins.usid, Mixins.product, Mixins.tracking],
    data() {
        return {
            langs: window.langDefines,
            canSeeCode: true,
            revealTimeout: null,
            revealData: null,
            isLoading: false,
        };
    },
    computed: {
        isKeyless() {
                return this.order.code && this.order.code.keyless;
            },
            isRevealed() {
                return this.order.is_viewed == 1 || this.isKeyless == true;
            },
            canBeRevealed() {
                return !this.isRevealed && (!this.order.code || !this.order.code.keyless);
            },
            formattedTextCode() {
                if (!this.order.code || !this.order.code.text) {
                    return null;
                }
                return this.order.code.text.replace(/#/g, '<br />');
            },
            isInstantGamingType() {
                return this.order.type === window.INSTANT_GAMING_TYPE;
            },
            redeemCodeLink() {
                if (!this.isRevealed || (null === this.order.tutorial_link && null === this.order.redeem_url)) {
                    return null;
                }
                if (this.isInstantGamingType) {
                    return null;
                }
                if (1 === this.order.has_custom_tuto) {
                    return window.location.origin + this.order.tutorial_link;
                }
                return this.order.redeem_url;
            },
            canDisplayImageCode() {
                return this.isRevealed && this.order.code.image;
            },
            imageCodeLink() {
                if (!this.canDisplayImageCode) {
                    return null;
                }
                return this.order.code.image;
            },
            keylessActivationLink() {
                if (!this.isKeyless) {
                    return null;
                }
                const orderUrl = window.historyListingUrl + this.order.order_id;
                const keylessActivationEndpoint = '/activate/';
                return orderUrl + keylessActivationEndpoint;
            },
            oneClickActivationLink() {
                if (!this.order.one_click_activation_base_url || !('text' in this.order.code)) {
                    return null;
                }
                return this.order.one_click_activation_base_url.replace('%s', this.order.code.text);
            },
            canDisplayDeliveryCountdown() {
                return null !== this.order.delivery_hour_countdown && this.order.delivery_hour_countdown <= 48;
            }
    },
    methods: {
        printAsGift(order) {
                if (!order.is_viewed) {
                    this.revealCode(false);
                }
                let url = window.location.origin + window.location.pathname.replace(/\d+/i, order.order_id) + 'giftcard/';
                window.open(window.isUAG ? url.concat('?order=download_giftcard') : url, '_blank');
                this.trackEvent('OrderDetails', 'Print as a gift');
            },
            revealCode(isAsync = true) {
                try {
                    if (!this.canSeeCode) {
                        this.canSeeCode = true;
                    }
                    if (this.isLoading || this.isRevealed) {
                        return false;
                    }
                    this.isLoading = true;
                    const self = this;
                    const orderUrl = window.historyListingUrl + self.order.order_id;
                    const revealOrderEndpoint = '/reveal/';
                    this.revealTimeout = setTimeout(function() {
                        if ('Rollbar' in window) {
                            Rollbar.info('Reveal code AJAX has not succeed', {
                                'url': orderUrl,
                                'data': JSON.stringify(self.revealData)
                            });
                        }
                        window.location.reload();
                    }, 5000);
                    $.ajax({
                        url: orderUrl + revealOrderEndpoint,
                        data: {
                            hash: self.getUsid()
                        },
                        type: 'POST',
                        dataType: 'JSON',
                        async: isAsync,
                        success: function(data) {
                            self.revealData = data;
                            if ('error' in data) {
                                return;
                            }
                            let assignData = function() {
                                Vue.set(self.order, 'code', data);
                                self.order.is_viewed = 1;
                                if (data.one_click_activation_base_url) {
                                    self.order.one_click_activation_base_url = data.one_click_activation_base_url;
                                }
                                self.isLoading = false;
                                clearTimeout(self.revealTimeout);
                            };
                            if (data.image) {
                                const lazyLoadingImage = new Image();
                                lazyLoadingImage.src = data.image;
                                lazyLoadingImage.onload = assignData;
                            } else {
                                assignData();
                            }
                            self.trackEvent('OrderDetails', 'Reveal code');
                        },
                        error: function(data) {
                            self.revealData = {
                                'type': 'error',
                                'data': data.responseText,
                                'reason': data.statusText
                            };
                        }
                    });
                } catch (e) {
                    console.error(e);
                    if ('Rollbar' in window) {
                        Rollbar.error(e);
                    }
                }
            }
    }
});;
$(function() {
    new Vue({
        name: 'HistoryDetails',
        delimiters: ['%%', '%%'],
        el: '#my-orders-details-app',
        mixins: [Mixins.usid, Mixins.socials, Mixins.copy, GlobalMixins.orderStatuses],
        data() {
            return {
                order: window.order,
                langs: window.langDefines,
                lastUploadedSupportDocDate: window.lastUploadedSupportDocDate,
                updateInterval: {
                    interval: null,
                    iterationCount: 0
                },
                comment: {
                    isLoading: false,
                    isSubmitted: false
                },
                hasUserIdentity: window.hasUserIdentity,
                hasSupportMessage: window.hasSupportMessage,
                qrPaymentData: window.qrPaymentData,
                qrCodeCopied: false
            }
        },
        watch: {
            'order.status': function() {
                this.trackConversion();
                if (!this.order.is_final_state) {
                    this.checkForUpdate();
                }
            }
        },
        computed: {
            className() {
                    if ('Giftcard' === this.order.p_payment_type) {
                        return 'completed gift';
                    }
                    let status = this.order.status;
                    if (this.hasAtLeastOneDelivered) {
                        status = this.ORDER_STATUSES.DELIVERED;
                    }
                    switch (status) {
                        case this.ORDER_STATUSES.DELIVERED:
                        case this.ORDER_STATUSES.REPLACED:
                        case this.ORDER_STATUSES.PREORDER:
                            return 'completed';
                        case this.ORDER_STATUSES.CANCELLED:
                            return 'cancel';
                        case this.ORDER_STATUSES.REFUNDED:
                        case this.ORDER_STATUSES.PENDING_REFUND:
                            return 'refunded';
                        case this.ORDER_STATUSES.REFUSED:
                            return 'rejected';
                        default:
                            return 'payment';
                    }
                },
                headerIcon() {
                    if ('Giftcard' === this.order.p_payment_type) {
                        return 'gift.svg';
                    }
                    let status = this.order.status;
                    if (this.hasAtLeastOneDelivered) {
                        status = 1;
                    }
                    switch (status) {
                        case this.ORDER_STATUSES.PENDING_PAYMENT:
                            return 'loading';
                        case this.ORDER_STATUSES.DELIVERED:
                        case this.ORDER_STATUSES.REPLACED:
                        case this.ORDER_STATUSES.PREORDER:
                            return 'check';
                        case this.ORDER_STATUSES.CANCELLED:
                            return 'cancel';
                        case this.ORDER_STATUSES.REFUNDED:
                        case this.ORDER_STATUSES.PENDING_REFUND:
                            return 'refund';
                        case this.ORDER_STATUSES.REFUSED:
                            return 'close';
                        case this.ORDER_STATUSES.PENDING_VERIFICATION:
                            return 'like';
                        default:
                            return null;
                    }
                },
                headerTitle() {
                    if ('Giftcard' === this.order.p_payment_type && 'giftcard' in this.order) {
                        if (null !== this.order.giftcard.email && 0 !== this.order.giftcard.email.length) {
                            return sprintf(this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_GIFTED_EMAIL_'], this.order.giftcard.sender_email);
                        }
                        return this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_GIFTED_'];
                    }
                    let status = this.order.status;
                    if (this.hasAtLeastOneDelivered) {
                        status = this.ORDER_STATUSES.DELIVERED;
                    }
                    switch (status) {
                        case this.ORDER_STATUSES.PENDING_PAYMENT:
                            return this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_PAYMENT_IN_PROGRESS_'];
                        case this.ORDER_STATUSES.DELIVERED:
                        case this.ORDER_STATUSES.REPLACED:
                        case this.ORDER_STATUSES.PREORDER:
                            return this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_PURCHASE_COMPLETE_'];
                        case this.ORDER_STATUSES.CANCELLED:
                            return this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_CANCELLED_'];
                        case this.ORDER_STATUSES.REFUNDED:
                            return this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_REFUNDED_'];
                        case this.ORDER_STATUSES.REFUSED:
                            return this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_PAYMENT_REJECTED_'];
                        case this.ORDER_STATUSES.PENDING_VERIFICATION:
                            return this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_THANKS_PURCHASE_'];
                        case this.ORDER_STATUSES.PENDING_REFUND:
                            return this.langs['_MY_ORDERS_DETAILS_HEADER_TITLE_PENDING_REFUND_'];
                        default:
                            return null;
                    }
                },
                hasSentDocumentForVerification() {
                    return null !== this.lastUploadedSupportDocDate && this.lastUploadedSupportDocDate > this.order.unix_date;
                },
                orderWithPackOrders() {
                    return [this.order, ...this.order.pack_orders];
                },
                firstDeliveredOrder() {
                    for (let order of this.orderWithPackOrders) {
                        if ([this.ORDER_STATUSES.DELIVERED, this.ORDER_STATUSES.REPLACED, ].includes(order.status)) {
                            return order;
                        }
                    }
                    return null;
                }
        },
        methods: {
            checkForUpdate() {
                    this.updateInterval.iterationCount = 0;
                    const canRetry = this.order.can_retry && this.ORDER_STATUSES.REFUSED === this.order.status && (null === this.order.status_update_expiration || this.order.status_update_expiration > (Date.now() / 1000))
                    if (this.order.is_final_state && !canRetry) {
                        clearInterval(this.updateInterval.interval);
                        return;
                    }
                    const self = this
                    let intervalTimer = 5000;
                    let retryCount = 60;
                    if (this.ORDER_STATUSES.PENDING_VERIFICATION === this.order.status) {
                        intervalTimer = 30000;
                    } else if (canRetry) {
                        intervalTimer *= 2;
                        retryCount = 90;
                    }
                    this.updateInterval.interval = setInterval(function() {
                        if (self.updateInterval.iterationCount > retryCount) {
                            clearInterval(self.updateInterval.interval);
                        }
                        ++self.updateInterval.iterationCount;
                        $.ajax({
                            url: window.location.href,
                            data: {
                                process: 'update_status',
                                current_statuses: self.order.status,
                                usid: self.getUsid()
                            },
                            type: 'POST',
                            dataType: 'json',
                            success: function(data) {
                                self.hasUserIdentity = data.hasUserIdentity;
                                self.hasSupportMessage = data.hasSupportMessage;
                                if (!data.has_update) {
                                    return;
                                }
                                Vue.set(self, 'order', data.order);
                                if (data.order.is_final_state) {
                                    clearInterval(self.updateInterval.interval);
                                }
                            },
                            error: function() {
                                clearInterval(self.updateInterval.interval);
                            }
                        });
                    }, intervalTimer);
                },
                submitComment(event) {
                    if (this.comment.isLoading) {
                        return false;
                    }
                    const $form = $(event.target),
                        self = this;
                    $.ajax({
                        url: $form.attr('action'),
                        data: $form.serialize(),
                        type: 'POST',
                        dataType: 'json',
                        success: function(data) {
                            if (data.error) {
                                alert(data.error);
                            } else if (data.ok) {
                                self.comment.isSubmitted = true;
                            }
                        }
                    }).always(function() {
                        self.comment.isLoading = false;
                    });
                },
                shareFacebook(event) {
                    const self = this;
                    const $container = $(event.target).closest('.share');
                    this.shareOnFacebook(this.order.product_url + '?igr=' + this.order.affiliate, this.langs._MY_ORDERS_DETAILS_SHARE_TEXT_.replace('{game}', this.order.small_name).replace('{price}', $container.data('price')), function() {
                        if (window.dataLayer) {
                            dataLayer.push({
                                'event': 'GAEvent',
                                'dlEventCategory': 'Feedback',
                                'dlEventAction': 'Share Facebook'
                            });
                        } else if (window.ga) {
                            ga('send', 'event', 'Feedback', 'Share Facebook');
                        }
                    });
                    return false;
                },
                shareTwitter(event) {
                    const $container = $(event.target).closest('.share');
                    this.shareOnTwitter(this.order.product_url + '?igr=' + this.order.affiliate, this.langs._MY_ORDERS_DETAILS_SHARE_TEXT_.replace('{game}', this.order.small_name).replace('{price}', $container.data('price')));
                },
                shareCopy(event) {
                    const $container = $(event.target).closest('.share');
                    this.copyPaste(this.langs._MY_ORDERS_DETAILS_SHARE_TEXT_.replace('{game}', this.order.small_name).replace('{price}', $container.data('price')) +
                        ' ' + this.order.product_url);
                    return false;
                },
                setOrder(order) {
                    if (order.order_id === this.order.order_id) {
                        Vue.set(this, 'order', order);
                        return;
                    }
                    const index = this.order.pack_orders.findIndex(function(item) {
                        return item.order_id === order.order_id;
                    });
                    if (-1 === index) {
                        return;
                    }
                    Vue.set(this.order.pack_orders, index, order);
                },
                trackConversion() {
                    if (![this.ORDER_STATUSES.DELIVERED, this.ORDER_STATUSES.REPLACED, this.ORDER_STATUSES.PREORDER].includes(this.order.status) || 1 === parseInt(this.order.is_tracked)) {
                        return false;
                    }
                    const self = this;
                    $.ajax({
                        type: 'POST',
                        url: window.location.href,
                        data: {
                            process: 'order_mat',
                            order_id: this.order.order_id,
                            usid: this.getUsid()
                        },
                        dataType: 'JSON',
                        success: function(data) {
                            if (data.success) {
                                if (1 === parseInt(self.order.is_tracked)) {
                                    return true;
                                }
                                self.order.is_tracked = 1;
                                if (window.google_tag_manager) {
                                    let ga_products = {},
                                        ga4_products = {};
                                    self.orderWithPackOrders.forEach(order => {
                                        order.is_tracked = 1;
                                        if (ga_products[order.prod_id]) {
                                            ga_products[order.prod_id].quantity++;
                                            ga4_products[order.prod_id].quantity++;
                                        } else {
                                            ga_products[order.prod_id] = {
                                                'id': order.prod_id,
                                                'name': order.small_name,
                                                'price': order.pack_elem_price > 0 ? order.pack_elem_price : order.order_price,
                                                'price_eur': order.pack_elem_price_eur > 0 ? order.pack_elem_price_eur : order.order_price_eur,
                                                'category': order.type ? order.type : 'Games',
                                                'quantity': 1
                                            };
                                            ga4_products[order.prod_id] = {
                                                'item_name': order.small_name,
                                                'item_id': order.prod_id,
                                                'price': order.pack_elem_price > 0 ? order.pack_elem_price : order.order_price,
                                                'price_eur': order.pack_elem_price_eur > 0 ? order.pack_elem_price_eur : order.order_price_eur,
                                                'item_brand': order.type ? order.type : 'Games',
                                                'quantity': 1
                                            };
                                        }
                                    });
                                    dataLayer.push({
                                        'event': 'eePurchase',
                                        'ecommerce': {
                                            'currencyCode': window.user.currency.label,
                                            'purchase': {
                                                'actionField': {
                                                    'id': self.order.order_id,
                                                    'revenue': self.order.order_price,
                                                    'revenueEur': self.order.order_price_eur,
                                                    'tax': '0.00',
                                                    'shipping': '0.00',
                                                    'affiliation': '0' !== self.order.affiliate ? self.order.affiliate : '',
                                                    'coupon': self.order.promo_code,
                                                    'status': self.order.status,
                                                    'currency': self.order.currency
                                                },
                                                'products': Object.values(ga_products)
                                            },
                                            'items': Object.values(ga4_products)
                                        }
                                    });
                                }
                                if (window.goog_report_conversion) {
                                    goog_report_conversion();
                                }
                            }
                        }
                    });
                },
                copyQrCode() {
                    if (this.qrPaymentData && this.qrPaymentData.qr_code) {
                        navigator.clipboard.writeText(this.qrPaymentData.qr_code);
                        this.qrCodeCopied = true;
                        setTimeout(() => {
                            this.qrCodeCopied = false;
                        }, 1000);
                    }
                },
                canDownloadCreditNote(order) {
                    if (order.has_billing_address && 'Giftcard' !== order.p_payment_type) {
                        if (order.pack_orders) {
                            for (const pack_order of order.pack_orders) {
                                if (this.ORDER_STATUSES.REFUNDED === pack_order.status) {
                                    return true;
                                }
                            }
                        }
                        return this.ORDER_STATUSES.REFUNDED === order.status;
                    }
                    return false;
                }
        },
        mounted() {
            this.trackConversion();
            this.checkForUpdate();
            $(this.$refs.stars).raty({
                score: 5,
                path: window.raty.path,
                target: '.evaluation',
                targetKeep: true,
                hints: window.raty.hints,
                scoreName: 'rank'
            });
        }
    });
    $('.product-activation-link').on('click', function(e) {
        e.preventDefault();
        $.fancybox.open({
            src: $(e.target).attr('href') + '?modal=true',
            type: 'ajax',
            animationDuration: 0,
            touch: false,
            autoFocus: false
        });
    });
});
