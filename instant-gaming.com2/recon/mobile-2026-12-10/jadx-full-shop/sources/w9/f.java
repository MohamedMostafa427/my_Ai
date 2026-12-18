package w9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f18064a;

    public f(u delegate) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        this.f18064a = delegate;
    }

    @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18064a.close();
    }

    @Override // w9.u, java.io.Flushable
    public void flush() {
        this.f18064a.flush();
    }

    @Override // w9.u
    public x i() {
        return this.f18064a.i();
    }

    @Override // w9.u
    public void r0(c source, long j10) {
        kotlin.jvm.internal.j.f(source, "source");
        this.f18064a.r0(source, j10);
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f18064a + ')';
    }
}
