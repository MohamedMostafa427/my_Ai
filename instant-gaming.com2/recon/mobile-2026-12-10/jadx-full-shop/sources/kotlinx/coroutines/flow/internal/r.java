package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class r implements e8.c, kotlin.coroutines.jvm.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e8.c f15247a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.coroutines.d f15248c;

    public r(e8.c cVar, kotlin.coroutines.d dVar) {
        this.f15247a = cVar;
        this.f15248c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        e8.c cVar = this.f15247a;
        if (cVar instanceof kotlin.coroutines.jvm.internal.c) {
            return (kotlin.coroutines.jvm.internal.c) cVar;
        }
        return null;
    }

    @Override // e8.c
    public kotlin.coroutines.d getContext() {
        return this.f15248c;
    }

    @Override // e8.c
    public void resumeWith(Object obj) {
        this.f15247a.resumeWith(obj);
    }
}
