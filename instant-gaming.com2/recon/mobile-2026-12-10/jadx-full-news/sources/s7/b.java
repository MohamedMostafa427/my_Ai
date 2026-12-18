package s7;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17305b = 0;

    b(int i10) {
        this.f17304a = new byte[i10];
    }

    private void c(int i10, boolean z10) {
        this.f17304a[i10] = z10 ? (byte) 1 : (byte) 0;
    }

    void a(boolean z10, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f17305b;
            this.f17305b = i12 + 1;
            c(i12, z10);
        }
    }

    byte[] b(int i10) {
        int length = this.f17304a.length * i10;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = this.f17304a[i11 / i10];
        }
        return bArr;
    }
}
