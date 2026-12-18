package androidx.work.impl;

import androidx.work.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5748a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class a implements m8.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.s f5749a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f5750c;

        a(androidx.work.s sVar, ListenableFuture listenableFuture) {
            this.f5749a = sVar;
            this.f5750c = listenableFuture;
        }

        public final void a(Throwable th) {
            if (th instanceof WorkerStoppedException) {
                this.f5749a.k(((WorkerStoppedException) th).a());
            }
            this.f5750c.cancel(false);
        }

        @Override // m8.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return z7.m.f18828a;
        }
    }

    static {
        String strI = androidx.work.t.i("WorkerWrapper");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        f5748a = strI;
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
        kotlin.jvm.internal.k.c(cause);
        return cause;
    }
}
