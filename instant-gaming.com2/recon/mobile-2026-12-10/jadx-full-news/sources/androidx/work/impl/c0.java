package androidx.work.impl;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ListenableFuture f5603a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlinx.coroutines.l f5604c;

    public c0(ListenableFuture futureToObserve, kotlinx.coroutines.l continuation) {
        kotlin.jvm.internal.k.f(futureToObserve, "futureToObserve");
        kotlin.jvm.internal.k.f(continuation, "continuation");
        this.f5603a = futureToObserve;
        this.f5604c = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f5603a.isCancelled()) {
            kotlinx.coroutines.l.a.a(this.f5604c, null, 1, null);
            return;
        }
        try {
            kotlinx.coroutines.l lVar = this.f5604c;
            Result.a aVar = Result.f14927a;
            lVar.resumeWith(Result.b(q1.e(this.f5603a)));
        } catch (ExecutionException e10) {
            kotlinx.coroutines.l lVar2 = this.f5604c;
            Result.a aVar2 = Result.f14927a;
            lVar2.resumeWith(Result.b(kotlin.d.a(q1.f(e10))));
        }
    }
}
