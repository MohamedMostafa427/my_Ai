$(function() {
    const win = $(window);
    let wait = null;
    let finished = null;
    let currency = window.price_format;
    win.scroll(function() {
        if (!wait && !finished) {
            if ($(document).height() - win.height() == win.scrollTop()) {
                wait = true;
                let pageNumber = $('.topSales').data('page');
                if (!$('.loader').length)
                    $('.topSales').append('<div class="loading icon-loading icon-xs"></div>');
                $.ajax({
                    url: window.location.href,
                    type: 'POST',
                    data: {
                        action: 'getNextBestGames',
                        page: pageNumber,
                        usid: $('meta[name=ig-usid]').attr('content')
                    },
                    dataType: 'JSON'
                }).done(function(data) {
                    if (data.success) {
                        if (data.games) {
                            let games = data.games;
                            $.each(games, function(key, value) {
                                const isDlc = value.is_dlc != 0;
                                const isUp = value.movement > 0;
                                const isDown = value.movement < 0;
                                let $prod = $('<div class="item best">' + '<a class="cover" href="#">' + '<div class="badge' + window.badge + '"></div>' + '<img class="picture"/>' + '<div class="shadow">' + '<div class="discount"></div>' + '<div class="price"></div>' + '</div>' + '</a>' + '<div class="name"></div>' + '</div>');
                                $('<div class="rank"></div>').addClass(isUp ? 'up' : isDown ? 'down' : 'equal').insertBefore($prod.find('.name'));
                                $prod.find('.cover').attr('href', value.prod_url);
                                $prod.find('.discount').text('-' + value.discount + '%').toggle(value.discount > 0);
                                $prod.find('.price').html(currency.replace("%s", value.price));
                                $prod.find('.name').text(value.name);
                                $prod.find('.picture').attr('src', value.prod_img);
                                $prod.find('.picture').attr('alt', value.name);
                                $prod.find('.picture').attr('title', value.name);
                                $prod.appendTo('.topSales');
                            });
                            $('.topSales').data('page', pageNumber + 1);
                        }
                        wait = null;
                    } else {
                        finished = true;
                    }
                    $('.loader').remove();
                });
            }
        }
    });
});
