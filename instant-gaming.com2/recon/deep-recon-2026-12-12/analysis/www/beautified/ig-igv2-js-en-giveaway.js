Vue.component('transition-slide', {
    props: {
        fade: {
            type: Boolean,
            required: false,
            default: false
        }
    },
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
        }, hide(el) {
            el.style.maxHeight = '0px';
        }, clear(el) {
            el.style.maxHeight = '';
            this.maxHeight = null;
        }, initAndHide(el) {
            this.setMaxHeight(el);
            el.style.maxHeight = this.maxHeight;
            const self = this;
            setTimeout(function() {
                self.hide(el);
            }, 10);
        }, setMaxHeight(el) {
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
    template: '<transition ' + 'name="v-transition-slide' + (this.fade ? '-and-fade' : '') + '" ' + '@before-enter="hide" ' + '@enter="show" ' + '@after-enter="clear" ' + '@leave="initAndHide"' + '>' + '<slot></slot>' + '</transition>'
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
Vue.component('giveaway-account-customize-modal', {
    name: 'GiveawayAccountCustomizeModal',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid],
    data() {
        return {
            user: window.user,
            nickname: null,
            hasAvatarChanged: false
        }
    },
    methods: {
        submitUserInformation(event) {
            if (null !== this.nickname) {
                $.ajax({
                    url: window.accountUrl,
                    data: {
                        process: 'update_nickname',
                        nickname: this.nickname,
                        usid: this.getUsid()
                    },
                    type: 'POST',
                    dataType: 'JSON'
                }).done((data) => {
                    if (data.success) {
                        this.$root.hasNicknameAchievement = true;
                    }
                });
            }
            if (this.hasAvatarChanged) {
                let formData = new FormData(event.target);
                $.ajax({
                    url: window.accountUrl,
                    type: 'POST',
                    dataType: 'JSON',
                    data: formData,
                    enctype: 'multipart/form-data',
                    processData: false,
                    contentType: false
                }).done((data) => {
                    if (data.success) {
                        this.$root.hasAvatarAchievement = true;
                    }
                });
            }
            $.fancybox.close();
        }, chooseAvatar() {
            this.$refs.avatarInput.click();
            return false;
        }, loadAvatarPreview(event, imageViewer) {
            const fileInput = event.target;
            if (fileInput.files && fileInput.files.length > 0) {
                let reader = new FileReader();
                reader.onload = function(e) {
                    $(imageViewer).attr('src', e.target.result);
                }
                reader.readAsDataURL(fileInput.files[0]);
                this.hasAvatarChanged = true;
            }
        }
    }
});;
Vue.component('giveaway-participation', {
    name: 'GiveawayParticipation',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid],
    data() {
        return {
            giveawayAchievements: window.giveaway.achievements,
            userAchievements: window.userAchievements,
            partnerPush: window.giveaway.partnerPush,
            igSocialNetworks: window.giveaway.igSocialNetworks,
            giveawayWinChanceTotal: window.giveaway.winChanceTotal
        }
    },
    computed: {
        hasIgSocialNetworks() {
            return Object.keys(this.igSocialNetworks).length > 0;
        }, hasPartnerSocialNetworks() {
            return Object.keys(this.partnerPush).length > 0;
        }, totalScore() {
            let score = 0;
            const socialNetworks = Object.values(this.partnerPush).concat(Object.values(this.igSocialNetworks));
            for (const network of socialNetworks) {
                if (network.isFollowing) {
                    score += network.points;
                }
            }
            return score;
        }, igNetworksOrderedByPoints() {
            return Object.values(this.igSocialNetworks).sort((a, b) => {
                return b.points - a.points;
            });
        }, partnerNetworksOrderedAfterIg() {
            let orderedIgNetworkNames = this.igNetworksOrderedByPoints.map(item => item.networkName);
            return Object.values(this.partnerPush).sort((a, b) => {
                return orderedIgNetworkNames.indexOf(a.networkName) - orderedIgNetworkNames.indexOf(b.networkName);
            });
        }
    },
    methods: {
        followOnSocialNetwork(networkLink, networkName, isIgMode) {
            if ((isIgMode && (this.igSocialNetworks[networkName].isFollowing || ('undefined' !== typeof this.igSocialNetworks[networkName].isLoading && this.igSocialNetworks[networkName].isLoading))) || (!isIgMode && (this.partnerPush[networkName].isFollowing || ('undefined' !== typeof this.partnerPush[networkName].isLoading && this.partnerPush[networkName].isLoading)))) {
                return false;
            }
            Vue.set(isIgMode ? this.igSocialNetworks[networkName] : this.partnerPush[networkName], 'isLoading', true);
            $.ajax({
                url: window.location.href,
                method: 'POST',
                data: {
                    process: isIgMode ? 'followIg' : 'followPartner',
                    participationId: this.$root.participationId,
                    networkName: networkName,
                    usid: this.getUsid()
                },
                dataType: 'JSON'
            }).done((data) => {
                if (data.success) {
                    window.open(networkLink);
                    let timer = Math.floor(Math.random() * 10) + 4;
                    setTimeout(() => {
                        if (isIgMode) {
                            this.igSocialNetworks[networkName].isLoading = false;
                            this.igSocialNetworks[networkName].isFollowing = true;
                        } else {
                            this.partnerPush[networkName].isLoading = false;
                            this.partnerPush[networkName].isFollowing = true;
                        }
                    }, timer * 1000);
                } else {
                    window.igPopin.showWarning({
                        message: data.message
                    });
                }
            });
        }
    }
});;
defer(function() {
    new Vue({
        el: '#giveaway-app',
        delimiters: ['%%', '%%'],
        name: 'Giveaway',
        mixins: [Mixins.fancyboxModal, Mixins.usid],
        data() {
            return {
                isParticipating: window.giveaway.isParticipating,
                participationId: window.giveaway.participationId,
                canParticipate: window.giveaway.canParticipate,
                winnerParticipation: window.giveaway.winnerParticipation,
                winners: window.giveaway.winners,
                isLoading: false,
                hasNicknameAchievement: window.hasNicknameAchievement,
                hasAvatarAchievement: window.hasAvatarAchievement,
                isParticipationSubmitting: false,
                partner: window.partner
            }
        },
        methods: {
            participate() {
                if (window.signup_url) {
                    showRegister(function() {
                        window.signup_url = null;
                        $.fancybox.close();
                        window.location.reload();
                    });
                    return false;
                }
                if (!this.canParticipate) {
                    return false;
                }
                this.isParticipationSubmitting = true;
                $.ajax({
                    url: window.location.origin + window.location.pathname,
                    method: 'POST',
                    dataType: 'JSON',
                    data: {
                        process: 'participate',
                        usid: this.getUsid()
                    }
                }).done((data) => {
                    if (data.success) {
                        this.isParticipating = true;
                        this.participationId = data.participationId;
                        dataLayer.push({
                            'event': 'GAEvent',
                            'dlEventCategory': 'SPECIAL' === data.giveawayType ? 'GiveawaySpecial' : 'GiveawayPartner',
                            'dlEventAction': 'Participate'
                        });
                    } else {
                        this.isParticipationSubmitting = false;
                        window.igPopin.showWarning({
                            message: data.error
                        });
                        return false;
                    }
                });
            }, chooseProduct() {
                if (!this.hasNicknameAchievement || !this.hasAvatarAchievement) {
                    return false;
                }
                if (this.$refs['giveawayProductId'].value == '') {
                    window.igPopin.showWarning({
                        message: 'Please choose a product'
                    });
                    return false;
                }
                this.isLoading = true;
                $.ajax({
                    url: window.location.href,
                    method: 'POST',
                    dataType: 'JSON',
                    data: {
                        process: 'chooseProduct',
                        productId: this.$refs['giveawayProductId'].value,
                        usid: this.getUsid()
                    }
                }).done((data) => {
                    if (data.success) {
                        this.winnerParticipation.productId = data.productId;
                        window.location.href = data.urlHistory;
                    } else {
                        window.igPopin.showWarning({
                            message: data.error
                        });
                    }
                    this.isLoading = false;
                });
            }, showCgu(event, url) {
                if (window.isMobile) {
                    return true;
                }
                event.preventDefault();
                $.fancybox.open({
                    src: url,
                    type: 'iframe',
                    iframe: {
                        preload: false
                    }
                }, {
                    baseClass: 'fancybox-iframe'
                });
            }
        }
    });
    const $giveawayCountdown = $('#giveaway-countdown');
    if ($giveawayCountdown.length > 0) {
        const endDate = new Date($giveawayCountdown.data('end-date') * 1000).getTime();
        const twoDigitsFormat = function(number) {
            return (number < 10 ? '0' + number : number);
        }
        let currentDate = new Date($giveawayCountdown.data('current-date') * 1000 - 60).getTime();
        let interval = setInterval(function() {
            currentDate += 1000;
            let diff = (endDate - currentDate) / 1000;
            if (diff < 0) {
                clearInterval(interval);
                interval = null;
                if ($giveawayCountdown.find('.ig-giveaway-countdown-days').text() !== '--') {
                    window.location.reload();
                }
                return;
            }
            const daysLeft = parseInt(diff / 86400);
            diff = diff % 86400;
            const hoursLeft = parseInt(diff / 3600);
            diff = diff % 3600;
            const minutesLeft = parseInt(diff / 60);
            diff = parseInt(diff % 60);
            $giveawayCountdown.find('.ig-giveaway-countdown-days').text(twoDigitsFormat(daysLeft));
            $giveawayCountdown.find('.ig-giveaway-countdown-hours').text(twoDigitsFormat(hoursLeft));
            $giveawayCountdown.find('.ig-giveaway-countdown-minutes').text(twoDigitsFormat(minutesLeft));
            $giveawayCountdown.find('.ig-giveaway-countdown-seconds').text(twoDigitsFormat(diff));
        }, 1000);
    }
});
