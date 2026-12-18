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
    const MARKDOWN_IMAGE_PLACEHOLDER = 'Describe the image';
    const MARKDOWN_IMAGE_UPLOADING_MARKER = '![uploading, please wait…]()';
    const igMarkdownMediaPathRules = {};

    function igGetMarkdownMediaPathRule(key, pathPattern) {
        if (undefined === igMarkdownMediaPathRules[key]) {
            igMarkdownMediaPathRules[key] = new RegExp(pathPattern.slice(1, -1));
        }
        return igMarkdownMediaPathRules[key];
    }

    function igResolveMarkdownMediaHandler(path) {
        const handlers = window.markdownMediaHandlers || {};
        for (const key in handlers) {
            if (!Object.prototype.hasOwnProperty.call(handlers, key)) {
                continue;
            }
            const handler = handlers[key];
            if (!handler.pathPattern) {
                continue;
            }
            if (igGetMarkdownMediaPathRule(key, handler.pathPattern).test(path)) {
                return handler;
            }
        }
        return null;
    }

    function igGetMarkdownMediaHandler(key) {
        return (window.markdownMediaHandlers || {})[key] || null;
    }

    function igBuildMarkdownMediaUrl(path, size) {
        const cdn = (window.IG_CDN_URL || (window.URLS && window.URLS.CDN) || '').replace(/\/$/, '');
        if (!size) {
            return cdn + '/images/' + path;
        }
        const segments = path.split('/');
        const fileName = segments.pop();
        return cdn + '/images/' + segments.join('/') + '/generated/' + size + '/' + fileName;
    }

    function igEscapeHtmlAttribute(value) {
        return String(value).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;').replace(/'/g, '&#39;');
    }

    function igRenderMarkdownImage(path, alt, className) {
        const handler = igResolveMarkdownMediaHandler(path);
        if (null === handler) {
            return null;
        }
        const sizes = handler.sizes || {};
        let sources = '';
        Object.keys(sizes).forEach(function(maxWidth) {
            sources += '<source srcset="' + igBuildMarkdownMediaUrl(path, sizes[maxWidth]) + '"' + ' media="(max-width: ' + parseInt(maxWidth, 10) + 'px)">';
        });
        const altAttribute = alt ? ' alt="' + igEscapeHtmlAttribute(alt) + '"' : '';
        const classes = className ? 'markdown-image ' + className : 'markdown-image';
        const picture = '<picture class="' + classes + '">' + sources + '<img src="' + igBuildMarkdownMediaUrl(path, handler.defaultSize) + '"' + altAttribute + ' loading="lazy">' + '</picture>';
        return '<a href="' + igBuildMarkdownMediaUrl(path) + '" target="_blank" rel="noopener">' + picture + '</a>';
    }

    function igGetMarkdownParser() {
        if (typeof marked === 'undefined') {
            console.warn('Marked.js is not found!');
            return null;
        }
        if (!igGetMarkdownParser.instance) {
            const parser = new marked.Marked({
                gfm: true,
                breaks: true
            });
            const renderer = {
                link: function(token) {
                    return igRenderMarkdownLink(token.href, this.parser.parseInline(token.tokens));
                },
                image: function(token) {
                    const html = igRenderMarkdownImage(String(token.href || '').trim().replace(/^\/+/, ''), token.text);
                    return null === html ? (token.text || '') : html;
                },
                checkbox: function(token) {
                    return '[' + (token.checked ? 'x' : ' ') + ']';
                }
            };
            const imageWithClassExtension = {
                name: 'imageWithClass',
                level: 'inline',
                start: function(src) {
                    const match = src.match(/!\[/);
                    return match ? match.index : undefined;
                },
                tokenizer: function(src) {
                    const rule = /^!\[([^\]]*)\]\(\s*([^)\s]+)(?:\s+"[^"]*")?\s*\)\{\.([a-zA-Z0-9_-]+)\}/;
                    const match = rule.exec(src);
                    if (match) {
                        return {
                            type: 'imageWithClass',
                            raw: match[0],
                            href: match[2],
                            text: match[1],
                            className: match[3]
                        };
                    }
                },
                renderer: function(token) {
                    const html = igRenderMarkdownImage(String(token.href || '').trim().replace(/^\/+/, ''), token.text, token.className);
                    return null === html ? (token.text || '') : html;
                }
            };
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
                    const match = src.match(/\n(?:&gt;|>)[ \t]?\[!/i);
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
                    return '<div class="alerts ' + token.alertType + '">' + this.parser.parseInline(token.tokens) + '</div>';
                }
            };
            const quoteExtension = {
                name: 'quote',
                level: 'block',
                start: function(src) {
                    const match = src.match(/\n(?:&gt;|>)/);
                    return match ? match.index : undefined;
                },
                tokenizer: function(src) {
                    const block = /^(?:(?:&gt;|>)[^\n]*(?:\n|$))+/.exec(src);
                    if (!block) {
                        return;
                    }
                    const stripped = block[0].replace(/^(?:&gt;|>)[ \t]?/gm, '');
                    if (alertHeaderRule.test(stripped)) {
                        return;
                    }
                    const previousTop = this.lexer.state.top;
                    this.lexer.state.top = true;
                    const tokens = this.lexer.blockTokens(stripped);
                    this.lexer.state.top = previousTop;
                    return {
                        type: 'quote',
                        raw: block[0],
                        tokens: tokens
                    };
                },
                renderer: function(token) {
                    return '<blockquote>' + this.parser.parse(token.tokens) + '</blockquote>';
                }
            };
            const underlineExtension = {
                name: 'underline',
                level: 'inline',
                start: function(src) {
                    const match = src.match(/\+\+/);
                    return match ? match.index : undefined;
                },
                tokenizer: function(src) {
                    const match = /^\+\+([\s\S]+?)\+\+/.exec(src);
                    if (match) {
                        return {
                            type: 'underline',
                            raw: match[0],
                            tokens: this.lexer.inlineTokens(match[1])
                        };
                    }
                },
                renderer: function(token) {
                    return '<u>' + this.parser.parseInline(token.tokens) + '</u>';
                }
            };
            const alignExtension = {
                name: 'align',
                level: 'inline',
                start: function(src) {
                    const match = src.match(/=(?:left|center|right)=/);
                    return match ? match.index : undefined;
                },
                tokenizer: function(src) {
                    const match = /^=(left|center|right)=([\s\S]+?)=\1=/.exec(src);
                    if (match) {
                        return {
                            type: 'align',
                            raw: match[0],
                            align: match[1],
                            tokens: this.lexer.inlineTokens(match[2])
                        };
                    }
                },
                renderer: function(token) {
                    return '<span style="display: block; text-align: ' + token.align + '">' + this.parser.parseInline(token.tokens) + '</span>';
                }
            };
            parser.use({
                renderer: renderer,
                extensions: [imageWithClassExtension, linkWithClassExtension, alertExtension, quoteExtension, underlineExtension, alignExtension]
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

    function stripBreaksAfterAlign(tokens) {
        if (!Array.isArray(tokens)) {
            return;
        }
        for (let i = 0; i < tokens.length; i++) {
            const token = tokens[i];
            if (token.type === 'align') {
                while (tokens[i + 1] && (tokens[i + 1].type === 'br' || tokens[i + 1].type === 'space')) {
                    tokens.splice(i + 1, 1);
                }
            }
            if (Array.isArray(token.tokens)) {
                stripBreaksAfterAlign(token.tokens);
            }
            if (Array.isArray(token.items)) {
                token.items.forEach(function(item) {
                    stripBreaksAfterAlign(item.tokens);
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
        stripBreaksAfterAlign(tokens);
        return parser.parser(tokens);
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
    const MARKDOWN_WRAPPERS = {
        bold: {
            marker: '**'
        },
        italic: {
            marker: '*',
            guard: function(s) {
                return !s.startsWith('**');
            }
        },
        underline: {
            marker: '++'
        },
        strikethrough: {
            marker: '~~'
        },
        'code-inline': {
            marker: '`',
            guard: function(s) {
                return !s.startsWith('``');
            }
        },
        'align-left': {
            marker: '=left=',
            skipLengthCheck: true
        },
        'align-center': {
            marker: '=center=',
            skipLengthCheck: true
        },
        'align-right': {
            marker: '=right=',
            skipLengthCheck: true
        },
    };
    const MARKDOWN_LINE_PREFIXES = {
        bullet: {
            detect: /^- /,
            prefix: function() {
                return '- ';
            },
            placeholder: '- '
        },
        number: {
            detect: /^\d+\.\s/,
            prefix: function(i) {
                return (i + 1) + '. ';
            },
            placeholder: '1. '
        },
        quote: {
            detect: /^> (?!\[!)/,
            prefix: function() {
                return '> ';
            },
            placeholder: '> '
        },
    };
    const MARKDOWN_HEADINGS = {
        'heading-1': 1,
        'heading-2': 2,
        'heading-3': 3,
    };
    const MARKDOWN_ALERTS = {
        'alert-notice': 'NOTICE',
        'alert-success': 'SUCCESS',
        'alert-warning': 'WARNING',
        'alert-error': 'ERROR',
    };
    const HTTPS_URL_RULE = /^https:\/\/(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\.)+(?:[a-z]{2,}|xn--[a-z0-9]+)(?::\d{1,5})?(?:[/?#]\S*)?$/i;
    const VARIABLE_TRIGGER_RULE = /(?:^|[^\w@])@(\w+)$/;

    function toggleMarkdownWrapper(selected, config) {
        const marker = config.marker;
        const longEnough = config.skipLengthCheck || selected.length > marker.length * 2;
        const isWrapped = longEnough && selected.startsWith(marker) && selected.endsWith(marker) && (!config.guard || config.guard(selected));
        if (isWrapped) {
            return {
                replacement: selected.slice(marker.length, -marker.length),
                selectFrom: 0,
                selectTo: 0
            };
        }
        const replacement = marker + (selected || 'text') + marker;
        return {
            replacement: replacement,
            selectFrom: marker.length,
            selectTo: replacement.length - marker.length
        };
    }

    function toggleMarkdownLinePrefix(selected, lines, needsNewline, config) {
        if (selected && lines.every(function(line) {
                return config.detect.test(line);
            })) {
            return {
                replacement: lines.map(function(line) {
                    return line.replace(config.detect, '');
                }).join('\n'),
                selectFrom: 0,
                selectTo: 0,
            };
        }
        if (selected && lines.length > 1) {
            const replacement = lines.map(function(line, i) {
                return config.prefix(i) + line;
            }).join('\n');
            return {
                replacement: replacement,
                selectFrom: 0,
                selectTo: replacement.length
            };
        }
        const item = selected || 'item';
        const replacement = (needsNewline ? '\n' : '') + config.placeholder + item;
        return {
            replacement: replacement,
            selectFrom: replacement.length - item.length,
            selectTo: replacement.length
        };
    }

    function buildMarkdownLink(selected) {
        const linkMatch = selected.match(/^\[(.+)\]\(.+\)$/);
        if (linkMatch) {
            return {
                replacement: linkMatch[1],
                selectFrom: 0,
                selectTo: 0
            };
        }
        const url = (window.prompt('URL:') || '').trim();
        if (!url) {
            return null;
        }
        if (!HTTPS_URL_RULE.test(url)) {
            window.alert('Please enter a valid link starting with https://');
            return null;
        }
        const linkText = selected || 'link text';
        const replacement = '[' + linkText + '](' + url + ')';
        return {
            replacement: replacement,
            selectFrom: 1,
            selectTo: 1 + linkText.length
        };
    }
    const VARIABLE_ANCHOR_BREAKERS_RULE = /[[\]\n]/;

    function buildVariableInsertion(variable, anchorText, value) {
        const isEmpty = !value;
        const text = isEmpty ? '{' + variable.key + '}' : value;
        const span = {
            key: variable.key,
            text: text,
            isEmpty: isEmpty
        };
        const selection = String(anchorText || '');
        const anchor = selection.trim();
        if (!variable.isLink || '' === anchor || VARIABLE_ANCHOR_BREAKERS_RULE.test(anchor)) {
            return Object.assign({
                replacement: text,
                offset: 0
            }, span);
        }
        const leadingSpaces = selection.substring(0, selection.length - selection.trimStart().length);
        const trailingSpaces = selection.substring(selection.trimEnd().length);
        const prefix = leadingSpaces + '[' + anchor + '](';
        return Object.assign({
            replacement: prefix + text + ')' + trailingSpaces,
            offset: prefix.length
        }, span);
    }

    function toggleMarkdownHeading(selected, lines, needsNewline, level) {
        const prefix = '#'.repeat(level) + ' ';
        const headingRule = /^#{1,6} /;
        if (selected && lines.every(function(line) {
                return line.startsWith(prefix);
            })) {
            return {
                replacement: lines.map(function(line) {
                    return line.slice(prefix.length);
                }).join('\n'),
                selectFrom: 0,
                selectTo: 0,
            };
        }
        if (selected) {
            const replacement = lines.map(function(line) {
                return prefix + line.replace(headingRule, '');
            }).join('\n');
            return {
                replacement: replacement,
                selectFrom: 0,
                selectTo: replacement.length
            };
        }
        const replacement = (needsNewline ? '\n' : '') + prefix + 'heading';
        return {
            replacement: replacement,
            selectFrom: replacement.length - 'heading'.length,
            selectTo: replacement.length
        };
    }

    function toggleMarkdownCodeBlock(selected, needsNewline) {
        const fence = '```';
        if (selected.startsWith(fence) && selected.endsWith(fence) && selected.length > fence.length * 2) {
            const inner = selected.slice(fence.length, -fence.length).replace(/^\n/, '').replace(/\n$/, '');
            return {
                replacement: inner,
                selectFrom: 0,
                selectTo: 0
            };
        }
        const body = selected || 'code';
        const replacement = (needsNewline ? '\n' : '') + fence + '\n' + body + '\n' + fence;
        const from = (needsNewline ? 1 : 0) + fence.length + 1;
        return {
            replacement: replacement,
            selectFrom: from,
            selectTo: from + body.length
        };
    }

    function toggleMarkdownAlert(selected, lines, needsNewline, alertType) {
        const headerRule = /^> \[!(NOTICE|SUCCESS|WARNING|ERROR)\][ \t]*\n?/i;
        if (selected && headerRule.test(selected) && lines.every(function(line) {
                return line.startsWith('> ');
            })) {
            const stripped = lines.map(function(line) {
                return line.replace(/^> ?/, '');
            }).join('\n');
            return {
                replacement: stripped.replace(/^\[!(NOTICE|SUCCESS|WARNING|ERROR)\][ \t]*\n?/i, ''),
                selectFrom: 0,
                selectTo: 0
            };
        }
        const content = selected || 'text';
        const body = content.split('\n').map(function(line) {
            return '> ' + line;
        }).join('\n');
        const replacement = (needsNewline ? '\n' : '') + '> [!' + alertType + ']\n' + body;
        if (selected) {
            return {
                replacement: replacement,
                selectFrom: 0,
                selectTo: replacement.length
            };
        }
        return {
            replacement: replacement,
            selectFrom: replacement.length - content.length,
            selectTo: replacement.length
        };
    }
    const MARKDOWN_TOOLBAR_GROUPS = [
        [{
            tag: 'bold',
            title: 'Bold',
            icon: 'fa-bold'
        }, {
            tag: 'italic',
            title: 'Italic',
            icon: 'fa-italic'
        }, {
            tag: 'underline',
            title: 'Underline',
            icon: 'fa-underline'
        }, {
            tag: 'strikethrough',
            title: 'Strikethrough',
            icon: 'fa-strikethrough'
        }, ],
        [{
            tag: 'bullet',
            title: 'Bullet list',
            icon: 'fa-list-ul'
        }, {
            tag: 'number',
            title: 'Numbered list',
            icon: 'fa-list-ol'
        }, {
            tag: 'quote',
            title: 'Quote',
            icon: 'fa-quote-left'
        }, ],
        [{
            dropdown: 'heading',
            title: 'Heading',
            icon: 'fa-heading',
            items: [{
                tag: 'heading-1',
                label: 'Heading 1'
            }, {
                tag: 'heading-2',
                label: 'Heading 2'
            }, {
                tag: 'heading-3',
                label: 'Heading 3'
            }, ],
        }, ],
        [{
            tag: 'align-left',
            title: 'Align left',
            icon: 'fa-align-left'
        }, {
            tag: 'align-center',
            title: 'Align center',
            icon: 'fa-align-center'
        }, {
            tag: 'align-right',
            title: 'Align right',
            icon: 'fa-align-right'
        }, ],
        [{
            tag: 'link',
            title: 'Link',
            icon: 'fa-link'
        }, {
            tag: 'image',
            title: 'Insert image',
            icon: 'fa-image'
        }, {
            dropdown: 'code',
            title: 'Code',
            icon: 'fa-code',
            items: [{
                tag: 'code-inline',
                label: 'Inline code'
            }, {
                tag: 'code-block',
                label: 'Code block'
            }, ],
        }, ],
        [{
            dropdown: 'alert',
            title: 'Alert box',
            icon: 'fa-exclamation-circle',
            items: [{
                tag: 'alert-notice',
                label: 'Notice'
            }, {
                tag: 'alert-success',
                label: 'Success'
            }, {
                tag: 'alert-warning',
                label: 'Warning'
            }, {
                tag: 'alert-error',
                label: 'Error'
            }, ],
        }, ],
    ];

    function replaceTextareaSelection(textarea, start, end, replacement) {
        if (start === end && replacement === '') {
            return;
        }
        textarea.focus({
            preventScroll: true
        });
        textarea.setSelectionRange(start, end);
        const isApplied = replacement === '' ? document.execCommand('delete') : document.execCommand('insertText', false, replacement);
        if (isApplied) {
            return;
        }
        textarea.value = textarea.value.substring(0, start) + replacement + textarea.value.substring(end);
        textarea.dispatchEvent(new Event('input', {
            bubbles: true
        }));
    }
    const CARET_MIRROR_STYLES = ['boxSizing', 'width', 'borderLeftWidth', 'borderRightWidth', 'borderTopWidth', 'borderBottomWidth', 'paddingLeft', 'paddingRight', 'paddingTop', 'paddingBottom', 'fontFamily', 'fontSize', 'fontWeight', 'fontStyle', 'fontVariant', 'lineHeight', 'letterSpacing', 'wordSpacing', 'textIndent', 'textTransform', 'tabSize', ];

    function getTextareaCaretPosition(textarea, index) {
        const computed = window.getComputedStyle(textarea);
        const mirror = document.createElement('div');
        CARET_MIRROR_STYLES.forEach(function(property) {
            mirror.style[property] = computed[property];
        });
        mirror.style.position = 'absolute';
        mirror.style.top = '0';
        mirror.style.left = '0';
        mirror.style.visibility = 'hidden';
        mirror.style.whiteSpace = 'pre-wrap';
        mirror.style.wordWrap = 'break-word';
        mirror.style.overflowWrap = 'break-word';
        mirror.style.overflow = 'hidden';
        mirror.style.height = 'auto';
        mirror.textContent = textarea.value.substring(0, index);
        const marker = document.createElement('span');
        marker.textContent = '\u200B';
        mirror.appendChild(marker);
        document.body.appendChild(mirror);
        const position = {
            top: marker.offsetTop - textarea.scrollTop,
            left: marker.offsetLeft - textarea.scrollLeft,
            lineHeight: parseFloat(computed.lineHeight) || parseFloat(computed.fontSize),
        };
        document.body.removeChild(mirror);
        return position;
    }
    Vue.component('markdown-toolbar', {
        delimiters: ['%%', '%%'],
        props: {
            value: {
                type: String,
                default: '',
            },
            isReadonly: {
                type: Boolean,
                default: false,
            },
            hasPreview: {
                type: Boolean,
                default: true,
            },
            previewMode: {
                type: String,
                default: 'split',
                validator(value) {
                    return ['split', 'toggle'].includes(value);
                },
            },
            whitelistedTags: {
                type: Array,
                default () {
                    return [];
                },
            },
            blacklistedTags: {
                type: Array,
                default () {
                    return [];
                },
            },
            rows: {
                type: [Number, String],
                default: 10,
            },
            textareaClasses: {
                type: [Array, Object, String],
                default () {
                    return [];
                },
            },
            historyKey: {
                type: [String, Number],
                default: '',
            },
            canShowVariables: {
                type: Boolean,
                default: false,
            },
            variables: {
                type: Array,
                default () {
                    return [];
                },
            },
            variableContext: {
                type: Object,
                default () {
                    return {};
                },
            },
            textareaId: {
                type: String,
                default: null,
            },
            placeholder: {
                type: String,
                default: null,
            },
            isDisabled: {
                type: Boolean,
                default: false,
            },
            mediaHandler: {
                type: String,
                default: '',
            },
        },
        data() {
            return {
                isPreviewVisible: this.hasPreview && 'split' === this.previewMode,
                currentOpenedDropdown: null,
                variableAutocompletion: {
                    isVisible: false,
                    query: '',
                    index: 0,
                    position: {
                        top: 0,
                        left: 0,
                        isAbove: false
                    },
                },
                insertedVariableRanges: [],
                isResolvingVariable: false,
                isUploadingMedia: false,
                insertedMedias: [],
                media: {
                    isModalVisible: false,
                    isUploading: false,
                    error: '',
                    file: null,
                    previewUrl: '',
                    range: {
                        start: 0,
                        end: 0
                    },
                },
            };
        },
        computed: {
            insertedMediaFileNames() {
                return this.insertedMedias.filter((media) => (this.value || '').includes(media.path)).map((media) => media.fileName);
            }, hasSplitPreview() {
                return this.hasPreview && 'split' === this.previewMode;
            }, isEditorHidden() {
                return this.hasPreview && 'toggle' === this.previewMode && this.isPreviewVisible;
            }, previewButtonTitle() {
                if ('toggle' === this.previewMode) {
                    return this.isPreviewVisible ? 'Back to writing' : 'Preview the rendered message';
                }
                return this.isPreviewVisible ? 'Hide preview' : 'Show preview';
            }, canHighlightVariables() {
                return this.canShowVariables && 0 !== Object.keys(this.variableContext).length;
            }, mediaHandlerDefinition() {
                return igGetMarkdownMediaHandler(this.mediaHandler);
            }, acceptedMediaMimeTypes() {
                return this.mediaHandlerDefinition ? this.mediaHandlerDefinition.acceptedMimeTypes.join(',') : '';
            }, acceptedMediaFormats() {
                return this.mediaHandlerDefinition ? this.mediaHandlerDefinition.acceptedFormats : '';
            }, canUploadMedia() {
                return '' !== this.mediaHandler && !this.isReadonly && !this.isDisabled;
            }, visibleToolbarGroups() {
                const whitelistedTags = this.whitelistedTags;
                const blacklistedTags = this.blacklistedTags;
                const canUploadMedia = this.canUploadMedia;
                const isTagVisible = function(tag) {
                    if ('image' === tag && !canUploadMedia) {
                        return false;
                    }
                    return (whitelistedTags.length === 0 || whitelistedTags.indexOf(tag) !== -1) && blacklistedTags.indexOf(tag) === -1;
                };
                return MARKDOWN_TOOLBAR_GROUPS.map(function(group) {
                    return group.map(function(button) {
                        if (!button.items) {
                            return isTagVisible(button.tag) ? button : null;
                        }
                        if (blacklistedTags.indexOf(button.dropdown) !== -1) {
                            return null;
                        }
                        const items = whitelistedTags.indexOf(button.dropdown) !== -1 ? button.items : button.items.filter(function(item) {
                            return isTagVisible(item.tag);
                        });
                        return items.length > 0 ? Object.assign({}, button, {
                            items: items
                        }) : null;
                    }).filter(Boolean);
                }).filter(function(group) {
                    return group.length > 0;
                });
            }, filteredVariables() {
                const query = this.variableAutocompletion.query.toLowerCase();
                if ('' === query) {
                    return this.variables;
                }
                return this.variables.filter(function(variable) {
                    return variable.key.toLowerCase().includes(query);
                });
            }, variableHighlightSegments() {
                if (!this.canHighlightVariables || 0 === this.insertedVariableRanges.length) {
                    return [{
                        text: this.value,
                        key: null
                    }];
                }
                const ranges = this.insertedVariableRanges.slice().sort(function(a, b) {
                    return a.start - b.start;
                });
                const segments = [];
                let cursor = 0;
                ranges.forEach(function(range) {
                    if (range.start > cursor) {
                        segments.push({
                            text: this.value.substring(cursor, range.start),
                            key: null
                        });
                    }
                    segments.push({
                        text: this.value.substring(range.start, range.end),
                        key: range.key,
                        isEmpty: range.isEmpty,
                    });
                    cursor = range.end;
                }, this);
                if (cursor < this.value.length) {
                    segments.push({
                        text: this.value.substring(cursor),
                        key: null
                    });
                }
                return segments;
            },
        },
        template: `<div v-if="!isReadonly":class="hasSplitPreview ? 'canned-editor-split' : 'canned-editor-single'"><div class="canned-md-editor"><div class="canned-md-toolbar btn-toolbar mb-1"><div
v-for="(group, groupIndex) in visibleToolbarGroups"
v-show="!isEditorHidden":key="groupIndex"
class="btn-group btn-group-sm"><template v-for="button in group"><button
v-if="!button.items":key="button.tag"
type="button"
class="btn btn-outline-secondary":title="button.title"@click="onInsert(button.tag)"><i class="fas":class="button.icon"></i></button><button
v-else:key="button.dropdown"
type="button"
class="btn btn-outline-secondary dropdown-toggle":title="button.title"@click.stop="toggleDropdown(button.dropdown)"><i class="fas":class="button.icon"></i></button><div
v-if="button.items":key="button.dropdown + '-menu'"
class="dropdown-menu":class="{ show: currentOpenedDropdown === button.dropdown }"><button
v-for="item in button.items":key="item.tag"
type="button"
class="dropdown-item"@click="selectFromDropdown(item.tag)">%%item.label%%</button></div></template></div><div v-if="canShowVariables"v-show="!isEditorHidden"class="btn-group btn-group-sm"><button
type="button"
class="btn btn-outline-secondary dropdown-toggle"
title="Insert variable"@click.stop="toggleDropdown('variables')">{}</button><div class="dropdown-menu":class="{ show: currentOpenedDropdown === 'variables' }"><button
v-for="variable in variables":key="variable.key"
type="button"
class="dropdown-item canned-variable-item"@click="selectVariableFromDropdown(variable)"><span class="canned-variable-key">%%variable.key%%</span><span v-if="variable.hint"class="canned-variable-hint">%%variable.hint%%</span></button></div></div><div v-if="hasPreview"class="btn-group btn-group-sm ms-auto"><button type="button"class="btn btn-outline-secondary":title="previewButtonTitle"@click="togglePreview()"><i class="fas":class="isPreviewVisible ? 'fa-eye-slash' : 'fa-eye'"></i><span v-if="'toggle' === previewMode"class="canned-preview-label">%%isPreviewVisible?'Write':'Preview'%%</span></button></div></div><div v-show="!isEditorHidden"class="canned-textarea-wrap"><div
v-if="canHighlightVariables"
ref="variableHighlight"
class="canned-variable-highlight"
aria-hidden="true"><span
v-for="(segment, index) in variableHighlightSegments":key="index":class="segment.key ? (segment.isEmpty ? 'is-variable is-empty' : 'is-variable') : null">%%segment.text%%</span></div><textarea:key="historyKey"
ref="textarea":id="textareaId":class="textareaClasses":rows="rows":value="value":placeholder="placeholder":disabled="isDisabled":readonly="isResolvingVariable || isUploadingMedia"@input="onTextareaInput"@keydown="onTextareaKeydown"@scroll="onTextareaScroll"@paste="onTextareaPaste"@blur="variableAutocompletion.isVisible = false"></textarea></div><p v-if="!isEditorHidden && insertedMediaFileNames.length"class="markdown-inserted-medias text-muted small mt-1 mb-0">Inserted images:%%insertedMediaFileNames.join(', ')%%</p><div
v-if="canShowVariables && !isEditorHidden && variableAutocompletion.isVisible && filteredVariables.length"
ref="variableAutocompletion"
class="canned-variable-suggestions":class="{ 'is-above': variableAutocompletion.position.isAbove }":style="{ top: variableAutocompletion.position.top + 'px', left: variableAutocompletion.position.left + 'px' }"><button
v-for="(variable, index) in filteredVariables":key="variable.key"
type="button":class="['canned-variable-suggestion-item', { active: variableAutocompletion.index === index }]"@mousedown.prevent="insertVariableFromSuggestion(variable)"@mouseenter="variableAutocompletion.index = index"><span class="canned-variable-key">%%variable.key%%</span><span v-if="variable.hint"class="canned-variable-hint">%%variable.hint%%</span></button></div><div
v-if="media.isModalVisible"
class="modal markdown-media-modal show"
tabindex="-1"
role="dialog"
style="display: block;"@click.self="closeMediaModal()"><div class="modal-dialog"role="document"><div class="modal-content"><div class="modal-header"><h4 class="modal-title">Insert an image</h4><button type="button"class="btn-close"aria-label="Close"@click="closeMediaModal()"></button></div><div class="modal-body"><image-drop-field
id="markdown-media-file":src="media.previewUrl":accept="acceptedMediaMimeTypes":reject-message="acceptedMediaFormats + ' only'":hint="acceptedMediaFormats + ' — 2 MB max.'":is-disabled="media.isUploading"@select="selectMediaFile"@remove="removeMediaFile"></image-drop-field><div v-if="media.error"class="text-danger mt-2">%%media.error%%</div></div><div class="modal-footer"><button
type="button"
class="btn btn-outline-secondary":disabled="media.isUploading"@click="closeMediaModal()">Cancel</button><button
type="button"
class="btn btn-primary":disabled="media.isUploading || null === media.file"@click="uploadMediaFromModal()">%%media.isUploading?'Uploading…':'Insert'%%</button></div></div></div></div><div v-if="media.isModalVisible"class="modal-backdrop show markdown-media-backdrop"></div></div><div v-if="hasPreview"v-show="isPreviewVisible"class="canned-editor-preview"><div v-if="value"v-markdown="value"></div><span v-else class="text-muted">Preview</span></div></div><div v-else class="canned-editor-preview"><div v-if="value"v-markdown="value"></div><span v-else class="text-muted">No content</span></div>`,
        watch: {
            historyKey() {
                this.variableAutocompletion.isVisible = false;
                this.insertedVariableRanges = [];
                this.$nextTick(this.syncHighlightMetrics);
            }, value() {
                if (this.canHighlightVariables) {
                    this.$nextTick(this.realignVariableRanges);
                }
            },
        },
        mounted() {
            document.addEventListener('click', this.closeDropdowns);
            if (this.canHighlightVariables) {
                this.syncHighlightMetrics();
            }
            if (this.canShowVariables) {
                this.checkVariableContext();
            }
        },
        beforeDestroy() {
            document.removeEventListener('click', this.closeDropdowns);
        },
        methods: {
            focus() {
                this.$refs.textarea ? .focus();
            }, resolveTemplate(template) {
                if ('toggle' === this.previewMode) {
                    this.isPreviewVisible = false;
                }
                const definitions = {};
                this.variables.forEach(function(variable) {
                    definitions[variable.key] = variable;
                });
                const parameters = {};
                const keys = [];
                const unresolvedValues = {};
                (template.match(/\{(\w+)\}/g) || []).forEach((placeholder) => {
                    const key = placeholder.slice(1, -1);
                    const variable = definitions[key];
                    if (undefined === variable || keys.includes(key)) {
                        return;
                    }
                    const variableParameters = this.collectVariableParameters(variable);
                    if (null === variableParameters) {
                        unresolvedValues[key] = '';
                        return;
                    }
                    Object.assign(parameters, variableParameters);
                    keys.push(key);
                });
                if (0 === keys.length) {
                    this.writeTemplate(template, unresolvedValues);
                    return;
                }
                this.isResolvingVariable = true;
                this.$emit('resolve-variables', {
                    keys: keys,
                    parameters: parameters,
                    onResolved: (values) => {
                        this.writeTemplate(template, Object.assign({}, unresolvedValues, values));
                    },
                    onSettled: () => {
                        this.isResolvingVariable = false;
                        this.$refs.textarea.readOnly = false;
                    },
                });
            }, writeTemplate(template, values) {
                const rule = /\{(\w+)\}/g;
                const ranges = [];
                let output = '';
                let lastIndex = 0;
                let match;
                while (null !== (match = rule.exec(template))) {
                    const value = values[match[1]];
                    if (undefined === value) {
                        continue;
                    }
                    const isEmpty = !value;
                    const replacement = isEmpty ? match[0] : value;
                    output += template.substring(lastIndex, match.index);
                    ranges.push({
                        start: output.length,
                        end: output.length + replacement.length,
                        key: match[1],
                        text: replacement,
                        isEmpty: isEmpty,
                    });
                    output += replacement;
                    lastIndex = match.index + match[0].length;
                }
                this.insertedVariableRanges = ranges;
                this.$emit('input', output + template.substring(lastIndex));
                this.$nextTick(this.focus);
            }, checkVariableContext() {
                const context = this.variableContext;
                if (0 === Object.keys(context).length) {
                    return;
                }
                const missing = {};
                this.variables.forEach(function(variable) {
                    (variable.parameters || []).forEach(function(parameter) {
                        if (!Object.prototype.hasOwnProperty.call(context, parameter)) {
                            missing[parameter] = (missing[parameter] || []).concat(variable.key);
                        }
                    });
                });
                const names = Object.keys(missing);
                if (0 === names.length) {
                    return;
                }
                window.alert('Markdown variables: missing context parameter(s)\n\n' + names.map(function(name) {
                    return '  ' + name + ' → ' + missing[name].join(', ');
                }).join('\n') + '\n\nPlease contact a developer.');
            }, onInsert(type) {
                if ('image' === type) {
                    this.openMediaModal();
                    return;
                }
                const edit = this.buildMarkdownEdit(type);
                if (edit === null) {
                    return;
                }
                const textarea = this.$refs.textarea;
                const scrollTop = textarea.scrollTop;
                const scrollLeft = textarea.scrollLeft;
                replaceTextareaSelection(textarea, edit.start, edit.end, edit.replacement);
                textarea.selectionStart = edit.selectionStart;
                textarea.selectionEnd = edit.selectionEnd;
                textarea.scrollTop = scrollTop;
                textarea.scrollLeft = scrollLeft;
            }, togglePreview() {
                this.isPreviewVisible = !this.isPreviewVisible;
                if (!this.isPreviewVisible && 'toggle' === this.previewMode) {
                    this.$nextTick(this.focus);
                }
            }, onTextareaPaste(event) {
                if (!this.canUploadMedia) {
                    return;
                }
                const clipboard = event.clipboardData;
                const file = this.findPastedImage(clipboard);
                if (null === file) {
                    return;
                }
                event.preventDefault();
                const textarea = this.$refs.textarea;
                const start = textarea.selectionStart;
                const end = textarea.selectionEnd;
                const marker = MARKDOWN_IMAGE_UPLOADING_MARKER;
                replaceTextareaSelection(textarea, start, end, marker);
                this.requestMediaUpload(file, (path) => {
                    this.insertMediaMarkdown(path, start, start + marker.length);
                }, (error) => {
                    replaceTextareaSelection(textarea, start, start + marker.length, '');
                    textarea.selectionStart = textarea.selectionEnd = start;
                    window.alert(error);
                });
            }, findPastedImage(clipboard) {
                if (!clipboard) {
                    return null;
                }
                const items = clipboard.items || [];
                for (let i = 0; i < items.length; i++) {
                    if ('file' === items[i].kind && 0 === items[i].type.indexOf('image/')) {
                        return items[i].getAsFile();
                    }
                }
                const files = clipboard.files || [];
                for (let i = 0; i < files.length; i++) {
                    if (0 === files[i].type.indexOf('image/')) {
                        return files[i];
                    }
                }
                return null;
            }, openMediaModal() {
                const textarea = this.$refs.textarea;
                if (!textarea) {
                    return;
                }
                this.media.range = {
                    start: textarea.selectionStart,
                    end: textarea.selectionEnd
                };
                this.media.error = '';
                this.media.file = null;
                this.media.previewUrl = '';
                this.media.isModalVisible = true;
            }, closeMediaModal() {
                if (this.media.isUploading) {
                    return;
                }
                this.media.isModalVisible = false;
                this.media.error = '';
                this.media.file = null;
                this.media.previewUrl = '';
            }, selectMediaFile({
                file, dataUrl
            }) {
                this.media.error = '';
                this.media.file = file;
                this.media.previewUrl = dataUrl;
            }, removeMediaFile() {
                this.media.error = '';
                this.media.file = null;
                this.media.previewUrl = '';
            }, uploadMediaFromModal() {
                if (null === this.media.file) {
                    return;
                }
                this.media.isUploading = true;
                this.requestMediaUpload(this.media.file, (path) => {
                    this.media.isModalVisible = false;
                    this.media.file = null;
                    this.media.previewUrl = '';
                    this.insertMediaMarkdown(path, this.media.range.start, this.media.range.end);
                }, (error) => {
                    this.media.error = error;
                }, () => {
                    this.media.isUploading = false;
                });
            }, setMediaUploadLock(isLocked) {
                this.isUploadingMedia = isLocked;
                if (this.$refs.textarea) {
                    this.$refs.textarea.readOnly = isLocked || this.isResolvingVariable;
                }
            }, requestMediaUpload(file, onUploaded, onFailed, onSettled) {
                this.setMediaUploadLock(true);
                const request = {
                    file: file,
                    handler: this.mediaHandler,
                    onUploaded: (path) => {
                        this.setMediaUploadLock(false);
                        this.insertedMedias.push({
                            fileName: file.name,
                            path
                        });
                        onUploaded(path);
                    },
                    onFailed: (error) => {
                        this.setMediaUploadLock(false);
                        onFailed(error);
                    },
                    onSettled: () => {
                        this.setMediaUploadLock(false);
                        if (onSettled) {
                            onSettled();
                        }
                    },
                };
                if ('upload-media' in this.$listeners) {
                    this.$emit('upload-media', request);
                    return;
                }
                this.uploadMedia(request);
            }, uploadMedia(request) {
                const settle = function() {
                    if (request.onSettled) {
                        request.onSettled();
                    }
                };
                if ('undefined' === typeof Routing || 'undefined' === typeof $) {
                    request.onFailed('Media upload is unavailable on this page.');
                    settle();
                    return;
                }
                const formData = new FormData();
                formData.append('file', request.file);
                formData.append('handler', request.handler);
                $.ajax({
                    type: 'POST',
                    url: Routing.generate('backoffice_markdown_media_upload.json'),
                    data: formData,
                    dataType: 'json',
                    processData: false,
                    contentType: false,
                    success: (data) => {
                        if (data.success) {
                            request.onUploaded(data.path);
                        } else {
                            request.onFailed(data.error || 'Could not upload the image.');
                        }
                    },
                    statusCode: {
                        400: (xhr) => {
                            request.onFailed((xhr.responseJSON && xhr.responseJSON.error) || 'Could not upload the image.');
                        },
                        403: (xhr) => {
                            request.onFailed((xhr.responseJSON && xhr.responseJSON.error) || 'Could not upload the image.');
                        }
                    },
                    error: (xhr) => {
                        if (400 === xhr.status || 403 === xhr.status) {
                            return;
                        }
                        request.onFailed('Could not upload the image, please try again.');
                    }
                }).always(settle);
            }, insertMediaMarkdown(path, start, end) {
                const textarea = this.$refs.textarea;
                if (!textarea) {
                    return;
                }
                const placeholder = MARKDOWN_IMAGE_PLACEHOLDER;
                const replacement = '![' + placeholder + '](' + path + ')';
                const scrollTop = textarea.scrollTop;
                const scrollLeft = textarea.scrollLeft;
                replaceTextareaSelection(textarea, start, end, replacement);
                textarea.selectionStart = start + 2;
                textarea.selectionEnd = start + 2 + placeholder.length;
                textarea.scrollTop = scrollTop;
                textarea.scrollLeft = scrollLeft;
            }, toggleDropdown(name) {
                this.currentOpenedDropdown = this.currentOpenedDropdown === name ? null : name;
            }, selectFromDropdown(type) {
                this.currentOpenedDropdown = null;
                this.onInsert(type);
            }, selectVariableFromDropdown(variable) {
                this.currentOpenedDropdown = null;
                const textarea = this.$refs.textarea;
                if (!textarea) {
                    return;
                }
                const start = textarea.selectionStart;
                const end = textarea.selectionEnd;
                this.replaceRangeWithVariable(start, end, variable, (textarea.value || '').substring(start, end));
            }, insertVariableFromSuggestion(variable) {
                const textarea = this.$refs.textarea;
                if (!textarea) {
                    return;
                }
                const caret = textarea.selectionStart;
                const match = (textarea.value || '').substring(0, caret).match(VARIABLE_TRIGGER_RULE);
                this.variableAutocompletion.isVisible = false;
                if (null === match) {
                    return;
                }
                this.replaceRangeWithVariable(caret - match[1].length - 1, caret, variable, '');
            }, collectVariableParameters(variable) {
                if (0 === Object.keys(this.variableContext).length) {
                    return null;
                }
                const parameters = {};
                let isResolvable = true;
                (variable.parameters || []).forEach((parameter) => {
                    const value = this.variableContext[parameter];
                    if (null === value || undefined === value || '' === value) {
                        isResolvable = false;
                        return;
                    }
                    parameters[parameter] = value;
                });
                return isResolvable ? parameters : null;
            }, replaceRangeWithVariable(start, end, variable, anchorText) {
                const parameters = this.collectVariableParameters(variable);
                if (null === parameters) {
                    this.writeVariable(start, end, buildVariableInsertion(variable, anchorText, ''));
                    return;
                }
                this.isResolvingVariable = true;
                this.$emit('resolve-variables', {
                    keys: [variable.key],
                    parameters: parameters,
                    onResolved: (values) => {
                        this.isResolvingVariable = false;
                        this.$refs.textarea.readOnly = false;
                        this.writeVariable(start, end, buildVariableInsertion(variable, anchorText, values[variable.key]));
                    },
                    onSettled: () => {
                        this.isResolvingVariable = false;
                        this.$refs.textarea ? .focus();
                    },
                });
            }, writeVariable(start, end, insertion) {
                const textarea = this.$refs.textarea;
                if (!textarea) {
                    return;
                }
                const scrollTop = textarea.scrollTop;
                const scrollLeft = textarea.scrollLeft;
                const replacement = insertion.replacement;
                replaceTextareaSelection(textarea, start, end, replacement);
                const caret = start + replacement.length;
                const spanStart = start + insertion.offset;
                textarea.selectionStart = caret;
                textarea.selectionEnd = caret;
                textarea.scrollTop = scrollTop;
                textarea.scrollLeft = scrollLeft;
                this.shiftVariableRanges(start, end - start, replacement.length);
                this.insertedVariableRanges.push({
                    start: spanStart,
                    end: spanStart + insertion.text.length,
                    key: insertion.key,
                    text: insertion.text,
                    isEmpty: insertion.isEmpty,
                });
            }, shiftVariableRanges(editStart, removedLength, insertedLength) {
                const editEnd = editStart + removedLength;
                const delta = insertedLength - removedLength;
                this.insertedVariableRanges = this.insertedVariableRanges.filter(function(range) {
                    if (range.end <= editStart) {
                        return true;
                    }
                    if (range.start >= editEnd) {
                        range.start += delta;
                        range.end += delta;
                        return true;
                    }
                    return false;
                });
            }, realignVariableRanges() {
                const textarea = this.$refs.textarea;
                if (!textarea) {
                    return;
                }
                const text = textarea.value || '';
                const claimed = [];
                this.insertedVariableRanges = this.insertedVariableRanges.map(function(range) {
                    const expected = range.text;
                    if (!expected) {
                        return null;
                    }
                    if (text.substring(range.start, range.end) === expected) {
                        return range;
                    }
                    let candidate = text.indexOf(expected);
                    let best = null;
                    while (-1 !== candidate) {
                        const isFree = claimed.every(function(taken) {
                            return candidate >= taken.end || candidate + expected.length <= taken.start;
                        });
                        if (isFree && (null === best || Math.abs(candidate - range.start) < Math.abs(best - range.start))) {
                            best = candidate;
                        }
                        candidate = text.indexOf(expected, candidate + 1);
                    }
                    if (null === best) {
                        return null;
                    }
                    return {
                        start: best,
                        end: best + expected.length,
                        key: range.key,
                        text: expected,
                        isEmpty: range.isEmpty,
                    };
                }).filter(function(range) {
                    if (null === range) {
                        return false;
                    }
                    claimed.push(range);
                    return true;
                });
            }, onTextareaInput(event) {
                this.$emit('input', event.target.value);
                if (this.canShowVariables) {
                    this.refreshVariableSuggestions();
                }
            }, onTextareaScroll() {
                this.variableAutocompletion.isVisible = false;
                this.syncHighlightScroll();
            }, deleteVariableRangeAt(event) {
                const textarea = this.$refs.textarea;
                if (!textarea || textarea.selectionStart !== textarea.selectionEnd) {
                    return false;
                }
                const caret = textarea.selectionStart;
                const isBackspace = 'Backspace' === event.key;
                const range = this.insertedVariableRanges.find(function(candidate) {
                    return isBackspace ? candidate.end === caret : candidate.start === caret;
                });
                if (undefined === range) {
                    return false;
                }
                event.preventDefault();
                const length = range.end - range.start;
                this.insertedVariableRanges = this.insertedVariableRanges.filter(function(candidate) {
                    return candidate !== range;
                });
                this.shiftVariableRanges(range.start, length, 0);
                replaceTextareaSelection(textarea, range.start, range.end, '');
                textarea.selectionStart = range.start;
                textarea.selectionEnd = range.start;
                return true;
            }, syncHighlightScroll() {
                const textarea = this.$refs.textarea;
                const highlight = this.$refs.variableHighlight;
                if (!textarea || !highlight) {
                    return;
                }
                highlight.scrollTop = textarea.scrollTop;
                highlight.scrollLeft = textarea.scrollLeft;
            }, syncHighlightMetrics() {
                const textarea = this.$refs.textarea;
                const highlight = this.$refs.variableHighlight;
                if (!textarea || !highlight) {
                    return;
                }
                const computed = window.getComputedStyle(textarea);
                CARET_MIRROR_STYLES.forEach(function(property) {
                    highlight.style[property] = computed[property];
                });
                highlight.style.borderStyle = 'solid';
                highlight.style.borderColor = 'transparent';
                highlight.style.height = computed.height;
            }, refreshVariableSuggestions() {
                const textarea = this.$refs.textarea;
                if (!textarea) {
                    return;
                }
                const match = (textarea.value || '').substring(0, textarea.selectionStart).match(VARIABLE_TRIGGER_RULE);
                if (null === match) {
                    this.variableAutocompletion.isVisible = false;
                    return;
                }
                this.variableAutocompletion.query = match[1];
                this.variableAutocompletion.index = 0;
                this.variableAutocompletion.isVisible = true;
                this.moveVariableSuggestionsTo(textarea.selectionStart - match[1].length - 1);
            }, moveVariableSuggestionsTo(index) {
                const textarea = this.$refs.textarea;
                const caret = getTextareaCaretPosition(textarea, index);
                const origin = this.getTextareaOffsetInMenuParent();
                const originTop = origin.top;
                const originLeft = origin.left;
                this.variableAutocompletion.position = {
                    top: originTop + caret.top + caret.lineHeight,
                    left: originLeft + caret.left,
                    isAbove: false,
                };
                this.$nextTick(() => {
                    const menu = this.$refs.variableAutocompletion;
                    if (!menu || !this.variableAutocompletion.isVisible) {
                        return;
                    }
                    const isAbove = caret.top + caret.lineHeight + menu.offsetHeight > textarea.clientHeight;
                    this.variableAutocompletion.position = {
                        top: originTop + (isAbove ? caret.top - menu.offsetHeight : caret.top + caret.lineHeight),
                        left: originLeft + Math.max(0, Math.min(caret.left, textarea.clientWidth - menu.offsetWidth)),
                        isAbove: isAbove,
                    };
                });
            }, getTextareaOffsetInMenuParent() {
                const textarea = this.$refs.textarea;
                const parent = this.$refs.variableAutocompletion ? .offsetParent ? ? textarea.closest('.canned-md-editor');
                if (!parent) {
                    return {
                        top: textarea.offsetTop,
                        left: textarea.offsetLeft
                    };
                }
                const textareaRect = textarea.getBoundingClientRect();
                const parentRect = parent.getBoundingClientRect();
                return {
                    top: textareaRect.top - parentRect.top,
                    left: textareaRect.left - parentRect.left,
                };
            }, onTextareaKeydown(event) {
                if (this.isResolvingVariable) {
                    event.preventDefault();
                    return;
                }
                if ('Enter' === event.key && (event.ctrlKey || event.metaKey)) {
                    event.stopPropagation();
                    this.$emit('submit');
                    return;
                }
                if (this.canShowVariables && ('Backspace' === event.key || 'Delete' === event.key) && this.deleteVariableRangeAt(event)) {
                    return;
                }
                const count = this.filteredVariables.length;
                if (!this.variableAutocompletion.isVisible || 0 === count) {
                    return;
                }
                if ('ArrowDown' === event.key) {
                    event.preventDefault();
                    this.variableAutocompletion.index = (this.variableAutocompletion.index + 1) % count;
                } else if ('ArrowUp' === event.key) {
                    event.preventDefault();
                    this.variableAutocompletion.index = (this.variableAutocompletion.index - 1 + count) % count;
                } else if ('Enter' === event.key || 'Tab' === event.key) {
                    event.preventDefault();
                    this.insertVariableFromSuggestion(this.filteredVariables[this.variableAutocompletion.index]);
                } else if ('Escape' === event.key) {
                    event.preventDefault();
                    this.variableAutocompletion.isVisible = false;
                }
            }, closeDropdowns() {
                this.currentOpenedDropdown = null;
            }, buildMarkdownEdit(type) {
                const textarea = this.$refs.textarea;
                if (!textarea) {
                    return null;
                }
                const start = textarea.selectionStart;
                const end = textarea.selectionEnd;
                const text = textarea.value || '';
                const selected = text.substring(start, end);
                const lines = selected.split('\n');
                const needsNewline = start > 0 && text[start - 1] !== '\n';
                let edit;
                if (MARKDOWN_WRAPPERS[type]) {
                    edit = toggleMarkdownWrapper(selected, MARKDOWN_WRAPPERS[type]);
                } else if (MARKDOWN_LINE_PREFIXES[type]) {
                    edit = toggleMarkdownLinePrefix(selected, lines, needsNewline, MARKDOWN_LINE_PREFIXES[type]);
                } else if (MARKDOWN_HEADINGS[type]) {
                    edit = toggleMarkdownHeading(selected, lines, needsNewline, MARKDOWN_HEADINGS[type]);
                } else if (type === 'code-block') {
                    edit = toggleMarkdownCodeBlock(selected, needsNewline);
                } else if (MARKDOWN_ALERTS[type]) {
                    edit = toggleMarkdownAlert(selected, lines, needsNewline, MARKDOWN_ALERTS[type]);
                } else if (type === 'link') {
                    edit = buildMarkdownLink(selected);
                } else {
                    return null;
                }
                if (edit === null) {
                    return null;
                }
                let selectFrom = edit.selectFrom;
                let selectTo = edit.selectTo;
                if (!selectFrom && !selectTo) {
                    selectFrom = 0;
                    selectTo = edit.replacement.length;
                }
                return {
                    start: start,
                    end: end,
                    replacement: edit.replacement,
                    selectionStart: start + selectFrom,
                    selectionEnd: start + selectTo,
                };
            },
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
                attachmentMaxSize: window.attachmentMaxSize,
                attachmentTooBigMessage: window.attachmentTooBigMessage,
                attachmentTooBigTitle: window.attachmentTooBigTitle,
                avatar: window.user.avatar_url,
                canShowRating: window.canShowRating,
                customerSupportOpenTicketCount: window.customerSupportOpenTicketCount,
                isOrderPendingVerification: window.isOrderPendingVerification,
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
            }, canCloseThread() {
                return !this.isOrderPendingVerification && !this.isDefinitelyArchived() && this.hasEmployeeMessages() && this.supportThread.type !== 2;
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
                let file = this.$refs['fileField'].files[0];
                if (this.isAttachmentTooBig(file)) {
                    return false;
                }
                this.isSubmitting = true;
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
            isAttachmentTooBig(file) {
                if ('undefined' === typeof file || file.size <= this.attachmentMaxSize) {
                    return false;
                }
                window.igPopin.showWarning({
                    title: this.attachmentTooBigTitle,
                    message: this.attachmentTooBigMessage
                });
                return true;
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
                if (this.isAttachmentTooBig(file)) {
                    return false;
                }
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
                        return;
                    }
                    if (response.error) {
                        window.igPopin.showWarning({
                            title: response.error.title,
                            message: response.error.description
                        });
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
