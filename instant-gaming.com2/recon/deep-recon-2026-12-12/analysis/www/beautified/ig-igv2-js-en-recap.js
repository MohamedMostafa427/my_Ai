defer(() => {
    if (!document.getElementById('recap-app')) {
        return;
    }
    const createRecapShareImage = async({
        title, nickname, archetype = '', tagline = '', highlights = [], details = [], logoUrl, locale
    }) => {
        const width = 1080;
        const height = 1920;
        const margin = 70;
        const contentWidth = width - 2 * margin;
        const colors = {
            background: ['#ff8a15', '#ff3131'],
            title: '#101010',
            highlight: '#ffffff',
            accent: '#ff5400',
            shape: 'rgba(255, 255, 255, 0.14)',
            card: '#ffffff',
            text: '#101010',
            label: 'rgba(16, 16, 16, 0.6)',
            divider: 'rgba(16, 16, 16, 0.12)',
            footer: '#000000'
        };
        const black = (size) => size + 'px barlow-bold, arial, sans-serif';
        const bold = (size) => 'bold ' + size + 'px barlow, arial, sans-serif';
        const upper = (text) => String(text).toLocaleUpperCase(locale);
        const loadImage = (url) => new Promise((resolve, reject) => {
            const image = new Image();
            image.onload = () => resolve(image);
            image.onerror = () => reject(new Error('Image not loaded: ' + url.slice(0, 80)));
            image.src = url;
        });
        const [logo] = await Promise.all([loadImage(logoUrl), document.fonts.load(black(10)), document.fonts.load(bold(10)), document.fonts.ready]);
        const canvas = document.createElement('canvas');
        const context = canvas.getContext('2d');
        canvas.width = width;
        canvas.height = height;
        context.textBaseline = 'alphabetic';
        const setFont = (font, size, spacing) => {
            context.font = font(size);
            context.letterSpacing = `${size*spacing}px`;
        };
        const wrap = (text, maxWidth) => {
            const lines = [];
            text.replace(/ ([%€$£!?:;»])/g, ' $1').split(/[ \t\n]+/).filter(Boolean).forEach((word) => {
                const candidate = lines.length ? lines[lines.length - 1] + ' ' + word : word;
                if (lines.length && context.measureText(candidate).width <= maxWidth) {
                    lines[lines.length - 1] = candidate;
                } else {
                    lines.push(word);
                }
            });
            return lines;
        };
        const truncate = (text, maxWidth) => {
            let cut = text;
            while (cut.length > 1 && context.measureText(`${cut}…`).width > maxWidth) {
                cut = cut.slice(0, -1).trimEnd();
            }
            return `${cut}…`;
        };
        const fit = (text, {
            font, max, min, maxWidth, maxLines = 1, spacing = 0
        }) => {
            for (let size = max; size >= min; size -= 2) {
                setFont(font, size, spacing);
                const lines = wrap(text, maxWidth);
                if (lines.length <= maxLines && lines.every((line) => context.measureText(line).width <= maxWidth)) {
                    return {
                        font, size, spacing, lines, isTruncated: false
                    };
                }
            }
            setFont(font, min, spacing);
            const lines = wrap(text, maxWidth);
            const kept = lines.slice(0, maxLines - 1);
            const last = lines.slice(maxLines - 1).join(' ');
            const isTruncated = context.measureText(last).width > maxWidth;
            kept.push(isTruncated ? truncate(last, maxWidth) : last);
            return {
                font, size: min, spacing, lines: kept, isTruncated
            };
        };
        const getHeight = (fitted, lineHeight = 1) => fitted.lines.length * fitted.size * lineHeight;
        const drawText = (fitted, x, top, {
            color, align = 'left', lineHeight = 1
        }) => {
            setFont(fitted.font, fitted.size, fitted.spacing);
            context.fillStyle = color;
            context.textAlign = align;
            fitted.lines.forEach((line, index) => {
                context.fillText(line, x, top + fitted.size * (0.5 * lineHeight + 0.33) + index * fitted.size * lineHeight);
            });
        };
        const fillRoundedRect = (x, y, rectWidth, rectHeight, [topRadius, bottomRadius], color) => {
            context.beginPath();
            context.moveTo(x + topRadius, y);
            context.arcTo(x + rectWidth, y, x + rectWidth, y + rectHeight, topRadius);
            context.arcTo(x + rectWidth, y + rectHeight, x, y + rectHeight, bottomRadius);
            context.arcTo(x, y + rectHeight, x, y, bottomRadius);
            context.arcTo(x, y, x + rectWidth, y, topRadius);
            context.closePath();
            context.fillStyle = color;
            context.fill();
        };
        const fillCircle = (x, y, radius, color) => {
            context.beginPath();
            context.arc(x, y, radius, 0, 2 * Math.PI);
            context.fillStyle = color;
            context.fill();
        };
        const angle = 10 * Math.PI / 180;
        const length = Math.abs(width * Math.sin(angle)) + Math.abs(height * Math.cos(angle));
        const directionX = Math.sin(angle) * length / 2;
        const directionY = -Math.cos(angle) * length / 2;
        const gradient = context.createLinearGradient(width / 2 - directionX, height / 2 - directionY, width / 2 + directionX, height / 2 + directionY);
        colors.background.forEach((color, index) => gradient.addColorStop(index / (colors.background.length - 1), color));
        context.fillStyle = gradient;
        context.fillRect(0, 0, width, height);
        fillCircle(980, 60, 430, colors.shape);
        fillCircle(-40, 1480, 360, colors.shape);
        const fittedTitle = fit(title, {
            font: black,
            max: 92,
            min: 40,
            maxWidth: contentWidth
        });
        const fittedNickname = fit(upper(nickname), {
            font: black,
            max: 176,
            min: 46,
            maxWidth: contentWidth
        });
        const headerTop = 150;
        const nicknameTop = headerTop + getHeight(fittedTitle) + 14;
        const headerBottom = nicknameTop + getHeight(fittedNickname);
        drawText(fittedTitle, margin, headerTop, {
            color: colors.title
        });
        drawText(fittedNickname, margin, nicknameTop, {
            color: colors.highlight
        });
        const radius = 56;
        const footerHeight = 150;
        const logoWidth = 300;
        const logoHeight = logoWidth * logo.naturalHeight / logo.naturalWidth;
        const padding = 64;
        const innerLeft = margin + padding;
        const innerWidth = contentWidth - 2 * padding;
        const columnGap = 40;
        const halfWidth = (innerWidth - columnGap) / 2;
        const labelGap = 10;
        const blocks = [];
        const fitLabel = (text, maxWidth) => fit(upper(text), {
            font: bold,
            max: 28,
            min: 18,
            maxWidth,
            spacing: 0.08
        });
        const addRow = (cells, columnWidth, lineHeight, gap) => {
            const rowHeight = Math.max(...cells.map((cell) => getHeight(cell.label) + labelGap + getHeight(cell.value, lineHeight)));
            blocks.push({
                gap, height: rowHeight, draw: (top) => cells.forEach((cell, index) => {
                    const x = innerLeft + index * (columnWidth + columnGap);
                    drawText(cell.label, x, top, {
                        color: colors.label
                    });
                    drawText(cell.value, x, top + getHeight(cell.label) + labelGap, {
                        color: colors.text,
                        lineHeight
                    });
                })
            });
        };
        if (archetype) {
            const fittedArchetype = fit(upper(archetype), {
                font: black,
                max: 78,
                min: 40,
                maxWidth: innerWidth
            });
            blocks.push({
                gap: tagline ? 16 : 44,
                height: getHeight(fittedArchetype),
                draw: (top) => drawText(fittedArchetype, innerLeft, top, {
                    color: colors.accent
                })
            });
        }
        if (tagline) {
            const fittedTagline = fit(tagline, {
                font: bold,
                max: 44,
                min: 30,
                maxWidth: innerWidth,
                maxLines: 2
            });
            blocks.push({
                gap: 44,
                height: getHeight(fittedTagline, 1.15),
                draw: (top) => drawText(fittedTagline, innerLeft, top, {
                    color: colors.text,
                    lineHeight: 1.15
                })
            });
        }
        if (highlights.length) {
            const fitHighlights = (columnWidth, max) => {
                const sizes = highlights.map(({
                    value
                }) => fit(String(value), {
                    font: black,
                    max,
                    min: 44,
                    maxWidth: columnWidth
                }).size);
                const size = Math.min(...sizes);
                return highlights.map(({
                    label, value
                }) => ({
                    label: fitLabel(label, columnWidth),
                    value: fit(String(value), {
                        font: black,
                        max: size,
                        min: size,
                        maxWidth: columnWidth
                    })
                }));
            };
            const sideBySide = highlights.length === 2 ? fitHighlights(halfWidth, 150) : null;
            if (sideBySide && sideBySide[0].value.size >= 96) {
                addRow(sideBySide, halfWidth, 1, 44);
            } else {
                fitHighlights(innerWidth, 124).forEach((cell, index) => {
                    addRow([cell], innerWidth, 1, index === highlights.length - 1 ? 44 : 28);
                });
            }
        }
        if (blocks.length && details.length) {
            blocks.push({
                gap: 44,
                height: 2,
                draw: (top) => {
                    context.fillStyle = colors.divider;
                    context.fillRect(innerLeft, top, innerWidth, 2);
                }
            });
        }
        for (let index = 0; index < details.length; index += 2) {
            const cells = details.slice(index, index + 2).map(({
                label, value
            }) => {
                const singleLine = fit(String(value), {
                    font: black,
                    max: 58,
                    min: 46,
                    maxWidth: halfWidth
                });
                return {
                    label: fitLabel(label, halfWidth),
                    value: singleLine.isTruncated ? fit(String(value), {
                        font: black,
                        max: 58,
                        min: 34,
                        maxWidth: halfWidth,
                        maxLines: 3
                    }) : singleLine
                };
            });
            addRow(cells, halfWidth, 1.12, 40);
        }
        const contentHeight = blocks.reduce((total, block, index) => total + block.height + (index < blocks.length - 1 ? block.gap : 0), 0);
        const cardHeight = blocks.length ? contentHeight + 2 * padding : 0;
        const blockHeight = cardHeight + footerHeight;
        const availableTop = headerBottom + 44;
        const availableHeight = height - 90 - availableTop;
        const scale = Math.min(1, availableHeight / blockHeight);
        let top = padding;
        context.save();
        context.translate(width / 2, availableTop + (availableHeight - blockHeight * scale) / 2);
        context.scale(scale, scale);
        context.translate(-width / 2, 0);
        if (blocks.length) {
            fillRoundedRect(margin, 0, contentWidth, cardHeight, [radius, 0], colors.card);
            blocks.forEach((block) => {
                block.draw(top);
                top += block.height + block.gap;
            });
        }
        fillRoundedRect(margin, cardHeight, contentWidth, footerHeight, [cardHeight ? 0 : radius, radius], colors.footer);
        context.drawImage(logo, (width - logoWidth) / 2, cardHeight + (footerHeight - logoHeight) / 2, logoWidth, logoHeight);
        context.restore();
        return new Promise((resolve, reject) => {
            canvas.toBlob((blob) => {
                if (blob) {
                    resolve(blob);
                } else {
                    reject(new Error('Canvas not exported'));
                }
            }, 'image/png');
        });
    };
    const hasFileShare = (fileName) => Boolean(navigator.canShare) && navigator.canShare({
        files: [new File([], fileName, {
            type: 'image/png'
        })]
    });
    const hasImageClipboard = () => Boolean(navigator.clipboard && navigator.clipboard.write && window.ClipboardItem);
    const shareImageFile = async(pendingImage, fileName, text) => {
        const blob = await pendingImage;
        try {
            await navigator.share({
                files: [new File([blob], fileName, {
                    type: 'image/png'
                })],
                text
            });
        } catch (error) {
            if (error.name === 'AbortError') {
                return 'aborted';
            }
            throw error;
        }
        return 'shared';
    };
    const copyImage = async(pendingImage) => {
        await navigator.clipboard.write([new ClipboardItem({
            'image/png': pendingImage
        })]);
        return 'copied';
    };
    const downloadImage = async(pendingImage, fileName) => {
        const url = URL.createObjectURL(await pendingImage);
        const link = document.createElement('a');
        link.href = url;
        link.download = fileName;
        link.click();
        setTimeout(() => URL.revokeObjectURL(url), 1000);
        return 'downloaded';
    };
    const shareImage = async(pendingImage, fileName, text) => {
        const attempts = [];
        if (hasFileShare(fileName)) {
            attempts.push(shareImageFile);
        }
        if (hasImageClipboard()) {
            attempts.push(copyImage);
        }
        for (const attempt of attempts) {
            try {
                return await attempt(pendingImage, fileName, text);
            } catch {
                continue;
            }
        }
        return downloadImage(pendingImage, fileName);
    };
    const readAsDataUrl = (blob) => new Promise((resolve, reject) => {
        const reader = new FileReader();
        reader.onload = () => resolve(reader.result);
        reader.onerror = () => reject(reader.error);
        reader.readAsDataURL(blob);
    });
    new Vue({
        el: '#recap-app',
        name: 'Recap',
        delimiters: ['%%', '%%'],
        mixins: [Mixins.usid],
        data() {
            return {
                chapters: window.recapConfig.chapters,
                monthsCount: window.recapConfig.monthsCount,
                share: window.recapConfig.share,
                messages: window.recapConfig.messages,
                shareUrl: window.recapConfig.share.url,
                current: 0,
                playId: 0,
                hasStarted: false,
                isPaused: false,
                isOpeningVisible: true,
                isOpeningPlaying: false,
                isOpeningLeaving: false,
                headerBottom: null,
                previewImage: '',
                previewStatus: ''
            };
        },
        computed: {
            lastIndex() {
                return this.chapters.length - 1;
            }, theme() {
                return this.chapters[this.current].theme;
            }, counter() {
                return String(this.current + 1).padStart(2, '0') + ' / ' + this.chapters.length;
            }, chaptersStyle() {
                return {
                    '--rows': Math.ceil(this.chapters.length / 2)
                };
            }, heroStyle() {
                return null === this.headerBottom ? {} : {
                    '--header-bottom': `${this.headerBottom}px`
                };
            }, playerClass() {
                return {
                    paused: this.isPaused
                };
            }, openingClass() {
                return {
                    'is-playing': this.isOpeningPlaying,
                    'is-leaving': this.isOpeningLeaving
                };
            }, openingSteps() {
                return Array.from({
                    length: this.monthsCount + 1
                }, (_, month) => Math.round(100 * month / this.monthsCount));
            }, stripStyle() {
                return {
                    '--shift': `${-100*this.monthsCount/(this.monthsCount+1)}%`
                };
            }
        },
        methods: {
            isActive(index) {
                return this.hasStarted && index === this.current;
            }, isDone(index) {
                return this.hasStarted && index < this.current;
            }, stepClass(index) {
                return {
                    done: this.isDone(index),
                    active: this.isActive(index)
                };
            }, slideClass(index) {
                return {
                    active: this.isActive(index)
                };
            }, segmentKey(index) {
                return this.isActive(index) ? `active-${this.playId}` : index;
            }, show(index) {
                if (!this.hasStarted) {
                    this.hasStarted = true;
                    this.finishOpening();
                }
                this.current = Math.max(0, Math.min(this.lastIndex, index));
                this.playId++;
                if (this.current === this.lastIndex) {
                    this.prepareImage();
                }
                this.$nextTick(() => this.shrinkToFit(this.$refs[`slide${this.current}`]));
            }, showNext() {
                this.show(this.current + 1);
            }, showPrevious() {
                this.show(this.current - 1);
            }, replay() {
                this.show(0);
            }, togglePause() {
                this.isPaused = !this.isPaused;
            }, onSegmentEnd() {
                if (this.current < this.lastIndex) {
                    this.showNext();
                }
            }, onPlayerClick(event) {
                if (event.target.closest('a, button')) {
                    return;
                }
                const bounds = this.$refs.player.getBoundingClientRect();
                this.show(this.current + (event.clientX - bounds.left < bounds.width * 0.3 ? -1 : 1));
            }, onKeydown(event) {
                if (event.target.closest('input, textarea, select, [contenteditable]')) {
                    return;
                }
                if (!this.hasStarted && ['ArrowRight', 'ArrowLeft', ' '].includes(event.key)) {
                    event.preventDefault();
                    this.show(0);
                } else if (event.key === 'ArrowRight') {
                    this.showNext();
                } else if (event.key === 'ArrowLeft') {
                    this.showPrevious();
                } else if (event.key === ' ' && event.target === this.$refs.player) {
                    event.preventDefault();
                    this.togglePause();
                }
            }, shrinkToFit(slide) {
                slide.querySelectorAll('.title, .big').forEach((element) => {
                    element.style.fontSize = '';
                    let size = parseFloat(getComputedStyle(element).fontSize);
                    while (element.scrollWidth > element.clientWidth && size > 12) {
                        size *= 0.94;
                        element.style.fontSize = `${size}px`;
                    }
                });
            }, fitToViewport() {
                const header = document.querySelector('.header-container');
                this.headerBottom = header ? header.getBoundingClientRect().bottom : 0;
                if (this.hasStarted) {
                    this.shrinkToFit(this.$refs[`slide${this.current}`]);
                }
            }, playOpening() {
                const isReduced = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
                this.isOpeningPlaying = true;
                this.openingTimer = setTimeout(this.finishOpening, isReduced ? 1400 : 3200);
            }, finishOpening() {
                if (!this.isOpeningVisible || this.isOpeningLeaving) {
                    return;
                }
                clearTimeout(this.openingTimer);
                this.isOpeningLeaving = true;
                setTimeout(() => {
                    this.isOpeningVisible = false;
                    this.isOpeningPlaying = false;
                    this.isOpeningLeaving = false;
                }, 300);
                if (!this.hasStarted) {
                    this.show(0);
                }
            }, async getShareUrl() {
                if (this.shareUrl) {
                    return this.shareUrl;
                }
                const response = await fetch(this.share.endpoint, {
                    method: 'POST',
                    headers: {
                        'X-Requested-With': 'XMLHttpRequest'
                    },
                    body: new URLSearchParams({
                        usid: this.getUsid() ? ? ''
                    })
                });
                const result = await response.json();
                if (!response.ok || !result.success) {
                    throw new Error('Recap link not created');
                }
                this.shareUrl = result.url;
                return this.shareUrl;
            }, confirmPublicLink(action) {
                if (this.shareUrl || !this.messages.shareConfirm) {
                    action();
                    return;
                }
                window.igConfirmPopin.show({
                    iconName: 'warning',
                    message: this.messages.shareConfirm,
                    cancelMessage: this.messages.shareConfirmCancel,
                    onConfirm: action
                });
            }, async copyLink() {
                const pendingLink = this.getShareUrl().then((url) => url + '?' + this.share.copiedLinkTracking);
                if (window.ClipboardItem && navigator.clipboard ? .write) {
                    const pendingBlob = pendingLink.then((link) => new Blob([link], {
                        type: 'text/plain'
                    }));
                    await navigator.clipboard.write([new ClipboardItem({
                        'text/plain': pendingBlob
                    })]);
                } else {
                    await navigator.clipboard.writeText(await pendingLink);
                }
            }, async shareLink(url) {
                if (navigator.share) {
                    try {
                        await navigator.share({
                            text: this.share.text,
                            url
                        });
                    } catch (error) {
                        if (error.name !== 'AbortError') {
                            throw error;
                        }
                    }
                    return;
                }
                await navigator.clipboard.writeText(this.share.text + ' ' + url);
                window.igPopin.showSuccess({
                    message: this.messages.copied
                });
            }, prepareImage() {
                if (!this.pendingImage) {
                    const summary = this.$refs.summary;
                    const entries = [...summary.querySelectorAll('dl > div')].map((entry) => ({
                        label: entry.querySelector('dt').textContent.trim(),
                        value: entry.querySelector('dd').textContent.trim(),
                        isHighlight: entry.hasAttribute('data-highlight')
                    }));
                    this.pendingImage = createRecapShareImage({
                        title: this.share.title,
                        nickname: summary.querySelector('.nickname').textContent.trim(),
                        archetype: summary.querySelector('h3 em') ? .textContent.trim() ? ? '',
                        tagline: this.share.tagline,
                        highlights: entries.filter((entry) => entry.isHighlight),
                        details: entries.filter((entry) => !entry.isHighlight),
                        logoUrl: this.share.logo,
                        locale: document.documentElement.lang || undefined
                    });
                    this.pendingImage.catch(() => {});
                }
                return this.pendingImage;
            }, async showPreview() {
                this.previewImage = await readAsDataUrl(await this.prepareImage());
                this.previewStatus = '';
                this.$refs.preview.showModal();
            }, closePreview() {
                this.$refs.preview.close();
            }, copyPreviewLink() {
                this.copyLink().then(() => {
                    this.previewStatus = this.messages.linkCopied;
                }).catch(() => {
                    this.previewStatus = this.messages.shareFailed;
                });
            }, async shareSummary() {
                let url = '';
                try {
                    url = await this.getShareUrl() + '?' + this.share.sharedLinkTracking;
                    if (this.$refs.preview) {
                        await this.showPreview();
                        return;
                    }
                    const outcome = await shareImage(this.prepareImage(), this.share.file, this.share.text + ' ' + url);
                    const message = {
                        copied: this.messages.imageCopied,
                        downloaded: this.messages.imageDownloaded
                    }[outcome];
                    if (message) {
                        window.igPopin.showSuccess({
                            message
                        });
                    }
                } catch {
                    if (url) {
                        await this.shareLink(url);
                    } else {
                        window.igPopin.showWarning({
                            message: this.messages.shareFailed
                        });
                    }
                }
            }, shareRecap() {
                this.confirmPublicLink(this.shareSummary);
            }, copyRecapLink() {
                this.confirmPublicLink(() => this.copyLink().then(() => window.igPopin.showSuccess({
                    message: this.messages.linkCopied
                })).catch(() => window.igPopin.showWarning({
                    message: this.messages.shareFailed
                })));
            }
        },
        created() {
            this.pendingImage = null;
            this.openingTimer = null;
        },
        mounted() {
            document.addEventListener('keydown', this.onKeydown);
            window.addEventListener('resize', this.fitToViewport);
            this.fitToViewport();
            this.playOpening();
        },
        beforeDestroy() {
            document.removeEventListener('keydown', this.onKeydown);
            window.removeEventListener('resize', this.fitToViewport);
            clearTimeout(this.openingTimer);
        }
    });
});
