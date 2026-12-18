package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class j2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f15256a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f15257c;

    public j2(h0 h0Var, l lVar) {
        this.f15256a = h0Var;
        this.f15257c = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f15257c.m(this.f15256a, z7.m.f18828a);
    }
}
