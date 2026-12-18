package c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g7.c("enabled")
    private final Boolean f6244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g7.c("default_language")
    private final String f6245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @g7.c("android")
    private final k f6246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @g7.c("force_update")
    private final j f6247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @g7.c("soft_update")
    private final j f6248e;

    public h() {
        this(null, null, null, null, null, 31, null);
    }

    public final k a() {
        return this.f6246c;
    }

    public final String b() {
        return this.f6245b;
    }

    public final Boolean c() {
        return this.f6244a;
    }

    public final j d() {
        return this.f6247d;
    }

    public final j e() {
        return this.f6248e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.j.a(this.f6244a, hVar.f6244a) && kotlin.jvm.internal.j.a(this.f6245b, hVar.f6245b) && kotlin.jvm.internal.j.a(this.f6246c, hVar.f6246c) && kotlin.jvm.internal.j.a(this.f6247d, hVar.f6247d) && kotlin.jvm.internal.j.a(this.f6248e, hVar.f6248e);
    }

    public int hashCode() {
        Boolean bool = this.f6244a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.f6245b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        k kVar = this.f6246c;
        int iHashCode3 = (iHashCode2 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        j jVar = this.f6247d;
        int iHashCode4 = (iHashCode3 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        j jVar2 = this.f6248e;
        return iHashCode4 + (jVar2 != null ? jVar2.hashCode() : 0);
    }

    public String toString() {
        return "AppUpdateConfig(enabled=" + this.f6244a + ", defaultLanguage=" + this.f6245b + ", android=" + this.f6246c + ", forceUpdate=" + this.f6247d + ", softUpdate=" + this.f6248e + ')';
    }

    public h(Boolean bool, String str, k kVar, j jVar, j jVar2) {
        this.f6244a = bool;
        this.f6245b = str;
        this.f6246c = kVar;
        this.f6247d = jVar;
        this.f6248e = jVar2;
    }

    public /* synthetic */ h(Boolean bool, String str, k kVar, j jVar, j jVar2, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : kVar, (i10 & 8) != 0 ? null : jVar, (i10 & 16) != 0 ? null : jVar2);
    }
}
