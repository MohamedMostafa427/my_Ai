package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends f1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Thread f15143m;

    public f(Thread thread) {
        this.f15143m = thread;
    }

    @Override // kotlinx.coroutines.g1
    protected Thread V0() {
        return this.f15143m;
    }
}
