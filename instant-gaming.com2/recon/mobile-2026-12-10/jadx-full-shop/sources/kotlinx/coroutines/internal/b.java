package kotlinx.coroutines.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LockFreeLinkedListNode f15270a;

    public b(LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.f15270a = lockFreeLinkedListNode;
    }

    public String toString() {
        return "Removed[" + this.f15270a + ']';
    }
}
