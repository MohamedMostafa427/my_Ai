package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class t1 extends x1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m8.l f15342i;

    public t1(m8.l lVar) {
        this.f15342i = lVar;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        this.f15342i.invoke(th);
    }
}
