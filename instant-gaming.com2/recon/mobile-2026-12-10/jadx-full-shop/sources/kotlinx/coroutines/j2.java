package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class j2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f15272a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f15273c;

    public j2(h0 h0Var, l lVar) {
        this.f15272a = h0Var;
        this.f15273c = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f15273c.m(this.f15272a, z7.m.f18844a);
    }
}
