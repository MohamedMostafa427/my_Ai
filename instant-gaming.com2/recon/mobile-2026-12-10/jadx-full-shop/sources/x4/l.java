package x4;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static void a(v4.h hVar, Priority priority) {
        if (!(hVar instanceof s)) {
            b5.a.f("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", hVar);
        } else {
            u.c().e().l(((s) hVar).d().f(priority), 1);
        }
    }
}
