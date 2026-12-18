defer(function() {
    $('.subtitle').click(function() {
        const $this = $(this);
        $this.toggleClass('open');
    });
    if (screen.width < 500) {
        for (const sectionName of['platforms', 'sections']) {
            const $container = $('.' + sectionName + '.listing-slider');
            const margin = 'platforms' === sectionName ? 15 : 26;
            if ($container.length > 0) {
                const $selectedItem = $container.find('.platform-link a.selected');
                if ($selectedItem.length > 0) {
                    $container.animate({
                        scrollLeft: $selectedItem.offset().left - margin
                    }, 0);
                }
            }
        }
    }
});;
defer(function() {
    $('.show-more-categories').click(function() {
        const $this = $(this);
        $this.toggleClass('button-hover');
        let $items = $('.categories .item').not('.best');
        if (!$items.is(':visible')) {
            $items.css("display", "flex").hide().fadeIn();
            $this.hide();
        }
        return false;
    });
});
