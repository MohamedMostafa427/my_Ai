package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class i2 extends x1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n f15247i;

    public i2(n nVar) {
        this.f15247i = nVar;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        Object objG0 = v().g0();
        if (objG0 instanceof a0) {
            n nVar = this.f15247i;
            Result.a aVar = Result.f14927a;
            nVar.resumeWith(Result.b(kotlin.d.a(((a0) objG0).f15068a)));
        } else {
            n nVar2 = this.f15247i;
            Result.a aVar2 = Result.f14927a;
            nVar2.resumeWith(Result.b(z1.h(objG0)));
        }
    }
}
