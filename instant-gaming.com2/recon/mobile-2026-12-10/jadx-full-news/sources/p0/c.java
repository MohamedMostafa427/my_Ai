package p0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16549b;

    public c(Object obj, Object obj2) {
        this.f16548a = obj;
        this.f16549b = obj2;
    }

    public static c a(Object obj, Object obj2) {
        return new c(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f16548a, this.f16548a) && b.a(cVar.f16549b, this.f16549b);
    }

    public int hashCode() {
        Object obj = this.f16548a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f16549b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f16548a + " " + this.f16549b + "}";
    }
}
