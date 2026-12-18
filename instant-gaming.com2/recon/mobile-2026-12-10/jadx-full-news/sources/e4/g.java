package e4;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f13096h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map f13097i = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f13098a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f13099c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f13100e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity) {
            k.f(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapB = g.b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object gVar = mapB.get(numValueOf);
            if (gVar == null) {
                gVar = new g(activity, null);
                mapB.put(numValueOf, gVar);
            }
            g.c((g) gVar);
        }

        public final void b(Activity activity) {
            k.f(activity, "activity");
            g gVar = (g) g.b().remove(Integer.valueOf(activity.hashCode()));
            if (gVar != null) {
                g.d(gVar);
            }
        }

        private a() {
        }
    }

    public /* synthetic */ g(Activity activity, kotlin.jvm.internal.f fVar) {
        this(activity);
    }

    public static final /* synthetic */ Map b() {
        if (m4.a.c(g.class)) {
            return null;
        }
        try {
            return f13097i;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ void c(g gVar) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            gVar.g();
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void d(g gVar) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            gVar.h();
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    private final void e() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Runnable runnable = new Runnable() { // from class: e4.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.f(this.f13095a);
                }
            };
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.f13099c.post(runnable);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(g this$0) {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            k.f(this$0, "this$0");
            try {
                View viewD = a4.i.d((Activity) this$0.f13098a.get());
                Activity activity = (Activity) this$0.f13098a.get();
                if (viewD != null && activity != null) {
                    for (View view : c.a(viewD)) {
                        if (!u3.b.g(view)) {
                            String strD = c.d(view);
                            if (strD.length() > 0 && strD.length() <= 300) {
                                j.a aVar = j.f13107i;
                                String localClassName = activity.getLocalClassName();
                                k.e(localClassName, "activity.localClassName");
                                aVar.d(view, viewD, localClassName);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    private final void g() {
        View viewD;
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (!this.f13100e.getAndSet(true) && (viewD = a4.i.d((Activity) this.f13098a.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewD.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    e();
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void h() {
        View viewD;
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (this.f13100e.getAndSet(false) && (viewD = a4.i.d((Activity) this.f13098a.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewD.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            e();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private g(Activity activity) {
        this.f13098a = new WeakReference(activity);
        this.f13099c = new Handler(Looper.getMainLooper());
        this.f13100e = new AtomicBoolean(false);
    }
}
