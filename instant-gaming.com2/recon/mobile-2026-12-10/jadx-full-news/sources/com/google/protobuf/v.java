package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f12783a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f12784b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f12785c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f12786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f12787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.protobuf.h f12788f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a extends j {
        @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
        a a(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b extends j {
        @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
        b a(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface d {
        c findValueByNumber(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface e {
        boolean isInRange(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface f extends j {
        @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
        f a(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface g extends j {
        void F(int i10);

        @Override // com.google.protobuf.v.j, com.google.protobuf.v.i
        g a(int i10);

        int getInt(int i10);

        int z(int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class h extends AbstractList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f12789a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f12790c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public interface a {
            Object convert(Object obj);
        }

        public h(List list, a aVar) {
            this.f12789a = list;
            this.f12790c = aVar;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            return this.f12790c.convert(this.f12789a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12789a.size();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface i extends j {
        i a(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface j extends List, RandomAccess {
        j a(int i10);

        void b();

        boolean d();
    }

    static {
        byte[] bArr = new byte[0];
        f12786d = bArr;
        f12787e = ByteBuffer.wrap(bArr);
        f12788f = com.google.protobuf.h.k(bArr);
    }

    static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    static Object b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i10, int i11) {
        int i12 = i(i11, bArr, i10, i11);
        if (i12 == 0) {
            return 1;
        }
        return i12;
    }

    public static int f(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static boolean g(byte[] bArr) {
        return Utf8.s(bArr);
    }

    static Object h(Object obj, Object obj2) {
        return ((k0) obj).toBuilder().mergeFrom((k0) obj2).buildPartial();
    }

    static int i(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static String j(byte[] bArr) {
        return new String(bArr, f12784b);
    }
}
