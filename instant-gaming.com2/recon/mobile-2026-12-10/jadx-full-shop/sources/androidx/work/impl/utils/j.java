package androidx.work.impl.utils;

import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e1;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    private static final void i(e1 e1Var, String str) {
        WorkDatabase workDatabaseT = e1Var.t();
        kotlin.jvm.internal.j.e(workDatabaseT, "getWorkDatabase(...)");
        w(workDatabaseT, str);
        androidx.work.impl.s sVarQ = e1Var.q();
        kotlin.jvm.internal.j.e(sVarQ, "getProcessor(...)");
        sVarQ.p(str, 1);
        Iterator it = e1Var.r().iterator();
        while (it.hasNext()) {
            ((androidx.work.impl.u) it.next()).e(str);
        }
    }

    public static final androidx.work.w j(final e1 workManagerImpl) {
        kotlin.jvm.internal.j.f(workManagerImpl, "workManagerImpl");
        androidx.work.f0 f0VarO = workManagerImpl.m().o();
        o2.a aVarC = workManagerImpl.v().c();
        kotlin.jvm.internal.j.e(aVarC, "getSerialTaskExecutor(...)");
        return androidx.work.a0.c(f0VarO, "CancelAllWork", aVarC, new m8.a() { // from class: androidx.work.impl.utils.d
            @Override // m8.a
            public final Object invoke() {
                return j.k(workManagerImpl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m k(final e1 e1Var) {
        final WorkDatabase workDatabaseT = e1Var.t();
        kotlin.jvm.internal.j.e(workDatabaseT, "getWorkDatabase(...)");
        workDatabaseT.O(new Runnable() { // from class: androidx.work.impl.utils.i
            @Override // java.lang.Runnable
            public final void run() {
                j.l(workDatabaseT, e1Var);
            }
        });
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(WorkDatabase workDatabase, e1 e1Var) {
        Iterator it = workDatabase.X().o().iterator();
        while (it.hasNext()) {
            i(e1Var, (String) it.next());
        }
        new f0(workDatabase).d(e1Var.m().a().currentTimeMillis());
    }

    public static final androidx.work.w m(final UUID id, final e1 workManagerImpl) {
        kotlin.jvm.internal.j.f(id, "id");
        kotlin.jvm.internal.j.f(workManagerImpl, "workManagerImpl");
        androidx.work.f0 f0VarO = workManagerImpl.m().o();
        o2.a aVarC = workManagerImpl.v().c();
        kotlin.jvm.internal.j.e(aVarC, "getSerialTaskExecutor(...)");
        return androidx.work.a0.c(f0VarO, "CancelWorkById", aVarC, new m8.a() { // from class: androidx.work.impl.utils.e
            @Override // m8.a
            public final Object invoke() {
                return j.n(workManagerImpl, id);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m n(final e1 e1Var, final UUID uuid) {
        WorkDatabase workDatabaseT = e1Var.t();
        kotlin.jvm.internal.j.e(workDatabaseT, "getWorkDatabase(...)");
        workDatabaseT.O(new Runnable() { // from class: androidx.work.impl.utils.h
            @Override // java.lang.Runnable
            public final void run() {
                j.o(e1Var, uuid);
            }
        });
        x(e1Var);
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(e1 e1Var, UUID uuid) {
        String string = uuid.toString();
        kotlin.jvm.internal.j.e(string, "toString(...)");
        i(e1Var, string);
    }

    public static final androidx.work.w p(final String name, final e1 workManagerImpl) {
        kotlin.jvm.internal.j.f(name, "name");
        kotlin.jvm.internal.j.f(workManagerImpl, "workManagerImpl");
        androidx.work.f0 f0VarO = workManagerImpl.m().o();
        String str = "CancelWorkByName_" + name;
        o2.a aVarC = workManagerImpl.v().c();
        kotlin.jvm.internal.j.e(aVarC, "getSerialTaskExecutor(...)");
        return androidx.work.a0.c(f0VarO, str, aVarC, new m8.a() { // from class: androidx.work.impl.utils.c
            @Override // m8.a
            public final Object invoke() {
                return j.q(name, workManagerImpl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m q(String str, e1 e1Var) {
        r(str, e1Var);
        x(e1Var);
        return z7.m.f18844a;
    }

    public static final void r(final String name, final e1 workManagerImpl) {
        kotlin.jvm.internal.j.f(name, "name");
        kotlin.jvm.internal.j.f(workManagerImpl, "workManagerImpl");
        final WorkDatabase workDatabaseT = workManagerImpl.t();
        kotlin.jvm.internal.j.e(workDatabaseT, "getWorkDatabase(...)");
        workDatabaseT.O(new Runnable() { // from class: androidx.work.impl.utils.f
            @Override // java.lang.Runnable
            public final void run() {
                j.s(workDatabaseT, name, workManagerImpl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(WorkDatabase workDatabase, String str, e1 e1Var) {
        Iterator it = workDatabase.X().q(str).iterator();
        while (it.hasNext()) {
            i(e1Var, (String) it.next());
        }
    }

    public static final androidx.work.w t(final String tag, final e1 workManagerImpl) {
        kotlin.jvm.internal.j.f(tag, "tag");
        kotlin.jvm.internal.j.f(workManagerImpl, "workManagerImpl");
        androidx.work.f0 f0VarO = workManagerImpl.m().o();
        String str = "CancelWorkByTag_" + tag;
        o2.a aVarC = workManagerImpl.v().c();
        kotlin.jvm.internal.j.e(aVarC, "getSerialTaskExecutor(...)");
        return androidx.work.a0.c(f0VarO, str, aVarC, new m8.a() { // from class: androidx.work.impl.utils.b
            @Override // m8.a
            public final Object invoke() {
                return j.u(workManagerImpl, tag);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m u(final e1 e1Var, final String str) {
        final WorkDatabase workDatabaseT = e1Var.t();
        kotlin.jvm.internal.j.e(workDatabaseT, "getWorkDatabase(...)");
        workDatabaseT.O(new Runnable() { // from class: androidx.work.impl.utils.g
            @Override // java.lang.Runnable
            public final void run() {
                j.v(workDatabaseT, str, e1Var);
            }
        });
        x(e1Var);
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(WorkDatabase workDatabase, String str, e1 e1Var) {
        Iterator it = workDatabase.X().w(str).iterator();
        while (it.hasNext()) {
            i(e1Var, (String) it.next());
        }
    }

    private static final void w(WorkDatabase workDatabase, String str) {
        n2.n0 n0VarX = workDatabase.X();
        n2.b bVarR = workDatabase.R();
        List listR = kotlin.collections.k.r(str);
        while (!listR.isEmpty()) {
            String str2 = (String) kotlin.collections.k.C(listR);
            WorkInfo.State stateS = n0VarX.s(str2);
            if (stateS != WorkInfo.State.SUCCEEDED && stateS != WorkInfo.State.FAILED) {
                n0VarX.v(str2);
            }
            listR.addAll(bVarR.b(str2));
        }
    }

    private static final void x(e1 e1Var) {
        androidx.work.impl.x.f(e1Var.m(), e1Var.t(), e1Var.r());
    }
}
