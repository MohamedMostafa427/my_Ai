package x4;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
