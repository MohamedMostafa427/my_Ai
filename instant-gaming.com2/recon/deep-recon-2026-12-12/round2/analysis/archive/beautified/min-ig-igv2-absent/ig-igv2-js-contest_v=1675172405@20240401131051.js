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
  },
  extInterval = null;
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
       if (window.validateTwitterData.verified) {
        if (isSpecialContest) {
         $('.ig-contest-like-ig').find('a').addClass('participated').fadeIn(600);
        } else {
         $('.ig-contest-social-partner-tw').addClass('participated').fadeIn(600);
        }
        stepValidator(true);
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
  if (null !== extInterval) {
   clearInterval(extInterval);
   extInterval = null;
  }
  extInterval = setInterval(function() {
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
     clearInterval(extInterval);
     extInterval = null;
    } else {
     $this.removeClass('participated').data('disabled', false);
     if (i == 36 || data.error) {
      clearInterval(extInterval);
      extInterval = null;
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
     $confirmButton.removeClass('disabled').addClass('ready').prop('disabled', false)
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