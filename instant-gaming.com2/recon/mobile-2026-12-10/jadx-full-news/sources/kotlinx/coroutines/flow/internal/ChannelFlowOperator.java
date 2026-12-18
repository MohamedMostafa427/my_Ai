package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.f0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ChannelFlowOperator extends ChannelFlow {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final kotlinx.coroutines.flow.b f15208h;

    public ChannelFlowOperator(kotlinx.coroutines.flow.b bVar, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        super(dVar, i10, bufferOverflow);
        this.f15208h = bVar;
    }

    static /* synthetic */ Object k(ChannelFlowOperator channelFlowOperator, kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
        if (channelFlowOperator.f15206c == -3) {
            kotlin.coroutines.d context = cVar2.getContext();
            kotlin.coroutines.d dVarJ = f0.j(context, channelFlowOperator.f15205a);
            if (kotlin.jvm.internal.k.a(dVarJ, context)) {
                Object objN = channelFlowOperator.n(cVar, cVar2);
                return objN == kotlin.coroutines.intrinsics.a.f() ? objN : z7.m.f18828a;
            }
            kotlin.coroutines.c.b bVar = kotlin.coroutines.c.f14981b;
            if (kotlin.jvm.internal.k.a(dVarJ.a(bVar), context.a(bVar))) {
                Object objM = channelFlowOperator.m(cVar, dVarJ, cVar2);
                return objM == kotlin.coroutines.intrinsics.a.f() ? objM : z7.m.f18828a;
            }
        }
        Object objA = super.a(cVar, cVar2);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18828a;
    }

    static /* synthetic */ Object l(ChannelFlowOperator channelFlowOperator, kotlinx.coroutines.channels.n nVar, e8.c cVar) {
        Object objN = channelFlowOperator.n(new q(nVar), cVar);
        return objN == kotlin.coroutines.intrinsics.a.f() ? objN : z7.m.f18828a;
    }

    private final Object m(kotlinx.coroutines.flow.c cVar, kotlin.coroutines.d dVar, e8.c cVar2) {
        return d.c(dVar, d.d(cVar, cVar2.getContext()), null, new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), cVar2, 4, null);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.b
    public Object a(kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
        return k(this, cVar, cVar2);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected Object f(kotlinx.coroutines.channels.n nVar, e8.c cVar) {
        return l(this, nVar, cVar);
    }

    protected abstract Object n(kotlinx.coroutines.flow.c cVar, e8.c cVar2);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return this.f15208h + " -> " + super.toString();
    }
}
