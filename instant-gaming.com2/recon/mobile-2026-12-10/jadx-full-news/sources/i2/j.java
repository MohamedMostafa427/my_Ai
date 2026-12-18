package i2;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i2.a.b f13655a = new i2.a.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i2.a.b f13657b = new i2.a.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i2.a.f f13659c = new i2.a.f("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i2.a.c f13661d = new i2.a.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i2.a.g f13663e = new i2.a.g("START_SAFE_BROWSING", "START_SAFE_BROWSING");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i2.a.g f13665f = new i2.a.g("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i2.a.g f13667g = new i2.a.g("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i2.a.g f13669h = new i2.a.g("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i2.a.g f13671i = new i2.a.g("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i2.a.g f13673j = new i2.a.g("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i2.a.c f13675k = new i2.a.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i2.a.c f13677l = new i2.a.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i2.a.c f13679m = new i2.a.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i2.a.c f13681n = new i2.a.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i2.a.c f13683o = new i2.a.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i2.a.c f13685p = new i2.a.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i2.a.b f13687q = new i2.a.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final i2.a.b f13689r = new i2.a.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final i2.a.c f13691s = new i2.a.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final i2.a.g f13693t = new i2.a.g("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final i2.a.c f13695u = new i2.a.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final i2.a.b f13697v = new i2.a.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final i2.a.b f13699w = new i2.a.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i2.a.g f13701x = new i2.a.g("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final i2.a.g f13703y = new i2.a.g("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final i2.a.g f13705z = new i2.a.g("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
    public static final i2.a.b A = new i2.a.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
    public static final i2.a.b B = new i2.a.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
    public static final i2.a.d C = new i2.a.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");
    public static final i2.a.b D = new i2.a.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
    public static final i2.a.b E = new i2.a.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
    public static final i2.a.b F = new i2.a.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
    public static final i2.a.b G = new i2.a.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
    public static final i2.a.f H = new i2.a.f("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
    public static final i2.a.f I = new i2.a.f("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
    public static final i2.a.i J = new i2.a.i("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
    public static final i2.a.i K = new i2.a.i("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
    public static final i2.a.h L = new i2.a.h("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");
    public static final g.b M = new g.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
    public static final g.a N = new g.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
    public static final g.a O = new g.a("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");
    public static final i2.a.i P = new i2.a.i("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
    public static final i2.a.j Q = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
    public static final i2.a.d R = new i2.a.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
    public static final i2.a.d S = new i2.a.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
    public static final i2.a.i T = new i2.a.i("FORCE_DARK", "FORCE_DARK");
    public static final i2.a.d U = new i2.a.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
    public static final i2.a.d V = new i2.a.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
    public static final i2.a.d W = new i2.a.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
    public static final i2.a.d X = new i2.a.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
    public static final i2.a.d Y = new i2.a.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
    public static final i2.a.d Z = new i2.a.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final i2.a.d f13656a0 = new i2.a.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final i2.a.d f13658b0 = new i2.a.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final i2.a.d f13660c0 = new i2.a.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final i2.a.d f13662d0 = new b("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final i2.a.d f13664e0 = new c("MULTI_PROFILE", "MULTI_PROFILE");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final i2.a.d f13666f0 = new i2.a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final i2.a.d f13668g0 = new i2.a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final i2.a.d f13670h0 = new i2.a.d("MUTE_AUDIO", "MUTE_AUDIO");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final i2.a.d f13672i0 = new i2.a.d("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final i2.a.d f13674j0 = new i2.a.d("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final i2.a.d f13676k0 = new i2.a.d("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final i2.a.d f13678l0 = new i2.a.d("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final i2.a.d f13680m0 = new i2.a.d("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3", "BACK_FORWARD_CACHE_SETTINGS_V3");

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final i2.a.d f13682n0 = new i2.a.d("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4", "BACK_FORWARD_CACHE_SETTINGS_V4");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final i2.a.d f13684o0 = new i2.a.d("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final i2.a.d f13686p0 = new d("PREFETCH_URL_V5", "PREFETCH_URL_V5");

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final i2.a.e f13688q0 = new i2.a.e("ASYNC_WEBVIEW_STARTUP_V2");

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final i2.a.e f13690r0 = new i2.a.e("ASYNC_WEBVIEW_STARTUP");

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final i2.a.e f13692s0 = new i2.a.e("ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final i2.a.d f13694t0 = new i2.a.d("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING");

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final i2.a.d f13696u0 = new i2.a.d("PRERENDER_URL_V2", "PRERENDER_URL_V3");

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final i2.a.d f13698v0 = new i2.a.d("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2");

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final i2.a.d f13700w0 = new i2.a.d("PREFETCH_CACHE_V1", "PREFETCH_CACHE_V1");

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final i2.a.e f13702x0 = new i2.a.e("PREFETCH_WITH_CALLBACK_RESULT_V1");

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final i2.a.d f13704y0 = new i2.a.d("SET_MAX_PRERENDERS_V1", "SET_MAX_PRERENDERS_V1");

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final i2.a.d f13706z0 = new i2.a.d("SAVE_STATE", "SAVE_STATE");
    public static final i2.a.d A0 = new i2.a.d("NAVIGATION_GET_WEB_RESOURCE_ERROR", "NAVIGATION_GET_WEB_RESOURCE_ERROR");
    public static final i2.a.d B0 = new i2.a.d("NAVIGATION_LISTENER", "PAGE_GET_URL");
    public static final i2.a.d C0 = new i2.a.d("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW");
    public static final i2.a.d D0 = new i2.a.d("PAYMENT_REQUEST", "PAYMENT_REQUEST");
    public static final i2.a.d E0 = new i2.a.d("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1");
    public static final i2.a.d F0 = new i2.a.d("WEBVIEW_BUILDER_EXPERIMENTAL_V2", "WEBVIEW_BUILDER_V2");
    public static final i2.a.d G0 = new i2.a.d("COOKIE_INTERCEPT", "COOKIE_INTERCEPT");
    public static final i2.a.d H0 = new i2.a.d("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS");
    public static final i2.a.d I0 = new i2.a.d("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS");
    public static final g.a J0 = new g.a("STARTUP_FEATURE_SET_PROFILES_TO_LOAD", "STARTUP_FEATURE_SET_PROFILES_TO_LOAD");
    public static final g.a K0 = new g.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE");
    public static final g.a L0 = new g.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2");
    public static final i2.a.d M0 = new i2.a.d("PRECONNECT", "PRECONNECT");
    public static final i2.a.d N0 = new i2.a.d("ENQUEUE_PRECONNECT", "ENQUEUE_PRECONNECT");
    public static final i2.a.d O0 = new i2.a.d("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1");
    public static final i2.a.d P0 = new i2.a.d("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS");
    public static final i2.a.d Q0 = new i2.a.d("JS_INJECTION_IN_FRAME_AND_WORLD", "JS_INJECTION_IN_FRAME_AND_WORLD");
    public static final i2.a.d R0 = new i2.a.d("WEBVIEW_NAVIGATE_EXPERIMENTAL_V1", "WEBVIEW_NAVIGATE_V1");
    public static final i2.a.d S0 = new i2.a.d("DOWNLOAD_FAVICONS_ENABLED", "DOWNLOAD_FAVICONS_ENABLED");
    public static final i2.a.d T0 = new i2.a.d("HTTP_CACHE_MANAGER", "HTTP_CACHE_MANAGER");

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends i2.a.j {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Pattern f13707d;

        a(String str, String str2) {
            super(str, str2);
            this.f13707d = Pattern.compile("\\A\\d+");
        }

        @Override // i2.a
        public boolean d() {
            boolean zD = super.d();
            if (!zD || Build.VERSION.SDK_INT >= 29) {
                return zD;
            }
            PackageInfo packageInfoA = h2.b.a();
            if (packageInfoA == null) {
                return false;
            }
            Matcher matcher = this.f13707d.matcher(packageInfoA.versionName);
            return matcher.find() && Integer.parseInt(packageInfoA.versionName.substring(matcher.start(), matcher.end())) >= 105;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends i2.a.d {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public boolean d() {
            PackageInfo packageInfoA;
            return super.d() && (packageInfoA = h2.b.a()) != null && e0.a.a(packageInfoA) >= 636700000;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends i2.a.d {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public boolean d() {
            if (super.d() && h2.c.a("MULTI_PROCESS")) {
                return h2.b.c();
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends i2.a.d {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // i2.a
        public boolean d() {
            if (h2.c.a("MULTI_PROFILE")) {
                return super.d();
            }
            return false;
        }
    }

    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static boolean b(String str) {
        return c(str, i2.a.e());
    }

    public static boolean c(String str, Collection collection) {
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.b().equals(str)) {
                hashSet.add(eVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (((e) it2.next()).a()) {
                return true;
            }
        }
        return false;
    }
}
