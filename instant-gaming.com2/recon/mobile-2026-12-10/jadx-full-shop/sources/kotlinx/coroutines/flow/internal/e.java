package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends ChannelFlowOperator {
    public /* synthetic */ e(kotlinx.coroutines.flow.b bVar, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow, int i11, kotlin.jvm.internal.f fVar) {
        this(bVar, (i11 & 2) != 0 ? EmptyCoroutineContext.f14994a : dVar, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected ChannelFlow g(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        return new e(this.f15224h, dVar, i10, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    protected Object n(kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
        Object objA = this.f15224h.a(cVar, cVar2);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18844a;
    }

    public e(kotlinx.coroutines.flow.b bVar, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        super(bVar, dVar, i10, bufferOverflow);
    }
}
