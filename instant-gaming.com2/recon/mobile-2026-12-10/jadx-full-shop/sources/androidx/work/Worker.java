package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(workerParams, "workerParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i p(Worker worker) {
        return worker.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s.a q(Worker worker) {
        return worker.n();
    }

    @Override // androidx.work.s
    public ListenableFuture c() {
        Executor executorB = b();
        kotlin.jvm.internal.j.e(executorB, "getBackgroundExecutor(...)");
        return s0.e(executorB, new m8.a() { // from class: androidx.work.l0
            @Override // m8.a
            public final Object invoke() {
                return Worker.p(this.f5888a);
            }
        });
    }

    @Override // androidx.work.s
    public final ListenableFuture j() {
        Executor executorB = b();
        kotlin.jvm.internal.j.e(executorB, "getBackgroundExecutor(...)");
        return s0.e(executorB, new m8.a() { // from class: androidx.work.k0
            @Override // m8.a
            public final Object invoke() {
                return Worker.q(this.f5887a);
            }
        });
    }

    public abstract s.a n();

    public i o() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}
