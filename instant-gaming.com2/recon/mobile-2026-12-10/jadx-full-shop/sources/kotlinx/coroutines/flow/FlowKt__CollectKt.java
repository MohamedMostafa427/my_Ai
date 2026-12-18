package kotlinx.coroutines.flow;

import kotlinx.coroutines.l0;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class FlowKt__CollectKt {
    public static final Object a(b bVar, e8.c cVar) {
        Object objA = bVar.a(kotlinx.coroutines.flow.internal.l.f15241a, cVar);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18844a;
    }

    public static final Object b(c cVar, b bVar, e8.c cVar2) {
        d.m(cVar);
        Object objA = bVar.a(cVar, cVar2);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18844a;
    }

    public static final u1 c(b bVar, l0 l0Var) {
        return kotlinx.coroutines.i.d(l0Var, null, null, new FlowKt__CollectKt$launchIn$1(bVar, null), 3, null);
    }
}
