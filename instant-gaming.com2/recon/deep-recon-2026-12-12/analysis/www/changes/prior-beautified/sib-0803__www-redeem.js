new Vue({
    el: '#redeem-app',
    delimiters: ['%%', '%%'],
    data() {
        return {
            isSubmitting: false
        }
    },
    methods: {
        onSubmit(event) {
            if (this.isSubmitting) {
                return;
            }
            this.isSubmitting = true;
            event.target.submit();
        }
    }
});
