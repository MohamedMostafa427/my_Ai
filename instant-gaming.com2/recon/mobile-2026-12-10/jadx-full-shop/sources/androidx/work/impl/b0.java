package androidx.work.impl;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class b0 implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f5586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f5587c;

    public b0(z delegate) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        this.f5586b = delegate;
        this.f5587c = new Object();
    }

    @Override // androidx.work.impl.z
    public y b(n2.z id) {
        y yVarB;
        kotlin.jvm.internal.j.f(id, "id");
        synchronized (this.f5587c) {
            yVarB = this.f5586b.b(id);
        }
        return yVarB;
    }

    @Override // androidx.work.impl.z
    public y c(n2.z id) {
        y yVarC;
        kotlin.jvm.internal.j.f(id, "id");
        synchronized (this.f5587c) {
            yVarC = this.f5586b.c(id);
        }
        return yVarC;
    }

    @Override // androidx.work.impl.z
    public boolean e(n2.z id) {
        boolean zE;
        kotlin.jvm.internal.j.f(id, "id");
        synchronized (this.f5587c) {
            zE = this.f5586b.e(id);
        }
        return zE;
    }

    @Override // androidx.work.impl.z
    public List remove(String workSpecId) {
        List listRemove;
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        synchronized (this.f5587c) {
            listRemove = this.f5586b.remove(workSpecId);
        }
        return listRemove;
    }
}
