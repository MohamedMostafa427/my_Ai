package c6;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j implements Closeable {
    public abstract long a();

    protected abstract InputStream b(long j10, long j11);

    public final synchronized InputStream d() {
        return b(0L, a());
    }
}
