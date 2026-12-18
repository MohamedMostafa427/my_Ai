package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class h {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final Object a(kotlin.coroutines.d dVar, m8.p pVar) {
        e1 e1VarA;
        kotlin.coroutines.d dVarK;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.coroutines.c cVar = (kotlin.coroutines.c) dVar.a(kotlin.coroutines.c.f14981b);
        if (cVar == null) {
            e1VarA = p2.f15276a.b();
            dVarK = f0.k(o1.f15272a, dVar.f(e1VarA));
        } else {
            e1 e1Var = cVar instanceof e1 ? (e1) cVar : null;
            if (e1Var == null) {
                e1VarA = p2.f15276a.a();
            } else {
                e1 e1Var2 = e1Var.U0() ? e1Var : null;
                if (e1Var2 == null) {
                    e1VarA = p2.f15276a.a();
                } else {
                    e1VarA = e1Var2;
                }
            }
            dVarK = f0.k(o1.f15272a, dVar);
        }
        e eVar = new e(dVarK, threadCurrentThread, e1VarA);
        eVar.U0(CoroutineStart.DEFAULT, eVar, pVar);
        return eVar.V0();
    }

    public static /* synthetic */ Object b(kotlin.coroutines.d dVar, m8.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = EmptyCoroutineContext.f14977a;
        }
        return g.e(dVar, pVar);
    }
}
