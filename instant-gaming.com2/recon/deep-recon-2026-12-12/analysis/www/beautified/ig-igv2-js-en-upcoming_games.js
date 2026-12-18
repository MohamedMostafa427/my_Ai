$(function() {
    new Vue({
        name: "UpcomingProducts",
        delimiters: ['%%', '%%'],
        el: '#upcoming-products-app',
        data() {
            return {
                productsListedByTimeFrame: window.productsListedByTimeFrame,
                containerHeight: 0,
                yPosition: 0,
                startY: 0,
                breakPoints: {
                    past: '',
                    future: ''
                },
                canFetchReleasedProducts: true,
                canFetchUpcomingProducts: true,
                isScrollingToTop: false,
                isUnderPresentDiv: false,
                isLoadingPast: false,
                isLoadingFuture: false,
                isLoadingApp: false,
                canScrollToPresent: false,
                initialOffsetTop: 0
            }
        },
        methods: {
            scrollToPresent() {
                if (this.canFetchReleasedProducts && this.isUnderPresentDiv) {
                    this.handleScroll();
                }
                window.scroll({
                    top: this.getScrollInitialPosition(),
                    behavior: 'smooth'
                });
            }, isPresentOutOfViewport() {
                const $element = $('.upcoming-separator');
                if ($element.length > 0) {
                    const presentItem = $element.get(0).getBoundingClientRect();
                    this.isUnderPresentDiv = presentItem.bottom > (window.innerHeight || document.documentElement.clientHeight);
                    this.canScrollToPresent = presentItem.top < 0 || presentItem.bottom > (window.innerHeight || document.documentElement.clientHeight);
                    return presentItem.top < 0 || presentItem.bottom > (window.innerHeight || document.documentElement.clientHeight);
                }
                return false;
            }, isPastBreakPointReached() {
                const $pastBreakPointDiv = $('#' + this.breakPoints.past);
                if ($pastBreakPointDiv.length > 0) {
                    const pastRect = $pastBreakPointDiv.get(0).getBoundingClientRect();
                    return pastRect.top >= -Math.abs(pastRect.height / 8);
                }
                return false;
            }, isFutureBreakPointReached() {
                const $futureBreakPointDiv = $('#' + this.breakPoints.future);
                if ($futureBreakPointDiv.length > 0) {
                    const futureRect = $futureBreakPointDiv.get(0).getBoundingClientRect();
                    return futureRect.bottom <= futureRect.height / 2 || $(window).scrollTop() + $(window).height() > $(document).height() - 400;
                }
                return false;
            }, canHandleScroll() {
                return (this.canFetchReleasedProducts && this.isScrollingToTop) || (this.canFetchUpcomingProducts && !this.isScrollingToTop);
            }, setScrollDirection() {
                let scrollY = window.scrollY;
                this.isScrollingToTop = scrollY < this.startY;
                this.startY = scrollY;
            }, handleScroll() {
                this.setYPosition();
                this.isPresentOutOfViewport();
                this.setScrollDirection();
                let canFetchAjax = false;
                if (this.isScrollingToTop && this.canFetchReleasedProducts) {
                    canFetchAjax = this.isPastBreakPointReached();
                } else if (!this.isScrollingToTop && this.canFetchUpcomingProducts) {
                    canFetchAjax = this.isFutureBreakPointReached();
                }
                if (!canFetchAjax || !this.canHandleScroll()) {
                    return false;
                }
                this.fetchMoreProducts();
            }, fetchMoreProducts() {
                if (this.isLoadingPast || this.isLoadingFuture) {
                    return false;
                }
                this.isLoadingPast = this.isScrollingToTop;
                this.isLoadingFuture = !this.isScrollingToTop;
                let data = {
                    action2: 'fetchUpcomingProducts',
                    shouldFetchReleasedProducts: this.isScrollingToTop,
                    breakPoint: this.isScrollingToTop ? this.breakPoints.past : this.breakPoints.future,
                };
                $.ajax({
                    type: 'GET',
                    url: window.location.href,
                    data: data,
                    dataType: 'json',
                    success: (data) => {
                        if ('success' in data && data.fetchedProducts) {
                            Object.keys(data.fetchedProducts).forEach(key => {
                                Vue.set(this.productsListedByTimeFrame, key, data.fetchedProducts[key]);
                            });
                            Vue.nextTick(() => {
                                const previousContainerHeight = this.containerHeight;
                                const oldYPosition = window.pageYOffset;
                                this.setContainerHeight();
                                if (this.isScrollingToTop) {
                                    window.scroll(0, oldYPosition + (this.containerHeight - previousContainerHeight) - this.initialOffsetTop);
                                }
                            });
                            if (this.isScrollingToTop) {
                                this.canFetchReleasedProducts = false;
                            } else {
                                this.canFetchUpcomingProducts = false;
                            }
                        }
                    }
                }).done(() => {
                    this.isLoadingPast = false;
                    this.isLoadingFuture = false;
                });
                return false;
            }, setContainerHeight() {
                const $container = $('#upcoming-products-app');
                if ($container.length > 0) {
                    this.containerHeight = $container.get(0).getBoundingClientRect().height;
                }
            }, setYPosition() {
                this.yPosition = window.pageYOffset;
            }, getScrollInitialPosition() {
                let $element = $('.upcoming-separator');
                if (0 === $element.length) {
                    return;
                }
                let divisorFactor = this.canFetchReleasedProducts ? 40 : 200;
                return $element.offset().top - ($element.offset().top / divisorFactor);
            }
        },
        mounted() {
            history.scrollRestoration = 'manual'
            const self = this;
            if (self.$root.$children.length >= 3) {
                self.breakPoints.past = self.$root.$children[0].timeFrame;
                self.breakPoints.future = self.$root.$children[self.$root.$children.length - 1].timeFrame;
            }
            const $timeFramesWrapper = $('#time-frames-wrapper');
            window.scroll({
                top: this.getScrollInitialPosition(),
                behavior: 'instant'
            });
            self.setContainerHeight();
            if ($timeFramesWrapper.length > 0) {
                self.initialOffsetTop = $timeFramesWrapper.get(0).offsetTop;
            }
            window.addEventListener('scroll', self.handleScroll);
        }
    });
});;
Vue.component('upcoming-products-listing', {
    delimiters: ['%%', '%%'],
    name: 'UpcomingProductsListing',
    mixins: [Mixins.product],
    props: {
        products: {
            type: Object,
            required: true
        },
        timeFrame: {
            type: String,
            required: true
        },
        platformOther: {
            type: String,
            required: true
        }
    },
    data() {
        return {
            blackFridayProducts: window.blackFridayProducts,
            numberOfSecondsSwitch: 60 * 60 * 24 * 30,
        }
    },
    methods: {
        canDisplayPrice(product) {
            return parseFloat(product.price) > 0 && !product.is_free_to_play;
        }, canDisplayDiscount(product) {
            if (!this.canDisplayPrice(product)) {
                return false;
            }
            const productDiscount = parseInt(product.discount);
            return productDiscount > 0 && productDiscount < 100;
        }, formatTimeFrame(timeFrame) {
            if ('later' === timeFrame) {
                return window.langs['_UPCOMING_GAMES_LATER_TITLE_'];
            } else if ('somewhere_in' === timeFrame) {
                return this.$options.filters.sprintf(window.langs['_UPCOMING_GAMES_SOMEWHERE_TITLE_'], moment().format("YYYY"));
            }
            return moment(this.sortedProductsByAvailableDate[0].avail_date * 1000).format('MMMM YYYY');
        }, canDisplayPlatformIcon(product) {
            return !!product.type && this.platformOther !== product.type;
        }, canDisplayPreorderTag(product) {
            return product.preorder == 1 && product.avail_date > (Date.now() / 1000);
        }
    },
    computed: {
        sortedProductsByAvailableDate() {
            let productsWithAvailDateInYear = [];
            let productsWithNormalAvailDate = [];
            Object.values(this.products).forEach(product => {
                if (parseInt(product.avail_date) < 3000) {
                    productsWithAvailDateInYear.push(product);
                } else {
                    productsWithNormalAvailDate.push(product);
                }
            });
            let productsSortedByDate = productsWithNormalAvailDate.sort((a, b) => {
                let a_release_day = moment(a.avail_date * 1000).format('YYYY-MM-DD');
                let b_release_day = moment(b.avail_date * 1000).format('YYYY-MM-DD');
                if (a_release_day !== b_release_day) {
                    return a.avail_date - b.avail_date;
                }
                return a.name.localeCompare(b.name);
            });
            const productsWithAvailDateInYearSorted = productsWithAvailDateInYear.sort((a, b) => {
                if (a.avail_date !== b.avail_date) {
                    return a.avail_date - b.avail_date;
                }
                return a.name.localeCompare(b.name);
            });
            return productsSortedByDate.concat(productsWithAvailDateInYearSorted.flat());
        }
    },
    mounted() {
        if ('current_month' === this.timeFrame) {
            const $pastProducts = $('#current_month .item.past');
            const hasPastProducts = $pastProducts.length > 0;
            $('<div class="upcoming-separator">').append($('<div class="upcoming-tag">').text(window.langs['_UPCOMING_GAMES_HEADER_'])).insertAfter(hasPastProducts ? $pastProducts.last() : $('#current_month .item').first());
        }
    }
});
