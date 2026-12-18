package androidx.room.util;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class b {
    public static final void a(z1.b connection) {
        kotlin.jvm.internal.k.f(connection, "connection");
        List listC = kotlin.collections.k.c();
        z1.d dVarE0 = connection.E0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (dVarE0.A0()) {
            try {
                listC.add(dVarE0.b0(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    k8.a.a(dVarE0, th);
                    throw th2;
                }
            }
        }
        z7.m mVar = z7.m.f18828a;
        k8.a.a(dVarE0, null);
        for (String str : kotlin.collections.k.a(listC)) {
            if (kotlin.text.f.L(str, "room_fts_content_sync_", false, 2, null)) {
                z1.a.a(connection, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
