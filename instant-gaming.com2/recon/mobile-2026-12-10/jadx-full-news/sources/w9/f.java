package w9;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f18048a;

    public f(u delegate) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f18048a = delegate;
    }

    @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18048a.close();
    }

    @Override // w9.u, java.io.Flushable
    public void flush() {
        this.f18048a.flush();
    }

    @Override // w9.u
    public x i() {
        return this.f18048a.i();
    }

    @Override // w9.u
    public void r0(c source, long j10) {
        kotlin.jvm.internal.k.f(source, "source");
        this.f18048a.r0(source, j10);
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f18048a + ')';
    }
}
