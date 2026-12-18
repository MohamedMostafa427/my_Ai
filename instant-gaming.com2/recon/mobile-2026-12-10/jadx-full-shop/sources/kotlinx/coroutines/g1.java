package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 extends e1 {
    protected abstract Thread V0();

    protected void W0(long j10, f1.c cVar) {
        o0.f15286m.k1(j10, cVar);
    }

    protected final void X0() {
        Thread threadV0 = V0();
        if (Thread.currentThread() != threadV0) {
            c.a();
            LockSupport.unpark(threadV0);
        }
    }
}
