package n2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15835b;

    public z(String workSpecId, int i10) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        this.f15834a = workSpecId;
        this.f15835b = i10;
    }

    public final int a() {
        return this.f15835b;
    }

    public final String b() {
        return this.f15834a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.j.a(this.f15834a, zVar.f15834a) && this.f15835b == zVar.f15835b;
    }

    public int hashCode() {
        return (this.f15834a.hashCode() * 31) + Integer.hashCode(this.f15835b);
    }

    public String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f15834a + ", generation=" + this.f15835b + ')';
    }
}
