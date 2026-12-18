package n2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15819b;

    public z(String workSpecId, int i10) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        this.f15818a = workSpecId;
        this.f15819b = i10;
    }

    public final int a() {
        return this.f15819b;
    }

    public final String b() {
        return this.f15818a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.k.a(this.f15818a, zVar.f15818a) && this.f15819b == zVar.f15819b;
    }

    public int hashCode() {
        return (this.f15818a.hashCode() * 31) + Integer.hashCode(this.f15819b);
    }

    public String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f15818a + ", generation=" + this.f15819b + ')';
    }
}
