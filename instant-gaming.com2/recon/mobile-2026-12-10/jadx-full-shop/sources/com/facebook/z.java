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
import com.facebook.internal.q0;
import com.facebook.internal.t0;
import com.facebook.internal.y0;
import com.facebook.internal.z0;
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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Executor f8876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile String f8877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile String f8878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f8879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f8880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile String f8881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile Boolean f8882j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f8884l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f8885m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static com.facebook.internal.m0 f8886n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Context f8887o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f8891s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f8892t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f8893u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f8898z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f8873a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8874b = z.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashSet f8875c = kotlin.collections.c0.f(LoggingBehavior.DEVELOPER_ERRORS);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static AtomicLong f8883k = new AtomicLong(65536);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f8888p = 64206;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ReentrantLock f8889q = new ReentrantLock();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f8890r = t0.a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AtomicBoolean f8894v = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static volatile String f8895w = "instagram.com";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static volatile String f8896x = "facebook.com";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static a f8897y = new a() { // from class: com.facebook.q
        @Override // com.facebook.z.a
        public final GraphRequest a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar) {
            return z.H(accessToken, str, jSONObject, bVar);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        GraphRequest a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a();
    }

    private z() {
    }

    public static final String A() {
        AccessToken accessTokenE = AccessToken.f7143p.e();
        return y0.F(accessTokenE != null ? accessTokenE.h() : null);
    }

    public static final String B() {
        return f8895w;
    }

    public static final String C() {
        z0.o();
        String str = f8880h;
        return str == null ? "" : str;
    }

    public static final boolean D(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        z0.o();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final long E() {
        z0.o();
        return f8883k.get();
    }

    public static final String F() {
        z0.o();
        String str = f8879g;
        return str == null ? "" : str;
    }

    public static final String G() {
        return "19.0.1";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GraphRequest H(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar) {
        return GraphRequest.f7260n.A(accessToken, str, jSONObject, bVar);
    }

    public static final boolean I() {
        return f8884l;
    }

    public static final boolean J(int i10) {
        int i11 = f8888p;
        return i10 >= i11 && i10 < i11 + 100;
    }

    public static final synchronized boolean K() {
        return f8898z;
    }

    public static final boolean L() {
        return f8894v.get();
    }

    public static final boolean M() {
        return f8885m;
    }

    public static final boolean N(LoggingBehavior behavior) {
        boolean z10;
        kotlin.jvm.internal.j.f(behavior, "behavior");
        HashSet hashSet = f8875c;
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
            kotlin.jvm.internal.j.e(applicationInfo, "try {\n                co…     return\n            }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f8877e == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    kotlin.jvm.internal.j.e(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    kotlin.jvm.internal.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (kotlin.text.f.L(lowerCase, "fb", false, 2, null)) {
                        String strSubstring = str.substring(2);
                        kotlin.jvm.internal.j.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                        f8877e = strSubstring;
                    } else {
                        f8877e = str;
                    }
                } else if (obj instanceof Number) {
                    throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            f8879g = applicationInfo.metaData.getString("com.facebook.sdk.RedirectURI");
            f8880h = applicationInfo.metaData.getString("com.facebook.sdk.IntentUriPackageTarget");
            if (f8878f == null) {
                f8878f = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f8881i == null) {
                f8881i = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f8888p == 64206) {
                f8888p = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f8882j == null) {
                f8882j = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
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
                com.facebook.internal.b bVarF = com.facebook.internal.b.f8063h.f(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                String str2 = str + "ping";
                long j10 = sharedPreferences.getLong(str2, 0L);
                try {
                    JSONObject jSONObjectA = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.MOBILE_INSTALL_EVENT, bVarF, AppEventsLogger.f7321b.b(context), D(context), context);
                    String strL = com.facebook.appevents.e.f7581c.l();
                    if (strL != null) {
                        jSONObjectA.put("install_referrer", strL);
                    }
                    kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
                    String str3 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                    kotlin.jvm.internal.j.e(str3, "format(format, *args)");
                    GraphRequest graphRequestA = f8897y.a(null, str3, jSONObjectA, null);
                    if (j10 == 0 && graphRequestA.k().b() == null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(str2, System.currentTimeMillis());
                        editorEdit.apply();
                        com.facebook.internal.n0.a aVar = com.facebook.internal.n0.f8195e;
                        LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                        String TAG = f8874b;
                        kotlin.jvm.internal.j.e(TAG, "TAG");
                        aVar.b(loggingBehavior, TAG, "MOBILE_APP_INSTALL has been logged");
                    }
                } catch (JSONException e10) {
                    throw new FacebookException("An error occurred while publishing install.", e10);
                }
            } catch (Exception e11) {
                y0.k0("Facebook-publish", e11);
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
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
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
        kotlin.jvm.internal.j.f(applicationContext, "$applicationContext");
        kotlin.jvm.internal.j.f(applicationId, "$applicationId");
        f8873a.P(applicationContext, applicationId);
    }

    public static final synchronized void S(Context applicationContext) {
        kotlin.jvm.internal.j.f(applicationContext, "applicationContext");
        T(applicationContext, null);
    }

    public static final synchronized void T(Context applicationContext, final b bVar) {
        kotlin.jvm.internal.j.f(applicationContext, "applicationContext");
        if (f8894v.get()) {
            if (bVar != null) {
                bVar.a();
            }
            return;
        }
        try {
            FacebookActivity.a aVar = FacebookActivity.f7226c;
            z0.g(applicationContext, false);
        } catch (ClassNotFoundException unused) {
        }
        z0.i(applicationContext, false);
        Context applicationContext2 = applicationContext.getApplicationContext();
        kotlin.jvm.internal.j.e(applicationContext2, "applicationContext.applicationContext");
        f8887o = applicationContext2;
        AppEventsLogger.f7321b.b(applicationContext);
        Context context = f8887o;
        Context context2 = null;
        if (context == null) {
            kotlin.jvm.internal.j.u("applicationContext");
            context = null;
        }
        O(context);
        String str = f8877e;
        if (str == null || str.length() == 0) {
            throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        String str2 = f8881i;
        if (str2 == null || str2.length() == 0) {
            throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
        }
        f8894v.set(true);
        if (p()) {
            j();
        }
        Context context3 = f8887o;
        if (context3 == null) {
            kotlin.jvm.internal.j.u("applicationContext");
            context3 = null;
        }
        if ((context3 instanceof Application) && p0.f()) {
            Context context4 = f8887o;
            if (context4 == null) {
                kotlin.jvm.internal.j.u("applicationContext");
                context4 = null;
            }
            a4.h.D((Application) context4, f8877e);
        } else {
            com.facebook.appevents.iap.i.m();
        }
        AppLinkManager appLinkManagerA = AppLinkManager.f7778c.a();
        if (appLinkManagerA != null) {
            Context context5 = f8887o;
            if (context5 == null) {
                kotlin.jvm.internal.j.u("applicationContext");
                context5 = null;
            }
            appLinkManagerA.o((Application) context5);
        }
        Context context6 = f8887o;
        if (context6 == null) {
            kotlin.jvm.internal.j.u("applicationContext");
            context6 = null;
        }
        a4.p.f((Application) context6);
        FetchedAppSettingsManager.h();
        q0.G();
        BoltsMeasurementEventListener.a aVar2 = BoltsMeasurementEventListener.f7909b;
        Context context7 = f8887o;
        if (context7 == null) {
            kotlin.jvm.internal.j.u("applicationContext");
        } else {
            context2 = context7;
        }
        aVar2.a(context2);
        f8886n = new com.facebook.internal.m0(new Callable() { // from class: com.facebook.r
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
        Context context = f8887o;
        if (context == null) {
            kotlin.jvm.internal.j.u("applicationContext");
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
            f8891s = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(boolean z10) {
        if (z10) {
            f8892t = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(boolean z10) {
        if (z10) {
            f8893u = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void a0(b bVar) {
        AppLinkManager appLinkManagerA;
        j.f8308f.e().n();
        i0.f7904d.a().d();
        if (AccessToken.f7143p.g()) {
            Profile.b bVar2 = Profile.f7302l;
            if (bVar2.b() == null) {
                bVar2.a();
            }
        }
        if (bVar != null) {
            bVar.a();
        }
        AppEventsLogger.a aVar = AppEventsLogger.f7321b;
        aVar.e(m(), f8877e);
        p0.n();
        if (!p0.g() && (appLinkManagerA = AppLinkManager.f7778c.a()) != null) {
            appLinkManagerA.d();
        }
        Context applicationContext = m().getApplicationContext();
        kotlin.jvm.internal.j.e(applicationContext, "getApplicationContext().applicationContext");
        aVar.f(applicationContext).a();
        return null;
    }

    public static final void j() {
        f8898z = true;
    }

    public static final Boolean k() {
        return p0.c();
    }

    public static final boolean l() {
        return p0.d();
    }

    public static final Context m() {
        z0.o();
        Context context = f8887o;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.j.u("applicationContext");
        return null;
    }

    public static final String n() {
        z0.o();
        String str = f8877e;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final String o() {
        z0.o();
        return f8878f;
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
        z0.o();
        com.facebook.internal.m0 m0Var = f8886n;
        if (m0Var == null) {
            kotlin.jvm.internal.j.u("cacheDir");
            m0Var = null;
        }
        return (File) m0Var.c();
    }

    public static final int t() {
        z0.o();
        return f8888p;
    }

    public static final String u() {
        z0.o();
        String str = f8881i;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public static final boolean v() {
        return p0.h();
    }

    public static final Executor w() {
        ReentrantLock reentrantLock = f8889q;
        reentrantLock.lock();
        try {
            if (f8876d == null) {
                f8876d = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            z7.m mVar = z7.m.f18844a;
            reentrantLock.unlock();
            Executor executor = f8876d;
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
        return f8896x;
    }

    public static final String y() {
        return "fb.gg";
    }

    public static final String z() {
        String str = f8874b;
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str2 = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{f8890r}, 1));
        kotlin.jvm.internal.j.e(str2, "format(format, *args)");
        y0.l0(str, str2);
        return f8890r;
    }
}
