package com.google.protobuf;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f12669f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    i f12673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12674e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f12675g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f12676h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f12677i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f12678j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f12679k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f12680l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f12681m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f12682n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f12683o;

        private void R() {
            int i10 = this.f12677i + this.f12678j;
            this.f12677i = i10;
            int i11 = i10 - this.f12680l;
            int i12 = this.f12683o;
            if (i11 <= i12) {
                this.f12678j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f12678j = i13;
            this.f12677i = i10 - i13;
        }

        private void T() throws InvalidProtocolBufferException {
            if (this.f12677i - this.f12679k >= 10) {
                U();
            } else {
                V();
            }
        }

        private void U() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f12675g;
                int i11 = this.f12679k;
                this.f12679k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void V() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.protobuf.h
        public long A() {
            return N();
        }

        @Override // com.google.protobuf.h
        public int B() {
            return h.c(O());
        }

        @Override // com.google.protobuf.h
        public long C() {
            return h.d(P());
        }

        @Override // com.google.protobuf.h
        public String D() throws InvalidProtocolBufferException {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f12677i;
                int i11 = this.f12679k;
                if (iO <= i10 - i11) {
                    String str = new String(this.f12675g, i11, iO, v.f12798b);
                    this.f12679k += iO;
                    return str;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.protobuf.h
        public String E() throws InvalidProtocolBufferException {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f12677i;
                int i11 = this.f12679k;
                if (iO <= i10 - i11) {
                    String strH = Utf8.h(this.f12675g, i11, iO);
                    this.f12679k += iO;
                    return strH;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.protobuf.h
        public int F() throws InvalidProtocolBufferException {
            if (f()) {
                this.f12681m = 0;
                return 0;
            }
            int iO = O();
            this.f12681m = iO;
            if (WireFormat.a(iO) != 0) {
                return this.f12681m;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.protobuf.h
        public int G() {
            return O();
        }

        @Override // com.google.protobuf.h
        public long H() {
            return P();
        }

        @Override // com.google.protobuf.h
        public boolean I(int i10) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i10);
            if (iB == 0) {
                T();
                return true;
            }
            if (iB == 1) {
                S(8);
                return true;
            }
            if (iB == 2) {
                S(O());
                return true;
            }
            if (iB == 3) {
                J();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            S(4);
            return true;
        }

        public byte K() throws InvalidProtocolBufferException {
            int i10 = this.f12679k;
            if (i10 == this.f12677i) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f12675g;
            this.f12679k = i10 + 1;
            return bArr[i10];
        }

        public byte[] L(int i10) throws InvalidProtocolBufferException {
            if (i10 > 0) {
                int i11 = this.f12677i;
                int i12 = this.f12679k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f12679k = i13;
                    return Arrays.copyOfRange(this.f12675g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.m();
            }
            if (i10 == 0) {
                return v.f12800d;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int M() throws InvalidProtocolBufferException {
            int i10 = this.f12679k;
            if (this.f12677i - i10 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f12675g;
            this.f12679k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public long N() throws InvalidProtocolBufferException {
            int i10 = this.f12679k;
            if (this.f12677i - i10 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f12675g;
            this.f12679k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int O() {
            int i10;
            int i11 = this.f12679k;
            int i12 = this.f12677i;
            if (i12 != i11) {
                byte[] bArr = this.f12675g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f12679k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f12679k = i14;
                    return i10;
                }
            }
            return (int) Q();
        }

        public long P() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f12679k;
            int i11 = this.f12677i;
            if (i11 != i10) {
                byte[] bArr = this.f12675g;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f12679k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f12679k = i13;
                    return j10;
                }
            }
            return Q();
        }

        long Q() throws InvalidProtocolBufferException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bK = K();
                j10 |= ((long) (bK & 127)) << i10;
                if ((bK & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void S(int i10) throws InvalidProtocolBufferException {
            if (i10 >= 0) {
                int i11 = this.f12677i;
                int i12 = this.f12679k;
                if (i10 <= i11 - i12) {
                    this.f12679k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.protobuf.h
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f12681m != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.protobuf.h
        public int e() {
            return this.f12679k - this.f12680l;
        }

        @Override // com.google.protobuf.h
        public boolean f() {
            return this.f12679k == this.f12677i;
        }

        @Override // com.google.protobuf.h
        public void n(int i10) {
            this.f12683o = i10;
            R();
        }

        @Override // com.google.protobuf.h
        public int o(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iE = i10 + e();
            if (iE < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i11 = this.f12683o;
            if (iE > i11) {
                throw InvalidProtocolBufferException.m();
            }
            this.f12683o = iE;
            R();
            return i11;
        }

        @Override // com.google.protobuf.h
        public boolean p() {
            return P() != 0;
        }

        @Override // com.google.protobuf.h
        public ByteString q() {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f12677i;
                int i11 = this.f12679k;
                if (iO <= i10 - i11) {
                    ByteString byteStringK = (this.f12676h && this.f12682n) ? ByteString.K(this.f12675g, i11, iO) : ByteString.m(this.f12675g, i11, iO);
                    this.f12679k += iO;
                    return byteStringK;
                }
            }
            return iO == 0 ? ByteString.f12478a : ByteString.J(L(iO));
        }

        @Override // com.google.protobuf.h
        public double r() {
            return Double.longBitsToDouble(N());
        }

        @Override // com.google.protobuf.h
        public int s() {
            return O();
        }

        @Override // com.google.protobuf.h
        public int t() {
            return M();
        }

        @Override // com.google.protobuf.h
        public long u() {
            return N();
        }

        @Override // com.google.protobuf.h
        public float v() {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.protobuf.h
        public int w() {
            return O();
        }

        @Override // com.google.protobuf.h
        public long x() {
            return P();
        }

        @Override // com.google.protobuf.h
        public int z() {
            return M();
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f12683o = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f12675g = bArr;
            this.f12677i = i11 + i10;
            this.f12679k = i10;
            this.f12680l = i10;
            this.f12676h = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f12684g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f12685h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f12686i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f12687j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f12688k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f12689l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f12690m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f12691n;

        private static int K(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e10) {
                e10.j();
                throw e10;
            }
        }

        private static int L(InputStream inputStream, byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (InvalidProtocolBufferException e10) {
                e10.j();
                throw e10;
            }
        }

        private ByteString M(int i10) throws IOException {
            byte[] bArrP = P(i10);
            if (bArrP != null) {
                return ByteString.l(bArrP);
            }
            int i11 = this.f12688k;
            int i12 = this.f12686i;
            int length = i12 - i11;
            this.f12690m += i12;
            this.f12688k = 0;
            this.f12686i = 0;
            List<byte[]> listQ = Q(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f12685h, i11, bArr, 0, length);
            for (byte[] bArr2 : listQ) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.J(bArr);
        }

        private byte[] O(int i10, boolean z10) throws IOException {
            byte[] bArrP = P(i10);
            if (bArrP != null) {
                return z10 ? (byte[]) bArrP.clone() : bArrP;
            }
            int i11 = this.f12688k;
            int i12 = this.f12686i;
            int length = i12 - i11;
            this.f12690m += i12;
            this.f12688k = 0;
            this.f12686i = 0;
            List<byte[]> listQ = Q(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f12685h, i11, bArr, 0, length);
            for (byte[] bArr2 : listQ) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] P(int i10) throws InvalidProtocolBufferException {
            if (i10 == 0) {
                return v.f12800d;
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = this.f12690m;
            int i12 = this.f12688k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f12672c > 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i14 = this.f12691n;
            if (i13 > i14) {
                Z((i14 - i11) - i12);
                throw InvalidProtocolBufferException.m();
            }
            int i15 = this.f12686i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > K(this.f12684g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f12685h, this.f12688k, bArr, 0, i15);
            this.f12690m += this.f12686i;
            this.f12688k = 0;
            this.f12686i = 0;
            while (i15 < i10) {
                int iL = L(this.f12684g, bArr, i15, i10 - i15);
                if (iL == -1) {
                    throw InvalidProtocolBufferException.m();
                }
                this.f12690m += iL;
                i15 += iL;
            }
            return bArr;
        }

        private List Q(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, BlockstoreClient.MAX_SIZE);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f12684g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw InvalidProtocolBufferException.m();
                    }
                    this.f12690m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void W() {
            int i10 = this.f12686i + this.f12687j;
            this.f12686i = i10;
            int i11 = this.f12690m + i10;
            int i12 = this.f12691n;
            if (i11 <= i12) {
                this.f12687j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f12687j = i13;
            this.f12686i = i10 - i13;
        }

        private void X(int i10) throws InvalidProtocolBufferException {
            if (e0(i10)) {
                return;
            }
            if (i10 <= (this.f12672c - this.f12690m) - this.f12688k) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.l();
        }

        private static long Y(InputStream inputStream, long j10) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j10);
            } catch (InvalidProtocolBufferException e10) {
                e10.j();
                throw e10;
            }
        }

        private void a0(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = this.f12690m;
            int i12 = this.f12688k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f12691n;
            if (i13 > i14) {
                Z((i14 - i11) - i12);
                throw InvalidProtocolBufferException.m();
            }
            this.f12690m = i11 + i12;
            int i15 = this.f12686i - i12;
            this.f12686i = 0;
            this.f12688k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jY = Y(this.f12684g, j10);
                    if (jY < 0 || jY > j10) {
                        throw new IllegalStateException(this.f12684g.getClass() + "#skip returned invalid result: " + jY + "\nThe InputStream implementation is buggy.");
                    }
                    if (jY == 0) {
                        break;
                    } else {
                        i15 += (int) jY;
                    }
                } catch (Throwable th) {
                    this.f12690m += i15;
                    W();
                    throw th;
                }
            }
            this.f12690m += i15;
            W();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f12686i;
            int i17 = i16 - this.f12688k;
            this.f12688k = i16;
            X(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f12686i;
                if (i18 <= i19) {
                    this.f12688k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f12688k = i19;
                    X(1);
                }
            }
        }

        private void b0() throws InvalidProtocolBufferException {
            if (this.f12686i - this.f12688k >= 10) {
                c0();
            } else {
                d0();
            }
        }

        private void c0() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f12685h;
                int i11 = this.f12688k;
                this.f12688k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void d0() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (N() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private boolean e0(int i10) throws InvalidProtocolBufferException {
            int i11 = this.f12688k;
            int i12 = i11 + i10;
            int i13 = this.f12686i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f12672c;
            int i15 = this.f12690m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f12691n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f12685h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f12690m += i11;
                this.f12686i -= i11;
                this.f12688k = 0;
            }
            InputStream inputStream = this.f12684g;
            byte[] bArr2 = this.f12685h;
            int i16 = this.f12686i;
            int iL = L(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f12672c - this.f12690m) - i16));
            if (iL == 0 || iL < -1 || iL > this.f12685h.length) {
                throw new IllegalStateException(this.f12684g.getClass() + "#read(byte[]) returned invalid result: " + iL + "\nThe InputStream implementation is buggy.");
            }
            if (iL <= 0) {
                return false;
            }
            this.f12686i += iL;
            W();
            if (this.f12686i >= i10) {
                return true;
            }
            return e0(i10);
        }

        @Override // com.google.protobuf.h
        public long A() {
            return S();
        }

        @Override // com.google.protobuf.h
        public int B() {
            return h.c(T());
        }

        @Override // com.google.protobuf.h
        public long C() {
            return h.d(U());
        }

        @Override // com.google.protobuf.h
        public String D() throws InvalidProtocolBufferException {
            int iT = T();
            if (iT > 0) {
                int i10 = this.f12686i;
                int i11 = this.f12688k;
                if (iT <= i10 - i11) {
                    String str = new String(this.f12685h, i11, iT, v.f12798b);
                    this.f12688k += iT;
                    return str;
                }
            }
            if (iT == 0) {
                return "";
            }
            if (iT < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (iT > this.f12686i) {
                return new String(O(iT, false), v.f12798b);
            }
            X(iT);
            String str2 = new String(this.f12685h, this.f12688k, iT, v.f12798b);
            this.f12688k += iT;
            return str2;
        }

        @Override // com.google.protobuf.h
        public String E() throws IOException {
            byte[] bArrO;
            int iT = T();
            int i10 = this.f12688k;
            int i11 = this.f12686i;
            if (iT <= i11 - i10 && iT > 0) {
                bArrO = this.f12685h;
                this.f12688k = i10 + iT;
            } else {
                if (iT == 0) {
                    return "";
                }
                if (iT < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                i10 = 0;
                if (iT <= i11) {
                    X(iT);
                    bArrO = this.f12685h;
                    this.f12688k = iT;
                } else {
                    bArrO = O(iT, false);
                }
            }
            return Utf8.h(bArrO, i10, iT);
        }

        @Override // com.google.protobuf.h
        public int F() throws InvalidProtocolBufferException {
            if (f()) {
                this.f12689l = 0;
                return 0;
            }
            int iT = T();
            this.f12689l = iT;
            if (WireFormat.a(iT) != 0) {
                return this.f12689l;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.protobuf.h
        public int G() {
            return T();
        }

        @Override // com.google.protobuf.h
        public long H() {
            return U();
        }

        @Override // com.google.protobuf.h
        public boolean I(int i10) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i10);
            if (iB == 0) {
                b0();
                return true;
            }
            if (iB == 1) {
                Z(8);
                return true;
            }
            if (iB == 2) {
                Z(T());
                return true;
            }
            if (iB == 3) {
                J();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            Z(4);
            return true;
        }

        public byte N() throws InvalidProtocolBufferException {
            if (this.f12688k == this.f12686i) {
                X(1);
            }
            byte[] bArr = this.f12685h;
            int i10 = this.f12688k;
            this.f12688k = i10 + 1;
            return bArr[i10];
        }

        public int R() throws InvalidProtocolBufferException {
            int i10 = this.f12688k;
            if (this.f12686i - i10 < 4) {
                X(4);
                i10 = this.f12688k;
            }
            byte[] bArr = this.f12685h;
            this.f12688k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public long S() throws InvalidProtocolBufferException {
            int i10 = this.f12688k;
            if (this.f12686i - i10 < 8) {
                X(8);
                i10 = this.f12688k;
            }
            byte[] bArr = this.f12685h;
            this.f12688k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int T() {
            int i10;
            int i11 = this.f12688k;
            int i12 = this.f12686i;
            if (i12 != i11) {
                byte[] bArr = this.f12685h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f12688k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f12688k = i14;
                    return i10;
                }
            }
            return (int) V();
        }

        public long U() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f12688k;
            int i11 = this.f12686i;
            if (i11 != i10) {
                byte[] bArr = this.f12685h;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f12688k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f12688k = i13;
                    return j10;
                }
            }
            return V();
        }

        long V() throws InvalidProtocolBufferException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bN = N();
                j10 |= ((long) (bN & 127)) << i10;
                if ((bN & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void Z(int i10) throws InvalidProtocolBufferException {
            int i11 = this.f12686i;
            int i12 = this.f12688k;
            if (i10 > i11 - i12 || i10 < 0) {
                a0(i10);
            } else {
                this.f12688k = i12 + i10;
            }
        }

        @Override // com.google.protobuf.h
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f12689l != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.protobuf.h
        public int e() {
            return this.f12690m + this.f12688k;
        }

        @Override // com.google.protobuf.h
        public boolean f() {
            return this.f12688k == this.f12686i && !e0(1);
        }

        @Override // com.google.protobuf.h
        public void n(int i10) {
            this.f12691n = i10;
            W();
        }

        @Override // com.google.protobuf.h
        public int o(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = i10 + this.f12690m + this.f12688k;
            int i12 = this.f12691n;
            if (i11 > i12) {
                throw InvalidProtocolBufferException.m();
            }
            this.f12691n = i11;
            W();
            return i12;
        }

        @Override // com.google.protobuf.h
        public boolean p() {
            return U() != 0;
        }

        @Override // com.google.protobuf.h
        public ByteString q() throws InvalidProtocolBufferException {
            int iT = T();
            int i10 = this.f12686i;
            int i11 = this.f12688k;
            if (iT <= i10 - i11 && iT > 0) {
                ByteString byteStringM = ByteString.m(this.f12685h, i11, iT);
                this.f12688k += iT;
                return byteStringM;
            }
            if (iT == 0) {
                return ByteString.f12478a;
            }
            if (iT >= 0) {
                return M(iT);
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.protobuf.h
        public double r() {
            return Double.longBitsToDouble(S());
        }

        @Override // com.google.protobuf.h
        public int s() {
            return T();
        }

        @Override // com.google.protobuf.h
        public int t() {
            return R();
        }

        @Override // com.google.protobuf.h
        public long u() {
            return S();
        }

        @Override // com.google.protobuf.h
        public float v() {
            return Float.intBitsToFloat(R());
        }

        @Override // com.google.protobuf.h
        public int w() {
            return T();
        }

        @Override // com.google.protobuf.h
        public long x() {
            return U();
        }

        @Override // com.google.protobuf.h
        public int z() {
            return R();
        }

        private c(InputStream inputStream, int i10) {
            super();
            this.f12691n = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            v.b(inputStream, "input");
            this.f12684g = inputStream;
            this.f12685h = new byte[i10];
            this.f12686i = 0;
            this.f12688k = 0;
            this.f12690m = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ByteBuffer f12692g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f12693h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f12694i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f12695j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f12696k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f12697l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f12698m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f12699n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f12700o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f12701p;

        private int K(long j10) {
            return (int) (j10 - this.f12694i);
        }

        static boolean L() {
            return i1.J();
        }

        private void S() {
            long j10 = this.f12695j + ((long) this.f12698m);
            this.f12695j = j10;
            int i10 = (int) (j10 - this.f12697l);
            int i11 = this.f12701p;
            if (i10 <= i11) {
                this.f12698m = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f12698m = i12;
            this.f12695j = j10 - ((long) i12);
        }

        private int T() {
            return (int) (this.f12695j - this.f12696k);
        }

        private void V() throws InvalidProtocolBufferException {
            if (T() >= 10) {
                W();
            } else {
                X();
            }
        }

        private void W() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                long j10 = this.f12696k;
                this.f12696k = 1 + j10;
                if (i1.w(j10) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void X() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (M() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private ByteBuffer Y(long j10, long j11) {
            int iPosition = this.f12692g.position();
            int iLimit = this.f12692g.limit();
            ByteBuffer byteBuffer = this.f12692g;
            try {
                try {
                    byteBuffer.position(K(j10));
                    byteBuffer.limit(K(j11));
                    ByteBuffer byteBufferSlice = this.f12692g.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException e10) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionM = InvalidProtocolBufferException.m();
                    invalidProtocolBufferExceptionM.initCause(e10);
                    throw invalidProtocolBufferExceptionM;
                }
            } catch (Throwable th) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th;
            }
        }

        @Override // com.google.protobuf.h
        public long A() {
            return O();
        }

        @Override // com.google.protobuf.h
        public int B() {
            return h.c(P());
        }

        @Override // com.google.protobuf.h
        public long C() {
            return h.d(Q());
        }

        @Override // com.google.protobuf.h
        public String D() throws InvalidProtocolBufferException {
            int iP = P();
            if (iP <= 0 || iP > T()) {
                if (iP == 0) {
                    return "";
                }
                if (iP < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = new byte[iP];
            long j10 = iP;
            i1.p(this.f12696k, bArr, 0L, j10);
            String str = new String(bArr, v.f12798b);
            this.f12696k += j10;
            return str;
        }

        @Override // com.google.protobuf.h
        public String E() throws InvalidProtocolBufferException {
            int iP = P();
            if (iP > 0 && iP <= T()) {
                String strG = Utf8.g(this.f12692g, K(this.f12696k), iP);
                this.f12696k += (long) iP;
                return strG;
            }
            if (iP == 0) {
                return "";
            }
            if (iP <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.protobuf.h
        public int F() throws InvalidProtocolBufferException {
            if (f()) {
                this.f12699n = 0;
                return 0;
            }
            int iP = P();
            this.f12699n = iP;
            if (WireFormat.a(iP) != 0) {
                return this.f12699n;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.protobuf.h
        public int G() {
            return P();
        }

        @Override // com.google.protobuf.h
        public long H() {
            return Q();
        }

        @Override // com.google.protobuf.h
        public boolean I(int i10) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i10);
            if (iB == 0) {
                V();
                return true;
            }
            if (iB == 1) {
                U(8);
                return true;
            }
            if (iB == 2) {
                U(P());
                return true;
            }
            if (iB == 3) {
                J();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            U(4);
            return true;
        }

        public byte M() throws InvalidProtocolBufferException {
            long j10 = this.f12696k;
            if (j10 == this.f12695j) {
                throw InvalidProtocolBufferException.m();
            }
            this.f12696k = 1 + j10;
            return i1.w(j10);
        }

        public int N() throws InvalidProtocolBufferException {
            long j10 = this.f12696k;
            if (this.f12695j - j10 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            this.f12696k = 4 + j10;
            return ((i1.w(j10 + 3) & 255) << 24) | (i1.w(j10) & 255) | ((i1.w(1 + j10) & 255) << 8) | ((i1.w(2 + j10) & 255) << 16);
        }

        public long O() throws InvalidProtocolBufferException {
            long j10 = this.f12696k;
            if (this.f12695j - j10 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            this.f12696k = 8 + j10;
            return ((((long) i1.w(j10 + 7)) & 255) << 56) | (((long) i1.w(j10)) & 255) | ((((long) i1.w(1 + j10)) & 255) << 8) | ((((long) i1.w(2 + j10)) & 255) << 16) | ((((long) i1.w(3 + j10)) & 255) << 24) | ((((long) i1.w(4 + j10)) & 255) << 32) | ((((long) i1.w(5 + j10)) & 255) << 40) | ((((long) i1.w(6 + j10)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.protobuf.i1.w(r3) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int P() {
            /*
                r9 = this;
                long r0 = r9.f12696k
                long r2 = r9.f12695j
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = com.google.protobuf.i1.w(r0)
                if (r4 < 0) goto L16
                r9.f12696k = r2
                return r4
            L16:
                long r5 = r9.f12695j
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = com.google.protobuf.i1.w(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.i1.w(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.i1.w(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.i1.w(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.i1.w(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.i1.w(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.i1.w(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.google.protobuf.i1.w(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.google.protobuf.i1.w(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.R()
                int r0 = (int) r0
                return r0
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r9.f12696k = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.h.d.P():int");
        }

        public long Q() {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.f12696k;
            if (this.f12695j != j13) {
                long j14 = 1 + j13;
                byte bW = i1.w(j13);
                if (bW >= 0) {
                    this.f12696k = j14;
                    return bW;
                }
                if (this.f12695j - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iW = (i1.w(j14) << 7) ^ bW;
                    if (iW >= 0) {
                        long j16 = 3 + j13;
                        int iW2 = iW ^ (i1.w(j15) << 14);
                        if (iW2 >= 0) {
                            j10 = iW2 ^ 16256;
                            j15 = j16;
                        } else {
                            j15 = 4 + j13;
                            int iW3 = iW2 ^ (i1.w(j16) << 21);
                            if (iW3 < 0) {
                                i10 = (-2080896) ^ iW3;
                            } else {
                                long j17 = 5 + j13;
                                long jW = ((long) iW3) ^ (((long) i1.w(j15)) << 28);
                                if (jW >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j18 = 6 + j13;
                                    long jW2 = jW ^ (((long) i1.w(j17)) << 35);
                                    if (jW2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j17 = 7 + j13;
                                        jW = jW2 ^ (((long) i1.w(j18)) << 42);
                                        if (jW >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j13;
                                            jW2 = jW ^ (((long) i1.w(j17)) << 49);
                                            if (jW2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j19 = j13 + 9;
                                                long jW3 = (jW2 ^ (((long) i1.w(j18)) << 56)) ^ 71499008037633920L;
                                                if (jW3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (i1.w(j19) >= 0) {
                                                        j15 = j20;
                                                        j10 = jW3;
                                                    }
                                                } else {
                                                    j10 = jW3;
                                                    j15 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jW2;
                                    j15 = j18;
                                }
                                j10 = j12 ^ jW;
                                j15 = j17;
                            }
                        }
                        this.f12696k = j15;
                        return j10;
                    }
                    i10 = iW ^ (-128);
                    j10 = i10;
                    this.f12696k = j15;
                    return j10;
                }
            }
            return R();
        }

        long R() throws InvalidProtocolBufferException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM = M();
                j10 |= ((long) (bM & 127)) << i10;
                if ((bM & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void U(int i10) throws InvalidProtocolBufferException {
            if (i10 >= 0 && i10 <= T()) {
                this.f12696k += (long) i10;
            } else {
                if (i10 >= 0) {
                    throw InvalidProtocolBufferException.m();
                }
                throw InvalidProtocolBufferException.g();
            }
        }

        @Override // com.google.protobuf.h
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f12699n != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.protobuf.h
        public int e() {
            return (int) (this.f12696k - this.f12697l);
        }

        @Override // com.google.protobuf.h
        public boolean f() {
            return this.f12696k == this.f12695j;
        }

        @Override // com.google.protobuf.h
        public void n(int i10) {
            this.f12701p = i10;
            S();
        }

        @Override // com.google.protobuf.h
        public int o(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iE = i10 + e();
            int i11 = this.f12701p;
            if (iE > i11) {
                throw InvalidProtocolBufferException.m();
            }
            this.f12701p = iE;
            S();
            return i11;
        }

        @Override // com.google.protobuf.h
        public boolean p() {
            return Q() != 0;
        }

        @Override // com.google.protobuf.h
        public ByteString q() throws InvalidProtocolBufferException {
            int iP = P();
            if (iP <= 0 || iP > T()) {
                if (iP == 0) {
                    return ByteString.f12478a;
                }
                if (iP < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.m();
            }
            if (this.f12693h && this.f12700o) {
                long j10 = this.f12696k;
                long j11 = iP;
                ByteBuffer byteBufferY = Y(j10, j10 + j11);
                this.f12696k += j11;
                return ByteString.I(byteBufferY);
            }
            byte[] bArr = new byte[iP];
            long j12 = iP;
            i1.p(this.f12696k, bArr, 0L, j12);
            this.f12696k += j12;
            return ByteString.J(bArr);
        }

        @Override // com.google.protobuf.h
        public double r() {
            return Double.longBitsToDouble(O());
        }

        @Override // com.google.protobuf.h
        public int s() {
            return P();
        }

        @Override // com.google.protobuf.h
        public int t() {
            return N();
        }

        @Override // com.google.protobuf.h
        public long u() {
            return O();
        }

        @Override // com.google.protobuf.h
        public float v() {
            return Float.intBitsToFloat(N());
        }

        @Override // com.google.protobuf.h
        public int w() {
            return P();
        }

        @Override // com.google.protobuf.h
        public long x() {
            return Q();
        }

        @Override // com.google.protobuf.h
        public int z() {
            return N();
        }

        private d(ByteBuffer byteBuffer, boolean z10) {
            super();
            this.f12701p = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f12692g = byteBuffer;
            long jK = i1.k(byteBuffer);
            this.f12694i = jK;
            this.f12695j = ((long) byteBuffer.limit()) + jK;
            long jPosition = jK + ((long) byteBuffer.position());
            this.f12696k = jPosition;
            this.f12697l = jPosition;
            this.f12693h = z10;
        }
    }

    public static int c(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static h g(InputStream inputStream) {
        return h(inputStream, BlockstoreClient.MAX_SIZE);
    }

    public static h h(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? k(v.f12800d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static h i(ByteBuffer byteBuffer) {
        return j(byteBuffer, false);
    }

    static h j(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return m(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z10);
        }
        if (byteBuffer.isDirect() && d.L()) {
            return new d(byteBuffer, z10);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return m(bArr, 0, iRemaining, true);
    }

    public static h k(byte[] bArr) {
        return l(bArr, 0, bArr.length);
    }

    public static h l(byte[] bArr, int i10, int i11) {
        return m(bArr, i10, i11, false);
    }

    static h m(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.o(i11);
            return bVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int y(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferException.m();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferException.m();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw InvalidProtocolBufferException.f();
    }

    public abstract long A();

    public abstract int B();

    public abstract long C();

    public abstract String D();

    public abstract String E();

    public abstract int F();

    public abstract int G();

    public abstract long H();

    public abstract boolean I(int i10);

    public void J() throws InvalidProtocolBufferException {
        boolean zI;
        do {
            int iF = F();
            if (iF == 0) {
                return;
            }
            b();
            this.f12670a++;
            zI = I(iF);
            this.f12670a--;
        } while (zI);
    }

    public abstract void a(int i10);

    public void b() throws InvalidProtocolBufferException {
        if (this.f12670a >= this.f12671b) {
            throw InvalidProtocolBufferException.i();
        }
    }

    public abstract int e();

    public abstract boolean f();

    public abstract void n(int i10);

    public abstract int o(int i10);

    public abstract boolean p();

    public abstract ByteString q();

    public abstract double r();

    public abstract int s();

    public abstract int t();

    public abstract long u();

    public abstract float v();

    public abstract int w();

    public abstract long x();

    public abstract int z();

    private h() {
        this.f12671b = f12669f;
        this.f12672c = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f12674e = false;
    }
}
