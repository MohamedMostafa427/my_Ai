package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class DistinctFlowImpl implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f15155a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.l f15156c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m8.p f15157e;

    public DistinctFlowImpl(b bVar, m8.l lVar, m8.p pVar) {
        this.f15155a = bVar;
        this.f15156c = lVar;
        this.f15157e = pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, x8.a0] */
    @Override // kotlinx.coroutines.flow.b
    public Object a(c cVar, e8.c cVar2) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = kotlinx.coroutines.flow.internal.m.f15226a;
        Object objA = this.f15155a.a(new DistinctFlowImpl$collect$2(this, ref$ObjectRef, cVar), cVar2);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18828a;
    }
}
