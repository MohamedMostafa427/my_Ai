package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class r extends x1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f15282i;

    public r(n nVar) {
        this.f15282i = nVar;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return true;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        n nVar = this.f15282i;
        nVar.M(nVar.v(v()));
    }
}
