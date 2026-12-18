package androidx.work;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class s0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ListenableFuture e(final Executor executor, final m8.a aVar) {
        ListenableFuture listenableFutureA = CallbackToFutureAdapter.a(new CallbackToFutureAdapter.b() { // from class: androidx.work.p0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object a(CallbackToFutureAdapter.a aVar2) {
                return s0.f(executor, aVar, aVar2);
            }
        });
        kotlin.jvm.internal.k.e(listenableFutureA, "getFuture(...)");
        return listenableFutureA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m f(Executor executor, final m8.a aVar, final CallbackToFutureAdapter.a it) {
        kotlin.jvm.internal.k.f(it, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        it.a(new Runnable() { // from class: androidx.work.q0
            @Override // java.lang.Runnable
            public final void run() {
                s0.g(atomicBoolean);
            }
        }, DirectExecutor.INSTANCE);
        executor.execute(new Runnable() { // from class: androidx.work.r0
            @Override // java.lang.Runnable
            public final void run() {
                s0.h(atomicBoolean, it, aVar);
            }
        });
        return z7.m.f18828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean, CallbackToFutureAdapter.a aVar, m8.a aVar2) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(aVar2.invoke());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }
}
