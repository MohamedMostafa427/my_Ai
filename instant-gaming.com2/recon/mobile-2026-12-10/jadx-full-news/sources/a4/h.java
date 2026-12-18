package a4;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.m0;
import com.facebook.internal.s;
import com.facebook.internal.w0;
import com.facebook.z;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f237a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ScheduledExecutorService f240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile ScheduledFuture f241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicInteger f243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile m f244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicBoolean f245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile WeakReference f249m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f250n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f251o;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.k.f(activity, "activity");
            m0.f8180e.b(LoggingBehavior.APP_EVENTS, h.f238b, "onActivityCreated");
            i.a();
            h.s(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            m0.f8180e.b(LoggingBehavior.APP_EVENTS, h.f238b, "onActivityDestroyed");
            h.f237a.u(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            m0.f8180e.b(LoggingBehavior.APP_EVENTS, h.f238b, "onActivityPaused");
            i.a();
            h.f237a.v(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            m0.f8180e.b(LoggingBehavior.APP_EVENTS, h.f238b, "onActivityResumed");
            i.a();
            h.y(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            kotlin.jvm.internal.k.f(activity, "activity");
            kotlin.jvm.internal.k.f(outState, "outState");
            m0.f8180e.b(LoggingBehavior.APP_EVENTS, h.f238b, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            h.f248l++;
            m0.f8180e.b(LoggingBehavior.APP_EVENTS, h.f238b, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            m0.f8180e.b(LoggingBehavior.APP_EVENTS, h.f238b, "onActivityStopped");
            h.f237a.B(activity);
            AppEventsLogger.f7308b.g();
            h.f248l--;
        }
    }

    static {
        String canonicalName = h.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f238b = canonicalName;
        f239c = Executors.newSingleThreadScheduledExecutor();
        f240d = Executors.newSingleThreadScheduledExecutor();
        f242f = new Object();
        f243g = new AtomicInteger(0);
        f245i = new AtomicBoolean(false);
    }

    private h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(long j10, String activityName, Context appContext) {
        m mVar;
        kotlin.jvm.internal.k.f(activityName, "$activityName");
        m mVar2 = f244h;
        Long lE = mVar2 != null ? mVar2.e() : null;
        if (f244h == null) {
            f244h = new m(Long.valueOf(j10), null, null, 4, null);
            String str = f246j;
            kotlin.jvm.internal.k.e(appContext, "appContext");
            n.b(activityName, null, str, appContext);
        } else if (lE != null) {
            long jLongValue = j10 - lE.longValue();
            if (jLongValue > f237a.q() * 1000) {
                n.d(activityName, f244h, f246j);
                String str2 = f246j;
                kotlin.jvm.internal.k.e(appContext, "appContext");
                n.b(activityName, null, str2, appContext);
                f244h = new m(Long.valueOf(j10), null, null, 4, null);
            } else if (jLongValue > 1000 && (mVar = f244h) != null) {
                mVar.h();
            }
        }
        m mVar3 = f244h;
        if (mVar3 != null) {
            mVar3.k(Long.valueOf(j10));
        }
        m mVar4 = f244h;
        if (mVar4 != null) {
            mVar4.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(Activity activity) {
        if (!kotlin.jvm.internal.k.a(w0.u(activity), "ProxyBillingActivity") || f251o) {
            return;
        }
        f251o = true;
        f240d.execute(new Runnable() { // from class: a4.d
            @Override // java.lang.Runnable
            public final void run() {
                h.C();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C() {
        com.facebook.appevents.iap.j.h();
    }

    public static final void D(Application application, String str) {
        kotlin.jvm.internal.k.f(application, "application");
        if (f245i.compareAndSet(false, true)) {
            FeatureManager.a(FeatureManager.Feature.CodelessEvents, new FeatureManager.a() { // from class: a4.a
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    h.E(z10);
                }
            });
            f246j = str;
            application.registerActivityLifecycleCallbacks(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(boolean z10) {
        if (z10) {
            com.facebook.appevents.codeless.a.f();
        } else {
            com.facebook.appevents.codeless.a.e();
        }
    }

    private final void n() {
        ScheduledFuture scheduledFuture;
        synchronized (f242f) {
            try {
                if (f241e != null && (scheduledFuture = f241e) != null) {
                    scheduledFuture.cancel(false);
                }
                f241e = null;
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final Activity o() {
        WeakReference weakReference;
        if (f249m == null || (weakReference = f249m) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public static final UUID p() {
        m mVar;
        if (f244h == null || (mVar = f244h) == null) {
            return null;
        }
        return mVar.d();
    }

    private final int q() {
        s sVarF = FetchedAppSettingsManager.f(z.n());
        return sVarF == null ? k.a() : sVarF.w();
    }

    public static final boolean r() {
        return f248l == 0;
    }

    public static final void s(Activity activity) {
        f239c.execute(new Runnable() { // from class: a4.f
            @Override // java.lang.Runnable
            public final void run() {
                h.t();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t() {
        if (f244h == null) {
            f244h = m.f264g.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(Activity activity) {
        com.facebook.appevents.codeless.a.j(activity);
        WeakReference weakReference = f249m;
        if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
            f249m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(Activity activity) {
        AtomicInteger atomicInteger = f243g;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
        }
        n();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strU = w0.u(activity);
        com.facebook.appevents.codeless.a.k(activity);
        f239c.execute(new Runnable() { // from class: a4.e
            @Override // java.lang.Runnable
            public final void run() {
                h.w(jCurrentTimeMillis, strU);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(final long j10, final String activityName) {
        kotlin.jvm.internal.k.f(activityName, "$activityName");
        if (f244h == null) {
            f244h = new m(Long.valueOf(j10), null, null, 4, null);
        }
        m mVar = f244h;
        if (mVar != null) {
            mVar.k(Long.valueOf(j10));
        }
        if (f243g.get() <= 0) {
            Runnable runnable = new Runnable() { // from class: a4.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.x(j10, activityName);
                }
            };
            synchronized (f242f) {
                f241e = f239c.schedule(runnable, f237a.q(), TimeUnit.SECONDS);
                z7.m mVar2 = z7.m.f18828a;
            }
        }
        long j11 = f247k;
        j.i(activityName, j11 > 0 ? (j10 - j11) / ((long) 1000) : 0L);
        m mVar3 = f244h;
        if (mVar3 != null) {
            mVar3.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(long j10, String activityName) {
        kotlin.jvm.internal.k.f(activityName, "$activityName");
        if (f244h == null) {
            f244h = new m(Long.valueOf(j10), null, null, 4, null);
        }
        if (f243g.get() <= 0) {
            n.d(activityName, f244h, f246j);
            m.f264g.a();
            f244h = null;
        }
        synchronized (f242f) {
            f241e = null;
            z7.m mVar = z7.m.f18828a;
        }
    }

    public static final void y(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        f249m = new WeakReference(activity);
        f243g.incrementAndGet();
        f237a.n();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        f247k = jCurrentTimeMillis;
        final String strU = w0.u(activity);
        if (kotlin.jvm.internal.k.a(strU, "ProxyBillingActivity")) {
            f251o = false;
        }
        com.facebook.appevents.codeless.a.l(activity);
        s3.b.d(activity);
        e4.e.h(activity);
        if (kotlin.jvm.internal.k.a(f250n, "ProxyBillingActivity") && !kotlin.jvm.internal.k.a(strU, "ProxyBillingActivity") && !f251o) {
            f251o = true;
            f240d.execute(new Runnable() { // from class: a4.b
                @Override // java.lang.Runnable
                public final void run() {
                    h.z();
                }
            });
        }
        final Context applicationContext = activity.getApplicationContext();
        f239c.execute(new Runnable() { // from class: a4.c
            @Override // java.lang.Runnable
            public final void run() {
                h.A(jCurrentTimeMillis, strU, applicationContext);
            }
        });
        f250n = strU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z() {
        com.facebook.appevents.iap.j.h();
    }
}
