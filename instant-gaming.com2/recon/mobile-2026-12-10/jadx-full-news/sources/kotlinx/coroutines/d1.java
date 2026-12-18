package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class d1 implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15136a;

    public d1(boolean z10) {
        this.f15136a = z10;
    }

    @Override // kotlinx.coroutines.q1
    public boolean b() {
        return this.f15136a;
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
