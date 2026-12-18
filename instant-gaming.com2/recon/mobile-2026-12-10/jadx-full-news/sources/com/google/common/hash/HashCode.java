package com.google.common.hash;

import com.google.common.base.j;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class HashCode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f11356a = "0123456789abcdef".toCharArray();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class BytesHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;
        final byte[] bytes;

        BytesHashCode(byte[] bArr) {
            this.bytes = (byte[]) j.j(bArr);
        }

        @Override // com.google.common.hash.HashCode
        public byte[] a() {
            return (byte[]) this.bytes.clone();
        }

        @Override // com.google.common.hash.HashCode
        public int b() {
            byte[] bArr = this.bytes;
            j.r(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.bytes;
            return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
        }

        @Override // com.google.common.hash.HashCode
        public int c() {
            return this.bytes.length * 8;
        }

        @Override // com.google.common.hash.HashCode
        boolean d(HashCode hashCode) {
            if (this.bytes.length != hashCode.f().length) {
                return false;
            }
            boolean z10 = true;
            int i10 = 0;
            while (true) {
                byte[] bArr = this.bytes;
                if (i10 >= bArr.length) {
                    return z10;
                }
                z10 &= bArr[i10] == hashCode.f()[i10];
                i10++;
            }
        }

        @Override // com.google.common.hash.HashCode
        byte[] f() {
            return this.bytes;
        }
    }

    HashCode() {
    }

    static HashCode e(byte[] bArr) {
        return new BytesHashCode(bArr);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract int c();

    abstract boolean d(HashCode hashCode);

    public final boolean equals(Object obj) {
        if (obj instanceof HashCode) {
            HashCode hashCode = (HashCode) obj;
            if (c() == hashCode.c() && d(hashCode)) {
                return true;
            }
        }
        return false;
    }

    abstract byte[] f();

    public final int hashCode() {
        if (c() >= 32) {
            return b();
        }
        byte[] bArrF = f();
        int i10 = bArrF[0] & 255;
        for (int i11 = 1; i11 < bArrF.length; i11++) {
            i10 |= (bArrF[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public final String toString() {
        byte[] bArrF = f();
        StringBuilder sb = new StringBuilder(bArrF.length * 2);
        for (byte b10 : bArrF) {
            char[] cArr = f11356a;
            sb.append(cArr[(b10 >> 4) & 15]);
            sb.append(cArr[b10 & 15]);
        }
        return sb.toString();
    }
}
