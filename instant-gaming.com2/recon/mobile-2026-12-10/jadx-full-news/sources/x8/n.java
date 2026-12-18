package x8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f18565a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public n(boolean z10) {
        this._cur$volatile = new o(8, z10);
    }

    public final boolean a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18565a;
        while (true) {
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            int iA = oVar.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                androidx.concurrent.futures.a.a(f18565a, this, oVar, oVar.l());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18565a;
        while (true) {
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            if (oVar.d()) {
                return;
            } else {
                androidx.concurrent.futures.a.a(f18565a, this, oVar, oVar.l());
            }
        }
    }

    public final int c() {
        return ((o) f18565a.get(this)).g();
    }

    public final Object e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18565a;
        while (true) {
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            Object objM = oVar.m();
            if (objM != o.f18573h) {
                return objM;
            }
            androidx.concurrent.futures.a.a(f18565a, this, oVar, oVar.l());
        }
    }
}
