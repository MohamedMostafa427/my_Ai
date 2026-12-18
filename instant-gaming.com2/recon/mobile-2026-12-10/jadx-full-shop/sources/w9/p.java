package w9;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class p implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f18082a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f18083c;

    public p(OutputStream out, x timeout) {
        kotlin.jvm.internal.j.f(out, "out");
        kotlin.jvm.internal.j.f(timeout, "timeout");
        this.f18082a = out;
        this.f18083c = timeout;
    }

    @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f18082a.close();
    }

    @Override // w9.u, java.io.Flushable
    public void flush() throws IOException {
        this.f18082a.flush();
    }

    @Override // w9.u
    public x i() {
        return this.f18083c;
    }

    @Override // w9.u
    public void r0(c source, long j10) throws IOException {
        kotlin.jvm.internal.j.f(source, "source");
        a.b(source.size(), 0L, j10);
        while (j10 > 0) {
            this.f18083c.f();
            s sVar = source.f18055a;
            kotlin.jvm.internal.j.c(sVar);
            int iMin = (int) Math.min(j10, sVar.f18094c - sVar.f18093b);
            this.f18082a.write(sVar.f18092a, sVar.f18093b, iMin);
            sVar.f18093b += iMin;
            long j11 = iMin;
            j10 -= j11;
            source.d0(source.size() - j11);
            if (sVar.f18093b == sVar.f18094c) {
                source.f18055a = sVar.b();
                t.b(sVar);
            }
        }
    }

    public String toString() {
        return "sink(" + this.f18082a + ')';
    }
}
