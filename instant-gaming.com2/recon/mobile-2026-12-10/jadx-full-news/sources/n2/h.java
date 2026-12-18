package n2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f15681b;

    public h(String key, Long l10) {
        kotlin.jvm.internal.k.f(key, "key");
        this.f15680a = key;
        this.f15681b = l10;
    }

    public final String a() {
        return this.f15680a;
    }

    public final Long b() {
        return this.f15681b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.k.a(this.f15680a, hVar.f15680a) && kotlin.jvm.internal.k.a(this.f15681b, hVar.f15681b);
    }

    public int hashCode() {
        int iHashCode = this.f15680a.hashCode() * 31;
        Long l10 = this.f15681b;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    public String toString() {
        return "Preference(key=" + this.f15680a + ", value=" + this.f15681b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(String key, boolean z10) {
        this(key, Long.valueOf(z10 ? 1L : 0L));
        kotlin.jvm.internal.k.f(key, "key");
    }
}
