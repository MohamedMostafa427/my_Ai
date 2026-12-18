package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class i2 extends x1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n f15263i;

    public i2(n nVar) {
        this.f15263i = nVar;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        Object objG0 = v().g0();
        if (objG0 instanceof a0) {
            n nVar = this.f15263i;
            Result.a aVar = Result.f14944a;
            nVar.resumeWith(Result.b(kotlin.d.a(((a0) objG0).f15084a)));
        } else {
            n nVar2 = this.f15263i;
            Result.a aVar2 = Result.f14944a;
            nVar2.resumeWith(Result.b(z1.h(objG0)));
        }
    }
}
