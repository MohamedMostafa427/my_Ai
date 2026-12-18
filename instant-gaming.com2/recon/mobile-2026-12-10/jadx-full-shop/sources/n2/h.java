package n2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f15697b;

    public h(String key, Long l10) {
        kotlin.jvm.internal.j.f(key, "key");
        this.f15696a = key;
        this.f15697b = l10;
    }

    public final String a() {
        return this.f15696a;
    }

    public final Long b() {
        return this.f15697b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.j.a(this.f15696a, hVar.f15696a) && kotlin.jvm.internal.j.a(this.f15697b, hVar.f15697b);
    }

    public int hashCode() {
        int iHashCode = this.f15696a.hashCode() * 31;
        Long l10 = this.f15697b;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    public String toString() {
        return "Preference(key=" + this.f15696a + ", value=" + this.f15697b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(String key, boolean z10) {
        this(key, Long.valueOf(z10 ? 1L : 0L));
        kotlin.jvm.internal.j.f(key, "key");
    }
}
