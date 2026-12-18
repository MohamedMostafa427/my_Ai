package w9;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f18051a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f18052c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Inflater f18053e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f18054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CRC32 f18055i;

    public i(w source) {
        kotlin.jvm.internal.k.f(source, "source");
        r rVar = new r(source);
        this.f18052c = rVar;
        Inflater inflater = new Inflater(true);
        this.f18053e = inflater;
        this.f18054h = new j(rVar, inflater);
        this.f18055i = new CRC32();
    }

    private final void a(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3));
        kotlin.jvm.internal.k.e(str2, "format(this, *args)");
        throw new IOException(str2);
    }

    private final void b() throws IOException {
        this.f18052c.B0(10L);
        byte bO = this.f18052c.f18072c.o(3L);
        boolean z10 = ((bO >> 1) & 1) == 1;
        if (z10) {
            e(this.f18052c.f18072c, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f18052c.readShort());
        this.f18052c.skip(8L);
        if (((bO >> 2) & 1) == 1) {
            this.f18052c.B0(2L);
            if (z10) {
                e(this.f18052c.f18072c, 0L, 2L);
            }
            long jU = this.f18052c.f18072c.U() & 65535;
            this.f18052c.B0(jU);
            if (z10) {
                e(this.f18052c.f18072c, 0L, jU);
            }
            this.f18052c.skip(jU);
        }
        if (((bO >> 3) & 1) == 1) {
            long jA = this.f18052c.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z10) {
                e(this.f18052c.f18072c, 0L, jA + 1);
            }
            this.f18052c.skip(jA + 1);
        }
        if (((bO >> 4) & 1) == 1) {
            long jA2 = this.f18052c.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                e(this.f18052c.f18072c, 0L, jA2 + 1);
            }
            this.f18052c.skip(jA2 + 1);
        }
        if (z10) {
            a("FHCRC", this.f18052c.e(), (short) this.f18055i.getValue());
            this.f18055i.reset();
        }
    }

    private final void d() throws IOException {
        a("CRC", this.f18052c.d(), (int) this.f18055i.getValue());
        a("ISIZE", this.f18052c.d(), (int) this.f18053e.getBytesWritten());
    }

    private final void e(c cVar, long j10, long j11) {
        s sVar = cVar.f18039a;
        kotlin.jvm.internal.k.c(sVar);
        while (true) {
            int i10 = sVar.f18078c;
            int i11 = sVar.f18077b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            sVar = sVar.f18081f;
            kotlin.jvm.internal.k.c(sVar);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) sVar.f18077b) + j10);
            int iMin = (int) Math.min(sVar.f18078c - i12, j11);
            this.f18055i.update(sVar.f18076a, i12, iMin);
            j11 -= (long) iMin;
            sVar = sVar.f18081f;
            kotlin.jvm.internal.k.c(sVar);
            j10 = 0;
        }
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18054h.close();
    }

    @Override // w9.w
    public long h0(c sink, long j10) throws IOException {
        i iVar;
        kotlin.jvm.internal.k.f(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f18051a == 0) {
            b();
            this.f18051a = (byte) 1;
        }
        if (this.f18051a == 1) {
            long size = sink.size();
            long jH0 = this.f18054h.h0(sink, j10);
            if (jH0 != -1) {
                e(sink, size, jH0);
                return jH0;
            }
            iVar = this;
            iVar.f18051a = (byte) 2;
        } else {
            iVar = this;
        }
        if (iVar.f18051a == 2) {
            d();
            iVar.f18051a = (byte) 3;
            if (!iVar.f18052c.H()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // w9.w
    public x i() {
        return this.f18052c.i();
    }
}
