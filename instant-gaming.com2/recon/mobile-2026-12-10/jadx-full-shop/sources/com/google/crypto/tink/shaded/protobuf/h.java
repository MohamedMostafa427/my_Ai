package com.google.crypto.tink.shaded.protobuf;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f11753f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f11754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    i f11757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11758e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f11759g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f11760h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f11761i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f11762j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f11763k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f11764l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f11765m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f11766n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f11767o;

        private void M() {
            int i10 = this.f11761i + this.f11762j;
            this.f11761i = i10;
            int i11 = i10 - this.f11764l;
            int i12 = this.f11767o;
            if (i11 <= i12) {
                this.f11762j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f11762j = i13;
            this.f11761i = i10 - i13;
        }

        private void P() throws InvalidProtocolBufferException {
            if (this.f11761i - this.f11763k >= 10) {
                Q();
            } else {
                R();
            }
        }

        private void Q() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f11759g;
                int i11 = this.f11763k;
                this.f11763k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void R() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (F() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public String A() throws InvalidProtocolBufferException {
            int iJ = J();
            if (iJ > 0) {
                int i10 = this.f11761i;
                int i11 = this.f11763k;
                if (iJ <= i10 - i11) {
                    String strE = Utf8.e(this.f11759g, i11, iJ);
                    this.f11763k += iJ;
                    return strE;
                }
            }
            if (iJ == 0) {
                return "";
            }
            if (iJ <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int B() throws InvalidProtocolBufferException {
            if (e()) {
                this.f11765m = 0;
                return 0;
            }
            int iJ = J();
            this.f11765m = iJ;
            if (WireFormat.a(iJ) != 0) {
                return this.f11765m;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int C() {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long D() {
            return K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public boolean E(int i10) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i10);
            if (iB == 0) {
                P();
                return true;
            }
            if (iB == 1) {
                O(8);
                return true;
            }
            if (iB == 2) {
                O(J());
                return true;
            }
            if (iB == 3) {
                N();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            O(4);
            return true;
        }

        public byte F() throws InvalidProtocolBufferException {
            int i10 = this.f11763k;
            if (i10 == this.f11761i) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f11759g;
            this.f11763k = i10 + 1;
            return bArr[i10];
        }

        public byte[] G(int i10) throws InvalidProtocolBufferException {
            if (i10 > 0) {
                int i11 = this.f11761i;
                int i12 = this.f11763k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f11763k = i13;
                    return Arrays.copyOfRange(this.f11759g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.m();
            }
            if (i10 == 0) {
                return v.f11831d;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int H() throws InvalidProtocolBufferException {
            int i10 = this.f11763k;
            if (this.f11761i - i10 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f11759g;
            this.f11763k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public long I() throws InvalidProtocolBufferException {
            int i10 = this.f11763k;
            if (this.f11761i - i10 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f11759g;
            this.f11763k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int J() {
            int i10;
            int i11 = this.f11763k;
            int i12 = this.f11761i;
            if (i12 != i11) {
                byte[] bArr = this.f11759g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f11763k = i13;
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
                    this.f11763k = i14;
                    return i10;
                }
            }
            return (int) L();
        }

        public long K() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f11763k;
            int i11 = this.f11761i;
            if (i11 != i10) {
                byte[] bArr = this.f11759g;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f11763k = i12;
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
                    this.f11763k = i13;
                    return j10;
                }
            }
            return L();
        }

        long L() throws InvalidProtocolBufferException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bF = F();
                j10 |= ((long) (bF & 127)) << i10;
                if ((bF & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void N() throws InvalidProtocolBufferException {
            int iB;
            do {
                iB = B();
                if (iB == 0) {
                    return;
                }
            } while (E(iB));
        }

        public void O(int i10) throws InvalidProtocolBufferException {
            if (i10 >= 0) {
                int i11 = this.f11761i;
                int i12 = this.f11763k;
                if (i10 <= i11 - i12) {
                    this.f11763k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f11765m != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int d() {
            return this.f11763k - this.f11764l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public boolean e() {
            return this.f11763k == this.f11761i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public void k(int i10) {
            this.f11767o = i10;
            M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int l(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iD = i10 + d();
            if (iD < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i11 = this.f11767o;
            if (iD > i11) {
                throw InvalidProtocolBufferException.m();
            }
            this.f11767o = iD;
            M();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public boolean m() {
            return K() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public ByteString n() {
            int iJ = J();
            if (iJ > 0) {
                int i10 = this.f11761i;
                int i11 = this.f11763k;
                if (iJ <= i10 - i11) {
                    ByteString byteStringG = (this.f11760h && this.f11766n) ? ByteString.G(this.f11759g, i11, iJ) : ByteString.i(this.f11759g, i11, iJ);
                    this.f11763k += iJ;
                    return byteStringG;
                }
            }
            return iJ == 0 ? ByteString.f11589a : ByteString.D(G(iJ));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public double o() {
            return Double.longBitsToDouble(I());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int p() {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int q() {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long r() {
            return I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public float s() {
            return Float.intBitsToFloat(H());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int t() {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long u() {
            return K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int v() {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long w() {
            return I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int x() {
            return h.b(J());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long y() {
            return h.c(K());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public String z() throws InvalidProtocolBufferException {
            int iJ = J();
            if (iJ > 0) {
                int i10 = this.f11761i;
                int i11 = this.f11763k;
                if (iJ <= i10 - i11) {
                    String str = new String(this.f11759g, i11, iJ, v.f11829b);
                    this.f11763k += iJ;
                    return str;
                }
            }
            if (iJ == 0) {
                return "";
            }
            if (iJ < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f11767o = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f11759g = bArr;
            this.f11761i = i11 + i10;
            this.f11763k = i10;
            this.f11764l = i10;
            this.f11760h = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f11768g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f11769h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f11770i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f11771j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f11772k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f11773l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f11774m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f11775n;

        private static int F(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e10) {
                e10.j();
                throw e10;
            }
        }

        private static int G(InputStream inputStream, byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (InvalidProtocolBufferException e10) {
                e10.j();
                throw e10;
            }
        }

        private ByteString H(int i10) throws IOException {
            byte[] bArrK = K(i10);
            if (bArrK != null) {
                return ByteString.h(bArrK);
            }
            int i11 = this.f11772k;
            int i12 = this.f11770i;
            int length = i12 - i11;
            this.f11774m += i12;
            this.f11772k = 0;
            this.f11770i = 0;
            List<byte[]> listL = L(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f11769h, i11, bArr, 0, length);
            for (byte[] bArr2 : listL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.D(bArr);
        }

        private byte[] J(int i10, boolean z10) throws IOException {
            byte[] bArrK = K(i10);
            if (bArrK != null) {
                return z10 ? (byte[]) bArrK.clone() : bArrK;
            }
            int i11 = this.f11772k;
            int i12 = this.f11770i;
            int length = i12 - i11;
            this.f11774m += i12;
            this.f11772k = 0;
            this.f11770i = 0;
            List<byte[]> listL = L(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f11769h, i11, bArr, 0, length);
            for (byte[] bArr2 : listL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] K(int i10) throws InvalidProtocolBufferException {
            if (i10 == 0) {
                return v.f11831d;
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = this.f11774m;
            int i12 = this.f11772k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f11756c > 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i14 = this.f11775n;
            if (i13 > i14) {
                V((i14 - i11) - i12);
                throw InvalidProtocolBufferException.m();
            }
            int i15 = this.f11770i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > F(this.f11768g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f11769h, this.f11772k, bArr, 0, i15);
            this.f11774m += this.f11770i;
            this.f11772k = 0;
            this.f11770i = 0;
            while (i15 < i10) {
                int iG = G(this.f11768g, bArr, i15, i10 - i15);
                if (iG == -1) {
                    throw InvalidProtocolBufferException.m();
                }
                this.f11774m += iG;
                i15 += iG;
            }
            return bArr;
        }

        private List L(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, BlockstoreClient.MAX_SIZE);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f11768g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw InvalidProtocolBufferException.m();
                    }
                    this.f11774m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void R() {
            int i10 = this.f11770i + this.f11771j;
            this.f11770i = i10;
            int i11 = this.f11774m + i10;
            int i12 = this.f11775n;
            if (i11 <= i12) {
                this.f11771j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f11771j = i13;
            this.f11770i = i10 - i13;
        }

        private void S(int i10) throws InvalidProtocolBufferException {
            if (a0(i10)) {
                return;
            }
            if (i10 <= (this.f11756c - this.f11774m) - this.f11772k) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.l();
        }

        private static long T(InputStream inputStream, long j10) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j10);
            } catch (InvalidProtocolBufferException e10) {
                e10.j();
                throw e10;
            }
        }

        private void W(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = this.f11774m;
            int i12 = this.f11772k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f11775n;
            if (i13 > i14) {
                V((i14 - i11) - i12);
                throw InvalidProtocolBufferException.m();
            }
            this.f11774m = i11 + i12;
            int i15 = this.f11770i - i12;
            this.f11770i = 0;
            this.f11772k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jT = T(this.f11768g, j10);
                    if (jT < 0 || jT > j10) {
                        throw new IllegalStateException(this.f11768g.getClass() + "#skip returned invalid result: " + jT + "\nThe InputStream implementation is buggy.");
                    }
                    if (jT == 0) {
                        break;
                    } else {
                        i15 += (int) jT;
                    }
                } catch (Throwable th) {
                    this.f11774m += i15;
                    R();
                    throw th;
                }
            }
            this.f11774m += i15;
            R();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f11770i;
            int i17 = i16 - this.f11772k;
            this.f11772k = i16;
            S(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f11770i;
                if (i18 <= i19) {
                    this.f11772k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f11772k = i19;
                    S(1);
                }
            }
        }

        private void X() throws InvalidProtocolBufferException {
            if (this.f11770i - this.f11772k >= 10) {
                Y();
            } else {
                Z();
            }
        }

        private void Y() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f11769h;
                int i11 = this.f11772k;
                this.f11772k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void Z() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (I() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private boolean a0(int i10) throws InvalidProtocolBufferException {
            int i11 = this.f11772k;
            int i12 = i11 + i10;
            int i13 = this.f11770i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f11756c;
            int i15 = this.f11774m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f11775n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f11769h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f11774m += i11;
                this.f11770i -= i11;
                this.f11772k = 0;
            }
            InputStream inputStream = this.f11768g;
            byte[] bArr2 = this.f11769h;
            int i16 = this.f11770i;
            int iG = G(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f11756c - this.f11774m) - i16));
            if (iG == 0 || iG < -1 || iG > this.f11769h.length) {
                throw new IllegalStateException(this.f11768g.getClass() + "#read(byte[]) returned invalid result: " + iG + "\nThe InputStream implementation is buggy.");
            }
            if (iG <= 0) {
                return false;
            }
            this.f11770i += iG;
            R();
            if (this.f11770i >= i10) {
                return true;
            }
            return a0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public String A() throws IOException {
            byte[] bArrJ;
            int iO = O();
            int i10 = this.f11772k;
            int i11 = this.f11770i;
            if (iO <= i11 - i10 && iO > 0) {
                bArrJ = this.f11769h;
                this.f11772k = i10 + iO;
            } else {
                if (iO == 0) {
                    return "";
                }
                i10 = 0;
                if (iO <= i11) {
                    S(iO);
                    bArrJ = this.f11769h;
                    this.f11772k = iO;
                } else {
                    bArrJ = J(iO, false);
                }
            }
            return Utf8.e(bArrJ, i10, iO);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int B() throws InvalidProtocolBufferException {
            if (e()) {
                this.f11773l = 0;
                return 0;
            }
            int iO = O();
            this.f11773l = iO;
            if (WireFormat.a(iO) != 0) {
                return this.f11773l;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int C() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long D() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public boolean E(int i10) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i10);
            if (iB == 0) {
                X();
                return true;
            }
            if (iB == 1) {
                V(8);
                return true;
            }
            if (iB == 2) {
                V(O());
                return true;
            }
            if (iB == 3) {
                U();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            V(4);
            return true;
        }

        public byte I() throws InvalidProtocolBufferException {
            if (this.f11772k == this.f11770i) {
                S(1);
            }
            byte[] bArr = this.f11769h;
            int i10 = this.f11772k;
            this.f11772k = i10 + 1;
            return bArr[i10];
        }

        public int M() throws InvalidProtocolBufferException {
            int i10 = this.f11772k;
            if (this.f11770i - i10 < 4) {
                S(4);
                i10 = this.f11772k;
            }
            byte[] bArr = this.f11769h;
            this.f11772k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public long N() throws InvalidProtocolBufferException {
            int i10 = this.f11772k;
            if (this.f11770i - i10 < 8) {
                S(8);
                i10 = this.f11772k;
            }
            byte[] bArr = this.f11769h;
            this.f11772k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int O() {
            int i10;
            int i11 = this.f11772k;
            int i12 = this.f11770i;
            if (i12 != i11) {
                byte[] bArr = this.f11769h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f11772k = i13;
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
                    this.f11772k = i14;
                    return i10;
                }
            }
            return (int) Q();
        }

        public long P() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f11772k;
            int i11 = this.f11770i;
            if (i11 != i10) {
                byte[] bArr = this.f11769h;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f11772k = i12;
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
                    this.f11772k = i13;
                    return j10;
                }
            }
            return Q();
        }

        long Q() throws InvalidProtocolBufferException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bI = I();
                j10 |= ((long) (bI & 127)) << i10;
                if ((bI & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void U() throws InvalidProtocolBufferException {
            int iB;
            do {
                iB = B();
                if (iB == 0) {
                    return;
                }
            } while (E(iB));
        }

        public void V(int i10) throws InvalidProtocolBufferException {
            int i11 = this.f11770i;
            int i12 = this.f11772k;
            if (i10 > i11 - i12 || i10 < 0) {
                W(i10);
            } else {
                this.f11772k = i12 + i10;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f11773l != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int d() {
            return this.f11774m + this.f11772k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public boolean e() {
            return this.f11772k == this.f11770i && !a0(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public void k(int i10) {
            this.f11775n = i10;
            R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int l(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = i10 + this.f11774m + this.f11772k;
            int i12 = this.f11775n;
            if (i11 > i12) {
                throw InvalidProtocolBufferException.m();
            }
            this.f11775n = i11;
            R();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public boolean m() {
            return P() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public ByteString n() {
            int iO = O();
            int i10 = this.f11770i;
            int i11 = this.f11772k;
            if (iO > i10 - i11 || iO <= 0) {
                return iO == 0 ? ByteString.f11589a : H(iO);
            }
            ByteString byteStringI = ByteString.i(this.f11769h, i11, iO);
            this.f11772k += iO;
            return byteStringI;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public double o() {
            return Double.longBitsToDouble(N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int p() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int q() {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long r() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public float s() {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int t() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long u() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int v() {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long w() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int x() {
            return h.b(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public long y() {
            return h.c(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public String z() throws InvalidProtocolBufferException {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f11770i;
                int i11 = this.f11772k;
                if (iO <= i10 - i11) {
                    String str = new String(this.f11769h, i11, iO, v.f11829b);
                    this.f11772k += iO;
                    return str;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO > this.f11770i) {
                return new String(J(iO, false), v.f11829b);
            }
            S(iO);
            String str2 = new String(this.f11769h, this.f11772k, iO, v.f11829b);
            this.f11772k += iO;
            return str2;
        }

        private c(InputStream inputStream, int i10) {
            super();
            this.f11775n = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            v.b(inputStream, "input");
            this.f11768g = inputStream;
            this.f11769h = new byte[i10];
            this.f11770i = 0;
            this.f11772k = 0;
            this.f11774m = 0;
        }
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static h f(InputStream inputStream) {
        return g(inputStream, BlockstoreClient.MAX_SIZE);
    }

    public static h g(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? h(v.f11831d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static h h(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public static h i(byte[] bArr, int i10, int i11) {
        return j(bArr, i10, i11, false);
    }

    static h j(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.l(i11);
            return bVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract String A();

    public abstract int B();

    public abstract int C();

    public abstract long D();

    public abstract boolean E(int i10);

    public abstract void a(int i10);

    public abstract int d();

    public abstract boolean e();

    public abstract void k(int i10);

    public abstract int l(int i10);

    public abstract boolean m();

    public abstract ByteString n();

    public abstract double o();

    public abstract int p();

    public abstract int q();

    public abstract long r();

    public abstract float s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract int x();

    public abstract long y();

    public abstract String z();

    private h() {
        this.f11755b = f11753f;
        this.f11756c = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f11758e = false;
    }
}
