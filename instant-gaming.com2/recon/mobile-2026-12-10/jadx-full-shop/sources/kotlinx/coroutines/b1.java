package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class b1 implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a1 f15086a;

    public b1(a1 a1Var) {
        this.f15086a = a1Var;
    }

    @Override // kotlinx.coroutines.k
    public void a(Throwable th) {
        this.f15086a.d();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f15086a + ']';
    }
}
