package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.d;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ListenableFuture f1436a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f1437c;

    public c(ListenableFuture listenableFuture, l lVar) {
        this.f1436a = listenableFuture;
        this.f1437c = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1436a.isCancelled()) {
            l.a.a(this.f1437c, null, 1, null);
            return;
        }
        try {
            l lVar = this.f1437c;
            Result.a aVar = Result.f14944a;
            lVar.resumeWith(Result.b(AbstractResolvableFuture.getUninterruptibly(this.f1436a)));
        } catch (ExecutionException e10) {
            l lVar2 = this.f1437c;
            Result.a aVar2 = Result.f14944a;
            lVar2.resumeWith(Result.b(d.a(ListenableFutureKt.b(e10))));
        }
    }
}
