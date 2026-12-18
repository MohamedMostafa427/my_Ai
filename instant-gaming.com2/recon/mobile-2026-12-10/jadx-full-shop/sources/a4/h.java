package a4;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.n0;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f232a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ScheduledExecutorService f235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile ScheduledFuture f236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicInteger f238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile m f239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicBoolean f240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f242k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f243l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile WeakReference f244m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f245n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f246o;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.j.f(activity, "activity");
            n0.f8195e.b(LoggingBehavior.APP_EVENTS, h.f233b, "onActivityCreated");
            i.a();
            h.s(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            n0.f8195e.b(LoggingBehavior.APP_EVENTS, h.f233b, "onActivityDestroyed");
            h.f232a.u(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            n0.f8195e.b(LoggingBehavior.APP_EVENTS, h.f233b, "onActivityPaused");
            i.a();
            h.f232a.v(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            n0.f8195e.b(LoggingBehavior.APP_EVENTS, h.f233b, "onActivityResumed");
            i.a();
            h.y(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            kotlin.jvm.internal.j.f(activity, "activity");
            kotlin.jvm.internal.j.f(outState, "outState");
            n0.f8195e.b(LoggingBehavior.APP_EVENTS, h.f233b, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            h.f243l++;
            n0.f8195e.b(LoggingBehavior.APP_EVENTS, h.f233b, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            n0.f8195e.b(LoggingBehavior.APP_EVENTS, h.f233b, "onActivityStopped");
            h.f232a.B(activity);
            AppEventsLogger.f7321b.g();
            h.f243l--;
        }
    }

    static {
        String canonicalName = h.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f233b = canonicalName;
        f234c = Executors.newSingleThreadScheduledExecutor();
        f235d = Executors.newSingleThreadScheduledExecutor();
        f237f = new Object();
        f238g = new AtomicInteger(0);
        f240i = new AtomicBoolean(false);
    }

    private h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(long j10, String activityName) {
        m mVar;
        kotlin.jvm.internal.j.f(activityName, "$activityName");
        m mVar2 = f239h;
        Long lE = mVar2 != null ? mVar2.e() : null;
        if (f239h == null) {
            f239h = new m(Long.valueOf(j10), null, null, 4, null);
            n.b(activityName, null, f241j);
        } else if (lE != null) {
            long jLongValue = j10 - lE.longValue();
            if (jLongValue > f232a.q() * 1000) {
                n.d(activityName, f239h, f241j);
                n.b(activityName, null, f241j);
                f239h = new m(Long.valueOf(j10), null, null, 4, null);
            } else if (jLongValue > 1000 && (mVar = f239h) != null) {
                mVar.h();
            }
        }
        m mVar3 = f239h;
        if (mVar3 != null) {
            mVar3.k(Long.valueOf(j10));
        }
        m mVar4 = f239h;
        if (mVar4 != null) {
            mVar4.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(Activity activity) {
        if (!kotlin.jvm.internal.j.a(y0.u(activity), "ProxyBillingActivity") || f246o) {
            return;
        }
        f246o = true;
        f235d.execute(new Runnable() { // from class: a4.d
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
        kotlin.jvm.internal.j.f(application, "application");
        if (f240i.compareAndSet(false, true)) {
            FeatureManager.a(FeatureManager.Feature.CodelessEvents, new FeatureManager.a() { // from class: a4.a
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    h.E(z10);
                }
            });
            f241j = str;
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
        synchronized (f237f) {
            try {
                if (f236e != null && (scheduledFuture = f236e) != null) {
                    scheduledFuture.cancel(false);
                }
                f236e = null;
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final Activity o() {
        WeakReference weakReference;
        if (f244m == null || (weakReference = f244m) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public static final UUID p() {
        m mVar;
        if (f239h == null || (mVar = f239h) == null) {
            return null;
        }
        return mVar.d();
    }

    private final int q() {
        s sVarF = FetchedAppSettingsManager.f(z.n());
        return sVarF == null ? k.a() : sVarF.w();
    }

    public static final boolean r() {
        return f243l == 0;
    }

    public static final void s(Activity activity) {
        f234c.execute(new Runnable() { // from class: a4.f
            @Override // java.lang.Runnable
            public final void run() {
                h.t();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t() {
        if (f239h == null) {
            f239h = m.f259g.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(Activity activity) {
        com.facebook.appevents.codeless.a.j(activity);
        WeakReference weakReference = f244m;
        if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
            f244m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(Activity activity) {
        AtomicInteger atomicInteger = f238g;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
        }
        n();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strU = y0.u(activity);
        com.facebook.appevents.codeless.a.k(activity);
        f234c.execute(new Runnable() { // from class: a4.e
            @Override // java.lang.Runnable
            public final void run() {
                h.w(jCurrentTimeMillis, strU);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(final long j10, final String activityName) {
        kotlin.jvm.internal.j.f(activityName, "$activityName");
        if (f239h == null) {
            f239h = new m(Long.valueOf(j10), null, null, 4, null);
        }
        m mVar = f239h;
        if (mVar != null) {
            mVar.k(Long.valueOf(j10));
        }
        if (f238g.get() <= 0) {
            Runnable runnable = new Runnable() { // from class: a4.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.x(j10, activityName);
                }
            };
            synchronized (f237f) {
                f236e = f234c.schedule(runnable, f232a.q(), TimeUnit.SECONDS);
                z7.m mVar2 = z7.m.f18844a;
            }
        }
        long j11 = f242k;
        j.k(activityName, j11 > 0 ? (j10 - j11) / ((long) 1000) : 0L);
        m mVar3 = f239h;
        if (mVar3 != null) {
            mVar3.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(long j10, String activityName) {
        kotlin.jvm.internal.j.f(activityName, "$activityName");
        if (f239h == null) {
            f239h = new m(Long.valueOf(j10), null, null, 4, null);
        }
        if (f238g.get() <= 0) {
            n.d(activityName, f239h, f241j);
            m.f259g.a();
            f239h = null;
        }
        synchronized (f237f) {
            f236e = null;
            z7.m mVar = z7.m.f18844a;
        }
    }

    public static final void y(Activity activity) {
        kotlin.jvm.internal.j.f(activity, "activity");
        f244m = new WeakReference(activity);
        f238g.incrementAndGet();
        f232a.n();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        f242k = jCurrentTimeMillis;
        final String strU = y0.u(activity);
        if (kotlin.jvm.internal.j.a(strU, "ProxyBillingActivity")) {
            f246o = false;
        }
        com.facebook.appevents.codeless.a.l(activity);
        s3.b.d(activity);
        e4.e.h(activity);
        if (kotlin.jvm.internal.j.a(f245n, "ProxyBillingActivity") && !kotlin.jvm.internal.j.a(strU, "ProxyBillingActivity") && !f246o) {
            f246o = true;
            f235d.execute(new Runnable() { // from class: a4.b
                @Override // java.lang.Runnable
                public final void run() {
                    h.z();
                }
            });
        }
        f234c.execute(new Runnable() { // from class: a4.c
            @Override // java.lang.Runnable
            public final void run() {
                h.A(jCurrentTimeMillis, strU);
            }
        });
        f245n = strU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z() {
        com.facebook.appevents.iap.j.h();
    }
}
