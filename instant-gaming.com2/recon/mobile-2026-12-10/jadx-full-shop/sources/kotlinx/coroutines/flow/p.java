package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends kotlinx.coroutines.flow.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f15252a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e8.c f15253b;

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(SharedFlowImpl sharedFlowImpl) {
        if (this.f15252a >= 0) {
            return false;
        }
        this.f15252a = sharedFlowImpl.V();
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e8.c[] b(SharedFlowImpl sharedFlowImpl) {
        long j10 = this.f15252a;
        this.f15252a = -1L;
        this.f15253b = null;
        return sharedFlowImpl.U(j10);
    }
}
