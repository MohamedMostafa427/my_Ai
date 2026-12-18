package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w0 {
    public static final void a(v0 v0Var, int i10) {
        e8.c cVarD = v0Var.d();
        boolean z10 = i10 == 4;
        if (z10 || !(cVarD instanceof x8.h) || b(i10) != b(v0Var.f15348e)) {
            d(v0Var, cVarD, z10);
            return;
        }
        x8.h hVar = (x8.h) cVarD;
        h0 h0Var = hVar.f18540h;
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
            Result.a aVar = Result.f14927a;
            objF = kotlin.d.a(thE);
        } else {
            Result.a aVar2 = Result.f14927a;
            objF = v0Var.f(objI);
        }
        Object objB = Result.b(objF);
        if (!z10) {
            cVar.resumeWith(objB);
            return;
        }
        kotlin.jvm.internal.k.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        x8.h hVar = (x8.h) cVar;
        e8.c cVar2 = hVar.f18541i;
        Object obj = hVar.f18543k;
        kotlin.coroutines.d context = cVar2.getContext();
        Object objI2 = x8.h0.i(context, obj);
        u2 u2VarM = objI2 != x8.h0.f18544a ? f0.m(cVar2, context, objI2) : null;
        try {
            hVar.f18541i.resumeWith(objB);
            z7.m mVar = z7.m.f18828a;
        } finally {
            if (u2VarM == null || u2VarM.W0()) {
                x8.h0.f(context, objI2);
            }
        }
    }

    private static final void e(v0 v0Var) {
        e1 e1VarB = p2.f15276a.b();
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
