package kotlinx.coroutines.flow.internal;

import x8.h0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class UndispatchedContextCollector implements kotlinx.coroutines.flow.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.d f15214a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15215c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m8.p f15216e;

    public UndispatchedContextCollector(kotlinx.coroutines.flow.c cVar, kotlin.coroutines.d dVar) {
        this.f15214a = dVar;
        this.f15215c = h0.g(dVar);
        this.f15216e = new UndispatchedContextCollector$emitRef$1(cVar, null);
    }

    @Override // kotlinx.coroutines.flow.c
    public Object emit(Object obj, e8.c cVar) {
        Object objB = d.b(this.f15214a, obj, this.f15215c, this.f15216e, cVar);
        return objB == kotlin.coroutines.intrinsics.a.f() ? objB : z7.m.f18828a;
    }
}
