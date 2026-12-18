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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class f2710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f2711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f2712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f2713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f2714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f2715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f2716g = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0031d f2717a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f2718c;

        a(C0031d c0031d, Object obj) {
            this.f2717a = c0031d;
            this.f2718c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2717a.f2723a = this.f2718c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f2719a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C0031d f2720c;

        b(Application application, C0031d c0031d) {
            this.f2719a = application;
            this.f2720c = c0031d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2719a.unregisterActivityLifecycleCallbacks(this.f2720c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f2721a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f2722c;

        c(Object obj, Object obj2) {
            this.f2721a = obj;
            this.f2722c = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f2713d;
                if (method != null) {
                    method.invoke(this.f2721a, this.f2722c, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f2714e.invoke(this.f2721a, this.f2722c, Boolean.FALSE);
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
        f2710a = clsA;
        f2711b = b();
        f2712c = f();
        f2713d = d(clsA);
        f2714e = c(clsA);
        f2715f = e(clsA);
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
            Object obj2 = f2712c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f2716g.postAtFrontOfQueue(new c(f2711b.get(activity), obj2));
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
        if (g() && f2715f == null) {
            return false;
        }
        if (f2714e == null && f2713d == null) {
            return false;
        }
        try {
            Object obj2 = f2712c.get(activity);
            if (obj2 == null || (obj = f2711b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0031d c0031d = new C0031d(activity);
            application.registerActivityLifecycleCallbacks(c0031d);
            f2716g.post(new a(c0031d, obj2));
            try {
                if (g()) {
                    Method method = f2715f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f2716g.post(new b(application, c0031d));
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0031d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f2723a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Activity f2724c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f2725e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f2726h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f2727i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f2728j = false;

        C0031d(Activity activity) {
            this.f2724c = activity;
            this.f2725e = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f2724c == activity) {
                this.f2724c = null;
                this.f2727i = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f2727i || this.f2728j || this.f2726h || !d.h(this.f2723a, this.f2725e, activity)) {
                return;
            }
            this.f2728j = true;
            this.f2723a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f2724c == activity) {
                this.f2726h = true;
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
