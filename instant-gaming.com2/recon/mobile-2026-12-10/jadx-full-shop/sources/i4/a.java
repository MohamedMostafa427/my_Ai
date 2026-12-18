package i4;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f13770b;

    public a(String name, boolean z10) {
        j.f(name, "name");
        this.f13769a = name;
        this.f13770b = z10;
    }

    public final String a() {
        return this.f13769a;
    }

    public final boolean b() {
        return this.f13770b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.f13769a, aVar.f13769a) && this.f13770b == aVar.f13770b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.f13769a.hashCode() * 31;
        boolean z10 = this.f13770b;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "GateKeeper(name=" + this.f13769a + ", value=" + this.f13770b + ')';
    }
}
