package w9;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f18056a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f18057c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18058e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18059h;

    public j(e source, Inflater inflater) {
        kotlin.jvm.internal.k.f(source, "source");
        kotlin.jvm.internal.k.f(inflater, "inflater");
        this.f18056a = source;
        this.f18057c = inflater;
    }

    private final void d() {
        int i10 = this.f18058e;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f18057c.getRemaining();
        this.f18058e -= remaining;
        this.f18056a.skip(remaining);
    }

    public final long a(c sink, long j10) throws IOException {
        kotlin.jvm.internal.k.f(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f18059h) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            s sVarJ0 = sink.j0(1);
            int iMin = (int) Math.min(j10, 8192 - sVarJ0.f18078c);
            b();
            int iInflate = this.f18057c.inflate(sVarJ0.f18076a, sVarJ0.f18078c, iMin);
            d();
            if (iInflate > 0) {
                sVarJ0.f18078c += iInflate;
                long j11 = iInflate;
                sink.d0(sink.size() + j11);
                return j11;
            }
            if (sVarJ0.f18077b == sVarJ0.f18078c) {
                sink.f18039a = sVarJ0.b();
                t.b(sVarJ0);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean b() {
        if (!this.f18057c.needsInput()) {
            return false;
        }
        if (this.f18056a.H()) {
            return true;
        }
        s sVar = this.f18056a.h().f18039a;
        kotlin.jvm.internal.k.c(sVar);
        int i10 = sVar.f18078c;
        int i11 = sVar.f18077b;
        int i12 = i10 - i11;
        this.f18058e = i12;
        this.f18057c.setInput(sVar.f18076a, i11, i12);
        return false;
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f18059h) {
            return;
        }
        this.f18057c.end();
        this.f18059h = true;
        this.f18056a.close();
    }

    @Override // w9.w
    public long h0(c sink, long j10) throws IOException {
        kotlin.jvm.internal.k.f(sink, "sink");
        do {
            long jA = a(sink, j10);
            if (jA > 0) {
                return jA;
            }
            if (this.f18057c.finished() || this.f18057c.needsDictionary()) {
                return -1L;
            }
        } while (!this.f18056a.H());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // w9.w
    public x i() {
        return this.f18056a.i();
    }
}
