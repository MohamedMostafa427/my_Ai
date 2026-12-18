package p0;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f16566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16567b;

    public e(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f16566a = new Object[i10];
    }

    private final boolean c(Object obj) {
        int i10 = this.f16567b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f16566a[i11] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // p0.d
    public boolean a(Object instance) {
        j.f(instance, "instance");
        if (c(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.f16567b;
        Object[] objArr = this.f16566a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.f16567b = i10 + 1;
        return true;
    }

    @Override // p0.d
    public Object b() {
        int i10 = this.f16567b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.f16566a[i11];
        j.d(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f16566a[i11] = null;
        this.f16567b--;
        return obj;
    }
}
