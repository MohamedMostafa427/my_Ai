package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class h {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final Object a(kotlin.coroutines.d dVar, m8.p pVar) {
        e1 e1VarA;
        kotlin.coroutines.d dVarK;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.coroutines.c cVar = (kotlin.coroutines.c) dVar.a(kotlin.coroutines.c.f14998b);
        if (cVar == null) {
            e1VarA = p2.f15292a.b();
            dVarK = f0.k(o1.f15288a, dVar.f(e1VarA));
        } else {
            e1 e1Var = cVar instanceof e1 ? (e1) cVar : null;
            if (e1Var == null) {
                e1VarA = p2.f15292a.a();
            } else {
                e1 e1Var2 = e1Var.U0() ? e1Var : null;
                if (e1Var2 == null) {
                    e1VarA = p2.f15292a.a();
                } else {
                    e1VarA = e1Var2;
                }
            }
            dVarK = f0.k(o1.f15288a, dVar);
        }
        e eVar = new e(dVarK, threadCurrentThread, e1VarA);
        eVar.U0(CoroutineStart.DEFAULT, eVar, pVar);
        return eVar.V0();
    }

    public static /* synthetic */ Object b(kotlin.coroutines.d dVar, m8.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = EmptyCoroutineContext.f14994a;
        }
        return g.e(dVar, pVar);
    }
}
