package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends f1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final o0 f15286m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f15287n;

    static {
        Long l10;
        o0 o0Var = new o0();
        f15286m = o0Var;
        e1.P0(o0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f15287n = timeUnit.toNanos(l10.longValue());
    }

    private o0() {
    }

    private final synchronized void p1() {
        if (s1()) {
            debugStatus = 3;
            j1();
            kotlin.jvm.internal.j.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread q1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f15286m.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean r1() {
        return debugStatus == 4;
    }

    private final boolean s1() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean t1() {
        if (s1()) {
            return false;
        }
        debugStatus = 1;
        kotlin.jvm.internal.j.d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void u1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.f1, kotlinx.coroutines.s0
    public a1 J(long j10, Runnable runnable, kotlin.coroutines.d dVar) {
        return m1(j10, runnable);
    }

    @Override // kotlinx.coroutines.g1
    protected Thread V0() {
        Thread thread = _thread;
        return thread == null ? q1() : thread;
    }

    @Override // kotlinx.coroutines.g1
    protected void W0(long j10, f1.c cVar) {
        u1();
    }

    @Override // kotlinx.coroutines.f1
    public void b1(Runnable runnable) {
        if (r1()) {
            u1();
        }
        super.b1(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zH1;
        p2.f15292a.d(this);
        c.a();
        try {
            if (!t1()) {
                if (zH1) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jS0 = S0();
                if (jS0 == Long.MAX_VALUE) {
                    c.a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f15287n + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        if (zH1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jS0 = r8.g.e(jS0, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jS0 > 0) {
                    if (s1()) {
                        if (zH1) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        c.a();
                        LockSupport.parkNanos(this, jS0);
                    }
                }
            }
        } finally {
            _thread = null;
            p1();
            c.a();
            if (!h1()) {
                V0();
            }
        }
    }

    @Override // kotlinx.coroutines.f1, kotlinx.coroutines.e1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        return "DefaultExecutor";
    }
}
