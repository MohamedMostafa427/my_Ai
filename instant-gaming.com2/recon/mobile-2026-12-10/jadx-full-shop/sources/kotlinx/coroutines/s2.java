package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s2 {
    public static final TimeoutCancellationException a(long j10, s0 s0Var, u1 u1Var) {
        return new TimeoutCancellationException("Timed out waiting for " + j10 + " ms", u1Var);
    }

    private static final Object b(r2 r2Var, m8.p pVar) {
        w1.d(r2Var, t0.b(r2Var.f18600h.getContext()).J(r2Var.f15300i, r2Var, r2Var.getContext()));
        return y8.b.e(r2Var, r2Var, pVar);
    }

    public static final Object c(long j10, m8.p pVar, e8.c cVar) {
        if (j10 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objB = b(new r2(j10, cVar), pVar);
        if (objB == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objB;
    }

    public static final Object d(long j10, m8.p pVar, e8.c cVar) {
        return c(t0.c(j10), pVar, cVar);
    }
}
