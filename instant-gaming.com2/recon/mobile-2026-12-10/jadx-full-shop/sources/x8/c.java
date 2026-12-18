package x8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f18550a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f18551b = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public c(c cVar) {
        this._prev$volatile = cVar;
    }

    private final c d() {
        c cVarH = h();
        while (cVarH != null && cVarH.k()) {
            cVarH = (c) f18551b.get(cVarH);
        }
        return cVarH;
    }

    private final c e() {
        c cVarF;
        c cVarF2 = f();
        kotlin.jvm.internal.j.c(cVarF2);
        while (cVarF2.k() && (cVarF = cVarF2.f()) != null) {
            cVarF2 = cVarF;
        }
        return cVarF2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g() {
        return f18550a.get(this);
    }

    public final void c() {
        f18551b.set(this, null);
    }

    public final c f() {
        Object objG = g();
        if (objG == b.f18549a) {
            return null;
        }
        return (c) objG;
    }

    public final c h() {
        return (c) f18551b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final boolean m() {
        return androidx.concurrent.futures.a.a(f18550a, this, null, b.f18549a);
    }

    public final void n() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            c cVarD = d();
            c cVarE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18551b;
            do {
                obj = atomicReferenceFieldUpdater.get(cVarE);
            } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, cVarE, obj, ((c) obj) == null ? null : cVarD));
            if (cVarD != null) {
                f18550a.set(cVarD, cVarE);
            }
            if (!cVarE.k() || cVarE.l()) {
                if (cVarD == null || !cVarD.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(c cVar) {
        return androidx.concurrent.futures.a.a(f18550a, this, null, cVar);
    }
}
