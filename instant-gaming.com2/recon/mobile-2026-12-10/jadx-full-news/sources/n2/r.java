package n2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15775c;

    public r(String workSpecId, int i10, int i11) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        this.f15773a = workSpecId;
        this.f15774b = i10;
        this.f15775c = i11;
    }

    public final int a() {
        return this.f15774b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.k.a(this.f15773a, rVar.f15773a) && this.f15774b == rVar.f15774b && this.f15775c == rVar.f15775c;
    }

    public int hashCode() {
        return (((this.f15773a.hashCode() * 31) + Integer.hashCode(this.f15774b)) * 31) + Integer.hashCode(this.f15775c);
    }

    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.f15773a + ", generation=" + this.f15774b + ", systemId=" + this.f15775c + ')';
    }
}
