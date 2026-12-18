package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class t extends x1 implements s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f15357i;

    public t(u uVar) {
        this.f15357i = uVar;
    }

    @Override // kotlinx.coroutines.s
    public boolean a(Throwable th) {
        return v().O(th);
    }

    @Override // kotlinx.coroutines.s
    public u1 getParent() {
        return v();
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return true;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        this.f15357i.x(v());
    }
}
