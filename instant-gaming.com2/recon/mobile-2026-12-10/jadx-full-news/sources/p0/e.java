package p0;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f16550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16551b;

    public e(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f16550a = new Object[i10];
    }

    private final boolean c(Object obj) {
        int i10 = this.f16551b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f16550a[i11] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // p0.d
    public boolean a(Object instance) {
        k.f(instance, "instance");
        if (c(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.f16551b;
        Object[] objArr = this.f16550a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.f16551b = i10 + 1;
        return true;
    }

    @Override // p0.d
    public Object b() {
        int i10 = this.f16551b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.f16550a[i11];
        k.d(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f16550a[i11] = null;
        this.f16551b--;
        return obj;
    }
}
