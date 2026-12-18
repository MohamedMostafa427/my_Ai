package com.google.common.io;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.base.g;
import com.google.common.base.j;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseEncoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BaseEncoding f11366a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BaseEncoding f11367b = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BaseEncoding f11368c = new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BaseEncoding f11369d = new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BaseEncoding f11370e = new b("base16()", "0123456789ABCDEF");

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class DecodingException extends IOException {
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f11372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f11374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f11375e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f11376f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f11377g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean[] f11378h;

        a(String str, char[] cArr) {
            this.f11371a = (String) j.j(str);
            this.f11372b = (char[]) j.j(cArr);
            try {
                int iD = m6.a.d(cArr.length, RoundingMode.UNNECESSARY);
                this.f11374d = iD;
                int iMin = Math.min(8, Integer.lowestOneBit(iD));
                try {
                    this.f11375e = 8 / iMin;
                    this.f11376f = iD / iMin;
                    this.f11373c = cArr.length - 1;
                    byte[] bArr = new byte[128];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i10 = 0; i10 < cArr.length; i10++) {
                        char c10 = cArr[i10];
                        j.f(c10 < 128, "Non-ASCII character: %s", c10);
                        j.f(bArr[c10] == -1, "Duplicate character: %s", c10);
                        bArr[c10] = (byte) i10;
                    }
                    this.f11377g = bArr;
                    boolean[] zArr = new boolean[this.f11375e];
                    for (int i11 = 0; i11 < this.f11376f; i11++) {
                        zArr[m6.a.a(i11 * 8, this.f11374d, RoundingMode.CEILING)] = true;
                    }
                    this.f11378h = zArr;
                } catch (ArithmeticException e10) {
                    String str2 = new String(cArr);
                    throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e10);
                }
            } catch (ArithmeticException e11) {
                int length = cArr.length;
                StringBuilder sb = new StringBuilder(35);
                sb.append("Illegal alphabet length ");
                sb.append(length);
                throw new IllegalArgumentException(sb.toString(), e11);
            }
        }

        char b(int i10) {
            return this.f11372b[i10];
        }

        public boolean c(char c10) {
            byte[] bArr = this.f11377g;
            return c10 < bArr.length && bArr[c10] != -1;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(this.f11372b, ((a) obj).f11372b);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f11372b);
        }

        public String toString() {
            return this.f11371a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final char[] f11379h;

        b(String str, String str2) {
            this(new a(str, str2.toCharArray()));
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        void d(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            j.j(appendable);
            j.o(i10, i10 + i11, bArr.length);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = bArr[i10 + i12] & 255;
                appendable.append(this.f11379h[i13]);
                appendable.append(this.f11379h[i13 | UserVerificationMethods.USER_VERIFY_HANDPRINT]);
            }
        }

        private b(a aVar) {
            super(aVar, null);
            this.f11379h = new char[UserVerificationMethods.USER_VERIFY_NONE];
            j.d(aVar.f11372b.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                this.f11379h[i10] = aVar.b(i10 >>> 4);
                this.f11379h[i10 | UserVerificationMethods.USER_VERIFY_HANDPRINT] = aVar.b(i10 & 15);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class c extends d {
        c(String str, String str2, Character ch) {
            this(new a(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        void d(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            j.j(appendable);
            int i12 = i10 + i11;
            j.o(i10, i12, bArr.length);
            while (i11 >= 3) {
                int i13 = i10 + 2;
                int i14 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
                i10 += 3;
                int i15 = i14 | (bArr[i13] & 255);
                appendable.append(this.f11380f.b(i15 >>> 18));
                appendable.append(this.f11380f.b((i15 >>> 12) & 63));
                appendable.append(this.f11380f.b((i15 >>> 6) & 63));
                appendable.append(this.f11380f.b(i15 & 63));
                i11 -= 3;
            }
            if (i10 < i12) {
                f(appendable, bArr, i10, i12 - i10);
            }
        }

        private c(a aVar, Character ch) {
            super(aVar, ch);
            j.d(aVar.f11372b.length == 64);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d extends BaseEncoding {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final a f11380f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Character f11381g;

        d(String str, String str2, Character ch) {
            this(new a(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.io.BaseEncoding
        void d(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            j.j(appendable);
            j.o(i10, i10 + i11, bArr.length);
            int i12 = 0;
            while (i12 < i11) {
                f(appendable, bArr, i10 + i12, Math.min(this.f11380f.f11376f, i11 - i12));
                i12 += this.f11380f.f11376f;
            }
        }

        @Override // com.google.common.io.BaseEncoding
        int e(int i10) {
            a aVar = this.f11380f;
            return aVar.f11375e * m6.a.a(i10, aVar.f11376f, RoundingMode.CEILING);
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f11380f.equals(dVar.f11380f) && g.a(this.f11381g, dVar.f11381g)) {
                    return true;
                }
            }
            return false;
        }

        void f(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            j.j(appendable);
            j.o(i10, i10 + i11, bArr.length);
            int i12 = 0;
            j.d(i11 <= this.f11380f.f11376f);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
            }
            int i14 = ((i11 + 1) * 8) - this.f11380f.f11374d;
            while (i12 < i11 * 8) {
                a aVar = this.f11380f;
                appendable.append(aVar.b(((int) (j10 >>> (i14 - i12))) & aVar.f11373c));
                i12 += this.f11380f.f11374d;
            }
            if (this.f11381g != null) {
                while (i12 < this.f11380f.f11376f * 8) {
                    appendable.append(this.f11381g.charValue());
                    i12 += this.f11380f.f11374d;
                }
            }
        }

        public int hashCode() {
            return this.f11380f.hashCode() ^ g.b(this.f11381g);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            sb.append(this.f11380f.toString());
            if (8 % this.f11380f.f11374d != 0) {
                if (this.f11381g == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(this.f11381g);
                    sb.append("')");
                }
            }
            return sb.toString();
        }

        d(a aVar, Character ch) {
            this.f11380f = (a) j.j(aVar);
            j.g(ch == null || !aVar.c(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.f11381g = ch;
        }
    }

    BaseEncoding() {
    }

    public static BaseEncoding a() {
        return f11367b;
    }

    public String b(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    public final String c(byte[] bArr, int i10, int i11) {
        j.o(i10, i10 + i11, bArr.length);
        StringBuilder sb = new StringBuilder(e(i11));
        try {
            d(sb, bArr, i10, i11);
            return sb.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    abstract void d(Appendable appendable, byte[] bArr, int i10, int i11);

    abstract int e(int i10);
}
