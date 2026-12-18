package r3;

import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.PersistedEvents;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f17108a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17109b = h.class.getName();

    private h() {
    }

    public static final synchronized void a(AccessTokenAppIdPair accessTokenAppIdPair, e0 appEvents) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(accessTokenAppIdPair, "accessTokenAppIdPair");
            kotlin.jvm.internal.k.f(appEvents, "appEvents");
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
            kotlin.jvm.internal.k.f(eventsToPersist, "eventsToPersist");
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
