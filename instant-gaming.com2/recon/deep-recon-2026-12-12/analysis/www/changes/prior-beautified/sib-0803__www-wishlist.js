$(function() {
    $('#ig-wishlist-sortby').change(function() {
        window.location.href = '?sort=' + $(this).val();
    });
    $('.wishlist .item .remove,.ig-wishlist-remove').click(function() {
        var r = confirm("Do you really want to delete this product from your wishlist ?");
        if (r == true) {
            var $this = $(this);
            var $li = $this.closest('.item,li');
            var action = 'removeFromWishlist';
            $.ajax({
                type: 'POST',
                url: $li.find('a.cover,.ig-preorders-item-overlay').attr('href'),
                data: {
                    action2: action,
                    prod_id: $li.data('prodid'),
                    usid: $('meta[name=ig-usid]').attr('content')
                },
                dataType: 'json'
            }).done(function(res) {
                if (res.success) {
                    $li.fadeOut();
                    $('.wishlist-count').text(res.wishlistNb);
                }
            })
        }
        return false;
    });
});
