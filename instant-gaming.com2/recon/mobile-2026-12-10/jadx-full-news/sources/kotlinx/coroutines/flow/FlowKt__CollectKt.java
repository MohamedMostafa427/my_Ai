package kotlinx.coroutines.flow;

import kotlinx.coroutines.l0;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class FlowKt__CollectKt {
    public static final Object a(b bVar, e8.c cVar) {
        Object objA = bVar.a(kotlinx.coroutines.flow.internal.l.f15225a, cVar);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18828a;
    }

    public static final Object b(c cVar, b bVar, e8.c cVar2) {
        d.m(cVar);
        Object objA = bVar.a(cVar, cVar2);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18828a;
    }

    public static final u1 c(b bVar, l0 l0Var) {
        return kotlinx.coroutines.i.d(l0Var, null, null, new FlowKt__CollectKt$launchIn$1(bVar, null), 3, null);
    }
}
