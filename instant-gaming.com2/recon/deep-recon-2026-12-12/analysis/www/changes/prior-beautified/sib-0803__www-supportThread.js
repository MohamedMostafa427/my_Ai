(function() {
    Vue.filter('plainTextToLinkify', function(text) {
        const div = document.createElement('div');
        div.textContent = new DOMParser().parseFromString(text, 'text/html').body.textContent || '';
        return div.innerHTML.replace(/(https?:\/\/[^\s<>"'{}]+)/g, function(url) {
            let trailing = '';
            const match = url.match(/[.,;:!?)]+$/);
            if (match) {
                trailing = match[0];
                url = url.slice(0, url.length - trailing.length);
            }
            return '<a href="' + url + '" target="_blank" rel="noopener">' + url + '</a>' + trailing;
        });
    });
    Vue.directive('plain-text-linkify', {
        bind: function(el, binding) {
            el.innerHTML = Vue.options.filters.nl2br(Vue.options.filters.plainTextToLinkify(binding.value));
        },
        update: function(el, binding) {
            if (binding.value !== binding.oldValue) {
                el.innerHTML = Vue.options.filters.nl2br(Vue.options.filters.plainTextToLinkify(binding.value));
            }
        }
    });

    function igRenderMarkdownLink(href, innerHtml, className) {
        const safeHref = String(href || '').trim();
        if (!/^(https?:|#)/i.test(safeHref)) {
            return innerHtml;
        }
        let attributes = ' href="' + safeHref.replace(/"/g, '%22') + '" target="_blank" rel="noopener"';
        if (className) {
            attributes += ' class="' + className + '"';
        }
        return '<a' + attributes + '>' + innerHtml + '</a>';
    }

    function igGetMarkdownParser() {
        if (typeof marked === 'undefined') {
            return null;
        }
        if (!igGetMarkdownParser.instance) {
            const parser = new marked.Marked({
                gfm: true,
                breaks: true
            });
            const baseRenderer = new marked.Renderer();
            const renderer = {
                paragraph: function(token) {
                    return this.parser.parseInline(token.tokens) + '<br><br>';
                },
                link: function(token) {
                    return igRenderMarkdownLink(token.href, this.parser.parseInline(token.tokens));
                },
                checkbox: function(token) {
                    return '[' + (token.checked ? 'x' : ' ') + ']';
                }
            };
            ['list', 'heading', 'blockquote', 'code'].forEach(function(name) {
                renderer[name] = function(token) {
                    return baseRenderer[name].call(this, token) + (token._blankAfter ? '<br>' : '');
                };
            });
            const linkWithClassExtension = {
                name: 'linkWithClass',
                level: 'inline',
                start: function(src) {
                    const match = src.match(/\[/);
                    return match ? match.index : undefined;
                },
                tokenizer: function(src) {
                    const rule = /^\[([^\]]*)\]\(\s*([^)\s]+)(?:\s+"[^"]*")?\s*\)\{\.([a-zA-Z0-9_-]+)\}/;
                    const match = rule.exec(src);
                    if (match) {
                        return {
                            type: 'linkWithClass',
                            raw: match[0],
                            href: match[2],
                            className: match[3],
                            tokens: this.lexer.inlineTokens(match[1])
                        };
                    }
                },
                renderer: function(token) {
                    return igRenderMarkdownLink(token.href, this.parser.parseInline(token.tokens), token.className);
                }
            };
            const alertHeaderRule = /^\[!(NOTICE|SUCCESS|WARNING|ERROR)\][ \t]*(?:\n|$)/i;
            const alertExtension = {
                name: 'alert',
                level: 'block',
                start: function(src) {
                    const match = src.match(/(?:^|\n)(?:&gt;|>)[ \t]?\[!/i);
                    return match ? match.index : undefined;
                },
                tokenizer: function(src) {
                    const block = /^(?:(?:&gt;|>)[^\n]*(?:\n|$))+/.exec(src);
                    if (!block) {
                        return;
                    }
                    const stripped = block[0].replace(/^(?:&gt;|>)[ \t]?/gm, '');
                    const header = alertHeaderRule.exec(stripped);
                    if (!header) {
                        return;
                    }
                    return {
                        type: 'alert',
                        raw: block[0],
                        alertType: header[1].toLowerCase(),
                        tokens: this.lexer.inlineTokens(stripped.slice(header[0].length).replace(/\s+$/, ''))
                    };
                },
                renderer: function(token) {
                    return '<div class="alerts ' + token.alertType + '">' + this.parser.parseInline(token.tokens) + '</div>' + (token._blankAfter ? '<br>' : '');
                }
            };
            parser.use({
                renderer: renderer,
                extensions: [linkWithClassExtension, alertExtension]
            });
            igGetMarkdownParser.instance = parser;
        }
        return igGetMarkdownParser.instance;
    }

    function disableTableParser(tokens, parser) {
        if (!Array.isArray(tokens)) {
            return;
        }
        for (let i = 0; i < tokens.length; i++) {
            const token = tokens[i];
            if (token.type === 'table') {
                const text = token.raw.replace(/\n+$/, '');
                tokens[i] = {
                    type: 'paragraph',
                    raw: token.raw,
                    text: text,
                    tokens: marked.Lexer.lexInline(text, parser.defaults)
                };
                continue;
            }
            if (Array.isArray(token.tokens)) {
                disableTableParser(token.tokens, parser);
            }
            if (Array.isArray(token.items)) {
                token.items.forEach(function(item) {
                    disableTableParser(item.tokens, parser);
                });
            }
        }
    }

    function annotateBlankAfterParser(tokens) {
        if (!Array.isArray(tokens)) {
            return;
        }
        for (let i = 0; i < tokens.length; i++) {
            const token = tokens[i];
            const next = tokens[i + 1];
            token._blankAfter = (!!next && next.type === 'space') || /\n[^\S\n]*\n[^\S\n]*$/.test(token.raw || '');
            if (Array.isArray(token.tokens)) {
                annotateBlankAfterParser(token.tokens);
            }
            if (Array.isArray(token.items)) {
                token.items.forEach(function(item) {
                    annotateBlankAfterParser(item.tokens);
                });
            }
        }
    }

    function igRenderMarkdownBlock(value) {
        const parser = igGetMarkdownParser();
        if (!parser) {
            return null;
        }
        const markdown = window.igSanitizeHtml(String(value || '')).replace(/<br\s*\/?>/gi, '\n');
        const tokens = parser.lexer(markdown);
        disableTableParser(tokens, parser);
        annotateBlankAfterParser(tokens);
        return parser.parser(tokens).replace(/(?:<br\s*\/?>\s*)+$/i, '');
    }
    Vue.directive('markdown', {
        bind: function(el, binding) {
            const html = igRenderMarkdownBlock(binding.value);
            if (html === null) {
                return;
            }
            el.classList.add('markdown-content');
            el.innerHTML = html;
        },
        update: function(el, binding) {
            if (binding.value === binding.oldValue) {
                return;
            }
            const html = igRenderMarkdownBlock(binding.value);
            if (html !== null) {
                el.innerHTML = html;
            }
        }
    });
}());;
defer(function() {
    window.support_thread_app = new Vue({
        name: 'SupportThread',
        el: '#support-thread-app',
        delimiters: ['%%', '%%'],
        mixins: [Mixins.usid],
        data() {
            return {
                archiveUrl: window.archiveUrl,
                avatar: window.user.avatar_url,
                canShowRating: window.canShowRating,
                customerSupportOpenTicketCount: window.customerSupportOpenTicketCount,
                isSupportDeactivatedMode: window.isSupportDeactivatedMode,
                isArchivingDeactivated: true,
                isThreadRated: window.isThreadRated,
                orderUrl: window.orderUrl,
                selectedRating: window.currentRating,
                supportThread: window.supportThread,
                threadTitle: window.threadTitle,
                canShowReply: false,
                hoverRating: null,
                ratingPost: null,
                stars: 5,
                isSubmitting: false,
                canCheckReply: false,
                hasPendingReplies: false,
                replyCheckIntervalId: null,
                customerSupportOpenTicketThreshold: 500,
                intervalTimeout: 10000,
                replyCheckIterationCount: 0
            }
        },
        computed: {
            ratingStarIndex() {
                if (this.selectedRating) {
                    return this.selectedRating;
                }
                return this.hoverRating;
            }, ratingPostPlaceholder() {
                return this.selectedRating <= 3 ? window.contactRatingExplain : window.contactRatingComment;
            }, canReopenTicket() {
                const lastMessage = this.supportThread.messages[this.supportThread.messages.length - 1];
                return 'archived' !== supportThread.status && 'support_rate' !== lastMessage.contact_tag;
            }, lastLoadedMessageDate() {
                return this.supportThread.messages[this.supportThread.messages.length - 1].date;
            }, canCheckReplyAsync() {
                return this.canShowReply && this.canCheckReply;
            }
        },
        methods: {
            messageDateTime: function(message) {
                const format = {
                    month: 'long',
                    day: 'numeric',
                    hour: '2-digit',
                    minute: '2-digit',
                };
                return new Date(message.date * 1000).toLocaleDateString(window.user.lang, format);
            },
            selectRating(selectedRating) {
                if (!this.isThreadRated) {
                    this.selectedRating = selectedRating;
                }
            },
            canDisplayRateHistory(message) {
                const lastMessage = this.supportThread.messages[this.supportThread.messages.length - 1];
                if (message.rating === null) {
                    return false;
                }
                if (this.supportThread.selectedRating <= 3) {
                    return false;
                }
                if (message.contact_tag !== 'customer_happiness_rate' && this.isThreadRated && this.supportThread.type === 9 && lastMessage !== message) {
                    return true;
                }
                if (message.contact_tag !== 'customer_happiness_rate' && this.isThreadRated) {
                    return false;
                }
                if (message.contact_tag !== 'customer_happiness_rate') {
                    return true;
                }
                if (message.contact_tag === 'customer_happiness_rate' && !this.isThreadRated) {
                    return true;
                }
            },
            sendReply(supportThread) {
                if (this.isSubmitting) {
                    return false;
                }
                this.isSubmitting = true;
                let file = this.$refs['fileField'].files[0];
                let formData = new FormData();
                if ('undefined' !== typeof file) {
                    formData.append('attachment', file, file.name);
                }
                formData.append('process', 'supportThread');
                formData.append('action2', 'sendReply');
                formData.append('post', this.$refs['postField'].value);
                formData.append('type', supportThread.type);
                formData.append('thread_id', supportThread.thread_id);
                formData.append('usid', this.getUsid());
                $.ajax({
                    url: window.location.pathname,
                    method: 'POST',
                    enctype: 'multipart/form-data',
                    data: formData,
                    processData: false,
                    contentType: false,
                    dataType: 'JSON'
                }).done((response) => {
                    if (response.success) {
                        this.supportThread.messages.push(response.message);
                        this.supportThread.status = 'open';
                        this.$refs['form'].reset();
                        this.canCheckReply = this.customerSupportOpenTicketCount < this.customerSupportOpenTicketThreshold;
                        this.canShowReply = true;
                        this.checkReplyAsync();
                    } else {
                        window.igPopin.showWarning({
                            title: response.error.title,
                            message: response.error.description
                        });
                        if (response.archived) {
                            this.supportThread.status = 'archived';
                            this.supportThread.is_archived = true;
                            this.canShowReply = false;
                        }
                    }
                }).always(() => {
                    this.isSubmitting = false;
                });
                return false;
            },
            canShowSupportRating() {
                return (this.supportThread.status == 'archived' || this.canShowRating) && !this.isDefinitelyArchived() && this.hasEmployeeMessages() && this.supportThread.type !== 2
            },
            hasEmployeeMessages() {
                let hasEmployeeMessages = false;
                this.supportThread.messages.forEach((message) => {
                    if (message.is_employee) {
                        hasEmployeeMessages = true;
                    }
                });
                return hasEmployeeMessages;
            },
            sendRating(supportThread) {
                if (this.selectedRating < 1 || this.selectedRating > 5) {
                    return false;
                }
                let ratingPost = '';
                let formData = new FormData();
                let file = $('#rating-upload')[0].files[0];
                if (typeof file !== 'undefined') {
                    formData.append('attachment', file, file.name);
                }
                if (this.ratingPost !== null && this.ratingPost.trim() !== "") {
                    ratingPost = this.ratingPost;
                }
                formData.append('process', 'supportThread');
                formData.append('action2', 'rateThread');
                formData.append('post', ratingPost);
                formData.append('type', supportThread.type);
                formData.append('rating', this.selectedRating);
                formData.append('thread_id', supportThread.thread_id);
                formData.append('usid', this.getUsid());
                $.ajax({
                    url: window.location.pathname,
                    method: 'POST',
                    enctype: 'multipart/form-data',
                    data: formData,
                    processData: false,
                    contentType: false,
                    dataType: 'JSON'
                }).done((response) => {
                    if (response.success) {
                        this.isThreadRated = true;
                        this.canShowRating = true;
                        this.supportThread.type = response.thread.type;
                        this.supportThread.status = response.thread.status;
                        this.supportThread.messages.push({
                            contact_tag: 'support_rate',
                            date: response.thread.date,
                            filename: '',
                            is_employee: false,
                            message: response.thread.message,
                            rating: response.thread.rating
                        });
                    } else {
                        window.igPopin.showWarning({
                            message: response.error.description
                        });
                    }
                });
                return false;
            },
            isDefinitelyArchived() {
                let currentDate = new Date();
                let oneWeekAgo = new Date(currentDate);
                oneWeekAgo.setDate(currentDate.getDate() - 7);
                return (this.supportThread.last_update * 1000) <= oneWeekAgo.getTime();
            },
            closeThread() {
                $.ajax({
                    url: window.location.pathname,
                    method: 'POST',
                    data: {
                        process: 'supportThread',
                        action2: 'archive',
                        thread_id: this.supportThread.thread_id,
                        usid: this.getUsid()
                    },
                    dataType: 'JSON'
                }).done((response) => {
                    if (response.success) {
                        this.canShowReply = false;
                        this.canShowRating = true;
                    }
                });
            },
            reopenThread() {
                this.canShowReply = true;
                this.canShowRating = false;
            },
            checkReplyAsync() {
                this.replyCheckIntervalId = setInterval(() => {
                    if (false === this.canCheckReplyAsync) {
                        clearInterval(this.replyCheckIntervalId);
                        this.replyCheckIntervalId = null;
                        return;
                    }
                    $.ajax({
                        url: window.location.pathname,
                        method: 'POST',
                        data: {
                            process: 'supportThread',
                            action2: 'checkReply',
                            thread_id: this.supportThread.thread_id,
                            last_message_date: this.lastLoadedMessageDate,
                            usid: this.getUsid()
                        },
                        dataType: 'JSON'
                    }).done((response) => {
                        if (response.success) {
                            this.canCheckReply = false;
                            this.hasPendingReplies = true;
                            window.igPopin.showNotification({
                                title: response.notification.title,
                                message: response.notification.message
                            });
                        } else if (response.error) {
                            this.canCheckReply = false;
                        }
                    }).always(() => {
                        ++this.replyCheckIterationCount;
                        if (30000 !== this.intervalTimeout && (this.replyCheckIterationCount * this.intervalTimeout) >= 60000) {
                            this.intervalTimeout = 30000;
                        }
                    });
                }, this.intervalTimeout);
            },
            getReplies() {
                $.ajax({
                    url: window.location.pathname,
                    method: 'POST',
                    data: {
                        process: 'supportThread',
                        action2: 'getReplies',
                        thread_id: this.supportThread.thread_id,
                        last_message_date: this.lastLoadedMessageDate,
                        usid: this.getUsid()
                    },
                    dataType: 'JSON'
                }).done((response) => {
                    if (response.success && response.messages.length > 0) {
                        this.$set(response.messages[0], 'is_new', true);
                        this.supportThread.messages.push(...response.messages);
                        this.supportThread.status = response.status;
                        this.supportThread.is_archived = response.is_archived;
                        this.canShowReply = !response.is_archived && !(['refund', 'pending'].includes(response.status));
                        this.customerSupportOpenTicketCount = response.customerSupportOpenTicketCount;
                        this.hasPendingReplies = false;
                        this.$nextTick(() => {
                            const $newMessage = $('.message.new').first();
                            if ($newMessage.length) {
                                const elementOffset = $newMessage.offset().top;
                                const windowHeight = $(window).height();
                                window.scrollTo({
                                    top: elementOffset - (windowHeight / 2) + ($newMessage.outerHeight() / 2),
                                    behavior: 'smooth'
                                });
                                setTimeout(() => {
                                    this.$set(response.messages[0], 'is_highlighted', true);
                                }, 700);
                                setTimeout(() => {
                                    this.supportThread.messages.forEach((message, index) => {
                                        if ('is_highlighted' in message) {
                                            this.$delete(this.supportThread.messages[index], 'is_highlighted');
                                        }
                                    });
                                }, 4000);
                            }
                        });
                    }
                });
            },
            onIgPopinClosed() {
                if (this.hasPendingReplies) {
                    this.getReplies();
                }
            }
        },
        mounted() {
            this.canShowReply = !this.supportThread.archived && !(['refund', 'pending', 'close', 'archived'].includes(this.supportThread.status));
            this.canCheckReply = this.customerSupportOpenTicketCount < this.customerSupportOpenTicketThreshold;
            this.checkReplyAsync();
            window.addEventListener('igPopinClosed', this.onIgPopinClosed);
        }
    });
});
