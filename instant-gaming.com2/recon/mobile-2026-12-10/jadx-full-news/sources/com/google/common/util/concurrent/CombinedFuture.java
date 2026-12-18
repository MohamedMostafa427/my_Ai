package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class CombinedFuture extends AggregateFuture {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CombinedFutureInterruptibleTask f11415m;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class AsyncCallableInterruptibleTask extends CombinedFutureInterruptibleTask<ListenableFuture> {
        private final h callable;

        AsyncCallableInterruptibleTask(h hVar, Executor executor) {
            super(executor);
            this.callable = (h) com.google.common.base.j.j(hVar);
        }

        String f() {
            return this.callable.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public ListenableFuture e() {
            return (ListenableFuture) com.google.common.base.j.l(this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(ListenableFuture listenableFuture) {
            CombinedFuture.this.setFuture(listenableFuture);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class CallableInterruptibleTask extends CombinedFutureInterruptibleTask<Object> {
        private final Callable<Object> callable;

        CallableInterruptibleTask(Callable callable, Executor executor) {
            super(executor);
            this.callable = (Callable) com.google.common.base.j.j(callable);
        }

        Object e() {
            return this.callable.call();
        }

        String f() {
            return this.callable.toString();
        }

        void i(Object obj) {
            CombinedFuture.this.set(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private abstract class CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {
        private final Executor listenerExecutor;

        CombinedFutureInterruptibleTask(Executor executor) {
            this.listenerExecutor = (Executor) com.google.common.base.j.j(executor);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final void a(Throwable th) {
            CombinedFuture.this.f11415m = null;
            if (th instanceof ExecutionException) {
                CombinedFuture.this.setException(((ExecutionException) th).getCause());
            } else if (th instanceof CancellationException) {
                CombinedFuture.this.cancel(false);
            } else {
                CombinedFuture.this.setException(th);
            }
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final void b(Object obj) {
            CombinedFuture.this.f11415m = null;
            i(obj);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final boolean d() {
            return CombinedFuture.this.isDone();
        }

        final void h() {
            try {
                this.listenerExecutor.execute(this);
            } catch (RejectedExecutionException e10) {
                CombinedFuture.this.setException(e10);
            }
        }

        abstract void i(Object obj);
    }

    CombinedFuture(ImmutableCollection immutableCollection, boolean z10, Executor executor, h hVar) {
        super(immutableCollection, z10, false);
        this.f11415m = new AsyncCallableInterruptibleTask(hVar, executor);
        C();
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void A() {
        CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.f11415m;
        if (combinedFutureInterruptibleTask != null) {
            combinedFutureInterruptibleTask.h();
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void F(AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.F(releaseResourcesReason);
        if (releaseResourcesReason == AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE) {
            this.f11415m = null;
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected void interruptTask() {
        CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.f11415m;
        if (combinedFutureInterruptibleTask != null) {
            combinedFutureInterruptibleTask.c();
        }
    }

    CombinedFuture(ImmutableCollection immutableCollection, boolean z10, Executor executor, Callable callable) {
        super(immutableCollection, z10, false);
        this.f11415m = new CallableInterruptibleTask(callable, executor);
        C();
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void x(int i10, Object obj) {
    }
}
