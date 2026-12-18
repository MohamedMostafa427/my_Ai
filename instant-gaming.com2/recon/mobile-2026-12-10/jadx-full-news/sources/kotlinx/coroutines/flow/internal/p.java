package kotlinx.coroutines.flow.internal;

import androidx.recyclerview.widget.RecyclerView;
import kotlinx.coroutines.u1;
import x8.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public static final void b(final SafeCollector safeCollector, kotlin.coroutines.d dVar) {
        if (((Number) dVar.j0(0, new m8.p() { // from class: kotlinx.coroutines.flow.internal.o
            @Override // m8.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(p.c(safeCollector, ((Integer) obj).intValue(), (kotlin.coroutines.d.b) obj2));
            }
        })).intValue() == safeCollector.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector.collectContext + ",\n\t\tbut emission happened in " + dVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(SafeCollector safeCollector, int i10, kotlin.coroutines.d.b bVar) {
        kotlin.coroutines.d.c key = bVar.getKey();
        kotlin.coroutines.d.b bVarA = safeCollector.collectContext.a(key);
        if (key != u1.f15345f) {
            return bVar != bVarA ? RecyclerView.UNDEFINED_DURATION : i10 + 1;
        }
        u1 u1Var = (u1) bVarA;
        kotlin.jvm.internal.k.d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        u1 u1VarD = d((u1) bVar, u1Var);
        if (u1VarD == u1Var) {
            return u1Var == null ? i10 : i10 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + u1VarD + ", expected child of " + u1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final u1 d(u1 u1Var, u1 u1Var2) {
        while (u1Var != null) {
            if (u1Var == u1Var2 || !(u1Var instanceof w)) {
                return u1Var;
            }
            u1Var = ((w) u1Var).b0();
        }
        return null;
    }
}
