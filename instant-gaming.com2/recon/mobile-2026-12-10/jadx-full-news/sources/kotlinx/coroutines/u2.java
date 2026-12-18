package kotlinx.coroutines;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class u2 extends x8.w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ThreadLocal f15347i;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public u2(kotlin.coroutines.d dVar, e8.c cVar) {
        v2 v2Var = v2.f15350a;
        super(dVar.a(v2Var) == null ? dVar.f(v2Var) : dVar, cVar);
        this.f15347i = new ThreadLocal();
        if (cVar.getContext().a(kotlin.coroutines.c.f14981b) instanceof h0) {
            return;
        }
        Object objI = x8.h0.i(dVar, null);
        x8.h0.f(dVar, objI);
        Y0(dVar, objI);
    }

    private final void X0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f15347i.get();
            if (pair != null) {
                x8.h0.f((kotlin.coroutines.d) pair.a(), pair.b());
            }
            this.f15347i.remove();
        }
    }

    @Override // x8.w, kotlinx.coroutines.a
    protected void R0(Object obj) {
        X0();
        Object objA = b0.a(obj, this.f18584h);
        e8.c cVar = this.f18584h;
        kotlin.coroutines.d context = cVar.getContext();
        Object objI = x8.h0.i(context, null);
        u2 u2VarM = objI != x8.h0.f18544a ? f0.m(cVar, context, objI) : null;
        try {
            this.f18584h.resumeWith(objA);
            z7.m mVar = z7.m.f18828a;
        } finally {
            if (u2VarM == null || u2VarM.W0()) {
                x8.h0.f(context, objI);
            }
        }
    }

    @Override // x8.w
    public void V0() {
        X0();
    }

    public final boolean W0() {
        boolean z10 = this.threadLocalIsSet && this.f15347i.get() == null;
        this.f15347i.remove();
        return !z10;
    }

    public final void Y0(kotlin.coroutines.d dVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f15347i.set(z7.g.a(dVar, obj));
    }
}
