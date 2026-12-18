package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 {
    public static final Object a(long j10, e8.c cVar) {
        if (j10 <= 0) {
            return z7.m.f18844a;
        }
        n nVar = new n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
        nVar.E();
        if (j10 < Long.MAX_VALUE) {
            b(nVar.getContext()).o(j10, nVar);
        }
        Object objY = nVar.y();
        if (objY == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objY == kotlin.coroutines.intrinsics.a.f() ? objY : z7.m.f18844a;
    }

    public static final s0 b(kotlin.coroutines.d dVar) {
        kotlin.coroutines.d.b bVarA = dVar.a(kotlin.coroutines.c.f14998b);
        s0 s0Var = bVarA instanceof s0 ? (s0) bVarA : null;
        return s0Var == null ? p0.a() : s0Var;
    }

    public static final long c(long j10) {
        boolean zC = v8.a.C(j10);
        if (zC) {
            return v8.a.n(v8.a.D(j10, v8.c.p(999999L, DurationUnit.NANOSECONDS)));
        }
        if (zC) {
            throw new NoWhenBranchMatchedException();
        }
        return 0L;
    }
}
