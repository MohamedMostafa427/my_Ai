package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class z0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f15390a;

    public z0(Future future) {
        this.f15390a = future;
    }

    @Override // kotlinx.coroutines.a1
    public void d() {
        this.f15390a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f15390a + ']';
    }
}
