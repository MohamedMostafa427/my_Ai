package w9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f18065a;

    public g(w delegate) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        this.f18065a = delegate;
    }

    public final w a() {
        return this.f18065a;
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18065a.close();
    }

    @Override // w9.w
    public x i() {
        return this.f18065a.i();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f18065a + ')';
    }
}
