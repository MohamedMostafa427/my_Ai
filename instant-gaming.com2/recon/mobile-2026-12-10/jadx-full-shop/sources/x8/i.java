package x8;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.u2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f18564a = new a0("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f18565b = new a0("REUSABLE_CLAIMED");

    public static final void b(e8.c cVar, Object obj) {
        if (!(cVar instanceof h)) {
            cVar.resumeWith(obj);
            return;
        }
        h hVar = (h) cVar;
        Object objB = kotlinx.coroutines.b0.b(obj);
        if (d(hVar.f18556h, hVar.getContext())) {
            hVar.f18558j = objB;
            hVar.f15364e = 1;
            c(hVar.f18556h, hVar.getContext(), hVar);
            return;
        }
        e1 e1VarB = p2.f15292a.b();
        if (e1VarB.Q0()) {
            hVar.f18558j = objB;
            hVar.f15364e = 1;
            e1VarB.M0(hVar);
            return;
        }
        e1VarB.O0(true);
        try {
            u1 u1Var = (u1) hVar.getContext().a(u1.f15361f);
            if (u1Var == null || u1Var.b()) {
                e8.c cVar2 = hVar.f18557i;
                Object obj2 = hVar.f18559k;
                kotlin.coroutines.d context = cVar2.getContext();
                Object objI = h0.i(context, obj2);
                u2 u2VarM = objI != h0.f18560a ? kotlinx.coroutines.f0.m(cVar2, context, objI) : null;
                try {
                    hVar.f18557i.resumeWith(obj);
                    z7.m mVar = z7.m.f18844a;
                    if (u2VarM == null || u2VarM.W0()) {
                        h0.f(context, objI);
                    }
                } catch (Throwable th) {
                    if (u2VarM == null || u2VarM.W0()) {
                        h0.f(context, objI);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionP = u1Var.p();
                hVar.a(objB, cancellationExceptionP);
                Result.a aVar = Result.f14944a;
                hVar.resumeWith(Result.b(kotlin.d.a(cancellationExceptionP)));
            }
            while (e1VarB.T0()) {
            }
        } catch (Throwable th2) {
            try {
                hVar.h(th2);
            } finally {
                e1VarB.J0(true);
            }
        }
    }

    public static final void c(kotlinx.coroutines.h0 h0Var, kotlin.coroutines.d dVar, Runnable runnable) {
        try {
            h0Var.w0(dVar, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, h0Var, dVar);
        }
    }

    public static final boolean d(kotlinx.coroutines.h0 h0Var, kotlin.coroutines.d dVar) throws DispatchException {
        try {
            return h0Var.z0(dVar);
        } catch (Throwable th) {
            throw new DispatchException(th, h0Var, dVar);
        }
    }

    public static final boolean e(h hVar) {
        z7.m mVar = z7.m.f18844a;
        e1 e1VarB = p2.f15292a.b();
        if (e1VarB.R0()) {
            return false;
        }
        if (e1VarB.Q0()) {
            hVar.f18558j = mVar;
            hVar.f15364e = 1;
            e1VarB.M0(hVar);
            return true;
        }
        e1VarB.O0(true);
        try {
            hVar.run();
            do {
            } while (e1VarB.T0());
        } catch (Throwable th) {
            try {
                hVar.h(th);
            } finally {
                e1VarB.J0(true);
            }
        }
        return false;
    }
}
