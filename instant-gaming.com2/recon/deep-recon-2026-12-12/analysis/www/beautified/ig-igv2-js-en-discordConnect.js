let discordConnectApp;
defer(() => {
    discordConnectApp = new Vue({
        el: '#discord-connect-app',
        name: 'DiscordConnect',
        delimiters: ['%%', '%%'],
        mixins: [Mixins.usid],
        data() {
            return {
                isLoading: true,
                isLogged: window.user.isAuthenticated,
                isPartner: false,
                hasJoin: false,
                baseUrl: window.baseUrl,
                user: null,
                discordCountry: window.discordCountry
            }
        },
        methods: {
            showPermissionsModal(title) {
                window.igPopin.show({
                    title: title,
                    id: 'permission-modal'
                });
            }, onDiscordCountryChange(event) {
                this.discordCountry = event.value;
            }
        },
        created() {
            if (this.isLogged) {
                this.isLoading = true;
            }
        },
        mounted() {
            if (!this.isLogged) {
                this.isLoading = false;
                return;
            }
            $.ajax({
                url: this.baseUrl + '/me',
                data: {
                    usid: this.getUsid(),
                },
                method: 'POST',
                type: 'json',
                success: (data) => {
                    if (null === data.content.user) {
                        return;
                    }
                    this.user = data.content.user;
                    this.isPartner = data.content.is_partner;
                    this.hasJoin = data.content.has_join;
                }
            }).done(() => {
                this.isLoading = false;
            });
        }
    });
});
