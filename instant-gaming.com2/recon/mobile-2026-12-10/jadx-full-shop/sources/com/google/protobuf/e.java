package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f12646a = 100;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f12648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f12649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final n f12650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12651e;

        a(n nVar) {
            nVar.getClass();
            this.f12650d = nVar;
        }
    }

    static int A(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        u uVar = (u) jVar;
        int I = I(bArr, i11, aVar);
        uVar.F(h.c(aVar.f12647a));
        while (I < i12) {
            int I2 = I(bArr, I, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            I = I(bArr, I2, aVar);
            uVar.F(h.c(aVar.f12647a));
        }
        return I;
    }

    static int B(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        c0 c0Var = (c0) jVar;
        int iL = L(bArr, i11, aVar);
        c0Var.h(h.d(aVar.f12648b));
        while (iL < i12) {
            int I = I(bArr, iL, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            iL = L(bArr, I, aVar);
            c0Var.h(h.d(aVar.f12648b));
        }
        return iL;
    }

    static int C(byte[] bArr, int i10, a aVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 == 0) {
            aVar.f12649c = "";
            return I;
        }
        aVar.f12649c = new String(bArr, I, i11, v.f12798b);
        return I + i11;
    }

    static int D(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, aVar);
        int i13 = aVar.f12647a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 == 0) {
            jVar.add("");
        } else {
            jVar.add(new String(bArr, I, i13, v.f12798b));
            I += i13;
        }
        while (I < i12) {
            int I2 = I(bArr, I, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            I = I(bArr, I2, aVar);
            int i14 = aVar.f12647a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 == 0) {
                jVar.add("");
            } else {
                jVar.add(new String(bArr, I, i14, v.f12798b));
                I += i14;
            }
        }
        return I;
    }

    static int E(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, aVar);
        int i13 = aVar.f12647a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 == 0) {
            jVar.add("");
        } else {
            int i14 = I + i13;
            if (!Utf8.t(bArr, I, i14)) {
                throw InvalidProtocolBufferException.d();
            }
            jVar.add(new String(bArr, I, i13, v.f12798b));
            I = i14;
        }
        while (I < i12) {
            int I2 = I(bArr, I, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            I = I(bArr, I2, aVar);
            int i15 = aVar.f12647a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i15 == 0) {
                jVar.add("");
            } else {
                int i16 = I + i15;
                if (!Utf8.t(bArr, I, i16)) {
                    throw InvalidProtocolBufferException.d();
                }
                jVar.add(new String(bArr, I, i15, v.f12798b));
                I = i16;
            }
        }
        return I;
    }

    static int F(byte[] bArr, int i10, a aVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 == 0) {
            aVar.f12649c = "";
            return I;
        }
        aVar.f12649c = Utf8.h(bArr, I, i11);
        return I + i11;
    }

    static int G(int i10, byte[] bArr, int i11, int i12, f1 f1Var, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.a(i10) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int iB = WireFormat.b(i10);
        if (iB == 0) {
            int iL = L(bArr, i11, aVar);
            f1Var.r(i10, Long.valueOf(aVar.f12648b));
            return iL;
        }
        if (iB == 1) {
            f1Var.r(i10, Long.valueOf(j(bArr, i11)));
            return i11 + 8;
        }
        if (iB == 2) {
            int I = I(bArr, i11, aVar);
            int i13 = aVar.f12647a;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i13 > bArr.length - I) {
                throw InvalidProtocolBufferException.m();
            }
            if (i13 == 0) {
                f1Var.r(i10, ByteString.f12478a);
            } else {
                f1Var.r(i10, ByteString.m(bArr, I, i13));
            }
            return I + i13;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw InvalidProtocolBufferException.c();
            }
            f1Var.r(i10, Integer.valueOf(h(bArr, i11)));
            return i11 + 4;
        }
        f1 f1VarO = f1.o();
        int i14 = (i10 & (-8)) | 4;
        int i15 = aVar.f12651e + 1;
        aVar.f12651e = i15;
        a(i15);
        int i16 = 0;
        while (i11 < i12) {
            int I2 = I(bArr, i11, aVar);
            i16 = aVar.f12647a;
            if (i16 == i14) {
                i11 = I2;
                break;
            }
            i11 = G(i16, bArr, I2, i12, f1VarO, aVar);
        }
        aVar.f12651e--;
        if (i11 > i12 || i16 != i14) {
            throw InvalidProtocolBufferException.h();
        }
        f1Var.r(i10, f1VarO);
        return i11;
    }

    static int H(int i10, byte[] bArr, int i11, a aVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            aVar.f12647a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            aVar.f12647a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            aVar.f12647a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            aVar.f12647a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                aVar.f12647a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int I(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return H(b10, bArr, i11, aVar);
        }
        aVar.f12647a = b10;
        return i11;
    }

    static int J(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        u uVar = (u) jVar;
        int I = I(bArr, i11, aVar);
        uVar.F(aVar.f12647a);
        while (I < i12) {
            int I2 = I(bArr, I, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            I = I(bArr, I2, aVar);
            uVar.F(aVar.f12647a);
        }
        return I;
    }

    static int K(long j10, byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j11 |= ((long) (b11 & 127)) << i12;
            i11 = i13;
            b10 = b11;
        }
        aVar.f12648b = j11;
        return i11;
    }

    static int L(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 < 0) {
            return K(j10, bArr, i11, aVar);
        }
        aVar.f12648b = j10;
        return i11;
    }

    static int M(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        c0 c0Var = (c0) jVar;
        int iL = L(bArr, i11, aVar);
        c0Var.h(aVar.f12648b);
        while (iL < i12) {
            int I = I(bArr, iL, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            iL = L(bArr, I, aVar);
            c0Var.h(aVar.f12648b);
        }
        return iL;
    }

    static int N(Object obj, y0 y0Var, byte[] bArr, int i10, int i11, int i12, a aVar) throws InvalidProtocolBufferException {
        int i13 = aVar.f12651e + 1;
        aVar.f12651e = i13;
        a(i13);
        int iE0 = ((n0) y0Var).e0(obj, bArr, i10, i11, i12, aVar);
        aVar.f12651e--;
        aVar.f12649c = obj;
        return iE0;
    }

    static int O(Object obj, y0 y0Var, byte[] bArr, int i10, int i11, a aVar) throws InvalidProtocolBufferException {
        int iH = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iH = H(i12, bArr, iH, aVar);
            i12 = aVar.f12647a;
        }
        int i13 = iH;
        if (i12 < 0 || i12 > i11 - i13) {
            throw InvalidProtocolBufferException.m();
        }
        int i14 = aVar.f12651e + 1;
        aVar.f12651e = i14;
        a(i14);
        int i15 = i13 + i12;
        y0Var.j(obj, bArr, i13, i15, aVar);
        aVar.f12651e--;
        aVar.f12649c = obj;
        return i15;
    }

    static int P(int i10, byte[] bArr, int i11, int i12, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.a(i10) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int iB = WireFormat.b(i10);
        if (iB == 0) {
            return L(bArr, i11, aVar);
        }
        if (iB == 1) {
            return i11 + 8;
        }
        if (iB == 2) {
            return I(bArr, i11, aVar) + aVar.f12647a;
        }
        if (iB != 3) {
            if (iB == 5) {
                return i11 + 4;
            }
            throw InvalidProtocolBufferException.c();
        }
        int i13 = (i10 & (-8)) | 4;
        int i14 = 0;
        while (i11 < i12) {
            i11 = I(bArr, i11, aVar);
            i14 = aVar.f12647a;
            if (i14 == i13) {
                break;
            }
            i11 = P(i14, bArr, i11, i12, aVar);
        }
        if (i11 > i12 || i14 != i13) {
            throw InvalidProtocolBufferException.h();
        }
        return i11;
    }

    private static void a(int i10) throws InvalidProtocolBufferException {
        if (i10 >= f12646a) {
            throw InvalidProtocolBufferException.i();
        }
    }

    static int b(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        f fVar = (f) jVar;
        int iL = L(bArr, i11, aVar);
        fVar.h(aVar.f12648b != 0);
        while (iL < i12) {
            int I = I(bArr, iL, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            iL = L(bArr, I, aVar);
            fVar.h(aVar.f12648b != 0);
        }
        return iL;
    }

    static int c(byte[] bArr, int i10, a aVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 > bArr.length - I) {
            throw InvalidProtocolBufferException.m();
        }
        if (i11 == 0) {
            aVar.f12649c = ByteString.f12478a;
            return I;
        }
        aVar.f12649c = ByteString.m(bArr, I, i11);
        return I + i11;
    }

    static int d(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, aVar);
        int i13 = aVar.f12647a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 > bArr.length - I) {
            throw InvalidProtocolBufferException.m();
        }
        if (i13 == 0) {
            jVar.add(ByteString.f12478a);
        } else {
            jVar.add(ByteString.m(bArr, I, i13));
            I += i13;
        }
        while (I < i12) {
            int I2 = I(bArr, I, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            I = I(bArr, I2, aVar);
            int i14 = aVar.f12647a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 > bArr.length - I) {
                throw InvalidProtocolBufferException.m();
            }
            if (i14 == 0) {
                jVar.add(ByteString.f12478a);
            } else {
                jVar.add(ByteString.m(bArr, I, i14));
                I += i14;
            }
        }
        return I;
    }

    static double e(byte[] bArr, int i10) {
        return Double.longBitsToDouble(j(bArr, i10));
    }

    static int f(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        k kVar = (k) jVar;
        kVar.g(e(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int I = I(bArr, i13, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            kVar.g(e(bArr, I));
            i13 = I + 8;
        }
        return i13;
    }

    static int g(int i10, byte[] bArr, int i11, int i12, Object obj, k0 k0Var, e1 e1Var, a aVar) {
        if (aVar.f12650d.a(k0Var, i10 >>> 3) == null) {
            return G(i10, bArr, i11, i12, n0.x(obj), aVar);
        }
        android.support.v4.media.a.a(obj);
        throw null;
    }

    static int h(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int i(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        u uVar = (u) jVar;
        uVar.F(h(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int I = I(bArr, i13, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            uVar.F(h(bArr, I));
            i13 = I + 4;
        }
        return i13;
    }

    static long j(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    static int k(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        c0 c0Var = (c0) jVar;
        c0Var.h(j(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int I = I(bArr, i13, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            c0Var.h(j(bArr, I));
            i13 = I + 8;
        }
        return i13;
    }

    static float l(byte[] bArr, int i10) {
        return Float.intBitsToFloat(h(bArr, i10));
    }

    static int m(int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) {
        s sVar = (s) jVar;
        sVar.g(l(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int I = I(bArr, i13, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            sVar.g(l(bArr, I));
            i13 = I + 4;
        }
        return i13;
    }

    static int n(y0 y0Var, byte[] bArr, int i10, int i11, int i12, a aVar) throws InvalidProtocolBufferException {
        Object objF = y0Var.f();
        int iN = N(objF, y0Var, bArr, i10, i11, i12, aVar);
        y0Var.b(objF);
        aVar.f12649c = objF;
        return iN;
    }

    static int o(y0 y0Var, int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        int i13 = (i10 & (-8)) | 4;
        int iN = n(y0Var, bArr, i11, i12, i13, aVar);
        jVar.add(aVar.f12649c);
        while (iN < i12) {
            int I = I(bArr, iN, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            iN = n(y0Var, bArr, I, i12, i13, aVar);
            jVar.add(aVar.f12649c);
        }
        return iN;
    }

    static int p(y0 y0Var, byte[] bArr, int i10, int i11, a aVar) throws InvalidProtocolBufferException {
        Object objF = y0Var.f();
        int iO = O(objF, y0Var, bArr, i10, i11, aVar);
        y0Var.b(objF);
        aVar.f12649c = objF;
        return iO;
    }

    static int q(y0 y0Var, int i10, byte[] bArr, int i11, int i12, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        int iP = p(y0Var, bArr, i11, i12, aVar);
        jVar.add(aVar.f12649c);
        while (iP < i12) {
            int I = I(bArr, iP, aVar);
            if (i10 != aVar.f12647a) {
                break;
            }
            iP = p(y0Var, bArr, I, i12, aVar);
            jVar.add(aVar.f12649c);
        }
        return iP;
    }

    static int r(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        f fVar = (f) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            I = L(bArr, I, aVar);
            fVar.h(aVar.f12648b != 0);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int s(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        k kVar = (k) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            kVar.g(e(bArr, I));
            I += 8;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int t(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        u uVar = (u) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            uVar.F(h(bArr, I));
            I += 4;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int u(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        c0 c0Var = (c0) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            c0Var.h(j(bArr, I));
            I += 8;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int v(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        s sVar = (s) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            sVar.g(l(bArr, I));
            I += 4;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int w(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        u uVar = (u) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            I = I(bArr, I, aVar);
            uVar.F(h.c(aVar.f12647a));
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int x(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        c0 c0Var = (c0) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            I = L(bArr, I, aVar);
            c0Var.h(h.d(aVar.f12648b));
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int y(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        u uVar = (u) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            I = I(bArr, I, aVar);
            uVar.F(aVar.f12647a);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int z(byte[] bArr, int i10, v.j jVar, a aVar) throws InvalidProtocolBufferException {
        c0 c0Var = (c0) jVar;
        int I = I(bArr, i10, aVar);
        int i11 = aVar.f12647a + I;
        while (I < i11) {
            I = L(bArr, I, aVar);
            c0Var.h(aVar.f12648b);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }
}
