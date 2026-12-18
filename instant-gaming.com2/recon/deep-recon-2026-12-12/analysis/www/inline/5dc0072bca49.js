defer(function () {
                $('.mini-faq .item .answer.readable a').on('click', function(e) {
                    e.stopPropagation();
                });

                $('.mini-faq .item').on('click', function() {
                    if ($(this).hasClass('display')) {
                        $(this).find('.answer').slideUp(100, function() {
                            $(this).closest('.item').removeClass('display');
                        });

                        return;
                    }

                    $('.mini-faq .item.display .answer').slideUp(100);
                    $('.mini-faq .item.display').removeClass('display');

                    $(this).find('.answer').slideDown(100);
                    $(this).addClass('display');
                });
            })
