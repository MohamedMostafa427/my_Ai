package c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g7.c("minimum_supported_version")
    private final String f6268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g7.c("latest_version")
    private final String f6269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @g7.c("store_url")
    private final String f6270c;

    public k() {
        this(null, null, null, 7, null);
    }

    public final String a() {
        return this.f6269b;
    }

    public final String b() {
        return this.f6268a;
    }

    public final String c() {
        return this.f6270c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.j.a(this.f6268a, kVar.f6268a) && kotlin.jvm.internal.j.a(this.f6269b, kVar.f6269b) && kotlin.jvm.internal.j.a(this.f6270c, kVar.f6270c);
    }

    public int hashCode() {
        String str = this.f6268a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6269b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f6270c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AppUpdatePlatformConfig(minimumSupportedVersion=" + this.f6268a + ", latestVersion=" + this.f6269b + ", storeUrl=" + this.f6270c + ')';
    }

    public k(String str, String str2, String str3) {
        this.f6268a = str;
        this.f6269b = str2;
        this.f6270c = str3;
    }

    public /* synthetic */ k(String str, String str2, String str3, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
