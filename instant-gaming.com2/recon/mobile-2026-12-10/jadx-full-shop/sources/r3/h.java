package r3;

import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.PersistedEvents;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f17124a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17125b = h.class.getName();

    private h() {
    }

    public static final synchronized void a(AccessTokenAppIdPair accessTokenAppIdPair, e0 appEvents) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(accessTokenAppIdPair, "accessTokenAppIdPair");
            kotlin.jvm.internal.j.f(appEvents, "appEvents");
            a4.i.b();
            PersistedEvents persistedEventsA = com.facebook.appevents.c.a();
            persistedEventsA.a(accessTokenAppIdPair, appEvents.e());
            com.facebook.appevents.c.b(persistedEventsA);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    public static final synchronized void b(com.facebook.appevents.b eventsToPersist) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(eventsToPersist, "eventsToPersist");
            a4.i.b();
            PersistedEvents persistedEventsA = com.facebook.appevents.c.a();
            for (AccessTokenAppIdPair accessTokenAppIdPair : eventsToPersist.f()) {
                e0 e0VarC = eventsToPersist.c(accessTokenAppIdPair);
                if (e0VarC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                persistedEventsA.a(accessTokenAppIdPair, e0VarC.e());
            }
            com.facebook.appevents.c.b(persistedEventsA);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }
}
