package androidx.work.impl.utils;

import android.content.Context;
import androidx.concurrent.futures.ListenableFutureKt;
import androidx.work.impl.q1;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", f = "WorkForeground.kt", l = {42, 50}, m = "invokeSuspend")
final class WorkForegroundKt$workForeground$2 extends SuspendLambda implements m8.p {
    final /* synthetic */ Context $context;
    final /* synthetic */ androidx.work.j $foregroundUpdater;
    final /* synthetic */ n2.m0 $spec;
    final /* synthetic */ androidx.work.s $worker;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkForegroundKt$workForeground$2(androidx.work.s sVar, n2.m0 m0Var, androidx.work.j jVar, Context context, e8.c cVar) {
        super(2, cVar);
        this.$worker = sVar;
        this.$spec = m0Var;
        this.$foregroundUpdater = jVar;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new WorkForegroundKt$workForeground$2(this.$worker, this.$spec, this.$foregroundUpdater, this.$context, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            ListenableFuture listenableFutureC = this.$worker.c();
            kotlin.jvm.internal.k.e(listenableFutureC, "getForegroundInfoAsync(...)");
            androidx.work.s sVar = this.$worker;
            this.label = 1;
            obj = q1.d(listenableFutureC, sVar, this);
            if (obj != objF) {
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
        androidx.work.i iVar = (androidx.work.i) obj;
        if (iVar == null) {
            throw new IllegalStateException("Worker was marked important (" + this.$spec.f15709c + ") but did not provide ForegroundInfo");
        }
        String str = WorkForegroundKt.f5777a;
        n2.m0 m0Var = this.$spec;
        androidx.work.t.e().a(str, "Updating notification for " + m0Var.f15709c);
        ListenableFuture listenableFutureA = this.$foregroundUpdater.a(this.$context, this.$worker.d(), iVar);
        kotlin.jvm.internal.k.e(listenableFutureA, "setForegroundAsync(...)");
        this.label = 2;
        Object objA = ListenableFutureKt.a(listenableFutureA, this);
        return objA == objF ? objF : objA;
    }

    @Override // m8.p
    public final Object invoke(kotlinx.coroutines.l0 l0Var, e8.c cVar) {
        return ((WorkForegroundKt$workForeground$2) create(l0Var, cVar)).invokeSuspend(z7.m.f18828a);
    }
}
