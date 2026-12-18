var registerError = 0;
$(document).ready(function() {
    $('#ig-register-form').on('keyup change', function(e) {
        let canSubmitRegisterForm = true
        $('#ig-email, #ig-firstname, #ig-lastname, #ig-country, #ig-birthdate, #ig-pass').each(function() {
            if (false === checkEmpty(this, e.target.id === $(this).attr('id'))) {
                canSubmitRegisterForm = false;
            }
        });
        if (e.target.type === 'email' && !validateEmail()) {
            canSubmitRegisterForm = false;
        }
        if (e.target.type === 'password' && !validatePass()) {
            canSubmitRegisterForm = false;
        }
        if (!checkBirthdate()) {
            canSubmitRegisterForm = false;
        }
        if (false === $('#ig-register-terms-input').is(':checked') || ($('input[name=isBelowSixteen]').length > 0 && $('input[name=parental_agreement]').is(':not(:checked)'))) {
            canSubmitRegisterForm = false;
        }
        $('#ajax-register-btn').toggleClass('disabled', canSubmitRegisterForm === false);
    });
    $("#ig-register-terms-input").on('click', function() {
        if ($('#message-agreement').is(':visible')) {
            $('#message-agreement').hide();
            $("#ig-register-message").hide();
            registerError = 0;
            return true;
        }
    });
    $("#ig-register-parents-input").on('click', function() {
        if ($('#message-parents').is(':visible')) {
            $('#message-parents').hide();
            $("#ig-register-message").hide();
            registerError = 0;
            return true;
        }
    });
    $('#ig-birthdate').keydown(function(e) {
        if (typeof e.key != "undefined" && e.key.length == 1 && !/[0-9]|\//.test(e.key))
            return false;
        if (this.value.match(/\/$/) && e.key == '/')
            return false;
        if (typeof e.key != "undefined" && e.key.length == 1 && this.value.length >= 10)
            return false;
        return true;
    }).keyup(function(e) {
        if (typeof e.key != "undefined" && e.key.length == 1 && (this.value.length == 2 || this.value.length == 5))
            this.value += '/';
        return true;
    });
    $('#ig-lostpassword-post-new input[type=password], #login-password, .account input[type=password], .inputs input[type=password]').hideShowPassword(false, true, {
        wrapper: {
            element: '<div>',
            className: 'hide-show-password-wrapper',
            enforceWidth: false,
        },
        toggle: {
            element: '<button type="button">',
            className: 'hide-show-password-toggle',
            touchStyles: {
                pointerEvents: 'none'
            },
            position: 'infer',
            verticalAlign: 'middle',
            offset: 0,
            attr: {
                role: 'button',
                'aria-label': 'Show Password',
                title: 'Show Password',
                tabIndex: 0
            }
        },
    });
    initPasswordValidation('#ig-pass');
});
async
function registerFormSubmit() {
    const $errorContainer = $('#ig-register-error-container');
    $errorContainer.slideUp();
    $('#ig-firstname,#ig-lastname,#ig-country,#ig-birthdate').each(function() {
        checkEmpty(this);
    });
    validateEmail();
    validatePass();
    checkBirthdate();
    let registerError = 0;
    if ($('input[name=agreement]').is(':not(:checked)')) {
        registerError = 1;
        $('#message-agreement').show();
        $("#ig-register-message").show();
    }
    if ($('input[name=parental_agreement]').is(':not(:checked)') && $('input[name=isBelowSixteen]').length > 0) {
        registerError = 1;
        $('#message-parents').show();
        $("#ig-register-message").show();
    }
    const $form = $('#ig-register-form'),
        isAjaxResponse = $form.find('input[name=is_ajax_response]').val() == '1';
    if (registerError == 0 && (isAjaxResponse || $('#ig-register-once').val() == '')) {
        if (!isAjaxResponse) {
            $('#ig-register-once').val('1');
        }
        if (isAjaxResponse) {
            getNonce().then(nonce => {
                $.ajax({
                    method: 'POST',
                    url: $form.attr('action'),
                    data: $form.serialize(),
                    dataType: 'json',
                    headers: {
                        'X-IG-NONCE': nonce
                    },
                    success: function(data) {
                        if ('success' in data) {
                            if (data.success) {
                                window.location = data.redirectionUrl;
                            } else {
                                $errorContainer.text(data.errorMessage);
                                $errorContainer.slideDown();
                            }
                        } else {
                            alert('An unknown error has occurred, please retry or contact the support');
                        }
                        if (typeof grecaptcha != 'undefined') {
                            grecaptcha.reset($('#ajax-register-btn').data('recaptcha-id'));
                        }
                    }
                });
            });
        } else {
            $form.submit();
        }
    } else {
        if (typeof grecaptcha != 'undefined') {
            grecaptcha.reset($('#ajax-register-btn').data('recaptcha-id'));
        }
        registerError = 0;
        return false;
    }
    registerError = 0;
}

function checkEmpty(elem, canDisplayMessage = true) {
    if ($(elem).val() == "" || (this.checkValidity && this.checkValidity() == false)) {
        if (canDisplayMessage) {
            $(elem).toggleClass('error', true);
        }
        return false;
    } else {
        if (canDisplayMessage) {
            $(elem).toggleClass('error', false);
        }
        return true;
    }
}

function validateEmail() {
    var filter = /^[a-zA-Z0-9]+[a-zA-Z0-9_.+-]*@[a-zA-Z0-9]+([a-zA-Z0-9.-]+[a-zA-Z0-9]+)?\.[a-zA-Z]{2,}$/;
    var typofilter = /\.(co[^m]|c[^o]m|com.|ccom|cmp|cin|fe|fre|dw|ft|itc|comar|coim|ti|ocm|cok|xat|conm|copm|con|fe|cpm|vom)$/;
    if (filter.test($("#ig-email").val()) && typofilter.test($("#ig-email").val()) == false) {
        $('#ig-email').toggleClass('error', false);
        return true;
    } else {
        $('#ig-email').toggleClass('error', true);
        return false;
    }
}

function validatePass() {
    if ($("#ig-pass").val().length < MIN_PASSWORD_LENGTH) {
        $('#ig-pass').toggleClass('error', true);
        return false;
    } else {
        $('#ig-pass').toggleClass('error', false);
        return true;
    }
}

function validateNewPassword() {
    $('#message-pass').hide();
    $('#message-pass2').hide();
    if ($("#ig-new-password-1").val().length < MIN_PASSWORD_LENGTH) {
        $('#message-pass').show();
        $("#ig-lostpassword-message").show();
        return false;
    }
    if ($("#ig-new-password-1").val() != $("#ig-new-password-2").val()) {
        $('#message-pass2').show();
        $("#ig-lostpassword-message").show();
        return false;
    }
    $("#ig-lostpassword-message").hide();
    return true;
}

function checkBirthdate() {
    let $birthfield = $('#ig-birthdate');
    $birthfield.toggleClass('error', false);
    try {
        if (0 === $birthfield.val().length) {
            return true;
        }
        let matches = $birthfield.val().trim().match(/(\d{2})\/(\d{2})\/(\d{4})/);
        if (!matches) {
            throw new Error('Invalid birthdate format');
        }
        let stdEnglishBirthdate = $birthfield.val().trim().replace(/^(\d{2})\/(\d{2})\/(\d{4})$/, "$3-$2-$1");
        let dateObject = new Date(stdEnglishBirthdate);
        if (isNaN(dateObject)) {
            throw new Error('Invalid birthdate format');
        }
        if (dateObject > new Date()) {
            throw new Error('Birthdate cannot be in the future');
        }
        let sixteenthBirthday = new Date(parseInt(matches[3], 10) + 16, parseInt(matches[2], 10) - 1, parseInt(matches[1], 10));
        if (sixteenthBirthday > new Date()) {
            if ($('input[name=isBelowSixteen]').length == 0) {
                $('<input type="hidden" name="isBelowSixteen" value="1">').insertAfter($('#ig-register-once'));
            }
            $('#ig-register-parents').show();
            let parentalConsentCheckbox = $('#ig-register-parents').find('input[type=checkbox]');
            parentalConsentCheckbox.show().prop('required', true);
            if (!parentalConsentCheckbox.is(':checked')) {
                return false;
            }
        } else {
            if ($('input[name=isBelowSixteen]').length > 0) {
                $('input[name=isBelowSixteen]').remove();
            }
            $('#ig-register-parents').hide();
        }
    } catch (e) {
        console.log(e);
        $birthfield.toggleClass('error', true);
        return false;
    }
    return true;
}
