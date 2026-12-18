package u8;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r8.f f17671b;

    public b(String value, r8.f range) {
        k.f(value, "value");
        k.f(range, "range");
        this.f17670a = value;
        this.f17671b = range;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return k.a(this.f17670a, bVar.f17670a) && k.a(this.f17671b, bVar.f17671b);
    }

    public int hashCode() {
        return (this.f17670a.hashCode() * 31) + this.f17671b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f17670a + ", range=" + this.f17671b + ')';
    }
}
