package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class r extends x1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f15298i;

    public r(n nVar) {
        this.f15298i = nVar;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return true;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        n nVar = this.f15298i;
        nVar.M(nVar.v(v()));
    }
}
