package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f15271a;

    public j(Future future) {
        this.f15271a = future;
    }

    @Override // kotlinx.coroutines.k
    public void a(Throwable th) {
        this.f15271a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f15271a + ']';
    }
}
