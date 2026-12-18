package com.google.common.util.concurrent;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Executor f11451a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractFuture f11452c;

        a(Executor executor, AbstractFuture abstractFuture) {
            this.f11451a = executor;
            this.f11452c = abstractFuture;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f11451a.execute(runnable);
            } catch (RejectedExecutionException e10) {
                this.f11452c.setException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b extends com.google.common.util.concurrent.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExecutorService f11453a;

        b(ExecutorService executorService) {
            this.f11453a = (ExecutorService) com.google.common.base.j.j(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f11453a.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f11453a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f11453a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f11453a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f11453a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            return this.f11453a.shutdownNow();
        }

        public final String toString() {
            String string = super.toString();
            String strValueOf = String.valueOf(this.f11453a);
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2 + strValueOf.length());
            sb.append(string);
            sb.append("[");
            sb.append(strValueOf);
            sb.append("]");
            return sb.toString();
        }
    }

    public static Executor a() {
        return DirectExecutor.INSTANCE;
    }

    public static z b(ScheduledExecutorService scheduledExecutorService) {
        return scheduledExecutorService instanceof z ? (z) scheduledExecutorService : new c(scheduledExecutorService);
    }

    public static Executor c(Executor executor) {
        return new SequentialExecutor(executor);
    }

    static Executor d(Executor executor, AbstractFuture abstractFuture) {
        com.google.common.base.j.j(executor);
        com.google.common.base.j.j(abstractFuture);
        return executor == a() ? executor : new a(executor, abstractFuture);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c extends b implements z {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ScheduledExecutorService f11454c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static final class a extends q.a implements x {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final ScheduledFuture f11455c;

            public a(ListenableFuture listenableFuture, ScheduledFuture scheduledFuture) {
                super(listenableFuture);
                this.f11455c = scheduledFuture;
            }

            @Override // com.google.common.util.concurrent.p, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                boolean zCancel = super.cancel(z10);
                if (zCancel) {
                    this.f11455c.cancel(z10);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f11455c.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f11455c.getDelay(timeUnit);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static final class b extends AbstractFuture.i implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Runnable f11456a;

            public b(Runnable runnable) {
                this.f11456a = (Runnable) com.google.common.base.j.j(runnable);
            }

            @Override // com.google.common.util.concurrent.AbstractFuture
            protected String pendingToString() {
                String strValueOf = String.valueOf(this.f11456a);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 7);
                sb.append("task=[");
                sb.append(strValueOf);
                sb.append("]");
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f11456a.run();
                } catch (Throwable th) {
                    setException(th);
                    throw com.google.common.base.o.e(th);
                }
            }
        }

        c(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f11454c = (ScheduledExecutorService) com.google.common.base.j.j(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public x scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f11454c.scheduleAtFixedRate(bVar, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public x scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f11454c.scheduleWithFixedDelay(bVar, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public x schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            TrustedListenableFutureTask trustedListenableFutureTaskS = TrustedListenableFutureTask.s(runnable, null);
            return new a(trustedListenableFutureTaskS, this.f11454c.schedule(trustedListenableFutureTaskS, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public x schedule(Callable callable, long j10, TimeUnit timeUnit) {
            TrustedListenableFutureTask trustedListenableFutureTaskT = TrustedListenableFutureTask.t(callable);
            return new a(trustedListenableFutureTaskT, this.f11454c.schedule(trustedListenableFutureTaskT, j10, timeUnit));
        }
    }
}
