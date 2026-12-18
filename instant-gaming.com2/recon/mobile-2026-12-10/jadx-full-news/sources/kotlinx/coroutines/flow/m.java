package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class m extends AbstractFlow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m8.p f15234a;

    public m(m8.p pVar) {
        this.f15234a = pVar;
    }

    @Override // kotlinx.coroutines.flow.AbstractFlow
    public Object d(c cVar, e8.c cVar2) {
        Object objInvoke = this.f15234a.invoke(cVar, cVar2);
        return objInvoke == kotlin.coroutines.intrinsics.a.f() ? objInvoke : z7.m.f18828a;
    }
}
