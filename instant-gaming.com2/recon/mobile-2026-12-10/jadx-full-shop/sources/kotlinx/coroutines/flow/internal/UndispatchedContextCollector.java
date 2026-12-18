package kotlinx.coroutines.flow.internal;

import x8.h0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class UndispatchedContextCollector implements kotlinx.coroutines.flow.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.d f15230a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15231c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m8.p f15232e;

    public UndispatchedContextCollector(kotlinx.coroutines.flow.c cVar, kotlin.coroutines.d dVar) {
        this.f15230a = dVar;
        this.f15231c = h0.g(dVar);
        this.f15232e = new UndispatchedContextCollector$emitRef$1(cVar, null);
    }

    @Override // kotlinx.coroutines.flow.c
    public Object emit(Object obj, e8.c cVar) {
        Object objB = d.b(this.f15230a, obj, this.f15231c, this.f15232e, cVar);
        return objB == kotlin.coroutines.intrinsics.a.f() ? objB : z7.m.f18844a;
    }
}
