package c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f6274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6276f;

    public l(String str, String str2, String str3, Boolean bool, String str4, boolean z10) {
        this.f6271a = str;
        this.f6272b = str2;
        this.f6273c = str3;
        this.f6274d = bool;
        this.f6275e = str4;
        this.f6276f = z10;
    }

    public final String a() {
        return this.f6272b;
    }

    public final String b() {
        return this.f6273c;
    }

    public final String c() {
        return this.f6271a;
    }

    public final boolean d() {
        return !kotlin.jvm.internal.j.a(this.f6274d, Boolean.FALSE);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.j.a(this.f6271a, lVar.f6271a) && kotlin.jvm.internal.j.a(this.f6272b, lVar.f6272b) && kotlin.jvm.internal.j.a(this.f6273c, lVar.f6273c) && kotlin.jvm.internal.j.a(this.f6274d, lVar.f6274d) && kotlin.jvm.internal.j.a(this.f6275e, lVar.f6275e) && this.f6276f == lVar.f6276f;
    }

    public int hashCode() {
        String str = this.f6271a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6272b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f6273c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f6274d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.f6275e;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.f6276f);
    }

    public String toString() {
        return "AppUpdatePrompt(title=" + this.f6271a + ", description=" + this.f6272b + ", storeUrl=" + this.f6273c + ", allowDismiss=" + this.f6274d + ", languageCode=" + this.f6275e + ", isForced=" + this.f6276f + ')';
    }
}
