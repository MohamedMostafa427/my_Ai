package com.google.protobuf;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.firebase.perf.util.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedOutputStream extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f12486c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f12487d = i1.I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    j f12488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12489b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final byte[] f12490e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f12491f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f12492g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f12493h;

        b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f12490e = bArr;
            this.f12491f = bArr.length;
        }

        final void Y0(byte b10) {
            byte[] bArr = this.f12490e;
            int i10 = this.f12492g;
            this.f12492g = i10 + 1;
            bArr[i10] = b10;
            this.f12493h++;
        }

        final void Z0(int i10) {
            byte[] bArr = this.f12490e;
            int i11 = this.f12492g;
            int i12 = i11 + 1;
            this.f12492g = i12;
            bArr[i11] = (byte) (i10 & Constants.MAX_HOST_LENGTH);
            int i13 = i11 + 2;
            this.f12492g = i13;
            bArr[i12] = (byte) ((i10 >> 8) & Constants.MAX_HOST_LENGTH);
            int i14 = i11 + 3;
            this.f12492g = i14;
            bArr[i13] = (byte) ((i10 >> 16) & Constants.MAX_HOST_LENGTH);
            this.f12492g = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & Constants.MAX_HOST_LENGTH);
            this.f12493h += 4;
        }

        final void a1(long j10) {
            byte[] bArr = this.f12490e;
            int i10 = this.f12492g;
            int i11 = i10 + 1;
            this.f12492g = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f12492g = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f12492g = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f12492g = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f12492g = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & Constants.MAX_HOST_LENGTH);
            int i16 = i10 + 6;
            this.f12492g = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & Constants.MAX_HOST_LENGTH);
            int i17 = i10 + 7;
            this.f12492g = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & Constants.MAX_HOST_LENGTH);
            this.f12492g = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & Constants.MAX_HOST_LENGTH);
            this.f12493h += 8;
        }

        final void b1(int i10) {
            if (i10 >= 0) {
                d1(i10);
            } else {
                e1(i10);
            }
        }

        final void c1(int i10, int i11) {
            d1(WireFormat.c(i10, i11));
        }

        final void d1(int i10) {
            if (!CodedOutputStream.f12487d) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.f12490e;
                    int i11 = this.f12492g;
                    this.f12492g = i11 + 1;
                    bArr[i11] = (byte) ((i10 & 127) | 128);
                    this.f12493h++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f12490e;
                int i12 = this.f12492g;
                this.f12492g = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f12493h++;
                return;
            }
            long j10 = this.f12492g;
            while ((i10 & (-128)) != 0) {
                byte[] bArr3 = this.f12490e;
                int i13 = this.f12492g;
                this.f12492g = i13 + 1;
                i1.O(bArr3, i13, (byte) ((i10 & 127) | 128));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f12490e;
            int i14 = this.f12492g;
            this.f12492g = i14 + 1;
            i1.O(bArr4, i14, (byte) i10);
            this.f12493h += (int) (((long) this.f12492g) - j10);
        }

        final void e1(long j10) {
            if (!CodedOutputStream.f12487d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f12490e;
                    int i10 = this.f12492g;
                    this.f12492g = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) & 127) | 128);
                    this.f12493h++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f12490e;
                int i11 = this.f12492g;
                this.f12492g = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f12493h++;
                return;
            }
            long j11 = this.f12492g;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f12490e;
                int i12 = this.f12492g;
                this.f12492g = i12 + 1;
                i1.O(bArr3, i12, (byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f12490e;
            int i13 = this.f12492g;
            this.f12492g = i13 + 1;
            i1.O(bArr4, i13, (byte) j10);
            this.f12493h += (int) (((long) this.f12492g) - j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int f0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final OutputStream f12498i;

        d(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f12498i = outputStream;
        }

        private void f1() throws IOException {
            this.f12498i.write(this.f12490e, 0, this.f12492g);
            this.f12492g = 0;
        }

        private void g1(int i10) throws IOException {
            if (this.f12491f - this.f12492g < i10) {
                f1();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void B0(int i10, int i11) throws IOException {
            g1(20);
            c1(i10, 0);
            b1(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void C0(int i10) throws IOException {
            if (i10 >= 0) {
                V0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        void F0(int i10, k0 k0Var, y0 y0Var) throws IOException {
            T0(i10, 2);
            k1(k0Var, y0Var);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void G0(k0 k0Var) throws IOException {
            V0(k0Var.getSerializedSize());
            k0Var.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void H0(int i10, k0 k0Var) throws IOException {
            T0(1, 3);
            U0(2, i10);
            j1(3, k0Var);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void I0(int i10, ByteString byteString) throws IOException {
            T0(1, 3);
            U0(2, i10);
            l0(3, byteString);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void R0(int i10, String str) throws IOException {
            T0(i10, 2);
            S0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void S0(String str) throws IOException {
            int iJ;
            try {
                int length = str.length() * 3;
                int iU = CodedOutputStream.U(length);
                int i10 = iU + length;
                int i11 = this.f12491f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int i12 = Utf8.i(str, bArr, 0, length);
                    V0(i12);
                    b(bArr, 0, i12);
                    return;
                }
                if (i10 > i11 - this.f12492g) {
                    f1();
                }
                int iU2 = CodedOutputStream.U(str.length());
                int i13 = this.f12492g;
                try {
                    if (iU2 == iU) {
                        int i14 = i13 + iU2;
                        this.f12492g = i14;
                        int i15 = Utf8.i(str, this.f12490e, i14, this.f12491f - i14);
                        this.f12492g = i13;
                        iJ = (i15 - i13) - iU2;
                        d1(iJ);
                        this.f12492g = i15;
                    } else {
                        iJ = Utf8.j(str);
                        d1(iJ);
                        this.f12492g = Utf8.i(str, this.f12490e, this.f12492g, iJ);
                    }
                    this.f12493h += iJ;
                } catch (Utf8.UnpairedSurrogateException e10) {
                    this.f12493h -= this.f12492g - i13;
                    this.f12492g = i13;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (Utf8.UnpairedSurrogateException e12) {
                a0(str, e12);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void T0(int i10, int i11) throws IOException {
            V0(WireFormat.c(i10, i11));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void U0(int i10, int i11) throws IOException {
            g1(20);
            c1(i10, 0);
            d1(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void V0(int i10) throws IOException {
            g1(5);
            d1(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void W0(int i10, long j10) throws IOException {
            g1(20);
            c1(i10, 0);
            e1(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void X0(long j10) throws IOException {
            g1(10);
            e1(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void Z() throws IOException {
            if (this.f12492g > 0) {
                f1();
            }
        }

        @Override // com.google.protobuf.g
        public void a(ByteBuffer byteBuffer) throws IOException {
            h1(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.g
        public void b(byte[] bArr, int i10, int i11) throws IOException {
            i1(bArr, i10, i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void g0(byte b10) throws IOException {
            if (this.f12492g == this.f12491f) {
                f1();
            }
            Y0(b10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void h0(int i10, boolean z10) throws IOException {
            g1(11);
            c1(i10, 0);
            Y0(z10 ? (byte) 1 : (byte) 0);
        }

        public void h1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i10 = this.f12491f;
            int i11 = this.f12492g;
            if (i10 - i11 >= iRemaining) {
                byteBuffer.get(this.f12490e, i11, iRemaining);
                this.f12492g += iRemaining;
                this.f12493h += iRemaining;
                return;
            }
            int i12 = i10 - i11;
            byteBuffer.get(this.f12490e, i11, i12);
            int i13 = iRemaining - i12;
            this.f12492g = this.f12491f;
            this.f12493h += i12;
            f1();
            while (true) {
                int i14 = this.f12491f;
                if (i13 <= i14) {
                    byteBuffer.get(this.f12490e, 0, i13);
                    this.f12492g = i13;
                    this.f12493h += i13;
                    return;
                } else {
                    byteBuffer.get(this.f12490e, 0, i14);
                    this.f12498i.write(this.f12490e, 0, this.f12491f);
                    int i15 = this.f12491f;
                    i13 -= i15;
                    this.f12493h += i15;
                }
            }
        }

        public void i1(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f12491f;
            int i13 = this.f12492g;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f12490e, i13, i11);
                this.f12492g += i11;
                this.f12493h += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f12490e, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f12492g = this.f12491f;
            this.f12493h += i14;
            f1();
            if (i16 <= this.f12491f) {
                System.arraycopy(bArr, i15, this.f12490e, 0, i16);
                this.f12492g = i16;
            } else {
                this.f12498i.write(bArr, i15, i16);
            }
            this.f12493h += i16;
        }

        public void j1(int i10, k0 k0Var) throws IOException {
            T0(i10, 2);
            G0(k0Var);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void k0(byte[] bArr, int i10, int i11) throws IOException {
            V0(i11);
            i1(bArr, i10, i11);
        }

        void k1(k0 k0Var, y0 y0Var) throws IOException {
            V0(((com.google.protobuf.a) k0Var).getSerializedSize(y0Var));
            y0Var.h(k0Var, this.f12488a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void l0(int i10, ByteString byteString) throws IOException {
            T0(i10, 2);
            m0(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void m0(ByteString byteString) throws IOException {
            V0(byteString.size());
            byteString.L(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void r0(int i10, int i11) throws IOException {
            g1(14);
            c1(i10, 5);
            Z0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void s0(int i10) throws IOException {
            g1(4);
            Z0(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void t0(int i10, long j10) throws IOException {
            g1(18);
            c1(i10, 1);
            a1(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void u0(long j10) throws IOException {
            g1(8);
            a1(j10);
        }
    }

    static int A(int i10) {
        return U(i10) + i10;
    }

    public static int B(int i10, k0 k0Var) {
        return (S(1) * 2) + T(2, i10) + C(3, k0Var);
    }

    public static int C(int i10, k0 k0Var) {
        return S(i10) + E(k0Var);
    }

    static int D(int i10, k0 k0Var, y0 y0Var) {
        return S(i10) + F(k0Var, y0Var);
    }

    public static int E(k0 k0Var) {
        return A(k0Var.getSerializedSize());
    }

    static int F(k0 k0Var, y0 y0Var) {
        return A(((com.google.protobuf.a) k0Var).getSerializedSize(y0Var));
    }

    static int G(int i10) {
        return i10 > 4096 ? BlockstoreClient.MAX_SIZE : i10;
    }

    public static int H(int i10, ByteString byteString) {
        return (S(1) * 2) + T(2, i10) + h(3, byteString);
    }

    public static int I(int i10, int i11) {
        return S(i10) + J(i11);
    }

    public static int J(int i10) {
        return 4;
    }

    public static int K(int i10, long j10) {
        return S(i10) + L(j10);
    }

    public static int L(long j10) {
        return 8;
    }

    public static int M(int i10, int i11) {
        return S(i10) + N(i11);
    }

    public static int N(int i10) {
        return U(X(i10));
    }

    public static int O(int i10, long j10) {
        return S(i10) + P(j10);
    }

    public static int P(long j10) {
        return W(Y(j10));
    }

    public static int Q(int i10, String str) {
        return S(i10) + R(str);
    }

    public static int R(String str) {
        int length;
        try {
            length = Utf8.j(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(v.f12798b).length;
        }
        return A(length);
    }

    public static int S(int i10) {
        return U(WireFormat.c(i10, 0));
    }

    public static int T(int i10, int i11) {
        return S(i10) + U(i11);
    }

    public static int U(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int V(int i10, long j10) {
        return S(i10) + W(j10);
    }

    public static int W(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public static int X(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static long Y(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static CodedOutputStream c0(OutputStream outputStream, int i10) {
        return new d(outputStream, i10);
    }

    public static CodedOutputStream d0(byte[] bArr) {
        return e0(bArr, 0, bArr.length);
    }

    public static int e(int i10, boolean z10) {
        return S(i10) + f(z10);
    }

    public static CodedOutputStream e0(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    public static int f(boolean z10) {
        return 1;
    }

    public static int g(byte[] bArr) {
        return A(bArr.length);
    }

    public static int h(int i10, ByteString byteString) {
        return S(i10) + i(byteString);
    }

    public static int i(ByteString byteString) {
        return A(byteString.size());
    }

    public static int j(int i10, double d10) {
        return S(i10) + k(d10);
    }

    public static int k(double d10) {
        return 8;
    }

    public static int l(int i10, int i11) {
        return S(i10) + m(i11);
    }

    public static int m(int i10) {
        return x(i10);
    }

    public static int n(int i10, int i11) {
        return S(i10) + o(i11);
    }

    public static int o(int i10) {
        return 4;
    }

    public static int p(int i10, long j10) {
        return S(i10) + q(j10);
    }

    public static int q(long j10) {
        return 8;
    }

    public static int r(int i10, float f10) {
        return S(i10) + s(f10);
    }

    public static int s(float f10) {
        return 4;
    }

    static int t(int i10, k0 k0Var, y0 y0Var) {
        return (S(i10) * 2) + v(k0Var, y0Var);
    }

    public static int u(k0 k0Var) {
        return k0Var.getSerializedSize();
    }

    static int v(k0 k0Var, y0 y0Var) {
        return ((com.google.protobuf.a) k0Var).getSerializedSize(y0Var);
    }

    public static int w(int i10, int i11) {
        return S(i10) + x(i11);
    }

    public static int x(int i10) {
        if (i10 >= 0) {
            return U(i10);
        }
        return 10;
    }

    public static int y(int i10, long j10) {
        return S(i10) + z(j10);
    }

    public static int z(long j10) {
        return W(j10);
    }

    final void A0(k0 k0Var, y0 y0Var) {
        y0Var.h(k0Var, this.f12488a);
    }

    public abstract void B0(int i10, int i11);

    public abstract void C0(int i10);

    public final void D0(int i10, long j10) {
        W0(i10, j10);
    }

    public final void E0(long j10) {
        X0(j10);
    }

    abstract void F0(int i10, k0 k0Var, y0 y0Var);

    public abstract void G0(k0 k0Var);

    public abstract void H0(int i10, k0 k0Var);

    public abstract void I0(int i10, ByteString byteString);

    public final void J0(int i10, int i11) {
        r0(i10, i11);
    }

    public final void K0(int i10) {
        s0(i10);
    }

    public final void L0(int i10, long j10) {
        t0(i10, j10);
    }

    public final void M0(long j10) {
        u0(j10);
    }

    public final void N0(int i10, int i11) {
        U0(i10, X(i11));
    }

    public final void O0(int i10) {
        V0(X(i10));
    }

    public final void P0(int i10, long j10) {
        W0(i10, Y(j10));
    }

    public final void Q0(long j10) {
        X0(Y(j10));
    }

    public abstract void R0(int i10, String str);

    public abstract void S0(String str);

    public abstract void T0(int i10, int i11);

    public abstract void U0(int i10, int i11);

    public abstract void V0(int i10);

    public abstract void W0(int i10, long j10);

    public abstract void X0(long j10);

    public abstract void Z();

    final void a0(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws OutOfSpaceException {
        f12486c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(v.f12798b);
        try {
            V0(bytes.length);
            b(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new OutOfSpaceException(e10);
        }
    }

    @Override // com.google.protobuf.g
    public abstract void b(byte[] bArr, int i10, int i11);

    boolean b0() {
        return this.f12489b;
    }

    public final void d() {
        if (f0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract int f0();

    public abstract void g0(byte b10);

    public abstract void h0(int i10, boolean z10);

    public final void i0(boolean z10) {
        g0(z10 ? (byte) 1 : (byte) 0);
    }

    public final void j0(byte[] bArr) {
        k0(bArr, 0, bArr.length);
    }

    abstract void k0(byte[] bArr, int i10, int i11);

    public abstract void l0(int i10, ByteString byteString);

    public abstract void m0(ByteString byteString);

    public final void n0(int i10, double d10) {
        t0(i10, Double.doubleToRawLongBits(d10));
    }

    public final void o0(double d10) {
        u0(Double.doubleToRawLongBits(d10));
    }

    public final void p0(int i10, int i11) {
        B0(i10, i11);
    }

    public final void q0(int i10) {
        C0(i10);
    }

    public abstract void r0(int i10, int i11);

    public abstract void s0(int i10);

    public abstract void t0(int i10, long j10);

    public abstract void u0(long j10);

    public final void v0(int i10, float f10) {
        r0(i10, Float.floatToRawIntBits(f10));
    }

    public final void w0(float f10) {
        s0(Float.floatToRawIntBits(f10));
    }

    public final void x0(int i10, k0 k0Var) {
        T0(i10, 3);
        z0(k0Var);
        T0(i10, 4);
    }

    final void y0(int i10, k0 k0Var, y0 y0Var) {
        T0(i10, 3);
        A0(k0Var, y0Var);
        T0(i10, 4);
    }

    public final void z0(k0 k0Var) {
        k0Var.writeTo(this);
    }

    private CodedOutputStream() {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f12494e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f12495f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f12496g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f12497h;

        c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f12494e = bArr;
            this.f12495f = i10;
            this.f12497h = i10;
            this.f12496g = i12;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void B0(int i10, int i11) throws OutOfSpaceException {
            T0(i10, 0);
            C0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void C0(int i10) throws OutOfSpaceException {
            if (i10 >= 0) {
                V0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        final void F0(int i10, k0 k0Var, y0 y0Var) throws OutOfSpaceException {
            T0(i10, 2);
            V0(((com.google.protobuf.a) k0Var).getSerializedSize(y0Var));
            y0Var.h(k0Var, this.f12488a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void G0(k0 k0Var) throws OutOfSpaceException {
            V0(k0Var.getSerializedSize());
            k0Var.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void H0(int i10, k0 k0Var) throws OutOfSpaceException {
            T0(1, 3);
            U0(2, i10);
            a1(3, k0Var);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void I0(int i10, ByteString byteString) throws OutOfSpaceException {
            T0(1, 3);
            U0(2, i10);
            l0(3, byteString);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void R0(int i10, String str) throws OutOfSpaceException {
            T0(i10, 2);
            S0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void S0(String str) throws OutOfSpaceException {
            int i10 = this.f12497h;
            try {
                int iU = CodedOutputStream.U(str.length() * 3);
                int iU2 = CodedOutputStream.U(str.length());
                if (iU2 != iU) {
                    V0(Utf8.j(str));
                    this.f12497h = Utf8.i(str, this.f12494e, this.f12497h, f0());
                    return;
                }
                int i11 = i10 + iU2;
                this.f12497h = i11;
                int i12 = Utf8.i(str, this.f12494e, i11, f0());
                this.f12497h = i10;
                V0((i12 - i10) - iU2);
                this.f12497h = i12;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f12497h = i10;
                a0(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void T0(int i10, int i11) throws OutOfSpaceException {
            V0(WireFormat.c(i10, i11));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void U0(int i10, int i11) throws OutOfSpaceException {
            T0(i10, 0);
            V0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void V0(int i10) throws OutOfSpaceException {
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f12494e;
                    int i11 = this.f12497h;
                    this.f12497h = i11 + 1;
                    bArr[i11] = (byte) ((i10 & 127) | 128);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f12497h), Integer.valueOf(this.f12496g), 1), e10);
                }
            }
            byte[] bArr2 = this.f12494e;
            int i12 = this.f12497h;
            this.f12497h = i12 + 1;
            bArr2[i12] = (byte) i10;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void W0(int i10, long j10) throws OutOfSpaceException {
            T0(i10, 0);
            X0(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void X0(long j10) throws OutOfSpaceException {
            if (CodedOutputStream.f12487d && f0() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f12494e;
                    int i10 = this.f12497h;
                    this.f12497h = i10 + 1;
                    i1.O(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f12494e;
                int i11 = this.f12497h;
                this.f12497h = i11 + 1;
                i1.O(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f12494e;
                    int i12 = this.f12497h;
                    this.f12497h = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f12497h), Integer.valueOf(this.f12496g), 1), e10);
                }
            }
            byte[] bArr4 = this.f12494e;
            int i13 = this.f12497h;
            this.f12497h = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        public final void Y0(ByteBuffer byteBuffer) throws OutOfSpaceException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f12494e, this.f12497h, iRemaining);
                this.f12497h += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f12497h), Integer.valueOf(this.f12496g), Integer.valueOf(iRemaining)), e10);
            }
        }

        public final void Z0(byte[] bArr, int i10, int i11) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i10, this.f12494e, this.f12497h, i11);
                this.f12497h += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f12497h), Integer.valueOf(this.f12496g), Integer.valueOf(i11)), e10);
            }
        }

        @Override // com.google.protobuf.g
        public final void a(ByteBuffer byteBuffer) throws OutOfSpaceException {
            Y0(byteBuffer);
        }

        public final void a1(int i10, k0 k0Var) throws OutOfSpaceException {
            T0(i10, 2);
            G0(k0Var);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.g
        public final void b(byte[] bArr, int i10, int i11) throws OutOfSpaceException {
            Z0(bArr, i10, i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int f0() {
            return this.f12496g - this.f12497h;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void g0(byte b10) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f12494e;
                int i10 = this.f12497h;
                this.f12497h = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f12497h), Integer.valueOf(this.f12496g), 1), e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void h0(int i10, boolean z10) throws OutOfSpaceException {
            T0(i10, 0);
            g0(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void k0(byte[] bArr, int i10, int i11) throws OutOfSpaceException {
            V0(i11);
            Z0(bArr, i10, i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void l0(int i10, ByteString byteString) throws OutOfSpaceException {
            T0(i10, 2);
            m0(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void m0(ByteString byteString) throws OutOfSpaceException {
            V0(byteString.size());
            byteString.L(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void r0(int i10, int i11) throws OutOfSpaceException {
            T0(i10, 5);
            s0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void s0(int i10) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f12494e;
                int i11 = this.f12497h;
                int i12 = i11 + 1;
                this.f12497h = i12;
                bArr[i11] = (byte) (i10 & Constants.MAX_HOST_LENGTH);
                int i13 = i11 + 2;
                this.f12497h = i13;
                bArr[i12] = (byte) ((i10 >> 8) & Constants.MAX_HOST_LENGTH);
                int i14 = i11 + 3;
                this.f12497h = i14;
                bArr[i13] = (byte) ((i10 >> 16) & Constants.MAX_HOST_LENGTH);
                this.f12497h = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & Constants.MAX_HOST_LENGTH);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f12497h), Integer.valueOf(this.f12496g), 1), e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void t0(int i10, long j10) throws OutOfSpaceException {
            T0(i10, 1);
            u0(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void u0(long j10) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f12494e;
                int i10 = this.f12497h;
                int i11 = i10 + 1;
                this.f12497h = i11;
                bArr[i10] = (byte) (((int) j10) & Constants.MAX_HOST_LENGTH);
                int i12 = i10 + 2;
                this.f12497h = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & Constants.MAX_HOST_LENGTH);
                int i13 = i10 + 3;
                this.f12497h = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & Constants.MAX_HOST_LENGTH);
                int i14 = i10 + 4;
                this.f12497h = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & Constants.MAX_HOST_LENGTH);
                int i15 = i10 + 5;
                this.f12497h = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & Constants.MAX_HOST_LENGTH);
                int i16 = i10 + 6;
                this.f12497h = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & Constants.MAX_HOST_LENGTH);
                int i17 = i10 + 7;
                this.f12497h = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & Constants.MAX_HOST_LENGTH);
                this.f12497h = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & Constants.MAX_HOST_LENGTH);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f12497h), Integer.valueOf(this.f12496g), 1), e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void Z() {
        }
    }
}
