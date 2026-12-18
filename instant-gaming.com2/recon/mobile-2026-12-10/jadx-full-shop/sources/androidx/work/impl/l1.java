package androidx.work.impl;

import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import n2.u1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {
    public static final androidx.work.w e(final e1 e1Var, final String name, final androidx.work.j0 workRequest) {
        kotlin.jvm.internal.j.f(e1Var, "<this>");
        kotlin.jvm.internal.j.f(name, "name");
        kotlin.jvm.internal.j.f(workRequest, "workRequest");
        androidx.work.f0 f0VarO = e1Var.m().o();
        String str = "enqueueUniquePeriodic_" + name;
        o2.a aVarC = e1Var.v().c();
        kotlin.jvm.internal.j.e(aVarC, "getSerialTaskExecutor(...)");
        return androidx.work.a0.c(f0VarO, str, aVarC, new m8.a() { // from class: androidx.work.impl.h1
            @Override // m8.a
            public final Object invoke() {
                return l1.f(e1Var, name, workRequest);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m f(final e1 e1Var, final String str, final androidx.work.j0 j0Var) {
        m8.a aVar = new m8.a() { // from class: androidx.work.impl.i1
            @Override // m8.a
            public final Object invoke() {
                return l1.g(j0Var, e1Var, str);
            }
        };
        n2.n0 n0VarX = e1Var.t().X();
        List listD = n0VarX.d(str);
        if (listD.size() > 1) {
            throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
        }
        n2.m0.b bVar = (n2.m0.b) kotlin.collections.k.O(listD);
        if (bVar == null) {
            aVar.invoke();
            return z7.m.f18844a;
        }
        n2.m0 m0VarT = n0VarX.t(bVar.f15748a);
        if (m0VarT == null) {
            throw new IllegalStateException("WorkSpec with " + bVar.f15748a + ", that matches a name \"" + str + "\", wasn't found");
        }
        if (!m0VarT.o()) {
            throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
        }
        if (bVar.f15749b == WorkInfo.State.CANCELLED) {
            n0VarX.a(bVar.f15748a);
            aVar.invoke();
            return z7.m.f18844a;
        }
        n2.m0 m0VarE = n2.m0.e(j0Var.d(), bVar.f15748a, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554430, null);
        s sVarQ = e1Var.q();
        kotlin.jvm.internal.j.e(sVarQ, "getProcessor(...)");
        WorkDatabase workDatabaseT = e1Var.t();
        kotlin.jvm.internal.j.e(workDatabaseT, "getWorkDatabase(...)");
        androidx.work.b bVarM = e1Var.m();
        kotlin.jvm.internal.j.e(bVarM, "<get-configuration>(...)");
        List listR = e1Var.r();
        kotlin.jvm.internal.j.e(listR, "getSchedulers(...)");
        h(sVarQ, workDatabaseT, bVarM, listR, m0VarE, j0Var.c());
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m g(androidx.work.j0 j0Var, e1 e1Var, String str) {
        androidx.work.impl.utils.k.b(new e0(e1Var, str, ExistingWorkPolicy.KEEP, kotlin.collections.k.e(j0Var)));
        return z7.m.f18844a;
    }

    private static final WorkManager.UpdateResult h(s sVar, final WorkDatabase workDatabase, androidx.work.b bVar, final List list, final n2.m0 m0Var, final Set set) {
        final String str = m0Var.f15723a;
        final n2.m0 m0VarT = workDatabase.X().t(str);
        if (m0VarT == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (m0VarT.f15724b.b()) {
            return WorkManager.UpdateResult.NOT_APPLIED;
        }
        if (m0VarT.o() ^ m0Var.o()) {
            m8.l lVar = new m8.l() { // from class: androidx.work.impl.j1
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return l1.i((n2.m0) obj);
                }
            };
            throw new UnsupportedOperationException("Can't update " + ((String) lVar.invoke(m0VarT)) + " Worker to " + ((String) lVar.invoke(m0Var)) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zK = sVar.k(str);
        if (!zK) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((u) it.next()).e(str);
            }
        }
        workDatabase.O(new Runnable() { // from class: androidx.work.impl.k1
            @Override // java.lang.Runnable
            public final void run() {
                l1.j(workDatabase, m0VarT, m0Var, list, str, set, zK);
            }
        });
        if (!zK) {
            x.f(bVar, workDatabase, list);
        }
        return zK ? WorkManager.UpdateResult.APPLIED_FOR_NEXT_RUN : WorkManager.UpdateResult.APPLIED_IMMEDIATELY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(n2.m0 spec) {
        kotlin.jvm.internal.j.f(spec, "spec");
        return spec.o() ? "Periodic" : "OneTime";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(WorkDatabase workDatabase, n2.m0 m0Var, n2.m0 m0Var2, List list, String str, Set set, boolean z10) {
        n2.n0 n0VarX = workDatabase.X();
        u1 u1VarY = workDatabase.Y();
        n2.m0 m0VarE = n2.m0.e(m0Var2, null, m0Var.f15724b, null, null, null, null, 0L, 0L, 0L, null, m0Var.f15733k, null, 0L, m0Var.f15736n, 0L, 0L, false, null, m0Var.j(), m0Var.g() + 1, m0Var.h(), m0Var.i(), 0, null, null, 29613053, null);
        if (m0Var2.i() == 1) {
            m0VarE.p(m0Var2.h());
            m0VarE.q(m0VarE.i() + 1);
        }
        n0VarX.l(androidx.work.impl.utils.l.c(list, m0VarE));
        u1VarY.d(str);
        u1VarY.c(str, set);
        if (z10) {
            return;
        }
        n0VarX.c(str, -1L);
        workDatabase.W().a(str);
    }
}
