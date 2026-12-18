package androidx.work.impl.utils;

import androidx.work.ListenableFutureKt;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    public static final ListenableFuture c(WorkDatabase workDatabase, o2.b executor, final androidx.work.i0 querySpec) {
        kotlin.jvm.internal.k.f(workDatabase, "<this>");
        kotlin.jvm.internal.k.f(executor, "executor");
        kotlin.jvm.internal.k.f(querySpec, "querySpec");
        return e(workDatabase, executor, new m8.l() { // from class: androidx.work.impl.utils.j0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return l0.d(querySpec, (WorkDatabase) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(androidx.work.i0 i0Var, WorkDatabase db) {
        kotlin.jvm.internal.k.f(db, "db");
        Object objApply = n2.m0.B.apply(db.T().a(h0.b(i0Var)));
        kotlin.jvm.internal.k.e(objApply, "apply(...)");
        return (List) objApply;
    }

    private static final ListenableFuture e(final WorkDatabase workDatabase, o2.b bVar, final m8.l lVar) {
        o2.a aVarC = bVar.c();
        kotlin.jvm.internal.k.e(aVarC, "getSerialTaskExecutor(...)");
        return ListenableFutureKt.f(aVarC, "loadStatusFuture", new m8.a() { // from class: androidx.work.impl.utils.k0
            @Override // m8.a
            public final Object invoke() {
                return l0.f(lVar, workDatabase);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(m8.l lVar, WorkDatabase workDatabase) {
        return lVar.invoke(workDatabase);
    }
}
