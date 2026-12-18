package androidx.room;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    protected abstract void a(z1.d dVar, Object obj);

    protected abstract String b();

    public final int c(z1.b connection, Object obj) throws Exception {
        kotlin.jvm.internal.k.f(connection, "connection");
        if (obj == null) {
            return 0;
        }
        z1.d dVarE0 = connection.E0(b());
        try {
            a(dVarE0, obj);
            dVarE0.A0();
            k8.a.a(dVarE0, null);
            return androidx.room.util.i.a(connection);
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
