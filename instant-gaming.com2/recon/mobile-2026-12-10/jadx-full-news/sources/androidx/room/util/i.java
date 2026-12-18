package androidx.room.util;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final int a(z1.b connection) throws Exception {
        kotlin.jvm.internal.k.f(connection, "connection");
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
