package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v0 extends z8.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15348e;

    public v0(int i10) {
        this.f15348e = i10;
    }

    public abstract e8.c d();

    public Throwable e(Object obj) {
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        if (a0Var != null) {
            return a0Var.f15068a;
        }
        return null;
    }

    public final void h(Throwable th) {
        j0.a(d().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            e8.c cVarD = d();
            kotlin.jvm.internal.k.d(cVarD, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            x8.h hVar = (x8.h) cVarD;
            e8.c cVar = hVar.f18541i;
            Object obj = hVar.f18543k;
            kotlin.coroutines.d context = cVar.getContext();
            Object objI = x8.h0.i(context, obj);
            u1 u1Var = null;
            u2 u2VarM = objI != x8.h0.f18544a ? f0.m(cVar, context, objI) : null;
            try {
                kotlin.coroutines.d context2 = cVar.getContext();
                Object objI2 = i();
                Throwable thE = e(objI2);
                if (thE == null && w0.b(this.f15348e)) {
                    u1Var = (u1) context2.a(u1.f15345f);
                }
                if (u1Var != null && !u1Var.b()) {
                    CancellationException cancellationExceptionP = u1Var.p();
                    a(objI2, cancellationExceptionP);
                    Result.a aVar = Result.f14927a;
                    cVar.resumeWith(Result.b(kotlin.d.a(cancellationExceptionP)));
                } else if (thE != null) {
                    Result.a aVar2 = Result.f14927a;
                    cVar.resumeWith(Result.b(kotlin.d.a(thE)));
                } else {
                    Result.a aVar3 = Result.f14927a;
                    cVar.resumeWith(Result.b(f(objI2)));
                }
                z7.m mVar = z7.m.f18828a;
            } finally {
                if (u2VarM == null || u2VarM.W0()) {
                    x8.h0.f(context, objI);
                }
            }
        } catch (DispatchException e10) {
            j0.a(d().getContext(), e10.getCause());
        } catch (Throwable th) {
            h(th);
        }
    }

    public Object f(Object obj) {
        return obj;
    }

    public void a(Object obj, Throwable th) {
    }
}
