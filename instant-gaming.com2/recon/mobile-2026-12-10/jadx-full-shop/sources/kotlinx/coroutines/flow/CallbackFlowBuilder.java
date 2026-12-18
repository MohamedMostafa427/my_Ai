package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class CallbackFlowBuilder extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m8.p f15170i;

    public /* synthetic */ CallbackFlowBuilder(m8.p pVar, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow, int i11, kotlin.jvm.internal.f fVar) {
        this(pVar, (i11 & 2) != 0 ? EmptyCoroutineContext.f14994a : dVar, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.a, kotlinx.coroutines.flow.internal.ChannelFlow
    protected Object f(kotlinx.coroutines.channels.n nVar, e8.c cVar) throws Throwable {
        CallbackFlowBuilder$collectTo$1 callbackFlowBuilder$collectTo$1;
        if (cVar instanceof CallbackFlowBuilder$collectTo$1) {
            callbackFlowBuilder$collectTo$1 = (CallbackFlowBuilder$collectTo$1) cVar;
            int i10 = callbackFlowBuilder$collectTo$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                callbackFlowBuilder$collectTo$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, cVar);
            }
        } else {
            callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, cVar);
        }
        Object obj = callbackFlowBuilder$collectTo$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = callbackFlowBuilder$collectTo$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            callbackFlowBuilder$collectTo$1.L$0 = nVar;
            callbackFlowBuilder$collectTo$1.label = 1;
            if (super.f(nVar, callbackFlowBuilder$collectTo$1) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nVar = (kotlinx.coroutines.channels.n) callbackFlowBuilder$collectTo$1.L$0;
            kotlin.d.b(obj);
        }
        if (nVar.v()) {
            return z7.m.f18844a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // kotlinx.coroutines.flow.a, kotlinx.coroutines.flow.internal.ChannelFlow
    protected ChannelFlow g(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        return new CallbackFlowBuilder(this.f15170i, dVar, i10, bufferOverflow);
    }

    public CallbackFlowBuilder(m8.p pVar, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        super(pVar, dVar, i10, bufferOverflow);
        this.f15170i = pVar;
    }
}
