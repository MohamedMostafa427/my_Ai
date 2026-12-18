package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x {
    public static final v a(u1 u1Var) {
        return new w(u1Var);
    }

    public static /* synthetic */ v b(u1 u1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u1Var = null;
        }
        return a(u1Var);
    }

    public static final boolean c(v vVar, Object obj) {
        Throwable thD = Result.d(obj);
        return thD == null ? vVar.d0(obj) : vVar.Z(thD);
    }
}
