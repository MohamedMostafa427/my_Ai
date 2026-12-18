package w9;

import com.google.android.gms.common.api.Api;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f18071a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f18072c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18073e;

    public r(w source) {
        kotlin.jvm.internal.k.f(source, "source");
        this.f18071a = source;
        this.f18072c = new c();
    }

    @Override // w9.e
    public void B0(long j10) throws EOFException {
        if (!f(j10)) {
            throw new EOFException();
        }
    }

    @Override // w9.e
    public int C(o options) throws EOFException {
        kotlin.jvm.internal.k.f(options, "options");
        if (this.f18073e) {
            throw new IllegalStateException("closed");
        }
        do {
            int iC = x9.a.c(this.f18072c, options, true);
            if (iC != -2) {
                if (iC == -1) {
                    return -1;
                }
                this.f18072c.skip(options.j()[iC].t());
                return iC;
            }
        } while (this.f18071a.h0(this.f18072c, 8192L) != -1);
        return -1;
    }

    @Override // w9.e
    public long D0() throws EOFException {
        B0(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!f(i11)) {
                break;
            }
            byte bO = this.f18072c.o(i10);
            if ((bO < 48 || bO > 57) && ((bO < 97 || bO > 102) && (bO < 65 || bO > 70))) {
                if (i10 != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bO, kotlin.text.a.a(kotlin.text.a.a(16)));
                kotlin.jvm.internal.k.e(string, "toString(this, checkRadix(radix))");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            i10 = i11;
        }
        return this.f18072c.D0();
    }

    @Override // w9.e
    public InputStream F0() {
        return new a();
    }

    @Override // w9.e
    public boolean H() {
        if (this.f18073e) {
            throw new IllegalStateException("closed");
        }
        return this.f18072c.H() && this.f18071a.h0(this.f18072c, 8192L) == -1;
    }

    @Override // w9.e
    public String M(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jB = b((byte) 10, 0L, j11);
        if (jB != -1) {
            return x9.a.b(this.f18072c, jB);
        }
        if (j11 < Long.MAX_VALUE && f(j11) && this.f18072c.o(j11 - 1) == 13 && f(j11 + 1) && this.f18072c.o(j11) == 10) {
            return x9.a.b(this.f18072c, j11);
        }
        c cVar = new c();
        c cVar2 = this.f18072c;
        cVar2.n(cVar, 0L, Math.min(32, cVar2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f18072c.size(), j10) + " content=" + cVar.E().k() + (char) 8230);
    }

    @Override // w9.e
    public String X(Charset charset) {
        kotlin.jvm.internal.k.f(charset, "charset");
        this.f18072c.w0(this.f18071a);
        return this.f18072c.X(charset);
    }

    public long a(byte b10) {
        return b(b10, 0L, Long.MAX_VALUE);
    }

    public long b(byte b10, long j10, long j11) {
        if (this.f18073e) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jP = this.f18072c.p(b11, jMax, j12);
            if (jP != -1) {
                return jP;
            }
            long size = this.f18072c.size();
            if (size >= j12 || this.f18071a.h0(this.f18072c, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.f18073e) {
            return;
        }
        this.f18073e = true;
        this.f18071a.close();
        this.f18072c.d();
    }

    public int d() throws EOFException {
        B0(4L);
        return this.f18072c.J();
    }

    public short e() throws EOFException {
        B0(2L);
        return this.f18072c.U();
    }

    public boolean f(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f18073e) {
            throw new IllegalStateException("closed");
        }
        while (this.f18072c.size() < j10) {
            if (this.f18071a.h0(this.f18072c, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // w9.e, w9.d
    public c h() {
        return this.f18072c;
    }

    @Override // w9.w
    public long h0(c sink, long j10) {
        kotlin.jvm.internal.k.f(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f18073e) {
            throw new IllegalStateException("closed");
        }
        if (this.f18072c.size() == 0 && this.f18071a.h0(this.f18072c, 8192L) == -1) {
            return -1L;
        }
        return this.f18072c.h0(sink, Math.min(j10, this.f18072c.size()));
    }

    @Override // w9.w
    public x i() {
        return this.f18071a.i();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f18073e;
    }

    @Override // w9.e
    public String k0() {
        return M(Long.MAX_VALUE);
    }

    @Override // w9.e
    public byte[] o0(long j10) throws EOFException {
        B0(j10);
        return this.f18072c.o0(j10);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.k.f(sink, "sink");
        if (this.f18072c.size() == 0 && this.f18071a.h0(this.f18072c, 8192L) == -1) {
            return -1;
        }
        return this.f18072c.read(sink);
    }

    @Override // w9.e
    public byte readByte() throws EOFException {
        B0(1L);
        return this.f18072c.readByte();
    }

    @Override // w9.e
    public int readInt() throws EOFException {
        B0(4L);
        return this.f18072c.readInt();
    }

    @Override // w9.e
    public short readShort() throws EOFException {
        B0(2L);
        return this.f18072c.readShort();
    }

    @Override // w9.e
    public void skip(long j10) throws EOFException {
        if (this.f18073e) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            if (this.f18072c.size() == 0 && this.f18071a.h0(this.f18072c, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, this.f18072c.size());
            this.f18072c.skip(jMin);
            j10 -= jMin;
        }
    }

    public String toString() {
        return "buffer(" + this.f18071a + ')';
    }

    @Override // w9.e
    public ByteString u(long j10) throws EOFException {
        B0(j10);
        return this.f18072c.u(j10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            r rVar = r.this;
            if (rVar.f18073e) {
                throw new IOException("closed");
            }
            return (int) Math.min(rVar.f18072c.size(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            r.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            r rVar = r.this;
            if (rVar.f18073e) {
                throw new IOException("closed");
            }
            if (rVar.f18072c.size() == 0) {
                r rVar2 = r.this;
                if (rVar2.f18071a.h0(rVar2.f18072c, 8192L) == -1) {
                    return -1;
                }
            }
            return r.this.f18072c.readByte() & 255;
        }

        public String toString() {
            return r.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i10, int i11) throws IOException {
            kotlin.jvm.internal.k.f(data, "data");
            if (!r.this.f18073e) {
                w9.a.b(data.length, i10, i11);
                if (r.this.f18072c.size() == 0) {
                    r rVar = r.this;
                    if (rVar.f18071a.h0(rVar.f18072c, 8192L) == -1) {
                        return -1;
                    }
                }
                return r.this.f18072c.read(data, i10, i11);
            }
            throw new IOException("closed");
        }
    }
}
