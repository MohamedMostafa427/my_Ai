window.signup_url = '/en/create-an-account/';
window.manual_signup_url = '/en/create-an-account/?after_signup=' + window.location.href;

window.giveaway = {
    isParticipating: false,
    participationId: 0,
    canParticipate: true,
    partnerPush: [],
    igSocialNetworks: {
        "discord": {
            "networkName": "discord",
            "icon": "discord",
            "url": "https:\/\/www.instant-gaming.com\/en\/discord",
            "label": "Follow IG on Discord",
            "isFollowing": false,
            "points": 1000
        },
        "instagram": {
            "networkName": "instagram",
            "icon": "instagram",
            "url": "https:\/\/www.instagram.com\/instantgamingen\/",
            "label": "Follow IG on Instagram",
            "isFollowing": false,
            "points": 250
        },
        "twitch": {
            "networkName": "twitch",
            "icon": "twitch",
            "url": "https:\/\/twitch.tv\/instantgamingen",
            "label": "Follow IG on Twitch",
            "isFollowing": false,
            "points": 100
        },
        "twitter": {
            "networkName": "twitter",
            "icon": "xcom",
            "url": "https:\/\/x.com\/InstantGaming",
            "label": "Follow IG on X.com",
            "isFollowing": false,
            "points": 250
        },
        "youtube": {
            "networkName": "youtube",
            "icon": "youtube",
            "url": "https:\/\/www.youtube.com\/@InstantGamingOfficial",
            "label": "Follow IG on Youtube",
            "isFollowing": false,
            "points": 100
        }
    },
    achievements: [{
        "id": 13,
        "name": "<span>X.com<\/span>follow IG on X.com"
    }, {
        "id": 30,
        "name": "<span>Instagram<\/span>Follow IG on Instagram"
    }, {
        "id": 12,
        "name": "<span>Facebook<\/span>like IG on Facebook"
    }, {
        "id": 25,
        "name": "<span>Twitch<\/span>Follow IG on Twitch"
    }, {
        "id": 29,
        "name": "<span>Youtube<\/span>Subscribe to our Youtube channel"
    }, {
        "id": 31,
        "name": "<span>Discord<\/span>Join our official Discord server"
    }, {
        "id": 3,
        "name": "<span>Unique<\/span>Personalize your nickname"
    }, {
        "id": 18,
        "name": "<span>Hello world!<\/span>Add an avatar picture"
    }],
    winChanceTotal: `You have a total of <span class="alerts success">%d</span> chance%s to win`,
    url: `giveaway/christmas`,
    winners: []
};
