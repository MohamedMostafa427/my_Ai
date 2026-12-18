package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f15255a;

    public j(Future future) {
        this.f15255a = future;
    }

    @Override // kotlinx.coroutines.k
    public void a(Throwable th) {
        this.f15255a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f15255a + ']';
    }
}
