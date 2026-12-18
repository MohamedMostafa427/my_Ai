package c6;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6416a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6417c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f6418e;

    public k(j jVar, long j10, long j11) {
        this.f6416a = jVar;
        long jE = e(j10);
        this.f6417c = jE;
        this.f6418e = e(jE + j11);
    }

    private final long e(long j10) {
        if (j10 < 0) {
            return 0L;
        }
        return j10 > this.f6416a.a() ? this.f6416a.a() : j10;
    }

    @Override // c6.j
    public final long a() {
        return this.f6418e - this.f6417c;
    }

    @Override // c6.j
    protected final InputStream b(long j10, long j11) {
        long jE = e(this.f6417c);
        return this.f6416a.b(jE, e(j11 + jE) - jE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
