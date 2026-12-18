package p3;

import androidx.collection.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.collection.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16567k;

    @Override // androidx.collection.t, java.util.Map
    public void clear() {
        this.f16567k = 0;
        super.clear();
    }

    @Override // androidx.collection.t
    public void h(t tVar) {
        this.f16567k = 0;
        super.h(tVar);
    }

    @Override // androidx.collection.t, java.util.Map
    public int hashCode() {
        if (this.f16567k == 0) {
            this.f16567k = super.hashCode();
        }
        return this.f16567k;
    }

    @Override // androidx.collection.t
    public Object i(int i10) {
        this.f16567k = 0;
        return super.i(i10);
    }

    @Override // androidx.collection.t
    public Object j(int i10, Object obj) {
        this.f16567k = 0;
        return super.j(i10, obj);
    }

    @Override // androidx.collection.t, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f16567k = 0;
        return super.put(obj, obj2);
    }
}
