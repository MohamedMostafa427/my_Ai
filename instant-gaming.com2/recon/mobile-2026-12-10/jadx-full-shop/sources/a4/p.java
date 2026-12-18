package a4;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.internal.FeatureManager;
import com.facebook.z;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f272a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f273b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReference f274c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile WeakReference f275d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.j.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            p.f272a.d(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            p.f272a.e(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            kotlin.jvm.internal.j.f(activity, "activity");
            kotlin.jvm.internal.j.f(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
        }
    }

    private p() {
    }

    public static final void a() {
        if (m4.a.c(p.class)) {
            return;
        }
        try {
            f275d = null;
            f274c.set(null);
        } catch (Throwable th) {
            m4.a.b(th, p.class);
        }
    }

    public static final String b() {
        if (m4.a.c(p.class)) {
            return null;
        }
        try {
            if (c()) {
                return (String) f274c.get();
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, p.class);
            return null;
        }
    }

    public static final boolean c() {
        if (m4.a.c(p.class)) {
            return false;
        }
        try {
            return z.r() && FeatureManager.g(FeatureManager.Feature.MetadataBasic);
        } catch (Throwable th) {
            m4.a.b(th, p.class);
            return false;
        }
    }

    public static final void f(Application application) {
        if (m4.a.c(p.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(application, "application");
            if (f273b.compareAndSet(false, true)) {
                application.registerActivityLifecycleCallbacks(new a());
            }
        } catch (Throwable th) {
            m4.a.b(th, p.class);
        }
    }

    public final void d(Activity activity) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(activity, "activity");
            WeakReference weakReference = f275d;
            if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
                a();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void e(Activity activity) {
        String string;
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(activity, "activity");
            if (!z.r()) {
                a();
                return;
            }
            f275d = new WeakReference(activity);
            AtomicReference atomicReference = f274c;
            CharSequence title = activity.getTitle();
            String str = null;
            if (title != null && (string = title.toString()) != null && string.length() > 0) {
                str = string;
            }
            atomicReference.set(str);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
