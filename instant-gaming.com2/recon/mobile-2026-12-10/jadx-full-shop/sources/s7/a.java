package s7;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f17316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17319d;

    a(int i10, int i11) {
        b[] bVarArr = new b[i10];
        this.f17316a = bVarArr;
        int length = bVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f17316a[i12] = new b(((i11 + 4) * 17) + 1);
        }
        this.f17319d = i11 * 17;
        this.f17318c = i10;
        this.f17317b = -1;
    }

    b a() {
        return this.f17316a[this.f17317b];
    }

    public byte[][] b(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f17318c * i11, this.f17319d * i10);
        int i12 = this.f17318c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f17316a[i13 / i11].b(i10);
        }
        return bArr;
    }

    void c() {
        this.f17317b++;
    }
}
