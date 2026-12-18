package com.google.common.hash;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class Murmur3_128HashFunction extends com.google.common.hash.a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d f11357a = new Murmur3_128HashFunction(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final d f11358c = new Murmur3_128HashFunction(f.f11365a);
    private static final long serialVersionUID = 0;
    private final int seed;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f11359d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f11360e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f11361f;

        a(int i10) {
            super(16);
            long j10 = i10;
            this.f11359d = j10;
            this.f11360e = j10;
            this.f11361f = 0;
        }

        private void k(long j10, long j11) {
            long jM = m(j10) ^ this.f11359d;
            this.f11359d = jM;
            long jRotateLeft = Long.rotateLeft(jM, 27);
            long j12 = this.f11360e;
            this.f11359d = ((jRotateLeft + j12) * 5) + 1390208809;
            long jN = n(j11) ^ j12;
            this.f11360e = jN;
            this.f11360e = ((Long.rotateLeft(jN, 31) + this.f11359d) * 5) + 944331445;
        }

        private static long l(long j10) {
            long j11 = (j10 ^ (j10 >>> 33)) * (-49064778989728563L);
            long j12 = (j11 ^ (j11 >>> 33)) * (-4265267296055464877L);
            return j12 ^ (j12 >>> 33);
        }

        private static long m(long j10) {
            return Long.rotateLeft(j10 * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        private static long n(long j10) {
            return Long.rotateLeft(j10 * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.c
        protected HashCode e() {
            long j10 = this.f11359d;
            int i10 = this.f11361f;
            long j11 = j10 ^ ((long) i10);
            long j12 = this.f11360e ^ ((long) i10);
            long j13 = j11 + j12;
            this.f11359d = j13;
            this.f11360e = j12 + j13;
            this.f11359d = l(j13);
            long jL = l(this.f11360e);
            long j14 = this.f11359d + jL;
            this.f11359d = j14;
            this.f11360e = jL + j14;
            return HashCode.e(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f11359d).putLong(this.f11360e).array());
        }

        @Override // com.google.common.hash.c
        protected void h(ByteBuffer byteBuffer) {
            k(byteBuffer.getLong(), byteBuffer.getLong());
            this.f11361f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.c
        protected void i(ByteBuffer byteBuffer) {
            long jA;
            long jA2;
            long jA3;
            long jA4;
            long jA5;
            long jA6;
            long jA7;
            this.f11361f += byteBuffer.remaining();
            long jA8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    jA = 0;
                    jA7 = jA ^ ((long) n6.a.a(byteBuffer.get(0)));
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 2:
                    jA2 = 0;
                    jA = jA2 ^ (((long) n6.a.a(byteBuffer.get(1))) << 8);
                    jA7 = jA ^ ((long) n6.a.a(byteBuffer.get(0)));
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 3:
                    jA3 = 0;
                    jA2 = (((long) n6.a.a(byteBuffer.get(2))) << 16) ^ jA3;
                    jA = jA2 ^ (((long) n6.a.a(byteBuffer.get(1))) << 8);
                    jA7 = jA ^ ((long) n6.a.a(byteBuffer.get(0)));
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 4:
                    jA4 = 0;
                    jA3 = jA4 ^ (((long) n6.a.a(byteBuffer.get(3))) << 24);
                    jA2 = (((long) n6.a.a(byteBuffer.get(2))) << 16) ^ jA3;
                    jA = jA2 ^ (((long) n6.a.a(byteBuffer.get(1))) << 8);
                    jA7 = jA ^ ((long) n6.a.a(byteBuffer.get(0)));
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 5:
                    jA5 = 0;
                    jA4 = jA5 ^ (((long) n6.a.a(byteBuffer.get(4))) << 32);
                    jA3 = jA4 ^ (((long) n6.a.a(byteBuffer.get(3))) << 24);
                    jA2 = (((long) n6.a.a(byteBuffer.get(2))) << 16) ^ jA3;
                    jA = jA2 ^ (((long) n6.a.a(byteBuffer.get(1))) << 8);
                    jA7 = jA ^ ((long) n6.a.a(byteBuffer.get(0)));
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 6:
                    jA6 = 0;
                    jA5 = (((long) n6.a.a(byteBuffer.get(5))) << 40) ^ jA6;
                    jA4 = jA5 ^ (((long) n6.a.a(byteBuffer.get(4))) << 32);
                    jA3 = jA4 ^ (((long) n6.a.a(byteBuffer.get(3))) << 24);
                    jA2 = (((long) n6.a.a(byteBuffer.get(2))) << 16) ^ jA3;
                    jA = jA2 ^ (((long) n6.a.a(byteBuffer.get(1))) << 8);
                    jA7 = jA ^ ((long) n6.a.a(byteBuffer.get(0)));
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 7:
                    jA6 = ((long) n6.a.a(byteBuffer.get(6))) << 48;
                    jA5 = (((long) n6.a.a(byteBuffer.get(5))) << 40) ^ jA6;
                    jA4 = jA5 ^ (((long) n6.a.a(byteBuffer.get(4))) << 32);
                    jA3 = jA4 ^ (((long) n6.a.a(byteBuffer.get(3))) << 24);
                    jA2 = (((long) n6.a.a(byteBuffer.get(2))) << 16) ^ jA3;
                    jA = jA2 ^ (((long) n6.a.a(byteBuffer.get(1))) << 8);
                    jA7 = jA ^ ((long) n6.a.a(byteBuffer.get(0)));
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 8:
                    jA7 = byteBuffer.getLong();
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 9:
                    jA8 ^= (long) n6.a.a(byteBuffer.get(8));
                    jA7 = byteBuffer.getLong();
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 10:
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(9))) << 8;
                    jA8 ^= (long) n6.a.a(byteBuffer.get(8));
                    jA7 = byteBuffer.getLong();
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 11:
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(10))) << 16;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(9))) << 8;
                    jA8 ^= (long) n6.a.a(byteBuffer.get(8));
                    jA7 = byteBuffer.getLong();
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 12:
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(11))) << 24;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(10))) << 16;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(9))) << 8;
                    jA8 ^= (long) n6.a.a(byteBuffer.get(8));
                    jA7 = byteBuffer.getLong();
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 13:
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(12))) << 32;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(11))) << 24;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(10))) << 16;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(9))) << 8;
                    jA8 ^= (long) n6.a.a(byteBuffer.get(8));
                    jA7 = byteBuffer.getLong();
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 14:
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(13))) << 40;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(12))) << 32;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(11))) << 24;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(10))) << 16;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(9))) << 8;
                    jA8 ^= (long) n6.a.a(byteBuffer.get(8));
                    jA7 = byteBuffer.getLong();
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                case 15:
                    jA8 = ((long) n6.a.a(byteBuffer.get(14))) << 48;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(13))) << 40;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(12))) << 32;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(11))) << 24;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(10))) << 16;
                    jA8 ^= ((long) n6.a.a(byteBuffer.get(9))) << 8;
                    jA8 ^= (long) n6.a.a(byteBuffer.get(8));
                    jA7 = byteBuffer.getLong();
                    this.f11359d = m(jA7) ^ this.f11359d;
                    this.f11360e ^= n(jA8);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    Murmur3_128HashFunction(int i10) {
        this.seed = i10;
    }

    @Override // com.google.common.hash.d
    public e a() {
        return new a(this.seed);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    public String toString() {
        int i10 = this.seed;
        StringBuilder sb = new StringBuilder(32);
        sb.append("Hashing.murmur3_128(");
        sb.append(i10);
        sb.append(")");
        return sb.toString();
    }
}
