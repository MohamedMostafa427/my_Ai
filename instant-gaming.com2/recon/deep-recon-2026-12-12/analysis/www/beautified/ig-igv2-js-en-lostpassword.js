var registerError = 0;
$(document).ready(function() {
    if ($("#ig-email").length > 0) {
        $("#ig-email").blur(validateEmail);
    }
    if (!window.grecaptcha && $('.g-recaptcha').length > 0) {
        $.getScript("https://www.google.com/recaptcha/api.js?onload=onRecaptchaCallbackLostPassword&render=explicit");
    }
    initPasswordValidation('#ig-new-password-1');
    $('#ig-newpassword-form').submit(function() {
        return validateNewPassword();
    });
});

function onRecaptchaCallbackLostPassword() {
    const $submitButton = $('#lost-password-submit');
    if ($submitButton.length > 0) {
        $submitButton.data('recaptcha-id', grecaptcha.render('lost-password-submit', {
            'sitekey': '6LcAtSoUAAAAAPGaTTvQstuQa4RwcuPVYMdNUxt6',
            'callback': lostPasswordFormSubmit
        }));
    }
}

function lostPasswordFormSubmit() {
    const $form = $("#ig-lostpassword-form");
    const $button = $('#ig-lostpassword-validate button');
    if (!validateEmail()) {
        return false;
    }
    $button.attr('disabled', true);
    $.post({
        url: $form.attr('action'),
        data: $form.serialize(),
        dataType: 'json'
    }).done(function(response) {
        $button.attr('disabled', false);
        if (typeof grecaptcha != 'undefined' && $('#lost-password-submit').length > 0) {
            grecaptcha.reset();
        }
        if (response.error) {
            alert(response.error);
        } else if (response.confirm && confirm(response.confirm)) {
            $form.append('<input type="hidden" name="confirmUnlinkAccount" value="1" />');
            const recaptchaId = $('#lost-password-submit').data('recaptcha-id');
            if (typeof grecaptcha != 'undefined' && recaptchaId !== undefined) {
                grecaptcha.execute(recaptchaId);
            } else {
                lostPasswordFormSubmit();
            }
        } else if (response.success && response.redirect_to) {
            window.location.href = response.redirect_to;
        }
    });
    return false;
}

function validateEmail() {
    const filter = /^[a-zA-Z0-9]+[a-zA-Z0-9_.+-]*@[a-zA-Z0-9]+([a-zA-Z0-9.-]+[a-zA-Z0-9]+)?\.[a-zA-Z]{2,}/i;
    if (filter.test($("#ig-email").val())) {
        $('#message-email').hide();
        if (registerError == 0 || registerError == 1) {
            $("#ig-lostpassword-message").hide();
            registerError = 0;
        }
        return true;
    }
    registerError = 1;
    $('#message-email').show();
    $("#ig-lostpassword-message").show();
    if (typeof grecaptcha != 'undefined' && $('#lost-password-submit').length > 0) {
        grecaptcha.reset();
    }
    return false;
}
