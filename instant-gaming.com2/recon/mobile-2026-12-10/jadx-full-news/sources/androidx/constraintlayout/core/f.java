package androidx.constraintlayout.core;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f1514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1515b;

    f(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f1514a = new Object[i10];
    }

    @Override // androidx.constraintlayout.core.e
    public boolean a(Object obj) {
        int i10 = this.f1515b;
        Object[] objArr = this.f1514a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f1515b = i10 + 1;
        return true;
    }

    @Override // androidx.constraintlayout.core.e
    public Object b() {
        int i10 = this.f1515b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f1514a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f1515b = i10 - 1;
        return obj;
    }

    @Override // androidx.constraintlayout.core.e
    public void c(Object[] objArr, int i10) {
        if (i10 > objArr.length) {
            i10 = objArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            int i12 = this.f1515b;
            Object[] objArr2 = this.f1514a;
            if (i12 < objArr2.length) {
                objArr2[i12] = obj;
                this.f1515b = i12 + 1;
            }
        }
    }
}
