package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class m extends AbstractFlow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m8.p f15250a;

    public m(m8.p pVar) {
        this.f15250a = pVar;
    }

    @Override // kotlinx.coroutines.flow.AbstractFlow
    public Object d(c cVar, e8.c cVar2) {
        Object objInvoke = this.f15250a.invoke(cVar, cVar2);
        return objInvoke == kotlin.coroutines.intrinsics.a.f() ? objInvoke : z7.m.f18844a;
    }
}
