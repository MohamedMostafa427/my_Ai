window.dataLayer = window.dataLayer || [];

dataLayer.push({
    'customerStatus': "Visitor",
    'countryCode': "EG",
    'currency': "USD"
});


(function(w, d, s, l, i) {
    w[l] = w[l] || [];
    w[l].push({
        'gtm.start': new Date().getTime(),
        event: 'gtm.js'
    });
    var f = d.getElementsByTagName(s)[0],
        j = d.createElement(s),
        dl = l != 'dataLayer' ? '&l=' + l : '';
    j.async = true;
    j.src = '/obh8/?id=' + i + dl;
    f.parentNode.insertBefore(j, f);
})(window, document, 'script', 'dataLayer', '');

dataLayer.push({
    "event": "eeProductsListView",
    "ecommerce": {
        "currency": "USD",
        "currencyCode": "USD",
        "list_items": [{
            "item_name": "Call of Duty: Modern Warfare 4 - Vault Edition",
            "item_id": 22745,
            "price": "79.95",
            "price_eur": "73.99",
            "item_brand": null,
            "quantity": 1,
            "item_category": "Microsoft Store",
            "currency": "USD",
            "item_list_name": "Trending products list",
            "item_list_id": "Trending products list"
        }, {
            "item_name": "Cronos: Lazarus",
            "item_id": 22761,
            "price": "7.55",
            "price_eur": "6.99",
            "item_brand": null,
            "quantity": 1,
            "item_category": "Steam",
            "currency": "USD",
            "item_list_name": "Trending products list",
            "item_list_id": "Trending products list"
        }, {
            "item_name": "EA Sports FC 27",
            "item_id": 21656,
            "price": "45.48",
            "price_eur": "42.09",
            "item_brand": null,
            "quantity": 1,
            "item_category": "EA App",
            "currency": "USD",
            "item_list_name": "Trending products list",
            "item_list_id": "Trending products list"
        }, {
            "item_name": "ArcheAge Chronicles",
            "item_id": 17585,
            "price": "23.44",
            "price_eur": "21.69",
            "item_brand": null,
            "quantity": 1,
            "item_category": "Steam",
            "currency": "USD",
            "item_list_name": "Trending products list",
            "item_list_id": "Trending products list"
        }],
        "item_list_id": "Trending products list",
        "item_list_name": "Trending products list"
    }
});

dataLayer.push({
    event: 'done'
});
