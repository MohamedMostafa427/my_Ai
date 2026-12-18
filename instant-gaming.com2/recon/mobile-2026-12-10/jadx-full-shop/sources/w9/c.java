package w9;

import com.google.android.gms.common.api.Api;
import com.google.firebase.perf.util.Constants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;
import okio.SegmentedByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements e, d, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f18055a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f18056c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f18057a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private s f18058c;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte[] f18060h;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f18059e = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f18061i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f18062j = -1;

        public final void a(s sVar) {
            this.f18058c = sVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f18057a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f18057a = null;
            a(null);
            this.f18059e = -1L;
            this.f18060h = null;
            this.f18061i = -1;
            this.f18062j = -1;
        }
    }

    @Override // w9.e
    public void B0(long j10) throws EOFException {
        if (this.f18056c < j10) {
            throw new EOFException();
        }
    }

    @Override // w9.e
    public int C(o options) throws EOFException {
        kotlin.jvm.internal.j.f(options, "options");
        int iD = x9.a.d(this, options, false, 2, null);
        if (iD == -1) {
            return -1;
        }
        skip(options.j()[iD].t());
        return iD;
    }

    @Override // w9.e
    public long D0() throws EOFException {
        int i10;
        if (size() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            s sVar = this.f18055a;
            kotlin.jvm.internal.j.c(sVar);
            byte[] bArr = sVar.f18092a;
            int i12 = sVar.f18093b;
            int i13 = sVar.f18094c;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + w9.a.h(b10));
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new c().a0(j10).writeByte(b10).Z());
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.f18055a = sVar.b();
                t.b(sVar);
            } else {
                sVar.f18093b = i12;
            }
            if (z10) {
                break;
            }
        } while (this.f18055a != null);
        d0(size() - ((long) i11));
        return j10;
    }

    public ByteString E() {
        return u(size());
    }

    public void F(byte[] sink) throws EOFException {
        kotlin.jvm.internal.j.f(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // w9.e
    public InputStream F0() {
        return new b();
    }

    @Override // w9.d
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public c a0(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        s sVarJ0 = j0(i10);
        byte[] bArr = sVarJ0.f18092a;
        int i11 = sVarJ0.f18094c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = x9.a.a()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        sVarJ0.f18094c += i10;
        d0(size() + ((long) i10));
        return this;
    }

    @Override // w9.e
    public boolean H() {
        return this.f18056c == 0;
    }

    @Override // w9.d
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public c writeInt(int i10) {
        s sVarJ0 = j0(4);
        byte[] bArr = sVarJ0.f18092a;
        int i11 = sVarJ0.f18094c;
        bArr[i11] = (byte) ((i10 >>> 24) & Constants.MAX_HOST_LENGTH);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & Constants.MAX_HOST_LENGTH);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & Constants.MAX_HOST_LENGTH);
        bArr[i11 + 3] = (byte) (i10 & Constants.MAX_HOST_LENGTH);
        sVarJ0.f18094c = i11 + 4;
        d0(size() + 4);
        return this;
    }

    @Override // w9.d
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public c writeShort(int i10) {
        s sVarJ0 = j0(2);
        byte[] bArr = sVarJ0.f18092a;
        int i11 = sVarJ0.f18094c;
        bArr[i11] = (byte) ((i10 >>> 8) & Constants.MAX_HOST_LENGTH);
        bArr[i11 + 1] = (byte) (i10 & Constants.MAX_HOST_LENGTH);
        sVarJ0.f18094c = i11 + 2;
        d0(size() + 2);
        return this;
    }

    public int J() {
        return w9.a.f(readInt());
    }

    public c J0(String string, int i10, int i11, Charset charset) {
        kotlin.jvm.internal.j.f(string, "string");
        kotlin.jvm.internal.j.f(charset, "charset");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        if (kotlin.jvm.internal.j.a(charset, u8.a.f17677b)) {
            return L0(string, i10, i11);
        }
        String strSubstring = string.substring(i10, i11);
        kotlin.jvm.internal.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        kotlin.jvm.internal.j.e(bytes, "this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    @Override // w9.d
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public c S(String string) {
        kotlin.jvm.internal.j.f(string, "string");
        return L0(string, 0, string.length());
    }

    public c L0(String string, int i10, int i11) {
        char cCharAt;
        kotlin.jvm.internal.j.f(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        while (i10 < i11) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 < 128) {
                s sVarJ0 = j0(1);
                byte[] bArr = sVarJ0.f18092a;
                int i12 = sVarJ0.f18094c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = sVarJ0.f18094c;
                int i15 = (i12 + i10) - i14;
                sVarJ0.f18094c = i14 + i15;
                d0(size() + ((long) i15));
            } else {
                if (cCharAt2 < 2048) {
                    s sVarJ1 = j0(2);
                    byte[] bArr2 = sVarJ1.f18092a;
                    int i16 = sVarJ1.f18094c;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    sVarJ1.f18094c = i16 + 2;
                    d0(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    s sVarJ2 = j0(3);
                    byte[] bArr3 = sVarJ2.f18092a;
                    int i17 = sVarJ2.f18094c;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    sVarJ2.f18094c = i17 + 3;
                    d0(size() + 3);
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        s sVarJ3 = j0(4);
                        byte[] bArr4 = sVarJ3.f18092a;
                        int i20 = sVarJ3.f18094c;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        sVarJ3.f18094c = i20 + 4;
                        d0(size() + 4);
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return this;
    }

    @Override // w9.e
    public String M(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jP = p((byte) 10, 0L, j11);
        if (jP != -1) {
            return x9.a.b(this, jP);
        }
        if (j11 < size() && o(j11 - 1) == 13 && o(j11) == 10) {
            return x9.a.b(this, j11);
        }
        c cVar = new c();
        n(cVar, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j10) + " content=" + cVar.E().k() + (char) 8230);
    }

    public c M0(int i10) {
        if (i10 < 128) {
            writeByte(i10);
            return this;
        }
        if (i10 < 2048) {
            s sVarJ0 = j0(2);
            byte[] bArr = sVarJ0.f18092a;
            int i11 = sVarJ0.f18094c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            sVarJ0.f18094c = i11 + 2;
            d0(size() + 2);
            return this;
        }
        if (55296 <= i10 && i10 < 57344) {
            writeByte(63);
            return this;
        }
        if (i10 < 65536) {
            s sVarJ1 = j0(3);
            byte[] bArr2 = sVarJ1.f18092a;
            int i12 = sVarJ1.f18094c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            sVarJ1.f18094c = i12 + 3;
            d0(size() + 3);
            return this;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + w9.a.i(i10));
        }
        s sVarJ2 = j0(4);
        byte[] bArr3 = sVarJ2.f18092a;
        int i13 = sVarJ2.f18094c;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        sVarJ2.f18094c = i13 + 4;
        d0(size() + 4);
        return this;
    }

    public short U() {
        return w9.a.g(readShort());
    }

    public String V(long j10, Charset charset) throws EOFException {
        kotlin.jvm.internal.j.f(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.f18056c < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        s sVar = this.f18055a;
        kotlin.jvm.internal.j.c(sVar);
        int i10 = sVar.f18093b;
        if (((long) i10) + j10 > sVar.f18094c) {
            return new String(o0(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(sVar.f18092a, i10, i11, charset);
        int i12 = sVar.f18093b + i11;
        sVar.f18093b = i12;
        this.f18056c -= j10;
        if (i12 == sVar.f18094c) {
            this.f18055a = sVar.b();
            t.b(sVar);
        }
        return str;
    }

    @Override // w9.e
    public String X(Charset charset) {
        kotlin.jvm.internal.j.f(charset, "charset");
        return V(this.f18056c, charset);
    }

    public String Z() {
        return V(this.f18056c, u8.a.f17677b);
    }

    public String c0(long j10) throws EOFException {
        return V(j10, u8.a.f17677b);
    }

    public final void d() throws EOFException {
        skip(size());
    }

    public final void d0(long j10) {
        this.f18056c = j10;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c clone() {
        return k();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (size() != cVar.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        s sVar = this.f18055a;
        kotlin.jvm.internal.j.c(sVar);
        s sVar2 = cVar.f18055a;
        kotlin.jvm.internal.j.c(sVar2);
        int i10 = sVar.f18093b;
        int i11 = sVar2.f18093b;
        long j10 = 0;
        while (j10 < size()) {
            long jMin = Math.min(sVar.f18094c - i10, sVar2.f18094c - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (sVar.f18092a[i10] != sVar2.f18092a[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == sVar.f18094c) {
                sVar = sVar.f18097f;
                kotlin.jvm.internal.j.c(sVar);
                i10 = sVar.f18093b;
            }
            if (i11 == sVar2.f18094c) {
                sVar2 = sVar2.f18097f;
                kotlin.jvm.internal.j.c(sVar2);
                i11 = sVar2.f18093b;
            }
            j10 += jMin;
        }
        return true;
    }

    public final long f() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        s sVar = this.f18055a;
        kotlin.jvm.internal.j.c(sVar);
        s sVar2 = sVar.f18098g;
        kotlin.jvm.internal.j.c(sVar2);
        int i10 = sVar2.f18094c;
        return (i10 >= 8192 || !sVar2.f18096e) ? size : size - ((long) (i10 - sVar2.f18093b));
    }

    public final ByteString f0() {
        if (size() <= 2147483647L) {
            return i0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // w9.w
    public long h0(c sink, long j10) {
        kotlin.jvm.internal.j.f(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j10 > size()) {
            j10 = size();
        }
        sink.r0(this, j10);
        return j10;
    }

    public int hashCode() {
        s sVar = this.f18055a;
        if (sVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = sVar.f18094c;
            for (int i12 = sVar.f18093b; i12 < i11; i12++) {
                i10 = (i10 * 31) + sVar.f18092a[i12];
            }
            sVar = sVar.f18097f;
            kotlin.jvm.internal.j.c(sVar);
        } while (sVar != this.f18055a);
        return i10;
    }

    @Override // w9.w
    public x i() {
        return x.f18106e;
    }

    public final ByteString i0(int i10) {
        if (i10 == 0) {
            return ByteString.f16536h;
        }
        w9.a.b(size(), 0L, i10);
        s sVar = this.f18055a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            kotlin.jvm.internal.j.c(sVar);
            int i14 = sVar.f18094c;
            int i15 = sVar.f18093b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            sVar = sVar.f18097f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        s sVar2 = this.f18055a;
        int i16 = 0;
        while (i11 < i10) {
            kotlin.jvm.internal.j.c(sVar2);
            bArr[i16] = sVar2.f18092a;
            i11 += sVar2.f18094c - sVar2.f18093b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = sVar2.f18093b;
            sVar2.f18095d = true;
            i16++;
            sVar2 = sVar2.f18097f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final s j0(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        s sVar = this.f18055a;
        if (sVar != null) {
            kotlin.jvm.internal.j.c(sVar);
            s sVar2 = sVar.f18098g;
            kotlin.jvm.internal.j.c(sVar2);
            return (sVar2.f18094c + i10 > 8192 || !sVar2.f18096e) ? sVar2.c(t.c()) : sVar2;
        }
        s sVarC = t.c();
        this.f18055a = sVarC;
        sVarC.f18098g = sVarC;
        sVarC.f18097f = sVarC;
        return sVarC;
    }

    public final c k() {
        c cVar = new c();
        if (size() == 0) {
            return cVar;
        }
        s sVar = this.f18055a;
        kotlin.jvm.internal.j.c(sVar);
        s sVarD = sVar.d();
        cVar.f18055a = sVarD;
        sVarD.f18098g = sVarD;
        sVarD.f18097f = sVarD;
        for (s sVar2 = sVar.f18097f; sVar2 != sVar; sVar2 = sVar2.f18097f) {
            s sVar3 = sVarD.f18098g;
            kotlin.jvm.internal.j.c(sVar3);
            kotlin.jvm.internal.j.c(sVar2);
            sVar3.c(sVar2.d());
        }
        cVar.d0(size());
        return cVar;
    }

    @Override // w9.e
    public String k0() {
        return M(Long.MAX_VALUE);
    }

    public final c n(c out, long j10, long j11) {
        kotlin.jvm.internal.j.f(out, "out");
        long j12 = j10;
        w9.a.b(size(), j12, j11);
        if (j11 != 0) {
            out.d0(out.size() + j11);
            s sVar = this.f18055a;
            while (true) {
                kotlin.jvm.internal.j.c(sVar);
                int i10 = sVar.f18094c;
                int i11 = sVar.f18093b;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                sVar = sVar.f18097f;
            }
            s sVar2 = sVar;
            long j13 = j11;
            while (j13 > 0) {
                kotlin.jvm.internal.j.c(sVar2);
                s sVarD = sVar2.d();
                int i12 = sVarD.f18093b + ((int) j12);
                sVarD.f18093b = i12;
                sVarD.f18094c = Math.min(i12 + ((int) j13), sVarD.f18094c);
                s sVar3 = out.f18055a;
                if (sVar3 == null) {
                    sVarD.f18098g = sVarD;
                    sVarD.f18097f = sVarD;
                    out.f18055a = sVarD;
                } else {
                    kotlin.jvm.internal.j.c(sVar3);
                    s sVar4 = sVar3.f18098g;
                    kotlin.jvm.internal.j.c(sVar4);
                    sVar4.c(sVarD);
                }
                j13 -= (long) (sVarD.f18094c - sVarD.f18093b);
                sVar2 = sVar2.f18097f;
                j12 = 0;
            }
        }
        return this;
    }

    public final byte o(long j10) {
        w9.a.b(size(), j10, 1L);
        s sVar = this.f18055a;
        if (sVar == null) {
            kotlin.jvm.internal.j.c(null);
            throw null;
        }
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                sVar = sVar.f18098g;
                kotlin.jvm.internal.j.c(sVar);
                size -= (long) (sVar.f18094c - sVar.f18093b);
            }
            kotlin.jvm.internal.j.c(sVar);
            return sVar.f18092a[(int) ((((long) sVar.f18093b) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (sVar.f18094c - sVar.f18093b)) + j11;
            if (j12 > j10) {
                kotlin.jvm.internal.j.c(sVar);
                return sVar.f18092a[(int) ((((long) sVar.f18093b) + j10) - j11)];
            }
            sVar = sVar.f18097f;
            kotlin.jvm.internal.j.c(sVar);
            j11 = j12;
        }
    }

    @Override // w9.e
    public byte[] o0(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        F(bArr);
        return bArr;
    }

    public long p(byte b10, long j10, long j11) {
        s sVar;
        int i10;
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > size()) {
            j11 = size();
        }
        if (j10 == j11 || (sVar = this.f18055a) == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                sVar = sVar.f18098g;
                kotlin.jvm.internal.j.c(sVar);
                size -= (long) (sVar.f18094c - sVar.f18093b);
            }
            while (size < j11) {
                byte[] bArr = sVar.f18092a;
                int iMin = (int) Math.min(sVar.f18094c, (((long) sVar.f18093b) + j11) - size);
                i10 = (int) ((((long) sVar.f18093b) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (sVar.f18094c - sVar.f18093b);
                sVar = sVar.f18097f;
                kotlin.jvm.internal.j.c(sVar);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (sVar.f18094c - sVar.f18093b)) + size;
            if (j12 > j10) {
                break;
            }
            sVar = sVar.f18097f;
            kotlin.jvm.internal.j.c(sVar);
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = sVar.f18092a;
            int iMin2 = (int) Math.min(sVar.f18094c, (((long) sVar.f18093b) + j11) - size);
            i10 = (int) ((((long) sVar.f18093b) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (sVar.f18094c - sVar.f18093b);
            sVar = sVar.f18097f;
            kotlin.jvm.internal.j.c(sVar);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - sVar.f18093b)) + size;
    }

    @Override // w9.d
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public c t0(ByteString byteString) {
        kotlin.jvm.internal.j.f(byteString, "byteString");
        byteString.x(this, 0, byteString.t());
        return this;
    }

    @Override // w9.u
    public void r0(c source, long j10) {
        s sVar;
        kotlin.jvm.internal.j.f(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        w9.a.b(source.size(), 0L, j10);
        while (j10 > 0) {
            s sVar2 = source.f18055a;
            kotlin.jvm.internal.j.c(sVar2);
            int i10 = sVar2.f18094c;
            s sVar3 = source.f18055a;
            kotlin.jvm.internal.j.c(sVar3);
            if (j10 < i10 - sVar3.f18093b) {
                s sVar4 = this.f18055a;
                if (sVar4 != null) {
                    kotlin.jvm.internal.j.c(sVar4);
                    sVar = sVar4.f18098g;
                } else {
                    sVar = null;
                }
                if (sVar != null && sVar.f18096e) {
                    if ((((long) sVar.f18094c) + j10) - ((long) (sVar.f18095d ? 0 : sVar.f18093b)) <= 8192) {
                        s sVar5 = source.f18055a;
                        kotlin.jvm.internal.j.c(sVar5);
                        sVar5.f(sVar, (int) j10);
                        source.d0(source.size() - j10);
                        d0(size() + j10);
                        return;
                    }
                }
                s sVar6 = source.f18055a;
                kotlin.jvm.internal.j.c(sVar6);
                source.f18055a = sVar6.e((int) j10);
            }
            s sVar7 = source.f18055a;
            kotlin.jvm.internal.j.c(sVar7);
            long j11 = sVar7.f18094c - sVar7.f18093b;
            source.f18055a = sVar7.b();
            s sVar8 = this.f18055a;
            if (sVar8 == null) {
                this.f18055a = sVar7;
                sVar7.f18098g = sVar7;
                sVar7.f18097f = sVar7;
            } else {
                kotlin.jvm.internal.j.c(sVar8);
                s sVar9 = sVar8.f18098g;
                kotlin.jvm.internal.j.c(sVar9);
                sVar9.c(sVar7).a();
            }
            source.d0(source.size() - j11);
            d0(size() + j11);
            j10 -= j11;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.j.f(sink, "sink");
        s sVar = this.f18055a;
        if (sVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), sVar.f18094c - sVar.f18093b);
        sink.put(sVar.f18092a, sVar.f18093b, iMin);
        int i10 = sVar.f18093b + iMin;
        sVar.f18093b = i10;
        this.f18056c -= (long) iMin;
        if (i10 == sVar.f18094c) {
            this.f18055a = sVar.b();
            t.b(sVar);
        }
        return iMin;
    }

    @Override // w9.e
    public byte readByte() {
        if (size() == 0) {
            throw new EOFException();
        }
        s sVar = this.f18055a;
        kotlin.jvm.internal.j.c(sVar);
        int i10 = sVar.f18093b;
        int i11 = sVar.f18094c;
        int i12 = i10 + 1;
        byte b10 = sVar.f18092a[i10];
        d0(size() - 1);
        if (i12 != i11) {
            sVar.f18093b = i12;
            return b10;
        }
        this.f18055a = sVar.b();
        t.b(sVar);
        return b10;
    }

    @Override // w9.e
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        s sVar = this.f18055a;
        kotlin.jvm.internal.j.c(sVar);
        int i10 = sVar.f18093b;
        int i11 = sVar.f18094c;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = sVar.f18092a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        d0(size() - 4);
        if (i14 != i11) {
            sVar.f18093b = i14;
            return i15;
        }
        this.f18055a = sVar.b();
        t.b(sVar);
        return i15;
    }

    @Override // w9.e
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        s sVar = this.f18055a;
        kotlin.jvm.internal.j.c(sVar);
        int i10 = sVar.f18093b;
        int i11 = sVar.f18094c;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = sVar.f18092a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        d0(size() - 2);
        if (i14 == i11) {
            this.f18055a = sVar.b();
            t.b(sVar);
        } else {
            sVar.f18093b = i14;
        }
        return (short) i15;
    }

    @Override // w9.d
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public c write(byte[] source) {
        kotlin.jvm.internal.j.f(source, "source");
        return write(source, 0, source.length);
    }

    public final long size() {
        return this.f18056c;
    }

    @Override // w9.e
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            s sVar = this.f18055a;
            if (sVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, sVar.f18094c - sVar.f18093b);
            long j11 = iMin;
            d0(size() - j11);
            j10 -= j11;
            int i10 = sVar.f18093b + iMin;
            sVar.f18093b = i10;
            if (i10 == sVar.f18094c) {
                this.f18055a = sVar.b();
                t.b(sVar);
            }
        }
    }

    public String toString() {
        return f0().toString();
    }

    @Override // w9.e
    public ByteString u(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new ByteString(o0(j10));
        }
        ByteString byteStringI0 = i0((int) j10);
        skip(j10);
        return byteStringI0;
    }

    @Override // w9.d
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public c write(byte[] source, int i10, int i11) {
        kotlin.jvm.internal.j.f(source, "source");
        long j10 = i11;
        w9.a.b(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            s sVarJ0 = j0(1);
            int iMin = Math.min(i12 - i10, 8192 - sVarJ0.f18094c);
            int i13 = i10 + iMin;
            kotlin.collections.e.f(source, sVarJ0.f18092a, sVarJ0.f18094c, i10, i13);
            sVarJ0.f18094c += iMin;
            i10 = i13;
        }
        d0(size() + j10);
        return this;
    }

    public long w0(w source) {
        kotlin.jvm.internal.j.f(source, "source");
        long j10 = 0;
        while (true) {
            long jH0 = source.h0(this, 8192L);
            if (jH0 == -1) {
                return j10;
            }
            j10 += jH0;
        }
    }

    public long x(ByteString targetBytes) {
        kotlin.jvm.internal.j.f(targetBytes, "targetBytes");
        return y(targetBytes, 0L);
    }

    public long y(ByteString targetBytes, long j10) {
        int i10;
        int i11;
        kotlin.jvm.internal.j.f(targetBytes, "targetBytes");
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        s sVar = this.f18055a;
        if (sVar == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                sVar = sVar.f18098g;
                kotlin.jvm.internal.j.c(sVar);
                size -= (long) (sVar.f18094c - sVar.f18093b);
            }
            if (targetBytes.t() == 2) {
                byte bD = targetBytes.d(0);
                byte bD2 = targetBytes.d(1);
                while (size < size()) {
                    byte[] bArr = sVar.f18092a;
                    i10 = (int) ((((long) sVar.f18093b) + j10) - size);
                    int i12 = sVar.f18094c;
                    while (true) {
                        if (i10 >= i12) {
                            size += (long) (sVar.f18094c - sVar.f18093b);
                            sVar = sVar.f18097f;
                            kotlin.jvm.internal.j.c(sVar);
                            j10 = size;
                        } else {
                            byte b10 = bArr[i10];
                            if (b10 == bD || b10 == bD2) {
                                i11 = sVar.f18093b;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrL = targetBytes.l();
                while (size < size()) {
                    byte[] bArr2 = sVar.f18092a;
                    i10 = (int) ((((long) sVar.f18093b) + j10) - size);
                    int i13 = sVar.f18094c;
                    while (true) {
                        if (i10 < i13) {
                            byte b11 = bArr2[i10];
                            int length = bArrL.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length) {
                                    i10++;
                                } else if (b11 == bArrL[i14]) {
                                    i11 = sVar.f18093b;
                                } else {
                                    i14++;
                                }
                            }
                        } else {
                            size += (long) (sVar.f18094c - sVar.f18093b);
                            sVar = sVar.f18097f;
                            kotlin.jvm.internal.j.c(sVar);
                            j10 = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (sVar.f18094c - sVar.f18093b)) + size;
            if (j11 > j10) {
                break;
            }
            sVar = sVar.f18097f;
            kotlin.jvm.internal.j.c(sVar);
            size = j11;
        }
        if (targetBytes.t() == 2) {
            byte bD3 = targetBytes.d(0);
            byte bD4 = targetBytes.d(1);
            while (size < size()) {
                byte[] bArr3 = sVar.f18092a;
                i10 = (int) ((((long) sVar.f18093b) + j10) - size);
                int i15 = sVar.f18094c;
                while (true) {
                    if (i10 >= i15) {
                        size += (long) (sVar.f18094c - sVar.f18093b);
                        sVar = sVar.f18097f;
                        kotlin.jvm.internal.j.c(sVar);
                        j10 = size;
                    } else {
                        byte b12 = bArr3[i10];
                        if (b12 == bD3 || b12 == bD4) {
                            i11 = sVar.f18093b;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrL2 = targetBytes.l();
            while (size < size()) {
                byte[] bArr4 = sVar.f18092a;
                i10 = (int) ((((long) sVar.f18093b) + j10) - size);
                int i16 = sVar.f18094c;
                while (true) {
                    if (i10 < i16) {
                        byte b13 = bArr4[i10];
                        int length2 = bArrL2.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                i10++;
                            } else if (b13 == bArrL2[i17]) {
                                i11 = sVar.f18093b;
                            } else {
                                i17++;
                            }
                        }
                    } else {
                        size += (long) (sVar.f18094c - sVar.f18093b);
                        sVar = sVar.f18097f;
                        kotlin.jvm.internal.j.c(sVar);
                        j10 = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    @Override // w9.d
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public c writeByte(int i10) {
        s sVarJ0 = j0(1);
        byte[] bArr = sVarJ0.f18092a;
        int i11 = sVarJ0.f18094c;
        sVarJ0.f18094c = i11 + 1;
        bArr[i11] = (byte) i10;
        d0(size() + 1);
        return this;
    }

    public byte[] z() {
        return o0(size());
    }

    @Override // w9.d
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public c C0(long j10) {
        boolean z10;
        if (j10 == 0) {
            return writeByte(48);
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return S("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 < 100000000) {
            if (j10 < 10000) {
                if (j10 >= 100) {
                    i10 = j10 < 1000 ? 3 : 4;
                } else if (j10 >= 10) {
                    i10 = 2;
                }
            } else if (j10 < 1000000) {
                i10 = j10 < 100000 ? 5 : 6;
            } else {
                i10 = j10 < 10000000 ? 7 : 8;
            }
        } else if (j10 < 1000000000000L) {
            if (j10 < 10000000000L) {
                i10 = j10 < 1000000000 ? 9 : 10;
            } else {
                i10 = j10 < 100000000000L ? 11 : 12;
            }
        } else if (j10 < 1000000000000000L) {
            if (j10 < 10000000000000L) {
                i10 = 13;
            } else {
                i10 = j10 < 100000000000000L ? 14 : 15;
            }
        } else if (j10 < 100000000000000000L) {
            i10 = j10 < 10000000000000000L ? 16 : 17;
        } else {
            i10 = j10 < 1000000000000000000L ? 18 : 19;
        }
        if (z10) {
            i10++;
        }
        s sVarJ0 = j0(i10);
        byte[] bArr = sVarJ0.f18092a;
        int i11 = sVarJ0.f18094c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = x9.a.a()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        sVarJ0.f18094c += i10;
        d0(size() + ((long) i10));
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.size(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
        }

        @Override // java.io.InputStream
        public int read() {
            if (c.this.size() > 0) {
                return c.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i10, int i11) {
            kotlin.jvm.internal.j.f(sink, "sink");
            return c.this.read(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.j.f(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            s sVarJ0 = j0(1);
            int iMin = Math.min(i10, 8192 - sVarJ0.f18094c);
            source.get(sVarJ0.f18092a, sVarJ0.f18094c, iMin);
            i10 -= iMin;
            sVarJ0.f18094c += iMin;
        }
        this.f18056c += (long) iRemaining;
        return iRemaining;
    }

    public int read(byte[] sink, int i10, int i11) {
        kotlin.jvm.internal.j.f(sink, "sink");
        w9.a.b(sink.length, i10, i11);
        s sVar = this.f18055a;
        if (sVar == null) {
            return -1;
        }
        int iMin = Math.min(i11, sVar.f18094c - sVar.f18093b);
        byte[] bArr = sVar.f18092a;
        int i12 = sVar.f18093b;
        kotlin.collections.e.f(bArr, sink, i10, i12, i12 + iMin);
        sVar.f18093b += iMin;
        d0(size() - ((long) iMin));
        if (sVar.f18093b == sVar.f18094c) {
            this.f18055a = sVar.b();
            t.b(sVar);
        }
        return iMin;
    }

    @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // w9.d, w9.u, java.io.Flushable
    public void flush() {
    }

    @Override // w9.e, w9.d
    public c h() {
        return this;
    }
}
