package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(e8.c cVar) {
        Object objB;
        if (cVar instanceof x8.h) {
            return ((x8.h) cVar).toString();
        }
        try {
            Result.a aVar = Result.f14944a;
            objB = Result.b(cVar + '@' + b(cVar));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f14944a;
            objB = Result.b(kotlin.d.a(th));
        }
        if (Result.d(objB) != null) {
            objB = cVar.getClass().getName() + '@' + b(cVar);
        }
        return (String) objB;
    }
}
