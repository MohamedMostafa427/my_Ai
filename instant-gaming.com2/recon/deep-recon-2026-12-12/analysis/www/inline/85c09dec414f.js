defer(function () {
                $('.tag-time').each(function() {
                    let timestamp = $(this).data('time');

                    $(this).text(moment(timestamp * 1000).fromNow());
                });
            });
