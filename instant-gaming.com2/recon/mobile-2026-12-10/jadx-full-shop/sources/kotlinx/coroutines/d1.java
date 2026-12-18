package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class d1 implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15152a;

    public d1(boolean z10) {
        this.f15152a = z10;
    }

    @Override // kotlinx.coroutines.q1
    public boolean b() {
        return this.f15152a;
    }

    @Override // kotlinx.coroutines.q1
    public d2 c() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(b() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
