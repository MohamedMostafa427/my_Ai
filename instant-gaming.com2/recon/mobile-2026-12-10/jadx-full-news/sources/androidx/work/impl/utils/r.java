package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkDatabase f5857a;

    public r(WorkDatabase workDatabase) {
        kotlin.jvm.internal.k.f(workDatabase, "workDatabase");
        this.f5857a = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer c(r rVar, int i10, int i11) {
        int iD = s.d(rVar.f5857a, "next_job_scheduler_id");
        if (i10 > iD || iD > i11) {
            s.e(rVar.f5857a, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = iD;
        }
        return Integer.valueOf(i10);
    }

    public final int b(final int i10, final int i11) {
        Object objN = this.f5857a.N(new Callable() { // from class: androidx.work.impl.utils.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.c(this.f5850a, i10, i11);
            }
        });
        kotlin.jvm.internal.k.e(objN, "runInTransaction(...)");
        return ((Number) objN).intValue();
    }
}
