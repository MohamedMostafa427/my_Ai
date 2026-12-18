defer(function() {
            $('.show-more-categories').click(function () {
                $(this).toggleClass('button-hover');

                var items = $('.listing-categories .item').not('.best')
                if (items.is(':visible')) {
                    items.hide();
                } else {
                    items.fadeIn();
                }

                if ($(this).hasClass("button-hover")) {
                    $('html, body').animate({
                        scrollTop: $(".categories-container").offset().top - 120
                    }, 500, 'easeOutQuint');
                }
                return false;
            });
        });
