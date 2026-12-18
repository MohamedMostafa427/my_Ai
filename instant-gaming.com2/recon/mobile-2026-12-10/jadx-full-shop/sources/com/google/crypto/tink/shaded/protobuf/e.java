package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class e {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f11724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f11725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final n f11726d;

        a(n nVar) {
            nVar.getClass();
            this.f11726d = nVar;
        }
    }

    static int A(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        z zVar = (z) dVar;
        int iK = K(bArr, i11, aVar);
        zVar.e(h.c(aVar.f11724b));
        while (iK < i12) {
            int iH = H(bArr, iK, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iK = K(bArr, iH, aVar);
            zVar.e(h.c(aVar.f11724b));
        }
        return iK;
    }

    static int B(byte[] bArr, int i10, a aVar) throws InvalidProtocolBufferException {
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 == 0) {
            aVar.f11725c = "";
            return iH;
        }
        aVar.f11725c = new String(bArr, iH, i11, v.f11829b);
        return iH + i11;
    }

    static int C(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iH = H(bArr, i11, aVar);
        int i13 = aVar.f11723a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 == 0) {
            dVar.add("");
        } else {
            dVar.add(new String(bArr, iH, i13, v.f11829b));
            iH += i13;
        }
        while (iH < i12) {
            int iH2 = H(bArr, iH, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iH = H(bArr, iH2, aVar);
            int i14 = aVar.f11723a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 == 0) {
                dVar.add("");
            } else {
                dVar.add(new String(bArr, iH, i14, v.f11829b));
                iH += i14;
            }
        }
        return iH;
    }

    static int D(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iH = H(bArr, i11, aVar);
        int i13 = aVar.f11723a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 == 0) {
            dVar.add("");
        } else {
            int i14 = iH + i13;
            if (!Utf8.n(bArr, iH, i14)) {
                throw InvalidProtocolBufferException.d();
            }
            dVar.add(new String(bArr, iH, i13, v.f11829b));
            iH = i14;
        }
        while (iH < i12) {
            int iH2 = H(bArr, iH, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iH = H(bArr, iH2, aVar);
            int i15 = aVar.f11723a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i15 == 0) {
                dVar.add("");
            } else {
                int i16 = iH + i15;
                if (!Utf8.n(bArr, iH, i16)) {
                    throw InvalidProtocolBufferException.d();
                }
                dVar.add(new String(bArr, iH, i15, v.f11829b));
                iH = i16;
            }
        }
        return iH;
    }

    static int E(byte[] bArr, int i10, a aVar) throws InvalidProtocolBufferException {
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 == 0) {
            aVar.f11725c = "";
            return iH;
        }
        aVar.f11725c = Utf8.e(bArr, iH, i11);
        return iH + i11;
    }

    static int F(int i10, byte[] bArr, int i11, int i12, b1 b1Var, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.a(i10) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int iB = WireFormat.b(i10);
        if (iB == 0) {
            int iK = K(bArr, i11, aVar);
            b1Var.n(i10, Long.valueOf(aVar.f11724b));
            return iK;
        }
        if (iB == 1) {
            b1Var.n(i10, Long.valueOf(i(bArr, i11)));
            return i11 + 8;
        }
        if (iB == 2) {
            int iH = H(bArr, i11, aVar);
            int i13 = aVar.f11723a;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i13 > bArr.length - iH) {
                throw InvalidProtocolBufferException.m();
            }
            if (i13 == 0) {
                b1Var.n(i10, ByteString.f11589a);
            } else {
                b1Var.n(i10, ByteString.i(bArr, iH, i13));
            }
            return iH + i13;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw InvalidProtocolBufferException.c();
            }
            b1Var.n(i10, Integer.valueOf(g(bArr, i11)));
            return i11 + 4;
        }
        b1 b1VarK = b1.k();
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            int iH2 = H(bArr, i11, aVar);
            i15 = aVar.f11723a;
            if (i15 == i14) {
                i11 = iH2;
                break;
            }
            i11 = F(i15, bArr, iH2, i12, b1VarK, aVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw InvalidProtocolBufferException.h();
        }
        b1Var.n(i10, b1VarK);
        return i11;
    }

    static int G(int i10, byte[] bArr, int i11, a aVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            aVar.f11723a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            aVar.f11723a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            aVar.f11723a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            aVar.f11723a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                aVar.f11723a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int H(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return G(b10, bArr, i11, aVar);
        }
        aVar.f11723a = b10;
        return i11;
    }

    static int I(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        u uVar = (u) dVar;
        int iH = H(bArr, i11, aVar);
        uVar.F(aVar.f11723a);
        while (iH < i12) {
            int iH2 = H(bArr, iH, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iH = H(bArr, iH2, aVar);
            uVar.F(aVar.f11723a);
        }
        return iH;
    }

    static int J(long j10, byte[] bArr, int i10, a aVar) {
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
        aVar.f11724b = j11;
        return i11;
    }

    static int K(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 < 0) {
            return J(j10, bArr, i11, aVar);
        }
        aVar.f11724b = j10;
        return i11;
    }

    static int L(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        z zVar = (z) dVar;
        int iK = K(bArr, i11, aVar);
        zVar.e(aVar.f11724b);
        while (iK < i12) {
            int iH = H(bArr, iK, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iK = K(bArr, iH, aVar);
            zVar.e(aVar.f11724b);
        }
        return iK;
    }

    static int M(Object obj, v0 v0Var, byte[] bArr, int i10, int i11, int i12, a aVar) {
        int iF0 = ((k0) v0Var).f0(obj, bArr, i10, i11, i12, aVar);
        aVar.f11725c = obj;
        return iF0;
    }

    static int N(Object obj, v0 v0Var, byte[] bArr, int i10, int i11, a aVar) throws InvalidProtocolBufferException {
        int iG = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iG = G(i12, bArr, iG, aVar);
            i12 = aVar.f11723a;
        }
        int i13 = iG;
        if (i12 < 0 || i12 > i11 - i13) {
            throw InvalidProtocolBufferException.m();
        }
        int i14 = i13 + i12;
        v0Var.h(obj, bArr, i13, i14, aVar);
        aVar.f11725c = obj;
        return i14;
    }

    static int a(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        f fVar = (f) dVar;
        int iK = K(bArr, i11, aVar);
        fVar.e(aVar.f11724b != 0);
        while (iK < i12) {
            int iH = H(bArr, iK, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iK = K(bArr, iH, aVar);
            fVar.e(aVar.f11724b != 0);
        }
        return iK;
    }

    static int b(byte[] bArr, int i10, a aVar) throws InvalidProtocolBufferException {
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 > bArr.length - iH) {
            throw InvalidProtocolBufferException.m();
        }
        if (i11 == 0) {
            aVar.f11725c = ByteString.f11589a;
            return iH;
        }
        aVar.f11725c = ByteString.i(bArr, iH, i11);
        return iH + i11;
    }

    static int c(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iH = H(bArr, i11, aVar);
        int i13 = aVar.f11723a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 > bArr.length - iH) {
            throw InvalidProtocolBufferException.m();
        }
        if (i13 == 0) {
            dVar.add(ByteString.f11589a);
        } else {
            dVar.add(ByteString.i(bArr, iH, i13));
            iH += i13;
        }
        while (iH < i12) {
            int iH2 = H(bArr, iH, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iH = H(bArr, iH2, aVar);
            int i14 = aVar.f11723a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 > bArr.length - iH) {
                throw InvalidProtocolBufferException.m();
            }
            if (i14 == 0) {
                dVar.add(ByteString.f11589a);
            } else {
                dVar.add(ByteString.i(bArr, iH, i14));
                iH += i14;
            }
        }
        return iH;
    }

    static double d(byte[] bArr, int i10) {
        return Double.longBitsToDouble(i(bArr, i10));
    }

    static int e(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        k kVar = (k) dVar;
        kVar.e(d(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iH = H(bArr, i13, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            kVar.e(d(bArr, iH));
            i13 = iH + 8;
        }
        return i13;
    }

    static int f(int i10, byte[] bArr, int i11, int i12, Object obj, h0 h0Var, a1 a1Var, a aVar) {
        aVar.f11726d.a(h0Var, i10 >>> 3);
        return F(i10, bArr, i11, i12, k0.v(obj), aVar);
    }

    static int g(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int h(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        u uVar = (u) dVar;
        uVar.F(g(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iH = H(bArr, i13, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            uVar.F(g(bArr, iH));
            i13 = iH + 4;
        }
        return i13;
    }

    static long i(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    static int j(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        z zVar = (z) dVar;
        zVar.e(i(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iH = H(bArr, i13, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            zVar.e(i(bArr, iH));
            i13 = iH + 8;
        }
        return i13;
    }

    static float k(byte[] bArr, int i10) {
        return Float.intBitsToFloat(g(bArr, i10));
    }

    static int l(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        s sVar = (s) dVar;
        sVar.e(k(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iH = H(bArr, i13, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            sVar.e(k(bArr, iH));
            i13 = iH + 4;
        }
        return i13;
    }

    static int m(v0 v0Var, byte[] bArr, int i10, int i11, int i12, a aVar) {
        Object objF = v0Var.f();
        int iM = M(objF, v0Var, bArr, i10, i11, i12, aVar);
        v0Var.b(objF);
        aVar.f11725c = objF;
        return iM;
    }

    static int n(v0 v0Var, int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        int i13 = (i10 & (-8)) | 4;
        int iM = m(v0Var, bArr, i11, i12, i13, aVar);
        dVar.add(aVar.f11725c);
        while (iM < i12) {
            int iH = H(bArr, iM, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iM = m(v0Var, bArr, iH, i12, i13, aVar);
            dVar.add(aVar.f11725c);
        }
        return iM;
    }

    static int o(v0 v0Var, byte[] bArr, int i10, int i11, a aVar) throws InvalidProtocolBufferException {
        Object objF = v0Var.f();
        int iN = N(objF, v0Var, bArr, i10, i11, aVar);
        v0Var.b(objF);
        aVar.f11725c = objF;
        return iN;
    }

    static int p(v0 v0Var, int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iO = o(v0Var, bArr, i11, i12, aVar);
        dVar.add(aVar.f11725c);
        while (iO < i12) {
            int iH = H(bArr, iO, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iO = o(v0Var, bArr, iH, i12, aVar);
            dVar.add(aVar.f11725c);
        }
        return iO;
    }

    static int q(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        f fVar = (f) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            iH = K(bArr, iH, aVar);
            fVar.e(aVar.f11724b != 0);
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int r(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        k kVar = (k) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            kVar.e(d(bArr, iH));
            iH += 8;
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int s(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        u uVar = (u) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            uVar.F(g(bArr, iH));
            iH += 4;
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int t(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        z zVar = (z) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            zVar.e(i(bArr, iH));
            iH += 8;
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int u(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        s sVar = (s) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            sVar.e(k(bArr, iH));
            iH += 4;
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int v(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        u uVar = (u) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            iH = H(bArr, iH, aVar);
            uVar.F(h.b(aVar.f11723a));
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int w(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        z zVar = (z) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            iH = K(bArr, iH, aVar);
            zVar.e(h.c(aVar.f11724b));
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int x(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        u uVar = (u) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            iH = H(bArr, iH, aVar);
            uVar.F(aVar.f11723a);
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int y(byte[] bArr, int i10, v.d dVar, a aVar) throws InvalidProtocolBufferException {
        z zVar = (z) dVar;
        int iH = H(bArr, i10, aVar);
        int i11 = aVar.f11723a + iH;
        while (iH < i11) {
            iH = K(bArr, iH, aVar);
            zVar.e(aVar.f11724b);
        }
        if (iH == i11) {
            return iH;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int z(int i10, byte[] bArr, int i11, int i12, v.d dVar, a aVar) {
        u uVar = (u) dVar;
        int iH = H(bArr, i11, aVar);
        uVar.F(h.b(aVar.f11723a));
        while (iH < i12) {
            int iH2 = H(bArr, iH, aVar);
            if (i10 != aVar.f11723a) {
                break;
            }
            iH = H(bArr, iH2, aVar);
            uVar.F(h.b(aVar.f11723a));
        }
        return iH;
    }
}
