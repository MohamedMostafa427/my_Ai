window.usedCodeQuestionAlert = `You need to specify whether you've used the code or not.`;
        window.contact_back_word = 'Back';
        window.contact_confirm_cancel = 'Are you sure you want to cancel this request? The customer support WILL NOT RECEIVE your request and it will be closed automatically.';
        window.contact_confirm_archive = 'You are closing this conversation because your request has been resolved. If you confirm and wish to contact us again, please open a new ticket.';
        window.user_orders = [];
        window.PRODUCT_TYPES = Object.freeze({
            OTHER: 'Other'
        });
        window.isSupportDeactivatedMode = false
        window.supportWaitingTimeContactTypes = [1,3];
        window.attachmentMaxSize = 10485760;
        window.attachmentTooBigMessage = "The maximum weight of your picture can't exceed 10mb. Please try again with a smaller picture";
        window.attachmentTooBigTitle = "Something went wrong";

        defer(function() {
            if (!$('.ig-tickets-row:not(.ig-ticket-archived):first').hasClass('ig-tickets-row-close'))
                $('.ig-tickets-row:not(.ig-ticket-archived):first .ig-tickets-detail').click();
        });
