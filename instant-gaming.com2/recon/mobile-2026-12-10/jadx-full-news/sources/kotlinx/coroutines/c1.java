package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class c1 extends x1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a1 f15072i;

    public c1(a1 a1Var) {
        this.f15072i = a1Var;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        this.f15072i.d();
    }
}
