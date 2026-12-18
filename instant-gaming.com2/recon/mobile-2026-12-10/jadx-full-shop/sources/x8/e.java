package x8;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements kotlinx.coroutines.l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.d f18553a;

    public e(kotlin.coroutines.d dVar) {
        this.f18553a = dVar;
    }

    @Override // kotlinx.coroutines.l0
    public kotlin.coroutines.d q() {
        return this.f18553a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + q() + ')';
    }
}
