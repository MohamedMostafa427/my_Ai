$(function() {
    const platforms = ['desktop', 'mobile', 'playstation4', 'playstation5', 'pc', 'xbox', 'switch', 'steamdeck'];

    platforms.forEach((platform) => {
        $(`.show-tutorial-${platform}`).on('click', (e) => {
            e.preventDefault();

            $('.device-selector').hide();
            $('.tutorial-container').show();
            $('.tutorial').hide().removeClass('active');
            $(`.tutorial-${platform}`).show().addClass('active');
        });
    });

    $('.button-tutorial-back').on('click', () => {
        $('.device-selector').show();
        $('.tutorial-container').hide();
    });
});
