$(document).ready(function() {
    const tabsContentSettings = $(".tab-content-settings").not('.user-profile-settings-language-modal');

    function display() {
        tabsContentSettings.hide();
        if (location.hash === '') {
            $('a[href="#user-profile-settings-avatar"]').addClass('active');
            $('a[href="' + location.hash + '"]').addClass('active');
            $(".user-profile-settings").css('display', 'flex');
            $('.user-profile-settings-avatar').css('display', 'flex');
        } else {
            let hash = window.location.hash.substr(1),
                contentClass = '.' + hash;
            $('a[href="' + location.hash + '"]').addClass('active');
            $(contentClass).show();
        }
    }

    function showFeedbackMessage(selector, timeout = 5000) {
        selector.removeClass('hidden').show();
        setTimeout(function() {
            selector.addClass('hidden');
        }, timeout);
    }
    display();
    $(".user-link").click(function(e) {
        let href = $(this).attr('href'),
            contentClass = '.' + href.substr(1);
        if (!href.startsWith('#')) {
            return true;
        }
        e.preventDefault();
        history.pushState(null, '', href);
        tabsContentSettings.hide();
        $('.user-profile-settings .user-link').removeClass('active');
        $('a[href="' + location.hash + '"]').addClass('active');
        $(contentClass).show();
        return false;
    });
    $('#ig-profile-toggle-hide-balance').change(function() {
        const $moneyToggle = $('.login-container span.money-amount');
        if ($(this).is(':checked')) {
            $.cookie('is_balance_hidden', 1, {
                path: '/',
                expires: 365
            });
            $moneyToggle.hide();
        } else {
            $.removeCookie('is_balance_hidden', {
                path: '/'
            });
            $moneyToggle.show();
        }
        return false;
    });
    $("#ig-account-subprofile a").one("click", function() {
        $(this).click(function() {
            return false;
        });
        $("#ig-change-profile-form").submit();
        return false;
    });
    $("#ig-account-subemail a").one("click", function() {
        $(this).click(function() {
            return false;
        });
        $("#ig-change-email-form").submit();
        return false;
    });
    $("#ig-account-subpass button").one("click", function() {
        $(this).prop('disabled', true);
        $("#ig-change-pass-form").submit();
    });
    $('.ig-account-edit').on('click', function() {
        if ($('.ig-account-editor').length > 0) {
            var $input = $(this).closest('.ig-account-data-container').find('.ig-account-editor');
            var e = jQuery.Event("keyup", {
                keyCode: 27
            });
            $input.trigger(e);
        }
        var $this = $(this);
        var cur_field = $this.closest('.ig-account-personal-data').data('field');
        var cur_val = $this.closest('.ig-account-personal-data').find('.ig-account-data').data('user');
        var $input = cur_field != 'birthdate' ? $('<input class="ig-account-editor" type="text">') : $('<input class="ig-account-editor" type="date">');
        $this.closest('.ig-account-personal-data').find('.ig-account-validate-data-edit').show();
        $this.closest('.ig-account-personal-data').find('.ig-account-cancel-data-edit').show();
        $this.hide();
        $this.closest('.ig-account-personal-data').find('.ig-account-data').empty().append($input.val(cur_val).data('old_val', cur_val));
        $('.ig-account-editor').focus();
        return false;
    });
    $('.ig-account-validate-data-edit').on('click', function() {
        var $this = $(this);
        var $parent = $this.closest('.ig-account-personal-data');
        var $input = $parent.find('.ig-account-editor');
        if ($input.length > 0) {
            var e = jQuery.Event("keyup", {
                keyCode: 13
            });
            $input.trigger(e);
        }
        $this.hide();
        $parent.find('.ig-account-cancel-data-edit').hide();
        $parent.find('.ig-account-edit').show();
        return false;
    });
    $('.ig-account-cancel-data-edit').on('click', function() {
        var $this = $(this);
        var $parent = $this.closest('.ig-account-personal-data');
        var $input = $parent.find('.ig-account-editor');
        if ($input.length > 0) {
            var e = jQuery.Event("keyup", {
                keyCode: 27
            });
            $input.trigger(e);
        }
        $this.hide();
        $parent.find('.ig-account-validate-data-edit').hide();
        $parent.find('.ig-account-edit').show();
        return false;
    });
    $('.ig-account-personal-data').on('keyup', '.ig-account-editor', function(e) {
        if (e.keyCode === 13 || e.keyCode === 27) {
            var $this = $(this);
            var $parent = $this.closest('.ig-account-personal-data');
            if (e.keyCode === 13) {
                var db_field = $parent.data('field');
                var old_val = $this.data('old_val');
                var new_val = $this.val();
                if (new_val != old_val) {
                    $.ajax({
                        url: window.location.href,
                        method: 'POST',
                        data: {
                            process: 'edit_user_data',
                            field: db_field,
                            value: new_val,
                            usid: $('meta[name=ig-usid]').attr('content')
                        },
                        dataType: 'json'
                    }).done(function(data) {
                        if (data.success) {
                            $parent.find('.ig-account-data').empty().text(new_val).attr('data-user', new_val).data('user', new_val);
                        } else {
                            $parent.find('.ig-account-data').empty().text(old_val);
                        }
                    });
                } else {
                    $parent.find('.ig-account-data').empty().text(old_val);
                }
            }
            if (e.keyCode === 27) {
                var old_val = $this.data('old_val');
                $parent.find('.ig-account-data').empty().text(old_val);
            }
            if ($parent.find('.ig-account-validate-data-edit').length > 0 && $parent.find('.ig-account-cancel-data-edit').length > 0) {
                $parent.find('.ig-account-validate-data-edit').hide();
                $parent.find('.ig-account-cancel-data-edit').hide();
                $parent.find('.ig-account-edit').show();
            }
        }
        return false;
    });
    $('#ig-newsletter').on('click', function() {
        var status = $('input[name=newsletter]').val() == 1 ? 0 : 1;
        $.ajax({
            url: window.location.href,
            type: 'POST',
            data: {
                process: 'activate_newsletter',
                status: status,
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'JSON'
        }).done(function(data) {
            if (data.success) {
                if (status == 0) {
                    $('#ig-newsletter-text').css('color', 'grey');
                    $('#ig-newsletter').val(0);
                } else {
                    $('#ig-newsletter-text').css('color', 'green');
                    $('#ig-newsletter').val(1);
                }
            }
        });
    });
    $('.communication-settings').on('click', function() {
        const $this = $(this);
        const name = $this.attr('name');
        let settings = {};
        settings[name] = $this.is(':checked') ? 1 : 0;
        $.ajax({
            url: window.location.href,
            type: 'POST',
            data: {
                process: 'update_communication_settings',
                settings: settings,
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'JSON'
        });
    });
    $('.wishlist-settings').on('click', function() {
        let settings = {};
        let name = $(this).attr('name');
        settings[name] = $(this).is(':checked') ? 1 : 0;
        $.ajax({
            url: window.location.href,
            type: 'POST',
            data: {
                process: 'update_wishlist_settings',
                usid: $('meta[name=ig-usid]').attr('content'),
                settings: settings
            },
            dataType: 'JSON'
        });
    });
    $('.communication-news input').change(function() {
        let $this = $(this);
        $.ajax({
            url: window.location.href,
            type: 'POST',
            data: {
                process: 'update_news_settings',
                usid: $('meta[name=ig-usid]').attr('content'),
                name: $this.attr('name'),
                isChecked: $this.is(':checked')
            },
            dataType: 'JSON'
        });
    });
    $('.communication-mobile input').change(function() {
        var settings = {};
        settings[$(this).attr('name')] = $(this).is(':checked') ? 1 : 0;
        $.ajax({
            url: window.location.href,
            method: 'POST',
            data: {
                process: 'update_communication_settings',
                'settings': settings,
                'usid': $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json'
        }).done(function(data) {});
    });
    $('.ig-account-delete').on('click', function() {
        $.fancybox.open({
            src: '#ig-account-delete-account',
            animationDuration: 0,
            touch: false,
            autoFocus: false
        });
        return false;
    });
    $('.ig-account-noedit').on('click', function() {
        return false;
    });
    $('#ig-display-data').on('click', function() {
        if ($('#ig-display-data-container').is(":not(:visible)"))
            $('#ig-display-data-container').css('display', 'flex');
        else
            $('#ig-display-data-container').hide();
        return false;
    });
    $('.user-card-delete').click(function() {
        if (!confirm('Are you sure you want to delete this card ?')) {
            return false;
        }
        let $user_card_row = $(this).closest('tr');
        $.ajax({
            type: 'POST',
            url: window.location.href,
            data: {
                process: 'deleteCard',
                user_card: $user_card_row.data('token'),
                type: $user_card_row.data('type'),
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
    $('.paypal-agreement-delete').click(function() {
        if (!confirm('Are you sure you want to delete this agreement ?')) {
            return false;
        }
        let $agreement_row = $(this).closest(".card-row");
        $.ajax({
            type: 'POST',
            url: window.location.href,
            data: {
                process: 'deletePaypalAgreement',
                agreement_id: $agreement_row.data('agreement-id'),
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json'
        }).done(function(data) {
            if (data.success) {
                $agreement_row.fadeOut();
            }
        });
        return false;
    });
    $('#ig-profile-nick-editor').submit(function() {
        const $this = $(this);
        $.ajax({
            url: window.location.href,
            method: 'post',
            data: $this.serialize(),
            dataType: 'json',
            success: function(response) {
                if (response.success) {
                    $('.placeholder-nickname').html(response.nickname);
                    showFeedbackMessage($this.parent().find('.alerts.success'));
                } else {
                    alert(response.error);
                }
            }
        });
        return false;
    });
    $('#ig-profile-sociallinks-editor').submit(function() {
        const $this = $(this);
        $('.networks-container .error').removeClass('error');
        $.ajax({
            url: window.location.href,
            method: 'POST',
            data: $this.serialize(),
            dataType: 'JSON',
            success: function(response) {
                if (response.success) {
                    showFeedbackMessage($this.find('.alerts.success'));
                } else {
                    showFeedbackMessage($this.find('.alerts.error'));
                    Object.values(response.errors).forEach(function callback(error) {
                        $('.input-' + error.networkName).addClass('error');
                    });
                }
            }
        });
        return false;
    });
    $('.ig-profile-avatar-edit').click(function() {
        $('.ig-profile-avatar-editor input[name=avatar]').click();
        return false;
    });
    $('.ig-profile-avatar-editor input[name=avatar]').change(function() {
        const file = $(this).get(0).files[0];
        if (file) {
            let reader = new FileReader();
            reader.onload = function() {
                $('.ig-avatar').attr("src", reader.result);
                $('.avatar img').attr("src", reader.result);
            }
            reader.readAsDataURL(file);
        }
        $(this).closest('form').submit();
    });
    $('.ig-profile-toggle-switch').change(function() {
        const $this = $(this);
        $.ajax({
            url: window.location.href,
            method: 'POST',
            dataType: 'JSON',
            data: {
                process: 'update_profile_settings',
                setting: $this.attr('name'),
                value: $this.is(':checked') ? 0 : 1,
                usid: $('meta[name=ig-usid]').attr('content')
            }
        });
        return false;
    });
    $("#open-dissociate-modal").on("click", function() {
        $.fancybox.open({
            src: '#dissociate-account-modal',
            baseClass: 'fancybox-popin',
            animationDuration: 0,
            touch: false,
            autoFocus: false,
            hash: false
        });
        return false;
    });
    $('#submit-dissociate').on('click', function() {
        $('#dissociate-account-form').submit();
        return false;
    });
    $('#dissociate-account-form').on('submit', function() {
        const $form = $(this);
        const $submit = $('#submit-dissociate');
        const $warning = $('#message-dissociate-pass-warning');
        const newPassword1 = $('#dissociate-new-password1').val();
        const newPassword2 = $('#dissociate-new-password2').val();
        $warning.hide();
        if ('' === newPassword1 || '' === newPassword2 || newPassword1.length < MIN_PASSWORD_LENGTH || newPassword2.length < MIN_PASSWORD_LENGTH) {
            $warning.text(window.dissociateError1).show();
            return false;
        }
        if (newPassword1 !== newPassword2) {
            $warning.text(window.dissociateError2).show();
            return false;
        }
        if ($submit.prop('disabled')) {
            return false;
        }
        $submit.prop('disabled', true);
        $.ajax({
            url: $form.attr('action'),
            method: 'POST',
            dataType: 'JSON',
            data: $form.serialize()
        }).done(function(response) {
            if (response.success) {
                window.location.reload();
                return;
            }
            $.fancybox.close();
            $submit.prop('disabled', false);
            window.igPopin.show(response.alert);
        }).fail(function() {
            $submit.prop('disabled', false);
            window.igPopin.showWarning({
                message: window.globalLangs._ERROR_OCCURRED_
            });
        });
        return false;
    });
    initPasswordValidation('#ig-chgpass-pass2');
    initPasswordValidation('#dissociate-new-password1');
});;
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
    })]);;
$(document).ready(function() {
    if ($('#billing_addresses_app').length === 0) {
        return;
    }
    window.billing_addresses_app = new Vue({
        name: 'BillingAddresses',
        delimiters: ['%%', '%%'],
        el: '#billing_addresses_app',
        mixins: [Mixins.resettable, Mixins.usid, Mixins.objects, Mixins.strings, Mixins.effects, Mixins.rendering],
        data() {
            return {
                addresses: window.jsonAddresses,
                countries: window.jsonCountries,
                lang: window.defines,
                vat_rates: window.jsonVatRates,
                price_format: window.price_format || null,
                product_price: window.product_price || null,
                payment_page: window.paymentPage || false,
                ue_countries: window.countriesWithVat,
                excluded_country_codes: ['AQ', 'AN', 'AW', 'GS', 'BV', 'HM', 'NC', 'MO', 'PM', 'SH', 'ST', 'SJ', 'TF', 'UM', 'WF'],
                current_address: {
                    id: null,
                    address: '',
                    country_code: '',
                    fullname: '',
                    is_certified: true,
                    is_first_registration: false
                },
                modal: {
                    filterCountries: ''
                },
                form_mode: null,
                form_options: {
                    new: 'new',
                    edit: 'edit'
                },
                nav: {
                    current: 'home',
                    prev: 'home'
                },
                sections: {
                    home: {
                        name: 'home',
                        level: 1
                    },
                    modal_addresses_list: {
                        name: 'modal_addresses_list',
                        level: 2
                    },
                    modal_form: {
                        name: 'modal_form',
                        level: 3
                    },
                    modal_eu_countries: {
                        name: 'modal_eu_countries',
                        level: 4
                    },
                    modal_oeu_countries: {
                        name: 'modal_oeu_countries',
                        level: 5
                    }
                },
                algoliaConfig: {
                    type: 'address',
                    language: window.langCurrent,
                    aroundLatLngViaIP: false
                },
                error: '',
                throttleTimeout: null,
                throttledValue: ''
            }
        },
        watch: {
            'current_address.country_code' (newValue, oldValue) {
                if (newValue != oldValue) {
                    if (this.isFirstRegistration && this.isPaymentPage) {
                        const $vatContainer = $('#ig-vat'),
                            $vatPercentageContainer = $vatContainer.find('.ig-vat-percentage span');
                        let rate = 0.00;
                        if (newValue in this.vat_rates) {
                            rate = this.vat_rates[newValue].rate;
                        }
                        $vatContainer.data('rate', rate);
                        $vatPercentageContainer.text(parseFloat(rate));
                        if (typeof updateTotalPrice === 'function') {
                            updateTotalPrice();
                        }
                    }
                    this.setAlgoliaConfiguration();
                }
            }, 'nav.current' (newValue, oldValue) {
                if (newValue != oldValue && newValue == this.sections.modal_form.name && window.placesAutocomplete) {
                    this.initAlgoliaPlaces();
                }
            }, 'throttledValue' (newValue, oldValue) {
                if (newValue != oldValue) {
                    this.current_address.address = newValue;
                }
                if (oldValue.length >= 3 && newValue.length < 3 && window.placesAutocomplete) {
                    window.placesAutocomplete.close();
                }
            }
        },
        computed: {
            getCountryName() {
                return this.countries[this.current_address.country_code] ? this.countries[this.current_address.country_code] : '';
            }, getCurrentAddress() {
                if (this.addresses.length > 0) {
                    return this.addresses.find(address => address.is_selected);
                }
            }, getCurrentCountryCode() {
                if (this.getCurrentAddress) {
                    return this.getCurrentAddress.billing_country;
                }
            }, displayCurrentAddress() {
                if (this.getCurrentAddress) {
                    return this.getCurrentAddress.billing_name + ', ' + this.getCurrentAddress.billing_address + ', ' + this.countries[this.getCurrentAddress.billing_country];
                }
            }, getCountries() {
                const self = this;
                let countries = Object.keys(this.countries).filter(function(countryCode) {
                    if (self.isFilteringCountries) {
                        return !self.excluded_country_codes.includes(countryCode);
                    } else {
                        if (self.isOutsideOfEurope) {
                            return !self.ue_countries.includes(countryCode) && !self.excluded_country_codes.includes(countryCode);
                        } else {
                            return self.ue_countries.includes(countryCode);
                        }
                    }
                }).map(countryCode => Object.assign({}, {
                    country_code: countryCode,
                    country_name: self.countries[countryCode]
                })).sort((a, b) => a.country_name < b.country_name ? -1 : (a.country_name == b.country_name ? 0 : 1));
                if (this.isFilteringCountries)
                    countries = countries.filter(country => country.country_name.toLowerCase().includes(this.modal.filterCountries.toLowerCase()) || country.country_code.toLowerCase().includes(this.modal.filterCountries.toLowerCase()));
                return countries;
            }, getAddresses() {
                const self = this;
                let addresses = self.addresses.sort((a, b) => parseInt(a.id) > parseInt(b.id) ? -1 : (parseInt(a.id) == parseInt(b.id) ? 0 : 1));
                return addresses;
            }, isEuCountries() {
                return this.nav.current == this.sections.modal_eu_countries.name;
            }, isOutsideOfEurope() {
                return this.nav.current == this.sections.modal_oeu_countries.name;
            }, isEditingAddress() {
                return this.form_mode == this.form_options.edit;
            }, isHomepage() {
                return this.nav.current == this.sections.home.name;
            }, canGoPreviously() {
                return this.isFirstRegistration ? this.sections[this.nav.current].level > 4 : this.sections[this.nav.current].level > 2;
            }, showBillingAddressForm() {
                return this.nav.current == this.sections.modal_form.name;
            }, showCountriesModal() {
                return this.isEuCountries || this.isOutsideOfEurope;
            }, showAddressesList() {
                return this.nav.current == this.sections.modal_addresses_list.name;
            }, getModalTitle() {
                if (this.showAddressesList) {
                    return this.lang._ACCOUNT_BILLING_MODAL_TITLE_CHANGE_;
                } else if (this.showCountriesModal) {
                    return this.lang._ACCOUNT_BILLING_MODAL_TITLE_CHOOSE_ + (this.isOutsideOfEurope ? ' ' + this.lang._ACCOUNT_BILLING_MODAL_TITLE_CHOOSE_2_ : '');
                } else if (this.showBillingAddressForm) {
                    return this.isEditingAddress ? this.lang._ACCOUNT_BILLING_MODAL_TITLE_EDIT_ : this.lang._ACCOUNT_BILLING_MODAL_TITLE_NEW_;
                }
            }, isReadyToSubmit() {
                return this.current_address.country_code && this.current_address.address && this.current_address.fullname && this.current_address.is_certified;
            }, setFirstRegistration() {
                if (this.addresses.length === 0) {
                    this.current_address.is_first_registration = true;
                }
            }, isFirstRegistration() {
                return this.current_address.is_first_registration;
            }, isPaymentPage() {
                return this.payment_page;
            }, isFilteringCountries() {
                return this.modal.filterCountries != '';
            }, shouldDisplayError() {
                return !this.isReadyToSubmit && !this.isStringEmpty(this.error);
            }, hasUserReachedBillingAddressesLimit() {
                return this.addresses.length >= window.billingAddressesThreshold;
            }
        },
        methods: {
            showModal() {
                const self = this;
                jQuery.fancybox.open({
                    src: '#billing_addresses_modal',
                    baseClass: 'popin-billing-address',
                    touch: false,
                    autoFocus: false,
                    animationDuration: 0,
                    'afterClose': function() {
                        self.nav.current = self.sections.home.name;
                        self.resetData(['modal', 'error', 'throttleTimeout', 'throttledValue']);
                    },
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
                });
            }, closeModal() {
                jQuery.fancybox.close();
            }, setBillingCountry(countryCode) {
                this.current_address.country_code = countryCode;
                if (this.isFirstRegistration) {
                    this.closeModal();
                } else {
                    this.goTo(this.sections.modal_form.name);
                }
            }, goTo(target) {
                this.nav.prev = this.nav.current;
                this.nav.current = target;
            }, prev() {
                const self = this;
                let previous = Object.values(self.sections).find(section => section.level == (self.sections[self.nav.current].level - 1));
                this.nav.current = previous.name;
                this.nav.prev = this.nav.current;
            }, getVatPrice(countryCode) {
                return Math.round(this.product_price * this.getVatRate(countryCode)) / 100;
            }, getVatRate(countryCode) {
                return this.vat_rates[countryCode] ? this.vat_rates[countryCode].rate : 0;
            }, displayAddressesList() {
                this.goTo(this.sections.modal_addresses_list.name);
                this.showModal();
            }, newBillingAddress() {
                this.form_mode = this.form_options.new;
                this.resetData(['current_address', 'throttledValue']);
                this.selectDefaultCountry();
                this.goTo(this.sections.modal_form.name);
            }, editAddress(addressObject) {
                this.form_mode = this.form_options.edit;
                this.current_address = this.hydrateObject(addressObject);
                this.throttledValue = addressObject.billing_address;
                this.goTo(this.sections.modal_form.name);
            }, hydrateObject(object) {
                return {
                    id: object.id,
                    address: object.billing_address,
                    country_code: object.billing_country,
                    fullname: object.billing_name,
                    is_certified: object.is_certified,
                    is_first_registration: false
                };
            }, selectBillingAddress(addressObject) {
                const self = this;
                $.ajax({
                    url: window.accountHref,
                    type: 'POST',
                    data: {
                        process: 'selectBillingAddress',
                        address_id: addressObject.id,
                        usid: self.getUsid()
                    },
                    dataType: 'JSON'
                }).done(function(data) {
                    if (data.success) {
                        self.refreshInfo(addressObject);
                        self.closeModal();
                    }
                });
            }, refreshInfo(addressObject) {
                const self = this;
                self.addresses.map(function(address) {
                    Vue.set(address, 'is_selected', address.id === addressObject.id);
                    if (address.is_selected && self.isPaymentPage) {
                        self.updateCurrentVat(address);
                    }
                });
            }, updateCurrentVat(address) {
                const $vatContainer = $('#ig-vat'),
                    $vatPercentageContainer = $vatContainer.find('.ig-vat-percentage span');
                $vatContainer.data('rate', address.vat_rate);
                $vatPercentageContainer.text(parseFloat(address.vat_rate));
                if (typeof updateTotalPrice === 'function') {
                    updateTotalPrice();
                }
            }, setFieldEmptyError(callback = null) {
                this.error = this.lang._ACCOUNT_BILLING_ERROR_FIELD_EMPTY_;
                this.onRender(callback);
            }, saveAddress() {
                if (!this.isReadyToSubmit) {
                    this.setFieldEmptyError();
                    return false;
                }
                const self = this;
                $.ajax({
                    url: window.accountHref,
                    type: 'POST',
                    data: {
                        process: 'saveBillingAddress',
                        current_address: self.current_address,
                        usid: self.getUsid()
                    },
                    dataType: 'JSON'
                }).done(function(data) {
                    if (!data.success) {
                        alert(data.msg);
                    }
                    if (self.form_mode == self.form_options.edit) {
                        let index = self.addresses.findIndex(address => address.id == data.address.id);
                        self.addresses.splice(index, 1);
                        self.prev();
                    } else if (self.form_mode == self.form_options.new) {
                        data.address.vat_rate = self.getVatRate(data.address.billing_country);
                        self.closeModal();
                    }
                    if (!('vat_rate' in data.address) && data.address['billing_country'] in self.vat_rates) {
                        data.address.vat_rate = self.vat_rates[data.address['billing_country']].rate;
                    }
                    self.addresses.push(data.address);
                    if (self.form_mode == self.form_options.new) {
                        self.refreshInfo(data.address);
                    }
                    if (data.address.is_selected) {
                        self.updateCurrentVat(data.address);
                    }
                });
            }, showCountries() {
                if (this.isHomepage) {
                    this.showModal();
                }
                this.goTo(this.sections.modal_eu_countries.name);
            }, deleteBillingAddress(addressObject) {
                if (!confirm(this.lang._ACCOUNT_BILLING_MODAL_CONFIRM_)) {
                    return false;
                }
                const self = this;
                $.ajax({
                    url: window.accountHref,
                    type: 'POST',
                    data: {
                        process: 'deleteBillingAddress',
                        address_id: addressObject.id,
                        usid: self.getUsid()
                    },
                    dataType: 'JSON'
                }).done(function(data) {
                    if (data.success) {
                        let index = self.addresses.findIndex(address => address.id == addressObject.id);
                        self.addresses.splice(index, 1);
                    }
                });
            }, setCountryResultFromKeypress() {
                if (this.getCountries.length == 1) {
                    this.setBillingCountry(this.getCountries[0].country_code);
                }
            }, resetSearch() {
                if (!this.isFilteringCountries && this.isFirstRegistration) {
                    this.closeModal();
                } else if (!this.isFilteringCountries && !this.isFirstRegistration) {
                    this.prev();
                }
                this.resetData('modal');
            }, initAlgoliaPlaces() {}, setThrottleHandlers() {
                $(this.$refs.throttler).on('focusout', function() {
                    if (window.placesAutocomplete) {
                        window.placesAutocomplete.close();
                    }
                });
                $(this.$refs.throttler).on('keypress', function(e) {
                    if (e.which === 13 && window.placesAutocomplete && $('.ap-suggestion').length > 0) {
                        $('.ap-suggestion').first().click();
                    }
                });
            }, setAlgoliaConfiguration() {
                const self = this;
                if (window.placesAutocomplete) {
                    if (this.current_address.country_code) {
                        if (['ES-CA', 'ES-CE', 'ES-ML'].includes(this.current_address.country_code)) {
                            this.algoliaConfig.countries = ['es'];
                        } else if (['GP', 'GF', 'MQ', 'RE', 'YT'].includes(this.current_address.country_code)) {
                            this.algoliaConfig.countries = ['fr'];
                        } else if (['PT-AZ', 'PT-MD'].includes(this.current_address.country_code)) {
                            this.algoliaConfig.countries = ['pt'];
                        } else {
                            this.algoliaConfig.countries = [this.current_address.country_code.toLowerCase()];
                        }
                    }
                    window.placesAutocomplete.configure(this.algoliaConfig);
                    window.placesAutocomplete.on('change', function resultSelected(e) {
                        if (!e.suggestion.name) {
                            return false;
                        }
                        let choosenAddress = e.suggestion.name + (', ' + e.suggestion.postcode || '') + (', ' + e.suggestion.city || '');
                        self.throttledValue = choosenAddress;
                        self.current_address.address = choosenAddress;
                    });
                }
            }, throttle() {
                return false;
            }, selectDefaultCountry() {
                this.current_address.country_code = this.ue_countries.includes(window.currentCountry) ? '' : window.currentCountry;
            }
        },
        created() {
            this.selectDefaultCountry();
            if (!this.addresses.length) {
                this.current_address.is_first_registration = true;
            }
        }
    });
});;
defer(function() {
    if ($('#two-factor-auth-app').length === 0) {
        return;
    }
    window.two_factor_auth_app = new Vue({
        name: 'TwoFactorAuth',
        delimiters: ['%%', '%%'],
        el: '#two-factor-auth-app',
        mixins: [Mixins.usid, Mixins.copy],
        data() {
            return {
                password: '',
                tfa_token: '',
                otpauth_uri: '',
                tfa_code: '',
                step: 'password',
                error: false,
                isEnabled: window.isTwoFactorAuthActive,
                recovery_codes: null,
                canFinish: false,
                isCopied: false,
                thirdPartApp: window.thirdPartApp,
                sessionId: window.sessionId
            }
        },
        watch: {
            'tfa_code' (value) {
                if (value.length < 6) {
                    return;
                }
                if ('confirm-disable' === this.step) {
                    this.confirmDisableTfaCode();
                } else {
                    this.confirmTfaCode();
                }
            }, 'step' (value) {
                if ('configure' !== value || !this.otpauth_uri) {
                    return;
                }
                this.$nextTick(() => {
                    this.renderQrcode();
                });
            }
        },
        methods: {
            showModal() {
                jQuery.fancybox.open({
                    src: '#two-factor-auth-modal',
                    touch: false,
                    modal: true,
                    animationDuration: 0,
                    baseClass: 'fancybox-popin',
                    'beforeClose': () => {
                        if (!['password', 'succeed'].includes(this.step) && !confirm(window._ACCOUNT_TWO_FACTOR_AUTH_CLOSE_ALERT_)) {
                            return false;
                        }
                    },
                    'afterClose': () => {
                        this.resetData();
                    }
                });
                $('#two-factor-auth-password').focus();
            }, validatePassword(accessToken = null, appleSource = null) {
                $.ajax({
                    url: window.accountHref,
                    type: 'POST',
                    data: {
                        process: 'validate_password',
                        password: this.password,
                        third_part_app: this.thirdPartApp,
                        usid: this.getUsid(),
                        access_token: accessToken,
                        apple_source: appleSource
                    },
                    dataType: 'JSON'
                }).done((data) => {
                    if (data.success) {
                        if (data.action === 'enable') {
                            this.tfa_token = data.tfa_token;
                            this.otpauth_uri = data.otpauth_uri;
                            this.error = false;
                            this.goTo('configure');
                        } else if ('disable' === data.action) {
                            this.tfa_code = '';
                            this.error = false;
                            this.goTo('confirm-disable');
                        }
                        if (this.thirdPartApp) {
                            this.showModal();
                        }
                    } else {
                        if (data.rate_limited) {
                            window.igPopin.showWarning({
                                message: data.error_message
                            });
                        } else {
                            this.error = true;
                            this.password = '';
                            if (this.thirdPartApp) {
                                window.igPopin.showWarning({
                                    message: sprintf(window._ACCOUNT_TWO_FACTOR_TIER_APP_LOGIN_FAIL_, this.thirdPartApp)
                                });
                            }
                        }
                    }
                });
            }, confirmTfaCode() {
                $.ajax({
                    url: window.accountHref,
                    type: 'POST',
                    data: {
                        process: 'confirm_tfa_code',
                        tfa_code: this.tfa_code,
                        usid: this.getUsid()
                    },
                    dataType: 'JSON'
                }).done((data) => {
                    if (data.success) {
                        this.isCopied = false;
                        this.isEnabled = true;
                        this.goTo('succeed');
                    } else {
                        this.error = true;
                    }
                });
            }, confirmDisableTfaCode() {
                $.ajax({
                    url: window.accountHref,
                    type: 'POST',
                    data: {
                        process: 'confirm_disable_tfa_code',
                        tfa_code: this.tfa_code,
                        usid: this.getUsid()
                    },
                    dataType: 'JSON'
                }).done((data) => {
                    if (data.success) {
                        this.isEnabled = false;
                        this.goTo('succeed');
                    } else if (data.rate_limited) {
                        window.igPopin.showWarning({
                            message: data.error_message
                        });
                    } else {
                        this.error = true;
                    }
                });
            }, goTo(target) {
                if (['configure', 'confirm-disable'].includes(target)) {
                    this.tfa_code = '';
                }
                this.error = false;
                this.step = target;
            }, renderQrcode() {
                const container = this.$refs.qrcode;
                if (!container) {
                    return;
                }
                container.innerHTML = '';
                new QRCode(container, {
                    text: this.otpauth_uri,
                    width: 150,
                    height: 150,
                    colorDark: '#272727',
                    colorLight: '#ffffff',
                    correctLevel: QRCode.CorrectLevel.M,
                    quietZone: 0,
                    drawer: 'canvas'
                });
            }, resetData() {
                this.step = 'password';
                this.password = '';
                this.tfa_code = '';
                this.otpauth_uri = '';
                this.error = false;
            }, copyToken() {
                this.copyPaste(this.tfa_token);
                this.isCopied = true;
                setTimeout(() => {
                    this.isCopied = false;
                }, 3000);
            }, openTwoFactorModal() {
                if (window.isUAG && this.sessionId && this.thirdPartApp) {
                    if (!this.checkMobileAppVersion()) {
                        return false;
                    }
                    postMessageToAppHandler({
                        'type': '2fa_activation',
                        'data': {
                            'session_id': this.sessionId,
                            'type': this.thirdPartApp
                        }
                    });
                }
                switch (this.thirdPartApp) {
                    case 'FB':
                        this.loginWithFacebook();
                        break;
                    case 'GOOGLE':
                        this.loginWithGoogle();
                        break;
                    case 'APPLE':
                        this.loginWithApple();
                        break;
                    case 'DISCORD':
                        this.loginWithDiscord();
                        break;
                    default:
                        this.showModal();
                        break;
                }
            }, loginWithFacebook() {
                if (!window.FB) {
                    window.igPopin.showWarning({
                        message: 'You have an extension that prevents Facebook Javascript from running. If you want to use Facebook connect, please disable this extension (Adblock, ABP or Firefox too strong privacy settings...).',
                    });
                    return false;
                }
                FB.login((response) => {
                    if ('connected' === response.status && response.authResponse) {
                        this.validatePassword(response.authResponse.accessToken);
                    }
                }, {
                    scope: 'email,user_location,user_birthday'
                });
                return false;
            }, loginWithGoogle() {
                const gsi = google.accounts.oauth2.initTokenClient({
                    client_id: $('meta[name="google-signin-clientid"]').attr('content'),
                    scope: "openid profile email",
                    ux_mode: 'popup',
                    callback: (response) => {
                        if (response) {
                            this.validatePassword(response.access_token);
                        }
                    }
                });
                if (!gsi) {
                    window.igPopin.showWarning({
                        message: window.langs.signInError
                    });
                    return false;
                }
                gsi.requestAccessToken();
            }, loginWithApple() {
                AppleID.auth.signIn();
                return false;
            }, loginWithDiscord() {
                window.location = '/user/connect/discord?flash=0&fresh=1&context=register&redirect_to=' + window.discordRedirect;
                return false;
            }, checkMobileAppVersion() {
                const uagMajorVersion = navigator.userAgent ? parseInt(navigator.userAgent.match(/(\d+)(\.\d+)+/)[1]) : 0;
                if (uagMajorVersion < 10) {
                    window.igPopin.showWarning({
                        message: window._LOGIN_BOX_UAG_UPDATE_APP_TFA_,
                        onClose: function(a, b, event) {
                            if ($(event.target).hasClass('button')) {
                                window.location = window.isIOS ? 'itms-apps://itunes.apple.com/app/id1199040135' : 'market://details?id=com.instantgaming.android';
                            }
                        }
                    });
                    return false;
                }
                return true;
            }
        },
        mounted() {
            if (window.location.search.indexOf('show2FA=true') >= 0) {
                let url = new URL(window.location.href);
                url.search = '';
                window.history.pushState('', '', url.toString());
                this.validatePassword();
            }
            if (this.thirdPartApp && 'APPLE' === this.thirdPartApp) {
                if (document.getElementById('appleid.js') == null && !window.AppleID && window.IG_APPLE_INIT) {
                    const script = document.createElement('script');
                    script.type = 'text/javascript';
                    script.src = "https://appleid.cdn-apple.com/appleauth/static/jsapi/appleid/1/en_US/appleid.auth.js";
                    script.async = true;
                    script.addEventListener('load', function() {
                        AppleID.auth.init(window.IG_APPLE_INIT);
                    });
                    document.getElementsByTagName("head")[0].appendChild(script);
                }
                document.addEventListener('AppleIDSignInOnSuccess', (response) => {
                    if (response && response.detail) {
                        this.validatePassword(response.detail.authorization.code, 'web');
                    }
                });
            }
        }
    });
});;
defer(function() {
    if ($('#passkeys-app').length === 0) {
        return;
    }

    function isPasskeySupported() {
        return !!(window.PublicKeyCredential && typeof window.PublicKeyCredential.parseCreationOptionsFromJSON === 'function' && navigator.credentials && typeof navigator.credentials.create === 'function');
    }
    window.passkeys_app = new Vue({
        name: 'Passkeys',
        delimiters: ['%%', '%%'],
        el: '#passkeys-app',
        mixins: [Mixins.usid],
        data() {
            return {
                passkeys: window.passkeys || [],
                lang: window.passkeyLang,
                defaultName: window.passkeyLang.defaultName,
                isWorking: false
            };
        },
        methods: {
            formatDate(timestamp) {
                if (!timestamp) {
                    return '';
                }
                return new Date(timestamp * 1000).toLocaleDateString();
            }, async registerPasskey() {
                if (!isPasskeySupported()) {
                    window.igPopin.showWarning({
                        message: this.lang.unsupported
                    });
                    return;
                }
                if (this.isWorking) {
                    return;
                }
                this.isWorking = true;
                try {
                    const optionsResponse = await $.ajax({
                        url: window.accountHref,
                        type: 'POST',
                        dataType: 'JSON',
                        data: {
                            process: 'passkey_register_options',
                            usid: this.getUsid()
                        }
                    });
                    if (!optionsResponse || !optionsResponse.success) {
                        throw new Error('Could not get registration options');
                    }
                    let credential;
                    try {
                        credential = await navigator.credentials.create({
                            publicKey: window.PublicKeyCredential.parseCreationOptionsFromJSON(optionsResponse.options)
                        });
                    } catch (error) {
                        if (error && error.name === 'InvalidStateError') {
                            window.igPopin.showWarning({
                                message: this.lang.alreadyRegistered
                            });
                            return;
                        }
                        throw error;
                    }
                    if (!credential) {
                        return;
                    }
                    const verifyResponse = await $.ajax({
                        url: window.accountHref,
                        type: 'POST',
                        dataType: 'JSON',
                        data: {
                            process: 'passkey_register_verify',
                            usid: this.getUsid(),
                            credential: JSON.stringify(credential.toJSON())
                        }
                    });
                    if (!verifyResponse || !verifyResponse.success) {
                        throw new Error('Could not verify registration');
                    }
                    this.passkeys.push(verifyResponse.passkey);
                    window.igPopin.showSuccess({
                        message: this.lang.added
                    });
                } catch (error) {
                    if (!error || (error.name !== 'AbortError' && error.name !== 'NotAllowedError')) {
                        window.igPopin.showWarning({
                            message: this.lang.error
                        });
                    }
                } finally {
                    this.isWorking = false;
                }
            }, deletePasskey(passkey) {
                window.igConfirmPopin.show({
                    iconName: 'warning',
                    message: this.lang.confirmDelete,
                    cancelMessage: this.lang.cancel,
                    onConfirm: () => {
                        $.ajax({
                            url: window.accountHref,
                            type: 'POST',
                            dataType: 'JSON',
                            data: {
                                process: 'passkey_delete',
                                id: passkey.id,
                                usid: this.getUsid()
                            }
                        }).done((data) => {
                            if (data && data.success) {
                                this.passkeys = this.passkeys.filter((item) => item.id !== passkey.id);
                            } else {
                                window.igPopin.showWarning({
                                    message: this.lang.error
                                });
                            }
                        });
                    }
                });
            }
        }
    });
});
