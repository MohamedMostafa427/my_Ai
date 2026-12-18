package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final m a(String filePath) {
        kotlin.jvm.internal.j.f(filePath, "filePath");
        return new SingleProcessCoordinator(filePath);
    }
}
