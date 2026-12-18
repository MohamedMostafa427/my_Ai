package androidx.work.impl;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ListenableFuture f5598a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlinx.coroutines.l f5599c;

    public c0(ListenableFuture futureToObserve, kotlinx.coroutines.l continuation) {
        kotlin.jvm.internal.j.f(futureToObserve, "futureToObserve");
        kotlin.jvm.internal.j.f(continuation, "continuation");
        this.f5598a = futureToObserve;
        this.f5599c = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f5598a.isCancelled()) {
            kotlinx.coroutines.l.a.a(this.f5599c, null, 1, null);
            return;
        }
        try {
            kotlinx.coroutines.l lVar = this.f5599c;
            Result.a aVar = Result.f14944a;
            lVar.resumeWith(Result.b(q1.e(this.f5598a)));
        } catch (ExecutionException e10) {
            kotlinx.coroutines.l lVar2 = this.f5599c;
            Result.a aVar2 = Result.f14944a;
            lVar2.resumeWith(Result.b(kotlin.d.a(q1.f(e10))));
        }
    }
}
