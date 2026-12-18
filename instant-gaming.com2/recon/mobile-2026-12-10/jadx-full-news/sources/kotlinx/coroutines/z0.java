package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class z0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f15374a;

    public z0(Future future) {
        this.f15374a = future;
    }

    @Override // kotlinx.coroutines.a1
    public void d() {
        this.f15374a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f15374a + ']';
    }
}
