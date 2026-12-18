package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 {
    public static final Object a(Object obj, e8.c cVar) {
        if (!(obj instanceof a0)) {
            return Result.b(obj);
        }
        Result.a aVar = Result.f14927a;
        return Result.b(kotlin.d.a(((a0) obj).f15068a));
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
