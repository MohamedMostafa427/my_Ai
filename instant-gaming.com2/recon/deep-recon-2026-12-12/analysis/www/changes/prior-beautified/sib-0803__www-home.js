$(document).ready(function() {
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
                $feedback.fadeOut(300, function() {
                    $(this).remove();
                });
            }
        });
    });
    const $description = $('.listing-feedbacks .item .text');
    $description.each(function() {
        const $this = $(this);
        if ($this.height() > 60) {
            $this.addClass('readmore').on('click', function() {
                $(this).toggleClass('in');
            });
        }
    });
});;
$(document).ready(function() {
    $('.reviews-panel, .reviews-container').on('click', '.ig-product-review-delete', function() {
        var $review = $(this).closest('.item');
        var reviewId = $review.data('reviewid');
        $.ajax({
            url: window.location.href,
            type: 'POST',
            data: {
                action2: 'delete_review_admin',
                review_id: reviewId,
                usid: $('meta[name=ig-usid]').attr('content')
            },
            dataType: 'json'
        }).done(function(data) {
            if (data.success)
                $review.fadeOut();
        });
    });
});
