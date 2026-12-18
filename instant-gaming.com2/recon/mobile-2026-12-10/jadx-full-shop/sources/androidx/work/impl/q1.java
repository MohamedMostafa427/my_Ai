package androidx.work.impl;

import androidx.work.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5743a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a implements m8.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.s f5744a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f5745c;

        a(androidx.work.s sVar, ListenableFuture listenableFuture) {
            this.f5744a = sVar;
            this.f5745c = listenableFuture;
        }

        public final void a(Throwable th) {
            if (th instanceof WorkerStoppedException) {
                this.f5744a.k(((WorkerStoppedException) th).a());
            }
            this.f5745c.cancel(false);
        }

        @Override // m8.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return z7.m.f18844a;
        }
    }

    static {
        String strI = androidx.work.t.i("WorkerWrapper");
        kotlin.jvm.internal.j.e(strI, "tagWithPrefix(...)");
        f5743a = strI;
    }

    public static final Object d(ListenableFuture listenableFuture, androidx.work.s sVar, e8.c cVar) throws Throwable {
        try {
            if (listenableFuture.isDone()) {
                return e(listenableFuture);
            }
            kotlinx.coroutines.n nVar = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
            nVar.E();
            listenableFuture.addListener(new c0(listenableFuture, nVar), DirectExecutor.INSTANCE);
            nVar.l(new a(sVar, listenableFuture));
            Object objY = nVar.y();
            if (objY == kotlin.coroutines.intrinsics.a.f()) {
                kotlin.coroutines.jvm.internal.f.c(cVar);
            }
            return objY;
        } catch (ExecutionException e10) {
            throw f(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        kotlin.jvm.internal.j.c(cause);
        return cause;
    }
}
