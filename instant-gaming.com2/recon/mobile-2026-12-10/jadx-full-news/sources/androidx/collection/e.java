package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f1367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1370d;

    public e(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i10 > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f1370d = i10 - 1;
        this.f1367a = new Object[i10];
    }

    private final void b() {
        Object[] objArr = this.f1367a;
        int length = objArr.length;
        int i10 = this.f1368b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        Object[] objArr2 = new Object[i12];
        kotlin.collections.e.j(objArr, objArr2, 0, i10, length);
        kotlin.collections.e.j(this.f1367a, objArr2, i11, 0, this.f1368b);
        this.f1367a = objArr2;
        this.f1368b = 0;
        this.f1369c = length;
        this.f1370d = i12 - 1;
    }

    public final void a(Object obj) {
        Object[] objArr = this.f1367a;
        int i10 = this.f1369c;
        objArr[i10] = obj;
        int i11 = this.f1370d & (i10 + 1);
        this.f1369c = i11;
        if (i11 == this.f1368b) {
            b();
        }
    }

    public final Object c(int i10) {
        if (i10 < 0 || i10 >= f()) {
            f fVar = f.f1371a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object obj = this.f1367a[this.f1370d & (this.f1368b + i10)];
        kotlin.jvm.internal.k.c(obj);
        return obj;
    }

    public final boolean d() {
        return this.f1368b == this.f1369c;
    }

    public final Object e() {
        int i10 = this.f1368b;
        if (i10 == this.f1369c) {
            f fVar = f.f1371a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object[] objArr = this.f1367a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f1368b = (i10 + 1) & this.f1370d;
        return obj;
    }

    public final int f() {
        return (this.f1369c - this.f1368b) & this.f1370d;
    }
}
