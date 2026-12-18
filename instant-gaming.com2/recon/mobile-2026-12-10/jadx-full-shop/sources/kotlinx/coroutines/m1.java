package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 extends l1 implements s0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f15279h;

    public m1(Executor executor) {
        this.f15279h = executor;
        x8.a.a(J0());
    }

    private final void K0(kotlin.coroutines.d dVar, RejectedExecutionException rejectedExecutionException) {
        w1.c(dVar, j1.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture L0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, kotlin.coroutines.d dVar, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            K0(dVar, e10);
            return null;
        }
    }

    @Override // kotlinx.coroutines.s0
    public a1 J(long j10, Runnable runnable, kotlin.coroutines.d dVar) {
        long j11;
        Runnable runnable2;
        kotlin.coroutines.d dVar2;
        Executor executorJ0 = J0();
        ScheduledFuture scheduledFutureL0 = null;
        ScheduledExecutorService scheduledExecutorService = executorJ0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorJ0 : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            runnable2 = runnable;
            dVar2 = dVar;
            scheduledFutureL0 = L0(scheduledExecutorService, runnable2, dVar2, j11);
        } else {
            j11 = j10;
            runnable2 = runnable;
            dVar2 = dVar;
        }
        return scheduledFutureL0 != null ? new z0(scheduledFutureL0) : o0.f15286m.J(j11, runnable2, dVar2);
    }

    @Override // kotlinx.coroutines.l1
    public Executor J0() {
        return this.f15279h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorJ0 = J0();
        ExecutorService executorService = executorJ0 instanceof ExecutorService ? (ExecutorService) executorJ0 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof m1) && ((m1) obj).J0() == J0();
    }

    public int hashCode() {
        return System.identityHashCode(J0());
    }

    @Override // kotlinx.coroutines.s0
    public void o(long j10, l lVar) {
        long j11;
        Executor executorJ0 = J0();
        ScheduledFuture scheduledFutureL0 = null;
        ScheduledExecutorService scheduledExecutorService = executorJ0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorJ0 : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            scheduledFutureL0 = L0(scheduledExecutorService, new j2(this, lVar), lVar.getContext(), j11);
        } else {
            j11 = j10;
        }
        if (scheduledFutureL0 != null) {
            p.c(lVar, new j(scheduledFutureL0));
        } else {
            o0.f15286m.o(j11, lVar);
        }
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        return J0().toString();
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        try {
            Executor executorJ0 = J0();
            c.a();
            executorJ0.execute(runnable);
        } catch (RejectedExecutionException e10) {
            c.a();
            K0(dVar, e10);
            y0.b().w0(dVar, runnable);
        }
    }
}
