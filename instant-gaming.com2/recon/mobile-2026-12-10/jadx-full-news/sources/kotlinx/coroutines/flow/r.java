package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;
import x8.a0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f15238a = new a0("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a0 f15239b = new a0("PENDING");

    public static final l a(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.m.f15226a;
        }
        return new StateFlowImpl(obj);
    }

    public static final b d(q qVar, kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? o.d(qVar, dVar, i10, bufferOverflow) : qVar;
    }
}
