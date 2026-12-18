package okio;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.collections.e;
import kotlin.jvm.internal.j;
import w9.s;
import x9.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class SegmentedByteString extends ByteString {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient byte[][] f16539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final transient int[] f16540j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(byte[][] segments, int[] directory) {
        super(ByteString.f16536h.g());
        j.f(segments, "segments");
        j.f(directory, "directory");
        this.f16539i = segments;
        this.f16540j = directory;
    }

    private final ByteString B() {
        return new ByteString(A());
    }

    private final Object writeReplace() {
        ByteString byteStringB = B();
        j.d(byteStringB, "null cannot be cast to non-null type java.lang.Object");
        return byteStringB;
    }

    public byte[] A() {
        byte[] bArr = new byte[t()];
        int length = z().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = y()[length + i10];
            int i14 = y()[i10];
            int i15 = i14 - i11;
            e.f(z()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public String a() {
        return B().a();
    }

    @Override // okio.ByteString
    public ByteString c(String algorithm) throws NoSuchAlgorithmException {
        j.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = z().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = y()[length + i10];
            int i13 = y()[i10];
            messageDigest.update(z()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        j.c(bArrDigest);
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.t() == t() && n(0, byteString, 0, t())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.ByteString
    public int hashCode() {
        int iH = h();
        if (iH != 0) {
            return iH;
        }
        int length = z().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = y()[length + i10];
            int i14 = y()[i10];
            byte[] bArr = z()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        q(i11);
        return i11;
    }

    @Override // okio.ByteString
    public int i() {
        return y()[z().length - 1];
    }

    @Override // okio.ByteString
    public String k() {
        return B().k();
    }

    @Override // okio.ByteString
    public byte[] l() {
        return A();
    }

    @Override // okio.ByteString
    public byte m(int i10) {
        w9.a.b(y()[z().length - 1], i10, 1L);
        int iB = c.b(this, i10);
        return z()[iB][(i10 - (iB == 0 ? 0 : y()[iB - 1])) + y()[z().length + iB]];
    }

    @Override // okio.ByteString
    public boolean n(int i10, ByteString other, int i11, int i12) {
        j.f(other, "other");
        if (i10 < 0 || i10 > t() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iB = c.b(this, i10);
        while (i10 < i13) {
            int i14 = iB == 0 ? 0 : y()[iB - 1];
            int i15 = y()[iB] - i14;
            int i16 = y()[z().length + iB];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!other.o(i11, z()[iB], i16 + (i10 - i14), iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iB++;
        }
        return true;
    }

    @Override // okio.ByteString
    public boolean o(int i10, byte[] other, int i11, int i12) {
        j.f(other, "other");
        if (i10 < 0 || i10 > t() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iB = c.b(this, i10);
        while (i10 < i13) {
            int i14 = iB == 0 ? 0 : y()[iB - 1];
            int i15 = y()[iB] - i14;
            int i16 = y()[z().length + iB];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!w9.a.a(z()[iB], i16 + (i10 - i14), other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iB++;
        }
        return true;
    }

    @Override // okio.ByteString
    public String toString() {
        return B().toString();
    }

    @Override // okio.ByteString
    public ByteString v() {
        return B().v();
    }

    @Override // okio.ByteString
    public void x(w9.c buffer, int i10, int i11) {
        j.f(buffer, "buffer");
        int i12 = i10 + i11;
        int iB = c.b(this, i10);
        while (i10 < i12) {
            int i13 = iB == 0 ? 0 : y()[iB - 1];
            int i14 = y()[iB] - i13;
            int i15 = y()[z().length + iB];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            s sVar = new s(z()[iB], i16, i16 + iMin, true, false);
            s sVar2 = buffer.f18055a;
            if (sVar2 == null) {
                sVar.f18098g = sVar;
                sVar.f18097f = sVar;
                buffer.f18055a = sVar;
            } else {
                j.c(sVar2);
                s sVar3 = sVar2.f18098g;
                j.c(sVar3);
                sVar3.c(sVar);
            }
            i10 += iMin;
            iB++;
        }
        buffer.d0(buffer.size() + ((long) i11));
    }

    public final int[] y() {
        return this.f16540j;
    }

    public final byte[][] z() {
        return this.f16539i;
    }
}
