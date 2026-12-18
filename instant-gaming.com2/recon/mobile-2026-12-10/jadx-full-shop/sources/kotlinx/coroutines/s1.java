package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class s1 extends x1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15301j = AtomicIntegerFieldUpdater.newUpdater(s1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m8.l f15302i;

    public s1(m8.l lVar) {
        this.f15302i = lVar;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return true;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        if (f15301j.compareAndSet(this, 0, 1)) {
            this.f15302i.invoke(th);
        }
    }
}
