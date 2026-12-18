package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1.g f3935a = new p1.g();

    public final void a(String key, AutoCloseable closeable) {
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(closeable, "closeable");
        p1.g gVar = this.f3935a;
        if (gVar != null) {
            gVar.d(key, closeable);
        }
    }

    public final void b() {
        p1.g gVar = this.f3935a;
        if (gVar != null) {
            gVar.e();
        }
        d();
    }

    public final AutoCloseable c(String key) {
        kotlin.jvm.internal.j.f(key, "key");
        p1.g gVar = this.f3935a;
        if (gVar != null) {
            return gVar.g(key);
        }
        return null;
    }

    protected void d() {
    }
}
