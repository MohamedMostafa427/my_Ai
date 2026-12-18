package w9;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class p implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f18066a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f18067c;

    public p(OutputStream out, x timeout) {
        kotlin.jvm.internal.k.f(out, "out");
        kotlin.jvm.internal.k.f(timeout, "timeout");
        this.f18066a = out;
        this.f18067c = timeout;
    }

    @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f18066a.close();
    }

    @Override // w9.u, java.io.Flushable
    public void flush() throws IOException {
        this.f18066a.flush();
    }

    @Override // w9.u
    public x i() {
        return this.f18067c;
    }

    @Override // w9.u
    public void r0(c source, long j10) throws IOException {
        kotlin.jvm.internal.k.f(source, "source");
        a.b(source.size(), 0L, j10);
        while (j10 > 0) {
            this.f18067c.f();
            s sVar = source.f18039a;
            kotlin.jvm.internal.k.c(sVar);
            int iMin = (int) Math.min(j10, sVar.f18078c - sVar.f18077b);
            this.f18066a.write(sVar.f18076a, sVar.f18077b, iMin);
            sVar.f18077b += iMin;
            long j11 = iMin;
            j10 -= j11;
            source.d0(source.size() - j11);
            if (sVar.f18077b == sVar.f18078c) {
                source.f18039a = sVar.b();
                t.b(sVar);
            }
        }
    }

    public String toString() {
        return "sink(" + this.f18066a + ')';
    }
}
