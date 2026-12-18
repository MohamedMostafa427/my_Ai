(function() {
    'use strict';
    const bannerData = {
        "fr": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "Tous vos jeux vid\u00e9os, moins cher",
            "cta_content": "D\u00e9couvrir",
            "destination_url": "https:\/\/www.instant-gaming.com\/fr\/?utm_source=dynamic_banner&utm_campaign=0TOUS+"
        },
        "en": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "All your Video Games, cheaper",
            "cta_content": "Discover",
            "destination_url": "https:\/\/www.instant-gaming.com\/en\/?utm_source=dynamic_banner&utm_campaign=0ALL+Y"
        },
        "es": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "Todos tus videojuegos m\u00e1s baratos",
            "cta_content": "Desc\u00fabrelos",
            "destination_url": "https:\/\/www.instant-gaming.com\/es\/?utm_source=dynamic_banner&utm_campaign=0TODOS"
        },
        "it": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "Tutti i tuoi videogiochi, scontati",
            "cta_content": "Scoprili",
            "destination_url": "https:\/\/www.instant-gaming.com\/it\/?utm_source=dynamic_banner&utm_campaign=0TUTTI"
        },
        "de": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "All deine Games, g\u00fcnstiger",
            "cta_content": "Jetzt entdecken",
            "destination_url": "https:\/\/www.instant-gaming.com\/de\/?utm_source=dynamic_banner&utm_campaign=0ALL+D"
        },
        "pt": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "Todos os teus videojogos, mais baratos.",
            "cta_content": "Descobrir",
            "destination_url": "https:\/\/www.instant-gaming.com\/pt\/?utm_source=dynamic_banner&utm_campaign=0TODOS"
        },
        "br": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "Todos os seus jogos, mais baratos.",
            "cta_content": "Descobrir",
            "destination_url": "https:\/\/www.instant-gaming.com\/br\/?utm_source=dynamic_banner&utm_campaign=0TODOS"
        },
        "da": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "All your Video Games, cheaper",
            "cta_content": "Discover",
            "destination_url": "https:\/\/www.instant-gaming.com\/da\/?utm_source=dynamic_banner&utm_campaign=0ALL+Y"
        },
        "nl": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "All your Video Games, cheaper",
            "cta_content": "Discover",
            "destination_url": "https:\/\/www.instant-gaming.com\/nl\/?utm_source=dynamic_banner&utm_campaign=0ALL+Y"
        },
        "pl": {
            "image": "themes\/igv2\/images\/banner\/default.jpg?v=1",
            "content": "Wszystkie Twoje gry wideo, taniej",
            "cta_content": "Sprawd\u017a oferty!",
            "destination_url": "https:\/\/www.instant-gaming.com\/pl\/?utm_source=dynamic_banner&utm_campaign=0WSZYS"
        }
    };
    const config = {
        domain: 'https://www.instant-gaming.com',
        lang: 'en',
        cssUrl: 'https://www.instant-gaming.com/api/banner/partner/style.css',
        debug: false
    };
    class IGBannerManager {
        constructor(config, bannerData) {
            this.config = config;
            this.bannerData = bannerData;
            this.loadedBanners = new Map();
            this.isInitialized = false;
            this.globalIgr = null;
        }
        init() {
            if (this.isInitialized) {
                return;
            }
            this.loadStyles().then(() => {
                if (typeof window.igBannerConfig !== 'undefined') {
                    if (window.igBannerConfig.igr) {
                        this.globalIgr = window.igBannerConfig.igr;
                    }
                    if (window.igBannerConfig.lang) {
                        this.config.lang = window.igBannerConfig.lang;
                    }
                    this.processPartnerConfig(window.igBannerConfig);
                }
                this.isInitialized = true;
                if (this.config.debug) {
                    console.log('[IGBanner] isInitialized', {
                        config: this.config,
                        bannerData: this.bannerData,
                        globalIgr: this.globalIgr
                    });
                }
            });
        }
        loadStyles() {
            if (document.querySelector(`link[href="${this.config.cssUrl}"]`)) {
                return Promise.resolve();
            }
            return new Promise((resolve) => {
                const link = document.createElement('link');
                link.rel = 'stylesheet';
                link.href = this.config.cssUrl;
                link.onload = () => {
                    if (this.config.debug) {
                        console.log('[IGBanner] CSS loaded successfully');
                    }
                    resolve();
                };
                link.onerror = () => {
                    if (this.config.debug) {
                        console.warn('[IGBanner] CSS failed to load, continuing without styles');
                    }
                    resolve();
                };
                document.head.appendChild(link);
            });
        }
        processPartnerConfig(partnerConfig) {
            if (this.config.debug) {
                console.log('[IGBanner] Processing partner config:', partnerConfig);
            }
            if (!partnerConfig || !partnerConfig.banners) {
                return;
            }
            const banners = partnerConfig.banners;
            if (Array.isArray(banners)) {
                banners.forEach((selector) => {
                    if (typeof selector === 'string' && selector.trim().length > 0) {
                        this.createBanner(selector, {});
                    } else if (this.config.debug) {
                        console.warn('[IGBanner] Invalid banner selector in array format:', selector);
                    }
                });
                return;
            }
            if (typeof banners === 'object') {
                Object.entries(banners).forEach(([selector, cfg]) => {
                    const config = (cfg && typeof cfg === 'object') ? cfg : {};
                    this.createBanner(selector, config);
                });
                return;
            }
            if (this.config.debug) {
                console.warn('[IGBanner] Unsupported banners configuration. Expected array or object map.', banners);
            }
        }
        createBanner(selector, config) {
            let targetElement = document.getElementById(selector);
            if (!targetElement) {
                targetElement = document.querySelector('.' + selector);
            }
            if (!targetElement) {
                if (this.config.debug) {
                    console.warn(`[IGBanner]Element not found with id or class:${selector}`);
                }
                return null;
            }
            if (!targetElement.id) {
                targetElement.id = this.generateId();
            }
            const elementId = targetElement.id;
            if (this.config.debug) {
                console.log(`[IGBanner]Creating banner for ${selector}`, config);
            }
            targetElement.innerHTML = '';
            targetElement.className = '';
            const bannerContent = this.getBannerContent(config);
            if (!bannerContent) {
                return null;
            }
            const banner = this.renderBanner(bannerContent, config);
            targetElement.appendChild(banner);
            this.applyResponsiveClass(targetElement, banner);
            const resizeObserver = new ResizeObserver((entries) => {
                window.requestAnimationFrame(() => {
                    if (!entries || !entries.length) {
                        return;
                    }
                    for (const entry of entries) {
                        if (entry.target === targetElement) {
                            this.applyResponsiveClass(targetElement, banner);
                            break;
                        }
                    }
                });
            });
            try {
                resizeObserver.observe(targetElement);
            } catch (e) {
                if (this.config.debug) {
                    console.warn('[IGBanner] ResizeObserver error:', e);
                }
            }
            this.loadedBanners.set(elementId, {
                element: targetElement,
                config: config,
                content: bannerContent,
                resizeObserver: resizeObserver
            });
            return banner;
        }
        applyResponsiveClass(container, banner) {
            if (!container || !banner) {
                return;
            }
            const width = container.offsetWidth;
            let newSizeClass;
            if (width === 0) {
                newSizeClass = null;
            } else if (width <= 400) {
                newSizeClass = 'ig-size-400';
            } else if (width <= 500) {
                newSizeClass = 'ig-size-500';
            } else if (width <= 650) {
                newSizeClass = 'ig-size-650';
            } else if (width <= 800) {
                newSizeClass = 'ig-size-800';
            } else if (width <= 900) {
                newSizeClass = 'ig-size-900';
            } else if (width <= 1000) {
                newSizeClass = 'ig-size-1000';
            } else if (width <= 1100) {
                newSizeClass = 'ig-size-1100';
            } else {
                newSizeClass = null;
            }
            const currentClass = Array.from(banner.classList).find(cls => cls.startsWith('ig-size-'));
            if (currentClass === 'undefined') {
                if (newSizeClass) {
                    banner.classList.add(newSizeClass);
                }
            } else if (currentClass !== newSizeClass) {
                if (currentClass) {
                    banner.classList.remove(currentClass);
                }
                if (newSizeClass) {
                    banner.classList.add(newSizeClass);
                }
            }
        }
        getBannerContent(config) {
            let lang = this.config.lang;
            let localizedData = this.bannerData[lang];
            if (!localizedData && this.bannerData['en']) {
                localizedData = this.bannerData['en'];
                if (this.config.debug) {
                    console.warn(`[IGBanner]Language'${lang}'not found,falling back to'en'`);
                }
            }
            if (!localizedData) {
                const availableLangs = Object.keys(this.bannerData);
                if (availableLangs.length > 0) {
                    localizedData = this.bannerData[availableLangs[0]];
                    if (this.config.debug) {
                        console.warn(`[IGBanner]Using first available language:${availableLangs[0]}`);
                    }
                }
            }
            if (!localizedData) {
                if (this.config.debug) {
                    console.error('[IGBanner] No banner data available');
                }
                return null;
            }
            let destinationUrl = localizedData.destination_url || 'https://www.instant-gaming.com';
            const igr = this.globalIgr;
            if (igr) {
                const url = new URL(destinationUrl);
                url.searchParams.set('utm_medium', igr);
                url.searchParams.set('igr', igr);
                destinationUrl = url.toString();
                if (this.config.debug) {
                    console.log(`[IGBanner]Added IGR to URL:${igr}`);
                }
            }
            return {
                content: localizedData.content || 'All your games, cheaper',
                ctaContent: localizedData.cta_content || 'Discover',
                url: destinationUrl,
                image: `${this.config.domain}/${localizedData.image}` || `${this.config.domain}/themes/igv2/images/banner/default.jpg`
            };
        }
        renderBanner(content, config) {
            const bannerLink = document.createElement('a');
            bannerLink.href = content.url;
            bannerLink.target = '_blank';
            bannerLink.className = 'ig-dynamic-banner';
            bannerLink.style.backgroundImage = `url('${content.image}')`;
            if (config.className) {
                bannerLink.className += ' ' + config.className;
            }
            bannerLink.innerHTML = `<div class="ig-dynamic-banner-logo"></div><div class="ig-dynamic-banner-text"><div class="ig-dynamic-banner-title">${content.content||''}</div><div class="ig-dynamic-banner-cta">${content.ctaContent||'Discover'}</div></div>`;
            return bannerLink;
        }
        generateId() {
            return `ig-banner-${Date.now()}-${Math.random().toString(36).substr(2,9)}`;
        }
    }
    const manager = new IGBannerManager(config, bannerData);
    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', () => manager.init());
    } else {
        manager.init();
    }
})();
