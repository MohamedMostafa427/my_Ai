Vue.component('comment-write-box', {
    name: 'ArticleCommentWriteBox',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.strings],
    props: {
        isShowingByDefault: {
            default: false,
            Type: Boolean
        },
        originalText: {
            default: null,
            Type: String
        },
        currentCommentId: {
            default: null,
            Type: String
        },
        parentCommentId: {
            default: null,
            Type: Number
        },
        repliedCommentId: {
            default: null,
            Type: Number
        },
        repliedUserId: {
            default: null,
            Type: Number
        },
        repliedUserNickname: {
            default: null,
            Type: String
        }
    },
    data() {
        return {
            textField: null,
            isShowing: false,
            textMaxCharLength: 1000
        }
    },
    computed: {
        userAvatarLink() {
            if ('user' in window) {
                return window.user.avatar_url;
            }
            return null;
        }, placeholder() {
            return this.repliedUserNickname ? this.decodeHtml(`${this.$root.defines._NEWSARTICLE_COMMENT_REPLY_TO_PLACEHOLDER_}${this.repliedUserNickname}`) : this.$root.defines._NEWSARTICLE_COMMENT_INPUT_PLACEHOLDER_
        }, remainingChar() {
            if (null === this.textField) {
                return 0;
            }
            return this.textField.length;
        }
    },
    methods: {
        submit() {
            if (null === this.textField || '' === this.textField) {
                return false;
            }
            if (null !== this.originalText && this.originalText.replace(/<br\s*[\/]?>/gi, "") === this.textField) {
                return false;
            }
            this.$emit('save-comment', {
                content: this.textField,
                current_comment_id: this.currentCommentId,
                parent_comment_id: this.parentCommentId,
                replied_comment_id: this.repliedCommentId,
                replied_user_id: this.repliedUserId
            });
            this.hide();
        }, show() {
            this.resetTextField();
            this.isShowing = true;
            this.$nextTick(() => {
                this.adjustTextareaHeight();
            });
        }, hide() {
            if (!this.isShowingByDefault) {
                this.isShowing = false;
                this.$emit('cancel-edit', true);
            }
            this.resetTextField();
            this.resetTextareaHeight();
        }, handleTextArea(event) {
            if ('Enter' === event.key && !event.shiftKey) {
                event.preventDefault();
                this.submit();
            }
        }, adjustTextareaHeight() {
            if (this.$refs.textAreaRef) {
                const $textAreaRef = this.isShowingByDefault ? this.$refs.textAreaRef : this.$refs.textAreaRef[0];
                this.resetTextareaHeight();
                $textAreaRef.style.height = `${$textAreaRef.scrollHeight}px`;
            }
        }, resetTextareaHeight() {
            if (this.$refs.textAreaRef) {
                const $textAreaRef = this.isShowingByDefault ? this.$refs.textAreaRef : this.$refs.textAreaRef[0];
                $textAreaRef.style.height = 'auto';
            }
        }, resetTextField() {
            if (null !== this.originalText) {
                this.textField = this.originalText.replace(/<br\s*[\/]?>/gi, "");
            } else {
                this.textField = null;
            }
        }
    },
    mounted() {
        this.adjustTextareaHeight();
        this.$nextTick(() => {
            this.resetTextField();
            if (this.isShowingByDefault) {
                this.isShowing = this.isShowingByDefault;
            }
        });
    }
});;
Vue.component('comment-votes', {
    name: 'ArticleCommentVotes',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid],
    props: {
        articleId: {
            required: true,
            type: Number
        },
        commentId: {
            required: true,
            type: Number
        },
        voteCount: {
            required: true,
            type: Object
        },
        userChoosenVote: {
            default: null,
            required: false,
            type: String
        },
        isVoteActivated: {
            default: true,
            type: Boolean
        }
    },
    data() {
        return {
            canSendVote: this.isVoteActivated,
            votes: {...this.voteCount
            },
            userVote: this.userChoosenVote
        }
    },
    methods: {
        vote(isUpvote = false) {
            if (!this.canSendVote) {
                return false;
            }
            this.canSendVote = false;
            let vote = isUpvote ? 'upvote' : 'downvote';
            $.ajax({
                type: 'POST',
                url: `${window.location.origin}${window.location.pathname}comments/${this.commentId}/votes`,
                data: {
                    vote: this.userVote === vote ? null : vote,
                    usid: this.getUsid()
                },
                dataType: 'JSON',
                success: () => {
                    if (this.userVote === vote) {
                        this.votes[vote] --;
                        this.userVote = null;
                    } else {
                        if (null !== this.userVote) {
                            this.votes[this.userVote] --;
                        }
                        this.votes[vote] ++;
                        this.userVote = vote;
                    }
                }
            }).always(() => {
                this.canSendVote = true;
            });
        }
    }
});;
Vue.component('comment-entity', {
    name: 'ArticleCommentEntity',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid],
    props: {
        comment: {
            required: true,
            type: Object
        },
        articleId: {
            required: true,
            type: Number
        },
        emitOptions: {
            required: true,
            type: Object
        },
        canAdminDisable: {
            required: false,
            type: Boolean,
            default: false
        }
    },
    data() {
        return {
            canShowSeeMore: false,
            isEditing: false,
            divAuthorizedMaxSize: 300
        }
    },
    computed: {
        isParent() {
            return null === this.comment.parent_comment_id;
        }, isCommentRemoved() {
            return this.comment.is_removed;
        }, isAuthorRemoved() {
            return this.comment.is_author_removed;
        }, commentText() {
            return this.isCommentRemoved ? this.$root.defines._NEWSARTICLE_COMMENT_DELETED_ : this.comment.content;
        }, deleteDefine() {
            return this.canAdminDisable ? `${this.$root.defines._NEWSARTICLE_COMMENT_DISABLE_ACTION_}(admin)` : this.$root.defines._NEWSARTICLE_COMMENT_REMOVE_ACTION_
        }, reactionDivHeight() {
            if (!this.$refs.reactionDivRef) {
                return null;
            }
            return this.$refs.reactionDivRef[0].offsetHeight;
        }, isReactionDivHeightSuperiorToAuthorized() {
            return null !== this.reactionDivHeight && this.reactionDivHeight > this.divAuthorizedMaxSize;
        }, tagTime() {
            return moment(this.comment.created_at * 1000).fromNow();
        }, isUserOwnComment() {
            return 'user' in window && this.comment.user && this.comment.user.user_id === window.user.id;
        }, canUserRemove() {
            return this.isUserOwnComment;
        }, canEdit() {
            let commentDate = new Date(this.comment.created_at * 1000);
            let currentDate = new Date();
            let yesterdayDate = new Date();
            yesterdayDate.setDate(currentDate.getDate() - 1);
            return this.isUserOwnComment && !this.isCommentRemoved && (commentDate.getTime() > yesterdayDate.getTime() && commentDate.getTime() < currentDate.getTime());
        }, canRemove() {
            return !this.isCommentRemoved && (this.canAdminDisable || this.canUserRemove);
        }, canSeeActions() {
            return this.isUserOwnComment;
        }
    },
    methods: {
        toggleSeeMore() {
            this.canShowSeeMore = !this.canShowSeeMore;
        }, showReplyWriteBox() {
            this.$nextTick(() => {
                this.$refs.replyWriteBox[0].show();
            });
        }, showEditWriteBox() {
            this.$nextTick(() => {
                this.$refs.editWriteBox[0].show();
            });
        }, edit() {
            if (!this.canEdit) {
                return false;
            }
            this.isEditing = true;
            this.showEditWriteBox();
        }, cancelEdit() {
            this.isEditing = false;
        }, actionHighlightComment(repliedCommentId) {
            this.$emit('custom-event', {
                type: this.emitOptions.HIGHLIGHT,
                id: repliedCommentId,
                is_parent: this.isParent
            });
        }, actionSaveComment(body) {
            this.$emit('custom-event', {
                type: this.emitOptions.SAVE,
                ...body
            });
            this.cancelEdit();
        }, disable() {
            if (!this.canRemove || !confirm(this.$root.defines._NEWSARTICLE_COMMENT_REMOVE_CONFIRM_)) {
                return false;
            }
            $.ajax({
                type: 'DELETE',
                url: `${window.location.origin}${window.location.pathname}comments/${this.comment.id}`,
                data: {
                    isAdminDisable: this.canAdminDisable,
                    usid: this.getUsid()
                },
                dataType: 'JSON',
                success: () => {
                    this.$emit('custom-event', {
                        type: this.emitOptions.REMOVE,
                        id: this.comment.id,
                        is_parent: this.isParent,
                        is_admin_disable: this.canAdminDisable
                    });
                }
            });
        }, report() {
            if (!confirm(this.$root.defines._NEWSARTICLE_COMMENT_REPORT_)) {
                return false;
            }
            $.ajax({
                type: 'PATCH',
                url: `${window.location.origin}${window.location.pathname}comments/${this.comment.id}/report`,
                data: {
                    isAdminDisable: this.canAdminDisable,
                    usid: this.getUsid()
                },
                dataType: 'JSON',
                success: () => {
                    this.$emit('custom-event', {
                        type: this.emitOptions.REPORT,
                        id: this.comment.id,
                        is_parent: this.isParent
                    });
                }
            });
        }
    },
    mounted() {
        if (this.isReactionDivHeightSuperiorToAuthorized) {
            this.canShowSeeMore = true;
        }
    }
});;
Vue.component('comment-thread', {
    name: 'ArticleCommentThread',
    delimiters: ['%%', '%%'],
    props: {
        thread: {
            required: true,
            type: Object
        },
        articleId: {
            required: true,
            type: Number
        }
    },
    data() {
        return {
            emitOptions: {
                REMOVE: 'remove-comment',
                REPORT: 'report-comment',
                HIGHLIGHT: 'highlight-comment',
                SAVE: 'save-comment',
                EDIT: 'edit-comment'
            }
        }
    },
    methods: {
        handleCustomEvent(event) {
            if (!Object.values(this.emitOptions).includes(event.type)) {
                return false;
            }
            if (!event.is_parent) {
                event.parent_comment_id = this.thread.id;
            }
            this.$emit(event.type, event);
        }
    }
});;
Vue.component('comment-component', {
    name: 'ArticleCommentComponent',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid],
    props: {
        commentsCount: {
            required: true,
            type: Number
        },
        articleId: {
            required: true,
            type: Number
        }
    },
    data() {
        return {
            isCommentInit: false,
            comments: [],
            isInit: false,
            highlightTimeout: null,
            highlightElement: null,
            totalCommentsCount: this.commentsCount
        }
    },
    computed: {
        isLoading() {
            return !this.isCommentInit;
        }, commentCountLabel() {
            return `${this.totalCommentsCount}&nbsp${this.totalCommentsCount>1?this.$root.defines._NEWSARTICLE_COMMENT_PLURAL_:this.$root.defines._NEWSARTICLE_COMMENT_SINGLE_}`;
        }
    },
    methods: {
        isInViewport(element, padding = 0) {
            if (!element) {
                return false;
            }
            return element.getBoundingClientRect().top - (window.innerHeight || document.documentElement.clientHeight) - padding < 0;
        }, init() {
            this.isInit = true;
            this.loadMore();
        }, loadMore() {
            $.ajax({
                type: 'GET',
                url: `${window.location.origin}${window.location.pathname}comments/`,
                dataType: 'JSON',
            }).done((data) => {
                this.isCommentInit = true;
                for (const loadedComment of data.content.comments) {
                    this.comments.push(loadedComment);
                }
            })
        }, eventSaveComment(body) {
            $.ajax({
                type: 'POST',
                url: `${window.location.origin}${window.location.pathname}comments/`,
                data: {...body, usid: this.getUsid()
                },
                dataType: 'JSON',
                success: (data) => {
                    let {
                        comment, isNew
                    } = data.content;
                    const parentCommentId = comment.parent_comment_id;
                    const commentId = comment.id;
                    const threadIndex = parentCommentId ? this.comments.findIndex(thread => thread.id === parentCommentId) : this.comments.findIndex(thread => thread.id === commentId);
                    if (isNew) {
                        if (threadIndex > -1) {
                            this.comments[threadIndex].children.push(comment);
                        } else {
                            if (this.comments.length >= 20) {
                                this.comments.pop();
                            }
                            this.comments.unshift(comment);
                        }
                    } else {
                        if (parentCommentId) {
                            const commentIndex = this.comments[threadIndex].children.findIndex(comment => comment.id === commentId);
                            this.comments[threadIndex].children[commentIndex] = comment;
                        } else {
                            this.comments[threadIndex].content = comment.content;
                        }
                    }
                    this.totalCommentsCount++;
                }
            }).always(() => {
                this.canSendVote = true;
            });
        }, eventRemoveComment(event) {
            const index = this.comments.findIndex(comment => comment.id === (event.parent_comment_id || event.id));
            if (undefined !== event.parent_comment_id && null !== event.parent_comment_id) {
                const childIndex = this.comments[index].children.findIndex(child => child.id === event.id);
                if (event.is_admin_disable) {
                    this.comments[index].children.splice(childIndex, 1);
                } else {
                    this.comments[index].children[childIndex].is_removed = true;
                }
            } else {
                if (event.is_admin_disable) {
                    this.comments.splice(index, 1);
                } else {
                    this.comments[index].is_removed = true;
                }
            }
            this.totalCommentsCount--;
        }, eventReportComment(event) {
            const index = this.comments.findIndex(comment => comment.id === (event.parent_comment_id || event.id));
            if (undefined !== event.parent_comment_id && null !== event.parent_comment_id) {
                const childIndex = this.comments[index].children.findIndex(child => child.id === event.id);
                this.comments[index].children[childIndex].is_reported = true;
            } else {
                this.comments[index].is_reported = true;
            }
        }, eventHighlightComment(event) {
            if (null !== this.highlightTimeout) {
                this.highlightElement.classList.remove('highlight');
                this.highlightElement = null;
                clearTimeout(this.highlightTimeout);
            }
            this.highlightElement = document.getElementById(`comment-${event.id}`);
            this.highlightElement.classList.add('highlight');
            this.highlightTimeout = setTimeout(() => {
                this.highlightElement.classList.remove('highlight');
                this.highlightElement = null;
                this.highlightTimeout = null;
            }, 3000);
        }
    },
    mounted() {
        const listener = () => {
            if (!this.isInit) {
                if (this.isInViewport(this.$refs.container, 300)) {
                    this.init();
                    document.removeEventListener('scroll', listener);
                }
            }
        };
        document.addEventListener('scroll', listener);
        listener();
    }
});;
Vue.component('reaction-component', {
    name: 'ArticleReactionComponent',
    delimiters: ['%%', '%%'],
    mixins: [Mixins.usid],
    props: {
        articleId: {
            required: true,
            type: Number
        },
        countByReaction: {
            required: true,
            type: Object | Array
        },
        emojis: {
            required: true,
            type: Array
        },
        userReaction: {
            default: null,
            type: String,
            required: false
        }
    },
    data() {
        return {
            isSubmitting: false,
            canShowEmojisPanel: false,
            reactionsCountObject: {},
            selectedUserEmoji: this.userReaction
        }
    },
    computed: {
        reactions() {
            let emojisUsedToReactArray = [];
            Object.keys(this.reactionsCountObject).forEach((emoji) => {
                if (this.reactionsCountObject[emoji] > 0) {
                    emojisUsedToReactArray.push(emoji);
                }
            });
            let sortedEmojisByDescendingReactionsCount = emojisUsedToReactArray.sort((a, b) => {
                return this.reactionsCountObject[b] - this.reactionsCountObject[a];
            });
            let result = [];
            sortedEmojisByDescendingReactionsCount.reverse().forEach((emoji) => {
                result.push({
                    key: emoji,
                    value: this.reactionsCountObject[emoji]
                });
            });
            return result.sort((a, b) => {
                return b.value - a.value;
            });
        }
    },
    methods: {
        react(emojiName) {
            if (this.isSubmitting) {
                return false;
            }
            this.isSubmitting = true;
            $.ajax({
                type: 'POST',
                url: `${window.location.origin}${window.location.pathname}reactions/`,
                data: {
                    usid: this.getUsid(),
                    process: 'addReaction',
                    reaction: this.selectedUserEmoji === emojiName ? null : emojiName
                },
                dataType: 'JSON',
                success: () => {
                    if (this.selectedUserEmoji === emojiName) {
                        this.reactionsCountObject[emojiName] --;
                        this.selectedUserEmoji = null;
                    } else {
                        if (null !== this.selectedUserEmoji) {
                            this.reactionsCountObject[this.selectedUserEmoji] --;
                        }
                        this.reactionsCountObject[emojiName] ++;
                        this.selectedUserEmoji = emojiName;
                    }
                }
            }).always(() => {
                if (this.canShowEmojisPanel) {
                    this.togglePanel();
                }
                this.isSubmitting = false;
            });
        }, togglePanel() {
            this.canShowEmojisPanel = !this.canShowEmojisPanel;
            if (this.canShowEmojisPanel) {
                document.addEventListener('click', this.handleClickOuttaPanel);
            }
        }, handleClickOuttaPanel(event) {
            if (!this.canShowEmojisPanel) {
                return;
            }
            const emojiPanel = document.getElementById('emoji-panel');
            if (emojiPanel !== event.target) {
                this.canShowEmojisPanel = false;
                document.removeEventListener('click', this.handleClickOuttaPanel);
            }
        }, createReactionCountObject() {
            let reactionCountObject = {};
            this.emojis.forEach((emoji) => {
                reactionCountObject[emoji] = 0;
            });
            return reactionCountObject;
        }
    },
    created() {
        this.reactionsCountObject = {...this.createReactionCountObject(), ...this.countByReaction
        }
    }
});;
window.app = null;
defer(function() {
    window.app = new Vue({
        el: '#blog-article-app',
        name: 'BlogArticle',
        delimiters: ['%%', '%%'],
        data() {
            return {
                blogArticleId: window.blogArticleId,
                blogArticleTitle: window.blogArticleTitle,
                countByReaction: window.countByReaction,
                defines: window.defines,
                emojis: window.emojis,
                totalCommentsCount: window.totalCommentsCount,
                userReaction: window.userReaction
            }
        },
        methods: {
            share() {
                const url = window.location.href;
                if (navigator.canShare) {
                    navigator.share({
                        title: this.blogArticleTitle,
                        url: url
                    });
                } else {
                    if (window.isUAG && !window.isIOS) {
                        return;
                    }
                    navigator.clipboard.writeText(url);
                }
            }
        }
    });
});
