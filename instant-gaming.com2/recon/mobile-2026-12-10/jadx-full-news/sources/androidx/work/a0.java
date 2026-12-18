package androidx.work;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public static final w c(final f0 tracer, final String label, final Executor executor, final m8.a block) {
        kotlin.jvm.internal.k.f(tracer, "tracer");
        kotlin.jvm.internal.k.f(label, "label");
        kotlin.jvm.internal.k.f(executor, "executor");
        kotlin.jvm.internal.k.f(block, "block");
        final androidx.lifecycle.v vVar = new androidx.lifecycle.v(w.f6016b);
        ListenableFuture listenableFutureA = CallbackToFutureAdapter.a(new CallbackToFutureAdapter.b() { // from class: androidx.work.y
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object a(CallbackToFutureAdapter.a aVar) {
                return a0.d(executor, tracer, label, block, vVar, aVar);
            }
        });
        kotlin.jvm.internal.k.e(listenableFutureA, "getFuture(...)");
        return new x(vVar, listenableFutureA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m d(Executor executor, final f0 f0Var, final String str, final m8.a aVar, final androidx.lifecycle.v vVar, final CallbackToFutureAdapter.a completer) {
        kotlin.jvm.internal.k.f(completer, "completer");
        executor.execute(new Runnable() { // from class: androidx.work.z
            @Override // java.lang.Runnable
            public final void run() {
                a0.e(f0Var, str, aVar, vVar, completer);
            }
        });
        return z7.m.f18828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f0 f0Var, String str, m8.a aVar, androidx.lifecycle.v vVar, CallbackToFutureAdapter.a aVar2) {
        boolean zIsEnabled = f0Var.isEnabled();
        if (zIsEnabled) {
            try {
                f0Var.a(str);
            } catch (Throwable th) {
                if (zIsEnabled) {
                    f0Var.b();
                }
                throw th;
            }
        }
        try {
            aVar.invoke();
            w.b.c cVar = w.f6015a;
            vVar.l(cVar);
            aVar2.c(cVar);
        } catch (Throwable th2) {
            vVar.l(new w.b.a(th2));
            aVar2.f(th2);
        }
        z7.m mVar = z7.m.f18828a;
        if (zIsEnabled) {
            f0Var.b();
        }
    }
}
