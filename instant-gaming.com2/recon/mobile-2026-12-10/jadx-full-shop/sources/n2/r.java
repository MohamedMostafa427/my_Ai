package n2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15791c;

    public r(String workSpecId, int i10, int i11) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        this.f15789a = workSpecId;
        this.f15790b = i10;
        this.f15791c = i11;
    }

    public final int a() {
        return this.f15790b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.j.a(this.f15789a, rVar.f15789a) && this.f15790b == rVar.f15790b && this.f15791c == rVar.f15791c;
    }

    public int hashCode() {
        return (((this.f15789a.hashCode() * 31) + Integer.hashCode(this.f15790b)) * 31) + Integer.hashCode(this.f15791c);
    }

    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.f15789a + ", generation=" + this.f15790b + ", systemId=" + this.f15791c + ')';
    }
}
