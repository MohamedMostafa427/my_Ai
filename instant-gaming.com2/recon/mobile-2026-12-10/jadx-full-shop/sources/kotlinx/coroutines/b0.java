package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 {
    public static final Object a(Object obj, e8.c cVar) {
        if (!(obj instanceof a0)) {
            return Result.b(obj);
        }
        Result.a aVar = Result.f14944a;
        return Result.b(kotlin.d.a(((a0) obj).f15084a));
    }

    public static final Object b(Object obj) {
        Throwable thD = Result.d(obj);
        return thD == null ? obj : new a0(thD, false, 2, null);
    }

    public static final Object c(Object obj, l lVar) {
        Throwable thD = Result.d(obj);
        return thD == null ? obj : new a0(thD, false, 2, null);
    }
}
