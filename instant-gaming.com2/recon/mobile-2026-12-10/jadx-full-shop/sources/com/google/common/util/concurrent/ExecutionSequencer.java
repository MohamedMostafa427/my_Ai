package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutionSequencer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f11434a = new AtomicReference(t.h());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f11435b = new b(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    enum RunningState {
        NOT_RUN,
        CANCELLED,
        STARTED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class TaskNonReentrantExecutor extends AtomicReference<RunningState> implements Executor, Runnable {
        Executor delegate;
        ExecutionSequencer sequencer;
        Thread submitting;
        Runnable task;

        /* synthetic */ TaskNonReentrantExecutor(Executor executor, ExecutionSequencer executionSequencer, m mVar) {
            this(executor, executionSequencer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c() {
            return compareAndSet(RunningState.NOT_RUN, RunningState.CANCELLED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d() {
            return compareAndSet(RunningState.NOT_RUN, RunningState.STARTED);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (get() == RunningState.CANCELLED) {
                this.delegate = null;
                this.sequencer = null;
                return;
            }
            this.submitting = Thread.currentThread();
            try {
                ExecutionSequencer executionSequencer = this.sequencer;
                Objects.requireNonNull(executionSequencer);
                b bVar = executionSequencer.f11435b;
                if (bVar.f11442a == this.submitting) {
                    this.sequencer = null;
                    com.google.common.base.j.p(bVar.f11443b == null);
                    bVar.f11443b = runnable;
                    Executor executor = this.delegate;
                    Objects.requireNonNull(executor);
                    bVar.f11444c = executor;
                    this.delegate = null;
                } else {
                    Executor executor2 = this.delegate;
                    Objects.requireNonNull(executor2);
                    this.delegate = null;
                    this.task = runnable;
                    executor2.execute(this);
                }
            } finally {
                this.submitting = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executor;
            Thread threadCurrentThread = Thread.currentThread();
            m mVar = null;
            if (threadCurrentThread != this.submitting) {
                Runnable runnable = this.task;
                Objects.requireNonNull(runnable);
                this.task = null;
                runnable.run();
                return;
            }
            b bVar = new b(mVar);
            bVar.f11442a = threadCurrentThread;
            ExecutionSequencer executionSequencer = this.sequencer;
            Objects.requireNonNull(executionSequencer);
            executionSequencer.f11435b = bVar;
            this.sequencer = null;
            try {
                Runnable runnable2 = this.task;
                Objects.requireNonNull(runnable2);
                this.task = null;
                runnable2.run();
                while (true) {
                    Runnable runnable3 = bVar.f11443b;
                    if (runnable3 == null || (executor = bVar.f11444c) == null) {
                        break;
                    }
                    bVar.f11443b = null;
                    bVar.f11444c = null;
                    executor.execute(runnable3);
                }
                bVar.f11442a = null;
            } catch (Throwable th) {
                bVar.f11442a = null;
                throw th;
            }
        }

        private TaskNonReentrantExecutor(Executor executor, ExecutionSequencer executionSequencer) {
            super(RunningState.NOT_RUN);
            this.delegate = executor;
            this.sequencer = executionSequencer;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TaskNonReentrantExecutor f11440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f11441b;

        a(ExecutionSequencer executionSequencer, TaskNonReentrantExecutor taskNonReentrantExecutor, h hVar) {
            this.f11440a = taskNonReentrantExecutor;
            this.f11441b = hVar;
        }

        @Override // com.google.common.util.concurrent.h
        public ListenableFuture call() {
            return !this.f11440a.d() ? t.e() : this.f11441b.call();
        }

        public String toString() {
            return this.f11441b.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Thread f11442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Runnable f11443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Executor f11444c;

        private b() {
        }

        /* synthetic */ b(m mVar) {
            this();
        }
    }

    private ExecutionSequencer() {
    }

    public static /* synthetic */ void a(TrustedListenableFutureTask trustedListenableFutureTask, e0 e0Var, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, TaskNonReentrantExecutor taskNonReentrantExecutor) {
        if (trustedListenableFutureTask.isDone()) {
            e0Var.setFuture(listenableFuture);
        } else if (listenableFuture2.isCancelled() && taskNonReentrantExecutor.c()) {
            trustedListenableFutureTask.cancel(false);
        }
    }

    public static ExecutionSequencer d() {
        return new ExecutionSequencer();
    }

    public ListenableFuture e(h hVar, Executor executor) {
        com.google.common.base.j.j(hVar);
        com.google.common.base.j.j(executor);
        final TaskNonReentrantExecutor taskNonReentrantExecutor = new TaskNonReentrantExecutor(executor, this, null);
        a aVar = new a(this, taskNonReentrantExecutor, hVar);
        final e0 e0VarN = e0.n();
        final ListenableFuture listenableFuture = (ListenableFuture) this.f11434a.getAndSet(e0VarN);
        final TrustedListenableFutureTask trustedListenableFutureTaskR = TrustedListenableFutureTask.r(aVar);
        listenableFuture.addListener(trustedListenableFutureTaskR, taskNonReentrantExecutor);
        final ListenableFuture listenableFutureI = t.i(trustedListenableFutureTaskR);
        Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.l
            @Override // java.lang.Runnable
            public final void run() {
                ExecutionSequencer.a(trustedListenableFutureTaskR, e0VarN, listenableFuture, listenableFutureI, taskNonReentrantExecutor);
            }
        };
        listenableFutureI.addListener(runnable, a0.a());
        trustedListenableFutureTaskR.addListener(runnable, a0.a());
        return listenableFutureI;
    }
}
