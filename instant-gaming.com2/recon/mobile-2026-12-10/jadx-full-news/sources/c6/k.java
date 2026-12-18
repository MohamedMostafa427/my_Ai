package c6;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6403a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6404c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f6405e;

    public k(j jVar, long j10, long j11) {
        this.f6403a = jVar;
        long jE = e(j10);
        this.f6404c = jE;
        this.f6405e = e(jE + j11);
    }

    private final long e(long j10) {
        if (j10 < 0) {
            return 0L;
        }
        return j10 > this.f6403a.a() ? this.f6403a.a() : j10;
    }

    @Override // c6.j
    public final long a() {
        return this.f6405e - this.f6404c;
    }

    @Override // c6.j
    protected final InputStream b(long j10, long j11) {
        long jE = e(this.f6404c);
        return this.f6403a.b(jE, e(j11 + jE) - jE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
