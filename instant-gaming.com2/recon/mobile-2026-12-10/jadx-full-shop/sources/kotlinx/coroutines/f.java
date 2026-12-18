package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends f1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Thread f15159m;

    public f(Thread thread) {
        this.f15159m = thread;
    }

    @Override // kotlinx.coroutines.g1
    protected Thread V0() {
        return this.f15159m;
    }
}
