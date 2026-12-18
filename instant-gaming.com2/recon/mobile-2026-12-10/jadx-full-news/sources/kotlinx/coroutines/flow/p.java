package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends kotlinx.coroutines.flow.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f15236a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e8.c f15237b;

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(SharedFlowImpl sharedFlowImpl) {
        if (this.f15236a >= 0) {
            return false;
        }
        this.f15236a = sharedFlowImpl.V();
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e8.c[] b(SharedFlowImpl sharedFlowImpl) {
        long j10 = this.f15236a;
        this.f15236a = -1L;
        this.f15237b = null;
        return sharedFlowImpl.U(j10);
    }
}
