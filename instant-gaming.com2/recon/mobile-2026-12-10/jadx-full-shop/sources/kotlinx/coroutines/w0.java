package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w0 {
    public static final void a(v0 v0Var, int i10) {
        e8.c cVarD = v0Var.d();
        boolean z10 = i10 == 4;
        if (z10 || !(cVarD instanceof x8.h) || b(i10) != b(v0Var.f15364e)) {
            d(v0Var, cVarD, z10);
            return;
        }
        x8.h hVar = (x8.h) cVarD;
        h0 h0Var = hVar.f18556h;
        kotlin.coroutines.d context = hVar.getContext();
        if (x8.i.d(h0Var, context)) {
            x8.i.c(h0Var, context, v0Var);
        } else {
            e(v0Var);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final void d(v0 v0Var, e8.c cVar, boolean z10) {
        Object objF;
        Object objI = v0Var.i();
        Throwable thE = v0Var.e(objI);
        if (thE != null) {
            Result.a aVar = Result.f14944a;
            objF = kotlin.d.a(thE);
        } else {
            Result.a aVar2 = Result.f14944a;
            objF = v0Var.f(objI);
        }
        Object objB = Result.b(objF);
        if (!z10) {
            cVar.resumeWith(objB);
            return;
        }
        kotlin.jvm.internal.j.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        x8.h hVar = (x8.h) cVar;
        e8.c cVar2 = hVar.f18557i;
        Object obj = hVar.f18559k;
        kotlin.coroutines.d context = cVar2.getContext();
        Object objI2 = x8.h0.i(context, obj);
        u2 u2VarM = objI2 != x8.h0.f18560a ? f0.m(cVar2, context, objI2) : null;
        try {
            hVar.f18557i.resumeWith(objB);
            z7.m mVar = z7.m.f18844a;
        } finally {
            if (u2VarM == null || u2VarM.W0()) {
                x8.h0.f(context, objI2);
            }
        }
    }

    private static final void e(v0 v0Var) {
        e1 e1VarB = p2.f15292a.b();
        if (e1VarB.Q0()) {
            e1VarB.M0(v0Var);
            return;
        }
        e1VarB.O0(true);
        try {
            d(v0Var, v0Var.d(), true);
            do {
            } while (e1VarB.T0());
        } catch (Throwable th) {
            try {
                v0Var.h(th);
            } finally {
                e1VarB.J0(true);
            }
        }
    }
}
