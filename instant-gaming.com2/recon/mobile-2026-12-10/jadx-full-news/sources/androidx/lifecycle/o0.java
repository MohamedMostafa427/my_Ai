package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1.g f3940a = new p1.g();

    public final void a(String key, AutoCloseable closeable) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(closeable, "closeable");
        p1.g gVar = this.f3940a;
        if (gVar != null) {
            gVar.d(key, closeable);
        }
    }

    public final void b() {
        p1.g gVar = this.f3940a;
        if (gVar != null) {
            gVar.e();
        }
        d();
    }

    public final AutoCloseable c(String key) {
        kotlin.jvm.internal.k.f(key, "key");
        p1.g gVar = this.f3940a;
        if (gVar != null) {
            return gVar.g(key);
        }
        return null;
    }

    protected void d() {
    }
}
