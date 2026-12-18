$(function() {
    window.cartpage_app = new Vue({
        name: 'CartPage',
        el: '#cartpage-app',
        delimiters: ['%%', '%%'],
        mixins: [Mixins.product],
        data() {
            return {
                wishlistItems: window.cart.wishlist,
                recommendedItems: window.cart.recommended,
                canGoToPayment: true,
                currencies: window.currencies
            }
        },
        computed: {
            discountSummaryFormatted() {
                let discount = window.cart_app.totalCartRetailPriceInCurrency - window.cart_app.currentCartPriceInCurrency;
                return this.$options.filters.currency_format(-discount);
            }, currentCartPriceInCurrencyFormatted() {
                return this.$options.filters.currency_format(window.cart_app.currentCartPriceInCurrency);
            }, totalCartRetailPriceInCurrencyFormatted() {
                return this.$options.filters.currency_format(window.cart_app.totalCartRetailPriceInCurrency);
            }, items: {get: () => {
                    return window.cart_app.items ? ? window.cart.items;
                },
                set: (value) => {
                    window.cart_app.items = value;
                }
            }, canDisplayOfficialPriceAndReduction() {
                return parseFloat(cart_app.totalCartRetailPriceInCurrency) > parseFloat(window.cart_app.currentCartPriceInCurrency);
            }
        },
        methods: {
            deleteItem(item) {
                window.cart_app.updatePanelItemQuantity(item, 0);
                if (item.isFromRecommended) {
                    this.recommendedItems.push(this._ensureValidProduct(item));
                }
            }, updateItemQuantity(item, quantity = null, event = null) {
                window.cart_app.updatePanelItemQuantity(item, quantity, event);
            }, addRelatedItemToCart(item, isWishlist) {
                const trackingExtra = !isWishlist ? {
                    item_list_name: 'cart_page_recommended',
                    item_list_id: 'cart_page_recommended'
                } : {};
                window.cart_app.add(item.prod_id, isWishlist, (data) => {
                    if (data.success) {
                        if (isWishlist) {
                            this.wishlistItems = this.wishlistItems.filter(x => x.prod_id !== item.prod_id);
                        } else {
                            this.recommendedItems = this.recommendedItems.filter(x => x.prod_id !== item.prod_id);
                            data.item.isFromRecommended = true;
                            window.dataLayer.push({
                                'event': 'GAEvent',
                                'dlEventCategory': 'Recommendation',
                                'dlEventAction': 'Add to Cart',
                                'dlEventLabel': item.prod_id + '_cart_page'
                            });
                        }
                        window.cart_app.isLoading = false;
                    }
                }, null, trackingExtra);
            }, hasWarnings(item) {
                return Object.keys(item.product.warnings).length > 0;
            }, moveToWishlist(item, shouldReloadPage = false) {
                const self = this;
                if (!window.user.isAuthenticated) {
                    showRegister(function(data) {
                        if (data.ok) {
                            window.user.isAuthenticated = true;
                            self.moveToWishlist(item, true);
                        }
                    }, false, {
                        gtm_tracking: true
                    });
                    return false;
                }
                return window.cart_app.moveToWishlist(item.product_id, (data) => {
                    if (data.success) {
                        this.wishlistItems.push(this._ensureValidProduct(item));
                        window.cart_app.isLoading = false;
                        if (shouldReloadPage) {
                            window.location.reload();
                        }
                    }
                });
            }, _ensureValidProduct(item) {
                if (!item.product.prod_id) {
                    item.product.prod_id = item.product.product_id;
                }
                return item.product;
            }, canRedirectToPayment(event = null) {
                if (this.items.length == 0 || !this.canGoToPayment) {
                    if (null !== event) {
                        event.preventDefault();
                    }
                    return false;
                }
                return true;
            }
        },
        mounted() {
            this.canGoToPayment = window.canGoToPayment;
        }
    });
});
