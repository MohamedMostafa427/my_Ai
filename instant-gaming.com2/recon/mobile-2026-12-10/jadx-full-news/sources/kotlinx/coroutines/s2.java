package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s2 {
    public static final TimeoutCancellationException a(long j10, s0 s0Var, u1 u1Var) {
        return new TimeoutCancellationException("Timed out waiting for " + j10 + " ms", u1Var);
    }

    private static final Object b(r2 r2Var, m8.p pVar) {
        w1.d(r2Var, t0.b(r2Var.f18584h.getContext()).J(r2Var.f15284i, r2Var, r2Var.getContext()));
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
