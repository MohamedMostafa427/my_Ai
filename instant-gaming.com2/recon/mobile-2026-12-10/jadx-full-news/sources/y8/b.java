package y8;

import e8.c;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.f;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.z1;
import m8.p;
import x8.h0;
import x8.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    private static final Void a(w wVar, DispatchException dispatchException) throws Throwable {
        wVar.t0(new a0(dispatchException.getCause(), false, 2, null));
        throw dispatchException.getCause();
    }

    private static final boolean b(w wVar, Throwable th) {
        return ((th instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th).f15065a == wVar) ? false : true;
    }

    public static final void c(p pVar, Object obj, c cVar) {
        c cVarA = f.a(cVar);
        try {
            d context = cVarA.getContext();
            Object objI = h0.i(context, null);
            try {
                f.b(cVarA);
                Object objE = !(pVar instanceof BaseContinuationImpl) ? kotlin.coroutines.intrinsics.a.e(pVar, obj, cVarA) : ((p) kotlin.jvm.internal.p.c(pVar, 2)).invoke(obj, cVarA);
                h0.f(context, objI);
                if (objE != kotlin.coroutines.intrinsics.a.f()) {
                    cVarA.resumeWith(Result.b(objE));
                }
            } catch (Throwable th) {
                h0.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof DispatchException) {
                th = ((DispatchException) th).getCause();
            }
            Result.a aVar = Result.f14927a;
            cVarA.resumeWith(Result.b(kotlin.d.a(th)));
        }
    }

    public static final Object d(w wVar, Object obj, p pVar) {
        return f(wVar, true, obj, pVar);
    }

    public static final Object e(w wVar, Object obj, p pVar) {
        return f(wVar, false, obj, pVar);
    }

    private static final Object f(w wVar, boolean z10, Object obj, p pVar) throws Throwable {
        Object a0Var;
        try {
            a0Var = !(pVar instanceof BaseContinuationImpl) ? kotlin.coroutines.intrinsics.a.e(pVar, obj, wVar) : ((p) kotlin.jvm.internal.p.c(pVar, 2)).invoke(obj, wVar);
        } catch (DispatchException e10) {
            a(wVar, e10);
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            a0Var = new a0(th, false, 2, null);
        }
        if (a0Var == kotlin.coroutines.intrinsics.a.f()) {
            return kotlin.coroutines.intrinsics.a.f();
        }
        Object objV0 = wVar.v0(a0Var);
        if (objV0 == z1.f15376b) {
            return kotlin.coroutines.intrinsics.a.f();
        }
        wVar.V0();
        if (!(objV0 instanceof a0)) {
            return z1.h(objV0);
        }
        if (z10 || b(wVar, ((a0) objV0).f15068a)) {
            throw ((a0) objV0).f15068a;
        }
        if (a0Var instanceof a0) {
            throw ((a0) a0Var).f15068a;
        }
        return a0Var;
    }
}
