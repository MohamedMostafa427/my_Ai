package p0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16565b;

    public c(Object obj, Object obj2) {
        this.f16564a = obj;
        this.f16565b = obj2;
    }

    public static c a(Object obj, Object obj2) {
        return new c(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f16564a, this.f16564a) && b.a(cVar.f16565b, this.f16565b);
    }

    public int hashCode() {
        Object obj = this.f16564a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f16565b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f16564a + " " + this.f16565b + "}";
    }
}
