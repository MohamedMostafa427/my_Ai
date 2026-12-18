package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15278c = AtomicIntegerFieldUpdater.newUpdater(q.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public q(e8.c cVar, Throwable th, boolean z10) {
        if (th == null) {
            th = new CancellationException("Continuation " + cVar + " was cancelled normally");
        }
        super(th, z10);
    }

    public final boolean e() {
        return f15278c.compareAndSet(this, 0, 1);
    }
}
