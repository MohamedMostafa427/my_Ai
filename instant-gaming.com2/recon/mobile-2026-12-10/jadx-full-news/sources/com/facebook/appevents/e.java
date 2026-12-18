package com.facebook.appevents;

import a4.j;
import a4.p;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.gps.ara.GpsAraTriggersManager;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.appevents.internal.AppLinkManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.i0;
import com.facebook.internal.m0;
import com.facebook.internal.r;
import com.facebook.internal.w0;
import com.facebook.internal.x0;
import com.facebook.p0;
import com.facebook.z;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import x3.c0;
import y3.u;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7568c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f7569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ScheduledThreadPoolExecutor f7570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static AppEventsLogger.FlushBehavior f7571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f7572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile String f7573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f7574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f7575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final i0.a f7576k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AccessTokenAppIdPair f7578b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(Context context, e logger) {
            k.f(context, "$context");
            k.f(logger, "$logger");
            Bundle bundle = new Bundle();
            String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
            String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
            int i10 = 0;
            for (int i11 = 0; i11 < 11; i11++) {
                String str = strArr[i11];
                String str2 = strArr2[i11];
                try {
                    Class.forName(str);
                    bundle.putInt(str2, 1);
                    i10 |= 1 << i11;
                } catch (ClassNotFoundException unused) {
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (sharedPreferences.getInt("kitsBitmask", 0) != i10) {
                sharedPreferences.edit().putInt("kitsBitmask", i10).apply();
                logger.s("fb_sdk_initialize", null, bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void p() {
            synchronized (e.g()) {
                if (e.c() != null) {
                    return;
                }
                e.k(new ScheduledThreadPoolExecutor(1));
                m mVar = m.f18828a;
                Runnable runnable = new Runnable() { // from class: r3.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.appevents.e.a.q();
                    }
                };
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorC = e.c();
                if (scheduledThreadPoolExecutorC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorC.scheduleAtFixedRate(runnable, 0L, 86400L, TimeUnit.SECONDS);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q() {
            HashSet hashSet = new HashSet();
            Iterator it = d.p().iterator();
            while (it.hasNext()) {
                hashSet.add(((AccessTokenAppIdPair) it.next()).b());
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                FetchedAppSettingsManager.v((String) it2.next(), true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void r(AppEvent appEvent, AccessTokenAppIdPair accessTokenAppIdPair) {
            d.g(accessTokenAppIdPair, appEvent);
            if (FeatureManager.g(FeatureManager.Feature.OnDevicePostInstallEventProcessing) && com.facebook.appevents.ondeviceprocessing.a.d()) {
                com.facebook.appevents.ondeviceprocessing.a.e(accessTokenAppIdPair.b(), appEvent);
            }
            if (FeatureManager.g(FeatureManager.Feature.GPSARATriggers)) {
                GpsAraTriggersManager.f7587a.i(accessTokenAppIdPair.b(), appEvent);
            }
            if (FeatureManager.g(FeatureManager.Feature.GPSPACAProcessing)) {
                c0.f18164a.d(accessTokenAppIdPair.b(), appEvent);
            }
            if (appEvent.b() || e.h()) {
                return;
            }
            if (k.a(appEvent.f(), "fb_mobile_activate_app")) {
                e.i(true);
            } else {
                m0.f8180e.b(LoggingBehavior.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void s(String str) {
            m0.f8180e.b(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", str);
        }

        private final String u() {
            return z.m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
        }

        public final void f(Application application, String str) {
            k.f(application, "application");
            if (!z.L()) {
                throw new FacebookException("The Facebook sdk must be initialized before calling activateApp");
            }
            com.facebook.appevents.a.d();
            h.e();
            if (str == null) {
                str = z.n();
            }
            z.Q(application, str);
            a4.h.D(application, str);
            if (FeatureManager.g(FeatureManager.Feature.GPSPACAProcessing)) {
                c0.f18164a.e(str, "fb_mobile_app_install");
            }
            if (FeatureManager.g(FeatureManager.Feature.GPSARATriggers)) {
                GpsAraTriggersManager.f7587a.i(str, new AppEvent("unknown", "MOBILE_INSTALL_EVENT", null, null, false, a4.h.r(), a4.h.p(), null, null, null, 768, null));
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005a  */
        public final Pair g(Bundle bundle, g gVar, boolean z10) {
            g.a aVar;
            String str = j.g() ? "1" : "0";
            g.a aVar2 = g.f7581b;
            OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
            Pair pairB = aVar2.b(operationalDataEnum, "is_implicit_purchase_logging_enabled", str, bundle, gVar);
            Object objC = aVar2.c(operationalDataEnum, "fb_iap_product_id", bundle, gVar);
            String str2 = objC instanceof String ? (String) objC : null;
            if (z10) {
                aVar = aVar2;
            } else {
                if ((bundle != null ? bundle.getString("fb_content_id") : null) != null || str2 == null) {
                    aVar = aVar2;
                } else {
                    aVar = aVar2;
                    Pair pairB2 = aVar.b(operationalDataEnum, "fb_content_id", str2, bundle, gVar);
                    pairB = aVar.b(operationalDataEnum, "android_dynamic_ads_content_id", "client_manual", (Bundle) pairB2.c(), (g) pairB2.d());
                }
            }
            Pair pairB3 = aVar.b(operationalDataEnum, "is_autolog_app_events_enabled", p0.f() ? "1" : "0", (Bundle) pairB.c(), (g) pairB.d());
            return new Pair((Bundle) pairB3.c(), (g) pairB3.d());
        }

        public final void h() {
            if (k() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) {
                d.l(FlushReason.EAGER_FLUSHING_EVENT);
            }
        }

        public final Executor i() {
            if (e.c() == null) {
                p();
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorC = e.c();
            if (scheduledThreadPoolExecutorC != null) {
                return scheduledThreadPoolExecutorC;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final String j(Context context) {
            k.f(context, "context");
            if (e.b() == null) {
                synchronized (e.g()) {
                    try {
                        if (e.b() == null) {
                            e.j(context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null));
                            if (e.b() == null) {
                                e.j("XZ" + UUID.randomUUID());
                                context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", e.b()).apply();
                            }
                        }
                        m mVar = m.f18828a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            String strB = e.b();
            if (strB != null) {
                return strB;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final AppEventsLogger.FlushBehavior k() {
            AppEventsLogger.FlushBehavior flushBehaviorD;
            synchronized (e.g()) {
                flushBehaviorD = e.d();
            }
            return flushBehaviorD;
        }

        public final String l() {
            i0.e(e.e());
            return u();
        }

        public final String m() {
            String strF;
            synchronized (e.g()) {
                strF = e.f();
            }
            return strF;
        }

        public final void n(final Context context, String str) {
            k.f(context, "context");
            if (z.q()) {
                final e eVar = new e(context, str, (AccessToken) null);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorC = e.c();
                if (scheduledThreadPoolExecutorC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorC.execute(new Runnable() { // from class: r3.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.appevents.e.a.o(context, eVar);
                    }
                });
            }
        }

        public final void t() {
            d.s();
        }

        public final void v(String str) {
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (str != null) {
                sharedPreferences.edit().putString("install_referrer", str).apply();
                AppLinkManager appLinkManagerA = AppLinkManager.f7765c.a();
                if (appLinkManagerA != null) {
                    appLinkManagerA.n(str);
                }
            }
        }

        private a() {
        }
    }

    static {
        String canonicalName = e.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        f7569d = canonicalName;
        f7571f = AppEventsLogger.FlushBehavior.AUTO;
        f7572g = new Object();
        f7576k = new i0.a() { // from class: r3.i
            @Override // com.facebook.internal.i0.a
            public final void a(String str) {
                com.facebook.appevents.e.m(str);
            }
        };
    }

    public e(String activityName, String str, AccessToken accessToken) {
        k.f(activityName, "activityName");
        x0.o();
        this.f7577a = activityName;
        accessToken = accessToken == null ? AccessToken.f7130p.e() : accessToken;
        if (accessToken == null || accessToken.n() || !(str == null || k.a(str, accessToken.c()))) {
            str = str == null ? w0.K(z.m()) : str;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.f7578b = new AccessTokenAppIdPair(null, str);
        } else {
            this.f7578b = new AccessTokenAppIdPair(accessToken);
        }
        f7568c.p();
    }

    public static final /* synthetic */ String b() {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            return f7573h;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor c() {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            return f7570e;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }

    public static final /* synthetic */ AppEventsLogger.FlushBehavior d() {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            return f7571f;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }

    public static final /* synthetic */ i0.a e() {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            return f7576k;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }

    public static final /* synthetic */ String f() {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            return f7575j;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }

    public static final /* synthetic */ Object g() {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            return f7572g;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }

    public static final /* synthetic */ boolean h() {
        if (m4.a.c(e.class)) {
            return false;
        }
        try {
            return f7574i;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return false;
        }
    }

    public static final /* synthetic */ void i(boolean z10) {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            f7574i = z10;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    public static final /* synthetic */ void j(String str) {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            f7573h = str;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    public static final /* synthetic */ void k(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            f7570e = scheduledThreadPoolExecutor;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(String str) {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            f7568c.v(str);
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    public static /* synthetic */ void q(e eVar, String str, Double d10, Bundle bundle, boolean z10, UUID uuid, g gVar, int i10, Object obj) {
        if (m4.a.c(e.class)) {
            return;
        }
        if ((i10 & 32) != 0) {
            gVar = null;
        }
        try {
            eVar.p(str, d10, bundle, z10, uuid, gVar);
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    public final void l() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            d.l(FlushReason.EXPLICIT);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void n(String str, double d10, Bundle bundle) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            try {
                q(this, str, Double.valueOf(d10), bundle, false, a4.h.p(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void o(String str, Bundle bundle) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            try {
                q(this, str, null, bundle, false, a4.h.p(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public final void p(String str, Double d10, Bundle bundle, boolean z10, UUID uuid, g gVar) {
        Bundle bundle2 = bundle;
        g gVar2 = gVar;
        if (m4.a.c(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            if (!z10 && j.g() && (k.a(str, "fb_mobile_purchase") || k.a(str, "Subscribe") || k.a(str, "StartTrial"))) {
                if ((FeatureManager.g(FeatureManager.Feature.AndroidManualImplicitPurchaseDedupe) && k.a(str, "fb_mobile_purchase")) || (FeatureManager.g(FeatureManager.Feature.AndroidManualImplicitSubsDedupe) && (k.a(str, "Subscribe") || k.a(str, "StartTrial")))) {
                    u uVar = u.f18682a;
                    Double dG = uVar.g(d10, bundle2);
                    Currency currencyB = uVar.b(bundle2);
                    if (dG != null && currencyB != null) {
                        Pair pairA = uVar.a(com.facebook.appevents.iap.j.f(kotlin.collections.k.e(new y3.a(str, dG.doubleValue(), currencyB)), System.currentTimeMillis(), false, kotlin.collections.k.e(new Pair(bundle2, gVar2))), bundle2, gVar2);
                        Bundle bundle3 = (Bundle) pairA.a();
                        gVar2 = (g) pairA.b();
                        bundle2 = bundle3;
                    }
                }
            }
            if (r.d("app_events_killswitch", z.n(), false)) {
                m0.f8180e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            if (z3.b.b(str)) {
                return;
            }
            a aVar = f7568c;
            Pair pairG = aVar.g(bundle2, gVar2, z10);
            Bundle bundle4 = (Bundle) pairG.a();
            g gVar3 = (g) pairG.b();
            try {
                try {
                    if (!ProtectedModeManager.f7755a.g(bundle4)) {
                        z3.f.c(bundle4, str);
                    }
                    z3.a.d(bundle4);
                    z3.d.h(bundle4, str);
                    z3.g.g(bundle4);
                    ProtectedModeManager.f(bundle4);
                    z3.h.i(str, bundle4);
                    String str2 = this.f7577a;
                    boolean zR = a4.h.r();
                    AppLinkManager appLinkManagerA = AppLinkManager.f7765c.a();
                    aVar.r(new AppEvent(str2, str, d10, bundle4, z10, zR, uuid, gVar3, appLinkManagerA != null ? appLinkManagerA.h() : null, p.b()), this.f7578b);
                } catch (JSONException e10) {
                    m0.f8180e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e10.toString());
                }
            } catch (FacebookException e11) {
                m0.f8180e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "Invalid app event: %s", e11.toString());
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void r(String str, String str2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", "1");
            bundle.putString("_button_text", str2);
            o(str, bundle);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void s(String str, Double d10, Bundle bundle) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            try {
                q(this, str, d10, bundle, true, a4.h.p(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void t(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, g gVar) {
        Throwable th;
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (bigDecimal == null || currency == null) {
                w0.l0(f7569d, "purchaseAmount and currency cannot be null");
                return;
            }
            if (bundle == null) {
                try {
                    bundle = new Bundle();
                } catch (Throwable th2) {
                    th = th2;
                    m4.a.b(th, this);
                }
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                p(str, Double.valueOf(bigDecimal.doubleValue()), bundle2, true, a4.h.p(), gVar);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                m4.a.b(th, this);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void u(BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z10, g gVar) {
        Throwable th;
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                f7568c.s("purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                f7568c.s("currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                try {
                    p("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, z10, a4.h.p(), gVar);
                    f7568c.h();
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    m4.a.b(th, this);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void v(BigDecimal bigDecimal, Currency currency, Bundle bundle, g gVar) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            u(bigDecimal, currency, bundle, true, gVar);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public e(Context context, String str, AccessToken accessToken) {
        this(w0.u(context), str, accessToken);
    }
}
