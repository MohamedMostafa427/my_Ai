package w9;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f18072a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f18073c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18074e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18075h;

    public j(e source, Inflater inflater) {
        kotlin.jvm.internal.j.f(source, "source");
        kotlin.jvm.internal.j.f(inflater, "inflater");
        this.f18072a = source;
        this.f18073c = inflater;
    }

    private final void d() {
        int i10 = this.f18074e;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f18073c.getRemaining();
        this.f18074e -= remaining;
        this.f18072a.skip(remaining);
    }

    public final long a(c sink, long j10) throws IOException {
        kotlin.jvm.internal.j.f(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f18075h) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            s sVarJ0 = sink.j0(1);
            int iMin = (int) Math.min(j10, 8192 - sVarJ0.f18094c);
            b();
            int iInflate = this.f18073c.inflate(sVarJ0.f18092a, sVarJ0.f18094c, iMin);
            d();
            if (iInflate > 0) {
                sVarJ0.f18094c += iInflate;
                long j11 = iInflate;
                sink.d0(sink.size() + j11);
                return j11;
            }
            if (sVarJ0.f18093b == sVarJ0.f18094c) {
                sink.f18055a = sVarJ0.b();
                t.b(sVarJ0);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean b() {
        if (!this.f18073c.needsInput()) {
            return false;
        }
        if (this.f18072a.H()) {
            return true;
        }
        s sVar = this.f18072a.h().f18055a;
        kotlin.jvm.internal.j.c(sVar);
        int i10 = sVar.f18094c;
        int i11 = sVar.f18093b;
        int i12 = i10 - i11;
        this.f18074e = i12;
        this.f18073c.setInput(sVar.f18092a, i11, i12);
        return false;
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f18075h) {
            return;
        }
        this.f18073c.end();
        this.f18075h = true;
        this.f18072a.close();
    }

    @Override // w9.w
    public long h0(c sink, long j10) throws IOException {
        kotlin.jvm.internal.j.f(sink, "sink");
        do {
            long jA = a(sink, j10);
            if (jA > 0) {
                return jA;
            }
            if (this.f18073c.finished() || this.f18073c.needsDictionary()) {
                return -1L;
            }
        } while (!this.f18072a.H());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // w9.w
    public x i() {
        return this.f18072a.i();
    }
}
