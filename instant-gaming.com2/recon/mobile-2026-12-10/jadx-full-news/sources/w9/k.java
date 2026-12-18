package w9;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class k implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f18060a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f18061c;

    public k(InputStream input, x timeout) {
        kotlin.jvm.internal.k.f(input, "input");
        kotlin.jvm.internal.k.f(timeout, "timeout");
        this.f18060a = input;
        this.f18061c = timeout;
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f18060a.close();
    }

    @Override // w9.w
    public long h0(c sink, long j10) throws IOException {
        kotlin.jvm.internal.k.f(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.f18061c.f();
            s sVarJ0 = sink.j0(1);
            int i10 = this.f18060a.read(sVarJ0.f18076a, sVarJ0.f18078c, (int) Math.min(j10, 8192 - sVarJ0.f18078c));
            if (i10 != -1) {
                sVarJ0.f18078c += i10;
                long j11 = i10;
                sink.d0(sink.size() + j11);
                return j11;
            }
            if (sVarJ0.f18077b != sVarJ0.f18078c) {
                return -1L;
            }
            sink.f18039a = sVarJ0.b();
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
        return this.f18061c;
    }

    public String toString() {
        return "source(" + this.f18060a + ')';
    }
}
