package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 extends e1 {
    protected abstract Thread V0();

    protected void W0(long j10, f1.c cVar) {
        o0.f15270m.k1(j10, cVar);
    }

    protected final void X0() {
        Thread threadV0 = V0();
        if (Thread.currentThread() != threadV0) {
            c.a();
            LockSupport.unpark(threadV0);
        }
    }
}
