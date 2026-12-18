package x8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f18581a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public n(boolean z10) {
        this._cur$volatile = new o(8, z10);
    }

    public final boolean a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18581a;
        while (true) {
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            int iA = oVar.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                androidx.concurrent.futures.a.a(f18581a, this, oVar, oVar.l());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18581a;
        while (true) {
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            if (oVar.d()) {
                return;
            } else {
                androidx.concurrent.futures.a.a(f18581a, this, oVar, oVar.l());
            }
        }
    }

    public final int c() {
        return ((o) f18581a.get(this)).g();
    }

    public final Object e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18581a;
        while (true) {
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            Object objM = oVar.m();
            if (objM != o.f18589h) {
                return objM;
            }
            androidx.concurrent.futures.a.a(f18581a, this, oVar, oVar.l());
        }
    }
}
