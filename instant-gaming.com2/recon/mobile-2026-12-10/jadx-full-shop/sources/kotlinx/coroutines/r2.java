package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class r2 extends x8.w implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f15300i;

    public r2(long j10, e8.c cVar) {
        super(cVar.getContext(), cVar);
        this.f15300i = j10;
    }

    @Override // java.lang.Runnable
    public void run() {
        I(s2.a(this.f15300i, t0.b(getContext()), this));
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.y1
    public String w0() {
        return super.w0() + "(timeMillis=" + this.f15300i + ')';
    }
}
