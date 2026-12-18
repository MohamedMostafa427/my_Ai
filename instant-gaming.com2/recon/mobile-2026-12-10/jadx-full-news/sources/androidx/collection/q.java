package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1390f;

    public q(int i10) {
        super(null);
        if (i10 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        h(s.c(i10));
    }

    private final void f() {
        this.f1390f = s.a(c()) - this.f1395e;
    }

    private final void g(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = s.f1396a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            kotlin.collections.e.t(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f1391a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        f();
    }

    private final void h(int i10) {
        int iMax = i10 > 0 ? Math.max(7, s.b(i10)) : 0;
        this.f1394d = iMax;
        g(iMax);
        this.f1392b = new Object[iMax];
        this.f1393c = new Object[iMax];
    }
}
