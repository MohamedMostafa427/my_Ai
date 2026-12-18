package kotlinx.coroutines;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n1 {
    public static final Executor a(h0 h0Var) {
        Executor executorJ0;
        l1 l1Var = h0Var instanceof l1 ? (l1) h0Var : null;
        return (l1Var == null || (executorJ0 = l1Var.J0()) == null) ? new x0(h0Var) : executorJ0;
    }

    public static final h0 b(Executor executor) {
        h0 h0Var;
        x0 x0Var = executor instanceof x0 ? (x0) executor : null;
        return (x0Var == null || (h0Var = x0Var.f15351a) == null) ? new m1(executor) : h0Var;
    }
}
