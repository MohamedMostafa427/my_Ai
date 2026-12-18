$(function() {
    $('.ig-profile-friends-confirm').click(function() {
        let $this = $(this);
        $.ajax({
            url: $this.attr('href'),
            method: 'POST',
            data: {
                process: 'confirm_friend',
                friend: $this.data('friend-user-id'),
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'JSON',
            success: function(response) {
                if (response.success) {
                    if ($this.attr('id') == 'ig-profile-main-panel-addfriend') {
                        $this.addClass('friend-added');
                        let $span = $this.find('span');
                        $span.text($span.data('text-remove'));
                    } else {
                        let $ctn = $this.closest('.ig-profile-avatar-friends-container');
                        $ctn.find('.ig-profile-friends-refuse').remove();
                        $ctn.find('span:first').insertAfter($ctn.find('.ig-avatar-circle-container'));
                        $ctn.appendTo('#ig-profile-section-friends');
                        $this.remove();
                        $('#ig-profile-friends-empty').remove();
                        if ($('#ig-profile-pendingrequests-container .ig-profile-avatar-friends-container').length == 0) {
                            $('#ig-profile-pendingrequests-container').slideUp();
                            $('#friend-notification').remove();
                        }
                        let counter = parseInt($('#ig-profile-friends-counter').text());
                        $('#ig-profile-friends-counter').text(counter + 1);
                    }
                    updateNotifications();
                }
                location.reload();
            }
        });
        return false;
    });
    $('.ig-profile-friends-refuse').click(function() {
        let $this = $(this);
        $.ajax({
            url: $this.attr('href'),
            method: 'POST',
            data: {
                process: 'refuse_friend',
                friend: $this.data('friend-user-id'),
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'JSON',
            success: function(response) {
                if (response.success) {
                    $this.closest('.ig-profile-avatar-friends-container').remove();
                    if ($('#ig-profile-pendingrequests-container .ig-profile-avatar-friends-container').length === 0) {
                        $('#ig-profile-pendingrequests-container').slideUp();
                        $('#friend-notification').remove();
                    }
                    updateNotifications();
                }
                location.reload();
            }
        });
        return false;
    });

    function updateNotifications() {
        let notif = $('.login-container').find('.notification').remove();
    }
});;
$(function() {
    $('#ig-profile-games-more').click(function() {
        let $this = $(this);
        let $container = $this.closest('.more-container');
        let page = $this.data('page');
        if (!page) {
            page = 1;
        }
        $.ajax({
            url: window.location.pathname,
            method: 'POST',
            data: {
                process: 'getUserGames',
                page: page + 1,
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'JSON',
            success: function(response) {
                if (response && response.success && response.html) {
                    $('#ig-profile-section-games').append(response.html);
                }
                if (!response || !response.success || !response.hasMore) {
                    $container.hide();
                }
            }
        });
        $this.data('page', page + 1);
        return false;
    });
    $('#ig-profile-friends-more').click(function() {
        let $this = $(this);
        let page = $this.data('page');
        if (!page) {
            page = 1;
        }
        $.ajax({
            url: $this.attr('href'),
            method: 'POST',
            data: {
                process: 'getFriends',
                page: page + 1,
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'JSON',
            success: function(response) {
                if (response && response.length > 0) {
                    let friends = response.map(function(friend) {
                        const $imageContainer = `<a class="avatar"href="${friend.profile_url}"><img class="ig-avatar"data-src="${friend.avatar}"src="/themes/igv2/images/avatar2.svg"onload="lazyLoadImage(this)"></a>`;
                        const $nickname = `<span class="name">${friend.nickname}</span>`;
                        const $points = `<span class="points">${window.achievmentsLevelDefine}${friend.uap}</span>`;
                        let barlineColor = 'red';
                        if (friend.uap >= 50) {
                            barlineColor = 'green';
                        } else if (friend.uap >= 20) {
                            barlineColor = 'orange';
                        }
                        const $barline = `<span class="barline ${barlineColor}"><span class="filler"style="width:${friend.uap}%"></span></span>`;
                        const $nicknameContainer = `<div class="nickname">${$nickname}${$points}${$barline}</div>`;
                        const $friendContainer = `<div class="item ig-profile-avatar-friends-container">${$imageContainer}${$nicknameContainer}</div>`;
                        return $friendContainer;
                    });
                    $('#ig-profile-section-friends').append(friends).append($('.more-container'));
                }
                if (!response || response.length < 100) {
                    $this.hide();
                }
            }
        });
        $this.data('page', page + 1);
        return false;
    });
    $('#ig-profile-main-panel-addfriend').click(function() {
        let $this = $(this);
        if (!$this.is('.add-friend, .friend-added, .ig-profile-friends-confirm')) {
            return false;
        }
        let data = {
            process: 'remove_friend',
            usid: $('meta[name=ig-usid]').attr('content')
        }
        if ($this.hasClass('add-friend')) {
            data.process = 'add_friend';
        } else if ($this.hasClass('ig-profile-friends-confirm')) {
            data.process = 'confirm_friend';
            data.friend = $this.data('friend-user-id');
        }
        $.ajax({
            url: window.location.href,
            method: 'POST',
            data: data,
            dataType: 'JSON',
            success: function(response) {
                if (response.success) {
                    const $span = $this.find('span');
                    switch (data.process) {
                        case 'add_friend':
                            $this.addClass('friendship-pending-request').removeClass('add-friend');
                            $span.html('<div class="icon-pending icon-xs"></div>' + $span.data('text-pending'));
                            break;
                        case 'confirm_friend':
                            $this.addClass('friend-added').removeClass('ig-profile-friends-confirm');
                            $span.html('<div class="icon-delete icon-xs"></div>' + $span.data('text-remove'));
                            break;
                        default:
                            $this.removeClass('friend-added').addClass('add-friend');
                            $span.html('<div class="icon-friend icon-xs"></div>' + $span.data('text-add'));
                    }
                } else {
                    if (response.message) {
                        alert(response.message);
                    }
                }
            }
        });
        return false;
    });
    $('#ig-profile-main-panel').on('click', '.friendship-pending-request', function(e) {
        e.preventDefault();
    });
    $('.ig-profile-toggle-switch').change(function() {
        let $this = $(this);
        $.ajax({
            url: window.location.href,
            method: 'POST',
            data: {
                process: "update_profile_settings",
                setting: $this.attr('name'),
                value: $this.is(':checked') ? 0 : 1,
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'JSON',
            success: function(response) {
                if (response.error) {
                    alert(response.error);
                }
            }
        });
        return true;
    });
    $('.ig-profile-link-info .ig-profile-edit').click(function() {
        $.fancybox.open({
            src: '#ig-customize-afflink-popup',
            animationDuration: 0,
            touch: false,
            autoFocus: false
        });
        return false;
    });
    $('#ig-customize-afflink-popup form').submit(function() {
        if ($('#ig-customize-afflink-popup .button').hasClass('disabled')) {
            return false;
        }
        $.ajax({
            url: $('.ig-logged-link-credits').prop('href'),
            type: 'POST',
            data: $(this).closest('form').serialize() + "&process=change_rname",
            dataType: 'json',
            success: function(res) {
                if (res.error) {
                    $('.ig-customize-afflink-error').text(res.error).show();
                } else {
                    window.location.href = res.new_public_page_url;
                }
            }
        });
        return false;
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
    window.check_twitch_achievement = function(twitchToken) {
        if (!twitchToken || !twitchToken.length) {
            alert("Connection to Twitch failed !");
            return false;
        }
        const {
            api, chat, chatConstants
        } = new TwitchJs({
            token: twitchToken,
            clientId: TWITCH_CLIENT_ID
        });
        api.get('users').then(user_response => {
            api.get('users/?login=' + window.twitch_channel).then(channel_response => {
                api.get('channels/followed?user_id=' + user_response.data[0].id + '&broadcaster_id=' + channel_response.data[0].id).then(follow_response => {
                    if (follow_response.total > 0 && follow_response.data.length > 0) {
                        $.ajax({
                            url: '/' + window.user.lang + '/user/me',
                            type: 'POST',
                            data: {
                                process: 'verify_twitch_follow',
                                user_id: user_response.data[0].id,
                                twitch_token: twitchToken,
                                channel_id: channel_response.data[0].id,
                                usid: $('meta[name=ig-usid]').attr('content')
                            },
                            dataType: 'JSON',
                            success: function(res) {
                                if (res.success) {
                                    window.location.reload();
                                    return true;
                                } else {
                                    alert(res.error);
                                }
                            }
                        });
                    } else {
                        alert('Please follow us on Twitch and click again !');
                        window.open('https://twitch.tv/' + window.twitch_channel, '_blank');
                    }
                }).catch(message => alert('There was an error checking your Twitch follows.'));
            }).catch(message => alert('There was an error checking your Twitch follows.'));
        }).catch(message => alert('There was an error checking your Twitch follows.'));
        return true;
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
    $('.ig-profile-achievement25.ig-profile-achievement-unactive').click(function() {
        loadTwitchSDK(login_with_twitch);
        return false;
    });
    $('.ig-profile-achievement31.ig-profile-achievement-unactive').click(function() {
        window.location.href = 'https://www.instant-gaming.com/discord/';
        return true;
    });
    $('.ig-profile-achievement27.ig-profile-achievement-unactive').click(function() {
        $(this).prop('target', '_blank');
        if (navigator.userAgent.indexOf("Firefox") != -1) {
            window.open('https://addons.mozilla.org/en-US/firefox/addon/instant-gaming/', '_blank');
        } else {
            window.open('https://chrome.google.com/webstore/detail/instant-gaming/lbnoedlobifdhbpjkcfhcbdcjhampmne', '_blank');
        }
        return true;
    });
    $('.ig-profile-achievement32').click(function() {
        if (!$(this).hasClass('ig-profile-achievement-unactive')) {
            return false;
        }
        window.open('https://news.instant-gaming.com/', '_blank');
        return true;
    });
    $('.ig-profile-achievement12,.ig-profile-achievement13,.ig-profile-achievement29,.ig-profile-achievement30,.ig-profile-achievement31').click(function() {
        if (!$(this).hasClass('ig-profile-achievement-unactive') || !$(this).attr('class').match(/\d+/g)) {
            return false;
        }
        let achievementId = parseInt($(this).attr('class').match(/\d+/g)[0]);
        let achievements = [{
            id: 12,
            process: 'facebook_achievement',
            url: 'https://www.facebook.com/' + window.facebook_page
        }, {
            id: 13,
            process: 'twitter_achievement',
            url: 'https://x.com/' + window.twitter_page
        }, {
            id: 29,
            process: 'youtube_achievement',
            url: 'https://www.youtube.com/' + window.youtube_channel
        }, {
            id: 30,
            process: 'instagram_achievement',
            url: 'https://www.instagram.com/' + window.instagram_page + '/'
        }, {
            id: 31,
            process: 'discord_achievement',
            url: window.discord_channel
        }];
        let currentAchievement = achievements.find((achievement) => {
            return achievementId === achievement.id;
        });
        if (!currentAchievement) {
            return false;
        }
        window.open(currentAchievement.url);
        setTimeout(function() {
            $.ajax({
                url: window.location.href,
                method: 'POST',
                data: {
                    usid: $('meta[name=ig-usid]').attr('content'),
                    process: currentAchievement.process
                },
                dataType: 'JSON'
            }).done(function() {
                window.location.reload();
            });
        }, 2000);
        return false;
    });
    const FEEDBACK_BAN_LANG = {
        ban: 'Ban this user',
        unban: 'Unban this user',
        confirmBan: 'Are you sure you want to ban %s from posting any feedback on the site?' + ' This action can be reverted from the BO',
        confirmUnban: 'Are you sure you want to let %s post feedback on the site again?',
        cancel: 'Cancel'
    };
    $('.profile-feedback-ban').click(function() {
        let $button = $(this);
        let isBanned = '1' === String($button.data('banned'));
        window.igConfirmPopin.show({
            iconName: 'warning',
            message: (isBanned ? FEEDBACK_BAN_LANG.confirmUnban : FEEDBACK_BAN_LANG.confirmBan).replace('%s', window.igSanitizeHtml($button.data('nickname'))),
            cancelMessage: FEEDBACK_BAN_LANG.cancel,
            onConfirm: function() {
                $.ajax({
                    url: window.location.href,
                    method: 'POST',
                    data: {
                        process: 'toggle_feedback_ban',
                        usid: $('meta[name=ig-usid]').attr('content')
                    },
                    dataType: 'JSON',
                    success: function(response) {
                        if (!response || !response.success) {
                            window.igPopin.showWarning({
                                message: (response && response.error) || 'Error'
                            });
                            return;
                        }
                        $button.data('banned', response.is_banned ? '1' : '0');
                        $button.find('span').text(response.is_banned ? FEEDBACK_BAN_LANG.unban : FEEDBACK_BAN_LANG.ban);
                    }
                });
            }
        });
        return false;
    });
    if (window.location.hash && window.location.hash.length > 0) {
        let page_params = Array.from(new URLSearchParams(location.hash.substring(1)).keys()).reduce((sum, value, index, arr) => {
            return Object.assign({
                [value]: new URLSearchParams(location.hash.substring(1)).get(value)
            }, sum);
        }, {});
        if (page_params.access_token) {
            if ($('.ig-profile-achievement25').hasClass('ig-profile-achievement-unactive')) {
                loadTwitchSDK(function() {
                    check_twitch_achievement(page_params.access_token);
                });
            }
        }
    }
});
