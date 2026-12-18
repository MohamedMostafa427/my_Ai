package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class t1 extends x1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m8.l f15358i;

    public t1(m8.l lVar) {
        this.f15358i = lVar;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        this.f15358i.invoke(th);
    }
}
