package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class DistinctFlowImpl implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f15171a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.l f15172c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m8.p f15173e;

    public DistinctFlowImpl(b bVar, m8.l lVar, m8.p pVar) {
        this.f15171a = bVar;
        this.f15172c = lVar;
        this.f15173e = pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, x8.a0] */
    @Override // kotlinx.coroutines.flow.b
    public Object a(c cVar, e8.c cVar2) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = kotlinx.coroutines.flow.internal.m.f15242a;
        Object objA = this.f15171a.a(new DistinctFlowImpl$collect$2(this, ref$ObjectRef, cVar), cVar2);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18844a;
    }
}
