package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class f2715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f2716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f2717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f2718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f2719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f2720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f2721g = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0031d f2722a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f2723c;

        a(C0031d c0031d, Object obj) {
            this.f2722a = c0031d;
            this.f2723c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2722a.f2728a = this.f2723c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f2724a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C0031d f2725c;

        b(Application application, C0031d c0031d) {
            this.f2724a = application;
            this.f2725c = c0031d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2724a.unregisterActivityLifecycleCallbacks(this.f2725c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f2726a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f2727c;

        c(Object obj, Object obj2) {
            this.f2726a = obj;
            this.f2727c = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f2718d;
                if (method != null) {
                    method.invoke(this.f2726a, this.f2727c, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f2719e.invoke(this.f2726a, this.f2727c, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable unused) {
            }
        }
    }

    static {
        Class clsA = a();
        f2715a = clsA;
        f2716b = b();
        f2717c = f();
        f2718d = d(clsA);
        f2719e = c(clsA);
        f2720f = e(clsA);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        return Build.VERSION.SDK_INT == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f2717c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f2721g.postAtFrontOfQueue(new c(f2716b.get(activity), obj2));
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f2720f == null) {
            return false;
        }
        if (f2719e == null && f2718d == null) {
            return false;
        }
        try {
            Object obj2 = f2717c.get(activity);
            if (obj2 == null || (obj = f2716b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0031d c0031d = new C0031d(activity);
            application.registerActivityLifecycleCallbacks(c0031d);
            f2721g.post(new a(c0031d, obj2));
            try {
                if (g()) {
                    Method method = f2720f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f2721g.post(new b(application, c0031d));
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0031d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f2728a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Activity f2729c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f2730e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f2731h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f2732i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f2733j = false;

        C0031d(Activity activity) {
            this.f2729c = activity;
            this.f2730e = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f2729c == activity) {
                this.f2729c = null;
                this.f2732i = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f2732i || this.f2733j || this.f2731h || !d.h(this.f2728a, this.f2730e, activity)) {
                return;
            }
            this.f2733j = true;
            this.f2728a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f2729c == activity) {
                this.f2731h = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
