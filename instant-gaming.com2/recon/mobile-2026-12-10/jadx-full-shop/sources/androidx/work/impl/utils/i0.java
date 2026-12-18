package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class i0 implements o2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f5825c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f5826e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f5824a = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Object f5827h = new Object();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0 f5828a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Runnable f5829c;

        a(i0 i0Var, Runnable runnable) {
            this.f5828a = i0Var;
            this.f5829c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5829c.run();
                synchronized (this.f5828a.f5827h) {
                    this.f5828a.a();
                }
            } catch (Throwable th) {
                synchronized (this.f5828a.f5827h) {
                    this.f5828a.a();
                    throw th;
                }
            }
        }
    }

    public i0(Executor executor) {
        this.f5825c = executor;
    }

    void a() {
        Runnable runnable = (Runnable) this.f5824a.poll();
        this.f5826e = runnable;
        if (runnable != null) {
            this.f5825c.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f5827h) {
            try {
                this.f5824a.add(new a(this, runnable));
                if (this.f5826e == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
