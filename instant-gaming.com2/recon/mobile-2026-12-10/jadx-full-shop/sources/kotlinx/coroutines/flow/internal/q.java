package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements kotlinx.coroutines.flow.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlinx.coroutines.channels.q f15246a;

    public q(kotlinx.coroutines.channels.q qVar) {
        this.f15246a = qVar;
    }

    @Override // kotlinx.coroutines.flow.c
    public Object emit(Object obj, e8.c cVar) {
        Object objI = this.f15246a.i(obj, cVar);
        return objI == kotlin.coroutines.intrinsics.a.f() ? objI : z7.m.f18844a;
    }
}
