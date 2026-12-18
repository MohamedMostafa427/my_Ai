package androidx.work;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableFutureKt {
    public static final ListenableFuture f(final Executor executor, final String debugTag, final m8.a block) {
        kotlin.jvm.internal.j.f(executor, "<this>");
        kotlin.jvm.internal.j.f(debugTag, "debugTag");
        kotlin.jvm.internal.j.f(block, "block");
        ListenableFuture listenableFutureA = CallbackToFutureAdapter.a(new CallbackToFutureAdapter.b() { // from class: androidx.work.n
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object a(CallbackToFutureAdapter.a aVar) {
                return ListenableFutureKt.g(executor, debugTag, block, aVar);
            }
        });
        kotlin.jvm.internal.j.e(listenableFutureA, "getFuture(...)");
        return listenableFutureA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Executor executor, String str, final m8.a aVar, final CallbackToFutureAdapter.a completer) {
        kotlin.jvm.internal.j.f(completer, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        completer.a(new Runnable() { // from class: androidx.work.p
            @Override // java.lang.Runnable
            public final void run() {
                ListenableFutureKt.h(atomicBoolean);
            }
        }, DirectExecutor.INSTANCE);
        executor.execute(new Runnable() { // from class: androidx.work.q
            @Override // java.lang.Runnable
            public final void run() {
                ListenableFutureKt.i(atomicBoolean, completer, aVar);
            }
        });
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(AtomicBoolean atomicBoolean, CallbackToFutureAdapter.a aVar, m8.a aVar2) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(aVar2.invoke());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }

    public static final ListenableFuture j(final kotlin.coroutines.d context, final CoroutineStart start, final m8.p block) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(start, "start");
        kotlin.jvm.internal.j.f(block, "block");
        ListenableFuture listenableFutureA = CallbackToFutureAdapter.a(new CallbackToFutureAdapter.b() { // from class: androidx.work.o
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object a(CallbackToFutureAdapter.a aVar) {
                return ListenableFutureKt.l(context, start, block, aVar);
            }
        });
        kotlin.jvm.internal.j.e(listenableFutureA, "getFuture(...)");
        return listenableFutureA;
    }

    public static /* synthetic */ ListenableFuture k(kotlin.coroutines.d dVar, CoroutineStart coroutineStart, m8.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = EmptyCoroutineContext.f14994a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return j(dVar, coroutineStart, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(kotlin.coroutines.d dVar, CoroutineStart coroutineStart, m8.p pVar, CallbackToFutureAdapter.a completer) {
        kotlin.jvm.internal.j.f(completer, "completer");
        final u1 u1Var = (u1) dVar.a(u1.f15361f);
        completer.a(new Runnable() { // from class: androidx.work.r
            @Override // java.lang.Runnable
            public final void run() {
                ListenableFutureKt.m(u1Var);
            }
        }, DirectExecutor.INSTANCE);
        return kotlinx.coroutines.i.d(kotlinx.coroutines.m0.a(dVar), null, coroutineStart, new ListenableFutureKt$launchFuture$1$2(pVar, completer, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(u1 u1Var) {
        if (u1Var != null) {
            u1.a.a(u1Var, null, 1, null);
        }
    }
}
