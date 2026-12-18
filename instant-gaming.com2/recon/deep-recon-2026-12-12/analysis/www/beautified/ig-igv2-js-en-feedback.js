$(document).ready(function() {
    $('#ig-feedback-next a').click(function() {
        let start = $('#ig-feedback-start').val();
        $.ajax({
            type: "POST",
            url: window.location.href,
            data: {
                action: 'loadFeedbacks',
                start: start,
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: "JSON"
        }).done(function(data) {
            if (data.comments) {
                $.each(data.comments, function(index, comment) {
                    let $feedback = $('#feedback-bloc-template').clone().attr('id', null).attr('data-feedbackid', comment.id);
                    $feedback.find('.name').attr('href', comment.url).html(comment.name);
                    $feedback.find('.stars').css('width', (comment.rank * window.star_width) + 'px');
                    $feedback.find('.user').html(comment.date);
                    $feedback.find('.com').html(comment.post);
                    if ('IMG' === $feedback.find('.ig-comment-cover-list').prop('tagName')) {
                        $feedback.find('.ig-comment-cover-list').attr('src', comment.img).attr('alt', comment.small_name).attr('title', comment.name);
                    } else {
                        $feedback.find('.ig-comment-cover-list').css('background-image', 'url(' + comment.img + ')');
                    }
                    $('#feedback-list').append($feedback);
                });
            }
            if ('no' === data.next) {
                $('#ig-feedback-next').hide();
            }
            if (data.start) {
                $('#ig-feedback-start').val(data.start);
            }
        });
        return false;
    });
    $('.listing-feedbacks').on('click', '.ig-product-feedback-delete', function() {
        let $feedback = $(this).parent();
        $.ajax({
            url: window.location.href,
            type: 'POST',
            data: {
                action: 'delete_feedback_admin',
                feedback_id: $feedback.data('feedbackid'),
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'JSON'
        }).done(function(data) {
            if (data.success) {
                $feedback.fadeOut();
            }
        });
    });
    const $description = $('.listing-feedbacks .item .text');
    $description.each(function() {
        if ($(this).height() > 60) {
            $(this).addClass('readmore').on('click', function() {
                $(this).toggleClass('in');
            });
        }
    });
});
