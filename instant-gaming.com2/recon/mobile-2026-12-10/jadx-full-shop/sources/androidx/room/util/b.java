package androidx.room.util;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class b {
    public static final void a(z1.b connection) {
        kotlin.jvm.internal.j.f(connection, "connection");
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
        z7.m mVar = z7.m.f18844a;
        k8.a.a(dVarE0, null);
        for (String str : kotlin.collections.k.a(listC)) {
            if (kotlin.text.f.L(str, "room_fts_content_sync_", false, 2, null)) {
                z1.a.a(connection, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
