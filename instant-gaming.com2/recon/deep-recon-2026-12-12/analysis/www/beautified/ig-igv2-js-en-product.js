(function($) {
    $.fn.niceSelect = function(method) {
        if (typeof method == 'string') {
            if (method == 'update') {
                this.each(function() {
                    var $select = $(this);
                    var $dropdown = $(this).next('.nice-select');
                    var open = $dropdown.hasClass('open');
                    if ($dropdown.length) {
                        $dropdown.remove();
                        create_nice_select($select);
                        if (open) {
                            $select.next().trigger('click');
                        }
                    }
                });
            } else if (method == 'destroy') {
                this.each(function() {
                    var $select = $(this);
                    var $dropdown = $(this).next('.nice-select');
                    if ($dropdown.length) {
                        $dropdown.remove();
                        $select.css('display', '');
                    }
                });
                if ($('.nice-select').length == 0) {
                    $(document).off('.nice_select');
                }
            } else {
                console.log('Method "' + method + '" does not exist.')
            }
            return this;
        }
        this.hide();
        this.each(function() {
            var $select = $(this);
            if (!$select.next().hasClass('nice-select')) {
                create_nice_select($select);
            }
        });

        function create_nice_select($select) {
            $select.after($('<div></div>').addClass('nice-select').addClass($select.attr('class') || '').addClass($select.attr('disabled') ? 'disabled' : '').attr('tabindex', $select.attr('disabled') ? null : '0').html('<span class="current"></span><ul class="list"></ul>'));
            var $dropdown = $select.next();
            var $options = $select.find('option');
            var $selected = $select.find('option:selected');
            $dropdown.find('.current').html($selected.data('display') || $selected.text());
            $options.each(function(i) {
                let $option = $(this);
                let display = $option.data('display');
                let outOfStock = $option.data('out-of-stock');
                let productPrice = $option.data('product-price');
                $dropdown.find('ul').append($('<li></li>').attr('data-value', $option.val()).attr('data-display', (display || null)).attr('data-out-of-stock', (outOfStock || null)).attr('data-product-price', (productPrice || null)).addClass('option' +
                    ($option.is(':selected') ? ' selected' : '') +
                    ($option.is(':disabled') ? ' disabled' : '')).html($option.text()));
            });
        }
        $(document).off('.nice_select');
        $(document).on('click.nice_select', '.nice-select', function(event) {
            var $dropdown = $(this);
            $('.nice-select').not($dropdown).removeClass('open');
            $dropdown.toggleClass('open');
            if ($dropdown.hasClass('open')) {
                $dropdown.find('.option');
                $dropdown.find('.focus').removeClass('focus');
                $dropdown.find('.selected').addClass('focus');
            } else {
                $dropdown.focus();
            }
        });
        $(document).on('click.nice_select', function(event) {
            if ($(event.target).closest('.nice-select').length === 0) {
                $('.nice-select').removeClass('open').find('.option');
            }
        });
        $(document).on('click.nice_select', '.nice-select .option:not(.disabled)', function(event) {
            var $option = $(this);
            var $dropdown = $option.closest('.nice-select');
            $dropdown.find('.selected').removeClass('selected');
            $option.addClass('selected');
            var text = $option.data('display') || $option.text();
            $dropdown.find('.current').text(text);
            $dropdown.prev('select').val($option.data('value')).trigger('change');
        });
        $(document).on('keydown.nice_select', '.nice-select', function(event) {
            var $dropdown = $(this);
            var $focused_option = $($dropdown.find('.focus') || $dropdown.find('.list .option.selected'));
            if (event.keyCode == 32 || event.keyCode == 13) {
                if ($dropdown.hasClass('open')) {
                    $focused_option.trigger('click');
                } else {
                    $dropdown.trigger('click');
                }
                return false;
            } else if (event.keyCode == 40) {
                if (!$dropdown.hasClass('open')) {
                    $dropdown.trigger('click');
                } else {
                    var $next = $focused_option.nextAll('.option:not(.disabled)').first();
                    if ($next.length > 0) {
                        $dropdown.find('.focus').removeClass('focus');
                        $next.addClass('focus');
                    }
                }
                return false;
            } else if (event.keyCode == 38) {
                if (!$dropdown.hasClass('open')) {
                    $dropdown.trigger('click');
                } else {
                    var $prev = $focused_option.prevAll('.option:not(.disabled)').first();
                    if ($prev.length > 0) {
                        $dropdown.find('.focus').removeClass('focus');
                        $prev.addClass('focus');
                    }
                }
                return false;
            } else if (event.keyCode == 27) {
                if ($dropdown.hasClass('open')) {
                    $dropdown.trigger('click');
                }
            } else if (event.keyCode == 9) {
                if ($dropdown.hasClass('open')) {
                    return false;
                }
            }
        });
        var style = document.createElement('a').style;
        style.cssText = 'pointer-events:auto';
        if (style.pointerEvents !== 'auto') {
            $('html').addClass('no-csspointerevents');
        }
        return this;
    };
}(jQuery));;
/*!
 * vue-masonry-css v1.0.3
 * https://github.com/paulcollett/vue-masonry-css
 * Released under the MIT License.
 */
