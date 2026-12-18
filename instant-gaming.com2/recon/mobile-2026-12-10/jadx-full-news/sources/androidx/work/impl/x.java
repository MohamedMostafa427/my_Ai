package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5876a = androidx.work.t.i("Schedulers");

    public static /* synthetic */ void b(List list, n2.z zVar, androidx.work.b bVar, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((u) it.next()).e(zVar.b());
        }
        f(bVar, workDatabase, list);
    }

    static u c(Context context, WorkDatabase workDatabase, androidx.work.b bVar) {
        k2.k kVar = new k2.k(context, workDatabase, bVar);
        androidx.work.impl.utils.e0.c(context, SystemJobService.class, true);
        androidx.work.t.e().a(f5876a, "Created SystemJobScheduler and enabled SystemJobService");
        return kVar;
    }

    private static void d(n2.n0 n0Var, androidx.work.a aVar, List list) {
        if (list.size() > 0) {
            long jCurrentTimeMillis = aVar.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n0Var.c(((n2.m0) it.next()).f15707a, jCurrentTimeMillis);
            }
        }
    }

    public static void e(final List list, s sVar, final Executor executor, final WorkDatabase workDatabase, final androidx.work.b bVar) {
        sVar.e(new e() { // from class: androidx.work.impl.v
            @Override // androidx.work.impl.e
            public final void c(n2.z zVar, boolean z10) {
                executor.execute(new Runnable() { // from class: androidx.work.impl.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        x.b(list, zVar, bVar, workDatabase);
                    }
                });
            }
        });
    }

    public static void f(androidx.work.b bVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        n2.n0 n0VarX = workDatabase.X();
        workDatabase.h();
        try {
            List listR = n0VarX.r();
            d(n0VarX, bVar.a(), listR);
            List listG = n0VarX.g(bVar.h());
            d(n0VarX, bVar.a(), listG);
            if (listR != null) {
                listG.addAll(listR);
            }
            List listB = n0VarX.B(200);
            workDatabase.P();
            workDatabase.p();
            if (listG.size() > 0) {
                n2.m0[] m0VarArr = (n2.m0[]) listG.toArray(new n2.m0[listG.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    u uVar = (u) it.next();
                    if (uVar.d()) {
                        uVar.b(m0VarArr);
                    }
                }
            }
            if (listB.size() > 0) {
                n2.m0[] m0VarArr2 = (n2.m0[]) listB.toArray(new n2.m0[listB.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    u uVar2 = (u) it2.next();
                    if (!uVar2.d()) {
                        uVar2.b(m0VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.p();
            throw th;
        }
    }
}
