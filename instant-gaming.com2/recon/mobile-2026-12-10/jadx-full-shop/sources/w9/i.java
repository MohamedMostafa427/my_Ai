package w9;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f18067a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f18068c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Inflater f18069e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f18070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CRC32 f18071i;

    public i(w source) {
        kotlin.jvm.internal.j.f(source, "source");
        r rVar = new r(source);
        this.f18068c = rVar;
        Inflater inflater = new Inflater(true);
        this.f18069e = inflater;
        this.f18070h = new j(rVar, inflater);
        this.f18071i = new CRC32();
    }

    private final void a(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3));
        kotlin.jvm.internal.j.e(str2, "format(this, *args)");
        throw new IOException(str2);
    }

    private final void b() throws IOException {
        this.f18068c.B0(10L);
        byte bO = this.f18068c.f18088c.o(3L);
        boolean z10 = ((bO >> 1) & 1) == 1;
        if (z10) {
            e(this.f18068c.f18088c, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f18068c.readShort());
        this.f18068c.skip(8L);
        if (((bO >> 2) & 1) == 1) {
            this.f18068c.B0(2L);
            if (z10) {
                e(this.f18068c.f18088c, 0L, 2L);
            }
            long jU = this.f18068c.f18088c.U() & 65535;
            this.f18068c.B0(jU);
            if (z10) {
                e(this.f18068c.f18088c, 0L, jU);
            }
            this.f18068c.skip(jU);
        }
        if (((bO >> 3) & 1) == 1) {
            long jA = this.f18068c.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z10) {
                e(this.f18068c.f18088c, 0L, jA + 1);
            }
            this.f18068c.skip(jA + 1);
        }
        if (((bO >> 4) & 1) == 1) {
            long jA2 = this.f18068c.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                e(this.f18068c.f18088c, 0L, jA2 + 1);
            }
            this.f18068c.skip(jA2 + 1);
        }
        if (z10) {
            a("FHCRC", this.f18068c.e(), (short) this.f18071i.getValue());
            this.f18071i.reset();
        }
    }

    private final void d() throws IOException {
        a("CRC", this.f18068c.d(), (int) this.f18071i.getValue());
        a("ISIZE", this.f18068c.d(), (int) this.f18069e.getBytesWritten());
    }

    private final void e(c cVar, long j10, long j11) {
        s sVar = cVar.f18055a;
        kotlin.jvm.internal.j.c(sVar);
        while (true) {
            int i10 = sVar.f18094c;
            int i11 = sVar.f18093b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            sVar = sVar.f18097f;
            kotlin.jvm.internal.j.c(sVar);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) sVar.f18093b) + j10);
            int iMin = (int) Math.min(sVar.f18094c - i12, j11);
            this.f18071i.update(sVar.f18092a, i12, iMin);
            j11 -= (long) iMin;
            sVar = sVar.f18097f;
            kotlin.jvm.internal.j.c(sVar);
            j10 = 0;
        }
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18070h.close();
    }

    @Override // w9.w
    public long h0(c sink, long j10) throws IOException {
        i iVar;
        kotlin.jvm.internal.j.f(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f18067a == 0) {
            b();
            this.f18067a = (byte) 1;
        }
        if (this.f18067a == 1) {
            long size = sink.size();
            long jH0 = this.f18070h.h0(sink, j10);
            if (jH0 != -1) {
                e(sink, size, jH0);
                return jH0;
            }
            iVar = this;
            iVar.f18067a = (byte) 2;
        } else {
            iVar = this;
        }
        if (iVar.f18067a == 2) {
            d();
            iVar.f18067a = (byte) 3;
            if (!iVar.f18068c.H()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // w9.w
    public x i() {
        return this.f18068c.i();
    }
}
