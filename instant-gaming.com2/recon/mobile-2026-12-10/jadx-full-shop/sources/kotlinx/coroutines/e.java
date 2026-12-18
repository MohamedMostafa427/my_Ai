package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class e extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Thread f15153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e1 f15154i;

    public e(kotlin.coroutines.d dVar, Thread thread, e1 e1Var) {
        super(dVar, true, true);
        this.f15153h = thread;
        this.f15154i = e1Var;
    }

    @Override // kotlinx.coroutines.y1
    protected void D(Object obj) {
        if (kotlin.jvm.internal.j.a(Thread.currentThread(), this.f15153h)) {
            return;
        }
        Thread thread = this.f15153h;
        c.a();
        LockSupport.unpark(thread);
    }

    public final Object V0() throws Throwable {
        c.a();
        try {
            e1 e1Var = this.f15154i;
            if (e1Var != null) {
                e1.P0(e1Var, false, 1, null);
            }
            while (true) {
                try {
                    e1 e1Var2 = this.f15154i;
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
                    e1 e1Var3 = this.f15154i;
                    if (e1Var3 != null) {
                        e1.K0(e1Var3, false, 1, null);
                    }
                    throw th;
                }
            }
            e1 e1Var4 = this.f15154i;
            if (e1Var4 != null) {
                e1.K0(e1Var4, false, 1, null);
            }
            c.a();
            Object objH = z1.h(g0());
            a0 a0Var = objH instanceof a0 ? (a0) objH : null;
            if (a0Var == null) {
                return objH;
            }
            throw a0Var.f15084a;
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
