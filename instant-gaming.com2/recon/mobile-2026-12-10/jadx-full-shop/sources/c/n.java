package c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g7.c("app_update")
    private final h f6279a;

    /* JADX WARN: Multi-variable type inference failed */
    public n() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final h a() {
        return this.f6279a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && kotlin.jvm.internal.j.a(this.f6279a, ((n) obj).f6279a);
    }

    public int hashCode() {
        h hVar = this.f6279a;
        if (hVar == null) {
            return 0;
        }
        return hVar.hashCode();
    }

    public String toString() {
        return "AppUpdateRoot(appUpdate=" + this.f6279a + ')';
    }

    public n(h hVar) {
        this.f6279a = hVar;
    }

    public /* synthetic */ n(h hVar, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : hVar);
    }
}
