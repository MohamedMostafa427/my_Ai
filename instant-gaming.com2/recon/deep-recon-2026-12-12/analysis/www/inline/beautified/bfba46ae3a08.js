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
            "item_name": "No, I'm not a Human",
            "item_id": 19144,
            "price": "7.66",
            "price_eur": "7.09",
            "item_brand": null,
            "quantity": 1,
            "item_category": "Steam",
            "currency": "USD",
            "item_list_name": "list_also_bought",
            "item_list_id": "list_also_bought"
        }, {
            "item_name": "The Headliners",
            "item_id": 19887,
            "price": "3.01",
            "price_eur": "2.79",
            "item_brand": null,
            "quantity": 1,
            "item_category": "Steam",
            "currency": "USD",
            "item_list_name": "list_also_bought",
            "item_list_id": "list_also_bought"
        }, {
            "item_name": "The Evil Within",
            "item_id": 486,
            "price": "4.20",
            "price_eur": "3.89",
            "item_brand": null,
            "quantity": 1,
            "item_category": "Steam",
            "currency": "USD",
            "item_list_name": "list_also_bought",
            "item_list_id": "list_also_bought"
        }],
        "item_list_id": "list_also_bought",
        "item_list_name": "list_also_bought"
    }
});
dataLayer.push({
    "event": "eeProductDetailView",
    "ecommerce": {
        "totalCurrencyValue": "7.55",
        "totalCurrencyMinorUnitsValue": 755,
        "currency": "USD",
        "currencyCode": "USD",
        "detail": {
            "products": [{
                "name": "Cronos: Lazarus",
                "id": 22761,
                "price": "6.99",
                "category": "Steam"
            }]
        },
        "items": [{
            "item_name": "Cronos: Lazarus",
            "item_id": 22761,
            "price": "7.55",
            "price_eur": "6.99",
            "item_brand": "PixelAnt Games",
            "quantity": 1,
            "item_category": "Steam",
            "currency": "USD",
            "item_category2": "1"
        }],
        "_clear": true
    }
});

dataLayer.push({
    event: 'done'
});
