package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class i {
    public static final q0 a(l0 l0Var, kotlin.coroutines.d dVar, CoroutineStart coroutineStart, m8.p pVar) {
        kotlin.coroutines.d dVarK = f0.k(l0Var, dVar);
        r0 a2Var = coroutineStart.c() ? new a2(dVarK, pVar) : new r0(dVarK, true);
        a2Var.U0(coroutineStart, a2Var, pVar);
        return a2Var;
    }

    public static /* synthetic */ q0 b(l0 l0Var, kotlin.coroutines.d dVar, CoroutineStart coroutineStart, m8.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = EmptyCoroutineContext.f14994a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return g.a(l0Var, dVar, coroutineStart, pVar);
    }

    public static final u1 c(l0 l0Var, kotlin.coroutines.d dVar, CoroutineStart coroutineStart, m8.p pVar) {
        kotlin.coroutines.d dVarK = f0.k(l0Var, dVar);
        k2 b2Var = coroutineStart.c() ? new b2(dVarK, pVar) : new k2(dVarK, true);
        b2Var.U0(coroutineStart, b2Var, pVar);
        return b2Var;
    }

    public static /* synthetic */ u1 d(l0 l0Var, kotlin.coroutines.d dVar, CoroutineStart coroutineStart, m8.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = EmptyCoroutineContext.f14994a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return g.c(l0Var, dVar, coroutineStart, pVar);
    }

    public static final Object e(kotlin.coroutines.d dVar, m8.p pVar, e8.c cVar) {
        Object objW0;
        kotlin.coroutines.d context = cVar.getContext();
        kotlin.coroutines.d dVarJ = f0.j(context, dVar);
        w1.e(dVarJ);
        if (dVarJ == context) {
            x8.w wVar = new x8.w(dVarJ, cVar);
            objW0 = y8.b.d(wVar, wVar, pVar);
        } else {
            kotlin.coroutines.c.b bVar = kotlin.coroutines.c.f14998b;
            if (kotlin.jvm.internal.j.a(dVarJ.a(bVar), context.a(bVar))) {
                u2 u2Var = new u2(dVarJ, cVar);
                kotlin.coroutines.d context2 = u2Var.getContext();
                Object objI = x8.h0.i(context2, null);
                try {
                    Object objD = y8.b.d(u2Var, u2Var, pVar);
                    x8.h0.f(context2, objI);
                    objW0 = objD;
                } catch (Throwable th) {
                    x8.h0.f(context2, objI);
                    throw th;
                }
            } else {
                u0 u0Var = new u0(dVarJ, cVar);
                y8.a.c(pVar, u0Var, u0Var);
                objW0 = u0Var.W0();
            }
        }
        if (objW0 == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objW0;
    }
}
