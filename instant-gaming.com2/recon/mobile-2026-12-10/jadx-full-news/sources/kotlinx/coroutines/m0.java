package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m0 {
    public static final l0 a(kotlin.coroutines.d dVar) {
        if (dVar.a(u1.f15345f) == null) {
            dVar = dVar.f(JobKt__JobKt.b(null, 1, null));
        }
        return new x8.e(dVar);
    }

    public static final void b(l0 l0Var, String str, Throwable th) {
        c(l0Var, j1.a(str, th));
    }

    public static final void c(l0 l0Var, CancellationException cancellationException) {
        u1 u1Var = (u1) l0Var.q().a(u1.f15345f);
        if (u1Var != null) {
            u1Var.d(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + l0Var).toString());
    }

    public static /* synthetic */ void d(l0 l0Var, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        c(l0Var, cancellationException);
    }

    public static final Object e(m8.p pVar, e8.c cVar) {
        x8.w wVar = new x8.w(cVar.getContext(), cVar);
        Object objD = y8.b.d(wVar, wVar, pVar);
        if (objD == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objD;
    }

    public static final void f(l0 l0Var) {
        w1.e(l0Var.q());
    }
}
