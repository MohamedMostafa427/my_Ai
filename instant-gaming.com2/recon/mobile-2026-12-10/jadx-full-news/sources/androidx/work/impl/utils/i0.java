package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class i0 implements o2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f5830c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f5831e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f5829a = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Object f5832h = new Object();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0 f5833a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Runnable f5834c;

        a(i0 i0Var, Runnable runnable) {
            this.f5833a = i0Var;
            this.f5834c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5834c.run();
                synchronized (this.f5833a.f5832h) {
                    this.f5833a.a();
                }
            } catch (Throwable th) {
                synchronized (this.f5833a.f5832h) {
                    this.f5833a.a();
                    throw th;
                }
            }
        }
    }

    public i0(Executor executor) {
        this.f5830c = executor;
    }

    void a() {
        Runnable runnable = (Runnable) this.f5829a.poll();
        this.f5831e = runnable;
        if (runnable != null) {
            this.f5830c.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f5832h) {
            try {
                this.f5829a.add(new a(this, runnable));
                if (this.f5831e == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
