package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final void a(WorkDatabase workDatabase, androidx.work.b configuration, androidx.work.impl.e0 continuation) {
        int i10;
        kotlin.jvm.internal.j.f(workDatabase, "workDatabase");
        kotlin.jvm.internal.j.f(configuration, "configuration");
        kotlin.jvm.internal.j.f(continuation, "continuation");
        List listR = kotlin.collections.k.r(continuation);
        int i11 = 0;
        while (!listR.isEmpty()) {
            androidx.work.impl.e0 e0Var = (androidx.work.impl.e0) kotlin.collections.k.C(listR);
            List listG = e0Var.g();
            kotlin.jvm.internal.j.e(listG, "getWork(...)");
            if (listG == null || !listG.isEmpty()) {
                Iterator it = listG.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((androidx.work.j0) it.next()).d().f15732j.g() && (i10 = i10 + 1) < 0) {
                        kotlin.collections.k.u();
                    }
                }
            } else {
                i10 = 0;
            }
            i11 += i10;
            List listF = e0Var.f();
            if (listF != null) {
                listR.addAll(listF);
            }
        }
        if (i11 == 0) {
            return;
        }
        int iZ = workDatabase.X().z();
        int iB = configuration.b();
        if (iZ + i11 <= iB) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + iB + ";\nalready enqueued count: " + iZ + ";\ncurrent enqueue operation count: " + i11 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    public static final n2.m0 b(n2.m0 workSpec) {
        kotlin.jvm.internal.j.f(workSpec, "workSpec");
        boolean zI = workSpec.f15727e.i("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean zI2 = workSpec.f15727e.i("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean zI3 = workSpec.f15727e.i("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (zI || !zI2 || !zI3) {
            return workSpec;
        }
        return n2.m0.e(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, new androidx.work.f.a().c(workSpec.f15727e).i("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", workSpec.f15725c).a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554411, null);
    }

    public static final n2.m0 c(List schedulers, n2.m0 workSpec) {
        kotlin.jvm.internal.j.f(schedulers, "schedulers");
        kotlin.jvm.internal.j.f(workSpec, "workSpec");
        return b(workSpec);
    }
}
