package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
