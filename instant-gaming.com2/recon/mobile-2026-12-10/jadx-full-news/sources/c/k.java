package c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g7.c("minimum_supported_version")
    private final String f6254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g7.c("latest_version")
    private final String f6255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @g7.c("store_url")
    private final String f6256c;

    public k() {
        this(null, null, null, 7, null);
    }

    public final String a() {
        return this.f6255b;
    }

    public final String b() {
        return this.f6254a;
    }

    public final String c() {
        return this.f6256c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.k.a(this.f6254a, kVar.f6254a) && kotlin.jvm.internal.k.a(this.f6255b, kVar.f6255b) && kotlin.jvm.internal.k.a(this.f6256c, kVar.f6256c);
    }

    public int hashCode() {
        String str = this.f6254a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6255b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f6256c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AppUpdatePlatformConfig(minimumSupportedVersion=" + this.f6254a + ", latestVersion=" + this.f6255b + ", storeUrl=" + this.f6256c + ')';
    }

    public k(String str, String str2, String str3) {
        this.f6254a = str;
        this.f6255b = str2;
        this.f6256c = str3;
    }

    public /* synthetic */ k(String str, String str2, String str3, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
