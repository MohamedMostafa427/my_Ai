package c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f6260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6262f;

    public l(String str, String str2, String str3, Boolean bool, String str4, boolean z10) {
        this.f6257a = str;
        this.f6258b = str2;
        this.f6259c = str3;
        this.f6260d = bool;
        this.f6261e = str4;
        this.f6262f = z10;
    }

    public final String a() {
        return this.f6258b;
    }

    public final String b() {
        return this.f6259c;
    }

    public final String c() {
        return this.f6257a;
    }

    public final boolean d() {
        return !kotlin.jvm.internal.k.a(this.f6260d, Boolean.FALSE);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.k.a(this.f6257a, lVar.f6257a) && kotlin.jvm.internal.k.a(this.f6258b, lVar.f6258b) && kotlin.jvm.internal.k.a(this.f6259c, lVar.f6259c) && kotlin.jvm.internal.k.a(this.f6260d, lVar.f6260d) && kotlin.jvm.internal.k.a(this.f6261e, lVar.f6261e) && this.f6262f == lVar.f6262f;
    }

    public int hashCode() {
        String str = this.f6257a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6258b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f6259c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f6260d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.f6261e;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.f6262f);
    }

    public String toString() {
        return "AppUpdatePrompt(title=" + this.f6257a + ", description=" + this.f6258b + ", storeUrl=" + this.f6259c + ", allowDismiss=" + this.f6260d + ", languageCode=" + this.f6261e + ", isForced=" + this.f6262f + ')';
    }
}
