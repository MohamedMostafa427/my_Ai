package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static final void a(AbortFlowException abortFlowException, Object obj) {
        if (abortFlowException.f15220a != obj) {
            throw abortFlowException;
        }
    }
}
