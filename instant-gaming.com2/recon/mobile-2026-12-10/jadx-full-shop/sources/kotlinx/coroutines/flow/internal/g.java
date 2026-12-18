package kotlinx.coroutines.flow.internal;

import x8.w;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class g extends w {
    public g(kotlin.coroutines.d dVar, e8.c cVar) {
        super(dVar, cVar);
    }

    @Override // kotlinx.coroutines.y1
    public boolean O(Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return J(th);
    }
}
