package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class r2 extends x8.w implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f15284i;

    public r2(long j10, e8.c cVar) {
        super(cVar.getContext(), cVar);
        this.f15284i = j10;
    }

    @Override // java.lang.Runnable
    public void run() {
        I(s2.a(this.f15284i, t0.b(getContext()), this));
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.y1
    public String w0() {
        return super.w0() + "(timeMillis=" + this.f15284i + ')';
    }
}
