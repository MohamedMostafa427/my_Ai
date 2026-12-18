function lazyLoadImage(item) {
    const image = new Image();
    const src = item.getAttribute('data-src');

    if (null === src) {
        return;
    }

    item.onload = null;
    image.src = src;

    image.onload = function() {
        item.setAttribute('src', src);
    };
}

function defer(fn) {
    window.addEventListener('DOMContentLoaded', fn);
}

window.askCookiesConsent = function() {
    window.isCookiesConsentAsked = true;
};

window.URLS = {
    'WEB': 'https://www.instant-gaming.com',
    'CDN': 'https://gaming-cdn.com/'
};

window.ASSETS_VERSION = "9ce43c62";

// Browser environment sniffing
const UA = typeof window !== 'undefined' && window.navigator.userAgent.toLowerCase();
window.isUAG = (UA && /instant-gaming-uag/.test(UA));
window.isUAGIGNews = (UA && /instant-gaming-uag-news/.test(UA));
window.isUAGIG = window.isUAG && !window.isUAGIGNews;
window.isMobile = window.isUAG || (UA && /iphone|ipad|ipod|android|blackberry|opera mini|iemobile|crios|opios|mobile|fxios/.test(UA));
window.isIOS = (UA && /iphone|ipad|ipod|ios/.test(UA));

defer(function() {
    if (window.isUAG) {
        $('body').addClass('uag');
    }
    if (window.isIOS) {
        $('body').addClass('ios');
    }
});

window.user = {
    lang: "en",
    countryCode: "EG",
    isAuthenticated: false,
    locale: "en_US",
    currency: {
        label: "USD",
        format: "$%s",
        symbol: "$",
        rate: "1.080496936",
        vat_rate: null,
        decimal_separator: ".",
        thousand_separator: "",
        can_supports_price: true
    }
};
window.currencies = {
    "EUR": {
        "id": 1,
        "currency": "EUR",
        "tx": "1.000000000",
        "format": "%s&nbsp;\u20ac",
        "symbol": "\u20ac",
        "native": 1,
        "tx_real": "1.000000000",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2025-05-20 15:36:29",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "USD": {
        "id": 2,
        "currency": "USD",
        "tx": "1.080496936",
        "format": "$%s",
        "symbol": "$",
        "native": 1,
        "tx_real": "1.080496936",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "GBP": {
        "id": 3,
        "currency": "GBP",
        "tx": "0.834779987",
        "format": "\u00a3%s",
        "symbol": "\u00a3",
        "native": 1,
        "tx_real": "0.834779987",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "DKK": {
        "id": 4,
        "currency": "DKK",
        "tx": "7.474547218",
        "format": "%s&nbsp;kr.",
        "symbol": "kr.",
        "native": 1,
        "tx_real": "7.474547218",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "CHF": {
        "id": 5,
        "currency": "CHF",
        "tx": "0.929659466",
        "format": "%s&nbsp;CHF",
        "symbol": "CHF",
        "native": 1,
        "tx_real": "0.929659466",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "BRL": {
        "id": 6,
        "currency": "BRL",
        "tx": "6.213184751",
        "format": "R$&nbsp;%s",
        "symbol": "R$",
        "native": 1,
        "tx_real": "6.213184751",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ",",
        "thousand_separator": "."
    },
    "CAD": {
        "id": 7,
        "currency": "CAD",
        "tx": "1.551593754",
        "format": "$%s",
        "symbol": "$",
        "native": 1,
        "tx_real": "1.551593754",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "RSD": {
        "id": 8,
        "currency": "RSD",
        "tx": "117.720570784",
        "format": "%s&nbsp;RSD",
        "symbol": "RSD",
        "native": 0,
        "tx_real": "117.720570784",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "CZK": {
        "id": 9,
        "currency": "CZK",
        "tx": "24.495959652",
        "format": "%s&nbsp;K\u010d",
        "symbol": "K\u010d",
        "native": 1,
        "tx_real": "24.495959652",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "AUD": {
        "id": 114,
        "currency": "AUD",
        "tx": "1.655753834",
        "format": "$%s",
        "symbol": "$",
        "native": 1,
        "tx_real": "1.655753834",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "SEK": {
        "id": 115,
        "currency": "SEK",
        "tx": "11.278112680",
        "format": "%s&nbsp;kr",
        "symbol": "kr",
        "native": 1,
        "tx_real": "11.278112680",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "PLN": {
        "id": 18266,
        "currency": "PLN",
        "tx": "4.468392859",
        "format": "%s&nbsp;z\u0142",
        "symbol": "z\u0142",
        "native": 1,
        "tx_real": "4.468392859",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "NOK": {
        "id": 19057,
        "currency": "NOK",
        "tx": "10.739930279",
        "format": "kr&nbsp;%s",
        "symbol": "kr",
        "native": 0,
        "tx_real": "10.739930279",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    },
    "AED": {
        "id": 19058,
        "currency": "AED",
        "tx": "3.968125000",
        "format": "AED&nbsp;%s",
        "symbol": "AED",
        "native": 0,
        "tx_real": "3.968125000",
        "_created_at": "2023-10-11 13:54:26",
        "_updated_at": "2026-12-12 00:00:01",
        "decimal_separator": ".",
        "thousand_separator": ""
    }
};
window.globalLangs = {
    "_MENU_PREORDER_PANEL_AVAILABLE_IN_X_DAYS_": "In %d days",
    "_MENU_PREORDER_PANEL_AVAILABLE_TOMORROW_": "Tomorrow",
    "_MENU_PREORDER_PANEL_AVAILABLE_TODAY_": "Today",
    "_MENU_PREORDER_PANEL_AVAILABLE_YESTERDAY_": "Yesterday",
    "_LANGUAGES_PRODUCT_BADGE_PREORDER_": "Pre-order",
    "_LANGUAGES_PRODUCT_BADGE_BLACK_FRIDAY_": "Black Friday",
    "_URL_BUY_": "buy",
    "_URL_DOWNLOAD_": "download",
    "_ERROR_OCCURRED_": "An error has occurred, please try again or contact support if the error persists",
    "_SEARCH_SEARCH_": "Search results",
    "_REPORT_WIDGET_CONFIRM_": "Are you sure you want to report this content ? Our team will review your submission within 24h."
};
window.langs = {};
window.MIN_PASSWORD_LENGTH = 8;
