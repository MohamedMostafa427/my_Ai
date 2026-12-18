package androidx.work.impl.utils;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5836a = androidx.work.t.i("EnqueueRunnable");

    public static boolean a(androidx.work.impl.e0 e0Var) {
        e1 e1VarH = e0Var.h();
        WorkDatabase workDatabaseT = e1VarH.t();
        workDatabaseT.h();
        try {
            l.a(workDatabaseT, e1VarH.m(), e0Var);
            boolean zE = e(e0Var);
            workDatabaseT.P();
            return zE;
        } finally {
            workDatabaseT.p();
        }
    }

    public static void b(androidx.work.impl.e0 e0Var) {
        if (!e0Var.i()) {
            if (a(e0Var)) {
                f(e0Var);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + e0Var + ")");
        }
    }

    private static boolean c(androidx.work.impl.e0 e0Var) {
        boolean zD = d(e0Var.h(), e0Var.g(), (String[]) androidx.work.impl.e0.m(e0Var).toArray(new String[0]), e0Var.e(), e0Var.c());
        e0Var.l();
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    private static boolean d(e1 e1Var, List list, String[] strArr, String str, ExistingWorkPolicy existingWorkPolicy) {
        boolean z10;
        boolean z11;
        boolean z12;
        e1 e1Var2;
        WorkDatabase workDatabase;
        boolean z13;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = e1Var.m().a().currentTimeMillis();
        WorkDatabase workDatabaseT = e1Var.t();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                n2.m0 m0VarT = workDatabaseT.X().t(str2);
                if (m0VarT == null) {
                    androidx.work.t.e().c(f5836a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    return false;
                }
                WorkInfo.State state = m0VarT.f15708b;
                z12 &= state == WorkInfo.State.SUCCEEDED;
                if (state == WorkInfo.State.FAILED) {
                    z11 = true;
                } else if (state == WorkInfo.State.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            e1Var2 = e1Var;
            workDatabase = workDatabaseT;
            z13 = false;
        } else {
            List<n2.m0.b> listD = workDatabaseT.X().d(str);
            if (listD.isEmpty()) {
                e1Var2 = e1Var;
                workDatabase = workDatabaseT;
            } else if (existingWorkPolicy == ExistingWorkPolicy.APPEND || existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                e1Var2 = e1Var;
                n2.b bVarR = workDatabaseT.R();
                List arrayList = new ArrayList();
                for (n2.m0.b bVar : listD) {
                    if (!bVarR.d(bVar.f15732a)) {
                        WorkInfo.State state2 = bVar.f15733b;
                        boolean z15 = (state2 == WorkInfo.State.SUCCEEDED) & z12;
                        if (state2 == WorkInfo.State.FAILED) {
                            z11 = true;
                        } else if (state2 == WorkInfo.State.CANCELLED) {
                            z10 = true;
                        }
                        arrayList.add(bVar.f15732a);
                        z12 = z15;
                    }
                    workDatabaseT = workDatabaseT;
                }
                workDatabase = workDatabaseT;
                if (existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE && (z10 || z11)) {
                    n2.n0 n0VarX = workDatabase.X();
                    Iterator it = n0VarX.d(str).iterator();
                    while (it.hasNext()) {
                        n0VarX.a(((n2.m0.b) it.next()).f15732a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z10 = false;
                    z11 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z14 = strArr2.length > 0;
            } else {
                if (existingWorkPolicy == ExistingWorkPolicy.KEEP) {
                    Iterator it2 = listD.iterator();
                    while (it2.hasNext()) {
                        WorkInfo.State state3 = ((n2.m0.b) it2.next()).f15733b;
                        if (state3 == WorkInfo.State.ENQUEUED || state3 == WorkInfo.State.RUNNING) {
                            return false;
                        }
                    }
                }
                e1Var2 = e1Var;
                j.r(str, e1Var2);
                n2.n0 n0VarX2 = workDatabaseT.X();
                Iterator it3 = listD.iterator();
                while (it3.hasNext()) {
                    n0VarX2.a(((n2.m0.b) it3.next()).f15732a);
                }
                workDatabase = workDatabaseT;
                z13 = true;
            }
            z13 = false;
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            androidx.work.j0 j0Var = (androidx.work.j0) it4.next();
            n2.m0 m0VarD = j0Var.d();
            if (!z14 || z12) {
                m0VarD.f15720n = jCurrentTimeMillis;
            } else if (z11) {
                m0VarD.f15708b = WorkInfo.State.FAILED;
            } else if (z10) {
                m0VarD.f15708b = WorkInfo.State.CANCELLED;
            } else {
                m0VarD.f15708b = WorkInfo.State.BLOCKED;
            }
            if (m0VarD.f15708b == WorkInfo.State.ENQUEUED) {
                z13 = true;
            }
            workDatabase.X().p(l.c(e1Var2.r(), m0VarD));
            if (z14) {
                int length = strArr2.length;
                int i10 = 0;
                while (i10 < length) {
                    workDatabase.R().a(new n2.a(j0Var.b(), strArr2[i10]));
                    i10++;
                    it4 = it4;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            Iterator it5 = it4;
            workDatabase.Y().c(j0Var.b(), j0Var.c());
            if (!zIsEmpty) {
                workDatabase.V().a(new n2.a0(str, j0Var.b()));
            }
            it4 = it5;
            strArr2 = strArr3;
        }
        return z13;
    }

    private static boolean e(androidx.work.impl.e0 e0Var) {
        List<androidx.work.impl.e0> listF = e0Var.f();
        boolean zE = false;
        if (listF != null) {
            for (androidx.work.impl.e0 e0Var2 : listF) {
                if (e0Var2.k()) {
                    androidx.work.t.e().k(f5836a, "Already enqueued work ids (" + TextUtils.join(", ", e0Var2.d()) + ")");
                } else {
                    zE |= e(e0Var2);
                }
            }
        }
        return c(e0Var) | zE;
    }

    public static void f(androidx.work.impl.e0 e0Var) {
        e1 e1VarH = e0Var.h();
        androidx.work.impl.x.f(e1VarH.m(), e1VarH.t(), e1VarH.r());
    }
}
