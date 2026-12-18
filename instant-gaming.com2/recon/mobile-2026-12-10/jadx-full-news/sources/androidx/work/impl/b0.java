package androidx.work.impl;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class b0 implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f5591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f5592c;

    public b0(z delegate) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f5591b = delegate;
        this.f5592c = new Object();
    }

    @Override // androidx.work.impl.z
    public y b(n2.z id) {
        y yVarB;
        kotlin.jvm.internal.k.f(id, "id");
        synchronized (this.f5592c) {
            yVarB = this.f5591b.b(id);
        }
        return yVarB;
    }

    @Override // androidx.work.impl.z
    public y c(n2.z id) {
        y yVarC;
        kotlin.jvm.internal.k.f(id, "id");
        synchronized (this.f5592c) {
            yVarC = this.f5591b.c(id);
        }
        return yVarC;
    }

    @Override // androidx.work.impl.z
    public boolean e(n2.z id) {
        boolean zE;
        kotlin.jvm.internal.k.f(id, "id");
        synchronized (this.f5592c) {
            zE = this.f5591b.e(id);
        }
        return zE;
    }

    @Override // androidx.work.impl.z
    public List remove(String workSpecId) {
        List listRemove;
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        synchronized (this.f5592c) {
            listRemove = this.f5591b.remove(workSpecId);
        }
        return listRemove;
    }
}
