package kotlinx.coroutines.channels;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.coroutines.jvm.internal.d(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
final class ChannelsKt__ChannelsKt$trySendBlocking$2 extends SuspendLambda implements m8.p {
    final /* synthetic */ Object $element;
    final /* synthetic */ q $this_trySendBlocking;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__ChannelsKt$trySendBlocking$2(q qVar, Object obj, e8.c cVar) {
        super(2, cVar);
        this.$this_trySendBlocking = qVar;
        this.$element = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final e8.c create(Object obj, e8.c cVar) {
        ChannelsKt__ChannelsKt$trySendBlocking$2 channelsKt__ChannelsKt$trySendBlocking$2 = new ChannelsKt__ChannelsKt$trySendBlocking$2(this.$this_trySendBlocking, this.$element, cVar);
        channelsKt__ChannelsKt$trySendBlocking$2.L$0 = obj;
        return channelsKt__ChannelsKt$trySendBlocking$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                kotlin.d.b(obj);
                q qVar = this.$this_trySendBlocking;
                Object obj2 = this.$element;
                Result.a aVar = Result.f14944a;
                this.label = 1;
                if (qVar.i(obj2, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            objB = Result.b(z7.m.f18844a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f14944a;
            objB = Result.b(kotlin.d.a(th));
        }
        return h.b(Result.g(objB) ? h.f15139b.c(z7.m.f18844a) : h.f15139b.a(Result.d(objB)));
    }

    @Override // m8.p
    public final Object invoke(l0 l0Var, e8.c cVar) {
        return ((ChannelsKt__ChannelsKt$trySendBlocking$2) create(l0Var, cVar)).invokeSuspend(z7.m.f18844a);
    }
}
