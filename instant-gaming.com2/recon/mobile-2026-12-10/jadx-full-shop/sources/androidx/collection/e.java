package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f1362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1365d;

    public e(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i10 > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f1365d = i10 - 1;
        this.f1362a = new Object[i10];
    }

    private final void b() {
        Object[] objArr = this.f1362a;
        int length = objArr.length;
        int i10 = this.f1363b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        Object[] objArr2 = new Object[i12];
        kotlin.collections.e.j(objArr, objArr2, 0, i10, length);
        kotlin.collections.e.j(this.f1362a, objArr2, i11, 0, this.f1363b);
        this.f1362a = objArr2;
        this.f1363b = 0;
        this.f1364c = length;
        this.f1365d = i12 - 1;
    }

    public final void a(Object obj) {
        Object[] objArr = this.f1362a;
        int i10 = this.f1364c;
        objArr[i10] = obj;
        int i11 = this.f1365d & (i10 + 1);
        this.f1364c = i11;
        if (i11 == this.f1363b) {
            b();
        }
    }

    public final Object c(int i10) {
        if (i10 < 0 || i10 >= f()) {
            f fVar = f.f1366a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object obj = this.f1362a[this.f1365d & (this.f1363b + i10)];
        kotlin.jvm.internal.j.c(obj);
        return obj;
    }

    public final boolean d() {
        return this.f1363b == this.f1364c;
    }

    public final Object e() {
        int i10 = this.f1363b;
        if (i10 == this.f1364c) {
            f fVar = f.f1366a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object[] objArr = this.f1362a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f1363b = (i10 + 1) & this.f1365d;
        return obj;
    }

    public final int f() {
        return (this.f1364c - this.f1363b) & this.f1365d;
    }
}
