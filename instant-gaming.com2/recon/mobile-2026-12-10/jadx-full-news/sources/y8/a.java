package y8;

import e8.c;
import kotlin.Result;
import kotlin.d;
import kotlinx.coroutines.DispatchException;
import m8.p;
import x8.i;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    private static final void a(c cVar, Throwable th) throws Throwable {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).getCause();
        }
        Result.a aVar = Result.f14927a;
        cVar.resumeWith(Result.b(d.a(th)));
        throw th;
    }

    public static final void b(c cVar, c cVar2) throws Throwable {
        try {
            c cVarD = kotlin.coroutines.intrinsics.a.d(cVar);
            Result.a aVar = Result.f14927a;
            i.b(cVarD, Result.b(m.f18828a));
        } catch (Throwable th) {
            a(cVar2, th);
        }
    }

    public static final void c(p pVar, Object obj, c cVar) {
        try {
            c cVarD = kotlin.coroutines.intrinsics.a.d(kotlin.coroutines.intrinsics.a.b(pVar, obj, cVar));
            Result.a aVar = Result.f14927a;
            i.b(cVarD, Result.b(m.f18828a));
        } catch (Throwable th) {
            a(cVar, th);
        }
    }
}
