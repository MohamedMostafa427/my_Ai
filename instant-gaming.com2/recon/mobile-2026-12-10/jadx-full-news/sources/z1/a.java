package z1;

import android.database.SQLException;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(b bVar, String sql) throws Exception {
        k.f(bVar, "<this>");
        k.f(sql, "sql");
        d dVarE0 = bVar.E0(sql);
        try {
            dVarE0.A0();
            k8.a.a(dVarE0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    public static final Void b(int i10, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i10);
        if (str != null) {
            sb.append(", message: " + str);
        }
        throw new SQLException(sb.toString());
    }
}
