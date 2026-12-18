package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.n;
import m8.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableFutureKt {
    public static final Object a(final ListenableFuture listenableFuture, e8.c cVar) throws Throwable {
        try {
            if (listenableFuture.isDone()) {
                return AbstractResolvableFuture.getUninterruptibly(listenableFuture);
            }
            n nVar = new n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
            nVar.E();
            listenableFuture.addListener(new c(listenableFuture, nVar), DirectExecutor.INSTANCE);
            nVar.l(new l() { // from class: androidx.concurrent.futures.ListenableFutureKt$await$2$1
                {
                    super(1);
                }

                public final void a(Throwable th) {
                    listenableFuture.cancel(false);
                }

                @Override // m8.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Throwable) obj);
                    return m.f18828a;
                }
            });
            Object objY = nVar.y();
            if (objY == kotlin.coroutines.intrinsics.a.f()) {
                f.c(cVar);
            }
            return objY;
        } catch (ExecutionException e10) {
            throw b(e10);
        }
    }

    public static final Throwable b(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        k.c(cause);
        return cause;
    }
}
