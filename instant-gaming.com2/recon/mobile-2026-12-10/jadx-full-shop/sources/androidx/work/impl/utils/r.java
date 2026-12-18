package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkDatabase f5852a;

    public r(WorkDatabase workDatabase) {
        kotlin.jvm.internal.j.f(workDatabase, "workDatabase");
        this.f5852a = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer c(r rVar, int i10, int i11) {
        int iD = s.d(rVar.f5852a, "next_job_scheduler_id");
        if (i10 > iD || iD > i11) {
            s.e(rVar.f5852a, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = iD;
        }
        return Integer.valueOf(i10);
    }

    public final int b(final int i10, final int i11) {
        Object objN = this.f5852a.N(new Callable() { // from class: androidx.work.impl.utils.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.c(this.f5845a, i10, i11);
            }
        });
        kotlin.jvm.internal.j.e(objN, "runInTransaction(...)");
        return ((Number) objN).intValue();
    }
}
