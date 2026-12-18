package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class c1 extends x1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a1 f15088i;

    public c1(a1 a1Var) {
        this.f15088i = a1Var;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        this.f15088i.d();
    }
}
