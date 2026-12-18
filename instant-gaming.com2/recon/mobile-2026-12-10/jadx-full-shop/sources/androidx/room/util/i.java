package androidx.room.util;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final int a(z1.b connection) throws Exception {
        kotlin.jvm.internal.j.f(connection, "connection");
        z1.d dVarE0 = connection.E0("SELECT changes()");
        try {
            dVarE0.A0();
            int i10 = (int) dVarE0.getLong(0);
            k8.a.a(dVarE0, null);
            return i10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }
}
