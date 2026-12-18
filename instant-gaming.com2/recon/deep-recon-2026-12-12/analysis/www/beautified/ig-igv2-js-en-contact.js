$(document).ready(function() {
    const $logInBlock = $('#contact-login-block');
    const isLoggedIn = window.user.isAuthenticated;
    const isSupportDeactivatedMode = window.isSupportDeactivatedMode;
    const urlParams = new URLSearchParams(window.location.search);
    if (isLoggedIn) {
        const threadId = urlParams.get('open-thread');
        if (null !== threadId) {
            const $element = $('#thread-' + threadId);
            if ($element.length > 0) {
                $('html, body').animate({
                    scrollTop: $element.offset().top
                });
                $element.find('div.message.ig-tickets-msg-row').removeClass('ig-tickets-msg-row');
            }
        }
    }
    $('.ig-tickets-row').on('click', '.ig-tickets-detail', function() {
        let message = $(this).parent().find('.message');
        let iconArrow = $(this).parent().find('.icon-arrow');
        message.toggleClass('ig-tickets-msg-row');
        iconArrow.toggleClass('ig-tickets-arrow');
        if (message.hasClass('message ig-tickets-msg-row')) {
            $(this).closest('.ig-tickets-row').find('form').first().hide()
        }
    });
    $("#ig-contact-form").submit(function() {
        if (('refund' == $('#ig-contact-tag').val())) {
            let usedCodeInput = $('input[name=contact_code_used][value=yes]'),
                unusedCodeInput = $('input[name=contact_code_used][value=no]');
            if (!usedCodeInput.is(':checked') && !unusedCodeInput.is(':checked')) {
                alert(window.usedCodeQuestionAlert);
                $('.used-code-question').pulse({
                    times: 4,
                    duration: 200
                });
                return false;
            }
            let selectedInputValue = usedCodeInput.is(':checked') ? usedCodeInput.val() : unusedCodeInput.val();
            $('#ig-post1').val('Code used: ' + selectedInputValue.toUpperCase() + '\n \n' + $('#ig-post1').val());
        }
        if ($(this).data('clicked')) {
            return false;
        }
        $(this).data('clicked', true);
        $(this).find('input[type=submit]').css('opacity', 0.5);
        return true;
    });
    $('.button-submit').click(function() {
        $(this).closest('form').submit();
    });
    $('.ig-archived-messages').click(function() {
        $('.ig-ticket-archived').each(function() {
            if ($(this).hasClass('onshow')) {
                $(this).css('display', 'none');
                $(this).removeClass('onshow');
            } else {
                $(this).css('display', 'block');
                $(this).addClass('onshow');
            }
        });
    });
    $('#ig-ticket-table').on("click", ".ig-tickets-detail", function() {
        var tmp = $(this).attr('id').split('-');
        var thread_id = tmp[1];
        $('.ig-tickets-msg-' + thread_id).toggle();
        $('#ig-tickets-reply-row-' + thread_id).toggle();
        return false;
    });

    function toggleSupportWaitingTime(contactType) {
        var canShow = window.supportWaitingTimeContactTypes.indexOf(parseInt(contactType, 10)) !== -1;
        $('#support-waiting-time').toggleClass('hidden', !canShow);
    }

    function renderArticle($li) {
        var $articles = $('#ig-support-articles');
        $articles.empty();
        $articles.append($('<div class="header-support only-header header-back"><div class="button button-secondary button-round button-m button-back"><div class="icon-arrow icon-xs"></div></div>' + window.contact_back_word + '</div>'));
        if (isSupportDeactivatedMode && 'undefined' !== typeof $li.data('is-show-warning')) {
            $('#deactivated-support-warning').removeClass('hidden');
        } else if ($li.data('show-form') == 1) {
            isLoggedIn ? $('#ig-contact-form').show() : $logInBlock.show();
        }
        if (!isSupportDeactivatedMode && $li.data('has-high-response-time')) {
            $('#high-response-time-warning').removeClass('hidden');
        }
        if ($li.find('.message-prefill').length > 0) {
            $('#ig-contact-form textarea').val($li.find('.message-prefill').html().replace(/<br>/g, "\n"));
        } else {
            $('#ig-contact-form textarea').val(null);
        }
        if ($li.data('contact-type'))
            $('#ig-type').val($li.data('contact-type'));
        $('#ig-attachment').prop('required', $li.data('need-file'));
        $('#ig-contact-file-optional').toggle($li.data('need-file') == false);
        var contact_tag = $li.data('contact-tag');
        $('#ig-contact-tag').val(contact_tag);
        if (isSupportDeactivatedMode) {
            $('#ig-article-id').val($li.data('article-id'));
        }
        $('#ig-contact-type').val($li.data('contact-type'));
        toggleSupportWaitingTime($li.data('contact-type'));
        if ('refund' == contact_tag) {
            $('.used-code-question').show();
        } else {
            $('.used-code-question').hide();
        }
        const $selectGame = $('#ig-contact-select-game');
        const hasOrderSelection = !!$li.data('has-order-selection');
        const hasPendingVerificationOrderSelection = hasOrderSelection && !!$li.data('has-pending-verification-order-selection');
        const $activeOrder = hasPendingVerificationOrderSelection ? $('#ig-contact-pending-verification-order') : $('#ig-contact-order');
        if (hasOrderSelection && $selectGame.length > 0) {
            $('#ig-contact-game-step-1').toggle(!hasPendingVerificationOrderSelection);
            $('#ig-contact-game-step-1-pending-verification').toggle(hasPendingVerificationOrderSelection);
            $('#ig-contact-order,#ig-contact-pending-verification-order').not($activeOrder).prop('disabled', true);
            $selectGame.show();
            if ($activeOrder.length === 0) {
                $('#ig-contact-normal-fields').hide();
            } else {
                $activeOrder.prop('disabled', false).trigger('change');
            }
        } else {
            $selectGame.hide();
            $('#ig-contact-pending-verification-order').prop('disabled', true);
            $('#ig-contact-order').prop('disabled', false);
            $('#ig-contact-normal-fields').show();
        }
        $li.find('p').css('display', 'block');
        $articles.append($li);
        $('#ig-attachment').val(null);
        $('#ig-confirm-document-letters').hide();
        $('#ig-contact-validate input').removeClass('disabled').prop('disabled', false);
        window.history.pushState('', '', window.location.pathname + '?goto_article=' + $li.data('parent-id') + ',' + $li.data('article-id'));
        $("#article-icon").remove();
        const $logInBtn = document.getElementById('sign-in-btn');
        if (null !== $logInBtn) {
            $logInBtn.href = window.location.href;
        }
    }
    var supportParentStack = [];
    $('#ig-support-articles').on("click", ".header-support", function() {
        const $deactivatedWarningBlock = $('#deactivated-support-warning');
        if (isSupportDeactivatedMode && $deactivatedWarningBlock.length > 0 && !$deactivatedWarningBlock.hasClass('hidden')) {
            $deactivatedWarningBlock.addClass('hidden');
        } else {
            isLoggedIn ? $('#ig-contact-form,#ig-contact-help-view-form').hide() : $logInBlock.hide();
        }
        var art_id = $(this).data('article-id');
        if ($(this).hasClass('header-back')) {
            art_id = supportParentStack.pop();
            $('#high-response-time-warning').addClass('hidden');
        } else {
            supportParentStack.push($(this).data('parent-id'));
        }
        if ($(this).hasClass('only-header')) {
            $.ajax({
                type: 'GET',
                url: window.location.href,
                data: {
                    parent_article_id: art_id
                },
                dataType: 'JSON',
                success: function(data) {
                    var has_youtube = false;
                    var $articles = $('#ig-support-articles');
                    const urlParams = new URLSearchParams(window.location.search);
                    $articles.empty();
                    $('#support-waiting-time').addClass('hidden');
                    if (supportParentStack.length > 0)
                        $articles.append($('<div class="header-support only-header header-back"><div class="button button-secondary button-round button-m button-back"><div class="icon-arrow icon-xs"></div></div>' + window.contact_back_word + '</div><hr>'));
                    for (var i = 0; i < data.length; i++) {
                        var article = data[i];
                        var $li = $('<li>').addClass('header-support').data('parent-id', art_id).data('article-id', article.id).data('show-form', article.show_form).data('has-order-selection', article.has_order_selection).data('has-pending-verification-order-selection', article.has_pending_verification_order_selection).data('has-high-response-time', article.has_high_response_time).data('contact-type', article.contact_type).data('contact-tag', article.contact_tag).data('need-file', article.need_file == 1);
                        if (article.parent_article === null || art_id === 0) {
                            $li.addClass('parent');
                            $('#ig-support-articles').addClass('wide');
                            $('#article-icon').show();
                            if (article.icon !== null) {
                                $li.append('<picture id="article-icon"><img src="/themes/igv2/modules/contact/images/tile-' + article.icon + '.svg" class="tile-icon" alt=""></picture>');
                            }
                        } else {
                            $li.removeClass('parent');
                            $('#ig-support-articles').removeClass('wide');
                            $('#article-icon').hide();
                        }
                        if (isSupportDeactivatedMode && 'undefined' !== typeof article.is_show_warning && article.is_show_warning) {
                            $li.data('is-show-warning', article.is_show_warning);
                        }
                        $li.append($('<div class="align">')).append($('<a class="button button-secondary button-round button-m" href="javascript:void(null);"><div class="icon-arrow icon-xs">'));
                        $li.find('.align').append($('<h3>').text(article.header));
                        if (article.subtitle)
                            $li.find('.align').append($('<span>').text(article.subtitle));
                        if (article.message)
                            $li.find('.align').append($('<p style="display: none">').html(article.message));
                        else
                            $li.addClass('only-header');
                        if (article.header == 'Youtube')
                            has_youtube = true;
                        if (article.highlighted)
                            $li.addClass('highlighted');
                        $articles.append($li).append('<hr>');
                    }
                    window.history.pushState('', '', window.location.pathname);
                }
            });
        } else {
            var $li = $(this).clone(true).removeClass('header-support').addClass('latest');
            $li.removeClass("parent");
            $('#ig-support-articles').removeClass('wide');
            renderArticle($li);
        }
        let scrollDestination = $('#ig-create-ticket').position().top - 100;
        if ($(document).scrollTop() > scrollDestination) {
            $(document).scrollTop(scrollDestination);
        }
        return false;
    });
    $('#ig-attachment').change(function() {
        if (this.files.length > 0 && this.files[0].size > window.attachmentMaxSize) {
            $(this).val(null);
            window.igPopin.showWarning({
                title: window.attachmentTooBigTitle,
                message: window.attachmentTooBigMessage
            });
            return;
        }
        if ($('#ig-contact-tag').val() == 'pending_verification' && $('#ig-confirm-document-letters').length > 0) {
            $('#ig-confirm-document-letters').show();
            $('#ig-contact-validate input').addClass('disabled').prop('disabled', true);
        }
    });
    $('input[name=ig-confirm-document-radio]').click(function() {
        if ($(this).val() == 'yes') {
            $('#ig-contact-validate input').removeClass('disabled').prop('disabled', false);
        } else {
            $('#ig-contact-validate input').addClass('disabled').prop('disabled', true);
        }
    });
    $('#ig-contact-help-view-form a').click(function() {
        if (isLoggedIn) {
            $('#ig-contact-form').show();
            $('#ig-contact-help-view-form').hide();
            return false;
        }
        $logInBlock.show();
        return false;
    });
    $('#ig-contact-order,#ig-contact-pending-verification-order').change(function() {
        if ($(this).prop('disabled')) {
            return;
        }
        if ($(this).val() !== '' && $(this).val() !== null) {
            $('#ig-contact-normal-fields').show();
        } else {
            $('#ig-contact-normal-fields').hide();
        }
    });

    function loadArticle(parent_id, art_id) {
        supportParentStack.push(0);
        $.ajax({
            type: 'GET',
            url: window.location.href,
            data: {
                article_id: art_id,
                parent_article_id: parent_id
            },
            dataType: 'JSON',
            success: function(data) {
                const $articles = $('#ig-support-articles');
                $articles.empty();
                if (supportParentStack.length > 0) {
                    $articles.append($('<div class="header-support only-header header-back"><div class="button button-secondary button-round button-m button-back"><div class="icon-arrow icon-xs"></div></div>' + window.contact_back_word + '</div><hr>'));
                }
                for (let i = 0; i < data.length; i++) {
                    let article = data[i];
                    if (article.id == art_id) {
                        const $li = $('<li class="latest">').data('parent-id', parent_id).data('article-id', article.id).data('show-form', article.show_form).data('has-order-selection', article.has_order_selection).data('has-pending-verification-order-selection', article.has_pending_verification_order_selection).data('has-high-response-time', article.has_high_response_time).data('contact-type', article.contact_type).data('contact-tag', article.contact_tag).data('need-file', article.need_file == '1');
                        if (isSupportDeactivatedMode && 'undefined' !== typeof article.is_show_warning && article.is_show_warning) {
                            $li.data('is-show-warning', article.is_show_warning);
                        }
                        $li.append($('<div class="align">'));
                        $li.find('.align').append($('<h3>').text(article.header));
                        if (article.subtitle) {
                            $li.find('.align').append($('<span>').text(article.subtitle));
                        }
                        if (article.message) {
                            $li.find('.align').append($('<p style="display: none">').html(article.message));
                        }
                        renderArticle($li);
                    }
                }
            }
        });
    }
    window.loadArticle = loadArticle;
    const gotoArticle = urlParams.get('goto_article');
    if (null !== gotoArticle && /^\d+(?:,\d+)+$/.test(gotoArticle)) {
        const articleIds = gotoArticle.split(',');
        loadArticle(parseInt(articleIds[0], 10), parseInt(articleIds[1], 10));
    }
    $('input.ig-tickets-reply-sub').click(function() {
        if ($(this).attr('disable'))
            return false;
        $(this).attr('disable', true);
    });
    $('.ig-archived-messages').click(function() {
        $('#ig-ticket-table').toggleClass('ig-show-archived');
        return false;
    });
});
