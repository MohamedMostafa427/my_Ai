package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import x8.h0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final Object b(kotlin.coroutines.d dVar, Object obj, Object obj2, m8.p pVar, e8.c cVar) {
        Object objI = h0.i(dVar, obj2);
        try {
            r rVar = new r(cVar, dVar);
            Object objE = !(pVar instanceof BaseContinuationImpl) ? kotlin.coroutines.intrinsics.a.e(pVar, obj, rVar) : ((m8.p) kotlin.jvm.internal.o.c(pVar, 2)).invoke(obj, rVar);
            h0.f(dVar, objI);
            if (objE == kotlin.coroutines.intrinsics.a.f()) {
                kotlin.coroutines.jvm.internal.f.c(cVar);
            }
            return objE;
        } catch (Throwable th) {
            h0.f(dVar, objI);
            throw th;
        }
    }

    public static /* synthetic */ Object c(kotlin.coroutines.d dVar, Object obj, Object obj2, m8.p pVar, e8.c cVar, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = h0.g(dVar);
        }
        return b(dVar, obj, obj2, pVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.coroutines.flow.c d(kotlinx.coroutines.flow.c cVar, kotlin.coroutines.d dVar) {
        return ((cVar instanceof q) || (cVar instanceof l)) ? cVar : new UndispatchedContextCollector(cVar, dVar);
    }
}
