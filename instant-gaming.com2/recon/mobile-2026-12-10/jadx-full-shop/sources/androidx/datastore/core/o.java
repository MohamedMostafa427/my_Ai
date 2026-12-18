package androidx.datastore.core;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final m a(File file) {
        kotlin.jvm.internal.j.f(file, "file");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.j.e(absolutePath, "file.canonicalFile.absolutePath");
        return n.a(absolutePath);
    }
}
