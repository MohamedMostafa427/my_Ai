package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 extends x8.w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15344i = AtomicIntegerFieldUpdater.newUpdater(u0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public u0(kotlin.coroutines.d dVar, e8.c cVar) {
        super(dVar, cVar);
    }

    private final boolean Y0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15344i;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f15344i.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean Z0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15344i;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f15344i.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // x8.w, kotlinx.coroutines.y1
    protected void D(Object obj) {
        R0(obj);
    }

    @Override // x8.w, kotlinx.coroutines.a
    protected void R0(Object obj) {
        if (Y0()) {
            return;
        }
        x8.i.b(kotlin.coroutines.intrinsics.a.d(this.f18584h), b0.a(obj, this.f18584h));
    }

    public final Object W0() {
        if (Z0()) {
            return kotlin.coroutines.intrinsics.a.f();
        }
        Object objH = z1.h(g0());
        if (objH instanceof a0) {
            throw ((a0) objH).f15068a;
        }
        return objH;
    }
}
