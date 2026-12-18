package kotlinx.coroutines.flow.internal;

import com.karumi.dexter.R;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.coroutines.jvm.internal.d(c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", f = "Merge.kt", l = {R.styleable.AppCompatTheme_ratingBarStyle}, m = "invokeSuspend")
final class ChannelLimitedFlowMerge$collectTo$2$1 extends SuspendLambda implements m8.p {
    final /* synthetic */ q $collector;
    final /* synthetic */ kotlinx.coroutines.flow.b $flow;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelLimitedFlowMerge$collectTo$2$1(kotlinx.coroutines.flow.b bVar, q qVar, e8.c cVar) {
        super(2, cVar);
        this.$flow = bVar;
        this.$collector = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        return new ChannelLimitedFlowMerge$collectTo$2$1(this.$flow, this.$collector, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            kotlinx.coroutines.flow.b bVar = this.$flow;
            q qVar = this.$collector;
            this.label = 1;
            if (bVar.a(qVar, this) == objF) {
                return objF;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        return z7.m.f18828a;
    }

    @Override // m8.p
    public final Object invoke(l0 l0Var, e8.c cVar) {
        return ((ChannelLimitedFlowMerge$collectTo$2$1) create(l0Var, cVar)).invokeSuspend(z7.m.f18828a);
    }
}
