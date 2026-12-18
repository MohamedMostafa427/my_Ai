package k8;

import p1.d;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final void a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                d.a(autoCloseable);
                return;
            }
            try {
                d.a(autoCloseable);
            } catch (Throwable th2) {
                z7.a.a(th, th2);
            }
        }
    }
}
