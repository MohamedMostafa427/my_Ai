package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(workerParams, "workerParams");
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
        kotlin.jvm.internal.k.e(executorB, "getBackgroundExecutor(...)");
        return s0.e(executorB, new m8.a() { // from class: androidx.work.l0
            @Override // m8.a
            public final Object invoke() {
                return Worker.p(this.f5893a);
            }
        });
    }

    @Override // androidx.work.s
    public final ListenableFuture j() {
        Executor executorB = b();
        kotlin.jvm.internal.k.e(executorB, "getBackgroundExecutor(...)");
        return s0.e(executorB, new m8.a() { // from class: androidx.work.k0
            @Override // m8.a
            public final Object invoke() {
                return Worker.q(this.f5892a);
            }
        });
    }

    public abstract s.a n();

    public i o() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}
