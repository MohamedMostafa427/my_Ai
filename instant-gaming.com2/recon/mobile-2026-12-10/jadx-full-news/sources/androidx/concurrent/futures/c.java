package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.d;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ListenableFuture f1441a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f1442c;

    public c(ListenableFuture listenableFuture, l lVar) {
        this.f1441a = listenableFuture;
        this.f1442c = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1441a.isCancelled()) {
            l.a.a(this.f1442c, null, 1, null);
            return;
        }
        try {
            l lVar = this.f1442c;
            Result.a aVar = Result.f14927a;
            lVar.resumeWith(Result.b(AbstractResolvableFuture.getUninterruptibly(this.f1441a)));
        } catch (ExecutionException e10) {
            l lVar2 = this.f1442c;
            Result.a aVar2 = Result.f14927a;
            lVar2.resumeWith(Result.b(d.a(ListenableFutureKt.b(e10))));
        }
    }
}
