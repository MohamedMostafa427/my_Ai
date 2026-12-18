package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;
import x8.a0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f15254a = new a0("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a0 f15255b = new a0("PENDING");

    public static final l a(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.m.f15242a;
        }
        return new StateFlowImpl(obj);
    }

    public static final b d(q qVar, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? o.d(qVar, dVar, i10, bufferOverflow) : qVar;
    }
}
