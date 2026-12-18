package s7;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f17300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17303d;

    a(int i10, int i11) {
        b[] bVarArr = new b[i10];
        this.f17300a = bVarArr;
        int length = bVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f17300a[i12] = new b(((i11 + 4) * 17) + 1);
        }
        this.f17303d = i11 * 17;
        this.f17302c = i10;
        this.f17301b = -1;
    }

    b a() {
        return this.f17300a[this.f17301b];
    }

    public byte[][] b(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f17302c * i11, this.f17303d * i10);
        int i12 = this.f17302c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f17300a[i13 / i11].b(i10);
        }
        return bArr;
    }

    void c() {
        this.f17301b++;
    }
}