! function(t, e) {
    "object" == typeof exports && "undefined" != typeof module ? module.exports = e() : "function" == typeof define && define.amd ? define(e) : t.VueMasonry = e()
}(this, function() {
    "use strict";
    var t = function(t, e) {
            if (parseInt(t) > -1) return t;
            if ("object" != typeof t) return 0;
            var n = 1 / 0,
                i = t.default || 0;
            for (var r in t) {
                var o = parseInt(r),
                    s = t[o],
                    u = parseInt(s);
                isNaN(o) || isNaN(u) || e <= o && o < n && (n = o, i = s)
            }
            return i
        },
        e = {
            props: {
                tag: {
                    type: [String],
                    default: "div"
                },
                cols: {
                    type: [Object, Number, String],
                    default: 2
                },
                gutter: {
                    type: [Object, Number, String],
                    default: 0
                },
                css: {
                    type: [Boolean],
                    default: !0
                },
                columnTag: {
                    type: [String],
                    default: "div"
                },
                columnClass: {
                    type: [String, Array, Object],
                    default: function() {
                        return []
                    }
                },
                columnAttr: {
                    type: [Object],
                    default: function() {
                        return {}
                    }
                }
            },
            data: function() {
                return {
                    displayColumns: 2,
                    displayGutter: 0
                }
            },
            mounted: function() {
                var t = this;
                this.$nextTick(function() {
                    t.reCalculate()
                }), window && window.addEventListener("resize", this.reCalculate)
            },
            updated: function() {
                var t = this;
                this.$nextTick(function() {
                    t.reCalculate()
                })
            },
            beforeDestroy: function() {
                window && window.removeEventListener("resize", this.reCalculate)
            },
            methods: {
                reCalculate: function() {
                    var t = this.windowWidth;
                    this.windowWidth = (window ? window.innerWidth : null) || 1 / 0, t !== this.windowWidth && (this._reCalculateColumnCount(this.windowWidth), this._reCalculateGutterSize(this.windowWidth))
                },
                _reCalculateGutterSize: function(e) {
                    this.displayGutter = t(this.gutter, e)
                },
                _reCalculateColumnCount: function(e) {
                    var n = t(this.cols, e);
                    n = Math.max(1, Number(n) || 0), this.displayColumns = n
                },
                _getChildItemsInColumnsArray: function() {
                    var t = this,
                        e = [],
                        n = this.$slots.default || [];
                    1 === n.length && n[0].componentOptions && "transition-group" == n[0].componentOptions.tag && (n = n[0].componentOptions.children);
                    for (var i = 0, r = 0; i < n.length; i++, r++)
                        if (n[i].tag) {
                            var o = r % t.displayColumns;
                            e[o] || (e[o] = []), e[o].push(n[i])
                        } else r--;
                    return e
                }
            },
            render: function(t) {
                var e = this,
                    n = this._getChildItemsInColumnsArray(),
                    i = parseInt(this.displayGutter) === 1 * this.displayGutter ? this.displayGutter + "px" : this.displayGutter,
                    r = {
                        boxSizing: "border-box",
                        backgroundClip: "padding-box",
                        width: 100 / this.displayColumns + "%",
                        border: "0 solid transparent",
                        borderLeftWidth: i
                    },
                    o = n.map(function(i, o) {
                        return t(e.columnTag, {
                            key: o + "-" + n.length,
                            style: e.css ? r : null,
                            class: e.columnClass,
                            attrs: e.columnAttr
                        }, i)
                    }),
                    s = {
                        display: ["-webkit-box", "-ms-flexbox", "flex"],
                        marginLeft: "-" + i
                    };
                return t(this.tag, this.css ? {
                    style: s
                } : null, o)
            }
        },
        n = function() {};
    return n.install = function(t, i) {
        n.installed || (i && i.name ? t.component(i.name, e) : t.component("masonry", e))
    }, "undefined" != typeof window && window.Vue && window.Vue.use(n), n
});;
Vue.component('product-buy-bar', {
    name: 'BuyBar',
    delimiters: ['%%', '%%'],
    mixins: [],
    props: {
        product: {
            type: Object,
            required: true
        },
        productName: {
            type: String,
            required: true
        },
        langBuy: {
            type: String,
            required: true
        },
        langBuyPack: {
            type: String,
            required: true
        },
        langPreorder: {
            type: String,
            required: true
        },
        langDownload: {
            type: String,
            required: true
        }
    },
    data() {
        return {
            selectedDlcs: [],
            scrollTimeout: null,
            $element: null,
            cartUrl: window.cart_url
        }
    },
    computed: {
        totalPrice() {
            if (0 === this.selectedDlcs.length && this.product.is_free_to_play) {
                return null;
            }
            let price = parseFloat(this.product.price);
            if (this.selectedDlcs.length > 0) {
                if (!this.product.has_stock) {
                    price = 0;
                }
                for (let dlc of this.selectedDlcs) {
                    price += parseFloat(dlc.price);
                }
            } else if (!this.product.has_stock) {
                return null;
            }
            return parseFloat(price).toFixed(2);
        }, totalPriceFormatted() {
            const price = this.totalPrice;
            if (null === price) {
                return '';
            }
            return this.$options.filters.currency_format(this.totalPrice);
        }, totalRetailPrice() {
            let price = parseFloat(this.product.retail);
            if (this.selectedDlcs.length > 0) {
                if (!this.product.has_stock) {
                    price = 0;
                }
                for (let dlc of this.selectedDlcs) {
                    price += parseFloat(dlc.retail);
                }
            } else if (!this.product.has_stock) {
                return null;
            }
            if (this.totalPrice >= price) {
                return null;
            }
            return price;
        }, totalRetailPriceFormatted() {
            const price = this.totalRetailPrice;
            if (null === price) {
                return '';
            }
            return sprintf(this.product.retail_currency_format, price);
        }, checkoutUrl() {
            let url = this.cartUrl;
            let productIds = [this.product.prod_id];
            if (this.selectedDlcs.length > 0) {
                let i = 0;
                if (this.product.is_free_to_play) {
                    url = this.selectedDlcs[0].payment_url;
                    if (this.selectedDlcs.length === 1) {
                        return url;
                    }
                    i = 1;
                }
                for (i; i < this.selectedDlcs.length; i++) {
                    productIds.push(this.selectedDlcs[i].prod_id);
                }
            }
            url += '?add=' + productIds.join(',');
            return url;
        }, title() {
            let title = this.productName;
            if (this.selectedDlcs.length > 0) {
                if (!this.product.has_stock) {
                    title = '';
                } else {
                    title += ' + ';
                }
                title += sprintf('%d DLC%s', this.selectedDlcs.length, this.selectedDlcs.length > 1 ? 's' : '');
            }
            return title;
        }, canShowFreeToPlay() {
            return this.product.is_free_to_play && this.selectedDlcs.length === 0;
        }, buyButtonLabel() {
            if (this.selectedDlcs.length > 0) {
                if (this.selectedDlcs.length === 1 && (this.product.is_free_to_play || !this.product.has_stock)) {
                    return this.langBuy;
                }
                return this.langBuyPack;
            }
            if (this.product.preorder) {
                return this.langPreorder;
            }
            if (this.product.is_free_to_play) {
                return this.langDownload;
            }
            return this.langBuy;
        }
    },
    methods: {
        addDlc(productId) {
            if (!(productId in this.product.dlcs)) {
                return false;
            }
            const index = this.selectedDlcs.findIndex(function(dlc) {
                return dlc.prod_id == productId;
            });
            if (-1 !== index) {
                return;
            }
            this.selectedDlcs.push(this.product.dlcs[productId]);
            this.pulse();
        }, removeDlc(productId) {
            if (!(productId in this.product.dlcs)) {
                return false;
            }
            const index = this.selectedDlcs.findIndex(function(dlc) {
                return dlc.prod_id == productId;
            });
            if (-1 === index) {
                return;
            }
            this.selectedDlcs.splice(index, 1);
            this.pulse();
        }, pulse() {
            $(this.$refs.amountContainer).pulse({
                times: 3,
                duration: 200
            });
        }
    },
    mounted() {
        const self = this;
        $(function() {
            self.$element = $(self.$el);
            triggerBuyBar = function() {
                if (!$('.data').isInViewport()) {
                    self.$element.addClass('visible');
                    $('body').addClass('sticky-buy-visible');
                } else {
                    self.$element.removeClass('visible');
                    $('body').removeClass('sticky-buy-visible');
                }
            }
            $(window).scroll(function() {
                if (null !== self.scrollTimeout) {
                    clearTimeout(self.scrollTimeout);
                    self.scrollTimeout = null;
                }
                self.scrollTimeout = setTimeout(function() {
                    triggerBuyBar();
                }, 10);
            });
            triggerBuyBar();
        });
    }
});;
Vue.component('product-review-write', {
    name: 'ReviewWrite',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.product_reviews],
    props: {
        product: {
            type: Object,
            required: true
        }
    },
    data() {
        return {
            review: {
                id: null,
                is_positive: null,
                review: null,
                review_goods: new Array(3),
                review_bads: new Array(3)
            },
            form: {
                note: null,
                canSubmit: false
            }
        }
    },
    watch: {
        review: {
            deep: true,
            handler() {
                this.form.canSubmit = this.isNoteFilled;
            }
        },
        'review.review': function(newValue) {
            this.review.review = this.computeReviewDescription(newValue);
        },
        'review.is_positive': function() {
            if (true === this.review.is_positive) {
                this.form.note = 100;
            } else if (false === this.review.is_positive) {
                this.form.note = 20;
            } else {
                this.form.note = null;
            }
        }
    },
    computed: {
        text: {
            get() {
                return this.htmlToText(this.review.review);
            }, set(newValue) {
                this.review.review = newValue;
            }
        },
        isNoteFilled() {
            return null !== this.review.is_positive;
        },
        isNoticeDisplayed() {
            return this.isNoteFilled && (null === this.review.review || 0 === this.review.review.length);
        }
    },
    methods: {
        submit() {
            if (!this.isNoteFilled) {
                $('.review-grade-mandatory').pulse({
                    times: 3,
                    duration: 200
                });
            }
            if (!this.form.canSubmit) {
                return false;
            }
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: $(this.$refs.form).serialize(),
                dataType: 'json'
            }).done(function(data) {
                if (data.success) {
                    window.location.href = window.location.href.replace(/\#.*/, '');
                    return false;
                } else {
                    alert(data.error);
                }
            });
        }
    },
    mounted() {
        const searchParams = new URLSearchParams(window.location.search);
        if (searchParams.has('isReviewPositive')) {
            this.review.is_positive = 1 === parseInt(searchParams.get('isReviewPositive'));
        }
        if (null !== window.userReview) {
            Vue.set(this, 'review', window.userReview);
            for (let name of['review_goods', 'review_bads']) {
                if (this.review[name].length > 3) {
                    this.review[name] = this.review[name].slice(0, 3);
                } else if (this.review[name].length < 3) {
                    for (let i = this.review[name].length; i < 3; i++) {
                        this.review[name].push('');
                    }
                }
            }
        }
    }
});;
Vue.component('product-review-new', {
    name: 'ReviewNew',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid, Mixins.product_reviews],
    props: {
        product: {
            type: Object,
            required: true
        }
    },
    data() {
        return {
            isPositive: null,
            description: null,
            positiveReviews: new Array(3),
            negativeReviews: new Array(3),
            note: null,
            isCollapsed: true,
            isCollapsing: false
        }
    },
    watch: {
        'description': function(newValue) {
            this.description = this.computeReviewDescription(newValue);
        }
    },
    computed: {
        text: {
            get() {
                return this.htmlToText(this.description);
            }, set(newValue) {
                this.description = newValue;
            }
        }
    },
    methods: {
        submit() {
            if (null === this.isPositive) {
                $('.recommendation').pulse({
                    times: 3,
                    duration: 200
                });
                return false;
            }
            let postData = {
                usid: this.getUsid(),
                action2: 'submit_review',
                prod_id: this.product.prod_id,
                note_global: this.isPositive ? 100 : 20,
                review: this.description,
                review_goods: this.positiveReviews,
                review_bads: this.negativeReviews
            };
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: postData,
                dataType: 'JSON'
            }).done(function(data) {
                if (data.success) {
                    window.location.href = window.location.href.replace(/\#.*/, '');
                    return false;
                } else {
                    alert(data.error);
                }
            });
        }, setIsPositive(isPositive) {
            this.isPositive = isPositive;
        }, toggleCollapse() {
            if (this.isCollapsing) {
                return false;
            }
            this.isCollapsing = true;
            this.isCollapsed = !this.isCollapsed;
            let collapsedProductIds = JSON.parse($.cookie('user_review_collapsed_product_ids'));
            if (this.isCollapsed && null !== collapsedProductIds && collapsedProductIds.includes(this.product.prod_id)) {
                let index = collapsedProductIds.indexOf(this.product.prod_id);
                collapsedProductIds.splice(index, 1);
            } else {
                if (null === collapsedProductIds) {
                    collapsedProductIds = [this.product.prod_id];
                } else if (!collapsedProductIds.includes(this.product.prod_id)) {
                    collapsedProductIds.push(this.product.prod_id);
                }
            }
            $.cookie('user_review_collapsed_product_ids', collapsedProductIds.length > 0 ? JSON.stringify(collapsedProductIds) : null, {
                path: '/'
            });
            this.isCollapsing = false;
        }
    },
    created() {
        let collapsedProductIds = JSON.parse($.cookie('user_review_collapsed_product_ids'));
        if (null !== collapsedProductIds && collapsedProductIds.includes(this.product.prod_id)) {
            this.isCollapsed = false;
        }
    }
});;
Vue.component('product-reviews', {
    name: 'Reviews',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid, Mixins.user],
    props: {
        product: {
            type: Object,
            required: true
        },
        hasAlreadyReviewed: {
            type: Boolean,
            required: true
        },
        batchSize: {
            type: Number,
            required: true
        },
        bestReviewsMinCount: {
            type: Number,
            required: true
        },
        bestReviewsMaxCount: {
            type: Number,
            required: true
        },
        minCountRecentReviewBlockWithBestBlock: {
            type: Number,
            required: true
        },
        maxCountRecentReviewBlockWithBestBlock: {
            type: Number,
            required: true
        },
        countRecentReviewBlockWhenNoBest: {
            type: Number,
            required: true
        }
    },
    data() {
        return {
            reviews: [],
            hasReviewed: this.hasAlreadyReviewed,
            isLoading: false,
            pagination: {
                page: 1,
                canLoadMore: true,
                currentLangPageNumber: 1,
                globalLangPageNumber: 1
            },
            filters: {
                isGlobal: window.isReviewsGlobal
            },
            initialReviewLastIndex: 0,
            canShowLoadedReviews: false,
            isMounted: false,
            fullRowsDisplaySize: 3,
            initialOffset: 0
        }
    },
    computed: {
        isEmpty() {
            return Object.keys(this.reviews).length === 0 || (this.reviews.best.length === 0 && this.reviews.recent.length === 0);
        }, count() {
            if (!this.canShowLoadedReviews && 'undefined' !== typeof this.recentReviews && this.recentReviews.length !== this.initialRecentReviews.length) {
                return this.initialRecentReviews.length;
            }
            return Object.keys(this.reviews).length === 0 ? 0 : this.reviews.best.length + this.reviews.recent.length;
        }, hasMoreReviews() {
            if (!this.pagination.canLoadMore) {
                return false;
            }
            return this.count > 0 && this.count < this.maxReviews;
        }, maxReviews() {
            return this.filters.isGlobal || !this.product.reviews.stats.count_by_languages ? this.product.reviews.stats.nb : this.product.reviews.stats.count_by_languages[window.user.lang] ? ? 0;
        }, bestReviews() {
            return this.reviews.best;
        }, canShowBestBlock() {
            return this.bestReviews.length >= this.bestReviewsMinCount && this.reviews.recent.length >= this.minCountRecentReviewBlockWithBestBlock;
        }, recentReviews() {
            if (this.canShowBestBlock) {
                return this.reviews.recent;
            }
            return [...this.reviews.recent, ...this.bestReviews].sort((a, b) => b.id - a.id);
        }, initialRecentReviews() {
            this.initialReviewLastIndex = this.canShowBestBlock ? this.batchSize - this.maxCountRecentReviewBlockWithBestBlock : this.batchSize;
            return this.recentReviews.slice(0, this.initialReviewLastIndex);
        }, loadedRecentReviews() {
            const totalAvailable = Math.min(this.recentReviews.length, this.count);
            const fullRows = Math.floor(totalAvailable / this.fullRowsDisplaySize);
            let sliceLimit = fullRows * this.fullRowsDisplaySize;
            if (!this.pagination.canLoadMore) {
                sliceLimit = totalAvailable;
            }
            return this.recentReviews.slice(this.initialReviewLastIndex, sliceLimit);
        }, currentLangLoadedReviewsCount() {
            return this.product.reviews.recent.length + this.product.reviews.best.length;
        }, canShowNoReviewInCurrentLangMessage() {
            return this.currentLangLoadedReviewsCount === 0 && this.currentLangLoadedReviewsCount < this.product.reviews.stats.nb && !this.filters.isGlobal;
        }, canShowToggleLanguage() {
            return this.product.reviews.stats.has_multiple_languages_reviews || this.currentLangLoadedReviewsCount < this.product.reviews.stats.nb;
        }
    },
    methods: {
        isOwn(review) {
            return window.user.isAuthenticated && window.user.id === review.author.user_id;
        }, vote(review, isPositive) {
            if (!this.getLoggedUser().isAuthenticated || 'hasVotedPositively' in review || this.isOwn(review)) {
                return false;
            }
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: {
                    action2: 'review_vote',
                    review_id: review.id,
                    vote: isPositive ? 'up' : 'down',
                    usid: this.getUsid()
                },
                dataType: 'json'
            }).done(function(data) {
                if (data.success) {
                    if (isPositive) {
                        Vue.set(review, 'votes_up_count', review.votes_up_count + 1);
                    } else {
                        Vue.set(review, 'votes_down_count', review.votes_down_count + 1);
                    }
                    Vue.set(review, 'hasVotedPositively', isPositive);
                }
            });
        }, openReviewModal() {
            $.fancybox.open({
                src: '#write-review-form',
                animationDuration: 0,
                touch: false,
                autoFocus: false
            });
        }, getPagination(canReset = false) {
            if (canReset) {
                this.pagination.page = 1;
                return 1;
            }
            if (this.filters.isGlobal) {
                this.pagination.globalLangPageNumber += 1;
                return this.pagination.globalLangPageNumber;
            } else {
                this.pagination.currentLangPageNumber += 1;
                return this.pagination.currentLangPageNumber;
            }
        }, loadMore(canReset = false, isFiltered = false) {
            if ((!this.hasMoreReviews || this.isLoading) && !isFiltered) {
                return false;
            }
            this.isLoading = true;
            let data = {
                action2: 'review_load_more',
                page: this.getPagination(canReset),
                initialOffset: this.initialOffset
            };
            if (this.canShowBestBlock) {
                data.excludedReviewsIds = this.product.reviews.best.map(review => review.id);
            }
            $.ajax({
                type: 'POST',
                url: window.location.href,
                data: data,
                dataType: 'json',
                success: (data) => {
                    if (canReset) {
                        Vue.set(this, 'reviews', data.reviews);
                    } else {
                        for (let item of data.reviews) {
                            this.reviews.recent.push(item);
                        }
                    }
                    if (!canReset) {
                        this.pagination.page = this.filters.isGlobal ? this.pagination.globalLangPageNumber : this.pagination.currentLangPageNumber;
                    }
                    if (data.reviews.length < this.batchSize) {
                        this.pagination.canLoadMore = false;
                    }
                    if (!this.canShowLoadedReviews && !this.isEmpty) {
                        this.canShowLoadedReviews = true;
                    }
                    this.$nextTick(() => {
                        if (this.reviews.length > 0) {
                            this.$refs['masonry'].reCalculate();
                        }
                        this.readMoreToggle();
                    });
                }
            }).done(() => {
                this.isLoading = false;
            });
        }, readMoreToggle() {
            const $review = $('.reducer');
            const $showReview = $('.show-review');
            let reviewHeight = 310;
            if (window.innerWidth < 500) {
                reviewHeight = 169;
            }
            $review.each(function() {
                const $this = $(this);
                if ($this.height() > reviewHeight) {
                    $this.addClass('readmore high');
                }
            });
            $showReview.click(function() {
                const $this = $(this);
                const $reviewParent = $this.closest('.reducer');
                $reviewParent.toggleClass('readmore');
                return false;
            });
        }, remove(review) {
            $.ajax({
                url: window.location.href,
                data: {
                    action2: 'delete_review_admin',
                    review_id: review.id,
                    usid: this.getUsid()
                },
                type: 'POST',
                dataType: 'json'
            }).done(function(data) {
                if (data.success) {
                    review.id = null;
                }
            });
        }, toggleAllLanguages() {
            this.setReviews();
            this.pagination.canLoadMore = this.count > 0 && this.count < this.maxReviews;
            $.cookie('is_reviews_global', this.filters.isGlobal ? 1 : 0, {
                path: '/',
                expires: 365
            });
            setTimeout(() => {
                this.readMoreToggle();
            }, 0);
        }, setReviews() {
            let reviews = this.product.reviews;
            if (this.filters.isGlobal) {
                reviews = this.product.reviews_global;
            }
            this.reviews = reviews;
        }
    },
    created() {
        setTimeout(() => {
            this.readMoreToggle();
        }, 0);
    },
    mounted() {
        this.setReviews();
        this.initialOffset = this.recentReviews.length;
        if ('#write-review' === window.location.hash) {
            if (document.getElementById('write-review-form')) {
                this.openReviewModal();
            } else {
                $('#ig-product-reviews .button').pulse({
                    duration: 200,
                    times: 3
                });
                window.scrollTo({
                    top: this.$el.offsetTop,
                    behavior: 'smooth'
                });
            }
        }
        this.isMounted = true;
    }
});;
Vue.component('product-comments', {
    name: 'Comments',
    delimiters: ['%%', '%%'],
    mixins: [],
    props: {
        commentData: {
            type: Object,
            required: true
        },
        productId: {
            type: Number,
            required: true
        },
        lang: {
            type: String,
            required: true
        }
    },
    data() {
        return {
            commentCount: this.commentData.stats.nb,
            allComments: this.commentData.items,
            page: 1,
            perPage: 6
        }
    },
    computed: {
        comments() {
            return this.allComments.slice((this.page - 1) * this.perPage, this.page * this.perPage);
        }, maxPage() {
            return Math.ceil(this.commentCount / this.perPage);
        }, canShowPreviousButton() {
            return this.page > 1;
        }, canShowNextButton() {
            return this.page < this.maxPage;
        }
    },
    methods: {
        previous() {
            if (!this.canShowPreviousButton) {
                return false;
            }
            const self = this;
            this.send(this.page - 1, function() {
                self.page--;
            });
        }, next() {
            if (!this.canShowNextButton) {
                return false;
            }
            const self = this;
            this.send(this.page + 1, function() {
                self.page++;
            });
        }, send(newPage, callback = null) {
            const self = this,
                offset = (newPage - 1) * this.perPage;
            if (this.allComments.length > offset) {
                if (null !== callback) {
                    callback();
                }
                return;
            }
            $.ajax({
                data: {
                    action: 'product',
                    action2: 'productFeedback',
                    start: offset,
                    lang: this.lang,
                    prod_id: this.productId
                },
                type: 'POST',
                dataType: 'json',
                success: function(data) {
                    self.allComments = self.allComments.concat(data.comments);
                    if (null !== callback) {
                        callback();
                    }
                }
            });
        }, remove(id) {
            const index = this.allComments.findIndex(function(comment) {
                    return comment.id === id;
                }),
                self = this,
                offset = (this.page - 1) * this.perPage;
            if (-1 === index) {
                return false;
            }
            $.ajax({
                url: window.location.href,
                data: {
                    action2: 'delete_feedback_admin',
                    feedback_id: id,
                    offset: offset,
                    usid: $('meta[name=ig-usid]').attr('content')
                },
                type: 'POST',
                dataType: 'json'
            }).done(function(data) {
                if (data.success) {
                    if (data.comments.items.length === 0 && self.canShowPreviousButton) {
                        self.previous();
                    }
                    const newComments = self.allComments.slice(0, offset).concat(data.comments.items);
                    Vue.set(self, 'allComments', newComments);
                    self.commentCount = data.comments.stats.nb;
                }
            });
        }
    }
});
Vue.component('product-friends', {
    delimiters: ['%%', '%%'],
    data() {
        return {
            userFriends: window.user_friends,
            page: 1,
            perPage: 8
        }
    },
    computed: {
        friends() {
            return this.userFriends.slice((this.page - 1) * this.perPage, this.page * this.perPage);
        }, maxPage() {
            return Math.ceil(this.userFriends.length / this.perPage);
        }, canShowPreviousPage() {
            return this.page > 1;
        }, canShowNextPage() {
            return this.page < this.maxPage;
        }
    },
    methods: {
        previous() {
            if (!this.canShowPreviousPage) {
                return false;
            }
            this.page--;
        }, next() {
            if (!this.canShowNextPage) {
                return false;
            }
            this.page++;
        }
    }
});
window.productAboutModal = null;
$(function() {
    window.productAboutModal = new Vue({
        el: '#product-about-modal',
        name: 'ProductAboutModal',
        delimiters: ['%%', '%%'],
        data() {
            return {
                letters: [],
                activeLetter: null,
                countries: [],
                countriesByLetter: {},
                isWorldwide: false,
                worldwideToken: window.countryWorldwide || 'worldwide',
                searchQuery: ''
            };
        },
        mounted() {
            this.indexCountries();
        },
        methods: {
            normalizeCountries(data) {
                if (!data) {
                    return [];
                }
                if (Array.isArray(data)) {
                    return data;
                }
                if (typeof data === 'object') {
                    const values = Object.values(data);
                    if (values.length && typeof values[0] === 'string') {
                        return values;
                    }
                    if (values.length && Array.isArray(values[0])) {
                        return values.reduce((acc, arr) => acc.concat(arr), []);
                    }
                }
                return [];
            }, buildMapByLetter(list) {
                const map = {};
                list.forEach((name) => {
                    if (!name) {
                        return;
                    }
                    const firstLetter = String(name).trim().charAt(0).toLowerCase();
                    if (!firstLetter) {
                        return;
                    }
                    if (!map[firstLetter]) {
                        map[firstLetter] = [];
                    }
                    map[firstLetter].push(name);
                });
                Object.keys(map).forEach((k) => {
                    map[k].sort((a, b) => a.localeCompare(b));
                });
                return map;
            }, indexCountries() {
                const source = window.countriesAvailability || [];
                const list = this.normalizeCountries(source);
                const token = String(this.worldwideToken).toLowerCase();
                const isWorldwide = [String(list[0]).toLowerCase()].includes(token);
                if (isWorldwide) {
                    this.isWorldwide = true;
                    this.countriesByLetter = {};
                    this.letters = [];
                    this.activeLetter = null;
                    this.countries = [];
                    return;
                }
                const map = this.buildMapByLetter(list);
                this.countriesByLetter = map;
                this.letters = Object.keys(map).sort();
                this.showAllCountries();
            }, reset() {
                this.showAllCountries();
            }, openCountrySelector() {
                $.fancybox.close();
                window.openLanguagesFooter();
            }, setActiveLetter(letter) {
                if (this.activeLetter === letter) {
                    this.showAllCountries();
                    return;
                }
                this.searchQuery = '';
                this.activeLetter = letter;
                const letterLowerCase = String(letter).toLowerCase();
                this.countries = this.countriesByLetter[letterLowerCase] || [];
            }, showAllCountries() {
                this.searchQuery = '';
                this.activeLetter = null;
                this.countries = [];
            }, onSearch() {
                const query = String(this.searchQuery || '').trim().toLowerCase();
                if (!query) {
                    this.showAllCountries();
                    return;
                }
                const letter = query.charAt(0);
                const list = this.countriesByLetter[letter] || [];
                this.activeLetter = letter;
                this.countries = list.filter((name) => String(name).toLowerCase().includes(query));
            }
        }
    });
});;
window.app = null;
$(function() {
    window.app = new Vue({
        el: '#product-app',
        name: 'Product',
        delimiters: ['%%', '%%'],
        mixins: [Mixins.copy],
        data() {
            return {
                product: window.productModel,
                lang: window.user.lang,
                ageRatingsByCountry: window.productAgeRatingsByCountry,
                userRegion: $.cookie('user_region'),
                geoipCountryCode: $('meta[name=ig-usid]').length ? window.user.countryCode : null,
            }
        },
        computed: {
            ageRating() {
                const countryCode = (this.userRegion || this.geoipCountryCode || '').toUpperCase();
                return this.ageRatingsByCountry[countryCode] || null;
            },
        },
        methods: {
            copyLink(event) {
                const $target = $(event.target).closest('a');
                const $text = $target.find('span');
                this.copyPaste($target.attr('href'));
                const originalText = $text.text();
                $text.text('Copied!');
                setTimeout(function() {
                    $text.text(originalText)
                }, 2000);
            }, openProductAbout() {
                $.fancybox.open({
                    src: '#product-about-modal',
                    baseClass: 'fancybox-popin fancybox-countries-checker',
                    animationDuration: 0,
                    touch: false,
                    autoFocus: false,
                    hash: false,
                    afterClose: () => {
                        window.productAboutModal.reset();
                    }
                });
            }, openLanguagesModal() {
                $.fancybox.open({
                    src: '#product-languages-modal',
                    baseClass: 'fancybox-popin fancybox-languages',
                    animationDuration: 0,
                    touch: false,
                    autoFocus: false,
                    hash: false,
                    afterLoad: () => {
                        document.body.classList.remove('fancybox-active');
                    }
                });
            }
        },
        mounted() {
            document.addEventListener('getDataLayer', () => {
                this.geoipCountryCode = window.user.countryCode;
            });
            if ('#live' === window.location.hash) {
                window.scrollTo({
                    top: document.getElementById('ig-product-live').offsetTop + 100,
                    behavior: 'smooth'
                });
            }
        }
    });
});;
$(function() {
    $('.edition-view-more').click(function() {
        $('.editions').addClass('expanded');
        $('.edition-listing ul').addClass('unrolled');
        $('.edition-view-more').hide();
    });
    $(window).scroll(function() {
        if ($(window).scrollTop() + $(window).height() == $(document).height()) {
            $(".bubble").fadeOut();
        }
    });
    const $similarProducts = $('.editions .item');
    const screenWidth = (screen.width / 2) - 125;
    const $similarContainer = $('.similar');
    if ($similarContainer.length > 0 && screen.width < 500) {
        if ($similarProducts.hasClass('similar')) {
            $('.editions .listing-slider').animate({
                scrollLeft: $similarContainer.offset().left - screenWidth
            }, 0);
        }
    }
    if ($('.friends .item').length > 9) {
        const $friends = $('.friends');
        $friends.addClass('in');
        $friends.find('.item').slice(9).addClass('remove');
        $friends.find('.viewmore').on('click', function() {
            $friends.find('.item').slice(9).toggleClass('remove');
        });
    }

    function getMainProductTrackingInfos() {
        let $product = $('[itemtype*="schema.org/Product"]');
        return {
            'name': $product.find('meta[itemprop=name]').attr('content'),
            'id': $product.find('meta[itemprop=sku]').attr('content'),
            'price': $product.find('meta[itemprop=price]').data('price-eur'),
            'price_currency': $product.find('meta[itemprop=price]').attr('content'),
            'category': $product.find('meta[itemprop=category]').data('platform'),
            'quantity': 1
        };
    }
    $('.addtocart').click(function() {
        const $this = $(this);
        let productId;
        let extraTracking = null;
        if ($this.data('gift-card-product-id')) {
            const trackingId = $this.data('tracking-id');
            productId = $this.data('gift-card-product-id');
            extraTracking = {
                item_list_name: trackingId,
                item_list_id: trackingId
            };
        } else if ($this.data('dlc') == 1) {
            productId = $this.closest('div.dlc.item').data('prodid');
        } else if ($this.data('edition') == 1) {
            productId = $this.closest('div.edition-detail.item').data('prodid');
        } else {
            productId = getMainProductTrackingInfos().id;
        }
        if (!window.cart_app.isLoading) {
            toggleLoaderIcon($this, true);
        }
        window.cart_app.add(productId, false, function() {
            toggleLoaderIcon($this, false);
            setTimeout(function() {
                window.cart_app.isLoading = false;
            }, 500);
        }, null, extraTracking);
        return false;
    });
    $('.stock-notification-button').submit(function() {
        const $this = $(this);
        const $container = $('.notifstock');
        let isUnsubscribing = $container.hasClass('alreadyok');
        let isProductPreorder = $this.data('is-product-preorder');
        $.ajax({
            type: 'POST',
            url: $this.attr('action'),
            data: {
                action2: $this.find('input[name="action2"]').val(),
                isProductPreorder: isProductPreorder,
                usid: $('meta[name=ig-usid]').attr('content')
            }
        }).done((data) => {
            if (data.success) {
                if (isUnsubscribing) {
                    $container.removeClass('alreadyok');
                    $this.html(`<input
type="hidden"
name="action2"
value="subscribeProductEmail"/><input
type="submit"
class="button"
value="${ data.message }"/>`);
                } else {
                    $container.addClass('alreadyok');
                    $this.html(`<span class="will-be-notified">${data.message}</span><input
type="hidden"
name="action2"
value="unsubscribeProductEmail"/>`);
                }
            }
        })
        return false;
    });
    $('.notifstock').on('click', function(event) {
        if ($(this).hasClass('alreadyok')) {
            event.stopPropagation();
            $('.stock-notification-button').submit();
        }
    });
    $('.moretags').click(function(e) {
        e.preventDefault();
        $(this).closest('.tags-container').toggleClass('showall');
    });
    if ($('.listing-news').length > 0) {
        $('.tag-time').each(function() {
            let timestamp = $(this).data('time');
            $(this).text(moment(timestamp * 1000).fromNow());
        });
    }

    function getShareUrl() {
        const url = new URL(window.location.href);
        url.searchParams.delete('utm_source');
        url.searchParams.delete('utm_medium');
        url.searchParams.delete('utm_campaign');
        url.searchParams.delete('utm_content');
        url.searchParams.delete('utm_term');
        url.searchParams.set('utm_source', 'website');
        url.searchParams.set('utm_medium', 'share');
        url.searchParams.set('utm_campaign', 'product_share');
        return url.toString();
    }
    $('#product-share').click(function() {
        const title = $(this)[0].title;
        const url = getShareUrl();
        if (navigator.canShare) {
            navigator.share({
                title: title,
                url: url
            });
        } else {
            if (window.isUAG && !window.isIOS) {
                postMessageToAppHandler({
                    type: 'native_share',
                    data: {
                        title: title,
                        url: url
                    }
                });
                return;
            }
            const $productShareCopied = $('#product-share-copied');
            navigator.clipboard.writeText(url);
            $productShareCopied.addClass('copied');
            setTimeout(() => {
                $productShareCopied.removeClass('copied');
            }, 3000);
        }
    });
    $('.show-more-description').click(function() {
        const $description = $('.description');
        $description.addClass('expanded');
        window.scrollTo({
            top: $description.offset().top - 170,
            behavior: 'smooth'
        });
    });
    $('.show-more-reviews').click(function() {
        window.scrollTo({
            top: $('.reviews-container').offset().top - 170,
            behavior: 'smooth'
        });
    });
    const $description = $('.description');
    if ($description.height() > 300) {
        $description.removeClass('expand-loading');
        $description.addClass('expandable');
    }
    $('.button-expand, .expander-click').click(function() {
        const $this = $(this);
        const $expand = $(this).closest('.expandable');
        $expand.toggleClass('expanded');
        if (!$expand.hasClass('expanded')) {
            window.scrollTo({
                top: $expand.offset().top - 170,
                behavior: 'smooth'
            });
        }
        return false;
    });
    $('.addwishlist').click(function() {
        const $this = $(this);
        if (!window.user.isAuthenticated) {
            showRegister(function(data) {
                $.ajax({
                    type: 'POST',
                    url: window.location.href,
                    data: {
                        action2: 'addToWishlist',
                        prod_id: $this.data('prodid'),
                        usid: data.usid,
                        dataType: 'JSON'
                    }
                }).done(function() {
                    window.location.reload();
                })
            });
            return false;
        }
        const action = $this.hasClass('selected') ? 'removeFromWishlist' : 'addToWishlist';
        $.ajax({
            type: 'POST',
            url: window.location.href,
            data: {
                action2: action,
                prod_id: $this.data('prodid'),
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json'
        }).done(function(data) {
            if (data.error) {
                alert(data.error);
                return false;
            } else if (action == 'addToWishlist') {
                $this.addClass('selected').attr('data-hint', $this.data('text-remove'));
                if (typeof data.appReviewEventType !== 'undefined' && data.appReviewEventType !== '') {
                    postMessageToAppHandler({
                        'type': 'ask_review',
                        'data': {
                            'event_type_identifier': data.appReviewEventType
                        }
                    });
                }
                if (window.dataLayer && data.tracking_product) {
                    window.dataLayer.push({
                        'event': 'eeAddToWishlist',
                        'ecommerce': {
                            'items': [data.tracking_product],
                            'totalCurrencyValue': data.tracking_product.price
                        }
                    });
                }
            } else {
                $this.removeClass('selected').attr('data-hint', $this.data('text-add'));
                if (window.dataLayer) {
                    window.dataLayer.push({
                        'event': 'GAEvent',
                        'dlEventCategory': 'Product',
                        'dlEventAction': 'Remove from Wishlist',
                        'dlEventLabel': $this.data('prodid')
                    });
                }
            }
            $('.wishlist-count').text(data.wishlistNb);
        });
        return false;
    });
    $('input[name=show_regions]').change(function() {
        if ($(this).is(':checked')) {
            $.cookie('products_display_all_regions', 1, {
                path: '/',
                expires: 365
            });
        } else {
            $.cookie('products_display_all_regions', null, {
                path: '/'
            });
        }
        window.location.reload();
    });
    $('.product-activation-link').on('click', function(e) {
        e.preventDefault();
        const url = new URL($(e.target).attr('href'), window.location.origin);
        let tutorialUrl = url.pathname + '?modal=true';
        if (url.hash) {
            tutorialUrl += '&type=' + url.hash.replace('#', '');
        }
        $.fancybox.open({
            src: tutorialUrl,
            type: 'ajax',
            baseClass: 'fancybox-tutorials',
            animationDuration: 0,
            touch: false,
            autoFocus: false
        });
    });
    $('select.nice').niceSelect();
    const $niceSelect = $('.nice-select');
    const $choiceSelect = $('.choices');
    const count = $niceSelect.length;
    if (count === 1) {
        $choiceSelect.addClass('one');
    } else if (count === 2) {
        $choiceSelect.addClass('two');
    } else if (count === 3) {
        $choiceSelect.addClass('three');
    } else if (count === 4) {
        $choiceSelect.addClass('four');
    }
    $niceSelect.each(function() {
        if ($(this).find('li').length == 1) {
            $(this).addClass('single');
        }
    });
    $('.other-products-choices').change(function() {
        const $this = $(this),
            $option = $this.find('option[value="' + $this.val() + '"]');
        window.location = $option.data('href');
    });
    $(document).on('click', '[data-fancybox="gallery"]', function(event) {
        event.preventDefault();
        const $gallery = $('[data-fancybox="gallery"]');
        $.fancybox.open($gallery, {
            loop: true,
            arrows: false,
            infobar: false,
            buttons: ['fullScreen', 'close', ],
            animationDuration: 0,
            thumbs: {
                autoStart: true,
                axis: 'x'
            },
            baseClass: 'fancybox-images',
            slideClass: 'fancybox-image-container',
        }, $gallery.index(this));
    });

    function toggleLoaderIcon($this, isLoaderHidden) {
        let buyButtonIcon = $this.find('.icon-s');
        if (isLoaderHidden !== buyButtonIcon.hasClass('icon-loading')) {
            buyButtonIcon.toggleClass('icon-loading');
        }
    }
    const $specsTabList = $('.ig-tabs li');
    const $specsBlocks = $('.hardspecs-container .specs-os');
    $specsTabList.on('click', function() {
        const $this = $(this);
        const $target = $this.data('target');
        $specsTabList.removeClass('selected');
        $this.addClass('selected');
        $specsBlocks.removeClass('active');
        $($target).addClass('active');
    })
});
