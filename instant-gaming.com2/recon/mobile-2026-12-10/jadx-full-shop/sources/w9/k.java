package w9;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class k implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f18076a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f18077c;

    public k(InputStream input, x timeout) {
        kotlin.jvm.internal.j.f(input, "input");
        kotlin.jvm.internal.j.f(timeout, "timeout");
        this.f18076a = input;
        this.f18077c = timeout;
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f18076a.close();
    }

    @Override // w9.w
    public long h0(c sink, long j10) throws IOException {
        kotlin.jvm.internal.j.f(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.f18077c.f();
            s sVarJ0 = sink.j0(1);
            int i10 = this.f18076a.read(sVarJ0.f18092a, sVarJ0.f18094c, (int) Math.min(j10, 8192 - sVarJ0.f18094c));
            if (i10 != -1) {
                sVarJ0.f18094c += i10;
                long j11 = i10;
                sink.d0(sink.size() + j11);
                return j11;
            }
            if (sVarJ0.f18093b != sVarJ0.f18094c) {
                return -1L;
            }
            sink.f18055a = sVarJ0.b();
            t.b(sVarJ0);
            return -1L;
        } catch (AssertionError e10) {
            if (l.c(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // w9.w
    public x i() {
        return this.f18077c;
    }

    public String toString() {
        return "source(" + this.f18076a + ')';
    }
}
