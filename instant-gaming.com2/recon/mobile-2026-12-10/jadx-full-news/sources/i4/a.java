package i4;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f13753b;

    public a(String name, boolean z10) {
        k.f(name, "name");
        this.f13752a = name;
        this.f13753b = z10;
    }

    public final String a() {
        return this.f13752a;
    }

    public final boolean b() {
        return this.f13753b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return k.a(this.f13752a, aVar.f13752a) && this.f13753b == aVar.f13753b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.f13752a.hashCode() * 31;
        boolean z10 = this.f13753b;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "GateKeeper(name=" + this.f13752a + ", value=" + this.f13753b + ')';
    }
}
