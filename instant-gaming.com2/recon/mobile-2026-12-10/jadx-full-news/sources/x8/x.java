package x8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.g2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x extends c implements g2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18585d = AtomicIntegerFieldUpdater.newUpdater(x.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18586c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public x(long j10, x xVar, int i10) {
        super(xVar);
        this.f18586c = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    @Override // x8.c
    public boolean k() {
        return f18585d.get(this) == r() && !l();
    }

    public final boolean p() {
        return f18585d.addAndGet(this, -65536) == r() && !l();
    }

    public abstract int r();

    public abstract void s(int i10, Throwable th, kotlin.coroutines.d dVar);

    public final void t() {
        if (f18585d.incrementAndGet(this) == r()) {
            n();
        }
    }

    public final boolean u() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f18585d;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == r() && !l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }
}
