package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.a f450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f456h;

    public c0(Executor executor, m8.a reportFullyDrawn) {
        kotlin.jvm.internal.j.f(executor, "executor");
        kotlin.jvm.internal.j.f(reportFullyDrawn, "reportFullyDrawn");
        this.f449a = executor;
        this.f450b = reportFullyDrawn;
        this.f451c = new Object();
        this.f455g = new ArrayList();
        this.f456h = new Runnable() { // from class: androidx.activity.b0
            @Override // java.lang.Runnable
            public final void run() {
                c0.d(this.f448a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c0 c0Var) {
        synchronized (c0Var.f451c) {
            try {
                c0Var.f453e = false;
                if (c0Var.f452d == 0 && !c0Var.f454f) {
                    c0Var.f450b.invoke();
                    c0Var.b();
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f451c) {
            try {
                this.f454f = true;
                Iterator it = this.f455g.iterator();
                while (it.hasNext()) {
                    ((m8.a) it.next()).invoke();
                }
                this.f455g.clear();
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z10;
        synchronized (this.f451c) {
            z10 = this.f454f;
        }
        return z10;
    }
}
