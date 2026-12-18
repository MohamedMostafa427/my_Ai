package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.utils.WorkForegroundKt;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", f = "WorkerWrapper.kt", l = {300, 311}, m = "invokeSuspend")
final class WorkerWrapper$runWorker$result$1 extends SuspendLambda implements m8.p {
    final /* synthetic */ androidx.work.j $foregroundUpdater;
    final /* synthetic */ androidx.work.s $worker;
    int label;
    final /* synthetic */ WorkerWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkerWrapper$runWorker$result$1(WorkerWrapper workerWrapper, androidx.work.s sVar, androidx.work.j jVar, e8.c cVar) {
        super(2, cVar);
        this.this$0 = workerWrapper;
        this.$worker = sVar;
        this.$foregroundUpdater = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new WorkerWrapper$runWorker$result$1(this.this$0, this.$worker, this.$foregroundUpdater, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        WorkerWrapper$runWorker$result$1 workerWrapper$runWorker$result$1;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            Context context = this.this$0.f5564b;
            n2.m0 m0VarM = this.this$0.m();
            androidx.work.s sVar = this.$worker;
            androidx.work.j jVar = this.$foregroundUpdater;
            o2.b bVar = this.this$0.f5568f;
            this.label = 1;
            workerWrapper$runWorker$result$1 = this;
            if (WorkForegroundKt.b(context, m0VarM, sVar, jVar, bVar, workerWrapper$runWorker$result$1) != objF) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return obj;
        }
        kotlin.d.b(obj);
        workerWrapper$runWorker$result$1 = this;
        String str = q1.f5748a;
        WorkerWrapper workerWrapper = workerWrapper$runWorker$result$1.this$0;
        androidx.work.t.e().a(str, "Starting work for " + workerWrapper.m().f15709c);
        ListenableFuture listenableFutureJ = workerWrapper$runWorker$result$1.$worker.j();
        kotlin.jvm.internal.k.e(listenableFutureJ, "startWork(...)");
        androidx.work.s sVar2 = workerWrapper$runWorker$result$1.$worker;
        workerWrapper$runWorker$result$1.label = 2;
        Object objD = q1.d(listenableFutureJ, sVar2, this);
        return objD == objF ? objF : objD;
    }

    @Override // m8.p
    public final Object invoke(kotlinx.coroutines.l0 l0Var, e8.c cVar) {
        return ((WorkerWrapper$runWorker$result$1) create(l0Var, cVar)).invokeSuspend(z7.m.f18828a);
    }
}
