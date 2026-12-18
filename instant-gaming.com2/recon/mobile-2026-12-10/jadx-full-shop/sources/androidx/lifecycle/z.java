package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f3974m = new b(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final z f3975n = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3976a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3977c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f3980i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3978e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3979h = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final o f3981j = new o(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f3982k = new Runnable() { // from class: androidx.lifecycle.y
        @Override // java.lang.Runnable
        public final void run() {
            z.i(this.f3973a);
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b0.a f3983l = new d();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3984a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
            kotlin.jvm.internal.j.f(activity, "activity");
            kotlin.jvm.internal.j.f(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final n a() {
            return z.f3975n;
        }

        public final void b(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            z.f3975n.h(context);
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c extends g {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a extends g {
            final /* synthetic */ z this$0;

            a(z zVar) {
                this.this$0 = zVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                kotlin.jvm.internal.j.f(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                kotlin.jvm.internal.j.f(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.j.f(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                b0.f3876c.b(activity).e(z.this.f3983l);
            }
        }

        @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            z.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.j.f(activity, "activity");
            a.a(activity, new a(z.this));
        }

        @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.j.f(activity, "activity");
            z.this.g();
        }
    }

    private z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(z zVar) {
        zVar.j();
        zVar.k();
    }

    public static final n l() {
        return f3974m.a();
    }

    public final void d() {
        int i10 = this.f3977c - 1;
        this.f3977c = i10;
        if (i10 == 0) {
            Handler handler = this.f3980i;
            kotlin.jvm.internal.j.c(handler);
            handler.postDelayed(this.f3982k, 700L);
        }
    }

    public final void e() {
        int i10 = this.f3977c + 1;
        this.f3977c = i10;
        if (i10 == 1) {
            if (this.f3978e) {
                this.f3981j.h(Lifecycle.Event.ON_RESUME);
                this.f3978e = false;
            } else {
                Handler handler = this.f3980i;
                kotlin.jvm.internal.j.c(handler);
                handler.removeCallbacks(this.f3982k);
            }
        }
    }

    public final void f() {
        int i10 = this.f3976a + 1;
        this.f3976a = i10;
        if (i10 == 1 && this.f3979h) {
            this.f3981j.h(Lifecycle.Event.ON_START);
            this.f3979h = false;
        }
    }

    public final void g() {
        this.f3976a--;
        k();
    }

    @Override // androidx.lifecycle.n
    public Lifecycle getLifecycle() {
        return this.f3981j;
    }

    public final void h(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        this.f3980i = new Handler();
        this.f3981j.h(Lifecycle.Event.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.j.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f3977c == 0) {
            this.f3978e = true;
            this.f3981j.h(Lifecycle.Event.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f3976a == 0 && this.f3978e) {
            this.f3981j.h(Lifecycle.Event.ON_STOP);
            this.f3979h = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d implements b0.a {
        d() {
        }

        @Override // androidx.lifecycle.b0.a
        public void onResume() {
            z.this.e();
        }

        @Override // androidx.lifecycle.b0.a
        public void onStart() {
            z.this.f();
        }

        @Override // androidx.lifecycle.b0.a
        public void onCreate() {
        }
    }
}
