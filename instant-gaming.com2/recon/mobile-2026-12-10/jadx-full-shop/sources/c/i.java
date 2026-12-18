package c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g7.c("title")
    private final String f6251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g7.c("description")
    private final String f6252b;

    /* JADX WARN: Multi-variable type inference failed */
    public i() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final String a() {
        return this.f6252b;
    }

    public final String b() {
        return this.f6251a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.j.a(this.f6251a, iVar.f6251a) && kotlin.jvm.internal.j.a(this.f6252b, iVar.f6252b);
    }

    public int hashCode() {
        String str = this.f6251a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6252b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AppUpdateMessage(title=" + this.f6251a + ", description=" + this.f6252b + ')';
    }

    public i(String str, String str2) {
        this.f6251a = str;
        this.f6252b = str2;
    }

    public /* synthetic */ i(String str, String str2, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
