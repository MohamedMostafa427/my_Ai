package com.facebook;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.appevents.internal.AppLinkManager;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s0;
import com.facebook.internal.w0;
import com.facebook.internal.x0;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Executor f8862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile String f8863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile String f8864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f8865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f8866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile String f8867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile Boolean f8868j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f8870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f8871m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static com.facebook.internal.l0 f8872n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Context f8873o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f8877s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f8878t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f8879u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f8884z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f8859a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8860b = z.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashSet f8861c = kotlin.collections.c0.f(LoggingBehavior.DEVELOPER_ERRORS);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static AtomicLong f8869k = new AtomicLong(65536);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f8874p = 64206;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ReentrantLock f8875q = new ReentrantLock();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f8876r = s0.a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AtomicBoolean f8880v = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static volatile String f8881w = "instagram.com";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static volatile String f8882x = "facebook.com";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static a f8883y = new a() { // from class: com.facebook.q
        @Override // com.facebook.z.a
        public final GraphRequest a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar) {
            return z.H(accessToken, str, jSONObject, bVar);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        GraphRequest a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a();
    }

    private z() {
    }

    public static final String A() {
        AccessToken accessTokenE = AccessToken.f7130p.e();
        return w0.F(accessTokenE != null ? accessTokenE.h() : null);
    }

    public static final String B() {
        return f8881w;
    }

    public static final String C() {
        x0.o();
        String str = f8866h;
        return str == null ? "" : str;
    }

    public static final boolean D(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        x0.o();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final long E() {
        x0.o();
        return f8869k.get();
    }

    public static final String F() {
        x0.o();
        String str = f8865g;
        return str == null ? "" : str;
    }

    public static final String G() {
        return "19.0.0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GraphRequest H(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar) {
        return GraphRequest.f7247n.A(accessToken, str, jSONObject, bVar);
    }

    public static final boolean I() {
        return f8870l;
    }

    public static final boolean J(int i10) {
        int i11 = f8874p;
        return i10 >= i11 && i10 < i11 + 100;
    }

    public static final synchronized boolean K() {
        return f8884z;
    }

    public static final boolean L() {
        return f8880v.get();
    }

    public static final boolean M() {
        return f8871m;
    }

    public static final boolean N(LoggingBehavior behavior) {
        boolean z10;
        kotlin.jvm.internal.k.f(behavior, "behavior");
        HashSet hashSet = f8861c;
        synchronized (hashSet) {
            z10 = I() && hashSet.contains(behavior);
        }
        return z10;
    }

    public static final void O(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            kotlin.jvm.internal.k.e(applicationInfo, "try {\n                co…     return\n            }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f8863e == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    kotlin.jvm.internal.k.e(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (kotlin.text.f.L(lowerCase, "fb", false, 2, null)) {
                        String strSubstring = str.substring(2);
                        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                        f8863e = strSubstring;
                    } else {
                        f8863e = str;
                    }
                } else if (obj instanceof Number) {
                    throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            f8865g = applicationInfo.metaData.getString("com.facebook.sdk.RedirectURI");
            f8866h = applicationInfo.metaData.getString("com.facebook.sdk.IntentUriPackageTarget");
            if (f8864f == null) {
                f8864f = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f8867i == null) {
                f8867i = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f8874p == 64206) {
                f8874p = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f8868j == null) {
                f8868j = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private final void P(Context context, String str) {
        try {
            if (m4.a.c(this)) {
                return;
            }
            try {
                com.facebook.internal.b bVarF = com.facebook.internal.b.f8051h.f(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                String str2 = str + "ping";
                long j10 = sharedPreferences.getLong(str2, 0L);
                try {
                    JSONObject jSONObjectA = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.MOBILE_INSTALL_EVENT, bVarF, AppEventsLogger.f7308b.b(context), D(context), context);
                    String strL = com.facebook.appevents.e.f7568c.l();
                    if (strL != null) {
                        jSONObjectA.put("install_referrer", strL);
                    }
                    kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                    String str3 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                    kotlin.jvm.internal.k.e(str3, "format(format, *args)");
                    GraphRequest graphRequestA = f8883y.a(null, str3, jSONObjectA, null);
                    if (j10 == 0 && graphRequestA.k().b() == null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(str2, System.currentTimeMillis());
                        editorEdit.apply();
                        com.facebook.internal.m0.a aVar = com.facebook.internal.m0.f8180e;
                        LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                        String TAG = f8860b;
                        kotlin.jvm.internal.k.e(TAG, "TAG");
                        aVar.b(loggingBehavior, TAG, "MOBILE_APP_INSTALL has been logged");
                    }
                } catch (JSONException e10) {
                    throw new FacebookException("An error occurred while publishing install.", e10);
                }
            } catch (Exception e11) {
                w0.k0("Facebook-publish", e11);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void Q(Context context, final String applicationId) {
        if (m4.a.c(z.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(applicationId, "applicationId");
            final Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                return;
            }
            if (!com.facebook.internal.r.d("app_events_killswitch", n(), false)) {
                w().execute(new Runnable() { // from class: com.facebook.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        z.R(applicationContext, applicationId);
                    }
                });
            }
            if (FeatureManager.g(FeatureManager.Feature.OnDeviceEventProcessing) && com.facebook.appevents.ondeviceprocessing.a.d()) {
                com.facebook.appevents.ondeviceprocessing.a.g(applicationId, "com.facebook.sdk.attributionTracking");
            }
        } catch (Throwable th) {
            m4.a.b(th, z.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(Context applicationContext, String applicationId) {
        kotlin.jvm.internal.k.f(applicationContext, "$applicationContext");
        kotlin.jvm.internal.k.f(applicationId, "$applicationId");
        f8859a.P(applicationContext, applicationId);
    }

    public static final synchronized void S(Context applicationContext) {
        kotlin.jvm.internal.k.f(applicationContext, "applicationContext");
        T(applicationContext, null);
    }

    public static final synchronized void T(Context applicationContext, final b bVar) {
        kotlin.jvm.internal.k.f(applicationContext, "applicationContext");
        if (f8880v.get()) {
            if (bVar != null) {
                bVar.a();
            }
            return;
        }
        try {
            FacebookActivity.a aVar = FacebookActivity.f7213c;
            x0.g(applicationContext, false);
        } catch (ClassNotFoundException unused) {
        }
        x0.i(applicationContext, false);
        Context applicationContext2 = applicationContext.getApplicationContext();
        kotlin.jvm.internal.k.e(applicationContext2, "applicationContext.applicationContext");
        f8873o = applicationContext2;
        AppEventsLogger.f7308b.b(applicationContext);
        Context context = f8873o;
        Context context2 = null;
        if (context == null) {
            kotlin.jvm.internal.k.u("applicationContext");
            context = null;
        }
        O(context);
        String str = f8863e;
        if (str == null || str.length() == 0) {
            throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        String str2 = f8867i;
        if (str2 == null || str2.length() == 0) {
            throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
        }
        f8880v.set(true);
        if (p()) {
            j();
        }
        Context context3 = f8873o;
        if (context3 == null) {
            kotlin.jvm.internal.k.u("applicationContext");
            context3 = null;
        }
        if ((context3 instanceof Application) && p0.f()) {
            Context context4 = f8873o;
            if (context4 == null) {
                kotlin.jvm.internal.k.u("applicationContext");
                context4 = null;
            }
            a4.h.D((Application) context4, f8863e);
        } else {
            com.facebook.appevents.iap.i.m();
        }
        AppLinkManager appLinkManagerA = AppLinkManager.f7765c.a();
        if (appLinkManagerA != null) {
            Context context5 = f8873o;
            if (context5 == null) {
                kotlin.jvm.internal.k.u("applicationContext");
                context5 = null;
            }
            appLinkManagerA.o((Application) context5);
        }
        Context context6 = f8873o;
        if (context6 == null) {
            kotlin.jvm.internal.k.u("applicationContext");
            context6 = null;
        }
        a4.p.f((Application) context6);
        FetchedAppSettingsManager.h();
        com.facebook.internal.p0.G();
        BoltsMeasurementEventListener.a aVar2 = BoltsMeasurementEventListener.f7896b;
        Context context7 = f8873o;
        if (context7 == null) {
            kotlin.jvm.internal.k.u("applicationContext");
        } else {
            context2 = context7;
        }
        aVar2.a(context2);
        f8872n = new com.facebook.internal.l0(new Callable() { // from class: com.facebook.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return z.U();
            }
        });
        FeatureManager.a(FeatureManager.Feature.Instrument, new FeatureManager.a() { // from class: com.facebook.s
            @Override // com.facebook.internal.FeatureManager.a
            public final void a(boolean z10) {
                z.V(z10);
            }
        });
        FeatureManager.a(FeatureManager.Feature.AppEvents, new FeatureManager.a() { // from class: com.facebook.t
            @Override // com.facebook.internal.FeatureManager.a
            public final void a(boolean z10) {
                z.W(z10);
            }
        });
        FeatureManager.a(FeatureManager.Feature.ChromeCustomTabsPrefetching, new FeatureManager.a() { // from class: com.facebook.u
            @Override // com.facebook.internal.FeatureManager.a
            public final void a(boolean z10) {
                z.X(z10);
            }
        });
        FeatureManager.a(FeatureManager.Feature.IgnoreAppSwitchToLoggedOut, new FeatureManager.a() { // from class: com.facebook.v
            @Override // com.facebook.internal.FeatureManager.a
            public final void a(boolean z10) {
                z.Y(z10);
            }
        });
        FeatureManager.a(FeatureManager.Feature.BypassAppSwitch, new FeatureManager.a() { // from class: com.facebook.w
            @Override // com.facebook.internal.FeatureManager.a
            public final void a(boolean z10) {
                z.Z(z10);
            }
        });
        w().execute(new FutureTask(new Callable(bVar) { // from class: com.facebook.x
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return z.a0(null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File U() {
        Context context = f8873o;
        if (context == null) {
            kotlin.jvm.internal.k.u("applicationContext");
            context = null;
        }
        return context.getCacheDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(boolean z10) {
        if (z10) {
            j4.e.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(boolean z10) {
        if (z10) {
            r3.c0.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(boolean z10) {
        if (z10) {
            f8877s = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(boolean z10) {
        if (z10) {
            f8878t = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(boolean z10) {
        if (z10) {
            f8879u = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void a0(b bVar) {
        AppLinkManager appLinkManagerA;
        j.f8294f.e().n();
        i0.f7891d.a().d();
        if (AccessToken.f7130p.g()) {
            Profile.b bVar2 = Profile.f7289l;
            if (bVar2.b() == null) {
                bVar2.a();
            }
        }
        if (bVar != null) {
            bVar.a();
        }
        AppEventsLogger.a aVar = AppEventsLogger.f7308b;
        aVar.e(m(), f8863e);
        p0.n();
        if (!p0.g() && (appLinkManagerA = AppLinkManager.f7765c.a()) != null) {
            appLinkManagerA.d();
        }
        Context applicationContext = m().getApplicationContext();
        kotlin.jvm.internal.k.e(applicationContext, "getApplicationContext().applicationContext");
        aVar.f(applicationContext).a();
        return null;
    }

    public static final void j() {
        f8884z = true;
    }

    public static final Boolean k() {
        return p0.c();
    }

    public static final boolean l() {
        return p0.d();
    }

    public static final Context m() {
        x0.o();
        Context context = f8873o;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.k.u("applicationContext");
        return null;
    }

    public static final String n() {
        x0.o();
        String str = f8863e;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final String o() {
        x0.o();
        return f8864f;
    }

    public static final boolean p() {
        return p0.e();
    }

    public static final boolean q() {
        return p0.f();
    }

    public static final boolean r() {
        return p0.g();
    }

    public static final File s() {
        x0.o();
        com.facebook.internal.l0 l0Var = f8872n;
        if (l0Var == null) {
            kotlin.jvm.internal.k.u("cacheDir");
            l0Var = null;
        }
        return (File) l0Var.c();
    }

    public static final int t() {
        x0.o();
        return f8874p;
    }

    public static final String u() {
        x0.o();
        String str = f8867i;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public static final boolean v() {
        return p0.h();
    }

    public static final Executor w() {
        ReentrantLock reentrantLock = f8875q;
        reentrantLock.lock();
        try {
            if (f8862d == null) {
                f8862d = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            z7.m mVar = z7.m.f18828a;
            reentrantLock.unlock();
            Executor executor = f8862d;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String x() {
        return f8882x;
    }

    public static final String y() {
        return "fb.gg";
    }

    public static final String z() {
        String str = f8860b;
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str2 = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{f8876r}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        w0.l0(str, str2);
        return f8876r;
    }
}
