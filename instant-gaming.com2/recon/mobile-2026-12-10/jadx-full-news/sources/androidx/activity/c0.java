package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.a f455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f461h;

    public c0(Executor executor, m8.a reportFullyDrawn) {
        kotlin.jvm.internal.k.f(executor, "executor");
        kotlin.jvm.internal.k.f(reportFullyDrawn, "reportFullyDrawn");
        this.f454a = executor;
        this.f455b = reportFullyDrawn;
        this.f456c = new Object();
        this.f460g = new ArrayList();
        this.f461h = new Runnable() { // from class: androidx.activity.b0
            @Override // java.lang.Runnable
            public final void run() {
                c0.d(this.f453a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c0 c0Var) {
        synchronized (c0Var.f456c) {
            try {
                c0Var.f458e = false;
                if (c0Var.f457d == 0 && !c0Var.f459f) {
                    c0Var.f455b.invoke();
                    c0Var.b();
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f456c) {
            try {
                this.f459f = true;
                Iterator it = this.f460g.iterator();
                while (it.hasNext()) {
                    ((m8.a) it.next()).invoke();
                }
                this.f460g.clear();
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z10;
        synchronized (this.f456c) {
            z10 = this.f459f;
        }
        return z10;
    }
}
