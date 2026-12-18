window.searchUrlParams = "";

window.searchSort = {
    value: "",
    values: [{
        "label": "Bestsellers",
        "value": "bestsellers_desc"
    }, {
        "label": "Discount: Best",
        "value": "discount_desc"
    }, {
        "label": "Price: Low to High",
        "value": "price_asc"
    }, {
        "label": "Price: High to Low",
        "value": "price_desc"
    }, {
        "label": "Release: Recent",
        "value": "avail_date_desc"
    }, {
        "label": "Release: Old",
        "value": "avail_date_asc"
    }, {
        "label": "Reviews: Best",
        "value": "reviews_avg_desc"
    }, {
        "label": "Reviews: Worst",
        "value": "reviews_avg_asc"
    }]
};
window.searchConfig = {
    withFilters: true,
};
window.searchBaseUrl = '/en/search/';
window.developerBaseUrl = '/en/discover/developers/';
window.searchLanguages = {
    '_SEARCH_SEE_ALL_RESULTS_': "See all %s results",
    '_SEARCH_FILTERS_PILLS_PRICE_': "Price between %s and %s",
    '_SEARCH_FILTERS_PILLS_RELEASEDATE_FROM_': "From year",
    '_SEARCH_FILTERS_PILLS_RELEASEDATE_TO_': "To year",
    '_PRODUCT_ADVANCED_ACCESS_LABEL_': "Advanced access",
};
window.filtersConfiguration = {
    "platforms": {
        "values": [{
            "label": "PC",
            "value": 1
        }, {
            "label": "Mac",
            "value": 2
        }, {
            "label": "Linux",
            "value": 3
        }, {
            "label": "Switch",
            "value": 4
        }, {
            "label": "Switch 2",
            "value": 5
        }, {
            "label": "PlayStation 4",
            "value": 8
        }, {
            "label": "PlayStation 5",
            "value": 9
        }, {
            "label": "XBOX One",
            "value": 11
        }, {
            "label": "XBOX Series X|S",
            "value": 12
        }, {
            "label": "GeForce Now",
            "value": 13
        }, {
            "label": "Gift Card",
            "value": 14
        }]
    },
    "types": {
        "values": [{
            "label": "Battle.net",
            "value": "Battle.net"
        }, {
            "label": "EA App",
            "value": "EA App"
        }, {
            "label": "Epic Games",
            "value": "Epic Games"
        }, {
            "label": "GOG.com",
            "value": "GOG.com"
        }, {
            "label": "Instant Gaming",
            "value": "Instant Gaming"
        }, {
            "label": "Microsoft Store",
            "value": "Microsoft Store"
        }, {
            "label": "Ncsoft",
            "value": "Ncsoft"
        }, {
            "label": "Nintendo eShop",
            "value": "Nintendo eShop"
        }, {
            "label": "Other",
            "value": "Other"
        }, {
            "label": "PlayStation Store",
            "value": "PlayStation Store"
        }, {
            "label": "Rockstar",
            "value": "Rockstar"
        }, {
            "label": "Steam",
            "value": "Steam"
        }, {
            "label": "Ubisoft Connect",
            "value": "Ubisoft Connect"
        }]
    },
    "productTypes": {
        "values": [{
            "label": "Games",
            "value": "game"
        }, {
            "label": "DLC",
            "value": "dlc"
        }, {
            "label": "Pre-orders",
            "value": "preorder"
        }, {
            "label": "Gift cards",
            "value": "prepaid"
        }, {
            "label": "Subscriptions",
            "value": "subscription"
        }]
    },
    "gameModes": {
        "values": [{
            "label": "Single-player",
            "value": "single-player"
        }, {
            "label": "Multi-player",
            "value": "multiplayer"
        }, {
            "label": "Cross-Platform Multiplayer",
            "value": "cross-platform multiplayer"
        }, {
            "label": "PvP",
            "value": "pvp"
        }, {
            "label": "Online PvP",
            "value": "online pvp"
        }, {
            "label": "LAN PvP",
            "value": "lan pvp"
        }, {
            "label": "Co-op",
            "value": "coop"
        }, {
            "label": "Online Co-op",
            "value": "online coop"
        }, {
            "label": "LAN Co-op",
            "value": "lan coop"
        }, {
            "label": "Shared\/Split Screen",
            "value": "split-screen"
        }, {
            "label": "Shared\/Split Screen Co-op",
            "value": "split-screen coop"
        }, {
            "label": "Shared\/Split Screen PvP",
            "value": "split-screen pvp"
        }]
    },
    "steamReviews": {
        "values": [{
            "label": "Overwhelmingly positive",
            "value": "OVERWHELMINGLY_POSITIVE"
        }, {
            "label": "Very positive",
            "value": "VERY_POSITIVE"
        }, {
            "label": "Positive",
            "value": "POSITIVE"
        }, {
            "label": "Mostly positive",
            "value": "MOSTLY_POSITIVE"
        }, {
            "label": "Mixed",
            "value": "MIXED"
        }, {
            "label": "Mostly negative",
            "value": "MOSTLY_NEGATIVE"
        }, {
            "label": "Negative",
            "value": "NEGATIVE"
        }, {
            "label": "Very negative",
            "value": "VERY_NEGATIVE"
        }, {
            "label": "Overwhelmingly negative",
            "value": "OVERWHELMINGLY_NEGATIVE"
        }]
    },
    "features": {
        "values": [{
            "label": "Steam Achievements",
            "value": "Steam Achievements"
        }, {
            "label": "Tracked Controller Support",
            "value": "Tracked Controller Support"
        }, {
            "label": "Steam Trading Cards",
            "value": "Steam Trading Cards"
        }, {
            "label": "Captions available",
            "value": "Captions available"
        }, {
            "label": "Steam Workshop",
            "value": "Steam Workshop"
        }, {
            "label": "SteamVR Collectibles",
            "value": "SteamVR Collectibles"
        }, {
            "label": "Remote Play on Phone",
            "value": "Remote Play on Phone"
        }, {
            "label": "Remote Play on Tablet",
            "value": "Remote Play on Tablet"
        }, {
            "label": "Remote Play on TV",
            "value": "Remote Play on TV"
        }, {
            "label": "Remote Play Together",
            "value": "Remote Play Together"
        }, {
            "label": "HDR available",
            "value": "HDR available"
        }, {
            "label": "Family Sharing",
            "value": "Family Sharing"
        }, {
            "label": "Steam Timeline",
            "value": "Steam Timeline"
        }]
    },
    "controllers": {
        "values": [{
            "label": "Gamepad Preferred",
            "value": "Gamepad Preferred"
        }, {
            "label": "Full Controller Support",
            "value": "Full Controller Support"
        }, {
            "label": "XBOX Controller Support",
            "value": "XBOX Controller Support"
        }, {
            "label": "DualShock Controller Support",
            "value": "DualShock Controller Support"
        }, {
            "label": "DualSense Controller Support",
            "value": "DualSense Controller Support"
        }, {
            "label": "Steam Input API Support",
            "value": "Steam Input API Support"
        }]
    },
    "steamDeck": {
        "values": [{
            "label": "Steam Deck Playable",
            "value": "Steam Deck Playable"
        }, {
            "label": "Steam Deck Verified",
            "value": "Steam Deck Verified"
        }]
    },
    "os": {
        "values": [{
            "label": "Windows",
            "value": 1
        }, {
            "label": "Mac",
            "value": 2
        }, {
            "label": "SteamOS + Linux",
            "value": 3
        }]
    },
    "language": {
        "values": [{
            "label": "English - Full Audio",
            "value": "audio:en"
        }, {
            "label": "English - Subtitles",
            "value": "subtitle:en"
        }, {
            "label": "Arabic - Full Audio",
            "value": "audio:ar"
        }, {
            "label": "Arabic - Subtitles",
            "value": "subtitle:ar"
        }, {
            "label": "Bulgarian - Full Audio",
            "value": "audio:bg"
        }, {
            "label": "Bulgarian - Subtitles",
            "value": "subtitle:bg"
        }, {
            "label": "Czech - Full Audio",
            "value": "audio:cz"
        }, {
            "label": "Czech - Subtitles",
            "value": "subtitle:cz"
        }, {
            "label": "Danish - Full Audio",
            "value": "audio:da"
        }, {
            "label": "Danish - Subtitles",
            "value": "subtitle:da"
        }, {
            "label": "Dutch - Full Audio",
            "value": "audio:nl"
        }, {
            "label": "Dutch - Subtitles",
            "value": "subtitle:nl"
        }, {
            "label": "Finnish - Full Audio",
            "value": "audio:fi"
        }, {
            "label": "Finnish - Subtitles",
            "value": "subtitle:fi"
        }, {
            "label": "French - Full Audio",
            "value": "audio:fr"
        }, {
            "label": "French - Subtitles",
            "value": "subtitle:fr"
        }, {
            "label": "Greek - Full Audio",
            "value": "audio:el"
        }, {
            "label": "Greek - Subtitles",
            "value": "subtitle:el"
        }, {
            "label": "Hungarian - Full Audio",
            "value": "audio:hu"
        }, {
            "label": "Hungarian - Subtitles",
            "value": "subtitle:hu"
        }, {
            "label": "Indian - Full Audio",
            "value": "audio:id"
        }, {
            "label": "Indian - Subtitles",
            "value": "subtitle:id"
        }, {
            "label": "Italian - Full Audio",
            "value": "audio:it"
        }, {
            "label": "Italian - Subtitles",
            "value": "subtitle:it"
        }, {
            "label": "Norwegian - Full Audio",
            "value": "audio:no"
        }, {
            "label": "Norwegian - Subtitles",
            "value": "subtitle:no"
        }, {
            "label": "Portuguese - Brazil - Full Audio",
            "value": "audio:pt-br"
        }, {
            "label": "Portuguese - Brazil - Subtitles",
            "value": "subtitle:pt-br"
        }, {
            "label": "Portuguese - Portugal - Full Audio",
            "value": "audio:pt-pt"
        }, {
            "label": "Portuguese - Portugal - Subtitles",
            "value": "subtitle:pt-pt"
        }, {
            "label": "Romanian - Full Audio",
            "value": "audio:ro"
        }, {
            "label": "Romanian - Subtitles",
            "value": "subtitle:ro"
        }, {
            "label": "Simplified Chinese - Full Audio",
            "value": "audio:cn-simp"
        }, {
            "label": "Simplified Chinese - Subtitles",
            "value": "subtitle:cn-simp"
        }, {
            "label": "Spanish - Latin America - Full Audio",
            "value": "audio:es-la"
        }, {
            "label": "Spanish - Latin America - Subtitles",
            "value": "subtitle:es-la"
        }, {
            "label": "Spanish - Spain - Full Audio",
            "value": "audio:es-es"
        }, {
            "label": "Spanish - Spain - Subtitles",
            "value": "subtitle:es-es"
        }, {
            "label": "Thai - Full Audio",
            "value": "audio:th"
        }, {
            "label": "Thai - Subtitles",
            "value": "subtitle:th"
        }, {
            "label": "Traditional Chinese - Full Audio",
            "value": "audio:cn-trad"
        }, {
            "label": "Traditional Chinese - Subtitles",
            "value": "subtitle:cn-trad"
        }, {
            "label": "Turkish - Full Audio",
            "value": "audio:tu"
        }, {
            "label": "Turkish - Subtitles",
            "value": "subtitle:tu"
        }, {
            "label": "Ukrainian - Full Audio",
            "value": "audio:ua"
        }, {
            "label": "Ukrainian - Subtitles",
            "value": "subtitle:ua"
        }, {
            "label": "Vietnamese - Full Audio",
            "value": "audio:vn"
        }, {
            "label": "Vietnamese - Subtitles",
            "value": "subtitle:vn"
        }, {
            "label": "brazilian - Full Audio",
            "value": "audio:br"
        }, {
            "label": "brazilian - Subtitles",
            "value": "subtitle:br"
        }, {
            "label": "german - Full Audio",
            "value": "audio:de"
        }, {
            "label": "german - Subtitles",
            "value": "subtitle:de"
        }, {
            "label": "japanese - Full Audio",
            "value": "audio:jp"
        }, {
            "label": "japanese - Subtitles",
            "value": "subtitle:jp"
        }, {
            "label": "korean - Full Audio",
            "value": "audio:kr"
        }, {
            "label": "korean - Subtitles",
            "value": "subtitle:kr"
        }, {
            "label": "polish - Full Audio",
            "value": "audio:pl"
        }, {
            "label": "polish - Subtitles",
            "value": "subtitle:pl"
        }, {
            "label": "russian - Full Audio",
            "value": "audio:ru"
        }, {
            "label": "russian - Subtitles",
            "value": "subtitle:ru"
        }]
    },
    "releaseDate": {
        "min": 1987,
        "max": 2027
    },
    "blackFriday": null,
    "preferences": {
        "values": [{
            "label": "Hide free to play items",
            "value": "hide_f2p"
        }, {
            "label": "Hide out of stock items",
            "value": "instock"
        }, {
            "label": "Hide rumors items",
            "value": "hide_rumors"
        }],
        "wishlistProductIds": [],
        "boughtProductIds": []
    }
};
