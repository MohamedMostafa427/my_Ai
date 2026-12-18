package androidx.work;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.n1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f5500a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5501b;

        a(boolean z10) {
            this.f5501b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            kotlin.jvm.internal.j.f(runnable, "runnable");
            return new Thread(runnable, (this.f5501b ? "WM.task-" : "androidx.work-") + this.f5500a.incrementAndGet());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements f0 {
        b() {
        }

        @Override // androidx.work.f0
        public void a(String label) {
            kotlin.jvm.internal.j.f(label, "label");
            e2.a.c(label);
        }

        @Override // androidx.work.f0
        public void b() {
            e2.a.f();
        }

        @Override // androidx.work.f0
        public void c(String methodName, int i10) {
            kotlin.jvm.internal.j.f(methodName, "methodName");
            e2.a.d(methodName, i10);
        }

        @Override // androidx.work.f0
        public void d(String methodName, int i10) {
            kotlin.jvm.internal.j.f(methodName, "methodName");
            e2.a.a(methodName, i10);
        }

        @Override // androidx.work.f0
        public boolean isEnabled() {
            return e2.a.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor d(kotlin.coroutines.d dVar) {
        kotlin.coroutines.c cVar = dVar != null ? (kotlin.coroutines.c) dVar.a(kotlin.coroutines.c.f14998b) : null;
        kotlinx.coroutines.h0 h0Var = cVar instanceof kotlinx.coroutines.h0 ? (kotlinx.coroutines.h0) cVar : null;
        if (h0Var != null) {
            return n1.a(h0Var);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor e(boolean z10) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(z10));
        kotlin.jvm.internal.j.e(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        return executorServiceNewFixedThreadPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 f() {
        return new b();
    }
}
