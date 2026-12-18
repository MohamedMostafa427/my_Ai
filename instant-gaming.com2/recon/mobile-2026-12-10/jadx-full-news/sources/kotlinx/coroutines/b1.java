package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class b1 implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a1 f15070a;

    public b1(a1 a1Var) {
        this.f15070a = a1Var;
    }

    @Override // kotlinx.coroutines.k
    public void a(Throwable th) {
        this.f15070a.d();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f15070a + ']';
    }
}
