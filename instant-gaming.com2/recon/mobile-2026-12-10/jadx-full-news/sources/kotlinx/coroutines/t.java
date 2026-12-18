package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class t extends x1 implements s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f15341i;

    public t(u uVar) {
        this.f15341i = uVar;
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
        this.f15341i.x(v());
    }
}
