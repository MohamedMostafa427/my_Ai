$(function() {
    function compareNumbers(attribute, direction) {
        return function(a, b) {
            return direction * (Number(a.getAttribute(attribute)) - Number(b.getAttribute(attribute)));
        };
    }

    function compareReleaseDates(direction) {
        const compareFarRelease = compareNumbers('data-sort-far-release', 1);
        const compareAvailDate = compareNumbers('data-sort-avail-date', direction);
        return function(a, b) {
            return compareFarRelease(a, b) || compareAvailDate(a, b);
        };
    }

    function compareNames(direction) {
        return function(a, b) {
            return direction * a.getAttribute('data-sort-name').localeCompare(b.getAttribute('data-sort-name'), undefined, {
                sensitivity: 'base'
            });
        };
    }
    const comparatorsBySortType = {
        'added_at_desc': compareNumbers('data-sort-added-at', -1),
        'added_at_asc': compareNumbers('data-sort-added-at', 1),
        'price_asc': compareNumbers('data-sort-price', 1),
        'price_desc': compareNumbers('data-sort-price', -1),
        'release_date_desc': compareReleaseDates(-1),
        'release_date_asc': compareReleaseDates(1),
        'name_asc': compareNames(1),
        'name_desc': compareNames(-1)
    };
    const $wishlistContainer = $('.wishlist');
    const $productList = $wishlistContainer.find('.listing-items');
    const $sortBySelect = $('#ig-wishlist-sortby');
    const $hideOutOfStockCheckbox = $('#ig-wishlist-hide-out-of-stock');
    const $viewToggleButtons = $wishlistContainer.find('.wishlist-view-button');

    function saveDisplaySettings(viewType) {
        const displaySettings = {
            process: 'update_wishlist_display',
            usid: $('meta[name=ig-usid]').attr('content'),
            sort: $sortBySelect.val(),
            hide_out_of_stock: $hideOutOfStockCheckbox.is(':checked') ? 1 : 0
        };
        if (viewType) {
            displaySettings.view = viewType;
        }
        $.ajax({
            url: window.location.href,
            type: 'POST',
            data: displaySettings,
            dataType: 'json'
        }).done(function(res) {
            if (!res.success) {
                window.igPopin.showWarning({
                    message: window.wishlistLang.displayNotSaved
                });
            }
        }).fail(function() {
            window.igPopin.showWarning({
                message: window.wishlistLang.displayNotSaved
            });
        });
    }
    $sortBySelect.change(function() {
        const selectedSortType = $(this).val();
        if (!comparatorsBySortType[selectedSortType]) {
            return;
        }
        $productList.append($productList.children('.item').get().sort(comparatorsBySortType[selectedSortType]));
        saveDisplaySettings();
    });
    $hideOutOfStockCheckbox.change(function() {
        $wishlistContainer.toggleClass('hide-out-of-stock', $(this).is(':checked'));
        saveDisplaySettings();
    });
    $viewToggleButtons.click(function() {
        const $clickedViewButton = $(this);
        if ($clickedViewButton.hasClass('button-hover')) {
            return;
        }
        $viewToggleButtons.removeClass('button-hover');
        $clickedViewButton.addClass('button-hover');
        $productList.toggleClass('listing-vertical', 'list' === $clickedViewButton.data('view'));
        saveDisplaySettings($clickedViewButton.data('view'));
    });
    $('.wishlist .item .remove').click(function() {
        const $wishlistItem = $(this).closest('.item');
        window.igConfirmPopin.show({
            iconName: 'warning',
            message: window.wishlistLang.removeConfirm,
            cancelMessage: window.wishlistLang.removeCancel,
            onConfirm: function() {
                $.ajax({
                    type: 'POST',
                    url: $wishlistItem.find('a.cover').attr('href'),
                    data: {
                        action2: 'removeFromWishlist',
                        prod_id: $wishlistItem.data('prodid'),
                        usid: $('meta[name=ig-usid]').attr('content')
                    },
                    dataType: 'json'
                }).done(function(res) {
                    if (res.success) {
                        $wishlistItem.fadeOut();
                        $('.wishlist-count').text(res.wishlistNb);
                    }
                });
            }
        });
        return false;
    });
    $('.wishlist .item .addtocart').click(function() {
        const $addToCartButton = $(this);
        if (window.cart_app.isLoading) {
            return false;
        }
        $addToCartButton.addClass('disabled');
        window.cart_app.add($addToCartButton.closest('.item').data('prodid'), false, function() {
            $addToCartButton.removeClass('disabled');
            setTimeout(function() {
                window.cart_app.isLoading = false;
            }, 500);
        }, null, {
            item_list_name: 'wishlist',
            item_list_id: 'wishlist'
        });
        return false;
    });
});
