package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class e extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Thread f15137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e1 f15138i;

    public e(kotlin.coroutines.d dVar, Thread thread, e1 e1Var) {
        super(dVar, true, true);
        this.f15137h = thread;
        this.f15138i = e1Var;
    }

    @Override // kotlinx.coroutines.y1
    protected void D(Object obj) {
        if (kotlin.jvm.internal.k.a(Thread.currentThread(), this.f15137h)) {
            return;
        }
        Thread thread = this.f15137h;
        c.a();
        LockSupport.unpark(thread);
    }

    public final Object V0() throws Throwable {
        c.a();
        try {
            e1 e1Var = this.f15138i;
            if (e1Var != null) {
                e1.P0(e1Var, false, 1, null);
            }
            while (true) {
                try {
                    e1 e1Var2 = this.f15138i;
                    long jS0 = e1Var2 != null ? e1Var2.S0() : Long.MAX_VALUE;
                    if (i0()) {
                        break;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jS0);
                    if (Thread.interrupted()) {
                        I(new InterruptedException());
                    }
                } catch (Throwable th) {
                    e1 e1Var3 = this.f15138i;
                    if (e1Var3 != null) {
                        e1.K0(e1Var3, false, 1, null);
                    }
                    throw th;
                }
            }
            e1 e1Var4 = this.f15138i;
            if (e1Var4 != null) {
                e1.K0(e1Var4, false, 1, null);
            }
            c.a();
            Object objH = z1.h(g0());
            a0 a0Var = objH instanceof a0 ? (a0) objH : null;
            if (a0Var == null) {
                return objH;
            }
            throw a0Var.f15068a;
        } catch (Throwable th2) {
            c.a();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.y1
    protected boolean p0() {
        return true;
    }
}
