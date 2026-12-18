package a8;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f315b;

    public h(int i10, Object obj) {
        this.f314a = i10;
        this.f315b = obj;
    }

    public final int a() {
        return this.f314a;
    }

    public final Object b() {
        return this.f315b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f314a == hVar.f314a && j.a(this.f315b, hVar.f315b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f314a) * 31;
        Object obj = this.f315b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f314a + ", value=" + this.f315b + ')';
    }
}
