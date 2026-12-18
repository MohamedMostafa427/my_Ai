package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1389e;

    public p(int i10) {
        super(null);
        if (i10 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        g(s.c(i10));
    }

    private final void e() {
        this.f1389e = s.a(b()) - this.f1378d;
    }

    private final void f(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = s.f1396a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            kotlin.collections.e.t(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f1375a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        e();
    }

    private final void g(int i10) {
        int iMax = i10 > 0 ? Math.max(7, s.b(i10)) : 0;
        this.f1377c = iMax;
        f(iMax);
        this.f1376b = new float[iMax];
    }
}
