package c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g7.c("title")
    private final String f6249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g7.c("description")
    private final String f6250b;

    /* JADX WARN: Multi-variable type inference failed */
    public i() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final String a() {
        return this.f6250b;
    }

    public final String b() {
        return this.f6249a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.k.a(this.f6249a, iVar.f6249a) && kotlin.jvm.internal.k.a(this.f6250b, iVar.f6250b);
    }

    public int hashCode() {
        String str = this.f6249a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6250b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AppUpdateMessage(title=" + this.f6249a + ", description=" + this.f6250b + ')';
    }

    public i(String str, String str2) {
        this.f6249a = str;
        this.f6250b = str2;
    }

    public /* synthetic */ i(String str, String str2, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
