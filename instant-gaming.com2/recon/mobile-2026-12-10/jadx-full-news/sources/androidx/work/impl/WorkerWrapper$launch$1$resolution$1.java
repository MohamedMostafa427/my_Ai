package androidx.work.impl;

import com.karumi.dexter.R;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.d(c = "androidx.work.impl.WorkerWrapper$launch$1$resolution$1", f = "WorkerWrapper.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "invokeSuspend")
final class WorkerWrapper$launch$1$resolution$1 extends SuspendLambda implements m8.p {
    int label;
    final /* synthetic */ WorkerWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkerWrapper$launch$1$resolution$1(WorkerWrapper workerWrapper, e8.c cVar) {
        super(2, cVar);
        this.this$0 = workerWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new WorkerWrapper$launch$1$resolution$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return obj;
        }
        kotlin.d.b(obj);
        WorkerWrapper workerWrapper = this.this$0;
        this.label = 1;
        Object objV = workerWrapper.v(this);
        return objV == objF ? objF : objV;
    }

    @Override // m8.p
    public final Object invoke(kotlinx.coroutines.l0 l0Var, e8.c cVar) {
        return ((WorkerWrapper$launch$1$resolution$1) create(l0Var, cVar)).invokeSuspend(z7.m.f18828a);
    }
}
