package androidx.work.impl.utils;

import androidx.work.ListenableFutureKt;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    public static final ListenableFuture c(WorkDatabase workDatabase, o2.b executor, final androidx.work.i0 querySpec) {
        kotlin.jvm.internal.j.f(workDatabase, "<this>");
        kotlin.jvm.internal.j.f(executor, "executor");
        kotlin.jvm.internal.j.f(querySpec, "querySpec");
        return e(workDatabase, executor, new m8.l() { // from class: androidx.work.impl.utils.j0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return l0.d(querySpec, (WorkDatabase) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(androidx.work.i0 i0Var, WorkDatabase db) {
        kotlin.jvm.internal.j.f(db, "db");
        Object objApply = n2.m0.B.apply(db.T().a(h0.b(i0Var)));
        kotlin.jvm.internal.j.e(objApply, "apply(...)");
        return (List) objApply;
    }

    private static final ListenableFuture e(final WorkDatabase workDatabase, o2.b bVar, final m8.l lVar) {
        o2.a aVarC = bVar.c();
        kotlin.jvm.internal.j.e(aVarC, "getSerialTaskExecutor(...)");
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
